package t.me.bruhstudio.bruhfunmenu.command;

import dev.by1337.plc.PlaceholderApplier;
import dev.by1337.yaml.YamlValue;
import dev.by1337.yaml.codec.DataResult;
import dev.by1337.yaml.codec.YamlCodec;
import dev.by1337.yaml.codec.DataResult.ThrowingFunction;
import dev.by1337.yaml.codec.schema.SchemaType;
import dev.by1337.yaml.codec.schema.SchemaTypes;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import org.jetbrains.annotations.NotNull;
import t.me.bruhstudio.bruhfunmenu.command.argument.ArgumentParamsMap;
import t.me.bruhstudio.bruhfunmenu.factory.MenuCodecs;
import t.me.bruhstudio.bruhfunmenu.handler.BreakableConditionalHandler;
import t.me.bruhstudio.bruhfunmenu.handler.ConditionalHandler;
import t.me.bruhstudio.bruhfunmenu.handler.FirstMatchHandler;
import t.me.bruhstudio.bruhfunmenu.handler.MenuEventHandler;
import t.me.bruhstudio.bruhfunmenu.handler.input.PlayerNumberInput;
import t.me.bruhstudio.bruhfunmenu.handler.trace.EventTracer;
import t.me.bruhstudio.bruhfunmenu.yaml.dfu.kolbasa8702159346;

public class Commands implements MenuEventHandler {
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
   public static final Commands EMPTY = new Commands(List.of());
   public static final YamlCodec<Commands> CODEC = YamlCodec.recursive(_lambda_bridge_12()).preDecode(kolbasa8702159346.kolbasa0682514397);
   private final List<MenuEventHandler> commands;
   private boolean hasBreak;
   private static String[] _c_7a5a1d = new String[6];
   private static byte[][] _b_7dbbfb = new byte[6][];

   public Commands(ConditionalHandler var1) {
      this.commands = new ArrayList<>();
      this.commands.add(var1);
   }

   public Commands(List<MenuEventHandler> var1, boolean var2) {
      this.commands = var1;
      this.hasBreak = var2;
   }

   public Commands(List<String> var1) {
      this.commands = new ArrayList<>();

      for (String var3 : var1) {
         if (var3.equalsIgnoreCase(
            new String(
               new char[]{
                  (char)('\ue3d7' ^ '\ue38c'),
                  (char)(17401 ^ 17307),
                  (char)('켉' ^ '콻'),
                  (char)(14114 ^ 14151),
                  (char)(14982 ^ 15079),
                  (char)('츎' ^ '칥'),
                  (char)(5849 ^ 5764)
               }
            )
         )) {
            this.hasBreak = true;
            break;
         }

         this.commands.add(new MenuCommand(var3));
      }
   }

   @Override
   public boolean test(PlayerContext var1, PlaceholderApplier var2) {
      return this._native_api_17(var1, var2);
   }

   public static Commands fromCommandsList(List<Commands> var0) {
      return _native_api_18(var0);
   }

   public boolean isHasBreak() {
      return this._native_api_19();
   }

   public boolean isEmpty() {
      return this._native_api_20();
   }

   @Override
   public YamlValue encode() {
      return this._native_api_21();
   }

   public void addHandler(MenuEventHandler var1) {
      this._native_api_22(var1);
   }

   @Override
   public String toString() {
      return this._native_api_23();
   }

   static {
      _str_chunk_0();
      _sec_45b928();
   }

   private static Function _lambda_bridge_12() {
      return _jvm_bridge_25();
   }

   private static void _sec_45b928() {
   }

   private static YamlCodec _f_c4f8c6() {
      return CODEC;
   }

