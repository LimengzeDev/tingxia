package kotlin.reflect.jvm.internal.impl.load.java.lazy.types;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.components.TypeUsage;

public final class JavaTypeAttributes {
   private final JavaTypeFlexibility flexibility;
   private final TypeUsage howThisTypeIsUsed;
   private final boolean isForAnnotationParameter;
   private final TypeParameterDescriptor upperBoundOfTypeParameter;

   public JavaTypeAttributes(TypeUsage var1, JavaTypeFlexibility var2, boolean var3, TypeParameterDescriptor var4) {
      Intrinsics.checkNotNullParameter(var1, "howThisTypeIsUsed");
      Intrinsics.checkNotNullParameter(var2, "flexibility");
      super();
      this.howThisTypeIsUsed = var1;
      this.flexibility = var2;
      this.isForAnnotationParameter = var3;
      this.upperBoundOfTypeParameter = var4;
   }

   public final JavaTypeAttributes copy(TypeUsage var1, JavaTypeFlexibility var2, boolean var3, TypeParameterDescriptor var4) {
      Intrinsics.checkNotNullParameter(var1, "howThisTypeIsUsed");
      Intrinsics.checkNotNullParameter(var2, "flexibility");
      return new JavaTypeAttributes(var1, var2, var3, var4);
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof JavaTypeAttributes)) {
         return false;
      } else {
         var1 = var1;
         if (this.howThisTypeIsUsed != var1.howThisTypeIsUsed) {
            return false;
         } else if (this.flexibility != var1.flexibility) {
            return false;
         } else {
            return this.isForAnnotationParameter != var1.isForAnnotationParameter
               ? false
               : Intrinsics.areEqual(this.upperBoundOfTypeParameter, var1.upperBoundOfTypeParameter);
         }
      }
   }

   public final JavaTypeFlexibility getFlexibility() {
      return this.flexibility;
   }

   public final TypeUsage getHowThisTypeIsUsed() {
      return this.howThisTypeIsUsed;
   }

   public final TypeParameterDescriptor getUpperBoundOfTypeParameter() {
      return this.upperBoundOfTypeParameter;
   }

   @Override
   public int hashCode() {
      int var4 = this.howThisTypeIsUsed.hashCode();
      int var3 = this.flexibility.hashCode();
      int var2 = this.isForAnnotationParameter;
      byte var1 = (byte)var2;
      if (var2 != 0) {
         var1 = 1;
      }

      TypeParameterDescriptor var5 = this.upperBoundOfTypeParameter;
      if (var5 == null) {
         var2 = 0;
      } else {
         var2 = var5.hashCode();
      }

      return ((var4 * 31 + var3) * 31 + var1) * 31 + var2;
   }

   public final boolean isForAnnotationParameter() {
      return this.isForAnnotationParameter;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("JavaTypeAttributes(howThisTypeIsUsed=");
      var1.append(this.howThisTypeIsUsed);
      var1.append(", flexibility=");
      var1.append(this.flexibility);
      var1.append(", isForAnnotationParameter=");
      var1.append(this.isForAnnotationParameter);
      var1.append(", upperBoundOfTypeParameter=");
      var1.append(this.upperBoundOfTypeParameter);
      var1.append(')');
      return var1.toString();
   }

   public final JavaTypeAttributes withFlexibility(JavaTypeFlexibility var1) {
      Intrinsics.checkNotNullParameter(var1, "flexibility");
      return copy$default(this, null, var1, false, null, 13, null);
   }
}
