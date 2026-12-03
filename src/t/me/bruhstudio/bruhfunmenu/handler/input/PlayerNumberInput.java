package t.me.bruhstudio.bruhfunmenu.handler.input;

import dev.by1337.plc.PlaceholderApplier;
import dev.by1337.yaml.codec.RecordYamlCodecBuilder;
import dev.by1337.yaml.codec.YamlCodec;
import dev.by1337.yaml.codec.RecordYamlCodecBuilder.Function3;
import java.nio.charset.StandardCharsets;
import java.text.DecimalFormat;
import java.util.UUID;
import java.util.function.Consumer;
import java.util.function.Function;
import org.bukkit.plugin.Plugin;
import t.me.bruhstudio.bruhfunmenu.BruhFunMenu;
import t.me.bruhstudio.bruhfunmenu.command.Commands;
import t.me.bruhstudio.bruhfunmenu.command.ExecuteContext;
import t.me.bruhstudio.bruhfunmenu.command.PlayerContext;
import t.me.bruhstudio.bruhfunmenu.handler.MenuEventHandler;
import t.me.bruhstudio.bruhfunmenu.handler.trace.EventTracer;
import t.me.bruhstudio.bruhfunmenu.listener.PlayerInputListener;
import t.me.bruhstudio.bruhfunmenu.loader.MenuLoader;
import t.me.bruhstudio.bruhfunmenu.menu.Menu;
import t.me.bruhstudio.bruhfunmenu.util.math.FastExpressionParser;

public class PlayerNumberInput implements MenuEventHandler {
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
   private static final DecimalFormat df = new DecimalFormat(_str_caf954(1, -544510588));
   public static final YamlCodec<PlayerNumberInput> CODEC = RecordYamlCodecBuilder.mapOf(
      _lambda_bridge_8(),
      YamlCodec.STRING.fieldOf(_str_caf954(2, 2111015651), _lambda_bridge_9()),
      Commands.CODEC.fieldOf(_str_caf954(3, -1692743058), _lambda_bridge_10()),
      Commands.CODEC.fieldOf(_str_caf954(4, 962743331), _lambda_bridge_11())
   );
   private final String param;
   private final Commands on_pass;
   private final Commands on_failed;
   private static String[] _c_d7c996 = new String[11];
   private static byte[][] _b_74071a = new byte[11][];

   public PlayerNumberInput(String var1, Commands var2, Commands var3) {
      this.param = var1;
      this.on_pass = var2;
      this.on_failed = var3;
   }

   @Override
   public boolean test(PlayerContext var1, PlaceholderApplier var2) {
      return this._native_api_18(var1, var2);
   }

   static {
      _str_chunk_0();
      _sec_e7a53e();
   }

   private static Consumer _lambda_bridge_7(PlayerNumberInput var0, Menu var1) {
      switch ((8027 * 8028 & 1) != 0 ? -747063946 : 347243209) {
         case -747063946:
            throw null;
         case 347243209:
            return _jvm_bridge_23(var0, var1);
         default:
            throw null;
      }
   }

   private static Function3 _lambda_bridge_8() {
      return _jvm_bridge_24();
   }

   private static Function _lambda_bridge_9() {
      return _jvm_bridge_25();
   }

   private static Function _lambda_bridge_10() {
      return _jvm_bridge_26();
   }

   private static Function _lambda_bridge_11() {
      return _jvm_bridge_27();
   }

   private static void _sec_e7a53e() {
   }

   private static DecimalFormat _f_f57bb2() {
      return df;
   }

