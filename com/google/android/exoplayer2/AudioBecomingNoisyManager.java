package com.google.android.exoplayer2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;

final class AudioBecomingNoisyManager {
   private final Context context;
   private final AudioBecomingNoisyManager.AudioBecomingNoisyReceiver receiver;
   private boolean receiverRegistered;

   public AudioBecomingNoisyManager(Context var1, Handler var2, AudioBecomingNoisyManager.EventListener var3) {
      this.context = var1.getApplicationContext();
      this.receiver = new AudioBecomingNoisyManager.AudioBecomingNoisyReceiver(this, var2, var3);
   }

   public void setEnabled(boolean var1) {
      if (var1 && !this.receiverRegistered) {
         this.context.registerReceiver(this.receiver, new IntentFilter("android.media.AUDIO_BECOMING_NOISY"));
         this.receiverRegistered = true;
      } else if (!var1 && this.receiverRegistered) {
         this.context.unregisterReceiver(this.receiver);
         this.receiverRegistered = false;
      }
   }

   private final class AudioBecomingNoisyReceiver extends BroadcastReceiver implements Runnable {
      private final Handler eventHandler;
      private final AudioBecomingNoisyManager.EventListener listener;
      final AudioBecomingNoisyManager this$0;

      public AudioBecomingNoisyReceiver(AudioBecomingNoisyManager var1, Handler var2, AudioBecomingNoisyManager.EventListener var3) {
         this.this$0 = var1;
         this.eventHandler = var2;
         this.listener = var3;
      }

      public void onReceive(Context var1, Intent var2) {
         if ("android.media.AUDIO_BECOMING_NOISY".equals(var2.getAction())) {
            this.eventHandler.post(this);
         }
      }

      @Override
      public void run() {
         if (this.this$0.receiverRegistered) {
            this.listener.onAudioBecomingNoisy();
         }
      }
   }

   public interface EventListener {
      void onAudioBecomingNoisy();
   }
}
