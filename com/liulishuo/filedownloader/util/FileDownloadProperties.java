package com.liulishuo.filedownloader.util;

public class FileDownloadProperties {
   private static final String FALSE_STRING = "false";
   private static final String KEY_BROADCAST_COMPLETED = "broadcast.completed";
   private static final String KEY_DOWNLOAD_MAX_NETWORK_THREAD_COUNT = "download.max-network-thread-count";
   private static final String KEY_DOWNLOAD_MIN_PROGRESS_STEP = "download.min-progress-step";
   private static final String KEY_DOWNLOAD_MIN_PROGRESS_TIME = "download.min-progress-time";
   private static final String KEY_FILE_NON_PRE_ALLOCATION = "file.non-pre-allocation";
   private static final String KEY_HTTP_LENIENT = "http.lenient";
   private static final String KEY_PROCESS_NON_SEPARATE = "process.non-separate";
   private static final String KEY_TRIAL_CONNECTION_HEAD_METHOD = "download.trial-connection-head-method";
   private static final String TRUE_STRING = "true";
   public final boolean broadcastCompleted;
   public final int downloadMaxNetworkThreadCount;
   public final int downloadMinProgressStep;
   public final long downloadMinProgressTime;
   public final boolean fileNonPreAllocation;
   public final boolean httpLenient;
   public final boolean processNonSeparate;
   public final boolean trialConnectionHeadMethod;

