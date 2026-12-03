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

public class CopyAnimOpcode implements FrameOpcode {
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
   public static final YamlCodec<CopyAnimOpcode> CODEC = YamlCodec.STRING.schema(SchemaTypes.STRING_OR_NUMBER).map(_lambda_bridge_7(), _lambda_bridge_8());
   private final int[] src;
   private final int[] dest;
   private static String[] _c_eb466b = new String[6];
   private static byte[][] _b_bc1d0a = new byte[6][];

   public CopyAnimOpcode(String var1) {
      int[][] var2 = AnimationUtil.parsePairSlots(var1);
      this.src = var2[0];
      this.dest = var2[1];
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
      _sec_1e865();
   }

   private static Function _lambda_bridge_7() {
      return _jvm_bridge_19();
   }

   private static Function _lambda_bridge_8() {
      return _jvm_bridge_20();
   }

   private static void _sec_1e865() {
   }

   private static String _str_239926(int var0, int var1) {
      String var2 = _c_eb466b[var0];
      switch (var2 != null ? -1259290355 : 1401635889) {
         case -1259290355:
            return var2;
         case 1401635889:
            byte[] var3 = _b_bc1d0a[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -45,
               77,
               -121,
               -70,
               -36,
               105,
               -5,
               86,
               79,
               -59,
               36,
               69,
               105,
               123,
               -49,
               57,
               10,
               72,
               -128,
               -91,
               31,
               -30,
               -50,
               -17,
               -65,
               -105,
               -66,
               -15,
               -39,
               -31,
               -79,
               18
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 1597065596 : 742337967) {
                  case 742337967:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_eb466b[var0] = var7;
                     return var7;
                  case 1597065596:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (1930998793) {
                        case 1930998793:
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
      _b_bc1d0a[0] = new byte[]{-98, 27, -69, -127, -46, 42, -52, 97, 77, -56, 21, 127, 126, 60};
      _b_bc1d0a[1] = new byte[]{-68, -25, -97, 19, -85, -57, -73, -1, 32, 122, 45, -30, 26, -39, -41, -128, 43, -27, -115, 12, 114, 92, -48, 74};
      _b_bc1d0a[2] = new byte[]{-84, -110, -61, -83, -32, -92, -87, 67, 109};
      _b_bc1d0a[3] = new byte[]{-81, -68, 30, 91, -17, -107, 97};
      _b_bc1d0a[4] = new byte[]{48, -90, 99, -3, 43};
      _b_bc1d0a[5] = new byte[]{-31, 39, -68, -101, -18, 2};
   }

   private void _native_api_14(SlotContent[] var1, Menu var2, Animator var3) {
      switch ((715 * 716 & 1) != 0 ? 1630039394 : 1426542830) {
         case 1426542830:
            switch (this.src.length == 0 ? 778591683 : 669031105) {
               case 669031105:
                  int var4 = (38018022 ^ -38018022) + ((38018022 & -38018022) << 1);
                  int[] var5 = this.dest;
                  int var6 = var5.length;
                  int var7 = 1647367226 ^ 1647367226;

                  while (true) {
                     switch (var7 < var6 ? -1856470258 : -1760818286) {
                        case -1856470258:
                           int var8 = var5[var7];
                           int var9 = this.src[var4];
                           switch (var9 >= 0 ? 1886320701 : -1830175184) {
                              case 1886320701:
                                 switch (var9 < var1.length ? -223238605 : -1454536192) {
                                    case -1454536192:
                                       break;
                                    case -223238605:
                                       switch (var8 >= 0 ? -514868396 : -430061781) {
                                          case -514868396:
                                             switch (var8 >= var1.length ? 983764241 : 34603437) {
                                                case 34603437:
                                                   var1[var8] = var1[var9];
                                                   switch (var4 < this.src.length - (-1030970072 ^ -1030970071) ? -789955233 : -193965320) {
                                                      case -789955233:
                                                         var4++;
                                                      case -193965320:
                                                         var7++;
                                                         switch (-1618333127) {
                                                            case -1618333127:
                                                               continue;
                                                            default:
                                                               throw null;
                                                         }
                                                      default:
                                                         throw null;
                                                   }
                                                case 983764241:
                                                   throw new IndexOutOfBoundsException(
                                                      new String(
                                                         new char[]{
                                                            (char)(26148 ^ 25148),
                                                            (char)('輑' ^ '謬'),
                                                            (char)(25469 ^ 26441),
                                                            (char)('훯' ^ '틚'),
                                                            (char)(23347 ^ 24329),
                                                            (char)(5650 ^ 4691),
                                                            (char)('饀' ^ '鴋'),
                                                            (char)(24424 ^ 24392),
                                                            (char)('\uefd9' ^ '\ueffe'),
                                                            (char)('鄫' ^ '配'),
                                                            (char)('迉' ^ '辻'),
                                                            (char)('\udf9c' ^ '\udff3'),
                                                            (char)(18241 ^ 18220),
                                                            (char)(16457 ^ 16494),
                                                            (char)('ꠉ' ^ '꠩'),
                                                            (char)('궗' ^ 'ꦯ'),
                                                            (char)('쒈' ^ '삳'),
                                                            (char)(21528 ^ 20512),
                                                            (char)('蔉' ^ '蔩'),
                                                            (char)(20087 ^ 20048),
                                                            (char)('횛' ^ '훯'),
                                                            (char)(13440 ^ 13551),
                                                            (char)('훹' ^ '훞'),
                                                            (char)('蝒' ^ '蝲'),
                                                            (char)(28851 ^ 29825),
                                                            (char)('\ude28' ^ '\uda63'),
                                                            (char)(32731 ^ 31646),
                                                            (char)('퉈' ^ '홶'),
                                                            (char)(13334 ^ 12322),
                                                            (char)(7213 ^ 6242),
                                                            (char)('阨' ^ '鉪'),
                                                            (char)('麏' ^ '麯'),
                                                            (char)(10352 ^ 11335),
                                                            (char)('\uec30' ^ '\ue800'),
                                                            (char)(20717 ^ 20685),
                                                            (char)('\uefee' ^ '\uebd1'),
                                                            (char)(16150 ^ 15190),
                                                            (char)('곝' ^ '꣨'),
                                                            (char)('ꅔ' ^ 'ꕠ'),
                                                            (char)('閨' ^ '醝'),
                                                            (char)(20735 ^ 21700),
                                                            (char)('軅' ^ '誎'),
                                                            (char)('팓' ^ '팳'),
                                                            (char)('톌' ^ '햰'),
                                                            (char)(7549 ^ 6472),
                                                            (char)(7074 ^ 8095),
                                                            (char)(6111 ^ 5009),
                                                            (char)('謶' ^ '謘')
                                                         }
                                                      )
                                                   );
                                                default:
                                                   throw null;
                                             }
                                          case -430061781:
                                             throw new IndexOutOfBoundsException(
                                                new String(
                                                   new char[]{
                                                      (char)(26148 ^ 25148),
                                                      (char)('輑' ^ '謬'),
                                                      (char)(25469 ^ 26441),
                                                      (char)('훯' ^ '틚'),
                                                      (char)(23347 ^ 24329),
                                                      (char)(5650 ^ 4691),
                                                      (char)('饀' ^ '鴋'),
                                                      (char)(24424 ^ 24392),
                                                      (char)('\uefd9' ^ '\ueffe'),
                                                      (char)('鄫' ^ '配'),
                                                      (char)('迉' ^ '辻'),
                                                      (char)('\udf9c' ^ '\udff3'),
                                                      (char)(18241 ^ 18220),
                                                      (char)(16457 ^ 16494),
                                                      (char)('ꠉ' ^ '꠩'),
                                                      (char)('궗' ^ 'ꦯ'),
                                                      (char)('쒈' ^ '삳'),
                                                      (char)(21528 ^ 20512),
                                                      (char)('蔉' ^ '蔩'),
                                                      (char)(20087 ^ 20048),
                                                      (char)('횛' ^ '훯'),
                                                      (char)(13440 ^ 13551),
                                                      (char)('훹' ^ '훞'),
                                                      (char)('蝒' ^ '蝲'),
                                                      (char)(28851 ^ 29825),
                                                      (char)('\ude28' ^ '\uda63'),
                                                      (char)(32731 ^ 31646),
                                                      (char)('퉈' ^ '홶'),
                                                      (char)(13334 ^ 12322),
                                                      (char)(7213 ^ 6242),
                                                      (char)('阨' ^ '鉪'),
                                                      (char)('麏' ^ '麯'),
                                                      (char)(10352 ^ 11335),
                                                      (char)('\uec30' ^ '\ue800'),
                                                      (char)(20717 ^ 20685),
                                                      (char)('\uefee' ^ '\uebd1'),
                                                      (char)(16150 ^ 15190),
                                                      (char)('곝' ^ '꣨'),
                                                      (char)('ꅔ' ^ 'ꕠ'),
                                                      (char)('閨' ^ '醝'),
                                                      (char)(20735 ^ 21700),
                                                      (char)('軅' ^ '誎'),
                                                      (char)('팓' ^ '팳'),
                                                      (char)('톌' ^ '햰'),
                                                      (char)(7549 ^ 6472),
                                                      (char)(7074 ^ 8095),
                                                      (char)(6111 ^ 5009),
                                                      (char)('謶' ^ '謘')
                                                   }
                                                )
                                             );
                                          default:
                                             throw null;
                                       }
                                    default:
                                       throw null;
                                 }
                              case -1830175184:
                                 throw new IndexOutOfBoundsException(
                                    new String(
                                       new char[]{
                                          (char)(26148 ^ 25148),
                                          (char)('輑' ^ '謬'),
                                          (char)(25469 ^ 26441),
                                          (char)('훯' ^ '틚'),
                                          (char)(23347 ^ 24329),
                                          (char)(5650 ^ 4691),
                                          (char)('饀' ^ '鴋'),
                                          (char)(24424 ^ 24392),
                                          (char)('\uefd9' ^ '\ueffe'),
                                          (char)('鄫' ^ '配'),
                                          (char)('迉' ^ '辻'),
                                          (char)('\udf9c' ^ '\udff3'),
                                          (char)(18241 ^ 18220),
                                          (char)(16457 ^ 16494),
                                          (char)('ꠉ' ^ '꠩'),
                                          (char)('궗' ^ 'ꦯ'),
                                          (char)('쒈' ^ '삳'),
                                          (char)(21528 ^ 20512),
                                          (char)('蔉' ^ '蔩'),
                                          (char)(20087 ^ 20048),
                                          (char)('횛' ^ '훯'),
                                          (char)(13440 ^ 13551),
                                          (char)('훹' ^ '훞'),
                                          (char)('蝒' ^ '蝲'),
                                          (char)(28851 ^ 29825),
                                          (char)('\ude28' ^ '\uda63'),
                                          (char)(32731 ^ 31646),
                                          (char)('퉈' ^ '홶'),
                                          (char)(13334 ^ 12322),
                                          (char)(7213 ^ 6242),
                                          (char)('阨' ^ '鉪'),
                                          (char)('麏' ^ '麯'),
                                          (char)(10352 ^ 11335),
                                          (char)('\uec30' ^ '\ue800'),
                                          (char)(20717 ^ 20685),
                                          (char)('\uefee' ^ '\uebd1'),
                                          (char)(16150 ^ 15190),
                                          (char)('곝' ^ '꣨'),
                                          (char)('ꅔ' ^ 'ꕠ'),
                                          (char)('閨' ^ '醝'),
                                          (char)(20735 ^ 21700),
                                          (char)('軅' ^ '誎'),
                                          (char)('팓' ^ '팳'),
                                          (char)('톌' ^ '햰'),
                                          (char)(7549 ^ 6472),
                                          (char)(7074 ^ 8095),
                                          (char)(6111 ^ 5009),
                                          (char)('謶' ^ '謘')
                                       }
                                    )
                                 );
                              default:
                                 throw null;
                           }
                        case -1760818286:
                           return;
                        default:
                           throw null;
                     }
                  }
               case 778591683:
                  throw new IllegalArgumentException(
                     new String(
                        new char[]{
                           (char)('蘐' ^ '虣'),
                           (char)(16080 ^ 16034),
                           (char)(15868 ^ 15775),
                           (char)('맷' ^ '맗'),
                           (char)(28973 ^ 29004),
                           (char)(7913 ^ 7835),
                           (char)(9788 ^ 9806),
                           (char)(20236 ^ 20333),
                           (char)(8623 ^ 8662),
                           (char)(8428 ^ 8396),
                           (char)('캛' ^ '컲'),
                           (char)('쫅' ^ '쪶'),
                           (char)('퉧' ^ '퉇'),
                           (char)(14677 ^ 14640),
                           (char)('襋' ^ '褦'),
                           (char)(4204 ^ 4124),
                           (char)('\ud83e' ^ '\ud84a'),
                           (char)(5332 ^ 5293)
                        }
                     )
                  );
               default:
                  throw null;
            }
         case 1630039394:
            throw null;
         default:
            throw null;
      }
   }

   private int[] _native_api_15() {
      switch ((8396 * 8397 & 1) != 0 ? -947125317 : 1131874352) {
         case -947125317:
            throw null;
         case 1131874352:
            return this.src;
         default:
            throw null;
      }
   }

   private int[] _native_api_16() {
      switch ((634 * 635 & 1) != 0 ? 671260949 : 717843382) {
         case 671260949:
            throw null;
         case 717843382:
            return this.dest;
         default:
            throw null;
      }
   }

   private FrameOpcodes _native_api_17() {
      switch ((7632 * 7633 & 1) != 0 ? 1565969762 : 1029039301) {
         case 1029039301:
            return FrameOpcodes.COPY;
         case 1565969762:
            throw null;
         default:
            throw null;
      }
   }

   private static String _native_api_18(CopyAnimOpcode var0) {
      switch ((5716 * 5717 & 1) != 0 ? 1862020935 : 497706200) {
         case 497706200:
            String var10000 = _jvm_bridge_21(var0.src);
            String var2 = _jvm_bridge_22(var0.dest);
            String var1 = var10000;
            return var1 + new String(new char[]{(char)('龉' ^ '龩')}) + var2;
         case 1862020935:
            throw null;
         default:
            throw null;
      }
   }

   private static Function _jvm_bridge_19() {
      return CopyAnimOpcode::new;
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
