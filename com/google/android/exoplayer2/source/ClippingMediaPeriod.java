package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;

public final class ClippingMediaPeriod implements MediaPeriod, MediaPeriod.Callback {
   private MediaPeriod.Callback callback;
   private ClippingMediaSource.IllegalClippingException clippingError;
   long endUs;
   public final MediaPeriod mediaPeriod;
   private long pendingInitialDiscontinuityPositionUs;
   private ClippingMediaPeriod.ClippingSampleStream[] sampleStreams;
   long startUs;

   public ClippingMediaPeriod(MediaPeriod var1, boolean var2, long var3, long var5) {
      this.mediaPeriod = var1;
      this.sampleStreams = new ClippingMediaPeriod.ClippingSampleStream[0];
      long var7;
      if (var2) {
         var7 = var3;
      } else {
         var7 = -9223372036854775807L;
      }

      this.pendingInitialDiscontinuityPositionUs = var7;
      this.startUs = var3;
      this.endUs = var5;
   }

   private SeekParameters clipSeekParameters(long var1, SeekParameters var3) {
      long var4 = Util.constrainValue(var3.toleranceBeforeUs, 0L, var1 - this.startUs);
      long var6 = var3.toleranceAfterUs;
      long var8 = this.endUs;
      if (var8 == Long.MIN_VALUE) {
         var1 = Long.MAX_VALUE;
      } else {
         var1 = var8 - var1;
      }

      var1 = Util.constrainValue(var6, 0L, var1);
      return var4 == var3.toleranceBeforeUs && var1 == var3.toleranceAfterUs ? var3 : new SeekParameters(var4, var1);
   }

