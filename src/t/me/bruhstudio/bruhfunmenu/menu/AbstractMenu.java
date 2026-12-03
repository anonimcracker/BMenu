package t.me.bruhstudio.bruhfunmenu.menu;

import dev.by1337.cmd.Command;
import dev.by1337.core.util.text.MessageFormatter;
import dev.by1337.core.util.text.minimessage.MiniMessage;
import dev.by1337.plc.PapiResolver;
import dev.by1337.plc.PlaceholderApplier;
import dev.by1337.plc.PlaceholderResolver;
import dev.by1337.plc.Placeholders;
import dev.by1337.plc.Placeholders.ContextualPlaceholder;
import dev.by1337.plc.Placeholders.ParameterizedPlaceholder;
import dev.by1337.plc.Placeholders.SimplePlaceholder;
import java.nio.charset.StandardCharsets;
import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.IntFunction;
import java.util.function.Supplier;
import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.NamespacedKey;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.inventory.Inventory;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import t.me.bruhstudio.bruhfunmenu.animation.Animator;
import t.me.bruhstudio.bruhfunmenu.command.Commands;
import t.me.bruhstudio.bruhfunmenu.command.ExecuteContext;
import t.me.bruhstudio.bruhfunmenu.command.PlayerContext;
import t.me.bruhstudio.bruhfunmenu.inventory.BukkitInventory;
import t.me.bruhstudio.bruhfunmenu.loader.MenuConfig;
import t.me.bruhstudio.bruhfunmenu.loader.MenuLoader;
import t.me.bruhstudio.bruhfunmenu.menu.command.MenuCommands;
import t.me.bruhstudio.bruhfunmenu.placeholder.PlaceholderResolverList;
import t.me.bruhstudio.bruhfunmenu.placeholder.SimplePlaceholders;
import t.me.bruhstudio.bruhfunmenu.slot.SlotBuildReason;
import t.me.bruhstudio.bruhfunmenu.slot.SlotContent;
import t.me.bruhstudio.bruhfunmenu.slot.SlotFactory;
import t.me.bruhstudio.bruhfunmenu.slot.component.MenuClickType;
import t.me.bruhstudio.bruhfunmenu.util.StringWatcher;
import t.me.bruhstudio.bruhfunmenu.util.math.FastExpressionParser;

public abstract class AbstractMenu implements Menu {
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
   private static final Logger log = LoggerFactory.getLogger(_str_6efa96(5, 1005896598));
   private static final Random rand = new Random();
   private static final DecimalFormat df = new DecimalFormat(_str_6efa96(6, -1716844111));
   private static final Set<UUID> ANIM_DISABLED = ConcurrentHashMap.newKeySet();
   private static final PlaceholderResolver<Menu> MENU_PLACEHOLDERS;
   protected final MenuConfig config;
   protected final MenuLoader loader;
   protected final Player viewer;
   protected final MenuMatrix layers;
   protected final Map<String, String> args;
   @Nullable
   protected final Menu previousMenu;
   @Nullable
   protected Menu upperMenu;
   protected Animator animator;
   @Nullable
   protected SlotContent lastClickedItem;
   protected long lastClickTime;
   protected int lastClickedSlot = 0;
   protected long clickCooldown;
   private final PlaceholderResolverList resolvers;
   protected final SimplePlaceholders argsPlaceholders = new SimplePlaceholders();
   private BukkitInventory inventoryLike;
   protected final StringWatcher title;
   private static String[] _c_aa5925 = new String[19];
   private static byte[][] _b_d36336 = new byte[19][];

   public static void setAnimationsDisabled(UUID var0, boolean var1) {
      _native_api_82(var0, var1);
   }

   public static boolean isAnimationsDisabled(UUID var0) {
      return _native_api_83(var0);
   }

   public AbstractMenu(MenuConfig var1, Player var2, @Nullable Menu var3) {
      this.resolvers = new PlaceholderResolverList();
      this.resolvers.addResolver(MENU_PLACEHOLDERS);
      this.resolvers.addResolver(this.argsPlaceholders);
      this.clickCooldown = var1.clickCooldown();
      this.config = var1;
      this.title = new StringWatcher(var1.title(), _lambda_bridge_60(this));
      this.loader = var1.loader();
      this.viewer = var2;
      this.layers = new MenuMatrix(this.menuSize(), this);
      this.args = new HashMap<>(var1.args());
      this.previousMenu = var3;
      this.args.keySet().forEach(_lambda_bridge_61(this));
   }

   private int menuSize() {
      return this._native_api_84();
   }

   @Override
   public void open() {
      this._native_api_85();
   }

   @Override
   public void open(boolean var1) {
      this._native_api_86(var1);
   }

   private void resyncIfStillOpen() {
      this._native_api_87();
   }

   @Override
   public void tick() {
      this._native_api_88();
   }

   @Override
   public boolean shouldTick() {
      return this._native_api_89();
   }

   @Override
   public void reopen() {
      this._native_api_90();
   }

   @Override
   public void refresh() {
      this._native_api_91();
   }

   @Override
   public void rebuildItemsInSlots(int[] var1) {
      this._native_api_92(var1);
   }

   protected abstract void generate();

   protected void generate0() {
      this._native_api_93();
   }

   @Override
   public void close() {
      this._native_api_94();
   }

   @Override
   public void flush() {
      this._native_api_95();
   }

   protected void syncItems() {
      this._native_api_96();
   }

   public String setPlaceholders(String var1) {
      return this._native_api_97(var1);
   }

   public void runCommands(ExecuteContext var1, List<String> var2) {
      this._native_api_98(var1, var2);
   }

   @Nullable
   @Override
   public SlotFactory resolveSlotBuilder(String var1, Menu var2) {
      return this._native_api_99(var1, var2);
   }

   @Override
   public void onClose(InventoryCloseEvent var1) {
      this._native_api_100(var1);
   }

   @Override
   public void onClick(InventoryDragEvent var1) {
      this._native_api_101(var1);
   }

   @Override
   public void onClick(InventoryClickEvent var1) {
      this._native_api_102(var1);
   }

   @Nullable
   @Override
   public SlotContent findItemInSlot(int var1) {
      return this._native_api_103(var1);
   }

   @Override
   public void setTitle(String var1) {
      this._native_api_104(var1);
   }

   @Override
   public void onEvent(String var1) {
      this._native_api_105(var1);
   }

   @Override
   public PlaceholderResolverList resolvers() {
      return this._native_api_106();
   }

   @Deprecated
   @NotNull
   public Inventory getInventory() {
      return this._native_api_107();
   }

   @Override
   public SlotContent[] matrix() {
      return this._native_api_108();
   }

   @Override
   public SlotContent[] animationMask() {
      return this._native_api_109();
   }

   @Nullable
   @Override
   public SlotContent lastClickedItem() {
      return this._native_api_110();
   }

   @Override
   public long lastClickTime() {
      return this._native_api_111();
   }

   @Override
   public void addArgument(String var1, String var2) {
      this._native_api_112(var1, var2);
   }

   @Override
   public void addPlaceholderResolver(PlaceholderResolver<Menu> var1) {
      this._native_api_113(var1);
   }

   @Override
   public String toString() {
      return this._native_api_114();
   }

   @Nullable
   private static <R> R tryToInt(String var0, IntFunction<R> var1) {
      return _native_api_115(var0, var1);
   }

   @Override
   public NamespacedKey getId() {
      return this._native_api_116();
   }

   @Nullable
   @Override
   public Menu upperMenu() {
      return this._native_api_117();
   }

   @Override
   public void setUpperMenu(@Nullable Menu var1) {
      this._native_api_118(var1);
   }

   @Nullable
   @Override
   public Menu previousMenu() {
      return this._native_api_119();
   }

   @Override
   public MenuMatrix layers() {
      return this._native_api_120();
   }

   @Nullable
   @Override
   public SlotContent buildSlotContent(String var1, SlotFactory var2, SlotBuildReason var3) {
      return this._native_api_121(var1, var2, var3);
   }

   @Override
   public Command<ExecuteContext> getCommands() {
      return this._native_api_122();
   }

