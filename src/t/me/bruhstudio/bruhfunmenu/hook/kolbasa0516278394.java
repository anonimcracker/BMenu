package t.me.bruhstudio.bruhfunmenu.hook;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.ApiStatus.Internal;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Internal
public class kolbasa0516278394 {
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
   private static final Logger kolbasa8139704265 = LoggerFactory.getLogger(_str_9bbebf(0, 1399900806));
   private static final String kolbasa7508326149 = "BungeeCord";
   private static String[] _c_32525a = new String[7];
   private static byte[][] _b_108342 = new byte[7][];

   public static void kolbasa3470862159(Plugin var0) {
      switch ((4343 * 4344 & 1) != 0 ? -468230867 : 276454569) {
         case -468230867:
            throw null;
         case 276454569:
            var0.getServer()
               .getMessenger()
               .registerOutgoingPluginChannel(
                  var0,
                  new String(
                     new char[]{
                        (char)(30371 ^ 30433),
                        (char)(25788 ^ 25801),
                        (char)(9041 ^ 9023),
                        (char)('잾' ^ '쟙'),
                        (char)('臭' ^ '膈'),
                        (char)(24302 ^ 24203),
                        (char)('퐞' ^ '푝'),
                        (char)(32063 ^ 32080),
                        (char)(21830 ^ 21812),
                        (char)(9233 ^ 9333)
                     }
                  )
               );
            return;
         default:
            throw null;
      }
   }

   public static void kolbasa4732160958(Plugin var0) {
      switch ((6485 * 6486 & 1) != 0 ? -546024970 : -632507127) {
         case -632507127:
            var0.getServer()
               .getMessenger()
               .unregisterOutgoingPluginChannel(
                  var0,
                  new String(
                     new char[]{
                        (char)('\ue2e1' ^ '\ue2a3'),
                        (char)(27814 ^ 27859),
                        (char)(11419 ^ 11509),
                        (char)(25313 ^ 25222),
                        (char)(4690 ^ 4663),
                        (char)(20629 ^ 20720),
                        (char)('뷿' ^ '붼'),
                        (char)(13372 ^ 13395),
                        (char)('莌' ^ '菾'),
                        (char)('鴓' ^ '鵷')
                     }
                  )
               );
            return;
         case -546024970:
            throw null;
         default:
            throw null;
      }
   }

   public static void kolbasa7694325018(Player var0, String var1, Plugin var2) {
      if ((9529 * 9530 & 1) != 0) {
         throw null;
      } else {
         try (
            ByteArrayOutputStream var3 = new ByteArrayOutputStream();
            DataOutputStream var4 = new DataOutputStream(var3);
         ) {
            var4.writeUTF(
               new String(
                  new char[]{
                     (char)(25293 ^ 25230),
                     (char)(8894 ^ 8913),
                     (char)('\ud96a' ^ '\ud904'),
                     (char)(16605 ^ 16563),
                     (char)('쬀' ^ '쭥'),
                     (char)('\udd66' ^ '\udd05'),
                     (char)(31386 ^ 31470)
                  }
               )
            );
            var4.writeUTF(var1);
            var4.flush();
            var0.sendPluginMessage(
               var2,
               new String(
                  new char[]{
                     (char)('颭' ^ '飯'),
                     (char)('鵓' ^ '鴦'),
                     (char)('\ude43' ^ '\ude2d'),
                     (char)(13403 ^ 13372),
                     (char)(26591 ^ 26554),
                     (char)('턝' ^ '텸'),
                     (char)('햩' ^ '헪'),
                     (char)(15963 ^ 15924),
                     (char)('쀨' ^ '쁚'),
                     (char)('鄯' ^ '酋')
                  }
               ),
               var3.toByteArray()
            );
         } catch (IOException var11) {
            _jvm_bridge_11()
               .error(
                  new String(
                     new char[]{
                        (char)('픞' ^ '하'),
                        (char)(31802 ^ 31835),
                        (char)('쑁' ^ '쐨'),
                        (char)(13261 ^ 13217),
                        (char)('鴑' ^ '鵴'),
                        (char)(10022 ^ 10050),
                        (char)(11754 ^ 11722),
                        (char)(11628 ^ 11544),
                        (char)('胢' ^ '肍'),
                        (char)('쌺' ^ '쌚'),
                        (char)(13323 ^ 13432),
                        (char)('\ue4fe' ^ '\ue49b'),
                        (char)(31551 ^ 31569),
                        (char)(6506 ^ 6414),
                        (char)(28810 ^ 28842),
                        (char)(17871 ^ 17855),
                        (char)('迵' ^ '辔'),
                        (char)('\ue55a' ^ '\ue539'),
                        (char)(17033 ^ 17122),
                        (char)(22587 ^ 22622),
                        (char)('딳' ^ '땇')
                     }
                  ),
                  var11
               );
         }
      }
   }

   static {
      _str_chunk_0();
      _sec_a98629();
   }

   private static void _sec_a98629() {
   }

   private static Logger _f_1f236c() {
      return kolbasa8139704265;
   }

   private static String _str_9bbebf(int var0, int var1) {
      String var2 = _c_32525a[var0];
      switch (var2 != null ? -1143707950 : -2034928196) {
         case -2034928196:
            byte[] var3 = _b_108342[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               59,
               4,
               64,
               -38,
               -111,
               -33,
               55,
               27,
               -87,
               72,
               43,
               16,
               89,
               48,
               -97,
               14,
               -16,
               -93,
               -126,
               16,
               35,
               -62,
               79,
               -119,
               117,
               -29,
               7,
               -36,
               21,
               -122,
               -51,
               -121
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 539001183 : -757554678) {
                  case -757554678:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_32525a[var0] = var7;
                     return var7;
                  case 539001183:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-860698992) {
                        case -860698992:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case -1143707950:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_108342[0] = new byte[]{-26, -116, 66, -4, 127, 83, 50, 38, 98, -25, 53, 54, -4, -72, -102, 51, 17, 12, -105, 0, -54, 122, 91, -121};
      _b_108342[1] = new byte[]{-41, -35, 96, 114, 62, 19, 28, -65, 10, -54, 6, -71, -17, -8};
      _b_108342[2] = new byte[]{-32, 47, 43, -36, 82, -16, 8, 29, 114, 118, 81, 24, -98, 19, -12, 24, 101, -113, -4, 22, -6, -3, 34, -125};
      _b_108342[3] = new byte[]{30, 62, -27, 38, -9, -9, -124, -27, -47};
      _b_108342[4] = new byte[]{97, 66, -118, -108, -124, -108, -2};
      _b_108342[5] = new byte[]{40, 35, 69, -1, -106};
      _b_108342[6] = new byte[]{-103, 83, 9, 84, 51, -119};
   }

   private static Logger _jvm_bridge_11() {
      return _f_1f236c();
   }
}
