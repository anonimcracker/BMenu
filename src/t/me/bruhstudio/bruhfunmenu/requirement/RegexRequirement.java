package t.me.bruhstudio.bruhfunmenu.requirement;

import dev.by1337.plc.PlaceholderApplier;
import dev.by1337.yaml.YamlValue;
import java.nio.charset.StandardCharsets;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import t.me.bruhstudio.bruhfunmenu.command.ExecuteContext;
import t.me.bruhstudio.bruhfunmenu.command.PlayerContext;
import t.me.bruhstudio.bruhfunmenu.handler.trace.EventTracer;

public class RegexRequirement implements Requirement {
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
   private final boolean not;
   private final String regex;
   private final String input;
   private final Pattern pattern;
   private static String[] _c_89675b;
   private static byte[][] _b_68f738;

   public RegexRequirement(boolean var1, String var2, String var3) {
      this.not = var1;
      this.regex = var2;
      this.input = var3;
      this.pattern = Pattern.compile(var2);
   }

   @Override
   public boolean test(PlayerContext var1, PlaceholderApplier var2) {
      return this._native_api_15(var1, var2);
   }

   @Nullable
   @Override
   public Requirement compile() {
      return this._native_api_16();
   }

   @Override
   public YamlValue encode() {
      return this._native_api_17();
   }

   @NotNull
   @Override
   public String toString() {
      return this._native_api_18();
   }

   private static PlaceholderApplier _lambda_bridge_6() {
      return _jvm_bridge_20();
   }

   private static void _sec_a6781f() {
   }

   static {
      _native_clinit_21();
   }

   private static Requirement _f_5ed71() {
      return TRUE;
   }

   private static Requirement _f_b7a26e() {
      return FALSE;
   }

