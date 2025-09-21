package kotlin.reflect.jvm.internal.impl.types;

import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;

public abstract class WrappedType extends KotlinType {
   public WrappedType() {
      super(null);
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

   protected abstract KotlinType getDelegate();

   @Override
   public MemberScope getMemberScope() {
      return this.getDelegate().getMemberScope();
   }

   public boolean isComputed() {
      return true;
   }

   @Override
   public boolean isMarkedNullable() {
      return this.getDelegate().isMarkedNullable();
   }

   @Override
   public String toString() {
      String var1;
      if (this.isComputed()) {
         var1 = this.getDelegate().toString();
      } else {
         var1 = "<Not computed yet>";
      }

      return var1;
   }

   @Override
   public final UnwrappedType unwrap() {
      KotlinType var1 = this.getDelegate();

      while (var1 instanceof WrappedType) {
         var1 = ((WrappedType)var1).getDelegate();
      }

      return (UnwrappedType)var1;
   }
}
