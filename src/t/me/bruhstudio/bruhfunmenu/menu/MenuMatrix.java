package t.me.bruhstudio.bruhfunmenu.menu;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;
import t.me.bruhstudio.bruhfunmenu.slot.SlotContent;

public final class MenuMatrix {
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
   private SlotContent[][] matrices;
   private final int size;
   private SlotContent[] baseLayer;
   private SlotContent[] animationLayer;
   private final Set<SlotContent> uniqueItems = Collections.newSetFromMap(new IdentityHashMap<>());
   private final List<SlotContent> activeItems = new ArrayList<>();
   private boolean tickingItems;
   private final Menu menu;
   private static String[] _c_802e5f;
   private static byte[][] _b_33e3fe;

   public MenuMatrix(int var1, Menu var2) {
      this.size = var1;
      this.menu = var2;
      this.matrices = new SlotContent[3][];
      this.baseLayer = this.getMatrix(0);
      this.animationLayer = this.getMatrix(1);
   }

   public SlotContent getItemInSlot(int var1) {
      return this._native_api_17(var1);
   }

   public void clear() {
      this._native_api_18();
   }

   public void flushTo(SlotContent[] var1) {
      this._native_api_19(var1);
   }

   public boolean doTick() {
      return this._native_api_20();
   }

   public boolean hasTickingItems() {
      return this._native_api_21();
   }

   private void remove(SlotContent var1) {
      this._native_api_22(var1);
   }

   public SlotContent[] getBaseLayer() {
      return this._native_api_23();
   }

   public SlotContent[] getAnimationLayer() {
      return this._native_api_24();
   }

   public SlotContent[] getMatrix(int var1) {
      return this._native_api_25(var1);
   }

   private void ensureCapacity(int var1) {
      this._native_api_26(var1);
   }

   private static void _sec_5ea2f8() {
   }

   static {
      _native_clinit_27();
   }

