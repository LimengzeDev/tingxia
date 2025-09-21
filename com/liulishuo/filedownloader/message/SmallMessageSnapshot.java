package com.liulishuo.filedownloader.message;

import android.os.Parcel;

public abstract class SmallMessageSnapshot extends MessageSnapshot {
   SmallMessageSnapshot(int var1) {
      super(var1);
      this.isLargeFile = false;
   }

   SmallMessageSnapshot(Parcel var1) {
      super(var1);
   }

   @Override
   public long getLargeSofarBytes() {
      return (long)this.getSmallSofarBytes();
   }

   @Override
   public long getLargeTotalBytes() {
      return (long)this.getSmallTotalBytes();
   }

   public static class CompletedFlowDirectlySnapshot extends SmallMessageSnapshot.CompletedSnapshot implements IFlowDirectly {
      CompletedFlowDirectlySnapshot(int var1, boolean var2, int var3) {
         super(var1, var2, var3);
      }

      CompletedFlowDirectlySnapshot(Parcel var1) {
         super(var1);
      }
   }

   public static class CompletedSnapshot extends SmallMessageSnapshot {
      private final boolean reusedDownloadedFile;
      private final int totalBytes;

      CompletedSnapshot(int var1, boolean var2, int var3) {
         super(var1);
         this.reusedDownloadedFile = var2;
         this.totalBytes = var3;
      }

      CompletedSnapshot(Parcel var1) {
         super(var1);
         boolean var2;
         if (var1.readByte() != 0) {
            var2 = true;
         } else {
            var2 = false;
         }

         this.reusedDownloadedFile = var2;
         this.totalBytes = var1.readInt();
      }

      @Override
      public int describeContents() {
         return 0;
      }

      @Override
      public int getSmallTotalBytes() {
         return this.totalBytes;
      }

      @Override
      public byte getStatus() {
         return -3;
      }

      @Override
      public boolean isReusedDownloadedFile() {
         return this.reusedDownloadedFile;
      }

      @Override
      public void writeToParcel(Parcel var1, int var2) {
         super.writeToParcel(var1, var2);
         var1.writeByte(this.reusedDownloadedFile);
         var1.writeInt(this.totalBytes);
      }
   }

   public static class ConnectedMessageSnapshot extends SmallMessageSnapshot {
      private final String etag;
      private final String fileName;
      private final boolean resuming;
      private final int totalBytes;

      ConnectedMessageSnapshot(int var1, boolean var2, int var3, String var4, String var5) {
         super(var1);
         this.resuming = var2;
         this.totalBytes = var3;
         this.etag = var4;
         this.fileName = var5;
      }

      ConnectedMessageSnapshot(Parcel var1) {
         super(var1);
         boolean var2;
         if (var1.readByte() != 0) {
            var2 = true;
         } else {
            var2 = false;
         }

         this.resuming = var2;
         this.totalBytes = var1.readInt();
         this.etag = var1.readString();
         this.fileName = var1.readString();
      }

      @Override
      public int describeContents() {
         return 0;
      }

      @Override
      public String getEtag() {
         return this.etag;
      }

      @Override
      public String getFileName() {
         return this.fileName;
      }

      @Override
      public int getSmallTotalBytes() {
         return this.totalBytes;
      }

      @Override
      public byte getStatus() {
         return 2;
      }

      @Override
      public boolean isResuming() {
         return this.resuming;
      }

      @Override
      public void writeToParcel(Parcel var1, int var2) {
         super.writeToParcel(var1, var2);
         var1.writeByte(this.resuming);
         var1.writeInt(this.totalBytes);
         var1.writeString(this.etag);
         var1.writeString(this.fileName);
      }
   }

   public static class ErrorMessageSnapshot extends SmallMessageSnapshot {
      private final int sofarBytes;
      private final Throwable throwable;

      ErrorMessageSnapshot(int var1, int var2, Throwable var3) {
         super(var1);
         this.sofarBytes = var2;
         this.throwable = var3;
      }

      ErrorMessageSnapshot(Parcel var1) {
         super(var1);
         this.sofarBytes = var1.readInt();
         this.throwable = (Throwable)var1.readSerializable();
      }

      @Override
      public int describeContents() {
         return 0;
      }

      @Override
      public int getSmallSofarBytes() {
         return this.sofarBytes;
      }

