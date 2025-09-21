package com.google.android.exoplayer2.offline;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import com.google.android.exoplayer2.scheduler.Requirements;
import com.google.android.exoplayer2.scheduler.Scheduler;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.NotificationUtil;
import com.google.android.exoplayer2.util.Util;
import java.util.HashMap;
import java.util.List;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

public abstract class DownloadService extends Service {
   public static final String ACTION_ADD_DOWNLOAD = "com.google.android.exoplayer.downloadService.action.ADD_DOWNLOAD";
   public static final String ACTION_INIT = "com.google.android.exoplayer.downloadService.action.INIT";
   public static final String ACTION_PAUSE_DOWNLOADS = "com.google.android.exoplayer.downloadService.action.PAUSE_DOWNLOADS";
   public static final String ACTION_REMOVE_ALL_DOWNLOADS = "com.google.android.exoplayer.downloadService.action.REMOVE_ALL_DOWNLOADS";
   public static final String ACTION_REMOVE_DOWNLOAD = "com.google.android.exoplayer.downloadService.action.REMOVE_DOWNLOAD";
   private static final String ACTION_RESTART = "com.google.android.exoplayer.downloadService.action.RESTART";
   public static final String ACTION_RESUME_DOWNLOADS = "com.google.android.exoplayer.downloadService.action.RESUME_DOWNLOADS";
   public static final String ACTION_SET_REQUIREMENTS = "com.google.android.exoplayer.downloadService.action.SET_REQUIREMENTS";
   public static final String ACTION_SET_STOP_REASON = "com.google.android.exoplayer.downloadService.action.SET_STOP_REASON";
   public static final long DEFAULT_FOREGROUND_NOTIFICATION_UPDATE_INTERVAL = 1000L;
   public static final int FOREGROUND_NOTIFICATION_ID_NONE = 0;
   public static final String KEY_CONTENT_ID = "content_id";
   public static final String KEY_DOWNLOAD_REQUEST = "download_request";
   public static final String KEY_FOREGROUND = "foreground";
   public static final String KEY_REQUIREMENTS = "requirements";
   public static final String KEY_STOP_REASON = "stop_reason";
   private static final String TAG = "DownloadService";
   private static final HashMap<Class<? extends DownloadService>, DownloadService.DownloadManagerHelper> downloadManagerHelpers = new HashMap<>();
   private final int channelDescriptionResourceId;
   private final String channelId;
   private final int channelNameResourceId;
   private DownloadService.DownloadManagerHelper downloadManagerHelper;
   private final DownloadService.ForegroundNotificationUpdater foregroundNotificationUpdater;
   private boolean isDestroyed;
   private boolean isStopped;
   private int lastStartId;
   private boolean startedInForeground;
   private boolean taskRemoved;

   protected DownloadService(int var1) {
      this(var1, 1000L);
   }

   protected DownloadService(int var1, long var2) {
      this(var1, var2, null, 0, 0);
   }

   @Deprecated
   protected DownloadService(int var1, long var2, String var4, int var5) {
      this(var1, var2, var4, var5, 0);
   }

   protected DownloadService(int var1, long var2, String var4, int var5, int var6) {
      if (var1 == 0) {
         this.foregroundNotificationUpdater = null;
         this.channelId = null;
         this.channelNameResourceId = 0;
         this.channelDescriptionResourceId = 0;
      } else {
         this.foregroundNotificationUpdater = new DownloadService.ForegroundNotificationUpdater(this, var1, var2);
         this.channelId = var4;
         this.channelNameResourceId = var5;
         this.channelDescriptionResourceId = var6;
      }
   }

   public static Intent buildAddDownloadIntent(Context var0, Class<? extends DownloadService> var1, DownloadRequest var2, int var3, boolean var4) {
      return getIntent(var0, var1, "com.google.android.exoplayer.downloadService.action.ADD_DOWNLOAD", var4)
         .putExtra("download_request", var2)
         .putExtra("stop_reason", var3);
   }

