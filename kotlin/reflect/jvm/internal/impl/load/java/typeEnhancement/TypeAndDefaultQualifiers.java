package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.JavaDefaultQualifiers;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

final class TypeAndDefaultQualifiers {
   private final JavaDefaultQualifiers defaultQualifiers;
   private final boolean isFromStarProjection;
   private final KotlinType type;
   private final TypeParameterDescriptor typeParameterForArgument;

   public TypeAndDefaultQualifiers(KotlinType var1, JavaDefaultQualifiers var2, TypeParameterDescriptor var3, boolean var4) {
      Intrinsics.checkNotNullParameter(var1, "type");
      super();
      this.type = var1;
      this.defaultQualifiers = var2;
      this.typeParameterForArgument = var3;
      this.isFromStarProjection = var4;
   }

   public final KotlinType component1() {
      return this.type;
   }

   public final JavaDefaultQualifiers component2() {
      return this.defaultQualifiers;
   }

   public final TypeParameterDescriptor component3() {
      return this.typeParameterForArgument;
   }

   public final boolean component4() {
      return this.isFromStarProjection;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof TypeAndDefaultQualifiers)) {
         return false;
      } else {
         var1 = var1;
         if (!Intrinsics.areEqual(this.type, var1.type)) {
            return false;
         } else if (!Intrinsics.areEqual(this.defaultQualifiers, var1.defaultQualifiers)) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.typeParameterForArgument, var1.typeParameterForArgument)
               ? false
               : this.isFromStarProjection == var1.isFromStarProjection;
         }
      }
   }

   public final KotlinType getType() {
      return this.type;
   }

   @Override
   public int hashCode() {
      int var5 = this.type.hashCode();
      JavaDefaultQualifiers var6 = this.defaultQualifiers;
      int var2 = 0;
      int var1;
      if (var6 == null) {
         var1 = 0;
      } else {
         var1 = var6.hashCode();
      }

      TypeParameterDescriptor var7 = this.typeParameterForArgument;
      if (var7 != null) {
         var2 = var7.hashCode();
      }

      byte var4 = this.isFromStarProjection;
      byte var3 = var4;
      if (var4 != 0) {
         var3 = 1;
      }

      return ((var5 * 31 + var1) * 31 + var2) * 31 + var3;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("TypeAndDefaultQualifiers(type=");
      var1.append(this.type);
      var1.append(", defaultQualifiers=");
      var1.append(this.defaultQualifiers);
      var1.append(", typeParameterForArgument=");
      var1.append(this.typeParameterForArgument);
      var1.append(", isFromStarProjection=");
      var1.append(this.isFromStarProjection);
      var1.append(')');
      return var1.toString();
   }
}
