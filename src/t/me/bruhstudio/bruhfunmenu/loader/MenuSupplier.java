package t.me.bruhstudio.bruhfunmenu.loader;

import org.bukkit.entity.Player;
import org.jetbrains.annotations.Nullable;
import t.me.bruhstudio.bruhfunmenu.menu.Menu;

public interface MenuSupplier {
   Menu createMenu(MenuConfig var1, Player var2, @Nullable Menu var3);
}
