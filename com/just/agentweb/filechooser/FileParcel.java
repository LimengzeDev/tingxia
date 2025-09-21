package com.just.agentweb.filechooser;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;

public class FileParcel implements Parcelable {
   public static final Creator<FileParcel> CREATOR = new Creator<FileParcel>() {
      public FileParcel createFromParcel(Parcel var1) {
         return new FileParcel(var1);
      }

      public FileParcel[] newArray(int var1) {
         return new FileParcel[var1];
      }
   };
   private String mContentPath;
   private String mFileBase64;
   private int mId;

   public FileParcel(int var1, String var2, String var3) {
      this.mId = var1;
      this.mContentPath = var2;
      this.mFileBase64 = var3;
   }

   protected FileParcel(Parcel var1) {
      this.mId = var1.readInt();
      this.mContentPath = var1.readString();
      this.mFileBase64 = var1.readString();
   }

   public int describeContents() {
      return 0;
   }

   public String getContentPath() {
      return this.mContentPath;
   }

   public String getFileBase64() {
      return this.mFileBase64;
   }

   public int getId() {
      return this.mId;
   }

   public void setContentPath(String var1) {
      this.mContentPath = var1;
   }

   public void setFileBase64(String var1) {
      this.mFileBase64 = var1;
   }

   public void setId(int var1) {
      this.mId = var1;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("FileParcel{mId=");
      var1.append(this.mId);
      var1.append(", mContentPath='");
      var1.append(this.mContentPath);
      var1.append('\'');
      var1.append(", mFileBase64='");
      var1.append(this.mFileBase64);
      var1.append('\'');
      var1.append('}');
      return var1.toString();
   }

   public void writeToParcel(Parcel var1, int var2) {
      var1.writeInt(this.mId);
      var1.writeString(this.mContentPath);
      var1.writeString(this.mFileBase64);
   }
}
