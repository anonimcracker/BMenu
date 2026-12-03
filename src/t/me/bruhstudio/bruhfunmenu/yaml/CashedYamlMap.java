package t.me.bruhstudio.bruhfunmenu.yaml;

import dev.by1337.yaml.YamlMap;
import dev.by1337.yaml.YamlValue;
import dev.by1337.yaml.codec.DataResult;
import dev.by1337.yaml.codec.YamlCodec;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class CashedYamlMap {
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
   private final YamlMap source;
   private final Map<String, DataResult<?>> cashed = new HashMap<>();
   private static String[] _c_359299;
   private static byte[][] _b_9e19a9;

   public CashedYamlMap(YamlMap var1) {
      this.source = var1;
   }

   public <T> DataResult<T> get(@NotNull String var1, YamlCodec<T> var2) {
      return this._native_api_8(var1, var2);
   }

   public <T> DataResult<T> get(@NotNull String var1, @Nullable T var2, YamlCodec<T> var3) {
      return this._native_api_9(var1, (T)var2, var3);
   }

   private static void _sec_465e82() {
   }

   static {
      _native_clinit_10();
   }

   private static String _str_d69b9f(int var0, int var1) {
      String var2 = _c_359299[var0];
      switch (var2 != null ? -1589240617 : 1415012371) {
         case -1589240617:
            return var2;
         case 1415012371:
            byte[] var3 = _b_9e19a9[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -13,
               105,
               -120,
               71,
               100,
               -104,
               -2,
               112,
               5,
               98,
               71,
               -71,
               104,
               50,
               107,
               -105,
               67,
               -23,
               -51,
               55,
               82,
               83,
               73,
               -53,
               -110,
               48,
               25,
               -79,
               -96,
               88,
               106,
               -66
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 1262959248 : -2121768757) {
                  case -2121768757:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_359299[var0] = var7;
                     return var7;
                  case 1262959248:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-1160936059) {
                        case -1160936059:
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
      _b_9e19a9[0] = new byte[]{127, 90, -75, 12, -85, -66, -56, 55, -58, 10, 119, -13, -66, 16};
      _b_9e19a9[1] = new byte[]{109, -52, -110, -98, -30, 57, -80, -87, -101, -46, 76, 110, -22, -97, 113, 94, -109, 75, -62, -18, -50, -30, 85, 30};
      _b_9e19a9[2] = new byte[]{-99, -71, -51, 32, 73, 90, -83, 21, 54};
      _b_9e19a9[3] = new byte[]{80, 30, -20, -41, -120, -30, -103};
      _b_9e19a9[4] = new byte[]{86, -124, 111, 112, -43};
      _b_9e19a9[5] = new byte[]{82, 81, -79, 22, -59, -95};
   }

   private <T> DataResult<T> _native_api_8(String var1, YamlCodec<T> var2) {
      switch ((2157 * 2158 & 1) != 0 ? 1861816467 : -209894800) {
         case -209894800:
            return _jvm_bridge_11(this, var1, null, var2);
         case 1861816467:
            throw null;
         default:
            throw null;
      }
   }

   private <T> DataResult<T> _native_api_9(String var1, T var2, YamlCodec<T> var3) {
      switch ((6173 * 6174 & 1) != 0 ? -1748444587 : -512289381) {
         case -1748444587:
            throw null;
         case -512289381:
            DataResult var4 = this.cashed.get(var1);
            switch (var4 != null ? -1999081763 : -1886867137) {
               case -1999081763:
                  return var4;
               case -1886867137:
                  YamlValue var5 = _jvm_bridge_12(this.source, var1);
                  switch (_jvm_bridge_13(var5) ? -1976193861 : -1567634128) {
                     case -1976193861:
                        DataResult var7 = _jvm_bridge_14(var2);
                        this.cashed.put(var1, var7);
                        return var7;
                     case -1567634128:
                        DataResult var6 = var3.decode(var5);
                        this.cashed.put(var1, var6);
                        return var6;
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

   private static void _native_clinit_10() {
      _c_359299 = new String[6];
      _b_9e19a9 = new byte[6][];
      _str_chunk_0();
      _sec_465e82();
   }

   private static DataResult _jvm_bridge_11(CashedYamlMap var0, String var1, Object var2, YamlCodec var3) {
      return var0.get(var1, var2, var3);
   }

   private static YamlValue _jvm_bridge_12(YamlMap var0, String var1) {
      return var0.get(var1);
   }

   private static boolean _jvm_bridge_13(YamlValue var0) {
      return var0.isNull();
   }

   private static DataResult _jvm_bridge_14(Object var0) {
      return DataResult.success(var0);
   }
}
