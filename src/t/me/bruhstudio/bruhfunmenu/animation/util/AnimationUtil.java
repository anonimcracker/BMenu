package t.me.bruhstudio.bruhfunmenu.animation.util;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import org.jetbrains.annotations.Nullable;
import t.me.bruhstudio.bruhfunmenu.slot.SlotContent;

public class AnimationUtil {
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
   private static String[] _c_5f0295;
   private static byte[][] _b_3057;

   public static int[][] parsePairSlots(String var0) {
      return _native_api_12(var0);
   }

   public static int[] readSlots(String var0) {
      return _native_api_13(var0);
   }

   private static int[] readSlots0(String var0) {
      return _native_api_14(var0);
   }

   public static void set(@Nullable SlotContent var0, SlotContent[] var1, int[] var2) {
      _native_api_15(var0, var1, var2);
   }

   public static String slotsToString(int[] var0) {
      return _native_api_16(var0);
   }

   private static void _sec_20b47d() {
   }

   static {
      _native_clinit_17();
   }

   private static String _str_6b4989(int var0, int var1) {
      String var2 = _c_5f0295[var0];
      switch (var2 != null ? 1007166375 : -146998113) {
         case -146998113:
            byte[] var3 = _b_3057[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               61,
               -61,
               119,
               51,
               124,
               91,
               -64,
               -65,
               66,
               103,
               -54,
               -106,
               45,
               3,
               36,
               58,
               -109,
               -8,
               -9,
               82,
               110,
               -41,
               -111,
               -106,
               38,
               -120,
               13,
               11,
               105,
               79,
               36,
               115
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 569682961 : 1036709784) {
                  case 569682961:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (1438969646) {
                        case 1438969646:
                           continue;
                        default:
                           throw null;
                     }
                  case 1036709784:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_5f0295[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         case 1007166375:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_3057[0] = new byte[]{-25, 11, 16, 124, -27, -122, -84, -4, -41, -12, -96, -40, -83, -38};
      _b_3057[1] = new byte[]{-76, 61, 52, -18, -19, -95, -41, 98, -53, -116, -104, 69, -72, -11, 103, -9, 84, 1, -95, -113, -27, 61, -44, 71};
      _b_3057[2] = new byte[]{59, 41, 106, 80, 57, -93, -53, -34, 25};
      _b_3057[3] = new byte[]{-74, 69, -75, -90, -72, -48, 1};
      _b_3057[4] = new byte[]{-92, 63, -54, 0, -15};
      _b_3057[5] = new byte[]{127, 121, 22, 102, 62, -32};
   }

   private static int[][] _native_api_12(String var0) {
      switch ((417 * 418 & 1) != 0 ? -1462277784 : 42334004) {
         case -1462277784:
            throw null;
         case 42334004:
            String[] var1 = var0.split(new String(new char[]{(char)('\udb04' ^ '\udb24')}));
            int[] var2;

            int[] var3 = switch (var1[-14194452 + 14194452].endsWith(new String(new char[]{(char)(30385 ^ 30362), (char)('ꁙ' ^ 'ꁲ')}))
               ? -567262760
               : -1725441339) {
               case -1725441339 -> {
                  switch (var1[-1471199742 ^ -1471199742].endsWith(new String(new char[]{(char)('鮯' ^ '鮂'), (char)(5880 ^ 5845)})) ? -500559059 : 1703453523) {
                     case -500559059:
                        int var5 = Integer.parseInt(
                           var1[-106115551 + 106115551]
                              .substring(
                                 -1449179129 ^ -1449179129, var1[(117870783 ^ -117870783) + ((117870783 & -117870783) << 1)].length() - (-41795748 + 41795750)
                              )
                        );
                        int[] var7 = new int[-98313720 + 98313721];
                        var7[-181233280 + 181233280] = var5;
                        var2 = var7;
                        var7 = new int[-6551435 + 6551436];
                        var7[(89690862 ^ -89690862) + ((89690862 & -89690862) << 1)] = var5 - (-227237209 + 227237210);
                        yield var7;
                        switch (-1566963251) {
                           case -1566963251:
                           default:
                              throw null;
                        }
                     case 1703453523:
                        var2 = _jvm_bridge_18(var1[(79976887 ^ -79976887) + ((79976887 & -79976887) << 1)]);
                        switch (var1.length != (-879952065 ^ -879952066) ? -1954255879 : 968246214) {
                           case -1954255879:
                              yield _jvm_bridge_19(var1[-78228483 ^ -78228484]);
                              switch (-1564329736) {
                                 case -1564329736:
                                 default:
                                    throw null;
                              }
                           case 968246214:
                              yield var2;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               }
               case -567262760 -> {
                  int var4 = Integer.parseInt(
                     var1[888736712 ^ 888736712]
                        .substring(
                           (249035684 ^ -249035684) + ((249035684 & -249035684) << 1),
                           var1[-2142640577 ^ -2142640577].length() - ((143102001 ^ -143101999) + ((143102001 & -143101999) << 1))
                        )
                  );
                  int[] var10000 = new int[-1012486249 ^ -1012486250];
                  var10000[-202724622 + 202724622] = var4;
                  var2 = var10000;
                  var10000 = new int[-66168970 + 66168971];
                  var10000[-191925301 + 191925301] = var4 + -91518193 + 91518194;
                  yield var10000;
                  switch (-1950751382) {
                     case -1950751382:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            };
            int[][] var9 = new int[(217215519 ^ -217215517) + ((217215519 & -217215517) << 1)][];
            var9[(201751587 ^ -201751587) + ((201751587 & -201751587) << 1)] = var2;
            var9[-63073808 + 63073809] = var3;
            return var9;
         default:
            throw null;
      }
   }

   private static int[] _native_api_13(String var0) {
      switch ((7806 * 7807 & 1) != 0 ? -764540677 : -899804402) {
         case -899804402:
            String var1 = var0.replace(new String(new char[]{(char)(14581 ^ 14549)}), "");
            switch (!var1.contains(new String(new char[]{(char)(8182 ^ 8154)})) ? -1482044169 : -396840705) {
               case -1482044169:
                  return _jvm_bridge_20(var1);
               case -396840705:
                  ArrayList var2 = new ArrayList();
                  String[] var3 = var1.split(new String(new char[]{(char)('첕' ^ '첹')}));
                  String[] var4 = var3;
                  int var5 = var3.length;
                  int var6 = (254769438 ^ -254769438) + ((254769438 & -254769438) << 1);

                  label70:
                  while (true) {
                     switch (var6 < var5 ? 514351254 : -1299583341) {
                        case -1299583341:
                           int[] var13 = new int[var2.size()];
                           var5 = (267327154 ^ -267327154) + ((267327154 & -267327154) << 1);

                           while (true) {
                              switch (var5 < var2.size() ? 1111624421 : -1432661897) {
                                 case -1432661897:
                                    return var13;
                                 case 1111624421:
                                    var13[var5] = (Integer)var2.get(var5);
                                    var5++;
                                    switch (-1724119442) {
                                       case -1724119442:
                                          continue;
                                       default:
                                          throw null;
                                    }
                                 default:
                                    throw null;
                              }
                           }
                        case 514351254:
                           String var7 = var4[var6];
                           int[] var8 = _jvm_bridge_21(var7);
                           int[] var9 = var8;
                           int var10 = var8.length;
                           int var11 = 122796992 ^ 122796992;

                           while (true) {
                              switch (var11 < var10 ? 1431493774 : -1069456452) {
                                 case -1069456452:
                                    var6++;
                                    switch (1773928812) {
                                       case 1773928812:
                                          continue label70;
                                       default:
                                          throw null;
                                    }
                                 case 1431493774:
                                    int var12 = var9[var11];
                                    var2.add(var12);
                                    var11++;
                                    switch (1743084410) {
                                       case 1743084410:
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
               default:
                  throw null;
            }
         case -764540677:
            throw null;
         default:
            throw null;
      }
   }

   private static int[] _native_api_14(String var0) {
      switch ((7995 * 7996 & 1) != 0 ? 159913768 : -1511992379) {
         case -1511992379:
            switch (!var0.contains(new String(new char[]{(char)(7418 ^ 7383)})) ? -576109689 : 443720122) {
               case -576109689:
                  int[] var10000 = new int[-255404277 + 255404278];
                  var10000[-1961926251 ^ -1961926251] = Integer.parseInt(var0);
                  return var10000;
               case 443720122:
                  ArrayList var1 = new ArrayList();
                  String[] var2 = var0.replace(new String(new char[]{(char)('\udd74' ^ '\udd54')}), "").split(new String(new char[]{(char)(26761 ^ 26788)}));
                  int var3 = Integer.parseInt(var2[(257756857 ^ -257756857) + ((257756857 & -257756857) << 1)]);
                  int var4 = Integer.parseInt(var2[41401861 ^ 41401860]);
                  int var5 = Math.min(var3, var4);

                  while (true) {
                     switch (var5 <= Math.max(var3, var4) ? 270773465 : 1263654711) {
                        case 270773465:
                           var1.add(var5);
                           var5++;
                           switch (1212638826) {
                              case 1212638826:
                                 continue;
                              default:
                                 throw null;
                           }
                        case 1263654711:
                           int[] var7 = new int[var1.size()];
                           int var6 = (244036603 ^ -244036603) + ((244036603 & -244036603) << 1);

                           while (true) {
                              switch (var6 < var1.size() ? 1309284732 : -2022787339) {
                                 case -2022787339:
                                    return var7;
                                 case 1309284732:
                                    var7[var6] = (Integer)var1.get(var6);
                                    var6++;
                                    switch (-1979447551) {
                                       case -1979447551:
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
               default:
                  throw null;
            }
         case 159913768:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_15(SlotContent var0, SlotContent[] var1, int[] var2) {
      switch ((3562 * 3563 & 1) != 0 ? -1680184683 : 980307185) {
         case -1680184683:
            throw null;
         case 980307185:
            int[] var3 = var2;
            int var4 = var2.length;
            int var5 = -243998931 + 243998931;

            while (true) {
               switch (var5 < var4 ? 1482785299 : -1090372801) {
                  case -1090372801:
                     return;
                  case 1482785299:
                     int var6 = var3[var5];
                     var1[var6] = var0;
                     var5++;
                     switch (-1159878385) {
                        case -1159878385:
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

   private static String _native_api_16(int[] var0) {
      switch ((6663 * 6664 & 1) != 0 ? 125023458 : -36196621) {
         case -36196621:
            switch (var0.length == 0 ? -971238959 : -106332584) {
               case -971238959:
                  return "";
               case -106332584:
                  StringBuilder var1 = new StringBuilder();
                  int[] var2 = var0;
                  int var3 = var0.length;
                  int var4 = -41573931 + 41573931;

                  while (true) {
                     switch (var4 < var3 ? 2099330221 : -804858241) {
                        case -804858241:
                           var1.setLength(var1.length() - (-156218166 + 156218167));
                           return var1.toString();
                        case 2099330221:
                           int var5 = var2[var4];
                           var1.append(var5).append(new String(new char[]{(char)(29410 ^ 29390)}));
                           var4++;
                           switch (491176280) {
                              case 491176280:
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
         case 125023458:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_clinit_17() {
      _c_5f0295 = new String[6];
      _b_3057 = new byte[6][];
      _str_chunk_0();
      _sec_20b47d();
   }

   private static int[] _jvm_bridge_18(String var0) {
      return readSlots(var0);
   }

   private static int[] _jvm_bridge_19(String var0) {
      return readSlots(var0);
   }

   private static int[] _jvm_bridge_20(String var0) {
      return readSlots0(var0);
   }

   private static int[] _jvm_bridge_21(String var0) {
      return readSlots0(var0);
   }
}
