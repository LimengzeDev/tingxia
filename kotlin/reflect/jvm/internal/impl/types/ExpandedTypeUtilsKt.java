package kotlin.reflect.jvm.internal.impl.types;

import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeParameterMarker;

public final class ExpandedTypeUtilsKt {
   public static final KotlinTypeMarker computeExpandedTypeForInlineClass(TypeSystemCommonBackendContext var0, KotlinTypeMarker var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "inlineClassType");
      return computeExpandedTypeInner(var0, var1, new HashSet<>());
   }

   private static final KotlinTypeMarker computeExpandedTypeInner(
      TypeSystemCommonBackendContext var0, KotlinTypeMarker var1, HashSet<TypeConstructorMarker> var2
   ) {
      TypeConstructorMarker var4 = var0.typeConstructor(var1);
      if (!var2.add(var4)) {
         return null;
      } else {
         TypeParameterMarker var3 = var0.getTypeParameterClassifier(var4);
         KotlinTypeMarker var5;
         if (var3 != null) {
            KotlinTypeMarker var6 = computeExpandedTypeInner(var0, var0.getRepresentativeUpperBound(var3), var2);
            if (var6 == null) {
               return null;
            }

            var5 = var6;
            if (!var0.isNullableType(var6)) {
               if (var0.isMarkedNullable(var1)) {
                  return var0.makeNullable(var6);
               }

               var5 = var6;
            }
         } else {
            if (!var0.isInlineClass(var4)) {
               return var1;
            }

            KotlinTypeMarker var8 = var0.getSubstitutedUnderlyingType(var1);
            if (var8 == null) {
               return null;
            }

            var5 = computeExpandedTypeInner(var0, var8, var2);
            if (var5 == null) {
               return null;
            }

            if (var0.isNullableType(var1)) {
               if (!var0.isNullableType(var5)) {
                  KotlinTypeMarker var7;
                  if (var5 instanceof SimpleTypeMarker && var0.isPrimitiveType((SimpleTypeMarker)var5)) {
                     var7 = var1;
                  } else {
                     var7 = var0.makeNullable(var5);
                  }

                  return var7;
               }

               return var1;
            }
         }

         return var5;
      }
   }
}
