package t.me.bruhstudio.bruhfunmenu.slot.impl;

import dev.by1337.item.ItemModel;
import java.nio.charset.StandardCharsets;
import org.bukkit.entity.Player;
import t.me.bruhstudio.bruhfunmenu.menu.Menu;
import t.me.bruhstudio.bruhfunmenu.slot.component.MenuClickType;

public class SimpleSlotContent extends BaseSlotContent {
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
   private final ItemModel itemModel;
   private static String[] _c_ef20b6;
   private static byte[][] _b_f1e7fe;

   public SimpleSlotContent(ItemModel var1) {
      this.itemModel = var1;
   }

   @Override
   public void doClick(Menu var1, Player var2, MenuClickType var3) {
      this._native_api_9(var1, var2, var3);
   }

   @Override
   public boolean isTicking() {
      return this._native_api_10();
   }

   @Override
   public void doTick(Menu var1) {
      this._native_api_11(var1);
   }

   @Override
   public ItemModel getItemModel() {
      return this._native_api_12();
   }

   private static void _sec_4c7aa4() {
   }

   static {
      _native_clinit_13();
   }

   private static String _str_8f029b(int var0, int var1) {
      String var2 = _c_ef20b6[var0];
      switch (var2 != null ? -1791873863 : -2133425459) {
         case -2133425459:
            byte[] var3 = _b_f1e7fe[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -10,
               -114,
               46,
               -14,
               -82,
               -72,
               -3,
               -67,
               -7,
               -2,
               68,
               -35,
               87,
               78,
               -32,
               91,
               -73,
               -64,
               82,
               84,
               66,
               124,
               -18,
               14,
               -11,
               27,
               -83,
               -88,
               -118,
               -86,
               72,
               120
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -1874787516 : 1797457033) {
                  case -1874787516:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (433484554) {
                        case 433484554:
                           continue;
                        default:
                           throw null;
                     }
                  case 1797457033:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_ef20b6[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         case -1791873863:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_f1e7fe[0] = new byte[]{-114, 115, -28, -1, -107, 80, 60, -68, -50, 88, -125, -47, 117, -94};
      _b_f1e7fe[1] = new byte[]{39, 57, -63, 109, 103, 11, 70, 34, 40, 92, -70, 76, -102, -15, 15, -44, 40, 112, -88, -53, -111, -33, 7, -99};
      _b_f1e7fe[2] = new byte[]{-26, -7, -104, -45, -3, -35, 93, -98, -76};
      _b_f1e7fe[3] = new byte[]{121, -34, 70, 37, 110, -27, -106};
      _b_f1e7fe[4] = new byte[]{9, -32, 60, -125, 69};
      _b_f1e7fe[5] = new byte[]{27, 52, -29, -27, 67, 3};
   }

   private void _native_api_9(Menu var1, Player var2, MenuClickType var3) {
   }

   private boolean _native_api_10() {
      switch ((9937 * 9938 & 1) != 0 ? 572137050 : -1763300026) {
         case -1763300026:
            return (((170612728 ^ -170612728) + ((170612728 & -170612728) << 1)) != 0);
         case 572137050:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_11(Menu var1) {
   }

   private ItemModel _native_api_12() {
      switch ((7766 * 7767 & 1) != 0 ? 1342180163 : 490048896) {
         case 490048896:
            return this.itemModel;
         case 1342180163:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_clinit_13() {
      _c_ef20b6 = new String[6];
      _b_f1e7fe = new byte[6][];
      _str_chunk_0();
      _sec_4c7aa4();
   }
}
