package com.tencent.bugly;

import com.tencent.bugly.proguard.aa;
import java.util.Map;

public class BuglyStrategy {
   protected int a;
   protected boolean b;
   private String c;
   private String d;
   private String e;
   private long f;
   private String g;
   private String h;
   private String i;
   private boolean j = true;
   private boolean k = true;
   private boolean l = true;
   private boolean m = false;
   private boolean n = true;
   private Class<?> o = null;
   private boolean p = true;
   private boolean q = true;
   private boolean r = true;
   private boolean s = true;
   private boolean t = false;
   private BuglyStrategy.a u;
   private boolean v;

   public BuglyStrategy() {
      this.a = 31;
      this.b = false;
      this.v = false;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public String getAppChannel() {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label60: {
         String var1;
         try {
            var1 = this.d;
         } catch (Throwable var7) {
            var10000 = var7;
            boolean var10001 = false;
            break label60;
         }

         if (var1 != null) {
            // $VF: monitorexit
            return var1;
         }

         try {
            var1 = aa.b().s;
         } catch (Throwable var6) {
            var10000 = var6;
            boolean var10 = false;
            break label60;
         }

         // $VF: monitorexit
         return var1;
      }

      Throwable var8 = var10000;
      // $VF: monitorexit
      throw var8;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public String getAppPackageName() {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label60: {
         String var1;
         try {
            var1 = this.e;
         } catch (Throwable var7) {
            var10000 = var7;
            boolean var10001 = false;
            break label60;
         }

         if (var1 != null) {
            // $VF: monitorexit
            return var1;
         }

         try {
            var1 = aa.b().c;
         } catch (Throwable var6) {
            var10000 = var6;
            boolean var10 = false;
            break label60;
         }

         // $VF: monitorexit
         return var1;
      }

      Throwable var8 = var10000;
      // $VF: monitorexit
      throw var8;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public long getAppReportDelay() {
      synchronized (this){} // $VF: monitorenter 

      long var1;
      try {
         var1 = this.f;
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public String getAppVersion() {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label60: {
         String var1;
         try {
            var1 = this.c;
         } catch (Throwable var7) {
            var10000 = var7;
            boolean var10001 = false;
            break label60;
         }

         if (var1 != null) {
            // $VF: monitorexit
            return var1;
         }

         try {
            var1 = aa.b().o;
         } catch (Throwable var6) {
            var10000 = var6;
            boolean var10 = false;
            break label60;
         }

         // $VF: monitorexit
         return var1;
      }

      Throwable var8 = var10000;
      // $VF: monitorexit
      throw var8;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public int getCallBackType() {
      synchronized (this){} // $VF: monitorenter 

      int var1;
      try {
         var1 = this.a;
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean getCloseErrorCallback() {
      synchronized (this){} // $VF: monitorenter 

      boolean var1;
      try {
         var1 = this.b;
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public BuglyStrategy.a getCrashHandleCallback() {
      synchronized (this){} // $VF: monitorenter 

      BuglyStrategy.a var1;
      try {
         var1 = this.u;
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public String getDeviceID() {
      synchronized (this){} // $VF: monitorenter 

      String var1;
      try {
         var1 = this.h;
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public String getDeviceModel() {
      synchronized (this){} // $VF: monitorenter 

      String var1;
      try {
         var1 = this.i;
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public String getLibBuglySOFilePath() {
      synchronized (this){} // $VF: monitorenter 

      String var1;
      try {
         var1 = this.g;
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public Class<?> getUserInfoActivity() {
      synchronized (this){} // $VF: monitorenter 

      Class var1;
      try {
         var1 = this.o;
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean isBuglyLogUpload() {
      synchronized (this){} // $VF: monitorenter 

      boolean var1;
      try {
         var1 = this.p;
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean isEnableANRCrashMonitor() {
      synchronized (this){} // $VF: monitorenter 

      boolean var1;
      try {
         var1 = this.k;
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean isEnableCatchAnrTrace() {
      synchronized (this){} // $VF: monitorenter 

      boolean var1;
      try {
         var1 = this.l;
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean isEnableNativeCrashMonitor() {
      synchronized (this){} // $VF: monitorenter 

      boolean var1;
      try {
         var1 = this.j;
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   public boolean isEnableRecordAnrMainStack() {
      return this.m;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean isEnableUserInfo() {
      synchronized (this){} // $VF: monitorenter 

      boolean var1;
      try {
         var1 = this.n;
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   public boolean isMerged() {
      return this.v;
   }

   public boolean isReplaceOldChannel() {
      return this.q;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean isUploadProcess() {
      synchronized (this){} // $VF: monitorenter 

      boolean var1;
      try {
         var1 = this.r;
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean isUploadSpotCrash() {
      synchronized (this){} // $VF: monitorenter 

      boolean var1;
      try {
         var1 = this.s;
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean recordUserInfoOnceADay() {
      synchronized (this){} // $VF: monitorenter 

      boolean var1;
      try {
         var1 = this.t;
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public BuglyStrategy setAppChannel(String var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.d = var1;
      } finally {
         // $VF: monitorexit
      }

      return this;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public BuglyStrategy setAppPackageName(String var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.e = var1;
      } finally {
         // $VF: monitorexit
      }

      return this;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public BuglyStrategy setAppReportDelay(long var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.f = var1;
      } finally {
         // $VF: monitorexit
      }

      return this;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public BuglyStrategy setAppVersion(String var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.c = var1;
      } finally {
         // $VF: monitorexit
      }

      return this;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public BuglyStrategy setBuglyLogUpload(boolean var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.p = var1;
      } finally {
         // $VF: monitorexit
      }

      return this;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void setCallBackType(int var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.a = var1;
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void setCloseErrorCallback(boolean var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.b = var1;
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public BuglyStrategy setCrashHandleCallback(BuglyStrategy.a var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.u = var1;
      } finally {
         // $VF: monitorexit
      }

      return this;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public BuglyStrategy setDeviceID(String var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.h = var1;
      } finally {
         // $VF: monitorexit
      }

      return this;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public BuglyStrategy setDeviceModel(String var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.i = var1;
      } finally {
         // $VF: monitorexit
      }

      return this;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public BuglyStrategy setEnableANRCrashMonitor(boolean var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.k = var1;
      } finally {
         // $VF: monitorexit
      }

      return this;
   }

   public void setEnableCatchAnrTrace(boolean var1) {
      this.l = var1;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public BuglyStrategy setEnableNativeCrashMonitor(boolean var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.j = var1;
      } finally {
         // $VF: monitorexit
      }

      return this;
   }

   public void setEnableRecordAnrMainStack(boolean var1) {
      this.m = var1;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public BuglyStrategy setEnableUserInfo(boolean var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.n = var1;
      } finally {
         // $VF: monitorexit
      }

      return this;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public BuglyStrategy setLibBuglySOFilePath(String var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.g = var1;
      } finally {
         // $VF: monitorexit
      }

      return this;
   }

   @Deprecated
   public void setMerged(boolean var1) {
      this.v = var1;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public BuglyStrategy setRecordUserInfoOnceADay(boolean var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.t = var1;
      } finally {
         // $VF: monitorexit
      }

      return this;
   }

   public void setReplaceOldChannel(boolean var1) {
      this.q = var1;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public BuglyStrategy setUploadProcess(boolean var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.r = var1;
      } finally {
         // $VF: monitorexit
      }

      return this;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void setUploadSpotCrash(boolean var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.s = var1;
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public BuglyStrategy setUserInfoActivity(Class<?> var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.o = var1;
      } finally {
         // $VF: monitorexit
      }

      return this;
   }

   public static class a {
      public static final int CRASHTYPE_ANR = 4;
      public static final int CRASHTYPE_BLOCK = 7;
      public static final int CRASHTYPE_COCOS2DX_JS = 5;
      public static final int CRASHTYPE_COCOS2DX_LUA = 6;
      public static final int CRASHTYPE_JAVA_CATCH = 1;
      public static final int CRASHTYPE_JAVA_CRASH = 0;
      public static final int CRASHTYPE_NATIVE = 2;
      public static final int CRASHTYPE_U3D = 3;
      public static final int MAX_USERDATA_KEY_LENGTH = 100;
      public static final int MAX_USERDATA_VALUE_LENGTH = 100000;

      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      public Map<String, String> onCrashHandleStart(int var1, String var2, String var3, String var4) {
         synchronized (this){} // $VF: monitorenter 
         // $VF: monitorexit
         return null;
      }

      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      public byte[] onCrashHandleStart2GetExtraDatas(int var1, String var2, String var3, String var4) {
         synchronized (this){} // $VF: monitorenter 
         // $VF: monitorexit
         return null;
      }
   }
}
