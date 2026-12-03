package t.me.bruhstudio.bruhfunmenu.loader;

import dev.by1337.yaml.BukkitCodecs;
import dev.by1337.yaml.YamlMap;
import dev.by1337.yaml.YamlValue;
import dev.by1337.yaml.codec.DataResult;
import dev.by1337.yaml.codec.PipelineYamlCodecBuilder;
import dev.by1337.yaml.codec.YamlCodec;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import org.bukkit.Keyed;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryType;
import org.jetbrains.annotations.Nullable;
import t.me.bruhstudio.bruhfunmenu.animation.Animator;
import t.me.bruhstudio.bruhfunmenu.command.CommandList;
import t.me.bruhstudio.bruhfunmenu.command.Commands;
import t.me.bruhstudio.bruhfunmenu.compat.PersistentKeys;
import t.me.bruhstudio.bruhfunmenu.factory.MenuCodecs;
import t.me.bruhstudio.bruhfunmenu.factory.kolbasa8537946120;
import t.me.bruhstudio.bruhfunmenu.handler.MenuEventHandler;
import t.me.bruhstudio.bruhfunmenu.menu.DefaultMenu;
import t.me.bruhstudio.bruhfunmenu.menu.Menu;
import t.me.bruhstudio.bruhfunmenu.slot.SlotBuildReason;
import t.me.bruhstudio.bruhfunmenu.slot.SlotBuilderSource;
import t.me.bruhstudio.bruhfunmenu.slot.SlotContent;
import t.me.bruhstudio.bruhfunmenu.slot.SlotFactory;
import t.me.bruhstudio.bruhfunmenu.yaml.BoostedYamlMaps;
import t.me.bruhstudio.bruhfunmenu.yaml.CashedYamlMap;

public class MenuConfig implements SlotBuilderSource, Keyed {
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
   private static final int DEFAULT_CLICK_COOLDOWN = Integer.getInteger(_str_ccf198(0, 2053380275), 100);
   public static final PipelineYamlCodecBuilder<MenuConfig> RAW_CODEC = PipelineYamlCodecBuilder.of(_lambda_bridge_82())
      .string(_str_ccf198(1, -464136059), _lambda_bridge_83(), _lambda_bridge_84())
      .field(MenuCodecs.NAMESPACED_KEY, _str_ccf198(2, 1175297372), _lambda_bridge_85(), _lambda_bridge_86())
      .field(MenuCodecs.NAMESPACED_KEY, _str_ccf198(3, -1597595757), _lambda_bridge_87(), _lambda_bridge_88())
      .field(BukkitCodecs.inventory_type(), _str_ccf198(4, 46065082), _lambda_bridge_89(), _lambda_bridge_90())
      .integer(_str_ccf198(5, 1836528020), _lambda_bridge_91(), _lambda_bridge_92())
      .field(MenuCodecs.NAMESPACED_KEY.listOf().asSet(), _str_ccf198(6, -818943950), _lambda_bridge_93(), _lambda_bridge_94())
      .field(MenuCodecs.SLOTS_CODEC, _str_ccf198(7, 703106394), _lambda_bridge_95(), _lambda_bridge_96())
      .field(MenuCodecs.ARGS_CODEC, _str_ccf198(8, -1948752382), _lambda_bridge_97(), _lambda_bridge_98())
      .field(YamlCodec.mapOf(YamlCodec.STRING, SlotFactory.CODEC), _str_ccf198(9, -175014727), _lambda_bridge_99(), _lambda_bridge_100())
      .field(Animator.AnimatorContext.CODEC, _str_ccf198(10, 1414128901), _lambda_bridge_101(), _lambda_bridge_102())
      .field(YamlCodec.mapOf(YamlCodec.STRING, Animator.AnimatorContext.CODEC), _str_ccf198(11, -1241391999), _lambda_bridge_103(), _lambda_bridge_104())
      .field(CommandList.CODEC, _str_ccf198(12, 284885866), _lambda_bridge_105(), _lambda_bridge_106())
      .field(YamlCodec.mapOf(YamlCodec.STRING, Commands.CODEC), _str_ccf198(13, 1924372680), _lambda_bridge_107(), _lambda_bridge_108())
      .field(YamlCodec.LONG, _str_ccf198(14, -580167648), _lambda_bridge_109(), _lambda_bridge_110())
      .field(YamlCodec.YAML_MAP, null, _lambda_bridge_111(), _lambda_bridge_112());
   public static final YamlCodec<MenuConfig> CODEC = RAW_CODEC.build();
   protected MenuSupplier defaultMenuCreator = _lambda_bridge_76();
   protected final Set<NamespacedKey> supersId = new HashSet<>();
   protected final List<MenuConfig> supers = new ArrayList<>();
   @Nullable
   protected NamespacedKey id;
   @Nullable
   protected NamespacedKey provider = PersistentKeys.of(
      new String(new char[]{(char)(20158 ^ 20188), (char)(16902 ^ 17003), (char)(19862 ^ 19955), (char)(16793 ^ 16887), (char)('\uee9d' ^ '\ueee8')}),
      new String(
         new char[]{
            (char)('잴' ^ '쟐'),
            (char)(10418 ^ 10455),
            (char)(12072 ^ 12110),
            (char)('ꉤ' ^ 'ꈅ'),
            (char)(29200 ^ 29285),
            (char)('Ʝ' ^ '\ua7de'),
            (char)(4440 ^ 4396)
         }
      )
   );
   protected InventoryType invType = InventoryType.CHEST;
   protected int size = 54;
   protected final Set<NamespacedKey> onlyOpenFrom = new HashSet<>();
   protected final Set<Integer> inputSlots = new HashSet<>();
   protected final Map<String, String> args = new HashMap<>();
   protected final Map<String, SlotFactory> idToItems = new HashMap<>();
   protected YamlMap yaml;
   protected CashedYamlMap cachedYaml;
   protected String title;
   protected List<SlotFactory> items;
   @Nullable
   protected Animator.AnimatorContext animation;
   protected final Map<String, Animator.AnimatorContext> animations = new HashMap<>();
   protected CommandList commandList = new CommandList(new HashMap<>());
   protected final Map<String, Commands> eventHandlers = new HashMap<>();
   protected long clickCooldown = (long)DEFAULT_CLICK_COOLDOWN;
   protected List<File> fromFiles;
   private Object data;
   private MenuLoader loader;
   private static String[] _c_33a392 = new String[21];
   private static byte[][] _b_ac651a = new byte[21][];

   public void fill(Menu var1, SlotContent[] var2) {
      this._native_api_119(var1, var2);
   }

   public static YamlCodec<MenuConfig> createCodecFor(MenuSupplier var0) {
      return _native_api_120(var0);
   }

   public Menu create(Player var1, @Nullable Menu var2) {
      return this._native_api_121(var1, var2);
   }

