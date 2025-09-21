package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.exoplayer2.util.Util;

public final class UrlLinkFrame extends Id3Frame {
   public static final Creator<UrlLinkFrame> CREATOR = new Creator<UrlLinkFrame>() {
      public UrlLinkFrame createFromParcel(Parcel var1) {
         return new UrlLinkFrame(var1);
      }

      public UrlLinkFrame[] newArray(int var1) {
         return new UrlLinkFrame[var1];
      }
   };
   public final String description;
   public final String url;

   UrlLinkFrame(Parcel var1) {
      super((String)Util.castNonNull(var1.readString()));
      this.description = var1.readString();
      this.url = (String)Util.castNonNull(var1.readString());
   }

   public UrlLinkFrame(String var1, String var2, String var3) {
      super(var1);
      this.description = var2;
      this.url = var3;
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         var1 = var1;
         if (!this.id.equals(var1.id) || !Util.areEqual(this.description, var1.description) || !Util.areEqual(this.url, var1.url)) {
            var2 = false;
         }

         return var2;
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      int var3 = this.id.hashCode();
      String var4 = this.description;
      int var2 = 0;
      int var1;
      if (var4 != null) {
         var1 = var4.hashCode();
      } else {
         var1 = 0;
      }

      var4 = this.url;
      if (var4 != null) {
         var2 = var4.hashCode();
      }

      return ((527 + var3) * 31 + var1) * 31 + var2;
   }

   @Override
   public String toString() {
      String var1 = this.id;
      String var3 = this.url;
      StringBuilder var2 = new StringBuilder(String.valueOf(var1).length() + 6 + String.valueOf(var3).length());
      var2.append(var1);
      var2.append(": url=");
      var2.append(var3);
      return var2.toString();
   }

   public void writeToParcel(Parcel var1, int var2) {
      var1.writeString(this.id);
      var1.writeString(this.description);
      var1.writeString(this.url);
   }
}
