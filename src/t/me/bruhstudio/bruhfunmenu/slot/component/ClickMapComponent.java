package t.me.bruhstudio.bruhfunmenu.slot.component;

import dev.by1337.plc.PlaceholderApplier;
import dev.by1337.yaml.codec.PipelineYamlCodecBuilder;
import dev.by1337.yaml.codec.YamlCodec;
import java.lang.runtime.ObjectMethods;
import java.nio.charset.StandardCharsets;
import java.util.EnumMap;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.function.Supplier;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.Nullable;
import t.me.bruhstudio.bruhfunmenu.command.Commands;
import t.me.bruhstudio.bruhfunmenu.command.ExecuteContext;
import t.me.bruhstudio.bruhfunmenu.requirement.Requirement;

public record ClickMapComponent(Map<MenuClickType, Commands> map) {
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
   public static final ClickMapComponent EMPTY = new ClickMapComponent(Map.of());
   public static final YamlCodec<ClickMapComponent> CODEC = make(_lambda_bridge_23());
   private static String[] _c_d6d5f9 = new String[6];
   private static byte[][] _b_5c824f = new byte[6][];

   public void setClick(MenuClickType var1, Commands var2) {
      this._native_api_29(var1, var2);
   }

   @Nullable
   public Requirement get(MenuClickType var1) {
      return this._native_api_30(var1);
   }

   public boolean doClick(MenuClickType var1, ExecuteContext var2, PlaceholderApplier var3) {
      return this._native_api_31(var1, var2, var3);
   }

   @Nullable
   @Contract("!null, _ -> !null")
   public static <T> T requireNonNullElseGet(@Nullable T var0, Supplier<T> var1) {
      return _native_api_32((T)var0, var1);
   }

   public static <T> T make(Supplier<T> var0) {
      return _native_api_33(var0);
   }

   @Override
   public final String toString() {
      return this._native_api_34();
   }

   @Override
   public final int hashCode() {
      return this._native_api_35();
   }

   @Override
   public final boolean equals(Object var1) {
      return this._native_api_36(var1);
   }

   public Map<MenuClickType, Commands> map() {
      return this._native_api_37();
   }

   static {
      _str_chunk_0();
      _sec_1a4d3c();
   }

   private static Supplier _lambda_bridge_17(ClickMapComponent var0, ExecuteContext var1) {
      switch ((8096 * 8097 & 1) != 0 ? -124790691 : -1710419175) {
         case -1710419175:
            return _jvm_bridge_44(var0, var1);
         case -124790691:
            throw null;
         default:
            throw null;
      }
   }

   private static Supplier _lambda_bridge_18() {
      return _jvm_bridge_45();
   }

   private static Function _lambda_bridge_19(MenuClickType var0) {
      return _jvm_bridge_46(var0);
   }

   private static BiConsumer _lambda_bridge_20(MenuClickType var0) {
      return _jvm_bridge_47(var0);
   }

   private static Function _lambda_bridge_21() {
      return _jvm_bridge_48();
   }

   private static Function _lambda_bridge_22() {
      return _jvm_bridge_49();
   }

   private static Supplier _lambda_bridge_23() {
      return _jvm_bridge_50();
   }

   private static void _sec_1a4d3c() {
   }

