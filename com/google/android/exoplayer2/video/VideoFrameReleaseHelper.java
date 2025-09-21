package com.google.android.exoplayer2.video;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.hardware.display.DisplayManager.DisplayListener;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.Handler.Callback;
import android.view.Choreographer;
import android.view.Display;
import android.view.Surface;
import android.view.WindowManager;
import android.view.Choreographer.FrameCallback;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;

public final class VideoFrameReleaseHelper {
   private static final long MAX_ALLOWED_ADJUSTMENT_NS = 20000000L;
   private static final int MINIMUM_FRAMES_WITHOUT_SYNC_TO_CLEAR_SURFACE_FRAME_RATE = 30;
   private static final long MINIMUM_MATCHING_FRAME_DURATION_FOR_HIGH_CONFIDENCE_NS = 5000000000L;
   private static final float MINIMUM_MEDIA_FRAME_RATE_CHANGE_FOR_UPDATE_HIGH_CONFIDENCE = 0.02F;
   private static final float MINIMUM_MEDIA_FRAME_RATE_CHANGE_FOR_UPDATE_LOW_CONFIDENCE = 1.0F;
   private static final String TAG = "VideoFrameReleaseHelper";
   private static final long VSYNC_OFFSET_PERCENTAGE = 80L;
   private static final long VSYNC_SAMPLE_UPDATE_PERIOD_MS = 500L;
   private int changeFrameRateStrategy;
   private final VideoFrameReleaseHelper.DisplayHelper displayHelper;
   private float formatFrameRate;
   private long frameIndex;
   private final FixedFrameRateEstimator frameRateEstimator = new FixedFrameRateEstimator();
   private long lastAdjustedFrameIndex;
   private long lastAdjustedReleaseTimeNs;
   private long pendingLastAdjustedFrameIndex;
   private long pendingLastAdjustedReleaseTimeNs;
   private float playbackSpeed;
   private boolean started;
   private Surface surface;
   private float surfaceMediaFrameRate;
   private float surfacePlaybackFrameRate;
   private long vsyncDurationNs;
   private long vsyncOffsetNs;
   private final VideoFrameReleaseHelper.VSyncSampler vsyncSampler;

   public VideoFrameReleaseHelper(Context var1) {
      VideoFrameReleaseHelper.DisplayHelper var2 = maybeBuildDisplayHelper(var1);
      this.displayHelper = var2;
      VideoFrameReleaseHelper.VSyncSampler var3;
      if (var2 != null) {
         var3 = VideoFrameReleaseHelper.VSyncSampler.getInstance();
      } else {
         var3 = null;
      }

      this.vsyncSampler = var3;
      this.vsyncDurationNs = -9223372036854775807L;
      this.vsyncOffsetNs = -9223372036854775807L;
      this.formatFrameRate = -1.0F;
      this.playbackSpeed = 1.0F;
      this.changeFrameRateStrategy = 0;
   }

   private static boolean adjustmentAllowed(long var0, long var2) {
      boolean var4;
      if (Math.abs(var0 - var2) <= 20000000L) {
         var4 = true;
      } else {
         var4 = false;
      }

      return var4;
   }

   private void clearSurfaceFrameRate() {
      if (Util.SDK_INT >= 30) {
         Surface var1 = this.surface;
         if (var1 != null && this.changeFrameRateStrategy != Integer.MIN_VALUE && this.surfacePlaybackFrameRate != 0.0F) {
            this.surfacePlaybackFrameRate = 0.0F;
            VideoFrameReleaseHelper.Api30.setSurfaceFrameRate(var1, 0.0F);
         }
      }
   }

   private static long closestVsync(long var0, long var2, long var4) {
      var2 += (var0 - var2) / var4 * var4;
      if (var0 <= var2) {
         var4 = var2 - var4;
      } else {
         long var6 = var4 + var2;
         var4 = var2;
         var2 = var6;
      }

      if (var2 - var0 >= var0 - var4) {
         var2 = var4;
      }

      return var2;
   }

