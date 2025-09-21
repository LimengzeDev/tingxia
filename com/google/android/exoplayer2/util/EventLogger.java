package com.google.android.exoplayer2.util;

import android.text.TextUtils;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.Player.PositionInfo;
import com.google.android.exoplayer2.RendererCapabilities.-CC;
import com.google.android.exoplayer2.Timeline.Period;
import com.google.android.exoplayer2.Timeline.Window;
import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime;
import com.google.android.exoplayer2.audio.AudioAttributes;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.decoder.DecoderReuseEvaluation;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.LoadEventInfo;
import com.google.android.exoplayer2.source.MediaLoadData;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.MappingTrackSelector;
import com.google.android.exoplayer2.trackselection.TrackSelection;
import com.google.android.exoplayer2.trackselection.TrackSelectionArray;
import com.google.android.exoplayer2.video.VideoSize;
import java.io.IOException;
import java.text.NumberFormat;
import java.util.Locale;

public class EventLogger implements AnalyticsListener {
   private static final String DEFAULT_TAG = "EventLogger";
   private static final int MAX_TIMELINE_ITEM_LINES = 3;
   private static final NumberFormat TIME_FORMAT;
   private final Period period;
   private final long startTimeMs;
   private final String tag;
   private final MappingTrackSelector trackSelector;
   private final Window window;

   static {
      NumberFormat var0 = NumberFormat.getInstance(Locale.US);
      TIME_FORMAT = var0;
      var0.setMinimumFractionDigits(2);
      var0.setMaximumFractionDigits(2);
      var0.setGroupingUsed(false);
   }

   public EventLogger(MappingTrackSelector var1) {
      this(var1, "EventLogger");
   }

   public EventLogger(MappingTrackSelector var1, String var2) {
      this.trackSelector = var1;
      this.tag = var2;
      this.window = new Window();
      this.period = new Period();
      this.startTimeMs = android.os.SystemClock.elapsedRealtime();
   }

   private static String getAdaptiveSupportString(int var0, int var1) {
      if (var0 < 2) {
         return "N/A";
      } else if (var1 != 0) {
         if (var1 != 8) {
            if (var1 == 16) {
               return "YES";
            } else {
               throw new IllegalStateException();
            }
         } else {
            return "YES_NOT_SEAMLESS";
         }
      } else {
         return "NO";
      }
   }

   private static String getDiscontinuityReasonString(int var0) {
      if (var0 != 0) {
         if (var0 != 1) {
            if (var0 != 2) {
               if (var0 != 3) {
                  if (var0 != 4) {
                     return var0 != 5 ? "?" : "INTERNAL";
                  } else {
                     return "REMOVE";
                  }
               } else {
                  return "SKIP";
               }
            } else {
               return "SEEK_ADJUSTMENT";
            }
         } else {
            return "SEEK";
         }
      } else {
         return "AUTO_TRANSITION";
      }
   }

   private String getEventString(EventTime var1, String var2, String var3, Throwable var4) {
      String var5 = this.getEventTimeString(var1);
      StringBuilder var6 = new StringBuilder(String.valueOf(var2).length() + 2 + String.valueOf(var5).length());
      var6.append(var2);
      var6.append(" [");
      var6.append(var5);
      String var7 = var6.toString();
      var2 = var7;
      if (var4 instanceof PlaybackException) {
         var2 = String.valueOf(var7);
         String var8 = ((PlaybackException)var4).getErrorCodeName();
         StringBuilder var19 = new StringBuilder(String.valueOf(var2).length() + 12 + String.valueOf(var8).length());
         var19.append(var2);
         var19.append(", errorCode=");
         var19.append(var8);
         var2 = var19.toString();
      }

      String var9 = var2;
      if (var3 != null) {
         String var10 = String.valueOf(var2);
         StringBuilder var14 = new StringBuilder(String.valueOf(var10).length() + 2 + String.valueOf(var3).length());
         var14.append(var10);
         var14.append(", ");
         var14.append(var3);
         var9 = var14.toString();
      }

      var3 = Log.getThrowableString(var4);
      var2 = var9;
      if (!TextUtils.isEmpty(var3)) {
         String var11 = String.valueOf(var9);
         var3 = var3.replace("\n", "\n  ");
         StringBuilder var16 = new StringBuilder(String.valueOf(var11).length() + 4 + String.valueOf(var3).length());
         var16.append(var11);
         var16.append("\n  ");
         var16.append(var3);
         var16.append('\n');
         var2 = var16.toString();
      }

      return String.valueOf(var2).concat("]");
   }

