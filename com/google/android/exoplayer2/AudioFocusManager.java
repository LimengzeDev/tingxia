package com.google.android.exoplayer2;

import android.content.Context;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.media.AudioFocusRequest.Builder;
import android.media.AudioManager.OnAudioFocusChangeListener;
import android.os.Handler;
import com.google.android.exoplayer2.audio.AudioAttributes;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

final class AudioFocusManager {
   private static final int AUDIOFOCUS_GAIN = 1;
   private static final int AUDIOFOCUS_GAIN_TRANSIENT = 2;
   private static final int AUDIOFOCUS_GAIN_TRANSIENT_EXCLUSIVE = 4;
   private static final int AUDIOFOCUS_GAIN_TRANSIENT_MAY_DUCK = 3;
   private static final int AUDIOFOCUS_NONE = 0;
   private static final int AUDIO_FOCUS_STATE_HAVE_FOCUS = 1;
   private static final int AUDIO_FOCUS_STATE_LOSS_TRANSIENT = 2;
   private static final int AUDIO_FOCUS_STATE_LOSS_TRANSIENT_DUCK = 3;
   private static final int AUDIO_FOCUS_STATE_NO_FOCUS = 0;
   public static final int PLAYER_COMMAND_DO_NOT_PLAY = -1;
   public static final int PLAYER_COMMAND_PLAY_WHEN_READY = 1;
   public static final int PLAYER_COMMAND_WAIT_FOR_CALLBACK = 0;
   private static final String TAG = "AudioFocusManager";
   private static final float VOLUME_MULTIPLIER_DEFAULT = 1.0F;
   private static final float VOLUME_MULTIPLIER_DUCK = 0.2F;
   private AudioAttributes audioAttributes;
   private AudioFocusRequest audioFocusRequest;
   private int audioFocusState;
   private final AudioManager audioManager;
   private int focusGainToRequest;
   private final AudioFocusManager.AudioFocusListener focusListener;
   private AudioFocusManager.PlayerControl playerControl;
   private boolean rebuildAudioFocusRequest;
   private float volumeMultiplier = 1.0F;

   public AudioFocusManager(Context var1, Handler var2, AudioFocusManager.PlayerControl var3) {
      this.audioManager = (AudioManager)Assertions.checkNotNull((AudioManager)var1.getApplicationContext().getSystemService("audio"));
      this.playerControl = var3;
      this.focusListener = new AudioFocusManager.AudioFocusListener(this, var2);
      this.audioFocusState = 0;
   }

   private void abandonAudioFocusDefault() {
      this.audioManager.abandonAudioFocus(this.focusListener);
   }

   private void abandonAudioFocusIfHeld() {
      if (this.audioFocusState != 0) {
         if (Util.SDK_INT >= 26) {
            this.abandonAudioFocusV26();
         } else {
            this.abandonAudioFocusDefault();
         }

         this.setAudioFocusState(0);
      }
   }

   private void abandonAudioFocusV26() {
      AudioFocusRequest var1 = this.audioFocusRequest;
      if (var1 != null) {
         this.audioManager.abandonAudioFocusRequest(var1);
      }
   }

   private static int convertAudioAttributesToFocusGain(AudioAttributes var0) {
      if (var0 == null) {
         return 0;
      } else {
         switch (var0.usage) {
            case 0:
               Log.w("AudioFocusManager", "Specify a proper usage in the audio attributes for audio focus handling. Using AUDIOFOCUS_GAIN by default.");
               return 1;
            case 1:
            case 14:
               return 1;
            case 2:
            case 4:
               return 2;
            case 3:
               return 0;
            case 11:
               if (var0.contentType == 1) {
                  return 2;
               }
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 12:
            case 13:
               return 3;
            case 15:
            default:
               int var1 = var0.usage;
               StringBuilder var2 = new StringBuilder(37);
               var2.append("Unidentified audio usage: ");
               var2.append(var1);
               Log.w("AudioFocusManager", var2.toString());
               return 0;
            case 16:
               return Util.SDK_INT >= 19 ? 4 : 2;
         }
      }
   }

   private void executePlayerCommand(int var1) {
      AudioFocusManager.PlayerControl var2 = this.playerControl;
      if (var2 != null) {
         var2.executePlayerCommand(var1);
      }
   }

   private void handlePlatformAudioFocusChange(int var1) {
      if (var1 != -3 && var1 != -2) {
         if (var1 == -1) {
            this.executePlayerCommand(-1);
            this.abandonAudioFocusIfHeld();
         } else if (var1 != 1) {
            StringBuilder var2 = new StringBuilder(38);
            var2.append("Unknown focus change type: ");
            var2.append(var1);
            Log.w("AudioFocusManager", var2.toString());
         } else {
            this.setAudioFocusState(1);
            this.executePlayerCommand(1);
         }
      } else {
         if (var1 != -2 && !this.willPauseWhenDucked()) {
            this.setAudioFocusState(3);
         } else {
            this.executePlayerCommand(0);
            this.setAudioFocusState(2);
         }
      }
   }

