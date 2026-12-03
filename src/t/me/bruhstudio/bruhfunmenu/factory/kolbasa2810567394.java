package t.me.bruhstudio.bruhfunmenu.factory;

import dev.by1337.yaml.YamlMap;
import dev.by1337.yaml.YamlValue;
import dev.by1337.yaml.codec.DataResult;
import dev.by1337.yaml.codec.YamlCodec;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.stream.Stream;
import t.me.bruhstudio.bruhfunmenu.loader.MenuLoader;
import t.me.bruhstudio.bruhfunmenu.yaml.BoostedYamlMaps;

public class kolbasa2810567394 {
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
   private static String[] _c_856afa;
   private static byte[][] _b_66512b;

   public static String kolbasa6053298741(File var0, MenuLoader var1) throws InvalidMenuConfigException {
      switch ((5052 * 5053 & 1) != 0 ? -48292674 : 1510152528) {
         case -48292674:
            throw null;
         case 1510152528:
            return _jvm_bridge_11(var0, var1, new HashSet());
         default:
            throw null;
      }
   }

   private static String kolbasa2680431759(File var0, MenuLoader var1, Set<File> var2) throws InvalidMenuConfigException {
      if ((3734 * 3735 & 1) != 0) {
         throw null;
      } else if (var2.contains(var0)) {
         return "";
      } else {
         try {
            String var18;
            try (Stream var3 = Files.lines(var0.toPath())) {
               StringBuilder var4 = new StringBuilder();
               Iterator var5 = var3.iterator();

               while (var5.hasNext()) {
                  var18 = (String)var5.next();
                  if (!var18.startsWith(_str_de6e94(0, 798657459))) {
                     if (!var18.trim().startsWith(_str_de6e94(1, -1313949535))) {
                        var4.append(var18).append((char)(588413417 ^ 588413411));
                     } else {
                        StringBuilder var7 = new StringBuilder(var18);
                        int var8 = var18.contains(_str_de6e94(2, 334788872));

                        while (var5.hasNext() && var8 == 0) {
                           var18 = (String)var5.next();
                           var7.append(var18);
                           if (var18.contains(_str_de6e94(2, 334788872))) {
                              var8 = (195756693 ^ -195756692) + ((195756693 & -195756692) << 1);
                              break;
                           }
                        }

                        if (var8 == 0) {
                           String var19 = _str_de6e94(3, -180496214);
                           Object[] var20 = new Object[-135321939 + 135321940];
                           var20[(106204962 ^ -106204962) + ((106204962 & -106204962) << 1)] = var7.toString()
                              .replace(_str_de6e94(4, 1464332192), _str_de6e94(5, 949000927));
                           throw new InvalidMenuConfigException(var19, var20);
                        }

                        try {
                           YamlMap var9 = _jvm_bridge_12(var7.toString());
                           List var10 = (List)_jvm_bridge_14(_jvm_bridge_13(var9, _str_de6e94(6, -1697180985)), YamlCodec.STRINGS).getOrThrow();

                           for (File var12 : _jvm_bridge_15(var0, var1, var10)) {
                              var4.append(_jvm_bridge_16(var12, var1, var2));
                           }
                        } catch (Throwable var14) {
                           String var10002 = _str_de6e94(7, 2082408399);
                           Object[] var10003 = new Object[(247292726 ^ -247292724) + ((247292726 & -247292724) << 1)];
                           var10003[(231901390 ^ -231901390) + ((231901390 & -231901390) << 1)] = var7.toString()
                              .replace(_str_de6e94(4, 1464332192), _str_de6e94(5, 949000927));
                           var10003[-252891477 + 252891478] = var14;
                           throw new InvalidMenuConfigException(var10002, var10003);
                        }
                     }
                  }
               }

               var18 = var4.toString();
            }

            return var18;
         } catch (IOException var16) {
            throw new RuntimeException(var16);
         }
      }
   }

   private static void _sec_20975a() {
   }

   static {
      _native_clinit_17();
   }

