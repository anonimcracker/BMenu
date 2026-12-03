package t.me.bruhstudio.bruhfunmenu.animation.opcode;

import dev.by1337.yaml.codec.YamlCodec;
import dev.by1337.yaml.codec.schema.SchemaTypes;
import java.nio.charset.StandardCharsets;
import java.util.function.Consumer;
import java.util.function.Function;
import org.jetbrains.annotations.Nullable;
import t.me.bruhstudio.bruhfunmenu.animation.Animator;
import t.me.bruhstudio.bruhfunmenu.animation.FrameOpcode;
import t.me.bruhstudio.bruhfunmenu.animation.FrameOpcodes;
import t.me.bruhstudio.bruhfunmenu.animation.util.AnimationUtil;
import t.me.bruhstudio.bruhfunmenu.loader.MenuConfig;
import t.me.bruhstudio.bruhfunmenu.menu.Menu;
import t.me.bruhstudio.bruhfunmenu.slot.SlotBuildReason;
import t.me.bruhstudio.bruhfunmenu.slot.SlotContent;
import t.me.bruhstudio.bruhfunmenu.slot.SlotFactory;

public class SetIfEmptyAnimOpcode implements FrameOpcode {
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
   public static final YamlCodec<SetIfEmptyAnimOpcode> CODEC = YamlCodec.STRING
      .schema(SchemaTypes.STRING_OR_NUMBER)
      .map(_lambda_bridge_7(), _lambda_bridge_8());
   private final String item;
   private final int[] slots;
   private static String[] _c_b86d8b = new String[6];
   private static byte[][] _b_88fa97 = new byte[6][];

   public SetIfEmptyAnimOpcode(String var1) {
      String[] var2 = var1.split(new String(new char[]{(char)('莶' ^ '莖')}));
      this.item = var2[0];
      this.slots = AnimationUtil.readSlots(var2[1]);
   }

   @Override
   public void apply(SlotContent[] var1, Menu var2, Animator var3) {
      this._native_api_14(var1, var2, var3);
   }

   public static void setIfEmpty(@Nullable SlotContent var0, SlotContent[] var1, int[] var2) {
      _native_api_15(var0, var1, var2);
   }

   @Nullable
   @Override
   public FrameOpcodes type() {
      return this._native_api_16();
   }

   @Override
   public void visitItemIds(Consumer<String> var1) {
      this._native_api_17(var1);
   }

   static {
      _str_chunk_0();
      _sec_48a5bc();
   }

   private static Function _lambda_bridge_7() {
      return _jvm_bridge_19();
   }

   private static Function _lambda_bridge_8() {
      return _jvm_bridge_20();
   }

   private static void _sec_48a5bc() {
   }

