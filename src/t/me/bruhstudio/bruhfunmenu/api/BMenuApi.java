package t.me.bruhstudio.bruhfunmenu.api;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.ToIntFunction;
import java.util.logging.Level;
import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.entity.HumanEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.event.inventory.InventoryOpenEvent;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.event.server.PluginDisableEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.InventoryView;
import org.bukkit.plugin.Plugin;

public final class BMenuApi implements Listener {
   private static BMenuApi instance;
   private final Plugin host;
   private final Map<Inventory, InventorySession> active = new IdentityHashMap<>();
   private final Set<Plugin> closingOwners = Collections.newSetFromMap(new IdentityHashMap<>());
   private boolean closed;
   private boolean stopping;
   private static String[] _c_ff8546;
   private static byte[][] _b_796b92;

   private BMenuApi(Plugin var1) {
      this.host = Objects.requireNonNull(var1, new String(new char[]{(char)(18111 ^ 18135), (char)('鬋' ^ '魤'), (char)('띰' ^ '뜃'), (char)(8624 ^ 8644)}));
      Bukkit.getPluginManager().registerEvents(this, var1);
   }

   public static void install(Plugin var0) {
      _native_api_32(var0);
   }

   public static BMenuApi get() {
      return _native_api_33();
   }

   public static void uninstall(Plugin var0) {
      _native_api_34(var0);
   }

   static void requireMainThread() {
      _native_api_35();
   }

   private void checkOwner(Plugin var1) {
      this._native_api_36(var1);
   }

   public InventorySession create(Plugin var1, InventoryHolder var2, int var3) {
      return this._native_api_37(var1, var2, var3);
   }

   public InventorySession create(Plugin var1, InventoryHolder var2, int var3, String var4) {
      return this._native_api_38(var1, var2, var3, var4);
   }

   public InventorySession create(Plugin var1, InventoryHolder var2, int var3, Component var4) {
      return this._native_api_39(var1, var2, var3, var4);
   }

   public InventorySession create(Plugin var1, InventoryHolder var2, InventoryType var3, String var4) {
      return this._native_api_40(var1, var2, var3, var4);
   }

   public InventorySession create(Plugin var1, InventoryHolder var2, InventoryType var3, Component var4) {
      return this._native_api_41(var1, var2, var3, var4);
   }

   public InventorySession create(Plugin var1, InventoryHolder var2, InventoryType var3) {
      return this._native_api_42(var1, var2, var3);
   }

   public boolean isManaged(Inventory var1) {
      return this._native_api_43(var1);
   }

   public InventorySession session(Inventory var1) {
      return this._native_api_44(var1);
   }

   public int activeSessionCount() {
      return this._native_api_45();
   }

   public int activeViewerCount() {
      return this._native_api_46();
   }

   InventoryView open(InventorySession var1, Player var2) {
      return this._native_api_47(var1, var2);
   }

   private void discardIfUnused(InventorySession var1) {
      this._native_api_48(var1);
   }

   private <T> void dispatch(InventorySession var1, Consumer<T> var2, T var3) {
      this._native_api_49(var1, var2, var3);
   }

   @EventHandler(
      priority = EventPriority.NORMAL,
      ignoreCancelled = false
   )
   public void onClick(InventoryClickEvent var1) {
      this._native_api_50(var1);
   }

   @EventHandler(
      priority = EventPriority.NORMAL,
      ignoreCancelled = false
   )
   public void onDrag(InventoryDragEvent var1) {
      this._native_api_51(var1);
   }

   @EventHandler(
      priority = EventPriority.MONITOR,
      ignoreCancelled = true
   )
   public void onOpen(InventoryOpenEvent var1) {
      this._native_api_52(var1);
   }

   @EventHandler(
      priority = EventPriority.NORMAL
   )
   public void onClose(InventoryCloseEvent var1) {
      this._native_api_53(var1);
   }

   @EventHandler(
      priority = EventPriority.MONITOR
   )
   public void onDisable(PluginDisableEvent var1) {
      this._native_api_54(var1);
   }

   void closeAll(InventorySession var1) {
      this._native_api_55(var1);
   }

   public void closeOwner(Plugin var1) {
      this._native_api_56(var1);
   }

   private static ToIntFunction _lambda_bridge_27() {
      return _jvm_bridge_58();
   }

   private static void _sec_a81acc() {
   }

   static {
      _native_clinit_59();
   }

   private static BMenuApi _f_40e0eb() {
      return instance;
   }

   private static BMenuApi _f_5c4774() {
      return instance;
   }

   private static BMenuApi _f_a30f43() {
      return instance;
   }

