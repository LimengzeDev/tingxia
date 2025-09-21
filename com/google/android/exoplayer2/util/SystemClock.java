package com.google.android.exoplayer2.util;

import android.os.Handler;
import android.os.Looper;
import android.os.Handler.Callback;

public class SystemClock implements Clock {
   protected SystemClock() {
   }

   @Override
   public HandlerWrapper createHandler(Looper var1, Callback var2) {
      return new SystemHandlerWrapper(new Handler(var1, var2));
   }

   @Override
   public long currentTimeMillis() {
      return System.currentTimeMillis();
   }

   @Override
   public long elapsedRealtime() {
      return android.os.SystemClock.elapsedRealtime();
   }

   @Override
   public void onThreadBlocked() {
   }

   @Override
   public long uptimeMillis() {
      return android.os.SystemClock.uptimeMillis();
   }
}
