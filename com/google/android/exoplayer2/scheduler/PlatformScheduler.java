package com.google.android.exoplayer2.scheduler;

import android.app.job.JobInfo;
import android.app.job.JobParameters;
import android.app.job.JobScheduler;
import android.app.job.JobService;
import android.app.job.JobInfo.Builder;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.PersistableBundle;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;

public final class PlatformScheduler implements Scheduler {
   private static final String KEY_REQUIREMENTS = "requirements";
   private static final String KEY_SERVICE_ACTION = "service_action";
   private static final String KEY_SERVICE_PACKAGE = "service_package";
   private static final int SUPPORTED_REQUIREMENTS;
   private static final String TAG = "PlatformScheduler";
   private final int jobId;
   private final JobScheduler jobScheduler;
   private final ComponentName jobServiceComponentName;

   static {
      byte var0;
      if (Util.SDK_INT >= 26) {
         var0 = 16;
      } else {
         var0 = 0;
      }

      SUPPORTED_REQUIREMENTS = var0 | 15;
   }

   public PlatformScheduler(Context var1, int var2) {
      var1 = var1.getApplicationContext();
      this.jobId = var2;
      this.jobServiceComponentName = new ComponentName(var1, PlatformScheduler.PlatformSchedulerService.class);
      this.jobScheduler = (JobScheduler)Assertions.checkNotNull((JobScheduler)var1.getSystemService("jobscheduler"));
   }

   private static JobInfo buildJobInfo(int var0, ComponentName var1, Requirements var2, String var3, String var4) {
      Requirements var7 = var2.filterRequirements(SUPPORTED_REQUIREMENTS);
      if (!var7.equals(var2)) {
         int var5 = var7.getRequirements();
         int var6 = var2.getRequirements();
         StringBuilder var9 = new StringBuilder(46);
         var9.append("Ignoring unsupported requirements: ");
         var9.append(var5 ^ var6);
         Log.w("PlatformScheduler", var9.toString());
      }

      Builder var8 = new Builder(var0, var1);
      if (var2.isUnmeteredNetworkRequired()) {
         var8.setRequiredNetworkType(2);
      } else if (var2.isNetworkRequired()) {
         var8.setRequiredNetworkType(1);
      }

      var8.setRequiresDeviceIdle(var2.isIdleRequired());
      var8.setRequiresCharging(var2.isChargingRequired());
      if (Util.SDK_INT >= 26 && var2.isStorageNotLowRequired()) {
         var8.setRequiresStorageNotLow(true);
      }

      var8.setPersisted(true);
      PersistableBundle var10 = new PersistableBundle();
      var10.putString("service_action", var3);
      var10.putString("service_package", var4);
      var10.putInt("requirements", var2.getRequirements());
      var8.setExtras(var10);
      return var8.build();
   }

   @Override
   public boolean cancel() {
      this.jobScheduler.cancel(this.jobId);
      return true;
   }

   @Override
   public Requirements getSupportedRequirements(Requirements var1) {
      return var1.filterRequirements(SUPPORTED_REQUIREMENTS);
   }

   @Override
   public boolean schedule(Requirements var1, String var2, String var3) {
      JobInfo var6 = buildJobInfo(this.jobId, this.jobServiceComponentName, var1, var3, var2);
      int var4 = this.jobScheduler.schedule(var6);
      boolean var5 = true;
      if (var4 != 1) {
         var5 = false;
      }

      return var5;
   }

   public static final class PlatformSchedulerService extends JobService {
      public boolean onStartJob(JobParameters var1) {
         PersistableBundle var3 = var1.getExtras();
         int var2 = new Requirements(var3.getInt("requirements")).getNotMetRequirements(this);
         if (var2 == 0) {
            String var4 = (String)Assertions.checkNotNull(var3.getString("service_action"));
            String var5 = (String)Assertions.checkNotNull(var3.getString("service_package"));
            Util.startForegroundService(this, new Intent(var4).setPackage(var5));
         } else {
            StringBuilder var6 = new StringBuilder(33);
            var6.append("Requirements not met: ");
            var6.append(var2);
            Log.w("PlatformScheduler", var6.toString());
            this.jobFinished(var1, true);
         }

         return false;
      }

      public boolean onStopJob(JobParameters var1) {
         return false;
      }
   }
}
