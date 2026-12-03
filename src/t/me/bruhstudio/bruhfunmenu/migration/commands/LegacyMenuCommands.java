package t.me.bruhstudio.bruhfunmenu.migration.commands;

import java.lang.runtime.ObjectMethods;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Map.Entry;
import java.util.function.Predicate;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandMap;
import org.bukkit.command.CommandSender;
import org.bukkit.command.PluginIdentifiableCommand;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;
import t.me.bruhstudio.bruhfunmenu.BruhFunMenu;
import t.me.bruhstudio.bruhfunmenu.loader.MenuLoader;
import t.me.bruhstudio.bruhfunmenu.menu.Menu;

public final class LegacyMenuCommands implements Listener, AutoCloseable {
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
   private static final List<LegacyMenuCommands.Route> ROUTES = routes();
   private static final Map<String, String> DONSHOP = kolbasa5261987430();
   private static final List<String> DONSHOP_SUGGESTIONS = kolbasa7630921548();
   private final JavaPlugin plugin;
   private final Map<String, LegacyMenuCommands.Route> labels = new LinkedHashMap<>();
   private final List<LegacyMenuCommands.Shortcut> registered = new ArrayList<>();
   private boolean closed;
   private static String[] _c_55718f = new String[130];
   private static byte[][] _b_87bd0b = new byte[130][];

   private LegacyMenuCommands(JavaPlugin var1) {
      this.plugin = Objects.requireNonNull(
         var1, new String(new char[]{(char)('ꎷ' ^ 'ꏇ'), (char)('鉙' ^ '鈵'), (char)(18571 ^ 18686), (char)('큤' ^ '퀃'), (char)('힎' ^ 'ퟧ'), (char)('離' ^ '隌')})
      );

      for (LegacyMenuCommands.Route var3 : ROUTES) {
         this.labels.put(var3.command, var3);

         for (String var5 : var3.aliases) {
            this.labels.put(var5, var3);
         }

         LegacyMenuCommands.Shortcut var6 = new LegacyMenuCommands.Shortcut(var3);
         this.registered.add(var6);
         Bukkit.getCommandMap()
            .register(
               new String(new char[]{(char)(31189 ^ 31159), (char)(10990 ^ 10883), (char)(9024 ^ 8997), (char)('\udba6' ^ '\udbc8'), (char)(20759 ^ 20834)}),
               var6
            );
      }

      Bukkit.getPluginManager().registerEvents(this, var1);
   }

   public static LegacyMenuCommands install(JavaPlugin var0) {
      return _native_api_25(var0);
   }

   public static void open(Player var0, String var1) {
      _native_api_26(var0, var1);
   }

   @EventHandler(
      priority = EventPriority.HIGH,
      ignoreCancelled = true
   )
   public void onCommand(PlayerCommandPreprocessEvent var1) {
      this._native_api_27(var1);
   }

   private boolean execute(CommandSender var1, LegacyMenuCommands.Route var2, String[] var3) {
      return this._native_api_28(var1, var2, var3);
   }

   public static String resolveDonshop(String var0) {
      return _native_api_29(var0);
   }

   @Override
   public void close() {
      this._native_api_30();
   }

   private static List<LegacyMenuCommands.Route> routes() {
      return _native_api_31();
   }

   private static Map<String, String> kolbasa5261987430() {
      switch ((3145 * 3146 & 1) != 0 ? -1733843499 : -1037595959) {
         case -1733843499:
            throw null;
         case -1037595959:
            Entry[] var10000 = new Entry[597845527 ^ 597845513];
            var10000[-160763350 + 160763350] = Map.entry(_str_fadd96(82, -1801492398), _str_fadd96(10, 393317974));
            var10000[1387952330 ^ 1387952331] = Map.entry(_str_fadd96(83, 1923553984), _str_fadd96(10, 393317974));
            var10000[(84492976 ^ -84492974) + ((84492976 & -84492974) << 1)] = Map.entry(_str_fadd96(84, -747987056), _str_fadd96(85, -1322152198));
            var10000[-131354800 ^ -131354797] = Map.entry(_str_fadd96(86, 536399110), _str_fadd96(85, -1322152198));
            var10000[1493582764 ^ 1493582760] = Map.entry(_str_fadd96(87, -41917128), _str_fadd96(88, 1514962664));
            var10000[1910913820 ^ 1910913817] = Map.entry(_str_fadd96(89, 940777169), _str_fadd96(88, 1514962664));
            var10000[1004318320 ^ 1004318326] = Map.entry(_str_fadd96(90, -1495623733), _str_fadd96(88, 1514962664));
            var10000[(161026116 ^ -161026109) + ((161026116 & -161026109) << 1)] = Map.entry(_str_fadd96(91, 81986201), _str_fadd96(92, -491383869));
            var10000[(152891229 ^ -152891221) + ((152891229 & -152891221) << 1)] = Map.entry(_str_fadd96(93, 1132337091), _str_fadd96(92, -491383869));
            var10000[-151359139 + 151359148] = Map.entry(_str_fadd96(94, 554034402), _str_fadd96(95, -1882408993));
            var10000[(205604724 ^ -205604714) + ((205604724 & -205604714) << 1)] = Map.entry(_str_fadd96(96, 1838742126), _str_fadd96(95, -1882408993));
            var10000[-759227884 ^ -759227873] = Map.entry(_str_fadd96(97, -899664214), _str_fadd96(98, -1469600834));
            var10000[-1724540650 ^ -1724540646] = Map.entry(_str_fadd96(99, 372149830), _str_fadd96(98, -1469600834));
            var10000[323075528 ^ 323075525] = Map.entry(_str_fadd96(100, -185471532), _str_fadd96(98, -1469600834));
            var10000[-1028025020 ^ -1028025014] = Map.entry(_str_fadd96(101, 1387910749), _str_fadd96(98, -1469600834));
            var10000[-60247123 + 60247138] = Map.entry(_str_fadd96(102, 859849315), _str_fadd96(103, -1861456038));
            var10000[-29136566 + 29136582] = Map.entry(_str_fadd96(104, 2144567194), _str_fadd96(103, -1861456038));
            var10000[-110881294 ^ -110881309] = Map.entry(_str_fadd96(105, -577018015), _str_fadd96(106, -1146945647));
            var10000[-18175183 + 18175201] = Map.entry(_str_fadd96(107, 410414757), _str_fadd96(106, -1146945647));
            var10000[-141812771 ^ -141812786] = Map.entry(_str_fadd96(108, -2042772097), _str_fadd96(109, 1690631736));
            var10000[(190666380 ^ -190666360) + ((190666380 & -190666360) << 1)] = Map.entry(_str_fadd96(110, -1030990526), _str_fadd96(109, 1690631736));
            var10000[-184073401 + 184073422] = Map.entry(_str_fadd96(111, -1554517597), _str_fadd96(112, 18831419));
            var10000[-221775366 + 221775388] = Map.entry(_str_fadd96(113, -282619461), _str_fadd96(112, 18831419));
            var10000[(9474548 ^ -9474525) + ((9474548 & -9474525) << 1)] = Map.entry(_str_fadd96(114, 1307490396), _str_fadd96(115, 733112092));
            var10000[-101224981 + 101225005] = Map.entry(_str_fadd96(116, -2005302581), _str_fadd96(115, 733112092));
            var10000[(254362041 ^ -254362016) + ((254362041 & -254362016) << 1)] = Map.entry(_str_fadd96(117, 1979830347), _str_fadd96(115, 733112092));
            var10000[-1179644711 ^ -1179644733] = Map.entry(_str_fadd96(118, -725044683), _str_fadd96(119, -1298918903));
            var10000[(37929823 ^ -37929796) + ((37929823 & -37929796) << 1)] = Map.entry(_str_fadd96(120, 324798231), _str_fadd96(119, -1298918903));
            var10000[-168414864 + 168414892] = Map.entry(_str_fadd96(121, -245156924), _str_fadd96(122, 1596647112));
            var10000[854931935 ^ 854931906] = Map.entry(_str_fadd96(123, 1040012747), _str_fadd96(122, 1596647112));
            return Map.ofEntries(var10000);
         default:
            throw null;
      }
   }

