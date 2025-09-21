package com.liulishuo.filedownloader.services;

import android.text.TextUtils;
import com.liulishuo.filedownloader.IThreadPoolMonitor;
import com.liulishuo.filedownloader.PauseAllMarker;
import com.liulishuo.filedownloader.database.FileDownloadDatabase;
import com.liulishuo.filedownloader.download.CustomComponentHolder;
import com.liulishuo.filedownloader.download.DownloadLaunchRunnable;
import com.liulishuo.filedownloader.model.ConnectionModel;
import com.liulishuo.filedownloader.model.FileDownloadHeader;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import com.liulishuo.filedownloader.model.FileDownloadStatus;
import com.liulishuo.filedownloader.util.FileDownloadHelper;
import com.liulishuo.filedownloader.util.FileDownloadLog;
import com.liulishuo.filedownloader.util.FileDownloadUtils;
import java.util.Iterator;
import java.util.List;

class FileDownloadManager implements IThreadPoolMonitor {
   private final FileDownloadDatabase mDatabase;
   private final FileDownloadThreadPool mThreadPool;

   FileDownloadManager() {
      CustomComponentHolder var1 = CustomComponentHolder.getImpl();
      this.mDatabase = var1.getDatabaseInstance();
      this.mThreadPool = new FileDownloadThreadPool(var1.getMaxNetworkThreadCount());
   }

   public void clearAllTaskData() {
      this.mDatabase.clear();
   }

   public boolean clearTaskData(int var1) {
      if (var1 == 0) {
         FileDownloadLog.w(this, "The task[%d] id is invalid, can't clear it.", var1);
         return false;
      } else if (this.isDownloading(var1)) {
         FileDownloadLog.w(this, "The task[%d] is downloading, can't clear it.", var1);
         return false;
      } else {
         this.mDatabase.remove(var1);
         this.mDatabase.removeConnections(var1);
         return true;
      }
   }

   @Override
   public int findRunningTaskIdBySameTempPath(String var1, int var2) {
      return this.mThreadPool.findRunningTaskIdBySameTempPath(var1, var2);
   }

   public long getSoFar(int var1) {
      FileDownloadModel var3 = this.mDatabase.find(var1);
      if (var3 == null) {
         return 0L;
      } else {
         int var2 = var3.getConnectionCount();
         if (var2 <= 1) {
            return var3.getSoFar();
         } else {
            List var4 = this.mDatabase.findConnectionModel(var1);
            return var4 != null && var4.size() == var2 ? ConnectionModel.getTotalOffset(var4) : 0L;
         }
      }
   }

   public byte getStatus(int var1) {
      FileDownloadModel var2 = this.mDatabase.find(var1);
      return var2 == null ? 0 : var2.getStatus();
   }

   public long getTotal(int var1) {
      FileDownloadModel var2 = this.mDatabase.find(var1);
      return var2 == null ? 0L : var2.getTotal();
   }

   public boolean isDownloading(int var1) {
      return this.isDownloading(this.mDatabase.find(var1));
   }

   @Override
   public boolean isDownloading(FileDownloadModel var1) {
      boolean var2 = false;
      if (var1 == null) {
         return false;
      } else {
         boolean var3 = this.mThreadPool.isInThreadPool(var1.getId());
         if (FileDownloadStatus.isOver(var1.getStatus())) {
            if (!var3) {
               return var2;
            }
         } else if (!var3) {
            FileDownloadLog.e(this, "%d status is[%s](not finish) & but not in the pool", var1.getId(), var1.getStatus());
            return var2;
         }

         return true;
      }
   }

   public boolean isDownloading(String var1, String var2) {
      return this.isDownloading(FileDownloadUtils.generateId(var1, var2));
   }

