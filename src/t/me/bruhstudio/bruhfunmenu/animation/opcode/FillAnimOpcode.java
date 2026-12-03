package t.me.bruhstudio.bruhfunmenu.animation.opcode;

import dev.by1337.yaml.codec.YamlCodec;
import dev.by1337.yaml.codec.schema.SchemaTypes;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.function.Consumer;
import java.util.function.Function;
import org.jetbrains.annotations.Nullable;
import t.me.bruhstudio.bruhfunmenu.animation.Animator;
import t.me.bruhstudio.bruhfunmenu.animation.FrameOpcode;
import t.me.bruhstudio.bruhfunmenu.animation.FrameOpcodes;
import t.me.bruhstudio.bruhfunmenu.loader.MenuConfig;
import t.me.bruhstudio.bruhfunmenu.menu.Menu;
import t.me.bruhstudio.bruhfunmenu.slot.SlotBuildReason;
import t.me.bruhstudio.bruhfunmenu.slot.SlotContent;
import t.me.bruhstudio.bruhfunmenu.slot.SlotFactory;

public class FillAnimOpcode implements FrameOpcode {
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
   public static final YamlCodec<FillAnimOpcode> CODEC = YamlCodec.STRING.schema(SchemaTypes.STRING_OR_NUMBER).map(_lambda_bridge_6(), _lambda_bridge_7());
   private static final int[] EMPTY_ARRAY = new int[0];
   private final String item;
   private static String[] _c_7df18b = new String[6];
   private static byte[][] _b_d23c4b = new byte[6][];

   public FillAnimOpcode(String var1) {
      this.item = var1;
   }

   @Override
   public void apply(SlotContent[] var1, Menu var2, Animator var3) {
      this._native_api_13(var1, var2, var3);
   }

   @Nullable
   @Override
   public FrameOpcodes type() {
      return this._native_api_14();
   }

   @Override
   public void visitItemIds(Consumer<String> var1) {
      this._native_api_15(var1);
   }

   static {
      _str_chunk_0();
      _sec_47290a();
   }

   private static Function _lambda_bridge_6() {
      return _jvm_bridge_17();
   }

   private static Function _lambda_bridge_7() {
      return _jvm_bridge_18();
   }

   private static void _sec_47290a() {
   }

   private static String _str_45a864(int var0, int var1) {
      String var2 = _c_7df18b[var0];
      switch (var2 != null ? 2022405746 : -953478850) {
         case -953478850:
            byte[] var3 = _b_d23c4b[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               25,
               -11,
               99,
               23,
               25,
               25,
               -42,
               71,
               121,
               -100,
               -115,
               20,
               72,
               -8,
               80,
               97,
               -21,
               -21,
               103,
               -58,
               -115,
               21,
               82,
               25,
               -21,
               64,
               -52,
               -72,
               84,
               -49,
               -23,
               -36
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 1875840504 : -803467010) {
                  case -803467010:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_7df18b[var0] = var7;
                     return var7;
                  case 1875840504:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-784468243) {
                        case -784468243:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case 2022405746:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_d23c4b[0] = new byte[]{16, -39, -48, 41, 83, 32, 110, 117, 63, -21, 51, 43, 27, -59};
      _b_d23c4b[1] = new byte[]{-104, 52, -14, -69, -128, -36, 19, -21, -8, 72, 13, -74, -43, 49, -63, -35, 36, 45, -29, 106, 14, -64, -59, -71};
      _b_d23c4b[2] = new byte[]{105, -63, -81, 5, 42, 63, 12, 87, 84};
      _b_d23c4b[3] = new byte[]{-71, -89, 113, -13, -10, 70, -57};
      _b_d23c4b[4] = new byte[]{-34, -80, 15, 85, -54};
      _b_d23c4b[5] = new byte[]{76, 92, -47, 51, 76, -79};
   }

   private void _native_api_13(SlotContent[] var1, Menu var2, Animator var3) {
      switch ((344 * 345 & 1) != 0 ? -1238299098 : 689742074) {
         case -1238299098:
            throw null;
         case 689742074:
            String var4 = var2.setPlaceholders(this.item);
            SlotFactory var5 = _jvm_bridge_19(var2.config(), var4, var2);

            Arrays.fill(var1, switch (var5 == null ? -184558240 : -1432384538) {
               case -1432384538 -> var2.buildSlotContent(var4, var5, SlotBuildReason.ANIMATION_FILL);
               case -184558240 -> {
                  yield _jvm_bridge_20(var4);
                  switch (528328814) {
                     case 528328814:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            });
            return;
         default:
            throw null;
      }
   }

   private FrameOpcodes _native_api_14() {
      switch ((2468 * 2469 & 1) != 0 ? -1052847576 : -624044521) {
         case -1052847576:
            throw null;
         case -624044521:
            return FrameOpcodes.FILL;
         default:
            throw null;
      }
   }

   private void _native_api_15(Consumer<String> var1) {
      switch ((3868 * 3869 & 1) != 0 ? 305609675 : -1100469831) {
         case -1100469831:
            var1.accept(this.item);
            return;
         case 305609675:
            throw null;
         default:
            throw null;
      }
   }

   private static String _native_api_16(FillAnimOpcode var0) {
      switch ((3713 * 3714 & 1) != 0 ? -1764225778 : 2007869766) {
         case -1764225778:
            throw null;
         case 2007869766:
            return var0.item;
         default:
            throw null;
      }
   }

   private static Function _jvm_bridge_17() {
      return FillAnimOpcode::new;
   }

   private static Function _jvm_bridge_18() {
      return var0 -> _native_api_16(var0);
   }

   private static SlotFactory _jvm_bridge_19(MenuConfig var0, String var1, Menu var2) {
      return var0.resolveSlotBuilder(var1, var2);
   }

   private static SlotContent _jvm_bridge_20(String var0) {
      return SlotContent.ofMaterial(var0);
   }
}