   private static String _str_de6e94(int var0, int var1) {
      String var2 = _c_856afa[var0];
      switch (var2 != null ? -1332957556 : 767661005) {
         case -1332957556:
            return var2;
         case 767661005:
            byte[] var3 = _b_66512b[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               27, -25, 2, 71, 80, -114, -11, -6, -41, 38, 41, -128, 33, -6, -9, 79, -83, -77, -89, 94, 24, -105, 118, 54, -90, 56, 21, -95, -49, 8, -44, 68
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 671113124 : -791393302) {
                  case -791393302:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_856afa[var0] = var7;
                     return var7;
                  case 671113124:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-1488460205) {
                        case -1488460205:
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
      _b_66512b[0] = new byte[]{-117};
      _b_66512b[1] = new byte[]{-45, 49, -49, -102, -124, 82, 62, 113};
      _b_66512b[2] = new byte[]{78};
      _b_66512b[3] = new byte[]{
         97,
         -115,
         31,
         99,
         126,
         -122,
         120,
         -33,
         -60,
         46,
         -81,
         -91,
         62,
         2,
         26,
         4,
         -41,
         -38,
         74,
         22,
         98,
         -1,
         -102,
         67,
         -35,
         99,
         -8,
         -30,
         -75,
         101,
         57,
         12,
         97,
         -127,
         31,
         -37,
         -108,
         53,
         -92,
         122,
         25,
         -101,
         46,
         85,
         91,
         -97,
         26,
         4,
         39,
         -69,
         36,
         123,
         15,
         111,
         -101,
         126,
         -36,
         85,
         8,
         -124,
         -44,
         1,
         98,
         97,
         10,
         31,
         -17,
         5,
         42,
         -26,
         24,
         -75,
         -84,
         126,
         -59,
         -2,
         90,
         -96,
         -28,
         -102,
         -42,
         -23,
         74,
         21,
         -110,
         -98,
         -52,
         18,
         -114,
         48,
         -106,
         116,
         -76,
         95,
         -55,
         97,
         14,
         -18,
         -65,
         98,
         68,
         -121,
         79,
         -33,
         -59,
         47,
         -106,
         -91,
         59,
         -14,
         113,
         -102,
         32,
         16,
         -25,
         -116
      };
      _b_66512b[4] = new byte[]{-79};
      _b_66512b[5] = new byte[]{-104, 19};
      _b_66512b[6] = new byte[]{-75, -101, -74, -79, -30, -8, 71};
   }

   private static void _str_chunk_1() {
      _b_66512b[7] = new byte[]{
         4,
         82,
         61,
         -22,
         27,
         89,
         90,
         86,
         -95,
         -15,
         -115,
         44,
         91,
         -35,
         56,
         -115,
         -78,
         5,
         104,
         -97,
         7,
         32,
         -72,
         -54,
         -72,
         -68,
         -38,
         107,
         -48,
         -70,
         27,
         -123,
         4,
         94,
         61,
         82,
         -15,
         -22,
         -122,
         -13,
         124,
         68,
         12,
         -36,
         63,
         114,
         -56,
         -29,
         -41,
         100,
         11,
         -14,
         105,
         -80,
         -71,
         -11,
         -72,
         -65,
         -38,
         99,
         -47,
         -120,
         27,
         -128,
         5,
         98,
         -51,
         -117,
         79,
         50,
         -54,
         86,
         -91,
         -15,
         -120,
         -36,
         62,
         64,
         56,
         -122,
         66,
         100,
         7,
         -14,
         105,
         64,
         -46,
         -101,
         -22,
         -18,
         -115,
         13,
         -72,
         -33,
         112,
         -24,
         106,
         49,
         -100,
         -22,
         19,
         -87,
         58,
         51,
         -56,
         -110,
         -26,
         66,
         -50,
         45,
         87,
         -30,
         -30,
         100,
         6,
         -14,
         103,
         64,
         -44,
         -102,
         -39,
         -17,
         -79,
         13,
         -72,
         -33,
         124,
         -24,
         108,
         49,
         -99,
         -21,
         33,
         89,
         88,
         86,
         -88,
         -16,
         -76,
         45,
         98,
         -45,
         -56,
         -29,
         -16,
         101,
         51,
         2,
         6,
         18,
         -71,
         -12,
         -72,
         -72,
         -38,
         96,
         -48,
         -79,
         -21,
         -24,
         108,
         49,
         -100,
         -21,
         32,
         89,
         84,
         86,
         -93,
         -16,
         -70,
         44,
         89,
         44,
         107,
         -29,
         -41,
         101,
         58,
         -14,
         98,
         -80,
         -72,
         -50,
         -71,
         -127,
         -37,
         93,
         -48,
         -77,
         27,
         -120,
         5,
         98,
         61,
         82,
         -15,
         -22,
         -122,
         -13,
         124,
         68,
         12,
         -36,
         -75,
         -96,
         -41,
         29,
         66,
         101,
         58,
         -14,
         105,
         -80,
         -72,
         -51,
         -72,
         -67,
         -38,
         99,
         32,
         -34,
         68,
         24,
         4,
         95,
         -52,
         -69,
         79,
         55,
         59,
         1,
         -56,
         -103,
         -25,
         126,
         62,
         77,
         56,
         -120,
         66,
         -109,
         -61,
         95,
         -16
      };
      _b_66512b[8] = new byte[]{33, 67, 68, -4, 41, 63, -72, 77, -94, -39, 98, 58, 65, 79};
      _b_66512b[9] = new byte[]{-32, 1, 28, -114, -77, 108, -65, 51, 44, -43, 38, 71, -58, 20, -23, -106, 24, 82, -84, -105, -31, 101, 110, -13};
      _b_66512b[10] = new byte[]{69, -41, -64, 51, 77, -84, 33, -116, -44};
      _b_66512b[11] = new byte[]{-5, 60, -97, -63, -1, 88, 107};
   }

   private static void _str_chunk_2() {
      _b_66512b[12] = new byte[]{-100, -1, 98, 99, -61};
      _b_66512b[13] = new byte[]{85, -69, 58, 8, 30, -45};
   }

   private static String _jvm_bridge_11(File var0, MenuLoader var1, Set var2) {
      return kolbasa2680431759(var0, var1, var2);
   }

   private static YamlMap _jvm_bridge_12(String var0) {
      return BoostedYamlMaps.parse(var0);
   }

   private static YamlValue _jvm_bridge_13(YamlMap var0, String var1) {
      return var0.get(var1);
   }

   private static DataResult _jvm_bridge_14(YamlValue var0, YamlCodec var1) {
      return var0.decode(var1);
   }

   private static List _jvm_bridge_15(File var0, MenuLoader var1, List var2) {
      return kolbasa8537946120.kolbasa2815934670(var0, var1, var2);
   }

   private static String _jvm_bridge_16(File var0, MenuLoader var1, Set var2) {
      return kolbasa2680431759(var0, var1, var2);
   }

   private static void _native_clinit_17() {
      _c_856afa = new String[14];
      _b_66512b = new byte[14][];
      _str_chunk_0();
      _str_chunk_1();
      _str_chunk_2();
      _sec_20975a();
   }
}
