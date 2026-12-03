package t.me.bruhstudio.bruhfunmenu.requirement.legacy;

import dev.by1337.plc.PlaceholderApplier;
import dev.by1337.yaml.YamlValue;
import dev.by1337.yaml.codec.DataResult;
import dev.by1337.yaml.codec.YamlCodec;
import dev.by1337.yaml.codec.DataResult.ThrowingFunction;
import dev.by1337.yaml.codec.schema.SchemaType;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import t.me.bruhstudio.bruhfunmenu.command.Commands;
import t.me.bruhstudio.bruhfunmenu.command.ExecuteContext;
import t.me.bruhstudio.bruhfunmenu.command.PlayerContext;
import t.me.bruhstudio.bruhfunmenu.handler.ConditionalHandler;
import t.me.bruhstudio.bruhfunmenu.loader.MenuLoader;
import t.me.bruhstudio.bruhfunmenu.menu.Menu;

public class Requirements {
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
   public static final YamlCodec<Requirements> CODEC = new YamlCodec<Requirements>() {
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
      final YamlCodec<List<ConditionalHandler>> LIST_CODEC = ConditionalHandler.CODEC.listOf();
      private static String[] _c_535a05;
      private static byte[][] _b_e65ac3;

      public DataResult<Requirements> decode(YamlValue var1) {
         return this._native_api_11(var1);
      }

      public YamlValue encode(Requirements var1) {
         return this._native_api_12(var1);
      }

      @NotNull
      public SchemaType schema() {
         return this._native_api_13();
      }

      private static ThrowingFunction _lambda_bridge_5() {
         return _jvm_bridge_15();
      }

      private static void _sec_fbd4e2() {
      }

      static {
         _native_clinit_16();
      }

      private static String _str_647416(int var0, int var1) {
         String var2 = _c_535a05[var0];
         switch (var2 != null ? -109035138 : 2043809125) {
            case -109035138:
               return var2;
            case 2043809125:
               byte[] var3 = _b_e65ac3[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  -89,
                  109,
                  115,
                  41,
                  58,
                  -46,
                  85,
                  93,
                  13,
                  -74,
                  -86,
                  -126,
                  -25,
                  -102,
                  93,
                  -79,
                  -47,
                  -107,
                  -28,
                  112,
                  101,
                  -106,
                  93,
                  -125,
                  105,
                  -115,
                  77,
                  -65,
                  -127,
                  -50,
                  45,
                  -24
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? -2041816695 : 755567687) {
                     case -2041816695:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (1398898307) {
                           case 1398898307:
                              continue;
                           default:
                              throw null;
                        }
                     case 755567687:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_535a05[var0] = var7;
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
         _b_e65ac3[0] = new byte[]{9, 39, -89, 11, -41, -115, -118, 115, -20, -89, 115, -95, 19, -63};
         _b_e65ac3[1] = new byte[]{10, -23, -125, -103, -113, 82, -15, -19, -96, 39, 75, 60, 86, 22, -83, 17, 50, 22, 1, -64, -54, 6, -85, 63};
         _b_e65ac3[2] = new byte[]{46, -63, -33, 39, -16, 108, -17, 81, -39};
         _b_e65ac3[3] = new byte[]{1, 50, 1, -47, -45, -128, 36};
         _b_e65ac3[4] = new byte[]{52, 78, 127, 119, -67};
         _b_e65ac3[5] = new byte[]{-116, 33, -96, 17, 17, -97};
      }

      private DataResult<Requirements> _native_api_11(YamlValue var1) {
         switch ((5003 * 5004 & 1) != 0 ? 1941463318 : -1849245256) {
            case -1849245256:
               return switch (_jvm_bridge_17(var1) ? -1730292576 : -926210825) {
                  case -1730292576 -> {
                     yield _jvm_bridge_19(_jvm_bridge_18(var1));
                     switch (856424538) {
                        case 856424538:
                        default:
                           throw null;
                     }
                  }
                  case -926210825 -> _jvm_bridge_20(var1, this.LIST_CODEC).mapValue(_jvm_bridge_21());
                  default -> throw null;
               };
            case 1941463318:
               throw null;
            default:
               throw null;
         }
      }

      private YamlValue _native_api_12(Requirements var1) {
         switch ((7380 * 7381 & 1) != 0 ? 444664337 : -1223268034) {
            case -1223268034:
               return this.LIST_CODEC.encode(_jvm_bridge_22(var1));
            case 444664337:
               throw null;
            default:
               throw null;
         }
      }

      private SchemaType _native_api_13() {
         switch ((7622 * 7623 & 1) != 0 ? -453902521 : -1463736385) {
            case -1463736385:
               return this.LIST_CODEC.schema();
            case -453902521:
               throw null;
            default:
               throw null;
         }
      }

      private YamlValue _native_api_14(Object var1) {
         switch ((1394 * 1395 & 1) != 0 ? -582197731 : -1159886233) {
            case -1159886233:
               return _jvm_bridge_23(this, (Requirements)var1);
            case -582197731:
               throw null;
            default:
               throw null;
         }
      }

      private static ThrowingFunction _jvm_bridge_15() {
         return Requirements::new;
      }

      private static void _native_clinit_16() {
         _c_535a05 = new String[6];
         _b_e65ac3 = new byte[6][];
         _str_chunk_0();
         _sec_fbd4e2();
      }

      private static boolean _jvm_bridge_17(YamlValue var0) {
         return var0.isMap();
      }

      private static Requirements _jvm_bridge_18(YamlValue var0) {
         return kolbasa9305127846.kolbasa4637258091(var0);
      }

      private static DataResult _jvm_bridge_19(Object var0) {
         return DataResult.success(var0);
      }

      private static DataResult _jvm_bridge_20(YamlValue var0, YamlCodec var1) {
         return var0.decode(var1);
      }

      private static ThrowingFunction _jvm_bridge_21() {
         return _lambda_bridge_5();
      }

      private static List _jvm_bridge_22(Requirements var0) {
         return var0.getRequirements();
      }

      private static YamlValue _jvm_bridge_23(YamlCodec var0, Requirements var1) {
         return var0.encode(var1);
      }
   };
   public static final Requirements EMPTY = new Requirements(Collections.emptyList());
   private final List<ConditionalHandler> requirements;
   private static String[] _c_1a346e = new String[6];
   private static byte[][] _b_490488 = new byte[6][];

   public Requirements(List<ConditionalHandler> var1) {
      this.requirements = var1;
   }

   public boolean test(Menu var1, PlaceholderApplier var2, ExecuteContext var3) {
      return this._native_api_14(var1, var2, var3);
   }

   public List<ConditionalHandler> getRequirements() {
      return this._native_api_15();
   }

   public static Requirements empty() {
      return _native_api_16();
   }

   public boolean isEmpty() {
      return this._native_api_17();
   }

   @Override
   public String toString() {
      return this._native_api_18();
   }

   static {
      _str_chunk_0();
      _sec_a077a9();
   }

   private static void _sec_a077a9() {
   }

   private static Requirements _f_c53d5c() {
      return EMPTY;
   }

   private static Requirements _f_9953c0() {
      return EMPTY;
   }

   private static String _str_e7d532(int var0, int var1) {
      String var2 = _c_1a346e[var0];
      switch (var2 != null ? 66458337 : -856209082) {
         case -856209082:
            byte[] var3 = _b_490488[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               4,
               59,
               -78,
               -60,
               56,
               56,
               119,
               -11,
               -111,
               -118,
               115,
               -97,
               5,
               -6,
               107,
               93,
               -20,
               -115,
               -19,
               -21,
               57,
               61,
               18,
               -117,
               49,
               -67,
               100,
               -97,
               -78,
               -105,
               99,
               19
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -2145966311 : 1479741233) {
                  case -2145966311:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (45069088) {
                        case 45069088:
                           continue;
                        default:
                           throw null;
                     }
                  case 1479741233:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_1a346e[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         case 66458337:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_490488[0] = new byte[]{-53, -58, -98, -67, -76, -48, 80, -128, 17, 44, 82, -25, -112, 22};
      _b_490488[1] = new byte[]{15, -69, -70, 47, 43, -68, 43, 30, -102, 31, 106, 122, 18, 114, 99, -90, -87, 10, -16, 0, 48, -87, 28, 108};
      _b_490488[2] = new byte[]{-7, 7, -26, -111, -122, 22, 53, -94, 49};
      _b_490488[3] = new byte[]{-46, -59, 59, 103, -95, -53, -3};
      _b_490488[4] = new byte[]{-119, -13, 70, -63, -95};
      _b_490488[5] = new byte[]{-54, 125, -103, -89, -10, 127};
   }

   private boolean _native_api_14(Menu var1, PlaceholderApplier var2, ExecuteContext var3) {
      if ((8824 * 8825 & 1) != 0) {
         throw null;
      } else {
         int var4 = -106607396 + 106607397;

         for (ConditionalHandler var6 : this.requirements) {
            try {
               if (!_jvm_bridge_19(var6, var3, var2)) {
                  Commands var7 = _jvm_bridge_20(var6);
                  if (_jvm_bridge_21(var7)) {
                     return ((-75049168 + 75049168) != 0);
                  }

                  var4 = -151190782 + 151190782;
               } else {
                  Commands var9 = _jvm_bridge_22(var6);
                  if (_jvm_bridge_23(var9)) {
                     return (((139769105 ^ -139769104) + ((139769105 & -139769104) << 1)) != 0);
                  }
               }
            } catch (Exception var8) {
               _jvm_bridge_24(var1.loader())
                  .error(
                     new String(
                        new char[]{
                           (char)('\uefef' ^ '\uefa9'),
                           (char)(23044 ^ 23141),
                           (char)('읍' ^ '윤'),
                           (char)(4787 ^ 4831),
                           (char)(19279 ^ 19242),
                           (char)('酙' ^ '鄽'),
                           (char)(31085 ^ 31053),
                           (char)('홸' ^ '혌'),
                           (char)(18688 ^ 18799),
                           (char)(26220 ^ 26188),
                           (char)('뼀' ^ '뽣'),
                           (char)(21234 ^ 21146),
                           (char)(30255 ^ 30282),
                           (char)(12115 ^ 12080),
                           (char)(6779 ^ 6672),
                           (char)('騟' ^ '騿'),
                           (char)('멥' ^ '먗'),
                           (char)(20442 ^ 20415),
                           (char)('떒' ^ '뗣'),
                           (char)(19711 ^ 19594),
                           (char)('\ue54e' ^ '\ue527'),
                           (char)('뾶' ^ '뿄'),
                           (char)(30990 ^ 31083),
                           (char)(6159 ^ 6242),
                           (char)('騰' ^ '驕'),
                           (char)('큜' ^ '퀲'),
                           (char)(27939 ^ 27991),
                           (char)('좃' ^ '좹'),
                           (char)('苽' ^ '苝'),
                           (char)(24557 ^ 24470),
                           (char)('촠' ^ '쵝')
                        }
                     ),
                     var6,
                     var8
                  );
            }
         }

         return (boolean)var4;
      }
   }

   private List<ConditionalHandler> _native_api_15() {
      switch ((3281 * 3282 & 1) != 0 ? -1889737050 : -1921775555) {
         case -1921775555:
            return this.requirements;
         case -1889737050:
            throw null;
         default:
            throw null;
      }
   }

   private static Requirements _native_api_16() {
      switch ((9595 * 9596 & 1) != 0 ? -1149745453 : -2039679641) {
         case -2039679641:
            return _jvm_bridge_25();
         case -1149745453:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_17() {
      switch ((9147 * 9148 & 1) != 0 ? 126218494 : -1574061088) {
         case -1574061088:
            return ((switch (this != _jvm_bridge_26() ? -1370678737 : -1907895293) {
               case -1370678737 -> {
                  switch (this.requirements.isEmpty() ? -1663918741 : -1115530450) {
                     case -1663918741:
                        break;
                     case -1115530450:
                        yield 679904627 ^ 679904627;
                     default:
                        throw null;
                  }
               }
               case -1907895293 -> {
                  yield (136809130 ^ -136809129) + ((136809130 & -136809129) << 1);
                  switch (-699883134) {
                     case -699883134:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            }) != 0);
         case 126218494:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_18() {
      switch ((548 * 549 & 1) != 0 ? 1655722244 : -837054548) {
         case -837054548:
            String var1 = String.valueOf(this.requirements);
            return new String(
                  new char[]{
                     (char)('\ue531' ^ '\ue563'),
                     (char)(7708 ^ 7801),
                     (char)(28815 ^ 28926),
                     (char)(9925 ^ 9904),
                     (char)(19701 ^ 19612),
                     (char)('芛' ^ '苩'),
                     (char)('萸' ^ '葝'),
                     (char)('츐' ^ '칽'),
                     (char)('脪' ^ '腏'),
                     (char)(18631 ^ 18601),
                     (char)('躓' ^ '軧'),
                     (char)('썺' ^ '쌉'),
                     (char)(15530 ^ 15569),
                     (char)(9844 ^ 9734),
                     (char)(26551 ^ 26578),
                     (char)(4342 ^ 4231),
                     (char)('눟' ^ '뉪'),
                     (char)(14621 ^ 14708),
                     (char)(29422 ^ 29340),
                     (char)(21093 ^ 20992),
                     (char)('護' ^ '謚'),
                     (char)('홞' ^ '혻'),
                     (char)(32136 ^ 32230),
                     (char)(29282 ^ 29206),
                     (char)(20794 ^ 20809),
                     (char)(7558 ^ 7611)
                  }
               )
               + var1
               + new String(new char[]{(char)(24091 ^ 24166)});
         case 1655722244:
            throw null;
         default:
            throw null;
      }
   }

   private static boolean _jvm_bridge_19(ConditionalHandler var0, PlayerContext var1, PlaceholderApplier var2) {
      return var0.test(var1, var2);
   }

   private static Commands _jvm_bridge_20(ConditionalHandler var0) {
      return var0.elseCommands();
   }

   private static boolean _jvm_bridge_21(Commands var0) {
      return var0.isHasBreak();
   }

   private static Commands _jvm_bridge_22(ConditionalHandler var0) {
      return var0.doCommands();
   }

   private static boolean _jvm_bridge_23(Commands var0) {
      return var0.isHasBreak();
   }

   private static Logger _jvm_bridge_24(MenuLoader var0) {
      return var0.logger();
   }

   private static Requirements _jvm_bridge_25() {
      return _f_c53d5c();
   }

   private static Requirements _jvm_bridge_26() {
      return _f_9953c0();
   }
}
