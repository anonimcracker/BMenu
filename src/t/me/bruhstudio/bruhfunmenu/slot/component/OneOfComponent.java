package t.me.bruhstudio.bruhfunmenu.slot.component;

import dev.by1337.yaml.YamlValue;
import dev.by1337.yaml.codec.DataResult;
import dev.by1337.yaml.codec.YamlCodec;
import dev.by1337.yaml.codec.DataResult.ThrowingFunction;
import dev.by1337.yaml.codec.schema.SchemaType;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import java.lang.runtime.ObjectMethods;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import t.me.bruhstudio.bruhfunmenu.slot.SlotVariant;

public class OneOfComponent {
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
   public static final YamlCodec<OneOfComponent> CODEC = new YamlCodec<OneOfComponent>() {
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
      static final YamlCodec<Map<String, SlotVariant>> MAP_CODEC = YamlCodec.mapOf(YamlCodec.STRING, SlotVariant.CODEC);
      static final YamlCodec<List<SlotVariant>> LIST_CODEC = SlotVariant.CODEC.listOf();
      static final SchemaType SCHEMA_TYPE = MAP_CODEC.schema().or(new SchemaType[]{LIST_CODEC.schema()});
      private static String[] _c_af38ed = new String[6];
      private static byte[][] _b_22a4d = new byte[6][];

      public DataResult<OneOfComponent> decode(YamlValue var1) {
         return this._native_api_18(var1);
      }

      public YamlValue encode(OneOfComponent var1) {
         return this._native_api_19(var1);
      }

      @NotNull
      public SchemaType schema() {
         return this._native_api_20();
      }

      static {
         _str_chunk_0();
         _sec_25be95();
      }

      private static ThrowingFunction _lambda_bridge_8() {
         return _jvm_bridge_24();
      }

      private static ThrowingFunction _lambda_bridge_9() {
         return _jvm_bridge_25();
      }

      private static void _sec_25be95() {
      }

      private static YamlCodec _f_cb2b55() {
         return MAP_CODEC;
      }

      private static YamlCodec _f_80b109() {
         return LIST_CODEC;
      }

      private static YamlCodec _f_57e5fb() {
         return MAP_CODEC;
      }

      private static SchemaType _f_13de9e() {
         return SCHEMA_TYPE;
      }

      private static String _str_437dd(int var0, int var1) {
         String var2 = _c_af38ed[var0];
         switch (var2 != null ? 1843154334 : -1988528245) {
            case -1988528245:
               byte[] var3 = _b_22a4d[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  -83,
                  -46,
                  51,
                  -89,
                  -82,
                  87,
                  -70,
                  48,
                  83,
                  127,
                  -20,
                  97,
                  -49,
                  88,
                  29,
                  -70,
                  -116,
                  93,
                  80,
                  -100,
                  119,
                  -80,
                  35,
                  59,
                  83,
                  -48,
                  -99,
                  102,
                  -106,
                  25,
                  93,
                  -17
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? -84468204 : -1828252425) {
                     case -1828252425:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_af38ed[var0] = var7;
                        return var7;
                     case -84468204:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (-1322252399) {
                           case -1322252399:
                              continue;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               }
            case 1843154334:
               return var2;
            default:
               throw null;
         }
      }

      private static void _str_chunk_0() {
         _b_22a4d[0] = new byte[]{106, -109, 24, -23, 42, 3, -102, 114, -37, 101, -54, 46, 82, 8};
         _b_22a4d[1] = new byte[]{-105, 79, 60, 123, -116, -50, -31, -20, 105, -9, -14, -77, -23, -51, 18, 118, -8, -57, 74, 64, 79, 57, 42, -21};
         _b_22a4d[2] = new byte[]{-50, 26, 98, -59, -114, -115, -3, 80, 109};
         _b_22a4d[3] = new byte[]{-53, 18, -67, 51, -121, -102, 55};
         _b_22a4d[4] = new byte[]{-31, -31, -62, -107, -10};
         _b_22a4d[5] = new byte[]{34, -80, 29, -13, 33, 52};
      }

      private DataResult<OneOfComponent> _native_api_18(YamlValue var1) {
         switch ((9693 * 9694 & 1) != 0 ? 89969257 : 1973124961) {
            case 89969257:
               throw null;
            case 1973124961:
               return switch (!_jvm_bridge_26(var1) ? -1510690751 : 1934221252) {
                  case -1510690751 -> {
                     yield _jvm_bridge_27().decode(var1).flatMap(_jvm_bridge_28());
                     switch (1819606647) {
                        case 1819606647:
                        default:
                           throw null;
                     }
                  }
                  case 1934221252 -> _jvm_bridge_29().decode(var1).flatMap(_jvm_bridge_30());
                  default -> throw null;
               };
            default:
               throw null;
         }
      }

      private YamlValue _native_api_19(OneOfComponent var1) {
         switch ((5188 * 5189 & 1) != 0 ? 204644276 : -1550339397) {
            case -1550339397:
               LinkedHashMap var2 = new LinkedHashMap();
               OneOfComponent.Entry[] var3 = var1.entries;
               int var4 = var3.length;
               int var5 = 884595074 ^ 884595074;

               while (true) {
                  switch (var5 < var4 ? 1451344310 : 207226768) {
                     case 207226768:
                        return _jvm_bridge_31().encode(var2);
                     case 1451344310:
                        OneOfComponent.Entry var6 = var3[var5];
                        var2.put(var6.name, var6.variant);
                        var5++;
                        switch (801707109) {
                           case 801707109:
                              continue;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               }
            case 204644276:
               throw null;
            default:
               throw null;
         }
      }

      private SchemaType _native_api_20() {
         switch ((3559 * 3560 & 1) != 0 ? 1061305535 : -828950718) {
            case -828950718:
               return _jvm_bridge_32();
            case 1061305535:
               throw null;
            default:
               throw null;
         }
      }

      private YamlValue _native_api_21(Object var1) {
         switch ((5771 * 5772 & 1) != 0 ? 1204814508 : 1243433216) {
            case 1204814508:
               throw null;
            case 1243433216:
               return _jvm_bridge_33(this, (OneOfComponent)var1);
            default:
               throw null;
         }
      }

      private static DataResult _native_api_22(List var0) {
         switch ((6734 * 6735 & 1) != 0 ? -1249536576 : 1956021970) {
            case -1249536576:
               throw null;
            case 1956021970:
               OneOfComponent.Entry[] var1 = new OneOfComponent.Entry[var0.size()];
               int var2 = -164863505 ^ -164863505;
               Iterator var3 = var0.iterator();

               while (true) {
                  switch (var3.hasNext() ? 117518229 : 205915735) {
                     case 117518229:
                        SlotVariant var4 = (SlotVariant)var3.next();
                        var1[var2] = new OneOfComponent.Entry(var4, var2, new String(new char[]{(char)(12800 ^ 12836)}) + var2);
                        var2++;
                        switch (-9170940) {
                           case -9170940:
                              continue;
                           default:
                              throw null;
                        }
                     case 205915735:
                        return _jvm_bridge_34(new OneOfComponent(var1));
                     default:
                        throw null;
                  }
               }
            default:
               throw null;
         }
      }

      private static DataResult _native_api_23(Map var0) {
         switch ((1899 * 1900 & 1) != 0 ? -132080827 : -1547064571) {
            case -1547064571:
               OneOfComponent.Entry[] var1 = new OneOfComponent.Entry[var0.size()];
               int var2 = 1247684738 ^ 1247684738;
               Iterator var3 = var0.entrySet().iterator();

               while (true) {
                  switch (var3.hasNext() ? -501573214 : -478774582) {
                     case -501573214:
                        Map.Entry var4 = (Map.Entry)var3.next();
                        var1[var2] = new OneOfComponent.Entry((SlotVariant)var4.getValue(), var2, (String)var4.getKey());
                        var2++;
                        switch (580101800) {
                           case 580101800:
                              continue;
                           default:
                              throw null;
                        }
                     case -478774582:
                        return _jvm_bridge_35(new OneOfComponent(var1));
                     default:
                        throw null;
                  }
               }
            case -132080827:
               throw null;
            default:
               throw null;
         }
      }

      private static ThrowingFunction _jvm_bridge_24() {
         return var0 -> _native_api_23(var0);
      }

      private static ThrowingFunction _jvm_bridge_25() {
         return var0 -> _native_api_22(var0);
      }

      private static boolean _jvm_bridge_26(YamlValue var0) {
         return var0.isList();
      }

      private static YamlCodec _jvm_bridge_27() {
         return _f_cb2b55();
      }

      private static ThrowingFunction _jvm_bridge_28() {
         return _lambda_bridge_8();
      }

      private static YamlCodec _jvm_bridge_29() {
         return _f_80b109();
      }

      private static ThrowingFunction _jvm_bridge_30() {
         return _lambda_bridge_9();
      }

      private static YamlCodec _jvm_bridge_31() {
         return _f_57e5fb();
      }

      private static SchemaType _jvm_bridge_32() {
         return _f_13de9e();
      }

      private static YamlValue _jvm_bridge_33(YamlCodec var0, OneOfComponent var1) {
         return var0.encode(var1);
      }

      private static DataResult _jvm_bridge_34(Object var0) {
         return DataResult.success(var0);
      }

      private static DataResult _jvm_bridge_35(Object var0) {
         return DataResult.success(var0);
      }
   };
   private final OneOfComponent.Entry[] entries;
   private final Object2ObjectOpenHashMap<String, OneOfComponent.Entry> byName;
   private final boolean ticking;
   private static String[] _c_cdfd86 = new String[6];
   private static byte[][] _b_e10a54 = new byte[6][];

   public OneOfComponent(OneOfComponent.Entry[] var1) {
      this.entries = var1;
      this.byName = new Object2ObjectOpenHashMap();
      boolean var2 = false;

      for (OneOfComponent.Entry var6 : var1) {
         this.byName.put(var6.name, var6);
         if (var6.variant.ticker() != null) {
            var2 = true;
         }
      }

      this.ticking = var2;
   }

   public int getSize() {
      return this._native_api_11();
   }

   public OneOfComponent.Entry byName(String var1) {
      return this._native_api_12(var1);
   }

   public OneOfComponent.Entry[] entries() {
      return this._native_api_13();
   }

   public boolean isTicking() {
      return this._native_api_14();
   }

   static {
      _str_chunk_0();
      _sec_4384ab();
   }

   private static void _sec_4384ab() {
   }

   private static String _str_dfea00(int var0, int var1) {
      String var2 = _c_cdfd86[var0];
      switch (var2 != null ? 321974986 : 675094068) {
         case 321974986:
            return var2;
         case 675094068:
            byte[] var3 = _b_e10a54[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -14,
               44,
               -64,
               25,
               -128,
               -43,
               89,
               -12,
               12,
               38,
               -126,
               77,
               -35,
               -38,
               -25,
               48,
               127,
               60,
               -6,
               -27,
               108,
               -71,
               -25,
               -7,
               -109,
               119,
               -44,
               74,
               -32,
               -12,
               -69,
               -4
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 17427361 : 1107680237) {
                  case 17427361:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (452150294) {
                        case 452150294:
                           continue;
                        default:
                           throw null;
                     }
                  case 1107680237:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_cdfd86[var0] = var7;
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
      _b_e10a54[0] = new byte[]{-8, -93, -100, 27, -55, 79, 14, -6, 73, -14, -45, 78, -115, 68};
      _b_e10a54[1] = new byte[]{-107, -102, -72, -119, -1, 103, 117, 100, 107, -123, -21, -45, -90, 100, -97, -80, 86, -115, -105, 117, 9, 27, -103, 101};
      _b_e10a54[2] = new byte[]{44, -79, -25, 55, 29, 90, 104, -40, -113};
      _b_e10a54[3] = new byte[]{104, -46, 57, -63, 85, 38, -93};
      _b_e10a54[4] = new byte[]{95, -41, 68, 103, 57};
      _b_e10a54[5] = new byte[]{65, 44, -102, 1, 51, -44};
   }

   private int _native_api_11() {
      switch ((2530 * 2531 & 1) != 0 ? -521624787 : -994107383) {
         case -994107383:
            return this.entries.length;
         case -521624787:
            throw null;
         default:
            throw null;
      }
   }

   private OneOfComponent.Entry _native_api_12(String var1) {
      switch ((391 * 392 & 1) != 0 ? -1141157090 : -1911545080) {
         case -1911545080:
            return (OneOfComponent.Entry)_jvm_bridge_15(this.byName, var1);
         case -1141157090:
            throw null;
         default:
            throw null;
      }
   }

   private OneOfComponent.Entry[] _native_api_13() {
      switch ((3151 * 3152 & 1) != 0 ? 160645100 : -113073594) {
         case -113073594:
            return this.entries;
         case 160645100:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_14() {
      switch ((7235 * 7236 & 1) != 0 ? -486032593 : 869542666) {
         case -486032593:
            throw null;
         case 869542666:
            return this.ticking;
         default:
            throw null;
      }
   }

   private static Object _jvm_bridge_15(Object2ObjectOpenHashMap var0, Object var1) {
      return var0.get(var1);
   }

   public static record Entry(SlotVariant variant, int index, String name) {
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
      private static String[] _c_e1cb66;
      private static byte[][] _b_5dd4a5;

      @Override
      public final String toString() {
         return this._native_api_11();
      }

      @Override
      public final int hashCode() {
         return this._native_api_12();
      }

      @Override
      public final boolean equals(Object var1) {
         return this._native_api_13(var1);
      }

      public SlotVariant variant() {
         return this._native_api_14();
      }

      public int index() {
         return this._native_api_15();
      }

      public String name() {
         return this._native_api_16();
      }

      private static void _sec_10b308() {
      }

      static {
         _native_clinit_17();
      }

      private static String _str_5f09e1(int var0, int var1) {
         String var2 = _c_e1cb66[var0];
         switch (var2 != null ? -690542106 : 1859720703) {
            case -690542106:
               return var2;
            case 1859720703:
               byte[] var3 = _b_5dd4a5[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  -59,
                  59,
                  63,
                  9,
                  103,
                  40,
                  -86,
                  -70,
                  -76,
                  -51,
                  75,
                  5,
                  35,
                  109,
                  -79,
                  -114,
                  126,
                  -27,
                  -49,
                  -77,
                  12,
                  117,
                  -53,
                  -7,
                  75,
                  110,
                  -22,
                  -35,
                  104,
                  21,
                  -38,
                  46
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? -695876469 : 964207941) {
                     case -695876469:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (2055022855) {
                           case 2055022855:
                              continue;
                           default:
                              throw null;
                        }
                     case 964207941:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_e1cb66[var0] = var7;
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
         _b_5dd4a5[0] = new byte[]{-121, -2, 91, 60, 102, -8, -59, -125, -71, 83, 34, 49, 59, -71};
         _b_5dd4a5[1] = new byte[]{105, -53, 125, -82, -45, -36, -68, 29, 24, 40, 24, -84, -109, -107, -13, 57, -100, 18, -104, 20, -94, -111, -113, 82};
         _b_5dd4a5[2] = new byte[]{3, -114, 33, 16, -30, -113, -94, -95, 47};
         _b_5dd4a5[3] = new byte[]{62, -108, -1, -26, -45, -118, 105};
         _b_5dd4a5[4] = new byte[]{87, 63, -125, 64, -31};
         _b_5dd4a5[5] = new byte[]{107, 92, 83, 38, -55, 78};
      }

      private String _native_api_11() {
         switch ((1823 * 1824 & 1) != 0 ? -478183057 : 574869637) {
            case -478183057:
               throw null;
            case 574869637:
               return _jvm_bridge_18(this);
            default:
               throw null;
         }
      }

      private int _native_api_12() {
         switch ((6690 * 6691 & 1) != 0 ? -1189690767 : 836866927) {
            case -1189690767:
               throw null;
            case 836866927:
               return _jvm_bridge_19(this);
            default:
               throw null;
         }
      }

      private boolean _native_api_13(Object var1) {
         switch ((3323 * 3324 & 1) != 0 ? 281152886 : -537502366) {
            case -537502366:
               return _jvm_bridge_20(this, var1);
            case 281152886:
               throw null;
            default:
               throw null;
         }
      }

      private SlotVariant _native_api_14() {
         switch ((8369 * 8370 & 1) != 0 ? 84441776 : -924225023) {
            case -924225023:
               return this.variant;
            case 84441776:
               throw null;
            default:
               throw null;
         }
      }

      private int _native_api_15() {
         switch ((6332 * 6333 & 1) != 0 ? -146119351 : 1335596443) {
            case -146119351:
               throw null;
            case 1335596443:
               return this.index;
            default:
               throw null;
         }
      }

      private String _native_api_16() {
         switch ((6384 * 6385 & 1) != 0 ? 1590333947 : 1871289207) {
            case 1590333947:
               throw null;
            case 1871289207:
               return this.name;
            default:
               throw null;
         }
      }

      private static void _native_clinit_17() {
         _c_e1cb66 = new String[6];
         _b_5dd4a5 = new byte[6][];
         _str_chunk_0();
         _sec_10b308();
      }

      private static String _jvm_bridge_18(OneOfComponent.Entry var0) {
         return ("OneOfComponent.Entry[variant=" + (var0).variant() + ", index=" + (var0).index() + ", name=" + (var0).name() + "]");
      }

      private static int _jvm_bridge_19(OneOfComponent.Entry var0) {
         return java.util.Objects.hash((var0).variant(), (var0).index(), (var0).name());
      }

      private static boolean _jvm_bridge_20(OneOfComponent.Entry var0, Object var1) {
         return ((var1) instanceof OneOfComponent.Entry _o && java.util.Objects.equals((var0).variant(), _o.variant()) && java.util.Objects.equals((var0).index(), _o.index()) && java.util.Objects.equals((var0).name(), _o.name()));
      }
   }
}
