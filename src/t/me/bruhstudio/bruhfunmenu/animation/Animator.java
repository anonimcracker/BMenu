package t.me.bruhstudio.bruhfunmenu.animation;

import dev.by1337.yaml.YamlMap;
import dev.by1337.yaml.YamlValue;
import dev.by1337.yaml.codec.DataResult;
import dev.by1337.yaml.codec.YamlCodec;
import dev.by1337.yaml.codec.DataResult.ThrowingFunction;
import dev.by1337.yaml.codec.schema.JsonSchemaTypeBuilder;
import dev.by1337.yaml.codec.schema.SchemaType;
import dev.by1337.yaml.codec.schema.SchemaTypes;
import dev.by1337.yaml.codec.schema.SchemaTypes.Type;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import org.jetbrains.annotations.NotNull;
import t.me.bruhstudio.bruhfunmenu.animation.opcode.GotoAnimOpcode;
import t.me.bruhstudio.bruhfunmenu.animation.opcode.SoundAnimOpcode;
import t.me.bruhstudio.bruhfunmenu.menu.Menu;
import t.me.bruhstudio.bruhfunmenu.slot.SlotContent;

public class Animator {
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
   private int pos;
   private final Animator.AnimatorContext context;
   private static String[] _c_587085;
   private static byte[][] _b_c696ab;

   public Animator(Animator.AnimatorContext var1) {
      this.context = var1;
   }

   public void tick(SlotContent[] var1, Menu var2) {
      this._native_api_12(var1, var2);
   }

   public boolean advance(SlotContent[] var1, Menu var2) {
      return this._native_api_13(var1, var2);
   }

   public void forceEnd(SlotContent[] var1, Menu var2) {
      this._native_api_14(var1, var2);
   }

   public boolean isEnd() {
      return this._native_api_15();
   }

   public void setPos(int var1) {
      this._native_api_16(var1);
   }

   private static void _sec_e44ec4() {
   }

   static {
      _native_clinit_17();
   }

   private static String _str_8b644e(int var0, int var1) {
      String var2 = _c_587085[var0];
      switch (var2 != null ? 1678112020 : -1689989006) {
         case -1689989006:
            byte[] var3 = _b_c696ab[var0];
            byte[] var4 = new byte[var3.length];
            byte[] var5 = new byte[]{
               -113,
               28,
               28,
               -77,
               72,
               -35,
               -115,
               -62,
               -2,
               113,
               40,
               34,
               115,
               85,
               -36,
               -127,
               52,
               119,
               -73,
               -36,
               115,
               95,
               51,
               -43,
               73,
               -80,
               -8,
               83,
               44,
               -60,
               105,
               -111
            };
            int var6 = 0;

            while (true) {
               switch (var6 < var3.length ? 1756018947 : -1727130296) {
                  case -1727130296:
                     String var7 = new String(var4, StandardCharsets.UTF_8);
                     _c_587085[var0] = var7;
                     return var7;
                  case 1756018947:
                     var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                     var6++;
                     switch (-788439129) {
                        case -788439129:
                           continue;
                        default:
                           throw null;
                     }
                  default:
                     throw null;
               }
            }
         case 1678112020:
            return var2;
         default:
            throw null;
      }
   }

   private static void _str_chunk_0() {
      _b_c696ab[0] = new byte[]{-69, -27, -101, -27, 63, 49, 1, -104, -123, -45, -94, 117, 29, -67};
      _b_c696ab[1] = new byte[]{-105, 111, -80, 119, 72, -86, 117, 6, -26, 23, -107, -24, 119, 46, 112, 85, 98, 3, 14, 24, 105, 56, -103, 29};
      _b_c696ab[2] = new byte[]{-117, 117, -31, -55, 15, -90, 102, -70, -89};
      _b_c696ab[3] = new byte[]{-5, -51, 62, 63, 115, 1, -84};
      _b_c696ab[4] = new byte[]{-3, -44, 65, -103, 46};
      _b_c696ab[5] = new byte[]{-109, -32, -99, -1, 84, 32};
   }

   private void _native_api_12(SlotContent[] var1, Menu var2) {
      switch ((8829 * 8830 & 1) != 0 ? 951833262 : 1112850625) {
         case 951833262:
            throw null;
         case 1112850625:
            _jvm_bridge_18(this, var1, var2);
            return;
         default:
            throw null;
      }
   }

