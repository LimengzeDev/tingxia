package com.google.android.exoplayer2.upstream.cache;

import android.os.ConditionVariable;
import com.google.android.exoplayer2.database.DatabaseIOException;
import com.google.android.exoplayer2.database.DatabaseProvider;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import java.io.File;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableSet;
import java.util.Random;
import java.util.Set;
import java.util.TreeSet;

public final class SimpleCache implements Cache {
   private static final int SUBDIRECTORY_COUNT = 10;
   private static final String TAG = "SimpleCache";
   private static final String UID_FILE_SUFFIX = ".uid";
   private static final HashSet<File> lockedCacheDirs = new HashSet<>();
   private final File cacheDir;
   private final CachedContentIndex contentIndex;
   private final CacheEvictor evictor;
   private final CacheFileMetadataIndex fileIndex;
   private Cache.CacheException initializationException;
   private final HashMap<String, ArrayList<Cache.Listener>> listeners;
   private final Random random;
   private boolean released;
   private long totalSpace;
   private final boolean touchCacheSpans;
   private long uid;

   @Deprecated
   public SimpleCache(File var1, CacheEvictor var2) {
      this(var1, var2, null, false);
   }

   public SimpleCache(File var1, CacheEvictor var2, DatabaseProvider var3) {
      this(var1, var2, var3, null, false, false);
   }

   public SimpleCache(File var1, CacheEvictor var2, DatabaseProvider var3, byte[] var4, boolean var5, boolean var6) {
      CachedContentIndex var8 = new CachedContentIndex(var3, var1, var4, var5, var6);
      CacheFileMetadataIndex var7;
      if (var3 != null && !var6) {
         var7 = new CacheFileMetadataIndex(var3);
      } else {
         var7 = null;
      }

      this(var1, var2, var8, var7);
   }

   SimpleCache(File var1, CacheEvictor var2, CachedContentIndex var3, CacheFileMetadataIndex var4) {
      if (lockFolder(var1)) {
         this.cacheDir = var1;
         this.evictor = var2;
         this.contentIndex = var3;
         this.fileIndex = var4;
         this.listeners = new HashMap<>();
         this.random = new Random();
         this.touchCacheSpans = var2.requiresCacheSpanTouches();
         this.uid = -1L;
         ConditionVariable var6 = new ConditionVariable();
         (new Thread(this, "ExoPlayer:SimpleCacheInit", var6) {
               final SimpleCache this$0;
               final ConditionVariable val$conditionVariable;

               {
                  this.this$0 = var1;
                  this.val$conditionVariable = var3;
               }

               @Override
               public void run() {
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
                  // 00: aload 0
                  // 01: getfield com/google/android/exoplayer2/upstream/cache/SimpleCache$1.this$0 Lcom/google/android/exoplayer2/upstream/cache/SimpleCache;
                  // 04: astore 1
                  // 05: aload 1
                  // 06: monitorenter
                  // 07: aload 0
                  // 08: getfield com/google/android/exoplayer2/upstream/cache/SimpleCache$1.val$conditionVariable Landroid/os/ConditionVariable;
                  // 0b: invokevirtual android/os/ConditionVariable.open ()V
                  // 0e: aload 0
                  // 0f: getfield com/google/android/exoplayer2/upstream/cache/SimpleCache$1.this$0 Lcom/google/android/exoplayer2/upstream/cache/SimpleCache;
                  // 12: invokestatic com/google/android/exoplayer2/upstream/cache/SimpleCache.access$000 (Lcom/google/android/exoplayer2/upstream/cache/SimpleCache;)V
                  // 15: aload 0
                  // 16: getfield com/google/android/exoplayer2/upstream/cache/SimpleCache$1.this$0 Lcom/google/android/exoplayer2/upstream/cache/SimpleCache;
                  // 19: invokestatic com/google/android/exoplayer2/upstream/cache/SimpleCache.access$100 (Lcom/google/android/exoplayer2/upstream/cache/SimpleCache;)Lcom/google/android/exoplayer2/upstream/cache/CacheEvictor;
                  // 1c: invokeinterface com/google/android/exoplayer2/upstream/cache/CacheEvictor.onCacheInitialized ()V 1
                  // 21: aload 1
                  // 22: monitorexit
                  // 23: return
                  // 24: astore 2
                  // 25: aload 1
                  // 26: monitorexit
                  // 27: aload 2
                  // 28: athrow
               }
            })
            .start();
         var6.block();
      } else {
         String var5 = String.valueOf(var1);
         StringBuilder var7 = new StringBuilder(String.valueOf(var5).length() + 46);
         var7.append("Another SimpleCache instance uses the folder: ");
         var7.append(var5);
         throw new IllegalStateException(var7.toString());
      }
   }

   @Deprecated
   public SimpleCache(File var1, CacheEvictor var2, byte[] var3) {
      boolean var4;
      if (var3 != null) {
         var4 = true;
      } else {
         var4 = false;
      }

      this(var1, var2, var3, var4);
   }

   @Deprecated
   public SimpleCache(File var1, CacheEvictor var2, byte[] var3, boolean var4) {
      this(var1, var2, null, var3, var4, true);
   }

   private void addSpan(SimpleCacheSpan var1) {
      this.contentIndex.getOrAdd(var1.key).addSpan(var1);
      this.totalSpace = this.totalSpace + var1.length;
      this.notifySpanAdded(var1);
   }

   private static void createCacheDirectories(File var0) throws Cache.CacheException {
      if (!var0.mkdirs() && !var0.isDirectory()) {
         String var1 = String.valueOf(var0);
         StringBuilder var2 = new StringBuilder(String.valueOf(var1).length() + 34);
         var2.append("Failed to create cache directory: ");
         var2.append(var1);
         String var3 = var2.toString();
         Log.e("SimpleCache", var3);
         throw new Cache.CacheException(var3);
      }
   }

