package t.me.bruhstudio.bruhfunmenu.random;

import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.function.ToDoubleFunction;

public class WeightedItemSelector<T> {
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
   private final List<? extends WeightedItem<T>> items;
   private final Random random;
   private final double totalWeight;
   private static String[] _c_a55758;
   private static byte[][] _b_df73a0;

   public WeightedItemSelector(List<? extends WeightedItem<T>> var1) {
      this(var1, new Random());
   }

   public WeightedItemSelector(List<? extends WeightedItem<T>> var1, Random var2) {
      if (var1.isEmpty()) {
         throw new IllegalArgumentException(
            new String(
               new char[]{
                  (char)('鋤' ^ '銍'),
                  (char)(15318 ^ 15266),
                  (char)('\ueebb' ^ '\ueede'),
                  (char)(26884 ^ 26985),
                  (char)('麐' ^ '黣'),
                  (char)(8080 ^ 8112),
                  (char)(30430 ^ 30391),
                  (char)(4143 ^ 4188),
                  (char)('裞' ^ '裾'),
                  (char)('헠' ^ '햅'),
                  (char)('쑽' ^ '쐐'),
                  (char)('ꑯ' ^ 'ꐟ'),
                  (char)(5008 ^ 5092),
                  (char)(23797 ^ 23692)
               }
            )
         );
      } else {
         this.items = List.copyOf(var1);
         this.random = var2;
         this.totalWeight = this.items.stream().mapToDouble(_lambda_bridge_4()).sum();
      }
   }

   public T getRandomItem() {
      return this._native_api_7();
   }

   public T getRandomItem(double var1) {
      return this._native_api_8(var1);
   }

   private static ToDoubleFunction _lambda_bridge_4() {
      return _jvm_bridge_9();
   }

   private static void _sec_4b077e() {
   }

   static {
      _native_clinit_10();
   }

