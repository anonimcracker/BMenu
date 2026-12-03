package t.me.bruhstudio.bruhfunmenu.inventory;

import dev.by1337.core.BCore;
import dev.by1337.core.bridge.inventory.InventoryUtil;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Objects;
import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.ItemStack;
import t.me.bruhstudio.bruhfunmenu.menu.Menu;
import t.me.bruhstudio.bruhfunmenu.slot.SlotContent;
import t.me.bruhstudio.bruhfunmenu.slot.render.BukkitItemRenderer;
import t.me.bruhstudio.bruhfunmenu.slot.render.ItemRenderer;

public class BukkitInventory {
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
   private static final InventoryUtil INV_UTIL = BCore.getInventoryUtil();
   private static final ItemRenderer<Inventory> RENDERER = new BukkitItemRenderer();
   private final Inventory inventory;
   private final SlotContent[] seenItems;
   private final SlotContent[] items;
   private final boolean[] inputSlots;
   private final boolean hasInputSlots;
   private final int size;
   private final Menu menu;
   private static String[] _c_86ed2b = new String[6];
   private static byte[][] _b_f3c0c9 = new byte[6][];

   public BukkitInventory(Menu var1, int var2, Component var3, InventoryType var4) {
      this.inventory = this.createInventory(var1, var2, var3, var4);
      this.size = this.inventory.getSize();
      this.menu = var1;
      this.seenItems = new SlotContent[var2];
      this.items = new SlotContent[var2];
      this.inputSlots = new boolean[var2];

      for (int var6 : var1.config().inputSlots()) {
         if (var6 >= 0 && var6 < var2) {
            this.inputSlots[var6] = true;
         }
      }

      this.hasInputSlots = !var1.config().inputSlots().isEmpty();
   }

   private Inventory createInventory(InventoryHolder var1, int var2, Component var3, InventoryType var4) {
      return this._native_api_21(var1, var2, var3, var4);
   }

   public void show(Player var1) {
      this._native_api_22(var1);
   }

   public void onClose(Player var1) {
      this._native_api_23(var1);
   }

   public void setItem(int var1, SlotContent var2) {
      this._native_api_24(var1, var2);
   }

   public void sync(Player var1) {
      this._native_api_25(var1);
   }

   public void clear() {
      this._native_api_26();
   }

   public SlotContent[] getItems() {
      return this._native_api_27();
   }

   public void setTitle(Component var1) {
      this._native_api_28(var1);
   }

   public Inventory getInventory() {
      return this._native_api_29();
   }

   static {
      _str_chunk_0();
      _sec_c85fc0();
   }

   private static void _sec_c85fc0() {
   }

   private static InventoryUtil _f_cd422c() {
      return INV_UTIL;
   }

   private static InventoryUtil _f_d6c93c() {
      return INV_UTIL;
   }

   private static ItemRenderer _f_66eee2() {
      return RENDERER;
   }

   private static ItemRenderer _f_5ca8ce() {
      return RENDERER;
   }

   private static InventoryUtil _f_754799() {
      return INV_UTIL;
   }

