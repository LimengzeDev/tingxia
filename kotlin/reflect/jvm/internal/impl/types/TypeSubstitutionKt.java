package kotlin.reflect.jvm.internal.impl.types;

import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;

public final class TypeSubstitutionKt {
   public static final SimpleType asSimpleType(KotlinType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      UnwrappedType var1 = var0.unwrap();
      SimpleType var2;
      if (var1 instanceof SimpleType) {
         var2 = (SimpleType)var1;
      } else {
         var2 = null;
      }

      if (var2 != null) {
         return var2;
      } else {
         throw (Throwable)(new IllegalStateException(Intrinsics.stringPlus("This is should be simple type: ", var0).toString()));
      }
   }

   public static final KotlinType replace(KotlinType var0, List<? extends TypeProjection> var1, Annotations var2) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "newArguments");
      Intrinsics.checkNotNullParameter(var2, "newAnnotations");
      return replace$default(var0, var1, var2, null, 4, null);
   }

   public static final KotlinType replace(KotlinType var0, List<? extends TypeProjection> var1, Annotations var2, List<? extends TypeProjection> var3) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "newArguments");
      Intrinsics.checkNotNullParameter(var2, "newAnnotations");
      Intrinsics.checkNotNullParameter(var3, "newArgumentsForUpperBound");
      if ((var1.isEmpty() || var1 == var0.getArguments()) && var2 == var0.getAnnotations()) {
         return var0;
      } else {
         UnwrappedType var5 = var0.unwrap();
         if (var5 instanceof FlexibleType) {
            KotlinTypeFactory var4 = KotlinTypeFactory.INSTANCE;
            FlexibleType var6 = (FlexibleType)var5;
            var0 = KotlinTypeFactory.flexibleType(replace(var6.getLowerBound(), var1, var2), replace(var6.getUpperBound(), var3, var2));
         } else {
            if (!(var5 instanceof SimpleType)) {
               throw new NoWhenBranchMatchedException();
            }

            var0 = replace((SimpleType)var5, var1, var2);
         }

         return var0;
      }
   }

   public static final SimpleType replace(SimpleType var0, List<? extends TypeProjection> var1, Annotations var2) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "newArguments");
      Intrinsics.checkNotNullParameter(var2, "newAnnotations");
      if (var1.isEmpty() && var2 == var0.getAnnotations()) {
         return var0;
      } else if (var1.isEmpty()) {
         return var0.replaceAnnotations(var2);
      } else {
         KotlinTypeFactory var3 = KotlinTypeFactory.INSTANCE;
         return KotlinTypeFactory.simpleType$default(var2, var0.getConstructor(), var1, var0.isMarkedNullable(), null, 16, null);
      }
   }
}
