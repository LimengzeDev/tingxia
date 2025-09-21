package kotlin.reflect.jvm.internal.impl.types;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.model.FlexibleTypeMarker;

public abstract class FlexibleType extends UnwrappedType implements FlexibleTypeMarker {
   private final SimpleType lowerBound;
   private final SimpleType upperBound;

   public FlexibleType(SimpleType var1, SimpleType var2) {
      Intrinsics.checkNotNullParameter(var1, "lowerBound");
      Intrinsics.checkNotNullParameter(var2, "upperBound");
      super(null);
      this.lowerBound = var1;
      this.upperBound = var2;
   }

   @Override
   public Annotations getAnnotations() {
      return this.getDelegate().getAnnotations();
   }

   @Override
   public List<TypeProjection> getArguments() {
      return this.getDelegate().getArguments();
   }

   @Override
   public TypeConstructor getConstructor() {
      return this.getDelegate().getConstructor();
   }

   public abstract SimpleType getDelegate();

   public final SimpleType getLowerBound() {
      return this.lowerBound;
   }

   @Override
   public MemberScope getMemberScope() {
      return this.getDelegate().getMemberScope();
   }

   public final SimpleType getUpperBound() {
      return this.upperBound;
   }

   @Override
   public boolean isMarkedNullable() {
      return this.getDelegate().isMarkedNullable();
   }

   public abstract String render(DescriptorRenderer var1, DescriptorRendererOptions var2);

   @Override
   public String toString() {
      return DescriptorRenderer.DEBUG_TEXT.renderType(this);
   }
}
