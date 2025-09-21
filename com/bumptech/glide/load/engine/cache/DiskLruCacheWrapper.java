package com.bumptech.glide.load.engine.cache;

import android.util.Log;
import com.bumptech.glide.disklrucache.DiskLruCache;
import com.bumptech.glide.load.Key;
import java.io.File;
import java.io.IOException;

public class DiskLruCacheWrapper implements DiskCache {
   private static final int APP_VERSION = 1;
   private static final String TAG = "DiskLruCacheWrapper";
   private static final int VALUE_COUNT = 1;
   private static DiskLruCacheWrapper wrapper;
   private final File directory;
   private DiskLruCache diskLruCache;
   private final long maxSize;
   private final SafeKeyGenerator safeKeyGenerator;
   private final DiskCacheWriteLocker writeLocker = new DiskCacheWriteLocker();

   @Deprecated
   protected DiskLruCacheWrapper(File var1, long var2) {
      this.directory = var1;
      this.maxSize = var2;
      this.safeKeyGenerator = new SafeKeyGenerator();
   }

   public static DiskCache create(File var0, long var1) {
      return new DiskLruCacheWrapper(var0, var1);
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Deprecated
   public static DiskCache get(File var0, long var1) {
      Class<DiskLruCacheWrapper> var3 = DiskLruCacheWrapper.class;
      synchronized (var3){} // $VF: monitorenter 

      try {
         if (wrapper == null) {
            DiskLruCacheWrapper var4 = new DiskLruCacheWrapper(var0, var1);
            wrapper = var4;
         }

         var7 = wrapper;
      } finally {
         // $VF: monitorexit
      }

      return var7;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private DiskLruCache getDiskCache() throws IOException {
      synchronized (this){} // $VF: monitorenter 

      DiskLruCache var1;
      try {
         if (this.diskLruCache == null) {
            this.diskLruCache = DiskLruCache.open(this.directory, 1, 1, this.maxSize);
         }

         var1 = this.diskLruCache;
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void resetDiskCache() {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.diskLruCache = null;
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void clear() {
      synchronized (this){} // $VF: monitorenter 

      label148: {
         Throwable var29;
         label147: {
            label152: {
               label145: {
                  IOException var1;
                  try {
                     try {
                        this.getDiskCache().delete();
                        break label152;
                     } catch (IOException var25) {
                        var1 = var25;
                     }
                  } catch (Throwable var26) {
                     var29 = var26;
                     boolean var10001 = false;
                     break label145;
                  }

                  label140:
                  try {
                     if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                        Log.w("DiskLruCacheWrapper", "Unable to clear disk cache or disk cache cleared externally", var1);
                     }
                     break label152;
                  } catch (Throwable var24) {
                     var29 = var24;
                     boolean var30 = false;
                     break label140;
                  }
               }

               Throwable var27 = var29;

               try {
                  this.resetDiskCache();
                  throw var27;
               } catch (Throwable var22) {
                  var29 = var22;
                  boolean var31 = false;
                  break label147;
               }
            }

            label136:
            try {
               this.resetDiskCache();
               break label148;
            } catch (Throwable var23) {
               var29 = var23;
               boolean var32 = false;
               break label136;
            }
         }

         Throwable var28 = var29;
         // $VF: monitorexit
         throw var28;
      }

      // $VF: monitorexit
   }

   @Override
   public void delete(Key var1) {
      String var3 = this.safeKeyGenerator.getSafeKey(var1);

      try {
         this.getDiskCache().remove(var3);
      } catch (IOException var2) {
         if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
            Log.w("DiskLruCacheWrapper", "Unable to delete from disk cache", var2);
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   @Override
   public File get(Key var1) {
      String var3 = this.safeKeyGenerator.getSafeKey(var1);
      if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
         StringBuilder var2 = new StringBuilder();
         var2.append("Get: Obtained: ");
         var2.append(var3);
         var2.append(" for for Key: ");
         var2.append(var1);
         Log.v("DiskLruCacheWrapper", var2.toString());
      }

      Object var7 = null;

      IOException var10000;
      label34: {
         try {
            var8 = this.getDiskCache().get(var3);
         } catch (IOException var5) {
            var10000 = var5;
            boolean var10001 = false;
            break label34;
         }

         if (var8 == null) {
            return (File)var7;
         }

         try {
            File var11 = var8.getFile(0);
            return var11;
         } catch (IOException var4) {
            var10000 = var4;
            boolean var10 = false;
         }
      }

      IOException var9 = var10000;
      Object var6 = var7;
      if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
         Log.w("DiskLruCacheWrapper", "Unable to get from disk cache", var9);
         var6 = var7;
      }

      return (File)var6;
   }

   @Override
   public void put(Key param1, DiskCache.Writer param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield com/bumptech/glide/load/engine/cache/DiskLruCacheWrapper.safeKeyGenerator Lcom/bumptech/glide/load/engine/cache/SafeKeyGenerator;
      // 04: aload 1
      // 05: invokevirtual com/bumptech/glide/load/engine/cache/SafeKeyGenerator.getSafeKey (Lcom/bumptech/glide/load/Key;)Ljava/lang/String;
      // 08: astore 3
      // 09: aload 0
      // 0a: getfield com/bumptech/glide/load/engine/cache/DiskLruCacheWrapper.writeLocker Lcom/bumptech/glide/load/engine/cache/DiskCacheWriteLocker;
      // 0d: aload 3
      // 0e: invokevirtual com/bumptech/glide/load/engine/cache/DiskCacheWriteLocker.acquire (Ljava/lang/String;)V
      // 11: ldc "DiskLruCacheWrapper"
      // 13: bipush 2
      // 14: invokestatic android/util/Log.isLoggable (Ljava/lang/String;I)Z
      // 17: ifeq 4d
      // 1a: new java/lang/StringBuilder
      // 1d: astore 4
      // 1f: aload 4
      // 21: invokespecial java/lang/StringBuilder.<init> ()V
      // 24: aload 4
      // 26: ldc "Put: Obtained: "
      // 28: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 2b: pop
      // 2c: aload 4
      // 2e: aload 3
      // 2f: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 32: pop
      // 33: aload 4
      // 35: ldc " for for Key: "
      // 37: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 3a: pop
      // 3b: aload 4
      // 3d: aload 1
      // 3e: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 41: pop
      // 42: ldc "DiskLruCacheWrapper"
      // 44: aload 4
      // 46: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 49: invokestatic android/util/Log.v (Ljava/lang/String;Ljava/lang/String;)I
      // 4c: pop
      // 4d: aload 0
      // 4e: invokespecial com/bumptech/glide/load/engine/cache/DiskLruCacheWrapper.getDiskCache ()Lcom/bumptech/glide/disklrucache/DiskLruCache;
      // 51: astore 1
      // 52: aload 1
      // 53: aload 3
      // 54: invokevirtual com/bumptech/glide/disklrucache/DiskLruCache.get (Ljava/lang/String;)Lcom/bumptech/glide/disklrucache/DiskLruCache$Value;
      // 57: astore 4
      // 59: aload 4
      // 5b: ifnull 67
      // 5e: aload 0
      // 5f: getfield com/bumptech/glide/load/engine/cache/DiskLruCacheWrapper.writeLocker Lcom/bumptech/glide/load/engine/cache/DiskCacheWriteLocker;
      // 62: aload 3
      // 63: invokevirtual com/bumptech/glide/load/engine/cache/DiskCacheWriteLocker.release (Ljava/lang/String;)V
      // 66: return
      // 67: aload 1
      // 68: aload 3
      // 69: invokevirtual com/bumptech/glide/disklrucache/DiskLruCache.edit (Ljava/lang/String;)Lcom/bumptech/glide/disklrucache/DiskLruCache$Editor;
      // 6c: astore 1
      // 6d: aload 1
      // 6e: ifnull 91
      // 71: aload 2
      // 72: aload 1
      // 73: bipush 0
      // 74: invokevirtual com/bumptech/glide/disklrucache/DiskLruCache$Editor.getFile (I)Ljava/io/File;
      // 77: invokeinterface com/bumptech/glide/load/engine/cache/DiskCache$Writer.write (Ljava/io/File;)Z 2
      // 7c: ifeq 83
      // 7f: aload 1
      // 80: invokevirtual com/bumptech/glide/disklrucache/DiskLruCache$Editor.commit ()V
      // 83: aload 1
      // 84: invokevirtual com/bumptech/glide/disklrucache/DiskLruCache$Editor.abortUnlessCommitted ()V
      // 87: goto c7
      // 8a: astore 2
      // 8b: aload 1
      // 8c: invokevirtual com/bumptech/glide/disklrucache/DiskLruCache$Editor.abortUnlessCommitted ()V
      // 8f: aload 2
      // 90: athrow
      // 91: new java/lang/IllegalStateException
      // 94: astore 1
      // 95: new java/lang/StringBuilder
      // 98: astore 2
      // 99: aload 2
      // 9a: invokespecial java/lang/StringBuilder.<init> ()V
      // 9d: aload 2
      // 9e: ldc "Had two simultaneous puts for: "
      // a0: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // a3: pop
      // a4: aload 2
      // a5: aload 3
      // a6: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // a9: pop
      // aa: aload 1
      // ab: aload 2
      // ac: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // af: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // b2: aload 1
      // b3: athrow
      // b4: astore 1
      // b5: ldc "DiskLruCacheWrapper"
      // b7: bipush 5
      // b8: invokestatic android/util/Log.isLoggable (Ljava/lang/String;I)Z
      // bb: ifeq c7
      // be: ldc "DiskLruCacheWrapper"
      // c0: ldc "Unable to put to disk cache"
      // c2: aload 1
      // c3: invokestatic android/util/Log.w (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
      // c6: pop
      // c7: aload 0
      // c8: getfield com/bumptech/glide/load/engine/cache/DiskLruCacheWrapper.writeLocker Lcom/bumptech/glide/load/engine/cache/DiskCacheWriteLocker;
      // cb: aload 3
      // cc: invokevirtual com/bumptech/glide/load/engine/cache/DiskCacheWriteLocker.release (Ljava/lang/String;)V
      // cf: return
      // d0: astore 1
      // d1: aload 0
      // d2: getfield com/bumptech/glide/load/engine/cache/DiskLruCacheWrapper.writeLocker Lcom/bumptech/glide/load/engine/cache/DiskCacheWriteLocker;
      // d5: aload 3
      // d6: invokevirtual com/bumptech/glide/load/engine/cache/DiskCacheWriteLocker.release (Ljava/lang/String;)V
      // d9: aload 1
      // da: athrow
   }
}
