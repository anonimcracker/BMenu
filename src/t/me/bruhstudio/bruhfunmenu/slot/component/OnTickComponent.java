package t.me.bruhstudio.bruhfunmenu.slot.component;

import dev.by1337.plc.PlaceholderApplier;
import dev.by1337.yaml.codec.YamlCodec;
import java.lang.runtime.ObjectMethods;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.function.Function;
import t.me.bruhstudio.bruhfunmenu.command.Commands;
import t.me.bruhstudio.bruhfunmenu.command.ExecuteContext;
import t.me.bruhstudio.bruhfunmenu.command.PlayerContext;
import t.me.bruhstudio.bruhfunmenu.menu.Menu;
import t.me.bruhstudio.bruhfunmenu.slot.SlotContent;

public record OnTickComponent(Commands handler) {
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
   public static final OnTickComponent DEFAULT = new OnTickComponent(new Commands(List.of(_str_371151(0, 515086092))));
   public static final YamlCodec<OnTickComponent> CODEC = Commands.CODEC.map(_lambda_bridge_9(), _lambda_bridge_10());
   private static String[] _c_df7524 = new String[7];
   private static byte[][] _b_e8bca0 = new byte[7][];

   public void tick(SlotContent var1, Menu var2) {
      this._native_api_16(var1, var2);
   }

   public boolean shouldTick(int var1, int var2) {
      return this._native_api_17(var1, var2);
   }

   @Override
   public final String toString() {
      return this._native_api_18();
   }

   @Override
   public final int hashCode() {
      return this._native_api_19();
   }

   @Override
   public final boolean equals(Object var1) {
      return this._native_api_20(var1);
   }

   public Commands handler() {
      return this._native_api_21();
   }

   static {
      _str_chunk_0();
      _sec_95c95e();
   }

   private static Function _lambda_bridge_9() {
      return _jvm_bridge_23();
   }

   private static Function _lambda_bridge_10() {
      return _jvm_bridge_24();
   }

   private static void _sec_95c95e() {
   }

