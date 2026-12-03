package t.me.bruhstudio.bruhfunmenu.hook;

import java.nio.charset.StandardCharsets;
import java.util.Objects;
import java.util.UUID;
import net.milkbowl.vault.economy.Economy;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.plugin.RegisteredServiceProvider;

public class VaultHook {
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
   private static final VaultHook INSTANCE = new VaultHook();
   private final Economy econ;
   private static String[] _c_ed6892 = new String[6];
   private static byte[][] _b_164980 = new byte[6][];

   public VaultHook() {
      RegisteredServiceProvider var1 = Bukkit.getServer().getServicesManager().getRegistration(Economy.class);
      if (var1 == null) {
         this.econ = null;
      } else {
         this.econ = (Economy)var1.getProvider();
      }
   }

   public boolean isAvailable() {
      return this._native_api_13();
   }

   public double getBalance(UUID var1) {
      return this._native_api_14(var1);
   }

   public void withdrawPlayer(UUID var1, double var2) {
      this._native_api_15(var1, var2);
   }

   public void depositPlayer(UUID var1, double var2) {
      this._native_api_16(var1, var2);
   }

   public double getBalance(OfflinePlayer var1) {
      return this._native_api_17(var1);
   }

   public void withdrawPlayer(OfflinePlayer var1, double var2) {
      this._native_api_18(var1, var2);
   }

   public void depositPlayer(OfflinePlayer var1, double var2) {
      this._native_api_19(var1, var2);
   }

   public static VaultHook get() {
      return _native_api_20();
   }

   static {
      _str_chunk_0();
      _sec_16c3f7();
   }

   private static void _sec_16c3f7() {
   }

   private static VaultHook _f_5bf488() {
      return INSTANCE;
   }