   public void onDecode(YamlMap var1, File var2, MenuDecoder var3) {
      this._native_api_122(var1, var2, var3);
   }

   public void postDecode(File var1, Map<File, MenuConfig> var2) {
      this._native_api_123(var1, var2);
   }

   protected void supers(List<MenuConfig> var1, List<File> var2) {
      this._native_api_124(var1, var2);
   }

   private List<Entry<String, SlotFactory>> sortedItemsWithSlots() {
      return this._native_api_125();
   }

   public boolean canOpenFrom(@Nullable Menu var1) {
      return this._native_api_126(var1);
   }

   public void setLoader(MenuLoader var1) {
      this._native_api_127(var1);
   }

   public MenuSupplier defaultMenuCreator() {
      return this._native_api_128();
   }

   public void setDefaultMenuCreator(MenuSupplier var1) {
      this._native_api_129(var1);
   }

   public YamlCodec<? extends MenuConfig> codec() {
      return this._native_api_130();
   }

   public void dump(Path var1) {
      this._native_api_131(var1);
   }

   public void dump(Path var1, String var2) {
      this._native_api_132(var1, var2);
   }

   public String getSaveName() {
      return this._native_api_133();
   }

   public Set<NamespacedKey> supersId() {
      return this._native_api_134();
   }

   public List<MenuConfig> supers() {
      return this._native_api_135();
   }

   @Nullable
   public NamespacedKey id() {
      return this._native_api_136();
   }

   @Nullable
   public NamespacedKey provider() {
      return this._native_api_137();
   }

   public InventoryType invType() {
      return this._native_api_138();
   }

   public int size() {
      return this._native_api_139();
   }

   public Set<NamespacedKey> onlyOpenFrom() {
      return this._native_api_140();
   }

   public Set<Integer> inputSlots() {
      return this._native_api_141();
   }

   public Map<String, String> args() {
      return this._native_api_142();
   }

   public Map<String, SlotFactory> idToItems() {
      return this._native_api_143();
   }

   public YamlMap yaml() {
      return this._native_api_144();
   }

   public CashedYamlMap cachedYaml() {
      return this._native_api_145();
   }

   public String title() {
      return this._native_api_146();
   }

   public List<SlotFactory> items() {
      return this._native_api_147();
   }

   @Nullable
   public Animator.AnimatorContext animation() {
      return this._native_api_148();
   }

   public Map<String, Animator.AnimatorContext> animations() {
      return this._native_api_149();
   }

   public CommandList commandList() {
      return this._native_api_150();
   }

   public Map<String, Commands> eventHandlers() {
      return this._native_api_151();
   }

   public long clickCooldown() {
      return this._native_api_152();
   }

   public Object data() {
      return this._native_api_153();
   }

   public MenuLoader loader() {
      return this._native_api_154();
   }

   public List<File> fromFiles() {
      return this._native_api_155();
   }

   @Nullable
   @Override
   public SlotFactory resolveSlotBuilder(String var1, Menu var2) {
      return this._native_api_156(var1, var2);
   }

   public NamespacedKey getKey() {
      return this._native_api_157();
   }

   public void setId(@Nullable NamespacedKey var1) {
      this._native_api_158(var1);
   }

   static {
      _str_chunk_0();
      _str_chunk_1();
      _sec_92d818();
   }

   private static MenuSupplier _lambda_bridge_76() {
      return _jvm_bridge_193();
   }

   private static Function _lambda_bridge_77(MenuSupplier var0) {
      return _jvm_bridge_194(var0);
   }

   private static Function _lambda_bridge_78() {
      return _jvm_bridge_195();
   }

   private static BiConsumer _lambda_bridge_79(MenuConfig var0) {
      return _jvm_bridge_196(var0);
   }

   private static Predicate _lambda_bridge_80() {
      return _jvm_bridge_197();
   }

   private static Predicate _lambda_bridge_81() {
      return _jvm_bridge_198();
   }

   private static Supplier _lambda_bridge_82() {
      return _jvm_bridge_199();
   }

   private static Function _lambda_bridge_83() {
      return _jvm_bridge_200();
   }

   private static BiConsumer _lambda_bridge_84() {
      return _jvm_bridge_201();
   }

   private static Function _lambda_bridge_85() {
      return _jvm_bridge_202();
   }

   private static BiConsumer _lambda_bridge_86() {
      return _jvm_bridge_203();
   }

   private static Function _lambda_bridge_87() {
      return _jvm_bridge_204();
   }

   private static BiConsumer _lambda_bridge_88() {
      return _jvm_bridge_205();
   }

   private static Function _lambda_bridge_89() {
      return _jvm_bridge_206();
   }

   private static BiConsumer _lambda_bridge_90() {
      return _jvm_bridge_207();
   }

   private static Function _lambda_bridge_91() {
      return _jvm_bridge_208();
   }

   private static BiConsumer _lambda_bridge_92() {
      return _jvm_bridge_209();
   }

   private static Function _lambda_bridge_93() {
      return _jvm_bridge_210();
   }

   private static BiConsumer _lambda_bridge_94() {
      return _jvm_bridge_211();
   }

   private static Function _lambda_bridge_95() {
      return _jvm_bridge_212();
   }

   private static BiConsumer _lambda_bridge_96() {
      return _jvm_bridge_213();
   }

   private static Function _lambda_bridge_97() {
      return _jvm_bridge_214();
   }

   private static BiConsumer _lambda_bridge_98() {
      return _jvm_bridge_215();
   }

   private static Function _lambda_bridge_99() {
      return _jvm_bridge_216();
   }

   private static BiConsumer _lambda_bridge_100() {
      return _jvm_bridge_217();
   }

   private static Function _lambda_bridge_101() {
      return _jvm_bridge_218();
   }

   private static BiConsumer _lambda_bridge_102() {
      return _jvm_bridge_219();
   }

   private static Function _lambda_bridge_103() {
      return _jvm_bridge_220();
   }

   private static BiConsumer _lambda_bridge_104() {
      return _jvm_bridge_221();
   }

   private static Function _lambda_bridge_105() {
      return _jvm_bridge_222();
   }

   private static BiConsumer _lambda_bridge_106() {
      return _jvm_bridge_223();
   }

   private static Function _lambda_bridge_107() {
      return _jvm_bridge_224();
   }

   private static BiConsumer _lambda_bridge_108() {
      return _jvm_bridge_225();
   }

   private static Function _lambda_bridge_109() {
      return _jvm_bridge_226();
   }

   private static BiConsumer _lambda_bridge_110() {
      return _jvm_bridge_227();
   }

   private static Function _lambda_bridge_111() {
      return _jvm_bridge_228();
   }

   private static BiConsumer _lambda_bridge_112() {
      return _jvm_bridge_229();
   }

   private static void _sec_92d818() {
   }

   private static YamlCodec _f_d902f() {
      return CODEC;
   }

