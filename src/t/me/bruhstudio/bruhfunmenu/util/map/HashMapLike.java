package t.me.bruhstudio.bruhfunmenu.util.map;

import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.Objects;
import java.util.function.BiConsumer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class HashMapLike<K, V> {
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
   private HashMapLike.MapLike<K, V> map = null;
   private boolean copyOnWrite;
   private static String[] _c_43d066;
   private static byte[][] _b_d80271;

   private HashMapLike(HashMapLike.MapLike<K, V> var1, boolean var2) {
      this.map = var1;
      this.copyOnWrite = var2 && this.map != null;
   }

   public HashMapLike(Map<K, V> var1) {
      this.map = new HashMapLike.HashMapLikeImpl<>(var1);
   }

   public HashMapLike() {
   }

   @Nullable
   public V get(@NotNull K var1) {
      return this._native_api_15((K)var1);
   }

   @Nullable
   public V put(@NotNull K var1, @Nullable V var2) {
      return this._native_api_16((K)var1, (V)var2);
   }

   @Nullable
   public V remove(@NotNull K var1) {
      return this._native_api_17((K)var1);
   }

   private void ensureMapOwnership() {
      this._native_api_18();
   }

   public HashMapLike<K, V> copy() {
      return this._native_api_19();
   }

   public int size() {
      return this._native_api_20();
   }

   public boolean containsKey(K var1) {
      return this._native_api_21((K)var1);
   }

   public void forEach(BiConsumer<? super K, ? super V> var1) {
      this._native_api_22(var1);
   }

   private static void _sec_1f4792() {
   }

   static {
      _native_clinit_23();
   }

   private static String _str_154e3d(int var0, int var1) {
      String var2 = _c_43d066[var0];
      switch (var2 != null ? 380678318 : -1250467799) {
         case -1250467799:
            byte[] var3 = _b_d80271[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -7,
               79,
               69,
               125,
               67,
               -90,
               -51,
               -55,
               -53,
               55,
               -105,
               -18,
               -56,
               -43,
               13,
               -81,
               -8,
               66,
               -101,
               -103,
               99,
               -117,
               96,
               -64,
               71,
               -74,
               90,
               -55,
               -25,
               -40,
               27,
               -34
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 45440928 : 163298033) {
                  case 45440928:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-342987195) {
                        case -342987195:
                           continue;
                        default:
                           throw null;
                     }
                  case 163298033:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_43d066[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         case 380678318:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_d80271[0] = new byte[]{79, -117, -22, 61, -74, 119, 105, -123, 50, -88, 53, -81, 36, 0};
      _b_d80271[1] = new byte[]{64, 65, -50, -81, -30, -84, 18, 27, 114, 44, 13, 50, 109, -45, -122, 109, 15, 75, 5, 75, -40, -111, -19, 30};
      _b_d80271[2] = new byte[]{-5, -35, -111, 17, 2, 38, 15, -89, -108};
      _b_d80271[3] = new byte[]{95, -81, 79, -25, -86, 75, -60};
      _b_d80271[4] = new byte[]{-36, -35, 51, 65, 114};
      _b_d80271[5] = new byte[]{-106, -22, -20, 39, 44, 2};
   }

   private V _native_api_15(K var1) {
      switch ((4190 * 4191 & 1) != 0 ? 1757445775 : 2028078090) {
         case 1757445775:
            throw null;
         case 2028078090:
            return (V)(switch (this.map == null ? 883688168 : 881171096) {
               case 881171096 -> this.map.get((K)var1);
               case 883688168 -> {
                  yield null;
                  switch (777404585) {
                     case 777404585:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            });
         default:
            throw null;
      }
   }

   private V _native_api_16(K var1, V var2) {
      switch ((1721 * 1722 & 1) != 0 ? -1661424005 : -194185397) {
         case -1661424005:
            throw null;
         case -194185397:
            _jvm_bridge_24(this);
            HashMapLike.MapLike var4 = this.map;
            switch (var4 instanceof HashMapLike.OneKeyHashMapLike ? 625121994 : -1404271875) {
               case 625121994:
                  HashMapLike.OneKeyHashMapLike var3 = (HashMapLike.OneKeyHashMapLike)var4;
                  switch (!Objects.equals(var3.key, var1) ? -1388005692 : -1029630858) {
                     case -1388005692:
                        HashMapLike.HashMapLikeImpl var5 = new HashMapLike.HashMapLikeImpl();
                        var5.put(var3.key, var3.value);
                        this.map = var5;
                     case -1029630858:
                        break;
                     default:
                        throw null;
                  }
               case -1404271875:
                  switch (this.map == null ? -965877254 : -1272981232) {
                     case -965877254:
                        this.map = new HashMapLike.OneKeyHashMapLike<>();
                     case -1272981232:
                        return this.map.put((K)var1, (V)var2);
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

   private V _native_api_17(K var1) {
      switch ((6013 * 6014 & 1) != 0 ? -151236540 : 1524305626) {
         case -151236540:
            throw null;
         case 1524305626:
            _jvm_bridge_25(this);

            return (V)(switch (this.map != null ? -2035562179 : -1711370517) {
               case -2035562179 -> {
                  yield this.map.remove((K)var1);
                  switch (-117551505) {
                     case -117551505:
                     default:
                        throw null;
                  }
               }
               case -1711370517 -> null;
               default -> throw null;
            });
         default:
            throw null;
      }
   }

   private void _native_api_18() {
      switch ((6846 * 6847 & 1) != 0 ? -1403261053 : 995532019) {
         case -1403261053:
            throw null;
         case 995532019:
            switch (this.copyOnWrite ? 1859123431 : -522380475) {
               case 1859123431:
                  this.copyOnWrite = (((229951277 ^ -229951277) + ((229951277 & -229951277) << 1)) != 0);
                  switch (this.map != null ? -861377773 : 573524486) {
                     case -861377773:
                        this.map = this.map.copy();
                     case 573524486:
                        break;
                     default:
                        throw null;
                  }
               case -522380475:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private HashMapLike<K, V> _native_api_19() {
      switch ((312 * 313 & 1) != 0 ? -1913965903 : 883406568) {
         case -1913965903:
            throw null;
         case 883406568:
            return new HashMapLike<>(this.map, ((668276604 ^ 668276605) != 0));
         default:
            throw null;
      }
   }

   private int _native_api_20() {
      switch ((2025 * 2026 & 1) != 0 ? 91516960 : -590852456) {
         case -590852456:
            return switch (this.map == null ? 687041096 : 936702017) {
               case 687041096 -> {
                  yield (204343721 ^ -204343721) + ((204343721 & -204343721) << 1);
                  switch (1360926146) {
                     case 1360926146:
                     default:
                        throw null;
                  }
               }
               case 936702017 -> this.map.size();
               default -> throw null;
            };
         case 91516960:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_21(K var1) {
      switch ((1966 * 1967 & 1) != 0 ? 964784776 : -263327973) {
         case -263327973:
            return ((switch (this.map == null ? 2085182392 : -758851539) {
               case -758851539 -> this.map.containsKey((K)var1);
               case 2085182392 -> {
                  yield -252887940 + 252887940;
                  switch (1127835603) {
                     case 1127835603:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            }) != 0);
         case 964784776:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_22(BiConsumer<? super K, ? super V> var1) {
      switch ((3150 * 3151 & 1) != 0 ? -1678514203 : -1570896270) {
         case -1678514203:
            throw null;
         case -1570896270:
            HashMapLike.MapLike var4 = this.map;
            switch (var4 instanceof HashMapLike.OneKeyHashMapLike ? -669127561 : 2056748881) {
               case -669127561:
                  HashMapLike.OneKeyHashMapLike var2 = (HashMapLike.OneKeyHashMapLike)var4;
                  switch (var2.key == null ? 710603407 : 546241097) {
                     case 546241097:
                        var1.accept(var2.key, var2.value);
                        switch (1104236303) {
                           case 1104236303:
                              return;
                           default:
                              throw null;
                        }
                     case 710603407:
                        return;
                     default:
                        throw null;
                  }
               case 2056748881:
                  var4 = this.map;
                  switch (var4 instanceof HashMapLike.HashMapLikeImpl ? 1615419552 : 2133365855) {
                     case 1615419552:
                        HashMapLike.HashMapLikeImpl var3 = (HashMapLike.HashMapLikeImpl)var4;
                        _jvm_bridge_26(var3.map, var1);
                        return;
                     case 2133365855:
                        return;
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

   private static void _native_clinit_23() {
      _c_43d066 = new String[6];
      _b_d80271 = new byte[6][];
      _str_chunk_0();
      _sec_1f4792();
   }

   private static void _jvm_bridge_24(HashMapLike var0) {
      var0.ensureMapOwnership();
   }

   private static void _jvm_bridge_25(HashMapLike var0) {
      var0.ensureMapOwnership();
   }

   private static void _jvm_bridge_26(Object2ObjectOpenHashMap var0, BiConsumer var1) {
      var0.forEach(var1);
   }

   private static class HashMapLikeImpl<K, V> implements HashMapLike.MapLike<K, V> {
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
      private final Object2ObjectOpenHashMap<K, V> map;
      private static String[] _c_1c8548;
      private static byte[][] _b_82547f;

      public HashMapLikeImpl() {
         this.map = new Object2ObjectOpenHashMap();
      }

      public HashMapLikeImpl(Map<K, V> var1) {
         this.map = new Object2ObjectOpenHashMap(var1);
      }

      public HashMapLikeImpl(Object2ObjectOpenHashMap<K, V> var1) {
         this.map = var1;
      }

      @Nullable
      @Override
      public V get(K var1) {
         return this._native_api_13((K)var1);
      }

      @Nullable
      @Override
      public V put(@NotNull K var1, V var2) {
         return this._native_api_14((K)var1, (V)var2);
      }

      @Nullable
      @Override
      public V remove(@NotNull K var1) {
         return this._native_api_15((K)var1);
      }

      @Override
      public int size() {
         return this._native_api_16();
      }

      @Override
      public HashMapLike.MapLike<K, V> copy() {
         return this._native_api_17();
      }

      @Override
      public boolean containsKey(K var1) {
         return this._native_api_18((K)var1);
      }

      private static void _sec_e5868c() {
      }

      static {
         _native_clinit_19();
      }

      private static String _str_abfc4d(int var0, int var1) {
         String var2 = _c_1c8548[var0];
         switch (var2 != null ? -1543359845 : -1278482158) {
            case -1543359845:
               return var2;
            case -1278482158:
               byte[] var3 = _b_82547f[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  21,
                  -36,
                  -48,
                  -43,
                  -118,
                  -72,
                  -31,
                  -111,
                  -34,
                  11,
                  -3,
                  23,
                  -14,
                  -63,
                  -123,
                  99,
                  -119,
                  91,
                  -60,
                  -54,
                  36,
                  74,
                  -65,
                  -116,
                  105,
                  76,
                  -10,
                  -122,
                  101,
                  -85,
                  -70,
                  50
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? -1526975302 : -2128447505) {
                     case -2128447505:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_1c8548[var0] = var7;
                        return var7;
                     case -1526975302:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (1100538485) {
                           case 1100538485:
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
         _b_82547f[0] = new byte[]{76, 45, -77, -100, -112, 92, -119, -44, -56, -95, -109, 95, -15, 33};
         _b_82547f[1] = new byte[]{-52, -54, -105, 14, 75, -86, -14, 74, 7, 8, -85, -62, 55, -33, -62, -88, 30, 74, -106, 17, -1, 72, -2, 91};
         _b_82547f[2] = new byte[]{-55, -119, -55, -80, 21, -1, -18, -10, 95};
         _b_82547f[3] = new byte[]{-101, -18, 22, 70, 75, -121, 36};
         _b_82547f[4] = new byte[]{11, 100, 106, -32, -128};
         _b_82547f[5] = new byte[]{-30, -25, -74, -122, 125, -126};
      }

      private V _native_api_13(K var1) {
         switch ((8694 * 8695 & 1) != 0 ? -2009554718 : -1549658510) {
            case -2009554718:
               throw null;
            case -1549658510:
               return (V)_jvm_bridge_20(this.map, var1);
            default:
               throw null;
         }
      }

      private V _native_api_14(K var1, V var2) {
         switch ((3478 * 3479 & 1) != 0 ? -1952184677 : 1792347276) {
            case -1952184677:
               throw null;
            case 1792347276:
               return (V)_jvm_bridge_21(this.map, var1, var2);
            default:
               throw null;
         }
      }

      private V _native_api_15(K var1) {
         switch ((1248 * 1249 & 1) != 0 ? 321330667 : 1459824180) {
            case 321330667:
               throw null;
            case 1459824180:
               return (V)_jvm_bridge_22(this.map, var1);
            default:
               throw null;
         }
      }

      private int _native_api_16() {
         switch ((5387 * 5388 & 1) != 0 ? 1539622136 : 133520586) {
            case 133520586:
               return _jvm_bridge_23(this.map);
            case 1539622136:
               throw null;
            default:
               throw null;
         }
      }

      private HashMapLike.MapLike<K, V> _native_api_17() {
         switch ((2107 * 2108 & 1) != 0 ? -843160009 : -230291345) {
            case -843160009:
               throw null;
            case -230291345:
               return new HashMapLike.HashMapLikeImpl<>(new Object2ObjectOpenHashMap(this.map));
            default:
               throw null;
         }
      }

      private boolean _native_api_18(K var1) {
         switch ((1778 * 1779 & 1) != 0 ? 72249049 : -117961969) {
            case -117961969:
               return _jvm_bridge_24(this.map, var1);
            case 72249049:
               throw null;
            default:
               throw null;
         }
      }

      private static void _native_clinit_19() {
         _c_1c8548 = new String[6];
         _b_82547f = new byte[6][];
         _str_chunk_0();
         _sec_e5868c();
      }

      private static Object _jvm_bridge_20(Object2ObjectOpenHashMap var0, Object var1) {
         return var0.get(var1);
      }

      private static Object _jvm_bridge_21(Object2ObjectOpenHashMap var0, Object var1, Object var2) {
         return var0.put(var1, var2);
      }

      private static Object _jvm_bridge_22(Object2ObjectOpenHashMap var0, Object var1) {
         return var0.remove(var1);
      }

      private static int _jvm_bridge_23(Object2ObjectOpenHashMap var0) {
         return var0.size();
      }

      private static boolean _jvm_bridge_24(Object2ObjectOpenHashMap var0, Object var1) {
         return var0.containsKey(var1);
      }
   }

   private interface MapLike<K, V> {
      @Nullable
      V get(K var1);

      @Nullable
      V put(@NotNull K var1, V var2);

      @Nullable
      V remove(@NotNull K var1);

      int size();

      HashMapLike.MapLike<K, V> copy();

      boolean containsKey(K var1);
   }

   private static class OneKeyHashMapLike<K, V> implements HashMapLike.MapLike<K, V> {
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
      private K key = (K)null;
      private V value = (V)null;
      private static String[] _c_f47ed3;
      private static byte[][] _b_5f6302;

      public OneKeyHashMapLike() {
      }

      public OneKeyHashMapLike(K var1, V var2) {
         this.key = (K)var1;
         this.value = (V)var2;
      }

      @Nullable
      @Override
      public V get(K var1) {
         return this._native_api_11((K)var1);
      }

      @Nullable
      @Override
      public V put(@NotNull K var1, V var2) {
         return this._native_api_12((K)var1, (V)var2);
      }

      @Nullable
      @Override
      public V remove(@NotNull K var1) {
         return this._native_api_13((K)var1);
      }

      @Override
      public int size() {
         return this._native_api_14();
      }

      @Override
      public HashMapLike.MapLike<K, V> copy() {
         return this._native_api_15();
      }

      @Override
      public boolean containsKey(K var1) {
         return this._native_api_16((K)var1);
      }

      private static void _sec_74aeb3() {
      }

      static {
         _native_clinit_17();
      }

      private static String _str_5cf831(int var0, int var1) {
         String var2 = _c_f47ed3[var0];
         switch (var2 != null ? -53608554 : 2099636405) {
            case -53608554:
               return var2;
            case 2099636405:
               byte[] var3 = _b_5f6302[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  123,
                  99,
                  -25,
                  -2,
                  90,
                  69,
                  -28,
                  -22,
                  -43,
                  72,
                  -118,
                  -115,
                  105,
                  -79,
                  -87,
                  -123,
                  64,
                  -93,
                  -30,
                  -60,
                  93,
                  102,
                  37,
                  10,
                  -10,
                  18,
                  -112,
                  66,
                  75,
                  -104,
                  -40,
                  97
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? 201730575 : -1254508962) {
                     case -1254508962:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_f47ed3[var0] = var7;
                        return var7;
                     case 201730575:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (-1610691732) {
                           case -1610691732:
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
         _b_5f6302[0] = new byte[]{52, -123, 64, -15, 86, -74, 72, -23, -43, -11, 32, -125, 124, 70};
         _b_5f6302[1] = new byte[]{-119, 78, 100, 99, -80, 108, 51, 119, 39, 112, 24, 30, -121, -108, 42, 8, -4, -119, 116, 89, -83, 95, -96, -101};
         _b_5f6302[2] = new byte[]{1, -40, 59, -35, 99, -20, 46, -53, -14};
         _b_5f6302[3] = new byte[]{-70, -72, -27, 43, -44, -109, -27};
         _b_5f6302[4] = new byte[]{67, 111, -102, -115, 118};
         _b_5f6302[5] = new byte[]{-28, -53, 70, -21, -59, -20};
      }

      private V _native_api_11(K var1) {
         switch ((8063 * 8064 & 1) != 0 ? 878573386 : 1621361019) {
            case 878573386:
               throw null;
            case 1621361019:
               return (V)(switch (this.key != null ? -1430792649 : -1232452771) {
                  case -1430792649 -> {
                     switch (Objects.equals(this.key, var1) ? -203840941 : -496848792) {
                        case -496848792:
                           break;
                        case -203840941:
                           yield this.value;
                           switch (1900674809) {
                              case 1900674809:
                              default:
                                 throw null;
                           }
                        default:
                           throw null;
                     }
                  }
                  case -1232452771 -> null;
                  default -> throw null;
               });
            default:
               throw null;
         }
      }

      private V _native_api_12(K var1, V var2) {
         switch ((8859 * 8860 & 1) != 0 ? 2025494000 : 926642432) {
            case 926642432:
               switch (this.key != null ? 561799071 : 1975530693) {
                  case 561799071:
                     switch (!Objects.equals(this.key, var1) ? 1387601259 : 151773219) {
                        case 151773219:
                           break;
                        case 1387601259:
                           throw new UnsupportedOperationException();
                        default:
                           throw null;
                     }
                  case 1975530693:
                     Object var3 = this.value;
                     this.value = (V)var2;
                     this.key = (K)var1;
                     return (V)var3;
                  default:
                     throw null;
               }
            case 2025494000:
               throw null;
            default:
               throw null;
         }
      }

      private V _native_api_13(K var1) {
         switch ((5856 * 5857 & 1) != 0 ? -1483015641 : -446521362) {
            case -1483015641:
               throw null;
            case -446521362:
               switch (Objects.equals(this.key, var1) ? -1342777915 : 1335363384) {
                  case -1342777915:
                     this.key = null;
                     Object var2 = this.value;
                     this.value = null;
                     return (V)var2;
                  case 1335363384:
                     return null;
                  default:
                     throw null;
               }
            default:
               throw null;
         }
      }

      private int _native_api_14() {
         switch ((3633 * 3634 & 1) != 0 ? 2067522006 : 1083791102) {
            case 1083791102:
               return switch (this.key == null ? 1061176240 : 1241898670) {
                  case 1061176240 -> {
                     yield -260470661 + 260470661;
                     switch (1003914220) {
                        case 1003914220:
                        default:
                           throw null;
                     }
                  }
                  case 1241898670 -> -35872518 + 35872519;
                  default -> throw null;
               };
            case 2067522006:
               throw null;
            default:
               throw null;
         }
      }

      private HashMapLike.MapLike<K, V> _native_api_15() {
         switch ((4828 * 4829 & 1) != 0 ? 1938016824 : -1764082569) {
            case -1764082569:
               return new HashMapLike.OneKeyHashMapLike<>(this.key, this.value);
            case 1938016824:
               throw null;
            default:
               throw null;
         }
      }

      private boolean _native_api_16(K var1) {
         switch ((9535 * 9536 & 1) != 0 ? -200781565 : 673405138) {
            case -200781565:
               throw null;
            case 673405138:
               return Objects.equals(this.key, var1);
            default:
               throw null;
         }
      }

      private static void _native_clinit_17() {
         _c_f47ed3 = new String[6];
         _b_5f6302 = new byte[6][];
         _str_chunk_0();
         _sec_74aeb3();
      }
   }
}
