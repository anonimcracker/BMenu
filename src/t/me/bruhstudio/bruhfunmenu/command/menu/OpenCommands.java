package t.me.bruhstudio.bruhfunmenu.command.menu;

import dev.by1337.cmd.Argument;
import dev.by1337.cmd.ArgumentMap;
import dev.by1337.cmd.Command;
import dev.by1337.cmd.CommandExecutor;
import dev.by1337.cmd.Requires;
import dev.by1337.core.command.bcmd.CommandWrapper;
import dev.by1337.core.command.bcmd.requires.RequiresPermission;
import dev.by1337.yaml.YamlMap;
import dev.by1337.yaml.codec.RecordYamlCodecBuilder;
import dev.by1337.yaml.codec.YamlCodec;
import dev.by1337.yaml.codec.RecordYamlCodecBuilder.Function4;
import java.lang.runtime.ObjectMethods;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Function;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import t.me.bruhstudio.bruhfunmenu.loader.MenuLoader;
import t.me.bruhstudio.bruhfunmenu.menu.Menu;

public class OpenCommands {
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
   private final MenuLoader loader;
   private final List<OpenCommands.OpenCommand> openCommands;
   private static String[] _c_5bccb7;
   private static byte[][] _b_b4c87e;

   public OpenCommands(MenuLoader var1, YamlMap var2) {
      this.loader = var1;
      this.openCommands = new ArrayList<>();
      Map var3 = (Map)var2.get(
            new String(
               new char[]{
                  (char)(12639 ^ 12592),
                  (char)('죬' ^ '좜'),
                  (char)(24767 ^ 24794),
                  (char)(18859 ^ 18885),
                  (char)(25418 ^ 25365),
                  (char)(5369 ^ 5274),
                  (char)(31612 ^ 31507),
                  (char)(30070 ^ 29979),
                  (char)(8700 ^ 8593),
                  (char)(19648 ^ 19617),
                  (char)(28613 ^ 28587),
                  (char)('국' ^ '괉'),
                  (char)(7305 ^ 7418)
               }
            )
         )
         .decode(YamlCodec.mapOf(YamlCodec.STRING, OpenCommands.OpenCommandConfig.CODEC), Map.of())
         .getOrThrow();

      for (String var5 : var3.keySet()) {
         OpenCommands.OpenCommandConfig var6 = (OpenCommands.OpenCommandConfig)var3.get(var5);
         ArrayList var7 = new ArrayList();
         if (var6.suggestions != null) {
            for (String var9 : var6.suggestions.keySet()) {
               YamlMap var10 = var6.suggestions.get(var9);
               CommandArgumentType var11 = (CommandArgumentType)var10.get(
                     new String(new char[]{(char)('큕' ^ '퀡'), (char)(12641 ^ 12568), (char)(4817 ^ 4769), (char)('颐' ^ '飵')})
                  )
                  .decode(CommandArgumentType.CODEC)
                  .getOrThrow();
               var7.add(var11.creator().create(var10, var9));
            }
         }

         OpenCommands.OpenCommand var12 = new OpenCommands.OpenCommand(var5, var6.menu, var7, this.loader.plugin());
         var12.setAliases(var6.aliases);
         var12.setPermission(var6.permission);
         this.openCommands.add(var12);
      }
   }

   public List<OpenCommands.OpenCommand> openCommands() {
      return this._native_api_10();
   }

   public void register() {
      this._native_api_11();
   }

   public void unregister() {
      this._native_api_12();
   }

   private static void _sec_9bfd37() {
   }

   static {
      _native_clinit_13();
   }