   private static String _str_36ad9a(int var0, int var1) {
      String var2 = _c_a55758[var0];
      switch (var2 != null ? -434149146 : 1816729145) {
         case -434149146:
            return var2;
         case 1816729145:
            byte[] var3 = _b_df73a0[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -19,
               59,
               110,
               16,
               -123,
               -123,
               -5,
               15,
               -54,
               -4,
               -93,
               -71,
               126,
               -25,
               -113,
               -40,
               -68,
               33,
               -14,
               11,
               -53,
               -23,
               90,
               -12,
               78,
               115,
               38,
               -112,
               -115,
               -31,
               55,
               113
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 1936615610 : -595923160) {
                  case -595923160:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_a55758[var0] = var7;
                     return var7;
                  case 1936615610:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-1104378123) {
                        case -1104378123:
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
      _b_df73a0[0] = new byte[]{-41, 77, 46, 41, -4, -26, -80, 58, -65, -47, -18, -127, 30, -128};
      _b_df73a0[1] = new byte[]{111, 63, 11, -69, 31, -123, -54, -92, 72, -19, -41, 28, -32, -21, -22, 99, 112, 34, -126, -96, 75, -7, 57, 83};
      _b_df73a0[2] = new byte[]{100, -25, 85, 5, 79, 75, -42, 24, 30};
      _b_df73a0[3] = new byte[]{-27, -18, -118, -13, -62, 93, 28};
      _b_df73a0[4] = new byte[]{78, -125, -10, 85, 50};
      _b_df73a0[5] = new byte[]{-27, -93, 41, 51, -115, 28};
   }

   private T _native_api_7() {
      switch ((4557 * 4558 & 1) != 0 ? -1655387248 : 1434913025) {
         case -1655387248:
            throw null;
         case 1434913025:
            double var1 = this.random.nextDouble() * this.totalWeight;
            double var3 = 0.0;
            Iterator var5 = this.items.iterator();

            while (true) {
               switch (var5.hasNext() ? 1695225878 : -1624711175) {
                  case -1624711175:
                     throw new IllegalStateException(
                        new String(
                           new char[]{
                              (char)('갠' ^ '걮'),
                              (char)('뫚' ^ '몵'),
                              (char)('춎' ^ '춮'),
                              (char)(26518 ^ 26623),
                              (char)('遊' ^ '逾'),
                              (char)('봐' ^ '뵵'),
                              (char)(14020 ^ 13993),
                              (char)(31929 ^ 31946),
                              (char)('裾' ^ '裞'),
                              (char)(7192 ^ 7276),
                              (char)(18317 ^ 18402),
                              (char)(16773 ^ 16805),
                              (char)('땞' ^ '딭'),
                              (char)(5157 ^ 5184),
                              (char)('\ue3fc' ^ '\ue390'),
                              (char)(24177 ^ 24084),
                              (char)('톟' ^ '퇼'),
                              (char)(10876 ^ 10760),
                              (char)(10029 ^ 9997),
                              (char)('\udad6' ^ '\udab0'),
                              (char)(25888 ^ 25938),
                              (char)(30910 ^ 30929),
                              (char)(15164 ^ 15185),
                              (char)('폰' ^ '폞')
                           }
                        )
                     );
                  case 1695225878:
                     WeightedItem var6 = (WeightedItem)var5.next();
                     var3 += var6.weight();
                     switch (var1 < var3 ? 950573458 : 969048792) {
                        case 950573458:
                           return (T)var6.value();
                        case 969048792:
                           switch (1542969906) {
                              case 1542969906:
                                 continue;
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
         default:
            throw null;
      }
   }

   private T _native_api_8(double var1) {
      switch ((3880 * 3881 & 1) != 0 ? -1872718752 : -1585934717) {
         case -1872718752:
            throw null;
         case -1585934717:
            double var3 = 0.0;
            double[] var5 = new double[this.items.size()];
            int var6 = -90094816 + 90094816;
            Iterator var7 = this.items.iterator();

            while (true) {
               switch (var7.hasNext() ? -1618833507 : -1309592917) {
                  case -1618833507:
                     WeightedItem var8 = (WeightedItem)var7.next();
                     double var13 = Math.pow(var8.weight(), var1);
                     var5[var6++] = var13;
                     var3 += var13;
                     switch (-1595994507) {
                        case -1595994507:
                           continue;
                        default:
                           throw null;
                     }
                  case -1309592917:
                     double var12 = this.random.nextDouble() * var3;
                     double var9 = 0.0;
                     int var11 = (141628145 ^ -141628145) + ((141628145 & -141628145) << 1);

                     while (true) {
                        switch (var11 < this.items.size() ? 1357440812 : -1811952402) {
                           case -1811952402:
                              throw new IllegalStateException(
                                 new String(
                                    new char[]{
                                       (char)(8712 ^ 8774),
                                       (char)(8357 ^ 8394),
                                       (char)('푎' ^ '푮'),
                                       (char)('쀶' ^ '쁟'),
                                       (char)('舁' ^ '艵'),
                                       (char)('\ud9d7' ^ '\ud9b2'),
                                       (char)(32274 ^ 32383),
                                       (char)(11404 ^ 11519),
                                       (char)('鶙' ^ '鶹'),
                                       (char)('횙' ^ '훭'),
                                       (char)(8792 ^ 8759),
                                       (char)('\ue0fa' ^ '\ue0da'),
                                       (char)(20445 ^ 20398),
                                       (char)('鳜' ^ '鲹'),
                                       (char)(5406 ^ 5490),
                                       (char)(23083 ^ 23118),
                                       (char)('풆' ^ '퓥'),
                                       (char)(10298 ^ 10318),
                                       (char)('롊' ^ '롪'),
                                       (char)(15095 ^ 14993),
                                       (char)('뼻' ^ '뽉'),
                                       (char)('팭' ^ '퍂'),
                                       (char)(24459 ^ 24550),
                                       (char)('렷' ^ '렙')
                                    }
                                 )
                              );
                           case 1357440812:
                              var9 += var5[var11];
                              switch (var12 < var9 ? -953642647 : -1359611626) {
                                 case -1359611626:
                                    var11++;
                                    switch (1856240679) {
                                       case 1856240679:
                                          continue;
                                       default:
                                          throw null;
                                    }
                                 case -953642647:
                                    return this.items.get(var11).value();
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
         default:
            throw null;
      }
   }

   private static ToDoubleFunction _jvm_bridge_9() {
      return WeightedItem::weight;
   }

   private static void _native_clinit_10() {
      _c_a55758 = new String[6];
      _b_df73a0 = new byte[6][];
      _str_chunk_0();
      _sec_4b077e();
   }
}