   private static String _str_700f87(int var0, int var1) {
      String var2 = _c_d6d5f9[var0];
      switch (var2 != null ? -1083745602 : 762523418) {
         case -1083745602:
            return var2;
         case 762523418:
            byte[] var3 = _b_5c824f[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -43,
               -101,
               20,
               -62,
               18,
               -109,
               115,
               33,
               -3,
               1,
               -125,
               94,
               -126,
               -46,
               61,
               97,
               114,
               56,
               -22,
               115,
               54,
               91,
               106,
               -44,
               -35,
               -19,
               12,
               -62,
               -68,
               -77,
               27,
               76
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -418073503 : 1122872320) {
                  case -418073503:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (591065778) {
                        case 591065778:
                           continue;
                        default:
                           throw null;
                     }
                  case 1122872320:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_d6d5f9[var0] = var7;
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
      _b_5c824f[0] = new byte[]{-97, -104, 0, -112, 27, -123, 108, 127, -8, 89, -102, 13, -110, -64};
      _b_5c824f[1] = new byte[]{121, -56, 38, 2, -90, -60, 21, -31, 81, 71, -96, -112, 50, -119, 15, -79, -112, 108, -51, -77, -104, 28, 94, 24};
      _b_5c824f[2] = new byte[]{74, -15, 123, -68, -50, -21, 10, 93, 63};
      _b_5c824f[3] = new byte[]{16, -56, -91, 74, -104, -51, -63};
      _b_5c824f[4] = new byte[]{103, 9, -40, -20, -76};
      _b_5c824f[5] = new byte[]{26, 17, 7, -118, -35, 24};
   }

   private void _native_api_29(MenuClickType var1, Commands var2) {
      switch ((1669 * 1670 & 1) != 0 ? -1529582259 : 1811523402) {
         case -1529582259:
            throw null;
         case 1811523402:
            this.map.put(var1, var2);
            return;
         default:
            throw null;
      }
   }

   private Requirement _native_api_30(MenuClickType var1) {
      switch ((4514 * 4515 & 1) != 0 ? -1262526493 : 1357769198) {
         case -1262526493:
            throw null;
         case 1357769198:
            return this.map.get(var1);
         default:
            throw null;
      }
   }

   private boolean _native_api_31(MenuClickType var1, ExecuteContext var2, PlaceholderApplier var3) {
      switch ((2105 * 2106 & 1) != 0 ? -194371172 : -2039767949) {
         case -2039767949:
            Requirement var4 = (Requirement)_jvm_bridge_52(this.map.get(var1), _jvm_bridge_51(this, var2));
            switch (var4 != null ? -602697348 : 959774671) {
               case -602697348:
                  var4.test(var2, var3);
                  return ((-61971869 + 61971870) != 0);
               case 959774671:
                  return (((80212894 ^ -80212894) + ((80212894 & -80212894) << 1)) != 0);
               default:
                  throw null;
            }
         case -194371172:
            throw null;
         default:
            throw null;
      }
   }

   private static <T> T _native_api_32(T var0, Supplier<T> var1) {
      switch ((4277 * 4278 & 1) != 0 ? -948913508 : -1067876285) {
         case -1067876285:
            return (T)(switch (var0 != null ? 1016849556 : 1832907976) {
               case 1016849556 -> {
                  yield var0;
                  switch (-1933949667) {
                     case -1933949667:
                     default:
                        throw null;
                  }
               }
               case 1832907976 -> var1.get();
               default -> throw null;
            });
         case -948913508:
            throw null;
         default:
            throw null;
      }
   }

   private static <T> T _native_api_33(Supplier<T> var0) {
      switch ((2760 * 2761 & 1) != 0 ? -1596197456 : -225372614) {
         case -1596197456:
            throw null;
         case -225372614:
            return (T)var0.get();
         default:
            throw null;
      }
   }

   private String _native_api_34() {
      switch ((6447 * 6448 & 1) != 0 ? 1076673277 : 240424601) {
         case 240424601:
            return _jvm_bridge_53(this);
         case 1076673277:
            throw null;
         default:
            throw null;
      }
   }

   private int _native_api_35() {
      switch ((4940 * 4941 & 1) != 0 ? 994266318 : -2088656107) {
         case -2088656107:
            return _jvm_bridge_54(this);
         case 994266318:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_36(Object var1) {
      switch ((2644 * 2645 & 1) != 0 ? -2026252244 : -1543803532) {
         case -2026252244:
            throw null;
         case -1543803532:
            return _jvm_bridge_55(this, var1);
         default:
            throw null;
      }
   }

   private Map<MenuClickType, Commands> _native_api_37() {
      switch ((603 * 604 & 1) != 0 ? 160389825 : 2104601231) {
         case 160389825:
            throw null;
         case 2104601231:
            return this.map;
         default:
            throw null;
      }
   }

   private Commands _native_api_38(ExecuteContext var1) {
      switch ((4818 * 4819 & 1) != 0 ? 2113737254 : -142421636) {
         case -142421636:
            var1.tracer
               .log(
                  new String(
                     new char[]{
                        (char)(17962 ^ 17927),
                        (char)('蔩' ^ '蔗'),
                        (char)('겕' ^ '겵'),
                        (char)(31467 ^ 31364),
                        (char)(19424 ^ 19342),
                        (char)('\ue028' ^ '\ue077'),
                        (char)(29057 ^ 29154),
                        (char)('\ue8f5' ^ '\ue899'),
                        (char)('쯕' ^ '쮼'),
                        (char)(10666 ^ 10697),
                        (char)('\ude32' ^ '\ude59')
                     }
                  )
               );
            return this.map.get(MenuClickType.ANY_CLICK);
         case 2113737254:
            throw null;
         default:
            throw null;
      }
   }

   private static YamlCodec _native_api_39() {
      switch ((4902 * 4903 & 1) != 0 ? 1836573099 : -1481972150) {
         case -1481972150:
            PipelineYamlCodecBuilder var0 = _jvm_bridge_57(_jvm_bridge_56());
            MenuClickType[] var1 = _jvm_bridge_58();
            int var2 = var1.length;
            int var3 = -166071981 + 166071981;

            while (true) {
               switch (var3 < var2 ? 793844711 : 1848011559) {
                  case 793844711:
                     MenuClickType var4 = var1[var3];
                     String var5 = _jvm_bridge_59(var4);
                     _jvm_bridge_62(var0, Commands.CODEC, var5, _jvm_bridge_60(var4), _jvm_bridge_61(var4));
                     var3++;
                     switch (1022802549) {
                        case 1022802549:
                           continue;
                        default:
                           throw null;
                     }
                  case 1848011559:
                     return _jvm_bridge_63(var0).map(_jvm_bridge_64(), _jvm_bridge_65());
                  default:
                     throw null;
               }
            }
         case 1836573099:
            throw null;
         default:
            throw null;
      }
   }

   private static EnumMap _native_api_40(ClickMapComponent var0) {
      switch ((6498 * 6499 & 1) != 0 ? -24029144 : 420671360) {
         case -24029144:
            throw null;
         case 420671360:
            return new EnumMap<>(var0.map);
         default:
            throw null;
      }
   }

   private static void _native_api_41(MenuClickType var0, EnumMap var1, Commands var2) {
      switch ((7735 * 7736 & 1) != 0 ? 1326408707 : -918109225) {
         case -918109225:
            var1.put(var0, var2);
            return;
         case 1326408707:
            throw null;
         default:
            throw null;
      }
   }

   private static Commands _native_api_42(MenuClickType var0, EnumMap var1) {
      switch ((1496 * 1497 & 1) != 0 ? 898979638 : -1627836734) {
         case -1627836734:
            return (Commands)var1.get(var0);
         case 898979638:
            throw null;
         default:
            throw null;
      }
   }

   private static EnumMap _native_api_43() {
      switch ((7488 * 7489 & 1) != 0 ? -2065533806 : 1374620184) {
         case -2065533806:
            throw null;
         case 1374620184:
            return new EnumMap<>(MenuClickType.class);
         default:
            throw null;
      }
   }

   private static Supplier _jvm_bridge_44(ClickMapComponent var0, ExecuteContext var1) {
      return () -> this._native_api_38(var1);
   }

   private static Supplier _jvm_bridge_45() {
      return () -> _native_api_43();
   }

   private static Function _jvm_bridge_46(MenuClickType var0) {
      return var1 -> _native_api_42(var0, var1);
   }

   private static BiConsumer _jvm_bridge_47(MenuClickType var0) {
      return (var1, var2) -> _native_api_41(var0, var1, var2);
   }

   private static Function _jvm_bridge_48() {
      return ClickMapComponent::new;
   }

   private static Function _jvm_bridge_49() {
      return var0 -> _native_api_40(var0);
   }

   private static Supplier _jvm_bridge_50() {
      return () -> _native_api_39();
   }

   private static Supplier _jvm_bridge_51(ClickMapComponent var0, ExecuteContext var1) {
      return _lambda_bridge_17(var0, var1);
   }

   private static Object _jvm_bridge_52(Object var0, Supplier var1) {
      return requireNonNullElseGet(var0, var1);
   }

   private static String _jvm_bridge_53(ClickMapComponent var0) {
      return ("ClickMapComponent[map=" + (var0).map() + "]");
   }

   private static int _jvm_bridge_54(ClickMapComponent var0) {
      return java.util.Objects.hash((var0).map());
   }

   private static boolean _jvm_bridge_55(ClickMapComponent var0, Object var1) {
      return ((var1) instanceof ClickMapComponent _o && java.util.Objects.equals((var0).map(), _o.map()));
   }

   private static Supplier _jvm_bridge_56() {
      return _lambda_bridge_18();
   }

   private static PipelineYamlCodecBuilder _jvm_bridge_57(Supplier var0) {
      return PipelineYamlCodecBuilder.of(var0);
   }

   private static MenuClickType[] _jvm_bridge_58() {
      return MenuClickType.values();
   }

   private static String _jvm_bridge_59(MenuClickType var0) {
      return var0.getConfigKeyClick();
   }

   private static Function _jvm_bridge_60(MenuClickType var0) {
      return _lambda_bridge_19(var0);
   }

   private static BiConsumer _jvm_bridge_61(MenuClickType var0) {
      return _lambda_bridge_20(var0);
   }

   private static PipelineYamlCodecBuilder _jvm_bridge_62(PipelineYamlCodecBuilder var0, YamlCodec var1, String var2, Function var3, BiConsumer var4) {
      return var0.field(var1, var2, var3, var4);
   }

   private static YamlCodec _jvm_bridge_63(PipelineYamlCodecBuilder var0) {
      return var0.build();
   }

   private static Function _jvm_bridge_64() {
      return _lambda_bridge_21();
   }

   private static Function _jvm_bridge_65() {
      return _lambda_bridge_22();
   }
}
