package com.google.android.exoplayer2.offline;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;

public final class StreamKey implements Comparable<StreamKey>, Parcelable {
   public static final Creator<StreamKey> CREATOR = new Creator<StreamKey>() {
      public StreamKey createFromParcel(Parcel var1) {
         return new StreamKey(var1);
      }

      public StreamKey[] newArray(int var1) {
         return new StreamKey[var1];
      }
   };
   public final int groupIndex;
   public final int periodIndex;
   public final int streamIndex;
   @Deprecated
   public final int trackIndex;

   public StreamKey(int var1, int var2) {
      this(0, var1, var2);
   }

   public StreamKey(int var1, int var2, int var3) {
      this.periodIndex = var1;
      this.groupIndex = var2;
      this.streamIndex = var3;
      this.trackIndex = var3;
   }

   StreamKey(Parcel var1) {
      this.periodIndex = var1.readInt();
      this.groupIndex = var1.readInt();
      int var2 = var1.readInt();
      this.streamIndex = var2;
      this.trackIndex = var2;
   }

   public int compareTo(StreamKey var1) {
      int var3 = this.periodIndex - var1.periodIndex;
      int var2 = var3;
      if (var3 == 0) {
         var3 = this.groupIndex - var1.groupIndex;
         var2 = var3;
         if (var3 == 0) {
            var2 = this.streamIndex - var1.streamIndex;
         }
      }

      return var2;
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
         if (this.periodIndex != var1.periodIndex || this.groupIndex != var1.groupIndex || this.streamIndex != var1.streamIndex) {
            var2 = false;
         }

         return var2;
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return (this.periodIndex * 31 + this.groupIndex) * 31 + this.streamIndex;
   }

   @Override
   public String toString() {
      int var3 = this.periodIndex;
      int var1 = this.groupIndex;
      int var2 = this.streamIndex;
      StringBuilder var4 = new StringBuilder(35);
      var4.append(var3);
      var4.append(".");
      var4.append(var1);
      var4.append(".");
      var4.append(var2);
      return var4.toString();
   }

   public void writeToParcel(Parcel var1, int var2) {
      var1.writeInt(this.periodIndex);
      var1.writeInt(this.groupIndex);
      var1.writeInt(this.streamIndex);
   }
}
