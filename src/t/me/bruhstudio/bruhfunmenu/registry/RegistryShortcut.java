package t.me.bruhstudio.bruhfunmenu.registry;

import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import org.bukkit.NamespacedKey;

public abstract class RegistryShortcut<T> {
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
   private final Map<NamespacedKey, T> key2value = new HashMap<>();
   private final Map<String, T> string2value = new HashMap<>();
   private static String[] _c_77ad25;
   private static byte[][] _b_5df216;

   protected abstract T find(String var1);

   protected abstract T find(NamespacedKey var1);

   public T get(String var1) {
      return this._native_api_12(var1);
   }

   public T get(NamespacedKey var1) {
      return this._native_api_13(var1);
   }

   public void clear() {
      this._native_api_14();
   }

   private static Function _lambda_bridge_6(RegistryShortcut var0) {
      return _jvm_bridge_15(var0);
   }

   private static Function _lambda_bridge_7(RegistryShortcut var0) {
      return _jvm_bridge_16(var0);
   }

   private static void _sec_827bc() {
   }

   static {
      _native_clinit_17();
   }

   private static String _str_8063c(int var0, int var1) {
      String var2 = _c_77ad25[var0];
      switch (var2 != null ? -216855311 : -928770025) {
         case -928770025:
            byte[] var3 = _b_5df216[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -20, 120, 3, -19, 101, -73, -104, 69, 96, 27, 89, 88, -3, 89, 62, 12, -23, -34, 22, -92, 19, 21, 86, -99, 31, 109, 105, -71, 49, 123, 91, -110
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -1735278294 : -158922407) {
                  case -1735278294:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (1111225178) {
                        case 1111225178:
                           continue;
                        default:
                           throw null;
                     }
                  case -158922407:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_77ad25[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         case -216855311:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_5df216[0] = new byte[]{44, -110, 41, -85, -26, 72, -71, 15, -17, -86, 126, 31, 103, -94};
      _b_5df216[1] = new byte[]{120, 109, 11, 57, -23, -90, -60, -111, -12, 27, 64, -126, 117, 68, 54, -56, 51, -52, 11, 112, -123, 20, 88, 69};
      _b_5df216[2] = new byte[]{-118, 70, 82, -121, 64, -101, -33, 45, 91};
      _b_5df216[3] = new byte[]{117, -96, -116, 113, -77, 98, 20};
      _b_5df216[4] = new byte[]{-106, 96, -15, -41, 11};
      _b_5df216[5] = new byte[]{-110, -57, 45, -79, 27, 9};
   }

   private T _native_api_12(String var1) {
      switch ((3012 * 3013 & 1) != 0 ? 509183489 : -1298868109) {
         case -1298868109:
            return this.string2value.computeIfAbsent(var1, _jvm_bridge_18(this));
         case 509183489:
            throw null;
         default:
            throw null;
      }
   }

   private T _native_api_13(NamespacedKey var1) {
      switch ((4535 * 4536 & 1) != 0 ? -395000675 : -982997645) {
         case -982997645:
            return this.key2value.computeIfAbsent(var1, _jvm_bridge_19(this));
         case -395000675:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_14() {
      switch ((4691 * 4692 & 1) != 0 ? 2064438947 : 1745816734) {
         case 1745816734:
            this.key2value.clear();
            this.string2value.clear();
            return;
         case 2064438947:
            throw null;
         default:
            throw null;
      }
   }

   private static Function _jvm_bridge_15(RegistryShortcut var0) {
      return var0::find;
   }

   private static Function _jvm_bridge_16(RegistryShortcut var0) {
      return var0::find;
   }

   private static void _native_clinit_17() {
      _c_77ad25 = new String[6];
      _b_5df216 = new byte[6][];
      _str_chunk_0();
      _sec_827bc();
   }

   private static Function _jvm_bridge_18(RegistryShortcut var0) {
      return _lambda_bridge_6(var0);
   }

   private static Function _jvm_bridge_19(RegistryShortcut var0) {
      return _lambda_bridge_7(var0);
   }
}
