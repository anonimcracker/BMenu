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

public class MoveAnimOpcode implements FrameOpcode {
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
   public static final YamlCodec<MoveAnimOpcode> CODEC = YamlCodec.STRING.schema(SchemaTypes.STRING_OR_NUMBER).map(_lambda_bridge_7(), _lambda_bridge_8());
   private final int[] from;
   private final int[] to;
   private static String[] _c_30f438 = new String[8];
   private static byte[][] _b_e48d31 = new byte[8][];

   public MoveAnimOpcode(String var1) {
      int[][] var2 = AnimationUtil.parsePairSlots(var1);
      this.from = var2[0];
      this.to = var2[1];
   }

   @Override
   public void apply(SlotContent[] var1, Menu var2, Animator var3) {
      this._native_api_14(var1, var2, var3);
   }

   public int[] getFrom() {
      return this._native_api_15();
   }

   public int[] getTo() {
      return this._native_api_16();
   }

   @Nullable
   @Override
   public FrameOpcodes type() {
      return this._native_api_17();
   }

   static {
      _str_chunk_0();
      _sec_5560b();
   }

   private static Function _lambda_bridge_7() {
      return _jvm_bridge_19();
   }

   private static Function _lambda_bridge_8() {
      return _jvm_bridge_20();
   }

   private static void _sec_5560b() {
   }

   private static String _str_5c7612(int var0, int var1) {
      String var2 = _c_30f438[var0];
      switch (var2 != null ? -857370577 : 1350973139) {
         case -857370577:
            return var2;
         case 1350973139:
            byte[] var3 = _b_e48d31[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               28,
               77,
               -13,
               -28,
               90,
               -7,
               -26,
               -12,
               -16,
               113,
               62,
               25,
               -87,
               -92,
               -12,
               63,
               -28,
               -59,
               46,
               -29,
               -109,
               -111,
               58,
               114,
               -8,
               125,
               -115,
               -31,
               19,
               14,
               -98,
               -126
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -1468197562 : -220510977) {
                  case -1468197562:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (128067916) {
                        case 128067916:
                           continue;
                        default:
                           throw null;
                     }
                  case -220510977:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_30f438[var0] = var7;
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
      _b_e48d31[0] = new byte[]{
         -124,
         118,
         126,
         24,
         -62,
         -29,
         107,
         14,
         105,
         87,
         -77,
         -18,
         48,
         -124,
         120,
         -1,
         124,
         -42,
         -93,
         31,
         -5,
         -31,
         -26,
         -32,
         11,
         12,
         110,
         114,
         -39,
         127,
         125,
         16,
         -26,
         -52,
         -119,
         -64,
         96,
         55,
         -42,
         -111,
         -104,
         0,
         -37,
         123,
         -58,
         113,
         -58,
         90,
         -116,
         -76,
         -57,
         113,
         101,
         -32,
         -36,
         -32,
         6,
         12,
         109,
         115,
         -27,
         -113,
         18,
         65,
         -124,
         82,
         126,
         20,
         -62,
         -25,
         107,
         6,
         104,
         100,
         -77,
         -21,
         48,
         -121,
         120,
         -15,
         -126
      };
      _b_e48d31[1] = new byte[]{
         107,
         4,
         73,
         -123,
         45,
         -100,
         92,
         -99,
         -121,
         26,
         -123,
         68,
         -33,
         -2,
         -66,
         -60,
         37,
         102,
         43,
         82,
         19,
         96,
         -128,
         22,
         -113,
         23,
         55,
         -123,
         -108,
         -8,
         -128,
         49,
         -100,
         -68,
         73,
         -118,
         44,
         -93,
         93,
         -83,
         -121,
         30,
         -124,
         113,
         -33,
         -6,
         79,
         97,
         99,
         -60,
         -13,
         -17,
         -124,
         96,
         -128,
         17,
         -114,
         44,
         55,
         -120,
         100,
         107,
         36,
         -21,
         107,
         39,
         72,
         -77,
         -35,
         -8,
         48,
         -8,
         -25,
         113,
         -43,
         20,
         -113,
         -91,
         38,
         51,
         -15,
         -60,
         -12,
         17
      };
      _b_e48d31[2] = new byte[]{43, -92, -96, -1, 46, 5, -66, -29, -120, -61, 96, 3, -60, 92};
      _b_e48d31[3] = new byte[]{125, 5, 123, 21, 35, -75, 58, 5, -111, 44, -89, -26, -44, -28, 124, -34, -53, -118, -77, 18, -16, -51, -76, -113};
      _b_e48d31[4] = new byte[]{-48, -113, 0, -85, -43, 41, 3, -71, 97};
      _b_e48d31[5] = new byte[]{-44, 2, -34, -44, -35, -69, -56};
      _b_e48d31[6] = new byte[]{75, 17, -126, 114, 25};
      _b_e48d31[7] = new byte[]{23, 21, 93, -99, 81, -96};
   }

   private void _native_api_14(SlotContent[] var1, Menu var2, Animator var3) {
   }

   private int[] _native_api_15() {
      switch ((467 * 468 & 1) != 0 ? -1058008471 : -2070276799) {
         case -2070276799:
            return this.from;
         case -1058008471:
            throw null;
         default:
            throw null;
      }
   }

   private int[] _native_api_16() {
      switch ((7722 * 7723 & 1) != 0 ? 1060810143 : -1222834376) {
         case -1222834376:
            return this.to;
         case 1060810143:
            throw null;
         default:
            throw null;
      }
   }

   private FrameOpcodes _native_api_17() {
      switch ((4916 * 4917 & 1) != 0 ? -1782134045 : -1336721247) {
         case -1782134045:
            throw null;
         case -1336721247:
            return FrameOpcodes.MOVE;
         default:
            throw null;
      }
   }

   private static String _native_api_18(MoveAnimOpcode var0) {
      switch ((5387 * 5388 & 1) != 0 ? -1188504518 : 244814287) {
         case -1188504518:
            throw null;
         case 244814287:
            String var10000 = _jvm_bridge_21(var0.from);
            String var2 = _jvm_bridge_22(var0.to);
            String var1 = var10000;
            return var1 + new String(new char[]{(char)('껜' ^ '껼')}) + var2;
         default:
            throw null;
      }
   }

   private static Function _jvm_bridge_19() {
      return MoveAnimOpcode::new;
   }

   private static Function _jvm_bridge_20() {
      return var0 -> _native_api_18(var0);
   }

   private static String _jvm_bridge_21(int[] var0) {
      return AnimationUtil.slotsToString(var0);
   }

   private static String _jvm_bridge_22(int[] var0) {
      return AnimationUtil.slotsToString(var0);
   }
}
