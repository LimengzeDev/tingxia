package com.google.android.exoplayer2.drm;

import android.os.Handler;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.util.concurrent.CopyOnWriteArrayList;

public interface DrmSessionEventListener {
   void onDrmKeysLoaded(int var1, MediaSource.MediaPeriodId var2);

   void onDrmKeysRemoved(int var1, MediaSource.MediaPeriodId var2);

   void onDrmKeysRestored(int var1, MediaSource.MediaPeriodId var2);

   @Deprecated
   void onDrmSessionAcquired(int var1, MediaSource.MediaPeriodId var2);

   void onDrmSessionAcquired(int var1, MediaSource.MediaPeriodId var2, int var3);

   void onDrmSessionManagerError(int var1, MediaSource.MediaPeriodId var2, Exception var3);

   void onDrmSessionReleased(int var1, MediaSource.MediaPeriodId var2);

   public static class EventDispatcher {
      private final CopyOnWriteArrayList<DrmSessionEventListener.EventDispatcher.ListenerAndHandler> listenerAndHandlers;
      public final MediaSource.MediaPeriodId mediaPeriodId;
      public final int windowIndex;

      public EventDispatcher() {
         this(new CopyOnWriteArrayList<>(), 0, null);
      }

      private EventDispatcher(CopyOnWriteArrayList<DrmSessionEventListener.EventDispatcher.ListenerAndHandler> var1, int var2, MediaSource.MediaPeriodId var3) {
         this.listenerAndHandlers = var1;
         this.windowIndex = var2;
         this.mediaPeriodId = var3;
      }

      public void addEventListener(Handler var1, DrmSessionEventListener var2) {
         Assertions.checkNotNull(var1);
         Assertions.checkNotNull(var2);
         this.listenerAndHandlers.add(new DrmSessionEventListener.EventDispatcher.ListenerAndHandler(var1, var2));
      }

      public void drmKeysLoaded() {
         for (DrmSessionEventListener.EventDispatcher.ListenerAndHandler var3 : this.listenerAndHandlers) {
            DrmSessionEventListener var2 = var3.listener;
            Util.postOrRun(var3.handler, new DrmSessionEventListener$EventDispatcher$$ExternalSyntheticLambda0(this, var2));
         }
      }

      public void drmKeysRemoved() {
         for (DrmSessionEventListener.EventDispatcher.ListenerAndHandler var1 : this.listenerAndHandlers) {
            DrmSessionEventListener var3 = var1.listener;
            Util.postOrRun(var1.handler, new DrmSessionEventListener$EventDispatcher$$ExternalSyntheticLambda1(this, var3));
         }
      }

      public void drmKeysRestored() {
         for (DrmSessionEventListener.EventDispatcher.ListenerAndHandler var3 : this.listenerAndHandlers) {
            DrmSessionEventListener var1 = var3.listener;
            Util.postOrRun(var3.handler, new DrmSessionEventListener$EventDispatcher$$ExternalSyntheticLambda2(this, var1));
         }
      }

      public void drmSessionAcquired(int var1) {
         for (DrmSessionEventListener.EventDispatcher.ListenerAndHandler var2 : this.listenerAndHandlers) {
            DrmSessionEventListener var3 = var2.listener;
            Util.postOrRun(var2.handler, new DrmSessionEventListener$EventDispatcher$$ExternalSyntheticLambda4(this, var3, var1));
         }
      }

      public void drmSessionManagerError(Exception var1) {
         for (DrmSessionEventListener.EventDispatcher.ListenerAndHandler var3 : this.listenerAndHandlers) {
            DrmSessionEventListener var4 = var3.listener;
            Util.postOrRun(var3.handler, new DrmSessionEventListener$EventDispatcher$$ExternalSyntheticLambda5(this, var4, var1));
         }
      }

      public void drmSessionReleased() {
         for (DrmSessionEventListener.EventDispatcher.ListenerAndHandler var2 : this.listenerAndHandlers) {
            DrmSessionEventListener var3 = var2.listener;
            Util.postOrRun(var2.handler, new DrmSessionEventListener$EventDispatcher$$ExternalSyntheticLambda3(this, var3));
         }
      }

      public void removeEventListener(DrmSessionEventListener var1) {
         for (DrmSessionEventListener.EventDispatcher.ListenerAndHandler var2 : this.listenerAndHandlers) {
            if (var2.listener == var1) {
               this.listenerAndHandlers.remove(var2);
            }
         }
      }

      public DrmSessionEventListener.EventDispatcher withParameters(int var1, MediaSource.MediaPeriodId var2) {
         return new DrmSessionEventListener.EventDispatcher(this.listenerAndHandlers, var1, var2);
      }

      private static final class ListenerAndHandler {
         public Handler handler;
         public DrmSessionEventListener listener;

         public ListenerAndHandler(Handler var1, DrmSessionEventListener var2) {
            this.handler = var1;
            this.listener = var2;
         }
      }
   }
}
