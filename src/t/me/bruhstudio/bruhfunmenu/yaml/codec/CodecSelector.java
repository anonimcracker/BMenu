package t.me.bruhstudio.bruhfunmenu.yaml.codec;

import dev.by1337.core.util.misc.Pair;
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
import java.util.function.Function;
import org.jetbrains.annotations.NotNull;

public class CodecSelector<T> implements YamlCodec<T> {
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
   private final Function<T, YamlValue> encoder;
   private final List<Pair<YamlTester, YamlCodec<? extends T>>> codecs = new ArrayList<>();
   private static String[] _c_1d1edc;
   private static byte[][] _b_a604cb;

   public CodecSelector(Function<T, YamlValue> var1) {
      this.encoder = var1;
   }

   public DataResult<T> decode(YamlValue var1) {
      return this._native_api_13(var1);
   }

   public YamlValue encode(T var1) {
      return this._native_api_14((T)var1);
   }

   @NotNull
   public SchemaType schema() {
      return this._native_api_15();
   }

   public CodecSelector<T> add(YamlTester var1, YamlCodec<? extends T> var2) {
      return this._native_api_16(var1, var2);
   }

   public CodecSelector<T> add(YamlTester var1, Function<YamlValue, DataResult<? extends T>> var2) {
      return this._native_api_17(var1, var2);
   }

   private static ThrowingFunction _lambda_bridge_7() {
      return _jvm_bridge_19();
   }

   private static void _sec_4547a6() {
   }

   static {
      _native_clinit_20();
   }

