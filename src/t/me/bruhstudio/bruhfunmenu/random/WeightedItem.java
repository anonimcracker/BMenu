package t.me.bruhstudio.bruhfunmenu.random;

import java.nio.charset.StandardCharsets;

public interface WeightedItem<T> {
   static <T> WeightedItem<T> of(final double var0, final T var2) {
      return new WeightedItem<T>() {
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
         private static String[] _c_473ac4;
         private static byte[][] _b_56efd;

         @Override
         public T value() {
            return (T)this._native_api_7();
         }

         @Override
         public double weight() {
            return this._native_api_8();
         }

         private static void _sec_8f7be2() {
         }

         static {
            _native_clinit_9();
         }

         private static String _str_815f8f(int var0x, int var1) {
            String var2x = _c_473ac4[var0x];
            switch (var2x != null ? 327006736 : -1166098737) {
               case -1166098737:
                  byte[] var3 = _b_56efd[var0x];
                  byte[] var4 = new byte[var3.length];
                  byte[] var5 = new byte[]{
                     -67,
                     -116,
                     81,
                     -3,
                     -118,
                     17,
                     -14,
                     -30,
                     -103,
                     -75,
                     124,
                     100,
                     45,
                     -84,
                     74,
                     120,
                     26,
                     107,
                     -54,
                     50,
                     -97,
                     90,
                     118,
                     61,
                     -49,
                     -106,
                     -114,
                     -58,
                     4,
                     6,
                     45,
                     -88
                  };
                  int var6 = 0;

                  while (true) {
                     switch (var6 < var3.length ? -963176257 : -1687576785) {
                        case -1687576785:
                           String var7 = new String(var4, StandardCharsets.UTF_8);
                           _c_473ac4[var0x] = var7;
                           return var7;
                        case -963176257:
                           var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                           var6++;
                           switch (1297542022) {
                              case 1297542022:
                                 continue;
                              default:
                                 throw null;
                           }
                        default:
                           throw null;
                     }
                  }
               case 327006736:
                  return var2x;
               default:
                  throw null;
            }
         }

         private static void _str_chunk_0() {
            _b_56efd[0] = new byte[]{66, 77, 19, -29, 54, -59, -69, -16, 41, 47, 51, 123, -120, 124};
            _b_56efd[1] = new byte[]{13, 17, 55, 113, 34, -120, -64, 110, 41, 61, 11, -26, -127, 57, 44, -28, -28, -15, -71, -66, 45, -45, 22, -67};
            _b_56efd[2] = new byte[]{93, -103, 111, -49, 41, 22, -38, -46, 36};
            _b_56efd[3] = new byte[]{4, -113, -74, 57, 124, 31, 22};
            _b_56efd[4] = new byte[]{12, -97, -53, -97, 47};
            _b_56efd[5] = new byte[]{-111, -61, 21, -7, -90, 95};
         }

         private T _native_api_7() {
            switch ((9323 * 9324 & 1) != 0 ? -863454962 : -396403294) {
               case -863454962:
                  throw null;
               case -396403294:
                  return (T)var2;
               default:
                  throw null;
            }
         }

         private double _native_api_8() {
            switch ((2266 * 2267 & 1) != 0 ? -233209836 : -1815682919) {
               case -1815682919:
                  return var0;
               case -233209836:
                  throw null;
               default:
                  throw null;
            }
         }

         private static void _native_clinit_9() {
            _c_473ac4 = new String[6];
            _b_56efd = new byte[6][];
            _str_chunk_0();
            _sec_8f7be2();
         }
      };
   }

   T value();

   double weight();
}
