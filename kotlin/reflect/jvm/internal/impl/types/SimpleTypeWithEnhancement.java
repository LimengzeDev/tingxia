package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

public final class SimpleTypeWithEnhancement extends DelegatingSimpleType implements TypeWithEnhancement {
   private final SimpleType delegate;
   private final KotlinType enhancement;

   public SimpleTypeWithEnhancement(SimpleType var1, KotlinType var2) {
      Intrinsics.checkNotNullParameter(var1, "delegate");
      Intrinsics.checkNotNullParameter(var2, "enhancement");
      super();
      this.delegate = var1;
      this.enhancement = var2;
   }

   @Override
   protected SimpleType getDelegate() {
      return this.delegate;
   }

   @Override
   public KotlinType getEnhancement() {
      return this.enhancement;
   }

   @Override
   public UnwrappedType getOrigin() {
      return this.getDelegate();
   }

   @Override
   public SimpleType makeNullableAsSpecified(boolean var1) {
      return (SimpleType)TypeWithEnhancementKt.wrapEnhancement(
         this.getOrigin().makeNullableAsSpecified(var1), this.getEnhancement().unwrap().makeNullableAsSpecified(var1)
      );
   }

   public SimpleTypeWithEnhancement refine(KotlinTypeRefiner var1) {
      Intrinsics.checkNotNullParameter(var1, "kotlinTypeRefiner");
      return new SimpleTypeWithEnhancement((SimpleType)var1.refineType(this.getDelegate()), var1.refineType(this.getEnhancement()));
   }

   @Override
   public SimpleType replaceAnnotations(Annotations var1) {
      Intrinsics.checkNotNullParameter(var1, "newAnnotations");
      return (SimpleType)TypeWithEnhancementKt.wrapEnhancement(this.getOrigin().replaceAnnotations(var1), this.getEnhancement());
   }

   public SimpleTypeWithEnhancement replaceDelegate(SimpleType var1) {
      Intrinsics.checkNotNullParameter(var1, "delegate");
      return new SimpleTypeWithEnhancement(var1, this.getEnhancement());
   }
}