   private String getEventTimeString(EventTime var1) {
      int var2 = var1.windowIndex;
      StringBuilder var3 = new StringBuilder(18);
      var3.append("window=");
      var3.append(var2);
      String var4 = var3.toString();
      String var10 = var4;
      if (var1.mediaPeriodId != null) {
         var4 = String.valueOf(var4);
         var2 = var1.timeline.getIndexOfPeriod(var1.mediaPeriodId.periodUid);
         var3 = new StringBuilder(String.valueOf(var4).length() + 20);
         var3.append(var4);
         var3.append(", period=");
         var3.append(var2);
         var4 = var3.toString();
         var10 = var4;
         if (var1.mediaPeriodId.isAd()) {
            String var12 = String.valueOf(var4);
            var2 = var1.mediaPeriodId.adGroupIndex;
            StringBuilder var16 = new StringBuilder(String.valueOf(var12).length() + 21);
            var16.append(var12);
            var16.append(", adGroup=");
            var16.append(var2);
            var4 = String.valueOf(var16.toString());
            var2 = var1.mediaPeriodId.adIndexInAdGroup;
            var3 = new StringBuilder(String.valueOf(var4).length() + 16);
            var3.append(var4);
            var3.append(", ad=");
            var3.append(var2);
            var10 = var3.toString();
         }
      }

      var4 = getTimeString(var1.realtimeMs - this.startTimeMs);
      String var6 = getTimeString(var1.eventPlaybackPositionMs);
      StringBuilder var5 = new StringBuilder(String.valueOf(var4).length() + 23 + String.valueOf(var6).length() + String.valueOf(var10).length());
      var5.append("eventTime=");
      var5.append(var4);
      var5.append(", mediaPos=");
      var5.append(var6);
      var5.append(", ");
      var5.append(var10);
      return var5.toString();
   }

   private static String getMediaItemTransitionReasonString(int var0) {
      if (var0 != 0) {
         if (var0 != 1) {
            if (var0 != 2) {
               return var0 != 3 ? "?" : "PLAYLIST_CHANGED";
            } else {
               return "SEEK";
            }
         } else {
            return "AUTO";
         }
      } else {
         return "REPEAT";
      }
   }

   private static String getPlayWhenReadyChangeReasonString(int var0) {
      if (var0 != 1) {
         if (var0 != 2) {
            if (var0 != 3) {
               if (var0 != 4) {
                  return var0 != 5 ? "?" : "END_OF_MEDIA_ITEM";
               } else {
                  return "REMOTE";
               }
            } else {
               return "AUDIO_BECOMING_NOISY";
            }
         } else {
            return "AUDIO_FOCUS_LOSS";
         }
      } else {
         return "USER_REQUEST";
      }
   }

   private static String getPlaybackSuppressionReasonString(int var0) {
      if (var0 != 0) {
         return var0 != 1 ? "?" : "TRANSIENT_AUDIO_FOCUS_LOSS";
      } else {
         return "NONE";
      }
   }

   private static String getRepeatModeString(int var0) {
      if (var0 != 0) {
         if (var0 != 1) {
            return var0 != 2 ? "?" : "ALL";
         } else {
            return "ONE";
         }
      } else {
         return "OFF";
      }
   }

   private static String getStateString(int var0) {
      if (var0 != 1) {
         if (var0 != 2) {
            if (var0 != 3) {
               return var0 != 4 ? "?" : "ENDED";
            } else {
               return "READY";
            }
         } else {
            return "BUFFERING";
         }
      } else {
         return "IDLE";
      }
   }

   private static String getTimeString(long var0) {
      String var2;
      if (var0 == -9223372036854775807L) {
         var2 = "?";
      } else {
         var2 = TIME_FORMAT.format((double)((float)var0 / 1000.0F));
      }

      return var2;
   }

   private static String getTimelineChangeReasonString(int var0) {
      if (var0 != 0) {
         return var0 != 1 ? "?" : "SOURCE_UPDATE";
      } else {
         return "PLAYLIST_CHANGED";
      }
   }

   private static String getTrackStatusString(TrackSelection var0, TrackGroup var1, int var2) {
      boolean var3;
      if (var0 != null && var0.getTrackGroup().equals(var1) && var0.indexOf(var2) != -1) {
         var3 = true;
      } else {
         var3 = false;
      }

      return getTrackStatusString(var3);
   }

   private static String getTrackStatusString(boolean var0) {
      String var1;
      if (var0) {
         var1 = "[X]";
      } else {
         var1 = "[ ]";
      }

      return var1;
   }

