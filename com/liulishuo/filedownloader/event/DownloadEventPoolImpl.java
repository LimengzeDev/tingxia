package com.liulishuo.filedownloader.event;

import com.liulishuo.filedownloader.util.FileDownloadExecutors;
import com.liulishuo.filedownloader.util.FileDownloadLog;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.concurrent.Executor;

public class DownloadEventPoolImpl implements IDownloadEventPool {
   private final HashMap<String, LinkedList<IDownloadListener>> listenersMap;
   private final Executor threadPool = FileDownloadExecutors.newDefaultThreadPool(10, "EventPool");

   public DownloadEventPoolImpl() {
      this.listenersMap = new HashMap<>();
   }

   private void trigger(LinkedList<IDownloadListener> var1, IDownloadEvent var2) {
      for (Object var5 : var1.toArray()) {
         if (var5 != null && ((IDownloadListener)var5).callback(var2)) {
            break;
         }
      }

      if (var2.callback != null) {
         var2.callback.run();
      }
   }

   @Override
   public boolean addListener(String param1, IDownloadListener param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot read field "id" because the return value of "org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.getDirectNode(org.jetbrains.java.decompiler.modules.decompiler.stats.Statement)" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:179)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:112)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.getFinallyInformation(FinallyProcessor.java:136)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:85)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:178)
      //
      // Bytecode:
      // 00: getstatic com/liulishuo/filedownloader/util/FileDownloadLog.NEED_LOG Z
      // 03: ifeq 14
      // 06: aload 0
      // 07: ldc "setListener %s"
      // 09: bipush 1
      // 0a: anewarray 4
      // 0d: dup
      // 0e: bipush 0
      // 0f: aload 1
      // 10: aastore
      // 11: invokestatic com/liulishuo/filedownloader/util/FileDownloadLog.v (Ljava/lang/Object;Ljava/lang/String;[Ljava/lang/Object;)V
      // 14: aload 2
      // 15: ifnull 89
      // 18: aload 0
      // 19: getfield com/liulishuo/filedownloader/event/DownloadEventPoolImpl.listenersMap Ljava/util/HashMap;
      // 1c: aload 1
      // 1d: invokevirtual java/util/HashMap.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 20: checkcast java/util/LinkedList
      // 23: astore 5
      // 25: aload 5
      // 27: astore 4
      // 29: aload 5
      // 2b: ifnonnull 72
      // 2e: aload 1
      // 2f: invokevirtual java/lang/String.intern ()Ljava/lang/String;
      // 32: astore 6
      // 34: aload 6
      // 36: monitorenter
      // 37: aload 0
      // 38: getfield com/liulishuo/filedownloader/event/DownloadEventPoolImpl.listenersMap Ljava/util/HashMap;
      // 3b: aload 1
      // 3c: invokevirtual java/util/HashMap.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 3f: checkcast java/util/LinkedList
      // 42: astore 5
      // 44: aload 5
      // 46: astore 4
      // 48: aload 5
      // 4a: ifnonnull 66
      // 4d: aload 0
      // 4e: getfield com/liulishuo/filedownloader/event/DownloadEventPoolImpl.listenersMap Ljava/util/HashMap;
      // 51: astore 5
      // 53: new java/util/LinkedList
      // 56: astore 4
      // 58: aload 4
      // 5a: invokespecial java/util/LinkedList.<init> ()V
      // 5d: aload 5
      // 5f: aload 1
      // 60: aload 4
      // 62: invokevirtual java/util/HashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 65: pop
      // 66: aload 6
      // 68: monitorexit
      // 69: goto 72
      // 6c: astore 1
      // 6d: aload 6
      // 6f: monitorexit
      // 70: aload 1
      // 71: athrow
      // 72: aload 1
      // 73: invokevirtual java/lang/String.intern ()Ljava/lang/String;
      // 76: astore 1
      // 77: aload 1
      // 78: monitorenter
      // 79: aload 4
      // 7b: aload 2
      // 7c: invokevirtual java/util/LinkedList.add (Ljava/lang/Object;)Z
      // 7f: istore 3
      // 80: aload 1
      // 81: monitorexit
      // 82: iload 3
      // 83: ireturn
      // 84: astore 2
      // 85: aload 1
      // 86: monitorexit
      // 87: aload 2
      // 88: athrow
      // 89: new java/lang/IllegalArgumentException
      // 8c: dup
      // 8d: ldc "listener must not be null!"
      // 8f: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 92: athrow
   }

   @Override
   public void asyncPublishInNewThread(IDownloadEvent var1) {
      if (FileDownloadLog.NEED_LOG) {
         FileDownloadLog.v(this, "asyncPublishInNewThread %s", var1.getId());
      }

      if (var1 != null) {
         this.threadPool.execute(new Runnable(this, var1) {
            final DownloadEventPoolImpl this$0;
            final IDownloadEvent val$event;

            {
               this.this$0 = var1;
               this.val$event = var2;
            }

            @Override
            public void run() {
               this.this$0.publish(this.val$event);
            }
         });
      } else {
         throw new IllegalArgumentException("event must not be null!");
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public boolean publish(IDownloadEvent var1) {
      if (FileDownloadLog.NEED_LOG) {
         FileDownloadLog.v(this, "publish %s", var1.getId());
      }

      if (var1 == null) {
         throw new IllegalArgumentException("event must not be null!");
      } else {
         LinkedList var2;
         String var4 = var1.getId();
         LinkedList var3 = this.listenersMap.get(var4);
         var2 = var3;
         label229:
         if (var3 == null) {
            String var36 = var4.intern();
            synchronized (var36){} // $VF: monitorenter 

            Throwable var10000;
            label236: {
               try {
                  var2 = this.listenersMap.get(var4);
               } catch (Throwable var34) {
                  var10000 = var34;
                  boolean var10001 = false;
                  break label236;
               }

               label233:
               if (var2 == null) {
                  try {
                     if (FileDownloadLog.NEED_LOG) {
                        FileDownloadLog.d(this, "No listener for this event %s", var4);
                     }
                  } catch (Throwable var32) {
                     var10000 = var32;
                     boolean var37 = false;
                     break label233;
                  }

                  label224:
                  try {
                     // $VF: monitorexit
                     return false;
                  } catch (Throwable var31) {
                     var10000 = var31;
                     boolean var38 = false;
                     break label224;
                  }
               } else {
                  label232:
                  try {
                     // $VF: monitorexit
                     break label229;
                  } catch (Throwable var33) {
                     var10000 = var33;
                     boolean var39 = false;
                     break label232;
                  }
               }
            }

            while (true) {
               Throwable var35 = var10000;

               try {
                  // $VF: monitorexit
                  throw var35;
               } catch (Throwable var30) {
                  var10000 = var30;
                  boolean var40 = false;
                  continue;
               }
            }
         }

         this.trigger(var2, var1);
         return true;
      }
   }

   @Override
   public boolean removeListener(String param1, IDownloadListener param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: getstatic com/liulishuo/filedownloader/util/FileDownloadLog.NEED_LOG Z
      // 03: ifeq 14
      // 06: aload 0
      // 07: ldc "removeListener %s"
      // 09: bipush 1
      // 0a: anewarray 4
      // 0d: dup
      // 0e: bipush 0
      // 0f: aload 1
      // 10: aastore
      // 11: invokestatic com/liulishuo/filedownloader/util/FileDownloadLog.v (Ljava/lang/Object;Ljava/lang/String;[Ljava/lang/Object;)V
      // 14: aload 0
      // 15: getfield com/liulishuo/filedownloader/event/DownloadEventPoolImpl.listenersMap Ljava/util/HashMap;
      // 18: aload 1
      // 19: invokevirtual java/util/HashMap.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 1c: checkcast java/util/LinkedList
      // 1f: astore 5
      // 21: aload 5
      // 23: astore 4
      // 25: aload 5
      // 27: ifnonnull 4c
      // 2a: aload 1
      // 2b: invokevirtual java/lang/String.intern ()Ljava/lang/String;
      // 2e: astore 5
      // 30: aload 5
      // 32: monitorenter
      // 33: aload 0
      // 34: getfield com/liulishuo/filedownloader/event/DownloadEventPoolImpl.listenersMap Ljava/util/HashMap;
      // 37: aload 1
      // 38: invokevirtual java/util/HashMap.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 3b: checkcast java/util/LinkedList
      // 3e: astore 4
      // 40: aload 5
      // 42: monitorexit
      // 43: goto 4c
      // 46: astore 1
      // 47: aload 5
      // 49: monitorexit
      // 4a: aload 1
      // 4b: athrow
      // 4c: aload 4
      // 4e: ifnull 84
      // 51: aload 2
      // 52: ifnonnull 58
      // 55: goto 84
      // 58: aload 1
      // 59: invokevirtual java/lang/String.intern ()Ljava/lang/String;
      // 5c: astore 5
      // 5e: aload 5
      // 60: monitorenter
      // 61: aload 4
      // 63: aload 2
      // 64: invokevirtual java/util/LinkedList.remove (Ljava/lang/Object;)Z
      // 67: istore 3
      // 68: aload 4
      // 6a: invokevirtual java/util/LinkedList.size ()I
      // 6d: ifgt 79
      // 70: aload 0
      // 71: getfield com/liulishuo/filedownloader/event/DownloadEventPoolImpl.listenersMap Ljava/util/HashMap;
      // 74: aload 1
      // 75: invokevirtual java/util/HashMap.remove (Ljava/lang/Object;)Ljava/lang/Object;
      // 78: pop
      // 79: aload 5
      // 7b: monitorexit
      // 7c: iload 3
      // 7d: ireturn
      // 7e: astore 1
      // 7f: aload 5
      // 81: monitorexit
      // 82: aload 1
      // 83: athrow
      // 84: bipush 0
      // 85: ireturn
   }
}
