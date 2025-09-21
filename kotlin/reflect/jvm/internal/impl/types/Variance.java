package kotlin.reflect.jvm.internal.impl.types;

public enum Variance {
   INVARIANT("", true, true, 0),
   IN_VARIANCE("in", true, false, -1),
   OUT_VARIANCE("out", false, true, 1);

   private static final Variance[] $VALUES = $values();
   private final boolean allowsInPosition;
   private final boolean allowsOutPosition;
   private final String label;
   private final int superpositionFactor;

   private Variance(String var3, boolean var4, boolean var5, int var6) {
      this.label = var3;
      this.allowsInPosition = var4;
      this.allowsOutPosition = var5;
      this.superpositionFactor = var6;
   }

   public final boolean getAllowsOutPosition() {
      return this.allowsOutPosition;
   }

   public final String getLabel() {
      return this.label;
   }

   @Override
   public String toString() {
      return this.label;
   }
}
