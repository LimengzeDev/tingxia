package com.uc.crashsdk.export;

public class VersionInfo {
   public String mBuildId;
   public String mSubVersion;
   public String mVersion = null;

   public VersionInfo() {
      this.mSubVersion = null;
      this.mBuildId = null;
   }

   public VersionInfo(VersionInfo var1) {
      this.mSubVersion = null;
      this.mBuildId = null;
      this.mVersion = var1.mVersion;
      this.mSubVersion = var1.mSubVersion;
      this.mBuildId = var1.mBuildId;
   }
}
