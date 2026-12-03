package t.me.bruhstudio.bruhfunmenu.slot;

import dev.by1337.item.ItemModel;
import dev.by1337.plc.PlaceholderApplier;
import dev.by1337.plc.PlaceholderResolver;
import java.util.function.Supplier;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.Nullable;
import t.me.bruhstudio.bruhfunmenu.menu.Menu;
import t.me.bruhstudio.bruhfunmenu.slot.component.MenuClickType;
import t.me.bruhstudio.bruhfunmenu.slot.impl.SimpleSlotContent;

public interface SlotContent extends PlaceholderResolver<Menu> {
   static SlotContent ofMaterial(String var0) {
      return new SimpleSlotContent(ItemModel.ofMaterial(var0));
   }

   PlaceholderApplier getPlaceholders(Menu var1);

   void doClick(Menu var1, Player var2, MenuClickType var3);

   boolean isTicking();

   @Nullable
   Object getPayload();

   void setPayload(@Nullable Object var1);

   void doTick(Menu var1);

   void markRemoved();

   boolean isRemoved();

   void setPlaceholder(String var1, Supplier<Object> var2);

   boolean isDirty();

   void setDirty(boolean var1);

   ItemModel getItemModel();

   boolean isVisible(Menu var1);
}
