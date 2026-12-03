package t.me.bruhstudio.bruhfunmenu.handler;

import dev.by1337.plc.PlaceholderApplier;
import dev.by1337.yaml.YamlValue;
import dev.by1337.yaml.codec.RecordYamlCodecBuilder;
import dev.by1337.yaml.codec.YamlCodec;
import dev.by1337.yaml.codec.RecordYamlCodecBuilder.Function3;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import t.me.bruhstudio.bruhfunmenu.command.Commands;
import t.me.bruhstudio.bruhfunmenu.command.PlayerContext;
import t.me.bruhstudio.bruhfunmenu.handler.trace.EventTracer;
import t.me.bruhstudio.bruhfunmenu.requirement.Requirement;
import t.me.bruhstudio.bruhfunmenu.yaml.dfu.kolbasa8702159346;

public class BreakableConditionalHandler implements MenuEventHandler {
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
   private static final YamlCodec<List<Requirement>> LIST_CODEC = Requirement.CODEC
      .listOf()
      .whenMap(YamlCodec.mapOf(YamlCodec.STRING, Requirement.CODEC).map(_lambda_bridge_10(), _lambda_bridge_11()));
   public static final YamlCodec<BreakableConditionalHandler> CODEC = RecordYamlCodecBuilder.mapOf(
         _lambda_bridge_12(),
         LIST_CODEC.fieldOf(_str_77f74e(3, -1575526982), _lambda_bridge_13()),
         Commands.CODEC.fieldOf(_str_77f74e(4, 7186196), _lambda_bridge_14(), Commands.EMPTY),
         Commands.CODEC.fieldOf(_str_77f74e(5, 1873191429), _lambda_bridge_15(), Commands.EMPTY)
      )
      .preDecode(kolbasa8702159346.kolbasa0682514397);
   private static final Logger log = LoggerFactory.getLogger(BreakableConditionalHandler.class);
   private final List<Requirement> handlers;
   private final Commands doCmds;
   private final Commands elseCmds;
   private static String[] _c_cbbbbd = new String[12];
   private static byte[][] _b_44fb4b = new byte[12][];

   public BreakableConditionalHandler(List<Requirement> var1, Commands var2, Commands var3) {
      this.handlers = var1;
      this.doCmds = var2;
      this.elseCmds = var3;
   }

   @Override
   public boolean test(PlayerContext var1, PlaceholderApplier var2) {
      return this._native_api_23(var1, var2);
   }

   @Override
   public YamlValue encode() {
      return this._native_api_24();
   }

   public Commands doCmds() {
      return this._native_api_25();
   }

   public Commands elseCmds() {
      return this._native_api_26();
   }

   public List<Requirement> handlers() {
      return this._native_api_27();
   }

   private static <T> T unsupported(String var0) {
      return _native_api_28(var0);
   }

   static {
      _str_chunk_0();
      _sec_758321();
   }

   private static Function _lambda_bridge_10() {
      return _jvm_bridge_31();
   }

   private static Function _lambda_bridge_11() {
      return _jvm_bridge_32();
   }

   private static Function3 _lambda_bridge_12() {
      return _jvm_bridge_33();
   }

   private static Function _lambda_bridge_13() {
      return _jvm_bridge_34();
   }

   private static Function _lambda_bridge_14() {
      return _jvm_bridge_35();
   }

   private static Function _lambda_bridge_15() {
      return _jvm_bridge_36();
   }

   private static void _sec_758321() {
   }

   private static Logger _f_b35ada() {
      return log;
   }

   private static YamlCodec _f_f59e03() {
      return CODEC;
   }