   public static Intent buildAddDownloadIntent(Context var0, Class<? extends DownloadService> var1, DownloadRequest var2, boolean var3) {
      return buildAddDownloadIntent(var0, var1, var2, 0, var3);
   }

   public static Intent buildPauseDownloadsIntent(Context var0, Class<? extends DownloadService> var1, boolean var2) {
      return getIntent(var0, var1, "com.google.android.exoplayer.downloadService.action.PAUSE_DOWNLOADS", var2);
   }

   public static Intent buildRemoveAllDownloadsIntent(Context var0, Class<? extends DownloadService> var1, boolean var2) {
      return getIntent(var0, var1, "com.google.android.exoplayer.downloadService.action.REMOVE_ALL_DOWNLOADS", var2);
   }

   public static Intent buildRemoveDownloadIntent(Context var0, Class<? extends DownloadService> var1, String var2, boolean var3) {
      return getIntent(var0, var1, "com.google.android.exoplayer.downloadService.action.REMOVE_DOWNLOAD", var3).putExtra("content_id", var2);
   }

   public static Intent buildResumeDownloadsIntent(Context var0, Class<? extends DownloadService> var1, boolean var2) {
      return getIntent(var0, var1, "com.google.android.exoplayer.downloadService.action.RESUME_DOWNLOADS", var2);
   }

   public static Intent buildSetRequirementsIntent(Context var0, Class<? extends DownloadService> var1, Requirements var2, boolean var3) {
      return getIntent(var0, var1, "com.google.android.exoplayer.downloadService.action.SET_REQUIREMENTS", var3).putExtra("requirements", var2);
   }

   public static Intent buildSetStopReasonIntent(Context var0, Class<? extends DownloadService> var1, String var2, int var3, boolean var4) {
      return getIntent(var0, var1, "com.google.android.exoplayer.downloadService.action.SET_STOP_REASON", var4)
         .putExtra("content_id", var2)
         .putExtra("stop_reason", var3);
   }

   private static Intent getIntent(Context var0, Class<? extends DownloadService> var1, String var2) {
      return new Intent(var0, var1).setAction(var2);
   }

   private static Intent getIntent(Context var0, Class<? extends DownloadService> var1, String var2, boolean var3) {
      return getIntent(var0, var1, var2).putExtra("foreground", var3);
   }

   private boolean isStopped() {
      return this.isStopped;
   }