   private static YamlCodec _f_4ebdc6() {
      return CODEC;
   }

   private static String _str_ccf198(int var0, int var1) {
      String var2 = _c_33a392[var0];
      switch (var2 != null ? -262672675 : -1460301888) {
         case -1460301888:
            byte[] var3 = _b_ac651a[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -51, 19, 63, 82, 7, -101, -79, -51, 7, -31, 75, 6, -37, 65, 24, -66, 18, 88, 127, 20, -54, 5, 98, -113, -120, 111, -82, 55, 70, -30, -75, 25
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -2063935184 : 1883967609) {
                  case -2063935184:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-1494557345) {
                        case -1494557345:
                           continue;
                        default:
                           throw null;
                     }
                  case 1883967609:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_33a392[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         case -262672675:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_ac651a[0] = new byte[]{28, 121, 46, 64, -46, -10, -69, -38, -47, -105, 90, 82, 11, 53, 21, -89, -54, 110, 120, 1, 22, 113, 98, -102, 76, 25};
      _b_ac651a[1] = new byte[]{60, -94, 30, -38, -25};
      _b_ac651a[2] = new byte[]{-8, -22};
      _b_ac651a[3] = new byte[]{46, -2, -106, -124, -3, 96, 18, 31};
      _b_ac651a[4] = new byte[]{3, -113, -15, 53};
      _b_ac651a[5] = new byte[]{42, 75, 50, 90};
      _b_ac651a[6] = new byte[]{-112, -107, 124, -28, 24, 28, -18, 103, 91, 36, 2, -69, -122, -60};
      _b_ac651a[7] = new byte[]{-2, -16, -89, 14, 41, 59, 42, -120, 50, 24, -48};
      _b_ac651a[8] = new byte[]{-82, 7, -128, -86};
      _b_ac651a[9] = new byte[]{29, 27, -53, -54, -51};
      _b_ac651a[10] = new byte[]{-87, -104, 31, 107, 99, 10, -111, -10, 108};
      _b_ac651a[11] = new byte[]{45, -95, 87, -119, -25, 51, -39, 20, -24, 78};
      _b_ac651a[12] = new byte[]{-60, 127, -87, 47, 12, -10, 46, -82, 64, -114, -39, 101, -59};
      _b_ac651a[13] = new byte[]{104, -18, -30, 85, -30, 102, 116, -38, -95, 13, -117};
      _b_ac651a[14] = new byte[]{-114, 39, 61, -20, 76, -100, -71, 127, 72, -43, 68, -76, -116, 119};
   }

   private static void _str_chunk_1() {
      _b_ac651a[15] = new byte[]{-50, 118, 124, 8, 71, -21, -7, -101, 75, -33, 5, 93, -126, 53};
      _b_ac651a[16] = new byte[]{15, -76, 95, -94, -35, 56, -123, 61, -59, 83, 58, -8, 5, -18, 120, 94, -98, -8, 10, -28, 10, -74, 4, 115};
      _b_ac651a[17] = new byte[]{124, -72, -127, -36, -11, 34, 25, 65, -21};
      _b_ac651a[18] = new byte[]{87, 47, -34, 82, -46, -86, 83};
      _b_ac651a[19] = new byte[]{-49, 117, 34, -9, 17};
      _b_ac651a[20] = new byte[]{82, 107, 124, 28, -104, -30};
   }

   private void _native_api_119(Menu var1, SlotContent[] var2) {
      switch ((5562 * 5563 & 1) != 0 ? -1362293218 : -1135442502) {
         case -1362293218:
            throw null;
         case -1135442502:
            int var3 = var2.length;
            Iterator var4 = _jvm_bridge_230(this).iterator();

            label78:
            while (true) {
               switch (var4.hasNext() ? -301817407 : 1649034466) {
                  case -301817407:
                     Entry var5 = (Entry)var4.next();
                     SlotFactory var7 = (SlotFactory)var5.getValue();
                     SlotContent var8 = var1.buildSlotContent((String)var5.getKey(), var7, SlotBuildReason.BASE_FILL);
                     switch (var8 == null ? -975019781 : 599357761) {
                        case -975019781:
                           switch (-1370160007) {
                              case -1370160007:
                                 continue;
                              default:
                                 throw null;
                           }
                        case 599357761:
                           int[] var9 = _jvm_bridge_231(var7);
                           int var10 = var9.length;
                           int var11 = (191738129 ^ -191738129) + ((191738129 & -191738129) << 1);

                           while (true) {
                              switch (var11 < var10 ? -215502797 : 1897470815) {
                                 case -215502797:
                                    int var12 = var9[var11];
                                    switch (var12 >= 0 ? -1191510770 : 28420738) {
                                       case -1191510770:
                                          label60:
                                          switch (var12 >= var3 ? -1259403155 : 117966789) {
                                             case -1259403155:
                                                switch (-1890862449) {
                                                   case -1890862449:
                                                      break label60;
                                                   default:
                                                      throw null;
                                                }
                                             case 117966789:
                                                var2[var12] = var8;
                                                break;
                                             default:
                                                throw null;
                                          }
                                       case 28420738:
                                          var11++;
                                          switch (-48729860) {
                                             case -48729860:
                                                continue;
                                             default:
                                                throw null;
                                          }
                                       default:
                                          throw null;
                                    }
                                 case 1897470815:
                                    switch (-1150033073) {
                                       case -1150033073:
                                          continue label78;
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
                  case 1649034466:
                     return;
                  default:
                     throw null;
               }
            }
         default:
            throw null;
      }
   }

   private static YamlCodec<MenuConfig> _native_api_120(MenuSupplier var0) {
      switch ((8157 * 8158 & 1) != 0 ? 750775902 : -446552135) {
         case -446552135:
            return _jvm_bridge_232().map(_jvm_bridge_233(var0), _jvm_bridge_234());
         case 750775902:
            throw null;
         default:
            throw null;
      }
   }

   private Menu _native_api_121(Player var1, Menu var2) {
      switch ((4399 * 4400 & 1) != 0 ? -1154483264 : -1169558083) {
         case -1169558083:
            return this.defaultMenuCreator.createMenu(this, var1, var2);
         case -1154483264:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_122(YamlMap var1, File var2, MenuDecoder var3) {
      switch ((1162 * 1163 & 1) != 0 ? 46691453 : -2083361902) {
         case -2083361902:
            List var4 = _jvm_bridge_237(
               var2,
               this.loader,
               _jvm_bridge_236(
                  _jvm_bridge_235(
                     var1,
                     new String(
                        new char[]{
                           (char)('딀' ^ '땥'),
                           (char)(26485 ^ 26381),
                           (char)('녍' ^ '넹'),
                           (char)(10399 ^ 10490),
                           (char)(7961 ^ 8055),
                           (char)('ꗕ' ^ 'ꖱ'),
                           (char)(17146 ^ 17033)
                        }
                     )
                  ),
                  YamlCodec.STRING,
                  List.of()
               )
            );
            Iterator var5 = var4.iterator();

            while (true) {
               switch (var5.hasNext() ? -850681965 : 2094045295) {
                  case -850681965:
                     File var6 = (File)var5.next();
                     _jvm_bridge_238(var3, var6);
                     switch (-366012482) {
                        case -366012482:
                           continue;
                        default:
                           throw null;
                     }
                  case 2094045295:
                     return;
                  default:
                     throw null;
               }
            }
         case 46691453:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_123(File var1, Map<File, MenuConfig> var2) {
      switch ((7678 * 7679 & 1) != 0 ? -1985953015 : 1839480079) {
         case -1985953015:
            throw null;
         case 1839480079:
            var2.remove(var1);
            _jvm_bridge_239(this, new ArrayList(var2.values()), new ArrayList(var2.keySet()));
            return;
         default:
            throw null;
      }
   }

   private void _native_api_124(List<MenuConfig> var1, List<File> var2) {
      switch ((3017 * 3018 & 1) != 0 ? -611231774 : 162636512) {
         case -611231774:
            throw null;
         case 162636512:
            this.fromFiles = var2;
            HashMap var3 = new HashMap();
            int var4 = var1.size() - (-33889334 + 33889335);

            label90:
            while (true) {
               switch (var4 >= 0 ? 1407654492 : 1685944669) {
                  case 1407654492:
                     MenuConfig var5 = (MenuConfig)var1.get(var4);
                     var3.putAll(var5.idToItems);
                     var5.eventHandlers.forEach(_jvm_bridge_240(this));
                     switch (var5.id != null ? -802132158 : -855447966) {
                        case -855447966:
                           break;
                        case -802132158:
                           this.supersId.add(var5.id);
                           break;
                        default:
                           throw null;
                     }

                     this.onlyOpenFrom.addAll(var5.onlyOpenFrom);
                     this.inputSlots.addAll(var5.inputSlots);
                     _jvm_bridge_241(this.commandList, var5.commandList);

                     Iterator var6 = switch (var5.animation != null ? 1413826373 : 882999826) {
                        case 1413826373 -> {
                           label76:
                           switch (this.animation == null ? 988672619 : 270940751) {
                              case 270940751:
                                 _jvm_bridge_242(this.animation, var5.animation);
                                 break;
                              case 988672619:
                                 this.animation = var5.animation;
                                 switch (1258449711) {
                                    case 1258449711:
                                       break label76;
                                    default:
                                       throw null;
                                 }
                              default:
                                 throw null;
                           }
                        }
                        case 882999826 -> var5.animations.keySet().iterator();
                        default -> throw null;
                     };

                     while (true) {
                        switch (var6.hasNext() ? 470424619 : 1656782039) {
                           case 470424619:
                              String var7 = (String)var6.next();
                              switch (this.animations.containsKey(var7) ? -586096355 : 837711398) {
                                 case -586096355:
                                    _jvm_bridge_243(this.animations.get(var7), var5.animations.get(var7));
                                    switch (1437692653) {
                                       case 1437692653:
                                          continue;
                                       default:
                                          throw null;
                                    }
                                 case 837711398:
                                    this.animations.put(var7, var5.animations.get(var7));
                                    switch (-299526433) {
                                       case -299526433:
                                          continue;
                                       default:
                                          throw null;
                                    }
                                 default:
                                    throw null;
                              }
                           case 1656782039:
                              var4--;
                              switch (-1175160220) {
                                 case -1175160220:
                                    continue label90;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     }
                  case 1685944669:
                     var3.putAll(this.idToItems);
                     this.idToItems.clear();
                     this.idToItems.putAll(var3);
                     this.items = this.idToItems.values().stream().filter(_jvm_bridge_244()).sorted().toList();
                     return;
                  default:
                     throw null;
               }
            }
         default:
            throw null;
      }
   }

   private List<Entry<String, SlotFactory>> _native_api_125() {
      switch ((2083 * 2084 & 1) != 0 ? -815953192 : 108060249) {
         case -815953192:
            throw null;
         case 108060249:
            return this.idToItems.entrySet().stream().filter(_jvm_bridge_245()).sorted(Entry.comparingByValue()).toList();
         default:
            throw null;
      }
   }

   private boolean _native_api_126(Menu var1) {
      switch ((7863 * 7864 & 1) != 0 ? 801491991 : 1605478671) {
         case 801491991:
            throw null;
         case 1605478671:
            switch (this.onlyOpenFrom.isEmpty() ? 490072205 : -420194964) {
               case -420194964:
                  switch (var1 != null ? 1662854482 : 1695659890) {
                     case 1662854482:
                        switch (var1.config().id == null ? -1727041876 : 1291424891) {
                           case -1727041876:
                              break;
                           case 1291424891:
                              switch (this.onlyOpenFrom.contains(var1.config().id) ? -1024994496 : 2051057968) {
                                 case -1024994496:
                                    return ((-6778069 + 6778070) != 0);
                                 case 2051057968:
                                    Iterator var2 = var1.config().supersId.iterator();

                                    while (true) {
                                       switch (var2.hasNext() ? 1564061868 : 867928371) {
                                          case 867928371:
                                             return (((20402613 ^ -20402613) + ((20402613 & -20402613) << 1)) != 0);
                                          case 1564061868:
                                             NamespacedKey var3 = (NamespacedKey)var2.next();
                                             switch (!this.supersId.contains(var3) ? 1427133578 : -536767510) {
                                                case -536767510:
                                                   return ((940737502 ^ 940737503) != 0);
                                                case 1427133578:
                                                   switch (-597830933) {
                                                      case -597830933:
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
                     case 1695659890:
                        return (((42808312 ^ -42808312) + ((42808312 & -42808312) << 1)) != 0);
                     default:
                        throw null;
                  }
               case 490072205:
                  return (((205402258 ^ -205402257) + ((205402258 & -205402257) << 1)) != 0);
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private void _native_api_127(MenuLoader var1) {
      switch ((7040 * 7041 & 1) != 0 ? -1995278080 : -801338298) {
         case -1995278080:
            throw null;
         case -801338298:
            this.loader = var1;
            return;
         default:
            throw null;
      }
   }

   private MenuSupplier _native_api_128() {
      switch ((8373 * 8374 & 1) != 0 ? 1098583849 : -612241143) {
         case -612241143:
            return this.defaultMenuCreator;
         case 1098583849:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_129(MenuSupplier var1) {
      switch ((5217 * 5218 & 1) != 0 ? 672169461 : -1267356082) {
         case -1267356082:
            this.defaultMenuCreator = var1;
            return;
         case 672169461:
            throw null;
         default:
            throw null;
      }
   }

   private YamlCodec<? extends MenuConfig> _native_api_130() {
      switch ((5851 * 5852 & 1) != 0 ? -1796078962 : 77680336) {
         case -1796078962:
            throw null;
         case 77680336:
            return _jvm_bridge_246();
         default:
            throw null;
      }
   }

   private void _native_api_131(Path var1) {
      switch ((346 * 347 & 1) != 0 ? 1968477682 : 2093471729) {
         case 1968477682:
            throw null;
         case 2093471729:
            _jvm_bridge_248(this, var1, _jvm_bridge_247(this));
            return;
         default:
            throw null;
      }
   }

   private void _native_api_132(Path var1, String var2) {
      if ((3498 * 3499 & 1) != 0) {
         throw null;
      } else {
         try {
            if (!var1.toFile().exists()) {
               var1.toFile().mkdirs();
            }

            Files.writeString(
               var1.resolve(var2 + new String(new char[]{(char)('鶖' ^ '鶸'), (char)('\ud868' ^ '\ud811'), (char)('꺟' ^ '껲'), (char)('꼏' ^ '꽣')})),
               _jvm_bridge_251((YamlMap)_jvm_bridge_250(_jvm_bridge_249(this).encode(this)).result())
            );
            int var3 = -29288935 + 29288935;

            for (MenuConfig var5 : this.supers) {
               String var10003 = _jvm_bridge_252(var5);
               int var8 = var3++;
               String var7 = var10003;
               _jvm_bridge_253(var5, var1, var2 + new String(new char[]{(char)(22848 ^ 22884)}) + var7 + new String(new char[]{(char)('쏫' ^ '쏏')}) + var8);
            }
         } catch (IOException var9) {
            throw new RuntimeException(var9);
         }
      }
   }

   private String _native_api_133() {
      switch ((4061 * 4062 & 1) != 0 ? 1775989989 : -1394696630) {
         case -1394696630:
            switch (this.id == null ? -1266683871 : 497605758) {
               case -1266683871:
                  String var10000 = new String(
                     new char[]{
                        (char)('芆' ^ '苧'),
                        (char)('\udff5' ^ '\udf9b'),
                        (char)(20600 ^ 20503),
                        (char)(6895 ^ 6785),
                        (char)(17790 ^ 17671),
                        (char)(5615 ^ 5506),
                        (char)(15009 ^ 15054),
                        (char)('승' ^ '싌'),
                        (char)('쳧' ^ '첔')
                     }
                  );
                  switch (-1466288183) {
                     case -1466288183:
                        return var10000;
                     default:
                        throw null;
                  }
               case 497605758:
                  String var2 = this.id.getKey();
                  String var1 = this.id.getNamespace();
                  return var1 + new String(new char[]{(char)('ꘆ' ^ 'ꙙ')}) + var2;
               default:
                  throw null;
            }
         case 1775989989:
            throw null;
         default:
            throw null;
      }
   }

   private Set<NamespacedKey> _native_api_134() {
      switch ((1750 * 1751 & 1) != 0 ? -820360470 : 1183133506) {
         case -820360470:
            throw null;
         case 1183133506:
            return this.supersId;
         default:
            throw null;
      }
   }

   private List<MenuConfig> _native_api_135() {
      switch ((2461 * 2462 & 1) != 0 ? -1142585667 : -1783902312) {
         case -1783902312:
            return this.supers;
         case -1142585667:
            throw null;
         default:
            throw null;
      }
   }

   private NamespacedKey _native_api_136() {
      switch ((5237 * 5238 & 1) != 0 ? 1829479188 : 1282065488) {
         case 1282065488:
            return this.id;
         case 1829479188:
            throw null;
         default:
            throw null;
      }
   }

   private NamespacedKey _native_api_137() {
      switch ((7630 * 7631 & 1) != 0 ? -687325743 : -862307225) {
         case -862307225:
            return this.provider;
         case -687325743:
            throw null;
         default:
            throw null;
      }
   }

   private InventoryType _native_api_138() {
      switch ((4027 * 4028 & 1) != 0 ? 2103340934 : 1063023832) {
         case 1063023832:
            return this.invType;
         case 2103340934:
            throw null;
         default:
            throw null;
      }
   }

   private int _native_api_139() {
      switch ((6388 * 6389 & 1) != 0 ? 1054030264 : -1343995736) {
         case -1343995736:
            return this.size;
         case 1054030264:
            throw null;
         default:
            throw null;
      }
   }

   private Set<NamespacedKey> _native_api_140() {
      switch ((6762 * 6763 & 1) != 0 ? 1169243761 : -1027577509) {
         case -1027577509:
            return this.onlyOpenFrom;
         case 1169243761:
            throw null;
         default:
            throw null;
      }
   }

   private Set<Integer> _native_api_141() {
      switch ((4910 * 4911 & 1) != 0 ? -200988860 : -1212391078) {
         case -1212391078:
            return this.inputSlots;
         case -200988860:
            throw null;
         default:
            throw null;
      }
   }

   private Map<String, String> _native_api_142() {
      switch ((939 * 940 & 1) != 0 ? 1933046531 : 244304207) {
         case 244304207:
            return this.args;
         case 1933046531:
            throw null;
         default:
            throw null;
      }
   }

   private Map<String, SlotFactory> _native_api_143() {
      switch ((9392 * 9393 & 1) != 0 ? 1679538585 : 238029579) {
         case 238029579:
            return this.idToItems;
         case 1679538585:
            throw null;
         default:
            throw null;
      }
   }

   private YamlMap _native_api_144() {
      switch ((6713 * 6714 & 1) != 0 ? 424342107 : -118769505) {
         case -118769505:
            return this.yaml;
         case 424342107:
            throw null;
         default:
            throw null;
      }
   }

   private CashedYamlMap _native_api_145() {
      switch ((9653 * 9654 & 1) != 0 ? 78798547 : 502371219) {
         case 78798547:
            throw null;
         case 502371219:
            return this.cachedYaml;
         default:
            throw null;
      }
   }

   private String _native_api_146() {
      switch ((319 * 320 & 1) != 0 ? -328112243 : -1401523328) {
         case -1401523328:
            return this.title;
         case -328112243:
            throw null;
         default:
            throw null;
      }
   }

   private List<SlotFactory> _native_api_147() {
      switch ((9957 * 9958 & 1) != 0 ? 1460272929 : 266396205) {
         case 266396205:
            return this.items;
         case 1460272929:
            throw null;
         default:
            throw null;
      }
   }

   private Animator.AnimatorContext _native_api_148() {
      switch ((2595 * 2596 & 1) != 0 ? 2137616286 : 632223795) {
         case 632223795:
            return this.animation;
         case 2137616286:
            throw null;
         default:
            throw null;
      }
   }

   private Map<String, Animator.AnimatorContext> _native_api_149() {
      switch ((1769 * 1770 & 1) != 0 ? 194547851 : 1772920729) {
         case 194547851:
            throw null;
         case 1772920729:
            return this.animations;
         default:
            throw null;
      }
   }

   private CommandList _native_api_150() {
      switch ((4130 * 4131 & 1) != 0 ? 1304972153 : -1470022548) {
         case -1470022548:
            return this.commandList;
         case 1304972153:
            throw null;
         default:
            throw null;
      }
   }

   private Map<String, Commands> _native_api_151() {
      switch ((9350 * 9351 & 1) != 0 ? 1822558764 : 1702069323) {
         case 1702069323:
            return this.eventHandlers;
         case 1822558764:
            throw null;
         default:
            throw null;
      }
   }

   private long _native_api_152() {
      switch ((1333 * 1334 & 1) != 0 ? -598252690 : 1738446055) {
         case -598252690:
            throw null;
         case 1738446055:
            return this.clickCooldown;
         default:
            throw null;
      }
   }

   private Object _native_api_153() {
      switch ((1010 * 1011 & 1) != 0 ? 443241352 : -1323925331) {
         case -1323925331:
            return this.data;
         case 443241352:
            throw null;
         default:
            throw null;
      }
   }

   private MenuLoader _native_api_154() {
      switch ((2994 * 2995 & 1) != 0 ? 1673013596 : 1705114708) {
         case 1673013596:
            throw null;
         case 1705114708:
            return this.loader;
         default:
            throw null;
      }
   }

   private List<File> _native_api_155() {
      switch ((1312 * 1313 & 1) != 0 ? 1713515151 : -1144787529) {
         case -1144787529:
            return this.fromFiles;
         case 1713515151:
            throw null;
         default:
            throw null;
      }
   }

   private SlotFactory _native_api_156(String var1, Menu var2) {
      switch ((6539 * 6540 & 1) != 0 ? -1453315631 : 418071185) {
         case -1453315631:
            throw null;
         case 418071185:
            return this.idToItems.get(var1);
         default:
            throw null;
      }
   }

   private NamespacedKey _native_api_157() {
      switch ((8881 * 8882 & 1) != 0 ? 618252424 : 815417197) {
         case 618252424:
            throw null;
         case 815417197:
            return this.id;
         default:
            throw null;
      }
   }

   private void _native_api_158(NamespacedKey var1) {
      switch ((8375 * 8376 & 1) != 0 ? 1131504287 : -1653037587) {
         case -1653037587:
            this.id = var1;
            return;
         case 1131504287:
            throw null;
         default:
            throw null;
      }
   }

   private static boolean _native_api_159(Entry var0) {
      switch ((6811 * 6812 & 1) != 0 ? -1962145627 : -1841943875) {
         case -1962145627:
            throw null;
         case -1841943875:
            return _jvm_bridge_254((SlotFactory)var0.getValue());
         default:
            throw null;
      }
   }

   private void _native_api_160(String var1, Commands var2) {
      switch ((4208 * 4209 & 1) != 0 ? -1823096648 : 2101512410) {
         case -1823096648:
            throw null;
         case 2101512410:
            Commands var3 = this.eventHandlers.get(var1);
            switch (var3 == null ? -297168746 : -1041999124) {
               case -1041999124:
                  _jvm_bridge_255(var3, var2);
                  return;
               case -297168746:
                  this.eventHandlers.put(var1, var2);
                  switch (677612755) {
                     case 677612755:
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

   private static MenuConfig _native_api_161(MenuConfig var0) {
      switch ((6550 * 6551 & 1) != 0 ? 1485542482 : -510363330) {
         case -510363330:
            return var0;
         case 1485542482:
            throw null;
         default:
            throw null;
      }
   }

   private static MenuConfig _native_api_162(MenuSupplier var0, MenuConfig var1) {
      switch ((7990 * 7991 & 1) != 0 ? 264182793 : 1887494012) {
         case 264182793:
            throw null;
         case 1887494012:
            _jvm_bridge_256(var1, var0);
            return var1;
         default:
            throw null;
      }
   }

   private static void _native_api_163(MenuConfig var0, YamlMap var1) {
      switch ((1251 * 1252 & 1) != 0 ? 1828709092 : 317971341) {
         case 317971341:
            var0.yaml = var1;
            var0.cachedYaml = new CashedYamlMap(var1);
            return;
         case 1828709092:
            throw null;
         default:
            throw null;
      }
   }

   private static YamlMap _native_api_164(MenuConfig var0) {
      switch ((3108 * 3109 & 1) != 0 ? -383555053 : 1914716869) {
         case -383555053:
            throw null;
         case 1914716869:
            return null;
         default:
            throw null;
      }
   }

   private static void _native_api_165(MenuConfig var0, Long var1) {
      switch ((5669 * 5670 & 1) != 0 ? -2031192016 : 829111156) {
         case -2031192016:
            throw null;
         case 829111156:
            var0.clickCooldown = var1;
            return;
         default:
            throw null;
      }
   }

   private static Long _native_api_166(MenuConfig var0) {
      switch ((6045 * 6046 & 1) != 0 ? 1553214050 : 1112951701) {
         case 1112951701:
            return var0.clickCooldown;
         case 1553214050:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_167(MenuConfig var0, Map var1) {
      switch ((3639 * 3640 & 1) != 0 ? 711136260 : 252302584) {
         case 252302584:
            var0.eventHandlers.putAll(var1);
            return;
         case 711136260:
            throw null;
         default:
            throw null;
      }
   }

   private static Map _native_api_168(MenuConfig var0) {
      switch ((5987 * 5988 & 1) != 0 ? 1218951153 : -1484440994) {
         case -1484440994:
            return var0.eventHandlers;
         case 1218951153:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_169(MenuConfig var0, CommandList var1) {
      switch ((6248 * 6249 & 1) != 0 ? 206160420 : -1839957460) {
         case -1839957460:
            var0.commandList = var1;
            return;
         case 206160420:
            throw null;
         default:
            throw null;
      }
   }

   private static CommandList _native_api_170(MenuConfig var0) {
      switch ((4425 * 4426 & 1) != 0 ? -121376163 : 600794945) {
         case -121376163:
            throw null;
         case 600794945:
            return var0.commandList;
         default:
            throw null;
      }
   }

   private static void _native_api_171(MenuConfig var0, Map var1) {
      switch ((1897 * 1898 & 1) != 0 ? 254382193 : -313285067) {
         case -313285067:
            var0.animations.putAll(var1);
            return;
         case 254382193:
            throw null;
         default:
            throw null;
      }
   }

   private static Map _native_api_172(MenuConfig var0) {
      switch ((5508 * 5509 & 1) != 0 ? 1850153216 : -791121774) {
         case -791121774:
            return var0.animations;
         case 1850153216:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_173(MenuConfig var0, Animator.AnimatorContext var1) {
      switch ((2727 * 2728 & 1) != 0 ? 1727609461 : 1116042054) {
         case 1116042054:
            var0.animation = var1;
            return;
         case 1727609461:
            throw null;
         default:
            throw null;
      }
   }

   private static Animator.AnimatorContext _native_api_174(MenuConfig var0) {
      switch ((9678 * 9679 & 1) != 0 ? 806146763 : -1771707164) {
         case -1771707164:
            return var0.animation;
         case 806146763:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_175(MenuConfig var0, Map var1) {
      switch ((2733 * 2734 & 1) != 0 ? 786440836 : 460421300) {
         case 460421300:
            var0.idToItems.putAll(var1);
            return;
         case 786440836:
            throw null;
         default:
            throw null;
      }
   }

   private static Map _native_api_176(MenuConfig var0) {
      switch ((4333 * 4334 & 1) != 0 ? -2134350483 : -227727177) {
         case -2134350483:
            throw null;
         case -227727177:
            return var0.idToItems;
         default:
            throw null;
      }
   }

   private static void _native_api_177(MenuConfig var0, Map var1) {
      switch ((9891 * 9892 & 1) != 0 ? 383408079 : 333039099) {
         case 333039099:
            var0.args.putAll(var1);
            return;
         case 383408079:
            throw null;
         default:
            throw null;
      }
   }

   private static Map _native_api_178(MenuConfig var0) {
      switch ((439 * 440 & 1) != 0 ? 766988608 : 1291904523) {
         case 766988608:
            throw null;
         case 1291904523:
            return var0.args;
         default:
            throw null;
      }
   }

   private static void _native_api_179(MenuConfig var0, int[] var1) {
      switch ((782 * 783 & 1) != 0 ? 1790990287 : 145952154) {
         case 145952154:
            int[] var2 = var1;
            int var3 = var1.length;
            int var4 = -570730386 ^ -570730386;

            while (true) {
               switch (var4 < var3 ? 1532838794 : 1224649355) {
                  case 1224649355:
                     return;
                  case 1532838794:
                     int var5 = var2[var4];
                     var0.inputSlots.add(var5);
                     var4++;
                     switch (727011373) {
                        case 727011373:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case 1790990287:
            throw null;
         default:
            throw null;
      }
   }

   private static int[] _native_api_180(MenuConfig var0) {
      switch ((3012 * 3013 & 1) != 0 ? -1475332045 : 138516142) {
         case -1475332045:
            throw null;
         case 138516142:
            int[] var1 = new int[var0.inputSlots.size()];
            int var2 = -248949803 + 248949803;
            Iterator var3 = var0.inputSlots.iterator();

            while (true) {
               switch (var3.hasNext() ? 209740322 : 2096512138) {
                  case 209740322:
                     int var4 = (Integer)var3.next();
                     var1[var2++] = var4;
                     switch (-1385289203) {
                        case -1385289203:
                           continue;
                        default:
                           throw null;
                     }
                  case 2096512138:
                     return var1;
                  default:
                     throw null;
               }
            }
         default:
            throw null;
      }
   }

   private static void _native_api_181(MenuConfig var0, Set var1) {
      switch ((3855 * 3856 & 1) != 0 ? 1149146628 : -598908193) {
         case -598908193:
            var0.onlyOpenFrom.addAll(var1);
            return;
         case 1149146628:
            throw null;
         default:
            throw null;
      }
   }

   private static Set _native_api_182(MenuConfig var0) {
      switch ((7580 * 7581 & 1) != 0 ? -1876919592 : 1861742653) {
         case -1876919592:
            throw null;
         case 1861742653:
            return var0.onlyOpenFrom;
         default:
            throw null;
      }
   }

   private static void _native_api_183(MenuConfig var0, Integer var1) {
      switch ((7044 * 7045 & 1) != 0 ? -150776206 : -524155064) {
         case -524155064:
            var0.size = var1;
            return;
         case -150776206:
            throw null;
         default:
            throw null;
      }
   }

   private static Integer _native_api_184(MenuConfig var0) {
      switch ((9591 * 9592 & 1) != 0 ? 1814753184 : 803405908) {
         case 803405908:
            return var0.size;
         case 1814753184:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_185(MenuConfig var0, InventoryType var1) {
      switch ((7554 * 7555 & 1) != 0 ? -2041266526 : -931876751) {
         case -2041266526:
            throw null;
         case -931876751:
            var0.invType = var1;
            return;
         default:
            throw null;
      }
   }

   private static InventoryType _native_api_186(MenuConfig var0) {
      switch ((5831 * 5832 & 1) != 0 ? -482924940 : 270414462) {
         case -482924940:
            throw null;
         case 270414462:
            return var0.invType;
         default:
            throw null;
      }
   }

   private static void _native_api_187(MenuConfig var0, NamespacedKey var1) {
      switch ((9825 * 9826 & 1) != 0 ? 307663400 : -1917793533) {
         case -1917793533:
            var0.provider = var1;
            return;
         case 307663400:
            throw null;
         default:
            throw null;
      }
   }

   private static NamespacedKey _native_api_188(MenuConfig var0) {
      switch ((9035 * 9036 & 1) != 0 ? 624750585 : 1922530200) {
         case 624750585:
            throw null;
         case 1922530200:
            return var0.provider;
         default:
            throw null;
      }
   }

   private static void _native_api_189(MenuConfig var0, NamespacedKey var1) {
      switch ((9614 * 9615 & 1) != 0 ? -1525429355 : 257143973) {
         case -1525429355:
            throw null;
         case 257143973:
            var0.id = var1;
            return;
         default:
            throw null;
      }
   }

   private static NamespacedKey _native_api_190(MenuConfig var0) {
      switch ((9074 * 9075 & 1) != 0 ? 1448161578 : -1038544810) {
         case -1038544810:
            return var0.id;
         case 1448161578:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_191(MenuConfig var0, String var1) {
      switch ((9913 * 9914 & 1) != 0 ? 347265809 : -832515229) {
         case -832515229:
            var0.title = var1;
            return;
         case 347265809:
            throw null;
         default:
            throw null;
      }
   }

   private static String _native_api_192(MenuConfig var0) {
      switch ((3557 * 3558 & 1) != 0 ? 1860861871 : -1977709615) {
         case -1977709615:
            return var0.title;
         case 1860861871:
            throw null;
         default:
            throw null;
      }
   }

   private static MenuSupplier _jvm_bridge_193() {
      return DefaultMenu::new;
   }

   private static Function _jvm_bridge_194(MenuSupplier var0) {
      return var1 -> _native_api_162(var0, var1);
   }

   private static Function _jvm_bridge_195() {
      return var0 -> _native_api_161(var0);
   }

   private static BiConsumer _jvm_bridge_196(MenuConfig var0) {
      return (var1, var2) -> this._native_api_160(var1, var2);
   }

   private static Predicate _jvm_bridge_197() {
      return SlotFactory::hasSlot;
   }

   private static Predicate _jvm_bridge_198() {
      return var0 -> _native_api_159(var0);
   }

   private static Supplier _jvm_bridge_199() {
      return MenuConfig::new;
   }

   private static Function _jvm_bridge_200() {
      return var0 -> _native_api_192(var0);
   }

   private static BiConsumer _jvm_bridge_201() {
      return (var0, var1) -> _native_api_191(var0, var1);
   }

   private static Function _jvm_bridge_202() {
      return var0 -> _native_api_190(var0);
   }

   private static BiConsumer _jvm_bridge_203() {
      return (var0, var1) -> _native_api_189(var0, var1);
   }

   private static Function _jvm_bridge_204() {
      return var0 -> _native_api_188(var0);
   }

   private static BiConsumer _jvm_bridge_205() {
      return (var0, var1) -> _native_api_187(var0, var1);
   }

   private static Function _jvm_bridge_206() {
      return var0 -> _native_api_186(var0);
   }

   private static BiConsumer _jvm_bridge_207() {
      return (var0, var1) -> _native_api_185(var0, var1);
   }

   private static Function _jvm_bridge_208() {
      return var0 -> _native_api_184(var0);
   }

   private static BiConsumer _jvm_bridge_209() {
      return (var0, var1) -> _native_api_183(var0, var1);
   }

   private static Function _jvm_bridge_210() {
      return var0 -> _native_api_182(var0);
   }

   private static BiConsumer _jvm_bridge_211() {
      return (var0, var1) -> _native_api_181(var0, var1);
   }

   private static Function _jvm_bridge_212() {
      return var0 -> _native_api_180(var0);
   }

   private static BiConsumer _jvm_bridge_213() {
      return (var0, var1) -> _native_api_179(var0, var1);
   }

   private static Function _jvm_bridge_214() {
      return var0 -> _native_api_178(var0);
   }

   private static BiConsumer _jvm_bridge_215() {
      return (var0, var1) -> _native_api_177(var0, var1);
   }

   private static Function _jvm_bridge_216() {
      return var0 -> _native_api_176(var0);
   }

   private static BiConsumer _jvm_bridge_217() {
      return (var0, var1) -> _native_api_175(var0, var1);
   }

   private static Function _jvm_bridge_218() {
      return var0 -> _native_api_174(var0);
   }

   private static BiConsumer _jvm_bridge_219() {
      return (var0, var1) -> _native_api_173(var0, var1);
   }

   private static Function _jvm_bridge_220() {
      return var0 -> _native_api_172(var0);
   }

   private static BiConsumer _jvm_bridge_221() {
      return (var0, var1) -> _native_api_171(var0, var1);
   }

   private static Function _jvm_bridge_222() {
      return var0 -> _native_api_170(var0);
   }

   private static BiConsumer _jvm_bridge_223() {
      return (var0, var1) -> _native_api_169(var0, var1);
   }

   private static Function _jvm_bridge_224() {
      return var0 -> _native_api_168(var0);
   }

   private static BiConsumer _jvm_bridge_225() {
      return (var0, var1) -> _native_api_167(var0, var1);
   }

   private static Function _jvm_bridge_226() {
      return var0 -> _native_api_166(var0);
   }

   private static BiConsumer _jvm_bridge_227() {
      return (var0, var1) -> _native_api_165(var0, var1);
   }

   private static Function _jvm_bridge_228() {
      return var0 -> _native_api_164(var0);
   }

   private static BiConsumer _jvm_bridge_229() {
      return (var0, var1) -> _native_api_163(var0, var1);
   }

   private static List _jvm_bridge_230(MenuConfig var0) {
      return var0.sortedItemsWithSlots();
   }

   private static int[] _jvm_bridge_231(SlotFactory var0) {
      return var0.slots();
   }

   private static YamlCodec _jvm_bridge_232() {
      return _f_d902f();
   }

   private static Function _jvm_bridge_233(MenuSupplier var0) {
      return _lambda_bridge_77(var0);
   }

   private static Function _jvm_bridge_234() {
      return _lambda_bridge_78();
   }

   private static YamlValue _jvm_bridge_235(YamlMap var0, String var1) {
      return var0.get(var1);
   }

   private static List _jvm_bridge_236(YamlValue var0, YamlCodec var1, List var2) {
      return var0.asList(var1, var2);
   }

   private static List _jvm_bridge_237(File var0, MenuLoader var1, List var2) {
      return kolbasa8537946120.kolbasa2815934670(var0, var1, var2);
   }

   private static MenuConfig _jvm_bridge_238(MenuDecoder var0, File var1) {
      return var0.loadFile(var1);
   }

   private static void _jvm_bridge_239(MenuConfig var0, List var1, List var2) {
      var0.supers(var1, var2);
   }

   private static BiConsumer _jvm_bridge_240(MenuConfig var0) {
      return _lambda_bridge_79(var0);
   }

   private static void _jvm_bridge_241(CommandList var0, CommandList var1) {
      var0.merge(var1);
   }

   private static void _jvm_bridge_242(Animator.AnimatorContext var0, Animator.AnimatorContext var1) {
      var0.merge(var1);
   }

   private static void _jvm_bridge_243(Animator.AnimatorContext var0, Animator.AnimatorContext var1) {
      var0.merge(var1);
   }

   private static Predicate _jvm_bridge_244() {
      return _lambda_bridge_80();
   }

   private static Predicate _jvm_bridge_245() {
      return _lambda_bridge_81();
   }

   private static YamlCodec _jvm_bridge_246() {
      return _f_4ebdc6();
   }

   private static String _jvm_bridge_247(MenuConfig var0) {
      return var0.getSaveName();
   }

   private static void _jvm_bridge_248(MenuConfig var0, Path var1, String var2) {
      var0.dump(var1, var2);
   }

   private static YamlCodec _jvm_bridge_249(MenuConfig var0) {
      return var0.codec();
   }

   private static DataResult _jvm_bridge_250(YamlValue var0) {
      return var0.asYamlMap();
   }

   private static String _jvm_bridge_251(YamlMap var0) {
      return BoostedYamlMaps.dump(var0);
   }

   private static String _jvm_bridge_252(MenuConfig var0) {
      return var0.getSaveName();
   }

   private static void _jvm_bridge_253(MenuConfig var0, Path var1, String var2) {
      var0.dump(var1, var2);
   }

   private static boolean _jvm_bridge_254(SlotFactory var0) {
      return var0.hasSlot();
   }

   private static void _jvm_bridge_255(Commands var0, MenuEventHandler var1) {
      var0.addHandler(var1);
   }

   private static void _jvm_bridge_256(MenuConfig var0, MenuSupplier var1) {
      var0.setDefaultMenuCreator(var1);
   }
}
