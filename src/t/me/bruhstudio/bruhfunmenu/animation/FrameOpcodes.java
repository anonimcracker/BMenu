package t.me.bruhstudio.bruhfunmenu.animation;

import dev.by1337.yaml.YamlMap;
import dev.by1337.yaml.YamlValue;
import dev.by1337.yaml.codec.DataResult;
import dev.by1337.yaml.codec.YamlCodec;
import dev.by1337.yaml.codec.DataResult.ThrowingFunction;
import dev.by1337.yaml.codec.schema.JsonSchemaTypeBuilder;
import dev.by1337.yaml.codec.schema.SchemaType;
import dev.by1337.yaml.codec.schema.SchemaTypes.Type;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import t.me.bruhstudio.bruhfunmenu.animation.opcode.CommandsAnimOpcode;
import t.me.bruhstudio.bruhfunmenu.animation.opcode.CopyAnimOpcode;
import t.me.bruhstudio.bruhfunmenu.animation.opcode.CopyFromBaseAnimOpcode;
import t.me.bruhstudio.bruhfunmenu.animation.opcode.DynamicAnimOpcode;
import t.me.bruhstudio.bruhfunmenu.animation.opcode.FillAnimOpcode;
import t.me.bruhstudio.bruhfunmenu.animation.opcode.GotoAnimOpcode;
import t.me.bruhstudio.bruhfunmenu.animation.opcode.MoveAnimOpcode;
import t.me.bruhstudio.bruhfunmenu.animation.opcode.RemoveAnimOpcode;
import t.me.bruhstudio.bruhfunmenu.animation.opcode.RemoveIfNotEmptyAnimOpcode;
import t.me.bruhstudio.bruhfunmenu.animation.opcode.SetAnimOpcode;
import t.me.bruhstudio.bruhfunmenu.animation.opcode.SetIfEmptyAnimOpcode;
import t.me.bruhstudio.bruhfunmenu.animation.opcode.SetTitleOpcode;
import t.me.bruhstudio.bruhfunmenu.animation.opcode.SoundAnimOpcode;
import t.me.bruhstudio.bruhfunmenu.animation.opcode.SwapAnimOpcode;

public enum FrameOpcodes {
   SET(SetAnimOpcode.CODEC, _str_272a18(1, -204600681), _str_272a18(2, 1368721264)),
   REMOVE(RemoveAnimOpcode.CODEC, _str_272a18(4, 354926679), _str_272a18(5, 2062510458)),
   MOVE(MoveAnimOpcode.CODEC, _str_272a18(7, 1048447577), _str_272a18(8, -1673400682)),
   SWAP(SwapAnimOpcode.CODEC, _str_272a18(10, 1137772705), _str_272a18(11, -1583831654)),
   COPY(CopyAnimOpcode.CODEC, _str_272a18(13, 1697409297), _str_272a18(14, -890028256), _str_272a18(15, 683365663)),
   GOTO(GotoAnimOpcode.CODEC, _str_272a18(17, -329923287), _str_272a18(18, 1914493469)),
   SOUND(SoundAnimOpcode.CODEC, _str_272a18(20, 833647406), _str_272a18(21, -1753793092)),
   COMMANDS(CommandsAnimOpcode.CODEC, _str_272a18(23, 1526875921), _str_272a18(24, -1194711772)),
   TITLE(SetTitleOpcode.CODEC, _str_272a18(26, 2086198219), _str_272a18(27, -1037833357)),
   FILL(FillAnimOpcode.CODEC, _str_272a18(29, -2118987816), _str_272a18(30, -411366424)),
   REMOVE_IF_NOT_EMPTY(RemoveIfNotEmptyAnimOpcode.CODEC, _str_272a18(32, -1424631655), _str_272a18(33, 148704377)),
   COPY_FROM_BASE(CopyFromBaseAnimOpcode.CODEC, _str_272a18(35, -865013409), _str_272a18(36, 1379416424)),
   SET_IF_EMPTY(SetIfEmptyAnimOpcode.CODEC, _str_272a18(38, 298268060), _str_272a18(39, 2005569903)),
   DYNAMIC(DynamicAnimOpcode.CODEC, _str_272a18(41, 991478794), _str_272a18(42, -1729850896));

