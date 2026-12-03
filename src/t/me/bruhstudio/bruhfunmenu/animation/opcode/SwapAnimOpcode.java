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

public class SwapAnimOpcode implements FrameOpcode {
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
   public static final YamlCodec<SwapAnimOpcode> CODEC = YamlCodec.STRING.schema(SchemaTypes.STRING_OR_NUMBER).map(_lambda_bridge_7(), _lambda_bridge_8());
   private final int[] from;
   private final int[] to;
   private static String[] _c_35d76a = new String[8];
   private static byte[][] _b_7a7821 = new byte[8][];

   public SwapAnimOpcode(String var1) {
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
      _sec_80adc();
   }

   private static Function _lambda_bridge_7() {
      return _jvm_bridge_19();
   }

   private static Function _lambda_bridge_8() {
      return _jvm_bridge_20();
   }

   private static void _sec_80adc() {
   }

   private static String _str_c66a7a(int var0, int var1) {
      String var2 = _c_35d76a[var0];
      switch (var2 != null ? -1043567496 : -669464760) {
         case -1043567496:
            return var2;
         case -669464760:
            byte[] var3 = _b_7a7821[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -26,
               101,
               109,
               97,
               114,
               85,
               -103,
               34,
               -83,
               -96,
               45,
               -86,
               -122,
               -32,
               18,
               114,
               105,
               120,
               55,
               71,
               -14,
               27,
               42,
               -42,
               -58,
               127,
               86,
               18,
               -72,
               -20,
               121,
               20
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -582156887 : 1838845974) {
                  case -582156887:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-1796907234) {
                        case -1796907234:
                           continue;
                        default:
                           throw null;
                     }
                  case 1838845974:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_35d76a[var0] = var7;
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
      _b_7a7821[0] = new byte[]{
         81,
         -104,
         73,
         -113,
         -59,
         -119,
         -67,
         -54,
         27,
         64,
         9,
         79,
         48,
         6,
         55,
         -96,
         -34,
         -83,
         19,
         -87,
         -75,
         -83,
         95,
         86,
         26,
         -56,
         28,
         -109,
         93,
         91,
         51,
         -108,
         51,
         34,
         -66,
         87,
         103,
         93,
         0,
         85,
         -22,
         23,
         97,
         -38,
         -58,
         -13,
         -119,
         5,
         46,
         -49,
         119,
         -57,
         43,
         -84,
         101,
         86,
         23,
         -56,
         31,
         -110,
         97,
         -85,
         92,
         -59,
         81,
         -68,
         73,
         -125,
         -59,
         -115,
         -67,
         -62,
         26,
         115,
         9,
         74,
         48,
         5,
         55,
         -82,
         32
      };
      _b_7a7821[1] = new byte[]{
         -104,
         -128,
         126,
         18,
         12,
         -100,
         -118,
         89,
         -45,
         103,
         63,
         -27,
         -7,
         22,
         -15,
         -101,
         -95,
         119,
         -101,
         -28,
         123,
         70,
         57,
         -96,
         -72,
         -71,
         69,
         100,
         54,
         -74,
         -50,
         -75,
         111,
         56,
         126,
         29,
         13,
         -93,
         -117,
         105,
         -45,
         99,
         62,
         -48,
         -7,
         18,
         0,
         62,
         -25,
         -43,
         67,
         89,
         -20,
         70,
         57,
         -89,
         -71,
         -126,
         69,
         105,
         -58,
         37,
         106,
         111,
         -104,
         -93,
         127,
         36,
         -4,
         -8,
         -26,
         60,
         -77,
         12,
         111,
         -75,
         -87,
         77,
         105,
         108,
         117,
         -43,
         68,
         -89
      };
      _b_7a7821[2] = new byte[]{27, -32, -112, 104, -52, -59, 111, 39, 31, 126, -35, -94, 33, 116};
      _b_7a7821[3] = new byte[]{-113, 100, 75, -126, 3, 80, -21, -63, -60, -76, 26, 71, -13, -23, 52, -127, 78, 126, 4, -92, -103, 14, 10, 57};
      _b_7a7821[4] = new byte[]{-85, 104, 53, 60, 124, 74, -41, 125, -67};
      _b_7a7821[5] = new byte[]{42, 69, -24, 67, -15, 120, 31};
      _b_7a7821[6] = new byte[]{-108, 68, -73, -27, 20};
      _b_7a7821[7] = new byte[]{-30, -71, 105, 10, 118, -120};
   }

   private void _native_api_14(SlotContent[] var1, Menu var2, Animator var3) {
      label90: {
         int var4;

         var4_1 = switch ((8422 * 8423 & 1) != 0 ? 736637337 : -1015985240) {
            case -1015985240 -> {
               switch (this.from.length != this.to.length ? -2053039395 : -1981800345) {
                  case -2053039395:
                     throw new IllegalArgumentException(_str_c66a7a(0, 1358194535));
                  case -1981800345:
                     yield (141685525 ^ -141685525) + ((141685525 & -141685525) << 1);

                     while (true) {
                        switch (var4 < this.from.length ? 1610982974 : -998560361) {
                           case -998560361:
                              return;
                           case 1610982974:
                              int var5 = this.from[var4];
                              int var6 = this.to[var4];
                              switch (var5 >= 0 ? -1182587858 : 1929497796) {
                                 case -1182587858:
                                    switch (var5 < var1.length ? -1574502840 : -1185600153) {
                                       case -1574502840:
                                          switch (var6 >= 0 ? -2074414300 : 1820808419) {
                                             case -2074414300:
                                                switch (var6 >= var1.length ? 1867343123 : 1108827424) {
                                                   case 1108827424:
                                                      var1[var6] = var1[var5];
                                                      var1[var5] = null;
                                                      var4++;
                                                      switch (515060476) {
                                                         case 515060476:
                                                            continue;
                                                         default:
                                                            throw null;
                                                      }
                                                   case 1867343123:
                                                      break;
                                                   default:
                                                      throw null;
                                                }
                                             case 1820808419:
                                                break;
                                             default:
                                                throw null;
                                          }
                                       case -1185600153:
                                          break;
                                       default:
                                          throw null;
                                    }
                                 case 1929497796:
                                    throw new IndexOutOfBoundsException(_str_c66a7a(1, -826049106));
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
            case 736637337 -> throw null;
            default -> throw null;
         };
      }
   }

   private int[] _native_api_15() {
      switch ((2779 * 2780 & 1) != 0 ? -675946719 : 869938577) {
         case -675946719:
            throw null;
         case 869938577:
            return this.from;
         default:
            throw null;
      }
   }

   private int[] _native_api_16() {
      switch ((133 * 134 & 1) != 0 ? 144197248 : -532858340) {
         case -532858340:
            return this.to;
         case 144197248:
            throw null;
         default:
            throw null;
      }
   }

   private FrameOpcodes _native_api_17() {
      switch ((4864 * 4865 & 1) != 0 ? -622066646 : -47082163) {
         case -622066646:
            throw null;
         case -47082163:
            return FrameOpcodes.SWAP;
         default:
            throw null;
      }
   }

   private static String _native_api_18(SwapAnimOpcode var0) {
      switch ((842 * 843 & 1) != 0 ? 1970406027 : 1630061112) {
         case 1630061112:
            String var10000 = _jvm_bridge_21(var0.from);
            String var2 = _jvm_bridge_22(var0.to);
            String var1 = var10000;
            return var1 + new String(new char[]{(char)(21767 ^ 21799)}) + var2;
         case 1970406027:
            throw null;
         default:
            throw null;
      }
   }

   private static Function _jvm_bridge_19() {
      return SwapAnimOpcode::new;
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