   private FileDownloadProperties() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: ldc com/liulishuo/filedownloader/util/FileDownloadProperties
      // 002: astore 14
      // 004: aload 0
      // 005: invokespecial java/lang/Object.<init> ()V
      // 008: invokestatic com/liulishuo/filedownloader/util/FileDownloadHelper.getAppContext ()Landroid/content/Context;
      // 00b: ifnull 413
      // 00e: invokestatic java/lang/System.currentTimeMillis ()J
      // 011: lstore 1
      // 012: new java/util/Properties
      // 015: dup
      // 016: invokespecial java/util/Properties.<init> ()V
      // 019: astore 11
      // 01b: invokestatic com/liulishuo/filedownloader/util/FileDownloadHelper.getAppContext ()Landroid/content/Context;
      // 01e: invokevirtual android/content/Context.getAssets ()Landroid/content/res/AssetManager;
      // 021: ldc "filedownloader.properties"
      // 023: invokevirtual android/content/res/AssetManager.open (Ljava/lang/String;)Ljava/io/InputStream;
      // 026: astore 3
      // 027: aload 3
      // 028: ifnull 0d7
      // 02b: aload 3
      // 02c: astore 10
      // 02e: aload 11
      // 030: aload 3
      // 031: invokevirtual java/util/Properties.load (Ljava/io/InputStream;)V
      // 034: aload 3
      // 035: astore 10
      // 037: aload 11
      // 039: ldc "http.lenient"
      // 03b: invokevirtual java/util/Properties.getProperty (Ljava/lang/String;)Ljava/lang/String;
      // 03e: astore 4
      // 040: aload 3
      // 041: astore 10
      // 043: aload 11
      // 045: ldc "process.non-separate"
      // 047: invokevirtual java/util/Properties.getProperty (Ljava/lang/String;)Ljava/lang/String;
      // 04a: astore 5
      // 04c: aload 3
      // 04d: astore 10
      // 04f: aload 11
      // 051: ldc "download.min-progress-step"
      // 053: invokevirtual java/util/Properties.getProperty (Ljava/lang/String;)Ljava/lang/String;
      // 056: astore 6
      // 058: aload 3
      // 059: astore 10
      // 05b: aload 11
      // 05d: ldc "download.min-progress-time"
      // 05f: invokevirtual java/util/Properties.getProperty (Ljava/lang/String;)Ljava/lang/String;
      // 062: astore 7
      // 064: aload 3
      // 065: astore 10
      // 067: aload 11
      // 069: ldc "download.max-network-thread-count"
      // 06b: invokevirtual java/util/Properties.getProperty (Ljava/lang/String;)Ljava/lang/String;
      // 06e: astore 8
      // 070: aload 3
      // 071: astore 10
      // 073: aload 11
      // 075: ldc "file.non-pre-allocation"
      // 077: invokevirtual java/util/Properties.getProperty (Ljava/lang/String;)Ljava/lang/String;
      // 07a: astore 9
      // 07c: aload 3
      // 07d: astore 10
      // 07f: aload 11
      // 081: ldc "broadcast.completed"
      // 083: invokevirtual java/util/Properties.getProperty (Ljava/lang/String;)Ljava/lang/String;
      // 086: astore 12
      // 088: aload 3
      // 089: astore 10
      // 08b: aload 11
      // 08d: ldc "download.trial-connection-head-method"
      // 08f: invokevirtual java/util/Properties.getProperty (Ljava/lang/String;)Ljava/lang/String;
      // 092: astore 11
      // 094: aload 11
      // 096: astore 10
      // 098: aload 5
      // 09a: astore 11
      // 09c: aload 12
      // 09e: astore 5
      // 0a0: goto 0ef
      // 0a3: astore 13
      // 0a5: aload 9
      // 0a7: astore 11
      // 0a9: aload 12
      // 0ab: astore 9
      // 0ad: goto 135
      // 0b0: astore 10
      // 0b2: aload 9
      // 0b4: astore 11
      // 0b6: goto 12e
      // 0b9: astore 10
      // 0bb: goto 12b
      // 0be: astore 10
      // 0c0: goto 128
      // 0c3: astore 10
      // 0c5: goto 125
      // 0c8: astore 10
      // 0ca: goto 122
      // 0cd: astore 10
      // 0cf: goto 11f
      // 0d2: astore 10
      // 0d4: goto 11c
      // 0d7: aconst_null
      // 0d8: astore 4
      // 0da: aconst_null
      // 0db: astore 11
      // 0dd: aconst_null
      // 0de: astore 10
      // 0e0: aconst_null
      // 0e1: astore 6
      // 0e3: aconst_null
      // 0e4: astore 7
      // 0e6: aconst_null
      // 0e7: astore 8
      // 0e9: aconst_null
      // 0ea: astore 9
      // 0ec: aconst_null
      // 0ed: astore 5
      // 0ef: aload 3
      // 0f0: ifnull 0ff
      // 0f3: aload 3
      // 0f4: invokevirtual java/io/InputStream.close ()V
      // 0f7: goto 0ff
      // 0fa: astore 3
      // 0fb: aload 3
      // 0fc: invokevirtual java/io/IOException.printStackTrace ()V
      // 0ff: aload 10
      // 101: astore 3
      // 102: aload 9
      // 104: astore 10
      // 106: aload 5
      // 108: astore 9
      // 10a: aload 11
      // 10c: astore 5
      // 10e: goto 17b
      // 111: astore 3
      // 112: aconst_null
      // 113: astore 10
      // 115: goto 3fd
      // 118: astore 10
      // 11a: aconst_null
      // 11b: astore 3
      // 11c: aconst_null
      // 11d: astore 4
      // 11f: aconst_null
      // 120: astore 5
      // 122: aconst_null
      // 123: astore 6
      // 125: aconst_null
      // 126: astore 7
      // 128: aconst_null
      // 129: astore 8
      // 12b: aconst_null
      // 12c: astore 11
      // 12e: aconst_null
      // 12f: astore 9
      // 131: aload 10
      // 133: astore 13
      // 135: aload 3
      // 136: astore 10
      // 138: aload 13
      // 13a: instanceof java/io/FileNotFoundException
      // 13d: ifeq 15d
      // 140: aload 3
      // 141: astore 10
      // 143: getstatic com/liulishuo/filedownloader/util/FileDownloadLog.NEED_LOG Z
      // 146: ifeq 15a
      // 149: aload 3
      // 14a: astore 10
      // 14c: aload 14
      // 14e: ldc "not found filedownloader.properties"
      // 150: bipush 0
      // 151: anewarray 4
      // 154: invokestatic com/liulishuo/filedownloader/util/FileDownloadLog.d (Ljava/lang/Object;Ljava/lang/String;[Ljava/lang/Object;)V
      // 157: goto 165
      // 15a: goto 165
      // 15d: aload 3
      // 15e: astore 10
      // 160: aload 13
      // 162: invokevirtual java/io/IOException.printStackTrace ()V
      // 165: aload 3
      // 166: ifnull 175
      // 169: aload 3
      // 16a: invokevirtual java/io/InputStream.close ()V
      // 16d: goto 175
      // 170: astore 3
      // 171: aload 3
      // 172: invokevirtual java/io/IOException.printStackTrace ()V
      // 175: aload 11
      // 177: astore 10
      // 179: aconst_null
      // 17a: astore 3
      // 17b: aload 4
      // 17d: ifnull 1c5
      // 180: aload 4
      // 182: ldc "true"
      // 184: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 187: ifne 1b7
      // 18a: aload 4
      // 18c: ldc "false"
      // 18e: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 191: ifeq 197
      // 194: goto 1b7
      // 197: new java/lang/IllegalStateException
      // 19a: dup
      // 19b: ldc "the value of '%s' must be '%s' or '%s'"
      // 19d: bipush 3
      // 19e: anewarray 4
      // 1a1: dup
      // 1a2: bipush 0
      // 1a3: ldc "http.lenient"
      // 1a5: aastore
      // 1a6: dup
      // 1a7: bipush 1
      // 1a8: ldc "true"
      // 1aa: aastore
      // 1ab: dup
      // 1ac: bipush 2
      // 1ad: ldc "false"
      // 1af: aastore
      // 1b0: invokestatic com/liulishuo/filedownloader/util/FileDownloadUtils.formatString (Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
      // 1b3: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 1b6: athrow
      // 1b7: aload 0
      // 1b8: aload 4
      // 1ba: ldc "true"
      // 1bc: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 1bf: putfield com/liulishuo/filedownloader/util/FileDownloadProperties.httpLenient Z
      // 1c2: goto 1ca
      // 1c5: aload 0
      // 1c6: bipush 0
      // 1c7: putfield com/liulishuo/filedownloader/util/FileDownloadProperties.httpLenient Z
      // 1ca: aload 5
      // 1cc: ifnull 214
      // 1cf: aload 5
      // 1d1: ldc "true"
      // 1d3: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 1d6: ifne 206
      // 1d9: aload 5
      // 1db: ldc "false"
      // 1dd: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 1e0: ifeq 1e6
      // 1e3: goto 206
      // 1e6: new java/lang/IllegalStateException
      // 1e9: dup
      // 1ea: ldc "the value of '%s' must be '%s' or '%s'"
      // 1ec: bipush 3
      // 1ed: anewarray 4
      // 1f0: dup
      // 1f1: bipush 0
      // 1f2: ldc "process.non-separate"
      // 1f4: aastore
      // 1f5: dup
      // 1f6: bipush 1
      // 1f7: ldc "true"
      // 1f9: aastore
      // 1fa: dup
      // 1fb: bipush 2
      // 1fc: ldc "false"
      // 1fe: aastore
      // 1ff: invokestatic com/liulishuo/filedownloader/util/FileDownloadUtils.formatString (Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
      // 202: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 205: athrow
      // 206: aload 0
      // 207: aload 5
      // 209: ldc "true"
      // 20b: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 20e: putfield com/liulishuo/filedownloader/util/FileDownloadProperties.processNonSeparate Z
      // 211: goto 219
      // 214: aload 0
      // 215: bipush 0
      // 216: putfield com/liulishuo/filedownloader/util/FileDownloadProperties.processNonSeparate Z
      // 219: aload 6
      // 21b: ifnull 231
      // 21e: aload 0
      // 21f: bipush 0
      // 220: aload 6
      // 222: invokestatic java/lang/Integer.valueOf (Ljava/lang/String;)Ljava/lang/Integer;
      // 225: invokevirtual java/lang/Integer.intValue ()I
      // 228: invokestatic java/lang/Math.max (II)I
      // 22b: putfield com/liulishuo/filedownloader/util/FileDownloadProperties.downloadMinProgressStep I
      // 22e: goto 237
      // 231: aload 0
      // 232: ldc 65536
      // 234: putfield com/liulishuo/filedownloader/util/FileDownloadProperties.downloadMinProgressStep I
      // 237: aload 7
      // 239: ifnull 24f
      // 23c: aload 0
      // 23d: lconst_0
      // 23e: aload 7
      // 240: invokestatic java/lang/Long.valueOf (Ljava/lang/String;)Ljava/lang/Long;
      // 243: invokevirtual java/lang/Long.longValue ()J
      // 246: invokestatic java/lang/Math.max (JJ)J
      // 249: putfield com/liulishuo/filedownloader/util/FileDownloadProperties.downloadMinProgressTime J
      // 24c: goto 256
      // 24f: aload 0
      // 250: ldc2_w 2000
      // 253: putfield com/liulishuo/filedownloader/util/FileDownloadProperties.downloadMinProgressTime J
      // 256: aload 8
      // 258: ifnull 26d
      // 25b: aload 0
      // 25c: aload 8
      // 25e: invokestatic java/lang/Integer.valueOf (Ljava/lang/String;)Ljava/lang/Integer;
      // 261: invokevirtual java/lang/Integer.intValue ()I
      // 264: invokestatic com/liulishuo/filedownloader/util/FileDownloadProperties.getValidNetworkThreadCount (I)I
      // 267: putfield com/liulishuo/filedownloader/util/FileDownloadProperties.downloadMaxNetworkThreadCount I
      // 26a: goto 272
      // 26d: aload 0
      // 26e: bipush 3
      // 26f: putfield com/liulishuo/filedownloader/util/FileDownloadProperties.downloadMaxNetworkThreadCount I
      // 272: aload 10
      // 274: ifnull 2bc
      // 277: aload 10
      // 279: ldc "true"
      // 27b: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 27e: ifne 2ae
      // 281: aload 10
      // 283: ldc "false"
      // 285: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 288: ifeq 28e
      // 28b: goto 2ae
      // 28e: new java/lang/IllegalStateException
      // 291: dup
      // 292: ldc "the value of '%s' must be '%s' or '%s'"
      // 294: bipush 3
      // 295: anewarray 4
      // 298: dup
      // 299: bipush 0
      // 29a: ldc "file.non-pre-allocation"
      // 29c: aastore
      // 29d: dup
      // 29e: bipush 1
      // 29f: ldc "true"
      // 2a1: aastore
      // 2a2: dup
      // 2a3: bipush 2
      // 2a4: ldc "false"
      // 2a6: aastore
      // 2a7: invokestatic com/liulishuo/filedownloader/util/FileDownloadUtils.formatString (Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
      // 2aa: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 2ad: athrow
      // 2ae: aload 0
      // 2af: aload 10
      // 2b1: ldc "true"
      // 2b3: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 2b6: putfield com/liulishuo/filedownloader/util/FileDownloadProperties.fileNonPreAllocation Z
      // 2b9: goto 2c1
      // 2bc: aload 0
      // 2bd: bipush 0
      // 2be: putfield com/liulishuo/filedownloader/util/FileDownloadProperties.fileNonPreAllocation Z
      // 2c1: aload 9
      // 2c3: ifnull 30b
      // 2c6: aload 9
      // 2c8: ldc "true"
      // 2ca: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 2cd: ifne 2fd
      // 2d0: aload 9
      // 2d2: ldc "false"
      // 2d4: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 2d7: ifeq 2dd
      // 2da: goto 2fd
      // 2dd: new java/lang/IllegalStateException
      // 2e0: dup
      // 2e1: ldc "the value of '%s' must be '%s' or '%s'"
      // 2e3: bipush 3
      // 2e4: anewarray 4
      // 2e7: dup
      // 2e8: bipush 0
      // 2e9: ldc "broadcast.completed"
      // 2eb: aastore
      // 2ec: dup
      // 2ed: bipush 1
      // 2ee: ldc "true"
      // 2f0: aastore
      // 2f1: dup
      // 2f2: bipush 2
      // 2f3: ldc "false"
      // 2f5: aastore
      // 2f6: invokestatic com/liulishuo/filedownloader/util/FileDownloadUtils.formatString (Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
      // 2f9: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 2fc: athrow
      // 2fd: aload 0
      // 2fe: aload 9
      // 300: ldc "true"
      // 302: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 305: putfield com/liulishuo/filedownloader/util/FileDownloadProperties.broadcastCompleted Z
      // 308: goto 310
      // 30b: aload 0
      // 30c: bipush 0
      // 30d: putfield com/liulishuo/filedownloader/util/FileDownloadProperties.broadcastCompleted Z
      // 310: aload 3
      // 311: ifnull 356
      // 314: aload 3
      // 315: ldc "true"
      // 317: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 31a: ifne 349
      // 31d: aload 3
      // 31e: ldc "false"
      // 320: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 323: ifeq 329
      // 326: goto 349
      // 329: new java/lang/IllegalStateException
      // 32c: dup
      // 32d: ldc "the value of '%s' must be '%s' or '%s'"
      // 32f: bipush 3
      // 330: anewarray 4
      // 333: dup
      // 334: bipush 0
      // 335: ldc "download.trial-connection-head-method"
      // 337: aastore
      // 338: dup
      // 339: bipush 1
      // 33a: ldc "true"
      // 33c: aastore
      // 33d: dup
      // 33e: bipush 2
      // 33f: ldc "false"
      // 341: aastore
      // 342: invokestatic com/liulishuo/filedownloader/util/FileDownloadUtils.formatString (Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
      // 345: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 348: athrow
      // 349: aload 0
      // 34a: aload 3
      // 34b: ldc "true"
      // 34d: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 350: putfield com/liulishuo/filedownloader/util/FileDownloadProperties.trialConnectionHeadMethod Z
      // 353: goto 35b
      // 356: aload 0
      // 357: bipush 0
      // 358: putfield com/liulishuo/filedownloader/util/FileDownloadProperties.trialConnectionHeadMethod Z
      // 35b: getstatic com/liulishuo/filedownloader/util/FileDownloadLog.NEED_LOG Z
      // 35e: ifeq 3fb
      // 361: aload 14
      // 363: ldc "init properties %d\n load properties: %s=%B; %s=%B; %s=%d; %s=%d; %s=%d; %s=%B; %s=%B; %s=%B"
      // 365: bipush 17
      // 367: anewarray 4
      // 36a: dup
      // 36b: bipush 0
      // 36c: invokestatic java/lang/System.currentTimeMillis ()J
      // 36f: lload 1
      // 370: lsub
      // 371: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 374: aastore
      // 375: dup
      // 376: bipush 1
      // 377: ldc "http.lenient"
      // 379: aastore
      // 37a: dup
      // 37b: bipush 2
      // 37c: aload 0
      // 37d: getfield com/liulishuo/filedownloader/util/FileDownloadProperties.httpLenient Z
      // 380: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 383: aastore
      // 384: dup
      // 385: bipush 3
      // 386: ldc "process.non-separate"
      // 388: aastore
      // 389: dup
      // 38a: bipush 4
      // 38b: aload 0
      // 38c: getfield com/liulishuo/filedownloader/util/FileDownloadProperties.processNonSeparate Z
      // 38f: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 392: aastore
      // 393: dup
      // 394: bipush 5
      // 395: ldc "download.min-progress-step"
      // 397: aastore
      // 398: dup
      // 399: bipush 6
      // 39b: aload 0
      // 39c: getfield com/liulishuo/filedownloader/util/FileDownloadProperties.downloadMinProgressStep I
      // 39f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 3a2: aastore
      // 3a3: dup
      // 3a4: bipush 7
      // 3a6: ldc "download.min-progress-time"
      // 3a8: aastore
      // 3a9: dup
      // 3aa: bipush 8
      // 3ac: aload 0
      // 3ad: getfield com/liulishuo/filedownloader/util/FileDownloadProperties.downloadMinProgressTime J
      // 3b0: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 3b3: aastore
      // 3b4: dup
      // 3b5: bipush 9
      // 3b7: ldc "download.max-network-thread-count"
      // 3b9: aastore
      // 3ba: dup
      // 3bb: bipush 10
      // 3bd: aload 0
      // 3be: getfield com/liulishuo/filedownloader/util/FileDownloadProperties.downloadMaxNetworkThreadCount I
      // 3c1: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 3c4: aastore
      // 3c5: dup
      // 3c6: bipush 11
      // 3c8: ldc "file.non-pre-allocation"
      // 3ca: aastore
      // 3cb: dup
      // 3cc: bipush 12
      // 3ce: aload 0
      // 3cf: getfield com/liulishuo/filedownloader/util/FileDownloadProperties.fileNonPreAllocation Z
      // 3d2: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 3d5: aastore
      // 3d6: dup
      // 3d7: bipush 13
      // 3d9: ldc "broadcast.completed"
      // 3db: aastore
      // 3dc: dup
      // 3dd: bipush 14
      // 3df: aload 0
      // 3e0: getfield com/liulishuo/filedownloader/util/FileDownloadProperties.broadcastCompleted Z
      // 3e3: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 3e6: aastore
      // 3e7: dup
      // 3e8: bipush 15
      // 3ea: ldc "download.trial-connection-head-method"
      // 3ec: aastore
      // 3ed: dup
      // 3ee: bipush 16
      // 3f0: aload 0
      // 3f1: getfield com/liulishuo/filedownloader/util/FileDownloadProperties.trialConnectionHeadMethod Z
      // 3f4: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 3f7: aastore
      // 3f8: invokestatic com/liulishuo/filedownloader/util/FileDownloadLog.i (Ljava/lang/Object;Ljava/lang/String;[Ljava/lang/Object;)V
      // 3fb: return
      // 3fc: astore 3
      // 3fd: aload 10
      // 3ff: ifnull 411
      // 402: aload 10
      // 404: invokevirtual java/io/InputStream.close ()V
      // 407: goto 411
      // 40a: astore 4
      // 40c: aload 4
      // 40e: invokevirtual java/io/IOException.printStackTrace ()V
      // 411: aload 3
      // 412: athrow
      // 413: new java/lang/IllegalStateException
      // 416: dup
      // 417: ldc "Please invoke the 'FileDownloader#setup' before using FileDownloader. If you want to register some components on FileDownloader please invoke the 'FileDownloader#setupOnApplicationOnCreate' on the 'Application#onCreate' first."
      // 419: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 41c: athrow
   }

   public static FileDownloadProperties getImpl() {
      return FileDownloadProperties.HolderClass.INSTANCE;
   }

   public static int getValidNetworkThreadCount(int var0) {
      Class<FileDownloadProperties> var2 = FileDownloadProperties.class;
      Integer var3 = 1;
      Integer var1 = 12;
      if (var0 > 12) {
         FileDownloadLog.w(
            var2, "require the count of network thread  is %d, what is more than the max valid count(%d), so adjust to %d auto", var0, var1, var1
         );
         return 12;
      } else if (var0 < 1) {
         FileDownloadLog.w(
            var2, "require the count of network thread  is %d, what is less than the min valid count(%d), so adjust to %d auto", var0, var3, var3
         );
         return 1;
      } else {
         return var0;
      }
   }

   public static class HolderClass {
      private static final FileDownloadProperties INSTANCE = new FileDownloadProperties();
   }
}
