package t.me.bruhstudio.bruhfunmenu.slot;

import dev.by1337.item.ItemModel;
import dev.by1337.plc.PlaceholderResolver;
import dev.by1337.yaml.YamlMap;
import dev.by1337.yaml.YamlValue;
import dev.by1337.yaml.codec.DataResult;
import dev.by1337.yaml.codec.PipelineYamlCodecBuilder;
import dev.by1337.yaml.codec.YamlCodec;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.function.Supplier;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import t.me.bruhstudio.bruhfunmenu.factory.MenuCodecs;
import t.me.bruhstudio.bruhfunmenu.factory.fixer.ItemFixer;
import t.me.bruhstudio.bruhfunmenu.menu.Menu;
import t.me.bruhstudio.bruhfunmenu.placeholder.SimplePlaceholders;
import t.me.bruhstudio.bruhfunmenu.slot.impl.BaseSlotContent;
import t.me.bruhstudio.bruhfunmenu.slot.impl.SlotContentImpl;

public final class SlotFactory implements Comparable<SlotFactory> {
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
   public static final YamlCodec<SlotFactory> CODEC;
   private Map<String, String> args;
   private int[] slots = new int[]{-1};
   private SimplePlaceholders localArgs = new SimplePlaceholders();
   private SlotVariant variant;
   private int priority;
   private static String[] _c_bf361e = new String[10];
   private static byte[][] _b_fc5847 = new byte[10][];

   @Nullable
   public SlotContent buildIfVisible(Menu var1) {
      return this._native_api_35(var1);
   }

   @Nullable
   public SlotContent buildIfVisible(Menu var1, @Nullable ItemModel var2, PlaceholderResolver<Menu> var3) {
      return this._native_api_36(var1, var2, var3);
   }

   public SlotContent build() {
      return this._native_api_37();
   }

   public SlotContent build(@Nullable ItemModel var1, PlaceholderResolver<Menu> var2) {
      return this._native_api_38(var1, var2);
   }

   public int compareTo(@NotNull SlotFactory var1) {
      return this._native_api_39(var1);
   }

   public void setSlots(int[] var1) {
      this._native_api_40(var1);
   }

   public int[] getSlots() {
      return this._native_api_41();
   }

   public int[] slots() {
      return this._native_api_42();
   }

   public boolean hasSlot() {
      return this._native_api_43();
   }

   public SimplePlaceholders getLocalArgs() {
      return this._native_api_44();
   }

   public void setLocalArgs(SimplePlaceholders var1) {
      this._native_api_45(var1);
   }

   public int priority() {
      return this._native_api_46();
   }

   public void setPriority(int var1) {
      this._native_api_47(var1);
   }

   public Map<String, String> args() {
      return this._native_api_48();
   }

   public void setArgs(Map<String, String> var1) {
      this._native_api_49(var1);
   }

   static {
      _str_chunk_0();
      _sec_9c8a94();
      PipelineYamlCodecBuilder var0 = PipelineYamlCodecBuilder.of(_lambda_bridge_21())
         .field(MenuCodecs.ARGS_CODEC, _str_fae743(0, 986378670), _lambda_bridge_22(), _lambda_bridge_23())
         .field(SimplePlaceholders.CODEC, _str_fae743(1, -1526875605), _lambda_bridge_24(), _lambda_bridge_25())
         .integer(_str_fae743(2, 111437128), _lambda_bridge_26(), _lambda_bridge_27(), 0)
         .field(SlotVariant.CODEC, null, _lambda_bridge_28(), _lambda_bridge_29())
         .field(MenuCodecs.SLOTS_CODEC, _str_fae743(3, -529732412), _lambda_bridge_30(), _lambda_bridge_31(), new int[]{-1});
      CODEC = var0.build().preDecode(_lambda_bridge_32());
   }

   private static Supplier _lambda_bridge_21() {
      return _jvm_bridge_54();
   }

   private static Function _lambda_bridge_22() {
      return _jvm_bridge_55();
   }

   private static BiConsumer _lambda_bridge_23() {
      return _jvm_bridge_56();
   }

