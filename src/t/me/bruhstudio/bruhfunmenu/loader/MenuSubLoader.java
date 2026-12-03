package t.me.bruhstudio.bruhfunmenu.loader;

import dev.by1337.yaml.codec.DataResult;
import java.io.File;
import java.nio.charset.StandardCharsets;
import org.bukkit.Keyed;
import org.bukkit.NamespacedKey;
import org.bukkit.plugin.Plugin;
import org.slf4j.Logger;
import t.me.bruhstudio.bruhfunmenu.registry.RegistryLike;

public class MenuSubLoader {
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
   private final Logger log;
   protected final MenuCodecRegistry menuCodecRegistry = new MenuCodecRegistry();
   protected final RegistryLike<MenuConfig> menus = new RegistryLike<>();
   private final File homeDir;
   private final Plugin plugin;
   private final MenuLoader base;
   private static String[] _c_e15e9b;
   private static byte[][] _b_d9883f;

   public MenuSubLoader(File var1, Plugin var2, MenuLoader var3) {
      this.homeDir = var1;
      this.plugin = var2;
      this.log = var2.getSLF4JLogger();
      this.base = var3;
   }

   public MenuCodecRegistry menuCodecRegistry() {
      return this._native_api_12();
   }

   public RegistryLike<MenuConfig> menus() {
      return this._native_api_13();
   }

   public void reload() {
      this._native_api_14();
   }

   public void loadMenus() {
      this._native_api_15();
   }

   private void recursiveLoad(File var1) {
      this._native_api_16(var1);
   }

   private static void _sec_18ffed() {
   }

   static {
      _native_clinit_17();
   }

