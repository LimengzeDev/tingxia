package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;

public final class MaskingMediaPeriod implements MediaPeriod, MediaPeriod.Callback {
   private final Allocator allocator;
   private MediaPeriod.Callback callback;
   public final MediaSource.MediaPeriodId id;
   private MaskingMediaPeriod.PrepareListener listener;
   private MediaPeriod mediaPeriod;
   private MediaSource mediaSource;
   private boolean notifiedPrepareError;
   private long preparePositionOverrideUs;
   private final long preparePositionUs;

   public MaskingMediaPeriod(MediaSource.MediaPeriodId var1, Allocator var2, long var3) {
      this.id = var1;
      this.allocator = var2;
      this.preparePositionUs = var3;
      this.preparePositionOverrideUs = -9223372036854775807L;
   }

   private long getPreparePositionWithOverride(long var1) {
      long var3 = this.preparePositionOverrideUs;
      if (var3 != -9223372036854775807L) {
         var1 = var3;
      }

      return var1;
   }

   @Override
   public boolean continueLoading(long var1) {
      MediaPeriod var4 = this.mediaPeriod;
      boolean var3;
      if (var4 != null && var4.continueLoading(var1)) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   public void createPeriod(MediaSource.MediaPeriodId var1) {
      long var2 = this.getPreparePositionWithOverride(this.preparePositionUs);
      MediaPeriod var4 = ((MediaSource)Assertions.checkNotNull(this.mediaSource)).createPeriod(var1, this.allocator, var2);
      this.mediaPeriod = var4;
      if (this.callback != null) {
         var4.prepare(this, var2);
      }
   }

   @Override
   public void discardBuffer(long var1, boolean var3) {
      ((MediaPeriod)Util.castNonNull(this.mediaPeriod)).discardBuffer(var1, var3);
   }

   @Override
   public long getAdjustedSeekPositionUs(long var1, SeekParameters var3) {
      return ((MediaPeriod)Util.castNonNull(this.mediaPeriod)).getAdjustedSeekPositionUs(var1, var3);
   }

   @Override
   public long getBufferedPositionUs() {
      return ((MediaPeriod)Util.castNonNull(this.mediaPeriod)).getBufferedPositionUs();
   }

   @Override
   public long getNextLoadPositionUs() {
      return ((MediaPeriod)Util.castNonNull(this.mediaPeriod)).getNextLoadPositionUs();
   }

   public long getPreparePositionOverrideUs() {
      return this.preparePositionOverrideUs;
   }

   public long getPreparePositionUs() {
      return this.preparePositionUs;
   }

   @Override
   public TrackGroupArray getTrackGroups() {
      return ((MediaPeriod)Util.castNonNull(this.mediaPeriod)).getTrackGroups();
   }

   @Override
   public boolean isLoading() {
      MediaPeriod var2 = this.mediaPeriod;
      boolean var1;
      if (var2 != null && var2.isLoading()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   @Override
   public void maybeThrowPrepareError() throws IOException {
      IOException var10000;
      label42: {
         MediaPeriod var1;
         try {
            var1 = this.mediaPeriod;
         } catch (IOException var6) {
            var10000 = var6;
            boolean var10001 = false;
            break label42;
         }

         if (var1 != null) {
            try {
               var1.maybeThrowPrepareError();
               return;
            } catch (IOException var3) {
               var10000 = var3;
               boolean var9 = false;
            }
         } else {
            label46: {
               try {
                  var7 = this.mediaSource;
               } catch (IOException var5) {
                  var10000 = var5;
                  boolean var10 = false;
                  break label46;
               }

               if (var7 == null) {
                  return;
               }

               try {
                  var7.maybeThrowSourceInfoRefreshError();
                  return;
               } catch (IOException var4) {
                  var10000 = var4;
                  boolean var11 = false;
               }
            }
         }
      }

      IOException var2 = var10000;
      MaskingMediaPeriod.PrepareListener var8 = this.listener;
      if (var8 == null) {
         throw var2;
      } else {
         if (!this.notifiedPrepareError) {
            this.notifiedPrepareError = true;
            var8.onPrepareError(this.id, var2);
         }
      }
   }

   public void onContinueLoadingRequested(MediaPeriod var1) {
      ((MediaPeriod.Callback)Util.castNonNull(this.callback)).onContinueLoadingRequested(this);
   }

   @Override
   public void onPrepared(MediaPeriod var1) {
      ((MediaPeriod.Callback)Util.castNonNull(this.callback)).onPrepared(this);
      MaskingMediaPeriod.PrepareListener var2 = this.listener;
      if (var2 != null) {
         var2.onPrepareComplete(this.id);
      }
   }

   public void overridePreparePositionUs(long var1) {
      this.preparePositionOverrideUs = var1;
   }

   @Override
   public void prepare(MediaPeriod.Callback var1, long var2) {
      this.callback = var1;
      MediaPeriod var4 = this.mediaPeriod;
      if (var4 != null) {
         var4.prepare(this, this.getPreparePositionWithOverride(this.preparePositionUs));
      }
   }

   @Override
   public long readDiscontinuity() {
      return ((MediaPeriod)Util.castNonNull(this.mediaPeriod)).readDiscontinuity();
   }

   @Override
   public void reevaluateBuffer(long var1) {
      ((MediaPeriod)Util.castNonNull(this.mediaPeriod)).reevaluateBuffer(var1);
   }

   public void releasePeriod() {
      if (this.mediaPeriod != null) {
         ((MediaSource)Assertions.checkNotNull(this.mediaSource)).releasePeriod(this.mediaPeriod);
      }
   }

   @Override
   public long seekToUs(long var1) {
      return ((MediaPeriod)Util.castNonNull(this.mediaPeriod)).seekToUs(var1);
   }

   @Override
   public long selectTracks(ExoTrackSelection[] var1, boolean[] var2, SampleStream[] var3, boolean[] var4, long var5) {
      long var7 = this.preparePositionOverrideUs;
      if (var7 != -9223372036854775807L && var5 == this.preparePositionUs) {
         this.preparePositionOverrideUs = -9223372036854775807L;
         var5 = var7;
      }

      return ((MediaPeriod)Util.castNonNull(this.mediaPeriod)).selectTracks(var1, var2, var3, var4, var5);
   }

   public void setMediaSource(MediaSource var1) {
      boolean var2;
      if (this.mediaSource == null) {
         var2 = true;
      } else {
         var2 = false;
      }

      Assertions.checkState(var2);
      this.mediaSource = var1;
   }

   public void setPrepareListener(MaskingMediaPeriod.PrepareListener var1) {
      this.listener = var1;
   }

   public interface PrepareListener {
      void onPrepareComplete(MediaSource.MediaPeriodId var1);

      void onPrepareError(MediaSource.MediaPeriodId var1, IOException var2);
   }
}
