package t.me.bruhstudio.bruhfunmenu.io;

import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.FileSystems;
import java.nio.file.Path;
import java.nio.file.StandardWatchEventKinds;
import java.nio.file.WatchEvent;
import java.nio.file.WatchKey;
import java.nio.file.WatchService;
import java.nio.file.WatchEvent.Kind;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.Consumer;

public class FileWatcher implements Closeable {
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
   private final File configPath;
   private final ExecutorService executor = Executors.newSingleThreadExecutor();
   private final Consumer<Path> onChange;
   private long lastUpdate = 0L;
   private static String[] _c_276e3b;
   private static byte[][] _b_e5ecea;

   public FileWatcher(File var1, Consumer<Path> var2) {
      this.configPath = var1;
      this.onChange = var2;
   }

   public void startWatching() {
      this._native_api_13();
   }

   private void registerListener(File var1, WatchService var2) throws IOException {
      this._native_api_14(var1, var2);
   }

   public void stopWatching() {
      this._native_api_15();
   }

   @Override
   public void close() {
      this._native_api_16();
   }

   private static Runnable _lambda_bridge_6(FileWatcher var0) {
      return _jvm_bridge_18(var0);
   }

   private static void _sec_330cb2() {
   }

   static {
      _native_clinit_19();
   }

   private static String _str_cc8433(int var0, int var1) {
      String var2 = _c_276e3b[var0];
      switch (var2 != null ? -1835761765 : 2019467167) {
         case -1835761765:
            return var2;
         case 2019467167:
            byte[] var3 = _b_e5ecea[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               68,
               -119,
               100,
               93,
               -36,
               -48,
               113,
               122,
               -60,
               -78,
               52,
               118,
               -61,
               48,
               85,
               -116,
               -97,
               -36,
               -28,
               84,
               -34,
               27,
               25,
               -46,
               79,
               -73,
               58,
               82,
               125,
               83,
               76,
               -52
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 651056200 : 1924371940) {
                  case 651056200:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (82821384) {
                        case 82821384:
                           continue;
                        default:
                           throw null;
                     }
                  case 1924371940:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_276e3b[var0] = var7;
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
      _b_e5ecea[0] = new byte[]{90, -123, -33, 28, -127, -55, -63, 55, -107, -27, -126, 54, -121, 45};
      _b_e5ecea[1] = new byte[]{-65, 105, -3, -114, 63, 52, -68, -87, 63, 71, -68, -85, 36, -40, -52, 79, 42, 59, 104, -121, 39, -17, -122, 13};
      _b_e5ecea[2] = new byte[]{-100, -88, -96, 48, 71, -29, -93, 21, 65};
      _b_e5ecea[3] = new byte[]{108, 116, 126, -58, -69, 32, 104};
      _b_e5ecea[4] = new byte[]{91, -58, 0, 96, -41};
      _b_e5ecea[5] = new byte[]{104, 95, -33, 6, -16, 7};
   }

   private void _native_api_13() {
      switch ((7439 * 7440 & 1) != 0 ? 17812933 : 1274769843) {
         case 17812933:
            throw null;
         case 1274769843:
            this.executor.submit(_jvm_bridge_20(this));
            return;
         default:
            throw null;
      }
   }

   private void _native_api_14(File var1, WatchService var2) {
      switch ((2758 * 2759 & 1) != 0 ? -1743267587 : -841470811) {
         case -1743267587:
            throw null;
         case -841470811:
            Path var10000 = var1.toPath();
            Kind[] var10002 = new Kind[(57996802 ^ -57996801) + ((57996802 & -57996801) << 1)];
            var10002[314242628 ^ 314242628] = StandardWatchEventKinds.ENTRY_MODIFY;
            var10000.register(var2, var10002);
            File[] var3 = var1.listFiles();
            int var4 = var3.length;
            int var5 = (169899687 ^ -169899687) + ((169899687 & -169899687) << 1);

            while (true) {
               switch (var5 < var4 ? 185779514 : -696259163) {
                  case -696259163:
                     return;
                  case 185779514:
                     File var6 = var3[var5];
                     switch (var6.isDirectory() ? 430549784 : 1767956143) {
                        case 430549784:
                           _jvm_bridge_21(this, var6, var2);
                        case 1767956143:
                           break;
                        default:
                           throw null;
                     }

                     var5++;
                     switch (308987305) {
                        case 308987305:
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

   private void _native_api_15() {
      switch ((3503 * 3504 & 1) != 0 ? -152901817 : -445999744) {
         case -445999744:
            this.executor.shutdownNow();
            return;
         case -152901817:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_16() {
      switch ((3629 * 3630 & 1) != 0 ? 1576369520 : 157587201) {
         case 157587201:
            _jvm_bridge_22(this);
            return;
         case 1576369520:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_17() {
      if ((4333 * 4334 & 1) != 0) {
         throw null;
      } else {
         try (WatchService var1 = FileSystems.getDefault().newWatchService()) {
            _jvm_bridge_23(this, this.configPath, var1);

            while (!Thread.currentThread().isInterrupted()) {
               WatchKey var2 = var1.take();

               for (WatchEvent var4 : var2.pollEvents()) {
                  if (var4.kind() == StandardWatchEventKinds.ENTRY_MODIFY) {
                     Path var5 = (Path)var4.context();
                     if (System.currentTimeMillis() - this.lastUpdate > (1312078413707379917L ^ 1312078413707379803L)) {
                        this.onChange.accept(var5);
                     }

                     this.lastUpdate = System.currentTimeMillis();
                  }
               }

               var2.reset();
            }
         } catch (InterruptedException | IOException var8) {
            Thread.currentThread().interrupt();
         }
      }
   }

   private static Runnable _jvm_bridge_18(FileWatcher var0) {
      return () -> this._native_api_17();
   }

   private static void _native_clinit_19() {
      _c_276e3b = new String[6];
      _b_e5ecea = new byte[6][];
      _str_chunk_0();
      _sec_330cb2();
   }

   private static Runnable _jvm_bridge_20(FileWatcher var0) {
      return _lambda_bridge_6(var0);
   }

   private static void _jvm_bridge_21(FileWatcher var0, File var1, WatchService var2) {
      var0.registerListener(var1, var2);
   }

   private static void _jvm_bridge_22(FileWatcher var0) {
      var0.stopWatching();
   }

   private static void _jvm_bridge_23(FileWatcher var0, File var1, WatchService var2) {
      var0.registerListener(var1, var2);
   }
}
