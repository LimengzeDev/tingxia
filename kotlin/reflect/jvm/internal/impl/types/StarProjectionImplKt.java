package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;

public final class StarProjectionImplKt {
   public static final KotlinType starProjectionType(TypeParameterDescriptor var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      List var1 = ((ClassifierDescriptorWithTypeParameters)var0.getContainingDeclaration()).getTypeConstructor().getParameters();
      Intrinsics.checkNotNullExpressionValue(var1, "classDescriptor.typeConstructor.parameters");
      Iterable var2 = var1;
      Collection var4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var2, 10));
      Iterator var7 = var2.iterator();

      while (var7.hasNext()) {
         var4.add(((TypeParameterDescriptor)var7.next()).getTypeConstructor());
      }

      TypeSubstitutor var5 = TypeSubstitutor.create(new TypeConstructorSubstitution((List<? extends TypeConstructor>)var4) {
         final List<TypeConstructor> $typeParameters;

         {
            this.$typeParameters = var1;
         }

         @Override
         public TypeProjection get(TypeConstructor var1) {
            Intrinsics.checkNotNullParameter(var1, "key");
            TypeProjection var3;
            if (this.$typeParameters.contains(var1)) {
               ClassifierDescriptor var2 = var1.getDeclarationDescriptor();
               Objects.requireNonNull(var2, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.TypeParameterDescriptor");
               var3 = TypeUtils.makeStarProjection((TypeParameterDescriptor)var2);
            } else {
               var3 = null;
            }

            return var3;
         }
      });
      List var8 = var0.getUpperBounds();
      Intrinsics.checkNotNullExpressionValue(var8, "this.upperBounds");
      KotlinType var9 = var5.substitute(CollectionsKt.first(var8), Variance.OUT_VARIANCE);
      KotlinType var6 = var9;
      if (var9 == null) {
         SimpleType var3 = DescriptorUtilsKt.getBuiltIns(var0).getDefaultBound();
         Intrinsics.checkNotNullExpressionValue(var3, "builtIns.defaultBound");
         var6 = var3;
      }

      return var6;
   }
}