   private static String _str_9e9158(int var0, int var1) {
      String var2 = _c_1d1edc[var0];
      switch (var2 != null ? -732233571 : -345586349) {
         case -732233571:
            return var2;
         case -345586349:
            byte[] var3 = _b_a604cb[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -110,
               -53,
               -31,
               65,
               29,
               -10,
               34,
               92,
               82,
               -9,
               56,
               -83,
               106,
               -23,
               82,
               -62,
               22,
               -125,
               -62,
               123,
               17,
               -60,
               5,
               -4,
               95,
               127,
               26,
               -45,
               -21,
               -103,
               71,
               -68
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -586568685 : -865949773) {
                  case -865949773:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_1d1edc[var0] = var7;
                     return var7;
                  case -586568685:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-385331531) {
                        case -385331531:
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
      _b_a604cb[0] = new byte[]{38, 64, 96, 49, -22, 104, -88, 32, -87, 39, -76, -36, -124, 115};
      _b_a604cb[1] = new byte[]{3, 19, 68, -93, -108, 42, -45, -66, -61, 58, -116, 65, -25, 57, -9, 48, -55, 92, 114, -103, -126, 8, -90, 18};
      _b_a604cb[2] = new byte[]{24, -119, 26, 29, -44, -90, -49, 2, -123};
      _b_a604cb[3] = new byte[]{-97, -113, -59, -21, 95, -65, 5};
      _b_a604cb[4] = new byte[]{22, 81, -71, 77, -115};
      _b_a604cb[5] = new byte[]{91, -53, 102, 43, -44, -9};
   }

   private DataResult<T> _native_api_13(YamlValue var1) {
      switch ((7245 * 7246 & 1) != 0 ? -337536991 : -1526447899) {
         case -1526447899:
            Iterator var2 = this.codecs.iterator();

            while (true) {
               switch (var2.hasNext() ? -1881387799 : -631205108) {
                  case -1881387799:
                     Pair var3 = (Pair)var2.next();
                     switch (((YamlTester)_jvm_bridge_21(var3)).test(var1) ? 1025771271 : 129997247) {
                        case 129997247:
                           switch (962784157) {
                              case 962784157:
                                 continue;
                              default:
                                 throw null;
                           }
                        case 1025771271:
                           return ((YamlCodec)_jvm_bridge_22(var3)).decode(var1).mapValue(_jvm_bridge_23());
                        default:
                           throw null;
                     }
                  case -631205108:
                     String var4 = String.valueOf(_jvm_bridge_24(var1));
                     return _jvm_bridge_25(
                        new String(
                              new char[]{
                                 (char)(7547 ^ 7443),
                                 (char)(14857 ^ 14952),
                                 (char)(7591 ^ 7636),
                                 (char)('\ue02a' ^ '\ue00a'),
                                 (char)(11646 ^ 11536),
                                 (char)(27513 ^ 27414),
                                 (char)(27324 ^ 27292),
                                 (char)('ꋛ' ^ 'ꊾ'),
                                 (char)(26438 ^ 26408),
                                 (char)('轳' ^ '輐'),
                                 (char)('뿗' ^ '뾸'),
                                 (char)('뻺' ^ '뺞'),
                                 (char)(6074 ^ 6111),
                                 (char)(13546 ^ 13464),
                                 (char)(27986 ^ 28018),
                                 (char)(17068 ^ 17098),
                                 (char)(18560 ^ 18671),
                                 (char)(16736 ^ 16658),
                                 (char)(30315 ^ 30283)
                              }
                           )
                           + var4
                     );
                  default:
                     throw null;
               }
            }
         case -337536991:
            throw null;
         default:
            throw null;
      }
   }

   private YamlValue _native_api_14(T var1) {
      switch ((7540 * 7541 & 1) != 0 ? 389087855 : -397471416) {
         case -397471416:
            return this.encoder.apply((T)var1);
         case 389087855:
            throw null;
         default:
            throw null;
      }
   }

   private SchemaType _native_api_15() {
      switch ((364 * 365 & 1) != 0 ? -1169140871 : 86932608) {
         case -1169140871:
            throw null;
         case 86932608:
            return SchemaTypes.ANY;
         default:
            throw null;
      }
   }

   private CodecSelector<T> _native_api_16(YamlTester var1, YamlCodec<? extends T> var2) {
      switch ((1251 * 1252 & 1) != 0 ? 882729773 : -455016364) {
         case -455016364:
            this.codecs.add(_jvm_bridge_26(var1, var2));
            return this;
         case 882729773:
            throw null;
         default:
            throw null;
      }
   }

   private CodecSelector<T> _native_api_17(YamlTester var1, final Function<YamlValue, DataResult<? extends T>> var2) {
      switch ((2080 * 2081 & 1) != 0 ? -1069504092 : -1067813235) {
         case -1069504092:
            throw null;
         case -1067813235:
            this.codecs
               .add(
                  _jvm_bridge_27(
                     var1,
                     new YamlCodec<T>() {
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
                        private static String[] _c_25ad4b;
                        private static byte[][] _b_78bd68;

                        public DataResult<T> decode(YamlValue var1) {
                           return this._native_api_12(var1);
                        }

                        public YamlValue encode(T var1) {
                           return this._native_api_13((T)var1);
                        }

                        @NotNull
                        public SchemaType schema() {
                           return this._native_api_14();
                        }

                        private static ThrowingFunction _lambda_bridge_5() {
                           return _jvm_bridge_16();
                        }

                        private static void _sec_eb3a89() {
                        }

                        static {
                           _native_clinit_17();
                        }

                        private static String _str_e80b87(int var0, int var1) {
                           String var2x = _c_25ad4b[var0];
                           switch (var2x != null ? 1282392557 : 1961062255) {
                              case 1282392557:
                                 return var2x;
                              case 1961062255:
                                 byte[] var3 = _b_78bd68[var0];
                                 byte[] var4 = new byte[var3.length];
                                 byte[] var5 = new byte[]{
                                    -29,
                                    49,
                                    106,
                                    22,
                                    100,
                                    -44,
                                    -72,
                                    -55,
                                    88,
                                    113,
                                    -109,
                                    122,
                                    7,
                                    -14,
                                    -126,
                                    56,
                                    100,
                                    33,
                                    -103,
                                    -64,
                                    -45,
                                    69,
                                    103,
                                    106,
                                    121,
                                    -19,
                                    -96,
                                    -82,
                                    -9,
                                    -31,
                                    88,
                                    28
                                 };
                                 int var6 = 0;

                                 while (true) {
                                    switch (var6 < var3.length ? 211199149 : -902421621) {
                                       case -902421621:
                                          String var7 = new String(var4, StandardCharsets.UTF_8);
                                          _c_25ad4b[var0] = var7;
                                          return var7;
                                       case 211199149:
                                          var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                                          var6++;
                                          switch (-348224412) {
                                             case -348224412:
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
                           _b_78bd68[0] = new byte[]{-18, 13, -3, 56, 42, -3, 36, -21, 26, 22, 9, 85, 80, -33};
                           _b_78bd68[1] = new byte[]{
                              96, -28, -58, -86, -1, 5, 64, 117, -37, -79, 46, -56, -104, 47, 46, -108, -87, -13, 32, 124, 82, -124, -51, -38
                           };
                           _b_78bd68[2] = new byte[]{-25, -57, -103, 20, 35, 48, 93, -55, 1};
                           _b_78bd68[3] = new byte[]{-7, 25, 68, -30, 49, -15, -107};
                           _b_78bd68[4] = new byte[]{49, -123, 59, 68, -94};
                           _b_78bd68[5] = new byte[]{87, 82, -27, 34, -48, -74};
                        }

                        private DataResult<T> _native_api_12(YamlValue var1) {
                           switch ((5206 * 5207 & 1) != 0 ? 1215767656 : 580942000) {
                              case 580942000:
                                 return ((DataResult)var2.apply(var1)).mapValue(_jvm_bridge_18());
                              case 1215767656:
                                 throw null;
                              default:
                                 throw null;
                           }
                        }

                        private YamlValue _native_api_13(T var1) {
                           switch ((5395 * 5396 & 1) != 0 ? -1658750001 : -1391915768) {
                              case -1658750001:
                                 throw null;
                              case -1391915768:
                                 throw new UnsupportedOperationException(
                                    new String(
                                       new char[]{
                                          (char)(26834 ^ 26806),
                                          (char)(19621 ^ 19648),
                                          (char)(23438 ^ 23533),
                                          (char)(24286 ^ 24241),
                                          (char)(19966 ^ 19866),
                                          (char)(17033 ^ 17132),
                                          (char)('꿘' ^ '꿸'),
                                          (char)(29994 ^ 30021),
                                          (char)(20313 ^ 20279),
                                          (char)('ꪑ' ^ '\uaafd'),
                                          (char)('腞' ^ '脧')
                                       }
                                    )
                                 );
                              default:
                                 throw null;
                           }
                        }

                        private SchemaType _native_api_14() {
                           switch ((8042 * 8043 & 1) != 0 ? 1471949910 : -1972004298) {
                              case -1972004298:
                                 return SchemaTypes.ANY;
                              case 1471949910:
                                 throw null;
                              default:
                                 throw null;
                           }
                        }

                        private static Object _native_api_15(Object var0) {
                           switch ((9846 * 9847 & 1) != 0 ? 716412882 : 1515821102) {
                              case 716412882:
                                 throw null;
                              case 1515821102:
                                 return var0;
                              default:
                                 throw null;
                           }
                        }

                        private static ThrowingFunction _jvm_bridge_16() {
                           return var0 -> _native_api_15(var0);
                        }

                        private static void _native_clinit_17() {
                           _c_25ad4b = new String[6];
                           _b_78bd68 = new byte[6][];
                           _str_chunk_0();
                           _sec_eb3a89();
                        }

                        private static ThrowingFunction _jvm_bridge_18() {
                           return _lambda_bridge_5();
                        }
                     }
                  )
               );
            return this;
         default:
            throw null;
      }
   }

   private static Object _native_api_18(Object var0) {
      switch ((1251 * 1252 & 1) != 0 ? 722224217 : -2132434856) {
         case -2132434856:
            return var0;
         case 722224217:
            throw null;
         default:
            throw null;
      }
   }

   private static ThrowingFunction _jvm_bridge_19() {
      return var0 -> _native_api_18(var0);
   }

   private static void _native_clinit_20() {
      _c_1d1edc = new String[6];
      _b_a604cb = new byte[6][];
      _str_chunk_0();
      _sec_4547a6();
   }

   private static Object _jvm_bridge_21(Pair var0) {
      return var0.getLeft();
   }

   private static Object _jvm_bridge_22(Pair var0) {
      return var0.getRight();
   }

   private static ThrowingFunction _jvm_bridge_23() {
      return _lambda_bridge_7();
   }

   private static Object _jvm_bridge_24(YamlValue var0) {
      return var0.getRaw();
   }

   private static DataResult _jvm_bridge_25(String var0) {
      return DataResult.error(var0);
   }

   private static Pair _jvm_bridge_26(Object var0, Object var1) {
      return Pair.of(var0, var1);
   }

   private static Pair _jvm_bridge_27(Object var0, Object var1) {
      return Pair.of(var0, var1);
   }
}
