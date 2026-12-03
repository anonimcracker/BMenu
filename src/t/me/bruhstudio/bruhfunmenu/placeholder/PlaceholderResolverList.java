package t.me.bruhstudio.bruhfunmenu.placeholder;

import dev.by1337.plc.PlaceholderResolver;
import dev.by1337.plc.PlaceholderSyntax;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.Nullable;
import t.me.bruhstudio.bruhfunmenu.menu.Menu;

public class PlaceholderResolverList implements PlaceholderResolver<Menu> {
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
   private final List<PlaceholderResolver<Menu>> resolvers = new ArrayList<>();
   private static String[] _c_112935;
   private static byte[][] _b_3c14fb;

   public void addResolver(PlaceholderResolver<Menu> var1) {
      this._native_api_10(var1);
   }

   public boolean has(String var1, PlaceholderSyntax var2) {
      return this._native_api_11(var1, var2);
   }

   @Nullable
   public String resolve(String var1, String var2, @Nullable Menu var3, PlaceholderSyntax var4) {
      return this._native_api_12(var1, var2, var3, var4);
   }

   private static void _sec_fb1104() {
   }

   static {
      _native_clinit_14();
   }

   private static String _str_820b61(int var0, int var1) {
      String var2 = _c_112935[var0];
      switch (var2 != null ? -889758448 : 602447397) {
         case -889758448:
            return var2;
         case 602447397:
            byte[] var3 = _b_3c14fb[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               75,
               -104,
               88,
               41,
               101,
               0,
               53,
               -25,
               118,
               -50,
               119,
               -17,
               68,
               105,
               -18,
               -73,
               -10,
               70,
               -86,
               -70,
               -24,
               -81,
               99,
               -34,
               0,
               -54,
               77,
               -109,
               16,
               -3,
               116,
               -36
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -891581277 : -543801791) {
                  case -891581277:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-1275365835) {
                        case -1275365835:
                           continue;
                        default:
                           throw null;
                     }
                  case -543801791:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_112935[var0] = var7;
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
      _b_3c14fb[0] = new byte[]{-128, -47, 71, 54, -19, 92, 33, -12, -14, -36, 101, -15, -43, 49};
      _b_3c14fb[1] = new byte[]{-105, -101, 99, -92, -95, 7, 90, 106, -86, -40, 93, 108, -124, 98, -43, 42, 100, 66, -124, 55, 54, -72, 94, 95};
      _b_3c14fb[2] = new byte[]{-116, 93, 61, 26, -31, -41, 70, -42, -20};
      _b_3c14fb[3] = new byte[]{-34, -7, -29, -20, -65, 108, -115};
      _b_3c14fb[4] = new byte[]{0, -99, -99, 74, 58};
      _b_3c14fb[5] = new byte[]{89, 20, 65, 44, 119, -115};
   }

   private void _native_api_10(PlaceholderResolver<Menu> var1) {
      switch ((8394 * 8395 & 1) != 0 ? -1677350011 : 669172937) {
         case -1677350011:
            throw null;
         case 669172937:
            this.resolvers.add(var1);
            return;
         default:
            throw null;
      }
   }

   private boolean _native_api_11(String var1, PlaceholderSyntax var2) {
      switch ((9436 * 9437 & 1) != 0 ? -1723624966 : 394446518) {
         case -1723624966:
            throw null;
         case 394446518:
            Iterator var3 = this.resolvers.iterator();

            while (true) {
               switch (var3.hasNext() ? 1602308097 : -1126730364) {
                  case -1126730364:
                     return (((261364934 ^ -261364934) + ((261364934 & -261364934) << 1)) != 0);
                  case 1602308097:
                     PlaceholderResolver var4 = (PlaceholderResolver)var3.next();
                     switch (var4.has(var1, var2) ? 1395690259 : 1849338942) {
                        case 1395690259:
                           return (((77170508 ^ -77170507) + ((77170508 & -77170507) << 1)) != 0);
                        case 1849338942:
                           switch (1162957842) {
                              case 1162957842:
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

   private String _native_api_12(String var1, String var2, Menu var3, PlaceholderSyntax var4) {
      switch ((57 * 58 & 1) != 0 ? 483084787 : 1355005320) {
         case 483084787:
            throw null;
         case 1355005320:
            Iterator var5 = this.resolvers.iterator();

            while (true) {
               switch (var5.hasNext() ? -1513168020 : 1137095181) {
                  case -1513168020:
                     PlaceholderResolver var6 = (PlaceholderResolver)var5.next();
                     String var7 = var6.resolve(var1, var2, var3, var4);
                     switch (var7 != null ? -1549055392 : 1897401136) {
                        case -1549055392:
                           return var7;
                        case 1897401136:
                           switch (1458695119) {
                              case 1458695119:
                                 continue;
                              default:
                                 throw null;
                           }
                        default:
                           throw null;
                     }
                  case 1137095181:
                     return null;
                  default:
                     throw null;
               }
            }
         default:
            throw null;
      }
   }

   private String _native_api_13(String var1, String var2, Object var3, PlaceholderSyntax var4) {
      switch ((1242 * 1243 & 1) != 0 ? -984284347 : 602237270) {
         case -984284347:
            throw null;
         case 602237270:
            return _jvm_bridge_15(this, var1, var2, (Menu)var3, var4);
         default:
            throw null;
      }
   }

   private static void _native_clinit_14() {
      _c_112935 = new String[6];
      _b_3c14fb = new byte[6][];
      _str_chunk_0();
      _sec_fb1104();
   }

   private static String _jvm_bridge_15(PlaceholderResolverList var0, String var1, String var2, Menu var3, PlaceholderSyntax var4) {
      return var0.resolve(var1, var2, var3, var4);
   }
}