   private static long createUid(File var0) throws IOException {
      long var1 = new SecureRandom().nextLong();
      if (var1 == Long.MIN_VALUE) {
         var1 = 0L;
      } else {
         var1 = Math.abs(var1);
      }

      String var3 = String.valueOf(Long.toString(var1, 16));
      if (".uid".length() != 0) {
         var3 = var3.concat(".uid");
      } else {
         var3 = new String(var3);
      }

      var0 = new File(var0, var3);
      if (var0.createNewFile()) {
         return var1;
      } else {
         var3 = String.valueOf(var0);
         StringBuilder var5 = new StringBuilder(String.valueOf(var3).length() + 27);
         var5.append("Failed to create UID file: ");
         var5.append(var3);
         throw new IOException(var5.toString());
      }
   }

   public static void delete(File var0, DatabaseProvider var1) {
      if (var0.exists()) {
         File[] var4 = var0.listFiles();
         if (var4 == null) {
            var0.delete();
         } else {
            if (var1 != null) {
               long var2 = loadUid(var4);
               if (var2 != -1L) {
                  try {
                     CacheFileMetadataIndex.delete(var1, var2);
                  } catch (DatabaseIOException var6) {
                     StringBuilder var8 = new StringBuilder(52);
                     var8.append("Failed to delete file metadata: ");
                     var8.append(var2);
                     Log.w("SimpleCache", var8.toString());
                  }

                  try {
                     CachedContentIndex.delete(var1, var2);
                  } catch (DatabaseIOException var5) {
                     StringBuilder var7 = new StringBuilder(52);
                     var7.append("Failed to delete file metadata: ");
                     var7.append(var2);
                     Log.w("SimpleCache", var7.toString());
                  }
               }
            }

            Util.recursiveDelete(var0);
         }
      }
   }

