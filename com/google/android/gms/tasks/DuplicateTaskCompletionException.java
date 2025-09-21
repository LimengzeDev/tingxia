package com.google.android.gms.tasks;

public final class DuplicateTaskCompletionException extends IllegalStateException {
   private DuplicateTaskCompletionException(String var1, Throwable var2) {
      super(var1, var2);
   }

   public static IllegalStateException of(Task<?> var0) {
      if (!var0.isComplete()) {
         return new IllegalStateException("DuplicateTaskCompletionException can only be created from completed Task.");
      } else {
         Exception var1 = var0.getException();
         String var2;
         if (var1 != null) {
            var2 = "failure";
         } else if (var0.isSuccessful()) {
            String var3 = String.valueOf(var0.getResult());
            String.valueOf(var3).length();
            var2 = "result ".concat(String.valueOf(var3));
         } else if (var0.isCanceled()) {
            var2 = "cancellation";
         } else {
            var2 = "unknown issue";
         }

         String var4;
         if (var2.length() != 0) {
            var4 = "Complete with: ".concat(var2);
         } else {
            var4 = new String("Complete with: ");
         }

         return new DuplicateTaskCompletionException(var4, var1);
      }
   }
}
