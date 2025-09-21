package com.google.android.exoplayer2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.os.Handler;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;

final class StreamVolumeManager {
   private static final String TAG = "StreamVolumeManager";
   private static final String VOLUME_CHANGED_ACTION = "android.media.VOLUME_CHANGED_ACTION";
   private static final int VOLUME_FLAGS = 1;
   private final Context applicationContext;
   private final AudioManager audioManager;
   private final Handler eventHandler;
   private final StreamVolumeManager.Listener listener;
   private boolean muted;
   private StreamVolumeManager.VolumeChangeReceiver receiver;
   private int streamType;
   private int volume;

   public StreamVolumeManager(Context var1, Handler var2, StreamVolumeManager.Listener var3) {
      var1 = var1.getApplicationContext();
      this.applicationContext = var1;
      this.eventHandler = var2;
      this.listener = var3;
      AudioManager var6 = (AudioManager)Assertions.checkStateNotNull((AudioManager)var1.getSystemService("audio"));
      this.audioManager = var6;
      this.streamType = 3;
      this.volume = getVolumeFromManager(var6, 3);
      this.muted = getMutedFromManager(var6, this.streamType);
      StreamVolumeManager.VolumeChangeReceiver var7 = new StreamVolumeManager.VolumeChangeReceiver(this);
      IntentFilter var8 = new IntentFilter("android.media.VOLUME_CHANGED_ACTION");

      try {
         var1.registerReceiver(var7, var8);
         this.receiver = var7;
      } catch (RuntimeException var4) {
         Log.w("StreamVolumeManager", "Error registering stream volume receiver", var4);
      }
   }

   private static boolean getMutedFromManager(AudioManager var0, int var1) {
      if (Util.SDK_INT >= 23) {
         return var0.isStreamMute(var1);
      } else {
         boolean var2;
         if (getVolumeFromManager(var0, var1) == 0) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }
   }

   private static int getVolumeFromManager(AudioManager var0, int var1) {
      try {
         return var0.getStreamVolume(var1);
      } catch (RuntimeException var5) {
         StringBuilder var3 = new StringBuilder(60);
         var3.append("Could not retrieve stream volume for stream type ");
         var3.append(var1);
         Log.w("StreamVolumeManager", var3.toString(), var5);
         return var0.getStreamMaxVolume(var1);
      }
   }

   private void updateVolumeAndNotifyIfChanged() {
      int var1 = getVolumeFromManager(this.audioManager, this.streamType);
      boolean var2 = getMutedFromManager(this.audioManager, this.streamType);
      if (this.volume != var1 || this.muted != var2) {
         this.volume = var1;
         this.muted = var2;
         this.listener.onStreamVolumeChanged(var1, var2);
      }
   }

   public void decreaseVolume() {
      if (this.volume > this.getMinVolume()) {
         this.audioManager.adjustStreamVolume(this.streamType, -1, 1);
         this.updateVolumeAndNotifyIfChanged();
      }
   }

   public int getMaxVolume() {
      return this.audioManager.getStreamMaxVolume(this.streamType);
   }

   public int getMinVolume() {
      int var1;
      if (Util.SDK_INT >= 28) {
         var1 = this.audioManager.getStreamMinVolume(this.streamType);
      } else {
         var1 = 0;
      }

      return var1;
   }

   public int getVolume() {
      return this.volume;
   }

   public void increaseVolume() {
      if (this.volume < this.getMaxVolume()) {
         this.audioManager.adjustStreamVolume(this.streamType, 1, 1);
         this.updateVolumeAndNotifyIfChanged();
      }
   }

   public boolean isMuted() {
      return this.muted;
   }

   public void release() {
      StreamVolumeManager.VolumeChangeReceiver var1 = this.receiver;
      if (var1 != null) {
         try {
            this.applicationContext.unregisterReceiver(var1);
         } catch (RuntimeException var2) {
            Log.w("StreamVolumeManager", "Error unregistering stream volume receiver", var2);
         }

         this.receiver = null;
      }
   }

   public void setMuted(boolean var1) {
      if (Util.SDK_INT >= 23) {
         AudioManager var4 = this.audioManager;
         int var3 = this.streamType;
         byte var2;
         if (var1) {
            var2 = -100;
         } else {
            var2 = 100;
         }

         var4.adjustStreamVolume(var3, var2, 1);
      } else {
         this.audioManager.setStreamMute(this.streamType, var1);
      }

      this.updateVolumeAndNotifyIfChanged();
   }

   public void setStreamType(int var1) {
      if (this.streamType != var1) {
         this.streamType = var1;
         this.updateVolumeAndNotifyIfChanged();
         this.listener.onStreamTypeChanged(var1);
      }
   }

   public void setVolume(int var1) {
      if (var1 >= this.getMinVolume() && var1 <= this.getMaxVolume()) {
         this.audioManager.setStreamVolume(this.streamType, var1, 1);
         this.updateVolumeAndNotifyIfChanged();
      }
   }

   public interface Listener {
      void onStreamTypeChanged(int var1);

      void onStreamVolumeChanged(int var1, boolean var2);
   }

   private final class VolumeChangeReceiver extends BroadcastReceiver {
      final StreamVolumeManager this$0;

      private VolumeChangeReceiver(StreamVolumeManager var1) {
         this.this$0 = var1;
      }

      public void onReceive(Context var1, Intent var2) {
         this.this$0.eventHandler.post(new StreamVolumeManager$VolumeChangeReceiver$$ExternalSyntheticLambda0(this.this$0));
      }
   }
}
