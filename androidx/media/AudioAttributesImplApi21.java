package androidx.media;

import android.media.AudioAttributes;

public class AudioAttributesImplApi21 implements AudioAttributesImpl {
   public AudioAttributes mAudioAttributes;
   public int mLegacyStreamType = -1;

   public AudioAttributesImplApi21() {
   }

   AudioAttributesImplApi21(AudioAttributes var1) {
      this(var1, -1);
   }

   AudioAttributesImplApi21(AudioAttributes var1, int var2) {
      this.mAudioAttributes = var1;
      this.mLegacyStreamType = var2;
   }

   @Override
   public boolean equals(Object var1) {
      if (!(var1 instanceof AudioAttributesImplApi21)) {
         return false;
      } else {
         var1 = var1;
         return this.mAudioAttributes.equals(var1.mAudioAttributes);
      }
   }

   @Override
   public Object getAudioAttributes() {
      return this.mAudioAttributes;
   }

   @Override
   public int getContentType() {
      return this.mAudioAttributes.getContentType();
   }

   @Override
   public int getFlags() {
      return this.mAudioAttributes.getFlags();
   }

   @Override
   public int getLegacyStreamType() {
      int var1 = this.mLegacyStreamType;
      return var1 != -1 ? var1 : AudioAttributesCompat.toVolumeStreamType(false, this.getFlags(), this.getUsage());
   }

   @Override
   public int getRawLegacyStreamType() {
      return this.mLegacyStreamType;
   }

   @Override
   public int getUsage() {
      return this.mAudioAttributes.getUsage();
   }

   @Override
   public int getVolumeControlStream() {
      return AudioAttributesCompat.toVolumeStreamType(true, this.getFlags(), this.getUsage());
   }

   @Override
   public int hashCode() {
      return this.mAudioAttributes.hashCode();
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("AudioAttributesCompat: audioattributes=");
      var1.append(this.mAudioAttributes);
      return var1.toString();
   }

   static class Builder implements AudioAttributesImpl.Builder {
      final android.media.AudioAttributes.Builder mFwkBuilder;

      Builder() {
         this.mFwkBuilder = new android.media.AudioAttributes.Builder();
      }

      Builder(Object var1) {
         this.mFwkBuilder = new android.media.AudioAttributes.Builder((AudioAttributes)var1);
      }

      @Override
      public AudioAttributesImpl build() {
         return new AudioAttributesImplApi21(this.mFwkBuilder.build());
      }

      public AudioAttributesImplApi21.Builder setContentType(int var1) {
         this.mFwkBuilder.setContentType(var1);
         return this;
      }

      public AudioAttributesImplApi21.Builder setFlags(int var1) {
         this.mFwkBuilder.setFlags(var1);
         return this;
      }

      public AudioAttributesImplApi21.Builder setLegacyStreamType(int var1) {
         this.mFwkBuilder.setLegacyStreamType(var1);
         return this;
      }

      public AudioAttributesImplApi21.Builder setUsage(int var1) {
         int var2 = var1;
         if (var1 == 16) {
            var2 = 12;
         }

         this.mFwkBuilder.setUsage(var2);
         return this;
      }
   }
}
