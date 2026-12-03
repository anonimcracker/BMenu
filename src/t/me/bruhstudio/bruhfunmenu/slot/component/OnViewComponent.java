package t.me.bruhstudio.bruhfunmenu.slot.component;

import dev.by1337.plc.PlaceholderApplier;
import dev.by1337.yaml.codec.YamlCodec;
import java.lang.runtime.ObjectMethods;
import java.nio.charset.StandardCharsets;
import java.util.function.Function;
import org.jetbrains.annotations.Nullable;
import t.me.bruhstudio.bruhfunmenu.command.ExecuteContext;
import t.me.bruhstudio.bruhfunmenu.menu.Menu;
import t.me.bruhstudio.bruhfunmenu.requirement.Requirement;
import t.me.bruhstudio.bruhfunmenu.slot.SlotContent;

public record OnViewComponent(@Nullable Requirement requirement) {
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
   public static final OnViewComponent EMPTY = new OnViewComponent(null);
   public static YamlCodec<OnViewComponent> CODEC = Requirement.CODEC.map(_lambda_bridge_8(), _lambda_bridge_9());
   private static String[] _c_d4684a = new String[6];
   private static byte[][] _b_21ff95 = new byte[6][];

   public boolean isVisible(Menu var1, SlotContent var2) {
      return this._native_api_15(var1, var2);
   }

   public boolean isEmpty() {
      return this._native_api_16();
   }

   @Override
   public final String toString() {
      return this._native_api_17();
   }

   @Override
   public final int hashCode() {
      return this._native_api_18();
   }

   @Override
   public final boolean equals(Object var1) {
      return this._native_api_19(var1);
   }

   @Nullable
   public Requirement requirement() {
      return this._native_api_20();
   }

   static {
      _str_chunk_0();
      _sec_f6530c();
   }

   private static Function _lambda_bridge_8() {
      return _jvm_bridge_21();
   }

   private static Function _lambda_bridge_9() {
      return _jvm_bridge_22();
   }

   private static void _sec_f6530c() {
   }

   private static String _str_aeac66(int var0, int var1) {
      String var2 = _c_d4684a[var0];
      switch (var2 != null ? -1170124280 : 1606394061) {
         case -1170124280:
            return var2;
         case 1606394061:
            byte[] var3 = _b_21ff95[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -123,
               -59,
               101,
               -65,
               39,
               -8,
               14,
               -5,
               -50,
               118,
               85,
               102,
               57,
               -35,
               125,
               22,
               81,
               -62,
               81,
               120,
               -3,
               -53,
               -89,
               -5,
               -34,
               44,
               19,
               10,
               -113,
               46,
               -85,
               107
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -1884745131 : -1936437421) {
                  case -1936437421:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_d4684a[var0] = var7;
                     return var7;
                  case -1884745131:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-391846444) {
                        case -391846444:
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
      _b_21ff95[0] = new byte[]{-42, 76, -91, -60, 55, 100, -59, -116, -46, -92, -104, 28, 48, 69};
      _b_21ff95[1] = new byte[]{19, -64, -128, 86, -87, -7, -65, 18, 88, 102, -95, -127, -77, -48, -104, -17, -119, -64, -95, -111, 105, -38, 68, 30};
      _b_21ff95[2] = new byte[]{-30, 112, -34, -24, 3, 95, -93, -82, -12};
      _b_21ff95[3] = new byte[]{-71, 6, 0, 30, 84, 54, 104};
      _b_21ff95[4] = new byte[]{50, -21, 124, -72, -124};
      _b_21ff95[5] = new byte[]{19, 101, -93, -34, -79, 89};
   }

   private boolean _native_api_15(Menu var1, SlotContent var2) {
      if ((6214 * 6215 & 1) != 0) {
         throw null;
      } else if (this.requirement == null) {
         return ((-111098865 + 111098866) != 0);
      } else {
         PlaceholderApplier var3 = var2.getPlaceholders(var1);
         ExecuteContext var4 = _jvm_bridge_23(
            var1,
            var2,
            new String(
               new char[]{
                  (char)(25149 ^ 25170),
                  (char)('쯎' ^ '쮠'),
                  (char)('춃' ^ '췜'),
                  (char)('핖' ^ '픠'),
                  (char)(15538 ^ 15579),
                  (char)('끬' ^ '뀉'),
                  (char)('\uefbd' ^ '\uefca')
               }
            )
         );

         boolean var5;
         try {
            var5 = this.requirement.test(var4, var3);
         } catch (Throwable var8) {
            if (var4 != null) {
               try {
                  _jvm_bridge_25(var4);
               } catch (Throwable var7) {
                  var8.addSuppressed(var7);
               }
            }

            throw var8;
         }

         if (var4 != null) {
            _jvm_bridge_24(var4);
         }

         return var5;
      }
   }

   private boolean _native_api_16() {
      switch ((9933 * 9934 & 1) != 0 ? -190489158 : -299620895) {
         case -299620895:
            return ((switch (this.requirement == null ? 1249216590 : -435738488) {
               case -435738488 -> (225604964 ^ -225604964) + ((225604964 & -225604964) << 1);
               case 1249216590 -> {
                  yield (167474414 ^ -167474413) + ((167474414 & -167474413) << 1);
                  switch (-1844450169) {
                     case -1844450169:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            }) != 0);
         case -190489158:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_17() {
      switch ((6216 * 6217 & 1) != 0 ? 1224255954 : -451742532) {
         case -451742532:
            return _jvm_bridge_26(this);
         case 1224255954:
            throw null;
         default:
            throw null;
      }
   }

   private int _native_api_18() {
      switch ((3715 * 3716 & 1) != 0 ? 214732399 : 620017223) {
         case 214732399:
            throw null;
         case 620017223:
            return _jvm_bridge_27(this);
         default:
            throw null;
      }
   }

   private boolean _native_api_19(Object var1) {
      switch ((9552 * 9553 & 1) != 0 ? -1530578476 : 1194364207) {
         case -1530578476:
            throw null;
         case 1194364207:
            return _jvm_bridge_28(this, var1);
         default:
            throw null;
      }
   }

   private Requirement _native_api_20() {
      switch ((2780 * 2781 & 1) != 0 ? 265739216 : -1976278602) {
         case -1976278602:
            return this.requirement;
         case 265739216:
            throw null;
         default:
            throw null;
      }
   }

   private static Function _jvm_bridge_21() {
      return OnViewComponent::new;
   }

   private static Function _jvm_bridge_22() {
      return OnViewComponent::requirement;
   }

   private static ExecuteContext _jvm_bridge_23(Menu var0, SlotContent var1, String var2) {
      return ExecuteContext.of(var0, var1, var2);
   }

   private static void _jvm_bridge_24(ExecuteContext var0) {
      var0.close();
   }

   private static void _jvm_bridge_25(ExecuteContext var0) {
      var0.close();
   }

   private static String _jvm_bridge_26(OnViewComponent var0) {
      return ("OnViewComponent[requirement=" + (var0).requirement() + "]");
   }

   private static int _jvm_bridge_27(OnViewComponent var0) {
      return java.util.Objects.hash((var0).requirement());
   }

   private static boolean _jvm_bridge_28(OnViewComponent var0, Object var1) {
      return ((var1) instanceof OnViewComponent _o && java.util.Objects.equals((var0).requirement(), _o.requirement()));
   }
}
