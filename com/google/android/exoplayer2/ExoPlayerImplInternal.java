package com.google.android.exoplayer2;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.os.Handler.Callback;
import android.util.Pair;
import com.google.android.exoplayer2.analytics.AnalyticsCollector;
import com.google.android.exoplayer2.analytics.PlayerId;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.MetadataRenderer;
import com.google.android.exoplayer2.source.BehindLiveWindowException;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.SampleStream;
import com.google.android.exoplayer2.source.ShuffleOrder;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.text.TextRenderer;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.trackselection.TrackSelector;
import com.google.android.exoplayer2.trackselection.TrackSelector$InvalidationListener;
import com.google.android.exoplayer2.trackselection.TrackSelectorResult;
import com.google.android.exoplayer2.upstream.BandwidthMeter;
import com.google.android.exoplayer2.upstream.DataSourceException;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Clock;
import com.google.android.exoplayer2.util.HandlerWrapper;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.TraceUtil;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.Supplier;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Sets;
import com.google.common.collect.ImmutableList.Builder;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

final class ExoPlayerImplInternal
   implements Callback,
   MediaPeriod.Callback,
   TrackSelector$InvalidationListener,
   MediaSourceList.MediaSourceListInfoRefreshListener,
   DefaultMediaClock.PlaybackParametersListener,
   PlayerMessage.Sender {
   private static final int ACTIVE_INTERVAL_MS = 10;
   private static final int IDLE_INTERVAL_MS = 1000;
   private static final long MIN_RENDERER_SLEEP_DURATION_MS = 2000L;
   private static final int MSG_ADD_MEDIA_SOURCES = 18;
   private static final int MSG_ATTEMPT_RENDERER_ERROR_RECOVERY = 25;
   private static final int MSG_DO_SOME_WORK = 2;
   private static final int MSG_MOVE_MEDIA_SOURCES = 19;
   private static final int MSG_PERIOD_PREPARED = 8;
   private static final int MSG_PLAYBACK_PARAMETERS_CHANGED_INTERNAL = 16;
   private static final int MSG_PLAYLIST_UPDATE_REQUESTED = 22;
   private static final int MSG_PREPARE = 0;
   private static final int MSG_RELEASE = 7;
   private static final int MSG_REMOVE_MEDIA_SOURCES = 20;
   private static final int MSG_SEEK_TO = 3;
   private static final int MSG_SEND_MESSAGE = 14;
   private static final int MSG_SEND_MESSAGE_TO_TARGET_THREAD = 15;
   private static final int MSG_SET_FOREGROUND_MODE = 13;
   private static final int MSG_SET_MEDIA_SOURCES = 17;
   private static final int MSG_SET_OFFLOAD_SCHEDULING_ENABLED = 24;
   private static final int MSG_SET_PAUSE_AT_END_OF_WINDOW = 23;
   private static final int MSG_SET_PLAYBACK_PARAMETERS = 4;
   private static final int MSG_SET_PLAY_WHEN_READY = 1;
   private static final int MSG_SET_REPEAT_MODE = 11;
   private static final int MSG_SET_SEEK_PARAMETERS = 5;
   private static final int MSG_SET_SHUFFLE_ENABLED = 12;
   private static final int MSG_SET_SHUFFLE_ORDER = 21;
   private static final int MSG_SOURCE_CONTINUE_LOADING_REQUESTED = 9;
   private static final int MSG_STOP = 6;
   private static final int MSG_TRACK_SELECTION_INVALIDATED = 10;
   private static final long PLAYBACK_STUCK_AFTER_MS = 4000L;
   private static final String TAG = "ExoPlayerImplInternal";
   private final long backBufferDurationUs;
   private final BandwidthMeter bandwidthMeter;
   private final Clock clock;
   private boolean deliverPendingMessageAtStartPositionRequired;
   private final TrackSelectorResult emptyTrackSelectorResult;
   private int enabledRendererCount;
   private boolean foregroundMode;
   private final HandlerWrapper handler;
   private final HandlerThread internalPlaybackThread;
   private boolean isRebuffering;
   private final LivePlaybackSpeedControl livePlaybackSpeedControl;
   private final LoadControl loadControl;
   private final DefaultMediaClock mediaClock;
   private final MediaSourceList mediaSourceList;
   private int nextPendingMessageIndexHint;
   private boolean offloadSchedulingEnabled;
   private boolean pauseAtEndOfWindow;
   private ExoPlayerImplInternal.SeekPosition pendingInitialSeekPosition;
   private final ArrayList<ExoPlayerImplInternal.PendingMessageInfo> pendingMessages;
   private boolean pendingPauseAtEndOfPeriod;
   private ExoPlaybackException pendingRecoverableRendererError;
   private final Timeline.Period period;
   private PlaybackInfo playbackInfo;
   private ExoPlayerImplInternal.PlaybackInfoUpdate playbackInfoUpdate;
   private final ExoPlayerImplInternal.PlaybackInfoUpdateListener playbackInfoUpdateListener;
   private final Looper playbackLooper;
   private long playbackMaybeBecameStuckAtMs;
   private final MediaPeriodQueue queue;
   private final long releaseTimeoutMs;
   private boolean released;
   private final RendererCapabilities[] rendererCapabilities;
   private long rendererPositionUs;
   private final Renderer[] renderers;
   private final Set<Renderer> renderersToReset;
   private int repeatMode;
   private boolean requestForRendererSleep;
   private final boolean retainBackBufferFromKeyframe;
   private SeekParameters seekParameters;
   private long setForegroundModeTimeoutMs;
   private boolean shouldContinueLoading;
   private boolean shuffleModeEnabled;
   private final TrackSelector trackSelector;
   private final Timeline.Window window;

   public ExoPlayerImplInternal(
      Renderer[] var1,
      TrackSelector var2,
      TrackSelectorResult var3,
      LoadControl var4,
      BandwidthMeter var5,
      int var6,
      boolean var7,
      AnalyticsCollector var8,
      SeekParameters var9,
      LivePlaybackSpeedControl var10,
      long var11,
      boolean var13,
      Looper var14,
      Clock var15,
      ExoPlayerImplInternal.PlaybackInfoUpdateListener var16,
      PlayerId var17
   ) {
      this.playbackInfoUpdateListener = var16;
      this.renderers = var1;
      this.trackSelector = var2;
      this.emptyTrackSelectorResult = var3;
      this.loadControl = var4;
      this.bandwidthMeter = var5;
      this.repeatMode = var6;
      this.shuffleModeEnabled = var7;
      this.seekParameters = var9;
      this.livePlaybackSpeedControl = var10;
      this.releaseTimeoutMs = var11;
      this.setForegroundModeTimeoutMs = var11;
      this.pauseAtEndOfWindow = var13;
      this.clock = var15;
      this.playbackMaybeBecameStuckAtMs = -9223372036854775807L;
      this.backBufferDurationUs = var4.getBackBufferDurationUs();
      this.retainBackBufferFromKeyframe = var4.retainBackBufferFromKeyframe();
      PlaybackInfo var21 = PlaybackInfo.createDummy(var3);
      this.playbackInfo = var21;
      this.playbackInfoUpdate = new ExoPlayerImplInternal.PlaybackInfoUpdate(var21);
      this.rendererCapabilities = new RendererCapabilities[var1.length];

      for (int var22 = 0; var22 < var1.length; var22++) {
         var1[var22].init(var22, var17);
         this.rendererCapabilities[var22] = var1[var22].getCapabilities();
      }

      this.mediaClock = new DefaultMediaClock(this, var15);
      this.pendingMessages = new ArrayList<>();
      this.renderersToReset = Sets.newIdentityHashSet();
      this.window = new Timeline.Window();
      this.period = new Timeline.Period();
      var2.init(this, var5);
      this.deliverPendingMessageAtStartPositionRequired = true;
      Handler var18 = new Handler(var14);
      this.queue = new MediaPeriodQueue(var8, var18);
      this.mediaSourceList = new MediaSourceList(this, var8, var18, var17);
      HandlerThread var19 = new HandlerThread("ExoPlayer:Playback", -16);
      this.internalPlaybackThread = var19;
      var19.start();
      Looper var20 = var19.getLooper();
      this.playbackLooper = var20;
      this.handler = var15.createHandler(var20, this);
   }

   private void addMediaItemsInternal(ExoPlayerImplInternal.MediaSourceListUpdateMessage var1, int var2) throws ExoPlaybackException {
      this.playbackInfoUpdate.incrementPendingOperationAcks(1);
      MediaSourceList var4 = this.mediaSourceList;
      int var3 = var2;
      if (var2 == -1) {
         var3 = var4.getSize();
      }

      this.handleMediaSourceListInfoRefreshed(var4.addMediaSources(var3, var1.mediaSourceHolders, var1.shuffleOrder), false);
   }

   private void attemptRendererErrorRecovery() throws ExoPlaybackException {
      this.seekToCurrentPosition(true);
   }

   private void deliverMessage(PlayerMessage var1) throws ExoPlaybackException {
      if (!var1.isCanceled()) {
         try {
            var1.getTarget().handleMessage(var1.getType(), var1.getPayload());
         } finally {
            var1.markAsProcessed(true);
         }
      }
   }

   private void disableRenderer(Renderer var1) throws ExoPlaybackException {
      if (isRendererEnabled(var1)) {
         this.mediaClock.onRendererDisabled(var1);
         this.ensureStopped(var1);
         var1.disable();
         this.enabledRendererCount--;
      }
   }

   private void doSomeWork() throws ExoPlaybackException, IOException {
      long var7 = this.clock.uptimeMillis();
      this.updatePeriods();
      if (this.playbackInfo.playbackState != 1 && this.playbackInfo.playbackState != 4) {
         MediaPeriodHolder var11 = this.queue.getPlayingPeriod();
         if (var11 == null) {
            this.scheduleNextWork(var7, 10L);
         } else {
            TraceUtil.beginSection("doSomeWork");
            this.updatePlaybackPositions();
            boolean var3;
            boolean var6;
            if (var11.prepared) {
               long var9 = SystemClock.elapsedRealtime();
               var11.mediaPeriod.discardBuffer(this.playbackInfo.positionUs - this.backBufferDurationUs, this.retainBackBufferFromKeyframe);
               int var2 = 0;
               boolean var1 = true;
               boolean var5 = true;

               while (true) {
                  Renderer[] var12 = this.renderers;
                  var3 = var1;
                  var6 = var5;
                  if (var2 >= var12.length) {
                     break;
                  }

                  Renderer var24 = var12[var2];
                  if (!isRendererEnabled(var24)) {
                     var3 = var1;
                     var6 = var5;
                  } else {
                     var24.render(this.rendererPositionUs, var9 * 1000L);
                     if (var1 && var24.isEnded()) {
                        var1 = true;
                     } else {
                        var1 = false;
                     }

                     if (var11.sampleStreams[var2] != var24.getStream()) {
                        var3 = true;
                     } else {
                        var3 = false;
                     }

                     boolean var4;
                     if (!var3 && var24.hasReadStreamToEnd()) {
                        var4 = true;
                     } else {
                        var4 = false;
                     }

                     if (!var3 && !var4 && !var24.isReady() && !var24.isEnded()) {
                        var4 = false;
                     } else {
                        var4 = true;
                     }

                     if (var5 && var4) {
                        var5 = true;
                     } else {
                        var5 = false;
                     }

                     var3 = var1;
                     var6 = var5;
                     if (!var4) {
                        var24.maybeThrowStreamError();
                        var6 = var5;
                        var3 = var1;
                     }
                  }

                  var2++;
                  var1 = var3;
                  var5 = var6;
               }
            } else {
               var11.mediaPeriod.maybeThrowPrepareError();
               var3 = true;
               var6 = true;
            }

            long var23 = var11.info.durationUs;
            boolean var14;
            if (!var3 || !var11.prepared || var23 != -9223372036854775807L && var23 > this.playbackInfo.positionUs) {
               var14 = 0;
            } else {
               var14 = 1;
            }

            if (var14 && this.pendingPauseAtEndOfPeriod) {
               this.pendingPauseAtEndOfPeriod = false;
               this.setPlayWhenReadyInternal(false, this.playbackInfo.playbackSuppressionReason, false, 5);
            }

            if (var14 && var11.info.isFinal) {
               this.setState(4);
               this.stopRenderers();
            } else if (this.playbackInfo.playbackState == 2 && this.shouldTransitionToReadyState(var6)) {
               this.setState(3);
               this.pendingRecoverableRendererError = null;
               if (this.shouldPlayWhenReady()) {
                  this.startRenderers();
               }
            } else if (this.playbackInfo.playbackState == 3 && (this.enabledRendererCount == 0 ? !this.isTimelineReady() : !var6)) {
               this.isRebuffering = this.shouldPlayWhenReady();
               this.setState(2);
               if (this.isRebuffering) {
                  this.notifyTrackSelectionRebuffer();
                  this.livePlaybackSpeedControl.notifyRebuffer();
               }

               this.stopRenderers();
            }

            label140: {
               if (this.playbackInfo.playbackState == 2) {
                  var14 = 0;

                  while (true) {
                     Renderer[] var25 = this.renderers;
                     if (var14 >= var25.length) {
                        if (!this.playbackInfo.isLoading && this.playbackInfo.totalBufferedDurationUs < 500000L && this.isLoadingPossible()) {
                           var14 = (boolean)1;
                           break label140;
                        }
                        break;
                     }

                     if (isRendererEnabled(var25[var14]) && this.renderers[var14].getStream() == var11.sampleStreams[var14]) {
                        this.renderers[var14].maybeThrowStreamError();
                     }

                     var14++;
                  }
               }

               var14 = (boolean)0;
            }

            if (!var14) {
               this.playbackMaybeBecameStuckAtMs = -9223372036854775807L;
            } else if (this.playbackMaybeBecameStuckAtMs == -9223372036854775807L) {
               this.playbackMaybeBecameStuckAtMs = this.clock.elapsedRealtime();
            } else if (this.clock.elapsedRealtime() - this.playbackMaybeBecameStuckAtMs >= 4000L) {
               throw new IllegalStateException("Playback stuck buffering and not loading");
            }

            if (this.offloadSchedulingEnabled != this.playbackInfo.offloadSchedulingEnabled) {
               this.playbackInfo = this.playbackInfo.copyWithOffloadSchedulingEnabled(this.offloadSchedulingEnabled);
            }

            boolean var21;
            if ((!this.shouldPlayWhenReady() || this.playbackInfo.playbackState != 3) && this.playbackInfo.playbackState != 2) {
               if (this.enabledRendererCount != 0 && this.playbackInfo.playbackState != 4) {
                  this.scheduleNextWork(var7, 1000L);
               } else {
                  this.handler.removeMessages(2);
               }

               var21 = false;
            } else {
               var21 = this.maybeScheduleWakeup(var7, 10L) ^ true;
            }

            if (this.playbackInfo.sleepingForOffload != var21) {
               this.playbackInfo = this.playbackInfo.copyWithSleepingForOffload(var21);
            }

            this.requestForRendererSleep = false;
            TraceUtil.endSection();
         }
      } else {
         this.handler.removeMessages(2);
      }
   }

   private void enableRenderer(int var1, boolean var2) throws ExoPlaybackException {
      Renderer var7 = this.renderers[var1];
      if (!isRendererEnabled(var7)) {
         MediaPeriodHolder var6 = this.queue.getReadingPeriod();
         boolean var4;
         if (var6 == this.queue.getPlayingPeriod()) {
            var4 = true;
         } else {
            var4 = false;
         }

         TrackSelectorResult var8 = var6.getTrackSelectorResult();
         RendererConfiguration var5 = var8.rendererConfigurations[var1];
         Format[] var10 = getFormats(var8.selections[var1]);
         boolean var3;
         if (this.shouldPlayWhenReady() && this.playbackInfo.playbackState == 3) {
            var3 = true;
         } else {
            var3 = false;
         }

         if (!var2 && var3) {
            var2 = true;
         } else {
            var2 = false;
         }

         this.enabledRendererCount++;
         this.renderersToReset.add(var7);
         var7.enable(var5, var10, var6.sampleStreams[var1], this.rendererPositionUs, var2, var4, var6.getStartPositionRendererTime(), var6.getRendererOffset());
         var7.handleMessage(11, new Renderer.WakeupListener(this) {
            final ExoPlayerImplInternal this$0;

            {
               this.this$0 = var1;
            }

            @Override
            public void onSleep(long var1) {
               if (var1 >= 2000L) {
                  this.this$0.requestForRendererSleep = true;
               }
            }

            @Override
            public void onWakeup() {
               this.this$0.handler.sendEmptyMessage(2);
            }
         });
         this.mediaClock.onRendererEnabled(var7);
         if (var3) {
            var7.start();
         }
      }
   }

   private void enableRenderers() throws ExoPlaybackException {
      this.enableRenderers(new boolean[this.renderers.length]);
   }

   private void enableRenderers(boolean[] var1) throws ExoPlaybackException {
      MediaPeriodHolder var5 = this.queue.getReadingPeriod();
      TrackSelectorResult var6 = var5.getTrackSelectorResult();
      byte var4 = 0;
      int var3 = 0;

      while (true) {
         int var2 = var4;
         if (var3 >= this.renderers.length) {
            for (; var2 < this.renderers.length; var2++) {
               if (var6.isRendererEnabled(var2)) {
                  this.enableRenderer(var2, var1[var2]);
               }
            }

            var5.allRenderersInCorrectState = true;
            return;
         }

         if (!var6.isRendererEnabled(var3) && this.renderersToReset.remove(this.renderers[var3])) {
            this.renderers[var3].reset();
         }

         var3++;
      }
   }

   private void ensureStopped(Renderer var1) throws ExoPlaybackException {
      if (var1.getState() == 2) {
         var1.stop();
      }
   }

   private ImmutableList<Metadata> extractMetadataFromTrackSelectionArray(ExoTrackSelection[] var1) {
      Builder var6 = new Builder();
      int var5 = var1.length;
      int var4 = 0;
      boolean var3 = false;

      while (var4 < var5) {
         ExoTrackSelection var7 = var1[var4];
         boolean var2 = var3;
         if (var7 != null) {
            Format var9 = var7.getFormat(0);
            if (var9.metadata == null) {
               var6.add(new Metadata());
               var2 = var3;
            } else {
               var6.add(var9.metadata);
               var2 = true;
            }
         }

         var4++;
         var3 = var2;
      }

      ImmutableList var8;
      if (var3) {
         var8 = var6.build();
      } else {
         var8 = ImmutableList.of();
      }

      return var8;
   }

   private long getCurrentLiveOffsetUs() {
      return this.getLiveOffsetUs(this.playbackInfo.timeline, this.playbackInfo.periodId.periodUid, this.playbackInfo.positionUs);
   }

   private static Format[] getFormats(ExoTrackSelection var0) {
      int var2 = 0;
      int var1;
      if (var0 != null) {
         var1 = var0.length();
      } else {
         var1 = 0;
      }

      Format[] var3;
      for (var3 = new Format[var1]; var2 < var1; var2++) {
         var3[var2] = var0.getFormat(var2);
      }

      return var3;
   }

   private long getLiveOffsetUs(Timeline var1, Object var2, long var3) {
      var1.getWindow(var1.getPeriodByUid(var2, this.period).windowIndex, this.window);
      return this.window.windowStartTimeMs != -9223372036854775807L && this.window.isLive() && this.window.isDynamic
         ? Util.msToUs(this.window.getCurrentUnixTimeMs() - this.window.windowStartTimeMs) - (var3 + this.period.getPositionInWindowUs())
         : -9223372036854775807L;
   }

   private long getMaxRendererReadPositionUs() {
      MediaPeriodHolder var6 = this.queue.getReadingPeriod();
      if (var6 == null) {
         return 0L;
      } else {
         long var2 = var6.getRendererOffset();
         if (!var6.prepared) {
            return var2;
         } else {
            int var1 = 0;

            while (true) {
               Renderer[] var7 = this.renderers;
               if (var1 >= var7.length) {
                  return var2;
               }

               long var4 = var2;
               if (isRendererEnabled(var7[var1])) {
                  if (this.renderers[var1].getStream() != var6.sampleStreams[var1]) {
                     var4 = var2;
                  } else {
                     var4 = this.renderers[var1].getReadingPositionUs();
                     if (var4 == Long.MIN_VALUE) {
                        return Long.MIN_VALUE;
                     }

                     var4 = Math.max(var4, var2);
                  }
               }

               var1++;
               var2 = var4;
            }
         }
      }
   }

   private Pair<MediaSource.MediaPeriodId, Long> getPlaceholderFirstMediaPeriodPositionUs(Timeline var1) {
      boolean var7 = var1.isEmpty();
      long var5 = 0L;
      if (var7) {
         return Pair.create(PlaybackInfo.getDummyPeriodForEmptyTimeline(), 0L);
      } else {
         int var2 = var1.getFirstWindowIndex(this.shuffleModeEnabled);
         Pair var8 = var1.getPeriodPositionUs(this.window, this.period, var2, -9223372036854775807L);
         MediaSource.MediaPeriodId var9 = this.queue.resolveMediaPeriodIdForAdsAfterPeriodPositionChange(var1, var8.first, 0L);
         long var3 = (Long)var8.second;
         if (var9.isAd()) {
            var1.getPeriodByUid(var9.periodUid, this.period);
            var3 = var5;
            if (var9.adIndexInAdGroup == this.period.getFirstAdIndexToPlay(var9.adGroupIndex)) {
               var3 = this.period.getAdResumePositionUs();
            }
         }

         return Pair.create(var9, var3);
      }
   }

   private long getTotalBufferedDurationUs() {
      return this.getTotalBufferedDurationUs(this.playbackInfo.bufferedPositionUs);
   }

   private long getTotalBufferedDurationUs(long var1) {
      MediaPeriodHolder var3 = this.queue.getLoadingPeriod();
      return var3 == null ? 0L : Math.max(0L, var1 - var3.toPeriodTime(this.rendererPositionUs));
   }

   private void handleContinueLoadingRequested(MediaPeriod var1) {
      if (this.queue.isLoading(var1)) {
         this.queue.reevaluateBuffer(this.rendererPositionUs);
         this.maybeContinueLoading();
      }
   }

   private void handleIoException(IOException var1, int var2) {
      ExoPlaybackException var3 = ExoPlaybackException.createForSource(var1, var2);
      MediaPeriodHolder var4 = this.queue.getPlayingPeriod();
      ExoPlaybackException var5 = var3;
      if (var4 != null) {
         var5 = var3.copyWithMediaPeriodId(var4.info.id);
      }

      Log.e("ExoPlayerImplInternal", "Playback error", var5);
      this.stopInternal(false, false);
      this.playbackInfo = this.playbackInfo.copyWithPlaybackError(var5);
   }

   private void handleLoadingMediaPeriodChanged(boolean var1) {
      MediaPeriodHolder var6 = this.queue.getLoadingPeriod();
      MediaSource.MediaPeriodId var5;
      if (var6 == null) {
         var5 = this.playbackInfo.periodId;
      } else {
         var5 = var6.info.id;
      }

      boolean var2 = this.playbackInfo.loadingMediaPeriodId.equals(var5) ^ true;
      if (var2) {
         this.playbackInfo = this.playbackInfo.copyWithLoadingMediaPeriodId(var5);
      }

      PlaybackInfo var7 = this.playbackInfo;
      long var3;
      if (var6 == null) {
         var3 = var7.positionUs;
      } else {
         var3 = var6.getBufferedPositionUs();
      }

      var7.bufferedPositionUs = var3;
      this.playbackInfo.totalBufferedDurationUs = this.getTotalBufferedDurationUs();
      if ((var2 || var1) && var6 != null && var6.prepared) {
         this.updateLoadControlTrackSelection(var6.getTrackGroups(), var6.getTrackSelectorResult());
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void handleMediaSourceListInfoRefreshed(Timeline var1, boolean var2) throws ExoPlaybackException {
      ExoPlayerImplInternal.PositionUpdateForPlaylistChange var20 = resolvePositionForPlaylistChange(
         var1, this.playbackInfo, this.pendingInitialSeekPosition, this.queue, this.repeatMode, this.shuffleModeEnabled, this.window, this.period
      );
      MediaSource.MediaPeriodId var19 = var20.periodId;
      long var12 = var20.requestedContentPositionUs;
      boolean var5 = var20.forceBufferingState;
      long var8 = var20.periodPositionUs;
      boolean var4;
      if (this.playbackInfo.periodId.equals(var19) && var8 == this.playbackInfo.positionUs) {
         var4 = false;
      } else {
         var4 = true;
      }

      byte var3 = 3;
      long var10 = -9223372036854775807L;

      long var6;
      label972: {
         Throwable var18;
         label952: {
            Throwable var109;
            label951: {
               label963: {
                  label949: {
                     try {
                        if (!var20.endPlayback) {
                           break label949;
                        }

                        if (this.playbackInfo.playbackState != 1) {
                           this.setState(4);
                        }
                     } catch (Throwable var94) {
                        var109 = var94;
                        boolean var10001 = false;
                        break label963;
                     }

                     try {
                        this.resetInternal(false, false, false, true);
                     } catch (Throwable var93) {
                        var109 = var93;
                        boolean var110 = false;
                        break label963;
                     }
                  }

                  if (var4) {
                     var6 = var8;

                     try {
                        if (var1.isEmpty()) {
                           break label972;
                        }

                        var102 = this.queue.getPlayingPeriod();
                     } catch (Throwable var89) {
                        var109 = var89;
                        boolean var113 = false;
                        break label951;
                     }

                     while (var102 != null) {
                        try {
                           if (var102.info.id.equals(var19)) {
                              var102.info = this.queue.getUpdatedMediaPeriodInfo(var1, var102.info);
                              var102.updateClipping();
                           }
                        } catch (Throwable var91) {
                           var109 = var91;
                           boolean var114 = false;
                           break label951;
                        }

                        try {
                           var102 = var102.getNext();
                        } catch (Throwable var90) {
                           var109 = var90;
                           boolean var115 = false;
                           break label951;
                        }
                     }

                     try {
                        var6 = this.seekToPeriodPosition(var19, var8, var5);
                        break label972;
                     } catch (Throwable var88) {
                        var109 = var88;
                        boolean var116 = false;
                        break label951;
                     }
                  }

                  long var14;
                  long var16;
                  try {
                     var101 = this.queue;
                     var16 = this.rendererPositionUs;
                     var14 = this.getMaxRendererReadPositionUs();
                  } catch (Throwable var92) {
                     var109 = var92;
                     boolean var111 = false;
                     break label963;
                  }

                  var6 = var8;

                  try {
                     if (var101.updateQueuedPeriods(var1, var16, var14)) {
                        break label972;
                     }

                     this.seekToCurrentPosition(false);
                  } catch (Throwable var87) {
                     var109 = var87;
                     boolean var112 = false;
                     break label951;
                  }

                  var6 = var8;
                  break label972;
               }

               var18 = var109;
               break label952;
            }

            var18 = var109;
         }

         Timeline var22 = this.playbackInfo.timeline;
         MediaSource.MediaPeriodId var21 = this.playbackInfo.periodId;
         var6 = var10;
         if (var20.setTargetLiveOffset) {
            var6 = var8;
         }

         this.updatePlaybackSpeedSettingsForNewPeriod(var1, var19, var22, var21, var6);
         if (var4 || var12 != this.playbackInfo.requestedContentPositionUs) {
            Object var105 = this.playbackInfo.periodId.periodUid;
            Timeline var107 = this.playbackInfo.timeline;
            if (var4 && var2 && !var107.isEmpty() && !var107.getPeriodByUid(var105, this.period).isPlaceholder) {
               var2 = true;
            } else {
               var2 = false;
            }

            var6 = this.playbackInfo.discontinuityStartPositionUs;
            if (var1.getIndexOfPeriod(var105) == -1) {
               var3 = 4;
            }

            this.playbackInfo = this.handlePositionDiscontinuity(var19, var8, var12, var6, var2, var3);
         }

         this.resetPendingPauseAtEndOfPeriod();
         this.resolvePendingMessagePositions(var1, this.playbackInfo.timeline);
         this.playbackInfo = this.playbackInfo.copyWithTimeline(var1);
         if (!var1.isEmpty()) {
            this.pendingInitialSeekPosition = null;
         }

         this.handleLoadingMediaPeriodChanged(false);
         throw var18;
      }

      Timeline var103 = this.playbackInfo.timeline;
      MediaSource.MediaPeriodId var108 = this.playbackInfo.periodId;
      if (var20.setTargetLiveOffset) {
         var8 = var6;
      } else {
         var8 = -9223372036854775807L;
      }

      this.updatePlaybackSpeedSettingsForNewPeriod(var1, var19, var103, var108, var8);
      if (var4 || var12 != this.playbackInfo.requestedContentPositionUs) {
         Object var106 = this.playbackInfo.periodId.periodUid;
         var103 = this.playbackInfo.timeline;
         if (var4 && var2 && !var103.isEmpty() && !var103.getPeriodByUid(var106, this.period).isPlaceholder) {
            var2 = true;
         } else {
            var2 = false;
         }

         var8 = this.playbackInfo.discontinuityStartPositionUs;
         if (var1.getIndexOfPeriod(var106) == -1) {
            var3 = 4;
         }

         this.playbackInfo = this.handlePositionDiscontinuity(var19, var6, var12, var8, var2, var3);
      }

      this.resetPendingPauseAtEndOfPeriod();
      this.resolvePendingMessagePositions(var1, this.playbackInfo.timeline);
      this.playbackInfo = this.playbackInfo.copyWithTimeline(var1);
      if (!var1.isEmpty()) {
         this.pendingInitialSeekPosition = null;
      }

      this.handleLoadingMediaPeriodChanged(false);
   }

   private void handlePeriodPrepared(MediaPeriod var1) throws ExoPlaybackException {
      if (this.queue.isLoading(var1)) {
         MediaPeriodHolder var2 = this.queue.getLoadingPeriod();
         var2.handlePrepared(this.mediaClock.getPlaybackParameters().speed, this.playbackInfo.timeline);
         this.updateLoadControlTrackSelection(var2.getTrackGroups(), var2.getTrackSelectorResult());
         if (var2 == this.queue.getPlayingPeriod()) {
            this.resetRendererPosition(var2.info.startPositionUs);
            this.enableRenderers();
            this.playbackInfo = this.handlePositionDiscontinuity(
               this.playbackInfo.periodId, var2.info.startPositionUs, this.playbackInfo.requestedContentPositionUs, var2.info.startPositionUs, false, 5
            );
         }

         this.maybeContinueLoading();
      }
   }

   private void handlePlaybackParameters(PlaybackParameters var1, float var2, boolean var3, boolean var4) throws ExoPlaybackException {
      if (var3) {
         if (var4) {
            this.playbackInfoUpdate.incrementPendingOperationAcks(1);
         }

         this.playbackInfo = this.playbackInfo.copyWithPlaybackParameters(var1);
      }

      this.updateTrackSelectionPlaybackSpeed(var1.speed);

      for (Renderer var8 : this.renderers) {
         if (var8 != null) {
            var8.setPlaybackSpeed(var2, var1.speed);
         }
      }
   }

   private void handlePlaybackParameters(PlaybackParameters var1, boolean var2) throws ExoPlaybackException {
      this.handlePlaybackParameters(var1, var1.speed, true, var2);
   }

   private PlaybackInfo handlePositionDiscontinuity(MediaSource.MediaPeriodId var1, long var2, long var4, long var6, boolean var8, int var9) {
      boolean var10;
      if (!this.deliverPendingMessageAtStartPositionRequired && var2 == this.playbackInfo.positionUs && var1.equals(this.playbackInfo.periodId)) {
         var10 = false;
      } else {
         var10 = true;
      }

      this.deliverPendingMessageAtStartPositionRequired = var10;
      this.resetPendingPauseAtEndOfPeriod();
      TrackGroupArray var13 = this.playbackInfo.trackGroups;
      TrackSelectorResult var12 = this.playbackInfo.trackSelectorResult;
      Object var11 = this.playbackInfo.staticMetadata;
      if (this.mediaSourceList.isPrepared()) {
         MediaPeriodHolder var19 = this.queue.getPlayingPeriod();
         if (var19 == null) {
            var11 = TrackGroupArray.EMPTY;
         } else {
            var11 = var19.getTrackGroups();
         }

         if (var19 == null) {
            var12 = this.emptyTrackSelectorResult;
         } else {
            var12 = var19.getTrackSelectorResult();
         }

         ImmutableList var14 = this.extractMetadataFromTrackSelectionArray(var12.selections);
         if (var19 != null && var19.info.requestedContentPositionUs != var4) {
            var19.info = var19.info.copyWithRequestedContentPositionUs(var4);
         }

         var13 = (TrackGroupArray)var11;
         var11 = var12;
         var12 = var14;
      } else {
         if (!var1.equals(this.playbackInfo.periodId)) {
            var13 = TrackGroupArray.EMPTY;
            var12 = this.emptyTrackSelectorResult;
            var11 = ImmutableList.of();
         }

         var12 = (TrackSelectorResult)var11;
         var11 = var12;
      }

      if (var8) {
         this.playbackInfoUpdate.setPositionDiscontinuity(var9);
      }

      return this.playbackInfo.copyWithNewPosition(var1, var2, var4, var6, this.getTotalBufferedDurationUs(), var13, (TrackSelectorResult)var11, var12);
   }

   private boolean hasReachedServerSideInsertedAdsTransition(Renderer var1, MediaPeriodHolder var2) {
      MediaPeriodHolder var4 = var2.getNext();
      boolean var3;
      if (!var2.info.isFollowedByTransitionToSameStream
         || !var4.prepared
         || !(var1 instanceof TextRenderer) && !(var1 instanceof MetadataRenderer) && var1.getReadingPositionUs() < var4.getStartPositionRendererTime()) {
         var3 = false;
      } else {
         var3 = true;
      }

      return var3;
   }

   private boolean hasReadingPeriodFinishedReading() {
      MediaPeriodHolder var2 = this.queue.getReadingPeriod();
      if (!var2.prepared) {
         return false;
      } else {
         int var1 = 0;

         while (true) {
            Renderer[] var3 = this.renderers;
            if (var1 >= var3.length) {
               return true;
            }

            Renderer var5 = var3[var1];
            SampleStream var4 = var2.sampleStreams[var1];
            if (var5.getStream() != var4 || var4 != null && !var5.hasReadStreamToEnd() && !this.hasReachedServerSideInsertedAdsTransition(var5, var2)) {
               return false;
            }

            var1++;
         }
      }
   }

   private static boolean isIgnorableServerSideAdInsertionPeriodChange(
      boolean var0, MediaSource.MediaPeriodId var1, long var2, MediaSource.MediaPeriodId var4, Timeline.Period var5, long var6
   ) {
      boolean var10 = false;
      boolean var9 = false;
      boolean var8 = var10;
      if (!var0) {
         var8 = var10;
         if (var2 == var6) {
            if (!var1.periodUid.equals(var4.periodUid)) {
               var8 = var10;
            } else {
               if (var1.isAd() && var5.isServerSideInsertedAdGroup(var1.adGroupIndex)) {
                  var0 = var9;
                  if (var5.getAdState(var1.adGroupIndex, var1.adIndexInAdGroup) != 4) {
                     var0 = var9;
                     if (var5.getAdState(var1.adGroupIndex, var1.adIndexInAdGroup) != 2) {
                        var0 = true;
                     }
                  }

                  return var0;
               }

               var8 = var10;
               if (var4.isAd()) {
                  var8 = var10;
                  if (var5.isServerSideInsertedAdGroup(var4.adGroupIndex)) {
                     var8 = true;
                  }
               }
            }
         }
      }

      return var8;
   }

   private boolean isLoadingPossible() {
      MediaPeriodHolder var1 = this.queue.getLoadingPeriod();
      return var1 == null ? false : var1.getNextLoadPositionUs() != Long.MIN_VALUE;
   }

   private static boolean isRendererEnabled(Renderer var0) {
      boolean var1;
      if (var0.getState() != 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private boolean isTimelineReady() {
      MediaPeriodHolder var4 = this.queue.getPlayingPeriod();
      long var2 = var4.info.durationUs;
      boolean var1;
      if (!var4.prepared || var2 != -9223372036854775807L && this.playbackInfo.positionUs >= var2 && this.shouldPlayWhenReady()) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   private static boolean isUsingPlaceholderPeriod(PlaybackInfo var0, Timeline.Period var1) {
      MediaSource.MediaPeriodId var3 = var0.periodId;
      Timeline var4 = var0.timeline;
      boolean var2;
      if (!var4.isEmpty() && !var4.getPeriodByUid(var3.periodUid, var1).isPlaceholder) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   private void maybeContinueLoading() {
      boolean var1 = this.shouldContinueLoading();
      this.shouldContinueLoading = var1;
      if (var1) {
         this.queue.getLoadingPeriod().continueLoading(this.rendererPositionUs);
      }

      this.updateIsLoading();
   }

   private void maybeNotifyPlaybackInfoChanged() {
      this.playbackInfoUpdate.setPlaybackInfo(this.playbackInfo);
      if (this.playbackInfoUpdate.hasPendingChange) {
         this.playbackInfoUpdateListener.onPlaybackInfoUpdate(this.playbackInfoUpdate);
         this.playbackInfoUpdate = new ExoPlayerImplInternal.PlaybackInfoUpdate(this.playbackInfo);
      }
   }

   private boolean maybeScheduleWakeup(long var1, long var3) {
      if (this.offloadSchedulingEnabled && this.requestForRendererSleep) {
         return false;
      } else {
         this.scheduleNextWork(var1, var3);
         return true;
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private void maybeTriggerPendingMessages(long var1, long var3) throws ExoPlaybackException {
      if (!this.pendingMessages.isEmpty() && !this.playbackInfo.periodId.isAd()) {
         long var8 = var1;
         if (this.deliverPendingMessageAtStartPositionRequired) {
            var8 = var1 - 1L;
            this.deliverPendingMessageAtStartPositionRequired = false;
         }

         int var7 = this.playbackInfo.timeline.getIndexOfPeriod(this.playbackInfo.periodId.periodUid);
         int var6 = Math.min(this.nextPendingMessageIndexHint, this.pendingMessages.size());
         int var5 = var6;
         ExoPlayerImplInternal.PendingMessageInfo var12;
         if (var6 > 0) {
            var12 = this.pendingMessages.get(var6 - 1);
            var5 = var6;
            var1 = var8;
         } else {
            var12 = null;
            var1 = var8;
         }

         while (var12 != null && (var12.resolvedPeriodIndex > var7 || var12.resolvedPeriodIndex == var7 && var12.resolvedPeriodTimeUs > var1)) {
            var6 = var5 - 1;
            var5 = var6;
            if (var6 > 0) {
               var12 = this.pendingMessages.get(var6 - 1);
               var5 = var6;
            } else {
               var12 = null;
               var1 = var1;
            }
         }

         if (var5 < this.pendingMessages.size()) {
            var12 = this.pendingMessages.get(var5);
         } else {
            var12 = null;
            var1 = var1;
            var5 = var5;
         }

         ExoPlayerImplInternal.PendingMessageInfo var13;
         while (true) {
            var6 = var5;
            var13 = var12;
            if (var12 == null) {
               break;
            }

            var6 = var5;
            var13 = var12;
            if (var12.resolvedPeriodUid == null) {
               break;
            }

            if (var12.resolvedPeriodIndex >= var7) {
               var6 = var5;
               var13 = var12;
               if (var12.resolvedPeriodIndex != var7) {
                  break;
               }

               var6 = var5;
               var13 = var12;
               if (var12.resolvedPeriodTimeUs > var1) {
                  break;
               }
            }

            if (++var5 < this.pendingMessages.size()) {
               var12 = this.pendingMessages.get(var5);
            } else {
               var12 = null;
               var1 = var1;
               var5 = var5;
            }
         }

         while (
            var13 != null
               && var13.resolvedPeriodUid != null
               && var13.resolvedPeriodIndex == var7
               && var13.resolvedPeriodTimeUs > var1
               && var13.resolvedPeriodTimeUs <= var3
         ) {
            try {
               this.sendMessageToTarget(var13.message);
            } finally {
               if (var13.message.getDeleteAfterDelivery() || var13.message.isCanceled()) {
                  this.pendingMessages.remove(var6);
               }
            }

            if (var6 < this.pendingMessages.size()) {
               var13 = this.pendingMessages.get(var6);
            } else {
               var13 = null;
            }
         }

         this.nextPendingMessageIndexHint = var6;
      }
   }

   private void maybeUpdateLoadingPeriod() throws ExoPlaybackException {
      this.queue.reevaluateBuffer(this.rendererPositionUs);
      if (this.queue.shouldLoadNextMediaPeriod()) {
         MediaPeriodInfo var1 = this.queue.getNextMediaPeriodInfo(this.rendererPositionUs, this.playbackInfo);
         if (var1 != null) {
            MediaPeriodHolder var2 = this.queue
               .enqueueNextMediaPeriodHolder(
                  this.rendererCapabilities, this.trackSelector, this.loadControl.getAllocator(), this.mediaSourceList, var1, this.emptyTrackSelectorResult
               );
            var2.mediaPeriod.prepare(this, var1.startPositionUs);
            if (this.queue.getPlayingPeriod() == var2) {
               this.resetRendererPosition(var1.startPositionUs);
            }

            this.handleLoadingMediaPeriodChanged(false);
         }
      }

      if (this.shouldContinueLoading) {
         this.shouldContinueLoading = this.isLoadingPossible();
         this.updateIsLoading();
      } else {
         this.maybeContinueLoading();
      }
   }

   private void maybeUpdatePlayingPeriod() throws ExoPlaybackException {
      for (boolean var1 = false; this.shouldAdvancePlayingPeriod(); var1 = true) {
         if (var1) {
            this.maybeNotifyPlaybackInfoChanged();
         }

         MediaPeriodHolder var2 = (MediaPeriodHolder)Assertions.checkNotNull(this.queue.advancePlayingPeriod());
         if (this.playbackInfo.periodId.periodUid.equals(var2.info.id.periodUid)
            && this.playbackInfo.periodId.adGroupIndex == -1
            && var2.info.id.adGroupIndex == -1
            && this.playbackInfo.periodId.nextAdGroupIndex != var2.info.id.nextAdGroupIndex) {
            var1 = true;
         } else {
            var1 = false;
         }

         this.playbackInfo = this.handlePositionDiscontinuity(
            var2.info.id, var2.info.startPositionUs, var2.info.requestedContentPositionUs, var2.info.startPositionUs, var1 ^ true, 0
         );
         this.resetPendingPauseAtEndOfPeriod();
         this.updatePlaybackPositions();
      }
   }

   private void maybeUpdateReadingPeriod() {
      MediaPeriodHolder var7 = this.queue.getReadingPeriod();
      if (var7 != null) {
         MediaPeriodHolder var8 = var7.getNext();
         byte var2 = 0;
         if (var8 != null && !this.pendingPauseAtEndOfPeriod) {
            if (this.hasReadingPeriodFinishedReading()) {
               if (var7.getNext().prepared || this.rendererPositionUs >= var7.getNext().getStartPositionRendererTime()) {
                  TrackSelectorResult var17 = var7.getTrackSelectorResult();
                  MediaPeriodHolder var10 = this.queue.advanceReadingPeriod();
                  TrackSelectorResult var18 = var10.getTrackSelectorResult();
                  this.updatePlaybackSpeedSettingsForNewPeriod(
                     this.playbackInfo.timeline, var10.info.id, this.playbackInfo.timeline, var7.info.id, -9223372036854775807L
                  );
                  if (var10.prepared && var10.mediaPeriod.readDiscontinuity() != -9223372036854775807L) {
                     this.setAllRendererStreamsFinal(var10.getStartPositionRendererTime());
                  } else {
                     for (int var12 = 0; var12 < this.renderers.length; var12++) {
                        boolean var5 = var17.isRendererEnabled(var12);
                        boolean var6 = var18.isRendererEnabled(var12);
                        if (var5 && !this.renderers[var12].isCurrentStreamFinal()) {
                           boolean var13;
                           if (this.rendererCapabilities[var12].getTrackType() == -2) {
                              var13 = true;
                           } else {
                              var13 = false;
                           }

                           RendererConfiguration var14 = var17.rendererConfigurations[var12];
                           RendererConfiguration var11 = var18.rendererConfigurations[var12];
                           if (!var6 || !var11.equals(var14) || var13) {
                              this.setCurrentStreamFinal(this.renderers[var12], var10.getStartPositionRendererTime());
                           }
                        }
                     }
                  }
               }
            }
         } else {
            int var1 = var2;
            if (!var7.info.isFinal) {
               if (!this.pendingPauseAtEndOfPeriod) {
                  return;
               }

               var1 = var2;
            }

            while (true) {
               Renderer[] var15 = this.renderers;
               if (var1 >= var15.length) {
                  return;
               }

               Renderer var16 = var15[var1];
               SampleStream var9 = var7.sampleStreams[var1];
               if (var9 != null && var16.getStream() == var9 && var16.hasReadStreamToEnd()) {
                  long var3;
                  if (var7.info.durationUs != -9223372036854775807L && var7.info.durationUs != Long.MIN_VALUE) {
                     var3 = var7.getRendererOffset() + var7.info.durationUs;
                  } else {
                     var3 = -9223372036854775807L;
                  }

                  this.setCurrentStreamFinal(var16, var3);
               }

               var1++;
            }
         }
      }
   }

   private void maybeUpdateReadingRenderers() throws ExoPlaybackException {
      MediaPeriodHolder var1 = this.queue.getReadingPeriod();
      if (var1 != null && this.queue.getPlayingPeriod() != var1 && !var1.allRenderersInCorrectState && this.replaceStreamsOrDisableRendererForTransition()) {
         this.enableRenderers();
      }
   }

   private void mediaSourceListUpdateRequestedInternal() throws ExoPlaybackException {
      this.handleMediaSourceListInfoRefreshed(this.mediaSourceList.createTimeline(), true);
   }

   private void moveMediaItemsInternal(ExoPlayerImplInternal.MoveMediaItemsMessage var1) throws ExoPlaybackException {
      this.playbackInfoUpdate.incrementPendingOperationAcks(1);
      this.handleMediaSourceListInfoRefreshed(
         this.mediaSourceList.moveMediaSourceRange(var1.fromIndex, var1.toIndex, var1.newFromIndex, var1.shuffleOrder), false
      );
   }

   private void notifyTrackSelectionDiscontinuity() {
      for (MediaPeriodHolder var3 = this.queue.getPlayingPeriod(); var3 != null; var3 = var3.getNext()) {
         for (ExoTrackSelection var5 : var3.getTrackSelectorResult().selections) {
            if (var5 != null) {
               var5.onDiscontinuity();
            }
         }
      }
   }

   private void notifyTrackSelectionPlayWhenReadyChanged(boolean var1) {
      for (MediaPeriodHolder var4 = this.queue.getPlayingPeriod(); var4 != null; var4 = var4.getNext()) {
         for (ExoTrackSelection var5 : var4.getTrackSelectorResult().selections) {
            if (var5 != null) {
               var5.onPlayWhenReadyChanged(var1);
            }
         }
      }
   }

   private void notifyTrackSelectionRebuffer() {
      for (MediaPeriodHolder var3 = this.queue.getPlayingPeriod(); var3 != null; var3 = var3.getNext()) {
         for (ExoTrackSelection var5 : var3.getTrackSelectorResult().selections) {
            if (var5 != null) {
               var5.onRebuffer();
            }
         }
      }
   }

   private void prepareInternal() {
      this.playbackInfoUpdate.incrementPendingOperationAcks(1);
      this.resetInternal(false, false, false, true);
      this.loadControl.onPrepared();
      byte var1;
      if (this.playbackInfo.timeline.isEmpty()) {
         var1 = 4;
      } else {
         var1 = 2;
      }

      this.setState(var1);
      this.mediaSourceList.prepare(this.bandwidthMeter.getTransferListener());
      this.handler.sendEmptyMessage(2);
   }

   private void releaseInternal() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: bipush 1
      // 02: bipush 0
      // 03: bipush 1
      // 04: bipush 0
      // 05: invokespecial com/google/android/exoplayer2/ExoPlayerImplInternal.resetInternal (ZZZZ)V
      // 08: aload 0
      // 09: getfield com/google/android/exoplayer2/ExoPlayerImplInternal.loadControl Lcom/google/android/exoplayer2/LoadControl;
      // 0c: invokeinterface com/google/android/exoplayer2/LoadControl.onReleased ()V 1
      // 11: aload 0
      // 12: bipush 1
      // 13: invokespecial com/google/android/exoplayer2/ExoPlayerImplInternal.setState (I)V
      // 16: aload 0
      // 17: getfield com/google/android/exoplayer2/ExoPlayerImplInternal.internalPlaybackThread Landroid/os/HandlerThread;
      // 1a: invokevirtual android/os/HandlerThread.quit ()Z
      // 1d: pop
      // 1e: aload 0
      // 1f: monitorenter
      // 20: aload 0
      // 21: bipush 1
      // 22: putfield com/google/android/exoplayer2/ExoPlayerImplInternal.released Z
      // 25: aload 0
      // 26: invokevirtual java/lang/Object.notifyAll ()V
      // 29: aload 0
      // 2a: monitorexit
      // 2b: return
      // 2c: astore 1
      // 2d: aload 0
      // 2e: monitorexit
      // 2f: aload 1
      // 30: athrow
   }

   private void removeMediaItemsInternal(int var1, int var2, ShuffleOrder var3) throws ExoPlaybackException {
      this.playbackInfoUpdate.incrementPendingOperationAcks(1);
      this.handleMediaSourceListInfoRefreshed(this.mediaSourceList.removeMediaSourceRange(var1, var2, var3), false);
   }

   private boolean replaceStreamsOrDisableRendererForTransition() throws ExoPlaybackException {
      MediaPeriodHolder var5 = this.queue.getReadingPeriod();
      TrackSelectorResult var4 = var5.getTrackSelectorResult();
      int var1 = 0;
      boolean var2 = false;

      while (true) {
         Renderer[] var6 = this.renderers;
         if (var1 >= var6.length) {
            return var2 ^ true;
         }

         Renderer var7 = var6[var1];
         if (isRendererEnabled(var7)) {
            boolean var3;
            if (var7.getStream() != var5.sampleStreams[var1]) {
               var3 = true;
            } else {
               var3 = false;
            }

            if (!var4.isRendererEnabled(var1) || var3) {
               if (!var7.isCurrentStreamFinal()) {
                  var7.replaceStream(getFormats(var4.selections[var1]), var5.sampleStreams[var1], var5.getStartPositionRendererTime(), var5.getRendererOffset());
               } else if (var7.isEnded()) {
                  this.disableRenderer(var7);
               } else {
                  var2 = true;
               }
            }
         }

         var1++;
      }
   }

   private void reselectTracksInternal() throws ExoPlaybackException {
      float var1 = this.mediaClock.getPlaybackParameters().speed;
      MediaPeriodHolder var6 = this.queue.getPlayingPeriod();
      MediaPeriodHolder var7 = this.queue.getReadingPeriod();

      for (int var2 = 1; var6 != null && var6.prepared; var6 = var6.getNext()) {
         TrackSelectorResult var8 = var6.selectTracks(var1, this.playbackInfo.timeline);
         if (!var8.isEquivalent(var6.getTrackSelectorResult())) {
            if (var2) {
               var6 = this.queue.getPlayingPeriod();
               boolean var3 = this.queue.removeAfter(var6);
               boolean[] var14 = new boolean[this.renderers.length];
               long var4 = var6.applyTrackSelection(var8, this.playbackInfo.positionUs, var3, var14);
               if (this.playbackInfo.playbackState != 4 && var4 != this.playbackInfo.positionUs) {
                  var3 = true;
               } else {
                  var3 = false;
               }

               this.playbackInfo = this.handlePositionDiscontinuity(
                  this.playbackInfo.periodId, var4, this.playbackInfo.requestedContentPositionUs, this.playbackInfo.discontinuityStartPositionUs, var3, 5
               );
               if (var3) {
                  this.resetRendererPosition(var4);
               }

               boolean[] var15 = new boolean[this.renderers.length];
               var2 = 0;

               while (true) {
                  Renderer[] var9 = this.renderers;
                  if (var2 >= var9.length) {
                     this.enableRenderers(var15);
                     break;
                  }

                  Renderer var16 = var9[var2];
                  var15[var2] = isRendererEnabled(var16);
                  SampleStream var10 = var6.sampleStreams[var2];
                  if (var15[var2]) {
                     if (var10 != var16.getStream()) {
                        this.disableRenderer(var16);
                     } else if (var14[var2]) {
                        var16.resetPosition(this.rendererPositionUs);
                     }
                  }

                  var2++;
               }
            } else {
               this.queue.removeAfter(var6);
               if (var6.prepared) {
                  var6.applyTrackSelection(var8, Math.max(var6.info.startPositionUs, var6.toPeriodTime(this.rendererPositionUs)), false);
               }
            }

            this.handleLoadingMediaPeriodChanged(true);
            if (this.playbackInfo.playbackState != 4) {
               this.maybeContinueLoading();
               this.updatePlaybackPositions();
               this.handler.sendEmptyMessage(2);
            }

            return;
         }

         if (var6 == var7) {
            var2 = 0;
         }
      }
   }

   private void resetInternal(boolean var1, boolean var2, boolean var3, boolean var4) {
      this.handler.removeMessages(2);
      ExoPlaybackException var12 = null;
      this.pendingRecoverableRendererError = null;
      this.isRebuffering = false;
      this.mediaClock.stop();
      this.rendererPositionUs = 1000000000000L;

      for (Renderer var11 : this.renderers) {
         try {
            this.disableRenderer(var11);
            continue;
         } catch (ExoPlaybackException var18) {
            var11 = var18;
         } catch (RuntimeException var19) {
            var11 = var19;
         }

         Log.e("ExoPlayerImplInternal", "Disable failed.", var11);
      }

      if (var1) {
         for (Renderer var27 : this.renderers) {
            if (this.renderersToReset.remove(var27)) {
               try {
                  var27.reset();
               } catch (RuntimeException var17) {
                  Log.e("ExoPlayerImplInternal", "Reset failed.", var17);
               }
            }
         }
      }

      this.enabledRendererCount = 0;
      MediaSource.MediaPeriodId var26 = this.playbackInfo.periodId;
      long var9 = this.playbackInfo.positionUs;
      long var7;
      if (!this.playbackInfo.periodId.isAd() && !isUsingPlaceholderPeriod(this.playbackInfo, this.period)) {
         var7 = this.playbackInfo.positionUs;
      } else {
         var7 = this.playbackInfo.requestedContentPositionUs;
      }

      boolean var21;
      label67: {
         if (var2) {
            this.pendingInitialSeekPosition = null;
            Pair var28 = this.getPlaceholderFirstMediaPeriodPositionUs(this.playbackInfo.timeline);
            var26 = (MediaSource.MediaPeriodId)var28.first;
            var9 = (Long)var28.second;
            if (!var26.equals(this.playbackInfo.periodId)) {
               var21 = true;
               var7 = -9223372036854775807L;
               break label67;
            }

            var7 = -9223372036854775807L;
         }

         var21 = false;
      }

      this.queue.clear();
      this.shouldContinueLoading = false;
      Timeline var16 = this.playbackInfo.timeline;
      int var23 = this.playbackInfo.playbackState;
      if (!var4) {
         var12 = this.playbackInfo.playbackError;
      }

      TrackGroupArray var29;
      if (var21) {
         var29 = TrackGroupArray.EMPTY;
      } else {
         var29 = this.playbackInfo.trackGroups;
      }

      TrackSelectorResult var14;
      if (var21) {
         var14 = this.emptyTrackSelectorResult;
      } else {
         var14 = this.playbackInfo.trackSelectorResult;
      }

      Object var15;
      if (var21) {
         var15 = ImmutableList.of();
      } else {
         var15 = this.playbackInfo.staticMetadata;
      }

      this.playbackInfo = new PlaybackInfo(
         var16,
         var26,
         var7,
         var9,
         var23,
         var12,
         false,
         var29,
         var14,
         (List<Metadata>)var15,
         var26,
         this.playbackInfo.playWhenReady,
         this.playbackInfo.playbackSuppressionReason,
         this.playbackInfo.playbackParameters,
         var9,
         0L,
         var9,
         this.offloadSchedulingEnabled,
         false
      );
      if (var3) {
         this.mediaSourceList.release();
      }
   }

   private void resetPendingPauseAtEndOfPeriod() {
      MediaPeriodHolder var2 = this.queue.getPlayingPeriod();
      boolean var1;
      if (var2 != null && var2.info.isLastInTimelineWindow && this.pauseAtEndOfWindow) {
         var1 = true;
      } else {
         var1 = false;
      }

      this.pendingPauseAtEndOfPeriod = var1;
   }

   private void resetRendererPosition(long var1) throws ExoPlaybackException {
      MediaPeriodHolder var5 = this.queue.getPlayingPeriod();
      if (var5 == null) {
         var1 += 1000000000000L;
      } else {
         var1 = var5.toRendererTime(var1);
      }

      this.rendererPositionUs = var1;
      this.mediaClock.resetPosition(var1);

      for (Renderer var6 : this.renderers) {
         if (isRendererEnabled(var6)) {
            var6.resetPosition(this.rendererPositionUs);
         }
      }

      this.notifyTrackSelectionDiscontinuity();
   }

   private static void resolvePendingMessageEndOfStreamPosition(
      Timeline var0, ExoPlayerImplInternal.PendingMessageInfo var1, Timeline.Window var2, Timeline.Period var3
   ) {
      int var4 = var0.getWindow(var0.getPeriodByUid(var1.resolvedPeriodUid, var3).windowIndex, var2).lastPeriodIndex;
      Object var7 = var0.getPeriod(var4, var3, true).uid;
      long var5;
      if (var3.durationUs != -9223372036854775807L) {
         var5 = var3.durationUs - 1L;
      } else {
         var5 = Long.MAX_VALUE;
      }

      var1.setResolvedPosition(var4, var5, var7);
   }

   private static boolean resolvePendingMessagePosition(
      ExoPlayerImplInternal.PendingMessageInfo var0, Timeline var1, Timeline var2, int var3, boolean var4, Timeline.Window var5, Timeline.Period var6
   ) {
      if (var0.resolvedPeriodUid == null) {
         long var14;
         if (var0.message.getPositionMs() == Long.MIN_VALUE) {
            var14 = -9223372036854775807L;
         } else {
            var14 = Util.msToUs(var0.message.getPositionMs());
         }

         Pair var12 = resolveSeekPositionUs(
            var1, new ExoPlayerImplInternal.SeekPosition(var0.message.getTimeline(), var0.message.getMediaItemIndex(), var14), false, var3, var4, var5, var6
         );
         if (var12 == null) {
            return false;
         } else {
            var0.setResolvedPosition(var1.getIndexOfPeriod(var12.first), (Long)var12.second, var12.first);
            if (var0.message.getPositionMs() == Long.MIN_VALUE) {
               resolvePendingMessageEndOfStreamPosition(var1, var0, var5, var6);
            }

            return true;
         }
      } else {
         var3 = var1.getIndexOfPeriod(var0.resolvedPeriodUid);
         if (var3 == -1) {
            return false;
         } else if (var0.message.getPositionMs() == Long.MIN_VALUE) {
            resolvePendingMessageEndOfStreamPosition(var1, var0, var5, var6);
            return true;
         } else {
            var0.resolvedPeriodIndex = var3;
            var2.getPeriodByUid(var0.resolvedPeriodUid, var6);
            if (var6.isPlaceholder && var2.getWindow(var6.windowIndex, var5).firstPeriodIndex == var2.getIndexOfPeriod(var0.resolvedPeriodUid)) {
               long var7 = var0.resolvedPeriodTimeUs;
               long var9 = var6.getPositionInWindowUs();
               Pair var11 = var1.getPeriodPositionUs(var5, var6, var1.getPeriodByUid(var0.resolvedPeriodUid, var6).windowIndex, var7 + var9);
               var0.setResolvedPosition(var1.getIndexOfPeriod(var11.first), (Long)var11.second, var11.first);
            }

            return true;
         }
      }
   }

   private void resolvePendingMessagePositions(Timeline var1, Timeline var2) {
      if (!var1.isEmpty() || !var2.isEmpty()) {
         for (int var3 = this.pendingMessages.size() - 1; var3 >= 0; var3--) {
            if (!resolvePendingMessagePosition(this.pendingMessages.get(var3), var1, var2, this.repeatMode, this.shuffleModeEnabled, this.window, this.period)) {
               this.pendingMessages.get(var3).message.markAsProcessed(false);
               this.pendingMessages.remove(var3);
            }
         }

         Collections.sort(this.pendingMessages);
      }
   }

   private static ExoPlayerImplInternal.PositionUpdateForPlaylistChange resolvePositionForPlaylistChange(
      Timeline var0,
      PlaybackInfo var1,
      ExoPlayerImplInternal.SeekPosition var2,
      MediaPeriodQueue var3,
      int var4,
      boolean var5,
      Timeline.Window var6,
      Timeline.Period var7
   ) {
      if (var0.isEmpty()) {
         return new ExoPlayerImplInternal.PositionUpdateForPlaylistChange(
            PlaybackInfo.getDummyPeriodForEmptyTimeline(), 0L, -9223372036854775807L, false, true, false
         );
      } else {
         MediaSource.MediaPeriodId var20 = var1.periodId;
         Object var19 = var20.periodUid;
         boolean var12 = isUsingPlaceholderPeriod(var1, var7);
         long var13;
         if (!var1.periodId.isAd() && !var12) {
            var13 = var1.positionUs;
         } else {
            var13 = var1.requestedContentPositionUs;
         }

         boolean var8 = true;
         long var15;
         boolean var33;
         boolean var34;
         if (var2 != null) {
            Pair var21 = resolveSeekPositionUs(var0, var2, true, var4, var5, var6, var7);
            if (var21 == null) {
               var4 = var0.getFirstWindowIndex(var5);
               var15 = var13;
               var33 = false;
               var34 = false;
               var5 = true;
            } else {
               if (var2.windowPositionUs == -9223372036854775807L) {
                  var4 = var0.getPeriodByUid(var21.first, var7).windowIndex;
                  var15 = var13;
                  var33 = false;
               } else {
                  var19 = var21.first;
                  var15 = (Long)var21.second;
                  var33 = true;
                  var4 = -1;
               }

               if (var1.playbackState == 4) {
                  var34 = true;
               } else {
                  var34 = false;
               }

               var5 = false;
            }

            var33 = var5;
            var5 = var34;
            var34 = var33;
         } else {
            label111: {
               label110: {
                  if (var1.timeline.isEmpty()) {
                     var4 = var0.getFirstWindowIndex(var5);
                  } else {
                     if (var0.getIndexOfPeriod(var19) == -1) {
                        Object var24 = resolveSubsequentPeriod(var6, var7, var4, var5, var19, var1.timeline, var0);
                        if (var24 == null) {
                           var4 = var0.getFirstWindowIndex(var5);
                           var5 = true;
                        } else {
                           var4 = var0.getPeriodByUid(var24, var7).windowIndex;
                           var5 = false;
                        }

                        var33 = var5;
                        break label110;
                     }

                     if (var13 == -9223372036854775807L) {
                        var4 = var0.getPeriodByUid(var19, var7).windowIndex;
                     } else {
                        if (var12) {
                           Timeline var22 = var1.timeline;
                           var22.getPeriodByUid(var20.periodUid, var7);
                           if (var1.timeline.getWindow(var7.windowIndex, var6).firstPeriodIndex == var1.timeline.getIndexOfPeriod(var20.periodUid)) {
                              var15 = var7.getPositionInWindowUs();
                              Pair var23 = var0.getPeriodPositionUs(var6, var7, var0.getPeriodByUid(var19, var7).windowIndex, var13 + var15);
                              var19 = var23.first;
                              var15 = (Long)var23.second;
                           } else {
                              var15 = var13;
                           }

                           var4 = -1;
                           var5 = false;
                           var33 = false;
                           var34 = true;
                           break label111;
                        }

                        var4 = -1;
                     }
                  }

                  var33 = false;
               }

               var5 = false;
               var15 = var13;
               var34 = false;
            }
         }

         long var17;
         if (var4 != -1) {
            Pair var25 = var0.getPeriodPositionUs(var6, var7, var4, -9223372036854775807L);
            var19 = var25.first;
            var15 = (Long)var25.second;
            var17 = -9223372036854775807L;
         } else {
            var17 = var15;
         }

         MediaSource.MediaPeriodId var26 = var3.resolveMediaPeriodIdForAdsAfterPeriodPositionChange(var0, var19, var15);
         boolean var28;
         if (var26.nextAdGroupIndex == -1 || var20.nextAdGroupIndex != -1 && var26.nextAdGroupIndex >= var20.nextAdGroupIndex) {
            var28 = true;
         } else {
            var28 = false;
         }

         if (var20.periodUid.equals(var19) && !var20.isAd() && !var26.isAd() && var28) {
            var28 = var8;
         } else {
            var28 = false;
         }

         boolean var35 = isIgnorableServerSideAdInsertionPeriodChange(var12, var20, var13, var26, var0.getPeriodByUid(var19, var7), var17);
         if (var28 || var35) {
            var26 = var20;
         }

         var13 = var15;
         if (var26.isAd()) {
            if (var26.equals(var20)) {
               var13 = var1.positionUs;
            } else {
               var0.getPeriodByUid(var26.periodUid, var7);
               if (var26.adIndexInAdGroup == var7.getFirstAdIndexToPlay(var26.adGroupIndex)) {
                  var13 = var7.getAdResumePositionUs();
               } else {
                  var13 = 0L;
               }
            }
         }

         return new ExoPlayerImplInternal.PositionUpdateForPlaylistChange(var26, var13, var17, var5, var33, var34);
      }
   }

   private static Pair<Object, Long> resolveSeekPositionUs(
      Timeline var0, ExoPlayerImplInternal.SeekPosition var1, boolean var2, int var3, boolean var4, Timeline.Window var5, Timeline.Period var6
   ) {
      Timeline var7 = var1.timeline;
      if (var0.isEmpty()) {
         return null;
      } else {
         if (var7.isEmpty()) {
            var7 = var0;
         }

         Pair var9;
         try {
            var9 = var7.getPeriodPositionUs(var5, var6, var1.windowIndex, var1.windowPositionUs);
         } catch (IndexOutOfBoundsException var10) {
            return null;
         }

         if (var0.equals(var7)) {
            return var9;
         } else if (var0.getIndexOfPeriod(var9.first) != -1) {
            Pair var8 = var9;
            if (var7.getPeriodByUid(var9.first, var6).isPlaceholder) {
               var8 = var9;
               if (var7.getWindow(var6.windowIndex, var5).firstPeriodIndex == var7.getIndexOfPeriod(var9.first)) {
                  var8 = var0.getPeriodPositionUs(var5, var6, var0.getPeriodByUid(var9.first, var6).windowIndex, var1.windowPositionUs);
               }
            }

            return var8;
         } else {
            if (var2) {
               Object var11 = resolveSubsequentPeriod(var5, var6, var3, var4, var9.first, var7, var0);
               if (var11 != null) {
                  return var0.getPeriodPositionUs(var5, var6, var0.getPeriodByUid(var11, var6).windowIndex, -9223372036854775807L);
               }
            }

            return null;
         }
      }
   }

   static Object resolveSubsequentPeriod(Timeline.Window var0, Timeline.Period var1, int var2, boolean var3, Object var4, Timeline var5, Timeline var6) {
      int var8 = var5.getIndexOfPeriod(var4);
      int var10 = var5.getPeriodCount();
      int var9 = 0;

      int var7;
      for (var7 = -1; var9 < var10 && var7 == -1; var9++) {
         var8 = var5.getNextPeriodIndex(var8, var1, var0, var2, var3);
         if (var8 == -1) {
            break;
         }

         var7 = var6.getIndexOfPeriod(var5.getUidOfPeriod(var8));
      }

      Object var11;
      if (var7 == -1) {
         var11 = null;
      } else {
         var11 = var6.getUidOfPeriod(var7);
      }

      return var11;
   }

   private void scheduleNextWork(long var1, long var3) {
      this.handler.removeMessages(2);
      this.handler.sendEmptyMessageAtTime(2, var1 + var3);
   }

   private void seekToCurrentPosition(boolean var1) throws ExoPlaybackException {
      MediaSource.MediaPeriodId var4 = this.queue.getPlayingPeriod().info.id;
      long var2 = this.seekToPeriodPosition(var4, this.playbackInfo.positionUs, true, false);
      if (var2 != this.playbackInfo.positionUs) {
         this.playbackInfo = this.handlePositionDiscontinuity(
            var4, var2, this.playbackInfo.requestedContentPositionUs, this.playbackInfo.discontinuityStartPositionUs, var1, 5
         );
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void seekToInternal(ExoPlayerImplInternal.SeekPosition var1) throws ExoPlaybackException {
      boolean var2;
      long var7;
      boolean var11;
      Pair var14;
      long var174;
      MediaSource.MediaPeriodId var179;
      label1228: {
         ExoPlayerImplInternal.PlaybackInfoUpdate var13 = this.playbackInfoUpdate;
         var2 = true;
         var13.incrementPendingOperationAcks(1);
         var14 = resolveSeekPositionUs(this.playbackInfo.timeline, var1, true, this.repeatMode, this.shuffleModeEnabled, this.window, this.period);
         long var5;
         if (var14 == null) {
            Pair var15 = this.getPlaceholderFirstMediaPeriodPositionUs(this.playbackInfo.timeline);
            var179 = (MediaSource.MediaPeriodId)var15.first;
            var5 = (Long)var15.second;
            var11 = this.playbackInfo.timeline.isEmpty() ^ true;
            var174 = -9223372036854775807L;
         } else {
            var179 = (MediaSource.MediaPeriodId)var14.first;
            var5 = (Long)var14.second;
            if (var1.windowPositionUs == -9223372036854775807L) {
               var174 = -9223372036854775807L;
            } else {
               var174 = var5;
            }

            var179 = this.queue.resolveMediaPeriodIdForAdsAfterPeriodPositionChange(this.playbackInfo.timeline, var179, var5);
            if (var179.isAd()) {
               this.playbackInfo.timeline.getPeriodByUid(var179.periodUid, this.period);
               if (this.period.getFirstAdIndexToPlay(var179.adGroupIndex) == var179.adIndexInAdGroup) {
                  var5 = this.period.getAdResumePositionUs();
               } else {
                  var5 = 0L;
               }

               var7 = var174;
               var11 = true;
               var174 = var5;
               break label1228;
            }

            if (var1.windowPositionUs == -9223372036854775807L) {
               var11 = true;
            } else {
               var11 = false;
            }
         }

         var7 = var174;
         var174 = var5;
      }

      long var178;
      label1221: {
         label1232: {
            Throwable var10000;
            label1219: {
               try {
                  if (this.playbackInfo.timeline.isEmpty()) {
                     this.pendingInitialSeekPosition = var1;
                     break label1232;
                  }
               } catch (Throwable var171) {
                  var10000 = var171;
                  boolean var10001 = false;
                  break label1219;
               }

               label1216:
               if (var14 == null) {
                  try {
                     if (this.playbackInfo.playbackState != 1) {
                        this.setState(4);
                     }
                  } catch (Throwable var170) {
                     var10000 = var170;
                     boolean var181 = false;
                     break label1216;
                  }

                  label1209:
                  try {
                     this.resetInternal(false, true, false, true);
                     break label1232;
                  } catch (Throwable var169) {
                     var10000 = var169;
                     boolean var182 = false;
                     break label1209;
                  }
               } else {
                  label1233: {
                     label1234: {
                        long var9;
                        label1203: {
                           label1235: {
                              try {
                                 if (!var179.equals(this.playbackInfo.periodId)) {
                                    break label1235;
                                 }

                                 var172 = this.queue.getPlayingPeriod();
                              } catch (Throwable var168) {
                                 var10000 = var168;
                                 boolean var183 = false;
                                 break label1233;
                              }

                              label1196: {
                                 label1195:
                                 if (var172 != null) {
                                    try {
                                       if (!var172.prepared) {
                                          break label1195;
                                       }
                                    } catch (Throwable var167) {
                                       var10000 = var167;
                                       boolean var184 = false;
                                       break label1233;
                                    }

                                    if (var174 != 0L) {
                                       try {
                                          var178 = var172.mediaPeriod.getAdjustedSeekPositionUs(var174, this.seekParameters);
                                          break label1196;
                                       } catch (Throwable var164) {
                                          var10000 = var164;
                                          boolean var185 = false;
                                          break label1233;
                                       }
                                    }
                                 }

                                 var178 = var174;
                              }

                              var9 = var178;

                              try {
                                 if (Util.usToMs(var178) != Util.usToMs(this.playbackInfo.positionUs)) {
                                    break label1203;
                                 }

                                 if (this.playbackInfo.playbackState == 2) {
                                    break label1234;
                                 }
                              } catch (Throwable var166) {
                                 var10000 = var166;
                                 boolean var186 = false;
                                 break label1233;
                              }

                              var9 = var178;

                              try {
                                 if (this.playbackInfo.playbackState == 3) {
                                    break label1234;
                                 }
                                 break label1203;
                              } catch (Throwable var165) {
                                 var10000 = var165;
                                 boolean var187 = false;
                                 break label1233;
                              }
                           }

                           var9 = var174;
                        }

                        boolean var12;
                        label1173: {
                           label1172: {
                              try {
                                 if (this.playbackInfo.playbackState == 4) {
                                    break label1172;
                                 }
                              } catch (Throwable var163) {
                                 var10000 = var163;
                                 boolean var189 = false;
                                 break label1233;
                              }

                              var12 = false;
                              break label1173;
                           }

                           var12 = true;
                        }

                        try {
                           var178 = this.seekToPeriodPosition(var179, var9, var12);
                        } catch (Throwable var162) {
                           var10000 = var162;
                           boolean var190 = false;
                           break label1233;
                        }

                        if (var174 == var178) {
                           var2 = false;
                        }

                        var11 |= var2;

                        try {
                           this.updatePlaybackSpeedSettingsForNewPeriod(
                              this.playbackInfo.timeline, var179, this.playbackInfo.timeline, this.playbackInfo.periodId, var7
                           );
                           break label1221;
                        } finally {
                           ;
                        }
                     }

                     try {
                        var178 = this.playbackInfo.positionUs;
                     } catch (Throwable var161) {
                        var10000 = var161;
                        boolean var188 = false;
                        break label1233;
                     }

                     this.playbackInfo = this.handlePositionDiscontinuity(var179, var178, var7, var178, var11, 2);
                     return;
                  }
               }
            }

            Throwable var173 = var10000;
            this.playbackInfo = this.handlePositionDiscontinuity(var179, var174, var7, var174, var11, 2);
            throw var173;
         }

         var178 = var174;
      }

      this.playbackInfo = this.handlePositionDiscontinuity(var179, var178, var7, var178, var11, 2);
   }

   private long seekToPeriodPosition(MediaSource.MediaPeriodId var1, long var2, boolean var4) throws ExoPlaybackException {
      boolean var5;
      if (this.queue.getPlayingPeriod() != this.queue.getReadingPeriod()) {
         var5 = true;
      } else {
         var5 = false;
      }

      return this.seekToPeriodPosition(var1, var2, var5, var4);
   }

   private long seekToPeriodPosition(MediaSource.MediaPeriodId var1, long var2, boolean var4, boolean var5) throws ExoPlaybackException {
      this.stopRenderers();
      this.isRebuffering = false;
      if (var5 || this.playbackInfo.playbackState == 3) {
         this.setState(2);
      }

      MediaPeriodHolder var11 = this.queue.getPlayingPeriod();
      MediaPeriodHolder var10 = var11;

      while (var10 != null && !var1.equals(var10.info.id)) {
         var10 = var10.getNext();
      }

      if (var4 || var11 != var10 || var10 != null && var10.toRendererTime(var2) < 0L) {
         Renderer[] var12 = this.renderers;
         int var7 = var12.length;

         for (int var6 = 0; var6 < var7; var6++) {
            this.disableRenderer(var12[var6]);
         }

         if (var10 != null) {
            while (this.queue.getPlayingPeriod() != var10) {
               this.queue.advancePlayingPeriod();
            }

            this.queue.removeAfter(var10);
            var10.setRendererOffset(1000000000000L);
            this.enableRenderers();
         }
      }

      if (var10 != null) {
         this.queue.removeAfter(var10);
         long var8;
         if (!var10.prepared) {
            var10.info = var10.info.copyWithStartPositionUs(var2);
            var8 = var2;
         } else {
            var8 = var2;
            if (var10.hasEnabledTracks) {
               var8 = var10.mediaPeriod.seekToUs(var2);
               var10.mediaPeriod.discardBuffer(var8 - this.backBufferDurationUs, this.retainBackBufferFromKeyframe);
            }
         }

         this.resetRendererPosition(var8);
         this.maybeContinueLoading();
         var2 = var8;
      } else {
         this.queue.clear();
         this.resetRendererPosition(var2);
      }

      this.handleLoadingMediaPeriodChanged(false);
      this.handler.sendEmptyMessage(2);
      return var2;
   }

   private void sendMessageInternal(PlayerMessage var1) throws ExoPlaybackException {
      if (var1.getPositionMs() == -9223372036854775807L) {
         this.sendMessageToTarget(var1);
      } else if (this.playbackInfo.timeline.isEmpty()) {
         this.pendingMessages.add(new ExoPlayerImplInternal.PendingMessageInfo(var1));
      } else {
         ExoPlayerImplInternal.PendingMessageInfo var2 = new ExoPlayerImplInternal.PendingMessageInfo(var1);
         if (resolvePendingMessagePosition(
            var2, this.playbackInfo.timeline, this.playbackInfo.timeline, this.repeatMode, this.shuffleModeEnabled, this.window, this.period
         )) {
            this.pendingMessages.add(var2);
            Collections.sort(this.pendingMessages);
         } else {
            var1.markAsProcessed(false);
         }
      }
   }

   private void sendMessageToTarget(PlayerMessage var1) throws ExoPlaybackException {
      if (var1.getLooper() == this.playbackLooper) {
         this.deliverMessage(var1);
         if (this.playbackInfo.playbackState == 3 || this.playbackInfo.playbackState == 2) {
            this.handler.sendEmptyMessage(2);
         }
      } else {
         this.handler.obtainMessage(15, var1).sendToTarget();
      }
   }

   private void sendMessageToTargetThread(PlayerMessage var1) {
      Looper var2 = var1.getLooper();
      if (!var2.getThread().isAlive()) {
         Log.w("TAG", "Trying to send message on a dead thread.");
         var1.markAsProcessed(false);
      } else {
         this.clock.createHandler(var2, null).post(new ExoPlayerImplInternal$$ExternalSyntheticLambda2(this, var1));
      }
   }

   private void setAllRendererStreamsFinal(long var1) {
      for (Renderer var6 : this.renderers) {
         if (var6.getStream() != null) {
            this.setCurrentStreamFinal(var6, var1);
         }
      }
   }

   private void setCurrentStreamFinal(Renderer var1, long var2) {
      var1.setCurrentStreamFinal();
      if (var1 instanceof TextRenderer) {
         ((TextRenderer)var1).setFinalStreamEndPositionUs(var2);
      }
   }

   private void setForegroundModeInternal(boolean param1, AtomicBoolean param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield com/google/android/exoplayer2/ExoPlayerImplInternal.foregroundMode Z
      // 04: iload 1
      // 05: if_icmpeq 4d
      // 08: aload 0
      // 09: iload 1
      // 0a: putfield com/google/android/exoplayer2/ExoPlayerImplInternal.foregroundMode Z
      // 0d: iload 1
      // 0e: ifne 4d
      // 11: aload 0
      // 12: getfield com/google/android/exoplayer2/ExoPlayerImplInternal.renderers [Lcom/google/android/exoplayer2/Renderer;
      // 15: astore 5
      // 17: aload 5
      // 19: arraylength
      // 1a: istore 4
      // 1c: bipush 0
      // 1d: istore 3
      // 1e: iload 3
      // 1f: iload 4
      // 21: if_icmpge 4d
      // 24: aload 5
      // 26: iload 3
      // 27: aaload
      // 28: astore 6
      // 2a: aload 6
      // 2c: invokestatic com/google/android/exoplayer2/ExoPlayerImplInternal.isRendererEnabled (Lcom/google/android/exoplayer2/Renderer;)Z
      // 2f: ifne 47
      // 32: aload 0
      // 33: getfield com/google/android/exoplayer2/ExoPlayerImplInternal.renderersToReset Ljava/util/Set;
      // 36: aload 6
      // 38: invokeinterface java/util/Set.remove (Ljava/lang/Object;)Z 2
      // 3d: ifeq 47
      // 40: aload 6
      // 42: invokeinterface com/google/android/exoplayer2/Renderer.reset ()V 1
      // 47: iinc 3 1
      // 4a: goto 1e
      // 4d: aload 2
      // 4e: ifnull 66
      // 51: aload 0
      // 52: monitorenter
      // 53: aload 2
      // 54: bipush 1
      // 55: invokevirtual java/util/concurrent/atomic/AtomicBoolean.set (Z)V
      // 58: aload 0
      // 59: invokevirtual java/lang/Object.notifyAll ()V
      // 5c: aload 0
      // 5d: monitorexit
      // 5e: goto 66
      // 61: astore 2
      // 62: aload 0
      // 63: monitorexit
      // 64: aload 2
      // 65: athrow
      // 66: return
   }

   private void setMediaItemsInternal(ExoPlayerImplInternal.MediaSourceListUpdateMessage var1) throws ExoPlaybackException {
      this.playbackInfoUpdate.incrementPendingOperationAcks(1);
      if (var1.windowIndex != -1) {
         this.pendingInitialSeekPosition = new ExoPlayerImplInternal.SeekPosition(
            new PlaylistTimeline(var1.mediaSourceHolders, var1.shuffleOrder), var1.windowIndex, var1.positionUs
         );
      }

      this.handleMediaSourceListInfoRefreshed(this.mediaSourceList.setMediaSources(var1.mediaSourceHolders, var1.shuffleOrder), false);
   }

   private void setOffloadSchedulingEnabledInternal(boolean var1) {
      if (var1 != this.offloadSchedulingEnabled) {
         this.offloadSchedulingEnabled = var1;
         int var2 = this.playbackInfo.playbackState;
         if (!var1 && var2 != 4 && var2 != 1) {
            this.handler.sendEmptyMessage(2);
         } else {
            this.playbackInfo = this.playbackInfo.copyWithOffloadSchedulingEnabled(var1);
         }
      }
   }

   private void setPauseAtEndOfWindowInternal(boolean var1) throws ExoPlaybackException {
      this.pauseAtEndOfWindow = var1;
      this.resetPendingPauseAtEndOfPeriod();
      if (this.pendingPauseAtEndOfPeriod && this.queue.getReadingPeriod() != this.queue.getPlayingPeriod()) {
         this.seekToCurrentPosition(true);
         this.handleLoadingMediaPeriodChanged(false);
      }
   }

   private void setPlayWhenReadyInternal(boolean var1, int var2, boolean var3, int var4) throws ExoPlaybackException {
      this.playbackInfoUpdate.incrementPendingOperationAcks(var3);
      this.playbackInfoUpdate.setPlayWhenReadyChangeReason(var4);
      this.playbackInfo = this.playbackInfo.copyWithPlayWhenReady(var1, var2);
      this.isRebuffering = false;
      this.notifyTrackSelectionPlayWhenReadyChanged(var1);
      if (!this.shouldPlayWhenReady()) {
         this.stopRenderers();
         this.updatePlaybackPositions();
      } else if (this.playbackInfo.playbackState == 3) {
         this.startRenderers();
         this.handler.sendEmptyMessage(2);
      } else if (this.playbackInfo.playbackState == 2) {
         this.handler.sendEmptyMessage(2);
      }
   }

   private void setPlaybackParametersInternal(PlaybackParameters var1) throws ExoPlaybackException {
      this.mediaClock.setPlaybackParameters(var1);
      this.handlePlaybackParameters(this.mediaClock.getPlaybackParameters(), true);
   }

   private void setRepeatModeInternal(int var1) throws ExoPlaybackException {
      this.repeatMode = var1;
      if (!this.queue.updateRepeatMode(this.playbackInfo.timeline, var1)) {
         this.seekToCurrentPosition(true);
      }

      this.handleLoadingMediaPeriodChanged(false);
   }

   private void setSeekParametersInternal(SeekParameters var1) {
      this.seekParameters = var1;
   }

   private void setShuffleModeEnabledInternal(boolean var1) throws ExoPlaybackException {
      this.shuffleModeEnabled = var1;
      if (!this.queue.updateShuffleModeEnabled(this.playbackInfo.timeline, var1)) {
         this.seekToCurrentPosition(true);
      }

      this.handleLoadingMediaPeriodChanged(false);
   }

   private void setShuffleOrderInternal(ShuffleOrder var1) throws ExoPlaybackException {
      this.playbackInfoUpdate.incrementPendingOperationAcks(1);
      this.handleMediaSourceListInfoRefreshed(this.mediaSourceList.setShuffleOrder(var1), false);
   }

   private void setState(int var1) {
      if (this.playbackInfo.playbackState != var1) {
         if (var1 != 2) {
            this.playbackMaybeBecameStuckAtMs = -9223372036854775807L;
         }

         this.playbackInfo = this.playbackInfo.copyWithPlaybackState(var1);
      }
   }

   private boolean shouldAdvancePlayingPeriod() {
      boolean var1 = this.shouldPlayWhenReady();
      boolean var2 = false;
      if (!var1) {
         return false;
      } else if (this.pendingPauseAtEndOfPeriod) {
         return false;
      } else {
         MediaPeriodHolder var3 = this.queue.getPlayingPeriod();
         if (var3 == null) {
            return false;
         } else {
            var3 = var3.getNext();
            var1 = var2;
            if (var3 != null) {
               var1 = var2;
               if (this.rendererPositionUs >= var3.getStartPositionRendererTime()) {
                  var1 = var2;
                  if (var3.allRenderersInCorrectState) {
                     var1 = true;
                  }
               }
            }

            return var1;
         }
      }
   }

   private boolean shouldContinueLoading() {
      if (!this.isLoadingPossible()) {
         return false;
      } else {
         MediaPeriodHolder var5 = this.queue.getLoadingPeriod();
         long var3 = this.getTotalBufferedDurationUs(var5.getNextLoadPositionUs());
         long var1;
         if (var5 == this.queue.getPlayingPeriod()) {
            var1 = var5.toPeriodTime(this.rendererPositionUs);
         } else {
            var1 = var5.toPeriodTime(this.rendererPositionUs) - var5.info.startPositionUs;
         }

         return this.loadControl.shouldContinueLoading(var1, var3, this.mediaClock.getPlaybackParameters().speed);
      }
   }

   private boolean shouldPlayWhenReady() {
      boolean var1;
      if (this.playbackInfo.playWhenReady && this.playbackInfo.playbackSuppressionReason == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private boolean shouldTransitionToReadyState(boolean var1) {
      if (this.enabledRendererCount == 0) {
         return this.isTimelineReady();
      } else {
         boolean var6 = false;
         if (!var1) {
            return false;
         } else if (!this.playbackInfo.isLoading) {
            return true;
         } else {
            long var4;
            if (this.shouldUseLivePlaybackSpeedControl(this.playbackInfo.timeline, this.queue.getPlayingPeriod().info.id)) {
               var4 = this.livePlaybackSpeedControl.getTargetLiveOffsetUs();
            } else {
               var4 = -9223372036854775807L;
            }

            MediaPeriodHolder var7 = this.queue.getLoadingPeriod();
            boolean var2;
            if (var7.isFullyBuffered() && var7.info.isFinal) {
               var2 = true;
            } else {
               var2 = false;
            }

            boolean var3;
            if (var7.info.id.isAd() && !var7.prepared) {
               var3 = true;
            } else {
               var3 = false;
            }

            return !var2
                  && !var3
                  && !this.loadControl
                     .shouldStartPlayback(this.getTotalBufferedDurationUs(), this.mediaClock.getPlaybackParameters().speed, this.isRebuffering, var4)
               ? var6
               : true;
         }
      }
   }

   private boolean shouldUseLivePlaybackSpeedControl(Timeline var1, MediaSource.MediaPeriodId var2) {
      boolean var5 = var2.isAd();
      boolean var4 = false;
      boolean var3 = var4;
      if (!var5) {
         if (var1.isEmpty()) {
            var3 = var4;
         } else {
            var1.getWindow(var1.getPeriodByUid(var2.periodUid, this.period).windowIndex, this.window);
            var3 = var4;
            if (this.window.isLive()) {
               var3 = var4;
               if (this.window.isDynamic) {
                  var3 = var4;
                  if (this.window.windowStartTimeMs != -9223372036854775807L) {
                     var3 = true;
                  }
               }
            }
         }
      }

      return var3;
   }

   private void startRenderers() throws ExoPlaybackException {
      int var1 = 0;
      this.isRebuffering = false;
      this.mediaClock.start();
      Renderer[] var3 = this.renderers;

      for (int var2 = var3.length; var1 < var2; var1++) {
         Renderer var4 = var3[var1];
         if (isRendererEnabled(var4)) {
            var4.start();
         }
      }
   }

   private void stopInternal(boolean var1, boolean var2) {
      if (!var1 && this.foregroundMode) {
         var1 = false;
      } else {
         var1 = true;
      }

      this.resetInternal(var1, false, true, false);
      this.playbackInfoUpdate.incrementPendingOperationAcks(var2);
      this.loadControl.onStopped();
      this.setState(1);
   }

   private void stopRenderers() throws ExoPlaybackException {
      this.mediaClock.stop();

      for (Renderer var3 : this.renderers) {
         if (isRendererEnabled(var3)) {
            this.ensureStopped(var3);
         }
      }
   }

   private void updateIsLoading() {
      MediaPeriodHolder var2 = this.queue.getLoadingPeriod();
      boolean var1;
      if (this.shouldContinueLoading || var2 != null && var2.mediaPeriod.isLoading()) {
         var1 = true;
      } else {
         var1 = false;
      }

      if (var1 != this.playbackInfo.isLoading) {
         this.playbackInfo = this.playbackInfo.copyWithIsLoading(var1);
      }
   }

   private void updateLoadControlTrackSelection(TrackGroupArray var1, TrackSelectorResult var2) {
      this.loadControl.onTracksSelected(this.renderers, var1, var2.selections);
   }

   private void updatePeriods() throws ExoPlaybackException, IOException {
      if (!this.playbackInfo.timeline.isEmpty() && this.mediaSourceList.isPrepared()) {
         this.maybeUpdateLoadingPeriod();
         this.maybeUpdateReadingPeriod();
         this.maybeUpdateReadingRenderers();
         this.maybeUpdatePlayingPeriod();
      }
   }

   private void updatePlaybackPositions() throws ExoPlaybackException {
      MediaPeriodHolder var6 = this.queue.getPlayingPeriod();
      if (var6 != null) {
         long var2;
         if (var6.prepared) {
            var2 = var6.mediaPeriod.readDiscontinuity();
         } else {
            var2 = -9223372036854775807L;
         }

         if (var2 != -9223372036854775807L) {
            this.resetRendererPosition(var2);
            if (var2 != this.playbackInfo.positionUs) {
               this.playbackInfo = this.handlePositionDiscontinuity(
                  this.playbackInfo.periodId, var2, this.playbackInfo.requestedContentPositionUs, var2, true, 5
               );
            }
         } else {
            DefaultMediaClock var5 = this.mediaClock;
            boolean var4;
            if (var6 != this.queue.getReadingPeriod()) {
               var4 = true;
            } else {
               var4 = false;
            }

            var2 = var5.syncAndGetPositionUs(var4);
            this.rendererPositionUs = var2;
            var2 = var6.toPeriodTime(var2);
            this.maybeTriggerPendingMessages(this.playbackInfo.positionUs, var2);
            this.playbackInfo.positionUs = var2;
         }

         MediaPeriodHolder var9 = this.queue.getLoadingPeriod();
         this.playbackInfo.bufferedPositionUs = var9.getBufferedPositionUs();
         this.playbackInfo.totalBufferedDurationUs = this.getTotalBufferedDurationUs();
         if (this.playbackInfo.playWhenReady
            && this.playbackInfo.playbackState == 3
            && this.shouldUseLivePlaybackSpeedControl(this.playbackInfo.timeline, this.playbackInfo.periodId)
            && this.playbackInfo.playbackParameters.speed == 1.0F) {
            float var1 = this.livePlaybackSpeedControl.getAdjustedPlaybackSpeed(this.getCurrentLiveOffsetUs(), this.getTotalBufferedDurationUs());
            if (this.mediaClock.getPlaybackParameters().speed != var1) {
               this.mediaClock.setPlaybackParameters(this.playbackInfo.playbackParameters.withSpeed(var1));
               this.handlePlaybackParameters(this.playbackInfo.playbackParameters, this.mediaClock.getPlaybackParameters().speed, false, false);
            }
         }
      }
   }

   private void updatePlaybackSpeedSettingsForNewPeriod(Timeline var1, MediaSource.MediaPeriodId var2, Timeline var3, MediaSource.MediaPeriodId var4, long var5) {
      if (!this.shouldUseLivePlaybackSpeedControl(var1, var2)) {
         PlaybackParameters var8;
         if (var2.isAd()) {
            var8 = PlaybackParameters.DEFAULT;
         } else {
            var8 = this.playbackInfo.playbackParameters;
         }

         if (!this.mediaClock.getPlaybackParameters().equals(var8)) {
            this.mediaClock.setPlaybackParameters(var8);
         }
      } else {
         var1.getWindow(var1.getPeriodByUid(var2.periodUid, this.period).windowIndex, this.window);
         this.livePlaybackSpeedControl.setLiveConfiguration((MediaItem.LiveConfiguration)Util.castNonNull(this.window.liveConfiguration));
         if (var5 != -9223372036854775807L) {
            this.livePlaybackSpeedControl.setTargetLiveOffsetOverrideUs(this.getLiveOffsetUs(var1, var2.periodUid, var5));
         } else {
            Object var9 = this.window.uid;
            Object var7 = null;
            if (!var3.isEmpty()) {
               var7 = var3.getWindow(var3.getPeriodByUid(var4.periodUid, this.period).windowIndex, this.window).uid;
            }

            if (!Util.areEqual(var7, var9)) {
               this.livePlaybackSpeedControl.setTargetLiveOffsetOverrideUs(-9223372036854775807L);
            }
         }
      }
   }

   private void updateTrackSelectionPlaybackSpeed(float var1) {
      for (MediaPeriodHolder var4 = this.queue.getPlayingPeriod(); var4 != null; var4 = var4.getNext()) {
         for (ExoTrackSelection var6 : var4.getTrackSelectorResult().selections) {
            if (var6 != null) {
               var6.onPlaybackSpeed(var1);
            }
         }
      }
   }

   private void waitUninterruptibly(Supplier<Boolean> param1, long param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: monitorenter
      // 02: aload 0
      // 03: getfield com/google/android/exoplayer2/ExoPlayerImplInternal.clock Lcom/google/android/exoplayer2/util/Clock;
      // 06: invokeinterface com/google/android/exoplayer2/util/Clock.elapsedRealtime ()J 1
      // 0b: lstore 7
      // 0d: bipush 0
      // 0e: istore 4
      // 10: lload 2
      // 11: lstore 5
      // 13: aload 1
      // 14: invokeinterface com/google/common/base/Supplier.get ()Ljava/lang/Object; 1
      // 19: checkcast java/lang/Boolean
      // 1c: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 1f: istore 9
      // 21: iload 9
      // 23: ifne 57
      // 26: lload 5
      // 28: lconst_0
      // 29: lcmp
      // 2a: ifle 57
      // 2d: aload 0
      // 2e: getfield com/google/android/exoplayer2/ExoPlayerImplInternal.clock Lcom/google/android/exoplayer2/util/Clock;
      // 31: invokeinterface com/google/android/exoplayer2/util/Clock.onThreadBlocked ()V 1
      // 36: aload 0
      // 37: lload 5
      // 39: invokevirtual java/lang/Object.wait (J)V
      // 3c: goto 44
      // 3f: astore 10
      // 41: bipush 1
      // 42: istore 4
      // 44: lload 7
      // 46: lload 2
      // 47: ladd
      // 48: aload 0
      // 49: getfield com/google/android/exoplayer2/ExoPlayerImplInternal.clock Lcom/google/android/exoplayer2/util/Clock;
      // 4c: invokeinterface com/google/android/exoplayer2/util/Clock.elapsedRealtime ()J 1
      // 51: lsub
      // 52: lstore 5
      // 54: goto 13
      // 57: iload 4
      // 59: ifeq 62
      // 5c: invokestatic java/lang/Thread.currentThread ()Ljava/lang/Thread;
      // 5f: invokevirtual java/lang/Thread.interrupt ()V
      // 62: aload 0
      // 63: monitorexit
      // 64: return
      // 65: astore 1
      // 66: aload 0
      // 67: monitorexit
      // 68: aload 1
      // 69: athrow
   }

   public void addMediaSources(int var1, List<MediaSourceList.MediaSourceHolder> var2, ShuffleOrder var3) {
      this.handler.obtainMessage(18, var1, 0, new ExoPlayerImplInternal.MediaSourceListUpdateMessage(var2, var3, -1, -9223372036854775807L)).sendToTarget();
   }

   public void experimentalSetForegroundModeTimeoutMs(long var1) {
      this.setForegroundModeTimeoutMs = var1;
   }

   public void experimentalSetOffloadSchedulingEnabled(boolean var1) {
      this.handler.obtainMessage(24, var1, 0).sendToTarget();
   }

   public Looper getPlaybackLooper() {
      return this.playbackLooper;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public boolean handleMessage(Message var1) {
      short var2 = 1000;

      label756: {
         DrmSession.DrmSessionException var249;
         label755: {
            label754: {
               label753: {
                  label760: {
                     label761: {
                        label768: {
                           label749: {
                              label763: {
                                 label764: {
                                    label746: {
                                       label745: {
                                          label744: {
                                             label743: {
                                                label742: {
                                                   label741: {
                                                      label740: {
                                                         label739: {
                                                            label738: {
                                                               label765: {
                                                                  label766: {
                                                                     label735: {
                                                                        label734: {
                                                                           label733: {
                                                                              label732: {
                                                                                 label731: {
                                                                                    label730: {
                                                                                       label729: {
                                                                                          label728: {
                                                                                             label727: {
                                                                                                label726: {
                                                                                                   label767: {
                                                                                                      label724: {
                                                                                                         try {
                                                                                                            switch (var1.what) {
                                                                                                               case 0:
                                                                                                                  break;
                                                                                                               case 1:
                                                                                                                  break label724;
                                                                                                               case 2:
                                                                                                                  break label767;
                                                                                                               case 3:
                                                                                                                  break label726;
                                                                                                               case 4:
                                                                                                                  break label727;
                                                                                                               case 5:
                                                                                                                  break label728;
                                                                                                               case 6:
                                                                                                                  break label729;
                                                                                                               case 7:
                                                                                                                  break label730;
                                                                                                               case 8:
                                                                                                                  break label731;
                                                                                                               case 9:
                                                                                                                  break label732;
                                                                                                               case 10:
                                                                                                                  break label733;
                                                                                                               case 11:
                                                                                                                  break label734;
                                                                                                               case 12:
                                                                                                                  break label735;
                                                                                                               case 13:
                                                                                                                  break label766;
                                                                                                               case 14:
                                                                                                                  break label765;
                                                                                                               case 15:
                                                                                                                  break label738;
                                                                                                               case 16:
                                                                                                                  break label739;
                                                                                                               case 17:
                                                                                                                  break label740;
                                                                                                               case 18:
                                                                                                                  break label741;
                                                                                                               case 19:
                                                                                                                  break label742;
                                                                                                               case 20:
                                                                                                                  break label743;
                                                                                                               case 21:
                                                                                                                  break label744;
                                                                                                               case 22:
                                                                                                                  break label745;
                                                                                                               case 23:
                                                                                                                  break label746;
                                                                                                               case 24:
                                                                                                                  break label764;
                                                                                                               case 25:
                                                                                                                  break label763;
                                                                                                               default:
                                                                                                                  return false;
                                                                                                            }
                                                                                                         } catch (ExoPlaybackException var223) {
                                                                                                            var250 = var223;
                                                                                                            boolean var256 = false;
                                                                                                            break label768;
                                                                                                         } catch (DrmSession.DrmSessionException var224) {
                                                                                                            var249 = var224;
                                                                                                            boolean var255 = false;
                                                                                                            break label755;
                                                                                                         } catch (ParserException var225) {
                                                                                                            var248 = var225;
                                                                                                            boolean var254 = false;
                                                                                                            break label761;
                                                                                                         } catch (DataSourceException var226) {
                                                                                                            var247 = var226;
                                                                                                            boolean var253 = false;
                                                                                                            break label754;
                                                                                                         } catch (BehindLiveWindowException var227) {
                                                                                                            var246 = var227;
                                                                                                            boolean var252 = false;
                                                                                                            break label753;
                                                                                                         } catch (IOException var228) {
                                                                                                            var249 = var228;
                                                                                                            boolean var251 = false;
                                                                                                            break label760;
                                                                                                         } catch (RuntimeException var229) {
                                                                                                            var10000 = var229;
                                                                                                            boolean var10001 = false;
                                                                                                            break label749;
                                                                                                         }

                                                                                                         try {
                                                                                                            this.prepareInternal();
                                                                                                            break label756;
                                                                                                         } catch (ExoPlaybackException var216) {
                                                                                                            var250 = var216;
                                                                                                            boolean var473 = false;
                                                                                                            break label768;
                                                                                                         } catch (DrmSession.DrmSessionException var217) {
                                                                                                            var249 = var217;
                                                                                                            boolean var472 = false;
                                                                                                            break label755;
                                                                                                         } catch (ParserException var218) {
                                                                                                            var248 = var218;
                                                                                                            boolean var471 = false;
                                                                                                            break label761;
                                                                                                         } catch (DataSourceException var219) {
                                                                                                            var247 = var219;
                                                                                                            boolean var470 = false;
                                                                                                            break label754;
                                                                                                         } catch (BehindLiveWindowException var220) {
                                                                                                            var246 = var220;
                                                                                                            boolean var469 = false;
                                                                                                            break label753;
                                                                                                         } catch (IOException var221) {
                                                                                                            var249 = var221;
                                                                                                            boolean var468 = false;
                                                                                                            break label760;
                                                                                                         } catch (RuntimeException var222) {
                                                                                                            var10000 = var222;
                                                                                                            boolean var467 = false;
                                                                                                            break label749;
                                                                                                         }
                                                                                                      }

                                                                                                      boolean var241;
                                                                                                      label665: {
                                                                                                         label664: {
                                                                                                            try {
                                                                                                               if (var1.arg1 != 0) {
                                                                                                                  break label664;
                                                                                                               }
                                                                                                            } catch (ExoPlaybackException var209) {
                                                                                                               var250 = var209;
                                                                                                               boolean var459 = false;
                                                                                                               break label768;
                                                                                                            } catch (DrmSession.DrmSessionException var210) {
                                                                                                               var249 = var210;
                                                                                                               boolean var458 = false;
                                                                                                               break label755;
                                                                                                            } catch (ParserException var211) {
                                                                                                               var248 = var211;
                                                                                                               boolean var457 = false;
                                                                                                               break label761;
                                                                                                            } catch (DataSourceException var212) {
                                                                                                               var247 = var212;
                                                                                                               boolean var456 = false;
                                                                                                               break label754;
                                                                                                            } catch (BehindLiveWindowException var213) {
                                                                                                               var246 = var213;
                                                                                                               boolean var455 = false;
                                                                                                               break label753;
                                                                                                            } catch (IOException var214) {
                                                                                                               var249 = var214;
                                                                                                               boolean var454 = false;
                                                                                                               break label760;
                                                                                                            } catch (RuntimeException var215) {
                                                                                                               var10000 = var215;
                                                                                                               boolean var453 = false;
                                                                                                               break label749;
                                                                                                            }

                                                                                                            var241 = false;
                                                                                                            break label665;
                                                                                                         }

                                                                                                         var241 = true;
                                                                                                      }

                                                                                                      try {
                                                                                                         this.setPlayWhenReadyInternal(
                                                                                                            var241, var1.arg2, true, 1
                                                                                                         );
                                                                                                         break label756;
                                                                                                      } catch (ExoPlaybackException var202) {
                                                                                                         var250 = var202;
                                                                                                         boolean var466 = false;
                                                                                                         break label768;
                                                                                                      } catch (DrmSession.DrmSessionException var203) {
                                                                                                         var249 = var203;
                                                                                                         boolean var465 = false;
                                                                                                         break label755;
                                                                                                      } catch (ParserException var204) {
                                                                                                         var248 = var204;
                                                                                                         boolean var464 = false;
                                                                                                         break label761;
                                                                                                      } catch (DataSourceException var205) {
                                                                                                         var247 = var205;
                                                                                                         boolean var463 = false;
                                                                                                         break label754;
                                                                                                      } catch (BehindLiveWindowException var206) {
                                                                                                         var246 = var206;
                                                                                                         boolean var462 = false;
                                                                                                         break label753;
                                                                                                      } catch (IOException var207) {
                                                                                                         var249 = var207;
                                                                                                         boolean var461 = false;
                                                                                                         break label760;
                                                                                                      } catch (RuntimeException var208) {
                                                                                                         var10000 = var208;
                                                                                                         boolean var460 = false;
                                                                                                         break label749;
                                                                                                      }
                                                                                                   }

                                                                                                   try {
                                                                                                      this.doSomeWork();
                                                                                                      break label756;
                                                                                                   } catch (ExoPlaybackException var195) {
                                                                                                      var250 = var195;
                                                                                                      boolean var452 = false;
                                                                                                      break label768;
                                                                                                   } catch (DrmSession.DrmSessionException var196) {
                                                                                                      var249 = var196;
                                                                                                      boolean var451 = false;
                                                                                                      break label755;
                                                                                                   } catch (ParserException var197) {
                                                                                                      var248 = var197;
                                                                                                      boolean var450 = false;
                                                                                                      break label761;
                                                                                                   } catch (DataSourceException var198) {
                                                                                                      var247 = var198;
                                                                                                      boolean var449 = false;
                                                                                                      break label754;
                                                                                                   } catch (BehindLiveWindowException var199) {
                                                                                                      var246 = var199;
                                                                                                      boolean var448 = false;
                                                                                                      break label753;
                                                                                                   } catch (IOException var200) {
                                                                                                      var249 = var200;
                                                                                                      boolean var447 = false;
                                                                                                      break label760;
                                                                                                   } catch (RuntimeException var201) {
                                                                                                      var10000 = var201;
                                                                                                      boolean var446 = false;
                                                                                                      break label749;
                                                                                                   }
                                                                                                }

                                                                                                try {
                                                                                                   this.seekToInternal(
                                                                                                      (ExoPlayerImplInternal.SeekPosition)var1.obj
                                                                                                   );
                                                                                                   break label756;
                                                                                                } catch (ExoPlaybackException var188) {
                                                                                                   var250 = var188;
                                                                                                   boolean var445 = false;
                                                                                                   break label768;
                                                                                                } catch (DrmSession.DrmSessionException var189) {
                                                                                                   var249 = var189;
                                                                                                   boolean var444 = false;
                                                                                                   break label755;
                                                                                                } catch (ParserException var190) {
                                                                                                   var248 = var190;
                                                                                                   boolean var443 = false;
                                                                                                   break label761;
                                                                                                } catch (DataSourceException var191) {
                                                                                                   var247 = var191;
                                                                                                   boolean var442 = false;
                                                                                                   break label754;
                                                                                                } catch (BehindLiveWindowException var192) {
                                                                                                   var246 = var192;
                                                                                                   boolean var441 = false;
                                                                                                   break label753;
                                                                                                } catch (IOException var193) {
                                                                                                   var249 = var193;
                                                                                                   boolean var440 = false;
                                                                                                   break label760;
                                                                                                } catch (RuntimeException var194) {
                                                                                                   var10000 = var194;
                                                                                                   boolean var439 = false;
                                                                                                   break label749;
                                                                                                }
                                                                                             }

                                                                                             try {
                                                                                                this.setPlaybackParametersInternal((PlaybackParameters)var1.obj);
                                                                                                break label756;
                                                                                             } catch (ExoPlaybackException var181) {
                                                                                                var250 = var181;
                                                                                                boolean var438 = false;
                                                                                                break label768;
                                                                                             } catch (DrmSession.DrmSessionException var182) {
                                                                                                var249 = var182;
                                                                                                boolean var437 = false;
                                                                                                break label755;
                                                                                             } catch (ParserException var183) {
                                                                                                var248 = var183;
                                                                                                boolean var436 = false;
                                                                                                break label761;
                                                                                             } catch (DataSourceException var184) {
                                                                                                var247 = var184;
                                                                                                boolean var435 = false;
                                                                                                break label754;
                                                                                             } catch (BehindLiveWindowException var185) {
                                                                                                var246 = var185;
                                                                                                boolean var434 = false;
                                                                                                break label753;
                                                                                             } catch (IOException var186) {
                                                                                                var249 = var186;
                                                                                                boolean var433 = false;
                                                                                                break label760;
                                                                                             } catch (RuntimeException var187) {
                                                                                                var10000 = var187;
                                                                                                boolean var432 = false;
                                                                                                break label749;
                                                                                             }
                                                                                          }

                                                                                          try {
                                                                                             this.setSeekParametersInternal((SeekParameters)var1.obj);
                                                                                             break label756;
                                                                                          } catch (ExoPlaybackException var174) {
                                                                                             var250 = var174;
                                                                                             boolean var431 = false;
                                                                                             break label768;
                                                                                          } catch (DrmSession.DrmSessionException var175) {
                                                                                             var249 = var175;
                                                                                             boolean var430 = false;
                                                                                             break label755;
                                                                                          } catch (ParserException var176) {
                                                                                             var248 = var176;
                                                                                             boolean var429 = false;
                                                                                             break label761;
                                                                                          } catch (DataSourceException var177) {
                                                                                             var247 = var177;
                                                                                             boolean var428 = false;
                                                                                             break label754;
                                                                                          } catch (BehindLiveWindowException var178) {
                                                                                             var246 = var178;
                                                                                             boolean var427 = false;
                                                                                             break label753;
                                                                                          } catch (IOException var179) {
                                                                                             var249 = var179;
                                                                                             boolean var426 = false;
                                                                                             break label760;
                                                                                          } catch (RuntimeException var180) {
                                                                                             var10000 = var180;
                                                                                             boolean var425 = false;
                                                                                             break label749;
                                                                                          }
                                                                                       }

                                                                                       try {
                                                                                          this.stopInternal(false, true);
                                                                                          break label756;
                                                                                       } catch (ExoPlaybackException var167) {
                                                                                          var250 = var167;
                                                                                          boolean var424 = false;
                                                                                          break label768;
                                                                                       } catch (DrmSession.DrmSessionException var168) {
                                                                                          var249 = var168;
                                                                                          boolean var423 = false;
                                                                                          break label755;
                                                                                       } catch (ParserException var169) {
                                                                                          var248 = var169;
                                                                                          boolean var422 = false;
                                                                                          break label761;
                                                                                       } catch (DataSourceException var170) {
                                                                                          var247 = var170;
                                                                                          boolean var421 = false;
                                                                                          break label754;
                                                                                       } catch (BehindLiveWindowException var171) {
                                                                                          var246 = var171;
                                                                                          boolean var420 = false;
                                                                                          break label753;
                                                                                       } catch (IOException var172) {
                                                                                          var249 = var172;
                                                                                          boolean var419 = false;
                                                                                          break label760;
                                                                                       } catch (RuntimeException var173) {
                                                                                          var10000 = var173;
                                                                                          boolean var418 = false;
                                                                                          break label749;
                                                                                       }
                                                                                    }

                                                                                    try {
                                                                                       this.releaseInternal();
                                                                                       return true;
                                                                                    } catch (ExoPlaybackException var160) {
                                                                                       var250 = var160;
                                                                                       boolean var417 = false;
                                                                                       break label768;
                                                                                    } catch (DrmSession.DrmSessionException var161) {
                                                                                       var249 = var161;
                                                                                       boolean var416 = false;
                                                                                       break label755;
                                                                                    } catch (ParserException var162) {
                                                                                       var248 = var162;
                                                                                       boolean var415 = false;
                                                                                       break label761;
                                                                                    } catch (DataSourceException var163) {
                                                                                       var247 = var163;
                                                                                       boolean var414 = false;
                                                                                       break label754;
                                                                                    } catch (BehindLiveWindowException var164) {
                                                                                       var246 = var164;
                                                                                       boolean var413 = false;
                                                                                       break label753;
                                                                                    } catch (IOException var165) {
                                                                                       var249 = var165;
                                                                                       boolean var412 = false;
                                                                                       break label760;
                                                                                    } catch (RuntimeException var166) {
                                                                                       var10000 = var166;
                                                                                       boolean var411 = false;
                                                                                       break label749;
                                                                                    }
                                                                                 }

                                                                                 try {
                                                                                    this.handlePeriodPrepared((MediaPeriod)var1.obj);
                                                                                    break label756;
                                                                                 } catch (ExoPlaybackException var153) {
                                                                                    var250 = var153;
                                                                                    boolean var410 = false;
                                                                                    break label768;
                                                                                 } catch (DrmSession.DrmSessionException var154) {
                                                                                    var249 = var154;
                                                                                    boolean var409 = false;
                                                                                    break label755;
                                                                                 } catch (ParserException var155) {
                                                                                    var248 = var155;
                                                                                    boolean var408 = false;
                                                                                    break label761;
                                                                                 } catch (DataSourceException var156) {
                                                                                    var247 = var156;
                                                                                    boolean var407 = false;
                                                                                    break label754;
                                                                                 } catch (BehindLiveWindowException var157) {
                                                                                    var246 = var157;
                                                                                    boolean var406 = false;
                                                                                    break label753;
                                                                                 } catch (IOException var158) {
                                                                                    var249 = var158;
                                                                                    boolean var405 = false;
                                                                                    break label760;
                                                                                 } catch (RuntimeException var159) {
                                                                                    var10000 = var159;
                                                                                    boolean var404 = false;
                                                                                    break label749;
                                                                                 }
                                                                              }

                                                                              try {
                                                                                 this.handleContinueLoadingRequested((MediaPeriod)var1.obj);
                                                                                 break label756;
                                                                              } catch (ExoPlaybackException var146) {
                                                                                 var250 = var146;
                                                                                 boolean var403 = false;
                                                                                 break label768;
                                                                              } catch (DrmSession.DrmSessionException var147) {
                                                                                 var249 = var147;
                                                                                 boolean var402 = false;
                                                                                 break label755;
                                                                              } catch (ParserException var148) {
                                                                                 var248 = var148;
                                                                                 boolean var401 = false;
                                                                                 break label761;
                                                                              } catch (DataSourceException var149) {
                                                                                 var247 = var149;
                                                                                 boolean var400 = false;
                                                                                 break label754;
                                                                              } catch (BehindLiveWindowException var150) {
                                                                                 var246 = var150;
                                                                                 boolean var399 = false;
                                                                                 break label753;
                                                                              } catch (IOException var151) {
                                                                                 var249 = var151;
                                                                                 boolean var398 = false;
                                                                                 break label760;
                                                                              } catch (RuntimeException var152) {
                                                                                 var10000 = var152;
                                                                                 boolean var397 = false;
                                                                                 break label749;
                                                                              }
                                                                           }

                                                                           try {
                                                                              this.reselectTracksInternal();
                                                                              break label756;
                                                                           } catch (ExoPlaybackException var139) {
                                                                              var250 = var139;
                                                                              boolean var396 = false;
                                                                              break label768;
                                                                           } catch (DrmSession.DrmSessionException var140) {
                                                                              var249 = var140;
                                                                              boolean var395 = false;
                                                                              break label755;
                                                                           } catch (ParserException var141) {
                                                                              var248 = var141;
                                                                              boolean var394 = false;
                                                                              break label761;
                                                                           } catch (DataSourceException var142) {
                                                                              var247 = var142;
                                                                              boolean var393 = false;
                                                                              break label754;
                                                                           } catch (BehindLiveWindowException var143) {
                                                                              var246 = var143;
                                                                              boolean var392 = false;
                                                                              break label753;
                                                                           } catch (IOException var144) {
                                                                              var249 = var144;
                                                                              boolean var391 = false;
                                                                              break label760;
                                                                           } catch (RuntimeException var145) {
                                                                              var10000 = var145;
                                                                              boolean var390 = false;
                                                                              break label749;
                                                                           }
                                                                        }

                                                                        try {
                                                                           this.setRepeatModeInternal(var1.arg1);
                                                                           break label756;
                                                                        } catch (ExoPlaybackException var132) {
                                                                           var250 = var132;
                                                                           boolean var389 = false;
                                                                           break label768;
                                                                        } catch (DrmSession.DrmSessionException var133) {
                                                                           var249 = var133;
                                                                           boolean var388 = false;
                                                                           break label755;
                                                                        } catch (ParserException var134) {
                                                                           var248 = var134;
                                                                           boolean var387 = false;
                                                                           break label761;
                                                                        } catch (DataSourceException var135) {
                                                                           var247 = var135;
                                                                           boolean var386 = false;
                                                                           break label754;
                                                                        } catch (BehindLiveWindowException var136) {
                                                                           var246 = var136;
                                                                           boolean var385 = false;
                                                                           break label753;
                                                                        } catch (IOException var137) {
                                                                           var249 = var137;
                                                                           boolean var384 = false;
                                                                           break label760;
                                                                        } catch (RuntimeException var138) {
                                                                           var10000 = var138;
                                                                           boolean var383 = false;
                                                                           break label749;
                                                                        }
                                                                     }

                                                                     boolean var240;
                                                                     label635: {
                                                                        label634: {
                                                                           try {
                                                                              if (var1.arg1 != 0) {
                                                                                 break label634;
                                                                              }
                                                                           } catch (ExoPlaybackException var125) {
                                                                              var250 = var125;
                                                                              boolean var375 = false;
                                                                              break label768;
                                                                           } catch (DrmSession.DrmSessionException var126) {
                                                                              var249 = var126;
                                                                              boolean var374 = false;
                                                                              break label755;
                                                                           } catch (ParserException var127) {
                                                                              var248 = var127;
                                                                              boolean var373 = false;
                                                                              break label761;
                                                                           } catch (DataSourceException var128) {
                                                                              var247 = var128;
                                                                              boolean var372 = false;
                                                                              break label754;
                                                                           } catch (BehindLiveWindowException var129) {
                                                                              var246 = var129;
                                                                              boolean var371 = false;
                                                                              break label753;
                                                                           } catch (IOException var130) {
                                                                              var249 = var130;
                                                                              boolean var370 = false;
                                                                              break label760;
                                                                           } catch (RuntimeException var131) {
                                                                              var10000 = var131;
                                                                              boolean var369 = false;
                                                                              break label749;
                                                                           }

                                                                           var240 = false;
                                                                           break label635;
                                                                        }

                                                                        var240 = true;
                                                                     }

                                                                     try {
                                                                        this.setShuffleModeEnabledInternal(var240);
                                                                        break label756;
                                                                     } catch (ExoPlaybackException var118) {
                                                                        var250 = var118;
                                                                        boolean var382 = false;
                                                                        break label768;
                                                                     } catch (DrmSession.DrmSessionException var119) {
                                                                        var249 = var119;
                                                                        boolean var381 = false;
                                                                        break label755;
                                                                     } catch (ParserException var120) {
                                                                        var248 = var120;
                                                                        boolean var380 = false;
                                                                        break label761;
                                                                     } catch (DataSourceException var121) {
                                                                        var247 = var121;
                                                                        boolean var379 = false;
                                                                        break label754;
                                                                     } catch (BehindLiveWindowException var122) {
                                                                        var246 = var122;
                                                                        boolean var378 = false;
                                                                        break label753;
                                                                     } catch (IOException var123) {
                                                                        var249 = var123;
                                                                        boolean var377 = false;
                                                                        break label760;
                                                                     } catch (RuntimeException var124) {
                                                                        var10000 = var124;
                                                                        boolean var376 = false;
                                                                        break label749;
                                                                     }
                                                                  }

                                                                  boolean var239;
                                                                  label625: {
                                                                     label624: {
                                                                        try {
                                                                           if (var1.arg1 != 0) {
                                                                              break label624;
                                                                           }
                                                                        } catch (ExoPlaybackException var111) {
                                                                           var250 = var111;
                                                                           boolean var361 = false;
                                                                           break label768;
                                                                        } catch (DrmSession.DrmSessionException var112) {
                                                                           var249 = var112;
                                                                           boolean var360 = false;
                                                                           break label755;
                                                                        } catch (ParserException var113) {
                                                                           var248 = var113;
                                                                           boolean var359 = false;
                                                                           break label761;
                                                                        } catch (DataSourceException var114) {
                                                                           var247 = var114;
                                                                           boolean var358 = false;
                                                                           break label754;
                                                                        } catch (BehindLiveWindowException var115) {
                                                                           var246 = var115;
                                                                           boolean var357 = false;
                                                                           break label753;
                                                                        } catch (IOException var116) {
                                                                           var249 = var116;
                                                                           boolean var356 = false;
                                                                           break label760;
                                                                        } catch (RuntimeException var117) {
                                                                           var10000 = var117;
                                                                           boolean var355 = false;
                                                                           break label749;
                                                                        }

                                                                        var239 = false;
                                                                        break label625;
                                                                     }

                                                                     var239 = true;
                                                                  }

                                                                  try {
                                                                     this.setForegroundModeInternal(var239, (AtomicBoolean)var1.obj);
                                                                     break label756;
                                                                  } catch (ExoPlaybackException var104) {
                                                                     var250 = var104;
                                                                     boolean var368 = false;
                                                                     break label768;
                                                                  } catch (DrmSession.DrmSessionException var105) {
                                                                     var249 = var105;
                                                                     boolean var367 = false;
                                                                     break label755;
                                                                  } catch (ParserException var106) {
                                                                     var248 = var106;
                                                                     boolean var366 = false;
                                                                     break label761;
                                                                  } catch (DataSourceException var107) {
                                                                     var247 = var107;
                                                                     boolean var365 = false;
                                                                     break label754;
                                                                  } catch (BehindLiveWindowException var108) {
                                                                     var246 = var108;
                                                                     boolean var364 = false;
                                                                     break label753;
                                                                  } catch (IOException var109) {
                                                                     var249 = var109;
                                                                     boolean var363 = false;
                                                                     break label760;
                                                                  } catch (RuntimeException var110) {
                                                                     var10000 = var110;
                                                                     boolean var362 = false;
                                                                     break label749;
                                                                  }
                                                               }

                                                               try {
                                                                  this.sendMessageInternal((PlayerMessage)var1.obj);
                                                                  break label756;
                                                               } catch (ExoPlaybackException var97) {
                                                                  var250 = var97;
                                                                  boolean var354 = false;
                                                                  break label768;
                                                               } catch (DrmSession.DrmSessionException var98) {
                                                                  var249 = var98;
                                                                  boolean var353 = false;
                                                                  break label755;
                                                               } catch (ParserException var99) {
                                                                  var248 = var99;
                                                                  boolean var352 = false;
                                                                  break label761;
                                                               } catch (DataSourceException var100) {
                                                                  var247 = var100;
                                                                  boolean var351 = false;
                                                                  break label754;
                                                               } catch (BehindLiveWindowException var101) {
                                                                  var246 = var101;
                                                                  boolean var350 = false;
                                                                  break label753;
                                                               } catch (IOException var102) {
                                                                  var249 = var102;
                                                                  boolean var349 = false;
                                                                  break label760;
                                                               } catch (RuntimeException var103) {
                                                                  var10000 = var103;
                                                                  boolean var348 = false;
                                                                  break label749;
                                                               }
                                                            }

                                                            try {
                                                               this.sendMessageToTargetThread((PlayerMessage)var1.obj);
                                                               break label756;
                                                            } catch (ExoPlaybackException var90) {
                                                               var250 = var90;
                                                               boolean var347 = false;
                                                               break label768;
                                                            } catch (DrmSession.DrmSessionException var91) {
                                                               var249 = var91;
                                                               boolean var346 = false;
                                                               break label755;
                                                            } catch (ParserException var92) {
                                                               var248 = var92;
                                                               boolean var345 = false;
                                                               break label761;
                                                            } catch (DataSourceException var93) {
                                                               var247 = var93;
                                                               boolean var344 = false;
                                                               break label754;
                                                            } catch (BehindLiveWindowException var94) {
                                                               var246 = var94;
                                                               boolean var343 = false;
                                                               break label753;
                                                            } catch (IOException var95) {
                                                               var249 = var95;
                                                               boolean var342 = false;
                                                               break label760;
                                                            } catch (RuntimeException var96) {
                                                               var10000 = var96;
                                                               boolean var341 = false;
                                                               break label749;
                                                            }
                                                         }

                                                         try {
                                                            this.handlePlaybackParameters((PlaybackParameters)var1.obj, false);
                                                            break label756;
                                                         } catch (ExoPlaybackException var83) {
                                                            var250 = var83;
                                                            boolean var340 = false;
                                                            break label768;
                                                         } catch (DrmSession.DrmSessionException var84) {
                                                            var249 = var84;
                                                            boolean var339 = false;
                                                            break label755;
                                                         } catch (ParserException var85) {
                                                            var248 = var85;
                                                            boolean var338 = false;
                                                            break label761;
                                                         } catch (DataSourceException var86) {
                                                            var247 = var86;
                                                            boolean var337 = false;
                                                            break label754;
                                                         } catch (BehindLiveWindowException var87) {
                                                            var246 = var87;
                                                            boolean var336 = false;
                                                            break label753;
                                                         } catch (IOException var88) {
                                                            var249 = var88;
                                                            boolean var335 = false;
                                                            break label760;
                                                         } catch (RuntimeException var89) {
                                                            var10000 = var89;
                                                            boolean var334 = false;
                                                            break label749;
                                                         }
                                                      }

                                                      try {
                                                         this.setMediaItemsInternal((ExoPlayerImplInternal.MediaSourceListUpdateMessage)var1.obj);
                                                         break label756;
                                                      } catch (ExoPlaybackException var76) {
                                                         var250 = var76;
                                                         boolean var333 = false;
                                                         break label768;
                                                      } catch (DrmSession.DrmSessionException var77) {
                                                         var249 = var77;
                                                         boolean var332 = false;
                                                         break label755;
                                                      } catch (ParserException var78) {
                                                         var248 = var78;
                                                         boolean var331 = false;
                                                         break label761;
                                                      } catch (DataSourceException var79) {
                                                         var247 = var79;
                                                         boolean var330 = false;
                                                         break label754;
                                                      } catch (BehindLiveWindowException var80) {
                                                         var246 = var80;
                                                         boolean var329 = false;
                                                         break label753;
                                                      } catch (IOException var81) {
                                                         var249 = var81;
                                                         boolean var328 = false;
                                                         break label760;
                                                      } catch (RuntimeException var82) {
                                                         var10000 = var82;
                                                         boolean var327 = false;
                                                         break label749;
                                                      }
                                                   }

                                                   try {
                                                      this.addMediaItemsInternal((ExoPlayerImplInternal.MediaSourceListUpdateMessage)var1.obj, var1.arg1);
                                                      break label756;
                                                   } catch (ExoPlaybackException var69) {
                                                      var250 = var69;
                                                      boolean var326 = false;
                                                      break label768;
                                                   } catch (DrmSession.DrmSessionException var70) {
                                                      var249 = var70;
                                                      boolean var325 = false;
                                                      break label755;
                                                   } catch (ParserException var71) {
                                                      var248 = var71;
                                                      boolean var324 = false;
                                                      break label761;
                                                   } catch (DataSourceException var72) {
                                                      var247 = var72;
                                                      boolean var323 = false;
                                                      break label754;
                                                   } catch (BehindLiveWindowException var73) {
                                                      var246 = var73;
                                                      boolean var322 = false;
                                                      break label753;
                                                   } catch (IOException var74) {
                                                      var249 = var74;
                                                      boolean var321 = false;
                                                      break label760;
                                                   } catch (RuntimeException var75) {
                                                      var10000 = var75;
                                                      boolean var320 = false;
                                                      break label749;
                                                   }
                                                }

                                                try {
                                                   this.moveMediaItemsInternal((ExoPlayerImplInternal.MoveMediaItemsMessage)var1.obj);
                                                   break label756;
                                                } catch (ExoPlaybackException var62) {
                                                   var250 = var62;
                                                   boolean var319 = false;
                                                   break label768;
                                                } catch (DrmSession.DrmSessionException var63) {
                                                   var249 = var63;
                                                   boolean var318 = false;
                                                   break label755;
                                                } catch (ParserException var64) {
                                                   var248 = var64;
                                                   boolean var317 = false;
                                                   break label761;
                                                } catch (DataSourceException var65) {
                                                   var247 = var65;
                                                   boolean var316 = false;
                                                   break label754;
                                                } catch (BehindLiveWindowException var66) {
                                                   var246 = var66;
                                                   boolean var315 = false;
                                                   break label753;
                                                } catch (IOException var67) {
                                                   var249 = var67;
                                                   boolean var314 = false;
                                                   break label760;
                                                } catch (RuntimeException var68) {
                                                   var10000 = var68;
                                                   boolean var313 = false;
                                                   break label749;
                                                }
                                             }

                                             try {
                                                this.removeMediaItemsInternal(var1.arg1, var1.arg2, (ShuffleOrder)var1.obj);
                                                break label756;
                                             } catch (ExoPlaybackException var55) {
                                                var250 = var55;
                                                boolean var312 = false;
                                                break label768;
                                             } catch (DrmSession.DrmSessionException var56) {
                                                var249 = var56;
                                                boolean var311 = false;
                                                break label755;
                                             } catch (ParserException var57) {
                                                var248 = var57;
                                                boolean var310 = false;
                                                break label761;
                                             } catch (DataSourceException var58) {
                                                var247 = var58;
                                                boolean var309 = false;
                                                break label754;
                                             } catch (BehindLiveWindowException var59) {
                                                var246 = var59;
                                                boolean var308 = false;
                                                break label753;
                                             } catch (IOException var60) {
                                                var249 = var60;
                                                boolean var307 = false;
                                                break label760;
                                             } catch (RuntimeException var61) {
                                                var10000 = var61;
                                                boolean var306 = false;
                                                break label749;
                                             }
                                          }

                                          try {
                                             this.setShuffleOrderInternal((ShuffleOrder)var1.obj);
                                             break label756;
                                          } catch (ExoPlaybackException var48) {
                                             var250 = var48;
                                             boolean var305 = false;
                                             break label768;
                                          } catch (DrmSession.DrmSessionException var49) {
                                             var249 = var49;
                                             boolean var304 = false;
                                             break label755;
                                          } catch (ParserException var50) {
                                             var248 = var50;
                                             boolean var303 = false;
                                             break label761;
                                          } catch (DataSourceException var51) {
                                             var247 = var51;
                                             boolean var302 = false;
                                             break label754;
                                          } catch (BehindLiveWindowException var52) {
                                             var246 = var52;
                                             boolean var301 = false;
                                             break label753;
                                          } catch (IOException var53) {
                                             var249 = var53;
                                             boolean var300 = false;
                                             break label760;
                                          } catch (RuntimeException var54) {
                                             var10000 = var54;
                                             boolean var299 = false;
                                             break label749;
                                          }
                                       }

                                       try {
                                          this.mediaSourceListUpdateRequestedInternal();
                                          break label756;
                                       } catch (ExoPlaybackException var41) {
                                          var250 = var41;
                                          boolean var298 = false;
                                          break label768;
                                       } catch (DrmSession.DrmSessionException var42) {
                                          var249 = var42;
                                          boolean var297 = false;
                                          break label755;
                                       } catch (ParserException var43) {
                                          var248 = var43;
                                          boolean var296 = false;
                                          break label761;
                                       } catch (DataSourceException var44) {
                                          var247 = var44;
                                          boolean var295 = false;
                                          break label754;
                                       } catch (BehindLiveWindowException var45) {
                                          var246 = var45;
                                          boolean var294 = false;
                                          break label753;
                                       } catch (IOException var46) {
                                          var249 = var46;
                                          boolean var293 = false;
                                          break label760;
                                       } catch (RuntimeException var47) {
                                          var10000 = var47;
                                          boolean var292 = false;
                                          break label749;
                                       }
                                    }

                                    boolean var238;
                                    label597: {
                                       label596: {
                                          try {
                                             if (var1.arg1 != 0) {
                                                break label596;
                                             }
                                          } catch (ExoPlaybackException var34) {
                                             var250 = var34;
                                             boolean var284 = false;
                                             break label768;
                                          } catch (DrmSession.DrmSessionException var35) {
                                             var249 = var35;
                                             boolean var283 = false;
                                             break label755;
                                          } catch (ParserException var36) {
                                             var248 = var36;
                                             boolean var282 = false;
                                             break label761;
                                          } catch (DataSourceException var37) {
                                             var247 = var37;
                                             boolean var281 = false;
                                             break label754;
                                          } catch (BehindLiveWindowException var38) {
                                             var246 = var38;
                                             boolean var280 = false;
                                             break label753;
                                          } catch (IOException var39) {
                                             var249 = var39;
                                             boolean var279 = false;
                                             break label760;
                                          } catch (RuntimeException var40) {
                                             var10000 = var40;
                                             boolean var278 = false;
                                             break label749;
                                          }

                                          var238 = false;
                                          break label597;
                                       }

                                       var238 = true;
                                    }

                                    try {
                                       this.setPauseAtEndOfWindowInternal(var238);
                                       break label756;
                                    } catch (ExoPlaybackException var27) {
                                       var250 = var27;
                                       boolean var291 = false;
                                       break label768;
                                    } catch (DrmSession.DrmSessionException var28) {
                                       var249 = var28;
                                       boolean var290 = false;
                                       break label755;
                                    } catch (ParserException var29) {
                                       var248 = var29;
                                       boolean var289 = false;
                                       break label761;
                                    } catch (DataSourceException var30) {
                                       var247 = var30;
                                       boolean var288 = false;
                                       break label754;
                                    } catch (BehindLiveWindowException var31) {
                                       var246 = var31;
                                       boolean var287 = false;
                                       break label753;
                                    } catch (IOException var32) {
                                       var249 = var32;
                                       boolean var286 = false;
                                       break label760;
                                    } catch (RuntimeException var33) {
                                       var10000 = var33;
                                       boolean var285 = false;
                                       break label749;
                                    }
                                 }

                                 boolean var3;
                                 label587: {
                                    label586: {
                                       try {
                                          if (var1.arg1 == 1) {
                                             break label586;
                                          }
                                       } catch (ExoPlaybackException var20) {
                                          var250 = var20;
                                          boolean var270 = false;
                                          break label768;
                                       } catch (DrmSession.DrmSessionException var21) {
                                          var249 = var21;
                                          boolean var269 = false;
                                          break label755;
                                       } catch (ParserException var22) {
                                          var248 = var22;
                                          boolean var268 = false;
                                          break label761;
                                       } catch (DataSourceException var23) {
                                          var247 = var23;
                                          boolean var267 = false;
                                          break label754;
                                       } catch (BehindLiveWindowException var24) {
                                          var246 = var24;
                                          boolean var266 = false;
                                          break label753;
                                       } catch (IOException var25) {
                                          var249 = var25;
                                          boolean var265 = false;
                                          break label760;
                                       } catch (RuntimeException var26) {
                                          var10000 = var26;
                                          boolean var264 = false;
                                          break label749;
                                       }

                                       var3 = false;
                                       break label587;
                                    }

                                    var3 = true;
                                 }

                                 try {
                                    this.setOffloadSchedulingEnabledInternal(var3);
                                    break label756;
                                 } catch (ExoPlaybackException var13) {
                                    var250 = var13;
                                    boolean var277 = false;
                                    break label768;
                                 } catch (DrmSession.DrmSessionException var14) {
                                    var249 = var14;
                                    boolean var276 = false;
                                    break label755;
                                 } catch (ParserException var15) {
                                    var248 = var15;
                                    boolean var275 = false;
                                    break label761;
                                 } catch (DataSourceException var16) {
                                    var247 = var16;
                                    boolean var274 = false;
                                    break label754;
                                 } catch (BehindLiveWindowException var17) {
                                    var246 = var17;
                                    boolean var273 = false;
                                    break label753;
                                 } catch (IOException var18) {
                                    var249 = var18;
                                    boolean var272 = false;
                                    break label760;
                                 } catch (RuntimeException var19) {
                                    var10000 = var19;
                                    boolean var271 = false;
                                    break label749;
                                 }
                              }

                              try {
                                 this.attemptRendererErrorRecovery();
                                 break label756;
                              } catch (ExoPlaybackException var6) {
                                 var250 = var6;
                                 boolean var263 = false;
                                 break label768;
                              } catch (DrmSession.DrmSessionException var7) {
                                 var249 = var7;
                                 boolean var262 = false;
                                 break label755;
                              } catch (ParserException var8) {
                                 var248 = var8;
                                 boolean var261 = false;
                                 break label761;
                              } catch (DataSourceException var9) {
                                 var247 = var9;
                                 boolean var260 = false;
                                 break label754;
                              } catch (BehindLiveWindowException var10) {
                                 var246 = var10;
                                 boolean var259 = false;
                                 break label753;
                              } catch (IOException var11) {
                                 var249 = var11;
                                 boolean var258 = false;
                                 break label760;
                              } catch (RuntimeException var12) {
                                 var10000 = var12;
                                 boolean var257 = false;
                              }
                           }

                           RuntimeException var230 = var10000;
                           if (var230 instanceof IllegalStateException || var230 instanceof IllegalArgumentException) {
                              var2 = 1004;
                           }

                           ExoPlaybackException var231 = ExoPlaybackException.createForUnexpected(var230, var2);
                           Log.e("ExoPlayerImplInternal", "Playback error", var231);
                           this.stopInternal(true, false);
                           this.playbackInfo = this.playbackInfo.copyWithPlaybackError(var231);
                           break label756;
                        }

                        ExoPlaybackException var4 = var250;
                        ExoPlaybackException var237 = var4;
                        if (var4.type == 1) {
                           MediaPeriodHolder var5 = this.queue.getReadingPeriod();
                           var237 = var4;
                           if (var5 != null) {
                              var237 = var4.copyWithMediaPeriodId(var5.info.id);
                           }
                        }

                        if (var237.isRecoverable && this.pendingRecoverableRendererError == null) {
                           Log.w("ExoPlayerImplInternal", "Recoverable renderer error", var237);
                           this.pendingRecoverableRendererError = var237;
                           HandlerWrapper var243 = this.handler;
                           var243.sendMessageAtFrontOfQueue(var243.obtainMessage(25, var237));
                           break label756;
                        }

                        ExoPlaybackException var244 = this.pendingRecoverableRendererError;
                        var4 = var237;
                        if (var244 != null) {
                           var244.addSuppressed(var237);
                           var4 = this.pendingRecoverableRendererError;
                        }

                        Log.e("ExoPlayerImplInternal", "Playback error", var4);
                        this.stopInternal(true, false);
                        this.playbackInfo = this.playbackInfo.copyWithPlaybackError(var4);
                        break label756;
                     }

                     ParserException var235 = var248;
                     if (var235.dataType == 1) {
                        if (var235.contentIsMalformed) {
                           var2 = 3001;
                        } else {
                           var2 = 3003;
                        }
                     } else if (var235.dataType == 4) {
                        if (var235.contentIsMalformed) {
                           var2 = 3002;
                        } else {
                           var2 = 3004;
                        }
                     }

                     this.handleIoException(var235, var2);
                     break label756;
                  }

                  IOException var232 = var249;
                  this.handleIoException(var232, 2000);
                  break label756;
               }

               BehindLiveWindowException var233 = var246;
               this.handleIoException(var233, 1002);
               break label756;
            }

            DataSourceException var234 = var247;
            this.handleIoException(var234, var234.reason);
            break label756;
         }

         DrmSession.DrmSessionException var236 = var249;
         this.handleIoException(var236, var236.errorCode);
      }

      this.maybeNotifyPlaybackInfoChanged();
      return true;
   }

   public void moveMediaSources(int var1, int var2, int var3, ShuffleOrder var4) {
      ExoPlayerImplInternal.MoveMediaItemsMessage var5 = new ExoPlayerImplInternal.MoveMediaItemsMessage(var1, var2, var3, var4);
      this.handler.obtainMessage(19, var5).sendToTarget();
   }

   public void onContinueLoadingRequested(MediaPeriod var1) {
      this.handler.obtainMessage(9, var1).sendToTarget();
   }

   @Override
   public void onPlaybackParametersChanged(PlaybackParameters var1) {
      this.handler.obtainMessage(16, var1).sendToTarget();
   }

   @Override
   public void onPlaylistUpdateRequested() {
      this.handler.sendEmptyMessage(22);
   }

   @Override
   public void onPrepared(MediaPeriod var1) {
      this.handler.obtainMessage(8, var1).sendToTarget();
   }

   @Override
   public void onTrackSelectionsInvalidated() {
      this.handler.sendEmptyMessage(10);
   }

   public void prepare() {
      this.handler.obtainMessage(0).sendToTarget();
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean release() {
      synchronized (this){} // $VF: monitorenter 

      boolean var1;
      try {
         if (this.released || !this.internalPlaybackThread.isAlive()) {
            return true;
         }

         this.handler.sendEmptyMessage(7);
         ExoPlayerImplInternal$$ExternalSyntheticLambda0 var2 = new ExoPlayerImplInternal$$ExternalSyntheticLambda0(this);
         this.waitUninterruptibly(var2, this.releaseTimeoutMs);
         var1 = this.released;
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   public void removeMediaSources(int var1, int var2, ShuffleOrder var3) {
      this.handler.obtainMessage(20, var1, var2, var3).sendToTarget();
   }

   public void seekTo(Timeline var1, int var2, long var3) {
      this.handler.obtainMessage(3, new ExoPlayerImplInternal.SeekPosition(var1, var2, var3)).sendToTarget();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void sendMessage(PlayerMessage var1) {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label115: {
         label117: {
            try {
               if (!this.released && this.internalPlaybackThread.isAlive()) {
                  break label117;
               }
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var10001 = false;
               break label115;
            }

            try {
               Log.w("ExoPlayerImplInternal", "Ignoring messages sent after release.");
               var1.markAsProcessed(false);
            } catch (Throwable var12) {
               var10000 = var12;
               boolean var15 = false;
               break label115;
            }

            // $VF: monitorexit
            return;
         }

         try {
            this.handler.obtainMessage(14, var1).sendToTarget();
         } catch (Throwable var11) {
            var10000 = var11;
            boolean var16 = false;
            break label115;
         }

         // $VF: monitorexit
         return;
      }

      Throwable var14 = var10000;
      // $VF: monitorexit
      throw var14;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean setForegroundMode(boolean var1) {
      synchronized (this){} // $VF: monitorenter 

      label103: {
         Throwable var10000;
         label102: {
            try {
               if (this.released || !this.internalPlaybackThread.isAlive()) {
                  break label103;
               }
            } catch (Throwable var15) {
               var10000 = var15;
               boolean var10001 = false;
               break label102;
            }

            label95:
            if (var1) {
               try {
                  this.handler.obtainMessage(13, 1, 0).sendToTarget();
               } catch (Throwable var13) {
                  var10000 = var13;
                  boolean var18 = false;
                  break label95;
               }

               // $VF: monitorexit
               return true;
            } else {
               label94: {
                  try {
                     AtomicBoolean var17 = new AtomicBoolean();
                     this.handler.obtainMessage(13, 0, 0, var17).sendToTarget();
                     ExoPlayerImplInternal$$ExternalSyntheticLambda1 var3 = new ExoPlayerImplInternal$$ExternalSyntheticLambda1(var17);
                     this.waitUninterruptibly(var3, this.setForegroundModeTimeoutMs);
                     var1 = var17.get();
                  } catch (Throwable var14) {
                     var10000 = var14;
                     boolean var19 = false;
                     break label94;
                  }

                  // $VF: monitorexit
                  return var1;
               }
            }
         }

         Throwable var2 = var10000;
         // $VF: monitorexit
         throw var2;
      }

      // $VF: monitorexit
      return true;
   }

   public void setMediaSources(List<MediaSourceList.MediaSourceHolder> var1, int var2, long var3, ShuffleOrder var5) {
      this.handler.obtainMessage(17, new ExoPlayerImplInternal.MediaSourceListUpdateMessage(var1, var5, var2, var3)).sendToTarget();
   }

   public void setPauseAtEndOfWindow(boolean var1) {
      this.handler.obtainMessage(23, var1, 0).sendToTarget();
   }

   public void setPlayWhenReady(boolean var1, int var2) {
      this.handler.obtainMessage(1, var1, var2).sendToTarget();
   }

   public void setPlaybackParameters(PlaybackParameters var1) {
      this.handler.obtainMessage(4, var1).sendToTarget();
   }

   public void setRepeatMode(int var1) {
      this.handler.obtainMessage(11, var1, 0).sendToTarget();
   }

   public void setSeekParameters(SeekParameters var1) {
      this.handler.obtainMessage(5, var1).sendToTarget();
   }

   public void setShuffleModeEnabled(boolean var1) {
      this.handler.obtainMessage(12, var1, 0).sendToTarget();
   }

   public void setShuffleOrder(ShuffleOrder var1) {
      this.handler.obtainMessage(21, var1).sendToTarget();
   }

   public void stop() {
      this.handler.obtainMessage(6).sendToTarget();
   }

   private static final class MediaSourceListUpdateMessage {
      private final List<MediaSourceList.MediaSourceHolder> mediaSourceHolders;
      private final long positionUs;
      private final ShuffleOrder shuffleOrder;
      private final int windowIndex;

      private MediaSourceListUpdateMessage(List<MediaSourceList.MediaSourceHolder> var1, ShuffleOrder var2, int var3, long var4) {
         this.mediaSourceHolders = var1;
         this.shuffleOrder = var2;
         this.windowIndex = var3;
         this.positionUs = var4;
      }
   }

   private static class MoveMediaItemsMessage {
      public final int fromIndex;
      public final int newFromIndex;
      public final ShuffleOrder shuffleOrder;
      public final int toIndex;

      public MoveMediaItemsMessage(int var1, int var2, int var3, ShuffleOrder var4) {
         this.fromIndex = var1;
         this.toIndex = var2;
         this.newFromIndex = var3;
         this.shuffleOrder = var4;
      }
   }

   private static final class PendingMessageInfo implements Comparable<ExoPlayerImplInternal.PendingMessageInfo> {
      public final PlayerMessage message;
      public int resolvedPeriodIndex;
      public long resolvedPeriodTimeUs;
      public Object resolvedPeriodUid;

      public PendingMessageInfo(PlayerMessage var1) {
         this.message = var1;
      }

      public int compareTo(ExoPlayerImplInternal.PendingMessageInfo var1) {
         Object var5 = this.resolvedPeriodUid;
         byte var4 = 1;
         boolean var2;
         if (var5 == null) {
            var2 = 1;
         } else {
            var2 = 0;
         }

         boolean var3;
         if (var1.resolvedPeriodUid == null) {
            var3 = true;
         } else {
            var3 = false;
         }

         if (var2 != var3) {
            var2 = var4;
            if (var5 != null) {
               var2 = (byte)-1;
            }

            return var2;
         } else if (var5 == null) {
            return 0;
         } else {
            var2 = this.resolvedPeriodIndex - var1.resolvedPeriodIndex;
            return var2 != 0 ? var2 : Util.compareLong(this.resolvedPeriodTimeUs, var1.resolvedPeriodTimeUs);
         }
      }

      public void setResolvedPosition(int var1, long var2, Object var4) {
         this.resolvedPeriodIndex = var1;
         this.resolvedPeriodTimeUs = var2;
         this.resolvedPeriodUid = var4;
      }
   }

   public static final class PlaybackInfoUpdate {
      public int discontinuityReason;
      private boolean hasPendingChange;
      public boolean hasPlayWhenReadyChangeReason;
      public int operationAcks;
      public int playWhenReadyChangeReason;
      public PlaybackInfo playbackInfo;
      public boolean positionDiscontinuity;

      public PlaybackInfoUpdate(PlaybackInfo var1) {
         this.playbackInfo = var1;
      }

      public void incrementPendingOperationAcks(int var1) {
         boolean var3 = this.hasPendingChange;
         boolean var2;
         if (var1 > 0) {
            var2 = true;
         } else {
            var2 = false;
         }

         this.hasPendingChange = var3 | var2;
         this.operationAcks += var1;
      }

      public void setPlayWhenReadyChangeReason(int var1) {
         this.hasPendingChange = true;
         this.hasPlayWhenReadyChangeReason = true;
         this.playWhenReadyChangeReason = var1;
      }

      public void setPlaybackInfo(PlaybackInfo var1) {
         boolean var3 = this.hasPendingChange;
         boolean var2;
         if (this.playbackInfo != var1) {
            var2 = true;
         } else {
            var2 = false;
         }

         this.hasPendingChange = var3 | var2;
         this.playbackInfo = var1;
      }

      public void setPositionDiscontinuity(int var1) {
         boolean var3 = this.positionDiscontinuity;
         boolean var2 = true;
         if (var3 && this.discontinuityReason != 5) {
            if (var1 != 5) {
               var2 = false;
            }

            Assertions.checkArgument(var2);
         } else {
            this.hasPendingChange = true;
            this.positionDiscontinuity = true;
            this.discontinuityReason = var1;
         }
      }
   }

   public interface PlaybackInfoUpdateListener {
      void onPlaybackInfoUpdate(ExoPlayerImplInternal.PlaybackInfoUpdate var1);
   }

   private static final class PositionUpdateForPlaylistChange {
      public final boolean endPlayback;
      public final boolean forceBufferingState;
      public final MediaSource.MediaPeriodId periodId;
      public final long periodPositionUs;
      public final long requestedContentPositionUs;
      public final boolean setTargetLiveOffset;

      public PositionUpdateForPlaylistChange(MediaSource.MediaPeriodId var1, long var2, long var4, boolean var6, boolean var7, boolean var8) {
         this.periodId = var1;
         this.periodPositionUs = var2;
         this.requestedContentPositionUs = var4;
         this.forceBufferingState = var6;
         this.endPlayback = var7;
         this.setTargetLiveOffset = var8;
      }
   }

   private static final class SeekPosition {
      public final Timeline timeline;
      public final int windowIndex;
      public final long windowPositionUs;

      public SeekPosition(Timeline var1, int var2, long var3) {
         this.timeline = var1;
         this.windowIndex = var2;
         this.windowPositionUs = var3;
      }
   }
}
