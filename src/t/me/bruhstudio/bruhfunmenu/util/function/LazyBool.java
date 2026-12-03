package t.me.bruhstudio.bruhfunmenu.util.function;

import java.nio.charset.StandardCharsets;
import java.util.function.BooleanSupplier;

public class LazyBool implements BooleanSupplier {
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
   private final BooleanSupplier supplier;
   private boolean has;
   private boolean value;
   private static String[] _c_fd8677;
   private static byte[][] _b_1ec05a;

   public LazyBool(BooleanSupplier var1) {
      this.supplier = var1;
   }

   public boolean get() {
      return this._native_api_9();
   }

   @Override
   public boolean getAsBoolean() {
      return this._native_api_10();
   }

   private static void _sec_9a741d() {
   }

   static {
      _native_clinit_11();
   }

   private static String _str_d03a83(int var0, int var1) {
      String var2 = _c_fd8677[var0];
      switch (var2 != null ? -576669451 : -164200644) {
         case -576669451:
            return var2;
         case -164200644:
            byte[] var3 = _b_1ec05a[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               70, -45, -16, 82, -94, -113, 46, -74, -69, -82, 37, -31, -9, -45, 80, -99, 64, -52, 104, -29, 79, -126, 4, -74, -4, -42, 84, 5, 9, -55, 23, -27
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 1880777517 : -874463592) {
                  case -874463592:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_fd8677[var0] = var7;
                     return var7;
                  case 1880777517:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (1872656133) {
                        case 1872656133:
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
      _b_1ec05a[0] = new byte[]{-126, -75, 85, 75, 37, -4, -128, -93, 48, -109, -115, -7, 105, -92};
      _b_1ec05a[1] = new byte[]{14, 46, 115, -39, -14, 118, -7, 61, -13, 70, -73, 100, -93, 38, -45, 6, 70, 54, -2, 104, 5, 107, -127, 49};
      _b_1ec05a[2] = new byte[]{-41, 77, 45, 103, 112, 3, -27, -127, 119};
      _b_1ec05a[3] = new byte[]{88, -102, -4, -111, -13, -53, 33};
      _b_1ec05a[4] = new byte[]{6, 97, -113, 55, -10};
      _b_1ec05a[5] = new byte[]{-108, -52, 81, 81, 112, -111};
   }

   private boolean _native_api_9() {
      switch ((2586 * 2587 & 1) != 0 ? -979199601 : -980101772) {
         case -980101772:
            switch (this.has ? 1143802442 : 1703829562) {
               case 1143802442:
                  return this.value;
               case 1703829562:
                  this.has = ((-63123187 + 63123188) != 0);
                  return this.value = this.supplier.getAsBoolean();
               default:
                  throw null;
            }
         case -979199601:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_10() {
      switch ((1503 * 1504 & 1) != 0 ? 1164536319 : -1143081134) {
         case -1143081134:
            return _jvm_bridge_12(this);
         case 1164536319:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_clinit_11() {
      _c_fd8677 = new String[6];
      _b_1ec05a = new byte[6][];
      _str_chunk_0();
      _sec_9a741d();
   }

   private static boolean _jvm_bridge_12(LazyBool var0) {
      return var0.get();
   }
}
