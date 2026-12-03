package t.me.bruhstudio.bruhfunmenu.menu.select;

import dev.by1337.plc.PapiResolver;
import dev.by1337.plc.PlaceholderApplier;
import dev.by1337.plc.PlaceholderResolver;
import dev.by1337.plc.Placeholders;
import dev.by1337.plc.Placeholders.ParameterizedPlaceholder;
import dev.by1337.plc.Placeholders.SimplePlaceholder;
import dev.by1337.yaml.YamlMap;
import dev.by1337.yaml.YamlValue;
import dev.by1337.yaml.codec.DataResult;
import dev.by1337.yaml.codec.PipelineYamlCodecBuilder;
import dev.by1337.yaml.codec.RecordYamlCodecBuilder;
import dev.by1337.yaml.codec.YamlCodec;
import dev.by1337.yaml.codec.DataResult.ThrowingFunction;
import dev.by1337.yaml.codec.RecordYamlCodecBuilder.Function2;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import java.util.Map.Entry;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.function.IntFunction;
import java.util.function.Supplier;
import org.bukkit.NamespacedKey;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import t.me.bruhstudio.bruhfunmenu.command.PlayerContext;
import t.me.bruhstudio.bruhfunmenu.factory.MenuCodecs;
import t.me.bruhstudio.bruhfunmenu.factory.kolbasa8537946120;
import t.me.bruhstudio.bruhfunmenu.handler.trace.EventTracer;
import t.me.bruhstudio.bruhfunmenu.loader.MenuConfig;
import t.me.bruhstudio.bruhfunmenu.loader.MenuDecoder;
import t.me.bruhstudio.bruhfunmenu.loader.MenuLoader;
import t.me.bruhstudio.bruhfunmenu.menu.Menu;
import t.me.bruhstudio.bruhfunmenu.requirement.Requirement;
import t.me.bruhstudio.bruhfunmenu.util.math.FastExpressionParser;

public class SelectMenuConfig extends MenuConfig {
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
   private static final Logger log = LoggerFactory.getLogger(_str_7643cd(1, -758729019));
   private static final Random rand = new Random();
   private static final DecimalFormat df = new DecimalFormat(_str_7643cd(2, 1889534435));
   private static final PlaceholderResolver<Player> PLACEHOLDERS;
   public static final YamlCodec<SelectMenuConfig> CODEC = PipelineYamlCodecBuilder.of(_lambda_bridge_17())
      .and(MenuConfig.RAW_CODEC)
      .field(SelectMenuConfig.MenuSelector.CODEC, _str_7643cd(6, -105022361), _lambda_bridge_18(), _lambda_bridge_19())
      .build();
   private final Map<String, MenuConfig> menus = new HashMap<>();
   private SelectMenuConfig.MenuSelector selector;
   private static String[] _c_ac1485 = new String[13];
   private static byte[][] _b_39587f = new byte[13][];

   @Override
   public Menu create(Player var1, @Nullable Menu var2) {
      return this._native_api_29(var1, var2);
   }

   @Override
   public void onDecode(YamlMap var1, File var2, MenuDecoder var3) {
      this._native_api_30(var1, var2, var3);
   }

   @Override
   public void postDecode(File var1, Map<File, MenuConfig> var2) {
      this._native_api_31(var1, var2);
   }

   @Nullable
   private static <R> R tryToInt(String var0, IntFunction<R> var1) {
      return _native_api_32(var0, var1);
   }

   static {
      _str_chunk_0();
      _sec_351d53();
      Placeholders var10000 = Placeholders.create();
      String var10001 = _str_7643cd(3, -1772631564);
      Random var10002 = rand;
      Objects.requireNonNull(rand);
      PLACEHOLDERS = var10000.of(var10001, _lambda_bridge_13(var10002))
         .withParams(_str_7643cd(4, 875319801), _lambda_bridge_14())
         .withParams(_str_7643cd(5, 1541732147), _lambda_bridge_15())
         .and(PapiResolver.INSTANCE.map(_lambda_bridge_16()));
   }

   private static BiConsumer _lambda_bridge_11(Placeholders var0) {
      return _jvm_bridge_38(var0);
   }

   private static IntFunction _lambda_bridge_12(Random var0) {
      return _jvm_bridge_39(var0);
   }

   private static SimplePlaceholder _lambda_bridge_13(Random var0) {
      return _jvm_bridge_40(var0);
   }

   private static ParameterizedPlaceholder _lambda_bridge_14() {
      return _jvm_bridge_41();
   }

   private static ParameterizedPlaceholder _lambda_bridge_15() {
      return _jvm_bridge_42();
   }

   private static Function _lambda_bridge_16() {
      return _jvm_bridge_43();
   }

