package com.wanjian.cockroach.compat;

import android.app.ActivityManager;
import android.content.Intent;
import android.os.IBinder;
import android.os.Message;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class ActivityKillerV26 implements IActivityKiller {
   private void finish(IBinder var1) throws Exception {
      Integer var3 = 0;
      Object var4 = ActivityManager.class.getDeclaredMethod("getService").invoke(null);
      Method var2 = var4.getClass().getDeclaredMethod("finishActivity", IBinder.class, int.class, Intent.class, int.class);
      var2.setAccessible(true);
      var2.invoke(var4, var1, var3, null, var3);
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void finishSomeArgs(Message var1) {
      try {
         Object var2 = var1.obj;
         Field var5 = var2.getClass().getDeclaredField("arg1");
         var5.setAccessible(true);
         this.finish((IBinder)var5.get(var2));
      } catch (Throwable var4) {
         var4.printStackTrace();
         return;
      }
   }

   @Override
   public void finishLaunchActivity(Message var1) {
      try {
         Object var4 = var1.obj;
         Field var2 = var4.getClass().getDeclaredField("token");
         var2.setAccessible(true);
         this.finish((IBinder)var2.get(var4));
      } catch (Exception var3) {
         var3.printStackTrace();
      }
   }

   @Override
   public void finishPauseActivity(Message var1) {
      this.finishSomeArgs(var1);
   }

   @Override
   public void finishResumeActivity(Message var1) {
      this.finishSomeArgs(var1);
   }

   @Override
   public void finishStopActivity(Message var1) {
      this.finishSomeArgs(var1);
   }
}
