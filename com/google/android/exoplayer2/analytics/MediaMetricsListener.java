package com.google.android.exoplayer2.analytics;

import android.content.Context;
import android.media.DeniedByServerException;
import android.media.MediaDrmResetException;
import android.media.NotProvisionedException;
import android.media.MediaCodec.CryptoException;
import android.media.MediaDrm.MediaDrmStateException;
import android.media.metrics.LogSessionId;
import android.media.metrics.MediaMetricsManager;
import android.media.metrics.PlaybackSession;
import android.media.metrics.PlaybackMetrics.Builder;
import android.os.SystemClock;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.util.Pair;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.TracksInfo;
import com.google.android.exoplayer2.audio.AudioSink;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.drm.DefaultDrmSessionManager;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.drm.UnsupportedDrmException;
import com.google.android.exoplayer2.mediacodec.MediaCodecDecoderException;
import com.google.android.exoplayer2.mediacodec.MediaCodecRenderer;
import com.google.android.exoplayer2.source.LoadEventInfo;
import com.google.android.exoplayer2.source.MediaLoadData;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.upstream.FileDataSource.FileDataSourceException;
import com.google.android.exoplayer2.upstream.HttpDataSource.HttpDataSourceException;
import com.google.android.exoplayer2.upstream.HttpDataSource.InvalidContentTypeException;
import com.google.android.exoplayer2.upstream.HttpDataSource.InvalidResponseCodeException;
import com.google.android.exoplayer2.upstream.UdpDataSource.UdpDataSourceException;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.NetworkTypeObserver;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.video.VideoSize;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.UnmodifiableIterator;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.UUID;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

public final class MediaMetricsListener implements AnalyticsListener, PlaybackSessionManager.Listener {
   private String activeSessionId;
   private int audioUnderruns;
   private final HashMap<String, Long> bandwidthBytes;
   private final HashMap<String, Long> bandwidthTimeMs;
   private final Context context;
   private Format currentAudioFormat;
   private int currentNetworkType;
   private int currentPlaybackState;
   private Format currentTextFormat;
   private Format currentVideoFormat;
   private int discontinuityReason;
   private int droppedFrames;
   private boolean hasFatalError;
   private int ioErrorType;
   private boolean isSeeking;
   private Builder metricsBuilder;
   private MediaMetricsListener.PendingFormatUpdate pendingAudioFormat;
   private PlaybackException pendingPlayerError;
   private MediaMetricsListener.PendingFormatUpdate pendingTextFormat;
   private MediaMetricsListener.PendingFormatUpdate pendingVideoFormat;
   private final Timeline.Period period;
   private final PlaybackSession playbackSession;
   private int playedFrames;
   private boolean reportedEventsForCurrentSession;
   private final PlaybackSessionManager sessionManager;
   private final long startTimeMs;
   private final Timeline.Window window;

   private MediaMetricsListener(Context var1, PlaybackSession var2) {
      this.context = var1.getApplicationContext();
      this.playbackSession = var2;
      this.window = new Timeline.Window();
      this.period = new Timeline.Period();
      this.bandwidthBytes = new HashMap<>();
      this.bandwidthTimeMs = new HashMap<>();
      this.startTimeMs = SystemClock.elapsedRealtime();
      this.currentPlaybackState = 0;
      this.currentNetworkType = 0;
      DefaultPlaybackSessionManager var3 = new DefaultPlaybackSessionManager();
      this.sessionManager = var3;
      var3.setListener(this);
   }

