package com.google.android.exoplayer2.metadata.icy;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.exoplayer2.MediaMetadata;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.Assertions;
import java.util.Arrays;

public final class IcyInfo implements Metadata.Entry {
   public static final Creator<IcyInfo> CREATOR = new Creator<IcyInfo>() {
      public IcyInfo createFromParcel(Parcel var1) {
         return new IcyInfo(var1);
      }

      public IcyInfo[] newArray(int var1) {
         return new IcyInfo[var1];
      }
   };
   public final byte[] rawMetadata;
   public final String title;
   public final String url;

   IcyInfo(Parcel var1) {
      this.rawMetadata = (byte[])Assertions.checkNotNull(var1.createByteArray());
      this.title = var1.readString();
      this.url = var1.readString();
   }

   public IcyInfo(byte[] var1, String var2, String var3) {
      this.rawMetadata = var1;
      this.title = var2;
      this.url = var3;
   }

   public int describeContents() {
      return 0;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         var1 = var1;
         return Arrays.equals(this.rawMetadata, var1.rawMetadata);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return Arrays.hashCode(this.rawMetadata);
   }

   @Override
   public void populateMediaMetadata(MediaMetadata.Builder var1) {
      String var2 = this.title;
      if (var2 != null) {
         var1.setTitle(var2);
      }
   }

   @Override
   public String toString() {
      return String.format("ICY: title=\"%s\", url=\"%s\", rawMetadata.length=\"%s\"", this.title, this.url, this.rawMetadata.length);
   }

   public void writeToParcel(Parcel var1, int var2) {
      var1.writeByteArray(this.rawMetadata);
      var1.writeString(this.title);
      var1.writeString(this.url);
   }
}
