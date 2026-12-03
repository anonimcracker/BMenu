package t.me.bruhstudio.bruhfunmenu.requirement;

import dev.by1337.yaml.YamlValue;
import java.nio.charset.StandardCharsets;

public class RequirementFactory {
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
   private static String[] _c_3c7b62;
   private static byte[][] _b_cd8dc1;

   public static Requirement fromString(String var0) {
      return _native_api_9(var0);
   }

   private static Requirement fromString0(String var0) {
      return _native_api_10(var0);
   }

   private static void _sec_744ff8() {
   }

   static {
      _native_clinit_11();
   }

   private static String _str_1e851d(int var0, int var1) {
      String var2 = _c_3c7b62[var0];
      switch (var2 != null ? -1872810190 : 293677898) {
         case -1872810190:
            return var2;
         case 293677898:
            byte[] var3 = _b_cd8dc1[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               37, -68, -7, 58, 84, -61, 63, 98, 55, -91, 27, -15, 95, -70, -106, 72, -35, -101, 58, 8, -115, 80, -86, -106, 114, 111, -32, -1, -53, 88, 40, -4
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 554558224 : 438295978) {
                  case 438295978:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_3c7b62[var0] = var7;
                     return var7;
                  case 554558224:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-735180735) {
                        case -735180735:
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
      _b_cd8dc1[0] = new byte[]{106, -63, 37, 45};
      _b_cd8dc1[1] = new byte[]{-59, -67, 10, -91, -73};
      _b_cd8dc1[2] = new byte[]{50, -109, 77};
      _b_cd8dc1[3] = new byte[]{-85, 48, -106, -31};
      _b_cd8dc1[4] = new byte[]{72};
      _b_cd8dc1[5] = new byte[]{119};
      _b_cd8dc1[6] = new byte[]{-84, -7, 125, -113, -47, -102};
      _b_cd8dc1[7] = new byte[]{-102, 104, -80, 122, -72, 27, 106};
      _b_cd8dc1[8] = new byte[]{-119, 82, -118, -36, -69, 56, 71, -120, -44, 16, 101, 22, -87, 69};
      _b_cd8dc1[9] = new byte[]{94, 38, -42, -82, 55, 93, 68, -10, 76, 42, 37, 107, 56, 40, -71, -52, -24, 6, 0, -100, -12, -34, -125, 14};
      _b_cd8dc1[10] = new byte[]{8, 111, 8, 19, 58, 2, -40, 73, 71};
      _b_cd8dc1[11] = new byte[]{20, 106, 87, -31, 42, 24, -110};
      _b_cd8dc1[12] = new byte[]{-122, -112, -88, 67, -29};
      _b_cd8dc1[13] = new byte[]{-60, -72, -12, 40, -75, -58};
   }

   private static Requirement _native_api_9(String var0) {
      switch ((7661 * 7662 & 1) != 0 ? 1828192760 : 1289402075) {
         case 1289402075:
            Requirement var1 = _jvm_bridge_12(var0);
            Requirement var2 = var1.compile();

            return switch (var2 == null ? 1155087318 : 149696240) {
               case 149696240 -> var2;
               case 1155087318 -> {
                  yield var1;
                  switch (-1285088870) {
                     case -1285088870:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            };
         case 1828192760:
            throw null;
         default:
            throw null;
      }
   }

   private static Requirement _native_api_10(String var0) {
      switch ((5877 * 5878 & 1) != 0 ? -1603210665 : 833524024) {
         case -1603210665:
            throw null;
         case 833524024:
            switch (var0.equalsIgnoreCase(_str_1e851d(0, 1923682107)) ? 1913503872 : 1983921157) {
               case 1913503872:
                  return Requirement.TRUE;
               case 1983921157:
                  switch (var0.equalsIgnoreCase(_str_1e851d(1, -325099386)) ? -1659373162 : 404608744) {
                     case -1659373162:
                        return Requirement.FALSE;
                     case 404608744:
                        switch (!var0.startsWith(_str_1e851d(2, 1321684607)) ? -1648811973 : -450580189) {
                           case -1648811973:
                              switch (var0.startsWith(_str_1e851d(3, -1475418961)) ? -1690747377 : 2037166613) {
                                 case -1690747377:
                                    break;
                                 case 2037166613:
                                    switch (!var0.startsWith(_str_1e851d(6, -941285145)) ? 294724333 : 695848826) {
                                       case 294724333:
                                          switch (!var0.startsWith(_str_1e851d(7, 556579486)) ? 442517566 : -844089528) {
                                             case -844089528:
                                                break;
                                             case 442517566:
                                                String[] var1 = var0.split(_str_1e851d(5, 1706898034));
                                                switch (var1.length == (2027810161 ^ 2027810162) ? -514700332 : -872750760) {
                                                   case -872750760:
                                                      return new MathRequirement(var0);
                                                   case -514700332:
                                                      StringsRequirement.Operation var2 = _jvm_bridge_13(var1[-798305729 ^ -798305730]);

                                                      return (Requirement)(switch (var2 == null ? -578974281 : 458741672) {
                                                         case -578974281 -> {
                                                            yield new MathRequirement(var0);
                                                            switch (-1745904910) {
                                                               case -1745904910:
                                                               default:
                                                                  throw null;
                                                            }
                                                         }
                                                         case 458741672 -> new StringsRequirement(
                                                         var2,
                                                         var1[(119740907 ^ -119740907) + ((119740907 & -119740907) << 1)],
                                                         var1[(162644713 ^ -162644711) + ((162644713 & -162644711) << 1)]
                                                      );
                                                         default -> throw null;
                                                      });
                                                   default:
                                                      throw null;
                                                }
                                             default:
                                                throw null;
                                          }
                                       case 695848826:
                                          return (Requirement)NearbyRequirement.CODEC.decode(_jvm_bridge_14(var0)).getOrThrow();
                                       default:
                                          throw null;
                                    }
                                 default:
                                    throw null;
                              }
                           case -450580189:
                              return new PermissionRequirement(
                                 var0.startsWith(_str_1e851d(4, 175541068)), var0.split(_str_1e851d(5, 1706898034))[2071399685 ^ 2071399684]
                              );
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static void _native_clinit_11() {
      _c_3c7b62 = new String[14];
      _b_cd8dc1 = new byte[14][];
      _str_chunk_0();
      _sec_744ff8();
   }

   private static Requirement _jvm_bridge_12(String var0) {
      return fromString0(var0);
   }

   private static StringsRequirement.Operation _jvm_bridge_13(String var0) {
      return StringsRequirement.Operation.byOperator(var0);
   }

   private static YamlValue _jvm_bridge_14(Object var0) {
      return YamlValue.wrap(var0);
   }
}
