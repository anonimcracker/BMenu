package t.me.bruhstudio.bruhfunmenu.yaml.dfu;

import dev.by1337.yaml.YamlValue;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.function.Function;

public class kolbasa8702159346 {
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
   public static final Function<YamlValue, YamlValue> kolbasa0682514397 = new KeyRenamer(
      Map.of(_str_b6c0b0(0, 1052275693), _str_b6c0b0(1, -1601188334), _str_b6c0b0(2, 47706929), _str_b6c0b0(3, -467705163))
   );
   private static String[] _c_4e06a8 = new String[10];
   private static byte[][] _b_5dcba3 = new byte[10][];

   static {
      _str_chunk_0();
      _sec_af6239();
   }

   private static void _sec_af6239() {
   }

   private static String _str_b6c0b0(int var0, int var1) {
      String var2 = _c_4e06a8[var0];
      switch (var2 != null ? -1069881260 : 1341984759) {
         case -1069881260:
            return var2;
         case 1341984759:
            byte[] var3 = _b_5dcba3[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -100,
               85,
               15,
               56,
               -128,
               127,
               -38,
               -80,
               115,
               -86,
               -24,
               -89,
               59,
               -93,
               10,
               13,
               -85,
               -53,
               3,
               -88,
               29,
               -86,
               -56,
               19,
               66,
               -108,
               29,
               19,
               -17,
               80,
               12,
               -33
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 1479897477 : 2009977186) {
                  case 1479897477:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-1845100254) {
                        case -1845100254:
                           continue;
                        default:
                           throw null;
                     }
                  case 2009977186:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_4e06a8[var0] = var7;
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
      _b_5dcba3[0] = new byte[]{18, 73, -38, 107, 12, 98, 6, -3};
      _b_5dcba3[1] = new byte[]{-22, -12};
      _b_5dcba3[2] = new byte[]{-55, -61, -74, 67, -18, -17, 98, -33, 47, 56, 81, -63, 121};
      _b_5dcba3[3] = new byte[]{76, 91, 99, -71};
      _b_5dcba3[4] = new byte[]{37, 50, 14, 27, 122, 13, -48, -97, -123, -106, -28, -123, -40, -43};
      _b_5dcba3[5] = new byte[]{-41, -50, -42, 120, -45, -32, 87, -16, 56, 36, 32, -23, 108, 48, -45, 93, -82, 87, -49, -24, 84, 37, 23, 95};
      _b_5dcba3[6] = new byte[]{106, -12, -119, -58, 53, -52, 74, 76, -40};
      _b_5dcba3[7] = new byte[]{-91, 63, 86, 48, -10, 24, -128};
      _b_5dcba3[8] = new byte[]{44, -39, 111, -106, 36};
      _b_5dcba3[9] = new byte[]{85, 65, 48, -31, 73, 106};
   }
}
