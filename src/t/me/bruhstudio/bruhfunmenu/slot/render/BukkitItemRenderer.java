package t.me.bruhstudio.bruhfunmenu.slot.render;

import dev.by1337.core.BCore;
import dev.by1337.core.bridge.inventory.InventoryUtil;
import dev.by1337.core.util.text.component.SourcedComponentFactory;
import dev.by1337.core.util.text.component.SourcedComponentLike;
import dev.by1337.item.ItemComponents;
import dev.by1337.item.ItemModel;
import dev.by1337.item.component.BaseComponent;
import dev.by1337.item.component.ComponentsHolder;
import dev.by1337.item.component.impl.ItemLoreComponent;
import dev.by1337.plc.PlaceholderApplier;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import net.kyori.adventure.text.ComponentLike;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import t.me.bruhstudio.bruhfunmenu.menu.Menu;

public class BukkitItemRenderer implements ItemRenderer<Inventory> {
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
   private static final InventoryUtil INV_UTIL = BCore.getInventoryUtil();
   private static String[] _c_209ff3 = new String[15];
   private static byte[][] _b_71a4c6 = new byte[15][];

   public ItemStack kolbasa0294176835(Inventory var1, int var2, ItemModel var3, Menu var4, PlaceholderApplier var5) {
      switch ((353 * 354 & 1) != 0 ? -731411697 : -49245801) {
         case -731411697:
            throw null;
         case -49245801:
            ItemStack var6 = _jvm_bridge_19(_jvm_bridge_18(var3, var5), var5);
            var1.setItem(var2, var6);
            return var6;
         default:
            throw null;
      }
   }

   public void flush(Inventory var1, Menu var2) {
      this._native_api_15(var1, var2);
   }

