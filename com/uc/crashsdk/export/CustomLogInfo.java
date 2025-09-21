package com.uc.crashsdk.export;

import java.util.ArrayList;

public class CustomLogInfo {
   public boolean mAddBuildId;
   public boolean mAddFooter;
   public boolean mAddHeader = true;
   public boolean mAddLogcat;
   public boolean mAddThreadsDump;
   public ArrayList<String> mCachedInfos;
   public ArrayList<String> mCallbacks;
   public StringBuffer mData;
   public ArrayList<String> mDumpFiles;
   public ArrayList<Integer> mDumpTids;
   public String mLogType;
   public boolean mUploadNow;

   public CustomLogInfo(CustomLogInfo var1) {
      this.mAddFooter = true;
      this.mAddLogcat = false;
      this.mUploadNow = false;
      this.mAddThreadsDump = false;
      this.mAddBuildId = false;
      this.mDumpFiles = null;
      this.mCallbacks = null;
      this.mCachedInfos = null;
      this.mDumpTids = null;
      this.mData = var1.mData;
      this.mLogType = var1.mLogType;
      this.mAddHeader = var1.mAddHeader;
      this.mAddFooter = var1.mAddFooter;
      this.mAddLogcat = var1.mAddLogcat;
      this.mUploadNow = var1.mUploadNow;
      this.mAddThreadsDump = var1.mAddThreadsDump;
      this.mAddBuildId = var1.mAddBuildId;
      if (var1.mDumpFiles != null) {
         this.mDumpFiles = new ArrayList<>(var1.mDumpFiles);
      }

      if (var1.mCallbacks != null) {
         this.mCallbacks = new ArrayList<>(var1.mCallbacks);
      }

      if (var1.mCachedInfos != null) {
         this.mCachedInfos = new ArrayList<>(var1.mCachedInfos);
      }

      if (var1.mDumpTids != null) {
         this.mDumpTids = new ArrayList<>(var1.mDumpTids);
      }
   }

   public CustomLogInfo(StringBuffer var1, String var2) {
      this.mAddFooter = true;
      this.mAddLogcat = false;
      this.mUploadNow = false;
      this.mAddThreadsDump = false;
      this.mAddBuildId = false;
      this.mDumpFiles = null;
      this.mCallbacks = null;
      this.mCachedInfos = null;
      this.mDumpTids = null;
      this.mData = var1;
      this.mLogType = var2;
   }
}
