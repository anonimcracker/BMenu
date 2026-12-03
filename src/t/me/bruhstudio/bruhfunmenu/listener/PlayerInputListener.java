package t.me.bruhstudio.bruhfunmenu.listener;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitTask;

public class PlayerInputListener implements Listener {
   public static final String $_00 = "      ###  #######";
   public static final String $_01 = "        ###############";
   public static final String $_02 = "          ################";
   public static final String $_03 = "          ###################";
   public static final String $_04 = "            ###################         #####";
   public static final String $_05 = "            #####################      ###";
   public static final String $_06 = "           #######################     ####          #";
   public static final String $_07 = "               ##################       #########    ##";
   public static final String $_08 = "                  ##############   ### ################";
   public static final String $_09 = "                  ##############   ###################";
   public static final String $_10 = "                  ##############    ###############";
   public static final String $_11 = "                        ########      ############";
   public static final String $_12 = "                         ########################";
   public static final String $_13 = "                              #################";
   public static final String $_14 = "          ##                #############";
   public static final String $_15 = "     ######              #################";
   public static final String $_16 = "        #              ###################";
   public static final String $_17 = "                      #####  ##############";
   public static final String $_18 = "                     ###   ##################";
   public static final String $_19 = "                    ###   ##########      ############";
   public static final String $_20 = "  #             #######   ############      ##########";
   public static final String $_21 = "  ##            ######   ###################     #";
   public static final String $_22 = "   ###                  ######################";
   public static final String $_23 = "     ####           ##########################";
   public static final String $_24 = "        ###############      #######   #####";
   public static final String $_25 = "                            ######     ####";
   public static final String $_26 = "                            ######   #####";
   public static final String $_27 = "                           ######    ########";
   public static final String $_28 = "                         ########      ########";
   public static final String $_29 = "                    ##########            #####";
   public static final String $_30 = "                    #####";
   public static final String $_31 = "                     ###";
   public static final String $_32 = "                      #####";
   public static final String $_33 = "                       ####";
   private final Plugin plugin;
   private final Map<UUID, Consumer<String>> playerInputs = new ConcurrentHashMap<>();
   private static String[] _c_389702;
   private static byte[][] _b_3a20af;

   public PlayerInputListener(Plugin var1) {
      this.plugin = var1;
      var1.getServer().getPluginManager().registerEvents(this, var1);
   }

   public void register(UUID var1, Consumer<String> var2) {
      this._native_api_18(var1, var2);
   }

   @EventHandler(
      ignoreCancelled = true,
      priority = EventPriority.LOWEST
   )
   public void on(AsyncPlayerChatEvent var1) {
      this._native_api_19(var1);
   }

   @EventHandler(
      ignoreCancelled = true,
      priority = EventPriority.LOWEST
   )
   public void on(PlayerCommandPreprocessEvent var1) {
      this._native_api_20(var1);
   }

   @EventHandler(
      ignoreCancelled = true,
      priority = EventPriority.LOWEST
   )
   public void on(PlayerQuitEvent var1) {
      this._native_api_21(var1);
   }

   public void close() {
      this._native_api_22();
   }

   private static Runnable _lambda_bridge_10(PlayerInputListener var0, UUID var1) {
      switch ((5144 * 5145 & 1) != 0 ? 1422672655 : 1161829657) {
         case 1161829657:
            return _jvm_bridge_27(var0, var1);
         case 1422672655:
            throw null;
         default:
            throw null;
      }
   }

   private static Consumer _lambda_bridge_11(BukkitTask var0, Consumer var1) {
      switch ((838 * 839 & 1) != 0 ? 78032052 : 1319160589) {
         case 78032052:
            throw null;
         case 1319160589:
            return _jvm_bridge_28(var0, var1);
         default:
            throw null;
      }
   }

   private static Runnable _lambda_bridge_12(Consumer var0, AsyncPlayerChatEvent var1) {
      switch ((3317 * 3318 & 1) != 0 ? 1774051720 : -433835161) {
         case -433835161:
            return _jvm_bridge_29(var0, var1);
         case 1774051720:
            throw null;
         default:
            throw null;
      }
   }

   private static Consumer _lambda_bridge_13() {
      return _jvm_bridge_30();
   }

   private static void _sec_e1fe1e() {
   }

   static {
      _native_clinit_31();
   }

