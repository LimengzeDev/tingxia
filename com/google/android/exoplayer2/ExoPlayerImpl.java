package com.google.android.exoplayer2;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.media.AudioTrack;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.SurfaceHolder.Callback;
import android.view.TextureView.SurfaceTextureListener;
import com.google.android.exoplayer2.analytics.AnalyticsCollector;
import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.analytics.PlayerId;
import com.google.android.exoplayer2.audio.AudioAttributes;
import com.google.android.exoplayer2.audio.AudioRendererEventListener;
import com.google.android.exoplayer2.audio.AuxEffectInfo;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.decoder.DecoderReuseEvaluation;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.MetadataOutput;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.ShuffleOrder;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.TextOutput;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.trackselection.TrackSelectionArray;
import com.google.android.exoplayer2.trackselection.TrackSelectionParameters;
import com.google.android.exoplayer2.trackselection.TrackSelector;
import com.google.android.exoplayer2.trackselection.TrackSelectorResult;
import com.google.android.exoplayer2.upstream.BandwidthMeter;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Clock;
import com.google.android.exoplayer2.util.ConditionVariable;
import com.google.android.exoplayer2.util.HandlerWrapper;
import com.google.android.exoplayer2.util.ListenerSet;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.PriorityTaskManager;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.video.VideoDecoderOutputBufferRenderer;
import com.google.android.exoplayer2.video.VideoFrameMetadataListener;
import com.google.android.exoplayer2.video.VideoRendererEventListener;
import com.google.android.exoplayer2.video.VideoSize;
import com.google.android.exoplayer2.video.spherical.CameraMotionListener;
import com.google.android.exoplayer2.video.spherical.SphericalGLSurfaceView;
import com.google.android.exoplayer2.video.spherical.SphericalGLSurfaceView$VideoSurfaceListener;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeoutException;

