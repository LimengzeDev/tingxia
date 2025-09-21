package com.luck.picture.lib.style;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;

public class BottomNavBarStyle implements Parcelable {
   public static final Creator<BottomNavBarStyle> CREATOR = new Creator<BottomNavBarStyle>() {
      public BottomNavBarStyle createFromParcel(Parcel var1) {
         return new BottomNavBarStyle(var1);
      }

      public BottomNavBarStyle[] newArray(int var1) {
         return new BottomNavBarStyle[var1];
      }
   };
   private String bottomEditorText;
   private int bottomEditorTextColor;
   private int bottomEditorTextSize;
   private int bottomNarBarBackgroundColor;
   private int bottomNarBarHeight;
   private int bottomOriginalDrawableLeft;
   private String bottomOriginalText;
   private int bottomOriginalTextColor;
   private int bottomOriginalTextSize;
   private int bottomPreviewNarBarBackgroundColor;
   private String bottomPreviewNormalText;
   private int bottomPreviewNormalTextColor;
   private int bottomPreviewNormalTextSize;
   private String bottomPreviewSelectText;
   private int bottomPreviewSelectTextColor;
   private int bottomSelectNumResources;
   private int bottomSelectNumTextColor;
   private int bottomSelectNumTextSize;
   private boolean isCompleteCountTips;

   public BottomNavBarStyle() {
      this.isCompleteCountTips = true;
   }

   protected BottomNavBarStyle(Parcel var1) {
      boolean var2 = true;
      this.isCompleteCountTips = true;
      this.bottomNarBarBackgroundColor = var1.readInt();
      this.bottomPreviewNarBarBackgroundColor = var1.readInt();
      this.bottomNarBarHeight = var1.readInt();
      this.bottomPreviewNormalText = var1.readString();
      this.bottomPreviewNormalTextSize = var1.readInt();
      this.bottomPreviewNormalTextColor = var1.readInt();
      this.bottomPreviewSelectText = var1.readString();
      this.bottomPreviewSelectTextColor = var1.readInt();
      this.bottomEditorText = var1.readString();
      this.bottomEditorTextSize = var1.readInt();
      this.bottomEditorTextColor = var1.readInt();
      this.bottomOriginalDrawableLeft = var1.readInt();
      this.bottomOriginalText = var1.readString();
      this.bottomOriginalTextSize = var1.readInt();
      this.bottomOriginalTextColor = var1.readInt();
      this.bottomSelectNumResources = var1.readInt();
      this.bottomSelectNumTextSize = var1.readInt();
      this.bottomSelectNumTextColor = var1.readInt();
      if (var1.readByte() == 0) {
         var2 = false;
      }

      this.isCompleteCountTips = var2;
   }

   public int describeContents() {
      return 0;
   }

   public String getBottomEditorText() {
      return this.bottomEditorText;
   }

   public int getBottomEditorTextColor() {
      return this.bottomEditorTextColor;
   }

   public int getBottomEditorTextSize() {
      return this.bottomEditorTextSize;
   }

   public int getBottomNarBarBackgroundColor() {
      return this.bottomNarBarBackgroundColor;
   }

   public int getBottomNarBarHeight() {
      return this.bottomNarBarHeight;
   }

   public int getBottomOriginalDrawableLeft() {
      return this.bottomOriginalDrawableLeft;
   }

   public String getBottomOriginalText() {
      return this.bottomOriginalText;
   }

   public int getBottomOriginalTextColor() {
      return this.bottomOriginalTextColor;
   }

   public int getBottomOriginalTextSize() {
      return this.bottomOriginalTextSize;
   }

   public int getBottomPreviewNarBarBackgroundColor() {
      return this.bottomPreviewNarBarBackgroundColor;
   }

   public String getBottomPreviewNormalText() {
      return this.bottomPreviewNormalText;
   }

   public int getBottomPreviewNormalTextColor() {
      return this.bottomPreviewNormalTextColor;
   }

   public int getBottomPreviewNormalTextSize() {
      return this.bottomPreviewNormalTextSize;
   }

