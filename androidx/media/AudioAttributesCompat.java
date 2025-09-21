package androidx.media;

import android.media.AudioAttributes;
import android.os.Build.VERSION;
import android.util.SparseIntArray;
import androidx.versionedparcelable.VersionedParcelable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

public class AudioAttributesCompat implements VersionedParcelable {
   public static final int CONTENT_TYPE_MOVIE = 3;
   public static final int CONTENT_TYPE_MUSIC = 2;
   public static final int CONTENT_TYPE_SONIFICATION = 4;
   public static final int CONTENT_TYPE_SPEECH = 1;
   public static final int CONTENT_TYPE_UNKNOWN = 0;
   static final int FLAG_ALL = 1023;
   static final int FLAG_ALL_PUBLIC = 273;
   public static final int FLAG_AUDIBILITY_ENFORCED = 1;
   static final int FLAG_BEACON = 8;
   static final int FLAG_BYPASS_INTERRUPTION_POLICY = 64;
   static final int FLAG_BYPASS_MUTE = 128;
   static final int FLAG_DEEP_BUFFER = 512;
   public static final int FLAG_HW_AV_SYNC = 16;
   static final int FLAG_HW_HOTWORD = 32;
   static final int FLAG_LOW_LATENCY = 256;
   static final int FLAG_SCO = 4;
   static final int FLAG_SECURE = 2;
   static final int INVALID_STREAM_TYPE = -1;
   private static final int[] SDK_USAGES = new int[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 16};
   private static final int SUPPRESSIBLE_CALL = 2;
   private static final int SUPPRESSIBLE_NOTIFICATION = 1;
   private static final SparseIntArray SUPPRESSIBLE_USAGES;
   static final String TAG = "AudioAttributesCompat";
   public static final int USAGE_ALARM = 4;
   public static final int USAGE_ASSISTANCE_ACCESSIBILITY = 11;
   public static final int USAGE_ASSISTANCE_NAVIGATION_GUIDANCE = 12;
   public static final int USAGE_ASSISTANCE_SONIFICATION = 13;
   public static final int USAGE_ASSISTANT = 16;
   public static final int USAGE_GAME = 14;
   public static final int USAGE_MEDIA = 1;
   public static final int USAGE_NOTIFICATION = 5;
   public static final int USAGE_NOTIFICATION_COMMUNICATION_DELAYED = 9;
   public static final int USAGE_NOTIFICATION_COMMUNICATION_INSTANT = 8;
   public static final int USAGE_NOTIFICATION_COMMUNICATION_REQUEST = 7;
   public static final int USAGE_NOTIFICATION_EVENT = 10;
   public static final int USAGE_NOTIFICATION_RINGTONE = 6;
   public static final int USAGE_UNKNOWN = 0;
   static final int USAGE_VIRTUAL_SOURCE = 15;
   public static final int USAGE_VOICE_COMMUNICATION = 2;
   public static final int USAGE_VOICE_COMMUNICATION_SIGNALLING = 3;
   static boolean sForceLegacyBehavior;
   public AudioAttributesImpl mImpl;

   static {
      SparseIntArray var0 = new SparseIntArray();
      SUPPRESSIBLE_USAGES = var0;
      var0.put(5, 1);
      var0.put(6, 2);
      var0.put(7, 2);
      var0.put(8, 1);
      var0.put(9, 1);
      var0.put(10, 1);
   }

   public AudioAttributesCompat() {
   }

   AudioAttributesCompat(AudioAttributesImpl var1) {
      this.mImpl = var1;
   }

   public static void setForceLegacyBehavior(boolean var0) {
      sForceLegacyBehavior = var0;
   }

   static int toVolumeStreamType(boolean var0, int var1, int var2) {
      byte var3 = 1;
      if ((var1 & 1) == 1) {
         byte var8;
         if (var0) {
            var8 = var3;
         } else {
            var8 = 7;
         }

         return var8;
      } else {
         var3 = 0;
         byte var4 = 0;
         if ((var1 & 4) == 4) {
            byte var7;
            if (var0) {
               var7 = var4;
            } else {
               var7 = 6;
            }

            return var7;
         } else {
            byte var6 = var3;
            switch (var2) {
               case 0:
               case 1:
               case 12:
               case 14:
               case 16:
                  return 3;
               case 3:
                  if (var0) {
                     var6 = var3;
                  } else {
                     var6 = 8;
                  }
               case 2:
                  return var6;
               case 4:
                  return 4;
               case 5:
               case 7:
               case 8:
               case 9:
               case 10:
                  return 5;
               case 6:
                  return 2;
               case 11:
                  return 10;
               case 13:
                  return 1;
               case 15:
               default:
                  if (!var0) {
                     return 3;
                  } else {
                     StringBuilder var5 = new StringBuilder();
                     var5.append("Unknown usage value ");
                     var5.append(var2);
                     var5.append(" in audio attributes");
                     throw new IllegalArgumentException(var5.toString());
                  }
            }
         }
      }
   }

