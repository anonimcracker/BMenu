package t.me.bruhstudio.bruhfunmenu.yaml.codec;

import dev.by1337.yaml.YamlValue;
import dev.by1337.yaml.codec.DataResult;
import dev.by1337.yaml.codec.YamlCodec;
import dev.by1337.yaml.codec.schema.SchemaType;
import java.nio.charset.StandardCharsets;
import org.jetbrains.annotations.NotNull;

public class CodecHolder<T> implements YamlCodec<T> {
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
   private final YamlCodec<T> codec;
   private static String[] _c_a08a0c;
   private static byte[][] _b_46aa86;

   public CodecHolder(YamlCodec<T> var1) {
      this.codec = var1;
   }

   public DataResult<T> decode(YamlValue var1) {
      return this._native_api_8(var1);
   }

   public YamlValue encode(T var1) {
      return this._native_api_9((T)var1);
   }

   @NotNull
   public SchemaType schema() {
      return this._native_api_10();
   }

   private static void _sec_bcde7() {
   }

   static {
      _native_clinit_11();
   }

   private static String _str_552420(int var0, int var1) {
      String var2 = _c_a08a0c[var0];
      switch (var2 != null ? 872321934 : 601268626) {
         case 601268626:
            byte[] var3 = _b_46aa86[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               109,
               86,
               -76,
               -13,
               13,
               -58,
               64,
               -50,
               31,
               -125,
               -122,
               119,
               2,
               -47,
               -127,
               100,
               -102,
               77,
               29,
               -22,
               -55,
               89,
               -41,
               9,
               59,
               113,
               -27,
               -28,
               -38,
               17,
               122,
               122
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 1810584785 : -1197503977) {
                  case -1197503977:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_a08a0c[var0] = var7;
                     return var7;
                  case 1810584785:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (529400360) {
                        case 529400360:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case 872321934:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_46aa86[0] = new byte[]{-68, -93, -33, -45, -97, 38, 32, -30, -127, 45, -32, 86, -119, 53};
      _b_46aa86[1] = new byte[]{-115, -113, -4, 65, -11, 27, 92, 124, -1, 79, -33, -53, -2, 0, -55, -58, 52, -109, 64, 88, 43, -108, -103, -73};
      _b_46aa86[2] = new byte[]{42, -69, -93, -1, 9, 57, 65, -64, 5};
      _b_46aa86[3] = new byte[]{-90, -80, 126, 9, -119, 45, -119};
      _b_46aa86[4] = new byte[]{92, 115, 1, -81, 40};
      _b_46aa86[5] = new byte[]{6, 65, -33, -55, 102, -48};
   }

   private DataResult<T> _native_api_8(YamlValue var1) {
      switch ((9106 * 9107 & 1) != 0 ? 962251690 : -1886465157) {
         case -1886465157:
            return this.codec.decode(var1);
         case 962251690:
            throw null;
         default:
            throw null;
      }
   }

   private YamlValue _native_api_9(T var1) {
      switch ((13 * 14 & 1) != 0 ? 525112801 : 26792759) {
         case 26792759:
            return this.codec.encode(var1);
         case 525112801:
            throw null;
         default:
            throw null;
      }
   }

   private SchemaType _native_api_10() {
      switch ((1162 * 1163 & 1) != 0 ? -1500162839 : 1607446217) {
         case -1500162839:
            throw null;
         case 1607446217:
            return this.codec.schema();
         default:
            throw null;
      }
   }

   private static void _native_clinit_11() {
      _c_a08a0c = new String[6];
      _b_46aa86 = new byte[6][];
      _str_chunk_0();
      _sec_bcde7();
   }
}
