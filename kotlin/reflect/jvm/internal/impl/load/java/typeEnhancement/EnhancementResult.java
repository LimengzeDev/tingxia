package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;

final class EnhancementResult<T> {
   private final Annotations enhancementAnnotations;
   private final T result;

   public EnhancementResult(T var1, Annotations var2) {
      this.result = (T)var1;
      this.enhancementAnnotations = var2;
   }

   public final T component1() {
      return this.result;
   }

   public final Annotations component2() {
      return this.enhancementAnnotations;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof EnhancementResult)) {
         return false;
      } else {
         var1 = var1;
         return !Intrinsics.areEqual(this.result, var1.result) ? false : Intrinsics.areEqual(this.enhancementAnnotations, var1.enhancementAnnotations);
      }
   }

   @Override
   public int hashCode() {
      Object var3 = this.result;
      int var2 = 0;
      int var1;
      if (var3 == null) {
         var1 = 0;
      } else {
         var1 = var3.hashCode();
      }

      var3 = this.enhancementAnnotations;
      if (var3 != null) {
         var2 = var3.hashCode();
      }

      return var1 * 31 + var2;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("EnhancementResult(result=");
      var1.append(this.result);
      var1.append(", enhancementAnnotations=");
      var1.append(this.enhancementAnnotations);
      var1.append(')');
      return var1.toString();
   }
}
