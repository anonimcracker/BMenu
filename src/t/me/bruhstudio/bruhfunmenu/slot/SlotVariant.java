package t.me.bruhstudio.bruhfunmenu.slot;

import dev.by1337.item.ItemModel;
import dev.by1337.plc.PlaceholderApplier;
import dev.by1337.yaml.codec.PipelineYamlCodecBuilder;
import dev.by1337.yaml.codec.YamlCodec;
import dev.by1337.yaml.codec.schema.SchemaTypes;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.function.Supplier;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.ApiStatus.Internal;
import t.me.bruhstudio.bruhfunmenu.command.ExecuteContext;
import t.me.bruhstudio.bruhfunmenu.menu.Menu;
import t.me.bruhstudio.bruhfunmenu.slot.component.ClickMapComponent;
import t.me.bruhstudio.bruhfunmenu.slot.component.MenuClickType;
import t.me.bruhstudio.bruhfunmenu.slot.component.OnTickComponent;
import t.me.bruhstudio.bruhfunmenu.slot.component.OnViewComponent;

public class SlotVariant {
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
   public static final YamlCodec<SlotVariant> CODEC = YamlCodec.recursive(_lambda_bridge_42()).map(_lambda_bridge_43(), _lambda_bridge_44());
   private ItemModel itemModel = ItemModel.AIR;
   @Nullable
   private OnViewComponent onViewComponent;
   @Nullable
   private ClickMapComponent clicks;
   @Nullable
   private OnTickComponent ticker;
   @Nullable
   private List<SlotVariant> variants;
   private int tickSpeed = 20;
   private static String[] _c_7ecbc2 = new String[6];
   private static byte[][] _b_83566a = new byte[6][];

   @Internal
   private SlotVariant postDecode() {
      return this._native_api_49();
   }

   private SlotVariant copy() {
      return this._native_api_50();
   }

   public SlotVariant and(ItemModel var1) {
      return this._native_api_51(var1);
   }

   public static SlotVariant of(ItemModel var0) {
      return _native_api_52(var0);
   }

   public static SlotVariant of(ItemModel var0, ClickMapComponent var1) {
      return _native_api_53(var0, var1);
   }

   public boolean doClick(MenuClickType var1, ExecuteContext var2, PlaceholderApplier var3) {
      return this._native_api_54(var1, var2, var3);
   }

   public ItemModel model() {
      return this._native_api_55();
   }

   @Nullable
   public OnViewComponent onView() {
      return this._native_api_56();
   }

   @Nullable
   public ClickMapComponent clicks() {
      return this._native_api_57();
   }

   @Nullable
   public OnTickComponent ticker() {
      return this._native_api_58();
   }

   @Nullable
   public List<SlotVariant> variants() {
      return this._native_api_59();
   }

   public int tickSpeed() {
      return this._native_api_60();
   }

   @Nullable
   public SlotVariant getView(Menu var1, SlotContent var2) {
      return this._native_api_61(var1, var2);
   }

   static {
      _str_chunk_0();
      _sec_6f596e();
   }

   private static Supplier _lambda_bridge_29() {
      return _jvm_bridge_76();
   }

   private static Function _lambda_bridge_30() {
      return _jvm_bridge_77();
   }

   private static BiConsumer _lambda_bridge_31() {
      return _jvm_bridge_78();
   }

   private static Function _lambda_bridge_32() {
      return _jvm_bridge_79();
   }

   private static BiConsumer _lambda_bridge_33() {
      return _jvm_bridge_80();
   }

   private static Function _lambda_bridge_34() {
      return _jvm_bridge_81();
   }

   private static BiConsumer _lambda_bridge_35() {
      return _jvm_bridge_82();
   }

   private static Function _lambda_bridge_36() {
      return _jvm_bridge_83();
   }

   private static BiConsumer _lambda_bridge_37() {
      return _jvm_bridge_84();
   }

   private static Function _lambda_bridge_38() {
      return _jvm_bridge_85();
   }

   private static BiConsumer _lambda_bridge_39() {
      return _jvm_bridge_86();
   }

