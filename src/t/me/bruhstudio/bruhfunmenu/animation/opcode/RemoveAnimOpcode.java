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

public class RemoveAnimOpcode implements FrameOpcode {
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
   public static final YamlCodec<RemoveAnimOpcode> CODEC = YamlCodec.STRING.schema(SchemaTypes.STRING_OR_NUMBER).map(_lambda_bridge_5(), _lambda_bridge_6());
   private final int[] slots;
   private static String[] _c_62e96d = new String[6];
   private static byte[][] _b_88d4b = new byte[6][];

   public RemoveAnimOpcode(String var1) {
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
      _sec_c9c167();
   }

   private static Function _lambda_bridge_5() {
      return _jvm_bridge_15();
   }

   private static Function _lambda_bridge_6() {
      return _jvm_bridge_16();
   }

   private static void _sec_c9c167() {
   }

   private static String _str_f2d45e(int var0, int var1) {
      String var2 = _c_62e96d[var0];
      switch (var2 != null ? -363990269 : -751082603) {
         case -751082603:
            byte[] var3 = _b_88d4b[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               114,
               -104,
               107,
               -109,
               80,
               -2,
               -103,
               -65,
               -111,
               65,
               -19,
               22,
               -116,
               -17,
               79,
               -3,
               88,
               15,
               -76,
               -112,
               29,
               -73,
               -77,
               51,
               74,
               13,
               111,
               20,
               4,
               -38,
               89,
               1
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -781289480 : -1624351724) {
                  case -1624351724:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_62e96d[var0] = var7;
                     return var7;
                  case -781289480:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (1530237503) {
                        case 1530237503:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case -363990269:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_88d4b[0] = new byte[]{-57, -103, -52, -120, -90, -22, 53, -88, 107, 27, 71, 12, 99, -1};
      _b_88d4b[1] = new byte[]{-69, -43, -106, 26, -127, -73, 48, 54, 88, 25, 1, -111, 89, -86, -78, 100, -33, 69, 92, 25, -42, -18, 72, -74};
      _b_88d4b[2] = new byte[]{47, 28, -56, -92, 78, 104, 44, -118, -111};
      _b_88d4b[3] = new byte[]{100, -105, 21, 82, 9, -4, -28};
      _b_88d4b[4] = new byte[]{13, 67, 106, -12, 59};
      _b_88d4b[5] = new byte[]{103, -21, -76, -110, 69, -116};
   }

   private void _native_api_12(SlotContent[] var1, Menu var2, Animator var3) {
      switch ((6347 * 6348 & 1) != 0 ? -971464608 : -2032938625) {
         case -2032938625:
            _jvm_bridge_17(null, var1, this.slots);
            return;
         case -971464608:
            throw null;
         default:
            throw null;
      }
   }

   private FrameOpcodes _native_api_13() {
      switch ((2654 * 2655 & 1) != 0 ? 1806984965 : 1012316227) {
         case 1012316227:
            return FrameOpcodes.REMOVE;
         case 1806984965:
            throw null;
         default:
            throw null;
      }
   }

   private static String _native_api_14(RemoveAnimOpcode var0) {
      switch ((9404 * 9405 & 1) != 0 ? 832090589 : -1745976855) {
         case -1745976855:
            return _jvm_bridge_18(var0.slots);
         case 832090589:
            throw null;
         default:
            throw null;
      }
   }

   private static Function _jvm_bridge_15() {
      return RemoveAnimOpcode::new;
   }

   private static Function _jvm_bridge_16() {
      return var0 -> _native_api_14(var0);
   }

   private static void _jvm_bridge_17(SlotContent var0, SlotContent[] var1, int[] var2) {
      AnimationUtil.set(var0, var1, var2);
   }

   private static String _jvm_bridge_18(int[] var0) {
      return AnimationUtil.slotsToString(var0);
   }
}
