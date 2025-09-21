package com.luck.picture.lib.style;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;

public class TitleBarStyle implements Parcelable {
   public static final Creator<TitleBarStyle> CREATOR = new Creator<TitleBarStyle>() {
      public TitleBarStyle createFromParcel(Parcel var1) {
         return new TitleBarStyle(var1);
      }

      public TitleBarStyle[] newArray(int var1) {
         return new TitleBarStyle[var1];
      }
   };
   private boolean isAlbumTitleRelativeLeft;
   private boolean isDisplayTitleBarLine;
   private boolean isHideCancelButton;
   private boolean isHideTitleBar;
   private int previewDeleteBackgroundResource;
   private int previewTitleBackgroundColor;
   private int previewTitleLeftBackResource;
   private int titleAlbumBackgroundResource;
   private int titleBackgroundColor;
   private int titleBarHeight;
   private int titleBarLineColor;
   private int titleCancelBackgroundResource;
   private String titleCancelText;
   private int titleCancelTextColor;
   private int titleCancelTextSize;
   private String titleDefaultText;
   private int titleDrawableRightResource;
   private int titleLeftBackResource;
   private int titleTextColor;
   private int titleTextSize;

   public TitleBarStyle() {
   }

   protected TitleBarStyle(Parcel var1) {
      byte var2 = var1.readByte();
      boolean var4 = true;
      boolean var3;
      if (var2 != 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      this.isHideTitleBar = var3;
      this.titleLeftBackResource = var1.readInt();
      this.previewTitleLeftBackResource = var1.readInt();
      this.titleDefaultText = var1.readString();
      this.titleTextSize = var1.readInt();
      this.titleTextColor = var1.readInt();
      this.titleBackgroundColor = var1.readInt();
      this.previewTitleBackgroundColor = var1.readInt();
      this.titleBarHeight = var1.readInt();
      this.titleAlbumBackgroundResource = var1.readInt();
      if (var1.readByte() != 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      this.isAlbumTitleRelativeLeft = var3;
      this.titleDrawableRightResource = var1.readInt();
      this.titleCancelBackgroundResource = var1.readInt();
      if (var1.readByte() != 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      this.isHideCancelButton = var3;
      this.previewDeleteBackgroundResource = var1.readInt();
      this.titleCancelText = var1.readString();
      this.titleCancelTextSize = var1.readInt();
      this.titleCancelTextColor = var1.readInt();
      this.titleBarLineColor = var1.readInt();
      if (var1.readByte() != 0) {
         var3 = var4;
      } else {
         var3 = false;
      }

      this.isDisplayTitleBarLine = var3;
   }

   public int describeContents() {
      return 0;
   }

   public int getPreviewDeleteBackgroundResource() {
      return this.previewDeleteBackgroundResource;
   }

   public int getPreviewTitleBackgroundColor() {
      return this.previewTitleBackgroundColor;
   }

   public int getPreviewTitleLeftBackResource() {
      return this.previewTitleLeftBackResource;
   }

   public int getTitleAlbumBackgroundResource() {
      return this.titleAlbumBackgroundResource;
   }

   public int getTitleBackgroundColor() {
      return this.titleBackgroundColor;
   }

   public int getTitleBarHeight() {
      return this.titleBarHeight;
   }

   public int getTitleBarLineColor() {
      return this.titleBarLineColor;
   }

   public int getTitleCancelBackgroundResource() {
      return this.titleCancelBackgroundResource;
   }

   public String getTitleCancelText() {
      return this.titleCancelText;
   }

   public int getTitleCancelTextColor() {
      return this.titleCancelTextColor;
   }

   public int getTitleCancelTextSize() {
      return this.titleCancelTextSize;
   }

   public String getTitleDefaultText() {
      return this.titleDefaultText;
   }

   public int getTitleDrawableRightResource() {
      return this.titleDrawableRightResource;
   }

   public int getTitleLeftBackResource() {
      return this.titleLeftBackResource;
   }

   public int getTitleTextColor() {
      return this.titleTextColor;
   }

   public int getTitleTextSize() {
      return this.titleTextSize;
   }

   public boolean isAlbumTitleRelativeLeft() {
      return this.isAlbumTitleRelativeLeft;
   }

   public boolean isDisplayTitleBarLine() {
      return this.isDisplayTitleBarLine;
   }

   public boolean isHideCancelButton() {
      return this.isHideCancelButton;
   }

   public boolean isHideTitleBar() {
      return this.isHideTitleBar;
   }

   public void setAlbumTitleRelativeLeft(boolean var1) {
      this.isAlbumTitleRelativeLeft = var1;
   }

   public void setDisplayTitleBarLine(boolean var1) {
      this.isDisplayTitleBarLine = var1;
   }

   public void setHideCancelButton(boolean var1) {
      this.isHideCancelButton = var1;
   }

   public void setHideTitleBar(boolean var1) {
      this.isHideTitleBar = var1;
   }

   public void setPreviewDeleteBackgroundResource(int var1) {
      this.previewDeleteBackgroundResource = var1;
   }

   public void setPreviewTitleBackgroundColor(int var1) {
      this.previewTitleBackgroundColor = var1;
   }

   public void setPreviewTitleLeftBackResource(int var1) {
      this.previewTitleLeftBackResource = var1;
   }

   public void setTitleAlbumBackgroundResource(int var1) {
      this.titleAlbumBackgroundResource = var1;
   }

   public void setTitleBackgroundColor(int var1) {
      this.titleBackgroundColor = var1;
   }

   public void setTitleBarHeight(int var1) {
      this.titleBarHeight = var1;
   }

   public void setTitleBarLineColor(int var1) {
      this.titleBarLineColor = var1;
   }

   public void setTitleCancelBackgroundResource(int var1) {
      this.titleCancelBackgroundResource = var1;
   }

   public void setTitleCancelText(String var1) {
      this.titleCancelText = var1;
   }

   public void setTitleCancelTextColor(int var1) {
      this.titleCancelTextColor = var1;
   }

   public void setTitleCancelTextSize(int var1) {
      this.titleCancelTextSize = var1;
   }

   public void setTitleDefaultText(String var1) {
      this.titleDefaultText = var1;
   }

   public void setTitleDrawableRightResource(int var1) {
      this.titleDrawableRightResource = var1;
   }

   public void setTitleLeftBackResource(int var1) {
      this.titleLeftBackResource = var1;
   }

   public void setTitleTextColor(int var1) {
      this.titleTextColor = var1;
   }

   public void setTitleTextSize(int var1) {
      this.titleTextSize = var1;
   }

   public void writeToParcel(Parcel var1, int var2) {
      var1.writeByte((byte)this.isHideTitleBar);
      var1.writeInt(this.titleLeftBackResource);
      var1.writeInt(this.previewTitleLeftBackResource);
      var1.writeString(this.titleDefaultText);
      var1.writeInt(this.titleTextSize);
      var1.writeInt(this.titleTextColor);
      var1.writeInt(this.titleBackgroundColor);
      var1.writeInt(this.previewTitleBackgroundColor);
      var1.writeInt(this.titleBarHeight);
      var1.writeInt(this.titleAlbumBackgroundResource);
      var1.writeByte((byte)this.isAlbumTitleRelativeLeft);
      var1.writeInt(this.titleDrawableRightResource);
      var1.writeInt(this.titleCancelBackgroundResource);
      var1.writeByte((byte)this.isHideCancelButton);
      var1.writeInt(this.previewDeleteBackgroundResource);
      var1.writeString(this.titleCancelText);
      var1.writeInt(this.titleCancelTextSize);
      var1.writeInt(this.titleCancelTextColor);
      var1.writeInt(this.titleBarLineColor);
      var1.writeByte((byte)this.isDisplayTitleBarLine);
   }
}
