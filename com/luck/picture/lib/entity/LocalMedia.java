package com.luck.picture.lib.entity;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import android.text.TextUtils;

public class LocalMedia implements Parcelable {
   public static final Creator<LocalMedia> CREATOR = new Creator<LocalMedia>() {
      public LocalMedia createFromParcel(Parcel var1) {
         return new LocalMedia(var1);
      }

      public LocalMedia[] newArray(int var1) {
         return new LocalMedia[var1];
      }
   };
   private long bucketId = -1L;
   private int chooseModel;
   private LocalMedia compareLocalMedia;
   private String compressPath;
   private boolean compressed;
   private int cropImageHeight;
   private int cropImageWidth;
   private int cropOffsetX;
   private int cropOffsetY;
   private float cropResultAspectRatio;
   private String customData;
   private String cutPath;
   private long dateAddedTime;
   private long duration;
   private String fileName;
   private int height;
   private long id;
   private boolean isChecked;
   private boolean isCut;
   private boolean isEditorImage;
   private boolean isGalleryEnabledMask;
   private boolean isMaxSelectEnabledMask;
   private boolean isOriginal;
   private String mimeType;
   private int num;
   private String originalPath;
   private String parentFolderName;
   private String path;
   public int position;
   private String realPath;
   private String sandboxPath;
   private long size;
   private String videoThumbnailPath;
   private String watermarkPath;
   private int width;

   public LocalMedia() {
   }

