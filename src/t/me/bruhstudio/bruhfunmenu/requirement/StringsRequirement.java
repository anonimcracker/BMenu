package t.me.bruhstudio.bruhfunmenu.requirement;

import dev.by1337.plc.PlaceholderApplier;
import java.lang.runtime.ObjectMethods;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.function.BiPredicate;
import java.util.function.Supplier;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.UnknownNullability;
import t.me.bruhstudio.bruhfunmenu.command.PlayerContext;
import t.me.bruhstudio.bruhfunmenu.handler.trace.EventTracer;
import t.me.bruhstudio.bruhfunmenu.util.function.LazyLoad;

public record StringsRequirement(StringsRequirement.Operation op, String s, String s1) implements Requirement {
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
   private static String[] _c_395092;
   private static byte[][] _b_2ec383;

   @Override
   public boolean test(@UnknownNullability PlayerContext var1, PlaceholderApplier var2) {
      return this._native_api_18(var1, var2);
   }

   @Nullable
   @Override
   public Requirement compile() {
      return this._native_api_19();
   }

   public StringsRequirement invert() {
      return this._native_api_20();
   }

   @NotNull
   @Override
   public String toString() {
      return this._native_api_21();
   }

   @Override
   public final int hashCode() {
      return this._native_api_22();
   }

   @Override
   public final boolean equals(Object var1) {
      return this._native_api_23(var1);
   }

   public StringsRequirement.Operation op() {
      return this._native_api_24();
   }

   public String s() {
      return this._native_api_25();
   }

   public String s1() {
      return this._native_api_26();
   }

   private static void _sec_ea2c8e() {
   }

   static {
      _native_clinit_27();
   }

   private static Requirement _f_ccba68() {
      return TRUE;
   }

   private static Requirement _f_985ede() {
      return FALSE;
   }

