package t.me.bruhstudio.bruhfunmenu.requirement;

import dev.by1337.plc.PlaceholderApplier;
import dev.by1337.yaml.YamlMap;
import dev.by1337.yaml.YamlValue;
import dev.by1337.yaml.codec.DataResult;
import dev.by1337.yaml.codec.YamlCodec;
import dev.by1337.yaml.codec.DataResult.ThrowingFunction;
import dev.by1337.yaml.codec.schema.SchemaTypes;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import java.util.function.Function;
import java.util.function.Supplier;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import t.me.bruhstudio.bruhfunmenu.command.PlayerContext;
import t.me.bruhstudio.bruhfunmenu.handler.BreakableConditionalHandler;
import t.me.bruhstudio.bruhfunmenu.handler.ConditionalHandler;
import t.me.bruhstudio.bruhfunmenu.handler.FirstMatchHandler;
import t.me.bruhstudio.bruhfunmenu.requirement.legacy.kolbasa9305127846;
import t.me.bruhstudio.bruhfunmenu.yaml.codec.CodecSelector;
import t.me.bruhstudio.bruhfunmenu.yaml.codec.YamlTester;

@FunctionalInterface
public interface Requirement {
   YamlCodec<Requirement> CODEC = Requirement.Codec.allOf();
   Requirement TRUE = new Requirement() {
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
      private static String[] _c_69b4da;
      private static byte[][] _b_5e0a73;

      @Override
      public boolean test(PlayerContext var1, PlaceholderApplier var2) {
         return this._native_api_8(var1, var2);
      }

      @Override
      public String toString() {
         return this._native_api_9();
      }

      @NotNull
      @Override
      public Requirement compile() {
         return this._native_api_10();
      }

      private static void _sec_26159e() {
      }

      static {
         _native_clinit_11();
      }

      private static String _str_481671(int var0, int var1) {
         String var2 = _c_69b4da[var0];
         switch (var2 != null ? -559800298 : 241240556) {
            case -559800298:
               return var2;
            case 241240556:
               byte[] var3 = _b_5e0a73[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  93,
                  79,
                  95,
                  19,
                  100,
                  14,
                  -127,
                  99,
                  -84,
                  56,
                  97,
                  37,
                  41,
                  109,
                  56,
                  -71,
                  98,
                  115,
                  114,
                  -120,
                  -37,
                  95,
                  -90,
                  52,
                  -66,
                  -88,
                  -11,
                  -102,
                  -38,
                  -123,
                  57,
                  4
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? -1115566979 : -534184059) {
                     case -1115566979:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (-822306678) {
                           case -822306678:
                              continue;
                           default:
                              throw null;
                        }
                     case -534184059:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_69b4da[var0] = var7;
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
         _b_5e0a73[0] = new byte[]{51, 57, 40, 62, 73, 109, -3, 66, -115, 21, 27, 9, 29, 10};
         _b_5e0a73[1] = new byte[]{-10, 20, 18, -84, -41, 81, -104, -36, 7, 118, 61, -108, -98, 62, 117, 22, -121, 47, 42, 55, 114, 16, -19, -121};
         _b_5e0a73[2] = new byte[]{12, 73, 79, 18, 118, 26, -121, 96, -96};
         _b_5e0a73[3] = new byte[]{16, 3, -110, -28, 102, 79, 79};
         _b_5e0a73[4] = new byte[]{-101, -94, -17, 66, -74};
         _b_5e0a73[5] = new byte[]{80, 6, 49, 36, 105, 70};
      }

      private boolean _native_api_8(PlayerContext var1, PlaceholderApplier var2) {
         switch ((7977 * 7978 & 1) != 0 ? -1070121511 : 1957010050) {
            case -1070121511:
               throw null;
            case 1957010050:
               return ((-143989931 + 143989932) != 0);
            default:
               throw null;
         }
      }

      private String _native_api_9() {
         switch ((1026 * 1027 & 1) != 0 ? 442663825 : 1703065492) {
            case 442663825:
               throw null;
            case 1703065492:
               return new String(new char[]{(char)(29392 ^ 29348), (char)(5491 ^ 5377), (char)('택' ^ '킨'), (char)('\ueba4' ^ '\uebc1')});
            default:
               throw null;
         }
      }

      private Requirement _native_api_10() {
         switch ((9942 * 9943 & 1) != 0 ? 344882291 : -1753237074) {
            case -1753237074:
               return this;
            case 344882291:
               throw null;
            default:
               throw null;
         }
      }

      private static void _native_clinit_11() {
         _c_69b4da = new String[6];
         _b_5e0a73 = new byte[6][];
         _str_chunk_0();
         _sec_26159e();
      }
   };
   Requirement FALSE = new Requirement() {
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
      private static String[] _c_2bd91;
      private static byte[][] _b_f913d3;

      @Override
      public boolean test(PlayerContext var1, PlaceholderApplier var2) {
         return this._native_api_8(var1, var2);
      }

      @Override
      public String toString() {
         return this._native_api_9();
      }

      @NotNull
      @Override
      public Requirement compile() {
         return this._native_api_10();
      }

      private static void _sec_4b034c() {
      }

      static {
         _native_clinit_11();
      }

      private static String _str_2328dd(int var0, int var1) {
         String var2 = _c_2bd91[var0];
         switch (var2 != null ? -1327129995 : 1538331022) {
            case -1327129995:
               return var2;
            case 1538331022:
               byte[] var3 = _b_f913d3[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  81,
                  40,
                  -65,
                  -126,
                  -50,
                  -64,
                  -40,
                  40,
                  -62,
                  20,
                  76,
                  48,
                  40,
                  -74,
                  85,
                  13,
                  100,
                  59,
                  71,
                  -79,
                  -55,
                  116,
                  -103,
                  -6,
                  14,
                  -38,
                  -55,
                  -12,
                  -61,
                  -51,
                  -40,
                  127
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? -297034078 : 549360318) {
                     case -297034078:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (357067746) {
                           case 357067746:
                              continue;
                           default:
                              throw null;
                        }
                     case 549360318:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_2bd91[var0] = var7;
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
         _b_f913d3[0] = new byte[]{124, -73, -21, -85, -96, 74, -121, 13, -96, -48, 21, 24, 95, 56};
         _b_f913d3[1] = new byte[]{5, 38, -50, 57, -126, -54, -3, -109, -106, 15, 44, -123, 96, -80, 36, -90, 126, 50, 35, 10, -97, 110, -18, 77};
         _b_f913d3[2] = new byte[]{68, 75, -112, -121, -104, -79, -31, 47, -118};
         _b_f913d3[3] = new byte[]{-24, 71, 77, 113, 56, -94, 41};
         _b_f913d3[4] = new byte[]{-40, -37, 50, -41, 83};
         _b_f913d3[5] = new byte[]{-59, 51, -20, -79, 90, -38};
      }

      private boolean _native_api_8(PlayerContext var1, PlaceholderApplier var2) {
         switch ((3399 * 3400 & 1) != 0 ? -414691360 : 180651364) {
            case -414691360:
               throw null;
            case 180651364:
               return ((-380433942 ^ -380433942) != 0);
            default:
               throw null;
         }
      }

      private String _native_api_9() {
         switch ((7862 * 7863 & 1) != 0 ? 1536491095 : 925646431) {
            case 925646431:
               return new String(
                  new char[]{(char)('딂' ^ '땤'), (char)(31121 ^ 31216), (char)(20741 ^ 20841), (char)(32475 ^ 32424), (char)('\ue375' ^ '\ue310')}
               );
            case 1536491095:
               throw null;
            default:
               throw null;
         }
      }

      private Requirement _native_api_10() {
         switch ((446 * 447 & 1) != 0 ? -1414225287 : 838381241) {
            case -1414225287:
               throw null;
            case 838381241:
               return this;
            default:
               throw null;
         }
      }

      private static void _native_clinit_11() {
         _c_2bd91 = new String[6];
         _b_f913d3 = new byte[6][];
         _str_chunk_0();
         _sec_4b034c();
      }
   };

   boolean test(PlayerContext var1, PlaceholderApplier var2);

   @Nullable
   default Requirement compile() {
      return null;
   }

   default YamlValue encode() {
      return YamlValue.wrap(this.toString());
   }

   public static class Codec {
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
      public static final YamlCodec<Requirement> ANY_OF = codec(false);
      public static final YamlCodec<Requirement> ALL_OF = codec(true);
      private static final YamlCodec<Requirement> FROM_STRING = YamlCodec.of(_lambda_bridge_30(), _lambda_bridge_31(), SchemaTypes.ANY);
      private static String[] _c_b47ada = new String[25];
      private static byte[][] _b_357588 = new byte[25][];

      public static YamlCodec<Requirement> allOf() {
         return _native_api_39();
      }

      public static YamlCodec<Requirement> oneOf() {
         return _native_api_40();
      }

      public static YamlCodec<Requirement> codec(boolean var0) {
         return _native_api_41(var0);
      }

      public static DataResult<Requirement> readLegacyType(YamlValue var0) {
         return _native_api_42(var0);
      }

      public static Requirement allOf(List<Requirement> var0) {
         return _native_api_43(var0);
      }

      public static Requirement oneOf(List<Requirement> var0) {
         return _native_api_44(var0);
      }

      static Requirement of(List<Requirement> var0, boolean var1) {
         return _native_api_45(var0, var1);
      }

      private static DataResult<Requirement> fromString(String var0) {
         return _native_api_46(var0);
      }

      static {
         _str_chunk_0();
         _str_chunk_1();
         _sec_627f01();
      }

      private static Function _lambda_bridge_19(boolean var0) {
         return _jvm_bridge_56(var0);
      }

      private static ThrowingFunction _lambda_bridge_20() {
         return _jvm_bridge_57();
      }

      private static ThrowingFunction _lambda_bridge_21() {
         return _jvm_bridge_58();
      }

      private static Function _lambda_bridge_22() {
         return _jvm_bridge_59();
      }

      private static Supplier _lambda_bridge_23() {
         return _jvm_bridge_60();
      }

      private static Supplier _lambda_bridge_24() {
         return _jvm_bridge_61();
      }

      private static Supplier _lambda_bridge_25() {
         return _jvm_bridge_62();
      }

      private static Supplier _lambda_bridge_26() {
         return _jvm_bridge_63();
      }

      private static Function _lambda_bridge_27() {
         return _jvm_bridge_64();
      }

      private static ThrowingFunction _lambda_bridge_28() {
         return _jvm_bridge_65();
      }

      private static ThrowingFunction _lambda_bridge_29() {
         return _jvm_bridge_66();
      }

      private static Function _lambda_bridge_30() {
         return _jvm_bridge_67();
      }

      private static Function _lambda_bridge_31() {
         return _jvm_bridge_68();
      }

      private static void _sec_627f01() {
      }

      private static YamlCodec _f_c390cd() {
         return ALL_OF;
      }

      private static YamlCodec _f_b354ab() {
         return ANY_OF;
      }

      private static YamlCodec _f_55c21e() {
         return FROM_STRING;
      }

      private static String _str_17e49(int var0, int var1) {
         String var2 = _c_b47ada[var0];
         switch (var2 != null ? 964959925 : 1851633063) {
            case 964959925:
               return var2;
            case 1851633063:
               byte[] var3 = _b_357588[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  43,
                  -46,
                  74,
                  24,
                  89,
                  -120,
                  8,
                  -115,
                  -111,
                  -87,
                  -36,
                  -7,
                  28,
                  6,
                  -91,
                  -119,
                  -1,
                  -20,
                  98,
                  112,
                  69,
                  85,
                  20,
                  12,
                  73,
                  -100,
                  101,
                  94,
                  -10,
                  14,
                  114,
                  -118
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? 1321612676 : -1648993052) {
                     case -1648993052:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_b47ada[var0] = var7;
                        return var7;
                     case 1321612676:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (-242252471) {
                           case -242252471:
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
         _b_357588[0] = new byte[]{62, -66, -21, 60};
         _b_357588[1] = new byte[]{-55, -127, -62, -76, -72};
         _b_357588[2] = new byte[]{43, -32, -121};
         _b_357588[3] = new byte[]{22, 2, 94, -16};
         _b_357588[4] = new byte[]{-27};
         _b_357588[5] = new byte[]{-20};
         _b_357588[6] = new byte[]{50, 78, -76, -98, 76, 8};
         _b_357588[7] = new byte[]{112, -26, 120, 107, 81, -80, 38};
         _b_357588[8] = new byte[]{110, -69, 68, -51, 22};
         _b_357588[9] = new byte[]{55, 8, 15, -79, 1, 88};
         _b_357588[10] = new byte[]{-34, 49, -63, 2, -73, 124, -105, -113, 115, 65, 82, -27};
         _b_357588[11] = new byte[]{-103, 33};
         _b_357588[12] = new byte[]{-53, -125, 44, 92, -66, -38};
         _b_357588[13] = new byte[]{78, 62, 101, 48, 57, 110};
         _b_357588[14] = new byte[]{-10, 112, -13, -99, -116};
      }

      private static void _str_chunk_1() {
         _b_357588[15] = new byte[]{-36, -12, -69, 83, -89};
         _b_357588[16] = new byte[]{-51, 117};
         _b_357588[17] = new byte[]{3, 97, 70, -67};
         _b_357588[18] = new byte[]{-42, 97, 26, 37, -84, 32};
         _b_357588[19] = new byte[]{38, 99, -32, -126, 23, 44, -87, 27, -45, 67, 123, 98, 75, -90};
         _b_357588[20] = new byte[]{-31, -40, -71, 108, -117, -122, -81, -7, 91, -74, 62, -125, -54, 4, 86, -19, 123, -31, -124, 4, -115, 75, -31, 116};
         _b_357588[21] = new byte[]{-49, 110, 103, -42, -2, 38, 51, 65, 40};
         _b_357588[22] = new byte[]{30, 121, 57, -92, 35, 46, 120};
         _b_357588[23] = new byte[]{118, 3, 0, 14, 16};
         _b_357588[24] = new byte[]{-115, -46, -34, -28, -1, -119};
      }

      private static YamlCodec<Requirement> _native_api_39() {
         switch ((4583 * 4584 & 1) != 0 ? 770694651 : -791733471) {
            case -791733471:
               return _jvm_bridge_69();
            case 770694651:
               throw null;
            default:
               throw null;
         }
      }

      private static YamlCodec<Requirement> _native_api_40() {
         switch ((5362 * 5363 & 1) != 0 ? 72535702 : -1543871093) {
            case -1543871093:
               return _jvm_bridge_70();
            case 72535702:
               throw null;
            default:
               throw null;
         }
      }

      private static YamlCodec<Requirement> _native_api_41(boolean var0) {
         switch ((8064 * 8065 & 1) != 0 ? 1877031564 : 2101974562) {
            case 1877031564:
               throw null;
            case 2101974562:
               return _jvm_bridge_72(_jvm_bridge_71(var0));
            default:
               throw null;
         }
      }

      private static DataResult<Requirement> _native_api_42(YamlValue var0) {
         switch ((2495 * 2496 & 1) != 0 ? 1394561284 : -464342721) {
            case -464342721:
               return _jvm_bridge_73(var0).flatMap(_jvm_bridge_74());
            case 1394561284:
               throw null;
            default:
               throw null;
         }
      }

      private static Requirement _native_api_43(List<Requirement> var0) {
         switch ((9996 * 9997 & 1) != 0 ? 630274541 : 194047176) {
            case 194047176:
               return _jvm_bridge_75(var0, (((192800870 ^ -192800869) + ((192800870 & -192800869) << 1)) != 0));
            case 630274541:
               throw null;
            default:
               throw null;
         }
      }

      private static Requirement _native_api_44(List<Requirement> var0) {
         switch ((5684 * 5685 & 1) != 0 ? -15667968 : 1740755620) {
            case -15667968:
               throw null;
            case 1740755620:
               return _jvm_bridge_76(var0, (((43760308 ^ -43760308) + ((43760308 & -43760308) << 1)) != 0));
            default:
               throw null;
         }
      }

      private static Requirement _native_api_45(final List<Requirement> var0, final boolean var1) {
         switch ((740 * 741 & 1) != 0 ? 806306153 : 1111422376) {
            case 806306153:
               throw null;
            case 1111422376:
               return switch (var0.isEmpty() ? 1734554938 : -375872) {
                  case -375872 -> new Requirement() {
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
                  private static String[] _c_92dd7e;
                  private static byte[][] _b_a40fb1;

                  @Override
                  public boolean test(PlayerContext var1x, PlaceholderApplier var2) {
                     return this._native_api_9(var1x, var2);
                  }

                  @Override
                  public YamlValue encode() {
                     return this._native_api_10();
                  }

                  private static void _sec_b2bf07() {
                  }

                  static {
                     _native_clinit_11();
                  }

                  private static String _str_f81ee4(int var0x, int var1x) {
                     String var2 = _c_92dd7e[var0x];
                     switch (var2 != null ? 1515288816 : 623144482) {
                        case 623144482:
                           byte[] var3 = _b_a40fb1[var0x];
                           byte[] var4 = new byte[var3.length];
                           byte[] var5 = new byte[]{
                              -30,
                              -125,
                              90,
                              117,
                              -80,
                              -109,
                              -127,
                              -102,
                              -75,
                              -96,
                              -124,
                              -19,
                              57,
                              20,
                              -78,
                              -15,
                              -27,
                              106,
                              -92,
                              106,
                              -101,
                              -17,
                              -115,
                              13,
                              -55,
                              -28,
                              24,
                              -116,
                              -96,
                              73,
                              113,
                              -81
                           };
                           int var6 = 0;

                           while (true) {
                              switch (var6 < var3.length ? 971484653 : 1935963416) {
                                 case 971484653:
                                    var4[var6] = (byte)(var3[var6] ^ var1x >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                                    var6++;
                                    switch (-344368937) {
                                       case -344368937:
                                          continue;
                                       default:
                                          throw null;
                                    }
                                 case 1935963416:
                                    String var7 = new String(var4, StandardCharsets.UTF_8);
                                    _c_92dd7e[var0x] = var7;
                                    return var7;
                                 default:
                                    throw null;
                              }
                           }
                        case 1515288816:
                           return var2;
                        default:
                           throw null;
                     }
                  }

                  private static void _str_chunk_0() {
                     _b_a40fb1[0] = new byte[]{110, -88, -115, 61, 127, -83, 93, -34, 118, -48, 94, -92, -17, 46};
                     _b_a40fb1[1] = new byte[]{-31, -41, -74, -81, -85, -61, 57, 64, -74, -31, 121, 57, 38, 72, 94, 59, -88, 57, 93, -80, -102, -81, 103, -37};
                     _b_a40fb1[2] = new byte[]{-5, 88, -23, 17, -22, 90, 36, -4, -15};
                     _b_a40fb1[3] = new byte[]{48, 43, 55, -25, 45, 54, -17};
                     _b_a40fb1[4] = new byte[]{-52, 70, 75, 65, -118};
                     _b_a40fb1[5] = new byte[]{10, -44, -108, 39, 88, -59};
                  }

                  private boolean _native_api_9(PlayerContext var1x, PlaceholderApplier var2) {
                     switch ((6043 * 6044 & 1) != 0 ? -305442205 : 32806506) {
                        case -305442205:
                           throw null;
                        case 32806506:
                           switch (var1 ? 625699582 : -1478011720) {
                              case -1478011720:
                                 Iterator var5 = var0.iterator();

                                 while (true) {
                                    switch (var5.hasNext() ? 1231653860 : -1738162017) {
                                       case -1738162017:
                                          return ((-191642727 + 191642727) != 0);
                                       case 1231653860:
                                          Requirement var6 = (Requirement)var5.next();
                                          switch (var6.test(var1x, var2) ? 2015257443 : -1797861706) {
                                             case -1797861706:
                                                switch (1357553168) {
                                                   case 1357553168:
                                                      continue;
                                                   default:
                                                      throw null;
                                                }
                                             case 2015257443:
                                                return ((-1523923115 ^ -1523923116) != 0);
                                             default:
                                                throw null;
                                          }
                                       default:
                                          throw null;
                                    }
                                 }
                              case 625699582:
                                 Iterator var3 = var0.iterator();

                                 while (true) {
                                    switch (var3.hasNext() ? 1246873730 : -1761926750) {
                                       case -1761926750:
                                          return ((-172142722 + 172142723) != 0);
                                       case 1246873730:
                                          Requirement var4 = (Requirement)var3.next();
                                          switch (!var4.test(var1x, var2) ? -1878036936 : -2084298512) {
                                             case -2084298512:
                                                switch (2031793895) {
                                                   case 2031793895:
                                                      continue;
                                                   default:
                                                      throw null;
                                                }
                                             case -1878036936:
                                                return ((-360706526 ^ -360706526) != 0);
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
                        default:
                           throw null;
                     }
                  }

                  private YamlValue _native_api_10() {
                     switch ((2893 * 2894 & 1) != 0 ? -663808707 : 28810453) {
                        case -663808707:
                           throw null;
                        case 28810453:
                           ArrayList var1x = new ArrayList();
                           Iterator var2 = var0.iterator();

                           while (true) {
                              switch (var2.hasNext() ? -2045020011 : 224480363) {
                                 case -2045020011:
                                    Requirement var3 = (Requirement)var2.next();
                                    var1x.add(_jvm_bridge_12(var3.encode()));
                                    switch (-871118532) {
                                       case -871118532:
                                          continue;
                                       default:
                                          throw null;
                                    }
                                 case 224480363:
                                    switch (var1 ? 302096967 : 1273440763) {
                                       case 302096967:
                                          return _jvm_bridge_13(var1x);
                                       case 1273440763:
                                          LinkedHashMap var4 = new LinkedHashMap();
                                          var4.put(
                                             new String(
                                                new char[]{
                                                   (char)('\ue5cc' ^ '\ue5ad'),
                                                   (char)(28833 ^ 28879),
                                                   (char)('鹊' ^ '鸳'),
                                                   (char)(20763 ^ 20820),
                                                   (char)('컻' ^ '캝')
                                                }
                                             ),
                                             Boolean.valueOf((((130117900 ^ -130117899) + ((130117900 & -130117899) << 1)) != 0))
                                          );
                                          var4.put(
                                             new String(
                                                new char[]{
                                                   (char)(12918 ^ 12821),
                                                   (char)('ꐬ' ^ 'ꑄ'),
                                                   (char)(14291 ^ 14262),
                                                   (char)(17195 ^ 17224),
                                                   (char)('\ude84' ^ '\udeef'),
                                                   (char)('鐖' ^ '鑥')
                                                }
                                             ),
                                             var1x
                                          );
                                          return _jvm_bridge_14(var4);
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

                  private static void _native_clinit_11() {
                     _c_92dd7e = new String[6];
                     _b_a40fb1 = new byte[6][];
                     _str_chunk_0();
                     _sec_b2bf07();
                  }

                  private static Object _jvm_bridge_12(YamlValue var0x) {
                     return var0x.getRaw();
                  }

                  private static YamlValue _jvm_bridge_13(Object var0x) {
                     return YamlValue.wrap(var0x);
                  }

                  private static YamlValue _jvm_bridge_14(Object var0x) {
                     return YamlValue.wrap(var0x);
                  }
               };
                  case 1734554938 -> {
                     yield Requirement.TRUE;
                     switch (356059219) {
                        case 356059219:
                        default:
                           throw null;
                     }
                  }
                  default -> throw null;
               };
            default:
               throw null;
         }
      }

      private static DataResult<Requirement> _native_api_46(String var0) {
         switch ((1330 * 1331 & 1) != 0 ? -666680837 : -730583895) {
            case -730583895:
               switch (var0.equalsIgnoreCase(_str_17e49(0, 1104420449)) ? 322338832 : -1554587900) {
                  case -1554587900:
                     switch (var0.equalsIgnoreCase(_str_17e49(1, -538692988)) ? 1606011598 : -266964467) {
                        case -266964467:
                           switch (!var0.startsWith(_str_17e49(2, 2109625192)) ? 722035683 : 707109638) {
                              case 722035683:
                                 switch (var0.startsWith(_str_17e49(3, -1686783972)) ? -604643114 : -622992544) {
                                    case -622992544:
                                       switch (!var0.startsWith(_str_17e49(6, -190842505)) ? -2108102823 : 1580187361) {
                                          case -2108102823:
                                             switch (var0.startsWith(_str_17e49(7, 307714682)) ? 365167602 : -127611299) {
                                                case -127611299:
                                                   switch (!var0.startsWith(_str_17e49(8, -1335292873)) ? 1082241722 : -1595737634) {
                                                      case 1082241722:
                                                         switch (!var0.startsWith(_str_17e49(9, -836720579)) ? 1914662594 : 337029942) {
                                                            case 337029942:
                                                               break;
                                                            case 1914662594:
                                                               String[] var1 = var0.split(_str_17e49(5, 1455885287));
                                                               switch (var1.length == (265483397 ^ -265483394) + ((265483397 & -265483394) << 1)
                                                                  ? 373025471
                                                                  : 24129208) {
                                                                  case 24129208:
                                                                     return _jvm_bridge_85(new MathRequirement(var0));
                                                                  case 373025471:
                                                                     StringsRequirement.Operation var2 = _jvm_bridge_82(var1[651088923 ^ 651088922]);

                                                                     return switch (var2 == null ? -743425532 : 1731659454) {
                                                                        case -743425532 -> {
                                                                           yield _jvm_bridge_83(new MathRequirement(var0));
                                                                           switch (-2015872605) {
                                                                              case -2015872605:
                                                                              default:
                                                                                 throw null;
                                                                           }
                                                                        }
                                                                        case 1731659454 -> _jvm_bridge_84(
                                                                        new StringsRequirement(
                                                                           var2,
                                                                           var1[(249445676 ^ -249445676) + ((249445676 & -249445676) << 1)],
                                                                           var1[(78704330 ^ -78704328) + ((78704330 & -78704328) << 1)]
                                                                        )
                                                                     );
                                                                        default -> throw null;
                                                                     };
                                                                  default:
                                                                     throw null;
                                                               }
                                                            default:
                                                               throw null;
                                                         }
                                                      case -1595737634:
                                                         String[] var3 = var0.split(_str_17e49(5, 1455885287));
                                                         return _jvm_bridge_86(
                                                            new RegexRequirement(
                                                               var0.startsWith(_str_17e49(4, 957322735)),
                                                               var3[(155615491 ^ -155615490) + ((155615491 & -155615490) << 1)],
                                                               var3[(234203507 ^ -234203505) + ((234203507 & -234203505) << 1)]
                                                            )
                                                         );
                                                      default:
                                                         throw null;
                                                   }
                                                case 365167602:
                                                   break;
                                                default:
                                                   throw null;
                                             }
                                          case 1580187361:
                                             return NearbyRequirement.CODEC.decode(_jvm_bridge_80(var0)).flatMap(_jvm_bridge_81());
                                          default:
                                             throw null;
                                       }
                                    case -604643114:
                                       break;
                                    default:
                                       throw null;
                                 }
                              case 707109638:
                                 return _jvm_bridge_79(
                                    new PermissionRequirement(
                                       var0.startsWith(_str_17e49(4, 957322735)), var0.split(_str_17e49(5, 1455885287))[-984722696 ^ -984722695]
                                    )
                                 );
                              default:
                                 throw null;
                           }
                        case 1606011598:
                           return _jvm_bridge_78(Requirement.FALSE);
                        default:
                           throw null;
                     }
                  case 322338832:
                     return _jvm_bridge_77(Requirement.TRUE);
                  default:
                     throw null;
               }
            case -666680837:
               throw null;
            default:
               throw null;
         }
      }

      private static DataResult _native_api_47(YamlMap var0) {
         switch ((2630 * 2631 & 1) != 0 ? -1261381377 : 2085757497) {
            case -1261381377:
               throw null;
            case 2085757497:
               boolean var1 = Objects.equals(
                  Boolean.valueOf(((-234737128 + 234737129) != 0)),
                  _jvm_bridge_87(
                     var0, new String(new char[]{(char)('튞' ^ '틿'), (char)(15419 ^ 15445), (char)('虞' ^ '蘧'), (char)('\ue9a2' ^ '\ue9ed'), (char)('쵓' ^ '촵')})
                  )
               );

               return switch (var1 ? 1699514364 : 83732572) {
                  case 83732572 -> _jvm_bridge_90()
                  .decode(
                     _jvm_bridge_91(
                        var0,
                        new String(
                           new char[]{
                              (char)(26218 ^ 26121), (char)(12656 ^ 12568), (char)(30334 ^ 30235), (char)(10476 ^ 10383), (char)('訣' ^ '詈'), (char)('샿' ^ '삌')
                           }
                        )
                     )
                  );
                  case 1699514364 -> {
                     yield _jvm_bridge_88()
                        .decode(
                           _jvm_bridge_89(
                              var0,
                              new String(
                                 new char[]{
                                    (char)(25835 ^ 25736),
                                    (char)(4736 ^ 4840),
                                    (char)(25149 ^ 25176),
                                    (char)(30194 ^ 30097),
                                    (char)(11159 ^ 11260),
                                    (char)(19627 ^ 19672)
                                 }
                              )
                           )
                        );
                     switch (1630843185) {
                        case 1630843185:
                        default:
                           throw null;
                     }
                  }
                  default -> throw null;
               };
            default:
               throw null;
         }
      }

      private static YamlCodec _native_api_48(final boolean var0, final YamlCodec var1) {
         switch ((1888 * 1889 & 1) != 0 ? -1996712471 : -1931617344) {
            case -1996712471:
               throw null;
            case -1931617344:
               CodecSelector var10000 = _jvm_bridge_94(new CodecSelector(_jvm_bridge_92()), YamlTester.IF_PRIMITIVE, _jvm_bridge_93());
               String[] var10001 = new String[(220800942 ^ -220800941) + ((220800942 & -220800941) << 1)];
               var10001[1137956363 ^ 1137956363] = _str_17e49(10, 1878689415);
               var10000 = _jvm_bridge_98(var10000, _jvm_bridge_95(var10001), _jvm_bridge_97(_jvm_bridge_96()));
               var10001 = new String[-226074862 + 226074866];
               var10001[-606312942 ^ -606312942] = _str_17e49(11, -1917741605);
               var10001[-25933309 + 25933310] = _str_17e49(12, 726349705);
               var10001[1031351880 ^ 1031351882] = _str_17e49(13, 1224903180);
               var10001[-768305066 ^ -768305067] = _str_17e49(14, -421737794);
               var10000 = _jvm_bridge_102(var10000, _jvm_bridge_99(var10001), _jvm_bridge_101(_jvm_bridge_100()));
               var10001 = new String[-1268236843 ^ -1268236844];
               var10001[-110535437 + 110535437] = _str_17e49(15, 76826776);
               var10000 = _jvm_bridge_106(var10000, _jvm_bridge_103(var10001), _jvm_bridge_105(_jvm_bridge_104()));
               var10001 = new String[-640507288 ^ -640507287];
               var10001[1941614819 ^ 1941614819] = _str_17e49(16, -1566259070);
               var10000 = _jvm_bridge_110(var10000, _jvm_bridge_107(var10001), _jvm_bridge_109(_jvm_bridge_108()));
               var10001 = new String[(188466345 ^ -188466344) + ((188466345 & -188466344) << 1)];
               var10001[1614320179 ^ 1614320179] = _str_17e49(17, -1065563556);
               var10000 = _jvm_bridge_113(var10000, _jvm_bridge_111(var10001), _jvm_bridge_112());
               var10001 = new String[-233223553 + 233223554];
               var10001[(134731267 ^ -134731267) + ((134731267 & -134731267) << 1)] = _str_17e49(18, 1580587934);
               return _jvm_bridge_116(
                  _jvm_bridge_115(
                     var10000,
                     _jvm_bridge_114(var10001),
                     new YamlCodec<Requirement>() {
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
                        private static String[] _c_fb6bd9;
                        private static byte[][] _b_5bb279;

                        public DataResult<Requirement> decode(YamlValue var1) {
                           return this._native_api_8(var1);
                        }

                        private static void _sec_206974() {
                        }

                        static {
                           _native_clinit_9();
                        }

                        private static String _str_8b169c(int var0, int var1) {
                           String var2 = _c_fb6bd9[var0];
                           switch (var2 != null ? -1253777892 : -1941241147) {
                              case -1941241147:
                                 byte[] var3 = _b_5bb279[var0];
                                 byte[] var4 = new byte[var3.length];
                                 byte[] var5 = new byte[]{
                                    -35,
                                    47,
                                    62,
                                    -42,
                                    -79,
                                    -1,
                                    55,
                                    3,
                                    -90,
                                    51,
                                    -44,
                                    -114,
                                    -22,
                                    -105,
                                    72,
                                    108,
                                    6,
                                    -16,
                                    -74,
                                    -63,
                                    -23,
                                    71,
                                    118,
                                    112,
                                    50,
                                    27,
                                    51,
                                    92,
                                    -119,
                                    -116,
                                    -105,
                                    57
                                 };
                                 int var6 = 0;

                                 while (true) {
                                    switch (var6 < var3.length ? -1834926670 : 1738590012) {
                                       case -1834926670:
                                          var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                                          var6++;
                                          switch (-404542523) {
                                             case -404542523:
                                                continue;
                                             default:
                                                throw null;
                                          }
                                       case 1738590012:
                                          String var7 = new String(var4, StandardCharsets.UTF_8);
                                          _c_fb6bd9[var0] = var7;
                                          return var7;
                                       default:
                                          throw null;
                                    }
                                 }
                              case -1253777892:
                                 return var2;
                              default:
                                 throw null;
                           }
                        }

                        private static void _str_chunk_0() {
                           _b_5bb279[0] = new byte[]{-108, 86, -97, -62, -69, -109, -99, 27, -96, 17, 120, -101, -7, -1};
                           _b_5bb279[1] = new byte[]{
                              -27, 41, -72, 80, -111, -3, -27, -123, -98, 32, 67, 6, -50, -103, -50, -6, 112, -15, 37, 71, -45, 85, -10, -6
                           };
                           _b_5bb279[2] = new byte[]{-28, -10, -32, -18, -53, 52, -1, 57, -62};
                           _b_5bb279[3] = new byte[]{-113, 85, 62, 24, -84, -120, 52};
                           _b_5bb279[4] = new byte[]{64, 5, 68, -66, 56};
                           _b_5bb279[5] = new byte[]{-32, 21, -102, -40, -116, -60};
                        }

                        private DataResult<Requirement> _native_api_8(YamlValue var1) {
                           switch ((4981 * 4982 & 1) != 0 ? 922466676 : 1539194067) {
                              case 922466676:
                                 throw null;
                              case 1539194067:
                                 return _jvm_bridge_10(var1);
                              default:
                                 throw null;
                           }
                        }

                        private static void _native_clinit_9() {
                           _c_fb6bd9 = new String[6];
                           _b_5bb279 = new byte[6][];
                           _str_chunk_0();
                           _sec_206974();
                        }

                        private static DataResult _jvm_bridge_10(YamlValue var0) {
                           return Requirement.Codec.readLegacyType(var0);
                        }
                     }
                  ),
                  YamlTester.IF_LIST,
                  new YamlCodec<Requirement>() {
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
                     private static String[] _c_f0704f;
                     private static byte[][] _b_676809;

                     public DataResult<Requirement> decode(YamlValue var1x) {
                        return this._native_api_10(var1x);
                     }

                     private static ThrowingFunction _lambda_bridge_3(boolean var0x) {
                        return _jvm_bridge_12(var0x);
                     }

                     private static void _sec_907701() {
                     }

                     static {
                        _native_clinit_13();
                     }

                     private static String _str_b0c88a(int var0x, int var1x) {
                        String var2 = _c_f0704f[var0x];
                        switch (var2 != null ? 1805660589 : -2013766467) {
                           case -2013766467:
                              byte[] var3 = _b_676809[var0x];
                              byte[] var4 = new byte[var3.length];
                              byte[] var5 = new byte[]{
                                 -8,
                                 79,
                                 -98,
                                 54,
                                 12,
                                 47,
                                 -41,
                                 119,
                                 113,
                                 -99,
                                 -86,
                                 106,
                                 -93,
                                 44,
                                 -44,
                                 69,
                                 -81,
                                 80,
                                 89,
                                 -119,
                                 69,
                                 20,
                                 6,
                                 -52,
                                 -2,
                                 104,
                                 -89,
                                 0,
                                 32,
                                 -103,
                                 -5,
                                 -13
                              };
                              int var6 = 0;

                              while (true) {
                                 switch (var6 < var3.length ? -224043980 : 2124949878) {
                                    case -224043980:
                                       var4[var6] = (byte)(var3[var6] ^ var1x >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                                       var6++;
                                       switch (-1924613910) {
                                          case -1924613910:
                                             continue;
                                          default:
                                             throw null;
                                       }
                                    case 2124949878:
                                       String var7 = new String(var4, StandardCharsets.UTF_8);
                                       _c_f0704f[var0x] = var7;
                                       return var7;
                                    default:
                                       throw null;
                                 }
                              }
                           case 1805660589:
                              return var2;
                           default:
                              throw null;
                        }
                     }

                     private static void _str_chunk_0() {
                        _b_676809[0] = new byte[]{84, 75, 123, 96, -29, 62, 57, 45, -110, -62, 66, 61, 85, 57};
                        _b_676809[1] = new byte[]{
                           55, 43, 92, -14, -37, 79, 65, -77, -66, -20, 121, -96, 112, 64, 22, -111, 46, 51, -114, 77, -120, 100, -62, 4
                        };
                        _b_676809[2] = new byte[]{69, 100, 1, 76, -14, 22, 94, 15, -111};
                        _b_676809[3] = new byte[]{-15, -108, -34, -70, 74, -7, -108};
                        _b_676809[4] = new byte[]{96, 92, -99, 28, -128};
                        _b_676809[5] = new byte[]{-54, 49, 114, 122, 62, 80};
                     }

                     private DataResult<Requirement> _native_api_10(YamlValue var1x) {
                        switch ((5335 * 5336 & 1) != 0 ? -860883857 : -560761254) {
                           case -860883857:
                              throw null;
                           case -560761254:
                              return _jvm_bridge_14(var1x, var1).flatMap(_jvm_bridge_15(var0));
                           default:
                              throw null;
                        }
                     }

                     private static DataResult _native_api_11(boolean var0x, List var1x) {
                        switch ((6694 * 6695 & 1) != 0 ? -644783834 : 549611468) {
                           case -644783834:
                              throw null;
                           case 549611468:
                              return switch (var0x ? 412011756 : -1541102339) {
                                 case -1541102339 -> _jvm_bridge_19(_jvm_bridge_18(var1x));
                                 case 412011756 -> {
                                    yield _jvm_bridge_17(_jvm_bridge_16(var1x));
                                    switch (-71554860) {
                                       case -71554860:
                                       default:
                                          throw null;
                                    }
                                 }
                                 default -> throw null;
                              };
                           default:
                              throw null;
                        }
                     }

                     private static ThrowingFunction _jvm_bridge_12(boolean var0x) {
                        return var1xx -> _native_api_11(var0x, var1xx);
                     }

                     private static void _native_clinit_13() {
                        _c_f0704f = new String[6];
                        _b_676809 = new byte[6][];
                        _str_chunk_0();
                        _sec_907701();
                     }

                     private static DataResult _jvm_bridge_14(YamlValue var0x, YamlCodec var1x) {
                        return var0x.asList(var1x);
                     }

                     private static ThrowingFunction _jvm_bridge_15(boolean var0x) {
                        return _lambda_bridge_3(var0x);
                     }

                     private static Requirement _jvm_bridge_16(List var0x) {
                        return Requirement.Codec.allOf(var0x);
                     }

                     private static DataResult _jvm_bridge_17(Object var0x) {
                        return DataResult.success(var0x);
                     }

                     private static Requirement _jvm_bridge_18(List var0x) {
                        return Requirement.Codec.oneOf(var0x);
                     }

                     private static DataResult _jvm_bridge_19(Object var0x) {
                        return DataResult.success(var0x);
                     }
                  }
               );
            default:
               throw null;
         }
      }

      private static YamlCodec _native_api_49() {
         switch ((8379 * 8380 & 1) != 0 ? -179966946 : 947948759) {
            case -179966946:
               throw null;
            case 947948759:
               return ConditionalHandler.CODEC;
            default:
               throw null;
         }
      }

      private static YamlCodec _native_api_50() {
         switch ((2436 * 2437 & 1) != 0 ? 1295590550 : 1189317231) {
            case 1189317231:
               return FirstMatchHandler.CODEC;
            case 1295590550:
               throw null;
            default:
               throw null;
         }
      }

      private static YamlCodec _native_api_51() {
         switch ((4059 * 4060 & 1) != 0 ? 700747431 : 1144813571) {
            case 700747431:
               throw null;
            case 1144813571:
               return ConditionalHandler.CODEC;
            default:
               throw null;
         }
      }

      private static YamlCodec _native_api_52() {
         switch ((5278 * 5279 & 1) != 0 ? 91707124 : -1986402516) {
            case -1986402516:
               return BreakableConditionalHandler.CODEC;
            case 91707124:
               throw null;
            default:
               throw null;
         }
      }

      private static YamlValue _native_api_53(Requirement var0) {
         switch ((513 * 514 & 1) != 0 ? -1795610486 : 830044925) {
            case -1795610486:
               throw null;
            case 830044925:
               YamlValue var1 = var0.encode();
               switch (_jvm_bridge_117(var1) ? -1406758286 : -1894888827) {
                  case -1406758286:
                     _jvm_bridge_119(
                        (YamlMap)_jvm_bridge_118(var1).result(),
                        new String(
                           new char[]{
                              (char)(11333 ^ 11361), (char)(21388 ^ 21496), (char)('\udbb8' ^ '\udbc1'), (char)(30826 ^ 30746), (char)('\udc29' ^ '\udc4c')
                           }
                        ),
                        var0.getClass().getSimpleName()
                     );
                  case -1894888827:
                     return var1;
                  default:
                     throw null;
               }
            default:
               throw null;
         }
      }

      private static DataResult _native_api_54(YamlValue var0) {
         switch ((8795 * 8796 & 1) != 0 ? 205610186 : -1481194224) {
            case -1481194224:
               return YamlCodec.STRING.decode(var0).flatMap(_jvm_bridge_120()).flatMap(_jvm_bridge_121());
            case 205610186:
               throw null;
            default:
               throw null;
         }
      }

      private static DataResult _native_api_55(Requirement var0) {
         switch ((3187 * 3188 & 1) != 0 ? -427675356 : 255986756) {
            case -427675356:
               throw null;
            case 255986756:
               Requirement var1 = var0.compile();

               return switch (var1 == null ? -1804472047 : 1493361369) {
                  case -1804472047 -> {
                     yield _jvm_bridge_122(var0);
                     switch (-1607425978) {
                        case -1607425978:
                        default:
                           throw null;
                     }
                  }
                  case 1493361369 -> _jvm_bridge_123(var1);
                  default -> throw null;
               };
            default:
               throw null;
         }
      }

      private static Function _jvm_bridge_56(boolean var0) {
         return var1 -> _native_api_48(var0, var1);
      }

      private static ThrowingFunction _jvm_bridge_57() {
         return var0 -> _native_api_47(var0);
      }

      private static ThrowingFunction _jvm_bridge_58() {
         return DataResult::success;
      }

      private static Function _jvm_bridge_59() {
         return var0 -> _native_api_53(var0);
      }

      private static Supplier _jvm_bridge_60() {
         return () -> _native_api_52();
      }

      private static Supplier _jvm_bridge_61() {
         return () -> _native_api_51();
      }

      private static Supplier _jvm_bridge_62() {
         return () -> _native_api_50();
      }

      private static Supplier _jvm_bridge_63() {
         return () -> _native_api_49();
      }

      private static Function _jvm_bridge_64() {
         return kolbasa9305127846::kolbasa6179543280;
      }

      private static ThrowingFunction _jvm_bridge_65() {
         return Requirement.Codec::fromString;
      }

      private static ThrowingFunction _jvm_bridge_66() {
         return var0 -> _native_api_55(var0);
      }

      private static Function _jvm_bridge_67() {
         return var0 -> _native_api_54(var0);
      }

      private static Function _jvm_bridge_68() {
         return Requirement::encode;
      }

      private static YamlCodec _jvm_bridge_69() {
         return _f_c390cd();
      }

      private static YamlCodec _jvm_bridge_70() {
         return _f_b354ab();
      }

      private static Function _jvm_bridge_71(boolean var0) {
         return _lambda_bridge_19(var0);
      }

      private static YamlCodec _jvm_bridge_72(Function var0) {
         return YamlCodec.recursive(var0);
      }

      private static DataResult _jvm_bridge_73(YamlValue var0) {
         return var0.asYamlMap();
      }

      private static ThrowingFunction _jvm_bridge_74() {
         return _lambda_bridge_20();
      }

      private static Requirement _jvm_bridge_75(List var0, boolean var1) {
         return of(var0, var1);
      }

      private static Requirement _jvm_bridge_76(List var0, boolean var1) {
         return of(var0, var1);
      }

      private static DataResult _jvm_bridge_77(Object var0) {
         return DataResult.success(var0);
      }

      private static DataResult _jvm_bridge_78(Object var0) {
         return DataResult.success(var0);
      }

      private static DataResult _jvm_bridge_79(Object var0) {
         return DataResult.success(var0);
      }

      private static YamlValue _jvm_bridge_80(Object var0) {
         return YamlValue.wrap(var0);
      }

      private static ThrowingFunction _jvm_bridge_81() {
         return _lambda_bridge_21();
      }

      private static StringsRequirement.Operation _jvm_bridge_82(String var0) {
         return StringsRequirement.Operation.byOperator(var0);
      }

      private static DataResult _jvm_bridge_83(Object var0) {
         return DataResult.success(var0);
      }

      private static DataResult _jvm_bridge_84(Object var0) {
         return DataResult.success(var0);
      }

      private static DataResult _jvm_bridge_85(Object var0) {
         return DataResult.success(var0);
      }

      private static DataResult _jvm_bridge_86(Object var0) {
         return DataResult.success(var0);
      }

      private static Object _jvm_bridge_87(YamlMap var0, String var1) {
         return var0.getRaw(var1);
      }

      private static YamlCodec _jvm_bridge_88() {
         return oneOf();
      }

      private static YamlValue _jvm_bridge_89(YamlMap var0, String var1) {
         return var0.get(var1);
      }

      private static YamlCodec _jvm_bridge_90() {
         return allOf();
      }

      private static YamlValue _jvm_bridge_91(YamlMap var0, String var1) {
         return var0.get(var1);
      }

      private static Function _jvm_bridge_92() {
         return _lambda_bridge_22();
      }

      private static YamlCodec _jvm_bridge_93() {
         return _f_55c21e();
      }

      private static CodecSelector _jvm_bridge_94(CodecSelector var0, YamlTester var1, YamlCodec var2) {
         return var0.add(var1, var2);
      }

      private static YamlTester _jvm_bridge_95(String[] var0) {
         return YamlTester.ifKey(var0);
      }

      private static Supplier _jvm_bridge_96() {
         return _lambda_bridge_23();
      }

      private static YamlCodec _jvm_bridge_97(Supplier var0) {
         return YamlCodec.lazyLoad(var0);
      }

      private static CodecSelector _jvm_bridge_98(CodecSelector var0, YamlTester var1, YamlCodec var2) {
         return var0.add(var1, var2);
      }

      private static YamlTester _jvm_bridge_99(String[] var0) {
         return YamlTester.ifKey(var0);
      }

      private static Supplier _jvm_bridge_100() {
         return _lambda_bridge_24();
      }

      private static YamlCodec _jvm_bridge_101(Supplier var0) {
         return YamlCodec.lazyLoad(var0);
      }

      private static CodecSelector _jvm_bridge_102(CodecSelector var0, YamlTester var1, YamlCodec var2) {
         return var0.add(var1, var2);
      }

      private static YamlTester _jvm_bridge_103(String[] var0) {
         return YamlTester.ifKey(var0);
      }

      private static Supplier _jvm_bridge_104() {
         return _lambda_bridge_25();
      }

      private static YamlCodec _jvm_bridge_105(Supplier var0) {
         return YamlCodec.lazyLoad(var0);
      }

      private static CodecSelector _jvm_bridge_106(CodecSelector var0, YamlTester var1, YamlCodec var2) {
         return var0.add(var1, var2);
      }

      private static YamlTester _jvm_bridge_107(String[] var0) {
         return YamlTester.ifKey(var0);
      }

      private static Supplier _jvm_bridge_108() {
         return _lambda_bridge_26();
      }

      private static YamlCodec _jvm_bridge_109(Supplier var0) {
         return YamlCodec.lazyLoad(var0);
      }

      private static CodecSelector _jvm_bridge_110(CodecSelector var0, YamlTester var1, YamlCodec var2) {
         return var0.add(var1, var2);
      }

      private static YamlTester _jvm_bridge_111(String[] var0) {
         return YamlTester.ifKey(var0);
      }

      private static Function _jvm_bridge_112() {
         return _lambda_bridge_27();
      }

      private static CodecSelector _jvm_bridge_113(CodecSelector var0, YamlTester var1, Function var2) {
         return var0.add(var1, var2);
      }

      private static YamlTester _jvm_bridge_114(String[] var0) {
         return YamlTester.ifKey(var0);
      }

      private static CodecSelector _jvm_bridge_115(CodecSelector var0, YamlTester var1, YamlCodec var2) {
         return var0.add(var1, var2);
      }

      private static CodecSelector _jvm_bridge_116(CodecSelector var0, YamlTester var1, YamlCodec var2) {
         return var0.add(var1, var2);
      }

      private static boolean _jvm_bridge_117(YamlValue var0) {
         return var0.isMap();
      }

      private static DataResult _jvm_bridge_118(YamlValue var0) {
         return var0.asYamlMap();
      }

      private static void _jvm_bridge_119(YamlMap var0, String var1, Object var2) {
         var0.set(var1, var2);
      }

      private static ThrowingFunction _jvm_bridge_120() {
         return _lambda_bridge_28();
      }

      private static ThrowingFunction _jvm_bridge_121() {
         return _lambda_bridge_29();
      }

      private static DataResult _jvm_bridge_122(Object var0) {
         return DataResult.success(var0);
      }

      private static DataResult _jvm_bridge_123(Object var0) {
         return DataResult.success(var0);
      }
   }
}
