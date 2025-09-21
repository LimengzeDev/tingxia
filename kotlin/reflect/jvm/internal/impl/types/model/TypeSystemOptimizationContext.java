package kotlin.reflect.jvm.internal.impl.types.model;

import kotlin.jvm.internal.Intrinsics;

public interface TypeSystemOptimizationContext {
   boolean identicalArguments(SimpleTypeMarker var1, SimpleTypeMarker var2);

   public static final class DefaultImpls {
      public static boolean identicalArguments(TypeSystemOptimizationContext var0, SimpleTypeMarker var1, SimpleTypeMarker var2) {
         Intrinsics.checkNotNullParameter(var0, "this");
         Intrinsics.checkNotNullParameter(var1, "a");
         Intrinsics.checkNotNullParameter(var2, "b");
         return false;
      }
   }
}
