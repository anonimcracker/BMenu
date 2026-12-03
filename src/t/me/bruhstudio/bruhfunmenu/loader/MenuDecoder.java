package t.me.bruhstudio.bruhfunmenu.loader;

import dev.by1337.plc.PlaceholderApplier;
import dev.by1337.yaml.YamlMap;
import dev.by1337.yaml.YamlValue;
import dev.by1337.yaml.codec.DataResult;
import dev.by1337.yaml.codec.YamlCodec;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.Function;
import org.jetbrains.annotations.Nullable;
import t.me.bruhstudio.bruhfunmenu.factory.MenuFilePostprocessor;
import t.me.bruhstudio.bruhfunmenu.factory.kolbasa2810567394;

public class MenuDecoder {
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
   public final Map<File, DataResult<? extends MenuConfig>> loaded = new HashMap<>();
   public final MenuLoader loader;
   private PlaceholderApplier placeholders = _lambda_bridge_9();
   private static String[] _c_7f3c97;
   private static byte[][] _b_a12302;

   public MenuDecoder(MenuLoader var1) {
      this.loader = var1;
   }

   public DataResult<? extends MenuConfig> decode(File var1) {
      return this._native_api_15(var1);
   }

   public YamlMap readYaml(File var1) {
      return this._native_api_16(var1);
   }

   @Nullable
   public MenuConfig loadFile(File var1) {
      return this._native_api_17(var1);
   }

   @Nullable
   public MenuConfig loadFile(File var1, YamlMap var2) {
      return this._native_api_18(var1, var2);
   }

   public DataResult<? extends MenuConfig> decode(YamlMap var1) {
      return this._native_api_19(var1);
   }

   public void setPlaceholders(PlaceholderApplier var1) {
      this._native_api_20(var1);
   }

   private static PlaceholderApplier _lambda_bridge_9() {
      return _jvm_bridge_23();
   }

   private static Function _lambda_bridge_10(File var0) {
      return _jvm_bridge_24(var0);
   }

   private static void _sec_e772ea() {
   }

   static {
      _native_clinit_25();
   }