   static String usageToString(int var0) {
      switch (var0) {
         case 0:
            return "USAGE_UNKNOWN";
         case 1:
            return "USAGE_MEDIA";
         case 2:
            return "USAGE_VOICE_COMMUNICATION";
         case 3:
            return "USAGE_VOICE_COMMUNICATION_SIGNALLING";
         case 4:
            return "USAGE_ALARM";
         case 5:
            return "USAGE_NOTIFICATION";
         case 6:
            return "USAGE_NOTIFICATION_RINGTONE";
         case 7:
            return "USAGE_NOTIFICATION_COMMUNICATION_REQUEST";
         case 8:
            return "USAGE_NOTIFICATION_COMMUNICATION_INSTANT";
         case 9:
            return "USAGE_NOTIFICATION_COMMUNICATION_DELAYED";
         case 10:
            return "USAGE_NOTIFICATION_EVENT";
         case 11:
            return "USAGE_ASSISTANCE_ACCESSIBILITY";
         case 12:
            return "USAGE_ASSISTANCE_NAVIGATION_GUIDANCE";
         case 13:
            return "USAGE_ASSISTANCE_SONIFICATION";
         case 14:
            return "USAGE_GAME";
         case 15:
         default:
            StringBuilder var1 = new StringBuilder();
            var1.append("unknown usage ");
            var1.append(var0);
            return var1.toString();
         case 16:
            return "USAGE_ASSISTANT";
      }
   }

   public static AudioAttributesCompat wrap(Object var0) {
      if (sForceLegacyBehavior) {
         return null;
      } else if (VERSION.SDK_INT >= 26) {
         return new AudioAttributesCompat(new AudioAttributesImplApi26((AudioAttributes)var0));
      } else {
         return VERSION.SDK_INT >= 21 ? new AudioAttributesCompat(new AudioAttributesImplApi21((AudioAttributes)var0)) : null;
      }
   }

   @Override
   public boolean equals(Object var1) {
      boolean var3 = var1 instanceof AudioAttributesCompat;
      boolean var2 = false;
      if (!var3) {
         return false;
      } else {
         var1 = var1;
         AudioAttributesImpl var4 = this.mImpl;
         if (var4 == null) {
            if (var1.mImpl == null) {
               var2 = true;
            }

            return var2;
         } else {
            return var4.equals(var1.mImpl);
         }
      }
   }

   public int getContentType() {
      return this.mImpl.getContentType();
   }

   public int getFlags() {
      return this.mImpl.getFlags();
   }

   public int getLegacyStreamType() {
      return this.mImpl.getLegacyStreamType();
   }

   int getRawLegacyStreamType() {
      return this.mImpl.getRawLegacyStreamType();
   }

   public int getUsage() {
      return this.mImpl.getUsage();
   }

   public int getVolumeControlStream() {
      return this.mImpl.getVolumeControlStream();
   }

   @Override
   public int hashCode() {
      return this.mImpl.hashCode();
   }

   @Override
   public String toString() {
      return this.mImpl.toString();
   }

   public Object unwrap() {
      return this.mImpl.getAudioAttributes();
   }

   @Retention(RetentionPolicy.SOURCE)
   public @interface AttributeContentType {
   }

   @Retention(RetentionPolicy.SOURCE)
   public @interface AttributeUsage {
   }

   abstract static class AudioManagerHidden {
      public static final int STREAM_ACCESSIBILITY = 10;
      public static final int STREAM_BLUETOOTH_SCO = 6;
      public static final int STREAM_SYSTEM_ENFORCED = 7;
      public static final int STREAM_TTS = 9;

      private AudioManagerHidden() {
      }
   }

   public static class Builder {
      final AudioAttributesImpl.Builder mBuilderImpl;

      public Builder() {
         if (AudioAttributesCompat.sForceLegacyBehavior) {
            this.mBuilderImpl = new AudioAttributesImplBase.Builder();
         } else if (VERSION.SDK_INT >= 26) {
            this.mBuilderImpl = new AudioAttributesImplApi26.Builder();
         } else if (VERSION.SDK_INT >= 21) {
            this.mBuilderImpl = new AudioAttributesImplApi21.Builder();
         } else {
            this.mBuilderImpl = new AudioAttributesImplBase.Builder();
         }
      }

      public Builder(AudioAttributesCompat var1) {
         if (AudioAttributesCompat.sForceLegacyBehavior) {
            this.mBuilderImpl = new AudioAttributesImplBase.Builder(var1);
         } else if (VERSION.SDK_INT >= 26) {
            this.mBuilderImpl = new AudioAttributesImplApi26.Builder(var1.unwrap());
         } else if (VERSION.SDK_INT >= 21) {
            this.mBuilderImpl = new AudioAttributesImplApi21.Builder(var1.unwrap());
         } else {
            this.mBuilderImpl = new AudioAttributesImplBase.Builder(var1);
         }
      }

      public AudioAttributesCompat build() {
         return new AudioAttributesCompat(this.mBuilderImpl.build());
      }

      public AudioAttributesCompat.Builder setContentType(int var1) {
         this.mBuilderImpl.setContentType(var1);
         return this;
      }

      public AudioAttributesCompat.Builder setFlags(int var1) {
         this.mBuilderImpl.setFlags(var1);
         return this;
      }

      public AudioAttributesCompat.Builder setLegacyStreamType(int var1) {
         this.mBuilderImpl.setLegacyStreamType(var1);
         return this;
      }

      public AudioAttributesCompat.Builder setUsage(int var1) {
         this.mBuilderImpl.setUsage(var1);
         return this;
      }
   }
}
