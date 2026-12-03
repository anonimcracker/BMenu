package t.me.bruhstudio.bruhfunmenu.hook;

import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.Method;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.IntFunction;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.logging.Level;
import java.util.stream.Collectors;
import java.util.zip.GZIPOutputStream;
import javax.net.ssl.HttpsURLConnection;
import org.bukkit.Bukkit;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.ApiStatus.Internal;
import t.me.bruhstudio.bruhfunsettings.config.api.ConfigApi;

@Internal
public class Metrics {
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
   private final Plugin plugin;
   private final Metrics.MetricsBase metricsBase;
   private static String[] _c_197c6;
   private static byte[][] _b_cded61;

   public Metrics(Plugin var1, int var2) {
      this.plugin = var1;
      File var3 = new File(var1.getDataFolder().getParentFile(), _str_75c6a6(0, 1098693327));
      File var4 = new File(var3, _str_75c6a6(1, -548717092));
      YamlConfiguration var5 = ConfigApi.loadConfiguration(var4);
      if (!var5.isSet(_str_75c6a6(2, 2098405085))) {
         var5.addDefault(_str_75c6a6(3, -1680171811), true);
         var5.addDefault(_str_75c6a6(2, 2098405085), UUID.randomUUID().toString());
         var5.addDefault(_str_75c6a6(4, 966937270), false);
         var5.addDefault(_str_75c6a6(5, 1449758662), false);
         var5.addDefault(_str_75c6a6(6, -198113335), false);
         var5.options().header(_str_75c6a6(7, 318300436)).copyDefaults(true);

         try {
            var5.save(var4);
         } catch (IOException var14) {
         }
      }

      boolean var6 = var5.getBoolean(_str_75c6a6(3, -1680171811), true);
      String var7 = var5.getString(_str_75c6a6(2, 2098405085));
      boolean var8 = var5.getBoolean(_str_75c6a6(4, 966937270), false);
      boolean var9 = var5.getBoolean(_str_75c6a6(5, 1449758662), false);
      boolean var10 = var5.getBoolean(_str_75c6a6(6, -198113335), false);
      boolean var11 = false;

      try {
         var11 = Class.forName(_str_75c6a6(8, -1329063536)) != null;
      } catch (Exception var13) {
      }

      String var10003 = _str_75c6a6(9, -829469876);
      Consumer var10007 = _lambda_bridge_9(this);
      Consumer var10008 = _lambda_bridge_10(this);
      Consumer var10009 = var11 ? null : _lambda_bridge_11(var1);
      Objects.requireNonNull(var1);
      this.metricsBase = new Metrics.MetricsBase(
         var10003,
         var7,
         var2,
         var6,
         var10007,
         var10008,
         var10009,
         _lambda_bridge_12(var1),
         _lambda_bridge_13(this),
         _lambda_bridge_14(this),
         var8,
         var9,
         var10,
         false
      );
   }

   public void shutdown() {
      this._native_api_24();
   }

   public void addCustomChart(Metrics.CustomChart var1) {
      this._native_api_25(var1);
   }

   private void appendPlatformData(Metrics.JsonObjectBuilder var1) {
      this._native_api_26(var1);
   }

   private void appendServiceData(Metrics.JsonObjectBuilder var1) {
      this._native_api_27(var1);
   }

   private int getPlayerAmount() {
      return this._native_api_28();
   }

   private static Consumer _lambda_bridge_9(Metrics var0) {
      return _jvm_bridge_32(var0);
   }

   private static Consumer _lambda_bridge_10(Metrics var0) {
      return _jvm_bridge_33(var0);
   }

   private static Consumer _lambda_bridge_11(Plugin var0) {
      return _jvm_bridge_34(var0);
   }

   private static Supplier _lambda_bridge_12(Plugin var0) {
      return _jvm_bridge_35(var0);
   }

   private static BiConsumer _lambda_bridge_13(Metrics var0) {
      return _jvm_bridge_36(var0);
   }

   private static Consumer _lambda_bridge_14(Metrics var0) {
      return _jvm_bridge_37(var0);
   }

   private static void _sec_701f55() {
   }

   static {
      _native_clinit_38();
   }

