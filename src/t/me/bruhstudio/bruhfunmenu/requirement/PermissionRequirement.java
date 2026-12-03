package t.me.bruhstudio.bruhfunmenu.requirement;

import dev.by1337.plc.PlaceholderApplier;
import java.lang.runtime.ObjectMethods;
import java.nio.charset.StandardCharsets;
import org.jetbrains.annotations.NotNull;
import t.me.bruhstudio.bruhfunmenu.command.PlayerContext;
import t.me.bruhstudio.bruhfunmenu.handler.trace.EventTracer;

public record PermissionRequirement(boolean not, String perm) implements Requirement {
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
   private static String[] _c_923c0a;
   private static byte[][] _b_e8c10b;

   @Override
   public boolean test(PlayerContext var1, PlaceholderApplier var2) {
      return this._native_api_11(var1, var2);
   }

   @NotNull
   @Override
   public String toString() {
      return this._native_api_12();
   }

   @Override
   public final int hashCode() {
      return this._native_api_13();
   }

   @Override
   public final boolean equals(Object var1) {
      return this._native_api_14(var1);
   }

   public boolean not() {
      return this._native_api_15();
   }

   public String perm() {
      return this._native_api_16();
   }

   private static void _sec_d7b9f9() {
   }

   static {
      _native_clinit_17();
   }

