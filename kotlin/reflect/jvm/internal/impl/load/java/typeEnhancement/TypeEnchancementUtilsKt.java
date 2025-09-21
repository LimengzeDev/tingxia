package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.JvmAnnotationNames;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.types.TypeSystemCommonBackendContext;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;

public final class TypeEnchancementUtilsKt {
   public static final JavaTypeQualifiers createJavaTypeQualifiers(NullabilityQualifier var0, MutabilityQualifier var1, boolean var2, boolean var3) {
      return var3 && var0 == NullabilityQualifier.NOT_NULL ? new JavaTypeQualifiers(var0, var1, true, var2) : new JavaTypeQualifiers(var0, var1, false, var2);
   }

   public static final boolean hasEnhancedNullability(TypeSystemCommonBackendContext var0, KotlinTypeMarker var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "type");
      FqName var2 = JvmAnnotationNames.ENHANCED_NULLABILITY_ANNOTATION;
      Intrinsics.checkNotNullExpressionValue(var2, "ENHANCED_NULLABILITY_ANNOTATION");
      return var0.hasAnnotation(var1, var2);
   }

   public static final <T> T select(Set<? extends T> var0, T var1, T var2, T var3, boolean var4) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "low");
      Intrinsics.checkNotNullParameter(var2, "high");
      if (var4) {
         Object var5;
         if (var0.contains(var1)) {
            var5 = var1;
         } else if (var0.contains(var2)) {
            var5 = var2;
         } else {
            var5 = null;
         }

         if (Intrinsics.areEqual(var5, var1) && Intrinsics.areEqual(var3, var2)) {
            var1 = null;
         } else {
            var1 = var3;
            if (var3 == null) {
               var1 = var5;
            }
         }

         return (T)var1;
      } else {
         if (var3 != null) {
            var1 = CollectionsKt.toSet(SetsKt.plus(var0, var3));
            if (var1 != null) {
               var0 = var1;
            }
         }

         return CollectionsKt.singleOrNull(var0);
      }
   }

   public static final NullabilityQualifier select(Set<? extends NullabilityQualifier> var0, NullabilityQualifier var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      NullabilityQualifier var3;
      if (var1 == NullabilityQualifier.FORCE_FLEXIBILITY) {
         var3 = NullabilityQualifier.FORCE_FLEXIBILITY;
      } else {
         var3 = select(var0, NullabilityQualifier.NOT_NULL, NullabilityQualifier.NULLABLE, var1, var2);
      }

      return var3;
   }
}
