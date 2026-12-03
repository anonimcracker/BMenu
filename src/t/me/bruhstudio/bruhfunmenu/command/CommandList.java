package t.me.bruhstudio.bruhfunmenu.command;

import dev.by1337.yaml.codec.RecordYamlCodecBuilder;
import dev.by1337.yaml.codec.YamlCodec;
import dev.by1337.yaml.codec.RecordYamlCodecBuilder.Function2;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import org.jetbrains.annotations.Nullable;
import t.me.bruhstudio.bruhfunmenu.random.WeightedItem;
import t.me.bruhstudio.bruhfunmenu.random.WeightedItemSelector;

public class CommandList {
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
   public static final YamlCodec<CommandList> CODEC = YamlCodec.mapOf(YamlCodec.STRING, CommandList.WeightedCommands.CODEC)
      .map(_lambda_bridge_6(), _lambda_bridge_7());
   private final List<CommandList.WeightedCommands> commands = new ArrayList<>();
   private final Map<String, CommandList.WeightedCommands> commandByName = new HashMap<>();
   private WeightedItemSelector<Commands> randSelector;
   private static String[] _c_8dccaf = new String[6];
   private static byte[][] _b_b2dddf = new byte[6][];

   public CommandList(Map<String, CommandList.WeightedCommands> var1) {
      if (!var1.isEmpty()) {
         for (String var3 : var1.keySet()) {
            CommandList.WeightedCommands var4 = (CommandList.WeightedCommands)var1.get(var3);
            this.commands.add(var4);
            this.commandByName.put(var3, var4);
         }

         this.randSelector = new WeightedItemSelector<>(this.commands);
      }
   }

   public void merge(CommandList var1) {
      this._native_api_13(var1);
   }

   @Nullable
   public Commands getRandom() {
      return this._native_api_14();
   }

   @Nullable
   public Commands getByName(String var1) {
      return this._native_api_15(var1);
   }

   static {
      _str_chunk_0();
      _sec_2f1541();
   }

   private static Function _lambda_bridge_6() {
      return _jvm_bridge_17();
   }

   private static Function _lambda_bridge_7() {
      return _jvm_bridge_18();
   }

   private static void _sec_2f1541() {
   }

