package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.model.DynamicTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

public final class DynamicType extends FlexibleType implements DynamicTypeMarker {
   private final Annotations annotations;

   public DynamicType(KotlinBuiltIns var1, Annotations var2) {
      Intrinsics.checkNotNullParameter(var1, "builtIns");
      Intrinsics.checkNotNullParameter(var2, "annotations");
      SimpleType var3 = var1.getNothingType();
      Intrinsics.checkNotNullExpressionValue(var3, "builtIns.nothingType");
      SimpleType var4 = var1.getNullableAnyType();
      Intrinsics.checkNotNullExpressionValue(var4, "builtIns.nullableAnyType");
      super(var3, var4);
      this.annotations = var2;
   }

   @Override
   public Annotations getAnnotations() {
      return this.annotations;
   }

   @Override
   public SimpleType getDelegate() {
      return this.getUpperBound();
   }

   @Override
   public boolean isMarkedNullable() {
      return false;
   }

   public DynamicType makeNullableAsSpecified(boolean var1) {
      return this;
   }

   public DynamicType refine(KotlinTypeRefiner var1) {
      Intrinsics.checkNotNullParameter(var1, "kotlinTypeRefiner");
      return this;
   }

   @Override
   public String render(DescriptorRenderer var1, DescriptorRendererOptions var2) {
      Intrinsics.checkNotNullParameter(var1, "renderer");
      Intrinsics.checkNotNullParameter(var2, "options");
      return "dynamic";
   }

   public DynamicType replaceAnnotations(Annotations var1) {
      Intrinsics.checkNotNullParameter(var1, "newAnnotations");
      return new DynamicType(TypeUtilsKt.getBuiltIns(this.getDelegate()), var1);
   }
}
