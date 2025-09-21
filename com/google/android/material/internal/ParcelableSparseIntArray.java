package com.google.android.material.internal;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import android.util.SparseIntArray;

public class ParcelableSparseIntArray extends SparseIntArray implements Parcelable {
   public static final Creator<ParcelableSparseIntArray> CREATOR = new Creator<ParcelableSparseIntArray>() {
      public ParcelableSparseIntArray createFromParcel(Parcel var1) {
         int var3 = var1.readInt();
         ParcelableSparseIntArray var5 = new ParcelableSparseIntArray(var3);
         int[] var4 = new int[var3];
         int[] var6 = new int[var3];
         var1.readIntArray(var4);
         var1.readIntArray(var6);

         for (int var2 = 0; var2 < var3; var2++) {
            var5.put(var4[var2], var6[var2]);
         }

         return var5;
      }

      public ParcelableSparseIntArray[] newArray(int var1) {
         return new ParcelableSparseIntArray[var1];
      }
   };

   public ParcelableSparseIntArray() {
   }

   public ParcelableSparseIntArray(int var1) {
      super(var1);
   }

   public ParcelableSparseIntArray(SparseIntArray var1) {
      for (int var2 = 0; var2 < var1.size(); var2++) {
         this.put(var1.keyAt(var2), var1.valueAt(var2));
      }
   }

   public int describeContents() {
      return 0;
   }

   public void writeToParcel(Parcel var1, int var2) {
      int[] var3 = new int[this.size()];
      int[] var4 = new int[this.size()];

      for (int var5 = 0; var5 < this.size(); var5++) {
         var3[var5] = this.keyAt(var5);
         var4[var5] = this.valueAt(var5);
      }

      var1.writeInt(this.size());
      var1.writeIntArray(var3);
      var1.writeIntArray(var4);
   }
}
