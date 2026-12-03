package t.me.bruhstudio.bruhfunmenu.handler;

import dev.by1337.plc.PlaceholderApplier;
import dev.by1337.yaml.YamlValue;
import dev.by1337.yaml.codec.YamlCodec;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.List;
import java.util.function.Function;
import t.me.bruhstudio.bruhfunmenu.command.PlayerContext;
import t.me.bruhstudio.bruhfunmenu.handler.trace.EventTracer;

public class FirstMatchHandler implements MenuEventHandler {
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
   public static final YamlCodec<FirstMatchHandler> CODEC = ConditionalHandler.CODEC.listOf().map(_lambda_bridge_5(), _lambda_bridge_6());
   private final List<ConditionalHandler> blocks;
   private static String[] _c_d7c933 = new String[6];
   private static byte[][] _b_a2b59a = new byte[6][];

   private FirstMatchHandler(List<ConditionalHandler> var1) {
      this.blocks = var1;
   }

   @Override
   public boolean test(PlayerContext var1, PlaceholderApplier var2) {
      return this._native_api_13(var1, var2);
   }

   @Override
   public YamlValue encode() {
      return this._native_api_14();
   }

   public List<ConditionalHandler> blocks() {
      return this._native_api_15();
   }

   static {
      _str_chunk_0();
      _sec_9df72f();
   }

   private static Function _lambda_bridge_5() {
      return _jvm_bridge_16();
   }

   private static Function _lambda_bridge_6() {
      return _jvm_bridge_17();
   }

   private static void _sec_9df72f() {
   }

   private static YamlCodec _f_3d75d7() {
      return CODEC;
   }

   private static String _str_3e474f(int var0, int var1) {
      String var2 = _c_d7c933[var0];
      switch (var2 != null ? 354944565 : -1739077729) {
         case -1739077729:
            byte[] var3 = _b_a2b59a[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               56,
               -30,
               -31,
               122,
               82,
               -1,
               38,
               -65,
               65,
               -31,
               -78,
               118,
               35,
               -99,
               -63,
               -86,
               -38,
               46,
               -48,
               -46,
               -5,
               -83,
               108,
               107,
               107,
               -11,
               79,
               -128,
               64,
               42,
               14,
               -20
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -53410751 : -1501962084) {
                  case -1501962084:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_d7c933[var0] = var7;
                     return var7;
                  case -53410751:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-1029143233) {
                        case -1029143233:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case 354944565:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_a2b59a[0] = new byte[]{107, 87, -92, 105, 66, 95, 104, -96, 93, 15, -6, 100, 42, 57};
      _b_a2b59a[1] = new byte[]{-67, -109, -125, -5, -49, -118, 16, 62, -60, -123, -63, -7, -70, -28, -93, 59, 17, 88, -89, 83, 124, -56, 8, -26};
      _b_a2b59a[2] = new byte[]{115, -33, -34, 69, 90, -48, 15, -126, 87};
      _b_a2b59a[3] = new byte[]{-106, 33, 1, -77, -77, 49, -59};
      _b_a2b59a[4] = new byte[]{-71, -109, -126, 20, -57};
      _b_a2b59a[5] = new byte[]{40, 112, -94, 115, 66, 108};
   }

   private boolean _native_api_13(PlayerContext var1, PlaceholderApplier var2) {
      if ((8032 * 8033 & 1) != 0) {
         throw null;
      } else {
         try (EventTracer.TracerDepth var3 = var1.tracer()
               .enter(
                  new String(
                     new char[]{
                        (char)('\ua62c' ^ 'Ꙋ'),
                        (char)(20518 ^ 20559),
                        (char)('퉪' ^ '툘'),
                        (char)('\ue5cf' ^ '\ue5bc'),
                        (char)('몘' ^ '뫬'),
                        (char)('\ued85' ^ '\ueda8'),
                        (char)('뒯' ^ '듂'),
                        (char)(12883 ^ 12850),
                        (char)(11036 ^ 11112),
                        (char)('칿' ^ '츗'),
                        (char)('芴' ^ '芔'),
                        (char)(28667 ^ 28576)
                     }
                  ),
                  new String(
                     new char[]{
                        (char)('폜' ^ '펁'),
                        (char)('\ud9a5' ^ '\ud985'),
                        (char)(9079 ^ 9050),
                        (char)(14299 ^ 14309),
                        (char)(14936 ^ 14968),
                        (char)(15105 ^ 15140),
                        (char)(32351 ^ 32300)
                     }
                  )
               )) {
            var3.result((((145847177 ^ -145847176) + ((145847177 & -145847176) << 1)) != 0));
            Iterator var4 = this.blocks.iterator();

            while (var4.hasNext()) {
               ConditionalHandler var5 = (ConditionalHandler)var4.next();
               if (_jvm_bridge_18(var5, var1, var2)) {
                  return ((-1977862517 ^ -1977862518) != 0);
               }

               if (var4.hasNext()) {
                  var1.tracer().log("");
               }
            }

            var3.result(((-127663140 + 127663140) != 0));
         }

         return (((135731513 ^ -135731513) + ((135731513 & -135731513) << 1)) != 0);
      }
   }

   private YamlValue _native_api_14() {
      switch ((826 * 827 & 1) != 0 ? 427229474 : -342814957) {
         case -342814957:
            return _jvm_bridge_19().encode(this);
         case 427229474:
            throw null;
         default:
            throw null;
      }
   }

   private List<ConditionalHandler> _native_api_15() {
      switch ((3780 * 3781 & 1) != 0 ? -2138530445 : 779437477) {
         case -2138530445:
            throw null;
         case 779437477:
            return this.blocks;
         default:
            throw null;
      }
   }

   private static Function _jvm_bridge_16() {
      return FirstMatchHandler::new;
   }

   private static Function _jvm_bridge_17() {
      return FirstMatchHandler::blocks;
   }

   private static boolean _jvm_bridge_18(ConditionalHandler var0, PlayerContext var1, PlaceholderApplier var2) {
      return var0.test(var1, var2);
   }

   private static YamlCodec _jvm_bridge_19() {
      return _f_3d75d7();
   }
}
