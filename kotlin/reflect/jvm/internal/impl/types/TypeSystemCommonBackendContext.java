package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeParameterMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext;

public interface TypeSystemCommonBackendContext extends TypeSystemContext {
   FqNameUnsafe getClassFqNameUnsafe(TypeConstructorMarker var1);

   PrimitiveType getPrimitiveArrayType(TypeConstructorMarker var1);

   PrimitiveType getPrimitiveType(TypeConstructorMarker var1);

   KotlinTypeMarker getRepresentativeUpperBound(TypeParameterMarker var1);

   KotlinTypeMarker getSubstitutedUnderlyingType(KotlinTypeMarker var1);

   TypeParameterMarker getTypeParameterClassifier(TypeConstructorMarker var1);

   boolean hasAnnotation(KotlinTypeMarker var1, FqName var2);

   boolean isInlineClass(TypeConstructorMarker var1);

   boolean isUnderKotlinPackage(TypeConstructorMarker var1);

   KotlinTypeMarker makeNullable(KotlinTypeMarker var1);

   public static final class DefaultImpls {
      public static KotlinTypeMarker makeNullable(TypeSystemCommonBackendContext var0, KotlinTypeMarker var1) {
         Intrinsics.checkNotNullParameter(var0, "this");
         Intrinsics.checkNotNullParameter(var1, "receiver");
         SimpleTypeMarker var2 = var0.asSimpleType(var1);
         if (var2 != null) {
            var1 = var0.withNullability(var2, true);
         }

         return var1;
      }
   }
}
