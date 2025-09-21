package com.wanjian.cockroach.compat;

import android.content.Intent;
import android.os.IBinder;
import android.os.Message;
import java.lang.reflect.Field;

public class ActivityKillerV21_V23 implements IActivityKiller {
   private void finish(IBinder var1) throws Exception {
      Object var2 = Class.forName("android.app.ActivityManagerNative").getDeclaredMethod("getDefault").invoke(null);
      var2.getClass().getDeclaredMethod("finishActivity", IBinder.class, int.class, Intent.class, boolean.class).invoke(var2, var1, 0, null, false);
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
      try {
         this.finish((IBinder)var1.obj);
      } catch (Exception var2) {
         var2.printStackTrace();
      }
   }

   @Override
   public void finishResumeActivity(Message var1) {
      try {
         this.finish((IBinder)var1.obj);
      } catch (Exception var2) {
         var2.printStackTrace();
      }
   }

   @Override
   public void finishStopActivity(Message var1) {
      try {
         this.finish((IBinder)var1.obj);
      } catch (Exception var2) {
         var2.printStackTrace();
      }
   }
}
