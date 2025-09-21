package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

public final class JavaTypeQualifiers {
   public static final JavaTypeQualifiers.Companion Companion = new JavaTypeQualifiers.Companion(null);
   private static final JavaTypeQualifiers NONE = new JavaTypeQualifiers(null, null, false, false, 8, null);
   private final boolean isNotNullTypeParameter;
   private final boolean isNullabilityQualifierForWarning;
   private final MutabilityQualifier mutability;
   private final NullabilityQualifier nullability;

   public JavaTypeQualifiers(NullabilityQualifier var1, MutabilityQualifier var2, boolean var3, boolean var4) {
      this.nullability = var1;
      this.mutability = var2;
      this.isNotNullTypeParameter = var3;
      this.isNullabilityQualifierForWarning = var4;
   }

   public final MutabilityQualifier getMutability() {
      return this.mutability;
   }

   public final NullabilityQualifier getNullability() {
      return this.nullability;
   }

   public final boolean isNotNullTypeParameter() {
      return this.isNotNullTypeParameter;
   }

   public final boolean isNullabilityQualifierForWarning() {
      return this.isNullabilityQualifierForWarning;
   }

   public static final class Companion {
      private Companion() {
      }

      public final JavaTypeQualifiers getNONE() {
         return JavaTypeQualifiers.NONE;
      }
   }
}
