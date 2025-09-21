package kotlin.reflect.jvm.internal.impl.types.model;

public enum TypeVariance {
   IN("in"),
   INV(""),
   OUT("out");

   private static final TypeVariance[] $VALUES = $values();
   private final String presentation;

   private TypeVariance(String var3) {
      this.presentation = var3;
   }

   @Override
   public String toString() {
      return this.presentation;
   }
}
