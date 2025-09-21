package com.efs.sdk.pa;

import android.content.Context;
import android.util.Log;
import com.efs.sdk.base.EfsReporter;
import com.efs.sdk.pa.config.ConfigManager;
import com.efs.sdk.pa.config.IEfsReporter;
import com.efs.sdk.pa.config.PackageLevel;
import java.util.HashMap;

public class PAFactory {
   private static final long DEFAULT_TIME_OUT_TIME = 2000L;
   private static final long INVALID_TIME_OUT_TIME = 0L;
   private static final long MAX_TIME_OUT_TIME = 4000L;
   private static final String TAG = "pafactory";
   static final ThreadLocal<PA> sThreadLocal = new ThreadLocal<>();
   private ConfigManager mConfigManager;
   private Context mContext;
   private HashMap<String, String> mExtend;
   private EfsReporter mReporter;
   private IEfsReporter mReporterFactory;
   private String mSerial;
   private String mSver;
   private long mTimeOutTime;
   private PATraceListener mTraceListener;

   private PAFactory(
      Context var1,
      PackageLevel var2,
      IEfsReporter var3,
      boolean var4,
      String var5,
      HashMap<String, String> var6,
      String var7,
      long var8,
      PATraceListener var10
   ) {
      this.mReporterFactory = var3;
      this.mSerial = var5;
      this.mExtend = var6;
      this.mSver = var7;
      this.mContext = var1;
      this.mTraceListener = var10;
      this.mTimeOutTime = var8;
      this.mConfigManager = new ConfigManager(var1, var2, var3, var4);
   }

   public ConfigManager getConfigManager() {
      return this.mConfigManager;
   }

   public HashMap<String, String> getExtend() {
      return this.mExtend;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public PA getPaInstance() {
      synchronized (this){} // $VF: monitorenter 

      Object var1;
      label55: {
         Throwable var10000;
         label59: {
            PA var2;
            ThreadLocal var3;
            try {
               var3 = sThreadLocal;
               var2 = (PA)var3.get();
            } catch (Throwable var10) {
               var10000 = var10;
               boolean var10001 = false;
               break label59;
            }

            var1 = var2;
            if (var2 != null) {
               break label55;
            }

            label50:
            try {
               var1 = new com.efs.sdk.pa.a.c(this.mConfigManager.enableTracer());
               Context var12 = this.mContext;
               a var4 = new a(this);
               ((PA)var1).registerPAANRListener(var12, var4, this.mTimeOutTime);
               var3.set(var1);
               break label55;
            } catch (Throwable var9) {
               var10000 = var9;
               boolean var13 = false;
               break label50;
            }
         }

         Throwable var11 = var10000;
         // $VF: monitorexit
         throw var11;
      }

      // $VF: monitorexit
      return (PA)var1;
   }

   public EfsReporter getReporter() {
      if (this.mReporter == null) {
         IEfsReporter var1 = this.mReporterFactory;
         EfsReporter var2;
         if (var1 != null) {
            var2 = var1.getReporter();
         } else {
            var2 = null;
         }

         this.mReporter = var2;
      }

      return this.mReporter;
   }

   public String getSerial() {
      return this.mSerial;
   }

   public String getSver() {
      return this.mSver;
   }

   public PATraceListener getTraceListener() {
      return this.mTraceListener;
   }

   public static class Builder {
      private PackageLevel a;
      private IEfsReporter b;
      private boolean c;
      private Context d;
      private String e;
      private HashMap<String, String> f;
      private String g;
      private long h = 2000L;
      private PATraceListener i;

      public Builder(Context var1, IEfsReporter var2) {
         if (var1 != null) {
            if (var2 != null) {
               this.b = var2;
               this.d = var1;
            } else {
               throw new RuntimeException("reporter Should Not Empty");
            }
         } else {
            throw new RuntimeException("context Should Not null");
         }
      }

      public PAFactory build() {
         if (this.a != null) {
            return new PAFactory(this.d, this.a, this.b, this.c, this.e, this.f, this.g, this.h, this.i);
         } else {
            throw new RuntimeException(String.format("%s Should Not Null", ""));
         }
      }

      public PAFactory.Builder extendLogInfo(HashMap<String, String> var1) {
         this.f = var1;
         return this;
      }

      public PAFactory.Builder isNewInstall(boolean var1) {
         this.c = var1;
         return this;
      }

      public PAFactory.Builder packageLevel(PackageLevel var1) {
         this.a = var1;
         return this;
      }

      public PAFactory.Builder serial(String var1) {
         this.e = var1;
         return this;
      }

      public PAFactory.Builder sver(String var1) {
         this.g = var1;
         return this;
      }

      public PAFactory.Builder timeoutTime(long var1) {
         if (var1 <= 0L) {
            Log.w("pafactory", "Timeout time is invalid, and the default value 2s will be used");
            this.h = 2000L;
         } else {
            if (var1 > 4000L) {
               Log.w("pafactory", "Timeout time over 4s is not recommended, and the default value 2s will be used");
               this.h = 2000L;
               return this;
            }

            this.h = var1;
         }

         return this;
      }

      public PAFactory.Builder traceListener(PATraceListener var1) {
         this.i = var1;
         return this;
      }
   }
}
