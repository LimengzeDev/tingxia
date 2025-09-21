package kotlin.reflect.jvm.internal.impl.util;

import kotlin.jvm.internal.Intrinsics;

public abstract class CheckResult {
   private final boolean isSuccess;

   private CheckResult(boolean var1) {
      this.isSuccess = var1;
   }

   public final boolean isSuccess() {
      return this.isSuccess;
   }

   public static final class IllegalFunctionName extends CheckResult {
      public static final CheckResult.IllegalFunctionName INSTANCE = new CheckResult.IllegalFunctionName();

      private IllegalFunctionName() {
         super(false, null);
      }
   }

   public static final class IllegalSignature extends CheckResult {
      private final String error;

      public IllegalSignature(String var1) {
         Intrinsics.checkNotNullParameter(var1, "error");
         super(false, null);
         this.error = var1;
      }
   }

   public static final class SuccessCheck extends CheckResult {
      public static final CheckResult.SuccessCheck INSTANCE = new CheckResult.SuccessCheck();

      private SuccessCheck() {
         super(true, null);
      }
   }
}
