package t.me.bruhstudio.bruhfunmenu.command.argument;

import dev.by1337.cmd.Argument;
import dev.by1337.cmd.ArgumentMap;
import dev.by1337.cmd.CommandMsgError;
import dev.by1337.cmd.CommandReader;
import dev.by1337.cmd.SuggestionsList;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

public class ArgumentParamsMap<C> extends Argument<C, Map<String, String>> {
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
   private static String[] _c_d9b032;
   private static byte[][] _b_c405e0;

   public ArgumentParamsMap(String var1) {
      super(var1);
   }

   public void parse(C var1, CommandReader var2, ArgumentMap var3) throws CommandMsgError {
      this._native_api_13((C)var1, var2, var3);
   }

   public void suggest(C var1, CommandReader var2, SuggestionsList var3, ArgumentMap var4) throws CommandMsgError {
      this._native_api_14((C)var1, var2, var3, var4);
   }

   public boolean allowAsync() {
      return this._native_api_15();
   }

   public boolean compilable() {
      return this._native_api_16();
   }

   public static Map<String, String> parse(String var0) {
      return _native_api_17(var0);
   }

   private static int readString(String var0, int var1, StringBuilder var2) {
      return _native_api_18(var0, var1, var2);
   }

   public static String escape(String var0) {
      return _native_api_19(var0);
   }

   private static void _sec_289204() {
   }

   static {
      _native_clinit_20();
   }

