package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.exoplayer2.util.Util;

public final class CommentFrame extends Id3Frame {
   public static final Creator<CommentFrame> CREATOR = new Creator<CommentFrame>() {
      public CommentFrame createFromParcel(Parcel var1) {
         return new CommentFrame(var1);
      }

      public CommentFrame[] newArray(int var1) {
         return new CommentFrame[var1];
      }
   };
   public static final String ID = "COMM";
   public final String description;
   public final String language;
   public final String text;

   CommentFrame(Parcel var1) {
      super("COMM");
      this.language = (String)Util.castNonNull(var1.readString());
      this.description = (String)Util.castNonNull(var1.readString());
      this.text = (String)Util.castNonNull(var1.readString());
   }

   public CommentFrame(String var1, String var2, String var3) {
      super("COMM");
      this.language = var1;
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
         if (!Util.areEqual(this.description, var1.description) || !Util.areEqual(this.language, var1.language) || !Util.areEqual(this.text, var1.text)) {
            var2 = false;
         }

         return var2;
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      String var4 = this.language;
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
      String var2 = this.id;
      String var3 = this.language;
      String var4 = this.description;
      StringBuilder var1 = new StringBuilder(String.valueOf(var2).length() + 25 + String.valueOf(var3).length() + String.valueOf(var4).length());
      var1.append(var2);
      var1.append(": language=");
      var1.append(var3);
      var1.append(", description=");
      var1.append(var4);
      return var1.toString();
   }

   public void writeToParcel(Parcel var1, int var2) {
      var1.writeString(this.id);
      var1.writeString(this.language);
      var1.writeString(this.text);
   }
}
