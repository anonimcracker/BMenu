package t.me.bruhstudio.bruhfunmenu.command.argument;

import dev.by1337.cmd.Argument;
import dev.by1337.cmd.ArgumentMap;
import dev.by1337.cmd.CommandMsgError;
import dev.by1337.cmd.CommandReader;
import dev.by1337.cmd.SuggestionsList;
import java.nio.charset.StandardCharsets;
import t.me.bruhstudio.bruhfunmenu.animation.util.AnimationUtil;

public class ArgumentSlots<C> extends Argument<C, int[]> {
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
   private static String[] _c_a95ba2;
   private static byte[][] _b_37978f;

   public ArgumentSlots(String var1) {
      super(var1);
   }

   public void parse(C var1, CommandReader var2, ArgumentMap var3) throws CommandMsgError {
      this._native_api_11((C)var1, var2, var3);
   }

   public void suggest(C var1, CommandReader var2, SuggestionsList var3, ArgumentMap var4) throws CommandMsgError {
      this._native_api_12((C)var1, var2, var3, var4);
   }

   public boolean allowAsync() {
      return this._native_api_13();
   }

   public boolean compilable() {
      return this._native_api_14();
   }

   private static void _sec_5c4a9c() {
   }

   static {
      _native_clinit_15();
   }

   private static String _str_1b8f3a(int var0, int var1) {
      String var2 = _c_a95ba2[var0];
      switch (var2 != null ? -1160471740 : -728621955) {
         case -1160471740:
            return var2;
         case -728621955:
            byte[] var3 = _b_37978f[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               98,
               114,
               -39,
               -104,
               8,
               -3,
               118,
               58,
               -70,
               74,
               -94,
               35,
               -29,
               94,
               75,
               20,
               75,
               -71,
               113,
               -28,
               -16,
               43,
               63,
               -84,
               36,
               -42,
               -65,
               121,
               -21,
               121,
               -5,
               -121
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 2098619747 : -1361042262) {
                  case -1361042262:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_a95ba2[var0] = var7;
                     return var7;
                  case 2098619747:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (1924106313) {
                        case 1924106313:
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
      _b_37978f[0] = new byte[]{-11, 109, 40, -117, -36, -9, -116, 37, 98, 14, 94, 49, 46, 80};
      _b_37978f[1] = new byte[]{82, -44, 14, 25, 32, 95, -11, -69, -118, -7, 100, -84, -49, -16, -100, -123, 53, 24, -77, 101, -62, -103, -18, 33};
      _b_37978f[2] = new byte[]{86, 77, 87, -89, 127, -48, -18, 7, -45};
      _b_37978f[3] = new byte[]{-115, -121, -119, 81, -88, 5, 37};
      _b_37978f[4] = new byte[]{30, 55, -13, -9, 96};
      _b_37978f[5] = new byte[]{61, -84, 44, -111, 87, 34};
   }

   private void _native_api_11(C var1, CommandReader var2, ArgumentMap var3) {
      switch ((4152 * 4153 & 1) != 0 ? -1343187618 : 266098189) {
         case -1343187618:
            throw null;
         case 266098189:
            _jvm_bridge_18(var3, this.name, _jvm_bridge_17(_jvm_bridge_16(var2)));
            return;
         default:
            throw null;
      }
   }

   private void _native_api_12(C var1, CommandReader var2, SuggestionsList var3, ArgumentMap var4) {
      switch ((3483 * 3484 & 1) != 0 ? 1447757426 : 1439520248) {
         case 1439520248:
            _jvm_bridge_20(var3, _jvm_bridge_19(var2));
            return;
         case 1447757426:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_13() {
      switch ((3854 * 3855 & 1) != 0 ? 755117970 : 1652938035) {
         case 755117970:
            throw null;
         case 1652938035:
            return ((-25084590 + 25084591) != 0);
         default:
            throw null;
      }
   }

   private boolean _native_api_14() {
      switch ((9558 * 9559 & 1) != 0 ? 1981092866 : -225000056) {
         case -225000056:
            return ((-257488420 + 257488421) != 0);
         case 1981092866:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_clinit_15() {
      _c_a95ba2 = new String[6];
      _b_37978f = new byte[6][];
      _str_chunk_0();
      _sec_5c4a9c();
   }

   private static String _jvm_bridge_16(CommandReader var0) {
      return var0.readString();
   }

   private static int[] _jvm_bridge_17(String var0) {
      return AnimationUtil.readSlots(var0);
   }

   private static Object _jvm_bridge_18(ArgumentMap var0, String var1, Object var2) {
      return var0.put(var1, var2);
   }

   private static String _jvm_bridge_19(CommandReader var0) {
      return var0.readString();
   }

   private static SuggestionsList _jvm_bridge_20(SuggestionsList var0, String var1) {
      return var0.suggest(var1);
   }
}
