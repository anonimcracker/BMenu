package t.me.bruhstudio.bruhfunmenu.command;

import java.io.Closeable;
import java.nio.charset.StandardCharsets;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import t.me.bruhstudio.bruhfunmenu.handler.trace.EventTracer;
import t.me.bruhstudio.bruhfunmenu.menu.Menu;
import t.me.bruhstudio.bruhfunmenu.slot.SlotContent;

public class ExecuteContext implements AutoCloseable, Closeable, PlayerContext {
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
   private static final Logger log = LoggerFactory.getLogger(_str_6603b1(0, 773680511));
   public static boolean ENABLE_TRACER = false;
   public Menu menu;
   @Nullable
   public SlotContent item;
   public final EventTracer tracer;
   @Nullable
   private StringBuilder tracerLog;
   private static String[] _c_efe7f7 = new String[7];
   private static byte[][] _b_6fda57 = new byte[7][];

   private ExecuteContext(Menu var1, String var2) {
      this(var1, null, var2);
   }

   private ExecuteContext(Menu var1, @Nullable SlotContent var2, @Nullable String var3) {
      this.menu = var1;
      this.item = var2;
      if (ENABLE_TRACER) {
         this.tracerLog = new StringBuilder();
         if (var3 != null) {
            this.tracerLog.append(var3).append(new String(new char[]{(char)(17992 ^ 17986)}));
         }

         this.tracer = EventTracer.performanceTracer(this.tracerLog);
      } else {
         this.tracer = EventTracer.NOP;
      }
   }

   public void flushTracer() {
      this._native_api_13();
   }

   public static ExecuteContext of(Menu var0) {
      return _native_api_14(var0);
   }

   public static ExecuteContext of(Menu var0, String var1) {
      return _native_api_15(var0, var1);
   }

   public static ExecuteContext of(Menu var0, @Nullable SlotContent var1) {
      return _native_api_16(var0, var1);
   }

   public static ExecuteContext of(Menu var0, @Nullable SlotContent var1, String var2) {
      return _native_api_17(var0, var1, var2);
   }

   @Override
   public void close() {
      this._native_api_18();
   }

   @Override
   public Player getPlayer() {
      return this._native_api_19();
   }

   @Override
   public EventTracer tracer() {
      return this._native_api_20();
   }

   static {
      _str_chunk_0();
      _sec_52738d();
   }

   private static void _sec_52738d() {
   }

   private static Logger _f_80be89() {
      return log;
   }

   private static String _str_6603b1(int var0, int var1) {
      String var2 = _c_efe7f7[var0];
      switch (var2 != null ? 1131459072 : 1778297286) {
         case 1131459072:
            return var2;
         case 1778297286:
            byte[] var3 = _b_6fda57[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -48,
               15,
               83,
               -29,
               40,
               -95,
               29,
               12,
               83,
               124,
               -5,
               -102,
               62,
               -68,
               113,
               -27,
               -30,
               -29,
               -2,
               -63,
               88,
               -62,
               41,
               -81,
               -117,
               -78,
               -82,
               26,
               -83,
               64,
               -60,
               -72
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 541492738 : -384872372) {
                  case -384872372:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_efe7f7[var0] = var7;
                     return var7;
                  case 541492738:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-1839971199) {
                        case -1839971199:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_6fda57[0] = new byte[]{-19, 16, 59, -91, 17, -71, 110, 111, 73, 127, -109};
      _b_6fda57[1] = new byte[]{-51, -89, 30, 54, 118, 28, 91, -43, 1, -113, -69, 78, 121, 5};
      _b_6fda57[2] = new byte[]{102, 0, 83, -104, -122, -86, 73, 119, -27, 102, -22, -17, -108, -69, 113, -114, 26, -21, -21, -70, -20, -39, 47, -40};
      _b_6fda57[3] = new byte[]{-36, 87, -102, 98, 103, -21, -62, -113, 2};
      _b_6fda57[4] = new byte[]{-4, 119, -10, -48, 75, -44, -69};
      _b_6fda57[5] = new byte[]{-48, 42, 56, -69, 60};
      _b_6fda57[6] = new byte[]{5, -56, 117, 16, -3, 103};
   }

   private void _native_api_13() {
      switch ((8264 * 8265 & 1) != 0 ? 2106292475 : 825956744) {
         case 825956744:
            switch (this.tracerLog != null ? 1461330717 : 2089569628) {
               case 1461330717:
                  _jvm_bridge_21()
                     .info(
                        new String(
                           new char[]{
                              (char)('눿' ^ '뉫'),
                              (char)('댖' ^ '덄'),
                              (char)('뙀' ^ '똁'),
                              (char)('쇇' ^ '솄'),
                              (char)('\ue991' ^ '\ue9d4'),
                              (char)(15613 ^ 15535),
                              (char)('율' ^ '윒'),
                              (char)(14276 ^ 14286),
                              (char)(11385 ^ 11266),
                              (char)('오' ^ '왙')
                           }
                        ),
                        this.tracerLog
                     );
               case 2089569628:
                  return;
               default:
                  throw null;
            }
         case 2106292475:
            throw null;
         default:
            throw null;
      }
   }

   private static ExecuteContext _native_api_14(Menu var0) {
      switch ((7925 * 7926 & 1) != 0 ? 726845092 : 395920245) {
         case 395920245:
            return _jvm_bridge_22(var0, (String)null);
         case 726845092:
            throw null;
         default:
            throw null;
      }
   }

   private static ExecuteContext _native_api_15(Menu var0, String var1) {
      switch ((8395 * 8396 & 1) != 0 ? 1603327941 : -1993957463) {
         case -1993957463:
            return new ExecuteContext(var0, var1);
         case 1603327941:
            throw null;
         default:
            throw null;
      }
   }

   private static ExecuteContext _native_api_16(Menu var0, SlotContent var1) {
      switch ((5769 * 5770 & 1) != 0 ? 1116040666 : 694310575) {
         case 694310575:
            return _jvm_bridge_23(var0, var1, null);
         case 1116040666:
            throw null;
         default:
            throw null;
      }
   }

   private static ExecuteContext _native_api_17(Menu var0, SlotContent var1, String var2) {
      switch ((8383 * 8384 & 1) != 0 ? -1417912256 : 678609210) {
         case -1417912256:
            throw null;
         case 678609210:
            return new ExecuteContext(var0, var1, var2);
         default:
            throw null;
      }
   }

   private void _native_api_18() {
      switch ((6903 * 6904 & 1) != 0 ? -26735150 : -1331115911) {
         case -1331115911:
            _jvm_bridge_24(this);
            return;
         case -26735150:
            throw null;
         default:
            throw null;
      }
   }

   private Player _native_api_19() {
      switch ((7718 * 7719 & 1) != 0 ? 989952766 : 229778504) {
         case 229778504:
            return this.menu.viewer();
         case 989952766:
            throw null;
         default:
            throw null;
      }
   }

   private EventTracer _native_api_20() {
      switch ((6810 * 6811 & 1) != 0 ? 138584034 : 2018185284) {
         case 138584034:
            throw null;
         case 2018185284:
            return this.tracer;
         default:
            throw null;
      }
   }

   private static Logger _jvm_bridge_21() {
      return _f_80be89();
   }

   private static ExecuteContext _jvm_bridge_22(Menu var0, String var1) {
      return of(var0, var1);
   }

   private static ExecuteContext _jvm_bridge_23(Menu var0, SlotContent var1, String var2) {
      return of(var0, var1, var2);
   }

   private static void _jvm_bridge_24(ExecuteContext var0) {
      var0.flushTracer();
   }
}
