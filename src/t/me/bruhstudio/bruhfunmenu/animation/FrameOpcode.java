package t.me.bruhstudio.bruhfunmenu.animation;

import java.util.function.Consumer;
import org.jetbrains.annotations.Nullable;
import t.me.bruhstudio.bruhfunmenu.menu.Menu;
import t.me.bruhstudio.bruhfunmenu.slot.SlotContent;

@FunctionalInterface
public interface FrameOpcode {
   void apply(SlotContent[] var1, Menu var2, Animator var3);

   default void visitItemIds(Consumer<String> var1) {
   }

   @Nullable
   default FrameOpcodes type() {
      return null;
   }
}
