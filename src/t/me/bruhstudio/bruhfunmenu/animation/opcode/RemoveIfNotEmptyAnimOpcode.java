package t.me.bruhstudio.bruhfunmenu.animation.opcode;

import dev.by1337.yaml.codec.YamlCodec;
import dev.by1337.yaml.codec.schema.SchemaTypes;
import java.nio.charset.StandardCharsets;
import java.util.function.Function;
import org.jetbrains.annotations.Nullable;
import t.me.bruhstudio.bruhfunmenu.animation.Animator;
import t.me.bruhstudio.bruhfunmenu.animation.FrameOpcode;
import t.me.bruhstudio.bruhfunmenu.animation.FrameOpcodes;
import t.me.bruhstudio.bruhfunmenu.animation.util.AnimationUtil;
import t.me.bruhstudio.bruhfunmenu.menu.Menu;
import t.me.bruhstudio.bruhfunmenu.slot.SlotContent;

public class RemoveIfNotEmptyAnimOpcode implements FrameOpcode {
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
   public static final YamlCodec<RemoveIfNotEmptyAnimOpcode> CODEC = YamlCodec.STRING
      .schema(SchemaTypes.STRING_OR_NUMBER)
      .map(_lambda_bridge_5(), _lambda_bridge_6());
   private final int[] slots;
   private static String[] _c_2bf240 = new String[6];
   private static byte[][] _b_b1cfe9 = new byte[6][];

   public RemoveIfNotEmptyAnimOpcode(String var1) {
      this.slots = AnimationUtil.readSlots(var1);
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
      _sec_8e5aba();
   }

   private static Function _lambda_bridge_5() {
      return _jvm_bridge_15();
   }

   private static Function _lambda_bridge_6() {
      return _jvm_bridge_16();
   }

   private static void _sec_8e5aba() {
   }

   private static String _str_26995a(int var0, int var1) {
      String var2 = _c_2bf240[var0];
      switch (var2 != null ? -1906569561 : 462405353) {
         case -1906569561:
            return var2;
         case 462405353:
            byte[] var3 = _b_b1cfe9[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               17,
               -63,
               56,
               -110,
               73,
               35,
               -94,
               111,
               -103,
               41,
               -18,
               -36,
               19,
               105,
               103,
               -14,
               79,
               76,
               6,
               -124,
               -64,
               -70,
               69,
               -31,
               -94,
               17,
               -84,
               -25,
               126,
               44,
               103,
               -33
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 881874566 : -1436413346) {
                  case -1436413346:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_2bf240[var0] = var7;
                     return var7;
                  case 881874566:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (1812664092) {
                        case 1812664092:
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
      _b_b1cfe9[0] = new byte[]{-92, -116, -51, -51, -65, 123, 92, 60, 99, 63, 22, -126, -4, 53};
      _b_b1cfe9[1] = new byte[]{-51, 89, -22, 95, -115, -65, 36, -94, 69, -92, 45, 31, -45, -7, -75, 47, -35, -45, -63, 73, 30, 54, -111, 32};
      _b_b1cfe9[2] = new byte[]{42, 45, -75, -31, 49, -35, 57, 30, -1};
      _b_b1cfe9[3] = new byte[]{14, -67, 100, 23, 25, 82, -3};
      _b_b1cfe9[4] = new byte[]{107, -11, 22, -79, 39};
      _b_b1cfe9[5] = new byte[]{75, -67, -55, -41, 19, 94};
   }

   private void _native_api_12(SlotContent[] var1, Menu var2, Animator var3) {
      switch ((3885 * 3886 & 1) != 0 ? -1347698747 : 742958984) {
         case -1347698747:
            throw null;
         case 742958984:
            int[] var4 = this.slots;
            int var5 = var4.length;
            int var6 = -251476892 + 251476892;

            while (true) {
               switch (var6 < var5 ? -119005211 : 1537748355) {
                  case -119005211:
                     int var7 = var4[var6];
                     SlotContent var8 = var2.matrix()[var7];
                     switch (var8 != null ? -21542717 : 755965619) {
                        case -21542717:
                           var1[var7] = null;
                        case 755965619:
                           break;
                        default:
                           throw null;
                     }

                     var6++;
                     switch (1388840885) {
                        case 1388840885:
                           continue;
                        default:
                           throw null;
                     }
                  case 1537748355:
                     return;
                  default:
                     throw null;
               }
            }
         default:
            throw null;
      }
   }

   private FrameOpcodes _native_api_13() {
      switch ((1256 * 1257 & 1) != 0 ? 210594480 : -1983659554) {
         case -1983659554:
            return FrameOpcodes.REMOVE_IF_NOT_EMPTY;
         case 210594480:
            throw null;
         default:
            throw null;
      }
   }

   private static String _native_api_14(RemoveIfNotEmptyAnimOpcode var0) {
      switch ((8656 * 8657 & 1) != 0 ? 734886551 : -276169804) {
         case -276169804:
            return _jvm_bridge_17(var0.slots);
         case 734886551:
            throw null;
         default:
            throw null;
      }
   }

   private static Function _jvm_bridge_15() {
      return RemoveIfNotEmptyAnimOpcode::new;
   }

   private static Function _jvm_bridge_16() {
      return var0 -> _native_api_14(var0);
   }

   private static String _jvm_bridge_17(int[] var0) {
      return AnimationUtil.slotsToString(var0);
   }
}
