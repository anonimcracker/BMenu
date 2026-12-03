package t.me.bruhstudio.bruhfunmenu.yaml;

import dev.by1337.yaml.YamlMap;
import java.io.File;
import java.io.IOException;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Objects;
import java.util.function.BiConsumer;
import org.bukkit.configuration.InvalidConfigurationException;
import org.bukkit.configuration.MemorySection;
import org.bukkit.configuration.file.YamlConfiguration;
import t.me.bruhstudio.bruhfunsettings.config.api.BoostedConfiguration;
import t.me.bruhstudio.bruhfunsettings.config.api.ConfigApi;

public final class BoostedYamlMaps {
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
   private static String[] _c_ac751f;
   private static byte[][] _b_b8e6f5;

   private BoostedYamlMaps() {
   }

   public static YamlMap parse(String var0) {
      return _native_api_12(var0);
   }

   public static YamlMap load(File var0) {
      return _native_api_13(var0);
   }

   public static YamlMap load(Reader var0) {
      return _native_api_14(var0);
   }

   public static String dump(YamlMap var0) {
      return _native_api_15(var0);
   }

   private static LinkedHashMap<String, Object> toMap(MemorySection var0) {
      return _native_api_16(var0);
   }

   private static BiConsumer _lambda_bridge_6(YamlConfiguration var0) {
      return _jvm_bridge_17(var0);
   }

   private static void _sec_1186e() {
   }

   static {
      _native_clinit_18();
   }

