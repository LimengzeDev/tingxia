package com.google.common.reflect;

import com.google.common.base.Preconditions;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public abstract class TypeParameter<T> extends TypeCapture<T> {
   final TypeVariable<?> typeVariable;

   protected TypeParameter() {
      Type var1 = this.capture();
      Preconditions.checkArgument(var1 instanceof TypeVariable, "%s should be a type variable.", var1);
      this.typeVariable = (TypeVariable<?>)var1;
   }

   @Override
   public final boolean equals(@CheckForNull Object var1) {
      if (var1 instanceof TypeParameter) {
         var1 = var1;
         return this.typeVariable.equals(var1.typeVariable);
      } else {
         return false;
      }
   }

   @Override
   public final int hashCode() {
      return this.typeVariable.hashCode();
   }

   @Override
   public String toString() {
      return this.typeVariable.toString();
   }
}
