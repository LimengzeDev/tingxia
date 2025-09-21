package com.google.android.exoplayer2.metadata.mp4;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.common.primitives.Floats;

public final class SmtaMetadataEntry implements Metadata.Entry {
   public static final Creator<SmtaMetadataEntry> CREATOR = new Creator<SmtaMetadataEntry>() {
      public SmtaMetadataEntry createFromParcel(Parcel var1) {
         return new SmtaMetadataEntry(var1);
      }

      public SmtaMetadataEntry[] newArray(int var1) {
         return new SmtaMetadataEntry[var1];
      }
   };
   public final float captureFrameRate;
   public final int svcTemporalLayerCount;

   public SmtaMetadataEntry(float var1, int var2) {
      this.captureFrameRate = var1;
      this.svcTemporalLayerCount = var2;
   }

   private SmtaMetadataEntry(Parcel var1) {
      this.captureFrameRate = var1.readFloat();
      this.svcTemporalLayerCount = var1.readInt();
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
         if (this.captureFrameRate != var1.captureFrameRate || this.svcTemporalLayerCount != var1.svcTemporalLayerCount) {
            var2 = false;
         }

         return var2;
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return (527 + Floats.hashCode(this.captureFrameRate)) * 31 + this.svcTemporalLayerCount;
   }

   @Override
   public String toString() {
      float var1 = this.captureFrameRate;
      int var2 = this.svcTemporalLayerCount;
      StringBuilder var3 = new StringBuilder(73);
      var3.append("smta: captureFrameRate=");
      var3.append(var1);
      var3.append(", svcTemporalLayerCount=");
      var3.append(var2);
      return var3.toString();
   }

   public void writeToParcel(Parcel var1, int var2) {
      var1.writeFloat(this.captureFrameRate);
      var1.writeInt(this.svcTemporalLayerCount);
   }
}