   private static String _str_a1e99(int var0, int var1) {
      String var2 = _c_389702[var0];
      switch (var2 != null ? 234283051 : -1226762539) {
         case -1226762539:
            byte[] var3 = _b_3a20af[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -113, 46, 97, -78, 119, 54, 24, -80, -95, -1, -116, 8, 68, 118, -103, 60, -29, 10, 74, 28, -48, 35, -57, 24, -21, 100, 95, -52, 76, 98, -46, 10
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -1608666971 : -1599957606) {
                  case -1608666971:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-1488995654) {
                        case -1488995654:
                           continue;
                        default:
                           throw null;
                     }
                  case -1599957606:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_389702[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         case 234283051:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_3a20af[0] = new byte[]{-114, -9, -71, -58, 53, -6, -53, -56, -17, 125, 89, 125, 31, -66};
      _b_3a20af[1] = new byte[]{96, 4, -100, 84, -128, 24, -79, 86, 78, -64, 96, -32, -73, 84, 100, -54, 66, 39, -94, -6, 61, 29, 60, -14};
      _b_3a20af[2] = new byte[]{-58, -6, -63, -22, 125, -16, -82, -22, -75};
      _b_3a20af[3] = new byte[]{-116, -94, 28, 28, 59, -73, 102};
      _b_3a20af[4] = new byte[]{107, -33, 97, -70, -121};
      _b_3a20af[5] = new byte[]{55, 82, -66, -36, -49, 75};
   }

   private void _native_api_18(UUID var1, Consumer<String> var2) {
      switch ((1106 * 1107 & 1) != 0 ? 1007255796 : -963767463) {
         case -963767463:
            BukkitTask var3 = this.plugin
               .getServer()
               .getScheduler()
               .runTaskLater(this.plugin, _jvm_bridge_32(this, var1), -7661946079962469036L ^ -7661946079962468596L);
            Consumer var4 = this.playerInputs.put(var1, _jvm_bridge_33(var3, var2));
            switch (var4 != null ? 1480431987 : -511355505) {
               case 1480431987:
                  var4.accept(null);
               case -511355505:
                  return;
               default:
                  throw null;
            }
         case 1007255796:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_19(AsyncPlayerChatEvent var1) {
      switch ((6377 * 6378 & 1) != 0 ? -1458059867 : 210780947) {
         case -1458059867:
            throw null;
         case 210780947:
            Consumer var2 = this.playerInputs.remove(var1.getPlayer().getUniqueId());
            switch (var2 != null ? -47112232 : 358748176) {
               case -47112232:
                  var1.setCancelled((((130493769 ^ -130493768) + ((130493769 & -130493768) << 1)) != 0));
                  this.plugin.getServer().getScheduler().runTask(this.plugin, _jvm_bridge_34(var2, var1));
               case 358748176:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private void _native_api_20(PlayerCommandPreprocessEvent var1) {
      switch ((6151 * 6152 & 1) != 0 ? -364939861 : -303230263) {
         case -364939861:
            throw null;
         case -303230263:
            Consumer var2 = this.playerInputs.remove(var1.getPlayer().getUniqueId());
            switch (var2 != null ? 152564524 : -509131602) {
               case 152564524:
                  var1.setCancelled((((18506239 ^ -18506238) + ((18506239 & -18506238) << 1)) != 0));
                  var2.accept(var1.getMessage());
               case -509131602:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private void _native_api_21(PlayerQuitEvent var1) {
      switch ((8861 * 8862 & 1) != 0 ? -362450120 : -1072851938) {
         case -1072851938:
            Consumer var2 = this.playerInputs.remove(var1.getPlayer().getUniqueId());
            switch (var2 != null ? 1367768608 : -1416237994) {
               case 1367768608:
                  var2.accept(null);
               case -1416237994:
                  return;
               default:
                  throw null;
            }
         case -362450120:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_22() {
      switch ((4056 * 4057 & 1) != 0 ? -728322459 : 2119771099) {
         case -728322459:
            throw null;
         case 2119771099:
            HandlerList.unregisterAll(this);
            new ArrayList<>(this.playerInputs.values()).forEach(_jvm_bridge_35());
            this.playerInputs.clear();
            return;
         default:
            throw null;
      }
   }

   private static void _native_api_23(Consumer var0) {
      switch ((6560 * 6561 & 1) != 0 ? 2005103665 : -1780229366) {
         case -1780229366:
            var0.accept(null);
            return;
         case 2005103665:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_24(Consumer var0, AsyncPlayerChatEvent var1) {
      switch ((7441 * 7442 & 1) != 0 ? 1538791665 : -1320886436) {
         case -1320886436:
            var0.accept(var1.getMessage());
            return;
         case 1538791665:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_25(BukkitTask var0, Consumer var1, String var2) {
      switch ((8868 * 8869 & 1) != 0 ? 2016606305 : 1578954932) {
         case 1578954932:
            switch (!var0.isCancelled() ? 1589638821 : 828559266) {
               case 1589638821:
                  var0.cancel();
               case 828559266:
                  var1.accept(var2);
                  return;
               default:
                  throw null;
            }
         case 2016606305:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_26(UUID var1) {
      switch ((9140 * 9141 & 1) != 0 ? 1771044381 : 119773116) {
         case 119773116:
            Consumer var2 = this.playerInputs.remove(var1);
            switch (var2 != null ? -1665939445 : 1604373465) {
               case -1665939445:
                  var2.accept(null);
               case 1604373465:
                  return;
               default:
                  throw null;
            }
         case 1771044381:
            throw null;
         default:
            throw null;
      }
   }

   private static Runnable _jvm_bridge_27(PlayerInputListener var0, UUID var1) {
      return () -> this._native_api_26(var1);
   }

   private static Consumer _jvm_bridge_28(BukkitTask var0, Consumer var1) {
      return var2 -> _native_api_25(var0, var1, var2);
   }

   private static Runnable _jvm_bridge_29(Consumer var0, AsyncPlayerChatEvent var1) {
      return () -> _native_api_24(var0, var1);
   }

   private static Consumer _jvm_bridge_30() {
      return var0 -> _native_api_23(var0);
   }

   private static void _native_clinit_31() {
      _c_389702 = new String[6];
      _b_3a20af = new byte[6][];
      _str_chunk_0();
      _sec_e1fe1e();
   }

   private static Runnable _jvm_bridge_32(PlayerInputListener var0, UUID var1) {
      return _lambda_bridge_10(var0, var1);
   }

   private static Consumer _jvm_bridge_33(BukkitTask var0, Consumer var1) {
      return _lambda_bridge_11(var0, var1);
   }

   private static Runnable _jvm_bridge_34(Consumer var0, AsyncPlayerChatEvent var1) {
      return _lambda_bridge_12(var0, var1);
   }

   private static Consumer _jvm_bridge_35() {
      return _lambda_bridge_13();
   }
}
