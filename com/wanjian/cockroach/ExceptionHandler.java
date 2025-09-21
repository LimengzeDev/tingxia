package com.wanjian.cockroach;

public abstract class ExceptionHandler {
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   final void bandageExceptionHappened(Throwable var1) {
      try {
         this.onBandageExceptionHappened(var1);
      } catch (Throwable var3) {
         var3.printStackTrace();
         return;
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   final void enterSafeMode() {
      try {
         this.onEnterSafeMode();
      } catch (Throwable var3) {
         var3.printStackTrace();
         return;
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   final void mayBeBlackScreen(Throwable var1) {
      try {
         this.onMayBeBlackScreen(var1);
      } catch (Throwable var3) {
         var3.printStackTrace();
         return;
      }
   }

   protected abstract void onBandageExceptionHappened(Throwable var1);

   protected abstract void onEnterSafeMode();

   protected void onMayBeBlackScreen(Throwable var1) {
   }

   protected abstract void onUncaughtExceptionHappened(Thread var1, Throwable var2);

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   final void uncaughtExceptionHappened(Thread var1, Throwable var2) {
      try {
         this.onUncaughtExceptionHappened(var1, var2);
      } catch (Throwable var4) {
         var4.printStackTrace();
         return;
      }
   }
}