   private static String _str_7b59e4(int var0, int var1) {
      String var2 = _c_86ed2b[var0];
      switch (var2 != null ? -1175318444 : -320609130) {
         case -1175318444:
            return var2;
         case -320609130:
            byte[] var3 = _b_f3c0c9[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               52,
               120,
               -55,
               -50,
               19,
               -20,
               45,
               90,
               108,
               -95,
               59,
               -64,
               118,
               -113,
               -100,
               -108,
               -54,
               116,
               -52,
               -78,
               71,
               -99,
               -55,
               -8,
               41,
               127,
               61,
               103,
               -108,
               -92,
               -128,
               -46
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -1866453197 : -1195646270) {
                  case -1866453197:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-1977595434) {
                        case -1977595434:
                           continue;
                        default:
                           throw null;
                     }
                  case -1195646270:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_86ed2b[var0] = var7;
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
      _b_f3c0c9[0] = new byte[]{-112, 87, -79, -101, -12, -42, 94, 3, -121, -43, 78, -108, -120, -79};
      _b_f3c0c9[1] = new byte[]{-79, 63, -105, 9, -114, -81, 39, -99, -23, -13, 116, 9, -17, -64, -62, 67, 1, 52, -121, 117, -64, -50, -111, 51};
      _b_f3c0c9[2] = new byte[]{-55, 44, -53, -73, -83, -86, 57, 33, -52};
      _b_f3c0c9[3] = new byte[]{-110, 65, 20, 65, -6, -40, -13};
      _b_f3c0c9[4] = new byte[]{5, -80, 105, -25, 54};
      _b_f3c0c9[5] = new byte[]{-120, -50, -74, -127, -81, 91};
   }

   private Inventory _native_api_21(InventoryHolder var1, int var2, Component var3, InventoryType var4) {
      switch ((4419 * 4420 & 1) != 0 ? 509652125 : 988609141) {
         case 509652125:
            throw null;
         case 988609141:
            return switch (var4 == InventoryType.CHEST ? 2037236800 : -1692567438) {
               case -1692567438 -> Bukkit.createInventory(var1, var4, var3);
               case 2037236800 -> {
                  yield Bukkit.createInventory(var1, var2, var3);
                  switch (-1172553531) {
                     case -1172553531:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            };
         default:
            throw null;
      }
   }

   private void _native_api_22(Player var1) {
      switch ((4089 * 4090 & 1) != 0 ? 915836433 : 1030477068) {
         case 915836433:
            throw null;
         case 1030477068:
            switch (!Objects.equals(var1.getOpenInventory().getTopInventory(), this.inventory) ? -471457896 : -261031247) {
               case -471457896:
                  var1.openInventory(this.inventory);
               case -261031247:
                  switch (!this.hasInputSlots ? 1701897132 : -821711183) {
                     case 1701897132:
                        _jvm_bridge_30().disableAutoFlush(var1);
                     case -821711183:
                        return;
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

   private void _native_api_23(Player var1) {
      switch ((2182 * 2183 & 1) != 0 ? -1226170143 : -1078446574) {
         case -1226170143:
            throw null;
         case -1078446574:
            _jvm_bridge_31().enableAutoFlush(var1);
            return;
         default:
            throw null;
      }
   }

   private void _native_api_24(int var1, SlotContent var2) {
      switch ((2422 * 2423 & 1) != 0 ? -916665160 : 1485888811) {
         case -916665160:
            throw null;
         case 1485888811:
            this.items[var1] = var2;
            return;
         default:
            throw null;
      }
   }

   private void _native_api_25(Player var1) {
      switch ((1054 * 1055 & 1) != 0 ? 986880198 : -600556766) {
         case -600556766:
            int var2 = (4515606 ^ -4515606) + ((4515606 & -4515606) << 1);
            int var3 = (167971345 ^ -167971345) + ((167971345 & -167971345) << 1);

            while (true) {
               switch (var3 < this.size ? -552405585 : 910050765) {
                  case -552405585:
                     SlotContent var4 = this.seenItems[var3];
                     SlotContent var5 = this.items[var3];

                     var2_1 = switch (var5 == null ? 1365261302 : 1708413217) {
                        case 1365261302 -> {
                           switch (this.inputSlots[var3] ? -1244765931 : -1734590808) {
                              case -1734590808:
                                 yield switch (var4 == null ? 1132024058 : -1127265791) {
                                    case 1132024058 -> {
                                       switch (this.inventory.getItem(var3) != null ? -1692961047 : -788068921) {
                                          case -1692961047:
                                             break;
                                          case -788068921:
                                          default:
                                             throw null;
                                       }
                                    }
                                    case -1127265791 -> {
                                       this.inventory.setItem(var3, null);
                                       yield (61653265 ^ -61653264) + ((61653265 & -61653264) << 1);
                                    }
                                    default -> throw null;
                                 };

                                 this.seenItems[var3] = null;
                                 switch (-372061975) {
                                    case -372061975:
                                    default:
                                       throw null;
                                 }
                              case -1244765931:
                                 switch (var4 != null ? 1644865621 : 1708759356) {
                                    case 1644865621:
                                       this.inventory.setItem(var3, null);
                                       yield -214542355 + 214542356;
                                    case 1708759356:
                                       this.seenItems[var3] = null;
                                       switch (1262408246) {
                                          case 1262408246:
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
                        case 1708413217 -> {
                           switch (var4 == var5 ? 723910558 : 81707509) {
                              case 723910558:
                                 switch (var5.isDirty() ? 1997381333 : -463701954) {
                                    case -463701954:
                                    case 1997381333:
                                       break;
                                    default:
                                       throw null;
                                 }
                              case 81707509:
                                 this.seenItems[var3] = var5;
                                 label132:
                                 switch (!var5.isDirty() ? -2070375959 : -614587690) {
                                    case -2070375959:
                                       Object var7 = var5.getPayload();
                                       switch (var7 instanceof ItemStack ? -257735239 : 112991817) {
                                          case -257735239:
                                             ItemStack var6 = (ItemStack)var7;
                                             this.inventory.setItem(var3, var6);
                                             switch (-745108925) {
                                                case -745108925:
                                                   break label132;
                                                default:
                                                   throw null;
                                             }
                                          case 112991817:
                                             break;
                                          default:
                                             throw null;
                                       }
                                    case -614587690:
                                       ItemStack var8 = _jvm_bridge_32()
                                          .render(this.inventory, var3, var5.getItemModel(), this.menu, var5.getPlaceholders(this.menu));
                                       var5.setPayload(var8);
                                       break;
                                    default:
                                       throw null;
                                 }

                                 var5.setDirty((((112717789 ^ -112717789) + ((112717789 & -112717789) << 1)) != 0));
                                 yield -770241308 ^ -770241307;
                              default:
                                 throw null;
                           }
                        }
                        default -> throw null;
                     };

                     var3++;
                     switch (-412120694) {
                        case -412120694:
                           continue;
                        default:
                           throw null;
                     }
                  case 910050765:
                     switch (var2 != 0 ? -91013398 : 1178275094) {
                        case -91013398:
                           _jvm_bridge_33().flush(this.inventory, this.menu);
                        case 1178275094:
                           return;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case 986880198:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_26() {
      switch ((9926 * 9927 & 1) != 0 ? -1310357299 : -767682466) {
         case -1310357299:
            throw null;
         case -767682466:
            Arrays.fill(this.seenItems, null);
            Arrays.fill(this.items, null);
            this.inventory.clear();
            return;
         default:
            throw null;
      }
   }

   private SlotContent[] _native_api_27() {
      switch ((5895 * 5896 & 1) != 0 ? -1769860974 : -1417035401) {
         case -1769860974:
            throw null;
         case -1417035401:
            return this.items;
         default:
            throw null;
      }
   }

   private void _native_api_28(Component var1) {
      switch ((9431 * 9432 & 1) != 0 ? 424105210 : -1632354008) {
         case -1632354008:
            _jvm_bridge_34().sendFakeTitle(this.inventory, var1);
            return;
         case 424105210:
            throw null;
         default:
            throw null;
      }
   }

   private Inventory _native_api_29() {
      switch ((4097 * 4098 & 1) != 0 ? 664016128 : -874576646) {
         case -874576646:
            return this.inventory;
         case 664016128:
            throw null;
         default:
            throw null;
      }
   }

   private static InventoryUtil _jvm_bridge_30() {
      return _f_cd422c();
   }

   private static InventoryUtil _jvm_bridge_31() {
      return _f_d6c93c();
   }

   private static ItemRenderer _jvm_bridge_32() {
      return _f_66eee2();
   }

   private static ItemRenderer _jvm_bridge_33() {
      return _f_5ca8ce();
   }

   private static InventoryUtil _jvm_bridge_34() {
      return _f_754799();
   }
}
