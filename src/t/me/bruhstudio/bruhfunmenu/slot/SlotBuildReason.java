package t.me.bruhstudio.bruhfunmenu.slot;

import java.nio.charset.StandardCharsets;

public enum SlotBuildReason {
   BASE_FILL,
   ANIMATION_SET,
   ANIMATION_SET_IF_EMPTY,
   ANIMATION_FILL,
   COMMAND;

   private static final SlotBuildReason[] $VALUES = $values();
   private static String[] _c_9f9bca = new String[5];
   private static byte[][] _b_cdf31c = new byte[5][];

   private static SlotBuildReason[] $values() {
      return _native_api_17();
   }

   static {
      _str_chunk_0();
   }

   private static SlotBuildReason[] _f_1c2904() {
      return $VALUES;
   }

   private static SlotBuildReason _f_e3fc91() {
      return BASE_FILL;
   }

   private static SlotBuildReason _f_8af39a() {
      return ANIMATION_SET;
   }

   private static SlotBuildReason _f_11740a() {
      return ANIMATION_SET_IF_EMPTY;
   }

   private static SlotBuildReason _f_4a702c() {
      return ANIMATION_FILL;
   }

   private static SlotBuildReason _f_cee17d() {
      return COMMAND;
   }

   private static String _str_924e72(int var0, int var1) {
      String var2 = _c_9f9bca[var0];
      switch (var2 != null ? -191844195 : -673658429) {
         case -673658429:
            byte[] var3 = _b_cdf31c[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -124,
               57,
               -111,
               8,
               -95,
               83,
               53,
               101,
               63,
               38,
               88,
               -87,
               -77,
               -113,
               78,
               -13,
               104,
               114,
               -105,
               14,
               -109,
               -59,
               -126,
               127,
               -8,
               35,
               -14,
               41,
               107,
               67,
               110,
               -59
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -234404552 : -1779784557) {
                  case -1779784557:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_9f9bca[var0] = var7;
                     return var7;
                  case -234404552:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (49557061) {
                        case 49557061:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case -191844195:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_cdf31c[0] = new byte[]{-72, -76, -15, 54, -128, -39, 79, 82, 13};
      _b_cdf31c[1] = new byte[]{-32, 60, -35, -96, -59, 76, 121, -49, 84, 50, 14, 9, -62};
      _b_cdf31c[2] = new byte[]{-104, -98, -123, 2, -67, -18, 33, 109, 44, -112, 86, -85, -70, 57, 90, -14, 106, -34, -121, 25, -102, 117};
      _b_cdf31c[3] = new byte[]{15, -42, 78, -28, 42, -90, -22, -117, -69, -40, -120, 65, 53, 98};
      _b_cdf31c[4] = new byte[]{88, 18, 51, 70, 127, 121, -98};
   }

   private static SlotBuildReason[] _native_api_15() {
      switch ((1237 * 1238 & 1) != 0 ? 849646424 : -2118386495) {
         case -2118386495:
            return (SlotBuildReason[])_jvm_bridge_18().clone();
         case 849646424:
            throw null;
         default:
            throw null;
      }
   }

   private static SlotBuildReason _native_api_16(String var0) {
      switch ((7182 * 7183 & 1) != 0 ? 1859083495 : -1887376425) {
         case -1887376425:
            return Enum.valueOf(SlotBuildReason.class, var0);
         case 1859083495:
            throw null;
         default:
            throw null;
      }
   }

   private static SlotBuildReason[] _native_api_17() {
      switch ((8917 * 8918 & 1) != 0 ? 319123195 : 77309833) {
         case 77309833:
            SlotBuildReason[] var10000 = new SlotBuildReason[(95609059 ^ -95609054) + ((95609059 & -95609054) << 1)];
            var10000[(83502957 ^ -83502957) + ((83502957 & -83502957) << 1)] = _jvm_bridge_19();
            var10000[(92307978 ^ -92307977) + ((92307978 & -92307977) << 1)] = _jvm_bridge_20();
            var10000[-203044021 + 203044023] = _jvm_bridge_21();
            var10000[-68511645 + 68511648] = _jvm_bridge_22();
            var10000[-628694755 ^ -628694759] = _jvm_bridge_23();
            return var10000;
         case 319123195:
            throw null;
         default:
            throw null;
      }
   }

   private static SlotBuildReason[] _jvm_bridge_18() {
      return _f_1c2904();
   }

   private static SlotBuildReason _jvm_bridge_19() {
      return _f_e3fc91();
   }

   private static SlotBuildReason _jvm_bridge_20() {
      return _f_8af39a();
   }

   private static SlotBuildReason _jvm_bridge_21() {
      return _f_11740a();
   }

   private static SlotBuildReason _jvm_bridge_22() {
      return _f_4a702c();
   }

   private static SlotBuildReason _jvm_bridge_23() {
      return _f_cee17d();
   }
}
