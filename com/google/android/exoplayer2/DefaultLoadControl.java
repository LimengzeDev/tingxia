package com.google.android.exoplayer2;

import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.DefaultAllocator;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;

public class DefaultLoadControl implements LoadControl {
   public static final int DEFAULT_AUDIO_BUFFER_SIZE = 13107200;
   public static final int DEFAULT_BACK_BUFFER_DURATION_MS = 0;
   public static final int DEFAULT_BUFFER_FOR_PLAYBACK_AFTER_REBUFFER_MS = 5000;
   public static final int DEFAULT_BUFFER_FOR_PLAYBACK_MS = 2500;
   public static final int DEFAULT_CAMERA_MOTION_BUFFER_SIZE = 131072;
   public static final int DEFAULT_IMAGE_BUFFER_SIZE = 131072;
   public static final int DEFAULT_MAX_BUFFER_MS = 50000;
   public static final int DEFAULT_METADATA_BUFFER_SIZE = 131072;
   public static final int DEFAULT_MIN_BUFFER_MS = 50000;
   public static final int DEFAULT_MIN_BUFFER_SIZE = 13107200;
   public static final int DEFAULT_MUXED_BUFFER_SIZE = 144310272;
   public static final boolean DEFAULT_PRIORITIZE_TIME_OVER_SIZE_THRESHOLDS = false;
   public static final boolean DEFAULT_RETAIN_BACK_BUFFER_FROM_KEYFRAME = false;
   public static final int DEFAULT_TARGET_BUFFER_BYTES = -1;
   public static final int DEFAULT_TEXT_BUFFER_SIZE = 131072;
   public static final int DEFAULT_VIDEO_BUFFER_SIZE = 131072000;
   private final DefaultAllocator allocator;
   private final long backBufferDurationUs;
   private final long bufferForPlaybackAfterRebufferUs;
   private final long bufferForPlaybackUs;
   private boolean isLoading;
   private final long maxBufferUs;
   private final long minBufferUs;
   private final boolean prioritizeTimeOverSizeThresholds;
   private final boolean retainBackBufferFromKeyframe;
   private int targetBufferBytes;
   private final int targetBufferBytesOverwrite;

   public DefaultLoadControl() {
      this(new DefaultAllocator(true, 65536), 50000, 50000, 2500, 5000, -1, false, 0, false);
   }

