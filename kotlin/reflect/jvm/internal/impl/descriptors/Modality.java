package kotlin.reflect.jvm.internal.impl.descriptors;

public enum Modality {
   ABSTRACT,
   FINAL,
   OPEN,
   SEALED;
   private static final Modality[] $VALUES = $values();
   public static final Modality.Companion Companion = new Modality.Companion(null);

   public static final class Companion {
      private Companion() {
      }

      public final Modality convertFromFlags(boolean var1, boolean var2, boolean var3) {
         Modality var4;
         if (var1) {
            var4 = Modality.SEALED;
         } else if (var2) {
            var4 = Modality.ABSTRACT;
         } else if (var3) {
            var4 = Modality.OPEN;
         } else {
            var4 = Modality.FINAL;
         }

         return var4;
      }
   }
}
