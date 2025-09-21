package androidx.media;

import android.util.Log;
import java.util.Arrays;

public class AudioAttributesImplBase implements AudioAttributesImpl {
   public int mContentType;
   public int mFlags;
   public int mLegacyStream;
   public int mUsage = 0;

   public AudioAttributesImplBase() {
      this.mContentType = 0;
      this.mFlags = 0;
      this.mLegacyStream = -1;
   }

   AudioAttributesImplBase(int var1, int var2, int var3, int var4) {
      this.mContentType = 0;
      this.mFlags = 0;
      this.mLegacyStream = -1;
      this.mContentType = var1;
      this.mFlags = var2;
      this.mUsage = var3;
      this.mLegacyStream = var4;
   }

   static int usageForStreamType(int var0) {
      switch (var0) {
         case 0:
            return 2;
         case 1:
         case 7:
            return 13;
         case 2:
            return 6;
         case 3:
            return 1;
         case 4:
            return 4;
         case 5:
            return 5;
         case 6:
            return 2;
         case 8:
            return 3;
         case 9:
         default:
            return 0;
         case 10:
            return 11;
      }
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = var1 instanceof AudioAttributesImplBase;
      boolean var3 = false;
      if (!var2) {
         return false;
      } else {
         var1 = var1;
         var2 = var3;
         if (this.mContentType == var1.getContentType()) {
            var2 = var3;
            if (this.mFlags == var1.getFlags()) {
               var2 = var3;
               if (this.mUsage == var1.getUsage()) {
                  var2 = var3;
                  if (this.mLegacyStream == var1.mLegacyStream) {
                     var2 = true;
                  }
               }
            }
         }

         return var2;
      }
   }

   @Override
   public Object getAudioAttributes() {
      return null;
   }

   @Override
   public int getContentType() {
      return this.mContentType;
   }

   @Override
   public int getFlags() {
      int var2 = this.mFlags;
      int var3 = this.getLegacyStreamType();
      int var1;
      if (var3 == 6) {
         var1 = var2 | 4;
      } else {
         var1 = var2;
         if (var3 == 7) {
            var1 = var2 | 1;
         }
      }

      return var1 & 273;
   }

   @Override
   public int getLegacyStreamType() {
      int var1 = this.mLegacyStream;
      return var1 != -1 ? var1 : AudioAttributesCompat.toVolumeStreamType(false, this.mFlags, this.mUsage);
   }

   @Override
   public int getRawLegacyStreamType() {
      return this.mLegacyStream;
   }

   @Override
   public int getUsage() {
      return this.mUsage;
   }

   @Override
   public int getVolumeControlStream() {
      return AudioAttributesCompat.toVolumeStreamType(true, this.mFlags, this.mUsage);
   }

   @Override
   public int hashCode() {
      return Arrays.hashCode(new Object[]{this.mContentType, this.mFlags, this.mUsage, this.mLegacyStream});
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder("AudioAttributesCompat:");
      if (this.mLegacyStream != -1) {
         var1.append(" stream=");
         var1.append(this.mLegacyStream);
         var1.append(" derived");
      }

      var1.append(" usage=");
      var1.append(AudioAttributesCompat.usageToString(this.mUsage));
      var1.append(" content=");
      var1.append(this.mContentType);
      var1.append(" flags=0x");
      var1.append(Integer.toHexString(this.mFlags).toUpperCase());
      return var1.toString();
   }

   static class Builder implements AudioAttributesImpl.Builder {
      private int mContentType;
      private int mFlags;
      private int mLegacyStream;
      private int mUsage = 0;

      Builder() {
         this.mContentType = 0;
         this.mFlags = 0;
         this.mLegacyStream = -1;
      }

      Builder(AudioAttributesCompat var1) {
         this.mContentType = 0;
         this.mFlags = 0;
         this.mLegacyStream = -1;
         this.mUsage = var1.getUsage();
         this.mContentType = var1.getContentType();
         this.mFlags = var1.getFlags();
         this.mLegacyStream = var1.getRawLegacyStreamType();
      }

      private AudioAttributesImplBase.Builder setInternalLegacyStreamType(int var1) {
         switch (var1) {
            case 0:
               this.mContentType = 1;
               break;
            case 2:
               this.mContentType = 4;
               break;
            case 3:
               this.mContentType = 2;
               break;
            case 4:
               this.mContentType = 4;
               break;
            case 5:
               this.mContentType = 4;
               break;
            case 6:
               this.mContentType = 1;
               this.mFlags |= 4;
               break;
            case 7:
               this.mFlags |= 1;
            case 1:
               this.mContentType = 4;
               break;
            case 8:
               this.mContentType = 4;
               break;
            case 9:
               this.mContentType = 4;
               break;
            case 10:
               this.mContentType = 1;
               break;
            default:
               StringBuilder var2 = new StringBuilder();
               var2.append("Invalid stream type ");
               var2.append(var1);
               var2.append(" for AudioAttributesCompat");
               Log.e("AudioAttributesCompat", var2.toString());
         }

         this.mUsage = AudioAttributesImplBase.usageForStreamType(var1);
         return this;
      }

      @Override
      public AudioAttributesImpl build() {
         return new AudioAttributesImplBase(this.mContentType, this.mFlags, this.mUsage, this.mLegacyStream);
      }

      public AudioAttributesImplBase.Builder setContentType(int var1) {
         if (var1 != 0 && var1 != 1 && var1 != 2 && var1 != 3 && var1 != 4) {
            this.mContentType = 0;
         } else {
            this.mContentType = var1;
         }

         return this;
      }

      public AudioAttributesImplBase.Builder setFlags(int var1) {
         this.mFlags |= var1 & 1023;
         return this;
      }

      public AudioAttributesImplBase.Builder setLegacyStreamType(int var1) {
         if (var1 != 10) {
            this.mLegacyStream = var1;
            return this.setInternalLegacyStreamType(var1);
         } else {
            throw new IllegalArgumentException("STREAM_ACCESSIBILITY is not a legacy stream type that was used for audio playback");
         }
      }

      public AudioAttributesImplBase.Builder setUsage(int var1) {
         switch (var1) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
               this.mUsage = var1;
               break;
            case 16:
               this.mUsage = 12;
               break;
            default:
               this.mUsage = 0;
         }

         return this;
      }
   }
}
