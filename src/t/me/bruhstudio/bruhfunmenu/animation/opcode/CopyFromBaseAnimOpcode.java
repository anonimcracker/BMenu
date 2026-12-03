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

public class CopyFromBaseAnimOpcode implements FrameOpcode {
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
   public static final YamlCodec<CopyFromBaseAnimOpcode> CODEC = YamlCodec.STRING
      .schema(SchemaTypes.STRING_OR_NUMBER)
      .map(_lambda_bridge_7(), _lambda_bridge_8());
   private final int[] src;
   private final int[] dest;
   private static String[] _c_75fe04 = new String[6];
   private static byte[][] _b_4e50db = new byte[6][];

   public CopyFromBaseAnimOpcode(String var1) {
      int[][] var2 = AnimationUtil.parsePairSlots(var1);
      this.src = var2[0];
      this.dest = var2[1];
      if (this.src.length == 0) {
         throw new IllegalArgumentException(
            new String(
               new char[]{
                  (char)(12721 ^ 12738),
                  (char)(4886 ^ 4964),
                  (char)('\ua637' ^ 'Ꙕ'),
                  (char)(8478 ^ 8510),
                  (char)(4609 ^ 4704),
                  (char)('땹' ^ '딋'),
                  (char)('ꔨ' ^ 'ꕚ'),
                  (char)(28942 ^ 29039),
                  (char)(22554 ^ 22627),
                  (char)(11399 ^ 11431),
                  (char)(20891 ^ 20978),
                  (char)(8114 ^ 8129),
                  (char)('멱' ^ '멑'),
                  (char)(22893 ^ 22792),
                  (char)('삋' ^ '샦'),
                  (char)('빈' ^ '븸'),
                  (char)(30920 ^ 30908),
                  (char)(28609 ^ 28600)
               }
            )
         );
      }
   }

   @Override
   public void apply(SlotContent[] var1, Menu var2, Animator var3) {
      this._native_api_14(var1, var2, var3);
   }

   public int[] getSrc() {
      return this._native_api_15();
   }

   public int[] getDest() {
      return this._native_api_16();
   }

   @Nullable
   @Override
   public FrameOpcodes type() {
      return this._native_api_17();
   }

   static {
      _str_chunk_0();
      _sec_856e28();
   }

   private static Function _lambda_bridge_7() {
      return _jvm_bridge_19();
   }

   private static Function _lambda_bridge_8() {
      return _jvm_bridge_20();
   }

   private static void _sec_856e28() {
   }

