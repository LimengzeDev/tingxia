package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import kotlin.jvm.internal.Intrinsics;

public final class NullabilityQualifierWithMigrationStatus {
   private final boolean isForWarningOnly;
   private final NullabilityQualifier qualifier;

   public NullabilityQualifierWithMigrationStatus(NullabilityQualifier var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var1, "qualifier");
      super();
      this.qualifier = var1;
      this.isForWarningOnly = var2;
   }

   public final NullabilityQualifierWithMigrationStatus copy(NullabilityQualifier var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var1, "qualifier");
      return new NullabilityQualifierWithMigrationStatus(var1, var2);
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof NullabilityQualifierWithMigrationStatus)) {
         return false;
      } else {
         var1 = var1;
         return this.qualifier != var1.qualifier ? false : this.isForWarningOnly == var1.isForWarningOnly;
      }
   }

   public final NullabilityQualifier getQualifier() {
      return this.qualifier;
   }

   @Override
   public int hashCode() {
      int var3 = this.qualifier.hashCode();
      byte var2 = this.isForWarningOnly;
      byte var1 = var2;
      if (var2 != 0) {
         var1 = 1;
      }

      return var3 * 31 + var1;
   }

   public final boolean isForWarningOnly() {
      return this.isForWarningOnly;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("NullabilityQualifierWithMigrationStatus(qualifier=");
      var1.append(this.qualifier);
      var1.append(", isForWarningOnly=");
      var1.append(this.isForWarningOnly);
      var1.append(')');
      return var1.toString();
   }
}
