package t.me.bruhstudio.bruhfunmenu.factory;

import dev.by1337.cmd.CommandReader;
import dev.by1337.yaml.YamlMap;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.UnaryOperator;
import java.util.regex.Pattern;
import t.me.bruhstudio.bruhfunmenu.yaml.BoostedYamlMaps;

public class MenuFilePostprocessor {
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
   private static final String SOFT_MERGE_TAG = "<<+";
   private static final String HARD_MERGE_TAG = "<<*";
   private static final Pattern LEGACY_MATH = Pattern.compile(_str_cb7efe(29, -2078927081));
   private static final Pattern LEGACY_VARIABLE = Pattern.compile(_str_cb7efe(30, -488737823));
   private static String[] _c_9daea2 = new String[37];
   private static byte[][] _b_6aeffa = new byte[37][];

   public static YamlMap apply(String var0) throws InvalidMenuConfigException {
      return _native_api_27(var0);
   }

   private static Object fixPlaceholders(Object var0) {
      return _native_api_28(var0);
   }

   private static String fixCommands(String var0) {
      return _native_api_29(var0);
   }

   private static Object process(Object var0, String var1) throws InvalidMenuConfigException {
      return _native_api_30(var0, var1);
   }

   private static void merge(Map<String, Object> var0, Map<String, Object> var1, boolean var2) {
      _native_api_31(var0, var1, var2);
   }

   public static Object deepCopy(Object var0) {
      return _native_api_32(var0);
   }

   public static String quoteAndEscape(String var0, boolean var1) {
      return _native_api_33(var0, var1);
   }

   static {
      _str_chunk_0();
      _str_chunk_1();
      _str_chunk_2();
      _sec_e6cd38();
   }

   private static Consumer _lambda_bridge_13() {
      return _jvm_bridge_38();
   }

   private static UnaryOperator _lambda_bridge_14() {
      return _jvm_bridge_39();
   }

   private static Function _lambda_bridge_15() {
      return _jvm_bridge_40();
   }

   private static Function _lambda_bridge_16() {
      return _jvm_bridge_41();
   }

   private static Function _lambda_bridge_17() {
      return _jvm_bridge_42();
   }

   private static void _sec_e6cd38() {
   }

   private static Pattern _f_7daaea() {
      return LEGACY_MATH;
   }

   private static Pattern _f_e1c8f4() {
      return LEGACY_VARIABLE;
   }