   private static String _str_75c6a6(int var0, int var1) {
      String var2 = _c_197c6[var0];
      switch (var2 != null ? -243592137 : 313985150) {
         case -243592137:
            return var2;
         case 313985150:
            byte[] var3 = _b_cded61[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               120,
               -128,
               -40,
               -106,
               73,
               41,
               37,
               -68,
               -1,
               -70,
               -18,
               119,
               53,
               -100,
               -64,
               119,
               38,
               79,
               -119,
               -51,
               -104,
               -59,
               -79,
               77,
               91,
               44,
               -78,
               -69,
               31,
               -9,
               -44,
               0
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -700246191 : 1423879348) {
                  case -700246191:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-1860035887) {
                        case -1860035887:
                           continue;
                        default:
                           throw null;
                     }
                  case 1423879348:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_197c6[var0] = var7;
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
      _b_cded61[0] = new byte[]{-43, 105, -48, -74, -14, -32};
      _b_cded61[1] = new byte[]{-57, -46, -3, 47, -4, 115, 64, 26, 78, -21};
      _b_cded61[2] = new byte[]{-42, -5, -71, -99, -15, 69, 99, -76, 75, -64};
      _b_cded61[3] = new byte[]{-64, 114, 99, 111, -8, -48, -101};
      _b_cded61[4] = new byte[]{-94, -91, 29, -23, -98, 10, -21, -32, 45, -94, 41, 63, -10, -77, 17, 58, -29};
      _b_cded61[5] = new byte[]{-46, 96, -42, -109, -22, -56, 56, -82, 88, 65, -26};
      _b_cded61[6] = new byte[]{-35, -24, -114, 48, -27, 93, 100, 39, 88, -50, -70, -48, -120, -6, -123, -10, -100, 28, -35, 65, 37};
   }

   private static void _str_chunk_1() {
      _b_cded61[7] = new byte[]{
         14,
         50,
         84,
         -27,
         41,
         -69,
         -3,
         -122,
         -125,
         47,
         98,
         21,
         82,
         71,
         23,
         74,
         80,
         -3,
         5,
         -66,
         -8,
         87,
         103,
         48,
         61,
         -86,
         99,
         -119,
         104,
         121,
         64,
         126,
         9,
         2,
         84,
         -9,
         125,
         -69,
         -78,
         -61,
         -114,
         123,
         116,
         4,
         82,
         20,
         91,
         69,
         91,
         -64,
         23,
         -80,
         -2,
         73,
         40,
         43,
         38,
         -94,
         36,
         -119,
         109,
         121,
         94,
         50,
         28,
         13,
         85,
         -29,
         52,
         -90,
         -3,
         -49,
         -98,
         47,
         126,
         10,
         83,
         14,
         20,
         69,
         94,
         -57,
         26,
         -70,
         -84,
         76,
         38,
         40,
         69,
         -96,
         43,
         -57,
         114,
         54,
         92,
         119,
         3,
         17,
         76,
         -31,
         125,
         -67,
         -82,
         -53,
         -53,
         47,
         126,
         0,
         72,
         15,
         24,
         21,
         94,
         -37,
         22,
         -74,
         -30,
         4,
         40,
         49,
         43,
         -19,
         62,
         -63,
         110,
         127,
         94,
         50,
         24,
         14,
         84,
         -27,
         49,
         -24,
         -83,
         -62,
         -118,
         34,
         115,
         23,
         1,
         30,
         87,
         16,
         92,
         -38,
         95,
         -1,
         -59,
         80,
         110,
         44,
         111,
         -65,
         47,
         -54,
         100,
         123,
         65,
         119,
         2,
         5,
         69,
         -32,
         125,
         -68,
         -78,
         -114,
         -128,
         62,
         115,
         21,
         1,
         31,
         107,
         17,
         83,
         -38,
         2,
         -43,
         -23,
         74,
         40,
         61,
         35,
         -88,
         46,
         -123,
         43,
         116,
         89,
         102,
         76,
         8,
         70,
         -92,
         36,
         -89,
         -88,
         -119,
         -103,
         62,
         54,
         11,
         78,
         9,
         24,
         6,
         93,
         -61,
         23,
         -80,
         -2,
         80,
         40,
         61,
         35,
         -88,
         106,
         -34,
         98,
         98,
         68,
         50,
         24,
         9,
         73,
         -9,
         113,
         -24,
         -92,
         -63,
         -98,
         123,
         117,
         4,
         79,
         93,
         76,
         16,
         64,
         -64,
         81,
         -85,
         -28,
         77,
         58,
         127,
         60,
         -88,
         62,
         -35,
         98,
         120,
         75,
         50,
         3,
         7,
         70,
         -86,
         125,
         -100,
         -75,
         -53,
         -103,
         62,
         54,
         12,
         82,
         93,
         86,
         10,
         56,
         -34,
         20,
         -83,
         -22,
         75,
         59,
         50,
         46,
         -93,
         41,
         -52,
         43,
         102,
         73,
         124,
         13,
         13,
         84,
         -3,
         125,
         -87,
         -82,
         -35,
         -124,
         56,
         127,
         4,
         85,
         24,
         92,
         69,
         69,
         -57,
         5,
         -73,
         -84,
         76,
         40,
         41,
         38,
         -93,
         45,
         -119,
         102,
         115,
         88,
         96,
         5,
         2,
         83,
         -92,
         56,
         -90,
         -68,
         -52,
         -121,
         62,
         114,
         73,
         1,
         28,
         86,
         1,
         18,
         -54,
         16,
         -85,
         -19,
         4,
         58,
         58,
         33,
         -71,
         106,
         -35,
         100,
         54,
         78,
         65,
         24,
         0,
         84,
         -9,
         125,
         -95,
         -82,
         -114,
         -115,
         46,
         122,
         9,
         88,
         119,
         89,
         11,
         93,
         -64,
         8,
         -78,
         -29,
         81,
         58,
         113
      };
   }

   private static void _str_chunk_2() {
      _b_cded61[8] = new byte[]{
         -127,
         -10,
         62,
         86,
         -72,
         64,
         -120,
         126,
         2,
         -64,
         8,
         -73,
         -60,
         -11,
         109,
         -75,
         -104,
         34,
         41,
         15,
         109,
         -67,
         29,
         -104,
         -81,
         71,
         31,
         108,
         -26,
         -127,
         114,
         -61,
         -58,
         -53,
         117,
         65,
         -80,
         95,
         -125,
         101,
         21,
         -58,
         66,
         -108,
         -64,
         -9,
         126,
         -94,
         -60
      };
      _b_cded61[9] = new byte[]{86, -66, 60, 51, 108, 22};
      _b_cded61[10] = new byte[]{119, 49, -17, -128, 83, -122, 50, -66, -17, 18, -42, 108};
      _b_cded61[11] = new byte[]{28, 71, -86, 114, 44, -27, 118, 94, -112, 118};
      _b_cded61[12] = new byte[]{94, 112, 85, -42, 100, -40, -107, -14, -55, 76, 97, 51, 31};
      _b_cded61[13] = new byte[]{-16, -115, 30, -76, -54, 37, -58, -108, 120, -89};
      _b_cded61[14] = new byte[]{-51, -84, -37, 17, -64, 1, 34, 41, 73, -104, -11};
      _b_cded61[15] = new byte[]{-121, 117, -110, -13, -14, -53, 124, -54, 25, 71, -67, 29};
      _b_cded61[16] = new byte[]{96, -55, -102, 85, 83, 118};
      _b_cded61[17] = new byte[]{-64, -85, 34, 56, -1, 28, -108};
      _b_cded61[18] = new byte[]{-26, -54, 2, -70, -37, 120};
      _b_cded61[19] = new byte[]{59, -100, -108, 8, 23, 37, 47};
      _b_cded61[20] = new byte[]{57, 3, -89, -18, 21, -86, 101, -50, -65};
      _b_cded61[21] = new byte[]{-58, 7, 6, 91, -3, -81, -90, 110, 65, 32};
      _b_cded61[22] = new byte[]{-61, -41, 18, 42, -46, 126, -24, 11, 83};
   }

   private static void _str_chunk_3() {
      _b_cded61[23] = new byte[]{-5, 70, 56, -124, -119, -6, -50, -94, 51, 39, 3, 100, -20, 75};
      _b_cded61[24] = new byte[]{72, 112, -29, 107, 97, -35, 74, 65, -49, 95, -60, -124, 25, 100, -5, -102, 88, -72, -89, 48, -86, 33, -116, -68};
      _b_cded61[25] = new byte[]{101, -111, -67, -47, 23, 42, 86, -7, -65};
      _b_cded61[26] = new byte[]{6, -45, 99, -93, 120, 119, -99};
      _b_cded61[27] = new byte[]{31, -77, 29, 25, 58};
      _b_cded61[28] = new byte[]{-75, -90, -63, -15, -124, 14};
   }

   private void _native_api_24() {
      switch ((3582 * 3583 & 1) != 0 ? -642203861 : -1207391545) {
         case -1207391545:
            _jvm_bridge_39(this.metricsBase);
            return;
         case -642203861:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_25(Metrics.CustomChart var1) {
      switch ((903 * 904 & 1) != 0 ? -1923582858 : -1070793950) {
         case -1923582858:
            throw null;
         case -1070793950:
            _jvm_bridge_40(this.metricsBase, var1);
            return;
         default:
            throw null;
      }
   }

   private void _native_api_26(Metrics.JsonObjectBuilder var1) {
      switch ((8466 * 8467 & 1) != 0 ? 1868151216 : -2129806516) {
         case -2129806516:
            _jvm_bridge_42(var1, _str_75c6a6(10, 1867963775), _jvm_bridge_41(this));

            _jvm_bridge_43(var1, _str_75c6a6(11, -1927370485), switch (Bukkit.getOnlineMode() ? 1388991162 : 515400346) {
               case 515400346 -> (200210079 ^ -200210079) + ((200210079 & -200210079) << 1);
               case 1388991162 -> {
                  yield (33185515 ^ -33185514) + ((33185515 & -33185514) << 1);
                  switch (677878809) {
                     case 677878809:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            });
            _jvm_bridge_44(var1, _str_75c6a6(12, 736527684), Bukkit.getVersion());
            _jvm_bridge_45(var1, _str_75c6a6(13, 1236105450), Bukkit.getName());
            _jvm_bridge_46(var1, _str_75c6a6(14, -428519969), System.getProperty(_str_75c6a6(15, 71079061)));
            _jvm_bridge_47(var1, _str_75c6a6(16, -1576256905), System.getProperty(_str_75c6a6(17, -1059825449)));
            _jvm_bridge_48(var1, _str_75c6a6(18, 1587231217), System.getProperty(_str_75c6a6(19, -10326228)));
            _jvm_bridge_49(var1, _str_75c6a6(20, 489287726), System.getProperty(_str_75c6a6(21, -1141836591)));
            _jvm_bridge_50(var1, _str_75c6a6(22, -642238248), Runtime.getRuntime().availableProcessors());
            return;
         case 1868151216:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_27(Metrics.JsonObjectBuilder var1) {
      switch ((1352 * 1353 & 1) != 0 ? 1081103523 : 1625155356) {
         case 1081103523:
            throw null;
         case 1625155356:
            _jvm_bridge_51(
               var1,
               new String(
                  new char[]{
                     (char)('豇' ^ '谷'),
                     (char)('첨' ^ '쳄'),
                     (char)('ꋯ' ^ 'ꊚ'),
                     (char)(9020 ^ 9051),
                     (char)(24750 ^ 24775),
                     (char)(12687 ^ 12769),
                     (char)('鬤' ^ '魲'),
                     (char)('鯜' ^ '鮹'),
                     (char)(8285 ^ 8239),
                     (char)('죞' ^ '좭'),
                     (char)('\ue26f' ^ '\ue206'),
                     (char)(17939 ^ 18044),
                     (char)('머' ^ '멖')
                  }
               ),
               this.plugin.getDescription().getVersion()
            );
            return;
         default:
            throw null;
      }
   }

   private int _native_api_28() {
      if ((2547 * 2548 & 1) != 0) {
         throw null;
      } else {
         try {
            Method var1 = Class.forName(
                  new String(
                     new char[]{
                        (char)('첛' ^ '쳴'),
                        (char)('觵' ^ '覇'),
                        (char)('갚' ^ '걽'),
                        (char)('퉂' ^ '퉬'),
                        (char)('ꇬ' ^ 'ꆎ'),
                        (char)('죫' ^ '좞'),
                        (char)('軹' ^ '躒'),
                        (char)('왤' ^ '옏'),
                        (char)('\ue418' ^ '\ue471'),
                        (char)('躈' ^ '軼'),
                        (char)(11269 ^ 11307),
                        (char)(5736 ^ 5691),
                        (char)(9820 ^ 9785),
                        (char)(15785 ^ 15835),
                        (char)('봒' ^ '뵤'),
                        (char)(25481 ^ 25580),
                        (char)('쀈' ^ '쁺')
                     }
                  )
               )
               .getMethod(
                  new String(
                     new char[]{
                        (char)(24735 ^ 24824),
                        (char)('黻' ^ '麞'),
                        (char)(23450 ^ 23534),
                        (char)(11532 ^ 11587),
                        (char)('쩄' ^ '쨪'),
                        (char)('\ud8a4' ^ '\ud8c8'),
                        (char)(30432 ^ 30345),
                        (char)(27154 ^ 27260),
                        (char)(29260 ^ 29225),
                        (char)(12249 ^ 12169),
                        (char)('쉶' ^ '숚'),
                        (char)(31384 ^ 31481),
                        (char)('우' ^ '웉'),
                        (char)(29482 ^ 29519),
                        (char)(9816 ^ 9770),
                        (char)(29445 ^ 29558)
                     }
                  )
               );
            return var1.getReturnType().equals(Collection.class)
               ? ((Collection)var1.invoke(Bukkit.getServer())).size()
               : ((Player[])var1.invoke(Bukkit.getServer())).length;
         } catch (Exception var2) {
            return Bukkit.getOnlinePlayers().size();
         }
      }
   }

   private void _native_api_29(String var1) {
      switch ((9215 * 9216 & 1) != 0 ? -1173009758 : -1743554251) {
         case -1743554251:
            this.plugin.getLogger().log(Level.INFO, var1);
            return;
         case -1173009758:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_30(String var1, Throwable var2) {
      switch ((7772 * 7773 & 1) != 0 ? -875020232 : -1671360822) {
         case -1671360822:
            this.plugin.getLogger().log(Level.WARNING, var1, var2);
            return;
         case -875020232:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_31(Plugin var0, Runnable var1) {
      switch ((5875 * 5876 & 1) != 0 ? -391222385 : 1534815482) {
         case -391222385:
            throw null;
         case 1534815482:
            Bukkit.getScheduler().runTask(var0, var1);
            return;
         default:
            throw null;
      }
   }

   private static Consumer _jvm_bridge_32(Metrics var0) {
      return var0::appendPlatformData;
   }

   private static Consumer _jvm_bridge_33(Metrics var0) {
      return var0::appendServiceData;
   }

   private static Consumer _jvm_bridge_34(Plugin var0) {
      return var1 -> _native_api_31(var0, var1);
   }

   private static Supplier _jvm_bridge_35(Plugin var0) {
      return var0::isEnabled;
   }

   private static BiConsumer _jvm_bridge_36(Metrics var0) {
      return (var1, var2) -> this._native_api_30(var1, var2);
   }

   private static Consumer _jvm_bridge_37(Metrics var0) {
      return var1 -> this._native_api_29(var1);
   }

   private static void _native_clinit_38() {
      _c_197c6 = new String[29];
      _b_cded61 = new byte[29][];
      _str_chunk_0();
      _str_chunk_1();
      _str_chunk_2();
      _str_chunk_3();
      _sec_701f55();
   }

   private static void _jvm_bridge_39(Metrics.MetricsBase var0) {
      var0.shutdown();
   }

   private static void _jvm_bridge_40(Metrics.MetricsBase var0, Metrics.CustomChart var1) {
      var0.addCustomChart(var1);
   }

   private static int _jvm_bridge_41(Metrics var0) {
      return var0.getPlayerAmount();
   }

   private static Metrics.JsonObjectBuilder _jvm_bridge_42(Metrics.JsonObjectBuilder var0, String var1, int var2) {
      return var0.appendField(var1, var2);
   }

   private static Metrics.JsonObjectBuilder _jvm_bridge_43(Metrics.JsonObjectBuilder var0, String var1, int var2) {
      return var0.appendField(var1, var2);
   }

   private static Metrics.JsonObjectBuilder _jvm_bridge_44(Metrics.JsonObjectBuilder var0, String var1, String var2) {
      return var0.appendField(var1, var2);
   }

   private static Metrics.JsonObjectBuilder _jvm_bridge_45(Metrics.JsonObjectBuilder var0, String var1, String var2) {
      return var0.appendField(var1, var2);
   }

   private static Metrics.JsonObjectBuilder _jvm_bridge_46(Metrics.JsonObjectBuilder var0, String var1, String var2) {
      return var0.appendField(var1, var2);
   }

   private static Metrics.JsonObjectBuilder _jvm_bridge_47(Metrics.JsonObjectBuilder var0, String var1, String var2) {
      return var0.appendField(var1, var2);
   }

   private static Metrics.JsonObjectBuilder _jvm_bridge_48(Metrics.JsonObjectBuilder var0, String var1, String var2) {
      return var0.appendField(var1, var2);
   }

   private static Metrics.JsonObjectBuilder _jvm_bridge_49(Metrics.JsonObjectBuilder var0, String var1, String var2) {
      return var0.appendField(var1, var2);
   }

   private static Metrics.JsonObjectBuilder _jvm_bridge_50(Metrics.JsonObjectBuilder var0, String var1, int var2) {
      return var0.appendField(var1, var2);
   }

   private static Metrics.JsonObjectBuilder _jvm_bridge_51(Metrics.JsonObjectBuilder var0, String var1, String var2) {
      return var0.appendField(var1, var2);
   }

   public static class AdvancedBarChart extends Metrics.CustomChart {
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
      private final Callable<Map<String, int[]>> callable;
      private static String[] _c_339779;
      private static byte[][] _b_a4537c;

      public AdvancedBarChart(String var1, Callable<Map<String, int[]>> var2) {
         super(var1);
         this.callable = var2;
      }

      @Override
      protected Metrics.JsonObjectBuilder.JsonObject getChartData() throws Exception {
         return this._native_api_8();
      }

      private static void _sec_326004() {
      }

      static {
         _native_clinit_9();
      }

      private static String _str_81c8b5(int var0, int var1) {
         String var2 = _c_339779[var0];
         switch (var2 != null ? -96487373 : 1373496740) {
            case -96487373:
               return var2;
            case 1373496740:
               byte[] var3 = _b_a4537c[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  -118,
                  -49,
                  -63,
                  93,
                  41,
                  -118,
                  -22,
                  77,
                  60,
                  -123,
                  -32,
                  -63,
                  -14,
                  4,
                  81,
                  41,
                  36,
                  15,
                  -36,
                  -13,
                  -107,
                  121,
                  -74,
                  -49,
                  47,
                  91,
                  -58,
                  100,
                  -118,
                  75,
                  45,
                  -76
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? 1794251586 : 852994890) {
                     case 852994890:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_339779[var0] = var7;
                        return var7;
                     case 1794251586:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (-1335232841) {
                           case -1335232841:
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
         _b_a4537c[0] = new byte[]{-17, 107, 24, 79, 15, 59, 56, 83, 22, 122, 52, -46, -51, -79};
         _b_a4537c[1] = new byte[]{-115, -99, 60, -35, 54, -36, 67, -51, 59, -62, 12, 79, -23, 94, -84, -71, 109, 90, 52, 115, -112, 63, 77, 67};
         _b_a4537c[2] = new byte[]{57, 114, 99, 99, -39, 37, 94, 113, -46};
         _b_a4537c[3] = new byte[]{-23, 11, -67, -107, 5, 67, -107};
         _b_a4537c[4] = new byte[]{-17, 12, -58, 51, 88};
         _b_a4537c[5] = new byte[]{125, 3, 30, 85, -34, 71};
      }

      private Metrics.JsonObjectBuilder.JsonObject _native_api_8() {
         switch ((5468 * 5469 & 1) != 0 ? -903367175 : -1357682515) {
            case -1357682515:
               Metrics.JsonObjectBuilder var1 = new Metrics.JsonObjectBuilder();
               Map var2 = this.callable.call();
               switch (var2 != null ? 1386317746 : -1991651993) {
                  case 1386317746:
                     switch (!var2.isEmpty() ? 791423044 : 451112775) {
                        case 451112775:
                           break;
                        case 791423044:
                           int var3 = (193685913 ^ -193685912) + ((193685913 & -193685912) << 1);
                           Iterator var4 = var2.entrySet().iterator();

                           while (true) {
                              switch (var4.hasNext() ? -1709714552 : 1339235907) {
                                 case -1709714552:
                                    Entry var5 = (Entry)var4.next();
                                    switch (((int[])var5.getValue()).length != 0 ? 967873273 : 655067901) {
                                       case 655067901:
                                          break;
                                       case 967873273:
                                          var3 = (114986812 ^ -114986812) + ((114986812 & -114986812) << 1);
                                          _jvm_bridge_10(var1, (String)var5.getKey(), (int[])var5.getValue());
                                          break;
                                       default:
                                          throw null;
                                    }

                                    switch (1104485700) {
                                       case 1104485700:
                                          continue;
                                       default:
                                          throw null;
                                    }
                                 case 1339235907:
                                    return switch (var3 != 0 ? -2137398649 : -799139199) {
                                       case -2137398649 -> {
                                          yield null;
                                          switch (-1364415701) {
                                             case -1364415701:
                                             default:
                                                throw null;
                                          }
                                       }
                                       case -799139199 -> _jvm_bridge_13(
                                       _jvm_bridge_12(
                                          new Metrics.JsonObjectBuilder(),
                                          new String(
                                             new char[]{
                                                (char)('颔' ^ '飢'),
                                                (char)(18948 ^ 19045),
                                                (char)('꽄' ^ '꼨'),
                                                (char)('호' ^ '홍'),
                                                (char)(17796 ^ 17889),
                                                (char)(7309 ^ 7422)
                                             }
                                          ),
                                          _jvm_bridge_11(var1)
                                       )
                                    );
                                       default -> throw null;
                                    };
                                 default:
                                    throw null;
                              }
                           }
                        default:
                           throw null;
                     }
                  case -1991651993:
                     return null;
                  default:
                     throw null;
               }
            case -903367175:
               throw null;
            default:
               throw null;
         }
      }

      private static void _native_clinit_9() {
         _c_339779 = new String[6];
         _b_a4537c = new byte[6][];
         _str_chunk_0();
         _sec_326004();
      }

      private static Metrics.JsonObjectBuilder _jvm_bridge_10(Metrics.JsonObjectBuilder var0, String var1, int[] var2) {
         return var0.appendField(var1, var2);
      }

      private static Metrics.JsonObjectBuilder.JsonObject _jvm_bridge_11(Metrics.JsonObjectBuilder var0) {
         return var0.build();
      }

      private static Metrics.JsonObjectBuilder _jvm_bridge_12(Metrics.JsonObjectBuilder var0, String var1, Metrics.JsonObjectBuilder.JsonObject var2) {
         return var0.appendField(var1, var2);
      }

      private static Metrics.JsonObjectBuilder.JsonObject _jvm_bridge_13(Metrics.JsonObjectBuilder var0) {
         return var0.build();
      }
   }

   public static class AdvancedPie extends Metrics.CustomChart {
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
      private final Callable<Map<String, Integer>> callable;
      private static String[] _c_9b3d9e;
      private static byte[][] _b_bc918e;

      public AdvancedPie(String var1, Callable<Map<String, Integer>> var2) {
         super(var1);
         this.callable = var2;
      }

      @Override
      protected Metrics.JsonObjectBuilder.JsonObject getChartData() throws Exception {
         return this._native_api_8();
      }

      private static void _sec_ad4b76() {
      }

      static {
         _native_clinit_9();
      }

      private static String _str_526b6f(int var0, int var1) {
         String var2 = _c_9b3d9e[var0];
         switch (var2 != null ? -847705321 : -675530798) {
            case -847705321:
               return var2;
            case -675530798:
               byte[] var3 = _b_bc918e[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  22,
                  106,
                  -29,
                  -35,
                  51,
                  112,
                  34,
                  39,
                  -86,
                  75,
                  70,
                  -36,
                  47,
                  100,
                  13,
                  125,
                  26,
                  32,
                  76,
                  41,
                  26,
                  -120,
                  127,
                  -64,
                  -105,
                  50,
                  -3,
                  -106,
                  -54,
                  -115,
                  -123,
                  -44
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? 792245903 : 2079747587) {
                     case 792245903:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (-1106800792) {
                           case -1106800792:
                              continue;
                           default:
                              throw null;
                        }
                     case 2079747587:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_9b3d9e[var0] = var7;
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
         _b_bc918e[0] = new byte[]{-108, 26, -9, -61, -14, 21, 61, 53, 103, 96, 95, -61, -9, 5};
         _b_bc918e[1] = new byte[]{98, 126, -47, 81, 95, 96, 68, -85, -34, 74, 101, 94, 71, 120, 63, -31, 32, 51, 107, -91, 108, -120, 75, 64};
         _b_bc918e[2] = new byte[]{-21, 20, -116, -17, -115, 28, 91, 23, 10};
         _b_bc918e[3] = new byte[]{-104, 10, 82, 25, -14, 29, -112};
         _b_bc918e[4] = new byte[]{-42, -61, 47, -65, -25};
         _b_bc918e[5] = new byte[]{-22, -89, -16, -39, -49, -68};
      }

      private Metrics.JsonObjectBuilder.JsonObject _native_api_8() {
         switch ((4407 * 4408 & 1) != 0 ? -1932342757 : 427783606) {
            case -1932342757:
               throw null;
            case 427783606:
               Metrics.JsonObjectBuilder var1 = new Metrics.JsonObjectBuilder();
               Map var2 = this.callable.call();
               switch (var2 != null ? -1013484650 : 361522142) {
                  case -1013484650:
                     switch (!var2.isEmpty() ? 608780879 : -1485346490) {
                        case -1485346490:
                           break;
                        case 608780879:
                           int var3 = -139078774 + 139078775;
                           Iterator var4 = var2.entrySet().iterator();

                           while (true) {
                              switch (var4.hasNext() ? 1961429351 : -164718651) {
                                 case -164718651:
                                    return switch (var3 != 0 ? -215129400 : 189586893) {
                                       case -215129400 -> {
                                          yield null;
                                          switch (-511014986) {
                                             case -511014986:
                                             default:
                                                throw null;
                                          }
                                       }
                                       case 189586893 -> _jvm_bridge_13(
                                       _jvm_bridge_12(
                                          new Metrics.JsonObjectBuilder(),
                                          new String(
                                             new char[]{
                                                (char)(28641 ^ 28567),
                                                (char)(16298 ^ 16331),
                                                (char)('퀊' ^ '큦'),
                                                (char)(7863 ^ 7874),
                                                (char)('Ꞧ' ^ 'ꟃ'),
                                                (char)(9317 ^ 9238)
                                             }
                                          ),
                                          _jvm_bridge_11(var1)
                                       )
                                    );
                                       default -> throw null;
                                    };
                                 case 1961429351:
                                    Entry var5 = (Entry)var4.next();
                                    switch (var5.getValue() != 0 ? -1877334720 : -2070700961) {
                                       case -2070700961:
                                          break;
                                       case -1877334720:
                                          var3 = -1694438292 ^ -1694438292;
                                          _jvm_bridge_10(var1, (String)var5.getKey(), (Integer)var5.getValue());
                                          break;
                                       default:
                                          throw null;
                                    }

                                    switch (-2023253676) {
                                       case -2023253676:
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
                  case 361522142:
                     return null;
                  default:
                     throw null;
               }
            default:
               throw null;
         }
      }

      private static void _native_clinit_9() {
         _c_9b3d9e = new String[6];
         _b_bc918e = new byte[6][];
         _str_chunk_0();
         _sec_ad4b76();
      }

      private static Metrics.JsonObjectBuilder _jvm_bridge_10(Metrics.JsonObjectBuilder var0, String var1, int var2) {
         return var0.appendField(var1, var2);
      }

      private static Metrics.JsonObjectBuilder.JsonObject _jvm_bridge_11(Metrics.JsonObjectBuilder var0) {
         return var0.build();
      }

      private static Metrics.JsonObjectBuilder _jvm_bridge_12(Metrics.JsonObjectBuilder var0, String var1, Metrics.JsonObjectBuilder.JsonObject var2) {
         return var0.appendField(var1, var2);
      }

      private static Metrics.JsonObjectBuilder.JsonObject _jvm_bridge_13(Metrics.JsonObjectBuilder var0) {
         return var0.build();
      }
   }

   public abstract static class CustomChart {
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
      private final String chartId;
      private static String[] _c_5a894e;
      private static byte[][] _b_be80e7;

      protected CustomChart(String var1) {
         if (var1 == null) {
            throw new IllegalArgumentException(
               new String(
                  new char[]{
                     (char)('譕' ^ '謶'),
                     (char)(20138 ^ 20162),
                     (char)(32554 ^ 32587),
                     (char)(31440 ^ 31394),
                     (char)(15915 ^ 15967),
                     (char)(30221 ^ 30276),
                     (char)(10942 ^ 10970),
                     (char)(26255 ^ 26287),
                     (char)('而' ^ '聡'),
                     (char)('高' ^ '骭'),
                     (char)(31093 ^ 30982),
                     (char)('칮' ^ '츚'),
                     (char)(22122 ^ 22090),
                     (char)(9325 ^ 9219),
                     (char)('쾮' ^ '쿁'),
                     (char)(32468 ^ 32416),
                     (char)(23730 ^ 23698),
                     (char)('褯' ^ '襍'),
                     (char)(21614 ^ 21515),
                     (char)('\ue150' ^ '\ue170'),
                     (char)(24042 ^ 23940),
                     (char)('엣' ^ '얖'),
                     (char)('蟥' ^ '螉'),
                     (char)(4445 ^ 4401)
                  }
               )
            );
         } else {
            this.chartId = var1;
         }
      }

      public Metrics.JsonObjectBuilder.JsonObject getRequestJsonObject(BiConsumer<String, Throwable> var1, boolean var2) {
         return this._native_api_9(var1, var2);
      }

      protected abstract Metrics.JsonObjectBuilder.JsonObject getChartData() throws Exception;

      private static void _sec_807604() {
      }

      static {
         _native_clinit_10();
      }

      private static String _str_288f11(int var0, int var1) {
         String var2 = _c_5a894e[var0];
         switch (var2 != null ? 1603122679 : -106155477) {
            case -106155477:
               byte[] var3 = _b_be80e7[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  -81,
                  64,
                  -48,
                  71,
                  84,
                  25,
                  -41,
                  72,
                  47,
                  89,
                  -19,
                  -125,
                  90,
                  105,
                  104,
                  68,
                  119,
                  -21,
                  -30,
                  127,
                  109,
                  -100,
                  -14,
                  -16,
                  121,
                  11,
                  -16,
                  78,
                  -56,
                  -106,
                  70,
                  67
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? -408123325 : -292428910) {
                     case -408123325:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (1286904489) {
                           case 1286904489:
                              continue;
                           default:
                              throw null;
                        }
                     case -292428910:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_5a894e[var0] = var7;
                        return var7;
                     default:
                        throw null;
                  }
               }
            case 1603122679:
               return var2;
            default:
               throw null;
         }
      }

      private static void _str_chunk_0() {
         _b_be80e7[0] = new byte[]{-36, -82, 116, 50, 100, -30, 120, 49, 19, -20, 68, -9, 115, -106};
         _b_be80e7[1] = new byte[]{6, -76, 80, -96, -27, -23, 3, -81, -122, -72, 124, 106, -17, -107, -24, -77, -112, 24, 119, -104, -58, 124, 116, 27};
         _b_be80e7[2] = new byte[]{-109, -3, 12, 30, 43, -74, 29, 19, 78};
         _b_be80e7[3] = new byte[]{-47, -95, -47, -24, 101, -11, -43};
         _b_be80e7[4] = new byte[]{-80, -60, -83, 78, 95};
         _b_be80e7[5] = new byte[]{8, 41, 115, 40, -13, 113};
      }

      private Metrics.JsonObjectBuilder.JsonObject _native_api_9(BiConsumer<String, Throwable> var1, boolean var2) {
         if ((8237 * 8238 & 1) != 0) {
            throw null;
         } else {
            Metrics.JsonObjectBuilder var3 = new Metrics.JsonObjectBuilder();
            _jvm_bridge_11(
               var3,
               new String(
                  new char[]{
                     (char)(30864 ^ 30963),
                     (char)('躯' ^ '軇'),
                     (char)(32035 ^ 32066),
                     (char)('\ud890' ^ '\ud8e2'),
                     (char)('괱' ^ '굅'),
                     (char)('ꤍ' ^ 'ꥄ'),
                     (char)(16742 ^ 16642)
                  }
               ),
               this.chartId
            );

            try {
               Metrics.JsonObjectBuilder.JsonObject var4 = _jvm_bridge_12(this);
               if (var4 == null) {
                  return null;
               }

               _jvm_bridge_13(var3, new String(new char[]{(char)('\uab6e' ^ 'ꬊ'), (char)('뛼' ^ '뚝'), (char)('辢' ^ '迖'), (char)('꒮' ^ '\ua4cf')}), var4);
            } catch (Throwable var6) {
               if (var2) {
                  String var5 = this.chartId;
                  var1.accept(
                     new String(
                           new char[]{
                              (char)(31363 ^ 31429),
                              (char)('\uecf4' ^ '\uec95'),
                              (char)('\ue751' ^ '\ue738'),
                              (char)(32302 ^ 32322),
                              (char)('茖' ^ '荳'),
                              (char)(12638 ^ 12602),
                              (char)(32685 ^ 32653),
                              (char)(28789 ^ 28673),
                              (char)('ꂋ' ^ 'ꃤ'),
                              (char)(5844 ^ 5876),
                              (char)(5989 ^ 5890),
                              (char)(32072 ^ 32045),
                              (char)('ꇓ' ^ 'ꆧ'),
                              (char)(17095 ^ 17127),
                              (char)(30238 ^ 30330),
                              (char)(29436 ^ 29341),
                              (char)('腜' ^ '脨'),
                              (char)('펝' ^ '폼'),
                              (char)(22427 ^ 22459),
                              (char)(20555 ^ 20525),
                              (char)(32629 ^ 32538),
                              (char)('鉜' ^ '鈮'),
                              (char)('鰹' ^ '鰙'),
                              (char)(24674 ^ 24577),
                              (char)('超' ^ '跰'),
                              (char)('鏱' ^ '鎂'),
                              (char)('\ue178' ^ '\ue10c'),
                              (char)(14125 ^ 14146),
                              (char)('썴' ^ '쌙'),
                              (char)('\uda91' ^ '\udab1'),
                              (char)('\udc81' ^ '\udce2'),
                              (char)('푪' ^ '퐂'),
                              (char)(31360 ^ 31457),
                              (char)('\ue50c' ^ '\ue57e'),
                              (char)('챨' ^ '찜'),
                              (char)(8872 ^ 8840),
                              (char)('눡' ^ '뉖'),
                              (char)(19310 ^ 19207),
                              (char)(6201 ^ 6221),
                              (char)('훠' ^ '횈'),
                              (char)(27568 ^ 27536),
                              (char)('銋' ^ '鋢'),
                              (char)(7295 ^ 7195),
                              (char)(30051 ^ 30019)
                           }
                        )
                        + var5,
                     var6
                  );
               }

               return null;
            }

            return _jvm_bridge_14(var3);
         }
      }

      private static void _native_clinit_10() {
         _c_5a894e = new String[6];
         _b_be80e7 = new byte[6][];
         _str_chunk_0();
         _sec_807604();
      }

      private static Metrics.JsonObjectBuilder _jvm_bridge_11(Metrics.JsonObjectBuilder var0, String var1, String var2) {
         return var0.appendField(var1, var2);
      }

      private static Metrics.JsonObjectBuilder.JsonObject _jvm_bridge_12(Metrics.CustomChart var0) {
         return var0.getChartData();
      }

      private static Metrics.JsonObjectBuilder _jvm_bridge_13(Metrics.JsonObjectBuilder var0, String var1, Metrics.JsonObjectBuilder.JsonObject var2) {
         return var0.appendField(var1, var2);
      }

      private static Metrics.JsonObjectBuilder.JsonObject _jvm_bridge_14(Metrics.JsonObjectBuilder var0) {
         return var0.build();
      }
   }

   public static class DrilldownPie extends Metrics.CustomChart {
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
      private final Callable<Map<String, Map<String, Integer>>> callable;
      private static String[] _c_1bcac;
      private static byte[][] _b_b7c96;

      public DrilldownPie(String var1, Callable<Map<String, Map<String, Integer>>> var2) {
         super(var1);
         this.callable = var2;
      }

      @Override
      public Metrics.JsonObjectBuilder.JsonObject getChartData() throws Exception {
         return this._native_api_8();
      }

      private static void _sec_bbf11a() {
      }

      static {
         _native_clinit_9();
      }

      private static String _str_446b33(int var0, int var1) {
         String var2 = _c_1bcac[var0];
         switch (var2 != null ? -1087459904 : -2062334763) {
            case -2062334763:
               byte[] var3 = _b_b7c96[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  -122,
                  -25,
                  4,
                  7,
                  -52,
                  -128,
                  -90,
                  17,
                  -50,
                  -59,
                  15,
                  93,
                  1,
                  48,
                  95,
                  -102,
                  10,
                  105,
                  14,
                  -75,
                  -81,
                  103,
                  -25,
                  -105,
                  28,
                  -5,
                  52,
                  -108,
                  -110,
                  -122,
                  41,
                  101
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? -1559762785 : 2086307356) {
                     case -1559762785:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (554119035) {
                           case 554119035:
                              continue;
                           default:
                              throw null;
                        }
                     case 2086307356:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_1bcac[var0] = var7;
                        return var7;
                     default:
                        throw null;
                  }
               }
            case -1087459904:
               return var2;
            default:
               throw null;
         }
      }

      private static void _str_chunk_0() {
         _b_b7c96[0] = new byte[]{104, 69, -64, 77, 97, 55, 105, 87, 111, 60, -58, 22, -75, -125};
         _b_b7c96[1] = new byte[]{33, 116, -28, -33, 115, 23, 18, -55, 105, 67, -2, -117, -70, -85, -65, 82, -29, -3, -5, 109, 10, -32, 1, 67};
         _b_b7c96[2] = new byte[]{-21, -65, -72, 97, -30, -54, 12, 117, -2};
         _b_b7c96[3] = new byte[]{-85, -12, 102, -105, -82, -98, -57};
         _b_b7c96[4] = new byte[]{-69, 59, 25, 49, -27};
         _b_b7c96[5] = new byte[]{-1, 2, -57, 87, -75, 100};
      }

      private Metrics.JsonObjectBuilder.JsonObject _native_api_8() {
         switch ((2073 * 2074 & 1) != 0 ? 1724906356 : 313582319) {
            case 313582319:
               Metrics.JsonObjectBuilder var1 = new Metrics.JsonObjectBuilder();
               Map var2 = this.callable.call();
               switch (var2 != null ? -1484476726 : 1632901974) {
                  case -1484476726:
                     switch (!var2.isEmpty() ? 996706582 : -690726157) {
                        case -690726157:
                           break;
                        case 996706582:
                           int var3 = -4292353 ^ -4292354;
                           Iterator var4 = var2.entrySet().iterator();

                           label78:
                           while (true) {
                              switch (var4.hasNext() ? 1207829729 : 152687136) {
                                 case 152687136:
                                    return switch (var3 != 0 ? 770940187 : -607625232) {
                                       case -607625232 -> _jvm_bridge_15(
                                       _jvm_bridge_14(
                                          new Metrics.JsonObjectBuilder(),
                                          new String(
                                             new char[]{
                                                (char)('ꤗ' ^ 'ꥡ'),
                                                (char)('\uee22' ^ '\uee43'),
                                                (char)('\uedd1' ^ '\uedbd'),
                                                (char)('\udabb' ^ '\udace'),
                                                (char)('\ud85a' ^ '\ud83f'),
                                                (char)(30999 ^ 31076)
                                             }
                                          ),
                                          _jvm_bridge_13(var1)
                                       )
                                    );
                                       case 770940187 -> {
                                          yield null;
                                          switch (-2116030319) {
                                             case -2116030319:
                                             default:
                                                throw null;
                                          }
                                       }
                                       default -> throw null;
                                    };
                                 case 1207829729:
                                    Entry var5 = (Entry)var4.next();
                                    Metrics.JsonObjectBuilder var6 = new Metrics.JsonObjectBuilder();
                                    int var7 = -176307475 + 176307476;
                                    Iterator var8 = ((Map)var2.get(var5.getKey())).entrySet().iterator();

                                    while (true) {
                                       switch (var8.hasNext() ? -1793803863 : -151234283) {
                                          case -1793803863:
                                             Entry var9 = (Entry)var8.next();
                                             _jvm_bridge_10(var6, (String)var9.getKey(), (Integer)var9.getValue());
                                             var7 = (250184390 ^ -250184390) + ((250184390 & -250184390) << 1);
                                             switch (1579474248) {
                                                case 1579474248:
                                                   continue;
                                                default:
                                                   throw null;
                                             }
                                          case -151234283:
                                             switch (var7 == 0 ? -1712416166 : -442145626) {
                                                case -1712416166:
                                                   var3 = (236020113 ^ -236020113) + ((236020113 & -236020113) << 1);
                                                   _jvm_bridge_12(var1, (String)var5.getKey(), _jvm_bridge_11(var6));
                                                case -442145626:
                                                   switch (-1196884325) {
                                                      case -1196884325:
                                                         continue label78;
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
                        default:
                           throw null;
                     }
                  case 1632901974:
                     return null;
                  default:
                     throw null;
               }
            case 1724906356:
               throw null;
            default:
               throw null;
         }
      }

      private static void _native_clinit_9() {
         _c_1bcac = new String[6];
         _b_b7c96 = new byte[6][];
         _str_chunk_0();
         _sec_bbf11a();
      }

      private static Metrics.JsonObjectBuilder _jvm_bridge_10(Metrics.JsonObjectBuilder var0, String var1, int var2) {
         return var0.appendField(var1, var2);
      }

      private static Metrics.JsonObjectBuilder.JsonObject _jvm_bridge_11(Metrics.JsonObjectBuilder var0) {
         return var0.build();
      }

      private static Metrics.JsonObjectBuilder _jvm_bridge_12(Metrics.JsonObjectBuilder var0, String var1, Metrics.JsonObjectBuilder.JsonObject var2) {
         return var0.appendField(var1, var2);
      }

      private static Metrics.JsonObjectBuilder.JsonObject _jvm_bridge_13(Metrics.JsonObjectBuilder var0) {
         return var0.build();
      }

      private static Metrics.JsonObjectBuilder _jvm_bridge_14(Metrics.JsonObjectBuilder var0, String var1, Metrics.JsonObjectBuilder.JsonObject var2) {
         return var0.appendField(var1, var2);
      }

      private static Metrics.JsonObjectBuilder.JsonObject _jvm_bridge_15(Metrics.JsonObjectBuilder var0) {
         return var0.build();
      }
   }

   public static class JsonObjectBuilder {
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
      private StringBuilder builder = new StringBuilder();
      private boolean hasAtLeastOneField = false;
      private static String[] _c_878ae0;
      private static byte[][] _b_bc9946;

      public JsonObjectBuilder() {
         this.builder.append(new String(new char[]{(char)(20525 ^ 20566)}));
      }

      public Metrics.JsonObjectBuilder appendNull(String var1) {
         return this._native_api_16(var1);
      }

      public Metrics.JsonObjectBuilder appendField(String var1, String var2) {
         return this._native_api_17(var1, var2);
      }

      public Metrics.JsonObjectBuilder appendField(String var1, int var2) {
         return this._native_api_18(var1, var2);
      }

      public Metrics.JsonObjectBuilder appendField(String var1, Metrics.JsonObjectBuilder.JsonObject var2) {
         return this._native_api_19(var1, var2);
      }

      public Metrics.JsonObjectBuilder appendField(String var1, String[] var2) {
         return this._native_api_20(var1, var2);
      }

      public Metrics.JsonObjectBuilder appendField(String var1, int[] var2) {
         return this._native_api_21(var1, var2);
      }

      public Metrics.JsonObjectBuilder appendField(String var1, Metrics.JsonObjectBuilder.JsonObject[] var2) {
         return this._native_api_22(var1, var2);
      }

      private void appendFieldUnescaped(String var1, String var2) {
         this._native_api_23(var1, var2);
      }

      public Metrics.JsonObjectBuilder.JsonObject build() {
         return this._native_api_24();
      }

      private static String escape(String var0) {
         return _native_api_25(var0);
      }

      private static Function _lambda_bridge_12() {
         return _jvm_bridge_27();
      }

      private static IntFunction _lambda_bridge_13() {
         return _jvm_bridge_28();
      }

      private static Function _lambda_bridge_14() {
         return _jvm_bridge_29();
      }

      private static void _sec_b9e9f3() {
      }

      static {
         _native_clinit_30();
      }

      private static String _str_bc7c0f(int var0, int var1) {
         String var2 = _c_878ae0[var0];
         switch (var2 != null ? -1850856742 : 173891394) {
            case -1850856742:
               return var2;
            case 173891394:
               byte[] var3 = _b_bc9946[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  57,
                  -3,
                  19,
                  -119,
                  -11,
                  -30,
                  84,
                  -105,
                  75,
                  124,
                  10,
                  125,
                  -59,
                  -38,
                  -53,
                  11,
                  -57,
                  -24,
                  -71,
                  -13,
                  111,
                  -85,
                  111,
                  34,
                  42,
                  20,
                  35,
                  63,
                  -21,
                  71,
                  -117,
                  -40
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? -1900493797 : -1809841646) {
                     case -1900493797:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (-212314974) {
                           case -212314974:
                              continue;
                           default:
                              throw null;
                        }
                     case -1809841646:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_878ae0[var0] = var7;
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
         _b_bc9946[0] = new byte[]{-42};
         _b_bc9946[1] = new byte[]{-102};
         _b_bc9946[2] = new byte[]{89, -63};
         _b_bc9946[3] = new byte[]{-48, 90, 112, 75, 95, 80, 60, 89, -19, -128, 100, -66, 118, 108};
         _b_bc9946[4] = new byte[]{83, -59, -25, -27, -121, -34, -12, -5, 33, 81, -17, 31, -77, -22, 63, 119, -29, -41, 88, -97, 7, -121, -99, 66};
         _b_bc9946[5] = new byte[]{-26, 87, -42, -106, 105, 90, -121, -118, -55};
         _b_bc9946[6] = new byte[]{72, 65, -104, 36, -53, 83, -36};
         _b_bc9946[7] = new byte[]{-109, 74, 86, -58, 75};
         _b_bc9946[8] = new byte[]{75, -108, 125, 109, -121, -118};
      }

      private Metrics.JsonObjectBuilder _native_api_16(String var1) {
         switch ((3769 * 3770 & 1) != 0 ? 76677799 : -156357591) {
            case -156357591:
               _jvm_bridge_31(this, var1, new String(new char[]{(char)('뿰' ^ '뾞'), (char)(15294 ^ 15307), (char)(16154 ^ 16246), (char)(13770 ^ 13734)}));
               return this;
            case 76677799:
               throw null;
            default:
               throw null;
         }
      }

      private Metrics.JsonObjectBuilder _native_api_17(String var1, String var2) {
         switch ((3958 * 3959 & 1) != 0 ? -439784507 : -1226654234) {
            case -1226654234:
               switch (var2 == null ? 1105836312 : 1351179479) {
                  case 1105836312:
                     throw new IllegalArgumentException(
                        new String(
                           new char[]{
                              (char)(13118 ^ 13172),
                              (char)(6830 ^ 6909),
                              (char)(16079 ^ 16000),
                              (char)(16949 ^ 17019),
                              (char)(17558 ^ 17590),
                              (char)(30422 ^ 30368),
                              (char)(10352 ^ 10257),
                              (char)('셡' ^ '섍'),
                              (char)('굥' ^ '괐'),
                              (char)(6574 ^ 6603),
                              (char)(31946 ^ 31978),
                              (char)('账' ^ '赋'),
                              (char)('辛' ^ '迮'),
                              (char)(27484 ^ 27439),
                              (char)(12756 ^ 12704),
                              (char)('鎌' ^ '鎬'),
                              (char)('\uef3d' ^ '\uef53'),
                              (char)(24599 ^ 24696),
                              (char)('\ue2c9' ^ '\ue2bd'),
                              (char)(30016 ^ 30048),
                              (char)('끍' ^ '뀯'),
                              (char)(20269 ^ 20296),
                              (char)('ꇠ' ^ 'ꇀ'),
                              (char)('틒' ^ '튼'),
                              (char)('긞' ^ '깫'),
                              (char)(30019 ^ 29999),
                              (char)(27804 ^ 27888)
                           }
                        )
                     );
                  case 1351179479:
                     String var3 = _jvm_bridge_32(var2);
                     _jvm_bridge_33(this, var1, new String(new char[]{(char)('삸' ^ '삚')}) + var3 + new String(new char[]{(char)('聮' ^ '职')}));
                     return this;
                  default:
                     throw null;
               }
            case -439784507:
               throw null;
            default:
               throw null;
         }
      }

      private Metrics.JsonObjectBuilder _native_api_18(String var1, int var2) {
         switch ((7755 * 7756 & 1) != 0 ? -807423844 : -315418746) {
            case -807423844:
               throw null;
            case -315418746:
               _jvm_bridge_34(this, var1, String.valueOf(var2));
               return this;
            default:
               throw null;
         }
      }

      private Metrics.JsonObjectBuilder _native_api_19(String var1, Metrics.JsonObjectBuilder.JsonObject var2) {
         switch ((3504 * 3505 & 1) != 0 ? -1958029189 : 1072313506) {
            case -1958029189:
               throw null;
            case 1072313506:
               switch (var2 == null ? 1231140337 : -315380840) {
                  case -315380840:
                     _jvm_bridge_36(this, var1, _jvm_bridge_35(var2));
                     return this;
                  case 1231140337:
                     throw new IllegalArgumentException(
                        new String(
                           new char[]{
                              (char)('褰' ^ '襺'),
                              (char)(5421 ^ 5502),
                              (char)('ꢳ' ^ '꣼'),
                              (char)('\uef3b' ^ '\uef75'),
                              (char)('\udd03' ^ '\udd23'),
                              (char)(30973 ^ 30866),
                              (char)(27744 ^ 27650),
                              (char)('팎' ^ '퍤'),
                              (char)('ꏭ' ^ 'ꎈ'),
                              (char)(22385 ^ 22290),
                              (char)('騍' ^ '驹'),
                              (char)('ꓵ' ^ 'ꓕ'),
                              (char)('켄' ^ '콩'),
                              (char)(28533 ^ 28416),
                              (char)('븣' ^ '빐'),
                              (char)('ꯍ' ^ 'ꮹ'),
                              (char)(23664 ^ 23632),
                              (char)(21500 ^ 21394),
                              (char)(13963 ^ 14052),
                              (char)(17108 ^ 17056),
                              (char)(8619 ^ 8587),
                              (char)(13997 ^ 14031),
                              (char)(23668 ^ 23569),
                              (char)(11987 ^ 12019),
                              (char)('윈' ^ '읦'),
                              (char)('\udd0a' ^ '\udd7f'),
                              (char)(31396 ^ 31432),
                              (char)('ꯆ' ^ 'ꮪ')
                           }
                        )
                     );
                  default:
                     throw null;
               }
            default:
               throw null;
         }
      }

      private Metrics.JsonObjectBuilder _native_api_20(String var1, String[] var2) {
         switch ((1868 * 1869 & 1) != 0 ? -1723874646 : -888077878) {
            case -1723874646:
               throw null;
            case -888077878:
               switch (var2 == null ? -301231156 : -1428100509) {
                  case -1428100509:
                     String var3 = Arrays.stream(var2)
                        .<CharSequence>map(_jvm_bridge_37())
                        .collect(Collectors.joining(new String(new char[]{(char)(26006 ^ 26042)})));
                     _jvm_bridge_38(this, var1, new String(new char[]{(char)(4720 ^ 4651)}) + var3 + new String(new char[]{(char)('\uec40' ^ '\uec1d')}));
                     return this;
                  case -301231156:
                     throw new IllegalArgumentException(
                        new String(
                           new char[]{
                              (char)('蓊' ^ '蒀'),
                              (char)(22507 ^ 22456),
                              (char)(27710 ^ 27761),
                              (char)(25669 ^ 25611),
                              (char)(25308 ^ 25340),
                              (char)(32325 ^ 32307),
                              (char)(21466 ^ 21435),
                              (char)('\ueb31' ^ '\ueb5d'),
                              (char)(27356 ^ 27305),
                              (char)(7585 ^ 7620),
                              (char)('윣' ^ '읐'),
                              (char)('뮾' ^ '뮞'),
                              (char)(4613 ^ 4712),
                              (char)(31672 ^ 31693),
                              (char)('\udd52' ^ '\udd21'),
                              (char)('꼓' ^ '꽧'),
                              (char)(13669 ^ 13637),
                              (char)('\uee35' ^ '\uee5b'),
                              (char)(17217 ^ 17198),
                              (char)('뢫' ^ '룟'),
                              (char)(16517 ^ 16549),
                              (char)('ꇗ' ^ 'ꆵ'),
                              (char)(11383 ^ 11282),
                              (char)('\ude76' ^ '\ude56'),
                              (char)('ꄴ' ^ 'ꅚ'),
                              (char)('꒼' ^ '\ua4c9'),
                              (char)(18391 ^ 18363),
                              (char)('젳' ^ '졟')
                           }
                        )
                     );
                  default:
                     throw null;
               }
            default:
               throw null;
         }
      }

      private Metrics.JsonObjectBuilder _native_api_21(String var1, int[] var2) {
         switch ((3232 * 3233 & 1) != 0 ? -1117642969 : 1753355129) {
            case -1117642969:
               throw null;
            case 1753355129:
               switch (var2 == null ? 608150220 : 48231446) {
                  case 48231446:
                     String var3 = Arrays.stream(var2)
                        .<CharSequence>mapToObj(_jvm_bridge_39())
                        .collect(Collectors.joining(new String(new char[]{(char)(20936 ^ 20964)})));
                     _jvm_bridge_40(this, var1, new String(new char[]{(char)(10503 ^ 10588)}) + var3 + new String(new char[]{(char)(22771 ^ 22702)}));
                     return this;
                  case 608150220:
                     throw new IllegalArgumentException(
                        new String(
                           new char[]{
                              (char)('ꔍ' ^ 'ꕇ'),
                              (char)(18200 ^ 18251),
                              (char)(10191 ^ 10112),
                              (char)('ꋳ' ^ 'ꊽ'),
                              (char)('짾' ^ '짞'),
                              (char)('넗' ^ '녡'),
                              (char)(6059 ^ 6090),
                              (char)('췐' ^ '춼'),
                              (char)('ꯙ' ^ 'ꮬ'),
                              (char)(20226 ^ 20327),
                              (char)(26973 ^ 26926),
                              (char)(12945 ^ 12977),
                              (char)(17707 ^ 17734),
                              (char)('艞' ^ '舫'),
                              (char)(22479 ^ 22460),
                              (char)(9378 ^ 9430),
                              (char)('픰' ^ '픐'),
                              (char)('곐' ^ '겾'),
                              (char)(7134 ^ 7089),
                              (char)(29835 ^ 29951),
                              (char)(21088 ^ 21056),
                              (char)('\uefdd' ^ '\uefbf'),
                              (char)(11230 ^ 11195),
                              (char)('\ued3f' ^ '\ued1f'),
                              (char)('뻶' ^ '뺘'),
                              (char)(29749 ^ 29760),
                              (char)('첁' ^ '쳭'),
                              (char)(5647 ^ 5731)
                           }
                        )
                     );
                  default:
                     throw null;
               }
            default:
               throw null;
         }
      }

      private Metrics.JsonObjectBuilder _native_api_22(String var1, Metrics.JsonObjectBuilder.JsonObject[] var2) {
         switch ((9923 * 9924 & 1) != 0 ? 320404054 : 1064249066) {
            case 320404054:
               throw null;
            case 1064249066:
               switch (var2 == null ? 1570144047 : -1351775542) {
                  case -1351775542:
                     String var3 = Arrays.stream(var2)
                        .<CharSequence>map(_jvm_bridge_41())
                        .collect(Collectors.joining(new String(new char[]{(char)(14149 ^ 14185)})));
                     _jvm_bridge_42(this, var1, new String(new char[]{(char)(21409 ^ 21498)}) + var3 + new String(new char[]{(char)(32305 ^ 32364)}));
                     return this;
                  case 1570144047:
                     throw new IllegalArgumentException(
                        new String(
                           new char[]{
                              (char)(32405 ^ 32479),
                              (char)(30952 ^ 30907),
                              (char)(25492 ^ 25563),
                              (char)('鞃' ^ '韍'),
                              (char)(19195 ^ 19163),
                              (char)(32702 ^ 32712),
                              (char)('郘' ^ '邹'),
                              (char)('\udb5f' ^ '\udb33'),
                              (char)(10803 ^ 10822),
                              (char)('耟' ^ '聺'),
                              (char)(26233 ^ 26122),
                              (char)('콳' ^ '콓'),
                              (char)(26635 ^ 26726),
                              (char)(12172 ^ 12281),
                              (char)(7613 ^ 7630),
                              (char)('解' ^ '覗'),
                              (char)('镊' ^ '镪'),
                              (char)(23363 ^ 23341),
                              (char)(31765 ^ 31866),
                              (char)(6897 ^ 6789),
                              (char)('赶' ^ '赖'),
                              (char)('뤏' ^ '륭'),
                              (char)(6670 ^ 6763),
                              (char)('蠢' ^ '蠂'),
                              (char)(16633 ^ 16535),
                              (char)(19181 ^ 19096),
                              (char)(7164 ^ 7056),
                              (char)(23751 ^ 23723)
                           }
                        )
                     );
                  default:
                     throw null;
               }
            default:
               throw null;
         }
      }

      private void _native_api_23(String var1, String var2) {
         switch ((3443 * 3444 & 1) != 0 ? -1368743893 : -485725167) {
            case -1368743893:
               throw null;
            case -485725167:
               switch (this.builder == null ? 1586291235 : -284840454) {
                  case -284840454:
                     switch (var1 == null ? 1086076611 : 1170368603) {
                        case 1086076611:
                           throw new IllegalArgumentException(
                              new String(
                                 new char[]{
                                    (char)(5538 ^ 5608),
                                    (char)(28364 ^ 28319),
                                    (char)('콩' ^ '켦'),
                                    (char)(9564 ^ 9490),
                                    (char)('镪' ^ '镊'),
                                    (char)(28082 ^ 28121),
                                    (char)('\ue515' ^ '\ue570'),
                                    (char)('놿' ^ '뇆'),
                                    (char)(14694 ^ 14662),
                                    (char)(18485 ^ 18520),
                                    (char)('肍' ^ '胸'),
                                    (char)(20949 ^ 20902),
                                    (char)('魐' ^ '鬤'),
                                    (char)(15638 ^ 15670),
                                    (char)(7488 ^ 7470),
                                    (char)('춬' ^ '췃'),
                                    (char)('襻' ^ '褏'),
                                    (char)('鵹' ^ '鵙'),
                                    (char)('ꯋ' ^ 'ꮩ'),
                                    (char)(22981 ^ 22944),
                                    (char)('衰' ^ '衐'),
                                    (char)(9055 ^ 9009),
                                    (char)(19969 ^ 20084),
                                    (char)('隑' ^ '雽'),
                                    (char)(19491 ^ 19535)
                                 }
                              )
                           );
                        case 1170368603:
                           switch (this.hasAtLeastOneField ? -898499122 : 794899721) {
                              case -898499122:
                                 this.builder.append(_str_bc7c0f(0, 2107792323));
                              case 794899721:
                                 this.builder.append(_str_bc7c0f(1, -476756095)).append(_jvm_bridge_43(var1)).append(_str_bc7c0f(2, 1103955522)).append(var2);
                                 this.hasAtLeastOneField = (((63809358 ^ -63809357) + ((63809358 & -63809357) << 1)) != 0);
                                 return;
                              default:
                                 throw null;
                           }
                        default:
                           throw null;
                     }
                  case 1586291235:
                     throw new IllegalStateException(
                        new String(
                           new char[]{
                              (char)(18424 ^ 18354),
                              (char)(24229 ^ 24310),
                              (char)(21139 ^ 21212),
                              (char)('袠' ^ '裮'),
                              (char)('맸' ^ '맘'),
                              (char)(8804 ^ 8716),
                              (char)('퇠' ^ '톁'),
                              (char)('隝' ^ '雮'),
                              (char)('鵭' ^ '鵍'),
                              (char)('\ude67' ^ '\ude06'),
                              (char)(4959 ^ 4915),
                              (char)(6104 ^ 6058),
                              (char)(19868 ^ 19961),
                              (char)('锕' ^ '镴'),
                              (char)('힋' ^ 'ퟯ'),
                              (char)(23040 ^ 23161),
                              (char)('쓂' ^ '쓢'),
                              (char)(20511 ^ 20605),
                              (char)(26597 ^ 26496),
                              (char)(5265 ^ 5364),
                              (char)(14019 ^ 13997),
                              (char)(7581 ^ 7613),
                              (char)(15346 ^ 15248),
                              (char)('졈' ^ '젽'),
                              (char)('꿟' ^ '꾶'),
                              (char)(12307 ^ 12415),
                              (char)('ꜫ' ^ 'ꝟ')
                           }
                        )
                     );
                  default:
                     throw null;
               }
            default:
               throw null;
         }
      }

      private Metrics.JsonObjectBuilder.JsonObject _native_api_24() {
         switch ((6345 * 6346 & 1) != 0 ? 138431434 : 735586749) {
            case 138431434:
               throw null;
            case 735586749:
               switch (this.builder == null ? -1032292520 : -1744724937) {
                  case -1744724937:
                     Metrics.JsonObjectBuilder.JsonObject var1 = new Metrics.JsonObjectBuilder.JsonObject(
                        this.builder.append(new String(new char[]{(char)('퀕' ^ '큨')})).toString()
                     );
                     this.builder = null;
                     return var1;
                  case -1032292520:
                     throw new IllegalStateException(
                        new String(
                           new char[]{
                              (char)(6520 ^ 6450),
                              (char)('괦' ^ '굵'),
                              (char)(11027 ^ 11100),
                              (char)('캖' ^ '컘'),
                              (char)('뒍' ^ '뒭'),
                              (char)(30843 ^ 30739),
                              (char)(7043 ^ 7138),
                              (char)(17680 ^ 17763),
                              (char)('끤' ^ '끄'),
                              (char)('\ue46d' ^ '\ue40c'),
                              (char)('싘' ^ '슴'),
                              (char)(15286 ^ 15300),
                              (char)('邾' ^ '郛'),
                              (char)(28104 ^ 28073),
                              (char)('퉬' ^ '툈'),
                              (char)(27936 ^ 27993),
                              (char)('臲' ^ '臒'),
                              (char)('뜑' ^ '띳'),
                              (char)(22161 ^ 22260),
                              (char)('ꮒ' ^ '꯷'),
                              (char)('鏡' ^ '鎏'),
                              (char)('\ud9f6' ^ '\ud9d6'),
                              (char)(23364 ^ 23334),
                              (char)('쥛' ^ '줮'),
                              (char)('싸' ^ '슑'),
                              (char)('뺕' ^ '뻹'),
                              (char)(24930 ^ 24854)
                           }
                        )
                     );
                  default:
                     throw null;
               }
            default:
               throw null;
         }
      }

      private static String _native_api_25(String var0) {
         switch ((1379 * 1380 & 1) != 0 ? 1519242443 : 1110202497) {
            case 1110202497:
               StringBuilder var1 = new StringBuilder();
               int var2 = -256548533 + 256548533;

               while (true) {
                  switch (var2 < var0.length() ? -49921507 : -2014644395) {
                     case -2014644395:
                        return var1.toString();
                     case -49921507:
                        char var3 = var0.charAt(var2);
                        label73:
                        switch (var3 == (1593110574 ^ 1593110540) ? 2031341205 : -700754859) {
                           case -700754859:
                              switch (var3 == (92456943 ^ -92456851) + ((92456943 & -92456851) << 1) ? 916319776 : 1327422749) {
                                 case 916319776:
                                    var1.append(new String(new char[]{(char)(30061 ^ 30001), (char)(17926 ^ 18010)}));
                                    switch (1880841259) {
                                       case 1880841259:
                                          break label73;
                                       default:
                                          throw null;
                                    }
                                 case 1327422749:
                                    switch (var3 <= -76376334 + 76376349 ? -266733201 : 1826220186) {
                                       case -266733201:
                                          var1.append(
                                                new String(
                                                   new char[]{
                                                      (char)('츺' ^ '칦'), (char)('ꦱ' ^ '꧄'), (char)('씍' ^ '씽'), (char)(29370 ^ 29322), (char)('씩' ^ '씙')
                                                   }
                                                )
                                             )
                                             .append(Integer.toHexString(var3));
                                          switch (-477696734) {
                                             case -477696734:
                                                break label73;
                                             default:
                                                throw null;
                                          }
                                       case 1826220186:
                                          switch (var3 <= (2029165126 ^ 2029165145) ? 1023864902 : 1861365634) {
                                             case 1023864902:
                                                var1.append(
                                                      new String(new char[]{(char)('풑' ^ '퓍'), (char)('쓐' ^ '쒥'), (char)(19305 ^ 19289), (char)(5186 ^ 5234)})
                                                   )
                                                   .append(Integer.toHexString(var3));
                                                switch (-510622308) {
                                                   case -510622308:
                                                      break label73;
                                                   default:
                                                      throw null;
                                                }
                                             case 1861365634:
                                                var1.append(var3);
                                                break label73;
                                             default:
                                                throw null;
                                          }
                                       default:
                                          throw null;
                                    }
                                 default:
                                    throw null;
                              }
                           case 2031341205:
                              var1.append(new String(new char[]{(char)(31232 ^ 31324), (char)(23061 ^ 23095)}));
                              switch (-1302491812) {
                                 case -1302491812:
                                    break label73;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }

                        var2++;
                        switch (1053629226) {
                           case 1053629226:
                              continue;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               }
            case 1519242443:
               throw null;
            default:
               throw null;
         }
      }

      private static String _native_api_26(String var0) {
         switch ((5337 * 5338 & 1) != 0 ? 1473269042 : -1251835504) {
            case -1251835504:
               String var1 = _jvm_bridge_44(var0);
               return new String(new char[]{(char)(4196 ^ 4166)}) + var1 + new String(new char[]{(char)(16532 ^ 16566)});
            case 1473269042:
               throw null;
            default:
               throw null;
         }
      }

      private static Function _jvm_bridge_27() {
         return var0 -> _native_api_26(var0);
      }

      private static IntFunction _jvm_bridge_28() {
         return String::valueOf;
      }

      private static Function _jvm_bridge_29() {
         return Metrics.JsonObjectBuilder.JsonObject::toString;
      }

      private static void _native_clinit_30() {
         _c_878ae0 = new String[9];
         _b_bc9946 = new byte[9][];
         _str_chunk_0();
         _sec_b9e9f3();
      }

      private static void _jvm_bridge_31(Metrics.JsonObjectBuilder var0, String var1, String var2) {
         var0.appendFieldUnescaped(var1, var2);
      }

      private static String _jvm_bridge_32(String var0) {
         return escape(var0);
      }

      private static void _jvm_bridge_33(Metrics.JsonObjectBuilder var0, String var1, String var2) {
         var0.appendFieldUnescaped(var1, var2);
      }

      private static void _jvm_bridge_34(Metrics.JsonObjectBuilder var0, String var1, String var2) {
         var0.appendFieldUnescaped(var1, var2);
      }

      private static String _jvm_bridge_35(Metrics.JsonObjectBuilder.JsonObject var0) {
         return var0.toString();
      }

      private static void _jvm_bridge_36(Metrics.JsonObjectBuilder var0, String var1, String var2) {
         var0.appendFieldUnescaped(var1, var2);
      }

      private static Function _jvm_bridge_37() {
         return _lambda_bridge_12();
      }

      private static void _jvm_bridge_38(Metrics.JsonObjectBuilder var0, String var1, String var2) {
         var0.appendFieldUnescaped(var1, var2);
      }

      private static IntFunction _jvm_bridge_39() {
         return _lambda_bridge_13();
      }

      private static void _jvm_bridge_40(Metrics.JsonObjectBuilder var0, String var1, String var2) {
         var0.appendFieldUnescaped(var1, var2);
      }

      private static Function _jvm_bridge_41() {
         return _lambda_bridge_14();
      }

      private static void _jvm_bridge_42(Metrics.JsonObjectBuilder var0, String var1, String var2) {
         var0.appendFieldUnescaped(var1, var2);
      }

      private static String _jvm_bridge_43(String var0) {
         return escape(var0);
      }

      private static String _jvm_bridge_44(String var0) {
         return escape(var0);
      }

      public static class JsonObject {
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
         private final String value;
         private static String[] _c_fad9ec;
         private static byte[][] _b_34e999;

         private JsonObject(String var1) {
            this.value = var1;
         }

         @Override
         public String toString() {
            return this._native_api_6();
         }

         private static void _sec_a7286() {
         }

         static {
            _native_clinit_7();
         }

         private static String _str_f5c81a(int var0, int var1) {
            String var2 = _c_fad9ec[var0];
            switch (var2 != null ? 1374577026 : -863454103) {
               case -863454103:
                  byte[] var3 = _b_34e999[var0];
                  byte[] var4 = new byte[var3.length];
                  byte[] var5 = new byte[]{
                     48,
                     -65,
                     -37,
                     20,
                     28,
                     106,
                     30,
                     -113,
                     -6,
                     49,
                     83,
                     57,
                     -63,
                     119,
                     -42,
                     -26,
                     -117,
                     50,
                     97,
                     -44,
                     9,
                     -105,
                     82,
                     -68,
                     1,
                     50,
                     3,
                     -16,
                     -32,
                     7,
                     31,
                     120
                  };
                  int var6 = 0;

                  while (true) {
                     switch (var6 < var3.length ? 1157693341 : 972152044) {
                        case 972152044:
                           String var7 = new String(var4, StandardCharsets.UTF_8);
                           _c_fad9ec[var0] = var7;
                           return var7;
                        case 1157693341:
                           var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                           var6++;
                           switch (-2136432366) {
                              case -2136432366:
                                 continue;
                              default:
                                 throw null;
                           }
                        default:
                           throw null;
                     }
                  }
               case 1374577026:
                  return var2;
               default:
                  throw null;
            }
         }

         private static void _str_chunk_0() {
            _b_34e999[0] = new byte[]{127, 110, -59, 29, 16, -82, 11, -118, -6, -69, 64, 49, -44, -73};
            _b_34e999[1] = new byte[]{7, -59, -32, -113, 51, 20, 113, 20, -51, 94, 121, -84, -22, 5, -19, 109, -14, 79, 79, 79, 60, -7, 111, 43};
            _b_34e999[2] = new byte[]{-36, -67, -79, 49, -77, 122, 98, -88, 75};
            _b_34e999[3] = new byte[]{119, -28, 95, -57, 20, 60, -103};
            _b_34e999[4] = new byte[]{-46, 123, 29, 97, -22};
            _b_34e999[5] = new byte[]{-1, -93, -62, 7, -45, 119};
         }

         private String _native_api_6() {
            switch ((8994 * 8995 & 1) != 0 ? 488686317 : -885984438) {
               case -885984438:
                  return this.value;
               case 488686317:
                  throw null;
               default:
                  throw null;
            }
         }

         private static void _native_clinit_7() {
            _c_fad9ec = new String[6];
            _b_34e999 = new byte[6][];
            _str_chunk_0();
            _sec_a7286();
         }
      }
   }

   public static class MetricsBase {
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
      public static final String METRICS_VERSION = "3.1.0";
      private static final String REPORT_URL = "https://bStats.org/api/v2/data/%s";
      private final ScheduledExecutorService scheduler;
      private final String platform;
      private final String serverUuid;
      private final int serviceId;
      private final Consumer<Metrics.JsonObjectBuilder> appendPlatformDataConsumer;
      private final Consumer<Metrics.JsonObjectBuilder> appendServiceDataConsumer;
      private final Consumer<Runnable> submitTaskConsumer;
      private final Supplier<Boolean> checkServiceEnabledSupplier;
      private final BiConsumer<String, Throwable> errorLogger;
      private final Consumer<String> infoLogger;
      private final boolean logErrors;
      private final boolean logSentData;
      private final boolean logResponseStatusText;
      private final Set<Metrics.CustomChart> customCharts = new HashSet<>();
      private final boolean enabled;
      private static String[] _c_7d4455;
      private static byte[][] _b_18bdf;

      public MetricsBase(
         String var1,
         String var2,
         int var3,
         boolean var4,
         Consumer<Metrics.JsonObjectBuilder> var5,
         Consumer<Metrics.JsonObjectBuilder> var6,
         Consumer<Runnable> var7,
         Supplier<Boolean> var8,
         BiConsumer<String, Throwable> var9,
         Consumer<String> var10,
         boolean var11,
         boolean var12,
         boolean var13,
         boolean var14
      ) {
         ScheduledThreadPoolExecutor var15 = new ScheduledThreadPoolExecutor(1, _lambda_bridge_13());
         var15.setExecuteExistingDelayedTasksAfterShutdownPolicy(false);
         this.scheduler = var15;
         this.platform = var1;
         this.serverUuid = var2;
         this.serviceId = var3;
         this.enabled = var4;
         this.appendPlatformDataConsumer = var5;
         this.appendServiceDataConsumer = var6;
         this.submitTaskConsumer = var7;
         this.checkServiceEnabledSupplier = var8;
         this.errorLogger = var9;
         this.infoLogger = var10;
         this.logErrors = var11;
         this.logSentData = var12;
         this.logResponseStatusText = var13;
         if (!var14) {
            this.checkRelocation();
         }

         if (var4) {
            this.startSubmitting();
         }
      }

      public void addCustomChart(Metrics.CustomChart var1) {
         this._native_api_27(var1);
      }

      public void shutdown() {
         this._native_api_28();
      }

      private void startSubmitting() {
         this._native_api_29();
      }

      private void submitData() {
         this._native_api_30();
      }

      private void sendData(Metrics.JsonObjectBuilder.JsonObject var1) throws Exception {
         this._native_api_31(var1);
      }

      private void checkRelocation() {
         this._native_api_32();
      }

      private static byte[] compress(String var0) throws IOException {
         return _native_api_33(var0);
      }

      private static ThreadFactory _lambda_bridge_13() {
         return _jvm_bridge_39();
      }

      private static Runnable _lambda_bridge_14(Metrics.MetricsBase var0) {
         return _jvm_bridge_40(var0);
      }

      private static Function _lambda_bridge_15(Metrics.MetricsBase var0) {
         return _jvm_bridge_41(var0);
      }

      private static Predicate _lambda_bridge_16() {
         return _jvm_bridge_42();
      }

      private static IntFunction _lambda_bridge_17() {
         return _jvm_bridge_43();
      }

      private static Runnable _lambda_bridge_18(Metrics.MetricsBase var0, Metrics.JsonObjectBuilder.JsonObject var1) {
         switch ((2797 * 2798 & 1) != 0 ? 374834295 : -2109332352) {
            case -2109332352:
               return _jvm_bridge_44(var0, var1);
            case 374834295:
               throw null;
            default:
               throw null;
         }
      }

      private static Runnable _lambda_bridge_19(Metrics.MetricsBase var0) {
         return _jvm_bridge_45(var0);
      }

      private static void _sec_6da332() {
      }

      static {
         _native_clinit_46();
      }

      private static String _str_cc47fd(int var0, int var1) {
         String var2 = _c_7d4455[var0];
         switch (var2 != null ? 519262455 : 1134883772) {
            case 519262455:
               return var2;
            case 1134883772:
               byte[] var3 = _b_18bdf[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  -71,
                  86,
                  39,
                  84,
                  62,
                  -61,
                  -28,
                  22,
                  97,
                  87,
                  -8,
                  -11,
                  -55,
                  118,
                  99,
                  58,
                  126,
                  -103,
                  -125,
                  -56,
                  84,
                  -126,
                  -97,
                  125,
                  -9,
                  -15,
                  -88,
                  1,
                  -53,
                  -118,
                  -102,
                  -81
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? 1131708172 : 959065931) {
                     case 959065931:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_7d4455[var0] = var7;
                        return var7;
                     case 1131708172:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (-1081538975) {
                           case -1081538975:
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
         _b_18bdf[0] = new byte[]{-79, -74, -73, 104, 50, 37, 115, 14, 97, -96, 111, -46, -61, -99};
         _b_18bdf[1] = new byte[]{66, -25, -61, -86, -58};
         _b_18bdf[2] = new byte[]{66, 46, -57, 82, -74, -68, 57, 16, -88, 62, 5, -89, 12, 14, -103, 58, -65, -25, 126, -102, -104, -2, 101, 110, 101, -52};
         _b_18bdf[3] = new byte[]{
            -50,
            103,
            21,
            -80,
            82,
            -68,
            -115,
            -83,
            28,
            65,
            -54,
            0,
            -94,
            64,
            11,
            -63,
            19,
            -69,
            -22,
            61,
            59,
            -82,
            -10,
            -97,
            -38,
            -101,
            -118,
            -12,
            -96,
            -82,
            -13,
            30,
            -43
         };
         _b_18bdf[4] = new byte[]{26, -50, 74, 54};
         _b_18bdf[5] = new byte[]{127, -39, -78, 104, -55, 91};
         _b_18bdf[6] = new byte[]{74, 6, -8, -61, -59, -128, 42, -103, -102, 24, 57, 33, 49, 37, -93, -81};
         _b_18bdf[7] = new byte[]{-35, 94, 33, 39, 124, -57, -8, 98, 41, 94};
         _b_18bdf[8] = new byte[]{38, 65, 16, -104, -89};
         _b_18bdf[9] = new byte[]{-18, 15, 88, -31, 79, -101, -127, -6, 48, 15, -118, 91, -71, 41, 28, -100};
         _b_18bdf[10] = new byte[]{75, 10, -121, 68};
         _b_18bdf[11] = new byte[]{-128, 6, -53, -94, 33, -110, 18, -71, 87, 13, 20, 16, -57, 33};
         _b_18bdf[12] = new byte[]{-9, 12, 50, 4, 86, -104, -21, 31, 56, 27, -13, -76};
         _b_18bdf[13] = new byte[]{26, 72, 113, 96, -27, -17, -80, 53, -7, 78};
         _b_18bdf[14] = new byte[]{-46, -41, -72, -49, 113, 68, 124, -46, 20, -42, 97, 106, -122, -15, -19, -4, 105};
      }

      private static void _str_chunk_1() {
         _b_18bdf[15] = new byte[]{
            73,
            126,
            -19,
            43,
            -67,
            -22,
            33,
            105,
            -93,
            58,
            40,
            -111,
            74,
            89,
            -108,
            69,
            -68,
            -96,
            84,
            -29,
            -106,
            -95,
            95,
            86,
            38,
            -39,
            111,
            111,
            1,
            -79,
            91,
            -64,
            58,
            105,
            -26,
            44,
            -19,
            -31,
            46,
            110,
            -89,
            32,
            124
         };
         _b_18bdf[16] = new byte[]{-117, 117, -58, -104, 26, -32, 95, -55, 84, 107, 2, 59, -8, 82, -109, -12, 70, -84, 117, 14};
         _b_18bdf[17] = new byte[]{-88, 73, 6, -24, 44};
         _b_18bdf[18] = new byte[]{
            40,
            16,
            85,
            100,
            -71,
            -91,
            -62,
            10,
            -9,
            54,
            -116,
            -51,
            89,
            16,
            69,
            8,
            -31,
            -19,
            -10,
            -22,
            -121,
            -1,
            -8,
            95,
            36,
            -118,
            -63,
            36,
            24,
            -3,
            -7,
            -101,
            36,
            99,
            83,
            96,
            -95,
            -71,
            -127,
            38,
            -26,
            39,
            -102,
            -124,
            89,
            12,
            23,
            25,
            -24,
            -17,
            -15,
            -11,
            -34,
            -74
         };
         _b_18bdf[19] = new byte[]{126, 17, -66, -63, -70, -111, 118, -113, -23, 75, 108, 97, 84, 32};
         _b_18bdf[20] = new byte[]{121, -110, -27, 47, -26, 3, 114, 109, -95, -122, 43, -128, 21, -70, -95, 81, -16, 90, 84, -77, -106, 82, 91, 10};
         _b_18bdf[21] = new byte[]{91, -73, 58, -107, -97, 48, -17, -43, -34};
         _b_18bdf[22] = new byte[]{-108, 126, 107, -25, 92, -26, -85};
         _b_18bdf[23] = new byte[]{-8, -126, 92, 77, 107};
         _b_18bdf[24] = new byte[]{-32, -59, -125, -89, 103, 81};
      }

      private void _native_api_27(Metrics.CustomChart var1) {
         switch ((2809 * 2810 & 1) != 0 ? -1717230118 : -203402782) {
            case -1717230118:
               throw null;
            case -203402782:
               this.customCharts.add(var1);
               return;
            default:
               throw null;
         }
      }

      private void _native_api_28() {
         switch ((4390 * 4391 & 1) != 0 ? 1351341216 : 1766372721) {
            case 1351341216:
               throw null;
            case 1766372721:
               this.scheduler.shutdown();
               return;
            default:
               throw null;
         }
      }

      private void _native_api_29() {
         switch ((1390 * 1391 & 1) != 0 ? 1379205372 : -1779368984) {
            case -1779368984:
               Runnable var1 = _jvm_bridge_47(this);
               long var2 = (long)(60000.0 * (3.0 + Math.random() * 3.0));
               long var4 = (long)(60000.0 * Math.random() * 30.0);
               this.scheduler.schedule(var1, var2, TimeUnit.MILLISECONDS);
               this.scheduler.scheduleAtFixedRate(var1, var2 + var4, 6204675187186348507L ^ 6204675187187074715L, TimeUnit.MILLISECONDS);
               return;
            case 1379205372:
               throw null;
            default:
               throw null;
         }
      }

      private void _native_api_30() {
         switch ((4937 * 4938 & 1) != 0 ? -768178354 : 1374514692) {
            case -768178354:
               throw null;
            case 1374514692:
               Metrics.JsonObjectBuilder var1 = new Metrics.JsonObjectBuilder();
               this.appendPlatformDataConsumer.accept(var1);
               Metrics.JsonObjectBuilder var2 = new Metrics.JsonObjectBuilder();
               this.appendServiceDataConsumer.accept(var2);
               Metrics.JsonObjectBuilder.JsonObject[] var3 = this.customCharts
                  .stream()
                  .map(_jvm_bridge_48(this))
                  .filter(_jvm_bridge_49())
                  .toArray(_jvm_bridge_50());
               _jvm_bridge_51(var2, new String(new char[]{(char)('맇' ^ '릮'), (char)('룪' ^ '뢎')}), this.serviceId);
               _jvm_bridge_52(
                  var2,
                  new String(
                     new char[]{
                        (char)(18356 ^ 18391),
                        (char)(31967 ^ 31914),
                        (char)('욉' ^ '웺'),
                        (char)('배' ^ '뱄'),
                        (char)(13390 ^ 13345),
                        (char)(21630 ^ 21523),
                        (char)('먼' ^ '멿'),
                        (char)(28448 ^ 28488),
                        (char)('\uef71' ^ '\uef10'),
                        (char)('ꏎ' ^ 'ꎼ'),
                        (char)('\udcd8' ^ '\udcac'),
                        (char)('\ue893' ^ '\ue8e0')
                     }
                  ),
                  var3
               );
               _jvm_bridge_54(
                  var1,
                  new String(
                     new char[]{
                        (char)(11857 ^ 11810),
                        (char)(27347 ^ 27318),
                        (char)('陞' ^ '阬'),
                        (char)('ꇌ' ^ 'ꆺ'),
                        (char)('늜' ^ '답'),
                        (char)('ꗭ' ^ 'ꖎ'),
                        (char)(20390 ^ 20419)
                     }
                  ),
                  _jvm_bridge_53(var2)
               );
               _jvm_bridge_55(
                  var1,
                  new String(
                     new char[]{
                        (char)('몼' ^ '뫏'),
                        (char)(11224 ^ 11197),
                        (char)(14319 ^ 14237),
                        (char)('莺' ^ '菌'),
                        (char)(11444 ^ 11473),
                        (char)(14768 ^ 14786),
                        (char)(13490 ^ 13543),
                        (char)('쪭' ^ '쫸'),
                        (char)('蓑' ^ '蒘'),
                        (char)('괆' ^ '굂')
                     }
                  ),
                  this.serverUuid
               );
               _jvm_bridge_56(var1, _str_cc47fd(0, 1323599205), _str_cc47fd(1, -791306296));
               Metrics.JsonObjectBuilder.JsonObject var4 = _jvm_bridge_57(var1);
               this.scheduler.execute(_jvm_bridge_58(this, var4));
               return;
            default:
               throw null;
         }
      }

      private void _native_api_31(Metrics.JsonObjectBuilder.JsonObject var1) {
         if ((2981 * 2982 & 1) != 0) {
            throw null;
         } else {
            if (this.logSentData) {
               Consumer var10000 = this.infoLogger;
               String var10 = _jvm_bridge_59(var1);
               var10000.accept(_str_cc47fd(2, 1921916328) + var10);
            }

            String var17 = _str_cc47fd(3, -1807334113);
            Object[] var10001 = new Object[-266652749 + 266652750];
            var10001[-1059328434 ^ -1059328434] = this.platform;
            String var2 = String.format(var17, var10001);
            HttpsURLConnection var3 = (HttpsURLConnection)new URL(var2).openConnection();
            byte[] var4 = _jvm_bridge_61(_jvm_bridge_60(var1));
            var3.setRequestMethod(_str_cc47fd(4, 910088179));
            var3.addRequestProperty(_str_cc47fd(5, 1509354631), _str_cc47fd(6, -72408942));
            var3.addRequestProperty(_str_cc47fd(7, 493381415), _str_cc47fd(8, -1084720132));
            var3.addRequestProperty(_str_cc47fd(9, -1055836652), _str_cc47fd(10, 1623795349));
            var3.addRequestProperty(_str_cc47fd(11, -2105393286), String.valueOf(var4.length));
            var3.setRequestProperty(_str_cc47fd(12, 612054285), _str_cc47fd(6, -72408942));
            var3.setRequestProperty(_str_cc47fd(13, 1177775606), _str_cc47fd(14, -370416602));
            var3.setDoOutput(((-479574269 ^ -479574270) != 0));

            try (DataOutputStream var5 = new DataOutputStream(var3.getOutputStream())) {
               var5.write(var4);
            }

            StringBuilder var15 = new StringBuilder();
            BufferedReader var6 = new BufferedReader(new InputStreamReader(var3.getInputStream()));

            String var7;
            try {
               while ((var7 = var6.readLine()) != null) {
                  var15.append(var7);
               }
            } catch (Throwable var14) {
               try {
                  var6.close();
               } catch (Throwable var11) {
                  var14.addSuppressed(var11);
               }

               throw var14;
            }

            var6.close();
            if (this.logResponseStatusText) {
               Consumer var18 = this.infoLogger;
               String var16 = String.valueOf(var15);
               var18.accept(_str_cc47fd(15, 195317155) + var16);
            }
         }
      }

      private void _native_api_32() {
         switch ((1322 * 1323 & 1) != 0 ? 631822366 : 1242410691) {
            case 631822366:
               throw null;
            case 1242410691:
               switch (System.getProperty(_str_cc47fd(16, -1382723504)) != null ? -1281675095 : -1325368453) {
                  case -1281675095:
                     switch (!System.getProperty(_str_cc47fd(16, -1382723504)).equals(_str_cc47fd(17, -817004937)) ? -422232753 : 2097957173) {
                        case -422232753:
                           break;
                        case 2097957173:
                           return;
                        default:
                           throw null;
                     }
                  case -1325368453:
                     byte[] var10002 = new byte[-131336551 + 131336561];
                     var10002[-960926463 ^ -960926463] = (byte)((64939618 ^ -64939507) + ((64939618 & -64939507) << 1));
                     var10002[(141313708 ^ -141313707) + ((141313708 & -141313707) << 1)] = (byte)((106397076 ^ -106396962) + ((106397076 & -106396962) << 1));
                     var10002[990118132 ^ 990118134] = (byte)(931261640 ^ 931261615);
                     var10002[(171069161 ^ -171069158) + ((171069161 & -171069158) << 1)] = (byte)((142316055 ^ -142316009) + ((142316055 & -142316009) << 1));
                     var10002[1068207242 ^ 1068207246] = (byte)(-48294329 + 48294427);
                     var10002[-37356078 + 37356083] = (byte)(-196125697 + 196125812);
                     var10002[(3022125 ^ -3022119) + ((3022125 & -3022119) << 1)] = (byte)((79537630 ^ -79537514) + ((79537630 & -79537514) << 1));
                     var10002[-171487515 + 171487522] = (byte)(-221486782 + 221486879);
                     var10002[(233048377 ^ -233048369) + ((233048377 & -233048369) << 1)] = (byte)(-491893498 ^ -491893390);
                     var10002[-35682165 + 35682174] = (byte)((104917682 ^ -104917567) + ((104917682 & -104917567) << 1));
                     String var1 = new String(var10002);
                     var10002 = new byte[1764820847 ^ 1764820835];
                     var10002[914384549 ^ 914384549] = (byte)(-20563115 + 20563236);
                     var10002[(90684889 ^ -90684888) + ((90684889 & -90684888) << 1)] = (byte)((114145261 ^ -114145150) + ((114145261 & -114145150) << 1));
                     var10002[(64526369 ^ -64526367) + ((64526369 & -64526367) << 1)] = (byte)(-224957670 + 224957787);
                     var10002[-237218783 + 237218786] = (byte)(2040638651 ^ 2040638665);
                     var10002[-152576377 + 152576381] = (byte)(-74246966 + 74247012);
                     var10002[186226323 ^ 186226326] = (byte)(-9131620 + 9131732);
                     var10002[-66768848 + 66768854] = (byte)(-244283375 + 244283472);
                     var10002[(39062695 ^ -39062688) + ((39062695 & -39062688) << 1)] = (byte)(-38922307 + 38922406);
                     var10002[-172260086 + 172260094] = (byte)(1286821625 ^ 1286821522);
                     var10002[1516101862 ^ 1516101871] = (byte)(-213609863 + 213609960);
                     var10002[-706053171 ^ -706053177] = (byte)((66890144 ^ -66890041) + ((66890144 & -66890041) << 1));
                     var10002[-200241960 + 200241971] = (byte)((182816087 ^ -182815986) + ((182816087 & -182815986) << 1));
                     String var2 = new String(var10002);
                     switch (!Metrics.MetricsBase.class.getPackage().getName().startsWith(var1) ? -2113324104 : -426221412) {
                        case -2113324104:
                           switch (Metrics.MetricsBase.class.getPackage().getName().startsWith(var2) ? -884506460 : -268592786) {
                              case -884506460:
                                 throw new IllegalStateException(_str_cc47fd(18, 1359353331));
                              case -268592786:
                                 return;
                              default:
                                 throw null;
                           }
                        case -426221412:
                           throw new IllegalStateException(_str_cc47fd(18, 1359353331));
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

      private static byte[] _native_api_33(String var0) {
         if ((9949 * 9950 & 1) != 0) {
            throw null;
         } else if (var0 == null) {
            return null;
         } else {
            ByteArrayOutputStream var1 = new ByteArrayOutputStream();

            try (GZIPOutputStream var2 = new GZIPOutputStream(var1)) {
               var2.write(var0.getBytes(StandardCharsets.UTF_8));
            }

            return var1.toByteArray();
         }
      }

      private void _native_api_34(Metrics.JsonObjectBuilder.JsonObject var1) {
         if ((5752 * 5753 & 1) != 0) {
            throw null;
         } else {
            try {
               _jvm_bridge_62(this, var1);
            } catch (Exception var3) {
               if (this.logErrors) {
                  this.errorLogger
                     .accept(
                        new String(
                           new char[]{
                              (char)('ꖘ' ^ 'ꗛ'),
                              (char)('ꨫ' ^ 'ꩄ'),
                              (char)(21185 ^ 21172),
                              (char)(29212 ^ 29296),
                              (char)(24322 ^ 24422),
                              (char)(27636 ^ 27604),
                              (char)('꾁' ^ '꿯'),
                              (char)(18857 ^ 18886),
                              (char)(10609 ^ 10501),
                              (char)(24477 ^ 24509),
                              (char)('\ud7ac' ^ 'ퟟ'),
                              (char)('옐' ^ '왥'),
                              (char)('襃' ^ '褡'),
                              (char)('\udcf6' ^ '\udc9b'),
                              (char)('ퟖ' ^ 'ힿ'),
                              (char)(29606 ^ 29650),
                              (char)(21664 ^ 21632),
                              (char)(16521 ^ 16619),
                              (char)('\ue4e7' ^ '\ue4b4'),
                              (char)(18530 ^ 18454),
                              (char)('\udddf' ^ '\uddbe'),
                              (char)(10169 ^ 10189),
                              (char)(19069 ^ 18958),
                              (char)('鐞' ^ '鐾'),
                              (char)(14929 ^ 14908),
                              (char)(24557 ^ 24456),
                              (char)('迂' ^ '辶'),
                              (char)('螨' ^ '蟚'),
                              (char)('腋' ^ '脢'),
                              (char)(19206 ^ 19301),
                              (char)(20712 ^ 20635),
                              (char)(9223 ^ 9255),
                              (char)(18096 ^ 18132),
                              (char)(24400 ^ 24369),
                              (char)('酳' ^ '鄇'),
                              (char)(6108 ^ 6077)
                           }
                        ),
                        var3
                     );
               }
            }
         }
      }

      private static Metrics.JsonObjectBuilder.JsonObject[] _native_api_35(int var0) {
         switch ((5037 * 5038 & 1) != 0 ? 358986720 : 1644367602) {
            case 358986720:
               throw null;
            case 1644367602:
               return new Metrics.JsonObjectBuilder.JsonObject[var0];
            default:
               throw null;
         }
      }

      private Metrics.JsonObjectBuilder.JsonObject _native_api_36(Metrics.CustomChart var1) {
         switch ((5169 * 5170 & 1) != 0 ? -1656787816 : 1686645348) {
            case -1656787816:
               throw null;
            case 1686645348:
               return _jvm_bridge_63(var1, this.errorLogger, this.logErrors);
            default:
               throw null;
         }
      }

      private void _native_api_37() {
         switch ((4621 * 4622 & 1) != 0 ? 6359108 : -67642458) {
            case -67642458:
               switch (this.enabled ? -953908116 : 1611501346) {
                  case -953908116:
                     switch (this.checkServiceEnabledSupplier.get() ? -48183523 : -901831478) {
                        case -901831478:
                           break;
                        case -48183523:
                           switch (this.submitTaskConsumer != null ? -199807657 : 1309450995) {
                              case -199807657:
                                 this.submitTaskConsumer.accept(_jvm_bridge_64(this));
                                 switch (1555137275) {
                                    case 1555137275:
                                       return;
                                    default:
                                       throw null;
                                 }
                              case 1309450995:
                                 _jvm_bridge_65(this);
                                 switch (-1523469647) {
                                    case -1523469647:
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
                  case 1611501346:
                     this.scheduler.shutdown();
                     return;
                  default:
                     throw null;
               }
            case 6359108:
               throw null;
            default:
               throw null;
         }
      }

      private static Thread _native_api_38(Runnable var0) {
         switch ((8932 * 8933 & 1) != 0 ? 1796716433 : 435626143) {
            case 435626143:
               Thread var1 = new Thread(
                  var0,
                  new String(
                     new char[]{
                        (char)('\udc19' ^ '\udc7b'),
                        (char)(18692 ^ 18775),
                        (char)(11990 ^ 11938),
                        (char)(15312 ^ 15281),
                        (char)('鎤' ^ '鏐'),
                        (char)('폵' ^ '펆'),
                        (char)('\uda4a' ^ '\uda67'),
                        (char)(20185 ^ 20116),
                        (char)(31156 ^ 31185),
                        (char)(14666 ^ 14654),
                        (char)('ꉣ' ^ 'ꈑ'),
                        (char)('뢩' ^ '룀'),
                        (char)('괙' ^ '굺'),
                        (char)(10833 ^ 10786)
                     }
                  )
               );
               var1.setDaemon(((-1558661363 ^ -1558661364) != 0));
               return var1;
            case 1796716433:
               throw null;
            default:
               throw null;
         }
      }

      private static ThreadFactory _jvm_bridge_39() {
         return var0 -> _native_api_38(var0);
      }

      private static Runnable _jvm_bridge_40(Metrics.MetricsBase var0) {
         return () -> this._native_api_37();
      }

      private static Function _jvm_bridge_41(Metrics.MetricsBase var0) {
         return var1 -> this._native_api_36(var1);
      }

      private static Predicate _jvm_bridge_42() {
         return Objects::nonNull;
      }

      private static IntFunction _jvm_bridge_43() {
         return var0 -> _native_api_35(var0);
      }

      private static Runnable _jvm_bridge_44(Metrics.MetricsBase var0, Metrics.JsonObjectBuilder.JsonObject var1) {
         return () -> this._native_api_34(var1);
      }

      private static Runnable _jvm_bridge_45(Metrics.MetricsBase var0) {
         return var0::submitData;
      }

      private static void _native_clinit_46() {
         _c_7d4455 = new String[25];
         _b_18bdf = new byte[25][];
         _str_chunk_0();
         _str_chunk_1();
         _sec_6da332();
      }

      private static Runnable _jvm_bridge_47(Metrics.MetricsBase var0) {
         return _lambda_bridge_14(var0);
      }

      private static Function _jvm_bridge_48(Metrics.MetricsBase var0) {
         return _lambda_bridge_15(var0);
      }

      private static Predicate _jvm_bridge_49() {
         return _lambda_bridge_16();
      }

      private static IntFunction _jvm_bridge_50() {
         return _lambda_bridge_17();
      }

      private static Metrics.JsonObjectBuilder _jvm_bridge_51(Metrics.JsonObjectBuilder var0, String var1, int var2) {
         return var0.appendField(var1, var2);
      }

      private static Metrics.JsonObjectBuilder _jvm_bridge_52(Metrics.JsonObjectBuilder var0, String var1, Metrics.JsonObjectBuilder.JsonObject[] var2) {
         return var0.appendField(var1, var2);
      }

      private static Metrics.JsonObjectBuilder.JsonObject _jvm_bridge_53(Metrics.JsonObjectBuilder var0) {
         return var0.build();
      }

      private static Metrics.JsonObjectBuilder _jvm_bridge_54(Metrics.JsonObjectBuilder var0, String var1, Metrics.JsonObjectBuilder.JsonObject var2) {
         return var0.appendField(var1, var2);
      }

      private static Metrics.JsonObjectBuilder _jvm_bridge_55(Metrics.JsonObjectBuilder var0, String var1, String var2) {
         return var0.appendField(var1, var2);
      }

      private static Metrics.JsonObjectBuilder _jvm_bridge_56(Metrics.JsonObjectBuilder var0, String var1, String var2) {
         return var0.appendField(var1, var2);
      }

      private static Metrics.JsonObjectBuilder.JsonObject _jvm_bridge_57(Metrics.JsonObjectBuilder var0) {
         return var0.build();
      }

      private static Runnable _jvm_bridge_58(Metrics.MetricsBase var0, Metrics.JsonObjectBuilder.JsonObject var1) {
         return _lambda_bridge_18(var0, var1);
      }

      private static String _jvm_bridge_59(Metrics.JsonObjectBuilder.JsonObject var0) {
         return var0.toString();
      }

      private static String _jvm_bridge_60(Metrics.JsonObjectBuilder.JsonObject var0) {
         return var0.toString();
      }

      private static byte[] _jvm_bridge_61(String var0) {
         return compress(var0);
      }

      private static void _jvm_bridge_62(Metrics.MetricsBase var0, Metrics.JsonObjectBuilder.JsonObject var1) {
         var0.sendData(var1);
      }

      private static Metrics.JsonObjectBuilder.JsonObject _jvm_bridge_63(Metrics.CustomChart var0, BiConsumer var1, boolean var2) {
         return var0.getRequestJsonObject(var1, var2);
      }

      private static Runnable _jvm_bridge_64(Metrics.MetricsBase var0) {
         return _lambda_bridge_19(var0);
      }

      private static void _jvm_bridge_65(Metrics.MetricsBase var0) {
         var0.submitData();
      }
   }

   public static class MultiLineChart extends Metrics.CustomChart {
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
      private final Callable<Map<String, Integer>> callable;
      private static String[] _c_2f1a9e;
      private static byte[][] _b_cb41f0;

      public MultiLineChart(String var1, Callable<Map<String, Integer>> var2) {
         super(var1);
         this.callable = var2;
      }

      @Override
      protected Metrics.JsonObjectBuilder.JsonObject getChartData() throws Exception {
         return this._native_api_8();
      }

      private static void _sec_5f1f17() {
      }

      static {
         _native_clinit_9();
      }

      private static String _str_ea44d7(int var0, int var1) {
         String var2 = _c_2f1a9e[var0];
         switch (var2 != null ? -1477425644 : -638045850) {
            case -1477425644:
               return var2;
            case -638045850:
               byte[] var3 = _b_cb41f0[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  -49,
                  86,
                  -87,
                  -107,
                  -32,
                  110,
                  84,
                  -50,
                  126,
                  -50,
                  -38,
                  -119,
                  -110,
                  -127,
                  11,
                  122,
                  -23,
                  -24,
                  120,
                  -121,
                  -3,
                  -33,
                  6,
                  -35,
                  -7,
                  30,
                  64,
                  -84,
                  87,
                  -113,
                  -102,
                  73
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? 1489480408 : -480745567) {
                     case -480745567:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_2f1a9e[var0] = var7;
                        return var7;
                     case 1489480408:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (278180772) {
                           case 278180772:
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
         _b_cb41f0[0] = new byte[]{66, -44, -37, -54, 46, -7, 45, -99, -68, 23, -91, -41, 69, 18};
         _b_cb41f0[1] = new byte[]{-101, 75, -1, 88, -84, 119, 86, 3, 42, -58, -99, 74, -38, -108, 93, -89, -13, -14, 59, 74, -85, -42, 86, 28};
         _b_cb41f0[2] = new byte[]{48, -91, -89, -26, 92, -113, 76, -65, -36};
         _b_cb41f0[3] = new byte[]{-86, 82, 126, 16, -54, 103, -128};
         _b_cb41f0[4] = new byte[]{-67, -4, 2, -74, -122};
         _b_cb41f0[5] = new byte[]{23, 5, -35, -48, 56, 60};
      }

      private Metrics.JsonObjectBuilder.JsonObject _native_api_8() {
         switch ((1583 * 1584 & 1) != 0 ? 812088024 : -1368716441) {
            case -1368716441:
               Metrics.JsonObjectBuilder var1 = new Metrics.JsonObjectBuilder();
               Map var2 = this.callable.call();
               switch (var2 != null ? 1056362400 : 2006515834) {
                  case 1056362400:
                     switch (!var2.isEmpty() ? 889755094 : -629329346) {
                        case -629329346:
                           break;
                        case 889755094:
                           int var3 = (120504029 ^ -120504028) + ((120504029 & -120504028) << 1);
                           Iterator var4 = var2.entrySet().iterator();

                           while (true) {
                              switch (var4.hasNext() ? -61601846 : 70300938) {
                                 case -61601846:
                                    Entry var5 = (Entry)var4.next();
                                    switch (var5.getValue() != 0 ? -1240068253 : -231163639) {
                                       case -1240068253:
                                          var3 = -1137961976 ^ -1137961976;
                                          _jvm_bridge_10(var1, (String)var5.getKey(), (Integer)var5.getValue());
                                       case -231163639:
                                          break;
                                       default:
                                          throw null;
                                    }

                                    switch (-871676982) {
                                       case -871676982:
                                          continue;
                                       default:
                                          throw null;
                                    }
                                 case 70300938:
                                    return switch (var3 != 0 ? -1735324561 : -883408964) {
                                       case -1735324561 -> {
                                          yield null;
                                          switch (-1594114136) {
                                             case -1594114136:
                                             default:
                                                throw null;
                                          }
                                       }
                                       case -883408964 -> _jvm_bridge_13(
                                       _jvm_bridge_12(
                                          new Metrics.JsonObjectBuilder(),
                                          new String(
                                             new char[]{
                                                (char)(17472 ^ 17462),
                                                (char)(22005 ^ 21908),
                                                (char)('聀' ^ '耬'),
                                                (char)(17235 ^ 17190),
                                                (char)(17718 ^ 17747),
                                                (char)(16308 ^ 16327)
                                             }
                                          ),
                                          _jvm_bridge_11(var1)
                                       )
                                    );
                                       default -> throw null;
                                    };
                                 default:
                                    throw null;
                              }
                           }
                        default:
                           throw null;
                     }
                  case 2006515834:
                     return null;
                  default:
                     throw null;
               }
            case 812088024:
               throw null;
            default:
               throw null;
         }
      }

      private static void _native_clinit_9() {
         _c_2f1a9e = new String[6];
         _b_cb41f0 = new byte[6][];
         _str_chunk_0();
         _sec_5f1f17();
      }

      private static Metrics.JsonObjectBuilder _jvm_bridge_10(Metrics.JsonObjectBuilder var0, String var1, int var2) {
         return var0.appendField(var1, var2);
      }

      private static Metrics.JsonObjectBuilder.JsonObject _jvm_bridge_11(Metrics.JsonObjectBuilder var0) {
         return var0.build();
      }

      private static Metrics.JsonObjectBuilder _jvm_bridge_12(Metrics.JsonObjectBuilder var0, String var1, Metrics.JsonObjectBuilder.JsonObject var2) {
         return var0.appendField(var1, var2);
      }

      private static Metrics.JsonObjectBuilder.JsonObject _jvm_bridge_13(Metrics.JsonObjectBuilder var0) {
         return var0.build();
      }
   }

   public static class SimpleBarChart extends Metrics.CustomChart {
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
      private final Callable<Map<String, Integer>> callable;
      private static String[] _c_7fc542;
      private static byte[][] _b_d8918a;

      public SimpleBarChart(String var1, Callable<Map<String, Integer>> var2) {
         super(var1);
         this.callable = var2;
      }

      @Override
      protected Metrics.JsonObjectBuilder.JsonObject getChartData() throws Exception {
         return this._native_api_8();
      }

      private static void _sec_1b8a77() {
      }

      static {
         _native_clinit_9();
      }

      private static String _str_e8e2e4(int var0, int var1) {
         String var2 = _c_7fc542[var0];
         switch (var2 != null ? -47716918 : -936674378) {
            case -936674378:
               byte[] var3 = _b_d8918a[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  117,
                  103,
                  -107,
                  -120,
                  81,
                  98,
                  58,
                  98,
                  -62,
                  1,
                  -71,
                  -83,
                  114,
                  14,
                  51,
                  80,
                  59,
                  74,
                  -112,
                  39,
                  -88,
                  -7,
                  105,
                  52,
                  -48,
                  -90,
                  -117,
                  -20,
                  -49,
                  -102,
                  -127,
                  -70
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? 1450888341 : -144626644) {
                     case -144626644:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_7fc542[var0] = var7;
                        return var7;
                     case 1450888341:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (1393688893) {
                           case 1393688893:
                              continue;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               }
            case -47716918:
               return var2;
            default:
               throw null;
         }
      }

      private static void _str_chunk_0() {
         _b_d8918a[0] = new byte[]{43, 30, 104, -122, 76, 14, -52, 96, -45, 35, 73, -94, 118, 102};
         _b_d8918a[1] = new byte[]{115, 66, 78, 20, 79, 67, -75, -2, -60, 49, 115, 63, 104, 35, -24, -36, 115, 104, 94, -69, -84, -56, -76, -92};
         _b_d8918a[2] = new byte[]{126, 38, 31, -86, 25, 49, -90, 66, -108};
         _b_d8918a[3] = new byte[]{-37, -7, -50, 92, -80, -15, 98};
         _b_d8918a[4] = new byte[]{-87, 66, -78, -6, -103};
         _b_d8918a[5] = new byte[]{4, 65, 108, -100, 32, 69};
      }

      private Metrics.JsonObjectBuilder.JsonObject _native_api_8() {
         switch ((5662 * 5663 & 1) != 0 ? 910053956 : -1790228407) {
            case -1790228407:
               Metrics.JsonObjectBuilder var1 = new Metrics.JsonObjectBuilder();
               Map var2 = this.callable.call();
               switch (var2 != null ? -296441883 : -1489530021) {
                  case -296441883:
                     switch (!var2.isEmpty() ? -1532038575 : 911258036) {
                        case -1532038575:
                           Iterator var3 = var2.entrySet().iterator();

                           while (true) {
                              switch (var3.hasNext() ? 859982217 : 2014893336) {
                                 case 859982217:
                                    Entry var4 = (Entry)var3.next();
                                    String var10001 = (String)var4.getKey();
                                    int[] var10002 = new int[-150421423 + 150421424];
                                    var10002[(192745571 ^ -192745571) + ((192745571 & -192745571) << 1)] = (Integer)var4.getValue();
                                    _jvm_bridge_10(var1, var10001, var10002);
                                    switch (475923083) {
                                       case 475923083:
                                          continue;
                                       default:
                                          throw null;
                                    }
                                 case 2014893336:
                                    return _jvm_bridge_13(
                                       _jvm_bridge_12(
                                          new Metrics.JsonObjectBuilder(),
                                          new String(
                                             new char[]{
                                                (char)('軇' ^ '躱'),
                                                (char)('\uea66' ^ '\uea07'),
                                                (char)(5805 ^ 5825),
                                                (char)(29334 ^ 29411),
                                                (char)('齤' ^ '鼁'),
                                                (char)(28552 ^ 28667)
                                             }
                                          ),
                                          _jvm_bridge_11(var1)
                                       )
                                    );
                                 default:
                                    throw null;
                              }
                           }
                        case 911258036:
                           break;
                        default:
                           throw null;
                     }
                  case -1489530021:
                     return null;
                  default:
                     throw null;
               }
            case 910053956:
               throw null;
            default:
               throw null;
         }
      }

      private static void _native_clinit_9() {
         _c_7fc542 = new String[6];
         _b_d8918a = new byte[6][];
         _str_chunk_0();
         _sec_1b8a77();
      }

      private static Metrics.JsonObjectBuilder _jvm_bridge_10(Metrics.JsonObjectBuilder var0, String var1, int[] var2) {
         return var0.appendField(var1, var2);
      }

      private static Metrics.JsonObjectBuilder.JsonObject _jvm_bridge_11(Metrics.JsonObjectBuilder var0) {
         return var0.build();
      }

      private static Metrics.JsonObjectBuilder _jvm_bridge_12(Metrics.JsonObjectBuilder var0, String var1, Metrics.JsonObjectBuilder.JsonObject var2) {
         return var0.appendField(var1, var2);
      }

      private static Metrics.JsonObjectBuilder.JsonObject _jvm_bridge_13(Metrics.JsonObjectBuilder var0) {
         return var0.build();
      }
   }

   public static class SimplePie extends Metrics.CustomChart {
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
      private final Callable<String> callable;
      private static String[] _c_59b486;
      private static byte[][] _b_86b259;

      public SimplePie(String var1, Callable<String> var2) {
         super(var1);
         this.callable = var2;
      }

      @Override
      protected Metrics.JsonObjectBuilder.JsonObject getChartData() throws Exception {
         return this._native_api_8();
      }

      private static void _sec_d0cabd() {
      }

      static {
         _native_clinit_9();
      }

      private static String _str_ccd7bf(int var0, int var1) {
         String var2 = _c_59b486[var0];
         switch (var2 != null ? -573234233 : 1592929517) {
            case -573234233:
               return var2;
            case 1592929517:
               byte[] var3 = _b_86b259[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  -55, -23, -9, 43, -69, 21, -4, 127, 36, -37, 118, 25, 34, -21, 94, 109, 62, 66, 5, 39, 28, 95, 5, 103, 61, -74, -34, 40, -52, -108, 53, 49
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? 1999642280 : -2091005096) {
                     case -2091005096:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_59b486[var0] = var7;
                        return var7;
                     case 1999642280:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (327815452) {
                           case 327815452:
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
         _b_86b259[0] = new byte[]{69, -65, -119, 116, 116, 86, -119, 44, -25, -42, 5, 71, -12, -84};
         _b_86b259[1] = new byte[]{64, 68, -77, -26, 42, -68, -20, -78, -83, 99, 35, -38, -73, 78, 26, -80, -7, -24, 84, -22, -105, -26, 71, -90};
         _b_86b259[2] = new byte[]{99, 28, -13, 88, 82, -14, -18, 14, -45};
         _b_86b259[3] = new byte[]{124, -35, 44, -82, 65, 44, 36};
         _b_86b259[4] = new byte[]{122, -49, 82, 8, 28};
         _b_86b259[5] = new byte[]{71, 125, -115, 110, 53, -128};
      }

      private Metrics.JsonObjectBuilder.JsonObject _native_api_8() {
         switch ((8367 * 8368 & 1) != 0 ? 24264430 : -1471805122) {
            case -1471805122:
               String var1 = this.callable.call();

               return switch (var1 != null ? 1057455674 : -2029113877) {
                  case 1057455674 -> {
                     switch (!var1.isEmpty() ? -353062462 : -1506270317) {
                        case -1506270317:
                           break;
                        case -353062462:
                           yield _jvm_bridge_11(
                              _jvm_bridge_10(
                                 new Metrics.JsonObjectBuilder(),
                                 new String(new char[]{(char)('閽' ^ '闋'), (char)(7346 ^ 7379), (char)(5373 ^ 5265), (char)(4289 ^ 4276), (char)(21470 ^ 21435)}),
                                 var1
                              )
                           );
                           switch (-1930177329) {
                              case -1930177329:
                              default:
                                 throw null;
                           }
                        default:
                           throw null;
                     }
                  }
                  case -2029113877 -> null;
                  default -> throw null;
               };
            case 24264430:
               throw null;
            default:
               throw null;
         }
      }

      private static void _native_clinit_9() {
         _c_59b486 = new String[6];
         _b_86b259 = new byte[6][];
         _str_chunk_0();
         _sec_d0cabd();
      }

      private static Metrics.JsonObjectBuilder _jvm_bridge_10(Metrics.JsonObjectBuilder var0, String var1, String var2) {
         return var0.appendField(var1, var2);
      }

      private static Metrics.JsonObjectBuilder.JsonObject _jvm_bridge_11(Metrics.JsonObjectBuilder var0) {
         return var0.build();
      }
   }

   public static class SingleLineChart extends Metrics.CustomChart {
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
      private final Callable<Integer> callable;
      private static String[] _c_45b0a3;
      private static byte[][] _b_d2c168;

      public SingleLineChart(String var1, Callable<Integer> var2) {
         super(var1);
         this.callable = var2;
      }

      @Override
      protected Metrics.JsonObjectBuilder.JsonObject getChartData() throws Exception {
         return this._native_api_8();
      }

      private static void _sec_6f9467() {
      }

      static {
         _native_clinit_9();
      }

      private static String _str_c0b936(int var0, int var1) {
         String var2 = _c_45b0a3[var0];
         switch (var2 != null ? -124669074 : -551229459) {
            case -551229459:
               byte[] var3 = _b_d2c168[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  -87,
                  -24,
                  -106,
                  -27,
                  12,
                  14,
                  -71,
                  88,
                  -114,
                  -83,
                  110,
                  -97,
                  -32,
                  51,
                  -83,
                  47,
                  -89,
                  -27,
                  77,
                  -111,
                  -37,
                  -34,
                  -52,
                  -34,
                  -38,
                  -63,
                  -89,
                  77,
                  -112,
                  -56,
                  93,
                  -35
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? -386202472 : 1858282713) {
                     case -386202472:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (844835254) {
                           case 844835254:
                              continue;
                           default:
                              throw null;
                        }
                     case 1858282713:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_45b0a3[var0] = var7;
                        return var7;
                     default:
                        throw null;
                  }
               }
            case -124669074:
               return var2;
            default:
               throw null;
         }
      }

      private static void _str_chunk_0() {
         _b_d2c168[0] = new byte[]{-75, -37, -118, -12, 83, 40, -82, 69, -35, -59, 127, -113, -90, 17};
         _b_d2c168[1] = new byte[]{-123, 56, -84, 102, 56, -38, -41, -37, -94, 104, 69, 18, -48, -21, -105, -68, -59, 50, 98, 18, -11, 26, -16, 81};
         _b_d2c168[2] = new byte[]{-115, 104, -16, -40, 107, -100, -55, 103, -9};
         _b_d2c168[3] = new byte[]{-126, -43, 47, 46, 104, 62, 3};
         _b_d2c168[4] = new byte[]{56, -65, 93, -120, -119};
         _b_d2c168[5] = new byte[]{-66, 116, -115, -18, 27, -109};
      }

      private Metrics.JsonObjectBuilder.JsonObject _native_api_8() {
         switch ((9896 * 9897 & 1) != 0 ? 1779055313 : -811935170) {
            case -811935170:
               int var1 = this.callable.call();

               return switch (var1 == 0 ? -2082887526 : -524095356) {
                  case -2082887526 -> {
                     yield null;
                     switch (2076425739) {
                        case 2076425739:
                        default:
                           throw null;
                     }
                  }
                  case -524095356 -> _jvm_bridge_11(
                  _jvm_bridge_10(
                     new Metrics.JsonObjectBuilder(),
                     new String(new char[]{(char)('\ue0c2' ^ '\ue0b4'), (char)(7235 ^ 7202), (char)('뺂' ^ '뻮'), (char)(15347 ^ 15238), (char)(30468 ^ 30561)}),
                     var1
                  )
               );
                  default -> throw null;
               };
            case 1779055313:
               throw null;
            default:
               throw null;
         }
      }

      private static void _native_clinit_9() {
         _c_45b0a3 = new String[6];
         _b_d2c168 = new byte[6][];
         _str_chunk_0();
         _sec_6f9467();
      }

      private static Metrics.JsonObjectBuilder _jvm_bridge_10(Metrics.JsonObjectBuilder var0, String var1, int var2) {
         return var0.appendField(var1, var2);
      }

      private static Metrics.JsonObjectBuilder.JsonObject _jvm_bridge_11(Metrics.JsonObjectBuilder var0) {
         return var0.build();
      }
   }
}