   protected LocalMedia(Parcel var1) {
      this.id = var1.readLong();
      this.path = var1.readString();
      this.realPath = var1.readString();
      this.originalPath = var1.readString();
      this.compressPath = var1.readString();
      this.cutPath = var1.readString();
      this.watermarkPath = var1.readString();
      this.videoThumbnailPath = var1.readString();
      this.sandboxPath = var1.readString();
      this.duration = var1.readLong();
      byte var2 = var1.readByte();
      boolean var4 = true;
      boolean var3;
      if (var2 != 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      this.isChecked = var3;
      if (var1.readByte() != 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      this.isCut = var3;
      this.position = var1.readInt();
      this.num = var1.readInt();
      this.mimeType = var1.readString();
      this.chooseModel = var1.readInt();
      if (var1.readByte() != 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      this.compressed = var3;
      this.width = var1.readInt();
      this.height = var1.readInt();
      this.cropImageWidth = var1.readInt();
      this.cropImageHeight = var1.readInt();
      this.cropOffsetX = var1.readInt();
      this.cropOffsetY = var1.readInt();
      this.cropResultAspectRatio = var1.readFloat();
      this.size = var1.readLong();
      if (var1.readByte() != 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      this.isOriginal = var3;
      this.fileName = var1.readString();
      this.parentFolderName = var1.readString();
      this.bucketId = var1.readLong();
      this.dateAddedTime = var1.readLong();
      this.customData = var1.readString();
      if (var1.readByte() != 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      this.isMaxSelectEnabledMask = var3;
      if (var1.readByte() != 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      this.isGalleryEnabledMask = var3;
      if (var1.readByte() != 0) {
         var3 = var4;
      } else {
         var3 = false;
      }

      this.isEditorImage = var3;
   }

   public static LocalMedia generateLocalMedia(String var0, String var1) {
      LocalMedia var2 = new LocalMedia();
      var2.setPath(var0);
      var2.setMimeType(var1);
      return var2;
   }

   public static LocalMedia parseLocalMedia(
      long var0, String var2, String var3, String var4, String var5, long var6, int var8, String var9, int var10, int var11, long var12, long var14, long var16
   ) {
      LocalMedia var18 = new LocalMedia();
      var18.setId(var0);
      var18.setPath(var2);
      var18.setRealPath(var3);
      var18.setFileName(var4);
      var18.setParentFolderName(var5);
      var18.setDuration(var6);
      var18.setChooseModel(var8);
      var18.setMimeType(var9);
      var18.setWidth(var10);
      var18.setHeight(var11);
      var18.setSize(var12);
      var18.setBucketId(var14);
      var18.setDateAddedTime(var16);
      return var18;
   }

   public int describeContents() {
      return 0;
   }

   @Override
   public boolean equals(Object var1) {
      boolean var3 = true;
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof LocalMedia)) {
         return false;
      } else {
         var1 = var1;
         boolean var2 = var3;
         if (!TextUtils.equals(this.getPath(), var1.getPath())) {
            if (this.getId() == var1.getId()) {
               var2 = var3;
            } else {
               var2 = false;
            }
         }

         if (!var2) {
            var1 = null;
         }

         this.compareLocalMedia = var1;
         return var2;
      }
   }

   public String getAvailablePath() {
      String var1 = this.getPath();
      if (this.isCut()) {
         var1 = this.getCutPath();
      }

      if (this.isCompressed()) {
         var1 = this.getCompressPath();
      }

      if (this.isToSandboxPath()) {
         var1 = this.getSandboxPath();
      }

      if (this.isOriginal()) {
         var1 = this.getOriginalPath();
      }

      if (this.isWatermarkPath()) {
         var1 = this.getWatermarkPath();
      }

      return var1;
   }

   public long getBucketId() {
      return this.bucketId;
   }

   public int getChooseModel() {
      return this.chooseModel;
   }

   public LocalMedia getCompareLocalMedia() {
      return this.compareLocalMedia;
   }

   public String getCompressPath() {
      return this.compressPath;
   }

   public int getCropImageHeight() {
      return this.cropImageHeight;
   }

   public int getCropImageWidth() {
      return this.cropImageWidth;
   }

   public int getCropOffsetX() {
      return this.cropOffsetX;
   }

   public int getCropOffsetY() {
      return this.cropOffsetY;
   }

   public float getCropResultAspectRatio() {
      return this.cropResultAspectRatio;
   }

   public String getCustomData() {
      return this.customData;
   }

   public String getCutPath() {
      return this.cutPath;
   }

   public long getDateAddedTime() {
      return this.dateAddedTime;
   }

   public long getDuration() {
      return this.duration;
   }

   public String getFileName() {
      return this.fileName;
   }

   public int getHeight() {
      return this.height;
   }

   public long getId() {
      return this.id;
   }

   public String getMimeType() {
      return this.mimeType;
   }

   public int getNum() {
      return this.num;
   }

   public String getOriginalPath() {
      return this.originalPath;
   }

   public String getParentFolderName() {
      return this.parentFolderName;
   }

   public String getPath() {
      return this.path;
   }

   public int getPosition() {
      return this.position;
   }

   public String getRealPath() {
      return this.realPath;
   }

   public String getSandboxPath() {
      return this.sandboxPath;
   }

   public long getSize() {
      return this.size;
   }

   public String getVideoThumbnailPath() {
      return this.videoThumbnailPath;
   }

   public String getWatermarkPath() {
      return this.watermarkPath;
   }

   public int getWidth() {
      return this.width;
   }

   public boolean isChecked() {
      return this.isChecked;
   }

   public boolean isCompressed() {
      boolean var1;
      if (this.compressed && !TextUtils.isEmpty(this.getCompressPath())) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isCut() {
      boolean var1;
      if (this.isCut && !TextUtils.isEmpty(this.getCutPath())) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isEditorImage() {
      boolean var1;
      if (this.isEditorImage && !TextUtils.isEmpty(this.getCutPath())) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isGalleryEnabledMask() {
      return this.isGalleryEnabledMask;
   }

   public boolean isMaxSelectEnabledMask() {
      return this.isMaxSelectEnabledMask;
   }

   public boolean isOriginal() {
      boolean var1;
      if (this.isOriginal && !TextUtils.isEmpty(this.getOriginalPath())) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isToSandboxPath() {
      return TextUtils.isEmpty(this.getSandboxPath()) ^ true;
   }

   public boolean isWatermarkPath() {
      return TextUtils.isEmpty(this.getWatermarkPath()) ^ true;
   }

   public void setBucketId(long var1) {
      this.bucketId = var1;
   }

   public void setChecked(boolean var1) {
      this.isChecked = var1;
   }

   public void setChooseModel(int var1) {
      this.chooseModel = var1;
   }

   public void setCompressPath(String var1) {
      this.compressPath = var1;
   }

   public void setCompressed(boolean var1) {
      this.compressed = var1;
   }

   public void setCropImageHeight(int var1) {
      this.cropImageHeight = var1;
   }

   public void setCropImageWidth(int var1) {
      this.cropImageWidth = var1;
   }

   public void setCropOffsetX(int var1) {
      this.cropOffsetX = var1;
   }

   public void setCropOffsetY(int var1) {
      this.cropOffsetY = var1;
   }

   public void setCropResultAspectRatio(float var1) {
      this.cropResultAspectRatio = var1;
   }

   public void setCustomData(String var1) {
      this.customData = var1;
   }

   public void setCut(boolean var1) {
      this.isCut = var1;
   }

   public void setCutPath(String var1) {
      this.cutPath = var1;
   }

   public void setDateAddedTime(long var1) {
      this.dateAddedTime = var1;
   }

   public void setDuration(long var1) {
      this.duration = var1;
   }

   public void setEditorImage(boolean var1) {
      this.isEditorImage = var1;
   }

   public void setFileName(String var1) {
      this.fileName = var1;
   }

   public void setGalleryEnabledMask(boolean var1) {
      this.isGalleryEnabledMask = var1;
   }

   public void setHeight(int var1) {
      this.height = var1;
   }

   public void setId(long var1) {
      this.id = var1;
   }

   public void setMaxSelectEnabledMask(boolean var1) {
      this.isMaxSelectEnabledMask = var1;
   }

   public void setMimeType(String var1) {
      this.mimeType = var1;
   }

   public void setNum(int var1) {
      this.num = var1;
   }

   public void setOriginal(boolean var1) {
      this.isOriginal = var1;
   }

   public void setOriginalPath(String var1) {
      this.originalPath = var1;
   }

   public void setParentFolderName(String var1) {
      this.parentFolderName = var1;
   }

   public void setPath(String var1) {
      this.path = var1;
   }

   public void setPosition(int var1) {
      this.position = var1;
   }

   public void setRealPath(String var1) {
      this.realPath = var1;
   }

   public void setSandboxPath(String var1) {
      this.sandboxPath = var1;
   }

   public void setSize(long var1) {
      this.size = var1;
   }

   public void setVideoThumbnailPath(String var1) {
      this.videoThumbnailPath = var1;
   }

   public void setWatermarkPath(String var1) {
      this.watermarkPath = var1;
   }

   public void setWidth(int var1) {
      this.width = var1;
   }

   public void writeToParcel(Parcel var1, int var2) {
      var1.writeLong(this.id);
      var1.writeString(this.path);
      var1.writeString(this.realPath);
      var1.writeString(this.originalPath);
      var1.writeString(this.compressPath);
      var1.writeString(this.cutPath);
      var1.writeString(this.watermarkPath);
      var1.writeString(this.videoThumbnailPath);
      var1.writeString(this.sandboxPath);
      var1.writeLong(this.duration);
      var1.writeByte((byte)this.isChecked);
      var1.writeByte((byte)this.isCut);
      var1.writeInt(this.position);
      var1.writeInt(this.num);
      var1.writeString(this.mimeType);
      var1.writeInt(this.chooseModel);
      var1.writeByte((byte)this.compressed);
      var1.writeInt(this.width);
      var1.writeInt(this.height);
      var1.writeInt(this.cropImageWidth);
      var1.writeInt(this.cropImageHeight);
      var1.writeInt(this.cropOffsetX);
      var1.writeInt(this.cropOffsetY);
      var1.writeFloat(this.cropResultAspectRatio);
      var1.writeLong(this.size);
      var1.writeByte((byte)this.isOriginal);
      var1.writeString(this.fileName);
      var1.writeString(this.parentFolderName);
      var1.writeLong(this.bucketId);
      var1.writeLong(this.dateAddedTime);
      var1.writeString(this.customData);
      var1.writeByte((byte)this.isMaxSelectEnabledMask);
      var1.writeByte((byte)this.isGalleryEnabledMask);
      var1.writeByte((byte)this.isEditorImage);
   }
}