   private static String _str_2d296f(int var0, int var1) {
      String var2 = _c_7f3c97[var0];
      switch (var2 != null ? -1853811856 : -1538265385) {
         case -1853811856:
            return var2;
         case -1538265385:
            byte[] var3 = _b_a12302[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -82,
               -32,
               -82,
               85,
               102,
               115,
               110,
               53,
               -94,
               -29,
               -67,
               -108,
               33,
               -106,
               4,
               64,
               39,
               -77,
               102,
               -33,
               -92,
               107,
               -106,
               -94,
               -50,
               -103,
               -63,
               61,
               37,
               82,
               58,
               30
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 1886549235 : 24662874) {
                  case 24662874:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_7f3c97[var0] = var7;
                     return var7;
                  case 1886549235:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (415601206) {
                        case 415601206:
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
      _b_a12302[0] = new byte[]{-78, -33, 68, 108, 57, 89, -113, 0, -15, -121, 90, -84, 103, -72};
      _b_a12302[1] = new byte[]{102, 123, 96, -2, -74, -20, -12, -98, 106, 109, 98, 49, -11, 5, -54, -5, -95, 47, -67, 116, 110, -28, 94, 5};
      _b_a12302[2] = new byte[]{118, 71, 63, 64, -3, -58, -23, 34, 39};
      _b_a12302[3] = new byte[]{41, -2, -31, -74, -82, 96, 34};
      _b_a12302[4] = new byte[]{-22, -27, -100, 16, 54};
      _b_a12302[5] = new byte[]{-79, -38, 66, 118, 121, 72};
   }

   private DataResult<? extends MenuConfig> _native_api_15(File var1) {
      if ((4757 * 4758 & 1) != 0) {
         throw null;
      } else {
         try {
            _jvm_bridge_26(this, var1);
            DataResult var2 = this.loaded.get(var1);
            HashMap var3 = new HashMap();

            for (Entry var5 : this.loaded.entrySet()) {
               DataResult var6 = (DataResult)var5.getValue();
               if (var6.hasError()) {
                  var2 = var2.withError(var6.error());
               }

               if (var6.hasResult()) {
                  var3.put((File)var5.getKey(), (MenuConfig)var6.result());
               }
            }

            MenuConfig var8 = (MenuConfig)var2.result();
            if (var8 == null) {
               return var2;
            } else {
               _jvm_bridge_27(var8, this.loader);
               _jvm_bridge_28(var8, var1, var3);
               return var2;
            }
         } catch (Exception var7) {
            return _jvm_bridge_29(var7.getMessage(), var7, new Object[(86524819 ^ -86524819) + ((86524819 & -86524819) << 1)]);
         }
      }
   }

   private YamlMap _native_api_16(File var1) {
      switch ((4967 * 4968 & 1) != 0 ? -996330411 : 955426643) {
         case -996330411:
            throw null;
         case 955426643:
            return _jvm_bridge_31(this.placeholders.setPlaceholders(_jvm_bridge_30(var1, this.loader)));
         default:
            throw null;
      }
   }

   private MenuConfig _native_api_17(File var1) {
      switch ((5157 * 5158 & 1) != 0 ? 2142330964 : -284805729) {
         case -284805729:
            DataResult var2 = this.loaded.get(var1);

            return switch (var2 != null ? 1600622759 : -343279410) {
               case -343279410 -> _jvm_bridge_33(this, var1, _jvm_bridge_32(this, var1));
               case 1600622759 -> {
                  yield (MenuConfig)var2.result();
                  switch (-2109257919) {
                     case -2109257919:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            };
         case 2142330964:
            throw null;
         default:
            throw null;
      }
   }

   private MenuConfig _native_api_18(File var1, YamlMap var2) {
      switch ((4393 * 4394 & 1) != 0 ? -2088958585 : 1550440478) {
         case -2088958585:
            throw null;
         case 1550440478:
            DataResult var3 = this.loaded.get(var1);
            switch (var3 != null ? -1999435093 : 998115781) {
               case -1999435093:
                  return (MenuConfig)var3.result();
               case 998115781:
                  DataResult var4 = _jvm_bridge_34(this, var2).mapErrorIfHas(_jvm_bridge_35(var1));
                  this.loaded.put(var1, var4);
                  MenuConfig var5 = (MenuConfig)var4.result();
                  switch (var5 != null ? 393134005 : -755869053) {
                     case 393134005:
                        _jvm_bridge_36(var5, var2, var1, this);
                     case -755869053:
                        return var5;
                     default:
                        throw null;
                  }
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private DataResult<? extends MenuConfig> _native_api_19(YamlMap var1) {
      switch ((8730 * 8731 & 1) != 0 ? 811412914 : 1733870038) {
         case 811412914:
            throw null;
         case 1733870038:
            String var2 = _jvm_bridge_38(
               _jvm_bridge_37(
                  var1,
                  new String(
                     new char[]{
                        (char)(32404 ^ 32484),
                        (char)(13733 ^ 13783),
                        (char)('\ude3f' ^ '\ude50'),
                        (char)(17166 ^ 17272),
                        (char)(12449 ^ 12488),
                        (char)('诐' ^ '讴'),
                        (char)('롉' ^ '렬'),
                        (char)(24908 ^ 24894)
                     }
                  )
               ),
               new String(
                  new char[]{
                     (char)(14228 ^ 14326),
                     (char)(32660 ^ 32761),
                     (char)(8308 ^ 8209),
                     (char)('샚' ^ '살'),
                     (char)(5452 ^ 5433),
                     (char)('\ude7f' ^ '\ude45'),
                     (char)(20843 ^ 20751),
                     (char)(30973 ^ 30872),
                     (char)('ꬸ' ^ 'ꭞ'),
                     (char)(5554 ^ 5587),
                     (char)('틿' ^ '튊'),
                     (char)('좍' ^ '죡'),
                     (char)(10603 ^ 10527)
                  }
               )
            );
            YamlCodec var3 = _jvm_bridge_39(this.loader, var2);

            return switch (var3 == null ? -1442026532 : 1375123657) {
               case -1442026532 -> {
                  yield _jvm_bridge_40(
                     new String(
                           new char[]{
                              (char)(27349 ^ 27296),
                              (char)('譨' ^ '謆'),
                              (char)('\udc1d' ^ '\udc76'),
                              (char)('\ue45a' ^ '\ue434'),
                              (char)('\udfd0' ^ '\udfbf'),
                              (char)('쓮' ^ '쒙'),
                              (char)(29761 ^ 29743),
                              (char)('몶' ^ '몖'),
                              (char)('뒥' ^ '듕'),
                              (char)(21158 ^ 21204),
                              (char)(16713 ^ 16678),
                              (char)(14369 ^ 14423),
                              (char)(15526 ^ 15567),
                              (char)('맄' ^ '릠'),
                              (char)('빣' ^ '븆'),
                              (char)('轎' ^ '輼'),
                              (char)(23347 ^ 23315)
                           }
                        )
                        + var2
                  );
                  switch (-1902813990) {
                     case -1902813990:
                     default:
                        throw null;
                  }
               }
               case 1375123657 -> var3.decode(var1);
               default -> throw null;
            };
         default:
            throw null;
      }
   }

   private void _native_api_20(PlaceholderApplier var1) {
      switch ((561 * 562 & 1) != 0 ? -1532593509 : 851842006) {
         case -1532593509:
            throw null;
         case 851842006:
            this.placeholders = var1;
            return;
         default:
            throw null;
      }
   }

   private static String _native_api_21(File var0, String var1) {
      switch ((1996 * 1997 & 1) != 0 ? 449550803 : 1834313167) {
         case 449550803:
            throw null;
         case 1834313167:
            String var2 = String.valueOf(var0);
            return new String(
                  new char[]{
                     (char)(8395 ^ 8322),
                     (char)('\ue72a' ^ '\ue744'),
                     (char)(18659 ^ 18627),
                     (char)('ꋉ' ^ 'ꊏ'),
                     (char)(23844 ^ 23885),
                     (char)(31342 ^ 31234),
                     (char)('駤' ^ '馁'),
                     (char)('ꅳ' ^ 'ꅉ'),
                     (char)(17615 ^ 17647)
                  }
               )
               + var2
               + new String(new char[]{(char)('퓈' ^ '퓂')})
               + var1;
         default:
            throw null;
      }
   }

   private static String _native_api_22(String var0) {
      switch ((1374 * 1375 & 1) != 0 ? 831237045 : 58714785) {
         case 58714785:
            return var0;
         case 831237045:
            throw null;
         default:
            throw null;
      }
   }

   private static PlaceholderApplier _jvm_bridge_23() {
      return var0 -> _native_api_22(var0);
   }

   private static Function _jvm_bridge_24(File var0) {
      return var1 -> _native_api_21(var0, var1);
   }

   private static void _native_clinit_25() {
      _c_7f3c97 = new String[6];
      _b_a12302 = new byte[6][];
      _str_chunk_0();
      _sec_e772ea();
   }

   private static MenuConfig _jvm_bridge_26(MenuDecoder var0, File var1) {
      return var0.loadFile(var1);
   }

   private static void _jvm_bridge_27(MenuConfig var0, MenuLoader var1) {
      var0.setLoader(var1);
   }

   private static void _jvm_bridge_28(MenuConfig var0, File var1, Map var2) {
      var0.postDecode(var1, var2);
   }

   private static DataResult _jvm_bridge_29(String var0, Throwable var1, Object[] var2) {
      return DataResult.error(var0, var1, var2);
   }

   private static String _jvm_bridge_30(File var0, MenuLoader var1) {
      return kolbasa2810567394.kolbasa6053298741(var0, var1);
   }

   private static YamlMap _jvm_bridge_31(String var0) {
      return MenuFilePostprocessor.apply(var0);
   }

   private static YamlMap _jvm_bridge_32(MenuDecoder var0, File var1) {
      return var0.readYaml(var1);
   }

   private static MenuConfig _jvm_bridge_33(MenuDecoder var0, File var1, YamlMap var2) {
      return var0.loadFile(var1, var2);
   }

   private static DataResult _jvm_bridge_34(MenuDecoder var0, YamlMap var1) {
      return var0.decode(var1);
   }

   private static Function _jvm_bridge_35(File var0) {
      return _lambda_bridge_10(var0);
   }

   private static void _jvm_bridge_36(MenuConfig var0, YamlMap var1, File var2, MenuDecoder var3) {
      var0.onDecode(var1, var2, var3);
   }

   private static YamlValue _jvm_bridge_37(YamlMap var0, String var1) {
      return var0.get(var1);
   }

   private static String _jvm_bridge_38(YamlValue var0, String var1) {
      return var0.asString(var1);
   }

   private static YamlCodec _jvm_bridge_39(MenuLoader var0, String var1) {
      return var0.findMenuCodec(var1);
   }

   private static DataResult _jvm_bridge_40(String var0) {
      return DataResult.error(var0);
   }
}
