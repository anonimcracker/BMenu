package t.me.bruhstudio.bruhfunmenu.slot;

import org.jetbrains.annotations.Nullable;
import t.me.bruhstudio.bruhfunmenu.menu.Menu;

public interface SlotBuilderSource {
   @Nullable
   SlotFactory resolveSlotBuilder(String var1, Menu var2);
}
