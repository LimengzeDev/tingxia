package com.google.android.exoplayer2.metadata.dvbsi;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.Assertions;

public final class AppInfoTable implements Metadata.Entry {
   public static final int CONTROL_CODE_AUTOSTART = 1;
   public static final int CONTROL_CODE_PRESENT = 2;
   public static final Creator<AppInfoTable> CREATOR = new Creator<AppInfoTable>() {
      public AppInfoTable createFromParcel(Parcel var1) {
         String var2 = (String)Assertions.checkNotNull(var1.readString());
         return new AppInfoTable(var1.readInt(), var2);
      }

      public AppInfoTable[] newArray(int var1) {
         return new AppInfoTable[var1];
      }
   };
   public final int controlCode;
   public final String url;

   public AppInfoTable(int var1, String var2) {
      this.controlCode = var1;
      this.url = var2;
   }

   public int describeContents() {
      return 0;
   }

   @Override
   public String toString() {
      int var1 = this.controlCode;
      String var3 = this.url;
      StringBuilder var2 = new StringBuilder(String.valueOf(var3).length() + 33);
      var2.append("Ait(controlCode=");
      var2.append(var1);
      var2.append(",url=");
      var2.append(var3);
      var2.append(")");
      return var2.toString();
   }

   public void writeToParcel(Parcel var1, int var2) {
      var1.writeString(this.url);
      var1.writeInt(this.controlCode);
   }
}
