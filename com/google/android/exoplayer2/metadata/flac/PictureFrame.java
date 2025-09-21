package com.google.android.exoplayer2.metadata.flac;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.exoplayer2.MediaMetadata;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.Charsets;
import java.util.Arrays;

public final class PictureFrame implements Metadata.Entry {
   public static final Creator<PictureFrame> CREATOR = new Creator<PictureFrame>() {
      public PictureFrame createFromParcel(Parcel var1) {
         return new PictureFrame(var1);
      }

      public PictureFrame[] newArray(int var1) {
         return new PictureFrame[var1];
      }
   };
   public final int colors;
   public final int depth;
   public final String description;
   public final int height;
   public final String mimeType;
   public final byte[] pictureData;
   public final int pictureType;
   public final int width;

   public PictureFrame(int var1, String var2, String var3, int var4, int var5, int var6, int var7, byte[] var8) {
      this.pictureType = var1;
      this.mimeType = var2;
      this.description = var3;
      this.width = var4;
      this.height = var5;
      this.depth = var6;
      this.colors = var7;
      this.pictureData = var8;
   }

   PictureFrame(Parcel var1) {
      this.pictureType = var1.readInt();
      this.mimeType = (String)Util.castNonNull(var1.readString());
      this.description = (String)Util.castNonNull(var1.readString());
      this.width = var1.readInt();
      this.height = var1.readInt();
      this.depth = var1.readInt();
      this.colors = var1.readInt();
      this.pictureData = (byte[])Util.castNonNull(var1.createByteArray());
   }

   public static PictureFrame fromPictureBlock(ParsableByteArray var0) {
      int var5 = var0.readInt();
      String var7 = var0.readString(var0.readInt(), Charsets.US_ASCII);
      String var8 = var0.readString(var0.readInt());
      int var6 = var0.readInt();
      int var2 = var0.readInt();
      int var4 = var0.readInt();
      int var1 = var0.readInt();
      int var3 = var0.readInt();
      byte[] var9 = new byte[var3];
      var0.readBytes(var9, 0, var3);
      return new PictureFrame(var5, var7, var8, var6, var2, var4, var1, var9);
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
         if (this.pictureType != var1.pictureType
            || !this.mimeType.equals(var1.mimeType)
            || !this.description.equals(var1.description)
            || this.width != var1.width
            || this.height != var1.height
            || this.depth != var1.depth
            || this.colors != var1.colors
            || !Arrays.equals(this.pictureData, var1.pictureData)) {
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
                        (((((527 + this.pictureType) * 31 + this.mimeType.hashCode()) * 31 + this.description.hashCode()) * 31 + this.width) * 31 + this.height)
                              * 31
                           + this.depth
                     )
                     * 31
                  + this.colors
            )
            * 31
         + Arrays.hashCode(this.pictureData);
   }

   @Override
   public void populateMediaMetadata(MediaMetadata.Builder var1) {
      var1.maybeSetArtworkData(this.pictureData, this.pictureType);
   }

   @Override
   public String toString() {
      String var2 = this.mimeType;
      String var1 = this.description;
      StringBuilder var3 = new StringBuilder(String.valueOf(var2).length() + 32 + String.valueOf(var1).length());
      var3.append("Picture: mimeType=");
      var3.append(var2);
      var3.append(", description=");
      var3.append(var1);
      return var3.toString();
   }

   public void writeToParcel(Parcel var1, int var2) {
      var1.writeInt(this.pictureType);
      var1.writeString(this.mimeType);
      var1.writeString(this.description);
      var1.writeInt(this.width);
      var1.writeInt(this.height);
      var1.writeInt(this.depth);
      var1.writeInt(this.colors);
      var1.writeByteArray(this.pictureData);
   }
}