   private static String _str_b36806(int var0, int var1) {
      String var2 = _c_923c0a[var0];
      switch (var2 != null ? 20007842 : 1789888238) {
         case 20007842:
            return var2;
         case 1789888238:
            byte[] var3 = _b_e8c10b[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               125, -41, 7, -8, 70, 45, 107, 85, 20, -68, 3, 4, -92, 77, 39, -101, -117, 71, -124, -68, 59, 14, -67, 122, 4, -37, 29, 92, 89, -34, 97, 70
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 469049678 : -1775598611) {
                  case -1775598611:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_923c0a[var0] = var7;
                     return var7;
                  case 469049678:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-1113404245) {
                        case -1113404245:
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
      _b_e8c10b[0] = new byte[]{97, 108, -67, -72, 25, -125, -38, 25, 71, 92, -76, 69, -30, -25};
      _b_e8c10b[1] = new byte[]{76, -50, -103, 42, 111, 48, -95, -121, 37, -80, -116, -40, -119, 92, -71, 89, -12, 89, 15, 110, 8, 3, 37, -92};
      _b_e8c10b[2] = new byte[]{-125, 102, -63, -108, -5, -114, -69, 59, -73};
      _b_e8c10b[3] = new byte[]{94, -81, 31, 98, 42, 88, 112};
      _b_e8c10b[4] = new byte[]{8, 81, 100, -60, 39};
      _b_e8c10b[5] = new byte[]{16, 98, -69, -94, 43, -103};
   }

   private boolean _native_api_11(PlayerContext var1, PlaceholderApplier var2) {
      switch ((7556 * 7557 & 1) != 0 ? 2113296690 : 701515474) {
         case 701515474:
            String var3 = var2.setPlaceholders(this.perm);
            boolean var4 = var1.getPlayer().hasPermission(var3);

            int var5 = switch (this.not != var4 ? -2071742192 : -1343468379) {
               case -2071742192 -> {
                  yield (49991443 ^ -49991442) + ((49991443 & -49991442) << 1);
                  switch (638380937) {
                     case 638380937:
                     default:
                        throw null;
                  }
               }
               case -1343468379 -> (101628599 ^ -101628599) + ((101628599 & -101628599) << 1);
               default -> throw null;
            };
            switch (this.not ? -14346035 : 1552278135) {
               case -14346035:
                  EventTracer var7 = var1.tracer();
                  String var8 = new String(
                     new char[]{
                        (char)('\udc52' ^ '\udc3b'),
                        (char)('쒏' ^ '쓩'),
                        (char)('ꖩ' ^ 'ꖉ'),
                        (char)(10029 ^ 9994),
                        (char)('\ue7d7' ^ '\ue7f6'),
                        (char)(9743 ^ 9831),
                        (char)('틲' ^ '튓'),
                        (char)(8038 ^ 7957),
                        (char)(29153 ^ 29121),
                        (char)(16063 ^ 16026),
                        (char)('졩' ^ '젚'),
                        (char)(28053 ^ 28082),
                        (char)('鷢' ^ '鷂'),
                        (char)(20132 ^ 20105),
                        (char)('覆' ^ '覸'),
                        (char)(21055 ^ 21023),
                        (char)(30143 ^ 30106),
                        (char)(30894 ^ 30941)
                     }
                  );
                  Object[] var9 = new Object[-1109427429 ^ -1109427431];
                  var9[-219902084 + 219902084] = var3;
                  var9[-129897248 + 129897249] = Boolean.valueOf((boolean)var5);
                  var7.log(var8, var9);
                  switch (-1172947814) {
                     case -1172947814:
                        return (boolean)var5;
                     default:
                        throw null;
                  }
               case 1552278135:
                  EventTracer var6 = var1.tracer();
                  String var10001 = new String(
                     new char[]{
                        (char)(21540 ^ 21581),
                        (char)('꽠' ^ '꼆'),
                        (char)(14780 ^ 14748),
                        (char)('묨' ^ '묏'),
                        (char)(32546 ^ 32586),
                        (char)('馭' ^ '駌'),
                        (char)('饹' ^ '養'),
                        (char)(27247 ^ 27215),
                        (char)(13151 ^ 13178),
                        (char)('鰎' ^ '鱽'),
                        (char)('辙' ^ '达'),
                        (char)(21356 ^ 21324),
                        (char)(25637 ^ 25608),
                        (char)('뛅' ^ '뛻'),
                        (char)(5726 ^ 5758),
                        (char)(5729 ^ 5700),
                        (char)(18691 ^ 18800)
                     }
                  );
                  Object[] var10002 = new Object[-716473542 ^ -716473544];
                  var10002[-1593814947 ^ -1593814947] = var3;
                  var10002[-1591076135 ^ -1591076136] = Boolean.valueOf((boolean)var5);
                  var6.log(var10001, var10002);
                  return (boolean)var5;
               default:
                  throw null;
            }
         case 2113296690:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_12() {
      switch ((8401 * 8402 & 1) != 0 ? -1669107510 : -589207821) {
         case -1669107510:
            throw null;
         case -589207821:
            switch (this.not ? -1837077199 : 183183839) {
               case -1837077199:
                  String var2 = this.perm;
                  String var10000 = new String(
                        new char[]{(char)(22300 ^ 22333), (char)(21599 ^ 21559), (char)('꣤' ^ 'ꢅ'), (char)(30755 ^ 30800), (char)(21412 ^ 21380)}
                     )
                     + var2;
                  switch (-1341467363) {
                     case -1341467363:
                        return var10000;
                     default:
                        throw null;
                  }
               case 183183839:
                  String var1 = this.perm;
                  return new String(new char[]{(char)(9100 ^ 9188), (char)(8059 ^ 7962), (char)(31161 ^ 31178), (char)('뜢' ^ '뜂')}) + var1;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private int _native_api_13() {
      switch ((6340 * 6341 & 1) != 0 ? 324006589 : 1146737722) {
         case 324006589:
            throw null;
         case 1146737722:
            return _jvm_bridge_18(this);
         default:
            throw null;
      }
   }

   private boolean _native_api_14(Object var1) {
      switch ((8405 * 8406 & 1) != 0 ? 1559665149 : -1700752329) {
         case -1700752329:
            return _jvm_bridge_19(this, var1);
         case 1559665149:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_15() {
      switch ((2356 * 2357 & 1) != 0 ? -1888195159 : -1868090812) {
         case -1888195159:
            throw null;
         case -1868090812:
            return this.not;
         default:
            throw null;
      }
   }

   private String _native_api_16() {
      switch ((4661 * 4662 & 1) != 0 ? 657616217 : -2087607808) {
         case -2087607808:
            return this.perm;
         case 657616217:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_clinit_17() {
      _c_923c0a = new String[6];
      _b_e8c10b = new byte[6][];
      _str_chunk_0();
      _sec_d7b9f9();
   }

   private static int _jvm_bridge_18(PermissionRequirement var0) {
      return java.util.Objects.hash((var0).not(), (var0).perm());
   }

   private static boolean _jvm_bridge_19(PermissionRequirement var0, Object var1) {
      return ((var1) instanceof PermissionRequirement _o && java.util.Objects.equals((var0).not(), _o.not()) && java.util.Objects.equals((var0).perm(), _o.perm()));
   }
}