   private static String _str_a9173d(int var0, int var1) {
      String var2 = _c_802e5f[var0];
      switch (var2 != null ? -414487966 : 1531707690) {
         case -414487966:
            return var2;
         case 1531707690:
            byte[] var3 = _b_33e3fe[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               127,
               -85,
               -84,
               65,
               63,
               -128,
               -49,
               109,
               30,
               92,
               82,
               59,
               -109,
               99,
               -26,
               -72,
               104,
               30,
               36,
               74,
               67,
               4,
               -120,
               -24,
               98,
               124,
               -81,
               -52,
               -48,
               -80,
               68,
               -65
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 467934545 : -1696582554) {
                  case -1696582554:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_802e5f[var0] = var7;
                     return var7;
                  case 467934545:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (930636594) {
                        case 930636594:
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
      _b_33e3fe[0] = new byte[]{37, -9, 44, 66, 38, -55, 68, 98, 11, 91, -33, 57, -109, 46};
      _b_33e3fe[1] = new byte[]{-63, -96, 8, -48, -103, -113, 63, -4, -96, 66, -25, -92, 49, 96, 66, 57, -104, 18, -107, -37, -1, 27, 42, 117};
      _b_33e3fe[2] = new byte[]{96, -17, 84, 110, 99, -42, 33, 64, 92};
      _b_33e3fe[3] = new byte[]{22, 9, -119, -104, 25, 47, -23};
      _b_33e3fe[4] = new byte[]{87, 10, -12, 62, 3};
      _b_33e3fe[5] = new byte[]{-79, 86, 42, 88, -15, 124};
   }

   private SlotContent _native_api_17(int var1) {
      switch ((1871 * 1872 & 1) != 0 ? 1936118827 : 1821709653) {
         case 1821709653:
            switch (var1 < this.size ? 1548496765 : 145058684) {
               case 1548496765:
                  switch (var1 >= 0 ? 1144183542 : -1107768976) {
                     case -1107768976:
                        break;
                     case 1144183542:
                        int var2 = this.matrices.length - ((895812 ^ -895811) + ((895812 & -895811) << 1));

                        while (true) {
                           switch (var2 >= 0 ? 1602302948 : -1911347110) {
                              case -1911347110:
                                 return null;
                              case 1602302948:
                                 SlotContent[] var3 = this.matrices[var2];
                                 switch (var3 != null ? -1706375974 : 1664718058) {
                                    case -1706375974:
                                       SlotContent var4 = var3[var1];
                                       switch (var4 != null ? -809448661 : -1507838557) {
                                          case -1507838557:
                                             break;
                                          case -809448661:
                                             return var4;
                                          default:
                                             throw null;
                                       }
                                    case 1664718058:
                                       var2--;
                                       switch (-900940286) {
                                          case -900940286:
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
                     default:
                        throw null;
                  }
               case 145058684:
                  return null;
               default:
                  throw null;
            }
         case 1936118827:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_18() {
      switch ((5008 * 5009 & 1) != 0 ? -705081981 : -1765633495) {
         case -1765633495:
            this.matrices = new SlotContent[-1458700076 ^ -1458700073][];
            this.baseLayer = _jvm_bridge_28(this, -142811968 + 142811968);
            this.animationLayer = _jvm_bridge_29(this, 726020900 ^ 726020901);
            this.activeItems.clear();
            this.uniqueItems.clear();
            this.tickingItems = ((-231990884 + 231990884) != 0);
            return;
         case -705081981:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_19(SlotContent[] var1) {
      switch ((5216 * 5217 & 1) != 0 ? 336330306 : 1676568116) {
         case 336330306:
            throw null;
         case 1676568116:
            Arrays.fill(var1, null);
            this.activeItems.clear();
            this.uniqueItems.clear();
            this.tickingItems = (((180448431 ^ -180448431) + ((180448431 & -180448431) << 1)) != 0);
            SlotContent[][] var2 = this.matrices;
            int var3 = var2.length;
            int var4 = (15325798 ^ -15325798) + ((15325798 & -15325798) << 1);

            while (true) {
               switch (var4 < var3 ? -2039789315 : 1269775686) {
                  case -2039789315:
                     SlotContent[] var5 = var2[var4];
                     switch (var5 != null ? -2088098244 : 291687487) {
                        case -2088098244:
                           int var6 = (62776943 ^ -62776943) + ((62776943 & -62776943) << 1);

                           label91:
                           while (true) {
                              switch (var6 < this.size ? -539064794 : -102867662) {
                                 case -539064794:
                                    SlotContent var7 = var5[var6];
                                    switch (var7 != null ? 570754726 : 1894828821) {
                                       case 570754726:
                                          label73:
                                          switch (this.uniqueItems.add(var7) ? -1153479100 : 465409660) {
                                             case -1153479100:
                                                this.activeItems.add(var7);
                                                switch (var7.isTicking() ? -1536744026 : -138156000) {
                                                   case -1536744026:
                                                      this.tickingItems = ((-262163131 + 262163132) != 0);
                                                   case -138156000:
                                                      break;
                                                   default:
                                                      throw null;
                                                }
                                             case 465409660:
                                                switch (var7.isVisible(this.menu) ? 2072045951 : 1803739146) {
                                                   case 1803739146:
                                                      break label73;
                                                   case 2072045951:
                                                      var1[var6] = var7;
                                                      break label73;
                                                   default:
                                                      throw null;
                                                }
                                             default:
                                                throw null;
                                          }
                                       case 1894828821:
                                          var6++;
                                          switch (-1419352949) {
                                             case -1419352949:
                                                continue;
                                             default:
                                                throw null;
                                          }
                                       default:
                                          throw null;
                                    }
                                 case -102867662:
                                    break label91;
                                 default:
                                    throw null;
                              }
                           }
                        case 291687487:
                           break;
                        default:
                           throw null;
                     }

                     var4++;
                     switch (1988426715) {
                        case 1988426715:
                           continue;
                        default:
                           throw null;
                     }
                  case 1269775686:
                     return;
                  default:
                     throw null;
               }
            }
         default:
            throw null;
      }
   }

   private boolean _native_api_20() {
      switch ((1508 * 1509 & 1) != 0 ? 564697639 : 199902232) {
         case 199902232:
            int var1 = -34430057 ^ -34430057;
            int var2 = -2044377616 ^ -2044377616;

            while (true) {
               switch (var2 < this.activeItems.size() ? -95466817 : -1214034037) {
                  case -1214034037:
                     return (boolean)var1;
                  case -95466817:
                     SlotContent var3 = this.activeItems.get(var2);
                     switch (var3.isTicking() ? -2127302227 : 759020035) {
                        case -2127302227:
                           var3.doTick(this.menu);
                           switch (var3.isDirty() ? 431428767 : 815553699) {
                              case 431428767:
                                 var1 = -81801463 + 81801464;
                              case 815553699:
                                 break;
                              default:
                                 throw null;
                           }
                        case 759020035:
                           switch (var3.isRemoved() ? -1254045014 : -331576474) {
                              case -1254045014:
                                 _jvm_bridge_30(this, var3);
                                 var1 = 66228622 ^ 66228623;
                              case -331576474:
                                 var2++;
                                 switch (-1517327168) {
                                    case -1517327168:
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
         case 564697639:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_21() {
      switch ((2718 * 2719 & 1) != 0 ? -155158927 : 556613276) {
         case -155158927:
            throw null;
         case 556613276:
            return this.tickingItems;
         default:
            throw null;
      }
   }

   private void _native_api_22(SlotContent var1) {
      switch ((3391 * 3392 & 1) != 0 ? -1611865967 : -747441949) {
         case -1611865967:
            throw null;
         case -747441949:
            SlotContent[][] var2 = this.matrices;
            int var3 = var2.length;
            int var4 = -189470990 + 189470990;

            while (true) {
               switch (var4 < var3 ? 1554382820 : -1380212954) {
                  case -1380212954:
                     return;
                  case 1554382820:
                     SlotContent[] var5 = var2[var4];
                     switch (var5 != null ? -1318047445 : 705024302) {
                        case -1318047445:
                           int var6 = (23958784 ^ -23958784) + ((23958784 & -23958784) << 1);

                           label64:
                           while (true) {
                              switch (var6 < this.size ? -95477987 : 864228555) {
                                 case -95477987:
                                    switch (var5[var6] == var1 ? -1608109 : 2071692195) {
                                       case -1608109:
                                          var5[var6] = null;
                                       case 2071692195:
                                          var6++;
                                          switch (2085746672) {
                                             case 2085746672:
                                                continue;
                                             default:
                                                throw null;
                                          }
                                       default:
                                          throw null;
                                    }
                                 case 864228555:
                                    break label64;
                                 default:
                                    throw null;
                              }
                           }
                        case 705024302:
                           break;
                        default:
                           throw null;
                     }

                     var4++;
                     switch (-1863100115) {
                        case -1863100115:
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

   private SlotContent[] _native_api_23() {
      switch ((5310 * 5311 & 1) != 0 ? -1867529123 : -1449599085) {
         case -1867529123:
            throw null;
         case -1449599085:
            return this.baseLayer;
         default:
            throw null;
      }
   }

   private SlotContent[] _native_api_24() {
      switch ((6314 * 6315 & 1) != 0 ? 2029315457 : -419578778) {
         case -419578778:
            return this.animationLayer;
         case 2029315457:
            throw null;
         default:
            throw null;
      }
   }

   private SlotContent[] _native_api_25(int var1) {
      switch ((782 * 783 & 1) != 0 ? 696746357 : -1332281525) {
         case -1332281525:
            switch (var1 > (829474477 ^ 829474349) ? 2097304169 : -2146058867) {
               case -2146058867:
                  _jvm_bridge_31(this, var1 + -191494783 + 191494784);
                  SlotContent[] var2 = this.matrices[var1];

                  return switch (var2 == null ? 1484313040 : 890146071) {
                     case 890146071 -> var2;
                     case 1484313040 -> {
                        yield this.matrices[var1] = new SlotContent[this.size];
                        switch (1263448730) {
                           case 1263448730:
                           default:
                              throw null;
                        }
                     }
                     default -> throw null;
                  };
               case 2097304169:
                  throw new IllegalArgumentException(
                     new String(
                           new char[]{
                              (char)(20280 ^ 20337),
                              (char)(12700 ^ 12786),
                              (char)('\ue298' ^ '\ue2fc'),
                              (char)(9133 ^ 9160),
                              (char)(23604 ^ 23628),
                              (char)(13549 ^ 13517),
                              (char)(16560 ^ 16607),
                              (char)('밎' ^ '뱻'),
                              (char)('햗' ^ '헣'),
                              (char)('ꮐ' ^ 'ꮰ'),
                              (char)(9035 ^ 8996),
                              (char)(30446 ^ 30344),
                              (char)('\uee2c' ^ '\uee0c'),
                              (char)('\udda4' ^ '\uddd6'),
                              (char)('ꭶ' ^ '\uab17'),
                              (char)('챤' ^ '찊'),
                              (char)('뀐' ^ '끷'),
                              (char)(12392 ^ 12301),
                              (char)(26791 ^ 26759)
                           }
                        )
                        + var1
                  );
               default:
                  throw null;
            }
         case 696746357:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_26(int var1) {
      switch ((7789 * 7790 & 1) != 0 ? -2082335001 : 1159441525) {
         case -2082335001:
            throw null;
         case 1159441525:
            switch (var1 > this.matrices.length ? -591938936 : 735821744) {
               case -591938936:
                  int var2 = Math.max(this.matrices.length + (1482574572 ^ 1482574573), var1);
                  this.matrices = Arrays.copyOf(this.matrices, var2);
               case 735821744:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static void _native_clinit_27() {
      _c_802e5f = new String[6];
      _b_33e3fe = new byte[6][];
      _str_chunk_0();
      _sec_5ea2f8();
   }

   private static SlotContent[] _jvm_bridge_28(MenuMatrix var0, int var1) {
      return var0.getMatrix(var1);
   }

   private static SlotContent[] _jvm_bridge_29(MenuMatrix var0, int var1) {
      return var0.getMatrix(var1);
   }

   private static void _jvm_bridge_30(MenuMatrix var0, SlotContent var1) {
      var0.remove(var1);
   }

   private static void _jvm_bridge_31(MenuMatrix var0, int var1) {
      var0.ensureCapacity(var1);
   }
}