   @Override
   public MenuConfig config() {
      return this._native_api_123();
   }

   @Override
   public MenuLoader loader() {
      return this._native_api_124();
   }

   @Override
   public Player viewer() {
      return this._native_api_125();
   }

   @Override
   public Animator animator() {
      return this._native_api_126();
   }

   @Override
   public void setAnimator(Animator var1) {
      this._native_api_127(var1);
   }

   @Override
   public int lastClickedSlot() {
      return this._native_api_128();
   }

   static {
      _str_chunk_0();
      _str_chunk_1();
      _sec_65dbc9();
      Placeholders var10000 = Placeholders.create()
         .withContext(_str_6efa96(7, 2137191094), _lambda_bridge_66())
         .withContext(_str_6efa96(8, -581029654), _lambda_bridge_67())
         .withContext(_str_6efa96(9, -1558847322), _lambda_bridge_68());
      String var10001 = _str_6efa96(10, 46966086);
      Random var10002 = rand;
      Objects.requireNonNull(rand);
      MENU_PLACEHOLDERS = var10000.of(var10001, _lambda_bridge_69(var10002))
         .withParams(_str_6efa96(11, -528161338), _lambda_bridge_70())
         .withParams(_str_6efa96(12, 1182782170), _lambda_bridge_71())
         .and(PapiResolver.INSTANCE.map(_lambda_bridge_72()));
   }

   private static Consumer _lambda_bridge_60(AbstractMenu var0) {
      return _jvm_bridge_139(var0);
   }

   private static Consumer _lambda_bridge_61(AbstractMenu var0) {
      return _jvm_bridge_140(var0);
   }

   private static Runnable _lambda_bridge_62(AbstractMenu var0) {
      return _jvm_bridge_141(var0);
   }

   private static Supplier _lambda_bridge_63(AbstractMenu var0, String var1) {
      switch ((5041 * 5042 & 1) != 0 ? -1117089824 : 1519728664) {
         case -1117089824:
            throw null;
         case 1519728664:
            return _jvm_bridge_142(var0, var1);
         default:
            throw null;
      }
   }

   private static Supplier _lambda_bridge_64(AbstractMenu var0, String var1) {
      switch ((160 * 161 & 1) != 0 ? 1279690082 : -539669427) {
         case -539669427:
            return _jvm_bridge_143(var0, var1);
         case 1279690082:
            throw null;
         default:
            throw null;
      }
   }

   private static IntFunction _lambda_bridge_65(Random var0) {
      return _jvm_bridge_144(var0);
   }

   private static ContextualPlaceholder _lambda_bridge_66() {
      return _jvm_bridge_145();
   }

   private static ContextualPlaceholder _lambda_bridge_67() {
      return _jvm_bridge_146();
   }

   private static ContextualPlaceholder _lambda_bridge_68() {
      return _jvm_bridge_147();
   }

   private static SimplePlaceholder _lambda_bridge_69(Random var0) {
      return _jvm_bridge_148(var0);
   }

   private static ParameterizedPlaceholder _lambda_bridge_70() {
      return _jvm_bridge_149();
   }

   private static ParameterizedPlaceholder _lambda_bridge_71() {
      return _jvm_bridge_150();
   }

   private static Function _lambda_bridge_72() {
      return _jvm_bridge_151();
   }

   private static void _sec_65dbc9() {
   }

   private static Set _f_523f3d() {
      return ANIM_DISABLED;
   }

   private static Set _f_53d07f() {
      return ANIM_DISABLED;
   }

   private static Set _f_681464() {
      return ANIM_DISABLED;
   }

   private static DecimalFormat _f_ceddbf() {
      return df;
   }

   private static Logger _f_53eb0f() {
      return log;
   }

   private static Random _f_897738() {
      return rand;
   }

