package com.google.android.gms.tasks;

public class NativeOnCompleteListener implements OnCompleteListener<Object> {
   private final long zza;

   public NativeOnCompleteListener(long var1) {
      this.zza = var1;
   }

   public static void createAndAddCallback(Task<Object> var0, long var1) {
      var0.addOnCompleteListener(new NativeOnCompleteListener(var1));
   }

   public native void nativeOnComplete(long var1, Object var3, boolean var4, boolean var5, String var6);

   @Override
   public void onComplete(Task<Object> var1) {
      Object var2;
      String var3;
      if (var1.isSuccessful()) {
         var2 = (Exception)var1.getResult();
         var3 = null;
      } else {
         label14: {
            if (!var1.isCanceled()) {
               var2 = var1.getException();
               if (var2 != null) {
                  var3 = var2.getMessage();
                  var2 = null;
                  break label14;
               }
            }

            var2 = null;
            var3 = null;
         }
      }

      this.nativeOnComplete(this.zza, var2, var1.isSuccessful(), var1.isCanceled(), var3);
   }
}
