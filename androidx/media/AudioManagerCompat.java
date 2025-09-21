package androidx.media;

import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Build.VERSION;

public final class AudioManagerCompat {
   public static final int AUDIOFOCUS_GAIN = 1;
   public static final int AUDIOFOCUS_GAIN_TRANSIENT = 2;
   public static final int AUDIOFOCUS_GAIN_TRANSIENT_EXCLUSIVE = 4;
   public static final int AUDIOFOCUS_GAIN_TRANSIENT_MAY_DUCK = 3;
   private static final String TAG = "AudioManCompat";

   private AudioManagerCompat() {
   }

   public static int abandonAudioFocusRequest(AudioManager var0, AudioFocusRequestCompat var1) {
      if (var0 != null) {
         if (var1 != null) {
            return VERSION.SDK_INT >= 26
               ? AudioManagerCompat.Api26Impl.abandonAudioFocusRequest(var0, var1.getAudioFocusRequest())
               : var0.abandonAudioFocus(var1.getOnAudioFocusChangeListener());
         } else {
            throw new IllegalArgumentException("AudioFocusRequestCompat must not be null");
         }
      } else {
         throw new IllegalArgumentException("AudioManager must not be null");
      }
   }

   public static int getStreamMaxVolume(AudioManager var0, int var1) {
      return var0.getStreamMaxVolume(var1);
   }

   public static int getStreamMinVolume(AudioManager var0, int var1) {
      return VERSION.SDK_INT >= 28 ? AudioManagerCompat.Api28Impl.getStreamMinVolume(var0, var1) : 0;
   }

   public static int requestAudioFocus(AudioManager var0, AudioFocusRequestCompat var1) {
      if (var0 != null) {
         if (var1 != null) {
            return VERSION.SDK_INT >= 26
               ? AudioManagerCompat.Api26Impl.requestAudioFocus(var0, var1.getAudioFocusRequest())
               : var0.requestAudioFocus(var1.getOnAudioFocusChangeListener(), var1.getAudioAttributesCompat().getLegacyStreamType(), var1.getFocusGain());
         } else {
            throw new IllegalArgumentException("AudioFocusRequestCompat must not be null");
         }
      } else {
         throw new IllegalArgumentException("AudioManager must not be null");
      }
   }

   private static class Api26Impl {
      static int abandonAudioFocusRequest(AudioManager var0, AudioFocusRequest var1) {
         return var0.abandonAudioFocusRequest(var1);
      }

      static int requestAudioFocus(AudioManager var0, AudioFocusRequest var1) {
         return var0.requestAudioFocus(var1);
      }
   }

   private static class Api28Impl {
      static int getStreamMinVolume(AudioManager var0, int var1) {
         return var0.getStreamMinVolume(var1);
      }
   }
}
