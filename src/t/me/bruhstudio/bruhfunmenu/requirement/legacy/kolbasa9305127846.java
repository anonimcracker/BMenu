package t.me.bruhstudio.bruhfunmenu.requirement.legacy;

import dev.by1337.yaml.YamlMap;
import dev.by1337.yaml.YamlValue;
import dev.by1337.yaml.codec.DataResult;
import dev.by1337.yaml.codec.YamlCodec;
import dev.by1337.yaml.codec.DataResult.ThrowingFunction;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import t.me.bruhstudio.bruhfunmenu.command.Commands;
import t.me.bruhstudio.bruhfunmenu.handler.ConditionalHandler;
import t.me.bruhstudio.bruhfunmenu.requirement.MathRequirement;
import t.me.bruhstudio.bruhfunmenu.requirement.PermissionRequirement;
import t.me.bruhstudio.bruhfunmenu.requirement.RegexRequirement;
import t.me.bruhstudio.bruhfunmenu.requirement.StringsRequirement;
import t.me.bruhstudio.bruhfunmenu.yaml.dfu.kolbasa8702159346;

public class kolbasa9305127846 {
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
   private static final YamlCodec<Map<String, YamlMap>> kolbasa8207153496 = YamlCodec.mapOf(YamlCodec.STRING, YamlCodec.YAML_MAP);
   private static String[] _c_303c7b = new String[40];
   private static byte[][] _b_26a9b6 = new byte[40][];

   public static Requirements kolbasa4637258091(YamlValue var0) {
      switch ((5067 * 5068 & 1) != 0 ? -965112079 : 1909619389) {
         case -965112079:
            throw null;
         case 1909619389:
            return new Requirements(_jvm_bridge_15(var0));
         default:
            throw null;
      }
   }

