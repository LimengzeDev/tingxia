package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;

final class AnnotatedSimpleType extends DelegatingSimpleTypeImpl {
   private final Annotations annotations;

   public AnnotatedSimpleType(SimpleType var1, Annotations var2) {
      Intrinsics.checkNotNullParameter(var1, "delegate");
      Intrinsics.checkNotNullParameter(var2, "annotations");
      super(var1);
      this.annotations = var2;
   }

   @Override
   public Annotations getAnnotations() {
      return this.annotations;
   }

   public AnnotatedSimpleType replaceDelegate(SimpleType var1) {
      Intrinsics.checkNotNullParameter(var1, "delegate");
      return new AnnotatedSimpleType(var1, this.getAnnotations());
   }
}
