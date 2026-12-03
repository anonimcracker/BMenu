package t.me.bruhstudio.bruhfunmenu.placeholder;

import dev.by1337.plc.PlaceholderResolver;
import dev.by1337.plc.PlaceholderSyntax;
import dev.by1337.yaml.codec.YamlCodec;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.function.Supplier;
import org.jetbrains.annotations.Nullable;
import t.me.bruhstudio.bruhfunmenu.factory.MenuCodecs;
import t.me.bruhstudio.bruhfunmenu.menu.Menu;
import t.me.bruhstudio.bruhfunmenu.util.map.HashMapLike;

public class SimplePlaceholders implements PlaceholderResolver<Menu> {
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
   public static final YamlCodec<SimplePlaceholders> CODEC = MenuCodecs.ARGS_CODEC.map(_lambda_bridge_16(), _lambda_bridge_17());
   private final HashMapLike<String, Supplier<Object>> map;
   private static String[] _c_d7f79b = new String[6];
   private static byte[][] _b_3796c8 = new byte[6][];

   public SimplePlaceholders(Map<String, String> var1) {
      this.map = new HashMapLike<>();
      var1.forEach(_lambda_bridge_13(this));
   }

   public SimplePlaceholders(HashMapLike<String, Supplier<Object>> var1) {
      this.map = var1;
   }

   public SimplePlaceholders() {
      this.map = new HashMapLike<>();
   }

   public SimplePlaceholders copy() {
      return this._native_api_20();
   }

   public void set(String var1, Supplier<Object> var2) {
      this._native_api_21(var1, var2);
   }

   public boolean has(String var1, PlaceholderSyntax var2) {
      return this._native_api_22(var1, var2);
   }

   @Nullable
   public String resolve(String var1, String var2, @Nullable Menu var3, PlaceholderSyntax var4) {
      return this._native_api_23(var1, var2, var3, var4);
   }

   public Map<String, String> asStringMap() {
      return this._native_api_24();
   }

   static {
      _str_chunk_0();
      _sec_5c9114();
   }

   private static BiConsumer _lambda_bridge_13(SimplePlaceholders var0) {
      return _jvm_bridge_29(var0);
   }

   private static BiConsumer _lambda_bridge_14(Map var0) {
      return _jvm_bridge_30(var0);
   }

   private static Supplier _lambda_bridge_15(String var0) {
      return _jvm_bridge_31(var0);
   }

   private static Function _lambda_bridge_16() {
      return _jvm_bridge_32();
   }

   private static Function _lambda_bridge_17() {
      return _jvm_bridge_33();
   }

   private static void _sec_5c9114() {
   }

