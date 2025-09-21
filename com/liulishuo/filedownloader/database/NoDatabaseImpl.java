package com.liulishuo.filedownloader.database;

import android.util.SparseArray;
import com.liulishuo.filedownloader.model.ConnectionModel;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import com.liulishuo.filedownloader.util.FileDownloadHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class NoDatabaseImpl implements FileDownloadDatabase {
   final SparseArray<List<ConnectionModel>> connectionModelListMap;
   final SparseArray<FileDownloadModel> downloaderModelMap = new SparseArray();

   public NoDatabaseImpl() {
      this.connectionModelListMap = new SparseArray();
   }

   public static NoDatabaseImpl.Maker createMaker() {
      return new NoDatabaseImpl.Maker();
   }

   @Override
   public void clear() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield com/liulishuo/filedownloader/database/NoDatabaseImpl.downloaderModelMap Landroid/util/SparseArray;
      // 04: astore 1
      // 05: aload 1
      // 06: monitorenter
      // 07: aload 0
      // 08: getfield com/liulishuo/filedownloader/database/NoDatabaseImpl.downloaderModelMap Landroid/util/SparseArray;
      // 0b: invokevirtual android/util/SparseArray.clear ()V
      // 0e: aload 1
      // 0f: monitorexit
      // 10: return
      // 11: astore 2
      // 12: aload 1
      // 13: monitorexit
      // 14: aload 2
      // 15: athrow
   }

   @Override
   public FileDownloadModel find(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield com/liulishuo/filedownloader/database/NoDatabaseImpl.downloaderModelMap Landroid/util/SparseArray;
      // 04: astore 2
      // 05: aload 2
      // 06: monitorenter
      // 07: aload 0
      // 08: getfield com/liulishuo/filedownloader/database/NoDatabaseImpl.downloaderModelMap Landroid/util/SparseArray;
      // 0b: iload 1
      // 0c: invokevirtual android/util/SparseArray.get (I)Ljava/lang/Object;
      // 0f: checkcast com/liulishuo/filedownloader/model/FileDownloadModel
      // 12: astore 3
      // 13: aload 2
      // 14: monitorexit
      // 15: aload 3
      // 16: areturn
      // 17: astore 3
      // 18: aload 2
      // 19: monitorexit
      // 1a: aload 3
      // 1b: athrow
   }

   @Override
   public List<ConnectionModel> findConnectionModel(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: new java/util/ArrayList
      // 03: dup
      // 04: invokespecial java/util/ArrayList.<init> ()V
      // 07: astore 4
      // 09: aload 0
      // 0a: getfield com/liulishuo/filedownloader/database/NoDatabaseImpl.connectionModelListMap Landroid/util/SparseArray;
      // 0d: astore 2
      // 0e: aload 2
      // 0f: monitorenter
      // 10: aload 0
      // 11: getfield com/liulishuo/filedownloader/database/NoDatabaseImpl.connectionModelListMap Landroid/util/SparseArray;
      // 14: iload 1
      // 15: invokevirtual android/util/SparseArray.get (I)Ljava/lang/Object;
      // 18: checkcast java/util/List
      // 1b: astore 3
      // 1c: aload 2
      // 1d: monitorexit
      // 1e: aload 3
      // 1f: ifnull 2b
      // 22: aload 4
      // 24: aload 3
      // 25: invokeinterface java/util/List.addAll (Ljava/util/Collection;)Z 2
      // 2a: pop
      // 2b: aload 4
      // 2d: areturn
      // 2e: astore 3
      // 2f: aload 2
      // 30: monitorexit
      // 31: aload 3
      // 32: athrow
   }

   @Override
   public void insert(FileDownloadModel param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield com/liulishuo/filedownloader/database/NoDatabaseImpl.downloaderModelMap Landroid/util/SparseArray;
      // 04: astore 2
      // 05: aload 2
      // 06: monitorenter
      // 07: aload 0
      // 08: getfield com/liulishuo/filedownloader/database/NoDatabaseImpl.downloaderModelMap Landroid/util/SparseArray;
      // 0b: aload 1
      // 0c: invokevirtual com/liulishuo/filedownloader/model/FileDownloadModel.getId ()I
      // 0f: aload 1
      // 10: invokevirtual android/util/SparseArray.put (ILjava/lang/Object;)V
      // 13: aload 2
      // 14: monitorexit
      // 15: return
      // 16: astore 1
      // 17: aload 2
      // 18: monitorexit
      // 19: aload 1
      // 1a: athrow
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void insertConnectionModel(ConnectionModel var1) {
      int var2 = var1.getId();
      SparseArray var5 = this.connectionModelListMap;
      synchronized (var5){} // $VF: monitorenter 

      Throwable var10000;
      label128: {
         List var4;
         try {
            var4 = (List)this.connectionModelListMap.get(var2);
         } catch (Throwable var25) {
            var10000 = var25;
            boolean var10001 = false;
            break label128;
         }

         Object var3 = var4;
         if (var4 == null) {
            try {
               var3 = new ArrayList();
               this.connectionModelListMap.put(var2, var3);
            } catch (Throwable var24) {
               var10000 = var24;
               boolean var27 = false;
               break label128;
            }
         }

         label117:
         try {
            var3.add(var1);
            // $VF: monitorexit
            return;
         } catch (Throwable var23) {
            var10000 = var23;
            boolean var28 = false;
            break label117;
         }
      }

      while (true) {
         Throwable var26 = var10000;

         try {
            // $VF: monitorexit
            throw var26;
         } catch (Throwable var22) {
            var10000 = var22;
            boolean var29 = false;
            continue;
         }
      }
   }

   @Override
   public FileDownloadDatabase.Maintainer maintainer() {
      return new NoDatabaseImpl.Maintainer(this);
   }

   @Override
   public void onTaskStart(int var1) {
   }

   @Override
   public boolean remove(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield com/liulishuo/filedownloader/database/NoDatabaseImpl.downloaderModelMap Landroid/util/SparseArray;
      // 04: astore 3
      // 05: aload 3
      // 06: monitorenter
      // 07: aload 0
      // 08: getfield com/liulishuo/filedownloader/database/NoDatabaseImpl.downloaderModelMap Landroid/util/SparseArray;
      // 0b: iload 1
      // 0c: invokevirtual android/util/SparseArray.remove (I)V
      // 0f: aload 3
      // 10: monitorexit
      // 11: bipush 1
      // 12: ireturn
      // 13: astore 2
      // 14: aload 3
      // 15: monitorexit
      // 16: aload 2
      // 17: athrow
   }

   @Override
   public void removeConnections(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield com/liulishuo/filedownloader/database/NoDatabaseImpl.connectionModelListMap Landroid/util/SparseArray;
      // 04: astore 3
      // 05: aload 3
      // 06: monitorenter
      // 07: aload 0
      // 08: getfield com/liulishuo/filedownloader/database/NoDatabaseImpl.connectionModelListMap Landroid/util/SparseArray;
      // 0b: iload 1
      // 0c: invokevirtual android/util/SparseArray.remove (I)V
      // 0f: aload 3
      // 10: monitorexit
      // 11: return
      // 12: astore 2
      // 13: aload 3
      // 14: monitorexit
      // 15: aload 2
      // 16: athrow
   }

   @Override
   public void update(FileDownloadModel param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 1
      // 01: ifnonnull 0f
      // 04: aload 0
      // 05: ldc "update but model == null!"
      // 07: bipush 0
      // 08: anewarray 4
      // 0b: invokestatic com/liulishuo/filedownloader/util/FileDownloadLog.w (Ljava/lang/Object;Ljava/lang/String;[Ljava/lang/Object;)V
      // 0e: return
      // 0f: aload 0
      // 10: aload 1
      // 11: invokevirtual com/liulishuo/filedownloader/model/FileDownloadModel.getId ()I
      // 14: invokevirtual com/liulishuo/filedownloader/database/NoDatabaseImpl.find (I)Lcom/liulishuo/filedownloader/model/FileDownloadModel;
      // 17: ifnull 42
      // 1a: aload 0
      // 1b: getfield com/liulishuo/filedownloader/database/NoDatabaseImpl.downloaderModelMap Landroid/util/SparseArray;
      // 1e: astore 2
      // 1f: aload 2
      // 20: monitorenter
      // 21: aload 0
      // 22: getfield com/liulishuo/filedownloader/database/NoDatabaseImpl.downloaderModelMap Landroid/util/SparseArray;
      // 25: aload 1
      // 26: invokevirtual com/liulishuo/filedownloader/model/FileDownloadModel.getId ()I
      // 29: invokevirtual android/util/SparseArray.remove (I)V
      // 2c: aload 0
      // 2d: getfield com/liulishuo/filedownloader/database/NoDatabaseImpl.downloaderModelMap Landroid/util/SparseArray;
      // 30: aload 1
      // 31: invokevirtual com/liulishuo/filedownloader/model/FileDownloadModel.getId ()I
      // 34: aload 1
      // 35: invokevirtual android/util/SparseArray.put (ILjava/lang/Object;)V
      // 38: aload 2
      // 39: monitorexit
      // 3a: goto 47
      // 3d: astore 1
      // 3e: aload 2
      // 3f: monitorexit
      // 40: aload 1
      // 41: athrow
      // 42: aload 0
      // 43: aload 1
      // 44: invokevirtual com/liulishuo/filedownloader/database/NoDatabaseImpl.insert (Lcom/liulishuo/filedownloader/model/FileDownloadModel;)V
      // 47: return
   }

   @Override
   public void updateCompleted(int var1, long var2) {
      this.remove(var1);
   }

   @Override
   public void updateConnected(int var1, long var2, String var4, String var5) {
   }

   @Override
   public void updateConnectionCount(int var1, int var2) {
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void updateConnectionModel(int var1, int var2, long var3) {
      SparseArray var5 = this.connectionModelListMap;
      synchronized (var5){} // $VF: monitorenter 

      Throwable var10000;
      label248: {
         List var6;
         try {
            var6 = (List)this.connectionModelListMap.get(var1);
         } catch (Throwable var49) {
            var10000 = var49;
            boolean var10001 = false;
            break label248;
         }

         if (var6 == null) {
            label236:
            try {
               // $VF: monitorexit
               return;
            } catch (Throwable var45) {
               var10000 = var45;
               boolean var52 = false;
               break label236;
            }
         } else {
            label252: {
               try {
                  var50 = var6.iterator();
               } catch (Throwable var48) {
                  var10000 = var48;
                  boolean var53 = false;
                  break label252;
               }

               try {
                  while (var50.hasNext()) {
                     ConnectionModel var7 = (ConnectionModel)var50.next();
                     if (var7.getIndex() == var2) {
                        var7.setCurrentOffset(var3);
                        // $VF: monitorexit
                        return;
                     }
                  }
               } catch (Throwable var47) {
                  var10000 = var47;
                  boolean var54 = false;
                  break label252;
               }

               label238:
               try {
                  // $VF: monitorexit
                  return;
               } catch (Throwable var46) {
                  var10000 = var46;
                  boolean var55 = false;
                  break label238;
               }
            }
         }
      }

      while (true) {
         Throwable var51 = var10000;

         try {
            // $VF: monitorexit
            throw var51;
         } catch (Throwable var44) {
            var10000 = var44;
            boolean var56 = false;
            continue;
         }
      }
   }

   @Override
   public void updateError(int var1, Throwable var2, long var3) {
   }

   @Override
   public void updateOldEtagOverdue(int var1, String var2, long var3, long var5, int var7) {
   }

   @Override
   public void updatePause(int var1, long var2) {
   }

   @Override
   public void updatePending(int var1) {
   }

   @Override
   public void updateProgress(int var1, long var2) {
   }

   @Override
   public void updateRetry(int var1, Throwable var2) {
   }

   class Maintainer implements FileDownloadDatabase.Maintainer {
      final NoDatabaseImpl this$0;

      Maintainer(NoDatabaseImpl var1) {
         this.this$0 = var1;
      }

      @Override
      public void changeFileDownloadModelId(int var1, FileDownloadModel var2) {
      }

      @Override
      public Iterator<FileDownloadModel> iterator() {
         return this.this$0.new MaintainerIterator(this.this$0);
      }

      @Override
      public void onFinishMaintain() {
      }

      @Override
      public void onRefreshedValidData(FileDownloadModel var1) {
      }

      @Override
      public void onRemovedInvalidData(FileDownloadModel var1) {
      }
   }

   class MaintainerIterator implements Iterator<FileDownloadModel> {
      final NoDatabaseImpl this$0;

      MaintainerIterator(NoDatabaseImpl var1) {
         this.this$0 = var1;
      }

      @Override
      public boolean hasNext() {
         return false;
      }

      public FileDownloadModel next() {
         return null;
      }

      @Override
      public void remove() {
      }
   }

   public static class Maker implements FileDownloadHelper.DatabaseCustomMaker {
      @Override
      public FileDownloadDatabase customMake() {
         return new NoDatabaseImpl();
      }
   }
}
