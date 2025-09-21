package com.luck.picture.lib.style;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;

public class AlbumWindowStyle implements Parcelable {
   public static final Creator<AlbumWindowStyle> CREATOR = new Creator<AlbumWindowStyle>() {
      public AlbumWindowStyle createFromParcel(Parcel var1) {
         return new AlbumWindowStyle(var1);
      }

      public AlbumWindowStyle[] newArray(int var1) {
         return new AlbumWindowStyle[var1];
      }
   };
   private int albumAdapterItemBackground;
   private int albumAdapterItemSelectStyle;
   private int albumAdapterItemTitleColor;
   private int albumAdapterItemTitleSize;

   public AlbumWindowStyle() {
   }

   protected AlbumWindowStyle(Parcel var1) {
      this.albumAdapterItemBackground = var1.readInt();
      this.albumAdapterItemSelectStyle = var1.readInt();
      this.albumAdapterItemTitleSize = var1.readInt();
      this.albumAdapterItemTitleColor = var1.readInt();
   }

   public int describeContents() {
      return 0;
   }

   public int getAlbumAdapterItemBackground() {
      return this.albumAdapterItemBackground;
   }

   public int getAlbumAdapterItemSelectStyle() {
      return this.albumAdapterItemSelectStyle;
   }

   public int getAlbumAdapterItemTitleColor() {
      return this.albumAdapterItemTitleColor;
   }

   public int getAlbumAdapterItemTitleSize() {
      return this.albumAdapterItemTitleSize;
   }

   public void setAlbumAdapterItemBackground(int var1) {
      this.albumAdapterItemBackground = var1;
   }

   public void setAlbumAdapterItemSelectStyle(int var1) {
      this.albumAdapterItemSelectStyle = var1;
   }

   public void setAlbumAdapterItemTitleColor(int var1) {
      this.albumAdapterItemTitleColor = var1;
   }

   public void setAlbumAdapterItemTitleSize(int var1) {
      this.albumAdapterItemTitleSize = var1;
   }

   public void writeToParcel(Parcel var1, int var2) {
      var1.writeInt(this.albumAdapterItemBackground);
      var1.writeInt(this.albumAdapterItemSelectStyle);
      var1.writeInt(this.albumAdapterItemTitleSize);
      var1.writeInt(this.albumAdapterItemTitleColor);
   }
}
