package t.me.bruhstudio.bruhfunmenu.factory.fixer;

import dev.by1337.plc.PlaceholderResolver;
import dev.by1337.plc.PlaceholderSyntax;
import dev.by1337.plc.Placeholders;
import dev.by1337.yaml.YamlMap;
import dev.by1337.yaml.YamlValue;
import dev.by1337.yaml.codec.DataResult;
import dev.by1337.yaml.codec.YamlCodec;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Map.Entry;
import java.util.function.BiConsumer;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import t.me.bruhstudio.bruhfunmenu.factory.MenuCodecs;
import t.me.bruhstudio.bruhfunmenu.factory.MenuFilePostprocessor;
import t.me.bruhstudio.bruhfunmenu.slot.component.OnTickComponent;
import t.me.bruhstudio.bruhfunmenu.util.math.FastExpressionParser;

public class ItemFixer {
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
   private static final YamlValue REPLACE_TICKING = OnTickComponent.CODEC.encode(OnTickComponent.DEFAULT);
   private static final Logger log = LoggerFactory.getLogger(_str_f36514(18, 1995555642));
   private static final String FIXER;
   private static String[] _c_6078b = new String[28];
   private static byte[][] _b_380679 = new byte[28][];

   public static void fixItem(YamlMap var0) {
      _native_api_17(var0);
   }

   public static void fixItem(YamlMap var0, @Nullable YamlMap var1) {
      _native_api_18(var0, var1);
   }

   private static void rename(YamlMap var0, String var1, String var2) {
      _native_api_19(var0, var1, var2);
   }

   private static Object fixDisplay(Object var0) {
      return _native_api_20(var0);
   }

   private static Object fixDisplay(Object var0, boolean var1) {
      return _native_api_21(var0, var1);
   }

   private static void replacePlaceholders(YamlMap var0, @Nullable YamlMap var1) {
      _native_api_22(var0, var1);
   }

   private static PlaceholderResolver<Void> mapToResolver(String var0, YamlMap var1) {
      return _native_api_23(var0, var1);
   }

   private static Object replacePlaceholders(Object var0, PlaceholderResolver<Void> var1) {
      return _native_api_24(var0, var1);
   }

   static {
      _str_chunk_0();
      _str_chunk_1();
      _sec_2b9e9d();
      String var0 = ItemFixer.class.getName().replace(_str_f36514(19, -687239884), _str_f36514(20, 893589999));
      FIXER = _str_f36514(21, -1818462035) + var0;
   }

   private static BiConsumer _lambda_bridge_10(Placeholders var0) {
      return _jvm_bridge_25(var0);
   }

   private static void _sec_2b9e9d() {
   }

   private static String _f_78e280() {
      return FIXER;
   }

   private static String _f_98e50f() {
      return FIXER;
   }

   private static YamlValue _f_a260a9() {
      return REPLACE_TICKING;
   }

