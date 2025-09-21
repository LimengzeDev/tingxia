package kotlin.reflect.jvm.internal.impl.utils;

public enum ReportLevel {
   IGNORE("ignore"),
   STRICT("strict"),
   WARN("warn");

   private static final ReportLevel[] $VALUES = $values();
   public static final ReportLevel.Companion Companion = new ReportLevel.Companion(null);
   private final String description;

   private ReportLevel(String var3) {
      this.description = var3;
   }

   public final String getDescription() {
      return this.description;
   }

   public final boolean isIgnore() {
      boolean var1;
      if (this == IGNORE) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public final boolean isWarning() {
      boolean var1;
      if (this == WARN) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static final class Companion {
      private Companion() {
      }
   }
}
