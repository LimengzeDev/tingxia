package com.google.android.exoplayer2.audio;

import android.os.Bundle;
import com.google.android.exoplayer2.Bundleable;
import com.google.android.exoplayer2.util.Util;

public final class AudioAttributes implements Bundleable {
   public static final Bundleable.Creator<AudioAttributes> CREATOR = AudioAttributes$$ExternalSyntheticLambda0.INSTANCE;
   public static final AudioAttributes DEFAULT = new AudioAttributes.Builder().build();
   private static final int FIELD_ALLOWED_CAPTURE_POLICY = 3;
   private static final int FIELD_CONTENT_TYPE = 0;
   private static final int FIELD_FLAGS = 1;
   private static final int FIELD_SPATIALIZATION_BEHAVIOR = 4;
   private static final int FIELD_USAGE = 2;
   public final int allowedCapturePolicy;
   private android.media.AudioAttributes audioAttributesV21;
   public final int contentType;
   public final int flags;
   public final int spatializationBehavior;
   public final int usage;

   private AudioAttributes(int var1, int var2, int var3, int var4, int var5) {
      this.contentType = var1;
      this.flags = var2;
      this.usage = var3;
      this.allowedCapturePolicy = var4;
      this.spatializationBehavior = var5;
   }

   private static String keyForField(int var0) {
      return Integer.toString(var0, 36);
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         var1 = var1;
         if (this.contentType != var1.contentType
            || this.flags != var1.flags
            || this.usage != var1.usage
            || this.allowedCapturePolicy != var1.allowedCapturePolicy
            || this.spatializationBehavior != var1.spatializationBehavior) {
            var2 = false;
         }

         return var2;
      } else {
         return false;
      }
   }

   public android.media.AudioAttributes getAudioAttributesV21() {
      if (this.audioAttributesV21 == null) {
         android.media.AudioAttributes.Builder var1 = new android.media.AudioAttributes.Builder()
            .setContentType(this.contentType)
            .setFlags(this.flags)
            .setUsage(this.usage);
         if (Util.SDK_INT >= 29) {
            AudioAttributes.Api29.setAllowedCapturePolicy(var1, this.allowedCapturePolicy);
         }

         if (Util.SDK_INT >= 32) {
            AudioAttributes.Api32.setSpatializationBehavior(var1, this.spatializationBehavior);
         }

         this.audioAttributesV21 = var1.build();
      }

      return this.audioAttributesV21;
   }

   @Override
   public int hashCode() {
      return ((((527 + this.contentType) * 31 + this.flags) * 31 + this.usage) * 31 + this.allowedCapturePolicy) * 31 + this.spatializationBehavior;
   }

   @Override
   public Bundle toBundle() {
      Bundle var1 = new Bundle();
      var1.putInt(keyForField(0), this.contentType);
      var1.putInt(keyForField(1), this.flags);
      var1.putInt(keyForField(2), this.usage);
      var1.putInt(keyForField(3), this.allowedCapturePolicy);
      var1.putInt(keyForField(4), this.spatializationBehavior);
      return var1;
   }

   private static final class Api29 {
      public static void setAllowedCapturePolicy(android.media.AudioAttributes.Builder var0, int var1) {
         var0.setAllowedCapturePolicy(var1);
      }
   }

   private static final class Api32 {
      public static void setSpatializationBehavior(android.media.AudioAttributes.Builder var0, int var1) {
         try {
            var0.getClass().getMethod("setSpatializationBehavior", int.class).invoke(var0, var1);
         } catch (Exception var2) {
         }
      }
   }

   public static final class Builder {
      private int allowedCapturePolicy;
      private int contentType = 0;
      private int flags = 0;
      private int spatializationBehavior;
      private int usage = 1;

      public Builder() {
         this.allowedCapturePolicy = 1;
         this.spatializationBehavior = 0;
      }

      public AudioAttributes build() {
         return new AudioAttributes(this.contentType, this.flags, this.usage, this.allowedCapturePolicy, this.spatializationBehavior);
      }

      public AudioAttributes.Builder setAllowedCapturePolicy(int var1) {
         this.allowedCapturePolicy = var1;
         return this;
      }

      public AudioAttributes.Builder setContentType(int var1) {
         this.contentType = var1;
         return this;
      }

      public AudioAttributes.Builder setFlags(int var1) {
         this.flags = var1;
         return this;
      }

      public AudioAttributes.Builder setSpatializationBehavior(int var1) {
         this.spatializationBehavior = var1;
         return this;
      }

      public AudioAttributes.Builder setUsage(int var1) {
         this.usage = var1;
         return this;
      }
   }
}
