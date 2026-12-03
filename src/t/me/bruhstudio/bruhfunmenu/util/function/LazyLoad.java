package t.me.bruhstudio.bruhfunmenu.util.function;

import java.nio.charset.StandardCharsets;
import java.util.function.Supplier;

public class LazyLoad<T> implements Supplier<T> {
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
   private final Supplier<T> supplier;
   private T value;
   private static String[] _c_6a0823;
   private static byte[][] _b_38055b;

   public LazyLoad(Supplier<T> var1) {
      this.supplier = var1;
   }

   @Override
   public T get() {
      return this._native_api_7();
   }

   public boolean has() {
      return this._native_api_8();
   }

   private static void _sec_144e68() {
   }

   static {
      _native_clinit_9();
   }

   private static String _str_599d45(int var0, int var1) {
      String var2 = _c_6a0823[var0];
      switch (var2 != null ? -1032017692 : -1764410264) {
         case -1764410264:
            byte[] var3 = _b_38055b[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               78, 42, 109, 117, 97, -6, -26, -17, -66, 18, 79, 110, 97, 38, 81, -77, -112, -88, 38, -6, -1, -80, -22, -87, 61, 108, 56, -70, 103, 73, -116, 86
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 1757232520 : -1387869583) {
                  case -1387869583:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_6a0823[var0] = var7;
                     return var7;
                  case 1757232520:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-230440555) {
                        case -230440555:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case -1032017692:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_38055b[0] = new byte[]{105, 99, 118, 82, 5, -90, -10, -60, -42, 0, 89, 72, 28, 126};
      _b_38055b[1] = new byte[]{-33, 3, 85, -64, -24, -41, -118, 90, 47, 46, 102, -43, -20, 7, 105, 22, 79, -122, 11, 79, 108, -115, -44, 16};
      _b_38055b[2] = new byte[]{44, 110, 12, 126, 64, -84, -111, -26, -127};
      _b_38055b[3] = new byte[]{-34, -92, -45, -120, -66, 121, 91};
      _b_38055b[4] = new byte[]{-11, 74, -84, 46, -50};
      _b_38055b[5] = new byte[]{102, -90, 112, 72, 73, 119};
   }

   private T _native_api_7() {
      switch ((5279 * 5280 & 1) != 0 ? 464344953 : 843958214) {
         case 464344953:
            throw null;
         case 843958214:
            return (T)(switch (this.value == null ? 466307844 : 815471053) {
               case 466307844 -> {
                  yield this.value = this.supplier.get();
                  switch (-150368900) {
                     case -150368900:
                     default:
                        throw null;
                  }
               }
               case 815471053 -> this.value;
               default -> throw null;
            });
         default:
            throw null;
      }
   }

   private boolean _native_api_8() {
      switch ((6451 * 6452 & 1) != 0 ? 1256695240 : -2062908778) {
         case -2062908778:
            return ((switch (this.value != null ? 1064966665 : 1555936064) {
               case 1064966665 -> {
                  yield -1584284879 ^ -1584284880;
                  switch (805572356) {
                     case 805572356:
                     default:
                        throw null;
                  }
               }
               case 1555936064 -> (220638589 ^ -220638589) + ((220638589 & -220638589) << 1);
               default -> throw null;
            }) != 0);
         case 1256695240:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_clinit_9() {
      _c_6a0823 = new String[6];
      _b_38055b = new byte[6][];
      _str_chunk_0();
      _sec_144e68();
   }
}
