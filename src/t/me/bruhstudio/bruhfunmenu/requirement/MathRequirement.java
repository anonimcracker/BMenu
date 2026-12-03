package t.me.bruhstudio.bruhfunmenu.requirement;

import dev.by1337.plc.PlaceholderApplier;
import java.lang.runtime.ObjectMethods;
import java.nio.charset.StandardCharsets;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import t.me.bruhstudio.bruhfunmenu.command.PlayerContext;
import t.me.bruhstudio.bruhfunmenu.handler.trace.EventTracer;
import t.me.bruhstudio.bruhfunmenu.util.math.FastExpressionParser;

public record MathRequirement(String input) implements Requirement {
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
   private static final Logger log = LoggerFactory.getLogger(_str_64d769(1, -116597143));
   private static String[] _c_6f19f5 = new String[8];
   private static byte[][] _b_77fe1f = new byte[8][];

   @Override
   public boolean test(PlayerContext var1, PlaceholderApplier var2) {
      return this._native_api_15(var1, var2);
   }

   public MathRequirement invert() {
      return this._native_api_16();
   }

   @Nullable
   @Override
   public Requirement compile() {
      return this._native_api_17();
   }

   @NotNull
   @Override
   public String toString() {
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

   public String input() {
      return this._native_api_21();
   }

   static {
      _str_chunk_0();
      _sec_2c3bca();
   }

   private static void _sec_2c3bca() {
   }

   private static Logger _f_d7df61() {
      return log;
   }

   private static String _str_64d769(int var0, int var1) {
      String var2 = _c_6f19f5[var0];
      switch (var2 != null ? 469937088 : 1076513660) {
         case 469937088:
            return var2;
         case 1076513660:
            byte[] var3 = _b_77fe1f[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -86,
               -8,
               7,
               15,
               -40,
               -33,
               -66,
               3,
               125,
               -22,
               -83,
               108,
               25,
               56,
               83,
               105,
               -64,
               -18,
               -125,
               -95,
               -88,
               -115,
               -76,
               -70,
               -27,
               -111,
               38,
               -52,
               94,
               -13,
               -62,
               -96
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -1700059527 : 1162933788) {
                  case -1700059527:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (296638613) {
                        case 296638613:
                           continue;
                        default:
                           throw null;
                     }
                  case 1162933788:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_6f19f5[var0] = var7;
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
      _b_77fe1f[0] = new byte[]{
         -70,
         117,
         85,
         4,
         -21,
         87,
         -91,
         16,
         68,
         38,
         -26,
         106,
         61,
         -89,
         13,
         46,
         -5,
         99,
         -52,
         -82,
         -34,
         19,
         -22,
         -84,
         -58,
         20,
         111,
         -50,
         101,
         122,
         -105,
         -77,
         -46,
         52,
         89,
         16,
         -2,
         65,
         -32,
         23,
         88,
         111,
         -7,
         101,
         117,
         -12,
         79,
         117,
         -21,
         37,
         -104,
         -76,
         -101,
         17,
         -29,
         -68,
         -48,
         24,
         121,
         -117,
         109,
         103,
         -119,
         -75,
         -103,
         103,
         79,
         1,
         -31,
         93,
         -65,
         68,
         12,
         125,
         -21,
         44,
         69,
         -81,
         21
      };
      _b_77fe1f[1] = new byte[]{-127, 84, 126, -98, -9, 116, -36, -73, 113, 90, -44};
      _b_77fe1f[2] = new byte[]{-3, 58, 54, 49, -52, 8, -124, 49, 101, 115, -111, 83, 20, -21};
      _b_77fe1f[3] = new byte[]{-119, -7, -19, -37, -29, -38, 0, -41, 94, -2, 86, -74, 38, 49, -71, -83, -83, -24, 124, 117, -119, -104, 88, 98};
      _b_77fe1f[4] = new byte[]{-83, 33, -110, 101, -100, 20, 61, 107, 39};
      _b_77fe1f[5] = new byte[]{-37, 119, 77, 26, -26, 93, -9};
      _b_77fe1f[6] = new byte[]{-30, -16, 28, -68, -124};
      _b_77fe1f[7] = new byte[]{-32, -59, -52, 83, -110, -29};
   }

   private boolean _native_api_15(PlayerContext var1, PlaceholderApplier var2) {
      if ((1877 * 1878 & 1) != 0) {
         throw null;
      } else {
         String var3 = var2.setPlaceholders(this.input);

         try {
            int var4 = _jvm_bridge_22(var3) == 1.0 ? (233561118 ^ -233561117) + ((233561118 & -233561117) << 1) : 1168424224 ^ 1168424224;
            EventTracer var6 = var1.tracer();
            String var7 = new String(
               new char[]{
                  (char)(31509 ^ 31612),
                  (char)(29402 ^ 29372),
                  (char)('苝' ^ '苽'),
                  (char)(13887 ^ 13848),
                  (char)('ꧺ' ^ '꧟'),
                  (char)(24637 ^ 24654),
                  (char)(26440 ^ 26479),
                  (char)('魷' ^ '魗'),
                  (char)(23442 ^ 23487),
                  (char)('꿳' ^ '꿍'),
                  (char)(10454 ^ 10486),
                  (char)('퓡' ^ '퓄'),
                  (char)(14609 ^ 14690)
               }
            );
            Object[] var8 = new Object[-177904818 + 177904820];
            var8[-111564867 + 111564867] = var3;
            var8[-110477695 + 110477696] = Boolean.valueOf((boolean)var4);
            var6.log(var7, var8);
            return (boolean)var4;
         } catch (FastExpressionParser.MathFormatException var5) {
            Logger var10000 = _jvm_bridge_23();
            String var10001 = _str_64d769(0, 1731980374);
            Object[] var10002 = new Object[-227105808 ^ -227105805];
            var10002[-175186864 + 175186864] = this.input;
            var10002[(136169179 ^ -136169178) + ((136169179 & -136169178) << 1)] = var3;
            var10002[364447571 ^ 364447569] = _jvm_bridge_24(var5);
            var10000.error(var10001, var10002);
            return (((73629185 ^ -73629185) + ((73629185 & -73629185) << 1)) != 0);
         }
      }
   }

   private MathRequirement _native_api_16() {
      switch ((7251 * 7252 & 1) != 0 ? -1069813013 : 1781126291) {
         case -1069813013:
            throw null;
         case 1781126291:
            String var1 = this.input;
            return new MathRequirement(
               new String(new char[]{(char)(6247 ^ 6223)})
                  + var1
                  + new String(
                     new char[]{
                        (char)(24979 ^ 25018), (char)('ꀩ' ^ 'ꀉ'), (char)('ꋨ' ^ 'ꋕ'), (char)('\ued07' ^ '\ued3a'), (char)(14571 ^ 14539), (char)(8332 ^ 8380)
                     }
                  )
            );
         default:
            throw null;
      }
   }

   private Requirement _native_api_17() {
      if ((5646 * 5647 & 1) != 0) {
         throw null;
      } else if (!this.input.contains(new String(new char[]{(char)('옂' ^ '왹')}))
         && !this.input.contains(new String(new char[]{(char)(14873 ^ 14908)}))
         && !this.input.contains(new String(new char[]{(char)(13568 ^ 13682), (char)(26362 ^ 26260), (char)('蕸' ^ '蔜')}))) {
         try {
            return _jvm_bridge_25(this.input) == 1.0 ? Requirement.TRUE : Requirement.FALSE;
         } catch (FastExpressionParser.MathFormatException var2) {
            return null;
         }
      } else {
         return null;
      }
   }

   private String _native_api_18() {
      switch ((7435 * 7436 & 1) != 0 ? 1741455999 : 1685058479) {
         case 1685058479:
            return this.input;
         case 1741455999:
            throw null;
         default:
            throw null;
      }
   }

   private int _native_api_19() {
      switch ((6524 * 6525 & 1) != 0 ? -920754711 : 450724820) {
         case -920754711:
            throw null;
         case 450724820:
            return _jvm_bridge_26(this);
         default:
            throw null;
      }
   }

   private boolean _native_api_20(Object var1) {
      switch ((2503 * 2504 & 1) != 0 ? -1441432596 : 1040631025) {
         case -1441432596:
            throw null;
         case 1040631025:
            return _jvm_bridge_27(this, var1);
         default:
            throw null;
      }
   }

   private String _native_api_21() {
      switch ((9258 * 9259 & 1) != 0 ? -2083573404 : 1938581977) {
         case -2083573404:
            throw null;
         case 1938581977:
            return this.input;
         default:
            throw null;
      }
   }

   private static double _jvm_bridge_22(String var0) {
      return FastExpressionParser.parse(var0);
   }

   private static Logger _jvm_bridge_23() {
      return _f_d7df61();
   }

   private static String _jvm_bridge_24(FastExpressionParser.MathFormatException var0) {
      return var0.getMessage();
   }

   private static double _jvm_bridge_25(String var0) {
      return FastExpressionParser.parse(var0);
   }

   private static int _jvm_bridge_26(MathRequirement var0) {
      return java.util.Objects.hash((var0).input());
   }

   private static boolean _jvm_bridge_27(MathRequirement var0, Object var1) {
      return ((var1) instanceof MathRequirement _o && java.util.Objects.equals((var0).input(), _o.input()));
   }
}