   private static List<String> kolbasa7630921548() {
      switch ((2509 * 2510 & 1) != 0 ? 1693255849 : -987420661) {
         case -987420661:
            String[] var10000 = new String[(240366002 ^ -240365974) + ((240366002 & -240365974) << 1)];
            var10000[-1356955889 ^ -1356955889] = _str_fadd96(87, -41917128);
            var10000[(49204977 ^ -49204976) + ((49204977 & -49204976) << 1)] = _str_fadd96(94, 554034402);
            var10000[(170015024 ^ -170015022) + ((170015024 & -170015022) << 1)] = _str_fadd96(102, 859849315);
            var10000[(265501483 ^ -265501480) + ((265501483 & -265501480) << 1)] = _str_fadd96(111, -1554517597);
            var10000[(246718095 ^ -246718091) + ((246718095 & -246718091) << 1)] = _str_fadd96(82, -1801492398);
            var10000[-18942182 + 18942187] = _str_fadd96(114, 1307490396);
            var10000[-258136812 + 258136818] = _str_fadd96(118, -725044683);
            var10000[-188951225 + 188951232] = _str_fadd96(105, -577018015);
            var10000[-217596382 + 217596390] = _str_fadd96(108, -2042772097);
            var10000[1068038352 ^ 1068038361] = _str_fadd96(121, -245156924);
            var10000[(18070833 ^ -18070823) + ((18070833 & -18070823) << 1)] = _str_fadd96(97, -899664214);
            var10000[(44223841 ^ -44223830) + ((44223841 & -44223830) << 1)] = _str_fadd96(100, -185471532);
            var10000[-2073333655 ^ -2073333659] = _str_fadd96(91, 81986201);
            var10000[150787027 ^ 150787038] = _str_fadd96(84, -747987056);
            var10000[(80246196 ^ -80246182) + ((80246196 & -80246182) << 1)] = _str_fadd96(90, -1495623733);
            var10000[1673465262 ^ 1673465249] = _str_fadd96(83, 1923553984);
            var10000[(123475111 ^ -123475095) + ((123475111 & -123475095) << 1)] = _str_fadd96(107, 410414757);
            var10000[-1639588675 ^ -1639588692] = _str_fadd96(93, 1132337091);
            var10000[1004730219 ^ 1004730233] = _str_fadd96(104, 2144567194);
            var10000[(16481983 ^ -16481964) + ((16481983 & -16481964) << 1)] = _str_fadd96(120, 324798231);
            var10000[-250441052 + 250441072] = _str_fadd96(116, -2005302581);
            var10000[(130133133 ^ -130133112) + ((130133133 & -130133112) << 1)] = _str_fadd96(86, 536399110);
            var10000[-173076670 + 173076692] = _str_fadd96(123, 1040012747);
            var10000[2075554892 ^ 2075554907] = _str_fadd96(110, -1030990526);
            var10000[207534934 ^ 207534926] = _str_fadd96(96, 1838742126);
            var10000[(80426053 ^ -80426028) + ((80426053 & -80426028) << 1)] = _str_fadd96(99, 372149830);
            var10000[-2012831260 ^ -2012831234] = _str_fadd96(101, 1387910749);
            var10000[-68539430 + 68539457] = _str_fadd96(113, -282619461);
            return List.of(var10000);
         case 1693255849:
            throw null;
         default:
            throw null;
      }
   }

   static {
      _str_chunk_0();
      _str_chunk_1();
      _str_chunk_2();
      _str_chunk_3();
      _str_chunk_4();
      _str_chunk_5();
      _str_chunk_6();
      _str_chunk_7();
      _str_chunk_8();
      _sec_eb1028();
   }

   private static void _sec_eb1028() {
   }

   private static Map _f_a1be3c() {
      return DONSHOP;
   }

