package com.google.android.exoplayer2.source;

import android.net.Uri;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.util.ArrayList;

public final class SilenceMediaSource extends BaseMediaSource {
   private static final int CHANNEL_COUNT = 2;
   private static final Format FORMAT;
   public static final String MEDIA_ID = "SilenceMediaSource";
   private static final MediaItem MEDIA_ITEM;
   private static final int PCM_ENCODING = 2;
   private static final int SAMPLE_RATE_HZ = 44100;
   private static final byte[] SILENCE_SAMPLE = new byte[Util.getPcmFrameSize(2, 2) * 1024];
   private final long durationUs;
   private final MediaItem mediaItem;

   static {
      Format var0 = new Format.Builder().setSampleMimeType("audio/raw").setChannelCount(2).setSampleRate(44100).setPcmEncoding(2).build();
      FORMAT = var0;
      MEDIA_ITEM = new MediaItem.Builder().setMediaId("SilenceMediaSource").setUri(Uri.EMPTY).setMimeType(var0.sampleMimeType).build();
   }

   public SilenceMediaSource(long var1) {
      this(var1, MEDIA_ITEM);
   }

   private SilenceMediaSource(long var1, MediaItem var3) {
      boolean var4;
      if (var1 >= 0L) {
         var4 = true;
      } else {
         var4 = false;
      }

      Assertions.checkArgument(var4);
      this.durationUs = var1;
      this.mediaItem = var3;
   }

   private static long getAudioByteCount(long var0) {
      var0 = var0 * 44100L / 1000000L;
      return (long)Util.getPcmFrameSize(2, 2) * var0;
   }

   private static long getAudioPositionUs(long var0) {
      return var0 / (long)Util.getPcmFrameSize(2, 2) * 1000000L / 44100L;
   }

   @Override
   public MediaPeriod createPeriod(MediaSource.MediaPeriodId var1, Allocator var2, long var3) {
      return new SilenceMediaSource.SilenceMediaPeriod(this.durationUs);
   }

   @Override
   public MediaItem getMediaItem() {
      return this.mediaItem;
   }

   @Override
   public void maybeThrowSourceInfoRefreshError() {
   }

   @Override
   protected void prepareSourceInternal(TransferListener var1) {
      this.refreshSourceInfo(new SinglePeriodTimeline(this.durationUs, true, false, false, null, this.mediaItem));
   }

   @Override
   public void releasePeriod(MediaPeriod var1) {
   }

   @Override
   protected void releaseSourceInternal() {
   }

   public static final class Factory {
      private long durationUs;
      private Object tag;

      public SilenceMediaSource createMediaSource() {
         boolean var1;
         if (this.durationUs > 0L) {
            var1 = true;
         } else {
            var1 = false;
         }

         Assertions.checkState(var1);
         return new SilenceMediaSource(this.durationUs, SilenceMediaSource.MEDIA_ITEM.buildUpon().setTag(this.tag).build());
      }

      public SilenceMediaSource.Factory setDurationUs(long var1) {
         this.durationUs = var1;
         return this;
      }

      public SilenceMediaSource.Factory setTag(Object var1) {
         this.tag = var1;
         return this;
      }
   }

   private static final class SilenceMediaPeriod implements MediaPeriod {
      private static final TrackGroupArray TRACKS = new TrackGroupArray(new TrackGroup(SilenceMediaSource.FORMAT));
      private final long durationUs;
      private final ArrayList<SampleStream> sampleStreams;

      public SilenceMediaPeriod(long var1) {
         this.durationUs = var1;
         this.sampleStreams = new ArrayList<>();
      }

      private long constrainSeekPosition(long var1) {
         return Util.constrainValue(var1, 0L, this.durationUs);
      }

      @Override
      public boolean continueLoading(long var1) {
         return false;
      }

      @Override
      public void discardBuffer(long var1, boolean var3) {
      }

      @Override
      public long getAdjustedSeekPositionUs(long var1, SeekParameters var3) {
         return this.constrainSeekPosition(var1);
      }

      @Override
      public long getBufferedPositionUs() {
         return Long.MIN_VALUE;
      }

      @Override
      public long getNextLoadPositionUs() {
         return Long.MIN_VALUE;
      }

      @Override
      public TrackGroupArray getTrackGroups() {
         return TRACKS;
      }

      @Override
      public boolean isLoading() {
         return false;
      }

      @Override
      public void maybeThrowPrepareError() {
      }

      @Override
      public void prepare(MediaPeriod.Callback var1, long var2) {
         var1.onPrepared(this);
      }

      @Override
      public long readDiscontinuity() {
         return -9223372036854775807L;
      }

      @Override
      public void reevaluateBuffer(long var1) {
      }

      @Override
      public long seekToUs(long var1) {
         var1 = this.constrainSeekPosition(var1);

         for (int var3 = 0; var3 < this.sampleStreams.size(); var3++) {
            ((SilenceMediaSource.SilenceSampleStream)this.sampleStreams.get(var3)).seekTo(var1);
         }

         return var1;
      }

      @Override
      public long selectTracks(ExoTrackSelection[] var1, boolean[] var2, SampleStream[] var3, boolean[] var4, long var5) {
         var5 = this.constrainSeekPosition(var5);

         for (int var7 = 0; var7 < var1.length; var7++) {
            if (var3[var7] != null && (var1[var7] == null || !var2[var7])) {
               this.sampleStreams.remove(var3[var7]);
               var3[var7] = null;
            }

            if (var3[var7] == null && var1[var7] != null) {
               SilenceMediaSource.SilenceSampleStream var8 = new SilenceMediaSource.SilenceSampleStream(this.durationUs);
               var8.seekTo(var5);
               this.sampleStreams.add(var8);
               var3[var7] = var8;
               var4[var7] = true;
            }
         }

         return var5;
      }
   }

   private static final class SilenceSampleStream implements SampleStream {
      private final long durationBytes;
      private long positionBytes;
      private boolean sentFormat;

      public SilenceSampleStream(long var1) {
         this.durationBytes = SilenceMediaSource.getAudioByteCount(var1);
         this.seekTo(0L);
      }

      @Override
      public boolean isReady() {
         return true;
      }

      @Override
      public void maybeThrowError() {
      }

      @Override
      public int readData(FormatHolder var1, DecoderInputBuffer var2, int var3) {
         if (this.sentFormat && (var3 & 2) == 0) {
            long var7 = this.durationBytes;
            long var5 = this.positionBytes;
            var7 -= var5;
            if (var7 == 0L) {
               var2.addFlag(4);
               return -4;
            } else {
               var2.timeUs = SilenceMediaSource.getAudioPositionUs(var5);
               var2.addFlag(1);
               int var4 = (int)Math.min((long)SilenceMediaSource.SILENCE_SAMPLE.length, var7);
               if ((var3 & 4) == 0) {
                  var2.ensureSpaceForWrite(var4);
                  var2.data.put(SilenceMediaSource.SILENCE_SAMPLE, 0, var4);
               }

               if ((var3 & 1) == 0) {
                  this.positionBytes += (long)var4;
               }

               return -4;
            }
         } else {
            var1.format = SilenceMediaSource.FORMAT;
            this.sentFormat = true;
            return -5;
         }
      }

      public void seekTo(long var1) {
         this.positionBytes = Util.constrainValue(SilenceMediaSource.getAudioByteCount(var1), 0L, this.durationBytes);
      }

      @Override
      public int skipData(long var1) {
         long var3 = this.positionBytes;
         this.seekTo(var1);
         return (int)((this.positionBytes - var3) / (long)SilenceMediaSource.SILENCE_SAMPLE.length);
      }
   }
}
