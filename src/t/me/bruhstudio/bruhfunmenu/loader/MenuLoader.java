package t.me.bruhstudio.bruhfunmenu.loader;

import dev.by1337.core.util.misc.Pair;
import dev.by1337.yaml.codec.DataResult;
import dev.by1337.yaml.codec.YamlCodec;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
import org.bukkit.Bukkit;
import org.bukkit.Keyed;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitTask;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import t.me.bruhstudio.bruhfunmenu.hook.ResourcePackTracker;
import t.me.bruhstudio.bruhfunmenu.io.FileWatcher;
import t.me.bruhstudio.bruhfunmenu.menu.Menu;
import t.me.bruhstudio.bruhfunmenu.registry.RegistryLike;

public class MenuLoader implements Listener {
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
   public static final String RP_DIR = "rp";
   public static final String NO_RP_DIR = "no-rp";
   private final MenuCodecRegistry menuCodecRegistry = new MenuCodecRegistry();
   private final RegistryLike<MenuConfig> rpMenus = new RegistryLike<>();
   private final RegistryLike<MenuConfig> noRpMenus = new RegistryLike<>();
   private final RegistryLike<MenuConfig> allMenus = new RegistryLike<>();
   private final File homeDir;
   private final File rpDir;
   private final File noRpDir;
   private final Plugin plugin;
   private final Logger logger;
   private final ResourcePackTracker rpTracker;
   private BukkitTask ticker;
   @Nullable
   private FileWatcher rpWatcher;
   @Nullable
   private FileWatcher noRpWatcher;
   private final Map<Plugin, MenuSubLoader> subLoaders = new IdentityHashMap<>();
   private final Set<Menu> openMenus = Collections.newSetFromMap(new IdentityHashMap<>());
   private final List<Menu> tickBuffer = new ArrayList<>();
   private final boolean hotReload;
   private static String[] _c_c8f46f;
   private static byte[][] _b_3b0db5;

   public MenuLoader(File var1, Plugin var2) {
      this(var1, var2, false);
   }

   public MenuLoader(File var1, Plugin var2, boolean var3) {
      this.homeDir = var1;
      this.rpDir = new File(var1, new String(new char[]{(char)(31310 ^ 31292), (char)(8626 ^ 8642)}));
      this.noRpDir = new File(
         var1, new String(new char[]{(char)('꿻' ^ '꾕'), (char)('逕' ^ '遺'), (char)('\udce8' ^ '\udcc5'), (char)(25220 ^ 25334), (char)(16919 ^ 16999)})
      );
      this.plugin = var2;
      this.logger = var2.getSLF4JLogger();
      this.hotReload = var3;
      this.rpTracker = new ResourcePackTracker(var2);
   }

   private void onFileChange(Path var1) {
      this._native_api_51(var1);
   }

   private void hotReload() {
      this._native_api_52();
   }

   private void startTicker() {
      this._native_api_53();
   }

   private void tick() {
      this._native_api_54();
   }

   public void enable() {
      this._native_api_55();
   }

   public void reload() {
      this._native_api_56();
   }

   public void disable() {
      this._native_api_57();
   }

   private boolean isFlatRootLayout() {
      return this._native_api_58();
   }

   public void loadMenus() {
      this._native_api_59();
   }

   private void loadRootMenus() {
      this._native_api_60();
   }

   public void closeAllOpenMenus() {
      this._native_api_61();
   }

   private void copyOpenMenus() {
      this._native_api_62();
   }

   private void clearRegistries() {
      this._native_api_63();
   }

   private void rebuildAllMenus() {
      this._native_api_64();
   }

   private void ensureDir(File var1) {
      this._native_api_65(var1);
   }

   private void recursiveLoad(File var1, RegistryLike<MenuConfig> var2) {
      this._native_api_66(var1, var2);
   }

   public Menu create(NamespacedKey var1, Player var2, @Nullable Menu var3) {
      return this._native_api_67(var1, var2, var3);
   }

   public Menu create(String var1, Player var2, @Nullable Menu var3) {
      return this._native_api_68(var1, var2, var3);
   }

   public YamlCodec<? extends MenuConfig> findMenuCodec(String var1) {
      return this._native_api_69(var1);
   }

   public YamlCodec<? extends MenuConfig> findMenuCodec(NamespacedKey var1) {
      return this._native_api_70(var1);
   }

   public MenuConfig findMenuConfig(String var1) {
      return this._native_api_71(var1);
   }

   public MenuConfig findMenuConfig(String var1, @Nullable Player var2) {
      return this._native_api_72(var1, var2);
   }

   @Nullable
   public MenuConfig lookup(String var1, @Nullable Player var2) {
      return this._native_api_73(var1, var2);
   }

   @Nullable
   public MenuConfig lookup(NamespacedKey var1, @Nullable Player var2) {
      return this._native_api_74(var1, var2);
   }

   public void registerSubLoader(Plugin var1, MenuSubLoader var2) {
      this._native_api_75(var1, var2);
   }

   public void unregisterSubLoader(Plugin var1) {
      this._native_api_76(var1);
   }

   void onReload(MenuSubLoader var1) {
      this._native_api_77(var1);
   }

   public void registerOpen(Menu var1) {
      this._native_api_78(var1);
   }

   public void updateTicker(Menu var1) {
      this._native_api_79(var1);
   }

   public void unregisterOpen(Menu var1) {
      this._native_api_80(var1);
   }

   @EventHandler
   public void onClick(InventoryClickEvent var1) {
      this._native_api_81(var1);
   }

   @EventHandler
   public void onClick(InventoryDragEvent var1) {
      this._native_api_82(var1);
   }

   @EventHandler
   public void onClose(InventoryCloseEvent var1) {
      this._native_api_83(var1);
   }

   public MenuCodecRegistry codecRegistry() {
      return this._native_api_84();
   }

   public RegistryLike<MenuConfig> menus() {
      return this._native_api_85();
   }

   public RegistryLike<MenuConfig> rpMenus() {
      return this._native_api_86();
   }

   public RegistryLike<MenuConfig> noRpMenus() {
      return this._native_api_87();
   }

   public ResourcePackTracker resourcePackTracker() {
      return this._native_api_88();
   }

   public boolean hasResourcePack(@Nullable Player var1) {
      return this._native_api_89(var1);
   }

   public File homeDir() {
      return this._native_api_90();
   }

   public File rpDir() {
      return this._native_api_91();
   }

   public File noRpDir() {
      return this._native_api_92();
   }

   public Plugin plugin() {
      return this._native_api_93();
   }

   public Logger logger() {
      return this._native_api_94();
   }

   private static Runnable _lambda_bridge_46(MenuLoader var0) {
      return _jvm_bridge_95(var0);
   }

   private static Runnable _lambda_bridge_47(MenuLoader var0) {
      return _jvm_bridge_96(var0);
   }

   private static Consumer _lambda_bridge_48(MenuLoader var0) {
      return _jvm_bridge_97(var0);
   }

   private static Consumer _lambda_bridge_49(MenuLoader var0) {
      return _jvm_bridge_98(var0);
   }

   private static Consumer _lambda_bridge_50(MenuLoader var0) {
      return _jvm_bridge_99(var0);
   }

   private static void _sec_8f4de6() {
   }

   static {
      _native_clinit_100();
   }

