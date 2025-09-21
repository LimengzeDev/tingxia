package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

final class Java8ParameterNamesLoader {
   public static final Java8ParameterNamesLoader INSTANCE = new Java8ParameterNamesLoader();
   private static Java8ParameterNamesLoader.Cache cache;

   private Java8ParameterNamesLoader() {
   }

   public final Java8ParameterNamesLoader.Cache buildCache(Member var1) {
      Intrinsics.checkNotNullParameter(var1, "member");
      Class var4 = var1.getClass();

      Method var2;
      try {
         var2 = var4.getMethod("getParameters");
      } catch (NoSuchMethodException var3) {
         return new Java8ParameterNamesLoader.Cache(null, null);
      }

      return new Java8ParameterNamesLoader.Cache(
         var2, ReflectClassUtilKt.getSafeClassLoader(var4).loadClass("java.lang.reflect.Parameter").getMethod("getName")
      );
   }

   public final List<String> loadParameterNames(Member var1) {
      Intrinsics.checkNotNullParameter(var1, "member");
      Java8ParameterNamesLoader.Cache var5 = cache;
      Java8ParameterNamesLoader.Cache var4 = var5;
      if (var5 == null) {
         var4 = this.buildCache(var1);
         cache = var4;
      }

      Method var10 = var4.getGetParameters();
      if (var10 == null) {
         return null;
      } else {
         Method var9 = var4.getGetName();
         if (var9 == null) {
            return null;
         } else {
            Object var7 = var10.invoke(var1);
            Objects.requireNonNull(var7, "null cannot be cast to non-null type kotlin.Array<*>");
            Object[] var6 = (Object[])var7;
            Collection var11 = new ArrayList(var6.length);
            int var3 = var6.length;

            for (int var2 = 0; var2 < var3; var2++) {
               var7 = var9.invoke(var6[var2]);
               Objects.requireNonNull(var7, "null cannot be cast to non-null type kotlin.String");
               var11.add((String)var7);
            }

            return (List<String>)var11;
         }
      }
   }

   public static final class Cache {
      private final Method getName;
      private final Method getParameters;

      public Cache(Method var1, Method var2) {
         this.getParameters = var1;
         this.getName = var2;
      }

      public final Method getGetName() {
         return this.getName;
      }

      public final Method getGetParameters() {
         return this.getParameters;
      }
   }
}