   public static List<ConditionalHandler> kolbasa0685723419(YamlValue var0) {
      switch ((3154 * 3155 & 1) != 0 ? -129398392 : -1103464492) {
         case -1103464492:
            switch (_jvm_bridge_16(var0) ? 488041763 : 536512096) {
               case 488041763:
                  return List.of((ConditionalHandler)_jvm_bridge_17(var0).getOrThrow());
               case 536512096:
                  ArrayList var1 = new ArrayList();
                  Map var2 = (Map)_jvm_bridge_19(var0, _jvm_bridge_18()).getOrThrow();
                  Iterator var3 = var2.values().iterator();

                  while (true) {
                     switch (var3.hasNext() ? 108451540 : -2011308187) {
                        case -2011308187:
                           return var1;
                        case 108451540:
                           YamlMap var4 = (YamlMap)var3.next();
                           var1.add((ConditionalHandler)_jvm_bridge_21(_jvm_bridge_20(var4)).getOrThrow());
                           switch (-988659748) {
                              case -988659748:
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
         case -129398392:
            throw null;
         default:
            throw null;
      }
   }

   public static DataResult<ConditionalHandler> kolbasa6179543280(YamlValue var0) {
      switch ((1097 * 1098 & 1) != 0 ? 273135395 : 781401342) {
         case 273135395:
            throw null;
         case 781401342:
            return _jvm_bridge_22(kolbasa8702159346.kolbasa0682514397.apply(var0)).flatMap(_jvm_bridge_23());
         default:
            throw null;
      }
   }

   private static DataResult kolbasa5837410926(YamlMap var0) throws Exception {
      switch ((5302 * 5303 & 1) != 0 ? -772068881 : 400401123) {
         case -772068881:
            throw null;
         case 400401123:
            DataResult var1 = _jvm_bridge_25(_jvm_bridge_24(var0, _str_50d719(0, 472220411)), YamlCodec.STRING);
            switch (!var1.hasResult() ? 882030395 : -1563676983) {
               case -1563676983:
                  String var2;
                  Commands var3;
                  Commands var4;
                  int var6;
                  var2 = (String)var1.result();
                  var3 = (Commands)_jvm_bridge_28(_jvm_bridge_27(var0, _str_50d719(1, -2112590184)), Commands.CODEC, Commands.EMPTY).getOrThrow();
                  var4 = (Commands)_jvm_bridge_30(_jvm_bridge_29(var0, _str_50d719(2, 541766434)), Commands.CODEC, Commands.EMPTY).getOrThrow();
                  var6 = -1792974644 ^ 1792974643;
                  label362:
                  switch (var2.hashCode()) {
                     case -1450083978:
                        switch (var2.equals(_str_50d719(24, -921149238)) ? 1240734686 : -975450415) {
                           case -975450415:
                              break label362;
                           case 1240734686:
                              var6 = (40809497 ^ -40809476) + ((40809497 & -40809476) << 1);
                              switch (236703917) {
                                 case 236703917:
                                    break label362;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case -1364181836:
                        switch (var2.equals(_str_50d719(11, -800595187)) ? -442718580 : 1130391309) {
                           case -442718580:
                              var6 = -871514153 ^ -871514145;
                              switch (1363303348) {
                                 case 1363303348:
                                    break label362;
                                 default:
                                    throw null;
                              }
                           case 1130391309:
                              break label362;
                           default:
                              throw null;
                        }
                     case -1192613419:
                        switch (var2.equals(_str_50d719(12, 1992144856)) ? 231958828 : 1235845996) {
                           case 231958828:
                              var6 = (169126262 ^ -169126253) + ((169126262 & -169126253) << 1);
                              switch (-2114846102) {
                                 case -2114846102:
                                    break label362;
                                 default:
                                    throw null;
                              }
                           case 1235845996:
                              break label362;
                           default:
                              throw null;
                        }
                     case -1093502642:
                        switch (var2.equals(_str_50d719(15, 1499835847)) ? 1276144074 : 1887646231) {
                           case 1276144074:
                              var6 = (168033080 ^ -168033068) + ((168033080 & -168033068) << 1);
                              switch (-1327321254) {
                                 case -1327321254:
                                    break label362;
                                 default:
                                    throw null;
                              }
                           case 1887646231:
                              break label362;
                           default:
                              throw null;
                        }
                     case -761261299:
                        switch (var2.equals(_str_50d719(16, -11266033)) ? -1542076140 : -1975422725) {
                           case -1975422725:
                              break label362;
                           case -1542076140:
                              var6 = (64536904 ^ -64536891) + ((64536904 & -64536891) << 1);
                              switch (-1347652014) {
                                 case -1347652014:
                                    break label362;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case -236813650:
                        switch (var2.equals(_str_50d719(7, 1335971804)) ? 2018673179 : -1866095497) {
                           case -1866095497:
                              break label362;
                           case 2018673179:
                              var6 = (41112320 ^ -41112316) + ((41112320 & -41112316) << 1);
                              switch (749784387) {
                                 case 749784387:
                                    break label362;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case 109:
                        switch (var2.equals(_str_50d719(5, 187839853)) ? -1791683866 : -1688786614) {
                           case -1791683866:
                              var6 = -58718070 + 58718072;
                              switch (-585280131) {
                                 case -585280131:
                                    break label362;
                                 default:
                                    throw null;
                              }
                           case -1688786614:
                              break label362;
                           default:
                              throw null;
                        }
                     case 1132:
                        switch (var2.equals(_str_50d719(6, -1452762724)) ? -470777109 : 917163979) {
                           case -470777109:
                              var6 = 2135446662 ^ 2135446661;
                              switch (-984732555) {
                                 case -984732555:
                                    break label362;
                                 default:
                                    throw null;
                              }
                           case 917163979:
                              break label362;
                           default:
                              throw null;
                        }
                     case 3336:
                        switch (var2.equals(_str_50d719(25, 1867442459)) ? -1239306436 : 381500033) {
                           case -1239306436:
                              var6 = (63186388 ^ -63186366) + ((63186388 & -63186366) << 1);
                              switch (257084892) {
                                 case 257084892:
                                    break label362;
                                 default:
                                    throw null;
                              }
                           case 381500033:
                              break label362;
                           default:
                              throw null;
                        }
                     case 3643:
                        switch (var2.equals(_str_50d719(21, -425166729)) ? 1558990105 : -565670034) {
                           case -565670034:
                              break label362;
                           case 1558990105:
                              var6 = (255271864 ^ -255271846) + ((255271864 & -255271846) << 1);
                              switch (-1590788054) {
                                 case -1590788054:
                                    break label362;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case 3664:
                        switch (var2.equals(_str_50d719(17, -1651738372)) ? 834602974 : 18785102) {
                           case 18785102:
                              break label362;
                           case 834602974:
                              var6 = -1724716742 ^ -1724716748;
                              switch (169838532) {
                                 case 169838532:
                                    break label362;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case 3666:
                        switch (var2.equals(_str_50d719(9, -1814580148)) ? -1540126426 : -358778895) {
                           case -1540126426:
                              var6 = 2122689193 ^ 2122689199;
                              switch (-989467037) {
                                 case -989467037:
                                    break label362;
                                 default:
                                    throw null;
                              }
                           case -358778895:
                              break label362;
                           default:
                              throw null;
                        }
                     case 35049:
                        switch (var2.equals(_str_50d719(26, 226962949)) ? -968485465 : -1539800272) {
                           case -1539800272:
                              break label362;
                           case -968485465:
                              var6 = -1173318798 ^ -1173318811;
                              break label362;
                           default:
                              throw null;
                        }
                     case 35356:
                        switch (var2.equals(_str_50d719(22, -2065621877)) ? -1999598813 : -1163921199) {
                           case -1999598813:
                              var6 = (22644327 ^ -22644308) + ((22644327 & -22644308) << 1);
                              switch (-612996991) {
                                 case -612996991:
                                    break label362;
                                 default:
                                    throw null;
                              }
                           case -1163921199:
                              break label362;
                           default:
                              throw null;
                        }
                     case 35377:
                        switch (var2.equals(_str_50d719(18, 63095878)) ? 1722273059 : -28934892) {
                           case -28934892:
                              break label362;
                           case 1722273059:
                              var6 = 2049858745 ^ 2049858742;
                              switch (727605264) {
                                 case 727605264:
                                    break label362;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case 35379:
                        switch (var2.equals(_str_50d719(10, 839835122)) ? 1479305216 : 1158657288) {
                           case 1158657288:
                              break label362;
                           case 1479305216:
                              var6 = -226917111 + 226917118;
                              switch (902801104) {
                                 case 902801104:
                                    break label362;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case 113751:
                        switch (var2.equals(_str_50d719(13, 351694417)) ? -1123722166 : 1300286823) {
                           case -1123722166:
                              var6 = -48707088 + 48707098;
                              switch (-913736869) {
                                 case -913736869:
                                    break label362;
                                 default:
                                    throw null;
                              }
                           case 1300286823:
                              break label362;
                           default:
                              throw null;
                        }
                     case 1096854:
                        switch (var2.equals(_str_50d719(14, -1154711454)) ? -872098101 : 2051496799) {
                           case -872098101:
                              var6 = 561773665 ^ 561773674;
                              switch (-234194054) {
                                 case -234194054:
                                    break label362;
                                 default:
                                    throw null;
                              }
                           case 2051496799:
                              break label362;
                           default:
                              throw null;
                        }
                     case 3344136:
                        switch (var2.equals(_str_50d719(3, -964504486)) ? -954699395 : 748673083) {
                           case -954699395:
                              var6 = -5229371 + 5229371;
                              switch (-1268098169) {
                                 case -1268098169:
                                    break label362;
                                 default:
                                    throw null;
                              }
                           case 748673083:
                              break label362;
                           default:
                              throw null;
                        }
                     case 33820329:
                        switch (var2.equals(_str_50d719(4, 1694071875)) ? -897781206 : 1929527250) {
                           case -897781206:
                              var6 = (149548503 ^ -149548502) + ((149548503 & -149548502) << 1);
                              switch (1122455104) {
                                 case 1122455104:
                                    break label362;
                                 default:
                                    throw null;
                              }
                           case 1929527250:
                              break label362;
                           default:
                              throw null;
                        }
                     case 259620909:
                        switch (var2.equals(_str_50d719(8, -308317600)) ? -88582944 : -1940009191) {
                           case -1940009191:
                              break label362;
                           case -88582944:
                              var6 = -167378704 ^ -167378699;
                              switch (-654781988) {
                                 case -654781988:
                                    break label362;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case 340313877:
                        switch (var2.equals(_str_50d719(23, 719290376)) ? 1338229572 : 1425543151) {
                           case 1338229572:
                              var6 = (114536971 ^ -114536951) + ((114536971 & -114536951) << 1);
                              switch (26867345) {
                                 case 26867345:
                                    break label362;
                                 default:
                                    throw null;
                              }
                           case 1425543151:
                              break label362;
                           default:
                              throw null;
                        }
                     case 918871642:
                        switch (var2.equals(_str_50d719(19, -1573161129)) ? -1911292132 : 1146463500) {
                           case -1911292132:
                              var6 = 1533324207 ^ 1533324223;
                              switch (1153997634) {
                                 case 1153997634:
                                    break label362;
                                 default:
                                    throw null;
                              }
                           case 1146463500:
                              break label362;
                           default:
                              throw null;
                        }
                     case 1415306201:
                        switch (var2.equals(_str_50d719(20, 1081199755)) ? -1680189516 : 32496379) {
                           case -1680189516:
                              var6 = (264670710 ^ -264670693) + ((264670710 & -264670693) << 1);
                              switch (1334863358) {
                                 case 1334863358:
                                    break;
                                 default:
                                    throw null;
                              }
                           case 32496379:
                              break;
                           default:
                              throw null;
                        }
                  }

                  switch (var6) {
                     case 0:
                     case 1:
                     case 2:
                     case 3:
                        return _jvm_bridge_33(
                           new ConditionalHandler(
                              new MathRequirement((String)_jvm_bridge_32(_jvm_bridge_31(var0, _str_50d719(27, -1275217870))).getOrThrow()), var3, var4
                           )
                        );
                     case 4:
                     case 5:
                     case 6:
                     case 7:
                        StringsRequirement var12 = new StringsRequirement(
                           StringsRequirement.Operation.EQUALS,
                           (String)_jvm_bridge_35(_jvm_bridge_34(var0, _str_50d719(28, 1379289251))).getOrThrow(),
                           (String)_jvm_bridge_37(_jvm_bridge_36(var0, _str_50d719(29, -261310528))).getOrThrow()
                        );
                        switch (var2.startsWith(_str_50d719(30, -1767567830)) ? 384299644 : -1049907686) {
                           case 384299644:
                              var12 = _jvm_bridge_38(var12);
                           case -1049907686:
                              return _jvm_bridge_39(new ConditionalHandler(var12, var3, var4));
                           default:
                              throw null;
                        }
                     case 8:
                     case 9:
                     case 10:
                     case 11:
                        StringsRequirement var11 = new StringsRequirement(
                           StringsRequirement.Operation.EQUALS_IGNORE_CASE,
                           (String)_jvm_bridge_41(_jvm_bridge_40(var0, _str_50d719(28, 1379289251))).getOrThrow(),
                           (String)_jvm_bridge_43(_jvm_bridge_42(var0, _str_50d719(29, -261310528))).getOrThrow()
                        );
                        switch (var2.startsWith(_str_50d719(30, -1767567830)) ? 1852526935 : 619688592) {
                           case 1852526935:
                              var11 = _jvm_bridge_44(var11);
                           case 619688592:
                              return _jvm_bridge_45(new ConditionalHandler(var11, var3, var4));
                           default:
                              throw null;
                        }
                     case 12:
                     case 13:
                     case 14:
                     case 15:
                        StringsRequirement var10 = new StringsRequirement(
                           StringsRequirement.Operation.CONTAINS,
                           (String)_jvm_bridge_47(_jvm_bridge_46(var0, _str_50d719(28, 1379289251))).getOrThrow(),
                           (String)_jvm_bridge_49(_jvm_bridge_48(var0, _str_50d719(29, -261310528))).getOrThrow()
                        );
                        switch (var2.startsWith(_str_50d719(30, -1767567830)) ? 851203781 : -1732647734) {
                           case 851203781:
                              var10 = _jvm_bridge_50(var10);
                           case -1732647734:
                              return _jvm_bridge_51(new ConditionalHandler(var10, var3, var4));
                           default:
                              throw null;
                        }
                     case 16:
                     case 17:
                     case 18:
                     case 19:
                        RegexRequirement var9 = new RegexRequirement(
                           var2.startsWith(_str_50d719(30, -1767567830)),
                           (String)_jvm_bridge_53(_jvm_bridge_52(var0, _str_50d719(31, 882095427))).getOrThrow(),
                           (String)_jvm_bridge_55(_jvm_bridge_54(var0, _str_50d719(28, 1379289251))).getOrThrow()
                        );
                        return _jvm_bridge_56(new ConditionalHandler(var9, var3, var4));
                     case 20:
                     case 21:
                     case 22:
                     case 23:
                        PermissionRequirement var7 = new PermissionRequirement(
                           var2.startsWith(_str_50d719(30, -1767567830)),
                           (String)_jvm_bridge_58(_jvm_bridge_57(var0, _str_50d719(32, -624139461))).getOrThrow()
                        );
                        return _jvm_bridge_59(new ConditionalHandler(var7, var3, var4));
                     default:
                        return _jvm_bridge_60(_str_50d719(33, 2030234683) + var2);
                  }
               case 882030395:
                  return _jvm_bridge_26(var1.error());
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   static {
      _str_chunk_0();
      _str_chunk_1();
      _str_chunk_2();
      _sec_ffc765();
   }

   private static ThrowingFunction _lambda_bridge_6() {
      return _jvm_bridge_61();
   }

   private static void _sec_ffc765() {
   }

   private static YamlCodec _f_53e864() {
      return kolbasa8207153496;
   }

   private static String _str_50d719(int var0, int var1) {
      String var2 = _c_303c7b[var0];
      switch (var2 != null ? 2064026778 : 854112569) {
         case 854112569:
            byte[] var3 = _b_26a9b6[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -66,
               -33,
               53,
               54,
               65,
               -6,
               -99,
               -29,
               44,
               -103,
               -68,
               90,
               -125,
               -19,
               23,
               -43,
               74,
               -5,
               -69,
               105,
               -34,
               -70,
               -125,
               -24,
               -18,
               -93,
               -27,
               -39,
               -8,
               60,
               -1,
               -102
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 815433358 : 133550844) {
                  case 133550844:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_303c7b[var0] = var7;
                     return var7;
                  case 815433358:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-1079017130) {
                        case -1079017130:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case 2064026778:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_26a9b6[0] = new byte[]{49, 36, 96, 79};
      _b_26a9b6[1] = new byte[]{66, -34};
      _b_26a9b6[2] = new byte[]{-7, 0, 12, 115};
      _b_26a9b6[3] = new byte[]{-119, 106, -61, -104};
      _b_26a9b6[4] = new byte[]{-36, -50, -83, 38, 106};
      _b_26a9b6[5] = new byte[]{-66};
      _b_26a9b6[6] = new byte[]{3, 43};
      _b_26a9b6[7] = new byte[]{17, -28, -26, 16, -13, -46, 28, -55, -127, -93, 124, 121, 44};
      _b_26a9b6[8] = new byte[]{-1, -34, -34, -87, 72, -26, 101, 46, 41, -102, 86, -42, -113, -20};
      _b_26a9b6[9] = new byte[]{-127, 14};
      _b_26a9b6[10] = new byte[]{109, 113, 94};
      _b_26a9b6[11] = new byte[]{-64, 72, 0, -113, 34, 126, -6, 86, 80, 15, -102, -26, -3, 46, 57, 98, 41, 119, -114, -36, -80, 56, -73, 93};
      _b_26a9b6[12] = new byte[]{71, 27, -4, 50, -16, 35, 71, -75, -111, 95, 116, 77, 55, 41, -118, -54, -11, 34, 105, 109, 99, 110, 95, -19, 83};
      _b_26a9b6[13] = new byte[]{-100, -44, -86};
      _b_26a9b6[14] = new byte[]{-3, 44, 124, -28};
   }

   private static void _str_chunk_1() {
      _b_26a9b6[15] = new byte[]{10, 6, 34, 6, -24, 48, -40, -39, -124, 90, -83, 98, 45, 46, 1};
      _b_26a9b6[16] = new byte[]{-112, -76, 21, -69, 39, -116, -82, 60, 64, -18, -122, -47, -19, -100, 45, 89};
      _b_26a9b6[17] = new byte[]{49, -60};
      _b_26a9b6[18] = new byte[]{-39, 104, -108};
      _b_26a9b6[19] = new byte[]{-101, -51, 105, -15, 110, -83, -53, 32, 15, -115, -17, -99, -89};
      _b_26a9b6[20] = new byte[]{20, 97, 33, 17, -81, 78, -52, -50, -58, 33, -82, 114, 109, 82};
      _b_26a9b6[21] = new byte[]{-69, -54};
      _b_26a9b6[22] = new byte[]{20, -79, -71};
      _b_26a9b6[23] = new byte[]{-34, 62, -103, 60, 57, 31, 48, -92, 77, 106, 16, 25, -28, 3};
      _b_26a9b6[24] = new byte[]{85, -41, 76, -116, -85, -22, -32, 88, -117, -112, -41, -32, 32, -30, 97};
      _b_26a9b6[25] = new byte[]{-51, 70};
      _b_26a9b6[26] = new byte[]{-102, -103, -62};
      _b_26a9b6[27] = new byte[]{-23, 31, -72, -9, 22, 49, 19, 57, 113, 79};
      _b_26a9b6[28] = new byte[]{116, -7, 115, 17, -106};
      _b_26a9b6[29] = new byte[]{17, 29, 45, -74, -12, 57};
   }

   private static void _str_chunk_2() {
      _b_26a9b6[30] = new byte[]{-75};
      _b_26a9b6[31] = new byte[]{-113, 15, -63, 103, 122};
      _b_26a9b6[32] = new byte[]{-11, -39, -117, -127, 19, -22, 34, 80, 120, -108};
      _b_26a9b6[33] = new byte[]{-16, 93, 92, 33, 21, 97, -15, -70, 99, 12, -50, 70, -104};
      _b_26a9b6[34] = new byte[]{25, -23, 41, 76, -91, -39, -118, -107, -60, -12, -83, 33, 126, -54};
      _b_26a9b6[35] = new byte[]{120, -111, -13, -30, -97, -80, 15, 55, -22, -62, 107, -128, 89, -85, -47, 17, -62, -78, 104, -67, 26, -32, 67, 48};
      _b_26a9b6[36] = new byte[]{-128, -10, -83, 96, 60, -63, 19, -73, 79};
      _b_26a9b6[37] = new byte[]{40, 51, 113, -111, -104, 27, -38};
      _b_26a9b6[38] = new byte[]{127, -89, 79, 55, -108};
      _b_26a9b6[39] = new byte[]{95, -89, 25, 88, -96, -125};
   }

   private static List _jvm_bridge_15(YamlValue var0) {
      return kolbasa0685723419(var0);
   }

   private static boolean _jvm_bridge_16(YamlValue var0) {
      return var0.isMap();
   }

   private static DataResult _jvm_bridge_17(YamlValue var0) {
      return kolbasa6179543280(var0);
   }

   private static YamlCodec _jvm_bridge_18() {
      return _f_53e864();
   }

   private static DataResult _jvm_bridge_19(YamlValue var0, YamlCodec var1) {
      return var0.decode(var1);
   }

   private static YamlValue _jvm_bridge_20(YamlMap var0) {
      return var0.get();
   }

   private static DataResult _jvm_bridge_21(YamlValue var0) {
      return kolbasa6179543280(var0);
   }

   private static DataResult _jvm_bridge_22(YamlValue var0) {
      return var0.asYamlMap();
   }

   private static ThrowingFunction _jvm_bridge_23() {
      return _lambda_bridge_6();
   }

   private static YamlValue _jvm_bridge_24(YamlMap var0, String var1) {
      return var0.get(var1);
   }

   private static DataResult _jvm_bridge_25(YamlValue var0, YamlCodec var1) {
      return var0.decode(var1);
   }

   private static DataResult _jvm_bridge_26(String var0) {
      return DataResult.error(var0);
   }

   private static YamlValue _jvm_bridge_27(YamlMap var0, String var1) {
      return var0.get(var1);
   }

   private static DataResult _jvm_bridge_28(YamlValue var0, YamlCodec var1, Object var2) {
      return var0.decode(var1, var2);
   }

   private static YamlValue _jvm_bridge_29(YamlMap var0, String var1) {
      return var0.get(var1);
   }

   private static DataResult _jvm_bridge_30(YamlValue var0, YamlCodec var1, Object var2) {
      return var0.decode(var1, var2);
   }

   private static YamlValue _jvm_bridge_31(YamlMap var0, String var1) {
      return var0.get(var1);
   }

   private static DataResult _jvm_bridge_32(YamlValue var0) {
      return var0.asString();
   }

   private static DataResult _jvm_bridge_33(Object var0) {
      return DataResult.success(var0);
   }

   private static YamlValue _jvm_bridge_34(YamlMap var0, String var1) {
      return var0.get(var1);
   }

   private static DataResult _jvm_bridge_35(YamlValue var0) {
      return var0.asString();
   }

   private static YamlValue _jvm_bridge_36(YamlMap var0, String var1) {
      return var0.get(var1);
   }

   private static DataResult _jvm_bridge_37(YamlValue var0) {
      return var0.asString();
   }

   private static StringsRequirement _jvm_bridge_38(StringsRequirement var0) {
      return var0.invert();
   }

   private static DataResult _jvm_bridge_39(Object var0) {
      return DataResult.success(var0);
   }

   private static YamlValue _jvm_bridge_40(YamlMap var0, String var1) {
      return var0.get(var1);
   }

   private static DataResult _jvm_bridge_41(YamlValue var0) {
      return var0.asString();
   }

   private static YamlValue _jvm_bridge_42(YamlMap var0, String var1) {
      return var0.get(var1);
   }

   private static DataResult _jvm_bridge_43(YamlValue var0) {
      return var0.asString();
   }

   private static StringsRequirement _jvm_bridge_44(StringsRequirement var0) {
      return var0.invert();
   }

   private static DataResult _jvm_bridge_45(Object var0) {
      return DataResult.success(var0);
   }

   private static YamlValue _jvm_bridge_46(YamlMap var0, String var1) {
      return var0.get(var1);
   }

   private static DataResult _jvm_bridge_47(YamlValue var0) {
      return var0.asString();
   }

   private static YamlValue _jvm_bridge_48(YamlMap var0, String var1) {
      return var0.get(var1);
   }

   private static DataResult _jvm_bridge_49(YamlValue var0) {
      return var0.asString();
   }

   private static StringsRequirement _jvm_bridge_50(StringsRequirement var0) {
      return var0.invert();
   }

   private static DataResult _jvm_bridge_51(Object var0) {
      return DataResult.success(var0);
   }

   private static YamlValue _jvm_bridge_52(YamlMap var0, String var1) {
      return var0.get(var1);
   }

   private static DataResult _jvm_bridge_53(YamlValue var0) {
      return var0.asString();
   }

   private static YamlValue _jvm_bridge_54(YamlMap var0, String var1) {
      return var0.get(var1);
   }

   private static DataResult _jvm_bridge_55(YamlValue var0) {
      return var0.asString();
   }

   private static DataResult _jvm_bridge_56(Object var0) {
      return DataResult.success(var0);
   }

   private static YamlValue _jvm_bridge_57(YamlMap var0, String var1) {
      return var0.get(var1);
   }

   private static DataResult _jvm_bridge_58(YamlValue var0) {
      return var0.asString();
   }

   private static DataResult _jvm_bridge_59(Object var0) {
      return DataResult.success(var0);
   }

   private static DataResult _jvm_bridge_60(String var0) {
      return DataResult.error(var0);
   }

   private static ThrowingFunction _jvm_bridge_61() {
      return kolbasa9305127846::kolbasa5837410926;
   }
}
