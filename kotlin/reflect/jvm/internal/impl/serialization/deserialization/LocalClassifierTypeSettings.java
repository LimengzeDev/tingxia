package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.reflect.jvm.internal.impl.types.SimpleType;

public interface LocalClassifierTypeSettings {
   SimpleType getReplacementTypeForLocalClassifiers();

   public static final class Default implements LocalClassifierTypeSettings {
      public static final LocalClassifierTypeSettings.Default INSTANCE = new LocalClassifierTypeSettings.Default();

      private Default() {
      }

      @Override
      public SimpleType getReplacementTypeForLocalClassifiers() {
         return null;
      }
   }
}
