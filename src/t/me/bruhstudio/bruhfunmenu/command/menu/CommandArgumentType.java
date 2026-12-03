package t.me.bruhstudio.bruhfunmenu.command.menu;

import dev.by1337.cmd.Argument;
import dev.by1337.cmd.ArgumentMap;
import dev.by1337.cmd.CommandMsgError;
import dev.by1337.cmd.CommandReader;
import dev.by1337.cmd.SuggestionsList;
import dev.by1337.cmd.argument.ArgumentString;
import dev.by1337.core.command.bcmd.argument.ArgumentBool;
import dev.by1337.core.command.bcmd.argument.ArgumentChoice;
import dev.by1337.core.command.bcmd.argument.ArgumentDouble;
import dev.by1337.core.command.bcmd.argument.ArgumentInt;
import dev.by1337.core.command.bcmd.argument.ArgumentLong;
import dev.by1337.core.command.bcmd.argument.ArgumentPlayers;
import dev.by1337.yaml.YamlMap;
import dev.by1337.yaml.YamlValue;
import dev.by1337.yaml.codec.DataResult;
import dev.by1337.yaml.codec.YamlCodec;
import java.nio.charset.StandardCharsets;
import java.util.Collection;
import java.util.List;
import java.util.function.Predicate;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public enum CommandArgumentType {
   PLAYER(_lambda_bridge_17()),
   INT(_lambda_bridge_18()),
   BOOL(_lambda_bridge_19()),
   CHOICE(_lambda_bridge_20()),
   DOUBLE(_lambda_bridge_21()),
   LONG(_lambda_bridge_22()),
   STRING(_lambda_bridge_23()),
   @Deprecated
   FORMATTED_DOUBLE(_lambda_bridge_24()),
   @Deprecated
   LONG_MATH(_lambda_bridge_25()),
   @Deprecated
   INT_MATH(_lambda_bridge_26());

   public static final YamlCodec<CommandArgumentType> CODEC = YamlCodec.fromEnum(CommandArgumentType.class);
   private final CommandArgumentType.ArgCreator creator;
   private static final CommandArgumentType[] $VALUES = $values();
   private static String[] _c_b02f7d = new String[10];
   private static byte[][] _b_373048 = new byte[10][];

   private CommandArgumentType(CommandArgumentType.ArgCreator var3) {
      this.creator = var3;
   }

   public CommandArgumentType.ArgCreator creator() {
      return this._native_api_44();
   }

   private static <T> T check(T var0, Predicate<T> var1, String var2) {
      return _native_api_45((T)var0, var1, var2);
   }

   private static CommandArgumentType[] $values() {
      return _native_api_56();
   }

   static {
      _str_chunk_0();
   }

   private static CommandArgumentType.ArgCreator _lambda_bridge_17() {
      return _jvm_bridge_57();
   }

   private static CommandArgumentType.ArgCreator _lambda_bridge_18() {
      return _jvm_bridge_58();
   }

   private static CommandArgumentType.ArgCreator _lambda_bridge_19() {
      return _jvm_bridge_59();
   }

   private static CommandArgumentType.ArgCreator _lambda_bridge_20() {
      return _jvm_bridge_60();
   }

   private static CommandArgumentType.ArgCreator _lambda_bridge_21() {
      return _jvm_bridge_61();
   }

   private static CommandArgumentType.ArgCreator _lambda_bridge_22() {
      return _jvm_bridge_62();
   }

   private static CommandArgumentType.ArgCreator _lambda_bridge_23() {
      return _jvm_bridge_63();
   }

   private static CommandArgumentType.ArgCreator _lambda_bridge_24() {
      return _jvm_bridge_64();
   }

   private static CommandArgumentType.ArgCreator _lambda_bridge_25() {
      return _jvm_bridge_65();
   }

   private static CommandArgumentType.ArgCreator _lambda_bridge_26() {
      return _jvm_bridge_66();
   }

   private static CommandArgumentType[] _f_20a51f() {
      return $VALUES;
   }

   private static CommandArgumentType _f_3296e0() {
      return PLAYER;
   }

   private static CommandArgumentType _f_19b6cf() {
      return INT;
   }

   private static CommandArgumentType _f_4f41() {
      return BOOL;
   }

   private static CommandArgumentType _f_78fae9() {
      return CHOICE;
   }

   private static CommandArgumentType _f_f4e992() {
      return DOUBLE;
   }

   private static CommandArgumentType _f_8c8d49() {
      return LONG;
   }

   private static CommandArgumentType _f_8e2771() {
      return STRING;
   }

   private static CommandArgumentType _f_b1de62() {
      return FORMATTED_DOUBLE;
   }

   private static CommandArgumentType _f_a2d24b() {
      return LONG_MATH;
   }

   private static CommandArgumentType _f_e09a3a() {
      return INT_MATH;
   }

   private static String _str_aea51(int var0, int var1) {
      String var2 = _c_b02f7d[var0];
      switch (var2 != null ? 358584143 : 1087045567) {
         case 358584143:
            return var2;
         case 1087045567:
            byte[] var3 = _b_373048[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -69,
               109,
               -106,
               126,
               -85,
               0,
               -81,
               83,
               -100,
               -102,
               -72,
               105,
               17,
               103,
               -75,
               -35,
               -121,
               83,
               -6,
               34,
               -29,
               -90,
               108,
               -116,
               49,
               64,
               -83,
               -37,
               -37,
               -28,
               27,
               -84
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 457204339 : 656020925) {
                  case 457204339:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-855236358) {
                        case -855236358:
                           continue;
                        default:
                           throw null;
                     }
                  case 656020925:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_b02f7d[var0] = var7;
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
      _b_373048[0] = new byte[]{106, 25, 1, 116, 111, 106};
      _b_373048[1] = new byte[]{60, -51, 32};
      _b_373048[2] = new byte[]{-20, -33, 98, 93};
      _b_373048[3] = new byte[]{9, 62, -83, -66, 25, 94};
      _b_373048[4] = new byte[]{54, -65, -53, 23, 46, -40};
      _b_373048[5] = new byte[]{10, 52, 25, 125};
      _b_373048[6] = new byte[]{-118, -100, 93, -47, -121, -30};
      _b_373048[7] = new byte[]{11, -61, -107, 51, 28, -75, -86, 22, 46, 36, -83, 38, -78, -60, -88, -104};
      _b_373048[8] = new byte[]{92, 1, -74, -101, 95, 110, -128, -91, 127};
      _b_373048[9] = new byte[]{-9, 37, -27, -3, -29, 71, -36, -57};
   }

   private static CommandArgumentType[] _native_api_42() {
      switch ((8124 * 8125 & 1) != 0 ? -673624132 : -763637936) {
         case -763637936:
            return (CommandArgumentType[])_jvm_bridge_67().clone();
         case -673624132:
            throw null;
         default:
            throw null;
      }
   }

   private static CommandArgumentType _native_api_43(String var0) {
      switch ((3085 * 3086 & 1) != 0 ? -1197076534 : 1908620061) {
         case -1197076534:
            throw null;
         case 1908620061:
            return Enum.valueOf(CommandArgumentType.class, var0);
         default:
            throw null;
      }
   }

   private CommandArgumentType.ArgCreator _native_api_44() {
      switch ((1005 * 1006 & 1) != 0 ? 762906974 : -445784908) {
         case -445784908:
            return this.creator;
         case 762906974:
            throw null;
         default:
            throw null;
      }
   }

   private static <T> T _native_api_45(T var0, Predicate<T> var1, String var2) {
      switch ((3745 * 3746 & 1) != 0 ? 21441985 : 1370094655) {
         case 21441985:
            throw null;
         case 1370094655:
            switch (var1.test(var0) ? -1294281446 : 154506698) {
               case -1294281446:
                  throw new IllegalStateException(var2);
               case 154506698:
                  return (T)var0;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private static Argument _native_api_46(YamlMap var0, String var1) {
      switch ((4633 * 4634 & 1) != 0 ? 587495215 : -1996388655) {
         case -1996388655:
            return new ArgumentInt(var1);
         case 587495215:
            throw null;
         default:
            throw null;
      }
   }

   private static Argument _native_api_47(YamlMap var0, String var1) {
      switch ((5683 * 5684 & 1) != 0 ? -1588298552 : -1098942253) {
         case -1588298552:
            throw null;
         case -1098942253:
            return new ArgumentLong(var1);
         default:
            throw null;
      }
   }

   private static Argument _native_api_48(YamlMap var0, String var1) {
      switch ((9726 * 9727 & 1) != 0 ? 1538550377 : -1346590899) {
         case -1346590899:
            return new ArgumentDouble(var1);
         case 1538550377:
            throw null;
         default:
            throw null;
      }
   }

   private static Argument _native_api_49(YamlMap var0, String var1) {
      switch ((352 * 353 & 1) != 0 ? -1660396803 : -1833719792) {
         case -1833719792:
            return new ArgumentString(var1);
         case -1660396803:
            throw null;
         default:
            throw null;
      }
   }

   private static Argument _native_api_50(YamlMap var0, String var1) {
      switch ((2237 * 2238 & 1) != 0 ? 225335758 : -1588972733) {
         case -1588972733:
            return new ArgumentLong(var1);
         case 225335758:
            throw null;
         default:
            throw null;
      }
   }

   private static Argument _native_api_51(YamlMap var0, String var1) {
      switch ((4287 * 4288 & 1) != 0 ? -95678351 : -2110203095) {
         case -2110203095:
            return new ArgumentDouble(var1);
         case -95678351:
            throw null;
         default:
            throw null;
      }
   }

   private static Argument _native_api_52(YamlMap var0, String var1) {
      switch ((9776 * 9777 & 1) != 0 ? -1928057319 : 867690362) {
         case -1928057319:
            throw null;
         case 867690362:
            return new ArgumentChoice(
               var1,
               (Collection)_jvm_bridge_69(
                     _jvm_bridge_68(
                        var0,
                        new String(new char[]{(char)(14591 ^ 14486), (char)(9079 ^ 8963), (char)('釪' ^ '醏'), (char)('롘' ^ '렵'), (char)('\ude5c' ^ '\ude2f')})
                     ),
                     YamlCodec.STRINGS,
                     List.of()
                  )
                  .getOrThrow()
            );
         default:
            throw null;
      }
   }

   private static Argument _native_api_53(YamlMap var0, String var1) {
      switch ((8999 * 9000 & 1) != 0 ? -101317952 : 942666587) {
         case -101317952:
            throw null;
         case 942666587:
            return new ArgumentBool(var1);
         default:
            throw null;
      }
   }

   private static Argument _native_api_54(YamlMap var0, String var1) {
      switch ((6472 * 6473 & 1) != 0 ? 1056214986 : -125079410) {
         case -125079410:
            return new ArgumentInt(var1);
         case 1056214986:
            throw null;
         default:
            throw null;
      }
   }

   private static Argument _native_api_55(YamlMap var0, String var1) {
      switch ((3404 * 3405 & 1) != 0 ? -1876940922 : 1788306400) {
         case -1876940922:
            throw null;
         case 1788306400:
            return new Argument<CommandSender, Player>(var1) {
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
               private final ArgumentPlayers<CommandSender> upper = new ArgumentPlayers(this.name, true);
               private static String[] _c_5e02c0;
               private static byte[][] _b_fdd9b2;

               public void parse(CommandSender var1, CommandReader var2, ArgumentMap var3) throws CommandMsgError {
                  this._native_api_9(var1, var2, var3);
               }

               public void suggest(CommandSender var1, CommandReader var2, SuggestionsList var3, ArgumentMap var4) throws CommandMsgError {
                  this._native_api_10(var1, var2, var3, var4);
               }

               private static void _sec_57ffe3() {
               }

               static {
                  _native_clinit_13();
               }

               private static String _str_525868(int var0, int var1) {
                  String var2 = _c_5e02c0[var0];
                  switch (var2 != null ? -1637935081 : -323681563) {
                     case -1637935081:
                        return var2;
                     case -323681563:
                        byte[] var3 = _b_fdd9b2[var0];
                        byte[] var4 = new byte[var3.length];
                        byte[] var5 = new byte[]{
                           -36,
                           90,
                           10,
                           123,
                           -7,
                           36,
                           -88,
                           -39,
                           -71,
                           -89,
                           -54,
                           8,
                           -24,
                           37,
                           85,
                           -121,
                           5,
                           95,
                           -78,
                           109,
                           103,
                           -33,
                           -40,
                           -85,
                           -4,
                           -110,
                           -48,
                           -34,
                           -121,
                           57,
                           -108,
                           -85
                        };
                        int var6 = 0;

                        while (true) {
                           switch (var6 < var3.length ? 1305331623 : 486564700) {
                              case 486564700:
                                 String var7 = new String(var4, StandardCharsets.UTF_8);
                                 _c_5e02c0[var0] = var7;
                                 return var7;
                              case 1305331623:
                                 var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                                 var6++;
                                 switch (-2040690020) {
                                    case -2040690020:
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
                  _b_fdd9b2[0] = new byte[]{-126, 68, 117, 78, -28, 47, -36, -32, -88, -30, -72, 60, -20, 42};
                  _b_fdd9b2[1] = new byte[]{-106, 119, 81, -36, -85, 13, -89, 126, -13, -97, -128, -95, -66, 0, 14, 48, 1, 117, -4, -54, 47, -26, -123, 0};
                  _b_fdd9b2[2] = new byte[]{62, 46, 15, 98, 88, 66, -69, -62, 6};
                  _b_fdd9b2[3] = new byte[]{-126, 5, -47, -108, -24, 118, 112};
                  _b_fdd9b2[4] = new byte[]{115, -9, -84, 50, 66};
                  _b_fdd9b2[5] = new byte[]{73, -102, 115, 84, 108, -27};
               }

               private void _native_api_9(CommandSender var1, CommandReader var2, ArgumentMap var3) {
                  switch ((8537 * 8538 & 1) != 0 ? -271329279 : 1743635289) {
                     case -271329279:
                        throw null;
                     case 1743635289:
                        _jvm_bridge_14(this.upper, var1, var2, var3);
                        Object var5 = _jvm_bridge_15(var3, this.name, null);
                        switch (var5 instanceof List ? 1427600775 : -1520204641) {
                           case 1427600775:
                              List var4 = (List)var5;
                              switch (var4.isEmpty() ? 662111986 : 592773498) {
                                 case 592773498:
                                    _jvm_bridge_16(var3, this.name, var4.get(-450460 + 450460));
                                    break;
                                 case 662111986:
                                    return;
                                 default:
                                    throw null;
                              }
                           case -1520204641:
                              return;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               }

               private void _native_api_10(CommandSender var1, CommandReader var2, SuggestionsList var3, ArgumentMap var4) {
                  switch ((888 * 889 & 1) != 0 ? -1482460710 : 910161205) {
                     case -1482460710:
                        throw null;
                     case 910161205:
                        _jvm_bridge_17(this.upper, var1, var2, var3, var4);
                        return;
                     default:
                        throw null;
                  }
               }

               private void _native_api_11(Object var1, CommandReader var2, SuggestionsList var3, ArgumentMap var4) {
                  switch ((3816 * 3817 & 1) != 0 ? 1226975776 : 790886816) {
                     case 790886816:
                        _jvm_bridge_18(this, (CommandSender)var1, var2, var3, var4);
                        return;
                     case 1226975776:
                        throw null;
                     default:
                        throw null;
                  }
               }

               private void _native_api_12(Object var1, CommandReader var2, ArgumentMap var3) {
                  switch ((1854 * 1855 & 1) != 0 ? 842297936 : -658544918) {
                     case -658544918:
                        _jvm_bridge_19(this, (CommandSender)var1, var2, var3);
                        return;
                     case 842297936:
                        throw null;
                     default:
                        throw null;
                  }
               }

               private static void _native_clinit_13() {
                  _c_5e02c0 = new String[6];
                  _b_fdd9b2 = new byte[6][];
                  _str_chunk_0();
                  _sec_57ffe3();
               }

               private static void _jvm_bridge_14(ArgumentPlayers var0, Object var1, CommandReader var2, ArgumentMap var3) {
                  var0.parse(var1, var2, var3);
               }

               private static Object _jvm_bridge_15(ArgumentMap var0, String var1, Object var2) {
                  return var0.put(var1, var2);
               }

               private static Object _jvm_bridge_16(ArgumentMap var0, String var1, Object var2) {
                  return var0.put(var1, var2);
               }

               private static void _jvm_bridge_17(ArgumentPlayers var0, Object var1, CommandReader var2, SuggestionsList var3, ArgumentMap var4) {
                  var0.suggest(var1, var2, var3, var4);
               }

               private static void _jvm_bridge_18(Argument var0, CommandSender var1, CommandReader var2, SuggestionsList var3, ArgumentMap var4) {
                  var0.suggest(var1, var2, var3, var4);
               }

               private static void _jvm_bridge_19(Argument var0, CommandSender var1, CommandReader var2, ArgumentMap var3) {
                  var0.parse(var1, var2, var3);
               }
            };
         default:
            throw null;
      }
   }

   private static CommandArgumentType[] _native_api_56() {
      switch ((8918 * 8919 & 1) != 0 ? 1408680488 : -1949291530) {
         case -1949291530:
            CommandArgumentType[] var10000 = new CommandArgumentType[(3756207 ^ -3756197) + ((3756207 & -3756197) << 1)];
            var10000[-78492680 + 78492680] = _jvm_bridge_70();
            var10000[(219810910 ^ -219810909) + ((219810910 & -219810909) << 1)] = _jvm_bridge_71();
            var10000[(225211630 ^ -225211628) + ((225211630 & -225211628) << 1)] = _jvm_bridge_72();
            var10000[(117952464 ^ -117952461) + ((117952464 & -117952461) << 1)] = _jvm_bridge_73();
            var10000[(31126673 ^ -31126669) + ((31126673 & -31126669) << 1)] = _jvm_bridge_74();
            var10000[-58492190 + 58492195] = _jvm_bridge_75();
            var10000[-96455639 + 96455645] = _jvm_bridge_76();
            var10000[(87736655 ^ -87736648) + ((87736655 & -87736648) << 1)] = _jvm_bridge_77();
            var10000[-101834004 + 101834012] = _jvm_bridge_78();
            var10000[(14515996 ^ -14515987) + ((14515996 & -14515987) << 1)] = _jvm_bridge_79();
            return var10000;
         case 1408680488:
            throw null;
         default:
            throw null;
      }
   }

   private static CommandArgumentType.ArgCreator _jvm_bridge_57() {
      return (var0, var1) -> _native_api_55(var0, var1);
   }

   private static CommandArgumentType.ArgCreator _jvm_bridge_58() {
      return (var0, var1) -> _native_api_54(var0, var1);
   }

   private static CommandArgumentType.ArgCreator _jvm_bridge_59() {
      return (var0, var1) -> _native_api_53(var0, var1);
   }

   private static CommandArgumentType.ArgCreator _jvm_bridge_60() {
      return (var0, var1) -> _native_api_52(var0, var1);
   }

   private static CommandArgumentType.ArgCreator _jvm_bridge_61() {
      return (var0, var1) -> _native_api_51(var0, var1);
   }

   private static CommandArgumentType.ArgCreator _jvm_bridge_62() {
      return (var0, var1) -> _native_api_50(var0, var1);
   }

   private static CommandArgumentType.ArgCreator _jvm_bridge_63() {
      return (var0, var1) -> _native_api_49(var0, var1);
   }

   private static CommandArgumentType.ArgCreator _jvm_bridge_64() {
      return (var0, var1) -> _native_api_48(var0, var1);
   }

   private static CommandArgumentType.ArgCreator _jvm_bridge_65() {
      return (var0, var1) -> _native_api_47(var0, var1);
   }

   private static CommandArgumentType.ArgCreator _jvm_bridge_66() {
      return (var0, var1) -> _native_api_46(var0, var1);
   }

   private static CommandArgumentType[] _jvm_bridge_67() {
      return _f_20a51f();
   }

   private static YamlValue _jvm_bridge_68(YamlMap var0, String var1) {
      return var0.get(var1);
   }

   private static DataResult _jvm_bridge_69(YamlValue var0, YamlCodec var1, Object var2) {
      return var0.decode(var1, var2);
   }

   private static CommandArgumentType _jvm_bridge_70() {
      return _f_3296e0();
   }

   private static CommandArgumentType _jvm_bridge_71() {
      return _f_19b6cf();
   }

   private static CommandArgumentType _jvm_bridge_72() {
      return _f_4f41();
   }

   private static CommandArgumentType _jvm_bridge_73() {
      return _f_78fae9();
   }

   private static CommandArgumentType _jvm_bridge_74() {
      return _f_f4e992();
   }

   private static CommandArgumentType _jvm_bridge_75() {
      return _f_8c8d49();
   }

   private static CommandArgumentType _jvm_bridge_76() {
      return _f_8e2771();
   }

   private static CommandArgumentType _jvm_bridge_77() {
      return _f_b1de62();
   }

   private static CommandArgumentType _jvm_bridge_78() {
      return _f_a2d24b();
   }

   private static CommandArgumentType _jvm_bridge_79() {
      return _f_e09a3a();
   }

   public interface ArgCreator {
      Argument<CommandSender, ?> create(YamlMap var1, String var2);
   }
}
