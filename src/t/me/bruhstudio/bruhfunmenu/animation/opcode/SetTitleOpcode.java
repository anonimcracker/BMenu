package t.me.bruhstudio.bruhfunmenu.animation.opcode;

import dev.by1337.yaml.codec.YamlCodec;
import dev.by1337.yaml.codec.schema.SchemaTypes;
import java.nio.charset.StandardCharsets;
import java.util.function.Function;
import org.jetbrains.annotations.Nullable;
import t.me.bruhstudio.bruhfunmenu.animation.Animator;
import t.me.bruhstudio.bruhfunmenu.animation.FrameOpcode;
import t.me.bruhstudio.bruhfunmenu.animation.FrameOpcodes;
import t.me.bruhstudio.bruhfunmenu.menu.Menu;
import t.me.bruhstudio.bruhfunmenu.slot.SlotContent;

public class SetTitleOpcode implements FrameOpcode {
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
   public static final YamlCodec<SetTitleOpcode> CODEC = YamlCodec.STRING.schema(SchemaTypes.STRING_OR_NUMBER).map(_lambda_bridge_5(), _lambda_bridge_6());
   private final String title;
   private static String[] _c_e60299 = new String[6];
   private static byte[][] _b_a27def = new byte[6][];

   public SetTitleOpcode(String var1) {
      this.title = var1;
   }

   @Override
   public void apply(SlotContent[] var1, Menu var2, Animator var3) {
      this._native_api_10(var1, var2, var3);
   }

   @Nullable
   @Override
   public FrameOpcodes type() {
      return this._native_api_11();
   }

   static {
      _str_chunk_0();
      _sec_a64cd4();
   }

   private static Function _lambda_bridge_5() {
      return _jvm_bridge_13();
   }

   private static Function _lambda_bridge_6() {
      return _jvm_bridge_14();
   }

   private static void _sec_a64cd4() {
   }

   private static String _str_7d644d(int var0, int var1) {
      String var2 = _c_e60299[var0];
      switch (var2 != null ? -319271411 : 1766592906) {
         case -319271411:
            return var2;
         case 1766592906:
            byte[] var3 = _b_a27def[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -28,
               70,
               119,
               -31,
               101,
               101,
               37,
               81,
               -36,
               14,
               -10,
               126,
               31,
               -121,
               -92,
               122,
               -114,
               -80,
               -98,
               57,
               -101,
               12,
               65,
               -117,
               44,
               -45,
               4,
               -117,
               -90,
               -60,
               117,
               81
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -208726591 : -1945166156) {
                  case -1945166156:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_e60299[var0] = var7;
                     return var7;
                  case -208726591:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-493787662) {
                        case -493787662:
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
      _b_a27def[0] = new byte[]{-24, 97, 3, -39, 42, 87, 90, 101, -97, 114, -113, 71, 73, -79};
      _b_a27def[1] = new byte[]{62, -65, 38, 75, -89, -104, 32, -5, 6, -30, -74, -38, -39, 118, -11, -64, 26, 78, -38, -109, 67, -31, 22, 45};
      _b_a27def[2] = new byte[]{-100, -105, 121, -11, 94, -90, 61, 71, -7};
      _b_a27def[3] = new byte[]{22, -31, -89, 3, -40, -49, -10};
      _b_a27def[4] = new byte[]{-2, 35, -60, -91, 107};
      _b_a27def[5] = new byte[]{111, -51, 4, -61, -18, -17};
   }

   private void _native_api_10(SlotContent[] var1, Menu var2, Animator var3) {
      switch ((5995 * 5996 & 1) != 0 ? 1793869823 : -1325652050) {
         case -1325652050:
            var2.setTitle(var2.setPlaceholders(this.title));
            return;
         case 1793869823:
            throw null;
         default:
            throw null;
      }
   }

   private FrameOpcodes _native_api_11() {
      switch ((634 * 635 & 1) != 0 ? 1760955026 : 850769052) {
         case 850769052:
            return FrameOpcodes.TITLE;
         case 1760955026:
            throw null;
         default:
            throw null;
      }
   }

   private static String _native_api_12(SetTitleOpcode var0) {
      switch ((7514 * 7515 & 1) != 0 ? 997292935 : 1212109124) {
         case 997292935:
            throw null;
         case 1212109124:
            return var0.title;
         default:
            throw null;
      }
   }

   private static Function _jvm_bridge_13() {
      return SetTitleOpcode::new;
   }

   private static Function _jvm_bridge_14() {
      return var0 -> _native_api_12(var0);
   }
}
