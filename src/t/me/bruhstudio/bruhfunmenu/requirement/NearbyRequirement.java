package t.me.bruhstudio.bruhfunmenu.requirement;

import dev.by1337.plc.PlaceholderApplier;
import dev.by1337.yaml.codec.InlineYamlCodecBuilder;
import dev.by1337.yaml.codec.YamlCodec;
import dev.by1337.yaml.codec.InlineYamlCodecBuilder.Function6;
import java.nio.charset.StandardCharsets;
import java.util.function.Function;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.UnknownNullability;
import t.me.bruhstudio.bruhfunmenu.command.PlayerContext;
import t.me.bruhstudio.bruhfunmenu.handler.trace.EventTracer;

public class NearbyRequirement implements Requirement {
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
   public static YamlCodec<NearbyRequirement> CODEC = InlineYamlCodecBuilder.inline(
      _str_fc095b(0, 1635647764),
      _str_fc095b(1, -11857715),
      _lambda_bridge_12(),
      YamlCodec.STRING.fieldOf(null, _lambda_bridge_13()),
      YamlCodec.STRING.fieldOf(null, _lambda_bridge_14()),
      YamlCodec.DOUBLE.fieldOf(null, _lambda_bridge_15()),
      YamlCodec.DOUBLE.fieldOf(null, _lambda_bridge_16()),
      YamlCodec.DOUBLE.fieldOf(null, _lambda_bridge_17()),
      YamlCodec.INT.fieldOf(null, _lambda_bridge_18())
   );
   private final String name;
   private final String world;
   private final double x;
   private final double y;
   private final double z;
   private final int radius;
   private final int radiusSq;
   private boolean not;
   private final String value;
   private static String[] _c_4944f9 = new String[8];
   private static byte[][] _b_d8b8b2 = new byte[8][];

   public NearbyRequirement(String var1, String var2, double var3, double var5, double var7, int var9) {
      this.name = var1;
      this.world = var2;
      this.x = var3;
      this.y = var5;
      this.z = var7;
      this.radius = var9;
      this.radiusSq = var9 * var9;
      this.not = var1.startsWith(new String(new char[]{(char)('듰' ^ '듑')}));
      this.value = this.toString();
   }

   @Override
   public boolean test(@UnknownNullability PlayerContext var1, PlaceholderApplier var2) {
      return this._native_api_24(var1, var2);
   }

   private double distanceSquared(Location var1) {
      return this._native_api_25(var1);
   }

   private double square(double var1) {
      return this._native_api_26(var1);
   }

   @Override
   public String toString() {
      return this._native_api_27();
   }

   static {
      _str_chunk_0();
      _sec_69b58d();
   }

   private static Function6 _lambda_bridge_12() {
      return _jvm_bridge_34();
   }

   private static Function _lambda_bridge_13() {
      return _jvm_bridge_35();
   }

   private static Function _lambda_bridge_14() {
      return _jvm_bridge_36();
   }

   private static Function _lambda_bridge_15() {
      return _jvm_bridge_37();
   }

   private static Function _lambda_bridge_16() {
      return _jvm_bridge_38();
   }

   private static Function _lambda_bridge_17() {
      return _jvm_bridge_39();
   }

   private static Function _lambda_bridge_18() {
      return _jvm_bridge_40();
   }

   private static void _sec_69b58d() {
   }

