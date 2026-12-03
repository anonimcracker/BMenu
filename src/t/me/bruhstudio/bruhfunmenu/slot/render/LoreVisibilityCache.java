package t.me.bruhstudio.bruhfunmenu.slot.render;

import dev.by1337.core.util.text.minimessage.MiniMessage;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.TextComponent;

final class LoreVisibilityCache {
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
   private static final int LIMIT = 1024;
   private static final int MAX_TEXT_LENGTH = 4096;
   private static final Map<String, Boolean> CACHE = new LinkedHashMap<String, Boolean>(256, 0.75F, true) {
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
      private static String[] _c_8bf459;
      private static byte[][] _b_ce9e2d;

      @Override
      protected boolean removeEldestEntry(Entry<String, Boolean> var1) {
         return this._native_api_8(var1);
      }

      private static void _sec_7277af() {
      }

      static {
         _native_clinit_9();
      }

      private static String _str_eb5534(int var0, int var1) {
         String var2 = _c_8bf459[var0];
         switch (var2 != null ? 1206105981 : -7900080) {
            case -7900080:
               byte[] var3 = _b_ce9e2d[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  30,
                  -34,
                  -10,
                  -79,
                  -91,
                  94,
                  118,
                  -49,
                  -120,
                  -85,
                  -19,
                  -83,
                  -125,
                  -118,
                  -125,
                  107,
                  -76,
                  99,
                  43,
                  47,
                  102,
                  -87,
                  -24,
                  124,
                  -115,
                  -94,
                  46,
                  -118,
                  66,
                  31,
                  -39,
                  -15
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? -2007968711 : -1196920610) {
                     case -2007968711:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (-1552411070) {
                           case -1552411070:
                              continue;
                           default:
                              throw null;
                        }
                     case -1196920610:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_8bf459[var0] = var7;
                        return var7;
                     default:
                        throw null;
                  }
               }
            case 1206105981:
               return var2;
            default:
               throw null;
         }
      }

      private static void _str_chunk_0() {
         _b_ce9e2d[0] = new byte[]{61, 126, 20, -10, -59, -21, -97, -124, -28, 80, 2, -21, -6, 59};
         _b_ce9e2d[1] = new byte[]{6, 104, 48, 100, -91, -20, -28, 26, -112, 8, 58, 118, -121, 52, 69, -82, -30, -46, -8, -6, 124, 11, 40, -91};
         _b_ce9e2d[2] = new byte[]{64, -72, 104, -38, -72, 42, -2, -90, -117};
         _b_ce9e2d[3] = new byte[]{64, 14, -79, 44, -76, -125, 50};
         _b_ce9e2d[4] = new byte[]{-103, 56, -52, -118, 54};
         _b_ce9e2d[5] = new byte[]{-101, -101, 19, -20, 32, 26};
      }

      private boolean _native_api_8(Entry<String, Boolean> var1) {
         switch ((1560 * 1561 & 1) != 0 ? -1641146519 : 423079030) {
            case -1641146519:
               throw null;
            case 423079030:
               return ((switch (_jvm_bridge_10(this) > -246862622 + 246863646 ? 1497218892 : 452295952) {
                  case 452295952 -> 247810989 ^ 247810989;
                  case 1497218892 -> {
                     yield (30243336 ^ -30243335) + ((30243336 & -30243335) << 1);
                     switch (1174100999) {
                        case 1174100999:
                        default:
                           throw null;
                     }
                  }
                  default -> throw null;
               }) != 0);
            default:
               throw null;
         }
      }

      private static void _native_clinit_9() {
         _c_8bf459 = new String[6];
         _b_ce9e2d = new byte[6][];
         _str_chunk_0();
         _sec_7277af();
      }

