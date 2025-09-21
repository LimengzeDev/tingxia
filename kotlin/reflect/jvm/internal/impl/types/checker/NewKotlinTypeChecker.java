package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;

public interface NewKotlinTypeChecker extends KotlinTypeChecker {
   NewKotlinTypeChecker.Companion Companion = NewKotlinTypeChecker.Companion.$$INSTANCE;

   KotlinTypeRefiner getKotlinTypeRefiner();

   OverridingUtil getOverridingUtil();

   public static final class Companion {
      static final NewKotlinTypeChecker.Companion $$INSTANCE = new NewKotlinTypeChecker.Companion();
      private static final NewKotlinTypeCheckerImpl Default = new NewKotlinTypeCheckerImpl(KotlinTypeRefiner.Default.INSTANCE);

      private Companion() {
      }

      public final NewKotlinTypeCheckerImpl getDefault() {
         return Default;
      }
   }
}
