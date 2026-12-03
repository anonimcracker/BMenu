package t.me.bruhstudio.bruhfunmenu.command;

import dev.by1337.cmd.Command;
import dev.by1337.cmd.CompiledCommand;
import dev.by1337.plc.PlaceholderApplier;
import dev.by1337.yaml.YamlValue;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import t.me.bruhstudio.bruhfunmenu.handler.MenuEventHandler;
import t.me.bruhstudio.bruhfunmenu.handler.trace.EventTracer;

public class MenuCommand implements MenuEventHandler {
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
   private static final Logger log = LoggerFactory.getLogger(MenuCommand.class);
   private final String source;
   @Nullable
   private CompiledCommand<ExecuteContext> compiled;
   private boolean canBeCompiled;
   private final boolean hasPlaceholders;
   private static String[] _c_1803b4 = new String[8];
   private static byte[][] _b_9998f6 = new byte[8][];

   public MenuCommand(String var1) {
      this.source = var1;
      this.hasPlaceholders = var1.contains(new String(new char[]{(char)(18304 ^ 18341)})) || var1.contains(new String(new char[]{(char)('쾅' ^ '쿾')}));
      this.canBeCompiled = !this.hasPlaceholders;
   }

   @Override
   public boolean test(PlayerContext var1, PlaceholderApplier var2) {
      return this._native_api_14(var1, var2);
   }

   public String source() {
      return this._native_api_15();
   }

   @Nullable
   public CompiledCommand<ExecuteContext> compiled() {
      return this._native_api_16();
   }

   public boolean canBeCompiled() {
      return this._native_api_17();
   }

   public boolean hasPlaceholders() {
      return this._native_api_18();
   }

   @Override
   public YamlValue encode() {
      return this._native_api_19();
   }

   @Override
   public String toString() {
      return this._native_api_20();
   }

   static {
      _str_chunk_0();
      _sec_1b0a84();
   }

   private static void _sec_1b0a84() {
   }