   private static String _str_836df3(int var0, int var1) {
      String var2 = _c_d7f79b[var0];
      switch (var2 != null ? -1383206209 : 1654575770) {
         case -1383206209:
            return var2;
         case 1654575770:
            byte[] var3 = _b_3796c8[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -75,
               88,
               -103,
               48,
               127,
               -101,
               -21,
               63,
               57,
               64,
               10,
               -30,
               105,
               114,
               -94,
               -86,
               16,
               -76,
               -29,
               43,
               99,
               -37,
               -120,
               29,
               -51,
               50,
               -66,
               -82,
               50,
               -62,
               74,
               -100
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -352910148 : 397646099) {
                  case -352910148:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-264345860) {
                        case -264345860:
                           continue;
                        default:
                           throw null;
                     }
                  case 397646099:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_d7f79b[var0] = var7;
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
      _b_3796c8[0] = new byte[]{120, -92, 83, 69, -15, 114, 42, 70, -69, -25, -51, -106, -2, -97};
      _b_3796c8[1] = new byte[]{5, 109, 113, -41, -41, -86, 87, -40, -119, 96, -13, 11, -59, 79, 74, 93, -18, -122, 30, -52, -47, -6, 102, -10};
      _b_3796c8[2] = new byte[]{-79, 124, 41, 105, 56, -83, 77, 100, 96};
      _b_3796c8[3] = new byte[]{-86, -90, -10, -97, 47, 104, -121};
      _b_3796c8[4] = new byte[]{38, 80, -117, 57, -8};
      _b_3796c8[5] = new byte[]{-53, 34, 87, 95, 1, -32};
   }

   private SimplePlaceholders _native_api_20() {
      switch ((2159 * 2160 & 1) != 0 ? 1352063893 : 659750410) {
         case 659750410:
            return new SimplePlaceholders(_jvm_bridge_34(this.map));
         case 1352063893:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_21(String var1, Supplier<Object> var2) {
      switch ((5987 * 5988 & 1) != 0 ? 287698888 : 400540729) {
         case 287698888:
            throw null;
         case 400540729:
            _jvm_bridge_35(this.map, var1, var2);
            return;
         default:
            throw null;
      }
   }

   private boolean _native_api_22(String var1, PlaceholderSyntax var2) {
      switch ((2042 * 2043 & 1) != 0 ? -1359507425 : -1551040360) {
         case -1551040360:
            return ((switch (PlaceholderSyntax.BRACKET == var2 ? 1577402657 : -849450275) {
               case 1577402657 -> {
                  switch (_jvm_bridge_36(this.map, var1) ? -1280022271 : -1308799792) {
                     case -1308799792:
                        break;
                     case -1280022271:
                        yield -159146264 + 159146265;
                        switch (-1447423678) {
                           case -1447423678:
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               }
               case -849450275 -> -223290918 + 223290918;
               default -> throw null;
            }) != 0);
         case -1359507425:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_23(String var1, String var2, Menu var3, PlaceholderSyntax var4) {
      switch ((7129 * 7130 & 1) != 0 ? 298444574 : 304320237) {
         case 298444574:
            throw null;
         case 304320237:
            switch (var4 != PlaceholderSyntax.BRACKET ? 452626220 : -1211471826) {
               case -1211471826:
                  Supplier var5 = (Supplier)_jvm_bridge_37(this.map, var1);

                  return switch (var5 == null ? -782353834 : -853475456) {
                     case -853475456 -> String.valueOf(var5.get());
                     case -782353834 -> {
                        yield null;
                        switch (-1448514090) {
                           case -1448514090:
                           default:
                              throw null;
                        }
                     }
                     default -> throw null;
                  };
               case 452626220:
                  return null;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private Map<String, String> _native_api_24() {
      switch ((306 * 307 & 1) != 0 ? -2032021977 : 184491500) {
         case -2032021977:
            throw null;
         case 184491500:
            HashMap var1 = new HashMap();
            _jvm_bridge_39(this.map, _jvm_bridge_38(var1));
            return var1;
         default:
            throw null;
      }
   }

   private String _native_api_25(String var1, String var2, Object var3, PlaceholderSyntax var4) {
      switch ((5773 * 5774 & 1) != 0 ? 1370185607 : -1948055640) {
         case -1948055640:
            return _jvm_bridge_40(this, var1, var2, (Menu)var3, var4);
         case 1370185607:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_26(Map var0, String var1, Supplier var2) {
      switch ((9068 * 9069 & 1) != 0 ? -1604976454 : 111111834) {
         case -1604976454:
            throw null;
         case 111111834:
            var0.put(var1, String.valueOf(var2.get()));
            return;
         default:
            throw null;
      }
   }

   private void _native_api_27(String var1, String var2) {
      switch ((3615 * 3616 & 1) != 0 ? -1355357883 : -1125637568) {
         case -1355357883:
            throw null;
         case -1125637568:
            _jvm_bridge_42(this.map, var1, _jvm_bridge_41(var2));
            return;
         default:
            throw null;
      }
   }

   private static Object _native_api_28(String var0) {
      switch ((359 * 360 & 1) != 0 ? -292719609 : 1380609999) {
         case -292719609:
            throw null;
         case 1380609999:
            return var0;
         default:
            throw null;
      }
   }

   private static BiConsumer _jvm_bridge_29(SimplePlaceholders var0) {
      return (var1, var2) -> this._native_api_27(var1, var2);
   }

   private static BiConsumer _jvm_bridge_30(Map var0) {
      return (var1, var2) -> _native_api_26(var0, var1, var2);
   }

   private static Supplier _jvm_bridge_31(String var0) {
      return () -> _native_api_28(var0);
   }

   private static Function _jvm_bridge_32() {
      return SimplePlaceholders::new;
   }

   private static Function _jvm_bridge_33() {
      return SimplePlaceholders::asStringMap;
   }

   private static HashMapLike _jvm_bridge_34(HashMapLike var0) {
      return var0.copy();
   }

   private static Object _jvm_bridge_35(HashMapLike var0, Object var1, Object var2) {
      return var0.put(var1, var2);
   }

   private static boolean _jvm_bridge_36(HashMapLike var0, Object var1) {
      return var0.containsKey(var1);
   }

   private static Object _jvm_bridge_37(HashMapLike var0, Object var1) {
      return var0.get(var1);
   }

   private static BiConsumer _jvm_bridge_38(Map var0) {
      return _lambda_bridge_14(var0);
   }

   private static void _jvm_bridge_39(HashMapLike var0, BiConsumer var1) {
      var0.forEach(var1);
   }

   private static String _jvm_bridge_40(SimplePlaceholders var0, String var1, String var2, Menu var3, PlaceholderSyntax var4) {
      return var0.resolve(var1, var2, var3, var4);
   }

   private static Supplier _jvm_bridge_41(String var0) {
      return _lambda_bridge_15(var0);
   }

   private static Object _jvm_bridge_42(HashMapLike var0, Object var1, Object var2) {
      return var0.put(var1, var2);
   }
}