   private static VideoFrameReleaseHelper.DisplayHelper maybeBuildDisplayHelper(Context var0) {
      VideoFrameReleaseHelper.DisplayHelper var1 = null;
      Object var2 = null;
      if (var0 != null) {
         Context var3 = var0.getApplicationContext();
         VideoFrameReleaseHelper.DisplayHelper var4 = (VideoFrameReleaseHelper.DisplayHelper)var2;
         if (Util.SDK_INT >= 17) {
            var4 = VideoFrameReleaseHelper.DisplayHelperV17.maybeBuildNewInstance(var3);
         }

         var1 = var4;
         if (var4 == null) {
            var1 = VideoFrameReleaseHelper.DisplayHelperV16.maybeBuildNewInstance(var3);
         }
      }

      return var1;
   }

   private void resetAdjustment() {
      this.frameIndex = 0L;
      this.lastAdjustedFrameIndex = -1L;
      this.pendingLastAdjustedFrameIndex = -1L;
   }

   private void updateDefaultDisplayRefreshRateParams(Display var1) {
      if (var1 != null) {
         long var2 = (long)(1.0E9 / (double)var1.getRefreshRate());
         this.vsyncDurationNs = var2;
         this.vsyncOffsetNs = var2 * 80L / 100L;
      } else {
         Log.w("VideoFrameReleaseHelper", "Unable to query display refresh rate");
         this.vsyncDurationNs = -9223372036854775807L;
         this.vsyncOffsetNs = -9223372036854775807L;
      }
   }

   private void updateSurfaceMediaFrameRate() {
      if (Util.SDK_INT >= 30 && this.surface != null) {
         float var1;
         if (this.frameRateEstimator.isSynced()) {
            var1 = this.frameRateEstimator.getFrameRate();
         } else {
            var1 = this.formatFrameRate;
         }

         float var2 = this.surfaceMediaFrameRate;
         if (var1 == var2) {
            return;
         }

         int var6;
         label61: {
            boolean var4 = true;
            float var8;
            var6 = (var8 = var1 - -1.0F) == 0.0F ? 0 : (var8 < 0.0F ? -1 : 1);
            if (var6 && var2 != -1.0F) {
               boolean var7;
               if (this.frameRateEstimator.isSynced() && this.frameRateEstimator.getMatchingFrameDurationSumNs() >= 5000000000L) {
                  var7 = true;
               } else {
                  var7 = false;
               }

               if (var7) {
                  var2 = 0.02F;
               } else {
                  var2 = 1.0F;
               }

               if (Math.abs(var1 - this.surfaceMediaFrameRate) >= var2) {
                  var6 = var4;
                  break label61;
               }
            } else {
               if (var6) {
                  var6 = var4;
                  break label61;
               }

               if (this.frameRateEstimator.getFramesWithoutSyncCount() >= 30) {
                  var6 = var4;
                  break label61;
               }
            }

            var6 = 0;
         }

         if (var6) {
            this.surfaceMediaFrameRate = var1;
            this.updateSurfacePlaybackFrameRate(false);
         }
      }
   }

   private void updateSurfacePlaybackFrameRate(boolean var1) {
      if (Util.SDK_INT >= 30) {
         Surface var5 = this.surface;
         if (var5 != null && this.changeFrameRateStrategy != Integer.MIN_VALUE) {
            float var3 = 0.0F;
            float var2 = var3;
            if (this.started) {
               float var4 = this.surfaceMediaFrameRate;
               var2 = var3;
               if (var4 != -1.0F) {
                  var2 = this.playbackSpeed * var4;
               }
            }

            if (!var1 && this.surfacePlaybackFrameRate == var2) {
               return;
            }

            this.surfacePlaybackFrameRate = var2;
            VideoFrameReleaseHelper.Api30.setSurfaceFrameRate(var5, var2);
         }
      }
   }

   public long adjustReleaseTime(long var1) {
      if (this.lastAdjustedFrameIndex != -1L && this.frameRateEstimator.isSynced()) {
         long var3 = this.frameRateEstimator.getFrameDurationNs();
         var3 = this.lastAdjustedReleaseTimeNs + (long)((float)(var3 * (this.frameIndex - this.lastAdjustedFrameIndex)) / this.playbackSpeed);
         if (adjustmentAllowed(var1, var3)) {
            var1 = var3;
         } else {
            this.resetAdjustment();
         }
      }

      this.pendingLastAdjustedFrameIndex = this.frameIndex;
      this.pendingLastAdjustedReleaseTimeNs = var1;
      VideoFrameReleaseHelper.VSyncSampler var5 = this.vsyncSampler;
      if (var5 != null && this.vsyncDurationNs != -9223372036854775807L) {
         long var7 = var5.sampledVsyncTimeNs;
         return var7 == -9223372036854775807L ? var1 : closestVsync(var1, var7, this.vsyncDurationNs) - this.vsyncOffsetNs;
      } else {
         return var1;
      }
   }

