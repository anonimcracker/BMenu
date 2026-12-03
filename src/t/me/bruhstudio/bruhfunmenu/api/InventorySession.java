package t.me.bruhstudio.bruhfunmenu.api;

import dev.by1337.core.BCore;
import dev.by1337.core.bridge.inventory.InventoryUtil;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Objects;
import java.util.Set;
import java.util.function.Consumer;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.event.inventory.InventoryOpenEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.InventoryView;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;

public final class InventorySession implements InventoryHolder {
   final BMenuApi api;
   final Plugin owner;
   final Inventory inventory;
   final Set<InventoryView> viewers = Collections.newSetFromMap(new IdentityHashMap<>());
   final Set<InventoryView> pendingOpens = Collections.newSetFromMap(new IdentityHashMap<>());
   int opening;
   long generation;
   boolean closing;
   Consumer<InventoryClickEvent> click;
   Consumer<InventoryDragEvent> drag;
   Consumer<InventoryCloseEvent> close;
   Consumer<InventoryOpenEvent> open;
   private static String[] _c_714c8c;
   private static byte[][] _b_8bc604;

   InventorySession(BMenuApi var1, Plugin var2, Inventory var3) {
      this.api = var1;
      this.owner = var2;
      this.inventory = var3;
   }

   public Plugin owner() {
      return this._native_api_20();
   }

   public Inventory inventory() {
      return this._native_api_21();
   }

   public Inventory getInventory() {
      return this._native_api_22();
   }

   public InventoryView open(Player var1) {
      return this._native_api_23(var1);
   }

   public InventorySession onClick(Consumer<InventoryClickEvent> var1) {
      return this._native_api_24(var1);
   }

   public InventorySession onDrag(Consumer<InventoryDragEvent> var1) {
      return this._native_api_25(var1);
   }

   public InventorySession onClose(Consumer<InventoryCloseEvent> var1) {
      return this._native_api_26(var1);
   }

   public InventorySession onOpen(Consumer<InventoryOpenEvent> var1) {
      return this._native_api_27(var1);
   }

   public void setItem(int var1, ItemStack var2) {
      this._native_api_28(var1, var2);
   }

   public void setContents(ItemStack[] var1) {
      this._native_api_29(var1);
   }

   public void clear() {
      this._native_api_30();
   }

   public void closeAll() {
      this._native_api_31();
   }

   public void setTitle(Component var1) {
      this._native_api_32(var1);
   }

   public void setTitle(String var1) {
      this._native_api_33(var1);
   }

   private static void _sec_ebb3c5() {
   }

   static {
      _native_clinit_34();
   }