   private static String _str_6db6d3(int var0, int var1) {
      String var2 = _c_8dccaf[var0];
      switch (var2 != null ? 1741888076 : 1442548889) {
         case 1442548889:
            byte[] var3 = _b_b2dddf[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               43,
               -107,
               52,
               77,
               -44,
               -111,
               93,
               -6,
               27,
               -19,
               83,
               -27,
               116,
               2,
               100,
               124,
               30,
               -122,
               -120,
               -48,
               -53,
               -11,
               -123,
               -59,
               -66,
               -38,
               72,
               48,
               -81,
               38,
               31,
               126
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -1606239555 : 219952350) {
                  case -1606239555:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (493867896) {
                        case 493867896:
                           continue;
                        default:
                           throw null;
                     }
                  case 219952350:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_8dccaf[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         case 1741888076:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_b2dddf[0] = new byte[]{-58, -97, -98, 15, 122, -114, -4, -76, -71, -68, -12, -90, -61, 25};
      _b_b2dddf[1] = new byte[]{-104, 117, -70, -99, 127, 117, -121, 42, -88, 24, -52, 59, -37, -22, -22, -68, -29, 97, 19, 0, 122, 1, 13, 25};
      _b_b2dddf[2] = new byte[]{-101, 93, -30, 35, 39, 75, -99, -106, -10};
      _b_b2dddf[3] = new byte[]{58, 33, 59, -43, -118, 40, 81};
      _b_b2dddf[4] = new byte[]{-103, -2, 70, 115, 114};
      _b_b2dddf[5] = new byte[]{18, -78, -103, 21, -19, -73};
   }

   private void _native_api_13(CommandList var1) {
      switch ((8099 * 8100 & 1) != 0 ? -1781016018 : 1540476249) {
         case -1781016018:
            throw null;
         case 1540476249:
            this.commands.addAll(var1.commands);
            this.commandByName.putAll(var1.commandByName);
            switch (this.commands.isEmpty() ? 234392311 : 1987922049) {
               case 234392311:
                  this.randSelector = null;
                  switch (-2130887019) {
                     case -2130887019:
                        return;
                     default:
                        throw null;
                  }
               case 1987922049:
                  this.randSelector = new WeightedItemSelector<>(this.commands);
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private Commands _native_api_14() {
      switch ((708 * 709 & 1) != 0 ? 1008267067 : 325550191) {
         case 325550191:
            return switch (this.randSelector == null ? -872542598 : -1891192095) {
               case -1891192095 -> (Commands)_jvm_bridge_19(this.randSelector);
               case -872542598 -> {
                  yield null;
                  switch (-988965863) {
                     case -988965863:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            };
         case 1008267067:
            throw null;
         default:
            throw null;
      }
   }

   private Commands _native_api_15(String var1) {
      switch ((5640 * 5641 & 1) != 0 ? 1998599675 : -356587054) {
         case -356587054:
            return this.commandByName.getOrDefault(var1, CommandList.WeightedCommands.EMPTY).commands;
         case 1998599675:
            throw null;
         default:
            throw null;
      }
   }

   private static Map _native_api_16(CommandList var0) {
      switch ((5151 * 5152 & 1) != 0 ? 182804878 : 2127719259) {
         case 182804878:
            throw null;
         case 2127719259:
            return var0.commandByName;
         default:
            throw null;
      }
   }

   private static Function _jvm_bridge_17() {
      return CommandList::new;
   }

   private static Function _jvm_bridge_18() {
      return var0 -> _native_api_16(var0);
   }

   private static Object _jvm_bridge_19(WeightedItemSelector var0) {
      return var0.getRandomItem();
   }

   public static class WeightedCommands implements WeightedItem<Commands> {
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
      public static final YamlCodec<CommandList.WeightedCommands> CODEC = RecordYamlCodecBuilder.mapOf(
         _lambda_bridge_6(),
         YamlCodec.DOUBLE.fieldOf(_str_f81e82(0, 1761288982), _lambda_bridge_7(), 1.0),
         Commands.CODEC.fieldOf(_str_f81e82(1, -154347417), _lambda_bridge_8(), Commands.EMPTY)
      );
      private static final CommandList.WeightedCommands EMPTY = new CommandList.WeightedCommands(0.0, null);
      private final double weight;
      private final Commands commands;
      private static String[] _c_2b7cb6 = new String[8];
      private static byte[][] _b_de71ce = new byte[8][];

      public WeightedCommands(double var1, Commands var3) {
         this.weight = var1;
         this.commands = var3;
      }

      public Commands value() {
         return this._native_api_13();
      }

      @Override
      public double weight() {
         return this._native_api_14();
      }

      public Commands commands() {
         return this._native_api_15();
      }

      static {
         _str_chunk_0();
         _sec_2e0773();
      }

      private static Function2 _lambda_bridge_6() {
         return _jvm_bridge_17();
      }

      private static Function _lambda_bridge_7() {
         return _jvm_bridge_18();
      }

      private static Function _lambda_bridge_8() {
         return _jvm_bridge_19();
      }

      private static void _sec_2e0773() {
      }

      private static String _str_f81e82(int var0, int var1) {
         String var2 = _c_2b7cb6[var0];
         switch (var2 != null ? -1942739924 : 1219225357) {
            case -1942739924:
               return var2;
            case 1219225357:
               byte[] var3 = _b_de71ce[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  16,
                  126,
                  -88,
                  -126,
                  51,
                  90,
                  38,
                  83,
                  48,
                  74,
                  42,
                  126,
                  -96,
                  -47,
                  -111,
                  100,
                  87,
                  32,
                  62,
                  108,
                  -35,
                  46,
                  -111,
                  24,
                  52,
                  30,
                  -9,
                  -72,
                  14,
                  -14,
                  41,
                  -33
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? -1120140992 : 1191780398) {
                     case -1120140992:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (2036412642) {
                           case 2036412642:
                              continue;
                           default:
                              throw null;
                        }
                     case 1191780398:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_2b7cb6[var0] = var7;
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
         _b_de71ce[0] = new byte[]{113, 56, 58, -115, 77, 13};
         _b_de71ce[1] = new byte[]{20, -55, 9, 25, 53, -20, -114, -42};
         _b_de71ce[2] = new byte[]{46, -46, 89, -77, 78, -29, -36, 110, 65, -67, -42, 78, -60, 108};
         _b_de71ce[3] = new byte[]{16, 50, -126, 89, 43, 18, 88, -120, 48, 19, 17, -85, -68, -107, -69, -81, 25, 107, 1, -73, -33, 118, -67, -49};
         _b_de71ce[4] = new byte[]{21, -80, -3, -25, 117, -122, 101, 52, 104};
         _b_de71ce[5] = new byte[]{32, -62, 34, -104, 76, -21, -81};
         _b_de71ce[6] = new byte[]{68, -71, 115, 62, 115};
         _b_de71ce[7] = new byte[]{-50, 42, 92, -47, -19, 15};
      }

      private Commands _native_api_13() {
         switch ((769 * 770 & 1) != 0 ? 1457462538 : -415998314) {
            case -415998314:
               return this.commands;
            case 1457462538:
               throw null;
            default:
               throw null;
         }
      }

      private double _native_api_14() {
         switch ((4237 * 4238 & 1) != 0 ? -1569247749 : -21649431) {
            case -1569247749:
               throw null;
            case -21649431:
               return this.weight;
            default:
               throw null;
         }
      }

      private Commands _native_api_15() {
         switch ((7218 * 7219 & 1) != 0 ? -1267221966 : -316178399) {
            case -1267221966:
               throw null;
            case -316178399:
               return this.commands;
            default:
               throw null;
         }
      }

      private Object _native_api_16() {
         switch ((321 * 322 & 1) != 0 ? 1667476722 : 966923309) {
            case 966923309:
               return _jvm_bridge_20(this);
            case 1667476722:
               throw null;
            default:
               throw null;
         }
      }

      private static Function2 _jvm_bridge_17() {
         return CommandList.WeightedCommands::new;
      }

      private static Function _jvm_bridge_18() {
         return CommandList.WeightedCommands::weight;
      }

      private static Function _jvm_bridge_19() {
         return CommandList.WeightedCommands::commands;
      }

      private static Commands _jvm_bridge_20(CommandList.WeightedCommands var0) {
         return var0.value();
      }
   }
}
