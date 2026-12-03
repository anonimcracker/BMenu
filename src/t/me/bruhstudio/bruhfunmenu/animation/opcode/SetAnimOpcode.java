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

public class SetAnimOpcode implements FrameOpcode {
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
   public static final YamlCodec<SetAnimOpcode> CODEC = YamlCodec.STRING.schema(SchemaTypes.STRING_OR_NUMBER).map(_lambda_bridge_6(), _lambda_bridge_7());
   private final String item;
   private final int[] slots;
   private static String[] _c_7b31a = new String[6];
   private static byte[][] _b_fd26e0 = new byte[6][];

   public SetAnimOpcode(String var1) {
      String[] var2 = var1.split(new String(new char[]{(char)(25686 ^ 25718)}));
      this.item = var2[0];
      this.slots = AnimationUtil.readSlots(var2[1]);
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
      _sec_f710a5();
   }

   private static Function _lambda_bridge_6() {
      return _jvm_bridge_17();
   }

   private static Function _lambda_bridge_7() {
      return _jvm_bridge_18();
   }

   private static void _sec_f710a5() {
   }

   private static String _str_82ff4(int var0, int var1) {
      String var2 = _c_7b31a[var0];
      switch (var2 != null ? -144756900 : -1466248857) {
         case -1466248857:
            byte[] var3 = _b_fd26e0[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               108,
               25,
               -49,
               -98,
               113,
               -21,
               -8,
               -44,
               42,
               93,
               64,
               95,
               120,
               51,
               3,
               -122,
               -7,
               -45,
               -63,
               108,
               -20,
               -18,
               -115,
               102,
               -33,
               96,
               20,
               125,
               -74,
               -123,
               -81,
               46
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -712283854 : -1826859430) {
                  case -1826859430:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_7b31a[var0] = var7;
                     return var7;
                  case -712283854:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-648277158) {
                        case -648277158:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case -144756900:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_fd26e0[0] = new byte[]{20, -10, 108, -119, 74, 17, 80, -49, 29, -23, -18, 73, 90, -51};
      _b_fd26e0[1] = new byte[]{49, -28, 78, 27, 52, 18, 45, 81, 119, -75, -48, -44, 57, -58, -126, 19, -22, 41, 85, -23, -77, 7, 10, -17};
      _b_fd26e0[2] = new byte[]{46, -98, 16, -91, 112, 126, 49, -19, 53};
      _b_fd26e0[3] = new byte[]{106, 39, -51, 83, 56, -40, -7};
      _b_fd26e0[4] = new byte[]{37, -106, -78, -11, 44};
      _b_fd26e0[5] = new byte[]{-39, 113, 108, -109, -60, -126};
   }

   private void _native_api_13(SlotContent[] var1, Menu var2, Animator var3) {
      switch ((7222 * 7223 & 1) != 0 ? 1951829455 : 1400988762) {
         case 1400988762:
            String var4 = var2.setPlaceholders(this.item);
            SlotFactory var5 = _jvm_bridge_19(var2.config(), var4, var2);
            switch (var5 == null ? 1634761791 : 614061657) {
               case 614061657:
                  SlotContent var6 = var2.buildSlotContent(var4, var5, SlotBuildReason.ANIMATION_SET);

                  int var7 = switch (var6 != null ? 448298929 : 1026105401) {
                     case 448298929 -> {
                        switch (var6.isVisible(var2) ? 302263310 : -2008853976) {
                           case -2008853976:
                              break;
                           case 302263310:
                              yield (135958570 ^ -135958569) + ((135958570 & -135958569) << 1);
                              switch (1209665425) {
                                 case 1209665425:
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     }
                     case 1026105401 -> (134627503 ^ -134627503) + ((134627503 & -134627503) << 1);
                     default -> throw null;
                  };
                  switch (var7 != 0 ? -215666003 : -1131183296) {
                     case -1131183296:
                        int[] var8 = this.slots;
                        int var9 = var8.length;
                        int var10 = (71954884 ^ -71954884) + ((71954884 & -71954884) << 1);

                        while (true) {
                           switch (var10 < var9 ? 513300922 : -1056816737) {
                              case -1056816737:
                                 return;
                              case 513300922:
                                 int var11 = var8[var10];
                                 SlotContent var12 = var1[var11];
                                 label83:
                                 switch (var12 != null ? -684472632 : 1436908740) {
                                    case -684472632:
                                       switch (!var12.isVisible(var2) ? -1563360193 : 32898570) {
                                          case -1563360193:
                                             break;
                                          case 32898570:
                                             break label83;
                                          default:
                                             throw null;
                                       }
                                    case 1436908740:
                                       var1[var11] = var6;
                                       break;
                                    default:
                                       throw null;
                                 }

                                 var10++;
                                 switch (-446561705) {
                                    case -446561705:
                                       continue;
                                    default:
                                       throw null;
                                 }
                              default:
                                 throw null;
                           }
                        }
                     case -215666003:
                        _jvm_bridge_22(var6, var1, this.slots);
                        switch (1038276130) {
                           case 1038276130:
                              return;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case 1634761791:
                  _jvm_bridge_21(_jvm_bridge_20(var4), var1, this.slots);
                  switch (-1569325884) {
                     case -1569325884:
                        return;
                     default:
                        throw null;
                  }
               default:
                  throw null;
            }
         case 1951829455:
            throw null;
         default:
            throw null;
      }
   }

   private FrameOpcodes _native_api_14() {
      switch ((4904 * 4905 & 1) != 0 ? 786607780 : 1262393250) {
         case 786607780:
            throw null;
         case 1262393250:
            return FrameOpcodes.SET;
         default:
            throw null;
      }
   }

   private void _native_api_15(Consumer<String> var1) {
      switch ((9069 * 9070 & 1) != 0 ? 902383771 : -1753318898) {
         case -1753318898:
            var1.accept(this.item);
            return;
         case 902383771:
            throw null;
         default:
            throw null;
      }
   }

   private static String _native_api_16(SetAnimOpcode var0) {
      switch ((6491 * 6492 & 1) != 0 ? -1456384233 : -2051607707) {
         case -2051607707:
            String var10000 = var0.item;
            String var2 = _jvm_bridge_23(var0.slots);
            String var1 = var10000;
            return var1 + new String(new char[]{(char)(11318 ^ 11286)}) + var2;
         case -1456384233:
            throw null;
         default:
            throw null;
      }
   }

   private static Function _jvm_bridge_17() {
      return SetAnimOpcode::new;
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

   private static void _jvm_bridge_21(SlotContent var0, SlotContent[] var1, int[] var2) {
      AnimationUtil.set(var0, var1, var2);
   }

   private static void _jvm_bridge_22(SlotContent var0, SlotContent[] var1, int[] var2) {
      AnimationUtil.set(var0, var1, var2);
   }

   private static String _jvm_bridge_23(int[] var0) {
      return AnimationUtil.slotsToString(var0);
   }
}