   private static String _str_6efa96(int var0, int var1) {
      String var2 = _c_aa5925[var0];
      switch (var2 != null ? 1049324928 : -425670215) {
         case -425670215:
            byte[] var3 = _b_d36336[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -42,
               47,
               -34,
               49,
               115,
               80,
               -90,
               82,
               -7,
               -45,
               96,
               -104,
               1,
               -64,
               -72,
               -90,
               75,
               -107,
               -87,
               -106,
               -82,
               62,
               59,
               52,
               -25,
               66,
               35,
               103,
               83,
               -84,
               27,
               -70
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -1964465373 : 754813395) {
                  case -1964465373:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (259227689) {
                        case 259227689:
                           continue;
                        default:
                           throw null;
                     }
                  case 754813395:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_aa5925[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         case 1049324928:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_d36336[0] = new byte[]{
         109,
         25,
         25,
         116,
         -14,
         50,
         47,
         17,
         127,
         -79,
         -9,
         -37,
         -128,
         -15,
         54,
         -24,
         -43,
         -78,
         110,
         -50,
         51,
         92,
         -77,
         104,
         112,
         110,
         -28,
         38,
         -60,
         -128,
         -119,
         -74,
         95,
         16,
         25,
         123,
         -13,
         125,
         44,
         94,
         102,
         -12,
         -23,
         -63,
         -45,
         -7,
         34,
         -90,
         -103,
         -72,
         32,
         -42,
         37,
         81,
         -77,
         104,
         112,
         110,
         -23,
         45,
         -45,
         -127,
         -111,
         -84,
         4,
         22,
         68
      };
      _b_d36336[1] = new byte[]{126, 115, 66, -58};
      _b_d36336[2] = new byte[]{-69, -69, 55, 88, 43, -38, 14, 43, -73, 11, -122, -25, 72, 24, 95, -40, 26, 4, 79, -29};
      _b_d36336[3] = new byte[]{-81, 76, -64, -75, 0, 50, -105, -63, -127};
      _b_d36336[4] = new byte[]{-9, -32, -70, 10, 77, -108, -13};
      _b_d36336[5] = new byte[]{2, -98, 95, 98, -93, -26, 60, 36, 10, 126, -31};
      _b_d36336[6] = new byte[]{68, 8, 86, -117};
      _b_d36336[7] = new byte[]{13, -72, -46, 59, -102, -53, -96};
      _b_d36336[8] = new byte[]{84, 126, -13, -77, -5, 1, -101, -28, 76, -114, 91, 43, -98};
      _b_d36336[9] = new byte[]{19, -93, -94, -15, -66, -43, -41, -82, 44, 95, 26, 79};
      _b_d36336[10] = new byte[]{-30, -21, 124, 87, 106, -105, 5, 63, -45};
      _b_d36336[11] = new byte[]{98, -85, 52, -75};
      _b_d36336[12] = new byte[]{97, -100, -43, 31};
      _b_d36336[13] = new byte[]{-101, -60, -127, 112, 125, -82, -14, 31, -5, 99, 50, -40, 22, 58};
      _b_d36336[14] = new byte[]{11, -2, 68, -45, -74, -123, 104, -80, 36, 23, -21, 116, -64, 25, 34, 84, -40, 67, 38, 116, 113, -5, -89, -38};
   }

   private static void _str_chunk_1() {
      _b_d36336[15] = new byte[]{-64, 9, 11, 45, 38, 100, 101, 76, -78};
      _b_d36336[16] = new byte[]{117, -25, 43, -101, -97, -107, 80};
      _b_d36336[17] = new byte[]{14, -92, -12, -3, -65};
      _b_d36336[18] = new byte[]{-28, 114, -86, 106, 65, 12};
   }

   private static void _native_api_82(UUID var0, boolean var1) {
      switch ((9597 * 9598 & 1) != 0 ? 872144227 : 291419585) {
         case 291419585:
            switch (var1 ? 2139316181 : 1597806391) {
               case 1597806391:
                  _jvm_bridge_153().remove(var0);
                  return;
               case 2139316181:
                  _jvm_bridge_152().add(var0);
                  switch (1022031103) {
                     case 1022031103:
                        return;
                     default:
                        throw null;
                  }
               default:
                  throw null;
            }
         case 872144227:
            throw null;
         default:
            throw null;
      }
   }

   private static boolean _native_api_83(UUID var0) {
      switch ((5157 * 5158 & 1) != 0 ? 894944749 : 1556780842) {
         case 894944749:
            throw null;
         case 1556780842:
            return _jvm_bridge_154().contains(var0);
         default:
            throw null;
      }
   }

   private int _native_api_84() {
      switch ((1193 * 1194 & 1) != 0 ? -1044430248 : 1629946850) {
         case -1044430248:
            throw null;
         case 1629946850:
            return switch (_jvm_bridge_155(this.config) == InventoryType.CHEST ? -275919156 : -2107699459) {
               case -2107699459 -> _jvm_bridge_157(this.config).getDefaultSize();
               case -275919156 -> {
                  yield _jvm_bridge_156(this.config);
                  switch (-2142131223) {
                     case -2142131223:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            };
         default:
            throw null;
      }
   }

   private void _native_api_85() {
      switch ((4445 * 4446 & 1) != 0 ? -1248237525 : 1233987582) {
         case -1248237525:
            throw null;
         case 1233987582:
            _jvm_bridge_158(this, (((148691364 ^ -148691364) + ((148691364 & -148691364) << 1)) != 0));
            return;
         default:
            throw null;
      }
   }

   // $VF: Could not properly define all variable types!
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void _native_api_86(boolean var1) {
      switch ((8712 * 8713 & 1) != 0 ? -1824281048 : 544482189) {
         case -1824281048:
            throw null;
         case 544482189:
            switch (!_jvm_bridge_159(this.config, this.previousMenu) ? 760657427 : 513106568) {
               case 513106568:
                  switch (!this.viewer.isOnline() ? -1109393913 : -648819422) {
                     case -1109393913:
                        throw new IllegalStateException(_str_6efa96(2, 277411901));
                     case -648819422:
                        switch (this.inventoryLike == null ? 1616095241 : 302881169) {
                           case 1616095241:
                              this.inventoryLike = new BukkitInventory(
                                 this,
                                 _jvm_bridge_164(this.config),
                                 _jvm_bridge_167(_jvm_bridge_166(this, _jvm_bridge_165(this.title))),
                                 _jvm_bridge_168(this.config)
                              );
                           case 302881169:
                              _jvm_bridge_169(this.inventoryLike);
                              _jvm_bridge_170(this.inventoryLike, this.viewer);
                              switch (var1 ? 823232184 : -153678237) {
                                 case 823232184:
                                    switch (this.animator != null ? 1679070620 : -1558459346) {
                                       case -1558459346:
                                          break;
                                       case 1679070620:
                                          _jvm_bridge_171(this.animator, 914486545 ^ 914486545);
                                          break;
                                       default:
                                          throw null;
                                    }
                                 case -153678237:
                                    switch (this.animator == null ? -1015474011 : -551918524) {
                                       case -1015474011:
                                          switch (_jvm_bridge_172(this.config) != null ? 446070250 : 1377523386) {
                                             case 446070250:
                                                this.animator = _jvm_bridge_174(_jvm_bridge_173(this.config));
                                             case 1377523386:
                                                break;
                                             default:
                                                throw null;
                                          }
                                       case -551918524:
                                          _jvm_bridge_175(this.layers);

                                          int var3;
                                          label174: {
                                             _jvm_bridge_176(this, switch (var1 ? 892832267 : 1025586623) {
                                                case 892832267 -> {
                                                   yield _str_6efa96(3, -163508970);
                                                   switch (-1813607841) {
                                                      case -1813607841:
                                                      default:
                                                         throw null;
                                                   }
                                                }
                                                case 1025586623 -> _str_6efa96(4, 1413194062);
                                                default -> throw null;
                                             });
                                             switch (this.animator != null ? 887775388 : 2038072279) {
                                                case 887775388:
                                                   label168:
                                                   switch (!_jvm_bridge_177(this.viewer.getUniqueId()) ? 62619682 : -1033600231) {
                                                      case 62619682:
                                                         switch (_jvm_bridge_178(this.animator) ? 485307916 : -246255725) {
                                                            case -246255725:
                                                               break label168;
                                                            case 485307916:
                                                               break;
                                                            default:
                                                               throw null;
                                                         }
                                                      case -1033600231:
                                                         var3 = (207670575 ^ -207670574) + ((207670575 & -207670574) << 1);
                                                         switch (-200445544) {
                                                            case -200445544:
                                                               break label174;
                                                            default:
                                                               throw null;
                                                         }
                                                      default:
                                                         throw null;
                                                   }
                                                case 2038072279:
                                                   break;
                                                default:
                                                   throw null;
                                             }

                                             var3 = -1582198219 ^ -1582198219;
                                          }

                                          int var2;
                                          var2 = var3;
                                          label128:
                                          switch (var2 != 0 ? -1708946585 : 1742320924) {
                                             case -1708946585:
                                                _jvm_bridge_179(this.animator, (177365460 ^ -177365460) + ((177365460 & -177365460) << 1));
                                                _jvm_bridge_181(this.animator, _jvm_bridge_180(this.layers), this);
                                                switch (-2060952607) {
                                                   case -2060952607:
                                                      break label128;
                                                   default:
                                                      throw null;
                                                }
                                             case 1742320924:
                                                switch (this.animator != null ? -81069555 : -1169587872) {
                                                   case -1169587872:
                                                      break label128;
                                                   case -81069555:
                                                      _jvm_bridge_183(this.animator, _jvm_bridge_182(this.layers), this);
                                                      break label128;
                                                   default:
                                                      throw null;
                                                }
                                             default:
                                                throw null;
                                          }

                                          switch (Objects.equals(this.viewer.getOpenInventory().getTopInventory(), _jvm_bridge_184(this.inventoryLike))
                                             ? -511472894
                                             : -234101544) {
                                             case -511472894:
                                                _jvm_bridge_185(this.loader, this);
                                                _jvm_bridge_186(this);
                                                switch (var2 != 0 ? 412429208 : 234247626) {
                                                   case 234247626:
                                                      break;
                                                   case 412429208:
                                                      Bukkit.getScheduler().runTask(_jvm_bridge_187(this.loader), _jvm_bridge_188(this));
                                                      break;
                                                   default:
                                                      throw null;
                                                }
                                             case -234101544:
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
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case 760657427:
                  <unknown> var10003;
                  ((Object[])var10003_1)[1352012267 ^ 1352012267] = (<unknown>)_jvm_bridge_160(this.config);

                  String var10002 = _str_6efa96(0, 753353458);
                  Object[] var4 = new Object[-1229404633 ^ -1229404636];
                  var4[1516361057 ^ 1516361056] = switch (this.previousMenu == null ? 1237281383 : 507778988) {
                     case 507778988 -> _jvm_bridge_161(this.previousMenu.config());
                     case 1237281383 -> {
                        yield _str_6efa96(1, -1294855194);
                        switch (96990350) {
                           case 96990350:
                           default:
                              throw null;
                        }
                     }
                     default -> throw null;
                  };
                  var4[(97383512 ^ -97383510) + ((97383512 & -97383510) << 1)] = _jvm_bridge_162(this.config);
                  throw new IllegalStateException(_jvm_bridge_163(var10002, var4));
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private void _native_api_87() {
      switch ((8037 * 8038 & 1) != 0 ? 1069775823 : -710453427) {
         case -710453427:
            switch (this.viewer.isOnline() ? -1179196676 : -1926277399) {
               case -1179196676:
                  switch (this.inventoryLike != null ? 1091685827 : 2062862348) {
                     case 1091685827:
                        switch (Objects.equals(this.viewer.getOpenInventory().getTopInventory(), _jvm_bridge_189(this.inventoryLike)) ? -435353984 : -312515608) {
                           case -435353984:
                              _jvm_bridge_190(this);
                           case -312515608:
                              break;
                           default:
                              throw null;
                        }
                     case 2062862348:
                        break;
                     default:
                        throw null;
                  }
               case -1926277399:
                  return;
               default:
                  throw null;
            }
         case 1069775823:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_88() {
      switch ((4951 * 4952 & 1) != 0 ? 1355388568 : 524882080) {
         case 524882080:
            int var1 = (25329278 ^ -25329278) + ((25329278 & -25329278) << 1);
            switch (this.animator != null ? -314578564 : 646489870) {
               case -314578564:
                  var1 = switch (!_jvm_bridge_191(this.animator) ? 1681294953 : -1738718541) {
                     case -1738718541 -> {
                     }
                     case 1681294953 -> _jvm_bridge_193(this.animator, _jvm_bridge_192(this.layers), this);
                     default -> throw null;
                  };
               case 646489870:
                  switch (_jvm_bridge_194(this.layers) ? 1628189308 : -1999898662) {
                     case 1628189308:
                        var1 = (125466492 ^ -125466491) + ((125466492 & -125466491) << 1);
                     case -1999898662:
                        switch (var1 != 0 ? -647629641 : -278076516) {
                           case -647629641:
                              _jvm_bridge_195(this);
                           case -278076516:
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
         case 1355388568:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_89() {
      switch ((9227 * 9228 & 1) != 0 ? 1306915228 : 1070194237) {
         case 1070194237:
            label50:
            switch (this.animator != null ? -1978038775 : -1719919596) {
               case -1978038775:
                  switch (_jvm_bridge_196(this.animator) ? -1237283335 : -1330680142) {
                     case -1330680142:
                        break label50;
                     case -1237283335:
                        break;
                     default:
                        throw null;
                  }
               case -1719919596:
                  switch (_jvm_bridge_197(this.layers) ? 462418645 : 1212785294) {
                     case 462418645:
                        break label50;
                     case 1212785294:
                        return ((-114535436 + 114535436) != 0);
                     default:
                        throw null;
                  }
               default:
                  throw null;
            }

            int var10000 = -131087540 + 131087541;
            switch (-167305033) {
               case -167305033:
                  return (boolean)var10000;
               default:
                  throw null;
            }
         case 1306915228:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_90() {
      switch ((1048 * 1049 & 1) != 0 ? 1872896388 : -1367234113) {
         case -1367234113:
            _jvm_bridge_198(this, ((-53818195 + 53818196) != 0));
            return;
         case 1872896388:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_91() {
      switch ((8624 * 8625 & 1) != 0 ? -2050543776 : 1016627634) {
         case -2050543776:
            throw null;
         case 1016627634:
            SlotContent[] var1 = _jvm_bridge_199(this.layers);
            int var2 = var1.length;
            int var3 = 1890264496 ^ 1890264496;

            while (true) {
               switch (var3 < var2 ? -606422081 : 1742392673) {
                  case -606422081:
                     SlotContent var4 = var1[var3];
                     switch (var4 != null ? -793951572 : -27181992) {
                        case -793951572:
                           var4.setDirty(((-1540550256 ^ -1540550255) != 0));
                        case -27181992:
                           break;
                        default:
                           throw null;
                     }

                     var3++;
                     switch (2050213133) {
                        case 2050213133:
                           continue;
                        default:
                           throw null;
                     }
                  case 1742392673:
                     _jvm_bridge_200(this);
                     return;
                  default:
                     throw null;
               }
            }
         default:
            throw null;
      }
   }

   private void _native_api_92(int[] var1) {
      switch ((813 * 814 & 1) != 0 ? 1009563694 : 1460846803) {
         case 1009563694:
            throw null;
         case 1460846803:
            int[] var2 = var1;
            int var3 = var1.length;
            int var4 = 1440811102 ^ 1440811102;

            while (true) {
               switch (var4 < var3 ? -1647809818 : -630122291) {
                  case -1647809818:
                     int var5 = var2[var4];
                     SlotContent var6;
                     switch ((var6 = _jvm_bridge_201(this.layers, var5)) != null ? -402547080 : -488807371) {
                        case -488807371:
                           break;
                        case -402547080:
                           var6.setDirty(((-148227800 + 148227801) != 0));
                           break;
                        default:
                           throw null;
                     }

                     var4++;
                     switch (-139098595) {
                        case -139098595:
                           continue;
                        default:
                           throw null;
                     }
                  case -630122291:
                     return;
                  default:
                     throw null;
               }
            }
         default:
            throw null;
      }
   }

   private void _native_api_93() {
      switch ((8998 * 8999 & 1) != 0 ? 1098953488 : -760757859) {
         case -760757859:
            Arrays.fill(_jvm_bridge_202(this.layers), null);
            _jvm_bridge_204(this.config, this, _jvm_bridge_203(this.layers));
            _jvm_bridge_205(this);
            _jvm_bridge_206(
               this,
               new String(
                  new char[]{
                     (char)(26607 ^ 26496),
                     (char)('\udd74' ^ '\udd1a'),
                     (char)(9998 ^ 10065),
                     (char)('뚠' ^ '뛒'),
                     (char)(7944 ^ 8045),
                     (char)(24298 ^ 24204),
                     (char)('\ud8ef' ^ '\ud89d'),
                     (char)('逯' ^ '遊'),
                     (char)('ꐱ' ^ 'ꑂ'),
                     (char)(8807 ^ 8719)
                  }
               )
            );
            _jvm_bridge_209(this.title, _jvm_bridge_208(this, _jvm_bridge_207(this.config)));
            _jvm_bridge_210(this);
            _jvm_bridge_211(this.loader, this);
            return;
         case 1098953488:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_94() {
      switch ((4409 * 4410 & 1) != 0 ? -1909805264 : 1945628954) {
         case -1909805264:
            throw null;
         case 1945628954:
            this.viewer.closeInventory();
            return;
         default:
            throw null;
      }
   }

   private void _native_api_95() {
      switch ((8522 * 8523 & 1) != 0 ? -1501758565 : -1975795280) {
         case -1975795280:
            _jvm_bridge_213(this.layers, _jvm_bridge_212(this.inventoryLike));
            _jvm_bridge_214(this);
            return;
         case -1501758565:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_96() {
      switch ((6766 * 6767 & 1) != 0 ? -2003358113 : 509168204) {
         case -2003358113:
            throw null;
         case 509168204:
            _jvm_bridge_215(this.inventoryLike, this.viewer);
            return;
         default:
            throw null;
      }
   }

   private String _native_api_97(String var1) {
      switch ((6798 * 6799 & 1) != 0 ? 445688742 : 290441325) {
         case 290441325:
            return _jvm_bridge_216(this.resolvers, var1, this);
         case 445688742:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_98(ExecuteContext var1, List<String> var2) {
      switch ((5921 * 5922 & 1) != 0 ? -1514540631 : 1350885791) {
         case -1514540631:
            throw null;
         case 1350885791:
            Iterator var3 = var2.iterator();

            while (true) {
               switch (var3.hasNext() ? -784040934 : 1323520722) {
                  case -784040934:
                     String var4 = (String)var3.next();
                     _jvm_bridge_218(this, var1, _jvm_bridge_217(this, var4));
                     switch (1002458299) {
                        case 1002458299:
                           continue;
                        default:
                           throw null;
                     }
                  case 1323520722:
                     return;
                  default:
                     throw null;
               }
            }
         default:
            throw null;
      }
   }

   private SlotFactory _native_api_99(String var1, Menu var2) {
      switch ((2289 * 2290 & 1) != 0 ? -1894227219 : 1797396779) {
         case -1894227219:
            throw null;
         case 1797396779:
            return _jvm_bridge_219(this.config, var1, var2);
         default:
            throw null;
      }
   }

   private void _native_api_100(InventoryCloseEvent var1) {
      switch ((835 * 836 & 1) != 0 ? 1804745503 : 1668311799) {
         case 1668311799:
            _jvm_bridge_220(this.loader, this);
            _jvm_bridge_221(this.inventoryLike, this.viewer);
            _jvm_bridge_222(
               this,
               new String(
                  new char[]{
                     (char)('遳' ^ '逜'),
                     (char)('闂' ^ '閬'),
                     (char)('ꗋ' ^ 'ꖔ'),
                     (char)(25502 ^ 25597),
                     (char)('둌' ^ '될'),
                     (char)('\udd0d' ^ '\udd62'),
                     (char)(14242 ^ 14289),
                     (char)('\ue5b2' ^ '\ue5d7')
                  }
               )
            );
            return;
         case 1804745503:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_101(InventoryDragEvent var1) {
      switch ((7499 * 7500 & 1) != 0 ? 624808479 : -137923497) {
         case -137923497:
            long var2 = System.currentTimeMillis();
            switch (var2 - this.lastClickTime < this.clickCooldown ? 938532645 : -1370396430) {
               case -1370396430:
                  this.lastClickTime = var2;

                  int var4 = switch (!_jvm_bridge_223(this.config).isEmpty() ? -1263771615 : -144835922) {
                     case -1263771615 -> {
                        yield -81092468 + 81092469;
                        switch (1427729618) {
                           case 1427729618:
                           default:
                              throw null;
                        }
                     }
                     case -144835922 -> -176119381 + 176119381;
                     default -> throw null;
                  };
                  int var5 = _jvm_bridge_224(this.inventoryLike).getSize();
                  Iterator var6 = var1.getRawSlots().iterator();

                  while (true) {
                     switch (var6.hasNext() ? 1158313802 : 57099546) {
                        case 1158313802:
                           int var7 = (Integer)var6.next();
                           label86:
                           switch (var7 < var5 ? 990127234 : 1187100615) {
                              case 990127234:
                                 switch (!_jvm_bridge_225(this.config).contains(var7) ? 967057024 : -1468191172) {
                                    case -1468191172:
                                       switch (1023891782) {
                                          case 1023891782:
                                             continue;
                                          default:
                                             throw null;
                                       }
                                    case 967057024:
                                       break;
                                    default:
                                       throw null;
                                 }
                              case 1187100615:
                                 var4 = (255936255 ^ -255936255) + ((255936255 & -255936255) << 1);
                                 switch (1025526403) {
                                    case 1025526403:
                                       break label86;
                                    default:
                                       throw null;
                                 }
                              default:
                                 throw null;
                           }
                        case 57099546:
                           switch (var4 == 0 ? 278935281 : 1342631294) {
                              case 278935281:
                                 var1.setCancelled(((-118353332 + 118353333) != 0));
                                 return;
                              case 1342631294:
                                 return;
                              default:
                                 throw null;
                           }
                        default:
                           throw null;
                     }
                  }
               case 938532645:
                  var1.setCancelled(((-78369228 + 78369229) != 0));
                  switch (2096467079) {
                     case 2096467079:
                        return;
                     default:
                        throw null;
                  }
               default:
                  throw null;
            }
         case 624808479:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_102(InventoryClickEvent var1) {
      switch ((3728 * 3729 & 1) != 0 ? -1008161814 : 1870909516) {
         case -1008161814:
            throw null;
         case 1870909516:
            long var2 = System.currentTimeMillis();
            switch (var2 - this.lastClickTime < this.clickCooldown ? 1888597172 : 1966061166) {
               case 1888597172:
                  var1.setCancelled(((1472373476 ^ 1472373477) != 0));
                  switch (1448971328) {
                     case 1448971328:
                        return;
                     default:
                        throw null;
                  }
               case 1966061166:
                  this.lastClickTime = var2;
                  boolean var4 = Objects.equals(_jvm_bridge_226(this.inventoryLike), var1.getClickedInventory());

                  int var5 = switch (var4 ? 1016130471 : 5450985) {
                     case 1016130471 -> {
                        switch (_jvm_bridge_227(this.config).contains(var1.getSlot()) ? 1063466455 : -1366063085) {
                           case -1366063085:
                              break;
                           case 1063466455:
                              yield 1287782687 ^ 1287782686;
                              switch (1849429030) {
                                 case 1849429030:
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     }
                     case 5450985 -> 838813563 ^ 838813563;
                     default -> throw null;
                  };
                  switch (var5 == 0 ? -715587634 : -908552014) {
                     case -715587634:
                        var1.setCancelled((((200350765 ^ -200350764) + ((200350765 & -200350764) << 1)) != 0));
                     case -908552014:
                        switch (var4 ? 595990041 : -831855483) {
                           case -831855483:
                              return;
                           case 595990041:
                              this.lastClickedSlot = var1.getSlot();
                              SlotContent var6 = _jvm_bridge_228(this, var1.getSlot());
                              switch (var6 != null ? 326671493 : 1880911170) {
                                 case 326671493:
                                    this.lastClickedItem = var6;
                                    MenuClickType var7 = _jvm_bridge_229(var1);
                                    var6.doClick(this, this.viewer, var7);
                                    return;
                                 case 1880911170:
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
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private SlotContent _native_api_103(int var1) {
      switch ((6144 * 6145 & 1) != 0 ? -1706168965 : 751459097) {
         case -1706168965:
            throw null;
         case 751459097:
            return _jvm_bridge_230(this.layers, var1);
         default:
            throw null;
      }
   }

   private void _native_api_104(String var1) {
      switch ((7008 * 7009 & 1) != 0 ? -1247184988 : 1734653243) {
         case -1247184988:
            throw null;
         case 1734653243:
            _jvm_bridge_231(this.title, var1);
            return;
         default:
            throw null;
      }
   }

   private void _native_api_105(String var1) {
      if ((7541 * 7542 & 1) != 0) {
         throw null;
      } else {
         Commands var2 = (Commands)_jvm_bridge_232(this.config).get(var1);
         if (var2 != null && !_jvm_bridge_233(var2)) {
            ExecuteContext var3 = _jvm_bridge_234(this, var1);

            try {
               _jvm_bridge_235(var2, var3, this);
            } catch (Throwable var7) {
               if (var3 != null) {
                  try {
                     _jvm_bridge_237(var3);
                  } catch (Throwable var6) {
                     var7.addSuppressed(var6);
                  }
               }

               throw var7;
            }

            if (var3 != null) {
               _jvm_bridge_236(var3);
            }
         }
      }
   }

   private PlaceholderResolverList _native_api_106() {
      switch ((8285 * 8286 & 1) != 0 ? 849113765 : 225509190) {
         case 225509190:
            return this.resolvers;
         case 849113765:
            throw null;
         default:
            throw null;
      }
   }

   private Inventory _native_api_107() {
      switch ((7288 * 7289 & 1) != 0 ? -1935182535 : -2057739466) {
         case -2057739466:
            return _jvm_bridge_238(this.inventoryLike);
         case -1935182535:
            throw null;
         default:
            throw null;
      }
   }

   private SlotContent[] _native_api_108() {
      switch ((4634 * 4635 & 1) != 0 ? -705191206 : 112110482) {
         case -705191206:
            throw null;
         case 112110482:
            return _jvm_bridge_239(this.layers);
         default:
            throw null;
      }
   }

   private SlotContent[] _native_api_109() {
      switch ((9836 * 9837 & 1) != 0 ? -387967584 : 1100302744) {
         case -387967584:
            throw null;
         case 1100302744:
            return _jvm_bridge_240(this.layers);
         default:
            throw null;
      }
   }

   private SlotContent _native_api_110() {
      switch ((2331 * 2332 & 1) != 0 ? -140416295 : 1757009773) {
         case -140416295:
            throw null;
         case 1757009773:
            return this.lastClickedItem;
         default:
            throw null;
      }
   }

   private long _native_api_111() {
      switch ((7162 * 7163 & 1) != 0 ? 1785510511 : 1452619317) {
         case 1452619317:
            return this.lastClickTime;
         case 1785510511:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_112(String var1, String var2) {
      switch ((6472 * 6473 & 1) != 0 ? -1017689660 : -274153625) {
         case -1017689660:
            throw null;
         case -274153625:
            this.args.put(var1, var2);
            _jvm_bridge_242(this.argsPlaceholders, var1, _jvm_bridge_241(this, var1));
            return;
         default:
            throw null;
      }
   }

   private void _native_api_113(PlaceholderResolver<Menu> var1) {
      switch ((858 * 859 & 1) != 0 ? 710710966 : -1147471433) {
         case -1147471433:
            _jvm_bridge_243(this.resolvers, var1);
            return;
         case 710710966:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_114() {
      switch ((5372 * 5373 & 1) != 0 ? -580903369 : 37349386) {
         case -580903369:
            throw null;
         case 37349386:
            String var10000 = String.valueOf(this.loader);
            String var10001 = String.valueOf(this.config);
            String var3 = String.valueOf(this.viewer);
            String var2 = var10001;
            String var1 = var10000;
            return new String(
                  new char[]{
                     (char)('藷' ^ '薺'),
                     (char)('붟' ^ '뷺'),
                     (char)(24061 ^ 23955),
                     (char)(29211 ^ 29294),
                     (char)(28696 ^ 28771),
                     (char)('붪' ^ '뷆'),
                     (char)(10661 ^ 10698),
                     (char)('邅' ^ '郤'),
                     (char)(10422 ^ 10450),
                     (char)('옆' ^ '왣'),
                     (char)(19374 ^ 19420),
                     (char)(22241 ^ 22236)
                  }
               )
               + var1
               + new String(
                  new char[]{
                     (char)('볹' ^ '볕'),
                     (char)('댈' ^ '댨'),
                     (char)(27199 ^ 27228),
                     (char)(14050 ^ 13965),
                     (char)('藴' ^ '薚'),
                     (char)(31680 ^ 31654),
                     (char)('펪' ^ '폃'),
                     (char)(29049 ^ 28958),
                     (char)(6387 ^ 6350)
                  }
               )
               + var2
               + new String(
                  new char[]{
                     (char)('ꆚ' ^ 'ꆶ'),
                     (char)(20310 ^ 20342),
                     (char)(11026 ^ 11108),
                     (char)(10501 ^ 10604),
                     (char)('踨' ^ '蹍'),
                     (char)('魦' ^ '鬑'),
                     (char)(25697 ^ 25604),
                     (char)(14785 ^ 14771),
                     (char)('\ued29' ^ '\ued14')
                  }
               )
               + var3
               + new String(new char[]{(char)(17029 ^ 17144)});
         default:
            throw null;
      }
   }

   private static <R> R _native_api_115(String var0, IntFunction<R> var1) {
      if ((3528 * 3529 & 1) != 0) {
         throw null;
      } else {
         try {
            double var2 = _jvm_bridge_244(var0);
            return (R)var1.apply((int)var2);
         } catch (FastExpressionParser.MathFormatException var4) {
            return null;
         }
      }
   }

   private NamespacedKey _native_api_116() {
      switch ((321 * 322 & 1) != 0 ? 1666199022 : 244969661) {
         case 244969661:
            return _jvm_bridge_245(this.config);
         case 1666199022:
            throw null;
         default:
            throw null;
      }
   }

   private Menu _native_api_117() {
      switch ((8641 * 8642 & 1) != 0 ? -1868714452 : -918068743) {
         case -1868714452:
            throw null;
         case -918068743:
            return this.upperMenu;
         default:
            throw null;
      }
   }

   private void _native_api_118(Menu var1) {
      switch ((5097 * 5098 & 1) != 0 ? -2010880710 : 1588818125) {
         case -2010880710:
            throw null;
         case 1588818125:
            this.upperMenu = var1;
            return;
         default:
            throw null;
      }
   }

   private Menu _native_api_119() {
      switch ((411 * 412 & 1) != 0 ? -2121750605 : -1649479511) {
         case -2121750605:
            throw null;
         case -1649479511:
            return this.previousMenu;
         default:
            throw null;
      }
   }

   private MenuMatrix _native_api_120() {
      switch ((4105 * 4106 & 1) != 0 ? -876883961 : 1152670670) {
         case -876883961:
            throw null;
         case 1152670670:
            return this.layers;
         default:
            throw null;
      }
   }

   private SlotContent _native_api_121(String var1, SlotFactory var2, SlotBuildReason var3) {
      switch ((5607 * 5608 & 1) != 0 ? -1305451919 : -899239581) {
         case -1305451919:
            throw null;
         case -899239581:
            return _jvm_bridge_246(var2, this);
         default:
            throw null;
      }
   }

   private Command<ExecuteContext> _native_api_122() {
      switch ((4012 * 4013 & 1) != 0 ? 760473318 : 864661635) {
         case 760473318:
            throw null;
         case 864661635:
            return _jvm_bridge_247();
         default:
            throw null;
      }
   }

   private MenuConfig _native_api_123() {
      switch ((7460 * 7461 & 1) != 0 ? -1022200209 : -1705431997) {
         case -1705431997:
            return this.config;
         case -1022200209:
            throw null;
         default:
            throw null;
      }
   }

   private MenuLoader _native_api_124() {
      switch ((3339 * 3340 & 1) != 0 ? -385286665 : 214905801) {
         case -385286665:
            throw null;
         case 214905801:
            return this.loader;
         default:
            throw null;
      }
   }

   private Player _native_api_125() {
      switch ((7761 * 7762 & 1) != 0 ? 507849769 : 1652504412) {
         case 507849769:
            throw null;
         case 1652504412:
            return this.viewer;
         default:
            throw null;
      }
   }

   private Animator _native_api_126() {
      switch ((6422 * 6423 & 1) != 0 ? -2101992399 : -472662115) {
         case -2101992399:
            throw null;
         case -472662115:
            return this.animator;
         default:
            throw null;
      }
   }

   private void _native_api_127(Animator var1) {
      switch ((4480 * 4481 & 1) != 0 ? 414226381 : -1006128700) {
         case -1006128700:
            switch (this.animator != null ? 211679047 : -2028769461) {
               case 211679047:
                  _jvm_bridge_249(this.animator, _jvm_bridge_248(this), this);
               case -2028769461:
                  this.animator = var1;
                  return;
               default:
                  throw null;
            }
         case 414226381:
            throw null;
         default:
            throw null;
      }
   }

   private int _native_api_128() {
      switch ((5316 * 5317 & 1) != 0 ? 628114352 : -2095539603) {
         case -2095539603:
            return this.lastClickedSlot;
         case 628114352:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_129(Object var1, List var2) {
      switch ((7617 * 7618 & 1) != 0 ? 291708144 : -1027269803) {
         case -1027269803:
            _jvm_bridge_250(this, (ExecuteContext)var1, var2);
            return;
         case 291708144:
            throw null;
         default:
            throw null;
      }
   }

   private Object _native_api_130(String var1) {
      switch ((8539 * 8540 & 1) != 0 ? 19604546 : 789477529) {
         case 19604546:
            throw null;
         case 789477529:
            return this.args.get(var1);
         default:
            throw null;
      }
   }

   private void _native_api_131(String var1) {
      switch ((5635 * 5636 & 1) != 0 ? 1551481107 : -1165910048) {
         case -1165910048:
            _jvm_bridge_252(this.argsPlaceholders, var1, _jvm_bridge_251(this, var1));
            return;
         case 1551481107:
            throw null;
         default:
            throw null;
      }
   }

   private Object _native_api_132(String var1) {
      switch ((9027 * 9028 & 1) != 0 ? 23505907 : -1783170182) {
         case -1783170182:
            return this.args.get(var1);
         case 23505907:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_133(String var1) {
      switch ((8272 * 8273 & 1) != 0 ? 1683480061 : 1402277265) {
         case 1402277265:
            _jvm_bridge_254(this.inventoryLike, _jvm_bridge_253(var1));
            return;
         case 1683480061:
            throw null;
         default:
            throw null;
      }
   }

   private static OfflinePlayer _native_api_134(Menu var0) {
      switch ((1613 * 1614 & 1) != 0 ? 905540658 : 328705922) {
         case 328705922:
            return var0.viewer();
         case 905540658:
            throw null;
         default:
            throw null;
      }
   }

   private static Object _native_api_135(String var0) {
      if ((144 * 145 & 1) != 0) {
         throw null;
      } else {
         try {
            return _jvm_bridge_255().format(_jvm_bridge_256(var0));
         } catch (FastExpressionParser.MathFormatException var2) {
            _jvm_bridge_257().error(_jvm_bridge_258(var2), var2);
            return null;
         }
      }
   }

   private static Object _native_api_136(String var0) {
      switch ((3483 * 3484 & 1) != 0 ? 168296790 : 1636541290) {
         case 168296790:
            throw null;
         case 1636541290:
            Random var10001 = _jvm_bridge_259();
            Objects.requireNonNull(var10001);
            return _jvm_bridge_261(var0, _jvm_bridge_260(var10001));
         default:
            throw null;
      }
   }

   private static Object _native_api_137(Menu var0) {
      switch ((6772 * 6773 & 1) != 0 ? -2088385124 : -781362416) {
         case -2088385124:
            throw null;
         case -781362416:
            return Boolean.valueOf(((switch (var0.previousMenu() != null ? 164695805 : 407155726) {
               case 164695805 -> {
                  yield 1827830253 ^ 1827830252;
                  switch (322306496) {
                     case 322306496:
                     default:
                        throw null;
                  }
               }
               case 407155726 -> 1973999270 ^ 1973999270;
               default -> throw null;
            }) != 0));
         default:
            throw null;
      }
   }

   private static Object _native_api_138(Menu var0) {
      switch ((6556 * 6557 & 1) != 0 ? -757883857 : 892326357) {
         case -757883857:
            throw null;
         case 892326357:
            return Objects.requireNonNullElse(
               _jvm_bridge_262(var0.config()),
               NamespacedKey.minecraft(
                  new String(
                     new char[]{
                        (char)(11327 ^ 11338),
                        (char)(13094 ^ 13128),
                        (char)(6796 ^ 6882),
                        (char)(28963 ^ 28994),
                        (char)('\ud7a8' ^ 'ퟅ'),
                        (char)('긣' ^ '깆'),
                        (char)(5761 ^ 5861)
                     }
                  )
               )
            );
         default:
            throw null;
      }
   }

   private static Consumer _jvm_bridge_139(AbstractMenu var0) {
      return var1 -> this._native_api_133(var1);
   }

   private static Consumer _jvm_bridge_140(AbstractMenu var0) {
      return var1 -> this._native_api_131(var1);
   }

   private static Runnable _jvm_bridge_141(AbstractMenu var0) {
      return var0::resyncIfStillOpen;
   }

   private static Supplier _jvm_bridge_142(AbstractMenu var0, String var1) {
      return () -> this._native_api_130(var1);
   }

   private static Supplier _jvm_bridge_143(AbstractMenu var0, String var1) {
      return () -> this._native_api_132(var1);
   }

   private static IntFunction _jvm_bridge_144(Random var0) {
      return var0::nextInt;
   }

   private static ContextualPlaceholder _jvm_bridge_145() {
      return var0 -> _native_api_138(var0);
   }

   private static ContextualPlaceholder _jvm_bridge_146() {
      return var0 -> _native_api_137(var0);
   }

   private static ContextualPlaceholder _jvm_bridge_147() {
      return Menu::lastClickedSlot;
   }

   private static SimplePlaceholder _jvm_bridge_148(Random var0) {
      return var0::nextBoolean;
   }

   private static ParameterizedPlaceholder _jvm_bridge_149() {
      return var0 -> _native_api_136(var0);
   }

   private static ParameterizedPlaceholder _jvm_bridge_150() {
      return var0 -> _native_api_135(var0);
   }

   private static Function _jvm_bridge_151() {
      return var0 -> _native_api_134(var0);
   }

   private static Set _jvm_bridge_152() {
      return _f_523f3d();
   }

   private static Set _jvm_bridge_153() {
      return _f_53d07f();
   }

   private static Set _jvm_bridge_154() {
      return _f_681464();
   }

   private static InventoryType _jvm_bridge_155(MenuConfig var0) {
      return var0.invType();
   }

   private static int _jvm_bridge_156(MenuConfig var0) {
      return var0.size();
   }

   private static InventoryType _jvm_bridge_157(MenuConfig var0) {
      return var0.invType();
   }

   private static void _jvm_bridge_158(AbstractMenu var0, boolean var1) {
      var0.open(var1);
   }

   private static boolean _jvm_bridge_159(MenuConfig var0, Menu var1) {
      return var0.canOpenFrom(var1);
   }

   private static NamespacedKey _jvm_bridge_160(MenuConfig var0) {
      return var0.id();
   }

   private static NamespacedKey _jvm_bridge_161(MenuConfig var0) {
      return var0.id();
   }

   private static Set _jvm_bridge_162(MenuConfig var0) {
      return var0.onlyOpenFrom();
   }

   private static String _jvm_bridge_163(String var0, Object[] var1) {
      return MessageFormatter.apply(var0, var1);
   }

   private static int _jvm_bridge_164(MenuConfig var0) {
      return var0.size();
   }

   private static String _jvm_bridge_165(StringWatcher var0) {
      return var0.data();
   }

   private static String _jvm_bridge_166(AbstractMenu var0, String var1) {
      return var0.setPlaceholders(var1);
   }

   private static Component _jvm_bridge_167(String var0) {
      return MiniMessage.deserialize(var0);
   }

   private static InventoryType _jvm_bridge_168(MenuConfig var0) {
      return var0.invType();
   }

   private static void _jvm_bridge_169(BukkitInventory var0) {
      var0.clear();
   }

   private static void _jvm_bridge_170(BukkitInventory var0, Player var1) {
      var0.show(var1);
   }

   private static void _jvm_bridge_171(Animator var0, int var1) {
      var0.setPos(var1);
   }

   private static Animator.AnimatorContext _jvm_bridge_172(MenuConfig var0) {
      return var0.animation();
   }

   private static Animator.AnimatorContext _jvm_bridge_173(MenuConfig var0) {
      return var0.animation();
   }

   private static Animator _jvm_bridge_174(Animator.AnimatorContext var0) {
      return var0.createAnimator();
   }

   private static void _jvm_bridge_175(MenuMatrix var0) {
      var0.clear();
   }

   private static void _jvm_bridge_176(AbstractMenu var0, String var1) {
      var0.onEvent(var1);
   }

   private static boolean _jvm_bridge_177(UUID var0) {
      return isAnimationsDisabled(var0);
   }

   private static boolean _jvm_bridge_178(Animator var0) {
      return var0.isEnd();
   }

   private static void _jvm_bridge_179(Animator var0, int var1) {
      var0.setPos(var1);
   }

   private static SlotContent[] _jvm_bridge_180(MenuMatrix var0) {
      return var0.getAnimationLayer();
   }

   private static void _jvm_bridge_181(Animator var0, SlotContent[] var1, Menu var2) {
      var0.forceEnd(var1, var2);
   }

   private static SlotContent[] _jvm_bridge_182(MenuMatrix var0) {
      return var0.getAnimationLayer();
   }

   private static void _jvm_bridge_183(Animator var0, SlotContent[] var1, Menu var2) {
      var0.tick(var1, var2);
   }

   private static Inventory _jvm_bridge_184(BukkitInventory var0) {
      return var0.getInventory();
   }

   private static void _jvm_bridge_185(MenuLoader var0, Menu var1) {
      var0.registerOpen(var1);
   }

   private static void _jvm_bridge_186(AbstractMenu var0) {
      var0.generate0();
   }

   private static Plugin _jvm_bridge_187(MenuLoader var0) {
      return var0.plugin();
   }

   private static Runnable _jvm_bridge_188(AbstractMenu var0) {
      return _lambda_bridge_62(var0);
   }

   private static Inventory _jvm_bridge_189(BukkitInventory var0) {
      return var0.getInventory();
   }

   private static void _jvm_bridge_190(AbstractMenu var0) {
      var0.refresh();
   }

   private static boolean _jvm_bridge_191(Animator var0) {
      return var0.isEnd();
   }

   private static SlotContent[] _jvm_bridge_192(MenuMatrix var0) {
      return var0.getAnimationLayer();
   }

   private static boolean _jvm_bridge_193(Animator var0, SlotContent[] var1, Menu var2) {
      return var0.advance(var1, var2);
   }

   private static boolean _jvm_bridge_194(MenuMatrix var0) {
      return var0.doTick();
   }

   private static void _jvm_bridge_195(AbstractMenu var0) {
      var0.flush();
   }

   private static boolean _jvm_bridge_196(Animator var0) {
      return var0.isEnd();
   }

   private static boolean _jvm_bridge_197(MenuMatrix var0) {
      return var0.hasTickingItems();
   }

   private static void _jvm_bridge_198(AbstractMenu var0, boolean var1) {
      var0.open(var1);
   }

   private static SlotContent[] _jvm_bridge_199(MenuMatrix var0) {
      return var0.getAnimationLayer();
   }

   private static void _jvm_bridge_200(AbstractMenu var0) {
      var0.generate0();
   }

   private static SlotContent _jvm_bridge_201(MenuMatrix var0, int var1) {
      return var0.getItemInSlot(var1);
   }

   private static SlotContent[] _jvm_bridge_202(MenuMatrix var0) {
      return var0.getBaseLayer();
   }

   private static SlotContent[] _jvm_bridge_203(MenuMatrix var0) {
      return var0.getBaseLayer();
   }

   private static void _jvm_bridge_204(MenuConfig var0, Menu var1, SlotContent[] var2) {
      var0.fill(var1, var2);
   }

   private static void _jvm_bridge_205(AbstractMenu var0) {
      var0.generate();
   }

   private static void _jvm_bridge_206(AbstractMenu var0, String var1) {
      var0.onEvent(var1);
   }

   private static String _jvm_bridge_207(MenuConfig var0) {
      return var0.title();
   }

   private static String _jvm_bridge_208(AbstractMenu var0, String var1) {
      return var0.setPlaceholders(var1);
   }

   private static void _jvm_bridge_209(StringWatcher var0, String var1) {
      var0.setData(var1);
   }

   private static void _jvm_bridge_210(AbstractMenu var0) {
      var0.flush();
   }

   private static void _jvm_bridge_211(MenuLoader var0, Menu var1) {
      var0.updateTicker(var1);
   }

   private static SlotContent[] _jvm_bridge_212(BukkitInventory var0) {
      return var0.getItems();
   }

   private static void _jvm_bridge_213(MenuMatrix var0, SlotContent[] var1) {
      var0.flushTo(var1);
   }

   private static void _jvm_bridge_214(AbstractMenu var0) {
      var0.syncItems();
   }

   private static void _jvm_bridge_215(BukkitInventory var0, Player var1) {
      var0.sync(var1);
   }

   private static String _jvm_bridge_216(PlaceholderResolverList var0, String var1, Object var2) {
      return var0.setPlaceholders(var1, var2);
   }

   private static String _jvm_bridge_217(AbstractMenu var0, String var1) {
      return var0.setPlaceholders(var1);
   }

   private static void _jvm_bridge_218(AbstractMenu var0, Object var1, String var2) {
      var0.executeCommand((ExecuteContext)var1, var2);
   }

   private static SlotFactory _jvm_bridge_219(MenuConfig var0, String var1, Menu var2) {
      return var0.resolveSlotBuilder(var1, var2);
   }

   private static void _jvm_bridge_220(MenuLoader var0, Menu var1) {
      var0.unregisterOpen(var1);
   }

   private static void _jvm_bridge_221(BukkitInventory var0, Player var1) {
      var0.onClose(var1);
   }

   private static void _jvm_bridge_222(AbstractMenu var0, String var1) {
      var0.onEvent(var1);
   }

   private static Set _jvm_bridge_223(MenuConfig var0) {
      return var0.inputSlots();
   }

   private static Inventory _jvm_bridge_224(BukkitInventory var0) {
      return var0.getInventory();
   }

   private static Set _jvm_bridge_225(MenuConfig var0) {
      return var0.inputSlots();
   }

   private static Inventory _jvm_bridge_226(BukkitInventory var0) {
      return var0.getInventory();
   }

   private static Set _jvm_bridge_227(MenuConfig var0) {
      return var0.inputSlots();
   }

   private static SlotContent _jvm_bridge_228(AbstractMenu var0, int var1) {
      return var0.findItemInSlot(var1);
   }

   private static MenuClickType _jvm_bridge_229(InventoryClickEvent var0) {
      return MenuClickType.getClickType(var0);
   }

   private static SlotContent _jvm_bridge_230(MenuMatrix var0, int var1) {
      return var0.getItemInSlot(var1);
   }

   private static void _jvm_bridge_231(StringWatcher var0, String var1) {
      var0.setData(var1);
   }

   private static Map _jvm_bridge_232(MenuConfig var0) {
      return var0.eventHandlers();
   }

   private static boolean _jvm_bridge_233(Commands var0) {
      return var0.isEmpty();
   }

   private static ExecuteContext _jvm_bridge_234(Menu var0, String var1) {
      return ExecuteContext.of(var0, var1);
   }

   private static boolean _jvm_bridge_235(Commands var0, PlayerContext var1, PlaceholderApplier var2) {
      return var0.test(var1, var2);
   }

   private static void _jvm_bridge_236(ExecuteContext var0) {
      var0.close();
   }

   private static void _jvm_bridge_237(ExecuteContext var0) {
      var0.close();
   }

   private static Inventory _jvm_bridge_238(BukkitInventory var0) {
      return var0.getInventory();
   }

   private static SlotContent[] _jvm_bridge_239(MenuMatrix var0) {
      return var0.getBaseLayer();
   }

   private static SlotContent[] _jvm_bridge_240(MenuMatrix var0) {
      return var0.getAnimationLayer();
   }

   private static Supplier _jvm_bridge_241(AbstractMenu var0, String var1) {
      return _lambda_bridge_63(var0, var1);
   }

   private static void _jvm_bridge_242(SimplePlaceholders var0, String var1, Supplier var2) {
      var0.set(var1, var2);
   }

   private static void _jvm_bridge_243(PlaceholderResolverList var0, PlaceholderResolver var1) {
      var0.addResolver(var1);
   }

   private static double _jvm_bridge_244(String var0) {
      return FastExpressionParser.parse(var0);
   }

   private static NamespacedKey _jvm_bridge_245(MenuConfig var0) {
      return var0.id();
   }

   private static SlotContent _jvm_bridge_246(SlotFactory var0, Menu var1) {
      return var0.buildIfVisible(var1);
   }

   private static Command _jvm_bridge_247() {
      return MenuCommands.getCommands();
   }

   private static SlotContent[] _jvm_bridge_248(AbstractMenu var0) {
      return var0.animationMask();
   }

   private static void _jvm_bridge_249(Animator var0, SlotContent[] var1, Menu var2) {
      var0.forceEnd(var1, var2);
   }

   private static void _jvm_bridge_250(AbstractMenu var0, ExecuteContext var1, List var2) {
      var0.runCommands(var1, var2);
   }

   private static Supplier _jvm_bridge_251(AbstractMenu var0, String var1) {
      return _lambda_bridge_64(var0, var1);
   }

   private static void _jvm_bridge_252(SimplePlaceholders var0, String var1, Supplier var2) {
      var0.set(var1, var2);
   }

   private static Component _jvm_bridge_253(String var0) {
      return MiniMessage.deserialize(var0);
   }

   private static void _jvm_bridge_254(BukkitInventory var0, Component var1) {
      var0.setTitle(var1);
   }

   private static DecimalFormat _jvm_bridge_255() {
      return _f_ceddbf();
   }

   private static double _jvm_bridge_256(String var0) {
      return FastExpressionParser.parse(var0);
   }

   private static Logger _jvm_bridge_257() {
      return _f_53eb0f();
   }

   private static String _jvm_bridge_258(FastExpressionParser.MathFormatException var0) {
      return var0.getMessage();
   }

   private static Random _jvm_bridge_259() {
      return _f_897738();
   }

   private static IntFunction _jvm_bridge_260(Random var0) {
      return _lambda_bridge_65(var0);
   }

   private static Object _jvm_bridge_261(String var0, IntFunction var1) {
      return tryToInt(var0, var1);
   }

   private static NamespacedKey _jvm_bridge_262(MenuConfig var0) {
      return var0.id();
   }
}
