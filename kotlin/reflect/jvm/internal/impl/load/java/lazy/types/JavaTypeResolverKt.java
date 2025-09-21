package kotlin.reflect.jvm.internal.impl.load.java.lazy.types;

import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.components.TypeUsage;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.StarProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.StarProjectionImplKt;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

public final class JavaTypeResolverKt {
   private static final FqName JAVA_LANG_CLASS_FQ_NAME = new FqName("java.lang.Class");

   public static final KotlinType getErasedUpperBound(TypeParameterDescriptor var0, TypeParameterDescriptor var1, Function0<? extends KotlinType> var2) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var2, "defaultValue");
      if (var0 == var1) {
         return (KotlinType)var2.invoke();
      } else {
         List var3 = var0.getUpperBounds();
         Intrinsics.checkNotNullExpressionValue(var3, "upperBounds");
         KotlinType var9 = CollectionsKt.first(var3);
         if (var9.getConstructor().getDeclarationDescriptor() instanceof ClassDescriptor) {
            Intrinsics.checkNotNullExpressionValue(var9, "firstUpperBound");
            return TypeUtilsKt.replaceArgumentsWithStarProjections(var9);
         } else {
            if (var1 != null) {
               var0 = var1;
            }

            ClassifierDescriptor var4 = var9.getConstructor().getDeclarationDescriptor();
            Objects.requireNonNull(var4, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.TypeParameterDescriptor");
            var1 = (TypeParameterDescriptor)var4;

            while (!Intrinsics.areEqual(var1, var0)) {
               List var6 = var1.getUpperBounds();
               Intrinsics.checkNotNullExpressionValue(var6, "current.upperBounds");
               KotlinType var7 = CollectionsKt.first(var6);
               if (var7.getConstructor().getDeclarationDescriptor() instanceof ClassDescriptor) {
                  Intrinsics.checkNotNullExpressionValue(var7, "nextUpperBound");
                  return TypeUtilsKt.replaceArgumentsWithStarProjections(var7);
               }

               ClassifierDescriptor var8 = var7.getConstructor().getDeclarationDescriptor();
               Objects.requireNonNull(var8, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.TypeParameterDescriptor");
               var1 = (TypeParameterDescriptor)var8;
            }

            return (KotlinType)var2.invoke();
         }
      }
   }

   public static final TypeProjection makeStarProjection(TypeParameterDescriptor var0, JavaTypeAttributes var1) {
      Intrinsics.checkNotNullParameter(var0, "typeParameter");
      Intrinsics.checkNotNullParameter(var1, "attr");
      TypeProjection var2;
      if (var1.getHowThisTypeIsUsed() == TypeUsage.SUPERTYPE) {
         var2 = new TypeProjectionImpl(StarProjectionImplKt.starProjectionType(var0));
      } else {
         var2 = new StarProjectionImpl(var0);
      }

      return var2;
   }

   public static final JavaTypeAttributes toAttributes(TypeUsage var0, boolean var1, TypeParameterDescriptor var2) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return new JavaTypeAttributes(var0, null, var1, var2, 2, null);
   }
}
