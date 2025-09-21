package com.liulishuo.filedownloader.download;

import com.liulishuo.filedownloader.IThreadPoolMonitor;
import com.liulishuo.filedownloader.connection.FileDownloadConnection;
import com.liulishuo.filedownloader.database.FileDownloadDatabase;
import com.liulishuo.filedownloader.exception.FileDownloadGiveUpRetryException;
import com.liulishuo.filedownloader.exception.FileDownloadHttpException;
import com.liulishuo.filedownloader.exception.FileDownloadNetworkPolicyException;
import com.liulishuo.filedownloader.exception.FileDownloadOutOfSpaceException;
import com.liulishuo.filedownloader.exception.FileDownloadSecurityException;
import com.liulishuo.filedownloader.model.ConnectionModel;
import com.liulishuo.filedownloader.model.FileDownloadHeader;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import com.liulishuo.filedownloader.stream.FileDownloadOutputStream;
import com.liulishuo.filedownloader.util.FileDownloadExecutors;
import com.liulishuo.filedownloader.util.FileDownloadHelper;
import com.liulishuo.filedownloader.util.FileDownloadLog;
import com.liulishuo.filedownloader.util.FileDownloadProperties;
import com.liulishuo.filedownloader.util.FileDownloadUtils;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;

public class DownloadLaunchRunnable implements Runnable, ProcessCallback {
   private static final ThreadPoolExecutor DOWNLOAD_EXECUTOR = FileDownloadExecutors.newFixedThreadPool("ConnectionBlock");
   private static final int HTTP_REQUESTED_RANGE_NOT_SATISFIABLE = 416;
   private static final int TOTAL_VALUE_IN_CHUNKED_RESOURCE = -1;
   private boolean acceptPartial;
   private final AtomicBoolean alive;
   private final FileDownloadDatabase database;
   private final int defaultConnectionCount = 5;
   private final ArrayList<DownloadRunnable> downloadRunnableList;
   private volatile boolean error;
   private volatile Exception errorException;
   private boolean isChunked;
   private final boolean isForceReDownload;
   private boolean isNeedForceDiscardRange = false;
   private boolean isResumeAvailableOnDB;
   private boolean isSingleConnection;
   private boolean isTriedFixRangeNotSatisfiable;
   private final boolean isWifiRequired;
   private long lastCallbackBytes;
   private long lastCallbackTimestamp;
   private long lastUpdateBytes;
   private long lastUpdateTimestamp;
   private final FileDownloadModel model;
   private volatile boolean paused;
   private String redirectedUrl;
   private DownloadRunnable singleDownloadRunnable;
   private final DownloadStatusCallback statusCallback;
   private final boolean supportSeek;
   private final IThreadPoolMonitor threadPoolMonitor;
   private final FileDownloadHeader userRequestHeader;
   int validRetryTimes;

   private DownloadLaunchRunnable(
      DownloadStatusCallback var1,
      FileDownloadModel var2,
      FileDownloadHeader var3,
      IThreadPoolMonitor var4,
      int var5,
      int var6,
      boolean var7,
      boolean var8,
      int var9
   ) {
      this.downloadRunnableList = new ArrayList<>(5);
      this.lastCallbackBytes = 0L;
      this.lastCallbackTimestamp = 0L;
      this.lastUpdateBytes = 0L;
      this.lastUpdateTimestamp = 0L;
      this.alive = new AtomicBoolean(true);
      this.paused = false;
      this.isTriedFixRangeNotSatisfiable = false;
      this.model = var2;
      this.userRequestHeader = var3;
      this.isForceReDownload = var7;
      this.isWifiRequired = var8;
      this.database = CustomComponentHolder.getImpl().getDatabaseInstance();
      this.supportSeek = CustomComponentHolder.getImpl().isSupportSeek();
      this.threadPoolMonitor = var4;
      this.validRetryTimes = var9;
      this.statusCallback = var1;
   }

   private DownloadLaunchRunnable(
      FileDownloadModel var1, FileDownloadHeader var2, IThreadPoolMonitor var3, int var4, int var5, boolean var6, boolean var7, int var8
   ) {
      this.downloadRunnableList = new ArrayList<>(5);
      this.lastCallbackBytes = 0L;
      this.lastCallbackTimestamp = 0L;
      this.lastUpdateBytes = 0L;
      this.lastUpdateTimestamp = 0L;
      this.alive = new AtomicBoolean(true);
      this.paused = false;
      this.isTriedFixRangeNotSatisfiable = false;
      this.model = var1;
      this.userRequestHeader = var2;
      this.isForceReDownload = var6;
      this.isWifiRequired = var7;
      this.database = CustomComponentHolder.getImpl().getDatabaseInstance();
      this.supportSeek = CustomComponentHolder.getImpl().isSupportSeek();
      this.threadPoolMonitor = var3;
      this.validRetryTimes = var8;
      this.statusCallback = new DownloadStatusCallback(var1, var8, var4, var5);
   }

   private int calcConnectionCount(long var1) {
      if (this.isMultiConnectionAvailable()) {
         return this.isResumeAvailableOnDB
            ? this.model.getConnectionCount()
            : CustomComponentHolder.getImpl().determineConnectionCount(this.model.getId(), this.model.getUrl(), this.model.getPath(), var1);
      } else {
         return 1;
      }
   }

   private void checkupAfterGetFilename() throws DownloadLaunchRunnable.RetryDirectly, DownloadLaunchRunnable.DiscardSafely {
      int var2 = this.model.getId();
      if (this.model.isPathAsDirectory()) {
         String var5 = this.model.getTargetFilePath();
         int var1 = FileDownloadUtils.generateId(this.model.getUrl(), var5);
         if (FileDownloadHelper.inspectAndInflowDownloaded(var2, var5, this.isForceReDownload, false)) {
            this.database.remove(var2);
            this.database.removeConnections(var2);
            throw new DownloadLaunchRunnable.DiscardSafely(this);
         }

         FileDownloadModel var4 = this.database.find(var1);
         if (var4 != null) {
            if (FileDownloadHelper.inspectAndInflowDownloading(var2, var4, this.threadPoolMonitor, false)) {
               this.database.remove(var2);
               this.database.removeConnections(var2);
               throw new DownloadLaunchRunnable.DiscardSafely(this);
            }

            List var3 = this.database.findConnectionModel(var1);
            this.database.remove(var1);
            this.database.removeConnections(var1);
            FileDownloadUtils.deleteTargetFile(this.model.getTargetFilePath());
            if (FileDownloadUtils.isBreakpointAvailable(var1, var4)) {
               this.model.setSoFar(var4.getSoFar());
               this.model.setTotal(var4.getTotal());
               this.model.setETag(var4.getETag());
               this.model.setConnectionCount(var4.getConnectionCount());
               this.database.update(this.model);
               if (var3 != null) {
                  for (ConnectionModel var7 : var3) {
                     var7.setId(var2);
                     this.database.insertConnectionModel(var7);
                  }
               }

               throw new DownloadLaunchRunnable.RetryDirectly(this);
            }
         }

         if (FileDownloadHelper.inspectAndInflowConflictPath(var2, this.model.getSoFar(), this.model.getTempFilePath(), var5, this.threadPoolMonitor)) {
            this.database.remove(var2);
            this.database.removeConnections(var2);
            throw new DownloadLaunchRunnable.DiscardSafely(this);
         }
      }
   }

   private void checkupBeforeConnect() throws FileDownloadGiveUpRetryException {
      if (this.isWifiRequired && !FileDownloadUtils.checkPermission("android.permission.ACCESS_NETWORK_STATE")) {
         throw new FileDownloadGiveUpRetryException(
            FileDownloadUtils.formatString(
               "Task[%d] can't start the download runnable, because this task require wifi, but user application nor current process has %s, so we can't check whether the network type connection.",
               this.model.getId(),
               "android.permission.ACCESS_NETWORK_STATE"
            )
         );
      } else if (this.isWifiRequired && FileDownloadUtils.isNetworkNotOnWifiType()) {
         throw new FileDownloadNetworkPolicyException();
      }
   }