   private static String _str_9ab7f8(int var0, int var1) {
      String var2 = _c_b86d8b[var0];
      switch (var2 != null ? 1719888807 : 511516056) {
         case 511516056:
            byte[] var3 = _b_88fa97[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               40, 70, 9, -127, -123, 94, -119, 71, 107, -60, 28, 9, 12, 118, 43, -37, -5, 7, 92, -43, -16, 6, -109, 79, -82, -64, 96, 111, -16, 30, 127, -4
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 1912150441 : -2041263931) {
                  case -2041263931:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_b86d8b[var0] = var7;
                     return var7;
                  case 1912150441:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (1067498854) {
                        case 1067498854:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case 1719888807:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_88fa97[0] = new byte[]{3, 52, 97, -91, -19, 57, -22, 111, 15, -19, 121, 44, 125, 21};
      _b_88fa97[1] = new byte[]{-46, -34, 68, 55, 103, -62, -112, -15, -111, 73, 64, -79, -22, -26, 102, 125, 79, -104, 4, 99, 8, -118, -40, -11};
      _b_88fa97[2] = new byte[]{-56, 10, 27, -119, 38, 0, -115, 77, -42};
      _b_88fa97[3] = new byte[]{-6, -4, -59, 127, 24, -23, 70};
      _b_88fa97[4] = new byte[]{20, 29, -71, -39, -83};
      _b_88fa97[5] = new byte[]{49, 19, 97, -65, -100, 10};
   }

   private void _native_api_14(SlotContent[] var1, Menu var2, Animator var3) {
      switch ((8976 * 8977 & 1) != 0 ? 1394166153 : -211716910) {
         case -211716910:
            String var4 = var2.setPlaceholders(this.item);
            SlotFactory var5 = _jvm_bridge_21(var2.config(), var4, var2);
            switch (var5 == null ? 461958745 : -421955190) {
               case -421955190:
                  SlotContent var6 = var2.buildSlotContent(var4, var5, SlotBuildReason.ANIMATION_SET_IF_EMPTY);
                  switch (var6 != null ? 1418434047 : -435591006) {
                     case -435591006:
                        return;
                     case 1418434047:
                        _jvm_bridge_24(var6, var1, this.slots);
                        return;
                     default:
                        throw null;
                  }
               case 461958745:
                  _jvm_bridge_23(_jvm_bridge_22(var4), var1, this.slots);
                  switch (1156904433) {
                     case 1156904433:
                        return;
                     default:
                        throw null;
                  }
               default:
                  throw null;
            }
         case 1394166153:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_15(SlotContent var0, SlotContent[] var1, int[] var2) {
      switch ((9418 * 9419 & 1) != 0 ? 1852348287 : 681067343) {
         case 681067343:
            int[] var3 = var2;
            int var4 = var2.length;
            int var5 = -174066082 + 174066082;

            while (true) {
               switch (var5 < var4 ? 1276707414 : -1734829702) {
                  case -1734829702:
                     return;
                  case 1276707414:
                     int var6 = var3[var5];
                     switch (var1[var6] == null ? 667459705 : 1092618457) {
                        case 667459705:
                           var1[var6] = var0;
                        case 1092618457:
                           break;
                        default:
                           throw null;
                     }

                     var5++;
                     switch (-1784610204) {
                        case -1784610204:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case 1852348287:
            throw null;
         default:
            throw null;
      }
   }

   private FrameOpcodes _native_api_16() {
      switch ((8379 * 8380 & 1) != 0 ? -80194500 : 1757892625) {
         case -80194500:
            throw null;
         case 1757892625:
            return FrameOpcodes.SET_IF_EMPTY;
         default:
            throw null;
      }
   }

   private void _native_api_17(Consumer<String> var1) {
      switch ((7093 * 7094 & 1) != 0 ? -1059430342 : 916600034) {
         case -1059430342:
            throw null;
         case 916600034:
            var1.accept(this.item);
            return;
         default:
            throw null;
      }
   }

   private static String _native_api_18(SetIfEmptyAnimOpcode var0) {
      switch ((3117 * 3118 & 1) != 0 ? 227654978 : 1582699103) {
         case 227654978:
            throw null;
         case 1582699103:
            String var10000 = var0.item;
            String var2 = _jvm_bridge_25(var0.slots);
            String var1 = var10000;
            return var1 + new String(new char[]{(char)('薣' ^ '薃')}) + var2;
         default:
            throw null;
      }
   }

   private static Function _jvm_bridge_19() {
      return SetIfEmptyAnimOpcode::new;
   }

   private static Function _jvm_bridge_20() {
      return var0 -> _native_api_18(var0);
   }

   private static SlotFactory _jvm_bridge_21(MenuConfig var0, String var1, Menu var2) {
      return var0.resolveSlotBuilder(var1, var2);
   }

   private static SlotContent _jvm_bridge_22(String var0) {
      return SlotContent.ofMaterial(var0);
   }

   private static void _jvm_bridge_23(SlotContent var0, SlotContent[] var1, int[] var2) {
      setIfEmpty(var0, var1, var2);
   }

   private static void _jvm_bridge_24(SlotContent var0, SlotContent[] var1, int[] var2) {
      setIfEmpty(var0, var1, var2);
   }

   private static String _jvm_bridge_25(int[] var0) {
      return AnimationUtil.slotsToString(var0);
   }
}
