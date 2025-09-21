package kotlin.reflect.jvm.internal.impl.descriptors.runtime.components;

import kotlin.jvm.internal.Intrinsics;

public final class ReflectJavaClassFinderKt {
   public static final Class<?> tryLoadClass(ClassLoader var0, String var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "fqName");

      try {
         var3 = Class.forName(var1, false, var0);
      } catch (ClassNotFoundException var2) {
         var3 = (Class)null;
      }

      return var3;
   }
}
