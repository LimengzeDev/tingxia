package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.types.DelegatingSimpleType;
import kotlin.reflect.jvm.internal.impl.types.FlexibleType;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.NotNullTypeVariable;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.TypeWithEnhancementKt;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

public final class NotNullTypeParameter extends DelegatingSimpleType implements NotNullTypeVariable {
   private final SimpleType delegate;

   public NotNullTypeParameter(SimpleType var1) {
      Intrinsics.checkNotNullParameter(var1, "delegate");
      super();
      this.delegate = var1;
   }

   private final SimpleType prepareReplacement(SimpleType var1) {
      SimpleType var2 = var1.makeNullableAsSpecified(false);
      return !TypeUtilsKt.isTypeParameter(var1) ? var2 : new NotNullTypeParameter(var2);
   }

   @Override
   protected SimpleType getDelegate() {
      return this.delegate;
   }

   @Override
   public boolean isMarkedNullable() {
      return false;
   }

   @Override
   public boolean isTypeVariable() {
      return true;
   }

   @Override
   public SimpleType makeNullableAsSpecified(boolean var1) {
      SimpleType var2;
      if (var1) {
         var2 = this.getDelegate().makeNullableAsSpecified(true);
      } else {
         var2 = this;
      }

      return var2;
   }

   public NotNullTypeParameter replaceAnnotations(Annotations var1) {
      Intrinsics.checkNotNullParameter(var1, "newAnnotations");
      return new NotNullTypeParameter(this.getDelegate().replaceAnnotations(var1));
   }

   public NotNullTypeParameter replaceDelegate(SimpleType var1) {
      Intrinsics.checkNotNullParameter(var1, "delegate");
      return new NotNullTypeParameter(var1);
   }

   @Override
   public KotlinType substitutionResult(KotlinType var1) {
      Intrinsics.checkNotNullParameter(var1, "replacement");
      UnwrappedType var3 = var1.unwrap();
      var1 = var3;
      if (!TypeUtilsKt.isTypeParameter(var1) && !TypeUtils.isNullableType(var1)) {
         return var1;
      } else {
         if (var3 instanceof SimpleType) {
            var1 = this.prepareReplacement((SimpleType)var3);
         } else {
            if (!(var3 instanceof FlexibleType)) {
               throw (Throwable)(new IllegalStateException(Intrinsics.stringPlus("Incorrect type: ", var3).toString()));
            }

            KotlinTypeFactory var2 = KotlinTypeFactory.INSTANCE;
            FlexibleType var6 = (FlexibleType)var3;
            var1 = TypeWithEnhancementKt.wrapEnhancement(
               KotlinTypeFactory.flexibleType(this.prepareReplacement(var6.getLowerBound()), this.prepareReplacement(var6.getUpperBound())),
               TypeWithEnhancementKt.getEnhancement(var1)
            );
         }

         return var1;
      }
   }
}
