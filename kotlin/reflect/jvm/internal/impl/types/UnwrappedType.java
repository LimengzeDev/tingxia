package kotlin.reflect.jvm.internal.impl.types;

import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

public abstract class UnwrappedType extends KotlinType {
   private UnwrappedType() {
      super(null);
   }

   public abstract UnwrappedType makeNullableAsSpecified(boolean var1);

   public abstract UnwrappedType refine(KotlinTypeRefiner var1);

   public abstract UnwrappedType replaceAnnotations(Annotations var1);

   @Override
   public final UnwrappedType unwrap() {
      return this;
   }
}