   private static String _str_a14764(int var0, int var1) {
      String var2 = _c_714c8c[var0];
      switch (var2 != null ? -249930883 : -591017488) {
         case -591017488:
            byte[] var3 = _b_8bc604[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -65,
               -65,
               -102,
               56,
               -100,
               93,
               -78,
               17,
               -54,
               126,
               11,
               61,
               -82,
               27,
               31,
               -77,
               89,
               -98,
               70,
               95,
               -89,
               -98,
               -36,
               125,
               -58,
               -86,
               101,
               88,
               49,
               122,
               -34,
               33
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 1008417632 : -574285528) {
                  case -574285528:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_714c8c[var0] = var7;
                     return var7;
                  case 1008417632:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (1024018784) {
                        case 1024018784:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case -249930883:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_8bc604[0] = new byte[]{109, -113, -86, 110, 13, 120, -119, 75, 87, 21, 54, 106, 38, 58};
      _b_8bc604[1] = new byte[]{106, 59, -113, -4, 81, -35, -13, -43, 31, -17, 15, -9, 103, -105, 10, 103, -62, 29, 70, -101, 112, 14, -49, -75};
      _b_8bc604[2] = new byte[]{-71, 78, -47, 66, -39, -66, -17, 105, -111};
      _b_8bc604[3] = new byte[]{-28, 41, 14, -76, -120, -58, 37};
      _b_8bc604[4] = new byte[]{110, 100, 114, 18, 89};
      _b_8bc604[5] = new byte[]{99, 117, -83, 116, 64, -106};
   }

   private Plugin _native_api_20() {
      switch ((2648 * 2649 & 1) != 0 ? 135412822 : -514205072) {
         case -514205072:
            return this.owner;
         case 135412822:
            throw null;
         default:
            throw null;
      }
   }

   private Inventory _native_api_21() {
      switch ((4132 * 4133 & 1) != 0 ? 1897831868 : -1167186646) {
         case -1167186646:
            return this.inventory;
         case 1897831868:
            throw null;
         default:
            throw null;
      }
   }

   private Inventory _native_api_22() {
      switch ((3418 * 3419 & 1) != 0 ? -1165475693 : -1565562290) {
         case -1565562290:
            return this.inventory;
         case -1165475693:
            throw null;
         default:
            throw null;
      }
   }

   private InventoryView _native_api_23(Player var1) {
      switch ((6446 * 6447 & 1) != 0 ? 818110435 : -1553108872) {
         case -1553108872:
            return _jvm_bridge_35(
               this.api,
               this,
               Objects.requireNonNull(
                  var1,
                  new String(new char[]{(char)('띴' ^ '뜄'), (char)('훂' ^ '횮'), (char)('ꗒ' ^ 'ꖳ'), (char)(11710 ^ 11719), (char)('ꓔ' ^ '꒱'), (char)('ꖨ' ^ 'ꗚ')})
               )
            );
         case 818110435:
            throw null;
         default:
            throw null;
      }
   }

   private InventorySession _native_api_24(Consumer<InventoryClickEvent> var1) {
      switch ((1330 * 1331 & 1) != 0 ? -1532199729 : 866916499) {
         case -1532199729:
            throw null;
         case 866916499:
            _jvm_bridge_36();
            this.click = var1;
            return this;
         default:
            throw null;
      }
   }

   private InventorySession _native_api_25(Consumer<InventoryDragEvent> var1) {
      switch ((6964 * 6965 & 1) != 0 ? -1162116370 : 1111593685) {
         case -1162116370:
            throw null;
         case 1111593685:
            _jvm_bridge_37();
            this.drag = var1;
            return this;
         default:
            throw null;
      }
   }

   private InventorySession _native_api_26(Consumer<InventoryCloseEvent> var1) {
      switch ((6611 * 6612 & 1) != 0 ? -407708241 : 1064055640) {
         case -407708241:
            throw null;
         case 1064055640:
            _jvm_bridge_38();
            this.close = var1;
            return this;
         default:
            throw null;
      }
   }

   private InventorySession _native_api_27(Consumer<InventoryOpenEvent> var1) {
      switch ((6687 * 6688 & 1) != 0 ? 1522215109 : 39659153) {
         case 39659153:
            _jvm_bridge_39();
            this.open = var1;
            return this;
         case 1522215109:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_28(int var1, ItemStack var2) {
      switch ((6954 * 6955 & 1) != 0 ? -2071853672 : -1603978829) {
         case -2071853672:
            throw null;
         case -1603978829:
            _jvm_bridge_40();
            switch (var1 >= 0 ? -1828348965 : -308719015) {
               case -1828348965:
                  switch (var1 >= this.inventory.getSize() ? 657469650 : 1749257162) {
                     case 657469650:
                        break;
                     case 1749257162:
                        switch (!Objects.equals(this.inventory.getItem(var1), var2) ? -1998126013 : 1604084563) {
                           case -1998126013:
                              this.inventory.setItem(var1, var2);
                           case 1604084563:
                              return;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case -308719015:
                  throw new IndexOutOfBoundsException(var1);
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private void _native_api_29(ItemStack[] var1) {
      switch ((4505 * 4506 & 1) != 0 ? 2089582114 : -804036972) {
         case -804036972:
            _jvm_bridge_41();
            Objects.requireNonNull(
               var1,
               new String(
                  new char[]{
                     (char)('좜' ^ '죿'),
                     (char)('\uea2a' ^ '\uea45'),
                     (char)(9454 ^ 9344),
                     (char)('귶' ^ '궂'),
                     (char)(5854 ^ 5819),
                     (char)(22348 ^ 22306),
                     (char)(30467 ^ 30583),
                     (char)('섢' ^ '셑')
                  }
               )
            );
            switch (var1.length > this.inventory.getSize() ? 773362424 : 1476074739) {
               case 773362424:
                  throw new IllegalArgumentException(
                     new String(
                        new char[]{
                           (char)(21891 ^ 21975),
                           (char)('\uecf4' ^ '\uec9b'),
                           (char)('迵' ^ '辚'),
                           (char)(28067 ^ 28035),
                           (char)(21165 ^ 21184),
                           (char)('飖' ^ '颷'),
                           (char)(17283 ^ 17389),
                           (char)('\ud953' ^ '\ud92a'),
                           (char)(10975 ^ 11007),
                           (char)(32706 ^ 32683),
                           (char)(28689 ^ 28773),
                           (char)(7302 ^ 7395),
                           (char)(19949 ^ 19840),
                           (char)('辬' ^ '迟')
                        }
                     )
                  );
               case 1476074739:
                  int var2 = (865924 ^ -865924) + ((865924 & -865924) << 1);

                  while (true) {
                     switch (var2 < this.inventory.getSize() ? 1854231754 : -1723004803) {
                        case -1723004803:
                           return;
                        case 1854231754:
                           ItemStack var10002 = switch (var2 < var1.length ? 318494207 : 2049001336) {
                              case 318494207 -> {
                                 yield var1[var2];
                                 switch (1802378737) {
                                    case 1802378737:
                                    default:
                                       throw null;
                                 }
                              }
                              case 2049001336 -> null;
                              default -> throw null;
                           };

                           _jvm_bridge_42(this, var2, var10002);
                           var2++;
                           switch (1302187436) {
                              case 1302187436:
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
         case 2089582114:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_30() {
      switch ((7603 * 7604 & 1) != 0 ? 666633141 : 319621826) {
         case 319621826:
            _jvm_bridge_43();
            this.inventory.clear();
            return;
         case 666633141:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_31() {
      switch ((5954 * 5955 & 1) != 0 ? -1632652529 : -1102724917) {
         case -1632652529:
            throw null;
         case -1102724917:
            _jvm_bridge_44(this.api, this);
            return;
         default:
            throw null;
      }
   }

   private void _native_api_32(Component var1) {
      switch ((3950 * 3951 & 1) != 0 ? 832081143 : 1182484267) {
         case 832081143:
            throw null;
         case 1182484267:
            _jvm_bridge_45();
            _jvm_bridge_46()
               .sendFakeTitle(
                  this.inventory,
                  Objects.requireNonNull(
                     var1,
                     new String(new char[]{(char)(6767 ^ 6683), (char)(28054 ^ 28159), (char)(30141 ^ 30153), (char)(24315 ^ 24215), (char)(5256 ^ 5357)})
                  )
               );
            return;
         default:
            throw null;
      }
   }

   private void _native_api_33(String var1) {
      switch ((4150 * 4151 & 1) != 0 ? 1744938919 : 957793924) {
         case 957793924:
            _jvm_bridge_48(
               this,
               _jvm_bridge_47()
                  .deserialize(
                     Objects.requireNonNull(
                        var1, new String(new char[]{(char)('왐' ^ '오'), (char)('꽐' ^ '꼹'), (char)(10231 ^ 10115), (char)(5106 ^ 5022), (char)(5368 ^ 5277)})
                     )
                  )
            );
            return;
         case 1744938919:
            throw null;
         default:
            throw null;
      }
   }

   private static void _native_clinit_34() {
      _c_714c8c = new String[6];
      _b_8bc604 = new byte[6][];
      _str_chunk_0();
      _sec_ebb3c5();
   }

   private static InventoryView _jvm_bridge_35(BMenuApi var0, InventorySession var1, Player var2) {
      return var0.open(var1, var2);
   }

   private static void _jvm_bridge_36() {
      BMenuApi.requireMainThread();
   }

   private static void _jvm_bridge_37() {
      BMenuApi.requireMainThread();
   }

   private static void _jvm_bridge_38() {
      BMenuApi.requireMainThread();
   }

   private static void _jvm_bridge_39() {
      BMenuApi.requireMainThread();
   }

   private static void _jvm_bridge_40() {
      BMenuApi.requireMainThread();
   }

   private static void _jvm_bridge_41() {
      BMenuApi.requireMainThread();
   }

   private static void _jvm_bridge_42(InventorySession var0, int var1, ItemStack var2) {
      var0.setItem(var1, var2);
   }

   private static void _jvm_bridge_43() {
      BMenuApi.requireMainThread();
   }

   private static void _jvm_bridge_44(BMenuApi var0, InventorySession var1) {
      var0.closeAll(var1);
   }

   private static void _jvm_bridge_45() {
      BMenuApi.requireMainThread();
   }

   private static InventoryUtil _jvm_bridge_46() {
      return BCore.getInventoryUtil();
   }

   private static LegacyComponentSerializer _jvm_bridge_47() {
      return LegacyComponentSerializer.legacySection();
   }

   private static void _jvm_bridge_48(InventorySession var0, Component var1) {
      var0.setTitle(var1);
   }
}