   public void onFormatChanged(float var1) {
      this.formatFrameRate = var1;
      this.frameRateEstimator.reset();
      this.updateSurfaceMediaFrameRate();
   }

   public void onNextFrame(long var1) {
      long var3 = this.pendingLastAdjustedFrameIndex;
      if (var3 != -1L) {
         this.lastAdjustedFrameIndex = var3;
         this.lastAdjustedReleaseTimeNs = this.pendingLastAdjustedReleaseTimeNs;
      }

      this.frameIndex++;
      this.frameRateEstimator.onNextFrame(var1 * 1000L);
      this.updateSurfaceMediaFrameRate();
   }

   public void onPlaybackSpeed(float var1) {
      this.playbackSpeed = var1;
      this.resetAdjustment();
      this.updateSurfacePlaybackFrameRate(false);
   }

   public void onPositionReset() {
      this.resetAdjustment();
   }

   public void onStarted() {
      this.started = true;
      this.resetAdjustment();
      if (this.displayHelper != null) {
         Assertions.checkNotNull(this.vsyncSampler).addObserver();
         this.displayHelper.register(new VideoFrameReleaseHelper$$ExternalSyntheticLambda0(this));
      }

      this.updateSurfacePlaybackFrameRate(false);
   }

   public void onStopped() {
      this.started = false;
      VideoFrameReleaseHelper.DisplayHelper var1 = this.displayHelper;
      if (var1 != null) {
         var1.unregister();
         Assertions.checkNotNull(this.vsyncSampler).removeObserver();
      }

      this.clearSurfaceFrameRate();
   }

   public void onSurfaceChanged(Surface var1) {
      Surface var2 = var1;
      if (var1 instanceof DummySurface) {
         var2 = null;
      }

      if (this.surface != var2) {
         this.clearSurfaceFrameRate();
         this.surface = var2;
         this.updateSurfacePlaybackFrameRate(true);
      }
   }

   public void setChangeFrameRateStrategy(int var1) {
      if (this.changeFrameRateStrategy != var1) {
         this.changeFrameRateStrategy = var1;
         this.updateSurfacePlaybackFrameRate(true);
      }
   }

   private static final class Api30 {
      public static void setSurfaceFrameRate(Surface var0, float var1) {
         byte var2;
         if (var1 == 0.0F) {
            var2 = 0;
         } else {
            var2 = 1;
         }

         try {
            var0.setFrameRate(var1, var2);
         } catch (IllegalStateException var3) {
            Log.e("VideoFrameReleaseHelper", "Failed to call Surface.setFrameRate", var3);
         }
      }
   }

   private interface DisplayHelper {
      void register(VideoFrameReleaseHelper.DisplayHelper.Listener var1);

      void unregister();

      public interface Listener {
         void onDefaultDisplayChanged(Display var1);
      }
   }

   private static final class DisplayHelperV16 implements VideoFrameReleaseHelper.DisplayHelper {
      private final WindowManager windowManager;

      private DisplayHelperV16(WindowManager var1) {
         this.windowManager = var1;
      }

      public static VideoFrameReleaseHelper.DisplayHelper maybeBuildNewInstance(Context var0) {
         WindowManager var1 = (WindowManager)var0.getSystemService("window");
         VideoFrameReleaseHelper.DisplayHelperV16 var2;
         if (var1 != null) {
            var2 = new VideoFrameReleaseHelper.DisplayHelperV16(var1);
         } else {
            var2 = null;
         }

         return var2;
      }

      @Override
      public void register(VideoFrameReleaseHelper.DisplayHelper.Listener var1) {
         var1.onDefaultDisplayChanged(this.windowManager.getDefaultDisplay());
      }

      @Override
      public void unregister() {
      }
   }

   private static final class DisplayHelperV17 implements VideoFrameReleaseHelper.DisplayHelper, DisplayListener {
      private final DisplayManager displayManager;
      private VideoFrameReleaseHelper.DisplayHelper.Listener listener;

