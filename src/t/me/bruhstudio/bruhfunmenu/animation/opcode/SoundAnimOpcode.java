package t.me.bruhstudio.bruhfunmenu.animation.opcode;

import dev.by1337.yaml.BukkitYamlCodecs;
import dev.by1337.yaml.codec.YamlCodec;
import dev.by1337.yaml.codec.schema.SchemaType;
import dev.by1337.yaml.codec.schema.SchemaTypes;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.function.Function;
import org.bukkit.NamespacedKey;
import org.bukkit.Registry;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.Nullable;
import t.me.bruhstudio.bruhfunmenu.animation.Animator;
import t.me.bruhstudio.bruhfunmenu.animation.FrameOpcode;
import t.me.bruhstudio.bruhfunmenu.animation.FrameOpcodes;
import t.me.bruhstudio.bruhfunmenu.menu.Menu;
import t.me.bruhstudio.bruhfunmenu.slot.SlotContent;

public class SoundAnimOpcode implements FrameOpcode {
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
   public static YamlCodec<SoundAnimOpcode> CODEC = YamlCodec.STRING
      .schema(SchemaTypes.STRING_OR_NUMBER)
      .map(_lambda_bridge_5(), _lambda_bridge_6())
      .schema(SchemaTypes.STRING.or(new SchemaType[]{BukkitYamlCodecs.SOUND.schema()}));
   private Sound sound;
   private final float volume;
   private final float pitch;
   private static String[] _c_7b0eee = new String[6];
   private static byte[][] _b_b0b4ee = new byte[6][];

   public SoundAnimOpcode(String var1) {
      String[] var2 = var1.split(new String(new char[]{(char)(5363 ^ 5331)}));
      String var3 = var2[0];

      try {
         if (var3.contains(new String(new char[]{(char)('\uea54' ^ '\uea6e')}))) {
            this.sound = (Sound)Registry.SOUNDS.get(NamespacedKey.fromString(var3));
         } else {
            this.sound = (Sound)Registry.SOUNDS.get(NamespacedKey.minecraft(var3));
         }
      } catch (IllegalArgumentException var5) {
      }

      if (this.sound == null) {
         this.sound = Sound.valueOf(var3.toUpperCase(Locale.ENGLISH));
      }

      if (var2.length > 1) {
         this.volume = Float.parseFloat(var2[1]);
         if (var2.length > 2) {
            this.pitch = Float.parseFloat(var2[2]);
         } else {
            this.pitch = 1.0F;
         }
      } else {
         this.volume = 1.0F;
         this.pitch = 1.0F;
      }
   }

   @Override
   public void apply(SlotContent[] var1, Menu var2, Animator var3) {
      this._native_api_10(var1, var2, var3);
   }

   @Nullable
   @Override
   public FrameOpcodes type() {
      return this._native_api_11();
   }

   static {
      _str_chunk_0();
      _sec_5dba69();
   }

   private static Function _lambda_bridge_5() {
      return _jvm_bridge_13();
   }

   private static Function _lambda_bridge_6() {
      return _jvm_bridge_14();
   }

   private static void _sec_5dba69() {
   }

   private static String _str_4b9b79(int var0, int var1) {
      String var2 = _c_7b0eee[var0];
      switch (var2 != null ? -1533274728 : 98677679) {
         case -1533274728:
            return var2;
         case 98677679:
            byte[] var3 = _b_b0b4ee[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               51,
               -108,
               1,
               -73,
               -18,
               -95,
               -75,
               -50,
               16,
               -68,
               -81,
               -82,
               69,
               -71,
               80,
               122,
               105,
               -37,
               127,
               51,
               -7,
               -41,
               29,
               77,
               -21,
               -107,
               -96,
               72,
               -38,
               110,
               -52,
               46
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -890457074 : -1584152858) {
                  case -1584152858:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_7b0eee[var0] = var7;
                     return var7;
                  case -890457074:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-1115961124) {
                        case -1115961124:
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
      _b_b0b4ee[0] = new byte[]{-33, 62, 62, -115, 65, 30, -127, -8, -77, 77, -99, -107, -13, 2};
      _b_b0b4ee[1] = new byte[]{-94, 117, 26, 31, 103, 68, -6, 102, -127, 72, -91, 8, -56, 80, 75, -62, -74, 61, 113, -101, 106, 34, 0, -23};
      _b_b0b4ee[2] = new byte[]{-72, 64, 68, -95, 38, 103, -26, -38, -58};
      _b_b0b4ee[3] = new byte[]{56, 45, -101, 87, -86, 21, 44};
      _b_b0b4ee[4] = new byte[]{121, 19, -25, -15, -80};
      _b_b0b4ee[5] = new byte[]{32, -47, 59, -105, -3, -27};
   }

   private void _native_api_10(SlotContent[] var1, Menu var2, Animator var3) {
      switch ((6081 * 6082 & 1) != 0 ? -1870216583 : 738035585) {
         case -1870216583:
            throw null;
         case 738035585:
            Player var4 = var2.viewer();
            var4.playSound(var4.getLocation(), this.sound, this.volume, this.pitch);
            return;
         default:
            throw null;
      }
   }

   private FrameOpcodes _native_api_11() {
      switch ((4119 * 4120 & 1) != 0 ? 262145320 : -1652956898) {
         case -1652956898:
            return FrameOpcodes.SOUND;
         case 262145320:
            throw null;
         default:
            throw null;
      }
   }

   private static String _native_api_12(SoundAnimOpcode var0) {
      switch ((7477 * 7478 & 1) != 0 ? 1294325381 : -70841238) {
         case -70841238:
            String var10000 = var0.sound.getKey().getKey();
            float var3 = var0.pitch;
            float var2 = var0.volume;
            String var1 = var10000;
            return var1 + new String(new char[]{(char)(22588 ^ 22556)}) + var2 + new String(new char[]{(char)('딈' ^ '딨')}) + var3;
         case 1294325381:
            throw null;
         default:
            throw null;
      }
   }

   private static Function _jvm_bridge_13() {
      return SoundAnimOpcode::new;
   }

   private static Function _jvm_bridge_14() {
      return var0 -> _native_api_12(var0);
   }
}
