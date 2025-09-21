package com.google.android.exoplayer2.upstream;

import android.os.Handler;
import com.google.android.exoplayer2.upstream.BandwidthMeter.EventListener;
import com.google.android.exoplayer2.util.Assertions;
import java.util.concurrent.CopyOnWriteArrayList;

public final class BandwidthMeter$EventListener$EventDispatcher {
   private final CopyOnWriteArrayList<BandwidthMeter$EventListener$EventDispatcher.HandlerAndListener> listeners = new CopyOnWriteArrayList<>();

   public void addListener(Handler var1, EventListener var2) {
      Assertions.checkNotNull(var1);
      Assertions.checkNotNull(var2);
      this.removeListener(var2);
      this.listeners.add(new BandwidthMeter$EventListener$EventDispatcher.HandlerAndListener(var1, var2));
   }

   public void bandwidthSample(int var1, long var2, long var4) {
      for (BandwidthMeter$EventListener$EventDispatcher.HandlerAndListener var6 : this.listeners) {
         if (!var6.released) {
            var6.handler.post(new BandwidthMeter$EventListener$EventDispatcher$$ExternalSyntheticLambda0(var6, var1, var2, var4));
         }
      }
   }

   public void removeListener(EventListener var1) {
      for (BandwidthMeter$EventListener$EventDispatcher.HandlerAndListener var3 : this.listeners) {
         if (var3.listener == var1) {
            var3.release();
            this.listeners.remove(var3);
         }
      }
   }

   private static final class HandlerAndListener {
      private final Handler handler;
      private final EventListener listener;
      private boolean released;

      public HandlerAndListener(Handler var1, EventListener var2) {
         this.handler = var1;
         this.listener = var2;
      }

      public void release() {
         this.released = true;
      }
   }
}
