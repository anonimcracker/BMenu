package t.me.bruhstudio.bruhfunmenu.animation.opcode;

import dev.by1337.yaml.codec.YamlCodec;
import java.nio.charset.StandardCharsets;
import java.util.function.Function;
import org.jetbrains.annotations.Nullable;
import t.me.bruhstudio.bruhfunmenu.animation.Animator;
import t.me.bruhstudio.bruhfunmenu.animation.FrameOpcode;
import t.me.bruhstudio.bruhfunmenu.animation.FrameOpcodes;
import t.me.bruhstudio.bruhfunmenu.menu.Menu;
import t.me.bruhstudio.bruhfunmenu.slot.SlotContent;

public class GotoAnimOpcode implements FrameOpcode {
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
   public static YamlCodec<GotoAnimOpcode> CODEC = YamlCodec.INT.map(_lambda_bridge_5(), _lambda_bridge_6());
   private final int to;
   private static String[] _c_eb4b00 = new String[6];
   private static byte[][] _b_e8569d = new byte[6][];

   public GotoAnimOpcode(Integer var1) {
      this.to = var1;
   }

   @Override
   public void apply(SlotContent[] var1, Menu var2, Animator var3) {
      this._native_api_12(var1, var2, var3);
   }

   @Nullable
   @Override
   public FrameOpcodes type() {
      return this._native_api_13();
   }

   static {
      _str_chunk_0();
      _sec_fd670b();
   }

   private static Function _lambda_bridge_5() {
      return _jvm_bridge_15();
   }

   private static Function _lambda_bridge_6() {
      return _jvm_bridge_16();
   }

   private static void _sec_fd670b() {
   }

   private static String _str_9313bf(int var0, int var1) {
      String var2 = _c_eb4b00[var0];
      switch (var2 != null ? 1863643793 : -151417430) {
         case -151417430:
            byte[] var3 = _b_e8569d[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               79, 16, 78, 14, 118, -21, 1, 15, -110, -6, -2, 80, -12, -13, 47, 33, -77, 55, -127, -41, 8, -30, -45, -105, -92, 89, -51, 15, -17, 14, -20, 97
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 685178667 : 1789303562) {
                  case 685178667:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (979866008) {
                        case 979866008:
                           continue;
                        default:
                           throw null;
                     }
                  case 1789303562:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_eb4b00[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         case 1863643793:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_e8569d[0] = new byte[]{-21, -74, 42, 8, -111, 88, 110, 5, 121, 7, -105, 87, 10, 68};
      _b_e8569d[1] = new byte[]{-90, -28, 12, -102, -121, 27, 23, -101, 123, 27, -83, -54, 1, 15, 109, -91, 20, -60, -42, 67, -29, 2, -105, 15};
      _b_e8569d[2] = new byte[]{-21, 86, 80, 36, -111, -65, 9, 39, 107};
      _b_e8569d[3] = new byte[]{-115, -84, -114, -46, -5, 90, -62};
      _b_e8569d[4] = new byte[]{-127, 107, -51, 116, -84};
      _b_e8569d[5] = new byte[]{-121, -32, 34, 18, -66, 26};
   }

   private void _native_api_12(SlotContent[] var1, Menu var2, Animator var3) {
      switch ((5155 * 5156 & 1) != 0 ? 631448357 : 747901997) {
         case 631448357:
            throw null;
         case 747901997:
            _jvm_bridge_17(var3, this.to);
            return;
         default:
            throw null;
      }
   }

   private FrameOpcodes _native_api_13() {
      switch ((7165 * 7166 & 1) != 0 ? -1191576565 : 1761300229) {
         case -1191576565:
            throw null;
         case 1761300229:
            return FrameOpcodes.GOTO;
         default:
            throw null;
      }
   }

   private static Integer _native_api_14(GotoAnimOpcode var0) {
      switch ((2161 * 2162 & 1) != 0 ? 171485824 : -823697912) {
         case -823697912:
            return var0.to;
         case 171485824:
            throw null;
         default:
            throw null;
      }
   }

   private static Function _jvm_bridge_15() {
      return GotoAnimOpcode::new;
   }

   private static Function _jvm_bridge_16() {
      return var0 -> _native_api_14(var0);
   }

   private static void _jvm_bridge_17(Animator var0, int var1) {
      var0.setPos(var1);
   }
}
