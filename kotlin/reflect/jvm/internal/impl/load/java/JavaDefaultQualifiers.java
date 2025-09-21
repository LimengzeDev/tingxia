package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifierWithMigrationStatus;

public final class JavaDefaultQualifiers {
   private final boolean affectsTypeParameterBasedTypes;
   private final NullabilityQualifierWithMigrationStatus nullabilityQualifier;
   private final Collection<AnnotationQualifierApplicabilityType> qualifierApplicabilityTypes;

   public JavaDefaultQualifiers(NullabilityQualifierWithMigrationStatus var1, Collection<? extends AnnotationQualifierApplicabilityType> var2, boolean var3) {
      Intrinsics.checkNotNullParameter(var1, "nullabilityQualifier");
      Intrinsics.checkNotNullParameter(var2, "qualifierApplicabilityTypes");
      super();
      this.nullabilityQualifier = var1;
      this.qualifierApplicabilityTypes = var2;
      this.affectsTypeParameterBasedTypes = var3;
   }

   public final JavaDefaultQualifiers copy(
      NullabilityQualifierWithMigrationStatus var1, Collection<? extends AnnotationQualifierApplicabilityType> var2, boolean var3
   ) {
      Intrinsics.checkNotNullParameter(var1, "nullabilityQualifier");
      Intrinsics.checkNotNullParameter(var2, "qualifierApplicabilityTypes");
      return new JavaDefaultQualifiers(var1, var2, var3);
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof JavaDefaultQualifiers)) {
         return false;
      } else {
         var1 = var1;
         if (!Intrinsics.areEqual(this.nullabilityQualifier, var1.nullabilityQualifier)) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.qualifierApplicabilityTypes, var1.qualifierApplicabilityTypes)
               ? false
               : this.affectsTypeParameterBasedTypes == var1.affectsTypeParameterBasedTypes;
         }
      }
   }

   public final boolean getAffectsTypeParameterBasedTypes() {
      return this.affectsTypeParameterBasedTypes;
   }

   public final boolean getMakesTypeParameterNotNull() {
      boolean var1;
      if (this.nullabilityQualifier.getQualifier() == NullabilityQualifier.NOT_NULL && this.affectsTypeParameterBasedTypes) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public final NullabilityQualifierWithMigrationStatus getNullabilityQualifier() {
      return this.nullabilityQualifier;
   }

   public final Collection<AnnotationQualifierApplicabilityType> getQualifierApplicabilityTypes() {
      return this.qualifierApplicabilityTypes;
   }

   @Override
   public int hashCode() {
      int var4 = this.nullabilityQualifier.hashCode();
      int var3 = this.qualifierApplicabilityTypes.hashCode();
      byte var2 = this.affectsTypeParameterBasedTypes;
      byte var1 = var2;
      if (var2 != 0) {
         var1 = 1;
      }

      return (var4 * 31 + var3) * 31 + var1;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("JavaDefaultQualifiers(nullabilityQualifier=");
      var1.append(this.nullabilityQualifier);
      var1.append(", qualifierApplicabilityTypes=");
      var1.append(this.qualifierApplicabilityTypes);
      var1.append(", affectsTypeParameterBasedTypes=");
      var1.append(this.affectsTypeParameterBasedTypes);
      var1.append(')');
      return var1.toString();
   }
}