   private SimpleCacheSpan getSpan(String var1, long var2, long var4) {
      CachedContent var6 = this.contentIndex.get(var1);
      if (var6 == null) {
         return SimpleCacheSpan.createHole(var1, var2, var4);
      } else {
         while (true) {
            SimpleCacheSpan var7 = var6.getSpan(var2, var4);
            if (!var7.isCached || var7.file.length() == var7.length) {
               return var7;
            }

            this.removeStaleSpans();
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private void initialize() {
      if (!this.cacheDir.exists()) {
         try {
            createCacheDirectories(this.cacheDir);
         } catch (Cache.CacheException var8) {
            this.initializationException = var8;
            return;
         }
      }

      File[] var3 = this.cacheDir.listFiles();
      if (var3 == null) {
         String var13 = String.valueOf(this.cacheDir);
         StringBuilder var20 = new StringBuilder(String.valueOf(var13).length() + 38);
         var20.append("Failed to list cache directory files: ");
         var20.append(var13);
         String var14 = var20.toString();
         Log.e("SimpleCache", var14);
         this.initializationException = new Cache.CacheException(var14);
      } else {
         long var1 = loadUid(var3);
         this.uid = var1;
         if (var1 == -1L) {
            try {
               this.uid = createUid(this.cacheDir);
            } catch (IOException var7) {
               String var4 = String.valueOf(this.cacheDir);
               StringBuilder var5 = new StringBuilder(String.valueOf(var4).length() + 28);
               var5.append("Failed to create cache UID: ");
               var5.append(var4);
               var4 = var5.toString();
               Log.e("SimpleCache", var4, var7);
               this.initializationException = new Cache.CacheException(var4, var7);
               return;
            }
         }

         label50: {
            IOException var10000;
            label49: {
               CacheFileMetadataIndex var16;
               try {
                  this.contentIndex.initialize(this.uid);
                  var16 = this.fileIndex;
               } catch (IOException var11) {
                  var10000 = var11;
                  boolean var10001 = false;
                  break label49;
               }

               if (var16 != null) {
                  try {
                     var16.initialize(this.uid);
                     Map var17 = this.fileIndex.getAll();
                     this.loadDirectory(this.cacheDir, true, var3, var17);
                     this.fileIndex.removeAll(var17.keySet());
                     break label50;
                  } catch (IOException var9) {
                     var10000 = var9;
                     boolean var22 = false;
                  }
               } else {
                  try {
                     this.loadDirectory(this.cacheDir, true, var3, null);
                     break label50;
                  } catch (IOException var10) {
                     var10000 = var10;
                     boolean var23 = false;
                  }
               }
            }

            IOException var12 = var10000;
            String var21 = String.valueOf(this.cacheDir);
            StringBuilder var18 = new StringBuilder(String.valueOf(var21).length() + 36);
            var18.append("Failed to initialize cache indices: ");
            var18.append(var21);
            String var19 = var18.toString();
            Log.e("SimpleCache", var19, var12);
            this.initializationException = new Cache.CacheException(var19, var12);
            return;
         }

         this.contentIndex.removeEmpty();

         try {
            this.contentIndex.store();
         } catch (IOException var6) {
            Log.e("SimpleCache", "Storing index file failed", var6);
         }
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static boolean isCacheFolderLocked(File var0) {
      Class<SimpleCache> var2 = SimpleCache.class;
      synchronized (var2){} // $VF: monitorenter 

      boolean var1;
      try {
         var1 = lockedCacheDirs.contains(var0.getAbsoluteFile());
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   private void loadDirectory(File var1, boolean var2, File[] var3, Map<String, CacheFileMetadata> var4) {
      if (var3 != null && var3.length != 0) {
         for (File var11 : var3) {
            String var12 = var11.getName();
            if (var2 && var12.indexOf(46) == -1) {
               this.loadDirectory(var11, false, var11.listFiles(), var4);
            } else if (!var2 || !CachedContentIndex.isIndexFile(var12) && !var12.endsWith(".uid")) {
               long var9 = -1L;
               long var7 = -9223372036854775807L;
               CacheFileMetadata var13;
               if (var4 != null) {
                  var13 = (CacheFileMetadata)var4.remove(var12);
               } else {
                  var13 = null;
               }

               if (var13 != null) {
                  var9 = var13.length;
                  var7 = var13.lastTouchTimestamp;
               }

               SimpleCacheSpan var14 = SimpleCacheSpan.createCacheEntry(var11, var9, var7, this.contentIndex);
               if (var14 != null) {
                  this.addSpan(var14);
               } else {
                  var11.delete();
               }
            }
         }
      } else {
         if (!var2) {
            var1.delete();
         }
      }
   }

   private static long loadUid(File[] var0) {
      for (File var5 : var0) {
         String var6 = var5.getName();
         if (var6.endsWith(".uid")) {
            try {
               return parseUid(var6);
            } catch (NumberFormatException var8) {
               var6 = String.valueOf(var5);
               StringBuilder var7 = new StringBuilder(String.valueOf(var6).length() + 20);
               var7.append("Malformed UID file: ");
               var7.append(var6);
               Log.e("SimpleCache", var7.toString());
               var5.delete();
            }
         }
      }

      return -1L;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static boolean lockFolder(File var0) {
      Class<SimpleCache> var2 = SimpleCache.class;
      synchronized (var2){} // $VF: monitorenter 

      boolean var1;
      try {
         var1 = lockedCacheDirs.add(var0.getAbsoluteFile());
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   private void notifySpanAdded(SimpleCacheSpan var1) {
      ArrayList var3 = this.listeners.get(var1.key);
      if (var3 != null) {
         for (int var2 = var3.size() - 1; var2 >= 0; var2--) {
            ((Cache.Listener)var3.get(var2)).onSpanAdded(this, var1);
         }
      }

      this.evictor.onSpanAdded(this, var1);
   }

   private void notifySpanRemoved(CacheSpan var1) {
      ArrayList var3 = this.listeners.get(var1.key);
      if (var3 != null) {
         for (int var2 = var3.size() - 1; var2 >= 0; var2--) {
            ((Cache.Listener)var3.get(var2)).onSpanRemoved(this, var1);
         }
      }

      this.evictor.onSpanRemoved(this, var1);
   }

   private void notifySpanTouched(SimpleCacheSpan var1, CacheSpan var2) {
      ArrayList var4 = this.listeners.get(var1.key);
      if (var4 != null) {
         for (int var3 = var4.size() - 1; var3 >= 0; var3--) {
            ((Cache.Listener)var4.get(var3)).onSpanTouched(this, var1, var2);
         }
      }

      this.evictor.onSpanTouched(this, var1, var2);
   }

   private static long parseUid(String var0) {
      return Long.parseLong(var0.substring(0, var0.indexOf(46)), 16);
   }

   private void removeSpanInternal(CacheSpan var1) {
      CachedContent var3 = this.contentIndex.get(var1.key);
      if (var3 != null && var3.removeSpan(var1)) {
         this.totalSpace = this.totalSpace - var1.length;
         if (this.fileIndex != null) {
            String var4 = var1.file.getName();

            try {
               this.fileIndex.remove(var4);
            } catch (IOException var5) {
               String var2 = String.valueOf(var4);
               if (var2.length() != 0) {
                  var2 = "Failed to remove file index entry for: ".concat(var2);
               } else {
                  var2 = new String("Failed to remove file index entry for: ");
               }

               Log.w("SimpleCache", var2);
            }
         }

         this.contentIndex.maybeRemove(var3.key);
         this.notifySpanRemoved(var1);
      }
   }

   private void removeStaleSpans() {
      ArrayList var3 = new ArrayList();
      Iterator var4 = this.contentIndex.getAll().iterator();

      while (var4.hasNext()) {
         for (CacheSpan var5 : ((CachedContent)var4.next()).getSpans()) {
            if (var5.file.length() != var5.length) {
               var3.add(var5);
            }
         }
      }

      for (int var1 = 0; var1 < var3.size(); var1++) {
         this.removeSpanInternal((CacheSpan)var3.get(var1));
      }
   }

   private SimpleCacheSpan touchSpan(String var1, SimpleCacheSpan var2) {
      if (!this.touchCacheSpans) {
         return var2;
      } else {
         String var9 = Assertions.checkNotNull(var2.file).getName();
         long var6 = var2.length;
         long var4 = System.currentTimeMillis();
         boolean var3 = false;
         CacheFileMetadataIndex var8 = this.fileIndex;
         if (var8 != null) {
            try {
               var8.set(var9, var6, var4);
            } catch (IOException var10) {
               Log.w("SimpleCache", "Failed to update index with new touch timestamp.");
            }
         } else {
            var3 = true;
         }

         SimpleCacheSpan var11 = this.contentIndex.get(var1).setLastTouchTimestamp(var2, var4, var3);
         this.notifySpanTouched(var2, var11);
         return var11;
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void unlockFolder(File var0) {
      Class<SimpleCache> var1 = SimpleCache.class;
      synchronized (var1){} // $VF: monitorenter 

      try {
         lockedCacheDirs.remove(var0.getAbsoluteFile());
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public NavigableSet<CacheSpan> addListener(String var1, Cache.Listener var2) {
      synchronized (this){} // $VF: monitorenter 

      label145: {
         Throwable var10000;
         label149: {
            boolean var3;
            label143: {
               label142: {
                  try {
                     if (!this.released) {
                        break label142;
                     }
                  } catch (Throwable var25) {
                     var10000 = var25;
                     boolean var10001 = false;
                     break label149;
                  }

                  var3 = false;
                  break label143;
               }

               var3 = true;
            }

            ArrayList var5;
            try {
               Assertions.checkState(var3);
               Assertions.checkNotNull(var1);
               Assertions.checkNotNull(var2);
               var5 = this.listeners.get(var1);
            } catch (Throwable var24) {
               var10000 = var24;
               boolean var28 = false;
               break label149;
            }

            ArrayList var4 = var5;
            if (var5 == null) {
               try {
                  var4 = new ArrayList();
                  this.listeners.put(var1, var4);
               } catch (Throwable var23) {
                  var10000 = var23;
                  boolean var29 = false;
                  break label149;
               }
            }

            label129:
            try {
               var4.add(var2);
               var27 = this.getCachedSpans(var1);
               break label145;
            } catch (Throwable var22) {
               var10000 = var22;
               boolean var30 = false;
               break label129;
            }
         }

         Throwable var26 = var10000;
         // $VF: monitorexit
         throw var26;
      }

      // $VF: monitorexit
      return var27;
   }

   @Override
   public void applyContentMetadataMutations(String param1, ContentMetadataMutations param2) throws Cache.CacheException {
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
      // 03: getfield com/google/android/exoplayer2/upstream/cache/SimpleCache.released Z
      // 06: ifne 0e
      // 09: bipush 1
      // 0a: istore 3
      // 0b: goto 10
      // 0e: bipush 0
      // 0f: istore 3
      // 10: iload 3
      // 11: invokestatic com/google/android/exoplayer2/util/Assertions.checkState (Z)V
      // 14: aload 0
      // 15: invokevirtual com/google/android/exoplayer2/upstream/cache/SimpleCache.checkInitialization ()V
      // 18: aload 0
      // 19: getfield com/google/android/exoplayer2/upstream/cache/SimpleCache.contentIndex Lcom/google/android/exoplayer2/upstream/cache/CachedContentIndex;
      // 1c: aload 1
      // 1d: aload 2
      // 1e: invokevirtual com/google/android/exoplayer2/upstream/cache/CachedContentIndex.applyContentMetadataMutations (Ljava/lang/String;Lcom/google/android/exoplayer2/upstream/cache/ContentMetadataMutations;)V
      // 21: aload 0
      // 22: getfield com/google/android/exoplayer2/upstream/cache/SimpleCache.contentIndex Lcom/google/android/exoplayer2/upstream/cache/CachedContentIndex;
      // 25: invokevirtual com/google/android/exoplayer2/upstream/cache/CachedContentIndex.store ()V
      // 28: aload 0
      // 29: monitorexit
      // 2a: return
      // 2b: astore 2
      // 2c: new com/google/android/exoplayer2/upstream/cache/Cache$CacheException
      // 2f: astore 1
      // 30: aload 1
      // 31: aload 2
      // 32: invokespecial com/google/android/exoplayer2/upstream/cache/Cache$CacheException.<init> (Ljava/lang/Throwable;)V
      // 35: aload 1
      // 36: athrow
      // 37: astore 1
      // 38: aload 0
      // 39: monitorexit
      // 3a: aload 1
      // 3b: athrow
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void checkInitialization() throws Cache.CacheException {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label56: {
         Cache.CacheException var1;
         try {
            var1 = this.initializationException;
         } catch (Throwable var7) {
            var10000 = var7;
            boolean var10001 = false;
            break label56;
         }

         if (var1 == null) {
            // $VF: monitorexit
            return;
         }

         label47:
         try {
            throw var1;
         } catch (Throwable var6) {
            var10000 = var6;
            boolean var9 = false;
            break label47;
         }
      }

      Throwable var8 = var10000;
      // $VF: monitorexit
      throw var8;
   }

   @Override
   public void commitFile(File param1, long param2) throws Cache.CacheException {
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
      // 03: getfield com/google/android/exoplayer2/upstream/cache/SimpleCache.released Z
      // 06: istore 4
      // 08: bipush 1
      // 09: istore 5
      // 0b: iload 4
      // 0d: ifne 16
      // 10: bipush 1
      // 11: istore 4
      // 13: goto 19
      // 16: bipush 0
      // 17: istore 4
      // 19: iload 4
      // 1b: invokestatic com/google/android/exoplayer2/util/Assertions.checkState (Z)V
      // 1e: aload 1
      // 1f: invokevirtual java/io/File.exists ()Z
      // 22: istore 4
      // 24: iload 4
      // 26: ifne 2c
      // 29: aload 0
      // 2a: monitorexit
      // 2b: return
      // 2c: lload 2
      // 2d: lconst_0
      // 2e: lcmp
      // 2f: ifne 3a
      // 32: aload 1
      // 33: invokevirtual java/io/File.delete ()Z
      // 36: pop
      // 37: aload 0
      // 38: monitorexit
      // 39: return
      // 3a: aload 1
      // 3b: lload 2
      // 3c: aload 0
      // 3d: getfield com/google/android/exoplayer2/upstream/cache/SimpleCache.contentIndex Lcom/google/android/exoplayer2/upstream/cache/CachedContentIndex;
      // 40: invokestatic com/google/android/exoplayer2/upstream/cache/SimpleCacheSpan.createCacheEntry (Ljava/io/File;JLcom/google/android/exoplayer2/upstream/cache/CachedContentIndex;)Lcom/google/android/exoplayer2/upstream/cache/SimpleCacheSpan;
      // 43: invokestatic com/google/android/exoplayer2/util/Assertions.checkNotNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 46: checkcast com/google/android/exoplayer2/upstream/cache/SimpleCacheSpan
      // 49: astore 6
      // 4b: aload 0
      // 4c: getfield com/google/android/exoplayer2/upstream/cache/SimpleCache.contentIndex Lcom/google/android/exoplayer2/upstream/cache/CachedContentIndex;
      // 4f: aload 6
      // 51: getfield com/google/android/exoplayer2/upstream/cache/SimpleCacheSpan.key Ljava/lang/String;
      // 54: invokevirtual com/google/android/exoplayer2/upstream/cache/CachedContentIndex.get (Ljava/lang/String;)Lcom/google/android/exoplayer2/upstream/cache/CachedContent;
      // 57: invokestatic com/google/android/exoplayer2/util/Assertions.checkNotNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 5a: checkcast com/google/android/exoplayer2/upstream/cache/CachedContent
      // 5d: astore 7
      // 5f: aload 7
      // 61: aload 6
      // 63: getfield com/google/android/exoplayer2/upstream/cache/SimpleCacheSpan.position J
      // 66: aload 6
      // 68: getfield com/google/android/exoplayer2/upstream/cache/SimpleCacheSpan.length J
      // 6b: invokevirtual com/google/android/exoplayer2/upstream/cache/CachedContent.isFullyLocked (JJ)Z
      // 6e: invokestatic com/google/android/exoplayer2/util/Assertions.checkState (Z)V
      // 71: aload 7
      // 73: invokevirtual com/google/android/exoplayer2/upstream/cache/CachedContent.getMetadata ()Lcom/google/android/exoplayer2/upstream/cache/DefaultContentMetadata;
      // 76: invokestatic com/google/android/exoplayer2/upstream/cache/ContentMetadata$-CC.getContentLength (Lcom/google/android/exoplayer2/upstream/cache/ContentMetadata;)J
      // 79: lstore 2
      // 7a: lload 2
      // 7b: ldc2_w -1
      // 7e: lcmp
      // 7f: ifeq a1
      // 82: aload 6
      // 84: getfield com/google/android/exoplayer2/upstream/cache/SimpleCacheSpan.position J
      // 87: aload 6
      // 89: getfield com/google/android/exoplayer2/upstream/cache/SimpleCacheSpan.length J
      // 8c: ladd
      // 8d: lload 2
      // 8e: lcmp
      // 8f: ifgt 99
      // 92: iload 5
      // 94: istore 4
      // 96: goto 9c
      // 99: bipush 0
      // 9a: istore 4
      // 9c: iload 4
      // 9e: invokestatic com/google/android/exoplayer2/util/Assertions.checkState (Z)V
      // a1: aload 0
      // a2: getfield com/google/android/exoplayer2/upstream/cache/SimpleCache.fileIndex Lcom/google/android/exoplayer2/upstream/cache/CacheFileMetadataIndex;
      // a5: ifnull d1
      // a8: aload 1
      // a9: invokevirtual java/io/File.getName ()Ljava/lang/String;
      // ac: astore 1
      // ad: aload 0
      // ae: getfield com/google/android/exoplayer2/upstream/cache/SimpleCache.fileIndex Lcom/google/android/exoplayer2/upstream/cache/CacheFileMetadataIndex;
      // b1: aload 1
      // b2: aload 6
      // b4: getfield com/google/android/exoplayer2/upstream/cache/SimpleCacheSpan.length J
      // b7: aload 6
      // b9: getfield com/google/android/exoplayer2/upstream/cache/SimpleCacheSpan.lastTouchTimestamp J
      // bc: invokevirtual com/google/android/exoplayer2/upstream/cache/CacheFileMetadataIndex.set (Ljava/lang/String;JJ)V
      // bf: goto d1
      // c2: astore 1
      // c3: new com/google/android/exoplayer2/upstream/cache/Cache$CacheException
      // c6: astore 6
      // c8: aload 6
      // ca: aload 1
      // cb: invokespecial com/google/android/exoplayer2/upstream/cache/Cache$CacheException.<init> (Ljava/lang/Throwable;)V
      // ce: aload 6
      // d0: athrow
      // d1: aload 0
      // d2: aload 6
      // d4: invokespecial com/google/android/exoplayer2/upstream/cache/SimpleCache.addSpan (Lcom/google/android/exoplayer2/upstream/cache/SimpleCacheSpan;)V
      // d7: aload 0
      // d8: getfield com/google/android/exoplayer2/upstream/cache/SimpleCache.contentIndex Lcom/google/android/exoplayer2/upstream/cache/CachedContentIndex;
      // db: invokevirtual com/google/android/exoplayer2/upstream/cache/CachedContentIndex.store ()V
      // de: aload 0
      // df: invokevirtual java/lang/Object.notifyAll ()V
      // e2: aload 0
      // e3: monitorexit
      // e4: return
      // e5: astore 1
      // e6: new com/google/android/exoplayer2/upstream/cache/Cache$CacheException
      // e9: astore 6
      // eb: aload 6
      // ed: aload 1
      // ee: invokespecial com/google/android/exoplayer2/upstream/cache/Cache$CacheException.<init> (Ljava/lang/Throwable;)V
      // f1: aload 6
      // f3: athrow
      // f4: astore 1
      // f5: aload 0
      // f6: monitorexit
      // f7: aload 1
      // f8: athrow
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public long getCacheSpace() {
      synchronized (this){} // $VF: monitorenter 

      long var1;
      label63: {
         Throwable var10000;
         label62: {
            boolean var3;
            label61: {
               label60: {
                  try {
                     if (!this.released) {
                        break label60;
                     }
                  } catch (Throwable var10) {
                     var10000 = var10;
                     boolean var10001 = false;
                     break label62;
                  }

                  var3 = false;
                  break label61;
               }

               var3 = true;
            }

            label54:
            try {
               Assertions.checkState(var3);
               var1 = this.totalSpace;
               break label63;
            } catch (Throwable var9) {
               var10000 = var9;
               boolean var11 = false;
               break label54;
            }
         }

         Throwable var4 = var10000;
         // $VF: monitorexit
         throw var4;
      }

      // $VF: monitorexit
      return var1;
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public long getCachedBytes(String var1, long var2, long var4) {
      synchronized (this){} // $VF: monitorenter 
      long var6 = Long.MAX_VALUE;
      if (var4 == -1L) {
         var4 = Long.MAX_VALUE;
      } else {
         var4 += var2;
      }

      if (var4 < 0L) {
         var4 = var6;
      }

      var6 = 0L;

      while (var2 < var4) {
         boolean var11 = false /* VF: Semaphore variable */;

         long var8;
         try {
            var11 = true;
            var8 = this.getCachedLength(var1, var2, var4 - var2);
            var11 = false;
         } finally {
            if (var11) {
               // $VF: monitorexit
            }
         }

         if (var8 > 0L) {
            var6 += var8;
         } else {
            var8 = -var8;
         }

         var2 += var8;
      }

      // $VF: monitorexit
      return var6;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public long getCachedLength(String var1, long var2, long var4) {
      synchronized (this){} // $VF: monitorenter 

      label174: {
         Throwable var10000;
         label179: {
            boolean var6;
            label172: {
               label171: {
                  try {
                     if (!this.released) {
                        break label171;
                     }
                  } catch (Throwable var28) {
                     var10000 = var28;
                     boolean var10001 = false;
                     break label179;
                  }

                  var6 = false;
                  break label172;
               }

               var6 = true;
            }

            try {
               Assertions.checkState(var6);
            } catch (Throwable var27) {
               var10000 = var27;
               boolean var32 = false;
               break label179;
            }

            long var7 = var4;
            if (var4 == -1L) {
               var7 = Long.MAX_VALUE;
            }

            try {
               var29 = this.contentIndex.get(var1);
            } catch (Throwable var26) {
               var10000 = var26;
               boolean var33 = false;
               break label179;
            }

            if (var29 == null) {
               var2 = -var7;
               break label174;
            }

            label156:
            try {
               var2 = var29.getCachedBytesLength(var2, var7);
               break label174;
            } catch (Throwable var25) {
               var10000 = var25;
               boolean var34 = false;
               break label156;
            }
         }

         Throwable var30 = var10000;
         // $VF: monitorexit
         throw var30;
      }

      // $VF: monitorexit
      return var2;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public NavigableSet<CacheSpan> getCachedSpans(String var1) {
      synchronized (this){} // $VF: monitorenter 

      label212: {
         Throwable var10000;
         label216: {
            boolean var2;
            label210: {
               label209: {
                  try {
                     if (!this.released) {
                        break label209;
                     }
                  } catch (Throwable var32) {
                     var10000 = var32;
                     boolean var10001 = false;
                     break label216;
                  }

                  var2 = false;
                  break label210;
               }

               var2 = true;
            }

            try {
               Assertions.checkState(var2);
               var33 = this.contentIndex.get(var1);
            } catch (Throwable var31) {
               var10000 = var31;
               boolean var36 = false;
               break label216;
            }

            label199: {
               if (var33 != null) {
                  try {
                     if (!var33.isEmpty()) {
                        break label199;
                     }
                  } catch (Throwable var30) {
                     var10000 = var30;
                     boolean var37 = false;
                     break label216;
                  }
               }

               try {
                  var34 = new TreeSet();
                  break label212;
               } catch (Throwable var29) {
                  var10000 = var29;
                  boolean var38 = false;
                  break label216;
               }
            }

            label190:
            try {
               var34 = new TreeSet<>(var33.getSpans());
               break label212;
            } catch (Throwable var28) {
               var10000 = var28;
               boolean var39 = false;
               break label190;
            }
         }

         Throwable var35 = var10000;
         // $VF: monitorexit
         throw var35;
      }

      // $VF: monitorexit
      return var34;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public ContentMetadata getContentMetadata(String var1) {
      synchronized (this){} // $VF: monitorenter 

      label63: {
         Throwable var10000;
         label62: {
            boolean var2;
            label61: {
               label60: {
                  try {
                     if (!this.released) {
                        break label60;
                     }
                  } catch (Throwable var8) {
                     var10000 = var8;
                     boolean var10001 = false;
                     break label62;
                  }

                  var2 = false;
                  break label61;
               }

               var2 = true;
            }

            label54:
            try {
               Assertions.checkState(var2);
               var10 = this.contentIndex.getContentMetadata(var1);
               break label63;
            } catch (Throwable var7) {
               var10000 = var7;
               boolean var11 = false;
               break label54;
            }
         }

         Throwable var9 = var10000;
         // $VF: monitorexit
         throw var9;
      }

      // $VF: monitorexit
      return var10;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public Set<String> getKeys() {
      synchronized (this){} // $VF: monitorenter 

      HashSet var9;
      label63: {
         Throwable var10000;
         label62: {
            boolean var1;
            label61: {
               label60: {
                  try {
                     if (!this.released) {
                        break label60;
                     }
                  } catch (Throwable var8) {
                     var10000 = var8;
                     boolean var10001 = false;
                     break label62;
                  }

                  var1 = false;
                  break label61;
               }

               var1 = true;
            }

            label54:
            try {
               Assertions.checkState(var1);
               var9 = new HashSet<>(this.contentIndex.getKeys());
               break label63;
            } catch (Throwable var7) {
               var10000 = var7;
               boolean var10 = false;
               break label54;
            }
         }

         Throwable var2 = var10000;
         // $VF: monitorexit
         throw var2;
      }

      // $VF: monitorexit
      return var9;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public long getUid() {
      synchronized (this){} // $VF: monitorenter 

      long var1;
      try {
         var1 = this.uid;
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public boolean isCached(String var1, long var2, long var4) {
      synchronized (this){} // $VF: monitorenter 

      boolean var24;
      label116: {
         label115: {
            Throwable var10000;
            label120: {
               try {
                  var24 = this.released;
               } catch (Throwable var19) {
                  var10000 = var19;
                  boolean var10001 = false;
                  break label120;
               }

               boolean var7 = true;
               if (!var24) {
                  var24 = true;
               } else {
                  var24 = false;
               }

               try {
                  Assertions.checkState(var24);
                  var20 = this.contentIndex.get(var1);
               } catch (Throwable var18) {
                  var10000 = var18;
                  boolean var25 = false;
                  break label120;
               }

               if (var20 == null) {
                  break label115;
               }

               try {
                  var2 = var20.getCachedBytesLength(var2, var4);
               } catch (Throwable var17) {
                  var10000 = var17;
                  boolean var26 = false;
                  break label120;
               }

               if (var2 >= var4) {
                  var24 = var7;
                  break label116;
               }
               break label115;
            }

            Throwable var21 = var10000;
            // $VF: monitorexit
            throw var21;
         }

         var24 = false;
      }

      // $VF: monitorexit
      return var24;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void release() {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label402: {
         boolean var1;
         try {
            var1 = this.released;
         } catch (Throwable var83) {
            var10000 = var83;
            boolean var10001 = false;
            break label402;
         }

         if (var1) {
            // $VF: monitorexit
            return;
         }

         try {
            this.listeners.clear();
            this.removeStaleSpans();
         } catch (Throwable var82) {
            var10000 = var82;
            boolean var87 = false;
            break label402;
         }

         label389: {
            label403: {
               label404: {
                  IOException var2;
                  try {
                     try {
                        this.contentIndex.store();
                        break label403;
                     } catch (IOException var80) {
                        var2 = var80;
                     }
                  } catch (Throwable var81) {
                     var10000 = var81;
                     boolean var88 = false;
                     break label404;
                  }

                  try {
                     Log.e("SimpleCache", "Storing index file failed", var2);
                  } catch (Throwable var79) {
                     var10000 = var79;
                     boolean var89 = false;
                     break label404;
                  }

                  try {
                     unlockFolder(this.cacheDir);
                     break label389;
                  } catch (Throwable var77) {
                     var10000 = var77;
                     boolean var91 = false;
                     break label402;
                  }
               }

               Throwable var84 = var10000;

               try {
                  unlockFolder(this.cacheDir);
                  this.released = true;
                  throw var84;
               } catch (Throwable var75) {
                  var10000 = var75;
                  boolean var90 = false;
                  break label402;
               }
            }

            try {
               unlockFolder(this.cacheDir);
            } catch (Throwable var78) {
               var10000 = var78;
               boolean var92 = false;
               break label402;
            }
         }

         try {
            this.released = true;
         } catch (Throwable var76) {
            var10000 = var76;
            boolean var93 = false;
            break label402;
         }

         // $VF: monitorexit
         return;
      }

      Throwable var85 = var10000;
      // $VF: monitorexit
      throw var85;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void releaseHoleSpan(CacheSpan var1) {
      synchronized (this){} // $VF: monitorenter 

      label63: {
         Throwable var10000;
         label62: {
            boolean var2;
            label61: {
               label60: {
                  try {
                     if (!this.released) {
                        break label60;
                     }
                  } catch (Throwable var9) {
                     var10000 = var9;
                     boolean var10001 = false;
                     break label62;
                  }

                  var2 = false;
                  break label61;
               }

               var2 = true;
            }

            label54:
            try {
               Assertions.checkState(var2);
               CachedContent var3 = Assertions.checkNotNull(this.contentIndex.get(var1.key));
               var3.unlockRange(var1.position);
               this.contentIndex.maybeRemove(var3.key);
               this.notifyAll();
               break label63;
            } catch (Throwable var8) {
               var10000 = var8;
               boolean var11 = false;
               break label54;
            }
         }

         Throwable var10 = var10000;
         // $VF: monitorexit
         throw var10;
      }

      // $VF: monitorexit
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void removeListener(String var1, Cache.Listener var2) {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label101: {
         boolean var3;
         try {
            var3 = this.released;
         } catch (Throwable var16) {
            var10000 = var16;
            boolean var10001 = false;
            break label101;
         }

         if (var3) {
            // $VF: monitorexit
            return;
         }

         ArrayList var4;
         try {
            var4 = this.listeners.get(var1);
         } catch (Throwable var15) {
            var10000 = var15;
            boolean var18 = false;
            break label101;
         }

         if (var4 != null) {
            try {
               var4.remove(var2);
               if (var4.isEmpty()) {
                  this.listeners.remove(var1);
               }
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var19 = false;
               break label101;
            }
         }

         // $VF: monitorexit
         return;
      }

      Throwable var17 = var10000;
      // $VF: monitorexit
      throw var17;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void removeResource(String var1) {
      synchronized (this){} // $VF: monitorenter 

      label117: {
         Throwable var10000;
         label121: {
            boolean var2;
            label115: {
               label114: {
                  try {
                     if (!this.released) {
                        break label114;
                     }
                  } catch (Throwable var14) {
                     var10000 = var14;
                     boolean var10001 = false;
                     break label121;
                  }

                  var2 = false;
                  break label115;
               }

               var2 = true;
            }

            try {
               Assertions.checkState(var2);
               var15 = this.getCachedSpans(var1).iterator();
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var17 = false;
               break label121;
            }

            while (true) {
               try {
                  if (!var15.hasNext()) {
                     break label117;
                  }

                  this.removeSpanInternal((CacheSpan)var15.next());
               } catch (Throwable var12) {
                  var10000 = var12;
                  boolean var18 = false;
                  break;
               }
            }
         }

         Throwable var16 = var10000;
         // $VF: monitorexit
         throw var16;
      }

      // $VF: monitorexit
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void removeSpan(CacheSpan var1) {
      synchronized (this){} // $VF: monitorenter 

      label63: {
         Throwable var10000;
         label62: {
            boolean var2;
            label61: {
               label60: {
                  try {
                     if (!this.released) {
                        break label60;
                     }
                  } catch (Throwable var8) {
                     var10000 = var8;
                     boolean var10001 = false;
                     break label62;
                  }

                  var2 = false;
                  break label61;
               }

               var2 = true;
            }

            label54:
            try {
               Assertions.checkState(var2);
               this.removeSpanInternal(var1);
               break label63;
            } catch (Throwable var7) {
               var10000 = var7;
               boolean var10 = false;
               break label54;
            }
         }

         Throwable var9 = var10000;
         // $VF: monitorexit
         throw var9;
      }

      // $VF: monitorexit
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public File startFile(String var1, long var2, long var4) throws Cache.CacheException {
      synchronized (this){} // $VF: monitorenter 

      label161: {
         Throwable var10000;
         label165: {
            boolean var6;
            label159: {
               label158: {
                  try {
                     if (!this.released) {
                        break label158;
                     }
                  } catch (Throwable var27) {
                     var10000 = var27;
                     boolean var10001 = false;
                     break label165;
                  }

                  var6 = false;
                  break label159;
               }

               var6 = true;
            }

            CachedContent var7;
            try {
               Assertions.checkState(var6);
               this.checkInitialization();
               var7 = this.contentIndex.get(var1);
               Assertions.checkNotNull(var7);
               Assertions.checkState(var7.isFullyLocked(var2, var4));
               if (!this.cacheDir.exists()) {
                  createCacheDirectories(this.cacheDir);
                  this.removeStaleSpans();
               }
            } catch (Throwable var26) {
               var10000 = var26;
               boolean var32 = false;
               break label165;
            }

            try {
               this.evictor.onStartFile(this, var1, var2, var4);
               var28 = new File(this.cacheDir, Integer.toString(this.random.nextInt(10)));
               if (!var28.exists()) {
                  createCacheDirectories(var28);
               }
            } catch (Throwable var25) {
               var10000 = var25;
               boolean var33 = false;
               break label165;
            }

            label146:
            try {
               var4 = System.currentTimeMillis();
               var30 = SimpleCacheSpan.getCacheFile(var28, var7.id, var2, var4);
               break label161;
            } catch (Throwable var24) {
               var10000 = var24;
               boolean var34 = false;
               break label146;
            }
         }

         Throwable var29 = var10000;
         // $VF: monitorexit
         throw var29;
      }

      // $VF: monitorexit
      return var30;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public CacheSpan startReadWrite(String var1, long var2, long var4) throws InterruptedException, Cache.CacheException {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label164: {
         boolean var6;
         label158: {
            label157: {
               try {
                  if (!this.released) {
                     break label157;
                  }
               } catch (Throwable var27) {
                  var10000 = var27;
                  boolean var10001 = false;
                  break label164;
               }

               var6 = false;
               break label158;
            }

            var6 = true;
         }

         try {
            Assertions.checkState(var6);
            this.checkInitialization();
         } catch (Throwable var26) {
            var10000 = var26;
            boolean var29 = false;
            break label164;
         }

         while (true) {
            CacheSpan var7;
            try {
               var7 = this.startReadWriteNonBlocking(var1, var2, var4);
            } catch (Throwable var25) {
               var10000 = var25;
               boolean var30 = false;
               break;
            }

            if (var7 != null) {
               // $VF: monitorexit
               return var7;
            }

            try {
               this.wait();
            } catch (Throwable var24) {
               var10000 = var24;
               boolean var31 = false;
               break;
            }
         }
      }

      Throwable var28 = var10000;
      // $VF: monitorexit
      throw var28;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public CacheSpan startReadWriteNonBlocking(String var1, long var2, long var4) throws Cache.CacheException {
      synchronized (this){} // $VF: monitorenter 

      label131: {
         Throwable var10000;
         label135: {
            boolean var6;
            label129: {
               label128: {
                  try {
                     if (!this.released) {
                        break label128;
                     }
                  } catch (Throwable var19) {
                     var10000 = var19;
                     boolean var10001 = false;
                     break label135;
                  }

                  var6 = false;
                  break label129;
               }

               var6 = true;
            }

            SimpleCacheSpan var7;
            try {
               Assertions.checkState(var6);
               this.checkInitialization();
               var7 = this.getSpan(var1, var2, var4);
               if (var7.isCached) {
                  var21 = this.touchSpan(var1, var7);
                  break label131;
               }
            } catch (Throwable var18) {
               var10000 = var18;
               boolean var23 = false;
               break label135;
            }

            try {
               var6 = this.contentIndex.getOrAdd(var1).lockRange(var2, var7.length);
            } catch (Throwable var17) {
               var10000 = var17;
               boolean var24 = false;
               break label135;
            }

            if (var6) {
               // $VF: monitorexit
               return var7;
            }

            // $VF: monitorexit
            return null;
         }

         Throwable var20 = var10000;
         // $VF: monitorexit
         throw var20;
      }

      // $VF: monitorexit
      return var21;
   }
}
