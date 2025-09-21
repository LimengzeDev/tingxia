package com.google.android.exoplayer2;

import android.content.Context;
import android.os.HandlerThread;
import android.os.Message;
import android.os.Handler.Callback;
import com.google.android.exoplayer2.analytics.PlayerId;
import com.google.android.exoplayer2.extractor.DefaultExtractorsFactory;
import com.google.android.exoplayer2.source.DefaultMediaSourceFactory;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.DefaultAllocator;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Clock;
import com.google.android.exoplayer2.util.HandlerWrapper;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;

public final class MetadataRetriever {
   private MetadataRetriever() {
   }

   public static ListenableFuture<TrackGroupArray> retrieveMetadata(Context var0, MediaItem var1) {
      return retrieveMetadata(var0, var1, Clock.DEFAULT);
   }

   static ListenableFuture<TrackGroupArray> retrieveMetadata(Context var0, MediaItem var1, Clock var2) {
      return retrieveMetadata(new DefaultMediaSourceFactory(var0, new DefaultExtractorsFactory().setMp4ExtractorFlags(6)), var1, var2);
   }

   public static ListenableFuture<TrackGroupArray> retrieveMetadata(MediaSource.Factory var0, MediaItem var1) {
      return retrieveMetadata(var0, var1, Clock.DEFAULT);
   }

   private static ListenableFuture<TrackGroupArray> retrieveMetadata(MediaSource.Factory var0, MediaItem var1, Clock var2) {
      return new MetadataRetriever.MetadataRetrieverInternal(var0, var2).retrieveMetadata(var1);
   }

   private static final class MetadataRetrieverInternal {
      private static final int MESSAGE_CHECK_FOR_FAILURE = 1;
      private static final int MESSAGE_CONTINUE_LOADING = 2;
      private static final int MESSAGE_PREPARE_SOURCE = 0;
      private static final int MESSAGE_RELEASE = 3;
      private final MediaSource.Factory mediaSourceFactory;
      private final HandlerWrapper mediaSourceHandler;
      private final HandlerThread mediaSourceThread;
      private final SettableFuture<TrackGroupArray> trackGroupsFuture;

      public MetadataRetrieverInternal(MediaSource.Factory var1, Clock var2) {
         this.mediaSourceFactory = var1;
         HandlerThread var3 = new HandlerThread("ExoPlayer:MetadataRetriever");
         this.mediaSourceThread = var3;
         var3.start();
         this.mediaSourceHandler = var2.createHandler(var3.getLooper(), new MetadataRetriever.MetadataRetrieverInternal.MediaSourceHandlerCallback(this));
         this.trackGroupsFuture = SettableFuture.create();
      }

      public ListenableFuture<TrackGroupArray> retrieveMetadata(MediaItem var1) {
         this.mediaSourceHandler.obtainMessage(0, var1).sendToTarget();
         return this.trackGroupsFuture;
      }

      private final class MediaSourceHandlerCallback implements Callback {
         private static final int ERROR_POLL_INTERVAL_MS = 100;
         private MediaPeriod mediaPeriod;
         private MediaSource mediaSource;
         private final MetadataRetriever.MetadataRetrieverInternal.MediaSourceHandlerCallback.MediaSourceCaller mediaSourceCaller;
         final MetadataRetriever.MetadataRetrieverInternal this$0;

         public MediaSourceHandlerCallback(MetadataRetriever.MetadataRetrieverInternal var1) {
            this.this$0 = var1;
            this.mediaSourceCaller = new MetadataRetriever.MetadataRetrieverInternal.MediaSourceHandlerCallback.MediaSourceCaller(this);
         }

         // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
         public boolean handleMessage(Message var1) {
            int var2 = var1.what;
            if (var2 == 0) {
               MediaItem var9 = (MediaItem)var1.obj;
               MediaSource var10 = this.this$0.mediaSourceFactory.createMediaSource(var9);
               this.mediaSource = var10;
               var10.prepareSource(this.mediaSourceCaller, null, PlayerId.UNSET);
               this.this$0.mediaSourceHandler.sendEmptyMessage(1);
               return true;
            } else if (var2 != 1) {
               if (var2 != 2) {
                  if (var2 != 3) {
                     return false;
                  } else {
                     if (this.mediaPeriod != null) {
                        ((MediaSource)Assertions.checkNotNull(this.mediaSource)).releasePeriod(this.mediaPeriod);
                     }

                     ((MediaSource)Assertions.checkNotNull(this.mediaSource)).releaseSource(this.mediaSourceCaller);
                     this.this$0.mediaSourceHandler.removeCallbacksAndMessages(null);
                     this.this$0.mediaSourceThread.quit();
                     return true;
                  }
               } else {
                  ((MediaPeriod)Assertions.checkNotNull(this.mediaPeriod)).continueLoading(0L);
                  return true;
               }
            } else {
               Exception var10000;
               label58: {
                  try {
                     var7 = this.mediaPeriod;
                  } catch (Exception var6) {
                     var10000 = var6;
                     boolean var10001 = false;
                     break label58;
                  }

                  if (var7 == null) {
                     try {
                        ((MediaSource)Assertions.checkNotNull(this.mediaSource)).maybeThrowSourceInfoRefreshError();
                     } catch (Exception var5) {
                        var10000 = var5;
                        boolean var11 = false;
                        break label58;
                     }
                  } else {
                     try {
                        var7.maybeThrowPrepareError();
                     } catch (Exception var4) {
                        var10000 = var4;
                        boolean var12 = false;
                        break label58;
                     }
                  }

                  try {
                     this.this$0.mediaSourceHandler.sendEmptyMessageDelayed(1, 100);
                     return true;
                  } catch (Exception var3) {
                     var10000 = var3;
                     boolean var13 = false;
                  }
               }

               Exception var8 = var10000;
               this.this$0.trackGroupsFuture.setException(var8);
               this.this$0.mediaSourceHandler.obtainMessage(3).sendToTarget();
               return true;
            }
         }

         private final class MediaSourceCaller implements MediaSource.MediaSourceCaller {
            private final Allocator allocator;
            private final MetadataRetriever.MetadataRetrieverInternal.MediaSourceHandlerCallback.MediaSourceCaller.MediaPeriodCallback mediaPeriodCallback;
            private boolean mediaPeriodCreated;
            final MetadataRetriever.MetadataRetrieverInternal.MediaSourceHandlerCallback this$1;

            public MediaSourceCaller(MetadataRetriever.MetadataRetrieverInternal.MediaSourceHandlerCallback var1) {
               this.this$1 = var1;
               this.mediaPeriodCallback = new MetadataRetriever.MetadataRetrieverInternal.MediaSourceHandlerCallback.MediaSourceCaller.MediaPeriodCallback(this);
               this.allocator = new DefaultAllocator(true, 65536);
            }

            @Override
            public void onSourceInfoRefreshed(MediaSource var1, Timeline var2) {
               if (!this.mediaPeriodCreated) {
                  this.mediaPeriodCreated = true;
                  this.this$1.mediaPeriod = var1.createPeriod(new MediaSource.MediaPeriodId(var2.getUidOfPeriod(0)), this.allocator, 0L);
                  this.this$1.mediaPeriod.prepare(this.mediaPeriodCallback, 0L);
               }
            }

            private final class MediaPeriodCallback implements MediaPeriod.Callback {
               final MetadataRetriever.MetadataRetrieverInternal.MediaSourceHandlerCallback.MediaSourceCaller this$2;

               private MediaPeriodCallback(MetadataRetriever.MetadataRetrieverInternal.MediaSourceHandlerCallback.MediaSourceCaller var1) {
                  this.this$2 = var1;
               }

               public void onContinueLoadingRequested(MediaPeriod var1) {
                  this.this$2.this$1.this$0.mediaSourceHandler.obtainMessage(2).sendToTarget();
               }

               @Override
               public void onPrepared(MediaPeriod var1) {
                  this.this$2.this$1.this$0.trackGroupsFuture.set(var1.getTrackGroups());
                  this.this$2.this$1.this$0.mediaSourceHandler.obtainMessage(3).sendToTarget();
               }
            }
         }
      }
   }
}
