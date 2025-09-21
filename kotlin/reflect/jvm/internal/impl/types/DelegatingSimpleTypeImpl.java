package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;

public abstract class DelegatingSimpleTypeImpl extends DelegatingSimpleType {
   private final SimpleType delegate;

   public DelegatingSimpleTypeImpl(SimpleType var1) {
      Intrinsics.checkNotNullParameter(var1, "delegate");
      super();
      this.delegate = var1;
   }

   @Override
   protected SimpleType getDelegate() {
      return this.delegate;
   }

   @Override
   public SimpleType makeNullableAsSpecified(boolean var1) {
      return var1 == this.isMarkedNullable() ? this : this.getDelegate().makeNullableAsSpecified(var1).replaceAnnotations(this.getAnnotations());
   }

   public DelegatingSimpleTypeImpl replaceAnnotations(Annotations var1) {
      Intrinsics.checkNotNullParameter(var1, "newAnnotations");
      DelegatingSimpleTypeImpl var2;
      if (var1 != this.getAnnotations()) {
         var2 = new AnnotatedSimpleType(this, var1);
      } else {
         var2 = this;
      }

      return var2;
   }
}