   private static ItemModel kolbasa0236498175(ItemModel var0, PlaceholderApplier var1) {
      switch ((6761 * 6762 & 1) != 0 ? -1308734918 : -743936585) {
         case -1308734918:
            throw null;
         case -743936585:
            ItemLoreComponent var2 = (ItemLoreComponent)_jvm_bridge_20(var0, ItemComponents.LORE);
            switch (var2 != null ? 1794041865 : 2104487939) {
               case 1794041865:
                  switch (_jvm_bridge_21(var2) ? -323057912 : 1744442602) {
                     case -323057912:
                        List var3 = _jvm_bridge_22(var2);
                        ArrayList var4 = null;
                        int var5 = -200395007 + 200395007;
                        int var6 = 897830838 ^ 897830838;

                        while (true) {
                           switch (var6 < var3.size() ? -1229413780 : -37344841) {
                              case -1229413780:
                                 ComponentLike var7;
                                 Object var8;
                                 var7 = (ComponentLike)var3.get(var6);
                                 var8 = var7;
                                 label175:
                                 switch (var7 instanceof SourcedComponentLike ? 1688231441 : -1668560858) {
                                    case -1668560858:
                                       break;
                                    case 1688231441:
                                       SourcedComponentLike var9 = (SourcedComponentLike)var7;
                                       String var10 = var9.source();
                                       String var11 = var10;

                                       var5_1 = switch (!var10.contains(_str_b1b4fa(0, 1478776422)) ? -1131165558 : -1702817271) {
                                          case -1131165558 -> {
                                             switch (var10.contains(_str_b1b4fa(1, -971774517)) ? -151215815 : 1893676125) {
                                                case -151215815:
                                                   break;
                                                case 1893676125:
                                                   switch (var5 != 0 ? -1327371529 : 1767883619) {
                                                      case -1327371529:
                                                         String var12 = _jvm_bridge_24(var10).stripLeading();
                                                         switch (var12.startsWith(_str_b1b4fa(5, 1328646987)) ? 949019011 : 2142135121) {
                                                            case 949019011:
                                                               var11 = _jvm_bridge_25(var10, _str_b1b4fa(6, -311892720));
                                                               switch (1430657641) {
                                                                  case 1430657641:
                                                                  default:
                                                                     throw null;
                                                               }
                                                            case 2142135121:
                                                               switch (var12.startsWith(_str_b1b4fa(7, 195051929)) ? -965487220 : 827293146) {
                                                                  case -965487220:
                                                                     var11 = _jvm_bridge_26(var10, _str_b1b4fa(8, -1449116137));
                                                                     switch (-791972362) {
                                                                        case -791972362:
                                                                        default:
                                                                           throw null;
                                                                     }
                                                                  case 827293146:
                                                                     yield (60611248 ^ -60611248) + ((60611248 & -60611248) << 1);
                                                                  default:
                                                                     throw null;
                                                               }
                                                            default:
                                                               throw null;
                                                         }
                                                      case 1767883619:
                                                      default:
                                                         throw null;
                                                   }
                                                default:
                                                   throw null;
                                             }
                                          }
                                          case -1702817271 -> {
                                             var11 = _jvm_bridge_23(
                                                var10.replace(_str_b1b4fa(2, 1682643760), _str_b1b4fa(3, -2105398421)), _str_b1b4fa(4, 553295540)
                                             );
                                             yield (230440155 ^ -230440154) + ((230440155 & -230440154) << 1);
                                             switch (-1000952055) {
                                                case -1000952055:
                                                default:
                                                   throw null;
                                             }
                                          }
                                          default -> throw null;
                                       };

                                       switch (!var11.equals(var10) ? -1856049823 : -960836951) {
                                          case -1856049823:
                                             var8 = _jvm_bridge_27(var11);
                                          case -960836951:
                                             break label175;
                                          default:
                                             throw null;
                                       }
                                    default:
                                       throw null;
                                 }

                                 label130:
                                 switch (_jvm_bridge_28((ComponentLike)var8, var1) ? -1858866333 : 1983978217) {
                                    case -1858866333:
                                       switch (var4 == null ? -1880247593 : -178697643) {
                                          case -1880247593:
                                             var4 = new ArrayList(var3.size() - (-55605177 + 55605178));
                                             var4.addAll(var3.subList(-42427230 + 42427230, var6));
                                             switch (-803442259) {
                                                case -803442259:
                                                   break label130;
                                                default:
                                                   throw null;
                                             }
                                          case -178697643:
                                             break label130;
                                          default:
                                             throw null;
                                       }
                                    case 1983978217:
                                       switch (var4 != null ? -253069642 : -48956659) {
                                          case -253069642:
                                             var4.add(var8);
                                             switch (2004177513) {
                                                case 2004177513:
                                                   break label130;
                                                default:
                                                   throw null;
                                             }
                                          case -48956659:
                                             switch (var8 != var7 ? -178353753 : 1924284919) {
                                                case -178353753:
                                                   var4 = new ArrayList(var3.size());
                                                   var4.addAll(var3.subList((148388348 ^ -148388348) + ((148388348 & -148388348) << 1), var6));
                                                   var4.add(var8);
                                                case 1924284919:
                                                   break label130;
                                                default:
                                                   throw null;
                                             }
                                          default:
                                             throw null;
                                       }
                                    default:
                                       throw null;
                                 }

                                 var6++;
                                 switch (1711376075) {
                                    case 1711376075:
                                       continue;
                                    default:
                                       throw null;
                                 }
                              case -37344841:
                                 switch (var4 == null ? -1807788129 : -2063348548) {
                                    case -2063348548:
                                       ItemModel var13 = _jvm_bridge_29(var0);
                                       _jvm_bridge_31(_jvm_bridge_30(var13), ItemComponents.LORE, new ItemLoreComponent(var4));
                                       return var13;
                                    case -1807788129:
                                       return var0;
                                    default:
                                       throw null;
                                 }
                              default:
                                 throw null;
                           }
                        }
                     case 1744442602:
                        break;
                     default:
                        throw null;
                  }
               case 2104487939:
                  return var0;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static String kolbasa8651230974(String var0, String var1) {
      int var2 = switch ((6297 * 6298 & 1) != 0 ? -1952251724 : -811003081) {
         case -1952251724 -> throw null;
         case -811003081 -> (247498102 ^ -247498102) + ((247498102 & -247498102) << 1);
         default -> throw null;
      };

      while (true) {
         switch (var2 < var0.length() ? -1464380240 : 325179568) {
            case -1464380240:
               switch (Character.isWhitespace(var0.charAt(var2)) ? -446255443 : 359262635) {
                  case -446255443:
                     var2++;
                     switch (1496980443) {
                        case 1496980443:
                           continue;
                        default:
                           throw null;
                     }
                  case 359262635:
                     break;
                  default:
                     throw null;
               }
            case 325179568:
               switch (!var0.startsWith(
                     new String(
                        new char[]{
                           (char)(4605 ^ 4568),
                           (char)('즒' ^ '짰'),
                           (char)('\udf19' ^ '\udf6b'),
                           (char)('銽' ^ '鋈'),
                           (char)('냻' ^ '낓'),
                           (char)(9466 ^ 9372),
                           (char)(14416 ^ 14373),
                           (char)(8521 ^ 8487),
                           (char)('ힰ' ^ 'ퟃ'),
                           (char)(7258 ^ 7231),
                           (char)('됃' ^ '둷'),
                           (char)(12767 ^ 12715),
                           (char)(13390 ^ 13351),
                           (char)('꽹' ^ '꼗'),
                           (char)(14775 ^ 14800),
                           (char)('꼗' ^ '꽤'),
                           (char)(19490 ^ 19581),
                           (char)('\udb0c' ^ '\udb78'),
                           (char)('鼇' ^ '齯'),
                           (char)('\uecb7' ^ '\uecd2'),
                           (char)(32165 ^ 32200),
                           (char)('蒰' ^ '蓕'),
                           (char)(24789 ^ 24714)
                        }
                     ),
                     var2
                  )
                  ? 936944779
                  : -1537594850) {
                  case -1537594850:
                     int var3 = var0.indexOf(-60603269 + 60603306, var2 + (9924483 ^ -9924482) + ((9924483 & -9924482) << 1));
                     switch (var3 < 0 ? 886742353 : 1637624145) {
                        case 886742353:
                           switch (2092807762) {
                              case 2092807762:
                                 return var0;
                              default:
                                 throw null;
                           }
                        case 1637624145:
                           String var9 = var0.substring(-1244281548 ^ -1244281548, var2);
                           String var8 = var0.substring(var3 + (491350332 ^ 491350333));
                           String var7 = var9;
                           return var7 + var1 + var8;
                        default:
                           throw null;
                     }
                  case 936944779:
                     String var10000 = var0.substring(-181956107 + 181956107, var2);
                     String var6 = var0.substring(var2);
                     String var4 = var10000;
                     return var4 + var1 + var6;
                  default:
                     throw null;
               }
            default:
               throw null;
         }
      }
   }

   private static String kolbasa7659401238(String var0) {
      int var1 = switch ((5335 * 5336 & 1) != 0 ? 1360840202 : -1600842336) {
         case -1600842336 -> 1765886315 ^ 1765886315;
         case 1360840202 -> throw null;
         default -> throw null;
      };

      while (true) {
         switch (var1 < var0.length() ? -755874793 : -828853910) {
            case -755874793:
               switch (Character.isWhitespace(var0.charAt(var1)) ? -2132085968 : -985003929) {
                  case -2132085968:
                     var1++;
                     switch (1931177441) {
                        case 1931177441:
                           continue;
                        default:
                           throw null;
                     }
                  case -985003929:
                     break;
                  default:
                     throw null;
               }
            case -828853910:
               switch (!var0.startsWith(
                     new String(
                        new char[]{
                           (char)('쁸' ^ '쁝'),
                           (char)(14143 ^ 14173),
                           (char)(19196 ^ 19086),
                           (char)(28596 ^ 28609),
                           (char)('쯫' ^ '쮃'),
                           (char)(8842 ^ 8940),
                           (char)(10107 ^ 9998),
                           (char)('驴' ^ '騚'),
                           (char)(29504 ^ 29491),
                           (char)(14900 ^ 14929),
                           (char)('\uedf8' ^ '\ued8c'),
                           (char)('쇗' ^ '솣'),
                           (char)(7789 ^ 7684),
                           (char)(4180 ^ 4154),
                           (char)(16440 ^ 16479),
                           (char)('鰏' ^ '鱼'),
                           (char)('鳷' ^ '鲨'),
                           (char)(6220 ^ 6200),
                           (char)(28984 ^ 29008),
                           (char)('챒' ^ '찷'),
                           (char)('膙' ^ '致'),
                           (char)(10502 ^ 10595),
                           (char)(6719 ^ 6752)
                        }
                     ),
                     var1
                  )
                  ? 1383988801
                  : -203092515) {
                  case -203092515:
                     int var2 = var0.indexOf(-55010446 + 55010483, var1 + (239612263 ^ 239612262));

                     return switch (var2 < 0 ? 2040602346 : 1274896677) {
                        case 1274896677 -> var0.substring(var2 + (-1296537284 ^ -1296537283));
                        case 2040602346 -> {
                           yield var0.substring(var1);
                           switch (-721744716) {
                              case -721744716:
                              default:
                                 throw null;
                           }
                        }
                        default -> throw null;
                     };
                  case 1383988801:
                     return var0.substring(var1);
                  default:
                     throw null;
               }
            default:
               throw null;
         }
      }
   }

   private static boolean kolbasa6049182357(ComponentLike var0, PlaceholderApplier var1) {
      switch ((6828 * 6829 & 1) != 0 ? -479989631 : -756462686) {
         case -756462686:
            switch (var0 instanceof SourcedComponentLike ? -347460002 : -269583083) {
               case -347460002:
                  SourcedComponentLike var2 = (SourcedComponentLike)var0;
                  String var3 = var2.source();
                  switch (!var3.contains(new String(new char[]{(char)(10348 ^ 10263)})) ? -444965152 : -1020316991) {
                     case -444965152:
                        switch (!var3.contains(new String(new char[]{(char)('ꋕ' ^ 'ꋰ')})) ? -1725772607 : 677643507) {
                           case -1725772607:
                              return ((-4285663 + 4285663) != 0);
                           case 677643507:
                              break;
                           default:
                              throw null;
                        }
                     case -1020316991:
                        String var4 = var1.setPlaceholders(var3);
                        return _jvm_bridge_32(var4);
                     default:
                        throw null;
                  }
               case -269583083:
                  return (((103359416 ^ -103359416) + ((103359416 & -103359416) << 1)) != 0);
               default:
                  throw null;
            }
         case -479989631:
            throw null;
         default:
            throw null;
      }
   }

   static {
      _str_chunk_0();
      _sec_509705();
   }

   private static void _sec_509705() {
   }

   private static InventoryUtil _f_86565() {
      return INV_UTIL;
   }

   private static String _str_b1b4fa(int var0, int var1) {
      String var2 = _c_209ff3[var0];
      switch (var2 != null ? -658576465 : 451196826) {
         case -658576465:
            return var2;
         case 451196826:
            byte[] var3 = _b_71a4c6[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -88, 7, -39, -88, 35, 15, -66, 10, -99, 9, -66, 100, -101, 58, 88, -56, 35, -89, -12, -9, -104, -92, 47, 82, 57, -38, 124, 14, -65, -115, 27, -5
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 1930837963 : 1994176726) {
                  case 1930837963:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (22706966) {
                        case 22706966:
                           continue;
                        default:
                           throw null;
                     }
                  case 1994176726:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_209ff3[var0] = var7;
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
      _b_71a4c6[0] = new byte[]{
         30,
         -53,
         45,
         78,
         -107,
         -22,
         74,
         -26,
         43,
         -17,
         -70,
         -20,
         79,
         -68,
         -62,
         -80,
         -107,
         67,
         1,
         45,
         46,
         76,
         -38,
         -118,
         -113,
         50,
         -119,
         -41,
         8,
         89,
         -17,
         22,
         30,
         -18,
         45,
         69,
         -107,
         -28,
         74,
         -17,
         43,
         -31,
         74,
         -123,
         -35,
         -67,
         -4,
         65,
         -58,
         33,
         106,
         127,
         75,
         -56
      };
      _b_71a4c6[1] = new byte[]{
         -77,
         120,
         26,
         -48,
         56,
         89,
         125,
         120,
         -122,
         92,
         -115,
         114,
         -30,
         15,
         -11,
         46,
         56,
         -16,
         54,
         -77,
         -125,
         -1,
         -19,
         20,
         34,
         -127,
         -66,
         73,
         -91,
         -22,
         -40,
         -126,
         -77,
         87,
         26,
         -45,
         56,
         84,
         125,
         117,
         118,
         61,
         45,
         115,
         -45,
         15,
         -15,
         -34,
         93,
         120
      };
      _b_71a4c6[2] = new byte[]{72, -82, 67, 78, -61, -86, 36, -18, 125, -84, 36, -127, 122, -93, -61, 19, -61, 9, 111, 46, 120, 1, -76, -113};
      _b_71a4c6[3] = new byte[]{
         19, -98, -118, -88, -104, -102, -19, 8, 38, -100, -19, 103, 33, -109, 10, -1, -104, 51, -90, -64, 35, 50, 125, 109, -126, 79, 46, 53
      };
      _b_71a4c6[4] = new byte[]{58, -82};
      _b_71a4c6[5] = new byte[]{-56};
      _b_71a4c6[6] = new byte[]{-98, -37};
      _b_71a4c6[7] = new byte[]{28};
      _b_71a4c6[8] = new byte[]{-103, 90};
      _b_71a4c6[9] = new byte[]{124, -103, 105, 26, -76, -124, 5, -76, 6, -52, 3, -41, 21, -75};
      _b_71a4c6[10] = new byte[]{79, 116, -94, -73, -36, 120, -111, 21, 122, 111, -44, 117, 96, 65, 35, -57, -118, -45, -102, -24, 125, -61, 82, 65};
      _b_71a4c6[11] = new byte[]{83, -78, -19, 73, -101, -88, -100, -23, 59};
      _b_71a4c6[12] = new byte[]{-96, -47, 3, -1, 100, -44, 103};
      _b_71a4c6[13] = new byte[]{-58, -20, 79, -103, 89};
      _b_71a4c6[14] = new byte[]{-48, 93, -128, 63, 91, 84};
   }

   private void _native_api_15(Inventory var1, Menu var2) {
      switch ((3681 * 3682 & 1) != 0 ? -127421303 : -750107563) {
         case -750107563:
            _jvm_bridge_33().flushInv(var2.viewer());
            return;
         case -127421303:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_16(Object var1, Menu var2) {
      switch ((9012 * 9013 & 1) != 0 ? -564320092 : -868819249) {
         case -868819249:
            _jvm_bridge_34(this, (Inventory)var1, var2);
            return;
         case -564320092:
            throw null;
         default:
            throw null;
      }
   }

   private ItemStack _native_api_17(Object var1, int var2, ItemModel var3, Menu var4, PlaceholderApplier var5) {
      switch ((8363 * 8364 & 1) != 0 ? 1886538580 : 802890779) {
         case 802890779:
            return _jvm_bridge_35(this, (Inventory)var1, var2, var3, var4, var5);
         case 1886538580:
            throw null;
         default:
            throw null;
      }
   }

   private static ItemModel _jvm_bridge_18(ItemModel var0, PlaceholderApplier var1) {
      return kolbasa0236498175(var0, var1);
   }

   private static ItemStack _jvm_bridge_19(ItemModel var0, PlaceholderApplier var1) {
      return var0.build(var1);
   }

   private static Object _jvm_bridge_20(ItemModel var0, BaseComponent var1) {
      return var0.get(var1);
   }

   private static boolean _jvm_bridge_21(ItemLoreComponent var0) {
      return var0.hasPlaceholders();
   }

   private static List _jvm_bridge_22(ItemLoreComponent var0) {
      return var0.lore();
   }

   private static String _jvm_bridge_23(String var0, String var1) {
      return kolbasa8651230974(var0, var1);
   }

   private static String _jvm_bridge_24(String var0) {
      return kolbasa7659401238(var0);
   }

   private static String _jvm_bridge_25(String var0, String var1) {
      return kolbasa8651230974(var0, var1);
   }

   private static String _jvm_bridge_26(String var0, String var1) {
      return kolbasa8651230974(var0, var1);
   }

   private static SourcedComponentLike _jvm_bridge_27(String var0) {
      return SourcedComponentFactory.create(var0);
   }

   private static boolean _jvm_bridge_28(ComponentLike var0, PlaceholderApplier var1) {
      return kolbasa6049182357(var0, var1);
   }

   private static ItemModel _jvm_bridge_29(ItemModel var0) {
      return var0.copy();
   }

   private static ComponentsHolder _jvm_bridge_30(ItemModel var0) {
      return var0.components();
   }

   private static void _jvm_bridge_31(ComponentsHolder var0, BaseComponent var1, Object var2) {
      var0.set(var1, var2);
   }

   private static boolean _jvm_bridge_32(String var0) {
      return LoreVisibilityCache.isEmpty(var0);
   }

   private static InventoryUtil _jvm_bridge_33() {
      return _f_86565();
   }

   private static void _jvm_bridge_34(BukkitItemRenderer var0, Inventory var1, Menu var2) {
      var0.flush(var1, var2);
   }

   private static ItemStack _jvm_bridge_35(BukkitItemRenderer var0, Inventory var1, int var2, ItemModel var3, Menu var4, PlaceholderApplier var5) {
      return var0.kolbasa0294176835(var1, var2, var3, var4, var5);
   }
}
