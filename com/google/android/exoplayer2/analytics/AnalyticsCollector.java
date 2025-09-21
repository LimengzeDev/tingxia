package com.google.android.exoplayer2.analytics;

import android.os.Looper;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.decoder.DecoderReuseEvaluation;
import com.google.android.exoplayer2.drm.DrmSessionEventListener;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.google.android.exoplayer2.upstream.BandwidthMeter;
import java.util.List;

public interface AnalyticsCollector extends Player.Listener, MediaSourceEventListener, BandwidthMeter.EventListener, DrmSessionEventListener {
   void addListener(AnalyticsListener var1);

   void notifySeekStarted();

   void onAudioCodecError(Exception var1);

   void onAudioDecoderInitialized(String var1, long var2, long var4);

   void onAudioDecoderReleased(String var1);

   void onAudioDisabled(DecoderCounters var1);

   void onAudioEnabled(DecoderCounters var1);

   void onAudioInputFormatChanged(Format var1, DecoderReuseEvaluation var2);

   void onAudioPositionAdvancing(long var1);

   void onAudioSinkError(Exception var1);

   void onAudioUnderrun(int var1, long var2, long var4);

   void onDroppedFrames(int var1, long var2);

   void onRenderedFirstFrame(Object var1, long var2);

   void onVideoCodecError(Exception var1);

   void onVideoDecoderInitialized(String var1, long var2, long var4);

   void onVideoDecoderReleased(String var1);

   void onVideoDisabled(DecoderCounters var1);

   void onVideoEnabled(DecoderCounters var1);

   void onVideoFrameProcessingOffset(long var1, int var3);

   void onVideoInputFormatChanged(Format var1, DecoderReuseEvaluation var2);

   void release();

   void removeListener(AnalyticsListener var1);

   void setPlayer(Player var1, Looper var2);

   void updateMediaPeriodQueueInfo(List<MediaSource.MediaPeriodId> var1, MediaSource.MediaPeriodId var2);
}