   private static Function _lambda_bridge_40() {
      return _jvm_bridge_87();
   }

   private static BiConsumer _lambda_bridge_41() {
      return _jvm_bridge_88();
   }

   private static Function _lambda_bridge_42() {
      return _jvm_bridge_89();
   }

   private static Function _lambda_bridge_43() {
      return _jvm_bridge_90();
   }

   private static Function _lambda_bridge_44() {
      return _jvm_bridge_91();
   }

   private static void _sec_6f596e() {
   }

   private static String _str_ae0796(int var0, int var1) {
      String var2 = _c_7ecbc2[var0];
      switch (var2 != null ? -1692693310 : -162980880) {
         case -1692693310:
            return var2;
         case -162980880:
            byte[] var3 = _b_83566a[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               26, 22, 60, -4, 70, 98, 32, 74, 95, -61, -127, -85, 39, 65, 68, 119, -14, 23, -64, -117, -99, 41, 31, -54, -14, 42, -81, 58, 124, -68, -14, -83
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -1243825963 : -1429956162) {
                  case -1429956162:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_7ecbc2[var0] = var7;
                     return var7;
                  case -1243825963:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (85074929) {
                        case 85074929:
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
      _b_83566a[0] = new byte[]{102, -101, -25, -46, 121, -6, -16, 104, 108, 21, 87, -124, 1, -35};
      _b_83566a[1] = new byte[]{-64, 24, -60, 64, -124, 104, -116, -10, -123, -40, 104, 25, -31, 71, -68, -37, 102, 30, 45, 55, 69, 51, -31, 122};
      _b_83566a[2] = new byte[]{3, 98, -99, -2, 28, 4, -105, 74, 27};
      _b_83566a[3] = new byte[]{37, -1, 66, 8, 54, -122, 93};
      _b_83566a[4] = new byte[]{7, 115, 61, -82, 79};
      _b_83566a[5] = new byte[]{-71, 112, -30, -56, -27, 5};
   }

   private SlotVariant _native_api_49() {
      switch ((9671 * 9672 & 1) != 0 ? 704383326 : 576329092) {
         case 576329092:
            switch (this.variants != null ? 254204293 : 1975767938) {
               case 254204293:
                  Iterator var1 = this.variants.iterator();

                  while (true) {
                     switch (var1.hasNext() ? -900015866 : 1872252326) {
                        case -900015866:
                           SlotVariant var2 = (SlotVariant)var1.next();
                           var2.itemModel = _jvm_bridge_92(var2.itemModel, this.itemModel);
                           switch (1024545706) {
                              case 1024545706:
                                 continue;
                              default:
                                 throw null;
                           }
                        case 1872252326:
                           return this;
                        default:
                           throw null;
                     }
                  }
               case 1975767938:
                  return this;
               default:
                  throw null;
            }
         case 704383326:
            throw null;
         default:
            throw null;
      }
   }

   private SlotVariant _native_api_50() {
      switch ((2081 * 2082 & 1) != 0 ? -172975356 : -1306582912) {
         case -1306582912:
            SlotVariant var1 = new SlotVariant();
            var1.itemModel = this.itemModel;
            var1.onViewComponent = this.onViewComponent;
            var1.clicks = this.clicks;
            var1.ticker = this.ticker;
            var1.variants = this.variants;
            var1.tickSpeed = this.tickSpeed;
            return var1;
         case -172975356:
            throw null;
         default:
            throw null;
      }
   }

   private SlotVariant _native_api_51(ItemModel var1) {
      switch ((1870 * 1871 & 1) != 0 ? 289419977 : 1412284167) {
         case 289419977:
            throw null;
         case 1412284167:
            SlotVariant var2 = _jvm_bridge_93(this);
            var2.itemModel = _jvm_bridge_94(var2.itemModel, var1);
            return var2;
         default:
            throw null;
      }
   }

   private static SlotVariant _native_api_52(ItemModel var0) {
      switch ((9531 * 9532 & 1) != 0 ? -134586820 : 733812349) {
         case -134586820:
            throw null;
         case 733812349:
            SlotVariant var1 = new SlotVariant();
            var1.itemModel = var0;
            return var1;
         default:
            throw null;
      }
   }

   private static SlotVariant _native_api_53(ItemModel var0, ClickMapComponent var1) {
      switch ((3838 * 3839 & 1) != 0 ? 1263056088 : 1142591117) {
         case 1142591117:
            SlotVariant var2 = new SlotVariant();
            var2.itemModel = var0;
            var2.clicks = var1;
            return var2;
         case 1263056088:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_54(MenuClickType var1, ExecuteContext var2, PlaceholderApplier var3) {
      switch ((3066 * 3067 & 1) != 0 ? -683458775 : -1724100929) {
         case -1724100929:
            return ((switch (this.clicks != null ? 1923434241 : -1584086372) {
               case 1923434241 -> {
                  switch (_jvm_bridge_95(this.clicks, var1, var2, var3) ? -1814420028 : -740149953) {
                     case -1814420028:
                        yield (109514039 ^ -109514038) + ((109514039 & -109514038) << 1);
                        switch (-407698023) {
                           case -407698023:
                           default:
                              throw null;
                        }
                     case -740149953:
                        break;
                     default:
                        throw null;
                  }
               }
               case -1584086372 -> (99185414 ^ -99185414) + ((99185414 & -99185414) << 1);
               default -> throw null;
            }) != 0);
         case -683458775:
            throw null;
         default:
            throw null;
      }
   }

   private ItemModel _native_api_55() {
      switch ((4770 * 4771 & 1) != 0 ? 1383845743 : -2077724447) {
         case -2077724447:
            return this.itemModel;
         case 1383845743:
            throw null;
         default:
            throw null;
      }
   }

   private OnViewComponent _native_api_56() {
      switch ((4314 * 4315 & 1) != 0 ? 1446507361 : -1308146377) {
         case -1308146377:
            return this.onViewComponent;
         case 1446507361:
            throw null;
         default:
            throw null;
      }
   }

   private ClickMapComponent _native_api_57() {
      switch ((591 * 592 & 1) != 0 ? 128972419 : -526846264) {
         case -526846264:
            return this.clicks;
         case 128972419:
            throw null;
         default:
            throw null;
      }
   }

   private OnTickComponent _native_api_58() {
      switch ((2148 * 2149 & 1) != 0 ? -944528658 : -2113298761) {
         case -2113298761:
            return this.ticker;
         case -944528658:
            throw null;
         default:
            throw null;
      }
   }

   private List<SlotVariant> _native_api_59() {
      switch ((9167 * 9168 & 1) != 0 ? -1149749298 : 623311627) {
         case -1149749298:
            throw null;
         case 623311627:
            return this.variants;
         default:
            throw null;
      }
   }

   private int _native_api_60() {
      switch ((9386 * 9387 & 1) != 0 ? 1536885194 : -293675197) {
         case -293675197:
            return this.tickSpeed;
         case 1536885194:
            throw null;
         default:
            throw null;
      }
   }

   private SlotVariant _native_api_61(Menu var1, SlotContent var2) {
      switch ((2745 * 2746 & 1) != 0 ? -308851557 : 1789894244) {
         case -308851557:
            throw null;
         case 1789894244:
            switch (this.onViewComponent != null ? -2009246934 : 1939471344) {
               case -2009246934:
                  switch (!_jvm_bridge_96(this.onViewComponent, var1, var2) ? 1656594979 : 1261151362) {
                     case 1261151362:
                        break;
                     case 1656594979:
                        return null;
                     default:
                        throw null;
                  }
               case 1939471344:
                  switch (this.variants != null ? -1425371373 : -574466497) {
                     case -1425371373:
                        Iterator var3 = this.variants.iterator();

                        while (true) {
                           switch (var3.hasNext() ? 866475030 : -1053062575) {
                              case -1053062575:
                                 return this;
                              case 866475030:
                                 SlotVariant var4 = (SlotVariant)var3.next();
                                 SlotVariant var5 = _jvm_bridge_97(var4, var1, var2);
                                 switch (var5 != null ? 1129648436 : -912447566) {
                                    case -912447566:
                                       switch (-1344667640) {
                                          case -1344667640:
                                             continue;
                                          default:
                                             throw null;
                                       }
                                    case 1129648436:
                                       return var5;
                                    default:
                                       throw null;
                                 }
                              default:
                                 throw null;
                           }
                        }
                     case -574466497:
                        return this;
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

   private static SlotVariant _native_api_62(SlotVariant var0) {
      switch ((6053 * 6054 & 1) != 0 ? 1717628772 : -828072412) {
         case -828072412:
            return var0;
         case 1717628772:
            throw null;
         default:
            throw null;
      }
   }

   private static YamlCodec _native_api_63(YamlCodec var0) {
      switch ((5489 * 5490 & 1) != 0 ? -1751487567 : -711114598) {
         case -1751487567:
            throw null;
         case -711114598:
            return _jvm_bridge_118(
               _jvm_bridge_117(
                  _jvm_bridge_114(
                     _jvm_bridge_111(
                        _jvm_bridge_108(
                           _jvm_bridge_105(
                              _jvm_bridge_102(_jvm_bridge_99(_jvm_bridge_98()), ItemModel.CODEC, null, _jvm_bridge_100(), _jvm_bridge_101()),
                              OnViewComponent.CODEC,
                              new String(
                                 new char[]{
                                    (char)('驷' ^ '騘'),
                                    (char)('깍' ^ '긣'),
                                    (char)(16206 ^ 16145),
                                    (char)(9909 ^ 9923),
                                    (char)('骖' ^ '髿'),
                                    (char)('\udeef' ^ '\ude8a'),
                                    (char)('\ueed2' ^ '\ueea5')
                                 }
                              ),
                              _jvm_bridge_103(),
                              _jvm_bridge_104()
                           ),
                           ClickMapComponent.CODEC,
                           null,
                           _jvm_bridge_106(),
                           _jvm_bridge_107()
                        ),
                        OnTickComponent.CODEC,
                        new String(
                           new char[]{
                              (char)(25164 ^ 25123),
                              (char)(10309 ^ 10283),
                              (char)('뵱' ^ '봮'),
                              (char)('\udafc' ^ '\uda88'),
                              (char)(16056 ^ 16081),
                              (char)(30337 ^ 30434),
                              (char)(21917 ^ 22006)
                           }
                        ),
                        _jvm_bridge_109(),
                        _jvm_bridge_110()
                     ),
                     new String(
                        new char[]{
                           (char)(10741 ^ 10625),
                           (char)('곑' ^ '겸'),
                           (char)('\uab1c' ^ 'ꭿ'),
                           (char)(30229 ^ 30334),
                           (char)(24373 ^ 24426),
                           (char)('닕' ^ '늦'),
                           (char)('遢' ^ '递'),
                           (char)(4539 ^ 4574),
                           (char)('캉' ^ '컬'),
                           (char)('땯' ^ '딋')
                        }
                     ),
                     _jvm_bridge_112(),
                     _jvm_bridge_113()
                  ),
                  var0.schema(SchemaTypes.ANY).listOf(),
                  new String(new char[]{(char)('\udccb' ^ '\udca4'), (char)(29784 ^ 29750), (char)(19587 ^ 19686), (char)('톤' ^ '퇫'), (char)(10547 ^ 10581)}),
                  _jvm_bridge_115(),
                  _jvm_bridge_116()
               )
            );
         default:
            throw null;
      }
   }

   private static void _native_api_64(SlotVariant var0, List var1) {
      switch ((5483 * 5484 & 1) != 0 ? -2126911067 : 1683662989) {
         case -2126911067:
            throw null;
         case 1683662989:
            var0.variants = var1;
            return;
         default:
            throw null;
      }
   }

   private static List _native_api_65(SlotVariant var0) {
      switch ((6663 * 6664 & 1) != 0 ? 560714200 : -1103444267) {
         case -1103444267:
            return var0.variants;
         case 560714200:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_66(SlotVariant var0, Integer var1) {
      switch ((6359 * 6360 & 1) != 0 ? -806689552 : -290749662) {
         case -806689552:
            throw null;
         case -290749662:
            var0.tickSpeed = var1;
            return;
         default:
            throw null;
      }
   }

   private static Integer _native_api_67(SlotVariant var0) {
      switch ((4554 * 4555 & 1) != 0 ? 1754922159 : -1239053733) {
         case -1239053733:
            return var0.tickSpeed;
         case 1754922159:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_68(SlotVariant var0, OnTickComponent var1) {
      switch ((230 * 231 & 1) != 0 ? -1765741852 : -1816636820) {
         case -1816636820:
            var0.ticker = var1;
            return;
         case -1765741852:
            throw null;
         default:
            throw null;
      }
   }

   private static OnTickComponent _native_api_69(SlotVariant var0) {
      switch ((2789 * 2790 & 1) != 0 ? 1681480831 : 1681346367) {
         case 1681346367:
            return var0.ticker;
         case 1681480831:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_70(SlotVariant var0, ClickMapComponent var1) {
      switch ((1519 * 1520 & 1) != 0 ? 1227515214 : -816525203) {
         case -816525203:
            var0.clicks = var1;
            return;
         case 1227515214:
            throw null;
         default:
            throw null;
      }
   }

   private static ClickMapComponent _native_api_71(SlotVariant var0) {
      switch ((3196 * 3197 & 1) != 0 ? -797746244 : 1541890131) {
         case -797746244:
            throw null;
         case 1541890131:
            return var0.clicks;
         default:
            throw null;
      }
   }

   private static void _native_api_72(SlotVariant var0, OnViewComponent var1) {
      switch ((9502 * 9503 & 1) != 0 ? 1834557644 : -223636320) {
         case -223636320:
            var0.onViewComponent = var1;
            return;
         case 1834557644:
            throw null;
         default:
            throw null;
      }
   }

   private static OnViewComponent _native_api_73(SlotVariant var0) {
      switch ((6259 * 6260 & 1) != 0 ? 1809799268 : 1291596064) {
         case 1291596064:
            return var0.onViewComponent;
         case 1809799268:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_74(SlotVariant var0, ItemModel var1) {
      switch ((422 * 423 & 1) != 0 ? -379076152 : -1231819007) {
         case -1231819007:
            var0.itemModel = var1;
            return;
         case -379076152:
            throw null;
         default:
            throw null;
      }
   }

   private static ItemModel _native_api_75(SlotVariant var0) {
      switch ((2283 * 2284 & 1) != 0 ? 366356048 : 1938929546) {
         case 366356048:
            throw null;
         case 1938929546:
            return var0.itemModel;
         default:
            throw null;
      }
   }

   private static Supplier _jvm_bridge_76() {
      return SlotVariant::new;
   }

   private static Function _jvm_bridge_77() {
      return var0 -> _native_api_75(var0);
   }

   private static BiConsumer _jvm_bridge_78() {
      return (var0, var1) -> _native_api_74(var0, var1);
   }

   private static Function _jvm_bridge_79() {
      return var0 -> _native_api_73(var0);
   }

   private static BiConsumer _jvm_bridge_80() {
      return (var0, var1) -> _native_api_72(var0, var1);
   }

   private static Function _jvm_bridge_81() {
      return var0 -> _native_api_71(var0);
   }

   private static BiConsumer _jvm_bridge_82() {
      return (var0, var1) -> _native_api_70(var0, var1);
   }

   private static Function _jvm_bridge_83() {
      return var0 -> _native_api_69(var0);
   }

   private static BiConsumer _jvm_bridge_84() {
      return (var0, var1) -> _native_api_68(var0, var1);
   }

   private static Function _jvm_bridge_85() {
      return var0 -> _native_api_67(var0);
   }

   private static BiConsumer _jvm_bridge_86() {
      return (var0, var1) -> _native_api_66(var0, var1);
   }

   private static Function _jvm_bridge_87() {
      return var0 -> _native_api_65(var0);
   }

   private static BiConsumer _jvm_bridge_88() {
      return (var0, var1) -> _native_api_64(var0, var1);
   }

   private static Function _jvm_bridge_89() {
      return var0 -> _native_api_63(var0);
   }

   private static Function _jvm_bridge_90() {
      return SlotVariant::postDecode;
   }

   private static Function _jvm_bridge_91() {
      return var0 -> _native_api_62(var0);
   }

   private static ItemModel _jvm_bridge_92(ItemModel var0, ItemModel var1) {
      return var0.setDefaults(var1);
   }

   private static SlotVariant _jvm_bridge_93(SlotVariant var0) {
      return var0.copy();
   }

   private static ItemModel _jvm_bridge_94(ItemModel var0, ItemModel var1) {
      return var0.and(var1);
   }

   private static boolean _jvm_bridge_95(ClickMapComponent var0, MenuClickType var1, ExecuteContext var2, PlaceholderApplier var3) {
      return var0.doClick(var1, var2, var3);
   }

   private static boolean _jvm_bridge_96(OnViewComponent var0, Menu var1, SlotContent var2) {
      return var0.isVisible(var1, var2);
   }

   private static SlotVariant _jvm_bridge_97(SlotVariant var0, Menu var1, SlotContent var2) {
      return var0.getView(var1, var2);
   }

   private static Supplier _jvm_bridge_98() {
      return _lambda_bridge_29();
   }

   private static PipelineYamlCodecBuilder _jvm_bridge_99(Supplier var0) {
      return PipelineYamlCodecBuilder.of(var0);
   }

   private static Function _jvm_bridge_100() {
      return _lambda_bridge_30();
   }

   private static BiConsumer _jvm_bridge_101() {
      return _lambda_bridge_31();
   }

   private static PipelineYamlCodecBuilder _jvm_bridge_102(PipelineYamlCodecBuilder var0, YamlCodec var1, String var2, Function var3, BiConsumer var4) {
      return var0.field(var1, var2, var3, var4);
   }

   private static Function _jvm_bridge_103() {
      return _lambda_bridge_32();
   }

   private static BiConsumer _jvm_bridge_104() {
      return _lambda_bridge_33();
   }

   private static PipelineYamlCodecBuilder _jvm_bridge_105(PipelineYamlCodecBuilder var0, YamlCodec var1, String var2, Function var3, BiConsumer var4) {
      return var0.field(var1, var2, var3, var4);
   }

   private static Function _jvm_bridge_106() {
      return _lambda_bridge_34();
   }

   private static BiConsumer _jvm_bridge_107() {
      return _lambda_bridge_35();
   }

   private static PipelineYamlCodecBuilder _jvm_bridge_108(PipelineYamlCodecBuilder var0, YamlCodec var1, String var2, Function var3, BiConsumer var4) {
      return var0.field(var1, var2, var3, var4);
   }

   private static Function _jvm_bridge_109() {
      return _lambda_bridge_36();
   }

   private static BiConsumer _jvm_bridge_110() {
      return _lambda_bridge_37();
   }

   private static PipelineYamlCodecBuilder _jvm_bridge_111(PipelineYamlCodecBuilder var0, YamlCodec var1, String var2, Function var3, BiConsumer var4) {
      return var0.field(var1, var2, var3, var4);
   }

   private static Function _jvm_bridge_112() {
      return _lambda_bridge_38();
   }

   private static BiConsumer _jvm_bridge_113() {
      return _lambda_bridge_39();
   }

   private static PipelineYamlCodecBuilder _jvm_bridge_114(PipelineYamlCodecBuilder var0, String var1, Function var2, BiConsumer var3) {
      return var0.integer(var1, var2, var3);
   }

   private static Function _jvm_bridge_115() {
      return _lambda_bridge_40();
   }

   private static BiConsumer _jvm_bridge_116() {
      return _lambda_bridge_41();
   }

   private static PipelineYamlCodecBuilder _jvm_bridge_117(PipelineYamlCodecBuilder var0, YamlCodec var1, String var2, Function var3, BiConsumer var4) {
      return var0.field(var1, var2, var3, var4);
   }

   private static YamlCodec _jvm_bridge_118(PipelineYamlCodecBuilder var0) {
      return var0.build();
   }
}
