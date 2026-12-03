package t.me.bruhstudio.bruhfunmenu.util;

import java.nio.charset.StandardCharsets;
import java.util.Objects;
import java.util.function.Consumer;

public class StringWatcher {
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
   private String str;
   private final Consumer<String> onChange;
   private static String[] _c_71c079;
   private static byte[][] _b_bc6e43;

   public StringWatcher(String var1, Consumer<String> var2) {
      this.str = var1;
      this.onChange = var2;
   }

   public String data() {
      return this._native_api_7();
   }

   public void setData(String var1) {
      this._native_api_8(var1);
   }

   private static void _sec_b4a482() {
   }

   static {
      _native_clinit_9();
   }

   private static String _str_d2c380(int var0, int var1) {
      String var2 = _c_71c079[var0];
      switch (var2 != null ? 55109284 : 1391163974) {
         case 55109284:
            return var2;
         case 1391163974:
            byte[] var3 = _b_bc6e43[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -26,
               5,
               -111,
               103,
               -52,
               -86,
               -81,
               17,
               33,
               86,
               55,
               -77,
               3,
               108,
               41,
               111,
               -82,
               67,
               47,
               123,
               -63,
               -122,
               87,
               -24,
               -40,
               -102,
               -100,
               -76,
               -73,
               60,
               33,
               -120
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 533024061 : 978063171) {
                  case 533024061:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-296607344) {
                        case -296607344:
                           continue;
                        default:
                           throw null;
                     }
                  case 978063171:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_71c079[var0] = var7;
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
      _b_bc6e43[0] = new byte[]{-78, 28, -97, 23, -37, -90, -86, 109, 58, 20, 52, -62, 13, 100};
      _b_bc6e43[1] = new byte[]{119, -111, -70, -123, 69, 58, -48, -13, -80, -41, 13, 95, -114, -16, 2, -99, 113, -48, 17, -103, 82, 6, 122, 6};
      _b_bc6e43[2] = new byte[]{-81, -11, -27, 59, -58, 72, -51, 79, 53};
      _b_bc6e43[3] = new byte[]{42, -125, 59, -51, 79, 33, 6};
      _b_bc6e43[4] = new byte[]{44, -51, 71, 107, 18};
      _b_bc6e43[5] = new byte[]{30, 23, -101, 13, 52, -71};
   }

   private String _native_api_7() {
      switch ((3925 * 3926 & 1) != 0 ? -1387469999 : -1934729598) {
         case -1934729598:
            return this.str;
         case -1387469999:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_8(String var1) {
      switch ((7613 * 7614 & 1) != 0 ? 1056348116 : -461327791) {
         case -461327791:
            switch (!Objects.equals(var1, this.str) ? -1982191585 : -834815667) {
               case -1982191585:
                  this.onChange.accept(this.str = var1);
               case -834815667:
                  return;
               default:
                  throw null;
            }
         case 1056348116:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_clinit_9() {
      _c_71c079 = new String[6];
      _b_bc6e43 = new byte[6][];
      _str_chunk_0();
      _sec_b4a482();
   }
}
