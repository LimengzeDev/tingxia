package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.exoplayer2.util.Util;
import java.util.Arrays;

public final class BinaryFrame extends Id3Frame {
   public static final Creator<BinaryFrame> CREATOR = new Creator<BinaryFrame>() {
      public BinaryFrame createFromParcel(Parcel var1) {
         return new BinaryFrame(var1);
      }

      public BinaryFrame[] newArray(int var1) {
         return new BinaryFrame[var1];
      }
   };
   public final byte[] data;

   BinaryFrame(Parcel var1) {
      super((String)Util.castNonNull(var1.readString()));
      this.data = (byte[])Util.castNonNull(var1.createByteArray());
   }

   public BinaryFrame(String var1, byte[] var2) {
      super(var1);
      this.data = var2;
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         var1 = var1;
         if (!this.id.equals(var1.id) || !Arrays.equals(this.data, var1.data)) {
            var2 = false;
         }

         return var2;
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return (527 + this.id.hashCode()) * 31 + Arrays.hashCode(this.data);
   }

   public void writeToParcel(Parcel var1, int var2) {
      var1.writeString(this.id);
      var1.writeByteArray(this.data);
   }
}