   private int requestAudioFocus() {
      if (this.audioFocusState == 1) {
         return 1;
      } else {
         int var1;
         if (Util.SDK_INT >= 26) {
            var1 = this.requestAudioFocusV26();
         } else {
            var1 = this.requestAudioFocusDefault();
         }

         if (var1 == 1) {
            this.setAudioFocusState(1);
            return 1;
         } else {
            this.setAudioFocusState(0);
            return -1;
         }
      }
   }

   private int requestAudioFocusDefault() {
      return this.audioManager
         .requestAudioFocus(
            this.focusListener,
            Util.getStreamTypeForAudioUsage(((AudioAttributes)Assertions.checkNotNull(this.audioAttributes)).usage),
            this.focusGainToRequest
         );
   }

   private int requestAudioFocusV26() {
      AudioFocusRequest var2 = this.audioFocusRequest;
      if (var2 == null || this.rebuildAudioFocusRequest) {
         Builder var3;
         if (var2 == null) {
            var3 = new Builder(this.focusGainToRequest);
         } else {
            var3 = new Builder(this.audioFocusRequest);
         }

         boolean var1 = this.willPauseWhenDucked();
         this.audioFocusRequest = var3.setAudioAttributes(((AudioAttributes)Assertions.checkNotNull(this.audioAttributes)).getAudioAttributesV21())
            .setWillPauseWhenDucked(var1)
            .setOnAudioFocusChangeListener(this.focusListener)
            .build();
         this.rebuildAudioFocusRequest = false;
      }

      return this.audioManager.requestAudioFocus(this.audioFocusRequest);
   }

   private void setAudioFocusState(int var1) {
      if (this.audioFocusState != var1) {
         this.audioFocusState = var1;
         float var2;
         if (var1 == 3) {
            var2 = 0.2F;
         } else {
            var2 = 1.0F;
         }

         if (this.volumeMultiplier != var2) {
            this.volumeMultiplier = var2;
            AudioFocusManager.PlayerControl var3 = this.playerControl;
            if (var3 != null) {
               var3.setVolumeMultiplier(var2);
            }
         }
      }
   }

   private boolean shouldAbandonAudioFocusIfHeld(int var1) {
      boolean var3 = true;
      boolean var2 = var3;
      if (var1 != 1) {
         if (this.focusGainToRequest != 1) {
            var2 = var3;
         } else {
            var2 = false;
         }
      }

      return var2;
   }

   private boolean willPauseWhenDucked() {
      AudioAttributes var2 = this.audioAttributes;
      boolean var1 = true;
      if (var2 == null || var2.contentType != 1) {
         var1 = false;
      }

      return var1;
   }

   OnAudioFocusChangeListener getFocusListener() {
      return this.focusListener;
   }

   public float getVolumeMultiplier() {
      return this.volumeMultiplier;
   }

   public void release() {
      this.playerControl = null;
      this.abandonAudioFocusIfHeld();
   }

   public void setAudioAttributes(AudioAttributes var1) {
      if (!Util.areEqual(this.audioAttributes, var1)) {
         this.audioAttributes = var1;
         int var2 = convertAudioAttributesToFocusGain(var1);
         this.focusGainToRequest = var2;
         boolean var4 = true;
         boolean var3 = var4;
         if (var2 != 1) {
            if (var2 == 0) {
               var3 = var4;
            } else {
               var3 = false;
            }
         }

         Assertions.checkArgument(var3, "Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.");
      }
   }

   public int updateAudioFocus(boolean var1, int var2) {
      boolean var3 = this.shouldAbandonAudioFocusIfHeld(var2);
      var2 = -1;
      if (var3) {
         this.abandonAudioFocusIfHeld();
         if (var1) {
            var2 = 1;
         }

         return var2;
      } else {
         if (var1) {
            var2 = this.requestAudioFocus();
         }

         return var2;
      }
   }

   private class AudioFocusListener implements OnAudioFocusChangeListener {
      private final Handler eventHandler;
      final AudioFocusManager this$0;

      public AudioFocusListener(AudioFocusManager var1, Handler var2) {
         this.this$0 = var1;
         this.eventHandler = var2;
      }

      public void onAudioFocusChange(int var1) {
         this.eventHandler.post(new AudioFocusManager$AudioFocusListener$$ExternalSyntheticLambda0(this, var1));
      }
   }

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.TYPE_USE})
   public @interface PlayerCommand {
   }

   public interface PlayerControl {
      void executePlayerCommand(int var1);

      void setVolumeMultiplier(float var1);
   }
}
