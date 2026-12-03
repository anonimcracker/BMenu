package t.me.bruhstudio.bruhfunmenu.slot.impl;

import dev.by1337.plc.PlaceholderApplier;
import dev.by1337.plc.PlaceholderResolver;
import dev.by1337.plc.PlaceholderSyntax;
import java.nio.charset.StandardCharsets;
import java.util.function.Supplier;
import org.jetbrains.annotations.Nullable;
import t.me.bruhstudio.bruhfunmenu.menu.Menu;
import t.me.bruhstudio.bruhfunmenu.placeholder.PlaceholderResolverList;
import t.me.bruhstudio.bruhfunmenu.placeholder.SimplePlaceholders;
import t.me.bruhstudio.bruhfunmenu.slot.SlotContent;

public abstract class BaseSlotContent implements SlotContent {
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
   private final SimplePlaceholders localArgs;
   private Object value;
   private boolean removed = false;
   protected boolean dirty = true;
   @Nullable
   protected PlaceholderResolverList custom;
   @Nullable
   private Menu boundMenu;
   @Nullable
   private PlaceholderApplier boundPlaceholders;
   private static String[] _c_a95377;
   private static byte[][] _b_ccc356;

   public BaseSlotContent() {
      this.localArgs = new SimplePlaceholders();
   }

   public BaseSlotContent(SimplePlaceholders var1) {
      this.localArgs = var1;
   }

   public void addCustomResolver(@Nullable PlaceholderResolver<Menu> var1) {
      this._native_api_19(var1);
   }

   @Nullable
   @Override
   public Object getPayload() {
      return this._native_api_20();
   }

   @Override
   public void setPayload(@Nullable Object var1) {
      this._native_api_21(var1);
   }

   @Override
   public void markRemoved() {
      this._native_api_22();
   }

   @Override
   public boolean isRemoved() {
      return this._native_api_23();
   }

   @Override
   public boolean isDirty() {
      return this._native_api_24();
   }

   @Override
   public void setDirty(boolean var1) {
      this._native_api_25(var1);
   }

   @Override
   public boolean isVisible(Menu var1) {
      return this._native_api_26(var1);
   }

   @Override
   public PlaceholderApplier getPlaceholders(Menu var1) {
      return this._native_api_27(var1);
   }

   @Override
   public void setPlaceholder(String var1, Supplier<Object> var2) {
      this._native_api_28(var1, var2);
   }

   public boolean has(String var1, PlaceholderSyntax var2) {
      return this._native_api_29(var1, var2);
   }

   @Nullable
   public String resolve(String var1, String var2, @Nullable Menu var3, PlaceholderSyntax var4) {
      return this._native_api_30(var1, var2, var3, var4);
   }

   private static void _sec_869b48() {
   }

   static {
      _native_clinit_32();
   }