   private static String _str_34337a(int var0, int var1) {
      String var2 = _c_c8f46f[var0];
      switch (var2 != null ? -751527118 : -348787724) {
         case -751527118:
            return var2;
         case -348787724:
            byte[] var3 = _b_3b0db5[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               60, 71, 30, 86, -111, 97, 51, -3, -91, 57, 0, -94, 67, 114, -123, 121, 67, -112, 34, -36, -89, 61, 44, 32, -45, -2, -123, -29, -3, 16, -43, 7
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 269236305 : -1393760069) {
                  case -1393760069:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_c8f46f[var0] = var7;
                     return var7;
                  case 269236305:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-1445070856) {
                        case -1445070856:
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
      _b_3b0db5[0] = new byte[]{
         71,
         -109,
         61,
         7,
         -55,
         -80,
         89,
         -76,
         -9,
         -84,
         56,
         -6,
         17,
         -73,
         -86,
         42,
         94,
         72,
         13,
         -113,
         -17,
         -88,
         29,
         96,
         -50,
         45,
         -96,
         -84,
         -32,
         -43,
         -13,
         91,
         120,
         -105,
         38,
         75,
         -41,
         -87,
         89,
         -93,
         -19,
         -10,
         106,
         -14,
         27,
         -87,
         -70,
         100,
         16,
         74,
         28,
         -63,
         -4,
         -25,
         19,
         115,
         -118
      };
      _b_3b0db5[1] = new byte[]{
         -31,
         -103,
         10,
         -103,
         111,
         -70,
         110,
         42,
         81,
         -90,
         15,
         100,
         -73,
         -67,
         -99,
         -76,
         -8,
         66,
         58,
         17,
         73,
         -94,
         42,
         -2,
         104,
         39,
         -105,
         50,
         70,
         -33,
         -60,
         -59,
         -34,
         -99,
         17,
         -43,
         113,
         -93
      };
      _b_3b0db5[2] = new byte[]{
         98,
         10,
         82,
         59,
         -20,
         41,
         54,
         -120,
         -46,
         53,
         73,
         -52,
         58,
         58,
         -128,
         21,
         62,
         -46,
         114,
         -3,
         -36,
         126,
         103,
         71,
         -94,
         -75,
         -128,
         -92,
         -116,
         80,
         -107,
         60,
         4,
         16,
         70
      };
      _b_3b0db5[3] = new byte[]{-16, 59, -106, -58, 93};
      _b_3b0db5[4] = new byte[]{-1, 97, -31, 118, 17, 82, -57, -47, 41, 68, -14, -125, -38, 69};
      _b_3b0db5[5] = new byte[]{-23, 74, 53, 21, 92, 104, 76, -66, 112, 33, 58, -17, -118, 119, -82, 42, -40, -102, 28, -97, 112, 36, 1, 111};
      _b_3b0db5[6] = new byte[]{4, 47, 107, -85, -22, 27, 80, 2, -64};
      _b_3b0db5[7] = new byte[]{116, -59, -76, 93, -106, -18, -102};
      _b_3b0db5[8] = new byte[]{89, 119, -113, -5, -32};
      _b_3b0db5[9] = new byte[]{-91, -119, -45, -116, 8, -82};
   }

   private void _native_api_51(Path var1) {
      switch ((4185 * 4186 & 1) != 0 ? -670134271 : -824072211) {
         case -824072211:
            _jvm_bridge_101(this);
            return;
         case -670134271:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_52() {
      if ((3387 * 3388 & 1) != 0) {
         throw null;
      } else {
         if (!this.plugin.getServer().isStopping()) {
            if (!Bukkit.isPrimaryThread()) {
               this.plugin.getServer().getScheduler().runTask(this.plugin, _jvm_bridge_102(this));
            } else {
               ArrayList var1 = new ArrayList();

               for (Player var3 : Bukkit.getOnlinePlayers()) {
                  InventoryHolder var5 = var3.getOpenInventory().getTopInventory().getHolder();
                  if (var5 instanceof Menu) {
                     Menu var4 = (Menu)var5;
                     if (var4.loader() == this) {
                        var1.add(_jvm_bridge_104(var3, _jvm_bridge_103(var4.config()).asString()));
                     }
                  }
               }

               _jvm_bridge_105(this);

               for (Pair var8 : var1) {
                  try {
                     Menu var9 = _jvm_bridge_108(this, (String)_jvm_bridge_106(var8), (Player)_jvm_bridge_107(var8), null);
                     var9.open();
                  } catch (Exception var6) {
                     if (var6.getMessage() != null
                        && var6.getMessage()
                           .contains(
                              new String(
                                 new char[]{
                                    (char)(4550 ^ 4491),
                                    (char)(15616 ^ 15717),
                                    (char)('銀' ^ '鋮'),
                                    (char)(30227 ^ 30310),
                                    (char)(19150 ^ 19182),
                                    (char)(7247 ^ 7201),
                                    (char)('흨' ^ '휇'),
                                    (char)(17808 ^ 17892),
                                    (char)(16520 ^ 16552),
                                    (char)(21299 ^ 21333),
                                    (char)(28725 ^ 28762),
                                    (char)('鰁' ^ '鱴'),
                                    (char)('\ue381' ^ '\ue3ef'),
                                    (char)('ꨛ' ^ 'ꩿ')
                                 }
                              )
                           )) {
                        this.logger.error(_str_34337a(0, 1028306237), _jvm_bridge_109(var8), ((Player)_jvm_bridge_110(var8)).getName());
                     } else {
                        Logger var10000 = this.logger;
                        String var10001 = _str_34337a(1, -1552040037);
                        Object[] var10002 = new Object[-43761955 + 43761958];
                        var10002[(115073605 ^ -115073605) + ((115073605 & -115073605) << 1)] = _jvm_bridge_111(var8);
                        var10002[-66836692 + 66836693] = ((Player)_jvm_bridge_112(var8)).getName();
                        var10002[-1197472148 ^ -1197472146] = var6;
                        var10000.error(var10001, var10002);
                     }
                  }
               }
            }
         }
      }
   }

   private void _native_api_53() {
      switch ((4996 * 4997 & 1) != 0 ? 1566562299 : -2013792118) {
         case -2013792118:
            switch (this.ticker != null ? 1101671026 : -245949999) {
               case 1101671026:
                  switch (this.ticker.isCancelled() ? -1741109845 : 635180881) {
                     case -1741109845:
                        break;
                     case 635180881:
                        return;
                     default:
                        throw null;
                  }
               case -245949999:
                  this.ticker = Bukkit.getScheduler().runTaskTimer(this.plugin, _jvm_bridge_113(this), 1L, 1L);
                  return;
               default:
                  throw null;
            }
         case 1566562299:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_54() {
      switch ((9018 * 9019 & 1) != 0 ? -837371005 : 2025069381) {
         case -837371005:
            throw null;
         case 2025069381:
            switch (this.openMenus.isEmpty() ? -333689329 : 2116384224) {
               case -333689329:
                  this.ticker.cancel();
                  this.ticker = null;
                  switch (1833123579) {
                     case 1833123579:
                        return;
                     default:
                        throw null;
                  }
               case 2116384224:
                  _jvm_bridge_114(this);
                  int var1 = 1992823094 ^ 1992823094;
                  int var2 = -109525189 + 109525189;

                  while (true) {
                     switch (var2 < this.tickBuffer.size() ? -958170634 : 1722186365) {
                        case -958170634:
                           Menu var3 = this.tickBuffer.get(var2);
                           switch (this.openMenus.contains(var3) ? 1570769368 : -852895798) {
                              case 1570769368:
                                 switch (var3.shouldTick() ? 11104731 : 945747830) {
                                    case 11104731:
                                       var3.tick();
                                       switch (var3.shouldTick() ? -1824037892 : -1629009454) {
                                          case -1824037892:
                                             var1 = 1099876264 ^ 1099876265;
                                          case -1629009454:
                                             break;
                                          default:
                                             throw null;
                                       }
                                    case 945747830:
                                       break;
                                    default:
                                       throw null;
                                 }
                              case -852895798:
                                 var2++;
                                 switch (-1149961646) {
                                    case -1149961646:
                                       continue;
                                    default:
                                       throw null;
                                 }
                              default:
                                 throw null;
                           }
                        case 1722186365:
                           this.tickBuffer.clear();
                           switch (var1 == 0 ? 1838391322 : 218445243) {
                              case 218445243:
                                 return;
                              case 1838391322:
                                 switch (this.ticker != null ? -145092794 : 1690840018) {
                                    case -145092794:
                                       this.ticker.cancel();
                                       this.ticker = null;
                                       return;
                                    case 1690840018:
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
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private void _native_api_55() {
      switch ((8346 * 8347 & 1) != 0 ? 1188974609 : 155545748) {
         case 155545748:
            _jvm_bridge_115(this.rpTracker);
            this.plugin.getServer().getPluginManager().registerEvents(this, this.plugin);
            _jvm_bridge_116(this);
            _jvm_bridge_117(this);
            switch (this.hotReload ? 1054631789 : -947239292) {
               case 1054631789:
                  switch (_jvm_bridge_118(this) ? -361272572 : 312375168) {
                     case -361272572:
                        this.rpWatcher = new FileWatcher(this.homeDir, _jvm_bridge_119(this));
                        _jvm_bridge_120(this.rpWatcher);
                        switch (341374781) {
                           case 341374781:
                              return;
                           default:
                              throw null;
                        }
                     case 312375168:
                        _jvm_bridge_121(this, this.rpDir);
                        _jvm_bridge_122(this, this.noRpDir);
                        this.rpWatcher = new FileWatcher(this.rpDir, _jvm_bridge_123(this));
                        _jvm_bridge_124(this.rpWatcher);
                        this.noRpWatcher = new FileWatcher(this.noRpDir, _jvm_bridge_125(this));
                        _jvm_bridge_126(this.noRpWatcher);
                        break;
                     default:
                        throw null;
                  }
               case -947239292:
                  return;
               default:
                  throw null;
            }
         case 1188974609:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_56() {
      switch ((4921 * 4922 & 1) != 0 ? -1706174066 : 596597988) {
         case -1706174066:
            throw null;
         case 596597988:
            _jvm_bridge_127(this);
            this.openMenus.clear();
            _jvm_bridge_128(this);
            _jvm_bridge_129(this);
            return;
         default:
            throw null;
      }
   }

   private void _native_api_57() {
      switch ((3285 * 3286 & 1) != 0 ? -1684417733 : -855263744) {
         case -1684417733:
            throw null;
         case -855263744:
            _jvm_bridge_130(this);
            this.openMenus.clear();
            _jvm_bridge_131(this);
            switch (this.ticker != null ? 345038739 : -731442675) {
               case 345038739:
                  this.ticker.cancel();
                  this.ticker = null;
               case -731442675:
                  HandlerList.unregisterAll(this);
                  switch (this.rpWatcher != null ? 392723953 : -2038521929) {
                     case 392723953:
                        _jvm_bridge_132(this.rpWatcher);
                     case -2038521929:
                        switch (this.noRpWatcher != null ? -1783207889 : 1743636262) {
                           case -1783207889:
                              _jvm_bridge_133(this.noRpWatcher);
                           case 1743636262:
                              _jvm_bridge_134(this.rpTracker);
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
   }

   private boolean _native_api_58() {
      switch ((114 * 115 & 1) != 0 ? -169898659 : -1397026295) {
         case -1397026295:
            return new File(
                  this.homeDir,
                  new String(
                     new char[]{
                        (char)('ꃖ' ^ 'ꃸ'),
                        (char)(28393 ^ 28303),
                        (char)(21772 ^ 21856),
                        (char)('ꨶ' ^ '꩗'),
                        (char)(23023 ^ 22939),
                        (char)(16223 ^ 16242),
                        (char)('\ue701' ^ '\ue773'),
                        (char)(14706 ^ 14621),
                        (char)('꼔' ^ '꽻'),
                        (char)(26141 ^ 26217),
                        (char)('쵙' ^ '쵴'),
                        (char)('겢' ^ '곎'),
                        (char)(17538 ^ 17635),
                        (char)(26101 ^ 25996),
                        (char)(16103 ^ 16008),
                        (char)(11092 ^ 11041),
                        (char)(17202 ^ 17222)
                     }
                  )
               )
               .isFile();
         case -169898659:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_59() {
      switch ((1970 * 1971 & 1) != 0 ? 468829152 : -332076635) {
         case -332076635:
            label21:
            switch (_jvm_bridge_135(this) ? 1196824120 : 2135665367) {
               case 1196824120:
                  _jvm_bridge_136(this, this.homeDir, this.noRpMenus);
                  switch (-1441043544) {
                     case -1441043544:
                        break label21;
                     default:
                        throw null;
                  }
               case 2135665367:
                  _jvm_bridge_137(this, this.rpDir);
                  _jvm_bridge_138(this, this.noRpDir);
                  _jvm_bridge_139(this);
                  _jvm_bridge_140(this, this.rpDir, this.rpMenus);
                  _jvm_bridge_141(this, this.noRpDir, this.noRpMenus);
                  if (this.rpMenus.size() == 0 && this.noRpMenus.size() == 0 && ".Guis-settings-cache".equals(this.homeDir.getName())) {
                     File parent = this.homeDir.getParentFile();
                     if (parent != null) {
                        File guis = new File(parent, "Guis");
                        if (guis.isDirectory()) {
                           File rp = new File(guis, "rp");
                           File noRp = new File(guis, "no-rp");
                           if (rp.isDirectory()) {
                              this.recursiveLoad(rp, this.rpMenus);
                           }
                           if (noRp.isDirectory()) {
                              this.recursiveLoad(noRp, this.noRpMenus);
                           }
                        }
                     }
                  }
                  break;
               default:
                  throw null;
            }

            _jvm_bridge_142(this);
            return;
         case 468829152:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_60() {
      switch ((9328 * 9329 & 1) != 0 ? -1108189855 : -1790558679) {
         case -1790558679:
            File[] var1 = this.homeDir.listFiles();
            switch (var1 != null ? 738988608 : -204745117) {
               case -204745117:
                  return;
               case 738988608:
                  File[] var2 = var1;
                  int var3 = var1.length;
                  int var4 = -351360631 ^ -351360631;

                  while (true) {
                     switch (var4 < var3 ? 1437431222 : 1793011260) {
                        case 1437431222:
                           File var5 = var2[var4];
                           label62:
                           switch (var5.isFile() ? 1529855774 : 691570845) {
                              case 691570845:
                                 break;
                              case 1529855774:
                                 String var6 = var5.getName();
                                 switch (!var6.endsWith(new String(new char[]{(char)(6332 ^ 6290), (char)('鹩' ^ '鸐'), (char)('삿' ^ '샒'), (char)('顶' ^ '頚')}))
                                    ? 1649528628
                                    : 1351338101) {
                                    case 1649528628:
                                       switch (var6.endsWith(
                                             new String(
                                                new char[]{
                                                   (char)(15691 ^ 15717),
                                                   (char)('\ud93a' ^ '\ud943'),
                                                   (char)(6546 ^ 6643),
                                                   (char)('膸' ^ '臕'),
                                                   (char)('퓉' ^ '풥')
                                                }
                                             )
                                          )
                                          ? -1131080224
                                          : -1565863138) {
                                          case -1565863138:
                                             break label62;
                                          case -1131080224:
                                             break;
                                          default:
                                             throw null;
                                       }
                                    case 1351338101:
                                       _jvm_bridge_143(this, var5, this.noRpMenus);
                                       break label62;
                                    default:
                                       throw null;
                                 }
                              default:
                                 throw null;
                           }

                           var4++;
                           switch (-1793579742) {
                              case -1793579742:
                                 continue;
                              default:
                                 throw null;
                           }
                        case 1793011260:
                           return;
                        default:
                           throw null;
                     }
                  }
               default:
                  throw null;
            }
         case -1108189855:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_61() {
      switch ((4508 * 4509 & 1) != 0 ? 1246066501 : 751723655) {
         case 751723655:
            switch (!this.openMenus.isEmpty() ? -864355431 : -1420093295) {
               case -1420093295:
                  return;
               case -864355431:
                  _jvm_bridge_144(this);
                  int var1 = (250974769 ^ -250974769) + ((250974769 & -250974769) << 1);

                  while (true) {
                     switch (var1 < this.tickBuffer.size() ? -968161906 : 1523973034) {
                        case -968161906:
                           Menu var2 = this.tickBuffer.get(var1);
                           Player var3 = var2.viewer();
                           switch (var3.isOnline() ? 1805895843 : 1592752308) {
                              case 1805895843:
                                 var3.closeInventory();
                              case 1592752308:
                                 var1++;
                                 switch (1135114976) {
                                    case 1135114976:
                                       continue;
                                    default:
                                       throw null;
                                 }
                              default:
                                 throw null;
                           }
                        case 1523973034:
                           this.tickBuffer.clear();
                           this.openMenus.clear();
                           return;
                        default:
                           throw null;
                     }
                  }
               default:
                  throw null;
            }
         case 1246066501:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_62() {
      switch ((5093 * 5094 & 1) != 0 ? 1245108185 : 132000260) {
         case 132000260:
            this.tickBuffer.clear();
            Iterator var1 = this.openMenus.iterator();

            while (true) {
               switch (var1.hasNext() ? 2124084654 : 1421482008) {
                  case 1421482008:
                     return;
                  case 2124084654:
                     Menu var2 = (Menu)var1.next();
                     this.tickBuffer.add(var2);
                     switch (-85374680) {
                        case -85374680:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case 1245108185:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_63() {
      switch ((5668 * 5669 & 1) != 0 ? 652632661 : 645773535) {
         case 645773535:
            _jvm_bridge_145(this.rpMenus);
            _jvm_bridge_146(this.noRpMenus);
            _jvm_bridge_147(this.allMenus);
            return;
         case 652632661:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_64() {
      switch ((7792 * 7793 & 1) != 0 ? 1325612760 : -1606916101) {
         case -1606916101:
            _jvm_bridge_148(this.allMenus);
            Iterator var1 = _jvm_bridge_149(this.rpMenus);

            while (true) {
               switch (var1.hasNext() ? -1803528397 : 1918878940) {
                  case -1803528397:
                     MenuConfig var4 = (MenuConfig)var1.next();
                     _jvm_bridge_150(this.allMenus, var4);
                     switch (433791319) {
                        case 433791319:
                           continue;
                        default:
                           throw null;
                     }
                  case 1918878940:
                     var1 = _jvm_bridge_151(this.noRpMenus);

                     while (true) {
                        switch (var1.hasNext() ? 1517991857 : 1146584468) {
                           case 1146584468:
                              return;
                           case 1517991857:
                              MenuConfig var2 = (MenuConfig)var1.next();
                              switch (_jvm_bridge_152(var2) != null ? -1153369721 : -134753041) {
                                 case -1153369721:
                                    switch (_jvm_bridge_154(this.allMenus, _jvm_bridge_153(var2)) == null ? -691283383 : -1658157526) {
                                       case -1658157526:
                                          break;
                                       case -691283383:
                                          _jvm_bridge_155(this.allMenus, var2);
                                          break;
                                       default:
                                          throw null;
                                    }
                                 case -134753041:
                                    switch (-393791880) {
                                       case -393791880:
                                          continue;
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
         case 1325612760:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_65(File var1) {
      switch ((8513 * 8514 & 1) != 0 ? 2076435084 : -932055744) {
         case -932055744:
            switch (!var1.exists() ? -1716750123 : 634802542) {
               case -1716750123:
                  var1.mkdirs();
               case 634802542:
                  return;
               default:
                  throw null;
            }
         case 2076435084:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_66(File var1, RegistryLike<MenuConfig> var2) {
      if ((9634 * 9635 & 1) != 0) {
         throw null;
      } else {
         if (var1.exists()) {
            if (var1.isDirectory()) {
               File[] var3 = var1.listFiles();
               if (var3 == null) {
                  return;
               }

               File[] var4 = var3;
               int var5 = var3.length;

               for (int var6 = (53923403 ^ -53923403) + ((53923403 & -53923403) << 1); var6 < var5; var6++) {
                  File var7 = var4[var6];
                  _jvm_bridge_156(this, var7, var2);
               }
            } else if (var1.getName().endsWith(new String(new char[]{(char)(30400 ^ 30446), (char)('뫨' ^ '몑'), (char)('봿' ^ '뵒'), (char)('騸' ^ '驔')}))
               || var1.getName()
                  .endsWith(new String(new char[]{(char)(15432 ^ 15462), (char)('븳' ^ '빊'), (char)('\ue1e6' ^ '\ue187'), (char)('졌' ^ '젡'), (char)('蠧' ^ '衋')}))
               )
             {
               try {
                  DataResult var9 = _jvm_bridge_157(new MenuDecoder(this), var1);
                  if (var9.hasError()) {
                     this.logger
                        .error(
                           new String(
                              new char[]{
                                 (char)('鶇' ^ '鷂'),
                                 (char)('\ue590' ^ '\ue5e2'),
                                 (char)(19539 ^ 19489),
                                 (char)('ꌐ' ^ 'ꍿ'),
                                 (char)('쫪' ^ '쪘'),
                                 (char)(4758 ^ 4837),
                                 (char)('鸧' ^ '鸇'),
                                 (char)(16514 ^ 16619),
                                 (char)(23971 ^ 24013),
                                 (char)(4627 ^ 4659),
                                 (char)(22711 ^ 22732),
                                 (char)(24333 ^ 24432),
                                 (char)('ꍲ' ^ 'ꍸ'),
                                 (char)('\ue46e' ^ '\ue415'),
                                 (char)(30789 ^ 30776)
                              }
                           ),
                           var1.getPath(),
                           var9.error()
                        );
                  }

                  MenuConfig var10 = (MenuConfig)var9.result();
                  if (var10 != null && _jvm_bridge_158(var10) != null) {
                     _jvm_bridge_159(var2, var10);
                  }
               } catch (Exception var8) {
                  this.logger.error(_str_34337a(2, 19213336), var1.getPath(), var8);
               }
            }
         }
      }
   }

   private Menu _native_api_67(NamespacedKey var1, Player var2, Menu var3) {
      switch ((3884 * 3885 & 1) != 0 ? 163959394 : 1028131289) {
         case 163959394:
            throw null;
         case 1028131289:
            MenuConfig var4 = _jvm_bridge_160(this, var1, var2);
            switch (var4 == null ? 973384529 : -1750246014) {
               case -1750246014:
                  return _jvm_bridge_161(var4, var2, var3);
               case 973384529:
                  String var5 = String.valueOf(var1);
                  throw new IllegalArgumentException(
                     new String(
                           new char[]{
                              (char)('ꈝ' ^ 'ꉐ'),
                              (char)(25250 ^ 25287),
                              (char)(24057 ^ 23959),
                              (char)('응' ^ '윤'),
                              (char)(29435 ^ 29403),
                              (char)('覌' ^ '觢'),
                              (char)(26151 ^ 26184),
                              (char)('\ue0ba' ^ '\ue0ce'),
                              (char)('董' ^ '葃'),
                              (char)(14941 ^ 14907),
                              (char)('诖' ^ '讹'),
                              (char)(21268 ^ 21345),
                              (char)('찕' ^ '챻'),
                              (char)('\ue871' ^ '\ue815'),
                              (char)('쨵' ^ '쨏'),
                              (char)('ꏉ' ^ 'ꏩ')
                           }
                        )
                        + var5
                  );
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private Menu _native_api_68(String var1, Player var2, Menu var3) {
      switch ((9967 * 9968 & 1) != 0 ? -1897051563 : 240573709) {
         case -1897051563:
            throw null;
         case 240573709:
            MenuConfig var4 = _jvm_bridge_162(this, var1, var2);
            switch (var4 == null ? -715235784 : 495433577) {
               case -715235784:
                  throw new IllegalArgumentException(
                     new String(
                           new char[]{
                              (char)(5665 ^ 5740),
                              (char)('蜕' ^ '蝰'),
                              (char)(9688 ^ 9654),
                              (char)('\udf83' ^ '\udff6'),
                              (char)(10314 ^ 10346),
                              (char)('긧' ^ '깉'),
                              (char)(6345 ^ 6310),
                              (char)(20548 ^ 20528),
                              (char)('쐎' ^ '쐮'),
                              (char)(30903 ^ 30929),
                              (char)('표' ^ '퐳'),
                              (char)(6461 ^ 6472),
                              (char)(16381 ^ 16275),
                              (char)('覬' ^ '览'),
                              (char)(23190 ^ 23212),
                              (char)('\udf3f' ^ '\udf1f')
                           }
                        )
                        + var1
                  );
               case 495433577:
                  return _jvm_bridge_163(var4, var2, var3);
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private YamlCodec<? extends MenuConfig> _native_api_69(String var1) {
      switch ((3937 * 3938 & 1) != 0 ? -856190937 : 1197018379) {
         case -856190937:
            throw null;
         case 1197018379:
            YamlCodec var2 = _jvm_bridge_164(this.menuCodecRegistry, var1);
            switch (var2 != null ? 70445277 : -1274680342) {
               case -1274680342:
                  Iterator var3 = this.subLoaders.values().iterator();

                  while (true) {
                     switch (var3.hasNext() ? -383425725 : -6144690) {
                        case -383425725:
                           MenuSubLoader var4 = (MenuSubLoader)var3.next();
                           switch ((var2 = _jvm_bridge_165(var4.menuCodecRegistry, var1)) != null ? -1762637827 : -1038928458) {
                              case -1762637827:
                                 return var2;
                              case -1038928458:
                                 switch (-412804721) {
                                    case -412804721:
                                       continue;
                                    default:
                                       throw null;
                                 }
                              default:
                                 throw null;
                           }
                        case -6144690:
                           return null;
                        default:
                           throw null;
                     }
                  }
               case 70445277:
                  return var2;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private YamlCodec<? extends MenuConfig> _native_api_70(NamespacedKey var1) {
      switch ((1775 * 1776 & 1) != 0 ? -1515254877 : 776583411) {
         case -1515254877:
            throw null;
         case 776583411:
            YamlCodec var2 = _jvm_bridge_166(this.menuCodecRegistry, var1);
            switch (var2 != null ? 308351411 : 503095202) {
               case 308351411:
                  return var2;
               case 503095202:
                  Iterator var3 = this.subLoaders.values().iterator();

                  while (true) {
                     switch (var3.hasNext() ? 1736972518 : -1988260406) {
                        case -1988260406:
                           return null;
                        case 1736972518:
                           MenuSubLoader var4 = (MenuSubLoader)var3.next();
                           switch ((var2 = _jvm_bridge_167(var4.menuCodecRegistry, var1)) != null ? -535171528 : -1508578809) {
                              case -1508578809:
                                 switch (-945386979) {
                                    case -945386979:
                                       continue;
                                    default:
                                       throw null;
                                 }
                              case -535171528:
                                 return var2;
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
         default:
            throw null;
      }
   }

   private MenuConfig _native_api_71(String var1) {
      switch ((8747 * 8748 & 1) != 0 ? -1778701928 : -63362851) {
         case -1778701928:
            throw null;
         case -63362851:
            return _jvm_bridge_168(this, var1, null);
         default:
            throw null;
      }
   }

   private MenuConfig _native_api_72(String var1, Player var2) {
      switch ((103 * 104 & 1) != 0 ? -218105777 : 2040418132) {
         case -218105777:
            throw null;
         case 2040418132:
            return _jvm_bridge_169(this, var1, var2);
         default:
            throw null;
      }
   }

   private MenuConfig _native_api_73(String var1, Player var2) {
      switch ((9011 * 9012 & 1) != 0 ? 1385320015 : 359645703) {
         case 359645703:
            int var3 = switch (var2 != null ? -217323803 : -1598530058) {
               case -217323803 -> {
                  switch (_jvm_bridge_170(this.rpTracker, var2) ? -122513915 : -1540838814) {
                     case -1540838814:
                        break;
                     case -122513915:
                        yield -769342921 ^ -769342922;
                        switch (-1190470110) {
                           case -1190470110:
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               }
               case -1598530058 -> 721804525 ^ 721804525;
               default -> throw null;
            };

            MenuConfig var4 = switch (var3 != 0 ? -1669291661 : -1482600663) {
               case -1669291661 -> {
                  yield (MenuConfig)_jvm_bridge_171(this.rpMenus, var1);
                  switch (261754182) {
                     case 261754182:
                     default:
                        throw null;
                  }
               }
               case -1482600663 -> (MenuConfig)_jvm_bridge_172(this.noRpMenus, var1);
               default -> throw null;
            };
            switch (var4 != null ? 1104027577 : -608095937) {
               case -608095937:
                  MenuConfig var5 = switch (var3 != 0 ? -871885657 : 156786855) {
                     case -871885657 -> {
                        yield (MenuConfig)_jvm_bridge_173(this.noRpMenus, var1);
                        switch (-178242120) {
                           case -178242120:
                           default:
                              throw null;
                        }
                     }
                     case 156786855 -> (MenuConfig)_jvm_bridge_174(this.rpMenus, var1);
                     default -> throw null;
                  };
                  switch (var5 != null ? 627183674 : 2088846000) {
                     case 627183674:
                        return var5;
                     case 2088846000:
                        Iterator var6 = this.subLoaders.values().iterator();

                        while (true) {
                           switch (var6.hasNext() ? 1197895579 : 703789397) {
                              case 703789397:
                                 return null;
                              case 1197895579:
                                 MenuSubLoader var7 = (MenuSubLoader)var6.next();
                                 MenuConfig var8 = (MenuConfig)_jvm_bridge_175(var7.menus, var1);
                                 switch (var8 != null ? 1229361387 : -1206910917) {
                                    case -1206910917:
                                       switch (1763814400) {
                                          case 1763814400:
                                             continue;
                                          default:
                                             throw null;
                                       }
                                    case 1229361387:
                                       return var8;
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
               case 1104027577:
                  return var4;
               default:
                  throw null;
            }
         case 1385320015:
            throw null;
         default:
            throw null;
      }
   }

   private MenuConfig _native_api_74(NamespacedKey var1, Player var2) {
      switch ((8536 * 8537 & 1) != 0 ? 831466246 : 1078614475) {
         case 831466246:
            throw null;
         case 1078614475:
            int var3 = switch (var2 != null ? -766651488 : -604212169) {
               case -766651488 -> {
                  switch (_jvm_bridge_176(this.rpTracker, var2) ? -1977745167 : 825833358) {
                     case -1977745167:
                        yield -1079704788 ^ -1079704787;
                        switch (-857218920) {
                           case -857218920:
                           default:
                              throw null;
                        }
                     case 825833358:
                        break;
                     default:
                        throw null;
                  }
               }
               case -604212169 -> (71276838 ^ -71276838) + ((71276838 & -71276838) << 1);
               default -> throw null;
            };

            MenuConfig var4 = switch (var3 != 0 ? -829127344 : -2008772734) {
               case -2008772734 -> (MenuConfig)_jvm_bridge_178(this.noRpMenus, var1);
               case -829127344 -> {
                  yield (MenuConfig)_jvm_bridge_177(this.rpMenus, var1);
                  switch (-1209017687) {
                     case -1209017687:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            };
            switch (var4 != null ? -681350208 : 298300856) {
               case -681350208:
                  return var4;
               case 298300856:
                  MenuConfig var5 = switch (var3 != 0 ? 607595550 : 385502881) {
                     case 385502881 -> (MenuConfig)_jvm_bridge_180(this.rpMenus, var1);
                     case 607595550 -> {
                        yield (MenuConfig)_jvm_bridge_179(this.noRpMenus, var1);
                        switch (1279271830) {
                           case 1279271830:
                           default:
                              throw null;
                        }
                     }
                     default -> throw null;
                  };
                  switch (var5 != null ? -1713799082 : 626851494) {
                     case -1713799082:
                        return var5;
                     case 626851494:
                        Iterator var6 = this.subLoaders.values().iterator();

                        while (true) {
                           switch (var6.hasNext() ? 659360942 : -1090362719) {
                              case -1090362719:
                                 return null;
                              case 659360942:
                                 MenuSubLoader var7 = (MenuSubLoader)var6.next();
                                 MenuConfig var8 = (MenuConfig)_jvm_bridge_181(var7.menus, var1);
                                 switch (var8 != null ? -299020918 : 573303789) {
                                    case -299020918:
                                       return var8;
                                    case 573303789:
                                       switch (-251258916) {
                                          case -251258916:
                                             continue;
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
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private void _native_api_75(Plugin var1, MenuSubLoader var2) {
      switch ((1900 * 1901 & 1) != 0 ? -1669839927 : -424130301) {
         case -1669839927:
            throw null;
         case -424130301:
            MenuSubLoader var3 = this.subLoaders.get(var1);
            switch (var3 != null ? -1018673984 : 1140827552) {
               case -1018673984:
                  String var10002 = String.valueOf(var1);
                  String var10003 = String.valueOf(var3);
                  String var6 = String.valueOf(var2);
                  String var5 = var10003;
                  String var4 = var10002;
                  throw new IllegalStateException(
                     new String(
                           new char[]{
                              (char)('퓼' ^ '풏'),
                              (char)(4179 ^ 4134),
                              (char)('\ue088' ^ '\ue0ea'),
                              (char)('闤' ^ '闄'),
                              (char)('酎' ^ '鄢'),
                              (char)(26163 ^ 26204),
                              (char)('뫹' ^ '몘'),
                              (char)(6749 ^ 6713),
                              (char)('엁' ^ '얤'),
                              (char)('멋' ^ '먹'),
                              (char)('쐒' ^ '쐲'),
                              (char)('듈' ^ '뒮'),
                              (char)('鶛' ^ '鷴'),
                              (char)(5454 ^ 5436),
                              (char)('\ue92c' ^ '\ue90c')
                           }
                        )
                        + var4
                        + new String(
                           new char[]{
                              (char)('봬' ^ '봌'),
                              (char)('뚸' ^ '뛑'),
                              (char)('떊' ^ '뗹'),
                              (char)(28771 ^ 28739),
                              (char)(6982 ^ 6951),
                              (char)(10171 ^ 10199),
                              (char)(28458 ^ 28504),
                              (char)('鎝' ^ '鏸'),
                              (char)(29039 ^ 28942),
                              (char)('螃' ^ '蟧'),
                              (char)(17212 ^ 17221),
                              (char)(21875 ^ 21843),
                              (char)('봩' ^ '뵛'),
                              (char)('蹘' ^ '踽'),
                              (char)('\uef8e' ^ '\uefe9'),
                              (char)(8581 ^ 8684),
                              (char)('룢' ^ '뢑'),
                              (char)(4115 ^ 4199),
                              (char)(5882 ^ 5791),
                              (char)(20587 ^ 20505),
                              (char)(25382 ^ 25411),
                              (char)('뤫' ^ '륏'),
                              (char)(14655 ^ 14623)
                           }
                        )
                        + var5
                        + _str_34337a(3, -403893524)
                        + var6
                  );
               case 1140827552:
                  this.subLoaders.put(var1, var2);
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private void _native_api_76(Plugin var1) {
      switch ((8884 * 8885 & 1) != 0 ? -1160761993 : 913551346) {
         case -1160761993:
            throw null;
         case 913551346:
            this.subLoaders.remove(var1);
            return;
         default:
            throw null;
      }
   }

   private void _native_api_77(MenuSubLoader var1) {
   }

   private void _native_api_78(Menu var1) {
      switch ((3516 * 3517 & 1) != 0 ? -220679449 : -651491996) {
         case -651491996:
            switch (this.openMenus.add(var1) ? -1206630484 : 1014950810) {
               case -1206630484:
                  switch (var1.shouldTick() ? 305675589 : 957419063) {
                     case 305675589:
                        _jvm_bridge_182(this);
                     case 957419063:
                        break;
                     default:
                        throw null;
                  }
               case 1014950810:
                  return;
               default:
                  throw null;
            }
         case -220679449:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_79(Menu var1) {
      switch ((5732 * 5733 & 1) != 0 ? -249596162 : -632638311) {
         case -632638311:
            switch (this.openMenus.contains(var1) ? 1347295979 : -1584607122) {
               case 1347295979:
                  switch (var1.shouldTick() ? 1744127126 : 1688346323) {
                     case 1688346323:
                        break;
                     case 1744127126:
                        _jvm_bridge_183(this);
                        break;
                     default:
                        throw null;
                  }
               case -1584607122:
                  return;
               default:
                  throw null;
            }
         case -249596162:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_80(Menu var1) {
      switch ((1463 * 1464 & 1) != 0 ? -824203910 : -632729626) {
         case -824203910:
            throw null;
         case -632729626:
            this.openMenus.remove(var1);
            switch (this.openMenus.isEmpty() ? -426157581 : -158507449) {
               case -426157581:
                  switch (this.ticker != null ? 1673356671 : -619236596) {
                     case -619236596:
                        break;
                     case 1673356671:
                        this.ticker.cancel();
                        this.ticker = null;
                        break;
                     default:
                        throw null;
                  }
               case -158507449:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private void _native_api_81(InventoryClickEvent var1) {
      switch ((2175 * 2176 & 1) != 0 ? 1388216475 : -714145657) {
         case -714145657:
            InventoryHolder var3 = var1.getInventory().getHolder();
            switch (var3 instanceof Menu ? 255000470 : -516474140) {
               case 255000470:
                  Menu var2 = (Menu)var3;
                  switch (var2.loader() == this ? -791708225 : 2057595936) {
                     case -791708225:
                        var2.onClick(var1);
                     case 2057595936:
                        break;
                     default:
                        throw null;
                  }
               case -516474140:
                  return;
               default:
                  throw null;
            }
         case 1388216475:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_82(InventoryDragEvent var1) {
      switch ((868 * 869 & 1) != 0 ? -1134472113 : -208597883) {
         case -1134472113:
            throw null;
         case -208597883:
            InventoryHolder var3 = var1.getInventory().getHolder();
            switch (var3 instanceof Menu ? 2077822168 : -1482853323) {
               case 2077822168:
                  Menu var2 = (Menu)var3;
                  switch (var2.loader() == this ? -1544010340 : -1422653459) {
                     case -1544010340:
                        var2.onClick(var1);
                     case -1422653459:
                        break;
                     default:
                        throw null;
                  }
               case -1482853323:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private void _native_api_83(InventoryCloseEvent var1) {
      switch ((9690 * 9691 & 1) != 0 ? -2088475459 : 1320618426) {
         case -2088475459:
            throw null;
         case 1320618426:
            InventoryHolder var3 = var1.getInventory().getHolder();
            switch (var3 instanceof Menu ? 1865156425 : -28760095) {
               case 1865156425:
                  Menu var2 = (Menu)var3;
                  switch (var2.loader() == this ? 379350688 : -119810519) {
                     case -119810519:
                        break;
                     case 379350688:
                        var2.onClose(var1);
                        break;
                     default:
                        throw null;
                  }
               case -28760095:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private MenuCodecRegistry _native_api_84() {
      switch ((9610 * 9611 & 1) != 0 ? -602077882 : 893841778) {
         case -602077882:
            throw null;
         case 893841778:
            return this.menuCodecRegistry;
         default:
            throw null;
      }
   }

   private RegistryLike<MenuConfig> _native_api_85() {
      switch ((1688 * 1689 & 1) != 0 ? -2139927596 : 968771293) {
         case -2139927596:
            throw null;
         case 968771293:
            return this.allMenus;
         default:
            throw null;
      }
   }

   private RegistryLike<MenuConfig> _native_api_86() {
      switch ((1312 * 1313 & 1) != 0 ? -1453301881 : 379908938) {
         case -1453301881:
            throw null;
         case 379908938:
            return this.rpMenus;
         default:
            throw null;
      }
   }

   private RegistryLike<MenuConfig> _native_api_87() {
      switch ((2178 * 2179 & 1) != 0 ? -512198221 : -1100191648) {
         case -1100191648:
            return this.noRpMenus;
         case -512198221:
            throw null;
         default:
            throw null;
      }
   }

   private ResourcePackTracker _native_api_88() {
      switch ((8521 * 8522 & 1) != 0 ? -1629764816 : -1386022698) {
         case -1629764816:
            throw null;
         case -1386022698:
            return this.rpTracker;
         default:
            throw null;
      }
   }

   private boolean _native_api_89(Player var1) {
      switch ((9550 * 9551 & 1) != 0 ? -78796280 : 1471501234) {
         case -78796280:
            throw null;
         case 1471501234:
            return _jvm_bridge_184(this.rpTracker, var1);
         default:
            throw null;
      }
   }

   private File _native_api_90() {
      switch ((281 * 282 & 1) != 0 ? -2002826814 : 1446256756) {
         case -2002826814:
            throw null;
         case 1446256756:
            return this.homeDir;
         default:
            throw null;
      }
   }

   private File _native_api_91() {
      switch ((4084 * 4085 & 1) != 0 ? 1358211555 : 364301256) {
         case 364301256:
            return this.rpDir;
         case 1358211555:
            throw null;
         default:
            throw null;
      }
   }

   private File _native_api_92() {
      switch ((356 * 357 & 1) != 0 ? -665512586 : -1292691879) {
         case -1292691879:
            return this.noRpDir;
         case -665512586:
            throw null;
         default:
            throw null;
      }
   }

   private Plugin _native_api_93() {
      switch ((8674 * 8675 & 1) != 0 ? 2143002306 : -1665052230) {
         case -1665052230:
            return this.plugin;
         case 2143002306:
            throw null;
         default:
            throw null;
      }
   }

   private Logger _native_api_94() {
      switch ((508 * 509 & 1) != 0 ? -1130291046 : 1442093281) {
         case -1130291046:
            throw null;
         case 1442093281:
            return this.logger;
         default:
            throw null;
      }
   }

   private static Runnable _jvm_bridge_95(MenuLoader var0) {
      return var0::hotReload;
   }

   private static Runnable _jvm_bridge_96(MenuLoader var0) {
      return var0::tick;
   }

   private static Consumer _jvm_bridge_97(MenuLoader var0) {
      return var0::onFileChange;
   }

   private static Consumer _jvm_bridge_98(MenuLoader var0) {
      return var0::onFileChange;
   }

   private static Consumer _jvm_bridge_99(MenuLoader var0) {
      return var0::onFileChange;
   }

   private static void _native_clinit_100() {
      _c_c8f46f = new String[10];
      _b_3b0db5 = new byte[10][];
      _str_chunk_0();
      _sec_8f4de6();
   }

   private static void _jvm_bridge_101(MenuLoader var0) {
      var0.hotReload();
   }

   private static Runnable _jvm_bridge_102(MenuLoader var0) {
      return _lambda_bridge_46(var0);
   }

   private static NamespacedKey _jvm_bridge_103(MenuConfig var0) {
      return var0.id();
   }

   private static Pair _jvm_bridge_104(Object var0, Object var1) {
      return Pair.of(var0, var1);
   }

   private static void _jvm_bridge_105(MenuLoader var0) {
      var0.reload();
   }

   private static Object _jvm_bridge_106(Pair var0) {
      return var0.getRight();
   }

   private static Object _jvm_bridge_107(Pair var0) {
      return var0.getLeft();
   }

   private static Menu _jvm_bridge_108(MenuLoader var0, String var1, Player var2, Menu var3) {
      return var0.create(var1, var2, var3);
   }

   private static Object _jvm_bridge_109(Pair var0) {
      return var0.getRight();
   }

   private static Object _jvm_bridge_110(Pair var0) {
      return var0.getLeft();
   }

   private static Object _jvm_bridge_111(Pair var0) {
      return var0.getRight();
   }

   private static Object _jvm_bridge_112(Pair var0) {
      return var0.getLeft();
   }

   private static Runnable _jvm_bridge_113(MenuLoader var0) {
      return _lambda_bridge_47(var0);
   }

   private static void _jvm_bridge_114(MenuLoader var0) {
      var0.copyOpenMenus();
   }

   private static void _jvm_bridge_115(ResourcePackTracker var0) {
      var0.enable();
   }

   private static void _jvm_bridge_116(MenuLoader var0) {
      var0.clearRegistries();
   }

   private static void _jvm_bridge_117(MenuLoader var0) {
      var0.loadMenus();
   }

   private static boolean _jvm_bridge_118(MenuLoader var0) {
      return var0.isFlatRootLayout();
   }

   private static Consumer _jvm_bridge_119(MenuLoader var0) {
      return _lambda_bridge_48(var0);
   }

   private static void _jvm_bridge_120(FileWatcher var0) {
      var0.startWatching();
   }

   private static void _jvm_bridge_121(MenuLoader var0, File var1) {
      var0.ensureDir(var1);
   }

   private static void _jvm_bridge_122(MenuLoader var0, File var1) {
      var0.ensureDir(var1);
   }

   private static Consumer _jvm_bridge_123(MenuLoader var0) {
      return _lambda_bridge_49(var0);
   }

   private static void _jvm_bridge_124(FileWatcher var0) {
      var0.startWatching();
   }

   private static Consumer _jvm_bridge_125(MenuLoader var0) {
      return _lambda_bridge_50(var0);
   }

   private static void _jvm_bridge_126(FileWatcher var0) {
      var0.startWatching();
   }

   private static void _jvm_bridge_127(MenuLoader var0) {
      var0.closeAllOpenMenus();
   }

   private static void _jvm_bridge_128(MenuLoader var0) {
      var0.clearRegistries();
   }

   private static void _jvm_bridge_129(MenuLoader var0) {
      var0.loadMenus();
   }

   private static void _jvm_bridge_130(MenuLoader var0) {
      var0.closeAllOpenMenus();
   }

   private static void _jvm_bridge_131(MenuLoader var0) {
      var0.clearRegistries();
   }

   private static void _jvm_bridge_132(FileWatcher var0) {
      var0.stopWatching();
   }

   private static void _jvm_bridge_133(FileWatcher var0) {
      var0.stopWatching();
   }

   private static void _jvm_bridge_134(ResourcePackTracker var0) {
      var0.disable();
   }

   private static boolean _jvm_bridge_135(MenuLoader var0) {
      return var0.isFlatRootLayout();
   }

   private static void _jvm_bridge_136(MenuLoader var0, File var1, RegistryLike var2) {
      var0.recursiveLoad(var1, var2);
   }

   private static void _jvm_bridge_137(MenuLoader var0, File var1) {
      var0.ensureDir(var1);
   }

   private static void _jvm_bridge_138(MenuLoader var0, File var1) {
      var0.ensureDir(var1);
   }

   private static void _jvm_bridge_139(MenuLoader var0) {
      var0.loadRootMenus();
   }

   private static void _jvm_bridge_140(MenuLoader var0, File var1, RegistryLike var2) {
      var0.recursiveLoad(var1, var2);
   }

   private static void _jvm_bridge_141(MenuLoader var0, File var1, RegistryLike var2) {
      var0.recursiveLoad(var1, var2);
   }

   private static void _jvm_bridge_142(MenuLoader var0) {
      var0.rebuildAllMenus();
   }

   private static void _jvm_bridge_143(MenuLoader var0, File var1, RegistryLike var2) {
      var0.recursiveLoad(var1, var2);
   }

   private static void _jvm_bridge_144(MenuLoader var0) {
      var0.copyOpenMenus();
   }

   private static void _jvm_bridge_145(RegistryLike var0) {
      var0.clear();
   }

   private static void _jvm_bridge_146(RegistryLike var0) {
      var0.clear();
   }

   private static void _jvm_bridge_147(RegistryLike var0) {
      var0.clear();
   }

   private static void _jvm_bridge_148(RegistryLike var0) {
      var0.clear();
   }

   private static Iterator _jvm_bridge_149(RegistryLike var0) {
      return var0.iterator();
   }

   private static void _jvm_bridge_150(RegistryLike var0, Keyed var1) {
      var0.register(var1);
   }

   private static Iterator _jvm_bridge_151(RegistryLike var0) {
      return var0.iterator();
   }

   private static NamespacedKey _jvm_bridge_152(MenuConfig var0) {
      return var0.id();
   }

   private static NamespacedKey _jvm_bridge_153(MenuConfig var0) {
      return var0.id();
   }

   private static Keyed _jvm_bridge_154(RegistryLike var0, NamespacedKey var1) {
      return var0.get(var1);
   }

   private static void _jvm_bridge_155(RegistryLike var0, Keyed var1) {
      var0.register(var1);
   }

   private static void _jvm_bridge_156(MenuLoader var0, File var1, RegistryLike var2) {
      var0.recursiveLoad(var1, var2);
   }

   private static DataResult _jvm_bridge_157(MenuDecoder var0, File var1) {
      return var0.decode(var1);
   }

   private static NamespacedKey _jvm_bridge_158(MenuConfig var0) {
      return var0.id();
   }

   private static void _jvm_bridge_159(RegistryLike var0, Keyed var1) {
      var0.register(var1);
   }

   private static MenuConfig _jvm_bridge_160(MenuLoader var0, NamespacedKey var1, Player var2) {
      return var0.lookup(var1, var2);
   }

   private static Menu _jvm_bridge_161(MenuConfig var0, Player var1, Menu var2) {
      return var0.create(var1, var2);
   }

   private static MenuConfig _jvm_bridge_162(MenuLoader var0, String var1, Player var2) {
      return var0.lookup(var1, var2);
   }

   private static Menu _jvm_bridge_163(MenuConfig var0, Player var1, Menu var2) {
      return var0.create(var1, var2);
   }

   private static YamlCodec _jvm_bridge_164(MenuCodecRegistry var0, String var1) {
      return var0.get(var1);
   }

   private static YamlCodec _jvm_bridge_165(MenuCodecRegistry var0, String var1) {
      return var0.get(var1);
   }

   private static YamlCodec _jvm_bridge_166(MenuCodecRegistry var0, NamespacedKey var1) {
      return var0.get(var1);
   }

   private static YamlCodec _jvm_bridge_167(MenuCodecRegistry var0, NamespacedKey var1) {
      return var0.get(var1);
   }

   private static MenuConfig _jvm_bridge_168(MenuLoader var0, String var1, Player var2) {
      return var0.lookup(var1, var2);
   }

   private static MenuConfig _jvm_bridge_169(MenuLoader var0, String var1, Player var2) {
      return var0.lookup(var1, var2);
   }

   private static boolean _jvm_bridge_170(ResourcePackTracker var0, Player var1) {
      return var0.hasResourcePack(var1);
   }

   private static Keyed _jvm_bridge_171(RegistryLike var0, String var1) {
      return var0.get(var1);
   }

   private static Keyed _jvm_bridge_172(RegistryLike var0, String var1) {
      return var0.get(var1);
   }

   private static Keyed _jvm_bridge_173(RegistryLike var0, String var1) {
      return var0.get(var1);
   }

   private static Keyed _jvm_bridge_174(RegistryLike var0, String var1) {
      return var0.get(var1);
   }

   private static Keyed _jvm_bridge_175(RegistryLike var0, String var1) {
      return var0.get(var1);
   }

   private static boolean _jvm_bridge_176(ResourcePackTracker var0, Player var1) {
      return var0.hasResourcePack(var1);
   }

   private static Keyed _jvm_bridge_177(RegistryLike var0, NamespacedKey var1) {
      return var0.get(var1);
   }

   private static Keyed _jvm_bridge_178(RegistryLike var0, NamespacedKey var1) {
      return var0.get(var1);
   }

   private static Keyed _jvm_bridge_179(RegistryLike var0, NamespacedKey var1) {
      return var0.get(var1);
   }

   private static Keyed _jvm_bridge_180(RegistryLike var0, NamespacedKey var1) {
      return var0.get(var1);
   }

   private static Keyed _jvm_bridge_181(RegistryLike var0, NamespacedKey var1) {
      return var0.get(var1);
   }

   private static void _jvm_bridge_182(MenuLoader var0) {
      var0.startTicker();
   }

   private static void _jvm_bridge_183(MenuLoader var0) {
      var0.startTicker();
   }

   private static boolean _jvm_bridge_184(ResourcePackTracker var0, Player var1) {
      return var0.hasResourcePack(var1);
   }
}
