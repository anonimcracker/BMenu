package t.me.bruhstudio.bruhfunmenu.slot.component;

import dev.by1337.yaml.codec.YamlCodec;
import java.nio.charset.StandardCharsets;
import java.util.EnumMap;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.event.inventory.InventoryClickEvent;

public enum MenuClickType {
   LEFT(ClickType.LEFT, _str_ef4682(1, -112719492)),
   RIGHT(ClickType.RIGHT, _str_ef4682(3, -1109996124)),
   SHIFT_LIFT(ClickType.SHIFT_LEFT, _str_ef4682(5, 1885727894)),
   SHIFT_RIGHT(ClickType.SHIFT_RIGHT, _str_ef4682(7, 888457903)),
   MIDDLE(ClickType.MIDDLE, _str_ef4682(9, -393995419)),
   DROP(ClickType.DROP, _str_ef4682(11, -1424806148)),
   ANY_CLICK(null, _str_ef4682(13, 1872888912)),
   NUMBER_KEY_0(null, _str_ef4682(15, 573661229)),
   NUMBER_KEY_1(null, _str_ef4682(17, -421477300)),
   NUMBER_KEY_2(null, _str_ef4682(19, -647005019)),
   NUMBER_KEY_3(null, _str_ef4682(21, -1644379761)),
   NUMBER_KEY_4(null, _str_ef4682(23, 1368104658)),
   NUMBER_KEY_5(null, _str_ef4682(25, 337304649)),
   NUMBER_KEY_6(null, _str_ef4682(27, -928419527)),
   NUMBER_KEY_7(null, _str_ef4682(29, -1959196119)),
   NUMBER_KEY_8(null, _str_ef4682(31, 1338502716)),
   SWAP_OFFHAND(ClickType.SWAP_OFFHAND, _str_ef4682(33, 39261034)),
   CONTROL_DROP(ClickType.CONTROL_DROP, _str_ef4682(35, -958032472));

   public static YamlCodec<MenuClickType> CODEC = YamlCodec.fromEnum(MenuClickType.class);
   private static final MenuClickType[] NUMBER_KEY = new MenuClickType[9];
   private static final EnumMap<ClickType, MenuClickType> BUKKIT_TO_BRUHFUNMENU = new EnumMap<>(ClickType.class);
   private final ClickType clickType;
   private final String configKeyClick;
   private static final MenuClickType[] $VALUES = $values();
   private static String[] _c_5ed4e9 = new String[36];
   private static byte[][] _b_799e27 = new byte[36][];

   private MenuClickType(ClickType var3, String var4) {
      this.clickType = var3;
      this.configKeyClick = var4;
   }

   public static MenuClickType getClickType(InventoryClickEvent var0) {
      return _native_api_38(var0);
   }

   public ClickType getClickType() {
      return this._native_api_39();
   }

   public String getConfigKeyClick() {
      return this._native_api_40();
   }

   private static MenuClickType[] $values() {
      return _native_api_41();
   }

   static {
      _str_chunk_0();
      _str_chunk_1();
      _str_chunk_2();
      NUMBER_KEY[0] = NUMBER_KEY_0;
      NUMBER_KEY[1] = NUMBER_KEY_1;
      NUMBER_KEY[2] = NUMBER_KEY_2;
      NUMBER_KEY[3] = NUMBER_KEY_3;
      NUMBER_KEY[4] = NUMBER_KEY_4;
      NUMBER_KEY[5] = NUMBER_KEY_5;
      NUMBER_KEY[6] = NUMBER_KEY_6;
      NUMBER_KEY[7] = NUMBER_KEY_7;
      NUMBER_KEY[8] = NUMBER_KEY_8;

      for (MenuClickType var3 : values()) {
         if (var3.clickType != null) {
            BUKKIT_TO_BRUHFUNMENU.put((Enum)var3.clickType, var3);
         }
      }
   }

   private static MenuClickType[] _f_2118ca() {
      return $VALUES;
   }

   private static MenuClickType[] _f_b2b60e() {
      return NUMBER_KEY;
   }

   private static MenuClickType _f_dada6f() {
      return ANY_CLICK;
   }

   private static EnumMap _f_bb416f() {
      return BUKKIT_TO_BRUHFUNMENU;
   }

   private static MenuClickType _f_ae471e() {
      return ANY_CLICK;
   }

   private static MenuClickType _f_9a50ed() {
      return LEFT;
   }

   private static MenuClickType _f_b963f9() {
      return RIGHT;
   }

   private static MenuClickType _f_875d52() {
      return SHIFT_LIFT;
   }

   private static MenuClickType _f_e2745f() {
      return SHIFT_RIGHT;
   }