   public static final YamlCodec<Map<String, FrameOpcode>> FRAMES_CODEC;
   private static final Map<String, FrameOpcodes> LOOKUP = new HashMap<>();
   private static final Logger log = LoggerFactory.getLogger(_str_272a18(43, -22287160));
   private final YamlCodec<? extends FrameOpcode> codec;
   private final String id;
   private final String[] aliases;
   private static final FrameOpcodes[] $VALUES = $values();
   private static String[] _c_3306f9 = new String[44];
   private static byte[][] _b_e863ac = new byte[44][];

   private FrameOpcodes(YamlCodec<? extends FrameOpcode> var3, String var4) {
      this.codec = var3;
      this.id = var4;
      this.aliases = new String[0];
   }

   private FrameOpcodes(YamlCodec<? extends FrameOpcode> var3, String var4, String... var5) {
      this.codec = var3;
      this.id = var4;
      this.aliases = var5;
   }

   public YamlCodec<? extends FrameOpcode> getCodec() {
      return this._native_api_33();
   }

   public String getId() {
      return this._native_api_34();
   }

   public String[] aliases() {
      return this._native_api_35();
   }

   public static FrameOpcodes byId(String var0) {
      return _native_api_36(var0);
   }

   private static FrameOpcodes[] $values() {
      return _native_api_37();
   }

