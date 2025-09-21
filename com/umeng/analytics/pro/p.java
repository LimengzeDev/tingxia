package com.umeng.analytics.pro;

import com.umeng.analytics.AnalyticsConfig;
import java.lang.Thread.UncaughtExceptionHandler;

public class p implements UncaughtExceptionHandler {
   private UncaughtExceptionHandler a;
   private t b;

   public p() {
      if (Thread.getDefaultUncaughtExceptionHandler() != this) {
         this.a = Thread.getDefaultUncaughtExceptionHandler();
         Thread.setDefaultUncaughtExceptionHandler(this);
      }
   }

   private void a(Throwable var1) {
      if (AnalyticsConfig.CATCH_EXCEPTION) {
         this.b.a(var1);
      } else {
         this.b.a(null);
      }
   }

   public void a(t var1) {
      this.b = var1;
   }

   @Override
   public void uncaughtException(Thread var1, Throwable var2) {
      this.a(var2);
      UncaughtExceptionHandler var3 = this.a;
      if (var3 != null && var3 != Thread.getDefaultUncaughtExceptionHandler()) {
         this.a.uncaughtException(var1, var2);
      }
   }
}
