package com.google.common.base;

import java.lang.ref.WeakReference;
import java.util.Locale;
import java.util.ServiceConfigurationError;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Pattern;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
final class Platform {
   private static final Logger logger = Logger.getLogger(Platform.class.getName());
   private static final PatternCompiler patternCompiler = loadPatternCompiler();

   private Platform() {
   }

   static void checkGwtRpcEnabled() {
   }

   static CommonPattern compilePattern(String var0) {
      Preconditions.checkNotNull(var0);
      return patternCompiler.compile(var0);
   }

   @CheckForNull
   static String emptyToNull(@CheckForNull String var0) {
      String var1 = var0;
      if (stringIsNullOrEmpty(var0)) {
         var1 = null;
      }

      return var1;
   }

   static String formatCompact4Digits(double var0) {
      return String.format(Locale.ROOT, "%.4g", var0);
   }

   static <T extends Enum<T>> Optional<T> getEnumIfPresent(Class<T> var0, String var1) {
      WeakReference var3 = Enums.getEnumConstants(var0).get(var1);
      Optional var2;
      if (var3 == null) {
         var2 = Optional.absent();
      } else {
         var2 = Optional.of((Enum)var0.cast(var3.get()));
      }

      return var2;
   }

   private static PatternCompiler loadPatternCompiler() {
      return new Platform.JdkPatternCompiler();
   }

   private static void logPatternCompilerError(ServiceConfigurationError var0) {
      logger.log(Level.WARNING, "Error loading regex compiler, falling back to next option", (Throwable)var0);
   }

   static String nullToEmpty(@CheckForNull String var0) {
      String var1 = var0;
      if (var0 == null) {
         var1 = "";
      }

      return var1;
   }

   static boolean patternCompilerIsPcreLike() {
      return patternCompiler.isPcreLike();
   }

   static CharMatcher precomputeCharMatcher(CharMatcher var0) {
      return var0.precomputedInternal();
   }

   static boolean stringIsNullOrEmpty(@CheckForNull String var0) {
      boolean var1;
      if (var0 != null && !var0.isEmpty()) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   static long systemNanoTime() {
      return System.nanoTime();
   }

   private static final class JdkPatternCompiler implements PatternCompiler {
      private JdkPatternCompiler() {
      }

      @Override
      public CommonPattern compile(String var1) {
         return new JdkPattern(Pattern.compile(var1));
      }

      @Override
      public boolean isPcreLike() {
         return true;
      }
   }
}