   private static String _str_caf954(int var0, int var1) {
      String var2 = _c_d7c996[var0];
      switch (var2 != null ? -120387552 : 919220248) {
         case -120387552:
            return var2;
         case 919220248:
            byte[] var3 = _b_74071a[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -97,
               16,
               87,
               -1,
               -75,
               -67,
               29,
               74,
               -98,
               -122,
               -127,
               -112,
               -45,
               -112,
               65,
               -104,
               114,
               48,
               -36,
               -30,
               96,
               125,
               48,
               -50,
               83,
               21,
               -48,
               -42,
               -88,
               83,
               2,
               -36
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 1472826892 : -1276948855) {
                  case -1276948855:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_d7c996[var0] = var7;
                     return var7;
                  case 1472826892:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-1536809951) {
                        case -1536809951:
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
      _b_74071a[0] = new byte[]{
         3,
         86,
         -113,
         -98,
         20,
         -3,
         -48,
         126,
         34,
         -9,
         95,
         -71,
         122,
         -54,
         -36,
         -65,
         -49,
         112,
         2,
         -41,
         -63,
         60,
         -29,
         -81,
         -14,
         72,
         77,
         -30,
         14,
         28,
         -55,
         -4,
         62,
         82,
         -117,
         -36,
         17,
         -10,
         -127,
         43,
         31,
         -58,
         79,
         -91,
         122,
         -46,
         -112,
         -7,
         -50,
         118,
         4,
         -125,
         -22,
         33,
         -8,
         -25,
         -35,
         78,
         3,
         -38,
         5,
         19,
         -54,
         -67,
         39,
         82,
         -97,
         -39,
         20,
         -3,
         -127
      };
      _b_74071a[1] = new byte[]{56, 83, -1, 3};
      _b_74071a[2] = new byte[]{12, -5, -10, -29, 59};
      _b_74071a[3] = new byte[]{-98, -76, 18, 20, -70, 4, 116};
      _b_74071a[4] = new byte[]{-45, 50, 106, -96, -9, -104, 19, 22, -39};
      _b_74071a[5] = new byte[]{117, -106, -103, -52, 28, 46, -40, 117, 59, 91, 66, -94, 99, 7};
      _b_74071a[6] = new byte[]{0, 124, -46, 98, 50, -43, -52, -41, 1, -1, 21, 3, 80, -12, -60, 21, -93, 91, 76, 127, -3, 5, -77, 95};
      _b_74071a[7] = new byte[]{-122, -62, 29, -104, -17, 125, 65, 47, -38};
      _b_74071a[8] = new byte[]{5, 71, 59, 42, 96, -25, 114};
      _b_74071a[9] = new byte[]{89, -72, 123, 80, 103};
      _b_74071a[10] = new byte[]{-38, 28, -76, -8, -16, -80};
   }

   private boolean _native_api_18(PlayerContext var1, PlaceholderApplier var2) {
      if ((2449 * 2450 & 1) != 0) {
         throw null;
      } else {
         ExecuteContext var3 = (ExecuteContext)var1;

         try (EventTracer.TracerDepth var4 = _jvm_bridge_28(var3)
               .enter(
                  new String(
                     new char[]{
                        (char)(21839 ^ 21798),
                        (char)('鼵' ^ '齛'),
                        (char)(31352 ^ 31240),
                        (char)('탲' ^ '킇'),
                        (char)(19265 ^ 19253),
                        (char)(14126 ^ 14193),
                        (char)('윍' ^ '읮'),
                        (char)(31505 ^ 31609),
                        (char)(23004 ^ 22973),
                        (char)('윽' ^ '읉'),
                        (char)(14823 ^ 14791),
                        (char)('賏' ^ '貴')
                     }
                  ),
                  new String(
                     new char[]{
                        (char)(29028 ^ 28953),
                        (char)('趾' ^ '趞'),
                        (char)('駃' ^ '駮'),
                        (char)('\ue839' ^ '\ue807'),
                        (char)('ꁧ' ^ 'ꁇ'),
                        (char)('菍' ^ '菨'),
                        (char)(6963 ^ 6976)
                     }
                  )
               )) {
            if (_jvm_bridge_29(var3.menu.loader()) instanceof BruhFunMenu var5) {
               var4.result(((-52522396 + 52522397) != 0));
               Menu var9 = var3.menu;
               _jvm_bridge_32(_jvm_bridge_30(var5), var3.menu.viewer().getUniqueId(), _jvm_bridge_31(this, var9));
            } else {
               var3.tracer.log(_str_caf954(0, 1102917320));
               _jvm_bridge_33(var3.menu.loader()).getSLF4JLogger().error(_str_caf954(0, 1102917320));
               var4.result(((-1655662849 ^ -1655662849) != 0));
            }
         }

         return ((295176472 ^ 295176473) != 0);
      }
   }

   private void _native_api_19(Menu var1, String var2) {
      if ((1860 * 1861 & 1) != 0) {
         throw null;
      } else {
         ExecuteContext var3 = _jvm_bridge_34(var1);

         try (EventTracer.TracerDepth var4 = var3.tracer
               .enter(
                  new String(
                     new char[]{
                        (char)('\ue761' ^ '\ue708'),
                        (char)('责' ^ '赍'),
                        (char)(6333 ^ 6349),
                        (char)('ꢼ' ^ '\ua8c9'),
                        (char)('궙' ^ '귭'),
                        (char)('\udbe7' ^ '\udbb8'),
                        (char)(7754 ^ 7721),
                        (char)(22168 ^ 22256),
                        (char)(20185 ^ 20152),
                        (char)('퐰' ^ '푄'),
                        (char)(21171 ^ 21147),
                        (char)(5118 ^ 5083),
                        (char)(22676 ^ 22759),
                        (char)('헎' ^ '헧'),
                        (char)('\udea4' ^ '\ude84'),
                        (char)('딻' ^ '땀')
                     }
                  ),
                  var2,
                  new String(
                     new char[]{
                        (char)(26725 ^ 26648),
                        (char)(15492 ^ 15524),
                        (char)('\uead2' ^ '\ueaff'),
                        (char)('즻' ^ '즅'),
                        (char)('꿰' ^ '꿐'),
                        (char)(30996 ^ 31025),
                        (char)('\uef56' ^ '\uef25')
                     }
                  )
               )) {
            var4.result((((152914896 ^ -152914896) + ((152914896 & -152914896) << 1)) != 0));
            if (var2 == null) {
               _jvm_bridge_35(this.on_failed, var3, var1);
            } else {
               try {
                  double var5 = _jvm_bridge_36(var2);
                  var1.addArgument(this.param, _jvm_bridge_37().format(var5));
                  _jvm_bridge_38(this.on_pass, var3, var1);
                  var4.result(((48096574 ^ 48096575) != 0));
               } catch (FastExpressionParser.MathFormatException var9) {
                  _jvm_bridge_39(this.on_failed, var3, var1);
               }
            }
         } catch (Throwable var11) {
            if (var3 != null) {
               try {
                  _jvm_bridge_41(var3);
               } catch (Throwable var7) {
                  var11.addSuppressed(var7);
               }
            }

            throw var11;
         }

         if (var3 != null) {
            _jvm_bridge_40(var3);
         }
      }
   }

   private static Commands _native_api_20(PlayerNumberInput var0) {
      switch ((9906 * 9907 & 1) != 0 ? 1615589995 : -1739827104) {
         case -1739827104:
            return var0.on_failed;
         case 1615589995:
            throw null;
         default:
            throw null;
      }
   }

   private static Commands _native_api_21(PlayerNumberInput var0) {
      switch ((5053 * 5054 & 1) != 0 ? -1809151952 : -650946202) {
         case -1809151952:
            throw null;
         case -650946202:
            return var0.on_pass;
         default:
            throw null;
      }
   }

   private static String _native_api_22(PlayerNumberInput var0) {
      switch ((3797 * 3798 & 1) != 0 ? 186329429 : -1049882624) {
         case -1049882624:
            return var0.param;
         case 186329429:
            throw null;
         default:
            throw null;
      }
   }

   private static Consumer _jvm_bridge_23(PlayerNumberInput var0, Menu var1) {
      return var2 -> this._native_api_19(var1, var2);
   }

   private static Function3 _jvm_bridge_24() {
      return PlayerNumberInput::new;
   }

   private static Function _jvm_bridge_25() {
      return var0 -> _native_api_22(var0);
   }

   private static Function _jvm_bridge_26() {
      return var0 -> _native_api_21(var0);
   }

   private static Function _jvm_bridge_27() {
      return var0 -> _native_api_20(var0);
   }

   private static EventTracer _jvm_bridge_28(ExecuteContext var0) {
      return var0.tracer();
   }

   private static Plugin _jvm_bridge_29(MenuLoader var0) {
      return var0.plugin();
   }

   private static PlayerInputListener _jvm_bridge_30(BruhFunMenu var0) {
      return var0.playerInputListener();
   }

   private static Consumer _jvm_bridge_31(PlayerNumberInput var0, Menu var1) {
      return _lambda_bridge_7(var0, var1);
   }

   private static void _jvm_bridge_32(PlayerInputListener var0, UUID var1, Consumer var2) {
      var0.register(var1, var2);
   }

   private static Plugin _jvm_bridge_33(MenuLoader var0) {
      return var0.plugin();
   }

   private static ExecuteContext _jvm_bridge_34(Menu var0) {
      return ExecuteContext.of(var0);
   }

   private static boolean _jvm_bridge_35(Commands var0, PlayerContext var1, PlaceholderApplier var2) {
      return var0.test(var1, var2);
   }

   private static double _jvm_bridge_36(String var0) {
      return FastExpressionParser.parse(var0);
   }

   private static DecimalFormat _jvm_bridge_37() {
      return _f_f57bb2();
   }

   private static boolean _jvm_bridge_38(Commands var0, PlayerContext var1, PlaceholderApplier var2) {
      return var0.test(var1, var2);
   }

   private static boolean _jvm_bridge_39(Commands var0, PlayerContext var1, PlaceholderApplier var2) {
      return var0.test(var1, var2);
   }

   private static void _jvm_bridge_40(ExecuteContext var0) {
      var0.close();
   }

   private static void _jvm_bridge_41(ExecuteContext var0) {
      var0.close();
   }
}