   private static String _str_16e3d3(int var0, int var1) {
      String var2 = _c_e15e9b[var0];
      switch (var2 != null ? 540423099 : -2111567370) {
         case -2111567370:
            byte[] var3 = _b_d9883f[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -99, -111, 31, 91, -54, -5, 74, -68, 124, 78, 24, -9, -21, 114, 117, 20, 68, 73, -55, -11, -5, 72, -8, 116, -18, 87, 14, -28, 1, 112, -118, -112
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -1869612391 : 248222207) {
                  case -1869612391:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-106059090) {
                        case -106059090:
                           continue;
                        default:
                           throw null;
                     }
                  case 248222207:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_e15e9b[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         case 540423099:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_d9883f[0] = new byte[]{
         74,
         -19,
         -49,
         112,
         62,
         -126,
         -45,
         -113,
         -126,
         115,
         -51,
         -33,
         27,
         11,
         -20,
         62,
         -80,
         58,
         5,
         -110,
         9,
         58,
         47,
         85,
         22,
         45,
         -105,
         -27,
         -7,
         1,
         86,
         -19,
         44,
         -9,
         -37
      };
      _b_d9883f[1] = new byte[]{-50, -27, -9, -25, -38, -102, -87, 12, 96, 97, -3, 74, -30, 23};
      _b_d9883f[2] = new byte[]{96, -123, -77, 73, 47, -21, -78, -82, -127, 79, -91, -21, 10, 110, -39, 22, -9, 90, 112, -25, 4, 72, 82, 106};
      _b_d9883f[3] = new byte[]{-24, 55, 114, -77, -4, 79, 49, 86, 84};
      _b_d9883f[4] = new byte[]{-50, -63, 30, 1, -42, -90, 72};
      _b_d9883f[5] = new byte[]{-122, 18, -48, 106, -59};
      _b_d9883f[6] = new byte[]{-19, 65, -99, -63, -70, 42};
   }

   private MenuCodecRegistry _native_api_12() {
      switch ((2152 * 2153 & 1) != 0 ? 1543439893 : 1424867580) {
         case 1424867580:
            return this.menuCodecRegistry;
         case 1543439893:
            throw null;
         default:
            throw null;
      }
   }

   private RegistryLike<MenuConfig> _native_api_13() {
      switch ((6406 * 6407 & 1) != 0 ? 1030279888 : -1062427979) {
         case -1062427979:
            return this.menus;
         case 1030279888:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_14() {
      switch ((2620 * 2621 & 1) != 0 ? 1916662331 : -1284405773) {
         case -1284405773:
            _jvm_bridge_18(this.base, this);
            _jvm_bridge_19(this);
            return;
         case 1916662331:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_15() {
      switch ((3171 * 3172 & 1) != 0 ? -1390900373 : -1873357278) {
         case -1873357278:
            _jvm_bridge_20(this.menus);
            _jvm_bridge_21(this, this.homeDir);
            return;
         case -1390900373:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_16(File var1) {
      if ((5952 * 5953 & 1) != 0) {
         throw null;
      } else {
         if (var1.isDirectory()) {
            File[] var2 = var1.listFiles();
            int var3 = var2.length;

            for (int var4 = -63085472 + 63085472; var4 < var3; var4++) {
               File var5 = var2[var4];
               _jvm_bridge_22(this, var5);
            }
         } else if (var1.getName().endsWith(new String(new char[]{(char)(9469 ^ 9427), (char)(21778 ^ 21867), (char)(10151 ^ 10186), (char)(27927 ^ 28027)}))
            || var1.getName()
               .endsWith(new String(new char[]{(char)('꼏' ^ '꼡'), (char)(11735 ^ 11694), (char)(27290 ^ 27387), (char)('갂' ^ '걯'), (char)(17065 ^ 17093)}))) {
            try {
               DataResult var7 = _jvm_bridge_23(new MenuDecoder(this.base), var1);
               if (var7.hasError()) {
                  this.log
                     .error(
                        new String(
                           new char[]{
                              (char)(9873 ^ 9940),
                              (char)('ꒀ' ^ 'ꓲ'),
                              (char)('\udc85' ^ '\udcf7'),
                              (char)('誗' ^ '諸'),
                              (char)(16980 ^ 16934),
                              (char)(18484 ^ 18503),
                              (char)(14099 ^ 14131),
                              (char)('ꇝ' ^ 'ꆴ'),
                              (char)('ꪞ' ^ '꫰'),
                              (char)(16346 ^ 16378),
                              (char)('\uec03' ^ '\uec78'),
                              (char)('鈳' ^ '鉎'),
                              (char)('줂' ^ '줈'),
                              (char)(11556 ^ 11615),
                              (char)('휩' ^ '흔')
                           }
                        ),
                        var1.getPath(),
                        var7.error()
                     );
               }

               MenuConfig var8 = (MenuConfig)var7.result();
               if (var8 != null && _jvm_bridge_24(var8) != null) {
                  _jvm_bridge_25(this.menus, var8);
               }
            } catch (Exception var6) {
               this.log.error(_str_16e3d3(0, 1203314065), var1.getPath(), var6);
            }
         }
      }
   }

   private static void _native_clinit_17() {
      _c_e15e9b = new String[7];
      _b_d9883f = new byte[7][];
      _str_chunk_0();
      _sec_18ffed();
   }

   private static void _jvm_bridge_18(MenuLoader var0, MenuSubLoader var1) {
      var0.onReload(var1);
   }

   private static void _jvm_bridge_19(MenuSubLoader var0) {
      var0.loadMenus();
   }

   private static void _jvm_bridge_20(RegistryLike var0) {
      var0.clear();
   }

   private static void _jvm_bridge_21(MenuSubLoader var0, File var1) {
      var0.recursiveLoad(var1);
   }

   private static void _jvm_bridge_22(MenuSubLoader var0, File var1) {
      var0.recursiveLoad(var1);
   }

   private static DataResult _jvm_bridge_23(MenuDecoder var0, File var1) {
      return var0.decode(var1);
   }

   private static NamespacedKey _jvm_bridge_24(MenuConfig var0) {
      return var0.id();
   }

   private static void _jvm_bridge_25(RegistryLike var0, Keyed var1) {
      var0.register(var1);
   }
}
