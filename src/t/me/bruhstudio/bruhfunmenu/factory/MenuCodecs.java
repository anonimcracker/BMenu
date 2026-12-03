package t.me.bruhstudio.bruhfunmenu.factory;

import com.google.common.base.Joiner;
import dev.by1337.yaml.YamlValue;
import dev.by1337.yaml.codec.DataResult;
import dev.by1337.yaml.codec.YamlCodec;
import dev.by1337.yaml.codec.DataResult.ThrowingFunction;
import dev.by1337.yaml.codec.schema.SchemaType;
import dev.by1337.yaml.codec.schema.SchemaTypes;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import org.bukkit.NamespacedKey;
import t.me.bruhstudio.bruhfunmenu.animation.util.AnimationUtil;

public class MenuCodecs {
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
   public static final YamlCodec<Map<String, String>> ARGS_CODEC = YamlCodec.mapOf(
      YamlCodec.STRING,
      YamlCodec.MULTI_LINE_STRING.schema(SchemaTypes.anyOf(new SchemaType[]{SchemaTypes.STRING_OR_NUMBER, SchemaTypes.STRING_OR_NUMBER.listOf()}))
   );
   public static final YamlCodec<int[]> SLOTS_CODEC = YamlCodec.STRINGS.map(_lambda_bridge_7(), _lambda_bridge_8());
   public static final YamlCodec<String> LOWER_CASE_STRING = YamlCodec.STRING.map(_lambda_bridge_9(), Function.identity());
   public static final YamlCodec<NamespacedKey> NAMESPACED_KEY = LOWER_CASE_STRING.flatMap(_lambda_bridge_10(), _lambda_bridge_11());
   public static YamlCodec<List<String>> STR_LIST = new YamlCodec<List<String>>() {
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
      private static String[] _c_7c35e1;
      private static byte[][] _b_d7f0c1;

      public DataResult<List<String>> decode(YamlValue var1) {
         return this._native_api_14(var1);
      }

      public YamlValue encode(List<String> var1) {
         return this._native_api_15(var1);
      }

      private static ThrowingFunction _lambda_bridge_6() {
         return _jvm_bridge_19();
      }

      private static ThrowingFunction _lambda_bridge_7(<unrepresentable> var0) {
         return _jvm_bridge_20(var0);
      }

      private static void _sec_74ce53() {
      }

      static {
         _native_clinit_21();
      }

      private static YamlCodec _f_bfb85e() {
         return STRING;
      }

      private static String _str_764989(int var0, int var1) {
         String var2 = _c_7c35e1[var0];
         switch (var2 != null ? 375169880 : 568208554) {
            case 375169880:
               return var2;
            case 568208554:
               byte[] var3 = _b_d7f0c1[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  -59, -88, -26, -30, -90, 78, -6, 77, 94, 54, 68, 25, 102, -63, 12, -7, -13, -116, 16, 73, 80, 109, 20, 20, 33, -8, -67, 37, -115, 9, 66, -106
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? 896956341 : -109340843) {
                     case -109340843:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_7c35e1[var0] = var7;
                        return var7;
                     case 896956341:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (1338562418) {
                           case 1338562418:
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
         _b_d7f0c1[0] = new byte[]{60, -34, -103, -99, 28, 45, -114, 62, -24, 27, 54, 103, -59, -90};
         _b_d7f0c1[1] = new byte[]{108, 31, -78, 15, 23, -3, -6, -96, -9, -108, 1, -6, -45, 126, 88, 4, 20, 60, 81, -92, -5, -50, 70, -11};
         _b_d7f0c1[2] = new byte[]{-78, -112, -19, -79, -110, 100, -25, 28, 116};
         _b_d7f0c1[3] = new byte[]{-27, -24, 48, 71, -55, 3, 47};
         _b_d7f0c1[4] = new byte[]{-120, 92, 79, -31, -1};
         _b_d7f0c1[5] = new byte[]{32, -100, -111, -121, 67, 123};
      }

      private DataResult<List<String>> _native_api_14(YamlValue var1) {
         switch ((7616 * 7617 & 1) != 0 ? -1646158538 : 2105870017) {
            case -1646158538:
               throw null;
            case 2105870017:
               return switch (!_jvm_bridge_22(var1) ? 921004109 : 242030481) {
                  case 242030481 -> _jvm_bridge_25(var1).flatMap(_jvm_bridge_26(this));
                  case 921004109 -> {
                     yield _jvm_bridge_23().decode(var1).mapValue(_jvm_bridge_24());
                     switch (-1724850970) {
                        case -1724850970:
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

      private YamlValue _native_api_15(List<String> var1) {
         switch ((391 * 392 & 1) != 0 ? 1907151684 : -573186518) {
            case -573186518:
               return _jvm_bridge_27(var1);
            case 1907151684:
               throw null;
            default:
               throw null;
         }
      }

      private YamlValue _native_api_16(Object var1) {
         switch ((1822 * 1823 & 1) != 0 ? 621479179 : -1025914039) {
            case -1025914039:
               return _jvm_bridge_28(this, (List)var1);
            case 621479179:
               throw null;
            default:
               throw null;
         }
      }

      private DataResult _native_api_17(Collection var1) {
         switch ((6166 * 6167 & 1) != 0 ? 1376578398 : 152380513) {
            case 152380513:
               StringBuilder var2 = new StringBuilder();
               ArrayList var3 = new ArrayList();
               Iterator var4 = var1.iterator();

               while (true) {
                  switch (var4.hasNext() ? -376857660 : 554925083) {
                     case -376857660:
                        Object var5 = var4.next();
                        DataResult var6 = _jvm_bridge_30(this, _jvm_bridge_29(var5));
                        switch (var6.hasResult() ? -96757918 : -1862699981) {
                           case -1862699981:
                              break;
                           case -96757918:
                              var3.addAll((Collection)var6.result());
                              break;
                           default:
                              throw null;
                        }

                        switch (var6.hasError() ? -1855156209 : -593123117) {
                           case -1855156209:
                              var2.append(var6.error()).append(new String(new char[]{(char)('쫵' ^ '쫿')}));
                           case -593123117:
                              break;
                           default:
                              throw null;
                        }

                        switch (1634524521) {
                           case 1634524521:
                              continue;
                           default:
                              throw null;
                        }
                     case 554925083:
                        switch (var2.isEmpty() ? 1640788312 : -1954396321) {
                           case -1954396321:
                              var2.setLength(var2.length() - (-161487238 + 161487239));
                              return _jvm_bridge_32(var2.toString()).partial(var3);
                           case 1640788312:
                              return _jvm_bridge_31(var3);
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               }
            case 1376578398:
               throw null;
            default:
               throw null;
         }
      }

      private static List _native_api_18(String var0) {
         switch ((4658 * 4659 & 1) != 0 ? -1025541091 : 1107249297) {
            case -1025541091:
               throw null;
            case 1107249297:
               return Arrays.asList(
                  var0.replace(new String(new char[]{(char)('ꕥ' ^ 'ꔹ'), (char)('몘' ^ '뫶')}), new String(new char[]{(char)(25049 ^ 25043)}))
                     .split(new String(new char[]{(char)('\ueb53' ^ '\ueb59')}))
               );
            default:
               throw null;
         }
      }

      private static ThrowingFunction _jvm_bridge_19() {
         return var0 -> _native_api_18(var0);
      }

      private static ThrowingFunction _jvm_bridge_20(<unrepresentable> var0) {
         return var1 -> this._native_api_17(var1);
      }

      private static void _native_clinit_21() {
         _c_7c35e1 = new String[6];
         _b_d7f0c1 = new byte[6][];
         _str_chunk_0();
         _sec_74ce53();
      }

      private static boolean _jvm_bridge_22(YamlValue var0) {
         return var0.isCollection();
      }

      private static YamlCodec _jvm_bridge_23() {
         return _f_bfb85e();
      }

      private static ThrowingFunction _jvm_bridge_24() {
         return _lambda_bridge_6();
      }

      private static DataResult _jvm_bridge_25(YamlValue var0) {
         return var0.asCollection();
      }

      private static ThrowingFunction _jvm_bridge_26(<unrepresentable> var0) {
         return _lambda_bridge_7(var0);
      }

      private static YamlValue _jvm_bridge_27(Object var0) {
         return YamlValue.wrap(var0);
      }

      private static YamlValue _jvm_bridge_28(YamlCodec var0, List var1) {
         return var0.encode(var1);
      }

      private static YamlValue _jvm_bridge_29(Object var0) {
         return YamlValue.wrap(var0);
      }

      private static DataResult _jvm_bridge_30(YamlCodec var0, YamlValue var1) {
         return var0.decode(var1);
      }

      private static DataResult _jvm_bridge_31(Object var0) {
         return DataResult.success(var0);
      }

      private static DataResult _jvm_bridge_32(String var0) {
         return DataResult.error(var0);
      }
   };
   public static YamlCodec<String> MULTI_LINE_STRING = STR_LIST.map(_lambda_bridge_12(), _lambda_bridge_13());
   private static String[] _c_d042ad = new String[7];
   private static byte[][] _b_dce3f8 = new byte[7][];

   static {
      _str_chunk_0();
      _sec_7bd4d2();
   }

   private static Function _lambda_bridge_7() {
      return _jvm_bridge_24();
   }

   private static Function _lambda_bridge_8() {
      return _jvm_bridge_25();
   }

   private static Function _lambda_bridge_9() {
      return _jvm_bridge_26();
   }

   private static Function _lambda_bridge_10() {
      return _jvm_bridge_27();
   }

   private static Function _lambda_bridge_11() {
      return _jvm_bridge_28();
   }

   private static Function _lambda_bridge_12() {
      return _jvm_bridge_29();
   }

   private static Function _lambda_bridge_13() {
      return _jvm_bridge_30();
   }

   private static void _sec_7bd4d2() {
   }

   private static String _str_4fb879(int var0, int var1) {
      String var2 = _c_d042ad[var0];
      switch (var2 != null ? 1016546748 : -616664682) {
         case -616664682:
            byte[] var3 = _b_dce3f8[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               122,
               -93,
               -127,
               -43,
               -91,
               -44,
               -85,
               -26,
               100,
               -120,
               -73,
               26,
               98,
               -118,
               89,
               -11,
               75,
               -8,
               90,
               65,
               -5,
               6,
               43,
               -4,
               -83,
               38,
               -4,
               -23,
               -68,
               126,
               103,
               21
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -738827536 : -155885602) {
                  case -738827536:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (1289956424) {
                        case 1289956424:
                           continue;
                        default:
                           throw null;
                     }
                  case -155885602:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_d042ad[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         case 1016546748:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_dce3f8[0] = new byte[]{
         3,
         -90,
         -117,
         -121,
         -1,
         -44,
         -24,
         -84,
         52,
         -52,
         -80,
         65,
         62,
         -127,
         94,
         -82,
         84,
         -46,
         88,
         18,
         -95,
         17,
         56,
         -93,
         -15,
         39,
         -5,
         -100,
         -26,
         99,
         62,
         11,
         0,
         -65,
         -110,
         -114,
         -7,
         -60,
         -83,
         -68,
         97,
         -52,
         -13,
         24,
         46,
         -98,
         91,
         -88,
         17,
         -94,
         3,
         67,
         -86,
         3,
         37,
         -89,
         -84,
         101,
         -77,
         -9,
         -31,
         111,
         112,
         11,
         34,
         -88,
         -106,
         -53
      };
      _b_dce3f8[1] = new byte[]{-119, -26, -80, 16, 21, -124, -111, 47, -40, -106, -117, -34, -53, -34};
      _b_dce3f8[2] = new byte[]{-27, -3, -8, -66, 34, -114, -122, -115, -5, -61, -33, 127, -31, -36, 32, -114, -102, -95, 54, 42, 102, 76, 84, -101};
      _b_dce3f8[3] = new byte[]{58, -9, 54, 68, -90, -110, 10, 117, 121};
      _b_dce3f8[4] = new byte[]{43, 115, 90, -10, -69, 9, 115};
      _b_dce3f8[5] = new byte[]{89, 30, -102, -99, -110};
      _b_dce3f8[6] = new byte[]{60, -2, -38, 54, -29, -120};
   }

   private static List _native_api_19(String var0) {
      switch ((9656 * 9657 & 1) != 0 ? -322347916 : -634957527) {
         case -634957527:
            return Arrays.asList(
               var0.replace(new String(new char[]{(char)(9610 ^ 9686), (char)(19335 ^ 19433)}), new String(new char[]{(char)('쯦' ^ '쯬')}))
                  .split(new String(new char[]{(char)(8398 ^ 8388)}))
            );
         case -322347916:
            throw null;
         default:
            throw null;
      }
   }

   private static String _native_api_20(List var0) {
      switch ((4107 * 4108 & 1) != 0 ? -846706119 : 888061476) {
         case -846706119:
            throw null;
         case 888061476:
            return _jvm_bridge_32(_jvm_bridge_31(new String(new char[]{(char)(21670 ^ 21676)})), var0);
         default:
            throw null;
      }
   }

   private static DataResult _native_api_21(String var0) {
      if ((6068 * 6069 & 1) != 0) {
         throw null;
      } else {
         try {
            if (var0.contains(new String(new char[]{(char)(29903 ^ 29941)}))) {
               NamespacedKey var1 = NamespacedKey.fromString(var0);
               return var1 == null ? _jvm_bridge_33(_str_4fb879(0, 1046701119) + var0) : _jvm_bridge_34(var1);
            } else {
               return _jvm_bridge_35(NamespacedKey.minecraft(var0));
            }
         } catch (Exception var3) {
            String var2 = var3.getMessage();
            return _jvm_bridge_36(
               new String(
                     new char[]{
                        (char)('\ue74c' ^ '\ue70a'),
                        (char)(17753 ^ 17720),
                        (char)('雋' ^ '隢'),
                        (char)('옄' ^ '왨'),
                        (char)(26917 ^ 26944),
                        (char)('鳕' ^ '鲱'),
                        (char)(30462 ^ 30430),
                        (char)('雬' ^ '隘'),
                        (char)(11727 ^ 11680),
                        (char)('觋' ^ '觫'),
                        (char)('\ue4d4' ^ '\ue4b0'),
                        (char)('阜' ^ '陹'),
                        (char)('訳' ^ '詐'),
                        (char)('駲' ^ '馝'),
                        (char)('谧' ^ '豃'),
                        (char)('췅' ^ '춠'),
                        (char)('윊' ^ '윪'),
                        (char)('춑' ^ '췟'),
                        (char)(31087 ^ 30990),
                        (char)(29756 ^ 29777),
                        (char)(12325 ^ 12352),
                        (char)('\ue54d' ^ '\ue53e'),
                        (char)('햣' ^ '헓'),
                        (char)('腼' ^ '脝'),
                        (char)(19159 ^ 19124),
                        (char)('윦' ^ '읃'),
                        (char)('꾫' ^ '꿏'),
                        (char)(19776 ^ 19723),
                        (char)('ꘜ' ^ 'ꙹ'),
                        (char)('\udd71' ^ '\udd08'),
                        (char)('셉' ^ '셳'),
                        (char)('\udb55' ^ '\udb75')
                     }
                  )
                  + var2
            );
         }
      }
   }

   private static List _native_api_22(int[] var0) {
      switch ((4203 * 4204 & 1) != 0 ? 342124728 : -1625600124) {
         case -1625600124:
            return List.of(
               Arrays.toString(var0).replace(new String(new char[]{(char)('썻' ^ '쌠')}), "").replace(new String(new char[]{(char)(14715 ^ 14630)}), "")
            );
         case 342124728:
            throw null;
         default:
            throw null;
      }
   }

   private static int[] _native_api_23(List var0) {
      switch ((6947 * 6948 & 1) != 0 ? -542923152 : -333801954) {
         case -542923152:
            throw null;
         case -333801954:
            return _jvm_bridge_39(_jvm_bridge_38(_jvm_bridge_37(new String(new char[]{(char)('\uee44' ^ '\uee68')})), var0));
         default:
            throw null;
      }
   }

   private static Function _jvm_bridge_24() {
      return var0 -> _native_api_23(var0);
   }

   private static Function _jvm_bridge_25() {
      return var0 -> _native_api_22(var0);
   }

   private static Function _jvm_bridge_26() {
      return String::toLowerCase;
   }

   private static Function _jvm_bridge_27() {
      return var0 -> _native_api_21(var0);
   }

   private static Function _jvm_bridge_28() {
      return NamespacedKey::asString;
   }

   private static Function _jvm_bridge_29() {
      return var0 -> _native_api_20(var0);
   }

   private static Function _jvm_bridge_30() {
      return var0 -> _native_api_19(var0);
   }

   private static Joiner _jvm_bridge_31(String var0) {
      return Joiner.on(var0);
   }

   private static String _jvm_bridge_32(Joiner var0, Iterable var1) {
      return var0.join(var1);
   }

   private static DataResult _jvm_bridge_33(String var0) {
      return DataResult.error(var0);
   }

   private static DataResult _jvm_bridge_34(Object var0) {
      return DataResult.success(var0);
   }

   private static DataResult _jvm_bridge_35(Object var0) {
      return DataResult.success(var0);
   }

   private static DataResult _jvm_bridge_36(String var0) {
      return DataResult.error(var0);
   }

   private static Joiner _jvm_bridge_37(String var0) {
      return Joiner.on(var0);
   }

   private static String _jvm_bridge_38(Joiner var0, Iterable var1) {
      return var0.join(var1);
   }

   private static int[] _jvm_bridge_39(String var0) {
      return AnimationUtil.readSlots(var0);
   }
}
