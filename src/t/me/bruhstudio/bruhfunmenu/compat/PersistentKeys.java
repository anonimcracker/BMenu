package t.me.bruhstudio.bruhfunmenu.compat;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import org.bukkit.NamespacedKey;
import org.bukkit.plugin.Plugin;

public final class PersistentKeys {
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
   private static String[] _c_ccd333;
   private static byte[][] _b_c21875;

   private PersistentKeys() {
   }

   public static String namespace(Plugin var0) {
      return _native_api_15(var0);
   }

   public static NamespacedKey of(Plugin var0, String var1) {
      return _native_api_16(var0, var1);
   }

   public static String normalizeKey(String var0) {
      return _native_api_17(var0);
   }

   public static NamespacedKey of(String var0, String var1) {
      return _native_api_18(var0, var1);
   }

   private static void _sec_d895d6() {
   }

   static {
      _native_clinit_19();
   }

   private static String _str_439590(int var0, int var1) {
      String var2 = _c_ccd333[var0];
      switch (var2 != null ? 886863238 : 456049621) {
         case 456049621:
            byte[] var3 = _b_c21875[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               125,
               67,
               -127,
               108,
               83,
               7,
               68,
               65,
               39,
               -115,
               -19,
               76,
               123,
               95,
               -114,
               -14,
               -106,
               -44,
               -82,
               61,
               84,
               -11,
               53,
               -24,
               20,
               40,
               -34,
               112,
               -81,
               67,
               -116,
               29
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -201210508 : 412256470) {
                  case -201210508:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (2086003218) {
                        case 2086003218:
                           continue;
                        default:
                           throw null;
                     }
                  case 412256470:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_ccd333[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         case 886863238:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_c21875[0] = new byte[]{74, -86, -43, 65, 93, -20, 69, 104, 33, 102, -94, 105, 104, -6, -51, -35, -47, 63, -6, 27, 95};
      _b_c21875[1] = new byte[]{103, -71, -20, -48, 77, -6, 50, -14, 45, 96, -108, -20, 104, -66, -30, 85};
      _b_c21875[2] = new byte[]{57, 75, -70, 114, 19, 8, 100, 84, 115, -106, -59, 78, 46};
      _b_c21875[3] = new byte[]{-31, 66, 115, -108, -53, 1, -83, -91, -72, -110, 3, -81, -24, 77, 103, 17};
      _b_c21875[4] = new byte[]{22, -9, 9, 54, 60, -76, -41, 18, 91, 40, 100, 23, 29, -9};
      _b_c21875[5] = new byte[]{97, -35, -63, 89, 75, -98, 31, 113, 60, 15, -83};
      _b_c21875[6] = new byte[]{95, -63, -104, -5, 117, -126, 70, -36, 6, 9, -11, -33, 94, -33, -125, 126, -91};
      _b_c21875[7] = new byte[]{104, -60, 80, 29, 66, -121, -114, 58, 60, 23, 42, 62, 127};
      _b_c21875[8] = new byte[]{115, 97, 104, -65, 89, 34, -74, -103, 42, -82, 20};
      _b_c21875[9] = new byte[]{109, 75, 32, -63, 71, 8, -2, -25, 61, -106, 75, -18, 108, 86};
      _b_c21875[10] = new byte[]{-16, -76, -2, 96, -38, -9, 32, 65, -83, 123, -114, 79, -6};
      _b_c21875[11] = new byte[]{120, 55, -73, -126, 82, 116, 105, -93, 45, -22, -36, -95, 121, 45};
      _b_c21875[12] = new byte[]{117, 72, 77, 36, 95, 11, -109, 5, 56, -111, 56, 31};
      _b_c21875[13] = new byte[]{25, 115, 6, 70, 51, 48, -40, 103, 84, -86, 115, 125, 19, 120, 11};
      _b_c21875[14] = new byte[]{115, 10, -36, -23, 89, 73, 2, -56, 62, -40, -94, -60, 120, 10};
   }

   private static void _str_chunk_1() {
      _b_c21875[15] = new byte[]{124, 74, -107, 11, 86, 9, 75, 43, 50, -109, -30, 55, 107};
      _b_c21875[16] = new byte[]{28, -123, -93, -83, 54, -58, 125, -115, 92, 77, -56, -124, 10, -114, -87, 58, -4, 18};
      _b_c21875[17] = new byte[]{-92, 42, 100, -49, -114, 105, -70, -29, -24, -13, 16, -12};
      _b_c21875[18] = new byte[]{93, -89, 50, 81, 119, -28, -20, 120, 10, 116, 95, 106};
      _b_c21875[19] = new byte[]{80, 126, -53, -16, 122, 61, 21, -39, 7, -74, -90, -35, 70, 105};
      _b_c21875[20] = new byte[]{-117, -29, -127, 18, -95, -96, 95, 58, -36, 59, -15, 60, -122, -18, -102, -112, 109, 116, -88};
      _b_c21875[21] = new byte[]{39, -77, 88, -76, 13, -16, -122, -127, 109, 96, 39, -107, 47, -72};
      _b_c21875[22] = new byte[]{66, 13, 17, -42, 104, 78, -49, -31, 27, -40, 108, -19};
      _b_c21875[23] = new byte[]{-78, -57, 47, 120, -104, -124, -15, 79, -17, 11, 89, 66, -94, -38};
      _b_c21875[24] = new byte[]{-38, -100, -32, -101, -16, -33, 62, -83, -121, 84, -115, -70, -48, -107, -23};
      _b_c21875[25] = new byte[]{-119, 63, -65, 61, -93, 124, 97, 12, -34, -13, -43};
      _b_c21875[26] = new byte[]{-10, 122, 119, 95, -36, 57, -87, 109, -85, -89, 30, 120, -4, 103};
      _b_c21875[27] = new byte[]{-44, -30, 13, -31, -2, -95, -45, -57, -98, 63, 114, -35, -59, -8, 30, 123};
      _b_c21875[28] = new byte[]{-15, 82, -58, 0, -37, 17, 24, 55, -67, -98};
      _b_c21875[29] = new byte[]{-17, -57, -100, -94, -59, -124, 66, -126, -71, 24, -19, -117, -27, -35, -117, 49, 8, 86, -75};
   }

   private static void _str_chunk_2() {
      _b_c21875[30] = new byte[]{-42, -64, 85, -60, -4, -125, -117, -32, -100, 25, 34, -19};
      _b_c21875[31] = new byte[]{-67, -105, 99, 102, -105, -44, -67, 65, -16, 82, 31, 92};
      _b_c21875[32] = new byte[]{56, -24, 59, -120, 18, -85, -27, -82, 97, 39, 75, -82, 51};
      _b_c21875[33] = new byte[]{-41, -112, -14, 43, -3, -45, 44, 13, -125, 77, -123};
      _b_c21875[34] = new byte[]{-31, -58, -118, 77, -53, -123, 84, 101, -80, 20, -10};
      _b_c21875[35] = new byte[]{65, 39, 66, -17, 107, 100, -100, -38, 22, -17, 50, -56, 75, 58};
      _b_c21875[36] = new byte[]{-29, -69, 26, 113, -55, -8, -60, 70, -66, 96, 106, 86, -23, -90};
      _b_c21875[37] = new byte[]{-96, 118, -48, -112, -118, 53, 14, -90, -20, -85, -70, -80};
      _b_c21875[38] = new byte[]{-106, 73, -23, 50, -68, 10, 55, 2, -38, -100, -100, 9};
      _b_c21875[39] = new byte[]{-97, -53, -89, 84, -75, -120, 121, 102, -50, 25, -54, 115, -117, -42};
      _b_c21875[40] = new byte[]{-26, 109, 120, -10, -52, 46, -90, -63, -69, -89, 8, -51, -25};
      _b_c21875[41] = new byte[]{-86, 33, 38, 9, -122, 121, -30, 60, -31, -22, 71, 36, -70};
      _b_c21875[42] = new byte[]{-36, 99, -42, -80, -26, 51, 27, -118, -109};
      _b_c21875[43] = new byte[]{66, 69, -99, -63, 107, 24, 95, -21, 19, -97, -15, -26};
      _b_c21875[44] = new byte[]{-94, 86, 74, 99, -124, 8, -126};
   }

   private static void _str_chunk_3() {
      _b_c21875[45] = new byte[]{82, 110, 5, -121, 107};
      _b_c21875[46] = new byte[]{-43, 49, 48, 49, -31, 127, -3, 18, -104, -5, 80, 27, -47, 54, 37};
      _b_c21875[47] = new byte[]{-56, -120, -8, 80, -4, -58, 56, 104, -110, 69, -114};
      _b_c21875[48] = new byte[]{-127, 72, -81, -10, -75, 7, 98, -46, -35};
      _b_c21875[49] = new byte[]{-121, -114, 87, 20, -77, -63, -109, 34, -52, 79, 55, 61};
      _b_c21875[50] = new byte[]{4, 17, 30, -70, 48, 89, -41, -98, 84, -48, 117, -51, 7, 17};
      _b_c21875[51] = new byte[]{-124, -95, -59, -39, -80, -23, 4, -17, -49, 108, -91, -9};
      _b_c21875[52] = new byte[]{-8, -33, -116, 127, -52, -105, 85, 77, -83, 10, -25, 64, -22};
      _b_c21875[53] = new byte[]{-51, 109, -75, -99, -7, 37, 108, -92, -109, -82, -33, -87};
      _b_c21875[54] = new byte[]{10, 17, 123, 3, 62, 88, -95, 49, 93, -61, 13, 116, 9, 17};
      _b_c21875[55] = new byte[]{-66, 116, 36, -95, -118, 61, -16, -126, -11, -77, 83, -98, -85, 97, 43, 55};
      _b_c21875[56] = new byte[]{-15, 100, -22, -64, -59, 33, 50, -14, -91, -79, -62, -4, -32};
      _b_c21875[57] = new byte[]{28, 18, -109, 102, 40, 82, 80, 94, 81, -57};
      _b_c21875[58] = new byte[]{-66, 101, 89, -124, -118, 37, -102, -89, -13, -90, 46, -89, -10, 119, 75};
      _b_c21875[59] = new byte[]{110, 124, 2, 42, 90, 61, -63, 25, 62, -68, 110, 19, 106, 124, 11, -68, -107, -82, 34, 117};
   }

   private static void _str_chunk_4() {
      _b_c21875[60] = new byte[]{-20, -45, -56, 73, -40, -113, 22, 113, -77, 28, -95, 118, -92, -63, -38};
      _b_c21875[61] = new byte[]{78, -55, -16, -17, 122, -105, 61, -47, 19, 28};
      _b_c21875[62] = new byte[]{-14, -111, -72, 13, -58, -49, 113, 42, -92, 69, -55, 36};
      _b_c21875[63] = new byte[]{22, 85, 110, -77, 34, 10, -89, -112, 91, -102, 5, -114, 0, 12, 110, 35};
      _b_c21875[64] = new byte[]{-125, 3, 23, -47, -73, 91, -44, -10, -55};
      _b_c21875[65] = new byte[]{-110, 29, -34, 112, -90, 70, 23, 70, -37, -44, -75, 89};
      _b_c21875[66] = new byte[]{-17, -33, -120, -107, -57, -121, 72, -89, -92, 10, -12, -91, -32};
      _b_c21875[67] = new byte[]{60, -37, 65, 55, 5, -123, -112, 78, 101, 15};
      _b_c21875[68] = new byte[]{4, 111, 121, 78, 47, 55, -72, 99, 76, -72, 21, 110, 16, 116};
      _b_c21875[69] = new byte[]{32, -101, 60, -29, 26, -49, -7, -50};
      _b_c21875[70] = new byte[]{-45, 38, -29, 7, -18, 110, 45, 58};
      _b_c21875[71] = new byte[]{84, -88, -83, -92, 125, -22, 111, -124, 7};
      _b_c21875[72] = new byte[]{-99, 90, 84, 58, -71, 10, -111};
      _b_c21875[73] = new byte[]{121, -54, 30, 86, 88, -107, -48};
      _b_c21875[74] = new byte[]{127, -118, -58, -22, 88, -49, 4, -40, 45, 66};
   }

   private static void _str_chunk_5() {
      _b_c21875[75] = new byte[]{31, 8, -113, 14, 50, 94, 77, 62, 77, -64};
      _b_c21875[76] = new byte[]{109, 122, -74, -83, 81, 42, 110, -101};
      _b_c21875[77] = new byte[]{3, 60, 127, -60, 34, 96, -79, -24, 75, -18, 17, -29};
      _b_c21875[78] = new byte[]{-14, -43, 40, 101, -45, -118, -9, 80, -66, 29};
      _b_c21875[79] = new byte[]{90, -6, -53, -121, 127, -83, 19, -85, 11};
      _b_c21875[80] = new byte[]{-58, -100, -112, 50, -85, -51, 94, 19, -45, 9, -15, 19, -102, -111};
      _b_c21875[81] = new byte[]{-56, 39, 91, 64, -2, 103, -54, 109, -110, -4, 38, 110, -46, 51, 84, -50, 109, -73, 97, 17, -29, -123, -23, -56};
      _b_c21875[82] = new byte[]{122, 96, 23, -2, 23, 54, -60, -47, 125};
      _b_c21875[83] = new byte[]{1, -113, 56, 8, 96, -58, -2};
      _b_c21875[84] = new byte[]{122, 21, -10, -83, 64};
      _b_c21875[85] = new byte[]{21, -93, -71, -58, 59, -26};
   }

   private static String _native_api_15(Plugin var0) {
      switch ((5058 * 5059 & 1) != 0 ? -741413508 : 1008105108) {
         case -741413508:
            throw null;
         case 1008105108:
            switch (var0 == null ? 1524885805 : -1357729908) {
               case -1357729908:
                  int var2;
                  String var1 = var0.getName().toLowerCase(Locale.ROOT);
                  var2 = -99980212 ^ 99980211;
                  label695:
                  switch (var1.hashCode()) {
                     case -1783525117:
                        switch (var1.equals(_str_439590(9, -975930766)) ? 614739609 : 815342635) {
                           case 614739609:
                              var2 = (57919979 ^ -57919971) + ((57919979 & -57919971) << 1);
                              switch (1660573860) {
                                 case 1660573860:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case 815342635:
                              break label695;
                           default:
                              throw null;
                        }
                     case -1739013535:
                        switch (var1.equals(_str_439590(16, -1453870077)) ? 1121350182 : -234333187) {
                           case -234333187:
                              break label695;
                           case 1121350182:
                              var2 = -96774508 + 96774523;
                              switch (816957694) {
                                 case 816957694:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case -1600064276:
                        switch (var1.equals(_str_439590(8, -1147383700)) ? -562818223 : 1675240607) {
                           case -562818223:
                              var2 = (60075932 ^ -60075925) + ((60075932 & -60075925) << 1);
                              switch (1497102880) {
                                 case 1497102880:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case 1675240607:
                              break label695;
                           default:
                              throw null;
                        }
                     case -1600054254:
                        switch (var1.equals(_str_439590(33, 788963784)) ? -1611814459 : -218411588) {
                           case -1611814459:
                              var2 = -1369393603 ^ -1369393635;
                              switch (452900134) {
                                 case 452900134:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case -218411588:
                              break label695;
                           default:
                              throw null;
                        }
                     case -1599762661:
                        switch (var1.equals(_str_439590(5, 1563815038)) ? 554786578 : -499988298) {
                           case -499988298:
                              break label695;
                           case 554786578:
                              var2 = (175205053 ^ -175205049) + ((175205053 & -175205049) << 1);
                              switch (-243019953) {
                                 case -243019953:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case -1599758833:
                        switch (var1.equals(_str_439590(34, 1233057790)) ? -1135516902 : -534328159) {
                           case -1135516902:
                              var2 = (13561771 ^ -13561738) + ((13561771 & -13561738) << 1);
                              switch (1582992654) {
                                 case 1582992654:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case -534328159:
                              break label695;
                           default:
                              throw null;
                        }
                     case -1599544454:
                        switch (var1.equals(_str_439590(25, 961220246)) ? -1423900941 : 1457885792) {
                           case -1423900941:
                              var2 = -231444886 + 231444910;
                              switch (887019319) {
                                 case 887019319:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case 1457885792:
                              break label695;
                           default:
                              throw null;
                        }
                     case -1436478269:
                        switch (var1.equals(_str_439590(36, 1978567420)) ? 490337005 : 1730169686) {
                           case 490337005:
                              var2 = (93511740 ^ -93511705) + ((93511740 & -93511705) << 1);
                              switch (109477846) {
                                 case 109477846:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case 1730169686:
                              break label695;
                           default:
                              throw null;
                        }
                     case -1427984765:
                        switch (var1.equals(_str_439590(23, 2094790317)) ? -1777135424 : 1254365166) {
                           case -1777135424:
                              var2 = -152349237 + 152349259;
                              switch (2071506456) {
                                 case 2071506456:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case 1254365166:
                              break label695;
                           default:
                              throw null;
                        }
                     case -1299259749:
                        switch (var1.equals(_str_439590(26, 1535331305)) ? 480474183 : 998425667) {
                           case 480474183:
                              var2 = -132220376 + 132220401;
                              switch (-116108091) {
                                 case -116108091:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case 998425667:
                              break label695;
                           default:
                              throw null;
                        }
                     case -1172618146:
                        switch (var1.equals(_str_439590(39, 1347680896)) ? 1960212736 : -1639960347) {
                           case -1639960347:
                              break label695;
                           case 1960212736:
                              var2 = 763076982 ^ 763076944;
                              switch (742696029) {
                                 case 742696029:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case -752871836:
                        switch (var1.equals(_str_439590(11, -2042427801)) ? -1629740691 : 1353623915) {
                           case -1629740691:
                              var2 = -828311916 ^ -828311906;
                              switch (-681412212) {
                                 case -681412212:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case 1353623915:
                              break label695;
                           default:
                              throw null;
                        }
                     case -512166018:
                        switch (var1.equals(_str_439590(14, -316130452)) ? 1706958064 : 2081236423) {
                           case 1706958064:
                              var2 = (203186430 ^ -203186417) + ((203186430 & -203186417) << 1);
                              switch (2026557503) {
                                 case 2026557503:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case 2081236423:
                              break label695;
                           default:
                              throw null;
                        }
                     case -467986472:
                        switch (var1.equals(_str_439590(29, -1503070480)) ? 615851076 : 1362668744) {
                           case 615851076:
                              var2 = (12950005 ^ -12949977) + ((12950005 & -12949977) << 1);
                              switch (1846573737) {
                                 case 1846573737:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case 1362668744:
                              break label695;
                           default:
                              throw null;
                        }
                     case -358515226:
                        switch (var1.equals(_str_439590(27, -436612149)) ? -1881910909 : 768597468) {
                           case -1881910909:
                              var2 = -1240961814 ^ -1240961808;
                              switch (1335228620) {
                                 case 1335228620:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case 768597468:
                              break label695;
                           default:
                              throw null;
                        }
                     case -82065342:
                        switch (var1.equals(_str_439590(7, 430241143)) ? -563537979 : 1695111598) {
                           case -563537979:
                              var2 = -358161468 ^ -358161470;
                              switch (-1102808566) {
                                 case -1102808566:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case 1695111598:
                              break label695;
                           default:
                              throw null;
                        }
                     case -63469903:
                        switch (var1.equals(_str_439590(32, -1932535513)) ? 826412066 : -1778279882) {
                           case -1778279882:
                              break label695;
                           case 826412066:
                              var2 = 448204688 ^ 448204687;
                              switch (-1630080691) {
                                 case -1630080691:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case -48308977:
                        switch (var1.equals(_str_439590(2, 1984854566)) ? -1960585477 : -1197323314) {
                           case -1960585477:
                              var2 = 612914068 ^ 612914069;
                              switch (1658084474) {
                                 case 1658084474:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case -1197323314:
                              break label695;
                           default:
                              throw null;
                        }
                     case -31146886:
                        switch (var1.equals(_str_439590(10, 1678411247)) ? -707884951 : 1955224314) {
                           case -707884951:
                              var2 = (138888899 ^ -138888890) + ((138888899 & -138888890) << 1);
                              switch (1505978773) {
                                 case 1505978773:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case 1955224314:
                              break label695;
                           default:
                              throw null;
                        }
                     case 12770261:
                        switch (var1.equals(_str_439590(15, 258046819)) ? -1069240308 : 1773607209) {
                           case -1069240308:
                              var2 = (143958275 ^ -143958261) + ((143958275 & -143958261) << 1);
                              switch (-1619612471) {
                                 case -1619612471:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case 1773607209:
                              break label695;
                           default:
                              throw null;
                        }
                     case 113195054:
                        switch (var1.equals(_str_439590(1, -736589704)) ? -2031008361 : 1016600649) {
                           case -2031008361:
                              var2 = -88197910 + 88197910;
                              switch (-1075958735) {
                                 case -1075958735:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case 1016600649:
                              break label695;
                           default:
                              throw null;
                        }
                     case 369750964:
                        switch (var1.equals(_str_439590(40, -225682183)) ? 1896046726 : 219018156) {
                           case 219018156:
                              break label695;
                           case 1896046726:
                              var2 = -154349957 + 154349996;
                              break label695;
                           default:
                              throw null;
                        }
                     case 542959168:
                        switch (var1.equals(_str_439590(20, 376820372)) ? 1904924737 : 1826822785) {
                           case 1826822785:
                              break label695;
                           case 1904924737:
                              var2 = (221550443 ^ -221550424) + ((221550443 & -221550424) << 1);
                              switch (-160419597) {
                                 case -160419597:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case 543815647:
                        switch (var1.equals(_str_439590(24, -1626034747)) ? -159839045 : 442804698) {
                           case -159839045:
                              var2 = 495838509 ^ 495838522;
                              switch (530268756) {
                                 case 530268756:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case 442804698:
                              break label695;
                           default:
                              throw null;
                        }
                     case 673838758:
                        switch (var1.equals(_str_439590(3, -1870171138)) ? -1532486652 : 539173343) {
                           case -1532486652:
                              var2 = (193910471 ^ -193910469) + ((193910471 & -193910469) << 1);
                              switch (136791936) {
                                 case 136791936:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case 539173343:
                              break label695;
                           default:
                              throw null;
                        }
                     case 679269765:
                        switch (var1.equals(_str_439590(6, -9637824)) ? -2128306481 : -668390871) {
                           case -2128306481:
                              var2 = (186203857 ^ -186203852) + ((186203857 & -186203852) << 1);
                              switch (-953724167) {
                                 case -953724167:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case -668390871:
                              break label695;
                           default:
                              throw null;
                        }
                     case 918231346:
                        switch (var1.equals(_str_439590(28, 70411246)) ? -1439680315 : 625516403) {
                           case -1439680315:
                              var2 = (83620116 ^ -83620089) + ((83620116 & -83620089) << 1);
                              switch (383677114) {
                                 case 383677114:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case 625516403:
                              break label695;
                           default:
                              throw null;
                        }
                     case 1050093825:
                        switch (var1.equals(_str_439590(13, 1123172870)) ? -2032937660 : -695586363) {
                           case -2032937660:
                              var2 = -246055694 + 246055706;
                              switch (1359065359) {
                                 case 1359065359:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case -695586363:
                              break label695;
                           default:
                              throw null;
                        }
                     case 1110522631:
                        switch (var1.equals(_str_439590(4, 855492105)) ? 32398311 : -1870456592) {
                           case -1870456592:
                              break label695;
                           case 32398311:
                              var2 = (217724843 ^ -217724840) + ((217724843 & -217724840) << 1);
                              switch (1966298546) {
                                 case 1966298546:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case 1381778948:
                        switch (var1.equals(_str_439590(35, -340388258)) ? -1533863401 : 1592173180) {
                           case -1533863401:
                              var2 = -203562393 + 203562427;
                              switch (420502626) {
                                 case 420502626:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case 1592173180:
                              break label695;
                           default:
                              throw null;
                        }
                     case 1462953581:
                        switch (var1.equals(_str_439590(21, -1330871752)) ? -215745020 : 1320889625) {
                           case -215745020:
                              var2 = -184691326 + 184691346;
                              switch (-903360585) {
                                 case -903360585:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case 1320889625:
                              break label695;
                           default:
                              throw null;
                        }
                     case 1936261323:
                        switch (var1.equals(_str_439590(30, -1063128631)) ? -1943246968 : 1425237077) {
                           case -1943246968:
                              var2 = -188464114 + 188464143;
                              switch (-1152995249) {
                                 case -1152995249:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case 1425237077:
                              break label695;
                           default:
                              throw null;
                        }
                     case 1937293175:
                        switch (var1.equals(_str_439590(31, 1654105762)) ? 312704216 : -1338107478) {
                           case -1338107478:
                              break label695;
                           case 312704216:
                              var2 = 768739832 ^ 768739814;
                              switch (595297849) {
                                 case 595297849:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case 1939121215:
                        switch (var1.equals(_str_439590(12, 549026154)) ? -550881273 : 916392573) {
                           case -550881273:
                              var2 = (7704696 ^ -7704685) + ((7704696 & -7704685) << 1);
                              switch (-621256602) {
                                 case -621256602:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case 916392573:
                              break label695;
                           default:
                              throw null;
                        }
                     case 1943709060:
                        switch (var1.equals(_str_439590(17, -879748165)) ? -2082372351 : -1433530846) {
                           case -2082372351:
                              var2 = 1690143302 ^ 1690143318;
                              switch (-617368441) {
                                 case -617368441:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case -1433530846:
                              break label695;
                           default:
                              throw null;
                        }
                     case 1946340495:
                        switch (var1.equals(_str_439590(18, 1439077954)) ? 1898040975 : -1586471663) {
                           case -1586471663:
                              break label695;
                           case 1898040975:
                              var2 = (191963761 ^ -191963744) + ((191963761 & -191963744) << 1);
                              switch (-324529720) {
                                 case -324529720:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case 1951458285:
                        switch (var1.equals(_str_439590(22, -756728739)) ? -1132160208 : -963712631) {
                           case -1132160208:
                              var2 = -917061923 ^ -917061944;
                              switch (-620449152) {
                                 case -620449152:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case -963712631:
                              break label695;
                           default:
                              throw null;
                        }
                     case 1952940601:
                        switch (var1.equals(_str_439590(37, -1809561665)) ? 563283232 : 284855186) {
                           case 284855186:
                              break label695;
                           case 563283232:
                              var2 = 1188458080 ^ 1188458052;
                              switch (-1742540322) {
                                 case -1742540322:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case 1954795125:
                        switch (var1.equals(_str_439590(38, 907901065)) ? -678989958 : 1812929327) {
                           case -678989958:
                              var2 = (208618968 ^ -208618931) + ((208618968 & -208618931) << 1);
                              switch (-253089373) {
                                 case -253089373:
                                    break label695;
                                 default:
                                    throw null;
                              }
                           case 1812929327:
                              break label695;
                           default:
                              throw null;
                        }
                     case 2127049741:
                        switch (var1.equals(_str_439590(19, -197177521)) ? 273688462 : 285152888) {
                           case 273688462:
                              var2 = -238050724 + 238050742;
                              switch (-408859226) {
                                 case -408859226:
                                    break;
                                 default:
                                    throw null;
                              }
                           case 285152888:
                              break;
                           default:
                              throw null;
                        }
                  }
                  return switch (var2) {
                     case 0 -> {
                        yield _str_439590(41, 482544818);
                        switch (-722962345) {
                           case -722962345:
                           default:
                              throw null;
                        }
                     }
                     case 1 -> {
                        yield _str_439590(42, -1086761529);
                        switch (-765628374) {
                           case -765628374:
                           default:
                              throw null;
                        }
                     }
                     case 2 -> {
                        yield _str_439590(43, -646810791);
                        switch (1981867154) {
                           case 1981867154:
                           default:
                              throw null;
                        }
                     }
                     case 3 -> {
                        yield _str_439590(44, 2074632382);
                        switch (1388680964) {
                           case 1388680964:
                           default:
                              throw null;
                        }
                     }
                     case 4 -> {
                        yield _str_439590(45, -2048835507);
                        switch (1964043188) {
                           case 1964043188:
                           default:
                              throw null;
                        }
                     }
                     case 5 -> {
                        yield _str_439590(46, 668474059);
                        switch (-1888732694) {
                           case -1888732694:
                           default:
                              throw null;
                        }
                     }
                     case 6 -> {
                        yield _str_439590(47, 1175495638);
                        switch (-2090335811) {
                           case -2090335811:
                           default:
                              throw null;
                        }
                     }
                     case 7 -> {
                        yield _str_439590(48, -532192353);
                        switch (2014165419) {
                           case 2014165419:
                           default:
                              throw null;
                        }
                     }
                     case 8 -> {
                        yield _str_439590(49, 46114201);
                        switch (2020682109) {
                           case 2020682109:
                           default:
                              throw null;
                        }
                     }
                     case 9 -> {
                        yield _str_439590(50, -1393149414);
                        switch (339235820) {
                           case 339235820:
                           default:
                              throw null;
                        }
                     }
                     case 10 -> {
                        yield _str_439590(51, -819098982);
                        switch (2028607292) {
                           case 2028607292:
                           default:
                              throw null;
                        }
                     }
                     case 11, 12 -> {
                        yield _str_439590(52, 1768223974);
                        switch (-423010104) {
                           case -423010104:
                           default:
                              throw null;
                        }
                     }
                     case 13 -> {
                        yield _str_439590(53, -1956821293);
                        switch (741765237) {
                           case 741765237:
                           default:
                              throw null;
                        }
                     }
                     case 14 -> {
                        yield _str_439590(54, 361970196);
                        switch (-1442988905) {
                           case -1442988905:
                           default:
                              throw null;
                        }
                     }
                     case 15 -> {
                        yield _str_439590(55, -1211342944);
                        switch (-1069227781) {
                           case -1069227781:
                           default:
                              throw null;
                        }
                     }
                     case 16 -> {
                        yield _str_439590(56, -704491537);
                        switch (865176809) {
                           case 865176809:
                           default:
                              throw null;
                        }
                     }
                     case 17 -> {
                        yield _str_439590(57, 1887123714);
                        switch (1491234629) {
                           case 1491234629:
                           default:
                              throw null;
                        }
                     }
                     case 18 -> {
                        yield _str_439590(58, -1833873760);
                        switch (752360714) {
                           case 752360714:
                           default:
                              throw null;
                        }
                     }
                     case 19 -> {
                        yield _str_439590(59, 1021990768);
                        switch (1071378001) {
                           case 1071378001:
                           default:
                              throw null;
                        }
                     }
                     case 20 -> {
                        yield _str_439590(60, 1595996402);
                        switch (-2051454225) {
                           case -2051454225:
                           default:
                              throw null;
                        }
                     }
                     case 21 -> {
                        yield _str_439590(61, -115809712);
                        switch (563685731) {
                           case 563685731:
                           default:
                              throw null;
                        }
                     }
                     case 22 -> {
                        yield _str_439590(62, 458275564);
                        switch (290584937) {
                           case 290584937:
                           default:
                              throw null;
                        }
                     }
                     case 23 -> {
                        yield _str_439590(63, -1517912568);
                        switch (198898606) {
                           case 198898606:
                           default:
                              throw null;
                        }
                     }
                     case 24 -> {
                        yield _str_439590(64, -939579235);
                        switch (2012533605) {
                           case 2012533605:
                           default:
                              throw null;
                        }
                     }
                     case 25 -> {
                        yield _str_439590(65, 1714828940);
                        switch (1617315741) {
                           case 1617315741:
                           default:
                              throw null;
                        }
                     }
                     case 26 -> {
                        yield _str_439590(66, -2140278025);
                        switch (1971202806) {
                           case 1971202806:
                           default:
                              throw null;
                        }
                     }
                     case 27 -> {
                        yield _str_439590(67, 581236260);
                        switch (-1352090273) {
                           case -1352090273:
                           default:
                              throw null;
                        }
                     }
                     case 28 -> {
                        yield _str_439590(68, 1285380127);
                        switch (766596502) {
                           case 766596502:
                           default:
                              throw null;
                        }
                     }
                     case 29 -> {
                        yield _str_439590(69, -288117445);
                        switch (-2014740788) {
                           case -2014740788:
                           default:
                              throw null;
                        }
                     }
                     case 30 -> {
                        yield _str_439590(70, 151785672);
                        switch (1621071806) {
                           case 1621071806:
                           default:
                              throw null;
                        }
                     }
                     case 31 -> {
                        yield _str_439590(71, -1421697457);
                        switch (1506040447) {
                           case 1506040447:
                           default:
                              throw null;
                        }
                     }
                     case 32 -> {
                        yield _str_439590(72, 901475462);
                        switch (-1963253031) {
                           case -1963253031:
                           default:
                              throw null;
                        }
                     }
                     case 33 -> {
                        yield _str_439590(73, 1475476578);
                        switch (389510934) {
                           case 389510934:
                           default:
                              throw null;
                        }
                     }
                     case 34 -> {
                        yield _str_439590(74, -165036956);
                        switch (462679343) {
                           case 462679343:
                           default:
                              throw null;
                        }
                     }
                     case 35 -> {
                        yield _str_439590(75, 274742788);
                        switch (-1152778495) {
                           case -1152778495:
                           default:
                              throw null;
                        }
                     }
                     case 36 -> {
                        yield _str_439590(76, -1302770570);
                        switch (-1962569155) {
                           case -1962569155:
                           default:
                              throw null;
                        }
                     }
                     case 37 -> {
                        yield _str_439590(77, -594540008);
                        switch (1855299206) {
                           case 1855299206:
                           default:
                              throw null;
                        }
                     }
                     case 38 -> {
                        yield _str_439590(78, 2127029225);
                        switch (1946329836) {
                           case 1946329836:
                           default:
                              throw null;
                        }
                     }
                     case 39 -> {
                        yield _str_439590(79, -1723933623);
                        switch (1355317856) {
                           case 1355317856:
                           default:
                              throw null;
                        }
                     }
                     default -> var0.namespace();
                  };
               case 1524885805:
                  throw new IllegalArgumentException(_str_439590(0, 1243710823));
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static NamespacedKey _native_api_16(Plugin var0, String var1) {
      switch ((3117 * 3118 & 1) != 0 ? 1653063058 : 110634966) {
         case 110634966:
            return new NamespacedKey(_jvm_bridge_20(var0), _jvm_bridge_21(var1));
         case 1653063058:
            throw null;
         default:
            throw null;
      }
   }

   private static String _native_api_17(String var0) {
      switch ((552 * 553 & 1) != 0 ? -1257587584 : -402477919) {
         case -1257587584:
            throw null;
         case -402477919:
            switch (var0 == null ? 1398914717 : 1348231447) {
               case 1348231447:
                  return var0.toLowerCase(Locale.ROOT);
               case 1398914717:
                  throw new IllegalArgumentException(
                     new String(
                        new char[]{
                           (char)(5862 ^ 5805),
                           (char)(7546 ^ 7455),
                           (char)('\uebc6' ^ '\uebbf'),
                           (char)(13425 ^ 13393),
                           (char)('\uec8d' ^ '\uecee'),
                           (char)(15144 ^ 15177),
                           (char)('脞' ^ '腰'),
                           (char)(10851 ^ 10765),
                           (char)(6341 ^ 6314),
                           (char)(6352 ^ 6308),
                           (char)(23949 ^ 23981),
                           (char)(6221 ^ 6191),
                           (char)('껈' ^ '꺭'),
                           (char)('\ua63c' ^ 'ꘜ'),
                           (char)('쉤' ^ '숊'),
                           (char)(27561 ^ 27612),
                           (char)('\ue623' ^ '\ue64f'),
                           (char)('귀' ^ '궬')
                        }
                     )
                  );
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static NamespacedKey _native_api_18(String var0, String var1) {
      switch ((336 * 337 & 1) != 0 ? -1118959939 : 1597428131) {
         case -1118959939:
            throw null;
         case 1597428131:
            return new NamespacedKey(var0, var1);
         default:
            throw null;
      }
   }

   private static void _native_clinit_19() {
      _c_ccd333 = new String[86];
      _b_c21875 = new byte[86][];
      _str_chunk_0();
      _str_chunk_1();
      _str_chunk_2();
      _str_chunk_3();
      _str_chunk_4();
      _str_chunk_5();
      _sec_d895d6();
   }

   private static String _jvm_bridge_20(Plugin var0) {
      return namespace(var0);
   }

   private static String _jvm_bridge_21(String var0) {
      return normalizeKey(var0);
   }
}
