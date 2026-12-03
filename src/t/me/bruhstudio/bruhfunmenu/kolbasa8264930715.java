package t.me.bruhstudio.bruhfunmenu;

import java.nio.charset.StandardCharsets;

public final class kolbasa8264930715 {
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
   public static final String kolbasa0731284956 = "on_open";
   public static final String kolbasa6904237518 = "on_reopen";
   public static final String kolbasa6194037582 = "on_close";
   public static final String kolbasa7453982061 = "on_refresh";
   private static String[] _c_ab0961;
   private static byte[][] _b_953d0;

   private static void _sec_42ca54() {
   }

   static {
      _native_clinit_5();
   }

   private static String _str_2800a1(int var0, int var1) {
      String var2 = _c_ab0961[var0];
      switch (var2 != null ? 1581094468 : -397875023) {
         case -397875023:
            byte[] var3 = _b_953d0[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -14,
               -96,
               24,
               22,
               24,
               110,
               -104,
               47,
               83,
               119,
               -74,
               27,
               -13,
               11,
               -3,
               -7,
               83,
               15,
               -59,
               69,
               49,
               -110,
               -107,
               84,
               -58,
               -23,
               -36,
               56,
               28,
               114,
               -114,
               17
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -1470378068 : -2128822952) {
                  case -2128822952:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_ab0961[var0] = var7;
                     return var7;
                  case -1470378068:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (438892809) {
                        case 438892809:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case 1581094468:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_953d0[0] = new byte[]{-28, -44, -91, 19, 77, 15, 46, 38, 10, 88, 6, 31, -65, 110};
      _b_953d0[1] = new byte[]{-75, 113, -125, -127, 71, -69, 87, -72, 20, -77, 60, -126, -88, -46, 102, 126, 90, -39, 75, -46, 116, 87, 8, -49};
      _b_953d0[2] = new byte[]{-116, 13, -35, 63, 37, -47, 75, 4, 112};
      _b_953d0[3] = new byte[]{-41, -61, -4, -55, 114, 0, 127};
      _b_953d0[4] = new byte[]{66, 121, 127, 111, -68};
      _b_953d0[5] = new byte[]{-5, 45, -96, 9, 17, -30};
   }

   private static void _native_clinit_5() {
      _c_ab0961 = new String[6];
      _b_953d0 = new byte[6][];
      _str_chunk_0();
      _sec_42ca54();
   }
}
