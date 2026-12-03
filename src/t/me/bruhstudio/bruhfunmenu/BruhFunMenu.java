package t.me.bruhstudio.bruhfunmenu;

import dev.by1337.cmd.Argument;
import dev.by1337.cmd.ArgumentMap;
import dev.by1337.cmd.Command;
import dev.by1337.cmd.CommandExecutor;
import dev.by1337.cmd.Requires;
import dev.by1337.cmd.argument.ArgumentStrings;
import dev.by1337.core.command.bcmd.CommandError;
import dev.by1337.core.command.bcmd.CommandWrapper;
import dev.by1337.core.command.bcmd.argument.ArgumentPlayers;
import dev.by1337.core.command.bcmd.requires.RequiresPermission;
import dev.by1337.core.util.RepositoryUtil;
import dev.by1337.core.util.io.ResourceUtil;
import dev.by1337.core.util.reflect.ClasspathUtil;
import dev.by1337.core.util.text.minimessage.MiniMessage;
import dev.by1337.item.ItemModel;
import dev.by1337.yaml.YamlMap;
import dev.by1337.yaml.YamlValue;
import dev.by1337.yaml.codec.YamlCodec;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.format.TextColor;
import org.bukkit.NamespacedKey;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import t.me.bruhstudio.bruhfunmenu.api.BMenuApi;
import t.me.bruhstudio.bruhfunmenu.command.ExecuteContext;
import t.me.bruhstudio.bruhfunmenu.command.argument.ArgumentMenuConfig;
import t.me.bruhstudio.bruhfunmenu.command.menu.OpenCommands;
import t.me.bruhstudio.bruhfunmenu.hook.Metrics;
import t.me.bruhstudio.bruhfunmenu.hook.ResourcePackTracker;
import t.me.bruhstudio.bruhfunmenu.hook.kolbasa0516278394;
import t.me.bruhstudio.bruhfunmenu.listener.PlayerInputListener;
import t.me.bruhstudio.bruhfunmenu.loader.MenuCodecRegistry;
import t.me.bruhstudio.bruhfunmenu.loader.MenuConfig;
import t.me.bruhstudio.bruhfunmenu.loader.MenuLoader;
import t.me.bruhstudio.bruhfunmenu.menu.Menu;
import t.me.bruhstudio.bruhfunmenu.menu.select.SelectMenuConfig;
import t.me.bruhstudio.bruhfunmenu.migration.commands.LegacyMenuCommands;
import t.me.bruhstudio.bruhfunmenu.registry.RegistryLike;
import t.me.bruhstudio.bruhfunmenu.yaml.BoostedYamlMaps;
import t.me.bruhstudio.bruhfunsettings.config.bridge.PluginConfig;

public class BruhFunMenu extends JavaPlugin {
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
   private PluginConfig commonPluginConfig;
   private static final Logger log = LoggerFactory.getLogger(_str_7a1334(50, -1280815215));
   private static MenuLoader loader;
   private CommandWrapper commandWrapper;
   private OpenCommands openCommands;
   private LegacyMenuCommands legacyMenuCommands;
   private Metrics metrics;
   private YamlMap config;
   private PlayerInputListener playerInputListener;
   private static String[] _c_a85b4b = new String[57];
   private static byte[][] _b_ad03f2 = new byte[57][];

   private synchronized PluginConfig commonPluginConfig() {
      return this._native_api_48();
   }

   public FileConfiguration getConfig() {
      return this._native_api_49();
   }

   public void reloadConfig() {
      this._native_api_50();
   }

   public void saveConfig() {
      this._native_api_51();
   }

   public void saveDefaultConfig() {
      this._native_api_52();
   }

   public BruhFunMenu() {
      Path var1 = this.getDataFolder()
         .toPath()
         .resolve(
            new String(
               new char[]{
                  (char)('쨋' ^ '쨥'),
                  (char)(8275 ^ 8255),
                  (char)('션' ^ '성'),
                  (char)('뙛' ^ '똹'),
                  (char)('뵔' ^ '봦'),
                  (char)('裼' ^ '袝'),
                  (char)('輀' ^ '轲'),
                  (char)(19650 ^ 19627),
                  (char)('\ue7ea' ^ '\ue78f'),
                  (char)('艏' ^ '舼')
               }
            )
         );

      try {
         ClasspathUtil.addUrl(
            this,
            RepositoryUtil.download(
               new String(
                  new char[]{
                     (char)('飃' ^ '颫'),
                     (char)('\ue5c1' ^ '\ue5b5'),
                     (char)(12608 ^ 12596),
                     (char)('\ua8cd' ^ 'ꢽ'),
                     (char)('ꍀ' ^ 'ꌳ'),
                     (char)('鲥' ^ '鲟'),
                     (char)('풧' ^ '품'),
                     (char)(30371 ^ 30348),
                     (char)(11295 ^ 11373),
                     (char)('빋' ^ '븮'),
                     (char)(20243 ^ 20323),
                     (char)(12627 ^ 12604),
                     (char)('튌' ^ '튢'),
                     (char)('뺆' ^ '뻤'),
                     (char)(12876 ^ 12853),
                     (char)(28421 ^ 28468),
                     (char)(21797 ^ 21782),
                     (char)(4236 ^ 4287),
                     (char)(13416 ^ 13407),
                     (char)('힂' ^ '\ud7ac'),
                     (char)('댍' ^ '덾'),
                     (char)(14456 ^ 14344),
                     (char)(20351 ^ 20254),
                     (char)('ꁦ' ^ 'ꀅ'),
                     (char)('눝' ^ '뉸'),
                     (char)('\udbc2' ^ '\udbed'),
                     (char)(4437 ^ 4391),
                     (char)('骞' ^ '髻'),
                     (char)('땱' ^ '딝'),
                     (char)('뚈' ^ '뛭'),
                     (char)(22640 ^ 22545),
                     (char)(19409 ^ 19362),
                     (char)('臌' ^ '膩'),
                     (char)('\ue1c9' ^ '\ue1ba')
                  }
               ),
               _str_7a1334(0, 1434326266),
               var1
            )
         );
      } catch (Exception var3) {
         log.warn(_str_7a1334(1, -884277378), var3);
      }
   }

   public void onLoad() {
      this._native_api_53();
   }

   public void onEnable() {
      t.me.bruhstudio.bruhfunmenu.config.ResourceBootstrap.init(this);
      this._native_api_54();
   }

   public void onDisable() {
      this._native_api_55();
   }

   public PlayerInputListener playerInputListener() {
      return this._native_api_56();
   }

   public static MenuLoader menuLoader() {
      return _native_api_57();
   }

   private Command<CommandSender> createCommand() {
      return this._native_api_58();
   }

   static {
      _str_chunk_0();
      _str_chunk_1();
      _str_chunk_2();
      _str_chunk_3();
      _str_chunk_4();
      _sec_23e9ba();
   }

   private static CommandExecutor _lambda_bridge_19(BruhFunMenu var0) {
      return _jvm_bridge_65(var0);
   }

   private static CommandExecutor _lambda_bridge_20() {
      return _jvm_bridge_66();
   }

   private static CommandExecutor _lambda_bridge_21(BruhFunMenu var0) {
      return _jvm_bridge_67(var0);
   }

   private static CommandExecutor _lambda_bridge_22(BruhFunMenu var0) {
      return _jvm_bridge_68(var0);
   }

   private static Requires _lambda_bridge_23() {
      return _jvm_bridge_69();
   }

   private static CommandExecutor _lambda_bridge_24(BruhFunMenu var0) {
      return _jvm_bridge_70(var0);
   }