   private static String _str_a8980e(int var0, int var1) {
      String var2 = _c_a95377[var0];
      switch (var2 != null ? -1473090125 : 1637495381) {
         case -1473090125:
            return var2;
         case 1637495381:
            byte[] var3 = _b_ccc356[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -86,
               75,
               29,
               118,
               123,
               37,
               -32,
               -79,
               -82,
               67,
               28,
               -71,
               -15,
               -121,
               51,
               -62,
               -61,
               72,
               -8,
               19,
               31,
               -119,
               13,
               30,
               43,
               42,
               61,
               -125,
               -104,
               -3,
               -103,
               -115
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -1277581368 : -778105156) {
                  case -1277581368:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (1260649709) {
                        case 1260649709:
                           continue;
                        default:
                           throw null;
                     }
                  case -778105156:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_a95377[var0] = var7;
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
      _b_ccc356[0] = new byte[]{-104, 5, -110, 101, 10, 126, 100, -82, -45, 86, -98, -85, -103, -40};
      _b_ccc356[1] = new byte[]{89, 29, -71, -9, -112, 119, 16, 48, 93, 0, -87, 54, 30, -39, -105, 83, 126, 25, 73, -110, -18, -53, -81, -109};
      _b_ccc356[2] = new byte[]{-27, -56, -26, 73, 119, -76, 13, -116, -68};
      _b_ccc356[3] = new byte[]{-66, -99, 56, -65, 32, -2, -58};
      _b_ccc356[4] = new byte[]{-41, -113, 68, 25, 18};
      _b_ccc356[5] = new byte[]{-54, 115, -101, 127, 27, 28};
   }

   private void _native_api_19(PlaceholderResolver<Menu> var1) {
      switch ((5318 * 5319 & 1) != 0 ? -1491802705 : -556519299) {
         case -1491802705:
            throw null;
         case -556519299:
            switch (var1 != null ? 778981657 : 1336878496) {
               case 778981657:
                  switch (this.custom == null ? 1512918140 : -775163755) {
                     case 1512918140:
                        this.custom = new PlaceholderResolverList();
                     case -775163755:
                        _jvm_bridge_33(this.custom, var1);
                        break;
                     default:
                        throw null;
                  }
               case 1336878496:
                  return;
               default:
                  throw null;
            }
         default:
            throw null;
      }
   }

   private Object _native_api_20() {
      switch ((6558 * 6559 & 1) != 0 ? -1631151903 : 1937778567) {
         case -1631151903:
            throw null;
         case 1937778567:
            return this.value;
         default:
            throw null;
      }
   }

   private void _native_api_21(Object var1) {
      switch ((4056 * 4057 & 1) != 0 ? -900707620 : -1161206454) {
         case -1161206454:
            this.value = var1;
            return;
         case -900707620:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_22() {
      switch ((2464 * 2465 & 1) != 0 ? 1765884077 : 849641949) {
         case 849641949:
            this.removed = ((399503529 ^ 399503528) != 0);
            return;
         case 1765884077:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_23() {
      switch ((3011 * 3012 & 1) != 0 ? -66942689 : 1516820374) {
         case -66942689:
            throw null;
         case 1516820374:
            return this.removed;
         default:
            throw null;
      }
   }

   private boolean _native_api_24() {
      switch ((8323 * 8324 & 1) != 0 ? 1800976137 : -1096102147) {
         case -1096102147:
            return this.dirty;
         case 1800976137:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_25(boolean var1) {
      switch ((8426 * 8427 & 1) != 0 ? -91778229 : 22348098) {
         case -91778229:
            throw null;
         case 22348098:
            this.dirty = var1;
            return;
         default:
            throw null;
      }
   }

   private boolean _native_api_26(Menu var1) {
      switch ((7194 * 7195 & 1) != 0 ? -1252647611 : -1875685599) {
         case -1875685599:
            return (((131799734 ^ -131799733) + ((131799734 & -131799733) << 1)) != 0);
         case -1252647611:
            throw null;
         default:
            throw null;
      }
   }

   private PlaceholderApplier _native_api_27(Menu var1) {
      switch ((8198 * 8199 & 1) != 0 ? 1218827311 : -34828238) {
         case -34828238:
            switch (this.boundMenu == var1 ? -827829841 : -1420895750) {
               case -827829841:
                  switch (this.boundPlaceholders == null ? 1775516292 : 2053305930) {
                     case 1775516292:
                        break;
                     case 2053305930:
                        return this.boundPlaceholders;
                     default:
                        throw null;
                  }
               case -1420895750:
                  this.boundMenu = var1;
                  this.boundPlaceholders = _jvm_bridge_34(var1.resolvers(), this).bind(var1);
                  return this.boundPlaceholders;
               default:
                  throw null;
            }
         case 1218827311:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_28(String var1, Supplier<Object> var2) {
      switch ((8718 * 8719 & 1) != 0 ? 1653142261 : -378604746) {
         case -378604746:
            _jvm_bridge_35(this.localArgs, var1, var2);
            this.dirty = ((-222586959 + 222586960) != 0);
            return;
         case 1653142261:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_29(String var1, PlaceholderSyntax var2) {
      switch ((4770 * 4771 & 1) != 0 ? 1368133638 : 524070256) {
         case 524070256:
            switch (!_jvm_bridge_36(this.localArgs, var1, var2) ? 1404759741 : -142766852) {
               case 1404759741:
                  label46:
                  switch (this.custom != null ? -717385156 : -1281856065) {
                     case -1281856065:
                        return (((34997092 ^ -34997092) + ((34997092 & -34997092) << 1)) != 0);
                     case -717385156:
                        switch (_jvm_bridge_37(this.custom, var1, var2) ? 1549297836 : -1374600995) {
                           case -1374600995:
                              return (((34997092 ^ -34997092) + ((34997092 & -34997092) << 1)) != 0);
                           case 1549297836:
                              break label46;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               case -142766852:
                  int var10000 = -68796802 + 68796803;
                  switch (-1722864247) {
                     case -1722864247:
                        return (boolean)var10000;
                     default:
                        throw null;
                  }
               default:
                  throw null;
            }
         case 1368133638:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_30(String var1, String var2, Menu var3, PlaceholderSyntax var4) {
      switch ((6562 * 6563 & 1) != 0 ? -2034847181 : 395151757) {
         case -2034847181:
            throw null;
         case 395151757:
            String var5 = _jvm_bridge_38(this.localArgs, var1, var2, var3, var4);

            return switch (var5 == null ? -2137581073 : 380048176) {
               case -2137581073 -> {
                  switch (this.custom != null ? -837483536 : -939628149) {
                     case -939628149:
                        break;
                     case -837483536:
                        yield _jvm_bridge_39(this.custom, var1, var2, var3, var4);
                        switch (2118163772) {
                           case 2118163772:
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               }
               case 380048176 -> var5;
               default -> throw null;
            };
         default:
            throw null;
      }
   }

   private String _native_api_31(String var1, String var2, Object var3, PlaceholderSyntax var4) {
      switch ((9315 * 9316 & 1) != 0 ? 405002484 : 1968664727) {
         case 405002484:
            throw null;
         case 1968664727:
            return _jvm_bridge_40(this, var1, var2, (Menu)var3, var4);
         default:
            throw null;
      }
   }

   private static void _native_clinit_32() {
      _c_a95377 = new String[6];
      _b_ccc356 = new byte[6][];
      _str_chunk_0();
      _sec_869b48();
   }

   private static void _jvm_bridge_33(PlaceholderResolverList var0, PlaceholderResolver var1) {
      var0.addResolver(var1);
   }

   private static PlaceholderResolver _jvm_bridge_34(PlaceholderResolverList var0, PlaceholderResolver var1) {
      return var0.and(var1);
   }

   private static void _jvm_bridge_35(SimplePlaceholders var0, String var1, Supplier var2) {
      var0.set(var1, var2);
   }

   private static boolean _jvm_bridge_36(SimplePlaceholders var0, String var1, PlaceholderSyntax var2) {
      return var0.has(var1, var2);
   }

   private static boolean _jvm_bridge_37(PlaceholderResolverList var0, String var1, PlaceholderSyntax var2) {
      return var0.has(var1, var2);
   }

   private static String _jvm_bridge_38(SimplePlaceholders var0, String var1, String var2, Menu var3, PlaceholderSyntax var4) {
      return var0.resolve(var1, var2, var3, var4);
   }

   private static String _jvm_bridge_39(PlaceholderResolverList var0, String var1, String var2, Menu var3, PlaceholderSyntax var4) {
      return var0.resolve(var1, var2, var3, var4);
   }

   private static String _jvm_bridge_40(BaseSlotContent var0, String var1, String var2, Menu var3, PlaceholderSyntax var4) {
      return var0.resolve(var1, var2, var3, var4);
   }
}