   static {
      _str_chunk_0();
      _str_chunk_1();
      _str_chunk_2();

      for (FrameOpcodes var3 : values()) {
         LOOKUP.put(var3.id, var3);

         for (String var7 : var3.aliases) {
            LOOKUP.put(var7, var3);
         }
      }

      FRAMES_CODEC = new YamlCodec<Map<String, FrameOpcode>>() {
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
         private SchemaType schemaType;
         private static String[] _c_f4e7c4;
         private static byte[][] _b_86e800;

         public DataResult<Map<String, FrameOpcode>> decode(YamlValue var1) {
            return this._native_api_13(var1);
         }

         public YamlValue encode(Map<String, FrameOpcode> var1) {
            return this._native_api_14(var1);
         }

         @NotNull
         public SchemaType schema() {
            return this._native_api_15();
         }

         private void buildSchemaType() {
            this._native_api_16();
         }

         private static ThrowingFunction _lambda_bridge_7() {
            return _jvm_bridge_19();
         }

         private static void _sec_4ce7eb() {
         }

         static {
            _native_clinit_20();
         }

         private static String _str_ecf3d(int var0, int var1) {
            String var2 = _c_f4e7c4[var0];
            switch (var2 != null ? -1819452938 : -892722994) {
               case -1819452938:
                  return var2;
               case -892722994:
                  byte[] var3 = _b_86e800[var0];
                  byte[] var4 = new byte[var3.length];
                  byte[] var5 = new byte[]{
                     -35,
                     -34,
                     47,
                     126,
                     -75,
                     -94,
                     -33,
                     -6,
                     -17,
                     -78,
                     86,
                     -92,
                     -114,
                     35,
                     -17,
                     19,
                     105,
                     81,
                     41,
                     57,
                     -29,
                     -66,
                     40,
                     -47,
                     95,
                     39,
                     -112,
                     102,
                     109,
                     104,
                     -31,
                     -119
                  };
                  int var6 = 0;

                  while (true) {
                     switch (var6 < var3.length ? 585200659 : 1393777051) {
                        case 585200659:
                           var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                           var6++;
                           switch (-87747751) {
                              case -87747751:
                                 continue;
                              default:
                                 throw null;
                           }
                        case 1393777051:
                           String var7 = new String(var4, StandardCharsets.UTF_8);
                           _c_f4e7c4[var0] = var7;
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
            _b_86e800[0] = new byte[]{-78};
            _b_86e800[1] = new byte[]{-42, -91, 106, -92, -3, -52, -111, 44, -85, -110, 30, 127, -33, 73};
            _b_86e800[2] = new byte[]{95, -3, 34, 10, 47, -123, -122, -114, 109, -124, 74, -34, 16, 8, -30, 119, -91, 117, 49, 77, 99, -119, 35, -87};
            _b_86e800[3] = new byte[]{48, 35, -19, -16, 27, 77, 11, 118, 95};
            _b_86e800[4] = new byte[]{-10, -7, -121, 66, -47, -120, 116};
            _b_86e800[5] = new byte[]{117, -56, 79, 41, 9};
            _b_86e800[6] = new byte[]{-108, 85, 1, -126, -4, 40};
         }

         private DataResult<Map<String, FrameOpcode>> _native_api_13(YamlValue var1) {
            switch ((5122 * 5123 & 1) != 0 ? 2018939861 : 1757863680) {
               case 1757863680:
                  return _jvm_bridge_21(var1).flatMap(_jvm_bridge_22());
               case 2018939861:
                  throw null;
               default:
                  throw null;
            }
         }

         private YamlValue _native_api_14(Map<String, FrameOpcode> var1) {
            switch ((5356 * 5357 & 1) != 0 ? 1247908680 : 1382227180) {
               case 1247908680:
                  throw null;
               case 1382227180:
                  LinkedHashMap var2 = new LinkedHashMap();
                  Iterator var3 = var1.values().iterator();

                  while (true) {
                     switch (var3.hasNext() ? -1532698643 : 532468109) {
                        case -1532698643:
                           FrameOpcode var4 = (FrameOpcode)var3.next();
                           FrameOpcodes var5 = var4.type();
                           switch (var5 != null ? 601764656 : 872431056) {
                              case 601764656:
                                 var2.put(var5.id, _jvm_bridge_23(var5.codec.encode(var4)));
                              case 872431056:
                                 break;
                              default:
                                 throw null;
                           }

                           switch (1860117977) {
                              case 1860117977:
                                 continue;
                              default:
                                 throw null;
                           }
                        case 532468109:
                           return _jvm_bridge_24(var2);
                        default:
                           throw null;
                     }
                  }
               default:
                  throw null;
            }
         }

         private SchemaType _native_api_15() {
            switch ((8399 * 8400 & 1) != 0 ? -932542083 : 1849996028) {
               case -932542083:
                  throw null;
               case 1849996028:
                  switch (this.schemaType != null ? -350898592 : 115653259) {
                     case -350898592:
                        return this.schemaType;
                     case 115653259:
                        _jvm_bridge_25(this);
                        return this.schemaType;
                     default:
                        throw null;
                  }
               default:
                  throw null;
            }
         }

         private void _native_api_16() {
            switch ((1559 * 1560 & 1) != 0 ? -307137119 : 1542205510) {
               case -307137119:
                  throw null;
               case 1542205510:
                  JsonSchemaTypeBuilder var10000 = _jvm_bridge_26();
                  Type[] var10001 = new Type[909822840 ^ 909822841];
                  var10001[(89046537 ^ -89046537) + ((89046537 & -89046537) << 1)] = Type.OBJECT;
                  JsonSchemaTypeBuilder var1 = _jvm_bridge_28(_jvm_bridge_27(var10000, var10001), ((-1604709658 ^ -1604709658) != 0));
                  FrameOpcodes[] var2 = _jvm_bridge_29();
                  int var3 = var2.length;
                  int var4 = -52419342 + 52419342;

                  label44:
                  while (true) {
                     switch (var4 < var3 ? 1623499617 : -369574502) {
                        case -369574502:
                           this.schemaType = _jvm_bridge_32(var1);
                           return;
                        case 1623499617:
                           FrameOpcodes var5 = var2[var4];
                           _jvm_bridge_30(var1, var5.id, var5.codec.schema());
                           String[] var6 = var5.aliases;
                           int var7 = var6.length;
                           int var8 = (146809276 ^ -146809276) + ((146809276 & -146809276) << 1);

                           while (true) {
                              switch (var8 < var7 ? -393736915 : -1418759077) {
                                 case -1418759077:
                                    var4++;
                                    switch (-443985166) {
                                       case -443985166:
                                          continue label44;
                                       default:
                                          throw null;
                                    }
                                 case -393736915:
                                    String var9 = var6[var8];
                                    _jvm_bridge_31(var1, var9, var5.codec.schema());
                                    var8++;
                                    switch (-1346066049) {
                                       case -1346066049:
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
               default:
                  throw null;
            }
         }

         private YamlValue _native_api_17(Object var1) {
            switch ((9056 * 9057 & 1) != 0 ? -1110147746 : -539540105) {
               case -1110147746:
                  throw null;
               case -539540105:
                  return _jvm_bridge_33(this, (Map)var1);
               default:
                  throw null;
            }
         }

         private static DataResult _native_api_18(YamlMap var0) {
            switch ((7243 * 7244 & 1) != 0 ? 122176200 : 659571983) {
               case 122176200:
                  throw null;
               case 659571983:
                  LinkedHashMap var1 = new LinkedHashMap();
                  StringBuilder var2 = new StringBuilder();
                  Iterator var3 = _jvm_bridge_34(var0).keySet().iterator();

                  while (true) {
                     switch (var3.hasNext() ? -522490142 : -589762808) {
                        case -589762808:
                           switch (!var2.isEmpty() ? 1046622222 : -2086411899) {
                              case -2086411899:
                                 return _jvm_bridge_38(var1);
                              case 1046622222:
                                 var2.setLength(var2.length() - (-76170315 + 76170316));
                                 return _jvm_bridge_37(var2.toString()).partial(var1);
                              default:
                                 throw null;
                           }
                        case -522490142:
                           String var4 = (String)var3.next();
                           FrameOpcodes var5 = _jvm_bridge_35(var4);
                           label64:
                           switch (var5 == null ? 2053579302 : -645462995) {
                              case -645462995:
                                 DataResult var6 = var5.codec.decode(_jvm_bridge_36(var0, var4));
                                 switch (var6.hasError() ? -1568267055 : -1328916151) {
                                    case -1568267055:
                                       var2.append(var6.error()).append(_str_ecf3d(0, 555126117));
                                    case -1328916151:
                                       switch (var6.hasResult() ? -2043348560 : 2085452842) {
                                          case -2043348560:
                                             var1.put(var4, (FrameOpcode)var6.result());
                                          case 2085452842:
                                             break label64;
                                          default:
                                             throw null;
                                       }
                                    default:
                                       throw null;
                                 }
                              case 2053579302:
                                 var2.append(
                                       new String(
                                          new char[]{
                                             (char)(5884 ^ 5801),
                                             (char)('횈' ^ '훦'),
                                             (char)('踻' ^ '蹐'),
                                             (char)('\ue303' ^ '\ue36d'),
                                             (char)(12167 ^ 12264),
                                             (char)('뫍' ^ '몺'),
                                             (char)(21681 ^ 21727),
                                             (char)(4430 ^ 4462),
                                             (char)(11095 ^ 11062),
                                             (char)('회' ^ '훢'),
                                             (char)(5727 ^ 5686),
                                             (char)('뭀' ^ '묭'),
                                             (char)('뀸' ^ '끙'),
                                             (char)('\ue9b4' ^ '\ue9c0'),
                                             (char)('ꝧ' ^ '꜎'),
                                             (char)(23428 ^ 23531),
                                             (char)(22755 ^ 22669),
                                             (char)('\ue695' ^ '\ue6b5'),
                                             (char)('\uda73' ^ '\uda1c'),
                                             (char)(8772 ^ 8756),
                                             (char)(24619 ^ 24648),
                                             (char)(22032 ^ 22143),
                                             (char)('\uee60' ^ '\uee04'),
                                             (char)('藸' ^ '薝'),
                                             (char)('鶣' ^ '鶃'),
                                             (char)('쬤' ^ '쭐'),
                                             (char)(22064 ^ 22089),
                                             (char)('\uda0c' ^ '\uda7c'),
                                             (char)(19705 ^ 19612),
                                             (char)('룖' ^ '룶')
                                          }
                                       )
                                    )
                                    .append(var4)
                                    .append(_str_ecf3d(0, 555126117));
                                 switch (-824545045) {
                                    case -824545045:
                                       break label64;
                                    default:
                                       throw null;
                                 }
                              default:
                                 throw null;
                           }

                           switch (-214879790) {
                              case -214879790:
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

         private static ThrowingFunction _jvm_bridge_19() {
            return var0 -> _native_api_18(var0);
         }

         private static void _native_clinit_20() {
            _c_f4e7c4 = new String[7];
            _b_86e800 = new byte[7][];
            _str_chunk_0();
            _sec_4ce7eb();
         }

         private static DataResult _jvm_bridge_21(YamlValue var0) {
            return var0.asYamlMap();
         }

         private static ThrowingFunction _jvm_bridge_22() {
            return _lambda_bridge_7();
         }

         private static Object _jvm_bridge_23(YamlValue var0) {
            return var0.getValue();
         }

         private static YamlValue _jvm_bridge_24(Object var0) {
            return YamlValue.wrap(var0);
         }

         private static void _jvm_bridge_25(YamlCodec var0) {
            var0.buildSchemaType();
         }

         private static JsonSchemaTypeBuilder _jvm_bridge_26() {
            return JsonSchemaTypeBuilder.create();
         }

         private static JsonSchemaTypeBuilder _jvm_bridge_27(JsonSchemaTypeBuilder var0, Type[] var1) {
            return var0.types(var1);
         }

         private static JsonSchemaTypeBuilder _jvm_bridge_28(JsonSchemaTypeBuilder var0, boolean var1) {
            return var0.additionalProperties(var1);
         }

         private static FrameOpcodes[] _jvm_bridge_29() {
            return FrameOpcodes.values();
         }

         private static JsonSchemaTypeBuilder _jvm_bridge_30(JsonSchemaTypeBuilder var0, String var1, SchemaType var2) {
            return var0.properties(var1, var2);
         }

         private static JsonSchemaTypeBuilder _jvm_bridge_31(JsonSchemaTypeBuilder var0, String var1, SchemaType var2) {
            return var0.properties(var1, var2);
         }

         private static SchemaType _jvm_bridge_32(JsonSchemaTypeBuilder var0) {
            return var0.build();
         }

         private static YamlValue _jvm_bridge_33(YamlCodec var0, Map var1) {
            return var0.encode(var1);
         }

         private static LinkedHashMap _jvm_bridge_34(YamlMap var0) {
            return var0.getRaw();
         }

         private static FrameOpcodes _jvm_bridge_35(String var0) {
            return FrameOpcodes.byId(var0);
         }

         private static YamlValue _jvm_bridge_36(YamlMap var0, String var1) {
            return var0.get(var1);
         }

         private static DataResult _jvm_bridge_37(String var0) {
            return DataResult.error(var0);
         }

         private static DataResult _jvm_bridge_38(Object var0) {
            return DataResult.success(var0);
         }
      };
   }

   private static FrameOpcodes[] _f_87e9db() {
      return $VALUES;
   }

   private static Map _f_5878bb() {
      return LOOKUP;
   }

   private static FrameOpcodes _f_e5f1fd() {
      return SET;
   }

   private static FrameOpcodes _f_d4b090() {
      return REMOVE;
   }

   private static FrameOpcodes _f_8737b8() {
      return MOVE;
   }

   private static FrameOpcodes _f_f38adb() {
      return SWAP;
   }

   private static FrameOpcodes _f_5a3907() {
      return COPY;
   }

   private static FrameOpcodes _f_597ad2() {
      return GOTO;
   }

   private static FrameOpcodes _f_fbd4cf() {
      return SOUND;
   }

   private static FrameOpcodes _f_d3a3b7() {
      return COMMANDS;
   }

   private static FrameOpcodes _f_c9792d() {
      return TITLE;
   }

   private static FrameOpcodes _f_c337ea() {
      return FILL;
   }

   private static FrameOpcodes _f_4be7fb() {
      return REMOVE_IF_NOT_EMPTY;
   }

   private static FrameOpcodes _f_fd5ffb() {
      return COPY_FROM_BASE;
   }

   private static FrameOpcodes _f_ee8d34() {
      return SET_IF_EMPTY;
   }

   private static FrameOpcodes _f_e032f6() {
      return DYNAMIC;
   }

   private static String _str_272a18(int var0, int var1) {
      String var2 = _c_3306f9[var0];
      switch (var2 != null ? -1403546483 : 185373205) {
         case -1403546483:
            return var2;
         case 185373205:
            byte[] var3 = _b_e863ac[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -13,
               -41,
               35,
               21,
               -70,
               118,
               117,
               -5,
               -66,
               -75,
               -77,
               49,
               44,
               -63,
               104,
               -59,
               -8,
               -67,
               54,
               67,
               -21,
               -126,
               -88,
               -68,
               109,
               112,
               -4,
               70,
               -53,
               -82,
               104,
               68
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -965522294 : 1343779109) {
                  case -965522294:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-238964874) {
                        case -238964874:
                           continue;
                        default:
                           throw null;
                     }
                  case 1343779109:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_3306f9[var0] = var7;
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
      _b_e863ac[0] = new byte[]{-128, 100, -115};
      _b_e863ac[1] = new byte[]{23, -72, -103};
      _b_e863ac[2] = new byte[]{-16, -92};
      _b_e863ac[3] = new byte[]{-55, 85, 50, -19, -124, -12};
      _b_e863ac[4] = new byte[]{-42, 114, 105, 111, -101, -45};
      _b_e863ac[5] = new byte[]{-5, -45};
      _b_e863ac[6] = new byte[]{-16, 4, -61, -120};
      _b_e863ac[7] = new byte[]{-57, -78, 43, 78};
      _b_e863ac[8] = new byte[]{8, 79};
      _b_e863ac[9] = new byte[]{77, 0, 107, -89};
      _b_e863ac[10] = new byte[]{33, -88, -109, 38};
      _b_e863ac[11] = new byte[]{26, 5};
      _b_e863ac[12] = new byte[]{118, -99, 23, 75};
      _b_e863ac[13] = new byte[]{-127, -47, 127, 9};
      _b_e863ac[14] = new byte[]{-80, -124};
   }

   private static void _str_chunk_1() {
      _b_e863ac[15] = new byte[]{-113, -14, -31};
      _b_e863ac[16] = new byte[]{-60, 112, -6, -44};
      _b_e863ac[17] = new byte[]{-67, 125, 2, -106};
      _b_e863ac[18] = new byte[]{-119, 121};
      _b_e863ac[19] = new byte[]{12, 95, -110, -120, 82};
      _b_e863ac[20] = new byte[]{-82, -53, -26, 74, -16};
      _b_e863ac[21] = new byte[]{60, -124, 48};
      _b_e863ac[22] = new byte[]{14, -127, 81, -83, 69, 33, 14, 93};
      _b_e863ac[23] = new byte[]{-127, -1, 76, 35, -54, 95, 19, -45};
      _b_e863ac[24] = new byte[]{-76, -97, -115};
      _b_e863ac[25] = new byte[]{108, 73, -25, 71, 52};
      _b_e863ac[26] = new byte[]{76, 101, 15, 5, 20};
      _b_e863ac[27] = new byte[]{-12, 72, 108};
      _b_e863ac[28] = new byte[]{-44, 56, -124, 122};
      _b_e863ac[29] = new byte[]{77, 113, -3, -8};
   }

   private static void _str_chunk_2() {
      _b_e863ac[30] = new byte[]{125, -80};
      _b_e863ac[31] = new byte[]{-86, -38, 32, 31, -25, 123, 100, -9, -13, -94, -77, 59, 115, -42, 99, -51, -93, -95, 33};
      _b_e863ac[32] = new byte[]{24, 106, 91, -47, 85, -53, 77, 57, 65, 64, -56, -11, -63, 52, 24, 3, 17, 17, 90};
      _b_e863ac[33] = new byte[]{-8, -75, -101};
      _b_e863ac[34] = new byte[]{-80, -28, -42, 34, -27, 76, -126, -38, -13, -106, 84, 30, 127, -8};
      _b_e863ac[35] = new byte[]{-49, 73, 35, -96, -56, -31, 119, 88, -116, 105, -95, -100, 0, 85};
      _b_e863ac[36] = new byte[]{-8, -120, 121};
      _b_e863ac[37] = new byte[]{-61, -106, -120, -7, -112, 52, -43, 13, -112, -31, 24, -37};
      _b_e863ac[38] = new byte[]{28, -121, -112, 41, 79, 37, -97, -113, 79, -16, 0, 89};
      _b_e863ac[39] = new byte[]{-17, 47, -52};
      _b_e863ac[40] = new byte[]{-72, -75, 63, -127, -8, 4, 100};
      _b_e863ac[41] = new byte[]{-99, 106, 85, 79, -35, -37, 14};
      _b_e863ac[42] = new byte[]{103, 63, -87};
      _b_e863ac[43] = new byte[]{121, 73, -3, -125, 52, -17, -80, 72, 19, 55, 109};
   }

   private static FrameOpcodes[] _native_api_31() {
      switch ((6777 * 6778 & 1) != 0 ? 127722884 : -1755867490) {
         case -1755867490:
            return (FrameOpcodes[])_jvm_bridge_38().clone();
         case 127722884:
            throw null;
         default:
            throw null;
      }
   }

   private static FrameOpcodes _native_api_32(String var0) {
      switch ((5129 * 5130 & 1) != 0 ? -1912569843 : -693644443) {
         case -1912569843:
            throw null;
         case -693644443:
            return Enum.valueOf(FrameOpcodes.class, var0);
         default:
            throw null;
      }
   }

   private YamlCodec<? extends FrameOpcode> _native_api_33() {
      switch ((4505 * 4506 & 1) != 0 ? -300113547 : 576968156) {
         case -300113547:
            throw null;
         case 576968156:
            return this.codec;
         default:
            throw null;
      }
   }

   private String _native_api_34() {
      switch ((1613 * 1614 & 1) != 0 ? 709866274 : 1060990836) {
         case 709866274:
            throw null;
         case 1060990836:
            return this.id;
         default:
            throw null;
      }
   }

   private String[] _native_api_35() {
      switch ((1382 * 1383 & 1) != 0 ? 462520323 : -2053702309) {
         case -2053702309:
            return this.aliases;
         case 462520323:
            throw null;
         default:
            throw null;
      }
   }

   private static FrameOpcodes _native_api_36(String var0) {
      switch ((6314 * 6315 & 1) != 0 ? -1399775322 : 1901950375) {
         case -1399775322:
            throw null;
         case 1901950375:
            return (FrameOpcodes)_jvm_bridge_39().get(var0);
         default:
            throw null;
      }
   }

   private static FrameOpcodes[] _native_api_37() {
      switch ((7251 * 7252 & 1) != 0 ? 174947138 : 1346502253) {
         case 174947138:
            throw null;
         case 1346502253:
            FrameOpcodes[] var10000 = new FrameOpcodes[(97634082 ^ -97634068) + ((97634082 & -97634068) << 1)];
            var10000[(27800799 ^ -27800799) + ((27800799 & -27800799) << 1)] = _jvm_bridge_40();
            var10000[1448536721 ^ 1448536720] = _jvm_bridge_41();
            var10000[-106910559 + 106910561] = _jvm_bridge_42();
            var10000[-1520972801 ^ -1520972804] = _jvm_bridge_43();
            var10000[-235756998 + 235757002] = _jvm_bridge_44();
            var10000[(70837449 ^ -70837444) + ((70837449 & -70837444) << 1)] = _jvm_bridge_45();
            var10000[(90020314 ^ -90020308) + ((90020314 & -90020308) << 1)] = _jvm_bridge_46();
            var10000[272329108 ^ 272329107] = _jvm_bridge_47();
            var10000[82577980 ^ 82577972] = _jvm_bridge_48();
            var10000[(198570952 ^ -198570943) + ((198570952 & -198570943) << 1)] = _jvm_bridge_49();
            var10000[1238153595 ^ 1238153585] = _jvm_bridge_50();
            var10000[-148605380 + 148605391] = _jvm_bridge_51();
            var10000[-143503405 + 143503417] = _jvm_bridge_52();
            var10000[-1006744337 ^ -1006744350] = _jvm_bridge_53();
            return var10000;
         default:
            throw null;
      }
   }

   private static FrameOpcodes[] _jvm_bridge_38() {
      return _f_87e9db();
   }

   private static Map _jvm_bridge_39() {
      return _f_5878bb();
   }

   private static FrameOpcodes _jvm_bridge_40() {
      return _f_e5f1fd();
   }

   private static FrameOpcodes _jvm_bridge_41() {
      return _f_d4b090();
   }

   private static FrameOpcodes _jvm_bridge_42() {
      return _f_8737b8();
   }

   private static FrameOpcodes _jvm_bridge_43() {
      return _f_f38adb();
   }

   private static FrameOpcodes _jvm_bridge_44() {
      return _f_5a3907();
   }

   private static FrameOpcodes _jvm_bridge_45() {
      return _f_597ad2();
   }

   private static FrameOpcodes _jvm_bridge_46() {
      return _f_fbd4cf();
   }

   private static FrameOpcodes _jvm_bridge_47() {
      return _f_d3a3b7();
   }

   private static FrameOpcodes _jvm_bridge_48() {
      return _f_c9792d();
   }

   private static FrameOpcodes _jvm_bridge_49() {
      return _f_c337ea();
   }

   private static FrameOpcodes _jvm_bridge_50() {
      return _f_4be7fb();
   }

   private static FrameOpcodes _jvm_bridge_51() {
      return _f_fd5ffb();
   }

   private static FrameOpcodes _jvm_bridge_52() {
      return _f_ee8d34();
   }

   private static FrameOpcodes _jvm_bridge_53() {
      return _f_e032f6();
   }
}
