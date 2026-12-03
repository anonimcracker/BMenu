package t.me.bruhstudio.bruhfunmenu.command;

import org.bukkit.entity.Player;
import t.me.bruhstudio.bruhfunmenu.handler.trace.EventTracer;

public interface PlayerContext {
   Player getPlayer();

   EventTracer tracer();
}
