package t.me.bruhstudio.bruhfunmenu.menu;

import java.nio.charset.StandardCharsets;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.Nullable;
import t.me.bruhstudio.bruhfunmenu.loader.MenuConfig;

public class DefaultMenu extends AbstractMenu {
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
   private static String[] _c_47de6b;
   private static byte[][] _b_c521a0;

   public DefaultMenu(MenuConfig var1, Player var2, @Nullable Menu var3) {
      super(var1, var2, var3);
   }

   @Override
   protected void generate() {
      this._native_api_6();
   }

   private static void _sec_130d22() {
   }

   static {
      _native_clinit_7();
   }

   private static String _str_c1a535(int var0, int var1) {
      String var2 = _c_47de6b[var0];
      switch (var2 != null ? -1926594447 : 1559236233) {
         case -1926594447:
            return var2;
         case 1559236233:
            byte[] var3 = _b_c521a0[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               122,
               42,
               101,
               -51,
               -42,
               -42,
               16,
               -44,
               117,
               -99,
               -54,
               78,
               -6,
               -1,
               50,
               26,
               -20,
               104,
               -39,
               121,
               105,
               -99,
               -90,
               -52,
               88,
               121,
               -6,
               -125,
               -30,
               96,
               -123,
               -76
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -312085704 : 1195592205) {
                  case -312085704:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-752141113) {
                        case -752141113:
                           continue;
                        default:
                           throw null;
                     }
                  case 1195592205:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_47de6b[var0] = var7;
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
      _b_c521a0[0] = new byte[]{-6, 121, -25, -76, 21, -112, -103, -95, -70, -107, 69, 54, 32, -67};
      _b_c521a0[1] = new byte[]{127, 31, -62, 38, -53, -25, -29, 63, 112, -67, 124, -85, -29, -62, -107, -31, -89, 90, 107, -110, 110, -68, 7, 43};
      _b_c521a0[2] = new byte[]{-11, 37, -100, -104, 26, -53, -1, -125, -89};
      _b_c521a0[3] = new byte[]{51, 127, 66, 110, -48, -114, 52};
      _b_c521a0[4] = new byte[]{118, -7, 60, -56, -50};
      _b_c521a0[5] = new byte[]{-50, -122, -32, -82, 98, 123};
   }

   private void _native_api_6() {
   }

   private static void _native_clinit_7() {
      _c_47de6b = new String[6];
      _b_c521a0 = new byte[6][];
      _str_chunk_0();
      _sec_130d22();
   }
}