   private static String _str_5226fb(int var0, int var1) {
      String var2 = _c_ff8546[var0];
      switch (var2 != null ? 17849365 : -990155195) {
         case -990155195:
            byte[] var3 = _b_796b92[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -74,
               11,
               40,
               111,
               -125,
               -108,
               -64,
               -20,
               -106,
               114,
               -63,
               123,
               -43,
               -99,
               78,
               116,
               127,
               5,
               -90,
               63,
               -104,
               -26,
               -31,
               -37,
               58,
               -75,
               37,
               54,
               -115,
               -17,
               14,
               -36
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 5817570 : 858131921) {
                  case 5817570:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-1447442701) {
                        case -1447442701:
                           continue;
                        default:
                           throw null;
                     }
                  case 858131921:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_ff8546[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         case 17849365:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_796b92[0] = new byte[]{120, 30, 63, 98, 32, -117, -50, -6, 112, 112, -104, 106, 37, -51, 83, 101, -113, 20, -67, 43, 126, -14, -94, -125};
      _b_796b92[1] = new byte[]{64, 114, 22, -4, 24, -5, -11, 121, 94, 7, -2, -13, 78, -24, 109, -78, -89, 117, -103, -86, 74, -108, -42};
      _b_796b92[2] = new byte[]{-113, 79, 94, 82, -113, -50, -9, -63, -116, 122, -71, 89, -38, -39, 48, 94, 115};
      _b_796b92[3] = new byte[]{
         111,
         -49,
         -127,
         -88,
         125,
         74,
         112,
         60,
         127,
         -8,
         124,
         -68,
         41,
         88,
         -1,
         -79,
         -100,
         -113,
         13,
         -14,
         40,
         45,
         30,
         29,
         -61,
         121,
         -100,
         -15,
         111,
         32,
         -65,
         10,
         6,
         -46,
         -110,
         -66,
         96,
         87,
         112,
         32
      };
      _b_796b92[4] = new byte[]{-28, 123, -23, 10, -110, -15, 10, -123, -117, 89, 13, 31, -35, -4};
      _b_796b92[5] = new byte[]{22, -6, 50, 105, 59, 97, -114, -22, 54, -106, -54, 115, 105, 100, 84, 98, -111, -13, -87, 57, 58, 3, -3, -47};
      _b_796b92[6] = new byte[]{-30, 39, 111, -41, -108, -86, -111, 86, -97};
      _b_796b92[7] = new byte[]{-63, -4, -79, 33, -69, 110, 90};
      _b_796b92[8] = new byte[]{-61, -99, -120, -121, -30};
      _b_796b92[9] = new byte[]{-91, 65, -48, -16, -112, -33};
   }

   private static void _native_api_32(Plugin var0) {
      switch ((1182 * 1183 & 1) != 0 ? 511007882 : -869646211) {
         case -869646211:
            _jvm_bridge_60();
            switch (_jvm_bridge_61() != null ? -1795630093 : -507560466) {
               case -1795630093:
                  throw new IllegalStateException(
                     new String(
                        new char[]{
                           (char)(6008 ^ 5946),
                           (char)(29096 ^ 29157),
                           (char)('ꇮ' ^ 'ꆋ'),
                           (char)(26262 ^ 26360),
                           (char)('頠' ^ '顕'),
                           (char)(9446 ^ 9414),
                           (char)('뎁' ^ '돀'),
                           (char)(15500 ^ 15580),
                           (char)('\udf9a' ^ '\udfd3'),
                           (char)('\ud855' ^ '\ud875'),
                           (char)(13846 ^ 13943),
                           (char)('횕' ^ '훹'),
                           (char)('膥' ^ '臗'),
                           (char)('윰' ^ '읕'),
                           (char)(18488 ^ 18521),
                           (char)('菛' ^ '莿'),
                           (char)(27877 ^ 27804),
                           (char)(4591 ^ 4559),
                           (char)('鳟' ^ '鲶'),
                           (char)('휆' ^ '흨'),
                           (char)(28669 ^ 28558),
                           (char)('螘' ^ '蟬'),
                           (char)('豧' ^ '谆'),
                           (char)('팣' ^ '퍏'),
                           (char)('骫' ^ '髇'),
                           (char)('\udfe5' ^ '\udf80'),
                           (char)('\ue154' ^ '\ue130')
                        }
                     )
                  );
               case -507560466:
                  instance = new BMenuApi(var0);
                  return;
               default:
                  throw null;
            }
         case 511007882:
            throw null;
         default:
            throw null;
      }
   }

   private static BMenuApi _native_api_33() {
      switch ((3438 * 3439 & 1) != 0 ? -929898040 : -1289213931) {
         case -1289213931:
            BMenuApi var0 = _jvm_bridge_62();
            switch (var0 != null ? 191054743 : -1480211773) {
               case 191054743:
                  switch (var0.closed ? 591532552 : -1242336790) {
                     case -1242336790:
                        return var0;
                     case 591532552:
                        break;
                     default:
                        throw null;
                  }
               case -1480211773:
                  throw new IllegalStateException(
                     new String(
                        new char[]{
                           (char)(7530 ^ 7464),
                           (char)(10067 ^ 10014),
                           (char)(10517 ^ 10608),
                           (char)(26449 ^ 26431),
                           (char)('왰' ^ '옅'),
                           (char)('膚' ^ '膺'),
                           (char)(13505 ^ 13440),
                           (char)(15969 ^ 15921),
                           (char)('鑃' ^ '鐊'),
                           (char)(23645 ^ 23677),
                           (char)('퓬' ^ '풅'),
                           (char)(22982 ^ 22965),
                           (char)(13150 ^ 13182),
                           (char)('ꢴ' ^ '\ua8da'),
                           (char)('\ue35c' ^ '\ue333'),
                           (char)('阨' ^ '陜'),
                           (char)('\uee8f' ^ '\ueeaf'),
                           (char)('\udd73' ^ '\udd16'),
                           (char)('\udab7' ^ '\udad9'),
                           (char)('雋' ^ '險'),
                           (char)('霮' ^ '靌'),
                           (char)('\ue137' ^ '\ue15b'),
                           (char)('ퟩ' ^ '힌'),
                           (char)(15546 ^ 15582)
                        }
                     )
                  );
               default:
                  throw null;
            }
         case -929898040:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_34(Plugin var0) {
      switch ((8421 * 8422 & 1) != 0 ? 588958691 : -1063079969) {
         case -1063079969:
            _jvm_bridge_63();
            BMenuApi var1 = _jvm_bridge_64();
            switch (var1 == null ? 2014539041 : 525031883) {
               case 525031883:
                  switch (var1.host != var0 ? 39197757 : 1659152942) {
                     case 39197757:
                        throw new IllegalArgumentException(
                           new String(
                              new char[]{
                                 (char)(8985 ^ 9046),
                                 (char)('鮴' ^ '鯚'),
                                 (char)(24070 ^ 24170),
                                 (char)(32299 ^ 32338),
                                 (char)('샙' ^ '샹'),
                                 (char)(24141 ^ 24079),
                                 (char)(5005 ^ 5056),
                                 (char)('줻' ^ '쥞'),
                                 (char)('螎' ^ '蟠'),
                                 (char)('菭' ^ '莘'),
                                 (char)(30441 ^ 30409),
                                 (char)('벥' ^ '볈'),
                                 (char)('虮' ^ '蘏'),
                                 (char)(31244 ^ 31349),
                                 (char)(13481 ^ 13449),
                                 (char)('왅' ^ '옰'),
                                 (char)(23682 ^ 23788),
                                 (char)('\udae2' ^ '\uda8b'),
                                 (char)('鍎' ^ '錠'),
                                 (char)('葮' ^ '萝'),
                                 (char)(13970 ^ 14054),
                                 (char)('荫' ^ '茊'),
                                 (char)('낳' ^ '냟'),
                                 (char)(28203 ^ 28231),
                                 (char)(25923 ^ 25955),
                                 (char)(18395 ^ 18354),
                                 (char)('鳠' ^ '鲔'),
                                 (char)(10680 ^ 10699),
                                 (char)('韇' ^ '韧'),
                                 (char)(16940 ^ 17005),
                                 (char)(11343 ^ 11295),
                                 (char)('쑢' ^ '쐫')
                              }
                           )
                        );
                     case 1659152942:
                        var1.stopping = ((100179850 ^ 100179851) != 0);
                        Iterator var2 = new ArrayList<>(var1.active.values()).iterator();

                        while (true) {
                           switch (var2.hasNext() ? 665269465 : 1417200332) {
                              case 665269465:
                                 InventorySession var3 = (InventorySession)var2.next();
                                 _jvm_bridge_65(var3);
                                 switch (-1753786426) {
                                    case -1753786426:
                                       continue;
                                    default:
                                       throw null;
                                 }
                              case 1417200332:
                                 var1.active.clear();
                                 HandlerList.unregisterAll(var1);
                                 var1.closed = ((1592863261 ^ 1592863260) != 0);
                                 instance = null;
                                 return;
                              default:
                                 throw null;
                           }
                        }
                     default:
                        throw null;
                  }
               case 2014539041:
                  return;
               default:
                  throw null;
            }
         case 588958691:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_api_35() {
      switch ((4015 * 4016 & 1) != 0 ? -1516408020 : -1151657212) {
         case -1516408020:
            throw null;
         case -1151657212:
            switch (!Bukkit.isPrimaryThread() ? 2034385825 : 1508260486) {
               case 1508260486:
                  return;
               case 2034385825:
                  throw new IllegalStateException(
                     new String(
                        new char[]{
                           (char)(30875 ^ 30930),
                           (char)(25347 ^ 25453),
                           (char)('鲆' ^ '鳰'),
                           (char)('\ue7f1' ^ '\ue794'),
                           (char)(26477 ^ 26371),
                           (char)('꤇' ^ 'ꥳ'),
                           (char)(30080 ^ 30191),
                           (char)(9162 ^ 9144),
                           (char)('꯶' ^ 'ꮏ'),
                           (char)('빉' ^ '빩'),
                           (char)('\ue443' ^ '\ue42c'),
                           (char)(13699 ^ 13811),
                           (char)('\udb94' ^ '\udbf1'),
                           (char)(11385 ^ 11275),
                           (char)(23060 ^ 23157),
                           (char)('韭' ^ '鞙'),
                           (char)('酛' ^ '鄲'),
                           (char)(17891 ^ 17804),
                           (char)('렙' ^ '롷'),
                           (char)(28881 ^ 28834),
                           (char)(16725 ^ 16757),
                           (char)('반' ^ '뱪'),
                           (char)('퀲' ^ '큗'),
                           (char)('꾤' ^ '꿕'),
                           (char)('\ueaf5' ^ '\uea80'),
                           (char)('ꭽ' ^ 'ꬔ'),
                           (char)('젣' ^ '졑'),
                           (char)(13563 ^ 13470),
                           (char)('\udf44' ^ '\udf64'),
                           (char)(8302 ^ 8218),
                           (char)(5244 ^ 5140),
                           (char)('쫯' ^ '쪊'),
                           (char)('캼' ^ '캜'),
                           (char)(13122 ^ 13105),
                           (char)(16767 ^ 16666),
                           (char)('\udb47' ^ '\udb35'),
                           (char)(29025 ^ 28951),
                           (char)(28610 ^ 28583),
                           (char)(12233 ^ 12219),
                           (char)(6011 ^ 5979),
                           (char)(13000 ^ 12988),
                           (char)(12135 ^ 12047),
                           (char)(29129 ^ 29115),
                           (char)(7811 ^ 7910),
                           (char)('쟳' ^ '잒'),
                           (char)('蹒' ^ '踶')
                        }
                     )
                  );
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private void _native_api_36(Plugin var1) {
      switch ((6497 * 6498 & 1) != 0 ? -527696252 : -1201444459) {
         case -1201444459:
            _jvm_bridge_66();
            Objects.requireNonNull(
               var1, new String(new char[]{(char)(5309 ^ 5330), (char)(29889 ^ 29878), (char)(24767 ^ 24785), (char)(13635 ^ 13606), (char)(25202 ^ 25088)})
            );
            switch (!this.closed ? -378179568 : 499484377) {
               case -378179568:
                  switch (this.stopping ? -1721338087 : 1669406907) {
                     case -1721338087:
                        break;
                     case 1669406907:
                        switch (this.closingOwners.contains(var1) ? 453124235 : -1088071215) {
                           case -1088071215:
                              switch (!var1.isEnabled() ? -732136754 : -1900915181) {
                                 case -1900915181:
                                    return;
                                 case -732136754:
                                    String var3 = var1.getName();
                                    throw new IllegalStateException(_str_5226fb(0, 2021224579) + var3);
                                 default:
                                    throw null;
                              }
                           case 453124235:
                              String var2 = var1.getName();
                              throw new IllegalStateException(
                                 new String(
                                       new char[]{
                                          (char)('톪' ^ '퇧'),
                                          (char)(25762 ^ 25799),
                                          (char)('蠬' ^ '衂'),
                                          (char)(12887 ^ 12834),
                                          (char)(31507 ^ 31539),
                                          (char)('耼' ^ '聓'),
                                          (char)('튬' ^ '틛'),
                                          (char)('겆' ^ '골'),
                                          (char)('赮' ^ '贋'),
                                          (char)(12680 ^ 12794),
                                          (char)('벳' ^ '벓'),
                                          (char)(32475 ^ 32434),
                                          (char)('魙' ^ '鬪'),
                                          (char)(9815 ^ 9847),
                                          (char)('빈' ^ '븫'),
                                          (char)(30354 ^ 30462),
                                          (char)(11056 ^ 11103),
                                          (char)(16350 ^ 16301),
                                          (char)(15511 ^ 15614),
                                          (char)(27512 ^ 27414),
                                          (char)(5873 ^ 5782),
                                          (char)(5629 ^ 5575),
                                          (char)('黩' ^ '黉')
                                       }
                                    )
                                    + var2
                              );
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case 499484377:
                  throw new IllegalStateException(
                     new String(
                        new char[]{
                           (char)('\ue15f' ^ '\ue11d'),
                           (char)('빫' ^ '븦'),
                           (char)(21896 ^ 21997),
                           (char)(8941 ^ 8835),
                           (char)(29214 ^ 29291),
                           (char)(4445 ^ 4477),
                           (char)(8754 ^ 8819),
                           (char)('ꉐ' ^ 'ꈀ'),
                           (char)(19257 ^ 19312),
                           (char)(31811 ^ 31843),
                           (char)(18449 ^ 18552),
                           (char)('\udf10' ^ '\udf63'),
                           (char)(12037 ^ 12069),
                           (char)('뱴' ^ '밗'),
                           (char)('걟' ^ '갳'),
                           (char)('퀎' ^ '큡'),
                           (char)(17701 ^ 17750),
                           (char)('鬝' ^ '魸'),
                           (char)('칤' ^ '츀')
                        }
                     )
                  );
               default:
                  throw null;
            }
         case -527696252:
            throw null;
         default:
            throw null;
      }
   }

   private InventorySession _native_api_37(Plugin var1, InventoryHolder var2, int var3) {
      switch ((4049 * 4050 & 1) != 0 ? -1769335108 : -1204280268) {
         case -1769335108:
            throw null;
         case -1204280268:
            _jvm_bridge_67(this, var1);
            return new InventorySession(this, var1, Bukkit.createInventory(var2, var3));
         default:
            throw null;
      }
   }

   private InventorySession _native_api_38(Plugin var1, InventoryHolder var2, int var3, String var4) {
      switch ((6471 * 6472 & 1) != 0 ? 379663313 : -111414165) {
         case -111414165:
            _jvm_bridge_68(this, var1);
            return new InventorySession(
               this,
               var1,
               Bukkit.createInventory(
                  var2,
                  var3,
                  Objects.requireNonNull(
                     var4, new String(new char[]{(char)(4204 ^ 4120), (char)(23546 ^ 23443), (char)('鑎' ^ '鐺'), (char)(15167 ^ 15187), (char)(31192 ^ 31165)})
                  )
               )
            );
         case 379663313:
            throw null;
         default:
            throw null;
      }
   }

   private InventorySession _native_api_39(Plugin var1, InventoryHolder var2, int var3, Component var4) {
      switch ((5784 * 5785 & 1) != 0 ? 1266875801 : -280095622) {
         case -280095622:
            _jvm_bridge_69(this, var1);
            return new InventorySession(
               this,
               var1,
               Bukkit.createInventory(
                  var2,
                  var3,
                  Objects.requireNonNull(
                     var4,
                     new String(
                        new char[]{(char)(32740 ^ 32656), (char)(10141 ^ 10228), (char)('\ue8ae' ^ '\ue8da'), (char)('ퟳ' ^ '힟'), (char)('\ue544' ^ '\ue521')}
                     )
                  )
               )
            );
         case 1266875801:
            throw null;
         default:
            throw null;
      }
   }

   private InventorySession _native_api_40(Plugin var1, InventoryHolder var2, InventoryType var3, String var4) {
      switch ((9781 * 9782 & 1) != 0 ? 1790324134 : -817998661) {
         case -817998661:
            _jvm_bridge_70(this, var1);
            return new InventorySession(
               this,
               var1,
               Bukkit.createInventory(
                  var2,
                  var3,
                  Objects.requireNonNull(
                     var4,
                     new String(
                        new char[]{(char)('\ue18c' ^ '\ue1f8'), (char)('\ue940' ^ '\ue929'), (char)(26461 ^ 26409), (char)('팖' ^ '퍺'), (char)('쬷' ^ '쭒')}
                     )
                  )
               )
            );
         case 1790324134:
            throw null;
         default:
            throw null;
      }
   }

   private InventorySession _native_api_41(Plugin var1, InventoryHolder var2, InventoryType var3, Component var4) {
      switch ((5379 * 5380 & 1) != 0 ? -459363820 : -1924644056) {
         case -1924644056:
            _jvm_bridge_71(this, var1);
            return new InventorySession(
               this,
               var1,
               Bukkit.createInventory(
                  var2,
                  var3,
                  Objects.requireNonNull(
                     var4, new String(new char[]{(char)('ꏙ' ^ 'ꎭ'), (char)(27563 ^ 27586), (char)('눴' ^ '뉀'), (char)('胣' ^ '肏'), (char)('ퟢ' ^ '힇')})
                  )
               )
            );
         case -459363820:
            throw null;
         default:
            throw null;
      }
   }

   private InventorySession _native_api_42(Plugin var1, InventoryHolder var2, InventoryType var3) {
      switch ((2718 * 2719 & 1) != 0 ? 299574963 : -1875278429) {
         case -1875278429:
            _jvm_bridge_72(this, var1);
            return new InventorySession(this, var1, Bukkit.createInventory(var2, var3));
         case 299574963:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_43(Inventory var1) {
      switch ((8945 * 8946 & 1) != 0 ? -685547671 : 1951827809) {
         case -685547671:
            throw null;
         case 1951827809:
            _jvm_bridge_73();
            return this.active.containsKey(var1);
         default:
            throw null;
      }
   }

   private InventorySession _native_api_44(Inventory var1) {
      switch ((3133 * 3134 & 1) != 0 ? 1042242810 : 1350051508) {
         case 1042242810:
            throw null;
         case 1350051508:
            _jvm_bridge_74();
            return this.active.get(var1);
         default:
            throw null;
      }
   }

   private int _native_api_45() {
      switch ((5705 * 5706 & 1) != 0 ? -257832045 : -1248795543) {
         case -1248795543:
            _jvm_bridge_75();
            return this.active.size();
         case -257832045:
            throw null;
         default:
            throw null;
      }
   }

   private int _native_api_46() {
      switch ((9559 * 9560 & 1) != 0 ? -721172102 : -410826347) {
         case -721172102:
            throw null;
         case -410826347:
            _jvm_bridge_76();
            return this.active.values().stream().mapToInt(_jvm_bridge_77()).sum();
         default:
            throw null;
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private InventoryView _native_api_47(InventorySession var1, Player var2) {
      if ((5182 * 5183 & 1) != 0) {
         throw null;
      } else {
         _jvm_bridge_78(this, var1.owner);
         if (var1.closing) {
            throw new IllegalStateException(_str_5226fb(1, -430957381));
         } else if (!var2.isOnline()) {
            throw new IllegalStateException(_str_5226fb(2, 1142368361));
         } else {
            InventorySession var3 = this.active.get(var1.inventory);
            if (var3 != null && var3 != var1) {
               throw new IllegalStateException(_str_5226fb(3, -1562400112));
            } else {
               this.active.put(var1.inventory, var1);
               var1.opening += (51849061 ^ -51849060) + ((51849061 & -51849060) << 1);
               long var4 = var1.generation;
               InventoryView var6 = null;
               boolean var12 = false /* VF: Semaphore variable */;

               try {
                  var12 = true;
                  var6 = var2.openInventory(var1.inventory);
                  var12 = false;
               } finally {
                  if (var12) {
                     var1.opening -= (227293197 ^ -227293196) + ((227293197 & -227293196) << 1);
                     int var7 = this.active.get(var1.inventory) == var1
                           && !this.closed
                           && !this.stopping
                           && var1.owner.isEnabled()
                           && var2.isOnline()
                           && var4 == var1.generation
                        ? -259764220 + 259764221
                        : (114155226 ^ -114155226) + ((114155226 & -114155226) << 1);
                     InventoryView var10 = var2.getOpenInventory();
                     if (var10.getTopInventory() == var1.inventory) {
                        if (var7 != 0) {
                           var1.viewers.add(var10);
                        } else {
                           var2.closeInventory();
                        }
                     }

                     if (var6 != null && (var7 == 0 || var2.getOpenInventory() != var6)) {
                        var1.viewers.remove(var6);
                     }

                     _jvm_bridge_80(this, var1);
                  }
               }

               var1.opening -= (150629650 ^ -150629649) + ((150629650 & -150629649) << 1);
               int var14 = this.active.get(var1.inventory) == var1
                     && !this.closed
                     && !this.stopping
                     && var1.owner.isEnabled()
                     && var2.isOnline()
                     && var4 == var1.generation
                  ? (166206646 ^ -166206645) + ((166206646 & -166206645) << 1)
                  : 1306881799 ^ 1306881799;
               InventoryView var8 = var2.getOpenInventory();
               if (var8.getTopInventory() == var1.inventory) {
                  if (var14 != 0) {
                     var1.viewers.add(var8);
                  } else {
                     var2.closeInventory();
                  }
               }

               if (var6 != null && (var14 == 0 || var2.getOpenInventory() != var6)) {
                  var1.viewers.remove(var6);
               }

               _jvm_bridge_79(this, var1);
               return var14 != 0 ? var6 : null;
            }
         }
      }
   }

   private void _native_api_48(InventorySession var1) {
      switch ((3246 * 3247 & 1) != 0 ? 960765920 : 68656211) {
         case 68656211:
            switch (var1.opening == 0 ? 1257665763 : -737311024) {
               case 1257665763:
                  switch (var1.viewers.isEmpty() ? 1429641459 : -224642951) {
                     case -224642951:
                        break;
                     case 1429641459:
                        this.active.remove(var1.inventory, var1);
                        break;
                     default:
                        throw null;
                  }
               case -737311024:
                  return;
               default:
                  throw null;
            }
         case 960765920:
            throw null;
         default:
            throw null;
      }
   }

   private <T> void _native_api_49(InventorySession var1, Consumer<T> var2, T var3) {
      if ((8880 * 8881 & 1) != 0) {
         throw null;
      } else if (var2 != null) {
         try {
            var2.accept(var3);
         } catch (Exception var5) {
            var1.owner
               .getLogger()
               .log(
                  Level.SEVERE,
                  new String(
                     new char[]{
                        (char)('륒' ^ '뤐'),
                        (char)(9988 ^ 10057),
                        (char)('\ue9f7' ^ '\ue992'),
                        (char)(19783 ^ 19753),
                        (char)(16319 ^ 16330),
                        (char)('퐓' ^ '퐳'),
                        (char)('쪱' ^ '쫘'),
                        (char)('貗' ^ '賹'),
                        (char)('ꌈ' ^ 'ꍾ'),
                        (char)(14345 ^ 14444),
                        (char)('鬍' ^ '魣'),
                        (char)(11897 ^ 11789),
                        (char)('텪' ^ '턅'),
                        (char)(31838 ^ 31788),
                        (char)('쪬' ^ '쫕'),
                        (char)('軥' ^ '軅'),
                        (char)('鉚' ^ '鈹'),
                        (char)(4835 ^ 4738),
                        (char)(23605 ^ 23641),
                        (char)('蹛' ^ '踷'),
                        (char)('脟' ^ '腽'),
                        (char)(18367 ^ 18398),
                        (char)('頃' ^ '顠'),
                        (char)(31962 ^ 31921),
                        (char)(8039 ^ 8007),
                        (char)('裡' ^ '袇'),
                        (char)('\udaa3' ^ '\udac2'),
                        (char)(31818 ^ 31779),
                        (char)(11525 ^ 11625),
                        (char)('膦' ^ '臃'),
                        (char)('\ue17d' ^ '\ue119')
                     }
                  ),
                  (Throwable)var5
               );
         }
      }
   }

   private void _native_api_50(InventoryClickEvent var1) {
      switch ((8460 * 8461 & 1) != 0 ? -1398057618 : -204239270) {
         case -1398057618:
            throw null;
         case -204239270:
            InventorySession var2 = this.active.get(var1.getView().getTopInventory());
            switch (var2 != null ? 233747369 : -1090725126) {
               case 233747369:
                  switch (var2.viewers.contains(var1.getView()) ? 467919919 : -2074351466) {
                     case -2074351466:
                        break;
                     case 467919919:
                        _jvm_bridge_81(this, var2, var2.click, var1);
                        break;
                     default:
                        throw null;
                  }
               case -1090725126:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private void _native_api_51(InventoryDragEvent var1) {
      switch ((7060 * 7061 & 1) != 0 ? 573506743 : -1486276945) {
         case -1486276945:
            InventorySession var2 = this.active.get(var1.getView().getTopInventory());
            switch (var2 != null ? 1182061333 : 346589100) {
               case 1182061333:
                  switch (var2.viewers.contains(var1.getView()) ? -1564613450 : -664058856) {
                     case -1564613450:
                        _jvm_bridge_82(this, var2, var2.drag, var1);
                     case -664058856:
                        break;
                     default:
                        throw null;
                  }
               case 346589100:
                  return;
               default:
                  throw null;
            }
         case 573506743:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_52(InventoryOpenEvent var1) {
      if ((631 * 632 & 1) != 0) {
         throw null;
      } else {
         InventorySession var2 = this.active.get(var1.getInventory());
         if (var2 != null) {
            var2.viewers.add(var1.getView());
            var2.pendingOpens.add(var1.getView());

            try {
               _jvm_bridge_83(this, var2, var2.open, var1);
            } finally {
               var2.pendingOpens.remove(var1.getView());
            }
         }
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void _native_api_53(InventoryCloseEvent var1) {
      if ((3344 * 3345 & 1) != 0) {
         throw null;
      } else {
         InventorySession var2 = this.active.get(var1.getInventory());
         if (var2 != null) {
            if (var2.viewers.remove(var1.getView())) {
               boolean var5 = false /* VF: Semaphore variable */;

               try {
                  var5 = true;
                  _jvm_bridge_84(this, var2, var2.close, var1);
                  var5 = false;
               } finally {
                  if (var5) {
                     _jvm_bridge_86(this, var2);
                  }
               }

               _jvm_bridge_85(this, var2);
            }
         }
      }
   }

   private void _native_api_54(PluginDisableEvent var1) {
      switch ((4615 * 4616 & 1) != 0 ? 431230886 : 616868953) {
         case 431230886:
            throw null;
         case 616868953:
            _jvm_bridge_87(this, var1.getPlugin());
            return;
         default:
            throw null;
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void _native_api_55(InventorySession var1) {
      if ((4791 * 4792 & 1) != 0) {
         throw null;
      } else {
         _jvm_bridge_88();
         if (!var1.closing) {
            var1.closing = (((210282217 ^ -210282216) + ((210282217 & -210282216) << 1)) != 0);
            var1.generation++;
            boolean var6 = false /* VF: Semaphore variable */;

            try {
               var6 = true;

               for (InventoryView var3 : new ArrayList<>(var1.pendingOpens)) {
                  if (var3.getPlayer().getOpenInventory() != var3 && var1.pendingOpens.remove(var3) && var1.viewers.remove(var3)) {
                     _jvm_bridge_89(this, var1, var1.close, new InventoryCloseEvent(var3));
                  }
               }

               for (HumanEntity var9 : new ArrayList(var1.inventory.getViewers())) {
                  if (var9.getOpenInventory().getTopInventory() == var1.inventory) {
                     var9.closeInventory();
                  }
               }

               var6 = false;
            } finally {
               if (var6) {
                  var1.closing = ((-105720902 + 105720902) != 0);
                  _jvm_bridge_91(this, var1);
               }
            }

            var1.closing = (((164202979 ^ -164202979) + ((164202979 & -164202979) << 1)) != 0);
            _jvm_bridge_90(this, var1);
         }
      }
   }

   private void _native_api_56(Plugin var1) {
      if ((8993 * 8994 & 1) != 0) {
         throw null;
      } else {
         _jvm_bridge_92();
         if (this.closingOwners.add(var1)) {
            try {
               for (InventorySession var3 : new ArrayList<>(this.active.values())) {
                  if (var3.owner == var1) {
                     try {
                        _jvm_bridge_93(var3);
                     } finally {
                        this.active.remove(var3.inventory, var3);
                        var3.viewers.clear();
                     }
                  }
               }
            } finally {
               this.closingOwners.remove(var1);
            }
         }
      }
   }

   private static int _native_api_57(InventorySession var0) {
      switch ((7 * 8 & 1) != 0 ? 686599436 : 487283935) {
         case 487283935:
            return var0.viewers.size();
         case 686599436:
            throw null;
         default:
            throw null;
      }
   }

   private static ToIntFunction _jvm_bridge_58() {
      return var0 -> _native_api_57(var0);
   }

   private static void _native_clinit_59() {
      _c_ff8546 = new String[10];
      _b_796b92 = new byte[10][];
      _str_chunk_0();
      _sec_a81acc();
   }

   private static void _jvm_bridge_60() {
      requireMainThread();
   }

   private static BMenuApi _jvm_bridge_61() {
      return _f_40e0eb();
   }

   private static BMenuApi _jvm_bridge_62() {
      return _f_5c4774();
   }

   private static void _jvm_bridge_63() {
      requireMainThread();
   }

   private static BMenuApi _jvm_bridge_64() {
      return _f_a30f43();
   }

   private static void _jvm_bridge_65(InventorySession var0) {
      var0.closeAll();
   }

   private static void _jvm_bridge_66() {
      requireMainThread();
   }

   private static void _jvm_bridge_67(BMenuApi var0, Plugin var1) {
      var0.checkOwner(var1);
   }

   private static void _jvm_bridge_68(BMenuApi var0, Plugin var1) {
      var0.checkOwner(var1);
   }

   private static void _jvm_bridge_69(BMenuApi var0, Plugin var1) {
      var0.checkOwner(var1);
   }

   private static void _jvm_bridge_70(BMenuApi var0, Plugin var1) {
      var0.checkOwner(var1);
   }

   private static void _jvm_bridge_71(BMenuApi var0, Plugin var1) {
      var0.checkOwner(var1);
   }

   private static void _jvm_bridge_72(BMenuApi var0, Plugin var1) {
      var0.checkOwner(var1);
   }

   private static void _jvm_bridge_73() {
      requireMainThread();
   }

   private static void _jvm_bridge_74() {
      requireMainThread();
   }

   private static void _jvm_bridge_75() {
      requireMainThread();
   }

   private static void _jvm_bridge_76() {
      requireMainThread();
   }

   private static ToIntFunction _jvm_bridge_77() {
      return _lambda_bridge_27();
   }

   private static void _jvm_bridge_78(BMenuApi var0, Plugin var1) {
      var0.checkOwner(var1);
   }

   private static void _jvm_bridge_79(BMenuApi var0, InventorySession var1) {
      var0.discardIfUnused(var1);
   }

   private static void _jvm_bridge_80(BMenuApi var0, InventorySession var1) {
      var0.discardIfUnused(var1);
   }

   private static void _jvm_bridge_81(BMenuApi var0, InventorySession var1, Consumer var2, Object var3) {
      var0.dispatch(var1, var2, var3);
   }

   private static void _jvm_bridge_82(BMenuApi var0, InventorySession var1, Consumer var2, Object var3) {
      var0.dispatch(var1, var2, var3);
   }

   private static void _jvm_bridge_83(BMenuApi var0, InventorySession var1, Consumer var2, Object var3) {
      var0.dispatch(var1, var2, var3);
   }

   private static void _jvm_bridge_84(BMenuApi var0, InventorySession var1, Consumer var2, Object var3) {
      var0.dispatch(var1, var2, var3);
   }

   private static void _jvm_bridge_85(BMenuApi var0, InventorySession var1) {
      var0.discardIfUnused(var1);
   }

   private static void _jvm_bridge_86(BMenuApi var0, InventorySession var1) {
      var0.discardIfUnused(var1);
   }

   private static void _jvm_bridge_87(BMenuApi var0, Plugin var1) {
      var0.closeOwner(var1);
   }

   private static void _jvm_bridge_88() {
      requireMainThread();
   }

   private static void _jvm_bridge_89(BMenuApi var0, InventorySession var1, Consumer var2, Object var3) {
      var0.dispatch(var1, var2, var3);
   }

   private static void _jvm_bridge_90(BMenuApi var0, InventorySession var1) {
      var0.discardIfUnused(var1);
   }

   private static void _jvm_bridge_91(BMenuApi var0, InventorySession var1) {
      var0.discardIfUnused(var1);
   }

   private static void _jvm_bridge_92() {
      requireMainThread();
   }

   private static void _jvm_bridge_93(InventorySession var0) {
      var0.closeAll();
   }
}