   private static boolean needsStartedService(int var0) {
      boolean var1;
      if (var0 != 2 && var0 != 5 && var0 != 7) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   private void notifyDownloadChanged(Download var1) {
      if (this.foregroundNotificationUpdater != null) {
         if (needsStartedService(var1.state)) {
            this.foregroundNotificationUpdater.startPeriodicUpdates();
         } else {
            this.foregroundNotificationUpdater.invalidate();
         }
      }
   }

   private void notifyDownloadRemoved() {
      DownloadService.ForegroundNotificationUpdater var1 = this.foregroundNotificationUpdater;
      if (var1 != null) {
         var1.invalidate();
      }
   }

   private void notifyDownloads(List<Download> var1) {
      if (this.foregroundNotificationUpdater != null) {
         for (int var2 = 0; var2 < var1.size(); var2++) {
            if (needsStartedService(((Download)var1.get(var2)).state)) {
               this.foregroundNotificationUpdater.startPeriodicUpdates();
               break;
            }
         }
      }
   }

   private void onIdle() {
      DownloadService.ForegroundNotificationUpdater var1 = this.foregroundNotificationUpdater;
      if (var1 != null) {
         var1.stopPeriodicUpdates();
      }

      if (((DownloadService.DownloadManagerHelper)Assertions.checkNotNull(this.downloadManagerHelper)).updateScheduler()) {
         if (Util.SDK_INT < 28 && this.taskRemoved) {
            this.stopSelf();
            this.isStopped = true;
         } else {
            this.isStopped = this.isStopped | this.stopSelfResult(this.lastStartId);
         }
      }
   }

   public static void sendAddDownload(Context var0, Class<? extends DownloadService> var1, DownloadRequest var2, int var3, boolean var4) {
      startService(var0, buildAddDownloadIntent(var0, var1, var2, var3, var4), var4);
   }

   public static void sendAddDownload(Context var0, Class<? extends DownloadService> var1, DownloadRequest var2, boolean var3) {
      startService(var0, buildAddDownloadIntent(var0, var1, var2, var3), var3);
   }

   public static void sendPauseDownloads(Context var0, Class<? extends DownloadService> var1, boolean var2) {
      startService(var0, buildPauseDownloadsIntent(var0, var1, var2), var2);
   }

   public static void sendRemoveAllDownloads(Context var0, Class<? extends DownloadService> var1, boolean var2) {
      startService(var0, buildRemoveAllDownloadsIntent(var0, var1, var2), var2);
   }

   public static void sendRemoveDownload(Context var0, Class<? extends DownloadService> var1, String var2, boolean var3) {
      startService(var0, buildRemoveDownloadIntent(var0, var1, var2, var3), var3);
   }

   public static void sendResumeDownloads(Context var0, Class<? extends DownloadService> var1, boolean var2) {
      startService(var0, buildResumeDownloadsIntent(var0, var1, var2), var2);
   }

   public static void sendSetRequirements(Context var0, Class<? extends DownloadService> var1, Requirements var2, boolean var3) {
      startService(var0, buildSetRequirementsIntent(var0, var1, var2, var3), var3);
   }

   public static void sendSetStopReason(Context var0, Class<? extends DownloadService> var1, String var2, int var3, boolean var4) {
      startService(var0, buildSetStopReasonIntent(var0, var1, var2, var3, var4), var4);
   }

   public static void start(Context var0, Class<? extends DownloadService> var1) {
      var0.startService(getIntent(var0, var1, "com.google.android.exoplayer.downloadService.action.INIT"));
   }

   public static void startForeground(Context var0, Class<? extends DownloadService> var1) {
      Util.startForegroundService(var0, getIntent(var0, var1, "com.google.android.exoplayer.downloadService.action.INIT", true));
   }

   private static void startService(Context var0, Intent var1, boolean var2) {
      if (var2) {
         Util.startForegroundService(var0, var1);
      } else {
         var0.startService(var1);
      }
   }

   protected abstract DownloadManager getDownloadManager();

   protected abstract Notification getForegroundNotification(List<Download> var1, int var2);

   protected abstract Scheduler getScheduler();

   protected final void invalidateForegroundNotification() {
      DownloadService.ForegroundNotificationUpdater var1 = this.foregroundNotificationUpdater;
      if (var1 != null && !this.isDestroyed) {
         var1.invalidate();
      }
   }

   public final IBinder onBind(Intent var1) {
      throw new UnsupportedOperationException();
   }

   public void onCreate() {
      String var3 = this.channelId;
      if (var3 != null) {
         NotificationUtil.createNotificationChannel(this, var3, this.channelNameResourceId, this.channelDescriptionResourceId, 2);
      }

      Class var6 = this.getClass();
      HashMap var5 = downloadManagerHelpers;
      DownloadService.DownloadManagerHelper var4 = (DownloadService.DownloadManagerHelper)var5.get(var6);
      DownloadService.DownloadManagerHelper var7 = var4;
      if (var4 == null) {
         DownloadService.ForegroundNotificationUpdater var8 = this.foregroundNotificationUpdater;
         boolean var1 = true;
         boolean var2;
         if (var8 != null) {
            var2 = true;
         } else {
            var2 = false;
         }

         if (Util.SDK_INT >= 31) {
            var1 = false;
         }

         Scheduler var9;
         if (var2 && var1) {
            var9 = this.getScheduler();
         } else {
            var9 = null;
         }

         DownloadManager var10 = this.getDownloadManager();
         var10.resumeDownloads();
         var7 = new DownloadService.DownloadManagerHelper(this.getApplicationContext(), var10, var2, var9, var6);
         var5.put(var6, var7);
      }

      this.downloadManagerHelper = var7;
      var7.attachService(this);
   }

   public void onDestroy() {
      this.isDestroyed = true;
      ((DownloadService.DownloadManagerHelper)Assertions.checkNotNull(this.downloadManagerHelper)).detachService(this);
      DownloadService.ForegroundNotificationUpdater var1 = this.foregroundNotificationUpdater;
      if (var1 != null) {
         var1.stopPeriodicUpdates();
      }
   }

   public int onStartCommand(Intent var1, int var2, int var3) {
      this.lastStartId = var3;
      this.taskRemoved = false;
      String var5 = null;
      String var6;
      if (var1 != null) {
         var5 = var1.getAction();
         var6 = var1.getStringExtra("content_id");
         boolean var4 = this.startedInForeground;
         boolean var12;
         if (!var1.getBooleanExtra("foreground", false) && !"com.google.android.exoplayer.downloadService.action.RESTART".equals(var5)) {
            var12 = false;
         } else {
            var12 = true;
         }

         this.startedInForeground = var4 | var12;
      } else {
         var6 = null;
      }

      String var7 = var5;
      if (var5 == null) {
         var7 = "com.google.android.exoplayer.downloadService.action.INIT";
      }

      DownloadManager var14 = ((DownloadService.DownloadManagerHelper)Assertions.checkNotNull(this.downloadManagerHelper)).downloadManager;
      var7.hashCode();
      switch (var7) {
         case "com.google.android.exoplayer.downloadService.action.ADD_DOWNLOAD":
            DownloadRequest var15 = (DownloadRequest)((Intent)Assertions.checkNotNull(var1)).getParcelableExtra("download_request");
            if (var15 == null) {
               Log.e("DownloadService", "Ignored ADD_DOWNLOAD: Missing download_request extra");
            } else {
               var14.addDownload(var15, var1.getIntExtra("stop_reason", 0));
            }
            break;
         case "com.google.android.exoplayer.downloadService.action.RESUME_DOWNLOADS":
            var14.resumeDownloads();
         case "com.google.android.exoplayer.downloadService.action.RESTART":
         case "com.google.android.exoplayer.downloadService.action.INIT":
            break;
         case "com.google.android.exoplayer.downloadService.action.REMOVE_ALL_DOWNLOADS":
            var14.removeAllDownloads();
            break;
         case "com.google.android.exoplayer.downloadService.action.SET_REQUIREMENTS":
            Requirements var10 = (Requirements)((Intent)Assertions.checkNotNull(var1)).getParcelableExtra("requirements");
            if (var10 == null) {
               Log.e("DownloadService", "Ignored SET_REQUIREMENTS: Missing requirements extra");
            } else {
               var14.setRequirements(var10);
            }
            break;
         case "com.google.android.exoplayer.downloadService.action.PAUSE_DOWNLOADS":
            var14.pauseDownloads();
            break;
         case "com.google.android.exoplayer.downloadService.action.SET_STOP_REASON":
            if (!((Intent)Assertions.checkNotNull(var1)).hasExtra("stop_reason")) {
               Log.e("DownloadService", "Ignored SET_STOP_REASON: Missing stop_reason extra");
            } else {
               var14.setStopReason(var6, var1.getIntExtra("stop_reason", 0));
            }
            break;
         case "com.google.android.exoplayer.downloadService.action.REMOVE_DOWNLOAD":
            if (var6 == null) {
               Log.e("DownloadService", "Ignored REMOVE_DOWNLOAD: Missing content_id extra");
            } else {
               var14.removeDownload(var6);
            }
            break;
         default:
            String var8 = String.valueOf(var7);
            String var9;
            if (var8.length() != 0) {
               var9 = "Ignored unrecognized action: ".concat(var8);
            } else {
               var9 = new String("Ignored unrecognized action: ");
            }

            Log.e("DownloadService", var9);
      }

      if (Util.SDK_INT >= 26 && this.startedInForeground) {
         DownloadService.ForegroundNotificationUpdater var11 = this.foregroundNotificationUpdater;
         if (var11 != null) {
            var11.showNotificationIfNotAlready();
         }
      }

      this.isStopped = false;
      if (var14.isIdle()) {
         this.onIdle();
      }

      return 1;
   }

   public void onTaskRemoved(Intent var1) {
      this.taskRemoved = true;
   }

   private static final class DownloadManagerHelper implements DownloadManager.Listener {
      private final Context context;
      private final DownloadManager downloadManager;
      private DownloadService downloadService;
      private final boolean foregroundAllowed;
      private Requirements scheduledRequirements;
      private final Scheduler scheduler;
      private final Class<? extends DownloadService> serviceClass;

      private DownloadManagerHelper(Context var1, DownloadManager var2, boolean var3, Scheduler var4, Class<? extends DownloadService> var5) {
         this.context = var1;
         this.downloadManager = var2;
         this.foregroundAllowed = var3;
         this.scheduler = var4;
         this.serviceClass = var5;
         var2.addListener(this);
         this.updateScheduler();
      }

      @RequiresNonNull({"scheduler"})
      private void cancelScheduler() {
         Requirements var1 = new Requirements(0);
         if (this.schedulerNeedsUpdate(var1)) {
            this.scheduler.cancel();
            this.scheduledRequirements = var1;
         }
      }

      private void restartService() {
         if (this.foregroundAllowed) {
            try {
               Intent var1 = DownloadService.getIntent(this.context, this.serviceClass, "com.google.android.exoplayer.downloadService.action.RESTART");
               Util.startForegroundService(this.context, var1);
            } catch (IllegalStateException var3) {
               Log.w("DownloadService", "Failed to restart (foreground launch restriction)");
            }
         } else {
            try {
               Intent var4 = DownloadService.getIntent(this.context, this.serviceClass, "com.google.android.exoplayer.downloadService.action.INIT");
               this.context.startService(var4);
            } catch (IllegalStateException var2) {
               Log.w("DownloadService", "Failed to restart (process is idle)");
            }
         }
      }

      private boolean schedulerNeedsUpdate(Requirements var1) {
         return Util.areEqual(this.scheduledRequirements, var1) ^ true;
      }

      private boolean serviceMayNeedRestart() {
         DownloadService var2 = this.downloadService;
         boolean var1;
         if (var2 != null && !var2.isStopped()) {
            var1 = false;
         } else {
            var1 = true;
         }

         return var1;
      }

      public void attachService(DownloadService var1) {
         boolean var2;
         if (this.downloadService == null) {
            var2 = true;
         } else {
            var2 = false;
         }

         Assertions.checkState(var2);
         this.downloadService = var1;
         if (this.downloadManager.isInitialized()) {
            Util.createHandlerForCurrentOrMainLooper().postAtFrontOfQueue(new DownloadService$DownloadManagerHelper$$ExternalSyntheticLambda0(this, var1));
         }
      }

      public void detachService(DownloadService var1) {
         boolean var2;
         if (this.downloadService == var1) {
            var2 = true;
         } else {
            var2 = false;
         }

         Assertions.checkState(var2);
         this.downloadService = null;
      }

      @Override
      public void onDownloadChanged(DownloadManager var1, Download var2, Exception var3) {
         DownloadService var4 = this.downloadService;
         if (var4 != null) {
            var4.notifyDownloadChanged(var2);
         }

         if (this.serviceMayNeedRestart() && DownloadService.needsStartedService(var2.state)) {
            Log.w("DownloadService", "DownloadService wasn't running. Restarting.");
            this.restartService();
         }
      }

      @Override
      public void onDownloadRemoved(DownloadManager var1, Download var2) {
         DownloadService var3 = this.downloadService;
         if (var3 != null) {
            var3.notifyDownloadRemoved();
         }
      }

      @Override
      public final void onIdle(DownloadManager var1) {
         DownloadService var2 = this.downloadService;
         if (var2 != null) {
            var2.onIdle();
         }
      }

      @Override
      public void onInitialized(DownloadManager var1) {
         DownloadService var2 = this.downloadService;
         if (var2 != null) {
            var2.notifyDownloads(var1.getCurrentDownloads());
         }
      }

      @Override
      public void onRequirementsStateChanged(DownloadManager var1, Requirements var2, int var3) {
         this.updateScheduler();
      }

      @Override
      public void onWaitingForRequirementsChanged(DownloadManager var1, boolean var2) {
         if (!var2 && !var1.getDownloadsPaused() && this.serviceMayNeedRestart()) {
            List var4 = var1.getCurrentDownloads();

            for (int var3 = 0; var3 < var4.size(); var3++) {
               if (((Download)var4.get(var3)).state == 0) {
                  this.restartService();
                  return;
               }
            }
         }
      }

      public boolean updateScheduler() {
         boolean var1 = this.downloadManager.isWaitingForRequirements();
         if (this.scheduler == null) {
            return var1 ^ true;
         } else if (!var1) {
            this.cancelScheduler();
            return true;
         } else {
            Requirements var2 = this.downloadManager.getRequirements();
            if (!this.scheduler.getSupportedRequirements(var2).equals(var2)) {
               this.cancelScheduler();
               return false;
            } else if (!this.schedulerNeedsUpdate(var2)) {
               return true;
            } else {
               String var3 = this.context.getPackageName();
               if (this.scheduler.schedule(var2, var3, "com.google.android.exoplayer.downloadService.action.RESTART")) {
                  this.scheduledRequirements = var2;
                  return true;
               } else {
                  Log.w("DownloadService", "Failed to schedule restart");
                  this.cancelScheduler();
                  return false;
               }
            }
         }
      }
   }

   private final class ForegroundNotificationUpdater {
      private final Handler handler;
      private boolean notificationDisplayed;
      private final int notificationId;
      private boolean periodicUpdatesStarted;
      final DownloadService this$0;
      private final long updateInterval;

      public ForegroundNotificationUpdater(DownloadService var1, int var2, long var3) {
         this.this$0 = var1;
         this.notificationId = var2;
         this.updateInterval = var3;
         this.handler = new Handler(Looper.getMainLooper());
      }

      private void update() {
         DownloadManager var2 = ((DownloadService.DownloadManagerHelper)Assertions.checkNotNull(this.this$0.downloadManagerHelper)).downloadManager;
         List var3 = var2.getCurrentDownloads();
         int var1 = var2.getNotMetRequirements();
         Notification var4 = this.this$0.getForegroundNotification(var3, var1);
         if (!this.notificationDisplayed) {
            this.this$0.startForeground(this.notificationId, var4);
            this.notificationDisplayed = true;
         } else {
            ((NotificationManager)this.this$0.getSystemService("notification")).notify(this.notificationId, var4);
         }

         if (this.periodicUpdatesStarted) {
            this.handler.removeCallbacksAndMessages(null);
            this.handler.postDelayed(new DownloadService$ForegroundNotificationUpdater$$ExternalSyntheticLambda0(this), this.updateInterval);
         }
      }

      public void invalidate() {
         if (this.notificationDisplayed) {
            this.update();
         }
      }

      public void showNotificationIfNotAlready() {
         if (!this.notificationDisplayed) {
            this.update();
         }
      }

      public void startPeriodicUpdates() {
         this.periodicUpdatesStarted = true;
         this.update();
      }

      public void stopPeriodicUpdates() {
         this.periodicUpdatesStarted = false;
         this.handler.removeCallbacksAndMessages(null);
      }
   }
}
