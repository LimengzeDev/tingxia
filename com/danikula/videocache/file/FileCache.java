package com.danikula.videocache.file;

import com.danikula.videocache.Cache;
import com.danikula.videocache.ProxyCacheException;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

public class FileCache implements Cache {
   private static final String TEMP_POSTFIX = ".download";
   private RandomAccessFile dataFile;
   private final DiskUsage diskUsage;
   public File file;

   public FileCache(File var1) throws ProxyCacheException {
      this(var1, new UnlimitedDiskUsage());
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public FileCache(File var1, DiskUsage var2) throws ProxyCacheException {
      IOException var10000;
      super();
      label45:
      if (var2 != null) {
         boolean var3;
         try {
            this.diskUsage = var2;
            Files.makeDir(var1.getParentFile());
            var3 = var1.exists();
         } catch (IOException var9) {
            var10000 = var9;
            boolean var10001 = false;
            break label45;
         }

         File var11;
         if (var3) {
            var11 = var1;
         } else {
            try {
               File var12 = var1.getParentFile();
               StringBuilder var4 = new StringBuilder();
               var4.append(var1.getName());
               var4.append(".download");
               var11 = new File(var12, var4.toString());
            } catch (IOException var8) {
               var10000 = var8;
               boolean var18 = false;
               break label45;
            }
         }

         File var5;
         RandomAccessFile var16;
         try {
            this.file = var11;
            var16 = new RandomAccessFile;
            var5 = this.file;
         } catch (IOException var7) {
            var10000 = var7;
            boolean var19 = false;
            break label45;
         }

         String var13;
         if (var3) {
            var13 = "r";
         } else {
            var13 = "rw";
         }

         try {
            var16./* $VF: Unable to resugar constructor */<init>(var5, var13);
            this.dataFile = var16;
            return;
         } catch (IOException var6) {
            var10000 = var6;
            boolean var20 = false;
         }
      } else {
         try {
            NullPointerException var15 = new NullPointerException();
            throw var15;
         } catch (IOException var10) {
            var10000 = var10;
            boolean var21 = false;
         }
      }

      IOException var17 = var10000;
      StringBuilder var14 = new StringBuilder();
      var14.append("Error using file ");
      var14.append(var1);
      var14.append(" as disc cache");
      throw new ProxyCacheException(var14.toString(), var17);
   }

   private boolean isTempFile(File var1) {
      return var1.getName().endsWith(".download");
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void append(byte[] var1, int var2) throws ProxyCacheException {
      synchronized (this) {
         try {
            if (this.isCompleted()) {
               StringBuilder var7 = new StringBuilder();
               var7.append("Error append cache: cache file ");
               var7.append(this.file);
               var7.append(" is completed!");
               ProxyCacheException var3 = new ProxyCacheException(var7.toString());
               throw var3;
            }

            this.dataFile.seek(this.available());
            this.dataFile.write(var1, 0, var2);
         } catch (IOException var5) {
            ProxyCacheException var4 = new ProxyCacheException(
               String.format("Error writing %d bytes to %s from buffer with size %d", var2, this.dataFile, var1.length), var5
            );
            throw var4;
         }
      }

      // $VF: monitorexit
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public long available() throws ProxyCacheException {
      long var1;
      synchronized (this) {
         try {
            var1 = this.dataFile.length();
         } catch (IOException var6) {
            StringBuilder var5 = new StringBuilder();
            var5.append("Error reading length of file ");
            var5.append(this.file);
            ProxyCacheException var4 = new ProxyCacheException(var5.toString(), var6);
            throw var4;
         }
      }

      var1 = (long)((int)var1);
      // $VF: monitorexit
      return var1;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void close() throws ProxyCacheException {
      synchronized (this) {
         try {
            this.dataFile.close();
            this.diskUsage.touch(this.file);
         } catch (IOException var4) {
            StringBuilder var1 = new StringBuilder();
            var1.append("Error closing file ");
            var1.append(this.file);
            ProxyCacheException var3 = new ProxyCacheException(var1.toString(), var4);
            throw var3;
         }
      }

      // $VF: monitorexit
   }

   @Override
   public void complete() throws ProxyCacheException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: monitorenter
      // 02: aload 0
      // 03: invokevirtual com/danikula/videocache/file/FileCache.isCompleted ()Z
      // 06: istore 1
      // 07: iload 1
      // 08: ifeq 0e
      // 0b: aload 0
      // 0c: monitorexit
      // 0d: return
      // 0e: aload 0
      // 0f: invokevirtual com/danikula/videocache/file/FileCache.close ()V
      // 12: aload 0
      // 13: getfield com/danikula/videocache/file/FileCache.file Ljava/io/File;
      // 16: invokevirtual java/io/File.getName ()Ljava/lang/String;
      // 19: bipush 0
      // 1a: aload 0
      // 1b: getfield com/danikula/videocache/file/FileCache.file Ljava/io/File;
      // 1e: invokevirtual java/io/File.getName ()Ljava/lang/String;
      // 21: invokevirtual java/lang/String.length ()I
      // 24: bipush 9
      // 26: isub
      // 27: invokevirtual java/lang/String.substring (II)Ljava/lang/String;
      // 2a: astore 3
      // 2b: new java/io/File
      // 2e: astore 2
      // 2f: aload 2
      // 30: aload 0
      // 31: getfield com/danikula/videocache/file/FileCache.file Ljava/io/File;
      // 34: invokevirtual java/io/File.getParentFile ()Ljava/io/File;
      // 37: aload 3
      // 38: invokespecial java/io/File.<init> (Ljava/io/File;Ljava/lang/String;)V
      // 3b: aload 0
      // 3c: getfield com/danikula/videocache/file/FileCache.file Ljava/io/File;
      // 3f: aload 2
      // 40: invokevirtual java/io/File.renameTo (Ljava/io/File;)Z
      // 43: ifeq 9f
      // 46: aload 0
      // 47: aload 2
      // 48: putfield com/danikula/videocache/file/FileCache.file Ljava/io/File;
      // 4b: new java/io/RandomAccessFile
      // 4e: astore 2
      // 4f: aload 2
      // 50: aload 0
      // 51: getfield com/danikula/videocache/file/FileCache.file Ljava/io/File;
      // 54: ldc "r"
      // 56: invokespecial java/io/RandomAccessFile.<init> (Ljava/io/File;Ljava/lang/String;)V
      // 59: aload 0
      // 5a: aload 2
      // 5b: putfield com/danikula/videocache/file/FileCache.dataFile Ljava/io/RandomAccessFile;
      // 5e: aload 0
      // 5f: getfield com/danikula/videocache/file/FileCache.diskUsage Lcom/danikula/videocache/file/DiskUsage;
      // 62: aload 0
      // 63: getfield com/danikula/videocache/file/FileCache.file Ljava/io/File;
      // 66: invokeinterface com/danikula/videocache/file/DiskUsage.touch (Ljava/io/File;)V 2
      // 6b: aload 0
      // 6c: monitorexit
      // 6d: return
      // 6e: astore 4
      // 70: new com/danikula/videocache/ProxyCacheException
      // 73: astore 3
      // 74: new java/lang/StringBuilder
      // 77: astore 2
      // 78: aload 2
      // 79: invokespecial java/lang/StringBuilder.<init> ()V
      // 7c: aload 2
      // 7d: ldc "Error opening "
      // 7f: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 82: pop
      // 83: aload 2
      // 84: aload 0
      // 85: getfield com/danikula/videocache/file/FileCache.file Ljava/io/File;
      // 88: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 8b: pop
      // 8c: aload 2
      // 8d: ldc " as disc cache"
      // 8f: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 92: pop
      // 93: aload 3
      // 94: aload 2
      // 95: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 98: aload 4
      // 9a: invokespecial com/danikula/videocache/ProxyCacheException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 9d: aload 3
      // 9e: athrow
      // 9f: new com/danikula/videocache/ProxyCacheException
      // a2: astore 4
      // a4: new java/lang/StringBuilder
      // a7: astore 3
      // a8: aload 3
      // a9: invokespecial java/lang/StringBuilder.<init> ()V
      // ac: aload 3
      // ad: ldc "Error renaming file "
      // af: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // b2: pop
      // b3: aload 3
      // b4: aload 0
      // b5: getfield com/danikula/videocache/file/FileCache.file Ljava/io/File;
      // b8: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // bb: pop
      // bc: aload 3
      // bd: ldc " to "
      // bf: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // c2: pop
      // c3: aload 3
      // c4: aload 2
      // c5: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // c8: pop
      // c9: aload 3
      // ca: ldc " for completion!"
      // cc: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // cf: pop
      // d0: aload 4
      // d2: aload 3
      // d3: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // d6: invokespecial com/danikula/videocache/ProxyCacheException.<init> (Ljava/lang/String;)V
      // d9: aload 4
      // db: athrow
      // dc: astore 2
      // dd: aload 0
      // de: monitorexit
      // df: aload 2
      // e0: athrow
   }

   public File getFile() {
      return this.file;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public boolean isCompleted() {
      synchronized (this){} // $VF: monitorenter 

      boolean var1;
      try {
         var1 = this.isTempFile(this.file);
      } finally {
         // $VF: monitorexit
      }

      return var1 ^ true;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public int read(byte[] var1, long var2, int var4) throws ProxyCacheException {
      int var5;
      synchronized (this) {
         try {
            this.dataFile.seek(var2);
            var5 = this.dataFile.read(var1, 0, var4);
         } catch (IOException var8) {
            ProxyCacheException var7 = new ProxyCacheException(
               String.format("Error reading %d bytes with offset %d from file[%d bytes] to buffer[%d bytes]", var4, var2, this.available(), var1.length), var8
            );
            throw var7;
         }
      }

      // $VF: monitorexit
      return var5;
   }
}