   private static String _str_ecebd8(int var0, int var1) {
      String var2 = _c_75fe04[var0];
      switch (var2 != null ? -494739474 : 1930802845) {
         case -494739474:
            return var2;
         case 1930802845:
            byte[] var3 = _b_4e50db[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -63,
               -127,
               6,
               123,
               -84,
               26,
               -97,
               -56,
               -45,
               56,
               26,
               -101,
               -59,
               122,
               102,
               -57,
               -126,
               -128,
               -115,
               54,
               76,
               114,
               50,
               108,
               3,
               -77,
               106,
               -120,
               47,
               69,
               -51,
               106
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -11741505 : -1476213862) {
                  case -1476213862:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_75fe04[var0] = var7;
                     return var7;
                  case -11741505:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-548735155) {
                        case -548735155:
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
      _b_4e50db[0] = new byte[]{-93, 112, -87, 64, -115, -2, 59, -1, -2, -110, -72, -95, -3, -102};
      _b_4e50db[1] = new byte[]{52, 28, -115, -46, 65, -125, 64, 97, 38, -80, -128, 60, 44, -17, -19, 126, 57, 26, 19, -97, -69, -5, -65, -55};
      _b_4e50db[2] = new byte[]{-95, -126, -45, 108, -113, 11, 92, -35, -18};
      _b_4e50db[3] = new byte[]{-79, 18, 12, -102, -109, -124, -106};
      _b_4e50db[4] = new byte[]{-12, -58, 115, 60, -115};
      _b_4e50db[5] = new byte[]{69, -12, -84, 90, 40, 110};
   }

   private void _native_api_14(SlotContent[] var1, Menu var2, Animator var3) {
      switch ((6894 * 6895 & 1) != 0 ? -708346274 : -83408543) {
         case -708346274:
            throw null;
         case -83408543:
            SlotContent[] var4 = var2.matrix();
            int var5 = (56869691 ^ -56869691) + ((56869691 & -56869691) << 1);
            int[] var6 = this.dest;
            int var7 = var6.length;
            int var8 = -123612059 + 123612059;

            while (true) {
               switch (var8 < var7 ? 1432397159 : -969581335) {
                  case -969581335:
                     return;
                  case 1432397159:
                     int var9 = var6[var8];
                     int var10 = this.src[var5];
                     switch (var10 >= 0 ? -1560562251 : 2060948981) {
                        case -1560562251:
                           switch (var10 < var1.length ? 989784056 : -496567607) {
                              case -496567607:
                                 break;
                              case 989784056:
                                 switch (var9 >= 0 ? 353305629 : 1777459219) {
                                    case 353305629:
                                       switch (var9 >= var1.length ? -1944428610 : -2016683230) {
                                          case -2016683230:
                                             var1[var9] = var4[var10];
                                             switch (var5 < this.src.length - ((33144633 ^ -33144632) + ((33144633 & -33144632) << 1)) ? 144245862 : 780541794) {
                                                case 144245862:
                                                   var5++;
                                                case 780541794:
                                                   var8++;
                                                   switch (-164520717) {
                                                      case -164520717:
                                                         continue;
                                                      default:
                                                         throw null;
                                                   }
                                                default:
                                                   throw null;
                                             }
                                          case -1944428610:
                                             throw new IndexOutOfBoundsException(
                                                new String(
                                                   new char[]{
                                                      (char)(24040 ^ 23024),
                                                      (char)('酹' ^ '镄'),
                                                      (char)('ꫮ' ^ '껚'),
                                                      (char)('霾' ^ '錋'),
                                                      (char)('쿴' ^ '쯎'),
                                                      (char)(18204 ^ 17245),
                                                      (char)('툧' ^ '홬'),
                                                      (char)('ꮺ' ^ 'ꮚ'),
                                                      (char)(11823 ^ 11784),
                                                      (char)(26127 ^ 26217),
                                                      (char)('薄' ^ '藶'),
                                                      (char)(5811 ^ 5852),
                                                      (char)('鵽' ^ '鴐'),
                                                      (char)(21581 ^ 21610),
                                                      (char)(21374 ^ 21342),
                                                      (char)(17096 ^ 18160),
                                                      (char)(15638 ^ 14637),
                                                      (char)(8851 ^ 9899),
                                                      (char)('픎' ^ '픮'),
                                                      (char)('邽' ^ '邚'),
                                                      (char)('都' ^ '邉'),
                                                      (char)('렯' ^ '례'),
                                                      (char)('\ue0f9' ^ '\ue0de'),
                                                      (char)(16904 ^ 16936),
                                                      (char)(27793 ^ 26787),
                                                      (char)(10057 ^ 8962),
                                                      (char)('끼' ^ '됹'),
                                                      (char)(8225 ^ 9247),
                                                      (char)('뉽' ^ '뙉'),
                                                      (char)(20762 ^ 21845),
                                                      (char)(8110 ^ 7148),
                                                      (char)('\ue4e6' ^ '\ue4c6'),
                                                      (char)(22056 ^ 21023),
                                                      (char)(21493 ^ 22469),
                                                      (char)('\udee1' ^ '\udec1'),
                                                      (char)(15235 ^ 16316),
                                                      (char)('\udd30' ^ '\ud970'),
                                                      (char)('\udacd' ^ '\udef8'),
                                                      (char)('\uebb6' ^ '\uef82'),
                                                      (char)('鈡' ^ '阔'),
                                                      (char)('틤' ^ '훟'),
                                                      (char)('\ue60b' ^ '\ue240'),
                                                      (char)('뵯' ^ '뵏'),
                                                      (char)('ꊐ' ^ 'ꚬ'),
                                                      (char)('쁒' ^ '쑧'),
                                                      (char)(6088 ^ 5109),
                                                      (char)('\uefd9' ^ '\ueb97'),
                                                      (char)('ꭙ' ^ 'ꭷ')
                                                   }
                                                )
                                             );
                                          default:
                                             throw null;
                                       }
                                    case 1777459219:
                                       throw new IndexOutOfBoundsException(
                                          new String(
                                             new char[]{
                                                (char)(24040 ^ 23024),
                                                (char)('酹' ^ '镄'),
                                                (char)('ꫮ' ^ '껚'),
                                                (char)('霾' ^ '錋'),
                                                (char)('쿴' ^ '쯎'),
                                                (char)(18204 ^ 17245),
                                                (char)('툧' ^ '홬'),
                                                (char)('ꮺ' ^ 'ꮚ'),
                                                (char)(11823 ^ 11784),
                                                (char)(26127 ^ 26217),
                                                (char)('薄' ^ '藶'),
                                                (char)(5811 ^ 5852),
                                                (char)('鵽' ^ '鴐'),
                                                (char)(21581 ^ 21610),
                                                (char)(21374 ^ 21342),
                                                (char)(17096 ^ 18160),
                                                (char)(15638 ^ 14637),
                                                (char)(8851 ^ 9899),
                                                (char)('픎' ^ '픮'),
                                                (char)('邽' ^ '邚'),
                                                (char)('都' ^ '邉'),
                                                (char)('렯' ^ '례'),
                                                (char)('\ue0f9' ^ '\ue0de'),
                                                (char)(16904 ^ 16936),
                                                (char)(27793 ^ 26787),
                                                (char)(10057 ^ 8962),
                                                (char)('끼' ^ '됹'),
                                                (char)(8225 ^ 9247),
                                                (char)('뉽' ^ '뙉'),
                                                (char)(20762 ^ 21845),
                                                (char)(8110 ^ 7148),
                                                (char)('\ue4e6' ^ '\ue4c6'),
                                                (char)(22056 ^ 21023),
                                                (char)(21493 ^ 22469),
                                                (char)('\udee1' ^ '\udec1'),
                                                (char)(15235 ^ 16316),
                                                (char)('\udd30' ^ '\ud970'),
                                                (char)('\udacd' ^ '\udef8'),
                                                (char)('\uebb6' ^ '\uef82'),
                                                (char)('鈡' ^ '阔'),
                                                (char)('틤' ^ '훟'),
                                                (char)('\ue60b' ^ '\ue240'),
                                                (char)('뵯' ^ '뵏'),
                                                (char)('ꊐ' ^ 'ꚬ'),
                                                (char)('쁒' ^ '쑧'),
                                                (char)(6088 ^ 5109),
                                                (char)('\uefd9' ^ '\ueb97'),
                                                (char)('ꭙ' ^ 'ꭷ')
                                             }
                                          )
                                       );
                                    default:
                                       throw null;
                                 }
                              default:
                                 throw null;
                           }
                        case 2060948981:
                           throw new IndexOutOfBoundsException(
                              new String(
                                 new char[]{
                                    (char)(24040 ^ 23024),
                                    (char)('酹' ^ '镄'),
                                    (char)('ꫮ' ^ '껚'),
                                    (char)('霾' ^ '錋'),
                                    (char)('쿴' ^ '쯎'),
                                    (char)(18204 ^ 17245),
                                    (char)('툧' ^ '홬'),
                                    (char)('ꮺ' ^ 'ꮚ'),
                                    (char)(11823 ^ 11784),
                                    (char)(26127 ^ 26217),
                                    (char)('薄' ^ '藶'),
                                    (char)(5811 ^ 5852),
                                    (char)('鵽' ^ '鴐'),
                                    (char)(21581 ^ 21610),
                                    (char)(21374 ^ 21342),
                                    (char)(17096 ^ 18160),
                                    (char)(15638 ^ 14637),
                                    (char)(8851 ^ 9899),
                                    (char)('픎' ^ '픮'),
                                    (char)('邽' ^ '邚'),
                                    (char)('都' ^ '邉'),
                                    (char)('렯' ^ '례'),
                                    (char)('\ue0f9' ^ '\ue0de'),
                                    (char)(16904 ^ 16936),
                                    (char)(27793 ^ 26787),
                                    (char)(10057 ^ 8962),
                                    (char)('끼' ^ '됹'),
                                    (char)(8225 ^ 9247),
                                    (char)('뉽' ^ '뙉'),
                                    (char)(20762 ^ 21845),
                                    (char)(8110 ^ 7148),
                                    (char)('\ue4e6' ^ '\ue4c6'),
                                    (char)(22056 ^ 21023),
                                    (char)(21493 ^ 22469),
                                    (char)('\udee1' ^ '\udec1'),
                                    (char)(15235 ^ 16316),
                                    (char)('\udd30' ^ '\ud970'),
                                    (char)('\udacd' ^ '\udef8'),
                                    (char)('\uebb6' ^ '\uef82'),
                                    (char)('鈡' ^ '阔'),
                                    (char)('틤' ^ '훟'),
                                    (char)('\ue60b' ^ '\ue240'),
                                    (char)('뵯' ^ '뵏'),
                                    (char)('ꊐ' ^ 'ꚬ'),
                                    (char)('쁒' ^ '쑧'),
                                    (char)(6088 ^ 5109),
                                    (char)('\uefd9' ^ '\ueb97'),
                                    (char)('ꭙ' ^ 'ꭷ')
                                 }
                              )
                           );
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

   private int[] _native_api_15() {
      switch ((8909 * 8910 & 1) != 0 ? -519735298 : 754355996) {
         case -519735298:
            throw null;
         case 754355996:
            return this.src;
         default:
            throw null;
      }
   }

   private int[] _native_api_16() {
      switch ((7258 * 7259 & 1) != 0 ? 1642121656 : -2104399250) {
         case -2104399250:
            return this.dest;
         case 1642121656:
            throw null;
         default:
            throw null;
      }
   }

   private FrameOpcodes _native_api_17() {
      switch ((4633 * 4634 & 1) != 0 ? -982998589 : 1124971172) {
         case -982998589:
            throw null;
         case 1124971172:
            return FrameOpcodes.COPY_FROM_BASE;
         default:
            throw null;
      }
   }

   private static String _native_api_18(CopyFromBaseAnimOpcode var0) {
      switch ((4850 * 4851 & 1) != 0 ? 216197907 : -1763671223) {
         case -1763671223:
            String var10000 = _jvm_bridge_21(var0.src);
            String var2 = _jvm_bridge_22(var0.dest);
            String var1 = var10000;
            return var1 + new String(new char[]{(char)('\udea3' ^ '\ude83')}) + var2;
         case 216197907:
            throw null;
         default:
            throw null;
      }
   }

   private static Function _jvm_bridge_19() {
      return CopyFromBaseAnimOpcode::new;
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
