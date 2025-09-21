package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSourceUtil;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.upstream.Loader$Callback;
import com.google.android.exoplayer2.upstream.Loader$Loadable;
import com.google.android.exoplayer2.upstream.StatsDataSource;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.upstream.DataSource.Factory;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy.LoadErrorInfo;
import com.google.android.exoplayer2.upstream.Loader.LoadErrorAction;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

final class SingleSampleMediaPeriod implements MediaPeriod, Loader$Callback<SingleSampleMediaPeriod.SourceLoadable> {
   private static final int INITIAL_SAMPLE_SIZE = 1024;
   private static final String TAG = "SingleSampleMediaPeriod";
   private final Factory dataSourceFactory;
   private final DataSpec dataSpec;
   private final long durationUs;
   private final MediaSourceEventListener.EventDispatcher eventDispatcher;
   final Format format;
   private final LoadErrorHandlingPolicy loadErrorHandlingPolicy;
   final Loader loader;
   boolean loadingFinished;
   byte[] sampleData;
   int sampleSize;
   private final ArrayList<SingleSampleMediaPeriod.SampleStreamImpl> sampleStreams;
   private final TrackGroupArray tracks;
   private final TransferListener transferListener;
   final boolean treatLoadErrorsAsEndOfStream;

   public SingleSampleMediaPeriod(
      DataSpec var1,
      Factory var2,
      TransferListener var3,
      Format var4,
      long var5,
      LoadErrorHandlingPolicy var7,
      MediaSourceEventListener.EventDispatcher var8,
      boolean var9
   ) {
      this.dataSpec = var1;
      this.dataSourceFactory = var2;
      this.transferListener = var3;
      this.format = var4;
      this.durationUs = var5;
      this.loadErrorHandlingPolicy = var7;
      this.eventDispatcher = var8;
      this.treatLoadErrorsAsEndOfStream = var9;
      this.tracks = new TrackGroupArray(new TrackGroup(var4));
      this.sampleStreams = new ArrayList<>();
      this.loader = new Loader("SingleSampleMediaPeriod");
   }

   @Override
   public boolean continueLoading(long var1) {
      if (!this.loadingFinished && !this.loader.isLoading() && !this.loader.hasFatalError()) {
         DataSource var4 = this.dataSourceFactory.createDataSource();
         TransferListener var3 = this.transferListener;
         if (var3 != null) {
            var4.addTransferListener(var3);
         }

         SingleSampleMediaPeriod.SourceLoadable var6 = new SingleSampleMediaPeriod.SourceLoadable(this.dataSpec, var4);
         var1 = this.loader.startLoading(var6, this, this.loadErrorHandlingPolicy.getMinimumLoadableRetryCount(1));
         this.eventDispatcher.loadStarted(new LoadEventInfo(var6.loadTaskId, this.dataSpec, var1), 1, -1, this.format, 0, null, 0L, this.durationUs);
         return true;
      } else {
         return false;
      }
   }

   @Override
   public void discardBuffer(long var1, boolean var3) {
   }

   @Override
   public long getAdjustedSeekPositionUs(long var1, SeekParameters var3) {
      return var1;
   }

   @Override
   public long getBufferedPositionUs() {
      long var1;
      if (this.loadingFinished) {
         var1 = Long.MIN_VALUE;
      } else {
         var1 = 0L;
      }

      return var1;
   }

   @Override
   public long getNextLoadPositionUs() {
      long var1;
      if (!this.loadingFinished && !this.loader.isLoading()) {
         var1 = 0L;
      } else {
         var1 = Long.MIN_VALUE;
      }

      return var1;
   }

   @Override
   public TrackGroupArray getTrackGroups() {
      return this.tracks;
   }

   @Override
   public boolean isLoading() {
      return this.loader.isLoading();
   }

   @Override
   public void maybeThrowPrepareError() {
   }

   public void onLoadCanceled(SingleSampleMediaPeriod.SourceLoadable var1, long var2, long var4, boolean var6) {
      StatsDataSource var7 = var1.dataSource;
      LoadEventInfo var8 = new LoadEventInfo(
         var1.loadTaskId, var1.dataSpec, var7.getLastOpenedUri(), var7.getLastResponseHeaders(), var2, var4, var7.getBytesRead()
      );
      this.loadErrorHandlingPolicy.onLoadTaskConcluded(var1.loadTaskId);
      this.eventDispatcher.loadCanceled(var8, 1, -1, null, 0, null, 0L, this.durationUs);
   }

