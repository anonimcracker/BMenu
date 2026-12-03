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

public class DynamicAnimOpcode implements FrameOpcode {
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
   public static final YamlCodec<DynamicAnimOpcode> CODEC = YamlCodec.STRING.schema(SchemaTypes.STRING_OR_NUMBER).map(_lambda_bridge_6(), _lambda_bridge_7());
   private final String item;
   private final int[] slots;
   private static String[] _c_d75ff9 = new String[6];
   private static byte[][] _b_d9031c = new byte[6][];

   public DynamicAnimOpcode(String var1) {
      String[] var2 = var1.split(new String(new char[]{(char)('뗉' ^ '뗩')}));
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
      _sec_984646();
   }

   private static Function _lambda_bridge_6() {
      return _jvm_bridge_17();
   }

   private static Function _lambda_bridge_7() {
      return _jvm_bridge_18();
   }

   private static void _sec_984646() {
   }

   private static String _str_ea2fe6(int var0, int var1) {
      String var2 = _c_d75ff9[var0];
      switch (var2 != null ? 1197655470 : 1939729682) {
         case 1197655470:
            return var2;
         case 1939729682:
            byte[] var3 = _b_d9031c[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               82,
               -113,
               -43,
               -65,
               39,
               126,
               -125,
               -116,
               -63,
               -23,
               -37,
               111,
               -5,
               76,
               -47,
               32,
               69,
               -103,
               103,
               -107,
               -115,
               45,
               -41,
               -44,
               -76,
               52,
               -65,
               78,
               -5,
               48,
               -48,
               -107
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 2111371635 : 772467539) {
                  case 772467539:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_d75ff9[var0] = var7;
                     return var7;
                  case 2111371635:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-1914168333) {
                        case -1914168333:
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
      _b_d9031c[0] = new byte[]{-82, 36, -52, -25, -104, -64, -111, -40, 114, 25, -49, 54, 93, -10};
      _b_d9031c[1] = new byte[]{18, -69, -24, 117, 127, 78, -22, 70, -127, -56, -9, -85, -89, 112, -20, -6, 75, -86, 79, 95, -49, 13, -20, 18};
      _b_d9031c[2] = new byte[]{45, -74, -74, -53, 27, 85, -10, -6, -29};
      _b_d9031c[3] = new byte[]{-119, -60, 105, 61, -77, 56, 60};
      _b_d9031c[4] = new byte[]{-118, 106, 18, -101, -21};
      _b_d9031c[5] = new byte[]{57, -48, -54, -3, 76, 32};
   }

   private void _native_api_13(SlotContent[] var1, Menu var2, Animator var3) {
      switch ((848 * 849 & 1) != 0 ? -1524725013 : -1676172241) {
         case -1676172241:
            String var4 = var2.setPlaceholders(this.item);
            SlotFactory var5 = _jvm_bridge_19(var2.config(), var4, var2);
            switch (var5 != null ? 35767294 : -1956934184) {
               case -1956934184:
                  return;
               case 35767294:
                  int[] var6 = this.slots;
                  int var7 = var6.length;
                  int var8 = (98315013 ^ -98315013) + ((98315013 & -98315013) << 1);

                  while (true) {
                     switch (var8 < var7 ? 274108213 : -598077976) {
                        case -598077976:
                           return;
                        case 274108213:
                           int var9 = var6[var8];
                           switch (var9 >= 0 ? -35571696 : -177718164) {
                              case -35571696:
                                 label56:
                                 switch (var9 < var1.length ? 1836119201 : 1521510505) {
                                    case 1521510505:
                                       break;
                                    case 1836119201:
                                       SlotContent var10 = var2.buildSlotContent(var4, var5, SlotBuildReason.ANIMATION_SET, var9);
                                       switch (var10 != null ? -174799717 : 128532066) {
                                          case -174799717:
                                             switch (var10.isVisible(var2) ? 179472890 : 68092502) {
                                                case 68092502:
                                                   break label56;
                                                case 179472890:
                                                   var1[var9] = var10;
                                                   break label56;
                                                default:
                                                   throw null;
                                             }
                                          case 128532066:
                                             break label56;
                                          default:
                                             throw null;
                                       }
                                    default:
                                       throw null;
                                 }
                              case -177718164:
                                 var8++;
                                 switch (-379073370) {
                                    case -379073370:
                                       continue;
                                    default:
                                       throw null;
                                 }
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
         case -1524725013:
            throw null;
         default:
            throw null;
      }
   }

   private FrameOpcodes _native_api_14() {
      switch ((7589 * 7590 & 1) != 0 ? -354521129 : -1315731712) {
         case -1315731712:
            return FrameOpcodes.DYNAMIC;
         case -354521129:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_15(Consumer<String> var1) {
      switch ((8487 * 8488 & 1) != 0 ? -1462362488 : -1776580989) {
         case -1776580989:
            var1.accept(this.item);
            return;
         case -1462362488:
            throw null;
         default:
            throw null;
      }
   }

   private static String _native_api_16(DynamicAnimOpcode var0) {
      switch ((991 * 992 & 1) != 0 ? -1093353963 : 2045099037) {
         case -1093353963:
            throw null;
         case 2045099037:
            String var10000 = var0.item;
            String var2 = _jvm_bridge_20(var0.slots);
            String var1 = var10000;
            return var1 + new String(new char[]{(char)(24887 ^ 24855)}) + var2;
         default:
            throw null;
      }
   }

   private static Function _jvm_bridge_17() {
      return DynamicAnimOpcode::new;
   }

   private static Function _jvm_bridge_18() {
      return var0 -> _native_api_16(var0);
   }

   private static SlotFactory _jvm_bridge_19(MenuConfig var0, String var1, Menu var2) {
      return var0.resolveSlotBuilder(var1, var2);
   }

   private static String _jvm_bridge_20(int[] var0) {
      return AnimationUtil.slotsToString(var0);
   }
}