   private boolean _native_api_13(SlotContent[] var1, Menu var2) {
      switch ((7070 * 7071 & 1) != 0 ? -1580768573 : -683119432) {
         case -1580768573:
            throw null;
         case -683119432:
            Map var10000 = this.context.framePosToFrames;
            int var10001 = this.pos;
            this.pos += (195417611 ^ -195417610) + ((195417611 & -195417610) << 1);
            List var3 = (List)var10000.get(var10001);
            switch (var3 == null ? 1730925865 : 1974386490) {
               case 1730925865:
                  return ((-1857212155 ^ -1857212155) != 0);
               case 1974386490:
                  Iterator var4 = var3.iterator();

                  while (true) {
                     switch (var4.hasNext() ? -1117825200 : -1293395091) {
                        case -1293395091:
                           return ((-1340016904 ^ -1340016903) != 0);
                        case -1117825200:
                           Animator.Frame var5 = (Animator.Frame)var4.next();
                           _jvm_bridge_19(var5, var1, var2, this);
                           switch (-505942682) {
                              case -505942682:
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
         default:
            throw null;
      }
   }

   private void _native_api_14(SlotContent[] var1, Menu var2) {
      int var3 = switch ((7351 * 7352 & 1) != 0 ? -2058331605 : -193009522) {
         case -2058331605 -> throw null;
         case -193009522 -> this.pos;
         default -> throw null;
      };

      while (true) {
         switch (var3 <= this.context.maxTick ? 1457997057 : -130103669) {
            case -130103669:
               this.pos = var3;
               return;
            case 1457997057:
               List var4 = this.context.framePosToFrames.get(var3++);
               label57:
               switch (var4 != null ? 2013482042 : 262076563) {
                  case 262076563:
                     break;
                  case 2013482042:
                     Iterator var5 = var4.iterator();

                     while (true) {
                        switch (var5.hasNext() ? -1129889906 : -63076253) {
                           case -1129889906:
                              Animator.Frame var6 = (Animator.Frame)var5.next();
                              _jvm_bridge_20(var6, var1, var2, this);
                              switch (-1465093071) {
                                 case -1465093071:
                                    continue;
                                 default:
                                    throw null;
                              }
                           case -63076253:
                              break label57;
                           default:
                              throw null;
                        }
                     }
                  default:
                     throw null;
               }

               switch (-1094936010) {
                  case -1094936010:
                     continue;
                  default:
                     throw null;
               }
            default:
               throw null;
         }
      }
   }

   private boolean _native_api_15() {
      switch ((4392 * 4393 & 1) != 0 ? 1749931291 : 398670960) {
         case 398670960:
            return ((switch (this.pos - (219774307 ^ 219774306) >= this.context.maxTick ? 1996089543 : -1357678748) {
               case -1357678748 -> (205351552 ^ -205351552) + ((205351552 & -205351552) << 1);
               case 1996089543 -> {
                  yield -823407321 ^ -823407322;
                  switch (571429526) {
                     case 571429526:
                     default:
                        throw null;
                  }
               }
               default -> throw null;
            }) != 0);
         case 1749931291:
            throw null;
         default:
            throw null;
      }
   }

   private void _native_api_16(int var1) {
      switch ((3204 * 3205 & 1) != 0 ? -466239145 : -236358765) {
         case -466239145:
            throw null;
         case -236358765:
            this.pos = var1;
            return;
         default:
            throw null;
      }
   }

   private static void _native_clinit_17() {
      _c_587085 = new String[6];
      _b_c696ab = new byte[6][];
      _str_chunk_0();
      _sec_e44ec4();
   }

   private static boolean _jvm_bridge_18(Animator var0, SlotContent[] var1, Menu var2) {
      return var0.advance(var1, var2);
   }

   private static void _jvm_bridge_19(Animator.Frame var0, SlotContent[] var1, Menu var2, Animator var3) {
      var0.apply(var1, var2, var3);
   }

   private static void _jvm_bridge_20(Animator.Frame var0, SlotContent[] var1, Menu var2, Animator var3) {
      var0.safeApply(var1, var2, var3);
   }

   public static class AnimatorContext {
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
      public static YamlCodec<Animator.AnimatorContext> CODEC = new Animator.AnimatorContext.CodecImpl();
      private final List<Animator.Frame> frames;
      private final Map<Integer, List<Animator.Frame>> framePosToFrames;
      private int maxTick;
      private static String[] _c_ef22f3 = new String[6];
      private static byte[][] _b_431d9d = new byte[6][];

      public AnimatorContext(List<Animator.Frame> var1) {
         this.frames = var1;
         this.framePosToFrames = new HashMap<>();

         for (Animator.Frame var3 : var1) {
            this.framePosToFrames.computeIfAbsent(var3.frame, _lambda_bridge_7()).add(var3);
            this.maxTick = Math.max(this.maxTick, var3.frame);
         }
      }

      public void merge(Animator.AnimatorContext var1) {
         this._native_api_15(var1);
      }

      public Animator createAnimator() {
         return this._native_api_16();
      }

      public Set<String> itemIds() {
         return this._native_api_17();
      }

      static {
         _str_chunk_0();
         _sec_fe8514();
      }

      private static Function _lambda_bridge_7() {
         return _jvm_bridge_20();
      }

      private static Function _lambda_bridge_8() {
         return _jvm_bridge_21();
      }

      private static Consumer _lambda_bridge_9(Set var0) {
         return _jvm_bridge_22(var0);
      }

      private static void _sec_fe8514() {
      }

      private static String _str_78f2e3(int var0, int var1) {
         String var2 = _c_ef22f3[var0];
         switch (var2 != null ? -467749854 : -526758037) {
            case -526758037:
               byte[] var3 = _b_431d9d[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  -45,
                  119,
                  -96,
                  41,
                  -8,
                  80,
                  127,
                  -53,
                  81,
                  -93,
                  -105,
                  -66,
                  -53,
                  -11,
                  -11,
                  15,
                  10,
                  -53,
                  -9,
                  -61,
                  -67,
                  101,
                  -39,
                  20,
                  -68,
                  -47,
                  26,
                  96,
                  -18,
                  -52,
                  -53,
                  -2
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? -755365071 : -171854880) {
                     case -755365071:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (-191750263) {
                           case -191750263:
                              continue;
                           default:
                              throw null;
                        }
                     case -171854880:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_ef22f3[var0] = var7;
                        return var7;
                     default:
                        throw null;
                  }
               }
            case -467749854:
               return var2;
            default:
               throw null;
         }
      }

      private static void _str_chunk_0() {
         _b_431d9d[0] = new byte[]{-110, -6, -84, 28, -6, -56, 120, -14, 95, 117, -106, -118, -48, 105};
         _b_431d9d[1] = new byte[]{-31, 92, -120, -114, -46, 127, 3, 108, 99, -99, -82, 23, -27, -42, -35, -72, 118, -25, -54, 100, -115, 90, -9, -65};
         _b_431d9d[2] = new byte[]{-118, -66, -44, 48, -30, -117, 29, -48, 85};
         _b_431d9d[3] = new byte[]{-73, 54, 10, -58, -45, 28, -42};
         _b_431d9d[4] = new byte[]{54, -19, 117, 96, 9};
         _b_431d9d[5] = new byte[]{-9, -20, -86, 6, -36, -54};
      }

      private void _native_api_15(Animator.AnimatorContext var1) {
         switch ((2638 * 2639 & 1) != 0 ? 1152563398 : 65316408) {
            case 65316408:
               this.frames.addAll(var1.frames);
               this.maxTick = Math.max(this.maxTick, var1.maxTick);
               this.framePosToFrames.clear();
               Iterator var2 = this.frames.iterator();

               while (true) {
                  switch (var2.hasNext() ? 281327452 : -649640828) {
                     case -649640828:
                        return;
                     case 281327452:
                        Animator.Frame var3 = (Animator.Frame)var2.next();
                        this.framePosToFrames.computeIfAbsent(var3.frame, _jvm_bridge_23()).add(var3);
                        this.maxTick = Math.max(this.maxTick, var3.frame);
                        switch (-1232256331) {
                           case -1232256331:
                              continue;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               }
            case 1152563398:
               throw null;
            default:
               throw null;
         }
      }

      private Animator _native_api_16() {
         switch ((7633 * 7634 & 1) != 0 ? 136984366 : -1310313576) {
            case -1310313576:
               return new Animator(this);
            case 136984366:
               throw null;
            default:
               throw null;
         }
      }

      private Set<String> _native_api_17() {
         switch ((4970 * 4971 & 1) != 0 ? 381368960 : 956376551) {
            case 381368960:
               throw null;
            case 956376551:
               HashSet var1 = new HashSet();
               Iterator var2 = this.frames.iterator();

               label44:
               while (true) {
                  switch (var2.hasNext() ? -1478136745 : -1054171067) {
                     case -1478136745:
                        Animator.Frame var3 = (Animator.Frame)var2.next();
                        Iterator var4 = var3.opcodes.iterator();

                        while (true) {
                           switch (var4.hasNext() ? -232827143 : 1319817534) {
                              case -232827143:
                                 FrameOpcode var5 = (FrameOpcode)var4.next();
                                 Objects.requireNonNull(var1);
                                 var5.visitItemIds(_jvm_bridge_24(var1));
                                 switch (-601546451) {
                                    case -601546451:
                                       continue;
                                    default:
                                       throw null;
                                 }
                              case 1319817534:
                                 switch (1055047450) {
                                    case 1055047450:
                                       continue label44;
                                    default:
                                       throw null;
                                 }
                              default:
                                 throw null;
                           }
                        }
                     case -1054171067:
                        return var1;
                     default:
                        throw null;
                  }
               }
            default:
               throw null;
         }
      }

      private static List _native_api_18(Integer var0) {
         switch ((1035 * 1036 & 1) != 0 ? -1225201394 : -1411340079) {
            case -1411340079:
               return new ArrayList();
            case -1225201394:
               throw null;
            default:
               throw null;
         }
      }

      private static List _native_api_19(Integer var0) {
         switch ((7704 * 7705 & 1) != 0 ? 892474339 : -427033711) {
            case -427033711:
               return new ArrayList();
            case 892474339:
               throw null;
            default:
               throw null;
         }
      }

      private static Function _jvm_bridge_20() {
         return var0 -> _native_api_19(var0);
      }

      private static Function _jvm_bridge_21() {
         return var0 -> _native_api_18(var0);
      }

      private static Consumer _jvm_bridge_22(Set var0) {
         return var0::add;
      }

      private static Function _jvm_bridge_23() {
         return _lambda_bridge_8();
      }

      private static Consumer _jvm_bridge_24(Set var0) {
         return _lambda_bridge_9(var0);
      }

      private static class CodecImpl implements YamlCodec<Animator.AnimatorContext> {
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
         private final SchemaType schemaType = Animator.Frame.SCHEMA_TYPE.listOf();
         private static final YamlCodec<List<YamlMap>> YAML_MAP_LIST = YamlCodec.YAML_MAP.listOf();
         private static String[] _c_9ae65d = new String[6];
         private static byte[][] _b_47b12 = new byte[6][];

         public DataResult<Animator.AnimatorContext> decode(YamlValue var1) {
            return this._native_api_23(var1);
         }

         public YamlValue encode(Animator.AnimatorContext var1) {
            return this._native_api_24(var1);
         }

         @NotNull
         public SchemaType schema() {
            return this._native_api_25();
         }

         static {
            _str_chunk_0();
            _sec_906549();
         }

         private static ThrowingFunction _lambda_bridge_11() {
            return _jvm_bridge_32();
         }

         private static Predicate _lambda_bridge_12() {
            return _jvm_bridge_33();
         }

         private static Function _lambda_bridge_13() {
            return _jvm_bridge_34();
         }

         private static Function _lambda_bridge_14() {
            return _jvm_bridge_35();
         }

         private static ThrowingFunction _lambda_bridge_15(StringBuilder var0) {
            return _jvm_bridge_36(var0);
         }

         private static void _sec_906549() {
         }

         private static YamlCodec _f_c7ae7b() {
            return YAML_MAP_LIST;
         }

         private static YamlCodec _f_2269b0() {
            return YAML_MAP_LIST;
         }

         private static YamlCodec _f_d35a29() {
            return INT;
         }

         private static String _str_116302(int var0, int var1) {
            String var2 = _c_9ae65d[var0];
            switch (var2 != null ? 471383069 : 124812063) {
               case 124812063:
                  byte[] var3 = _b_47b12[var0];
                  byte[] var4 = new byte[var3.length];
                  byte[] var5 = new byte[]{
                     -58,
                     -25,
                     -110,
                     6,
                     118,
                     -106,
                     -44,
                     -103,
                     57,
                     51,
                     43,
                     -86,
                     -49,
                     57,
                     84,
                     50,
                     -65,
                     92,
                     -49,
                     81,
                     -86,
                     -79,
                     -100,
                     127,
                     -41,
                     106,
                     -120,
                     58,
                     4,
                     -58,
                     -24,
                     90
                  };
                  int var6 = 0;

                  while (true) {
                     switch (var6 < var3.length ? 631376488 : -1219502391) {
                        case -1219502391:
                           String var7 = new String(var4, StandardCharsets.UTF_8);
                           _c_9ae65d[var0] = var7;
                           return var7;
                        case 631376488:
                           var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                           var6++;
                           switch (-231553787) {
                              case -231553787:
                                 continue;
                              default:
                                 throw null;
                           }
                        default:
                           throw null;
                     }
                  }
               case 471383069:
                  return var2;
               default:
                  throw null;
            }
         }

         private static void _str_chunk_0() {
            _b_47b12[0] = new byte[]{50, 118, 44, 79, -63, 18, 97, -36, -126, -7, -104, -30, 97, -71};
            _b_47b12[1] = new byte[]{-113, 9, 9, -35, 39, 124, 27, 66, 112, -56, -95, 127, -102, -33, -49, -7, -72, -75, 65, -118, -31, 75, 1, -88};
            _b_47b12[2] = new byte[]{-88, -92, 88, 99, 91, -57, 8, -2, 10};
            _b_47b12[3] = new byte[]{14, 16, 118, -107, -15, 108, 51};
            _b_47b12[4] = new byte[]{105, 65, -11, 51, -51};
            _b_47b12[5] = new byte[]{-98, 44, 43, 85, 46, 92};
         }

         private DataResult<Animator.AnimatorContext> _native_api_23(YamlValue var1) {
            switch ((9506 * 9507 & 1) != 0 ? -2059388422 : 1230698099) {
               case -2059388422:
                  throw null;
               case 1230698099:
                  return _jvm_bridge_38(var1, _jvm_bridge_37()).flatMap(_jvm_bridge_39());
               default:
                  throw null;
            }
         }

         private YamlValue _native_api_24(Animator.AnimatorContext var1) {
            switch ((9785 * 9786 & 1) != 0 ? 427116188 : -452311042) {
               case -452311042:
                  ArrayList var2 = new ArrayList();
                  Iterator var3 = var1.frames.iterator();

                  while (true) {
                     switch (var3.hasNext() ? -2079578783 : -1487206171) {
                        case -2079578783:
                           Animator.Frame var4 = (Animator.Frame)var3.next();
                           YamlMap var5 = new YamlMap();
                           _jvm_bridge_40(
                              var5,
                              new String(new char[]{(char)(22213 ^ 22193), (char)('\ueef1' ^ '\uee98'), (char)(24383 ^ 24412), (char)('銼' ^ '鋗')}),
                              var4.frame
                           );
                           _jvm_bridge_44(
                              var5,
                              new String(
                                 new char[]{
                                    (char)(31875 ^ 31980),
                                    (char)('\ue3ad' ^ '\ue3dd'),
                                    (char)('輯' ^ '轌'),
                                    (char)(6181 ^ 6218),
                                    (char)(30636 ^ 30664),
                                    (char)('\ud975' ^ '\ud910'),
                                    (char)(4263 ^ 4308)
                                 }
                              ),
                              (Map)var4.opcodes.stream().filter(_jvm_bridge_41()).collect(Collectors.toMap(_jvm_bridge_42(), _jvm_bridge_43())),
                              FrameOpcodes.FRAMES_CODEC
                           );
                           var2.add(_jvm_bridge_45(var5));
                           switch (1728499400) {
                              case 1728499400:
                                 continue;
                              default:
                                 throw null;
                           }
                        case -1487206171:
                           return _jvm_bridge_46(var2);
                        default:
                           throw null;
                     }
                  }
               case 427116188:
                  throw null;
               default:
                  throw null;
            }
         }

         private SchemaType _native_api_25() {
            switch ((8419 * 8420 & 1) != 0 ? 1171806959 : 1860756231) {
               case 1171806959:
                  throw null;
               case 1860756231:
                  return this.schemaType;
               default:
                  throw null;
            }
         }

         private YamlValue _native_api_26(Object var1) {
            switch ((8948 * 8949 & 1) != 0 ? 1821953902 : 189940230) {
               case 189940230:
                  return _jvm_bridge_47(this, (Animator.AnimatorContext)var1);
               case 1821953902:
                  throw null;
               default:
                  throw null;
            }
         }

         private static FrameOpcode _native_api_27(FrameOpcode var0) {
            switch ((8627 * 8628 & 1) != 0 ? 1195955334 : 1747212373) {
               case 1195955334:
                  throw null;
               case 1747212373:
                  return var0;
               default:
                  throw null;
            }
         }

         private static String _native_api_28(FrameOpcode var0) {
            switch ((1867 * 1868 & 1) != 0 ? 1302707534 : 1783687193) {
               case 1302707534:
                  throw null;
               case 1783687193:
                  return _jvm_bridge_48(var0.type());
               default:
                  throw null;
            }
         }

         private static boolean _native_api_29(FrameOpcode var0) {
            switch ((6760 * 6761 & 1) != 0 ? 1654791093 : 1330956088) {
               case 1330956088:
                  return ((switch (var0.type() != null ? 677874524 : -1595962684) {
                     case -1595962684 -> -73218617 + 73218617;
                     case 677874524 -> {
                        yield 943467392 ^ 943467393;
                        switch (-1758857590) {
                           case -1758857590:
                           default:
                              throw null;
                        }
                     }
                     default -> throw null;
                  }) != 0);
               case 1654791093:
                  throw null;
               default:
                  throw null;
            }
         }

         private static DataResult _native_api_30(List var0) {
            switch ((9592 * 9593 & 1) != 0 ? -1290850722 : -1301454739) {
               case -1301454739:
                  ArrayList var1 = new ArrayList();
                  int var2 = (94835016 ^ -94835016) + ((94835016 & -94835016) << 1);
                  StringBuilder var3 = new StringBuilder();
                  Iterator var4 = var0.iterator();

                  while (true) {
                     switch (var4.hasNext() ? 1845929640 : 681357048) {
                        case 681357048:
                           switch (!var3.isEmpty() ? -230545344 : 1166227212) {
                              case -230545344:
                                 var3.setLength(var3.length() - (-141917074 + 141917075));
                                 return _jvm_bridge_56(var3.toString()).partial(new Animator.AnimatorContext(var1));
                              case 1166227212:
                                 return _jvm_bridge_57(new Animator.AnimatorContext(var1));
                              default:
                                 throw null;
                           }
                        case 1845929640:
                           YamlMap var5 = (YamlMap)var4.next();
                           List var6 = (List)_jvm_bridge_51(
                                 _jvm_bridge_49(
                                    var5,
                                    new String(
                                       new char[]{
                                          (char)(13456 ^ 13567),
                                          (char)(19690 ^ 19610),
                                          (char)('\uaac7' ^ 'ꪤ'),
                                          (char)(21041 ^ 21086),
                                          (char)(16744 ^ 16652),
                                          (char)(5690 ^ 5727),
                                          (char)(23403 ^ 23320)
                                       }
                                    )
                                 ),
                                 _jvm_bridge_50(),
                                 List.of()
                              )
                              .mapValue(_jvm_bridge_52(var3))
                              .result();
                           int var7 = (Integer)_jvm_bridge_55(
                                 _jvm_bridge_53(
                                    var5, new String(new char[]{(char)(7585 ^ 7637), (char)('\ue734' ^ '\ue75d'), (char)('쯫' ^ '쮈'), (char)(5090 ^ 5001)})
                                 ),
                                 _jvm_bridge_54(),
                                 ++var2
                              )
                              .getOrThrow();
                           var2 = var7;
                           var1.add(new Animator.Frame(var7, var6));
                           switch (-1734589783) {
                              case -1734589783:
                                 continue;
                              default:
                                 throw null;
                           }
                        default:
                           throw null;
                     }
                  }
               case -1290850722:
                  throw null;
               default:
                  throw null;
            }
         }

         private static List _native_api_31(StringBuilder var0, List var1) {
            switch ((9994 * 9995 & 1) != 0 ? 1682721071 : -26035534) {
               case -26035534:
                  ArrayList var2 = new ArrayList();
                  Iterator var3 = var1.iterator();

                  while (true) {
                     switch (var3.hasNext() ? -1589908696 : 2018419492) {
                        case -1589908696:
                           YamlMap var4 = (YamlMap)var3.next();
                           DataResult var5 = FrameOpcodes.FRAMES_CODEC.decode(_jvm_bridge_58(var4));
                           switch (var5.hasError() ? -654089795 : 2045558863) {
                              case -654089795:
                                 var0.append(var5.error()).append(new String(new char[]{(char)(31658 ^ 31648)}));
                              case 2045558863:
                                 break;
                              default:
                                 throw null;
                           }

                           switch (var5.hasResult() ? -748573524 : 1367417385) {
                              case -748573524:
                                 var2.addAll(((Map)var5.result()).values());
                              case 1367417385:
                                 break;
                              default:
                                 throw null;
                           }

                           switch (167253233) {
                              case 167253233:
                                 continue;
                              default:
                                 throw null;
                           }
                        case 2018419492:
                           return var2;
                        default:
                           throw null;
                     }
                  }
               case 1682721071:
                  throw null;
               default:
                  throw null;
            }
         }

         private static ThrowingFunction _jvm_bridge_32() {
            return var0 -> _native_api_30(var0);
         }

         private static Predicate _jvm_bridge_33() {
            return var0 -> _native_api_29(var0);
         }

         private static Function _jvm_bridge_34() {
            return var0 -> _native_api_28(var0);
         }

         private static Function _jvm_bridge_35() {
            return var0 -> _native_api_27(var0);
         }

         private static ThrowingFunction _jvm_bridge_36(StringBuilder var0) {
            return var1 -> _native_api_31(var0, var1);
         }

         private static YamlCodec _jvm_bridge_37() {
            return _f_c7ae7b();
         }

         private static DataResult _jvm_bridge_38(YamlValue var0, YamlCodec var1) {
            return var0.decode(var1);
         }

         private static ThrowingFunction _jvm_bridge_39() {
            return _lambda_bridge_11();
         }

         private static void _jvm_bridge_40(YamlMap var0, String var1, Object var2) {
            var0.set(var1, var2);
         }

         private static Predicate _jvm_bridge_41() {
            return _lambda_bridge_12();
         }

         private static Function _jvm_bridge_42() {
            return _lambda_bridge_13();
         }

         private static Function _jvm_bridge_43() {
            return _lambda_bridge_14();
         }

         private static void _jvm_bridge_44(YamlMap var0, String var1, Object var2, YamlCodec var3) {
            var0.set(var1, var2, var3);
         }

         private static LinkedHashMap _jvm_bridge_45(YamlMap var0) {
            return var0.getRaw();
         }

         private static YamlValue _jvm_bridge_46(Object var0) {
            return YamlValue.wrap(var0);
         }

         private static YamlValue _jvm_bridge_47(Animator.AnimatorContext.CodecImpl var0, Animator.AnimatorContext var1) {
            return var0.encode(var1);
         }

         private static String _jvm_bridge_48(FrameOpcodes var0) {
            return var0.getId();
         }

         private static YamlValue _jvm_bridge_49(YamlMap var0, String var1) {
            return var0.get(var1);
         }

         private static YamlCodec _jvm_bridge_50() {
            return _f_2269b0();
         }

         private static DataResult _jvm_bridge_51(YamlValue var0, YamlCodec var1, Object var2) {
            return var0.decode(var1, var2);
         }

         private static ThrowingFunction _jvm_bridge_52(StringBuilder var0) {
            return _lambda_bridge_15(var0);
         }

         private static YamlValue _jvm_bridge_53(YamlMap var0, String var1) {
            return var0.get(var1);
         }

         private static YamlCodec _jvm_bridge_54() {
            return _f_d35a29();
         }

         private static DataResult _jvm_bridge_55(YamlValue var0, YamlCodec var1, Object var2) {
            return var0.decode(var1, var2);
         }

         private static DataResult _jvm_bridge_56(String var0) {
            return DataResult.error(var0);
         }

         private static DataResult _jvm_bridge_57(Object var0) {
            return DataResult.success(var0);
         }

         private static YamlValue _jvm_bridge_58(Object var0) {
            return YamlValue.wrap(var0);
         }
      }
   }

   public static class Frame {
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
      public static final SchemaType SCHEMA_TYPE = JsonSchemaTypeBuilder.create()
         .type(Type.OBJECT)
         .properties(_str_8a0352(0, 1855081705), SchemaTypes.INT)
         .properties(_str_8a0352(1, -257493326), FrameOpcodes.FRAMES_CODEC.listOf().schema())
         .required(new String[]{_str_8a0352(1, -257493326)})
         .build();
      private final int frame;
      private final List<FrameOpcode> opcodes;
      private static String[] _c_c6ab00 = new String[8];
      private static byte[][] _b_ddb51e = new byte[8][];

      public Frame(int var1, List<FrameOpcode> var2) {
         this.frame = var1;
         this.opcodes = var2;
      }

      public void apply(SlotContent[] var1, Menu var2, Animator var3) {
         this._native_api_7(var1, var2, var3);
      }

      public void safeApply(SlotContent[] var1, Menu var2, Animator var3) {
         this._native_api_8(var1, var2, var3);
      }

      static {
         _str_chunk_0();
         _sec_6448ce();
      }

      private static void _sec_6448ce() {
      }

      private static String _str_8a0352(int var0, int var1) {
         String var2 = _c_c6ab00[var0];
         switch (var2 != null ? 1628740780 : 151195076) {
            case 151195076:
               byte[] var3 = _b_ddb51e[var0];
               byte[] var4 = new byte[var3.length];
               byte[] var5 = new byte[]{
                  -76,
                  74,
                  -56,
                  64,
                  -4,
                  118,
                  81,
                  18,
                  -69,
                  92,
                  103,
                  -14,
                  -72,
                  -36,
                  30,
                  118,
                  -43,
                  72,
                  -38,
                  -39,
                  -43,
                  -25,
                  -124,
                  70,
                  85,
                  94,
                  -101,
                  -102,
                  87,
                  -67,
                  33,
                  79
               };
               int var6 = 0;

               while (true) {
                  switch (var6 < var3.length ? 1653474022 : 866930624) {
                     case 866930624:
                        String var7 = new String(var4, StandardCharsets.UTF_8);
                        _c_c6ab00[var0] = var7;
                        return var7;
                     case 1653474022:
                        var4[var6] = (byte)(var3[var6] ^ var1 >>> var6 % 4 * 8 ^ var5[var6 % 32]);
                        var6++;
                        switch (359411278) {
                           case 359411278:
                              continue;
                           default:
                              throw null;
                        }
                     default:
                        throw null;
                  }
               }
            case 1628740780:
               return var2;
            default:
               throw null;
         }
      }

      private static void _str_chunk_0() {
         _b_ddb51e[0] = new byte[]{41, 111, 57, 69};
         _b_ddb51e[1] = new byte[]{105, -52, 13, -33, 42, -27, -124};
         _b_ddb51e[2] = new byte[]{76, -48, 80, 119, 71, -7, -62, 41, 12, -99, -14, -60, 26, 87};
         _b_ddb51e[3] = new byte[]{47, 66, -124, -99, 127, 122, 73, -49, 32, 65, 58, 33, 63, -36, 82, -69, 0, 71, -125, 4, 76, -5, -50, -105};
         _b_ddb51e[4] = new byte[]{-123, 67, -10, 35, -114, 109, 121, 115, -41};
         _b_ddb51e[5] = new byte[]{-64, -45, 40, 92, -57, -30, -78};
         _b_ddb51e[6] = new byte[]{97, 74, 117, -6, 61};
         _b_ddb51e[7] = new byte[]{-26, 22, -86, 21, -82, 43};
      }

      private void _native_api_7(SlotContent[] var1, Menu var2, Animator var3) {
         switch ((2056 * 2057 & 1) != 0 ? 812447157 : 1916885310) {
            case 812447157:
               throw null;
            case 1916885310:
               Iterator var4 = this.opcodes.iterator();

               while (true) {
                  switch (var4.hasNext() ? -1862790949 : -1058955964) {
                     case -1862790949:
                        FrameOpcode var5 = (FrameOpcode)var4.next();
                        var5.apply(var1, var2, var3);
                        switch (-166904379) {
                           case -166904379:
                              continue;
                           default:
                              throw null;
                        }
                     case -1058955964:
                        return;
                     default:
                        throw null;
                  }
               }
            default:
               throw null;
         }
      }

      private void _native_api_8(SlotContent[] var1, Menu var2, Animator var3) {
         switch ((973 * 974 & 1) != 0 ? -803629979 : 1223170342) {
            case -803629979:
               throw null;
            case 1223170342:
               Iterator var4 = this.opcodes.iterator();

               while (true) {
                  switch (var4.hasNext() ? -536705240 : 1727246450) {
                     case -536705240:
                        FrameOpcode var5 = (FrameOpcode)var4.next();
                        switch (!(var5 instanceof GotoAnimOpcode) ? 501178354 : 1996875838) {
                           case 501178354:
                              switch (!(var5 instanceof SoundAnimOpcode) ? -1976000370 : 377677675) {
                                 case -1976000370:
                                    var5.apply(var1, var2, var3);
                                 case 377677675:
                                    break;
                                 default:
                                    throw null;
                              }
                           case 1996875838:
                              switch (-1549793850) {
                                 case -1549793850:
                                    continue;
                                 default:
                                    throw null;
                              }
                           default:
                              throw null;
                        }
                     case 1727246450:
                        return;
                     default:
                        throw null;
                  }
               }
            default:
               throw null;
         }
      }
   }
}
