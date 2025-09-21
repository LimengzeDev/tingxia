package com.luck.picture.lib.style;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;

public class SelectMainStyle implements Parcelable {
   public static final Creator<SelectMainStyle> CREATOR = new Creator<SelectMainStyle>() {
      public SelectMainStyle createFromParcel(Parcel var1) {
         return new SelectMainStyle(var1);
      }

      public SelectMainStyle[] newArray(int var1) {
         return new SelectMainStyle[var1];
      }
   };
   private int adapterCameraBackgroundColor;
   private int adapterCameraDrawableTop;
   private String adapterCameraText;
   private int adapterCameraTextColor;
   private int adapterCameraTextSize;
   private int adapterDurationBackgroundResources;
   private int adapterDurationDrawableLeft;
   private int[] adapterDurationGravity;
   private int adapterDurationTextColor;
   private int adapterDurationTextSize;
   private int[] adapterImageEditorGravity;
   private int adapterImageEditorResources;
   private int adapterItemSpacingSize;
   private int adapterPreviewGalleryBackgroundResource;
   private int adapterPreviewGalleryFrameResource;
   private int adapterPreviewGalleryItemSize;
   private int adapterSelectClickArea;
   private int[] adapterSelectStyleGravity;
   private int adapterSelectTextColor;
   private int adapterSelectTextSize;
   private int adapterTagBackgroundResources;
   private int[] adapterTagGravity;
   private int adapterTagTextColor;
   private int adapterTagTextSize;
   private boolean isAdapterItemIncludeEdge;
   private boolean isCompleteSelectRelativeTop;
   private boolean isDarkStatusBarBlack;
   private boolean isPreviewDisplaySelectGallery;
   private boolean isPreviewSelectNumberStyle;
   private boolean isPreviewSelectRelativeBottom;
   private boolean isSelectNumberStyle;
   private int mainListBackgroundColor;
   private int navigationBarColor;
   private int previewBackgroundColor;
   private int previewSelectBackground;
   private int previewSelectMarginRight;
   private String previewSelectText;
   private int previewSelectTextColor;
   private int previewSelectTextSize;
   private int selectBackground;
   private int selectBackgroundResources;
   private int selectNormalBackgroundResources;
   private String selectNormalText;
   private int selectNormalTextColor;
   private int selectNormalTextSize;
   private String selectText;
   private int selectTextColor;
   private int selectTextSize;
   private int statusBarColor;

   public SelectMainStyle() {
      this.isDarkStatusBarBlack = false;
   }

