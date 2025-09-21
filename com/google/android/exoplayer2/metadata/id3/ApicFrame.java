package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.exoplayer2.MediaMetadata;
import com.google.android.exoplayer2.util.Util;
import java.util.Arrays;

public final class ApicFrame extends Id3Frame {
   public static final Creator<ApicFrame> CREATOR = new Creator<ApicFrame>() {
      public ApicFrame createFromParcel(Parcel var1) {
         return new ApicFrame(var1);
      }

      public ApicFrame[] newArray(int var1) {
         return new ApicFrame[var1];
      }
   };
   public static final String ID = "APIC";
   public final String description;
   public final String mimeType;
   public final byte[] pictureData;
   public final int pictureType;

   ApicFrame(Parcel var1) {
      super("APIC");
      this.mimeType = (String)Util.castNonNull(var1.readString());
      this.description = var1.readString();
      this.pictureType = var1.readInt();
      this.pictureData = (byte[])Util.castNonNull(var1.createByteArray());
   }

   public ApicFrame(String var1, String var2, int var3, byte[] var4) {
      super("APIC");
      this.mimeType = var1;
      this.description = var2;
      this.pictureType = var3;
      this.pictureData = var4;
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         var1 = var1;
         if (this.pictureType != var1.pictureType
            || !Util.areEqual(this.mimeType, var1.mimeType)
            || !Util.areEqual(this.description, var1.description)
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
      int var3 = this.pictureType;
      String var4 = this.mimeType;
      int var2 = 0;
      int var1;
      if (var4 != null) {
         var1 = var4.hashCode();
      } else {
         var1 = 0;
      }

      var4 = this.description;
      if (var4 != null) {
         var2 = var4.hashCode();
      }

      return (((527 + var3) * 31 + var1) * 31 + var2) * 31 + Arrays.hashCode(this.pictureData);
   }

   @Override
   public void populateMediaMetadata(MediaMetadata.Builder var1) {
      var1.maybeSetArtworkData(this.pictureData, this.pictureType);
   }

   @Override
   public String toString() {
      String var2 = this.id;
      String var4 = this.mimeType;
      String var1 = this.description;
      StringBuilder var3 = new StringBuilder(String.valueOf(var2).length() + 25 + String.valueOf(var4).length() + String.valueOf(var1).length());
      var3.append(var2);
      var3.append(": mimeType=");
      var3.append(var4);
      var3.append(", description=");
      var3.append(var1);
      return var3.toString();
   }

   public void writeToParcel(Parcel var1, int var2) {
      var1.writeString(this.mimeType);
      var1.writeString(this.description);
      var1.writeInt(this.pictureType);
      var1.writeByteArray(this.pictureData);
   }
}
