package com.wanjian.cockroach.compat;

import android.app.ActivityManager;
import android.app.servertransaction.ClientTransaction;
import android.content.Intent;
import android.os.IBinder;
import android.os.Message;
import java.lang.reflect.Method;

public class ActivityKillerV28 implements IActivityKiller {
   private void finish(IBinder var1) throws Exception {
      Integer var4 = 0;
      Object var2 = ActivityManager.class.getDeclaredMethod("getService").invoke(null);
      Method var3 = var2.getClass().getDeclaredMethod("finishActivity", IBinder.class, int.class, Intent.class, int.class);
      var3.setAccessible(true);
      var3.invoke(var2, var1, var4, null, var4);
   }

   private void tryFinish1(Message var1) throws Throwable {
      this.finish(((ClientTransaction)var1.obj).getActivityToken());
   }

   private void tryFinish2(Message var1) throws Throwable {
      Object var2 = var1.obj;
      this.finish((IBinder)var2.getClass().getDeclaredMethod("getActivityToken").invoke(var2));
   }

   private void tryFinish3(Message var1) throws Throwable {
      Object var2 = var1.obj;
      this.finish((IBinder)var2.getClass().getDeclaredField("mActivityToken").get(var2));
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void finishLaunchActivity(Message var1) {
      try {
         this.tryFinish1(var1);
      } catch (Throwable var14) {
         var14.printStackTrace();

         try {
            this.tryFinish2(var1);
            return;
         } catch (Throwable var13) {
            var13.printStackTrace();

            try {
               this.tryFinish3(var1);
               return;
            } catch (Throwable var12) {
               var12.printStackTrace();
               return;
            }
         }
      }
   }

   @Override
   public void finishPauseActivity(Message var1) {
   }

   @Override
   public void finishResumeActivity(Message var1) {
   }

   @Override
   public void finishStopActivity(Message var1) {
   }
}
