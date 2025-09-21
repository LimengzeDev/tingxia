package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

public final class FlexibleTypeWithEnhancement extends FlexibleType implements TypeWithEnhancement {
   private final KotlinType enhancement;
   private final FlexibleType origin;

   public FlexibleTypeWithEnhancement(FlexibleType var1, KotlinType var2) {
      Intrinsics.checkNotNullParameter(var1, "origin");
      Intrinsics.checkNotNullParameter(var2, "enhancement");
      super(var1.getLowerBound(), var1.getUpperBound());
      this.origin = var1;
      this.enhancement = var2;
   }

   @Override
   public SimpleType getDelegate() {
      return this.getOrigin().getDelegate();
   }

   @Override
   public KotlinType getEnhancement() {
      return this.enhancement;
   }

   public FlexibleType getOrigin() {
      return this.origin;
   }

   @Override
   public UnwrappedType makeNullableAsSpecified(boolean var1) {
      return TypeWithEnhancementKt.wrapEnhancement(this.getOrigin().makeNullableAsSpecified(var1), this.getEnhancement().unwrap().makeNullableAsSpecified(var1));
   }

   public FlexibleTypeWithEnhancement refine(KotlinTypeRefiner var1) {
      Intrinsics.checkNotNullParameter(var1, "kotlinTypeRefiner");
      return new FlexibleTypeWithEnhancement((FlexibleType)var1.refineType(this.getOrigin()), var1.refineType(this.getEnhancement()));
   }

   @Override
   public String render(DescriptorRenderer var1, DescriptorRendererOptions var2) {
      Intrinsics.checkNotNullParameter(var1, "renderer");
      Intrinsics.checkNotNullParameter(var2, "options");
      return var2.getEnhancedTypes() ? var1.renderType(this.getEnhancement()) : this.getOrigin().render(var1, var2);
   }

   @Override
   public UnwrappedType replaceAnnotations(Annotations var1) {
      Intrinsics.checkNotNullParameter(var1, "newAnnotations");
      return TypeWithEnhancementKt.wrapEnhancement(this.getOrigin().replaceAnnotations(var1), this.getEnhancement());
   }
}