   public boolean isIdle() {
      boolean var1;
      if (this.mThreadPool.exactSize() <= 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean pause(int var1) {
      if (FileDownloadLog.NEED_LOG) {
         FileDownloadLog.d(this, "request pause the task %d", var1);
      }

      FileDownloadModel var2 = this.mDatabase.find(var1);
      if (var2 == null) {
         return false;
      } else {
         var2.setStatus((byte)-2);
         this.mThreadPool.cancel(var1);
         return true;
      }
   }

   public void pauseAll() {
      List var1 = this.mThreadPool.getAllExactRunningDownloadIds();
      if (FileDownloadLog.NEED_LOG) {
         FileDownloadLog.d(this, "pause all tasks %d", var1.size());
      }

      Iterator var2 = var1.iterator();

      while (var2.hasNext()) {
         this.pause((Integer)var2.next());
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean setMaxNetworkThreadCount(int var1) {
      synchronized (this){} // $VF: monitorenter 

      boolean var2;
      try {
         var2 = this.mThreadPool.setMaxNetworkThreadCount(var1);
      } finally {
         // $VF: monitorexit
      }

      return var2;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void start(String var1, String var2, boolean var3, int var4, int var5, int var6, boolean var7, FileDownloadHeader var8, boolean var9) {
      synchronized (this){} // $VF: monitorenter 

      label3757: {
         Throwable var10000;
         label3775: {
            boolean var15;
            try {
               var15 = FileDownloadLog.NEED_LOG;
            } catch (Throwable var619) {
               var10000 = var619;
               boolean var10001 = false;
               break label3775;
            }

            boolean var10 = false;
            if (var15) {
               try {
                  FileDownloadLog.d(this, "request start the task with url(%s) path(%s) isDirectory(%B)", var1, var2, var3);
               } catch (Throwable var618) {
                  var10000 = var618;
                  boolean var627 = false;
                  break label3775;
               }
            }

            int var12;
            FileDownloadModel var16;
            try {
               PauseAllMarker.clearMarker();
               var12 = FileDownloadUtils.generateId(var1, var2, var3);
               var16 = this.mDatabase.find(var12);
            } catch (Throwable var617) {
               var10000 = var617;
               boolean var628 = false;
               break label3775;
            }

            List var18;
            if (!var3 && var16 == null) {
               int var11;
               try {
                  var11 = FileDownloadUtils.generateId(var1, FileDownloadUtils.getParent(var2), true);
                  var16 = this.mDatabase.find(var11);
               } catch (Throwable var615) {
                  var10000 = var615;
                  boolean var629 = false;
                  break label3775;
               }

               List var17;
               label3773: {
                  label3737:
                  if (var16 != null) {
                     try {
                        if (!var2.equals(var16.getTargetFilePath())) {
                           break label3737;
                        }

                        if (FileDownloadLog.NEED_LOG) {
                           FileDownloadLog.d(this, "task[%d] find model by dirCaseId[%d]", var12, var11);
                        }
                     } catch (Throwable var616) {
                        var10000 = var616;
                        boolean var630 = false;
                        break label3775;
                     }

                     try {
                        var17 = this.mDatabase.findConnectionModel(var11);
                        break label3773;
                     } catch (Throwable var614) {
                        var10000 = var614;
                        boolean var631 = false;
                        break label3775;
                     }
                  }

                  var17 = null;
               }

               var18 = var17;
            } else {
               var18 = null;
            }

            try {
               if (FileDownloadHelper.inspectAndInflowDownloading(var12, var16, this, true)) {
                  if (FileDownloadLog.NEED_LOG) {
                     FileDownloadLog.d(this, "has already started download %d", var12);
                  }
                  break label3757;
               }
            } catch (Throwable var612) {
               var10000 = var612;
               boolean var632 = false;
               break label3775;
            }

            String var625;
            if (var16 != null) {
               try {
                  var625 = var16.getTargetFilePath();
               } catch (Throwable var611) {
                  var10000 = var611;
                  boolean var633 = false;
                  break label3775;
               }
            } else {
               try {
                  var625 = FileDownloadUtils.getTargetFilePath(var2, var3, null);
               } catch (Throwable var610) {
                  var10000 = var610;
                  boolean var634 = false;
                  break label3775;
               }
            }

            label3765: {
               try {
                  if (FileDownloadHelper.inspectAndInflowDownloaded(var12, var625, var7, true)) {
                     if (FileDownloadLog.NEED_LOG) {
                        FileDownloadLog.d(this, "has already completed downloading %d", var12);
                     }
                     break label3765;
                  }
               } catch (Throwable var613) {
                  var10000 = var613;
                  boolean var635 = false;
                  break label3775;
               }

               long var13;
               if (var16 != null) {
                  try {
                     var13 = var16.getSoFar();
                  } catch (Throwable var609) {
                     var10000 = var609;
                     boolean var636 = false;
                     break label3775;
                  }
               } else {
                  var13 = 0L;
               }

               String var19;
               if (var16 != null) {
                  try {
                     var19 = var16.getTempFilePath();
                  } catch (Throwable var608) {
                     var10000 = var608;
                     boolean var637 = false;
                     break label3775;
                  }
               } else {
                  try {
                     var19 = FileDownloadUtils.getTempPath(var625);
                  } catch (Throwable var607) {
                     var10000 = var607;
                     boolean var638 = false;
                     break label3775;
                  }
               }

               label3767: {
                  try {
                     if (FileDownloadHelper.inspectAndInflowConflictPath(var12, var13, var19, var625, this)) {
                        if (FileDownloadLog.NEED_LOG) {
                           FileDownloadLog.d(this, "there is an another task with the same target-file-path %d %s", var12, var625);
                        }
                        break label3767;
                     }
                  } catch (Throwable var606) {
                     var10000 = var606;
                     boolean var639 = false;
                     break label3775;
                  }

                  label3687: {
                     label3774: {
                        label3679:
                        if (var16 != null) {
                           try {
                              if (var16.getStatus() != -2
                                 && var16.getStatus() != -1
                                 && var16.getStatus() != 1
                                 && var16.getStatus() != 6
                                 && var16.getStatus() != 2) {
                                 break label3679;
                              }
                           } catch (Throwable var605) {
                              var10000 = var605;
                              boolean var640 = false;
                              break label3775;
                           }

                           label3671: {
                              try {
                                 if (var16.getId() == var12) {
                                    break label3671;
                                 }

                                 this.mDatabase.remove(var16.getId());
                                 this.mDatabase.removeConnections(var16.getId());
                                 var16.setId(var12);
                                 var16.setPath(var2, var3);
                              } catch (Throwable var604) {
                                 var10000 = var604;
                                 boolean var641 = false;
                                 break label3775;
                              }

                              var626 = var16;
                              if (var18 != null) {
                                 try {
                                    var620 = var18.iterator();
                                 } catch (Throwable var601) {
                                    var10000 = var601;
                                    boolean var642 = false;
                                    break label3775;
                                 }

                                 while (true) {
                                    var626 = var16;

                                    try {
                                       if (!var620.hasNext()) {
                                          break label3774;
                                       }

                                       ConnectionModel var624 = (ConnectionModel)var620.next();
                                       var624.setId(var12);
                                       this.mDatabase.insertConnectionModel(var624);
                                    } catch (Throwable var603) {
                                       var10000 = var603;
                                       boolean var643 = false;
                                       break label3775;
                                    }
                                 }
                              }
                              break label3774;
                           }

                           var626 = var16;

                           try {
                              if (TextUtils.equals(var1, var16.getUrl())) {
                                 break label3687;
                              }

                              var16.setUrl(var1);
                           } catch (Throwable var602) {
                              var10000 = var602;
                              boolean var644 = false;
                              break label3775;
                           }

                           var626 = var16;
                           break label3774;
                        }

                        var626 = var16;
                        if (var16 == null) {
                           try {
                              var626 = new FileDownloadModel();
                           } catch (Throwable var600) {
                              var10000 = var600;
                              boolean var645 = false;
                              break label3775;
                           }
                        }

                        try {
                           var626.setUrl(var1);
                           var626.setPath(var2, var3);
                           var626.setId(var12);
                           var626.setSoFar(0L);
                           var626.setTotal(0L);
                           var626.setStatus((byte)1);
                           var626.setConnectionCount(1);
                        } catch (Throwable var599) {
                           var10000 = var599;
                           boolean var646 = false;
                           break label3775;
                        }
                     }

                     var10 = true;
                  }

                  if (var10) {
                     try {
                        this.mDatabase.update(var626);
                     } catch (Throwable var598) {
                        var10000 = var598;
                        boolean var647 = false;
                        break label3775;
                     }
                  }

                  try {
                     DownloadLaunchRunnable.Builder var621 = new DownloadLaunchRunnable.Builder();
                     DownloadLaunchRunnable var622 = var621.setModel(var626)
                        .setHeader(var8)
                        .setThreadPoolMonitor(this)
                        .setMinIntervalMillis(var5)
                        .setCallbackProgressMaxCount(var4)
                        .setForceReDownload(var7)
                        .setWifiRequired(var9)
                        .setMaxRetryTimes(var6)
                        .build();
                     this.mThreadPool.execute(var622);
                  } catch (Throwable var597) {
                     var10000 = var597;
                     boolean var648 = false;
                     break label3775;
                  }

                  // $VF: monitorexit
                  return;
               }

               if (var16 != null) {
                  try {
                     this.mDatabase.remove(var12);
                     this.mDatabase.removeConnections(var12);
                  } catch (Throwable var596) {
                     var10000 = var596;
                     boolean var649 = false;
                     break label3775;
                  }
               }

               // $VF: monitorexit
               return;
            }

            // $VF: monitorexit
            return;
         }

         Throwable var623 = var10000;
         // $VF: monitorexit
         throw var623;
      }

      // $VF: monitorexit
   }
}
