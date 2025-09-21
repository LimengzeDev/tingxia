package com.luck.picture.lib.entity;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import android.text.TextUtils;
import java.util.ArrayList;

public class LocalMediaFolder implements Parcelable {
   public static final Creator<LocalMediaFolder> CREATOR = new Creator<LocalMediaFolder>() {
      public LocalMediaFolder createFromParcel(Parcel var1) {
         return new LocalMediaFolder(var1);
      }

      public LocalMediaFolder[] newArray(int var1) {
         return new LocalMediaFolder[var1];
      }
   };
   private long bucketId = -1L;
   private int currentDataPage;
   private ArrayList<LocalMedia> data = new ArrayList<>();
   private String firstImagePath;
   private String firstMimeType;
   private String folderName;
   private int folderTotalNum;
   private boolean isHasMore;
   private boolean isSelectTag;

   public LocalMediaFolder() {
      this.currentDataPage = 1;
   }

   protected LocalMediaFolder(Parcel var1) {
      boolean var3 = true;
      this.currentDataPage = 1;
      this.bucketId = var1.readLong();
      this.folderName = var1.readString();
      this.firstImagePath = var1.readString();
      this.firstMimeType = var1.readString();
      this.folderTotalNum = var1.readInt();
      boolean var2;
      if (var1.readByte() != 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      this.isSelectTag = var2;
      this.data = var1.createTypedArrayList(LocalMedia.CREATOR);
      this.currentDataPage = var1.readInt();
      if (var1.readByte() != 0) {
         var2 = var3;
      } else {
         var2 = false;
      }

      this.isHasMore = var2;
   }

   public int describeContents() {
      return 0;
   }

   public long getBucketId() {
      return this.bucketId;
   }

   public int getCurrentDataPage() {
      return this.currentDataPage;
   }

   public ArrayList<LocalMedia> getData() {
      ArrayList var1 = this.data;
      if (var1 == null) {
         var1 = new ArrayList();
      }

      return var1;
   }

   public String getFirstImagePath() {
      return this.firstImagePath;
   }

   public String getFirstMimeType() {
      return this.firstMimeType;
   }

   public String getFolderName() {
      String var1;
      if (TextUtils.isEmpty(this.folderName)) {
         var1 = "unknown";
      } else {
         var1 = this.folderName;
      }

      return var1;
   }

   public int getFolderTotalNum() {
      return this.folderTotalNum;
   }

   public boolean isHasMore() {
      return this.isHasMore;
   }

   public boolean isSelectTag() {
      return this.isSelectTag;
   }

   public void setBucketId(long var1) {
      this.bucketId = var1;
   }

   public void setCurrentDataPage(int var1) {
      this.currentDataPage = var1;
   }

   public void setData(ArrayList<LocalMedia> var1) {
      this.data = var1;
   }

   public void setFirstImagePath(String var1) {
      this.firstImagePath = var1;
   }

   public void setFirstMimeType(String var1) {
      this.firstMimeType = var1;
   }

   public void setFolderName(String var1) {
      this.folderName = var1;
   }

   public void setFolderTotalNum(int var1) {
      this.folderTotalNum = var1;
   }

   public void setHasMore(boolean var1) {
      this.isHasMore = var1;
   }

   public void setSelectTag(boolean var1) {
      this.isSelectTag = var1;
   }

   public void writeToParcel(Parcel var1, int var2) {
      var1.writeLong(this.bucketId);
      var1.writeString(this.folderName);
      var1.writeString(this.firstImagePath);
      var1.writeString(this.firstMimeType);
      var1.writeInt(this.folderTotalNum);
      var1.writeByte((byte)this.isSelectTag);
      var1.writeTypedList(this.data);
      var1.writeInt(this.currentDataPage);
      var1.writeByte((byte)this.isHasMore);
   }
}