   private static String _str_f36514(int var0, int var1) {
      String var2 = _c_6078b[var0];
      switch (var2 != null ? -135367101 : -1828099491) {
         case -1828099491:
            byte[] var3 = _b_380679[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               16, 58, -89, 115, 114, 114, 66, -126, 44, -2, 123, -2, 54, 4, 2, -91, -87, -56, 11, 94, 76, 99, 98, -111, 107, 17, 89, -91, 127, 115, 2, -78
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -1725560851 : 1352902183) {
                  case -1725560851:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-2126638975) {
                        case -2126638975:
                           continue;
                        default:
                           throw null;
                     }
                  case 1352902183:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_6078b[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         case -135367101:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_380679[0] = new byte[]{-124, -106, -45, 113, -65, -60, 37, -114, -87, 95};
      _b_380679[1] = new byte[]{70, -95, -28, -17, 15, -13, 18, 16, 107, 104};
      _b_380679[2] = new byte[]{25, 75, -78, 82, 123};
      _b_380679[3] = new byte[]{72, -93, 121, -76};
      _b_380679[4] = new byte[]{-38, -18, 9, 21, -111, -67, -20, -30};
      _b_380679[5] = new byte[]{56, -18, -64, 122, 115, -67, 37, -115, 7, 42, 11, -27, 5, -36, 110, -81};
      _b_380679[6] = new byte[]{-42, 27, -92, -39, -78, 88, 105};
      _b_380679[7] = new byte[]{85, 36, 89, 44};
      _b_380679[8] = new byte[]{-51, 71, 120, -114};
      _b_380679[9] = new byte[]{-83, -90, 32, -2, -46, -23, -63};
      _b_380679[10] = new byte[]{-105, -22, -58, 64, -13, -81, 23};
      _b_380679[11] = new byte[]{118, 126, -72, -82, 85, 52, 25, 83, 7, -65, 102, 50, 26, 65};
      _b_380679[12] = new byte[]{78, -47, 65, 8, 109, -101, -32, -11, 63, 16, -97, -108, 34, -18, -96, -64, -78, 44, -24, 56, 82};
      _b_380679[13] = new byte[]{-15, -57, 4, 127, -38, -102, -24, -111, -63, 22, -39, -26, -98, -27, -91, -73, 1, 46, -93, 96, -80, -125, -57, -101, -62};
      _b_380679[14] = new byte[]{-67, 53, -30, -14, -42};
   }

   private static void _str_chunk_1() {
      _b_380679[15] = new byte[]{-32, 88, -106, 39, -117, 25, 116, -53, -73, -100};
      _b_380679[16] = new byte[]{-76, -20, -78, -100};
      _b_380679[17] = new byte[]{84};
      _b_380679[18] = new byte[]{104, -117, 35, 109, 14, -60, -35, -71, 115, 83, -1};
      _b_380679[19] = new byte[]{10};
      _b_380679[20] = new byte[]{-96};
      _b_380679[21] = new byte[]{-103};
      _b_380679[22] = new byte[]{-75, -117, 19, -25, -108, -42, -3, 26, -58, 20, -62, 107, -55, -92};
      _b_380679[23] = new byte[]{88, 64, 62, 69, 34, 12, -113, -76, 100, -111, -13, -58, 98, 118, -101, -125, -81, -75, -121, 104, 6, 13, -3, -85};
      _b_380679[24] = new byte[]{119, -120, -15, -70, 86, -46, 2, 73, 22};
      _b_380679[25] = new byte[]{-111, -50, -67, 12, -68, -117, 91};
      _b_380679[26] = new byte[]{62, -7, 113, 106, 72};
      _b_380679[27] = new byte[]{30, -123, 28, -35, 124, -52};
   }

   private static void _native_api_17(YamlMap var0) {
      switch ((2587 * 2588 & 1) != 0 ? -645558671 : 575738008) {
         case -645558671:
            throw null;
         case 575738008:
            _jvm_bridge_26(var0, null);
            return;
         default:
            throw null;
      }
   }

   private static void _native_api_18(YamlMap var0, YamlMap var1) {
      switch ((4858 * 4859 & 1) != 0 ? 2128308735 : 2025018753) {
         case 2025018753:
            switch (!_jvm_bridge_28(var0, _jvm_bridge_27()) ? -1120011683 : 1378260864) {
               case -1120011683:
                  _jvm_bridge_30(var0, _jvm_bridge_29(), Boolean.valueOf(((497381804 ^ 497381805) != 0)));
                  _jvm_bridge_31(var0, _str_f36514(0, 1763165664), _str_f36514(1, -148835806));
                  _jvm_bridge_32(var0, _str_f36514(2, 1434066298), _str_f36514(3, -1280182997));
                  _jvm_bridge_33(var0, _str_f36514(4, 298565052), _str_f36514(5, 2114108766));
                  _jvm_bridge_34(var0, _str_f36514(5, 2114108766), _str_f36514(6, -597930071));
                  _jvm_bridge_35(var0, var1);
                  _jvm_bridge_38(var0, _str_f36514(7, 982744875), _jvm_bridge_37(_jvm_bridge_36(var0, _str_f36514(7, 982744875))));
                  switch (_jvm_bridge_39(var0, _str_f36514(8, -1733487951)) ? -973718760 : -330042594) {
                     case -973718760:
                        _jvm_bridge_42(
                           var0, _str_f36514(8, -1733487951), _jvm_bridge_41(_jvm_bridge_40(var0, _str_f36514(8, -1733487951)), MenuCodecs.STR_LIST).result()
                        );
                     case -330042594:
                        switch (Objects.equals(_jvm_bridge_43(var0, _str_f36514(9, -421202487)), Boolean.valueOf(((-1415315910 ^ -1415315909) != 0)))
                           ? 1817495245
                           : -748721753) {
                           case 1817495245:
                              label99:
                              switch (_jvm_bridge_44(var0, _str_f36514(10, 1195294440)) ? -350012789 : -206967290) {
                                 case -350012789:
                                    _jvm_bridge_45(
                                       var0,
                                       _str_f36514(11, -1518984638),
                                       Boolean.valueOf((((237416324 ^ -237416324) + ((237416324 & -237416324) << 1)) != 0))
                                    );
                                    _jvm_bridge_46(var0, _str_f36514(12, 59739514), _str_f36514(13, 1640401288));
                                    switch (-678464841) {
                                       case -678464841:
                                          break label99;
                                       default:
                                          throw null;
                                    }
                                 case -206967290:
                                    _jvm_bridge_47(var0, _str_f36514(11, -1518984638), Boolean.valueOf(((-175259491 + 175259492) != 0)));
                                    _jvm_bridge_50(var0, _str_f36514(10, 1195294440), _jvm_bridge_49(_jvm_bridge_48()));
                                    break;
                                 default:
                                    throw null;
                              }
                           case -748721753:
                              switch (_jvm_bridge_51(var0, _str_f36514(14, -836738622)) ? 876427311 : -175209370) {
                                 case -175209370:
                                    return;
                                 case 876427311:
                                    Object var2 = _jvm_bridge_53(_jvm_bridge_52(var0, _str_f36514(14, -836738622)));
                                    _jvm_bridge_54(var0, _str_f36514(14, -836738622), var2);
                                    switch (var2 instanceof Map ? -233969105 : 754048412) {
                                       case -233969105:
                                          Map var3 = (Map)var2;
                                          Iterator var8 = var3.entrySet().iterator();

                                          while (true) {
                                             switch (var8.hasNext() ? -818382045 : -399017080) {
                                                case -818382045:
                                                   Entry var9 = (Entry)var8.next();
                                                   Object var11 = var9.getValue();
                                                   switch (var11 instanceof LinkedHashMap ? 1408576485 : -558448798) {
                                                      case 1408576485:
                                                         LinkedHashMap var10 = (LinkedHashMap)var11;
                                                         var11 = new YamlMap(var10);
                                                         _jvm_bridge_55((YamlMap)var11, _str_f36514(15, 743965908), _str_f36514(16, -1973377840));
                                                         _jvm_bridge_56((YamlMap)var11, var0);
                                                      case -558448798:
                                                         switch (-41849377) {
                                                            case -41849377:
                                                               continue;
                                                            default:
                                                               throw null;
                                                         }
                                                      default:
                                                         throw null;
                                                   }
                                                case -399017080:
                                                   switch (-369497955) {
                                                      case -369497955:
                                                         return;
                                                      default:
                                                         throw null;
                                                   }
                                                default:
                                                   throw null;
                                             }
                                          }
                                       case 754048412:
                                          switch (var2 instanceof Collection ? -423060663 : 673113475) {
                                             case -423060663:
                                                Iterator var4 = ((Collection)var2).iterator();

                                                while (true) {
                                                   switch (var4.hasNext() ? 1930509427 : -1109319405) {
                                                      case -1109319405:
                                                         return;
                                                      case 1930509427:
                                                         Object var5 = var4.next();
                                                         switch (var5 instanceof LinkedHashMap ? 1122900095 : 445413135) {
                                                            case 1122900095:
                                                               LinkedHashMap var6 = (LinkedHashMap)var5;
                                                               YamlMap var7 = new YamlMap(var6);
                                                               _jvm_bridge_57(var7, _str_f36514(15, 743965908), _str_f36514(16, -1973377840));
                                                               _jvm_bridge_58(var7, var0);
                                                            case 445413135:
                                                               switch (-1062164109) {
                                                                  case -1062164109:
                                                                     continue;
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
                                             case 673113475:
                                                return;
                                             default:
                                                throw null;
                                          }
                                       default:
                                          throw null;
                                    }
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case 1378260864:
                  return;
               default:
                  throw null;
            }
         case 2128308735:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_19(YamlMap var0, String var1, String var2) {
      switch ((8638 * 8639 & 1) != 0 ? 316923964 : 808867953) {
         case 316923964:
            throw null;
         case 808867953:
            switch (_jvm_bridge_59(var0, var1) ? -2079540778 : 222082335) {
               case -2079540778:
                  _jvm_bridge_60(var0).put(var2, _jvm_bridge_61(var0).remove(var1));
                  _jvm_bridge_62(
                     var0,
                     new String(
                           new char[]{
                              (char)('ꍄ' ^ 'ꍠ'),
                              (char)(4652 ^ 4702),
                              (char)('샷' ^ '삒'),
                              (char)('툶' ^ '퉘'),
                              (char)('칩' ^ '츈'),
                              (char)(17037 ^ 17120),
                              (char)('\ue024' ^ '\ue041'),
                              (char)('鋭' ^ '鋀')
                           }
                        )
                        + var1,
                     var2
                  );
               case 222082335:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static Object _native_api_20(Object var0) {
      switch ((5984 * 5985 & 1) != 0 ? -1754201875 : 448897812) {
         case -1754201875:
            throw null;
         case 448897812:
            return _jvm_bridge_63(var0, ((612803440 ^ 612803440) != 0));
         default:
            throw null;
      }
   }

   private static Object _native_api_21(Object var0, boolean var1) {
      switch ((9522 * 9523 & 1) != 0 ? 567353683 : 446625513) {
         case 446625513:
            switch (var0 == null ? 1430827219 : 400413114) {
               case 400413114:
                  switch (var0 instanceof Collection ? -1611612929 : -1201183413) {
                     case -1611612929:
                        Collection var2 = (Collection)var0;
                        switch (-717607660) {
                           case -717607660:
                              ArrayList var10 = new ArrayList();
                              Iterator var4 = var2.iterator();

                              while (true) {
                                 switch (var4.hasNext() ? -839218466 : 1658591831) {
                                    case -839218466:
                                       Object var5 = var4.next();
                                       Object var6 = _jvm_bridge_64(var5, ((-483028972 ^ -483028971) != 0));
                                       label140:
                                       switch (var6 instanceof Collection ? -242915230 : -1528340147) {
                                          case -1528340147:
                                             String var11 = String.valueOf(var6);
                                             switch (var11.contains(new String(new char[]{(char)('鼅' ^ '鼏')})) ? 24276981 : 514676794) {
                                                case 24276981:
                                                   var10.addAll(Arrays.asList(var11.split(_str_f36514(17, -390580146))));
                                                   switch (511477026) {
                                                      case 511477026:
                                                         break label140;
                                                      default:
                                                         throw null;
                                                   }
                                                case 514676794:
                                                   var10.add(var11);
                                                   break label140;
                                                default:
                                                   throw null;
                                             }
                                          case -242915230:
                                             Iterator var7 = ((Collection)var6).iterator();

                                             while (true) {
                                                switch (var7.hasNext() ? -1283997282 : 165720734) {
                                                   case -1283997282:
                                                      Object var8 = var7.next();
                                                      String var9 = String.valueOf(var8);
                                                      label116:
                                                      switch (var9.contains(new String(new char[]{(char)('鼥' ^ '鼯')})) ? -1783327770 : 2099406774) {
                                                         case -1783327770:
                                                            var10.addAll(Arrays.asList(var9.split(new String(new char[]{(char)('ꯙ' ^ 'ꯓ')}))));
                                                            switch (71207295) {
                                                               case 71207295:
                                                                  break label116;
                                                               default:
                                                                  throw null;
                                                            }
                                                         case 2099406774:
                                                            var10.add(var9);
                                                            break;
                                                         default:
                                                            throw null;
                                                      }

                                                      switch (385096662) {
                                                         case 385096662:
                                                            continue;
                                                         default:
                                                            throw null;
                                                      }
                                                   case 165720734:
                                                      switch (215214637) {
                                                         case 215214637:
                                                            break label140;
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

                                       switch (333600799) {
                                          case 333600799:
                                             continue;
                                          default:
                                             throw null;
                                       }
                                    case 1658591831:
                                       return var10;
                                    default:
                                       throw null;
                                 }
                              }
                           default:
                              throw null;
                        }
                     case -1201183413:
                        switch (var0 instanceof String ? 922934588 : 224110991) {
                           case 922934588:
                              String var3 = (String)var0;
                              switch (!var1 ? -1370621498 : 645713817) {
                                 case -1370621498:
                                    break;
                                 case 645713817:
                                    return switch (var3.contains(new String(new char[]{(char)('\ued87' ^ '\ued8d')})) ? 1885181699 : -1335680324) {
                                       case -1335680324 -> var3;
                                       case 1885181699 -> {
                                          yield Arrays.asList(var3.split(new String(new char[]{(char)(12416 ^ 12426)})));
                                          switch (846645741) {
                                             case 846645741:
                                             default:
                                                throw null;
                                          }
                                       }
                                       default -> throw null;
                                    };
                                 default:
                                    throw null;
                              }
                           case 224110991:
                              return var0;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case 1430827219:
                  return null;
               default:
                  throw null;
            }
         case 567353683:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_22(YamlMap var0, YamlMap var1) {
      switch ((360 * 361 & 1) != 0 ? -2133047347 : -1438469531) {
         case -2133047347:
            throw null;
         case -1438469531:
            PlaceholderResolver var2 = _jvm_bridge_65(
                  new String(new char[]{(char)('\ue4f1' ^ '\ue490'), (char)(12101 ^ 12087), (char)('먠' ^ '멇'), (char)('\ude03' ^ '\ude70')}), var0
               )
               .and(
                  new PlaceholderResolver<Void>() {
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
                     private static String[] _c_cc0a5d;
                     private static byte[][] _b_b0e07d;

                     public boolean has(String var1, PlaceholderSyntax var2) {
                        return this._native_api_9(var1, var2);
                     }

                     @Nullable
                     public String resolve(String var1, String var2, @Nullable Void var3, PlaceholderSyntax var4) {
                        return this._native_api_10(var1, var2, var3, var4);
                     }

                     private static void _sec_c28a5() {
                     }

                     static {
                        _native_clinit_12();
                     }

                     private static String _str_c82703(int var0, int var1) {
                        String var2 = _c_cc0a5d[var0];
                        switch (var2 != null ? -644965813 : 461099671) {
                           case -644965813:
                              return var2;
                           case 461099671:
                              byte[] var3 = _b_b0e07d[var0];
                              byte[] var4 = new byte[var3.length];
                              byte[] var5 = new byte[]{
                                 69,
                                 41,
                                 70,
                                 22,
                                 -3,
                                 -20,
                                 99,
                                 -7,
                                 34,
                                 -5,
                                 74,
                                 -4,
                                 -11,
                                 -9,
                                 76,
                                 -24,
                                 -120,
                                 18,
                                 111,
                                 -87,
                                 -45,
                                 112,
                                 -28,
                                 -80,
                                 24,
                                 -107,
                                 93,
                                 120,
                                 -79,
                                 87,
                                 33,
                                 -20
                              };
                              int var6 = 0;

                              while (true) {
                                 switch (var6 < var3.length ? 160815605 : 1784007343) {
                                    case 160815605:
                                       var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                                       var6++;
                                       switch (-651432439) {
                                          case -651432439:
                                             continue;
                                          default:
                                             throw null;
                                       }
                                    case 1784007343:
                                       String var7 = new String(var4, StandardCharsets.UTF_8);
                                       _c_cc0a5d[var0] = var7;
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
                        _b_b0e07d[0] = new byte[]{71, -22, -18, 111, -68, 58, -64, -116, 111, 99, -17, -124, -83, 37};
                        _b_b0e07d[1] = new byte[]{102, 96, -53, -3, -58, -95, -70, 18, 1, -89, -42, 25, -54, -74, -63, 19, -27, 92, -9, 66, -14, 45, 111, 87};
                        _b_b0e07d[2] = new byte[]{-92, -93, -106, 67, 95, 116, -91, -82, -98};
                        _b_b0e07d[3] = new byte[]{81, -11, 75, -75, -90, 61, 109};
                        _b_b0e07d[4] = new byte[]{122, -21, 54, 19, -42};
                        _b_b0e07d[5] = new byte[]{-77, 25, -23, 117, 11, -35};
                     }

                     private boolean _native_api_9(String var1, PlaceholderSyntax var2) {
                        switch ((3229 * 3230 & 1) != 0 ? -1754069671 : -1673762366) {
                           case -1754069671:
                              throw null;
                           case -1673762366:
                              return var1.equals(new String(new char[]{(char)(25259 ^ 25286), (char)('떚' ^ '뗻'), (char)('鵜' ^ '鴨'), (char)(25200 ^ 25112)}));
                           default:
                              throw null;
                        }
                     }

                     private String _native_api_10(String var1, String var2, Void var3, PlaceholderSyntax var4) {
                        if ((7375 * 7376 & 1) != 0) {
                           throw null;
                        } else if (!var2.contains(new String(new char[]{(char)('\ue888' ^ '\ue8ad')}))
                           && !var2.contains(new String(new char[]{(char)(14919 ^ 14908)}))
                           && !var2.contains(new String(new char[]{(char)(23368 ^ 23354), (char)('쐾' ^ '쑐'), (char)(25710 ^ 25610)}))) {
                           try {
                              return String.valueOf(_jvm_bridge_13(var2));
                           } catch (FastExpressionParser.MathFormatException var6) {
                              ItemFixer.log.error(_jvm_bridge_14(var6), var6);
                              return null;
                           }
                        } else {
                           return null;
                        }
                     }

                     private String _native_api_11(String var1, String var2, Object var3, PlaceholderSyntax var4) {
                        switch ((1070 * 1071 & 1) != 0 ? -1691015046 : -154293236) {
                           case -1691015046:
                              throw null;
                           case -154293236:
                              return _jvm_bridge_15(this, var1, var2, (Void)var3, var4);
                           default:
                              throw null;
                        }
                     }

                     private static void _native_clinit_12() {
                        _c_cc0a5d = new String[6];
                        _b_b0e07d = new byte[6][];
                        _str_chunk_0();
                        _sec_c28a5();
                     }

                     private static double _jvm_bridge_13(String var0) {
                        return FastExpressionParser.parse(var0);
                     }

                     private static String _jvm_bridge_14(FastExpressionParser.MathFormatException var0) {
                        return var0.getMessage();
                     }

                     private static String _jvm_bridge_15(PlaceholderResolver var0, String var1, String var2, Void var3, PlaceholderSyntax var4) {
                        return var0.resolve(var1, var2, var3, var4);
                     }
                  }
               );
            switch (var1 != null ? 635558878 : -1537225657) {
               case 635558878:
                  var2 = var2.and(
                     _jvm_bridge_66(new String(new char[]{(char)(10183 ^ 10150), (char)(12591 ^ 12637), (char)('聧' ^ '耀'), (char)('词' ^ '设')}), var1)
                  );
               case -1537225657:
                  Map var3 = (Map)_jvm_bridge_68(_jvm_bridge_67(var0), var2);
                  _jvm_bridge_69(var0).clear();
                  _jvm_bridge_70(var0).putAll(var3);
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static PlaceholderResolver<Void> _native_api_23(String var0, YamlMap var1) {
      switch ((6850 * 6851 & 1) != 0 ? -1139029382 : 1498369097) {
         case -1139029382:
            throw null;
         case 1498369097:
            DataResult var2 = _jvm_bridge_72(_jvm_bridge_71(var1, var0), MenuCodecs.ARGS_CODEC);
            switch (var2.hasResult() ? -246065685 : -1046911847) {
               case -1046911847:
                  return new Placeholders();
               case -246065685:
                  Map var3 = (Map)var2.result();
                  Placeholders var4 = new Placeholders();
                  Objects.requireNonNull(var4);
                  var3.forEach(_jvm_bridge_73(var4));
                  return var4;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static Object _native_api_24(Object var0, PlaceholderResolver<Void> var1) {
      switch ((7659 * 7660 & 1) != 0 ? -1858105917 : -1146038696) {
         case -1858105917:
            throw null;
         case -1146038696:
            switch (var0 instanceof Map ? -1732016637 : 1239269154) {
               case -1732016637:
                  Map var2 = (Map)var0;
                  Map var9 = var2;
                  LinkedHashMap var10 = new LinkedHashMap();
                  Iterator var11 = var2.keySet().iterator();

                  while (true) {
                     switch (var11.hasNext() ? 1524265827 : -1365785304) {
                        case -1365785304:
                           return var10;
                        case 1524265827:
                           String var7 = (String)var11.next();
                           var10.put(var7, _jvm_bridge_74(var9.get(var7), var1));
                           switch (-1127925840) {
                              case -1127925840:
                                 continue;
                              default:
                                 throw null;
                           }
                        default:
                           throw null;
                     }
                  }
               case 1239269154:
                  switch (var0 instanceof Collection ? 1781296606 : 769154490) {
                     case 769154490:
                        return switch (var0 instanceof String ? -1823246313 : -1389910211) {
                           case -1823246313 -> {
                              String var8 = (String)var0;
                              yield var1.setPlaceholders(var8, null);
                              switch (-776190488) {
                                 case -776190488:
                                 default:
                                    throw null;
                              }
                           }
                           case -1389910211 -> var0;
                           default -> throw null;
                        };
                     case 1781296606:
                        Collection var3 = (Collection)var0;
                        switch (-626210360) {
                           case -626210360:
                              ArrayList var4 = new ArrayList();
                              Iterator var5 = var3.iterator();

                              while (true) {
                                 switch (var5.hasNext() ? 680628436 : 770418435) {
                                    case 680628436:
                                       Object var6 = var5.next();
                                       var4.add(_jvm_bridge_75(var6, var1));
                                       switch (1162061829) {
                                          case 1162061829:
                                             continue;
                                          default:
                                             throw null;
                                       }
                                    case 770418435:
                                       return var4;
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
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static BiConsumer _jvm_bridge_25(Placeholders var0) {
      return var0::of;
   }

   private static void _jvm_bridge_26(YamlMap var0, YamlMap var1) {
      fixItem(var0, var1);
   }

   private static String _jvm_bridge_27() {
      return _f_78e280();
   }

   private static boolean _jvm_bridge_28(YamlMap var0, String var1) {
      return var0.has(var1);
   }

   private static String _jvm_bridge_29() {
      return _f_98e50f();
   }

   private static void _jvm_bridge_30(YamlMap var0, String var1, Object var2) {
      var0.set(var1, var2);
   }

   private static void _jvm_bridge_31(YamlMap var0, String var1, String var2) {
      rename(var0, var1, var2);
   }

   private static void _jvm_bridge_32(YamlMap var0, String var1, String var2) {
      rename(var0, var1, var2);
   }

   private static void _jvm_bridge_33(YamlMap var0, String var1, String var2) {
      rename(var0, var1, var2);
   }

   private static void _jvm_bridge_34(YamlMap var0, String var1, String var2) {
      rename(var0, var1, var2);
   }

   private static void _jvm_bridge_35(YamlMap var0, YamlMap var1) {
      replacePlaceholders(var0, var1);
   }

   private static Object _jvm_bridge_36(YamlMap var0, String var1) {
      return var0.getRaw(var1);
   }

   private static Object _jvm_bridge_37(Object var0) {
      return fixDisplay(var0);
   }

   private static void _jvm_bridge_38(YamlMap var0, String var1, Object var2) {
      var0.set(var1, var2);
   }

   private static boolean _jvm_bridge_39(YamlMap var0, String var1) {
      return var0.has(var1);
   }

   private static YamlValue _jvm_bridge_40(YamlMap var0, String var1) {
      return var0.get(var1);
   }

   private static DataResult _jvm_bridge_41(YamlValue var0, YamlCodec var1) {
      return var0.decode(var1);
   }

   private static void _jvm_bridge_42(YamlMap var0, String var1, Object var2) {
      var0.set(var1, var2);
   }

   private static Object _jvm_bridge_43(YamlMap var0, String var1) {
      return var0.getRaw(var1);
   }

   private static boolean _jvm_bridge_44(YamlMap var0, String var1) {
      return var0.has(var1);
   }

   private static void _jvm_bridge_45(YamlMap var0, String var1, Object var2) {
      var0.set(var1, var2);
   }

   private static void _jvm_bridge_46(YamlMap var0, String var1, Object var2) {
      var0.set(var1, var2);
   }

   private static void _jvm_bridge_47(YamlMap var0, String var1, Object var2) {
      var0.set(var1, var2);
   }

   private static YamlValue _jvm_bridge_48() {
      return _f_a260a9();
   }

   private static Object _jvm_bridge_49(YamlValue var0) {
      return var0.getValue();
   }

   private static void _jvm_bridge_50(YamlMap var0, String var1, Object var2) {
      var0.set(var1, var2);
   }

   private static boolean _jvm_bridge_51(YamlMap var0, String var1) {
      return var0.has(var1);
   }

   private static Object _jvm_bridge_52(YamlMap var0, String var1) {
      return var0.getRaw(var1);
   }

   private static Object _jvm_bridge_53(Object var0) {
      return MenuFilePostprocessor.deepCopy(var0);
   }

   private static void _jvm_bridge_54(YamlMap var0, String var1, Object var2) {
      var0.set(var1, var2);
   }

   private static void _jvm_bridge_55(YamlMap var0, String var1, Object var2) {
      var0.set(var1, var2);
   }

   private static void _jvm_bridge_56(YamlMap var0, YamlMap var1) {
      fixItem(var0, var1);
   }

   private static void _jvm_bridge_57(YamlMap var0, String var1, Object var2) {
      var0.set(var1, var2);
   }

   private static void _jvm_bridge_58(YamlMap var0, YamlMap var1) {
      fixItem(var0, var1);
   }

   private static boolean _jvm_bridge_59(YamlMap var0, String var1) {
      return var0.has(var1);
   }

   private static LinkedHashMap _jvm_bridge_60(YamlMap var0) {
      return var0.getRaw();
   }

   private static LinkedHashMap _jvm_bridge_61(YamlMap var0) {
      return var0.getRaw();
   }

   private static void _jvm_bridge_62(YamlMap var0, String var1, Object var2) {
      var0.set(var1, var2);
   }

   private static Object _jvm_bridge_63(Object var0, boolean var1) {
      return fixDisplay(var0, var1);
   }

   private static Object _jvm_bridge_64(Object var0, boolean var1) {
      return fixDisplay(var0, var1);
   }

   private static PlaceholderResolver _jvm_bridge_65(String var0, YamlMap var1) {
      return mapToResolver(var0, var1);
   }

   private static PlaceholderResolver _jvm_bridge_66(String var0, YamlMap var1) {
      return mapToResolver(var0, var1);
   }

   private static LinkedHashMap _jvm_bridge_67(YamlMap var0) {
      return var0.getRaw();
   }

   private static Object _jvm_bridge_68(Object var0, PlaceholderResolver var1) {
      return replacePlaceholders(var0, var1);
   }

   private static LinkedHashMap _jvm_bridge_69(YamlMap var0) {
      return var0.getRaw();
   }

   private static LinkedHashMap _jvm_bridge_70(YamlMap var0) {
      return var0.getRaw();
   }

   private static YamlValue _jvm_bridge_71(YamlMap var0, String var1) {
      return var0.get(var1);
   }

   private static DataResult _jvm_bridge_72(YamlValue var0, YamlCodec var1) {
      return var0.decode(var1);
   }

   private static BiConsumer _jvm_bridge_73(Placeholders var0) {
      return _lambda_bridge_10(var0);
   }

   private static Object _jvm_bridge_74(Object var0, PlaceholderResolver var1) {
      return replacePlaceholders(var0, var1);
   }

   private static Object _jvm_bridge_75(Object var0, PlaceholderResolver var1) {
      return replacePlaceholders(var0, var1);
   }
}