   private static String _str_6fe4d5(int var0, int var1) {
      String var2 = _c_395092[var0];
      switch (var2 != null ? -268122949 : -1859040825) {
         case -1859040825:
            byte[] var3 = _b_2ec383[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -116, 26, 47, 123, -88, 11, -111, -87, 8, 78, 51, -72, -91, -2, 89, 39, 18, 79, -18, -79, -72, 42, 49, -5, 74, -16, 82, 62, 31, 67, 0, 1
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? -361943875 : 768384481) {
                  case -361943875:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-1837490668) {
                        case -1837490668:
                           continue;
                        default:
                           throw null;
                     }
                  case 768384481:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_395092[var0] = var7;
                     return var7;
                  default:
                     throw null;
               }
            }
         case -268122949:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_2ec383[0] = new byte[]{-113, 59, -58, 9, -24, 63, 115, -41, 68, 52, -41, -53, -4, -50};
      _b_2ec383[1] = new byte[]{-122, 56, -31, -101, -70, 45, 11, 73, 2, 121, -20, 86, -77, -44, -105, -41, 86, 106, 53, 81, -80, 28, -7, 23};
      _b_2ec383[2] = new byte[]{10, 58, -68, 37, 109, 57, 20, -11, -45};
      _b_2ec383[3] = new byte[]{1, -75, 99, -45, 106, -87, -34};
      _b_2ec383[4] = new byte[]{58, -47, 24, 117, 10};
      _b_2ec383[5] = new byte[]{86, 13, -64, 19, 114, 29};
   }

   private boolean _native_api_18(PlayerContext var1, PlaceholderApplier var2) {
      switch ((2946 * 2947 & 1) != 0 ? -2088774792 : -1093472003) {
         case -2088774792:
            throw null;
         case -1093472003:
            String var3 = var2.setPlaceholders(this.s);
            String var4 = var2.setPlaceholders(this.s1);
            boolean var5 = this.op.test.test(var3, var4);
            EventTracer var10000 = var1.tracer();
            String var10001 = new String(
               new char[]{
                  (char)('욬' ^ '웅'),
                  (char)(24396 ^ 24362),
                  (char)('ꦪ' ^ 'ꦊ'),
                  (char)('陸' ^ '陟'),
                  (char)('隄' ^ '隡'),
                  (char)(28078 ^ 28125),
                  (char)('꽚' ^ '꽺'),
                  (char)('튈' ^ '튭'),
                  (char)(8570 ^ 8457),
                  (char)(28381 ^ 28413),
                  (char)(21991 ^ 21954),
                  (char)(31565 ^ 31550),
                  (char)('衝' ^ '衺'),
                  (char)('홌' ^ '홬'),
                  (char)('\ue002' ^ '\ue02f'),
                  (char)(24998 ^ 24984),
                  (char)('꘨' ^ 'ꘈ'),
                  (char)(13647 ^ 13674),
                  (char)('ꁢ' ^ 'ꀑ')
               }
            );
            Object[] var10002 = new Object[-134604040 + 134604044];
            var10002[-1113230340 ^ -1113230340] = var3;
            var10002[-427874293 ^ -427874294] = this.op.name;
            var10002[-1398239335 ^ -1398239333] = var4;
            var10002[(101668066 ^ -101668063) + ((101668066 & -101668063) << 1)] = var5;
            var10000.log(var10001, var10002);
            return var5;
         default:
            throw null;
      }
   }

   private Requirement _native_api_19() {
      switch ((9622 * 9623 & 1) != 0 ? -991229670 : -1534728606) {
         case -1534728606:
            switch (!this.s.contains(new String(new char[]{(char)(28213 ^ 28238)})) ? -1921327918 : -1940016194) {
               case -1921327918:
                  switch (!this.s.contains(new String(new char[]{(char)(14395 ^ 14366)})) ? 610464117 : 2009662406) {
                     case 610464117:
                        switch (!this.s1.contains(new String(new char[]{(char)('뎞' ^ '돥')})) ? -503940109 : -1253098911) {
                           case -1253098911:
                              break;
                           case -503940109:
                              switch (this.s1.contains(new String(new char[]{(char)(23243 ^ 23278)})) ? -900771056 : 1967089969) {
                                 case -900771056:
                                    return null;
                                 case 1967089969:
                                    return switch (this.op.test.test(this.s, this.s1) ? -910502299 : -380658727) {
                                       case -910502299 -> {
                                          yield _jvm_bridge_28();
                                          switch (1306612579) {
                                             case 1306612579:
                                             default:
                                                throw null;
                                          }
                                       }
                                       case -380658727 -> _jvm_bridge_29();
                                       default -> throw null;
                                    };
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case 2009662406:
                        break;
                     default:
                        throw null;
                  }
               case -1940016194:
                  return null;
               default:
                  throw null;
            }
         case -991229670:
            throw null;
         default:
            throw null;
      }
   }

   private StringsRequirement _native_api_20() {
      switch ((3481 * 3482 & 1) != 0 ? -776137699 : 1132815786) {
         case -776137699:
            throw null;
         case 1132815786:
            return new StringsRequirement((StringsRequirement.Operation)_jvm_bridge_30(this.op.invert), this.s, this.s1);
         default:
            throw null;
      }
   }

   private String _native_api_21() {
      switch ((4770 * 4771 & 1) != 0 ? 1046959542 : 1578527411) {
         case 1046959542:
            throw null;
         case 1578527411:
            String var3 = this.s1;
            String var2 = this.op.name;
            String var1 = this.s;
            return var1 + new String(new char[]{(char)(14393 ^ 14361)}) + var2 + new String(new char[]{(char)('黊' ^ '黪')}) + var3;
         default:
            throw null;
      }
   }

   private int _native_api_22() {
      switch ((3738 * 3739 & 1) != 0 ? 2050015277 : -2088085258) {
         case -2088085258:
            return _jvm_bridge_31(this);
         case 2050015277:
            throw null;
         default:
            throw null;
      }
   }

   private boolean _native_api_23(Object var1) {
      switch ((1817 * 1818 & 1) != 0 ? 1917828199 : -1021000129) {
         case -1021000129:
            return _jvm_bridge_32(this, var1);
         case 1917828199:
            throw null;
         default:
            throw null;
      }
   }

   private StringsRequirement.Operation _native_api_24() {
      switch ((8263 * 8264 & 1) != 0 ? -891023345 : -399587665) {
         case -891023345:
            throw null;
         case -399587665:
            return this.op;
         default:
            throw null;
      }
   }

   private String _native_api_25() {
      switch ((7054 * 7055 & 1) != 0 ? 322434282 : 1642219183) {
         case 322434282:
            throw null;
         case 1642219183:
            return this.s;
         default:
            throw null;
      }
   }

   private String _native_api_26() {
      switch ((5280 * 5281 & 1) != 0 ? 449140197 : 771264981) {
         case 449140197:
            throw null;
         case 771264981:
            return this.s1;
         default:
            throw null;
      }
   }

   private static void _native_clinit_27() {
      _c_395092 = new String[6];
      _b_2ec383 = new byte[6][];
      _str_chunk_0();
      _sec_ea2c8e();
   }

   private static Requirement _jvm_bridge_28() {
      return _f_ccba68();
   }

   private static Requirement _jvm_bridge_29() {
      return _f_985ede();
   }

   private static Object _jvm_bridge_30(LazyLoad var0) {
      return var0.get();
   }

   private static int _jvm_bridge_31(StringsRequirement var0) {
      return java.util.Objects.hash((var0).op(), (var0).s(), (var0).s1());
   }

   private static boolean _jvm_bridge_32(StringsRequirement var0, Object var1) {
      return ((var1) instanceof StringsRequirement _o && java.util.Objects.equals((var0).op(), _o.op()) && java.util.Objects.equals((var0).s(), _o.s()) && java.util.Objects.equals((var0).s1(), _o.s1()));
   }

   public static enum Operation {
      CONTAINS(_lambda_bridge_34(), _str_3a739e(1, -1230421464), not_contains()),
      CONTAINS_IGNORE_CASE(_lambda_bridge_35(), _str_3a739e(3, -231067593), not_contains_ignore_case()),
      NOT_CONTAINS,
      NOT_CONTAINS_IGNORE_CASE,
      EQUALS(_lambda_bridge_36(), _str_3a739e(9, -1486016920), not_equals()),
      EQUALS_IGNORE_CASE(_lambda_bridge_37(), _str_3a739e(11, -453128867), not_equals_ignore_case()),
      NOT_EQUALS_IGNORE_CASE,
      NOT_EQUALS;

      private static final Map<String, StringsRequirement.Operation> BY_OPERATOR = new HashMap<>();
      private final BiPredicate<String, String> test;
      private final String name;
      private final LazyLoad<StringsRequirement.Operation> invert;
      private static final StringsRequirement.Operation[] $VALUES = $values();
      private static String[] _c_14d610 = new String[16];
      private static byte[][] _b_9d724a = new byte[16][];

      private Operation(BiPredicate<String, String> var3, String var4, LazyLoad<StringsRequirement.Operation> var5) {
         this.test = var3;
         this.name = var4;
         this.invert = var5;
      }

      @Nullable
      public static StringsRequirement.Operation byOperator(String var0) {
         return _native_api_63(var0);
      }

      public BiPredicate<String, String> test() {
         return this._native_api_64();
      }

      @NotNull
      public String configName() {
         return this._native_api_65();
      }

      public LazyLoad<StringsRequirement.Operation> invert() {
         return this._native_api_66();
      }

      private static LazyLoad<StringsRequirement.Operation> contains() {
         return _native_api_67();
      }

      private static LazyLoad<StringsRequirement.Operation> not_contains() {
         return _native_api_68();
      }

      private static LazyLoad<StringsRequirement.Operation> contains_ignore_case() {
         return _native_api_69();
      }

      private static LazyLoad<StringsRequirement.Operation> not_contains_ignore_case() {
         return _native_api_70();
      }

      private static LazyLoad<StringsRequirement.Operation> equals_ignore_case() {
         return _native_api_71();
      }

      private static LazyLoad<StringsRequirement.Operation> not_equals_ignore_case() {
         return _native_api_72();
      }

      private static LazyLoad<StringsRequirement.Operation> equals() {
         return _native_api_73();
      }

      private static LazyLoad<StringsRequirement.Operation> not_equals() {
         return _native_api_74();
      }

      private static StringsRequirement.Operation[] $values() {
         return _native_api_84();
      }

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         _str_chunk_0();
         _str_chunk_1();
         NOT_CONTAINS = new StringsRequirement.Operation(CONTAINS.test.negate(), _str_3a739e(5, 1066040333), contains());
         NOT_CONTAINS_IGNORE_CASE = new StringsRequirement.Operation(CONTAINS_IGNORE_CASE.test.negate(), _str_3a739e(7, 2065423390), contains_ignore_case());
         NOT_EQUALS_IGNORE_CASE = new StringsRequirement.Operation(EQUALS_IGNORE_CASE.test.negate(), _str_3a739e(13, 541999470), equals_ignore_case());
         NOT_EQUALS = new StringsRequirement.Operation(EQUALS.test.negate(), _str_3a739e(15, 1843354099), equals());

         for (StringsRequirement.Operation var3 : values()) {
            BY_OPERATOR.put(var3.name, var3);
         }
      }

      private static Supplier _lambda_bridge_26() {
         return _jvm_bridge_85();
      }

      private static Supplier _lambda_bridge_27() {
         return _jvm_bridge_86();
      }

      private static Supplier _lambda_bridge_28() {
         return _jvm_bridge_87();
      }

      private static Supplier _lambda_bridge_29() {
         return _jvm_bridge_88();
      }

      private static Supplier _lambda_bridge_30() {
         return _jvm_bridge_89();
      }

      private static Supplier _lambda_bridge_31() {
         return _jvm_bridge_90();
      }

      private static Supplier _lambda_bridge_32() {
         return _jvm_bridge_91();
      }

      private static Supplier _lambda_bridge_33() {
         return _jvm_bridge_92();
      }

      private static BiPredicate _lambda_bridge_34() {
         return _jvm_bridge_93();
      }

      private static BiPredicate _lambda_bridge_35() {
         return _jvm_bridge_94();
      }

      private static BiPredicate _lambda_bridge_36() {
         return _jvm_bridge_95();
      }

      private static BiPredicate _lambda_bridge_37() {
         return _jvm_bridge_96();
      }

      private static StringsRequirement.Operation[] _f_141ba3() {
         return $VALUES;
      }

      private static Map _f_720394() {
         return BY_OPERATOR;
      }

      private static StringsRequirement.Operation _f_67c71f() {
         return NOT_EQUALS;
      }

      private static StringsRequirement.Operation _f_39eefb() {
         return EQUALS;
      }

      private static StringsRequirement.Operation _f_9e5d81() {
         return NOT_EQUALS_IGNORE_CASE;
      }

      private static StringsRequirement.Operation _f_fcc29b() {
         return EQUALS_IGNORE_CASE;
      }

      private static StringsRequirement.Operation _f_7ac542() {
         return NOT_CONTAINS_IGNORE_CASE;
      }

      private static StringsRequirement.Operation _f_8c2e46() {
         return CONTAINS_IGNORE_CASE;
      }

      private static StringsRequirement.Operation _f_813eab() {
         return NOT_CONTAINS;
      }

      private static StringsRequirement.Operation _f_dde047() {
         return CONTAINS;
      }

      private static StringsRequirement.Operation _f_c9c214() {
         return CONTAINS;
      }

      private static StringsRequirement.Operation _f_655c7d() {
         return CONTAINS_IGNORE_CASE;
      }

      private static StringsRequirement.Operation _f_b50025() {
         return NOT_CONTAINS;
      }

      private static StringsRequirement.Operation _f_ba7c86() {
         return NOT_CONTAINS_IGNORE_CASE;
      }

      private static StringsRequirement.Operation _f_d51277() {
         return EQUALS;
      }

      private static StringsRequirement.Operation _f_a63eb() {
         return EQUALS_IGNORE_CASE;
      }

      private static StringsRequirement.Operation _f_77bc4() {
         return NOT_EQUALS_IGNORE_CASE;
      }

      private static StringsRequirement.Operation _f_b71fc2() {
         return NOT_EQUALS;
      }

      private static String _str_3a739e(int var0, int var1) {
         String var2 = _c_14d610[var0];
         switch (var2 != null ? -535491728 : -294151426) {
            case -535491728:
               return var2;
            case -294151426:
               byte[] var3 = _b_9d724a[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  34,
                  -68,
                  73,
                  -66,
                  -16,
                  -62,
                  -103,
                  109,
                  102,
                  21,
                  23,
                  -109,
                  1,
                  78,
                  123,
                  18,
                  88,
                  -16,
                  -84,
                  -119,
                  31,
                  92,
                  0,
                  -121,
                  -59,
                  10,
                  105,
                  95,
                  -41,
                  -126,
                  -48,
                  58
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? 185326430 : 132095593) {
                     case 132095593:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_14d610[var0] = var7;
                        return var7;
                     case 185326430:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (68885339) {
                           case 68885339:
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
         _b_9d724a[0] = new byte[]{-121, -126, -104, -62, 87, -6, 72, 22};
         _b_9d724a[1] = new byte[]{98, -97, -109};
         _b_9d724a[2] = new byte[]{68, -110, -11, -2, -108, -22, 37, 42, 28, 61, -94, -55, 107, 125, -52, 89, 62, -48, 13, -40};
         _b_9d724a[3] = new byte[]{93, -51, 32};
         _b_9d724a[4] = new byte[]{-68, -1, 94, -79, 99, -127, -108, 105, -9, 80, 26, -112};
         _b_9d724a[5] = new byte[]{14, -88, -94, -14};
         _b_9d724a[6] = new byte[]{-122, -69, -55, 124, 89, -59, 3, -92, -51, 20, -115, 93, -76, 79, -24, -63, -3, -22, 61, 75, -74, 85, -121, 95};
         _b_9d724a[7] = new byte[]{29, 40, 19, -106};
         _b_9d724a[8] = new byte[]{-36, -76, 57, 38, 7, -56};
         _b_9d724a[9] = new byte[]{119, -81};
         _b_9d724a[10] = new byte[]{-43, 6, -87, -7, 14, 122, 115, 34, -109, -80, -19, -57, -10, -6, -115, 85, -71, 94};
         _b_9d724a[11] = new byte[]{66, 76, -119};
         _b_9d724a[12] = new byte[]{82, 51, 27, -93, -117, 83, -54, 110, 20, -122, 78, -104, 120, -64, 50, 2, 35, 111, -23, -118, 114, -39};
         _b_9d724a[13] = new byte[]{109, -64, 58, -93};
         _b_9d724a[14] = new byte[]{24, 89, -123, 110, -63, 57, 84, -93, 94, -20};
      }

      private static void _str_chunk_1() {
         _b_9d724a[15] = new byte[]{-16, -40};
      }

      private static StringsRequirement.Operation[] _native_api_61() {
         switch ((8197 * 8198 & 1) != 0 ? 11682420 : 1771151900) {
            case 11682420:
               throw null;
            case 1771151900:
               return (StringsRequirement.Operation[])_jvm_bridge_97().clone();
            default:
               throw null;
         }
      }

      private static StringsRequirement.Operation _native_api_62(String var0) {
         switch ((2672 * 2673 & 1) != 0 ? -1418629353 : -1884673187) {
            case -1884673187:
               return Enum.valueOf(StringsRequirement.Operation.class, var0);
            case -1418629353:
               throw null;
            default:
               throw null;
         }
      }

      private static StringsRequirement.Operation _native_api_63(String var0) {
         switch ((519 * 520 & 1) != 0 ? 1515337028 : 1059390299) {
            case 1059390299:
               return (StringsRequirement.Operation)_jvm_bridge_98().get(var0);
            case 1515337028:
               throw null;
            default:
               throw null;
         }
      }

      private BiPredicate<String, String> _native_api_64() {
         switch ((8505 * 8506 & 1) != 0 ? -1370887152 : -2080459993) {
            case -2080459993:
               return this.test;
            case -1370887152:
               throw null;
            default:
               throw null;
         }
      }

      private String _native_api_65() {
         switch ((8548 * 8549 & 1) != 0 ? 2020888101 : -1070419445) {
            case -1070419445:
               return this.name;
            case 2020888101:
               throw null;
            default:
               throw null;
         }
      }

      private LazyLoad<StringsRequirement.Operation> _native_api_66() {
         switch ((3608 * 3609 & 1) != 0 ? -506185468 : 1631338701) {
            case -506185468:
               throw null;
            case 1631338701:
               return this.invert;
            default:
               throw null;
         }
      }

      private static LazyLoad<StringsRequirement.Operation> _native_api_67() {
         switch ((4088 * 4089 & 1) != 0 ? 347638548 : -1383349664) {
            case -1383349664:
               return new LazyLoad<>(_jvm_bridge_99());
            case 347638548:
               throw null;
            default:
               throw null;
         }
      }

      private static LazyLoad<StringsRequirement.Operation> _native_api_68() {
         switch ((6913 * 6914 & 1) != 0 ? 247058184 : -2048530001) {
            case -2048530001:
               return new LazyLoad<>(_jvm_bridge_100());
            case 247058184:
               throw null;
            default:
               throw null;
         }
      }

      private static LazyLoad<StringsRequirement.Operation> _native_api_69() {
         switch ((6473 * 6474 & 1) != 0 ? 211560744 : -1781569149) {
            case -1781569149:
               return new LazyLoad<>(_jvm_bridge_101());
            case 211560744:
               throw null;
            default:
               throw null;
         }
      }

      private static LazyLoad<StringsRequirement.Operation> _native_api_70() {
         switch ((8135 * 8136 & 1) != 0 ? -31860967 : 1786002601) {
            case -31860967:
               throw null;
            case 1786002601:
               return new LazyLoad<>(_jvm_bridge_102());
            default:
               throw null;
         }
      }

      private static LazyLoad<StringsRequirement.Operation> _native_api_71() {
         switch ((4471 * 4472 & 1) != 0 ? -400059541 : 546357721) {
            case -400059541:
               throw null;
            case 546357721:
               return new LazyLoad<>(_jvm_bridge_103());
            default:
               throw null;
         }
      }

      private static LazyLoad<StringsRequirement.Operation> _native_api_72() {
         switch ((1877 * 1878 & 1) != 0 ? 72470996 : -268888239) {
            case -268888239:
               return new LazyLoad<>(_jvm_bridge_104());
            case 72470996:
               throw null;
            default:
               throw null;
         }
      }

      private static LazyLoad<StringsRequirement.Operation> _native_api_73() {
         switch ((9712 * 9713 & 1) != 0 ? 452278721 : -1366045672) {
            case -1366045672:
               return new LazyLoad<>(_jvm_bridge_105());
            case 452278721:
               throw null;
            default:
               throw null;
         }
      }

      private static LazyLoad<StringsRequirement.Operation> _native_api_74() {
         switch ((7786 * 7787 & 1) != 0 ? 73416543 : -626881465) {
            case -626881465:
               return new LazyLoad<>(_jvm_bridge_106());
            case 73416543:
               throw null;
            default:
               throw null;
         }
      }

      private static StringsRequirement.Operation _native_api_75() {
         switch ((7804 * 7805 & 1) != 0 ? 139382963 : -1802107852) {
            case -1802107852:
               return _jvm_bridge_107();
            case 139382963:
               throw null;
            default:
               throw null;
         }
      }

      private static StringsRequirement.Operation _native_api_76() {
         switch ((8521 * 8522 & 1) != 0 ? 2108283805 : -1938085433) {
            case -1938085433:
               return _jvm_bridge_108();
            case 2108283805:
               throw null;
            default:
               throw null;
         }
      }

      private static StringsRequirement.Operation _native_api_77() {
         switch ((6436 * 6437 & 1) != 0 ? -1005795545 : 1121421070) {
            case -1005795545:
               throw null;
            case 1121421070:
               return _jvm_bridge_109();
            default:
               throw null;
         }
      }

      private static StringsRequirement.Operation _native_api_78() {
         switch ((3875 * 3876 & 1) != 0 ? 1438773771 : -884177933) {
            case -884177933:
               return _jvm_bridge_110();
            case 1438773771:
               throw null;
            default:
               throw null;
         }
      }

      private static StringsRequirement.Operation _native_api_79() {
         switch ((6867 * 6868 & 1) != 0 ? -1071951389 : -1904108669) {
            case -1904108669:
               return _jvm_bridge_111();
            case -1071951389:
               throw null;
            default:
               throw null;
         }
      }

      private static StringsRequirement.Operation _native_api_80() {
         switch ((9493 * 9494 & 1) != 0 ? -118796734 : -343041321) {
            case -343041321:
               return _jvm_bridge_112();
            case -118796734:
               throw null;
            default:
               throw null;
         }
      }

      private static StringsRequirement.Operation _native_api_81() {
         switch ((4166 * 4167 & 1) != 0 ? 1082169908 : -105288729) {
            case -105288729:
               return _jvm_bridge_113();
            case 1082169908:
               throw null;
            default:
               throw null;
         }
      }

      private static StringsRequirement.Operation _native_api_82() {
         switch ((9766 * 9767 & 1) != 0 ? 1250294207 : 155519223) {
            case 155519223:
               return _jvm_bridge_114();
            case 1250294207:
               throw null;
            default:
               throw null;
         }
      }

      private static boolean _native_api_83(String var0, String var1) {
         switch ((9602 * 9603 & 1) != 0 ? -1842908167 : 1286323493) {
            case -1842908167:
               throw null;
            case 1286323493:
               return var0.toLowerCase().contains(var1.toLowerCase());
            default:
               throw null;
         }
      }

      private static StringsRequirement.Operation[] _native_api_84() {
         switch ((3198 * 3199 & 1) != 0 ? -1423540511 : 707598124) {
            case -1423540511:
               throw null;
            case 707598124:
               StringsRequirement.Operation[] var10000 = new StringsRequirement.Operation[-240996530 ^ -240996538];
               var10000[603476751 ^ 603476751] = _jvm_bridge_115();
               var10000[-141426301 + 141426302] = _jvm_bridge_116();
               var10000[(43577576 ^ -43577574) + ((43577576 & -43577574) << 1)] = _jvm_bridge_117();
               var10000[-154955564 + 154955567] = _jvm_bridge_118();
               var10000[-116436066 + 116436070] = _jvm_bridge_119();
               var10000[(244438494 ^ -244438489) + ((244438494 & -244438489) << 1)] = _jvm_bridge_120();
               var10000[(77134247 ^ -77134241) + ((77134247 & -77134241) << 1)] = _jvm_bridge_121();
               var10000[(147274699 ^ -147274692) + ((147274699 & -147274692) << 1)] = _jvm_bridge_122();
               return var10000;
            default:
               throw null;
         }
      }

      private static Supplier _jvm_bridge_85() {
         return () -> _native_api_82();
      }

      private static Supplier _jvm_bridge_86() {
         return () -> _native_api_81();
      }

      private static Supplier _jvm_bridge_87() {
         return () -> _native_api_80();
      }

      private static Supplier _jvm_bridge_88() {
         return () -> _native_api_79();
      }

      private static Supplier _jvm_bridge_89() {
         return () -> _native_api_78();
      }

      private static Supplier _jvm_bridge_90() {
         return () -> _native_api_77();
      }

      private static Supplier _jvm_bridge_91() {
         return () -> _native_api_76();
      }

      private static Supplier _jvm_bridge_92() {
         return () -> _native_api_75();
      }

      private static BiPredicate _jvm_bridge_93() {
         return String::contains;
      }

      private static BiPredicate _jvm_bridge_94() {
         return (var0, var1) -> _native_api_83(var0, var1);
      }

      private static BiPredicate _jvm_bridge_95() {
         return String::equals;
      }

      private static BiPredicate _jvm_bridge_96() {
         return String::equalsIgnoreCase;
      }

      private static StringsRequirement.Operation[] _jvm_bridge_97() {
         return _f_141ba3();
      }

      private static Map _jvm_bridge_98() {
         return _f_720394();
      }

      private static Supplier _jvm_bridge_99() {
         return _lambda_bridge_26();
      }

      private static Supplier _jvm_bridge_100() {
         return _lambda_bridge_27();
      }

      private static Supplier _jvm_bridge_101() {
         return _lambda_bridge_28();
      }

      private static Supplier _jvm_bridge_102() {
         return _lambda_bridge_29();
      }

      private static Supplier _jvm_bridge_103() {
         return _lambda_bridge_30();
      }

      private static Supplier _jvm_bridge_104() {
         return _lambda_bridge_31();
      }

      private static Supplier _jvm_bridge_105() {
         return _lambda_bridge_32();
      }

      private static Supplier _jvm_bridge_106() {
         return _lambda_bridge_33();
      }

      private static StringsRequirement.Operation _jvm_bridge_107() {
         return _f_67c71f();
      }

      private static StringsRequirement.Operation _jvm_bridge_108() {
         return _f_39eefb();
      }

      private static StringsRequirement.Operation _jvm_bridge_109() {
         return _f_9e5d81();
      }

      private static StringsRequirement.Operation _jvm_bridge_110() {
         return _f_fcc29b();
      }

      private static StringsRequirement.Operation _jvm_bridge_111() {
         return _f_7ac542();
      }

      private static StringsRequirement.Operation _jvm_bridge_112() {
         return _f_8c2e46();
      }

      private static StringsRequirement.Operation _jvm_bridge_113() {
         return _f_813eab();
      }

      private static StringsRequirement.Operation _jvm_bridge_114() {
         return _f_dde047();
      }

      private static StringsRequirement.Operation _jvm_bridge_115() {
         return _f_c9c214();
      }

      private static StringsRequirement.Operation _jvm_bridge_116() {
         return _f_655c7d();
      }

      private static StringsRequirement.Operation _jvm_bridge_117() {
         return _f_b50025();
      }

      private static StringsRequirement.Operation _jvm_bridge_118() {
         return _f_ba7c86();
      }

      private static StringsRequirement.Operation _jvm_bridge_119() {
         return _f_d51277();
      }

      private static StringsRequirement.Operation _jvm_bridge_120() {
         return _f_a63eb();
      }

      private static StringsRequirement.Operation _jvm_bridge_121() {
         return _f_77bc4();
      }

      private static StringsRequirement.Operation _jvm_bridge_122() {
         return _f_b71fc2();
      }
   }
}
