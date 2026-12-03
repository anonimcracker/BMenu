package t.me.bruhstudio.bruhfunmenu.handler;

import dev.by1337.plc.PlaceholderApplier;
import dev.by1337.yaml.YamlValue;
import dev.by1337.yaml.codec.PipelineYamlCodecBuilder;
import dev.by1337.yaml.codec.YamlCodec;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.function.Supplier;
import t.me.bruhstudio.bruhfunmenu.command.Commands;
import t.me.bruhstudio.bruhfunmenu.command.PlayerContext;
import t.me.bruhstudio.bruhfunmenu.handler.trace.EventTracer;
import t.me.bruhstudio.bruhfunmenu.requirement.Requirement;
import t.me.bruhstudio.bruhfunmenu.yaml.dfu.KeyRenamer;

public class ConditionalHandler implements MenuEventHandler {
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
   public static final YamlCodec<ConditionalHandler> CODEC = PipelineYamlCodecBuilder.of(_lambda_bridge_21())
      .field(Requirement.Codec.allOf(), _str_2ff667(0, 725617423), _lambda_bridge_22(), _lambda_bridge_23())
      .field(Requirement.Codec.oneOf(), _str_2ff667(1, -1257678179), _lambda_bridge_24(), _lambda_bridge_25())
      .field(Requirement.Codec.oneOf(), _str_2ff667(2, 391237474), _lambda_bridge_26(), _lambda_bridge_27())
      .field(Commands.CODEC, _str_2ff667(3, -241527970), _lambda_bridge_28(), _lambda_bridge_29())
      .field(Commands.CODEC, _str_2ff667(4, 1407367747), _lambda_bridge_30(), _lambda_bridge_31())
      .build()
      .preDecode(
         new KeyRenamer(
            Map.of(
               _str_2ff667(5, 1009443420),
               _str_2ff667(0, 725617423),
               _str_2ff667(6, -1636593711),
               _str_2ff667(3, -241527970),
               _str_2ff667(7, 2025640850),
               _str_2ff667(4, 1407367747)
            )
         )
      )
      .whenPrimitive(Requirement.CODEC.map(_lambda_bridge_32(), _lambda_bridge_33()));
   private Requirement req;
   private Commands doCmds;
   private Commands elseCmds;
   private static String[] _c_89b2f8 = new String[14];
   private static byte[][] _b_795510 = new byte[14][];

   public ConditionalHandler() {
      this.req = Requirement.TRUE;
      this.doCmds = Commands.EMPTY;
      this.elseCmds = Commands.EMPTY;
   }

   public ConditionalHandler(Requirement var1, Commands var2, Commands var3) {
      this.req = var1;
      this.doCmds = var2;
      this.elseCmds = var3;
   }

   @Override
   public boolean test(PlayerContext var1, PlaceholderApplier var2) {
      return this._native_api_39(var1, var2);
   }

   @Override
   public YamlValue encode() {
      return this._native_api_40();
   }

   public Requirement req() {
      return this._native_api_41();
   }

   public Commands doCommands() {
      return this._native_api_42();
   }

   public Commands elseCommands() {
      return this._native_api_43();
   }

   private static <T> T unsupported(String var0) {
      return _native_api_44(var0);
   }

   static {
      _str_chunk_0();
      _sec_fd288e();
   }

   private static Supplier _lambda_bridge_21() {
      return _jvm_bridge_57();
   }

   private static Function _lambda_bridge_22() {
      return _jvm_bridge_58();
   }

   private static BiConsumer _lambda_bridge_23() {
      return _jvm_bridge_59();
   }

   private static Function _lambda_bridge_24() {
      return _jvm_bridge_60();
   }

   private static BiConsumer _lambda_bridge_25() {
      return _jvm_bridge_61();
   }

   private static Function _lambda_bridge_26() {
      return _jvm_bridge_62();
   }

   private static BiConsumer _lambda_bridge_27() {
      return _jvm_bridge_63();
   }

   private static Function _lambda_bridge_28() {
      return _jvm_bridge_64();
   }

   private static BiConsumer _lambda_bridge_29() {
      return _jvm_bridge_65();
   }

   private static Function _lambda_bridge_30() {
      return _jvm_bridge_66();
   }

   private static BiConsumer _lambda_bridge_31() {
      return _jvm_bridge_67();
   }

   private static Function _lambda_bridge_32() {
      return _jvm_bridge_68();
   }

   private static Function _lambda_bridge_33() {
      return _jvm_bridge_69();
   }

   private static void _sec_fd288e() {
   }

   private static YamlCodec _f_60b549() {
      return CODEC;
   }

