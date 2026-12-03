package t.me.bruhstudio.bruhfunmenu.loader;

import dev.by1337.yaml.codec.YamlCodec;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import org.bukkit.NamespacedKey;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class MenuCodecRegistry {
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
   private final Map<NamespacedKey, YamlCodec<? extends MenuConfig>> key2value = new HashMap<>();
   private final Map<String, List<YamlCodec<? extends MenuConfig>>> path2Value = new HashMap<>();
   private static String[] _c_e83466;
   private static byte[][] _b_ff2360;

   public void register(String var1, MenuSupplier var2) {
      this._native_api_17(var1, var2);
   }

   @Deprecated
   public void register(NamespacedKey var1, MenuSupplier var2) {
      this._native_api_18(var1, var2);
   }

   public void unregister(YamlCodec<? extends MenuConfig> var1) {
      this._native_api_19(var1);
   }

   public void register(String var1, YamlCodec<? extends MenuConfig> var2) {
      this._native_api_20(var1, var2);
   }

   public void register(NamespacedKey var1, YamlCodec<? extends MenuConfig> var2) {
      this._native_api_21(var1, var2);
   }

   @Nullable
   public YamlCodec<? extends MenuConfig> get(String var1) {
      return this._native_api_22(var1);
   }

   public int size() {
      return this._native_api_23();
   }

   @Nullable
   public YamlCodec<? extends MenuConfig> get(@NotNull NamespacedKey var1) {
      return this._native_api_24(var1);
   }

   private static Predicate _lambda_bridge_12(YamlCodec var0) {
      return _jvm_bridge_28(var0);
   }

   private static Consumer _lambda_bridge_13(YamlCodec var0) {
      return _jvm_bridge_29(var0);
   }

   private static Function _lambda_bridge_14() {
      return _jvm_bridge_30();
   }

   private static void _sec_fc3016() {
   }

   static {
      _native_clinit_31();
   }

   private static String _str_679639(int var0, int var1) {
      String var2 = _c_e83466[var0];
      switch (var2 != null ? -1785674391 : 226513574) {
         case -1785674391:
            return var2;
         case 226513574:
            byte[] var3 = _b_ff2360[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -3,
               77,
               -113,
               -20,
               -51,
               -14,
               0,
               70,
               -51,
               -34,
               112,
               -72,
               -46,
               26,
               115,
               -52,
               -87,
               12,
               71,
               -90,
               8,
               -71,
               86,
               110,
               -119,
               88,
               -11,
               -58,
               16,
               -102,
               62,
               -9
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 1824459878 : 200345014) {
                  case 200345014:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_e83466[var0] = var7;
                     return var7;
                  case 1824459878:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-1141375455) {
                        case -1141375455:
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
      _b_ff2360[0] = new byte[]{85, -18, -86, -36, 38, 68, 46, 122, 42, 38, 88, -119, 32, -88};
      _b_ff2360[1] = new byte[]{-81, 31, -115, 78, -121, -92, 86, -28, -97, -103, 99, 20, -100, 64, 113, 126, -75, 89, 80, 4, 88, -1, 82, -64};
      _b_ff2360[2] = new byte[]{28, -56, -47, -16, 111, 101, 72, 88, 113};
      _b_ff2360[3] = new byte[]{-66, -61, 15, 6, -63, 113, -125};
      _b_ff2360[4] = new byte[]{-104, 48, 76, -96, -68};
      _b_ff2360[5] = new byte[]{-18, 69, -84, -58, -34, -5};
   }

   private void _native_api_17(String var1, MenuSupplier var2) {
      switch ((1934 * 1935 & 1) != 0 ? -1706113069 : -1624754112) {
         case -1706113069:
            throw null;
         case -1624754112:
            _jvm_bridge_32(this, NamespacedKey.fromString(var1), var2);
            return;
         default:
            throw null;
      }
   }

   private void _native_api_18(NamespacedKey var1, MenuSupplier var2) {
      switch ((6840 * 6841 & 1) != 0 ? 1877377523 : -1397279743) {
         case -1397279743:
            _jvm_bridge_34(this, var1, _jvm_bridge_33(var2));
            return;
         case 1877377523:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_19(YamlCodec<? extends MenuConfig> var1) {
      switch ((794 * 795 & 1) != 0 ? 1668337742 : 610087516) {
         case 610087516:
            this.key2value.values().removeIf(_jvm_bridge_35(var1));
            this.path2Value.values().forEach(_jvm_bridge_36(var1));
            return;
         case 1668337742:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_20(String var1, YamlCodec<? extends MenuConfig> var2) {
      switch ((5476 * 5477 & 1) != 0 ? -811584367 : 609368415) {
         case -811584367:
            throw null;
         case 609368415:
            _jvm_bridge_37(this, NamespacedKey.fromString(var1), var2);
            return;
         default:
            throw null;
      }
   }

   private void _native_api_21(NamespacedKey var1, YamlCodec<? extends MenuConfig> var2) {
      switch ((2674 * 2675 & 1) != 0 ? 1604934310 : 2101456533) {
         case 1604934310:
            throw null;
         case 2101456533:
            this.key2value.put(var1, var2);
            this.path2Value.computeIfAbsent(var1.getKey(), _jvm_bridge_38()).add(var2);
            return;
         default:
            throw null;
      }
   }

   private YamlCodec<? extends MenuConfig> _native_api_22(String var1) {
      switch ((1412 * 1413 & 1) != 0 ? 490683889 : -2018143895) {
         case -2018143895:
            switch (var1.contains(new String(new char[]{(char)(5128 ^ 5170)})) ? 1597479576 : 2082912266) {
               case 1597479576:
                  NamespacedKey var2 = NamespacedKey.fromString(var1);
                  switch (var2 != null ? 866341602 : -1138890241) {
                     case -1138890241:
                        break;
                     case 866341602:
                        return this.key2value.get(var2);
                     default:
                        throw null;
                  }
               case 2082912266:
                  List var3 = this.path2Value.get(var1);

                  return switch (var3 != null ? 2032823743 : 693861433) {
                     case 2032823743 -> {
                        switch (var3.size() == -30575739 + 30575740 ? -992090483 : 265341465) {
                           case -992090483:
                              yield (YamlCodec)var3.get(-1485101253 ^ -1485101253);
                              switch (-215341487) {
                                 case -215341487:
                                 default:
                                    throw null;
                              }
                           case 265341465:
                              break;
                           default:
                              throw null;
                        }
                     }
                     case 693861433 -> null;
                     default -> throw null;
                  };
               default:
                  throw null;
            }
         case 490683889:
            throw null;
         default:
            throw null;
      }
   }

   private int _native_api_23() {
      switch ((8193 * 8194 & 1) != 0 ? -1692190091 : 466903310) {
         case -1692190091:
            throw null;
         case 466903310:
            return this.key2value.size();
         default:
            throw null;
      }
   }

   private YamlCodec<? extends MenuConfig> _native_api_24(NamespacedKey var1) {
      switch ((6800 * 6801 & 1) != 0 ? 1036258159 : 316027017) {
         case 316027017:
            return this.key2value.get(var1);
         case 1036258159:
            throw null;
         default:
            throw null;
      }
   }

   private static List _native_api_25(String var0) {
      switch ((8591 * 8592 & 1) != 0 ? -153721831 : -848128205) {
         case -848128205:
            return new ArrayList();
         case -153721831:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_26(YamlCodec var0, List var1) {
      switch ((8553 * 8554 & 1) != 0 ? 143278339 : 461047927) {
         case 143278339:
            throw null;
         case 461047927:
            var1.remove(var0);
            return;
         default:
            throw null;
      }
   }

   private static boolean _native_api_27(YamlCodec var0, YamlCodec var1) {
      switch ((2646 * 2647 & 1) != 0 ? -414819016 : -688020996) {
         case -688020996:
            return ((switch (var1 == var0 ? -659529429 : 505896347) {
               case -659529429 -> {
                  yield -1689023932 ^ -1689023931;
                  switch (-1494702813) {
                     case -1494702813:
                     default:
                        throw null;
                  }
               }
               case 505896347 -> -26922235 + 26922235;
               default -> throw null;
            }) != 0);
         case -414819016:
            throw null;
         default:
            throw null;
      }
   }

   private static Predicate _jvm_bridge_28(YamlCodec var0) {
      return var1 -> _native_api_27(var0, var1);
   }

   private static Consumer _jvm_bridge_29(YamlCodec var0) {
      return var1 -> _native_api_26(var0, var1);
   }

   private static Function _jvm_bridge_30() {
      return var0 -> _native_api_25(var0);
   }

   private static void _native_clinit_31() {
      _c_e83466 = new String[6];
      _b_ff2360 = new byte[6][];
      _str_chunk_0();
      _sec_fc3016();
   }

   private static void _jvm_bridge_32(MenuCodecRegistry var0, NamespacedKey var1, MenuSupplier var2) {
      var0.register(var1, var2);
   }

   private static YamlCodec _jvm_bridge_33(MenuSupplier var0) {
      return MenuConfig.createCodecFor(var0);
   }

   private static void _jvm_bridge_34(MenuCodecRegistry var0, NamespacedKey var1, YamlCodec var2) {
      var0.register(var1, var2);
   }

   private static Predicate _jvm_bridge_35(YamlCodec var0) {
      return _lambda_bridge_12(var0);
   }

   private static Consumer _jvm_bridge_36(YamlCodec var0) {
      return _lambda_bridge_13(var0);
   }

   private static void _jvm_bridge_37(MenuCodecRegistry var0, NamespacedKey var1, YamlCodec var2) {
      var0.register(var1, var2);
   }

   private static Function _jvm_bridge_38() {
      return _lambda_bridge_14();
   }
}
