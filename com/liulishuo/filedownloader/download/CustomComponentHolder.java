package com.liulishuo.filedownloader.download;

import com.liulishuo.filedownloader.connection.FileDownloadConnection;
import com.liulishuo.filedownloader.database.FileDownloadDatabase;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import com.liulishuo.filedownloader.services.DownloadMgrInitialParams;
import com.liulishuo.filedownloader.services.ForegroundServiceConfig;
import com.liulishuo.filedownloader.stream.FileDownloadOutputStream;
import com.liulishuo.filedownloader.util.FileDownloadHelper;
import com.liulishuo.filedownloader.util.FileDownloadLog;
import com.liulishuo.filedownloader.util.FileDownloadUtils;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;

public class CustomComponentHolder {
   private FileDownloadHelper.ConnectionCountAdapter connectionCountAdapter;
   private FileDownloadHelper.ConnectionCreator connectionCreator;
   private FileDownloadDatabase database;
   private ForegroundServiceConfig foregroundServiceConfig;
   private FileDownloadHelper.IdGenerator idGenerator;
   private DownloadMgrInitialParams initialParams;
   private FileDownloadHelper.OutputStreamCreator outputStreamCreator;

   private FileDownloadHelper.ConnectionCountAdapter getConnectionCountAdapter() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield com/liulishuo/filedownloader/download/CustomComponentHolder.connectionCountAdapter Lcom/liulishuo/filedownloader/util/FileDownloadHelper$ConnectionCountAdapter;
      // 04: astore 1
      // 05: aload 1
      // 06: ifnull 0b
      // 09: aload 1
      // 0a: areturn
      // 0b: aload 0
      // 0c: monitorenter
      // 0d: aload 0
      // 0e: getfield com/liulishuo/filedownloader/download/CustomComponentHolder.connectionCountAdapter Lcom/liulishuo/filedownloader/util/FileDownloadHelper$ConnectionCountAdapter;
      // 11: ifnonnull 1f
      // 14: aload 0
      // 15: aload 0
      // 16: invokespecial com/liulishuo/filedownloader/download/CustomComponentHolder.getDownloadMgrInitialParams ()Lcom/liulishuo/filedownloader/services/DownloadMgrInitialParams;
      // 19: invokevirtual com/liulishuo/filedownloader/services/DownloadMgrInitialParams.createConnectionCountAdapter ()Lcom/liulishuo/filedownloader/util/FileDownloadHelper$ConnectionCountAdapter;
      // 1c: putfield com/liulishuo/filedownloader/download/CustomComponentHolder.connectionCountAdapter Lcom/liulishuo/filedownloader/util/FileDownloadHelper$ConnectionCountAdapter;
      // 1f: aload 0
      // 20: monitorexit
      // 21: aload 0
      // 22: getfield com/liulishuo/filedownloader/download/CustomComponentHolder.connectionCountAdapter Lcom/liulishuo/filedownloader/util/FileDownloadHelper$ConnectionCountAdapter;
      // 25: areturn
      // 26: astore 1
      // 27: aload 0
      // 28: monitorexit
      // 29: aload 1
      // 2a: athrow
   }

   private FileDownloadHelper.ConnectionCreator getConnectionCreator() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield com/liulishuo/filedownloader/download/CustomComponentHolder.connectionCreator Lcom/liulishuo/filedownloader/util/FileDownloadHelper$ConnectionCreator;
      // 04: astore 1
      // 05: aload 1
      // 06: ifnull 0b
      // 09: aload 1
      // 0a: areturn
      // 0b: aload 0
      // 0c: monitorenter
      // 0d: aload 0
      // 0e: getfield com/liulishuo/filedownloader/download/CustomComponentHolder.connectionCreator Lcom/liulishuo/filedownloader/util/FileDownloadHelper$ConnectionCreator;
      // 11: ifnonnull 1f
      // 14: aload 0
      // 15: aload 0
      // 16: invokespecial com/liulishuo/filedownloader/download/CustomComponentHolder.getDownloadMgrInitialParams ()Lcom/liulishuo/filedownloader/services/DownloadMgrInitialParams;
      // 19: invokevirtual com/liulishuo/filedownloader/services/DownloadMgrInitialParams.createConnectionCreator ()Lcom/liulishuo/filedownloader/util/FileDownloadHelper$ConnectionCreator;
      // 1c: putfield com/liulishuo/filedownloader/download/CustomComponentHolder.connectionCreator Lcom/liulishuo/filedownloader/util/FileDownloadHelper$ConnectionCreator;
      // 1f: aload 0
      // 20: monitorexit
      // 21: aload 0
      // 22: getfield com/liulishuo/filedownloader/download/CustomComponentHolder.connectionCreator Lcom/liulishuo/filedownloader/util/FileDownloadHelper$ConnectionCreator;
      // 25: areturn
      // 26: astore 1
      // 27: aload 0
      // 28: monitorexit
      // 29: aload 1
      // 2a: athrow
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private DownloadMgrInitialParams getDownloadMgrInitialParams() {
      DownloadMgrInitialParams var1 = this.initialParams;
      if (var1 != null) {
         return var1;
      } else {
         synchronized (this){} // $VF: monitorenter 

         Throwable var10000;
         label106: {
            try {
               if (this.initialParams == null) {
                  var1 = new DownloadMgrInitialParams();
                  this.initialParams = var1;
               }
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var10001 = false;
               break label106;
            }

            label103:
            try {
               // $VF: monitorexit
               return this.initialParams;
            } catch (Throwable var12) {
               var10000 = var12;
               boolean var16 = false;
               break label103;
            }
         }

         while (true) {
            Throwable var15 = var10000;

            try {
               // $VF: monitorexit
               throw var15;
            } catch (Throwable var11) {
               var10000 = var11;
               boolean var17 = false;
               continue;
            }
         }
      }
   }

   public static CustomComponentHolder getImpl() {
      return CustomComponentHolder.LazyLoader.INSTANCE;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private FileDownloadHelper.OutputStreamCreator getOutputStreamCreator() {
      FileDownloadHelper.OutputStreamCreator var1 = this.outputStreamCreator;
      if (var1 != null) {
         return var1;
      } else {
         synchronized (this){} // $VF: monitorenter 

         Throwable var10000;
         label106: {
            try {
               if (this.outputStreamCreator == null) {
                  this.outputStreamCreator = this.getDownloadMgrInitialParams().createOutputStreamCreator();
               }
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var10001 = false;
               break label106;
            }

            label103:
            try {
               // $VF: monitorexit
               return this.outputStreamCreator;
            } catch (Throwable var12) {
               var10000 = var12;
               boolean var15 = false;
               break label103;
            }
         }

         while (true) {
            Throwable var14 = var10000;

            try {
               // $VF: monitorexit
               throw var14;
            } catch (Throwable var11) {
               var10000 = var11;
               boolean var16 = false;
               continue;
            }
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void maintainDatabase(FileDownloadDatabase.Maintainer var0) {
      String var16 = "refreshed data count: %d , delete data count: %d, reset id count: %d. consume %d";
      Iterator var18 = var0.iterator();
      Object var17 = getImpl().getIdGeneratorInstance();
      long var11 = System.currentTimeMillis();
      long var7 = 0L;
      long var13 = 0L;
      long var3 = 0L;

      label2614: {
         label2609: {
            long var9;
            Throwable var406;
            while (true) {
               FileDownloadModel var20;
               int var402;
               label2606: {
                  label2616: {
                     label2604: {
                        try {
                           if (!var18.hasNext()) {
                              break label2614;
                           }

                           var20 = (FileDownloadModel)var18.next();
                           if (var20.getStatus() != 3
                              && var20.getStatus() != 2
                              && var20.getStatus() != -1
                              && (var20.getStatus() != 1 || var20.getSoFar() <= 0L)) {
                              break label2604;
                           }
                        } catch (Throwable var401) {
                           var406 = var401;
                           boolean var10001 = false;
                           break label2616;
                        }

                        try {
                           var20.setStatus((byte)-2);
                        } catch (Throwable var400) {
                           var406 = var400;
                           boolean var407 = false;
                           break label2616;
                        }
                     }

                     String var21;
                     try {
                        var21 = var20.getTargetFilePath();
                     } catch (Throwable var399) {
                        var406 = var399;
                        boolean var408 = false;
                        break label2616;
                     }

                     if (var21 == null) {
                        var402 = 1;
                        break label2606;
                     }

                     File var19;
                     label2618: {
                        try {
                           var19 = new File(var21);
                           if (var20.getStatus() != -2) {
                              break label2618;
                           }

                           var402 = var20.getId();
                           var21 = var20.getPath();
                        } catch (Throwable var398) {
                           var406 = var398;
                           boolean var409 = false;
                           break label2616;
                        }

                        boolean var15;
                        try {
                           if (!FileDownloadUtils.isBreakpointAvailable(var402, var20, var21, null)) {
                              break label2618;
                           }

                           var405 = new File(var20.getTempFilePath());
                           if (var405.exists() || !var19.exists()) {
                              break label2618;
                           }

                           var15 = var19.renameTo(var405);
                           if (!FileDownloadLog.NEED_LOG) {
                              break label2618;
                           }
                        } finally {
                           break label2609;
                        }

                        var9 = var3;

                        try {
                           FileDownloadLog.d(
                              FileDownloadDatabase.class,
                              "resume from the old no-temp-file architecture [%B], [%s]->[%s]",
                              var15,
                              var19.getPath(),
                              var405.getPath()
                           );
                        } catch (Throwable var391) {
                           var406 = var391;
                           boolean var410 = false;
                           break;
                        }
                     }

                     var9 = var3;

                     label2620: {
                        label2621: {
                           try {
                              if (var20.getStatus() != 1) {
                                 break label2621;
                              }
                           } catch (Throwable var396) {
                              var406 = var396;
                              boolean var411 = false;
                              break;
                           }

                           var9 = var3;

                           try {
                              if (var20.getSoFar() <= 0L) {
                                 break label2620;
                              }
                           } catch (Throwable var395) {
                              var406 = var395;
                              boolean var412 = false;
                              break;
                           }
                        }

                        var9 = var3;

                        try {
                           if (!FileDownloadUtils.isBreakpointAvailable(var20.getId(), var20)) {
                              break label2620;
                           }
                        } catch (Throwable var394) {
                           var406 = var394;
                           boolean var413 = false;
                           break;
                        }

                        var9 = var3;

                        try {
                           if (var19.exists()) {
                              break label2620;
                           }
                        } catch (Throwable var393) {
                           var406 = var393;
                           boolean var414 = false;
                           break;
                        }

                        var402 = 0;
                        break label2606;
                     }

                     var402 = 1;
                     break label2606;
                  }

                  var17 = var406;
                  break label2609;
               }

               if (var402) {
                  var9 = var3;

                  try {
                     var18.remove();
                  } catch (Throwable var385) {
                     var406 = var385;
                     boolean var422 = false;
                     break;
                  }

                  var9 = var3;

                  try {
                     var0.onRemovedInvalidData(var20);
                  } catch (Throwable var383) {
                     var406 = var383;
                     boolean var423 = false;
                     break;
                  }

                  var13++;
               } else {
                  var9 = var3;

                  try {
                     var402 = var20.getId();
                  } catch (Throwable var390) {
                     var406 = var390;
                     boolean var415 = false;
                     break;
                  }

                  var9 = var3;

                  int var2;
                  try {
                     var2 = ((FileDownloadHelper.IdGenerator)var17).transOldId(var402, var20.getUrl(), var20.getPath(), var20.isPathAsDirectory());
                  } catch (Throwable var389) {
                     var406 = var389;
                     boolean var416 = false;
                     break;
                  }

                  long var5 = var3;
                  if (var2 != var402) {
                     var9 = var3;

                     label2624: {
                        try {
                           if (!FileDownloadLog.NEED_LOG) {
                              break label2624;
                           }
                        } catch (Throwable var392) {
                           var406 = var392;
                           boolean var417 = false;
                           break;
                        }

                        var9 = var3;

                        try {
                           FileDownloadLog.d(FileDownloadDatabase.class, "the id is changed on restoring from db: old[%d] -> new[%d]", var402, var2);
                        } catch (Throwable var388) {
                           var406 = var388;
                           boolean var418 = false;
                           break;
                        }
                     }

                     var9 = var3;

                     try {
                        var20.setId(var2);
                     } catch (Throwable var387) {
                        var406 = var387;
                        boolean var419 = false;
                        break;
                     }

                     var9 = var3;

                     try {
                        var0.changeFileDownloadModelId(var402, var20);
                     } catch (Throwable var386) {
                        var406 = var386;
                        boolean var420 = false;
                        break;
                     }

                     var5 = var3 + 1L;
                  }

                  var9 = var5;

                  try {
                     var0.onRefreshedValidData(var20);
                  } catch (Throwable var384) {
                     var406 = var384;
                     boolean var421 = false;
                     break;
                  }

                  var7++;
                  var3 = var5;
               }
            }

            var17 = var406;
            var3 = var9;
         }

         FileDownloadUtils.markConverted(FileDownloadHelper.getAppContext());
         var0.onFinishMaintain();
         if (FileDownloadLog.NEED_LOG) {
            FileDownloadLog.d(FileDownloadDatabase.class, var16, var7, var13, var3, System.currentTimeMillis() - var11);
         }

         throw var17;
      }

      FileDownloadUtils.markConverted(FileDownloadHelper.getAppContext());
      var0.onFinishMaintain();
      if (FileDownloadLog.NEED_LOG) {
         FileDownloadLog.d(FileDownloadDatabase.class, var16, var7, var13, var3, System.currentTimeMillis() - var11);
      }
   }

   public FileDownloadConnection createConnection(String var1) throws IOException {
      return this.getConnectionCreator().create(var1);
   }

   public FileDownloadOutputStream createOutputStream(File var1) throws IOException {
      return this.getOutputStreamCreator().create(var1);
   }

   public int determineConnectionCount(int var1, String var2, String var3, long var4) {
      return this.getConnectionCountAdapter().determineConnectionCount(var1, var2, var3, var4);
   }

   public FileDownloadDatabase getDatabaseInstance() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield com/liulishuo/filedownloader/download/CustomComponentHolder.database Lcom/liulishuo/filedownloader/database/FileDownloadDatabase;
      // 04: astore 1
      // 05: aload 1
      // 06: ifnull 0b
      // 09: aload 1
      // 0a: areturn
      // 0b: aload 0
      // 0c: monitorenter
      // 0d: aload 0
      // 0e: getfield com/liulishuo/filedownloader/download/CustomComponentHolder.database Lcom/liulishuo/filedownloader/database/FileDownloadDatabase;
      // 11: ifnonnull 2a
      // 14: aload 0
      // 15: invokespecial com/liulishuo/filedownloader/download/CustomComponentHolder.getDownloadMgrInitialParams ()Lcom/liulishuo/filedownloader/services/DownloadMgrInitialParams;
      // 18: invokevirtual com/liulishuo/filedownloader/services/DownloadMgrInitialParams.createDatabase ()Lcom/liulishuo/filedownloader/database/FileDownloadDatabase;
      // 1b: astore 1
      // 1c: aload 0
      // 1d: aload 1
      // 1e: putfield com/liulishuo/filedownloader/download/CustomComponentHolder.database Lcom/liulishuo/filedownloader/database/FileDownloadDatabase;
      // 21: aload 1
      // 22: invokeinterface com/liulishuo/filedownloader/database/FileDownloadDatabase.maintainer ()Lcom/liulishuo/filedownloader/database/FileDownloadDatabase$Maintainer; 1
      // 27: invokestatic com/liulishuo/filedownloader/download/CustomComponentHolder.maintainDatabase (Lcom/liulishuo/filedownloader/database/FileDownloadDatabase$Maintainer;)V
      // 2a: aload 0
      // 2b: monitorexit
      // 2c: aload 0
      // 2d: getfield com/liulishuo/filedownloader/download/CustomComponentHolder.database Lcom/liulishuo/filedownloader/database/FileDownloadDatabase;
      // 30: areturn
      // 31: astore 1
      // 32: aload 0
      // 33: monitorexit
      // 34: aload 1
      // 35: athrow
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public ForegroundServiceConfig getForegroundConfigInstance() {
      ForegroundServiceConfig var1 = this.foregroundServiceConfig;
      if (var1 != null) {
         return var1;
      } else {
         synchronized (this){} // $VF: monitorenter 

         Throwable var10000;
         label106: {
            try {
               if (this.foregroundServiceConfig == null) {
                  this.foregroundServiceConfig = this.getDownloadMgrInitialParams().createForegroundServiceConfig();
               }
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var10001 = false;
               break label106;
            }

            label103:
            try {
               // $VF: monitorexit
               return this.foregroundServiceConfig;
            } catch (Throwable var12) {
               var10000 = var12;
               boolean var15 = false;
               break label103;
            }
         }

         while (true) {
            Throwable var14 = var10000;

            try {
               // $VF: monitorexit
               throw var14;
            } catch (Throwable var11) {
               var10000 = var11;
               boolean var16 = false;
               continue;
            }
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public FileDownloadHelper.IdGenerator getIdGeneratorInstance() {
      FileDownloadHelper.IdGenerator var1 = this.idGenerator;
      if (var1 != null) {
         return var1;
      } else {
         synchronized (this){} // $VF: monitorenter 

         Throwable var10000;
         label106: {
            try {
               if (this.idGenerator == null) {
                  this.idGenerator = this.getDownloadMgrInitialParams().createIdGenerator();
               }
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var10001 = false;
               break label106;
            }

            label103:
            try {
               // $VF: monitorexit
               return this.idGenerator;
            } catch (Throwable var12) {
               var10000 = var12;
               boolean var15 = false;
               break label103;
            }
         }

         while (true) {
            Throwable var14 = var10000;

            try {
               // $VF: monitorexit
               throw var14;
            } catch (Throwable var11) {
               var10000 = var11;
               boolean var16 = false;
               continue;
            }
         }
      }
   }

   public int getMaxNetworkThreadCount() {
      return this.getDownloadMgrInitialParams().getMaxNetworkThreadCount();
   }

   public boolean isSupportSeek() {
      return this.getOutputStreamCreator().supportSeek();
   }

   public void setInitCustomMaker(DownloadMgrInitialParams.InitCustomMaker param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: monitorenter
      // 02: new com/liulishuo/filedownloader/services/DownloadMgrInitialParams
      // 05: astore 2
      // 06: aload 2
      // 07: aload 1
      // 08: invokespecial com/liulishuo/filedownloader/services/DownloadMgrInitialParams.<init> (Lcom/liulishuo/filedownloader/services/DownloadMgrInitialParams$InitCustomMaker;)V
      // 0b: aload 0
      // 0c: aload 2
      // 0d: putfield com/liulishuo/filedownloader/download/CustomComponentHolder.initialParams Lcom/liulishuo/filedownloader/services/DownloadMgrInitialParams;
      // 10: aload 0
      // 11: aconst_null
      // 12: putfield com/liulishuo/filedownloader/download/CustomComponentHolder.connectionCreator Lcom/liulishuo/filedownloader/util/FileDownloadHelper$ConnectionCreator;
      // 15: aload 0
      // 16: aconst_null
      // 17: putfield com/liulishuo/filedownloader/download/CustomComponentHolder.outputStreamCreator Lcom/liulishuo/filedownloader/util/FileDownloadHelper$OutputStreamCreator;
      // 1a: aload 0
      // 1b: aconst_null
      // 1c: putfield com/liulishuo/filedownloader/download/CustomComponentHolder.database Lcom/liulishuo/filedownloader/database/FileDownloadDatabase;
      // 1f: aload 0
      // 20: aconst_null
      // 21: putfield com/liulishuo/filedownloader/download/CustomComponentHolder.idGenerator Lcom/liulishuo/filedownloader/util/FileDownloadHelper$IdGenerator;
      // 24: aload 0
      // 25: monitorexit
      // 26: return
      // 27: astore 1
      // 28: aload 0
      // 29: monitorexit
      // 2a: aload 1
      // 2b: athrow
   }

   private static final class LazyLoader {
      private static final CustomComponentHolder INSTANCE = new CustomComponentHolder();
   }
}