   private static Function _lambda_bridge_24() {
      return _jvm_bridge_57();
   }

   private static BiConsumer _lambda_bridge_25() {
      return _jvm_bridge_58();
   }

   private static Function _lambda_bridge_26() {
      return _jvm_bridge_59();
   }

   private static BiConsumer _lambda_bridge_27() {
      return _jvm_bridge_60();
   }

   private static Function _lambda_bridge_28() {
      return _jvm_bridge_61();
   }

   private static BiConsumer _lambda_bridge_29() {
      return _jvm_bridge_62();
   }

   private static Function _lambda_bridge_30() {
      return _jvm_bridge_63();
   }

   private static BiConsumer _lambda_bridge_31() {
      return _jvm_bridge_64();
   }

   private static Function _lambda_bridge_32() {
      return _jvm_bridge_65();
   }

   private static void _sec_9c8a94() {
   }

   private static String _str_fae743(int var0, int var1) {
      String var2 = _c_bf361e[var0];
      switch (var2 != null ? 517391810 : -41043557) {
         case -41043557:
            byte[] var3 = _b_fc5847[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               73,
               107,
               72,
               122,
               -92,
               -126,
               91,
               15,
               14,
               -116,
               103,
               9,
               -77,
               84,
               75,
               68,
               21,
               19,
               58,
               -28,
               -66,
               -85,
               81,
               -73,
               27,
               -42,
               53,
               -106,
               -17,
               -63,
               -115,
               65
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -495135339 : -1905721511) {
                  case -1905721511:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_bf361e[var0] = var7;
                     return var7;
                  case -495135339:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-1156378134) {
                        case -1156378134:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case 517391810:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_fc5847[0] = new byte[]{-122, -24, -27, 51};
      _b_fc5847[1] = new byte[]{14, -66, -42, -65, -29, 103, -57, -39, 66, 69};
      _b_fc5847[2] = new byte[]{113, 124, -123, 19, -98, -114, -117, 112};
      _b_fc5847[3] = new byte[]{-2, -21, 75, -18};
      _b_fc5847[4] = new byte[]{2, -46, 56, 93, -84, 46, 32, 36, 10, 110, 26, 47, -94, -4};
      _b_fc5847[5] = new byte[]{-23, 31, -36, 62, 28, -14, -101, 75, -82, -19, -30, 67, 15, 40, -33, 16, -5, 96, -69, -96, 28, -53, -61, -1};
      _b_fc5847[6] = new byte[]{63, -44, -68, -128, -111, 47, -71, -9, 37};
      _b_fc5847[7] = new byte[]{-102, 96, 99, 118, 56, -124, 115};
      _b_fc5847[8] = new byte[]{-15, 61, 90, -48, 8};
      _b_fc5847[9] = new byte[]{-61, -29, 5, -89, 46, 11};
   }

   private SlotContent _native_api_35(Menu var1) {
      switch ((7880 * 7881 & 1) != 0 ? -1191276745 : 812498859) {
         case -1191276745:
            throw null;
         case 812498859:
            return _jvm_bridge_66(this, var1, null, null);
         default:
            throw null;
      }
   }

   private SlotContent _native_api_36(Menu var1, ItemModel var2, PlaceholderResolver<Menu> var3) {
      switch ((7981 * 7982 & 1) != 0 ? 1128368273 : 1562556946) {
         case 1128368273:
            throw null;
         case 1562556946:
            SlotContent var4 = _jvm_bridge_67(this, var2, var3);

            return switch (!var4.isVisible(var1) ? 424264153 : -1062936140) {
               case -1062936140 -> var4;
               case 424264153 -> {
                  yield null;
                  switch (217666884) {
                     case 217666884:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            };
         default:
            throw null;
      }
   }

   private SlotContent _native_api_37() {
      switch ((6423 * 6424 & 1) != 0 ? 718641162 : 1867819483) {
         case 718641162:
            throw null;
         case 1867819483:
            return _jvm_bridge_68(this, null, null);
         default:
            throw null;
      }
   }

   private SlotContent _native_api_38(ItemModel var1, PlaceholderResolver<Menu> var2) {
      switch ((1659 * 1660 & 1) != 0 ? -235182799 : 45014919) {
         case -235182799:
            throw null;
         case 45014919:
            SlotContentImpl var3 = new SlotContentImpl(_jvm_bridge_69(this.localArgs), this.variant, var1);
            _jvm_bridge_70(var3, var2);
            return var3;
         default:
            throw null;
      }
   }

   private int _native_api_39(SlotFactory var1) {
      switch ((584 * 585 & 1) != 0 ? -2134947935 : 1160164780) {
         case -2134947935:
            throw null;
         case 1160164780:
            return Integer.compare(this.priority, var1.priority);
         default:
            throw null;
      }
   }

   private void _native_api_40(int[] var1) {
      switch ((9663 * 9664 & 1) != 0 ? -782265653 : 1883118916) {
         case -782265653:
            throw null;
         case 1883118916:
            this.slots = var1;
            return;
         default:
            throw null;
      }
   }

   private int[] _native_api_41() {
      switch ((6307 * 6308 & 1) != 0 ? 1409946194 : -324667220) {
         case -324667220:
            return this.slots;
         case 1409946194:
            throw null;
         default:
            throw null;
      }
   }

   private int[] _native_api_42() {
      switch ((1437 * 1438 & 1) != 0 ? -733891661 : 2093479266) {
         case -733891661:
            throw null;
         case 2093479266:
            return this.slots;
         default:
            throw null;
      }
   }

   private boolean _native_api_43() {
      switch ((8093 * 8094 & 1) != 0 ? -371940269 : 1135843850) {
         case -371940269:
            throw null;
         case 1135843850:
            int[] var1 = this.slots;
            int var2 = var1.length;
            int var3 = -1526977584 ^ -1526977584;

            while (true) {
               switch (var3 < var2 ? -793617707 : -308300226) {
                  case -793617707:
                     int var4 = var1[var3];
                     switch (var4 != (76223892 ^ -76223893) + ((76223892 & -76223893) << 1) ? 833265486 : 555973689) {
                        case 555973689:
                           var3++;
                           switch (1672708563) {
                              case 1672708563:
                                 continue;
                              default:
                                 throw null;
                           }
                        case 833265486:
                           return (((95289926 ^ -95289925) + ((95289926 & -95289925) << 1)) != 0);
                        default:
                           throw null;
                     }
                  case -308300226:
                     return ((-26690881 + 26690881) != 0);
                  default:
                     throw null;
               }
            }
         default:
            throw null;
      }
   }

   private SimplePlaceholders _native_api_44() {
      switch ((4517 * 4518 & 1) != 0 ? -1059592458 : 1381821370) {
         case -1059592458:
            throw null;
         case 1381821370:
            return this.localArgs;
         default:
            throw null;
      }
   }

   private void _native_api_45(SimplePlaceholders var1) {
      switch ((9261 * 9262 & 1) != 0 ? -1162631943 : 170129371) {
         case -1162631943:
            throw null;
         case 170129371:
            this.localArgs = var1;
            return;
         default:
            throw null;
      }
   }

   private int _native_api_46() {
      switch ((588 * 589 & 1) != 0 ? -1812613445 : 114641668) {
         case -1812613445:
            throw null;
         case 114641668:
            return this.priority;
         default:
            throw null;
      }
   }

   private void _native_api_47(int var1) {
      switch ((89 * 90 & 1) != 0 ? 417302650 : -1468814170) {
         case -1468814170:
            this.priority = var1;
            return;
         case 417302650:
            throw null;
         default:
            throw null;
      }
   }

   private Map<String, String> _native_api_48() {
      switch ((9506 * 9507 & 1) != 0 ? 1655194328 : -1415940374) {
         case -1415940374:
            return this.args;
         case 1655194328:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_49(Map<String, String> var1) {
      switch ((5355 * 5356 & 1) != 0 ? -1596275226 : -657320325) {
         case -1596275226:
            throw null;
         case -657320325:
            this.args = var1;
            return;
         default:
            throw null;
      }
   }

   private int _native_api_50(Object var1) {
      switch ((9790 * 9791 & 1) != 0 ? -1235194787 : -273695937) {
         case -1235194787:
            throw null;
         case -273695937:
            return _jvm_bridge_71(this, (SlotFactory)var1);
         default:
            throw null;
      }
   }

   private static YamlValue _native_api_51(YamlValue var0) {
      switch ((9873 * 9874 & 1) != 0 ? 1471318282 : 806898025) {
         case 806898025:
            DataResult var1 = _jvm_bridge_72(var0);
            switch (var1.hasResult() ? 947643869 : 421321526) {
               case 421321526:
                  return var0;
               case 947643869:
                  YamlMap var2 = (YamlMap)var1.result();
                  _jvm_bridge_73(var2);
                  return _jvm_bridge_74(var2);
               default:
                  throw null;
            }
         case 1471318282:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_52(SlotFactory var0, SlotVariant var1) {
      switch ((2619 * 2620 & 1) != 0 ? 1606407710 : -181159841) {
         case -181159841:
            var0.variant = var1;
            return;
         case 1606407710:
            throw null;
         default:
            throw null;
      }
   }

   private static SlotVariant _native_api_53(SlotFactory var0) {
      switch ((4794 * 4795 & 1) != 0 ? 1090187823 : 1354812620) {
         case 1090187823:
            throw null;
         case 1354812620:
            return var0.variant;
         default:
            throw null;
      }
   }

   private static Supplier _jvm_bridge_54() {
      return SlotFactory::new;
   }

   private static Function _jvm_bridge_55() {
      return SlotFactory::args;
   }

   private static BiConsumer _jvm_bridge_56() {
      return SlotFactory::setArgs;
   }

   private static Function _jvm_bridge_57() {
      return SlotFactory::getLocalArgs;
   }

   private static BiConsumer _jvm_bridge_58() {
      return SlotFactory::setLocalArgs;
   }

   private static Function _jvm_bridge_59() {
      return SlotFactory::priority;
   }

   private static BiConsumer _jvm_bridge_60() {
      return SlotFactory::setPriority;
   }

   private static Function _jvm_bridge_61() {
      return var0 -> _native_api_53(var0);
   }

   private static BiConsumer _jvm_bridge_62() {
      return (var0, var1) -> _native_api_52(var0, var1);
   }

   private static Function _jvm_bridge_63() {
      return SlotFactory::slots;
   }

   private static BiConsumer _jvm_bridge_64() {
      return SlotFactory::setSlots;
   }

   private static Function _jvm_bridge_65() {
      return var0 -> _native_api_51(var0);
   }

   private static SlotContent _jvm_bridge_66(SlotFactory var0, Menu var1, ItemModel var2, PlaceholderResolver var3) {
      return var0.buildIfVisible(var1, var2, var3);
   }

   private static SlotContent _jvm_bridge_67(SlotFactory var0, ItemModel var1, PlaceholderResolver var2) {
      return var0.build(var1, var2);
   }

   private static SlotContent _jvm_bridge_68(SlotFactory var0, ItemModel var1, PlaceholderResolver var2) {
      return var0.build(var1, var2);
   }

   private static SimplePlaceholders _jvm_bridge_69(SimplePlaceholders var0) {
      return var0.copy();
   }

   private static void _jvm_bridge_70(BaseSlotContent var0, PlaceholderResolver var1) {
      var0.addCustomResolver(var1);
   }

   private static int _jvm_bridge_71(SlotFactory var0, SlotFactory var1) {
      return var0.compareTo(var1);
   }

   private static DataResult _jvm_bridge_72(YamlValue var0) {
      return var0.asYamlMap();
   }

   private static void _jvm_bridge_73(YamlMap var0) {
      ItemFixer.fixItem(var0);
   }

   private static YamlValue _jvm_bridge_74(Object var0) {
      return YamlValue.wrap(var0);
   }
}
