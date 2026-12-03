package t.me.bruhstudio.bruhfunmenu.slot.render;

import dev.by1337.item.ItemModel;
import dev.by1337.plc.PlaceholderApplier;
import org.bukkit.inventory.ItemStack;
import t.me.bruhstudio.bruhfunmenu.menu.Menu;

public interface ItemRenderer<C> {
   ItemStack render(C var1, int var2, ItemModel var3, Menu var4, PlaceholderApplier var5);

   void flush(C var1, Menu var2);
}