   public void onLoadCompleted(SingleSampleMediaPeriod.SourceLoadable var1, long var2, long var4) {
      this.sampleSize = (int)var1.dataSource.getBytesRead();
      this.sampleData = (byte[])Assertions.checkNotNull(var1.sampleData);
      this.loadingFinished = true;
      StatsDataSource var6 = var1.dataSource;
      LoadEventInfo var7 = new LoadEventInfo(
         var1.loadTaskId, var1.dataSpec, var6.getLastOpenedUri(), var6.getLastResponseHeaders(), var2, var4, (long)this.sampleSize
      );
      this.loadErrorHandlingPolicy.onLoadTaskConcluded(var1.loadTaskId);
      this.eventDispatcher.loadCompleted(var7, 1, -1, this.format, 0, null, 0L, this.durationUs);
   }

   public LoadErrorAction onLoadError(SingleSampleMediaPeriod.SourceLoadable var1, long var2, long var4, IOException var6, int var7) {
      StatsDataSource var10 = var1.dataSource;
      LoadEventInfo var11 = new LoadEventInfo(
         var1.loadTaskId, var1.dataSpec, var10.getLastOpenedUri(), var10.getLastResponseHeaders(), var2, var4, var10.getBytesRead()
      );
      MediaLoadData var14 = new MediaLoadData(1, -1, this.format, 0, null, 0L, Util.usToMs(this.durationUs));
      var2 = this.loadErrorHandlingPolicy.getRetryDelayMsFor(new LoadErrorInfo(var11, var14, var6, var7));
      long var16;
      int var8 = (var16 = var2 - -9223372036854775807L) == 0L ? 0 : (var16 < 0L ? -1 : 1);
      boolean var13;
      if (var8 && var7 < this.loadErrorHandlingPolicy.getMinimumLoadableRetryCount(1)) {
         var13 = false;
      } else {
         var13 = true;
      }

      LoadErrorAction var15;
      if (this.treatLoadErrorsAsEndOfStream && var13) {
         Log.w("SingleSampleMediaPeriod", "Loading failed, treating as end-of-stream.", var6);
         this.loadingFinished = true;
         var15 = Loader.DONT_RETRY;
      } else if (var8) {
         var15 = Loader.createRetryAction(false, var2);
      } else {
         var15 = Loader.DONT_RETRY_FATAL;
      }

      boolean var9 = var15.isRetry() ^ true;
      this.eventDispatcher.loadError(var11, 1, -1, this.format, 0, null, 0L, this.durationUs, var6, var9);
      if (var9) {
         this.loadErrorHandlingPolicy.onLoadTaskConcluded(var1.loadTaskId);
      }

      return var15;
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

   public void release() {
      this.loader.release();
   }

   @Override
   public long seekToUs(long var1) {
      for (int var3 = 0; var3 < this.sampleStreams.size(); var3++) {
         this.sampleStreams.get(var3).reset();
      }

      return var1;
   }

   @Override
   public long selectTracks(ExoTrackSelection[] var1, boolean[] var2, SampleStream[] var3, boolean[] var4, long var5) {
      for (int var7 = 0; var7 < var1.length; var7++) {
         if (var3[var7] != null && (var1[var7] == null || !var2[var7])) {
            this.sampleStreams.remove(var3[var7]);
            var3[var7] = null;
         }

         if (var3[var7] == null && var1[var7] != null) {
            SingleSampleMediaPeriod.SampleStreamImpl var8 = new SingleSampleMediaPeriod.SampleStreamImpl(this);
            this.sampleStreams.add(var8);
            var3[var7] = var8;
            var4[var7] = true;
         }
      }

      return var5;
   }

   private final class SampleStreamImpl implements SampleStream {
      private static final int STREAM_STATE_END_OF_STREAM = 2;
      private static final int STREAM_STATE_SEND_FORMAT = 0;
      private static final int STREAM_STATE_SEND_SAMPLE = 1;
      private boolean notifiedDownstreamFormat;
      private int streamState;
      final SingleSampleMediaPeriod this$0;

      private SampleStreamImpl(SingleSampleMediaPeriod var1) {
         this.this$0 = var1;
      }

      private void maybeNotifyDownstreamFormat() {
         if (!this.notifiedDownstreamFormat) {
            this.this$0.eventDispatcher.downstreamFormatChanged(MimeTypes.getTrackType(this.this$0.format.sampleMimeType), this.this$0.format, 0, null, 0L);
            this.notifiedDownstreamFormat = true;
         }
      }

      @Override
      public boolean isReady() {
         return this.this$0.loadingFinished;
      }

      @Override
      public void maybeThrowError() throws IOException {
         if (!this.this$0.treatLoadErrorsAsEndOfStream) {
            this.this$0.loader.maybeThrowError();
         }
      }

      @Override
      public int readData(FormatHolder var1, DecoderInputBuffer var2, int var3) {
         this.maybeNotifyDownstreamFormat();
         if (this.this$0.loadingFinished && this.this$0.sampleData == null) {
            this.streamState = 2;
         }

         int var4 = this.streamState;
         if (var4 == 2) {
            var2.addFlag(4);
            return -4;
         } else if ((var3 & 2) != 0 || var4 == 0) {
            var1.format = this.this$0.format;
            this.streamState = 1;
            return -5;
         } else if (!this.this$0.loadingFinished) {
            return -3;
         } else {
            Assertions.checkNotNull(this.this$0.sampleData);
            var2.addFlag(1);
            var2.timeUs = 0L;
            if ((var3 & 4) == 0) {
               var2.ensureSpaceForWrite(this.this$0.sampleSize);
               var2.data.put(this.this$0.sampleData, 0, this.this$0.sampleSize);
            }

            if ((var3 & 1) == 0) {
               this.streamState = 2;
            }

            return -4;
         }
      }

      public void reset() {
         if (this.streamState == 2) {
            this.streamState = 1;
         }
      }

      @Override
      public int skipData(long var1) {
         this.maybeNotifyDownstreamFormat();
         if (var1 > 0L && this.streamState != 2) {
            this.streamState = 2;
            return 1;
         } else {
            return 0;
         }
      }
   }

   static final class SourceLoadable implements Loader$Loadable {
      private final StatsDataSource dataSource;
      public final DataSpec dataSpec;
      public final long loadTaskId = LoadEventInfo.getNewId();
      private byte[] sampleData;

      public SourceLoadable(DataSpec var1, DataSource var2) {
         this.dataSpec = var1;
         this.dataSource = new StatsDataSource(var2);
      }

      @Override
      public void cancelLoad() {
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      public void load() throws IOException {
         this.dataSource.resetBytesRead();

         Throwable var10000;
         label186: {
            try {
               this.dataSource.open(this.dataSpec);
            } catch (Throwable var33) {
               var10000 = var33;
               boolean var10001 = false;
               break label186;
            }

            int var1 = 0;

            while (true) {
               if (var1 == -1) {
                  DataSourceUtil.closeQuietly(this.dataSource);
                  return;
               }

               byte[] var2;
               try {
                  var1 = (int)this.dataSource.getBytesRead();
                  var2 = this.sampleData;
               } catch (Throwable var32) {
                  var10000 = var32;
                  boolean var37 = false;
                  break;
               }

               if (var2 == null) {
                  try {
                     this.sampleData = new byte[1024];
                  } catch (Throwable var31) {
                     var10000 = var31;
                     boolean var38 = false;
                     break;
                  }
               } else {
                  try {
                     if (var1 == var2.length) {
                        this.sampleData = Arrays.copyOf(var2, var2.length * 2);
                     }
                  } catch (Throwable var30) {
                     var10000 = var30;
                     boolean var39 = false;
                     break;
                  }
               }

               try {
                  StatsDataSource var3 = this.dataSource;
                  var2 = this.sampleData;
                  var1 = var3.read(var2, var1, var2.length - var1);
               } catch (Throwable var29) {
                  var10000 = var29;
                  boolean var40 = false;
                  break;
               }
            }
         }

         Throwable var35 = var10000;
         DataSourceUtil.closeQuietly(this.dataSource);
         throw var35;
      }
   }
}
