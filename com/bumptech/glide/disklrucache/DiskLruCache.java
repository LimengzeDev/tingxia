package com.bumptech.glide.disklrucache;

import android.os.StrictMode;
import android.os.Build.VERSION;
import android.os.StrictMode.ThreadPolicy;
import android.os.StrictMode.ThreadPolicy.Builder;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintStream;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public final class DiskLruCache implements Closeable {
   static final long ANY_SEQUENCE_NUMBER = -1L;
   private static final String CLEAN = "CLEAN";
   private static final String DIRTY = "DIRTY";
   static final String JOURNAL_FILE = "journal";
   static final String JOURNAL_FILE_BACKUP = "journal.bkp";
   static final String JOURNAL_FILE_TEMP = "journal.tmp";
   static final String MAGIC = "libcore.io.DiskLruCache";
   private static final String READ = "READ";
   private static final String REMOVE = "REMOVE";
   static final String VERSION_1 = "1";
   private final int appVersion;
   private final Callable<Void> cleanupCallable;
   private final File directory;
   final ThreadPoolExecutor executorService;
   private final File journalFile;
   private final File journalFileBackup;
   private final File journalFileTmp;
   private Writer journalWriter;
   private final LinkedHashMap<String, DiskLruCache.Entry> lruEntries;
   private long maxSize;
   private long nextSequenceNumber;
   private int redundantOpCount;
   private long size = 0L;
   private final int valueCount;

   private DiskLruCache(File var1, int var2, int var3, long var4) {
      this.lruEntries = new LinkedHashMap<>(0, 0.75F, true);
      this.nextSequenceNumber = 0L;
      this.executorService = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue<>(), new DiskLruCache.DiskLruCacheThreadFactory());
      this.cleanupCallable = new Callable<Void>(this) {
         final DiskLruCache this$0;

         {
            this.this$0 = var1;
         }

         // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
         // $VF: Could not inline inconsistent finally blocks
         // $VF: Could not create synchronized statement, marking monitor enters and exits
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         public Void call() throws Exception {
            DiskLruCache var1 = this.this$0;
            synchronized (var1){} // $VF: monitorenter 

            Throwable var10000;
            label145: {
               try {
                  if (this.this$0.journalWriter == null) {
                     // $VF: monitorexit
                     return null;
                  }
               } catch (Throwable var22) {
                  var10000 = var22;
                  boolean var10001 = false;
                  break label145;
               }

               try {
                  this.this$0.trimToSize();
                  if (this.this$0.journalRebuildRequired()) {
                     this.this$0.rebuildJournal();
                     this.this$0.redundantOpCount = 0;
                  }
               } catch (Throwable var21) {
                  var10000 = var21;
                  boolean var23 = false;
                  break label145;
               }

               label135:
               try {
                  // $VF: monitorexit
                  return null;
               } catch (Throwable var20) {
                  var10000 = var20;
                  boolean var24 = false;
                  break label135;
               }
            }

            while (true) {
               Throwable var2 = var10000;

               try {
                  // $VF: monitorexit
                  throw var2;
               } catch (Throwable var19) {
                  var10000 = var19;
                  boolean var25 = false;
                  continue;
               }
            }
         }
      };
      this.directory = var1;
      this.appVersion = var2;
      this.journalFile = new File(var1, "journal");
      this.journalFileTmp = new File(var1, "journal.tmp");
      this.journalFileBackup = new File(var1, "journal.bkp");
      this.valueCount = var3;
      this.maxSize = var4;
   }

   private void checkNotClosed() {
      if (this.journalWriter == null) {
         throw new IllegalStateException("cache is closed");
      }
   }

   private static void closeWriter(Writer var0) throws IOException {
      if (VERSION.SDK_INT < 26) {
         var0.close();
      } else {
         ThreadPolicy var1 = StrictMode.getThreadPolicy();
         StrictMode.setThreadPolicy(new Builder(var1).permitUnbufferedIo().build());

         try {
            var0.close();
         } finally {
            StrictMode.setThreadPolicy(var1);
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void completeEdit(DiskLruCache.Editor var1, boolean var2) throws IOException {
      synchronized (this){} // $VF: monitorenter 

      label1256: {
         Throwable var10000;
         label1255: {
            label1260: {
               DiskLruCache.Entry var10;
               try {
                  var10 = var1.entry;
                  if (var10.currentEditor != var1) {
                     break label1260;
                  }
               } catch (Throwable var193) {
                  var10000 = var193;
                  boolean var10001 = false;
                  break label1255;
               }

               int var3;
               label1267: {
                  int var4;
                  byte var5 = 0;
                  var4 = var5;
                  label1236:
                  if (var2) {
                     var4 = var5;

                     try {
                        if (var10.readable) {
                           break label1236;
                        }
                     } catch (Throwable var191) {
                        var10000 = var191;
                        boolean var200 = false;
                        break label1255;
                     }

                     var3 = 0;

                     while (true) {
                        var4 = var5;

                        try {
                           if (var3 >= this.valueCount) {
                              break;
                           }

                           if (!var1.written[var3]) {
                              break label1267;
                           }

                           if (!var10.getDirtyFile(var3).exists()) {
                              var1.abort();
                              break label1256;
                           }
                        } catch (Throwable var192) {
                           var10000 = var192;
                           boolean var201 = false;
                           break label1255;
                        }

                        var3++;
                     }
                  }

                  while (true) {
                     File var11;
                     try {
                        if (var4 >= this.valueCount) {
                           break;
                        }

                        var11 = var10.getDirtyFile(var4);
                     } catch (Throwable var190) {
                        var10000 = var190;
                        boolean var203 = false;
                        break label1255;
                     }

                     if (var2) {
                        try {
                           if (var11.exists()) {
                              File var195 = var10.getCleanFile(var4);
                              var11.renameTo(var195);
                              long var8 = var10.lengths[var4];
                              long var6 = var195.length();
                              var10.lengths[var4] = var6;
                              this.size = this.size - var8 + var6;
                           }
                        } catch (Throwable var188) {
                           var10000 = var188;
                           boolean var204 = false;
                           break label1255;
                        }
                     } else {
                        try {
                           deleteIfExists(var11);
                        } catch (Throwable var189) {
                           var10000 = var189;
                           boolean var205 = false;
                           break label1255;
                        }
                     }

                     var4++;
                  }

                  label1208: {
                     label1207: {
                        try {
                           this.redundantOpCount++;
                           var10.currentEditor = null;
                           if (!(var10.readable | var2)) {
                              break label1207;
                           }

                           var10.readable = true;
                           this.journalWriter.append("CLEAN");
                           this.journalWriter.append(' ');
                           this.journalWriter.append(var10.key);
                           this.journalWriter.append(var10.getLengths());
                           this.journalWriter.append('\n');
                        } catch (Throwable var186) {
                           var10000 = var186;
                           boolean var206 = false;
                           break label1255;
                        }

                        if (var2) {
                           try {
                              long var198 = (long)(this.nextSequenceNumber++);
                              var10.sequenceNumber = var198;
                           } catch (Throwable var185) {
                              var10000 = var185;
                              boolean var207 = false;
                              break label1255;
                           }
                        }
                        break label1208;
                     }

                     try {
                        this.lruEntries.remove(var10.key);
                        this.journalWriter.append("REMOVE");
                        this.journalWriter.append(' ');
                        this.journalWriter.append(var10.key);
                        this.journalWriter.append('\n');
                     } catch (Throwable var184) {
                        var10000 = var184;
                        boolean var208 = false;
                        break label1255;
                     }
                  }

                  label1195: {
                     try {
                        flushWriter(this.journalWriter);
                        if (this.size <= this.maxSize && !this.journalRebuildRequired()) {
                           break label1195;
                        }
                     } catch (Throwable var183) {
                        var10000 = var183;
                        boolean var209 = false;
                        break label1255;
                     }

                     try {
                        this.executorService.submit(this.cleanupCallable);
                     } catch (Throwable var182) {
                        var10000 = var182;
                        boolean var210 = false;
                        break label1255;
                     }
                  }

                  // $VF: monitorexit
                  return;
               }

               try {
                  var1.abort();
                  StringBuilder var199 = new StringBuilder();
                  var199.append("Newly created entry didn't create value for index ");
                  var199.append(var3);
                  IllegalStateException var194 = new IllegalStateException(var199.toString());
                  throw var194;
               } catch (Throwable var181) {
                  var10000 = var181;
                  boolean var202 = false;
                  break label1255;
               }
            }

            label1211:
            try {
               IllegalStateException var197 = new IllegalStateException();
               throw var197;
            } catch (Throwable var187) {
               var10000 = var187;
               boolean var211 = false;
               break label1211;
            }
         }

         Throwable var196 = var10000;
         // $VF: monitorexit
         throw var196;
      }

      // $VF: monitorexit
   }

   private static void deleteIfExists(File var0) throws IOException {
      if (var0.exists() && !var0.delete()) {
         throw new IOException();
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private DiskLruCache.Editor edit(String var1, long var2) throws IOException {
      synchronized (this){} // $VF: monitorenter 

      label214: {
         Throwable var10000;
         label218: {
            DiskLruCache.Entry var6;
            try {
               this.checkNotClosed();
               var6 = this.lruEntries.get(var1);
            } catch (Throwable var37) {
               var10000 = var37;
               boolean var10001 = false;
               break label218;
            }

            if (var2 != -1L) {
               if (var6 == null) {
                  break label214;
               }

               long var4;
               try {
                  var4 = var6.sequenceNumber;
               } catch (Throwable var36) {
                  var10000 = var36;
                  boolean var40 = false;
                  break label218;
               }

               if (var4 != var2) {
                  break label214;
               }
            }

            if (var6 == null) {
               try {
                  var6 = new DiskLruCache.Entry(this, var1);
                  this.lruEntries.put(var1, var6);
               } catch (Throwable var35) {
                  var10000 = var35;
                  boolean var41 = false;
                  break label218;
               }
            } else {
               DiskLruCache.Editor var7;
               try {
                  var7 = var6.currentEditor;
               } catch (Throwable var34) {
                  var10000 = var34;
                  boolean var42 = false;
                  break label218;
               }

               if (var7 != null) {
                  // $VF: monitorexit
                  return null;
               }
            }

            DiskLruCache.Editor var39;
            try {
               var39 = new DiskLruCache.Editor(this, var6);
               var6.currentEditor = var39;
               this.journalWriter.append("DIRTY");
               this.journalWriter.append(' ');
               this.journalWriter.append(var1);
               this.journalWriter.append('\n');
               flushWriter(this.journalWriter);
            } catch (Throwable var33) {
               var10000 = var33;
               boolean var43 = false;
               break label218;
            }

            // $VF: monitorexit
            return var39;
         }

         Throwable var38 = var10000;
         // $VF: monitorexit
         throw var38;
      }

      // $VF: monitorexit
      return null;
   }

   private static void flushWriter(Writer var0) throws IOException {
      if (VERSION.SDK_INT < 26) {
         var0.flush();
      } else {
         ThreadPolicy var1 = StrictMode.getThreadPolicy();
         StrictMode.setThreadPolicy(new Builder(var1).permitUnbufferedIo().build());

         try {
            var0.flush();
         } finally {
            StrictMode.setThreadPolicy(var1);
         }
      }
   }

   private static String inputStreamToString(InputStream var0) throws IOException {
      return Util.readFully(new InputStreamReader(var0, Util.UTF_8));
   }

   private boolean journalRebuildRequired() {
      int var1 = this.redundantOpCount;
      boolean var2;
      if (var1 >= 2000 && var1 >= this.lruEntries.size()) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public static DiskLruCache open(File var0, int var1, int var2, long var3) throws IOException {
      if (var3 <= 0L) {
         throw new IllegalArgumentException("maxSize <= 0");
      } else if (var2 > 0) {
         File var5 = new File(var0, "journal.bkp");
         if (var5.exists()) {
            File var6 = new File(var0, "journal");
            if (var6.exists()) {
               var5.delete();
            } else {
               renameTo(var5, var6, false);
            }
         }

         DiskLruCache var12 = new DiskLruCache(var0, var1, var2, var3);
         if (var12.journalFile.exists()) {
            try {
               var12.readJournal();
               var12.processJournal();
               return var12;
            } catch (IOException var9) {
               PrintStream var8 = System.out;
               StringBuilder var11 = new StringBuilder();
               var11.append("DiskLruCache ");
               var11.append(var0);
               var11.append(" is corrupt: ");
               var11.append(var9.getMessage());
               var11.append(", removing");
               var8.println(var11.toString());
               var12.delete();
            }
         }

         var0.mkdirs();
         DiskLruCache var10 = new DiskLruCache(var0, var1, var2, var3);
         var10.rebuildJournal();
         return var10;
      } else {
         throw new IllegalArgumentException("valueCount <= 0");
      }
   }

   private void processJournal() throws IOException {
      deleteIfExists(this.journalFileTmp);
      Iterator var3 = this.lruEntries.values().iterator();

      while (var3.hasNext()) {
         DiskLruCache.Entry var4 = (DiskLruCache.Entry)var3.next();
         DiskLruCache.Editor var5 = var4.currentEditor;
         int var1 = 0;
         byte var2 = 0;
         if (var5 == null) {
            for (int var6 = var2; var6 < this.valueCount; var6++) {
               this.size = this.size + var4.lengths[var6];
            }
         } else {
            var4.currentEditor = null;

            while (var1 < this.valueCount) {
               deleteIfExists(var4.getCleanFile(var1));
               deleteIfExists(var4.getDirtyFile(var1));
               var1++;
            }

            var3.remove();
         }
      }
   }

   private void readJournal() throws IOException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: new com/bumptech/glide/disklrucache/StrictLineReader
      // 003: dup
      // 004: new java/io/FileInputStream
      // 007: dup
      // 008: aload 0
      // 009: getfield com/bumptech/glide/disklrucache/DiskLruCache.journalFile Ljava/io/File;
      // 00c: invokespecial java/io/FileInputStream.<init> (Ljava/io/File;)V
      // 00f: getstatic com/bumptech/glide/disklrucache/Util.US_ASCII Ljava/nio/charset/Charset;
      // 012: invokespecial com/bumptech/glide/disklrucache/StrictLineReader.<init> (Ljava/io/InputStream;Ljava/nio/charset/Charset;)V
      // 015: astore 3
      // 016: aload 3
      // 017: invokevirtual com/bumptech/glide/disklrucache/StrictLineReader.readLine ()Ljava/lang/String;
      // 01a: astore 6
      // 01c: aload 3
      // 01d: invokevirtual com/bumptech/glide/disklrucache/StrictLineReader.readLine ()Ljava/lang/String;
      // 020: astore 4
      // 022: aload 3
      // 023: invokevirtual com/bumptech/glide/disklrucache/StrictLineReader.readLine ()Ljava/lang/String;
      // 026: astore 8
      // 028: aload 3
      // 029: invokevirtual com/bumptech/glide/disklrucache/StrictLineReader.readLine ()Ljava/lang/String;
      // 02c: astore 7
      // 02e: aload 3
      // 02f: invokevirtual com/bumptech/glide/disklrucache/StrictLineReader.readLine ()Ljava/lang/String;
      // 032: astore 5
      // 034: ldc "libcore.io.DiskLruCache"
      // 036: aload 6
      // 038: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 03b: ifeq 0d5
      // 03e: ldc "1"
      // 040: aload 4
      // 042: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 045: ifeq 0d5
      // 048: aload 0
      // 049: getfield com/bumptech/glide/disklrucache/DiskLruCache.appVersion I
      // 04c: invokestatic java/lang/Integer.toString (I)Ljava/lang/String;
      // 04f: aload 8
      // 051: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 054: ifeq 0d5
      // 057: aload 0
      // 058: getfield com/bumptech/glide/disklrucache/DiskLruCache.valueCount I
      // 05b: invokestatic java/lang/Integer.toString (I)Ljava/lang/String;
      // 05e: aload 7
      // 060: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 063: ifeq 0d5
      // 066: ldc_w ""
      // 069: aload 5
      // 06b: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 06e: istore 2
      // 06f: iload 2
      // 070: ifeq 0d5
      // 073: bipush 0
      // 074: istore 1
      // 075: aload 0
      // 076: aload 3
      // 077: invokevirtual com/bumptech/glide/disklrucache/StrictLineReader.readLine ()Ljava/lang/String;
      // 07a: invokespecial com/bumptech/glide/disklrucache/DiskLruCache.readJournalLine (Ljava/lang/String;)V
      // 07d: iinc 1 1
      // 080: goto 075
      // 083: astore 4
      // 085: aload 0
      // 086: iload 1
      // 087: aload 0
      // 088: getfield com/bumptech/glide/disklrucache/DiskLruCache.lruEntries Ljava/util/LinkedHashMap;
      // 08b: invokevirtual java/util/LinkedHashMap.size ()I
      // 08e: isub
      // 08f: putfield com/bumptech/glide/disklrucache/DiskLruCache.redundantOpCount I
      // 092: aload 3
      // 093: invokevirtual com/bumptech/glide/disklrucache/StrictLineReader.hasUnterminatedLine ()Z
      // 096: ifeq 0a0
      // 099: aload 0
      // 09a: invokespecial com/bumptech/glide/disklrucache/DiskLruCache.rebuildJournal ()V
      // 09d: goto 0d0
      // 0a0: new java/io/BufferedWriter
      // 0a3: astore 6
      // 0a5: new java/io/OutputStreamWriter
      // 0a8: astore 5
      // 0aa: new java/io/FileOutputStream
      // 0ad: astore 4
      // 0af: aload 4
      // 0b1: aload 0
      // 0b2: getfield com/bumptech/glide/disklrucache/DiskLruCache.journalFile Ljava/io/File;
      // 0b5: bipush 1
      // 0b6: invokespecial java/io/FileOutputStream.<init> (Ljava/io/File;Z)V
      // 0b9: aload 5
      // 0bb: aload 4
      // 0bd: getstatic com/bumptech/glide/disklrucache/Util.US_ASCII Ljava/nio/charset/Charset;
      // 0c0: invokespecial java/io/OutputStreamWriter.<init> (Ljava/io/OutputStream;Ljava/nio/charset/Charset;)V
      // 0c3: aload 6
      // 0c5: aload 5
      // 0c7: invokespecial java/io/BufferedWriter.<init> (Ljava/io/Writer;)V
      // 0ca: aload 0
      // 0cb: aload 6
      // 0cd: putfield com/bumptech/glide/disklrucache/DiskLruCache.journalWriter Ljava/io/Writer;
      // 0d0: aload 3
      // 0d1: invokestatic com/bumptech/glide/disklrucache/Util.closeQuietly (Ljava/io/Closeable;)V
      // 0d4: return
      // 0d5: new java/io/IOException
      // 0d8: astore 8
      // 0da: new java/lang/StringBuilder
      // 0dd: astore 9
      // 0df: aload 9
      // 0e1: invokespecial java/lang/StringBuilder.<init> ()V
      // 0e4: aload 9
      // 0e6: ldc_w "unexpected journal header: ["
      // 0e9: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0ec: pop
      // 0ed: aload 9
      // 0ef: aload 6
      // 0f1: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0f4: pop
      // 0f5: aload 9
      // 0f7: ldc_w ", "
      // 0fa: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0fd: pop
      // 0fe: aload 9
      // 100: aload 4
      // 102: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 105: pop
      // 106: aload 9
      // 108: ldc_w ", "
      // 10b: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 10e: pop
      // 10f: aload 9
      // 111: aload 7
      // 113: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 116: pop
      // 117: aload 9
      // 119: ldc_w ", "
      // 11c: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 11f: pop
      // 120: aload 9
      // 122: aload 5
      // 124: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 127: pop
      // 128: aload 9
      // 12a: ldc_w "]"
      // 12d: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 130: pop
      // 131: aload 8
      // 133: aload 9
      // 135: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 138: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 13b: aload 8
      // 13d: athrow
      // 13e: astore 4
      // 140: aload 3
      // 141: invokestatic com/bumptech/glide/disklrucache/Util.closeQuietly (Ljava/io/Closeable;)V
      // 144: aload 4
      // 146: athrow
   }

   private void readJournalLine(String var1) throws IOException {
      int var2 = var1.indexOf(32);
      if (var2 != -1) {
         int var3 = var2 + 1;
         int var4 = var1.indexOf(32, var3);
         String var9;
         if (var4 == -1) {
            String var6 = var1.substring(var3);
            var9 = var6;
            if (var2 == 6) {
               var9 = var6;
               if (var1.startsWith("REMOVE")) {
                  this.lruEntries.remove(var6);
                  return;
               }
            }
         } else {
            var9 = var1.substring(var3, var4);
         }

         DiskLruCache.Entry var7 = this.lruEntries.get(var9);
         DiskLruCache.Entry var11 = var7;
         if (var7 == null) {
            var11 = new DiskLruCache.Entry(this, var9);
            this.lruEntries.put(var9, var11);
         }

         if (var4 != -1 && var2 == 5 && var1.startsWith("CLEAN")) {
            String[] var8 = var1.substring(var4 + 1).split(" ");
            var11.readable = true;
            var11.currentEditor = null;
            var11.setLengths(var8);
         } else if (var4 == -1 && var2 == 5 && var1.startsWith("DIRTY")) {
            var11.currentEditor = new DiskLruCache.Editor(this, var11);
         } else if (var4 != -1 || var2 != 4 || !var1.startsWith("READ")) {
            StringBuilder var10 = new StringBuilder();
            var10.append("unexpected journal line: ");
            var10.append(var1);
            throw new IOException(var10.toString());
         }
      } else {
         StringBuilder var5 = new StringBuilder();
         var5.append("unexpected journal line: ");
         var5.append(var1);
         throw new IOException(var5.toString());
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void rebuildJournal() throws IOException {
      synchronized (this){} // $VF: monitorenter 

      label571: {
         Throwable var10000;
         label575: {
            Writer var1;
            try {
               var1 = this.journalWriter;
            } catch (Throwable var94) {
               var10000 = var94;
               boolean var10001 = false;
               break label575;
            }

            if (var1 != null) {
               try {
                  closeWriter(var1);
               } catch (Throwable var93) {
                  var10000 = var93;
                  boolean var105 = false;
                  break label575;
               }
            }

            try {
               FileOutputStream var3 = new FileOutputStream(this.journalFileTmp);
               OutputStreamWriter var2 = new OutputStreamWriter(var3, Util.US_ASCII);
               var1 = new BufferedWriter(var2);
            } catch (Throwable var92) {
               var10000 = var92;
               boolean var106 = false;
               break label575;
            }

            label576: {
               label558: {
                  Iterator var98;
                  try {
                     var1.write("libcore.io.DiskLruCache");
                     var1.write("\n");
                     var1.write("1");
                     var1.write("\n");
                     var1.write(Integer.toString(this.appVersion));
                     var1.write("\n");
                     var1.write(Integer.toString(this.valueCount));
                     var1.write("\n");
                     var1.write("\n");
                     var98 = this.lruEntries.values().iterator();
                  } catch (Throwable var91) {
                     var10000 = var91;
                     boolean var107 = false;
                     break label558;
                  }

                  while (true) {
                     DiskLruCache.Entry var101;
                     try {
                        if (!var98.hasNext()) {
                           break label576;
                        }

                        var101 = (DiskLruCache.Entry)var98.next();
                        if (var101.currentEditor != null) {
                           StringBuilder var103 = new StringBuilder();
                           var103.append("DIRTY ");
                           var103.append(var101.key);
                           var103.append('\n');
                           var1.write(var103.toString());
                           continue;
                        }
                     } catch (Throwable var90) {
                        var10000 = var90;
                        boolean var108 = false;
                        break;
                     }

                     try {
                        StringBuilder var4 = new StringBuilder();
                        var4.append("CLEAN ");
                        var4.append(var101.key);
                        var4.append(var101.getLengths());
                        var4.append('\n');
                        var1.write(var4.toString());
                     } catch (Throwable var89) {
                        var10000 = var89;
                        boolean var109 = false;
                        break;
                     }
                  }
               }

               Throwable var99 = var10000;

               try {
                  closeWriter(var1);
                  throw var99;
               } catch (Throwable var86) {
                  var10000 = var86;
                  boolean var110 = false;
                  break label575;
               }
            }

            try {
               closeWriter(var1);
               if (this.journalFile.exists()) {
                  renameTo(this.journalFile, this.journalFileBackup, true);
               }
            } catch (Throwable var88) {
               var10000 = var88;
               boolean var111 = false;
               break label575;
            }

            label536:
            try {
               renameTo(this.journalFileTmp, this.journalFile, false);
               this.journalFileBackup.delete();
               FileOutputStream var102 = new FileOutputStream(this.journalFile, true);
               OutputStreamWriter var97 = new OutputStreamWriter(var102, Util.US_ASCII);
               BufferedWriter var100 = new BufferedWriter(var97);
               this.journalWriter = var100;
               break label571;
            } catch (Throwable var87) {
               var10000 = var87;
               boolean var112 = false;
               break label536;
            }
         }

         Throwable var96 = var10000;
         // $VF: monitorexit
         throw var96;
      }

      // $VF: monitorexit
   }

   private static void renameTo(File var0, File var1, boolean var2) throws IOException {
      if (var2) {
         deleteIfExists(var1);
      }

      if (!var0.renameTo(var1)) {
         throw new IOException();
      }
   }

   private void trimToSize() throws IOException {
      while (this.size > this.maxSize) {
         this.remove(this.lruEntries.entrySet().iterator().next().getKey());
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void close() throws IOException {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label175: {
         Writer var1;
         try {
            var1 = this.journalWriter;
         } catch (Throwable var22) {
            var10000 = var22;
            boolean var10001 = false;
            break label175;
         }

         if (var1 == null) {
            // $VF: monitorexit
            return;
         }

         Iterator var2;
         try {
            ArrayList var23 = new ArrayList<>(this.lruEntries.values());
            var2 = var23.iterator();
         } catch (Throwable var20) {
            var10000 = var20;
            boolean var26 = false;
            break label175;
         }

         while (true) {
            try {
               if (!var2.hasNext()) {
                  break;
               }

               DiskLruCache.Entry var24 = (DiskLruCache.Entry)var2.next();
               if (var24.currentEditor != null) {
                  var24.currentEditor.abort();
               }
            } catch (Throwable var21) {
               var10000 = var21;
               boolean var27 = false;
               break label175;
            }
         }

         try {
            this.trimToSize();
            closeWriter(this.journalWriter);
            this.journalWriter = null;
         } catch (Throwable var19) {
            var10000 = var19;
            boolean var28 = false;
            break label175;
         }

         // $VF: monitorexit
         return;
      }

      Throwable var25 = var10000;
      // $VF: monitorexit
      throw var25;
   }

   public void delete() throws IOException {
      this.close();
      Util.deleteContents(this.directory);
   }

   public DiskLruCache.Editor edit(String var1) throws IOException {
      return this.edit(var1, -1L);
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void flush() throws IOException {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.checkNotClosed();
         this.trimToSize();
         flushWriter(this.journalWriter);
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public DiskLruCache.Value get(String var1) throws IOException {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label325: {
         DiskLruCache.Entry var5;
         try {
            this.checkNotClosed();
            var5 = this.lruEntries.get(var1);
         } catch (Throwable var48) {
            var10000 = var48;
            boolean var10001 = false;
            break label325;
         }

         if (var5 == null) {
            // $VF: monitorexit
            return null;
         }

         boolean var4;
         try {
            var4 = var5.readable;
         } catch (Throwable var47) {
            var10000 = var47;
            boolean var52 = false;
            break label325;
         }

         if (!var4) {
            // $VF: monitorexit
            return null;
         }

         int var3;
         File[] var6;
         try {
            var6 = var5.cleanFiles;
            var3 = var6.length;
         } catch (Throwable var46) {
            var10000 = var46;
            boolean var53 = false;
            break label325;
         }

         for (int var2 = 0; var2 < var3; var2++) {
            try {
               var4 = var6[var2].exists();
            } catch (Throwable var45) {
               var10000 = var45;
               boolean var54 = false;
               break label325;
            }

            if (!var4) {
               // $VF: monitorexit
               return null;
            }
         }

         try {
            this.redundantOpCount++;
            this.journalWriter.append("READ");
            this.journalWriter.append(' ');
            this.journalWriter.append(var1);
            this.journalWriter.append('\n');
            if (this.journalRebuildRequired()) {
               this.executorService.submit(this.cleanupCallable);
            }
         } catch (Throwable var44) {
            var10000 = var44;
            boolean var55 = false;
            break label325;
         }

         try {
            var50 = new DiskLruCache.Value(this, var1, var5.sequenceNumber, var5.cleanFiles, var5.lengths);
         } catch (Throwable var43) {
            var10000 = var43;
            boolean var56 = false;
            break label325;
         }

         // $VF: monitorexit
         return var50;
      }

      Throwable var49 = var10000;
      // $VF: monitorexit
      throw var49;
   }

   public File getDirectory() {
      return this.directory;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public long getMaxSize() {
      synchronized (this){} // $VF: monitorenter 

      long var1;
      try {
         var1 = this.maxSize;
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean isClosed() {
      synchronized (this){} // $VF: monitorenter 
      boolean var4 = false /* VF: Semaphore variable */;

      Writer var2;
      try {
         var4 = true;
         var2 = this.journalWriter;
         var4 = false;
      } finally {
         if (var4) {
            // $VF: monitorexit
         }
      }

      boolean var1;
      if (var2 == null) {
         var1 = true;
      } else {
         var1 = false;
      }

      // $VF: monitorexit
      return var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean remove(String var1) throws IOException {
      synchronized (this){} // $VF: monitorenter 

      label352: {
         Throwable var10000;
         label356: {
            DiskLruCache.Entry var4;
            try {
               this.checkNotClosed();
               var4 = this.lruEntries.get(var1);
            } catch (Throwable var46) {
               var10000 = var46;
               boolean var10001 = false;
               break label356;
            }

            int var2 = 0;
            if (var4 == null) {
               break label352;
            }

            try {
               if (var4.currentEditor != null) {
                  break label352;
               }
            } catch (Throwable var43) {
               var10000 = var43;
               boolean var50 = false;
               break label356;
            }

            File var3;
            label357: {
               while (true) {
                  try {
                     if (var2 >= this.valueCount) {
                        break;
                     }

                     var3 = var4.getCleanFile(var2);
                     if (var3.exists() && !var3.delete()) {
                        break label357;
                     }
                  } catch (Throwable var45) {
                     var10000 = var45;
                     boolean var51 = false;
                     break label356;
                  }

                  try {
                     this.size = this.size - var4.lengths[var2];
                     var4.lengths[var2] = 0L;
                  } catch (Throwable var44) {
                     var10000 = var44;
                     boolean var52 = false;
                     break label356;
                  }

                  var2++;
               }

               try {
                  this.redundantOpCount++;
                  this.journalWriter.append("REMOVE");
                  this.journalWriter.append(' ');
                  this.journalWriter.append(var1);
                  this.journalWriter.append('\n');
                  this.lruEntries.remove(var1);
                  if (this.journalRebuildRequired()) {
                     this.executorService.submit(this.cleanupCallable);
                  }
               } catch (Throwable var42) {
                  var10000 = var42;
                  boolean var54 = false;
                  break label356;
               }

               // $VF: monitorexit
               return true;
            }

            label321:
            try {
               StringBuilder var49 = new StringBuilder();
               var49.append("failed to delete ");
               var49.append(var3);
               IOException var47 = new IOException(var49.toString());
               throw var47;
            } catch (Throwable var41) {
               var10000 = var41;
               boolean var53 = false;
               break label321;
            }
         }

         Throwable var48 = var10000;
         // $VF: monitorexit
         throw var48;
      }

      // $VF: monitorexit
      return false;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void setMaxSize(long var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.maxSize = var1;
         this.executorService.submit(this.cleanupCallable);
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public long size() {
      synchronized (this){} // $VF: monitorenter 

      long var1;
      try {
         var1 = this.size;
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   private static final class DiskLruCacheThreadFactory implements ThreadFactory {
      private DiskLruCacheThreadFactory() {
      }

      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      public Thread newThread(Runnable var1) {
         synchronized (this){} // $VF: monitorenter 

         Thread var2;
         try {
            var2 = new Thread(var1, "glide-disk-lru-cache-thread");
            var2.setPriority(1);
         } finally {
            // $VF: monitorexit
         }

         return var2;
      }
   }

   public final class Editor {
      private boolean committed;
      private final DiskLruCache.Entry entry;
      final DiskLruCache this$0;
      private final boolean[] written;

      private Editor(DiskLruCache var1, DiskLruCache.Entry var2) {
         this.this$0 = var1;
         this.entry = var2;
         boolean[] var3;
         if (var2.readable) {
            var3 = null;
         } else {
            var3 = new boolean[var1.valueCount];
         }

         this.written = var3;
      }

      private InputStream newInputStream(int param1) throws IOException {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         // java.lang.RuntimeException: parsing failure!
         //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/bumptech/glide/disklrucache/DiskLruCache$Editor.this$0 Lcom/bumptech/glide/disklrucache/DiskLruCache;
         // 04: astore 2
         // 05: aload 2
         // 06: monitorenter
         // 07: aload 0
         // 08: getfield com/bumptech/glide/disklrucache/DiskLruCache$Editor.entry Lcom/bumptech/glide/disklrucache/DiskLruCache$Entry;
         // 0b: invokestatic com/bumptech/glide/disklrucache/DiskLruCache$Entry.access$800 (Lcom/bumptech/glide/disklrucache/DiskLruCache$Entry;)Lcom/bumptech/glide/disklrucache/DiskLruCache$Editor;
         // 0e: aload 0
         // 0f: if_acmpne 39
         // 12: aload 0
         // 13: getfield com/bumptech/glide/disklrucache/DiskLruCache$Editor.entry Lcom/bumptech/glide/disklrucache/DiskLruCache$Entry;
         // 16: invokestatic com/bumptech/glide/disklrucache/DiskLruCache$Entry.access$700 (Lcom/bumptech/glide/disklrucache/DiskLruCache$Entry;)Z
         // 19: ifne 20
         // 1c: aload 2
         // 1d: monitorexit
         // 1e: aconst_null
         // 1f: areturn
         // 20: new java/io/FileInputStream
         // 23: astore 3
         // 24: aload 3
         // 25: aload 0
         // 26: getfield com/bumptech/glide/disklrucache/DiskLruCache$Editor.entry Lcom/bumptech/glide/disklrucache/DiskLruCache$Entry;
         // 29: iload 1
         // 2a: invokevirtual com/bumptech/glide/disklrucache/DiskLruCache$Entry.getCleanFile (I)Ljava/io/File;
         // 2d: invokespecial java/io/FileInputStream.<init> (Ljava/io/File;)V
         // 30: aload 2
         // 31: monitorexit
         // 32: aload 3
         // 33: areturn
         // 34: astore 3
         // 35: aload 2
         // 36: monitorexit
         // 37: aconst_null
         // 38: areturn
         // 39: new java/lang/IllegalStateException
         // 3c: astore 3
         // 3d: aload 3
         // 3e: invokespecial java/lang/IllegalStateException.<init> ()V
         // 41: aload 3
         // 42: athrow
         // 43: astore 3
         // 44: aload 2
         // 45: monitorexit
         // 46: aload 3
         // 47: athrow
      }

      public void abort() throws IOException {
         this.this$0.completeEdit(this, false);
      }

      public void abortUnlessCommitted() {
         if (!this.committed) {
            try {
               this.abort();
            } catch (IOException var2) {
            }
         }
      }

      public void commit() throws IOException {
         this.this$0.completeEdit(this, true);
         this.committed = true;
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      public File getFile(int var1) throws IOException {
         DiskLruCache var2 = this.this$0;
         synchronized (var2){} // $VF: monitorenter 

         Throwable var10000;
         label160: {
            File var24;
            label159: {
               try {
                  if (this.entry.currentEditor == this) {
                     if (!this.entry.readable) {
                        this.written[var1] = true;
                     }

                     var24 = this.entry.getDirtyFile(var1);
                     this.this$0.directory.mkdirs();
                     // $VF: monitorexit
                     break label159;
                  }
               } catch (Throwable var23) {
                  var10000 = var23;
                  boolean var10001 = false;
                  break label160;
               }

               try {
                  IllegalStateException var3 = new IllegalStateException();
                  throw var3;
               } catch (Throwable var22) {
                  var10000 = var22;
                  boolean var26 = false;
                  break label160;
               }
            }

            label150:
            try {
               return var24;
            } catch (Throwable var21) {
               var10000 = var21;
               boolean var27 = false;
               break label150;
            }
         }

         while (true) {
            Throwable var25 = var10000;

            try {
               // $VF: monitorexit
               throw var25;
            } catch (Throwable var20) {
               var10000 = var20;
               boolean var28 = false;
               continue;
            }
         }
      }

      public String getString(int var1) throws IOException {
         InputStream var2 = this.newInputStream(var1);
         String var3;
         if (var2 != null) {
            var3 = DiskLruCache.inputStreamToString(var2);
         } else {
            var3 = null;
         }

         return var3;
      }

      // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      public void set(int var1, String var2) throws IOException {
         Object var3 = null;
         boolean var10 = false /* VF: Semaphore variable */;

         OutputStreamWriter var4;
         try {
            var10 = true;
            FileOutputStream var5 = new FileOutputStream(this.getFile(var1));
            var4 = new OutputStreamWriter(var5, Util.UTF_8);
            var10 = false;
         } finally {
            if (var10) {
               Util.closeQuietly((Closeable)var3);
            }
         }

         try {
            var4.write(var2);
         } finally {
            ;
         }

         Util.closeQuietly(var4);
      }
   }

   private final class Entry {
      File[] cleanFiles;
      private DiskLruCache.Editor currentEditor;
      File[] dirtyFiles;
      private final String key;
      private final long[] lengths;
      private boolean readable;
      private long sequenceNumber;
      final DiskLruCache this$0;

      private Entry(DiskLruCache var1, String var2) {
         this.this$0 = var1;
         this.key = var2;
         this.lengths = new long[var1.valueCount];
         this.cleanFiles = new File[var1.valueCount];
         this.dirtyFiles = new File[var1.valueCount];
         StringBuilder var5 = new StringBuilder(var2);
         var5.append('.');
         int var4 = var5.length();

         for (int var3 = 0; var3 < var1.valueCount; var3++) {
            var5.append(var3);
            this.cleanFiles[var3] = new File(var1.directory, var5.toString());
            var5.append(".tmp");
            this.dirtyFiles[var3] = new File(var1.directory, var5.toString());
            var5.setLength(var4);
         }
      }

      private IOException invalidLengths(String[] var1) throws IOException {
         StringBuilder var2 = new StringBuilder();
         var2.append("unexpected journal line: ");
         var2.append(Arrays.toString((Object[])var1));
         throw new IOException(var2.toString());
      }

      private void setLengths(String[] var1) throws IOException {
         if (var1.length != this.this$0.valueCount) {
            throw this.invalidLengths(var1);
         } else {
            int var2 = 0;

            while (true) {
               try {
                  if (var2 >= var1.length) {
                     return;
                  }

                  this.lengths[var2] = Long.parseLong(var1[var2]);
               } catch (NumberFormatException var4) {
                  throw this.invalidLengths(var1);
               }

               var2++;
            }
         }
      }

      public File getCleanFile(int var1) {
         return this.cleanFiles[var1];
      }

      public File getDirtyFile(int var1) {
         return this.dirtyFiles[var1];
      }

      public String getLengths() throws IOException {
         StringBuilder var6 = new StringBuilder();

         for (long var3 : this.lengths) {
            var6.append(' ');
            var6.append(var3);
         }

         return var6.toString();
      }
   }

   public final class Value {
      private final File[] files;
      private final String key;
      private final long[] lengths;
      private final long sequenceNumber;
      final DiskLruCache this$0;

      private Value(DiskLruCache var1, String var2, long var3, File[] var5, long[] var6) {
         this.this$0 = var1;
         this.key = var2;
         this.sequenceNumber = var3;
         this.files = var5;
         this.lengths = var6;
      }

      public DiskLruCache.Editor edit() throws IOException {
         return this.this$0.edit(this.key, this.sequenceNumber);
      }

      public File getFile(int var1) {
         return this.files[var1];
      }

      public long getLength(int var1) {
         return this.lengths[var1];
      }

      public String getString(int var1) throws IOException {
         return DiskLruCache.inputStreamToString(new FileInputStream(this.files[var1]));
      }
   }
}