   private static MenuClickType _f_1f3244() {
      return MIDDLE;
   }

   private static MenuClickType _f_1288f4() {
      return DROP;
   }

   private static MenuClickType _f_10a964() {
      return ANY_CLICK;
   }

   private static MenuClickType _f_677778() {
      return NUMBER_KEY_0;
   }

   private static MenuClickType _f_453936() {
      return NUMBER_KEY_1;
   }

   private static MenuClickType _f_69a75c() {
      return NUMBER_KEY_2;
   }

   private static MenuClickType _f_db7a3d() {
      return NUMBER_KEY_3;
   }

   private static MenuClickType _f_ccbeb7() {
      return NUMBER_KEY_4;
   }

   private static MenuClickType _f_6c3c2c() {
      return NUMBER_KEY_5;
   }

   private static MenuClickType _f_e6e6a1() {
      return NUMBER_KEY_6;
   }

   private static MenuClickType _f_42566c() {
      return NUMBER_KEY_7;
   }

   private static MenuClickType _f_22b0e1() {
      return NUMBER_KEY_8;
   }

   private static MenuClickType _f_90cc44() {
      return SWAP_OFFHAND;
   }

   private static MenuClickType _f_d16e6a() {
      return CONTROL_DROP;
   }

   private static String _str_ef4682(int var0, int var1) {
      String var2 = _c_5ed4e9[var0];
      switch (var2 != null ? -227049282 : 669480034) {
         case -227049282:
            return var2;
         case 669480034:
            byte[] var3 = _b_799e27[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               104,
               -85,
               -72,
               30,
               37,
               97,
               111,
               52,
               -73,
               43,
               113,
               -37,
               -94,
               46,
               -45,
               -10,
               -50,
               -61,
               -48,
               -82,
               -24,
               -62,
               -48,
               62,
               -64,
               17,
               6,
               -88,
               10,
               21,
               45,
               -28
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 1241497721 : 827587190) {
                  case 827587190:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_5ed4e9[var0] = var7;
                     return var7;
                  case 1241497721:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (427738351) {
                        case 427738351:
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
      _b_799e27[0] = new byte[]{52, -67, -113, 45};
      _b_799e27[1] = new byte[]{123, -52, -81, -117, 60, 14, 83, -110, -88, 78, 80, 65, -75};
      _b_799e27[2] = new byte[]{-28, -24, -32, 13, -81};
      _b_799e27[3] = new byte[]{-93, 8, 49, -47, -24, -53, -47, -3, 76, -123, -53, 15, 101, -120};
      _b_799e27[4] = new byte[]{-3, 55, 92, 71, -73, -22, -114, 98, 55, -85};
      _b_799e27[5] = new byte[]{-111, 41, -126, 29, -37, -28, 108, 48, 126, -85, 113, -51, 64, -99, -43, -22, 49, 76, -34};
      _b_799e27[6] = new byte[]{35, 47, -51, -118, 105, -14, 1, -81, -24, -81, 25};
      _b_799e27[7] = new byte[]{-88, 15, 19, 89, -30, -62, -3, 116, 71, -109, -20, -120, 101, -112, 120, -95, 13, 96, 71, -15};
      _b_799e27[8] = new byte[]{51, 13, 55, -52, 127, -53};
      _b_799e27[9] = new byte[]{98, -34, 99, -101, 41, 30, -113, -80, -73, 111, -106, 95, -82, 86, 60};
      _b_799e27[10] = new byte[]{-22, -100, -83, 7};
      _b_799e27[11] = new byte[]{-5, -21, -12, -47, -85, 32, 12, -64, 40, 105, 11, 19, 53};
      _b_799e27[12] = new byte[]{-73, 72, 8, 76, -8, -128, -49, 122, 98};
      _b_799e27[13] = new byte[]{87, -63, 69, 18, 25, 12, -82, 48};
      _b_799e27[14] = new byte[]{-26, 62, -115, -100, -96, -13, 72, -65, 50, -78, 86, 43};
   }

   private static void _str_chunk_1() {
      _b_799e27[15] = new byte[]{42, -91, -42, 82, 125, 108, 60, 115, -24, 20, 43, -100, -10, 17, -46, -117, -128, -49, -120, -17, -82};
      _b_799e27[16] = new byte[]{-101, 78, -14, -40, -35, -125, 55, -5, 79, -62, 41, 110};
      _b_799e27[17] = new byte[]{75, 1, 7, -106, 28, -56, -19, -73, -119, -80, -6, 88, -105, -75, 2, 79, -31, 107, 89, 43, -49};
      _b_799e27[18] = new byte[]{9, -86, 98, 36, 79, 103, -89, 7, -35, 38, -71, -111};
      _b_799e27[19] = new byte[]{-94, -71, -120, -87, -11, 112, 98, -120, 96, 8, 117, 103, 126, 13, -114, 112, 8, -45, -42, 20, 38};
      _b_799e27[20] = new byte[]{70, 35, -48, 103, 0, -18, 21, 68, -110, -81, 11, -45};
      _b_799e27[21] = new byte[]{-120, 4, 27, -19, -33, -51, -15, -52, 74, -75, -26, 35, 84, -80, 28, 52, 34, 110, 69, 80, 12};
      _b_799e27[22] = new byte[]{6, -110, 64, -93, 64, 95, -123, -128, -46, 30, -101, 16};
      _b_799e27[23] = new byte[]{-43, 91, 108, 33, -126, -110, -122, 0, 23, -22, -111, -17, 9, -17, 108, -8, 127, 49, 50, -100, 81};
      _b_799e27[24] = new byte[]{-81, -38, -79, -18, -23, 23, 116, -51, 123, 86, 106, 92};
      _b_799e27[25] = new byte[]{78, 25, -3, 100, 25, -48, 23, 69, -116, -88, 0, -86, -110, -83, -4, -67, -28, 115, -93, -39, -54};
      _b_799e27[26] = new byte[]{-40, -121, 38, 42, -98, 74, -29, 9, 12, 11, -3, -101};
      _b_799e27[27] = new byte[]{62, -76, 78, -72, 105, 125, -92, -103, -4, 5, -77, 118, -30, 0, 76, 97, -108, -34, 16, 5, -70};
      _b_799e27[28] = new byte[]{-54, -44, -105, 117, -116, 25, 82, 86, 30, 88, 76, -59};
      _b_799e27[29] = new byte[]{46, -49, -34, -5, 121, 6, 52, -38, -20, 126, 35, 53, -14, 123, -35, 34, -124, -91, -128, 70, -86};
   }

   private static void _str_chunk_2() {
      _b_799e27[30] = new byte[]{-83, -110, 4, -79, -21, 95, -63, -110, 121, 30, -33, 14};
      _b_799e27[31] = new byte[]{59, 43, 32, 63, 108, -30, -54, 30, -7, -102, -35, -15, -25, -97, 44, -26, -111, 65, 126, -126, -65};
      _b_799e27[32] = new byte[]{22, -52, 89, -17, 87, 30, -119, -45, -46, 90, -97, 62};
      _b_799e27[33] = new byte[]{109, -42, -80, 111, 56, 19, 72, 105, -78, 94, 64, -79, -87, 83, -32, -85, -57, -68, -18, -49, -23};
      _b_799e27[34] = new byte[]{-46, 12, -40, 46, -114, -58, 13, 15, 10, -111, 16, -17};
      _b_799e27[35] = new byte[]{-81, 80, 2, -69, -30, -102, -2, -128, 112, -46, -53, 121, 120, -44, 70, 111, 5, 58, 92, 11, 43};
   }

   private static MenuClickType[] _native_api_36() {
      switch ((1935 * 1936 & 1) != 0 ? 6432275 : -2035801651) {
         case -2035801651:
            return (MenuClickType[])_jvm_bridge_42().clone();
         case 6432275:
            throw null;
         default:
            throw null;
      }
   }

   private static MenuClickType _native_api_37(String var0) {
      switch ((299 * 300 & 1) != 0 ? 1656906106 : 1285158137) {
         case 1285158137:
            return Enum.valueOf(MenuClickType.class, var0);
         case 1656906106:
            throw null;
         default:
            throw null;
      }
   }

   private static MenuClickType _native_api_38(InventoryClickEvent var0) {
      switch ((2366 * 2367 & 1) != 0 ? 1694565156 : 389276765) {
         case 389276765:
            switch (var0.getClick() == ClickType.NUMBER_KEY ? 934612560 : 668581923) {
               case 668581923:
                  return _jvm_bridge_45().getOrDefault(var0.getClick(), _jvm_bridge_46());
               case 934612560:
                  int var1 = var0.getHotbarButton();

                  return switch (var1 >= 0 ? 860849066 : -104742351) {
                     case 860849066 -> {
                        switch (var1 < (-1600760662 ^ -1600760669) ? 859766973 : 25540245) {
                           case 25540245:
                              break;
                           case 859766973:
                              yield _jvm_bridge_43()[var1];
                              switch (-1575846244) {
                                 case -1575846244:
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     }
                     case -104742351 -> _jvm_bridge_44();
                     default -> throw null;
                  };
               default:
                  throw null;
            }
         case 1694565156:
            throw null;
         default:
            throw null;
      }
   }

   private ClickType _native_api_39() {
      switch ((7209 * 7210 & 1) != 0 ? 890762217 : 629491175) {
         case 629491175:
            return this.clickType;
         case 890762217:
            throw null;
         default:
            throw null;
      }
   }

   private String _native_api_40() {
      switch ((7916 * 7917 & 1) != 0 ? -985833053 : 1197610236) {
         case -985833053:
            throw null;
         case 1197610236:
            return this.configKeyClick;
         default:
            throw null;
      }
   }

   private static MenuClickType[] _native_api_41() {
      switch ((2948 * 2949 & 1) != 0 ? 1822799672 : -580684186) {
         case -580684186:
            MenuClickType[] var10000 = new MenuClickType[-66551493 + 66551511];
            var10000[(130450642 ^ -130450642) + ((130450642 & -130450642) << 1)] = _jvm_bridge_47();
            var10000[-14601327 + 14601328] = _jvm_bridge_48();
            var10000[968973924 ^ 968973926] = _jvm_bridge_49();
            var10000[(142416265 ^ -142416262) + ((142416265 & -142416262) << 1)] = _jvm_bridge_50();
            var10000[(57106010 ^ -57106006) + ((57106010 & -57106006) << 1)] = _jvm_bridge_51();
            var10000[1057454243 ^ 1057454246] = _jvm_bridge_52();
            var10000[(83582428 ^ -83582422) + ((83582428 & -83582422) << 1)] = _jvm_bridge_53();
            var10000[-1332539194 ^ -1332539199] = _jvm_bridge_54();
            var10000[254288211 ^ 254288219] = _jvm_bridge_55();
            var10000[-1261974836 ^ -1261974843] = _jvm_bridge_56();
            var10000[-180666293 + 180666303] = _jvm_bridge_57();
            var10000[-545351303 ^ -545351310] = _jvm_bridge_58();
            var10000[(262039216 ^ -262039204) + ((262039216 & -262039204) << 1)] = _jvm_bridge_59();
            var10000[-99214316 + 99214329] = _jvm_bridge_60();
            var10000[941544422 ^ 941544424] = _jvm_bridge_61();
            var10000[-1056929160 ^ -1056929161] = _jvm_bridge_62();
            var10000[-1345632207 ^ -1345632223] = _jvm_bridge_63();
            var10000[873410984 ^ 873411001] = _jvm_bridge_64();
            return var10000;
         case 1822799672:
            throw null;
         default:
            throw null;
      }
   }

   private static MenuClickType[] _jvm_bridge_42() {
      return _f_2118ca();
   }

   private static MenuClickType[] _jvm_bridge_43() {
      return _f_b2b60e();
   }

   private static MenuClickType _jvm_bridge_44() {
      return _f_dada6f();
   }

   private static EnumMap _jvm_bridge_45() {
      return _f_bb416f();
   }

   private static MenuClickType _jvm_bridge_46() {
      return _f_ae471e();
   }

   private static MenuClickType _jvm_bridge_47() {
      return _f_9a50ed();
   }

   private static MenuClickType _jvm_bridge_48() {
      return _f_b963f9();
   }

   private static MenuClickType _jvm_bridge_49() {
      return _f_875d52();
   }

   private static MenuClickType _jvm_bridge_50() {
      return _f_e2745f();
   }

   private static MenuClickType _jvm_bridge_51() {
      return _f_1f3244();
   }

   private static MenuClickType _jvm_bridge_52() {
      return _f_1288f4();
   }

   private static MenuClickType _jvm_bridge_53() {
      return _f_10a964();
   }

   private static MenuClickType _jvm_bridge_54() {
      return _f_677778();
   }

   private static MenuClickType _jvm_bridge_55() {
      return _f_453936();
   }

   private static MenuClickType _jvm_bridge_56() {
      return _f_69a75c();
   }

   private static MenuClickType _jvm_bridge_57() {
      return _f_db7a3d();
   }

   private static MenuClickType _jvm_bridge_58() {
      return _f_ccbeb7();
   }

   private static MenuClickType _jvm_bridge_59() {
      return _f_6c3c2c();
   }

   private static MenuClickType _jvm_bridge_60() {
      return _f_e6e6a1();
   }

   private static MenuClickType _jvm_bridge_61() {
      return _f_42566c();
   }

   private static MenuClickType _jvm_bridge_62() {
      return _f_22b0e1();
   }

   private static MenuClickType _jvm_bridge_63() {
      return _f_90cc44();
   }

   private static MenuClickType _jvm_bridge_64() {
      return _f_d16e6a();
   }
}