   @EnsuresNonNullIf(
      expression = {"#1"},
      result = true
   )
   private boolean canReportPendingFormatUpdate(MediaMetricsListener.PendingFormatUpdate var1) {
      boolean var2;
      if (var1 != null && var1.sessionId.equals(this.sessionManager.getActiveSessionId())) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public static MediaMetricsListener create(Context var0) {
      MediaMetricsManager var1 = (MediaMetricsManager)var0.getSystemService("media_metrics");
      MediaMetricsListener var2;
      if (var1 == null) {
         var2 = null;
      } else {
         var2 = new MediaMetricsListener(var0, var1.createPlaybackSession());
      }

      return var2;
   }

   private void finishCurrentSession() {
      Builder var4 = this.metricsBuilder;
      if (var4 != null && this.reportedEventsForCurrentSession) {
         var4.setAudioUnderrunCount(this.audioUnderruns);
         this.metricsBuilder.setVideoFramesDropped(this.droppedFrames);
         this.metricsBuilder.setVideoFramesPlayed(this.playedFrames);
         Long var5 = this.bandwidthTimeMs.get(this.activeSessionId);
         var4 = this.metricsBuilder;
         long var2;
         if (var5 == null) {
            var2 = 0L;
         } else {
            var2 = var5;
         }

         var4.setNetworkTransferDurationMillis(var2);
         Long var8 = this.bandwidthBytes.get(this.activeSessionId);
         Builder var9 = this.metricsBuilder;
         if (var8 == null) {
            var2 = 0L;
         } else {
            var2 = var8;
         }

         var9.setNetworkBytesRead(var2);
         Builder var10 = this.metricsBuilder;
         byte var1;
         if (var8 != null && var8 > 0L) {
            var1 = 1;
         } else {
            var1 = 0;
         }

         var10.setStreamSource(var1);
         this.playbackSession.reportPlaybackMetrics(this.metricsBuilder.build());
      }

      this.metricsBuilder = null;
      this.activeSessionId = null;
      this.audioUnderruns = 0;
      this.droppedFrames = 0;
      this.playedFrames = 0;
      this.currentVideoFormat = null;
      this.currentAudioFormat = null;
      this.currentTextFormat = null;
      this.reportedEventsForCurrentSession = false;
   }

   private static int getDrmErrorCode(int var0) {
      switch (Util.getErrorCodeForMediaDrmErrorCode(var0)) {
         case 6002:
            return 24;
         case 6003:
            return 28;
         case 6004:
            return 25;
         case 6005:
            return 26;
         default:
            return 27;
      }
   }

   private static DrmInitData getDrmInitData(ImmutableList<TracksInfo.TrackGroupInfo> var0) {
      UnmodifiableIterator var2 = var0.iterator();

      while (var2.hasNext()) {
         TracksInfo.TrackGroupInfo var4 = (TracksInfo.TrackGroupInfo)var2.next();
         TrackGroup var5 = var4.getTrackGroup();

         for (int var1 = 0; var1 < var5.length; var1++) {
            if (var4.isTrackSelected(var1)) {
               DrmInitData var3 = var5.getFormat(var1).drmInitData;
               if (var3 != null) {
                  return var3;
               }
            }
         }
      }

      return null;
   }

   private static int getDrmType(DrmInitData var0) {
      for (int var1 = 0; var1 < var0.schemeDataCount; var1++) {
         UUID var2 = var0.get(var1).uuid;
         if (var2.equals(C.WIDEVINE_UUID)) {
            return 3;
         }

         if (var2.equals(C.PLAYREADY_UUID)) {
            return 2;
         }

         if (var2.equals(C.CLEARKEY_UUID)) {
            return 6;
         }
      }

      return 1;
   }

   private static MediaMetricsListener.ErrorInfo getErrorInfo(PlaybackException var0, Context var1, boolean var2) {
      if (var0.errorCode == 1001) {
         return new MediaMetricsListener.ErrorInfo(20, 0);
      } else {
         boolean var3;
         int var4;
         if (var0 instanceof ExoPlaybackException) {
            ExoPlaybackException var5 = (ExoPlaybackException)var0;
            if (var5.type == 1) {
               var3 = 1;
            } else {
               var3 = 0;
            }

            var4 = var5.rendererFormatSupport;
         } else {
            var4 = 0;
            var3 = 0;
         }

         Throwable var13 = (Throwable)Assertions.checkNotNull(var0.getCause());
         if (var13 instanceof IOException) {
            if (var13 instanceof InvalidResponseCodeException) {
               return new MediaMetricsListener.ErrorInfo(5, ((InvalidResponseCodeException)var13).responseCode);
            } else if (!(var13 instanceof InvalidContentTypeException) && !(var13 instanceof ParserException)) {
               var2 = var13 instanceof HttpDataSourceException;
               if (var2 || var13 instanceof UdpDataSourceException) {
                  if (NetworkTypeObserver.getInstance(var1).getNetworkType() == 1) {
                     return new MediaMetricsListener.ErrorInfo(3, 0);
                  } else {
                     Throwable var8 = var13.getCause();
                     if (var8 instanceof UnknownHostException) {
                        return new MediaMetricsListener.ErrorInfo(6, 0);
                     } else if (var8 instanceof SocketTimeoutException) {
                        return new MediaMetricsListener.ErrorInfo(7, 0);
                     } else {
                        return var2 && ((HttpDataSourceException)var13).type == 1
                           ? new MediaMetricsListener.ErrorInfo(4, 0)
                           : new MediaMetricsListener.ErrorInfo(8, 0);
                     }
                  }
               } else if (var0.errorCode == 1002) {
                  return new MediaMetricsListener.ErrorInfo(21, 0);
               } else if (var13 instanceof DrmSession.DrmSessionException) {
                  Throwable var7 = (Throwable)Assertions.checkNotNull(var13.getCause());
                  if (Util.SDK_INT >= 21 && var7 instanceof MediaDrmStateException) {
                     var3 = Util.getErrorCodeFromPlatformDiagnosticsInfo(((MediaDrmStateException)var7).getDiagnosticInfo());
                     return new MediaMetricsListener.ErrorInfo(getDrmErrorCode(var3), var3);
                  } else if (Util.SDK_INT >= 23 && var7 instanceof MediaDrmResetException) {
                     return new MediaMetricsListener.ErrorInfo(27, 0);
                  } else if (Util.SDK_INT >= 18 && var7 instanceof NotProvisionedException) {
                     return new MediaMetricsListener.ErrorInfo(24, 0);
                  } else if (Util.SDK_INT >= 18 && var7 instanceof DeniedByServerException) {
                     return new MediaMetricsListener.ErrorInfo(29, 0);
                  } else if (var7 instanceof UnsupportedDrmException) {
                     return new MediaMetricsListener.ErrorInfo(23, 0);
                  } else {
                     return var7 instanceof DefaultDrmSessionManager.MissingSchemeDataException
                        ? new MediaMetricsListener.ErrorInfo(28, 0)
                        : new MediaMetricsListener.ErrorInfo(30, 0);
                  }
               } else if (var13 instanceof FileDataSourceException && var13.getCause() instanceof FileNotFoundException) {
                  Throwable var6 = ((Throwable)Assertions.checkNotNull(var13.getCause())).getCause();
                  return Util.SDK_INT >= 21 && var6 instanceof ErrnoException && ((ErrnoException)var6).errno == OsConstants.EACCES
                     ? new MediaMetricsListener.ErrorInfo(32, 0)
                     : new MediaMetricsListener.ErrorInfo(31, 0);
               } else {
                  return new MediaMetricsListener.ErrorInfo(9, 0);
               }
            } else {
               byte var11;
               if (var2) {
                  var11 = 10;
               } else {
                  var11 = 11;
               }

               return new MediaMetricsListener.ErrorInfo(var11, 0);
            }
         } else if (!var3 || var4 != 0 && var4 != 1) {
            if (var3 && var4 == 3) {
               return new MediaMetricsListener.ErrorInfo(15, 0);
            } else if (var3 && var4 == 2) {
               return new MediaMetricsListener.ErrorInfo(23, 0);
            } else if (var13 instanceof MediaCodecRenderer.DecoderInitializationException) {
               return new MediaMetricsListener.ErrorInfo(
                  13, Util.getErrorCodeFromPlatformDiagnosticsInfo(((MediaCodecRenderer.DecoderInitializationException)var13).diagnosticInfo)
               );
            } else if (var13 instanceof MediaCodecDecoderException) {
               return new MediaMetricsListener.ErrorInfo(14, Util.getErrorCodeFromPlatformDiagnosticsInfo(((MediaCodecDecoderException)var13).diagnosticInfo));
            } else if (var13 instanceof OutOfMemoryError) {
               return new MediaMetricsListener.ErrorInfo(14, 0);
            } else if (var13 instanceof AudioSink.InitializationException) {
               return new MediaMetricsListener.ErrorInfo(17, ((AudioSink.InitializationException)var13).audioTrackState);
            } else if (var13 instanceof AudioSink.WriteException) {
               return new MediaMetricsListener.ErrorInfo(18, ((AudioSink.WriteException)var13).errorCode);
            } else if (Util.SDK_INT >= 16 && var13 instanceof CryptoException) {
               var3 = ((CryptoException)var13).getErrorCode();
               return new MediaMetricsListener.ErrorInfo(getDrmErrorCode(var3), var3);
            } else {
               return new MediaMetricsListener.ErrorInfo(22, 0);
            }
         } else {
            return new MediaMetricsListener.ErrorInfo(35, 0);
         }
      }
   }

   private static Pair<String, String> getLanguageAndRegion(String var0) {
      String[] var2 = Util.split(var0, "-");
      String var1 = var2[0];
      if (var2.length >= 2) {
         var0 = var2[1];
      } else {
         var0 = null;
      }

      return Pair.create(var1, var0);
   }

   private static int getNetworkType(Context var0) {
      switch (NetworkTypeObserver.getInstance(var0).getNetworkType()) {
         case 0:
            return 0;
         case 1:
            return 9;
         case 2:
            return 2;
         case 3:
            return 4;
         case 4:
            return 5;
         case 5:
            return 6;
         case 6:
         case 8:
         default:
            return 1;
         case 7:
            return 3;
         case 9:
            return 8;
         case 10:
            return 7;
      }
   }

   private static int getStreamType(MediaItem var0) {
      if (var0.localConfiguration == null) {
         return 0;
      } else {
         int var1 = Util.inferContentTypeForUriAndMimeType(var0.localConfiguration.uri, var0.localConfiguration.mimeType);
         if (var1 != 0) {
            if (var1 != 1) {
               return var1 != 2 ? 1 : 4;
            } else {
               return 5;
            }
         } else {
            return 3;
         }
      }
   }

   private static int getTrackChangeReason(int var0) {
      if (var0 != 1) {
         if (var0 != 2) {
            return var0 != 3 ? 1 : 4;
         } else {
            return 3;
         }
      } else {
         return 2;
      }
   }

   private void maybeAddSessions(AnalyticsListener.Events var1) {
      for (int var2 = 0; var2 < var1.size(); var2++) {
         int var3 = var1.get(var2);
         AnalyticsListener.EventTime var4 = var1.getEventTime(var3);
         if (var3 == 0) {
            this.sessionManager.updateSessionsWithTimelineChange(var4);
         } else if (var3 == 11) {
            this.sessionManager.updateSessionsWithDiscontinuity(var4, this.discontinuityReason);
         } else {
            this.sessionManager.updateSessions(var4);
         }
      }
   }

   private void maybeReportNetworkChange(long var1) {
      int var3 = getNetworkType(this.context);
      if (var3 != this.currentNetworkType) {
         this.currentNetworkType = var3;
         this.playbackSession
            .reportNetworkEvent(
               new android.media.metrics.NetworkEvent.Builder().setNetworkType(var3).setTimeSinceCreatedMillis(var1 - this.startTimeMs).build()
            );
      }
   }

   private void maybeReportPlaybackError(long var1) {
      PlaybackException var4 = this.pendingPlayerError;
      if (var4 != null) {
         Context var5 = this.context;
         boolean var3;
         if (this.ioErrorType == 4) {
            var3 = true;
         } else {
            var3 = false;
         }

         MediaMetricsListener.ErrorInfo var6 = getErrorInfo(var4, var5, var3);
         this.playbackSession
            .reportPlaybackErrorEvent(
               new android.media.metrics.PlaybackErrorEvent.Builder()
                  .setTimeSinceCreatedMillis(var1 - this.startTimeMs)
                  .setErrorCode(var6.errorCode)
                  .setSubErrorCode(var6.subErrorCode)
                  .setException(var4)
                  .build()
            );
         this.reportedEventsForCurrentSession = true;
         this.pendingPlayerError = null;
      }
   }

   private void maybeReportPlaybackStateChange(Player var1, AnalyticsListener.Events var2, long var3) {
      if (var1.getPlaybackState() != 2) {
         this.isSeeking = false;
      }

      if (var1.getPlayerError() == null) {
         this.hasFatalError = false;
      } else if (var2.contains(10)) {
         this.hasFatalError = true;
      }

      int var5 = this.resolveNewPlaybackState(var1);
      if (this.currentPlaybackState != var5) {
         this.currentPlaybackState = var5;
         this.reportedEventsForCurrentSession = true;
         this.playbackSession
            .reportPlaybackStateEvent(
               new android.media.metrics.PlaybackStateEvent.Builder()
                  .setState(this.currentPlaybackState)
                  .setTimeSinceCreatedMillis(var3 - this.startTimeMs)
                  .build()
            );
      }
   }

   private void maybeReportTrackChanges(Player var1, AnalyticsListener.Events var2, long var3) {
      if (var2.contains(2)) {
         TracksInfo var8 = var1.getCurrentTracksInfo();
         boolean var5 = var8.isTypeSelected(2);
         boolean var6 = var8.isTypeSelected(1);
         boolean var7 = var8.isTypeSelected(3);
         if (var5 || var6 || var7) {
            if (!var5) {
               this.maybeUpdateVideoFormat(var3, null, 0);
            }

            if (!var6) {
               this.maybeUpdateAudioFormat(var3, null, 0);
            }

            if (!var7) {
               this.maybeUpdateTextFormat(var3, null, 0);
            }
         }
      }

      if (this.canReportPendingFormatUpdate(this.pendingVideoFormat) && this.pendingVideoFormat.format.height != -1) {
         this.maybeUpdateVideoFormat(var3, this.pendingVideoFormat.format, this.pendingVideoFormat.selectionReason);
         this.pendingVideoFormat = null;
      }

      if (this.canReportPendingFormatUpdate(this.pendingAudioFormat)) {
         this.maybeUpdateAudioFormat(var3, this.pendingAudioFormat.format, this.pendingAudioFormat.selectionReason);
         this.pendingAudioFormat = null;
      }

      if (this.canReportPendingFormatUpdate(this.pendingTextFormat)) {
         this.maybeUpdateTextFormat(var3, this.pendingTextFormat.format, this.pendingTextFormat.selectionReason);
         this.pendingTextFormat = null;
      }
   }

   private void maybeUpdateAudioFormat(long var1, Format var3, int var4) {
      if (!Util.areEqual(this.currentAudioFormat, var3)) {
         if (this.currentAudioFormat == null && var4 == 0) {
            var4 = 1;
         }

         this.currentAudioFormat = var3;
         this.reportTrackChangeEvent(0, var1, var3, var4);
      }
   }

   private void maybeUpdateMetricsBuilderValues(Player var1, AnalyticsListener.Events var2) {
      if (var2.contains(0)) {
         AnalyticsListener.EventTime var3 = var2.getEventTime(0);
         if (this.metricsBuilder != null) {
            this.maybeUpdateTimelineMetadata(var3.timeline, var3.mediaPeriodId);
         }
      }

      if (var2.contains(2) && this.metricsBuilder != null) {
         DrmInitData var4 = getDrmInitData(var1.getCurrentTracksInfo().getTrackGroupInfos());
         if (var4 != null) {
            ((Builder)Util.castNonNull(this.metricsBuilder)).setDrmType(getDrmType(var4));
         }
      }

      if (var2.contains(1011)) {
         this.audioUnderruns++;
      }
   }

   private void maybeUpdateTextFormat(long var1, Format var3, int var4) {
      if (!Util.areEqual(this.currentTextFormat, var3)) {
         if (this.currentTextFormat == null && var4 == 0) {
            var4 = 1;
         }

         this.currentTextFormat = var3;
         this.reportTrackChangeEvent(2, var1, var3, var4);
      }
   }

   @RequiresNonNull({"metricsBuilder"})
   private void maybeUpdateTimelineMetadata(Timeline var1, MediaSource.MediaPeriodId var2) {
      Builder var4 = this.metricsBuilder;
      if (var2 != null) {
         int var3 = var1.getIndexOfPeriod(var2.periodUid);
         if (var3 != -1) {
            var1.getPeriod(var3, this.period);
            var1.getWindow(this.period.windowIndex, this.window);
            var4.setStreamType(getStreamType(this.window.mediaItem));
            if (this.window.durationUs != -9223372036854775807L && !this.window.isPlaceholder && !this.window.isDynamic && !this.window.isLive()) {
               var4.setMediaDurationMillis(this.window.getDurationMs());
            }

            byte var5;
            if (this.window.isLive()) {
               var5 = 2;
            } else {
               var5 = 1;
            }

            var4.setPlaybackType(var5);
            this.reportedEventsForCurrentSession = true;
         }
      }
   }

   private void maybeUpdateVideoFormat(long var1, Format var3, int var4) {
      if (!Util.areEqual(this.currentVideoFormat, var3)) {
         if (this.currentVideoFormat == null && var4 == 0) {
            var4 = 1;
         }

         this.currentVideoFormat = var3;
         this.reportTrackChangeEvent(1, var1, var3, var4);
      }
   }

   private void reportTrackChangeEvent(int var1, long var2, Format var4, int var5) {
      android.media.metrics.TrackChangeEvent.Builder var7 = new android.media.metrics.TrackChangeEvent.Builder(var1)
         .setTimeSinceCreatedMillis(var2 - this.startTimeMs);
      if (var4 != null) {
         var7.setTrackState(1);
         var7.setTrackChangeReason(getTrackChangeReason(var5));
         if (var4.containerMimeType != null) {
            var7.setContainerMimeType(var4.containerMimeType);
         }

         if (var4.sampleMimeType != null) {
            var7.setSampleMimeType(var4.sampleMimeType);
         }

         if (var4.codecs != null) {
            var7.setCodecName(var4.codecs);
         }

         if (var4.bitrate != -1) {
            var7.setBitrate(var4.bitrate);
         }

         if (var4.width != -1) {
            var7.setWidth(var4.width);
         }

         if (var4.height != -1) {
            var7.setHeight(var4.height);
         }

         if (var4.channelCount != -1) {
            var7.setChannelCount(var4.channelCount);
         }

         if (var4.sampleRate != -1) {
            var7.setAudioSampleRate(var4.sampleRate);
         }

         if (var4.language != null) {
            Pair var6 = getLanguageAndRegion(var4.language);
            var7.setLanguage((String)var6.first);
            if (var6.second != null) {
               var7.setLanguageRegion((String)var6.second);
            }
         }

         if (var4.frameRate != -1.0F) {
            var7.setVideoFrameRate(var4.frameRate);
         }
      } else {
         var7.setTrackState(0);
      }

      this.reportedEventsForCurrentSession = true;
      this.playbackSession.reportTrackChangeEvent(var7.build());
   }

   private int resolveNewPlaybackState(Player var1) {
      int var3 = var1.getPlaybackState();
      if (this.isSeeking) {
         return 5;
      } else if (this.hasFatalError) {
         return 13;
      } else if (var3 == 4) {
         return 11;
      } else if (var3 == 2) {
         int var4 = this.currentPlaybackState;
         if (var4 == 0 || var4 == 2) {
            return 2;
         } else if (!var1.getPlayWhenReady()) {
            return 7;
         } else {
            byte var5;
            if (var1.getPlaybackSuppressionReason() != 0) {
               var5 = 10;
            } else {
               var5 = 6;
            }

            return var5;
         }
      } else {
         byte var2 = 3;
         if (var3 == 3) {
            if (!var1.getPlayWhenReady()) {
               return 4;
            } else {
               if (var1.getPlaybackSuppressionReason() != 0) {
                  var2 = 9;
               }

               return var2;
            }
         } else {
            return var3 == 1 && this.currentPlaybackState != 0 ? 12 : this.currentPlaybackState;
         }
      }
   }

   public LogSessionId getLogSessionId() {
      return this.playbackSession.getSessionId();
   }

   @Override
   public void onAdPlaybackStarted(AnalyticsListener.EventTime var1, String var2, String var3) {
   }

   @Override
   public void onBandwidthEstimate(AnalyticsListener.EventTime var1, int var2, long var3, long var5) {
      if (var1.mediaPeriodId != null) {
         String var12 = this.sessionManager.getSessionForMediaPeriodId(var1.timeline, (MediaSource.MediaPeriodId)Assertions.checkNotNull(var1.mediaPeriodId));
         Long var11 = this.bandwidthBytes.get(var12);
         Long var9 = this.bandwidthTimeMs.get(var12);
         HashMap var10 = this.bandwidthBytes;
         long var7 = 0L;
         if (var11 == null) {
            var5 = 0L;
         } else {
            var5 = var11;
         }

         var10.put(var12, var5 + var3);
         var10 = this.bandwidthTimeMs;
         if (var9 == null) {
            var3 = var7;
         } else {
            var3 = var9;
         }

         var10.put(var12, var3 + (long)var2);
      }
   }

   @Override
   public void onDownstreamFormatChanged(AnalyticsListener.EventTime var1, MediaLoadData var2) {
      if (var1.mediaPeriodId != null) {
         MediaMetricsListener.PendingFormatUpdate var4 = new MediaMetricsListener.PendingFormatUpdate(
            (Format)Assertions.checkNotNull(var2.trackFormat),
            var2.trackSelectionReason,
            this.sessionManager.getSessionForMediaPeriodId(var1.timeline, (MediaSource.MediaPeriodId)Assertions.checkNotNull(var1.mediaPeriodId))
         );
         int var3 = var2.trackType;
         if (var3 != 0) {
            if (var3 == 1) {
               this.pendingAudioFormat = var4;
               return;
            }

            if (var3 != 2) {
               if (var3 == 3) {
                  this.pendingTextFormat = var4;
               }

               return;
            }
         }

         this.pendingVideoFormat = var4;
      }
   }

   @Override
   public void onEvents(Player var1, AnalyticsListener.Events var2) {
      if (var2.size() != 0) {
         this.maybeAddSessions(var2);
         long var3 = SystemClock.elapsedRealtime();
         this.maybeUpdateMetricsBuilderValues(var1, var2);
         this.maybeReportPlaybackError(var3);
         this.maybeReportTrackChanges(var1, var2, var3);
         this.maybeReportNetworkChange(var3);
         this.maybeReportPlaybackStateChange(var1, var2, var3);
         if (var2.contains(1028)) {
            this.sessionManager.finishAllSessions(var2.getEventTime(1028));
         }
      }
   }

   @Override
   public void onLoadError(AnalyticsListener.EventTime var1, LoadEventInfo var2, MediaLoadData var3, IOException var4, boolean var5) {
      this.ioErrorType = var3.dataType;
   }

   @Override
   public void onPlayerError(AnalyticsListener.EventTime var1, PlaybackException var2) {
      this.pendingPlayerError = var2;
   }

   @Override
   public void onPositionDiscontinuity(AnalyticsListener.EventTime var1, Player.PositionInfo var2, Player.PositionInfo var3, int var4) {
      if (var4 == 1) {
         this.isSeeking = true;
      }

      this.discontinuityReason = var4;
   }

   @Override
   public void onSessionActive(AnalyticsListener.EventTime var1, String var2) {
      if (var1.mediaPeriodId == null || !var1.mediaPeriodId.isAd()) {
         this.finishCurrentSession();
         this.activeSessionId = var2;
         this.metricsBuilder = new Builder().setPlayerName("ExoPlayerLib").setPlayerVersion("2.17.1");
         this.maybeUpdateTimelineMetadata(var1.timeline, var1.mediaPeriodId);
      }
   }

   @Override
   public void onSessionCreated(AnalyticsListener.EventTime var1, String var2) {
   }

   @Override
   public void onSessionFinished(AnalyticsListener.EventTime var1, String var2, boolean var3) {
      if ((var1.mediaPeriodId == null || !var1.mediaPeriodId.isAd()) && var2.equals(this.activeSessionId)) {
         this.finishCurrentSession();
      }

      this.bandwidthTimeMs.remove(var2);
      this.bandwidthBytes.remove(var2);
   }

   @Override
   public void onVideoDisabled(AnalyticsListener.EventTime var1, DecoderCounters var2) {
      this.droppedFrames = this.droppedFrames + var2.droppedBufferCount;
      this.playedFrames = this.playedFrames + var2.renderedOutputBufferCount;
   }

   @Override
   public void onVideoSizeChanged(AnalyticsListener.EventTime var1, VideoSize var2) {
      MediaMetricsListener.PendingFormatUpdate var3 = this.pendingVideoFormat;
      if (var3 != null && var3.format.height == -1) {
         this.pendingVideoFormat = new MediaMetricsListener.PendingFormatUpdate(
            var3.format.buildUpon().setWidth(var2.width).setHeight(var2.height).build(), var3.selectionReason, var3.sessionId
         );
      }
   }

   private static final class ErrorInfo {
      public final int errorCode;
      public final int subErrorCode;

      public ErrorInfo(int var1, int var2) {
         this.errorCode = var1;
         this.subErrorCode = var2;
      }
   }

   private static final class PendingFormatUpdate {
      public final Format format;
      public final int selectionReason;
      public final String sessionId;

      public PendingFormatUpdate(Format var1, int var2, String var3) {
         this.format = var1;
         this.selectionReason = var2;
         this.sessionId = var3;
      }
   }
}