   private static String _str_77f74e(int var0, int var1) {
      String var2 = _c_cbbbbd[var0];
      switch (var2 != null ? 210430147 : -1856940003) {
         case -1856940003:
            byte[] var3 = _b_44fb4b[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -20,
               20,
               24,
               92,
               -100,
               7,
               70,
               -115,
               95,
               -116,
               -17,
               33,
               112,
               -38,
               73,
               -127,
               67,
               109,
               33,
               -102,
               -101,
               83,
               107,
               -57,
               -107,
               -106,
               -9,
               80,
               81,
               -88,
               -16,
               67
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -814922515 : -206868179) {
                  case -814922515:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-637999735) {
                        case -637999735:
                           continue;
                        default:
                           throw null;
                     }
                  case -206868179:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_cbbbbd[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         case 210430147:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_44fb4b[0] = new byte[]{66, 103, -124, 26, 79, 113, -124};
      _b_44fb4b[1] = new byte[]{12, -2, -11, -37, 117};
      _b_44fb4b[2] = new byte[]{
         26, -93, -81, 116, 73, -75, -72, -67, -128, 122, 82, 13, -91, 111, -4, -27, -127, -34, -114, -85, 66, -9, -48, -18, 64, 46, 93, 46, -63, 5, 83
      };
      _b_44fb4b[3] = new byte[]{36, 44, 126, -117, 79, 40, 52, 66, -128, -65, -116, -16};
      _b_44fb4b[4] = new byte[]{-100, -36};
      _b_44fb4b[5] = new byte[]{-116, -38, -51, 86};
      _b_44fb4b[6] = new byte[]{-115, 97, -126, -12, -66, 103, -41, 41, 113, -94, 120, -120, 75, -66};
      _b_44fb4b[7] = new byte[]{-64, -114, 88, 30, -88, -103, 82, -49, 115, 3, -66, 109, 64, 72, 9, -45, 33, -16, 116, -40, -75, -35, 45, -119};
      _b_44fb4b[8] = new byte[]{123, -78, 97, -96, 72, -77, 41, 115, -107};
      _b_44fb4b[9] = new byte[]{126, -104, 63, -50, 65, -122, 98};
      _b_44fb4b[10] = new byte[]{22, -32, -31, 107, 114};
      _b_44fb4b[11] = new byte[]{38, 5, -65, -128, 86, 23};
   }

   private boolean _native_api_23(PlayerContext var1, PlaceholderApplier var2) {
      if ((6903 * 6904 & 1) != 0) {
         throw null;
      } else {
         int var13;
         try (EventTracer.TracerDepth var3 = var1.tracer()
               .enter(
                  new String(
                     new char[]{
                        (char)(12543 ^ 12429),
                        (char)(6990 ^ 6955),
                        (char)('꜍' ^ 'ꝼ'),
                        (char)('鲴' ^ '鳁'),
                        (char)(26303 ^ 26326),
                        (char)('딀' ^ '땲'),
                        (char)(14995 ^ 15094),
                        (char)('뢎' ^ '룣'),
                        (char)(16061 ^ 16088),
                        (char)('ꄇ' ^ 'ꅩ'),
                        (char)(4510 ^ 4586),
                        (char)(21261 ^ 21374),
                        (char)('\ue001' ^ '\ue021'),
                        (char)(25316 ^ 25279)
                     }
                  ),
                  _str_77f74e(0, 2024887283)
               )) {
            int var4 = 884722690 ^ 884722691;
            Iterator var5 = this.handlers.iterator();

            while (var5.hasNext()) {
               Requirement var6 = (Requirement)var5.next();

               try {
                  if (!var6.test(var1, var2)) {
                     var4 = -58899441 + 58899441;
                     if (var6 instanceof ConditionalHandler var8) {
                        Commands var9 = _jvm_bridge_37(var8);
                        if (_jvm_bridge_38(var9)) {
                           var1.tracer().log(_str_77f74e(1, -427255678));
                           break;
                        }
                     }
                  } else if (var6 instanceof ConditionalHandler var7) {
                     Commands var14 = _jvm_bridge_39(var7);
                     if (_jvm_bridge_40(var14)) {
                        var1.tracer().log(_str_77f74e(1, -427255678));
                        break;
                     }
                  }
               } catch (Exception var11) {
                  _jvm_bridge_41().error(_str_77f74e(2, 1155454640), var6, var11);
               }

               if (var5.hasNext()) {
                  var1.tracer().log("");
               }
            }

            var3.result((boolean)var4);
            if (var4 != 0) {
               _jvm_bridge_42(this.doCmds, var1, var2);
            } else {
               _jvm_bridge_43(this.elseCmds, var1, var2);
            }

            var13 = var4;
         }

         return (boolean)var13;
      }
   }

   private YamlValue _native_api_24() {
      switch ((3357 * 3358 & 1) != 0 ? 653711284 : -1398957345) {
         case -1398957345:
            return _jvm_bridge_44().encode(this);
         case 653711284:
            throw null;
         default:
            throw null;
      }
   }

   private Commands _native_api_25() {
      switch ((3317 * 3318 & 1) != 0 ? 511524275 : 1978696833) {
         case 511524275:
            throw null;
         case 1978696833:
            return this.doCmds;
         default:
            throw null;
      }
   }

   private Commands _native_api_26() {
      switch ((1713 * 1714 & 1) != 0 ? 2007913161 : -1008022008) {
         case -1008022008:
            return this.elseCmds;
         case 2007913161:
            throw null;
         default:
            throw null;
      }
   }

   private List<Requirement> _native_api_27() {
      switch ((2031 * 2032 & 1) != 0 ? 1898272506 : -121216684) {
         case -121216684:
            return this.handlers;
         case 1898272506:
            throw null;
         default:
            throw null;
      }
   }

   private static <T> T _native_api_28(String var0) {
      switch ((3138 * 3139 & 1) != 0 ? -1261069586 : 557160016) {
         case -1261069586:
            throw null;
         case 557160016:
            throw new UnsupportedOperationException(var0);
         default:
            throw null;
      }
   }

   private static Map _native_api_29(List var0) {
      switch ((1504 * 1505 & 1) != 0 ? 614736600 : 418850878) {
         case 418850878:
            return (Map)_jvm_bridge_45(
               new String(
                  new char[]{
                     (char)(6008 ^ 5910),
                     (char)('鲾' ^ '鳑'),
                     (char)(14504 ^ 14472),
                     (char)(32665 ^ 32752),
                     (char)('Ꜵ' ^ 'ꝙ'),
                     (char)('\udc97' ^ '\udce7'),
                     (char)('\ued69' ^ '\ued05')
                  }
               )
            );
         case 614736600:
            throw null;
         default:
            throw null;
      }
   }

   private static List _native_api_30(Map var0) {
      switch ((9155 * 9156 & 1) != 0 ? -1728473721 : 1397471581) {
         case -1728473721:
            throw null;
         case 1397471581:
            return new ArrayList(var0.values());
         default:
            throw null;
      }
   }

   private static Function _jvm_bridge_31() {
      return var0 -> _native_api_30(var0);
   }

   private static Function _jvm_bridge_32() {
      return var0 -> _native_api_29(var0);
   }

   private static Function3 _jvm_bridge_33() {
      return BreakableConditionalHandler::new;
   }

   private static Function _jvm_bridge_34() {
      return BreakableConditionalHandler::handlers;
   }

   private static Function _jvm_bridge_35() {
      return BreakableConditionalHandler::doCmds;
   }

   private static Function _jvm_bridge_36() {
      return BreakableConditionalHandler::elseCmds;
   }

   private static Commands _jvm_bridge_37(ConditionalHandler var0) {
      return var0.elseCommands();
   }

   private static boolean _jvm_bridge_38(Commands var0) {
      return var0.isHasBreak();
   }

   private static Commands _jvm_bridge_39(ConditionalHandler var0) {
      return var0.doCommands();
   }

   private static boolean _jvm_bridge_40(Commands var0) {
      return var0.isHasBreak();
   }

   private static Logger _jvm_bridge_41() {
      return _f_b35ada();
   }

   private static boolean _jvm_bridge_42(Commands var0, PlayerContext var1, PlaceholderApplier var2) {
      return var0.test(var1, var2);
   }

   private static boolean _jvm_bridge_43(Commands var0, PlayerContext var1, PlaceholderApplier var2) {
      return var0.test(var1, var2);
   }

   private static YamlCodec _jvm_bridge_44() {
      return _f_f59e03();
   }

   private static Object _jvm_bridge_45(String var0) {
      return unsupported(var0);
   }
}
