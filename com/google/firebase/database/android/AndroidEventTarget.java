package com.google.firebase.database.android;

import android.os.Handler;
import android.os.Looper;
import com.google.firebase.database.core.EventTarget;

public class AndroidEventTarget implements EventTarget {
   private final Handler handler = new Handler(Looper.getMainLooper());

   @Override
   public void postEvent(Runnable var1) {
      this.handler.post(var1);
   }

   @Override
   public void restart() {
   }

   @Override
   public void shutdown() {
   }
}
