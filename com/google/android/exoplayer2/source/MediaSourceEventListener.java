package com.google.android.exoplayer2.source;

import android.os.Handler;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.util.concurrent.CopyOnWriteArrayList;

public interface MediaSourceEventListener {
   void onDownstreamFormatChanged(int var1, MediaSource.MediaPeriodId var2, MediaLoadData var3);

   void onLoadCanceled(int var1, MediaSource.MediaPeriodId var2, LoadEventInfo var3, MediaLoadData var4);

   void onLoadCompleted(int var1, MediaSource.MediaPeriodId var2, LoadEventInfo var3, MediaLoadData var4);

   void onLoadError(int var1, MediaSource.MediaPeriodId var2, LoadEventInfo var3, MediaLoadData var4, IOException var5, boolean var6);

   void onLoadStarted(int var1, MediaSource.MediaPeriodId var2, LoadEventInfo var3, MediaLoadData var4);

   void onUpstreamDiscarded(int var1, MediaSource.MediaPeriodId var2, MediaLoadData var3);

   public static class EventDispatcher {
      private final CopyOnWriteArrayList<MediaSourceEventListener.EventDispatcher.ListenerAndHandler> listenerAndHandlers;
      public final MediaSource.MediaPeriodId mediaPeriodId;
      private final long mediaTimeOffsetMs;
      public final int windowIndex;

      public EventDispatcher() {
         this(new CopyOnWriteArrayList<>(), 0, null, 0L);
      }

      private EventDispatcher(
         CopyOnWriteArrayList<MediaSourceEventListener.EventDispatcher.ListenerAndHandler> var1, int var2, MediaSource.MediaPeriodId var3, long var4
      ) {
         this.listenerAndHandlers = var1;
         this.windowIndex = var2;
         this.mediaPeriodId = var3;
         this.mediaTimeOffsetMs = var4;
      }

      private long adjustMediaTime(long var1) {
         long var3 = Util.usToMs(var1);
         var1 = -9223372036854775807L;
         if (var3 != -9223372036854775807L) {
            var1 = this.mediaTimeOffsetMs + var3;
         }

         return var1;
      }

      public void addEventListener(Handler var1, MediaSourceEventListener var2) {
         Assertions.checkNotNull(var1);
         Assertions.checkNotNull(var2);
         this.listenerAndHandlers.add(new MediaSourceEventListener.EventDispatcher.ListenerAndHandler(var1, var2));
      }

      public void downstreamFormatChanged(int var1, Format var2, int var3, Object var4, long var5) {
         this.downstreamFormatChanged(new MediaLoadData(1, var1, var2, var3, var4, this.adjustMediaTime(var5), -9223372036854775807L));
      }

      public void downstreamFormatChanged(MediaLoadData var1) {
         for (MediaSourceEventListener.EventDispatcher.ListenerAndHandler var4 : this.listenerAndHandlers) {
            MediaSourceEventListener var3 = var4.listener;
            Util.postOrRun(var4.handler, new MediaSourceEventListener$EventDispatcher$$ExternalSyntheticLambda4(this, var3, var1));
         }
      }