   private static String _str_fc095b(int var0, int var1) {
      String var2 = _c_4944f9[var0];
      switch (var2 != null ? -1033052898 : -1944763236) {
         case -1944763236:
            byte[] var3 = _b_d8b8b2[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -31,
               -90,
               20,
               83,
               116,
               -114,
               59,
               -102,
               89,
               84,
               -107,
               -62,
               -128,
               6,
               -64,
               49,
               39,
               48,
               30,
               -53,
               -40,
               113,
               43,
               -54,
               46,
               -53,
               15,
               65,
               -95,
               52,
               77,
               -110
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -125108648 : -1110841663) {
                  case -1110841663:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_4944f9[var0] = var7;
                     return var7;
                  case -125108648:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-1880628353) {
                        case -1880628353:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case -1033052898:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_d8b8b2[0] = new byte[]{-87, -44, 65};
      _b_d8b8b2[1] = new byte[]{
         66,
         -45,
         62,
         -34,
         -37,
         -25,
         80,
         89,
         -29,
         43,
         -78,
         79,
         41,
         40,
         -85,
         -14,
         -110,
         30,
         117,
         8,
         108,
         95,
         64,
         9,
         -103,
         -27,
         100,
         -126,
         30,
         69,
         98,
         4,
         89,
         -59,
         97
      };
      _b_d8b8b2[2] = new byte[]{126, -41, 103, 107, -88, -22, 67, -82, -119, 126, -21, -5, 69, 102};
      _b_d8b8b2[3] = new byte[]{-61, -17, -69, -127, 78, -61, -64, 72, 123, 8, 43, 30, -66, 71, 111, -13, 75, 126, -92, 25, -8, 44, -126, 20};
      _b_d8b8b2[4] = new byte[]{-66, 69, -57, 63, 104, 127, -2, -12, 91};
      _b_d8b8b2[5] = new byte[]{11, -2, 25, 64, -47, -37, 53};
      _b_d8b8b2[6] = new byte[]{113, 103, 70, -26, -16};
      _b_d8b8b2[7] = new byte[]{-50, 98, -103, 9, 91, 75};
   }

   private boolean _native_api_24(PlayerContext var1, PlaceholderApplier var2) {
      switch ((2017 * 2018 & 1) != 0 ? 1581956887 : -959274892) {
         case -959274892:
            Player var3 = var1.getPlayer();
            switch (!var3.getWorld().getName().equals(this.world) ? -337236611 : -1112642636) {
               case -1112642636:
                  label59: {
                     byte var5;

                     var5 = this.not;
                  }
               case -337236611:
                  EventTracer var10000 = var1.tracer();
                  String var10001 = new String(
                     new char[]{
                        (char)('쟒' ^ '잻'),
                        (char)(18147 ^ 18053),
                        (char)('菺' ^ '菚'),
                        (char)('蚭' ^ '蚊'),
                        (char)('쬹' ^ '쬜'),
                        (char)(25492 ^ 25575),
                        (char)('\udbb9' ^ '\udb9e'),
                        (char)(29275 ^ 29307),
                        (char)(31739 ^ 31702),
                        (char)('싼' ^ '싂'),
                        (char)(10175 ^ 10143),
                        (char)(19053 ^ 19016),
                        (char)('ꎣ' ^ 'ꏐ')
                     }
                  );
                  Object[] var10002 = new Object[-52116820 + 52116822];
                  var10002[-482849682 ^ -482849682] = this.value;
                  var10002[1360551319 ^ 1360551318] = this.not;
                  var10000.log(var10001, var10002);
                  return this.not;
               default:
                  throw null;
            }
         case 1581956887:
            throw null;
         default:
            throw null;
      }
   }

   private double _native_api_25(Location var1) {
      switch ((1455 * 1456 & 1) != 0 ? 1667263396 : -886376875) {
         case -886376875:
            return _jvm_bridge_42(this, this.x - var1.getX()) + _jvm_bridge_43(this, this.y - var1.getY()) + _jvm_bridge_44(this, this.z - var1.getZ());
         case 1667263396:
            throw null;
         default:
            throw null;
      }
   }

   private double _native_api_26(double var1) {
      switch ((9720 * 9721 & 1) != 0 ? -473717271 : -627347696) {
         case -627347696:
            return var1 * var1;
         case -473717271:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_27() {
      switch ((5087 * 5088 & 1) != 0 ? -1235845454 : -1540705803) {
         case -1540705803:
            int var9 = this.radius;
            double var7 = this.z;
            double var5 = this.y;
            double var3 = this.x;
            String var2 = this.world;
            String var1 = this.name;
            return var1
               + new String(new char[]{(char)(6892 ^ 6860)})
               + var2
               + new String(new char[]{(char)('\ue71e' ^ '\ue73e')})
               + var3
               + new String(new char[]{(char)('菛' ^ '菻')})
               + var5
               + new String(new char[]{(char)('킐' ^ '킰')})
               + var7
               + new String(new char[]{(char)(31803 ^ 31771)})
               + var9;
         case -1235845454:
            throw null;
         default:
            throw null;
      }
   }

   private static Integer _native_api_28(NearbyRequirement var0) {
      switch ((7801 * 7802 & 1) != 0 ? -446405944 : 1481204421) {
         case -446405944:
            throw null;
         case 1481204421:
            return var0.radius;
         default:
            throw null;
      }
   }

   private static Double _native_api_29(NearbyRequirement var0) {
      switch ((3093 * 3094 & 1) != 0 ? -389814224 : -1469371950) {
         case -1469371950:
            return var0.z;
         case -389814224:
            throw null;
         default:
            throw null;
      }
   }

   private static Double _native_api_30(NearbyRequirement var0) {
      switch ((2141 * 2142 & 1) != 0 ? -1142291614 : -1221896326) {
         case -1221896326:
            return var0.y;
         case -1142291614:
            throw null;
         default:
            throw null;
      }
   }

   private static Double _native_api_31(NearbyRequirement var0) {
      switch ((6535 * 6536 & 1) != 0 ? -1983075951 : 1277961404) {
         case -1983075951:
            throw null;
         case 1277961404:
            return var0.x;
         default:
            throw null;
      }
   }

   private static String _native_api_32(NearbyRequirement var0) {
      switch ((3496 * 3497 & 1) != 0 ? 1490905035 : -629638267) {
         case -629638267:
            return var0.world;
         case 1490905035:
            throw null;
         default:
            throw null;
      }
   }

   private static String _native_api_33(NearbyRequirement var0) {
      switch ((246 * 247 & 1) != 0 ? 1330402282 : 1811062283) {
         case 1330402282:
            throw null;
         case 1811062283:
            return var0.name;
         default:
            throw null;
      }
   }

   private static Function6 _jvm_bridge_34() {
      return NearbyRequirement::new;
   }

   private static Function _jvm_bridge_35() {
      return var0 -> _native_api_33(var0);
   }

   private static Function _jvm_bridge_36() {
      return var0 -> _native_api_32(var0);
   }

   private static Function _jvm_bridge_37() {
      return var0 -> _native_api_31(var0);
   }

   private static Function _jvm_bridge_38() {
      return var0 -> _native_api_30(var0);
   }

   private static Function _jvm_bridge_39() {
      return var0 -> _native_api_29(var0);
   }

   private static Function _jvm_bridge_40() {
      return var0 -> _native_api_28(var0);
   }

   private static double _jvm_bridge_41(NearbyRequirement var0, Location var1) {
      return var0.distanceSquared(var1);
   }

   private static double _jvm_bridge_42(NearbyRequirement var0, double var1) {
      return var0.square(var1);
   }

   private static double _jvm_bridge_43(NearbyRequirement var0, double var1) {
      return var0.square(var1);
   }

   private static double _jvm_bridge_44(NearbyRequirement var0, double var1) {
      return var0.square(var1);
   }
}
