package t.me.bruhstudio.bruhfunmenu.factory;

import dev.by1337.core.util.text.MessageFormatter;
import java.nio.charset.StandardCharsets;

public class InvalidMenuConfigException extends RuntimeException {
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
   private static String[] _c_662641;
   private static byte[][] _b_cc50a1;

   public InvalidMenuConfigException(String var1) {
      super(var1);
   }

   public InvalidMenuConfigException() {
   }

   public InvalidMenuConfigException(String var1, Throwable var2) {
      super(var1, var2);
   }

   public InvalidMenuConfigException(String var1, Object... var2) {
      super(
         var2 != null && var2.length != 0 ? MessageFormatter.apply(var1, var2) : var1,
         var2 != null && var2.length != 0 && var2[var2.length - 1] instanceof Throwable var3 ? var3 : null
      );
   }

   private static void _sec_facd5c() {
   }

   static {
      _native_clinit_5();
   }

   private static String _str_e85c47(int var0, int var1) {
      String var2 = _c_662641[var0];
      switch (var2 != null ? 1000337304 : 26395206) {
         case 26395206:
            byte[] var3 = _b_cc50a1[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -31,
               -111,
               -111,
               -108,
               23,
               26,
               -42,
               -99,
               13,
               22,
               -53,
               -9,
               -60,
               -88,
               -8,
               -91,
               117,
               97,
               43,
               81,
               54,
               107,
               -42,
               13,
               -74,
               53,
               -87,
               22,
               92,
               75,
               -5,
               -79
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -590761085 : -1222706157) {
                  case -1222706157:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_662641[var0] = var7;
                     return var7;
                  case -590761085:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-510058631) {
                        case -510058631:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case 1000337304:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_cc50a1[0] = new byte[]{-47, -37, 109, -65, 100, 69, 33, -70, 114, 7, 58, -35, -82, -13};
      _b_cc50a1[1] = new byte[]{-99, 116, 72, 45, 115, -5, 91, 36, 113, -26, 3, 64, -92, 69, 33, 12, 71, -125, -25, -24, 72, -102, 9, -72};
      _b_cc50a1[2] = new byte[]{-23, -11, 22, -109, 92, 108, 71, -104, 88};
      _b_cc50a1[3] = new byte[]{-98, -40, -56, 101, 39, 94, -116};
      _b_cc50a1[4] = new byte[]{-85, -100, -70, -61, 73};
      _b_cc50a1[5] = new byte[]{-128, -18, 117, -91, 118, 100};
   }

   private static void _native_clinit_5() {
      _c_662641 = new String[6];
      _b_cc50a1 = new byte[6][];
      _str_chunk_0();
      _sec_facd5c();
   }
}
