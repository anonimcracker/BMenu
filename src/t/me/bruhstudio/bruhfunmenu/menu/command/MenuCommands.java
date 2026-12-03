package t.me.bruhstudio.bruhfunmenu.menu.command;

import dev.by1337.cmd.Argument;
import dev.by1337.cmd.ArgumentMap;
import dev.by1337.cmd.Command;
import dev.by1337.cmd.CommandExecutor;
import dev.by1337.cmd.CommandMsgError;
import dev.by1337.cmd.TypedExecutorDsl.Function2;
import dev.by1337.cmd.argument.ArgumentCommand;
import dev.by1337.cmd.argument.ArgumentString;
import dev.by1337.cmd.argument.ArgumentStrings;
import dev.by1337.cmd.argument.ArgumentCommand.RunnableCommand;
import dev.by1337.core.command.bcmd.CommandError;
import dev.by1337.core.command.bcmd.argument.ArgumentComponents;
import dev.by1337.core.command.bcmd.argument.ArgumentDouble;
import dev.by1337.core.command.bcmd.argument.ArgumentInt;
import dev.by1337.core.command.bcmd.argument.ArgumentSound;
import dev.by1337.core.util.text.minimessage.MiniMessage;
import dev.by1337.plc.PlaceholderApplier;
import dev.by1337.plc.PlaceholderResolver;
import dev.by1337.yaml.YamlMap;
import dev.by1337.yaml.YamlValue;
import dev.by1337.yaml.codec.DataResult;
import dev.by1337.yaml.codec.YamlCodec;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.title.Title;
import net.kyori.adventure.title.Title.Times;
import net.kyori.adventure.util.Ticks;
import org.bukkit.Bukkit;
import org.bukkit.NamespacedKey;
import org.bukkit.OfflinePlayer;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.slf4j.Logger;
import t.me.bruhstudio.bruhfunmenu.animation.Animator;
import t.me.bruhstudio.bruhfunmenu.command.CommandList;
import t.me.bruhstudio.bruhfunmenu.command.Commands;
import t.me.bruhstudio.bruhfunmenu.command.ExecuteContext;
import t.me.bruhstudio.bruhfunmenu.command.PlayerContext;
import t.me.bruhstudio.bruhfunmenu.command.argument.ArgumentParamsMap;
import t.me.bruhstudio.bruhfunmenu.command.argument.ArgumentSlots;
import t.me.bruhstudio.bruhfunmenu.hook.VaultHook;
import t.me.bruhstudio.bruhfunmenu.hook.kolbasa0516278394;
import t.me.bruhstudio.bruhfunmenu.loader.MenuConfig;
import t.me.bruhstudio.bruhfunmenu.loader.MenuLoader;
import t.me.bruhstudio.bruhfunmenu.menu.Menu;
import t.me.bruhstudio.bruhfunmenu.menu.MenuMatrix;
import t.me.bruhstudio.bruhfunmenu.placeholder.PlaceholderResolverList;
import t.me.bruhstudio.bruhfunmenu.slot.SlotBuildReason;
import t.me.bruhstudio.bruhfunmenu.slot.SlotContent;
import t.me.bruhstudio.bruhfunmenu.slot.SlotFactory;
import t.me.bruhstudio.bruhfunmenu.slot.component.MenuClickType;
import t.me.bruhstudio.bruhfunmenu.yaml.BoostedYamlMaps;

public class MenuCommands {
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
   private static final Command<ExecuteContext> LOOKUP = new Command(_str_db5551(2, 1576602298))
      .and(playerOutput().map(_lambda_bridge_138()))
      .and(voidOutput().map(_lambda_bridge_139()))
      .and(menuControl())
      .and(slotCommands().map(_lambda_bridge_140()))
      .and(misc());
   private static String[] _c_f7db8f = new String[138];
   private static byte[][] _b_53366a = new byte[138][];

   public static Command<ExecuteContext> getCommands() {
      return _native_api_156();
   }

   private static Command<SlotContent> slotCommands() {
      return _native_api_157();
   }

   private static Command<ExecuteContext> menuControl() {
      return _native_api_158();
   }

   private static Command<Void> voidOutput() {
      return _native_api_159();
   }

   private static Command<Player> playerOutput() {
      return _native_api_160();
   }

   private static Command<ExecuteContext> misc() {
      return _native_api_161();
   }

   private static Command<ExecuteContext> createLayerCommands(int var0) {
      return _native_api_162(var0);
   }

   private static void runIn(String var0, Menu var1, MenuLoader var2, ExecuteContext var3) {
      _native_api_163(var0, var1, var2, var3);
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
      _str_chunk_9();
      _sec_f6a056();
   }

   private static CommandExecutor _lambda_bridge_74() {
      return _jvm_bridge_228();
   }

   private static CommandExecutor _lambda_bridge_75() {
      return _jvm_bridge_229();
   }

   private static CommandExecutor _lambda_bridge_76() {
      return _jvm_bridge_230();
   }

   private static CommandExecutor _lambda_bridge_77() {
      return _jvm_bridge_231();
   }

   private static CommandExecutor _lambda_bridge_78() {
      return _jvm_bridge_232();
   }

   private static CommandExecutor _lambda_bridge_79() {
      return _jvm_bridge_233();
   }

   private static CommandExecutor _lambda_bridge_80() {
      return _jvm_bridge_234();
   }

   private static CommandExecutor _lambda_bridge_81() {
      return _jvm_bridge_235();
   }

   private static CommandExecutor _lambda_bridge_82() {
      return _jvm_bridge_236();
   }

   private static Function2 _lambda_bridge_83() {
      return _jvm_bridge_237();
   }

   private static Function2 _lambda_bridge_84() {
      return _jvm_bridge_238();
   }

   private static Function2 _lambda_bridge_85() {
      return _jvm_bridge_239();
   }

   private static CommandExecutor _lambda_bridge_86() {
      return _jvm_bridge_240();
   }

   private static CommandExecutor _lambda_bridge_87() {
      return _jvm_bridge_241();
   }

   private static CommandExecutor _lambda_bridge_88() {
      return _jvm_bridge_242();
   }

   private static CommandExecutor _lambda_bridge_89() {
      return _jvm_bridge_243();
   }

   private static CommandExecutor _lambda_bridge_90() {
      return _jvm_bridge_244();
   }

   private static CommandExecutor _lambda_bridge_91() {
      return _jvm_bridge_245();
   }

   private static CommandExecutor _lambda_bridge_92() {
      return _jvm_bridge_246();
   }

   private static CommandExecutor _lambda_bridge_93() {
      return _jvm_bridge_247();
   }

   private static CommandExecutor _lambda_bridge_94() {
      return _jvm_bridge_248();
   }

   private static CommandExecutor _lambda_bridge_95() {
      return _jvm_bridge_249();
   }

   private static CommandExecutor _lambda_bridge_96() {
      return _jvm_bridge_250();
   }

   private static CommandExecutor _lambda_bridge_97() {
      return _jvm_bridge_251();
   }

   private static CommandExecutor _lambda_bridge_98() {
      return _jvm_bridge_252();
   }

   private static CommandExecutor _lambda_bridge_99() {
      return _jvm_bridge_253();
   }

   private static CommandExecutor _lambda_bridge_100() {
      return _jvm_bridge_254();
   }

   private static CommandExecutor _lambda_bridge_101() {
      return _jvm_bridge_255();
   }

   private static Supplier _lambda_bridge_102() {
      return _jvm_bridge_256();
   }

   private static CommandExecutor _lambda_bridge_103() {
      return _jvm_bridge_257();
   }

   private static CommandExecutor _lambda_bridge_104() {
      return _jvm_bridge_258();
   }

   private static CommandExecutor _lambda_bridge_105() {
      return _jvm_bridge_259();
   }

   private static CommandExecutor _lambda_bridge_106() {
      return _jvm_bridge_260();
   }

   private static CommandExecutor _lambda_bridge_107() {
      return _jvm_bridge_261();
   }

   private static CommandExecutor _lambda_bridge_108() {
      return _jvm_bridge_262();
   }

   private static CommandExecutor _lambda_bridge_109() {
      return _jvm_bridge_263();
   }

   private static CommandExecutor _lambda_bridge_110() {
      return _jvm_bridge_264();
   }

   private static CommandExecutor _lambda_bridge_111() {
      return _jvm_bridge_265();
   }

   private static CommandExecutor _lambda_bridge_112() {
      return _jvm_bridge_266();
   }

   private static CommandExecutor _lambda_bridge_113() {
      return _jvm_bridge_267();
   }

   private static CommandExecutor _lambda_bridge_114() {
      return _jvm_bridge_268();
   }

   private static CommandExecutor _lambda_bridge_115() {
      return _jvm_bridge_269();
   }

   private static CommandExecutor _lambda_bridge_116() {
      return _jvm_bridge_270();
   }

   private static CommandExecutor _lambda_bridge_117() {
      return _jvm_bridge_271();
   }

   private static CommandExecutor _lambda_bridge_118() {
      return _jvm_bridge_272();
   }

   private static CommandExecutor _lambda_bridge_119() {
      return _jvm_bridge_273();
   }

   private static CommandExecutor _lambda_bridge_120() {
      return _jvm_bridge_274();
   }

   private static CommandExecutor _lambda_bridge_121() {
      return _jvm_bridge_275();
   }

   private static CommandExecutor _lambda_bridge_122(int var0) {
      return _jvm_bridge_276(var0);
   }

   private static CommandExecutor _lambda_bridge_123(int var0) {
      return _jvm_bridge_277(var0);
   }

   private static CommandExecutor _lambda_bridge_124(int var0) {
      return _jvm_bridge_278(var0);
   }

   private static CommandExecutor _lambda_bridge_125(int var0) {
      return _jvm_bridge_279(var0);
   }

   private static CommandExecutor _lambda_bridge_126(int var0) {
      return _jvm_bridge_280(var0);
   }

   private static Runnable _lambda_bridge_127(RunnableCommand var0, ExecuteContext var1) {
      switch ((4023 * 4024 & 1) != 0 ? -1171006892 : -795330582) {
         case -1171006892:
            throw null;
         case -795330582:
            return _jvm_bridge_281(var0, var1);
         default:
            throw null;
      }
   }

   private static Function _lambda_bridge_128() {
      return _jvm_bridge_282();
   }

   private static BiConsumer _lambda_bridge_129(Menu var0) {
      return _jvm_bridge_283(var0);
   }

   private static Consumer _lambda_bridge_130(Component var0) {
      return _jvm_bridge_284(var0);
   }

   private static Consumer _lambda_bridge_131(Title var0) {
      return _jvm_bridge_285(var0);
   }

   private static Consumer _lambda_bridge_132(Component var0) {
      return _jvm_bridge_286(var0);
   }

   private static Consumer _lambda_bridge_133(Component var0) {
      return _jvm_bridge_287(var0);
   }

   private static BiConsumer _lambda_bridge_134(Menu var0) {
      return _jvm_bridge_288(var0);
   }

   private static BiConsumer _lambda_bridge_135(Menu var0) {
      return _jvm_bridge_289(var0);
   }

   private static BiConsumer _lambda_bridge_136(Menu var0) {
      return _jvm_bridge_290(var0);
   }

   private static Supplier _lambda_bridge_137(String var0) {
      return _jvm_bridge_291(var0);
   }

   private static Function _lambda_bridge_138() {
      return _jvm_bridge_292();
   }

   private static Function _lambda_bridge_139() {
      return _jvm_bridge_293();
   }

   private static Function _lambda_bridge_140() {
      return _jvm_bridge_294();
   }

   private static void _sec_f6a056() {
   }

   private static Command _f_de2925() {
      return LOOKUP;
   }

