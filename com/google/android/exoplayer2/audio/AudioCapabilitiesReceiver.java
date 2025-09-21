package com.google.android.exoplayer2.audio;

import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;

public final class AudioCapabilitiesReceiver {
   AudioCapabilities audioCapabilities;
   private final Context context;
   private final AudioCapabilitiesReceiver.ExternalSurroundSoundSettingObserver externalSurroundSoundSettingObserver;
   private final Handler handler;
   private final AudioCapabilitiesReceiver.Listener listener;
   private final BroadcastReceiver receiver;
   private boolean registered;

   public AudioCapabilitiesReceiver(Context var1, AudioCapabilitiesReceiver.Listener var2) {
      Context var4 = var1.getApplicationContext();
      this.context = var4;
      this.listener = (AudioCapabilitiesReceiver.Listener)Assertions.checkNotNull(var2);
      Handler var5 = Util.createHandlerForCurrentOrMainLooper();
      this.handler = var5;
      int var3 = Util.SDK_INT;
      Object var9 = null;
      AudioCapabilitiesReceiver.HdmiAudioPlugBroadcastReceiver var7;
      if (var3 >= 21) {
         var7 = new AudioCapabilitiesReceiver.HdmiAudioPlugBroadcastReceiver(this);
      } else {
         var7 = null;
      }

      this.receiver = var7;
      Uri var6 = AudioCapabilities.getExternalSurroundSoundGlobalSettingUri();
      AudioCapabilitiesReceiver.ExternalSurroundSoundSettingObserver var8 = (AudioCapabilitiesReceiver.ExternalSurroundSoundSettingObserver)var9;
      if (var6 != null) {
         var8 = new AudioCapabilitiesReceiver.ExternalSurroundSoundSettingObserver(this, var5, var4.getContentResolver(), var6);
      }

      this.externalSurroundSoundSettingObserver = var8;
   }

   private void onNewAudioCapabilities(AudioCapabilities var1) {
      if (this.registered && !var1.equals(this.audioCapabilities)) {
         this.audioCapabilities = var1;
         this.listener.onAudioCapabilitiesChanged(var1);
      }
   }

   public AudioCapabilities register() {
      if (this.registered) {
         return (AudioCapabilities)Assertions.checkNotNull(this.audioCapabilities);
      } else {
         this.registered = true;
         AudioCapabilitiesReceiver.ExternalSurroundSoundSettingObserver var1 = this.externalSurroundSoundSettingObserver;
         if (var1 != null) {
            var1.register();
         }

         BroadcastReceiver var2 = this.receiver;
         Intent var3 = null;
         if (var2 != null) {
            IntentFilter var4 = new IntentFilter("android.media.action.HDMI_AUDIO_PLUG");
            var3 = this.context.registerReceiver(this.receiver, var4, null, this.handler);
         }

         AudioCapabilities var5 = AudioCapabilities.getCapabilities(this.context, var3);
         this.audioCapabilities = var5;
         return var5;
      }
   }

   public void unregister() {
      if (this.registered) {
         this.audioCapabilities = null;
         BroadcastReceiver var1 = this.receiver;
         if (var1 != null) {
            this.context.unregisterReceiver(var1);
         }

         AudioCapabilitiesReceiver.ExternalSurroundSoundSettingObserver var2 = this.externalSurroundSoundSettingObserver;
         if (var2 != null) {
            var2.unregister();
         }

         this.registered = false;
      }
   }

   private final class ExternalSurroundSoundSettingObserver extends ContentObserver {
      private final ContentResolver resolver;
      private final Uri settingUri;
      final AudioCapabilitiesReceiver this$0;

      public ExternalSurroundSoundSettingObserver(AudioCapabilitiesReceiver var1, Handler var2, ContentResolver var3, Uri var4) {
         super(var2);
         this.this$0 = var1;
         this.resolver = var3;
         this.settingUri = var4;
      }

      public void onChange(boolean var1) {
         AudioCapabilitiesReceiver var2 = this.this$0;
         var2.onNewAudioCapabilities(AudioCapabilities.getCapabilities(var2.context));
      }

      public void register() {
         this.resolver.registerContentObserver(this.settingUri, false, this);
      }

      public void unregister() {
         this.resolver.unregisterContentObserver(this);
      }
   }

   private final class HdmiAudioPlugBroadcastReceiver extends BroadcastReceiver {
      final AudioCapabilitiesReceiver this$0;

      private HdmiAudioPlugBroadcastReceiver(AudioCapabilitiesReceiver var1) {
         this.this$0 = var1;
      }

      public void onReceive(Context var1, Intent var2) {
         if (!this.isInitialStickyBroadcast()) {
            this.this$0.onNewAudioCapabilities(AudioCapabilities.getCapabilities(var1, var2));
         }
      }
   }

   public interface Listener {
      void onAudioCapabilitiesChanged(AudioCapabilities var1);
   }
}
