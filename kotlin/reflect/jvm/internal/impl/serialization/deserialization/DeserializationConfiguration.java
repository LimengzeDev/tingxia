package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.jvm.internal.Intrinsics;

public interface DeserializationConfiguration {
   boolean getAllowUnstableDependencies();

   boolean getPreserveDeclarationsOrdering();

   boolean getReleaseCoroutines();

   boolean getReportErrorsOnPreReleaseDependencies();

   boolean getSkipMetadataVersionCheck();

   boolean getSkipPrereleaseCheck();

   boolean getTypeAliasesAllowed();

   public static final class Default implements DeserializationConfiguration {
      public static final DeserializationConfiguration.Default INSTANCE = new DeserializationConfiguration.Default();

      private Default() {
      }

      @Override
      public boolean getAllowUnstableDependencies() {
         return DeserializationConfiguration.DefaultImpls.getAllowUnstableDependencies(this);
      }

      @Override
      public boolean getPreserveDeclarationsOrdering() {
         return DeserializationConfiguration.DefaultImpls.getPreserveDeclarationsOrdering(this);
      }

      @Override
      public boolean getReleaseCoroutines() {
         return DeserializationConfiguration.DefaultImpls.getReleaseCoroutines(this);
      }

      @Override
      public boolean getReportErrorsOnPreReleaseDependencies() {
         return DeserializationConfiguration.DefaultImpls.getReportErrorsOnPreReleaseDependencies(this);
      }

      @Override
      public boolean getSkipMetadataVersionCheck() {
         return DeserializationConfiguration.DefaultImpls.getSkipMetadataVersionCheck(this);
      }

      @Override
      public boolean getSkipPrereleaseCheck() {
         return DeserializationConfiguration.DefaultImpls.getSkipPrereleaseCheck(this);
      }

      @Override
      public boolean getTypeAliasesAllowed() {
         return DeserializationConfiguration.DefaultImpls.getTypeAliasesAllowed(this);
      }
   }

   public static final class DefaultImpls {
      public static boolean getAllowUnstableDependencies(DeserializationConfiguration var0) {
         Intrinsics.checkNotNullParameter(var0, "this");
         return false;
      }

      public static boolean getPreserveDeclarationsOrdering(DeserializationConfiguration var0) {
         Intrinsics.checkNotNullParameter(var0, "this");
         return false;
      }

      public static boolean getReleaseCoroutines(DeserializationConfiguration var0) {
         Intrinsics.checkNotNullParameter(var0, "this");
         return false;
      }

      public static boolean getReportErrorsOnPreReleaseDependencies(DeserializationConfiguration var0) {
         Intrinsics.checkNotNullParameter(var0, "this");
         return false;
      }

      public static boolean getSkipMetadataVersionCheck(DeserializationConfiguration var0) {
         Intrinsics.checkNotNullParameter(var0, "this");
         return false;
      }

      public static boolean getSkipPrereleaseCheck(DeserializationConfiguration var0) {
         Intrinsics.checkNotNullParameter(var0, "this");
         return false;
      }

      public static boolean getTypeAliasesAllowed(DeserializationConfiguration var0) {
         Intrinsics.checkNotNullParameter(var0, "this");
         return true;
      }
   }
}