      private static int _jvm_bridge_10(LinkedHashMap var0) {
         return var0.size();
      }
   };
   private static String[] _c_e92c86 = new String[6];
   private static byte[][] _b_ce2c4f = new byte[6][];

   private LoreVisibilityCache() {
   }

   static boolean isEmpty(String var0) {
      return _native_api_13(var0);
   }

   private static boolean hasVisibleText(Component var0) {
      return _native_api_14(var0);
   }

   static {
      _str_chunk_0();
      _sec_1a9ddf();
   }

   private static void _sec_1a9ddf() {
   }

   private static Map _f_d65a42() {
      return CACHE;
   }

   private static Map _f_9dd871() {
      return CACHE;
   }

   private static Map _f_c68ef2() {
      return CACHE;
   }

   private static Map _f_e34fc7() {
      return CACHE;
   }

   private static String _str_f901a2(int var0, int var1) {
      String var2 = _c_e92c86[var0];
      switch (var2 != null ? 2062015484 : 286855368) {
         case 286855368:
            byte[] var3 = _b_ce2c4f[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -23,
               -89,
               83,
               29,
               16,
               -29,
               20,
               73,
               -76,
               -61,
               28,
               28,
               -111,
               -35,
               49,
               -128,
               -65,
               31,
               -23,
               -72,
               76,
               -52,
               -77,
               4,
               25,
               0,
               -98,
               -76,
               -121,
               26,
               -78,
               -49
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -1060355674 : -1234167832) {
                  case -1234167832:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_e92c86[var0] = var7;
                     return var7;
                  case -1060355674:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (1340119936) {
                        case 1340119936:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case 2062015484:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_ce2c4f[0] = new byte[]{-76, 123, 9, 108, 14, 42, 69, 52, -90, 68, 75, 108, -106, 16};
      _b_ce2c4f[1] = new byte[]{120, 101, 43, -2, -103, 37, 56, -86, 37, 20, 117, -15, 28, 23, 73, 115, 96, -38, -124, 91, -33, 26, -51, -21};
      _b_ce2c4f[2] = new byte[]{-106, 103, 115, 64, 44, 49, 34, 22, -106};
      _b_ce2c4f[3] = new byte[]{-34, 16, -83, -74, 104, 89, -23};
      _b_ce2c4f[4] = new byte[]{-18, -118, -47, 16, 3};
      _b_ce2c4f[5] = new byte[]{-119, 42, 14, 118, 112, 111};
   }

   private static boolean _native_api_13(String var0) {
      if ((8067 * 8068 & 1) != 0) {
         throw null;
      } else if (var0.length() <= -253673764 + 253677860
         && !var0.contains(
            new String(
               new char[]{
                  (char)(13192 ^ 13236),
                  (char)('빲' ^ '븑'),
                  (char)(7827 ^ 7926),
                  (char)('\ua8c7' ^ 'ꢩ'),
                  (char)(23373 ^ 23353),
                  (char)(5032 ^ 5069),
                  (char)('\ue5bf' ^ '\ue5cd'),
                  (char)(31478 ^ 31432)
               }
            )
         )
         && !var0.contains(
            new String(
               new char[]{
                  (char)('싶' ^ '싊'),
                  (char)(22419 ^ 22503),
                  (char)('ꇖ' ^ 'ꆿ'),
                  (char)(13847 ^ 13923),
                  (char)(6896 ^ 6812),
                  (char)('諾' ^ '誛'),
                  (char)(17029 ^ 17114),
                  (char)('롷' ^ '렔'),
                  (char)(24328 ^ 24429),
                  (char)(16021 ^ 16123),
                  (char)(7918 ^ 7834),
                  (char)(23846 ^ 23875),
                  (char)('\ue66a' ^ '\ue618'),
                  (char)(32389 ^ 32443)
               }
            )
         )
         && !var0.contains(
            new String(
               new char[]{
                  (char)('ꓭ' ^ 'ꓑ'),
                  (char)(4631 ^ 4728),
                  (char)('뺇' ^ '뻡'),
                  (char)(9037 ^ 9003),
                  (char)(16075 ^ 16020),
                  (char)('遟' ^ '逫'),
                  (char)(13144 ^ 13105),
                  (char)('閸' ^ '闌'),
                  (char)(19755 ^ 19783),
                  (char)('꾫' ^ '꿎'),
                  (char)(30879 ^ 30881)
               }
            )
         )) {
         synchronized (_jvm_bridge_15()) {
            Boolean var2 = (Boolean)_jvm_bridge_16().get(var0);
            if (var2 != null) {
               return var2;
            }
         }

         int var1 = !_jvm_bridge_18(_jvm_bridge_17(var0)) ? -186443148 + 186443149 : 219650869 ^ 219650869;
         synchronized (_jvm_bridge_19()) {
            _jvm_bridge_20().put(var0, Boolean.valueOf((boolean)var1));
            return (boolean)var1;
         }
      } else {
         return ((!_jvm_bridge_22(_jvm_bridge_21(var0)) ? 1620753801 ^ 1620753800 : -137454852 + 137454852) != 0);
      }
   }

   private static boolean _native_api_14(Component var0) {
      switch ((1045 * 1046 & 1) != 0 ? -1018984273 : 148357899) {
         case -1018984273:
            throw null;
         case 148357899:
            switch (var0 instanceof TextComponent ? -221513190 : -169539616) {
               case -221513190:
                  TextComponent var1 = (TextComponent)var0;
                  switch (!var1.content().isBlank() ? -71632146 : -1550511082) {
                     case -1550511082:
                        break;
                     case -71632146:
                        return ((420757900 ^ 420757901) != 0);
                     default:
                        throw null;
                  }
               case -169539616:
                  Iterator var2 = var0.children().iterator();

                  while (true) {
                     switch (var2.hasNext() ? -299751395 : 1713649492) {
                        case -299751395:
                           Component var3 = (Component)var2.next();
                           switch (_jvm_bridge_23(var3) ? 1331071816 : -126572133) {
                              case -126572133:
                                 switch (-631593806) {
                                    case -631593806:
                                       continue;
                                    default:
                                       throw null;
                                 }
                              case 1331071816:
                                 return ((-159559708 + 159559709) != 0);
                              default:
                                 throw null;
                           }
                        case 1713649492:
                           return ((1602364564 ^ 1602364564) != 0);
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

   private static Map _jvm_bridge_15() {
      return _f_d65a42();
   }

   private static Map _jvm_bridge_16() {
      return _f_9dd871();
   }

   private static Component _jvm_bridge_17(String var0) {
      return MiniMessage.deserialize(var0);
   }

   private static boolean _jvm_bridge_18(Component var0) {
      return hasVisibleText(var0);
   }

   private static Map _jvm_bridge_19() {
      return _f_c68ef2();
   }

   private static Map _jvm_bridge_20() {
      return _f_e34fc7();
   }

   private static Component _jvm_bridge_21(String var0) {
      return MiniMessage.deserialize(var0);
   }

   private static boolean _jvm_bridge_22(Component var0) {
      return hasVisibleText(var0);
   }

   private static boolean _jvm_bridge_23(Component var0) {
      return hasVisibleText(var0);
   }
}
