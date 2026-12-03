package t.me.bruhstudio.bruhfunmenu.slot.impl;

import dev.by1337.item.ItemModel;
import dev.by1337.plc.PlaceholderApplier;
import java.nio.charset.StandardCharsets;
import java.util.function.Supplier;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.Nullable;
import t.me.bruhstudio.bruhfunmenu.command.ExecuteContext;
import t.me.bruhstudio.bruhfunmenu.menu.Menu;
import t.me.bruhstudio.bruhfunmenu.placeholder.SimplePlaceholders;
import t.me.bruhstudio.bruhfunmenu.slot.SlotContent;
import t.me.bruhstudio.bruhfunmenu.slot.SlotVariant;
import t.me.bruhstudio.bruhfunmenu.slot.component.MenuClickType;
import t.me.bruhstudio.bruhfunmenu.slot.component.OnTickComponent;

public final class SlotContentImpl extends BaseSlotContent {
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
   private final SlotVariant head;
   @Nullable
   private ItemModel base;
   @Nullable
   private SlotVariant view;
   @Nullable
   private ItemModel last;
   @Nullable
   private final OnTickComponent ticker;
   private final boolean ticking;
   private int ticks;
   private int ticksCount;
   private boolean visible = true;
   private static String[] _c_2adc54;
   private static byte[][] _b_4fa075;

   public SlotContentImpl(SimplePlaceholders var1, SlotVariant var2) {
      this(var1, var2, null);
   }

   public SlotContentImpl(SimplePlaceholders var1, SlotVariant var2, @Nullable ItemModel var3) {
      super(var1);
      this.base = var3;
      this.head = var2;
      this.ticker = var2.ticker();
      this.ticking = this.ticker != null;
      if (this.ticking) {
         this.setPlaceholder(
            new String(new char[]{(char)('멗' ^ '먣'), (char)('\ued0b' ^ '\ued62'), (char)('꯱' ^ 'ꮒ'), (char)(9469 ^ 9366)}), _lambda_bridge_8(this)
         );
      }
   }

   @Override
   public void doClick(Menu var1, Player var2, MenuClickType var3) {
      this._native_api_14(var1, var2, var3);
   }

   @Override
   public boolean isTicking() {
      return this._native_api_15();
   }

   @Override
   public void doTick(Menu var1) {
      this._native_api_16(var1);
   }

   @Override
   public ItemModel getItemModel() {
      return this._native_api_17();
   }

   @Override
   public boolean isVisible(Menu var1) {
      return this._native_api_18(var1);
   }

   private static Supplier _lambda_bridge_8(SlotContentImpl var0) {
      return _jvm_bridge_20(var0);
   }

   private static void _sec_ad85cb() {
   }

   static {
      _native_clinit_21();
   }

