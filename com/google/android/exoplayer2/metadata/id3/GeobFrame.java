package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.exoplayer2.util.Util;
import java.util.Arrays;

public final class GeobFrame extends Id3Frame {
   public static final Creator<GeobFrame> CREATOR = new Creator<GeobFrame>() {
      public GeobFrame createFromParcel(Parcel var1) {
         return new GeobFrame(var1);
      }

      public GeobFrame[] newArray(int var1) {
         return new GeobFrame[var1];
      }
   };
   public static final String ID = "GEOB";
   public final byte[] data;
   public final String description;
   public final String filename;
   public final String mimeType;

   GeobFrame(Parcel var1) {
      super("GEOB");
      this.mimeType = (String)Util.castNonNull(var1.readString());
      this.filename = (String)Util.castNonNull(var1.readString());
      this.description = (String)Util.castNonNull(var1.readString());
      this.data = (byte[])Util.castNonNull(var1.createByteArray());
   }

   public GeobFrame(String var1, String var2, String var3, byte[] var4) {
      super("GEOB");
      this.mimeType = var1;
      this.filename = var2;
      this.description = var3;
      this.data = var4;
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         var1 = var1;
         if (!Util.areEqual(this.mimeType, var1.mimeType)
            || !Util.areEqual(this.filename, var1.filename)
            || !Util.areEqual(this.description, var1.description)
            || !Arrays.equals(this.data, var1.data)) {
            var2 = false;
         }

         return var2;
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      String var4 = this.mimeType;
      int var3 = 0;
      int var1;
      if (var4 != null) {
         var1 = var4.hashCode();
      } else {
         var1 = 0;
      }

      var4 = this.filename;
      int var2;
      if (var4 != null) {
         var2 = var4.hashCode();
      } else {
         var2 = 0;
      }

      var4 = this.description;
      if (var4 != null) {
         var3 = var4.hashCode();
      }

      return (((527 + var1) * 31 + var2) * 31 + var3) * 31 + Arrays.hashCode(this.data);
   }

   @Override
   public String toString() {
      String var3 = this.id;
      String var1 = this.mimeType;
      String var5 = this.filename;
      String var2 = this.description;
      StringBuilder var4 = new StringBuilder(
         String.valueOf(var3).length() + 36 + String.valueOf(var1).length() + String.valueOf(var5).length() + String.valueOf(var2).length()
      );
      var4.append(var3);
      var4.append(": mimeType=");
      var4.append(var1);
      var4.append(", filename=");
      var4.append(var5);
      var4.append(", description=");
      var4.append(var2);
      return var4.toString();
   }

   public void writeToParcel(Parcel var1, int var2) {
      var1.writeString(this.mimeType);
      var1.writeString(this.filename);
      var1.writeString(this.description);
      var1.writeByteArray(this.data);
   }
}