      public void loadCanceled(LoadEventInfo var1, int var2) {
         this.loadCanceled(var1, var2, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
      }

      public void loadCanceled(LoadEventInfo var1, int var2, int var3, Format var4, int var5, Object var6, long var7, long var9) {
         this.loadCanceled(var1, new MediaLoadData(var2, var3, var4, var5, var6, this.adjustMediaTime(var7), this.adjustMediaTime(var9)));
      }

      public void loadCanceled(LoadEventInfo var1, MediaLoadData var2) {
         for (MediaSourceEventListener.EventDispatcher.ListenerAndHandler var5 : this.listenerAndHandlers) {
            MediaSourceEventListener var4 = var5.listener;
            Util.postOrRun(var5.handler, new MediaSourceEventListener$EventDispatcher$$ExternalSyntheticLambda0(this, var4, var1, var2));
         }
      }

      public void loadCompleted(LoadEventInfo var1, int var2) {
         this.loadCompleted(var1, var2, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
      }

      public void loadCompleted(LoadEventInfo var1, int var2, int var3, Format var4, int var5, Object var6, long var7, long var9) {
         this.loadCompleted(var1, new MediaLoadData(var2, var3, var4, var5, var6, this.adjustMediaTime(var7), this.adjustMediaTime(var9)));
      }

      public void loadCompleted(LoadEventInfo var1, MediaLoadData var2) {
         for (MediaSourceEventListener.EventDispatcher.ListenerAndHandler var5 : this.listenerAndHandlers) {
            MediaSourceEventListener var4 = var5.listener;
            Util.postOrRun(var5.handler, new MediaSourceEventListener$EventDispatcher$$ExternalSyntheticLambda1(this, var4, var1, var2));
         }
      }

      public void loadError(LoadEventInfo var1, int var2, int var3, Format var4, int var5, Object var6, long var7, long var9, IOException var11, boolean var12) {
         this.loadError(var1, new MediaLoadData(var2, var3, var4, var5, var6, this.adjustMediaTime(var7), this.adjustMediaTime(var9)), var11, var12);
      }

      public void loadError(LoadEventInfo var1, int var2, IOException var3, boolean var4) {
         this.loadError(var1, var2, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, var3, var4);
      }

      public void loadError(LoadEventInfo var1, MediaLoadData var2, IOException var3, boolean var4) {
         for (MediaSourceEventListener.EventDispatcher.ListenerAndHandler var7 : this.listenerAndHandlers) {
            MediaSourceEventListener var6 = var7.listener;
            Util.postOrRun(var7.handler, new MediaSourceEventListener$EventDispatcher$$ExternalSyntheticLambda3(this, var6, var1, var2, var3, var4));
         }
      }

      public void loadStarted(LoadEventInfo var1, int var2) {
         this.loadStarted(var1, var2, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
      }

      public void loadStarted(LoadEventInfo var1, int var2, int var3, Format var4, int var5, Object var6, long var7, long var9) {
         this.loadStarted(var1, new MediaLoadData(var2, var3, var4, var5, var6, this.adjustMediaTime(var7), this.adjustMediaTime(var9)));
      }

      public void loadStarted(LoadEventInfo var1, MediaLoadData var2) {
         for (MediaSourceEventListener.EventDispatcher.ListenerAndHandler var4 : this.listenerAndHandlers) {
            MediaSourceEventListener var5 = var4.listener;
            Util.postOrRun(var4.handler, new MediaSourceEventListener$EventDispatcher$$ExternalSyntheticLambda2(this, var5, var1, var2));
         }
      }

      public void removeEventListener(MediaSourceEventListener var1) {
         for (MediaSourceEventListener.EventDispatcher.ListenerAndHandler var3 : this.listenerAndHandlers) {
            if (var3.listener == var1) {
               this.listenerAndHandlers.remove(var3);
            }
         }
      }

      public void upstreamDiscarded(int var1, long var2, long var4) {
         this.upstreamDiscarded(new MediaLoadData(1, var1, null, 3, null, this.adjustMediaTime(var2), this.adjustMediaTime(var4)));
      }

      public void upstreamDiscarded(MediaLoadData var1) {
         MediaSource.MediaPeriodId var2 = (MediaSource.MediaPeriodId)Assertions.checkNotNull(this.mediaPeriodId);

         for (MediaSourceEventListener.EventDispatcher.ListenerAndHandler var3 : this.listenerAndHandlers) {
            MediaSourceEventListener var5 = var3.listener;
            Util.postOrRun(var3.handler, new MediaSourceEventListener$EventDispatcher$$ExternalSyntheticLambda5(this, var5, var2, var1));
         }
      }

      public MediaSourceEventListener.EventDispatcher withParameters(int var1, MediaSource.MediaPeriodId var2, long var3) {
         return new MediaSourceEventListener.EventDispatcher(this.listenerAndHandlers, var1, var2, var3);
      }

      private static final class ListenerAndHandler {
         public Handler handler;
         public MediaSourceEventListener listener;

         public ListenerAndHandler(Handler var1, MediaSourceEventListener var2) {
            this.handler = var1;
            this.listener = var2;
         }
      }
   }
}
