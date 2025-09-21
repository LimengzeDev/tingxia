package com.liulishuo.filedownloader.download;

import android.os.SystemClock;
import com.liulishuo.filedownloader.connection.FileDownloadConnection;
import com.liulishuo.filedownloader.database.FileDownloadDatabase;
import com.liulishuo.filedownloader.exception.FileDownloadGiveUpRetryException;
import com.liulishuo.filedownloader.exception.FileDownloadNetworkPolicyException;
import com.liulishuo.filedownloader.stream.FileDownloadOutputStream;
import com.liulishuo.filedownloader.util.FileDownloadLog;
import com.liulishuo.filedownloader.util.FileDownloadUtils;
import java.io.IOException;
import java.io.InputStream;

public class FetchDataTask {
   static final int BUFFER_SIZE = 4096;
   private final ProcessCallback callback;
   private final FileDownloadConnection connection;
   private final int connectionIndex;
   private final long contentLength;
   long currentOffset;
   private final FileDownloadDatabase database;
   private final int downloadId;
   private final long endOffset;
   private final DownloadRunnable hostRunnable;
   private final boolean isWifiRequired;
   private volatile long lastSyncBytes = 0L;
   private volatile long lastSyncTimestamp = 0L;
   private FileDownloadOutputStream outputStream;
   private final String path;
   private volatile boolean paused;
   private final long startOffset;

   private FetchDataTask(
      FileDownloadConnection var1, ConnectionProfile var2, DownloadRunnable var3, int var4, int var5, boolean var6, ProcessCallback var7, String var8
   ) {
      this.callback = var7;
      this.path = var8;
      this.connection = var1;
      this.isWifiRequired = var6;
      this.hostRunnable = var3;
      this.connectionIndex = var5;
      this.downloadId = var4;
      this.database = CustomComponentHolder.getImpl().getDatabaseInstance();
      this.startOffset = var2.startOffset;
      this.endOffset = var2.endOffset;
      this.currentOffset = var2.currentOffset;
      this.contentLength = var2.contentLength;
   }

   private void checkAndSync() {
      long var1 = SystemClock.elapsedRealtime();
      if (FileDownloadUtils.isNeedSync(this.currentOffset - this.lastSyncBytes, var1 - this.lastSyncTimestamp)) {
         this.sync();
         this.lastSyncBytes = this.currentOffset;
         this.lastSyncTimestamp = var1;
      }
   }