   private static String _str_e9ef94(int var0, int var1) {
      String var2 = _c_1803b4[var0];
      switch (var2 != null ? -460526949 : 330122900) {
         case -460526949:
            return var2;
         case 330122900:
            byte[] var3 = _b_9998f6[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -77,
               17,
               45,
               100,
               -105,
               110,
               96,
               -100,
               -100,
               -26,
               -60,
               39,
               46,
               49,
               64,
               101,
               -117,
               46,
               110,
               4,
               -78,
               -27,
               120,
               -18,
               -73,
               -52,
               -119,
               110,
               -101,
               -17,
               -40,
               -3
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 1282345208 : 1444152263) {
                  case 1282345208:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-1031092338) {
                        case -1031092338:
                           continue;
                        default:
                           throw null;
                     }
                  case 1444152263:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_1803b4[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_9998f6[0] = new byte[]{-6, 82, 4, 107, -127, 93, 77, -109, -102, -32, -19, 38, 39, 54, 100, 121, -99, 112};
      _b_9998f6[1] = new byte[]{84};
      _b_9998f6[2] = new byte[]{-81, 112, 101, 83, -56, 26, 35, -89, -49, -36, -127, 17, 104, 65};
      _b_9998f6[3] = new byte[]{-40, -58, -65, -71, -28, -67, -90, 65, -9, 36, 71, -12, 89, -18, -46, -88, -82, -2, -23, -39, -37, 38, -20, 63};
      _b_9998f6[4] = new byte[]{-10, 88, -62, 7, -111, 53, -103, -3, -124};
      _b_9998f6[5] = new byte[]{107, -62, 31, 120, 0, -80, 81};
      _b_9998f6[6] = new byte[]{24, 42, 66, -34, 40};
      _b_9998f6[7] = new byte[]{-37, 10, -100, 49, -1, 116};
   }

   private boolean _native_api_14(PlayerContext var1, PlaceholderApplier var2) {
      if ((8674 * 8675 & 1) != 0) {
         throw null;
      } else {
         ExecuteContext var3 = (ExecuteContext)var1;
         if (this.compiled != null) {
            EventTracer var10000 = _jvm_bridge_21(var3);
            String var10001 = new String(
               new char[]{
                  (char)('軭' ^ '躟'),
                  (char)(5866 ^ 5791),
                  (char)(19433 ^ 19335),
                  (char)(30678 ^ 30700),
                  (char)(30001 ^ 29969),
                  (char)('훐' ^ '훵'),
                  (char)('큲' ^ '퀁')
               }
            );
            Object[] var10002 = new Object[-1726696910 ^ -1726696909];
            var10002[(184310047 ^ -184310047) + ((184310047 & -184310047) << 1)] = this.source;

            try (EventTracer.TimingScope var4 = var10000.timing(var10001, var10002)) {
               var3.menu.executeCommand(var3, this.compiled);
            }
         } else if (this.canBeCompiled) {
            int var11 = this.source.indexOf((137318835 ^ -137318803) + ((137318835 & -137318803) << 1));
            String var5 = var11 == -262836624 + 262836623 ? this.source : this.source.substring(-551907798 ^ -551907798, var11);
            if (_jvm_bridge_22(var3.menu.getCommands()).containsKey(var5)) {
               this.compiled = var3.menu.compile(this.source);
            }

            this.canBeCompiled = ((839334066 ^ 839334066) != 0);
            _jvm_bridge_23(this, var3, var2);
         } else {
            EventTracer var13 = _jvm_bridge_24(var3);
            String var14 = new String(
               new char[]{
                  (char)(5716 ^ 5670),
                  (char)(10986 ^ 10911),
                  (char)(29891 ^ 29869),
                  (char)(26992 ^ 26954),
                  (char)('跤' ^ '跄'),
                  (char)('꒪' ^ '\ua48f'),
                  (char)('쩑' ^ '쨢')
               }
            );
            Object[] var15 = new Object[-15073308 + 15073309];
            var15[-243358652 + 243358652] = this.source;

            try (EventTracer.TimingScope var12 = var13.timing(var14, var15)) {
               if (this.hasPlaceholders) {
                  var3.menu.executeCommand(var3, var2.setPlaceholders(this.source));
               } else {
                  var3.menu.executeCommand(var3, this.source);
               }
            }
         }

         return ((1209623301 ^ 1209623300) != 0);
      }
   }

   private String _native_api_15() {
      switch ((5358 * 5359 & 1) != 0 ? 785458047 : 1540283689) {
         case 785458047:
            throw null;
         case 1540283689:
            return this.source;
         default:
            throw null;
      }
   }

   private CompiledCommand<ExecuteContext> _native_api_16() {
      switch ((8633 * 8634 & 1) != 0 ? 2089583351 : -680679707) {
         case -680679707:
            return this.compiled;
         case 2089583351:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_17() {
      switch ((6029 * 6030 & 1) != 0 ? -1107261748 : -275433155) {
         case -1107261748:
            throw null;
         case -275433155:
            return this.canBeCompiled;
         default:
            throw null;
      }
   }

   private boolean _native_api_18() {
      switch ((9631 * 9632 & 1) != 0 ? 290697018 : -1873543897) {
         case -1873543897:
            return this.hasPlaceholders;
         case 290697018:
            throw null;
         default:
            throw null;
      }
   }

   private YamlValue _native_api_19() {
      switch ((9706 * 9707 & 1) != 0 ? -906126384 : -695451705) {
         case -906126384:
            throw null;
         case -695451705:
            return _jvm_bridge_25(this.source);
         default:
            throw null;
      }
   }

   private String _native_api_20() {
      switch ((5168 * 5169 & 1) != 0 ? 1546717787 : -2091784946) {
         case -2091784946:
            String var10000 = this.source;
            String var10001 = String.valueOf(this.compiled);
            boolean var4 = this.hasPlaceholders;
            boolean var3 = this.canBeCompiled;
            String var2 = var10001;
            String var1 = var10000;
            return new String(
                  new char[]{
                     (char)('좚' ^ '죗'),
                     (char)('\udfd0' ^ '\udfb5'),
                     (char)(20808 ^ 20774),
                     (char)('\udff0' ^ '\udf85'),
                     (char)(7283 ^ 7216),
                     (char)(17726 ^ 17745),
                     (char)('쟜' ^ '잱'),
                     (char)(27883 ^ 27782),
                     (char)('츳' ^ '칒'),
                     (char)(4592 ^ 4510),
                     (char)(24479 ^ 24571),
                     (char)('릢' ^ '맙'),
                     (char)(28919 ^ 28804),
                     (char)('삩' ^ '샆'),
                     (char)(24503 ^ 24514),
                     (char)('ꔲ' ^ 'ꕀ'),
                     (char)('謪' ^ '證'),
                     (char)('벩' ^ '볌'),
                     (char)(23869 ^ 23808),
                     (char)(6574 ^ 6537)
                  }
               )
               + var1
               + new String(
                  new char[]{
                     (char)(22472 ^ 22511),
                     (char)(5016 ^ 5044),
                     (char)('芅' ^ '芥'),
                     (char)(12483 ^ 12448),
                     (char)('褨' ^ '襇'),
                     (char)('슭' ^ '싀'),
                     (char)(27467 ^ 27451),
                     (char)(24905 ^ 24864),
                     (char)('ꎑ' ^ 'ꏽ'),
                     (char)('蝷' ^ '蜒'),
                     (char)(16535 ^ 16627),
                     (char)('诏' ^ '诲')
                  }
               )
               + var2
               + new String(
                  new char[]{
                     (char)(25993 ^ 26021),
                     (char)(31830 ^ 31862),
                     (char)(4620 ^ 4719),
                     (char)('貗' ^ '賶'),
                     (char)(18663 ^ 18569),
                     (char)('쓂' ^ '쒀'),
                     (char)('鋇' ^ '銢'),
                     (char)('\ude4c' ^ '\ude0f'),
                     (char)('踤' ^ '蹋'),
                     (char)(10253 ^ 10336),
                     (char)(18405 ^ 18325),
                     (char)(20712 ^ 20609),
                     (char)(26662 ^ 26698),
                     (char)(14488 ^ 14589),
                     (char)(30662 ^ 30626),
                     (char)('숂' ^ '숿')
                  }
               )
               + var3
               + _str_e9ef94(0, 1849779045)
               + var4
               + _str_e9ef94(1, -260578662);
         case 1546717787:
            throw null;
         default:
            throw null;
      }
   }

   private static EventTracer _jvm_bridge_21(ExecuteContext var0) {
      return var0.tracer();
   }

   private static Map _jvm_bridge_22(Command var0) {
      return var0.getSubcommands();
   }

   private static boolean _jvm_bridge_23(MenuCommand var0, PlayerContext var1, PlaceholderApplier var2) {
      return var0.test(var1, var2);
   }

   private static EventTracer _jvm_bridge_24(ExecuteContext var0) {
      return var0.tracer();
   }

   private static YamlValue _jvm_bridge_25(Object var0) {
      return YamlValue.wrap(var0);
   }
}
