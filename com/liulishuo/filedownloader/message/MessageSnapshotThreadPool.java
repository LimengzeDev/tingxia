package com.liulishuo.filedownloader.message;

import com.liulishuo.filedownloader.util.FileDownloadExecutors;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

public class MessageSnapshotThreadPool {
   private final List<MessageSnapshotThreadPool.FlowSingleExecutor> executorList;
   private final MessageSnapshotFlow.MessageReceiver receiver;

   MessageSnapshotThreadPool(int var1, MessageSnapshotFlow.MessageReceiver var2) {
      this.receiver = var2;
      this.executorList = new ArrayList<>();

      for (int var3 = 0; var3 < var1; var3++) {
         this.executorList.add(new MessageSnapshotThreadPool.FlowSingleExecutor(this, var3));
      }
   }

   public void execute(MessageSnapshot param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aconst_null
      // 001: astore 6
      // 003: aconst_null
      // 004: astore 5
      // 006: aconst_null
      // 007: astore 7
      // 009: aload 5
      // 00b: astore 4
      // 00d: aload 0
      // 00e: getfield com/liulishuo/filedownloader/message/MessageSnapshotThreadPool.executorList Ljava/util/List;
      // 011: astore 8
      // 013: aload 5
      // 015: astore 4
      // 017: aload 8
      // 019: monitorenter
      // 01a: aload 6
      // 01c: astore 4
      // 01e: aload 1
      // 01f: invokevirtual com/liulishuo/filedownloader/message/MessageSnapshot.getId ()I
      // 022: istore 3
      // 023: aload 6
      // 025: astore 4
      // 027: aload 0
      // 028: getfield com/liulishuo/filedownloader/message/MessageSnapshotThreadPool.executorList Ljava/util/List;
      // 02b: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 030: astore 9
      // 032: aload 7
      // 034: astore 5
      // 036: aload 6
      // 038: astore 4
      // 03a: aload 9
      // 03c: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 041: ifeq 069
      // 044: aload 6
      // 046: astore 4
      // 048: aload 9
      // 04a: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 04f: checkcast com/liulishuo/filedownloader/message/MessageSnapshotThreadPool$FlowSingleExecutor
      // 052: astore 5
      // 054: aload 6
      // 056: astore 4
      // 058: aload 5
      // 05a: invokestatic com/liulishuo/filedownloader/message/MessageSnapshotThreadPool$FlowSingleExecutor.access$000 (Lcom/liulishuo/filedownloader/message/MessageSnapshotThreadPool$FlowSingleExecutor;)Ljava/util/List;
      // 05d: iload 3
      // 05e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 061: invokeinterface java/util/List.contains (Ljava/lang/Object;)Z 2
      // 066: ifeq 032
      // 069: aload 5
      // 06b: astore 6
      // 06d: aload 5
      // 06f: ifnonnull 0e5
      // 072: bipush 0
      // 073: istore 2
      // 074: aload 5
      // 076: astore 4
      // 078: aload 0
      // 079: getfield com/liulishuo/filedownloader/message/MessageSnapshotThreadPool.executorList Ljava/util/List;
      // 07c: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 081: astore 7
      // 083: aload 5
      // 085: astore 6
      // 087: aload 5
      // 089: astore 4
      // 08b: aload 7
      // 08d: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 092: ifeq 0e5
      // 095: aload 5
      // 097: astore 4
      // 099: aload 7
      // 09b: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0a0: checkcast com/liulishuo/filedownloader/message/MessageSnapshotThreadPool$FlowSingleExecutor
      // 0a3: astore 6
      // 0a5: aload 5
      // 0a7: astore 4
      // 0a9: aload 6
      // 0ab: invokestatic com/liulishuo/filedownloader/message/MessageSnapshotThreadPool$FlowSingleExecutor.access$000 (Lcom/liulishuo/filedownloader/message/MessageSnapshotThreadPool$FlowSingleExecutor;)Ljava/util/List;
      // 0ae: invokeinterface java/util/List.size ()I 1
      // 0b3: ifgt 0b9
      // 0b6: goto 0e5
      // 0b9: iload 2
      // 0ba: ifeq 0cf
      // 0bd: aload 5
      // 0bf: astore 4
      // 0c1: aload 6
      // 0c3: invokestatic com/liulishuo/filedownloader/message/MessageSnapshotThreadPool$FlowSingleExecutor.access$000 (Lcom/liulishuo/filedownloader/message/MessageSnapshotThreadPool$FlowSingleExecutor;)Ljava/util/List;
      // 0c6: invokeinterface java/util/List.size ()I 1
      // 0cb: iload 2
      // 0cc: if_icmpge 083
      // 0cf: aload 5
      // 0d1: astore 4
      // 0d3: aload 6
      // 0d5: invokestatic com/liulishuo/filedownloader/message/MessageSnapshotThreadPool$FlowSingleExecutor.access$000 (Lcom/liulishuo/filedownloader/message/MessageSnapshotThreadPool$FlowSingleExecutor;)Ljava/util/List;
      // 0d8: invokeinterface java/util/List.size ()I 1
      // 0dd: istore 2
      // 0de: aload 6
      // 0e0: astore 5
      // 0e2: goto 083
      // 0e5: aload 6
      // 0e7: astore 4
      // 0e9: aload 6
      // 0eb: iload 3
      // 0ec: invokevirtual com/liulishuo/filedownloader/message/MessageSnapshotThreadPool$FlowSingleExecutor.enqueue (I)V
      // 0ef: aload 6
      // 0f1: astore 4
      // 0f3: aload 8
      // 0f5: monitorexit
      // 0f6: aload 6
      // 0f8: aload 1
      // 0f9: invokevirtual com/liulishuo/filedownloader/message/MessageSnapshotThreadPool$FlowSingleExecutor.execute (Lcom/liulishuo/filedownloader/message/MessageSnapshot;)V
      // 0fc: return
      // 0fd: astore 5
      // 0ff: aload 8
      // 101: monitorexit
      // 102: aload 5
      // 104: athrow
      // 105: astore 5
      // 107: aload 4
      // 109: aload 1
      // 10a: invokevirtual com/liulishuo/filedownloader/message/MessageSnapshotThreadPool$FlowSingleExecutor.execute (Lcom/liulishuo/filedownloader/message/MessageSnapshot;)V
      // 10d: aload 5
      // 10f: athrow
   }

   public class FlowSingleExecutor {
      private final List<Integer> enQueueTaskIdList;
      private final Executor mExecutor;
      final MessageSnapshotThreadPool this$0;

      public FlowSingleExecutor(MessageSnapshotThreadPool var1, int var2) {
         this.this$0 = var1;
         this.enQueueTaskIdList = new ArrayList<>();
         StringBuilder var3 = new StringBuilder();
         var3.append("Flow-");
         var3.append(var2);
         this.mExecutor = FileDownloadExecutors.newDefaultThreadPool(1, var3.toString());
      }

      public void enqueue(int var1) {
         this.enQueueTaskIdList.add(var1);
      }

      public void execute(MessageSnapshot var1) {
         this.mExecutor.execute(new Runnable(this, var1) {
            final MessageSnapshotThreadPool.FlowSingleExecutor this$1;
            final MessageSnapshot val$snapshot;

            {
               this.this$1 = var1;
               this.val$snapshot = var2;
            }

            @Override
            public void run() {
               this.this$1.this$0.receiver.receive(this.val$snapshot);
               this.this$1.enQueueTaskIdList.remove(Integer.valueOf(this.val$snapshot.getId()));
            }
         });
      }
   }
}
