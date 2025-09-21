package androidx.media;

import android.media.AudioAttributes;

public class AudioAttributesImplApi26 extends AudioAttributesImplApi21 {
   public AudioAttributesImplApi26() {
   }

   AudioAttributesImplApi26(AudioAttributes var1) {
      super(var1, -1);
   }

   @Override
   public int getVolumeControlStream() {
      return this.mAudioAttributes.getVolumeControlStream();
   }

   static class Builder extends AudioAttributesImplApi21.Builder {
      Builder() {
      }

      Builder(Object var1) {
         super(var1);
      }

      @Override
      public AudioAttributesImpl build() {
         return new AudioAttributesImplApi26(this.mFwkBuilder.build());
      }

      public AudioAttributesImplApi26.Builder setUsage(int var1) {
         this.mFwkBuilder.setUsage(var1);
         return this;
      }
   }
}
