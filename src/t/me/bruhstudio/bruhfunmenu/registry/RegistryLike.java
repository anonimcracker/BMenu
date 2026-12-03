package t.me.bruhstudio.bruhfunmenu.registry;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Stream;
import org.bukkit.Keyed;
import org.bukkit.NamespacedKey;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class RegistryLike<T extends Keyed> implements Iterable<T> {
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
   private static final Logger log = LoggerFactory.getLogger(_str_ed653f(0, 1867836115));
   private final Map<NamespacedKey, T> key2value = new HashMap<>();
   private final Map<String, List<T>> path2Value = new HashMap<>();
   private final Map<T, NamespacedKey> value2Key = new IdentityHashMap<>();
   private long lastMutatedTimestamp;
   private static String[] _c_721591 = new String[7];
   private static byte[][] _b_8e0419 = new byte[7][];

   public void register(T var1) {
      this._native_api_18((T)var1);
   }

   @Nullable
   public T get(String var1) {
      return this._native_api_19(var1);
   }

   public void clear() {
      this._native_api_20();
   }

   public Stream<T> stream() {
      return this._native_api_21();
   }

   public int size() {
      return this._native_api_22();
   }

   @NotNull
   @Override
   public Iterator<T> iterator() {
      return this._native_api_23();
   }

   @Nullable
   public T get(@NotNull NamespacedKey var1) {
      return this._native_api_24(var1);
   }

   public long lastMutatedTimestamp() {
      return this._native_api_25();
   }

   static {
      _str_chunk_0();
      _sec_9f0b8e();
   }

   private static Function _lambda_bridge_11() {
      return _jvm_bridge_27();
   }

   private static void _sec_9f0b8e() {
   }

   private static Logger _f_afd4f() {
      return log;
   }

   private static Logger _f_eeb8b3() {
      return log;
   }

   private static String _str_ed653f(int var0, int var1) {
      String var2 = _c_721591[var0];
      switch (var2 != null ? 355010184 : 39982829) {
         case 39982829:
            byte[] var3 = _b_8e0419[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               19, -78, 80, 29, 62, -89, 22, 53, -20, -98, -11, 0, 46, -101, 15, -92, 31, 6, 37, -120, 0, -32, 102, 75, -21, 66, -100, 61, -72, 49, -28, 33
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 807683983 : 1054135582) {
                  case 807683983:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (746683091) {
                        case 746683091:
                           continue;
                        default:
                           throw null;
                     }
                  case 1054135582:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_721591[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         case 355010184:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_8e0419[0] = new byte[]{-126, 42, 113, 26, -85, 56, 44, 23, 90, 26, -44};
      _b_8e0419[1] = new byte[]{-61, -43, 83, -119, -83, -43, 30, -83, 115, -94, -5, -107, -92, -19};
      _b_8e0419[2] = new byte[]{-95, 53, 30, 39, -108, 36, 12, 15, 94, 12, -86, 52, -128, 20, 65, -114, -29, -122, 126, -78, -80, 115, 46, 125};
      _b_8e0419[3] = new byte[]{-111, 22, -48, -35, -1, 17, -128, -9, 51};
      _b_8e0419[4] = new byte[]{-58, -18, -66, 111, -92, -10, -5};
      _b_8e0419[5] = new byte[]{-98, 1, 114, 4, -89};
      _b_8e0419[6] = new byte[]{5, 35, 60, -81, 40, 55};
   }

   private void _native_api_18(T var1) {
      switch ((5872 * 5873 & 1) != 0 ? -175641774 : -1218842917) {
         case -1218842917:
            NamespacedKey var2 = var1.getKey();
            switch (this.key2value.containsKey(var2) ? 1757442689 : 177278339) {
               case 177278339:
                  switch (this.value2Key.containsKey(var1) ? -396569752 : -787517581) {
                     case -787517581:
                        this.key2value.put(var2, (T)var1);
                        this.value2Key.put((T)var1, var2);
                        this.path2Value.computeIfAbsent(var2.getKey(), _jvm_bridge_30()).add((T)var1);
                        this.lastMutatedTimestamp = System.currentTimeMillis();
                        return;
                     case -396569752:
                        _jvm_bridge_29()
                           .error(
                              new String(
                                 new char[]{
                                    (char)('컷' ^ '캌'),
                                    (char)('쐗' ^ '쑪'),
                                    (char)(27273 ^ 27305),
                                    (char)('괦' ^ '굇'),
                                    (char)('\ue035' ^ '\ue059'),
                                    (char)('뾤' ^ '뿖'),
                                    (char)(17310 ^ 17403),
                                    (char)('\udb6a' ^ '\udb0b'),
                                    (char)(31837 ^ 31801),
                                    (char)(23095 ^ 23118),
                                    (char)('\ue546' ^ '\ue566'),
                                    (char)(12472 ^ 12490),
                                    (char)(10756 ^ 10849),
                                    (char)(32702 ^ 32729),
                                    (char)('邂' ^ '郫'),
                                    (char)('\udf27' ^ '\udf54'),
                                    (char)('ꅐ' ^ 'ꄤ'),
                                    (char)('손' ^ '쇵'),
                                    (char)('홑' ^ '혣'),
                                    (char)(4214 ^ 4115),
                                    (char)(27373 ^ 27273),
                                    (char)('텆' ^ '텦'),
                                    (char)(32731 ^ 32684),
                                    (char)('\uec25' ^ '\uec4c'),
                                    (char)('\udb7d' ^ '\udb09'),
                                    (char)('顸' ^ '預'),
                                    (char)(8313 ^ 8281),
                                    (char)(22954 ^ 22977),
                                    (char)(20732 ^ 20633),
                                    (char)('\ue903' ^ '\ue97a'),
                                    (char)(8961 ^ 8993),
                                    (char)('ꢯ' ^ '꣔'),
                                    (char)('薽' ^ '藀')
                                 }
                              ),
                              var1,
                              this.value2Key.get(var1)
                           );
                        switch (1601822007) {
                           case 1601822007:
                              return;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case 1757442689:
                  _jvm_bridge_28()
                     .error(
                        new String(
                           new char[]{
                              (char)(24282 ^ 24241),
                              (char)('탏' ^ '킪'),
                              (char)('\ue48b' ^ '\ue4f2'),
                              (char)(18222 ^ 18190),
                              (char)(10013 ^ 10108),
                              (char)(28540 ^ 28432),
                              (char)(20339 ^ 20225),
                              (char)(14398 ^ 14427),
                              (char)(6503 ^ 6406),
                              (char)(13479 ^ 13507),
                              (char)(14156 ^ 14133),
                              (char)('괸' ^ '괘'),
                              (char)('\ue850' ^ '\ue835'),
                              (char)(27784 ^ 27888),
                              (char)(11328 ^ 11305),
                              (char)('꺬' ^ '껟'),
                              (char)('難' ^ '隗'),
                              (char)('\udf55' ^ '\udf26'),
                              (char)(29605 ^ 29573),
                              (char)('\udbf9' ^ '\udb82'),
                              (char)(18525 ^ 18464)
                           }
                        ),
                        var2
                     );
                  switch (232014584) {
                     case 232014584:
                        return;
                     default:
                        throw null;
                  }
               default:
                  throw null;
            }
         case -175641774:
            throw null;
         default:
            throw null;
      }
   }

   private T _native_api_19(String var1) {
      switch ((8586 * 8587 & 1) != 0 ? -1301738911 : -1550750246) {
         case -1550750246:
            String var2 = var1.toLowerCase();
            switch (var2.contains(new String(new char[]{(char)(23221 ^ 23183)})) ? 415081180 : -1528343985) {
               case 415081180:
                  NamespacedKey var3 = NamespacedKey.fromString(var2);
                  switch (var3 != null ? 1433708238 : 537542772) {
                     case 537542772:
                        break;
                     case 1433708238:
                        return this.key2value.get(var3);
                     default:
                        throw null;
                  }
               case -1528343985:
                  List var4 = this.path2Value.get(var2);

                  return (T)(switch (var4 != null ? 483994028 : -1327984669) {
                     case 483994028 -> {
                        switch (var4.size() == -227186907 + 227186908 ? -1125017837 : 1713248586) {
                           case -1125017837:
                              yield this.path2Value.get(var2).get(71067017 ^ 71067017);
                              switch (-2081074392) {
                                 case -2081074392:
                                 default:
                                    throw null;
                              }
                           case 1713248586:
                              break;
                           default:
                              throw null;
                        }
                     }
                     case -1327984669 -> null;
                     default -> throw null;
                  });
               default:
                  throw null;
            }
         case -1301738911:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_20() {
      switch ((7396 * 7397 & 1) != 0 ? -230862519 : 278661980) {
         case -230862519:
            throw null;
         case 278661980:
            this.key2value.clear();
            this.value2Key.clear();
            this.path2Value.clear();
            this.lastMutatedTimestamp = System.currentTimeMillis();
            return;
         default:
            throw null;
      }
   }

   private Stream<T> _native_api_21() {
      switch ((6516 * 6517 & 1) != 0 ? -676628806 : 792740393) {
         case -676628806:
            throw null;
         case 792740393:
            return this.key2value.values().stream();
         default:
            throw null;
      }
   }

   private int _native_api_22() {
      switch ((1750 * 1751 & 1) != 0 ? 975527521 : -1874035092) {
         case -1874035092:
            return this.key2value.size();
         case 975527521:
            throw null;
         default:
            throw null;
      }
   }

   private Iterator<T> _native_api_23() {
      switch ((2882 * 2883 & 1) != 0 ? -803185038 : 112680879) {
         case -803185038:
            throw null;
         case 112680879:
            return this.key2value.values().iterator();
         default:
            throw null;
      }
   }

   private T _native_api_24(NamespacedKey var1) {
      switch ((1933 * 1934 & 1) != 0 ? 2125130336 : -1992537658) {
         case -1992537658:
            return this.key2value.get(var1);
         case 2125130336:
            throw null;
         default:
            throw null;
      }
   }

   private long _native_api_25() {
      switch ((1283 * 1284 & 1) != 0 ? 1283153707 : 1574547278) {
         case 1283153707:
            throw null;
         case 1574547278:
            return this.lastMutatedTimestamp;
         default:
            throw null;
      }
   }

   private static List _native_api_26(String var0) {
      switch ((8070 * 8071 & 1) != 0 ? 1902188705 : 361615570) {
         case 361615570:
            return new ArrayList();
         case 1902188705:
            throw null;
         default:
            throw null;
      }
   }

   private static Function _jvm_bridge_27() {
      return var0 -> _native_api_26(var0);
   }

   private static Logger _jvm_bridge_28() {
      return _f_afd4f();
   }

   private static Logger _jvm_bridge_29() {
      return _f_eeb8b3();
   }

   private static Function _jvm_bridge_30() {
      return _lambda_bridge_11();
   }
}