   private static void _sec_23e9ba() {
   }

   private static MenuLoader _f_7abd69() {
      return loader;
   }

   private static MenuLoader _f_6bd3a2() {
      return loader;
   }

   private static MenuLoader _f_8666b8() {
      return loader;
   }

   private static MenuLoader _f_bac8a2() {
      return loader;
   }

   private static MenuLoader _f_38151c() {
      return loader;
   }

   private static MenuLoader _f_f1169() {
      return loader;
   }

   private static MenuLoader _f_5075b8() {
      return loader;
   }

   private static MenuLoader _f_8be370() {
      return loader;
   }

   private static MenuLoader _f_8182cb() {
      return loader;
   }

   private static Logger _f_3cf881() {
      return log;
   }

   private static MenuLoader _f_8ec7e0() {
      return loader;
   }

   private static MenuLoader _f_fc112e() {
      return loader;
   }

   private static MenuLoader _f_72faa1() {
      return loader;
   }

   private static MenuLoader _f_8f1607() {
      return loader;
   }

   private static String _str_7a1334(int var0, int var1) {
      String var2 = _c_a85b4b[var0];
      switch (var2 != null ? 1551231879 : 1040063641) {
         case 1040063641:
            byte[] var3 = _b_ad03f2[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               41,
               9,
               -59,
               0,
               -50,
               49,
               49,
               -102,
               38,
               -127,
               34,
               7,
               -47,
               -107,
               -37,
               -47,
               -102,
               -123,
               -71,
               110,
               -117,
               10,
               -96,
               -71,
               27,
               -42,
               59,
               -9,
               -58,
               27,
               63,
               75
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -483660493 : -67170847) {
                  case -483660493:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (2145675161) {
                        case 2145675161:
                           continue;
                        default:
                           throw null;
                     }
                  case -67170847:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_a85b4b[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         case 1551231879:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_ad03f2[0] = new byte[]{
         -68,
         111,
         -36,
         123,
         86,
         92,
         126,
         -4,
         -17,
         -94,
         114,
         48,
         70,
         -28,
         -53,
         -15,
         90,
         -45,
         -118,
         94,
         31,
         107,
         -28,
         -35,
         -49,
         -11,
         110,
         -50,
         89,
         104,
         32,
         125,
         -86
      };
      _b_ad03f2[1] = new byte[]{
         17,
         -105,
         -26,
         -89,
         -43,
         -86,
         91,
         37,
         55,
         94,
         4,
         -93,
         -50,
         14,
         -79,
         118,
         -127,
         29,
         -110,
         -58,
         -116,
         -43,
         -120,
         0,
         16,
         65,
         23,
         73,
         -42,
         -119,
         16,
         -18,
         34
      };
      _b_ad03f2[2] = new byte[]{-107, -44, -80, 12, 114, -20, 76, -112, -115, 23, 72, 3, 115};
      _b_ad03f2[3] = new byte[]{63, -46, 112, -6};
      _b_ad03f2[4] = new byte[]{-107, 35, 72, 95, 108};
      _b_ad03f2[5] = new byte[]{-123, 38};
      _b_ad03f2[6] = new byte[]{110, -47, -104, -127, -45, -94, 114, 21, 32, 75, 62, -117, -39, 82, -123, 68, -121};
      _b_ad03f2[7] = new byte[]{60, 127, 81, 115, -103, 76, -92, -79, 44, -30, -9, 96, -57, -17, 76, -74, -106, -1, 44, 6, -34, 44, 110, -111, 26, -88, -83};
      _b_ad03f2[8] = new byte[]{
         -64, 0, 109, -47, 101, 51, -104, 19, -48, -99, -53, -58, 45, -104, 112, 5, 114, -116, 82, -71, 106, 10, 10, 120, -19, -108, -124, 62, 46
      };
      _b_ad03f2[9] = new byte[]{
         84,
         -81,
         37,
         -81,
         -15,
         -100,
         -48,
         109,
         68,
         50,
         -125,
         -76,
         -81,
         53,
         57,
         126,
         -18,
         35,
         26,
         -47,
         -29,
         -88,
         67,
         19,
         103,
         112,
         -102,
         78,
         -71,
         -74,
         -41,
         -8,
         75,
         -89,
         101,
         -93,
         -77,
         -98
      };
      _b_ad03f2[10] = new byte[]{
         83,
         -119,
         -4,
         14,
         -10,
         -70,
         9,
         -52,
         67,
         20,
         90,
         21,
         -88,
         19,
         -32,
         -33,
         -23,
         5,
         -61,
         112,
         -28,
         -114,
         -102,
         -78,
         96,
         86,
         67,
         -1,
         -76,
         -110,
         4,
         85,
         76,
         -62,
         -21,
         22,
         -75
      };
      _b_ad03f2[11] = new byte[]{
         -16,
         125,
         -117,
         -20,
         85,
         78,
         126,
         46,
         -32,
         -32,
         45,
         -20,
         4,
         -22,
         -97,
         39,
         67,
         -71,
         -6,
         -104,
         83,
         116,
         -14,
         83,
         -128,
         -75,
         122,
         0,
         22,
         39,
         124,
         -67,
         -15,
         119,
         -105,
         -22,
         87,
         77,
         116,
         109,
         -25,
         -66,
         123,
         -13,
         9
      };
   }

   private static void _str_chunk_1() {
      _b_ad03f2[12] = new byte[]{-49, -63, 79, 74, 106, -14, -70, -120, -33, 92, -23, 89, 62, 85, 86, -128, 62, 67, 52, 50, 107, -119, 61, -21, -4};
      _b_ad03f2[13] = new byte[]{
         -61, -59, 6, 40, 102, -10, -13, -22, -45, 88, -96, 41, 51, 80, 19, -17, 105, 3, 96, 91, 105, -50, 104, -69, -2, 30, -27, -49, 111, -53, -1, 122
      };
      _b_ad03f2[14] = new byte[]{
         40,
         33,
         -35,
         -121,
         -115,
         18,
         40,
         69,
         56,
         -68,
         123,
         -122,
         -40,
         -76,
         -56,
         64,
         -126,
         -25,
         -69,
         -12,
         -126,
         42,
         -77,
         20,
         4,
         -2,
         33,
         96,
         -55,
         34,
         38,
         -53,
         107,
         61,
         -34,
         -98
      };
      _b_ad03f2[15] = new byte[]{-8, -40, -107, 118, 21, -24, 33, -13, -7, 83};
      _b_ad03f2[16] = new byte[]{34, -110, -69, -101, -33, -96, 87, 67, 36, 17};
      _b_ad03f2[17] = new byte[]{119, 63, 101, -95, -100, 17, -49, 60, 124, -73, -98, -90, -100, -77, 109, 40, -43, -95, 9, -47};
      _b_ad03f2[18] = new byte[]{44, 49, 59, 36, -36, 94, -50, -75, 39, -75, -52, 33, -62};
      _b_ad03f2[19] = new byte[]{79, -102, -45, -125, -84, -91, 60, 28, 71, 14, 52, -42, -90, 17, -44, 95, -3, 16};
      _b_ad03f2[20] = new byte[]{-2, -56, -120, 103, 14};
      _b_ad03f2[21] = new byte[]{-59, -17};
      _b_ad03f2[22] = new byte[]{28, 4, 10, -91, -1, 59, -27, 58, 20, -112, -19};
      _b_ad03f2[23] = new byte[]{88, 97, 47, 6, -77, 74};
      _b_ad03f2[24] = new byte[]{87, -44, -2, -24, -76, -21, 17, 119, 95, 64, 25, -87, -72, 73, -16};
      _b_ad03f2[25] = new byte[]{72, 88, -66, 73, -68, 97};
      _b_ad03f2[26] = new byte[]{38, 83, 80, 44, -59, 108, -65, -77, 46, -57, -73, 109, -50, -40, 87, -6, -106, -55};
   }

   private static void _str_chunk_2() {
      _b_ad03f2[27] = new byte[]{-91, -79, 0, -103, 83, -119};
      _b_ad03f2[28] = new byte[]{-124, 19, -35, 115, 103, 44, 50, -20, -116, -121, 58, 50, 106, -113, -41, -87, 48, -97};
      _b_ad03f2[29] = new byte[]{-12, 107, -107, -41};
      _b_ad03f2[30] = new byte[]{111, -2, 78, -73, -116, -63, -95, 40, 103, 106, -87, -10, -102, 96, 64, 96};
      _b_ad03f2[31] = new byte[]{78, -25, 106, 19, -8};
      _b_ad03f2[32] = new byte[]{-113, 34, 58, -14, 53, 15, -48};
      _b_ad03f2[33] = new byte[]{-38, 57, -20, 67, 109, 13, 0};
      _b_ad03f2[34] = new byte[]{-59, -80, -116, 38};
      _b_ad03f2[35] = new byte[]{107, 31, 89, -100, -120, 32, -74, 3, 99, -117, -66, -35, -107, -124, 95, 85};
      _b_ad03f2[36] = new byte[]{62, 83, 1, 2, -35, 108, -18, -99, 54, -57, -26, 67, -64, -56, 7, -53, -63, -64, 109, 106, -117};
      _b_ad03f2[37] = new byte[]{-118, 52, -38, -26, 91, 21, 36, 117, -119, -92};
      _b_ad03f2[38] = new byte[]{-71, -116, -15, 65, 90, -77, 30, -34, -79, 24, 22, 0, 71, 23, -9, -120, 70, 27, -116, 34, 20, -94, -116, -1, -115, 68, 22};
      _b_ad03f2[39] = new byte[]{
         14, 86, -93, 35, -54, 107, 30, -95, 40, -97, 65, 39, -47, -49, -12, -9, -113, -34, -37, 126, -121, 91, -53, -109, 22, -101, 26, -63, -54, 73
      };
      _b_ad03f2[40] = new byte[]{110, -102, 118, -128, -65, -69, -120, 19, 109, 10, -121, -57};
      _b_ad03f2[41] = new byte[]{106, 44, 8, 111};
   }

   private static void _str_chunk_3() {
      _b_ad03f2[42] = new byte[]{26, 113, -59, -51, -25, 19};
      _b_ad03f2[43] = new byte[]{
         46, -59, -98, -93, -2, -68, 104, 51, 82, 69, 123, -92, -24, 103, -101, 120, -86, 77, -8, -37, -15, -34, -32, 19, 111, 18, 98, 84, -1, -59, 60
      };
      _b_ad03f2[44] = new byte[]{
         53,
         -61,
         16,
         -76,
         -112,
         -120,
         116,
         47,
         107,
         -56,
         7,
         -47,
         61,
         45,
         -82,
         100,
         -43,
         60,
         -10,
         -38,
         -14,
         67,
         -123,
         105,
         7,
         1,
         30,
         40,
         -38,
         -60,
         26,
         -102,
         53,
         -35,
         16,
         -76,
         -77,
         -119,
         79,
         47,
         104,
         57,
         91,
         67,
         -51,
         67,
         -1,
         53,
         -122,
         89,
         -100,
         -66,
         -105,
         -33,
         -123,
         104,
         6,
         61,
         -17
      };
      _b_ad03f2[45] = new byte[]{-124, -125, 21, -22, 42};
      _b_ad03f2[46] = new byte[]{95, -102, 28, 89, -24, -90, -33, -126, 2, 28, -120};
      _b_ad03f2[47] = new byte[]{
         74,
         117,
         -13,
         121,
         -41,
         92,
         16,
         -74,
         120,
         -24,
         4,
         48,
         -118,
         -1,
         -26,
         -3,
         -116,
         -27,
         -102,
         82,
         -45,
         37,
         -49,
         -115,
         72,
         -73,
         29,
         -112,
         -48,
         40,
         28,
         126,
         126,
         127,
         -13,
         43,
         -58
      };
      _b_ad03f2[48] = new byte[]{
         -107,
         -102,
         9,
         74,
         114,
         -125,
         -4,
         -21,
         106,
         94,
         -125,
         40,
         8,
         -70,
         22,
         -83,
         38,
         62,
         117,
         33,
         55,
         -66,
         108,
         -8,
         -90,
         88,
         -10,
         -124,
         -118,
         -60,
         -99,
         101,
         -57,
         -42,
         99,
         46,
         34,
         -17,
         -90,
         -76,
         -56,
         95,
         -78,
         -40,
         108,
         27,
         -25,
         -2,
         72,
         91,
         45,
         65,
         95,
         -43,
         13,
         -106,
         -51,
         9,
         -103,
         -40,
         19,
         46,
         3
      };
      _b_ad03f2[49] = new byte[]{-28, -103, 79, 113, 32, -92, -14, -13, -62, 80, -82, 106, 63, 10, 24, -95, 116, 26, 47, 83, 123, -122};
      _b_ad03f2[50] = new byte[]{-6, 11, 8, -35, 42};
      _b_ad03f2[51] = new byte[]{98, 19, -45, -75, -58, 62, 44, 35, 34, -64, 57, -77, -64, -98};
      _b_ad03f2[52] = new byte[]{98, 102, -117, 31, -99, 90, 43, -123, 109, -5, 125, 22, -122, -14, -107, -34, -97, -19, -30, 113, -62, 113, -24, -86};
      _b_ad03f2[53] = new byte[]{-118, -92, -75, -31, 46, -114, 87, 121, -40};
      _b_ad03f2[54] = new byte[]{-125, 33, 110, 111, 43, 20, -103};
      _b_ad03f2[55] = new byte[]{-81, -128, 49, -55, 92};
   }

   private static void _str_chunk_4() {
      _b_ad03f2[56] = new byte[]{4, -29, -18, -95, -29, -38};
   }

   private PluginConfig _native_api_48() {
      switch ((9893 * 9894 & 1) != 0 ? 2070833308 : -2028378860) {
         case -2028378860:
            switch (this.commonPluginConfig == null ? 823590856 : 1881112308) {
               case 823590856:
                  this.commonPluginConfig = new PluginConfig(this);
               case 1881112308:
                  return this.commonPluginConfig;
               default:
                  throw null;
            }
         case 2070833308:
            throw null;
         default:
            throw null;
      }
   }

   private FileConfiguration _native_api_49() {
      switch ((4768 * 4769 & 1) != 0 ? -282640524 : 1306076028) {
         case -282640524:
            throw null;
         case 1306076028:
            return _jvm_bridge_72(_jvm_bridge_71(this));
         default:
            throw null;
      }
   }

   private void _native_api_50() {
      switch ((8625 * 8626 & 1) != 0 ? -1592174405 : 1119183741) {
         case -1592174405:
            throw null;
         case 1119183741:
            _jvm_bridge_74(_jvm_bridge_73(this));
            return;
         default:
            throw null;
      }
   }

   private void _native_api_51() {
      switch ((5944 * 5945 & 1) != 0 ? -1520554662 : 1958455750) {
         case -1520554662:
            throw null;
         case 1958455750:
            _jvm_bridge_76(_jvm_bridge_75(this));
            return;
         default:
            throw null;
      }
   }

   private void _native_api_52() {
      switch ((404 * 405 & 1) != 0 ? 736585990 : -1408980921) {
         case -1408980921:
            _jvm_bridge_78(_jvm_bridge_77(this));
            return;
         case 736585990:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_53() {
      switch ((356 * 357 & 1) != 0 ? -665704902 : 417193828) {
         case -665704902:
            throw null;
         case 417193828:
            File var1;
            _jvm_bridge_79(_str_7a1334(2, 1762900174), this);
            var1 = new File(_jvm_bridge_80(this), _str_7a1334(3, -1881424261));
            File var2 = new File(var1, _str_7a1334(4, 765478354));
            File var3 = new File(var1, _str_7a1334(5, 1114202078));
            label55:
            switch (!new File(var1, _str_7a1334(6, -533610903)).isFile() ? 157398228 : -869992227) {
               case -869992227:
                  break;
               case 157398228:
                  switch (var1.exists() ? 302011284 : -787722611) {
                     case 302011284:
                        label48:
                        switch (!var2.exists() ? 104682133 : -622156207) {
                           case -622156207:
                              break label55;
                           case 104682133:
                              switch (!var3.exists() ? 563275516 : -1390259560) {
                                 case -1390259560:
                                    break label55;
                                 case 563275516:
                                    break label48;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case -787722611:
                        var2.mkdirs();
                        var3.mkdirs();
                        _jvm_bridge_81(_str_7a1334(7, 117052280), this);
                        _jvm_bridge_82(_str_7a1334(8, -1530499964), this);
                        _jvm_bridge_83(_str_7a1334(9, -628178160), this);
                        _jvm_bridge_84(_str_7a1334(10, 2069357847), this);
                        _jvm_bridge_85(_str_7a1334(11, -1725951564), this);
                        _jvm_bridge_86(_str_7a1334(12, 1071951243), this);
                        _jvm_bridge_87(_str_7a1334(13, 1571662215), this);
                        _jvm_bridge_88(_str_7a1334(14, -227127956), this);
                        break label55;
                     default:
                        throw null;
                  }
               default:
                  throw null;
            }

            this.config = _jvm_bridge_90(_jvm_bridge_89(_str_7a1334(15, 272547506), this));
            loader = new MenuLoader(var1, this, _jvm_bridge_92(_jvm_bridge_91(this.config, _str_7a1334(16, -1240796061)), ((-263662967 ^ -263662967) != 0)));
            _jvm_bridge_97(
               _jvm_bridge_94(_jvm_bridge_93()),
               _jvm_bridge_96(_jvm_bridge_95(this.config, _str_7a1334(17, -724351681)), (((209294352 ^ -209294351) + ((209294352 & -209294351) << 1)) != 0))
            );
            _jvm_bridge_100(_jvm_bridge_99(_jvm_bridge_98()), _str_7a1334(18, 1251693927), MenuConfig.CODEC);
            _jvm_bridge_103(_jvm_bridge_102(_jvm_bridge_101()), _str_7a1334(19, -345775868), SelectMenuConfig.CODEC);
            return;
         default:
            throw null;
      }
   }

   private void _native_api_54() {
      switch ((5972 * 5973 & 1) != 0 ? 1321877035 : -694556829) {
         case -694556829:
            _jvm_bridge_104(this);
            _jvm_bridge_105(this);
            this.playerInputListener = new PlayerInputListener(this);
            this.openCommands = new OpenCommands(_jvm_bridge_106(), this.config);
            _jvm_bridge_108(_jvm_bridge_107());
            this.commandWrapper = new CommandWrapper(_jvm_bridge_109(this), this);
            _jvm_bridge_110(
               this.commandWrapper,
               new String(
                  new char[]{
                     (char)(21187 ^ 21153),
                     (char)('륏' ^ '뤽'),
                     (char)(27716 ^ 27697),
                     (char)(6350 ^ 6310),
                     (char)(10962 ^ 10932),
                     (char)(23849 ^ 23900),
                     (char)(9981 ^ 9875),
                     (char)(23071 ^ 23154),
                     (char)(5115 ^ 5022),
                     (char)('ꆟ' ^ 'ꇱ'),
                     (char)(29563 ^ 29454),
                     (char)(20630 ^ 20664),
                     (char)('軞' ^ '身'),
                     (char)(17354 ^ 17337),
                     (char)('\uefa2' ^ '\uefc7')
                  }
               )
            );
            _jvm_bridge_111(this.commandWrapper);
            _jvm_bridge_112(this.openCommands);
            this.legacyMenuCommands = _jvm_bridge_113(this);
            this.metrics = new Metrics(this, 1057749483 ^ 1057727786);
            return;
         case 1321877035:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_55() {
      switch ((9106 * 9107 & 1) != 0 ? -1593782377 : 1210293519) {
         case -1593782377:
            throw null;
         case 1210293519:
            switch (this.legacyMenuCommands != null ? 1571496486 : 1919268759) {
               case 1571496486:
                  _jvm_bridge_114(this.legacyMenuCommands);
               case 1919268759:
                  _jvm_bridge_115(this);
                  _jvm_bridge_116(this);
                  _jvm_bridge_117(this.playerInputListener);
                  _jvm_bridge_119(_jvm_bridge_118());
                  _jvm_bridge_120(this.commandWrapper);
                  _jvm_bridge_121(this.openCommands);
                  _jvm_bridge_122(this.metrics);
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private PlayerInputListener _native_api_56() {
      switch ((800 * 801 & 1) != 0 ? 1271354799 : -1696327616) {
         case -1696327616:
            return this.playerInputListener;
         case 1271354799:
            throw null;
         default:
            throw null;
      }
   }

   private static MenuLoader _native_api_57() {
      switch ((4856 * 4857 & 1) != 0 ? 1522060954 : -105879422) {
         case -105879422:
            return _jvm_bridge_123();
         case 1522060954:
            throw null;
         default:
            throw null;
      }
   }

   private Command<CommandSender> _native_api_58() {
      switch ((2546 * 2547 & 1) != 0 ? 2085413 : -1934348485) {
         case -1934348485:
            Command var10000 = new Command(_str_7a1334(20, 153660597));
            String[] var10001 = new String[1603212145 ^ 1603212146];
            var10001[1638229399 ^ 1638229399] = _str_7a1334(21, -1343124594);
            var10001[-215578376 + 215578377] = _str_7a1334(22, -843415721);
            var10001[-121650237 + 121650239] = _str_7a1334(23, 1669795347);
            return _jvm_bridge_155(
               _jvm_bridge_141(
                  _jvm_bridge_133(
                     _jvm_bridge_129(
                        _jvm_bridge_125(_jvm_bridge_124(var10000, var10001), new RequiresPermission(_str_7a1334(24, -2142327012))),
                        _jvm_bridge_128(
                           _jvm_bridge_126(new Command(_str_7a1334(25, 639054867)), new RequiresPermission(_str_7a1334(26, 1155541101))), _jvm_bridge_127(this)
                        )
                     ),
                     _jvm_bridge_132(
                        _jvm_bridge_130(new Command(_str_7a1334(27, -89863432)), new RequiresPermission(_str_7a1334(28, 460155087))), _jvm_bridge_131()
                     )
                  ),
                  _jvm_bridge_140(
                     _jvm_bridge_138(
                        _jvm_bridge_137(
                           _jvm_bridge_136(
                              _jvm_bridge_134(new Command(_str_7a1334(29, -1187704142)), new RequiresPermission(_str_7a1334(30, -536967900))),
                              new ArgumentMenuConfig(_str_7a1334(31, 2110423875), _jvm_bridge_135())
                           ),
                           new ArgumentPlayers(_str_7a1334(32, -1819059326))
                        ),
                        new ArgumentStrings(_str_7a1334(33, 811357143))
                     ),
                     _jvm_bridge_139(this)
                  )
               ),
               _jvm_bridge_154(
                  _jvm_bridge_148(
                     _jvm_bridge_142(new Command(_str_7a1334(34, 1445252232)), new RequiresPermission(_str_7a1334(35, -186031072))),
                     _jvm_bridge_147(
                        _jvm_bridge_145(
                           _jvm_bridge_143(new Command(_str_7a1334(3, -1881424261)), new RequiresPermission(_str_7a1334(36, 1789995125))),
                           new ArgumentMenuConfig(_str_7a1334(3, -1881424261), _jvm_bridge_144())
                        ),
                        _jvm_bridge_146(this)
                     )
                  ),
                  _jvm_bridge_153(
                     _jvm_bridge_151(
                        _jvm_bridge_149(new Command(_str_7a1334(37, -1954919990)), new RequiresPermission(_str_7a1334(38, 692189170))), _jvm_bridge_150()
                     ),
                     _jvm_bridge_152(this)
                  )
               )
            );
         case 2085413:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_59(CommandSender var1, ArgumentMap var2) {
      if ((7816 * 7817 & 1) != 0) {
         throw null;
      } else {
         Player var3 = (Player)var1;
         ItemStack var4 = var3.getInventory().getItemInMainHand();
         if (var4 != null && !var4.getType().isAir()) {
            ItemModel var5 = _jvm_bridge_156(var4);
            File var6 = new File(
               _jvm_bridge_157(this),
               new String(
                  new char[]{
                     (char)('풑' ^ '퓸'),
                     (char)(30384 ^ 30404),
                     (char)('鴘' ^ '鵽'),
                     (char)('謚' ^ '護'),
                     (char)('\ueaf8' ^ '\ueaa7'),
                     (char)('脡' ^ '腌'),
                     (char)(11868 ^ 11827),
                     (char)('픖' ^ '핲'),
                     (char)('썓' ^ '쌶'),
                     (char)(24827 ^ 24727),
                     (char)(18196 ^ 18279),
                     (char)(15870 ^ 15824),
                     (char)(29528 ^ 29473),
                     (char)('\ue976' ^ '\ue91b'),
                     (char)('辐' ^ '迼')
                  }
               )
            );
            YamlMap var7;
            if (var6.exists()) {
               try {
                  var7 = _jvm_bridge_158(var6);
               } catch (Exception var14) {
                  var7 = new YamlMap();
                  _jvm_bridge_159().error(_str_7a1334(39, 1326399073), var14);

                  try {
                     int var9 = -6044943 + 6044943;

                     File var10;
                     do {
                        var10 = new File(_jvm_bridge_160(this), _str_7a1334(40, -304683218) + var9 + _str_7a1334(41, 60841069));
                        var9++;
                     } while (var10.exists());

                     Files.move(var6.toPath(), var10.toPath());
                  } catch (Exception var13) {
                     throw new RuntimeException(var13);
                  }
               }
            } else {
               var7 = new YamlMap();
            }

            String var8 = Long.toString(System.currentTimeMillis());
            _jvm_bridge_161(var7, _str_7a1334(42, -1603990438) + var8, var5, ItemModel.CODEC);
            String var15 = _jvm_bridge_162(var7);

            try {
               Files.writeString(var6.toPath(), var15);
            } catch (Exception var12) {
               throw new RuntimeException(var12);
            }

            var3.sendMessage(_jvm_bridge_163(_str_7a1334(43, -970085036) + var8));
         } else {
            var3.sendMessage(_jvm_bridge_164(_str_7a1334(44, 1693805004)));
         }
      }
   }

   private static boolean _native_api_60(CommandSender var0) {
      switch ((1112 * 1113 & 1) != 0 ? -1628288602 : -1660798824) {
         case -1660798824:
            return var0 instanceof Player;
         case -1628288602:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_61(CommandSender var1, ArgumentMap var2) {
      switch ((3341 * 3342 & 1) != 0 ? 125125743 : 373674490) {
         case 125125743:
            throw null;
         case 373674490:
            MenuConfig var3 = (MenuConfig)_jvm_bridge_165(
               var2,
               new String(new char[]{(char)(26780 ^ 26865), (char)('\ue5b8' ^ '\ue5dd'), (char)(29821 ^ 29715), (char)(19028 ^ 18977)}),
               new String(
                  new char[]{
                     (char)('\udc8e' ^ '\udcdb'),
                     (char)('郐' ^ '那'),
                     (char)('鉍' ^ '鈨'),
                     (char)(9943 ^ 9975),
                     (char)(32127 ^ 32080),
                     (char)(5633 ^ 5731),
                     (char)('\uea3d' ^ '\uea4f'),
                     (char)('雯' ^ '隚'),
                     (char)('쿷' ^ '쾟'),
                     (char)('씏' ^ '앩'),
                     (char)(8655 ^ 8634),
                     (char)('\ue2e2' ^ '\ue28c'),
                     (char)(15603 ^ 15518),
                     (char)('윈' ^ '읭'),
                     (char)('쒛' ^ '쓵'),
                     (char)(27731 ^ 27686),
                     (char)(16046 ^ 16014),
                     (char)(13457 ^ 13557),
                     (char)(24248 ^ 24269),
                     (char)(28510 ^ 28467),
                     (char)(23605 ^ 23621),
                     (char)(16856 ^ 16888),
                     (char)(26932 ^ 26969),
                     (char)(9751 ^ 9842),
                     (char)('\ue4c6' ^ '\ue4a8'),
                     (char)('\ue01d' ^ '\ue068'),
                     (char)('\ue41d' ^ '\ue43d'),
                     (char)('깶' ^ '깊'),
                     (char)('\uea8e' ^ '\ueae3'),
                     (char)('뷝' ^ '붸'),
                     (char)(8216 ^ 8310),
                     (char)('숇' ^ '쉲'),
                     (char)('\ud910' ^ '\ud92e')
                  }
               )
            );
            File var10002 = _jvm_bridge_166(this);
            long var5 = System.currentTimeMillis();
            File var4 = new File(var10002, _str_7a1334(45, -1698824247) + var5);
            var4.mkdirs();
            _jvm_bridge_167(var3, var4.toPath());
            String var7 = var4.getPath();
            var1.sendMessage(_jvm_bridge_168(_str_7a1334(46, 948630096) + var7));
            return;
         default:
            throw null;
      }
   }

   private void _native_api_62(CommandSender var1, ArgumentMap var2) {
      if ((2841 * 2842 & 1) != 0) {
         throw null;
      } else {
         MenuConfig var3 = (MenuConfig)_jvm_bridge_169(
            var2,
            new String(new char[]{(char)('\ue073' ^ '\ue057'), (char)(21448 ^ 21413), (char)(24630 ^ 24659), (char)('슦' ^ '싈'), (char)('餀' ^ '饵')}),
            new String(
               new char[]{
                  (char)('陻' ^ '阮'),
                  (char)(21447 ^ 21428),
                  (char)('\ude46' ^ '\ude23'),
                  (char)(24526 ^ 24558),
                  (char)('\ue887' ^ '\ue8a8'),
                  (char)(6724 ^ 6694),
                  (char)(22495 ^ 22445),
                  (char)(13551 ^ 13466),
                  (char)('잗' ^ '쟿'),
                  (char)(11707 ^ 11741),
                  (char)('\uefc9' ^ '\uefbc'),
                  (char)('\uebe2' ^ '\ueb8c'),
                  (char)(31507 ^ 31614),
                  (char)(18631 ^ 18594),
                  (char)(27333 ^ 27307),
                  (char)('ꍞ' ^ 'ꌫ'),
                  (char)(24523 ^ 24555),
                  (char)(25737 ^ 25830),
                  (char)(11674 ^ 11754),
                  (char)('잱' ^ '쟔'),
                  (char)(10210 ^ 10124),
                  (char)('쾚' ^ '쾺'),
                  (char)(28995 ^ 29055),
                  (char)(6723 ^ 6702),
                  (char)('ꉊ' ^ 'ꈯ'),
                  (char)('\uebfb' ^ '\ueb95'),
                  (char)(4932 ^ 4913),
                  (char)('\udbc2' ^ '\udbfc'),
                  (char)(9904 ^ 9872),
                  (char)(12996 ^ 13048),
                  (char)('\ue3e4' ^ '\ue394'),
                  (char)('蝘' ^ '蜴'),
                  (char)(10202 ^ 10171),
                  (char)('늇' ^ '닾'),
                  (char)(20288 ^ 20261),
                  (char)(7068 ^ 7150),
                  (char)('鳲' ^ '鳌')
               }
            )
         );
         List var4 = (List)_jvm_bridge_170(var2, _str_7a1334(32, -1819059326));
         if (var4 == null) {
            if (!(var1 instanceof Player)) {
               throw new CommandError(_str_7a1334(47, 1498615606));
            }

            var4 = List.of((Player)var1);
         }

         for (Player var6 : var4) {
            try {
               String var7 = (String)_jvm_bridge_171(var2, _str_7a1334(33, 811357143));
               if (var7 != null) {
                  for (OpenCommands.OpenCommand var9 : _jvm_bridge_172(this.openCommands)) {
                     if (_jvm_bridge_173(var9).equals(_jvm_bridge_174(var3).asString())) {
                        _jvm_bridge_175(var9, var6, var7);
                        break;
                     }
                  }
               } else {
                  Menu var8 = _jvm_bridge_178(_jvm_bridge_176(), _jvm_bridge_177(var3), var6, null);
                  var8.open();
               }
            } catch (Exception var10) {
               var1.sendMessage(
                  ((TextComponent)_jvm_bridge_179(_str_7a1334(48, -14938260)).append(_jvm_bridge_180(var10.getMessage())))
                     .color(_jvm_bridge_181(-1750054933 ^ -1750055148, -1054924635 ^ -1054924560, -91295337 + 91295422))
               );
               _jvm_bridge_182(this).error(_str_7a1334(49, 501477771), var3, var10);
               break;
            }
         }
      }
   }

   private static void _native_api_63(CommandSender var0, ArgumentMap var1) {
      switch ((29 * 30 & 1) != 0 ? -1213626686 : -1422680252) {
         case -1422680252:
            ExecuteContext.ENABLE_TRACER = ((switch (!ExecuteContext.ENABLE_TRACER ? 2132269836 : 2063123033) {
               case 2063123033 -> 1855252147 ^ 1855252147;
               case 2132269836 -> {
                  yield 1274886489 ^ 1274886488;
                  switch (416789171) {
                     case 416789171:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            }) != 0);
            switch (ExecuteContext.ENABLE_TRACER ? 477235214 : -800233526) {
               case -800233526:
                  var0.sendMessage(
                     _jvm_bridge_184(
                        new String(
                           new char[]{
                              (char)(16894 ^ 16856),
                              (char)('엏' ^ '엸'),
                              (char)('鷤' ^ '鶰'),
                              (char)(17188 ^ 17238),
                              (char)('逢' ^ '遃'),
                              (char)('麮' ^ '黍'),
                              (char)(6794 ^ 6895),
                              (char)('莲' ^ '菀'),
                              (char)(5302 ^ 5270),
                              (char)(17323 ^ 17359),
                              (char)('蠘' ^ '衱'),
                              (char)(4524 ^ 4575),
                              (char)('닜' ^ '늽'),
                              (char)('讇' ^ '该'),
                              (char)(11115 ^ 11015),
                              (char)('\udfa9' ^ '\udfcc'),
                              (char)(12384 ^ 12292)
                           }
                        )
                     )
                  );
                  return;
               case 477235214:
                  var0.sendMessage(
                     _jvm_bridge_183(
                        new String(
                           new char[]{
                              (char)(18304 ^ 18342),
                              (char)('숢' ^ '쉃'),
                              (char)(27317 ^ 27361),
                              (char)('쐜' ^ '쑮'),
                              (char)('푎' ^ '퐯'),
                              (char)(19881 ^ 19914),
                              (char)(10876 ^ 10777),
                              (char)(25290 ^ 25272),
                              (char)('蟻' ^ '蟛'),
                              (char)(22999 ^ 22962),
                              (char)('땶' ^ '딘'),
                              (char)(17756 ^ 17725),
                              (char)(20282 ^ 20312),
                              (char)('陾' ^ '阒'),
                              (char)(22640 ^ 22549),
                              (char)('\ue2a5' ^ '\ue2c1')
                           }
                        )
                     )
                  );
                  switch (-1545739285) {
                     case -1545739285:
                        return;
                     default:
                        throw null;
                  }
               default:
                  throw null;
            }
         case -1213626686:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_64(CommandSender var1, ArgumentMap var2) {
      switch ((1184 * 1185 & 1) != 0 ? 1901749078 : 1014444445) {
         case 1014444445:
            _jvm_bridge_186(_jvm_bridge_185());
            _jvm_bridge_187(this.openCommands);
            this.openCommands = new OpenCommands(
               _jvm_bridge_188(),
               _jvm_bridge_190(
                  _jvm_bridge_189(
                     new String(
                        new char[]{
                           (char)('볯' ^ '벌'),
                           (char)(13688 ^ 13591),
                           (char)(17643 ^ 17541),
                           (char)(19953 ^ 19863),
                           (char)('닦' ^ '늏'),
                           (char)('쇝' ^ '솺'),
                           (char)(24409 ^ 24439),
                           (char)(18407 ^ 18334),
                           (char)('\ue835' ^ '\ue858'),
                           (char)('ꖄ' ^ 'ꗨ')
                        }
                     ),
                     this
                  )
               )
            );
            _jvm_bridge_191(this.openCommands);
            int var3 = _jvm_bridge_194(_jvm_bridge_193(_jvm_bridge_192()));
            var1.sendMessage(
               _jvm_bridge_195(
                  new String(
                        new char[]{
                           (char)('ꅫ' ^ 'ꅍ'),
                           (char)('訥' ^ '詄'),
                           (char)(10252 ^ 10334),
                           (char)(23536 ^ 23445),
                           (char)('쟊' ^ '잦'),
                           (char)(5370 ^ 5269),
                           (char)(26215 ^ 26118),
                           (char)('냩' ^ '낍'),
                           (char)(22548 ^ 22641),
                           (char)('\ue847' ^ '\ue823'),
                           (char)('끢' ^ '끂')
                        }
                     )
                     + var3
                     + new String(
                        new char[]{
                           (char)('\udbe9' ^ '\udbc9'),
                           (char)(20833 ^ 20748),
                           (char)('諳' ^ '誖'),
                           (char)('謁' ^ '譯'),
                           (char)('諐' ^ '誥'),
                           (char)(23509 ^ 23462),
                           (char)(4678 ^ 4711)
                        }
                     )
               )
            );
            return;
         case 1901749078:
            throw null;
         default:
            throw null;
      }
   }

   private static CommandExecutor _jvm_bridge_65(BruhFunMenu var0) {
      return (var1, var2) -> this._native_api_64(var1, var2);
   }

   private static CommandExecutor _jvm_bridge_66() {
      return (var0, var1) -> _native_api_63(var0, var1);
   }

   private static CommandExecutor _jvm_bridge_67(BruhFunMenu var0) {
      return (var1, var2) -> this._native_api_62(var1, var2);
   }

   private static CommandExecutor _jvm_bridge_68(BruhFunMenu var0) {
      return (var1, var2) -> this._native_api_61(var1, var2);
   }

   private static Requires _jvm_bridge_69() {
      return var0 -> _native_api_60(var0);
   }

   private static CommandExecutor _jvm_bridge_70(BruhFunMenu var0) {
      return (var1, var2) -> this._native_api_59(var1, var2);
   }

   private static PluginConfig _jvm_bridge_71(BruhFunMenu var0) {
      return var0.commonPluginConfig();
   }

   private static FileConfiguration _jvm_bridge_72(PluginConfig var0) {
      return var0.getConfig();
   }

   private static PluginConfig _jvm_bridge_73(BruhFunMenu var0) {
      return var0.commonPluginConfig();
   }

   private static void _jvm_bridge_74(PluginConfig var0) {
      var0.reloadConfig();
   }

   private static PluginConfig _jvm_bridge_75(BruhFunMenu var0) {
      return var0.commonPluginConfig();
   }

   private static void _jvm_bridge_76(PluginConfig var0) {
      var0.saveConfig();
   }

   private static PluginConfig _jvm_bridge_77(BruhFunMenu var0) {
      return var0.commonPluginConfig();
   }

   private static void _jvm_bridge_78(PluginConfig var0) {
      var0.saveDefaultConfig();
   }

   private static File _jvm_bridge_79(String var0, Plugin var1) {
      return ResourceUtil.saveIfNotExist(var0, var1);
   }

   private static File _jvm_bridge_80(BruhFunMenu var0) {
      return var0.getDataFolder();
   }

   private static File _jvm_bridge_81(String var0, Plugin var1) {
      return ResourceUtil.saveIfNotExist(var0, var1);
   }

   private static File _jvm_bridge_82(String var0, Plugin var1) {
      return ResourceUtil.saveIfNotExist(var0, var1);
   }

   private static File _jvm_bridge_83(String var0, Plugin var1) {
      return ResourceUtil.saveIfNotExist(var0, var1);
   }

   private static File _jvm_bridge_84(String var0, Plugin var1) {
      return ResourceUtil.saveIfNotExist(var0, var1);
   }

   private static File _jvm_bridge_85(String var0, Plugin var1) {
      return ResourceUtil.saveIfNotExist(var0, var1);
   }

   private static File _jvm_bridge_86(String var0, Plugin var1) {
      return ResourceUtil.saveIfNotExist(var0, var1);
   }

   private static File _jvm_bridge_87(String var0, Plugin var1) {
      return ResourceUtil.saveIfNotExist(var0, var1);
   }

   private static File _jvm_bridge_88(String var0, Plugin var1) {
      return ResourceUtil.saveIfNotExist(var0, var1);
   }

   private static File _jvm_bridge_89(String var0, Plugin var1) {
      return ResourceUtil.saveIfNotExist(var0, var1);
   }

   private static YamlMap _jvm_bridge_90(File var0) {
      return BoostedYamlMaps.load(var0);
   }

   private static YamlValue _jvm_bridge_91(YamlMap var0, String var1) {
      return var0.get(var1);
   }

   private static boolean _jvm_bridge_92(YamlValue var0, boolean var1) {
      return var0.asBool(var1);
   }

   private static MenuLoader _jvm_bridge_93() {
      return _f_7abd69();
   }

   private static ResourcePackTracker _jvm_bridge_94(MenuLoader var0) {
      return var0.resourcePackTracker();
   }

   private static YamlValue _jvm_bridge_95(YamlMap var0, String var1) {
      return var0.get(var1);
   }

   private static boolean _jvm_bridge_96(YamlValue var0, boolean var1) {
      return var0.asBool(var1);
   }

   private static void _jvm_bridge_97(ResourcePackTracker var0, boolean var1) {
      var0.setAssumeAll(var1);
   }

   private static MenuLoader _jvm_bridge_98() {
      return _f_6bd3a2();
   }

   private static MenuCodecRegistry _jvm_bridge_99(MenuLoader var0) {
      return var0.codecRegistry();
   }

   private static void _jvm_bridge_100(MenuCodecRegistry var0, String var1, YamlCodec var2) {
      var0.register(var1, var2);
   }

   private static MenuLoader _jvm_bridge_101() {
      return _f_8666b8();
   }

   private static MenuCodecRegistry _jvm_bridge_102(MenuLoader var0) {
      return var0.codecRegistry();
   }

   private static void _jvm_bridge_103(MenuCodecRegistry var0, String var1, YamlCodec var2) {
      var0.register(var1, var2);
   }

   private static void _jvm_bridge_104(Plugin var0) {
      BMenuApi.install(var0);
   }

   private static void _jvm_bridge_105(Plugin var0) {
      kolbasa0516278394.kolbasa3470862159(var0);
   }

   private static MenuLoader _jvm_bridge_106() {
      return _f_bac8a2();
   }

   private static MenuLoader _jvm_bridge_107() {
      return _f_38151c();
   }

   private static void _jvm_bridge_108(MenuLoader var0) {
      var0.enable();
   }

   private static Command _jvm_bridge_109(BruhFunMenu var0) {
      return var0.createCommand();
   }

   private static void _jvm_bridge_110(CommandWrapper var0, String var1) {
      var0.setPermission(var1);
   }

   private static void _jvm_bridge_111(CommandWrapper var0) {
      var0.register();
   }

   private static void _jvm_bridge_112(OpenCommands var0) {
      var0.register();
   }

   private static LegacyMenuCommands _jvm_bridge_113(JavaPlugin var0) {
      return LegacyMenuCommands.install(var0);
   }

   private static void _jvm_bridge_114(LegacyMenuCommands var0) {
      var0.close();
   }

   private static void _jvm_bridge_115(Plugin var0) {
      BMenuApi.uninstall(var0);
   }

   private static void _jvm_bridge_116(Plugin var0) {
      kolbasa0516278394.kolbasa4732160958(var0);
   }

   private static void _jvm_bridge_117(PlayerInputListener var0) {
      var0.close();
   }

   private static MenuLoader _jvm_bridge_118() {
      return _f_f1169();
   }

   private static void _jvm_bridge_119(MenuLoader var0) {
      var0.disable();
   }

   private static void _jvm_bridge_120(CommandWrapper var0) {
      var0.close();
   }

   private static void _jvm_bridge_121(OpenCommands var0) {
      var0.unregister();
   }

   private static void _jvm_bridge_122(Metrics var0) {
      var0.shutdown();
   }

   private static MenuLoader _jvm_bridge_123() {
      return _f_5075b8();
   }

   private static Command _jvm_bridge_124(Command var0, String[] var1) {
      return var0.aliases(var1);
   }

   private static Command _jvm_bridge_125(Command var0, Requires var1) {
      return var0.requires(var1);
   }

   private static Command _jvm_bridge_126(Command var0, Requires var1) {
      return var0.requires(var1);
   }

   private static CommandExecutor _jvm_bridge_127(BruhFunMenu var0) {
      return _lambda_bridge_19(var0);
   }

   private static Command _jvm_bridge_128(Command var0, CommandExecutor var1) {
      return var0.executor(var1);
   }

   private static Command _jvm_bridge_129(Command var0, Command var1) {
      return var0.sub(var1);
   }

   private static Command _jvm_bridge_130(Command var0, Requires var1) {
      return var0.requires(var1);
   }

   private static CommandExecutor _jvm_bridge_131() {
      return _lambda_bridge_20();
   }

   private static Command _jvm_bridge_132(Command var0, CommandExecutor var1) {
      return var0.executor(var1);
   }

   private static Command _jvm_bridge_133(Command var0, Command var1) {
      return var0.sub(var1);
   }

   private static Command _jvm_bridge_134(Command var0, Requires var1) {
      return var0.requires(var1);
   }

   private static MenuLoader _jvm_bridge_135() {
      return _f_8be370();
   }

   private static Command _jvm_bridge_136(Command var0, Argument var1) {
      return var0.argument(var1);
   }

   private static Command _jvm_bridge_137(Command var0, Argument var1) {
      return var0.argument(var1);
   }

   private static Command _jvm_bridge_138(Command var0, Argument var1) {
      return var0.argument(var1);
   }

   private static CommandExecutor _jvm_bridge_139(BruhFunMenu var0) {
      return _lambda_bridge_21(var0);
   }

   private static Command _jvm_bridge_140(Command var0, CommandExecutor var1) {
      return var0.executor(var1);
   }

   private static Command _jvm_bridge_141(Command var0, Command var1) {
      return var0.sub(var1);
   }

   private static Command _jvm_bridge_142(Command var0, Requires var1) {
      return var0.requires(var1);
   }

   private static Command _jvm_bridge_143(Command var0, Requires var1) {
      return var0.requires(var1);
   }

   private static MenuLoader _jvm_bridge_144() {
      return _f_8182cb();
   }

   private static Command _jvm_bridge_145(Command var0, Argument var1) {
      return var0.argument(var1);
   }

   private static CommandExecutor _jvm_bridge_146(BruhFunMenu var0) {
      return _lambda_bridge_22(var0);
   }

   private static Command _jvm_bridge_147(Command var0, CommandExecutor var1) {
      return var0.executor(var1);
   }

   private static Command _jvm_bridge_148(Command var0, Command var1) {
      return var0.sub(var1);
   }

   private static Command _jvm_bridge_149(Command var0, Requires var1) {
      return var0.requires(var1);
   }

   private static Requires _jvm_bridge_150() {
      return _lambda_bridge_23();
   }

   private static Command _jvm_bridge_151(Command var0, Requires var1) {
      return var0.requires(var1);
   }

   private static CommandExecutor _jvm_bridge_152(BruhFunMenu var0) {
      return _lambda_bridge_24(var0);
   }

   private static Command _jvm_bridge_153(Command var0, CommandExecutor var1) {
      return var0.executor(var1);
   }

   private static Command _jvm_bridge_154(Command var0, Command var1) {
      return var0.sub(var1);
   }

   private static Command _jvm_bridge_155(Command var0, Command var1) {
      return var0.sub(var1);
   }

   private static ItemModel _jvm_bridge_156(ItemStack var0) {
      return ItemModel.fromItemStack(var0);
   }

   private static File _jvm_bridge_157(BruhFunMenu var0) {
      return var0.getDataFolder();
   }

   private static YamlMap _jvm_bridge_158(File var0) {
      return BoostedYamlMaps.load(var0);
   }

   private static Logger _jvm_bridge_159() {
      return _f_3cf881();
   }

   private static File _jvm_bridge_160(BruhFunMenu var0) {
      return var0.getDataFolder();
   }

   private static void _jvm_bridge_161(YamlMap var0, String var1, Object var2, YamlCodec var3) {
      var0.set(var1, var2, var3);
   }

   private static String _jvm_bridge_162(YamlMap var0) {
      return BoostedYamlMaps.dump(var0);
   }

   private static TextComponent _jvm_bridge_163(String var0) {
      return Component.text(var0);
   }

   private static TextComponent _jvm_bridge_164(String var0) {
      return Component.text(var0);
   }

   private static Object _jvm_bridge_165(ArgumentMap var0, String var1, String var2) {
      return var0.getOrThrow(var1, var2);
   }

   private static File _jvm_bridge_166(BruhFunMenu var0) {
      return var0.getDataFolder();
   }

   private static void _jvm_bridge_167(MenuConfig var0, Path var1) {
      var0.dump(var1);
   }

   private static Component _jvm_bridge_168(String var0) {
      return MiniMessage.deserialize(var0);
   }

   private static Object _jvm_bridge_169(ArgumentMap var0, String var1, String var2) {
      return var0.getOrThrow(var1, var2);
   }

   private static Object _jvm_bridge_170(ArgumentMap var0, String var1) {
      return var0.get(var1);
   }

   private static Object _jvm_bridge_171(ArgumentMap var0, String var1) {
      return var0.get(var1);
   }

   private static List _jvm_bridge_172(OpenCommands var0) {
      return var0.openCommands();
   }

   private static String _jvm_bridge_173(OpenCommands.OpenCommand var0) {
      return var0.menuId();
   }

   private static NamespacedKey _jvm_bridge_174(MenuConfig var0) {
      return var0.id();
   }

   private static void _jvm_bridge_175(OpenCommands.OpenCommand var0, Object var1, String var2) {
      var0.execute(var1, var2);
   }

   private static MenuLoader _jvm_bridge_176() {
      return _f_8ec7e0();
   }

   private static NamespacedKey _jvm_bridge_177(MenuConfig var0) {
      return var0.id();
   }

   private static Menu _jvm_bridge_178(MenuLoader var0, NamespacedKey var1, Player var2, Menu var3) {
      return var0.create(var1, var2, var3);
   }

   private static TextComponent _jvm_bridge_179(String var0) {
      return Component.text(var0);
   }

   private static TextComponent _jvm_bridge_180(String var0) {
      return Component.text(var0);
   }

   private static TextColor _jvm_bridge_181(int var0, int var1, int var2) {
      return TextColor.color(var0, var1, var2);
   }

   private static Logger _jvm_bridge_182(BruhFunMenu var0) {
      return var0.getSLF4JLogger();
   }

   private static Component _jvm_bridge_183(String var0) {
      return MiniMessage.deserialize(var0);
   }

   private static Component _jvm_bridge_184(String var0) {
      return MiniMessage.deserialize(var0);
   }

   private static MenuLoader _jvm_bridge_185() {
      return _f_fc112e();
   }

   private static void _jvm_bridge_186(MenuLoader var0) {
      var0.reload();
   }

   private static void _jvm_bridge_187(OpenCommands var0) {
      var0.unregister();
   }

   private static MenuLoader _jvm_bridge_188() {
      return _f_72faa1();
   }

   private static File _jvm_bridge_189(String var0, Plugin var1) {
      return ResourceUtil.saveIfNotExist(var0, var1);
   }

   private static YamlMap _jvm_bridge_190(File var0) {
      return BoostedYamlMaps.load(var0);
   }

   private static void _jvm_bridge_191(OpenCommands var0) {
      var0.register();
   }

   private static MenuLoader _jvm_bridge_192() {
      return _f_8f1607();
   }

   private static RegistryLike _jvm_bridge_193(MenuLoader var0) {
      return var0.menus();
   }

   private static int _jvm_bridge_194(RegistryLike var0) {
      return var0.size();
   }

   private static Component _jvm_bridge_195(String var0) {
      return MiniMessage.deserialize(var0);
   }
}