   private static String _str_a4cb64(int var0, int var1) {
      String var2 = _c_ed6892[var0];
      switch (var2 != null ? 1972592975 : -117892646) {
         case -117892646:
            byte[] var3 = _b_164980[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -89,
               -33,
               -91,
               -5,
               -121,
               -68,
               -35,
               -31,
               116,
               -97,
               -77,
               8,
               -108,
               -107,
               46,
               18,
               -71,
               77,
               -6,
               -120,
               -127,
               35,
               53,
               -40,
               -127,
               0,
               49,
               125,
               5,
               61,
               -109,
               -2
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -120475639 : 299247213) {
                  case -120475639:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (1236560942) {
                        case 1236560942:
                           continue;
                        default:
                           throw null;
                     }
                  case 299247213:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_ed6892[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         case 1972592975:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_164980[0] = new byte[]{120, -20, 94, -23, 27, -102, 45, -1, -28, -9, 69, 27, 17, -73};
      _b_164980[1] = new byte[]{42, 74, 125, 123, 18, 45, 81, 97, -7, 31, 122, -122, 5, 8, -10, -126, 122, -33, 55, 8, 14, -94, -21, 84};
      _b_164980[2] = new byte[]{61, 44, 34, -59, 94, 93, 76, -35, -77};
      _b_164980[3] = new byte[]{-57, 86, -4, 51, -88, 56, -121};
      _b_164980[4] = new byte[]{93, 94, -128, -107, 105};
      _b_164980[5] = new byte[]{-119, -94, 94, -13, -87, -64};
   }

   private boolean _native_api_13() {
      switch ((1816 * 1817 & 1) != 0 ? 116477161 : -302585235) {
         case -302585235:
            return ((switch (this.econ != null ? -922499187 : 1898047487) {
               case -922499187 -> {
                  yield 1838893440 ^ 1838893441;
                  switch (2005392418) {
                     case 2005392418:
                     default:
                        throw null;
                  }
               }
               case 1898047487 -> -483857755 ^ -483857755;
               default -> throw null;
            }) != 0);
         case 116477161:
            throw null;
         default:
            throw null;
      }
   }

   private double _native_api_14(UUID var1) {
      switch ((9527 * 9528 & 1) != 0 ? 1020349782 : -1330765374) {
         case -1330765374:
            return _jvm_bridge_21(this, Bukkit.getOfflinePlayer(var1));
         case 1020349782:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_15(UUID var1, double var2) {
      switch ((3489 * 3490 & 1) != 0 ? 1271189884 : 1541160754) {
         case 1271189884:
            throw null;
         case 1541160754:
            _jvm_bridge_22(this, Bukkit.getOfflinePlayer(var1), var2);
            return;
         default:
            throw null;
      }
   }

   private void _native_api_16(UUID var1, double var2) {
      switch ((235 * 236 & 1) != 0 ? 723731197 : 1056501246) {
         case 723731197:
            throw null;
         case 1056501246:
            _jvm_bridge_23(this, Bukkit.getOfflinePlayer(var1), var2);
            return;
         default:
            throw null;
      }
   }

   private double _native_api_17(OfflinePlayer var1) {
      switch ((7045 * 7046 & 1) != 0 ? 1356998613 : 431682241) {
         case 431682241:
            Objects.requireNonNull(
               this.econ,
               new String(
                  new char[]{
                     (char)('\uddba' ^ '\uddff'),
                     (char)(29064 ^ 29163),
                     (char)('희' ^ '휃'),
                     (char)(5039 ^ 5057),
                     (char)('걢' ^ '갍'),
                     (char)(25556 ^ 25529),
                     (char)('驨' ^ '騑'),
                     (char)('\ue5c2' ^ '\ue5e2'),
                     (char)(12230 ^ 12200),
                     (char)(26272 ^ 26319),
                     (char)('顾' ^ '頊'),
                     (char)('\uecaa' ^ '\uec8a'),
                     (char)('햶' ^ '헒'),
                     (char)('\ue18d' ^ '\ue1e8'),
                     (char)('董' ^ '萅'),
                     (char)(13935 ^ 13830),
                     (char)(21781 ^ 21883),
                     (char)('쏮' ^ '쎋'),
                     (char)('葓' ^ '萷')
                  }
               )
            );
            return this.econ.getBalance(var1);
         case 1356998613:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_18(OfflinePlayer var1, double var2) {
      switch ((86 * 87 & 1) != 0 ? -1604036546 : 587608730) {
         case -1604036546:
            throw null;
         case 587608730:
            Objects.requireNonNull(
               this.econ,
               new String(
                  new char[]{
                     (char)('뇖' ^ '놓'),
                     (char)('봊' ^ '뵩'),
                     (char)('쥁' ^ '줮'),
                     (char)(29214 ^ 29296),
                     (char)('듒' ^ '뒽'),
                     (char)('跰' ^ '趝'),
                     (char)('襸' ^ '褁'),
                     (char)('虋' ^ '虫'),
                     (char)('跭' ^ '趃'),
                     (char)('脧' ^ '腈'),
                     (char)(17530 ^ 17422),
                     (char)(22716 ^ 22684),
                     (char)('뮋' ^ '믯'),
                     (char)(27080 ^ 27053),
                     (char)('펋' ^ '폭'),
                     (char)('맓' ^ '릺'),
                     (char)(17942 ^ 18040),
                     (char)(20802 ^ 20775),
                     (char)('ꚛ' ^ '\ua6ff')
                  }
               )
            );
            this.econ.withdrawPlayer(var1, var2);
            return;
         default:
            throw null;
      }
   }

   private void _native_api_19(OfflinePlayer var1, double var2) {
      switch ((3274 * 3275 & 1) != 0 ? 764156990 : -507044405) {
         case -507044405:
            Objects.requireNonNull(
               this.econ,
               new String(
                  new char[]{
                     (char)('쇨' ^ '솭'),
                     (char)('髅' ^ '骦'),
                     (char)(31649 ^ 31694),
                     (char)('캄' ^ '컪'),
                     (char)(22436 ^ 22475),
                     (char)(11062 ^ 11099),
                     (char)('鵲' ^ '鴋'),
                     (char)('\ua7ee' ^ '\ua7ce'),
                     (char)('\ud8bb' ^ '\ud8d5'),
                     (char)('\ue579' ^ '\ue516'),
                     (char)('\ueeb1' ^ '\ueec5'),
                     (char)(17596 ^ 17564),
                     (char)(27481 ^ 27453),
                     (char)(5832 ^ 5805),
                     (char)('뭪' ^ '묌'),
                     (char)(11404 ^ 11493),
                     (char)(6155 ^ 6245),
                     (char)('몄' ^ '뫡'),
                     (char)(8128 ^ 8100)
                  }
               )
            );
            this.econ.depositPlayer(var1, var2);
            return;
         case 764156990:
            throw null;
         default:
            throw null;
      }
   }

   private static VaultHook _native_api_20() {
      switch ((3848 * 3849 & 1) != 0 ? -181493361 : 1238878441) {
         case -181493361:
            throw null;
         case 1238878441:
            return _jvm_bridge_24();
         default:
            throw null;
      }
   }

   private static double _jvm_bridge_21(VaultHook var0, OfflinePlayer var1) {
      return var0.getBalance(var1);
   }

   private static void _jvm_bridge_22(VaultHook var0, OfflinePlayer var1, double var2) {
      var0.withdrawPlayer(var1, var2);
   }

   private static void _jvm_bridge_23(VaultHook var0, OfflinePlayer var1, double var2) {
      var0.depositPlayer(var1, var2);
   }

   private static VaultHook _jvm_bridge_24() {
      return _f_5bf488();
   }
}