   private void logd(EventTime var1, String var2) {
      this.logd(this.getEventString(var1, var2, null, null));
   }

   private void logd(EventTime var1, String var2, String var3) {
      this.logd(this.getEventString(var1, var2, var3, null));
   }

   private void loge(EventTime var1, String var2, String var3, Throwable var4) {
      this.loge(this.getEventString(var1, var2, var3, var4));
   }

   private void loge(EventTime var1, String var2, Throwable var3) {
      this.loge(this.getEventString(var1, var2, null, var3));
   }

   private void printInternalError(EventTime var1, String var2, Exception var3) {
      this.loge(var1, "internalError", var2, var3);
   }

   private void printMetadata(Metadata var1, String var2) {
      for (int var3 = 0; var3 < var1.length(); var3++) {
         String var5 = String.valueOf(var1.get(var3));
         StringBuilder var4 = new StringBuilder(String.valueOf(var2).length() + String.valueOf(var5).length());
         var4.append(var2);
         var4.append(var5);
         this.logd(var4.toString());
      }
   }

   protected void logd(String var1) {
      Log.d(this.tag, var1);
   }

   protected void loge(String var1) {
      Log.e(this.tag, var1);
   }

   public void onAudioAttributesChanged(EventTime var1, AudioAttributes var2) {
      int var4 = var2.contentType;
      int var3 = var2.flags;
      int var5 = var2.usage;
      int var6 = var2.allowedCapturePolicy;
      StringBuilder var7 = new StringBuilder(47);
      var7.append(var4);
      var7.append(",");
      var7.append(var3);
      var7.append(",");
      var7.append(var5);
      var7.append(",");
      var7.append(var6);
      this.logd(var1, "audioAttributes", var7.toString());
   }

   public void onAudioDecoderInitialized(EventTime var1, String var2, long var3) {
      this.logd(var1, "audioDecoderInitialized", var2);
   }

   public void onAudioDecoderReleased(EventTime var1, String var2) {
      this.logd(var1, "audioDecoderReleased", var2);
   }

   public void onAudioDisabled(EventTime var1, DecoderCounters var2) {
      this.logd(var1, "audioDisabled");
   }

   public void onAudioEnabled(EventTime var1, DecoderCounters var2) {
      this.logd(var1, "audioEnabled");
   }

   public void onAudioInputFormatChanged(EventTime var1, Format var2, DecoderReuseEvaluation var3) {
      this.logd(var1, "audioInputFormat", Format.toLogString(var2));
   }

   public void onAudioSessionIdChanged(EventTime var1, int var2) {
      this.logd(var1, "audioSessionId", Integer.toString(var2));
   }

   public void onAudioUnderrun(EventTime var1, int var2, long var3, long var5) {
      StringBuilder var7 = new StringBuilder(55);
      var7.append(var2);
      var7.append(", ");
      var7.append(var3);
      var7.append(", ");
      var7.append(var5);
      this.loge(var1, "audioTrackUnderrun", var7.toString(), null);
   }

   public void onBandwidthEstimate(EventTime var1, int var2, long var3, long var5) {
   }

   public void onDownstreamFormatChanged(EventTime var1, MediaLoadData var2) {
      this.logd(var1, "downstreamFormat", Format.toLogString(var2.trackFormat));
   }

   public void onDrmKeysLoaded(EventTime var1) {
      this.logd(var1, "drmKeysLoaded");
   }

   public void onDrmKeysRemoved(EventTime var1) {
      this.logd(var1, "drmKeysRemoved");
   }

   public void onDrmKeysRestored(EventTime var1) {
      this.logd(var1, "drmKeysRestored");
   }

   public void onDrmSessionAcquired(EventTime var1, int var2) {
      StringBuilder var3 = new StringBuilder(17);
      var3.append("state=");
      var3.append(var2);
      this.logd(var1, "drmSessionAcquired", var3.toString());
   }

   public void onDrmSessionManagerError(EventTime var1, Exception var2) {
      this.printInternalError(var1, "drmSessionManagerError", var2);
   }

   public void onDrmSessionReleased(EventTime var1) {
      this.logd(var1, "drmSessionReleased");
   }

   public void onDroppedVideoFrames(EventTime var1, int var2, long var3) {
      this.logd(var1, "droppedFrames", Integer.toString(var2));
   }

   public void onIsLoadingChanged(EventTime var1, boolean var2) {
      this.logd(var1, "loading", Boolean.toString(var2));
   }