   protected DefaultLoadControl(DefaultAllocator var1, int var2, int var3, int var4, int var5, int var6, boolean var7, int var8, boolean var9) {
      assertGreaterOrEqual(var4, 0, "bufferForPlaybackMs", "0");
      assertGreaterOrEqual(var5, 0, "bufferForPlaybackAfterRebufferMs", "0");
      assertGreaterOrEqual(var2, var4, "minBufferMs", "bufferForPlaybackMs");
      assertGreaterOrEqual(var2, var5, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
      assertGreaterOrEqual(var3, var2, "maxBufferMs", "minBufferMs");
      assertGreaterOrEqual(var8, 0, "backBufferDurationMs", "0");
      this.allocator = var1;
      this.minBufferUs = Util.msToUs((long)var2);
      this.maxBufferUs = Util.msToUs((long)var3);
      this.bufferForPlaybackUs = Util.msToUs((long)var4);
      this.bufferForPlaybackAfterRebufferUs = Util.msToUs((long)var5);
      this.targetBufferBytesOverwrite = var6;
      if (var6 == -1) {
         var6 = 13107200;
      }

      this.targetBufferBytes = var6;
      this.prioritizeTimeOverSizeThresholds = var7;
      this.backBufferDurationUs = Util.msToUs((long)var8);
      this.retainBackBufferFromKeyframe = var9;
   }

   private static void assertGreaterOrEqual(int var0, int var1, String var2, String var3) {
      boolean var4;
      if (var0 >= var1) {
         var4 = true;
      } else {
         var4 = false;
      }

      StringBuilder var5 = new StringBuilder(String.valueOf(var2).length() + 21 + String.valueOf(var3).length());
      var5.append(var2);
      var5.append(" cannot be less than ");
      var5.append(var3);
      Assertions.checkArgument(var4, var5.toString());
   }

   private static int getDefaultBufferSize(int var0) {
      switch (var0) {
         case -2:
            return 0;
         case -1:
         default:
            throw new IllegalArgumentException();
         case 0:
            return 144310272;
         case 1:
            return 13107200;
         case 2:
            return 131072000;
         case 3:
         case 4:
         case 5:
         case 6:
            return 131072;
      }
   }

   private void reset(boolean var1) {
      int var3 = this.targetBufferBytesOverwrite;
      int var2 = var3;
      if (var3 == -1) {
         var2 = 13107200;
      }

      this.targetBufferBytes = var2;
      this.isLoading = false;
      if (var1) {
         this.allocator.reset();
      }
   }

   protected int calculateTargetBufferBytes(Renderer[] var1, ExoTrackSelection[] var2) {
      int var3 = 0;
      int var4 = 0;

      while (var3 < var1.length) {
         int var5 = var4;
         if (var2[var3] != null) {
            var5 = var4 + getDefaultBufferSize(var1[var3].getTrackType());
         }

         var3++;
         var4 = var5;
      }

      return Math.max(13107200, var4);
   }

   @Override
   public Allocator getAllocator() {
      return this.allocator;
   }

   @Override
   public long getBackBufferDurationUs() {
      return this.backBufferDurationUs;
   }

   @Override
   public void onPrepared() {
      this.reset(false);
   }

   @Override
   public void onReleased() {
      this.reset(true);
   }

   @Override
   public void onStopped() {
      this.reset(true);
   }

   @Override
   public void onTracksSelected(Renderer[] var1, TrackGroupArray var2, ExoTrackSelection[] var3) {
      int var5 = this.targetBufferBytesOverwrite;
      int var4 = var5;
      if (var5 == -1) {
         var4 = this.calculateTargetBufferBytes(var1, var3);
      }

      this.targetBufferBytes = var4;
      this.allocator.setTargetBufferSize(var4);
   }

   @Override
   public boolean retainBackBufferFromKeyframe() {
      return this.retainBackBufferFromKeyframe;
   }

   @Override
   public boolean shouldContinueLoading(long var1, long var3, float var5) {
      int var6 = this.allocator.getTotalBytesAllocated();
      int var7 = this.targetBufferBytes;
      boolean var11 = true;
      boolean var13;
      if (var6 >= var7) {
         var13 = true;
      } else {
         var13 = false;
      }

      long var8 = this.minBufferUs;
      var1 = var8;
      if (var5 > 1.0F) {
         var1 = Math.min(Util.getMediaDurationForPlayoutDuration(var8, var5), this.maxBufferUs);
      }

      if (var3 < Math.max(var1, 500000L)) {
         boolean var10 = var11;
         if (!this.prioritizeTimeOverSizeThresholds) {
            if (!var13) {
               var10 = var11;
            } else {
               var10 = false;
            }
         }

         this.isLoading = var10;
         if (!var10 && var3 < 500000L) {
            Log.w("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
         }
      } else if (var3 >= this.maxBufferUs || var13) {
         this.isLoading = false;
      }

      return this.isLoading;
   }

   @Override
   public boolean shouldStartPlayback(long var1, float var3, boolean var4, long var5) {
      long var9 = Util.getPlayoutDurationForMediaDuration(var1, var3);
      if (var4) {
         var1 = this.bufferForPlaybackAfterRebufferUs;
      } else {
         var1 = this.bufferForPlaybackUs;
      }

      long var7 = var1;
      if (var5 != -9223372036854775807L) {
         var7 = Math.min(var5 / 2L, var1);
      }

      if (var7 <= 0L || var9 >= var7 || !this.prioritizeTimeOverSizeThresholds && this.allocator.getTotalBytesAllocated() >= this.targetBufferBytes) {
         var4 = true;
      } else {
         var4 = false;
      }

      return var4;
   }

   public static final class Builder {
      private DefaultAllocator allocator;
      private int backBufferDurationMs;
      private int bufferForPlaybackAfterRebufferMs;
      private int bufferForPlaybackMs;
      private boolean buildCalled;
      private int maxBufferMs;
      private int minBufferMs = 50000;
      private boolean prioritizeTimeOverSizeThresholds;
      private boolean retainBackBufferFromKeyframe;
      private int targetBufferBytes;

      public Builder() {
         this.maxBufferMs = 50000;
         this.bufferForPlaybackMs = 2500;
         this.bufferForPlaybackAfterRebufferMs = 5000;
         this.targetBufferBytes = -1;
         this.prioritizeTimeOverSizeThresholds = false;
         this.backBufferDurationMs = 0;
         this.retainBackBufferFromKeyframe = false;
      }

      public DefaultLoadControl build() {
         Assertions.checkState(this.buildCalled ^ true);
         this.buildCalled = true;
         if (this.allocator == null) {
            this.allocator = new DefaultAllocator(true, 65536);
         }

         return new DefaultLoadControl(
            this.allocator,
            this.minBufferMs,
            this.maxBufferMs,
            this.bufferForPlaybackMs,
            this.bufferForPlaybackAfterRebufferMs,
            this.targetBufferBytes,
            this.prioritizeTimeOverSizeThresholds,
            this.backBufferDurationMs,
            this.retainBackBufferFromKeyframe
         );
      }

      @Deprecated
      public DefaultLoadControl createDefaultLoadControl() {
         return this.build();
      }

      public DefaultLoadControl.Builder setAllocator(DefaultAllocator var1) {
         Assertions.checkState(this.buildCalled ^ true);
         this.allocator = var1;
         return this;
      }

      public DefaultLoadControl.Builder setBackBuffer(int var1, boolean var2) {
         Assertions.checkState(this.buildCalled ^ true);
         DefaultLoadControl.assertGreaterOrEqual(var1, 0, "backBufferDurationMs", "0");
         this.backBufferDurationMs = var1;
         this.retainBackBufferFromKeyframe = var2;
         return this;
      }

      public DefaultLoadControl.Builder setBufferDurationsMs(int var1, int var2, int var3, int var4) {
         Assertions.checkState(this.buildCalled ^ true);
         DefaultLoadControl.assertGreaterOrEqual(var3, 0, "bufferForPlaybackMs", "0");
         DefaultLoadControl.assertGreaterOrEqual(var4, 0, "bufferForPlaybackAfterRebufferMs", "0");
         DefaultLoadControl.assertGreaterOrEqual(var1, var3, "minBufferMs", "bufferForPlaybackMs");
         DefaultLoadControl.assertGreaterOrEqual(var1, var4, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
         DefaultLoadControl.assertGreaterOrEqual(var2, var1, "maxBufferMs", "minBufferMs");
         this.minBufferMs = var1;
         this.maxBufferMs = var2;
         this.bufferForPlaybackMs = var3;
         this.bufferForPlaybackAfterRebufferMs = var4;
         return this;
      }

      public DefaultLoadControl.Builder setPrioritizeTimeOverSizeThresholds(boolean var1) {
         Assertions.checkState(this.buildCalled ^ true);
         this.prioritizeTimeOverSizeThresholds = var1;
         return this;
      }

      public DefaultLoadControl.Builder setTargetBufferBytes(int var1) {
         Assertions.checkState(this.buildCalled ^ true);
         this.targetBufferBytes = var1;
         return this;
      }
   }
}
