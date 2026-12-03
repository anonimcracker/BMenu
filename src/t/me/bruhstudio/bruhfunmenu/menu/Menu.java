package t.me.bruhstudio.bruhfunmenu.menu;

import dev.by1337.plc.PlaceholderApplier;
import dev.by1337.plc.PlaceholderResolver;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.inventory.InventoryHolder;
import org.jetbrains.annotations.Nullable;
import t.me.bruhstudio.bruhfunmenu.animation.Animator;
import t.me.bruhstudio.bruhfunmenu.command.CommandRunner;
import t.me.bruhstudio.bruhfunmenu.command.ExecuteContext;
import t.me.bruhstudio.bruhfunmenu.loader.MenuConfig;
import t.me.bruhstudio.bruhfunmenu.loader.MenuLoader;
import t.me.bruhstudio.bruhfunmenu.placeholder.PlaceholderResolverList;
import t.me.bruhstudio.bruhfunmenu.slot.SlotBuildReason;
import t.me.bruhstudio.bruhfunmenu.slot.SlotBuilderSource;
import t.me.bruhstudio.bruhfunmenu.slot.SlotContent;
import t.me.bruhstudio.bruhfunmenu.slot.SlotFactory;

public interface Menu extends InventoryHolder, CommandRunner<ExecuteContext>, PlaceholderApplier, SlotBuilderSource {
   default void open() {
      this.open(false);
   }

   default void reopen() {
      this.open(true);
   }

   void open(boolean var1);

   void tick();

   default boolean shouldTick() {
      return true;
   }

   void refresh();

   default void rebuildItemsInSlots(int[] var1) {
      for (int var5 : var1) {
         SlotContent var6;
         if ((var6 = this.findItemInSlot(var5)) != null) {
            var6.setDirty(true);
         }
      }
   }

   void close();

   void flush();

   void onClose(InventoryCloseEvent var1);

   void onClick(InventoryDragEvent var1);

   void onClick(InventoryClickEvent var1);

   SlotContent findItemInSlot(int var1);

   void setTitle(String var1);

   void onEvent(String var1);

   PlaceholderResolverList resolvers();

   SlotContent[] matrix();

   SlotContent[] animationMask();

   @Nullable
   SlotContent lastClickedItem();

   long lastClickTime();

   void addArgument(String var1, String var2);

   void addPlaceholderResolver(PlaceholderResolver<Menu> var1);

   NamespacedKey getId();

   @Nullable
   Menu upperMenu();

   void setUpperMenu(@Nullable Menu var1);

   @Nullable
   Menu previousMenu();

   MenuMatrix layers();

   @Nullable
   SlotContent buildSlotContent(String var1, SlotFactory var2, SlotBuildReason var3);

   @Nullable
   default SlotContent buildSlotContent(String var1, SlotFactory var2, SlotBuildReason var3, int var4) {
      return this.buildSlotContent(var1, var2, var3);
   }

   MenuConfig config();

   MenuLoader loader();

   Player viewer();

   Animator animator();

   void setAnimator(Animator var1);

   int lastClickedSlot();

   default void setItem(SlotContent var1, int var2) {
      this.setItem(var1, var2, this.matrix());
   }

   default void setItem(SlotContent var1, int var2, SlotContent[] var3) {
      if (var2 != -1) {
         if (var2 >= 0 && var3.length >= var2) {
            var3[var2] = var1;
         } else {
            this.loader().logger().error("Slot {} is out of bounds! Menu: {}", var2, this.getId());
         }
      }
   }
}
