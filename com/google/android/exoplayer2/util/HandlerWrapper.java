package com.google.android.exoplayer2.util;

import android.os.Looper;

public interface HandlerWrapper {
   Looper getLooper();

   boolean hasMessages(int var1);

   HandlerWrapper.Message obtainMessage(int var1);

   HandlerWrapper.Message obtainMessage(int var1, int var2, int var3);

   HandlerWrapper.Message obtainMessage(int var1, int var2, int var3, Object var4);

   HandlerWrapper.Message obtainMessage(int var1, Object var2);

   boolean post(Runnable var1);

   boolean postAtFrontOfQueue(Runnable var1);

   boolean postDelayed(Runnable var1, long var2);

   void removeCallbacksAndMessages(Object var1);

   void removeMessages(int var1);

   boolean sendEmptyMessage(int var1);

   boolean sendEmptyMessageAtTime(int var1, long var2);

   boolean sendEmptyMessageDelayed(int var1, int var2);

   boolean sendMessageAtFrontOfQueue(HandlerWrapper.Message var1);

   public interface Message {
      HandlerWrapper getTarget();

      void sendToTarget();
   }
}