      @Override
      public byte getStatus() {
         return -1;
      }

      @Override
      public Throwable getThrowable() {
         return this.throwable;
      }

      @Override
      public void writeToParcel(Parcel var1, int var2) {
         super.writeToParcel(var1, var2);
         var1.writeInt(this.sofarBytes);
         var1.writeSerializable(this.throwable);
      }
   }

   public static class PausedSnapshot extends SmallMessageSnapshot.PendingMessageSnapshot {
      PausedSnapshot(int var1, int var2, int var3) {
         super(var1, var2, var3);
      }

      @Override
      public byte getStatus() {
         return -2;
      }
   }

   public static class PendingMessageSnapshot extends SmallMessageSnapshot {
      private final int sofarBytes;
      private final int totalBytes;

      PendingMessageSnapshot(int var1, int var2, int var3) {
         super(var1);
         this.sofarBytes = var2;
         this.totalBytes = var3;
      }

      PendingMessageSnapshot(Parcel var1) {
         super(var1);
         this.sofarBytes = var1.readInt();
         this.totalBytes = var1.readInt();
      }

      PendingMessageSnapshot(SmallMessageSnapshot.PendingMessageSnapshot var1) {
         this(var1.getId(), var1.getSmallSofarBytes(), var1.getSmallTotalBytes());
      }

      @Override
      public int getSmallSofarBytes() {
         return this.sofarBytes;
      }

      @Override
      public int getSmallTotalBytes() {
         return this.totalBytes;
      }

      @Override
      public byte getStatus() {
         return 1;
      }

      @Override
      public void writeToParcel(Parcel var1, int var2) {
         super.writeToParcel(var1, var2);
         var1.writeInt(this.sofarBytes);
         var1.writeInt(this.totalBytes);
      }
   }

   public static class ProgressMessageSnapshot extends SmallMessageSnapshot {
      private final int sofarBytes;

      ProgressMessageSnapshot(int var1, int var2) {
         super(var1);
         this.sofarBytes = var2;
      }

      ProgressMessageSnapshot(Parcel var1) {
         super(var1);
         this.sofarBytes = var1.readInt();
      }

      @Override
      public int describeContents() {
         return 0;
      }

      @Override
      public int getSmallSofarBytes() {
         return this.sofarBytes;
      }

      @Override
      public byte getStatus() {
         return 3;
      }

      @Override
      public void writeToParcel(Parcel var1, int var2) {
         super.writeToParcel(var1, var2);
         var1.writeInt(this.sofarBytes);
      }
   }

   public static class RetryMessageSnapshot extends SmallMessageSnapshot.ErrorMessageSnapshot {
      private final int retryingTimes;

      RetryMessageSnapshot(int var1, int var2, Throwable var3, int var4) {
         super(var1, var2, var3);
         this.retryingTimes = var4;
      }

      RetryMessageSnapshot(Parcel var1) {
         super(var1);
         this.retryingTimes = var1.readInt();
      }

      @Override
      public int describeContents() {
         return 0;
      }

      @Override
      public int getRetryingTimes() {
         return this.retryingTimes;
      }

      @Override
      public byte getStatus() {
         return 5;
      }

      @Override
      public void writeToParcel(Parcel var1, int var2) {
         super.writeToParcel(var1, var2);
         var1.writeInt(this.retryingTimes);
      }
   }

   public static class WarnFlowDirectlySnapshot extends SmallMessageSnapshot.WarnMessageSnapshot implements IFlowDirectly {
      WarnFlowDirectlySnapshot(int var1, int var2, int var3) {
         super(var1, var2, var3);
      }

      WarnFlowDirectlySnapshot(Parcel var1) {
         super(var1);
      }
   }

   public static class WarnMessageSnapshot extends SmallMessageSnapshot.PendingMessageSnapshot implements MessageSnapshot.IWarnMessageSnapshot {
      WarnMessageSnapshot(int var1, int var2, int var3) {
         super(var1, var2, var3);
      }

      WarnMessageSnapshot(Parcel var1) {
         super(var1);
      }

      @Override
      public byte getStatus() {
         return -4;
      }

      @Override
      public MessageSnapshot turnToPending() {
         return new SmallMessageSnapshot.PendingMessageSnapshot(this);
      }
   }
}