   private static String _str_e79319(int var0, int var1) {
      String var2 = _c_d9b032[var0];
      switch (var2 != null ? 2089329059 : 583779216) {
         case 583779216:
            byte[] var3 = _b_c405e0[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               100,
               -69,
               31,
               102,
               -25,
               79,
               -47,
               44,
               -114,
               114,
               -111,
               -44,
               48,
               48,
               107,
               -68,
               -98,
               -38,
               -102,
               29,
               117,
               -49,
               -120,
               -9,
               117,
               112,
               109,
               -39,
               -109,
               -64,
               67,
               -56
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 1644015479 : -2058644149) {
                  case -2058644149:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_d9b032[var0] = var7;
                     return var7;
                  case 1644015479:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-1197317667) {
                        case -1197317667:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case 2089329059:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_c405e0[0] = new byte[]{-82, 3, 41, 45, 23, -22, -31, 111, 49, -41, -80, -127, -58, -120, 89};
      _b_c405e0[1] = new byte[]{-60, 95, 27, -70, 4, -66, -34, -4, 97, -51, -104, 9, -54, -59};
      _b_c405e0[2] = new byte[]{125, -30, 80, 20, -26, 18, -54, 94, -105, 62, -49, -88, 53, 97, 36, -34, -55, -124, -64, 111, 110, -126, -63, -119};
      _b_c405e0[3] = new byte[]{33, -43, -103, -18, -31, 51, 65, -90, -106};
      _b_c405e0[4] = new byte[]{-34, -85, -13, 92, 18, 82, 62};
      _b_c405e0[5] = new byte[]{-40, -50, 61, 55, 79};
      _b_c405e0[6] = new byte[]{109, -32, 114, -100, -18, 21};
   }

   private void _native_api_13(C var1, CommandReader var2, ArgumentMap var3) {
      switch ((10 * 11 & 1) != 0 ? -1241095110 : 1446880966) {
         case -1241095110:
            throw null;
         case 1446880966:
            String var4 = _jvm_bridge_21(var2);
            int var5 = _jvm_bridge_22(var2);
            switch (var5 < var4.length() ? 462736758 : -549177449) {
               case 462736758:
                  _jvm_bridge_24(var3, this.name, _jvm_bridge_23(var4.substring(var5)));
                  _jvm_bridge_25(var2, var4.length());
               case -549177449:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private void _native_api_14(C var1, CommandReader var2, SuggestionsList var3, ArgumentMap var4) {
      switch ((4281 * 4282 & 1) != 0 ? 214496195 : -1262530106) {
         case -1262530106:
            _jvm_bridge_27(var2, _jvm_bridge_26(var2));
            return;
         case 214496195:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_15() {
      switch ((6319 * 6320 & 1) != 0 ? 1203856946 : -743065553) {
         case -743065553:
            return (((252704700 ^ -252704699) + ((252704700 & -252704699) << 1)) != 0);
         case 1203856946:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_16() {
      switch ((558 * 559 & 1) != 0 ? -1210928946 : 200657562) {
         case -1210928946:
            throw null;
         case 200657562:
            return ((453868826 ^ 453868827) != 0);
         default:
            throw null;
      }
   }

   private static Map<String, String> _native_api_17(String var0) {
      switch ((7728 * 7729 & 1) != 0 ? 641731588 : -225108358) {
         case -225108358:
            HashMap var1 = new HashMap();
            int var2 = (254637670 ^ -254637670) + ((254637670 & -254637670) << 1);
            int var3 = var0.length();
            StringBuilder var4 = new StringBuilder();

            while (true) {
               switch (var2 < var3 ? 31620066 : 1594130190) {
                  case 31620066:
                     int var5 = _jvm_bridge_28(var0, var2, var4);
                     String var6 = var4.toString();
                     var4.setLength((186153275 ^ -186153275) + ((186153275 & -186153275) << 1));
                     switch (var5 < var3 ? -1332087762 : -146908528) {
                        case -1332087762:
                           switch (var0.charAt(var5) != -154262548 + 154262609 ? 1347678983 : 1098341934) {
                              case 1098341934:
                                 var2 = _jvm_bridge_29(var0, ++var5, var4);
                                 String var7 = var4.toString();
                                 var4.setLength((199701353 ^ -199701353) + ((199701353 & -199701353) << 1));
                                 var1.put(var6, var7);
                                 switch (var2 < var3 ? 1652440679 : -1923281979) {
                                    case 1652440679:
                                       switch (var0.charAt(var2) != -41912738 + 41912782 ? -1267564890 : 922519450) {
                                          case -1267564890:
                                             throw new IllegalArgumentException(
                                                new String(
                                                      new char[]{
                                                         (char)('볬' ^ '벩'),
                                                         (char)('\ued41' ^ '\ued39'),
                                                         (char)(4432 ^ 4384),
                                                         (char)(14858 ^ 14959),
                                                         (char)(7296 ^ 7395),
                                                         (char)(25929 ^ 25917),
                                                         (char)('띺' ^ '뜟'),
                                                         (char)('퍃' ^ '팧'),
                                                         (char)('챂' ^ '챢'),
                                                         (char)(23667 ^ 23636),
                                                         (char)('鏡' ^ '鏍'),
                                                         (char)(24736 ^ 24711),
                                                         (char)('鼰' ^ '鼐'),
                                                         (char)(7375 ^ 7342),
                                                         (char)(11688 ^ 11740),
                                                         (char)('쌩' ^ '쌉')
                                                      }
                                                   )
                                                   + var2
                                             );
                                          case 922519450:
                                             var2++;
                                             break;
                                          default:
                                             throw null;
                                       }
                                    case -1923281979:
                                       switch (-2074920461) {
                                          case -2074920461:
                                             continue;
                                          default:
                                             throw null;
                                       }
                                    default:
                                       throw null;
                                 }
                              case 1347678983:
                                 break;
                              default:
                                 throw null;
                           }
                        case -146908528:
                           throw new IllegalArgumentException(
                              new String(
                                    new char[]{
                                       (char)(23480 ^ 23549),
                                       (char)(32705 ^ 32697),
                                       (char)('떱' ^ '뗁'),
                                       (char)(14897 ^ 14932),
                                       (char)(14949 ^ 14854),
                                       (char)(8332 ^ 8440),
                                       (char)(26664 ^ 26701),
                                       (char)(7299 ^ 7399),
                                       (char)(19239 ^ 19207),
                                       (char)(26216 ^ 26191),
                                       (char)('ꠖ' ^ '꠫'),
                                       (char)('쟺' ^ '쟝'),
                                       (char)(11359 ^ 11391),
                                       (char)(17231 ^ 17198),
                                       (char)(9731 ^ 9847),
                                       (char)('쒞' ^ '쒾')
                                    }
                                 )
                                 + var5
                           );
                        default:
                           throw null;
                     }
                  case 1594130190:
                     return var1;
                  default:
                     throw null;
               }
            }
         case 641731588:
            throw null;
         default:
            throw null;
      }
   }

   private static int _native_api_18(String var0, int var1, StringBuilder var2) {
   }

   private static String _native_api_19(String var0) {
      switch ((8909 * 8910 & 1) != 0 ? -1375710812 : -320540762) {
         case -1375710812:
            throw null;
         case -320540762:
            StringBuilder var1 = new StringBuilder();
            int var2 = -1959395262 ^ -1959395262;

            while (true) {
               switch (var2 < var0.length() ? 545058162 : -350884935) {
                  case -350884935:
                     return var1.toString();
                  case 545058162:
                     char var3 = var0.charAt(var2);
                     label46:
                     switch (var3) {
                        case '\t':
                           var1.append(new String(new char[]{(char)(15707 ^ 15623), (char)('葹' ^ '萍')}));
                           switch (-867531308) {
                              case -867531308:
                                 break label46;
                              default:
                                 throw null;
                           }
                        case '\n':
                           var1.append(new String(new char[]{(char)(7448 ^ 7492), (char)(22896 ^ 22814)}));
                           switch (-1702727647) {
                              case -1702727647:
                                 break label46;
                              default:
                                 throw null;
                           }
                        case '\r':
                           var1.append(new String(new char[]{(char)('꿐' ^ '꾌'), (char)('\ue009' ^ '\ue07b')}));
                           switch (-248530310) {
                              case -248530310:
                                 break label46;
                              default:
                                 throw null;
                           }
                        case '"':
                           var1.append(new String(new char[]{(char)('ꆍ' ^ 'ꇑ'), (char)('鹈' ^ '鹪')}));
                           switch (555669630) {
                              case 555669630:
                                 break label46;
                              default:
                                 throw null;
                           }
                        case '\\':
                           var1.append(new String(new char[]{(char)('뱻' ^ '밧'), (char)('ꎷ' ^ 'ꏫ')}));
                           switch (1011463233) {
                              case 1011463233:
                                 break label46;
                              default:
                                 throw null;
                           }
                        default:
                           var1.append(var3);
                     }

                     var2++;
                     switch (13917692) {
                        case 13917692:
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

   private static void _native_clinit_20() {
      _c_d9b032 = new String[7];
      _b_c405e0 = new byte[7][];
      _str_chunk_0();
      _sec_289204();
   }

   private static String _jvm_bridge_21(CommandReader var0) {
      return var0.src();
   }

   private static int _jvm_bridge_22(CommandReader var0) {
      return var0.ridx();
   }

   private static Map _jvm_bridge_23(String var0) {
      return parse(var0);
   }

   private static Object _jvm_bridge_24(ArgumentMap var0, String var1, Object var2) {
      return var0.put(var1, var2);
   }

   private static void _jvm_bridge_25(CommandReader var0, int var1) {
      var0.ridx(var1);
   }

   private static int _jvm_bridge_26(CommandReader var0) {
      return var0.length();
   }

   private static void _jvm_bridge_27(CommandReader var0, int var1) {
      var0.ridx(var1);
   }

   private static int _jvm_bridge_28(String var0, int var1, StringBuilder var2) {
      return readString(var0, var1, var2);
   }

   private static int _jvm_bridge_29(String var0, int var1, StringBuilder var2) {
      return readString(var0, var1, var2);
   }
}
