package t.me.bruhstudio.bruhfunmenu.yaml.codec;

import dev.by1337.yaml.YamlMap;
import dev.by1337.yaml.YamlValue;
import java.util.function.Predicate;

public interface YamlTester extends Predicate<YamlValue> {
   YamlTester IF_MAP = YamlValue::isMap;
   YamlTester IF_LIST = YamlValue::isList;
   YamlTester IF_PRIMITIVE = YamlValue::isPrimitive;

   boolean test(YamlValue var1);

   static YamlTester ifKey(String... var0) {
      return var1 -> {
         if (var1.isMap()) {
            YamlMap var2 = (YamlMap)var1.asYamlMap().result();
            if (var2 == null) {
               return false;
            }

            for (String var6 : var0) {
               if (var2.has(var6)) {
                  return true;
               }
            }
         }

         return false;
      };
   }
}
