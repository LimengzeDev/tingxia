package com.google.android.exoplayer2.metadata.mp4;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.common.primitives.Longs;

public final class MotionPhotoMetadata implements Metadata.Entry {
   public static final Creator<MotionPhotoMetadata> CREATOR = new Creator<MotionPhotoMetadata>() {
      public MotionPhotoMetadata createFromParcel(Parcel var1) {
         return new MotionPhotoMetadata(var1);
      }

      public MotionPhotoMetadata[] newArray(int var1) {
         return new MotionPhotoMetadata[var1];
      }
   };
   public final long photoPresentationTimestampUs;
   public final long photoSize;
   public final long photoStartPosition;
   public final long videoSize;
   public final long videoStartPosition;

   public MotionPhotoMetadata(long var1, long var3, long var5, long var7, long var9) {
      this.photoStartPosition = var1;
      this.photoSize = var3;
      this.photoPresentationTimestampUs = var5;
      this.videoStartPosition = var7;
      this.videoSize = var9;
   }

   private MotionPhotoMetadata(Parcel var1) {
      this.photoStartPosition = var1.readLong();
      this.photoSize = var1.readLong();
      this.photoPresentationTimestampUs = var1.readLong();
      this.videoStartPosition = var1.readLong();
      this.videoSize = var1.readLong();
   }

   public int describeContents() {
      return 0;
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         var1 = var1;
         if (this.photoStartPosition != var1.photoStartPosition
            || this.photoSize != var1.photoSize
            || this.photoPresentationTimestampUs != var1.photoPresentationTimestampUs
            || this.videoStartPosition != var1.videoStartPosition
            || this.videoSize != var1.videoSize) {
            var2 = false;
         }

         return var2;
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return (
               (
                        ((527 + Longs.hashCode(this.photoStartPosition)) * 31 + Longs.hashCode(this.photoSize)) * 31
                           + Longs.hashCode(this.photoPresentationTimestampUs)
                     )
                     * 31
                  + Longs.hashCode(this.videoStartPosition)
            )
            * 31
         + Longs.hashCode(this.videoSize);
   }

   @Override
   public String toString() {
      long var1 = this.photoStartPosition;
      long var3 = this.photoSize;
      long var9 = this.photoPresentationTimestampUs;
      long var5 = this.videoStartPosition;
      long var7 = this.videoSize;
      StringBuilder var11 = new StringBuilder(218);
      var11.append("Motion photo metadata: photoStartPosition=");
      var11.append(var1);
      var11.append(", photoSize=");
      var11.append(var3);
      var11.append(", photoPresentationTimestampUs=");
      var11.append(var9);
      var11.append(", videoStartPosition=");
      var11.append(var5);
      var11.append(", videoSize=");
      var11.append(var7);
      return var11.toString();
   }

   public void writeToParcel(Parcel var1, int var2) {
      var1.writeLong(this.photoStartPosition);
      var1.writeLong(this.photoSize);
      var1.writeLong(this.photoPresentationTimestampUs);
      var1.writeLong(this.videoStartPosition);
      var1.writeLong(this.videoSize);
   }
}
