package t.me.bruhstudio.bruhfunmenu.util.math;

import dev.by1337.plc.PlaceholderResolver;
import dev.by1337.plc.PlaceholderSyntax;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class FastExpressionParser {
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
   private static String[] _c_e1382c = new String[8];
   private static byte[][] _b_f9b07b = new byte[8][];
   static {
      _str_chunk_0();
      _sec_e41a9a();
   }
   private static final Logger log = LoggerFactory.getLogger(_str_1552f5(1, -25886029));
   public static final PlaceholderResolver<Void> PLACEHOLDER = new PlaceholderResolver<Void>() {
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
      private static String[] _c_bfee16;
      private static byte[][] _b_3649f7;

      public boolean has(String var1, PlaceholderSyntax var2) {
         return this._native_api_9(var1, var2);
      }

      @Nullable
      public String resolve(String var1, String var2, @Nullable Void var3, PlaceholderSyntax var4) {
         return this._native_api_10(var1, var2, var3, var4);
      }

      private static void _sec_60cc01() {
      }

      static {
         _native_clinit_12();
      }

      private static String _str_d6c9f2(int var0, int var1) {
         String var2 = _c_bfee16[var0];
         switch (var2 != null ? -2081740731 : -2079447995) {
            case -2081740731:
               return var2;
            case -2079447995:
               byte[] var3 = _b_3649f7[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  39,
                  -77,
                  9,
                  -22,
                  -1,
                  93,
                  113,
                  -9,
                  -87,
                  -89,
                  -92,
                  1,
                  -86,
                  70,
                  -94,
                  -104,
                  26,
                  -28,
                  46,
                  60,
                  9,
                  -34,
                  -37,
                  120,
                  -117,
                  126,
                  40,
                  -24,
                  -77,
                  93,
                  -39,
                  -118
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? -945104191 : 139496836) {
                     case -945104191:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (5469738) {
                           case 5469738:
                              continue;
                           default:
                              throw null;
                        }
                     case 139496836:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_bfee16[var0] = var7;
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
         _b_3649f7[0] = new byte[]{2, 47, 92, -40, -103, -44, 47, -55, -61, 96, -4, 50, -43, -53};
         _b_3649f7[1] = new byte[]{17, 76, 120, 74, -47, -90, 84, 87, -97, 77, -60, -81, -128, -79, -45, 40, 98, 28, 74, -100, 61, 53, -84, -44};
         _b_3649f7[2] = new byte[]{4, -64, 38, -12, -97, 60, 72, -21, -41};
         _b_3649f7[3] = new byte[]{-47, 49, -7, 2, 70, -46, -126};
         _b_3649f7[4] = new byte[]{-105, -79, -102, -92, 91};
         _b_3649f7[5] = new byte[]{78, -17, 85, -62, -106, 0};
      }

      private boolean _native_api_9(String var1, PlaceholderSyntax var2) {
         switch ((7685 * 7686 & 1) != 0 ? -1483992160 : 74546008) {
            case -1483992160:
               throw null;
            case 74546008:
               return var1.equals(new String(new char[]{(char)('鼁' ^ '齬'), (char)(4965 ^ 4868), (char)(7277 ^ 7193), (char)('쭱' ^ '쬙')}));
            default:
               throw null;
         }
      }

      private String _native_api_10(String var1, String var2, Void var3, PlaceholderSyntax var4) {
         if ((7878 * 7879 & 1) != 0) {
            throw null;
         } else if (var4 != PlaceholderSyntax.BRACKET) {
            return null;
         } else {
            try {
               return String.valueOf(_jvm_bridge_13(var2));
            } catch (FastExpressionParser.MathFormatException var6) {
               FastExpressionParser.log.error(_jvm_bridge_14(var6), var6);
               return null;
            }
         }
      }

      private String _native_api_11(String var1, String var2, Object var3, PlaceholderSyntax var4) {
         switch ((2672 * 2673 & 1) != 0 ? 1947755947 : -1575677687) {
            case -1575677687:
               return _jvm_bridge_15(this, var1, var2, (Void)var3, var4);
            case 1947755947:
               throw null;
            default:
               throw null;
         }
      }

      private static void _native_clinit_12() {
         _c_bfee16 = new String[6];
         _b_3649f7 = new byte[6][];
         _str_chunk_0();
         _sec_60cc01();
      }

      private static double _jvm_bridge_13(String var0) {
         return FastExpressionParser.parse(var0);
      }

      private static String _jvm_bridge_14(FastExpressionParser.MathFormatException var0) {
         return var0.getMessage();
      }

      private static String _jvm_bridge_15(PlaceholderResolver var0, String var1, String var2, Void var3, PlaceholderSyntax var4) {
         return var0.resolve(var1, var2, var3, var4);
      }
   };
   private static final double TRUE = 1.0;
   private static final double FALSE = 0.0;
   private static final double[] POW10 = new double[]{
      1.0, 10.0, 100.0, 1000.0, 10000.0, 100000.0, 1000000.0, 1.0E7, 1.0E8, 1.0E9, 1.0E10, 1.0E11, 1.0E12, 1.0E13, 1.0E14, 1.0E15, 1.0E16, 1.0E17, 1.0E18
   };
   private static final FastExpressionParser.Function RND = new FastExpressionParser.Function() {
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
      private final Random random = new Random();
      private static String[] _c_c420a1;
      private static byte[][] _b_275b5a;

      @Override
      public double run(FastExpressionParser.ExpReader var1) {
         return this._native_api_8(var1);
      }

      @Override
      public double run(double var1, FastExpressionParser.ExpReader var3) {
         return this._native_api_9(var1, var3);
      }

      @Override
      public double run(double var1, double var3, FastExpressionParser.ExpReader var5) {
         return this._native_api_10(var1, var3, var5);
      }

      private static void _sec_53ff11() {
      }

      static {
         _native_clinit_11();
      }

      private static String _str_f84c0e(int var0, int var1) {
         String var2 = _c_c420a1[var0];
         switch (var2 != null ? -1486689428 : -1248196934) {
            case -1486689428:
               return var2;
            case -1248196934:
               byte[] var3 = _b_275b5a[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  69,
                  -104,
                  84,
                  -94,
                  73,
                  -105,
                  64,
                  8,
                  127,
                  -40,
                  -93,
                  110,
                  57,
                  -60,
                  27,
                  104,
                  56,
                  -51,
                  16,
                  103,
                  94,
                  -88,
                  64,
                  91,
                  -74,
                  77,
                  91,
                  68,
                  -73,
                  48,
                  -91,
                  -27
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? 135401978 : -749585961) {
                     case -749585961:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_c420a1[var0] = var7;
                        return var7;
                     case 135401978:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (-2015825310) {
                           case -2015825310:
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
         _b_275b5a[0] = new byte[]{-62, 88, -94, -119, -115, 66, -67, 47, -73, 67, 88, 68, -28, 21};
         _b_275b5a[1] = new byte[]{-102, 58, -121, 27, -114, 49, -57, -79, -96, 111, 97, -39, -6, 110, -56, -63, -87, 104, -42, -34, -125, 30, -107, -18};
         _b_275b5a[2] = new byte[]{38, 73, -39, -91, 105, 84, -37, 13, 65};
         _b_275b5a[3] = new byte[]{77, -20, 8, 83, 14, -18, 31};
         _b_275b5a[4] = new byte[]{-70, 93, 123, -11, -94};
         _b_275b5a[5] = new byte[]{-31, 68, -91, -109, -19, 74};
      }

      private double _native_api_8(FastExpressionParser.ExpReader var1) {
         switch ((4260 * 4261 & 1) != 0 ? 1567837620 : 365797184) {
            case 365797184:
               return this.random.nextDouble();
            case 1567837620:
               throw null;
            default:
               throw null;
         }
      }

      private double _native_api_9(double var1, FastExpressionParser.ExpReader var3) {
         switch ((5989 * 5990 & 1) != 0 ? -38986448 : 642968929) {
            case -38986448:
               throw null;
            case 642968929:
               double var4 = this.random.nextDouble();
               switch ((var4 = var4 * var1) >= var1 ? 146605114 : 292099108) {
                  case 146605114:
                     var4 = Math.nextDown(var1);
                  case 292099108:
                     return var4;
                  default:
                     throw null;
               }
            default:
               throw null;
         }
      }

      private double _native_api_10(double var1, double var3, FastExpressionParser.ExpReader var5) {
         switch ((3242 * 3243 & 1) != 0 ? -1005140378 : -1717111910) {
            case -1717111910:
               return _jvm_bridge_12(this, Math.abs(var3 - var1), var5) + var1;
            case -1005140378:
               throw null;
            default:
               throw null;
         }
      }

      private static void _native_clinit_11() {
         _c_c420a1 = new String[6];
         _b_275b5a = new byte[6][];
         _str_chunk_0();
         _sec_53ff11();
      }

      private static double _jvm_bridge_12(FastExpressionParser.Function var0, double var1, FastExpressionParser.ExpReader var3) {
         return var0.run(var1, var3);
      }
   };
   private static final FastExpressionParser.Function IRND = new FastExpressionParser.Function() {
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
      private final Random random = new Random();
      private static String[] _c_97ba3b;
      private static byte[][] _b_36a630;

      @Override
      public double run(FastExpressionParser.ExpReader var1) {
         return this._native_api_6(var1);
      }

      @Override
      public double run(double var1, FastExpressionParser.ExpReader var3) {
         return this._native_api_7(var1, var3);
      }

      @Override
      public double run(double var1, double var3, FastExpressionParser.ExpReader var5) {
         return this._native_api_8(var1, var3, var5);
      }

      private static void _sec_db1b6e() {
      }

      static {
         _native_clinit_9();
      }

      private static String _str_875cc3(int var0, int var1) {
         String var2 = _c_97ba3b[var0];
         switch (var2 != null ? -341597131 : 978344475) {
            case -341597131:
               return var2;
            case 978344475:
               byte[] var3 = _b_36a630[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  23,
                  116,
                  79,
                  23,
                  -55,
                  121,
                  -37,
                  -7,
                  56,
                  -118,
                  -46,
                  3,
                  -10,
                  -77,
                  -81,
                  50,
                  -54,
                  17,
                  -37,
                  86,
                  98,
                  85,
                  103,
                  -78,
                  -48,
                  63,
                  113,
                  111,
                  -80,
                  -120,
                  123,
                  -42
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? -1184266588 : -1616041551) {
                     case -1616041551:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_97ba3b[var0] = var7;
                        return var7;
                     case -1184266588:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (-421367157) {
                           case -421367157:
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
         _b_36a630[0] = new byte[]{15, -51, -125, 32, -110, -43, 28, -62, 111, 104, 19, 53, -76, 27};
         _b_36a630[1] = new byte[]{-112, 6, -90, -78, 86, 15, 102, 92, -65, -19, 42, -88, 109, -55, 70, -121, 3, 100, 39, -13, -25, 51, -120, 27};
         _b_36a630[2] = new byte[]{19, -104, -8, 12, -114, -121, 122, -32, 97};
         _b_36a630[3] = new byte[]{-13, 42, 37, -6, 98, 42, -78};
         _b_36a630[4] = new byte[]{-25, -59, 90, 92, 45};
         _b_36a630[5] = new byte[]{42, 52, -124, 58, -12, 56};
      }

      private double _native_api_6(FastExpressionParser.ExpReader var1) {
         switch ((6139 * 6140 & 1) != 0 ? -783401032 : -614503883) {
            case -783401032:
               throw null;
            case -614503883:
               return (double)this.random.nextInt();
            default:
               throw null;
         }
      }

      private double _native_api_7(double var1, FastExpressionParser.ExpReader var3) {
         switch ((3790 * 3791 & 1) != 0 ? -1465926968 : 120032546) {
            case -1465926968:
               throw null;
            case 120032546:
               return (double)this.random.nextInt((int)var1);
            default:
               throw null;
         }
      }

      private double _native_api_8(double var1, double var3, FastExpressionParser.ExpReader var5) {
         switch ((3767 * 3768 & 1) != 0 ? 1959831043 : -1049726837) {
            case -1049726837:
               return (double)(this.random.nextInt((int)Math.abs(var3 - var1)) + (int)var1);
            case 1959831043:
               throw null;
            default:
               throw null;
         }
      }

      private static void _native_clinit_9() {
         _c_97ba3b = new String[6];
         _b_36a630 = new byte[6][];
         _str_chunk_0();
         _sec_db1b6e();
      }
   };
   private static final FastExpressionParser.Function CEIL = new FastExpressionParser.Function() {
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
      private static String[] _c_3111d7;
      private static byte[][] _b_2561ad;

      @Override
      public double run(double var1, FastExpressionParser.ExpReader var3) {
         return this._native_api_6(var1, var3);
      }

      private static void _sec_fc1025() {
      }

      static {
         _native_clinit_7();
      }

      private static String _str_99d997(int var0, int var1) {
         String var2 = _c_3111d7[var0];
         switch (var2 != null ? -1021024985 : -1496698491) {
            case -1496698491:
               byte[] var3 = _b_2561ad[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  -39, 85, -108, 93, -3, 23, -109, 87, 36, 26, 50, 105, 105, 36, 20, -80, -81, 19, -6, -34, 29, 120, 9, 96, 56, 69, -85, 4, 109, 3, 126, 122
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? 460724897 : 1966026386) {
                     case 460724897:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (-932457210) {
                           case -932457210:
                              continue;
                           default:
                              throw null;
                        }
                     case 1966026386:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_3111d7[var0] = var7;
                        return var7;
                     default:
                        throw null;
                  }
               }
            case -1021024985:
               return var2;
            default:
               throw null;
         }
      }

      private static void _str_chunk_0() {
         _b_2561ad[0] = new byte[]{47, 120, -72, 20, 72, 47, -76, 18, -99, 108, 19, 33, -59, 24};
         _b_2561ad[1] = new byte[]{-52, 49, -98, -122, -16, 119, -51, -116, 49, 107, 41, -68, 96, 72, 30, 123, -12, 112, -27, 5, 10, 8, 5, -73};
         _b_2561ad[2] = new byte[]{125, -71, -62, 56, 26, -23, -45, 48, -35};
         _b_2561ad[3] = new byte[]{-88, 25, 29, -50, -61, 86, 25};
         _b_2561ad[4] = new byte[]{-79, 44, 96, 104, -127};
         _b_2561ad[5] = new byte[]{66, -90, -128, 14, 102, -27};
      }

      private double _native_api_6(double var1, FastExpressionParser.ExpReader var3) {
         switch ((7458 * 7459 & 1) != 0 ? -1636871368 : -587486868) {
            case -1636871368:
               throw null;
            case -587486868:
               return Math.ceil(var1);
            default:
               throw null;
         }
      }

      private static void _native_clinit_7() {
         _c_3111d7 = new String[6];
         _b_2561ad = new byte[6][];
         _str_chunk_0();
         _sec_fc1025();
      }
   };
   private static final FastExpressionParser.Function ABS = new FastExpressionParser.Function() {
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
      private static String[] _c_75a210;
      private static byte[][] _b_243e45;

      @Override
      public double run(double var1, FastExpressionParser.ExpReader var3) {
         return this._native_api_6(var1, var3);
      }

      private static void _sec_a1ed1a() {
      }

      static {
         _native_clinit_7();
      }

      private static String _str_b470ee(int var0, int var1) {
         String var2 = _c_75a210[var0];
         switch (var2 != null ? -1385887606 : -1428549025) {
            case -1428549025:
               byte[] var3 = _b_243e45[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  -79,
                  87,
                  -103,
                  115,
                  26,
                  -119,
                  15,
                  -109,
                  -29,
                  -109,
                  75,
                  23,
                  -19,
                  103,
                  -34,
                  46,
                  9,
                  -10,
                  -117,
                  -64,
                  39,
                  -73,
                  -69,
                  -58,
                  69,
                  77,
                  109,
                  126,
                  110,
                  51,
                  40,
                  92
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? 30340933 : -797738429) {
                     case -797738429:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_75a210[var0] = var7;
                        return var7;
                     case 30340933:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (1334268802) {
                           case 1334268802:
                              continue;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               }
            case -1385887606:
               return var2;
            default:
               throw null;
         }
      }

      private static void _str_chunk_0() {
         _b_243e45[0] = new byte[]{-21, 77, -50, 79, 3, -122, 83, -93, -10, -46, 17, 42, -19, 108};
         _b_243e45[1] = new byte[]{47, 75, -12, -35, -100, -111, 54, 61, 125, -102, 55, -73, 111, 115, -77, -112, -39, -19, -13, 110, -69, -65, -48, 100};
         _b_243e45[2] = new byte[]{108, -49, -86, 99, -124, 3, 42, -127, 99};
         _b_243e45[3] = new byte[]{-46, 50, 119, -107, 54, -31, -30};
         _b_243e45[4] = new byte[]{58, -40, 8, 51, -123};
         _b_243e45[5] = new byte[]{-41, -106, -42, 85, 124, 73};
      }

      private double _native_api_6(double var1, FastExpressionParser.ExpReader var3) {
         switch ((5384 * 5385 & 1) != 0 ? 1727800648 : -1758052569) {
            case -1758052569:
               return Math.abs(var1);
            case 1727800648:
               throw null;
            default:
               throw null;
         }
      }

      private static void _native_clinit_7() {
         _c_75a210 = new String[6];
         _b_243e45 = new byte[6][];
         _str_chunk_0();
         _sec_a1ed1a();
      }
   };
   private static final FastExpressionParser.Function MAX = new FastExpressionParser.Function() {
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
      private static String[] _c_3d1969;
      private static byte[][] _b_8b75e3;

      @Override
      public double run(double var1, double var3, FastExpressionParser.ExpReader var5) {
         return this._native_api_6(var1, var3, var5);
      }

      private static void _sec_e2241a() {
      }

      static {
         _native_clinit_7();
      }

      private static String _str_44bb26(int var0, int var1) {
         String var2 = _c_3d1969[var0];
         switch (var2 != null ? -1626116969 : 33687973) {
            case -1626116969:
               return var2;
            case 33687973:
               byte[] var3 = _b_8b75e3[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  -35,
                  50,
                  14,
                  61,
                  38,
                  -109,
                  28,
                  119,
                  41,
                  46,
                  -111,
                  -114,
                  24,
                  77,
                  74,
                  -37,
                  90,
                  2,
                  110,
                  106,
                  -77,
                  -34,
                  83,
                  -35,
                  -90,
                  24,
                  2,
                  95,
                  16,
                  -45,
                  -109,
                  92
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? -1364698684 : -421264086) {
                     case -1364698684:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (-828020623) {
                           case -828020623:
                              continue;
                           default:
                              throw null;
                        }
                     case -421264086:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_3d1969[var0] = var7;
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
         _b_8b75e3[0] = new byte[]{19, 91, -33, 107, -85, -17, -58, 45, -88, 28, 77, -39, -116, 53};
         _b_8b75e3[1] = new byte[]{5, -84, -8, -7, -26, 9, -66, -77, -15, -91, 118, 68, -36, -37, -68, 15, -52, -101, -115, -82, 105, 84, -93, 21};
         _b_8b75e3[2] = new byte[]{90, 58, -96, 71, -30, -119, -92, 15, -13};
         _b_8b75e3[3] = new byte[]{-41, -94, 121, -79, 99, 14, 104};
         _b_8b75e3[4] = new byte[]{15, 19, 4, 23, -32};
         _b_8b75e3[5] = new byte[]{123, 113, -37, 113, -128, -47};
      }

      private double _native_api_6(double var1, double var3, FastExpressionParser.ExpReader var5) {
         switch ((5447 * 5448 & 1) != 0 ? 500116968 : 316992749) {
            case 316992749:
               return Math.max(var3, var1);
            case 500116968:
               throw null;
            default:
               throw null;
         }
      }

      private static void _native_clinit_7() {
         _c_3d1969 = new String[6];
         _b_8b75e3 = new byte[6][];
         _str_chunk_0();
         _sec_e2241a();
      }
   };
   private static final FastExpressionParser.Function MIN = new FastExpressionParser.Function() {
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
      private static String[] _c_134ab7;
      private static byte[][] _b_e417bf;

      @Override
      public double run(double var1, double var3, FastExpressionParser.ExpReader var5) {
         return this._native_api_6(var1, var3, var5);
      }

      private static void _sec_31d79() {
      }

      static {
         _native_clinit_7();
      }

      private static String _str_96b4ae(int var0, int var1) {
         String var2 = _c_134ab7[var0];
         switch (var2 != null ? 236512915 : -801088106) {
            case -801088106:
               byte[] var3 = _b_e417bf[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  108,
                  -64,
                  71,
                  70,
                  50,
                  104,
                  -5,
                  98,
                  -44,
                  59,
                  -65,
                  21,
                  -21,
                  102,
                  -113,
                  -43,
                  12,
                  54,
                  -126,
                  -69,
                  42,
                  -41,
                  -108,
                  -9,
                  -15,
                  -77,
                  11,
                  87,
                  -126,
                  -100,
                  -124,
                  29
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? -2065985636 : 256986710) {
                     case -2065985636:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (1931416118) {
                           case 1931416118:
                              continue;
                           default:
                              throw null;
                        }
                     case 256986710:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_134ab7[var0] = var7;
                        return var7;
                     default:
                        throw null;
                  }
               }
            case 236512915:
               return var2;
            default:
               throw null;
         }
      }

      private static void _str_chunk_0() {
         _b_e417bf[0] = new byte[]{-52, -103, -94, 77, -47, 36, 21, 101, 59, 57, 87, 31, 17, 46};
         _b_e417bf[1] = new byte[]{-28, -75, -124, -33, -94, 25, 108, -5, 92, 91, 109, -126, 127, 27, 76, 92, -54, 68, 84, 34, -96, -74, 81, 98};
         _b_e417bf[2] = new byte[]{40, 21, -38, 97, 53, -81, 112, 71, -51};
         _b_e417bf[3] = new byte[]{16, 117, 4, -105, 1, -48, -69};
         _b_e417bf[4] = new byte[]{77, 4, 120, 49, 7};
         _b_e417bf[5] = new byte[]{39, 50, -90, 87, 121, -101};
      }

      private double _native_api_6(double var1, double var3, FastExpressionParser.ExpReader var5) {
         switch ((3892 * 3893 & 1) != 0 ? 749916671 : -2076493393) {
            case -2076493393:
               return Math.min(var3, var1);
            case 749916671:
               throw null;
            default:
               throw null;
         }
      }

      private static void _native_clinit_7() {
         _c_134ab7 = new String[6];
         _b_e417bf = new byte[6][];
         _str_chunk_0();
         _sec_31d79();
      }
   };
   private static final FastExpressionParser.Function COS = new FastExpressionParser.Function() {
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
      private static String[] _c_12c687;
      private static byte[][] _b_721ecc;

      @Override
      public double run(double var1, FastExpressionParser.ExpReader var3) {
         return this._native_api_6(var1, var3);
      }

      private static void _sec_472fd1() {
      }

      static {
         _native_clinit_7();
      }

      private static String _str_1de526(int var0, int var1) {
         String var2 = _c_12c687[var0];
         switch (var2 != null ? 1607667693 : 1552024409) {
            case 1552024409:
               byte[] var3 = _b_721ecc[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  -124, 61, -39, -75, -80, -68, -11, -42, -33, 17, 24, 16, 97, 72, 0, -80, -8, 115, -74, 77, 11, 45, 40, 1, -56, 20, -108, -94, -25, 8, 58, 11
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? -1005330817 : 1704004513) {
                     case -1005330817:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (-992108529) {
                           case -992108529:
                              continue;
                           default:
                              throw null;
                        }
                     case 1704004513:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_12c687[var0] = var7;
                        return var7;
                     default:
                        throw null;
                  }
               }
            case 1607667693:
               return var2;
            default:
               throw null;
         }
      }

      private static void _str_chunk_0() {
         _b_721ecc[0] = new byte[]{-88, -120, -82, -71, -33, 28, -119, -42, -68, -1, 98, 29, 23, -20};
         _b_721ecc[1] = new byte[]{-94, 63, -123, 43, -114, -70, -3, 72, -7, 6, 85, -128, 91, 66, 92, 62, -112, 118, -1, -45, 47, 59, 114, -109};
         _b_721ecc[2] = new byte[]{35, -101, -43, -107, 84, 8, -17, -12, 37};
         _b_721ecc[3] = new byte[]{46, -42, 10, 99, 85, 90, 37};
         _b_721ecc[4] = new byte[]{-12, 50, 119, -59, -44};
         _b_721ecc[5] = new byte[]{93, 113, -85, -93, 105, -15};
      }

      private double _native_api_6(double var1, FastExpressionParser.ExpReader var3) {
         switch ((3151 * 3152 & 1) != 0 ? 859331901 : 1162461161) {
            case 859331901:
               throw null;
            case 1162461161:
               return Math.cos(var1);
            default:
               throw null;
         }
      }

      private static void _native_clinit_7() {
         _c_12c687 = new String[6];
         _b_721ecc = new byte[6][];
         _str_chunk_0();
         _sec_472fd1();
      }
   };
   private static final FastExpressionParser.Function SIN = new FastExpressionParser.Function() {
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
      private static String[] _c_ef3506;
      private static byte[][] _b_72a2f;

      @Override
      public double run(double var1, FastExpressionParser.ExpReader var3) {
         return this._native_api_6(var1, var3);
      }

      private static void _sec_66464e() {
      }

      static {
         _native_clinit_7();
      }

      private static String _str_5b1d3d(int var0, int var1) {
         String var2 = _c_ef3506[var0];
         switch (var2 != null ? 1286979161 : 509262085) {
            case 509262085:
               byte[] var3 = _b_72a2f[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  25, -97, 46, 12, 7, -62, -101, -33, 1, 66, -70, -48, -71, -49, 50, 86, 90, -26, 3, 3, 109, -76, 106, 7, 51, -92, 44, 83, -62, 44, 11, -10
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? -2059767192 : -675484241) {
                     case -2059767192:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (-98402405) {
                           case -98402405:
                              continue;
                           default:
                              throw null;
                        }
                     case -675484241:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_ef3506[var0] = var7;
                        return var7;
                     default:
                        throw null;
                  }
               }
            case 1286979161:
               return var2;
            default:
               throw null;
         }
      }

      private static void _str_chunk_0() {
         _b_72a2f[0] = new byte[]{-109, -111, 97, 65, -50, -39, -33, -98, -60, 23, -8, -100, 105, -48};
         _b_72a2f[1] = new byte[]{74, 78, 69, -45, 76, 23, -92, 0, 82, -122, -64, 1, -10, 22, 89, -103, 71, 48, 125, -36, 60, 113, 7, -44};
         _b_72a2f[2] = new byte[]{-39, -58, 27, 109, -124, -119, -72, -68, -100};
         _b_72a2f[3] = new byte[]{70, 81, -60, -101, 23, 1, 114};
         _b_72a2f[4] = new byte[]{60, -26, -69, 61, 54};
         _b_72a2f[5] = new byte[]{-101, 81, 103, 91, -123, 13};
      }

      private double _native_api_6(double var1, FastExpressionParser.ExpReader var3) {
         switch ((3793 * 3794 & 1) != 0 ? 1442053535 : -1050103049) {
            case -1050103049:
               return Math.sin(var1);
            case 1442053535:
               throw null;
            default:
               throw null;
         }
      }

      private static void _native_clinit_7() {
         _c_ef3506 = new String[6];
         _b_72a2f = new byte[6][];
         _str_chunk_0();
         _sec_66464e();
      }
   };
   private static final int RND_HASH = 113064;
   private static final int IRND_HASH = 3241119;
   private static final int CEIL_HASH = 3049733;
   private static final int ABS_HASH = 96370;
   private static final int MAX_HASH = 107876;
   private static final int MIN_HASH = 108114;
   private static final int COS_HASH = 98695;
   private static final int SIN_HASH = 113880;

   public static String replacePlaceholders(String var0) {
      return _native_api_27(var0);
   }

   public static double parse(String var0) throws FastExpressionParser.MathFormatException {
      return _native_api_28(var0);
   }

   private static double logical(FastExpressionParser.ExpReader var0) {
      return _native_api_29(var0);
   }

   private static double plusMinus(FastExpressionParser.ExpReader var0) {
      return _native_api_30(var0);
   }

   private static double multdiv(FastExpressionParser.ExpReader var0) {
      return _native_api_31(var0);
   }

   private static double factor(FastExpressionParser.ExpReader var0) {
      return _native_api_32(var0);
   }

   private static double readNumber(FastExpressionParser.ExpReader var0) throws FastExpressionParser.MathFormatException {
      return _native_api_33(var0);
   }

   private static int hash(String var0) {
      return _native_api_34(var0);
   }

   private static double readString(FastExpressionParser.ExpReader var0) throws FastExpressionParser.MathFormatException {
      return _native_api_35(var0);
   }

   private static void _sec_e41a9a() {
   }

   private static PlaceholderResolver _f_689fe1() {
      return PLACEHOLDER;
   }

   private static double[] _f_faad61() {
      return POW10;
   }

   private static double[] _f_56afe6() {
      return POW10;
   }

   private static FastExpressionParser.Function _f_f6d130() {
      return RND;
   }

   private static FastExpressionParser.Function _f_8285e9() {
      return IRND;
   }

   private static FastExpressionParser.Function _f_e68b91() {
      return CEIL;
   }

   private static FastExpressionParser.Function _f_9740a6() {
      return ABS;
   }

   private static FastExpressionParser.Function _f_7370a9() {
      return MAX;
   }

   private static FastExpressionParser.Function _f_70629c() {
      return MIN;
   }

   private static FastExpressionParser.Function _f_34c89b() {
      return COS;
   }

   private static FastExpressionParser.Function _f_a6df72() {
      return SIN;
   }

   private static String _str_1552f5(int var0, int var1) {
      String var2 = _c_e1382c[var0];
      switch (var2 != null ? -1899733838 : 527384687) {
         case -1899733838:
            return var2;
         case 527384687:
            byte[] var3 = _b_f9b07b[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -9, 87, -43, -44, 74, -107, 45, -81, -89, 20, 77, 99, 12, -74, 112, 81, 116, 117, 70, -56, 11, -49, 111, 56, 57, -121, -77, -27, 60, 15, -77, 69
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 1694871104 : 1233469484) {
                  case 1233469484:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_e1382c[var0] = var7;
                     return var7;
                  case 1694871104:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (1464204783) {
                        case 1464204783:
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
      _b_f9b07b[0] = new byte[]{98, -47, -15, -35, -49};
      _b_f9b07b[1] = new byte[]{6, 39, -43, 66, -65, -30, 54, 28, 113, 120, 77};
      _b_f9b07b[2] = new byte[]{-34, -39, -97, -19, 32, 14, 108, -102, -63, -63, 10, 91, 127, 41};
      _b_f9b07b[3] = new byte[]{-13, 14, 71, 7, 86, -56, -21, 124, -93, 88, -50, -66, 20, -25, -30, -110, 62, 43, -63, 27, 13, -126, -5, -25};
      _b_f9b07b[4] = new byte[]{-12, 107, 56, -71, 10, -69, -42, -64, -7};
      _b_f9b07b[5] = new byte[]{-111, 42, -26, -58, 99, -27, 29};
      _b_f9b07b[6] = new byte[]{49, -127, -71, 96, -104};
      _b_f9b07b[7] = new byte[]{48, 115, 105, -113, -115, -80};
   }

   private static String _native_api_27(String var0) {
      switch ((7066 * 7067 & 1) != 0 ? -272420256 : 1174344811) {
         case -272420256:
            throw null;
         case 1174344811:
            return _jvm_bridge_36().setPlaceholders(var0, null);
         default:
            throw null;
      }
   }

   private static double _native_api_28(String var0) {
      switch ((5186 * 5187 & 1) != 0 ? -1356678821 : 264272404) {
         case -1356678821:
            throw null;
         case 264272404:
            FastExpressionParser.ExpReader var1 = new FastExpressionParser.ExpReader(var0);
            double var2 = _jvm_bridge_37(var1);
            switch (_jvm_bridge_38(var1) != 0 ? 162163690 : -186415239) {
               case -186415239:
                  return var2;
               case 162163690:
                  throw _jvm_bridge_39(var1, new String(new char[]{(char)('솇' ^ '쇂'), (char)('褬' ^ '襣'), (char)(7310 ^ 7368)}));
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static double _native_api_29(FastExpressionParser.ExpReader var0) {
      double var1 = switch ((2138 * 2139 & 1) != 0 ? -154476021 : 764403115) {
         case -154476021 -> throw null;
         case 764403115 -> _jvm_bridge_40(var0);
         default -> throw null;
      };

      while (true) {
         switch (_jvm_bridge_41(var0)) {
            case '\u0000':
               return var1;
            case ' ':
               switch (1912685668) {
                  case 1912685668:
                     continue;
                  default:
                     throw null;
               }
            case '!':
               switch (_jvm_bridge_51(var0) == -111994801 + 111994862 ? -965322442 : -1988378261) {
                  case -1988378261:
                     throw _jvm_bridge_53(var0, (char)((23044448 ^ -23044387) + ((23044448 & -23044387) << 1)));
                  case -965322442:
                     double var12 = switch (var1 != _jvm_bridge_52(var0) ? -1794230680 : 1070104078) {
                        case -1794230680 -> {
                           yield 1.0;
                        }
                        case 1070104078 -> 0.0;
                        default -> throw null;
                     };

                     var1 = var12;
                     switch (726787342) {
                        case 726787342:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            case '&':
               switch (_jvm_bridge_45(var0) == (-1412009557 ^ -1412009587) ? 1285944310 : 1330910900) {
                  case 1285944310:
                     double var5 = _jvm_bridge_46(var0);

                     double var11 = (var5 == 1.0 && var1 == 1.0) ? (double)4607182418800017408L : 0.0;

                     var1 = var11;
                     switch (1502184522) {
                        case 1502184522:
                           continue;
                        default:
                           throw null;
                     }
                  case 1330910900:
                     throw _jvm_bridge_47(var0, (char)((243394502 ^ -243394464) + ((243394502 & -243394464) << 1)));
                  default:
                     throw null;
               }
            case '<':
               switch (_jvm_bridge_54(var0) == -82063324 + 82063385 ? 2034075608 : 846485332) {
                  case 846485332:
                     _jvm_bridge_56(var0);

                     double var10 = switch (var1 < _jvm_bridge_57(var0) ? 1461572326 : -1704966421) {
                        case -1704966421 -> 0.0;
                        case 1461572326 -> {
                           yield 1.0;
                        }
                        default -> throw null;
                     };

                     var1 = var10;
                     switch (1249147880) {
                        case 1249147880:
                           continue;
                        default:
                           throw null;
                     }
                  case 2034075608:
                     double var9 = switch (var1 <= _jvm_bridge_55(var0) ? -62751756 : 988324397) {
                        case -62751756 -> {
                           yield 1.0;
                        }
                        case 988324397 -> 0.0;
                        default -> throw null;
                     };

                     var1 = var9;
                     switch (-651854767) {
                        case -651854767:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            case '=':
               switch (_jvm_bridge_42(var0) == (-180294673 ^ -180294702) ? 1420456332 : 1194706720) {
                  case 1194706720:
                     throw _jvm_bridge_44(var0, (char)((203531722 ^ -203531661) + ((203531722 & -203531661) << 1)));
                  case 1420456332:
                     double var8 = switch (var1 == _jvm_bridge_43(var0) ? 107946254 : -713101991) {
                        case -713101991 -> 0.0;
                        case 107946254 -> {
                           yield 1.0;
                        }
                        default -> throw null;
                     };

                     var1 = var8;
                     switch (-122097230) {
                        case -122097230:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            case '>':
               switch (_jvm_bridge_58(var0) == -153018830 + 153018891 ? -2069643717 : -2101186755) {
                  case -2101186755:
                     _jvm_bridge_60(var0);

                     double var7 = switch (var1 > _jvm_bridge_61(var0) ? 782282411 : -661792218) {
                        case -661792218 -> 0.0;
                        case 782282411 -> {
                           yield 1.0;
                        }
                        default -> throw null;
                     };

                     var1 = var7;
                     switch (596476889) {
                        case 596476889:
                           continue;
                        default:
                           throw null;
                     }
                  case -2069643717:
                     double var6 = switch (var1 >= _jvm_bridge_59(var0) ? 892763136 : 1820981276) {
                        case 892763136 -> {
                           yield 1.0;
                        }
                        case 1820981276 -> 0.0;
                        default -> throw null;
                     };

                     var1 = var6;
                     switch (-429031487) {
                        case -429031487:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            case '|':
               switch (_jvm_bridge_48(var0) == -190081989 + 190082113 ? -1569372240 : 536553353) {
                  case -1569372240:
                     double var3 = _jvm_bridge_49(var0);

                     var1 = (var3 == 1.0 || var1 == 1.0) ? 1.0 : 0.0;
                     switch (1590055465) {
                        case 1590055465:
                           continue;
                        default:
                           throw null;
                     }
                  case 536553353:
                     throw _jvm_bridge_50(var0, (char)(-1496089068 ^ -1496088984));
                  default:
                     throw null;
               }
            default:
               switch (1878412031) {
                  case 1878412031:
                     _jvm_bridge_62(var0);
                     return var1;
                  default:
                     throw null;
               }
         }
      }
   }

   private static double _native_api_30(FastExpressionParser.ExpReader var0) {
      double var1 = switch ((5504 * 5505 & 1) != 0 ? -1915832514 : -380404104) {
         case -1915832514 -> throw null;
         case -380404104 -> _jvm_bridge_63(var0);
         default -> throw null;
      };

      while (true) {
         switch (_jvm_bridge_64(var0)) {
            case '\u0000':
               return var1;
            case ' ':
               switch (-2062610307) {
                  case -2062610307:
                     continue;
                  default:
                     throw null;
               }
            case '+':
               var1 += _jvm_bridge_65(var0);
               switch (1454584629) {
                  case 1454584629:
                     continue;
                  default:
                     throw null;
               }
            case '-':
               var1 -= _jvm_bridge_66(var0);
               switch (1312837926) {
                  case 1312837926:
                     continue;
                  default:
                     throw null;
               }
            default:
               switch (-1374148076) {
                  case -1374148076:
                     _jvm_bridge_67(var0);
                     return var1;
                  default:
                     throw null;
               }
         }
      }
   }

   private static double _native_api_31(FastExpressionParser.ExpReader var0) {
      double var1 = switch ((2917 * 2918 & 1) != 0 ? -821557163 : -762792146) {
         case -821557163 -> throw null;
         case -762792146 -> _jvm_bridge_68(var0);
         default -> throw null;
      };

      while (true) {
         switch (_jvm_bridge_69(var0)) {
            case '\u0000':
               return var1;
            case ' ':
               switch (434786286) {
                  case 434786286:
                     continue;
                  default:
                     throw null;
               }
            case '%':
               var1 %= _jvm_bridge_72(var0);
               switch (520909150) {
                  case 520909150:
                     continue;
                  default:
                     throw null;
               }
            case '*':
               var1 *= _jvm_bridge_70(var0);
               switch (-1147065904) {
                  case -1147065904:
                     continue;
                  default:
                     throw null;
               }
            case '/':
               var1 /= _jvm_bridge_71(var0);
               switch (-614074905) {
                  case -614074905:
                     continue;
                  default:
                     throw null;
               }
            default:
               switch (-1563047510) {
                  case -1563047510:
                     _jvm_bridge_73(var0);
                     return var1;
                  default:
                     throw null;
               }
         }
      }
   }

   private static double _native_api_32(FastExpressionParser.ExpReader var0) {
      switch ((9127 * 9128 & 1) != 0 ? -1555709260 : -1779263692) {
         case -1779263692:
            char var1 = _jvm_bridge_74(var0);

            while (true) {
               switch (var1 == -60843146 + 60843178 ? 447883083 : 53157665) {
                  case 53157665:
                     switch (var1 == 0 ? 1874680186 : 2088107991) {
                        case 1874680186:
                           throw _jvm_bridge_76(
                              var0,
                              new String(
                                 new char[]{(char)('\udb70' ^ '\udb14'), (char)('锧' ^ '镎'), (char)(5284 ^ 5315), (char)(17928 ^ 18017), (char)(21247 ^ 21131)}
                              )
                           );
                        case 2088107991:
                           switch (var1 == (-1571006695 ^ -1571006668) ? 1316746797 : -1975858896) {
                              case -1975858896:
                                 switch (var1 == (-88605162 ^ -88605122) ? 1643269181 : 809843490) {
                                    case 809843490:
                                       switch (var1 == (792012676 ^ 792012709) ? -857221567 : -1018327417) {
                                          case -1018327417:
                                             _jvm_bridge_82(var0);
                                             switch (var1 >= (54177245 ^ -54177197) + ((54177245 & -54177197) << 1) ? -1451928756 : 1379838443) {
                                                case -1451928756:
                                                   switch (var1 <= (-252977413 ^ -252977470) ? -1010055802 : -1404040149) {
                                                      case -1404040149:
                                                         break;
                                                      case -1010055802:
                                                         return _jvm_bridge_83(var0);
                                                      default:
                                                         throw null;
                                                   }
                                                case 1379838443:
                                                   return _jvm_bridge_84(var0);
                                                default:
                                                   throw null;
                                             }
                                          case -857221567:
                                             double var4 = _jvm_bridge_81(var0);

                                             return switch (var4 == 1.0 ? 1910806866 : 1575035001) {
                                                case 1575035001 -> 1.0;
                                                case 1910806866 -> {
                                                   yield (double)0L;
                                                }
                                                default -> throw null;
                                             };
                                          default:
                                             throw null;
                                       }
                                    case 1643269181:
                                       double var2 = _jvm_bridge_78(var0);
                                       switch (_jvm_bridge_79(var0) != (246925271 ^ -246925230) + ((246925271 & -246925230) << 1) ? -1926335071 : -812853036) {
                                          case -1926335071:
                                             throw _jvm_bridge_80(var0, (char)(-1383841466 ^ -1383841425));
                                          case -812853036:
                                             return var2;
                                          default:
                                             throw null;
                                       }
                                    default:
                                       throw null;
                                 }
                              case 1316746797:
                                 return -_jvm_bridge_77(var0);
                              default:
                                 throw null;
                           }
                        default:
                           throw null;
                     }
                  case 447883083:
                     var1 = _jvm_bridge_75(var0);
                     switch (1818060306) {
                        case 1818060306:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case -1555709260:
            throw null;
         default:
            throw null;
      }
   }

   private static double _native_api_33(FastExpressionParser.ExpReader var0) {
      switch ((2525 * 2526 & 1) != 0 ? -1632916782 : -391346612) {
         case -1632916782:
            throw null;
         case -391346612:
            int var1 = -157797570 + 157797570;
            int var2 = (247712937 ^ -247712937) + ((247712937 & -247712937) << 1);
            long var3 = 0L;
            double var5 = 0.0;
            int var7 = -106619208 + 106619208;
            int var8 = (194838552 ^ -194838552) + ((194838552 & -194838552) << 1);
            int var9 = -190351532 + 190351532;
            char var10 = _jvm_bridge_85(var0);

            if (var10 == (157162619 ^ -157162574) + ((157162619 & -157162574) << 1) || var10 == -245934787 + 245934830) {
               var1 = (var10 == (-564455661 ^ -564455618)) ? 1 : 0;
               if (!_jvm_bridge_86(var0)) {
                  throw _jvm_bridge_87(var0, _str_1552f5(0, 1615065073));
               }
               var10 = _jvm_bridge_88(var0);
            }
            double var11 = 0.1;

            while (true) {
               label456: {
                  label416:
                  switch (var10 >= (155185856 ^ -155185808) + ((155185856 & -155185808) << 1) ? -2005438091 : 1956583776) {
                     case -2005438091:
                        switch (var10 <= -123693273 + 123693330 ? 1184174349 : -1198476643) {
                           case -1198476643:
                              break;
                           case 1184174349:
                              switch (var8 == 0 ? -1749230682 : -1492370034) {
                                 case -1749230682:
                                    var3 = var3 * (-4393479476879961309L ^ -4393479476879961303L)
                                       + (long)(var10 - ((237092788 ^ -237092740) + ((237092788 & -237092740) << 1)));
                                    switch (-1967858355) {
                                       case -1967858355:
                                          break label416;
                                       default:
                                          throw null;
                                    }
                                 case -1492370034:
                                    var5 += (double)(var10 - (-136747162 + 136747210)) * var11;
                                    var11 *= 0.1;
                                    switch (1805148965) {
                                       case 1805148965:
                                          break label416;
                                       default:
                                          throw null;
                                    }
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case 1956583776:
                        switch (var10 == (41082194 ^ -41082148) + ((41082194 & -41082148) << 1) ? -433994170 : 1120278529) {
                           case -433994170:
                              switch (var8 != 0 ? 613197478 : 823710306) {
                                 case 613197478:
                                    break;
                                 case 823710306:
                                    var8 = -805871196 ^ -805871195;
                                    break label416;
                                 default:
                                    throw null;
                              }
                           case 1120278529:
                              switch (var10 != (-666454482 ^ -666454421) ? 334740609 : 1341699381) {
                                 case 334740609:
                                    switch (var10 == -152914010 + 152914111 ? -137460912 : -1067228377) {
                                       case -1067228377:
                                          _jvm_bridge_95(var0);
                                          switch (74004376) {
                                             case 74004376:
                                                break label456;
                                             default:
                                                throw null;
                                          }
                                       case -137460912:
                                          break;
                                       default:
                                          throw null;
                                    }
                                 case 1341699381:
                                    var9 = -130445576 + 130445577;
                                    var10 = _jvm_bridge_89(var0);

                                    if (var10 == (139872190 ^ -139872145) + ((139872190 & -139872145) << 1)
                                          || var10 == (125868973 ^ -125868930) + ((125868973 & -125868930) << 1)) {
                                       var2 = (var10 == (110939864 ^ -110939819) + ((110939864 & -110939819) << 1)) ? 1 : 0;
                                       if (!_jvm_bridge_90(var0)) {
                                          throw _jvm_bridge_91(var0, _str_1552f5(0, 1615065073));
                                       }
                                       var10 = _jvm_bridge_92(var0);
                                    }

                                    while (true) {
                                       switch (var10 >= (32353116 ^ -32353068) + ((32353116 & -32353068) << 1) ? 2093566532 : -1402863228) {
                                          case -1402863228:
                                             break label456;
                                          case 2093566532:
                                             switch (var10 <= (54079101 ^ -54079044) + ((54079101 & -54079044) << 1) ? -668022784 : 2113021408) {
                                                case -668022784:
                                                   var7 = var7 * ((34334408 ^ -34334398) + ((34334408 & -34334398) << 1))
                                                      + (var10 - (-1775331546 ^ -1775331562));
                                                   switch (!_jvm_bridge_93(var0) ? -560179985 : -1842398413) {
                                                      case -1842398413:
                                                         var10 = _jvm_bridge_94(var0);
                                                         switch (-1358133368) {
                                                            case -1358133368:
                                                               continue;
                                                            default:
                                                               throw null;
                                                         }
                                                      case -560179985:
                                                         switch (-912161816) {
                                                            case -912161816:
                                                               break label456;
                                                            default:
                                                               throw null;
                                                         }
                                                      default:
                                                         throw null;
                                                   }
                                                case 2113021408:
                                                   break label456;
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

                  label359:
                  switch (!_jvm_bridge_96(var0) ? -1331045931 : 687059062) {
                     case -1331045931:
                        switch (-2145703915) {
                           case -2145703915:
                              break label359;
                           default:
                              throw null;
                        }
                     case 687059062:
                        var10 = _jvm_bridge_97(var0);
                        switch (-208328145) {
                           case -208328145:
                              continue;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               }

               double var13 = (double)var3 + var5;

               var13 = switch (var9 != 0 ? -577116280 : 1879256405) {
                  case -577116280 -> {
                     switch (var7 != 0 ? 1814444441 : 1073390913) {
                        case 1073390913:
                        case 1814444441:
                           int var15 = switch (var2 != 0 ? -1785553513 : -1868225763) {
                              case -1868225763 -> var7;
                              case -1785553513 -> {
                                 yield -var7;
                              }
                              default -> throw null;
                           };

                           yield (var15 >= (190873950 ^ -190873968) + ((190873950 & -190873968) << 1) && var15 <= -18975962 + 18975980)
                              ? var13 * (var15 >= 0 ? _jvm_bridge_98()[var15] : 1.0 / _jvm_bridge_99()[-var15])
                              : var13 * Math.pow(10.0, (double)var15);
                        default:
                           throw null;
                     }
                  }
                  case 1879256405 -> var13;
                  default -> throw null;
               };

               while (true) {
                  switch (_jvm_bridge_100(var0) ? -784216241 : 146605121) {
                     case -784216241:
                        var10 = _jvm_bridge_101(var0);
                        label315:
                        switch (var10 != -66299528 + 66299635 ? 1963314037 : -1165109771) {
                           case 1963314037:
                              switch (var10 == (38870225 ^ -38870150) + ((38870225 & -38870150) << 1) ? -1634662737 : 641840619) {
                                 case -1634662737:
                                    break;
                                 case 641840619:
                                    switch (var10 != (165826333 ^ -165826224) + ((165826333 & -165826224) << 1) ? -1584299706 : -14546508) {
                                       case -1584299706:
                                          switch (var10 == -121422729 + 121422806 ? -1782535384 : -1768584) {
                                             case -1782535384:
                                                break;
                                             case -1768584:
                                                _jvm_bridge_102(var0);
                                                switch (-1412191918) {
                                                   case -1412191918:
                                                      break label315;
                                                   default:
                                                      throw null;
                                                }
                                             default:
                                                throw null;
                                          }
                                       case -14546508:
                                          var13 *= 1000000.0;
                                          switch (703073698) {
                                             case 703073698:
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
                           case -1165109771:
                              var13 *= 1000.0;
                              switch (-683866499) {
                                 case -683866499:
                                    continue;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case 146605121:
                        break;
                     default:
                        throw null;
                  }
                  return switch (var1 != 0 ? 1380260307 : 387903138) {
                     case 387903138 -> var13;
                     case 1380260307 -> {
                        yield -var13;
                     }
                     default -> throw null;
                  };
               }
            }
         default:
            throw null;
      }
   }

   private static int _native_api_34(String var0) {
      switch ((3352 * 3353 & 1) != 0 ? -1165287713 : -1900280508) {
         case -1900280508:
            int var1 = -56753401 + 56753401;
            char[] var2 = var0.toCharArray();
            int var3 = var2.length;
            int var4 = (156255041 ^ -156255041) + ((156255041 & -156255041) << 1);

            while (true) {
               switch (var4 < var3 ? -1538733224 : -1771436227) {
                  case -1771436227:
                     return var1;
                  case -1538733224:
                     char var5 = var2[var4];
                     var1 = (var1 << (163541566 ^ -163541561) + ((163541566 & -163541561) << 1)) - var1 + var5;
                     var4++;
                     switch (-874414653) {
                        case -874414653:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case -1165287713:
            throw null;
         default:
            throw null;
      }
   }

   private static double _native_api_35(FastExpressionParser.ExpReader var0) {
      int var1 = switch ((9275 * 9276 & 1) != 0 ? 679414542 : -2043486066) {
         case -2043486066 -> (184680215 ^ -184680215) + ((184680215 & -184680215) << 1);
         case 679414542 -> throw null;
         default -> throw null;
      };

      while (true) {
         switch (_jvm_bridge_103(var0) ? -392912722 : 726425107) {
            case -392912722:
               char var2 = _jvm_bridge_104(var0);
               label84:
               switch (var2) {
                  case '\u0000':
                  case ' ':
                  case '!':
                  case '%':
                  case '&':
                  case '(':
                  case ')':
                  case '*':
                  case '+':
                  case '-':
                  case '/':
                  case '<':
                  case '=':
                  case '>':
                  case '|':
                     _jvm_bridge_105(var0);
                     switch (1913021072) {
                        case 1913021072:
                           break label84;
                        default:
                           throw null;
                     }
                  default:
                     var1 = (var1 << (-2053902102 ^ -2053902097)) - var1 + var2;
                     switch (-1824144103) {
                        case -1824144103:
                           continue;
                        default:
                           throw null;
                     }
               }
            case 726425107:
               switch (var1 == 0 ? -888502938 : -1609519828) {
                  case -1609519828:
                     return switch (var1) {
                        case 3521, 66658563, 97196323 -> {
                           yield 0.0;
                        }
                        case 96370 -> {
                           yield _jvm_bridge_110().read(var0, var1);
                        }
                        case 98695 -> {
                           yield _jvm_bridge_113().read(var0, var1);
                        }
                        case 107876 -> {
                           yield _jvm_bridge_111().read(var0, var1);
                        }
                        case 108114 -> {
                           yield _jvm_bridge_112().read(var0, var1);
                        }
                        case 113064 -> {
                           yield _jvm_bridge_107().read(var0, var1);
                        }
                        case 113880 -> {
                           yield _jvm_bridge_114().read(var0, var1);
                        }
                        case 119527, 2583950, 3569038 -> {
                           yield 1.0;
                        }
                        case 3049733 -> {
                           yield _jvm_bridge_109().read(var0, var1);
                        }
                        case 3241119 -> {
                           yield _jvm_bridge_108().read(var0, var1);
                        }
                        default -> (double)var1;
                     };
                  case -888502938:
                     throw _jvm_bridge_106(
                        var0,
                        new String(
                           new char[]{
                              (char)('蒆' ^ '蓵'), (char)('땘' ^ '딬'), (char)(30362 ^ 30440), (char)(9178 ^ 9139), (char)(8300 ^ 8194), (char)(29797 ^ 29698)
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
   }

   private static PlaceholderResolver _jvm_bridge_36() {
      return _f_689fe1();
   }

   private static double _jvm_bridge_37(FastExpressionParser.ExpReader var0) {
      return logical(var0);
   }

   private static char _jvm_bridge_38(FastExpressionParser.ExpReader var0) {
      return var0.next();
   }

   private static FastExpressionParser.MathFormatException _jvm_bridge_39(FastExpressionParser.ExpReader var0, String var1) {
      return var0.expected(var1);
   }

   private static double _jvm_bridge_40(FastExpressionParser.ExpReader var0) {
      return plusMinus(var0);
   }

   private static char _jvm_bridge_41(FastExpressionParser.ExpReader var0) {
      return var0.next();
   }

   private static char _jvm_bridge_42(FastExpressionParser.ExpReader var0) {
      return var0.next();
   }

   private static double _jvm_bridge_43(FastExpressionParser.ExpReader var0) {
      return plusMinus(var0);
   }

   private static FastExpressionParser.MathFormatException _jvm_bridge_44(FastExpressionParser.ExpReader var0, char var1) {
      return var0.expected(var1);
   }

   private static char _jvm_bridge_45(FastExpressionParser.ExpReader var0) {
      return var0.next();
   }

   private static double _jvm_bridge_46(FastExpressionParser.ExpReader var0) {
      return logical(var0);
   }

   private static FastExpressionParser.MathFormatException _jvm_bridge_47(FastExpressionParser.ExpReader var0, char var1) {
      return var0.expected(var1);
   }

   private static char _jvm_bridge_48(FastExpressionParser.ExpReader var0) {
      return var0.next();
   }

   private static double _jvm_bridge_49(FastExpressionParser.ExpReader var0) {
      return plusMinus(var0);
   }

   private static FastExpressionParser.MathFormatException _jvm_bridge_50(FastExpressionParser.ExpReader var0, char var1) {
      return var0.expected(var1);
   }

   private static char _jvm_bridge_51(FastExpressionParser.ExpReader var0) {
      return var0.next();
   }

   private static double _jvm_bridge_52(FastExpressionParser.ExpReader var0) {
      return plusMinus(var0);
   }

   private static FastExpressionParser.MathFormatException _jvm_bridge_53(FastExpressionParser.ExpReader var0, char var1) {
      return var0.expected(var1);
   }

   private static char _jvm_bridge_54(FastExpressionParser.ExpReader var0) {
      return var0.next();
   }

   private static double _jvm_bridge_55(FastExpressionParser.ExpReader var0) {
      return plusMinus(var0);
   }

   private static void _jvm_bridge_56(FastExpressionParser.ExpReader var0) {
      var0.back();
   }

   private static double _jvm_bridge_57(FastExpressionParser.ExpReader var0) {
      return plusMinus(var0);
   }

   private static char _jvm_bridge_58(FastExpressionParser.ExpReader var0) {
      return var0.next();
   }

   private static double _jvm_bridge_59(FastExpressionParser.ExpReader var0) {
      return plusMinus(var0);
   }

   private static void _jvm_bridge_60(FastExpressionParser.ExpReader var0) {
      var0.back();
   }

   private static double _jvm_bridge_61(FastExpressionParser.ExpReader var0) {
      return plusMinus(var0);
   }

   private static void _jvm_bridge_62(FastExpressionParser.ExpReader var0) {
      var0.back();
   }

   private static double _jvm_bridge_63(FastExpressionParser.ExpReader var0) {
      return multdiv(var0);
   }

   private static char _jvm_bridge_64(FastExpressionParser.ExpReader var0) {
      return var0.next();
   }

   private static double _jvm_bridge_65(FastExpressionParser.ExpReader var0) {
      return multdiv(var0);
   }

   private static double _jvm_bridge_66(FastExpressionParser.ExpReader var0) {
      return multdiv(var0);
   }

   private static void _jvm_bridge_67(FastExpressionParser.ExpReader var0) {
      var0.back();
   }

   private static double _jvm_bridge_68(FastExpressionParser.ExpReader var0) {
      return factor(var0);
   }

   private static char _jvm_bridge_69(FastExpressionParser.ExpReader var0) {
      return var0.next();
   }

   private static double _jvm_bridge_70(FastExpressionParser.ExpReader var0) {
      return factor(var0);
   }

   private static double _jvm_bridge_71(FastExpressionParser.ExpReader var0) {
      return factor(var0);
   }

   private static double _jvm_bridge_72(FastExpressionParser.ExpReader var0) {
      return factor(var0);
   }

   private static void _jvm_bridge_73(FastExpressionParser.ExpReader var0) {
      var0.back();
   }

   private static char _jvm_bridge_74(FastExpressionParser.ExpReader var0) {
      return var0.next();
   }

   private static char _jvm_bridge_75(FastExpressionParser.ExpReader var0) {
      return var0.next();
   }

   private static FastExpressionParser.MathFormatException _jvm_bridge_76(FastExpressionParser.ExpReader var0, String var1) {
      return var0.expected(var1);
   }

   private static double _jvm_bridge_77(FastExpressionParser.ExpReader var0) {
      return factor(var0);
   }

   private static double _jvm_bridge_78(FastExpressionParser.ExpReader var0) {
      return logical(var0);
   }

   private static char _jvm_bridge_79(FastExpressionParser.ExpReader var0) {
      return var0.next();
   }

   private static FastExpressionParser.MathFormatException _jvm_bridge_80(FastExpressionParser.ExpReader var0, char var1) {
      return var0.expected(var1);
   }

   private static double _jvm_bridge_81(FastExpressionParser.ExpReader var0) {
      return factor(var0);
   }

   private static void _jvm_bridge_82(FastExpressionParser.ExpReader var0) {
      var0.back();
   }

   private static double _jvm_bridge_83(FastExpressionParser.ExpReader var0) {
      return readNumber(var0);
   }

   private static double _jvm_bridge_84(FastExpressionParser.ExpReader var0) {
      return readString(var0);
   }

   private static char _jvm_bridge_85(FastExpressionParser.ExpReader var0) {
      return var0.next();
   }

   private static boolean _jvm_bridge_86(FastExpressionParser.ExpReader var0) {
      return var0.hasNext();
   }

   private static FastExpressionParser.MathFormatException _jvm_bridge_87(FastExpressionParser.ExpReader var0, String var1) {
      return var0.expected(var1);
   }

   private static char _jvm_bridge_88(FastExpressionParser.ExpReader var0) {
      return var0.next();
   }

   private static char _jvm_bridge_89(FastExpressionParser.ExpReader var0) {
      return var0.next();
   }

   private static boolean _jvm_bridge_90(FastExpressionParser.ExpReader var0) {
      return var0.hasNext();
   }

   private static FastExpressionParser.MathFormatException _jvm_bridge_91(FastExpressionParser.ExpReader var0, String var1) {
      return var0.expected(var1);
   }

   private static char _jvm_bridge_92(FastExpressionParser.ExpReader var0) {
      return var0.next();
   }

   private static boolean _jvm_bridge_93(FastExpressionParser.ExpReader var0) {
      return var0.hasNext();
   }

   private static char _jvm_bridge_94(FastExpressionParser.ExpReader var0) {
      return var0.next();
   }

   private static void _jvm_bridge_95(FastExpressionParser.ExpReader var0) {
      var0.back();
   }

   private static boolean _jvm_bridge_96(FastExpressionParser.ExpReader var0) {
      return var0.hasNext();
   }

   private static char _jvm_bridge_97(FastExpressionParser.ExpReader var0) {
      return var0.next();
   }

   private static double[] _jvm_bridge_98() {
      return _f_faad61();
   }

   private static double[] _jvm_bridge_99() {
      return _f_56afe6();
   }

   private static boolean _jvm_bridge_100(FastExpressionParser.ExpReader var0) {
      return var0.hasNext();
   }

   private static char _jvm_bridge_101(FastExpressionParser.ExpReader var0) {
      return var0.next();
   }

   private static void _jvm_bridge_102(FastExpressionParser.ExpReader var0) {
      var0.back();
   }

   private static boolean _jvm_bridge_103(FastExpressionParser.ExpReader var0) {
      return var0.hasNext();
   }

   private static char _jvm_bridge_104(FastExpressionParser.ExpReader var0) {
      return var0.next();
   }

   private static void _jvm_bridge_105(FastExpressionParser.ExpReader var0) {
      var0.back();
   }

   private static FastExpressionParser.MathFormatException _jvm_bridge_106(FastExpressionParser.ExpReader var0, String var1) {
      return var0.expected(var1);
   }

   private static FastExpressionParser.Function _jvm_bridge_107() {
      return _f_f6d130();
   }

   private static FastExpressionParser.Function _jvm_bridge_108() {
      return _f_8285e9();
   }

   private static FastExpressionParser.Function _jvm_bridge_109() {
      return _f_e68b91();
   }

   private static FastExpressionParser.Function _jvm_bridge_110() {
      return _f_9740a6();
   }

   private static FastExpressionParser.Function _jvm_bridge_111() {
      return _f_7370a9();
   }

   private static FastExpressionParser.Function _jvm_bridge_112() {
      return _f_70629c();
   }

   private static FastExpressionParser.Function _jvm_bridge_113() {
      return _f_34c89b();
   }

   private static FastExpressionParser.Function _jvm_bridge_114() {
      return _f_a6df72();
   }

   public static final class ExpReader {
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
      private int ridx;
      private final String exp;
      private final int size;
      private static String[] _c_e99240;
      private static byte[][] _b_14d3c2;

      public ExpReader(String var1) {
         this.exp = var1;
         this.size = var1.length();
      }

      public char next() {
         return this._native_api_15();
      }

      public boolean hasNext() {
         return this._native_api_16();
      }

      public char last() {
         return this._native_api_17();
      }

      public void back() {
         this._native_api_18();
      }

      public int ridx() {
         return this._native_api_19();
      }

      public void ridx(int var1) {
         this._native_api_20(var1);
      }

      private String context() {
         return this._native_api_21();
      }

      public FastExpressionParser.MathFormatException badNumber(NumberFormatException var1) throws FastExpressionParser.MathFormatException {
         return this._native_api_22(var1);
      }

      public FastExpressionParser.MathFormatException expected(String var1) throws FastExpressionParser.MathFormatException {
         return this._native_api_23(var1);
      }

      public FastExpressionParser.MathFormatException expected(char var1) throws FastExpressionParser.MathFormatException {
         return this._native_api_24(var1);
      }

      private static void _sec_2fab3e() {
      }

      static {
         _native_clinit_25();
      }

      private static String _str_e59541(int var0, int var1) {
         String var2 = _c_e99240[var0];
         switch (var2 != null ? 802380060 : -118015872) {
            case -118015872:
               byte[] var3 = _b_14d3c2[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  -88,
                  -54,
                  -50,
                  -41,
                  110,
                  -95,
                  4,
                  78,
                  90,
                  79,
                  -63,
                  66,
                  60,
                  -124,
                  -64,
                  105,
                  -23,
                  5,
                  -45,
                  95,
                  -79,
                  106,
                  -91,
                  -72,
                  115,
                  47,
                  -55,
                  -77,
                  57,
                  -13,
                  -10,
                  17
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? -1389905439 : -102571482) {
                     case -1389905439:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (1603419780) {
                           case 1603419780:
                              continue;
                           default:
                              throw null;
                        }
                     case -102571482:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_e99240[var0] = var7;
                        return var7;
                     default:
                        throw null;
                  }
               }
            case 802380060:
               return var2;
            default:
               throw null;
         }
      }

      private static void _str_chunk_0() {
         _b_14d3c2[0] = new byte[]{-10};
         _b_14d3c2[1] = new byte[]{-93, 78, 107, 109, 38, 48, -86, -8, 30, -112, 105, -7, 109, 17};
         _b_14d3c2[2] = new byte[]{-1, 121, 33, -61, 33, 22, -65, 90, 13, -23, 63, 88, 119, 63, 47, 109, -16, -79, 41, 75, -28, -51, 76, -96};
         _b_14d3c2[3] = new byte[]{52, 60, -24, 57, -79, 69, 52, -94, -101};
         _b_14d3c2[4] = new byte[]{103, 6, -126, -117, -18, 96, 75};
         _b_14d3c2[5] = new byte[]{-122, 47, 76, -32, 84};
         _b_14d3c2[6] = new byte[]{-97, -20, 3, 75, 89, -122};
      }

      private char _native_api_15() {
         switch ((820 * 821 & 1) != 0 ? 1736750337 : -2098233396) {
            case -2098233396:
               switch (this.ridx < this.size ? -988848906 : -275386500) {
                  case -988848906:
                     String var10000 = this.exp;
                     int var10001 = this.ridx;
                     this.ridx += -29866514 ^ -29866513;
                     return var10000.charAt(var10001);
                  case -275386500:
                     this.ridx += -151135560 + 151135561;
                     return (char)((125256337 ^ -125256337) + ((125256337 & -125256337) << 1));
                  default:
                     throw null;
               }
            case 1736750337:
               throw null;
            default:
               throw null;
         }
      }

      private boolean _native_api_16() {
         switch ((1964 * 1965 & 1) != 0 ? -710464371 : 27656681) {
            case -710464371:
               throw null;
            case 27656681:
               return ((switch (this.ridx < this.size ? -11428343 : 1504597797) {
                  case -11428343 -> {
                     yield -193496616 + 193496617;
                  }
                  case 1504597797 -> (40694094 ^ -40694094) + ((40694094 & -40694094) << 1);
                  default -> throw null;
               }) != 0);
            default:
               throw null;
         }
      }

      private char _native_api_17() {
         switch ((9908 * 9909 & 1) != 0 ? 1568566886 : 315928598) {
            case 315928598:
               switch (this.size == 0 ? 59450974 : -1636476389) {
                  case -1636476389:
                     return this.exp
                        .charAt(Math.max(-183112813 + 183112813, Math.min(Math.max(-466295181 ^ -466295181, this.ridx), this.size - (-205451651 + 205451652))));
                  case 59450974:
                     return (char)(-28975226 + 28975226);
                  default:
                     throw null;
               }
            case 1568566886:
               throw null;
            default:
               throw null;
         }
      }

      private void _native_api_18() {
         switch ((3737 * 3738 & 1) != 0 ? 1736410973 : 1665715395) {
            case 1665715395:
               this.ridx -= -131559410 + 131559411;
               return;
            case 1736410973:
               throw null;
            default:
               throw null;
         }
      }

      private int _native_api_19() {
         switch ((7134 * 7135 & 1) != 0 ? -1331232342 : -79911528) {
            case -1331232342:
               throw null;
            case -79911528:
               return this.ridx;
            default:
               throw null;
         }
      }

      private void _native_api_20(int var1) {
         switch ((9358 * 9359 & 1) != 0 ? -148407578 : -2058438215) {
            case -2058438215:
               this.ridx = var1;
               return;
            case -148407578:
               throw null;
            default:
               throw null;
         }
      }

      private String _native_api_21() {
         switch ((1119 * 1120 & 1) != 0 ? 1972689763 : 811623005) {
            case 811623005:
               String var10000 = this.exp;
               String var10001 = new String(new char[]{(char)(11118 ^ 11086)}).repeat(Math.max(-1871861409 ^ -1871861409, this.ridx));
               int var10002 = this.ridx;
               int var4 = this.exp.length();
               int var3 = var10002;
               String var2 = var10001;
               String var1 = var10000;
               return new String(new char[]{(char)(30993 ^ 31003)})
                  + var1
                  + new String(new char[]{(char)(9859 ^ 9865)})
                  + var2
                  + new String(
                     new char[]{
                        (char)(32594 ^ 32524),
                        (char)(6536 ^ 6568),
                        (char)(19900 ^ 19918),
                        (char)('\ueb29' ^ '\ueb40'),
                        (char)('휉' ^ '흭'),
                        (char)(31519 ^ 31591),
                        (char)('\ua7df' ^ '\ua7e2')
                     }
                  )
                  + var3
                  + new String(
                     new char[]{
                        (char)('ꫠ' ^ '\uaacc'),
                        (char)(7976 ^ 7944),
                        (char)('귖' ^ '궺'),
                        (char)('\ue8b7' ^ '\ue8d2'),
                        (char)(30135 ^ 30169),
                        (char)(24887 ^ 24912),
                        (char)(32558 ^ 32602),
                        (char)('\uef92' ^ '\ueffa'),
                        (char)('\ud8c5' ^ '\ud8f8')
                     }
                  )
                  + var4
                  + _str_e59541(0, 1106651220);
            case 1972689763:
               throw null;
            default:
               throw null;
         }
      }

      private FastExpressionParser.MathFormatException _native_api_22(NumberFormatException var1) {
         switch ((6999 * 7000 & 1) != 0 ? -726002102 : 88032540) {
            case -726002102:
               throw null;
            case 88032540:
               String var10002 = var1.getMessage();
               String var3 = _jvm_bridge_26(this);
               String var2 = var10002;
               return new FastExpressionParser.MathFormatException(
                  new String(
                        new char[]{
                           (char)(21654 ^ 21716),
                           (char)('꼘' ^ '꽹'),
                           (char)('\udee6' ^ '\ude82'),
                           (char)(12891 ^ 12923),
                           (char)(20936 ^ 20902),
                           (char)(17342 ^ 17355),
                           (char)('쏞' ^ '쎳'),
                           (char)('鐅' ^ '鑧'),
                           (char)(16085 ^ 16048),
                           (char)('銟' ^ '鋭'),
                           (char)('\udc58' ^ '\udc62'),
                           (char)('饪' ^ '饊')
                        }
                     )
                     + var2
                     + new String(new char[]{(char)(11241 ^ 11235)})
                     + var3
               );
            default:
               throw null;
         }
      }

      private FastExpressionParser.MathFormatException _native_api_23(String var1) {
         switch ((9620 * 9621 & 1) != 0 ? 1155520205 : 1874351161) {
            case 1155520205:
               throw null;
            case 1874351161:
               char var10003 = _jvm_bridge_27(this);
               int var10004 = this.ridx;
               String var5 = _jvm_bridge_28(this);
               int var4 = var10004;
               char var3 = var10003;
               return new FastExpressionParser.MathFormatException(
                  new String(
                        new char[]{
                           (char)(22468 ^ 22401),
                           (char)(20204 ^ 20116),
                           (char)(23479 ^ 23495),
                           (char)('馔' ^ '駱'),
                           (char)('ꍆ' ^ 'ꌥ'),
                           (char)('鉻' ^ '鈏'),
                           (char)(9039 ^ 9002),
                           (char)(6517 ^ 6417),
                           (char)(5804 ^ 5772)
                        }
                     )
                     + var1
                     + new String(
                        new char[]{
                           (char)('뗤' ^ '뗄'),
                           (char)('씆' ^ '앤'),
                           (char)(10364 ^ 10249),
                           (char)('쀶' ^ '쁂'),
                           (char)(30292 ^ 30324),
                           (char)('쮼' ^ '쯛'),
                           (char)(22245 ^ 22154),
                           (char)(17481 ^ 17469),
                           (char)('近' ^ '迱'),
                           (char)('ꚠ' ^ 'ꚇ')
                        }
                     )
                     + var3
                     + new String(new char[]{(char)(32253 ^ 32218), (char)(20710 ^ 20678), (char)(12938 ^ 13035), (char)('샛' ^ '삯'), (char)('苹' ^ '苙')})
                     + var4
                     + new String(new char[]{(char)(17132 ^ 17126)})
                     + var5
               );
            default:
               throw null;
         }
      }

      private FastExpressionParser.MathFormatException _native_api_24(char var1) {
         switch ((8916 * 8917 & 1) != 0 ? -1896276001 : 542982042) {
            case -1896276001:
               throw null;
            case 542982042:
               char var10003 = _jvm_bridge_29(this);
               int var10004 = this.ridx;
               String var5 = _jvm_bridge_30(this);
               int var4 = var10004;
               char var3 = var10003;
               return new FastExpressionParser.MathFormatException(
                  new String(
                        new char[]{
                           (char)(22174 ^ 22235),
                           (char)('闦' ^ '閞'),
                           (char)(5846 ^ 5798),
                           (char)(4802 ^ 4775),
                           (char)(13927 ^ 13828),
                           (char)(8508 ^ 8520),
                           (char)('쓯' ^ '쒊'),
                           (char)(8711 ^ 8803),
                           (char)(31699 ^ 31731),
                           (char)(19274 ^ 19309)
                        }
                     )
                     + var1
                     + new String(
                        new char[]{
                           (char)(19738 ^ 19773),
                           (char)(8974 ^ 9006),
                           (char)(7749 ^ 7719),
                           (char)(23999 ^ 24010),
                           (char)(7910 ^ 7826),
                           (char)(12781 ^ 12749),
                           (char)(23271 ^ 23168),
                           (char)('퐗' ^ '푸'),
                           (char)('꼭' ^ '꽙'),
                           (char)('\uea1d' ^ '\uea3d'),
                           (char)('觕' ^ '觲')
                        }
                     )
                     + var3
                     + new String(
                        new char[]{(char)(10440 ^ 10479), (char)('\ue436' ^ '\ue416'), (char)(24283 ^ 24250), (char)(19160 ^ 19116), (char)(22650 ^ 22618)}
                     )
                     + var4
                     + new String(new char[]{(char)(21919 ^ 21909)})
                     + var5
               );
            default:
               throw null;
         }
      }

      private static void _native_clinit_25() {
         _c_e99240 = new String[7];
         _b_14d3c2 = new byte[7][];
         _str_chunk_0();
         _sec_2fab3e();
      }

      private static String _jvm_bridge_26(FastExpressionParser.ExpReader var0) {
         return var0.context();
      }

      private static char _jvm_bridge_27(FastExpressionParser.ExpReader var0) {
         return var0.last();
      }

      private static String _jvm_bridge_28(FastExpressionParser.ExpReader var0) {
         return var0.context();
      }

      private static char _jvm_bridge_29(FastExpressionParser.ExpReader var0) {
         return var0.last();
      }

      private static String _jvm_bridge_30(FastExpressionParser.ExpReader var0) {
         return var0.context();
      }
   }

   public interface Function {
      default double read(FastExpressionParser.ExpReader var1, int var2) {
         if (var1.next() == '(') {
            if (var1.next() == ')') {
               return this.run(var1);
            } else {
               var1.back();
               double var3 = FastExpressionParser.logical(var1);
               if (var1.next() == ',') {
                  double var5 = FastExpressionParser.logical(var1);
                  if (var1.next() != ')') {
                     throw var1.expected(")");
                  } else {
                     return this.run(var3, var5, var1);
                  }
               } else {
                  var1.back();
                  if (var1.next() != ')') {
                     throw var1.expected(")");
                  } else {
                     return this.run(var3, var1);
                  }
               }
            }
         } else {
            var1.back();
            return (double)var2;
         }
      }

      default double run(FastExpressionParser.ExpReader var1) {
         throw var1.expected("Does not support 0 arguments");
      }

      default double run(double var1, FastExpressionParser.ExpReader var3) {
         throw var3.expected("Does not support 1 arguments");
      }

      default double run(double var1, double var3, FastExpressionParser.ExpReader var5) {
         throw var5.expected("Does not support 2 arguments");
      }
   }

   public static class MathFormatException extends NumberFormatException {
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
      private static String[] _c_1bd5ae;
      private static byte[][] _b_9c9a83;

      public MathFormatException() {
      }

      public MathFormatException(String var1) {
         super(var1);
      }

      private static void _sec_562dc5() {
      }

      static {
         _native_clinit_5();
      }

      private static String _str_16ab4a(int var0, int var1) {
         String var2 = _c_1bd5ae[var0];
         switch (var2 != null ? -1153991458 : -527984746) {
            case -1153991458:
               return var2;
            case -527984746:
               byte[] var3 = _b_9c9a83[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  -60,
                  4,
                  -79,
                  -4,
                  -84,
                  44,
                  -91,
                  -72,
                  -37,
                  -52,
                  84,
                  -86,
                  23,
                  15,
                  52,
                  76,
                  93,
                  13,
                  -83,
                  85,
                  51,
                  -74,
                  -112,
                  73,
                  62,
                  -128,
                  -96,
                  64,
                  -46,
                  41,
                  -111,
                  -124
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? -1312937370 : -1157723409) {
                     case -1312937370:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (-1220340564) {
                           case -1220340564:
                              continue;
                           default:
                              throw null;
                        }
                     case -1157723409:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_1bd5ae[var0] = var7;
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
         _b_9c9a83[0] = new byte[]{-83, 49, 97, -43, -122, 12, 126, -99, -3, -94, -119, -126, 36, 43};
         _b_9c9a83[1] = new byte[]{-75, -1, 68, 71, -59, -45, 4, 3, -86, 34, -80, 31, 122, -4, -63, -25, 98, -15, 77, -18, 64, 89, 99, -2};
         _b_9c9a83[2] = new byte[]{80, -103, 27, -7, 123, -93, 25, -65, 18};
         _b_9c9a83[3] = new byte[]{-98, 122, -60, 15, -71, 95, -45};
         _b_9c9a83[4] = new byte[]{51, -123, -71, -87, 79};
         _b_9c9a83[5] = new byte[]{97, 3, 97, -49, 9, 42};
      }

      private static void _native_clinit_5() {
         _c_1bd5ae = new String[6];
         _b_9c9a83 = new byte[6][];
         _str_chunk_0();
         _sec_562dc5();
      }
   }
}