   public void onIsPlayingChanged(EventTime var1, boolean var2) {
      this.logd(var1, "isPlaying", Boolean.toString(var2));
   }

   public void onLoadCanceled(EventTime var1, LoadEventInfo var2, MediaLoadData var3) {
   }

   public void onLoadCompleted(EventTime var1, LoadEventInfo var2, MediaLoadData var3) {
   }

   public void onLoadError(EventTime var1, LoadEventInfo var2, MediaLoadData var3, IOException var4, boolean var5) {
      this.printInternalError(var1, "loadError", var4);
   }

   public void onLoadStarted(EventTime var1, LoadEventInfo var2, MediaLoadData var3) {
   }

   public void onMediaItemTransition(EventTime var1, MediaItem var2, int var3) {
      String var4 = this.getEventTimeString(var1);
      String var5 = getMediaItemTransitionReasonString(var3);
      StringBuilder var6 = new StringBuilder(String.valueOf(var4).length() + 21 + String.valueOf(var5).length());
      var6.append("mediaItem [");
      var6.append(var4);
      var6.append(", reason=");
      var6.append(var5);
      var6.append("]");
      this.logd(var6.toString());
   }

   public void onMetadata(EventTime var1, Metadata var2) {
      String var3 = String.valueOf(this.getEventTimeString(var1));
      String var4;
      if (var3.length() != 0) {
         var4 = "metadata [".concat(var3);
      } else {
         var4 = new String("metadata [");
      }

      this.logd(var4);
      this.printMetadata(var2, "  ");
      this.logd("]");
   }

   public void onPlayWhenReadyChanged(EventTime var1, boolean var2, int var3) {
      String var5 = getPlayWhenReadyChangeReasonString(var3);
      StringBuilder var4 = new StringBuilder(String.valueOf(var5).length() + 7);
      var4.append(var2);
      var4.append(", ");
      var4.append(var5);
      this.logd(var1, "playWhenReady", var4.toString());
   }

   public void onPlaybackParametersChanged(EventTime var1, PlaybackParameters var2) {
      this.logd(var1, "playbackParameters", var2.toString());
   }

   public void onPlaybackStateChanged(EventTime var1, int var2) {
      this.logd(var1, "state", getStateString(var2));
   }

   public void onPlaybackSuppressionReasonChanged(EventTime var1, int var2) {
      this.logd(var1, "playbackSuppressionReason", getPlaybackSuppressionReasonString(var2));
   }

   public void onPlayerError(EventTime var1, PlaybackException var2) {
      this.loge(var1, "playerFailed", var2);
   }

   public void onPositionDiscontinuity(EventTime var1, PositionInfo var2, PositionInfo var3, int var4) {
      StringBuilder var5 = new StringBuilder();
      var5.append("reason=");
      var5.append(getDiscontinuityReasonString(var4));
      var5.append(", PositionInfo:old [");
      var5.append("mediaItem=");
      var5.append(var2.mediaItemIndex);
      var5.append(", period=");
      var5.append(var2.periodIndex);
      var5.append(", pos=");
      var5.append(var2.positionMs);
      if (var2.adGroupIndex != -1) {
         var5.append(", contentPos=");
         var5.append(var2.contentPositionMs);
         var5.append(", adGroup=");
         var5.append(var2.adGroupIndex);
         var5.append(", ad=");
         var5.append(var2.adIndexInAdGroup);
      }

      var5.append("], PositionInfo:new [");
      var5.append("mediaItem=");
      var5.append(var3.mediaItemIndex);
      var5.append(", period=");
      var5.append(var3.periodIndex);
      var5.append(", pos=");
      var5.append(var3.positionMs);
      if (var3.adGroupIndex != -1) {
         var5.append(", contentPos=");
         var5.append(var3.contentPositionMs);
         var5.append(", adGroup=");
         var5.append(var3.adGroupIndex);
         var5.append(", ad=");
         var5.append(var3.adIndexInAdGroup);
      }

      var5.append("]");
      this.logd(var1, "positionDiscontinuity", var5.toString());
   }

   public void onRenderedFirstFrame(EventTime var1, Object var2, long var3) {
      this.logd(var1, "renderedFirstFrame", String.valueOf(var2));
   }

   public void onRepeatModeChanged(EventTime var1, int var2) {
      this.logd(var1, "repeatMode", getRepeatModeString(var2));
   }

   public void onShuffleModeChanged(EventTime var1, boolean var2) {
      this.logd(var1, "shuffleModeEnabled", Boolean.toString(var2));
   }

