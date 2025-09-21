package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.exoplayer2.util.Util;
import java.util.Arrays;

public final class PrivFrame extends Id3Frame {
   public static final Creator<PrivFrame> CREATOR = new Creator<PrivFrame>() {
      public PrivFrame createFromParcel(Parcel var1) {
         return new PrivFrame(var1);
      }

      public PrivFrame[] newArray(int var1) {
         return new PrivFrame[var1];
      }
   };
   public static final String ID = "PRIV";
   public final String owner;
   public final byte[] privateData;

   PrivFrame(Parcel var1) {
      super("PRIV");
      this.owner = (String)Util.castNonNull(var1.readString());
      this.privateData = (byte[])Util.castNonNull(var1.createByteArray());
   }

   public PrivFrame(String var1, byte[] var2) {
      super("PRIV");
      this.owner = var1;
      this.privateData = var2;
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         var1 = var1;
         if (!Util.areEqual(this.owner, var1.owner) || !Arrays.equals(this.privateData, var1.privateData)) {
            var2 = false;
         }

         return var2;
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      String var2 = this.owner;
      int var1;
      if (var2 != null) {
         var1 = var2.hashCode();
      } else {
         var1 = 0;
      }

      return (527 + var1) * 31 + Arrays.hashCode(this.privateData);
   }

   @Override
   public String toString() {
      String var2 = this.id;
      String var1 = this.owner;
      StringBuilder var3 = new StringBuilder(String.valueOf(var2).length() + 8 + String.valueOf(var1).length());
      var3.append(var2);
      var3.append(": owner=");
      var3.append(var1);
      return var3.toString();
   }

   public void writeToParcel(Parcel var1, int var2) {
      var1.writeString(this.owner);
      var1.writeByteArray(this.privateData);
   }
}
