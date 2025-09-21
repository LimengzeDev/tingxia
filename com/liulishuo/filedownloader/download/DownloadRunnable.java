package com.liulishuo.filedownloader.download;

import com.liulishuo.filedownloader.database.FileDownloadDatabase;
import com.liulishuo.filedownloader.model.ConnectionModel;
import com.liulishuo.filedownloader.model.FileDownloadHeader;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import com.liulishuo.filedownloader.util.FileDownloadUtils;

public class DownloadRunnable implements Runnable {
   private final ProcessCallback callback;
   private final ConnectTask connectTask;
   final int connectionIndex;
   private final int downloadId;
   private FetchDataTask fetchDataTask;
   private final boolean isWifiRequired;
   private final String path;
   private volatile boolean paused;

   private DownloadRunnable(int var1, int var2, ConnectTask var3, ProcessCallback var4, boolean var5, String var6) {
      this.downloadId = var1;
      this.connectionIndex = var2;
      this.paused = false;
      this.callback = var4;
      this.path = var6;
      this.connectTask = var3;
      this.isWifiRequired = var5;
   }

   private long getDownloadedOffset() {
      FileDownloadDatabase var1 = CustomComponentHolder.getImpl().getDatabaseInstance();
      if (this.connectionIndex >= 0) {
         for (ConnectionModel var3 : var1.findConnectionModel(this.downloadId)) {
            if (var3.getIndex() == this.connectionIndex) {
               return var3.getCurrentOffset();
            }
         }
      } else {
         FileDownloadModel var4 = var1.find(this.downloadId);
         if (var4 != null) {
            return var4.getSoFar();
         }
      }

      return 0L;
   }

   public void discard() {
      this.pause();
   }

