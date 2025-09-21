package com.umeng.commonsdk.statistics.common;

import android.content.Context;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.framework.UMModuleRegister;
import com.umeng.commonsdk.statistics.internal.StatTracer;
import com.umeng.commonsdk.statistics.noise.Defcon;

public class ReportPolicy {
   public static final int BATCH_AT_LAUNCH = 1;
   static final int BATCH_AT_TERMINATE = 2;
   public static final int BATCH_BY_INTERVAL = 6;
   public static final int DAILY = 4;
   static final int IMMEDIATE = 3;
   public static final int QUASI_REALTIME_POLICY = 11;
   public static final int REALTIME = 0;
   public static final int SMART_POLICY = 8;
   public static final int WIFIONLY = 5;

   public static boolean isValid(int var0) {
      if (var0 != 8 && var0 != 11) {
         switch (var0) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
               break;
            default:
               return false;
         }
      }

      return true;
   }

   public static class DebugPolicy extends ReportPolicy.ReportStrategy {
      private final long ReportInterval = 15000L;
      private StatTracer mTracer;

      public DebugPolicy(StatTracer var1) {
         this.mTracer = var1;
      }

      @Override
      public boolean shouldSendMessage(boolean var1) {
         return System.currentTimeMillis() - UMEnvelopeBuild.getLastSuccessfulBuildTime(UMModuleRegister.getAppContext()) >= 15000L;
      }
   }

   public static class DefconPolicy extends ReportPolicy.ReportStrategy {
      private Defcon defcon;
      private StatTracer tracer;

      public DefconPolicy(StatTracer var1, Defcon var2) {
         this.tracer = var1;
         this.defcon = var2;
      }

      @Override
      public boolean isValid() {
         return this.defcon.isOpen();
      }

      @Override
      public boolean shouldSendMessage(boolean var1) {
         long var2 = System.currentTimeMillis();
         long var4 = this.defcon.getReqInterval();
         return var2 - UMEnvelopeBuild.getLastSuccessfulBuildTime(UMModuleRegister.getAppContext()) >= var4;
      }

      public boolean shouldSendMessageByInstant() {
         long var3 = System.currentTimeMillis();
         long var1 = this.defcon.getReqInterval();
         return var3 - UMEnvelopeBuild.getLastInstantBuildTime(UMModuleRegister.getAppContext()) >= var1;
      }
   }

   public static class LatentPolicy extends ReportPolicy.ReportStrategy {
      private long latency;
      private long start = 0L;

      public LatentPolicy(int var1) {
         this.latency = (long)var1;
         this.start = System.currentTimeMillis();
      }

      @Override
      public boolean isValid() {
         boolean var1;
         if (System.currentTimeMillis() - this.start < this.latency) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      @Override
      public boolean shouldSendMessage(boolean var1) {
         return System.currentTimeMillis() - this.start >= this.latency;
      }
   }

   public static class ReportAtLaunch extends ReportPolicy.ReportStrategy {
      @Override
      public boolean shouldSendMessage(boolean var1) {
         return var1;
      }
   }

   public static class ReportByInterval extends ReportPolicy.ReportStrategy {
      private static long MAX_REPORT_INTERVAL;
      private static long MIN_REPORT_INTERVAL;
      private long mReportInterval;
      private StatTracer mTracer;

      public ReportByInterval(StatTracer var1, long var2) {
         this.mTracer = var1;
         this.setReportInterval(var2);
      }

      public static boolean isValidValue(int var0) {
         return (long)var0 >= MIN_REPORT_INTERVAL;
      }

      public long getReportInterval() {
         return this.mReportInterval;
      }

      public void setReportInterval(long var1) {
         long var3 = MIN_REPORT_INTERVAL;
         if (var1 >= var3 && var1 <= MAX_REPORT_INTERVAL) {
            this.mReportInterval = var1;
         } else {
            this.mReportInterval = var3;
         }
      }

      @Override
      public boolean shouldSendMessage(boolean var1) {
         return var1 ? true : System.currentTimeMillis() - UMEnvelopeBuild.getLastSuccessfulBuildTime(UMModuleRegister.getAppContext()) >= this.mReportInterval;
      }
   }

   public static class ReportDaily extends ReportPolicy.ReportStrategy {
      private long HOURS_DAY = 86400000L;
      private StatTracer mTracer;

      public ReportDaily(StatTracer var1) {
         this.mTracer = var1;
      }

      @Override
      public boolean shouldSendMessage(boolean var1) {
         return System.currentTimeMillis() - UMEnvelopeBuild.getLastSuccessfulBuildTime(UMModuleRegister.getAppContext()) >= this.HOURS_DAY;
      }
   }

   public static class ReportQuasiRealtime extends ReportPolicy.ReportStrategy {
      private static long DEFAULT_REPORT_INTERVAL;
      private static long MAX_REPORT_INTERVAL;
      private static long MIN_REPORT_INTERVAL;
      private long mReportInterval;

      public long getReportInterval() {
         return this.mReportInterval;
      }

      public void setReportInterval(long var1) {
         if (var1 >= MIN_REPORT_INTERVAL && var1 <= MAX_REPORT_INTERVAL) {
            this.mReportInterval = var1;
         } else {
            this.mReportInterval = DEFAULT_REPORT_INTERVAL;
         }
      }

      @Override
      public boolean shouldSendMessage(boolean var1) {
         return true;
      }
   }

   public static class ReportRealtime extends ReportPolicy.ReportStrategy {
      @Override
      public boolean shouldSendMessage(boolean var1) {
         return true;
      }
   }

   public static class ReportStrategy {
      public boolean isValid() {
         return true;
      }

      public boolean shouldSendMessage(boolean var1) {
         return true;
      }
   }

   public static class ReportWifiOnly extends ReportPolicy.ReportStrategy {
      private Context mContext = null;

      public ReportWifiOnly(Context var1) {
         this.mContext = var1;
      }

      @Override
      public boolean shouldSendMessage(boolean var1) {
         return DeviceConfig.isWiFiAvailable(this.mContext);
      }
   }

   public static class SmartPolicy extends ReportPolicy.ReportStrategy {
      private final long ReportInterval = 10800000L;
      private StatTracer mTracer;

      public SmartPolicy(StatTracer var1) {
         this.mTracer = var1;
      }

      @Override
      public boolean shouldSendMessage(boolean var1) {
         return System.currentTimeMillis() - UMEnvelopeBuild.getLastSuccessfulBuildTime(UMModuleRegister.getAppContext()) >= 10800000L;
      }
   }
}