   public void onSkipSilenceEnabledChanged(EventTime var1, boolean var2) {
      this.logd(var1, "skipSilenceEnabled", Boolean.toString(var2));
   }

   public void onSurfaceSizeChanged(EventTime var1, int var2, int var3) {
      StringBuilder var4 = new StringBuilder(24);
      var4.append(var2);
      var4.append(", ");
      var4.append(var3);
      this.logd(var1, "surfaceSize", var4.toString());
   }

   public void onTimelineChanged(EventTime var1, int var2) {
      int var5 = var1.timeline.getPeriodCount();
      int var4 = var1.timeline.getWindowCount();
      String var8 = this.getEventTimeString(var1);
      String var10 = getTimelineChangeReasonString(var2);
      StringBuilder var9 = new StringBuilder(String.valueOf(var8).length() + 69 + String.valueOf(var10).length());
      var9.append("timeline [");
      var9.append(var8);
      var9.append(", periodCount=");
      var9.append(var5);
      var9.append(", windowCount=");
      var9.append(var4);
      var9.append(", reason=");
      var9.append(var10);
      this.logd(var9.toString());
      byte var3 = 0;

      for (int var11 = 0; var11 < Math.min(var5, 3); var11++) {
         var1.timeline.getPeriod(var11, this.period);
         var8 = getTimeString(this.period.getDurationMs());
         var9 = new StringBuilder(String.valueOf(var8).length() + 11);
         var9.append("  period [");
         var9.append(var8);
         var9.append("]");
         this.logd(var9.toString());
      }

      var2 = var3;
      if (var5 > 3) {
         this.logd("  ...");
         var2 = var3;
      }

      while (var2 < Math.min(var4, 3)) {
         var1.timeline.getWindow(var2, this.window);
         var8 = getTimeString(this.window.getDurationMs());
         boolean var6 = this.window.isSeekable;
         boolean var7 = this.window.isDynamic;
         var9 = new StringBuilder(String.valueOf(var8).length() + 42);
         var9.append("  window [");
         var9.append(var8);
         var9.append(", seekable=");
         var9.append(var6);
         var9.append(", dynamic=");
         var9.append(var7);
         var9.append("]");
         this.logd(var9.toString());
         var2++;
      }

      if (var4 > 3) {
         this.logd("  ...");
      }

      this.logd("]");
   }

