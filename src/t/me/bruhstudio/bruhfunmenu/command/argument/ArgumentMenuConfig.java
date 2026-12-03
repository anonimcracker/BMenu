package t.me.bruhstudio.bruhfunmenu.command.argument;

import dev.by1337.cmd.ArgumentMap;
import dev.by1337.cmd.CommandMsgError;
import dev.by1337.cmd.CommandReader;
import dev.by1337.cmd.SuggestionsList;
import dev.by1337.core.command.bcmd.argument.ArgumentRegistry;
import dev.by1337.core.command.bcmd.argument.util.NamespacedKeyTrie;
import java.nio.charset.StandardCharsets;
import t.me.bruhstudio.bruhfunmenu.loader.MenuConfig;
import t.me.bruhstudio.bruhfunmenu.loader.MenuLoader;
import t.me.bruhstudio.bruhfunmenu.registry.RegistryLike;

public class ArgumentMenuConfig<C> extends ArgumentRegistry<C, MenuConfig> {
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
   private final MenuLoader loader;
   private long timestamp;
   private static String[] _c_4f4a0f;
   private static byte[][] _b_a22736;

   public ArgumentMenuConfig(String var1, MenuLoader var2) {
      super(var1, var2.menus());
      this.loader = var2;
      this.timestamp = var2.menus().lastMutatedTimestamp();
   }

   protected void rebuildIfNeeded() {
      this._native_api_11();
   }

   public void parse(C var1, CommandReader var2, ArgumentMap var3) throws CommandMsgError {
      this._native_api_12((C)var1, var2, var3);
   }

   public void suggest(C var1, CommandReader var2, SuggestionsList var3, ArgumentMap var4) throws CommandMsgError {
      this._native_api_13((C)var1, var2, var3, var4);
   }

   public boolean compilable() {
      return this._native_api_14();
   }

   private static void _sec_cdc809() {
   }

   static {
      _native_clinit_15();
   }

   private static String _str_fc4bd3(int var0, int var1) {
      String var2 = _c_4f4a0f[var0];
      switch (var2 != null ? -366740742 : 1604679218) {
         case -366740742:
            return var2;
         case 1604679218:
            byte[] var3 = _b_a22736[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -18, 88, 61, -18, -70, 4, 69, -24, -99, 86, -27, -107, 88, 87, -79, 115, -47, -77, 75, 24, 73, 67, -112, 65, 36, -86, 115, 63, -81, -16, 2, -38
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 664271223 : -381735521) {
                  case -381735521:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_4f4a0f[var0] = var7;
                     return var7;
                  case 664271223:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-183925079) {
                        case -183925079:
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
      _b_a22736[0] = new byte[]{29, -5, 7, -3, 10, -78, 116, -9, 33, -82, -46, -121, -15, -27};
      _b_a22736[1] = new byte[]{-20, 106, 37, 111, -96, 50, 9, 105, -97, 113, -20, 26, 70, 109, -87, -30, -99, -122, 70, -103, 73, 101, -114, -52};
      _b_a22736[2] = new byte[]{-13, -82, 125, -47, -28, -32, 19, -43, -35};
      _b_a22736[3] = new byte[]{-45, -91, -94, 39, -56, -12, -39};
      _b_a22736[4] = new byte[]{-101, 22, -33, -127, -37};
      _b_a22736[5] = new byte[]{53, -45, 0, -25, 97, -114};
   }

   private void _native_api_11() {
      switch ((6182 * 6183 & 1) != 0 ? -1387218522 : -894312721) {
         case -1387218522:
            throw null;
         case -894312721:
            switch (_jvm_bridge_17(_jvm_bridge_16(this.loader)) != this.timestamp ? 1996383207 : -1800056019) {
               case 1996383207:
                  _jvm_bridge_18(this.lookup);
                  _jvm_bridge_20(this, _jvm_bridge_19(this.loader), ((-2114046673 ^ -2114046673) != 0));
                  this.timestamp = _jvm_bridge_22(_jvm_bridge_21(this.loader));
               case -1800056019:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private void _native_api_12(C var1, CommandReader var2, ArgumentMap var3) {
      switch ((9817 * 9818 & 1) != 0 ? 420943912 : -319362610) {
         case -319362610:
            _jvm_bridge_23(this);
            int var4 = _jvm_bridge_24(var2);
            String var5 = _jvm_bridge_25(var2);
            MenuConfig var6 = _jvm_bridge_26(this.loader, var5);
            switch (var6 != null ? -626637360 : -434558422) {
               case -626637360:
                  _jvm_bridge_27(var3, this.name, var6);
                  switch (-1606852873) {
                     case -1606852873:
                        return;
                     default:
                        throw null;
                  }
               case -434558422:
                  _jvm_bridge_28(var2, var4);
                  super.parse(var1, var2, var3);
                  return;
               default:
                  throw null;
            }
         case 420943912:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_13(C var1, CommandReader var2, SuggestionsList var3, ArgumentMap var4) {
      switch ((478 * 479 & 1) != 0 ? 289742463 : -145136314) {
         case -145136314:
            _jvm_bridge_29(this);
            super.suggest(var1, var2, var3, var4);
            return;
         case 289742463:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_14() {
      switch ((3511 * 3512 & 1) != 0 ? -1946581516 : -983762649) {
         case -1946581516:
            throw null;
         case -983762649:
            return ((-200270566 ^ -200270566) != 0);
         default:
            throw null;
      }
   }

   private static void _native_clinit_15() {
      _c_4f4a0f = new String[6];
      _b_a22736 = new byte[6][];
      _str_chunk_0();
      _sec_cdc809();
   }

   private static RegistryLike _jvm_bridge_16(MenuLoader var0) {
      return var0.menus();
   }

   private static long _jvm_bridge_17(RegistryLike var0) {
      return var0.lastMutatedTimestamp();
   }

   private static void _jvm_bridge_18(NamespacedKeyTrie var0) {
      var0.clear();
   }

   private static RegistryLike _jvm_bridge_19(MenuLoader var0) {
      return var0.menus();
   }

   private static void _jvm_bridge_20(ArgumentMenuConfig var0, Iterable var1, boolean var2) {
      var0.build(var1, var2);
   }

   private static RegistryLike _jvm_bridge_21(MenuLoader var0) {
      return var0.menus();
   }

   private static long _jvm_bridge_22(RegistryLike var0) {
      return var0.lastMutatedTimestamp();
   }

   private static void _jvm_bridge_23(ArgumentMenuConfig var0) {
      var0.rebuildIfNeeded();
   }

   private static int _jvm_bridge_24(CommandReader var0) {
      return var0.ridx();
   }

   private static String _jvm_bridge_25(CommandReader var0) {
      return var0.readString();
   }

   private static MenuConfig _jvm_bridge_26(MenuLoader var0, String var1) {
      return var0.findMenuConfig(var1);
   }

   private static Object _jvm_bridge_27(ArgumentMap var0, String var1, Object var2) {
      return var0.put(var1, var2);
   }

   private static void _jvm_bridge_28(CommandReader var0, int var1) {
      var0.ridx(var1);
   }

   private static void _jvm_bridge_29(ArgumentMenuConfig var0) {
      var0.rebuildIfNeeded();
   }
}