   private static String _str_cb7efe(int var0, int var1) {
      String var2 = _c_9daea2[var0];
      switch (var2 != null ? 1395330695 : -1364389468) {
         case -1364389468:
            byte[] var3 = _b_6aeffa[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -126,
               -86,
               60,
               47,
               -74,
               -33,
               -3,
               -66,
               70,
               113,
               112,
               -119,
               -23,
               -86,
               -34,
               -98,
               -7,
               -21,
               -74,
               -33,
               -4,
               -31,
               7,
               5,
               63,
               -112,
               -113,
               -39,
               71,
               16,
               -92,
               -60
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 819667411 : 2119487318) {
                  case 819667411:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (2005779491) {
                        case 2005779491:
                           continue;
                        default:
                           throw null;
                     }
                  case 2119487318:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_9daea2[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         case 1395330695:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_6aeffa[0] = new byte[]{48, -8, 3, 41, 27, -96, -110, -26, -14};
      _b_6aeffa[1] = new byte[]{12, 75, 54, -73, 39, 118, -89, 120, -50};
      _b_6aeffa[2] = new byte[]{20, -52, 105, 21, 63, -108, -8, -38, -101, 24};
      _b_6aeffa[3] = new byte[]{28, -24, -95, -13, 55, -43, 48, 60, -109, 60};
      _b_6aeffa[4] = new byte[]{-63, -80, -35, 81, -22, -24, 76, -98, 78, 41, -115};
      _b_6aeffa[5] = new byte[]{-116, 98, 20, 62, -89, 95, -123, -15, 3, -5, 68};
      _b_6aeffa[6] = new byte[]{-45, 19, 76, -100, -8, 75, -35, 83, 92, -118, 81, 41};
      _b_6aeffa[7] = new byte[]{109, 109, -121, 122, 70, 80, 22, -75, -30, -12, -102, -49};
      _b_6aeffa[8] = new byte[]{26, 78, -69, -40, 49, 22, 42, 23, -107, -41, -90, 32, 119};
      _b_6aeffa[9] = new byte[]{51, 12, -14, -90, 24, 49, 99, 105, -68, -107, -17, 94, 94};
      _b_6aeffa[10] = new byte[]{-98, -81, 48, 1, -100};
      _b_6aeffa[11] = new byte[]{-107, 92, 98, -1, -78, 126, -26, 43, 87};
      _b_6aeffa[12] = new byte[]{-89, -41};
      _b_6aeffa[13] = new byte[]{-85, -38, -128, 50};
      _b_6aeffa[14] = new byte[]{-116, 66, 12, -108, -68, 45, -36, 20, 126, -75, 81, 41, -29, 93, -22, 40, -55, 2, -66, 48};
   }

   private static void _str_chunk_1() {
      _b_6aeffa[15] = new byte[]{-7, -41, 103, 86, -55, -72, -73, -42, 43, 0, 58, -21, -106, -56, -127, -22, -100, -105, -11, -46};
      _b_6aeffa[16] = new byte[]{-123, -25, 118, -35, -113, -116, -117, 21};
      _b_6aeffa[17] = new byte[]{-93, 72, -86, -78, -105};
      _b_6aeffa[18] = new byte[]{80};
      _b_6aeffa[19] = new byte[]{-45, 110, 19, -100, -35, 10, -31, 4, 45, -81, 86, 45, -66, 45};
      _b_6aeffa[20] = new byte[]{-22, 1, 120, 94, -60, 101, -86, -58, 52, -64, 61, -17, -121, 98};
      _b_6aeffa[21] = new byte[]{97, 88, -127, -40, 20, 60};
      _b_6aeffa[22] = new byte[]{-98, -117, -115};
      _b_6aeffa[23] = new byte[]{105, 101, -80};
      _b_6aeffa[24] = new byte[]{-66};
      _b_6aeffa[25] = new byte[]{
         -99,
         19,
         -44,
         -126,
         -87,
         64,
         21,
         17,
         89,
         -26,
         -104,
         41,
         -10,
         61,
         55,
         4,
         -25,
         64,
         -82,
         20,
         -113,
         22,
         -113,
         -50,
         79,
         103,
         7,
         -30,
         88,
         -113,
         76,
         100,
         -99,
         53,
         36,
         -27,
         -8,
         40,
         122,
         117,
         49,
         -121,
         -55,
         66,
         -104,
         93,
         92,
         -91,
         -26,
         112,
         94,
         116,
         -29,
         121,
         31,
         -50,
         66,
         -105,
         -52,
         -65,
         -90,
         76,
         -31,
         -13,
         109,
         93,
         -76,
         20,
         -87,
         69,
         21,
         16,
         -87,
         45,
         53
      };
      _b_6aeffa[26] = new byte[]{22, -25};
      _b_6aeffa[27] = new byte[]{14, -23};
      _b_6aeffa[28] = new byte[]{-82, 4};
      _b_6aeffa[29] = new byte[]{-8, -36, 94, -61, -3, -109, -61, 20, 123, 89, 79, 80};
   }

   private static void _str_chunk_2() {
      _b_6aeffa[30] = new byte[]{63, -3, -66, -74, 127, -126, 9, 99, -114, 127};
      _b_6aeffa[31] = new byte[]{16, 78, -79, 10, 103, 46, 123, -105, -101, -50, -16, -83, 33, 95};
      _b_6aeffa[32] = new byte[]{79, 45, -6, -24, 99, 92, 111, 121, -117, -29, -89, 64, 56, 37, 24, 73, 122, 107, 101, 24, 51, 114, -57, -50};
      _b_6aeffa[33] = new byte[]{-81, 87, 53, 87, -40, 48, -30, -60, 54};
      _b_6aeffa[34] = new byte[]{-48, -28, 92, 33, -85, -100, -98};
      _b_6aeffa[35] = new byte[]{5, 32, -105, -121, 37};
      _b_6aeffa[36] = new byte[]{-48, 116, -39, 16, -28, 0};
   }

   private static YamlMap _native_api_27(String var0) {
      switch ((9769 * 9770 & 1) != 0 ? -859303274 : 1289827070) {
         case -859303274:
            throw null;
         case 1289827070:
            YamlMap var1 = _jvm_bridge_43(var0);
            _jvm_bridge_45(_jvm_bridge_44(var1));
            _jvm_bridge_47(_jvm_bridge_46(var1), "");
            return var1;
         default:
            throw null;
      }
   }

   private static Object _native_api_28(Object var0) {
      switch ((413 * 414 & 1) != 0 ? 1258736996 : 1018075068) {
         case 1018075068:
            switch (var0 instanceof Map ? -1180248055 : -1835011630) {
               case -1835011630:
                  switch (var0 instanceof List ? 1705083999 : 481540521) {
                     case 481540521:
                        switch (var0 instanceof String ? -1807532648 : -1768524774) {
                           case -1807532648:
                              String var3 = (String)var0;
                              String var2 = var3.replace(_str_cb7efe(0, 1750999241), _str_cb7efe(1, -160721931))
                                 .replace(_str_cb7efe(2, 1412699373), _str_cb7efe(3, -1292095259))
                                 .replace(_str_cb7efe(4, 276850744), _str_cb7efe(5, 2135538293))
                                 .replace(_str_cb7efe(6, -586036438), _str_cb7efe(7, 1004189076))
                                 .replace(_str_cb7efe(8, -1712941341), _str_cb7efe(9, -407907126));
                              switch (var2.contains(_str_cb7efe(10, 1182295153)) ? -1900850392 : 787902118) {
                                 case -1900850392:
                                    var2 = _jvm_bridge_50().matcher(var2).replaceAll(_str_cb7efe(11, -1539335316));
                                 case 787902118:
                                    switch (var2.contains(_str_cb7efe(12, 46466561)) ? -2085548099 : 1431127020) {
                                       case -2085548099:
                                          var2 = _jvm_bridge_51().matcher(var2).replaceAll(_str_cb7efe(13, 1619874898));
                                       case 1431127020:
                                          return _jvm_bridge_52(var2);
                                       default:
                                          throw null;
                                    }
                                 default:
                                    throw null;
                              }
                           case -1768524774:
                              return var0;
                           default:
                              throw null;
                        }
                     case 1705083999:
                        ((List)var0).replaceAll(_jvm_bridge_49());
                        return var0;
                     default:
                        throw null;
                  }
               case -1180248055:
                  Map var1 = (Map)var0;
                  var1.entrySet().forEach(_jvm_bridge_48());
                  return var0;
               default:
                  throw null;
            }
         case 1258736996:
            throw null;
         default:
            throw null;
      }
   }

   private static String _native_api_29(String var0) {
      if ((7726 * 7727 & 1) != 0) {
         throw null;
      } else if (var0.startsWith(_str_cb7efe(14, -816473259)) || var0.startsWith(_str_cb7efe(15, 756952608))) {
         String var12 = var0.substring(_str_cb7efe(14, -816473259).length());
         CommandReader var13 = new CommandReader(var12);
         String var3 = _jvm_bridge_53(var13);
         _jvm_bridge_54(var13);
         String var4 = _jvm_bridge_55(var13);
         _jvm_bridge_56(var13);
         String var5 = _jvm_bridge_57(var13);

         try {
            int var6 = Integer.parseInt(var4);
            int var10000 = var6 + (-1991610437 ^ -1991610439);
            String var10001 = _jvm_bridge_58(var5, ((-191033025 + 191033025) != 0));
            String var9 = _jvm_bridge_59(var3, ((1625541649 ^ 1625541649) != 0));
            String var8 = var10001;
            int var14 = var10000;
            return _str_cb7efe(16, -1960107684) + var14 + _str_cb7efe(17, -369913599) + var8 + _str_cb7efe(18, 2008792050) + var9;
         } catch (NumberFormatException var11) {
            return var0;
         }
      } else if (!var0.startsWith(_str_cb7efe(19, -700209398)) && !var0.startsWith(_str_cb7efe(20, 872998963))) {
         return var0;
      } else {
         String var1 = var0.substring(_str_cb7efe(19, -700209398).length());

         try {
            int var2 = Integer.parseInt(var1);
            int var7 = var2 + (28725791 ^ -28725789) + ((28725791 & -28725789) << 1);
            return _str_cb7efe(16, -1960107684) + var7 + _str_cb7efe(21, -1831759421);
         } catch (NumberFormatException var10) {
            return var0;
         }
      }
   }

   private static Object _native_api_30(Object var0, String var1) {
      switch ((1119 * 1120 & 1) != 0 ? 422728789 : 2040421112) {
         case 422728789:
            throw null;
         case 2040421112:
            switch (var0 instanceof Map ? 1654654610 : 1322064538) {
               case 1322064538:
                  switch (var0 instanceof Collection ? 562085263 : -2114893256) {
                     case -2114893256:
                        return var0;
                     case 562085263:
                        Collection var12 = (Collection)var0;
                        ArrayList var13 = new ArrayList();
                        Iterator var14 = var12.iterator();

                        while (true) {
                           switch (var14.hasNext() ? -858190128 : -731853635) {
                              case -858190128:
                                 Object var15 = var14.next();
                                 var13.add(_jvm_bridge_64(var15, var1));
                                 switch (1721676696) {
                                    case 1721676696:
                                       continue;
                                    default:
                                       throw null;
                                 }
                              case -731853635:
                                 return var13;
                              default:
                                 throw null;
                           }
                        }
                     default:
                        throw null;
                  }
               case 1654654610:
                  Map var2 = (Map)var0;
                  Iterator var3 = new ArrayList(var2.keySet()).iterator();

                  label144:
                  while (true) {
                     switch (var3.hasNext() ? -1683444222 : -1730948203) {
                        case -1730948203:
                           switch (829111770) {
                              case 829111770:
                                 return var0;
                              default:
                                 throw null;
                           }
                        case -1683444222:
                           String var4 = (String)var3.next();
                           switch (!var4.equals(_str_cb7efe(22, -258335456)) ? 1525588546 : -1122149005) {
                              case 1525588546:
                                 switch (var4.equals(_str_cb7efe(23, 1587999703)) ? 519114603 : 1338409146) {
                                    case 519114603:
                                       break;
                                    case 1338409146:
                                       var2.put(var4, _jvm_bridge_63(var2.get(var4), var1 + _str_cb7efe(24, -1116802542) + var4));
                                       switch (175054054) {
                                          case 175054054:
                                             continue;
                                          default:
                                             throw null;
                                       }
                                    default:
                                       throw null;
                                 }
                              case -1122149005:
                                 Object var5 = _jvm_bridge_60(var2.get(var4), var1 + _str_cb7efe(24, -1116802542) + var4);
                                 switch (var5 instanceof Map ? 354815728 : 1284036684) {
                                    case 354815728:
                                       Map var16 = (Map)var5;
                                       var2.remove(var4);
                                       _jvm_bridge_61(var16, var2, var4.equals(_str_cb7efe(23, 1587999703)));
                                       switch (589247948) {
                                          case 589247948:
                                             continue;
                                          default:
                                             throw null;
                                       }
                                    case 1284036684:
                                       Iterator var7 = switch (var5 instanceof Collection ? 361223582 : -460491712) {
                                          case -460491712 -> {
                                             String var17 = _str_cb7efe(25, 456665039);
                                             Object[] var18 = new Object[(160291894 ^ -160291891) + ((160291894 & -160291891) << 1)];
                                             var18[-679472112 ^ -679472112] = var1;
                                             var18[-1569214958 ^ -1569214957] = var4;
                                             var18[(51879436 ^ -51879434) + ((51879436 & -51879434) << 1)] = var0;
                                             throw new InvalidMenuConfigException(var17, var18);
                                          }
                                          case 361223582 -> {
                                             Collection var6 = (Collection)var5;
                                             var2.remove(var4);
                                             yield var6.iterator();
                                          }
                                          default -> throw null;
                                       };

                                       while (true) {
                                          switch (var7.hasNext() ? 1596231357 : -272902158) {
                                             case -272902158:
                                                switch (-189934328) {
                                                   case -189934328:
                                                      continue label144;
                                                   default:
                                                      throw null;
                                                }
                                             case 1596231357:
                                                Object var8 = var7.next();
                                                switch (var8 instanceof Map ? -1951921364 : -711153473) {
                                                   case -1951921364:
                                                      Map var9 = (Map)var8;
                                                      _jvm_bridge_62(var9, var2, var4.equals(_str_cb7efe(23, 1587999703)));
                                                      switch (1065972343) {
                                                         case 1065972343:
                                                            continue;
                                                         default:
                                                            throw null;
                                                      }
                                                   case -711153473:
                                                      String var10002 = _str_cb7efe(25, 456665039);
                                                      Object[] var10003 = new Object[-1055222712 ^ -1055222709];
                                                      var10003[(229801007 ^ -229801007) + ((229801007 & -229801007) << 1)] = var1;
                                                      var10003[-1262982508 ^ -1262982507] = var4;
                                                      var10003[-36968201 + 36968203] = var0;
                                                      throw new InvalidMenuConfigException(var10002, var10003);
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

   private static void _native_api_31(Map<String, Object> var0, Map<String, Object> var1, boolean var2) {
      Iterator var3 = switch ((1346 * 1347 & 1) != 0 ? -1481297052 : 1320546827) {
         case -1481297052 -> throw null;
         case 1320546827 -> var0.keySet().iterator();
         default -> throw null;
      };

      while (true) {
         switch (var3.hasNext() ? -1184149592 : -1271719303) {
            case -1271719303:
               return;
            case -1184149592:
               String var4 = (String)var3.next();
               switch (var1.containsKey(var4) ? -1694523896 : -507330223) {
                  case -1694523896:
                     switch (var2 ? 1632891922 : -1813993100) {
                        case -1813993100:
                           Object var9 = var0.get(var4);
                           switch (var9 instanceof Map ? -489255885 : -1681192119) {
                              case -1681192119:
                                 switch (!(var9 instanceof Collection) ? -215618133 : -376905286) {
                                    case -376905286:
                                       Collection var11 = (Collection)var9;
                                       ((List)var1.computeIfAbsent(var4, _jvm_bridge_70())).addAll((Collection)_jvm_bridge_71(var11));
                                       switch (-1677943023) {
                                          case -1677943023:
                                             continue;
                                          default:
                                             throw null;
                                       }
                                    case -215618133:
                                       switch (-1816659140) {
                                          case -1816659140:
                                             continue;
                                          default:
                                             throw null;
                                       }
                                    default:
                                       throw null;
                                 }
                              case -489255885:
                                 Map var8 = (Map)var9;
                                 Map var10 = (Map)var1.computeIfAbsent(var4, _jvm_bridge_68());
                                 _jvm_bridge_69(var8, var10, (((71596749 ^ -71596749) + ((71596749 & -71596749) << 1)) != 0));
                                 switch (-110266931) {
                                    case -110266931:
                                       continue;
                                    default:
                                       throw null;
                                 }
                              default:
                                 throw null;
                           }
                        case 1632891922:
                           break;
                        default:
                           throw null;
                     }
                  case -507330223:
                     Object var6 = var0.get(var4);
                     switch (var6 instanceof Map ? 1692808964 : -1058160011) {
                        case -1058160011:
                           var1.put(var4, _jvm_bridge_67(var6));
                           switch (-797040582) {
                              case -797040582:
                                 continue;
                              default:
                                 throw null;
                           }
                        case 1692808964:
                           Map var5 = (Map)var6;
                           Map var7 = (Map)var1.computeIfAbsent(var4, _jvm_bridge_65());
                           _jvm_bridge_66(var5, var7, ((-230370344 + 230370344) != 0));
                           switch (-2097862148) {
                              case -2097862148:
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
            default:
               throw null;
         }
      }
   }

   private static Object _native_api_32(Object var0) {
      switch ((7747 * 7748 & 1) != 0 ? -25071879 : -1997741605) {
         case -1997741605:
            switch (var0 instanceof Map ? -735817890 : 684953214) {
               case -735817890:
                  Map var5 = (Map)var0;
                  LinkedHashMap var6 = new LinkedHashMap();
                  Iterator var7 = var5.entrySet().iterator();

                  while (true) {
                     switch (var7.hasNext() ? 425835097 : -1279061543) {
                        case -1279061543:
                           return var6;
                        case 425835097:
                           Entry var8 = (Entry)var7.next();
                           var6.put((String)var8.getKey(), _jvm_bridge_72(var8.getValue()));
                           switch (1732799265) {
                              case 1732799265:
                                 continue;
                              default:
                                 throw null;
                           }
                        default:
                           throw null;
                     }
                  }
               case 684953214:
                  switch (var0 instanceof Collection ? -267482404 : -1739032441) {
                     case -1739032441:
                        return var0;
                     case -267482404:
                        Collection var1 = (Collection)var0;
                        ArrayList var2 = new ArrayList();
                        Iterator var3 = var1.iterator();

                        while (true) {
                           switch (var3.hasNext() ? 1773169780 : 1691292508) {
                              case 1691292508:
                                 return var2;
                              case 1773169780:
                                 Object var4 = var3.next();
                                 var2.add(_jvm_bridge_73(var4));
                                 switch (1369775647) {
                                    case 1369775647:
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
               default:
                  throw null;
            }
         case -25071879:
            throw null;
         default:
            throw null;
      }
   }

   private static String _native_api_33(String var0, boolean var1) {
      switch ((2176 * 2177 & 1) != 0 ? -2076089316 : -298856433) {
         case -2076089316:
            throw null;
         case -298856433:
            StringBuilder var2 = new StringBuilder(new String(new char[]{(char)(17955 ^ 17923)}));
            int var3 = 1872913239 ^ 1872913239;
            int var4 = -183899717 + 183899717;

            while (true) {
               switch (var4 < var0.length() ? 24052534 : 190585757) {
                  case 24052534:
                     char var5 = var0.charAt(var4);
                     label105:
                     switch (var5) {
                        case '\b':
                           var2.append(_str_cb7efe(26, 2046832584));
                           switch (-2040500670) {
                              case -2040500670:
                                 break label105;
                              default:
                                 throw null;
                           }
                        case '\t':
                           var2.append(
                              new String(
                                 new char[]{
                                    (char)(23511 ^ 23435), (char)(11534 ^ 11642), (char)('\ue8d5' ^ '\ue8ac'), (char)(20145 ^ 20161), (char)('ꙙ' ^ '\ua63c')
                                 }
                              )
                           );
                           switch (541782763) {
                              case 541782763:
                                 break label105;
                              default:
                                 throw null;
                           }
                        case '\n':
                           var2.append(new String(new char[]{(char)(11412 ^ 11464), (char)('낳' ^ '냝')}));
                           switch (-2083234035) {
                              case -2083234035:
                                 break label105;
                              default:
                                 throw null;
                           }
                        case '\f':
                           var2.append(_str_cb7efe(28, 642631792));
                           switch (603551171) {
                              case 603551171:
                                 break label105;
                              default:
                                 throw null;
                           }
                        case '\r':
                           var2.append(_str_cb7efe(27, -947572272));
                           switch (349147986) {
                              case 349147986:
                                 break label105;
                              default:
                                 throw null;
                           }
                        case '"':
                        case '\'':
                           switch (var3 == 0 ? -358911276 : 1438549898) {
                              case -358911276:
                                 var3 = switch (var5 == (193307806 ^ -193307772) + ((193307806 & -193307772) << 1) ? -1897770924 : 1563533788) {
                                    case -1897770924 -> {
                                       yield -1986182969 ^ -1986182944;
                                       switch (1558655611) {
                                          case 1558655611:
                                          default:
                                             throw null;
                                       }
                                    }
                                    case 1563533788 -> 199834963 ^ 199834993;
                                    default -> throw null;
                                 };
                              case 1438549898:
                                 switch (var1 ? -996583041 : -1914208459) {
                                    case -996583041:
                                       var3 = -1322282312 ^ -1322282342;
                                    case -1914208459:
                                       switch (var3 == var5 ? 634894526 : -1257648626) {
                                          case 634894526:
                                             var2.append((char)(-149493510 + 149493602));
                                          case -1257648626:
                                             var2.append(var5);
                                             switch (787340885) {
                                                case 787340885:
                                                   break label105;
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
                        case '\\':
                           var2.append(new String(new char[]{(char)(22479 ^ 22419), (char)(7664 ^ 7596)}));
                           switch (982397421) {
                              case 982397421:
                                 break label105;
                              default:
                                 throw null;
                           }
                        default:
                           var2.append(var5);
                     }

                     var4++;
                     switch (935059954) {
                        case 935059954:
                           continue;
                        default:
                           throw null;
                     }
                  case 190585757:
                     switch (var3 == 0 ? 688489394 : -942883) {
                        case 688489394:
                           var3 = -145785623 + 145785657;
                        case -942883:
                           var2.setCharAt((81703211 ^ -81703211) + ((81703211 & -81703211) << 1), (char)var3);
                           var2.append((char)var3);
                           return var2.toString();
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

   private static Object _native_api_34(String var0) {
      switch ((5938 * 5939 & 1) != 0 ? 1617697584 : 1908815330) {
         case 1617697584:
            throw null;
         case 1908815330:
            return new ArrayList();
         default:
            throw null;
      }
   }

   private static Object _native_api_35(String var0) {
      switch ((2125 * 2126 & 1) != 0 ? -1152327184 : 1230249240) {
         case -1152327184:
            throw null;
         case 1230249240:
            return new LinkedHashMap();
         default:
            throw null;
      }
   }

   private static Object _native_api_36(String var0) {
      switch ((5565 * 5566 & 1) != 0 ? -489735396 : -1971976211) {
         case -1971976211:
            return new LinkedHashMap();
         case -489735396:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_37(Entry var0) {
      switch ((923 * 924 & 1) != 0 ? -993345241 : -893948183) {
         case -993345241:
            throw null;
         case -893948183:
            Object var1 = var0.getValue();
            var0.setValue(_jvm_bridge_74(var1));
            return;
         default:
            throw null;
      }
   }

   private static Consumer _jvm_bridge_38() {
      return var0 -> _native_api_37(var0);
   }

   private static UnaryOperator _jvm_bridge_39() {
      return MenuFilePostprocessor::fixPlaceholders;
   }

   private static Function _jvm_bridge_40() {
      return var0 -> _native_api_36(var0);
   }

   private static Function _jvm_bridge_41() {
      return var0 -> _native_api_35(var0);
   }

   private static Function _jvm_bridge_42() {
      return var0 -> _native_api_34(var0);
   }

   private static YamlMap _jvm_bridge_43(String var0) {
      return BoostedYamlMaps.parse(var0);
   }

   private static LinkedHashMap _jvm_bridge_44(YamlMap var0) {
      return var0.getRaw();
   }

   private static Object _jvm_bridge_45(Object var0) {
      return fixPlaceholders(var0);
   }

   private static LinkedHashMap _jvm_bridge_46(YamlMap var0) {
      return var0.getRaw();
   }

   private static Object _jvm_bridge_47(Object var0, String var1) {
      return process(var0, var1);
   }

   private static Consumer _jvm_bridge_48() {
      return _lambda_bridge_13();
   }

   private static UnaryOperator _jvm_bridge_49() {
      return _lambda_bridge_14();
   }

   private static Pattern _jvm_bridge_50() {
      return _f_7daaea();
   }

   private static Pattern _jvm_bridge_51() {
      return _f_e1c8f4();
   }

   private static String _jvm_bridge_52(String var0) {
      return fixCommands(var0);
   }

   private static String _jvm_bridge_53(CommandReader var0) {
      return var0.readString();
   }

   private static char _jvm_bridge_54(CommandReader var0) {
      return var0.next();
   }

   private static String _jvm_bridge_55(CommandReader var0) {
      return var0.readString();
   }

   private static char _jvm_bridge_56(CommandReader var0) {
      return var0.next();
   }

   private static String _jvm_bridge_57(CommandReader var0) {
      return var0.readString();
   }

   private static String _jvm_bridge_58(String var0, boolean var1) {
      return quoteAndEscape(var0, var1);
   }

   private static String _jvm_bridge_59(String var0, boolean var1) {
      return quoteAndEscape(var0, var1);
   }

   private static Object _jvm_bridge_60(Object var0, String var1) {
      return process(var0, var1);
   }

   private static void _jvm_bridge_61(Map var0, Map var1, boolean var2) {
      merge(var0, var1, var2);
   }

   private static void _jvm_bridge_62(Map var0, Map var1, boolean var2) {
      merge(var0, var1, var2);
   }

   private static Object _jvm_bridge_63(Object var0, String var1) {
      return process(var0, var1);
   }

   private static Object _jvm_bridge_64(Object var0, String var1) {
      return process(var0, var1);
   }

   private static Function _jvm_bridge_65() {
      return _lambda_bridge_15();
   }

   private static void _jvm_bridge_66(Map var0, Map var1, boolean var2) {
      merge(var0, var1, var2);
   }

   private static Object _jvm_bridge_67(Object var0) {
      return deepCopy(var0);
   }

   private static Function _jvm_bridge_68() {
      return _lambda_bridge_16();
   }

   private static void _jvm_bridge_69(Map var0, Map var1, boolean var2) {
      merge(var0, var1, var2);
   }

   private static Function _jvm_bridge_70() {
      return _lambda_bridge_17();
   }

   private static Object _jvm_bridge_71(Object var0) {
      return deepCopy(var0);
   }

   private static Object _jvm_bridge_72(Object var0) {
      return deepCopy(var0);
   }

   private static Object _jvm_bridge_73(Object var0) {
      return deepCopy(var0);
   }

   private static Object _jvm_bridge_74(Object var0) {
      return fixPlaceholders(var0);
   }
}