   public void onTracksChanged(EventTime var1, TrackGroupArray var2, TrackSelectionArray var3) {
      MappingTrackSelector var25 = this.trackSelector;
      MappingTrackSelector.MappedTrackInfo var26;
      if (var25 != null) {
         var26 = var25.getCurrentMappedTrackInfo();
      } else {
         var26 = null;
      }

      if (var26 == null) {
         this.logd(var1, "tracks", "[]");
      } else {
         String var21 = String.valueOf(this.getEventTimeString(var1));
         String var22;
         if (var21.length() != 0) {
            var22 = "tracks [".concat(var21);
         } else {
            var22 = new String("tracks [");
         }

         this.logd(var22);
         int var5 = var26.getRendererCount();
         int var4 = 0;
         MappingTrackSelector.MappedTrackInfo var23 = var26;

         while (true) {
            String var11 = "    Group:";
            String var27 = "    ]";
            String var12 = " [";
            if (var4 >= var5) {
               String var36 = "    Group:";
               String var29 = " [";
               TrackGroupArray var30 = var23.getUnmappedTrackGroups();
               if (var30.length > 0) {
                  this.logd("  Unmapped [");
                  var4 = 0;

                  for (String var24 = var36; var4 < var30.length; var4++) {
                     StringBuilder var37 = new StringBuilder(23);
                     var37.append(var24);
                     var37.append(var4);
                     var37.append(var29);
                     this.logd(var37.toString());
                     TrackGroup var38 = var30.get(var4);

                     for (int var32 = 0; var32 < var38.length; var32++) {
                        String var45 = getTrackStatusString(false);
                        var12 = Util.getFormatSupportString(0);
                        String var42 = Format.toLogString(var38.getFormat(var32));
                        StringBuilder var39 = new StringBuilder(
                           String.valueOf(var45).length() + 38 + String.valueOf(var42).length() + String.valueOf(var12).length()
                        );
                        var39.append("      ");
                        var39.append(var45);
                        var39.append(" Track:");
                        var39.append(var32);
                        var39.append(", ");
                        var39.append(var42);
                        var39.append(", supported=");
                        var39.append(var12);
                        this.logd(var39.toString());
                     }

                     this.logd("    ]");
                  }

                  this.logd("  ]");
               }

               this.logd("]");
               return;
            }

            TrackGroupArray var10 = var23.getTrackGroups(var4);
            TrackSelection var16 = var3.get(var4);
            if (var10.length == 0) {
               String var28 = var23.getRendererName(var4);
               StringBuilder var35 = new StringBuilder(String.valueOf(var28).length() + 5);
               var35.append("  ");
               var35.append(var28);
               var35.append(" []");
               this.logd(var35.toString());
            } else {
               String var14 = var23.getRendererName(var4);
               StringBuilder var13 = new StringBuilder(String.valueOf(var14).length() + 4);
               var13.append("  ");
               var13.append(var14);
               var13.append(" [");
               this.logd(var13.toString());

               for (int var6 = 0; var6 < var10.length; var6++) {
                  TrackGroup var41 = var10.get(var6);
                  String var17 = getAdaptiveSupportString(var41.length, var23.getAdaptiveSupport(var4, var6, false));
                  var14 = var41.id;
                  StringBuilder var15 = new StringBuilder(String.valueOf(var14).length() + 33 + String.valueOf(var17).length());
                  var15.append(var11);
                  var15.append(var14);
                  var15.append(", adaptive_supported=");
                  var15.append(var17);
                  var15.append(var12);
                  this.logd(var15.toString());

                  for (int var7 = 0; var7 < var41.length; var7++) {
                     String var18 = getTrackStatusString(var16, var41, var7);
                     int var9 = var23.getCapabilities(var4, var6, var7);
                     var17 = Util.getFormatSupportString(-CC.getFormatSupport(var9));
                     int var8 = -CC.getHardwareAccelerationSupport(var9);
                     String var46 = "";
                     if (var8 == 64) {
                        var14 = ", accelerated=YES";
                     } else {
                        var14 = "";
                     }

                     if (-CC.getDecoderSupport(var9) == 0) {
                        var46 = ", fallback=YES";
                     }

                     String var19 = Format.toLogString(var41.getFormat(var7));
                     StringBuilder var20 = new StringBuilder(
                        String.valueOf(var18).length() + 38 + String.valueOf(var19).length() + String.valueOf(var17).length() + var14.length() + var46.length()
                     );
                     var20.append("      ");
                     var20.append(var18);
                     var20.append(" Track:");
                     var20.append(var7);
                     var20.append(", ");
                     var20.append(var19);
                     var20.append(", supported=");
                     var20.append(var17);
                     var20.append(var14);
                     var20.append(var46);
                     this.logd(var20.toString());
                  }

                  this.logd(var27);
               }

               if (var16 != null) {
                  for (int var33 = 0; var33 < var16.length(); var33++) {
                     Metadata var34 = var16.getFormat(var33).metadata;
                     if (var34 != null) {
                        this.logd("    Metadata [");
                        this.printMetadata(var34, "      ");
                        this.logd(var27);
                        break;
                     }
                  }
               }

               this.logd("  ]");
            }

            var4++;
         }
      }
   }

   public void onUpstreamDiscarded(EventTime var1, MediaLoadData var2) {
      this.logd(var1, "upstreamDiscarded", Format.toLogString(var2.trackFormat));
   }

   public void onVideoDecoderInitialized(EventTime var1, String var2, long var3) {
      this.logd(var1, "videoDecoderInitialized", var2);
   }

   public void onVideoDecoderReleased(EventTime var1, String var2) {
      this.logd(var1, "videoDecoderReleased", var2);
   }

   public void onVideoDisabled(EventTime var1, DecoderCounters var2) {
      this.logd(var1, "videoDisabled");
   }

   public void onVideoEnabled(EventTime var1, DecoderCounters var2) {
      this.logd(var1, "videoEnabled");
   }

   public void onVideoInputFormatChanged(EventTime var1, Format var2, DecoderReuseEvaluation var3) {
      this.logd(var1, "videoInputFormat", Format.toLogString(var2));
   }

   public void onVideoSizeChanged(EventTime var1, VideoSize var2) {
      int var4 = var2.width;
      int var3 = var2.height;
      StringBuilder var5 = new StringBuilder(24);
      var5.append(var4);
      var5.append(", ");
      var5.append(var3);
      this.logd(var1, "videoSize", var5.toString());
   }

   public void onVolumeChanged(EventTime var1, float var2) {
      this.logd(var1, "volume", Float.toString(var2));
   }
}