   public String getBottomPreviewSelectText() {
      return this.bottomPreviewSelectText;
   }

   public int getBottomPreviewSelectTextColor() {
      return this.bottomPreviewSelectTextColor;
   }

   public int getBottomSelectNumResources() {
      return this.bottomSelectNumResources;
   }

   public int getBottomSelectNumTextColor() {
      return this.bottomSelectNumTextColor;
   }

   public int getBottomSelectNumTextSize() {
      return this.bottomSelectNumTextSize;
   }

   public boolean isCompleteCountTips() {
      return this.isCompleteCountTips;
   }

   public void setBottomEditorText(String var1) {
      this.bottomEditorText = var1;
   }

   public void setBottomEditorTextColor(int var1) {
      this.bottomEditorTextColor = var1;
   }

   public void setBottomEditorTextSize(int var1) {
      this.bottomEditorTextSize = var1;
   }

   public void setBottomNarBarBackgroundColor(int var1) {
      this.bottomNarBarBackgroundColor = var1;
   }

   public void setBottomNarBarHeight(int var1) {
      this.bottomNarBarHeight = var1;
   }

   public void setBottomOriginalDrawableLeft(int var1) {
      this.bottomOriginalDrawableLeft = var1;
   }

   public void setBottomOriginalText(String var1) {
      this.bottomOriginalText = var1;
   }

   public void setBottomOriginalTextColor(int var1) {
      this.bottomOriginalTextColor = var1;
   }

   public void setBottomOriginalTextSize(int var1) {
      this.bottomOriginalTextSize = var1;
   }

   public void setBottomPreviewNarBarBackgroundColor(int var1) {
      this.bottomPreviewNarBarBackgroundColor = var1;
   }

   public void setBottomPreviewNormalText(String var1) {
      this.bottomPreviewNormalText = var1;
   }

   public void setBottomPreviewNormalTextColor(int var1) {
      this.bottomPreviewNormalTextColor = var1;
   }

   public void setBottomPreviewNormalTextSize(int var1) {
      this.bottomPreviewNormalTextSize = var1;
   }

   public void setBottomPreviewSelectText(String var1) {
      this.bottomPreviewSelectText = var1;
   }

   public void setBottomPreviewSelectTextColor(int var1) {
      this.bottomPreviewSelectTextColor = var1;
   }

   public void setBottomSelectNumResources(int var1) {
      this.bottomSelectNumResources = var1;
   }

   public void setBottomSelectNumTextColor(int var1) {
      this.bottomSelectNumTextColor = var1;
   }

   public void setBottomSelectNumTextSize(int var1) {
      this.bottomSelectNumTextSize = var1;
   }

   public void setCompleteCountTips(boolean var1) {
      this.isCompleteCountTips = var1;
   }

   public void writeToParcel(Parcel var1, int var2) {
      var1.writeInt(this.bottomNarBarBackgroundColor);
      var1.writeInt(this.bottomPreviewNarBarBackgroundColor);
      var1.writeInt(this.bottomNarBarHeight);
      var1.writeString(this.bottomPreviewNormalText);
      var1.writeInt(this.bottomPreviewNormalTextSize);
      var1.writeInt(this.bottomPreviewNormalTextColor);
      var1.writeString(this.bottomPreviewSelectText);
      var1.writeInt(this.bottomPreviewSelectTextColor);
      var1.writeString(this.bottomEditorText);
      var1.writeInt(this.bottomEditorTextSize);
      var1.writeInt(this.bottomEditorTextColor);
      var1.writeInt(this.bottomOriginalDrawableLeft);
      var1.writeString(this.bottomOriginalText);
      var1.writeInt(this.bottomOriginalTextSize);
      var1.writeInt(this.bottomOriginalTextColor);
      var1.writeInt(this.bottomSelectNumResources);
      var1.writeInt(this.bottomSelectNumTextSize);
      var1.writeInt(this.bottomSelectNumTextColor);
      var1.writeByte((byte)this.isCompleteCountTips);
   }
}
