package com.luck.picture.lib.magical;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;

public class ViewParams implements Parcelable {
   public static final Creator<ViewParams> CREATOR = new Creator<ViewParams>() {
      public ViewParams createFromParcel(Parcel var1) {
         return new ViewParams(var1);
      }

      public ViewParams[] newArray(int var1) {
         return new ViewParams[var1];
      }
   };
   public int height;
   public int left;
   public int top;
   public int width;

   public ViewParams() {
   }

   protected ViewParams(Parcel var1) {
      this.left = var1.readInt();
      this.top = var1.readInt();
      this.width = var1.readInt();
      this.height = var1.readInt();
   }

   public int describeContents() {
      return 0;
   }

   public int getHeight() {
      return this.height;
   }

   public int getLeft() {
      return this.left;
   }

   public int getTop() {
      return this.top;
   }

   public int getWidth() {
      return this.width;
   }

   public void setHeight(int var1) {
      this.height = var1;
   }

   public void setLeft(int var1) {
      this.left = var1;
   }

   public void setTop(int var1) {
      this.top = var1;
   }

   public void setWidth(int var1) {
      this.width = var1;
   }

   public void writeToParcel(Parcel var1, int var2) {
      var1.writeInt(this.left);
      var1.writeInt(this.top);
      var1.writeInt(this.width);
      var1.writeInt(this.height);
   }
}