   public void pause() {
      this.paused = true;
      FetchDataTask var1 = this.fetchDataTask;
      if (var1 != null) {
         var1.pause();
      }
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
      // 006: getfield com/liulishuo/filedownloader/download/DownloadRunnable.connectTask Lcom/liulishuo/filedownloader/download/ConnectTask;
      // 009: invokevirtual com/liulishuo/filedownloader/download/ConnectTask.getProfile ()Lcom/liulishuo/filedownloader/download/ConnectionProfile;
      // 00c: getfield com/liulishuo/filedownloader/download/ConnectionProfile.currentOffset J
      // 00f: lstore 3
      // 010: aconst_null
      // 011: astore 5
      // 013: bipush 0
      // 014: istore 1
      // 015: aload 5
      // 017: astore 6
      // 019: aload 0
      // 01a: getfield com/liulishuo/filedownloader/download/DownloadRunnable.paused Z
      // 01d: istore 2
      // 01e: iload 2
      // 01f: ifeq 02f
      // 022: aload 5
      // 024: ifnull 02e
      // 027: aload 5
      // 029: invokeinterface com/liulishuo/filedownloader/connection/FileDownloadConnection.ending ()V 1
      // 02e: return
      // 02f: aload 5
      // 031: astore 9
      // 033: aload 5
      // 035: astore 8
      // 037: aload 5
      // 039: astore 10
      // 03b: aload 5
      // 03d: astore 7
      // 03f: aload 5
      // 041: astore 6
      // 043: aload 0
      // 044: getfield com/liulishuo/filedownloader/download/DownloadRunnable.connectTask Lcom/liulishuo/filedownloader/download/ConnectTask;
      // 047: invokevirtual com/liulishuo/filedownloader/download/ConnectTask.connect ()Lcom/liulishuo/filedownloader/connection/FileDownloadConnection;
      // 04a: astore 5
      // 04c: aload 5
      // 04e: astore 9
      // 050: aload 5
      // 052: astore 8
      // 054: aload 5
      // 056: astore 10
      // 058: aload 5
      // 05a: astore 7
      // 05c: aload 5
      // 05e: astore 6
      // 060: aload 5
      // 062: invokeinterface com/liulishuo/filedownloader/connection/FileDownloadConnection.getResponseCode ()I 1
      // 067: istore 1
      // 068: aload 5
      // 06a: astore 9
      // 06c: aload 5
      // 06e: astore 8
      // 070: aload 5
      // 072: astore 10
      // 074: aload 5
      // 076: astore 7
      // 078: aload 5
      // 07a: astore 6
      // 07c: getstatic com/liulishuo/filedownloader/util/FileDownloadLog.NEED_LOG Z
      // 07f: ifeq 0c5
      // 082: aload 5
      // 084: astore 9
      // 086: aload 5
      // 088: astore 8
      // 08a: aload 5
      // 08c: astore 10
      // 08e: aload 5
      // 090: astore 7
      // 092: aload 5
      // 094: astore 6
      // 096: aload 0
      // 097: ldc "the connection[%d] for %d, is connected %s with code[%d]"
      // 099: bipush 4
      // 09a: anewarray 4
      // 09d: dup
      // 09e: bipush 0
      // 09f: aload 0
      // 0a0: getfield com/liulishuo/filedownloader/download/DownloadRunnable.connectionIndex I
      // 0a3: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0a6: aastore
      // 0a7: dup
      // 0a8: bipush 1
      // 0a9: aload 0
      // 0aa: getfield com/liulishuo/filedownloader/download/DownloadRunnable.downloadId I
      // 0ad: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0b0: aastore
      // 0b1: dup
      // 0b2: bipush 2
      // 0b3: aload 0
      // 0b4: getfield com/liulishuo/filedownloader/download/DownloadRunnable.connectTask Lcom/liulishuo/filedownloader/download/ConnectTask;
      // 0b7: invokevirtual com/liulishuo/filedownloader/download/ConnectTask.getProfile ()Lcom/liulishuo/filedownloader/download/ConnectionProfile;
      // 0ba: aastore
      // 0bb: dup
      // 0bc: bipush 3
      // 0bd: iload 1
      // 0be: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0c1: aastore
      // 0c2: invokestatic com/liulishuo/filedownloader/util/FileDownloadLog.d (Ljava/lang/Object;Ljava/lang/String;[Ljava/lang/Object;)V
      // 0c5: iload 1
      // 0c6: sipush 206
      // 0c9: if_icmpeq 157
      // 0cc: iload 1
      // 0cd: sipush 200
      // 0d0: if_icmpne 0d6
      // 0d3: goto 157
      // 0d6: aload 5
      // 0d8: astore 9
      // 0da: aload 5
      // 0dc: astore 8
      // 0de: aload 5
      // 0e0: astore 10
      // 0e2: aload 5
      // 0e4: astore 7
      // 0e6: aload 5
      // 0e8: astore 6
      // 0ea: new java/net/SocketException
      // 0ed: astore 11
      // 0ef: aload 5
      // 0f1: astore 9
      // 0f3: aload 5
      // 0f5: astore 8
      // 0f7: aload 5
      // 0f9: astore 10
      // 0fb: aload 5
      // 0fd: astore 7
      // 0ff: aload 5
      // 101: astore 6
      // 103: aload 11
      // 105: ldc "Connection failed with request[%s] response[%s] http-state[%d] on task[%d-%d], which is changed after verify connection, so please try again."
      // 107: bipush 5
      // 108: anewarray 4
      // 10b: dup
      // 10c: bipush 0
      // 10d: aload 0
      // 10e: getfield com/liulishuo/filedownloader/download/DownloadRunnable.connectTask Lcom/liulishuo/filedownloader/download/ConnectTask;
      // 111: invokevirtual com/liulishuo/filedownloader/download/ConnectTask.getRequestHeader ()Ljava/util/Map;
      // 114: aastore
      // 115: dup
      // 116: bipush 1
      // 117: aload 5
      // 119: invokeinterface com/liulishuo/filedownloader/connection/FileDownloadConnection.getResponseHeaderFields ()Ljava/util/Map; 1
      // 11e: aastore
      // 11f: dup
      // 120: bipush 2
      // 121: iload 1
      // 122: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 125: aastore
      // 126: dup
      // 127: bipush 3
      // 128: aload 0
      // 129: getfield com/liulishuo/filedownloader/download/DownloadRunnable.downloadId I
      // 12c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 12f: aastore
      // 130: dup
      // 131: bipush 4
      // 132: aload 0
      // 133: getfield com/liulishuo/filedownloader/download/DownloadRunnable.connectionIndex I
      // 136: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 139: aastore
      // 13a: invokestatic com/liulishuo/filedownloader/util/FileDownloadUtils.formatString (Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
      // 13d: invokespecial java/net/SocketException.<init> (Ljava/lang/String;)V
      // 140: aload 5
      // 142: astore 9
      // 144: aload 5
      // 146: astore 8
      // 148: aload 5
      // 14a: astore 10
      // 14c: aload 5
      // 14e: astore 7
      // 150: aload 5
      // 152: astore 6
      // 154: aload 11
      // 156: athrow
      // 157: aload 5
      // 159: astore 6
      // 15b: new com/liulishuo/filedownloader/download/FetchDataTask$Builder
      // 15e: astore 7
      // 160: aload 5
      // 162: astore 6
      // 164: aload 7
      // 166: invokespecial com/liulishuo/filedownloader/download/FetchDataTask$Builder.<init> ()V
      // 169: aload 5
      // 16b: astore 6
      // 16d: aload 0
      // 16e: getfield com/liulishuo/filedownloader/download/DownloadRunnable.paused Z
      // 171: istore 2
      // 172: iload 2
      // 173: ifeq 183
      // 176: aload 5
      // 178: ifnull 182
      // 17b: aload 5
      // 17d: invokeinterface com/liulishuo/filedownloader/connection/FileDownloadConnection.ending ()V 1
      // 182: return
      // 183: aload 5
      // 185: astore 6
      // 187: aload 7
      // 189: aload 0
      // 18a: getfield com/liulishuo/filedownloader/download/DownloadRunnable.downloadId I
      // 18d: invokevirtual com/liulishuo/filedownloader/download/FetchDataTask$Builder.setDownloadId (I)Lcom/liulishuo/filedownloader/download/FetchDataTask$Builder;
      // 190: aload 0
      // 191: getfield com/liulishuo/filedownloader/download/DownloadRunnable.connectionIndex I
      // 194: invokevirtual com/liulishuo/filedownloader/download/FetchDataTask$Builder.setConnectionIndex (I)Lcom/liulishuo/filedownloader/download/FetchDataTask$Builder;
      // 197: aload 0
      // 198: getfield com/liulishuo/filedownloader/download/DownloadRunnable.callback Lcom/liulishuo/filedownloader/download/ProcessCallback;
      // 19b: invokevirtual com/liulishuo/filedownloader/download/FetchDataTask$Builder.setCallback (Lcom/liulishuo/filedownloader/download/ProcessCallback;)Lcom/liulishuo/filedownloader/download/FetchDataTask$Builder;
      // 19e: aload 0
      // 19f: invokevirtual com/liulishuo/filedownloader/download/FetchDataTask$Builder.setHost (Lcom/liulishuo/filedownloader/download/DownloadRunnable;)Lcom/liulishuo/filedownloader/download/FetchDataTask$Builder;
      // 1a2: aload 0
      // 1a3: getfield com/liulishuo/filedownloader/download/DownloadRunnable.isWifiRequired Z
      // 1a6: invokevirtual com/liulishuo/filedownloader/download/FetchDataTask$Builder.setWifiRequired (Z)Lcom/liulishuo/filedownloader/download/FetchDataTask$Builder;
      // 1a9: aload 5
      // 1ab: invokevirtual com/liulishuo/filedownloader/download/FetchDataTask$Builder.setConnection (Lcom/liulishuo/filedownloader/connection/FileDownloadConnection;)Lcom/liulishuo/filedownloader/download/FetchDataTask$Builder;
      // 1ae: aload 0
      // 1af: getfield com/liulishuo/filedownloader/download/DownloadRunnable.connectTask Lcom/liulishuo/filedownloader/download/ConnectTask;
      // 1b2: invokevirtual com/liulishuo/filedownloader/download/ConnectTask.getProfile ()Lcom/liulishuo/filedownloader/download/ConnectionProfile;
      // 1b5: invokevirtual com/liulishuo/filedownloader/download/FetchDataTask$Builder.setConnectionProfile (Lcom/liulishuo/filedownloader/download/ConnectionProfile;)Lcom/liulishuo/filedownloader/download/FetchDataTask$Builder;
      // 1b8: aload 0
      // 1b9: getfield com/liulishuo/filedownloader/download/DownloadRunnable.path Ljava/lang/String;
      // 1bc: invokevirtual com/liulishuo/filedownloader/download/FetchDataTask$Builder.setPath (Ljava/lang/String;)Lcom/liulishuo/filedownloader/download/FetchDataTask$Builder;
      // 1bf: invokevirtual com/liulishuo/filedownloader/download/FetchDataTask$Builder.build ()Lcom/liulishuo/filedownloader/download/FetchDataTask;
      // 1c2: astore 7
      // 1c4: aload 5
      // 1c6: astore 6
      // 1c8: aload 0
      // 1c9: aload 7
      // 1cb: putfield com/liulishuo/filedownloader/download/DownloadRunnable.fetchDataTask Lcom/liulishuo/filedownloader/download/FetchDataTask;
      // 1ce: aload 5
      // 1d0: astore 6
      // 1d2: aload 7
      // 1d4: invokevirtual com/liulishuo/filedownloader/download/FetchDataTask.run ()V
      // 1d7: aload 5
      // 1d9: astore 6
      // 1db: aload 0
      // 1dc: getfield com/liulishuo/filedownloader/download/DownloadRunnable.paused Z
      // 1df: ifeq 1ed
      // 1e2: aload 5
      // 1e4: astore 6
      // 1e6: aload 0
      // 1e7: getfield com/liulishuo/filedownloader/download/DownloadRunnable.fetchDataTask Lcom/liulishuo/filedownloader/download/FetchDataTask;
      // 1ea: invokevirtual com/liulishuo/filedownloader/download/FetchDataTask.pause ()V
      // 1ed: aload 5
      // 1ef: ifnull 2fd
      // 1f2: goto 2f6
      // 1f5: astore 6
      // 1f7: goto 206
      // 1fa: astore 6
      // 1fc: goto 206
      // 1ff: astore 6
      // 201: goto 206
      // 204: astore 6
      // 206: bipush 1
      // 207: istore 1
      // 208: aload 6
      // 20a: astore 7
      // 20c: goto 253
      // 20f: astore 6
      // 211: aload 9
      // 213: astore 5
      // 215: goto 230
      // 218: astore 6
      // 21a: aload 8
      // 21c: astore 5
      // 21e: goto 230
      // 221: astore 6
      // 223: aload 10
      // 225: astore 5
      // 227: goto 230
      // 22a: astore 6
      // 22c: aload 7
      // 22e: astore 5
      // 230: bipush 0
      // 231: istore 1
      // 232: aload 6
      // 234: astore 7
      // 236: goto 253
      // 239: astore 5
      // 23b: goto 2fe
      // 23e: astore 6
      // 240: goto 24f
      // 243: astore 6
      // 245: goto 24f
      // 248: astore 6
      // 24a: goto 24f
      // 24d: astore 6
      // 24f: aload 6
      // 251: astore 7
      // 253: aload 5
      // 255: astore 6
      // 257: aload 0
      // 258: getfield com/liulishuo/filedownloader/download/DownloadRunnable.callback Lcom/liulishuo/filedownloader/download/ProcessCallback;
      // 25b: aload 7
      // 25d: invokeinterface com/liulishuo/filedownloader/download/ProcessCallback.isRetry (Ljava/lang/Exception;)Z 2
      // 262: ifeq 2e2
      // 265: iload 1
      // 266: ifeq 29e
      // 269: aload 5
      // 26b: astore 6
      // 26d: aload 0
      // 26e: getfield com/liulishuo/filedownloader/download/DownloadRunnable.fetchDataTask Lcom/liulishuo/filedownloader/download/FetchDataTask;
      // 271: ifnonnull 29e
      // 274: aload 5
      // 276: astore 6
      // 278: aload 0
      // 279: ldc "it is valid to retry and connection is valid but create fetch-data-task failed, so give up directly with %s"
      // 27b: bipush 1
      // 27c: anewarray 4
      // 27f: dup
      // 280: bipush 0
      // 281: aload 7
      // 283: aastore
      // 284: invokestatic com/liulishuo/filedownloader/util/FileDownloadLog.w (Ljava/lang/Object;Ljava/lang/String;[Ljava/lang/Object;)V
      // 287: aload 5
      // 289: astore 6
      // 28b: aload 0
      // 28c: getfield com/liulishuo/filedownloader/download/DownloadRunnable.callback Lcom/liulishuo/filedownloader/download/ProcessCallback;
      // 28f: aload 7
      // 291: invokeinterface com/liulishuo/filedownloader/download/ProcessCallback.onError (Ljava/lang/Exception;)V 2
      // 296: aload 5
      // 298: ifnull 2fd
      // 29b: goto 2f6
      // 29e: aload 5
      // 2a0: astore 6
      // 2a2: aload 0
      // 2a3: getfield com/liulishuo/filedownloader/download/DownloadRunnable.fetchDataTask Lcom/liulishuo/filedownloader/download/FetchDataTask;
      // 2a6: ifnull 2c4
      // 2a9: aload 5
      // 2ab: astore 6
      // 2ad: aload 0
      // 2ae: invokespecial com/liulishuo/filedownloader/download/DownloadRunnable.getDownloadedOffset ()J
      // 2b1: lstore 3
      // 2b2: lload 3
      // 2b3: lconst_0
      // 2b4: lcmp
      // 2b5: ifle 2c4
      // 2b8: aload 5
      // 2ba: astore 6
      // 2bc: aload 0
      // 2bd: getfield com/liulishuo/filedownloader/download/DownloadRunnable.connectTask Lcom/liulishuo/filedownloader/download/ConnectTask;
      // 2c0: lload 3
      // 2c1: invokevirtual com/liulishuo/filedownloader/download/ConnectTask.updateConnectionProfile (J)V
      // 2c4: aload 5
      // 2c6: astore 6
      // 2c8: aload 0
      // 2c9: getfield com/liulishuo/filedownloader/download/DownloadRunnable.callback Lcom/liulishuo/filedownloader/download/ProcessCallback;
      // 2cc: aload 7
      // 2ce: invokeinterface com/liulishuo/filedownloader/download/ProcessCallback.onRetry (Ljava/lang/Exception;)V 2
      // 2d3: aload 5
      // 2d5: ifnull 2df
      // 2d8: aload 5
      // 2da: invokeinterface com/liulishuo/filedownloader/connection/FileDownloadConnection.ending ()V 1
      // 2df: goto 015
      // 2e2: aload 5
      // 2e4: astore 6
      // 2e6: aload 0
      // 2e7: getfield com/liulishuo/filedownloader/download/DownloadRunnable.callback Lcom/liulishuo/filedownloader/download/ProcessCallback;
      // 2ea: aload 7
      // 2ec: invokeinterface com/liulishuo/filedownloader/download/ProcessCallback.onError (Ljava/lang/Exception;)V 2
      // 2f1: aload 5
      // 2f3: ifnull 2fd
      // 2f6: aload 5
      // 2f8: invokeinterface com/liulishuo/filedownloader/connection/FileDownloadConnection.ending ()V 1
      // 2fd: return
      // 2fe: aload 6
      // 300: ifnull 30a
      // 303: aload 6
      // 305: invokeinterface com/liulishuo/filedownloader/connection/FileDownloadConnection.ending ()V 1
      // 30a: aload 5
      // 30c: athrow
   }

