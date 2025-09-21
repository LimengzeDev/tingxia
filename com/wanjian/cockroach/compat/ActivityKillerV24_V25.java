package com.wanjian.cockroach.compat;

import android.content.Intent;
import android.os.IBinder;
import android.os.Message;
import java.lang.reflect.Field;

public class ActivityKillerV24_V25 implements IActivityKiller {
   private void finish(IBinder var1) throws Exception {
      Class var3 = Class.forName("android.app.ActivityManagerNative");
      Integer var2 = 0;
      var3 = (Class)var3.getDeclaredMethod("getDefault").invoke(null);
      var3.getClass().getDeclaredMethod("finishActivity", IBinder.class, int.class, Intent.class, int.class).invoke(var3, var1, var2, null, var2);
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void finishSomeArgs(Message var1) {
      try {
         Object var5 = var1.obj;
         Field var2 = var5.getClass().getDeclaredField("arg1");
         var2.setAccessible(true);
         this.finish((IBinder)var2.get(var5));
      } catch (Throwable var4) {
         var4.printStackTrace();
         return;
      }
   }

   @Override
   public void finishLaunchActivity(Message var1) {
      try {
         Object var2 = var1.obj;
         Field var4 = var2.getClass().getDeclaredField("token");
         var4.setAccessible(true);
         this.finish((IBinder)var4.get(var2));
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
