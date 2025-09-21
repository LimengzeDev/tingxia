package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

public abstract class ConstantValue<T> {
   private final T value;

   public ConstantValue(T var1) {
      this.value = (T)var1;
   }

   @Override
   public boolean equals(Object var1) {
      if (this != var1) {
         Object var4 = this.getValue();
         boolean var2 = var1 instanceof ConstantValue;
         Object var3 = null;
         if (var2) {
            var1 = (ConstantValue)var1;
         } else {
            var1 = null;
         }

         if (var1 == null) {
            var1 = var3;
         } else {
            var1 = var1.getValue();
         }

         if (!Intrinsics.areEqual(var4, var1)) {
            return false;
         }
      }

      return true;
   }

   public abstract KotlinType getType(ModuleDescriptor var1);

   public T getValue() {
      return this.value;
   }

   @Override
   public int hashCode() {
      Object var2 = this.getValue();
      int var1;
      if (var2 == null) {
         var1 = 0;
      } else {
         var1 = var2.hashCode();
      }

      return var1;
   }

   @Override
   public String toString() {
      return String.valueOf(this.getValue());
   }
}