   private static String _str_89b788(int var0, int var1) {
      String var2 = _c_2adc54[var0];
      switch (var2 != null ? -1970829030 : 1088931431) {
         case -1970829030:
            return var2;
         case 1088931431:
            byte[] var3 = _b_4fa075[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -85,
               -69,
               -73,
               75,
               -58,
               63,
               96,
               -111,
               72,
               108,
               4,
               -63,
               -17,
               119,
               -116,
               -113,
               126,
               114,
               -45,
               28,
               -29,
               126,
               -115,
               -82,
               -114,
               114,
               -23,
               -123,
               110,
               39,
               -51,
               87
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -425220311 : 1343637174) {
                  case -425220311:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (2073230517) {
                        case 2073230517:
                           continue;
                        default:
                           throw null;
                     }
                  case 1343637174:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_2adc54[var0] = var7;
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
      _b_4fa075[0] = new byte[]{67, -43, -112, 77, 109, 68, 76, -101, -17, 89, 46, -58, 93, 8};
      _b_4fa075[1] = new byte[]{-20, 103, -54, -33, -103, -25, 73, 5, 15, -91, 104, 91, -76, -93, -15, 11, 119, -87, -69, -120, -90, -74, -10, 54};
      _b_4fa075[2] = new byte[]{-61, 80, -108, 97, -19, -58, 85, -71, 125};
      _b_4fa075[3] = new byte[]{7, -72, 73, -105, 37, 49, -99};
      _b_4fa075[4] = new byte[]{-37, -96, 54, 49, -94};
      _b_4fa075[5] = new byte[]{-49, 82, -24, 87, -94, -41};
   }

   private void _native_api_14(Menu var1, Player var2, MenuClickType var3) {
      if ((8971 * 8972 & 1) != 0) {
         throw null;
      } else {
         PlaceholderApplier var4 = _jvm_bridge_22(this, var1);
         ExecuteContext var5 = _jvm_bridge_24(var1, this, _jvm_bridge_23(var3));

         try {
            if (!_jvm_bridge_25(this.head, var3, var5, var4) && this.view != null) {
               _jvm_bridge_26(this.view, var3, var5, var4);
            }
         } catch (Throwable var9) {
            if (var5 != null) {
               try {
                  _jvm_bridge_28(var5);
               } catch (Throwable var8) {
                  var9.addSuppressed(var8);
               }
            }

            throw var9;
         }

         if (var5 != null) {
            _jvm_bridge_27(var5);
         }
      }
   }

   private boolean _native_api_15() {
      switch ((3718 * 3719 & 1) != 0 ? -1584820378 : -124246684) {
         case -1584820378:
            throw null;
         case -124246684:
            return this.ticking;
         default:
            throw null;
      }
   }

   private void _native_api_16(Menu var1) {
      switch ((101 * 102 & 1) != 0 ? -772764031 : -936483165) {
         case -936483165:
            switch (this.ticker != null ? 1271723385 : 983427567) {
               case 1271723385:
                  switch (_jvm_bridge_30(this.ticker, this.ticks += (173896479 ^ -173896478) + ((173896479 & -173896478) << 1), _jvm_bridge_29(this.head))
                     ? -1836631086
                     : 349015919) {
                     case -1836631086:
                        this.ticksCount += -1573263040 ^ -1573263039;
                        _jvm_bridge_31(this.ticker, this, var1);
                     case 349015919:
                        break;
                     default:
                        throw null;
                  }
               case 983427567:
                  return;
               default:
                  throw null;
            }
         case -772764031:
            throw null;
         default:
            throw null;
      }
   }

   private ItemModel _native_api_17() {
      switch ((7171 * 7172 & 1) != 0 ? -1528867414 : 1798975206) {
         case -1528867414:
            throw null;
         case 1798975206:
            return switch (this.last == null ? -1358718954 : -946661421) {
               case -1358718954 -> {
                  yield ItemModel.AIR;
                  switch (-1963454902) {
                     case -1963454902:
                     default:
                        throw null;
                  }
               }
               case -946661421 -> this.last;
               default -> throw null;
            };
         default:
            throw null;
      }
   }

   private boolean _native_api_18(Menu var1) {
      switch ((2133 * 2134 & 1) != 0 ? 1977963338 : 1267612121) {
         case 1267612121:
            switch (_jvm_bridge_32(this) ? 448024543 : 1392674031) {
               case 448024543:
                  this.view = _jvm_bridge_33(this.head, var1, this);

                  this.visible = ((switch (this.view != null ? -1211060434 : 1189168974) {
                     case -1211060434 -> {
                        yield 1653438752 ^ 1653438753;
                        switch (335453051) {
                           case 335453051:
                           default:
                              throw null;
                        }
                     }
                     case 1189168974 -> -1049932242 ^ -1049932242;
                     default -> throw null;
                  }) != 0);
                  switch (this.visible ? -1630214051 : -1981547720) {
                     case -1981547720:
                        break;
                     case -1630214051:
                        ItemModel var2 = _jvm_bridge_34(this.view);
                        switch (var2 != this.last ? -1104810509 : -325509003) {
                           case -1104810509:
                              this.last = var2;
                              switch (this.base != null ? 936727685 : -2117472439) {
                                 case -2117472439:
                                    return this.visible;
                                 case 936727685:
                                    this.last = _jvm_bridge_35(this.last, this.base);
                                    return this.visible;
                                 default:
                                    throw null;
                              }
                           case -325509003:
                              return this.visible;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case 1392674031:
                  return this.visible;
               default:
                  throw null;
            }
         case 1977963338:
            throw null;
         default:
            throw null;
      }
   }

   private Object _native_api_19() {
      switch ((7844 * 7845 & 1) != 0 ? 1689787676 : -791126926) {
         case -791126926:
            return this.ticksCount;
         case 1689787676:
            throw null;
         default:
            throw null;
      }
   }

   private static Supplier _jvm_bridge_20(SlotContentImpl var0) {
      return () -> this._native_api_19();
   }

   private static void _native_clinit_21() {
      _c_2adc54 = new String[6];
      _b_4fa075 = new byte[6][];
      _str_chunk_0();
      _sec_ad85cb();
   }

   private static PlaceholderApplier _jvm_bridge_22(SlotContentImpl var0, Menu var1) {
      return var0.getPlaceholders(var1);
   }

   private static String _jvm_bridge_23(MenuClickType var0) {
      return var0.getConfigKeyClick();
   }

   private static ExecuteContext _jvm_bridge_24(Menu var0, SlotContent var1, String var2) {
      return ExecuteContext.of(var0, var1, var2);
   }

   private static boolean _jvm_bridge_25(SlotVariant var0, MenuClickType var1, ExecuteContext var2, PlaceholderApplier var3) {
      return var0.doClick(var1, var2, var3);
   }

   private static boolean _jvm_bridge_26(SlotVariant var0, MenuClickType var1, ExecuteContext var2, PlaceholderApplier var3) {
      return var0.doClick(var1, var2, var3);
   }

   private static void _jvm_bridge_27(ExecuteContext var0) {
      var0.close();
   }

   private static void _jvm_bridge_28(ExecuteContext var0) {
      var0.close();
   }

   private static int _jvm_bridge_29(SlotVariant var0) {
      return var0.tickSpeed();
   }

   private static boolean _jvm_bridge_30(OnTickComponent var0, int var1, int var2) {
      return var0.shouldTick(var1, var2);
   }

   private static void _jvm_bridge_31(OnTickComponent var0, SlotContent var1, Menu var2) {
      var0.tick(var1, var2);
   }

   private static boolean _jvm_bridge_32(SlotContentImpl var0) {
      return var0.isDirty();
   }

   private static SlotVariant _jvm_bridge_33(SlotVariant var0, Menu var1, SlotContent var2) {
      return var0.getView(var1, var2);
   }

   private static ItemModel _jvm_bridge_34(SlotVariant var0) {
      return var0.model();
   }

   private static ItemModel _jvm_bridge_35(ItemModel var0, ItemModel var1) {
      return var0.and(var1);
   }
}
