package okhttp3.internal.cache

import java.io.Closeable
import java.io.File
import java.io.FileNotFoundException
import java.io.Flushable
import java.io.IOException
import java.util.ArrayList
import java.util.LinkedHashMap
import java.util.NoSuchElementException
import java.util.Objects
import kotlin.jvm.functions.Function1
import okhttp3.internal.Util
import okhttp3.internal.concurrent.Task
import okhttp3.internal.concurrent.TaskQueue
import okhttp3.internal.concurrent.TaskRunner
import okhttp3.internal.io.FileSystem
import okio.BufferedSink
import okio.ForwardingSource
import okio.Okio
import okio.Sink
import okio.Source

class DiskLruCache internal constructor(fileSystem: FileSystem, directory: File, appVersion: Int, valueCount: Int, maxSize: Long, taskRunner: TaskRunner) :
   Closeable,
   Flushable {
   @JvmStatic
   public long ANY_SEQUENCE_NUMBER = -1L;
   @JvmStatic
   public java.lang.String CLEAN = "CLEAN";
   @JvmStatic
   public DiskLruCache.Companion Companion = new DiskLruCache.Companion(null);
   @JvmStatic
   public java.lang.String DIRTY = "DIRTY";
   @JvmStatic
   public java.lang.String JOURNAL_FILE = "journal";
   @JvmStatic
   public java.lang.String JOURNAL_FILE_BACKUP = "journal.bkp";
   @JvmStatic
   public java.lang.String JOURNAL_FILE_TEMP = "journal.tmp";
   @JvmStatic
   public Regex LEGAL_KEY_PATTERN = new Regex("[a-z0-9_-]{1,120}");
   @JvmStatic
   public java.lang.String MAGIC = "libcore.io.DiskLruCache";
   @JvmStatic
   public java.lang.String READ = "READ";
   @JvmStatic
   public java.lang.String REMOVE = "REMOVE";
   @JvmStatic
   public java.lang.String VERSION_1 = "1";

   private final val appVersion: Int
   private final var civilizedFileSystem: Boolean
   private final val cleanupQueue: TaskQueue
   private final val cleanupTask: <unrepresentable>
   internal final var closed: Boolean
   public final val directory: File
   internal final val fileSystem: FileSystem
   private final var hasJournalErrors: Boolean
   private final var initialized: Boolean
   private final val journalFile: File
   private final val journalFileBackup: File
   private final val journalFileTmp: File
   private final var journalWriter: BufferedSink?
   internal final val lruEntries: LinkedHashMap<String, okhttp3.internal.cache.DiskLruCache.Entry>
   public final var maxSize: Long
      public final get() {
         label13: {
            synchronized (this){} // $VF: monitorenter 

            try {
               var var1: Long = this.maxSize;
            } catch (java.lang.Throwable var4) {
               // $VF: monitorexit
            }

            // $VF: monitorexit
         }
      }

      public final set(value) {
         label17: {
            synchronized (this){} // $VF: monitorenter 

            try {
               this.maxSize = var1;
               if (this.initialized) {
                  TaskQueue.schedule$default(this.cleanupQueue, this.cleanupTask, 0L, 2, null);
               }
            } catch (java.lang.Throwable var4) {
               // $VF: monitorexit
            }

            // $VF: monitorexit
         }
      }

   private final var mostRecentRebuildFailed: Boolean
   private final var mostRecentTrimFailed: Boolean
   private final var nextSequenceNumber: Long
   private final var redundantOpCount: Int
   private final var size: Long
   internal final val valueCount: Int

   init {
      this.fileSystem = var1;
      this.directory = var2;
      this.appVersion = var3;
      this.valueCount = var4;
      this.maxSize = var5;
      this.lruEntries = new LinkedHashMap<>(0, 0.75F, true);
      this.cleanupQueue = var7.newQueue();
      var var9: StringBuilder = new StringBuilder();
      var9.append(Util.okHttpName);
      var9.append(" Cache");
      this.cleanupTask = new Task(this, var9.toString()) {
         final DiskLruCache this$0;

         {
            super(var2, false, 2, null);
            this.this$0 = var1;
         }

         @Override
         public long runOnce() {
            // $VF: Couldn't be decompiled
            // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
            // java.lang.RuntimeException: parsing failure!
            //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
            //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.createStatement(DomHelper.java:27)
            //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:157)
            //
            // Bytecode:
            // 00: aload 0
            // 01: getfield okhttp3/internal/cache/DiskLruCache$cleanupTask$1.this$0 Lokhttp3/internal/cache/DiskLruCache;
            // 04: astore 2
            // 05: aload 2
            // 06: monitorenter
            // 07: aload 0
            // 08: getfield okhttp3/internal/cache/DiskLruCache$cleanupTask$1.this$0 Lokhttp3/internal/cache/DiskLruCache;
            // 0b: invokestatic okhttp3/internal/cache/DiskLruCache.access$getInitialized$p (Lokhttp3/internal/cache/DiskLruCache;)Z
            // 0e: ifeq 6b
            // 11: aload 0
            // 12: getfield okhttp3/internal/cache/DiskLruCache$cleanupTask$1.this$0 Lokhttp3/internal/cache/DiskLruCache;
            // 15: invokevirtual okhttp3/internal/cache/DiskLruCache.getClosed$okhttp ()Z
            // 18: istore 1
            // 19: iload 1
            // 1a: ifeq 20
            // 1d: goto 6b
            // 20: aload 0
            // 21: getfield okhttp3/internal/cache/DiskLruCache$cleanupTask$1.this$0 Lokhttp3/internal/cache/DiskLruCache;
            // 24: invokevirtual okhttp3/internal/cache/DiskLruCache.trimToSize ()V
            // 27: goto 33
            // 2a: astore 3
            // 2b: aload 0
            // 2c: getfield okhttp3/internal/cache/DiskLruCache$cleanupTask$1.this$0 Lokhttp3/internal/cache/DiskLruCache;
            // 2f: bipush 1
            // 30: invokestatic okhttp3/internal/cache/DiskLruCache.access$setMostRecentTrimFailed$p (Lokhttp3/internal/cache/DiskLruCache;Z)V
            // 33: aload 0
            // 34: getfield okhttp3/internal/cache/DiskLruCache$cleanupTask$1.this$0 Lokhttp3/internal/cache/DiskLruCache;
            // 37: invokestatic okhttp3/internal/cache/DiskLruCache.access$journalRebuildRequired (Lokhttp3/internal/cache/DiskLruCache;)Z
            // 3a: ifeq 65
            // 3d: aload 0
            // 3e: getfield okhttp3/internal/cache/DiskLruCache$cleanupTask$1.this$0 Lokhttp3/internal/cache/DiskLruCache;
            // 41: invokevirtual okhttp3/internal/cache/DiskLruCache.rebuildJournal$okhttp ()V
            // 44: aload 0
            // 45: getfield okhttp3/internal/cache/DiskLruCache$cleanupTask$1.this$0 Lokhttp3/internal/cache/DiskLruCache;
            // 48: bipush 0
            // 49: invokestatic okhttp3/internal/cache/DiskLruCache.access$setRedundantOpCount$p (Lokhttp3/internal/cache/DiskLruCache;I)V
            // 4c: goto 65
            // 4f: astore 3
            // 50: aload 0
            // 51: getfield okhttp3/internal/cache/DiskLruCache$cleanupTask$1.this$0 Lokhttp3/internal/cache/DiskLruCache;
            // 54: bipush 1
            // 55: invokestatic okhttp3/internal/cache/DiskLruCache.access$setMostRecentRebuildFailed$p (Lokhttp3/internal/cache/DiskLruCache;Z)V
            // 58: aload 0
            // 59: getfield okhttp3/internal/cache/DiskLruCache$cleanupTask$1.this$0 Lokhttp3/internal/cache/DiskLruCache;
            // 5c: invokestatic okio/Okio.blackhole ()Lokio/Sink;
            // 5f: invokestatic okio/Okio.buffer (Lokio/Sink;)Lokio/BufferedSink;
            // 62: invokestatic okhttp3/internal/cache/DiskLruCache.access$setJournalWriter$p (Lokhttp3/internal/cache/DiskLruCache;Lokio/BufferedSink;)V
            // 65: aload 2
            // 66: monitorexit
            // 67: ldc2_w -1
            // 6a: lreturn
            // 6b: aload 2
            // 6c: monitorexit
            // 6d: ldc2_w -1
            // 70: lreturn
            // 71: astore 3
            // 72: aload 2
            // 73: monitorexit
            // 74: aload 3
            // 75: athrow
         }
      };
      var var10: Boolean;
      if (var5 > 0L) {
         var10 = true;
      } else {
         var10 = false;
      }

      if (var10) {
         var10 = false;
         if (var4 > 0) {
            var10 = true;
         }

         if (var10) {
            this.journalFile = new File(var2, JOURNAL_FILE);
            this.journalFileTmp = new File(var2, JOURNAL_FILE_TEMP);
            this.journalFileBackup = new File(var2, JOURNAL_FILE_BACKUP);
         } else {
            throw (new IllegalArgumentException("valueCount <= 0".toString())) as java.lang.Throwable;
         }
      } else {
         throw (new IllegalArgumentException("maxSize <= 0".toString())) as java.lang.Throwable;
      }
   }

   private fun checkNotClosed() {
      synchronized (this){} // $VF: monitorenter 

      var var10000: java.lang.Throwable;
      label26: {
         var var1: Boolean;
         try {
            var1 = this.closed;
         } catch (java.lang.Throwable var4) {
            var10000 = var4;
            break label26;
         }

         if (var1 xor true) {
            // $VF: monitorexit
            return;
         }

         label17:
         try {
            throw (new IllegalStateException("cache is closed".toString())) as java.lang.Throwable;
         } catch (java.lang.Throwable var3) {
            var10000 = var3;
            break label17;
         }
      }

      // $VF: monitorexit
      throw var10000;
   }

   private fun journalRebuildRequired(): Boolean {
      var var2: Boolean;
      if (this.redundantOpCount >= 2000 && this.redundantOpCount >= this.lruEntries.size()) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   @Throws(java/io/FileNotFoundException::class)
   private fun newJournalWriter(): BufferedSink {
      return Okio.buffer(new FaultHidingSink(this.fileSystem.appendingSink(this.journalFile), (new Function1<IOException, Unit>(this) {
         final DiskLruCache this$0;

         {
            super(1);
            this.this$0 = var1;
         }

         public final void invoke(IOException var1) {
            var var2: DiskLruCache = this.this$0;
            if (Util.assertionsEnabled && !Thread.holdsLock(this.this$0)) {
               var var4: StringBuilder = new StringBuilder();
               var4.append("Thread ");
               var var3: Thread = Thread.currentThread();
               var4.append(var3.getName());
               var4.append(" MUST hold lock on ");
               var4.append(var2);
               throw (new AssertionError(var4.toString())) as java.lang.Throwable;
            } else {
               DiskLruCache.access$setHasJournalErrors$p(this.this$0, true);
            }
         }
      }) as Function1<? super IOException, Unit>));
   }

   @Throws(java/io/IOException::class)
   private fun processJournal() {
      this.fileSystem.delete(this.journalFileTmp);
      var var4: java.util.Iterator = this.lruEntries.values().iterator();

      while (var4.hasNext()) {
         var var5: Any = var4.next();
         var var9: DiskLruCache.Entry = var5 as DiskLruCache.Entry;
         var var6: DiskLruCache.Editor = (var5 as DiskLruCache.Entry).getCurrentEditor$okhttp();
         var var1: Int = 0;
         if (var6 == null) {
            var var3: Int = this.valueCount;

            for (int var7 = 0; var7 < var3; var7++) {
               this.size = this.size + var9.getLengths$okhttp()[var7];
            }
         } else {
            var9.setCurrentEditor$okhttp(null as DiskLruCache.Editor);

            for (int var8 = this.valueCount; var1 < var8; var1++) {
               this.fileSystem.delete(var9.getCleanFiles$okhttp().get(var1));
               this.fileSystem.delete(var9.getDirtyFiles$okhttp().get(var1));
            }

            var4.remove();
         }
      }
   }

   @Throws(java/io/IOException::class)
   private fun readJournal() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.createStatement(DomHelper.java:27)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:157)
      //
      // Bytecode:
      // 000: aload 0
      // 001: getfield okhttp3/internal/cache/DiskLruCache.fileSystem Lokhttp3/internal/io/FileSystem;
      // 004: aload 0
      // 005: getfield okhttp3/internal/cache/DiskLruCache.journalFile Ljava/io/File;
      // 008: invokeinterface okhttp3/internal/io/FileSystem.source (Ljava/io/File;)Lokio/Source; 2
      // 00d: invokestatic okio/Okio.buffer (Lokio/Source;)Lokio/BufferedSource;
      // 010: checkcast java/io/Closeable
      // 013: astore 5
      // 015: aconst_null
      // 016: checkcast java/lang/Throwable
      // 019: astore 8
      // 01b: aload 5
      // 01d: checkcast okio/BufferedSource
      // 020: astore 11
      // 022: aload 11
      // 024: invokeinterface okio/BufferedSource.readUtf8LineStrict ()Ljava/lang/String; 1
      // 029: astore 6
      // 02b: aload 11
      // 02d: invokeinterface okio/BufferedSource.readUtf8LineStrict ()Ljava/lang/String; 1
      // 032: astore 9
      // 034: aload 11
      // 036: invokeinterface okio/BufferedSource.readUtf8LineStrict ()Ljava/lang/String; 1
      // 03b: astore 12
      // 03d: aload 11
      // 03f: invokeinterface okio/BufferedSource.readUtf8LineStrict ()Ljava/lang/String; 1
      // 044: astore 7
      // 046: aload 11
      // 048: invokeinterface okio/BufferedSource.readUtf8LineStrict ()Ljava/lang/String; 1
      // 04d: astore 10
      // 04f: getstatic okhttp3/internal/cache/DiskLruCache.MAGIC Ljava/lang/String;
      // 052: aload 6
      // 054: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
      // 057: istore 4
      // 059: bipush 1
      // 05a: istore 1
      // 05b: iload 4
      // 05d: bipush 1
      // 05e: ixor
      // 05f: ifne 0f3
      // 062: getstatic okhttp3/internal/cache/DiskLruCache.VERSION_1 Ljava/lang/String;
      // 065: aload 9
      // 067: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
      // 06a: bipush 1
      // 06b: ixor
      // 06c: ifne 0f3
      // 06f: aload 0
      // 070: getfield okhttp3/internal/cache/DiskLruCache.appVersion I
      // 073: invokestatic java/lang/String.valueOf (I)Ljava/lang/String;
      // 076: aload 12
      // 078: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
      // 07b: bipush 1
      // 07c: ixor
      // 07d: ifne 0f3
      // 080: aload 0
      // 081: getfield okhttp3/internal/cache/DiskLruCache.valueCount I
      // 084: invokestatic java/lang/String.valueOf (I)Ljava/lang/String;
      // 087: aload 7
      // 089: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
      // 08c: bipush 1
      // 08d: ixor
      // 08e: ifne 0f3
      // 091: aload 10
      // 093: checkcast java/lang/CharSequence
      // 096: invokeinterface java/lang/CharSequence.length ()I 1
      // 09b: istore 3
      // 09c: bipush 0
      // 09d: istore 2
      // 09e: iload 3
      // 09f: ifle 0a5
      // 0a2: goto 0a7
      // 0a5: bipush 0
      // 0a6: istore 1
      // 0a7: iload 1
      // 0a8: ifne 0f3
      // 0ab: iload 2
      // 0ac: istore 1
      // 0ad: aload 0
      // 0ae: aload 11
      // 0b0: invokeinterface okio/BufferedSource.readUtf8LineStrict ()Ljava/lang/String; 1
      // 0b5: invokespecial okhttp3/internal/cache/DiskLruCache.readJournalLine (Ljava/lang/String;)V
      // 0b8: iinc 1 1
      // 0bb: goto 0ad
      // 0be: astore 6
      // 0c0: aload 0
      // 0c1: iload 1
      // 0c2: aload 0
      // 0c3: getfield okhttp3/internal/cache/DiskLruCache.lruEntries Ljava/util/LinkedHashMap;
      // 0c6: invokevirtual java/util/LinkedHashMap.size ()I
      // 0c9: isub
      // 0ca: putfield okhttp3/internal/cache/DiskLruCache.redundantOpCount I
      // 0cd: aload 11
      // 0cf: invokeinterface okio/BufferedSource.exhausted ()Z 1
      // 0d4: ifne 0de
      // 0d7: aload 0
      // 0d8: invokevirtual okhttp3/internal/cache/DiskLruCache.rebuildJournal$okhttp ()V
      // 0db: goto 0e6
      // 0de: aload 0
      // 0df: aload 0
      // 0e0: invokespecial okhttp3/internal/cache/DiskLruCache.newJournalWriter ()Lokio/BufferedSink;
      // 0e3: putfield okhttp3/internal/cache/DiskLruCache.journalWriter Lokio/BufferedSink;
      // 0e6: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
      // 0e9: astore 6
      // 0eb: aload 5
      // 0ed: aload 8
      // 0ef: invokestatic kotlin/io/CloseableKt.closeFinally (Ljava/io/Closeable;Ljava/lang/Throwable;)V
      // 0f2: return
      // 0f3: new java/io/IOException
      // 0f6: astore 11
      // 0f8: new java/lang/StringBuilder
      // 0fb: astore 8
      // 0fd: aload 8
      // 0ff: invokespecial java/lang/StringBuilder.<init> ()V
      // 102: aload 8
      // 104: ldc_w "unexpected journal header: ["
      // 107: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 10a: pop
      // 10b: aload 8
      // 10d: aload 6
      // 10f: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 112: pop
      // 113: aload 8
      // 115: ldc_w ", "
      // 118: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 11b: pop
      // 11c: aload 8
      // 11e: aload 9
      // 120: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 123: pop
      // 124: aload 8
      // 126: ldc_w ", "
      // 129: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 12c: pop
      // 12d: aload 8
      // 12f: aload 7
      // 131: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 134: pop
      // 135: aload 8
      // 137: ldc_w ", "
      // 13a: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 13d: pop
      // 13e: aload 8
      // 140: aload 10
      // 142: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 145: pop
      // 146: aload 8
      // 148: bipush 93
      // 14a: invokevirtual java/lang/StringBuilder.append (C)Ljava/lang/StringBuilder;
      // 14d: pop
      // 14e: aload 11
      // 150: aload 8
      // 152: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 155: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 158: aload 11
      // 15a: checkcast java/lang/Throwable
      // 15d: athrow
      // 15e: astore 6
      // 160: aload 6
      // 162: athrow
      // 163: astore 7
      // 165: aload 5
      // 167: aload 6
      // 169: invokestatic kotlin/io/CloseableKt.closeFinally (Ljava/io/Closeable;Ljava/lang/Throwable;)V
      // 16c: aload 7
      // 16e: athrow
   }

   @Throws(java/io/IOException::class)
   private fun readJournalLine(line: String) {
      var var5: java.lang.CharSequence = var1;
      var var2: Int = StringsKt.indexOf$default(var1, ' ', 0, false, 6, null);
      if (var2 != -1) {
         var var4: Int = var2 + 1;
         var var3: Int = StringsKt.indexOf$default(var5, ' ', var2 + 1, false, 4, null);
         var var6: java.lang.String;
         if (var3 == -1) {
            Objects.requireNonNull(var1, "null cannot be cast to non-null type java.lang.String");
            var var11: java.lang.String = var1.substring(var4);
            var var7: java.lang.String = REMOVE;
            var6 = var11;
            if (var2 == REMOVE.length()) {
               var6 = var11;
               if (StringsKt.startsWith$default(var1, var7, false, 2, null)) {
                  this.lruEntries.remove(var11);
                  return;
               }
            }
         } else {
            Objects.requireNonNull(var1, "null cannot be cast to non-null type java.lang.String");
            var6 = var1.substring(var4, var3);
         }

         var var17: DiskLruCache.Entry = this.lruEntries.get(var6);
         var var12: DiskLruCache.Entry = var17;
         if (var17 == null) {
            var12 = new DiskLruCache.Entry(this, var6);
            this.lruEntries.put(var6, var12);
         }

         if (var3 != -1) {
            var6 = CLEAN;
            if (var2 == CLEAN.length() && StringsKt.startsWith$default(var1, var6, false, 2, null)) {
               Objects.requireNonNull(var1, "null cannot be cast to non-null type java.lang.String");
               var1 = var1.substring(var3 + 1);
               var var9: java.util.List = StringsKt.split$default(var1, new char[]{' '}, false, 0, 6, null);
               var12.setReadable$okhttp(true);
               var12.setCurrentEditor$okhttp(null as DiskLruCache.Editor);
               var12.setLengths$okhttp(var9);
               return;
            }
         }

         if (var3 == -1) {
            var6 = DIRTY;
            if (var2 == DIRTY.length() && StringsKt.startsWith$default(var1, var6, false, 2, null)) {
               var12.setCurrentEditor$okhttp(new DiskLruCache.Editor(this, var12));
               return;
            }
         }

         if (var3 == -1) {
            var var13: java.lang.String = READ;
            if (var2 == READ.length() && StringsKt.startsWith$default(var1, var13, false, 2, null)) {
               return;
            }
         }

         var var14: StringBuilder = new StringBuilder();
         var14.append("unexpected journal line: ");
         var14.append(var1);
         throw (new IOException(var14.toString())) as java.lang.Throwable;
      } else {
         var var10: StringBuilder = new StringBuilder();
         var10.append("unexpected journal line: ");
         var10.append(var1);
         throw (new IOException(var10.toString())) as java.lang.Throwable;
      }
   }

   private fun removeOldestEntry(): Boolean {
      for (DiskLruCache.Entry var1 : this.lruEntries.values()) {
         if (!var1.getZombie$okhttp()) {
            this.removeEntry$okhttp(var1);
            return true;
         }
      }

      return false;
   }

   private fun validateKey(key: String) {
      if (!LEGAL_KEY_PATTERN.matches(var1)) {
         var var2: StringBuilder = new StringBuilder();
         var2.append("keys must match regex [a-z0-9_-]{1,120}: \"");
         var2.append(var1);
         var2.append('"');
         throw (new IllegalArgumentException(var2.toString().toString())) as java.lang.Throwable;
      }
   }

   @Throws(java/io/IOException::class)
   public override fun close() {
      synchronized (this){} // $VF: monitorenter 

      var var10000: java.lang.Throwable;
      label92: {
         label582: {
            try {
               if (this.initialized && !this.closed) {
                  break label582;
               }
            } catch (java.lang.Throwable var13) {
               var10000 = var13;
               break label92;
            }

            try {
               this.closed = true;
            } catch (java.lang.Throwable var12) {
               var10000 = var12;
               break label92;
            }

            // $VF: monitorexit
            return;
         }

         var var3: java.util.Collection;
         try {
            var3 = this.lruEntries.values();
         } catch (java.lang.Throwable var11) {
            var10000 = var11;
            break label92;
         }

         var var1: Int = 0;

         try {
            var95 = var3.toArray(new DiskLruCache.Entry[0]);
         } catch (java.lang.Throwable var10) {
            var10000 = var10;
            break label92;
         }

         label68:
         if (var95 != null) {
            var var2: Int;
            try {
               var96 = var95 as DiskLruCache.Entry[];
               var2 = (var95 as DiskLruCache.Entry[]).length;
            } catch (java.lang.Throwable var7) {
               var10000 = var7;
               break label68;
            }

            for (; var1 < var2; var1++) {
               var var4: DiskLruCache.Entry = var96[var1];

               try {
                  if (var4.getCurrentEditor$okhttp() == null) {
                     continue;
                  }

                  var100 = var4.getCurrentEditor$okhttp();
               } catch (java.lang.Throwable var8) {
                  var10000 = var8;
                  break label68;
               }

               if (var100 != null) {
                  try {
                     var100.detach$okhttp();
                  } catch (java.lang.Throwable var6) {
                     var10000 = var6;
                     break label68;
                  }
               }
            }

            try {
               this.trimToSize();
               var var97: BufferedSink = this.journalWriter;
               var97.close();
               this.journalWriter = null as BufferedSink;
               this.closed = true;
            } catch (java.lang.Throwable var5) {
               var10000 = var5;
               break label68;
            }

            // $VF: monitorexit
            return;
         } else {
            label67:
            try {
               throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            } catch (java.lang.Throwable var9) {
               var10000 = var9;
               break label67;
            }
         }
      }

      // $VF: monitorexit
      throw var10000;
   }

   @Throws(java/io/IOException::class)
   internal fun completeEdit(editor: okhttp3.internal.cache.DiskLruCache.Editor, success: Boolean) {
      synchronized (this){} // $VF: monitorenter 

      label167: {
         label166: {
            var var10000: java.lang.Throwable;
            label165: {
               label171: {
                  var var10: DiskLruCache.Entry;
                  try {
                     var10 = var1.getEntry$okhttp();
                     if (!(var10.getCurrentEditor$okhttp() == var1)) {
                        break label171;
                     }
                  } catch (java.lang.Throwable var28) {
                     var10000 = var28;
                     break label165;
                  }

                  label159:
                  if (var2) {
                     var var5: Int;
                     try {
                        if (var10.getReadable$okhttp()) {
                           break label159;
                        }

                        var5 = this.valueCount;
                     } catch (java.lang.Throwable var27) {
                        var10000 = var27;
                        break label165;
                     }

                     for (int var3 = 0; var3 < var5; var3++) {
                        var var11: BooleanArray;
                        try {
                           var11 = var1.getWritten$okhttp();
                        } catch (java.lang.Throwable var23) {
                           var10000 = var23;
                           break label165;
                        }

                        if (!var11[var3]) {
                           try {
                              var1.abort();
                              var var318: StringBuilder = new StringBuilder();
                              var318.append("Newly created entry didn't create value for index ");
                              var318.append(var3);
                              throw (new IllegalStateException(var318.toString())) as java.lang.Throwable;
                           } catch (java.lang.Throwable var12) {
                              var10000 = var12;
                              break label165;
                           }
                        }

                        try {
                           if (!this.fileSystem.exists(var10.getDirtyFiles$okhttp().get(var3))) {
                              var1.abort();
                              break label167;
                           }
                        } catch (java.lang.Throwable var26) {
                           var10000 = var26;
                           break label165;
                        }
                     }
                  }

                  var var324: Int;
                  try {
                     var324 = this.valueCount;
                  } catch (java.lang.Throwable var22) {
                     var10000 = var22;
                     break label165;
                  }

                  for (int var323 = 0; var323 < var324; var323++) {
                     var var327: File;
                     try {
                        var327 = var10.getDirtyFiles$okhttp().get(var323);
                     } catch (java.lang.Throwable var21) {
                        var10000 = var21;
                        break label165;
                     }

                     if (var2) {
                        try {
                           if (!var10.getZombie$okhttp()) {
                              if (this.fileSystem.exists(var327)) {
                                 var var319: File = var10.getCleanFiles$okhttp().get(var323);
                                 this.fileSystem.rename(var327, var319);
                                 var var6: Long = var10.getLengths$okhttp()[var323];
                                 var var8: Long = this.fileSystem.size(var319);
                                 var10.getLengths$okhttp()[var323] = var8;
                                 this.size = this.size - var6 + var8;
                              }
                              continue;
                           }
                        } catch (java.lang.Throwable var25) {
                           var10000 = var25;
                           break label165;
                        }
                     }

                     try {
                        this.fileSystem.delete(var327);
                     } catch (java.lang.Throwable var20) {
                        var10000 = var20;
                        break label165;
                     }
                  }

                  try {
                     var10.setCurrentEditor$okhttp(null as DiskLruCache.Editor);
                     if (var10.getZombie$okhttp()) {
                        this.removeEntry$okhttp(var10);
                        break label166;
                     }
                  } catch (java.lang.Throwable var24) {
                     var10000 = var24;
                     break label165;
                  }

                  label175: {
                     label107: {
                        try {
                           this.redundantOpCount++;
                           var320 = this.journalWriter;
                           if (var10.getReadable$okhttp()) {
                              break label107;
                           }
                        } catch (java.lang.Throwable var18) {
                           var10000 = var18;
                           break label165;
                        }

                        if (!var2) {
                           try {
                              this.lruEntries.remove(var10.getKey$okhttp());
                              var320.writeUtf8(REMOVE).writeByte(32);
                              var320.writeUtf8(var10.getKey$okhttp());
                              var320.writeByte(10);
                              break label175;
                           } catch (java.lang.Throwable var17) {
                              var10000 = var17;
                              break label165;
                           }
                        }
                     }

                     try {
                        var10.setReadable$okhttp(true);
                        var320.writeUtf8(CLEAN).writeByte(32);
                        var320.writeUtf8(var10.getKey$okhttp());
                        var10.writeLengths$okhttp(var320);
                        var320.writeByte(10);
                     } catch (java.lang.Throwable var16) {
                        var10000 = var16;
                        break label165;
                     }

                     if (var2) {
                        try {
                           var10.setSequenceNumber$okhttp((long)(this.nextSequenceNumber++));
                        } catch (java.lang.Throwable var15) {
                           var10000 = var15;
                           break label165;
                        }
                     }
                  }

                  label93: {
                     try {
                        var320.flush();
                        if (this.size <= this.maxSize && !this.journalRebuildRequired()) {
                           break label93;
                        }
                     } catch (java.lang.Throwable var14) {
                        var10000 = var14;
                        break label165;
                     }

                     try {
                        TaskQueue.schedule$default(this.cleanupQueue, this.cleanupTask, 0L, 2, null);
                     } catch (java.lang.Throwable var13) {
                        var10000 = var13;
                        break label165;
                     }
                  }

                  // $VF: monitorexit
                  return;
               }

               label111:
               try {
                  throw (new IllegalStateException("Check failed.".toString())) as java.lang.Throwable;
               } catch (java.lang.Throwable var19) {
                  var10000 = var19;
                  break label111;
               }
            }

            // $VF: monitorexit
            throw var10000;
         }

         // $VF: monitorexit
         return;
      }

      // $VF: monitorexit
   }

   @Throws(java/io/IOException::class)
   public fun delete() {
      this.close();
      this.fileSystem.deleteContents(this.directory);
   }

   @Throws(java/io/IOException::class)
   fun edit(var1: java.lang.String): DiskLruCache.Editor {
      return edit$default(this, var1, 0L, 2, null);
   }

   @Throws(java/io/IOException::class)
   public fun edit(key: String, expectedSequenceNumber: Long): okhttp3.internal.cache.DiskLruCache.Editor? {
      synchronized (this){} // $VF: monitorenter 

      label102: {
         var var10000: java.lang.Throwable;
         label106: {
            var var9: DiskLruCache.Entry;
            label107: {
               try {
                  this.initialize();
                  this.checkNotClosed();
                  this.validateKey(var1);
                  var9 = this.lruEntries.get(var1);
                  if (var2 == ANY_SEQUENCE_NUMBER) {
                     break label107;
                  }
               } catch (java.lang.Throwable var18) {
                  var10000 = var18;
                  break label106;
               }

               if (var9 == null) {
                  break label102;
               }

               var var5: Long;
               try {
                  var5 = var9.getSequenceNumber$okhttp();
               } catch (java.lang.Throwable var17) {
                  var10000 = var17;
                  break label106;
               }

               if (var5 != var2) {
                  break label102;
               }
            }

            var var8: DiskLruCache.Editor;
            if (var9 != null) {
               try {
                  var8 = var9.getCurrentEditor$okhttp();
               } catch (java.lang.Throwable var16) {
                  var10000 = var16;
                  break label106;
               }
            } else {
               var8 = null;
            }

            if (var8 != null) {
               // $VF: monitorexit
               return null;
            }

            if (var9 != null) {
               var var4: Int;
               try {
                  var4 = var9.getLockingSourceCount$okhttp();
               } catch (java.lang.Throwable var15) {
                  var10000 = var15;
                  break label106;
               }

               if (var4 != 0) {
                  // $VF: monitorexit
                  return null;
               }
            }

            label649: {
               try {
                  if (!this.mostRecentTrimFailed && !this.mostRecentRebuildFailed) {
                     break label649;
                  }
               } catch (java.lang.Throwable var14) {
                  var10000 = var14;
                  break label106;
               }

               try {
                  TaskQueue.schedule$default(this.cleanupQueue, this.cleanupTask, 0L, 2, null);
               } catch (java.lang.Throwable var13) {
                  var10000 = var13;
                  break label106;
               }

               // $VF: monitorexit
               return null;
            }

            var var7: Boolean;
            try {
               var var102: BufferedSink = this.journalWriter;
               var102.writeUtf8(DIRTY).writeByte(32).writeUtf8(var1).writeByte(10);
               var102.flush();
               var7 = this.hasJournalErrors;
            } catch (java.lang.Throwable var12) {
               var10000 = var12;
               break label106;
            }

            if (var7) {
               // $VF: monitorexit
               return null;
            }

            var var103: DiskLruCache.Entry = var9;
            if (var9 == null) {
               try {
                  var103 = new DiskLruCache.Entry(this, var1);
                  this.lruEntries.put(var1, var103);
               } catch (java.lang.Throwable var11) {
                  var10000 = var11;
                  break label106;
               }
            }

            try {
               var101 = new DiskLruCache.Editor(this, var103);
               var103.setCurrentEditor$okhttp(var101);
            } catch (java.lang.Throwable var10) {
               var10000 = var10;
               break label106;
            }

            // $VF: monitorexit
            return var101;
         }

         // $VF: monitorexit
         throw var10000;
      }

      // $VF: monitorexit
      return null;
   }

   @Throws(java/io/IOException::class)
   public fun evictAll() {
      synchronized (this){} // $VF: monitorenter 

      var var10000: java.lang.Throwable;
      label50: {
         var var35: Array<Any>;
         try {
            this.initialize();
            var var3: java.util.Collection = this.lruEntries.values();
            var35 = var3.toArray(new DiskLruCache.Entry[0]);
         } catch (java.lang.Throwable var9) {
            var10000 = var9;
            break label50;
         }

         label47:
         if (var35 != null) {
            var var2: Int;
            var var4: Array<DiskLruCache.Entry>;
            try {
               var4 = var35 as DiskLruCache.Entry[];
               var2 = (var35 as DiskLruCache.Entry[]).length;
            } catch (java.lang.Throwable var7) {
               var10000 = var7;
               break label47;
            }

            for (int var1 = 0; var1 < var2; var1++) {
               var var36: DiskLruCache.Entry = var4[var1];

               try {
                  this.removeEntry$okhttp(var36);
               } catch (java.lang.Throwable var6) {
                  var10000 = var6;
                  break label47;
               }
            }

            try {
               this.mostRecentTrimFailed = false;
            } catch (java.lang.Throwable var5) {
               var10000 = var5;
               break label47;
            }

            // $VF: monitorexit
            return;
         } else {
            label46:
            try {
               throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            } catch (java.lang.Throwable var8) {
               var10000 = var8;
               break label46;
            }
         }
      }

      // $VF: monitorexit
      throw var10000;
   }

   @Throws(java/io/IOException::class)
   public override fun flush() {
      synchronized (this){} // $VF: monitorenter 

      var var10000: java.lang.Throwable;
      label28: {
         var var1: Boolean;
         try {
            var1 = this.initialized;
         } catch (java.lang.Throwable var4) {
            var10000 = var4;
            break label28;
         }

         if (!var1) {
            // $VF: monitorexit
            return;
         }

         try {
            this.checkNotClosed();
            this.trimToSize();
            var var9: BufferedSink = this.journalWriter;
            var9.flush();
         } catch (java.lang.Throwable var3) {
            var10000 = var3;
            break label28;
         }

         // $VF: monitorexit
         return;
      }

      // $VF: monitorexit
      throw var10000;
   }

   @Throws(java/io/IOException::class)
   public operator fun get(key: String): okhttp3.internal.cache.DiskLruCache.Snapshot? {
      synchronized (this){} // $VF: monitorenter 

      var var10000: java.lang.Throwable;
      label42: {
         var var2: DiskLruCache.Entry;
         try {
            this.initialize();
            this.checkNotClosed();
            this.validateKey(var1);
            var2 = this.lruEntries.get(var1);
         } catch (java.lang.Throwable var6) {
            var10000 = var6;
            break label42;
         }

         if (var2 == null) {
            // $VF: monitorexit
            return null;
         }

         var var3: DiskLruCache.Snapshot;
         try {
            var3 = var2.snapshot$okhttp();
         } catch (java.lang.Throwable var5) {
            var10000 = var5;
            break label42;
         }

         if (var3 == null) {
            // $VF: monitorexit
            return null;
         }

         try {
            this.redundantOpCount++;
            var var17: BufferedSink = this.journalWriter;
            var17.writeUtf8(READ).writeByte(32).writeUtf8(var1).writeByte(10);
            if (this.journalRebuildRequired()) {
               TaskQueue.schedule$default(this.cleanupQueue, this.cleanupTask, 0L, 2, null);
            }
         } catch (java.lang.Throwable var4) {
            var10000 = var4;
            break label42;
         }

         // $VF: monitorexit
         return var3;
      }

      // $VF: monitorexit
      throw var10000;
   }

   @Throws(java/io/IOException::class)
   public fun initialize() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.createStatement(DomHelper.java:27)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:157)
      //
      // Bytecode:
      // 000: aload 0
      // 001: monitorenter
      // 002: getstatic okhttp3/internal/Util.assertionsEnabled Z
      // 005: ifeq 058
      // 008: aload 0
      // 009: invokestatic java/lang/Thread.holdsLock (Ljava/lang/Object;)Z
      // 00c: ifeq 012
      // 00f: goto 058
      // 012: new java/lang/AssertionError
      // 015: astore 2
      // 016: new java/lang/StringBuilder
      // 019: astore 3
      // 01a: aload 3
      // 01b: invokespecial java/lang/StringBuilder.<init> ()V
      // 01e: aload 3
      // 01f: ldc_w "Thread "
      // 022: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 025: pop
      // 026: invokestatic java/lang/Thread.currentThread ()Ljava/lang/Thread;
      // 029: astore 4
      // 02b: aload 4
      // 02d: ldc_w "Thread.currentThread()"
      // 030: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue (Ljava/lang/Object;Ljava/lang/String;)V
      // 033: aload 3
      // 034: aload 4
      // 036: invokevirtual java/lang/Thread.getName ()Ljava/lang/String;
      // 039: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 03c: pop
      // 03d: aload 3
      // 03e: ldc_w " MUST hold lock on "
      // 041: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 044: pop
      // 045: aload 3
      // 046: aload 0
      // 047: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 04a: pop
      // 04b: aload 2
      // 04c: aload 3
      // 04d: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 050: invokespecial java/lang/AssertionError.<init> (Ljava/lang/Object;)V
      // 053: aload 2
      // 054: checkcast java/lang/Throwable
      // 057: athrow
      // 058: aload 0
      // 059: getfield okhttp3/internal/cache/DiskLruCache.initialized Z
      // 05c: istore 1
      // 05d: iload 1
      // 05e: ifeq 064
      // 061: aload 0
      // 062: monitorexit
      // 063: return
      // 064: aload 0
      // 065: getfield okhttp3/internal/cache/DiskLruCache.fileSystem Lokhttp3/internal/io/FileSystem;
      // 068: aload 0
      // 069: getfield okhttp3/internal/cache/DiskLruCache.journalFileBackup Ljava/io/File;
      // 06c: invokeinterface okhttp3/internal/io/FileSystem.exists (Ljava/io/File;)Z 2
      // 071: ifeq 0a5
      // 074: aload 0
      // 075: getfield okhttp3/internal/cache/DiskLruCache.fileSystem Lokhttp3/internal/io/FileSystem;
      // 078: aload 0
      // 079: getfield okhttp3/internal/cache/DiskLruCache.journalFile Ljava/io/File;
      // 07c: invokeinterface okhttp3/internal/io/FileSystem.exists (Ljava/io/File;)Z 2
      // 081: ifeq 094
      // 084: aload 0
      // 085: getfield okhttp3/internal/cache/DiskLruCache.fileSystem Lokhttp3/internal/io/FileSystem;
      // 088: aload 0
      // 089: getfield okhttp3/internal/cache/DiskLruCache.journalFileBackup Ljava/io/File;
      // 08c: invokeinterface okhttp3/internal/io/FileSystem.delete (Ljava/io/File;)V 2
      // 091: goto 0a5
      // 094: aload 0
      // 095: getfield okhttp3/internal/cache/DiskLruCache.fileSystem Lokhttp3/internal/io/FileSystem;
      // 098: aload 0
      // 099: getfield okhttp3/internal/cache/DiskLruCache.journalFileBackup Ljava/io/File;
      // 09c: aload 0
      // 09d: getfield okhttp3/internal/cache/DiskLruCache.journalFile Ljava/io/File;
      // 0a0: invokeinterface okhttp3/internal/io/FileSystem.rename (Ljava/io/File;Ljava/io/File;)V 3
      // 0a5: aload 0
      // 0a6: aload 0
      // 0a7: getfield okhttp3/internal/cache/DiskLruCache.fileSystem Lokhttp3/internal/io/FileSystem;
      // 0aa: aload 0
      // 0ab: getfield okhttp3/internal/cache/DiskLruCache.journalFileBackup Ljava/io/File;
      // 0ae: invokestatic okhttp3/internal/Util.isCivilized (Lokhttp3/internal/io/FileSystem;Ljava/io/File;)Z
      // 0b1: putfield okhttp3/internal/cache/DiskLruCache.civilizedFileSystem Z
      // 0b4: aload 0
      // 0b5: getfield okhttp3/internal/cache/DiskLruCache.fileSystem Lokhttp3/internal/io/FileSystem;
      // 0b8: aload 0
      // 0b9: getfield okhttp3/internal/cache/DiskLruCache.journalFile Ljava/io/File;
      // 0bc: invokeinterface okhttp3/internal/io/FileSystem.exists (Ljava/io/File;)Z 2
      // 0c1: istore 1
      // 0c2: iload 1
      // 0c3: ifeq 134
      // 0c6: aload 0
      // 0c7: invokespecial okhttp3/internal/cache/DiskLruCache.readJournal ()V
      // 0ca: aload 0
      // 0cb: invokespecial okhttp3/internal/cache/DiskLruCache.processJournal ()V
      // 0ce: aload 0
      // 0cf: bipush 1
      // 0d0: putfield okhttp3/internal/cache/DiskLruCache.initialized Z
      // 0d3: aload 0
      // 0d4: monitorexit
      // 0d5: return
      // 0d6: astore 4
      // 0d8: getstatic okhttp3/internal/platform/Platform.Companion Lokhttp3/internal/platform/Platform$Companion;
      // 0db: invokevirtual okhttp3/internal/platform/Platform$Companion.get ()Lokhttp3/internal/platform/Platform;
      // 0de: astore 2
      // 0df: new java/lang/StringBuilder
      // 0e2: astore 3
      // 0e3: aload 3
      // 0e4: invokespecial java/lang/StringBuilder.<init> ()V
      // 0e7: aload 3
      // 0e8: ldc_w "DiskLruCache "
      // 0eb: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0ee: pop
      // 0ef: aload 3
      // 0f0: aload 0
      // 0f1: getfield okhttp3/internal/cache/DiskLruCache.directory Ljava/io/File;
      // 0f4: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 0f7: pop
      // 0f8: aload 3
      // 0f9: ldc_w " is corrupt: "
      // 0fc: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0ff: pop
      // 100: aload 3
      // 101: aload 4
      // 103: invokevirtual java/io/IOException.getMessage ()Ljava/lang/String;
      // 106: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 109: pop
      // 10a: aload 3
      // 10b: ldc_w ", removing"
      // 10e: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 111: pop
      // 112: aload 2
      // 113: aload 3
      // 114: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 117: bipush 5
      // 118: aload 4
      // 11a: checkcast java/lang/Throwable
      // 11d: invokevirtual okhttp3/internal/platform/Platform.log (Ljava/lang/String;ILjava/lang/Throwable;)V
      // 120: aload 0
      // 121: invokevirtual okhttp3/internal/cache/DiskLruCache.delete ()V
      // 124: aload 0
      // 125: bipush 0
      // 126: putfield okhttp3/internal/cache/DiskLruCache.closed Z
      // 129: goto 134
      // 12c: astore 2
      // 12d: aload 0
      // 12e: bipush 0
      // 12f: putfield okhttp3/internal/cache/DiskLruCache.closed Z
      // 132: aload 2
      // 133: athrow
      // 134: aload 0
      // 135: invokevirtual okhttp3/internal/cache/DiskLruCache.rebuildJournal$okhttp ()V
      // 138: aload 0
      // 139: bipush 1
      // 13a: putfield okhttp3/internal/cache/DiskLruCache.initialized Z
      // 13d: aload 0
      // 13e: monitorexit
      // 13f: return
      // 140: astore 2
      // 141: aload 0
      // 142: monitorexit
      // 143: aload 2
      // 144: athrow
   }

   public fun isClosed(): Boolean {
      label13: {
         synchronized (this){} // $VF: monitorenter 

         try {
            var var1: Boolean = this.closed;
         } catch (java.lang.Throwable var3) {
            // $VF: monitorexit
         }

         // $VF: monitorexit
      }
   }

   @Throws(java/io/IOException::class)
   internal fun rebuildJournal() {
      label101: {
         synchronized (this){} // $VF: monitorenter 

         label98: {
            var var10000: java.lang.Throwable;
            label102: {
               var var1: BufferedSink;
               try {
                  var1 = this.journalWriter;
               } catch (java.lang.Throwable var16) {
                  var10000 = var16;
                  break label102;
               }

               if (var1 != null) {
                  try {
                     var1.close();
                  } catch (java.lang.Throwable var15) {
                     var10000 = var15;
                     break label102;
                  }
               }

               var var2: java.lang.Throwable;
               try {
                  var138 = Okio.buffer(this.fileSystem.sink(this.journalFileTmp));
                  var2 = null as java.lang.Throwable;
               } catch (java.lang.Throwable var14) {
                  var10000 = var14;
                  break label102;
               }

               label103: {
                  label85: {
                     var var3: java.util.Iterator;
                     var var5: BufferedSink;
                     try {
                        var5 = var138 as BufferedSink;
                        (var138 as BufferedSink).writeUtf8(MAGIC).writeByte(10);
                        var5.writeUtf8(VERSION_1).writeByte(10);
                        var5.writeDecimalLong((long)this.appVersion).writeByte(10);
                        var5.writeDecimalLong((long)this.valueCount).writeByte(10);
                        var5.writeByte(10);
                        var3 = this.lruEntries.values().iterator();
                     } catch (java.lang.Throwable var12) {
                        var10000 = var12;
                        break label85;
                     }

                     label84:
                     while (true) {
                        while (true) {
                           var var4: DiskLruCache.Entry;
                           try {
                              if (!var3.hasNext()) {
                                 break;
                              }

                              var4 = var3.next() as DiskLruCache.Entry;
                              if (var4.getCurrentEditor$okhttp() != null) {
                                 var5.writeUtf8(DIRTY).writeByte(32);
                                 var5.writeUtf8(var4.getKey$okhttp());
                                 var5.writeByte(10);
                                 continue;
                              }
                           } catch (java.lang.Throwable var13) {
                              var10000 = var13;
                              break label84;
                           }

                           try {
                              var5.writeUtf8(CLEAN).writeByte(32);
                              var5.writeUtf8(var4.getKey$okhttp());
                              var4.writeLengths$okhttp(var5);
                              var5.writeByte(10);
                           } catch (java.lang.Throwable var11) {
                              var10000 = var11;
                              break label84;
                           }
                        }

                        try {
                           break label103;
                        } catch (java.lang.Throwable var10) {
                           var10000 = var10;
                           break;
                        }
                     }
                  }

                  var2 = var10000;

                  try {
                     throw var2;
                  } catch (java.lang.Throwable var7) {
                     try {
                        CloseableKt.closeFinally(var138, var2);
                     } catch (java.lang.Throwable var6) {
                        var10000 = var6;
                        break label102;
                     }
                  }
               }

               try {
                  CloseableKt.closeFinally(var138, var2);
                  if (this.fileSystem.exists(this.journalFile)) {
                     this.fileSystem.rename(this.journalFile, this.journalFileBackup);
                  }
               } catch (java.lang.Throwable var9) {
                  var10000 = var9;
                  break label102;
               }

               label59:
               try {
                  this.fileSystem.rename(this.journalFileTmp, this.journalFile);
                  this.fileSystem.delete(this.journalFileBackup);
                  this.journalWriter = this.newJournalWriter();
                  this.hasJournalErrors = false;
                  this.mostRecentRebuildFailed = false;
                  break label98;
               } catch (java.lang.Throwable var8) {
                  var10000 = var8;
                  break label59;
               }
            }

            // $VF: monitorexit
            throw var10000;
         }

         // $VF: monitorexit
      }
   }

   @Throws(java/io/IOException::class)
   public fun remove(key: String): Boolean {
      synchronized (this){} // $VF: monitorenter 

      var var10000: java.lang.Throwable;
      label38: {
         try {
            this.initialize();
            this.checkNotClosed();
            this.validateKey(var1);
            var15 = this.lruEntries.get(var1);
         } catch (java.lang.Throwable var5) {
            var10000 = var5;
            break label38;
         }

         if (var15 == null) {
            // $VF: monitorexit
            return false;
         }

         var var2: Boolean;
         try {
            var2 = this.removeEntry$okhttp(var15);
         } catch (java.lang.Throwable var4) {
            var10000 = var4;
            break label38;
         }

         if (var2) {
            try {
               if (this.size <= this.maxSize) {
                  this.mostRecentTrimFailed = false;
               }
            } catch (java.lang.Throwable var3) {
               var10000 = var3;
               break label38;
            }
         }

         // $VF: monitorexit
         return var2;
      }

      // $VF: monitorexit
      throw var10000;
   }

   @Throws(java/io/IOException::class)
   internal fun removeEntry(entry: okhttp3.internal.cache.DiskLruCache.Entry): Boolean {
      if (!this.civilizedFileSystem) {
         if (var1.getLockingSourceCount$okhttp() > 0) {
            var var4: BufferedSink = this.journalWriter;
            if (this.journalWriter != null) {
               this.journalWriter.writeUtf8(DIRTY);
               var4.writeByte(32);
               var4.writeUtf8(var1.getKey$okhttp());
               var4.writeByte(10);
               var4.flush();
            }
         }

         if (var1.getLockingSourceCount$okhttp() > 0 || var1.getCurrentEditor$okhttp() != null) {
            var1.setZombie$okhttp(true);
            return true;
         }
      }

      var var5: DiskLruCache.Editor = var1.getCurrentEditor$okhttp();
      if (var5 != null) {
         var5.detach$okhttp();
      }

      var var2: Int = 0;

      for (int var3 = this.valueCount; var2 < var3; var2++) {
         this.fileSystem.delete(var1.getCleanFiles$okhttp().get(var2));
         this.size = this.size - var1.getLengths$okhttp()[var2];
         var1.getLengths$okhttp()[var2] = 0L;
      }

      this.redundantOpCount++;
      var var6: BufferedSink = this.journalWriter;
      if (this.journalWriter != null) {
         this.journalWriter.writeUtf8(REMOVE);
         var6.writeByte(32);
         var6.writeUtf8(var1.getKey$okhttp());
         var6.writeByte(10);
      }

      this.lruEntries.remove(var1.getKey$okhttp());
      if (this.journalRebuildRequired()) {
         TaskQueue.schedule$default(this.cleanupQueue, this.cleanupTask, 0L, 2, null);
      }

      return true;
   }

   @Throws(java/io/IOException::class)
   public fun size(): Long {
      label13: {
         synchronized (this){} // $VF: monitorenter 

         try {
            this.initialize();
            var var1: Long = this.size;
         } catch (java.lang.Throwable var4) {
            // $VF: monitorexit
         }

         // $VF: monitorexit
      }
   }

   @Throws(java/io/IOException::class)
   public fun snapshots(): MutableIterator<okhttp3.internal.cache.DiskLruCache.Snapshot> {
      label13: {
         synchronized (this){} // $VF: monitorenter 

         try {
            this.initialize();
            var var4: java.util.Iterator = new java.util.Iterator<DiskLruCache.Snapshot>(this) {
               private final java.util.Iterator<DiskLruCache.Entry> delegate;
               private DiskLruCache.Snapshot nextSnapshot;
               private DiskLruCache.Snapshot removeSnapshot;
               final DiskLruCache this$0;

               {
                  this.this$0 = var1;
                  var var2: java.util.Iterator = new ArrayList<>(var1.getLruEntries$okhttp().values()).iterator();
                  this.delegate = var2;
               }

               // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
               // $VF: Could not inline inconsistent finally blocks
               // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
               @Override
               public boolean hasNext() {
                  if (this.nextSnapshot != null) {
                     return true;
                  } else {
                     var var2: DiskLruCache = this.this$0;
                     synchronized (this.this$0){} // $VF: monitorenter 

                     var var10000: java.lang.Throwable;
                     label60: {
                        var var1: Boolean;
                        try {
                           var1 = this.this$0.getClosed$okhttp();
                        } catch (java.lang.Throwable var8) {
                           var10000 = var8;
                           break label60;
                        }

                        if (var1) {
                           // $VF: monitorexit
                           return false;
                        }

                        while (true) {
                           var var3: DiskLruCache.Entry;
                           try {
                              if (!this.delegate.hasNext()) {
                                 break;
                              }

                              var3 = this.delegate.next();
                           } catch (java.lang.Throwable var7) {
                              var10000 = var7;
                              break label60;
                           }

                           if (var3 != null) {
                              try {
                                 var34 = var3.snapshot$okhttp();
                              } catch (java.lang.Throwable var6) {
                                 var10000 = var6;
                                 break label60;
                              }

                              if (var34 != null) {
                                 try {
                                    this.nextSnapshot = var34;
                                 } catch (java.lang.Throwable var4) {
                                    var10000 = var4;
                                    break label60;
                                 }

                                 // $VF: monitorexit
                                 return true;
                              }
                           }
                        }

                        try {
                           ;
                        } catch (java.lang.Throwable var5) {
                           var10000 = var5;
                           break label60;
                        }

                        // $VF: monitorexit
                        return false;
                     }

                     // $VF: monitorexit
                     throw var10000;
                  }
               }

               public DiskLruCache.Snapshot next() {
                  if (this.hasNext()) {
                     var var1: DiskLruCache.Snapshot = this.nextSnapshot;
                     this.removeSnapshot = this.nextSnapshot;
                     this.nextSnapshot = null as DiskLruCache.Snapshot;
                     return var1;
                  } else {
                     throw (new NoSuchElementException()) as java.lang.Throwable;
                  }
               }

               @Override
               public void remove() {
                  var var1: DiskLruCache.Snapshot = this.removeSnapshot;
                  label17:
                  if (this.removeSnapshot != null) {
                     try {
                        try {
                           this.this$0.remove(var1.key());
                        } catch (IOException var2) {
                        }
                     } catch (java.lang.Throwable var3) {
                        this.removeSnapshot = null as DiskLruCache.Snapshot;
                     }

                     this.removeSnapshot = null as DiskLruCache.Snapshot;
                  } else {
                     throw (new IllegalStateException("remove() before next()".toString())) as java.lang.Throwable;
                  }
               }
            };
         } catch (java.lang.Throwable var2) {
            // $VF: monitorexit
         }

         // $VF: monitorexit
      }
   }

   @Throws(java/io/IOException::class)
   public fun trimToSize() {
      while (this.size > this.maxSize) {
         if (!this.removeOldestEntry()) {
            return;
         }
      }

      this.mostRecentTrimFailed = false;
   }

   companion object Companion private constructor() {
      public final val ANY_SEQUENCE_NUMBER: Long
      public final val CLEAN: String
      public final val DIRTY: String
      public final val JOURNAL_FILE: String
      public final val JOURNAL_FILE_BACKUP: String
      public final val JOURNAL_FILE_TEMP: String
      public final val LEGAL_KEY_PATTERN: Regex
      public final val MAGIC: String
      public final val READ: String
      public final val REMOVE: String
      public final val VERSION_1: String

   }

   inner class Editor internal constructor(entry: okhttp3.internal.cache.DiskLruCache.Entry) {
      DiskLruCache this$0;

      private final var done: Boolean
      internal final val entry: okhttp3.internal.cache.DiskLruCache.Entry
      internal final val written: BooleanArray?

      init {
         this.this$0 = var1;
         this.entry = var2;
         var var3: BooleanArray;
         if (var2.getReadable$okhttp()) {
            var3 = null;
         } else {
            var3 = new boolean[var1.getValueCount$okhttp()];
         }

         this.written = var3;
      }

      @Throws(java/io/IOException::class)
      public fun abort() {
         var var1: DiskLruCache = this.this$0;
         synchronized (this.this$0) {
            if (!(this.done xor true)) {
               throw (new IllegalStateException("Check failed.".toString())) as java.lang.Throwable;
            }

            if (this.entry.getCurrentEditor$okhttp() == this) {
               this.this$0.completeEdit$okhttp(this, false);
            }

            this.done = true;
         }

         // $VF: monitorexit
      }

      @Throws(java/io/IOException::class)
      public fun commit() {
         var var1: DiskLruCache = this.this$0;
         synchronized (this.this$0) {
            if (!(this.done xor true)) {
               throw (new IllegalStateException("Check failed.".toString())) as java.lang.Throwable;
            }

            if (this.entry.getCurrentEditor$okhttp() == this) {
               this.this$0.completeEdit$okhttp(this, true);
            }

            this.done = true;
         }

         // $VF: monitorexit
      }

      internal fun detach() {
         if (this.entry.getCurrentEditor$okhttp() == this) {
            if (DiskLruCache.access$getCivilizedFileSystem$p(this.this$0)) {
               this.this$0.completeEdit$okhttp(this, false);
            } else {
               this.entry.setZombie$okhttp(true);
            }
         }
      }

      public fun newSink(index: Int): Sink {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         // java.lang.RuntimeException: parsing failure!
         //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
         //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.createStatement(DomHelper.java:27)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:157)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield okhttp3/internal/cache/DiskLruCache$Editor.this$0 Lokhttp3/internal/cache/DiskLruCache;
         // 04: astore 2
         // 05: aload 2
         // 06: monitorenter
         // 07: aload 0
         // 08: getfield okhttp3/internal/cache/DiskLruCache$Editor.done Z
         // 0b: bipush 1
         // 0c: ixor
         // 0d: ifeq 8f
         // 10: aload 0
         // 11: getfield okhttp3/internal/cache/DiskLruCache$Editor.entry Lokhttp3/internal/cache/DiskLruCache$Entry;
         // 14: invokevirtual okhttp3/internal/cache/DiskLruCache$Entry.getCurrentEditor$okhttp ()Lokhttp3/internal/cache/DiskLruCache$Editor;
         // 17: aload 0
         // 18: checkcast okhttp3/internal/cache/DiskLruCache$Editor
         // 1b: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
         // 1e: bipush 1
         // 1f: ixor
         // 20: ifeq 2b
         // 23: invokestatic okio/Okio.blackhole ()Lokio/Sink;
         // 26: astore 3
         // 27: aload 2
         // 28: monitorexit
         // 29: aload 3
         // 2a: areturn
         // 2b: aload 0
         // 2c: getfield okhttp3/internal/cache/DiskLruCache$Editor.entry Lokhttp3/internal/cache/DiskLruCache$Entry;
         // 2f: invokevirtual okhttp3/internal/cache/DiskLruCache$Entry.getReadable$okhttp ()Z
         // 32: ifne 42
         // 35: aload 0
         // 36: getfield okhttp3/internal/cache/DiskLruCache$Editor.written [Z
         // 39: astore 3
         // 3a: aload 3
         // 3b: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
         // 3e: aload 3
         // 3f: iload 1
         // 40: bipush 1
         // 41: bastore
         // 42: aload 0
         // 43: getfield okhttp3/internal/cache/DiskLruCache$Editor.entry Lokhttp3/internal/cache/DiskLruCache$Entry;
         // 46: invokevirtual okhttp3/internal/cache/DiskLruCache$Entry.getDirtyFiles$okhttp ()Ljava/util/List;
         // 49: iload 1
         // 4a: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
         // 4f: checkcast java/io/File
         // 52: astore 3
         // 53: aload 0
         // 54: getfield okhttp3/internal/cache/DiskLruCache$Editor.this$0 Lokhttp3/internal/cache/DiskLruCache;
         // 57: invokevirtual okhttp3/internal/cache/DiskLruCache.getFileSystem$okhttp ()Lokhttp3/internal/io/FileSystem;
         // 5a: aload 3
         // 5b: invokeinterface okhttp3/internal/io/FileSystem.sink (Ljava/io/File;)Lokio/Sink; 2
         // 60: astore 4
         // 62: new okhttp3/internal/cache/FaultHidingSink
         // 65: astore 5
         // 67: new okhttp3/internal/cache/DiskLruCache$Editor$newSink$$inlined$synchronized$lambda$1
         // 6a: astore 3
         // 6b: aload 3
         // 6c: aload 0
         // 6d: iload 1
         // 6e: invokespecial okhttp3/internal/cache/DiskLruCache$Editor$newSink$$inlined$synchronized$lambda$1.<init> (Lokhttp3/internal/cache/DiskLruCache$Editor;I)V
         // 71: aload 5
         // 73: aload 4
         // 75: aload 3
         // 76: checkcast kotlin/jvm/functions/Function1
         // 79: invokespecial okhttp3/internal/cache/FaultHidingSink.<init> (Lokio/Sink;Lkotlin/jvm/functions/Function1;)V
         // 7c: aload 5
         // 7e: checkcast okio/Sink
         // 81: astore 3
         // 82: aload 2
         // 83: monitorexit
         // 84: aload 3
         // 85: areturn
         // 86: astore 3
         // 87: invokestatic okio/Okio.blackhole ()Lokio/Sink;
         // 8a: astore 3
         // 8b: aload 2
         // 8c: monitorexit
         // 8d: aload 3
         // 8e: areturn
         // 8f: new java/lang/IllegalStateException
         // 92: astore 3
         // 93: aload 3
         // 94: ldc "Check failed."
         // 96: invokevirtual java/lang/Object.toString ()Ljava/lang/String;
         // 99: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
         // 9c: aload 3
         // 9d: checkcast java/lang/Throwable
         // a0: athrow
         // a1: astore 3
         // a2: aload 2
         // a3: monitorexit
         // a4: aload 3
         // a5: athrow
      }

      public fun newSource(index: Int): Source? {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         // java.lang.RuntimeException: parsing failure!
         //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
         //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.createStatement(DomHelper.java:27)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:157)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield okhttp3/internal/cache/DiskLruCache$Editor.this$0 Lokhttp3/internal/cache/DiskLruCache;
         // 04: astore 5
         // 06: aload 5
         // 08: monitorenter
         // 09: aload 0
         // 0a: getfield okhttp3/internal/cache/DiskLruCache$Editor.done Z
         // 0d: bipush 1
         // 0e: ixor
         // 0f: ifeq 6d
         // 12: aload 0
         // 13: getfield okhttp3/internal/cache/DiskLruCache$Editor.entry Lokhttp3/internal/cache/DiskLruCache$Entry;
         // 16: invokevirtual okhttp3/internal/cache/DiskLruCache$Entry.getReadable$okhttp ()Z
         // 19: istore 2
         // 1a: aconst_null
         // 1b: astore 3
         // 1c: iload 2
         // 1d: ifeq 68
         // 20: aload 0
         // 21: getfield okhttp3/internal/cache/DiskLruCache$Editor.entry Lokhttp3/internal/cache/DiskLruCache$Entry;
         // 24: invokevirtual okhttp3/internal/cache/DiskLruCache$Entry.getCurrentEditor$okhttp ()Lokhttp3/internal/cache/DiskLruCache$Editor;
         // 27: aload 0
         // 28: checkcast okhttp3/internal/cache/DiskLruCache$Editor
         // 2b: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
         // 2e: bipush 1
         // 2f: ixor
         // 30: ifne 68
         // 33: aload 0
         // 34: getfield okhttp3/internal/cache/DiskLruCache$Editor.entry Lokhttp3/internal/cache/DiskLruCache$Entry;
         // 37: invokevirtual okhttp3/internal/cache/DiskLruCache$Entry.getZombie$okhttp ()Z
         // 3a: istore 2
         // 3b: iload 2
         // 3c: ifeq 42
         // 3f: goto 68
         // 42: aload 0
         // 43: getfield okhttp3/internal/cache/DiskLruCache$Editor.this$0 Lokhttp3/internal/cache/DiskLruCache;
         // 46: invokevirtual okhttp3/internal/cache/DiskLruCache.getFileSystem$okhttp ()Lokhttp3/internal/io/FileSystem;
         // 49: aload 0
         // 4a: getfield okhttp3/internal/cache/DiskLruCache$Editor.entry Lokhttp3/internal/cache/DiskLruCache$Entry;
         // 4d: invokevirtual okhttp3/internal/cache/DiskLruCache$Entry.getCleanFiles$okhttp ()Ljava/util/List;
         // 50: iload 1
         // 51: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
         // 56: checkcast java/io/File
         // 59: invokeinterface okhttp3/internal/io/FileSystem.source (Ljava/io/File;)Lokio/Source; 2
         // 5e: astore 4
         // 60: aload 4
         // 62: astore 3
         // 63: aload 5
         // 65: monitorexit
         // 66: aload 3
         // 67: areturn
         // 68: aload 5
         // 6a: monitorexit
         // 6b: aconst_null
         // 6c: areturn
         // 6d: new java/lang/IllegalStateException
         // 70: astore 3
         // 71: aload 3
         // 72: ldc "Check failed."
         // 74: invokevirtual java/lang/Object.toString ()Ljava/lang/String;
         // 77: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
         // 7a: aload 3
         // 7b: checkcast java/lang/Throwable
         // 7e: athrow
         // 7f: astore 3
         // 80: aload 5
         // 82: monitorexit
         // 83: aload 3
         // 84: athrow
         // 85: astore 4
         // 87: goto 63
      }
   }

   internal inner class Entry internal constructor(key: String) {
      DiskLruCache this$0;

      internal final val cleanFiles: MutableList<File>
      internal final var currentEditor: okhttp3.internal.cache.DiskLruCache.Editor?
      internal final val dirtyFiles: MutableList<File>
      internal final val key: String
      internal final val lengths: LongArray
      internal final var lockingSourceCount: Int
      internal final var readable: Boolean
      internal final var sequenceNumber: Long
      internal final var zombie: Boolean

      init {
         this.this$0 = var1;
         this.key = var2;
         this.lengths = new long[var1.getValueCount$okhttp()];
         this.cleanFiles = new ArrayList<>();
         this.dirtyFiles = new ArrayList<>();
         var var6: StringBuilder = new StringBuilder(var2);
         var6.append('.');
         var var4: Int = var6.length();
         var var5: Int = var1.getValueCount$okhttp();

         for (int var3 = 0; var3 < var5; var3++) {
            var6.append(var3);
            this.cleanFiles.add(new File(var1.getDirectory(), var6.toString()));
            var6.append(".tmp");
            this.dirtyFiles.add(new File(var1.getDirectory(), var6.toString()));
            var6.setLength(var4);
         }
      }

      @Throws(java/io/IOException::class)
      private fun invalidLengths(strings: List<String>): Nothing {
         var var2: StringBuilder = new StringBuilder();
         var2.append("unexpected journal line: ");
         var2.append(var1);
         throw (new IOException(var2.toString())) as java.lang.Throwable;
      }

      private fun newSource(index: Int): Source {
         var var2: Source = this.this$0.getFileSystem$okhttp().source(this.cleanFiles.get(var1));
         if (DiskLruCache.access$getCivilizedFileSystem$p(this.this$0)) {
            return var2;
         } else {
            this.lockingSourceCount++;
            return new ForwardingSource(this, var2, var2) {
               final Source $fileSource;
               private boolean closed;
               final DiskLruCache.Entry this$0;

               {
                  super(var3);
                  this.this$0 = var1;
                  this.$fileSource = var2;
               }

               @Override
               public void close() {
                  label25: {
                     super.close();
                     if (!this.closed) {
                        this.closed = true;
                        var var1: DiskLruCache = this.this$0.this$0;
                        synchronized (this.this$0.this$0){} // $VF: monitorenter 

                        try {
                           this.this$0.setLockingSourceCount$okhttp(this.this$0.getLockingSourceCount$okhttp() - 1);
                           if (this.this$0.getLockingSourceCount$okhttp() == 0 && this.this$0.getZombie$okhttp()) {
                              this.this$0.this$0.removeEntry$okhttp(this.this$0);
                           }
                        } catch (java.lang.Throwable var3) {
                           // $VF: monitorexit
                        }

                        // $VF: monitorexit
                     }
                  }
               }
            };
         }
      }

      @Throws(java/io/IOException::class)
      internal fun setLengths(strings: List<String>) {
         if (var1.size() == this.this$0.getValueCount$okhttp()) {
            var var2: Int = 0;

            label27: {
               var var3: Int;
               try {
                  var3 = var1.size();
               } catch (NumberFormatException var6) {
                  break label27;
               }

               while (true) {
                  if (var2 >= var3) {
                     return;
                  }

                  try {
                     this.lengths[var2] = java.lang.Long.parseLong(var1.get(var2) as java.lang.String);
                  } catch (NumberFormatException var5) {
                     break;
                  }

                  var2++;
               }
            }

            this.invalidLengths(var1);
            throw new KotlinNothingValueException();
         } else {
            this.invalidLengths(var1);
            throw new KotlinNothingValueException();
         }
      }

      internal fun snapshot(): okhttp3.internal.cache.DiskLruCache.Snapshot? {
         var var5: DiskLruCache = this.this$0;
         if (Util.assertionsEnabled && !Thread.holdsLock(this.this$0)) {
            var var11: StringBuilder = new StringBuilder();
            var11.append("Thread ");
            var var12: Thread = Thread.currentThread();
            var11.append(var12.getName());
            var11.append(" MUST hold lock on ");
            var11.append(var5);
            throw (new AssertionError(var11.toString())) as java.lang.Throwable;
         } else if (!this.readable) {
            return null;
         } else if (DiskLruCache.access$getCivilizedFileSystem$p(this.this$0) || this.currentEditor == null && !this.zombie) {
            var var3: java.util.List = new ArrayList();
            var var4: LongArray = this.lengths.clone() as long[];
            var var1: Int = 0;

            label56: {
               var var2: Int;
               try {
                  var2 = this.this$0.getValueCount$okhttp();
               } catch (FileNotFoundException var9) {
                  break label56;
               }

               while (true) {
                  if (var1 >= var2) {
                     try {
                        return this.this$0.new Snapshot(this.this$0, (long)this.key, this.sequenceNumber, (long[])var3, var4);
                     } catch (FileNotFoundException var7) {
                        break;
                     }
                  }

                  try {
                     var3.add(this.newSource(var1));
                  } catch (FileNotFoundException var8) {
                     break;
                  }

                  var1++;
               }
            }

            var var10: java.util.Iterator = var3.iterator();

            while (var10.hasNext()) {
               Util.closeQuietly(var10.next() as Source);
            }

            try {
               this.this$0.removeEntry$okhttp(this);
            } catch (IOException var6) {
            }

            return null;
         } else {
            return null;
         }
      }

      @Throws(java/io/IOException::class)
      internal fun writeLengths(writer: BufferedSink) {
         var var6: LongArray = this.lengths;
         var var3: Int = this.lengths.length;

         for (int var2 = 0; var2 < var3; var2++) {
            var1.writeByte(32).writeDecimalLong(var6[var2]);
         }
      }
   }

   inner class Snapshot internal constructor(key: String, sequenceNumber: Long, sources: List<Source>, lengths: LongArray) : Closeable {
      DiskLruCache this$0;

      private final val key: String
      private final val lengths: LongArray
      private final val sequenceNumber: Long
      private final val sources: List<Source>

      init {
         this.this$0 = var1;
         this.key = var2;
         this.sequenceNumber = var3;
         this.sources = var5;
         this.lengths = var6;
      }

      public override fun close() {
         var var1: java.util.Iterator = this.sources.iterator();

         while (var1.hasNext()) {
            Util.closeQuietly(var1.next() as Source);
         }
      }

      @Throws(java/io/IOException::class)
      public fun edit(): okhttp3.internal.cache.DiskLruCache.Editor? {
         return this.this$0.edit(this.key, this.sequenceNumber);
      }

      public fun getLength(index: Int): Long {
         return this.lengths[var1];
      }

      public fun getSource(index: Int): Source {
         return this.sources.get(var1);
      }

      public fun key(): String {
         return this.key;
      }
   }
}
