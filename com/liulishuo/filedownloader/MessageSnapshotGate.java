package com.liulishuo.filedownloader;

import com.liulishuo.filedownloader.message.MessageSnapshot;
import com.liulishuo.filedownloader.message.MessageSnapshotFlow;
import com.liulishuo.filedownloader.util.FileDownloadLog;
import java.util.List;

public class MessageSnapshotGate implements MessageSnapshotFlow.MessageReceiver {
   private boolean transmitMessage(List<BaseDownloadTask.IRunningTask> param1, MessageSnapshot param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 000: aload 1
      // 001: invokeinterface java/util/List.size ()I 1
      // 006: bipush 1
      // 007: if_icmple 068
      // 00a: aload 2
      // 00b: invokevirtual com/liulishuo/filedownloader/message/MessageSnapshot.getStatus ()B
      // 00e: bipush -3
      // 010: if_icmpne 068
      // 013: aload 1
      // 014: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 019: astore 5
      // 01b: aload 5
      // 01d: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 022: ifeq 068
      // 025: aload 5
      // 027: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 02c: checkcast com/liulishuo/filedownloader/BaseDownloadTask$IRunningTask
      // 02f: astore 6
      // 031: aload 6
      // 033: invokeinterface com/liulishuo/filedownloader/BaseDownloadTask$IRunningTask.getPauseLock ()Ljava/lang/Object; 1
      // 038: astore 4
      // 03a: aload 4
      // 03c: monitorenter
      // 03d: aload 6
      // 03f: invokeinterface com/liulishuo/filedownloader/BaseDownloadTask$IRunningTask.getMessageHandler ()Lcom/liulishuo/filedownloader/ITaskHunter$IMessageHandler; 1
      // 044: aload 2
      // 045: invokeinterface com/liulishuo/filedownloader/ITaskHunter$IMessageHandler.updateMoreLikelyCompleted (Lcom/liulishuo/filedownloader/message/MessageSnapshot;)Z 2
      // 04a: ifeq 05c
      // 04d: aload 0
      // 04e: ldc "updateMoreLikelyCompleted"
      // 050: bipush 0
      // 051: anewarray 4
      // 054: invokestatic com/liulishuo/filedownloader/util/FileDownloadLog.d (Ljava/lang/Object;Ljava/lang/String;[Ljava/lang/Object;)V
      // 057: aload 4
      // 059: monitorexit
      // 05a: bipush 1
      // 05b: ireturn
      // 05c: aload 4
      // 05e: monitorexit
      // 05f: goto 01b
      // 062: astore 1
      // 063: aload 4
      // 065: monitorexit
      // 066: aload 1
      // 067: athrow
      // 068: aload 1
      // 069: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 06e: astore 5
      // 070: aload 5
      // 072: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 077: ifeq 0bd
      // 07a: aload 5
      // 07c: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 081: checkcast com/liulishuo/filedownloader/BaseDownloadTask$IRunningTask
      // 084: astore 6
      // 086: aload 6
      // 088: invokeinterface com/liulishuo/filedownloader/BaseDownloadTask$IRunningTask.getPauseLock ()Ljava/lang/Object; 1
      // 08d: astore 4
      // 08f: aload 4
      // 091: monitorenter
      // 092: aload 6
      // 094: invokeinterface com/liulishuo/filedownloader/BaseDownloadTask$IRunningTask.getMessageHandler ()Lcom/liulishuo/filedownloader/ITaskHunter$IMessageHandler; 1
      // 099: aload 2
      // 09a: invokeinterface com/liulishuo/filedownloader/ITaskHunter$IMessageHandler.updateKeepFlow (Lcom/liulishuo/filedownloader/message/MessageSnapshot;)Z 2
      // 09f: ifeq 0b1
      // 0a2: aload 0
      // 0a3: ldc "updateKeepFlow"
      // 0a5: bipush 0
      // 0a6: anewarray 4
      // 0a9: invokestatic com/liulishuo/filedownloader/util/FileDownloadLog.d (Ljava/lang/Object;Ljava/lang/String;[Ljava/lang/Object;)V
      // 0ac: aload 4
      // 0ae: monitorexit
      // 0af: bipush 1
      // 0b0: ireturn
      // 0b1: aload 4
      // 0b3: monitorexit
      // 0b4: goto 070
      // 0b7: astore 1
      // 0b8: aload 4
      // 0ba: monitorexit
      // 0bb: aload 1
      // 0bc: athrow
      // 0bd: bipush -4
      // 0bf: aload 2
      // 0c0: invokevirtual com/liulishuo/filedownloader/message/MessageSnapshot.getStatus ()B
      // 0c3: if_icmpne 11b
      // 0c6: aload 1
      // 0c7: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 0cc: astore 5
      // 0ce: aload 5
      // 0d0: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0d5: ifeq 11b
      // 0d8: aload 5
      // 0da: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0df: checkcast com/liulishuo/filedownloader/BaseDownloadTask$IRunningTask
      // 0e2: astore 6
      // 0e4: aload 6
      // 0e6: invokeinterface com/liulishuo/filedownloader/BaseDownloadTask$IRunningTask.getPauseLock ()Ljava/lang/Object; 1
      // 0eb: astore 4
      // 0ed: aload 4
      // 0ef: monitorenter
      // 0f0: aload 6
      // 0f2: invokeinterface com/liulishuo/filedownloader/BaseDownloadTask$IRunningTask.getMessageHandler ()Lcom/liulishuo/filedownloader/ITaskHunter$IMessageHandler; 1
      // 0f7: aload 2
      // 0f8: invokeinterface com/liulishuo/filedownloader/ITaskHunter$IMessageHandler.updateSameFilePathTaskRunning (Lcom/liulishuo/filedownloader/message/MessageSnapshot;)Z 2
      // 0fd: ifeq 10f
      // 100: aload 0
      // 101: ldc "updateSampleFilePathTaskRunning"
      // 103: bipush 0
      // 104: anewarray 4
      // 107: invokestatic com/liulishuo/filedownloader/util/FileDownloadLog.d (Ljava/lang/Object;Ljava/lang/String;[Ljava/lang/Object;)V
      // 10a: aload 4
      // 10c: monitorexit
      // 10d: bipush 1
      // 10e: ireturn
      // 10f: aload 4
      // 111: monitorexit
      // 112: goto 0ce
      // 115: astore 1
      // 116: aload 4
      // 118: monitorexit
      // 119: aload 1
      // 11a: athrow
      // 11b: aload 1
      // 11c: invokeinterface java/util/List.size ()I 1
      // 121: bipush 1
      // 122: if_icmpne 15c
      // 125: aload 1
      // 126: bipush 0
      // 127: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 12c: checkcast com/liulishuo/filedownloader/BaseDownloadTask$IRunningTask
      // 12f: astore 4
      // 131: aload 4
      // 133: invokeinterface com/liulishuo/filedownloader/BaseDownloadTask$IRunningTask.getPauseLock ()Ljava/lang/Object; 1
      // 138: astore 1
      // 139: aload 1
      // 13a: monitorenter
      // 13b: aload 0
      // 13c: ldc "updateKeepAhead"
      // 13e: bipush 0
      // 13f: anewarray 4
      // 142: invokestatic com/liulishuo/filedownloader/util/FileDownloadLog.d (Ljava/lang/Object;Ljava/lang/String;[Ljava/lang/Object;)V
      // 145: aload 4
      // 147: invokeinterface com/liulishuo/filedownloader/BaseDownloadTask$IRunningTask.getMessageHandler ()Lcom/liulishuo/filedownloader/ITaskHunter$IMessageHandler; 1
      // 14c: aload 2
      // 14d: invokeinterface com/liulishuo/filedownloader/ITaskHunter$IMessageHandler.updateKeepAhead (Lcom/liulishuo/filedownloader/message/MessageSnapshot;)Z 2
      // 152: istore 3
      // 153: aload 1
      // 154: monitorexit
      // 155: iload 3
      // 156: ireturn
      // 157: astore 2
      // 158: aload 1
      // 159: monitorexit
      // 15a: aload 2
      // 15b: athrow
      // 15c: bipush 0
      // 15d: ireturn
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void receive(MessageSnapshot var1) {
      String var2 = Integer.toString(var1.getId()).intern();
      synchronized (var2){} // $VF: monitorenter 

      Throwable var10000;
      label363: {
         label362: {
            label367: {
               List var4;
               try {
                  var4 = FileDownloadList.getImpl().getReceiveServiceTaskList(var1.getId());
                  if (var4.size() <= 0) {
                     break label367;
                  }

                  BaseDownloadTask var3 = ((BaseDownloadTask.IRunningTask)var4.get(0)).getOrigin();
                  if (FileDownloadLog.NEED_LOG) {
                     FileDownloadLog.d(this, "~~~callback %s old[%s] new[%s] %d", var1.getId(), var3.getStatus(), var1.getStatus(), var4.size());
                  }
               } catch (Throwable var61) {
                  var10000 = var61;
                  boolean var10001 = false;
                  break label363;
               }

               StringBuilder var64;
               try {
                  if (this.transmitMessage(var4, var1)) {
                     break label362;
                  }

                  StringBuilder var5 = new StringBuilder();
                  var5.append("The event isn't consumed, id:");
                  var5.append(var1.getId());
                  var5.append(" status:");
                  var5.append(var1.getStatus());
                  var5.append(" task-count:");
                  var5.append(var4.size());
                  var64 = new StringBuilder(var5.toString());
                  var65 = var4.iterator();
               } catch (Throwable var59) {
                  var10000 = var59;
                  boolean var66 = false;
                  break label363;
               }

               while (true) {
                  try {
                     if (var65.hasNext()) {
                        BaseDownloadTask.IRunningTask var62 = (BaseDownloadTask.IRunningTask)var65.next();
                        var64.append(" | ");
                        var64.append(var62.getOrigin().getStatus());
                        continue;
                     }
                  } catch (Throwable var60) {
                     var10000 = var60;
                     boolean var67 = false;
                     break label363;
                  }

                  try {
                     FileDownloadLog.i(this, var64.toString());
                     break label362;
                  } catch (Throwable var58) {
                     var10000 = var58;
                     boolean var68 = false;
                     break label363;
                  }
               }
            }

            try {
               FileDownloadLog.i(this, "Receive the event %d, but there isn't any running task in the upper layer", var1.getStatus());
            } catch (Throwable var57) {
               var10000 = var57;
               boolean var69 = false;
               break label363;
            }
         }

         label338:
         try {
            // $VF: monitorexit
            return;
         } catch (Throwable var56) {
            var10000 = var56;
            boolean var70 = false;
            break label338;
         }
      }

      while (true) {
         Throwable var63 = var10000;

         try {
            // $VF: monitorexit
            throw var63;
         } catch (Throwable var55) {
            var10000 = var55;
            boolean var71 = false;
            continue;
         }
      }
   }
}