   protected SelectMainStyle(Parcel var1) {
      boolean var3 = false;
      this.isDarkStatusBarBlack = false;
      this.statusBarColor = var1.readInt();
      this.navigationBarColor = var1.readInt();
      boolean var2;
      if (var1.readByte() != 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      this.isDarkStatusBarBlack = var2;
      if (var1.readByte() != 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      this.isCompleteSelectRelativeTop = var2;
      if (var1.readByte() != 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      this.isPreviewSelectRelativeBottom = var2;
      if (var1.readByte() != 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      this.isPreviewDisplaySelectGallery = var2;
      this.previewSelectMarginRight = var1.readInt();
      this.previewBackgroundColor = var1.readInt();
      this.previewSelectText = var1.readString();
      this.previewSelectTextSize = var1.readInt();
      this.previewSelectTextColor = var1.readInt();
      this.selectBackground = var1.readInt();
      this.previewSelectBackground = var1.readInt();
      if (var1.readByte() != 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      this.isSelectNumberStyle = var2;
      if (var1.readByte() != 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      this.isPreviewSelectNumberStyle = var2;
      this.mainListBackgroundColor = var1.readInt();
      this.selectNormalText = var1.readString();
      this.selectNormalTextSize = var1.readInt();
      this.selectNormalTextColor = var1.readInt();
      this.selectNormalBackgroundResources = var1.readInt();
      this.selectText = var1.readString();
      this.selectTextSize = var1.readInt();
      this.selectTextColor = var1.readInt();
      this.selectBackgroundResources = var1.readInt();
      this.adapterItemSpacingSize = var1.readInt();
      var2 = var3;
      if (var1.readByte() != 0) {
         var2 = true;
      }

      this.isAdapterItemIncludeEdge = var2;
      this.adapterSelectTextSize = var1.readInt();
      this.adapterSelectClickArea = var1.readInt();
      this.adapterSelectTextColor = var1.readInt();
      this.adapterSelectStyleGravity = var1.createIntArray();
      this.adapterDurationDrawableLeft = var1.readInt();
      this.adapterDurationTextSize = var1.readInt();
      this.adapterDurationTextColor = var1.readInt();
      this.adapterDurationGravity = var1.createIntArray();
      this.adapterDurationBackgroundResources = var1.readInt();
      this.adapterCameraBackgroundColor = var1.readInt();
      this.adapterCameraDrawableTop = var1.readInt();
      this.adapterCameraText = var1.readString();
      this.adapterCameraTextColor = var1.readInt();
      this.adapterCameraTextSize = var1.readInt();
      this.adapterTagBackgroundResources = var1.readInt();
      this.adapterTagTextSize = var1.readInt();
      this.adapterTagTextColor = var1.readInt();
      this.adapterTagGravity = var1.createIntArray();
      this.adapterImageEditorResources = var1.readInt();
      this.adapterImageEditorGravity = var1.createIntArray();
      this.adapterPreviewGalleryFrameResource = var1.readInt();
      this.adapterPreviewGalleryBackgroundResource = var1.readInt();
      this.adapterPreviewGalleryItemSize = var1.readInt();
   }

   public int describeContents() {
      return 0;
   }

   public int getAdapterCameraBackgroundColor() {
      return this.adapterCameraBackgroundColor;
   }

   public int getAdapterCameraDrawableTop() {
      return this.adapterCameraDrawableTop;
   }

   public String getAdapterCameraText() {
      return this.adapterCameraText;
   }

   public int getAdapterCameraTextColor() {
      return this.adapterCameraTextColor;
   }

   public int getAdapterCameraTextSize() {
      return this.adapterCameraTextSize;
   }

   public int getAdapterDurationBackgroundResources() {
      return this.adapterDurationBackgroundResources;
   }

   public int getAdapterDurationDrawableLeft() {
      return this.adapterDurationDrawableLeft;
   }

   public int[] getAdapterDurationGravity() {
      return this.adapterDurationGravity;
   }

   public int getAdapterDurationTextColor() {
      return this.adapterDurationTextColor;
   }

   public int getAdapterDurationTextSize() {
      return this.adapterDurationTextSize;
   }

   public int[] getAdapterImageEditorGravity() {
      return this.adapterImageEditorGravity;
   }

   public int getAdapterImageEditorResources() {
      return this.adapterImageEditorResources;
   }

   public int getAdapterItemSpacingSize() {
      return this.adapterItemSpacingSize;
   }

   public int getAdapterPreviewGalleryBackgroundResource() {
      return this.adapterPreviewGalleryBackgroundResource;
   }

   public int getAdapterPreviewGalleryFrameResource() {
      return this.adapterPreviewGalleryFrameResource;
   }

   public int getAdapterPreviewGalleryItemSize() {
      return this.adapterPreviewGalleryItemSize;
   }

   public int getAdapterSelectClickArea() {
      return this.adapterSelectClickArea;
   }

   public int[] getAdapterSelectStyleGravity() {
      return this.adapterSelectStyleGravity;
   }

   public int getAdapterSelectTextColor() {
      return this.adapterSelectTextColor;
   }

   public int getAdapterSelectTextSize() {
      return this.adapterSelectTextSize;
   }

   public int getAdapterTagBackgroundResources() {
      return this.adapterTagBackgroundResources;
   }

   public int[] getAdapterTagGravity() {
      return this.adapterTagGravity;
   }

   public int getAdapterTagTextColor() {
      return this.adapterTagTextColor;
   }

   public int getAdapterTagTextSize() {
      return this.adapterTagTextSize;
   }

   public int getMainListBackgroundColor() {
      return this.mainListBackgroundColor;
   }

   public int getNavigationBarColor() {
      return this.navigationBarColor;
   }

   public int getPreviewBackgroundColor() {
      return this.previewBackgroundColor;
   }

   public int getPreviewSelectBackground() {
      return this.previewSelectBackground;
   }

   public int getPreviewSelectMarginRight() {
      return this.previewSelectMarginRight;
   }

   public String getPreviewSelectText() {
      return this.previewSelectText;
   }

   public int getPreviewSelectTextColor() {
      return this.previewSelectTextColor;
   }

   public int getPreviewSelectTextSize() {
      return this.previewSelectTextSize;
   }

   public int getSelectBackground() {
      return this.selectBackground;
   }

   public int getSelectBackgroundResources() {
      return this.selectBackgroundResources;
   }

   public int getSelectNormalBackgroundResources() {
      return this.selectNormalBackgroundResources;
   }

   public String getSelectNormalText() {
      return this.selectNormalText;
   }

   public int getSelectNormalTextColor() {
      return this.selectNormalTextColor;
   }

   public int getSelectNormalTextSize() {
      return this.selectNormalTextSize;
   }

   public String getSelectText() {
      return this.selectText;
   }

   public int getSelectTextColor() {
      return this.selectTextColor;
   }

   public int getSelectTextSize() {
      return this.selectTextSize;
   }

   public int getStatusBarColor() {
      return this.statusBarColor;
   }

   public boolean isAdapterItemIncludeEdge() {
      return this.isAdapterItemIncludeEdge;
   }

   public boolean isCompleteSelectRelativeTop() {
      return this.isCompleteSelectRelativeTop;
   }

   public boolean isDarkStatusBarBlack() {
      return this.isDarkStatusBarBlack;
   }

   public boolean isPreviewDisplaySelectGallery() {
      return this.isPreviewDisplaySelectGallery;
   }

   public boolean isPreviewSelectNumberStyle() {
      return this.isPreviewSelectNumberStyle;
   }

   public boolean isPreviewSelectRelativeBottom() {
      return this.isPreviewSelectRelativeBottom;
   }

   public boolean isSelectNumberStyle() {
      return this.isSelectNumberStyle;
   }

   public void setAdapterCameraBackgroundColor(int var1) {
      this.adapterCameraBackgroundColor = var1;
   }

   public void setAdapterCameraDrawableTop(int var1) {
      this.adapterCameraDrawableTop = var1;
   }

   public void setAdapterCameraText(String var1) {
      this.adapterCameraText = var1;
   }

   public void setAdapterCameraTextColor(int var1) {
      this.adapterCameraTextColor = var1;
   }

   public void setAdapterCameraTextSize(int var1) {
      this.adapterCameraTextSize = var1;
   }

   public void setAdapterDurationBackgroundResources(int var1) {
      this.adapterDurationBackgroundResources = var1;
   }

   public void setAdapterDurationDrawableLeft(int var1) {
      this.adapterDurationDrawableLeft = var1;
   }

   public void setAdapterDurationGravity(int[] var1) {
      this.adapterDurationGravity = var1;
   }

   public void setAdapterDurationTextColor(int var1) {
      this.adapterDurationTextColor = var1;
   }

   public void setAdapterDurationTextSize(int var1) {
      this.adapterDurationTextSize = var1;
   }

   public void setAdapterImageEditorGravity(int[] var1) {
      this.adapterImageEditorGravity = var1;
   }

   public void setAdapterImageEditorResources(int var1) {
      this.adapterImageEditorResources = var1;
   }

   public void setAdapterItemIncludeEdge(boolean var1) {
      this.isAdapterItemIncludeEdge = var1;
   }

   public void setAdapterItemSpacingSize(int var1) {
      this.adapterItemSpacingSize = var1;
   }

   public void setAdapterPreviewGalleryBackgroundResource(int var1) {
      this.adapterPreviewGalleryBackgroundResource = var1;
   }

   public void setAdapterPreviewGalleryFrameResource(int var1) {
      this.adapterPreviewGalleryFrameResource = var1;
   }

   public void setAdapterPreviewGalleryItemSize(int var1) {
      this.adapterPreviewGalleryItemSize = var1;
   }

   public void setAdapterSelectClickArea(int var1) {
      this.adapterSelectClickArea = var1;
   }

   public void setAdapterSelectStyleGravity(int[] var1) {
      this.adapterSelectStyleGravity = var1;
   }

   public void setAdapterSelectTextColor(int var1) {
      this.adapterSelectTextColor = var1;
   }

   public void setAdapterSelectTextSize(int var1) {
      this.adapterSelectTextSize = var1;
   }

   public void setAdapterTagBackgroundResources(int var1) {
      this.adapterTagBackgroundResources = var1;
   }

   public void setAdapterTagGravity(int[] var1) {
      this.adapterTagGravity = var1;
   }

   public void setAdapterTagTextColor(int var1) {
      this.adapterTagTextColor = var1;
   }

   public void setAdapterTagTextSize(int var1) {
      this.adapterTagTextSize = var1;
   }

   public void setCompleteSelectRelativeTop(boolean var1) {
      this.isCompleteSelectRelativeTop = var1;
   }

   public void setDarkStatusBarBlack(boolean var1) {
      this.isDarkStatusBarBlack = var1;
   }

   public void setMainListBackgroundColor(int var1) {
      this.mainListBackgroundColor = var1;
   }

   public void setNavigationBarColor(int var1) {
      this.navigationBarColor = var1;
   }

   public void setPreviewBackgroundColor(int var1) {
      this.previewBackgroundColor = var1;
   }

   public void setPreviewDisplaySelectGallery(boolean var1) {
      this.isPreviewDisplaySelectGallery = var1;
   }

   public void setPreviewSelectBackground(int var1) {
      this.previewSelectBackground = var1;
   }

   public void setPreviewSelectMarginRight(int var1) {
      this.previewSelectMarginRight = var1;
   }

   public void setPreviewSelectNumberStyle(boolean var1) {
      this.isPreviewSelectNumberStyle = var1;
   }

   public void setPreviewSelectRelativeBottom(boolean var1) {
      this.isPreviewSelectRelativeBottom = var1;
   }

   public void setPreviewSelectText(String var1) {
      this.previewSelectText = var1;
   }

   public void setPreviewSelectTextColor(int var1) {
      this.previewSelectTextColor = var1;
   }

   public void setPreviewSelectTextSize(int var1) {
      this.previewSelectTextSize = var1;
   }

   public void setSelectBackground(int var1) {
      this.selectBackground = var1;
   }

   public void setSelectBackgroundResources(int var1) {
      this.selectBackgroundResources = var1;
   }

   public void setSelectNormalBackgroundResources(int var1) {
      this.selectNormalBackgroundResources = var1;
   }

   public void setSelectNormalText(String var1) {
      this.selectNormalText = var1;
   }

   public void setSelectNormalTextColor(int var1) {
      this.selectNormalTextColor = var1;
   }

   public void setSelectNormalTextSize(int var1) {
      this.selectNormalTextSize = var1;
   }

   public void setSelectNumberStyle(boolean var1) {
      this.isSelectNumberStyle = var1;
   }

   public void setSelectText(String var1) {
      this.selectText = var1;
   }

   public void setSelectTextColor(int var1) {
      this.selectTextColor = var1;
   }

   public void setSelectTextSize(int var1) {
      this.selectTextSize = var1;
   }

   public void setStatusBarColor(int var1) {
      this.statusBarColor = var1;
   }

   public void writeToParcel(Parcel var1, int var2) {
      var1.writeInt(this.statusBarColor);
      var1.writeInt(this.navigationBarColor);
      var1.writeByte((byte)this.isDarkStatusBarBlack);
      var1.writeByte((byte)this.isCompleteSelectRelativeTop);
      var1.writeByte((byte)this.isPreviewSelectRelativeBottom);
      var1.writeByte((byte)this.isPreviewDisplaySelectGallery);
      var1.writeInt(this.previewSelectMarginRight);
      var1.writeInt(this.previewBackgroundColor);
      var1.writeString(this.previewSelectText);
      var1.writeInt(this.previewSelectTextSize);
      var1.writeInt(this.previewSelectTextColor);
      var1.writeInt(this.selectBackground);
      var1.writeInt(this.previewSelectBackground);
      var1.writeByte((byte)this.isSelectNumberStyle);
      var1.writeByte((byte)this.isPreviewSelectNumberStyle);
      var1.writeInt(this.mainListBackgroundColor);
      var1.writeString(this.selectNormalText);
      var1.writeInt(this.selectNormalTextSize);
      var1.writeInt(this.selectNormalTextColor);
      var1.writeInt(this.selectNormalBackgroundResources);
      var1.writeString(this.selectText);
      var1.writeInt(this.selectTextSize);
      var1.writeInt(this.selectTextColor);
      var1.writeInt(this.selectBackgroundResources);
      var1.writeInt(this.adapterItemSpacingSize);
      var1.writeByte((byte)this.isAdapterItemIncludeEdge);
      var1.writeInt(this.adapterSelectTextSize);
      var1.writeInt(this.adapterSelectClickArea);
      var1.writeInt(this.adapterSelectTextColor);
      var1.writeIntArray(this.adapterSelectStyleGravity);
      var1.writeInt(this.adapterDurationDrawableLeft);
      var1.writeInt(this.adapterDurationTextSize);
      var1.writeInt(this.adapterDurationTextColor);
      var1.writeIntArray(this.adapterDurationGravity);
      var1.writeInt(this.adapterDurationBackgroundResources);
      var1.writeInt(this.adapterCameraBackgroundColor);
      var1.writeInt(this.adapterCameraDrawableTop);
      var1.writeString(this.adapterCameraText);
      var1.writeInt(this.adapterCameraTextColor);
      var1.writeInt(this.adapterCameraTextSize);
      var1.writeInt(this.adapterTagBackgroundResources);
      var1.writeInt(this.adapterTagTextSize);
      var1.writeInt(this.adapterTagTextColor);
      var1.writeIntArray(this.adapterTagGravity);
      var1.writeInt(this.adapterImageEditorResources);
      var1.writeIntArray(this.adapterImageEditorGravity);
      var1.writeInt(this.adapterPreviewGalleryFrameResource);
      var1.writeInt(this.adapterPreviewGalleryBackgroundResource);
      var1.writeInt(this.adapterPreviewGalleryItemSize);
   }
}
