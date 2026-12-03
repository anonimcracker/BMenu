package t.me.bruhstudio.bruhfunmenu.animation.opcode;

import dev.by1337.plc.PlaceholderApplier;
import dev.by1337.yaml.codec.YamlCodec;
import java.nio.charset.StandardCharsets;
import java.util.function.Function;
import org.jetbrains.annotations.Nullable;
import t.me.bruhstudio.bruhfunmenu.animation.Animator;
import t.me.bruhstudio.bruhfunmenu.animation.FrameOpcode;
import t.me.bruhstudio.bruhfunmenu.animation.FrameOpcodes;
import t.me.bruhstudio.bruhfunmenu.command.Commands;
import t.me.bruhstudio.bruhfunmenu.command.ExecuteContext;
import t.me.bruhstudio.bruhfunmenu.command.PlayerContext;
import t.me.bruhstudio.bruhfunmenu.menu.Menu;
import t.me.bruhstudio.bruhfunmenu.slot.SlotContent;

public class CommandsAnimOpcode implements FrameOpcode {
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
   public static final YamlCodec<CommandsAnimOpcode> CODEC = Commands.CODEC.map(_lambda_bridge_5(), _lambda_bridge_6());
   private final Commands commands;
   private static String[] _c_62db1 = new String[6];
   private static byte[][] _b_20af2a = new byte[6][];

   public CommandsAnimOpcode(Commands var1) {
      this.commands = var1;
   }

   @Override
   public void apply(SlotContent[] var1, Menu var2, Animator var3) {
      this._native_api_12(var1, var2, var3);
   }

   @Nullable
   @Override
   public FrameOpcodes type() {
      return this._native_api_13();
   }

   static {
      _str_chunk_0();
      _sec_8008c0();
   }

   private static Function _lambda_bridge_5() {
      return _jvm_bridge_15();
   }

   private static Function _lambda_bridge_6() {
      return _jvm_bridge_16();
   }

   private static void _sec_8008c0() {
   }

   private static String _str_ceee25(int var0, int var1) {
      String var2 = _c_62db1[var0];
      switch (var2 != null ? -344419303 : 1626295864) {
         case -344419303:
            return var2;
         case 1626295864:
            byte[] var3 = _b_20af2a[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               45,
               -34,
               -125,
               126,
               -97,
               -15,
               60,
               41,
               109,
               -51,
               115,
               77,
               41,
               -90,
               61,
               -38,
               -103,
               5,
               -111,
               -93,
               -90,
               121,
               66,
               45,
               -32,
               -16,
               -123,
               -82,
               -55,
               98,
               97,
               35
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -480254979 : -226438499) {
                  case -480254979:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-74836295) {
                        case -74836295:
                           continue;
                        default:
                           throw null;
                     }
                  case -226438499:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_62db1[var0] = var7;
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
      _b_20af2a[0] = new byte[]{118, 104, 106, 14, -121, 82, -34, 85, 121, 32, -105, 60, 40, 1};
      _b_20af2a[1] = new byte[]{55, 16, 78, -100, -99, 59, -91, -53, 119, 22, -81, -95, 47, 96, -16, 40, -51, -52, 73, 65, -66, -93, -119, -61};
      _b_20af2a[2] = new byte[]{48, 11, 17, 34, -63, 54, -72, 119, 45};
      _b_20af2a[3] = new byte[]{-37, 69, -49, -44, 38, 103, 115};
      _b_20af2a[4] = new byte[]{-116, 17, -76, 114, 42};
      _b_20af2a[5] = new byte[]{37, -111, 108, 20, -105, -65};
   }

   private void _native_api_12(SlotContent[] var1, Menu var2, Animator var3) {
      if ((5761 * 5762 & 1) != 0) {
         throw null;
      } else {
         ExecuteContext var4 = _jvm_bridge_17(
            var2,
            new String(
               new char[]{
                  (char)(21597 ^ 21564),
                  (char)('ꊪ' ^ 'ꋄ'),
                  (char)(12565 ^ 12668),
                  (char)(10008 ^ 10101),
                  (char)('茐' ^ '荱'),
                  (char)('큝' ^ '퀩'),
                  (char)('홬' ^ '혅'),
                  (char)('\ue67c' ^ '\ue613'),
                  (char)('\uddf8' ^ '\udd96')
               }
            )
         );

         try {
            _jvm_bridge_18(this.commands, var4, var2);
         } catch (Throwable var8) {
            if (var4 != null) {
               try {
                  _jvm_bridge_20(var4);
               } catch (Throwable var7) {
                  var8.addSuppressed(var7);
               }
            }

            throw var8;
         }

         if (var4 != null) {
            _jvm_bridge_19(var4);
         }
      }
   }

   private FrameOpcodes _native_api_13() {
      switch ((7871 * 7872 & 1) != 0 ? -549157489 : -1351204070) {
         case -1351204070:
            return FrameOpcodes.COMMANDS;
         case -549157489:
            throw null;
         default:
            throw null;
      }
   }

   private static Commands _native_api_14(CommandsAnimOpcode var0) {
      switch ((1182 * 1183 & 1) != 0 ? -1594602086 : 1104243187) {
         case -1594602086:
            throw null;
         case 1104243187:
            return var0.commands;
         default:
            throw null;
      }
   }

   private static Function _jvm_bridge_15() {
      return CommandsAnimOpcode::new;
   }

   private static Function _jvm_bridge_16() {
      return var0 -> _native_api_14(var0);
   }

   private static ExecuteContext _jvm_bridge_17(Menu var0, String var1) {
      return ExecuteContext.of(var0, var1);
   }

   private static boolean _jvm_bridge_18(Commands var0, PlayerContext var1, PlaceholderApplier var2) {
      return var0.test(var1, var2);
   }

   private static void _jvm_bridge_19(ExecuteContext var0) {
      var0.close();
   }

   private static void _jvm_bridge_20(ExecuteContext var0) {
      var0.close();
   }
}