   private static String _str_2ff667(int var0, int var1) {
      String var2 = _c_89b2f8[var0];
      switch (var2 != null ? -976653506 : -1469011705) {
         case -1469011705:
            byte[] var3 = _b_795510[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -44,
               109,
               -79,
               93,
               18,
               16,
               94,
               -19,
               -102,
               3,
               24,
               15,
               -120,
               -85,
               -91,
               -12,
               107,
               121,
               -96,
               -47,
               94,
               108,
               -124,
               -85,
               65,
               -44,
               9,
               32,
               41,
               52,
               -85,
               -109
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 1248439890 : -1155382899) {
                  case -1155382899:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_89b2f8[var0] = var7;
                     return var7;
                  case 1248439890:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-1314984217) {
                        case -1314984217:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case -976653506:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_795510[0] = new byte[]{-78, 0};
      _b_795510[1] = new byte[]{32, 81, -107, -121, -31, 47};
      _b_795510[2] = new byte[]{-33, -60, -51, 43, 28, -77};
      _b_795510[3] = new byte[]{-18, -111};
      _b_795510[4] = new byte[]{-14, -69, 32, 107};
      _b_795510[5] = new byte[]{-21, -25, -2, 2, 37};
      _b_795510[6] = new byte[]{102, -115, -81, -82, -94, -15, 73, 0};
      _b_795510[7] = new byte[]{34, -37, 99, 92, -33, -96, -115, -8, 101, -79, -54, 19, 105};
      _b_795510[8] = new byte[]{-127, -122, 82, -30, 4, -18, -74, 94, -128, -77, -10, -79, -121, 81};
      _b_795510[9] = new byte[]{-26, -22, 8, -112, 56, -109, -77, 32, -88, -111, -80, -52, -90, 36, 28, 41, 23, -7, 12, 28, 110, -1, 59, 106};
      _b_795510[10] = new byte[]{-127, 36, -43, 45, 4, 75, 44, -97, -110};
      _b_795510[11] = new byte[]{4, 33, -117, -33, -115, 81, 103};
      _b_795510[12] = new byte[]{-16, -118, 116, 125, 34};
      _b_795510[13] = new byte[]{106, 105, 42, 22, -84, 21};
   }

   private boolean _native_api_39(PlayerContext var1, PlaceholderApplier var2) {
      if ((7471 * 7472 & 1) != 0) {
         throw null;
      } else {
         try (EventTracer.TracerDepth var3 = var1.tracer()
               .enter(
                  new String(
                     new char[]{
                        (char)(27443 ^ 27482),
                        (char)(14285 ^ 14251),
                        (char)(6861 ^ 6880),
                        (char)('찅' ^ '챡'),
                        (char)('\ue131' ^ '\ue15e'),
                        (char)(32009 ^ 32041),
                        (char)('ꨞ' ^ 'ꩥ')
                     }
                  ),
                  new String(
                     new char[]{
                        (char)('핕' ^ '픨'),
                        (char)('ꐞ' ^ 'ꐾ'),
                        (char)('\ue652' ^ '\ue67f'),
                        (char)(25266 ^ 25228),
                        (char)('\ued6c' ^ '\ued4c'),
                        (char)(29635 ^ 29670),
                        (char)(21445 ^ 21430)
                     }
                  )
               )) {
            if (this.req.test(var1, var2)) {
               if (!_jvm_bridge_70(this.doCmds)) {
                  _jvm_bridge_71(this.doCmds, var1, var2);
               }

               var3.result(((1797438614 ^ 1797438615) != 0));
               return ((-10054405 + 10054406) != 0);
            }

            if (!_jvm_bridge_72(this.elseCmds)) {
               _jvm_bridge_73(this.elseCmds, var1, var2);
            }

            var3.result(((291185652 ^ 291185652) != 0));
         }

         return (((90504360 ^ -90504360) + ((90504360 & -90504360) << 1)) != 0);
      }
   }

   private YamlValue _native_api_40() {
      switch ((4583 * 4584 & 1) != 0 ? -887258087 : -1079905596) {
         case -1079905596:
            return _jvm_bridge_74().encode(this);
         case -887258087:
            throw null;
         default:
            throw null;
      }
   }

   private Requirement _native_api_41() {
      switch ((9217 * 9218 & 1) != 0 ? -1878726552 : -1578075895) {
         case -1878726552:
            throw null;
         case -1578075895:
            return this.req;
         default:
            throw null;
      }
   }

   private Commands _native_api_42() {
      switch ((7177 * 7178 & 1) != 0 ? 925854242 : -851830897) {
         case -851830897:
            return this.doCmds;
         case 925854242:
            throw null;
         default:
            throw null;
      }
   }

   private Commands _native_api_43() {
      switch ((7813 * 7814 & 1) != 0 ? -325463840 : 1609015864) {
         case -325463840:
            throw null;
         case 1609015864:
            return this.elseCmds;
         default:
            throw null;
      }
   }

   private static <T> T _native_api_44(String var0) {
      switch ((3072 * 3073 & 1) != 0 ? -1566646328 : -306209807) {
         case -1566646328:
            throw null;
         case -306209807:
            throw new UnsupportedOperationException(var0);
         default:
            throw null;
      }
   }

   private static Requirement _native_api_45(ConditionalHandler var0) {
      switch ((3800 * 3801 & 1) != 0 ? -1017342673 : -407269534) {
         case -1017342673:
            throw null;
         case -407269534:
            return var0.req;
         default:
            throw null;
      }
   }

   private static ConditionalHandler _native_api_46(Requirement var0) {
      switch ((1903 * 1904 & 1) != 0 ? -1380773173 : 230232906) {
         case -1380773173:
            throw null;
         case 230232906:
            return new ConditionalHandler(var0, Commands.EMPTY, Commands.EMPTY);
         default:
            throw null;
      }
   }

   private static void _native_api_47(ConditionalHandler var0, Commands var1) {
      switch ((1577 * 1578 & 1) != 0 ? -1897590408 : -848683886) {
         case -1897590408:
            throw null;
         case -848683886:
            var0.elseCmds = var1;
            return;
         default:
            throw null;
      }
   }

   private static Commands _native_api_48(ConditionalHandler var0) {
      switch ((5439 * 5440 & 1) != 0 ? -1483519276 : -183414588) {
         case -1483519276:
            throw null;
         case -183414588:
            return var0.elseCmds;
         default:
            throw null;
      }
   }

   private static void _native_api_49(ConditionalHandler var0, Commands var1) {
      switch ((847 * 848 & 1) != 0 ? 222940481 : -817565858) {
         case -817565858:
            var0.doCmds = var1;
            return;
         case 222940481:
            throw null;
         default:
            throw null;
      }
   }

   private static Commands _native_api_50(ConditionalHandler var0) {
      switch ((7560 * 7561 & 1) != 0 ? 2104632069 : -1362450492) {
         case -1362450492:
            return var0.doCmds;
         case 2104632069:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_51(ConditionalHandler var0, Requirement var1) {
      switch ((4958 * 4959 & 1) != 0 ? 989917060 : 186540162) {
         case 186540162:
            var0.req = var1;
            return;
         case 989917060:
            throw null;
         default:
            throw null;
      }
   }

   private static Requirement _native_api_52(ConditionalHandler var0) {
      switch ((9260 * 9261 & 1) != 0 ? 241045498 : 1913174916) {
         case 241045498:
            throw null;
         case 1913174916:
            return null;
         default:
            throw null;
      }
   }

   private static void _native_api_53(ConditionalHandler var0, Requirement var1) {
      switch ((5975 * 5976 & 1) != 0 ? 1033810299 : 1106078510) {
         case 1033810299:
            throw null;
         case 1106078510:
            var0.req = var1;
            return;
         default:
            throw null;
      }
   }

   private static Requirement _native_api_54(ConditionalHandler var0) {
      switch ((5259 * 5260 & 1) != 0 ? 1257099389 : -1225515238) {
         case -1225515238:
            return null;
         case 1257099389:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_55(ConditionalHandler var0, Requirement var1) {
      switch ((270 * 271 & 1) != 0 ? 494470474 : 318138272) {
         case 318138272:
            var0.req = var1;
            return;
         case 494470474:
            throw null;
         default:
            throw null;
      }
   }

   private static Requirement _native_api_56(ConditionalHandler var0) {
      switch ((8761 * 8762 & 1) != 0 ? 1651576223 : 476041662) {
         case 476041662:
            return var0.req;
         case 1651576223:
            throw null;
         default:
            throw null;
      }
   }

   private static Supplier _jvm_bridge_57() {
      return ConditionalHandler::new;
   }

   private static Function _jvm_bridge_58() {
      return var0 -> _native_api_56(var0);
   }

   private static BiConsumer _jvm_bridge_59() {
      return (var0, var1) -> _native_api_55(var0, var1);
   }

   private static Function _jvm_bridge_60() {
      return var0 -> _native_api_54(var0);
   }

   private static BiConsumer _jvm_bridge_61() {
      return (var0, var1) -> _native_api_53(var0, var1);
   }

   private static Function _jvm_bridge_62() {
      return var0 -> _native_api_52(var0);
   }

   private static BiConsumer _jvm_bridge_63() {
      return (var0, var1) -> _native_api_51(var0, var1);
   }

   private static Function _jvm_bridge_64() {
      return var0 -> _native_api_50(var0);
   }

   private static BiConsumer _jvm_bridge_65() {
      return (var0, var1) -> _native_api_49(var0, var1);
   }

   private static Function _jvm_bridge_66() {
      return var0 -> _native_api_48(var0);
   }

   private static BiConsumer _jvm_bridge_67() {
      return (var0, var1) -> _native_api_47(var0, var1);
   }

   private static Function _jvm_bridge_68() {
      return var0 -> _native_api_46(var0);
   }

   private static Function _jvm_bridge_69() {
      return var0 -> _native_api_45(var0);
   }

   private static boolean _jvm_bridge_70(Commands var0) {
      return var0.isEmpty();
   }

   private static boolean _jvm_bridge_71(Commands var0, PlayerContext var1, PlaceholderApplier var2) {
      return var0.test(var1, var2);
   }

   private static boolean _jvm_bridge_72(Commands var0) {
      return var0.isEmpty();
   }

   private static boolean _jvm_bridge_73(Commands var0, PlayerContext var1, PlaceholderApplier var2) {
      return var0.test(var1, var2);
   }

   private static YamlCodec _jvm_bridge_74() {
      return _f_60b549();
   }
}
