package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.ClassId;

public final class ClassLiteralValue {
   private final int arrayNestedness;
   private final ClassId classId;

   public ClassLiteralValue(ClassId var1, int var2) {
      Intrinsics.checkNotNullParameter(var1, "classId");
      super();
      this.classId = var1;
      this.arrayNestedness = var2;
   }

   public final ClassId component1() {
      return this.classId;
   }

   public final int component2() {
      return this.arrayNestedness;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof ClassLiteralValue)) {
         return false;
      } else {
         var1 = var1;
         return !Intrinsics.areEqual(this.classId, var1.classId) ? false : this.arrayNestedness == var1.arrayNestedness;
      }
   }

   public final int getArrayNestedness() {
      return this.arrayNestedness;
   }

   public final ClassId getClassId() {
      return this.classId;
   }

   @Override
   public int hashCode() {
      return this.classId.hashCode() * 31 + this.arrayNestedness;
   }

   @Override
   public String toString() {
      StringBuilder var4 = new StringBuilder();
      int var3 = this.getArrayNestedness();
      byte var2 = 0;

      for (int var1 = 0; var1 < var3; var1++) {
         var4.append("kotlin/Array<");
      }

      var4.append(this.getClassId());
      var3 = this.getArrayNestedness();

      for (int var5 = var2; var5 < var3; var5++) {
         var4.append(">");
      }

      String var7 = var4.toString();
      Intrinsics.checkNotNullExpressionValue(var7, "StringBuilder().apply(builderAction).toString()");
      return var7;
   }
}