   static DownloadLaunchRunnable createForTest(
      DownloadStatusCallback var0,
      FileDownloadModel var1,
      FileDownloadHeader var2,
      IThreadPoolMonitor var3,
      int var4,
      int var5,
      boolean var6,
      boolean var7,
      int var8
   ) {
      return new DownloadLaunchRunnable(var0, var1, var2, var3, var4, var5, var6, var7, var8);
   }

   private int determineConnectionCount() {
      return 5;
   }

   private void fetchWithMultipleConnection(List<ConnectionModel> var1, long var2) throws InterruptedException {
      int var4 = this.model.getId();
      String var11 = this.model.getETag();
      String var10 = this.redirectedUrl;
      if (var10 == null) {
         var10 = this.model.getUrl();
      }

      String var12 = this.model.getTempFilePath();
      if (FileDownloadLog.NEED_LOG) {
         FileDownloadLog.d(this, "fetch data with multiple connection(count: [%d]) for task[%d] totalLength[%d]", var1.size(), var4, var2);
      }

      boolean var9 = this.isResumeAvailableOnDB;
      Iterator var14 = var1.iterator();
      long var5 = 0L;

      while (var14.hasNext()) {
         ConnectionModel var13 = (ConnectionModel)var14.next();
         long var7;
         if (var13.getEndOffset() == -1L) {
            var7 = var2 - var13.getCurrentOffset();
         } else {
            var7 = var13.getEndOffset() - var13.getCurrentOffset() + 1L;
         }

         var5 += var13.getCurrentOffset() - var13.getStartOffset();
         if (var7 == 0L) {
            if (FileDownloadLog.NEED_LOG) {
               FileDownloadLog.d(this, "pass connection[%d-%d], because it has been completed", var13.getId(), var13.getIndex());
            }
         } else {
            DownloadRunnable.Builder var17 = new DownloadRunnable.Builder();
            ConnectionProfile var15 = ConnectionProfile.ConnectionProfileBuild.buildConnectionProfile(
               var13.getStartOffset(), var13.getCurrentOffset(), var13.getEndOffset(), var7
            );
            DownloadRunnable.Builder var16 = var17.setId(var4).setConnectionIndex(var13.getIndex()).setCallback(this).setUrl(var10);
            String var18;
            if (var9) {
               var18 = var11;
            } else {
               var18 = null;
            }

            DownloadRunnable var19 = var16.setEtag(var18)
               .setHeader(this.userRequestHeader)
               .setWifiRequired(this.isWifiRequired)
               .setConnectionModel(var15)
               .setPath(var12)
               .build();
            if (FileDownloadLog.NEED_LOG) {
               FileDownloadLog.d(this, "enable multiple connection: %s", var13);
            }

            if (var19 == null) {
               throw new IllegalArgumentException("the download runnable must not be null!");
            }

            this.downloadRunnableList.add(var19);
         }
      }

      if (var5 != this.model.getSoFar()) {
         FileDownloadLog.w(this, "correct the sofar[%d] from connection table[%d]", this.model.getSoFar(), var5);
         this.model.setSoFar(var5);
      }

      ArrayList var20 = new ArrayList(this.downloadRunnableList.size());

      for (DownloadRunnable var23 : this.downloadRunnableList) {
         if (this.paused) {
            var23.pause();
         } else {
            var20.add(Executors.callable(var23));
         }
      }

      if (this.paused) {
         this.model.setStatus((byte)-2);
      } else {
         var1 = DOWNLOAD_EXECUTOR.invokeAll(var20);
         if (FileDownloadLog.NEED_LOG) {
            for (Future var24 : var1) {
               FileDownloadLog.d(this, "finish sub-task for [%d] %B %B", var4, var24.isDone(), var24.isCancelled());
            }
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void handlePreAllocate(long var1, String var3) throws IOException, IllegalAccessException {
      FileDownloadOutputStream var10;
      Throwable var10000;
      label619: {
         FileDownloadOutputStream var12;
         var12 = null;
         var10 = null;
         label615:
         if (var1 != -1L) {
            FileDownloadOutputStream var11;
            try {
               var11 = FileDownloadUtils.createOutputStream(this.model.getTempFilePath());
            } catch (Throwable var121) {
               var10000 = var121;
               boolean var10001 = false;
               break label619;
            }

            var10 = var11;

            try {
               var125 = new File;
            } catch (Throwable var120) {
               var10000 = var120;
               boolean var126 = false;
               break label619;
            }

            var10 = var11;

            try {
               var125./* $VF: Unable to resugar constructor */<init>(var3);
            } catch (Throwable var119) {
               var10000 = var119;
               boolean var127 = false;
               break label619;
            }

            var10 = var11;

            long var8;
            try {
               var8 = var125.length();
            } catch (Throwable var118) {
               var10000 = var118;
               boolean var128 = false;
               break label619;
            }

            long var6 = var1 - var8;
            var10 = var11;

            long var4;
            try {
               var4 = FileDownloadUtils.getFreeSpaceBytes(var3);
            } catch (Throwable var117) {
               var10000 = var117;
               boolean var129 = false;
               break label619;
            }

            if (var4 < var6) {
               var10 = var11;

               try {
                  var123 = new FileDownloadOutOfSpaceException;
               } catch (Throwable var115) {
                  var10000 = var115;
                  boolean var132 = false;
                  break label619;
               }

               var10 = var11;

               try {
                  var123./* $VF: Unable to resugar constructor */<init>(var4, var6, var8);
               } catch (Throwable var114) {
                  var10000 = var114;
                  boolean var133 = false;
                  break label619;
               }

               var10 = var11;

               try {
                  throw var123;
               } catch (Throwable var113) {
                  var10000 = var113;
                  boolean var134 = false;
                  break label619;
               }
            }

            var10 = var11;
            var12 = var11;

            try {
               if (FileDownloadProperties.getImpl().fileNonPreAllocation) {
                  break label615;
               }
            } catch (Throwable var122) {
               var10000 = var122;
               boolean var130 = false;
               break label619;
            }

            var10 = var11;

            try {
               var11.setLength(var1);
            } catch (Throwable var116) {
               var10000 = var116;
               boolean var131 = false;
               break label619;
            }

            var12 = var11;
         }

         if (var12 != null) {
            var12.close();
         }

         return;
      }

      Throwable var124 = var10000;
      if (var10 != null) {
         var10.close();
      }

      throw var124;
   }

   private void handleTrialConnectResult(Map<String, List<String>> var1, ConnectTask var2, FileDownloadConnection var3) throws IOException, DownloadLaunchRunnable.RetryDirectly, IllegalArgumentException, FileDownloadSecurityException {
      int var6 = this.model.getId();
      int var7 = var3.getResponseCode();
      this.acceptPartial = FileDownloadUtils.isAcceptRange(var7, var3);
      boolean var4;
      if (var7 != 200 && var7 != 201 && var7 != 0) {
         var4 = false;
      } else {
         var4 = true;
      }

      boolean var5;
      long var8;
      String var11;
      String var12;
      label108: {
         var8 = FileDownloadUtils.findInstanceLengthForTrial(var3);
         var12 = this.model.getETag();
         var11 = FileDownloadUtils.findEtag(var6, var3);
         label81:
         if (var7 != 412 && (var12 == null || var12.equals(var11) || !var4 && !this.acceptPartial) && (var7 != 201 || !var2.isRangeNotFromBeginning())) {
            if (var7 == 416) {
               if (this.acceptPartial && var8 >= 0L) {
                  FileDownloadLog.w(this, "get 416 but the Content-Range is returned, no need to retry");
               } else {
                  if (this.model.getSoFar() > 0L) {
                     FileDownloadLog.w(this, "get 416, precondition failed and just retry");
                     break label81;
                  }

                  if (!this.isNeedForceDiscardRange) {
                     this.isNeedForceDiscardRange = true;
                     FileDownloadLog.w(this, "get 416, precondition failed and need to retry with discarding range");
                     break label81;
                  }
               }
            }

            var5 = false;
            break label108;
         }

         var5 = true;
      }

      if (var5) {
         if (this.isResumeAvailableOnDB) {
            FileDownloadLog.w(
               this, "there is precondition failed on this request[%d] with old etag[%s]、new etag[%s]、response code is %d", var6, var12, var11, var7
            );
         }

         this.database.removeConnections(this.model.getId());
         FileDownloadUtils.deleteTaskFiles(this.model.getTargetFilePath(), this.model.getTempFilePath());
         this.isResumeAvailableOnDB = false;
         String var14 = var11;
         if (var12 != null) {
            var14 = var11;
            if (var12.equals(var11)) {
               FileDownloadLog.w(
                  this,
                  "the old etag[%s] is the same to the new etag[%s], but the response status code is %d not Partial(206), so wo have to start this task from very beginning for task[%d]!",
                  var12,
                  var11,
                  var7,
                  var6
               );
               var14 = null;
            }
         }

         this.model.setSoFar(0L);
         this.model.setTotal(0L);
         this.model.setETag(var14);
         this.model.resetConnectionCount();
         this.database.updateOldEtagOverdue(var6, this.model.getETag(), this.model.getSoFar(), this.model.getTotal(), this.model.getConnectionCount());
         throw new DownloadLaunchRunnable.RetryDirectly(this);
      } else {
         this.redirectedUrl = var2.getFinalRedirectedUrl();
         if (!this.acceptPartial && !var4) {
            throw new FileDownloadHttpException(var7, var1, var3.getResponseHeaderFields());
         } else {
            String var13;
            if (this.model.isPathAsDirectory()) {
               var13 = FileDownloadUtils.findFilename(var3, this.model.getUrl());
            } else {
               var13 = null;
            }

            boolean var10;
            if (var8 == -1L) {
               var10 = true;
            } else {
               var10 = false;
            }

            this.isChunked = var10;
            DownloadStatusCallback var15 = this.statusCallback;
            if (this.isResumeAvailableOnDB && this.acceptPartial) {
               var10 = true;
            } else {
               var10 = false;
            }

            var15.onConnected(var10, var8, var11, var13);
         }
      }
   }

   private boolean isMultiConnectionAvailable() {
      boolean var1 = this.isResumeAvailableOnDB;
      boolean var2 = false;
      if (var1 && this.model.getConnectionCount() <= 1) {
         return false;
      } else {
         var1 = var2;
         if (this.acceptPartial) {
            var1 = var2;
            if (this.supportSeek) {
               var1 = var2;
               if (!this.isChunked) {
                  var1 = true;
               }
            }
         }

         return var1;
      }
   }

   private void realDownloadWithMultiConnectionFromBeginning(long var1, int var3) throws InterruptedException {
      long var10 = var1 / (long)var3;
      int var5 = this.model.getId();
      ArrayList var12 = new ArrayList();
      long var6 = 0L;

      for (int var4 = 0; var4 < var3; var4++) {
         long var8;
         if (var4 == var3 - 1) {
            var8 = -1L;
         } else {
            var8 = var6 + var10 - 1L;
         }

         ConnectionModel var13 = new ConnectionModel();
         var13.setId(var5);
         var13.setIndex(var4);
         var13.setStartOffset(var6);
         var13.setCurrentOffset(var6);
         var13.setEndOffset(var8);
         var12.add(var13);
         this.database.insertConnectionModel(var13);
         var6 += var10;
      }

      this.model.setConnectionCount(var3);
      this.database.updateConnectionCount(var5, var3);
      this.fetchWithMultipleConnection(var12, var1);
   }

   private void realDownloadWithMultiConnectionFromResume(int var1, List<ConnectionModel> var2) throws InterruptedException {
      if (var1 > 1 && var2.size() == var1) {
         this.fetchWithMultipleConnection(var2, this.model.getTotal());
      } else {
         throw new IllegalArgumentException();
      }
   }

   private void realDownloadWithSingleConnection(long var1) throws IOException, IllegalAccessException {
      ConnectionProfile var3;
      if (!this.acceptPartial) {
         this.model.setSoFar(0L);
         var3 = ConnectionProfile.ConnectionProfileBuild.buildBeginToEndConnectionProfile(var1);
      } else {
         var3 = ConnectionProfile.ConnectionProfileBuild.buildToEndConnectionProfile(this.model.getSoFar(), this.model.getSoFar(), var1 - this.model.getSoFar());
      }

      this.singleDownloadRunnable = new DownloadRunnable.Builder()
         .setId(this.model.getId())
         .setConnectionIndex(-1)
         .setCallback(this)
         .setUrl(this.model.getUrl())
         .setEtag(this.model.getETag())
         .setHeader(this.userRequestHeader)
         .setWifiRequired(this.isWifiRequired)
         .setConnectionModel(var3)
         .setPath(this.model.getTempFilePath())
         .build();
      this.model.setConnectionCount(1);
      this.database.updateConnectionCount(this.model.getId(), 1);
      if (this.paused) {
         this.model.setStatus((byte)-2);
         this.singleDownloadRunnable.pause();
      } else {
         this.singleDownloadRunnable.run();
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void trialConnect() throws IOException, DownloadLaunchRunnable.RetryDirectly, IllegalAccessException, FileDownloadSecurityException {
      Object var3 = null;
      FileDownloadConnection var1 = (FileDownloadConnection)var3;

      FileDownloadConnection var77;
      label460: {
         Throwable var10000;
         label461: {
            label462: {
               label463: {
                  try {
                     if (!this.isNeedForceDiscardRange) {
                        break label463;
                     }
                  } catch (Throwable var76) {
                     var10000 = var76;
                     boolean var10001 = false;
                     break label461;
                  }

                  var1 = (FileDownloadConnection)var3;

                  try {
                     var2 = ConnectionProfile.ConnectionProfileBuild.buildTrialConnectionProfileNoRange();
                     break label462;
                  } catch (Throwable var75) {
                     var10000 = var75;
                     boolean var80 = false;
                     break label461;
                  }
               }

               var1 = (FileDownloadConnection)var3;

               try {
                  var2 = ConnectionProfile.ConnectionProfileBuild.buildTrialConnectionProfile();
               } catch (Throwable var74) {
                  var10000 = var74;
                  boolean var81 = false;
                  break label461;
               }
            }

            var1 = (FileDownloadConnection)var3;

            ConnectTask.Builder var4;
            try {
               var4 = new ConnectTask.Builder;
            } catch (Throwable var73) {
               var10000 = var73;
               boolean var82 = false;
               break label461;
            }

            var1 = (FileDownloadConnection)var3;

            try {
               var4./* $VF: Unable to resugar constructor */<init>();
            } catch (Throwable var72) {
               var10000 = var72;
               boolean var83 = false;
               break label461;
            }

            var1 = (FileDownloadConnection)var3;

            try {
               var79 = var4.setDownloadId(this.model.getId())
                  .setUrl(this.model.getUrl())
                  .setEtag(this.model.getETag())
                  .setHeader(this.userRequestHeader)
                  .setConnectionProfile(var2)
                  .build();
            } catch (Throwable var71) {
               var10000 = var71;
               boolean var84 = false;
               break label461;
            }

            var1 = (FileDownloadConnection)var3;

            try {
               var77 = var79.connect();
            } catch (Throwable var70) {
               var10000 = var70;
               boolean var85 = false;
               break label461;
            }

            var1 = var77;

            label426:
            try {
               this.handleTrialConnectResult(var79.getRequestHeader(), var79, var77);
               break label460;
            } catch (Throwable var69) {
               var10000 = var69;
               boolean var86 = false;
               break label426;
            }
         }

         Throwable var78 = var10000;
         if (var1 != null) {
            var1.ending();
         }

         throw var78;
      }

      if (var77 != null) {
         var77.ending();
      }
   }

   public int getId() {
      return this.model.getId();
   }

   public String getTempFilePath() {
      return this.model.getTempFilePath();
   }

   void inspectTaskModelResumeAvailableOnDB(List<ConnectionModel> var1) {
      int var3 = this.model.getConnectionCount();
      String var8 = this.model.getTempFilePath();
      String var7 = this.model.getTargetFilePath();
      boolean var6 = false;
      boolean var2;
      if (var3 > 1) {
         var2 = true;
      } else {
         var2 = false;
      }

      long var4;
      label42: {
         if (!this.isNeedForceDiscardRange && (!var2 || this.supportSeek) && FileDownloadUtils.isBreakpointAvailable(this.model.getId(), this.model)) {
            if (!this.supportSeek) {
               var4 = new File(var8).length();
               break label42;
            }

            if (!var2) {
               var4 = this.model.getSoFar();
               break label42;
            }

            if (var3 == var1.size()) {
               var4 = ConnectionModel.getTotalOffset(var1);
               break label42;
            }
         }

         var4 = 0L;
      }

      this.model.setSoFar(var4);
      if (var4 > 0L) {
         var6 = true;
      }

      this.isResumeAvailableOnDB = var6;
      if (!var6) {
         this.database.removeConnections(this.model.getId());
         FileDownloadUtils.deleteTaskFiles(var7, var8);
      }
   }

   public boolean isAlive() {
      boolean var1;
      if (!this.alive.get() && !this.statusCallback.isAlive()) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   @Override
   public boolean isRetry(Exception var1) {
      boolean var4 = var1 instanceof FileDownloadHttpException;
      boolean var3 = true;
      if (var4) {
         int var2 = ((FileDownloadHttpException)var1).getCode();
         if (this.isSingleConnection && var2 == 416 && !this.isTriedFixRangeNotSatisfiable) {
            FileDownloadUtils.deleteTaskFiles(this.model.getTargetFilePath(), this.model.getTempFilePath());
            this.isTriedFixRangeNotSatisfiable = true;
            return true;
         }
      }

      if (this.validRetryTimes <= 0 || var1 instanceof FileDownloadGiveUpRetryException) {
         var3 = false;
      }

      return var3;
   }

   @Override
   public void onCompleted(DownloadRunnable param1, long param2, long param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield com/liulishuo/filedownloader/download/DownloadLaunchRunnable.paused Z
      // 04: ifeq 26
      // 07: getstatic com/liulishuo/filedownloader/util/FileDownloadLog.NEED_LOG Z
      // 0a: ifeq 25
      // 0d: aload 0
      // 0e: ldc_w "the task[%d] has already been paused, so pass the completed callback"
      // 11: bipush 1
      // 12: anewarray 4
      // 15: dup
      // 16: bipush 0
      // 17: aload 0
      // 18: getfield com/liulishuo/filedownloader/download/DownloadLaunchRunnable.model Lcom/liulishuo/filedownloader/model/FileDownloadModel;
      // 1b: invokevirtual com/liulishuo/filedownloader/model/FileDownloadModel.getId ()I
      // 1e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 21: aastore
      // 22: invokestatic com/liulishuo/filedownloader/util/FileDownloadLog.d (Ljava/lang/Object;Ljava/lang/String;[Ljava/lang/Object;)V
      // 25: return
      // 26: aload 1
      // 27: getfield com/liulishuo/filedownloader/download/DownloadRunnable.connectionIndex I
      // 2a: istore 6
      // 2c: getstatic com/liulishuo/filedownloader/util/FileDownloadLog.NEED_LOG Z
      // 2f: ifeq 61
      // 32: aload 0
      // 33: ldc_w "the connection has been completed(%d): [%d, %d)  %d"
      // 36: bipush 4
      // 37: anewarray 4
      // 3a: dup
      // 3b: bipush 0
      // 3c: iload 6
      // 3e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 41: aastore
      // 42: dup
      // 43: bipush 1
      // 44: lload 2
      // 45: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 48: aastore
      // 49: dup
      // 4a: bipush 2
      // 4b: lload 4
      // 4d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 50: aastore
      // 51: dup
      // 52: bipush 3
      // 53: aload 0
      // 54: getfield com/liulishuo/filedownloader/download/DownloadLaunchRunnable.model Lcom/liulishuo/filedownloader/model/FileDownloadModel;
      // 57: invokevirtual com/liulishuo/filedownloader/model/FileDownloadModel.getTotal ()J
      // 5a: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5d: aastore
      // 5e: invokestatic com/liulishuo/filedownloader/util/FileDownloadLog.d (Ljava/lang/Object;Ljava/lang/String;[Ljava/lang/Object;)V
      // 61: aload 0
      // 62: getfield com/liulishuo/filedownloader/download/DownloadLaunchRunnable.isSingleConnection Z
      // 65: ifeq b2
      // 68: lload 2
      // 69: lconst_0
      // 6a: lcmp
      // 6b: ifeq c7
      // 6e: lload 4
      // 70: aload 0
      // 71: getfield com/liulishuo/filedownloader/download/DownloadLaunchRunnable.model Lcom/liulishuo/filedownloader/model/FileDownloadModel;
      // 74: invokevirtual com/liulishuo/filedownloader/model/FileDownloadModel.getTotal ()J
      // 77: lcmp
      // 78: ifeq c7
      // 7b: aload 0
      // 7c: ldc_w "the single task not completed corrected(%d, %d != %d) for task(%d)"
      // 7f: bipush 4
      // 80: anewarray 4
      // 83: dup
      // 84: bipush 0
      // 85: lload 2
      // 86: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 89: aastore
      // 8a: dup
      // 8b: bipush 1
      // 8c: lload 4
      // 8e: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 91: aastore
      // 92: dup
      // 93: bipush 2
      // 94: aload 0
      // 95: getfield com/liulishuo/filedownloader/download/DownloadLaunchRunnable.model Lcom/liulishuo/filedownloader/model/FileDownloadModel;
      // 98: invokevirtual com/liulishuo/filedownloader/model/FileDownloadModel.getTotal ()J
      // 9b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 9e: aastore
      // 9f: dup
      // a0: bipush 3
      // a1: aload 0
      // a2: getfield com/liulishuo/filedownloader/download/DownloadLaunchRunnable.model Lcom/liulishuo/filedownloader/model/FileDownloadModel;
      // a5: invokevirtual com/liulishuo/filedownloader/model/FileDownloadModel.getId ()I
      // a8: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // ab: aastore
      // ac: invokestatic com/liulishuo/filedownloader/util/FileDownloadLog.e (Ljava/lang/Object;Ljava/lang/String;[Ljava/lang/Object;)V
      // af: goto c7
      // b2: aload 0
      // b3: getfield com/liulishuo/filedownloader/download/DownloadLaunchRunnable.downloadRunnableList Ljava/util/ArrayList;
      // b6: astore 7
      // b8: aload 7
      // ba: monitorenter
      // bb: aload 0
      // bc: getfield com/liulishuo/filedownloader/download/DownloadLaunchRunnable.downloadRunnableList Ljava/util/ArrayList;
      // bf: aload 1
      // c0: invokevirtual java/util/ArrayList.remove (Ljava/lang/Object;)Z
      // c3: pop
      // c4: aload 7
      // c6: monitorexit
      // c7: return
      // c8: astore 1
      // c9: aload 7
      // cb: monitorexit
      // cc: aload 1
      // cd: athrow
   }

   @Override
   public void onError(Exception var1) {
      this.error = true;
      this.errorException = var1;
      if (this.paused) {
         if (FileDownloadLog.NEED_LOG) {
            FileDownloadLog.d(this, "the task[%d] has already been paused, so pass the error callback", this.model.getId());
         }
      } else {
         for (DownloadRunnable var2 : (ArrayList)this.downloadRunnableList.clone()) {
            if (var2 != null) {
               var2.discard();
            }
         }
      }
   }

   @Override
   public void onProgress(long var1) {
      if (!this.paused) {
         this.statusCallback.onProgress(var1);
      }
   }

   @Override
   public void onRetry(Exception var1) {
      if (this.paused) {
         if (FileDownloadLog.NEED_LOG) {
            FileDownloadLog.d(this, "the task[%d] has already been paused, so pass the retry callback", this.model.getId());
         }
      } else {
         int var3 = this.validRetryTimes;
         int var2 = var3 - 1;
         this.validRetryTimes = var2;
         if (var3 < 0) {
            FileDownloadLog.e(this, "valid retry times is less than 0(%d) for download task(%d)", var2, this.model.getId());
         }

         this.statusCallback.onRetry(var1, this.validRetryTimes);
      }
   }

   public void pause() {
      this.paused = true;
      DownloadRunnable var1 = this.singleDownloadRunnable;
      if (var1 != null) {
         var1.pause();
      }

      for (DownloadRunnable var2 : (ArrayList)this.downloadRunnableList.clone()) {
         if (var2 != null) {
            var2.pause();
         }
      }
   }

   public void pending() {
      this.inspectTaskModelResumeAvailableOnDB(this.database.findConnectionModel(this.model.getId()));
      this.statusCallback.onPending();
   }

   @Override
   public void run() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: bipush 10
      // 002: invokestatic android/os/Process.setThreadPriority (I)V
      // 005: aload 0
      // 006: getfield com/liulishuo/filedownloader/download/DownloadLaunchRunnable.model Lcom/liulishuo/filedownloader/model/FileDownloadModel;
      // 009: invokevirtual com/liulishuo/filedownloader/model/FileDownloadModel.getStatus ()B
      // 00c: istore 1
      // 00d: iload 1
      // 00e: bipush 1
      // 00f: if_icmpeq 0c5
      // 012: aload 0
      // 013: getfield com/liulishuo/filedownloader/download/DownloadLaunchRunnable.model Lcom/liulishuo/filedownloader/model/FileDownloadModel;
      // 016: invokevirtual com/liulishuo/filedownloader/model/FileDownloadModel.getStatus ()B
      // 019: bipush -2
      // 01b: if_icmpne 03f
      // 01e: getstatic com/liulishuo/filedownloader/util/FileDownloadLog.NEED_LOG Z
      // 021: ifeq 07a
      // 024: aload 0
      // 025: ldc_w "High concurrent cause, start runnable but already paused %d"
      // 028: bipush 1
      // 029: anewarray 4
      // 02c: dup
      // 02d: bipush 0
      // 02e: aload 0
      // 02f: getfield com/liulishuo/filedownloader/download/DownloadLaunchRunnable.model Lcom/liulishuo/filedownloader/model/FileDownloadModel;
      // 032: invokevirtual com/liulishuo/filedownloader/model/FileDownloadModel.getId ()I
      // 035: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 038: aastore
      // 039: invokestatic com/liulishuo/filedownloader/util/FileDownloadLog.d (Ljava/lang/Object;Ljava/lang/String;[Ljava/lang/Object;)V
      // 03c: goto 07a
      // 03f: new java/lang/RuntimeException
      // 042: astore 5
      // 044: aload 5
      // 046: ldc_w "Task[%d] can't start the download runnable, because its status is %d not %d"
      // 049: bipush 3
      // 04a: anewarray 4
      // 04d: dup
      // 04e: bipush 0
      // 04f: aload 0
      // 050: getfield com/liulishuo/filedownloader/download/DownloadLaunchRunnable.model Lcom/liulishuo/filedownloader/model/FileDownloadModel;
      // 053: invokevirtual com/liulishuo/filedownloader/model/FileDownloadModel.getId ()I
      // 056: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 059: aastore
      // 05a: dup
      // 05b: bipush 1
      // 05c: aload 0
      // 05d: getfield com/liulishuo/filedownloader/download/DownloadLaunchRunnable.model Lcom/liulishuo/filedownloader/model/FileDownloadModel;
      // 060: invokevirtual com/liulishuo/filedownloader/model/FileDownloadModel.getStatus ()B
      // 063: invokestatic java/lang/Byte.valueOf (B)Ljava/lang/Byte;
      // 066: aastore
      // 067: dup
      // 068: bipush 2
      // 069: bipush 1
      // 06a: invokestatic java/lang/Byte.valueOf (B)Ljava/lang/Byte;
      // 06d: aastore
      // 06e: invokestatic com/liulishuo/filedownloader/util/FileDownloadUtils.formatString (Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
      // 071: invokespecial java/lang/RuntimeException.<init> (Ljava/lang/String;)V
      // 074: aload 0
      // 075: aload 5
      // 077: invokevirtual com/liulishuo/filedownloader/download/DownloadLaunchRunnable.onError (Ljava/lang/Exception;)V
      // 07a: aload 0
      // 07b: getfield com/liulishuo/filedownloader/download/DownloadLaunchRunnable.statusCallback Lcom/liulishuo/filedownloader/download/DownloadStatusCallback;
      // 07e: invokevirtual com/liulishuo/filedownloader/download/DownloadStatusCallback.discardAllMessage ()V
      // 081: aload 0
      // 082: getfield com/liulishuo/filedownloader/download/DownloadLaunchRunnable.paused Z
      // 085: ifeq 092
      // 088: aload 0
      // 089: getfield com/liulishuo/filedownloader/download/DownloadLaunchRunnable.statusCallback Lcom/liulishuo/filedownloader/download/DownloadStatusCallback;
      // 08c: invokevirtual com/liulishuo/filedownloader/download/DownloadStatusCallback.onPausedDirectly ()V
      // 08f: goto 0bc
      // 092: aload 0
      // 093: getfield com/liulishuo/filedownloader/download/DownloadLaunchRunnable.error Z
      // 096: ifeq 0a7
      // 099: aload 0
      // 09a: getfield com/liulishuo/filedownloader/download/DownloadLaunchRunnable.statusCallback Lcom/liulishuo/filedownloader/download/DownloadStatusCallback;
      // 09d: aload 0
      // 09e: getfield com/liulishuo/filedownloader/download/DownloadLaunchRunnable.errorException Ljava/lang/Exception;
      // 0a1: invokevirtual com/liulishuo/filedownloader/download/DownloadStatusCallback.onErrorDirectly (Ljava/lang/Exception;)V
      // 0a4: goto 0bc
      // 0a7: aload 0
      // 0a8: getfield com/liulishuo/filedownloader/download/DownloadLaunchRunnable.statusCallback Lcom/liulishuo/filedownloader/download/DownloadStatusCallback;
      // 0ab: invokevirtual com/liulishuo/filedownloader/download/DownloadStatusCallback.onCompletedDirectly ()V
      // 0ae: goto 0bc
      // 0b1: astore 5
      // 0b3: aload 0
      // 0b4: getfield com/liulishuo/filedownloader/download/DownloadLaunchRunnable.statusCallback Lcom/liulishuo/filedownloader/download/DownloadStatusCallback;
      // 0b7: aload 5
      // 0b9: invokevirtual com/liulishuo/filedownloader/download/DownloadStatusCallback.onErrorDirectly (Ljava/lang/Exception;)V
      // 0bc: aload 0
      // 0bd: getfield com/liulishuo/filedownloader/download/DownloadLaunchRunnable.alive Ljava/util/concurrent/atomic/AtomicBoolean;
      // 0c0: bipush 0
      // 0c1: invokevirtual java/util/concurrent/atomic/AtomicBoolean.set (Z)V
      // 0c4: return
      // 0c5: aload 0
      // 0c6: getfield com/liulishuo/filedownloader/download/DownloadLaunchRunnable.paused Z
      // 0c9: ifne 0d3
      // 0cc: aload 0
      // 0cd: getfield com/liulishuo/filedownloader/download/DownloadLaunchRunnable.statusCallback Lcom/liulishuo/filedownloader/download/DownloadStatusCallback;
      // 0d0: invokevirtual com/liulishuo/filedownloader/download/DownloadStatusCallback.onStartThread ()V
      // 0d3: aload 0
      // 0d4: getfield com/liulishuo/filedownloader/download/DownloadLaunchRunnable.paused Z
      // 0d7: ifeq 122
      // 0da: getstatic com/liulishuo/filedownloader/util/FileDownloadLog.NEED_LOG Z
      // 0dd: ifeq 0f8
      // 0e0: aload 0
      // 0e1: ldc_w "High concurrent cause, start runnable but already paused %d"
      // 0e4: bipush 1
      // 0e5: anewarray 4
      // 0e8: dup
      // 0e9: bipush 0
      // 0ea: aload 0
      // 0eb: getfield com/liulishuo/filedownloader/download/DownloadLaunchRunnable.model Lcom/liulishuo/filedownloader/model/FileDownloadModel;
      // 0ee: invokevirtual com/liulishuo/filedownloader/model/FileDownloadModel.getId ()I
      // 0f1: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0f4: aastore
      // 0f5: invokestatic com/liulishuo/filedownloader/util/FileDownloadLog.d (Ljava/lang/Object;Ljava/lang/String;[Ljava/lang/Object;)V
      // 0f8: aload 0
      // 0f9: getfield com/liulishuo/filedownloader/download/DownloadLaunchRunnable.statusCallback Lcom/liulishuo/filedownloader/download/DownloadStatusCallback;
      // 0fc: invokevirtual com/liulishuo/filedownloader/download/DownloadStatusCallback.discardAllMessage ()V
      // 0ff: aload 0
      // 100: getfield com/liulishuo/filedownloader/download/DownloadLaunchRunnable.paused Z
      // 103: ifeq 109
      // 106: goto 088
      // 109: aload 0
      // 10a: getfield com/liulishuo/filedownloader/download/DownloadLaunchRunnable.error Z
      // 10d: ifeq 113
      // 110: goto 099
      // 113: aload 0
      // 114: getfield com/liulishuo/filedownloader/download/DownloadLaunchRunnable.statusCallback Lcom/liulishuo/filedownloader/download/DownloadStatusCallback;
      // 117: invokevirtual com/liulishuo/filedownloader/download/DownloadStatusCallback.onCompletedDirectly ()V
      // 11a: goto 0bc
      // 11d: astore 5
      // 11f: goto 0b3
      // 122: aload 0
      // 123: invokespecial com/liulishuo/filedownloader/download/DownloadLaunchRunnable.checkupBeforeConnect ()V
      // 126: aload 0
      // 127: invokespecial com/liulishuo/filedownloader/download/DownloadLaunchRunnable.trialConnect ()V
      // 12a: aload 0
      // 12b: invokespecial com/liulishuo/filedownloader/download/DownloadLaunchRunnable.checkupAfterGetFilename ()V
      // 12e: aload 0
      // 12f: getfield com/liulishuo/filedownloader/download/DownloadLaunchRunnable.database Lcom/liulishuo/filedownloader/database/FileDownloadDatabase;
      // 132: aload 0
      // 133: getfield com/liulishuo/filedownloader/download/DownloadLaunchRunnable.model Lcom/liulishuo/filedownloader/model/FileDownloadModel;
      // 136: invokevirtual com/liulishuo/filedownloader/model/FileDownloadModel.getId ()I
      // 139: invokeinterface com/liulishuo/filedownloader/database/FileDownloadDatabase.findConnectionModel (I)Ljava/util/List; 2
      // 13e: astore 5
      // 140: aload 0
      // 141: aload 5
      // 143: invokevirtual com/liulishuo/filedownloader/download/DownloadLaunchRunnable.inspectTaskModelResumeAvailableOnDB (Ljava/util/List;)V
      // 146: aload 0
      // 147: getfield com/liulishuo/filedownloader/download/DownloadLaunchRunnable.paused Z
      // 14a: ifeq 180
      // 14d: aload 0
      // 14e: getfield com/liulishuo/filedownloader/download/DownloadLaunchRunnable.model Lcom/liulishuo/filedownloader/model/FileDownloadModel;
      // 151: bipush -2
      // 153: invokevirtual com/liulishuo/filedownloader/model/FileDownloadModel.setStatus (B)V
      // 156: aload 0
      // 157: getfield com/liulishuo/filedownloader/download/DownloadLaunchRunnable.statusCallback Lcom/liulishuo/filedownloader/download/DownloadStatusCallback;
      // 15a: invokevirtual com/liulishuo/filedownloader/download/DownloadStatusCallback.discardAllMessage ()V
      // 15d: aload 0
      // 15e: getfield com/liulishuo/filedownloader/download/DownloadLaunchRunnable.paused Z
      // 161: ifeq 167
      // 164: goto 088
      // 167: aload 0
      // 168: getfield com/liulishuo/filedownloader/download/DownloadLaunchRunnable.error Z
      // 16b: ifeq 171
      // 16e: goto 099
      // 171: aload 0
      // 172: getfield com/liulishuo/filedownloader/download/DownloadLaunchRunnable.statusCallback Lcom/liulishuo/filedownloader/download/DownloadStatusCallback;
      // 175: invokevirtual com/liulishuo/filedownloader/download/DownloadStatusCallback.onCompletedDirectly ()V
      // 178: goto 0bc
      // 17b: astore 5
      // 17d: goto 0b3
      // 180: aload 0
      // 181: getfield com/liulishuo/filedownloader/download/DownloadLaunchRunnable.model Lcom/liulishuo/filedownloader/model/FileDownloadModel;
      // 184: invokevirtual com/liulishuo/filedownloader/model/FileDownloadModel.getTotal ()J
      // 187: lstore 2
      // 188: aload 0
      // 189: lload 2
      // 18a: aload 0
      // 18b: getfield com/liulishuo/filedownloader/download/DownloadLaunchRunnable.model Lcom/liulishuo/filedownloader/model/FileDownloadModel;
      // 18e: invokevirtual com/liulishuo/filedownloader/model/FileDownloadModel.getTempFilePath ()Ljava/lang/String;
      // 191: invokespecial com/liulishuo/filedownloader/download/DownloadLaunchRunnable.handlePreAllocate (JLjava/lang/String;)V
      // 194: aload 0
      // 195: lload 2
      // 196: invokespecial com/liulishuo/filedownloader/download/DownloadLaunchRunnable.calcConnectionCount (J)I
      // 199: istore 1
      // 19a: iload 1
      // 19b: ifle 24a
      // 19e: lload 2
      // 19f: lconst_0
      // 1a0: lcmp
      // 1a1: ifne 1ce
      // 1a4: aload 0
      // 1a5: getfield com/liulishuo/filedownloader/download/DownloadLaunchRunnable.statusCallback Lcom/liulishuo/filedownloader/download/DownloadStatusCallback;
      // 1a8: invokevirtual com/liulishuo/filedownloader/download/DownloadStatusCallback.discardAllMessage ()V
      // 1ab: aload 0
      // 1ac: getfield com/liulishuo/filedownloader/download/DownloadLaunchRunnable.paused Z
      // 1af: ifeq 1b5
      // 1b2: goto 088
      // 1b5: aload 0
      // 1b6: getfield com/liulishuo/filedownloader/download/DownloadLaunchRunnable.error Z
      // 1b9: ifeq 1bf
      // 1bc: goto 099
      // 1bf: aload 0
      // 1c0: getfield com/liulishuo/filedownloader/download/DownloadLaunchRunnable.statusCallback Lcom/liulishuo/filedownloader/download/DownloadStatusCallback;
      // 1c3: invokevirtual com/liulishuo/filedownloader/download/DownloadStatusCallback.onCompletedDirectly ()V
      // 1c6: goto 0bc
      // 1c9: astore 5
      // 1cb: goto 0b3
      // 1ce: aload 0
      // 1cf: getfield com/liulishuo/filedownloader/download/DownloadLaunchRunnable.paused Z
      // 1d2: ifeq 208
      // 1d5: aload 0
      // 1d6: getfield com/liulishuo/filedownloader/download/DownloadLaunchRunnable.model Lcom/liulishuo/filedownloader/model/FileDownloadModel;
      // 1d9: bipush -2
      // 1db: invokevirtual com/liulishuo/filedownloader/model/FileDownloadModel.setStatus (B)V
      // 1de: aload 0
      // 1df: getfield com/liulishuo/filedownloader/download/DownloadLaunchRunnable.statusCallback Lcom/liulishuo/filedownloader/download/DownloadStatusCallback;
      // 1e2: invokevirtual com/liulishuo/filedownloader/download/DownloadStatusCallback.discardAllMessage ()V
      // 1e5: aload 0
      // 1e6: getfield com/liulishuo/filedownloader/download/DownloadLaunchRunnable.paused Z
      // 1e9: ifeq 1ef
      // 1ec: goto 088
      // 1ef: aload 0
      // 1f0: getfield com/liulishuo/filedownloader/download/DownloadLaunchRunnable.error Z
      // 1f3: ifeq 1f9
      // 1f6: goto 099
      // 1f9: aload 0
      // 1fa: getfield com/liulishuo/filedownloader/download/DownloadLaunchRunnable.statusCallback Lcom/liulishuo/filedownloader/download/DownloadStatusCallback;
      // 1fd: invokevirtual com/liulishuo/filedownloader/download/DownloadStatusCallback.onCompletedDirectly ()V
      // 200: goto 0bc
      // 203: astore 5
      // 205: goto 0b3
      // 208: iload 1
      // 209: bipush 1
      // 20a: if_icmpne 213
      // 20d: bipush 1
      // 20e: istore 4
      // 210: goto 216
      // 213: bipush 0
      // 214: istore 4
      // 216: aload 0
      // 217: iload 4
      // 219: putfield com/liulishuo/filedownloader/download/DownloadLaunchRunnable.isSingleConnection Z
      // 21c: iload 4
      // 21e: ifeq 229
      // 221: aload 0
      // 222: lload 2
      // 223: invokespecial com/liulishuo/filedownloader/download/DownloadLaunchRunnable.realDownloadWithSingleConnection (J)V
      // 226: goto 2d4
      // 229: aload 0
      // 22a: getfield com/liulishuo/filedownloader/download/DownloadLaunchRunnable.statusCallback Lcom/liulishuo/filedownloader/download/DownloadStatusCallback;
      // 22d: invokevirtual com/liulishuo/filedownloader/download/DownloadStatusCallback.onMultiConnection ()V
      // 230: aload 0
      // 231: getfield com/liulishuo/filedownloader/download/DownloadLaunchRunnable.isResumeAvailableOnDB Z
      // 234: ifeq 241
      // 237: aload 0
      // 238: iload 1
      // 239: aload 5
      // 23b: invokespecial com/liulishuo/filedownloader/download/DownloadLaunchRunnable.realDownloadWithMultiConnectionFromResume (ILjava/util/List;)V
      // 23e: goto 2d4
      // 241: aload 0
      // 242: lload 2
      // 243: iload 1
      // 244: invokespecial com/liulishuo/filedownloader/download/DownloadLaunchRunnable.realDownloadWithMultiConnectionFromBeginning (JI)V
      // 247: goto 2d4
      // 24a: new java/lang/IllegalAccessException
      // 24d: astore 5
      // 24f: aload 5
      // 251: ldc_w "invalid connection count %d, the connection count must be larger than 0"
      // 254: bipush 1
      // 255: anewarray 4
      // 258: dup
      // 259: bipush 0
      // 25a: iload 1
      // 25b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 25e: aastore
      // 25f: invokestatic com/liulishuo/filedownloader/util/FileDownloadUtils.formatString (Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
      // 262: invokespecial java/lang/IllegalAccessException.<init> (Ljava/lang/String;)V
      // 265: aload 5
      // 267: athrow
      // 268: astore 5
      // 26a: aload 0
      // 26b: getfield com/liulishuo/filedownloader/download/DownloadLaunchRunnable.model Lcom/liulishuo/filedownloader/model/FileDownloadModel;
      // 26e: bipush 5
      // 26f: invokevirtual com/liulishuo/filedownloader/model/FileDownloadModel.setStatus (B)V
      // 272: goto 0d3
      // 275: astore 5
      // 277: aload 0
      // 278: getfield com/liulishuo/filedownloader/download/DownloadLaunchRunnable.statusCallback Lcom/liulishuo/filedownloader/download/DownloadStatusCallback;
      // 27b: invokevirtual com/liulishuo/filedownloader/download/DownloadStatusCallback.discardAllMessage ()V
      // 27e: aload 0
      // 27f: getfield com/liulishuo/filedownloader/download/DownloadLaunchRunnable.paused Z
      // 282: ifeq 288
      // 285: goto 088
      // 288: aload 0
      // 289: getfield com/liulishuo/filedownloader/download/DownloadLaunchRunnable.error Z
      // 28c: ifeq 292
      // 28f: goto 099
      // 292: aload 0
      // 293: getfield com/liulishuo/filedownloader/download/DownloadLaunchRunnable.statusCallback Lcom/liulishuo/filedownloader/download/DownloadStatusCallback;
      // 296: invokevirtual com/liulishuo/filedownloader/download/DownloadStatusCallback.onCompletedDirectly ()V
      // 299: goto 0bc
      // 29c: astore 5
      // 29e: goto 0b3
      // 2a1: astore 5
      // 2a3: goto 2bc
      // 2a6: astore 5
      // 2a8: goto 2bc
      // 2ab: astore 5
      // 2ad: goto 2bc
      // 2b0: astore 5
      // 2b2: goto 2bc
      // 2b5: astore 5
      // 2b7: goto 2bc
      // 2ba: astore 5
      // 2bc: aload 0
      // 2bd: aload 5
      // 2bf: invokevirtual com/liulishuo/filedownloader/download/DownloadLaunchRunnable.isRetry (Ljava/lang/Exception;)Z
      // 2c2: ifeq 2ce
      // 2c5: aload 0
      // 2c6: aload 5
      // 2c8: invokevirtual com/liulishuo/filedownloader/download/DownloadLaunchRunnable.onRetry (Ljava/lang/Exception;)V
      // 2cb: goto 0d3
      // 2ce: aload 0
      // 2cf: aload 5
      // 2d1: invokevirtual com/liulishuo/filedownloader/download/DownloadLaunchRunnable.onError (Ljava/lang/Exception;)V
      // 2d4: aload 0
      // 2d5: getfield com/liulishuo/filedownloader/download/DownloadLaunchRunnable.statusCallback Lcom/liulishuo/filedownloader/download/DownloadStatusCallback;
      // 2d8: invokevirtual com/liulishuo/filedownloader/download/DownloadStatusCallback.discardAllMessage ()V
      // 2db: aload 0
      // 2dc: getfield com/liulishuo/filedownloader/download/DownloadLaunchRunnable.paused Z
      // 2df: ifeq 2ec
      // 2e2: aload 0
      // 2e3: getfield com/liulishuo/filedownloader/download/DownloadLaunchRunnable.statusCallback Lcom/liulishuo/filedownloader/download/DownloadStatusCallback;
      // 2e6: invokevirtual com/liulishuo/filedownloader/download/DownloadStatusCallback.onPausedDirectly ()V
      // 2e9: goto 316
      // 2ec: aload 0
      // 2ed: getfield com/liulishuo/filedownloader/download/DownloadLaunchRunnable.error Z
      // 2f0: ifeq 301
      // 2f3: aload 0
      // 2f4: getfield com/liulishuo/filedownloader/download/DownloadLaunchRunnable.statusCallback Lcom/liulishuo/filedownloader/download/DownloadStatusCallback;
      // 2f7: aload 0
      // 2f8: getfield com/liulishuo/filedownloader/download/DownloadLaunchRunnable.errorException Ljava/lang/Exception;
      // 2fb: invokevirtual com/liulishuo/filedownloader/download/DownloadStatusCallback.onErrorDirectly (Ljava/lang/Exception;)V
      // 2fe: goto 316
      // 301: aload 0
      // 302: getfield com/liulishuo/filedownloader/download/DownloadLaunchRunnable.statusCallback Lcom/liulishuo/filedownloader/download/DownloadStatusCallback;
      // 305: invokevirtual com/liulishuo/filedownloader/download/DownloadStatusCallback.onCompletedDirectly ()V
      // 308: goto 316
      // 30b: astore 5
      // 30d: aload 0
      // 30e: getfield com/liulishuo/filedownloader/download/DownloadLaunchRunnable.statusCallback Lcom/liulishuo/filedownloader/download/DownloadStatusCallback;
      // 311: aload 5
      // 313: invokevirtual com/liulishuo/filedownloader/download/DownloadStatusCallback.onErrorDirectly (Ljava/lang/Exception;)V
      // 316: aload 0
      // 317: getfield com/liulishuo/filedownloader/download/DownloadLaunchRunnable.alive Ljava/util/concurrent/atomic/AtomicBoolean;
      // 31a: bipush 0
      // 31b: invokevirtual java/util/concurrent/atomic/AtomicBoolean.set (Z)V
      // 31e: return
      // 31f: astore 6
      // 321: aload 0
      // 322: getfield com/liulishuo/filedownloader/download/DownloadLaunchRunnable.statusCallback Lcom/liulishuo/filedownloader/download/DownloadStatusCallback;
      // 325: invokevirtual com/liulishuo/filedownloader/download/DownloadStatusCallback.discardAllMessage ()V
      // 328: aload 0
      // 329: getfield com/liulishuo/filedownloader/download/DownloadLaunchRunnable.paused Z
      // 32c: ifne 35c
      // 32f: aload 0
      // 330: getfield com/liulishuo/filedownloader/download/DownloadLaunchRunnable.error Z
      // 333: ifeq 344
      // 336: aload 0
      // 337: getfield com/liulishuo/filedownloader/download/DownloadLaunchRunnable.statusCallback Lcom/liulishuo/filedownloader/download/DownloadStatusCallback;
      // 33a: aload 0
      // 33b: getfield com/liulishuo/filedownloader/download/DownloadLaunchRunnable.errorException Ljava/lang/Exception;
      // 33e: invokevirtual com/liulishuo/filedownloader/download/DownloadStatusCallback.onErrorDirectly (Ljava/lang/Exception;)V
      // 341: goto 363
      // 344: aload 0
      // 345: getfield com/liulishuo/filedownloader/download/DownloadLaunchRunnable.statusCallback Lcom/liulishuo/filedownloader/download/DownloadStatusCallback;
      // 348: invokevirtual com/liulishuo/filedownloader/download/DownloadStatusCallback.onCompletedDirectly ()V
      // 34b: goto 363
      // 34e: astore 5
      // 350: aload 0
      // 351: getfield com/liulishuo/filedownloader/download/DownloadLaunchRunnable.statusCallback Lcom/liulishuo/filedownloader/download/DownloadStatusCallback;
      // 354: aload 5
      // 356: invokevirtual com/liulishuo/filedownloader/download/DownloadStatusCallback.onErrorDirectly (Ljava/lang/Exception;)V
      // 359: goto 363
      // 35c: aload 0
      // 35d: getfield com/liulishuo/filedownloader/download/DownloadLaunchRunnable.statusCallback Lcom/liulishuo/filedownloader/download/DownloadStatusCallback;
      // 360: invokevirtual com/liulishuo/filedownloader/download/DownloadStatusCallback.onPausedDirectly ()V
      // 363: aload 0
      // 364: getfield com/liulishuo/filedownloader/download/DownloadLaunchRunnable.alive Ljava/util/concurrent/atomic/AtomicBoolean;
      // 367: bipush 0
      // 368: invokevirtual java/util/concurrent/atomic/AtomicBoolean.set (Z)V
      // 36b: aload 6
      // 36d: athrow
   }

   @Override
   public void syncProgressFromCache() {
      this.database.updateProgress(this.model.getId(), this.model.getSoFar());
   }

   public static class Builder {
      private Integer callbackProgressMaxCount;
      private FileDownloadHeader header;
      private Boolean isForceReDownload;
      private Boolean isWifiRequired;
      private Integer maxRetryTimes;
      private Integer minIntervalMillis;
      private FileDownloadModel model;
      private IThreadPoolMonitor threadPoolMonitor;

      public DownloadLaunchRunnable build() {
         if (this.model != null
            && this.threadPoolMonitor != null
            && this.minIntervalMillis != null
            && this.callbackProgressMaxCount != null
            && this.isForceReDownload != null
            && this.isWifiRequired != null
            && this.maxRetryTimes != null) {
            return new DownloadLaunchRunnable(
               this.model,
               this.header,
               this.threadPoolMonitor,
               this.minIntervalMillis,
               this.callbackProgressMaxCount,
               this.isForceReDownload,
               this.isWifiRequired,
               this.maxRetryTimes
            );
         } else {
            throw new IllegalArgumentException();
         }
      }

      public DownloadLaunchRunnable.Builder setCallbackProgressMaxCount(Integer var1) {
         this.callbackProgressMaxCount = var1;
         return this;
      }

      public DownloadLaunchRunnable.Builder setForceReDownload(Boolean var1) {
         this.isForceReDownload = var1;
         return this;
      }

      public DownloadLaunchRunnable.Builder setHeader(FileDownloadHeader var1) {
         this.header = var1;
         return this;
      }

      public DownloadLaunchRunnable.Builder setMaxRetryTimes(Integer var1) {
         this.maxRetryTimes = var1;
         return this;
      }

      public DownloadLaunchRunnable.Builder setMinIntervalMillis(Integer var1) {
         this.minIntervalMillis = var1;
         return this;
      }

      public DownloadLaunchRunnable.Builder setModel(FileDownloadModel var1) {
         this.model = var1;
         return this;
      }

      public DownloadLaunchRunnable.Builder setThreadPoolMonitor(IThreadPoolMonitor var1) {
         this.threadPoolMonitor = var1;
         return this;
      }

      public DownloadLaunchRunnable.Builder setWifiRequired(Boolean var1) {
         this.isWifiRequired = var1;
         return this;
      }
   }

   class DiscardSafely extends Throwable {
      final DownloadLaunchRunnable this$0;

      DiscardSafely(DownloadLaunchRunnable var1) {
         this.this$0 = var1;
      }
   }

   class RetryDirectly extends Throwable {
      final DownloadLaunchRunnable this$0;

      RetryDirectly(DownloadLaunchRunnable var1) {
         this.this$0 = var1;
      }
   }
}
