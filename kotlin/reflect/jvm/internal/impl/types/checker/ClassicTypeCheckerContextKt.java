package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.jvm.internal.Reflection;

public final class ClassicTypeCheckerContextKt {
   private static final String errorMessage(Object var0) {
      StringBuilder var1 = new StringBuilder();
      var1.append("ClassicTypeCheckerContext couldn't handle ");
      var1.append(Reflection.getOrCreateKotlinClass(var0.getClass()));
      var1.append(' ');
      var1.append(var0);
      return var1.toString();
   }
}
