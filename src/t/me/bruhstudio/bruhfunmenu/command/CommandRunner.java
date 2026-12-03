package t.me.bruhstudio.bruhfunmenu.command;

import dev.by1337.cmd.Command;
import dev.by1337.cmd.CompiledCommand;
import java.util.List;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public interface CommandRunner<T> {
   Logger log = LoggerFactory.getLogger("BruhFunMenu");

   default void runCommands(T var1, List<String> var2) {
      for (String var4 : var2) {
         this.executeCommand((T)var1, var4);
      }
   }

   default void executeCommand(T var1, String var2) {
      try {
         this.getCommands().execute(var1, var2);
      } catch (Exception var4) {
         log.error("Failed to run command: {}", var2, var4);
      }
   }

   @Nullable
   default CompiledCommand<T> compile(String var1) {
      try {
         return this.getCommands().compile(var1);
      } catch (Exception var3) {
         log.error("Failed to run command: {}", var1, var3);
         return null;
      }
   }

   default void executeCommand(T var1, CompiledCommand<T> var2) {
      if (var2 != null) {
         try {
            var2.execute(var1);
         } catch (Exception var4) {
            log.error("Failed to run command: {}", var2.getSource(), var4);
         }
      }
   }

   Command<T> getCommands();
}