   private static String _str_c61923(int var0, int var1) {
      String var2 = _c_7a5a1d[var0];
      switch (var2 != null ? 483070604 : 1636340530) {
         case 483070604:
            return var2;
         case 1636340530:
            byte[] var3 = _b_7dbbfb[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               25,
               -29,
               -67,
               -99,
               55,
               27,
               -117,
               11,
               63,
               -20,
               -93,
               -99,
               3,
               -67,
               -117,
               -126,
               44,
               -125,
               7,
               77,
               -68,
               -15,
               122,
               81,
               -94,
               -89,
               -125,
               20,
               -89,
               -11,
               21,
               122
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -512396952 : 1076225049) {
                  case -512396952:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (1398215362) {
                        case 1398215362:
                           continue;
                        default:
                           throw null;
                     }
                  case 1076225049:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_7a5a1d[var0] = var7;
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
      _b_7dbbfb[0] = new byte[]{51, 25, 45, -122, 94, -12, 16, 28, 90, 77, 62, -121, 115, 86};
      _b_7dbbfb[1] = new byte[]{6, 38, 9, 20, 48, -38, 107, -126, 32, 60, 6, 26, 0, 112, 63, 27, 125, 65, -90, -60, -95, 32, -56, -44};
      _b_7dbbfb[2] = new byte[]{-42, -66, 85, -86, -69, 84, 117, 62, -83};
      _b_7dbbfb[3] = new byte[]{-110, 97, -120, 92, -13, -108, -67};
      _b_7dbbfb[4] = new byte[]{41, 33, -11, -6, 19};
      _b_7dbbfb[5] = new byte[]{44, -52, 43, -100, 2, 53};
   }

   private boolean _native_api_17(PlayerContext var1, PlaceholderApplier var2) {
      if ((2912 * 2913 & 1) != 0) {
         throw null;
      } else if (this.commands.isEmpty()) {
         return (((95770008 ^ -95770007) + ((95770008 & -95770007) << 1)) != 0);
      } else if (!_jvm_bridge_26(this.commands, var1, var2)) {
         return ((-77148958 + 77148958) != 0);
      } else {
         int var10;
         try (EventTracer.TracerDepth var3 = var1.tracer()
               .enter(
                  new String(
                     new char[]{(char)(29282 ^ 29198), (char)(29089 ^ 29128), (char)('훌' ^ '횿'), (char)('탡' ^ '킕'), (char)(7529 ^ 7497), (char)('軪' ^ '躱')}
                  ),
                  new String(
                     new char[]{
                        (char)('츖' ^ '칋'), (char)('賱' ^ '賑'), (char)('좺' ^ '좗'), (char)('襆' ^ '襸'), (char)('뫾' ^ '뫞'), (char)('젷' ^ '젒'), (char)(14803 ^ 14752)
                     }
                  )
               )) {
            int var4 = -1038363676 ^ -1038363675;
            int var5 = this.commands.size() - (-80133568 + 80133569);

            for (int var6 = -63700924 + 63700924; var6 <= var5; var6++) {
               MenuEventHandler var7 = this.commands.get(var6);
               if (!var7.test(var1, var2)) {
                  var4 = -152322937 ^ -152322937;
               }

               if (var6 != var5) {
                  var1.tracer().log("");
               }
            }

            var3.result((boolean)var4);
            var10 = var4;
         }

         return (boolean)var10;
      }
   }

   private static Commands _native_api_18(List<Commands> var0) {
      switch ((9605 * 9606 & 1) != 0 ? 613541761 : -1980922053) {
         case -1980922053:
            ArrayList var1 = new ArrayList();
            Iterator var2 = var0.iterator();

            while (true) {
               switch (var2.hasNext() ? -1361394284 : -2088096301) {
                  case -1361394284:
                     Commands var3 = (Commands)var2.next();
                     var1.addAll(var3.commands);
                     switch (_jvm_bridge_27(var3) ? -173029540 : 1575703817) {
                        case -173029540:
                           switch (305671879) {
                              case 305671879:
                                 return new Commands(var1, (((56694667 ^ -56694667) + ((56694667 & -56694667) << 1)) != 0));
                              default:
                                 throw null;
                           }
                        case 1575703817:
                           switch (243943835) {
                              case 243943835:
                                 continue;
                              default:
                                 throw null;
                           }
                        default:
                           throw null;
                     }
                  case -2088096301:
                     return new Commands(var1, (((56694667 ^ -56694667) + ((56694667 & -56694667) << 1)) != 0));
                  default:
                     throw null;
               }
            }
         case 613541761:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_19() {
      switch ((8175 * 8176 & 1) != 0 ? -1091797148 : 1939273871) {
         case -1091797148:
            throw null;
         case 1939273871:
            return this.hasBreak;
         default:
            throw null;
      }
   }

   private boolean _native_api_20() {
      switch ((2235 * 2236 & 1) != 0 ? 1965836985 : -1944137299) {
         case -1944137299:
            return this.commands.isEmpty();
         case 1965836985:
            throw null;
         default:
            throw null;
      }
   }

   private YamlValue _native_api_21() {
      switch ((2817 * 2818 & 1) != 0 ? -2091021029 : -132730263) {
         case -2091021029:
            throw null;
         case -132730263:
            return _jvm_bridge_28().encode(this);
         default:
            throw null;
      }
   }

   private void _native_api_22(MenuEventHandler var1) {
      switch ((3557 * 3558 & 1) != 0 ? 1330048100 : -330739802) {
         case -330739802:
            this.commands.add(var1);
            return;
         case 1330048100:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_23() {
      switch ((9357 * 9358 & 1) != 0 ? -1735991989 : -576043640) {
         case -1735991989:
            throw null;
         case -576043640:
            String var10000 = String.valueOf(this.commands);
            boolean var2 = this.hasBreak;
            String var1 = var10000;
            return new String(
                  new char[]{
                     (char)(13204 ^ 13271),
                     (char)(27550 ^ 27633),
                     (char)('陻' ^ '阖'),
                     (char)(7657 ^ 7556),
                     (char)('苽' ^ '芜'),
                     (char)(25598 ^ 25488),
                     (char)('\ud9d6' ^ '\ud9b2'),
                     (char)('\uddcf' ^ '\uddbc'),
                     (char)(21725 ^ 21670),
                     (char)('\ud8a1' ^ '\ud8c2'),
                     (char)('\uea93' ^ '\ueafc'),
                     (char)(12110 ^ 12067),
                     (char)('껪' ^ '꺇'),
                     (char)('ힸ' ^ 'ퟙ'),
                     (char)('퐰' ^ '푞'),
                     (char)('鈐' ^ '鉴'),
                     (char)('\uee85' ^ '\ueef6'),
                     (char)('骨' ^ '骕')
                  }
               )
               + var1
               + new String(
                  new char[]{
                     (char)(13053 ^ 13009),
                     (char)(24740 ^ 24708),
                     (char)('\udeb0' ^ '\uded8'),
                     (char)('\ud978' ^ '\ud919'),
                     (char)(15229 ^ 15118),
                     (char)('\ue26a' ^ '\ue228'),
                     (char)(13770 ^ 13752),
                     (char)(30861 ^ 30952),
                     (char)(28331 ^ 28362),
                     (char)(6653 ^ 6550),
                     (char)(26539 ^ 26518)
                  }
               )
               + var2
               + new String(new char[]{(char)(15611 ^ 15494)});
         default:
            throw null;
      }
   }

   private static YamlCodec _native_api_24(final YamlCodec var0) {
      switch ((6409 * 6410 & 1) != 0 ? 983414900 : -1312959053) {
         case -1312959053:
            return new YamlCodec<Commands>() {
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
               private final YamlCodec<Map<String, YamlValue>> S2OBJET_MAP = YamlCodec.mapOf(STRING, YAML_VALUE);
               private final YamlCodec<Map<String, String>> S2S_MAP = YamlCodec.mapOf(STRING, MenuCodecs.MULTI_LINE_STRING);
               private static String[] _c_8508b0;
               private static byte[][] _b_524542;

               public DataResult<Commands> decode(YamlValue var1) {
                  return this._native_api_26(var1);
               }

               private static <T> void tryDecode(YamlValue var0x, YamlCodec<T> var1, StringBuilder var2, Consumer<T> var3) {
                  _native_api_27(var0x, var1, var2, var3);
               }

               public YamlValue encode(Commands var1) {
                  return this._native_api_28(var1);
               }

               @NotNull
               public SchemaType schema() {
                  return this._native_api_29();
               }

               private String fixCommand(String var1) {
                  return this._native_api_30(var1);
               }

               private static ThrowingFunction _lambda_bridge_10(<unrepresentable> var0x) {
                  return _jvm_bridge_35(var0x);
               }

               private static ThrowingFunction _lambda_bridge_11() {
                  return _jvm_bridge_36();
               }

               private static ThrowingFunction _lambda_bridge_12(<unrepresentable> var0x, YamlValue var1) {
                  switch ((3116 * 3117 & 1) != 0 ? 269556475 : 1085257593) {
                     case 269556475:
                        throw null;
                     case 1085257593:
                        return _jvm_bridge_37(var0x, var1);
                     default:
                        throw null;
                  }
               }

               private static Consumer _lambda_bridge_13(List var0x) {
                  return _jvm_bridge_38(var0x);
               }

               private static Consumer _lambda_bridge_14(List var0x) {
                  return _jvm_bridge_39(var0x);
               }

               private static Consumer _lambda_bridge_15(List var0x) {
                  return _jvm_bridge_40(var0x);
               }

               private static Consumer _lambda_bridge_16(List var0x) {
                  return _jvm_bridge_41(var0x);
               }

               private static BiConsumer _lambda_bridge_17(StringBuilder var0x) {
                  return _jvm_bridge_42(var0x);
               }

               private static void _sec_1d6bd0() {
               }

               static {
                  _native_clinit_43();
               }

               private static YamlCodec _f_2ea29a() {
                  return STRING;
               }

               private static YamlCodec _f_e8e802() {
                  return MULTI_LINE_STRING;
               }

               private static String _str_7c69de(int var0x, int var1) {
                  String var2 = _c_8508b0[var0x];
                  switch (var2 != null ? 851965141 : 368302712) {
                     case 368302712:
                        byte[] var3 = _b_524542[var0x];
                        byte[] var4 = new byte[var3.length];
                        byte[] var5 = new byte[]{
                           -1,
                           -101,
                           39,
                           89,
                           -119,
                           49,
                           -56,
                           -58,
                           -124,
                           -1,
                           -24,
                           108,
                           126,
                           30,
                           123,
                           53,
                           -43,
                           -15,
                           11,
                           -116,
                           77,
                           0,
                           -20,
                           -37,
                           122,
                           18,
                           72,
                           99,
                           -63,
                           120,
                           -93,
                           -49
                        };
                        int var6 = 0;

                        while (true) {
                           switch (var6 < var3.length ? 600682177 : -1676458837) {
                              case -1676458837:
                                 String var7 = new String(var4, StandardCharsets.UTF_8);
                                 _c_8508b0[var0x] = var7;
                                 return var7;
                              case 600682177:
                                 var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                                 var6++;
                                 switch (1563218915) {
                                    case 1563218915:
                                       continue;
                                    default:
                                       throw null;
                                 }
                              default:
                                 throw null;
                           }
                        }
                     case 851965141:
                        return var2;
                     default:
                        throw null;
                  }
               }

               private static void _str_chunk_0() {
                  _b_524542[0] = new byte[]{29, 123, 28, 109, 112, -58, -25, -22, 113, 20, -42, 94};
                  _b_524542[1] = new byte[]{-5, -114, 63, -55, -124};
                  _b_524542[2] = new byte[]{-50, -127};
                  _b_524542[3] = new byte[]{-118, -74, -72, -89};
                  _b_524542[4] = new byte[]{127};
                  _b_524542[5] = new byte[]{-98, -31};
                  _b_524542[6] = new byte[]{95, -31, 13, -52, 44, 65};
                  _b_524542[7] = new byte[]{-115, -82, -60, 36, -4, 7};
                  _b_524542[8] = new byte[]{-12, 65, -69, -124, -128, -22, 93, 5};
                  _b_524542[9] = new byte[]{-121, 29, -16, -18, -54, -79, 30, 101, -11, 125, 63, -58, 17};
                  _b_524542[10] = new byte[]{-22, -71, 54, 67, -127, 34, -54, -63, -103, -57};
                  _b_524542[11] = new byte[]{119, 82, 106, -70};
                  _b_524542[12] = new byte[]{-106, 86, -112, 25};
                  _b_524542[13] = new byte[]{-32, -27, -40, 123, -85, 65, 38, -48, -106, -112, 17, 75};
                  _b_524542[14] = new byte[]{-122};
               }

               private static void _str_chunk_1() {
                  _b_524542[15] = new byte[]{70};
                  _b_524542[16] = new byte[]{39};
                  _b_524542[17] = new byte[]{-20};
                  _b_524542[18] = new byte[]{-118, 125, -8, 57, -4, -57, 0, -21, -88, 15, 123};
                  _b_524542[19] = new byte[]{-59, 95, 1, -61, -119, -4, -63};
                  _b_524542[20] = new byte[]{67, -27, 110, 48, 2, 103, -119, -87, 0, -123, -24};
                  _b_524542[21] = new byte[]{91, -55, -121, -121, 110, 118, 99, 20, 111, -10, 69, -77, -128, 93};
                  _b_524542[22] = new byte[]{79, -29, -36, -23, 33, 77, 103, 118, 52, -110, 2, -46, -46, 110, -128, -107, 43, -114, -27, 60, -1, 108, 17, 103};
                  _b_524542[23] = new byte[]{-102, 17, -28, 91, -81, -87, 29, -58, -68};
                  _b_524542[24] = new byte[]{21, -75, 58, -88, 44, 18, -42};
                  _b_524542[25] = new byte[]{-63, -55, 101, 10, -93};
                  _b_524542[26] = new byte[]{127, 57, -69, 97, 9, -110};
               }

               private DataResult<Commands> _native_api_26(YamlValue var1) {
                  switch ((7618 * 7619 & 1) != 0 ? 1999434434 : -1799209119) {
                     case -1799209119:
                        switch (_jvm_bridge_44(var1) ? -361944865 : -1602373193) {
                           case -1602373193:
                              return switch (_jvm_bridge_47(var1) ? 506000679 : 1178642347) {
                                 case 506000679 -> {
                                    yield _jvm_bridge_48(var1, var0).mapValue(_jvm_bridge_49());
                                    switch (1728839993) {
                                       case 1728839993:
                                       default:
                                          throw null;
                                    }
                                 }
                                 case 1178642347 -> this.S2OBJET_MAP.decode(var1).flatMap(_jvm_bridge_50(this, var1));
                                 default -> throw null;
                              };
                           case -361944865:
                              return _jvm_bridge_45().decode(var1).mapValue(_jvm_bridge_46(this));
                           default:
                              throw null;
                        }
                     case 1999434434:
                        throw null;
                     default:
                        throw null;
                  }
               }

               private static <T> void _native_api_27(YamlValue var0x, YamlCodec<T> var1, StringBuilder var2, Consumer<T> var3) {
                  switch ((5415 * 5416 & 1) != 0 ? 1704857858 : -234821722) {
                     case -234821722:
                        DataResult var4 = var1.decode(var0x);
                        switch (var4.hasError() ? -1345617626 : 1867318801) {
                           case -1345617626:
                              var2.append(var4.error()).append(new String(new char[]{(char)(20197 ^ 20207)}));
                           case 1867318801:
                              switch (var4.hasResult() ? -1993516930 : -1945105531) {
                                 case -1993516930:
                                    var3.accept(var4.result());
                                 case -1945105531:
                                    return;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case 1704857858:
                        throw null;
                     default:
                        throw null;
                  }
               }

               private YamlValue _native_api_28(Commands var1) {
                  switch ((932 * 933 & 1) != 0 ? 703564460 : 793043783) {
                     case 703564460:
                        throw null;
                     case 793043783:
                        ArrayList var2 = new ArrayList();
                        Iterator var3 = var1.commands.iterator();

                        while (true) {
                           switch (var3.hasNext() ? 1751197110 : 1005860592) {
                              case 1005860592:
                                 switch (var1.hasBreak ? 528695870 : 721557899) {
                                    case 528695870:
                                       var2.add(
                                          new String(
                                             new char[]{
                                                (char)(17157 ^ 17246),
                                                (char)('\uece8' ^ '\uec8a'),
                                                (char)('짆' ^ '즴'),
                                                (char)(12361 ^ 12332),
                                                (char)('藀' ^ '薡'),
                                                (char)('딂' ^ '땩'),
                                                (char)('裟' ^ '袂')
                                             }
                                          )
                                       );
                                    case 721557899:
                                       return _jvm_bridge_52(var2);
                                    default:
                                       throw null;
                                 }
                              case 1751197110:
                                 MenuEventHandler var4 = (MenuEventHandler)var3.next();
                                 var2.add(_jvm_bridge_51(var4.encode()));
                                 switch (-1577948678) {
                                    case -1577948678:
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

               private SchemaType _native_api_29() {
                  switch ((1850 * 1851 & 1) != 0 ? 865185640 : -221455303) {
                     case -221455303:
                        return SchemaTypes.ANY;
                     case 865185640:
                        throw null;
                     default:
                        throw null;
                  }
               }

               private String _native_api_30(String var1) {
                  switch ((6658 * 6659 & 1) != 0 ? 1440390644 : 831651237) {
                     case 831651237:
                        switch (var1.startsWith(new String(new char[]{(char)('퐗' ^ '푌')})) ? -671876834 : -1295776189) {
                           case -1295776189:
                              String var2 = var1.replace(
                                 new String(new char[]{(char)(5495 ^ 5501)}),
                                 new String(
                                    new char[]{
                                       (char)('ꬬ' ^ '\uab10'),
                                       (char)(11109 ^ 11015),
                                       (char)(15560 ^ 15546),
                                       (char)(9032 ^ 9078),
                                       (char)(30446 ^ 30418),
                                       (char)('ꢐ' ^ '꣢'),
                                       (char)('춫' ^ '췎'),
                                       (char)(30159 ^ 30140),
                                       (char)('딞' ^ '땻'),
                                       (char)(22670 ^ 22778),
                                       (char)('쌧' ^ '쌙')
                                    }
                                 )
                              );
                              return new String(
                                    new char[]{
                                       (char)(6883 ^ 6840),
                                       (char)('\ue31c' ^ '\ue371'),
                                       (char)(5870 ^ 5771),
                                       (char)(27390 ^ 27277),
                                       (char)(7247 ^ 7228),
                                       (char)('끵' ^ '뀔'),
                                       (char)('쮨' ^ '쯏'),
                                       (char)(11849 ^ 11820),
                                       (char)('ꦂ' ^ '꧟'),
                                       (char)('ꬽ' ^ '\uab1d')
                                    }
                                 )
                                 + var2;
                           case -671876834:
                              switch (1445795209) {
                                 case 1445795209:
                                    return var1;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case 1440390644:
                        throw null;
                     default:
                        throw null;
                  }
               }

               private YamlValue _native_api_31(Object var1) {
                  switch ((9636 * 9637 & 1) != 0 ? 451622095 : -275171428) {
                     case -275171428:
                        return _jvm_bridge_53(this, (Commands)var1);
                     case 451622095:
                        throw null;
                     default:
                        throw null;
                  }
               }

               private DataResult _native_api_32(YamlValue var1, Map var2) {
                  switch ((4048 * 4049 & 1) != 0 ? 1019047996 : -603238647) {
                     case -603238647:
                        ArrayList var3;
                        StringBuilder var4;
                        var3 = new ArrayList();
                        var4 = new StringBuilder();
                        label341:
                        switch (var2.containsKey(_str_7c69de(0, 1095402896)) ? 65579107 : -979399427) {
                           case -979399427:
                              switch (var2.containsKey(_str_7c69de(1, -545424533)) ? -922405527 : -1306083428) {
                                 case -1306083428:
                                    switch (!var2.containsKey(_str_7c69de(2, 2099606869)) ? 518128471 : -323268914) {
                                       case 518128471:
                                          switch (var2.containsKey(_str_7c69de(3, -1679015664)) ? 1419359345 : -1946773644) {
                                             case -1946773644:
                                                break label341;
                                             case 1419359345:
                                                break;
                                             default:
                                                throw null;
                                          }
                                       case -323268914:
                                          YamlCodec var16 = ConditionalHandler.CODEC;
                                          Objects.requireNonNull(var3);
                                          _jvm_bridge_59(var1, var16, var4, _jvm_bridge_58(var3));
                                          break label341;
                                       default:
                                          throw null;
                                    }
                                 case -922405527:
                                    YamlValue var10000 = (YamlValue)var2.get(_str_7c69de(1, -545424533));
                                    YamlCodec var15 = FirstMatchHandler.CODEC;
                                    Objects.requireNonNull(var3);
                                    _jvm_bridge_57(var10000, var15, var4, _jvm_bridge_56(var3));
                                    switch (-847451875) {
                                       case -847451875:
                                          break label341;
                                       default:
                                          throw null;
                                    }
                                 default:
                                    throw null;
                              }
                           case 65579107:
                              YamlCodec var10001 = BreakableConditionalHandler.CODEC;
                              Objects.requireNonNull(var3);
                              _jvm_bridge_55(var1, var10001, var4, _jvm_bridge_54(var3));
                              switch (1661272099) {
                                 case 1661272099:
                                    break label341;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }

                        int var5 = (175412232 ^ -175412232) + ((175412232 & -175412232) << 1);
                        StringBuilder var6 = new StringBuilder();
                        Iterator var7 = var2.keySet().iterator();

                        while (true) {
                           switch (var7.hasNext() ? 1013441909 : 1139891582) {
                              case 1013441909:
                                 label355: {
                                    String var8 = (String)var7.next();
                                    switch (!var8.startsWith(_str_7c69de(4, 966294692)) ? -2098927699 : 77492697) {
                                       case -2098927699:
                                          switch (!var8.equals(_str_7c69de(5, 1449139208)) ? -2145647205 : -920839146) {
                                             case -2145647205:
                                                switch (!var8.equals(_str_7c69de(6, -200860471)) ? -125519736 : 785451411) {
                                                   case -125519736:
                                                      label280:
                                                      switch (!var8.equals(_str_7c69de(7, 315511579)) ? 357747942 : -1030996738) {
                                                         case -1030996738:
                                                            break;
                                                         case 357747942:
                                                            switch (!var8.equals(_str_7c69de(1, -545424533)) ? 1118966169 : -781627200) {
                                                               case -781627200:
                                                                  break label280;
                                                               case 1118966169:
                                                                  switch (!var8.equals(_str_7c69de(0, 1095402896)) ? -964913056 : -496787561) {
                                                                     case -964913056:
                                                                        switch (!var8.equals(_str_7c69de(8, -1326336664)) ? 1990734413 : -957576140) {
                                                                           case -957576140:
                                                                              break label280;
                                                                           case 1990734413:
                                                                              switch (!var8.equals(_str_7c69de(9, -826678500)) ? 596897986 : 549365189) {
                                                                                 case 549365189:
                                                                                    break label280;
                                                                                 case 596897986:
                                                                                    switch (!var8.equals(_str_7c69de(2, 2099606869)) ? -318481683 : -1495348144) {
                                                                                       case -1495348144:
                                                                                          break label280;
                                                                                       case -318481683:
                                                                                          switch (!var8.equals(_str_7c69de(3, -1679015664))
                                                                                             ? 982435705
                                                                                             : -6274482) {
                                                                                             case -6274482:
                                                                                                break label280;
                                                                                             case 982435705:
                                                                                                YamlValue var9 = (YamlValue)var2.get(var8);
                                                                                                switch (var8.equals(_str_7c69de(10, 1868647548))
                                                                                                   ? 953222225
                                                                                                   : 305938987) {
                                                                                                   case 305938987:
                                                                                                      label248:
                                                                                                      switch (_jvm_bridge_62(var9) ? 253900710 : -617322052) {
                                                                                                         case -617322052:
                                                                                                            break;
                                                                                                         case 253900710:
                                                                                                            switch (!var8.equals(_str_7c69de(11, -1926710809))
                                                                                                               ? 1546598588
                                                                                                               : -861405941) {
                                                                                                               case 1546598588:
                                                                                                                  switch (!var8.equals(
                                                                                                                        _str_7c69de(12, 735357963)
                                                                                                                     )
                                                                                                                     ? -1768074577
                                                                                                                     : 53634375) {
                                                                                                                     case -1768074577:
                                                                                                                        switch (!var8.equals(
                                                                                                                              _str_7c69de(13, 1234968445)
                                                                                                                           )
                                                                                                                           ? -50475956
                                                                                                                           : 282634485) {
                                                                                                                           case -50475956:
                                                                                                                              break label248;
                                                                                                                           case 282634485:
                                                                                                                              break;
                                                                                                                           default:
                                                                                                                              throw null;
                                                                                                                        }
                                                                                                                     case 53634375:
                                                                                                                        break;
                                                                                                                     default:
                                                                                                                        throw null;
                                                                                                                  }
                                                                                                               case -861405941:
                                                                                                                  var6.append(var8)
                                                                                                                     .append(_str_7c69de(20, 488638947));
                                                                                                                  Map var10 = (Map)this.S2S_MAP
                                                                                                                     .decode(var9)
                                                                                                                     .getOrThrow();
                                                                                                                  var10.forEach(_jvm_bridge_65(var6));
                                                                                                                  switch (!var10.isEmpty()
                                                                                                                     ? 1155890804
                                                                                                                     : -1736972609) {
                                                                                                                     case 1155890804:
                                                                                                                        var6.setLength(
                                                                                                                           var6.length()
                                                                                                                              - (1777000974 ^ 1777000975)
                                                                                                                        );
                                                                                                                     case -1736972609:
                                                                                                                        String var11 = var6.toString();
                                                                                                                        switch (var11.equalsIgnoreCase(
                                                                                                                              _str_7c69de(19, -11229599)
                                                                                                                           )
                                                                                                                           ? -1693657558
                                                                                                                           : -495593863) {
                                                                                                                           case -1693657558:
                                                                                                                              var5 = -746362707 ^ -746362708;
                                                                                                                              switch (159005291) {
                                                                                                                                 case 159005291:
                                                                                                                                    break label355;
                                                                                                                                 default:
                                                                                                                                    throw null;
                                                                                                                              }
                                                                                                                           case -495593863:
                                                                                                                              var3.add(
                                                                                                                                 new MenuCommand(
                                                                                                                                    var6.toString()
                                                                                                                                 )
                                                                                                                              );
                                                                                                                              var6.setLength(
                                                                                                                                 (27423340 ^ -27423340)
                                                                                                                                    + (
                                                                                                                                       (27423340 & -27423340)
                                                                                                                                          << 1
                                                                                                                                    )
                                                                                                                              );
                                                                                                                              break label280;
                                                                                                                           default:
                                                                                                                              throw null;
                                                                                                                        }
                                                                                                                     default:
                                                                                                                        throw null;
                                                                                                                  }
                                                                                                               default:
                                                                                                                  throw null;
                                                                                                            }
                                                                                                         default:
                                                                                                            throw null;
                                                                                                      }

                                                                                                      var6.append(_str_7c69de(14, -431810014))
                                                                                                         .append(var8)
                                                                                                         .append(_str_7c69de(15, 67836644));
                                                                                                      String var13 = (String)_jvm_bridge_64(
                                                                                                            (YamlValue)var2.get(var8), _jvm_bridge_63()
                                                                                                         )
                                                                                                         .getOrThrow();
                                                                                                      switch (!var13.isBlank() ? -1550226384 : 428207416) {
                                                                                                         case -1550226384:
                                                                                                            var6.append(_str_7c69de(16, -1572945928))
                                                                                                               .append(
                                                                                                                  var13.replace(
                                                                                                                     _str_7c69de(17, -1058663399),
                                                                                                                     _str_7c69de(18, 1588429897)
                                                                                                                  )
                                                                                                               );
                                                                                                         case 428207416:
                                                                                                            String var14 = var6.toString();
                                                                                                            switch (var14.equalsIgnoreCase(
                                                                                                                  _str_7c69de(19, -11229599)
                                                                                                               )
                                                                                                               ? -411181628
                                                                                                               : 1449727934) {
                                                                                                               case -411181628:
                                                                                                                  var5 = -248616823 + 248616824;
                                                                                                                  switch (-235304357) {
                                                                                                                     case -235304357:
                                                                                                                        break label355;
                                                                                                                     default:
                                                                                                                        throw null;
                                                                                                                  }
                                                                                                               case 1449727934:
                                                                                                                  var3.add(new MenuCommand(var6.toString()));
                                                                                                                  var6.setLength(
                                                                                                                     (74181723 ^ -74181723)
                                                                                                                        + ((74181723 & -74181723) << 1)
                                                                                                                  );
                                                                                                                  switch (-1411929576) {
                                                                                                                     case -1411929576:
                                                                                                                        break label280;
                                                                                                                     default:
                                                                                                                        throw null;
                                                                                                                  }
                                                                                                               default:
                                                                                                                  throw null;
                                                                                                            }
                                                                                                         default:
                                                                                                            throw null;
                                                                                                      }
                                                                                                   case 953222225:
                                                                                                      YamlCodec var17 = PlayerNumberInput.CODEC;
                                                                                                      Objects.requireNonNull(var3);
                                                                                                      _jvm_bridge_61(var9, var17, var4, _jvm_bridge_60(var3));
                                                                                                      switch (1363019845) {
                                                                                                         case 1363019845:
                                                                                                            break label280;
                                                                                                         default:
                                                                                                            throw null;
                                                                                                      }
                                                                                                   default:
                                                                                                      throw null;
                                                                                                }
                                                                                             default:
                                                                                                throw null;
                                                                                          }
                                                                                       default:
                                                                                          throw null;
                                                                                    }
                                                                                 default:
                                                                                    throw null;
                                                                              }
                                                                           default:
                                                                              throw null;
                                                                        }
                                                                     case -496787561:
                                                                        break label280;
                                                                     default:
                                                                        throw null;
                                                                  }
                                                               default:
                                                                  throw null;
                                                            }
                                                         default:
                                                            throw null;
                                                      }
                                                   case 785451411:
                                                      break;
                                                   default:
                                                      throw null;
                                                }
                                             case -920839146:
                                                break;
                                             default:
                                                throw null;
                                          }
                                       case 77492697:
                                          break;
                                       default:
                                          throw null;
                                    }

                                    switch (-265502958) {
                                       case -265502958:
                                          continue;
                                       default:
                                          throw null;
                                    }
                                 }
                              case 1139891582:
                                 break;
                              default:
                                 throw null;
                           }

                           Commands var12 = new Commands(var3, (boolean)var5);
                           switch (var4.isEmpty() ? -1464627874 : -2010918430) {
                              case -2010918430:
                                 var4.setLength(var4.length() - (-37452402 + 37452403));
                                 return _jvm_bridge_67(var4.toString()).partial(var12);
                              case -1464627874:
                                 return _jvm_bridge_66(var12);
                              default:
                                 throw null;
                           }
                        }
                     case 1019047996:
                        throw null;
                     default:
                        throw null;
                  }
               }

               private static void _native_api_33(StringBuilder var0x, String var1, String var2) {
                  switch ((8743 * 8744 & 1) != 0 ? -334621418 : -717162050) {
                     case -717162050:
                        var0x.append((char)(-1651926533 ^ -1651926567))
                           .append(_jvm_bridge_68(var1))
                           .append(new String(new char[]{(char)('蝪' ^ '蝈'), (char)(13084 ^ 13089), (char)('ꓯ' ^ '\ua4cd')}))
                           .append(
                              _jvm_bridge_69(
                                 var2.replace(
                                    new String(new char[]{(char)('큽' ^ '퀡'), (char)(23996 ^ 24018)}), new String(new char[]{(char)('\ude04' ^ '\ude0e')})
                                 )
                              )
                           )
                           .append(new String(new char[]{(char)(25115 ^ 25145), (char)(20390 ^ 20362)}));
                        return;
                     case -334621418:
                        throw null;
                     default:
                        throw null;
                  }
               }

               private Commands _native_api_34(String var1) {
                  switch ((4412 * 4413 & 1) != 0 ? 237885992 : 515386145) {
                     case 237885992:
                        throw null;
                     case 515386145:
                        return new Commands(List.of(_jvm_bridge_70(this, var1)));
                     default:
                        throw null;
                  }
               }

               private static ThrowingFunction _jvm_bridge_35(<unrepresentable> var0x) {
                  return var1 -> this._native_api_34(var1);
               }

               private static ThrowingFunction _jvm_bridge_36() {
                  return Commands::fromCommandsList;
               }

               private static ThrowingFunction _jvm_bridge_37(<unrepresentable> var0x, YamlValue var1) {
                  return var2 -> this._native_api_32(var1, var2);
               }

               private static Consumer _jvm_bridge_38(List var0x) {
                  return var0x::add;
               }

               private static Consumer _jvm_bridge_39(List var0x) {
                  return var0x::add;
               }

               private static Consumer _jvm_bridge_40(List var0x) {
                  return var0x::add;
               }

               private static Consumer _jvm_bridge_41(List var0x) {
                  return var0x::add;
               }

               private static BiConsumer _jvm_bridge_42(StringBuilder var0x) {
                  return (var1, var2) -> _native_api_33(var0x, var1, var2);
               }

               private static void _native_clinit_43() {
                  _c_8508b0 = new String[27];
                  _b_524542 = new byte[27][];
                  _str_chunk_0();
                  _str_chunk_1();
                  _sec_1d6bd0();
               }

               private static boolean _jvm_bridge_44(YamlValue var0x) {
                  return var0x.isPrimitive();
               }

               private static YamlCodec _jvm_bridge_45() {
                  return _f_2ea29a();
               }

               private static ThrowingFunction _jvm_bridge_46(<unrepresentable> var0x) {
                  return _lambda_bridge_10(var0x);
               }

               private static boolean _jvm_bridge_47(YamlValue var0x) {
                  return var0x.isList();
               }

               private static DataResult _jvm_bridge_48(YamlValue var0x, YamlCodec var1) {
                  return var0x.asList(var1);
               }

               private static ThrowingFunction _jvm_bridge_49() {
                  return _lambda_bridge_11();
               }

               private static ThrowingFunction _jvm_bridge_50(<unrepresentable> var0x, YamlValue var1) {
                  return _lambda_bridge_12(var0x, var1);
               }

               private static Object _jvm_bridge_51(YamlValue var0x) {
                  return var0x.getRaw();
               }

               private static YamlValue _jvm_bridge_52(Object var0x) {
                  return YamlValue.wrap(var0x);
               }

               private static YamlValue _jvm_bridge_53(YamlCodec var0x, Commands var1) {
                  return var0x.encode(var1);
               }

               private static Consumer _jvm_bridge_54(List var0x) {
                  return _lambda_bridge_13(var0x);
               }

               private static void _jvm_bridge_55(YamlValue var0x, YamlCodec var1, StringBuilder var2, Consumer var3) {
                  tryDecode(var0x, var1, var2, var3);
               }

               private static Consumer _jvm_bridge_56(List var0x) {
                  return _lambda_bridge_14(var0x);
               }

               private static void _jvm_bridge_57(YamlValue var0x, YamlCodec var1, StringBuilder var2, Consumer var3) {
                  tryDecode(var0x, var1, var2, var3);
               }

               private static Consumer _jvm_bridge_58(List var0x) {
                  return _lambda_bridge_15(var0x);
               }

               private static void _jvm_bridge_59(YamlValue var0x, YamlCodec var1, StringBuilder var2, Consumer var3) {
                  tryDecode(var0x, var1, var2, var3);
               }

               private static Consumer _jvm_bridge_60(List var0x) {
                  return _lambda_bridge_16(var0x);
               }

               private static void _jvm_bridge_61(YamlValue var0x, YamlCodec var1, StringBuilder var2, Consumer var3) {
                  tryDecode(var0x, var1, var2, var3);
               }

               private static boolean _jvm_bridge_62(YamlValue var0x) {
                  return var0x.isMap();
               }

               private static YamlCodec _jvm_bridge_63() {
                  return _f_e8e802();
               }

               private static DataResult _jvm_bridge_64(YamlValue var0x, YamlCodec var1) {
                  return var0x.decode(var1);
               }

               private static BiConsumer _jvm_bridge_65(StringBuilder var0x) {
                  return _lambda_bridge_17(var0x);
               }

               private static DataResult _jvm_bridge_66(Object var0x) {
                  return DataResult.success(var0x);
               }

               private static DataResult _jvm_bridge_67(String var0x) {
                  return DataResult.error(var0x);
               }

               private static String _jvm_bridge_68(String var0x) {
                  return ArgumentParamsMap.escape(var0x);
               }

               private static String _jvm_bridge_69(String var0x) {
                  return ArgumentParamsMap.escape(var0x);
               }

               private static String _jvm_bridge_70(YamlCodec var0x, String var1) {
                  return var0x.fixCommand(var1);
               }
            };
         case 983414900:
            throw null;
         default:
            throw null;
      }
   }

   private static Function _jvm_bridge_25() {
      return var0 -> _native_api_24(var0);
   }

   private static boolean _jvm_bridge_26(List var0, PlayerContext var1, PlaceholderApplier var2) {
      return kolbasa0841327956.kolbasa4126739580(var0, var1, var2);
   }

   private static boolean _jvm_bridge_27(Commands var0) {
      return var0.isHasBreak();
   }

   private static YamlCodec _jvm_bridge_28() {
      return _f_c4f8c6();
   }
}
