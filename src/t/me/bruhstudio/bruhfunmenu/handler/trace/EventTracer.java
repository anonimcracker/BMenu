package t.me.bruhstudio.bruhfunmenu.handler.trace;

import java.io.PrintStream;
import java.io.StringWriter;
import java.nio.charset.StandardCharsets;
import java.util.function.Consumer;

public interface EventTracer {
   EventTracer NOP = new EventTracer() {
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
      final EventTracer.TracerDepth nop = new EventTracer.TracerDepth() {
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
         private static String[] _c_53774b;
         private static byte[][] _b_694f27;

         @Override
         public void close() {
            this._native_api_7();
         }

         @Override
         public void result(boolean var1) {
            this._native_api_8(var1);
         }

         private static void _sec_cff83b() {
         }

         static {
            _native_clinit_9();
         }

         private static String _str_23306a(int var0, int var1) {
            String var2 = _c_53774b[var0];
            switch (var2 != null ? -185167884 : -1640547477) {
               case -1640547477:
                  byte[] var3 = _b_694f27[var0];
                  byte[] var4 = new byte[var3.length];
                  byte[] var5 = new byte[]{
                     -58,
                     -44,
                     60,
                     80,
                     -21,
                     -62,
                     63,
                     106,
                     0,
                     100,
                     -108,
                     39,
                     -94,
                     -124,
                     75,
                     30,
                     -1,
                     11,
                     -59,
                     52,
                     90,
                     -24,
                     32,
                     106,
                     -76,
                     -53,
                     29,
                     118,
                     -87,
                     -114,
                     64,
                     -78
                  };
                  int var6 = 0;

                  while (true) {
                     switch (var6 < var3.length ? -816827301 : 1071997168) {
                        case -816827301:
                           var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                           var6++;
                           switch (-394695666) {
                              case -394695666:
                                 continue;
                              default:
                                 throw null;
                           }
                        case 1071997168:
                           String var7 = new String(var4, StandardCharsets.UTF_8);
                           _c_53774b[var0] = var7;
                           return var7;
                        default:
                           throw null;
                     }
                  }
               case -185167884:
                  return var2;
               default:
                  throw null;
            }
         }

         private static void _str_chunk_0() {
            _b_694f27[0] = new byte[]{-97, 15, 22, 32, -15, 12, 30, 22, 22, -28, -77, 86, -95, 78};
            _b_694f27[1] = new byte[]{16, -44, 50, -78, 37, -58, 101, -120, -42, 113, -117, -53, 104, -116, 69, -20, 103, 12, -34, -42, -114, -4, 40, -124};
            _b_694f27[2] = new byte[]{98, 80, 109, 12, 12, 84, 120, 52, -7};
            _b_694f27[3] = new byte[]{24, 51, -77, -6, 122, 40, -77};
            _b_694f27[4] = new byte[]{48, 11, -49, 92, 9};
            _b_694f27[5] = new byte[]{-43, 48, 16, 58, -8, 39};
         }

         private void _native_api_7() {
         }

         private void _native_api_8(boolean var1) {
         }

         private static void _native_clinit_9() {
            _c_53774b = new String[6];
            _b_694f27 = new byte[6][];
            _str_chunk_0();
            _sec_cff83b();
         }
      };
      private static String[] _c_576e26;
      private static byte[][] _b_b61f6b;

      @Override
      public EventTracer.TracerDepth enter(String var1, String var2) {
         return this._native_api_12(var1, var2);
      }

      @Override
      public EventTracer.TracerDepth enter(String var1, Object var2, String var3) {
         return this._native_api_13(var1, var2, var3);
      }

      @Override
      public void log(String var1, Object... var2) {
         this._native_api_14(var1, var2);
      }

      @Override
      public void log(String var1) {
         this._native_api_15(var1);
      }

      @Override
      public EventTracer.TimingScope timing(String var1, Object... var2) {
         return this._native_api_16(var1, var2);
      }

      private static EventTracer.TimingScope _lambda_bridge_7() {
         return _jvm_bridge_18();
      }

      private static void _sec_13e8f3() {
      }

      static {
         _native_clinit_19();
      }

      private static String _str_5accdf(int var0, int var1) {
         String var2 = _c_576e26[var0];
         switch (var2 != null ? -1092960131 : 342885060) {
            case -1092960131:
               return var2;
            case 342885060:
               byte[] var3 = _b_b61f6b[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  71,
                  -125,
                  59,
                  -52,
                  -127,
                  -30,
                  -53,
                  -48,
                  -68,
                  -14,
                  12,
                  -80,
                  62,
                  -119,
                  -122,
                  0,
                  -73,
                  -114,
                  102,
                  30,
                  25,
                  55,
                  -104,
                  38,
                  100,
                  -26,
                  80,
                  62,
                  -45,
                  -78,
                  69,
                  50
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? -1927767192 : -1437243806) {
                     case -1927767192:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (1420050163) {
                           case 1420050163:
                              continue;
                           default:
                              throw null;
                        }
                     case -1437243806:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_576e26[var0] = var7;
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
         _b_b61f6b[0] = new byte[]{-33, -122, -98, -54, 90, -14, 101, -38, 107, -84, -92, -73, -4, -99};
         _b_b61f6b[1] = new byte[]{-30, -103, -72, 88, 60, -4, 28, 68, 25, -3, -98, 42, -121, -101, 5, -124, 92, -109, -16, -118, -66, 57, 29, -66};
         _b_b61f6b[2] = new byte[]{107, -21, -7, -26, -18, -104, 31, -8, -51};
         _b_b61f6b[3] = new byte[]{101, -35, 55, 16, -20, -79, -60};
         _b_b61f6b[4] = new byte[]{17, 97, 68, -74, -61};
         _b_b61f6b[5] = new byte[]{119, 42, -102, -48, -79, 74};
      }

      private EventTracer.TracerDepth _native_api_12(String var1, String var2) {
         switch ((7797 * 7798 & 1) != 0 ? -1290961257 : 1929496314) {
            case -1290961257:
               throw null;
            case 1929496314:
               return this.nop;
            default:
               throw null;
         }
      }

      private EventTracer.TracerDepth _native_api_13(String var1, Object var2, String var3) {
         switch ((7865 * 7866 & 1) != 0 ? 1681273388 : 603791273) {
            case 603791273:
               return this.nop;
            case 1681273388:
               throw null;
            default:
               throw null;
         }
      }

      private void _native_api_14(String var1, Object[] var2) {
      }

      private void _native_api_15(String var1) {
      }

      private EventTracer.TimingScope _native_api_16(String var1, Object[] var2) {
         switch ((886 * 887 & 1) != 0 ? 1159036850 : 210306114) {
            case 210306114:
               return _jvm_bridge_20();
            case 1159036850:
               throw null;
            default:
               throw null;
         }
      }

      private static void _native_api_17() {
      }

      private static EventTracer.TimingScope _jvm_bridge_18() {
         return () -> _native_api_17();
      }

      private static void _native_clinit_19() {
         _c_576e26 = new String[6];
         _b_b61f6b = new byte[6][];
         _str_chunk_0();
         _sec_13e8f3();
      }

      private static EventTracer.TimingScope _jvm_bridge_20() {
         return _lambda_bridge_7();
      }
   };

   static EventTracer defaultTracer(StringBuilder var0) {
      return defaultTracer(var1 -> var0.append(var1).append("\n"));
   }

   static EventTracer defaultTracer(StringWriter var0) {
      return defaultTracer(var1 -> var0.append(var1).append("\n"));
   }

   static EventTracer defaultTracer(PrintStream var0) {
      return defaultTracer(var0::println);
   }

   static EventTracer defaultTracer(final Consumer<String> var0) {
      return new EventTracer() {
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
         public int depth;
         private static String[] _c_115ad0;
         private static byte[][] _b_992ae2;

         @Override
         public EventTracer.TracerDepth enter(String var1, String var2) {
            return this._native_api_9(var1, var2);
         }

         @Override
         public void log(String var1, Object... var2) {
            this._native_api_10(var1, var2);
         }

         @Override
         public void log(String var1) {
            this._native_api_11(var1);
         }

         private static void _sec_d0c4b5() {
         }

         static {
            _native_clinit_12();
         }

         private static String _str_a3da9e(int var0x, int var1) {
            String var2 = _c_115ad0[var0x];
            switch (var2 != null ? -695280532 : -114696525) {
               case -695280532:
                  return var2;
               case -114696525:
                  byte[] var3 = _b_992ae2[var0x];
                  byte[] var4 = new byte[var3.length];
                  byte[] var5 = new byte[]{
                     -22,
                     47,
                     -81,
                     -83,
                     -79,
                     -48,
                     -125,
                     -113,
                     -93,
                     113,
                     -116,
                     54,
                     -85,
                     12,
                     -122,
                     63,
                     -116,
                     -50,
                     41,
                     124,
                     -20,
                     103,
                     -100,
                     -124,
                     -14,
                     20,
                     -48,
                     25,
                     74,
                     -75,
                     -104,
                     102
                  };
                  int var6 = 0;

                  while (true) {
                     switch (var6 < var3.length ? -1027340258 : -1154593572) {
                        case -1154593572:
                           String var7 = new String(var4, StandardCharsets.UTF_8);
                           _c_115ad0[var0x] = var7;
                           return var7;
                        case -1027340258:
                           var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                           var6++;
                           switch (-1915157627) {
                              case -1915157627:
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
            _b_992ae2[0] = new byte[]{122, 69, -27, -45, 98, -81, -62, -3, 124, 64, -53, 73, 97, 119};
            _b_992ae2[1] = new byte[]{116, -109, -64, 65, 55, 104, -72, 99, 61, -40, -14, -44, 41, -72, -23, -61, 92, 117, 83, -112, 112, -49, -11, 100};
            _b_992ae2[2] = new byte[]{-88, -25, -98, -1, -80, 10, -92, -33, -68};
            _b_992ae2[3] = new byte[]{-118, -52, 65, 9, -98, 62, 110};
            _b_992ae2[4] = new byte[]{85, -1, 62, -81, 26};
            _b_992ae2[5] = new byte[]{-61, -24, -30, -55, -104, 22};
         }

         private EventTracer.TracerDepth _native_api_9(String var1, final String var2) {
            switch ((3007 * 3008 & 1) != 0 ? 340309674 : 252348532) {
               case 252348532:
                  _jvm_bridge_13(this, var1);
                  this.depth += (97088921 ^ -97088920) + ((97088921 & -97088920) << 1);
                  return new EventTracer.TracerDepth() {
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
                     boolean result = false;
                     private static String[] _c_e477d0;
                     private static byte[][] _b_a4f9ad;

                     @Override
                     public void close() {
                        this._native_api_9();
                     }

                     @Override
                     public void result(boolean var1) {
                        this._native_api_10(var1);
                     }

                     private static void _sec_dbd54f() {
                     }

                     static {
                        _native_clinit_11();
                     }

                     private static String _str_9327b6(int var0x, int var1) {
                        String var2x = _c_e477d0[var0x];
                        switch (var2x != null ? 2074498363 : -1079124060) {
                           case -1079124060:
                              byte[] var3 = _b_a4f9ad[var0x];
                              byte[] var4 = new byte[var3.length];
                              byte[] var5 = new byte[]{
                                 125,
                                 78,
                                 82,
                                 25,
                                 -96,
                                 112,
                                 -72,
                                 39,
                                 73,
                                 -47,
                                 108,
                                 -9,
                                 -10,
                                 -51,
                                 91,
                                 49,
                                 71,
                                 11,
                                 77,
                                 -30,
                                 118,
                                 60,
                                 -49,
                                 -75,
                                 -28,
                                 60,
                                 101,
                                 -81,
                                 -28,
                                 -86,
                                 -50,
                                 -110
                              };
                              int var6 = 0;

                              while (true) {
                                 switch (var6 < var3.length ? 1920315410 : 2090574156) {
                                    case 1920315410:
                                       var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                                       var6++;
                                       switch (1526760209) {
                                          case 1526760209:
                                             continue;
                                          default:
                                             throw null;
                                       }
                                    case 2090574156:
                                       String var7 = new String(var4, StandardCharsets.UTF_8);
                                       _c_e477d0[var0x] = var7;
                                       return var7;
                                    default:
                                       throw null;
                                 }
                              }
                           case 2074498363:
                              return var2x;
                           default:
                              throw null;
                        }
                     }

                     private static void _str_chunk_0() {
                        _b_a4f9ad[0] = new byte[]{57, -83, -23, 111, -89, -122, 8, 93, 66, 105, -38, -128, -24, 63};
                        _b_a4f9ad[1] = new byte[]{70, -92, -51, -3, -125, -98, 115, -61, 114, 46, -30, 29, -47, 47, -60, -59, 50, -26, -57, 6, 79, -62, 86, 93};
                        _b_a4f9ad[2] = new byte[]{-42, 0, -109, 67, 72, 44, 111, 127, -65};
                        _b_a4f9ad[3] = new byte[]{39, -68, 76, -75, -75, -113, -91};
                        _b_a4f9ad[4] = new byte[]{-92, 66, 51, 19, 109};
                        _b_a4f9ad[5] = new byte[]{74, -57, -17, 117, -105, -8};
                     }

                     private void _native_api_9() {
                        switch ((3040 * 3041 & 1) != 0 ? -2144253985 : -2117307817) {
                           case -2144253985:
                              throw null;
                           case -2117307817:
                              depth -= -1679818097 ^ -1679818098;
                              var var10000 = <VAR_NAMELESS_ENCLOSURE>;
                              String var10001 = var2;
                              Object[] var10002 = new Object[(76343378 ^ -76343377) + ((76343378 & -76343377) << 1)];
                              var10002[(40370865 ^ -40370865) + ((40370865 & -40370865) << 1)] = this.result;
                              _jvm_bridge_12(var10000, var10001, var10002);
                              return;
                           default:
                              throw null;
                        }
                     }

                     private void _native_api_10(boolean var1) {
                        switch ((2395 * 2396 & 1) != 0 ? -236190263 : -848541124) {
                           case -848541124:
                              this.result = var1;
                              return;
                           case -236190263:
                              throw null;
                           default:
                              throw null;
                        }
                     }

                     private static void _native_clinit_11() {
                        _c_e477d0 = new String[6];
                        _b_a4f9ad = new byte[6][];
                        _str_chunk_0();
                        _sec_dbd54f();
                     }

                     private static void _jvm_bridge_12(<unrepresentable> var0x, String var1, Object[] var2x) {
                        var0x.log(var1, var2x);
                     }
                  };
               case 340309674:
                  throw null;
               default:
                  throw null;
            }
         }

         private void _native_api_10(String var1, Object[] var2) {
            switch ((2320 * 2321 & 1) != 0 ? 909812111 : -1963059243) {
               case -1963059243:
                  Consumer var10000 = var0;
                  String var10001 = new String(new char[]{(char)(32501 ^ 32469), (char)('\ued74' ^ '\ued54')}).repeat(this.depth);
                  String var4 = String.format(var1, var2);
                  String var3 = var10001;
                  var10000.accept(var3 + var4);
                  return;
               case 909812111:
                  throw null;
               default:
                  throw null;
            }
         }

         private void _native_api_11(String var1) {
            switch ((5725 * 5726 & 1) != 0 ? 520951289 : 1588533448) {
               case 520951289:
                  throw null;
               case 1588533448:
                  Consumer var10000 = var0;
                  String var2 = new String(new char[]{(char)(5589 ^ 5621), (char)('긩' ^ '급')}).repeat(this.depth);
                  var10000.accept(var2 + var1);
                  return;
               default:
                  throw null;
            }
         }

         private static void _native_clinit_12() {
            _c_115ad0 = new String[6];
            _b_992ae2 = new byte[6][];
            _str_chunk_0();
            _sec_d0c4b5();
         }

         private static void _jvm_bridge_13(EventTracer var0x, String var1) {
            var0x.log(var1);
         }
      };
   }

   static EventTracer performanceTracer(StringBuilder var0) {
      return performanceTracer(var1 -> var0.append(var1).append("\n"));
   }

   static EventTracer performanceTracer(StringWriter var0) {
      return performanceTracer(var1 -> var0.append(var1).append("\n"));
   }

   static EventTracer performanceTracer(PrintStream var0) {
      return performanceTracer(var0::println);
   }

   static EventTracer performanceTracer(final Consumer<String> var0) {
      return new EventTracer() {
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
         public int depth;
         private static String[] _c_7e6286;
         private static byte[][] _b_e6fb5d;

         @Override
         public EventTracer.TracerDepth enter(String var1, String var2) {
            return this._native_api_9(var1, var2);
         }

         @Override
         public void log(String var1, Object... var2) {
            this._native_api_10(var1, var2);
         }

         @Override
         public void log(String var1) {
            this._native_api_11(var1);
         }

         private static void _sec_5d9a51() {
         }

         static {
            _native_clinit_12();
         }

         private static String _str_852c98(int var0x, int var1) {
            String var2 = _c_7e6286[var0x];
            switch (var2 != null ? -1526195335 : -1424172534) {
               case -1526195335:
                  return var2;
               case -1424172534:
                  byte[] var3 = _b_e6fb5d[var0x];
                  byte[] var4 = new byte[var3.length];
                  byte[] var5 = new byte[]{
                     -110,
                     -105,
                     70,
                     102,
                     -86,
                     -14,
                     -36,
                     47,
                     79,
                     -26,
                     55,
                     -23,
                     56,
                     -49,
                     -127,
                     -104,
                     -2,
                     -62,
                     4,
                     45,
                     -1,
                     -91,
                     84,
                     -90,
                     53,
                     -125,
                     -70,
                     62,
                     23,
                     -50,
                     42,
                     87
                  };
                  int var6 = 0;

                  while (true) {
                     switch (var6 < var3.length ? 1538724078 : -1847528467) {
                        case -1847528467:
                           String var7 = new String(var4, StandardCharsets.UTF_8);
                           _c_7e6286[var0x] = var7;
                           return var7;
                        case 1538724078:
                           var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                           var6++;
                           switch (647819522) {
                              case 647819522:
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
            _b_e6fb5d[0] = new byte[]{57, -108, -116, 28, 66, -28, 29, 89, -85, -66, -16, -110, -55, -35};
            _b_e6fb5d[1] = new byte[]{60, -103, -82, -114, 28, -8, 96, -57, -31, -3, -50, 15, -118, -55, 105, 96, 30, -53, -7, -59, 83, -65, -70, 66};
            _b_e6fb5d[2] = new byte[]{73, 58, -10, 48, 50, 77, 122, 123, -55};
            _b_e6fb5d[3] = new byte[]{65, 46, 40, -58, 54, 70, -79};
            _b_e6fb5d[4] = new byte[]{127, 56, 84, 96, 83};
            _b_e6fb5d[5] = new byte[]{27, 22, -117, 6, 35, 114};
         }

         private EventTracer.TracerDepth _native_api_9(String var1, final String var2) {
            switch ((3873 * 3874 & 1) != 0 ? -1175686605 : 1768741053) {
               case -1175686605:
                  throw null;
               case 1768741053:
                  _jvm_bridge_13(this, var1);
                  this.depth += 1554388746 ^ 1554388747;
                  return new EventTracer.TracerDepth() {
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
                     boolean result = false;
                     final long nanos = System.nanoTime();
                     private static String[] _c_d66f0;
                     private static byte[][] _b_f93584;

                     @Override
                     public void close() {
                        this._native_api_9();
                     }

                     @Override
                     public void result(boolean var1) {
                        this._native_api_10(var1);
                     }

                     private static void _sec_b44ae4() {
                     }

                     static {
                        _native_clinit_11();
                     }

                     private static String _str_a4b870(int var0x, int var1) {
                        String var2x = _c_d66f0[var0x];
                        switch (var2x != null ? 383914882 : -2024993542) {
                           case -2024993542:
                              byte[] var3 = _b_f93584[var0x];
                              byte[] var4 = new byte[var3.length];
                              byte[] var5 = new byte[]{
                                 92,
                                 80,
                                 87,
                                 -118,
                                 -114,
                                 -117,
                                 1,
                                 -22,
                                 54,
                                 -124,
                                 99,
                                 14,
                                 -30,
                                 52,
                                 -101,
                                 48,
                                 15,
                                 103,
                                 5,
                                 -50,
                                 -30,
                                 -6,
                                 28,
                                 43,
                                 66,
                                 -68,
                                 -13,
                                 13,
                                 22,
                                 -34,
                                 -125,
                                 57
                              };
                              int var6 = 0;

                              while (true) {
                                 switch (var6 < var3.length ? -809803410 : 1445108836) {
                                    case -809803410:
                                       var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                                       var6++;
                                       switch (960930844) {
                                          case 960930844:
                                             continue;
                                          default:
                                             throw null;
                                       }
                                    case 1445108836:
                                       String var7 = new String(var4, StandardCharsets.UTF_8);
                                       _c_d66f0[var0x] = var7;
                                       return var7;
                                    default:
                                       throw null;
                                 }
                              }
                           case 383914882:
                              return var2x;
                           default:
                              throw null;
                        }
                     }

                     private static void _str_chunk_0() {
                        _b_f93584[0] = new byte[]{65, 28, 27, -106, -48, -46, 70, -6, 100, -109, 34, 19, -91, 105};
                        _b_f93584[1] = new byte[]{
                           57, -108, 62, 4, -13, 75, 60, 100, 83, 85, 27, -114, -101, -8, -14, -82, 36, -92, 121, 64, -123, 42, 115, -87
                        };
                        _b_f93584[2] = new byte[]{-18, -3, 97, -70, 127, 52, 33, -40, -39};
                        _b_f93584[3] = new byte[]{-59, -65, -65, 76, 88, 105, -22};
                        _b_f93584[4] = new byte[]{-113, -76, -61, -22, 73};
                        _b_f93584[5] = new byte[]{20, 51, 99, -116, -58, -23};
                     }

                     private void _native_api_9() {
                        switch ((7240 * 7241 & 1) != 0 ? -374923430 : 1089024905) {
                           case -374923430:
                              throw null;
                           case 1089024905:
                              depth -= (5054677 ^ -5054676) + ((5054677 & -5054676) << 1);
                              long var1 = System.nanoTime() - this.nanos;
                              String var10000 = var2;
                              Object[] var10001 = new Object[219647609 ^ 219647608];
                              var10001[1539316540 ^ 1539316540] = this.result;
                              String var3 = String.format(var10000, var10001);
                              switch (var1 < (-7325707808234589726L ^ -7325707808235555934L) ? -974255650 : 1627617640) {
                                 case -974255650:
                                    var var5 = <VAR_NAMELESS_ENCLOSURE>;
                                    String var7 = new String(
                                       new char[]{
                                          (char)('턵' ^ '턐'),
                                          (char)(14476 ^ 14591),
                                          (char)('饦' ^ '饆'),
                                          (char)('뒫' ^ '듕'),
                                          (char)('逳' ^ '逖'),
                                          (char)(10979 ^ 10957),
                                          (char)('\ue141' ^ '\ue173'),
                                          (char)('꣪' ^ 'ꢌ'),
                                          (char)(26566 ^ 26598),
                                          (char)(16428 ^ 16473),
                                          (char)('뾴' ^ '뿇')
                                       }
                                    );
                                    Object[] var8 = new Object[1543920083 ^ 1543920081];
                                    var8[-22401883 + 22401883] = var3;
                                    var8[-216549605 + 216549606] = (double)var1 / 1000.0;
                                    _jvm_bridge_12(var5, var7, var8);
                                    switch (1895983482) {
                                       case 1895983482:
                                          return;
                                       default:
                                          throw null;
                                    }
                                 case 1627617640:
                                    var var4 = <VAR_NAMELESS_ENCLOSURE>;
                                    String var6 = new String(
                                       new char[]{
                                          (char)('웶' ^ '웓'),
                                          (char)(10241 ^ 10354),
                                          (char)('쳜' ^ '쳼'),
                                          (char)(10173 ^ 10179),
                                          (char)('貺' ^ '貟'),
                                          (char)(14449 ^ 14431),
                                          (char)('랯' ^ '랝'),
                                          (char)('\ud8d0' ^ '\ud8b6'),
                                          (char)('\uda12' ^ '\uda32'),
                                          (char)('\ue4b2' ^ '\ue4df'),
                                          (char)('뒃' ^ '듰')
                                       }
                                    );
                                    Object[] var10002 = new Object[-252774680 + 252774682];
                                    var10002[-169636178 + 169636178] = var3;
                                    var10002[(240977178 ^ -240977177) + ((240977178 & -240977177) << 1)] = (double)var1 / 1000000.0;
                                    _jvm_bridge_13(var4, var6, var10002);
                                    return;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     }

                     private void _native_api_10(boolean var1) {
                        switch ((2932 * 2933 & 1) != 0 ? -405991270 : 53269101) {
                           case -405991270:
                              throw null;
                           case 53269101:
                              this.result = var1;
                              return;
                           default:
                              throw null;
                        }
                     }

                     private static void _native_clinit_11() {
                        _c_d66f0 = new String[6];
                        _b_f93584 = new byte[6][];
                        _str_chunk_0();
                        _sec_b44ae4();
                     }

                     private static void _jvm_bridge_12(<unrepresentable> var0x, String var1, Object[] var2x) {
                        var0x.log(var1, var2x);
                     }

                     private static void _jvm_bridge_13(<unrepresentable> var0x, String var1, Object[] var2x) {
                        var0x.log(var1, var2x);
                     }
                  };
               default:
                  throw null;
            }
         }

         private void _native_api_10(String var1, Object[] var2) {
            switch ((6046 * 6047 & 1) != 0 ? -850135666 : 2102165080) {
               case -850135666:
                  throw null;
               case 2102165080:
                  Consumer var10000 = var0;
                  String var10001 = new String(new char[]{(char)('\uecbe' ^ '\uec9e'), (char)('鍋' ^ '鍫')}).repeat(this.depth);
                  String var4 = String.format(var1, var2);
                  String var3 = var10001;
                  var10000.accept(var3 + var4);
                  return;
               default:
                  throw null;
            }
         }

         private void _native_api_11(String var1) {
            switch ((3700 * 3701 & 1) != 0 ? 1492424188 : -1127730802) {
               case -1127730802:
                  Consumer var10000 = var0;
                  String var2 = new String(new char[]{(char)('깇' ^ '깧'), (char)(8393 ^ 8425)}).repeat(this.depth);
                  var10000.accept(var2 + var1);
                  return;
               case 1492424188:
                  throw null;
               default:
                  throw null;
            }
         }

         private static void _native_clinit_12() {
            _c_7e6286 = new String[6];
            _b_e6fb5d = new byte[6][];
            _str_chunk_0();
            _sec_5d9a51();
         }

         private static void _jvm_bridge_13(EventTracer var0x, String var1) {
            var0x.log(var1);
         }
      };
   }

   EventTracer.TracerDepth enter(String var1, String var2);

   default EventTracer.TracerDepth enter(String var1, Object var2, String var3) {
      return this.enter(String.format(var1, var2), var3);
   }

   void log(String var1, Object... var2);

   void log(String var1);

   default EventTracer.TimingScope timing(final String var1, final Object... var2) {
      return new EventTracer.TimingScope() {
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
         final long nanos = System.nanoTime();
         private static String[] _c_ad6d1;
         private static byte[][] _b_4d7fcc;

         @Override
         public void close() {
            this._native_api_6();
         }

         private static void _sec_f4ae61() {
         }

         static {
            _native_clinit_7();
         }

         private static String _str_c4b423(int var0, int var1x) {
            String var2x = _c_ad6d1[var0];
            switch (var2x != null ? -1844437001 : -437241688) {
               case -1844437001:
                  return var2x;
               case -437241688:
                  byte[] var3 = _b_4d7fcc[var0];
                  byte[] var4 = new byte[var3.length];
                  byte[] var5 = new byte[]{
                     -66,
                     -73,
                     -42,
                     -51,
                     88,
                     -121,
                     -61,
                     117,
                     -22,
                     -10,
                     -72,
                     -5,
                     -85,
                     126,
                     -89,
                     -11,
                     -16,
                     -100,
                     51,
                     111,
                     111,
                     123,
                     86,
                     -1,
                     85,
                     -36,
                     124,
                     -89,
                     -4,
                     30,
                     -44,
                     68
                  };
                  int var6 = 0;

                  while (true) {
                     switch (var6 < var3.length ? -2137235210 : 886049012) {
                        case -2137235210:
                           var4[var6] = (byte)(var3[var6] ^ var1x >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                           var6++;
                           switch (-1673860363) {
                              case -1673860363:
                                 continue;
                              default:
                                 throw null;
                           }
                        case 886049012:
                           String var7 = new String(var4, StandardCharsets.UTF_8);
                           _c_ad6d1[var0] = var7;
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
            _b_4d7fcc[0] = new byte[]{115, 82, 46, -108, -42, 119, 48, 32, 104, 72, 77, -93, 60, -118};
            _b_4d7fcc[1] = new byte[]{87, 24, 10, 6, -87, 44, 75, -66, 3, 76, 117, 62, 94, -39, 123, 46, 87, 52, -6, -92, -124, -64, -116, 56};
            _b_4d7fcc[2] = new byte[]{-79, -33, 86, -72, 20, -3, 85, 2, -72};
            _b_4d7fcc[3] = new byte[]{-54, 79, -117, 78, 99, 114, -99};
            _b_4d7fcc[4] = new byte[]{-105, -99, -10, -24, 101};
            _b_4d7fcc[5] = new byte[]{31, -114, 40, -114, -7, -65};
         }

         private void _native_api_6() {
            switch ((7196 * 7197 & 1) != 0 ? -1444561376 : -785029523) {
               case -1444561376:
                  throw null;
               case -785029523:
                  long var1x = System.nanoTime() - this.nanos;
                  String var3 = String.format(var1, var2);
                  switch (var1x < (3127746597631292034L ^ 3127746597630292162L) ? -1115966539 : -1952846301) {
                     case -1952846301:
                        EventTracer var4 = EventTracer.this;
                        String var5 = new String(
                           new char[]{
                              (char)('\ue78b' ^ '\ue7ae'),
                              (char)('蔗' ^ '蕤'),
                              (char)('햊' ^ '햪'),
                              (char)(9673 ^ 9655),
                              (char)(25851 ^ 25822),
                              (char)('셝' ^ '셳'),
                              (char)(22277 ^ 22327),
                              (char)(13544 ^ 13454),
                              (char)(18180 ^ 18212),
                              (char)('鈐' ^ '鉽'),
                              (char)(23743 ^ 23756)
                           }
                        );
                        Object[] var6 = new Object[-127266015 + 127266017];
                        var6[-22593461 ^ -22593461] = var3;
                        var6[938282794 ^ 938282795] = (double)var1x / 1000000.0;
                        var4.log(var5, var6);
                        return;
                     case -1115966539:
                        EventTracer var10000 = EventTracer.this;
                        String var10001 = new String(
                           new char[]{
                              (char)('\ue22c' ^ '\ue209'),
                              (char)(30522 ^ 30537),
                              (char)('须' ^ '顛'),
                              (char)('숊' ^ '쉴'),
                              (char)(17248 ^ 17221),
                              (char)('ꚠ' ^ 'Ꚏ'),
                              (char)('\ue72d' ^ '\ue71f'),
                              (char)(8472 ^ 8574),
                              (char)('긕' ^ '긵'),
                              (char)(11902 ^ 11787),
                              (char)(13917 ^ 13870)
                           }
                        );
                        Object[] var10002 = new Object[(40979310 ^ -40979308) + ((40979310 & -40979308) << 1)];
                        var10002[-154914127 + 154914127] = var3;
                        var10002[(13279888 ^ -13279887) + ((13279888 & -13279887) << 1)] = (double)var1x / 1000.0;
                        var10000.log(var10001, var10002);
                        switch (-1551874962) {
                           case -1551874962:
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

         private static void _native_clinit_7() {
            _c_ad6d1 = new String[6];
            _b_4d7fcc = new byte[6][];
            _str_chunk_0();
            _sec_f4ae61();
         }
      };
   }

   public interface TimingScope extends AutoCloseable {
      @Override
      void close();
   }

   public interface TracerDepth extends AutoCloseable {
      @Override
      void close();

      void result(boolean var1);
   }
}
