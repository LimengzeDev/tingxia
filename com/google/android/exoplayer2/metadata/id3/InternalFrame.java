package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.exoplayer2.util.Util;

public final class InternalFrame extends Id3Frame {
   public static final Creator<InternalFrame> CREATOR = new Creator<InternalFrame>() {
      public InternalFrame createFromParcel(Parcel var1) {
         return new InternalFrame(var1);
      }

      public InternalFrame[] newArray(int var1) {
         return new InternalFrame[var1];
      }
   };
   public static final String ID = "----";
   public final String description;
   public final String domain;
   public final String text;

   InternalFrame(Parcel var1) {
      super("----");
      this.domain = (String)Util.castNonNull(var1.readString());
      this.description = (String)Util.castNonNull(var1.readString());
      this.text = (String)Util.castNonNull(var1.readString());
   }

   public InternalFrame(String var1, String var2, String var3) {
      super("----");
      this.domain = var1;
      this.description = var2;
      this.text = var3;
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         var1 = var1;
         if (!Util.areEqual(this.description, var1.description) || !Util.areEqual(this.domain, var1.domain) || !Util.areEqual(this.text, var1.text)) {
            var2 = false;
         }

         return var2;
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      String var4 = this.domain;
      int var3 = 0;
      int var1;
      if (var4 != null) {
         var1 = var4.hashCode();
      } else {
         var1 = 0;
      }

      var4 = this.description;
      int var2;
      if (var4 != null) {
         var2 = var4.hashCode();
      } else {
         var2 = 0;
      }

      var4 = this.text;
      if (var4 != null) {
         var3 = var4.hashCode();
      }

      return ((527 + var1) * 31 + var2) * 31 + var3;
   }

   @Override
   public String toString() {
      String var1 = this.id;
      String var4 = this.domain;
      String var3 = this.description;
      StringBuilder var2 = new StringBuilder(String.valueOf(var1).length() + 23 + String.valueOf(var4).length() + String.valueOf(var3).length());
      var2.append(var1);
      var2.append(": domain=");
      var2.append(var4);
      var2.append(", description=");
      var2.append(var3);
      return var2.toString();
   }

   public void writeToParcel(Parcel var1, int var2) {
      var1.writeString(this.id);
      var1.writeString(this.domain);
      var1.writeString(this.text);
   }
}