   private static String _str_7b779d(int var0, int var1) {
      String var2 = _c_5bccb7[var0];
      switch (var2 != null ? -1323679858 : -404686114) {
         case -1323679858:
            return var2;
         case -404686114:
            byte[] var3 = _b_b4c87e[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -40, 56, 8, 17, 56, 95, 11, 118, 23, -75, 88, -89, 12, 31, -63, -69, 14, -86, -106, -128, -127, 81, 85, 81, 90, -81, 45, -110, -27, 4, -31, 68
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 1105607300 : -157425148) {
                  case -157425148:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_5bccb7[var0] = var7;
                     return var7;
                  case 1105607300:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (200761986) {
                        case 200761986:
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
      _b_b4c87e[0] = new byte[]{96, 89, 87, 89, -61, 43, 95, 50, -32, -113, 10, -18, -18, 111};
      _b_b4c87e[1] = new byte[]{28, -45, 125, -53, -28, -80, 42, -84, -45, 75, 60, 115, -44, -4, -76, 113, -124, 70, -10, 90, 71, -82, 38, -121};
      _b_b4c87e[2] = new byte[]{41, -2, 35, 117, -118, -117, 54, 16, -69};
      _b_b4c87e[3] = new byte[]{75, -31, -2, -125, -28, -117, -2};
      _b_b4c87e[4] = new byte[]{-114, 92, -128, 37, 122};
      _b_b4c87e[5] = new byte[]{37, -116, 95, 67, -59, -22};
   }

   private List<OpenCommands.OpenCommand> _native_api_10() {
      switch ((3415 * 3416 & 1) != 0 ? 817437242 : -2036609796) {
         case -2036609796:
            return this.openCommands;
         case 817437242:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_11() {
      switch ((5040 * 5041 & 1) != 0 ? 149014068 : 1428339325) {
         case 149014068:
            throw null;
         case 1428339325:
            Iterator var1 = this.openCommands.iterator();

            while (true) {
               switch (var1.hasNext() ? 358508656 : 1830816191) {
                  case 358508656:
                     OpenCommands.OpenCommand var2 = (OpenCommands.OpenCommand)var1.next();
                     _jvm_bridge_14(var2);
                     switch (-280927268) {
                        case -280927268:
                           continue;
                        default:
                           throw null;
                     }
                  case 1830816191:
                     return;
                  default:
                     throw null;
               }
            }
         default:
            throw null;
      }
   }

   private void _native_api_12() {
      switch ((2612 * 2613 & 1) != 0 ? -141291686 : 1062196192) {
         case -141291686:
            throw null;
         case 1062196192:
            Iterator var1 = this.openCommands.iterator();

            while (true) {
               switch (var1.hasNext() ? 1645514418 : -1087085193) {
                  case -1087085193:
                     return;
                  case 1645514418:
                     OpenCommands.OpenCommand var2 = (OpenCommands.OpenCommand)var1.next();
                     _jvm_bridge_15(var2);
                     switch (66747605) {
                        case 66747605:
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

   private static void _native_clinit_13() {
      _c_5bccb7 = new String[6];
      _b_b4c87e = new byte[6][];
      _str_chunk_0();
      _sec_9bfd37();
   }

   private static void _jvm_bridge_14(OpenCommands.OpenCommand var0) {
      var0.register();
   }

   private static void _jvm_bridge_15(OpenCommands.OpenCommand var0) {
      var0.unregister();
   }

   public class OpenCommand extends Command<CommandSender> {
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
      private final String menuId;
      private final CommandWrapper wrapper;
      private final List<Argument<CommandSender, ?>> arguments;
      private static String[] _c_b55090;
      private static byte[][] _b_9fb500;

      protected OpenCommand(@NotNull String var2, String var3, List<Argument<CommandSender, ?>> var4, Plugin var5) {
         super(var2);
         this.menuId = var3;
         this.arguments = var4;
         var4.forEach(_lambda_bridge_9(this));
         this.wrapper = new CommandWrapper(this, var5);
         this.executor(_lambda_bridge_10(this, var3));
      }

      public void setAliases(List<String> var1) {
         this._native_api_18(var1);
      }

      public void setPermission(String var1) {
         this._native_api_19(var1);
      }

      public void register() {
         this._native_api_20();
      }

      public void unregister() {
         this._native_api_21();
      }

      public String menuId() {
         return this._native_api_22();
      }

      public List<Argument<CommandSender, ?>> arguments() {
         return this._native_api_23();
      }

      private static Consumer _lambda_bridge_9(OpenCommands.OpenCommand var0) {
         return _jvm_bridge_26(var0);
      }

      private static CommandExecutor _lambda_bridge_10(OpenCommands.OpenCommand var0, String var1) {
         switch ((1323 * 1324 & 1) != 0 ? -185419430 : -26789733) {
            case -185419430:
               throw null;
            case -26789733:
               return _jvm_bridge_27(var0, var1);
            default:
               throw null;
         }
      }

      private static Consumer _lambda_bridge_11(OpenCommands.OpenCommand var0) {
         return _jvm_bridge_28(var0);
      }

      private static void _sec_9c3c02() {
      }

      static {
         _native_clinit_29();
      }

      private static String _str_639c2d(int var0, int var1) {
         String var2 = _c_b55090[var0];
         switch (var2 != null ? -717255938 : 986980015) {
            case -717255938:
               return var2;
            case 986980015:
               byte[] var3 = _b_9fb500[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  -97, 57, 94, 83, 15, -83, 35, -103, -2, 90, 119, -57, 122, 111, -34, 76, -30, -19, 26, 76, -39, 15, 74, 69, 84, 109, 108, 14, 20, 44, 77, -86
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? -2069679730 : 1770956705) {
                     case -2069679730:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (-79676074) {
                           case -79676074:
                              continue;
                           default:
                              throw null;
                        }
                     case 1770956705:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_b55090[var0] = var7;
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
         _b_9fb500[0] = new byte[]{-3, 72, 111, 20, 46, -55, 25, -46, -45, 112, 75, -127, 66, 15};
         _b_9fb500[1] = new byte[]{95, -94, 72, -122, -41, 50, 97, 76, 62, -44, 112, 28, -90, -4, -56, -119, 108, 113, 25, -103, 27, -128, 90, -100};
         _b_9fb500[2] = new byte[]{120, -126, 23, 56, -85, 4, 124, -16, 68};
         _b_9fb500[3] = new byte[]{78, -79, -55, -50, -111, 40, -73};
         _b_9fb500[4] = new byte[]{-55, -96, -75, 104, 77};
         _b_9fb500[5] = new byte[]{-2, -5, 107, 14, 110, 110};
      }

      private void _native_api_18(List<String> var1) {
         switch ((959 * 960 & 1) != 0 ? 812492056 : 672029632) {
            case 672029632:
               var1.forEach(_jvm_bridge_30(this));
               _jvm_bridge_31(this.wrapper, var1);
               return;
            case 812492056:
               throw null;
            default:
               throw null;
         }
      }

      private void _native_api_19(String var1) {
         switch ((4370 * 4371 & 1) != 0 ? 189310492 : 1752783868) {
            case 189310492:
               throw null;
            case 1752783868:
               switch (var1 != null ? -242402916 : 1085073201) {
                  case -242402916:
                     _jvm_bridge_32(this, new RequiresPermission(var1));
                  case 1085073201:
                     _jvm_bridge_33(this.wrapper, var1);
                     return;
                  default:
                     throw null;
               }
            default:
               throw null;
         }
      }

      private void _native_api_20() {
         switch ((5807 * 5808 & 1) != 0 ? 1807780732 : 202967454) {
            case 202967454:
               _jvm_bridge_34(this.wrapper);
               return;
            case 1807780732:
               throw null;
            default:
               throw null;
         }
      }

      private void _native_api_21() {
         switch ((7543 * 7544 & 1) != 0 ? 702701025 : -1601850680) {
            case -1601850680:
               _jvm_bridge_35(this.wrapper);
               return;
            case 702701025:
               throw null;
            default:
               throw null;
         }
      }

      private String _native_api_22() {
         switch ((1957 * 1958 & 1) != 0 ? -1631941785 : 1709869044) {
            case -1631941785:
               throw null;
            case 1709869044:
               return this.menuId;
            default:
               throw null;
         }
      }

      private List<Argument<CommandSender, ?>> _native_api_23() {
         switch ((5136 * 5137 & 1) != 0 ? 194908288 : -853483737) {
            case -853483737:
               return this.arguments;
            case 194908288:
               throw null;
            default:
               throw null;
         }
      }

      private void _native_api_24(String var1) {
         switch ((1588 * 1589 & 1) != 0 ? 505413148 : 1426104442) {
            case 505413148:
               throw null;
            case 1426104442:
               String[] var10001 = new String[(35300219 ^ -35300218) + ((35300219 & -35300218) << 1)];
               var10001[512314182 ^ 512314182] = var1;
               _jvm_bridge_36(this, var10001);
               return;
            default:
               throw null;
         }
      }

      private void _native_api_25(String var1, CommandSender var2, ArgumentMap var3) {
         switch ((3545 * 3546 & 1) != 0 ? -563948688 : -1730315141) {
            case -1730315141:
               switch (var2 instanceof Player ? 361462213 : -1980973461) {
                  case -1980973461:
                     return;
                  case 361462213:
                     Player var4 = (Player)var2;
                     Menu var5 = _jvm_bridge_37(OpenCommands.this.loader, var1, var4, null);
                     String[] var6 = _jvm_bridge_38(var3);
                     int var7 = var6.length;
                     int var8 = 1714147882 ^ 1714147882;

                     while (true) {
                        switch (var8 < var7 ? 1695411524 : 2037785560) {
                           case 1695411524:
                              String var9 = var6[var8];
                              Object var10 = _jvm_bridge_39(var3, var9);

                              String var10002 = switch (var10 instanceof Player ? 147694837 : -2012608851) {
                                 case -2012608851 -> String.valueOf(var10);
                                 case 147694837 -> {
                                    Player var11 = (Player)var10;
                                    yield var11.getName();
                                    switch (168215931) {
                                       case 168215931:
                                       default:
                                          throw null;
                                    }
                                 }
                                 default -> throw null;
                              };

                              var5.addArgument(var9, var10002);
                              var8++;
                              switch (-1598664923) {
                                 case -1598664923:
                                    continue;
                                 default:
                                    throw null;
                              }
                           case 2037785560:
                              var5.open();
                              return;
                           default:
                              throw null;
                        }
                     }
                  default:
                     throw null;
               }
            case -563948688:
               throw null;
            default:
               throw null;
         }
      }

      private static Consumer _jvm_bridge_26(OpenCommands.OpenCommand var0) {
         return var0::argument;
      }

      private static CommandExecutor _jvm_bridge_27(OpenCommands.OpenCommand var0, String var1) {
         return (var2, var3) -> this._native_api_25(var1, var2, var3);
      }

      private static Consumer _jvm_bridge_28(OpenCommands.OpenCommand var0) {
         return var1 -> this._native_api_24(var1);
      }

      private static void _native_clinit_29() {
         _c_b55090 = new String[6];
         _b_9fb500 = new byte[6][];
         _str_chunk_0();
         _sec_9c3c02();
      }

      private static Consumer _jvm_bridge_30(OpenCommands.OpenCommand var0) {
         return _lambda_bridge_11(var0);
      }

      private static org.bukkit.command.Command _jvm_bridge_31(CommandWrapper var0, List var1) {
         return var0.setAliases(var1);
      }

      private static Command _jvm_bridge_32(OpenCommands.OpenCommand var0, Requires var1) {
         return var0.requires(var1);
      }

      private static void _jvm_bridge_33(CommandWrapper var0, String var1) {
         var0.setPermission(var1);
      }

      private static void _jvm_bridge_34(CommandWrapper var0) {
         var0.register();
      }

      private static void _jvm_bridge_35(CommandWrapper var0) {
         var0.close();
      }

      private static Command _jvm_bridge_36(OpenCommands.OpenCommand var0, String[] var1) {
         return var0.aliases(var1);
      }

      private static Menu _jvm_bridge_37(MenuLoader var0, String var1, Player var2, Menu var3) {
         return var0.create(var1, var2, var3);
      }

      private static String[] _jvm_bridge_38(ArgumentMap var0) {
         return var0.keys();
      }

      private static Object _jvm_bridge_39(ArgumentMap var0, String var1) {
         return var0.get(var1);
      }
   }

   public static record OpenCommandConfig(String menu, List<String> aliases, @Nullable String permission, @Nullable Map<String, YamlMap> suggestions) {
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
      public static final YamlCodec<OpenCommands.OpenCommandConfig> CODEC = RecordYamlCodecBuilder.mapOf(
         _lambda_bridge_9(),
         YamlCodec.STRING.fieldOf(_str_7214f4(0, 1611866495), _lambda_bridge_10()),
         YamlCodec.STRINGS.fieldOf(_str_7214f4(1, -31094974), _lambda_bridge_11(), List.of()),
         YamlCodec.STRING.fieldOf(_str_7214f4(2, 1551709237), _lambda_bridge_12()),
         YamlCodec.STRING_TO_YAML_MAP.fieldOf(_str_7214f4(3, -1162589032), _lambda_bridge_13())
      );
      private static String[] _c_951a58 = new String[10];
      private static byte[][] _b_f3948e = new byte[10][];

      public OpenCommandConfig(String menu, List<String> aliases, @Nullable String permission, @Nullable Map<String, YamlMap> suggestions) {
         Objects.requireNonNull(
            menu,
            new String(
               new char[]{
                  (char)(22226 ^ 22207),
                  (char)(17042 ^ 17143),
                  (char)('ꮗ' ^ '꯹'),
                  (char)('횄' ^ '훱'),
                  (char)('\uee49' ^ '\uee69'),
                  (char)('防' ^ '陛'),
                  (char)(31971 ^ 31888),
                  (char)(17046 ^ 17078),
                  (char)(15730 ^ 15644),
                  (char)('\uea00' ^ '\uea75'),
                  (char)(32632 ^ 32532),
                  (char)(18373 ^ 18345)
               }
            )
         );
         this.menu = menu;
         this.aliases = aliases;
         this.permission = permission;
         this.suggestions = suggestions;
      }

      @Override
      public final String toString() {
         return this._native_api_17();
      }

      @Override
      public final int hashCode() {
         return this._native_api_18();
      }

      @Override
      public final boolean equals(Object var1) {
         return this._native_api_19(var1);
      }

      public String menu() {
         return this._native_api_20();
      }

      public List<String> aliases() {
         return this._native_api_21();
      }

      @Nullable
      public String permission() {
         return this._native_api_22();
      }

      @Nullable
      public Map<String, YamlMap> suggestions() {
         return this._native_api_23();
      }

      static {
         _str_chunk_0();
         _sec_6db095();
      }

      private static Function4 _lambda_bridge_9() {
         return _jvm_bridge_24();
      }

      private static Function _lambda_bridge_10() {
         return _jvm_bridge_25();
      }

      private static Function _lambda_bridge_11() {
         return _jvm_bridge_26();
      }

      private static Function _lambda_bridge_12() {
         return _jvm_bridge_27();
      }

      private static Function _lambda_bridge_13() {
         return _jvm_bridge_28();
      }

      private static void _sec_6db095() {
      }

      private static String _str_7214f4(int var0, int var1) {
         String var2 = _c_951a58[var0];
         switch (var2 != null ? -2085515154 : -993240241) {
            case -2085515154:
               return var2;
            case -993240241:
               byte[] var3 = _b_f3948e[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  -40,
                  -124,
                  7,
                  98,
                  -34,
                  62,
                  -94,
                  -108,
                  113,
                  41,
                  -45,
                  -4,
                  108,
                  105,
                  55,
                  115,
                  -123,
                  -105,
                  54,
                  78,
                  77,
                  81,
                  67,
                  33,
                  110,
                  121,
                  -90,
                  97,
                  2,
                  102,
                  9,
                  -34
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? -1807145815 : -479878754) {
                     case -1807145815:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (392814511) {
                           case 392814511:
                              continue;
                           default:
                              throw null;
                        }
                     case -479878754:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_951a58[var0] = var7;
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
         _b_f3948e[0] = new byte[]{-54, -64, 122, 119};
         _b_f3948e[1] = new byte[]{-5, 111, 75, -3, -17, -36, -12};
         _b_f3948e[2] = new byte[]{-99, -43, 8, 83, -126, 121, -84, -95, 43, 115};
         _b_f3948e[3] = new byte[]{52, -87, -47, -11, 37, 29, 123, 94, -123, 0, 19, 35, -122};
         _b_f3948e[4] = new byte[]{22, -87, -80, 31, 83, 6, 30, -27, -16, 95, 105, -128, -8, 85};
         _b_f3948e[5] = new byte[]{-74, -91, 116, 124, -88, 27, -123, -118, 31, 29, -79, -20, 30, 64, 68, 125, -91, -79, 80, 80, 33, 100, 54, 51};
         _b_f3948e[6] = new byte[]{-24, -50, 42, -62, -83, 102, -103, 54, 28};
         _b_f3948e[7] = new byte[]{27, 53, -11, 52, 82, -126, 83};
         _b_f3948e[8] = new byte[]{4, 41, -51, -110, 22};
         _b_f3948e[9] = new byte[]{-122, 33, -110, -27, -128, -102};
      }

      private String _native_api_17() {
         switch ((3315 * 3316 & 1) != 0 ? 2051124585 : -1186870448) {
            case -1186870448:
               return _jvm_bridge_29(this);
            case 2051124585:
               throw null;
            default:
               throw null;
         }
      }

      private int _native_api_18() {
         switch ((6468 * 6469 & 1) != 0 ? 33721066 : 63857126) {
            case 33721066:
               throw null;
            case 63857126:
               return _jvm_bridge_30(this);
            default:
               throw null;
         }
      }

      private boolean _native_api_19(Object var1) {
         switch ((7250 * 7251 & 1) != 0 ? 1579165357 : -1771971515) {
            case -1771971515:
               return _jvm_bridge_31(this, var1);
            case 1579165357:
               throw null;
            default:
               throw null;
         }
      }

      private String _native_api_20() {
         switch ((4120 * 4121 & 1) != 0 ? 814198311 : -583600356) {
            case -583600356:
               return this.menu;
            case 814198311:
               throw null;
            default:
               throw null;
         }
      }

      private List<String> _native_api_21() {
         switch ((7261 * 7262 & 1) != 0 ? -793684696 : 97323418) {
            case -793684696:
               throw null;
            case 97323418:
               return this.aliases;
            default:
               throw null;
         }
      }

      private String _native_api_22() {
         switch ((6354 * 6355 & 1) != 0 ? -1771198092 : 860531212) {
            case -1771198092:
               throw null;
            case 860531212:
               return this.permission;
            default:
               throw null;
         }
      }

      private Map<String, YamlMap> _native_api_23() {
         switch ((9836 * 9837 & 1) != 0 ? -1132266524 : 105678252) {
            case -1132266524:
               throw null;
            case 105678252:
               return this.suggestions;
            default:
               throw null;
         }
      }

      private static Function4 _jvm_bridge_24() {
         return OpenCommands.OpenCommandConfig::new;
      }

      private static Function _jvm_bridge_25() {
         return OpenCommands.OpenCommandConfig::menu;
      }

      private static Function _jvm_bridge_26() {
         return OpenCommands.OpenCommandConfig::aliases;
      }

      private static Function _jvm_bridge_27() {
         return OpenCommands.OpenCommandConfig::permission;
      }

      private static Function _jvm_bridge_28() {
         return OpenCommands.OpenCommandConfig::suggestions;
      }

      private static String _jvm_bridge_29(OpenCommands.OpenCommandConfig var0) {
         return ("OpenCommands.OpenCommandConfig[menu=" + (var0).menu() + ", aliases=" + (var0).aliases() + ", permission=" + (var0).permission() + ", suggestions=" + (var0).suggestions() + "]");
      }

      private static int _jvm_bridge_30(OpenCommands.OpenCommandConfig var0) {
         return java.util.Objects.hash((var0).menu(), (var0).aliases(), (var0).permission(), (var0).suggestions());
      }

      private static boolean _jvm_bridge_31(OpenCommands.OpenCommandConfig var0, Object var1) {
         return ((var1) instanceof OpenCommands.OpenCommandConfig _o && java.util.Objects.equals((var0).menu(), _o.menu()) && java.util.Objects.equals((var0).aliases(), _o.aliases()) && java.util.Objects.equals((var0).permission(), _o.permission()) && java.util.Objects.equals((var0).suggestions(), _o.suggestions()));
      }
   }
}