   private static String _str_371151(int var0, int var1) {
      String var2 = _c_df7524[var0];
      switch (var2 != null ? 1774814428 : 1759475146) {
         case 1759475146:
            byte[] var3 = _b_e8bca0[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -63,
               -40,
               -56,
               -84,
               113,
               5,
               -14,
               -102,
               -44,
               117,
               69,
               -17,
               -86,
               -32,
               -120,
               54,
               22,
               -94,
               127,
               20,
               -125,
               -100,
               58,
               -58,
               -74,
               -40,
               -43,
               -8,
               -21,
               90,
               115,
               -49
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -1534602308 : -1744790066) {
                  case -1744790066:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_df7524[var0] = var7;
                     return var7;
                  case -1534602308:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-294377107) {
                        case -294377107:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case 1774814428:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_e8bca0[0] = new byte[]{-106, 61, 30, -48, 8, -5, 45, -32, -123};
      _b_e8bca0[1] = new byte[]{49, -48, 43, 73, -62, 24, 26, 115, 107, 38, -85, 11, 0, -7};
      _b_e8bca0[2] = new byte[]{63, -35, 98, -25, -105, 4, 12, -47, 42, 101, -2, -86, 72, -19, 34, 109, -90, -96, -64, 95, 127, -115, -106, -127};
      _b_e8bca0[3] = new byte[]{116, -86, -84, 29, -121, 101, -128, 41, 60};
      _b_e8bca0[4] = new byte[]{-37, 81, -62, -81, 36, -127, -5};
      _b_e8bca0[5] = new byte[]{11, 123, 13, -60, -81};
      _b_e8bca0[6] = new byte[]{96, 80, 67, 111, -48, -116};
   }

   private void _native_api_16(SlotContent var1, Menu var2) {
      if ((8172 * 8173 & 1) != 0) {
         throw null;
      } else {
         PlaceholderApplier var3 = var1.getPlaceholders(var2);
         ExecuteContext var4 = _jvm_bridge_25(
            var2,
            var1,
            new String(
               new char[]{
                  (char)(30354 ^ 30461),
                  (char)('꘢' ^ 'Ꙍ'),
                  (char)('贂' ^ '赝'),
                  (char)('\ud923' ^ '\ud957'),
                  (char)(14792 ^ 14753),
                  (char)(23889 ^ 23858),
                  (char)('锹' ^ '镒')
               }
            )
         );

         try {
            _jvm_bridge_26(this.handler, var4, var3);
         } catch (Throwable var8) {
            if (var4 != null) {
               try {
                  _jvm_bridge_28(var4);
               } catch (Throwable var7) {
                  var8.addSuppressed(var7);
               }
            }

            throw var8;
         }

         if (var4 != null) {
            _jvm_bridge_27(var4);
         }
      }
   }

   private boolean _native_api_17(int var1, int var2) {
      switch ((6259 * 6260 & 1) != 0 ? 1901862732 : 1568288450) {
         case 1568288450:
            return ((switch (var1 % var2 == 0 ? -1816291385 : 1415390590) {
               case -1816291385 -> {
                  yield -1664117608 ^ -1664117607;
                  switch (1074485364) {
                     case 1074485364:
                     default:
                        throw null;
                  }
               }
               case 1415390590 -> (53576050 ^ -53576050) + ((53576050 & -53576050) << 1);
               default -> throw null;
            }) != 0);
         case 1901862732:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_18() {
      switch ((3441 * 3442 & 1) != 0 ? -1206912009 : -1917397927) {
         case -1917397927:
            return _jvm_bridge_29(this);
         case -1206912009:
            throw null;
         default:
            throw null;
      }
   }

   private int _native_api_19() {
      switch ((2671 * 2672 & 1) != 0 ? -1277576882 : -1026887818) {
         case -1277576882:
            throw null;
         case -1026887818:
            return _jvm_bridge_30(this);
         default:
            throw null;
      }
   }

   private boolean _native_api_20(Object var1) {
      switch ((8609 * 8610 & 1) != 0 ? 56828219 : -119930175) {
         case -119930175:
            return _jvm_bridge_31(this, var1);
         case 56828219:
            throw null;
         default:
            throw null;
      }
   }

   private Commands _native_api_21() {
      switch ((6556 * 6557 & 1) != 0 ? -1595260118 : -312250040) {
         case -1595260118:
            throw null;
         case -312250040:
            return this.handler;
         default:
            throw null;
      }
   }

   private static Commands _native_api_22(OnTickComponent var0) {
      switch ((9367 * 9368 & 1) != 0 ? -997702301 : -1759326526) {
         case -1759326526:
            return var0.handler;
         case -997702301:
            throw null;
         default:
            throw null;
      }
   }

   private static Function _jvm_bridge_23() {
      return OnTickComponent::new;
   }

   private static Function _jvm_bridge_24() {
      return var0 -> _native_api_22(var0);
   }

   private static ExecuteContext _jvm_bridge_25(Menu var0, SlotContent var1, String var2) {
      return ExecuteContext.of(var0, var1, var2);
   }

   private static boolean _jvm_bridge_26(Commands var0, PlayerContext var1, PlaceholderApplier var2) {
      return var0.test(var1, var2);
   }

   private static void _jvm_bridge_27(ExecuteContext var0) {
      var0.close();
   }

   private static void _jvm_bridge_28(ExecuteContext var0) {
      var0.close();
   }

   private static String _jvm_bridge_29(OnTickComponent var0) {
      return ("OnTickComponent[handler=" + (var0).handler() + "]");
   }

   private static int _jvm_bridge_30(OnTickComponent var0) {
      return java.util.Objects.hash((var0).handler());
   }

   private static boolean _jvm_bridge_31(OnTickComponent var0, Object var1) {
      return ((var1) instanceof OnTickComponent _o && java.util.Objects.equals((var0).handler(), _o.handler()));
   }
}
