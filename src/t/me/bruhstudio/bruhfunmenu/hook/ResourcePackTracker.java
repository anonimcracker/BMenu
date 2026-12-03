package t.me.bruhstudio.bruhfunmenu.hook;

import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.player.PlayerResourcePackStatusEvent;
import org.bukkit.plugin.Plugin;

public class ResourcePackTracker implements Listener {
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
   private static final UUID NO_ID = new UUID(0L, 0L);
   private static final Map<UUID, Boolean> GLOBAL_OVERRIDE = new ConcurrentHashMap<>();
   private static final Set<String> POSITIVE_STATUSES = Set.of(_str_d314f9(3, -452745273), _str_d314f9(4, 1199144419));
   private final Plugin plugin;
   private final Map<UUID, Map<UUID, String>> packStatuses = new ConcurrentHashMap<>();
   private boolean active;
   private Object logApiManager;
   private Method logApiHasRp;
   private Method playerStatusesMethod;
   private Method playerStatusMethod;
   private Method eventGetIdMethod;
   private boolean eventGetIdResolved;
   private final Map<UUID, Boolean> override = new ConcurrentHashMap<>();
   private volatile boolean assumeAll;
   private static volatile boolean GLOBAL_ASSUME_ALL;
   private static String[] _c_c6d901 = new String[11];
   private static byte[][] _b_3b9165 = new byte[11][];

   public static void setOverrideGlobal(UUID var0, Boolean var1) {
      _native_api_32(var0, var1);
   }

   public ResourcePackTracker(Plugin var1) {
      this.plugin = var1;
   }

   public void setOverride(UUID var1, Boolean var2) {
      this._native_api_33(var1, var2);
   }

   public void enable() {
      this._native_api_34();
   }

   public void disable() {
      this._native_api_35();
   }

   public void setAssumeAll(boolean var1) {
      this._native_api_36(var1);
   }

   public boolean hasResourcePack(Player var1) {
      return this._native_api_37(var1);
   }

   private boolean anyPositive(Map<UUID, String> var1) {
      return this._native_api_38(var1);
   }

   private boolean queryLogApi(UUID var1) {
      return this._native_api_39(var1);
   }

   private boolean queryPlayerApi(Player var1) {
      return this._native_api_40(var1);
   }

   private boolean matchesPositive(Object var1) {
      return this._native_api_41(var1);
   }

   @EventHandler(
      priority = EventPriority.MONITOR
   )
   public void onStatus(PlayerResourcePackStatusEvent var1) {
      this._native_api_42(var1);
   }

   private UUID extractPackId(PlayerResourcePackStatusEvent var1) {
      return this._native_api_43(var1);
   }

   @EventHandler(
      priority = EventPriority.MONITOR
   )
   public void onQuit(PlayerQuitEvent var1) {
      this._native_api_44(var1);
   }

   static {
      _str_chunk_0();
      _sec_85ca5();
   }

   private static Function _lambda_bridge_16() {
      return _jvm_bridge_46();
   }

   private static void _sec_85ca5() {
   }

   private static Map _f_1b6a46() {
      return GLOBAL_OVERRIDE;
   }

   private static Map _f_8eec47() {
      return GLOBAL_OVERRIDE;
   }

   private static Map _f_105e16() {
      return GLOBAL_OVERRIDE;
   }

   private static Set _f_f7a23f() {
      return POSITIVE_STATUSES;
   }

   private static Set _f_44ef5f() {
      return POSITIVE_STATUSES;
   }

   private static Set _f_133bc6() {
      return POSITIVE_STATUSES;
   }

   private static Set _f_157dbc() {
      return POSITIVE_STATUSES;
   }

   private static Set _f_29f9a0() {
      return POSITIVE_STATUSES;
   }

   private static UUID _f_b5326b() {
      return NO_ID;
   }

   private static Map _f_3d8ef5() {
      return GLOBAL_OVERRIDE;
   }

