package t.me.bruhstudio.bruhfunmenu.yaml.dfu;

import dev.by1337.yaml.YamlMap;
import dev.by1337.yaml.YamlValue;
import dev.by1337.yaml.codec.DataResult;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Function;

public class KeyRenamer implements Function<YamlValue, YamlValue> {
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
   private final Map<String, String> map;
   private static String[] _c_9620b4;
   private static byte[][] _b_d7c0db;

   public KeyRenamer(Map<String, String> var1) {
      this.map = var1;
   }

   public YamlValue apply(YamlValue var1) {
      return this._native_api_11(var1);
   }

   private static void rename(YamlMap var0, String var1, String var2) {
      _native_api_12(var0, var1, var2);
   }

   private static BiConsumer _lambda_bridge_5(YamlMap var0) {
      return _jvm_bridge_15(var0);
   }

   private static void _sec_b5121c() {
   }

   static {
      _native_clinit_16();
   }

   private static String _str_cfcbf5(int var0, int var1) {
      String var2 = _c_9620b4[var0];
      switch (var2 != null ? 2093475486 : 260548584) {
         case 260548584:
            byte[] var3 = _b_d7c0db[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               65,
               55,
               120,
               11,
               67,
               -122,
               126,
               -6,
               86,
               95,
               -96,
               -92,
               -111,
               -40,
               55,
               -67,
               24,
               -25,
               -92,
               19,
               -28,
               -10,
               -55,
               68,
               26,
               102,
               -45,
               -59,
               -44,
               -24,
               -84,
               91
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -347771521 : -942780552) {
                  case -942780552:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_9620b4[var0] = var7;
                     return var7;
                  case -347771521:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (1184413293) {
                        case 1184413293:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case 2093475486:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_d7c0db[0] = new byte[]{124, -42, -75, 95, 61, 114, -72, -94, 36, -27, 96, -15, -10, 40};
      _b_d7c0db[1] = new byte[]{15, 85, -109, -51, 21, -32, -63, 60, 24, 40, 90, 108, -61, -78, -36, 107, 24, -126, 90, -43, -88, -128, 36, -114};
      _b_d7c0db[2] = new byte[]{-110, 29, -62, 115, -45, -66, -46, -128, -40};
      _b_d7c0db[3] = new byte[]{34, -23, 12, -123, 111, 85, 9};
      _b_d7c0db[4] = new byte[]{-1, 47, 111, 35, -23};
      _b_d7c0db[5] = new byte[]{-40, -100, -80, 69, -38, 44};
   }

   private YamlValue _native_api_11(YamlValue var1) {
      switch ((38 * 39 & 1) != 0 ? 1961974341 : -1933339883) {
         case -1933339883:
            DataResult var2 = _jvm_bridge_17(var1);
            YamlMap var3 = (YamlMap)var2.result();
            switch (var3 != null ? 1540461234 : -698615373) {
               case -698615373:
                  return var1;
               case 1540461234:
                  this.map.forEach(_jvm_bridge_18(var3));
                  return _jvm_bridge_19(var3);
               default:
                  throw null;
            }
         case 1961974341:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_12(YamlMap var0, String var1, String var2) {
      switch ((7728 * 7729 & 1) != 0 ? -800382838 : 544749396) {
         case -800382838:
            throw null;
         case 544749396:
            switch (_jvm_bridge_20(var0, var1) ? -830850825 : 671333717) {
               case -830850825:
                  _jvm_bridge_21(var0).put(var2, _jvm_bridge_22(var0).remove(var1));
                  _jvm_bridge_23(
                     var0,
                     new String(
                           new char[]{
                              (char)(27349 ^ 27377),
                              (char)(31031 ^ 31045),
                              (char)(16176 ^ 16213),
                              (char)('꿄' ^ '꾪'),
                              (char)('葶' ^ '萗'),
                              (char)('諏' ^ '誢'),
                              (char)(12021 ^ 11920),
                              (char)(30551 ^ 30586)
                           }
                        )
                        + var1,
                     var2
                  );
               case 671333717:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private Object _native_api_13(Object var1) {
      switch ((3803 * 3804 & 1) != 0 ? 1147332125 : -2051486481) {
         case -2051486481:
            return _jvm_bridge_24(this, (YamlValue)var1);
         case 1147332125:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_14(YamlMap var0, String var1, String var2) {
      switch ((3972 * 3973 & 1) != 0 ? -1308227375 : 593520250) {
         case -1308227375:
            throw null;
         case 593520250:
            _jvm_bridge_25(var0, var1, var2);
            return;
         default:
            throw null;
      }
   }

   private static BiConsumer _jvm_bridge_15(YamlMap var0) {
      return (var1, var2) -> _native_api_14(var0, var1, var2);
   }

   private static void _native_clinit_16() {
      _c_9620b4 = new String[6];
      _b_d7c0db = new byte[6][];
      _str_chunk_0();
      _sec_b5121c();
   }

   private static DataResult _jvm_bridge_17(YamlValue var0) {
      return var0.asYamlMap();
   }

   private static BiConsumer _jvm_bridge_18(YamlMap var0) {
      return _lambda_bridge_5(var0);
   }

   private static YamlValue _jvm_bridge_19(Object var0) {
      return YamlValue.wrap(var0);
   }

   private static boolean _jvm_bridge_20(YamlMap var0, String var1) {
      return var0.has(var1);
   }

   private static LinkedHashMap _jvm_bridge_21(YamlMap var0) {
      return var0.getRaw();
   }

   private static LinkedHashMap _jvm_bridge_22(YamlMap var0) {
      return var0.getRaw();
   }

   private static void _jvm_bridge_23(YamlMap var0, String var1, Object var2) {
      var0.set(var1, var2);
   }

   private static YamlValue _jvm_bridge_24(KeyRenamer var0, YamlValue var1) {
      return var0.apply(var1);
   }

   private static void _jvm_bridge_25(YamlMap var0, String var1, String var2) {
      rename(var0, var1, var2);
   }
}
