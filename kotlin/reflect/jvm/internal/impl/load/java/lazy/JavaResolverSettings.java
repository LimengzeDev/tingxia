package kotlin.reflect.jvm.internal.impl.load.java.lazy;

public interface JavaResolverSettings {
   JavaResolverSettings.Companion Companion = JavaResolverSettings.Companion.$$INSTANCE;

   boolean getCorrectNullabilityForNotNullTypeParameter();

   boolean getTypeEnhancementImprovementsInStrictMode();

   boolean isReleaseCoroutines();

   public static final class Companion {
      static final JavaResolverSettings.Companion $$INSTANCE = new JavaResolverSettings.Companion();

      private Companion() {
      }
   }

   public static final class Default implements JavaResolverSettings {
      public static final JavaResolverSettings.Default INSTANCE = new JavaResolverSettings.Default();

      private Default() {
      }

      @Override
      public boolean getCorrectNullabilityForNotNullTypeParameter() {
         return false;
      }

      @Override
      public boolean getTypeEnhancementImprovementsInStrictMode() {
         return false;
      }

      @Override
      public boolean isReleaseCoroutines() {
         return false;
      }
   }
}