   private static Supplier _lambda_bridge_17() {
      return _jvm_bridge_44();
   }

   private static Function _lambda_bridge_18() {
      return _jvm_bridge_45();
   }

   private static BiConsumer _lambda_bridge_19() {
      return _jvm_bridge_46();
   }

   private static void _sec_351d53() {
   }

   private static PlaceholderResolver _f_997341() {
      return PLACEHOLDERS;
   }

   private static DecimalFormat _f_2c0f22() {
      return df;
   }

   private static Logger _f_9b8a75() {
      return log;
   }

   private static Random _f_a41d6b() {
      return rand;
   }

   private static String _str_7643cd(int var0, int var1) {
      String var2 = _c_ac1485[var0];
      switch (var2 != null ? 867597016 : 2130476667) {
         case 867597016:
            return var2;
         case 2130476667:
            byte[] var3 = _b_39587f[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -78,
               86,
               -41,
               96,
               -112,
               73,
               -113,
               -30,
               115,
               -109,
               17,
               79,
               -52,
               -67,
               82,
               40,
               -46,
               79,
               -70,
               -116,
               -2,
               -67,
               80,
               66,
               27,
               120,
               8,
               109,
               -25,
               -114,
               109,
               46
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 343985622 : 1795266075) {
                  case 343985622:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (1299715029) {
                        case 1299715029:
                           continue;
                        default:
                           throw null;
                     }
                  case 1795266075:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_ac1485[var0] = var7;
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
      _b_39587f[0] = new byte[]{-51, -34, 78, 66, -43, -40, 19, -114, 52, 16, -115, 118, -58};
      _b_39587f[1] = new byte[]{53, -110, 100, -38, 19, -118, 39, 125, -45, 75, -94, -66, 90, 110, -8, -97, 116, -115};
      _b_39587f[2] = new byte[]{114, 121, 84, 51};
      _b_39587f[3] = new byte[]{52, -2, -18, -110, 59, -30, -73, 27, -21};
      _b_39587f[4] = new byte[]{57, 102, -107, 48};
      _b_39587f[5] = new byte[]{-20, -64, 71, 83};
      _b_39587f[6] = new byte[]{-90, 79, 6, -4, -108, 65, 93, 105};
      _b_39587f[7] = new byte[]{79, 78, -58, 26, 46, 68, -107, -108, -63, -48, 13, 52, 107, -76};
      _b_39587f[8] = new byte[]{-78, 69, -23, -76, -120, 94, -27, 54, 115, -107, 62, -107, -48, -90, 108, -20, -100, 91, -111, 88, -4, -70, 104, -102};
      _b_39587f[9] = new byte[]{121, -53, -89, -42, 24, -58, -23, 86, -27};
      _b_39587f[10] = new byte[]{98, 78, 104, 103, 15, 92, 51};
      _b_39587f[11] = new byte[]{42, -74, 32, -127, 28};
      _b_39587f[12] = new byte[]{-5, 121, -54, 46, -39, 103};
   }

   private Menu _native_api_29(final Player var1, Menu var2) {
      switch ((3124 * 3125 & 1) != 0 ? 915013532 : -921530283) {
         case -921530283:
            switch (this.selector == null ? -2006197192 : -1075854231) {
               case -2006197192:
                  throw new IllegalStateException(
                     new String(
                        new char[]{
                           (char)(28799 ^ 28695),
                           (char)(19857 ^ 19952),
                           (char)(21399 ^ 21476),
                           (char)('\udd8e' ^ '\uddae'),
                           (char)('얢' ^ '엌'),
                           (char)(32574 ^ 32593),
                           (char)(16828 ^ 16796),
                           (char)(6253 ^ 6174),
                           (char)('鿁' ^ '龤'),
                           (char)(31938 ^ 31918),
                           (char)(11019 ^ 11118),
                           (char)(30955 ^ 30856),
                           (char)('쾾' ^ '쿊'),
                           (char)(14945 ^ 14862),
                           (char)('\uef98' ^ '\uefea'),
                           (char)('쏥' ^ '쏄')
                        }
                     )
                  );
               case -1075854231:
                  String var3 = this.selector
                     .select(
                        new PlayerContext() {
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
                           private static String[] _c_34fcb4;
                           private static byte[][] _b_c6a6af;

                           @Override
                           public Player getPlayer() {
                              return this._native_api_7();
                           }

                           @Override
                           public EventTracer tracer() {
                              return this._native_api_8();
                           }

                           private static void _sec_80434e() {
                           }

                           static {
                              _native_clinit_9();
                           }

                           private static String _str_3b99(int var0, int var1x) {
                              String var2 = _c_34fcb4[var0];
                              switch (var2 != null ? 1017784356 : -2022951999) {
                                 case -2022951999:
                                    byte[] var3 = _b_c6a6af[var0];
                                    byte[] var4 = new byte[var3.length];
                                    byte[] var5 = new byte[]{
                                       -54,
                                       -107,
                                       -60,
                                       88,
                                       -69,
                                       -64,
                                       109,
                                       50,
                                       93,
                                       -126,
                                       -51,
                                       29,
                                       -104,
                                       -85,
                                       80,
                                       63,
                                       -30,
                                       -25,
                                       -51,
                                       41,
                                       93,
                                       -90,
                                       -98,
                                       4,
                                       84,
                                       79,
                                       7,
                                       24,
                                       -94,
                                       119,
                                       58,
                                       -102
                                    };
                                    int var6 = 0;

                                    while (true) {
                                       switch (var6 < var3.length ? -743873752 : -348741272) {
                                          case -743873752:
                                             var4[var6] = (byte)(var3[var6] ^ var1x >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                                             var6++;
                                             switch (2069777874) {
                                                case 2069777874:
                                                   continue;
                                                default:
                                                   throw null;
                                             }
                                          case -348741272:
                                             String var7 = new String(var4, StandardCharsets.UTF_8);
                                             _c_34fcb4[var0] = var7;
                                             return var7;
                                          default:
                                             throw null;
                                       }
                                    }
                                 case 1017784356:
                                    return var2;
                                 default:
                                    throw null;
                              }
                           }

                           private static void _str_chunk_0() {
                              _b_c6a6af[0] = new byte[]{-123, 57, -46, 21, -73, 121, 112, 115, 93, 117, -42, 81, -115, 22};
                              _b_c6a6af[1] = new byte[]{
                                 67, -102, -8, -121, 42, -53, 5, -19, -44, -104, -32, -52, 13, -84, 108, -16, 37, -17, -28, -10, -42, -67, -92, -41
                              };
                              _b_c6a6af[2] = new byte[]{-98, -69, -88, 57, -84, -4, 23, 81, 84};
                              _b_c6a6af[3] = new byte[]{87, 45, 118, -49, 105, 117, -36};
                              _b_c6a6af[4] = new byte[]{63, -31, 10, 105, 90};
                              _b_c6a6af[5] = new byte[]{-116, 28, -43, 15, -3, 72};
                           }

                           private Player _native_api_7() {
                              switch ((469 * 470 & 1) != 0 ? 1975781595 : 645942430) {
                                 case 645942430:
                                    return var1;
                                 case 1975781595:
                                    throw null;
                                 default:
                                    throw null;
                              }
                           }

                           private EventTracer _native_api_8() {
                              switch ((6565 * 6566 & 1) != 0 ? 2029398002 : -2069182267) {
                                 case -2069182267:
                                    return EventTracer.NOP;
                                 case 2029398002:
                                    throw null;
                                 default:
                                    throw null;
                              }
                           }

                           private static void _native_clinit_9() {
                              _c_34fcb4 = new String[6];
                              _b_c6a6af = new byte[6][];
                              _str_chunk_0();
                              _sec_80434e();
                           }
                        },
                        _jvm_bridge_47().bind(var1)
                     );
                  switch (var3 == null ? -1861918027 : -1569002555) {
                     case -1861918027:
                        String var5 = String.valueOf(this.id);
                        throw new IllegalStateException(
                           new String(
                                 new char[]{
                                    (char)('훸' ^ '횰'),
                                    (char)(20376 ^ 20473),
                                    (char)('螅' ^ '蟶'),
                                    (char)('薗' ^ '薷'),
                                    (char)(30709 ^ 30619),
                                    (char)(28572 ^ 28659),
                                    (char)('쵝' ^ '쵽'),
                                    (char)(17523 ^ 17408),
                                    (char)('\uee73' ^ '\uee16'),
                                    (char)('鲖' ^ '鳺'),
                                    (char)('놅' ^ '뇠'),
                                    (char)(26149 ^ 26182),
                                    (char)('飲' ^ '领'),
                                    (char)(6968 ^ 6936),
                                    (char)(20334 ^ 20227),
                                    (char)(12804 ^ 12897),
                                    (char)(26971 ^ 26933),
                                    (char)('칈' ^ '츽'),
                                    (char)(31790 ^ 31759),
                                    (char)('\ued8a' ^ '\uedaa')
                                 }
                              )
                              + var5
                        );
                     case -1569002555:
                        MenuConfig var4 = this.menus.get(var3);
                        switch (var4 == null ? -844863131 : -962846555) {
                           case -962846555:
                              return _jvm_bridge_48(var4, var1, var2);
                           case -844863131:
                              throw new IllegalStateException(_str_7643cd(0, 1290987050) + var3);
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               default:
                  throw null;
            }
         case 915013532:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_30(YamlMap var1, File var2, MenuDecoder var3) {
      switch ((3716 * 3717 & 1) != 0 ? 180517687 : 476266729) {
         case 180517687:
            throw null;
         case 476266729:
            Map var4 = (Map)_jvm_bridge_51(
                  _jvm_bridge_49(
                     var1, new String(new char[]{(char)('\ue9d6' ^ '\ue9bb'), (char)('흸' ^ '휝'), (char)(8158 ^ 8112), (char)('趄' ^ '跱'), (char)(7494 ^ 7477)})
                  ),
                  _jvm_bridge_50(YamlCodec.STRING, SelectMenuConfig.FileConf.CODEC)
               )
               .result();
            switch (var4 != null ? 1593897795 : 847717720) {
               case 847717720:
                  return;
               case 1593897795:
                  Iterator var5 = var4.entrySet().iterator();

                  while (true) {
                     switch (var5.hasNext() ? -1281161150 : -1690838164) {
                        case -1690838164:
                           return;
                        case -1281161150:
                           Entry var6 = (Entry)var5.next();
                           SelectMenuConfig.FileConf var7 = (SelectMenuConfig.FileConf)var6.getValue();
                           String var8 = var7.file;
                           File var9 = _jvm_bridge_52(var2, var3.loader, var8);
                           MenuDecoder var10 = new MenuDecoder(var3.loader);
                           Map var11 = var7.replaces;
                           switch (!var11.isEmpty() ? 1927474514 : 1711025227) {
                              case 1927474514:
                                 Placeholders var12 = new Placeholders();
                                 Objects.requireNonNull(var12);
                                 var11.forEach(_jvm_bridge_53(var12));
                                 _jvm_bridge_55(var10, _jvm_bridge_54(var12, null));
                              case 1711025227:
                                 MenuConfig var13 = (MenuConfig)_jvm_bridge_56(var10, var9).getOrThrow();
                                 _jvm_bridge_57(var13, this.id);
                                 this.menus.put((String)var6.getKey(), var13);
                                 switch (2079556439) {
                                    case 2079556439:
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
         default:
            throw null;
      }
   }

   private void _native_api_31(File var1, Map<File, MenuConfig> var2) {
      switch ((9287 * 9288 & 1) != 0 ? -1323734772 : 1150647464) {
         case -1323734772:
            throw null;
         case 1150647464:
            _jvm_bridge_58(this, List.of(), new ArrayList(var2.keySet()));
            return;
         default:
            throw null;
      }
   }

   private static <R> R _native_api_32(String var0, IntFunction<R> var1) {
      if ((8331 * 8332 & 1) != 0) {
         throw null;
      } else {
         try {
            double var2 = _jvm_bridge_59(var0);
            return (R)var1.apply((int)var2);
         } catch (FastExpressionParser.MathFormatException var4) {
            return null;
         }
      }
   }

   private static void _native_api_33(SelectMenuConfig var0, SelectMenuConfig.MenuSelector var1) {
      switch ((3036 * 3037 & 1) != 0 ? -1580869445 : 79954330) {
         case -1580869445:
            throw null;
         case 79954330:
            var0.selector = var1;
            return;
         default:
            throw null;
      }
   }

   private static SelectMenuConfig.MenuSelector _native_api_34(SelectMenuConfig var0) {
      switch ((4064 * 4065 & 1) != 0 ? -799417147 : -2098070753) {
         case -2098070753:
            return var0.selector;
         case -799417147:
            throw null;
         default:
            throw null;
      }
   }

   private static OfflinePlayer _native_api_35(Player var0) {
      switch ((5604 * 5605 & 1) != 0 ? -1414754265 : -74004238) {
         case -1414754265:
            throw null;
         case -74004238:
            return var0;
         default:
            throw null;
      }
   }

   private static Object _native_api_36(String var0) {
      if ((4282 * 4283 & 1) != 0) {
         throw null;
      } else {
         try {
            return _jvm_bridge_60().format(_jvm_bridge_61(var0));
         } catch (FastExpressionParser.MathFormatException var2) {
            _jvm_bridge_62().error(_jvm_bridge_63(var2), var2);
            return null;
         }
      }
   }

   private static Object _native_api_37(String var0) {
      switch ((9949 * 9950 & 1) != 0 ? 1699613112 : -978482253) {
         case -978482253:
            Random var10001 = _jvm_bridge_64();
            Objects.requireNonNull(var10001);
            return _jvm_bridge_66(var0, _jvm_bridge_65(var10001));
         case 1699613112:
            throw null;
         default:
            throw null;
      }
   }

   private static BiConsumer _jvm_bridge_38(Placeholders var0) {
      return var0::of;
   }

   private static IntFunction _jvm_bridge_39(Random var0) {
      return var0::nextInt;
   }

   private static SimplePlaceholder _jvm_bridge_40(Random var0) {
      return var0::nextBoolean;
   }

   private static ParameterizedPlaceholder _jvm_bridge_41() {
      return var0 -> _native_api_37(var0);
   }

   private static ParameterizedPlaceholder _jvm_bridge_42() {
      return var0 -> _native_api_36(var0);
   }

   private static Function _jvm_bridge_43() {
      return var0 -> _native_api_35(var0);
   }

   private static Supplier _jvm_bridge_44() {
      return SelectMenuConfig::new;
   }

   private static Function _jvm_bridge_45() {
      return var0 -> _native_api_34(var0);
   }

   private static BiConsumer _jvm_bridge_46() {
      return (var0, var1) -> _native_api_33(var0, var1);
   }

   private static PlaceholderResolver _jvm_bridge_47() {
      return _f_997341();
   }

   private static Menu _jvm_bridge_48(MenuConfig var0, Player var1, Menu var2) {
      return var0.create(var1, var2);
   }

   private static YamlValue _jvm_bridge_49(YamlMap var0, String var1) {
      return var0.get(var1);
   }

   private static YamlCodec _jvm_bridge_50(YamlCodec var0, YamlCodec var1) {
      return YamlCodec.mapOf(var0, var1);
   }

   private static DataResult _jvm_bridge_51(YamlValue var0, YamlCodec var1) {
      return var0.decode(var1);
   }

   private static File _jvm_bridge_52(File var0, MenuLoader var1, String var2) {
      return kolbasa8537946120.kolbasa1264570983(var0, var1, var2);
   }

   private static BiConsumer _jvm_bridge_53(Placeholders var0) {
      return _lambda_bridge_11(var0);
   }

   private static PlaceholderApplier _jvm_bridge_54(Placeholders var0, Object var1) {
      return var0.bind(var1);
   }

   private static void _jvm_bridge_55(MenuDecoder var0, PlaceholderApplier var1) {
      var0.setPlaceholders(var1);
   }

   private static DataResult _jvm_bridge_56(MenuDecoder var0, File var1) {
      return var0.decode(var1);
   }

   private static void _jvm_bridge_57(MenuConfig var0, NamespacedKey var1) {
      var0.setId(var1);
   }

   private static void _jvm_bridge_58(SelectMenuConfig var0, List var1, List var2) {
      var0.supers(var1, var2);
   }

   private static double _jvm_bridge_59(String var0) {
      return FastExpressionParser.parse(var0);
   }

   private static DecimalFormat _jvm_bridge_60() {
      return _f_2c0f22();
   }

   private static double _jvm_bridge_61(String var0) {
      return FastExpressionParser.parse(var0);
   }

   private static Logger _jvm_bridge_62() {
      return _f_9b8a75();
   }

   private static String _jvm_bridge_63(FastExpressionParser.MathFormatException var0) {
      return var0.getMessage();
   }

   private static Random _jvm_bridge_64() {
      return _f_a41d6b();
   }

   private static IntFunction _jvm_bridge_65(Random var0) {
      return _lambda_bridge_12(var0);
   }

   private static Object _jvm_bridge_66(String var0, IntFunction var1) {
      return tryToInt(var0, var1);
   }

   private static class FileConf {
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
      public static final YamlCodec<SelectMenuConfig.FileConf> CODEC = RecordYamlCodecBuilder.mapOf(
            _lambda_bridge_6(),
            YamlCodec.STRING.fieldOf(_str_abadc7(0, 692731670), _lambda_bridge_7()),
            MenuCodecs.ARGS_CODEC.fieldOf(_str_abadc7(1, -1216480660), _lambda_bridge_8(), Map.of())
         )
         .whenPrimitive(YamlCodec.STRING.map(_lambda_bridge_9(), _lambda_bridge_10()));
      private final String file;
      private final Map<String, String> replaces;
      private static String[] _c_5d64a1 = new String[8];
      private static byte[][] _b_4b787b = new byte[8][];

      private FileConf(String var1, Map<String, String> var2) {
         this.file = var1;
         this.replaces = var2;
      }

      static {
         _str_chunk_0();
         _sec_59a776();
      }

      private static Function2 _lambda_bridge_6() {
         return _jvm_bridge_18();
      }

      private static Function _lambda_bridge_7() {
         return _jvm_bridge_19();
      }

      private static Function _lambda_bridge_8() {
         return _jvm_bridge_20();
      }

      private static Function _lambda_bridge_9() {
         return _jvm_bridge_21();
      }

      private static Function _lambda_bridge_10() {
         return _jvm_bridge_22();
      }

      private static void _sec_59a776() {
      }

      private static String _str_abadc7(int var0, int var1) {
         String var2 = _c_5d64a1[var0];
         switch (var2 != null ? 1093702522 : -21708205) {
            case -21708205:
               byte[] var3 = _b_4b787b[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  92,
                  -67,
                  -6,
                  127,
                  110,
                  84,
                  1,
                  -77,
                  -103,
                  -40,
                  105,
                  -84,
                  -25,
                  11,
                  -32,
                  7,
                  33,
                  -11,
                  -21,
                  -72,
                  34,
                  -84,
                  72,
                  20,
                  -42,
                  10,
                  -42,
                  -91,
                  -13,
                  -93,
                  74,
                  50
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? -733240731 : 1530606443) {
                     case -733240731:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (-1247216166) {
                           case -1247216166:
                              continue;
                           default:
                              throw null;
                        }
                     case 1530606443:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_5d64a1[var0] = var7;
                        return var7;
                     default:
                        throw null;
                  }
               }
            case 1093702522:
               return var2;
            default:
               throw null;
         }
      }

      private static void _str_chunk_0() {
         _b_4b787b[0] = new byte[]{44, -21, -36, 51};
         _b_4b787b[1] = new byte[]{66, 34, -9, -92, 99, -51, 25, 119};
         _b_4b787b[2] = new byte[]{-55, 5, -71, 15, -72, -7, 73, -49, 67, 59, 39, -35, 40, -94};
         _b_4b787b[3] = new byte[]{-18, 106, 98, -27, -60, -121, -51, 41, 43, 26, -32, 56, 73, -44, 120, -115, -35, 37, 102, 34, -110, 111, -42, -126};
         _b_4b787b[4] = new byte[]{-16, -20, 16, 91, -127, 23, -3, -107, 104};
         _b_4b787b[5] = new byte[]{-44, 66, -63, 36, -87, -90, 57};
         _b_4b787b[6] = new byte[]{-89, 101, -98, -126, -127};
         _b_4b787b[7] = new byte[]{-125, 106, 64, 109, -79, -126};
      }

      private static String _native_api_14(SelectMenuConfig.FileConf var0) {
         switch ((2835 * 2836 & 1) != 0 ? 1675945069 : -697482471) {
            case -697482471:
               return var0.file;
            case 1675945069:
               throw null;
            default:
               throw null;
         }
      }

      private static SelectMenuConfig.FileConf _native_api_15(String var0) {
         switch ((8288 * 8289 & 1) != 0 ? -1416391921 : 1523089622) {
            case -1416391921:
               throw null;
            case 1523089622:
               return new SelectMenuConfig.FileConf(var0, Map.of());
            default:
               throw null;
         }
      }

      private static Map _native_api_16(SelectMenuConfig.FileConf var0) {
         switch ((9906 * 9907 & 1) != 0 ? -1196140671 : 1425813824) {
            case -1196140671:
               throw null;
            case 1425813824:
               return var0.replaces;
            default:
               throw null;
         }
      }

      private static String _native_api_17(SelectMenuConfig.FileConf var0) {
         switch ((6828 * 6829 & 1) != 0 ? 1554780451 : -1445050049) {
            case -1445050049:
               return var0.file;
            case 1554780451:
               throw null;
            default:
               throw null;
         }
      }

      private static Function2 _jvm_bridge_18() {
         return SelectMenuConfig.FileConf::new;
      }

      private static Function _jvm_bridge_19() {
         return var0 -> _native_api_17(var0);
      }

      private static Function _jvm_bridge_20() {
         return var0 -> _native_api_16(var0);
      }

      private static Function _jvm_bridge_21() {
         return var0 -> _native_api_15(var0);
      }

      private static Function _jvm_bridge_22() {
         return var0 -> _native_api_14(var0);
      }
   }

   public interface MenuSelector {
      YamlCodec<SelectMenuConfig.MenuSelector> CODEC = YamlCodec.recursive(
         var0 -> new YamlCodec<SelectMenuConfig.MenuSelector>() {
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
               private final YamlCodec<Map<Requirement, SelectMenuConfig.MenuSelector>> map = YamlCodec.mapOf(Requirement.CODEC, var0);
               private static String[] _c_528435;
               private static byte[][] _b_bb5d72;

               public DataResult<SelectMenuConfig.MenuSelector> decode(YamlValue var1) {
                  return this._native_api_18(var1);
               }

               public YamlValue encode(SelectMenuConfig.MenuSelector var1) {
                  return this._native_api_19(var1);
               }

               private static ThrowingFunction _lambda_bridge_8() {
                  return _jvm_bridge_25();
               }

               private static ThrowingFunction _lambda_bridge_9() {
                  return _jvm_bridge_26();
               }

               private static SelectMenuConfig.MenuSelector _lambda_bridge_10(Map var0x) {
                  return _jvm_bridge_27(var0x);
               }

               private static SelectMenuConfig.MenuSelector _lambda_bridge_11(String var0x) {
                  return _jvm_bridge_28(var0x);
               }

               private static void _sec_f35546() {
               }

               static {
                  _native_clinit_29();
               }

               private static YamlCodec _f_ba6a1a() {
                  return STRING;
               }

               private static String _str_b685bf(int var0x, int var1) {
                  String var2 = _c_528435[var0x];
                  switch (var2 != null ? 2141681483 : 1213153746) {
                     case 1213153746:
                        byte[] var3 = _b_bb5d72[var0x];
                        byte[] var4 = new byte[var3.length];
                        byte[] var5 = new byte[]{
                           -53,
                           99,
                           -42,
                           85,
                           125,
                           -101,
                           -61,
                           -81,
                           92,
                           -13,
                           -91,
                           -117,
                           -65,
                           -32,
                           116,
                           -128,
                           73,
                           -94,
                           -56,
                           48,
                           88,
                           127,
                           -27,
                           -116,
                           23,
                           -14,
                           48,
                           120,
                           -35,
                           94,
                           -58,
                           125
                        };
                        int var6 = 0;

                        while (true) {
                           switch (var6 < var3.length ? 1921134454 : 1502709038) {
                              case 1502709038:
                                 String var7 = new String(var4, StandardCharsets.UTF_8);
                                 _c_528435[var0x] = var7;
                                 return var7;
                              case 1921134454:
                                 var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                                 var6++;
                                 switch (-197478114) {
                                    case -197478114:
                                       continue;
                                    default:
                                       throw null;
                                 }
                              default:
                                 throw null;
                           }
                        }
                     case 2141681483:
                        return var2;
                     default:
                        throw null;
                  }
               }

               private static void _str_chunk_0() {
                  _b_bb5d72[0] = new byte[]{17, -22, 54, 14, -28, 7, 40, -8, -55, 33, 72, -47, 63, 120};
                  _b_bb5d72[1] = new byte[]{24, 26, 19, -100, -74, -26, 82, 102, -113, -97, 113, 76, 112, -111, -79, 89, -44, -36, 24, -7, -119, 18, 38, 73};
                  _b_bb5d72[2] = new byte[]{-64, -45, 77, 34, 53, 57, 78, -38, 10};
                  _b_bb5d72[3] = new byte[]{85, 101, -112, -44, -84, -112, -122};
                  _b_bb5d72[4] = new byte[]{67, 121, -17, 114, -31};
                  _b_bb5d72[5] = new byte[]{81, 83, 49, 20, -25, -86};
               }

               private DataResult<SelectMenuConfig.MenuSelector> _native_api_18(YamlValue var1) {
                  switch ((9080 * 9081 & 1) != 0 ? 1488007578 : 1557318765) {
                     case 1488007578:
                        throw null;
                     case 1557318765:
                        return switch (_jvm_bridge_30(var1) ? 99730388 : -1630108409) {
                           case -1630108409 -> _jvm_bridge_34(var1, this.map).map(_jvm_bridge_35());
                           case 99730388 -> {
                              yield _jvm_bridge_32(var1, _jvm_bridge_31()).map(_jvm_bridge_33());
                              switch (1670732587) {
                                 case 1670732587:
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

               private YamlValue _native_api_19(SelectMenuConfig.MenuSelector var1) {
                  switch ((2317 * 2318 & 1) != 0 ? -260623234 : -2142290198) {
                     case -2142290198:
                        return _jvm_bridge_36(
                           new String(
                              new char[]{
                                 (char)(14096 ^ 14206),
                                 (char)('肯' ^ '胀'),
                                 (char)(14518 ^ 14486),
                                 (char)('걂' ^ '갫'),
                                 (char)('\ue780' ^ '\ue7ed'),
                                 (char)('蠖' ^ '衦'),
                                 (char)('ꓱ' ^ '꒝'),
                                 (char)(16203 ^ 16235),
                                 (char)(26023 ^ 26050),
                                 (char)(12525 ^ 12419),
                                 (char)('우' ^ '웓'),
                                 (char)('몥' ^ '뫊'),
                                 (char)('ꥯ' ^ 'ꤋ'),
                                 (char)('霅' ^ '靠'),
                                 (char)(6909 ^ 6799)
                              }
                           )
                        );
                     case -260623234:
                        throw null;
                     default:
                        throw null;
                  }
               }

               private YamlValue _native_api_20(Object var1) {
                  switch ((3107 * 3108 & 1) != 0 ? 724238235 : 2025574034) {
                     case 724238235:
                        throw null;
                     case 2025574034:
                        return _jvm_bridge_37(this, (SelectMenuConfig.MenuSelector)var1);
                     default:
                        throw null;
                  }
               }

               private static SelectMenuConfig.MenuSelector _native_api_21(Map var0x) {
                  switch ((9252 * 9253 & 1) != 0 ? 1518554849 : 673622885) {
                     case 673622885:
                        return _jvm_bridge_38(var0x);
                     case 1518554849:
                        throw null;
                     default:
                        throw null;
                  }
               }

               private static String _native_api_22(Map var0x, PlayerContext var1, PlaceholderApplier var2) {
                  switch ((8719 * 8720 & 1) != 0 ? -1705315666 : -633245485) {
                     case -1705315666:
                        throw null;
                     case -633245485:
                        Iterator var3 = var0x.entrySet().iterator();

                        while (true) {
                           switch (var3.hasNext() ? -770598721 : -1926389654) {
                              case -1926389654:
                                 return null;
                              case -770598721:
                                 Entry var4 = (Entry)var3.next();
                                 switch (((Requirement)var4.getKey()).test(var1, var2) ? -1358929395 : -2000237) {
                                    case -1358929395:
                                       return ((SelectMenuConfig.MenuSelector)var4.getValue()).select(var1, var2);
                                    case -2000237:
                                       switch (1536186208) {
                                          case 1536186208:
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
               }

               private static SelectMenuConfig.MenuSelector _native_api_23(String var0x) {
                  switch ((2397 * 2398 & 1) != 0 ? 1090389595 : 331548216) {
                     case 331548216:
                        String var1 = var0x.replace(new String(new char[]{(char)('\uebb5' ^ '\ueb96')}), new String(new char[]{(char)('蝙' ^ '蝷')}));
                        return _jvm_bridge_39(var1);
                     case 1090389595:
                        throw null;
                     default:
                        throw null;
                  }
               }

               private static String _native_api_24(String var0x, PlayerContext var1, PlaceholderApplier var2) {
                  switch ((2274 * 2275 & 1) != 0 ? -120114863 : -835796548) {
                     case -835796548:
                        return var0x;
                     case -120114863:
                        throw null;
                     default:
                        throw null;
                  }
               }

               private static ThrowingFunction _jvm_bridge_25() {
                  return var0xx -> _native_api_23(var0xx);
               }

               private static ThrowingFunction _jvm_bridge_26() {
                  return var0xx -> _native_api_21(var0xx);
               }

               private static SelectMenuConfig.MenuSelector _jvm_bridge_27(Map var0x) {
                  return (var1, var2) -> _native_api_22(var0x, var1, var2);
               }

               private static SelectMenuConfig.MenuSelector _jvm_bridge_28(String var0x) {
                  return (var1, var2) -> _native_api_24(var0x, var1, var2);
               }

               private static void _native_clinit_29() {
                  _c_528435 = new String[6];
                  _b_bb5d72 = new byte[6][];
                  _str_chunk_0();
                  _sec_f35546();
               }

               private static boolean _jvm_bridge_30(YamlValue var0x) {
                  return var0x.isPrimitive();
               }

               private static YamlCodec _jvm_bridge_31() {
                  return _f_ba6a1a();
               }

               private static DataResult _jvm_bridge_32(YamlValue var0x, YamlCodec var1) {
                  return var0x.decode(var1);
               }

               private static ThrowingFunction _jvm_bridge_33() {
                  return _lambda_bridge_8();
               }

               private static DataResult _jvm_bridge_34(YamlValue var0x, YamlCodec var1) {
                  return var0x.decode(var1);
               }

               private static ThrowingFunction _jvm_bridge_35() {
                  return _lambda_bridge_9();
               }

               private static YamlValue _jvm_bridge_36(Object var0x) {
                  return YamlValue.wrap(var0x);
               }

               private static YamlValue _jvm_bridge_37(YamlCodec var0x, SelectMenuConfig.MenuSelector var1) {
                  return var0x.encode(var1);
               }

               private static SelectMenuConfig.MenuSelector _jvm_bridge_38(Map var0x) {
                  return _lambda_bridge_10(var0x);
               }

               private static SelectMenuConfig.MenuSelector _jvm_bridge_39(String var0x) {
                  return _lambda_bridge_11(var0x);
               }
            }
      );

      String select(PlayerContext var1, PlaceholderApplier var2);
   }
}
