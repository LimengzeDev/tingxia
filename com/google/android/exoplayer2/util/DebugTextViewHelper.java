package com.google.android.exoplayer2.util;

import android.os.Looper;
import android.widget.TextView;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.Player.Listener;
import com.google.android.exoplayer2.Player.PositionInfo;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import java.util.Locale;

public class DebugTextViewHelper implements Listener, Runnable {
   private static final int REFRESH_INTERVAL_MS = 1000;
   private final ExoPlayer player;
   private boolean started;
   private final TextView textView;

   public DebugTextViewHelper(ExoPlayer var1, TextView var2) {
      boolean var3;
      if (var1.getApplicationLooper() == Looper.getMainLooper()) {
         var3 = true;
      } else {
         var3 = false;
      }

      Assertions.checkArgument(var3);
      this.player = var1;
      this.textView = var2;
   }

   private static String getDecoderCountersBufferCountString(DecoderCounters var0) {
      if (var0 == null) {
         return "";
      } else {
         var0.ensureUpdated();
         int var3 = var0.skippedInputBufferCount;
         int var1 = var0.skippedOutputBufferCount;
         int var4 = var0.renderedOutputBufferCount;
         int var6 = var0.droppedBufferCount;
         int var2 = var0.maxConsecutiveDroppedBufferCount;
         int var5 = var0.droppedToKeyframeCount;
         StringBuilder var7 = new StringBuilder(93);
         var7.append(" sib:");
         var7.append(var3);
         var7.append(" sb:");
         var7.append(var1);
         var7.append(" rb:");
         var7.append(var4);
         var7.append(" db:");
         var7.append(var6);
         var7.append(" mcdb:");
         var7.append(var2);
         var7.append(" dk:");
         var7.append(var5);
         return var7.toString();
      }
   }

   private static String getPixelAspectRatioString(float var0) {
      String var1;
      if (var0 != -1.0F && var0 != 1.0F) {
         var1 = String.valueOf(String.format(Locale.US, "%.02f", var0));
         if (var1.length() != 0) {
            var1 = " par:".concat(var1);
         } else {
            var1 = new String(" par:");
         }
      } else {
         var1 = "";
      }

      return var1;
   }

   private static String getVideoFrameProcessingOffsetAverageString(long var0, int var2) {
      return var2 == 0 ? "N/A" : String.valueOf((long)((double)var0 / (double)var2));
   }

   protected String getAudioString() {
      Format var6 = this.player.getAudioFormat();
      DecoderCounters var5 = this.player.getAudioDecoderCounters();
      if (var6 != null && var5 != null) {
         String var3 = var6.sampleMimeType;
         String var4 = var6.id;
         int var1 = var6.sampleRate;
         int var2 = var6.channelCount;
         String var7 = getDecoderCountersBufferCountString(var5);
         StringBuilder var8 = new StringBuilder(String.valueOf(var3).length() + 36 + String.valueOf(var4).length() + String.valueOf(var7).length());
         var8.append("\n");
         var8.append(var3);
         var8.append("(id:");
         var8.append(var4);
         var8.append(" hz:");
         var8.append(var1);
         var8.append(" ch:");
         var8.append(var2);
         var8.append(var7);
         var8.append(")");
         return var8.toString();
      } else {
         return "";
      }
   }

   protected String getDebugString() {
      String var3 = this.getPlayerStateString();
      String var2 = this.getVideoString();
      String var4 = this.getAudioString();
      StringBuilder var1 = new StringBuilder(String.valueOf(var3).length() + String.valueOf(var2).length() + String.valueOf(var4).length());
      var1.append(var3);
      var1.append(var2);
      var1.append(var4);
      return var1.toString();
   }

   protected String getPlayerStateString() {
      int var1 = this.player.getPlaybackState();
      String var2;
      if (var1 != 1) {
         if (var1 != 2) {
            if (var1 != 3) {
               if (var1 != 4) {
                  var2 = "unknown";
               } else {
                  var2 = "ended";
               }
            } else {
               var2 = "ready";
            }
         } else {
            var2 = "buffering";
         }
      } else {
         var2 = "idle";
      }

      return String.format("playWhenReady:%s playbackState:%s item:%s", this.player.getPlayWhenReady(), var2, this.player.getCurrentMediaItemIndex());
   }

   protected String getVideoString() {
      Format var5 = this.player.getVideoFormat();
      DecoderCounters var7 = this.player.getVideoDecoderCounters();
      if (var5 != null && var7 != null) {
         String var3 = var5.sampleMimeType;
         String var4 = var5.id;
         int var1 = var5.width;
         int var2 = var5.height;
         String var9 = getPixelAspectRatioString(var5.pixelWidthHeightRatio);
         String var6 = getDecoderCountersBufferCountString(var7);
         String var8 = getVideoFrameProcessingOffsetAverageString(var7.totalVideoFrameProcessingOffsetUs, var7.videoFrameProcessingOffsetCount);
         StringBuilder var10 = new StringBuilder(
            String.valueOf(var3).length()
               + 39
               + String.valueOf(var4).length()
               + String.valueOf(var9).length()
               + String.valueOf(var6).length()
               + String.valueOf(var8).length()
         );
         var10.append("\n");
         var10.append(var3);
         var10.append("(id:");
         var10.append(var4);
         var10.append(" r:");
         var10.append(var1);
         var10.append("x");
         var10.append(var2);
         var10.append(var9);
         var10.append(var6);
         var10.append(" vfpo: ");
         var10.append(var8);
         var10.append(")");
         return var10.toString();
      } else {
         return "";
      }
   }

   public final void onPlayWhenReadyChanged(boolean var1, int var2) {
      this.updateAndPost();
   }

   public final void onPlaybackStateChanged(int var1) {
      this.updateAndPost();
   }

   public final void onPositionDiscontinuity(PositionInfo var1, PositionInfo var2, int var3) {
      this.updateAndPost();
   }

   @Override
   public final void run() {
      this.updateAndPost();
   }

   public final void start() {
      if (!this.started) {
         this.started = true;
         this.player.addListener(this);
         this.updateAndPost();
      }
   }

   public final void stop() {
      if (this.started) {
         this.started = false;
         this.player.removeListener(this);
         this.textView.removeCallbacks(this);
      }
   }

   protected final void updateAndPost() {
      this.textView.setText(this.getDebugString());
      this.textView.removeCallbacks(this);
      this.textView.postDelayed(this, 1000L);
   }
}