   private static String _str_8584f4(int var0, int var1) {
      String var2 = _c_ac751f[var0];
      switch (var2 != null ? 870305286 : 1460990655) {
         case 870305286:
            return var2;
         case 1460990655:
            byte[] var3 = _b_b8e6f5[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               18,
               50,
               -120,
               100,
               9,
               32,
               88,
               58,
               122,
               -103,
               -127,
               6,
               47,
               -71,
               53,
               -109,
               -14,
               -100,
               -34,
               -45,
               -95,
               114,
               87,
               -77,
               -41,
               -46,
               75,
               -29,
               91,
               109,
               22,
               -86
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 152180991 : 1970753642) {
                  case 152180991:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-769712206) {
                        case -769712206:
                           continue;
                        default:
                           throw null;
                     }
                  case 1970753642:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_ac751f[var0] = var7;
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
      _b_b8e6f5[0] = new byte[]{-99, -59, -2, 95, -59, -62, 37, 13, -70, 53, -6, 60, -6, 95};
      _b_b8e6f5[1] = new byte[]{84, 119, -37, -51, 87, 97, 95, -109, 60, -55, -61, -95, 117, -12, 102, 42, -6, -34, -104, 122, -27, 35, 2, 22};
      _b_b8e6f5[2] = new byte[]{10, 108, 122, 115, 82, 108, -68, 47, 63};
      _b_b8e6f5[3] = new byte[]{-89, -105, 91, -123, -13, -120, -120};
      _b_b8e6f5[4] = new byte[]{-104, -8, 39, 35, -105};
      _b_b8e6f5[5] = new byte[]{2, -66, -8, 69, 25, -83};
   }

   private static YamlMap _native_api_12(String var0) {
      if ((3234 * 3235 & 1) != 0) {
         throw null;
      } else {
         BoostedConfiguration var1 = _jvm_bridge_19();

         try {
            var1.loadFromString(var0);
            return new YamlMap(_jvm_bridge_20(var1));
         } catch (InvalidConfigurationException var3) {
            throw new IllegalArgumentException(
               new String(
                  new char[]{
                     (char)('\ue80f' ^ '\ue846'),
                     (char)(19119 ^ 19137),
                     (char)(12457 ^ 12511),
                     (char)('퉁' ^ '툠'),
                     (char)('韱' ^ '鞝'),
                     (char)(10916 ^ 10957),
                     (char)('荰' ^ '茔'),
                     (char)('똋' ^ '똫'),
                     (char)(17175 ^ 17274),
                     (char)('잀' ^ '쟥'),
                     (char)('냵' ^ '낛'),
                     (char)(11611 ^ 11566),
                     (char)(31839 ^ 31871),
                     (char)('髅' ^ '骜'),
                     (char)(17213 ^ 17276),
                     (char)(23789 ^ 23712),
                     (char)(28755 ^ 28703)
                  }
               ),
               var3
            );
         }
      }
   }

   private static YamlMap _native_api_13(File var0) {
      if ((6609 * 6610 & 1) != 0) {
         throw null;
      } else {
         BoostedConfiguration var1 = _jvm_bridge_21();

         try {
            var1.load(var0);
            return new YamlMap(_jvm_bridge_22(var1));
         } catch (InvalidConfigurationException | IOException var4) {
            String var3 = var0.getName();
            throw new IllegalStateException(
               new String(
                     new char[]{
                        (char)(18790 ^ 18725),
                        (char)(19813 ^ 19716),
                        (char)(26362 ^ 26260),
                        (char)('븢' ^ '빌'),
                        (char)(11036 ^ 11123),
                        (char)('\ue6ef' ^ '\ue69b'),
                        (char)('\uea81' ^ '\ueaa1'),
                        (char)(4777 ^ 4805),
                        (char)(17574 ^ 17609),
                        (char)('\ueab0' ^ '\uead1'),
                        (char)('켳' ^ '콗'),
                        (char)('랷' ^ '랗'),
                        (char)('\uec2f' ^ '\uec76'),
                        (char)('볫' ^ '벪'),
                        (char)(24071 ^ 24138),
                        (char)('赮' ^ '财'),
                        (char)(5919 ^ 5951)
                     }
                  )
                  + var3,
               var4
            );
         }
      }
   }

   private static YamlMap _native_api_14(Reader var0) {
      if ((6452 * 6453 & 1) != 0) {
         throw null;
      } else {
         BoostedConfiguration var1 = _jvm_bridge_23();

         try {
            var1.load(var0);
            return new YamlMap(_jvm_bridge_24(var1));
         } catch (InvalidConfigurationException | IOException var3) {
            throw new IllegalStateException(
               new String(
                  new char[]{
                     (char)(13081 ^ 13146),
                     (char)('聳' ^ '耒'),
                     (char)('ꆸ' ^ 'ꇖ'),
                     (char)('즷' ^ '짙'),
                     (char)('ꥬ' ^ '꤃'),
                     (char)('ꚠ' ^ 'ꛔ'),
                     (char)('껒' ^ '껲'),
                     (char)('胎' ^ '肢'),
                     (char)(17261 ^ 17154),
                     (char)(18230 ^ 18263),
                     (char)('뉿' ^ '눛'),
                     (char)(15993 ^ 15961),
                     (char)(12057 ^ 12096),
                     (char)('Ꚃ' ^ 'ꛃ'),
                     (char)('\ue180' ^ '\ue1cd'),
                     (char)(8624 ^ 8700),
                     (char)('즴' ^ '즔'),
                     (char)('麐' ^ '黢'),
                     (char)('뼫' ^ '뽎'),
                     (char)('쌱' ^ '썐'),
                     (char)(28711 ^ 28739),
                     (char)(11562 ^ 11599),
                     (char)(5189 ^ 5175)
                  }
               ),
               var3
            );
         }
      }
   }

   private static String _native_api_15(YamlMap var0) {
      switch ((8576 * 8577 & 1) != 0 ? -537634912 : 552116293) {
         case -537634912:
            throw null;
         case 552116293:
            BoostedConfiguration var1 = _jvm_bridge_25();
            LinkedHashMap var10000 = _jvm_bridge_26(var0);
            Objects.requireNonNull(var1);
            var10000.forEach(_jvm_bridge_27(var1));
            return var1.saveToString();
         default:
            throw null;
      }
   }

   private static LinkedHashMap<String, Object> _native_api_16(MemorySection var0) {
      switch ((5290 * 5291 & 1) != 0 ? 1888289594 : -167799953) {
         case -167799953:
            LinkedHashMap var1 = new LinkedHashMap();
            Iterator var2 = var0.getKeys(((-152481431 + 152481431) != 0)).iterator();

            while (true) {
               switch (var2.hasNext() ? 135697560 : 375646868) {
                  case 135697560:
                     String var3 = (String)var2.next();
                     Object var4 = var0.get(var3);
                     label89:
                     switch (var4 instanceof MemorySection ? -1338814889 : 1794884246) {
                        case -1338814889:
                           MemorySection var5 = (MemorySection)var4;
                           var1.put(var3, _jvm_bridge_28(var5));
                           switch (-1865581289) {
                              case -1865581289:
                                 break label89;
                              default:
                                 throw null;
                           }
                        case 1794884246:
                           switch (var4 instanceof Collection ? -132067903 : 1301048752) {
                              case -132067903:
                                 Collection var6 = (Collection)var4;
                                 ArrayList var7 = new ArrayList(var6.size());
                                 Iterator var8 = var6.iterator();

                                 while (true) {
                                    switch (var8.hasNext() ? 1708111479 : -209026299) {
                                       case -209026299:
                                          var1.put(var3, var7);
                                          switch (1257146346) {
                                             case 1257146346:
                                                break label89;
                                             default:
                                                throw null;
                                          }
                                       case 1708111479:
                                          Object var9 = var8.next();

                                          Object var10001 = switch (var9 instanceof MemorySection ? 516818867 : 1986052371) {
                                             case 516818867 -> {
                                                MemorySection var10 = (MemorySection)var9;
                                                yield _jvm_bridge_29(var10);
                                                switch (1834684089) {
                                                   case 1834684089:
                                                   default:
                                                      throw null;
                                                }
                                             }
                                             case 1986052371 -> var9;
                                             default -> throw null;
                                          };

                                          var7.add(var10001);
                                          switch (778146034) {
                                             case 778146034:
                                                continue;
                                             default:
                                                throw null;
                                          }
                                       default:
                                          throw null;
                                    }
                                 }
                              case 1301048752:
                                 var1.put(var3, var4);
                                 break label89;
                              default:
                                 throw null;
                           }
                        default:
                           throw null;
                     }

                     switch (425192107) {
                        case 425192107:
                           continue;
                        default:
                           throw null;
                     }
                  case 375646868:
                     return var1;
                  default:
                     throw null;
               }
            }
         case 1888289594:
            throw null;
         default:
            throw null;
      }
   }

   private static BiConsumer _jvm_bridge_17(YamlConfiguration var0) {
      return var0::set;
   }

   private static void _native_clinit_18() {
      _c_ac751f = new String[6];
      _b_b8e6f5 = new byte[6][];
      _str_chunk_0();
      _sec_1186e();
   }

   private static BoostedConfiguration _jvm_bridge_19() {
      return ConfigApi.createConfiguration();
   }

   private static LinkedHashMap _jvm_bridge_20(MemorySection var0) {
      return toMap(var0);
   }

   private static BoostedConfiguration _jvm_bridge_21() {
      return ConfigApi.createConfiguration();
   }

   private static LinkedHashMap _jvm_bridge_22(MemorySection var0) {
      return toMap(var0);
   }

   private static BoostedConfiguration _jvm_bridge_23() {
      return ConfigApi.createConfiguration();
   }

   private static LinkedHashMap _jvm_bridge_24(MemorySection var0) {
      return toMap(var0);
   }

   private static BoostedConfiguration _jvm_bridge_25() {
      return ConfigApi.createConfiguration();
   }

   private static LinkedHashMap _jvm_bridge_26(YamlMap var0) {
      return var0.getRaw();
   }

   private static BiConsumer _jvm_bridge_27(YamlConfiguration var0) {
      return _lambda_bridge_6(var0);
   }

   private static LinkedHashMap _jvm_bridge_28(MemorySection var0) {
      return toMap(var0);
   }

   private static LinkedHashMap _jvm_bridge_29(MemorySection var0) {
      return toMap(var0);
   }
}