   private static String _str_fadd96(int var0, int var1) {
      String var2 = _c_55718f[var0];
      switch (var2 != null ? -2133184542 : 847218784) {
         case -2133184542:
            return var2;
         case 847218784:
            byte[] var3 = _b_87bd0b[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               14, 38, 97, -90, 92, -39, -73, -62, 28, -76, 97, 59, -108, -18, -80, 88, -70, -39, -9, 70, 115, -42, 13, -86, 70, 73, 103, 44, -9, 84, 91, -83
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 938918336 : -355239550) {
                  case -355239550:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_55718f[var0] = var7;
                     return var7;
                  case 938918336:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (1411859885) {
                        case 1411859885:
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
      _b_87bd0b[0] = new byte[]{91, -95, 88, -9, 13, 94, -103};
      _b_87bd0b[1] = new byte[]{-65, -60, 127, 100, -26, 60, -77, 4, -92, 86, 54, -7, 46, 28, -75, -98, 0, 60};
      _b_87bd0b[2] = new byte[]{
         -20,
         -93,
         55,
         115,
         -26,
         43,
         60,
         23,
         -128,
         70,
         -28,
         -18,
         9,
         28,
         49,
         -115,
         42,
         -37,
         18,
         -12,
         -125,
         68,
         -23,
         40,
         -74,
         -37,
         -125,
         -87,
         7,
         -56,
         -66,
         26,
         -2,
         -76,
         -124,
         30,
         -84,
         67,
         83,
         72,
         28,
         70,
         -23,
         -18,
         1,
         28,
         49,
         -115,
         36,
         42,
         67,
         -110,
         -47,
         37,
         -69,
         127,
         -39,
         -69,
         -17,
         -7,
         103,
         88
      };
      _b_87bd0b[3] = new byte[]{
         12,
         -107,
         -1,
         -107,
         49,
         28,
         -56,
         -15,
         108,
         -128,
         76,
         98,
         -124,
         68,
         -99,
         7,
         -86,
         125,
         -38,
         24,
         99,
         118,
         32,
         -7,
         -90,
         -115,
         36,
         30,
         -75,
         -112,
         28,
         -97,
         78,
         -29,
         23,
         -107,
         46,
         29,
         -6,
         -15,
         105,
         113,
         30,
         -8,
         -124,
         70,
         -99,
         14,
         -86,
         112,
         -37,
         43,
         -109,
         18,
         72,
         -103,
         53,
         -116,
         26,
         31,
         -119,
         -112,
         28,
         -97,
         77,
         28
      };
      _b_87bd0b[4] = new byte[]{-77, 79};
      _b_87bd0b[5] = new byte[]{122, -83, 64, -26, 4, 71, -40, -125, 91, 59, 64, 53, -50, 97, -111, 3, -83};
      _b_87bd0b[6] = new byte[]{51, 71, 25, 88, 97};
      _b_87bd0b[7] = new byte[]{
         -85,
         -76,
         -36,
         28,
         -90,
         60,
         -36,
         -120,
         -86,
         2,
         111,
         -27,
         35,
         107,
         -66,
         -119,
         13,
         82,
         -8,
         -83,
         -59,
         111,
         -13,
         16,
         -97,
         -83,
         59,
         -106,
         42,
         -80,
         5,
         22,
         -30,
         -62,
         61,
         29,
         -73,
         -52,
         -71,
         20,
         -85,
         52,
         111,
         -20,
         34,
         85,
         64,
         18,
         13,
         77,
         -7,
         -110,
         -60,
         93,
         3,
         113,
         -16,
         -11,
         105,
         -2,
         65,
         -29,
         85,
         114,
         73,
         -61,
         15,
         28,
         -113,
         60,
         -43,
         120,
         -61,
         81,
         2,
         -127,
         75,
         10,
         -17,
         -29,
         95,
         61,
         -87,
         -4,
         -92,
         50,
         85,
         16,
         -103,
         -84,
         1,
         104
      };
      _b_87bd0b[8] = new byte[]{-95, -48, -30, 8, -28, 46};
      _b_87bd0b[9] = new byte[]{97, 4, -87, 118, 36, -6, 36, 63, 113, -105, -68, -30, -11, -48, 96, -117, -101, -30, 44, -111, 25, -14, -35};
   }

   private static void _str_chunk_1() {
      _b_87bd0b[10] = new byte[]{60, -57, 126, -62, 98, 56, -74, -17, 39, 91, 121, 66};
      _b_87bd0b[11] = new byte[]{0, -63, 55, 32, 94, 62, -1};
      _b_87bd0b[12] = new byte[]{61, -19, -51, -102, 107};
      _b_87bd0b[13] = new byte[]{3, 31, 58, 41, 81, -23, -19, 123, 17, -121, 58, -75};
      _b_87bd0b[14] = new byte[]{58, 91, -30, -80, 105, -104, 53, -29};
      _b_87bd0b[15] = new byte[]{73, 76, 20, -69, 11, -71};
      _b_87bd0b[16] = new byte[]{63, 119, 33, 9, 58, -119, -10, 118, 33, -12, 42};
      _b_87bd0b[17] = new byte[]{-9, -15, -6};
      _b_87bd0b[18] = new byte[]{-85, -88, -77, -31, -23};
      _b_87bd0b[19] = new byte[]{25, 95, -11, -97, 75, -87};
      _b_87bd0b[20] = new byte[]{-27, -9, -95, 125, -73, 1, 119, 23, -10, 83};
      _b_87bd0b[21] = new byte[]{-46, 29, -59, 0};
      _b_87bd0b[22] = new byte[]{99, 61, -116, 98, 104, -50, 72, 10, 124};
      _b_87bd0b[23] = new byte[]{-28, -37, -80, -52, -90};
      _b_87bd0b[24] = new byte[]{8, -104, -37, -1, 90, 100, 12, -81};
   }

   private static void _str_chunk_2() {
      _b_87bd0b[25] = new byte[]{119, -121, -128, 89, 37, 123, 87, 9, 100, 36};
      _b_87bd0b[26] = new byte[]{-46, 55, -10, -2};
      _b_87bd0b[27] = new byte[]{6, 74, -118, 64, 29, -80, 82, 61, 9};
      _b_87bd0b[28] = new byte[]{93, 7, -6, 97, 15, -9, 44, 5, 79, -98, -6, -12, -57, -50};
      _b_87bd0b[29] = new byte[]{-29, -104, 28, 29, -96};
      _b_87bd0b[30] = new byte[]{-85, -58, -44, 120, -26, 113, 29, 24, -90, 72, -38};
      _b_87bd0b[31] = new byte[]{4, 70, 95, 15, 86, -72, -119, 110, 22, -37};
      _b_87bd0b[32] = new byte[]{-36, -42, 7, -31, -114, 40, -47, -128, -50, 78, 6, 68};
      _b_87bd0b[33] = new byte[]{-124, 125, 114, -113};
      _b_87bd0b[34] = new byte[]{95, -109, 11, -23, 90, 100, -46, -111, 78};
      _b_87bd0b[35] = new byte[]{27, 8, -63};
      _b_87bd0b[36] = new byte[]{-108, -55, -123, -59, -103, 42, 86, -76};
      _b_87bd0b[37] = new byte[]{114, 119, 74, 51, 36};
      _b_87bd0b[38] = new byte[]{45, -66, 105, -112, 115, 65, -95, -67, 62, 59, 115, 12, -78};
      _b_87bd0b[39] = new byte[]{-14, -94, 58, -32, -86, 93};
   }

   private static void _str_chunk_3() {
      _b_87bd0b[40] = new byte[]{76, -9, -7, 73, 73, 13, 39, 49, 86, 106, -15};
      _b_87bd0b[41] = new byte[]{111, 108, 8, 73, 61, -106, -33, 16, 125, -2};
      _b_87bd0b[42] = new byte[]{42, -119, 64, 8, 99, 112, -100};
      _b_87bd0b[43] = new byte[]{7, -95, 3, 98, 2, 77, -55, 10, 26, 59, 25, -7};
      _b_87bd0b[44] = new byte[]{124, 69, -62};
      _b_87bd0b[45] = new byte[]{24, 99, -109, 62, 29, -104, 84, 68, 56, -10, -120, -88, -118};
      _b_87bd0b[46] = new byte[]{-47, -16, -94, -97, -126, 14, 111};
      _b_87bd0b[47] = new byte[]{47, -34, 125, -3, 42, 36, -83, -103, 61, 72, 122, 123};
      _b_87bd0b[48] = new byte[]{79, -109, 49, 84, 28, 116};
      _b_87bd0b[49] = new byte[]{99, -76, -52, -71, 102, 89, 18, -33, 125, 53, -36};
      _b_87bd0b[50] = new byte[]{49, 95, -108, 28};
      _b_87bd0b[51] = new byte[]{119, -35, 95, 116, 114, 37, -110, 27, 109};
      _b_87bd0b[52] = new byte[]{102, 76, 24, -56, 32};
      _b_87bd0b[53] = new byte[]{-128, -41, 33, 42};
      _b_87bd0b[54] = new byte[]{43, 47, 91, 126, 121, -37, -115, 20, 56, -126, 91, -25, -79, -32};
   }

   private static void _str_chunk_4() {
      _b_87bd0b[55] = new byte[]{19, 3, -74, 7, 68, -17, 118, 99};
      _b_87bd0b[56] = new byte[]{107, 11, 113, 109, 110, -13, -68, 2, 113, -89, 123, -1, -17, -57};
      _b_87bd0b[57] = new byte[]{27, 54, 4, -64, 76, -38, -60, -92, 28};
      _b_87bd0b[58] = new byte[]{25, 89, -56, 34, 72, -84, 11};
      _b_87bd0b[59] = new byte[]{52, 100, -103, -103};
      _b_87bd0b[60] = new byte[]{90, 115, 83, -28, 95, -123, -119, -126, 85};
      _b_87bd0b[61] = new byte[]{-46, -69, 96, 68, -124, 68, -95, 45, -41, 125, 102, -33, 78, 117, -77, -68, 119, 89};
      _b_87bd0b[62] = new byte[]{59, -96, 55, -90};
      _b_87bd0b[63] = new byte[]{-81, -83, -16, 21, -17, 69};
      _b_87bd0b[64] = new byte[]{-46, -89, -116, 124, -41, 88, 87, 27, -56, 39, -106};
      _b_87bd0b[65] = new byte[]{-88, 10, 82, -37, -2, -11, -109, -92, -77, -97, 66, 90};
      _b_87bd0b[66] = new byte[]{62, -43, 31, 59, 59, 37, -59, 70, 30, 67, 24, -85, -95, 29, -55, -33, -108};
      _b_87bd0b[67] = new byte[]{-3, 118, -50, -88, -84, -125, 13, -10};
      _b_87bd0b[68] = new byte[]{-49, 58, -9, -58, -105, -51};
      _b_87bd0b[69] = new byte[]{62, -41, -94, 85, 59, 44, 101, 47, 30, 75, -69};
   }

   private static void _str_chunk_5() {
      _b_87bd0b[70] = new byte[]{-66, -59, 99, -88};
      _b_87bd0b[71] = new byte[]{-117, -108, 48, 16, -114, 102, -26, 105, -128};
      _b_87bd0b[72] = new byte[]{-39, 127, -49, -114, -127, -122, 31, -17, -49};
      _b_87bd0b[73] = new byte[]{-109, -110, -124, -20, -106, 100, 94, -118, -100, 62, -128, 112, 10, 94, 69};
      _b_87bd0b[74] = new byte[]{67, -21, 91, 64, 5, 22, -119, 34, 71, 127, 83, -48, -59, 46, -112};
      _b_87bd0b[75] = new byte[]{-52, -13, 19, -85, -55, 5, -55, -51, -61, 95, 15, 54, 82, 57, -54, 87, 120, 8, -113, 77, -67, 12, 127, -86, -102};
      _b_87bd0b[76] = new byte[]{-112, -126, 110, 15, -43, 118, -27};
      _b_87bd0b[77] = new byte[]{108, -113, -3, 103, 105, 99, 37, 50, 123, 25, -8, -28};
      _b_87bd0b[78] = new byte[]{15, -107, -65, -33, 85, 112, 100, -112, 31, 19, -88, 83, -109, 71, 127, 60, -65, 108};
      _b_87bd0b[79] = new byte[]{-114, -40, 77, 34, -117, 39, -121, 75, -123, 66, 75, -65, 38, 18, -108, -58, 50, 33, -35, -34, -9, 44, 59};
      _b_87bd0b[80] = new byte[]{-24, 119, 9, -128, -85, -115};
      _b_87bd0b[81] = new byte[]{60, 28, -48, -2, 57, -25, 25, -111, 45, -101, -54};
      _b_87bd0b[82] = new byte[]{49, 47, -105, 92};
      _b_87bd0b[83] = new byte[]{30, -113, 22, 111, 76, 115, -64, 2, 12, 19, 22, -7, -123, 123};
      _b_87bd0b[84] = new byte[]{-23, -36, 106, 5, -93, 40, -82};
   }

   private static void _str_chunk_6() {
      _b_87bd0b[85] = new byte[]{-112, -57, 62, 100, -50, 56, -10, 73, -106, 76, 32, -43, 25, 5, -32, -103, 47, 57, -75};
      _b_87bd0b[86] = new byte[]{-40, 85, 72, 57, -117, -105, -97, 107, -54, -63, 73, -111};
      _b_87bd0b[87] = new byte[]{87, 49, -116, 52, 17, -50};
      _b_87bd0b[88] = new byte[]{-126, 55, 67, -113, -36, -56, -117, -94, -124, -68, 93, 62, 29, -30, -111, 109, 32};
      _b_87bd0b[89] = new byte[]{-66, 74, 31, -15, -1};
      _b_87bd0b[90] = new byte[]{21, 0, 106, -128, 71, -16, -67, -39, 6, -84};
      _b_87bd0b[91] = new byte[]{-29, 75, -19, -50, -74};
      _b_87bd0b[92] = new byte[]{-87, 90, -71, 55, -9, -91, 113, 26, -85, -56, -72, -75, 36};
      _b_87bd0b[93] = new byte[]{29, -119, -49, 88, 78, 79, 24, 3, 14, 35, -50, -5, -121, 69, 30, -82, -87, 115, 88, -121, 97, 74};
      _b_87bd0b[94] = new byte[]{-115, -80, 22, -24, -55, 78};
      _b_87bd0b[95] = new byte[]{-75, -2, -61, 90, -21, 1, 11, 119, -77, 117, -35, -21, 42, 43, 14, -72, 18, 29};
      _b_87bd0b[96] = new byte[]{-79, 93, 40, 73, -29, -93, -1, 26, -94, -11, 40, -35};
      _b_87bd0b[97] = new byte[]{-41, 96, 105, 9, -124, -118, -92};
      _b_87bd0b[98] = new byte[]{-44, -30, 104, 125, -118, 29, -96, 80, -46, 105, 118, -52, 94, 36, -69, -103, 119, 31, -15, -128, -66};
      _b_87bd0b[99] = new byte[]{-103, 41, -98, 52, -54, -30, 72, 84, -117, -79};
   }

   private static void _str_chunk_7() {
      _b_87bd0b[100] = new byte[]{-82, -86, -4, 59, -5, 89, 39, 88, -69};
      _b_87bd0b[101] = new byte[]{-126, 114, 8, 68, -47, -76, -34, 40, -112, -29, 8, -43, 25, -120, -39, -73, 54, -124};
      _b_87bd0b[102] = new byte[]{15, 11, 78, -2, 76};
      _b_87bd0b[103] = new byte[]{48, 38, 3, 68, 110, -39, -53, 105, 36, -76, 2, -63, -67};
      _b_87bd0b[104] = new byte[]{68, -29, 98, 100, 22, 30, -76, 14, 86, 115};
      _b_87bd0b[105] = new byte[]{31, 46, -114, 18, 82, -48, 95};
      _b_87bd0b[106] = new byte[]{-5, -74, -83, 110, -91, 73, 101, 67, -3, 61, -77, -33, 117, 126, 102, -118, 68, 72, 38};
      _b_87bd0b[107] = new byte[]{123, -1, -57, 11, 41, 12, 16, 86, 104, 85};
      _b_87bd0b[108] = new byte[]{3, -122, 47};
      _b_87bd0b[109] = new byte[]{82, -73, -53, -79, 12, 72, 3, -100, 86, 47, -42};
      _b_87bd0b[110] = new byte[]{-99, -13, 61, -47, -49, 13, -22, -125, -113, 97, 60, 120, 7, 48};
      _b_87bd0b[111] = new byte[]{-56, -80, 81, 118};
      _b_87bd0b[112] = new byte[]{81, 17, 16, -44, 15, -18, -40, -7, 66, -117, 25, 73};
      _b_87bd0b[113] = new byte[]{100, 56, -106, -16, 54, -50, 64, -99};
      _b_87bd0b[114] = new byte[]{63, -15, -31, -114, 121};
   }

   private static void _str_chunk_8() {
      _b_87bd0b[115] = new byte[]{118, 46, -67, -2, 40, -47, 117, -45, 109, -68, -67, 117, -15};
      _b_87bd0b[116] = new byte[]{21, 24, -56, -112, 71, -26, 30, -1, 6, -76, -55, 56};
      _b_87bd0b[117] = new byte[]{-107, 68, -80, 96, -57, -78, 103, 58, -122, -26, -80, -3};
      _b_87bd0b[118] = new byte[]{86, -19, -38, 6, 0, 8};
      _b_87bd0b[119] = new byte[]{99, 91, -101, 103, 61, -92, 83, 74, 120, -33, -122, -3, -12, -97};
      _b_87bd0b[120] = new byte[]{-55, -99, -19, 13, -102, 95, 58, 83, -37, 11, -19, -110, 83, 81};
      _b_87bd0b[121] = new byte[]{-71, 101, 103, 52, -15, -117, -72};
      _b_87bd0b[122] = new byte[]{-94, -81, 37, -118, -4, 80, -19, -89, -89, 34, 46, 7, 53, 105, -10};
      _b_87bd0b[123] = new byte[]{21, -51, 77, 26, 71, 50, -102, 78, 7, 95, 76, -77};
      _b_87bd0b[124] = new byte[]{-41, 36, -125, 88, -58, -50, 94, 48, -118, -19, -114, -60, 23, -3};
      _b_87bd0b[125] = new byte[]{103, 8, 89, -73, 45, -13, -37, -45, 117, -113, 72, 36, -31, -56, -120, 89, -99, -16, -38, 87, 24, -20, 51, -73};
      _b_87bd0b[126] = new byte[]{-112, -5, 11, 53, -127, 22, -53, 83, -33};
      _b_87bd0b[127] = new byte[]{56, -95, -38, -121, 37, 83, 15};
      _b_87bd0b[128] = new byte[]{-80, -2, -28, -27, -10};
      _b_87bd0b[129] = new byte[]{97, 77, -69, 78, 51, -77};
   }

   private static LegacyMenuCommands _native_api_25(JavaPlugin var0) {
      switch ((9813 * 9814 & 1) != 0 ? -985738003 : 433062002) {
         case -985738003:
            throw null;
         case 433062002:
            switch (!Bukkit.isPrimaryThread() ? -145341139 : -268373771) {
               case -268373771:
                  return new LegacyMenuCommands(var0);
               case -145341139:
                  throw new IllegalStateException(
                     new String(
                        new char[]{
                           (char)('贕' ^ '赜'),
                           (char)('틕' ^ '튻'),
                           (char)(4409 ^ 4426),
                           (char)('푈' ^ '퐼'),
                           (char)(10881 ^ 10976),
                           (char)('ꖂ' ^ 'ꗮ'),
                           (char)(28999 ^ 28971),
                           (char)(8201 ^ 8233),
                           (char)('ꏰ' ^ 'ꎝ'),
                           (char)('闤' ^ '閁'),
                           (char)('Ɪ' ^ 'Ꟁ'),
                           (char)('黨' ^ '麝'),
                           (char)('蔫' ^ '蔋'),
                           (char)('\udfda' ^ '\udfb9'),
                           (char)(12900 ^ 12811),
                           (char)(14316 ^ 14209),
                           (char)(32557 ^ 32576),
                           (char)('개' ^ '걽'),
                           (char)('\uea8a' ^ '\ueae4'),
                           (char)('즧' ^ '짃'),
                           (char)(31401 ^ 31450),
                           (char)(25784 ^ 25752),
                           (char)('靏' ^ '霠'),
                           (char)(12168 ^ 12262),
                           (char)('뿾' ^ '뿞'),
                           (char)(30053 ^ 29969),
                           (char)(9730 ^ 9834),
                           (char)('벧' ^ '볂'),
                           (char)('삆' ^ '삦'),
                           (char)(23119 ^ 23100),
                           (char)(15332 ^ 15233),
                           (char)('赣' ^ '贑'),
                           (char)('ꣀ' ^ 'ꢶ'),
                           (char)('\ue535' ^ '\ue550'),
                           (char)('쎰' ^ '쏂'),
                           (char)('\ude29' ^ '\ude09'),
                           (char)(16834 ^ 16822),
                           (char)('쟘' ^ '잰'),
                           (char)('넧' ^ '녕'),
                           (char)(23155 ^ 23062),
                           (char)(8724 ^ 8821),
                           (char)(21663 ^ 21755)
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

   private static void _native_api_26(Player var0, String var1) {
      switch ((5110 * 5111 & 1) != 0 ? 696014144 : -626729149) {
         case -626729149:
            switch (!Bukkit.isPrimaryThread() ? -1765186448 : 1104584738) {
               case -1765186448:
                  throw new IllegalStateException(
                     new String(
                        new char[]{
                           (char)('迫' ^ '辤'),
                           (char)('왠' ^ '옐'),
                           (char)(7016 ^ 6925),
                           (char)('螸' ^ '蟖'),
                           (char)(15446 ^ 15478),
                           (char)('퇉' ^ '톤'),
                           (char)(30982 ^ 31075),
                           (char)('ꅶ' ^ 'ꄘ'),
                           (char)('줵' ^ '쥀'),
                           (char)('힘' ^ 'ퟫ'),
                           (char)('鶓' ^ '鶳'),
                           (char)(30129 ^ 30174),
                           (char)('蘢' ^ '虌'),
                           (char)(15207 ^ 15175),
                           (char)('쨤' ^ '쩐'),
                           (char)('챧' ^ '찏'),
                           (char)(31043 ^ 31014),
                           (char)('꺛' ^ '꺻'),
                           (char)(26588 ^ 26543),
                           (char)(31152 ^ 31189),
                           (char)('볧' ^ '법'),
                           (char)(28801 ^ 28919),
                           (char)(25331 ^ 25238),
                           (char)(14650 ^ 14664),
                           (char)(19127 ^ 19095),
                           (char)('芨' ^ '苜'),
                           (char)('锛' ^ '镳'),
                           (char)('\udf2f' ^ '\udf5d'),
                           (char)(25428 ^ 25393),
                           (char)(8286 ^ 8255),
                           (char)(23165 ^ 23065)
                        }
                     )
                  );
               case 1104584738:
                  _jvm_bridge_33(_jvm_bridge_32(), Objects.requireNonNull(var1), Objects.requireNonNull(var0), null).open();
                  return;
               default:
                  throw null;
            }
         case 696014144:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_27(PlayerCommandPreprocessEvent var1) {
      switch ((9142 * 9143 & 1) != 0 ? -928344586 : -1695229806) {
         case -1695229806:
            switch (this.closed ? 774935926 : 478772446) {
               case 478772446:
                  String[] var2 = var1.getMessage()
                     .substring((137400933 ^ -137400932) + ((137400933 & -137400932) << 1))
                     .trim()
                     .split(new String(new char[]{(char)('긏' ^ '깓'), (char)('볧' ^ '범'), (char)(20253 ^ 20278)}));
                  String var3 = var2[-141703386 + 141703386].toLowerCase(Locale.ROOT);
                  switch (var3.startsWith(
                        new String(
                           new char[]{
                              (char)(19347 ^ 19441),
                              (char)(23577 ^ 23668),
                              (char)('ꚝ' ^ '\ua6f8'),
                              (char)(19139 ^ 19117),
                              (char)(26999 ^ 26882),
                              (char)('ꊾ' ^ 'ꊄ')
                           }
                        )
                     )
                     ? -262537206
                     : 1037005299) {
                     case -262537206:
                        var3 = var3.substring(-1097008144 ^ -1097008138);
                     case 1037005299:
                        LegacyMenuCommands.Route var4 = this.labels.get(var3);
                        switch (var4 != null ? 1519944119 : 612778735) {
                           case 612778735:
                              return;
                           case 1519944119:
                              switch (var4.command
                                    .equals(
                                       new String(
                                          new char[]{
                                             (char)('Ꜷ' ^ 'ꝓ'),
                                             (char)('\ue034' ^ '\ue05a'),
                                             (char)(19695 ^ 19596),
                                             (char)('솰' ^ '쇘'),
                                             (char)(8789 ^ 8756),
                                             (char)(10387 ^ 10493),
                                             (char)(29507 ^ 29495)
                                          }
                                       )
                                    )
                                 ? 1954416588
                                 : 56437901) {
                                 case 1954416588:
                                    switch (var2.length > (69129603 ^ -69129602) + ((69129603 & -69129602) << 1) ? -728910975 : 2025800248) {
                                       case -728910975:
                                          return;
                                       case 2025800248:
                                          break;
                                       default:
                                          throw null;
                                    }
                                 case 56437901:
                                    var1.setCancelled(((-175951132 + 175951133) != 0));
                                    _jvm_bridge_34(this, var1.getPlayer(), var4, Arrays.copyOfRange(var2, -58929025 + 58929026, var2.length));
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
               case 774935926:
                  return;
               default:
                  throw null;
            }
         case -928344586:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_28(CommandSender var1, LegacyMenuCommands.Route var2, String[] var3) {
      if ((6381 * 6382 & 1) != 0) {
         throw null;
      } else if (this.closed) {
         return ((-203062158 + 203062159) != 0);
      } else if (var2.command.equals(_str_fadd96(0, 962259248)) && var3.length > 0) {
         Command var10 = Bukkit.getCommandMap().getCommand(_str_fadd96(1, -1485991468));
         if (var10 == null) {
            var1.sendMessage(_str_fadd96(2, 87368224));
         } else {
            var10.execute(var1, _str_fadd96(0, 962259248), var3);
         }

         return ((-224209198 + 224209199) != 0);
      } else if (var1 instanceof Player var4) {
         String var5 = var2.command.equals(_str_fadd96(4, 1099438809))
            ? _jvm_bridge_35(var3.length == 0 ? "" : var3[(109587947 ^ -109587947) + ((109587947 & -109587947) << 1)])
            : var2.menu;

         try {
            _jvm_bridge_36(var4, var5);
         } catch (RuntimeException var9) {
            Logger var10000 = this.plugin.getLogger();
            Level var10001 = Level.SEVERE;
            String var8 = var4.getName();
            var10000.log(var10001, _str_fadd96(5, 776989239) + var5 + _str_fadd96(6, -1944647907) + var8, (Throwable)var9);
            var4.sendMessage(_str_fadd96(7, 1792947559));
         }

         return ((-1019334630 ^ -1019334629) != 0);
      } else {
         var1.sendMessage(_str_fadd96(3, -469953344));
         return (((166688782 ^ -166688781) + ((166688782 & -166688781) << 1)) != 0);
      }
   }

   private static String _native_api_29(String var0) {
      switch ((5130 * 5131 & 1) != 0 ? -104966602 : 669763343) {
         case -104966602:
            throw null;
         case 669763343:
            return _jvm_bridge_37()
               .getOrDefault(
                  var0.toLowerCase(Locale.ROOT),
                  new String(
                     new char[]{
                        (char)(10078 ^ 10042),
                        (char)(25280 ^ 25263),
                        (char)('\ude28' ^ '\ude46'),
                        (char)(17630 ^ 17581),
                        (char)('뢽' ^ '룕'),
                        (char)(21890 ^ 21997),
                        (char)('膥' ^ '臕'),
                        (char)(8940 ^ 8918),
                        (char)(25539 ^ 25518),
                        (char)(30392 ^ 30425),
                        (char)(4443 ^ 4402),
                        (char)('豚' ^ '谴')
                     }
                  )
               );
         default:
            throw null;
      }
   }

   private void _native_api_30() {
      switch ((282 * 283 & 1) != 0 ? -277322795 : 2018672272) {
         case -277322795:
            throw null;
         case 2018672272:
            switch (this.closed ? -35712446 : -2104640244) {
               case -2104640244:
                  this.closed = (((93171911 ^ -93171910) + ((93171911 & -93171910) << 1)) != 0);
                  HandlerList.unregisterAll(this);
                  CommandMap var1 = Bukkit.getCommandMap();
                  Map var2 = var1.getKnownCommands();
                  Iterator var3 = new LinkedHashMap(var2).entrySet().iterator();

                  while (true) {
                     switch (var3.hasNext() ? -748808749 : -2076546178) {
                        case -2076546178:
                           var3 = this.registered.iterator();

                           while (true) {
                              switch (var3.hasNext() ? -844903185 : 1753391987) {
                                 case -844903185:
                                    LegacyMenuCommands.Shortcut var6 = (LegacyMenuCommands.Shortcut)var3.next();
                                    _jvm_bridge_38(var6, var1);
                                    switch (1726424965) {
                                       case 1726424965:
                                          continue;
                                       default:
                                          throw null;
                                    }
                                 case 1753391987:
                                    this.registered.clear();
                                    this.labels.clear();
                                    return;
                                 default:
                                    throw null;
                              }
                           }
                        case -748808749:
                           Entry var4 = (Entry)var3.next();
                           switch (this.registered.contains(var4.getValue()) ? 53288880 : -1578312705) {
                              case -1578312705:
                                 break;
                              case 53288880:
                                 var2.remove(var4.getKey(), var4.getValue());
                                 break;
                              default:
                                 throw null;
                           }

                           switch (-2005739674) {
                              case -2005739674:
                                 continue;
                              default:
                                 throw null;
                           }
                        default:
                           throw null;
                     }
                  }
               case -35712446:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static List<LegacyMenuCommands.Route> _native_api_31() {
      switch ((2581 * 2582 & 1) != 0 ? 185663362 : -1436717753) {
         case -1436717753:
            LegacyMenuCommands.Route[] var10000 = new LegacyMenuCommands.Route[(84565508 ^ -84565479) + ((84565508 & -84565479) << 1)];
            var10000[(260851305 ^ -260851305) + ((260851305 & -260851305) << 1)] = new LegacyMenuCommands.Route(
               _str_fadd96(8, -924678964), _str_fadd96(9, -1230417908), List.of()
            );
            var10000[108472237 ^ 108472236] = new LegacyMenuCommands.Route(
               _str_fadd96(4, 1099438809),
               _str_fadd96(10, 393317974),
               List.of(_str_fadd96(11, -180844438), _str_fadd96(12, 1405401159), _str_fadd96(13, 831229405), _str_fadd96(14, -1638727707))
            );
            var10000[-1207130533 ^ -1207130535] = new LegacyMenuCommands.Route(
               _str_fadd96(15, 2082145571),
               _str_fadd96(16, -634506148),
               List.of(_str_fadd96(17, -1191855971), _str_fadd96(18, 649912769), _str_fadd96(19, -2025534009), _str_fadd96(20, 1695573307))
            );
            var10000[(181450497 ^ -181450494) + ((181450497 & -181450494) << 1)] = new LegacyMenuCommands.Route(
               _str_fadd96(21, -1009296705),
               _str_fadd96(22, -1583449586),
               List.of(_str_fadd96(23, 262315145), _str_fadd96(24, -328596266), _str_fadd96(25, 1244732329))
            );
            var10000[(24830857 ^ -24830853) + ((24830857 & -24830853) << 1)] = new LegacyMenuCommands.Route(
               _str_fadd96(26, 687372719), _str_fadd96(27, -1769732997), List.of(_str_fadd96(28, 2001444227))
            );
            var10000[2040898719 ^ 2040898714] = new LegacyMenuCommands.Route(
               _str_fadd96(29, -720185443), _str_fadd96(30, -1277521195), List.of(_str_fadd96(31, 300867546), _str_fadd96(32, -4829438))
            );
            var10000[110024323 ^ 110024325] = new LegacyMenuCommands.Route(_str_fadd96(33, 1551711975), _str_fadd96(34, 973393980), List.of());
            var10000[(32558362 ^ -32558355) + ((32558362 & -32558355) << 1)] = new LegacyMenuCommands.Route(
               _str_fadd96(35, -1731176347), _str_fadd96(36, 110593023), List.of()
            );
            var10000[(227750076 ^ -227750068) + ((227750076 & -227750068) << 1)] = new LegacyMenuCommands.Route(
               _str_fadd96(37, -413193959), _str_fadd96(38, 1164375879), List.of()
            );
            var10000[46129636 ^ 46129645] = new LegacyMenuCommands.Route(
               _str_fadd96(39, 589948312), _str_fadd96(40, -2114867153), List.of(_str_fadd96(41, 1874393777))
            );
            var10000[-59112050 + 59112060] = new LegacyMenuCommands.Route(_str_fadd96(42, -867968426), _str_fadd96(43, -1442060700), List.of());
            var10000[-89600780 + 89600791] = new LegacyMenuCommands.Route(_str_fadd96(44, 148052759), _str_fadd96(45, -157604741), List.of());
            var10000[(211211573 ^ -211211561) + ((211211573 & -211211561) << 1)] = new LegacyMenuCommands.Route(
               _str_fadd96(46, 1420671419), _str_fadd96(47, 896899404), List.of()
            );
            var10000[1867678871 ^ 1867678874] = new LegacyMenuCommands.Route(_str_fadd96(48, -1824730062), _str_fadd96(49, 1908732672), List.of());
            var10000[-264370245 + 264370259] = new LegacyMenuCommands.Route(
               _str_fadd96(50, -544208039),
               _str_fadd96(51, -1135109612),
               List.of(_str_fadd96(52, 438240015), _str_fadd96(53, -131688215), _str_fadd96(54, 1726658293))
            );
            var10000[-166578233 + 166578248] = new LegacyMenuCommands.Route(
               _str_fadd96(55, -994945157), _str_fadd96(56, -1518777336), List.of(_str_fadd96(57, 50356851))
            );
            var10000[-109675783 + 109675799] = new LegacyMenuCommands.Route(_str_fadd96(58, -506720911), _str_fadd96(45, -157604741), List.of());
            var10000[-1962532255 ^ -1962532240] = new LegacyMenuCommands.Route(_str_fadd96(59, 1335109458), _str_fadd96(60, 744174649), List.of());
            var10000[(182742367 ^ -182742349) + ((182742367 & -182742349) << 1)] = new LegacyMenuCommands.Route(
               _str_fadd96(0, 962259248), _str_fadd96(61, -1973226567), List.of(_str_fadd96(62, 1748363344))
            );
            var10000[-119210442 + 119210461] = new LegacyMenuCommands.Route(_str_fadd96(63, -688066624), _str_fadd96(64, -1266360143), List.of());
            var10000[(154471140 ^ -154471120) + ((154471140 & -154471120) << 1)] = new LegacyMenuCommands.Route(
               _str_fadd96(65, 357581507), _str_fadd96(66, -216559011), List.of()
            );
            var10000[(173937660 ^ -173937639) + ((173937660 & -173937639) << 1)] = new LegacyMenuCommands.Route(
               _str_fadd96(67, 1373579414), _str_fadd96(45, -157604741), List.of()
            );
            var10000[1610721393 ^ 1610721383] = new LegacyMenuCommands.Route(_str_fadd96(68, 1072063652), _str_fadd96(69, -1649766307), List.of());
            var10000[(205805528 ^ -205805505) + ((205805528 & -205805505) << 1)] = new LegacyMenuCommands.Route(
               _str_fadd96(70, 2054261468), _str_fadd96(71, -667364376), List.of()
            );
            var10000[-1313833005 ^ -1313833013] = new LegacyMenuCommands.Route(_str_fadd96(72, 1187066546), _str_fadd96(73, 613209584), List.of());
            var10000[(185279657 ^ -185279632) + ((185279657 & -185279632) << 1)] = new LegacyMenuCommands.Route(
               _str_fadd96(74, -2058116296), _str_fadd96(75, 1662760111), List.of()
            );
            var10000[-966326050 ^ -966326076] = new LegacyMenuCommands.Route(_str_fadd96(76, -1054686228), _str_fadd96(77, -1342846961), List.of());
            var10000[-244470241 + 244470268] = new LegacyMenuCommands.Route(_str_fadd96(78, 230540896), _str_fadd96(79, -364535827), List.of());
            var10000[(41693650 ^ -41693622) + ((41693650 & -41693622) << 1)] = new LegacyMenuCommands.Route(
               _str_fadd96(80, 1208821635), _str_fadd96(81, 920148831), List.of()
            );
            return List.of(var10000);
         case 185663362:
            throw null;
         default:
            throw null;
      }
   }

   private static MenuLoader _jvm_bridge_32() {
      return BruhFunMenu.menuLoader();
   }

   private static Menu _jvm_bridge_33(MenuLoader var0, String var1, Player var2, Menu var3) {
      return var0.create(var1, var2, var3);
   }

   private static boolean _jvm_bridge_34(LegacyMenuCommands var0, CommandSender var1, LegacyMenuCommands.Route var2, String[] var3) {
      return var0.execute(var1, var2, var3);
   }

   private static String _jvm_bridge_35(String var0) {
      return resolveDonshop(var0);
   }

   private static void _jvm_bridge_36(Player var0, String var1) {
      open(var0, var1);
   }

   private static Map _jvm_bridge_37() {
      return _f_a1be3c();
   }

   private static boolean _jvm_bridge_38(LegacyMenuCommands.Shortcut var0, CommandMap var1) {
      return var0.unregister(var1);
   }

   private static record Route(String command, String menu, List<String> aliases) {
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
      private static String[] _c_a0ba77;
      private static byte[][] _b_656f77;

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

      public String command() {
         return this._native_api_14();
      }

      public String menu() {
         return this._native_api_15();
      }

      public List<String> aliases() {
         return this._native_api_16();
      }

      private static void _sec_528a72() {
      }

      static {
         _native_clinit_17();
      }

      private static String _str_68de66(int var0, int var1) {
         String var2 = _c_a0ba77[var0];
         switch (var2 != null ? 973410207 : -425941511) {
            case -425941511:
               byte[] var3 = _b_656f77[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  -29,
                  33,
                  -15,
                  -121,
                  41,
                  -67,
                  -49,
                  98,
                  5,
                  -5,
                  -124,
                  -14,
                  25,
                  -23,
                  -35,
                  46,
                  -92,
                  90,
                  -120,
                  -5,
                  34,
                  118,
                  -22,
                  -99,
                  19,
                  123,
                  -8,
                  -119,
                  -1,
                  106,
                  82,
                  -78
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? -1791087868 : 245809732) {
                     case -1791087868:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (-944848896) {
                           case -944848896:
                              continue;
                           default:
                              throw null;
                        }
                     case 245809732:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_a0ba77[var0] = var7;
                        return var7;
                     default:
                        throw null;
                  }
               }
            case 973410207:
               return var2;
            default:
               throw null;
         }
      }

      private static void _str_chunk_0() {
         _b_656f77[0] = new byte[]{28, -12, 50, -104, -107, 125, 7, 113, -75, 117, 74, -20, -68, 45};
         _b_656f77[1] = new byte[]{-125, -72, 22, 10, 81, 32, 124, -17, 101, 119, 114, 113, 101, 120, 58, -77, -118, -60, 122, 118, 64, -5, 11, 28};
         _b_656f77[2] = new byte[]{-32, 6, 72, -76, 105, -120, 96, 83, 91};
         _b_656f77[3] = new byte[]{3, -59, -105, 66, -122, 84, -86};
         _b_656f77[4] = new byte[]{-119, 28, -24, -28, 87};
         _b_656f77[5] = new byte[]{36, 38, 52, -126, -18, -69};
      }

      private String _native_api_11() {
         switch ((8858 * 8859 & 1) != 0 ? 793572833 : -1529022944) {
            case -1529022944:
               return _jvm_bridge_18(this);
            case 793572833:
               throw null;
            default:
               throw null;
         }
      }

      private int _native_api_12() {
         switch ((8237 * 8238 & 1) != 0 ? -190260403 : 1613602315) {
            case -190260403:
               throw null;
            case 1613602315:
               return _jvm_bridge_19(this);
            default:
               throw null;
         }
      }

      private boolean _native_api_13(Object var1) {
         switch ((9082 * 9083 & 1) != 0 ? 1953205939 : 565156012) {
            case 565156012:
               return _jvm_bridge_20(this, var1);
            case 1953205939:
               throw null;
            default:
               throw null;
         }
      }

      private String _native_api_14() {
         switch ((1004 * 1005 & 1) != 0 ? 1810786494 : -1850511009) {
            case -1850511009:
               return this.command;
            case 1810786494:
               throw null;
            default:
               throw null;
         }
      }

      private String _native_api_15() {
         switch ((1557 * 1558 & 1) != 0 ? 1950049272 : -1238372841) {
            case -1238372841:
               return this.menu;
            case 1950049272:
               throw null;
            default:
               throw null;
         }
      }

      private List<String> _native_api_16() {
         switch ((3466 * 3467 & 1) != 0 ? -1902930038 : 2095540554) {
            case -1902930038:
               throw null;
            case 2095540554:
               return this.aliases;
            default:
               throw null;
         }
      }

      private static void _native_clinit_17() {
         _c_a0ba77 = new String[6];
         _b_656f77 = new byte[6][];
         _str_chunk_0();
         _sec_528a72();
      }

      private static String _jvm_bridge_18(LegacyMenuCommands.Route var0) {
         return ("LegacyMenuCommands.Route[command=" + (var0).command() + ", menu=" + (var0).menu() + ", aliases=" + (var0).aliases() + "]");
      }

      private static int _jvm_bridge_19(LegacyMenuCommands.Route var0) {
         return java.util.Objects.hash((var0).command(), (var0).menu(), (var0).aliases());
      }

      private static boolean _jvm_bridge_20(LegacyMenuCommands.Route var0, Object var1) {
         return ((var1) instanceof LegacyMenuCommands.Route _o && java.util.Objects.equals((var0).command(), _o.command()) && java.util.Objects.equals((var0).menu(), _o.menu()) && java.util.Objects.equals((var0).aliases(), _o.aliases()));
      }
   }

   private final class Shortcut extends Command implements PluginIdentifiableCommand {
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
      private final LegacyMenuCommands.Route route;
      private static String[] _c_734ce0;
      private static byte[][] _b_bc39a9;

      private Shortcut(LegacyMenuCommands.Route var2) {
         String var10001 = var2.command;
         String var10002 = new String(
            new char[]{
               (char)(23983 ^ 22961),
               (char)(14946 ^ 15904),
               (char)(16483 ^ 17497),
               (char)('荁' ^ '蜁'),
               (char)('蝋' ^ '茀'),
               (char)(22986 ^ 23944),
               (char)('쑏' ^ '쀃'),
               (char)('鵾' ^ '鵞'),
               (char)(7650 ^ 6622),
               (char)(28496 ^ 27493),
               (char)(32448 ^ 31485),
               (char)(31929 ^ 30967)
            }
         );
         String var3 = var2.command;
         super(var10001, var10002, new String(new char[]{(char)(22490 ^ 22517)}) + var3, var2.aliases);
         this.route = var2;
      }

      public Plugin getPlugin() {
         return this._native_api_12();
      }

      public boolean execute(CommandSender var1, String var2, String[] var3) {
         return this._native_api_13(var1, var2, var3);
      }

      public List<String> tabComplete(CommandSender var1, String var2, String[] var3) {
         return this._native_api_14(var1, var2, var3);
      }

      private static boolean kolbasa8305726149(String var0, String var1) {
         switch ((3728 * 3729 & 1) != 0 ? 1392287965 : -1919564168) {
            case -1919564168:
               return var1.toLowerCase(Locale.ROOT).startsWith(var0);
            case 1392287965:
               throw null;
            default:
               throw null;
         }
      }

      private static Predicate _lambda_bridge_5(String var0) {
         return _jvm_bridge_15(var0);
      }

      private static void _sec_d5df65() {
      }

      static {
         _native_clinit_16();
      }

      private static String _str_2605cd(int var0, int var1) {
         String var2 = _c_734ce0[var0];
         switch (var2 != null ? 1917528929 : -1112583776) {
            case -1112583776:
               byte[] var3 = _b_bc39a9[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  -81,
                  -125,
                  40,
                  40,
                  -39,
                  69,
                  -57,
                  38,
                  -40,
                  100,
                  86,
                  -56,
                  49,
                  -41,
                  -109,
                  58,
                  -34,
                  40,
                  -45,
                  -16,
                  -107,
                  64,
                  4,
                  -16,
                  -113,
                  53,
                  -10,
                  -17,
                  77,
                  73,
                  -50,
                  -31
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? 1864726674 : -2029665875) {
                     case -2029665875:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_734ce0[var0] = var7;
                        return var7;
                     case 1864726674:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (1780278199) {
                           case 1780278199:
                              continue;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               }
            case 1917528929:
               return var2;
            default:
               throw null;
         }
      }

      private static void _str_chunk_0() {
         _b_bc39a9[0] = new byte[]{-45, -51, -22, 116, -26, 30, 14, 118, -21, 113, -103, -107, 23, -120};
         _b_bc39a9[1] = new byte[]{81, 110, -56, -26, 63, -84, 115, -24, 38, -100, -89, 8, -45, 50, 115, -28, 110, -62, 38, 62, 105, -71, -30, 50};
         _b_bc39a9[2] = new byte[]{79, 43, -112, 88, 122, -1, 105, 84, 101};
         _b_bc39a9[3] = new byte[]{58, 116, 79, -82, 3, -65, -93};
         _b_bc39a9[4] = new byte[]{-61, 94, 50, 8, -95};
         _b_bc39a9[5] = new byte[]{46, -40, -18, 110, 88, 31};
      }

      private Plugin _native_api_12() {
         switch ((4946 * 4947 & 1) != 0 ? 311293111 : -745713632) {
            case -745713632:
               return LegacyMenuCommands.this.plugin;
            case 311293111:
               throw null;
            default:
               throw null;
         }
      }

      private boolean _native_api_13(CommandSender var1, String var2, String[] var3) {
         switch ((6212 * 6213 & 1) != 0 ? -378644399 : 956665770) {
            case -378644399:
               throw null;
            case 956665770:
               return _jvm_bridge_17(LegacyMenuCommands.this, var1, this.route, var3);
            default:
               throw null;
         }
      }

      private List<String> _native_api_14(CommandSender var1, String var2, String[] var3) {
         switch ((2750 * 2751 & 1) != 0 ? -419248427 : 1251122734) {
            case -419248427:
               throw null;
            case 1251122734:
               switch (this.route.command.equals(new String(new char[]{(char)(12689 ^ 12789), (char)('둣' ^ '됐')})) ? 869030615 : -302982650) {
                  case 869030615:
                     switch (var3.length != (139992311 ^ -139992310) + ((139992311 & -139992310) << 1) ? -1032489791 : 1917309531) {
                        case -1032489791:
                           break;
                        case 1917309531:
                           String var4 = var3[1854684793 ^ 1854684793].toLowerCase(Locale.ROOT);
                           return LegacyMenuCommands.DONSHOP_SUGGESTIONS.stream().filter(_jvm_bridge_18(var4)).toList();
                        default:
                           throw null;
                     }
                  case -302982650:
                     return List.of();
                  default:
                     throw null;
               }
            default:
               throw null;
         }
      }

      private static Predicate _jvm_bridge_15(String var0) {
         return LegacyMenuCommands.Shortcut::kolbasa8305726149;
      }

      private static void _native_clinit_16() {
         _c_734ce0 = new String[6];
         _b_bc39a9 = new byte[6][];
         _str_chunk_0();
         _sec_d5df65();
      }

      private static boolean _jvm_bridge_17(LegacyMenuCommands var0, CommandSender var1, LegacyMenuCommands.Route var2, String[] var3) {
         return var0.execute(var1, var2, var3);
      }

      private static Predicate _jvm_bridge_18(String var0) {
         return _lambda_bridge_5(var0);
      }
   }
}