final class ExoPlayerImpl
   extends BasePlayer
   implements ExoPlayer,
   ExoPlayer.AudioComponent,
   ExoPlayer.VideoComponent,
   ExoPlayer.TextComponent,
   ExoPlayer.DeviceComponent {
   private static final String TAG = "ExoPlayerImpl";
   private final AnalyticsCollector analyticsCollector;
   private final Context applicationContext;
   private final Looper applicationLooper;
   private AudioAttributes audioAttributes;
   private final AudioBecomingNoisyManager audioBecomingNoisyManager;
   private DecoderCounters audioDecoderCounters;
   private final AudioFocusManager audioFocusManager;
   private Format audioFormat;
   private final CopyOnWriteArraySet<ExoPlayer.AudioOffloadListener> audioOffloadListeners;
   private int audioSessionId;
   private Player.Commands availableCommands;
   private final BandwidthMeter bandwidthMeter;
   private CameraMotionListener cameraMotionListener;
   private final Clock clock;
   private final ExoPlayerImpl.ComponentListener componentListener;
   private final ConditionVariable constructorFinished;
   private List<Cue> currentCues;
   private final long detachSurfaceTimeoutMs;
   private DeviceInfo deviceInfo;
   final TrackSelectorResult emptyTrackSelectorResult;
   private boolean foregroundMode;
   private final ExoPlayerImpl.FrameMetadataListener frameMetadataListener;
   private boolean hasNotifiedFullWrongThreadWarning;
   private final ExoPlayerImplInternal internalPlayer;
   private boolean isPriorityTaskManagerRegistered;
   private AudioTrack keepSessionIdAudioTrack;
   private final ListenerSet<Player.Listener> listeners;
   private int maskingPeriodIndex;
   private int maskingWindowIndex;
   private long maskingWindowPositionMs;
   private MediaMetadata mediaMetadata;
   private final MediaSource.Factory mediaSourceFactory;
   private final List<ExoPlayerImpl.MediaSourceHolderSnapshot> mediaSourceHolderSnapshots;
   private Surface ownedSurface;
   private boolean pauseAtEndOfMediaItems;
   private boolean pendingDiscontinuity;
   private int pendingDiscontinuityReason;
   private int pendingOperationAcks;
   private int pendingPlayWhenReadyChangeReason;
   private final Timeline.Period period;
   final Player.Commands permanentAvailableCommands;
   private PlaybackInfo playbackInfo;
   private final HandlerWrapper playbackInfoUpdateHandler;
   private final ExoPlayerImplInternal.PlaybackInfoUpdateListener playbackInfoUpdateListener;
   private boolean playerReleased;
   private MediaMetadata playlistMetadata;
   private PriorityTaskManager priorityTaskManager;
   private final Renderer[] renderers;
   private int repeatMode;
   private final long seekBackIncrementMs;
   private final long seekForwardIncrementMs;
   private SeekParameters seekParameters;
   private boolean shuffleModeEnabled;
   private ShuffleOrder shuffleOrder;
   private boolean skipSilenceEnabled;
   private SphericalGLSurfaceView sphericalGLSurfaceView;
   private MediaMetadata staticAndDynamicMediaMetadata;
   private final StreamVolumeManager streamVolumeManager;
   private int surfaceHeight;
   private SurfaceHolder surfaceHolder;
   private boolean surfaceHolderSurfaceIsVideoOutput;
   private int surfaceWidth;
   private TextureView textureView;
   private boolean throwsWhenUsingWrongThread;
   private final TrackSelector trackSelector;
   private final boolean useLazyPreparation;
   private int videoChangeFrameRateStrategy;
   private DecoderCounters videoDecoderCounters;
   private Format videoFormat;
   private VideoFrameMetadataListener videoFrameMetadataListener;
   private Object videoOutput;
   private int videoScalingMode;
   private VideoSize videoSize;
   private float volume;
   private final WakeLockManager wakeLockManager;
   private final WifiLockManager wifiLockManager;
   private final Player wrappingPlayer;

   static {
      ExoPlayerLibraryInfo.registerModule("goog.exo.exoplayer");
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public ExoPlayerImpl(ExoPlayer.Builder var1, Player var2) {
      ConditionVariable var6 = new ConditionVariable();
      this.constructorFinished = var6;

      label961: {
         Throwable var10000;
         label966: {
            boolean var5;
            AnalyticsCollector var12;
            Context var13;
            Renderer[] var15;
            ExoPlayerImpl.FrameMetadataListener var160;
            Handler var161;
            ExoPlayerImpl.ComponentListener var164;
            label959: {
               label958: {
                  try {
                     String var7 = Integer.toHexString(System.identityHashCode(this));
                     String var9 = Util.DEVICE_DEBUG_INFO;
                     int var3 = String.valueOf(var7).length();
                     int var4 = String.valueOf(var9).length();
                     StringBuilder var8 = new StringBuilder(var3 + 30 + var4);
                     var8.append("Init ");
                     var8.append(var7);
                     var8.append(" [");
                     var8.append("ExoPlayerLib/2.17.1");
                     var8.append("] [");
                     var8.append(var9);
                     var8.append("]");
                     Log.i("ExoPlayerImpl", var8.toString());
                     var13 = var1.context.getApplicationContext();
                     this.applicationContext = var13;
                     var12 = (AnalyticsCollector)var1.analyticsCollectorFunction.apply(var1.clock);
                     this.analyticsCollector = var12;
                     this.priorityTaskManager = var1.priorityTaskManager;
                     this.audioAttributes = var1.audioAttributes;
                     this.videoScalingMode = var1.videoScalingMode;
                     this.videoChangeFrameRateStrategy = var1.videoChangeFrameRateStrategy;
                     this.skipSilenceEnabled = var1.skipSilenceEnabled;
                     this.detachSurfaceTimeoutMs = var1.detachSurfaceTimeoutMs;
                     var164 = new ExoPlayerImpl.ComponentListener(this);
                     this.componentListener = var164;
                     var160 = new ExoPlayerImpl.FrameMetadataListener();
                     this.frameMetadataListener = var160;
                     var161 = new Handler(var1.looper);
                     var15 = ((RenderersFactory)var1.renderersFactorySupplier.get()).createRenderers(var161, var164, var164, var164, var164);
                     this.renderers = var15;
                     if (var15.length > 0) {
                        break label958;
                     }
                  } catch (Throwable var151) {
                     var10000 = var151;
                     boolean var10001 = false;
                     break label966;
                  }

                  var5 = false;
                  break label959;
               }

               var5 = true;
            }

            Looper var10;
            BandwidthMeter var11;
            TrackSelector var14;
            Clock var16;
            try {
               Assertions.checkState(var5);
               var14 = (TrackSelector)var1.trackSelectorSupplier.get();
               this.trackSelector = var14;
               this.mediaSourceFactory = (MediaSource.Factory)var1.mediaSourceFactorySupplier.get();
               var11 = (BandwidthMeter)var1.bandwidthMeterSupplier.get();
               this.bandwidthMeter = var11;
               this.useLazyPreparation = var1.useLazyPreparation;
               this.seekParameters = var1.seekParameters;
               this.seekBackIncrementMs = var1.seekBackIncrementMs;
               this.seekForwardIncrementMs = var1.seekForwardIncrementMs;
               this.pauseAtEndOfMediaItems = var1.pauseAtEndOfMediaItems;
               var10 = var1.looper;
               this.applicationLooper = var10;
               var16 = var1.clock;
               this.clock = var16;
            } catch (Throwable var150) {
               var10000 = var150;
               boolean var175 = false;
               break label966;
            }

            if (var2 == null) {
               var2 = this;
            }

            TrackSelectorResult var169;
            ExoPlayerImpl$$ExternalSyntheticLambda0 var173;
            label946: {
               try {
                  this.wrappingPlayer = (Player)var2;
                  ExoPlayerImpl$$ExternalSyntheticLambda20 var18 = new ExoPlayerImpl$$ExternalSyntheticLambda20(this);
                  ListenerSet var17 = new ListenerSet(var10, var16, var18);
                  this.listeners = var17;
                  CopyOnWriteArraySet var166 = new CopyOnWriteArraySet();
                  this.audioOffloadListeners = var166;
                  ArrayList var167 = new ArrayList();
                  this.mediaSourceHolderSnapshots = var167;
                  ShuffleOrder.DefaultShuffleOrder var168 = new ShuffleOrder.DefaultShuffleOrder(0);
                  this.shuffleOrder = var168;
                  var169 = new TrackSelectorResult(new RendererConfiguration[var15.length], new ExoTrackSelection[var15.length], TracksInfo.EMPTY, null);
                  this.emptyTrackSelectorResult = var169;
                  Timeline.Period var170 = new Timeline.Period();
                  this.period = var170;
                  Player.Commands.Builder var171 = new Player.Commands.Builder();
                  Player.Commands var172 = var171.addAll(1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 20, 30, 21, 22, 23, 24, 25, 26, 27, 28)
                     .addIf(29, var14.isSetParametersSupported())
                     .build();
                  this.permanentAvailableCommands = var172;
                  Player.Commands.Builder var19 = new Player.Commands.Builder();
                  this.availableCommands = var19.addAll(var172).add(4).add(10).build();
                  this.playbackInfoUpdateHandler = var16.createHandler(var10, null);
                  var173 = new ExoPlayerImpl$$ExternalSyntheticLambda0(this);
                  this.playbackInfoUpdateListener = var173;
                  this.playbackInfo = PlaybackInfo.createDummy(var169);
                  var12.setPlayer((Player)var2, var10);
                  if (Util.SDK_INT < 31) {
                     var153 = new PlayerId();
                     break label946;
                  }
               } catch (Throwable var149) {
                  var10000 = var149;
                  boolean var176 = false;
                  break label966;
               }

               try {
                  var153 = ExoPlayerImpl.Api31.createPlayerId();
               } catch (Throwable var148) {
                  var10000 = var148;
                  boolean var177 = false;
                  break label966;
               }
            }

            ExoPlayerImplInternal var174;
            label935: {
               try {
                  var174 = new ExoPlayerImplInternal(
                     var15,
                     var14,
                     var169,
                     (LoadControl)var1.loadControlSupplier.get(),
                     var11,
                     this.repeatMode,
                     this.shuffleModeEnabled,
                     var12,
                     this.seekParameters,
                     var1.livePlaybackSpeedControl,
                     var1.releaseTimeoutMs,
                     this.pauseAtEndOfMediaItems,
                     var10,
                     var16,
                     var173,
                     var153
                  );
                  this.internalPlayer = var174;
                  this.volume = 1.0F;
                  this.repeatMode = 0;
                  this.mediaMetadata = MediaMetadata.EMPTY;
                  this.playlistMetadata = MediaMetadata.EMPTY;
                  this.staticAndDynamicMediaMetadata = MediaMetadata.EMPTY;
                  this.maskingWindowIndex = -1;
                  if (Util.SDK_INT < 21) {
                     this.audioSessionId = this.initializeKeepSessionIdAudioTrack(0);
                     break label935;
                  }
               } catch (Throwable var147) {
                  var10000 = var147;
                  boolean var178 = false;
                  break label966;
               }

               try {
                  this.audioSessionId = Util.generateAudioSessionIdV21(var13);
               } catch (Throwable var146) {
                  var10000 = var146;
                  boolean var179 = false;
                  break label966;
               }
            }

            try {
               this.currentCues = ImmutableList.of();
               this.throwsWhenUsingWrongThread = true;
               this.addListener(var12);
               Handler var154 = new Handler(var10);
               var11.addEventListener(var154, var12);
               this.addAudioOffloadListener(var164);
               if (var1.foregroundModeTimeoutMs > 0L) {
                  var174.experimentalSetForegroundModeTimeoutMs(var1.foregroundModeTimeoutMs);
               }
            } catch (Throwable var145) {
               var10000 = var145;
               boolean var180 = false;
               break label966;
            }

            label921: {
               try {
                  AudioBecomingNoisyManager var155 = new AudioBecomingNoisyManager(var1.context, var161, var164);
                  this.audioBecomingNoisyManager = var155;
                  var155.setEnabled(var1.handleAudioBecomingNoisy);
                  var165 = new AudioFocusManager(var1.context, var161, var164);
                  this.audioFocusManager = var165;
                  if (var1.handleAudioFocus) {
                     var156 = this.audioAttributes;
                     break label921;
                  }
               } catch (Throwable var144) {
                  var10000 = var144;
                  boolean var181 = false;
                  break label966;
               }

               var156 = null;
            }

            label912: {
               label911: {
                  try {
                     var165.setAudioAttributes(var156);
                     var157 = new StreamVolumeManager(var1.context, var161, var164);
                     this.streamVolumeManager = var157;
                     var157.setStreamType(Util.getStreamTypeForAudioUsage(this.audioAttributes.usage));
                     var162 = new WakeLockManager(var1.context);
                     this.wakeLockManager = var162;
                     if (var1.wakeMode != 0) {
                        break label911;
                     }
                  } catch (Throwable var143) {
                     var10000 = var143;
                     boolean var182 = false;
                     break label966;
                  }

                  var5 = false;
                  break label912;
               }

               var5 = true;
            }

            label904: {
               label903: {
                  try {
                     var162.setEnabled(var5);
                     var163 = new WifiLockManager(var1.context);
                     this.wifiLockManager = var163;
                     if (var1.wakeMode == 2) {
                        break label903;
                     }
                  } catch (Throwable var142) {
                     var10000 = var142;
                     boolean var183 = false;
                     break label966;
                  }

                  var5 = false;
                  break label904;
               }

               var5 = true;
            }

            label897:
            try {
               var163.setEnabled(var5);
               this.deviceInfo = createDeviceInfo(var157);
               this.videoSize = VideoSize.UNKNOWN;
               this.sendRendererMessage(1, 10, this.audioSessionId);
               this.sendRendererMessage(2, 10, this.audioSessionId);
               this.sendRendererMessage(1, 3, this.audioAttributes);
               this.sendRendererMessage(2, 4, this.videoScalingMode);
               this.sendRendererMessage(2, 5, this.videoChangeFrameRateStrategy);
               this.sendRendererMessage(1, 9, this.skipSilenceEnabled);
               this.sendRendererMessage(2, 7, var160);
               this.sendRendererMessage(6, 8, var160);
               break label961;
            } catch (Throwable var141) {
               var10000 = var141;
               boolean var184 = false;
               break label897;
            }
         }

         Throwable var152 = var10000;
         this.constructorFinished.open();
         throw var152;
      }

      var6.open();
   }

   private List<MediaSourceList.MediaSourceHolder> addMediaSourceHolders(int var1, List<MediaSource> var2) {
      ArrayList var4 = new ArrayList();

      for (int var3 = 0; var3 < var2.size(); var3++) {
         MediaSourceList.MediaSourceHolder var5 = new MediaSourceList.MediaSourceHolder((MediaSource)var2.get(var3), this.useLazyPreparation);
         var4.add(var5);
         this.mediaSourceHolderSnapshots.add(var3 + var1, new ExoPlayerImpl.MediaSourceHolderSnapshot(var5.uid, var5.mediaSource.getTimeline()));
      }

      this.shuffleOrder = this.shuffleOrder.cloneAndInsert(var1, var4.size());
      return var4;
   }

   private MediaMetadata buildUpdatedMediaMetadata() {
      Timeline var1 = this.getCurrentTimeline();
      if (var1.isEmpty()) {
         return this.staticAndDynamicMediaMetadata;
      } else {
         MediaItem var2 = var1.getWindow(this.getCurrentMediaItemIndex(), this.window).mediaItem;
         return this.staticAndDynamicMediaMetadata.buildUpon().populate(var2.mediaMetadata).build();
      }
   }

   private static DeviceInfo createDeviceInfo(StreamVolumeManager var0) {
      return new DeviceInfo(0, var0.getMinVolume(), var0.getMaxVolume());
   }

   private Timeline createMaskingTimeline() {
      return new PlaylistTimeline(this.mediaSourceHolderSnapshots, this.shuffleOrder);
   }

   private List<MediaSource> createMediaSources(List<MediaItem> var1) {
      ArrayList var3 = new ArrayList();

      for (int var2 = 0; var2 < var1.size(); var2++) {
         var3.add(this.mediaSourceFactory.createMediaSource((MediaItem)var1.get(var2)));
      }

      return var3;
   }

   private PlayerMessage createMessageInternal(PlayerMessage.Target var1) {
      int var2 = this.getCurrentWindowIndexInternal();
      ExoPlayerImplInternal var3 = this.internalPlayer;
      Timeline var4 = this.playbackInfo.timeline;
      if (var2 == -1) {
         var2 = 0;
      }

      return new PlayerMessage(var3, var1, var4, var2, this.clock, this.internalPlayer.getPlaybackLooper());
   }

   private Pair<Boolean, Integer> evaluateMediaItemTransitionReason(PlaybackInfo var1, PlaybackInfo var2, boolean var3, int var4, boolean var5) {
      Timeline var12 = var2.timeline;
      Timeline var9 = var1.timeline;
      boolean var7 = var9.isEmpty();
      Integer var11 = -1;
      Boolean var10 = false;
      if (var7 && var12.isEmpty()) {
         return new Pair(var10, var11);
      } else {
         var7 = var9.isEmpty();
         boolean var8 = var12.isEmpty();
         byte var6 = 3;
         if (var7 != var8) {
            return new Pair(true, 3);
         } else if (var12.getWindow(var12.getPeriodByUid(var2.periodId.periodUid, this.period).windowIndex, this.window)
            .uid
            .equals(var9.getWindow(var9.getPeriodByUid(var1.periodId.periodUid, this.period).windowIndex, this.window).uid)) {
            return var3 && var4 == 0 && var2.periodId.windowSequenceNumber < var1.periodId.windowSequenceNumber ? new Pair(true, 0) : new Pair(var10, var11);
         } else {
            byte var13;
            if (var3 && var4 == 0) {
               var13 = 1;
            } else if (var3 && var4 == 1) {
               var13 = 2;
            } else {
               if (!var5) {
                  throw new IllegalStateException();
               }

               var13 = var6;
            }

            return new Pair(true, Integer.valueOf(var13));
         }
      }
   }

   private long getCurrentPositionUsInternal(PlaybackInfo var1) {
      if (var1.timeline.isEmpty()) {
         return Util.msToUs(this.maskingWindowPositionMs);
      } else {
         return var1.periodId.isAd() ? var1.positionUs : this.periodPositionUsToWindowPositionUs(var1.timeline, var1.periodId, var1.positionUs);
      }
   }

   private int getCurrentWindowIndexInternal() {
      return this.playbackInfo.timeline.isEmpty()
         ? this.maskingWindowIndex
         : this.playbackInfo.timeline.getPeriodByUid(this.playbackInfo.periodId.periodUid, this.period).windowIndex;
   }

   private Pair<Object, Long> getPeriodPositionUsAfterTimelineChanged(Timeline var1, Timeline var2) {
      long var5 = this.getContentPosition();
      boolean var7 = var1.isEmpty();
      int var4 = -1;
      if (!var7 && !var2.isEmpty()) {
         int var11 = this.getCurrentMediaItemIndex();
         Pair var8 = var1.getPeriodPositionUs(this.window, this.period, var11, Util.msToUs(var5));
         Object var9 = ((Pair)Util.castNonNull(var8)).first;
         if (var2.getIndexOfPeriod(var9) != -1) {
            return var8;
         } else {
            Object var10 = ExoPlayerImplInternal.resolveSubsequentPeriod(this.window, this.period, this.repeatMode, this.shuffleModeEnabled, var9, var1, var2);
            if (var10 != null) {
               var2.getPeriodByUid(var10, this.period);
               return this.maskWindowPositionMsOrGetPeriodPositionUs(
                  var2, this.period.windowIndex, var2.getWindow(this.period.windowIndex, this.window).getDefaultPositionMs()
               );
            } else {
               return this.maskWindowPositionMsOrGetPeriodPositionUs(var2, -1, -9223372036854775807L);
            }
         }
      } else {
         boolean var3;
         if (!var1.isEmpty() && var2.isEmpty()) {
            var3 = true;
         } else {
            var3 = false;
         }

         if (!var3) {
            var4 = this.getCurrentWindowIndexInternal();
         }

         if (var3) {
            var5 = -9223372036854775807L;
         }

         return this.maskWindowPositionMsOrGetPeriodPositionUs(var2, var4, var5);
      }
   }

   private static int getPlayWhenReadyChangeReason(boolean var0, int var1) {
      byte var3 = 1;
      byte var2 = var3;
      if (var0) {
         var2 = var3;
         if (var1 != 1) {
            var2 = 2;
         }
      }

      return var2;
   }

   private Player.PositionInfo getPositionInfo(long var1) {
      int var4 = this.getCurrentMediaItemIndex();
      boolean var7 = this.playbackInfo.timeline.isEmpty();
      Object var10 = null;
      int var3;
      MediaItem var8;
      Object var9;
      if (!var7) {
         var9 = this.playbackInfo.periodId.periodUid;
         this.playbackInfo.timeline.getPeriodByUid(var9, this.period);
         var3 = this.playbackInfo.timeline.getIndexOfPeriod(var9);
         var10 = this.playbackInfo.timeline.getWindow(var4, this.window).uid;
         var8 = this.window.mediaItem;
      } else {
         var8 = null;
         var9 = null;
         var3 = -1;
      }

      long var5 = Util.usToMs(var1);
      if (this.playbackInfo.periodId.isAd()) {
         var1 = Util.usToMs(getRequestedContentPositionUs(this.playbackInfo));
      } else {
         var1 = var5;
      }

      return new Player.PositionInfo(
         var10, var4, var8, var9, var3, var5, var1, this.playbackInfo.periodId.adGroupIndex, this.playbackInfo.periodId.adIndexInAdGroup
      );
   }

   private Player.PositionInfo getPreviousPositionInfo(int var1, PlaybackInfo var2, int var3) {
      Timeline.Period var12 = new Timeline.Period();
      int var4;
      Object var9;
      Object var10;
      MediaItem var11;
      if (!var2.timeline.isEmpty()) {
         var9 = var2.periodId.periodUid;
         var2.timeline.getPeriodByUid(var9, var12);
         var3 = var12.windowIndex;
         var4 = var2.timeline.getIndexOfPeriod(var9);
         var10 = var2.timeline.getWindow(var3, this.window).uid;
         var11 = this.window.mediaItem;
      } else {
         var10 = null;
         var11 = null;
         var9 = var11;
         var4 = -1;
      }

      long var5;
      if (var1 == 0) {
         if (var2.periodId.isAd()) {
            var5 = var12.getAdDurationUs(var2.periodId.adGroupIndex, var2.periodId.adIndexInAdGroup);
            long var7 = getRequestedContentPositionUs(var2);
            return new Player.PositionInfo(
               var10, var3, var11, var9, var4, Util.usToMs(var5), Util.usToMs(var7), var2.periodId.adGroupIndex, var2.periodId.adIndexInAdGroup
            );
         }

         if (var2.periodId.nextAdGroupIndex != -1) {
            var5 = getRequestedContentPositionUs(this.playbackInfo);
         } else {
            var5 = var12.positionInWindowUs + var12.durationUs;
         }
      } else {
         if (var2.periodId.isAd()) {
            var5 = var2.positionUs;
            long var15 = getRequestedContentPositionUs(var2);
            return new Player.PositionInfo(
               var10, var3, var11, var9, var4, Util.usToMs(var5), Util.usToMs(var15), var2.periodId.adGroupIndex, var2.periodId.adIndexInAdGroup
            );
         }

         var5 = var12.positionInWindowUs + var2.positionUs;
      }

      return new Player.PositionInfo(
         var10, var3, var11, var9, var4, Util.usToMs(var5), Util.usToMs(var5), var2.periodId.adGroupIndex, var2.periodId.adIndexInAdGroup
      );
   }

   private static long getRequestedContentPositionUs(PlaybackInfo var0) {
      Timeline.Window var3 = new Timeline.Window();
      Timeline.Period var4 = new Timeline.Period();
      var0.timeline.getPeriodByUid(var0.periodId.periodUid, var4);
      long var1;
      if (var0.requestedContentPositionUs == -9223372036854775807L) {
         var1 = var0.timeline.getWindow(var4.windowIndex, var3).getDefaultPositionUs();
      } else {
         var1 = var4.getPositionInWindowUs() + var0.requestedContentPositionUs;
      }

      return var1;
   }

   private void handlePlaybackInfo(ExoPlayerImplInternal.PlaybackInfoUpdate var1) {
      this.pendingOperationAcks = this.pendingOperationAcks - var1.operationAcks;
      boolean var3 = var1.positionDiscontinuity;
      boolean var4 = true;
      if (var3) {
         this.pendingDiscontinuityReason = var1.discontinuityReason;
         this.pendingDiscontinuity = true;
      }

      if (var1.hasPlayWhenReadyChangeReason) {
         this.pendingPlayWhenReadyChangeReason = var1.playWhenReadyChangeReason;
      }

      if (this.pendingOperationAcks == 0) {
         Timeline var7 = var1.playbackInfo.timeline;
         if (!this.playbackInfo.timeline.isEmpty() && var7.isEmpty()) {
            this.maskingWindowIndex = -1;
            this.maskingWindowPositionMs = 0L;
            this.maskingPeriodIndex = 0;
         }

         if (!var7.isEmpty()) {
            List var8 = ((PlaylistTimeline)var7).getChildTimelines();
            if (var8.size() == this.mediaSourceHolderSnapshots.size()) {
               var3 = true;
            } else {
               var3 = false;
            }

            Assertions.checkState(var3);

            for (int var2 = 0; var2 < var8.size(); var2++) {
               this.mediaSourceHolderSnapshots.get(var2).timeline = (Timeline)var8.get(var2);
            }
         }

         long var5 = -9223372036854775807L;
         if (this.pendingDiscontinuity) {
            var3 = var4;
            if (var1.playbackInfo.periodId.equals(this.playbackInfo.periodId)) {
               if (var1.playbackInfo.discontinuityStartPositionUs != this.playbackInfo.positionUs) {
                  var3 = var4;
               } else {
                  var3 = false;
               }
            }

            if (var3) {
               if (!var7.isEmpty() && !var1.playbackInfo.periodId.isAd()) {
                  var5 = this.periodPositionUsToWindowPositionUs(var7, var1.playbackInfo.periodId, var1.playbackInfo.discontinuityStartPositionUs);
               } else {
                  var5 = var1.playbackInfo.discontinuityStartPositionUs;
               }
            }
         } else {
            var5 = -9223372036854775807L;
            var3 = false;
         }

         this.pendingDiscontinuity = false;
         this.updatePlaybackInfo(var1.playbackInfo, 1, this.pendingPlayWhenReadyChangeReason, false, var3, this.pendingDiscontinuityReason, var5, -1);
      }
   }

   private int initializeKeepSessionIdAudioTrack(int var1) {
      AudioTrack var2 = this.keepSessionIdAudioTrack;
      if (var2 != null && var2.getAudioSessionId() != var1) {
         this.keepSessionIdAudioTrack.release();
         this.keepSessionIdAudioTrack = null;
      }

      if (this.keepSessionIdAudioTrack == null) {
         this.keepSessionIdAudioTrack = new AudioTrack(3, 4000, 4, 2, 2, 0, var1);
      }

      return this.keepSessionIdAudioTrack.getAudioSessionId();
   }

   private static boolean isPlaying(PlaybackInfo var0) {
      boolean var1;
      if (var0.playbackState == 3 && var0.playWhenReady && var0.playbackSuppressionReason == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private PlaybackInfo maskTimelineAndPosition(PlaybackInfo var1, Timeline var2, Pair<Object, Long> var3) {
      boolean var12;
      if (!var2.isEmpty() && var3 == null) {
         var12 = false;
      } else {
         var12 = true;
      }

      Assertions.checkArgument(var12);
      Timeline var15 = var1.timeline;
      PlaybackInfo var14 = var1.copyWithTimeline(var2);
      if (var2.isEmpty()) {
         MediaSource.MediaPeriodId var19 = PlaybackInfo.getDummyPeriodForEmptyTimeline();
         long var26 = Util.msToUs(this.maskingWindowPositionMs);
         var1 = var14.copyWithNewPosition(var19, var26, var26, var26, 0L, TrackGroupArray.EMPTY, this.emptyTrackSelectorResult, ImmutableList.of())
            .copyWithLoadingMediaPeriodId(var19);
         var1.bufferedPositionUs = var1.positionUs;
         return var1;
      } else {
         PlaybackInfo var16 = (PlaybackInfo)var14.periodId.periodUid;
         boolean var5 = var16.equals(((Pair)Util.castNonNull(var3)).first) ^ true;
         MediaSource.MediaPeriodId var13;
         if (var5) {
            var13 = new MediaSource.MediaPeriodId(var3.first);
         } else {
            var13 = var14.periodId;
         }

         long var10 = (Long)var3.second;
         long var8 = Util.msToUs(this.getContentPosition());
         long var6 = var8;
         if (!var15.isEmpty()) {
            var6 = var8 - var15.getPeriodByUid(var16, this.period).getPositionInWindowUs();
         }

         if (!var5) {
            long var28;
            int var4 = (var28 = var10 - var6) == 0L ? 0 : (var28 < 0L ? -1 : 1);
            if (var4 >= 0) {
               if (var4 == 0) {
                  var4 = var2.getIndexOfPeriod(var14.loadingMediaPeriodId.periodUid);
                  if (var4 != -1 && var2.getPeriod(var4, this.period).windowIndex == var2.getPeriodByUid(var13.periodUid, this.period).windowIndex) {
                     return var14;
                  }

                  var2.getPeriodByUid(var13.periodUid, this.period);
                  if (var13.isAd()) {
                     var6 = this.period.getAdDurationUs(var13.adGroupIndex, var13.adIndexInAdGroup);
                  } else {
                     var6 = this.period.durationUs;
                  }

                  var16 = var14.copyWithNewPosition(
                        var13,
                        var14.positionUs,
                        var14.positionUs,
                        var14.discontinuityStartPositionUs,
                        var6 - var14.positionUs,
                        var14.trackGroups,
                        var14.trackSelectorResult,
                        var14.staticMetadata
                     )
                     .copyWithLoadingMediaPeriodId(var13);
                  var16.bufferedPositionUs = var6;
               } else {
                  Assertions.checkState(var13.isAd() ^ true);
                  var8 = Math.max(0L, var14.totalBufferedDurationUs - (var10 - var6));
                  var6 = var14.bufferedPositionUs;
                  if (var14.loadingMediaPeriodId.equals(var14.periodId)) {
                     var6 = var10 + var8;
                  }

                  var16 = var14.copyWithNewPosition(var13, var10, var10, var10, var8, var14.trackGroups, var14.trackSelectorResult, var14.staticMetadata);
                  var16.bufferedPositionUs = var6;
               }

               return var16;
            }
         }

         Assertions.checkState(var13.isAd() ^ true);
         TrackGroupArray var17;
         if (var5) {
            var17 = TrackGroupArray.EMPTY;
         } else {
            var17 = var14.trackGroups;
         }

         TrackSelectorResult var21;
         if (var5) {
            var21 = this.emptyTrackSelectorResult;
         } else {
            var21 = var14.trackSelectorResult;
         }

         Object var22;
         if (var5) {
            var22 = ImmutableList.of();
         } else {
            var22 = var14.staticMetadata;
         }

         var16 = var14.copyWithNewPosition(var13, var10, var10, var10, 0L, var17, var21, (List<Metadata>)var22).copyWithLoadingMediaPeriodId(var13);
         var16.bufferedPositionUs = var10;
         return var16;
      }
   }

   private Pair<Object, Long> maskWindowPositionMsOrGetPeriodPositionUs(Timeline var1, int var2, long var3) {
      if (var1.isEmpty()) {
         this.maskingWindowIndex = var2;
         long var6 = var3;
         if (var3 == -9223372036854775807L) {
            var6 = 0L;
         }

         this.maskingWindowPositionMs = var6;
         this.maskingPeriodIndex = 0;
         return null;
      } else if (var2 != -1 && var2 < var1.getWindowCount()) {
         return var1.getPeriodPositionUs(this.window, this.period, var2, Util.msToUs(var3));
      } else {
         int var5 = var1.getFirstWindowIndex(this.shuffleModeEnabled);
         var3 = var1.getWindow(var5, this.window).getDefaultPositionMs();
         return var1.getPeriodPositionUs(this.window, this.period, var5, Util.msToUs(var3));
      }
   }

   private void maybeNotifySurfaceSizeChanged(int var1, int var2) {
      if (var1 != this.surfaceWidth || var2 != this.surfaceHeight) {
         this.surfaceWidth = var1;
         this.surfaceHeight = var2;
         this.listeners.sendEvent(24, new ExoPlayerImpl$$ExternalSyntheticLambda24(var1, var2));
      }
   }

   private long periodPositionUsToWindowPositionUs(Timeline var1, MediaSource.MediaPeriodId var2, long var3) {
      var1.getPeriodByUid(var2.periodUid, this.period);
      return var3 + this.period.getPositionInWindowUs();
   }

   private PlaybackInfo removeMediaItemsInternal(int var1, int var2) {
      boolean var4 = false;
      boolean var7;
      if (var1 >= 0 && var2 >= var1 && var2 <= this.mediaSourceHolderSnapshots.size()) {
         var7 = true;
      } else {
         var7 = false;
      }

      Assertions.checkArgument(var7);
      int var5 = this.getCurrentMediaItemIndex();
      Timeline var8 = this.getCurrentTimeline();
      int var6 = this.mediaSourceHolderSnapshots.size();
      this.pendingOperationAcks++;
      this.removeMediaSourceHolders(var1, var2);
      Timeline var9 = this.createMaskingTimeline();
      PlaybackInfo var11 = this.maskTimelineAndPosition(this.playbackInfo, var9, this.getPeriodPositionUsAfterTimelineChanged(var8, var9));
      boolean var3 = var4;
      if (var11.playbackState != 1) {
         var3 = var4;
         if (var11.playbackState != 4) {
            var3 = var4;
            if (var1 < var2) {
               var3 = var4;
               if (var2 == var6) {
                  var3 = var4;
                  if (var5 >= var11.timeline.getWindowCount()) {
                     var3 = true;
                  }
               }
            }
         }
      }

      PlaybackInfo var10 = var11;
      if (var3) {
         var10 = var11.copyWithPlaybackState(4);
      }

      this.internalPlayer.removeMediaSources(var1, var2, this.shuffleOrder);
      return var10;
   }

   private void removeMediaSourceHolders(int var1, int var2) {
      for (int var3 = var2 - 1; var3 >= var1; var3--) {
         this.mediaSourceHolderSnapshots.remove(var3);
      }

      this.shuffleOrder = this.shuffleOrder.cloneAndRemove(var1, var2);
   }

   private void removeSurfaceCallbacks() {
      if (this.sphericalGLSurfaceView != null) {
         this.createMessageInternal(this.frameMetadataListener).setType(10000).setPayload(null).send();
         this.sphericalGLSurfaceView.removeVideoSurfaceListener(this.componentListener);
         this.sphericalGLSurfaceView = null;
      }

      TextureView var1 = this.textureView;
      if (var1 != null) {
         if (var1.getSurfaceTextureListener() != this.componentListener) {
            Log.w("ExoPlayerImpl", "SurfaceTextureListener already unset or replaced.");
         } else {
            this.textureView.setSurfaceTextureListener(null);
         }

         this.textureView = null;
      }

      SurfaceHolder var2 = this.surfaceHolder;
      if (var2 != null) {
         var2.removeCallback(this.componentListener);
         this.surfaceHolder = null;
      }
   }

   private void sendRendererMessage(int var1, int var2, Object var3) {
      for (Renderer var7 : this.renderers) {
         if (var7.getTrackType() == var1) {
            this.createMessageInternal(var7).setType(var2).setPayload(var3).send();
         }
      }
   }

   private void sendVolumeToRenderers() {
      this.sendRendererMessage(1, 2, this.volume * this.audioFocusManager.getVolumeMultiplier());
   }

   private void setMediaSourcesInternal(List<MediaSource> var1, int var2, long var3, boolean var5) {
      int var6 = this.getCurrentWindowIndexInternal();
      long var8 = this.getCurrentPosition();
      int var7 = this.pendingOperationAcks;
      boolean var10 = true;
      this.pendingOperationAcks = var7 + 1;
      if (!this.mediaSourceHolderSnapshots.isEmpty()) {
         this.removeMediaSourceHolders(0, this.mediaSourceHolderSnapshots.size());
      }

      var1 = this.addMediaSourceHolders(0, var1);
      Timeline var11 = this.createMaskingTimeline();
      if (!var11.isEmpty() && var2 >= var11.getWindowCount()) {
         throw new IllegalSeekPositionException(var11, var2, var3);
      } else {
         if (var5) {
            var2 = var11.getFirstWindowIndex(this.shuffleModeEnabled);
            var3 = -9223372036854775807L;
         } else if (var2 == -1) {
            var2 = var6;
            var3 = var8;
         }

         PlaybackInfo var12 = this.maskTimelineAndPosition(this.playbackInfo, var11, this.maskWindowPositionMsOrGetPeriodPositionUs(var11, var2, var3));
         var7 = var12.playbackState;
         var6 = var7;
         if (var2 != -1) {
            var6 = var7;
            if (var12.playbackState != 1) {
               if (!var11.isEmpty() && var2 < var11.getWindowCount()) {
                  var6 = 2;
               } else {
                  var6 = 4;
               }
            }
         }

         PlaybackInfo var17 = var12.copyWithPlaybackState(var6);
         this.internalPlayer.setMediaSources(var1, var2, Util.msToUs(var3), this.shuffleOrder);
         if (!this.playbackInfo.periodId.periodUid.equals(var17.periodId.periodUid) && !this.playbackInfo.timeline.isEmpty()) {
            var5 = var10;
         } else {
            var5 = false;
         }

         this.updatePlaybackInfo(var17, 0, 1, false, var5, 4, this.getCurrentPositionUsInternal(var17), -1);
      }
   }

   private void setNonVideoOutputSurfaceHolderInternal(SurfaceHolder var1) {
      this.surfaceHolderSurfaceIsVideoOutput = false;
      this.surfaceHolder = var1;
      var1.addCallback(this.componentListener);
      Surface var2 = this.surfaceHolder.getSurface();
      if (var2 != null && var2.isValid()) {
         Rect var3 = this.surfaceHolder.getSurfaceFrame();
         this.maybeNotifySurfaceSizeChanged(var3.width(), var3.height());
      } else {
         this.maybeNotifySurfaceSizeChanged(0, 0);
      }
   }

   private void setSurfaceTextureInternal(SurfaceTexture var1) {
      Surface var2 = new Surface(var1);
      this.setVideoOutputInternal(var2);
      this.ownedSurface = var2;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private void setVideoOutputInternal(Object var1) {
      ArrayList var5 = new ArrayList();
      Renderer[] var6 = this.renderers;
      int var4 = var6.length;
      int var2 = 0;

      while (true) {
         boolean var3 = true;
         if (var2 >= var4) {
            var6 = (Renderer[])this.videoOutput;
            if (var6 != null && var6 != var1) {
               label52: {
                  label51: {
                     label50: {
                        label49: {
                           try {
                              var14 = var5.iterator();
                           } catch (InterruptedException var10) {
                              boolean var18 = false;
                              break label49;
                           } catch (TimeoutException var11) {
                              boolean var10001 = false;
                              break label50;
                           }

                           while (true) {
                              try {
                                 if (!var14.hasNext()) {
                                    break label51;
                                 }

                                 ((PlayerMessage)var14.next()).blockUntilDelivered(this.detachSurfaceTimeoutMs);
                              } catch (InterruptedException var8) {
                                 boolean var20 = false;
                                 break;
                              } catch (TimeoutException var9) {
                                 boolean var19 = false;
                                 break label50;
                              }
                           }
                        }

                        Thread.currentThread().interrupt();
                        break label51;
                     }

                     var12 = var3;
                     break label52;
                  }

                  var12 = false;
               }

               var6 = (Renderer[])this.videoOutput;
               Surface var15 = this.ownedSurface;
               var3 = var12;
               if (var6 == var15) {
                  var15.release();
                  this.ownedSurface = null;
                  var3 = var12;
               }
            } else {
               var3 = false;
            }

            this.videoOutput = var1;
            if (var3) {
               this.stopInternal(false, ExoPlaybackException.createForUnexpected(new ExoTimeoutException(3), 1003));
            }

            return;
         }

         Renderer var7 = var6[var2];
         if (var7.getTrackType() == 2) {
            var5.add(this.createMessageInternal(var7).setType(1).setPayload(var1).send());
         }

         var2++;
      }
   }

   private void stopInternal(boolean var1, ExoPlaybackException var2) {
      PlaybackInfo var3;
      if (var1) {
         var3 = this.removeMediaItemsInternal(0, this.mediaSourceHolderSnapshots.size()).copyWithPlaybackError(null);
      } else {
         PlaybackInfo var6 = this.playbackInfo;
         var3 = var6.copyWithLoadingMediaPeriodId(var6.periodId);
         var3.bufferedPositionUs = var3.positionUs;
         var3.totalBufferedDurationUs = 0L;
      }

      PlaybackInfo var4 = var3.copyWithPlaybackState(1);
      var3 = var4;
      if (var2 != null) {
         var3 = var4.copyWithPlaybackError(var2);
      }

      this.pendingOperationAcks++;
      this.internalPlayer.stop();
      if (var3.timeline.isEmpty() && !this.playbackInfo.timeline.isEmpty()) {
         var1 = true;
      } else {
         var1 = false;
      }

      this.updatePlaybackInfo(var3, 0, 1, false, var1, 4, this.getCurrentPositionUsInternal(var3), -1);
   }

   private void updateAvailableCommands() {
      Player.Commands var1 = this.availableCommands;
      Player.Commands var2 = Util.getAvailableCommands(this.wrappingPlayer, this.permanentAvailableCommands);
      this.availableCommands = var2;
      if (!var2.equals(var1)) {
         this.listeners.queueEvent(13, new ExoPlayerImpl$$ExternalSyntheticLambda27(this));
      }
   }

   private void updatePlayWhenReady(boolean var1, int var2, int var3) {
      byte var5 = 0;
      if (var1 && var2 != -1) {
         var1 = true;
      } else {
         var1 = false;
      }

      byte var4 = var5;
      if (var1) {
         var4 = var5;
         if (var2 != 1) {
            var4 = 1;
         }
      }

      if (this.playbackInfo.playWhenReady != var1 || this.playbackInfo.playbackSuppressionReason != var4) {
         this.pendingOperationAcks++;
         PlaybackInfo var6 = this.playbackInfo.copyWithPlayWhenReady(var1, var4);
         this.internalPlayer.setPlayWhenReady(var1, var4);
         this.updatePlaybackInfo(var6, 0, var3, false, false, 5, -9223372036854775807L, -1);
      }
   }

   private void updatePlaybackInfo(PlaybackInfo var1, int var2, int var3, boolean var4, boolean var5, int var6, long var7, int var9) {
      PlaybackInfo var19 = this.playbackInfo;
      this.playbackInfo = var1;
      Pair var16 = this.evaluateMediaItemTransitionReason(var1, var19, var5, var6, var19.timeline.equals(var1.timeline) ^ true);
      boolean var14 = (Boolean)var16.first;
      int var13 = (Integer)var16.second;
      MediaMetadata var17 = this.mediaMetadata;
      MediaItem var21 = null;
      Object var18 = null;
      if (var14) {
         var21 = (MediaItem)var18;
         if (!var1.timeline.isEmpty()) {
            int var10 = var1.timeline.getPeriodByUid(var1.periodId.periodUid, this.period).windowIndex;
            var21 = var1.timeline.getWindow(var10, this.window).mediaItem;
         }

         this.staticAndDynamicMediaMetadata = MediaMetadata.EMPTY;
      }

      if (var14 || !var19.staticMetadata.equals(var1.staticMetadata)) {
         this.staticAndDynamicMediaMetadata = this.staticAndDynamicMediaMetadata.buildUpon().populateFromMetadata(var1.staticMetadata).build();
         var17 = this.buildUpdatedMediaMetadata();
      }

      boolean var15 = var17.equals(this.mediaMetadata);
      this.mediaMetadata = var17;
      boolean var20;
      if (var19.playWhenReady != var1.playWhenReady) {
         var20 = true;
      } else {
         var20 = false;
      }

      boolean var11;
      if (var19.playbackState != var1.playbackState) {
         var11 = true;
      } else {
         var11 = false;
      }

      if (var11 || var20) {
         this.updateWakeAndWifiLock();
      }

      boolean var12;
      if (var19.isLoading != var1.isLoading) {
         var12 = true;
      } else {
         var12 = false;
      }

      if (var12) {
         this.updatePriorityTaskManagerForIsLoadingChange(var1.isLoading);
      }

      if (!var19.timeline.equals(var1.timeline)) {
         this.listeners.queueEvent(0, new ExoPlayerImpl$$ExternalSyntheticLambda10(var1, var2));
      }

      if (var5) {
         Player.PositionInfo var26 = this.getPreviousPositionInfo(var6, var19, var9);
         var18 = this.getPositionInfo(var7);
         this.listeners.queueEvent(11, new ExoPlayerImpl$$ExternalSyntheticLambda25(var6, var26, (Player.PositionInfo)var18));
      }

      if (var14) {
         this.listeners.queueEvent(1, new ExoPlayerImpl$$ExternalSyntheticLambda28(var21, var13));
      }

      if (var19.playbackError != var1.playbackError) {
         this.listeners.queueEvent(10, new ExoPlayerImpl$$ExternalSyntheticLambda1(var1));
         if (var1.playbackError != null) {
            this.listeners.queueEvent(10, new ExoPlayerImpl$$ExternalSyntheticLambda2(var1));
         }
      }

      if (var19.trackSelectorResult != var1.trackSelectorResult) {
         this.trackSelector.onSelectionActivated(var1.trackSelectorResult.info);
         TrackSelectionArray var22 = new TrackSelectionArray(var1.trackSelectorResult.selections);
         this.listeners.queueEvent(2, new ExoPlayerImpl$$ExternalSyntheticLambda13(var1, var22));
         this.listeners.queueEvent(2, new ExoPlayerImpl$$ExternalSyntheticLambda3(var1));
      }

      if (var15 ^ true) {
         MediaMetadata var23 = this.mediaMetadata;
         this.listeners.queueEvent(14, new ExoPlayerImpl$$ExternalSyntheticLambda29(var23));
      }

      if (var12) {
         this.listeners.queueEvent(3, new ExoPlayerImpl$$ExternalSyntheticLambda4(var1));
      }

      if (var11 || var20) {
         this.listeners.queueEvent(-1, new ExoPlayerImpl$$ExternalSyntheticLambda5(var1));
      }

      if (var11) {
         this.listeners.queueEvent(4, new ExoPlayerImpl$$ExternalSyntheticLambda6(var1));
      }

      if (var20) {
         this.listeners.queueEvent(5, new ExoPlayerImpl$$ExternalSyntheticLambda12(var1, var3));
      }

      if (var19.playbackSuppressionReason != var1.playbackSuppressionReason) {
         this.listeners.queueEvent(6, new ExoPlayerImpl$$ExternalSyntheticLambda7(var1));
      }

      if (isPlaying(var19) != isPlaying(var1)) {
         this.listeners.queueEvent(7, new ExoPlayerImpl$$ExternalSyntheticLambda8(var1));
      }

      if (!var19.playbackParameters.equals(var1.playbackParameters)) {
         this.listeners.queueEvent(12, new ExoPlayerImpl$$ExternalSyntheticLambda9(var1));
      }

      if (var4) {
         this.listeners.queueEvent(-1, ExoPlayerImpl$$ExternalSyntheticLambda19.INSTANCE);
      }

      this.updateAvailableCommands();
      this.listeners.flushEvents();
      if (var19.offloadSchedulingEnabled != var1.offloadSchedulingEnabled) {
         Iterator var24 = this.audioOffloadListeners.iterator();

         while (var24.hasNext()) {
            ((ExoPlayer.AudioOffloadListener)var24.next()).onExperimentalOffloadSchedulingEnabledChanged(var1.offloadSchedulingEnabled);
         }
      }

      if (var19.sleepingForOffload != var1.sleepingForOffload) {
         Iterator var25 = this.audioOffloadListeners.iterator();

         while (var25.hasNext()) {
            ((ExoPlayer.AudioOffloadListener)var25.next()).onExperimentalSleepingForOffloadChanged(var1.sleepingForOffload);
         }
      }
   }

   private void updatePriorityTaskManagerForIsLoadingChange(boolean var1) {
      PriorityTaskManager var2 = this.priorityTaskManager;
      if (var2 != null) {
         if (var1 && !this.isPriorityTaskManagerRegistered) {
            var2.add(0);
            this.isPriorityTaskManagerRegistered = true;
         } else if (!var1 && this.isPriorityTaskManagerRegistered) {
            var2.remove(0);
            this.isPriorityTaskManagerRegistered = false;
         }
      }
   }

   private void updateWakeAndWifiLock() {
      int var1 = this.getPlaybackState();
      boolean var2 = true;
      if (var1 != 1) {
         if (var1 == 2 || var1 == 3) {
            boolean var3 = this.experimentalIsSleepingForOffload();
            WakeLockManager var4 = this.wakeLockManager;
            if (!this.getPlayWhenReady() || var3) {
               var2 = false;
            }

            var4.setStayAwake(var2);
            this.wifiLockManager.setStayAwake(this.getPlayWhenReady());
            return;
         }

         if (var1 != 4) {
            throw new IllegalStateException();
         }
      }

      this.wakeLockManager.setStayAwake(false);
      this.wifiLockManager.setStayAwake(false);
   }

   private void verifyApplicationThread() {
      this.constructorFinished.blockUninterruptible();
      if (Thread.currentThread() != this.getApplicationLooper().getThread()) {
         String var2 = Util.formatInvariant(
            "Player is accessed on the wrong thread.\nCurrent thread: '%s'\nExpected thread: '%s'\nSee https://exoplayer.dev/issues/player-accessed-on-wrong-thread",
            new Object[]{Thread.currentThread().getName(), this.getApplicationLooper().getThread().getName()}
         );
         if (this.throwsWhenUsingWrongThread) {
            throw new IllegalStateException(var2);
         }

         IllegalStateException var1;
         if (this.hasNotifiedFullWrongThreadWarning) {
            var1 = null;
         } else {
            var1 = new IllegalStateException();
         }

         Log.w("ExoPlayerImpl", var2, var1);
         this.hasNotifiedFullWrongThreadWarning = true;
      }
   }

   @Override
   public void addAnalyticsListener(AnalyticsListener var1) {
      Assertions.checkNotNull(var1);
      this.analyticsCollector.addListener(var1);
   }

   @Override
   public void addAudioOffloadListener(ExoPlayer.AudioOffloadListener var1) {
      this.audioOffloadListeners.add(var1);
   }

   @Override
   public void addListener(Player.Listener var1) {
      Assertions.checkNotNull(var1);
      this.listeners.add(var1);
   }

   @Override
   public void addMediaItems(int var1, List<MediaItem> var2) {
      this.verifyApplicationThread();
      this.addMediaSources(Math.min(var1, this.mediaSourceHolderSnapshots.size()), this.createMediaSources(var2));
   }

   @Override
   public void addMediaSource(int var1, MediaSource var2) {
      this.verifyApplicationThread();
      this.addMediaSources(var1, Collections.singletonList(var2));
   }

   @Override
   public void addMediaSource(MediaSource var1) {
      this.verifyApplicationThread();
      this.addMediaSources(Collections.singletonList(var1));
   }

   @Override
   public void addMediaSources(int var1, List<MediaSource> var2) {
      this.verifyApplicationThread();
      boolean var3;
      if (var1 >= 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      Assertions.checkArgument(var3);
      Timeline var4 = this.getCurrentTimeline();
      this.pendingOperationAcks++;
      var2 = this.addMediaSourceHolders(var1, var2);
      Timeline var5 = this.createMaskingTimeline();
      PlaybackInfo var7 = this.maskTimelineAndPosition(this.playbackInfo, var5, this.getPeriodPositionUsAfterTimelineChanged(var4, var5));
      this.internalPlayer.addMediaSources(var1, var2, this.shuffleOrder);
      this.updatePlaybackInfo(var7, 0, 1, false, false, 5, -9223372036854775807L, -1);
   }

   @Override
   public void addMediaSources(List<MediaSource> var1) {
      this.verifyApplicationThread();
      this.addMediaSources(this.mediaSourceHolderSnapshots.size(), var1);
   }

   @Override
   public void clearAuxEffectInfo() {
      this.verifyApplicationThread();
      this.setAuxEffectInfo(new AuxEffectInfo(0, 0.0F));
   }

   @Override
   public void clearCameraMotionListener(CameraMotionListener var1) {
      this.verifyApplicationThread();
      if (this.cameraMotionListener == var1) {
         this.createMessageInternal(this.frameMetadataListener).setType(8).setPayload(null).send();
      }
   }

   @Override
   public void clearVideoFrameMetadataListener(VideoFrameMetadataListener var1) {
      this.verifyApplicationThread();
      if (this.videoFrameMetadataListener == var1) {
         this.createMessageInternal(this.frameMetadataListener).setType(7).setPayload(null).send();
      }
   }

   @Override
   public void clearVideoSurface() {
      this.verifyApplicationThread();
      this.removeSurfaceCallbacks();
      this.setVideoOutputInternal(null);
      this.maybeNotifySurfaceSizeChanged(0, 0);
   }

   @Override
   public void clearVideoSurface(Surface var1) {
      this.verifyApplicationThread();
      if (var1 != null && var1 == this.videoOutput) {
         this.clearVideoSurface();
      }
   }

   @Override
   public void clearVideoSurfaceHolder(SurfaceHolder var1) {
      this.verifyApplicationThread();
      if (var1 != null && var1 == this.surfaceHolder) {
         this.clearVideoSurface();
      }
   }

   @Override
   public void clearVideoSurfaceView(SurfaceView var1) {
      this.verifyApplicationThread();
      SurfaceHolder var2;
      if (var1 == null) {
         var2 = null;
      } else {
         var2 = var1.getHolder();
      }

      this.clearVideoSurfaceHolder(var2);
   }

   @Override
   public void clearVideoTextureView(TextureView var1) {
      this.verifyApplicationThread();
      if (var1 != null && var1 == this.textureView) {
         this.clearVideoSurface();
      }
   }

   @Override
   public PlayerMessage createMessage(PlayerMessage.Target var1) {
      this.verifyApplicationThread();
      return this.createMessageInternal(var1);
   }

   @Override
   public void decreaseDeviceVolume() {
      this.verifyApplicationThread();
      this.streamVolumeManager.decreaseVolume();
   }

   @Override
   public boolean experimentalIsSleepingForOffload() {
      this.verifyApplicationThread();
      return this.playbackInfo.sleepingForOffload;
   }

   @Override
   public void experimentalSetOffloadSchedulingEnabled(boolean var1) {
      this.verifyApplicationThread();
      this.internalPlayer.experimentalSetOffloadSchedulingEnabled(var1);
   }

   @Override
   public AnalyticsCollector getAnalyticsCollector() {
      this.verifyApplicationThread();
      return this.analyticsCollector;
   }

   @Override
   public Looper getApplicationLooper() {
      return this.applicationLooper;
   }

   @Override
   public AudioAttributes getAudioAttributes() {
      this.verifyApplicationThread();
      return this.audioAttributes;
   }

   @Deprecated
   @Override
   public ExoPlayer.AudioComponent getAudioComponent() {
      this.verifyApplicationThread();
      return this;
   }

   @Override
   public DecoderCounters getAudioDecoderCounters() {
      this.verifyApplicationThread();
      return this.audioDecoderCounters;
   }

   @Override
   public Format getAudioFormat() {
      this.verifyApplicationThread();
      return this.audioFormat;
   }

   @Override
   public int getAudioSessionId() {
      this.verifyApplicationThread();
      return this.audioSessionId;
   }

   @Override
   public Player.Commands getAvailableCommands() {
      this.verifyApplicationThread();
      return this.availableCommands;
   }

   @Override
   public long getBufferedPosition() {
      this.verifyApplicationThread();
      if (this.isPlayingAd()) {
         long var1;
         if (this.playbackInfo.loadingMediaPeriodId.equals(this.playbackInfo.periodId)) {
            var1 = Util.usToMs(this.playbackInfo.bufferedPositionUs);
         } else {
            var1 = this.getDuration();
         }

         return var1;
      } else {
         return this.getContentBufferedPosition();
      }
   }

   @Override
   public Clock getClock() {
      return this.clock;
   }

   @Override
   public long getContentBufferedPosition() {
      this.verifyApplicationThread();
      if (this.playbackInfo.timeline.isEmpty()) {
         return this.maskingWindowPositionMs;
      } else if (this.playbackInfo.loadingMediaPeriodId.windowSequenceNumber != this.playbackInfo.periodId.windowSequenceNumber) {
         return this.playbackInfo.timeline.getWindow(this.getCurrentMediaItemIndex(), this.window).getDurationMs();
      } else {
         long var1 = this.playbackInfo.bufferedPositionUs;
         if (this.playbackInfo.loadingMediaPeriodId.isAd()) {
            Timeline.Period var3 = this.playbackInfo.timeline.getPeriodByUid(this.playbackInfo.loadingMediaPeriodId.periodUid, this.period);
            var1 = var3.getAdGroupTimeUs(this.playbackInfo.loadingMediaPeriodId.adGroupIndex);
            if (var1 == Long.MIN_VALUE) {
               var1 = var3.durationUs;
            }
         }

         return Util.usToMs(this.periodPositionUsToWindowPositionUs(this.playbackInfo.timeline, this.playbackInfo.loadingMediaPeriodId, var1));
      }
   }

   @Override
   public long getContentPosition() {
      this.verifyApplicationThread();
      if (this.isPlayingAd()) {
         this.playbackInfo.timeline.getPeriodByUid(this.playbackInfo.periodId.periodUid, this.period);
         long var1;
         if (this.playbackInfo.requestedContentPositionUs == -9223372036854775807L) {
            var1 = this.playbackInfo.timeline.getWindow(this.getCurrentMediaItemIndex(), this.window).getDefaultPositionMs();
         } else {
            var1 = this.period.getPositionInWindowMs() + Util.usToMs(this.playbackInfo.requestedContentPositionUs);
         }

         return var1;
      } else {
         return this.getCurrentPosition();
      }
   }

   @Override
   public int getCurrentAdGroupIndex() {
      this.verifyApplicationThread();
      int var1;
      if (this.isPlayingAd()) {
         var1 = this.playbackInfo.periodId.adGroupIndex;
      } else {
         var1 = -1;
      }

      return var1;
   }

   @Override
   public int getCurrentAdIndexInAdGroup() {
      this.verifyApplicationThread();
      int var1;
      if (this.isPlayingAd()) {
         var1 = this.playbackInfo.periodId.adIndexInAdGroup;
      } else {
         var1 = -1;
      }

      return var1;
   }

   @Override
   public List<Cue> getCurrentCues() {
      this.verifyApplicationThread();
      return this.currentCues;
   }

   @Override
   public int getCurrentMediaItemIndex() {
      this.verifyApplicationThread();
      int var2 = this.getCurrentWindowIndexInternal();
      int var1 = var2;
      if (var2 == -1) {
         var1 = 0;
      }

      return var1;
   }

   @Override
   public int getCurrentPeriodIndex() {
      this.verifyApplicationThread();
      return this.playbackInfo.timeline.isEmpty() ? this.maskingPeriodIndex : this.playbackInfo.timeline.getIndexOfPeriod(this.playbackInfo.periodId.periodUid);
   }

   @Override
   public long getCurrentPosition() {
      this.verifyApplicationThread();
      return Util.usToMs(this.getCurrentPositionUsInternal(this.playbackInfo));
   }

   @Override
   public Timeline getCurrentTimeline() {
      this.verifyApplicationThread();
      return this.playbackInfo.timeline;
   }

   @Override
   public TrackGroupArray getCurrentTrackGroups() {
      this.verifyApplicationThread();
      return this.playbackInfo.trackGroups;
   }

   @Override
   public TrackSelectionArray getCurrentTrackSelections() {
      this.verifyApplicationThread();
      return new TrackSelectionArray(this.playbackInfo.trackSelectorResult.selections);
   }

   @Override
   public TracksInfo getCurrentTracksInfo() {
      this.verifyApplicationThread();
      return this.playbackInfo.trackSelectorResult.tracksInfo;
   }

   @Deprecated
   @Override
   public ExoPlayer.DeviceComponent getDeviceComponent() {
      this.verifyApplicationThread();
      return this;
   }

   @Override
   public DeviceInfo getDeviceInfo() {
      this.verifyApplicationThread();
      return this.deviceInfo;
   }

   @Override
   public int getDeviceVolume() {
      this.verifyApplicationThread();
      return this.streamVolumeManager.getVolume();
   }

   @Override
   public long getDuration() {
      this.verifyApplicationThread();
      if (this.isPlayingAd()) {
         MediaSource.MediaPeriodId var1 = this.playbackInfo.periodId;
         this.playbackInfo.timeline.getPeriodByUid(var1.periodUid, this.period);
         return Util.usToMs(this.period.getAdDurationUs(var1.adGroupIndex, var1.adIndexInAdGroup));
      } else {
         return this.getContentDuration();
      }
   }

   @Override
   public long getMaxSeekToPreviousPosition() {
      this.verifyApplicationThread();
      return 3000L;
   }

   @Override
   public MediaMetadata getMediaMetadata() {
      this.verifyApplicationThread();
      return this.mediaMetadata;
   }

   @Override
   public boolean getPauseAtEndOfMediaItems() {
      this.verifyApplicationThread();
      return this.pauseAtEndOfMediaItems;
   }

   @Override
   public boolean getPlayWhenReady() {
      this.verifyApplicationThread();
      return this.playbackInfo.playWhenReady;
   }

   @Override
   public Looper getPlaybackLooper() {
      return this.internalPlayer.getPlaybackLooper();
   }

   @Override
   public PlaybackParameters getPlaybackParameters() {
      this.verifyApplicationThread();
      return this.playbackInfo.playbackParameters;
   }

   @Override
   public int getPlaybackState() {
      this.verifyApplicationThread();
      return this.playbackInfo.playbackState;
   }

   @Override
   public int getPlaybackSuppressionReason() {
      this.verifyApplicationThread();
      return this.playbackInfo.playbackSuppressionReason;
   }

   @Override
   public ExoPlaybackException getPlayerError() {
      this.verifyApplicationThread();
      return this.playbackInfo.playbackError;
   }

   @Override
   public MediaMetadata getPlaylistMetadata() {
      this.verifyApplicationThread();
      return this.playlistMetadata;
   }

   @Override
   public Renderer getRenderer(int var1) {
      this.verifyApplicationThread();
      return this.renderers[var1];
   }

   @Override
   public int getRendererCount() {
      this.verifyApplicationThread();
      return this.renderers.length;
   }

   @Override
   public int getRendererType(int var1) {
      this.verifyApplicationThread();
      return this.renderers[var1].getTrackType();
   }

   @Override
   public int getRepeatMode() {
      this.verifyApplicationThread();
      return this.repeatMode;
   }

   @Override
   public long getSeekBackIncrement() {
      this.verifyApplicationThread();
      return this.seekBackIncrementMs;
   }

   @Override
   public long getSeekForwardIncrement() {
      this.verifyApplicationThread();
      return this.seekForwardIncrementMs;
   }

   @Override
   public SeekParameters getSeekParameters() {
      this.verifyApplicationThread();
      return this.seekParameters;
   }

   @Override
   public boolean getShuffleModeEnabled() {
      this.verifyApplicationThread();
      return this.shuffleModeEnabled;
   }

   @Override
   public boolean getSkipSilenceEnabled() {
      this.verifyApplicationThread();
      return this.skipSilenceEnabled;
   }

   @Deprecated
   @Override
   public ExoPlayer.TextComponent getTextComponent() {
      this.verifyApplicationThread();
      return this;
   }

   @Override
   public long getTotalBufferedDuration() {
      this.verifyApplicationThread();
      return Util.usToMs(this.playbackInfo.totalBufferedDurationUs);
   }

   @Override
   public TrackSelectionParameters getTrackSelectionParameters() {
      this.verifyApplicationThread();
      return this.trackSelector.getParameters();
   }

   @Override
   public TrackSelector getTrackSelector() {
      this.verifyApplicationThread();
      return this.trackSelector;
   }

   @Override
   public int getVideoChangeFrameRateStrategy() {
      this.verifyApplicationThread();
      return this.videoChangeFrameRateStrategy;
   }

   @Deprecated
   @Override
   public ExoPlayer.VideoComponent getVideoComponent() {
      this.verifyApplicationThread();
      return this;
   }

   @Override
   public DecoderCounters getVideoDecoderCounters() {
      this.verifyApplicationThread();
      return this.videoDecoderCounters;
   }

   @Override
   public Format getVideoFormat() {
      this.verifyApplicationThread();
      return this.videoFormat;
   }

   @Override
   public int getVideoScalingMode() {
      this.verifyApplicationThread();
      return this.videoScalingMode;
   }

   @Override
   public VideoSize getVideoSize() {
      this.verifyApplicationThread();
      return this.videoSize;
   }

   @Override
   public float getVolume() {
      this.verifyApplicationThread();
      return this.volume;
   }

   @Override
   public void increaseDeviceVolume() {
      this.verifyApplicationThread();
      this.streamVolumeManager.increaseVolume();
   }

   @Override
   public boolean isDeviceMuted() {
      this.verifyApplicationThread();
      return this.streamVolumeManager.isMuted();
   }

   @Override
   public boolean isLoading() {
      this.verifyApplicationThread();
      return this.playbackInfo.isLoading;
   }

   @Override
   public boolean isPlayingAd() {
      this.verifyApplicationThread();
      return this.playbackInfo.periodId.isAd();
   }

   @Override
   public void moveMediaItems(int var1, int var2, int var3) {
      this.verifyApplicationThread();
      boolean var4;
      if (var1 >= 0 && var1 <= var2 && var2 <= this.mediaSourceHolderSnapshots.size() && var3 >= 0) {
         var4 = true;
      } else {
         var4 = false;
      }

      Assertions.checkArgument(var4);
      Timeline var5 = this.getCurrentTimeline();
      this.pendingOperationAcks++;
      var3 = Math.min(var3, this.mediaSourceHolderSnapshots.size() - (var2 - var1));
      Util.moveItems(this.mediaSourceHolderSnapshots, var1, var2, var3);
      Timeline var6 = this.createMaskingTimeline();
      PlaybackInfo var8 = this.maskTimelineAndPosition(this.playbackInfo, var6, this.getPeriodPositionUsAfterTimelineChanged(var5, var6));
      this.internalPlayer.moveMediaSources(var1, var2, var3, this.shuffleOrder);
      this.updatePlaybackInfo(var8, 0, 1, false, false, 5, -9223372036854775807L, -1);
   }

   @Override
   public void prepare() {
      this.verifyApplicationThread();
      boolean var3 = this.getPlayWhenReady();
      AudioFocusManager var4 = this.audioFocusManager;
      byte var1 = 2;
      int var2 = var4.updateAudioFocus(var3, 2);
      this.updatePlayWhenReady(var3, var2, getPlayWhenReadyChangeReason(var3, var2));
      if (this.playbackInfo.playbackState == 1) {
         PlaybackInfo var5 = this.playbackInfo.copyWithPlaybackError(null);
         if (var5.timeline.isEmpty()) {
            var1 = 4;
         }

         PlaybackInfo var6 = var5.copyWithPlaybackState(var1);
         this.pendingOperationAcks++;
         this.internalPlayer.prepare();
         this.updatePlaybackInfo(var6, 1, 1, false, false, 5, -9223372036854775807L, -1);
      }
   }

   @Deprecated
   @Override
   public void prepare(MediaSource var1) {
      this.verifyApplicationThread();
      this.setMediaSource(var1);
      this.prepare();
   }

   @Deprecated
   @Override
   public void prepare(MediaSource var1, boolean var2, boolean var3) {
      this.verifyApplicationThread();
      this.setMediaSource(var1, var2);
      this.prepare();
   }

   @Override
   public void release() {
      String var1 = Integer.toHexString(System.identityHashCode(this));
      String var2 = Util.DEVICE_DEBUG_INFO;
      String var3 = ExoPlayerLibraryInfo.registeredModules();
      StringBuilder var4 = new StringBuilder(String.valueOf(var1).length() + 36 + String.valueOf(var2).length() + String.valueOf(var3).length());
      var4.append("Release ");
      var4.append(var1);
      var4.append(" [");
      var4.append("ExoPlayerLib/2.17.1");
      var4.append("] [");
      var4.append(var2);
      var4.append("] [");
      var4.append(var3);
      var4.append("]");
      Log.i("ExoPlayerImpl", var4.toString());
      this.verifyApplicationThread();
      if (Util.SDK_INT < 21) {
         AudioTrack var5 = this.keepSessionIdAudioTrack;
         if (var5 != null) {
            var5.release();
            this.keepSessionIdAudioTrack = null;
         }
      }

      this.audioBecomingNoisyManager.setEnabled(false);
      this.streamVolumeManager.release();
      this.wakeLockManager.setStayAwake(false);
      this.wifiLockManager.setStayAwake(false);
      this.audioFocusManager.release();
      if (!this.internalPlayer.release()) {
         this.listeners.sendEvent(10, ExoPlayerImpl$$ExternalSyntheticLambda18.INSTANCE);
      }

      this.listeners.release();
      this.playbackInfoUpdateHandler.removeCallbacksAndMessages(null);
      this.bandwidthMeter.removeEventListener(this.analyticsCollector);
      PlaybackInfo var6 = this.playbackInfo.copyWithPlaybackState(1);
      this.playbackInfo = var6;
      PlaybackInfo var7 = var6.copyWithLoadingMediaPeriodId(var6.periodId);
      this.playbackInfo = var7;
      var7.bufferedPositionUs = var7.positionUs;
      this.playbackInfo.totalBufferedDurationUs = 0L;
      this.analyticsCollector.release();
      this.removeSurfaceCallbacks();
      Surface var8 = this.ownedSurface;
      if (var8 != null) {
         var8.release();
         this.ownedSurface = null;
      }

      if (this.isPriorityTaskManagerRegistered) {
         ((PriorityTaskManager)Assertions.checkNotNull(this.priorityTaskManager)).remove(0);
         this.isPriorityTaskManagerRegistered = false;
      }

      this.currentCues = ImmutableList.of();
      this.playerReleased = true;
   }

   @Override
   public void removeAnalyticsListener(AnalyticsListener var1) {
      this.analyticsCollector.removeListener(var1);
   }

   @Override
   public void removeAudioOffloadListener(ExoPlayer.AudioOffloadListener var1) {
      this.audioOffloadListeners.remove(var1);
   }

   @Override
   public void removeListener(Player.Listener var1) {
      Assertions.checkNotNull(var1);
      this.listeners.remove(var1);
   }

   @Override
   public void removeMediaItems(int var1, int var2) {
      this.verifyApplicationThread();
      PlaybackInfo var3 = this.removeMediaItemsInternal(var1, Math.min(var2, this.mediaSourceHolderSnapshots.size()));
      this.updatePlaybackInfo(
         var3, 0, 1, false, var3.periodId.periodUid.equals(this.playbackInfo.periodId.periodUid) ^ true, 4, this.getCurrentPositionUsInternal(var3), -1
      );
   }

   @Deprecated
   @Override
   public void retry() {
      this.verifyApplicationThread();
      this.prepare();
   }

   @Override
   public void seekTo(int var1, long var2) {
      this.verifyApplicationThread();
      this.analyticsCollector.notifySeekStarted();
      Timeline var6 = this.playbackInfo.timeline;
      if (var1 >= 0 && (var6.isEmpty() || var1 < var6.getWindowCount())) {
         int var5 = this.pendingOperationAcks;
         byte var4 = 1;
         this.pendingOperationAcks = var5 + 1;
         if (this.isPlayingAd()) {
            Log.w("ExoPlayerImpl", "seekTo ignored because an ad is playing");
            ExoPlayerImplInternal.PlaybackInfoUpdate var9 = new ExoPlayerImplInternal.PlaybackInfoUpdate(this.playbackInfo);
            var9.incrementPendingOperationAcks(1);
            this.playbackInfoUpdateListener.onPlaybackInfoUpdate(var9);
         } else {
            if (this.getPlaybackState() != 1) {
               var4 = 2;
            }

            var5 = this.getCurrentMediaItemIndex();
            PlaybackInfo var7 = this.maskTimelineAndPosition(
               this.playbackInfo.copyWithPlaybackState(var4), var6, this.maskWindowPositionMsOrGetPeriodPositionUs(var6, var1, var2)
            );
            this.internalPlayer.seekTo(var6, var1, Util.msToUs(var2));
            this.updatePlaybackInfo(var7, 0, 1, true, true, 1, this.getCurrentPositionUsInternal(var7), var5);
         }
      } else {
         throw new IllegalSeekPositionException(var6, var1, var2);
      }
   }

   @Override
   public void setAudioAttributes(AudioAttributes var1, boolean var2) {
      this.verifyApplicationThread();
      if (!this.playerReleased) {
         if (!Util.areEqual(this.audioAttributes, var1)) {
            this.audioAttributes = var1;
            this.sendRendererMessage(1, 3, var1);
            this.streamVolumeManager.setStreamType(Util.getStreamTypeForAudioUsage(var1.usage));
            this.listeners.queueEvent(20, new ExoPlayerImpl$$ExternalSyntheticLambda14(var1));
         }

         AudioFocusManager var4 = this.audioFocusManager;
         if (!var2) {
            var1 = null;
         }

         var4.setAudioAttributes(var1);
         var2 = this.getPlayWhenReady();
         int var3 = this.audioFocusManager.updateAudioFocus(var2, this.getPlaybackState());
         this.updatePlayWhenReady(var2, var3, getPlayWhenReadyChangeReason(var2, var3));
         this.listeners.flushEvents();
      }
   }

   @Override
   public void setAudioSessionId(int var1) {
      this.verifyApplicationThread();
      if (this.audioSessionId != var1) {
         int var2;
         if (var1 == 0) {
            if (Util.SDK_INT < 21) {
               var2 = this.initializeKeepSessionIdAudioTrack(0);
            } else {
               var2 = Util.generateAudioSessionIdV21(this.applicationContext);
            }
         } else {
            var2 = var1;
            if (Util.SDK_INT < 21) {
               this.initializeKeepSessionIdAudioTrack(var1);
               var2 = var1;
            }
         }

         this.audioSessionId = var2;
         this.sendRendererMessage(1, 10, var2);
         this.sendRendererMessage(2, 10, var2);
         this.listeners.sendEvent(21, new ExoPlayerImpl$$ExternalSyntheticLambda22(var2));
      }
   }

   @Override
   public void setAuxEffectInfo(AuxEffectInfo var1) {
      this.verifyApplicationThread();
      this.sendRendererMessage(1, 6, var1);
   }

   @Override
   public void setCameraMotionListener(CameraMotionListener var1) {
      this.verifyApplicationThread();
      this.cameraMotionListener = var1;
      this.createMessageInternal(this.frameMetadataListener).setType(8).setPayload(var1).send();
   }

   @Override
   public void setDeviceMuted(boolean var1) {
      this.verifyApplicationThread();
      this.streamVolumeManager.setMuted(var1);
   }

   @Override
   public void setDeviceVolume(int var1) {
      this.verifyApplicationThread();
      this.streamVolumeManager.setVolume(var1);
   }

   @Override
   public void setForegroundMode(boolean var1) {
      this.verifyApplicationThread();
      if (this.foregroundMode != var1) {
         this.foregroundMode = var1;
         if (!this.internalPlayer.setForegroundMode(var1)) {
            this.stopInternal(false, ExoPlaybackException.createForUnexpected(new ExoTimeoutException(2), 1003));
         }
      }
   }

   @Override
   public void setHandleAudioBecomingNoisy(boolean var1) {
      this.verifyApplicationThread();
      if (!this.playerReleased) {
         this.audioBecomingNoisyManager.setEnabled(var1);
      }
   }

   @Override
   public void setHandleWakeLock(boolean var1) {
      this.verifyApplicationThread();
      this.setWakeMode(var1);
   }

   @Override
   public void setMediaItems(List<MediaItem> var1, int var2, long var3) {
      this.verifyApplicationThread();
      this.setMediaSources(this.createMediaSources(var1), var2, var3);
   }

   @Override
   public void setMediaItems(List<MediaItem> var1, boolean var2) {
      this.verifyApplicationThread();
      this.setMediaSources(this.createMediaSources(var1), var2);
   }

   @Override
   public void setMediaSource(MediaSource var1) {
      this.verifyApplicationThread();
      this.setMediaSources(Collections.singletonList(var1));
   }

   @Override
   public void setMediaSource(MediaSource var1, long var2) {
      this.verifyApplicationThread();
      this.setMediaSources(Collections.singletonList(var1), 0, var2);
   }

   @Override
   public void setMediaSource(MediaSource var1, boolean var2) {
      this.verifyApplicationThread();
      this.setMediaSources(Collections.singletonList(var1), var2);
   }

   @Override
   public void setMediaSources(List<MediaSource> var1) {
      this.verifyApplicationThread();
      this.setMediaSources(var1, true);
   }

   @Override
   public void setMediaSources(List<MediaSource> var1, int var2, long var3) {
      this.verifyApplicationThread();
      this.setMediaSourcesInternal(var1, var2, var3, false);
   }

   @Override
   public void setMediaSources(List<MediaSource> var1, boolean var2) {
      this.verifyApplicationThread();
      this.setMediaSourcesInternal(var1, -1, -9223372036854775807L, var2);
   }

   @Override
   public void setPauseAtEndOfMediaItems(boolean var1) {
      this.verifyApplicationThread();
      if (this.pauseAtEndOfMediaItems != var1) {
         this.pauseAtEndOfMediaItems = var1;
         this.internalPlayer.setPauseAtEndOfWindow(var1);
      }
   }

   @Override
   public void setPlayWhenReady(boolean var1) {
      this.verifyApplicationThread();
      int var2 = this.audioFocusManager.updateAudioFocus(var1, this.getPlaybackState());
      this.updatePlayWhenReady(var1, var2, getPlayWhenReadyChangeReason(var1, var2));
   }

   @Override
   public void setPlaybackParameters(PlaybackParameters var1) {
      this.verifyApplicationThread();
      PlaybackParameters var2 = var1;
      if (var1 == null) {
         var2 = PlaybackParameters.DEFAULT;
      }

      if (!this.playbackInfo.playbackParameters.equals(var2)) {
         PlaybackInfo var3 = this.playbackInfo.copyWithPlaybackParameters(var2);
         this.pendingOperationAcks++;
         this.internalPlayer.setPlaybackParameters(var2);
         this.updatePlaybackInfo(var3, 0, 1, false, false, 5, -9223372036854775807L, -1);
      }
   }

   @Override
   public void setPlaylistMetadata(MediaMetadata var1) {
      this.verifyApplicationThread();
      Assertions.checkNotNull(var1);
      if (!var1.equals(this.playlistMetadata)) {
         this.playlistMetadata = var1;
         this.listeners.sendEvent(15, new ExoPlayerImpl$$ExternalSyntheticLambda26(this));
      }
   }

   @Override
   public void setPriorityTaskManager(PriorityTaskManager var1) {
      this.verifyApplicationThread();
      if (!Util.areEqual(this.priorityTaskManager, var1)) {
         if (this.isPriorityTaskManagerRegistered) {
            ((PriorityTaskManager)Assertions.checkNotNull(this.priorityTaskManager)).remove(0);
         }

         if (var1 != null && this.isLoading()) {
            var1.add(0);
            this.isPriorityTaskManagerRegistered = true;
         } else {
            this.isPriorityTaskManagerRegistered = false;
         }

         this.priorityTaskManager = var1;
      }
   }

   @Override
   public void setRepeatMode(int var1) {
      this.verifyApplicationThread();
      if (this.repeatMode != var1) {
         this.repeatMode = var1;
         this.internalPlayer.setRepeatMode(var1);
         this.listeners.queueEvent(8, new ExoPlayerImpl$$ExternalSyntheticLambda23(var1));
         this.updateAvailableCommands();
         this.listeners.flushEvents();
      }
   }

   @Override
   public void setSeekParameters(SeekParameters var1) {
      this.verifyApplicationThread();
      SeekParameters var2 = var1;
      if (var1 == null) {
         var2 = SeekParameters.DEFAULT;
      }

      if (!this.seekParameters.equals(var2)) {
         this.seekParameters = var2;
         this.internalPlayer.setSeekParameters(var2);
      }
   }

   @Override
   public void setShuffleModeEnabled(boolean var1) {
      this.verifyApplicationThread();
      if (this.shuffleModeEnabled != var1) {
         this.shuffleModeEnabled = var1;
         this.internalPlayer.setShuffleModeEnabled(var1);
         this.listeners.queueEvent(9, new ExoPlayerImpl$$ExternalSyntheticLambda16(var1));
         this.updateAvailableCommands();
         this.listeners.flushEvents();
      }
   }

   @Override
   public void setShuffleOrder(ShuffleOrder var1) {
      this.verifyApplicationThread();
      Timeline var2 = this.createMaskingTimeline();
      PlaybackInfo var3 = this.maskTimelineAndPosition(
         this.playbackInfo, var2, this.maskWindowPositionMsOrGetPeriodPositionUs(var2, this.getCurrentMediaItemIndex(), this.getCurrentPosition())
      );
      this.pendingOperationAcks++;
      this.shuffleOrder = var1;
      this.internalPlayer.setShuffleOrder(var1);
      this.updatePlaybackInfo(var3, 0, 1, false, false, 5, -9223372036854775807L, -1);
   }

   @Override
   public void setSkipSilenceEnabled(boolean var1) {
      this.verifyApplicationThread();
      if (this.skipSilenceEnabled != var1) {
         this.skipSilenceEnabled = var1;
         this.sendRendererMessage(1, 9, var1);
         this.listeners.sendEvent(23, new ExoPlayerImpl$$ExternalSyntheticLambda17(var1));
      }
   }

   void setThrowsWhenUsingWrongThread(boolean var1) {
      this.throwsWhenUsingWrongThread = var1;
   }

   @Override
   public void setTrackSelectionParameters(TrackSelectionParameters var1) {
      this.verifyApplicationThread();
      if (this.trackSelector.isSetParametersSupported() && !var1.equals(this.trackSelector.getParameters())) {
         this.trackSelector.setParameters(var1);
         this.listeners.sendEvent(19, new ExoPlayerImpl$$ExternalSyntheticLambda15(var1));
      }
   }

   @Override
   public void setVideoChangeFrameRateStrategy(int var1) {
      this.verifyApplicationThread();
      if (this.videoChangeFrameRateStrategy != var1) {
         this.videoChangeFrameRateStrategy = var1;
         this.sendRendererMessage(2, 5, var1);
      }
   }

   @Override
   public void setVideoFrameMetadataListener(VideoFrameMetadataListener var1) {
      this.verifyApplicationThread();
      this.videoFrameMetadataListener = var1;
      this.createMessageInternal(this.frameMetadataListener).setType(7).setPayload(var1).send();
   }

   @Override
   public void setVideoScalingMode(int var1) {
      this.verifyApplicationThread();
      this.videoScalingMode = var1;
      this.sendRendererMessage(2, 4, var1);
   }

   @Override
   public void setVideoSurface(Surface var1) {
      this.verifyApplicationThread();
      this.removeSurfaceCallbacks();
      this.setVideoOutputInternal(var1);
      byte var2;
      if (var1 == null) {
         var2 = 0;
      } else {
         var2 = -1;
      }

      this.maybeNotifySurfaceSizeChanged(var2, var2);
   }

   @Override
   public void setVideoSurfaceHolder(SurfaceHolder var1) {
      this.verifyApplicationThread();
      if (var1 == null) {
         this.clearVideoSurface();
      } else {
         this.removeSurfaceCallbacks();
         this.surfaceHolderSurfaceIsVideoOutput = true;
         this.surfaceHolder = var1;
         var1.addCallback(this.componentListener);
         Surface var2 = var1.getSurface();
         if (var2 != null && var2.isValid()) {
            this.setVideoOutputInternal(var2);
            Rect var3 = var1.getSurfaceFrame();
            this.maybeNotifySurfaceSizeChanged(var3.width(), var3.height());
         } else {
            this.setVideoOutputInternal(null);
            this.maybeNotifySurfaceSizeChanged(0, 0);
         }
      }
   }

   @Override
   public void setVideoSurfaceView(SurfaceView var1) {
      this.verifyApplicationThread();
      if (var1 instanceof VideoDecoderOutputBufferRenderer) {
         this.removeSurfaceCallbacks();
         this.setVideoOutputInternal(var1);
         this.setNonVideoOutputSurfaceHolderInternal(var1.getHolder());
      } else if (var1 instanceof SphericalGLSurfaceView) {
         this.removeSurfaceCallbacks();
         this.sphericalGLSurfaceView = (SphericalGLSurfaceView)var1;
         this.createMessageInternal(this.frameMetadataListener).setType(10000).setPayload(this.sphericalGLSurfaceView).send();
         this.sphericalGLSurfaceView.addVideoSurfaceListener(this.componentListener);
         this.setVideoOutputInternal(this.sphericalGLSurfaceView.getVideoSurface());
         this.setNonVideoOutputSurfaceHolderInternal(var1.getHolder());
      } else {
         SurfaceHolder var2;
         if (var1 == null) {
            var2 = null;
         } else {
            var2 = var1.getHolder();
         }

         this.setVideoSurfaceHolder(var2);
      }
   }

   @Override
   public void setVideoTextureView(TextureView var1) {
      this.verifyApplicationThread();
      if (var1 == null) {
         this.clearVideoSurface();
      } else {
         this.removeSurfaceCallbacks();
         this.textureView = var1;
         if (var1.getSurfaceTextureListener() != null) {
            Log.w("ExoPlayerImpl", "Replacing existing SurfaceTextureListener.");
         }

         var1.setSurfaceTextureListener(this.componentListener);
         SurfaceTexture var2;
         if (var1.isAvailable()) {
            var2 = var1.getSurfaceTexture();
         } else {
            var2 = null;
         }

         if (var2 == null) {
            this.setVideoOutputInternal(null);
            this.maybeNotifySurfaceSizeChanged(0, 0);
         } else {
            this.setSurfaceTextureInternal(var2);
            this.maybeNotifySurfaceSizeChanged(var1.getWidth(), var1.getHeight());
         }
      }
   }

   @Override
   public void setVolume(float var1) {
      this.verifyApplicationThread();
      var1 = Util.constrainValue(var1, 0.0F, 1.0F);
      if (this.volume != var1) {
         this.volume = var1;
         this.sendVolumeToRenderers();
         this.listeners.sendEvent(22, new ExoPlayerImpl$$ExternalSyntheticLambda11(var1));
      }
   }

   @Override
   public void setWakeMode(int var1) {
      this.verifyApplicationThread();
      if (var1 != 0) {
         if (var1 != 1) {
            if (var1 == 2) {
               this.wakeLockManager.setEnabled(true);
               this.wifiLockManager.setEnabled(true);
            }
         } else {
            this.wakeLockManager.setEnabled(true);
            this.wifiLockManager.setEnabled(false);
         }
      } else {
         this.wakeLockManager.setEnabled(false);
         this.wifiLockManager.setEnabled(false);
      }
   }

   @Override
   public void stop() {
      this.verifyApplicationThread();
      this.stop(false);
   }

   @Override
   public void stop(boolean var1) {
      this.verifyApplicationThread();
      this.audioFocusManager.updateAudioFocus(this.getPlayWhenReady(), 1);
      this.stopInternal(var1, null);
      this.currentCues = ImmutableList.of();
   }

   private static final class Api31 {
      public static PlayerId createPlayerId() {
         return new PlayerId(LogSessionId.LOG_SESSION_ID_NONE);
      }
   }

   private final class ComponentListener
      implements VideoRendererEventListener,
      AudioRendererEventListener,
      TextOutput,
      MetadataOutput,
      Callback,
      SurfaceTextureListener,
      SphericalGLSurfaceView$VideoSurfaceListener,
      AudioFocusManager.PlayerControl,
      AudioBecomingNoisyManager.EventListener,
      StreamVolumeManager.Listener,
      ExoPlayer.AudioOffloadListener {
      final ExoPlayerImpl this$0;

      private ComponentListener(ExoPlayerImpl var1) {
         this.this$0 = var1;
      }

      @Override
      public void executePlayerCommand(int var1) {
         boolean var2 = this.this$0.getPlayWhenReady();
         this.this$0.updatePlayWhenReady(var2, var1, ExoPlayerImpl.getPlayWhenReadyChangeReason(var2, var1));
      }

      @Override
      public void onAudioBecomingNoisy() {
         this.this$0.updatePlayWhenReady(false, -1, 3);
      }

      @Override
      public void onAudioCodecError(Exception var1) {
         this.this$0.analyticsCollector.onAudioCodecError(var1);
      }

      @Override
      public void onAudioDecoderInitialized(String var1, long var2, long var4) {
         this.this$0.analyticsCollector.onAudioDecoderInitialized(var1, var2, var4);
      }

      @Override
      public void onAudioDecoderReleased(String var1) {
         this.this$0.analyticsCollector.onAudioDecoderReleased(var1);
      }

      @Override
      public void onAudioDisabled(DecoderCounters var1) {
         this.this$0.analyticsCollector.onAudioDisabled(var1);
         this.this$0.audioFormat = null;
         this.this$0.audioDecoderCounters = null;
      }

      @Override
      public void onAudioEnabled(DecoderCounters var1) {
         this.this$0.audioDecoderCounters = var1;
         this.this$0.analyticsCollector.onAudioEnabled(var1);
      }

      @Override
      public void onAudioInputFormatChanged(Format var1, DecoderReuseEvaluation var2) {
         this.this$0.audioFormat = var1;
         this.this$0.analyticsCollector.onAudioInputFormatChanged(var1, var2);
      }

      @Override
      public void onAudioPositionAdvancing(long var1) {
         this.this$0.analyticsCollector.onAudioPositionAdvancing(var1);
      }

      @Override
      public void onAudioSinkError(Exception var1) {
         this.this$0.analyticsCollector.onAudioSinkError(var1);
      }

      @Override
      public void onAudioUnderrun(int var1, long var2, long var4) {
         this.this$0.analyticsCollector.onAudioUnderrun(var1, var2, var4);
      }

      @Override
      public void onCues(List<Cue> var1) {
         this.this$0.currentCues = var1;
         this.this$0.listeners.sendEvent(27, new ExoPlayerImpl$ComponentListener$$ExternalSyntheticLambda5(var1));
      }

      @Override
      public void onDroppedFrames(int var1, long var2) {
         this.this$0.analyticsCollector.onDroppedFrames(var1, var2);
      }

      @Override
      public void onExperimentalSleepingForOffloadChanged(boolean var1) {
         this.this$0.updateWakeAndWifiLock();
      }

      @Override
      public void onMetadata(Metadata var1) {
         ExoPlayerImpl var2 = this.this$0;
         var2.staticAndDynamicMediaMetadata = var2.staticAndDynamicMediaMetadata.buildUpon().populateFromMetadata(var1).build();
         MediaMetadata var3 = this.this$0.buildUpdatedMediaMetadata();
         if (!var3.equals(this.this$0.mediaMetadata)) {
            this.this$0.mediaMetadata = var3;
            this.this$0.listeners.queueEvent(14, new ExoPlayerImpl$ComponentListener$$ExternalSyntheticLambda2(this));
         }

         this.this$0.listeners.queueEvent(28, new ExoPlayerImpl$ComponentListener$$ExternalSyntheticLambda3(var1));
         this.this$0.listeners.flushEvents();
      }

      @Override
      public void onRenderedFirstFrame(Object var1, long var2) {
         this.this$0.analyticsCollector.onRenderedFirstFrame(var1, var2);
         if (this.this$0.videoOutput == var1) {
            this.this$0.listeners.sendEvent(26, ExoPlayerImpl$ComponentListener$$ExternalSyntheticLambda7.INSTANCE);
         }
      }

      @Override
      public void onSkipSilenceEnabledChanged(boolean var1) {
         if (this.this$0.skipSilenceEnabled != var1) {
            this.this$0.skipSilenceEnabled = var1;
            this.this$0.listeners.sendEvent(23, new ExoPlayerImpl$ComponentListener$$ExternalSyntheticLambda6(var1));
         }
      }

      @Override
      public void onStreamTypeChanged(int var1) {
         DeviceInfo var2 = ExoPlayerImpl.createDeviceInfo(this.this$0.streamVolumeManager);
         if (!var2.equals(this.this$0.deviceInfo)) {
            this.this$0.deviceInfo = var2;
            this.this$0.listeners.sendEvent(29, new ExoPlayerImpl$ComponentListener$$ExternalSyntheticLambda1(var2));
         }
      }

      @Override
      public void onStreamVolumeChanged(int var1, boolean var2) {
         this.this$0.listeners.sendEvent(30, new ExoPlayerImpl$ComponentListener$$ExternalSyntheticLambda0(var1, var2));
      }

      public void onSurfaceTextureAvailable(SurfaceTexture var1, int var2, int var3) {
         this.this$0.setSurfaceTextureInternal(var1);
         this.this$0.maybeNotifySurfaceSizeChanged(var2, var3);
      }

      public boolean onSurfaceTextureDestroyed(SurfaceTexture var1) {
         this.this$0.setVideoOutputInternal(null);
         this.this$0.maybeNotifySurfaceSizeChanged(0, 0);
         return true;
      }

      public void onSurfaceTextureSizeChanged(SurfaceTexture var1, int var2, int var3) {
         this.this$0.maybeNotifySurfaceSizeChanged(var2, var3);
      }

      public void onSurfaceTextureUpdated(SurfaceTexture var1) {
      }

      @Override
      public void onVideoCodecError(Exception var1) {
         this.this$0.analyticsCollector.onVideoCodecError(var1);
      }

      @Override
      public void onVideoDecoderInitialized(String var1, long var2, long var4) {
         this.this$0.analyticsCollector.onVideoDecoderInitialized(var1, var2, var4);
      }

      @Override
      public void onVideoDecoderReleased(String var1) {
         this.this$0.analyticsCollector.onVideoDecoderReleased(var1);
      }

      @Override
      public void onVideoDisabled(DecoderCounters var1) {
         this.this$0.analyticsCollector.onVideoDisabled(var1);
         this.this$0.videoFormat = null;
         this.this$0.videoDecoderCounters = null;
      }

      @Override
      public void onVideoEnabled(DecoderCounters var1) {
         this.this$0.videoDecoderCounters = var1;
         this.this$0.analyticsCollector.onVideoEnabled(var1);
      }

      @Override
      public void onVideoFrameProcessingOffset(long var1, int var3) {
         this.this$0.analyticsCollector.onVideoFrameProcessingOffset(var1, var3);
      }

      @Override
      public void onVideoInputFormatChanged(Format var1, DecoderReuseEvaluation var2) {
         this.this$0.videoFormat = var1;
         this.this$0.analyticsCollector.onVideoInputFormatChanged(var1, var2);
      }

      @Override
      public void onVideoSizeChanged(VideoSize var1) {
         this.this$0.videoSize = var1;
         this.this$0.listeners.sendEvent(25, new ExoPlayerImpl$ComponentListener$$ExternalSyntheticLambda4(var1));
      }

      @Override
      public void onVideoSurfaceCreated(Surface var1) {
         this.this$0.setVideoOutputInternal(var1);
      }

      @Override
      public void onVideoSurfaceDestroyed(Surface var1) {
         this.this$0.setVideoOutputInternal(null);
      }

      @Override
      public void setVolumeMultiplier(float var1) {
         this.this$0.sendVolumeToRenderers();
      }

      public void surfaceChanged(SurfaceHolder var1, int var2, int var3, int var4) {
         this.this$0.maybeNotifySurfaceSizeChanged(var3, var4);
      }

      public void surfaceCreated(SurfaceHolder var1) {
         if (this.this$0.surfaceHolderSurfaceIsVideoOutput) {
            this.this$0.setVideoOutputInternal(var1.getSurface());
         }
      }

      public void surfaceDestroyed(SurfaceHolder var1) {
         if (this.this$0.surfaceHolderSurfaceIsVideoOutput) {
            this.this$0.setVideoOutputInternal(null);
         }

         this.this$0.maybeNotifySurfaceSizeChanged(0, 0);
      }
   }

   private static final class FrameMetadataListener implements VideoFrameMetadataListener, CameraMotionListener, PlayerMessage.Target {
      public static final int MSG_SET_CAMERA_MOTION_LISTENER = 8;
      public static final int MSG_SET_SPHERICAL_SURFACE_VIEW = 10000;
      public static final int MSG_SET_VIDEO_FRAME_METADATA_LISTENER = 7;
      private CameraMotionListener cameraMotionListener;
      private CameraMotionListener internalCameraMotionListener;
      private VideoFrameMetadataListener internalVideoFrameMetadataListener;
      private VideoFrameMetadataListener videoFrameMetadataListener;

      private FrameMetadataListener() {
      }

      @Override
      public void handleMessage(int var1, Object var2) {
         if (var1 != 7) {
            if (var1 != 8) {
               if (var1 == 10000) {
                  var2 = var2;
                  if (var2 == null) {
                     this.internalVideoFrameMetadataListener = null;
                     this.internalCameraMotionListener = null;
                  } else {
                     this.internalVideoFrameMetadataListener = var2.getVideoFrameMetadataListener();
                     this.internalCameraMotionListener = var2.getCameraMotionListener();
                  }
               }
            } else {
               this.cameraMotionListener = (CameraMotionListener)var2;
            }
         } else {
            this.videoFrameMetadataListener = (VideoFrameMetadataListener)var2;
         }
      }

      @Override
      public void onCameraMotion(long var1, float[] var3) {
         CameraMotionListener var4 = this.internalCameraMotionListener;
         if (var4 != null) {
            var4.onCameraMotion(var1, var3);
         }

         var4 = this.cameraMotionListener;
         if (var4 != null) {
            var4.onCameraMotion(var1, var3);
         }
      }

      @Override
      public void onCameraMotionReset() {
         CameraMotionListener var1 = this.internalCameraMotionListener;
         if (var1 != null) {
            var1.onCameraMotionReset();
         }

         var1 = this.cameraMotionListener;
         if (var1 != null) {
            var1.onCameraMotionReset();
         }
      }

      @Override
      public void onVideoFrameAboutToBeRendered(long var1, long var3, Format var5, MediaFormat var6) {
         VideoFrameMetadataListener var7 = this.internalVideoFrameMetadataListener;
         if (var7 != null) {
            var7.onVideoFrameAboutToBeRendered(var1, var3, var5, var6);
         }

         var7 = this.videoFrameMetadataListener;
         if (var7 != null) {
            var7.onVideoFrameAboutToBeRendered(var1, var3, var5, var6);
         }
      }
   }

   private static final class MediaSourceHolderSnapshot implements MediaSourceInfoHolder {
      private Timeline timeline;
      private final Object uid;

      public MediaSourceHolderSnapshot(Object var1, Timeline var2) {
         this.uid = var1;
         this.timeline = var2;
      }

      @Override
      public Timeline getTimeline() {
         return this.timeline;
      }

      @Override
      public Object getUid() {
         return this.uid;
      }
   }
}