   public static class Builder {
      private ProcessCallback callback;
      private final ConnectTask.Builder connectTaskBuilder = new ConnectTask.Builder();
      private Integer connectionIndex;
      private Boolean isWifiRequired;
      private String path;

      public DownloadRunnable build() {
         if (this.callback != null && this.path != null && this.isWifiRequired != null && this.connectionIndex != null) {
            ConnectTask var1 = this.connectTaskBuilder.build();
            return new DownloadRunnable(var1.downloadId, this.connectionIndex, var1, this.callback, this.isWifiRequired, this.path);
         } else {
            throw new IllegalArgumentException(FileDownloadUtils.formatString("%s %s %B", this.callback, this.path, this.isWifiRequired));
         }
      }

      DownloadRunnable buildForTest(ConnectTask var1) {
         return new DownloadRunnable(var1.downloadId, 0, var1, this.callback, false, "");
      }

      public DownloadRunnable.Builder setCallback(ProcessCallback var1) {
         this.callback = var1;
         return this;
      }

      public DownloadRunnable.Builder setConnectionIndex(Integer var1) {
         this.connectionIndex = var1;
         return this;
      }

      public DownloadRunnable.Builder setConnectionModel(ConnectionProfile var1) {
         this.connectTaskBuilder.setConnectionProfile(var1);
         return this;
      }

      public DownloadRunnable.Builder setEtag(String var1) {
         this.connectTaskBuilder.setEtag(var1);
         return this;
      }

      public DownloadRunnable.Builder setHeader(FileDownloadHeader var1) {
         this.connectTaskBuilder.setHeader(var1);
         return this;
      }

      public DownloadRunnable.Builder setId(int var1) {
         this.connectTaskBuilder.setDownloadId(var1);
         return this;
      }

      public DownloadRunnable.Builder setPath(String var1) {
         this.path = var1;
         return this;
      }

      public DownloadRunnable.Builder setUrl(String var1) {
         this.connectTaskBuilder.setUrl(var1);
         return this;
      }

      public DownloadRunnable.Builder setWifiRequired(boolean var1) {
         this.isWifiRequired = var1;
         return this;
      }
   }
}