   private static String _str_d314f9(int var0, int var1) {
      String var2 = _c_c6d901[var0];
      switch (var2 != null ? 1365488587 : 1473273273) {
         case 1365488587:
            return var2;
         case 1473273273:
            byte[] var3 = _b_3b9165[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               54, -119, 18, 6, 92, 22, -108, -76, 26, 113, 36, 79, -74, 15, -11, 40, -96, -66, 37, 105, 43, 100, 94, 43, 45, -25, 3, 89, 30, -42, -71, 61
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 299065831 : 305546855) {
                  case 299065831:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (1546475977) {
                        case 1546475977:
                           continue;
                        default:
                           throw null;
                     }
                  case 305546855:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_c6d901[var0] = var7;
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
      _b_3b9165[0] = new byte[]{-5, -67, -60, 107, -100, 48, 94, -2, -51, 71, -28, 32, 114, 57, 59};
      _b_3b9165[1] = new byte[]{42, 91, -12, -11, 66, -46, 105, 96, 19, -91, -45, -66, -84, -37, 12, -38, -81, 104, -61, -67, 35, -74, -65};
      _b_3b9165[2] = new byte[]{68, -80, -86, 87, 44, 57, 55, -62, 125, 78, -115, 28, -62, 48, 82, 120, -63, -125, -99, 31, 77};
      _b_3b9165[3] = new byte[]{-94, 123, 82, -96, -34, -30, -60, 23, -120, -102, 107, -13, 46, -28, -71, -116, 35, 92, 98};
      _b_3b9165[4] = new byte[]{-111, -69, 60, 15, -13, 36, -84, -73, -68, 72};
      _b_3b9165[5] = new byte[]{59, -4, -60, 75, 18, 118, 73, -11, 88, 95, -1, 3, -31, 107};
      _b_3b9165[6] = new byte[]{94, -64, -116, -27, 44, 91, 94, 87, 114, 45, -85, -94, -62, 78, 107, -37, -122, -16, -82, -118, 65, 57, -58, -60};
      _b_3b9165[7] = new byte[]{110, 120, 65, 31, 71, -11, -47, -81, 31};
      _b_3b9165[8] = new byte[]{-45, -53, 105, -83, -10, 89, -20};
      _b_3b9165[9] = new byte[]{46, -100, 39, -41, 80};
      _b_3b9165[10] = new byte[]{-100, -1, -10, 127, -10, 97};
   }

   private static void _native_api_32(UUID var0, Boolean var1) {
      switch ((4385 * 4386 & 1) != 0 ? -248687066 : -1349151364) {
         case -1349151364:
            switch (var1 == null ? 801091020 : -805567558) {
               case -805567558:
                  _jvm_bridge_48().put(var0, var1);
                  return;
               case 801091020:
                  _jvm_bridge_47().remove(var0);
                  switch (1676688889) {
                     case 1676688889:
                        return;
                     default:
                        throw null;
                  }
               default:
                  throw null;
            }
         case -248687066:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_33(UUID var1, Boolean var2) {
      switch ((2519 * 2520 & 1) != 0 ? -301442647 : -1685797273) {
         case -1685797273:
            _jvm_bridge_49(var1, var2);
            return;
         case -301442647:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_34() {
      if ((2144 * 2145 & 1) != 0) {
         throw null;
      } else {
         Plugin var1 = Bukkit.getPluginManager()
            .getPlugin(
               new String(
                  new char[]{
                     (char)(12172 ^ 12224), (char)('췣' ^ '춌'), (char)(8292 ^ 8195), (char)('\ua7db' ^ 'Ꞛ'), (char)(23551 ^ 23471), (char)(22056 ^ 22113)
                  }
               )
            );
         if (var1 != null) {
            try {
               Method var2 = var1.getClass()
                  .getMethod(
                     new String(
                        new char[]{
                           (char)('躓' ^ '軴'),
                           (char)(14635 ^ 14670),
                           (char)('ꔒ' ^ 'ꕦ'),
                           (char)(30974 ^ 30892),
                           (char)(18163 ^ 18070),
                           (char)(10435 ^ 10416),
                           (char)('ꑩ' ^ 'ꐆ'),
                           (char)('휡' ^ '흔'),
                           (char)(24401 ^ 24355),
                           (char)('\uedfb' ^ '\ued98'),
                           (char)(13051 ^ 12958),
                           (char)('表' ^ '蠸'),
                           (char)('쒉' ^ '쓨'),
                           (char)('뤫' ^ '륈'),
                           (char)(13243 ^ 13264),
                           (char)(30119 ^ 30186),
                           (char)('\ueb8b' ^ '\uebea'),
                           (char)(31281 ^ 31327),
                           (char)('\ue656' ^ '\ue637'),
                           (char)(28118 ^ 28081),
                           (char)('ꄦ' ^ 'ꅃ'),
                           (char)('뼆' ^ '뽴')
                        }
                     )
                  );
               Object var3 = var2.invoke(var1);
               Class var10000 = var3.getClass();
               String var10001 = _str_d314f9(0, 1067799973);
               Class[] var10002 = new Class[-233517655 + 233517656];
               var10002[(209335766 ^ -209335766) + ((209335766 & -209335766) << 1)] = UUID.class;
               Method var4 = var10000.getMethod(var10001, var10002);
               this.logApiManager = var3;
               this.logApiHasRp = var4;
            } catch (Throwable var7) {
            }
         }

         try {
            this.playerStatusesMethod = Player.class.getMethod(_str_d314f9(1, -1584220293));
         } catch (NoSuchMethodException var6) {
         }

         if (this.playerStatusesMethod == null) {
            try {
               this.playerStatusMethod = Player.class.getMethod(_str_d314f9(2, 63724565));
            } catch (NoSuchMethodException var5) {
            }
         }

         Bukkit.getPluginManager().registerEvents(this, this.plugin);
         this.active = ((1689939719 ^ 1689939718) != 0);
      }
   }

   private void _native_api_35() {
      switch ((8973 * 8974 & 1) != 0 ? -1487821203 : -2038855094) {
         case -2038855094:
            switch (this.active ? -2089459561 : -1926131078) {
               case -2089459561:
                  HandlerList.unregisterAll(this);
                  this.active = (((43922174 ^ -43922174) + ((43922174 & -43922174) << 1)) != 0);
               case -1926131078:
                  this.packStatuses.clear();
                  this.logApiManager = null;
                  this.logApiHasRp = null;
                  this.playerStatusesMethod = null;
                  this.playerStatusMethod = null;
                  this.eventGetIdMethod = null;
                  this.eventGetIdResolved = ((-218059899 + 218059899) != 0);
                  return;
               default:
                  throw null;
            }
         case -1487821203:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_36(boolean var1) {
      switch ((4968 * 4969 & 1) != 0 ? -800159155 : 482713159) {
         case -800159155:
            throw null;
         case 482713159:
            this.assumeAll = var1;
            if (var1) {
               GLOBAL_ASSUME_ALL = true;
            }
            return;
         default:
            throw null;
      }
   }

   private boolean _native_api_37(Player var1) {
      switch ((4604 * 4605 & 1) != 0 ? 65156006 : 712572061) {
         case 65156006:
            throw null;
         case 712572061:
            switch (var1 == null ? 1450697014 : 1711662667) {
               case 1450697014:
                  return (((104143735 ^ -104143735) + ((104143735 & -104143735) << 1)) != 0);
               case 1711662667:
                  UUID var2 = var1.getUniqueId();
                  Boolean var3 = (Boolean)_jvm_bridge_50().get(var2);
                  switch (var3 != null ? -1419331465 : 1991956554) {
                     case -1419331465:
                        return var3;
                     case 1991956554:
                        switch ((this.assumeAll || GLOBAL_ASSUME_ALL) ? -178987830 : 1233508165) {
                           case -178987830:
                              return (((165077768 ^ -165077767) + ((165077768 & -165077767) << 1)) != 0);
                           case 1233508165:
                              switch (_jvm_bridge_51(this, this.packStatuses.get(var2)) ? -1422401955 : -233374323) {
                                 case -1422401955:
                                    return (((21496085 ^ -21496084) + ((21496085 & -21496084) << 1)) != 0);
                                 case -233374323:
                                    return ((switch (_jvm_bridge_52(this, var2) ? -1821046842 : -763527988) {
                                       case -1821046842 -> {
                                          yield (84857802 ^ -84857801) + ((84857802 & -84857801) << 1);
                                          switch (-1336988401) {
                                             case -1336988401:
                                             default:
                                                throw null;
                                          }
                                       }
                                       case -763527988 -> _jvm_bridge_53(this, var1);
                                       default -> throw null;
                                    }) != 0);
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
         default:
            throw null;
      }
   }

   private boolean _native_api_38(Map<UUID, String> var1) {
      switch ((1665 * 1666 & 1) != 0 ? 1835012124 : -2123864926) {
         case -2123864926:
            switch (var1 != null ? -665986566 : 1470837171) {
               case -665986566:
                  switch (!var1.isEmpty() ? -1415163509 : 1762830966) {
                     case -1415163509:
                        Iterator var2 = var1.values().iterator();

                        while (true) {
                           switch (var2.hasNext() ? -1754682320 : -999452714) {
                              case -1754682320:
                                 String var3 = (String)var2.next();
                                 switch (_jvm_bridge_54().contains(var3) ? -107077961 : -2031152176) {
                                    case -2031152176:
                                       switch (-731369782) {
                                          case -731369782:
                                             continue;
                                          default:
                                             throw null;
                                       }
                                    case -107077961:
                                       return (((185643734 ^ -185643733) + ((185643734 & -185643733) << 1)) != 0);
                                    default:
                                       throw null;
                                 }
                              case -999452714:
                                 return (((103291866 ^ -103291866) + ((103291866 & -103291866) << 1)) != 0);
                              default:
                                 throw null;
                           }
                        }
                     case 1762830966:
                        break;
                     default:
                        throw null;
                  }
               case 1470837171:
                  return (((16026077 ^ -16026077) + ((16026077 & -16026077) << 1)) != 0);
               default:
                  throw null;
            }
         case 1835012124:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_39(UUID var1) {
      if ((8225 * 8226 & 1) != 0) {
         throw null;
      } else if (this.logApiHasRp == null) {
         return (((62092025 ^ -62092025) + ((62092025 & -62092025) << 1)) != 0);
      } else {
         try {
            Method var10000 = this.logApiHasRp;
            Object var10001 = this.logApiManager;
            Object[] var10002 = new Object[-186517544 + 186517545];
            var10002[(62411562 ^ -62411562) + ((62411562 & -62411562) << 1)] = var1;
            Object var2 = var10000.invoke(var10001, var10002);
            return ((var2 instanceof Boolean && (Boolean)var2 ? 842042383 ^ 842042382 : (79297030 ^ -79297030) + ((79297030 & -79297030) << 1)) != 0);
         } catch (Throwable var3) {
            return ((-54092437 + 54092437) != 0);
         }
      }
   }

   private boolean _native_api_40(Player var1) {
      if ((5916 * 5917 & 1) != 0) {
         throw null;
      } else {
         try {
            if (this.playerStatusesMethod != null) {
               Object var4 = this.playerStatusesMethod.invoke(var1);
               return _jvm_bridge_55(this, var4);
            }

            if (this.playerStatusMethod != null) {
               Object var2 = this.playerStatusMethod.invoke(var1);
               return ((var2 != null && _jvm_bridge_56().contains(String.valueOf(var2))
                  ? (65340733 ^ -65340732) + ((65340733 & -65340732) << 1)
                  : -195105965 + 195105965) != 0);
            }
         } catch (Throwable var3) {
         }

         return ((-2128537599 ^ -2128537599) != 0);
      }
   }

   private boolean _native_api_41(Object var1) {
      switch ((40 * 41 & 1) != 0 ? -1630127822 : -1336803370) {
         case -1630127822:
            throw null;
         case -1336803370:
            switch (var1 == null ? -586675845 : -4949779) {
               case -586675845:
                  return ((-152957099 + 152957099) != 0);
               case -4949779:
                  switch (var1 instanceof Map ? -870734563 : -477059546) {
                     case -870734563:
                        Map var2 = (Map)var1;
                        Iterator var8 = var2.values().iterator();

                        while (true) {
                           switch (var8.hasNext() ? 549401000 : -1620905931) {
                              case -1620905931:
                                 return ((-191544246 + 191544246) != 0);
                              case 549401000:
                                 Object var9 = var8.next();
                                 switch (_jvm_bridge_57().contains(String.valueOf(var9)) ? 1539168206 : 101764584) {
                                    case 101764584:
                                       switch (-775953032) {
                                          case -775953032:
                                             continue;
                                          default:
                                             throw null;
                                       }
                                    case 1539168206:
                                       return (((246697023 ^ -246697022) + ((246697023 & -246697022) << 1)) != 0);
                                    default:
                                       throw null;
                                 }
                              default:
                                 throw null;
                           }
                        }
                     case -477059546:
                        switch (!(var1 instanceof Iterable) ? 2002384972 : -571166319) {
                           case -571166319:
                              Iterator var3 = ((Iterable)var1).iterator();

                              label108:
                              while (true) {
                                 switch (var3.hasNext() ? 37140750 : -2130131812) {
                                    case -2130131812:
                                       return (((90638729 ^ -90638729) + ((90638729 & -90638729) << 1)) != 0);
                                    case 37140750:
                                       Object var4 = var3.next();
                                       String var5 = String.valueOf(var4);
                                       Iterator var6 = _jvm_bridge_59().iterator();

                                       while (true) {
                                          switch (var6.hasNext() ? 705226567 : 688353988) {
                                             case 688353988:
                                                switch (202926964) {
                                                   case 202926964:
                                                      continue label108;
                                                   default:
                                                      throw null;
                                                }
                                             case 705226567:
                                                String var7 = (String)var6.next();
                                                switch (var5.contains(var7) ? 825504330 : 1325025370) {
                                                   case 825504330:
                                                      return ((-202026142 + 202026143) != 0);
                                                   case 1325025370:
                                                      switch (-275014236) {
                                                         case -275014236:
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
                           case 2002384972:
                              return _jvm_bridge_58().contains(String.valueOf(var1));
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

   private void _native_api_42(PlayerResourcePackStatusEvent var1) {
      switch ((679 * 680 & 1) != 0 ? -213566658 : -1784269675) {
         case -1784269675:
            UUID var2 = var1.getPlayer().getUniqueId();
            UUID var3 = _jvm_bridge_60(this, var1);
            String var4 = var1.getStatus().name();
            Map var5 = this.packStatuses.computeIfAbsent(var2, _jvm_bridge_61());
            var5.put(var3, var4);
            return;
         case -213566658:
            throw null;
         default:
            throw null;
      }
   }

   private UUID _native_api_43(PlayerResourcePackStatusEvent var1) {
      if ((1371 * 1372 & 1) != 0) {
         throw null;
      } else {
         if (!this.eventGetIdResolved) {
            try {
               this.eventGetIdMethod = var1.getClass()
                  .getMethod(
                     new String(
                        new char[]{(char)('ힺ' ^ 'ퟝ'), (char)('\uef3d' ^ '\uef58'), (char)('\ue86c' ^ '\ue818'), (char)(17965 ^ 18020), (char)('낫' ^ '냯')}
                     )
                  );
            } catch (NoSuchMethodException var6) {
               try {
                  this.eventGetIdMethod = var1.getClass()
                     .getMethod(
                        new String(new char[]{(char)('\ue14c' ^ '\ue12b'), (char)(6380 ^ 6281), (char)(5214 ^ 5162), (char)('麚' ^ '黓'), (char)(21694 ^ 21722)})
                     );
               } catch (NoSuchMethodException var5) {
               }
            }

            this.eventGetIdResolved = ((-502182699 ^ -502182700) != 0);
         }

         if (this.eventGetIdMethod != null) {
            try {
               Object var3 = this.eventGetIdMethod.invoke(var1);
               if (var3 instanceof UUID) {
                  return (UUID)var3;
               }
            } catch (Throwable var4) {
            }
         }

         return _jvm_bridge_62();
      }
   }

   private void _native_api_44(PlayerQuitEvent var1) {
      switch ((2617 * 2618 & 1) != 0 ? 898949883 : -663206058) {
         case -663206058:
            this.packStatuses.remove(var1.getPlayer().getUniqueId());
            _jvm_bridge_63().remove(var1.getPlayer().getUniqueId());
            return;
         case 898949883:
            throw null;
         default:
            throw null;
      }
   }

   private static Map _native_api_45(UUID var0) {
      switch ((4966 * 4967 & 1) != 0 ? 151389073 : 332934941) {
         case 151389073:
            throw null;
         case 332934941:
            return new ConcurrentHashMap();
         default:
            throw null;
      }
   }

   private static Function _jvm_bridge_46() {
      return var0 -> _native_api_45(var0);
   }

   private static Map _jvm_bridge_47() {
      return _f_1b6a46();
   }

   private static Map _jvm_bridge_48() {
      return _f_8eec47();
   }

   private static void _jvm_bridge_49(UUID var0, Boolean var1) {
      setOverrideGlobal(var0, var1);
   }

   private static Map _jvm_bridge_50() {
      return _f_105e16();
   }

   private static boolean _jvm_bridge_51(ResourcePackTracker var0, Map var1) {
      return var0.anyPositive(var1);
   }

   private static boolean _jvm_bridge_52(ResourcePackTracker var0, UUID var1) {
      return var0.queryLogApi(var1);
   }

   private static boolean _jvm_bridge_53(ResourcePackTracker var0, Player var1) {
      return var0.queryPlayerApi(var1);
   }

   private static Set _jvm_bridge_54() {
      return _f_f7a23f();
   }

   private static boolean _jvm_bridge_55(ResourcePackTracker var0, Object var1) {
      return var0.matchesPositive(var1);
   }

   private static Set _jvm_bridge_56() {
      return _f_44ef5f();
   }

   private static Set _jvm_bridge_57() {
      return _f_133bc6();
   }

   private static Set _jvm_bridge_58() {
      return _f_157dbc();
   }

   private static Set _jvm_bridge_59() {
      return _f_29f9a0();
   }

   private static UUID _jvm_bridge_60(ResourcePackTracker var0, PlayerResourcePackStatusEvent var1) {
      return var0.extractPackId(var1);
   }

   private static Function _jvm_bridge_61() {
      return _lambda_bridge_16();
   }

   private static UUID _jvm_bridge_62() {
      return _f_b5326b();
   }

   private static Map _jvm_bridge_63() {
      return _f_3d8ef5();
   }
}
