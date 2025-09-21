package com.uc.crashsdk.export;

public class DumpFileInfo {
   public String mCategory;
   public boolean mDeleteAfterDump;
   public String mFileTobeDump;
   public boolean mIsEncrypted;
   public int mLogType;
   public boolean mWriteCategory = true;

   public DumpFileInfo(DumpFileInfo var1) {
      this.mDeleteAfterDump = false;
      this.mIsEncrypted = false;
      this.mCategory = var1.mCategory;
      this.mFileTobeDump = var1.mFileTobeDump;
      this.mLogType = var1.mLogType;
      this.mWriteCategory = var1.mWriteCategory;
      this.mDeleteAfterDump = var1.mDeleteAfterDump;
      this.mIsEncrypted = var1.mIsEncrypted;
   }

   public DumpFileInfo(String var1, String var2, int var3) {
      this.mDeleteAfterDump = false;
      this.mIsEncrypted = false;
      this.mCategory = var1;
      this.mFileTobeDump = var2;
      this.mLogType = var3;
   }
}
