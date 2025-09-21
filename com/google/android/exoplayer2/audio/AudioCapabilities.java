package com.google.android.exoplayer2.audio;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioTrack;
import android.net.Uri;
import android.provider.Settings.Global;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableList.Builder;
import com.google.common.primitives.Ints;
import java.util.Arrays;

public final class AudioCapabilities {
   private static final int[] ALL_SURROUND_ENCODINGS = new int[]{5, 6, 18, 17, 14, 7, 8};
   public static final AudioCapabilities DEFAULT_AUDIO_CAPABILITIES = new AudioCapabilities(new int[]{2}, 8);
   private static final int DEFAULT_MAX_CHANNEL_COUNT = 8;
   private static final int DEFAULT_SAMPLE_RATE_HZ = 48000;
   private static final AudioCapabilities EXTERNAL_SURROUND_SOUND_CAPABILITIES = new AudioCapabilities(new int[]{2, 5, 6}, 8);
   private static final String EXTERNAL_SURROUND_SOUND_KEY = "external_surround_sound_enabled";
   private final int maxChannelCount;
   private final int[] supportedEncodings;

   public AudioCapabilities(int[] var1, int var2) {
      if (var1 != null) {
         var1 = Arrays.copyOf(var1, var1.length);
         this.supportedEncodings = var1;
         Arrays.sort(var1);
      } else {
         this.supportedEncodings = new int[0];
      }

      this.maxChannelCount = var2;
   }

   private static boolean deviceMaySetExternalSurroundSoundGlobalSetting() {
      boolean var0;
      if (Util.SDK_INT < 17 || !"Amazon".equals(Util.MANUFACTURER) && !"Xiaomi".equals(Util.MANUFACTURER)) {
         var0 = false;
      } else {
         var0 = true;
      }

      return var0;
   }

   public static AudioCapabilities getCapabilities(Context var0) {
      return getCapabilities(var0, var0.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")));
   }

   static AudioCapabilities getCapabilities(Context var0, Intent var1) {
      if (deviceMaySetExternalSurroundSoundGlobalSetting() && Global.getInt(var0.getContentResolver(), "external_surround_sound_enabled", 0) == 1) {
         return EXTERNAL_SURROUND_SOUND_CAPABILITIES;
      } else if (Util.SDK_INT < 29 || !Util.isTv(var0) && !Util.isAutomotive(var0)) {
         return var1 != null && var1.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) != 0
            ? new AudioCapabilities(var1.getIntArrayExtra("android.media.extra.ENCODINGS"), var1.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 8))
            : DEFAULT_AUDIO_CAPABILITIES;
      } else {
         return new AudioCapabilities(AudioCapabilities.Api29.getDirectPlaybackSupportedEncodings(), 8);
      }
   }

   static Uri getExternalSurroundSoundGlobalSettingUri() {
      Uri var0;
      if (deviceMaySetExternalSurroundSoundGlobalSetting()) {
         var0 = Global.getUriFor("external_surround_sound_enabled");
      } else {
         var0 = null;
      }

      return var0;
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof AudioCapabilities)) {
         return false;
      } else {
         var1 = var1;
         if (!Arrays.equals(this.supportedEncodings, var1.supportedEncodings) || this.maxChannelCount != var1.maxChannelCount) {
            var2 = false;
         }

         return var2;
      }
   }

   public int getMaxChannelCount() {
      return this.maxChannelCount;
   }

   @Override
   public int hashCode() {
      return this.maxChannelCount + Arrays.hashCode(this.supportedEncodings) * 31;
   }

   public boolean supportsEncoding(int var1) {
      boolean var2;
      if (Arrays.binarySearch(this.supportedEncodings, var1) >= 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   @Override
   public String toString() {
      int var1 = this.maxChannelCount;
      String var2 = Arrays.toString(this.supportedEncodings);
      StringBuilder var3 = new StringBuilder(String.valueOf(var2).length() + 67);
      var3.append("AudioCapabilities[maxChannelCount=");
      var3.append(var1);
      var3.append(", supportedEncodings=");
      var3.append(var2);
      var3.append("]");
      return var3.toString();
   }

   private static final class Api29 {
      public static int[] getDirectPlaybackSupportedEncodings() {
         Builder var3 = ImmutableList.builder();

         for (int var2 : AudioCapabilities.ALL_SURROUND_ENCODINGS) {
            if (AudioTrack.isDirectPlaybackSupported(
               new android.media.AudioFormat.Builder().setChannelMask(12).setEncoding(var2).setSampleRate(48000).build(),
               new android.media.AudioAttributes.Builder().setUsage(1).setContentType(3).setFlags(0).build()
            )) {
               var3.add(var2);
            }
         }

         var3.add(2);
         return Ints.toArray(var3.build());
      }
   }
}