   private static boolean shouldKeepInitialDiscontinuity(long var0, ExoTrackSelection[] var2) {
      if (var0 != 0L) {
         for (ExoTrackSelection var5 : var2) {
            if (var5 != null) {
               Format var6 = var5.getSelectedFormat();
               if (!MimeTypes.allSamplesAreSyncSamples(var6.sampleMimeType, var6.codecs)) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   @Override
   public boolean continueLoading(long var1) {
      return this.mediaPeriod.continueLoading(var1);
   }

   @Override
   public void discardBuffer(long var1, boolean var3) {
      this.mediaPeriod.discardBuffer(var1, var3);
   }

   @Override
   public long getAdjustedSeekPositionUs(long var1, SeekParameters var3) {
      long var4 = this.startUs;
      if (var1 == var4) {
         return var4;
      } else {
         var3 = this.clipSeekParameters(var1, var3);
         return this.mediaPeriod.getAdjustedSeekPositionUs(var1, var3);
      }
   }

   @Override
   public long getBufferedPositionUs() {
      long var1 = this.mediaPeriod.getBufferedPositionUs();
      if (var1 != Long.MIN_VALUE) {
         long var3 = this.endUs;
         if (var3 == Long.MIN_VALUE || var1 < var3) {
            return var1;
         }
      }

      return Long.MIN_VALUE;
   }

   @Override
   public long getNextLoadPositionUs() {
      long var3 = this.mediaPeriod.getNextLoadPositionUs();
      if (var3 != Long.MIN_VALUE) {
         long var1 = this.endUs;
         if (var1 == Long.MIN_VALUE || var3 < var1) {
            return var3;
         }
      }

      return Long.MIN_VALUE;
   }

   @Override
   public TrackGroupArray getTrackGroups() {
      return this.mediaPeriod.getTrackGroups();
   }

   @Override
   public boolean isLoading() {
      return this.mediaPeriod.isLoading();
   }

   boolean isPendingInitialDiscontinuity() {
      boolean var1;
      if (this.pendingInitialDiscontinuityPositionUs != -9223372036854775807L) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Override
   public void maybeThrowPrepareError() throws IOException {
      ClippingMediaSource.IllegalClippingException var1 = this.clippingError;
      if (var1 == null) {
         this.mediaPeriod.maybeThrowPrepareError();
      } else {
         throw var1;
      }
   }

   public void onContinueLoadingRequested(MediaPeriod var1) {
      ((MediaPeriod.Callback)Assertions.checkNotNull(this.callback)).onContinueLoadingRequested(this);
   }

   @Override
   public void onPrepared(MediaPeriod var1) {
      if (this.clippingError == null) {
         ((MediaPeriod.Callback)Assertions.checkNotNull(this.callback)).onPrepared(this);
      }
   }

   @Override
   public void prepare(MediaPeriod.Callback var1, long var2) {
      this.callback = var1;
      this.mediaPeriod.prepare(this, var2);
   }

   @Override
   public long readDiscontinuity() {
      if (this.isPendingInitialDiscontinuity()) {
         long var7 = this.pendingInitialDiscontinuityPositionUs;
         this.pendingInitialDiscontinuityPositionUs = -9223372036854775807L;
         long var9 = this.readDiscontinuity();
         if (var9 != -9223372036854775807L) {
            var7 = var9;
         }

         return var7;
      } else {
         long var1 = this.mediaPeriod.readDiscontinuity();
         if (var1 == -9223372036854775807L) {
            return -9223372036854775807L;
         } else {
            long var3 = this.startUs;
            boolean var6 = true;
            boolean var5;
            if (var1 >= var3) {
               var5 = true;
            } else {
               var5 = false;
            }

            Assertions.checkState(var5);
            var3 = this.endUs;
            var5 = var6;
            if (var3 != Long.MIN_VALUE) {
               if (var1 <= var3) {
                  var5 = var6;
               } else {
                  var5 = false;
               }
            }

            Assertions.checkState(var5);
            return var1;
         }
      }
   }

   @Override
   public void reevaluateBuffer(long var1) {
      this.mediaPeriod.reevaluateBuffer(var1);
   }

   @Override
   public long seekToUs(long var1) {
      this.pendingInitialDiscontinuityPositionUs = -9223372036854775807L;
      ClippingMediaPeriod.ClippingSampleStream[] var10 = this.sampleStreams;
      int var4 = var10.length;
      boolean var6 = false;

      for (int var3 = 0; var3 < var4; var3++) {
         ClippingMediaPeriod.ClippingSampleStream var9 = var10[var3];
         if (var9 != null) {
            var9.clearSentEos();
         }
      }

      boolean var5;
      long var7;
      label23: {
         var7 = this.mediaPeriod.seekToUs(var1);
         if (var7 != var1) {
            var5 = var6;
            if (var7 < this.startUs) {
               break label23;
            }

            var1 = this.endUs;
            if (var1 != Long.MIN_VALUE) {
               var5 = var6;
               if (var7 > var1) {
                  break label23;
               }
            }
         }

         var5 = true;
      }

      Assertions.checkState(var5);
      return var7;
   }

   @Override
   public long selectTracks(ExoTrackSelection[] var1, boolean[] var2, SampleStream[] var3, boolean[] var4, long var5) {
      this.sampleStreams = new ClippingMediaPeriod.ClippingSampleStream[var3.length];
      SampleStream[] var16 = new SampleStream[var3.length];
      byte var8 = 0;
      int var7 = 0;

      while (true) {
         int var9 = var3.length;
         SampleStream var15 = null;
         if (var7 >= var9) {
            long var12;
            long var21;
            label57: {
               var12 = this.mediaPeriod.selectTracks(var1, var2, var16, var4, var5);
               if (this.isPendingInitialDiscontinuity()) {
                  var21 = this.startUs;
                  if (var5 == var21 && shouldKeepInitialDiscontinuity(var21, var1)) {
                     var21 = var12;
                     break label57;
                  }
               }

               var21 = -9223372036854775807L;
            }

            boolean var14;
            label51: {
               label50: {
                  this.pendingInitialDiscontinuityPositionUs = var21;
                  if (var12 != var5) {
                     if (var12 < this.startUs) {
                        break label50;
                     }

                     var5 = this.endUs;
                     if (var5 != Long.MIN_VALUE && var12 > var5) {
                        break label50;
                     }
                  }

                  var14 = true;
                  break label51;
               }

               var14 = false;
            }

            Assertions.checkState(var14);

            for (int var20 = var8; var20 < var3.length; var20++) {
               if (var16[var20] == null) {
                  this.sampleStreams[var20] = null;
               } else {
                  ClippingMediaPeriod.ClippingSampleStream[] var18 = this.sampleStreams;
                  if (var18[var20] == null || var18[var20].childStream != var16[var20]) {
                     this.sampleStreams[var20] = new ClippingMediaPeriod.ClippingSampleStream(this, var16[var20]);
                  }
               }

               var3[var20] = this.sampleStreams[var20];
            }

            return var12;
         }

         ClippingMediaPeriod.ClippingSampleStream[] var17 = this.sampleStreams;
         var17[var7] = (ClippingMediaPeriod.ClippingSampleStream)var3[var7];
         if (var17[var7] != null) {
            var15 = var17[var7].childStream;
         }

         var16[var7] = var15;
         var7++;
      }
   }

   public void setClippingError(ClippingMediaSource.IllegalClippingException var1) {
      this.clippingError = var1;
   }

   public void updateClipping(long var1, long var3) {
      this.startUs = var1;
      this.endUs = var3;
   }

   private final class ClippingSampleStream implements SampleStream {
      public final SampleStream childStream;
      private boolean sentEos;
      final ClippingMediaPeriod this$0;

      public ClippingSampleStream(ClippingMediaPeriod var1, SampleStream var2) {
         this.this$0 = var1;
         this.childStream = var2;
      }

      public void clearSentEos() {
         this.sentEos = false;
      }

      @Override
      public boolean isReady() {
         boolean var1;
         if (!this.this$0.isPendingInitialDiscontinuity() && this.childStream.isReady()) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      @Override
      public void maybeThrowError() throws IOException {
         this.childStream.maybeThrowError();
      }

      @Override
      public int readData(FormatHolder var1, DecoderInputBuffer var2, int var3) {
         if (this.this$0.isPendingInitialDiscontinuity()) {
            return -3;
         } else if (this.sentEos) {
            var2.setFlags(4);
            return -4;
         } else {
            var3 = this.childStream.readData(var1, var2, var3);
            if (var3 == -5) {
               Format var7 = (Format)Assertions.checkNotNull(var1.format);
               if (var7.encoderDelay != 0 || var7.encoderPadding != 0) {
                  long var5 = this.this$0.startUs;
                  int var4 = 0;
                  if (var5 != 0L) {
                     var3 = 0;
                  } else {
                     var3 = var7.encoderDelay;
                  }

                  if (this.this$0.endUs == Long.MIN_VALUE) {
                     var4 = var7.encoderPadding;
                  }

                  var1.format = var7.buildUpon().setEncoderDelay(var3).setEncoderPadding(var4).build();
               }

               return -5;
            } else if (this.this$0.endUs == Long.MIN_VALUE
               || (var3 != -4 || var2.timeUs < this.this$0.endUs)
                  && (var3 != -3 || this.this$0.getBufferedPositionUs() != Long.MIN_VALUE || var2.waitingForKeys)) {
               return var3;
            } else {
               var2.clear();
               var2.setFlags(4);
               this.sentEos = true;
               return -4;
            }
         }
      }

      @Override
      public int skipData(long var1) {
         return this.this$0.isPendingInitialDiscontinuity() ? -3 : this.childStream.skipData(var1);
      }
   }
}