   private static String _str_db5551(int var0, int var1) {
      String var2 = _c_f7db8f[var0];
      switch (var2 != null ? -1658753447 : -522730319) {
         case -1658753447:
            return var2;
         case -522730319:
            byte[] var3 = _b_53366a[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               67,
               49,
               91,
               45,
               119,
               -126,
               58,
               -4,
               -4,
               104,
               -44,
               36,
               28,
               -16,
               -12,
               0,
               -27,
               -19,
               -123,
               -61,
               -65,
               -78,
               -103,
               -61,
               88,
               -8,
               58,
               109,
               125,
               127,
               -75,
               -76
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -1752076978 : 395474383) {
                  case -1752076978:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (1760861191) {
                        case 1760861191:
                           continue;
                        default:
                           throw null;
                     }
                  case 395474383:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_f7db8f[var0] = var7;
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
      _b_53366a[0] = new byte[]{64, 8, -79, 45, 105};
      _b_53366a[1] = new byte[]{84, -100, -105, -89, 115};
      _b_53366a[2] = new byte[]{-117, 84, -51, 4};
      _b_53366a[3] = new byte[]{-104, 29, 37, -39, -92, -88, 85};
      _b_53366a[4] = new byte[]{44, -21, 125, 91, 48, 94, 45};
      _b_53366a[5] = new byte[]{30, -103, -104, 24, 58, 55, -9, -40, -91, -63, 26, 29, 73, 95, 43};
      _b_53366a[6] = new byte[]{-102, -100, -31, -102, -98, 18, -114, 90, 33, -60, 99, -97, -19, 90, 114};
      _b_53366a[7] = new byte[]{-96, 2, 34, 114, -106, -80, 74, -67};
      _b_53366a[8] = new byte[]{-56, 120, 55, -2, -20, -42, 67, 35, 115, 44, -85, -21, -113, -73, -106, -61, 112, -69};
      _b_53366a[9] = new byte[]{-119, -121, 94, -96, -115, 9, 42, 125, 50, -45, -62, -107, -18, 72, -1, -99, 17, 100};
      _b_53366a[10] = new byte[]{52, -23};
      _b_53366a[11] = new byte[]{-59, 31, -20, -61, -31, -77};
      _b_53366a[12] = new byte[]{-73, 123, 53, 69, -77, -9};
      _b_53366a[13] = new byte[]{-7, -89, 77, 1, -40, 6};
      _b_53366a[14] = new byte[]{-63, -28, -76, -114, -64, 101};
   }

   private static void _str_chunk_1() {
      _b_53366a[15] = new byte[]{53, 114, -19, 124};
      _b_53366a[16] = new byte[]{62, 110, -33, -63, 58, -38, -78, 10, -122, 24, 84, -44, 105, -84};
      _b_53366a[17] = new byte[]{-16, 52, 16, -84, -39, -107};
      _b_53366a[18] = new byte[]{-125, 109, 74, 56, -118, -56, 33, -10, 54, 10, -57, 40, -39, -66};
      _b_53366a[19] = new byte[]{-27, -70, -78, -103, -20, 7, -62, 124, 87, -14, 59, -107, -121, 109, 23, -85, 73, 88, 110, 110, 28, 43};
      _b_53366a[20] = new byte[]{25, -5, -40, 83, 61, 85, -73, -109, -94, -81, 70, 92, 83, 37};
      _b_53366a[21] = new byte[]{-10, 44, 33, -43, -14, -94, 78, 21, 77, 120, -65, -38, -100, -46};
      _b_53366a[22] = new byte[]{77, 17, 74, -101, 114, -75, 32, 88};
      _b_53366a[23] = new byte[]{119, 13, 82, 21, 104, -87, 56, -10};
      _b_53366a[24] = new byte[]{22, 24, -111, -9, 10, -89, -13, 45, -81};
      _b_53366a[25] = new byte[]{-106, -11, -62};
      _b_53366a[26] = new byte[]{-77, 115, 33, 28, -123, -43, 94, -47};
      _b_53366a[27] = new byte[]{-122, 78, 120, -126, -112, -24, 7, 111};
      _b_53366a[28] = new byte[]{37, -8, -108, 67, 30, 85};
      _b_53366a[29] = new byte[]{98, 41, -20, -63, 121, -92};
   }

   private static void _str_chunk_2() {
      _b_53366a[30] = new byte[]{-19, -79, 35, -77, -20, 21, 112};
      _b_53366a[31] = new byte[]{19, 58, 52, 49, 50, -98, 71};
      _b_53366a[32] = new byte[]{63, 4, 87, -28, 28};
      _b_53366a[33] = new byte[]{105, 69, -123, 92, 70, -4};
      _b_53366a[34] = new byte[]{-10, 86, -27, 44, -38};
      _b_53366a[35] = new byte[]{-47, 113, 29, -66, -19, -50, 126, 121, 104};
      _b_53366a[36] = new byte[]{28, 83, 101, 0, 0, -20, 6, -57, -91};
      _b_53366a[37] = new byte[]{-60, 57, -81};
      _b_53366a[38] = new byte[]{96, 106, -76, 100, 70, -41, -40, -66, -58, 51, 42, 100};
      _b_53366a[39] = new byte[]{-33, -119, -36, 34, -39, 52, -80, -40, 89, -48, 66, 2};
      _b_53366a[40] = new byte[]{83, -72, 37, -96, 117, 5, 73, 122, -11, -31, -69, -94, 22, 116, -123, -124};
      _b_53366a[41] = new byte[]{101, -17, 77, 110, 99, 82, 33, -108, -29, -74, -45, 76, 0, 35, -19, 106};
      _b_53366a[42] = new byte[]{-48, 64, -100, -19, -13, -30, -23};
      _b_53366a[43] = new byte[]{22, 57, -11, -85, 21, -101, -96};
      _b_53366a[44] = new byte[]{124, 64, 31, 24, 103, -4};
   }

   private static void _str_chunk_3() {
      _b_53366a[45] = new byte[]{-53, -83, 109, -6};
      _b_53366a[46] = new byte[]{-120, -96, 95, 68, -107, 7, 46};
      _b_53366a[47] = new byte[]{-23, 94, -85, 20, -54, -4, -36, -48, 65, 31, 48};
      _b_53366a[48] = new byte[]{-79, 31, -61, -110, -78, -67, -108, 86, 57, 94, 120};
      _b_53366a[49] = new byte[]{14, -93, 0, 75, 32, 22, 112, -108, -71, -20, -128};
      _b_53366a[50] = new byte[]{-17, 36, 107, -59, -31, -111, 27, 26, 120, 107, -53};
      _b_53366a[51] = new byte[]{-109, -83, -124, -113, -82, 9, -13, 80, 42};
      _b_53366a[52] = new byte[]{-68, -127, -19, 9, -95, 37, -102, -42, 5};
      _b_53366a[53] = new byte[]{40, 31, -14, -39, 24, -81, -105, 14, -115, 88, 101};
      _b_53366a[54] = new byte[]{-128, 101, 27, 103, -80, -43, 126, -80, 5, 34, -84};
      _b_53366a[55] = new byte[]{25, -22, 107, -31, 57, 66, 19, 63, -83, -69, -5, -7, 80, 49, -44};
      _b_53366a[56] = new byte[]{96, 102, -128, -96, 96, -50, -8, 94, -12, 55, 16, -72, 9, -67, 31};
      _b_53366a[57] = new byte[]{-75, -30, -16, 27};
      _b_53366a[58] = new byte[]{-77, -91, 24, -40, -99, 11, 97};
      _b_53366a[59] = new byte[]{41, -4, 97, 86, 39, 82, 56};
   }

   private static void _str_chunk_4() {
      _b_53366a[60] = new byte[]{45, -65, -96, 56, 4};
      _b_53366a[61] = new byte[]{127, -64, -98, -111, 79, 115, -21, 64, -1, -74};
      _b_53366a[62] = new byte[]{66, -4, -10, 83, 112};
      _b_53366a[63] = new byte[]{-119, 89, 31, -51, -69};
      _b_53366a[64] = new byte[]{127, -64, 124, -92};
      _b_53366a[65] = new byte[]{-52, 25, -105, 41, -18, -86, -20, -8, 103, 79, 9, 47, -121, -53, 53, 8, 110, -63, 73, -54, 54};
      _b_53366a[66] = new byte[]{-97, 107, -18, -17, -99, -40, -107, 62, 20, 61, 80, -23, -12, -71, 76, -50, 61, -77, 48, 12, 101};
      _b_53366a[67] = new byte[]{3, -45, 6, 109, 33, 96, 125, -68, -88, -123, -104, 121, 78, 16, -84, 84};
      _b_53366a[68] = new byte[]{-81, -128, 30, 35, -83, 51, 101, -14, 36, -42, -96, 55, -62, 67, -76, 58};
      _b_53366a[69] = new byte[]{94, 3, 115, -67, 98, -66, 3};
      _b_53366a[70] = new byte[]{-96, -127, -117, 122, -68, 60, -37};
      _b_53366a[71] = new byte[]{-26, 76, -31, -29, -57, -7, -116, 40, 95};
      _b_53366a[72] = new byte[]{-124, 8, 58, 93, -123, -67, 87, -106, 61};
      _b_53366a[73] = new byte[]{77, 50, 111, 39, 111, -106};
      _b_53366a[74] = new byte[]{69, 91, -127, -92, 117, -6, -21, 104, -20, 16, 31, -80, 14, -121, 54};
   }

   private static void _str_chunk_5() {
      _b_53366a[75] = new byte[]{-45, 97, -26, 98, -29, -64, -116, -82, 90, 42, 120, 118, -72, -67, 113};
      _b_53366a[76] = new byte[]{91, -34, -62, -39, 111, 119, -93, 10, -21};
      _b_53366a[77] = new byte[]{75, -80, 47, -101, 125, 12, 67, 69, -26, -12, -83, -121, 6, 110, -126, -86};
      _b_53366a[78] = new byte[]{36, 105, 70, 25, 50, -11, 42, -57, -87, 45, -60, 5, 73, -73, -21, 8};
      _b_53366a[79] = new byte[]{30, 105, -67, -2, 8, -121, -47, 32, -109, 45, 63, -30, 115, -73, 16, -17};
      _b_53366a[80] = new byte[]{9, -127, -8, 68, 96, 63, -106, -123, -85, -43, 98, 93, 73, 66};
      _b_53366a[81] = new byte[]{-41, 42, 32, 58, -52, -108, 78, -5, 117, 126, -70, 35, -105, -23};
      _b_53366a[82] = new byte[]{-4, 74, 65, -73, -42, -13, 38, 126, 93, 13, -38};
      _b_53366a[83] = new byte[]{2, 68, 94, 113, 8, -3, 57, -72, -125, 3, -27};
      _b_53366a[84] = new byte[]{-68, 105, -118, -56, -97};
      _b_53366a[85] = new byte[]{-118, 36, -25, -113, -96, -114, -120, 91, 43, 112, 116};
      _b_53366a[86] = new byte[]{-7, -48, 15, 1, -13, 122, 96, -43, 120, -124, -68};
      _b_53366a[87] = new byte[]{-78, -106, 83, -54, -120, 62, 59, 29, 9, -50, -43, -50, -30, 86, -28};
      _b_53366a[88] = new byte[]{33, -87, -72, 77, 59, 1, -48, -102, -102, -15, 62, 73, 81, 105, 47};
      _b_53366a[89] = new byte[]{15, -1, -26};
   }

   private static void _str_chunk_6() {
      _b_53366a[90] = new byte[]{-28, -25, 60, -73, -22, 85, 72, 93, 115, -89, -84, -82, -109, 14};
      _b_53366a[91] = new byte[]{123, -32, 59, 53, 85, 82, 79, -1, -52, -96, -85, 44, 44, 41};
      _b_53366a[92] = new byte[]{-96, 2, 74, -14, -112, -90, 46, 41, 48, 76, -15};
      _b_53366a[93] = new byte[]{16, -44, -93, 115, 32, 112, -57, -88, -96, -102, 56};
      _b_53366a[94] = new byte[]{-108, 107, -12, 32, -92, -33, -103, -15, 28, 36, 67};
      _b_53366a[95] = new byte[]{-92, 63, 28, -82, -108, -117, 113, 127, 12, 112, -117};
      _b_53366a[96] = new byte[]{-27, 119, 116, 116, -64};
      _b_53366a[97] = new byte[]{12, 4, -72, -30};
      _b_53366a[98] = new byte[]{66, -109, -97, -86, 67, 25};
      _b_53366a[99] = new byte[]{55, 20, -46, 19, 55, -68, -86, -19, -75, 86, 95, 7, 108, -40, 127, 57, -92, -4};
      _b_53366a[100] = new byte[]{-103, 119, 15, -20, -125, -37, 102, 36, 24, 0};
      _b_53366a[101] = new byte[]{-43, -31, 71, 68, -23};
      _b_53366a[102] = new byte[]{74, -73, -71, 50};
      _b_53366a[103] = new byte[]{-93, 95, -3, -99, -87, -14, -96};
      _b_53366a[104] = new byte[]{-88, -49, 4, 83, -126, 98, 121};
   }

   private static void _str_chunk_7() {
      _b_53366a[105] = new byte[]{-19, -81, 122, -51};
      _b_53366a[106] = new byte[]{-80, -123};
      _b_53366a[107] = new byte[]{57, -108, -102, 8, 19, 116};
      _b_53366a[108] = new byte[]{-123, -66, -60, -98};
      _b_53366a[109] = new byte[]{20, 8};
      _b_53366a[110] = new byte[]{-69, -17, 105, -50};
      _b_53366a[111] = new byte[]{-36, 45, -72};
      _b_53366a[112] = new byte[]{-32, -30, -4};
      _b_53366a[113] = new byte[]{-21, 60};
      _b_53366a[114] = new byte[]{-106, 42, 16, 76, -94};
      _b_53366a[115] = new byte[]{-106, 9, 74, 49, -90, -70};
      _b_53366a[116] = new byte[]{-97, 90};
      _b_53366a[117] = new byte[]{-20, 82, -16, 98, -55};
      _b_53366a[118] = new byte[]{
         4,
         120,
         -115,
         26,
         49,
         -12,
         -19,
         -14,
         74,
         -37,
         -81,
         -120,
         90,
         -113,
         34,
         60,
         83,
         -11,
         60,
         -98,
         -87,
         -86,
         42,
         -97,
         122,
         -32,
         -119,
         49,
         80,
         103,
         3,
         -24,
         105,
         41,
         -27,
         -127,
         49,
         -10,
         -20,
         -59,
         -70,
         29,
         3,
         38,
         -85
      };
      _b_53366a[119] = new byte[]{
         63,
         -27,
         96,
         -3,
         126,
         126,
         8,
         119,
         -84,
         -86,
         -8,
         -109,
         21,
         107,
         -58,
         -117,
         -75,
         47,
         -87,
         23,
         -74,
         102,
         -94,
         93,
         81,
         99,
         13,
         -13,
         49,
         -75,
         -43,
         126,
         86,
         -27,
         105,
         -88,
         42,
         86,
         90
      };
   }

   private static void _str_chunk_8() {
      _b_53366a[120] = new byte[]{-69, -112, -87};
      _b_53366a[121] = new byte[]{
         -41,
         -110,
         -111,
         -66,
         -106,
         9,
         -7,
         52,
         68,
         -35,
         9,
         -48,
         -3,
         28,
         55,
         -56,
         93,
         88,
         88,
         84,
         94,
         1,
         89,
         26,
         -32,
         8,
         -87,
         -73,
         -48,
         -64,
         110,
         110,
         -81,
         -121,
         -122,
         -21,
         -37,
         108,
         -75,
         105,
         78,
         -44,
         20,
         -7,
         -82,
         13,
         47,
         -58,
         26
      };
      _b_53366a[122] = new byte[]{
         -41,
         16,
         -42,
         16,
         -106,
         -117,
         -66,
         -102,
         68,
         95,
         78,
         126,
         -3,
         -98,
         112,
         102,
         93,
         -38,
         31,
         -6,
         94,
         -115,
         30,
         -78,
         -4,
         -118,
         -18,
         25,
         -48,
         66,
         41,
         -64,
         -81,
         5,
         -63,
         69,
         -37,
         -18,
         -14,
         -57,
         78,
         86,
         83,
         87,
         -82,
         -113,
         104,
         104,
         26
      };
      _b_53366a[123] = new byte[]{
         7,
         -72,
         -70,
         -3,
         51,
         46,
         -37,
         46,
         -72,
         -50,
         53,
         -12,
         89,
         101,
         20,
         -25,
         -95,
         68,
         100,
         22,
         -6,
         41,
         -120,
         118,
         124,
         60,
         -74,
         -40,
         81,
         -69,
         56,
         1,
         103,
         -12,
         -20,
         -104,
         91,
         71,
         -124,
         -71,
         19,
         1
      };
      _b_53366a[124] = new byte[]{
         18, -25, 119, -44, 83, 124, 23, 90, -108, -84, -28, -70, 56, 105, -39, -90, -115, 41, -75, 62, -101, 43, -77, 111, 49, 48, 18, -64, 29, -28
      };
      _b_53366a[125] = new byte[]{
         -45, -121, -65, 45, -23, 52, -34, -88, 102, -35, 52, 118, -72, 88, 40, 0, 28, 88, 101, -111, 27, 26, 38, -61, -95, 75, -38, 33, -51, -33, 10
      };
      _b_53366a[126] = new byte[]{
         -58,
         -81,
         -28,
         -77,
         -4,
         59,
         -87,
         22,
         96,
         -64,
         81,
         -37,
         -128,
         81,
         115,
         -98,
         9,
         34,
         11,
         20,
         27,
         51,
         38,
         33,
         -26,
         70,
         -107,
         -79,
         -7,
         -5,
         27,
         102,
         -10,
         -2,
         -65,
         -77,
         -101,
         80,
         -122,
         35,
         72,
         -32,
         71,
         -12,
         -14,
         61,
         18,
         -127,
         70,
         116,
         62,
         4,
         81,
         127,
         127,
         66,
         -18,
         116,
         -124,
         -74,
         -30,
         -25,
         27,
         52
      };
   }

   private static void _str_chunk_9() {
      _b_53366a[127] = new byte[]{
         -14,
         -30,
         44,
         17,
         -56,
         118,
         97,
         -76,
         84,
         -115,
         -101,
         24,
         -60,
         114,
         -78,
         117,
         117,
         33,
         -14,
         -125,
         53,
         65,
         -2,
         -67,
         -24,
         49,
         92,
         29,
         -4,
         -3,
         -103,
         -120,
         -101,
         -82,
         47,
         80,
         -9,
         71,
         97,
         -114,
         38,
         -24,
         -6,
         7,
         -117,
         36,
         -121,
         101,
         63,
         109,
         -85,
         -32,
         61,
         115,
         -17,
         -70,
         -13,
         45,
         92,
         79
      };
      _b_53366a[128] = new byte[]{
         -65,
         77,
         18,
         109,
         -2,
         -17,
         119,
         -27,
         62,
         56,
         -105,
         44,
         -22,
         -112,
         -88,
         31,
         34,
         -40,
         -119,
         -62,
         123,
         -40,
         -37,
         -52,
         -53,
         -41,
         42,
         122,
         -79,
         30,
         -20,
         -16,
         -105
      };
      _b_53366a[129] = new byte[]{53};
      _b_53366a[130] = new byte[]{
         88, -121, -126, 46, 25, 28, -11, -96, -58, -14, 4, 114, 49, 84, 36, 100, -117, 20, 73, -101, -125, 22, 72, -60, 54, 1, -16, 53, 95, -49, 108, -77
      };
      _b_53366a[131] = new byte[]{
         43,
         -57,
         -53,
         -50,
         27,
         107,
         -96,
         8,
         -82,
         -127,
         124,
         -109,
         -1,
         -63,
         -47,
         41,
         7,
         -23,
         -95,
         -42,
         93,
         -76,
         -68,
         -21,
         -69,
         -56,
         31,
         71,
         110,
         43,
         -62,
         -13,
         -50,
         100,
         21,
         107,
         -56,
         -41,
         117,
         -69,
         113,
         -51,
         -15,
         7,
         -1,
         -50,
         -48,
         24,
         -10,
         -72,
         -49,
         -123,
         12,
         -25,
         -39,
         -124,
         -33,
         -83,
         115,
         42,
         -5,
         43,
         -62,
         -13,
         -64,
         -107
      };
      _b_53366a[132] = new byte[]{-27, -102, 49, -67, -110, 60, 91, 96, 21, -104, -77, -75, -32, 74};
      _b_53366a[133] = new byte[]{52, 33, 105, 23, 24, -106, 92, -58, -117, 109, -9, 16, 119, -24, -58, 42, -36, -6, -94, -7, -54, -74, -83, -11};
      _b_53366a[134] = new byte[]{83, 92, -74, -24, 36, -3, -63, 59, -79};
      _b_53366a[135] = new byte[]{16, -33, -24, 70, 107, 97, -118};
      _b_53366a[136] = new byte[]{-20, -86, -41, 32, -52};
      _b_53366a[137] = new byte[]{40, -30, 7, -113, 28, 80};
   }

   private static Command<ExecuteContext> _native_api_156() {
      switch ((392 * 393 & 1) != 0 ? 1902987415 : -503374877) {
         case -503374877:
            return _jvm_bridge_295();
         case 1902987415:
            throw null;
         default:
            throw null;
      }
   }

   private static Command<SlotContent> _native_api_157() {
      switch ((7425 * 7426 & 1) != 0 ? 423094751 : 1815030043) {
         case 423094751:
            throw null;
         case 1815030043:
            return _jvm_bridge_309(
               _jvm_bridge_304(
                  _jvm_bridge_301(
                     _jvm_bridge_298(
                        new Command(new String(new char[]{(char)(31951 ^ 31933), (char)(19324 ^ 19219), (char)(7199 ^ 7280), (char)('ꁴ' ^ 'ꀀ')})),
                        _jvm_bridge_297(
                           new Command(
                              new String(
                                 new char[]{
                                    (char)(5346 ^ 5305),
                                    (char)('쭻' ^ '쬉'),
                                    (char)('휭' ^ '흈'),
                                    (char)(7372 ^ 7342),
                                    (char)(12470 ^ 12483),
                                    (char)(9529 ^ 9552),
                                    (char)('돚' ^ '뎶'),
                                    (char)('辌' ^ '迨'),
                                    (char)('옥' ^ '외')
                                 }
                              )
                           ),
                           _jvm_bridge_296()
                        )
                     ),
                     _jvm_bridge_300(
                        new Command(
                           new String(
                              new char[]{
                                 (char)(6405 ^ 6494),
                                 (char)('賮' ^ '貛'),
                                 (char)('阳' ^ '陃'),
                                 (char)(19873 ^ 19909),
                                 (char)(28282 ^ 28187),
                                 (char)('\udf73' ^ '\udf07'),
                                 (char)(23126 ^ 23091),
                                 (char)(15852 ^ 15793)
                              }
                           )
                        ),
                        _jvm_bridge_299()
                     )
                  ),
                  _jvm_bridge_303(
                     new Command(
                        new String(new char[]{(char)(11265 ^ 11354), (char)(30810 ^ 30782), (char)('ꦪ' ^ '꧃'), (char)(7678 ^ 7579), (char)(25927 ^ 25882)})
                     ),
                     _jvm_bridge_302()
                  )
               ),
               _jvm_bridge_308(
                  _jvm_bridge_306(
                     _jvm_bridge_305(
                        new Command(
                           new String(
                              new char[]{
                                 (char)(12062 ^ 12101),
                                 (char)(17506 ^ 17425),
                                 (char)(12237 ^ 12200),
                                 (char)(27195 ^ 27215),
                                 (char)(4638 ^ 4673),
                                 (char)(11718 ^ 11690),
                                 (char)(15419 ^ 15444),
                                 (char)('쟀' ^ '잣'),
                                 (char)('유' ^ '읁'),
                                 (char)('\uebc1' ^ '\uebad'),
                                 (char)(16902 ^ 16987)
                              }
                           )
                        ),
                        new ArgumentString(_str_db5551(0, 1637374067))
                     ),
                     new ArgumentStrings(_str_db5551(1, -6239135))
                  ),
                  _jvm_bridge_307()
               )
            );
         default:
            throw null;
      }
   }

   private static Command<ExecuteContext> _native_api_158() {
      switch ((2857 * 2858 & 1) != 0 ? -1857687006 : 1542652688) {
         case -1857687006:
            throw null;
         case 1542652688:
            Command var10000 = new Command(_str_db5551(2, 1576602298));
            Command var10001 = new Command(_str_db5551(3, -1154322560));
            String[] var10002 = new String[-222215684 + 222215685];
            var10002[(234464565 ^ -234464565) + ((234464565 & -234464565) << 1)] = _str_db5551(4, 424327476);
            var10000 = _jvm_bridge_313(var10000, _jvm_bridge_312(_jvm_bridge_310(var10001, var10002), _jvm_bridge_311()));
            var10001 = new Command(_str_db5551(5, 1988291078));
            var10002 = new String[(121853510 ^ -121853509) + ((121853510 & -121853509) << 1)];
            var10002[(75952739 ^ -75952739) + ((75952739 & -75952739) << 1)] = _str_db5551(6, -723791998);
            var10000 = _jvm_bridge_318(
               var10000,
               _jvm_bridge_317(_jvm_bridge_315(_jvm_bridge_314(var10001, var10002), new ArgumentStrings(_str_db5551(7, 840195200))), _jvm_bridge_316())
            );
            var10001 = new Command(_str_db5551(8, -1876096048));
            var10002 = new String[(125162207 ^ -125162206) + ((125162207 & -125162206) << 1)];
            var10002[-241821678 + 241821678] = _str_db5551(9, -295381871);
            var10000 = _jvm_bridge_324(
               var10000,
               _jvm_bridge_323(
                  _jvm_bridge_321(
                     _jvm_bridge_320(_jvm_bridge_319(var10001, var10002), new ArgumentString(_str_db5551(10, 1337834526))),
                     new ArgumentStrings(_str_db5551(7, 840195200))
                  ),
                  _jvm_bridge_322()
               )
            );
            var10001 = new Command(_str_db5551(11, -1376359203));
            var10002 = new String[(40781651 ^ -40781650) + ((40781651 & -40781650) << 1)];
            var10002[24749059 ^ 24749059] = _str_db5551(12, 185542831);
            var10000 = _jvm_bridge_329(
               var10000,
               _jvm_bridge_328(_jvm_bridge_326(_jvm_bridge_325(var10001, var10002), new ArgumentStrings(_str_db5551(7, 840195200))), _jvm_bridge_327())
            );
            var10001 = new Command(_str_db5551(13, 1766250977));
            var10002 = new String[474041264 ^ 474041265];
            var10002[-21840803 + 21840803] = _str_db5551(14, -962610471);
            var10000 = _jvm_bridge_344(
               _jvm_bridge_341(
                  _jvm_bridge_338(
                     _jvm_bridge_335(
                        var10000,
                        _jvm_bridge_334(
                           _jvm_bridge_332(
                              _jvm_bridge_331(_jvm_bridge_330(var10001, var10002), new ArgumentString(_str_db5551(15, 618145307))),
                              new ArgumentStrings(_str_db5551(7, 840195200))
                           ),
                           _jvm_bridge_333()
                        )
                     ),
                     _jvm_bridge_337(new Command(_str_db5551(16, -2099171566)), new ArgumentParamsMap(_str_db5551(17, -533109565)), _jvm_bridge_336())
                  ),
                  _jvm_bridge_340(new Command(_str_db5551(18, 2121416098)), new ArgumentParamsMap(_str_db5551(17, -533109565)), _jvm_bridge_339())
               ),
               _jvm_bridge_343(new Command(_str_db5551(19, -544544060)), new ArgumentParamsMap(_str_db5551(17, -533109565)), _jvm_bridge_342())
            );
            var10001 = new Command(_str_db5551(20, 1036158977));
            var10002 = new String[(187689262 ^ -187689261) + ((187689262 & -187689261) << 1)];
            var10002[(52195157 ^ -52195157) + ((52195157 & -52195157) << 1)] = _str_db5551(21, -1692696594);
            var10000 = _jvm_bridge_350(
               var10000,
               _jvm_bridge_349(
                  _jvm_bridge_347(
                     _jvm_bridge_346(_jvm_bridge_345(var10001, var10002), new ArgumentString(_str_db5551(15, 618145307))),
                     new ArgumentStrings(_str_db5551(7, 840195200))
                  ),
                  _jvm_bridge_348()
               )
            );
            var10001 = new Command(_str_db5551(22, -111906219));
            var10002 = new String[-189562347 + 189562348];
            var10002[-85741465 + 85741465] = _str_db5551(23, 1466715759);
            return _jvm_bridge_354(var10000, _jvm_bridge_353(_jvm_bridge_351(var10001, var10002), _jvm_bridge_352()));
         default:
            throw null;
      }
   }

   private static Command<Void> _native_api_159() {
      switch ((3534 * 3535 & 1) != 0 ? 1121970169 : -1672607365) {
         case -1672607365:
            Command var10000 = new Command(new String(new char[]{(char)(25245 ^ 25327), (char)('컘' ^ '캷'), (char)(4504 ^ 4599), (char)(6159 ^ 6267)}));
            Command var10001 = new Command(
               new String(
                  new char[]{
                     (char)('鋁' ^ '銚'),
                     (char)('\ue358' ^ '\ue31a'),
                     (char)('뫓' ^ '몁'),
                     (char)(8674 ^ 8621),
                     (char)(10662 ^ 10727),
                     (char)('\udb34' ^ '\udb70'),
                     (char)(14951 ^ 14884),
                     (char)(32006 ^ 32071),
                     (char)(6675 ^ 6720),
                     (char)(7868 ^ 7912),
                     (char)('좒' ^ '죏')
                  }
               )
            );
            String[] var10002 = new String[(92891692 ^ -92891691) + ((92891692 & -92891691) << 1)];
            var10002[-2139250959 ^ -2139250959] = new String(
               new char[]{
                  (char)('ꁍ' ^ 'ꀖ'),
                  (char)(12901 ^ 12807),
                  (char)('\ue89d' ^ '\ue8ef'),
                  (char)(29419 ^ 29316),
                  (char)(27974 ^ 27943),
                  (char)(16475 ^ 16447),
                  (char)('铒' ^ '钱'),
                  (char)(12385 ^ 12288),
                  (char)(28341 ^ 28358),
                  (char)('퓰' ^ '풄'),
                  (char)(18003 ^ 17934)
               }
            );
            var10000 = _jvm_bridge_359(
               var10000,
               _jvm_bridge_358(
                  _jvm_bridge_356(
                     _jvm_bridge_355(var10001, var10002),
                     new ArgumentComponents(new String(new char[]{(char)(25668 ^ 25641), (char)(9775 ^ 9820), (char)('헚' ^ '햽')}))
                  ),
                  _jvm_bridge_357()
               )
            );
            var10001 = new Command(
               new String(
                  new char[]{
                     (char)('즛' ^ '지'),
                     (char)('莽' ^ '菾'),
                     (char)(21418 ^ 21477),
                     (char)(24209 ^ 24287),
                     (char)('薖' ^ '藅'),
                     (char)(16308 ^ 16379),
                     (char)('컦' ^ '캪'),
                     (char)('혮' ^ '홫'),
                     (char)('닫' ^ '늶')
                  }
               )
            );
            var10002 = new String[-227213 + 227214];
            var10002[524983927 ^ 524983927] = _str_db5551(24, -1264236018);
            return _jvm_bridge_364(
               var10000,
               _jvm_bridge_363(_jvm_bridge_361(_jvm_bridge_360(var10001, var10002), new ArgumentStrings(_str_db5551(25, 318613942))), _jvm_bridge_362())
            );
         case 1121970169:
            throw null;
         default:
            throw null;
      }
   }

   private static Command<Player> _native_api_160() {
      switch ((2197 * 2198 & 1) != 0 ? -822432571 : 1923475218) {
         case -822432571:
            throw null;
         case 1923475218:
            Command var10000 = new Command(_str_db5551(2, 1576602298));
            Command var10001 = new Command(_str_db5551(26, 1882591915));
            String[] var10002 = new String[1218984037 ^ 1218984036];
            var10002[1568477086 ^ 1568477086] = _str_db5551(27, -833679458);
            var10000 = _jvm_bridge_369(
               var10000,
               _jvm_bridge_368(_jvm_bridge_366(_jvm_bridge_365(var10001, var10002), new ArgumentStrings(_str_db5551(25, 318613942))), _jvm_bridge_367())
            );
            var10001 = new Command(_str_db5551(28, 797411901));
            var10002 = new String[-1628794016 ^ -1628794015];
            var10002[-89550111 + 89550111] = _str_db5551(29, -1914733702);
            var10000 = _jvm_bridge_374(
               var10000,
               _jvm_bridge_373(_jvm_bridge_371(_jvm_bridge_370(var10001, var10002), new ArgumentStrings(_str_db5551(25, 318613942))), _jvm_bridge_372())
            );
            var10001 = new Command(_str_db5551(30, -350751755));
            var10002 = new String[-7201187 + 7201188];
            var10002[-91772840 + 91772840] = _str_db5551(31, 1226856459);
            var10000 = _jvm_bridge_381(
               var10000,
               _jvm_bridge_380(
                  _jvm_bridge_378(
                     _jvm_bridge_377(
                        _jvm_bridge_376(_jvm_bridge_375(var10001, var10002), new ArgumentSound(_str_db5551(32, -1485219313))),
                        new ArgumentDouble(_str_db5551(33, 78781276))
                     ),
                     new ArgumentDouble(_str_db5551(34, 1657409221))
                  ),
                  _jvm_bridge_379()
               )
            );
            var10001 = new Command(_str_db5551(35, -1073541687));
            var10002 = new String[-222929383 + 222929384];
            var10002[-1257776820 ^ -1257776820] = _str_db5551(36, 1583025924);
            var10000 = _jvm_bridge_386(
               var10000,
               _jvm_bridge_385(_jvm_bridge_383(_jvm_bridge_382(var10001, var10002), new ArgumentComponents(_str_db5551(37, -1080853526))), _jvm_bridge_384())
            );
            var10001 = new Command(_str_db5551(38, 497818232));
            var10002 = new String[-754373479 ^ -754373480];
            var10002[(57292792 ^ -57292792) + ((57292792 & -57292792) << 1)] = _str_db5551(39, 2078595527);
            var10000 = _jvm_bridge_391(
               var10000,
               _jvm_bridge_390(_jvm_bridge_388(_jvm_bridge_387(var10001, var10002), new ArgumentComponents(_str_db5551(37, -1080853526))), _jvm_bridge_389())
            );
            var10001 = new Command(_str_db5551(40, -650262453));
            var10002 = new String[-354199340 ^ -354199339];
            var10002[-39621063 + 39621063] = _str_db5551(41, 930463613);
            var10000 = _jvm_bridge_396(
               var10000,
               _jvm_bridge_395(_jvm_bridge_393(_jvm_bridge_392(var10001, var10002), new ArgumentComponents(_str_db5551(37, -1080853526))), _jvm_bridge_394())
            );
            var10001 = new Command(_str_db5551(42, -1802623544));
            var10002 = new String[-121956986 ^ -121956985];
            var10002[-166696724 + 166696724] = _str_db5551(43, -221807602);
            var10000 = _jvm_bridge_404(
               var10000,
               _jvm_bridge_403(
                  _jvm_bridge_401(
                     _jvm_bridge_400(
                        _jvm_bridge_399(
                           _jvm_bridge_398(_jvm_bridge_397(var10001, var10002), new ArgumentString(_str_db5551(37, -1080853526))),
                           new ArgumentInt(_str_db5551(44, 1344278617))
                        ),
                        new ArgumentInt(_str_db5551(45, -1369970437))
                     ),
                     new ArgumentInt(_str_db5551(46, 207679661))
                  ),
                  _jvm_bridge_402()
               )
            );
            var10001 = new Command(_str_db5551(47, 1840856049));
            var10002 = new String[-192252358 + 192252359];
            var10002[(150326974 ^ -150326974) + ((150326974 & -150326974) << 1)] = _str_db5551(48, -873375063);
            var10000 = _jvm_bridge_412(
               var10000,
               _jvm_bridge_411(
                  _jvm_bridge_409(
                     _jvm_bridge_408(
                        _jvm_bridge_407(
                           _jvm_bridge_406(_jvm_bridge_405(var10001, var10002), new ArgumentString(_str_db5551(37, -1080853526))),
                           new ArgumentInt(_str_db5551(44, 1344278617))
                        ),
                        new ArgumentInt(_str_db5551(45, -1369970437))
                     ),
                     new ArgumentInt(_str_db5551(46, 207679661))
                  ),
                  _jvm_bridge_410()
               )
            );
            var10001 = new Command(_str_db5551(49, 688508950));
            var10002 = new String[-236199074 + 236199075];
            var10002[(80734185 ^ -80734185) + ((80734185 & -80734185) << 1)] = _str_db5551(50, -2025687049);
            return _jvm_bridge_417(
               var10000,
               _jvm_bridge_416(_jvm_bridge_414(_jvm_bridge_413(var10001, var10002), new ArgumentComponents(_str_db5551(37, -1080853526))), _jvm_bridge_415())
            );
         default:
            throw null;
      }
   }

   private static Command<ExecuteContext> _native_api_161() {
      switch ((9371 * 9372 & 1) != 0 ? -2085685021 : -441187391) {
         case -2085685021:
            throw null;
         case -441187391:
            Command var0 = new Command(_str_db5551(2, 1576602298));
            Command var10001 = new Command(_str_db5551(51, -459616629));
            String[] var10002 = new String[-69075821 + 69075822];
            var10002[1027241223 ^ 1027241223] = _str_db5551(52, 1121174180);
            _jvm_bridge_421(var0, _jvm_bridge_420(_jvm_bridge_418(var10001, var10002), _jvm_bridge_419()));
            var10001 = new Command(_str_db5551(53, -1595114192));
            var10002 = new String[(48268182 ^ -48268181) + ((48268182 & -48268181) << 1)];
            var10002[(185230408 ^ -185230408) + ((185230408 & -185230408) << 1)] = _str_db5551(54, 1042622360);
            _jvm_bridge_427(
               var0,
               _jvm_bridge_426(
                  _jvm_bridge_424(
                     _jvm_bridge_423(_jvm_bridge_422(var10001, var10002), new ArgumentString(_str_db5551(0, 1637374067))),
                     new ArgumentStrings(_str_db5551(1, -6239135))
                  ),
                  _jvm_bridge_425()
               )
            );
            var10001 = new Command(_str_db5551(55, -1669492223));
            var10002 = new String[-14660952 + 14660953];
            var10002[99294771 ^ 99294771] = _str_db5551(56, -38388104);
            _jvm_bridge_432(
               var0, _jvm_bridge_431(_jvm_bridge_429(_jvm_bridge_428(var10001, var10002), new ArgumentString(_str_db5551(57, 1540269983))), _jvm_bridge_430())
            );
            var10001 = new Command(_str_db5551(58, -1190735701));
            var10002 = new String[-109316723 + 109316724];
            var10002[-38157575 + 38157575] = _str_db5551(59, 392145201);
            _jvm_bridge_439(
               var0,
               _jvm_bridge_438(
                  _jvm_bridge_436(
                     _jvm_bridge_434(_jvm_bridge_433(var10001, var10002), new ArgumentInt(_str_db5551(60, 1956113162))),
                     new ArgumentCommand(_str_db5551(25, 318613942), _jvm_bridge_435())
                  ),
                  _jvm_bridge_437()
               )
            );
            var10001 = new Command(_str_db5551(61, -760183961));
            var10002 = new String[(3576805 ^ -3576804) + ((3576805 & -3576804) << 1)];
            var10002[-154293115 ^ -154293115] = _str_db5551(61, -760183961);
            _jvm_bridge_443(var0, _jvm_bridge_442(_jvm_bridge_440(var10001, var10002), _jvm_bridge_441()));
            var10001 = new Command(_str_db5551(62, 821600090));
            var10002 = new String[-121420434 + 121420435];
            var10002[-104903915 + 104903915] = _str_db5551(63, -1909384559);
            _jvm_bridge_448(
               var0, _jvm_bridge_447(_jvm_bridge_445(_jvm_bridge_444(var10001, var10002), new ArgumentString(_str_db5551(64, -330657710))), _jvm_bridge_446())
            );
            var10001 = new Command(_str_db5551(65, 1300392404));
            var10002 = new String[-163810770 + 163810771];
            var10002[-1716957980 ^ -1716957980] = _str_db5551(66, -1411695737);
            _jvm_bridge_452(var0, _jvm_bridge_451(_jvm_bridge_449(var10001, var10002), _jvm_bridge_450()));
            var10001 = new Command(_str_db5551(67, 152281883));
            var10002 = new String[(13958843 ^ -13958842) + ((13958843 & -13958842) << 1)];
            var10002[-136935785 + 136935785] = _str_db5551(68, 1730924727);
            _jvm_bridge_456(var0, _jvm_bridge_455(_jvm_bridge_453(var10001, var10002), _jvm_bridge_454()));
            var10001 = new Command(_str_db5551(69, -983272378));
            var10002 = new String[-166873547 + 166873548];
            var10002[(118698288 ^ -118698288) + ((118698288 & -118698288) << 1)] = _str_db5551(70, 582801080);
            _jvm_bridge_460(var0, _jvm_bridge_459(_jvm_bridge_457(var10001, var10002), _jvm_bridge_458()));
            var10001 = new Command(_str_db5551(71, -2131411202));
            var10002 = new String[-777161162 ^ -777161161];
            var10002[(29074369 ^ -29074369) + ((29074369 & -29074369) << 1)] = _str_db5551(72, 504257180);
            _jvm_bridge_465(
               var0, _jvm_bridge_464(_jvm_bridge_462(_jvm_bridge_461(var10001, var10002), new ArgumentString(_str_db5551(73, 2084988541))), _jvm_bridge_463())
            );
            var10001 = new Command(_str_db5551(74, -576767651));
            var10002 = new String[1133130579 ^ 1133130578];
            var10002[-182622202 + 182622202] = _str_db5551(75, 1004020683);
            _jvm_bridge_470(
               var0, _jvm_bridge_469(_jvm_bridge_467(_jvm_bridge_466(var10001, var10002), new ArgumentString(_str_db5551(76, -1712291463))), _jvm_bridge_468())
            );
            var10001 = new Command(_str_db5551(77, -147271341));
            var10002 = new String[-178705541 + 178705545];
            var10002[(136691248 ^ -136691248) + ((136691248 & -136691248) << 1)] = _str_db5551(78, 1433479228);
            var10002[-75256635 + 75256636] = _str_db5551(79, -1299568634);
            var10002[-231994580 + 231994582] = _str_db5551(80, 281205818);
            var10002[252048478 ^ 252048477] = _str_db5551(81, 1847228388);
            _jvm_bridge_475(
               var0, _jvm_bridge_474(_jvm_bridge_472(_jvm_bridge_471(var10001, var10002), new ArgumentString(_str_db5551(76, -1712291463))), _jvm_bridge_473())
            );
            var10001 = new Command(_str_db5551(82, -866960156));
            var10002 = new String[-218402660 + 218402661];
            var10002[-109094867 + 109094867] = _str_db5551(83, 711725594);
            _jvm_bridge_480(
               var0, _jvm_bridge_479(_jvm_bridge_477(_jvm_bridge_476(var10001, var10002), new ArgumentDouble(_str_db5551(84, -1952172132))), _jvm_bridge_478())
            );
            var10001 = new Command(_str_db5551(85, -369278574));
            var10002 = new String[-1757163747 ^ -1757163748];
            var10002[1357868846 ^ 1357868846] = _str_db5551(86, 1194694113);
            _jvm_bridge_485(
               var0, _jvm_bridge_484(_jvm_bridge_482(_jvm_bridge_481(var10001, var10002), new ArgumentDouble(_str_db5551(84, -1952172132))), _jvm_bridge_483())
            );
            var10001 = new Command(_str_db5551(87, -1521617494));
            var10002 = new String[271300294 ^ 271300295];
            var10002[(64273618 ^ -64273618) + ((64273618 & -64273618) << 1)] = _str_db5551(88, 42396217);
            _jvm_bridge_490(
               var0, _jvm_bridge_489(_jvm_bridge_487(_jvm_bridge_486(var10001, var10002), new ArgumentSlots(_str_db5551(89, 1625209919))), _jvm_bridge_488())
            );
            var10001 = new Command(_str_db5551(90, -32005124));
            var10002 = new String[-241099269 + 241099270];
            var10002[-779493650 ^ -779493650] = _str_db5551(91, 1546683491);
            _jvm_bridge_495(
               var0, _jvm_bridge_494(_jvm_bridge_492(_jvm_bridge_491(var10001, var10002), new ArgumentSlots(_str_db5551(89, 1625209919))), _jvm_bridge_493())
            );
            var10001 = new Command(_str_db5551(92, -1166518344));
            var10002 = new String[-209667862 + 209667863];
            var10002[-220790764 + 220790764] = _str_db5551(93, 464625928);
            _jvm_bridge_500(
               var0, _jvm_bridge_499(_jvm_bridge_497(_jvm_bridge_496(var10001, var10002), new ArgumentSlots(_str_db5551(89, 1625209919))), _jvm_bridge_498())
            );
            var10001 = new Command(_str_db5551(94, 2043292044));
            var10002 = new String[-239023527 + 239023528];
            var10002[(186601043 ^ -186601043) + ((186601043 & -186601043) << 1)] = _str_db5551(95, -687710788);
            _jvm_bridge_505(
               var0, _jvm_bridge_504(_jvm_bridge_502(_jvm_bridge_501(var10001, var10002), new ArgumentString(_str_db5551(96, 895168466))), _jvm_bridge_503())
            );
            _jvm_bridge_508(var0, _jvm_bridge_507(new Command(_str_db5551(97, -1835843564)), _jvm_bridge_506()));
            _jvm_bridge_511(var0, _jvm_bridge_510(new Command(_str_db5551(98, -257178022)), _jvm_bridge_509()));
            _jvm_bridge_514(var0, _jvm_bridge_513(new Command(_str_db5551(99, 1323584559)), _jvm_bridge_512()));
            _jvm_bridge_519(
               var0,
               _jvm_bridge_518(
                  new Command(_str_db5551(100, -1405274751)),
                  _jvm_bridge_517(_jvm_bridge_515(new Command(_str_db5551(101, 175488245)), new ArgumentInt(_str_db5551(102, 1804462714))), _jvm_bridge_516())
               )
            );
            Command var10000 = new Command(_str_db5551(103, -909704517));
            String[] var20 = new String[-346743027 ^ -346743028];
            var20[602790630 ^ 602790630] = _str_db5551(104, 656323248);
            Command var1 = _jvm_bridge_520(var10000, var20);
            int var2 = (137589618 ^ -137589618) + ((137589618 & -137589618) << 1);

            while (true) {
               switch (var2 < (249451401 ^ -249451385) + ((249451401 & -249451385) << 1) ? -588550073 : -797919326) {
                  case -797919326:
                     _jvm_bridge_523(var0, var1);
                     return var0;
                  case -588550073:
                     _jvm_bridge_522(var1, _jvm_bridge_521(var2));
                     var2++;
                     switch (1259857459) {
                        case 1259857459:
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

   private static Command<ExecuteContext> _native_api_162(int var0) {
      switch ((8937 * 8938 & 1) != 0 ? -855293315 : -663850509) {
         case -855293315:
            throw null;
         case -663850509:
            Command var10000 = new Command(Integer.toString(var0));
            Command var10001 = new Command(_str_db5551(105, -2057834045));
            String[] var10002 = new String[337220853 ^ 337220852];
            var10002[-172075959 + 172075959] = _str_db5551(106, -479214946);
            var10000 = _jvm_bridge_530(
               var10000,
               _jvm_bridge_529(
                  _jvm_bridge_527(
                     _jvm_bridge_526(
                        _jvm_bridge_525(_jvm_bridge_524(var10001, var10002), new ArgumentInt(_str_db5551(107, 1085850646))),
                        new ArgumentSlots(_str_db5551(108, -554631776))
                     ),
                     new ArgumentSlots(_str_db5551(109, 1007244835))
                  ),
                  _jvm_bridge_528(var0)
               )
            );
            var10001 = new Command(_str_db5551(110, -1706905189));
            var10002 = new String[-89118272 + 89118273];
            var10002[-1034221918 ^ -1034221918] = _str_db5551(111, -73765636);
            var10000 = _jvm_bridge_537(
               var10000,
               _jvm_bridge_536(
                  _jvm_bridge_534(
                     _jvm_bridge_533(
                        _jvm_bridge_532(_jvm_bridge_531(var10001, var10002), new ArgumentInt(_str_db5551(107, 1085850646))),
                        new ArgumentSlots(_str_db5551(108, -554631776))
                     ),
                     new ArgumentSlots(_str_db5551(109, 1007244835))
                  ),
                  _jvm_bridge_535(var0)
               )
            );
            var10001 = new Command(_str_db5551(112, 1507047120));
            var10002 = new String[(42253324 ^ -42253323) + ((42253324 & -42253323) << 1)];
            var10002[(70762434 ^ -70762434) + ((70762434 & -70762434) << 1)] = _str_db5551(113, -1209304613);
            var10000 = _jvm_bridge_543(
               var10000,
               _jvm_bridge_542(
                  _jvm_bridge_540(
                     _jvm_bridge_539(_jvm_bridge_538(var10001, var10002), new ArgumentString(_str_db5551(57, 1540269983))),
                     new ArgumentSlots(_str_db5551(114, 354711462))
                  ),
                  _jvm_bridge_541(var0)
               )
            );
            var10001 = new Command(_str_db5551(115, 1937530279));
            var10002 = new String[(174376995 ^ -174376994) + ((174376995 & -174376994) << 1)];
            var10002[(87293479 ^ -87293479) + ((87293479 & -87293479) << 1)] = _str_db5551(116, -793442642);
            return _jvm_bridge_551(
               _jvm_bridge_548(
                  var10000,
                  _jvm_bridge_547(_jvm_bridge_545(_jvm_bridge_544(var10001, var10002), new ArgumentSlots(_str_db5551(114, 354711462))), _jvm_bridge_546(var0))
               ),
               _jvm_bridge_550(new Command(_str_db5551(117, 785256396)), _jvm_bridge_549(var0))
            );
         default:
            throw null;
      }
   }

   private static void _native_api_163(String var0, Menu var1, MenuLoader var2, ExecuteContext var3) {
      if ((8734 * 8735 & 1) != 0) {
         throw null;
      } else {
         if (var0 != null && !var0.isBlank()) {
            try {
               SlotContent var10001 = var3.item;
               String var7 = String.valueOf(var1.getId());
               ExecuteContext var4 = _jvm_bridge_552(
                  var1,
                  var10001,
                  new String(
                        new char[]{
                           (char)(26893 ^ 27007),
                           (char)('黅' ^ '麰'),
                           (char)(14725 ^ 14827),
                           (char)(12218 ^ 12186),
                           (char)('뙭' ^ '똄'),
                           (char)('ꍭ' ^ 'ꌃ'),
                           (char)(20930 ^ 20962)
                        }
                     )
                     + var7
               );

               try {
                  YamlMap var5 = _jvm_bridge_553(
                     new String(
                           new char[]{
                              (char)('뮍' ^ '믩'), (char)(17978 ^ 18011), (char)('臈' ^ '膼'), (char)(4744 ^ 4841), (char)('뵴' ^ '뵎'), (char)(25065 ^ 25033)
                           }
                        )
                        + var0
                  );
                  List var6 = (List)_jvm_bridge_555(
                        _jvm_bridge_554(var5, new String(new char[]{(char)('醈' ^ '釬'), (char)('膉' ^ '臨'), (char)(10520 ^ 10604), (char)(27918 ^ 28015)})),
                        YamlCodec.STRINGS
                     )
                     .getOrThrow();
                  var1.runCommands(var4, var6);
               } catch (Throwable var9) {
                  if (var4 != null) {
                     try {
                        _jvm_bridge_557(var4);
                     } catch (Throwable var8) {
                        var9.addSuppressed(var8);
                     }
                  }

                  throw var9;
               }

               if (var4 != null) {
                  _jvm_bridge_556(var4);
               }
            } catch (Exception var10) {
               _jvm_bridge_558(var2)
                  .error(
                     new String(
                        new char[]{
                           (char)(8856 ^ 8926),
                           (char)(4725 ^ 4628),
                           (char)('褹' ^ '襐'),
                           (char)(7019 ^ 6919),
                           (char)('ꂙ' ^ 'ꃼ'),
                           (char)('쓻' ^ '쒟'),
                           (char)(27019 ^ 27051),
                           (char)('錿' ^ '鍋'),
                           (char)(30811 ^ 30772),
                           (char)(9255 ^ 9223),
                           (char)('\ue885' ^ '\ue8f5'),
                           (char)('餮' ^ '饏'),
                           (char)('벞' ^ '볬'),
                           (char)(4491 ^ 4600),
                           (char)(17743 ^ 17706),
                           (char)('\ud970' ^ '\ud950'),
                           (char)(29726 ^ 29821),
                           (char)(29323 ^ 29412),
                           (char)('흅' ^ '휨'),
                           (char)(25849 ^ 25748),
                           (char)(9448 ^ 9353),
                           (char)(7295 ^ 7185),
                           (char)(8465 ^ 8565),
                           (char)(30615 ^ 30692),
                           (char)('蒢' ^ '蒂'),
                           (char)(28444 ^ 28519),
                           (char)('ꥠ' ^ 'ꤝ')
                        }
                     ),
                     var0,
                     var10
                  );
            }
         }
      }
   }

   private static void _native_api_164(int var0, ExecuteContext var1, ArgumentMap var2) {
      switch ((646 * 647 & 1) != 0 ? 221548726 : 1554338534) {
         case 221548726:
            throw null;
         case 1554338534:
            Arrays.fill(_jvm_bridge_559(var1.menu.layers(), var0), null);
            return;
         default:
            throw null;
      }
   }

   private static void _native_api_165(int var0, ExecuteContext var1, ArgumentMap var2) {
      switch ((8621 * 8622 & 1) != 0 ? 15232007 : 1583608444) {
         case 15232007:
            throw null;
         case 1583608444:
            int[] var3 = (int[])_jvm_bridge_560(
               var2,
               new String(new char[]{(char)('\ue121' ^ '\ue152'), (char)(10962 ^ 10942), (char)('蓞' ^ '蒱'), (char)('싍' ^ '승'), (char)(31736 ^ 31627)}),
               new String(
                  new char[]{
                     (char)(23534 ^ 23483),
                     (char)(12782 ^ 12701),
                     (char)('\ue4ca' ^ '\ue4af'),
                     (char)(23109 ^ 23167),
                     (char)(8612 ^ 8580),
                     (char)('\ud8b7' ^ '\ud8ec'),
                     (char)('踸' ^ '蹔'),
                     (char)(9308 ^ 9277),
                     (char)('씗' ^ '앮'),
                     (char)(31477 ^ 31376),
                     (char)('\udf7a' ^ '\udf08'),
                     (char)('휖' ^ '흋'),
                     (char)('魚' ^ '魺'),
                     (char)('ꐄ' ^ 'ꐸ'),
                     (char)('썲' ^ '쌞'),
                     (char)(30760 ^ 30793),
                     (char)(10952 ^ 10929),
                     (char)(18800 ^ 18709),
                     (char)('썸' ^ '쌊'),
                     (char)('\ue325' ^ '\ue31b'),
                     (char)('\udd71' ^ '\udd51'),
                     (char)('\uda77' ^ '\uda05'),
                     (char)('\ue68a' ^ '\ue6ef'),
                     (char)(29870 ^ 29891),
                     (char)(11007 ^ 10896),
                     (char)(7699 ^ 7781),
                     (char)(15393 ^ 15428),
                     (char)('뉍' ^ '뉭'),
                     (char)(13435 ^ 13383),
                     (char)(30359 ^ 30462),
                     (char)(15875 ^ 15991),
                     (char)(18097 ^ 18132),
                     (char)(19309 ^ 19200),
                     (char)(16449 ^ 16511),
                     (char)(15754 ^ 15786),
                     (char)(26673 ^ 26637),
                     (char)('蚪' ^ '蛙'),
                     (char)(4548 ^ 4520),
                     (char)('륉' ^ '뤦'),
                     (char)(15345 ^ 15237),
                     (char)(11126 ^ 11013),
                     (char)('荂' ^ '荼')
                  }
               )
            );
            SlotContent[] var4 = _jvm_bridge_561(var1.menu.layers(), var0);
            int[] var5 = var3;
            int var6 = var3.length;
            int var7 = -264390107 + 264390107;

            while (true) {
               switch (var7 < var6 ? 1441495389 : -721848519) {
                  case -721848519:
                     return;
                  case 1441495389:
                     int var8 = var5[var7];
                     switch (var8 >= 0 ? -1591715267 : -746361647) {
                        case -1591715267:
                           switch (var8 >= var4.length ? 347414666 : -1632379829) {
                              case -1632379829:
                                 var4[var8] = null;
                                 var7++;
                                 switch (1715570184) {
                                    case 1715570184:
                                       continue;
                                    default:
                                       throw null;
                                 }
                              case 347414666:
                                 break;
                              default:
                                 throw null;
                           }
                        case -746361647:
                           String var10002 = _str_db5551(118, -1945712490);
                           Object[] var10003 = new Object[(225497185 ^ -225497184) + ((225497185 & -225497184) << 1)];
                           var10003[-2079124739 ^ -2079124739] = var8;
                           throw new CommandError(var10002, var10003);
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

   private static void _native_api_166(int var0, ExecuteContext var1, ArgumentMap var2) {
      switch ((9257 * 9258 & 1) != 0 ? -1135307978 : -24939387) {
         case -1135307978:
            throw null;
         case -24939387:
            String var3 = (String)_jvm_bridge_562(
               var2,
               new String(new char[]{(char)('遍' ^ '逤'), (char)(22959 ^ 23003), (char)('헛' ^ '햾'), (char)(25596 ^ 25489)}),
               new String(
                  new char[]{
                     (char)('ꤔ' ^ 'ꥁ'),
                     (char)(16312 ^ 16331),
                     (char)(6375 ^ 6274),
                     (char)('뵓' ^ '뵩'),
                     (char)(22828 ^ 22796),
                     (char)(5803 ^ 5872),
                     (char)(14786 ^ 14766),
                     (char)(19642 ^ 19675),
                     (char)('피' ^ '핅'),
                     (char)('쉍' ^ '숨'),
                     (char)(20872 ^ 20986),
                     (char)('饖' ^ '餋'),
                     (char)('\ue616' ^ '\ue636'),
                     (char)('\ue44c' ^ '\ue470'),
                     (char)('\uefe9' ^ '\uef85'),
                     (char)('貒' ^ '賳'),
                     (char)(13911 ^ 13870),
                     (char)('뙚' ^ '똿'),
                     (char)('谓' ^ '象'),
                     (char)(16418 ^ 16412),
                     (char)('륨' ^ '륈'),
                     (char)('겟' ^ '곬'),
                     (char)('\ua7cd' ^ 'Ꞩ'),
                     (char)(32581 ^ 32561),
                     (char)('꒜' ^ '꒼'),
                     (char)('鐉' ^ '鐵'),
                     (char)(5227 ^ 5122),
                     (char)('鏯' ^ '鎛'),
                     (char)('ꞣ' ^ 'Ᶎ'),
                     (char)('퀷' ^ '큚'),
                     (char)(18580 ^ 18602),
                     (char)(25493 ^ 25525),
                     (char)('싅' ^ '싹'),
                     (char)('还' ^ '辫'),
                     (char)('곔' ^ '겸'),
                     (char)('꒮' ^ '꓁'),
                     (char)('ꂺ' ^ 'ꃎ'),
                     (char)(10420 ^ 10439),
                     (char)(16998 ^ 16984)
                  }
               )
            );
            int[] var4 = (int[])_jvm_bridge_563(var2, _str_db5551(114, 354711462), _str_db5551(119, -362895575));
            SlotContent[] var5 = _jvm_bridge_564(var1.menu.layers(), var0);

            SlotContent var6 = switch (_str_db5551(120, 1268239573).equals(var3) ? 1420213273 : 1755398808) {
               case 1420213273 -> {
                  yield var1.item;
                  switch (-1991503259) {
                     case -1991503259:
                     default:
                        throw null;
                  }
               }
               case 1755398808 -> {
                  SlotFactory var7 = var1.menu.resolveSlotBuilder(var3, var1.menu);
                  switch (var7 != null ? 312169965 : 2016683047) {
                     case 312169965:
                        yield var1.menu.buildSlotContent(var3, var7, SlotBuildReason.COMMAND);
                        switch (-520934935) {
                           case -520934935:
                           default:
                              throw null;
                        }
                     case 2016683047:
                        yield _jvm_bridge_565(var3);
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            };
            int[] var11 = var4;
            int var8 = var4.length;
            int var9 = -18185073 + 18185073;

            while (true) {
               switch (var9 < var8 ? 2140364090 : 1778397457) {
                  case 1778397457:
                     return;
                  case 2140364090:
                     int var10 = var11[var9];
                     switch (var10 >= 0 ? 420131476 : 1049483175) {
                        case 420131476:
                           switch (var10 >= var5.length ? 631261586 : -1569258604) {
                              case -1569258604:
                                 var5[var10] = var6;
                                 var9++;
                                 switch (-352318458) {
                                    case -352318458:
                                       continue;
                                    default:
                                       throw null;
                                 }
                              case 631261586:
                                 break;
                              default:
                                 throw null;
                           }
                        case 1049483175:
                           String var10002 = _str_db5551(118, -1945712490);
                           Object[] var10003 = new Object[-78415436 + 78415437];
                           var10003[-102259250 + 102259250] = var10;
                           throw new CommandError(var10002, var10003);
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

   private static void _native_api_167(int var0, ExecuteContext var1, ArgumentMap var2) {
      switch ((5034 * 5035 & 1) != 0 ? 99309230 : 170330520) {
         case 99309230:
            throw null;
         case 170330520:
            int var3 = (Integer)_jvm_bridge_566(
               var2,
               new String(
                  new char[]{
                     (char)(5964 ^ 5920), (char)('\ue656' ^ '\ue637'), (char)(31495 ^ 31614), (char)('藥' ^ '薀'), (char)('\uea67' ^ '\uea15'), (char)('벻' ^ '벉')
                  }
               ),
               _str_db5551(121, -1448095551)
            );
            int[] var4 = (int[])_jvm_bridge_567(
               var2,
               new String(new char[]{(char)(14527 ^ 14553), (char)(10100 ^ 9990), (char)('꩟' ^ 'ꨰ'), (char)('\udcb6' ^ '\udcdb')}),
               _str_db5551(121, -1448095551)
            );
            int[] var5 = (int[])_jvm_bridge_568(var2, new String(new char[]{(char)(32033 ^ 32085), (char)('뛙' ^ '뚶')}), _str_db5551(121, -1448095551));
            SlotContent[] var6 = _jvm_bridge_569(var1.menu.layers(), var0);
            SlotContent[] var7 = _jvm_bridge_570(var1.menu.layers(), var3);
            int var8 = -37962194 + 37962194;

            while (true) {
               switch (var8 < var4.length ? -768906906 : 1802598943) {
                  case -768906906:
                     int var9 = var4[var8];
                     int var10 = var5[var8];
                     switch (var9 >= 0 ? -434685141 : -65727832) {
                        case -434685141:
                           switch (var9 < var6.length ? -1442847870 : 1064521851) {
                              case -1442847870:
                                 switch (var10 >= 0 ? 1228808236 : 2057258496) {
                                    case 1228808236:
                                       switch (var10 >= var7.length ? -1457903734 : 1855359812) {
                                          case -1457903734:
                                             break;
                                          case 1855359812:
                                             var7[var10] = var6[var9];
                                             var8++;
                                             switch (2049613009) {
                                                case 2049613009:
                                                   continue;
                                                default:
                                                   throw null;
                                             }
                                          default:
                                             throw null;
                                       }
                                    case 2057258496:
                                       break;
                                    default:
                                       throw null;
                                 }
                              case 1064521851:
                                 break;
                              default:
                                 throw null;
                           }
                        case -65727832:
                           throw new CommandError(
                              new String(
                                 new char[]{
                                    (char)('찴' ^ '젬'),
                                    (char)('鏍' ^ '韰'),
                                    (char)('쎦' ^ '잒'),
                                    (char)('퐮' ^ '퀛'),
                                    (char)(32158 ^ 31140),
                                    (char)('땷' ^ '넶'),
                                    (char)('\udf5c' ^ '\udb17'),
                                    (char)(26706 ^ 26738),
                                    (char)(14464 ^ 14503),
                                    (char)('ꏂ' ^ 'ꎤ'),
                                    (char)(4497 ^ 4579),
                                    (char)(5536 ^ 5583),
                                    (char)(14665 ^ 14628),
                                    (char)('论' ^ '讝'),
                                    (char)(26880 ^ 26912),
                                    (char)('躷' ^ '誏'),
                                    (char)('뵗' ^ '륬'),
                                    (char)('ꇑ' ^ 'ꗩ'),
                                    (char)('ꆱ' ^ 'ꆑ'),
                                    (char)(22060 ^ 22027),
                                    (char)('\ue245' ^ '\ue231'),
                                    (char)('\ue119' ^ '\ue176'),
                                    (char)('醵' ^ '醒'),
                                    (char)(25362 ^ 25394),
                                    (char)('쨘' ^ '츪'),
                                    (char)('쬽' ^ '콶'),
                                    (char)(14356 ^ 15441),
                                    (char)('븅' ^ '먻'),
                                    (char)(24998 ^ 26002),
                                    (char)('蟿' ^ '莰'),
                                    (char)(10837 ^ 11799),
                                    (char)('쿯' ^ '쿏'),
                                    (char)(29326 ^ 30393),
                                    (char)(10017 ^ 8977),
                                    (char)('맂' ^ '맢'),
                                    (char)('ꗅ' ^ 'ꇺ'),
                                    (char)(8852 ^ 9940),
                                    (char)('\uef13' ^ '\ueb26'),
                                    (char)(20905 ^ 21917),
                                    (char)(28874 ^ 29951),
                                    (char)(16174 ^ 15125),
                                    (char)('ꏈ' ^ 'ꞃ'),
                                    (char)(27844 ^ 27876),
                                    (char)('플' ^ '터'),
                                    (char)(24473 ^ 23468),
                                    (char)('벰' ^ '뢍'),
                                    (char)('쥃' ^ '촍'),
                                    (char)('\ue126' ^ '\ue108')
                                 }
                              )
                           );
                        default:
                           throw null;
                     }
                  case 1802598943:
                     return;
                  default:
                     throw null;
               }
            }
         default:
            throw null;
      }
   }

   private static void _native_api_168(int var0, ExecuteContext var1, ArgumentMap var2) {
      switch ((1976 * 1977 & 1) != 0 ? -1084510070 : 1037788065) {
         case -1084510070:
            throw null;
         case 1037788065:
            int var3 = (Integer)_jvm_bridge_571(
               var2,
               new String(
                  new char[]{(char)(16344 ^ 16308), (char)('죨' ^ '좉'), (char)(27463 ^ 27454), (char)('캻' ^ '컞'), (char)(5527 ^ 5605), (char)(13578 ^ 13624)}
               ),
               _str_db5551(122, 132666049)
            );
            int[] var4 = (int[])_jvm_bridge_572(
               var2,
               new String(new char[]{(char)(15112 ^ 15214), (char)(10291 ^ 10305), (char)(25723 ^ 25620), (char)('릈' ^ '맥')}),
               _str_db5551(122, 132666049)
            );
            int[] var5 = (int[])_jvm_bridge_573(var2, new String(new char[]{(char)('ꗋ' ^ 'ꖿ'), (char)('렔' ^ '롻')}), _str_db5551(122, 132666049));
            SlotContent[] var6 = _jvm_bridge_574(var1.menu.layers(), var0);
            SlotContent[] var7 = _jvm_bridge_575(var1.menu.layers(), var3);
            int var8 = -268417452 + 268417452;

            while (true) {
               switch (var8 < var4.length ? -1722249967 : -1532421760) {
                  case -1722249967:
                     int var9 = var4[var8];
                     int var10 = var5[var8];
                     switch (var9 >= 0 ? 1700627086 : -1247133474) {
                        case 1700627086:
                           switch (var9 < var6.length ? -27015622 : -21779003) {
                              case -27015622:
                                 switch (var10 >= 0 ? -1793210514 : -549105833) {
                                    case -1793210514:
                                       switch (var10 >= var7.length ? 862637994 : 8511635) {
                                          case 8511635:
                                             var7[var10] = var6[var9];
                                             var6[var9] = null;
                                             var8++;
                                             switch (-1857970023) {
                                                case -1857970023:
                                                   continue;
                                                default:
                                                   throw null;
                                             }
                                          case 862637994:
                                             break;
                                          default:
                                             throw null;
                                       }
                                    case -549105833:
                                       break;
                                    default:
                                       throw null;
                                 }
                              case -21779003:
                                 break;
                              default:
                                 throw null;
                           }
                        case -1247133474:
                           throw new IndexOutOfBoundsException(
                              new String(
                                 new char[]{
                                    (char)(22348 ^ 21332),
                                    (char)('ꝳ' ^ 'ꍎ'),
                                    (char)(6901 ^ 7873),
                                    (char)(17457 ^ 16388),
                                    (char)(14144 ^ 13178),
                                    (char)('隞' ^ '鋟'),
                                    (char)(22284 ^ 21319),
                                    (char)('\ue79c' ^ '\ue7bc'),
                                    (char)('ꜯ' ^ '꜈'),
                                    (char)('諿' ^ '誙'),
                                    (char)('찤' ^ '챖'),
                                    (char)(13562 ^ 13461),
                                    (char)('릩' ^ '맄'),
                                    (char)(25371 ^ 25404),
                                    (char)(6270 ^ 6238),
                                    (char)('\udbbe' ^ '\udf86'),
                                    (char)(25956 ^ 24927),
                                    (char)('詟' ^ '蹧'),
                                    (char)(16581 ^ 16613),
                                    (char)(17304 ^ 17343),
                                    (char)('\ue087' ^ '\ue0f3'),
                                    (char)(31725 ^ 31618),
                                    (char)('骸' ^ '骟'),
                                    (char)('鄍' ^ '鄭'),
                                    (char)(22347 ^ 21369),
                                    (char)('긚' ^ '꩑'),
                                    (char)(15651 ^ 14694),
                                    (char)(18990 ^ 19984),
                                    (char)(19896 ^ 18828),
                                    (char)(23680 ^ 22735),
                                    (char)(9348 ^ 8390),
                                    (char)('髝' ^ '髽'),
                                    (char)(31052 ^ 32123),
                                    (char)('\ue4cb' ^ '\ue0fb'),
                                    (char)('鿌' ^ '鿬'),
                                    (char)(31889 ^ 30894),
                                    (char)(29367 ^ 30455),
                                    (char)('\udbf2' ^ '\udfc7'),
                                    (char)('膁' ^ '薵'),
                                    (char)('\ueebd' ^ '\uea88'),
                                    (char)('ꚥ' ^ 'ꊞ'),
                                    (char)(4801 ^ 5770),
                                    (char)('蘇' ^ '蘧'),
                                    (char)('겖' ^ 'ꢪ'),
                                    (char)(10537 ^ 11548),
                                    (char)('꤃' ^ '괾'),
                                    (char)('ꌬ' ^ 'Ꝣ'),
                                    (char)('훮' ^ '훀')
                                 }
                              )
                           );
                        default:
                           throw null;
                     }
                  case -1532421760:
                     return;
                  default:
                     throw null;
               }
            }
         default:
            throw null;
      }
   }

   private static void _native_api_169(ExecuteContext var0, ArgumentMap var1) {
      switch ((363 * 364 & 1) != 0 ? -42961437 : -898287331) {
         case -898287331:
            int var2 = (Integer)_jvm_bridge_576(
               var1,
               new String(new char[]{(char)('꣄' ^ 'ꢷ'), (char)('꼓' ^ '꽿'), (char)('蹍' ^ '踢'), (char)(23420 ^ 23304)}),
               new String(
                  new char[]{
                     (char)(31541 ^ 31552),
                     (char)(11418 ^ 11497),
                     (char)(19124 ^ 19153),
                     (char)(12468 ^ 12430),
                     (char)(21286 ^ 21254),
                     (char)('뫢' ^ '몹'),
                     (char)(9437 ^ 9390),
                     (char)(31433 ^ 31392),
                     (char)(26411 ^ 26438),
                     (char)(27516 ^ 27401),
                     (char)(19713 ^ 19821),
                     (char)('ꎲ' ^ 'ꏓ'),
                     (char)(12875 ^ 12863),
                     (char)('腜' ^ '脹'),
                     (char)('\ue1ff' ^ '\ue1a2'),
                     (char)('ꄉ' ^ 'ꄩ'),
                     (char)(9570 ^ 9473),
                     (char)(28893 ^ 28849),
                     (char)('貒' ^ '賻'),
                     (char)('쁄' ^ '쀧'),
                     (char)('鹜' ^ '鸷'),
                     (char)(18688 ^ 18720),
                     (char)(15616 ^ 15676),
                     (char)('\ue416' ^ '\ue465'),
                     (char)('턒' ^ '텾'),
                     (char)('鋇' ^ '銨'),
                     (char)('\ue684' ^ '\ue6f0'),
                     (char)(5935 ^ 5905)
                  }
               )
            );
            SlotContent var3 = var0.menu.findItemInSlot(var2);
            switch (var3 == null ? 874490058 : 1980276816) {
               case 874490058:
                  String var10002 = new String(
                     new char[]{
                        (char)('虜' ^ '蘴'),
                        (char)(9225 ^ 9320),
                        (char)('쐀' ^ '쑳'),
                        (char)('薕' ^ '薵'),
                        (char)('못' ^ '뫕'),
                        (char)('\ud86c' ^ '\ud803'),
                        (char)('ꐣ' ^ 'ꐃ'),
                        (char)('葜' ^ '萵'),
                        (char)('麜' ^ '黨'),
                        (char)(29630 ^ 29659),
                        (char)('힝' ^ 'ퟰ'),
                        (char)('顡' ^ '顁'),
                        (char)(20160 ^ 20137),
                        (char)(27037 ^ 27123),
                        (char)(25602 ^ 25634),
                        (char)('\ue591' ^ '\ue5e2'),
                        (char)('\ue678' ^ '\ue614'),
                        (char)(21734 ^ 21641),
                        (char)('볠' ^ '범'),
                        (char)(15944 ^ 15976),
                        (char)(10847 ^ 10788),
                        (char)('엇' ^ '얺')
                     }
                  );
                  Object[] var10003 = new Object[793203083 ^ 793203082];
                  var10003[354073990 ^ 354073990] = var2;
                  throw new CommandError(var10002, var10003);
               case 1980276816:
                  var3.doClick(var0.menu, var0.menu.viewer(), MenuClickType.ANY_CLICK);
                  return;
               default:
                  throw null;
            }
         case -42961437:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_170(ExecuteContext var0, ArgumentMap var1) {
      switch ((8212 * 8213 & 1) != 0 ? 2136073084 : 1489168235) {
         case 1489168235:
            Menu var2 = var0.menu.previousMenu();
            Objects.requireNonNull(
               var2,
               new String(
                  new char[]{
                     (char)(14196 ^ 14108),
                     (char)('踪' ^ '蹋'),
                     (char)(17873 ^ 17826),
                     (char)(9218 ^ 9250),
                     (char)('슢' ^ '싌'),
                     (char)('賍' ^ '貢'),
                     (char)('퉪' ^ '퉊'),
                     (char)(9032 ^ 9004),
                     (char)('괹' ^ '굖'),
                     (char)(9478 ^ 9585),
                     (char)('\ue05c' ^ '\ue032'),
                     (char)(9042 ^ 9074),
                     (char)('읬' ^ '윁'),
                     (char)(25871 ^ 25962),
                     (char)(28040 ^ 28134),
                     (char)('쐙' ^ '쑬'),
                     (char)('깚' ^ '깻')
                  }
               )
            );
            _jvm_bridge_577(var0.menu.resolvers(), var2.resolvers());
            return;
         case 2136073084:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_171(ExecuteContext var0, ArgumentMap var1) {
      switch ((8658 * 8659 & 1) != 0 ? -1236332457 : 1883893812) {
         case -1236332457:
            throw null;
         case 1883893812:
            Menu var2 = var0.menu.previousMenu();
            var0.menu = Objects.requireNonNull(
               var2,
               new String(
                  new char[]{
                     (char)(8455 ^ 8559),
                     (char)(10648 ^ 10745),
                     (char)('\udb6b' ^ '\udb18'),
                     (char)(29855 ^ 29887),
                     (char)(24499 ^ 24541),
                     (char)(26842 ^ 26805),
                     (char)('鐨' ^ '鐈'),
                     (char)(17466 ^ 17502),
                     (char)('썆' ^ '쌩'),
                     (char)('킜' ^ '탫'),
                     (char)(9097 ^ 9191),
                     (char)(15559 ^ 15591),
                     (char)('\ud994' ^ '\ud9f9'),
                     (char)(23357 ^ 23384),
                     (char)(7803 ^ 7701),
                     (char)('붓' ^ '뷦'),
                     (char)(7634 ^ 7667)
                  }
               )
            );
            return;
         default:
            throw null;
      }
   }

   private static void _native_api_172(ExecuteContext var0, ArgumentMap var1) {
      switch ((1494 * 1495 & 1) != 0 ? -106441554 : 1907328345) {
         case -106441554:
            throw null;
         case 1907328345:
            Menu var2 = var0.menu.upperMenu();
            var0.menu = Objects.requireNonNull(
               var2,
               new String(
                  new char[]{
                     (char)('쥖' ^ '줾'),
                     (char)('꿲' ^ '꾓'),
                     (char)('솊' ^ '쇹'),
                     (char)('讫' ^ '讋'),
                     (char)('ꁕ' ^ 'ꀻ'),
                     (char)(14614 ^ 14713),
                     (char)('\ue641' ^ '\ue661'),
                     (char)(13776 ^ 13733),
                     (char)('饜' ^ '餬'),
                     (char)('웳' ^ '웓'),
                     (char)(32216 ^ 32181),
                     (char)(30813 ^ 30776),
                     (char)(24260 ^ 24234),
                     (char)('鱻' ^ '鰎'),
                     (char)(16824 ^ 16793)
                  }
               )
            );
            return;
         default:
            throw null;
      }
   }

   private static void _native_api_173(ExecuteContext var0, ArgumentMap var1) {
      switch ((7740 * 7741 & 1) != 0 ? -541476868 : -545342431) {
         case -545342431:
            String var2 = (String)_jvm_bridge_578(
               var1,
               new String(new char[]{(char)(6648 ^ 6540), (char)(6897 ^ 6808), (char)(9134 ^ 9178), (char)(27911 ^ 28011), (char)(32034 ^ 32071)}),
               new String(
                  new char[]{
                     (char)('쉲' ^ '숧'),
                     (char)('铘' ^ '钫'),
                     (char)('\udc4f' ^ '\udc2a'),
                     (char)('ꂬ' ^ 'ꂖ'),
                     (char)('눶' ^ '눖'),
                     (char)('ꉙ' ^ 'ꈂ'),
                     (char)(15346 ^ 15233),
                     (char)('諵' ^ '誐'),
                     (char)('븍' ^ '빹'),
                     (char)('쟌' ^ '잓'),
                     (char)('칗' ^ '츣'),
                     (char)('\ue32d' ^ '\ue344'),
                     (char)(24071 ^ 24179),
                     (char)('턑' ^ '텽'),
                     (char)(29867 ^ 29902),
                     (char)(17816 ^ 17861),
                     (char)(21214 ^ 21246),
                     (char)('\ue19c' ^ '\ue1a0'),
                     (char)('蚆' ^ '蛲'),
                     (char)('軡' ^ '躈'),
                     (char)('뼌' ^ '뽸'),
                     (char)(31258 ^ 31350),
                     (char)('蝅' ^ '蜠'),
                     (char)(23497 ^ 23543)
                  }
               )
            );
            var0.menu.setTitle(var2);
            return;
         case -541476868:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_174(ExecuteContext var0, ArgumentMap var1) {
      switch ((7235 * 7236 & 1) != 0 ? -1533914038 : 679666113) {
         case -1533914038:
            throw null;
         case 679666113:
            int[] var2 = (int[])_jvm_bridge_579(
               var1,
               new String(new char[]{(char)('\ude48' ^ '\ude3b'), (char)(7294 ^ 7180), (char)('뜌' ^ '띯')}),
               new String(
                  new char[]{
                     (char)('\uaac8' ^ 'ꪝ'),
                     (char)('鎦' ^ '鏕'),
                     (char)('鼴' ^ '齑'),
                     (char)(4883 ^ 4905),
                     (char)(27818 ^ 27786),
                     (char)('ꡬ' ^ '꠷'),
                     (char)('쪏' ^ '쫫'),
                     (char)(31535 ^ 31558),
                     (char)(16167 ^ 16194),
                     (char)('\ue1e8' ^ '\ue1b7'),
                     (char)(6902 ^ 6789),
                     (char)('阁' ^ '陭'),
                     (char)('ꩢ' ^ 'ꨍ'),
                     (char)(20386 ^ 20438),
                     (char)('곢' ^ '겑'),
                     (char)(7174 ^ 7259),
                     (char)('躵' ^ '躕'),
                     (char)(4351 ^ 4291),
                     (char)(18615 ^ 18628),
                     (char)('겏' ^ '곣'),
                     (char)(7826 ^ 7933),
                     (char)(29446 ^ 29554),
                     (char)('훒' ^ '횡'),
                     (char)(18362 ^ 18308)
                  }
               )
            );
            int[] var3 = var2;
            int var4 = var2.length;
            int var5 = -2013398789 ^ -2013398789;

            while (true) {
               switch (var5 < var4 ? -102551874 : 1586544051) {
                  case -102551874:
                     int var6 = var3[var5];
                     SlotContent var7 = var0.menu.findItemInSlot(var6);
                     switch (var7 != null ? 1742365649 : -1894394288) {
                        case -1894394288:
                           break;
                        case 1742365649:
                           var7.markRemoved();
                           break;
                        default:
                           throw null;
                     }

                     var5++;
                     switch (-546938882) {
                        case -546938882:
                           continue;
                        default:
                           throw null;
                     }
                  case 1586544051:
                     return;
                  default:
                     throw null;
               }
            }
         default:
            throw null;
      }
   }

   private static void _native_api_175(ExecuteContext var0, ArgumentMap var1) {
      switch ((2860 * 2861 & 1) != 0 ? -2062534698 : 591753602) {
         case -2062534698:
            throw null;
         case 591753602:
            int[] var2 = (int[])_jvm_bridge_580(
               var1,
               new String(new char[]{(char)(17426 ^ 17505), (char)('\udc06' ^ '\udc74'), (char)(19440 ^ 19347)}),
               new String(
                  new char[]{
                     (char)('閜' ^ '闉'),
                     (char)(20737 ^ 20850),
                     (char)('릚' ^ '맿'),
                     (char)('뱢' ^ '뱘'),
                     (char)('聺' ^ '聚'),
                     (char)('蟒' ^ '螉'),
                     (char)(30548 ^ 30497),
                     (char)(22100 ^ 22052),
                     (char)('뀕' ^ '끱'),
                     (char)(19482 ^ 19579),
                     (char)('뵡' ^ '봕'),
                     (char)('뼉' ^ '뽬'),
                     (char)(18641 ^ 18574),
                     (char)('꾯' ^ '꿜'),
                     (char)('낤' ^ '냈'),
                     (char)(25298 ^ 25277),
                     (char)(30080 ^ 30196),
                     (char)('쫨' ^ '쪛'),
                     (char)(23346 ^ 23407),
                     (char)('뻵' ^ '뻕'),
                     (char)(9571 ^ 9567),
                     (char)(6910 ^ 6797),
                     (char)(27762 ^ 27678),
                     (char)(25785 ^ 25814),
                     (char)('\udc68' ^ '\udc1c'),
                     (char)(27933 ^ 28014),
                     (char)('\ueff7' ^ '\uefc9')
                  }
               )
            );
            int[] var3 = var2;
            int var4 = var2.length;
            int var5 = 1592118761 ^ 1592118761;

            while (true) {
               switch (var5 < var4 ? 525346583 : 1393157553) {
                  case 525346583:
                     int var6 = var3[var5];
                     SlotContent var7 = var0.menu.findItemInSlot(var6);
                     switch (var7 != null ? -2138685198 : 1433182049) {
                        case -2138685198:
                           var7.setDirty(((494862912 ^ 494862913) != 0));
                        case 1433182049:
                           break;
                        default:
                           throw null;
                     }

                     var5++;
                     switch (-1255668375) {
                        case -1255668375:
                           continue;
                        default:
                           throw null;
                     }
                  case 1393157553:
                     return;
                  default:
                     throw null;
               }
            }
         default:
            throw null;
      }
   }

   private static void _native_api_176(ExecuteContext var0, ArgumentMap var1) {
      switch ((4341 * 4342 & 1) != 0 ? 2105095448 : 1134351835) {
         case 1134351835:
            int[] var2 = (int[])_jvm_bridge_581(
               var1,
               new String(new char[]{(char)(22620 ^ 22575), (char)('賬' ^ '貞'), (char)('躂' ^ '軡')}),
               new String(
                  new char[]{
                     (char)('芆' ^ '苓'),
                     (char)(26881 ^ 26994),
                     (char)('\ueaac' ^ '\ueac9'),
                     (char)('鏲' ^ '鏈'),
                     (char)(32208 ^ 32240),
                     (char)(4909 ^ 4982),
                     (char)('낎' ^ '냼'),
                     (char)('顼' ^ '頙'),
                     (char)('뇨' ^ '놊'),
                     (char)(12393 ^ 12316),
                     (char)(27247 ^ 27142),
                     (char)('ꙫ' ^ 'ꘇ'),
                     (char)('莽' ^ '菙'),
                     (char)(8809 ^ 8758),
                     (char)(4296 ^ 4283),
                     (char)(4324 ^ 4232),
                     (char)(4981 ^ 4890),
                     (char)('鷶' ^ '鶂'),
                     (char)(22447 ^ 22492),
                     (char)(27293 ^ 27328),
                     (char)('ퟒ' ^ 'ퟲ'),
                     (char)(7586 ^ 7582),
                     (char)(27435 ^ 27480),
                     (char)(25297 ^ 25277),
                     (char)(16133 ^ 16234),
                     (char)('\uda7e' ^ '\uda0a'),
                     (char)(31818 ^ 31801),
                     (char)(31920 ^ 31886)
                  }
               )
            );
            var0.menu.rebuildItemsInSlots(var2);
            return;
         case 2105095448:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_177(ExecuteContext var0, ArgumentMap var1) {
      switch ((2080 * 2081 & 1) != 0 ? 1327693943 : 1795515739) {
         case 1327693943:
            throw null;
         case 1795515739:
            Double var2 = ((Number)_jvm_bridge_582(
                  var1,
                  new String(new char[]{(char)(17046 ^ 17141), (char)('\ue321' ^ '\ue34e'), (char)(13247 ^ 13258), (char)(15373 ^ 15459), (char)(4310 ^ 4258)}),
                  new String(
                     new char[]{
                        (char)(31456 ^ 31413),
                        (char)('퓕' ^ '풦'),
                        (char)(23227 ^ 23262),
                        (char)('죫' ^ '죑'),
                        (char)(5303 ^ 5271),
                        (char)('\ud978' ^ '\ud923'),
                        (char)(28889 ^ 28845),
                        (char)(4147 ^ 4178),
                        (char)(13564 ^ 13463),
                        (char)(23662 ^ 23563),
                        (char)(17774 ^ 17667),
                        (char)('\ued08' ^ '\ued67'),
                        (char)('끏' ^ '뀡'),
                        (char)('艄' ^ '舡'),
                        (char)('赤' ^ '贝'),
                        (char)(17771 ^ 17718),
                        (char)('\ud89e' ^ '\ud8be'),
                        (char)('캜' ^ '캠'),
                        (char)('몍' ^ '뫮'),
                        (char)('랃' ^ '러'),
                        (char)(30351 ^ 30458),
                        (char)(18132 ^ 18106),
                        (char)('ꦢ' ^ '꧖'),
                        (char)('쵺' ^ '쵄')
                     }
                  )
               ))
               .doubleValue();
            switch (!_jvm_bridge_584(_jvm_bridge_583()) ? 111252942 : -846584399) {
               case -846584399:
                  _jvm_bridge_586(_jvm_bridge_585(), var0.menu.viewer(), var2);
                  return;
               case 111252942:
                  throw new CommandError(
                     new String(
                        new char[]{
                           (char)(22843 ^ 22910),
                           (char)('븄' ^ '빧'),
                           (char)(21025 ^ 21070),
                           (char)(11744 ^ 11662),
                           (char)('邵' ^ '郚'),
                           (char)(27699 ^ 27742),
                           (char)(23758 ^ 23735),
                           (char)(23608 ^ 23576),
                           (char)(7744 ^ 7726),
                           (char)('ꐊ' ^ 'ꑥ'),
                           (char)(28437 ^ 28513),
                           (char)('錛' ^ '錻'),
                           (char)(20469 ^ 20369),
                           (char)(5355 ^ 5262),
                           (char)('볡' ^ '벇'),
                           (char)(23023 ^ 22918),
                           (char)('蕖' ^ '蔸'),
                           (char)('\ue465' ^ '\ue400'),
                           (char)(13948 ^ 13848)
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

   private static void _native_api_178(ExecuteContext var0, ArgumentMap var1) {
      switch ((8469 * 8470 & 1) != 0 ? -1943069953 : 629562624) {
         case -1943069953:
            throw null;
         case 629562624:
            Double var2 = ((Number)_jvm_bridge_587(
                  var1,
                  new String(
                     new char[]{(char)('\ue4da' ^ '\ue4b9'), (char)('퐮' ^ '푁'), (char)(18528 ^ 18453), (char)(26933 ^ 26971), (char)('\ueff9' ^ '\uef8d')}
                  ),
                  new String(
                     new char[]{
                        (char)(7259 ^ 7182),
                        (char)(19322 ^ 19209),
                        (char)(23948 ^ 24041),
                        (char)(14204 ^ 14150),
                        (char)(10485 ^ 10453),
                        (char)('髣' ^ '骸'),
                        (char)('ꢖ' ^ '꣱'),
                        (char)('遰' ^ '這'),
                        (char)(32561 ^ 32583),
                        (char)('闽' ^ '閘'),
                        (char)('ꩾ' ^ 'ꨓ'),
                        (char)('첶' ^ '쳙'),
                        (char)('銢' ^ '鋌'),
                        (char)(9055 ^ 9018),
                        (char)(11300 ^ 11357),
                        (char)('풇' ^ '퓚'),
                        (char)('껒' ^ '껲'),
                        (char)('햖' ^ '햪'),
                        (char)('豄' ^ '谧'),
                        (char)(20582 ^ 20489),
                        (char)(7949 ^ 8056),
                        (char)('ꓤ' ^ 'ꒊ'),
                        (char)(16443 ^ 16463),
                        (char)(31310 ^ 31344)
                     }
                  )
               ))
               .doubleValue();
            switch (!_jvm_bridge_589(_jvm_bridge_588()) ? -329561191 : 1878666859) {
               case -329561191:
                  throw new CommandError(
                     new String(
                        new char[]{
                           (char)('ꋪ' ^ 'ꊯ'),
                           (char)(12162 ^ 12257),
                           (char)(24533 ^ 24506),
                           (char)(4567 ^ 4537),
                           (char)('듉' ^ '뒦'),
                           (char)('鼷' ^ '齚'),
                           (char)('鳙' ^ '鲠'),
                           (char)('\uec7b' ^ '\uec5b'),
                           (char)('꺵' ^ '껛'),
                           (char)('돳' ^ '뎜'),
                           (char)('쌘' ^ '썬'),
                           (char)('\udc1d' ^ '\udc3d'),
                           (char)(17885 ^ 17849),
                           (char)(18797 ^ 18696),
                           (char)(30272 ^ 30246),
                           (char)(21400 ^ 21489),
                           (char)(21290 ^ 21316),
                           (char)('돉' ^ '뎬'),
                           (char)('펐' ^ '폴')
                        }
                     )
                  );
               case 1878666859:
                  _jvm_bridge_591(_jvm_bridge_590(), var0.menu.viewer(), var2);
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static void _native_api_179(ExecuteContext var0, ArgumentMap var1) {
      switch ((7726 * 7727 & 1) != 0 ? 425289845 : -1383865820) {
         case -1383865820:
            String var2 = (String)_jvm_bridge_592(
               var1,
               new String(
                  new char[]{
                     (char)('\ue3ed' ^ '\ue38c'),
                     (char)('뢐' ^ '룾'),
                     (char)('쌪' ^ '썃'),
                     (char)(27546 ^ 27639),
                     (char)('\udbf5' ^ '\udb94'),
                     (char)('陭' ^ '阙'),
                     (char)(9122 ^ 9163),
                     (char)('\uee0e' ^ '\uee61'),
                     (char)('똫' ^ '뙅')
                  }
               ),
               new String(
                  new char[]{
                     (char)('켍' ^ '콘'),
                     (char)('\uec66' ^ '\uec15'),
                     (char)(20711 ^ 20610),
                     (char)('芩' ^ '芓'),
                     (char)('꧷' ^ '꧗'),
                     (char)('궝' ^ '귭'),
                     (char)(30963 ^ 30879),
                     (char)('荟' ^ '茾'),
                     (char)(6433 ^ 6488),
                     (char)(12673 ^ 12716),
                     (char)(23564 ^ 23661),
                     (char)(20967 ^ 20873),
                     (char)(14822 ^ 14735),
                     (char)(9887 ^ 9970),
                     (char)('虑' ^ '蘰'),
                     (char)('뾒' ^ '뿦'),
                     (char)(19950 ^ 19847),
                     (char)(26716 ^ 26675),
                     (char)('耐' ^ '聾'),
                     (char)(22026 ^ 22064),
                     (char)('ꇊ' ^ 'ꇪ'),
                     (char)('ꩋ' ^ '꩷'),
                     (char)(18537 ^ 18439),
                     (char)('혇' ^ '홦'),
                     (char)('ꋁ' ^ 'ꊬ'),
                     (char)(19807 ^ 19770),
                     (char)(7172 ^ 7226)
                  }
               )
            );
            Animator.AnimatorContext var3 = (Animator.AnimatorContext)_jvm_bridge_593(var0.menu.config()).get(var2);
            switch (var3 != null ? -992149086 : -907115045) {
               case -992149086:
                  var0.menu.setAnimator(_jvm_bridge_594(var3));
               case -907115045:
                  return;
               default:
                  throw null;
            }
         case 425289845:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_180(ExecuteContext var0, ArgumentMap var1) {
      switch ((8053 * 8054 & 1) != 0 ? 1484877401 : 785450484) {
         case 785450484:
            String var2 = (String)_jvm_bridge_595(
               var1,
               new String(
                  new char[]{
                     (char)(22835 ^ 22866),
                     (char)('鯒' ^ '鮼'),
                     (char)(20152 ^ 20177),
                     (char)(5615 ^ 5506),
                     (char)(24436 ^ 24341),
                     (char)(4426 ^ 4414),
                     (char)(25473 ^ 25576),
                     (char)(13018 ^ 12981),
                     (char)(20119 ^ 20217)
                  }
               ),
               new String(
                  new char[]{
                     (char)(20147 ^ 20198),
                     (char)('뼶' ^ '뽅'),
                     (char)('铊' ^ '钯'),
                     (char)('\ue5a7' ^ '\ue59d'),
                     (char)(7169 ^ 7201),
                     (char)('\ue7b0' ^ '\ue7eb'),
                     (char)(31649 ^ 31698),
                     (char)('\ueaa4' ^ '\ueac1'),
                     (char)(17361 ^ 17317),
                     (char)('럃' ^ '랜'),
                     (char)(26001 ^ 26096),
                     (char)('뷥' ^ '붋'),
                     (char)(6829 ^ 6852),
                     (char)('聦' ^ '耋'),
                     (char)(15850 ^ 15755),
                     (char)('\ue112' ^ '\ue166'),
                     (char)(6670 ^ 6759),
                     (char)(26569 ^ 26534),
                     (char)('蟇' ^ '螩'),
                     (char)('쌔' ^ '썉'),
                     (char)('뛤' ^ '뛄'),
                     (char)('輪' ^ '輖'),
                     (char)(28036 ^ 28133),
                     (char)('\ue53b' ^ '\ue555'),
                     (char)('쳪' ^ '첃'),
                     (char)('諌' ^ '誡'),
                     (char)('銒' ^ '鋳'),
                     (char)(9231 ^ 9339),
                     (char)('\ue093' ^ '\ue0fa'),
                     (char)(19006 ^ 19025),
                     (char)(21195 ^ 21157),
                     (char)(16757 ^ 16715)
                  }
               )
            );
            Animator.AnimatorContext var3 = (Animator.AnimatorContext)_jvm_bridge_596(var0.menu.config()).get(var2);
            switch (var3 == null ? 1748995908 : 2043275045) {
               case 1748995908:
                  String var10002 = _str_db5551(123, 1697715348);
                  Object[] var10003 = new Object[-199078031 + 199078032];
                  var10003[(13355867 ^ -13355867) + ((13355867 & -13355867) << 1)] = var2;
                  throw new CommandError(var10002, var10003);
               case 2043275045:
                  var0.menu.setAnimator(_jvm_bridge_597(var3));
                  return;
               default:
                  throw null;
            }
         case 1484877401:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_181(ExecuteContext var0, ArgumentMap var1) {
      switch ((9398 * 9399 & 1) != 0 ? 1275668317 : 1005365417) {
         case 1005365417:
            String var2 = (String)_jvm_bridge_598(
               var1,
               new String(
                  new char[]{(char)(10601 ^ 10522), (char)(11612 ^ 11577), (char)(28362 ^ 28344), (char)('볫' ^ '벝'), (char)('鬝' ^ '魸'), (char)(10033 ^ 10051)}
               ),
               new String(
                  new char[]{
                     (char)('첆' ^ '쳓'),
                     (char)('\uea63' ^ '\uea10'),
                     (char)(16029 ^ 16120),
                     (char)(27054 ^ 27022),
                     (char)('蠇' ^ '衜'),
                     (char)('ꗨ' ^ 'ꖋ'),
                     (char)('隝' ^ '雲'),
                     (char)('\ue009' ^ '\ue067'),
                     (char)(27127 ^ 27033),
                     (char)(23004 ^ 22969),
                     (char)(12191 ^ 12284),
                     (char)('\ude85' ^ '\udef1'),
                     (char)('豾' ^ '谣'),
                     (char)(21682 ^ 21650),
                     (char)('ꏕ' ^ 'ꏩ'),
                     (char)(9201 ^ 9090),
                     (char)(8920 ^ 8893),
                     (char)('췲' ^ '춀'),
                     (char)(13007 ^ 12985),
                     (char)(20561 ^ 20532),
                     (char)(30021 ^ 30007),
                     (char)(11794 ^ 11820)
                  }
               )
            );
            _jvm_bridge_600(var0.menu.viewer(), var2, _jvm_bridge_599(var0.menu.loader()));
            return;
         case 1275668317:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_182(ExecuteContext var0, ArgumentMap var1) {
      switch ((4466 * 4467 & 1) != 0 ? 1902474174 : 1399556265) {
         case 1399556265:
            var0.menu.flush();
            return;
         case 1902474174:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_183(ExecuteContext var0, ArgumentMap var1) {
      switch ((7291 * 7292 & 1) != 0 ? -1252076965 : -41946435) {
         case -1252076965:
            throw null;
         case -41946435:
            switch (var0.menu.animator() != null ? 962458008 : 1636431895) {
               case 962458008:
                  switch (!_jvm_bridge_601(var0.menu.animator()) ? 1927435421 : 659854275) {
                     case 659854275:
                        break;
                     case 1927435421:
                        _jvm_bridge_603(var0.menu.animator(), _jvm_bridge_602(var0.menu.layers()), var0.menu);
                        break;
                     default:
                        throw null;
                  }
               case 1636431895:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static void _native_api_184(ExecuteContext var0, ArgumentMap var1) {
      switch ((4783 * 4784 & 1) != 0 ? -2076554740 : -1212839929) {
         case -2076554740:
            throw null;
         case -1212839929:
            switch (var0.menu.animator() != null ? -18780323 : -2061057442) {
               case -18780323:
                  _jvm_bridge_605(var0.menu.animator(), _jvm_bridge_604(var0.menu.layers()), var0.menu);
               case -2061057442:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static void _native_api_185(ExecuteContext var0, ArgumentMap var1) {
      switch ((4281 * 4282 & 1) != 0 ? -889938726 : -1561045446) {
         case -1561045446:
            String var2 = (String)_jvm_bridge_606(
               var1,
               new String(new char[]{(char)('鎼' ^ '鏒'), (char)('챆' ^ '찧'), (char)(14103 ^ 14202), (char)('\ue0d6' ^ '\ue0b3')}),
               new String(
                  new char[]{
                     (char)(5345 ^ 5300),
                     (char)(20987 ^ 20872),
                     (char)('\uda20' ^ '\uda45'),
                     (char)('씙' ^ '씹'),
                     (char)(11229 ^ 11142),
                     (char)(10190 ^ 10172),
                     (char)(28434 ^ 28519),
                     (char)('휔' ^ '흺'),
                     (char)(26912 ^ 27005),
                     (char)(8301 ^ 8269),
                     (char)(7984 ^ 7948),
                     (char)(25567 ^ 25521),
                     (char)('\ue4d9' ^ '\ue4b8'),
                     (char)(31100 ^ 30993),
                     (char)('茽' ^ '荘'),
                     (char)('깪' ^ '깔')
                  }
               )
            );
            Commands var3 = _jvm_bridge_608(_jvm_bridge_607(var0.menu.config()), var2);
            switch (var3 == null ? -1706219796 : -504803979) {
               case -1706219796:
                  String var10002 = new String(
                     new char[]{
                        (char)('鋖' ^ '雄'),
                        (char)('\ueacb' ^ '\ueaeb'),
                        (char)('\uee95' ^ '\ueef6'),
                        (char)(13140 ^ 13115),
                        (char)(6453 ^ 6488),
                        (char)('ꋢ' ^ 'ꊏ'),
                        (char)('쥀' ^ '줡'),
                        (char)('鞛' ^ '韵'),
                        (char)('\ue247' ^ '\ue223'),
                        (char)(12350 ^ 12365),
                        (char)(23953 ^ 24014),
                        (char)('훎' ^ '횢'),
                        (char)('\uddd0' ^ '\uddb9'),
                        (char)('\ue538' ^ '\ue54b'),
                        (char)('뢆' ^ '룲'),
                        (char)(6221 ^ 6253),
                        (char)(20903 ^ 21914),
                        (char)('葃' ^ '聶'),
                        (char)('븳' ^ '븓'),
                        (char)('\uaad4' ^ '껫'),
                        (char)(30792 ^ 31752),
                        (char)('낚' ^ '뒯'),
                        (char)(9951 ^ 8939),
                        (char)(30493 ^ 29480),
                        (char)(6789 ^ 7870),
                        (char)('이' ^ '쌥'),
                        (char)(5604 ^ 4569),
                        (char)('\udd1c' ^ '\udd3c'),
                        (char)('\uea8d' ^ '\ueeb0'),
                        (char)(22549 ^ 23589),
                        (char)('萗' ^ '耦'),
                        (char)(28782 ^ 29776),
                        (char)(32276 ^ 31316),
                        (char)(20715 ^ 20683),
                        (char)('뫅' ^ '뻿'),
                        (char)('엍' ^ '쇳'),
                        (char)('퀐' ^ '퐬'),
                        (char)('遭' ^ '鑝'),
                        (char)('\udd18' ^ '\ud925'),
                        (char)(11562 ^ 10526),
                        (char)('谳' ^ '谓'),
                        (char)(30471 ^ 30588),
                        (char)('蓳' ^ '蒎')
                     }
                  );
                  Object[] var10003 = new Object[-2037389559 ^ -2037389560];
                  var10003[-54822938 + 54822938] = var2;
                  throw new CommandError(var10002, var10003);
               case -504803979:
                  _jvm_bridge_609(var3, var0, var0.menu);
                  return;
               default:
                  throw null;
            }
         case -889938726:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_186(ExecuteContext var0, ArgumentMap var1) {
      switch ((6503 * 6504 & 1) != 0 ? -2065789977 : -840916657) {
         case -2065789977:
            throw null;
         case -840916657:
            Commands var2 = _jvm_bridge_611(_jvm_bridge_610(var0.menu.config()));
            switch (var2 == null ? -783781976 : -2086656542) {
               case -2086656542:
                  _jvm_bridge_612(var2, var0, var0.menu);
                  return;
               case -783781976:
                  throw new CommandError(
                     new String(
                        new char[]{
                           (char)(5428 ^ 5463),
                           (char)('蛷' ^ '蚘'),
                           (char)('ꀵ' ^ 'ꁘ'),
                           (char)(12746 ^ 12711),
                           (char)('\ueb22' ^ '\ueb43'),
                           (char)('螦' ^ '蟈'),
                           (char)('콓' ^ '켷'),
                           (char)(28842 ^ 28889),
                           (char)('퐣' ^ '푼'),
                           (char)(13981 ^ 14065),
                           (char)(14790 ^ 14767),
                           (char)('\ue546' ^ '\ue535'),
                           (char)(26175 ^ 26187),
                           (char)(15466 ^ 15434),
                           (char)('\ue4a8' ^ '\ue095'),
                           (char)('굒' ^ 'ꥧ'),
                           (char)('쵃' ^ '쵣'),
                           (char)(8288 ^ 9310),
                           (char)(25107 ^ 26156),
                           (char)('\ue620' ^ '\ue260'),
                           (char)(8746 ^ 9759),
                           (char)('왌' ^ '쉸'),
                           (char)('퍌' ^ '흹'),
                           (char)('鐾' ^ '逅'),
                           (char)(11932 ^ 10957),
                           (char)(31798 ^ 30731),
                           (char)('ꙅ' ^ 'ꙥ'),
                           (char)('덺' ^ '띈'),
                           (char)(31875 ^ 31907),
                           (char)('\ue3e7' ^ '\ue7dd'),
                           (char)(18654 ^ 19680),
                           (char)(14328 ^ 13253),
                           (char)('푻' ^ '퀿'),
                           (char)('莚' ^ '螢'),
                           (char)('수' ^ '옫'),
                           (char)(21996 ^ 20953),
                           (char)('鶅' ^ '鶤')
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

   private static void _native_api_187(ExecuteContext var0, ArgumentMap var1) {
      switch ((2722 * 2723 & 1) != 0 ? 785533191 : 789832310) {
         case 785533191:
            throw null;
         case 789832310:
            int var2 = (Integer)_jvm_bridge_613(
               var1,
               new String(new char[]{(char)(13403 ^ 13375), (char)('샮' ^ '삋'), (char)('葮' ^ '萂'), (char)(26133 ^ 26228), (char)(28431 ^ 28534)}),
               new String(
                  new char[]{
                     (char)(24354 ^ 24439),
                     (char)(16775 ^ 16884),
                     (char)('띾' ^ '뜛'),
                     (char)(8655 ^ 8693),
                     (char)('탏' ^ '탯'),
                     (char)('ꮧ' ^ '\uabfc'),
                     (char)('쌅' ^ '썡'),
                     (char)('酃' ^ '鄦'),
                     (char)('骓' ^ '髿'),
                     (char)(19513 ^ 19544),
                     (char)('\ud8ab' ^ '\ud8d2'),
                     (char)('\uefbe' ^ '\uefe3'),
                     (char)('\ue769' ^ '\ue749'),
                     (char)('\udff2' ^ '\udfce'),
                     (char)(27827 ^ 27863),
                     (char)('\ud8a0' ^ '\ud8c5'),
                     (char)(18526 ^ 18482),
                     (char)(32200 ^ 32169),
                     (char)('쪳' ^ '쫊'),
                     (char)(21707 ^ 21749),
                     (char)(22707 ^ 22675),
                     (char)('ꁺ' ^ 'ꁆ'),
                     (char)(4860 ^ 4767),
                     (char)(8702 ^ 8593),
                     (char)(30269 ^ 30288),
                     (char)('\ue1c9' ^ '\ue1a4'),
                     (char)('齰' ^ '鼑'),
                     (char)(19420 ^ 19378),
                     (char)(20545 ^ 20517),
                     (char)(31772 ^ 31778)
                  }
               )
            );
            RunnableCommand var3 = (RunnableCommand)_jvm_bridge_614(
               var1, new String(new char[]{(char)('\ueadf' ^ '\ueabc'), (char)('솫' ^ '쇆'), (char)('ꅟ' ^ 'ꄻ')}), _str_db5551(124, -1018583804)
            );
            Bukkit.getScheduler().runTaskLater(_jvm_bridge_615(var0.menu.loader()), _jvm_bridge_616(var3, var0), (long)var2);
            return;
         default:
            throw null;
      }
   }

   private static void _native_api_188(RunnableCommand var0, ExecuteContext var1) {
      switch ((3081 * 3082 & 1) != 0 ? -1125103974 : -993596589) {
         case -1125103974:
            throw null;
         case -993596589:
            var0.run(var1, _jvm_bridge_617());
            return;
         default:
            throw null;
      }
   }

   private static String _native_api_189(String var0) {
      switch ((6728 * 6729 & 1) != 0 ? -387459618 : -54835252) {
         case -387459618:
            throw null;
         case -54835252:
            return var0;
         default:
            throw null;
      }
   }

   private static void _native_api_190(ExecuteContext var0, ArgumentMap var1) {
      switch ((4283 * 4284 & 1) != 0 ? 2057235986 : -273625648) {
         case -273625648:
            String var2 = (String)_jvm_bridge_618(
               var1,
               new String(new char[]{(char)(22774 ^ 22687), (char)('ꜘ' ^ 'Ꝭ'), (char)('鋖' ^ '銳'), (char)('ꋶ' ^ 'ꊛ')}),
               new String(
                  new char[]{
                     (char)(8441 ^ 8364),
                     (char)(16428 ^ 16479),
                     (char)(22267 ^ 22174),
                     (char)('쏎' ^ '쏮'),
                     (char)(21726 ^ 21637),
                     (char)(25361 ^ 25464),
                     (char)(20713 ^ 20612),
                     (char)('벓' ^ '볣'),
                     (char)(29572 ^ 29675),
                     (char)('존' ^ '젆'),
                     (char)(6182 ^ 6226),
                     (char)('럮' ^ '랱'),
                     (char)(29002 ^ 28986),
                     (char)(20800 ^ 20769),
                     (char)(20332 ^ 20254),
                     (char)('\udad4' ^ '\udab5'),
                     (char)('햶' ^ '헛'),
                     (char)('\ud8f3' ^ '\ud880'),
                     (char)('\uec97' ^ '\uecca'),
                     (char)(12295 ^ 12327),
                     (char)(24155 ^ 24167),
                     (char)(5888 ^ 5993),
                     (char)(32233 ^ 32157),
                     (char)('髙' ^ '骼'),
                     (char)(25917 ^ 25936),
                     (char)(9060 ^ 9050)
                  }
               )
            );
            Menu var3 = var0.menu;
            SlotFactory var4 = var3.resolveSlotBuilder(var2, var3);
            switch (var4 == null ? 999727571 : -1093910404) {
               case -1093910404:
                  Map var10000 = _jvm_bridge_619(var4);
                  Objects.requireNonNull(var3);
                  var10000.forEach(_jvm_bridge_620(var3));
                  return;
               case 999727571:
                  String var10002 = new String(
                     new char[]{
                        (char)('낷' ^ '냹'),
                        (char)(14032 ^ 14015),
                        (char)('컢' ^ '컂'),
                        (char)('\ue309' ^ '\ue37a'),
                        (char)(27949 ^ 27992),
                        (char)(31485 ^ 31390),
                        (char)(12924 ^ 12820),
                        (char)(21899 ^ 21931),
                        (char)('\ue174' ^ '\ue11d'),
                        (char)('텲' ^ '턆'),
                        (char)('륣' ^ '뤆'),
                        (char)(32191 ^ 32210),
                        (char)('턮' ^ '턔'),
                        (char)(8809 ^ 8777),
                        (char)('蒆' ^ '蒡'),
                        (char)('\ue1b8' ^ '\ue1c3'),
                        (char)(6254 ^ 6163),
                        (char)('\ue18e' ^ '\ue1a9'),
                        (char)('蹜' ^ '蹲'),
                        (char)(6187 ^ 6155),
                        (char)(6040 ^ 6107),
                        (char)('츲' ^ '칝'),
                        (char)('깏' ^ '긢'),
                        (char)(23952 ^ 24061),
                        (char)('荌' ^ '茭'),
                        (char)('숶' ^ '쉘'),
                        (char)(21590 ^ 21554),
                        (char)(24456 ^ 24488),
                        (char)('쳖' ^ '첍'),
                        (char)(24408 ^ 24369),
                        (char)('팿' ^ '퍒'),
                        (char)('뇁' ^ '놱'),
                        (char)(21365 ^ 21274),
                        (char)('镮' ^ '锜'),
                        (char)(24351 ^ 24427),
                        (char)('ꭀ' ^ '\uab1f'),
                        (char)(19216 ^ 19296),
                        (char)('\udf8e' ^ '\udfef'),
                        (char)('껲' ^ '꺀'),
                        (char)('ꄈ' ^ 'ꅩ'),
                        (char)('ꌱ' ^ 'ꍜ'),
                        (char)(24804 ^ 24727),
                        (char)('끸' ^ '뀥')
                     }
                  );
                  Object[] var10003 = new Object[446884039 ^ 446884038];
                  var10003[(253237659 ^ -253237659) + ((253237659 & -253237659) << 1)] = var2;
                  throw new CommandError(var10002, var10003);
               default:
                  throw null;
            }
         case 2057235986:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_191(ExecuteContext var0, ArgumentMap var1) {
      switch ((863 * 864 & 1) != 0 ? -1779014392 : 1927119948) {
         case -1779014392:
            throw null;
         case 1927119948:
            String var2 = (String)_jvm_bridge_621(
               var1,
               new String(new char[]{(char)('ꏫ' ^ 'ꎛ'), (char)(14167 ^ 14134), (char)('틩' ^ '튛'), (char)('鄗' ^ '酶'), (char)('푵' ^ '퐘')}),
               new String(
                  new char[]{
                     (char)('\ue50a' ^ '\ue55f'),
                     (char)('闋' ^ '閸'),
                     (char)(26236 ^ 26137),
                     (char)('ꐀ' ^ 'ꐠ'),
                     (char)('豣' ^ '谸'),
                     (char)('豷' ^ '谄'),
                     (char)(5127 ^ 5218),
                     (char)(21187 ^ 21175),
                     (char)(30948 ^ 30907),
                     (char)('쳙' ^ '첩'),
                     (char)('맅' ^ '릤'),
                     (char)(5160 ^ 5210),
                     (char)(14323 ^ 14226),
                     (char)(23759 ^ 23714),
                     (char)('ꑑ' ^ 'ꐌ'),
                     (char)(11708 ^ 11676),
                     (char)(28403 ^ 28367),
                     (char)(5264 ^ 5344),
                     (char)(21353 ^ 21256),
                     (char)(25662 ^ 25676),
                     (char)('륨' ^ '뤉'),
                     (char)(20629 ^ 20728),
                     (char)('챍' ^ '챳'),
                     (char)('閭' ^ '閍'),
                     (char)(25204 ^ 25160),
                     (char)('\ue653' ^ '\ue625'),
                     (char)(21851 ^ 21818),
                     (char)(25852 ^ 25744),
                     (char)('\ue962' ^ '\ue917'),
                     (char)('맧' ^ '릂'),
                     (char)(24764 ^ 24706)
                  }
               )
            );
            String var3 = (String)_jvm_bridge_622(
               var1,
               new String(new char[]{(char)('킸' ^ '탎'), (char)(10366 ^ 10271), (char)('툈' ^ '퉤'), (char)('꣫' ^ 'ꢞ'), (char)(27866 ^ 27839)}),
               _str_db5551(125, 545375685)
            );
            var0.menu.addArgument(var2, var3);
            return;
         default:
            throw null;
      }
   }

   private static void _native_api_192(ExecuteContext var0, ArgumentMap var1) {
      switch ((3515 * 3516 & 1) != 0 ? -1843660955 : 1344589346) {
         case -1843660955:
            throw null;
         case 1344589346:
            var0.menu.refresh();
            return;
         default:
            throw null;
      }
   }

   private static void _native_api_193(Player var0, ArgumentMap var1) {
      switch ((1767 * 1768 & 1) != 0 ? 1912482087 : 882927623) {
         case 882927623:
            Component var2 = (Component)_jvm_bridge_624(
               var1, new String(new char[]{(char)(22239 ^ 22194), (char)(16508 ^ 16399), (char)('\ue2bf' ^ '\ue2d8')}), _jvm_bridge_623()
            );
            Bukkit.getOnlinePlayers().forEach(_jvm_bridge_625(var2));
            return;
         case 1912482087:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_194(Component var0, Player var1) {
      switch ((4053 * 4054 & 1) != 0 ? -974094058 : -1989131777) {
         case -1989131777:
            var1.sendMessage(var0);
            return;
         case -974094058:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_195(Player var0, ArgumentMap var1) {
      switch ((331 * 332 & 1) != 0 ? 1616362282 : -1576728401) {
         case -1576728401:
            String var2 = (String)_jvm_bridge_626(
               var1, new String(new char[]{(char)('깳' ^ '긞'), (char)('퉼' ^ '툏'), (char)('趙' ^ '跾')}), _str_db5551(126, -1092948528)
            );
            int var3 = (Integer)_jvm_bridge_627(
               var1,
               new String(
                  new char[]{
                     (char)(20426 ^ 20396), (char)(9594 ^ 9499), (char)('댩' ^ '덍'), (char)('\udc72' ^ '\udc17'), (char)(11133 ^ 11060), (char)('ꮋ' ^ 'ꯥ')
                  }
               ),
               -203492976 + 203492986
            );
            int var4 = (Integer)_jvm_bridge_628(
               var1,
               new String(new char[]{(char)(11054 ^ 11101), (char)('\uef5b' ^ '\uef2f'), (char)('혵' ^ '화'), (char)('\ue8d2' ^ '\ue8ab')}),
               (130009620 ^ -130009550) + ((130009620 & -130009550) << 1)
            );
            int var5 = (Integer)_jvm_bridge_629(
               var1,
               new String(
                  new char[]{
                     (char)(15358 ^ 15256),
                     (char)(31439 ^ 31406),
                     (char)(6072 ^ 6108),
                     (char)('켒' ^ '콷'),
                     (char)('ꒀ' ^ '\ua4cf'),
                     (char)(10561 ^ 10548),
                     (char)(19857 ^ 19941)
                  }
               ),
               (159352525 ^ -159352505) + ((159352525 & -159352505) << 1)
            );
            String[] var6 = var2.split(new String(new char[]{(char)('钷' ^ '铫'), (char)('썃' ^ '쌟'), (char)('꼓' ^ '꽽')}), -10673353 + 10673355);

            Title var7 = _jvm_bridge_637(
               _jvm_bridge_630(var6[-1787292691 ^ -1787292691]),
               (Component)(switch (var6.length == (226022170 ^ -226022168) + ((226022170 & -226022168) << 1) ? -1436534774 : 931085683) {
                  case -1436534774 -> {
                     yield _jvm_bridge_631(var6[1323860124 ^ 1323860125]);
                     switch (-1708265926) {
                        case -1708265926:
                        default:
                           throw null;
                     }
                  }
                  case 931085683 -> _jvm_bridge_632();
                  default -> throw null;
               }),
               _jvm_bridge_636(_jvm_bridge_633((long)var3), _jvm_bridge_634((long)var4), _jvm_bridge_635((long)var5))
            );
            Bukkit.getOnlinePlayers().forEach(_jvm_bridge_638(var7));
            return;
         case 1616362282:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_196(Title var0, Player var1) {
      switch ((4069 * 4070 & 1) != 0 ? -596397872 : 2051137296) {
         case -596397872:
            throw null;
         case 2051137296:
            var1.showTitle(var0);
            return;
         default:
            throw null;
      }
   }

   private static void _native_api_197(Player var0, ArgumentMap var1) {
      switch ((7402 * 7403 & 1) != 0 ? -571199455 : 1843818491) {
         case -571199455:
            throw null;
         case 1843818491:
            String var2 = (String)_jvm_bridge_639(
               var1, new String(new char[]{(char)('\ue5e5' ^ '\ue588'), (char)(5449 ^ 5434), (char)('긙' ^ '깾')}), _str_db5551(127, 470982884)
            );
            int var3 = (Integer)_jvm_bridge_640(
               var1,
               new String(
                  new char[]{(char)(22159 ^ 22249), (char)('맗' ^ '릶'), (char)(4976 ^ 4884), (char)('鵤' ^ '鴁'), (char)(13095 ^ 13166), (char)(32320 ^ 32302)}
               ),
               (201854947 ^ -201854937) + ((201854947 & -201854937) << 1)
            );
            int var4 = (Integer)_jvm_bridge_641(
               var1, new String(new char[]{(char)('\ueb7c' ^ '\ueb0f'), (char)(23136 ^ 23060), (char)('텳' ^ '턒'), (char)('駛' ^ '馢')}), -258389768 + 258389838
            );
            int var5 = (Integer)_jvm_bridge_642(
               var1,
               new String(
                  new char[]{
                     (char)(24941 ^ 24843),
                     (char)('줸' ^ '쥙'),
                     (char)('麋' ^ '黯'),
                     (char)('\ue0ba' ^ '\ue0df'),
                     (char)('\ua8c8' ^ 'ꢇ'),
                     (char)('\udc7c' ^ '\udc09'),
                     (char)(6075 ^ 6095)
                  }
               ),
               (66626313 ^ -66626293) + ((66626313 & -66626293) << 1)
            );
            String[] var6 = var2.split(
               new String(new char[]{(char)(4133 ^ 4217), (char)('\udfe1' ^ '\udfbd'), (char)('頍' ^ '顣')}),
               (44849454 ^ -44849452) + ((44849454 & -44849452) << 1)
            );

            var0.showTitle(
               _jvm_bridge_650(
                  _jvm_bridge_643(var6[(77072263 ^ -77072263) + ((77072263 & -77072263) << 1)]),
                  (Component)(switch (var6.length == (1649202204 ^ 1649202206) ? -55546722 : 1658371222) {
                     case -55546722 -> {
                        yield _jvm_bridge_644(var6[-20094801 + 20094802]);
                        switch (-1363698314) {
                           case -1363698314:
                           default:
                              throw null;
                        }
                     }
                     case 1658371222 -> _jvm_bridge_645();
                     default -> throw null;
                  }),
                  _jvm_bridge_649(_jvm_bridge_646((long)var3), _jvm_bridge_647((long)var4), _jvm_bridge_648((long)var5))
               )
            );
            return;
         default:
            throw null;
      }
   }

   private static void _native_api_198(Player var0, ArgumentMap var1) {
      switch ((4195 * 4196 & 1) != 0 ? -1235157407 : -876361191) {
         case -1235157407:
            throw null;
         case -876361191:
            Component var2 = (Component)_jvm_bridge_652(
               var1, new String(new char[]{(char)(22086 ^ 22059), (char)('\udb39' ^ '\udb4a'), (char)(27528 ^ 27631)}), _jvm_bridge_651()
            );
            Bukkit.getOnlinePlayers().forEach(_jvm_bridge_653(var2));
            return;
         default:
            throw null;
      }
   }

   private static void _native_api_199(Component var0, Player var1) {
      switch ((4641 * 4642 & 1) != 0 ? -1524111827 : 1023272407) {
         case -1524111827:
            throw null;
         case 1023272407:
            var1.sendActionBar(var0);
            return;
         default:
            throw null;
      }
   }

   private static void _native_api_200(Player var0, ArgumentMap var1) {
      switch ((2330 * 2331 & 1) != 0 ? 670472851 : 1776814737) {
         case 670472851:
            throw null;
         case 1776814737:
            Component var2 = (Component)_jvm_bridge_655(
               var1, new String(new char[]{(char)(21872 ^ 21789), (char)('돤' ^ '뎗'), (char)('鎨' ^ '鏏')}), _jvm_bridge_654()
            );
            var0.sendActionBar(var2);
            return;
         default:
            throw null;
      }
   }

   private static void _native_api_201(Player var0, ArgumentMap var1) {
      switch ((32 * 33 & 1) != 0 ? 567103692 : -638719695) {
         case -638719695:
            var0.sendMessage(
               (Component)_jvm_bridge_657(var1, new String(new char[]{(char)(19660 ^ 19617), (char)(12799 ^ 12684), (char)('즼' ^ '짛')}), _jvm_bridge_656())
            );
            return;
         case 567103692:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_202(Player var0, ArgumentMap var1) {
      switch ((527 * 528 & 1) != 0 ? 1415003270 : 1739945709) {
         case 1415003270:
            throw null;
         case 1739945709:
            float var2 = ((Number)_jvm_bridge_658(
                  var1,
                  new String(
                     new char[]{(char)('뜐' ^ '띦'), (char)('ퟞ' ^ 'ힱ'), (char)(23794 ^ 23710), (char)('뿂' ^ '뾷'), (char)('蛯' ^ '蚂'), (char)(31614 ^ 31515)}
                  ),
                  1.0F
               ))
               .floatValue();
            float var3 = ((Number)_jvm_bridge_659(
                  var1, new String(new char[]{(char)(12850 ^ 12866), (char)('ꙋ' ^ '꘢'), (char)('핰' ^ '프'), (char)('폲' ^ '펑'), (char)(12294 ^ 12398)}), 1.0F
               ))
               .floatValue();
            Sound var4 = (Sound)_jvm_bridge_660(
               var1,
               new String(new char[]{(char)('쎌' ^ '쏿'), (char)('뼛' ^ '뽴'), (char)('ꕡ' ^ 'ꔔ'), (char)(29143 ^ 29113), (char)('鷶' ^ '鶒')}),
               new String(
                  new char[]{
                     (char)('\ud92f' ^ '\ud95a'),
                     (char)('葐' ^ '萣'),
                     (char)(4565 ^ 4528),
                     (char)('葆' ^ '葦'),
                     (char)(23736 ^ 23779),
                     (char)('\ue24e' ^ '\ue23d'),
                     (char)(21978 ^ 21941),
                     (char)('賑' ^ '貤'),
                     (char)(26405 ^ 26443),
                     (char)(25998 ^ 26090),
                     (char)('낾' ^ '냣'),
                     (char)(9306 ^ 9338),
                     (char)('\ue12f' ^ '\ue113'),
                     (char)('꿝' ^ '꾮'),
                     (char)('뼯' ^ '뽀'),
                     (char)('뱥' ^ '밐'),
                     (char)('蜈' ^ '蝦'),
                     (char)('謃' ^ '譧'),
                     (char)('흵' ^ '흋'),
                     (char)(15677 ^ 15645),
                     (char)('葯' ^ '葓'),
                     (char)(22853 ^ 22906),
                     (char)('롽' ^ '렋'),
                     (char)('븓' ^ '빼'),
                     (char)('ꄰ' ^ 'ꅜ'),
                     (char)(20120 ^ 20205),
                     (char)(15747 ^ 15854),
                     (char)(18179 ^ 18278),
                     (char)('땎' ^ '땰'),
                     (char)(32387 ^ 32419),
                     (char)(12343 ^ 12299),
                     (char)('通' ^ '逥'),
                     (char)(11476 ^ 11428),
                     (char)('\udbd9' ^ '\udbb0'),
                     (char)('鉔' ^ '鈠'),
                     (char)(17386 ^ 17289),
                     (char)('\udfdf' ^ '\udfb7'),
                     (char)('뗋' ^ '뗵')
                  }
               )
            );
            var0.playSound(var0.getLocation(), var4, var2, var3);
            return;
         default:
            throw null;
      }
   }

   private static void _native_api_203(Player var0, ArgumentMap var1) {
      switch ((4119 * 4120 & 1) != 0 ? 504582171 : 1305173481) {
         case 504582171:
            throw null;
         case 1305173481:
            String var2 = (String)_jvm_bridge_661(
               var1,
               new String(new char[]{(char)(13439 ^ 13340), (char)('鍠' ^ '錍'), (char)('駨' ^ '馌')}),
               new String(
                  new char[]{
                     (char)(28223 ^ 28234),
                     (char)('띘' ^ '뜫'),
                     (char)('迳' ^ '辖'),
                     (char)('컱' ^ '컋'),
                     (char)(4259 ^ 4227),
                     (char)(19213 ^ 19286),
                     (char)(7763 ^ 7728),
                     (char)(29344 ^ 29384),
                     (char)(31438 ^ 31407),
                     (char)('ꕎ' ^ 'ꔺ'),
                     (char)('쓍' ^ '쒐'),
                     (char)('뼲' ^ '뼒'),
                     (char)(6023 ^ 6075),
                     (char)('错' ^ '镺'),
                     (char)(30275 ^ 30254),
                     (char)(11985 ^ 11957),
                     (char)(24175 ^ 24145)
                  }
               )
            );
            var0.chat(var2);
            return;
         default:
            throw null;
      }
   }

   private static void _native_api_204(Player var0, ArgumentMap var1) {
      switch ((4409 * 4410 & 1) != 0 ? -1494770248 : 717262218) {
         case -1494770248:
            throw null;
         case 717262218:
            String var2 = (String)_jvm_bridge_662(
               var1,
               new String(new char[]{(char)(23086 ^ 23117), (char)(9768 ^ 9797), (char)(9799 ^ 9763)}),
               new String(
                  new char[]{
                     (char)('萾' ^ '葋'),
                     (char)('ꎖ' ^ 'ꏥ'),
                     (char)(19758 ^ 19787),
                     (char)(9840 ^ 9802),
                     (char)(29929 ^ 29897),
                     (char)(15945 ^ 15890),
                     (char)('Ꙃ' ^ '\ua632'),
                     (char)(25267 ^ 25311),
                     (char)('꘣' ^ 'Ꙃ'),
                     (char)('褁' ^ '襸'),
                     (char)('順' ^ '顣'),
                     (char)(19688 ^ 19610),
                     (char)('\ua636' ^ 'ꙫ'),
                     (char)('韈' ^ '韨'),
                     (char)(8849 ^ 8877),
                     (char)(16356 ^ 16263),
                     (char)('\ud891' ^ '\ud8fc'),
                     (char)(10288 ^ 10324),
                     (char)(6446 ^ 6416)
                  }
               )
            );
            var0.performCommand(var2);
            return;
         default:
            throw null;
      }
   }

   private static void _native_api_205(Void var0, ArgumentMap var1) {
      switch ((4974 * 4975 & 1) != 0 ? 1172867732 : -280638905) {
         case -280638905:
            String var2 = (String)_jvm_bridge_663(
               var1,
               new String(new char[]{(char)('뭠' ^ '묃'), (char)('ꁆ' ^ 'ꀫ'), (char)(4857 ^ 4765)}),
               new String(
                  new char[]{
                     (char)('읠' ^ '윕'),
                     (char)('팂' ^ '퍱'),
                     (char)(6702 ^ 6731),
                     (char)(14204 ^ 14150),
                     (char)('퉝' ^ '퉽'),
                     (char)('낺' ^ '냡'),
                     (char)('솘' ^ '쇻'),
                     (char)(28581 ^ 28618),
                     (char)(30436 ^ 30346),
                     (char)(30645 ^ 30662),
                     (char)(29701 ^ 29802),
                     (char)(27831 ^ 27867),
                     (char)(9388 ^ 9417),
                     (char)('죟' ^ '좂'),
                     (char)(30945 ^ 30913),
                     (char)(18839 ^ 18859),
                     (char)(18771 ^ 18736),
                     (char)(26055 ^ 26026),
                     (char)('阾' ^ '陚'),
                     (char)(27179 ^ 27157)
                  }
               )
            );
            Bukkit.getServer().dispatchCommand(Bukkit.getConsoleSender(), var2);
            return;
         case 1172867732:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_206(Void var0, ArgumentMap var1) {
      switch ((3339 * 3340 & 1) != 0 ? 347377733 : 2117106830) {
         case 347377733:
            throw null;
         case 2117106830:
            Component var2 = (Component)_jvm_bridge_665(
               var1, new String(new char[]{(char)('里' ^ '醡'), (char)('늭' ^ '닞'), (char)('\ue588' ^ '\ue5ef')}), _jvm_bridge_664()
            );
            Bukkit.getOnlinePlayers().forEach(_jvm_bridge_666(var2));
            return;
         default:
            throw null;
      }
   }

   private static void _native_api_207(Component var0, Player var1) {
      switch ((564 * 565 & 1) != 0 ? 1558470249 : -1500880963) {
         case -1500880963:
            var1.sendMessage(var0);
            return;
         case 1558470249:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_208(ExecuteContext var0, ArgumentMap var1) {
      switch ((7902 * 7903 & 1) != 0 ? -1991179681 : 1210534717) {
         case -1991179681:
            throw null;
         case 1210534717:
            var0.menu.reopen();
            return;
         default:
            throw null;
      }
   }

   private static void _native_api_209(ExecuteContext var0, ArgumentMap var1) {
      switch ((6250 * 6251 & 1) != 0 ? 1617267724 : -1834913052) {
         case -1834913052:
            String var2 = (String)_jvm_bridge_667(
               var1,
               new String(new char[]{(char)(4433 ^ 4412), (char)('\ue44c' ^ '\ue429'), (char)('텮' ^ '턀'), (char)('묊' ^ '뭿')}),
               new String(
                  new char[]{
                     (char)(13580 ^ 13657),
                     (char)('顉' ^ '頺'),
                     (char)('힠' ^ 'ퟅ'),
                     (char)('렵' ^ '렕'),
                     (char)('ퟃ' ^ '힘'),
                     (char)(27833 ^ 27867),
                     (char)(10862 ^ 10767),
                     (char)('鹸' ^ '鸛'),
                     (char)(21441 ^ 21418),
                     (char)(20814 ^ 20753),
                     (char)(20721 ^ 20638),
                     (char)('\udaaa' ^ '\udad8'),
                     (char)('萜' ^ '葃'),
                     (char)(26498 ^ 26605),
                     (char)(27160 ^ 27240),
                     (char)(23771 ^ 23742),
                     (char)(8536 ^ 8502),
                     (char)(18186 ^ 18263),
                     (char)(12354 ^ 12386),
                     (char)(18453 ^ 18473),
                     (char)(24483 ^ 24526),
                     (char)('\udb79' ^ '\udb1c'),
                     (char)(12034 ^ 12140),
                     (char)('\ud8ad' ^ '\ud8d8'),
                     (char)(23950 ^ 23982),
                     (char)('뼓' ^ '뽺'),
                     (char)(29247 ^ 29275),
                     (char)('\udb5d' ^ '\udb63')
                  }
               )
            );
            Menu var3 = var0.menu.previousMenu();
            switch (var3 != null ? 1924823244 : 932512308) {
               case 932512308:
                  Menu var4 = _jvm_bridge_671(var0.menu.loader(), var2, var0.menu.viewer(), var0.menu);
                  switch (_jvm_bridge_672(var1, _str_db5551(7, 840195200)) ? -1253102601 : 398047742) {
                     case -1253102601:
                        _jvm_bridge_674((String)_jvm_bridge_673(var1, _str_db5551(7, 840195200)), var4, var0.menu.loader(), var0);
                     case 398047742:
                        var0.menu.setUpperMenu(var4);
                        var4.open();
                        return;
                     default:
                        throw null;
                  }
               case 1924823244:
                  switch (_jvm_bridge_668(var1, _str_db5551(7, 840195200)) ? 1922031041 : 321021253) {
                     case 1922031041:
                        _jvm_bridge_670((String)_jvm_bridge_669(var1, _str_db5551(7, 840195200)), var3, var0.menu.loader(), var0);
                     case 321021253:
                        var3.reopen();
                        switch (-1152570209) {
                           case -1152570209:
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
         case 1617267724:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_210(ExecuteContext var0, Map var1) {
      switch ((1385 * 1386 & 1) != 0 ? 287354749 : -1877351536) {
         case -1877351536:
            switch (var1 == null ? 54671186 : -883628815) {
               case -883628815:
                  String var2 = (String)var1.get(_str_db5551(15, 618145307));
                  switch (var2 == null ? 1573191639 : 1691473538) {
                     case 1573191639:
                        throw new CommandMsgError(_str_db5551(128, 2049707945));
                     case 1691473538:
                        label69: {
                           Menu var3 = var0.menu.previousMenu();
                           Menu var4;

                           var4 = switch (var3 != null ? -112322294 : -1046181969) {
                              case -1046181969 -> _jvm_bridge_675(var0.menu.loader(), var2, var0.menu.viewer(), var0.menu);
                              case -112322294 -> {
                                 yield var3;
                                 switch (-1792870987) {
                                    case -1792870987:
                                       var1.forEach(_jvm_bridge_676(var4));
                                       switch (var4 == var3 ? 567207034 : -216854762) {
                                          case -216854762:
                                             var0.menu.setUpperMenu(var4);
                                             var4.open();
                                             return;
                                          case 567207034:
                                             var4.reopen();
                                             switch (-617444679) {
                                                case -617444679:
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
                              default -> throw null;
                           };
                        }
                     default:
                        throw null;
                  }
               case 54671186:
                  throw new CommandMsgError(
                     new String(
                        new char[]{
                           (char)(18169 ^ 18092),
                           (char)(5794 ^ 5841),
                           (char)(25315 ^ 25222),
                           (char)('鶃' ^ '鶹'),
                           (char)(21003 ^ 21035),
                           (char)(21472 ^ 21378),
                           (char)(31887 ^ 31982),
                           (char)('킥' ^ '탆'),
                           (char)(20881 ^ 20986),
                           (char)(16099 ^ 16060),
                           (char)('ꌰ' ^ 'ꍟ'),
                           (char)('긾' ^ '까'),
                           (char)(13939 ^ 13868),
                           (char)('\uefac' ^ '\uefc3'),
                           (char)(21716 ^ 21668),
                           (char)('膄' ^ '臡'),
                           (char)(9879 ^ 9977),
                           (char)('葽' ^ '葇'),
                           (char)(32470 ^ 32502),
                           (char)(31840 ^ 31771),
                           (char)('맄' ^ '릩'),
                           (char)('괯' ^ '굊'),
                           (char)(14457 ^ 14359),
                           (char)('ꔏ' ^ 'ꕺ'),
                           (char)('\uebe8' ^ '\uebd2'),
                           (char)('옄' ^ '오'),
                           (char)(27815 ^ 27803),
                           (char)(9465 ^ 9364),
                           (char)('쓸' ^ '쒝'),
                           (char)('軘' ^ '躶'),
                           (char)(20067 ^ 19990),
                           (char)('툅' ^ '툻'),
                           (char)(9635 ^ 9694)
                        }
                     )
                  );
               default:
                  throw null;
            }
         case 287354749:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_211(Menu var0, String var1, String var2) {
      switch ((3959 * 3960 & 1) != 0 ? -931396906 : -1732278491) {
         case -1732278491:
            switch (!var1.equals(new String(new char[]{(char)(24162 ^ 24079), (char)('낻' ^ '냞'), (char)('잾' ^ '쟐'), (char)(30286 ^ 30267)}))
               ? -1308468205
               : -729447812) {
               case -1308468205:
                  var0.addArgument(var1, var2);
               case -729447812:
                  return;
               default:
                  throw null;
            }
         case -931396906:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_212(ExecuteContext var0, Map var1) {
      switch ((9801 * 9802 & 1) != 0 ? -1714543577 : 1909328633) {
         case -1714543577:
            throw null;
         case 1909328633:
            switch (var1 == null ? -57139548 : -161489506) {
               case -161489506:
                  Menu var2 = Objects.requireNonNull(
                     var0.menu.previousMenu(),
                     new String(
                        new char[]{
                           (char)('\ue42f' ^ '\ue44b'),
                           (char)(15085 ^ 14978),
                           (char)(20394 ^ 20431),
                           (char)(22634 ^ 22553),
                           (char)(16171 ^ 16139),
                           (char)(12779 ^ 12677),
                           (char)('쓊' ^ '쒥'),
                           (char)('鳋' ^ '鲿'),
                           (char)(9950 ^ 9982),
                           (char)('豬' ^ '谄'),
                           (char)('蹔' ^ '踵'),
                           (char)('ꗧ' ^ 'ꖑ'),
                           (char)(30392 ^ 30429),
                           (char)('쳨' ^ '쳈'),
                           (char)(15668 ^ 15701),
                           (char)('ꁟ' ^ 'ꁿ'),
                           (char)(7892 ^ 7844),
                           (char)('蹞' ^ '踬'),
                           (char)('\ud957' ^ '\ud932'),
                           (char)(19499 ^ 19549),
                           (char)(22920 ^ 23009),
                           (char)(12592 ^ 12639),
                           (char)(28812 ^ 28921),
                           (char)(18408 ^ 18331),
                           (char)(23526 ^ 23494),
                           (char)(23207 ^ 23242),
                           (char)('虉' ^ '蘬'),
                           (char)('騖' ^ '驸'),
                           (char)('ꆲ' ^ 'ꇇ'),
                           (char)(20199 ^ 20166)
                        }
                     )
                  );
                  Objects.requireNonNull(var2);
                  var1.forEach(_jvm_bridge_677(var2));
                  var2.reopen();
                  return;
               case -57139548:
                  throw new CommandMsgError(
                     new String(
                        new char[]{
                           (char)(12162 ^ 12247),
                           (char)('鿣' ^ '龐'),
                           (char)(18189 ^ 18280),
                           (char)('蟫' ^ '蟑'),
                           (char)(21963 ^ 21995),
                           (char)(16549 ^ 16583),
                           (char)('ꕟ' ^ 'ꔾ'),
                           (char)(5379 ^ 5472),
                           (char)(17873 ^ 17850),
                           (char)(11920 ^ 11946),
                           (char)(17432 ^ 17464),
                           (char)('ꈛ' ^ 'ꉠ'),
                           (char)('邐' ^ '郭')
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

   private static void _native_api_213(ExecuteContext var0, Map var1) {
      switch ((9594 * 9595 & 1) != 0 ? -16266575 : -1190350015) {
         case -1190350015:
            switch (var1 == null ? 255334840 : -1180241813) {
               case -1180241813:
                  String var2 = (String)var1.get(new String(new char[]{(char)('쌂' ^ '썯'), (char)(11539 ^ 11638), (char)(28553 ^ 28647), (char)('轤' ^ '輑')}));
                  switch (var2 == null ? 1538932937 : 1117985473) {
                     case 1117985473:
                        Menu var3 = _jvm_bridge_678(var0.menu.loader(), var2, var0.menu.viewer(), var0.menu);
                        var1.forEach(_jvm_bridge_679(var3));
                        var0.menu.setUpperMenu(var3);
                        var3.open();
                        return;
                     case 1538932937:
                        throw new CommandMsgError(
                           new String(
                              new char[]{
                                 (char)(19376 ^ 19429),
                                 (char)('龃' ^ '鿰'),
                                 (char)('딤' ^ '땁'),
                                 (char)(19114 ^ 19088),
                                 (char)('쏫' ^ '쏋'),
                                 (char)(15970 ^ 15885),
                                 (char)(24022 ^ 23974),
                                 (char)('꽿' ^ '꼚'),
                                 (char)(26110 ^ 26000),
                                 (char)(8108 ^ 8086),
                                 (char)(8785 ^ 8817),
                                 (char)(9540 ^ 9535),
                                 (char)('핎' ^ '픣'),
                                 (char)(12494 ^ 12459),
                                 (char)(25839 ^ 25729),
                                 (char)('轪' ^ '輟'),
                                 (char)(30032 ^ 30058),
                                 (char)(27309 ^ 27277),
                                 (char)('\ueea0' ^ '\uee9c'),
                                 (char)(6338 ^ 6319),
                                 (char)('뙗' ^ '똲'),
                                 (char)('ꇾ' ^ 'ꆐ'),
                                 (char)(11179 ^ 11230),
                                 (char)(23113 ^ 23159),
                                 (char)(31780 ^ 31833)
                              }
                           )
                        );
                     default:
                        throw null;
                  }
               case 255334840:
                  throw new CommandMsgError(
                     new String(
                        new char[]{
                           (char)(24860 ^ 24905),
                           (char)(18472 ^ 18523),
                           (char)(20330 ^ 20239),
                           (char)('躝' ^ '躧'),
                           (char)(18650 ^ 18682),
                           (char)('謫' ^ '譄'),
                           (char)(16671 ^ 16751),
                           (char)('뮾' ^ '믛'),
                           (char)('즄' ^ '짪'),
                           (char)(18220 ^ 18198),
                           (char)('\uea69' ^ '\uea49'),
                           (char)('말' ^ '릫'),
                           (char)(31322 ^ 31287),
                           (char)(18195 ^ 18294),
                           (char)(30883 ^ 30925),
                           (char)(27226 ^ 27183),
                           (char)(16203 ^ 16241),
                           (char)(13419 ^ 13387),
                           (char)(18579 ^ 18607),
                           (char)('腙' ^ '脴'),
                           (char)(10842 ^ 10815),
                           (char)(4553 ^ 4519),
                           (char)('\ud7a7' ^ 'ퟒ'),
                           (char)(29718 ^ 29736),
                           (char)('ꞛ' ^ '\ua7e6')
                        }
                     )
                  );
               default:
                  throw null;
            }
         case -16266575:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_214(Menu var0, String var1, String var2) {
      switch ((7569 * 7570 & 1) != 0 ? 1868434973 : 1043670930) {
         case 1043670930:
            switch (!var1.equals(new String(new char[]{(char)(25874 ^ 25983), (char)(24147 ^ 24118), (char)('聉' ^ '耧'), (char)(13855 ^ 13930)}))
               ? -106006206
               : -497784660) {
               case -106006206:
                  var0.addArgument(var1, var2);
               case -497784660:
                  return;
               default:
                  throw null;
            }
         case 1868434973:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_215(ExecuteContext var0, ArgumentMap var1) {
      switch ((8745 * 8746 & 1) != 0 ? 1461858519 : 1323240636) {
         case 1323240636:
            String var2 = (String)_jvm_bridge_680(
               var1,
               new String(new char[]{(char)('꺮' ^ '껃'), (char)('\ud9c8' ^ '\ud9ad'), (char)(16304 ^ 16350), (char)('聨' ^ '耝')}),
               new String(
                  new char[]{
                     (char)('軍' ^ '躘'),
                     (char)(10900 ^ 10983),
                     (char)(27838 ^ 27867),
                     (char)('좠' ^ '좀'),
                     (char)('쁣' ^ '쀸'),
                     (char)('\ue9f8' ^ '\ue997'),
                     (char)(14020 ^ 14004),
                     (char)('쟁' ^ '잤'),
                     (char)('댔' ^ '덺'),
                     (char)('낵' ^ '냨'),
                     (char)('\ue013' ^ '\ue033'),
                     (char)(13145 ^ 13157),
                     (char)('혧' ^ '홊'),
                     (char)(16661 ^ 16752),
                     (char)('\ude20' ^ '\ude4e'),
                     (char)('룅' ^ '뢰'),
                     (char)('\uee1a' ^ '\uee3a'),
                     (char)(23401 ^ 23296),
                     (char)(4203 ^ 4111),
                     (char)('\udbf8' ^ '\udbc6')
                  }
               )
            );
            Menu var3 = _jvm_bridge_681(var0.menu.loader(), var2, var0.menu.viewer(), var0.menu);
            switch (_jvm_bridge_682(
                  var1,
                  new String(
                     new char[]{
                        (char)('\ue4fc' ^ '\ue49f'),
                        (char)('ꨵ' ^ '\uaa5a'),
                        (char)('\ue2ac' ^ '\ue2c1'),
                        (char)('藩' ^ '薄'),
                        (char)(13520 ^ 13489),
                        (char)('삙' ^ '샷'),
                        (char)('\uead7' ^ '\ueab3'),
                        (char)('횗' ^ '훤')
                     }
                  )
               )
               ? -427612997
               : 267659415) {
               case -427612997:
                  _jvm_bridge_684(
                     (String)_jvm_bridge_683(
                        var1,
                        new String(
                           new char[]{
                              (char)('茼' ^ '荟'),
                              (char)(21861 ^ 21770),
                              (char)('ꌞ' ^ 'ꍳ'),
                              (char)('춯' ^ '췂'),
                              (char)('骺' ^ '髛'),
                              (char)('鏤' ^ '鎊'),
                              (char)('믴' ^ '뮐'),
                              (char)('핹' ^ '픊')
                           }
                        )
                     ),
                     var3,
                     var0.menu.loader(),
                     var0
                  );
               case 267659415:
                  var0.menu.setUpperMenu(var3);
                  var3.open();
                  return;
               default:
                  throw null;
            }
         case 1461858519:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_216(ExecuteContext var0, ArgumentMap var1) {
      switch ((7977 * 7978 & 1) != 0 ? 612598177 : 1459130470) {
         case 612598177:
            throw null;
         case 1459130470:
            Menu var2 = Objects.requireNonNull(
               var0.menu.previousMenu(),
               new String(
                  new char[]{
                     (char)('퓓' ^ '풷'),
                     (char)('\uee92' ^ '\ueefd'),
                     (char)('ꡧ' ^ 'ꠂ'),
                     (char)('髑' ^ '骢'),
                     (char)(8071 ^ 8103),
                     (char)(29277 ^ 29235),
                     (char)('쩟' ^ '쨰'),
                     (char)(26835 ^ 26791),
                     (char)('\uda0d' ^ '\uda2d'),
                     (char)('閕' ^ '闽'),
                     (char)(25006 ^ 25039),
                     (char)('\ueecb' ^ '\ueebd'),
                     (char)('鵉' ^ '鴬'),
                     (char)(16435 ^ 16403),
                     (char)(9980 ^ 9885),
                     (char)(30167 ^ 30199),
                     (char)(10336 ^ 10256),
                     (char)(20362 ^ 20472),
                     (char)('링' ^ '릤'),
                     (char)('蜅' ^ '蝳'),
                     (char)(11231 ^ 11190),
                     (char)('뽻' ^ '뼔'),
                     (char)('닑' ^ '늤'),
                     (char)(5761 ^ 5874),
                     (char)(23481 ^ 23449),
                     (char)('耄' ^ '聩'),
                     (char)('ꔔ' ^ 'ꕱ'),
                     (char)(23086 ^ 23104),
                     (char)('퍝' ^ '패'),
                     (char)(27550 ^ 27583)
                  }
               )
            );
            switch (_jvm_bridge_685(
                  var1,
                  new String(
                     new char[]{
                        (char)(27856 ^ 27827),
                        (char)(26166 ^ 26201),
                        (char)('\ude9a' ^ '\udef7'),
                        (char)(24780 ^ 24737),
                        (char)(22395 ^ 22298),
                        (char)(27176 ^ 27206),
                        (char)(32262 ^ 32354),
                        (char)('돮' ^ '뎝')
                     }
                  )
               )
               ? 563614159
               : 1190733233) {
               case 563614159:
                  _jvm_bridge_687((String)_jvm_bridge_686(var1, _str_db5551(7, 840195200)), var2, var0.menu.loader(), var0);
               case 1190733233:
                  var2.reopen();
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static void _native_api_217(ExecuteContext var0, ArgumentMap var1) {
      switch ((1379 * 1380 & 1) != 0 ? -366658440 : -1541006328) {
         case -1541006328:
            String var2 = (String)_jvm_bridge_688(
               var1,
               new String(new char[]{(char)(15406 ^ 15431), (char)(24273 ^ 24245)}),
               new String(
                  new char[]{
                     (char)('\ue80d' ^ '\ue858'),
                     (char)(9536 ^ 9523),
                     (char)('럈' ^ '랭'),
                     (char)('랅' ^ '랿'),
                     (char)('\udd4f' ^ '\udd6f'),
                     (char)(24390 ^ 24349),
                     (char)('쏒' ^ '쎰'),
                     (char)(5224 ^ 5129),
                     (char)(4664 ^ 4699),
                     (char)('萋' ^ '葠'),
                     (char)('헳' ^ '햬'),
                     (char)(22257 ^ 22149),
                     (char)('쨑' ^ '쩾'),
                     (char)(30141 ^ 30178),
                     (char)(24681 ^ 24582),
                     (char)(21016 ^ 21098),
                     (char)('꣫' ^ 'ꢴ'),
                     (char)(17587 ^ 17616),
                     (char)(31656 ^ 31684),
                     (char)('\ue717' ^ '\ue778'),
                     (char)(26918 ^ 26965),
                     (char)(11160 ^ 11261),
                     (char)('\ueaab' ^ '\ueaf6'),
                     (char)('킭' ^ '킍'),
                     (char)('\ue7cf' ^ '\ue7f3'),
                     (char)('팞' ^ '퍷'),
                     (char)('ꏾ' ^ 'ꎚ'),
                     (char)(30991 ^ 31025)
                  }
               )
            );
            Menu var3 = var0.menu.previousMenu();

            while (true) {
               switch (var3 != null ? -747884259 : 1941670642) {
                  case -747884259:
                     label116: {
                        label97:
                        switch (var2.contains(_str_db5551(129, -664513716)) ? -497971046 : -802340950) {
                           case -802340950:
                              switch (var3.getId() != null ? 1744855267 : -652734524) {
                                 case -652734524:
                                    break label97;
                                 case 1744855267:
                                    switch (!Objects.equals(var3.getId().getKey(), var2) ? -76371472 : -1819540036) {
                                       case -1819540036:
                                          break label116;
                                       case -76371472:
                                          break label97;
                                       default:
                                          throw null;
                                    }
                                 default:
                                    throw null;
                              }
                           case -497971046:
                              switch (!Objects.equals(var3.getId(), NamespacedKey.fromString(var2)) ? -1968761074 : -1172074573) {
                                 case -1968761074:
                                    switch (-1124591160) {
                                       case -1124591160:
                                          break label97;
                                       default:
                                          throw null;
                                    }
                                 case -1172074573:
                                    break label116;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }

                        var3 = var3.previousMenu();
                        switch (2096441257) {
                           case 2096441257:
                              continue;
                           default:
                              throw null;
                        }
                     }
                  case 1941670642:
                     break;
                  default:
                     throw null;
               }

               switch (var3 != null ? -400483008 : -684055526) {
                  case -684055526:
                     var0.menu.viewer().closeInventory();
                     return;
                  case -400483008:
                     switch (_jvm_bridge_689(var1, _str_db5551(7, 840195200)) ? -1075761645 : 583243544) {
                        case -1075761645:
                           _jvm_bridge_691((String)_jvm_bridge_690(var1, _str_db5551(7, 840195200)), var3, var0.menu.loader(), var0);
                        case 583243544:
                           var3.reopen();
                           switch (-1821866599) {
                              case -1821866599:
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
         case -366658440:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_218(ExecuteContext var0, ArgumentMap var1) {
      switch ((6510 * 6511 & 1) != 0 ? -369397973 : -88176277) {
         case -369397973:
            throw null;
         case -88176277:
            Menu var2 = var0.menu.previousMenu();
            switch (var2 != null ? -1754148729 : 202814634) {
               case -1754148729:
                  switch (_jvm_bridge_692(
                        var1,
                        new String(
                           new char[]{
                              (char)(21709 ^ 21678),
                              (char)('髩' ^ '骆'),
                              (char)('쓍' ^ '쒠'),
                              (char)(5869 ^ 5760),
                              (char)(4278 ^ 4311),
                              (char)('얣' ^ '엍'),
                              (char)(9218 ^ 9318),
                              (char)('蝖' ^ '蜥')
                           }
                        )
                     )
                     ? -1371417584
                     : 555260963) {
                     case -1371417584:
                        _jvm_bridge_694(
                           (String)_jvm_bridge_693(
                              var1,
                              new String(
                                 new char[]{
                                    (char)(32090 ^ 32057),
                                    (char)(8908 ^ 8867),
                                    (char)('\ue0bd' ^ '\ue0d0'),
                                    (char)('\ueefe' ^ '\uee93'),
                                    (char)('鐣' ^ '鑂'),
                                    (char)(28351 ^ 28369),
                                    (char)(32648 ^ 32748),
                                    (char)(7431 ^ 7540)
                                 }
                              )
                           ),
                           var2,
                           var0.menu.loader(),
                           var0
                        );
                     case 555260963:
                        var2.reopen();
                        switch (620235072) {
                           case 620235072:
                              return;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case 202814634:
                  var0.menu.viewer().closeInventory();
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static void _native_api_219(ExecuteContext var0, ArgumentMap var1) {
      switch ((5561 * 5562 & 1) != 0 ? -1817520762 : -1552401039) {
         case -1817520762:
            throw null;
         case -1552401039:
            var0.menu.viewer().closeInventory();
            return;
         default:
            throw null;
      }
   }

   private static void _native_api_220(SlotContent var0, ArgumentMap var1) {
      switch ((8210 * 8211 & 1) != 0 ? 977565244 : 249881735) {
         case 249881735:
            String var2 = (String)_jvm_bridge_695(
               var1,
               new String(new char[]{(char)(23218 ^ 23234), (char)(13460 ^ 13557), (char)(6016 ^ 6130), (char)('茽' ^ '荜'), (char)(7717 ^ 7752)}),
               new String(
                  new char[]{
                     (char)('\ua6fa' ^ 'ꚯ'),
                     (char)('鮎' ^ '鯽'),
                     (char)(12375 ^ 12338),
                     (char)('먗' ^ '먭'),
                     (char)('\uee71' ^ '\uee51'),
                     (char)('螵' ^ '蟮'),
                     (char)('舢' ^ '艑'),
                     (char)('뜓' ^ '띶'),
                     (char)('먽' ^ '멉'),
                     (char)(27828 ^ 27883),
                     (char)(12564 ^ 12664),
                     (char)('诣' ^ '讌'),
                     (char)('ꨧ' ^ 'ꩄ'),
                     (char)(25763 ^ 25794),
                     (char)('\uda67' ^ '\uda0b'),
                     (char)(32183 ^ 32234),
                     (char)(9087 ^ 9055),
                     (char)('풭' ^ '풑'),
                     (char)(20467 ^ 20355),
                     (char)(12768 ^ 12673),
                     (char)('\udcfc' ^ '\udc8e'),
                     (char)('\ue408' ^ '\ue469'),
                     (char)('近' ^ '込'),
                     (char)('骾' ^ '骀'),
                     (char)(29781 ^ 29813),
                     (char)('蹉' ^ '蹵'),
                     (char)('됐' ^ '둦'),
                     (char)(20713 ^ 20616),
                     (char)('퇠' ^ '톌'),
                     (char)(11978 ^ 11967),
                     (char)(27989 ^ 27952),
                     (char)('퉉' ^ '퉷')
                  }
               )
            );
            String var3 = (String)_jvm_bridge_696(var1, _str_db5551(1, -6239135), _str_db5551(130, 968672590));
            switch (var0 == null ? -2108310326 : 1071222027) {
               case -2108310326:
                  throw new CommandMsgError(_str_db5551(131, -1745517261));
               case 1071222027:
                  var0.setPlaceholder(var2, _jvm_bridge_697(var3));
                  return;
               default:
                  throw null;
            }
         case 977565244:
            throw null;
         default:
            throw null;
      }
   }

   private static Object _native_api_221(String var0) {
      switch ((9117 * 9118 & 1) != 0 ? 1464809582 : -1678518719) {
         case -1678518719:
            return var0;
         case 1464809582:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_222(SlotContent var0, ArgumentMap var1) {
      switch ((3445 * 3446 & 1) != 0 ? 101428111 : 64435518) {
         case 64435518:
            switch (var0 == null ? 1164362370 : 1078452525) {
               case 1078452525:
                  var0.markRemoved();
                  return;
               case 1164362370:
                  throw new CommandMsgError(
                     new String(
                        new char[]{
                           (char)(19610 ^ 19649),
                           (char)('ꇕ' ^ 'ꆱ'),
                           (char)('쨕' ^ '쩼'),
                           (char)('\uea9f' ^ '\ueafa'),
                           (char)(11364 ^ 11321),
                           (char)(16395 ^ 16427),
                           (char)('틾' ^ '훊'),
                           (char)('닸' ^ '뛆'),
                           (char)('騊' ^ '鹋'),
                           (char)(17369 ^ 18331),
                           (char)(17300 ^ 18391),
                           (char)('ꁸ' ^ 'ꑇ'),
                           (char)('툆' ^ '혳'),
                           (char)(31318 ^ 32363),
                           (char)(26362 ^ 26330),
                           (char)(18391 ^ 17301),
                           (char)('좸' ^ '첆'),
                           (char)(16299 ^ 15248),
                           (char)('鍗' ^ '霛'),
                           (char)(18904 ^ 19938),
                           (char)(22854 ^ 23928),
                           (char)('锷' ^ '锗'),
                           (char)('螪' ^ '莞'),
                           (char)('蘁' ^ '舺'),
                           (char)(13087 ^ 14160),
                           (char)('\uee8e' ^ '\ueeae'),
                           (char)(20691 ^ 21740),
                           (char)(10973 ^ 11933),
                           (char)('\uefd2' ^ '\uebe7'),
                           (char)(6400 ^ 7476),
                           (char)(22757 ^ 23769),
                           (char)('蛊' ^ '苿'),
                           (char)(26329 ^ 25243),
                           (char)('뮇' ^ '뾷'),
                           (char)('뱅' ^ '뱤')
                        }
                     )
                  );
               default:
                  throw null;
            }
         case 101428111:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_223(SlotContent var0, ArgumentMap var1) {
      switch ((133 * 134 & 1) != 0 ? 1988650092 : 599175312) {
         case 599175312:
            switch (var0 == null ? 1623288683 : -1438805599) {
               case -1438805599:
                  var0.setDirty(((-1017767635 ^ -1017767636) != 0));
                  return;
               case 1623288683:
                  throw new CommandMsgError(
                     new String(
                        new char[]{
                           (char)('뀤' ^ '끿'),
                           (char)(6437 ^ 6480),
                           (char)(15224 ^ 15112),
                           (char)('\ue84b' ^ '\ue82f'),
                           (char)('\uec77' ^ '\uec16'),
                           (char)('阗' ^ '陣'),
                           (char)('騍' ^ '驨'),
                           (char)(28211 ^ 28270),
                           (char)(16174 ^ 16142),
                           (char)('\uea8d' ^ '\ueeb9'),
                           (char)(27421 ^ 28451),
                           (char)(15235 ^ 16322),
                           (char)(23481 ^ 24571),
                           (char)('\ue3c6' ^ '\ue785'),
                           (char)('겼' ^ 'ꢃ'),
                           (char)(4541 ^ 5512),
                           (char)('뤤' ^ '봙'),
                           (char)(14481 ^ 14513),
                           (char)(31771 ^ 30809),
                           (char)(25548 ^ 26610),
                           (char)(8797 ^ 9830),
                           (char)(31928 ^ 30964),
                           (char)(19349 ^ 20399),
                           (char)('\ue07c' ^ '\ue442'),
                           (char)('誇' ^ '誧'),
                           (char)('ꐽ' ^ 'ꀉ'),
                           (char)('\uebc5' ^ '\ueffe'),
                           (char)('강' ^ 'ꡚ'),
                           (char)(24447 ^ 24415),
                           (char)('臊' ^ '藵'),
                           (char)('뚴' ^ '담'),
                           (char)('\ue540' ^ '\ue175'),
                           (char)('舲' ^ '蘆'),
                           (char)(17400 ^ 18372),
                           (char)('쐨' ^ '쀝'),
                           (char)('鲒' ^ '飐'),
                           (char)('\ua9ce' ^ '귾'),
                           (char)(13288 ^ 13257)
                        }
                     )
                  );
               default:
                  throw null;
            }
         case 1988650092:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_224(SlotContent var0, ArgumentMap var1) {
      switch ((9667 * 9668 & 1) != 0 ? -680513530 : -576361905) {
         case -680513530:
            throw null;
         case -576361905:
            switch (var0 == null ? 24662768 : -1790413143) {
               case -1790413143:
                  var0.setDirty(((-175190506 + 175190507) != 0));
                  return;
               case 24662768:
                  throw new CommandMsgError(
                     new String(
                        new char[]{
                           (char)('ꥁ' ^ 'ꤚ'),
                           (char)('螃' ^ '蟱'),
                           (char)(15696 ^ 15669),
                           (char)(8033 ^ 7939),
                           (char)('萕' ^ '葠'),
                           (char)('酘' ^ '鄱'),
                           (char)('蝠' ^ '蜌'),
                           (char)(28218 ^ 28254),
                           (char)(28825 ^ 28868),
                           (char)(31607 ^ 31575),
                           (char)(23762 ^ 22758),
                           (char)(22832 ^ 23822),
                           (char)('\ue808' ^ '\uec49'),
                           (char)(21896 ^ 20938),
                           (char)(14179 ^ 13088),
                           (char)('騡' ^ '鸞'),
                           (char)(21218 ^ 22231),
                           (char)('ꮉ' ^ '꾴'),
                           (char)('돚' ^ '돺'),
                           (char)(19966 ^ 18876),
                           (char)(22661 ^ 23739),
                           (char)(31372 ^ 32439),
                           (char)(16930 ^ 18030),
                           (char)(18422 ^ 17356),
                           (char)(23209 ^ 24215),
                           (char)('艒' ^ '色'),
                           (char)('ꝡ' ^ 'ꍕ'),
                           (char)('ꨤ' ^ '긟'),
                           (char)(9715 ^ 8636),
                           (char)('\ueca5' ^ '\uec85'),
                           (char)(10955 ^ 12020),
                           (char)('鶷' ^ '駷'),
                           (char)('\uee14' ^ '\uea21'),
                           (char)(5698 ^ 4726),
                           (char)('阘' ^ '鈤'),
                           (char)('뗌' ^ '뇹'),
                           (char)(13271 ^ 14229),
                           (char)('\ude77' ^ '\uda47'),
                           (char)('\ue1ea' ^ '\ue1cb')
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

   private static SlotContent _native_api_225(ExecuteContext var0) {
      switch ((1515 * 1516 & 1) != 0 ? 725333463 : 1451817591) {
         case 725333463:
            throw null;
         case 1451817591:
            return var0.item;
         default:
            throw null;
      }
   }

   private static Void _native_api_226(ExecuteContext var0) {
      switch ((9037 * 9038 & 1) != 0 ? 1108360064 : 649491772) {
         case 649491772:
            return null;
         case 1108360064:
            throw null;
         default:
            throw null;
      }
   }

   private static Player _native_api_227(ExecuteContext var0) {
      switch ((1185 * 1186 & 1) != 0 ? 682806416 : -1316773644) {
         case -1316773644:
            return var0.menu.viewer();
         case 682806416:
            throw null;
         default:
            throw null;
      }
   }

   private static CommandExecutor _jvm_bridge_228() {
      return (var0, var1) -> _native_api_224(var0, var1);
   }

   private static CommandExecutor _jvm_bridge_229() {
      return (var0, var1) -> _native_api_223(var0, var1);
   }

   private static CommandExecutor _jvm_bridge_230() {
      return (var0, var1) -> _native_api_222(var0, var1);
   }

   private static CommandExecutor _jvm_bridge_231() {
      return (var0, var1) -> _native_api_220(var0, var1);
   }

   private static CommandExecutor _jvm_bridge_232() {
      return (var0, var1) -> _native_api_219(var0, var1);
   }

   private static CommandExecutor _jvm_bridge_233() {
      return (var0, var1) -> _native_api_218(var0, var1);
   }

   private static CommandExecutor _jvm_bridge_234() {
      return (var0, var1) -> _native_api_217(var0, var1);
   }

   private static CommandExecutor _jvm_bridge_235() {
      return (var0, var1) -> _native_api_216(var0, var1);
   }

   private static CommandExecutor _jvm_bridge_236() {
      return (var0, var1) -> _native_api_215(var0, var1);
   }

   private static Function2 _jvm_bridge_237() {
      return (var0, var1) -> _native_api_213(var0, var1);
   }

   private static Function2 _jvm_bridge_238() {
      return (var0, var1) -> _native_api_212(var0, var1);
   }

   private static Function2 _jvm_bridge_239() {
      return (var0, var1) -> _native_api_210(var0, var1);
   }

   private static CommandExecutor _jvm_bridge_240() {
      return (var0, var1) -> _native_api_209(var0, var1);
   }

   private static CommandExecutor _jvm_bridge_241() {
      return (var0, var1) -> _native_api_208(var0, var1);
   }

   private static CommandExecutor _jvm_bridge_242() {
      return (var0, var1) -> _native_api_206(var0, var1);
   }

   private static CommandExecutor _jvm_bridge_243() {
      return (var0, var1) -> _native_api_205(var0, var1);
   }

   private static CommandExecutor _jvm_bridge_244() {
      return (var0, var1) -> _native_api_204(var0, var1);
   }

   private static CommandExecutor _jvm_bridge_245() {
      return (var0, var1) -> _native_api_203(var0, var1);
   }

   private static CommandExecutor _jvm_bridge_246() {
      return (var0, var1) -> _native_api_202(var0, var1);
   }

   private static CommandExecutor _jvm_bridge_247() {
      return (var0, var1) -> _native_api_201(var0, var1);
   }

   private static CommandExecutor _jvm_bridge_248() {
      return (var0, var1) -> _native_api_200(var0, var1);
   }

   private static CommandExecutor _jvm_bridge_249() {
      return (var0, var1) -> _native_api_198(var0, var1);
   }

   private static CommandExecutor _jvm_bridge_250() {
      return (var0, var1) -> _native_api_197(var0, var1);
   }

   private static CommandExecutor _jvm_bridge_251() {
      return (var0, var1) -> _native_api_195(var0, var1);
   }

   private static CommandExecutor _jvm_bridge_252() {
      return (var0, var1) -> _native_api_193(var0, var1);
   }

   private static CommandExecutor _jvm_bridge_253() {
      return (var0, var1) -> _native_api_192(var0, var1);
   }

   private static CommandExecutor _jvm_bridge_254() {
      return (var0, var1) -> _native_api_191(var0, var1);
   }

   private static CommandExecutor _jvm_bridge_255() {
      return (var0, var1) -> _native_api_190(var0, var1);
   }

   private static Supplier _jvm_bridge_256() {
      return MenuCommands::getCommands;
   }

   private static CommandExecutor _jvm_bridge_257() {
      return (var0, var1) -> _native_api_187(var0, var1);
   }

   private static CommandExecutor _jvm_bridge_258() {
      return (var0, var1) -> _native_api_186(var0, var1);
   }

   private static CommandExecutor _jvm_bridge_259() {
      return (var0, var1) -> _native_api_185(var0, var1);
   }

   private static CommandExecutor _jvm_bridge_260() {
      return (var0, var1) -> _native_api_184(var0, var1);
   }

   private static CommandExecutor _jvm_bridge_261() {
      return (var0, var1) -> _native_api_183(var0, var1);
   }

   private static CommandExecutor _jvm_bridge_262() {
      return (var0, var1) -> _native_api_182(var0, var1);
   }

   private static CommandExecutor _jvm_bridge_263() {
      return (var0, var1) -> _native_api_181(var0, var1);
   }

   private static CommandExecutor _jvm_bridge_264() {
      return (var0, var1) -> _native_api_180(var0, var1);
   }

   private static CommandExecutor _jvm_bridge_265() {
      return (var0, var1) -> _native_api_179(var0, var1);
   }

   private static CommandExecutor _jvm_bridge_266() {
      return (var0, var1) -> _native_api_178(var0, var1);
   }

   private static CommandExecutor _jvm_bridge_267() {
      return (var0, var1) -> _native_api_177(var0, var1);
   }

   private static CommandExecutor _jvm_bridge_268() {
      return (var0, var1) -> _native_api_176(var0, var1);
   }

   private static CommandExecutor _jvm_bridge_269() {
      return (var0, var1) -> _native_api_175(var0, var1);
   }

   private static CommandExecutor _jvm_bridge_270() {
      return (var0, var1) -> _native_api_174(var0, var1);
   }

   private static CommandExecutor _jvm_bridge_271() {
      return (var0, var1) -> _native_api_173(var0, var1);
   }

   private static CommandExecutor _jvm_bridge_272() {
      return (var0, var1) -> _native_api_172(var0, var1);
   }

   private static CommandExecutor _jvm_bridge_273() {
      return (var0, var1) -> _native_api_171(var0, var1);
   }

   private static CommandExecutor _jvm_bridge_274() {
      return (var0, var1) -> _native_api_170(var0, var1);
   }

   private static CommandExecutor _jvm_bridge_275() {
      return (var0, var1) -> _native_api_169(var0, var1);
   }

   private static CommandExecutor _jvm_bridge_276(int var0) {
      return (var1, var2) -> _native_api_168(var0, var1, var2);
   }

   private static CommandExecutor _jvm_bridge_277(int var0) {
      return (var1, var2) -> _native_api_167(var0, var1, var2);
   }

   private static CommandExecutor _jvm_bridge_278(int var0) {
      return (var1, var2) -> _native_api_166(var0, var1, var2);
   }

   private static CommandExecutor _jvm_bridge_279(int var0) {
      return (var1, var2) -> _native_api_165(var0, var1, var2);
   }

   private static CommandExecutor _jvm_bridge_280(int var0) {
      return (var1, var2) -> _native_api_164(var0, var1, var2);
   }

   private static Runnable _jvm_bridge_281(RunnableCommand var0, ExecuteContext var1) {
      return () -> _native_api_188(var0, var1);
   }

   private static Function _jvm_bridge_282() {
      return var0 -> _native_api_189(var0);
   }

   private static BiConsumer _jvm_bridge_283(Menu var0) {
      return var0::addArgument;
   }

   private static Consumer _jvm_bridge_284(Component var0) {
      return var1 -> _native_api_194(var0, var1);
   }

   private static Consumer _jvm_bridge_285(Title var0) {
      return var1 -> _native_api_196(var0, var1);
   }

   private static Consumer _jvm_bridge_286(Component var0) {
      return var1 -> _native_api_199(var0, var1);
   }

   private static Consumer _jvm_bridge_287(Component var0) {
      return var1 -> _native_api_207(var0, var1);
   }

   private static BiConsumer _jvm_bridge_288(Menu var0) {
      return (var1, var2) -> _native_api_211(var0, var1, var2);
   }

   private static BiConsumer _jvm_bridge_289(Menu var0) {
      return var0::addArgument;
   }

   private static BiConsumer _jvm_bridge_290(Menu var0) {
      return (var1, var2) -> _native_api_214(var0, var1, var2);
   }

   private static Supplier _jvm_bridge_291(String var0) {
      return () -> _native_api_221(var0);
   }

   private static Function _jvm_bridge_292() {
      return var0 -> _native_api_227(var0);
   }

   private static Function _jvm_bridge_293() {
      return var0 -> _native_api_226(var0);
   }

   private static Function _jvm_bridge_294() {
      return var0 -> _native_api_225(var0);
   }

   private static Command _jvm_bridge_295() {
      return _f_de2925();
   }

   private static CommandExecutor _jvm_bridge_296() {
      return _lambda_bridge_74();
   }

   private static Command _jvm_bridge_297(Command var0, CommandExecutor var1) {
      return var0.executor(var1);
   }

   private static Command _jvm_bridge_298(Command var0, Command var1) {
      return var0.sub(var1);
   }

   private static CommandExecutor _jvm_bridge_299() {
      return _lambda_bridge_75();
   }

   private static Command _jvm_bridge_300(Command var0, CommandExecutor var1) {
      return var0.executor(var1);
   }

   private static Command _jvm_bridge_301(Command var0, Command var1) {
      return var0.sub(var1);
   }

   private static CommandExecutor _jvm_bridge_302() {
      return _lambda_bridge_76();
   }

   private static Command _jvm_bridge_303(Command var0, CommandExecutor var1) {
      return var0.executor(var1);
   }

   private static Command _jvm_bridge_304(Command var0, Command var1) {
      return var0.sub(var1);
   }

   private static Command _jvm_bridge_305(Command var0, Argument var1) {
      return var0.argument(var1);
   }

   private static Command _jvm_bridge_306(Command var0, Argument var1) {
      return var0.argument(var1);
   }

   private static CommandExecutor _jvm_bridge_307() {
      return _lambda_bridge_77();
   }

   private static Command _jvm_bridge_308(Command var0, CommandExecutor var1) {
      return var0.executor(var1);
   }

   private static Command _jvm_bridge_309(Command var0, Command var1) {
      return var0.sub(var1);
   }

   private static Command _jvm_bridge_310(Command var0, String[] var1) {
      return var0.aliases(var1);
   }

   private static CommandExecutor _jvm_bridge_311() {
      return _lambda_bridge_78();
   }

   private static Command _jvm_bridge_312(Command var0, CommandExecutor var1) {
      return var0.executor(var1);
   }

   private static Command _jvm_bridge_313(Command var0, Command var1) {
      return var0.sub(var1);
   }

   private static Command _jvm_bridge_314(Command var0, String[] var1) {
      return var0.aliases(var1);
   }

   private static Command _jvm_bridge_315(Command var0, Argument var1) {
      return var0.argument(var1);
   }

   private static CommandExecutor _jvm_bridge_316() {
      return _lambda_bridge_79();
   }

   private static Command _jvm_bridge_317(Command var0, CommandExecutor var1) {
      return var0.executor(var1);
   }

   private static Command _jvm_bridge_318(Command var0, Command var1) {
      return var0.sub(var1);
   }

   private static Command _jvm_bridge_319(Command var0, String[] var1) {
      return var0.aliases(var1);
   }

   private static Command _jvm_bridge_320(Command var0, Argument var1) {
      return var0.argument(var1);
   }

   private static Command _jvm_bridge_321(Command var0, Argument var1) {
      return var0.argument(var1);
   }

   private static CommandExecutor _jvm_bridge_322() {
      return _lambda_bridge_80();
   }

   private static Command _jvm_bridge_323(Command var0, CommandExecutor var1) {
      return var0.executor(var1);
   }

   private static Command _jvm_bridge_324(Command var0, Command var1) {
      return var0.sub(var1);
   }

   private static Command _jvm_bridge_325(Command var0, String[] var1) {
      return var0.aliases(var1);
   }

   private static Command _jvm_bridge_326(Command var0, Argument var1) {
      return var0.argument(var1);
   }

   private static CommandExecutor _jvm_bridge_327() {
      return _lambda_bridge_81();
   }

   private static Command _jvm_bridge_328(Command var0, CommandExecutor var1) {
      return var0.executor(var1);
   }

   private static Command _jvm_bridge_329(Command var0, Command var1) {
      return var0.sub(var1);
   }

   private static Command _jvm_bridge_330(Command var0, String[] var1) {
      return var0.aliases(var1);
   }

   private static Command _jvm_bridge_331(Command var0, Argument var1) {
      return var0.argument(var1);
   }

   private static Command _jvm_bridge_332(Command var0, Argument var1) {
      return var0.argument(var1);
   }

   private static CommandExecutor _jvm_bridge_333() {
      return _lambda_bridge_82();
   }

   private static Command _jvm_bridge_334(Command var0, CommandExecutor var1) {
      return var0.executor(var1);
   }

   private static Command _jvm_bridge_335(Command var0, Command var1) {
      return var0.sub(var1);
   }

   private static Function2 _jvm_bridge_336() {
      return _lambda_bridge_83();
   }

   private static Command _jvm_bridge_337(Command var0, Argument var1, Function2 var2) {
      return var0.executor(var1, var2);
   }

   private static Command _jvm_bridge_338(Command var0, Command var1) {
      return var0.sub(var1);
   }

   private static Function2 _jvm_bridge_339() {
      return _lambda_bridge_84();
   }

   private static Command _jvm_bridge_340(Command var0, Argument var1, Function2 var2) {
      return var0.executor(var1, var2);
   }

   private static Command _jvm_bridge_341(Command var0, Command var1) {
      return var0.sub(var1);
   }

   private static Function2 _jvm_bridge_342() {
      return _lambda_bridge_85();
   }

   private static Command _jvm_bridge_343(Command var0, Argument var1, Function2 var2) {
      return var0.executor(var1, var2);
   }

   private static Command _jvm_bridge_344(Command var0, Command var1) {
      return var0.sub(var1);
   }

   private static Command _jvm_bridge_345(Command var0, String[] var1) {
      return var0.aliases(var1);
   }

   private static Command _jvm_bridge_346(Command var0, Argument var1) {
      return var0.argument(var1);
   }

   private static Command _jvm_bridge_347(Command var0, Argument var1) {
      return var0.argument(var1);
   }

   private static CommandExecutor _jvm_bridge_348() {
      return _lambda_bridge_86();
   }

   private static Command _jvm_bridge_349(Command var0, CommandExecutor var1) {
      return var0.executor(var1);
   }

   private static Command _jvm_bridge_350(Command var0, Command var1) {
      return var0.sub(var1);
   }

   private static Command _jvm_bridge_351(Command var0, String[] var1) {
      return var0.aliases(var1);
   }

   private static CommandExecutor _jvm_bridge_352() {
      return _lambda_bridge_87();
   }

   private static Command _jvm_bridge_353(Command var0, CommandExecutor var1) {
      return var0.executor(var1);
   }

   private static Command _jvm_bridge_354(Command var0, Command var1) {
      return var0.sub(var1);
   }

   private static Command _jvm_bridge_355(Command var0, String[] var1) {
      return var0.aliases(var1);
   }

   private static Command _jvm_bridge_356(Command var0, Argument var1) {
      return var0.argument(var1);
   }

   private static CommandExecutor _jvm_bridge_357() {
      return _lambda_bridge_88();
   }

   private static Command _jvm_bridge_358(Command var0, CommandExecutor var1) {
      return var0.executor(var1);
   }

   private static Command _jvm_bridge_359(Command var0, Command var1) {
      return var0.sub(var1);
   }

   private static Command _jvm_bridge_360(Command var0, String[] var1) {
      return var0.aliases(var1);
   }

   private static Command _jvm_bridge_361(Command var0, Argument var1) {
      return var0.argument(var1);
   }

   private static CommandExecutor _jvm_bridge_362() {
      return _lambda_bridge_89();
   }

   private static Command _jvm_bridge_363(Command var0, CommandExecutor var1) {
      return var0.executor(var1);
   }

   private static Command _jvm_bridge_364(Command var0, Command var1) {
      return var0.sub(var1);
   }

   private static Command _jvm_bridge_365(Command var0, String[] var1) {
      return var0.aliases(var1);
   }

   private static Command _jvm_bridge_366(Command var0, Argument var1) {
      return var0.argument(var1);
   }

   private static CommandExecutor _jvm_bridge_367() {
      return _lambda_bridge_90();
   }

   private static Command _jvm_bridge_368(Command var0, CommandExecutor var1) {
      return var0.executor(var1);
   }

   private static Command _jvm_bridge_369(Command var0, Command var1) {
      return var0.sub(var1);
   }

   private static Command _jvm_bridge_370(Command var0, String[] var1) {
      return var0.aliases(var1);
   }

   private static Command _jvm_bridge_371(Command var0, Argument var1) {
      return var0.argument(var1);
   }

   private static CommandExecutor _jvm_bridge_372() {
      return _lambda_bridge_91();
   }

   private static Command _jvm_bridge_373(Command var0, CommandExecutor var1) {
      return var0.executor(var1);
   }

   private static Command _jvm_bridge_374(Command var0, Command var1) {
      return var0.sub(var1);
   }

   private static Command _jvm_bridge_375(Command var0, String[] var1) {
      return var0.aliases(var1);
   }

   private static Command _jvm_bridge_376(Command var0, Argument var1) {
      return var0.argument(var1);
   }

   private static Command _jvm_bridge_377(Command var0, Argument var1) {
      return var0.argument(var1);
   }

   private static Command _jvm_bridge_378(Command var0, Argument var1) {
      return var0.argument(var1);
   }

   private static CommandExecutor _jvm_bridge_379() {
      return _lambda_bridge_92();
   }

   private static Command _jvm_bridge_380(Command var0, CommandExecutor var1) {
      return var0.executor(var1);
   }

   private static Command _jvm_bridge_381(Command var0, Command var1) {
      return var0.sub(var1);
   }

   private static Command _jvm_bridge_382(Command var0, String[] var1) {
      return var0.aliases(var1);
   }

   private static Command _jvm_bridge_383(Command var0, Argument var1) {
      return var0.argument(var1);
   }

   private static CommandExecutor _jvm_bridge_384() {
      return _lambda_bridge_93();
   }

   private static Command _jvm_bridge_385(Command var0, CommandExecutor var1) {
      return var0.executor(var1);
   }

   private static Command _jvm_bridge_386(Command var0, Command var1) {
      return var0.sub(var1);
   }

   private static Command _jvm_bridge_387(Command var0, String[] var1) {
      return var0.aliases(var1);
   }

   private static Command _jvm_bridge_388(Command var0, Argument var1) {
      return var0.argument(var1);
   }

   private static CommandExecutor _jvm_bridge_389() {
      return _lambda_bridge_94();
   }

   private static Command _jvm_bridge_390(Command var0, CommandExecutor var1) {
      return var0.executor(var1);
   }

   private static Command _jvm_bridge_391(Command var0, Command var1) {
      return var0.sub(var1);
   }

   private static Command _jvm_bridge_392(Command var0, String[] var1) {
      return var0.aliases(var1);
   }

   private static Command _jvm_bridge_393(Command var0, Argument var1) {
      return var0.argument(var1);
   }

   private static CommandExecutor _jvm_bridge_394() {
      return _lambda_bridge_95();
   }

   private static Command _jvm_bridge_395(Command var0, CommandExecutor var1) {
      return var0.executor(var1);
   }

   private static Command _jvm_bridge_396(Command var0, Command var1) {
      return var0.sub(var1);
   }

   private static Command _jvm_bridge_397(Command var0, String[] var1) {
      return var0.aliases(var1);
   }

   private static Command _jvm_bridge_398(Command var0, Argument var1) {
      return var0.argument(var1);
   }

   private static Command _jvm_bridge_399(Command var0, Argument var1) {
      return var0.argument(var1);
   }

   private static Command _jvm_bridge_400(Command var0, Argument var1) {
      return var0.argument(var1);
   }

   private static Command _jvm_bridge_401(Command var0, Argument var1) {
      return var0.argument(var1);
   }

   private static CommandExecutor _jvm_bridge_402() {
      return _lambda_bridge_96();
   }

   private static Command _jvm_bridge_403(Command var0, CommandExecutor var1) {
      return var0.executor(var1);
   }

   private static Command _jvm_bridge_404(Command var0, Command var1) {
      return var0.sub(var1);
   }

   private static Command _jvm_bridge_405(Command var0, String[] var1) {
      return var0.aliases(var1);
   }

   private static Command _jvm_bridge_406(Command var0, Argument var1) {
      return var0.argument(var1);
   }

   private static Command _jvm_bridge_407(Command var0, Argument var1) {
      return var0.argument(var1);
   }

   private static Command _jvm_bridge_408(Command var0, Argument var1) {
      return var0.argument(var1);
   }

   private static Command _jvm_bridge_409(Command var0, Argument var1) {
      return var0.argument(var1);
   }

   private static CommandExecutor _jvm_bridge_410() {
      return _lambda_bridge_97();
   }

   private static Command _jvm_bridge_411(Command var0, CommandExecutor var1) {
      return var0.executor(var1);
   }

   private static Command _jvm_bridge_412(Command var0, Command var1) {
      return var0.sub(var1);
   }

   private static Command _jvm_bridge_413(Command var0, String[] var1) {
      return var0.aliases(var1);
   }

   private static Command _jvm_bridge_414(Command var0, Argument var1) {
      return var0.argument(var1);
   }

   private static CommandExecutor _jvm_bridge_415() {
      return _lambda_bridge_98();
   }

   private static Command _jvm_bridge_416(Command var0, CommandExecutor var1) {
      return var0.executor(var1);
   }

   private static Command _jvm_bridge_417(Command var0, Command var1) {
      return var0.sub(var1);
   }

   private static Command _jvm_bridge_418(Command var0, String[] var1) {
      return var0.aliases(var1);
   }

   private static CommandExecutor _jvm_bridge_419() {
      return _lambda_bridge_99();
   }

   private static Command _jvm_bridge_420(Command var0, CommandExecutor var1) {
      return var0.executor(var1);
   }

   private static Command _jvm_bridge_421(Command var0, Command var1) {
      return var0.sub(var1);
   }

   private static Command _jvm_bridge_422(Command var0, String[] var1) {
      return var0.aliases(var1);
   }

   private static Command _jvm_bridge_423(Command var0, Argument var1) {
      return var0.argument(var1);
   }

   private static Command _jvm_bridge_424(Command var0, Argument var1) {
      return var0.argument(var1);
   }

   private static CommandExecutor _jvm_bridge_425() {
      return _lambda_bridge_100();
   }

   private static Command _jvm_bridge_426(Command var0, CommandExecutor var1) {
      return var0.executor(var1);
   }

   private static Command _jvm_bridge_427(Command var0, Command var1) {
      return var0.sub(var1);
   }

   private static Command _jvm_bridge_428(Command var0, String[] var1) {
      return var0.aliases(var1);
   }

   private static Command _jvm_bridge_429(Command var0, Argument var1) {
      return var0.argument(var1);
   }

   private static CommandExecutor _jvm_bridge_430() {
      return _lambda_bridge_101();
   }

   private static Command _jvm_bridge_431(Command var0, CommandExecutor var1) {
      return var0.executor(var1);
   }

   private static Command _jvm_bridge_432(Command var0, Command var1) {
      return var0.sub(var1);
   }

   private static Command _jvm_bridge_433(Command var0, String[] var1) {
      return var0.aliases(var1);
   }

   private static Command _jvm_bridge_434(Command var0, Argument var1) {
      return var0.argument(var1);
   }

   private static Supplier _jvm_bridge_435() {
      return _lambda_bridge_102();
   }

   private static Command _jvm_bridge_436(Command var0, Argument var1) {
      return var0.argument(var1);
   }

   private static CommandExecutor _jvm_bridge_437() {
      return _lambda_bridge_103();
   }

   private static Command _jvm_bridge_438(Command var0, CommandExecutor var1) {
      return var0.executor(var1);
   }

   private static Command _jvm_bridge_439(Command var0, Command var1) {
      return var0.sub(var1);
   }

   private static Command _jvm_bridge_440(Command var0, String[] var1) {
      return var0.aliases(var1);
   }

   private static CommandExecutor _jvm_bridge_441() {
      return _lambda_bridge_104();
   }

   private static Command _jvm_bridge_442(Command var0, CommandExecutor var1) {
      return var0.executor(var1);
   }

   private static Command _jvm_bridge_443(Command var0, Command var1) {
      return var0.sub(var1);
   }

   private static Command _jvm_bridge_444(Command var0, String[] var1) {
      return var0.aliases(var1);
   }

   private static Command _jvm_bridge_445(Command var0, Argument var1) {
      return var0.argument(var1);
   }

   private static CommandExecutor _jvm_bridge_446() {
      return _lambda_bridge_105();
   }

   private static Command _jvm_bridge_447(Command var0, CommandExecutor var1) {
      return var0.executor(var1);
   }

   private static Command _jvm_bridge_448(Command var0, Command var1) {
      return var0.sub(var1);
   }

   private static Command _jvm_bridge_449(Command var0, String[] var1) {
      return var0.aliases(var1);
   }

   private static CommandExecutor _jvm_bridge_450() {
      return _lambda_bridge_106();
   }

   private static Command _jvm_bridge_451(Command var0, CommandExecutor var1) {
      return var0.executor(var1);
   }

   private static Command _jvm_bridge_452(Command var0, Command var1) {
      return var0.sub(var1);
   }

   private static Command _jvm_bridge_453(Command var0, String[] var1) {
      return var0.aliases(var1);
   }

   private static CommandExecutor _jvm_bridge_454() {
      return _lambda_bridge_107();
   }

   private static Command _jvm_bridge_455(Command var0, CommandExecutor var1) {
      return var0.executor(var1);
   }

   private static Command _jvm_bridge_456(Command var0, Command var1) {
      return var0.sub(var1);
   }

   private static Command _jvm_bridge_457(Command var0, String[] var1) {
      return var0.aliases(var1);
   }

   private static CommandExecutor _jvm_bridge_458() {
      return _lambda_bridge_108();
   }

   private static Command _jvm_bridge_459(Command var0, CommandExecutor var1) {
      return var0.executor(var1);
   }

   private static Command _jvm_bridge_460(Command var0, Command var1) {
      return var0.sub(var1);
   }

   private static Command _jvm_bridge_461(Command var0, String[] var1) {
      return var0.aliases(var1);
   }

   private static Command _jvm_bridge_462(Command var0, Argument var1) {
      return var0.argument(var1);
   }

   private static CommandExecutor _jvm_bridge_463() {
      return _lambda_bridge_109();
   }

   private static Command _jvm_bridge_464(Command var0, CommandExecutor var1) {
      return var0.executor(var1);
   }

   private static Command _jvm_bridge_465(Command var0, Command var1) {
      return var0.sub(var1);
   }

   private static Command _jvm_bridge_466(Command var0, String[] var1) {
      return var0.aliases(var1);
   }

   private static Command _jvm_bridge_467(Command var0, Argument var1) {
      return var0.argument(var1);
   }

   private static CommandExecutor _jvm_bridge_468() {
      return _lambda_bridge_110();
   }

   private static Command _jvm_bridge_469(Command var0, CommandExecutor var1) {
      return var0.executor(var1);
   }

   private static Command _jvm_bridge_470(Command var0, Command var1) {
      return var0.sub(var1);
   }

   private static Command _jvm_bridge_471(Command var0, String[] var1) {
      return var0.aliases(var1);
   }

   private static Command _jvm_bridge_472(Command var0, Argument var1) {
      return var0.argument(var1);
   }

   private static CommandExecutor _jvm_bridge_473() {
      return _lambda_bridge_111();
   }

   private static Command _jvm_bridge_474(Command var0, CommandExecutor var1) {
      return var0.executor(var1);
   }

   private static Command _jvm_bridge_475(Command var0, Command var1) {
      return var0.sub(var1);
   }

   private static Command _jvm_bridge_476(Command var0, String[] var1) {
      return var0.aliases(var1);
   }

   private static Command _jvm_bridge_477(Command var0, Argument var1) {
      return var0.argument(var1);
   }

   private static CommandExecutor _jvm_bridge_478() {
      return _lambda_bridge_112();
   }

   private static Command _jvm_bridge_479(Command var0, CommandExecutor var1) {
      return var0.executor(var1);
   }

   private static Command _jvm_bridge_480(Command var0, Command var1) {
      return var0.sub(var1);
   }

   private static Command _jvm_bridge_481(Command var0, String[] var1) {
      return var0.aliases(var1);
   }

   private static Command _jvm_bridge_482(Command var0, Argument var1) {
      return var0.argument(var1);
   }

   private static CommandExecutor _jvm_bridge_483() {
      return _lambda_bridge_113();
   }

   private static Command _jvm_bridge_484(Command var0, CommandExecutor var1) {
      return var0.executor(var1);
   }

   private static Command _jvm_bridge_485(Command var0, Command var1) {
      return var0.sub(var1);
   }

   private static Command _jvm_bridge_486(Command var0, String[] var1) {
      return var0.aliases(var1);
   }

   private static Command _jvm_bridge_487(Command var0, Argument var1) {
      return var0.argument(var1);
   }

   private static CommandExecutor _jvm_bridge_488() {
      return _lambda_bridge_114();
   }

   private static Command _jvm_bridge_489(Command var0, CommandExecutor var1) {
      return var0.executor(var1);
   }

   private static Command _jvm_bridge_490(Command var0, Command var1) {
      return var0.sub(var1);
   }

   private static Command _jvm_bridge_491(Command var0, String[] var1) {
      return var0.aliases(var1);
   }

   private static Command _jvm_bridge_492(Command var0, Argument var1) {
      return var0.argument(var1);
   }

   private static CommandExecutor _jvm_bridge_493() {
      return _lambda_bridge_115();
   }

   private static Command _jvm_bridge_494(Command var0, CommandExecutor var1) {
      return var0.executor(var1);
   }

   private static Command _jvm_bridge_495(Command var0, Command var1) {
      return var0.sub(var1);
   }

   private static Command _jvm_bridge_496(Command var0, String[] var1) {
      return var0.aliases(var1);
   }

   private static Command _jvm_bridge_497(Command var0, Argument var1) {
      return var0.argument(var1);
   }

   private static CommandExecutor _jvm_bridge_498() {
      return _lambda_bridge_116();
   }

   private static Command _jvm_bridge_499(Command var0, CommandExecutor var1) {
      return var0.executor(var1);
   }

   private static Command _jvm_bridge_500(Command var0, Command var1) {
      return var0.sub(var1);
   }

   private static Command _jvm_bridge_501(Command var0, String[] var1) {
      return var0.aliases(var1);
   }

   private static Command _jvm_bridge_502(Command var0, Argument var1) {
      return var0.argument(var1);
   }

   private static CommandExecutor _jvm_bridge_503() {
      return _lambda_bridge_117();
   }

   private static Command _jvm_bridge_504(Command var0, CommandExecutor var1) {
      return var0.executor(var1);
   }

   private static Command _jvm_bridge_505(Command var0, Command var1) {
      return var0.sub(var1);
   }

   private static CommandExecutor _jvm_bridge_506() {
      return _lambda_bridge_118();
   }

   private static Command _jvm_bridge_507(Command var0, CommandExecutor var1) {
      return var0.executor(var1);
   }

   private static Command _jvm_bridge_508(Command var0, Command var1) {
      return var0.sub(var1);
   }

   private static CommandExecutor _jvm_bridge_509() {
      return _lambda_bridge_119();
   }

   private static Command _jvm_bridge_510(Command var0, CommandExecutor var1) {
      return var0.executor(var1);
   }

   private static Command _jvm_bridge_511(Command var0, Command var1) {
      return var0.sub(var1);
   }

   private static CommandExecutor _jvm_bridge_512() {
      return _lambda_bridge_120();
   }

   private static Command _jvm_bridge_513(Command var0, CommandExecutor var1) {
      return var0.executor(var1);
   }

   private static Command _jvm_bridge_514(Command var0, Command var1) {
      return var0.sub(var1);
   }

   private static Command _jvm_bridge_515(Command var0, Argument var1) {
      return var0.argument(var1);
   }

   private static CommandExecutor _jvm_bridge_516() {
      return _lambda_bridge_121();
   }

   private static Command _jvm_bridge_517(Command var0, CommandExecutor var1) {
      return var0.executor(var1);
   }

   private static Command _jvm_bridge_518(Command var0, Command var1) {
      return var0.sub(var1);
   }

   private static Command _jvm_bridge_519(Command var0, Command var1) {
      return var0.sub(var1);
   }

   private static Command _jvm_bridge_520(Command var0, String[] var1) {
      return var0.aliases(var1);
   }

   private static Command _jvm_bridge_521(int var0) {
      return createLayerCommands(var0);
   }

   private static Command _jvm_bridge_522(Command var0, Command var1) {
      return var0.sub(var1);
   }

   private static Command _jvm_bridge_523(Command var0, Command var1) {
      return var0.sub(var1);
   }

   private static Command _jvm_bridge_524(Command var0, String[] var1) {
      return var0.aliases(var1);
   }

   private static Command _jvm_bridge_525(Command var0, Argument var1) {
      return var0.argument(var1);
   }

   private static Command _jvm_bridge_526(Command var0, Argument var1) {
      return var0.argument(var1);
   }

   private static Command _jvm_bridge_527(Command var0, Argument var1) {
      return var0.argument(var1);
   }

   private static CommandExecutor _jvm_bridge_528(int var0) {
      return _lambda_bridge_122(var0);
   }

   private static Command _jvm_bridge_529(Command var0, CommandExecutor var1) {
      return var0.executor(var1);
   }

   private static Command _jvm_bridge_530(Command var0, Command var1) {
      return var0.sub(var1);
   }

   private static Command _jvm_bridge_531(Command var0, String[] var1) {
      return var0.aliases(var1);
   }

   private static Command _jvm_bridge_532(Command var0, Argument var1) {
      return var0.argument(var1);
   }

   private static Command _jvm_bridge_533(Command var0, Argument var1) {
      return var0.argument(var1);
   }

   private static Command _jvm_bridge_534(Command var0, Argument var1) {
      return var0.argument(var1);
   }

   private static CommandExecutor _jvm_bridge_535(int var0) {
      return _lambda_bridge_123(var0);
   }

   private static Command _jvm_bridge_536(Command var0, CommandExecutor var1) {
      return var0.executor(var1);
   }

   private static Command _jvm_bridge_537(Command var0, Command var1) {
      return var0.sub(var1);
   }

   private static Command _jvm_bridge_538(Command var0, String[] var1) {
      return var0.aliases(var1);
   }

   private static Command _jvm_bridge_539(Command var0, Argument var1) {
      return var0.argument(var1);
   }

   private static Command _jvm_bridge_540(Command var0, Argument var1) {
      return var0.argument(var1);
   }

   private static CommandExecutor _jvm_bridge_541(int var0) {
      return _lambda_bridge_124(var0);
   }

   private static Command _jvm_bridge_542(Command var0, CommandExecutor var1) {
      return var0.executor(var1);
   }

   private static Command _jvm_bridge_543(Command var0, Command var1) {
      return var0.sub(var1);
   }

   private static Command _jvm_bridge_544(Command var0, String[] var1) {
      return var0.aliases(var1);
   }

   private static Command _jvm_bridge_545(Command var0, Argument var1) {
      return var0.argument(var1);
   }

   private static CommandExecutor _jvm_bridge_546(int var0) {
      return _lambda_bridge_125(var0);
   }

   private static Command _jvm_bridge_547(Command var0, CommandExecutor var1) {
      return var0.executor(var1);
   }

   private static Command _jvm_bridge_548(Command var0, Command var1) {
      return var0.sub(var1);
   }

   private static CommandExecutor _jvm_bridge_549(int var0) {
      return _lambda_bridge_126(var0);
   }

   private static Command _jvm_bridge_550(Command var0, CommandExecutor var1) {
      return var0.executor(var1);
   }

   private static Command _jvm_bridge_551(Command var0, Command var1) {
      return var0.sub(var1);
   }

   private static ExecuteContext _jvm_bridge_552(Menu var0, SlotContent var1, String var2) {
      return ExecuteContext.of(var0, var1, var2);
   }

   private static YamlMap _jvm_bridge_553(String var0) {
      return BoostedYamlMaps.parse(var0);
   }

   private static YamlValue _jvm_bridge_554(YamlMap var0, String var1) {
      return var0.get(var1);
   }

   private static DataResult _jvm_bridge_555(YamlValue var0, YamlCodec var1) {
      return var0.decode(var1);
   }

   private static void _jvm_bridge_556(ExecuteContext var0) {
      var0.close();
   }

   private static void _jvm_bridge_557(ExecuteContext var0) {
      var0.close();
   }

   private static Logger _jvm_bridge_558(MenuLoader var0) {
      return var0.logger();
   }

   private static SlotContent[] _jvm_bridge_559(MenuMatrix var0, int var1) {
      return var0.getMatrix(var1);
   }

   private static Object _jvm_bridge_560(ArgumentMap var0, String var1, String var2) {
      return var0.getOrThrow(var1, var2);
   }

   private static SlotContent[] _jvm_bridge_561(MenuMatrix var0, int var1) {
      return var0.getMatrix(var1);
   }

   private static Object _jvm_bridge_562(ArgumentMap var0, String var1, String var2) {
      return var0.getOrThrow(var1, var2);
   }

   private static Object _jvm_bridge_563(ArgumentMap var0, String var1, String var2) {
      return var0.getOrThrow(var1, var2);
   }

   private static SlotContent[] _jvm_bridge_564(MenuMatrix var0, int var1) {
      return var0.getMatrix(var1);
   }

   private static SlotContent _jvm_bridge_565(String var0) {
      return SlotContent.ofMaterial(var0);
   }

   private static Object _jvm_bridge_566(ArgumentMap var0, String var1, String var2) {
      return var0.getOrThrow(var1, var2);
   }

   private static Object _jvm_bridge_567(ArgumentMap var0, String var1, String var2) {
      return var0.getOrThrow(var1, var2);
   }

   private static Object _jvm_bridge_568(ArgumentMap var0, String var1, String var2) {
      return var0.getOrThrow(var1, var2);
   }

   private static SlotContent[] _jvm_bridge_569(MenuMatrix var0, int var1) {
      return var0.getMatrix(var1);
   }

   private static SlotContent[] _jvm_bridge_570(MenuMatrix var0, int var1) {
      return var0.getMatrix(var1);
   }

   private static Object _jvm_bridge_571(ArgumentMap var0, String var1, String var2) {
      return var0.getOrThrow(var1, var2);
   }

   private static Object _jvm_bridge_572(ArgumentMap var0, String var1, String var2) {
      return var0.getOrThrow(var1, var2);
   }

   private static Object _jvm_bridge_573(ArgumentMap var0, String var1, String var2) {
      return var0.getOrThrow(var1, var2);
   }

   private static SlotContent[] _jvm_bridge_574(MenuMatrix var0, int var1) {
      return var0.getMatrix(var1);
   }

   private static SlotContent[] _jvm_bridge_575(MenuMatrix var0, int var1) {
      return var0.getMatrix(var1);
   }

   private static Object _jvm_bridge_576(ArgumentMap var0, String var1, String var2) {
      return var0.getOrThrow(var1, var2);
   }

   private static void _jvm_bridge_577(PlaceholderResolverList var0, PlaceholderResolver var1) {
      var0.addResolver(var1);
   }

   private static Object _jvm_bridge_578(ArgumentMap var0, String var1, String var2) {
      return var0.getOrThrow(var1, var2);
   }

   private static Object _jvm_bridge_579(ArgumentMap var0, String var1, String var2) {
      return var0.getOrThrow(var1, var2);
   }

   private static Object _jvm_bridge_580(ArgumentMap var0, String var1, String var2) {
      return var0.getOrThrow(var1, var2);
   }

   private static Object _jvm_bridge_581(ArgumentMap var0, String var1, String var2) {
      return var0.getOrThrow(var1, var2);
   }

   private static Object _jvm_bridge_582(ArgumentMap var0, String var1, String var2) {
      return var0.getOrThrow(var1, var2);
   }

   private static VaultHook _jvm_bridge_583() {
      return VaultHook.get();
   }

   private static boolean _jvm_bridge_584(VaultHook var0) {
      return var0.isAvailable();
   }

   private static VaultHook _jvm_bridge_585() {
      return VaultHook.get();
   }

   private static void _jvm_bridge_586(VaultHook var0, OfflinePlayer var1, double var2) {
      var0.withdrawPlayer(var1, var2);
   }

   private static Object _jvm_bridge_587(ArgumentMap var0, String var1, String var2) {
      return var0.getOrThrow(var1, var2);
   }

   private static VaultHook _jvm_bridge_588() {
      return VaultHook.get();
   }

   private static boolean _jvm_bridge_589(VaultHook var0) {
      return var0.isAvailable();
   }

   private static VaultHook _jvm_bridge_590() {
      return VaultHook.get();
   }

   private static void _jvm_bridge_591(VaultHook var0, OfflinePlayer var1, double var2) {
      var0.depositPlayer(var1, var2);
   }

   private static Object _jvm_bridge_592(ArgumentMap var0, String var1, String var2) {
      return var0.getOrThrow(var1, var2);
   }

   private static Map _jvm_bridge_593(MenuConfig var0) {
      return var0.animations();
   }

   private static Animator _jvm_bridge_594(Animator.AnimatorContext var0) {
      return var0.createAnimator();
   }

   private static Object _jvm_bridge_595(ArgumentMap var0, String var1, String var2) {
      return var0.getOrThrow(var1, var2);
   }

   private static Map _jvm_bridge_596(MenuConfig var0) {
      return var0.animations();
   }

   private static Animator _jvm_bridge_597(Animator.AnimatorContext var0) {
      return var0.createAnimator();
   }

   private static Object _jvm_bridge_598(ArgumentMap var0, String var1, String var2) {
      return var0.getOrThrow(var1, var2);
   }

   private static Plugin _jvm_bridge_599(MenuLoader var0) {
      return var0.plugin();
   }

   private static void _jvm_bridge_600(Player var0, String var1, Plugin var2) {
      kolbasa0516278394.kolbasa7694325018(var0, var1, var2);
   }

   private static boolean _jvm_bridge_601(Animator var0) {
      return var0.isEnd();
   }

   private static SlotContent[] _jvm_bridge_602(MenuMatrix var0) {
      return var0.getAnimationLayer();
   }

   private static void _jvm_bridge_603(Animator var0, SlotContent[] var1, Menu var2) {
      var0.tick(var1, var2);
   }

   private static SlotContent[] _jvm_bridge_604(MenuMatrix var0) {
      return var0.getAnimationLayer();
   }

   private static void _jvm_bridge_605(Animator var0, SlotContent[] var1, Menu var2) {
      var0.forceEnd(var1, var2);
   }

   private static Object _jvm_bridge_606(ArgumentMap var0, String var1, String var2) {
      return var0.getOrThrow(var1, var2);
   }

   private static CommandList _jvm_bridge_607(MenuConfig var0) {
      return var0.commandList();
   }

   private static Commands _jvm_bridge_608(CommandList var0, String var1) {
      return var0.getByName(var1);
   }

   private static boolean _jvm_bridge_609(Commands var0, PlayerContext var1, PlaceholderApplier var2) {
      return var0.test(var1, var2);
   }

   private static CommandList _jvm_bridge_610(MenuConfig var0) {
      return var0.commandList();
   }

   private static Commands _jvm_bridge_611(CommandList var0) {
      return var0.getRandom();
   }

   private static boolean _jvm_bridge_612(Commands var0, PlayerContext var1, PlaceholderApplier var2) {
      return var0.test(var1, var2);
   }

   private static Object _jvm_bridge_613(ArgumentMap var0, String var1, String var2) {
      return var0.getOrThrow(var1, var2);
   }

   private static Object _jvm_bridge_614(ArgumentMap var0, String var1, String var2) {
      return var0.getOrThrow(var1, var2);
   }

   private static Plugin _jvm_bridge_615(MenuLoader var0) {
      return var0.plugin();
   }

   private static Runnable _jvm_bridge_616(RunnableCommand var0, ExecuteContext var1) {
      return _lambda_bridge_127(var0, var1);
   }

   private static Function _jvm_bridge_617() {
      return _lambda_bridge_128();
   }

   private static Object _jvm_bridge_618(ArgumentMap var0, String var1, String var2) {
      return var0.getOrThrow(var1, var2);
   }

   private static Map _jvm_bridge_619(SlotFactory var0) {
      return var0.args();
   }

   private static BiConsumer _jvm_bridge_620(Menu var0) {
      return _lambda_bridge_129(var0);
   }

   private static Object _jvm_bridge_621(ArgumentMap var0, String var1, String var2) {
      return var0.getOrThrow(var1, var2);
   }

   private static Object _jvm_bridge_622(ArgumentMap var0, String var1, String var2) {
      return var0.getOrThrow(var1, var2);
   }

   private static TextComponent _jvm_bridge_623() {
      return Component.empty();
   }

   private static Object _jvm_bridge_624(ArgumentMap var0, String var1, Object var2) {
      return var0.getOrDefault(var1, var2);
   }

   private static Consumer _jvm_bridge_625(Component var0) {
      return _lambda_bridge_130(var0);
   }

   private static Object _jvm_bridge_626(ArgumentMap var0, String var1, String var2) {
      return var0.getOrThrow(var1, var2);
   }

   private static Object _jvm_bridge_627(ArgumentMap var0, String var1, Object var2) {
      return var0.getOrDefault(var1, var2);
   }

   private static Object _jvm_bridge_628(ArgumentMap var0, String var1, Object var2) {
      return var0.getOrDefault(var1, var2);
   }

   private static Object _jvm_bridge_629(ArgumentMap var0, String var1, Object var2) {
      return var0.getOrDefault(var1, var2);
   }

   private static Component _jvm_bridge_630(String var0) {
      return MiniMessage.deserialize(var0);
   }

   private static Component _jvm_bridge_631(String var0) {
      return MiniMessage.deserialize(var0);
   }

   private static TextComponent _jvm_bridge_632() {
      return Component.empty();
   }

   private static Duration _jvm_bridge_633(long var0) {
      return Ticks.duration(var0);
   }

   private static Duration _jvm_bridge_634(long var0) {
      return Ticks.duration(var0);
   }

   private static Duration _jvm_bridge_635(long var0) {
      return Ticks.duration(var0);
   }

   private static Times _jvm_bridge_636(Duration var0, Duration var1, Duration var2) {
      return Times.of(var0, var1, var2);
   }

   private static Title _jvm_bridge_637(Component var0, Component var1, Times var2) {
      return Title.title(var0, var1, var2);
   }

   private static Consumer _jvm_bridge_638(Title var0) {
      return _lambda_bridge_131(var0);
   }

   private static Object _jvm_bridge_639(ArgumentMap var0, String var1, String var2) {
      return var0.getOrThrow(var1, var2);
   }

   private static Object _jvm_bridge_640(ArgumentMap var0, String var1, Object var2) {
      return var0.getOrDefault(var1, var2);
   }

   private static Object _jvm_bridge_641(ArgumentMap var0, String var1, Object var2) {
      return var0.getOrDefault(var1, var2);
   }

   private static Object _jvm_bridge_642(ArgumentMap var0, String var1, Object var2) {
      return var0.getOrDefault(var1, var2);
   }

   private static Component _jvm_bridge_643(String var0) {
      return MiniMessage.deserialize(var0);
   }

   private static Component _jvm_bridge_644(String var0) {
      return MiniMessage.deserialize(var0);
   }

   private static TextComponent _jvm_bridge_645() {
      return Component.empty();
   }

   private static Duration _jvm_bridge_646(long var0) {
      return Ticks.duration(var0);
   }

   private static Duration _jvm_bridge_647(long var0) {
      return Ticks.duration(var0);
   }

   private static Duration _jvm_bridge_648(long var0) {
      return Ticks.duration(var0);
   }

   private static Times _jvm_bridge_649(Duration var0, Duration var1, Duration var2) {
      return Times.of(var0, var1, var2);
   }

   private static Title _jvm_bridge_650(Component var0, Component var1, Times var2) {
      return Title.title(var0, var1, var2);
   }

   private static TextComponent _jvm_bridge_651() {
      return Component.empty();
   }

   private static Object _jvm_bridge_652(ArgumentMap var0, String var1, Object var2) {
      return var0.getOrDefault(var1, var2);
   }

   private static Consumer _jvm_bridge_653(Component var0) {
      return _lambda_bridge_132(var0);
   }

   private static TextComponent _jvm_bridge_654() {
      return Component.empty();
   }

   private static Object _jvm_bridge_655(ArgumentMap var0, String var1, Object var2) {
      return var0.getOrDefault(var1, var2);
   }

   private static TextComponent _jvm_bridge_656() {
      return Component.empty();
   }

   private static Object _jvm_bridge_657(ArgumentMap var0, String var1, Object var2) {
      return var0.getOrDefault(var1, var2);
   }

   private static Object _jvm_bridge_658(ArgumentMap var0, String var1, Object var2) {
      return var0.getOrDefault(var1, var2);
   }

   private static Object _jvm_bridge_659(ArgumentMap var0, String var1, Object var2) {
      return var0.getOrDefault(var1, var2);
   }

   private static Object _jvm_bridge_660(ArgumentMap var0, String var1, String var2) {
      return var0.getOrThrow(var1, var2);
   }

   private static Object _jvm_bridge_661(ArgumentMap var0, String var1, String var2) {
      return var0.getOrThrow(var1, var2);
   }

   private static Object _jvm_bridge_662(ArgumentMap var0, String var1, String var2) {
      return var0.getOrThrow(var1, var2);
   }

   private static Object _jvm_bridge_663(ArgumentMap var0, String var1, String var2) {
      return var0.getOrThrow(var1, var2);
   }

   private static TextComponent _jvm_bridge_664() {
      return Component.empty();
   }

   private static Object _jvm_bridge_665(ArgumentMap var0, String var1, Object var2) {
      return var0.getOrDefault(var1, var2);
   }

   private static Consumer _jvm_bridge_666(Component var0) {
      return _lambda_bridge_133(var0);
   }

   private static Object _jvm_bridge_667(ArgumentMap var0, String var1, String var2) {
      return var0.getOrThrow(var1, var2);
   }

   private static boolean _jvm_bridge_668(ArgumentMap var0, String var1) {
      return var0.containsKey(var1);
   }

   private static Object _jvm_bridge_669(ArgumentMap var0, String var1) {
      return var0.get(var1);
   }

   private static void _jvm_bridge_670(String var0, Menu var1, MenuLoader var2, ExecuteContext var3) {
      runIn(var0, var1, var2, var3);
   }

   private static Menu _jvm_bridge_671(MenuLoader var0, String var1, Player var2, Menu var3) {
      return var0.create(var1, var2, var3);
   }

   private static boolean _jvm_bridge_672(ArgumentMap var0, String var1) {
      return var0.containsKey(var1);
   }

   private static Object _jvm_bridge_673(ArgumentMap var0, String var1) {
      return var0.get(var1);
   }

   private static void _jvm_bridge_674(String var0, Menu var1, MenuLoader var2, ExecuteContext var3) {
      runIn(var0, var1, var2, var3);
   }

   private static Menu _jvm_bridge_675(MenuLoader var0, String var1, Player var2, Menu var3) {
      return var0.create(var1, var2, var3);
   }

   private static BiConsumer _jvm_bridge_676(Menu var0) {
      return _lambda_bridge_134(var0);
   }

   private static BiConsumer _jvm_bridge_677(Menu var0) {
      return _lambda_bridge_135(var0);
   }

   private static Menu _jvm_bridge_678(MenuLoader var0, String var1, Player var2, Menu var3) {
      return var0.create(var1, var2, var3);
   }

   private static BiConsumer _jvm_bridge_679(Menu var0) {
      return _lambda_bridge_136(var0);
   }

   private static Object _jvm_bridge_680(ArgumentMap var0, String var1, String var2) {
      return var0.getOrThrow(var1, var2);
   }

   private static Menu _jvm_bridge_681(MenuLoader var0, String var1, Player var2, Menu var3) {
      return var0.create(var1, var2, var3);
   }

   private static boolean _jvm_bridge_682(ArgumentMap var0, String var1) {
      return var0.containsKey(var1);
   }

   private static Object _jvm_bridge_683(ArgumentMap var0, String var1) {
      return var0.get(var1);
   }

   private static void _jvm_bridge_684(String var0, Menu var1, MenuLoader var2, ExecuteContext var3) {
      runIn(var0, var1, var2, var3);
   }

   private static boolean _jvm_bridge_685(ArgumentMap var0, String var1) {
      return var0.containsKey(var1);
   }

   private static Object _jvm_bridge_686(ArgumentMap var0, String var1) {
      return var0.get(var1);
   }

   private static void _jvm_bridge_687(String var0, Menu var1, MenuLoader var2, ExecuteContext var3) {
      runIn(var0, var1, var2, var3);
   }

   private static Object _jvm_bridge_688(ArgumentMap var0, String var1, String var2) {
      return var0.getOrThrow(var1, var2);
   }

   private static boolean _jvm_bridge_689(ArgumentMap var0, String var1) {
      return var0.containsKey(var1);
   }

   private static Object _jvm_bridge_690(ArgumentMap var0, String var1) {
      return var0.get(var1);
   }

   private static void _jvm_bridge_691(String var0, Menu var1, MenuLoader var2, ExecuteContext var3) {
      runIn(var0, var1, var2, var3);
   }

   private static boolean _jvm_bridge_692(ArgumentMap var0, String var1) {
      return var0.containsKey(var1);
   }

   private static Object _jvm_bridge_693(ArgumentMap var0, String var1) {
      return var0.get(var1);
   }

   private static void _jvm_bridge_694(String var0, Menu var1, MenuLoader var2, ExecuteContext var3) {
      runIn(var0, var1, var2, var3);
   }

   private static Object _jvm_bridge_695(ArgumentMap var0, String var1, String var2) {
      return var0.getOrThrow(var1, var2);
   }

   private static Object _jvm_bridge_696(ArgumentMap var0, String var1, String var2) {
      return var0.getOrThrow(var1, var2);
   }

   private static Supplier _jvm_bridge_697(String var0) {
      return _lambda_bridge_137(var0);
   }
}