      private DisplayHelperV17(DisplayManager var1) {
         this.displayManager = var1;
      }

      private Display getDefaultDisplay() {
         return this.displayManager.getDisplay(0);
      }

      public static VideoFrameReleaseHelper.DisplayHelper maybeBuildNewInstance(Context var0) {
         DisplayManager var1 = (DisplayManager)var0.getSystemService("display");
         VideoFrameReleaseHelper.DisplayHelperV17 var2;
         if (var1 != null) {
            var2 = new VideoFrameReleaseHelper.DisplayHelperV17(var1);
         } else {
            var2 = null;
         }

         return var2;
      }

      public void onDisplayAdded(int var1) {
      }

      public void onDisplayChanged(int var1) {
         VideoFrameReleaseHelper.DisplayHelper.Listener var2 = this.listener;
         if (var2 != null && var1 == 0) {
            var2.onDefaultDisplayChanged(this.getDefaultDisplay());
         }
      }

      public void onDisplayRemoved(int var1) {
      }

      @Override
      public void register(VideoFrameReleaseHelper.DisplayHelper.Listener var1) {
         this.listener = var1;
         this.displayManager.registerDisplayListener(this, Util.createHandlerForCurrentLooper());
         var1.onDefaultDisplayChanged(this.getDefaultDisplay());
      }

      @Override
      public void unregister() {
         this.displayManager.unregisterDisplayListener(this);
         this.listener = null;
      }
   }

   private static final class VSyncSampler implements FrameCallback, Callback {
      private static final int CREATE_CHOREOGRAPHER = 0;
      private static final VideoFrameReleaseHelper.VSyncSampler INSTANCE = new VideoFrameReleaseHelper.VSyncSampler();
      private static final int MSG_ADD_OBSERVER = 1;
      private static final int MSG_REMOVE_OBSERVER = 2;
      private Choreographer choreographer;
      private final HandlerThread choreographerOwnerThread;
      private final Handler handler;
      private int observerCount;
      public volatile long sampledVsyncTimeNs = -9223372036854775807L;

      private VSyncSampler() {
         HandlerThread var1 = new HandlerThread("ExoPlayer:FrameReleaseChoreographer");
         this.choreographerOwnerThread = var1;
         var1.start();
         Handler var2 = Util.createHandler(var1.getLooper(), this);
         this.handler = var2;
         var2.sendEmptyMessage(0);
      }

      private void addObserverInternal() {
         Choreographer var2 = this.choreographer;
         if (var2 != null) {
            int var1 = this.observerCount + 1;
            this.observerCount = var1;
            if (var1 == 1) {
               var2.postFrameCallback(this);
            }
         }
      }

      private void createChoreographerInstanceInternal() {
         try {
            this.choreographer = Choreographer.getInstance();
         } catch (RuntimeException var2) {
            Log.w("VideoFrameReleaseHelper", "Vsync sampling disabled due to platform error", var2);
         }
      }

      public static VideoFrameReleaseHelper.VSyncSampler getInstance() {
         return INSTANCE;
      }

      private void removeObserverInternal() {
         Choreographer var2 = this.choreographer;
         if (var2 != null) {
            int var1 = this.observerCount - 1;
            this.observerCount = var1;
            if (var1 == 0) {
               var2.removeFrameCallback(this);
               this.sampledVsyncTimeNs = -9223372036854775807L;
            }
         }
      }

      public void addObserver() {
         this.handler.sendEmptyMessage(1);
      }

      public void doFrame(long var1) {
         this.sampledVsyncTimeNs = var1;
         Assertions.checkNotNull(this.choreographer).postFrameCallbackDelayed(this, 500L);
      }

      public boolean handleMessage(Message var1) {
         int var2 = var1.what;
         if (var2 != 0) {
            if (var2 != 1) {
               if (var2 != 2) {
                  return false;
               } else {
                  this.removeObserverInternal();
                  return true;
               }
            } else {
               this.addObserverInternal();
               return true;
            }
         } else {
            this.createChoreographerInstanceInternal();
            return true;
         }
      }

      public void removeObserver() {
         this.handler.sendEmptyMessage(2);
      }
   }
}