   private void sync() {
      long var3 = SystemClock.uptimeMillis();

      boolean var1;
      label35: {
         try {
            this.outputStream.flushAndSync();
         } catch (IOException var6) {
            if (FileDownloadLog.NEED_LOG) {
               FileDownloadLog.d(
                  this,
                  "Because of the system cannot guarantee that all the buffers have been synchronized with physical media, or write to filefailed, we just not flushAndSync process to database too %s",
                  var6
               );
            }

            var1 = false;
            break label35;
         }

         var1 = true;
      }

      if (var1) {
         int var2 = this.connectionIndex;
         if (var2 >= 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         if (var1) {
            this.database.updateConnectionModel(this.downloadId, var2, this.currentOffset);
         } else {
            this.callback.syncProgressFromCache();
         }

         if (FileDownloadLog.NEED_LOG) {
            FileDownloadLog.d(
               this,
               "require flushAndSync id[%d] index[%d] offset[%d], consume[%d]",
               this.downloadId,
               this.connectionIndex,
               this.currentOffset,
               SystemClock.uptimeMillis() - var3
            );
         }
      }
   }

   public void pause() {
      this.paused = true;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void run() throws IOException, IllegalAccessException, IllegalArgumentException, FileDownloadGiveUpRetryException {
      if (!this.paused) {
         long var4 = FileDownloadUtils.findContentLength(this.connectionIndex, this.connection);
         long var2 = var4;
         if (var4 == -1L) {
            var2 = FileDownloadUtils.findContentLengthFromContentRange(this.connection);
         }

         if (var2 == 0L) {
            throw new FileDownloadGiveUpRetryException(
               FileDownloadUtils.formatString(
                  "there isn't any content need to download on %d-%d with the content-length is 0", this.downloadId, this.connectionIndex
               )
            );
         } else {
            var4 = this.contentLength;
            if (var4 > 0L && var2 != var4) {
               String var978;
               if (this.endOffset == -1L) {
                  var978 = FileDownloadUtils.formatString("range[%d-)", this.currentOffset);
               } else {
                  var978 = FileDownloadUtils.formatString("range[%d-%d)", this.currentOffset, this.endOffset);
               }

               throw new FileDownloadGiveUpRetryException(
                  FileDownloadUtils.formatString(
                     "require %s with contentLength(%d), but the backend response contentLength is %d on downloadId[%d]-connectionIndex[%d], please ask your backend dev to fix such problem.",
                     var978,
                     this.contentLength,
                     var2,
                     this.downloadId,
                     this.connectionIndex
                  )
               );
            } else {
               var4 = this.currentOffset;
               InputStream var13 = null;
               InputStream var12 = null;

               FileDownloadOutputStream var976;
               label4642: {
                  Throwable var10000;
                  label4652: {
                     boolean var10;
                     label4640: {
                        try {
                           var10 = CustomComponentHolder.getImpl().isSupportSeek();
                           if (this.hostRunnable == null) {
                              break label4640;
                           }
                        } catch (Throwable var970) {
                           var10000 = var970;
                           boolean var10001 = false;
                           break label4652;
                        }

                        if (!var10) {
                           try {
                              IllegalAccessException var11 = new IllegalAccessException("can't using multi-download when the output stream can't support seek");
                              throw var11;
                           } catch (Throwable var949) {
                              var10000 = var949;
                              boolean var984 = false;
                              break label4652;
                           }
                        }
                     }

                     FileDownloadOutputStream var14;
                     try {
                        var14 = FileDownloadUtils.createOutputStream(this.path);
                     } catch (Throwable var969) {
                        var10000 = var969;
                        boolean var985 = false;
                        break label4652;
                     }

                     InputStream var977 = var12;

                     label4653: {
                        try {
                           this.outputStream = var14;
                        } catch (Throwable var965) {
                           var10000 = var965;
                           boolean var986 = false;
                           break label4653;
                        }

                        if (var10) {
                           var977 = var12;

                           try {
                              var14.seek(this.currentOffset);
                           } catch (Throwable var964) {
                              var10000 = var964;
                              boolean var987 = false;
                              break label4653;
                           }
                        }

                        var977 = var12;

                        label4654: {
                           try {
                              if (!FileDownloadLog.NEED_LOG) {
                                 break label4654;
                              }
                           } catch (Throwable var968) {
                              var10000 = var968;
                              boolean var988 = false;
                              break label4653;
                           }

                           var977 = var12;

                           try {
                              FileDownloadLog.d(
                                 this,
                                 "start fetch(%d): range [%d, %d), seek to[%d]",
                                 this.connectionIndex,
                                 this.startOffset,
                                 this.endOffset,
                                 this.currentOffset
                              );
                           } catch (Throwable var963) {
                              var10000 = var963;
                              boolean var989 = false;
                              break label4653;
                           }
                        }

                        var977 = var12;

                        try {
                           var12 = this.connection.getInputStream();
                        } catch (Throwable var962) {
                           var10000 = var962;
                           boolean var990 = false;
                           break label4653;
                        }

                        var977 = var12;

                        try {
                           var981 = new byte[4096];
                        } catch (Throwable var961) {
                           var10000 = var961;
                           boolean var991 = false;
                           break label4653;
                        }

                        var977 = var12;

                        try {
                           var10 = this.paused;
                        } catch (Throwable var960) {
                           var10000 = var960;
                           boolean var992 = false;
                           break label4653;
                        }

                        if (var10) {
                           if (var12 != null) {
                              try {
                                 var12.close();
                              } catch (IOException var942) {
                                 var942.printStackTrace();
                              }
                           }

                           if (var14 != null) {
                              try {
                                 this.sync();
                              } finally {
                                 if (var14 != null) {
                                    try {
                                       var14.close();
                                    } catch (IOException var941) {
                                       var941.printStackTrace();
                                    }
                                 }
                              }
                           }

                           return;
                        }

                        while (true) {
                           var977 = var12;

                           int var1;
                           try {
                              var1 = var12.read(var981);
                           } catch (Throwable var959) {
                              var10000 = var959;
                              boolean var993 = false;
                              break;
                           }

                           if (var1 == -1) {
                              if (var12 != null) {
                                 try {
                                    var12.close();
                                 } catch (IOException var943) {
                                    var943.printStackTrace();
                                 }
                              }

                              if (var14 != null) {
                                 try {
                                    this.sync();
                                 } finally {
                                    if (var14 != null) {
                                       try {
                                          var14.close();
                                       } catch (IOException var940) {
                                          var940.printStackTrace();
                                       }
                                    }
                                 }
                              }

                              long var973 = this.currentOffset - var4;
                              if (var2 != -1L && var2 != var973) {
                                 throw new FileDownloadGiveUpRetryException(
                                    FileDownloadUtils.formatString(
                                       "fetched length[%d] != content length[%d], range[%d, %d) offset[%d] fetch begin offset[%d]",
                                       var973,
                                       var2,
                                       this.startOffset,
                                       this.endOffset,
                                       this.currentOffset,
                                       var4
                                    )
                                 );
                              }

                              this.callback.onCompleted(this.hostRunnable, this.startOffset, this.endOffset);
                              return;
                           }

                           var977 = var12;

                           try {
                              var14.write(var981, 0, var1);
                           } catch (Throwable var958) {
                              var10000 = var958;
                              boolean var994 = false;
                              break;
                           }

                           var977 = var12;

                           long var6;
                           try {
                              var6 = this.currentOffset;
                           } catch (Throwable var957) {
                              var10000 = var957;
                              boolean var995 = false;
                              break;
                           }

                           long var8 = (long)var1;
                           var977 = var12;

                           try {
                              this.currentOffset = var6 + var8;
                           } catch (Throwable var956) {
                              var10000 = var956;
                              boolean var996 = false;
                              break;
                           }

                           var977 = var12;

                           try {
                              this.callback.onProgress(var8);
                           } catch (Throwable var955) {
                              var10000 = var955;
                              boolean var997 = false;
                              break;
                           }

                           var977 = var12;

                           try {
                              this.checkAndSync();
                           } catch (Throwable var954) {
                              var10000 = var954;
                              boolean var998 = false;
                              break;
                           }

                           var977 = var12;

                           try {
                              var10 = this.paused;
                           } catch (Throwable var953) {
                              var10000 = var953;
                              boolean var999 = false;
                              break;
                           }

                           if (var10) {
                              if (var12 != null) {
                                 try {
                                    var12.close();
                                 } catch (IOException var944) {
                                    var944.printStackTrace();
                                 }
                              }

                              if (var14 != null) {
                                 try {
                                    this.sync();
                                 } finally {
                                    if (var14 != null) {
                                       try {
                                          var14.close();
                                       } catch (IOException var939) {
                                          var939.printStackTrace();
                                       }
                                    }
                                 }
                              }

                              return;
                           }

                           var977 = var12;

                           try {
                              if (!this.isWifiRequired) {
                                 continue;
                              }
                           } catch (Throwable var967) {
                              var10000 = var967;
                              boolean var1000 = false;
                              break;
                           }

                           var977 = var12;

                           try {
                              if (!FileDownloadUtils.isNetworkNotOnWifiType()) {
                                 continue;
                              }
                           } catch (Throwable var966) {
                              var10000 = var966;
                              boolean var1001 = false;
                              break;
                           }

                           var977 = var12;

                           try {
                              var982 = new FileDownloadNetworkPolicyException;
                           } catch (Throwable var952) {
                              var10000 = var952;
                              boolean var1002 = false;
                              break;
                           }

                           var977 = var12;

                           try {
                              var982./* $VF: Unable to resugar constructor */<init>();
                           } catch (Throwable var951) {
                              var10000 = var951;
                              boolean var1003 = false;
                              break;
                           }

                           var977 = var12;

                           try {
                              throw var982;
                           } catch (Throwable var950) {
                              var10000 = var950;
                              boolean var1004 = false;
                              break;
                           }
                        }
                     }

                     var12 = var10000;
                     var13 = var977;
                     var976 = var14;
                     break label4642;
                  }

                  var12 = var10000;
                  var976 = null;
               }

               if (var13 != null) {
                  try {
                     var13.close();
                  } catch (IOException var938) {
                     var938.printStackTrace();
                  }
               }

               if (var976 != null) {
                  try {
                     this.sync();
                  } finally {
                     if (var976 != null) {
                        try {
                           var976.close();
                        } catch (IOException var937) {
                           var937.printStackTrace();
                        }
                     }
                  }
               }

               throw var12;
            }
         }
      }
   }

   public static class Builder {
      ProcessCallback callback;
      FileDownloadConnection connection;
      Integer connectionIndex;
      ConnectionProfile connectionProfile;
      Integer downloadId;
      DownloadRunnable downloadRunnable;
      Boolean isWifiRequired;
      String path;

      public FetchDataTask build() throws IllegalArgumentException {
         if (this.isWifiRequired != null) {
            FileDownloadConnection var1 = this.connection;
            if (var1 != null) {
               ConnectionProfile var3 = this.connectionProfile;
               if (var3 != null && this.callback != null && this.path != null) {
                  Integer var2 = this.downloadId;
                  if (var2 != null && this.connectionIndex != null) {
                     return new FetchDataTask(var1, var3, this.downloadRunnable, var2, this.connectionIndex, this.isWifiRequired, this.callback, this.path);
                  }
               }
            }
         }

         throw new IllegalArgumentException();
      }

      public FetchDataTask.Builder setCallback(ProcessCallback var1) {
         this.callback = var1;
         return this;
      }

      public FetchDataTask.Builder setConnection(FileDownloadConnection var1) {
         this.connection = var1;
         return this;
      }

      public FetchDataTask.Builder setConnectionIndex(int var1) {
         this.connectionIndex = var1;
         return this;
      }

      public FetchDataTask.Builder setConnectionProfile(ConnectionProfile var1) {
         this.connectionProfile = var1;
         return this;
      }

      public FetchDataTask.Builder setDownloadId(int var1) {
         this.downloadId = var1;
         return this;
      }

      public FetchDataTask.Builder setHost(DownloadRunnable var1) {
         this.downloadRunnable = var1;
         return this;
      }

      public FetchDataTask.Builder setPath(String var1) {
         this.path = var1;
         return this;
      }

      public FetchDataTask.Builder setWifiRequired(boolean var1) {
         this.isWifiRequired = var1;
         return this;
      }
   }
}