   private static String _str_48ecec(int var0, int var1) {
      String var2 = _c_89675b[var0];
      switch (var2 != null ? 931926595 : 188073764) {
         case 188073764:
            byte[] var3 = _b_68f738[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               70,
               -62,
               -17,
               115,
               98,
               -87,
               -74,
               28,
               -4,
               52,
               -31,
               35,
               -6,
               -74,
               115,
               97,
               -79,
               -103,
               -14,
               103,
               31,
               -62,
               72,
               -55,
               -29,
               -92,
               76,
               -33,
               -45,
               -105,
               -66,
               -105
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 997348982 : -212784666) {
                  case -212784666:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_89675b[var0] = var7;
                     return var7;
                  case 997348982:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (1965514268) {
                        case 1965514268:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case 931926595:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_68f738[0] = new byte[]{92, 60, -120, 80, 59, 66, -38, 51, -87, -111, -117, 1, -70, 89};
      _b_68f738[1] = new byte[]{2, 66, -84, -62, 62, 45, -95, -83, -72, -95, -77, -100, -94, 62, 48, -64, -69, 30, -92, -42, 89, 86, 13, 116};
      _b_68f738[2] = new byte[]{-52, -46, -14, 124, -85, -85, -67, 17, 43};
      _b_68f738[3] = new byte[]{-35, -60, 45, -118, -74, -94, 119};
      _b_68f738[4] = new byte[]{-40, -20, 82, 44, -24};
      _b_68f738[5] = new byte[]{-92, -58, -114, 74, -128, -84};
   }

   private boolean _native_api_15(PlayerContext var1, PlaceholderApplier var2) {
      switch ((6130 * 6131 & 1) != 0 ? 1227990226 : -1728853394) {
         case -1728853394:
            String var3 = var2.setPlaceholders(this.input);
            Matcher var4 = this.pattern.matcher(var3);

            int var5 = switch (this.not != var4.find() ? -1899704288 : -617760129) {
               case -1899704288 -> {
                  yield -48681419 + 48681420;
                  switch (-1948967483) {
                     case -1948967483:
                     default:
                        throw null;
                  }
               }
               case -617760129 -> (244614353 ^ -244614353) + ((244614353 & -244614353) << 1);
               default -> throw null;
            };
            switch (this.not ? -1114729117 : 2049171700) {
               case -1114729117:
                  EventTracer var7 = var1.tracer();
                  String var8 = new String(
                     new char[]{
                        (char)(29403 ^ 29362),
                        (char)('鲹' ^ '鳟'),
                        (char)(32116 ^ 32084),
                        (char)('뀃' ^ '뀤'),
                        (char)('ꄥ' ^ 'ꄄ'),
                        (char)('얣' ^ '엑'),
                        (char)('\ue5cb' ^ '\ue5ae'),
                        (char)(10381 ^ 10474),
                        (char)('鵃' ^ '鴦'),
                        (char)('靵' ^ '霍'),
                        (char)('ힶ' ^ '힖'),
                        (char)('\ud8f5' ^ '\ud8d0'),
                        (char)(7191 ^ 7268),
                        (char)(27410 ^ 27445),
                        (char)('ꖠ' ^ 'ꖀ'),
                        (char)(16258 ^ 16303),
                        (char)('볲' ^ '볌'),
                        (char)(17814 ^ 17846),
                        (char)(9860 ^ 9889),
                        (char)(17903 ^ 17820)
                     }
                  );
                  Object[] var9 = new Object[-1324129244 ^ -1324129242];
                  var9[-1413278442 ^ -1413278442] = var3;
                  var9[-1462288705 ^ -1462288706] = Boolean.valueOf((boolean)var5);
                  var7.log(var8, var9);
                  switch (-1488627011) {
                     case -1488627011:
                        return (boolean)var5;
                     default:
                        throw null;
                  }
               case 2049171700:
                  EventTracer var6 = var1.tracer();
                  String var10001 = new String(
                     new char[]{
                        (char)(23430 ^ 23535),
                        (char)('軤' ^ '躂'),
                        (char)(17318 ^ 17286),
                        (char)(9657 ^ 9630),
                        (char)(10618 ^ 10504),
                        (char)(22325 ^ 22352),
                        (char)('퓁' ^ '풦'),
                        (char)(17385 ^ 17292),
                        (char)('\udc68' ^ '\udc10'),
                        (char)(25965 ^ 25933),
                        (char)(18401 ^ 18372),
                        (char)('ꏬ' ^ 'ꎟ'),
                        (char)('\ueaed' ^ '\ueaca'),
                        (char)(9600 ^ 9632),
                        (char)('빅' ^ '빨'),
                        (char)('괢' ^ '괜'),
                        (char)('鎸' ^ '鎘'),
                        (char)(10342 ^ 10307),
                        (char)(10515 ^ 10592)
                     }
                  );
                  Object[] var10002 = new Object[-824234608 ^ -824234606];
                  var10002[-267604049 + 267604049] = var3;
                  var10002[-255255400 + 255255401] = Boolean.valueOf((boolean)var5);
                  var6.log(var10001, var10002);
                  return (boolean)var5;
               default:
                  throw null;
            }
         case 1227990226:
            throw null;
         default:
            throw null;
      }
   }

   private Requirement _native_api_16() {
      switch ((8000 * 8001 & 1) != 0 ? 1214912249 : -2017475732) {
         case -2017475732:
            switch (!this.input.contains(new String(new char[]{(char)(24810 ^ 24721)})) ? -1211198137 : 2079242013) {
               case -1211198137:
                  switch (!this.input.contains(new String(new char[]{(char)(18058 ^ 18095)})) ? -786421296 : 1067088407) {
                     case -786421296:
                        return switch (_jvm_bridge_23(this, (ExecuteContext)null, _jvm_bridge_22()) ? -1438511766 : -1355641584) {
                           case -1438511766 -> {
                              yield _jvm_bridge_24();
                              switch (408523125) {
                                 case 408523125:
                                 default:
                                    throw null;
                              }
                           }
                           case -1355641584 -> _jvm_bridge_25();
                           default -> throw null;
                        };
                     case 1067088407:
                        break;
                     default:
                        throw null;
                  }
               case 2079242013:
                  return null;
               default:
                  throw null;
            }
         case 1214912249:
            throw null;
         default:
            throw null;
      }
   }

   private YamlValue _native_api_17() {
      switch ((5665 * 5666 & 1) != 0 ? 1758710642 : 1086916493) {
         case 1086916493:
            return _jvm_bridge_27(_jvm_bridge_26(this));
         case 1758710642:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_18() {
      switch ((2706 * 2707 & 1) != 0 ? 2096982421 : -1508540324) {
         case -1508540324:
            String var3 = this.input;
            String var2 = this.regex;
            String var1 = var2 + new String(new char[]{(char)('둞' ^ '둾')}) + var3;

            return switch (this.not ? -2451859 : 1594146668) {
               case -2451859 -> {
                  yield new String(
                        new char[]{
                           (char)(4156 ^ 4125),
                           (char)('햢' ^ '헐'),
                           (char)('젍' ^ '졨'),
                           (char)(16257 ^ 16358),
                           (char)('鑞' ^ '鐻'),
                           (char)('躜' ^ '軤'),
                           (char)(15975 ^ 15943)
                        }
                     )
                     + var1;
                  switch (-1951283733) {
                     case -1951283733:
                     default:
                        throw null;
                  }
               }
               case 1594146668 -> new String(
                  new char[]{
                     (char)(30176 ^ 30098),
                     (char)(13820 ^ 13721),
                     (char)('\udc1b' ^ '\udc7c'),
                     (char)(26858 ^ 26767),
                     (char)(28765 ^ 28709),
                     (char)('\ue8bd' ^ '\ue89d')
                  }
               )
               + var1;
               default -> throw null;
            };
         case 2096982421:
            throw null;
         default:
            throw null;
      }
   }

   private static String _native_api_19(String var0) {
      switch ((2838 * 2839 & 1) != 0 ? 400476758 : -780680965) {
         case -780680965:
            return var0;
         case 400476758:
            throw null;
         default:
            throw null;
      }
   }

   private static PlaceholderApplier _jvm_bridge_20() {
      return var0 -> _native_api_19(var0);
   }

   private static void _native_clinit_21() {
      _c_89675b = new String[6];
      _b_68f738 = new byte[6][];
      _str_chunk_0();
      _sec_a6781f();
   }

   private static PlaceholderApplier _jvm_bridge_22() {
      return _lambda_bridge_6();
   }

   private static boolean _jvm_bridge_23(RegexRequirement var0, PlayerContext var1, PlaceholderApplier var2) {
      return var0.test(var1, var2);
   }

   private static Requirement _jvm_bridge_24() {
      return _f_5ed71();
   }

   private static Requirement _jvm_bridge_25() {
      return _f_b7a26e();
   }

   private static String _jvm_bridge_26(RegexRequirement var0) {
      return var0.toString();
   }

   private static YamlValue _jvm_bridge_27(Object var0) {
      return YamlValue.wrap(var0);
   }
}
