package io.objectbox;

import io.objectbox.converter.PropertyConverter;
import io.objectbox.exception.DbException;
import io.objectbox.exception.DbExceptionListener;
import io.objectbox.exception.DbSchemaException;
import io.objectbox.internal.Feature;
import io.objectbox.internal.NativeLibraryLoader;
import io.objectbox.internal.ObjectBoxThreadPool;
import io.objectbox.reactive.SubscriptionBuilder;
import io.objectbox.sync.SyncClient;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.PrintStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import org.greenrobot.essentials.collections.LongHashMap;

public class BoxStore implements Closeable {
   public static final String JNI_VERSION = "3.5.0";
   private static final String VERSION = "3.5.0-2022-12-05";
   @Nullable
   private static Object context;
   private static BoxStore defaultStore;
   private static final Set<String> openFiles = new HashSet<>();
   private static volatile Thread openFilesCheckerThread;
   @Nullable
   private static Object relinker;
   final ThreadLocal<Transaction> activeTx;
   private final int[] allEntityTypeIds;
   private final Map<Class<?>, Box<?>> boxes;
   private final String canonicalPath;
   private final LongHashMap<Class<?>> classByEntityTypeId;
   private volatile boolean closed;
   volatile int commitCount;
   private final Map<Class<?>, String> dbNameByClass = new HashMap<>();
   final boolean debugRelations;
   final boolean debugTxRead;
   final boolean debugTxWrite;
   private final File directory;
   private final Map<Class<?>, Integer> entityTypeIdByClass = new HashMap<>();
   private final TxCallback<?> failedReadTxAttemptCallback;
   private final long handle;
   private int objectBrowserPort;
   private final ObjectClassPublisher objectClassPublisher;
   private final Map<Class<?>, EntityInfo<?>> propertiesByClass = new HashMap<>();
   private final int queryAttempts;
   @Nullable
   private SyncClient syncClient;
   private final ExecutorService threadPool;
   private final Set<Transaction> transactions;
   final Object txCommitCountLock;

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   BoxStore(BoxStoreBuilder var1) {
      this.classByEntityTypeId = new LongHashMap<>();
      this.boxes = new ConcurrentHashMap<>();
      this.transactions = Collections.newSetFromMap(new WeakHashMap<>());
      this.threadPool = new ObjectBoxThreadPool(this);
      this.activeTx = new ThreadLocal<>();
      this.txCommitCountLock = new Object();
      context = var1.context;
      relinker = var1.relinker;
      NativeLibraryLoader.ensureLoaded();
      File var9 = var1.directory;
      this.directory = var9;
      String var36 = getCanonicalPath(var9);
      this.canonicalPath = var36;
      verifyNotAlreadyOpen(var36);

      RuntimeException var10000;
      label144: {
         long var7;
         try {
            var7 = nativeCreateWithFlatOptions(var1.buildFlatStoreOptions(var36), var1.model);
            this.handle = var7;
         } catch (RuntimeException var27) {
            var10000 = var27;
            boolean var10001 = false;
            break label144;
         }

         label141:
         if (var7 != 0L) {
            int var2;
            try {
               var2 = var1.debugFlags;
            } catch (RuntimeException var25) {
               var10000 = var25;
               boolean var44 = false;
               break label141;
            }

            byte var3 = 0;
            if (var2 != 0) {
               boolean var6;
               if ((var2 & 1) != 0) {
                  var6 = true;
               } else {
                  var6 = false;
               }

               try {
                  this.debugTxRead = var6;
               } catch (RuntimeException var24) {
                  var10000 = var24;
                  boolean var45 = false;
                  break label141;
               }

               if ((var2 & 2) != 0) {
                  var6 = true;
               } else {
                  var6 = false;
               }

               try {
                  this.debugTxWrite = var6;
               } catch (RuntimeException var23) {
                  var10000 = var23;
                  boolean var46 = false;
                  break label141;
               }
            } else {
               try {
                  this.debugTxWrite = false;
                  this.debugTxRead = false;
               } catch (RuntimeException var22) {
                  var10000 = var22;
                  boolean var47 = false;
                  break label141;
               }
            }

            Iterator var11;
            try {
               this.debugRelations = var1.debugRelations;
               var11 = var1.entityInfoList.iterator();
            } catch (RuntimeException var18) {
               var10000 = var18;
               boolean var48 = false;
               break label141;
            }

            label123:
            while (true) {
               try {
                  if (!var11.hasNext()) {
                     break;
                  }

                  var37 = (EntityInfo)var11.next();
               } catch (RuntimeException var21) {
                  var10000 = var21;
                  boolean var49 = false;
                  break label141;
               }

               label151: {
                  int var4;
                  int var5;
                  Property[] var12;
                  try {
                     this.dbNameByClass.put(var37.getEntityClass(), var37.getDbName());
                     var4 = nativeRegisterEntityClass(this.handle, var37.getDbName(), var37.getEntityClass());
                     this.entityTypeIdByClass.put(var37.getEntityClass(), var4);
                     this.classByEntityTypeId.put((long)var4, var37.getEntityClass());
                     this.propertiesByClass.put(var37.getEntityClass(), var37);
                     var12 = var37.getAllProperties();
                     var5 = var12.length;
                  } catch (RuntimeException var20) {
                     var10000 = var20;
                     boolean var50 = false;
                     break label151;
                  }

                  var2 = 0;

                  Property var10;
                  while (true) {
                     if (var2 >= var5) {
                        continue label123;
                     }

                     var10 = var12[var2];

                     try {
                        if (var10.customType != null) {
                           if (var10.converterClass == null) {
                              break;
                           }

                           nativeRegisterCustomType(this.handle, var4, 0, var10.dbName, var10.converterClass, var10.customType);
                        }
                     } catch (RuntimeException var19) {
                        var10000 = var19;
                        boolean var51 = false;
                        break label151;
                     }

                     var2++;
                  }

                  try {
                     StringBuilder var29 = new StringBuilder();
                     var29.append("No converter class for custom type of ");
                     var29.append(var10);
                     RuntimeException var42 = new RuntimeException(var29.toString());
                     throw var42;
                  } catch (RuntimeException var14) {
                     var10000 = var14;
                     boolean var52 = false;
                  }
               }

               RuntimeException var41 = var10000;

               try {
                  StringBuilder var40 = new StringBuilder();
                  var40.append("Could not setup up entity ");
                  var40.append(var37.getEntityClass());
                  RuntimeException var28 = new RuntimeException(var40.toString(), var41);
                  throw var28;
               } catch (RuntimeException var13) {
                  var10000 = var13;
                  boolean var53 = false;
                  break label141;
               }
            }

            int var34;
            try {
               var34 = this.classByEntityTypeId.size();
               this.allEntityTypeIds = new int[var34];
               var38 = this.classByEntityTypeId.keys();
            } catch (RuntimeException var17) {
               var10000 = var17;
               boolean var54 = false;
               break label141;
            }

            for (int var33 = var3; var33 < var34; var33++) {
               try {
                  this.allEntityTypeIds[var33] = (int)var38[var33];
               } catch (RuntimeException var16) {
                  var10000 = var16;
                  boolean var55 = false;
                  break label141;
               }
            }

            try {
               ObjectClassPublisher var39 = new ObjectClassPublisher(this);
               this.objectClassPublisher = var39;
               this.failedReadTxAttemptCallback = var1.failedReadTxAttemptCallback;
               this.queryAttempts = Math.max(var1.queryAttempts, 1);
               return;
            } catch (RuntimeException var15) {
               var10000 = var15;
               boolean var56 = false;
            }
         } else {
            try {
               DbException var31 = new DbException("Could not create native store");
               throw var31;
            } catch (RuntimeException var26) {
               var10000 = var26;
               boolean var57 = false;
            }
         }
      }

      RuntimeException var30 = var10000;
      this.close();
      throw var30;
   }

   private void checkOpen() {
      if (this.closed) {
         throw new IllegalStateException("Store is closed");
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private void checkThreadTermination() {
      InterruptedException var10000;
      label32: {
         int var2;
         Thread[] var4;
         try {
            if (this.threadPool.awaitTermination(1L, TimeUnit.SECONDS)) {
               return;
            }

            int var1 = Thread.activeCount();
            System.err.println("Thread pool not terminated in time; printing stack traces...");
            var4 = new Thread[var1 + 2];
            var2 = Thread.enumerate(var4);
         } catch (InterruptedException var7) {
            var10000 = var7;
            boolean var10001 = false;
            break label32;
         }

         int var8 = 0;

         while (true) {
            if (var8 >= var2) {
               return;
            }

            try {
               PrintStream var9 = System.err;
               StringBuilder var5 = new StringBuilder();
               var5.append("Thread: ");
               var5.append(var4[var8].getName());
               var9.println(var5.toString());
               Thread.dumpStack();
            } catch (InterruptedException var6) {
               var10000 = var6;
               boolean var10 = false;
               break;
            }

            var8++;
         }
      }

      InterruptedException var3 = var10000;
      var3.printStackTrace();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static boolean clearDefaultStore() {
      Class<BoxStore> var1 = BoxStore.class;
      synchronized (var1){} // $VF: monitorenter 

      boolean var0;
      label63: {
         Throwable var10000;
         label62: {
            label61: {
               label60: {
                  try {
                     if (defaultStore != null) {
                        break label60;
                     }
                  } catch (Throwable var8) {
                     var10000 = var8;
                     boolean var10001 = false;
                     break label62;
                  }

                  var0 = false;
                  break label61;
               }

               var0 = true;
            }

            label54:
            try {
               defaultStore = null;
               break label63;
            } catch (Throwable var7) {
               var10000 = var7;
               boolean var9 = false;
               break label54;
            }
         }

         Throwable var2 = var10000;
         // $VF: monitorexit
         throw var2;
      }

      // $VF: monitorexit
      return var0;
   }

   public static boolean deleteAllFiles(File var0) {
      if (!var0.exists()) {
         return true;
      } else if (!isFileOpen(getCanonicalPath(var0))) {
         File[] var4 = var0.listFiles();
         if (var4 == null) {
            return false;
         } else {
            for (File var3 : var4) {
               if (!var3.delete() && var3.exists()) {
                  return false;
               }
            }

            return var0.delete();
         }
      } else {
         throw new IllegalStateException("Cannot delete files: store is still open");
      }
   }

   public static boolean deleteAllFiles(@Nullable File var0, @Nullable String var1) {
      return deleteAllFiles(BoxStoreBuilder.getDbDir(var0, var1));
   }

   public static boolean deleteAllFiles(Object var0, @Nullable String var1) {
      return deleteAllFiles(BoxStoreBuilder.getAndroidDbDir(var0, var1));
   }

   static String getCanonicalPath(File var0) {
      if (var0.exists()) {
         if (!var0.isDirectory()) {
            StringBuilder var1 = new StringBuilder();
            var1.append("Is not a directory: ");
            var1.append(var0.getAbsolutePath());
            throw new DbException(var1.toString());
         }
      } else if (!var0.mkdirs()) {
         StringBuilder var3 = new StringBuilder();
         var3.append("Could not create directory: ");
         var3.append(var0.getAbsolutePath());
         throw new DbException(var3.toString());
      }

      try {
         return var0.getCanonicalPath();
      } catch (IOException var2) {
         throw new DbException("Could not verify dir", var2);
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Nullable
   public static Object getContext() {
      Class<BoxStore> var0 = BoxStore.class;
      synchronized (var0){} // $VF: monitorenter 

      Object var1;
      try {
         var1 = context;
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static BoxStore getDefault() {
      Class<BoxStore> var0 = BoxStore.class;
      synchronized (var0){} // $VF: monitorenter 

      Throwable var10000;
      label56: {
         BoxStore var1;
         try {
            var1 = defaultStore;
         } catch (Throwable var7) {
            var10000 = var7;
            boolean var10001 = false;
            break label56;
         }

         if (var1 != null) {
            // $VF: monitorexit
            return var1;
         }

         label47:
         try {
            IllegalStateException var9 = new IllegalStateException("Please call buildDefault() before calling this method");
            throw var9;
         } catch (Throwable var6) {
            var10000 = var6;
            boolean var10 = false;
            break label47;
         }
      }

      Throwable var8 = var10000;
      // $VF: monitorexit
      throw var8;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Nullable
   public static Object getRelinker() {
      Class<BoxStore> var0 = BoxStore.class;
      synchronized (var0){} // $VF: monitorenter 

      Object var1;
      try {
         var1 = relinker;
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   public static String getVersion() {
      return "3.5.0-2022-12-05";
   }

   public static String getVersionNative() {
      NativeLibraryLoader.ensureLoaded();
      return nativeGetVersion();
   }

   public static boolean hasFeature(Feature var0) {
      try {
         NativeLibraryLoader.ensureLoaded();
         return nativeHasFeature(var0.id);
      } catch (UnsatisfiedLinkError var4) {
         PrintStream var5 = System.err;
         StringBuilder var3 = new StringBuilder();
         var3.append("Old JNI lib? ");
         var3.append(var4);
         var5.println(var3.toString());
         return false;
      }
   }

   public static boolean isDatabaseOpen(File var0) throws IOException {
      return isFileOpen(var0.getCanonicalPath());
   }

   public static boolean isDatabaseOpen(@Nullable File var0, @Nullable String var1) throws IOException {
      return isFileOpen(BoxStoreBuilder.getDbDir(var0, var1).getCanonicalPath());
   }

   public static boolean isDatabaseOpen(Object var0, @Nullable String var1) throws IOException {
      return isFileOpen(BoxStoreBuilder.getAndroidDbDir(var0, var1).getCanonicalPath());
   }

   static boolean isFileOpen(String param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: getstatic io/objectbox/BoxStore.openFiles Ljava/util/Set;
      // 03: astore 2
      // 04: aload 2
      // 05: monitorenter
      // 06: aload 2
      // 07: aload 0
      // 08: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 0d: ifne 14
      // 10: aload 2
      // 11: monitorexit
      // 12: bipush 0
      // 13: ireturn
      // 14: aload 2
      // 15: monitorexit
      // 16: getstatic io/objectbox/BoxStore.openFilesCheckerThread Ljava/lang/Thread;
      // 19: astore 2
      // 1a: aload 2
      // 1b: ifnull 2e
      // 1e: aload 2
      // 1f: invokevirtual java/lang/Thread.isAlive ()Z
      // 22: ifne 28
      // 25: goto 2e
      // 28: aload 0
      // 29: bipush 0
      // 2a: invokestatic io/objectbox/BoxStore.isFileOpenSync (Ljava/lang/String;Z)Z
      // 2d: ireturn
      // 2e: new java/lang/Thread
      // 31: dup
      // 32: new io/objectbox/BoxStore$$ExternalSyntheticLambda2
      // 35: dup
      // 36: aload 0
      // 37: invokespecial io/objectbox/BoxStore$$ExternalSyntheticLambda2.<init> (Ljava/lang/String;)V
      // 3a: invokespecial java/lang/Thread.<init> (Ljava/lang/Runnable;)V
      // 3d: astore 2
      // 3e: aload 2
      // 3f: bipush 1
      // 40: invokevirtual java/lang/Thread.setDaemon (Z)V
      // 43: aload 2
      // 44: putstatic io/objectbox/BoxStore.openFilesCheckerThread Ljava/lang/Thread;
      // 47: aload 2
      // 48: invokevirtual java/lang/Thread.start ()V
      // 4b: aload 2
      // 4c: ldc2_w 500
      // 4f: invokevirtual java/lang/Thread.join (J)V
      // 52: goto 5a
      // 55: astore 2
      // 56: aload 2
      // 57: invokevirtual java/lang/InterruptedException.printStackTrace ()V
      // 5a: getstatic io/objectbox/BoxStore.openFiles Ljava/util/Set;
      // 5d: astore 2
      // 5e: aload 2
      // 5f: monitorenter
      // 60: aload 2
      // 61: aload 0
      // 62: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 67: istore 1
      // 68: aload 2
      // 69: monitorexit
      // 6a: iload 1
      // 6b: ireturn
      // 6c: astore 0
      // 6d: aload 2
      // 6e: monitorexit
      // 6f: aload 0
      // 70: athrow
      // 71: astore 0
      // 72: aload 2
      // 73: monitorexit
      // 74: aload 0
      // 75: athrow
   }

   static boolean isFileOpenSync(String param0, boolean param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic io/objectbox/BoxStore.openFiles Ljava/util/Set;
      // 03: astore 3
      // 04: aload 3
      // 05: monitorenter
      // 06: bipush 0
      // 07: istore 2
      // 08: iload 2
      // 09: bipush 5
      // 0a: if_icmpge 4e
      // 0d: getstatic io/objectbox/BoxStore.openFiles Ljava/util/Set;
      // 10: astore 4
      // 12: aload 4
      // 14: aload 0
      // 15: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 1a: ifeq 4e
      // 1d: iinc 2 1
      // 20: invokestatic java/lang/System.gc ()V
      // 23: iload 1
      // 24: ifeq 2f
      // 27: iload 2
      // 28: bipush 1
      // 29: if_icmple 2f
      // 2c: invokestatic java/lang/System.runFinalization ()V
      // 2f: invokestatic java/lang/System.gc ()V
      // 32: iload 1
      // 33: ifeq 3e
      // 36: iload 2
      // 37: bipush 1
      // 38: if_icmple 3e
      // 3b: invokestatic java/lang/System.runFinalization ()V
      // 3e: aload 4
      // 40: ldc2_w 100
      // 43: invokevirtual java/lang/Object.wait (J)V
      // 46: goto 08
      // 49: astore 4
      // 4b: goto 08
      // 4e: getstatic io/objectbox/BoxStore.openFiles Ljava/util/Set;
      // 51: aload 0
      // 52: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 57: istore 1
      // 58: aload 3
      // 59: monitorexit
      // 5a: iload 1
      // 5b: ireturn
      // 5c: astore 0
      // 5d: aload 3
      // 5e: monitorexit
      // 5f: aload 0
      // 60: athrow
   }

   public static boolean isObjectBrowserAvailable() {
      return hasFeature(Feature.ADMIN);
   }

   public static boolean isSyncAvailable() {
      return hasFeature(Feature.SYNC);
   }

   public static boolean isSyncServerAvailable() {
      return hasFeature(Feature.SYNC_SERVER);
   }

   static native long nativeBeginReadTx(long var0);

   static native long nativeBeginTx(long var0);

   static native int nativeCleanStaleReadTransactions(long var0);

   static native long nativeCreateWithFlatOptions(byte[] var0, byte[] var1);

   static native void nativeDelete(long var0);

   static native String nativeDiagnose(long var0);

   static native void nativeDropAllData(long var0);

   static native String nativeGetVersion();

   static native long nativeGloballyActiveEntityTypes();

   private static native boolean nativeHasFeature(int var0);

   static native boolean nativeIsObjectBrowserAvailable();

   static native boolean nativeIsReadOnly(long var0);

   static native void nativeRegisterCustomType(long var0, int var2, int var3, String var4, Class<? extends PropertyConverter> var5, Class<?> var6);

   static native int nativeRegisterEntityClass(long var0, String var2, Class<?> var3);

   static native void nativeSetDbExceptionListener(long var0, @Nullable DbExceptionListener var2);

   static native void nativeSetDebugFlags(long var0, int var2);

   private native String nativeStartObjectBrowser(long var1, @Nullable String var3, int var4);

   private native boolean nativeStopObjectBrowser(long var1);

   static native long nativeSysProcMeminfoKb(String var0);

   static native long nativeSysProcStatusKb(String var0);

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static void setDefault(BoxStore var0) {
      Class<BoxStore> var1 = BoxStore.class;
      synchronized (var1) {
         if (defaultStore != null) {
            IllegalStateException var3 = new IllegalStateException("Default store was already built before. ");
            throw var3;
         }

         defaultStore = var0;
      }

      // $VF: monitorexit
   }

   public static long sysProcMeminfoKb(String var0) {
      return nativeSysProcMeminfoKb(var0);
   }

   public static long sysProcStatusKb(String var0) {
      return nativeSysProcStatusKb(var0);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static void verifyNotAlreadyOpen(String var0) {
      Set var1 = openFiles;
      synchronized (var1){} // $VF: monitorenter 

      Throwable var10000;
      label92: {
         try {
            isFileOpen(var0);
            if (var1.add(var0)) {
               // $VF: monitorexit
               return;
            }
         } catch (Throwable var15) {
            var10000 = var15;
            boolean var10001 = false;
            break label92;
         }

         label86:
         try {
            StringBuilder var3 = new StringBuilder();
            var3.append("Another BoxStore is still open for this directory: ");
            var3.append(var0);
            var3.append(". Hint: for most apps it's recommended to keep a BoxStore for the app's life time.");
            DbException var2 = new DbException(var3.toString());
            throw var2;
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var17 = false;
            break label86;
         }
      }

      while (true) {
         Throwable var16 = var10000;

         try {
            // $VF: monitorexit
            throw var16;
         } catch (Throwable var13) {
            var10000 = var13;
            boolean var18 = false;
            continue;
         }
      }
   }

   private void verifyObjectBrowserNotRunning() {
      if (this.objectBrowserPort != 0) {
         StringBuilder var1 = new StringBuilder();
         var1.append("ObjectBrowser is already running at port ");
         var1.append(this.objectBrowserPort);
         throw new DbException(var1.toString());
      }
   }

   public Transaction beginReadTx() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: invokespecial io/objectbox/BoxStore.checkOpen ()V
      // 04: aload 0
      // 05: getfield io/objectbox/BoxStore.commitCount I
      // 08: istore 1
      // 09: aload 0
      // 0a: getfield io/objectbox/BoxStore.debugTxRead Z
      // 0d: ifeq 38
      // 10: getstatic java/lang/System.out Ljava/io/PrintStream;
      // 13: astore 4
      // 15: new java/lang/StringBuilder
      // 18: dup
      // 19: invokespecial java/lang/StringBuilder.<init> ()V
      // 1c: astore 5
      // 1e: aload 5
      // 20: ldc_w "Begin read TX with commit count "
      // 23: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 26: pop
      // 27: aload 5
      // 29: iload 1
      // 2a: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 2d: pop
      // 2e: aload 4
      // 30: aload 5
      // 32: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 35: invokevirtual java/io/PrintStream.println (Ljava/lang/String;)V
      // 38: aload 0
      // 39: getfield io/objectbox/BoxStore.handle J
      // 3c: invokestatic io/objectbox/BoxStore.nativeBeginReadTx (J)J
      // 3f: lstore 2
      // 40: lload 2
      // 41: lconst_0
      // 42: lcmp
      // 43: ifeq 75
      // 46: new io/objectbox/Transaction
      // 49: dup
      // 4a: aload 0
      // 4b: lload 2
      // 4c: iload 1
      // 4d: invokespecial io/objectbox/Transaction.<init> (Lio/objectbox/BoxStore;JI)V
      // 50: astore 5
      // 52: aload 0
      // 53: getfield io/objectbox/BoxStore.transactions Ljava/util/Set;
      // 56: astore 4
      // 58: aload 4
      // 5a: monitorenter
      // 5b: aload 0
      // 5c: getfield io/objectbox/BoxStore.transactions Ljava/util/Set;
      // 5f: aload 5
      // 61: invokeinterface java/util/Set.add (Ljava/lang/Object;)Z 2
      // 66: pop
      // 67: aload 4
      // 69: monitorexit
      // 6a: aload 5
      // 6c: areturn
      // 6d: astore 5
      // 6f: aload 4
      // 71: monitorexit
      // 72: aload 5
      // 74: athrow
      // 75: new io/objectbox/exception/DbException
      // 78: dup
      // 79: ldc_w "Could not create native read transaction"
      // 7c: invokespecial io/objectbox/exception/DbException.<init> (Ljava/lang/String;)V
      // 7f: athrow
   }

   public Transaction beginTx() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: invokespecial io/objectbox/BoxStore.checkOpen ()V
      // 04: aload 0
      // 05: getfield io/objectbox/BoxStore.commitCount I
      // 08: istore 1
      // 09: aload 0
      // 0a: getfield io/objectbox/BoxStore.debugTxWrite Z
      // 0d: ifeq 38
      // 10: getstatic java/lang/System.out Ljava/io/PrintStream;
      // 13: astore 4
      // 15: new java/lang/StringBuilder
      // 18: dup
      // 19: invokespecial java/lang/StringBuilder.<init> ()V
      // 1c: astore 5
      // 1e: aload 5
      // 20: ldc_w "Begin TX with commit count "
      // 23: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 26: pop
      // 27: aload 5
      // 29: iload 1
      // 2a: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 2d: pop
      // 2e: aload 4
      // 30: aload 5
      // 32: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 35: invokevirtual java/io/PrintStream.println (Ljava/lang/String;)V
      // 38: aload 0
      // 39: getfield io/objectbox/BoxStore.handle J
      // 3c: invokestatic io/objectbox/BoxStore.nativeBeginTx (J)J
      // 3f: lstore 2
      // 40: lload 2
      // 41: lconst_0
      // 42: lcmp
      // 43: ifeq 75
      // 46: new io/objectbox/Transaction
      // 49: dup
      // 4a: aload 0
      // 4b: lload 2
      // 4c: iload 1
      // 4d: invokespecial io/objectbox/Transaction.<init> (Lio/objectbox/BoxStore;JI)V
      // 50: astore 5
      // 52: aload 0
      // 53: getfield io/objectbox/BoxStore.transactions Ljava/util/Set;
      // 56: astore 4
      // 58: aload 4
      // 5a: monitorenter
      // 5b: aload 0
      // 5c: getfield io/objectbox/BoxStore.transactions Ljava/util/Set;
      // 5f: aload 5
      // 61: invokeinterface java/util/Set.add (Ljava/lang/Object;)Z 2
      // 66: pop
      // 67: aload 4
      // 69: monitorexit
      // 6a: aload 5
      // 6c: areturn
      // 6d: astore 5
      // 6f: aload 4
      // 71: monitorexit
      // 72: aload 5
      // 74: athrow
      // 75: new io/objectbox/exception/DbException
      // 78: dup
      // 79: ldc_w "Could not create native transaction"
      // 7c: invokespecial io/objectbox/exception/DbException.<init> (Ljava/lang/String;)V
      // 7f: athrow
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public <T> Box<T> boxFor(Class<T> var1) {
      Box var3 = this.boxes.get(var1);
      if (var3 != null) {
         return var3;
      } else if (!this.dbNameByClass.containsKey(var1)) {
         StringBuilder var26 = new StringBuilder();
         var26.append(var1);
         var26.append(" is not a known entity. Please add it and trigger generation again.");
         throw new IllegalArgumentException(var26.toString());
      } else {
         Map var4 = this.boxes;
         synchronized (var4){} // $VF: monitorenter 

         Throwable var10000;
         label172: {
            try {
               var3 = this.boxes.get(var1);
            } catch (Throwable var24) {
               var10000 = var24;
               boolean var10001 = false;
               break label172;
            }

            Box var2 = var3;
            if (var3 == null) {
               try {
                  var2 = new Box(this, var1);
                  this.boxes.put(var1, var2);
               } catch (Throwable var23) {
                  var10000 = var23;
                  boolean var28 = false;
                  break label172;
               }
            }

            label158:
            try {
               // $VF: monitorexit
               return var2;
            } catch (Throwable var22) {
               var10000 = var22;
               boolean var29 = false;
               break label158;
            }
         }

         while (true) {
            Throwable var25 = var10000;

            try {
               // $VF: monitorexit
               throw var25;
            } catch (Throwable var21) {
               var10000 = var21;
               boolean var30 = false;
               continue;
            }
         }
      }
   }

   public <T> T callInReadTx(Callable<T> var1) {
      if (this.activeTx.get() == null) {
         Transaction var2 = this.beginReadTx();
         this.activeTx.set(var2);

         Object var13;
         try {
            var13 = var1.call();
         } catch (RuntimeException var8) {
            throw var8;
         } catch (Exception var9) {
            var13 = new RuntimeException("Callable threw exception", var9);
            throw var13;
         } finally {
            this.activeTx.remove();
            Iterator var12 = this.boxes.values().iterator();

            while (var12.hasNext()) {
               ((Box)var12.next()).readTxFinished(var2);
            }

            var2.close();
         }

         return (T)var13;
      } else {
         try {
            return (T)var1.call();
         } catch (Exception var10) {
            throw new RuntimeException("Callable threw exception", var10);
         }
      }
   }

   public <T> T callInReadTxWithRetry(Callable<T> var1, int var2, int var3, boolean var4) {
      byte var5 = 1;
      if (var2 == 1) {
         return this.callInReadTx(var1);
      } else if (var2 < 1) {
         StringBuilder var15 = new StringBuilder();
         var15.append("Illegal value of attempts: ");
         var15.append(var2);
         throw new IllegalArgumentException(var15.toString());
      } else {
         long var6 = (long)var3;
         DbException var8 = null;

         for (int var16 = var5; var16 <= var2; var16++) {
            try {
               return this.callInReadTx(var1);
            } catch (DbException var14) {
               var8 = var14;
               String var9 = this.diagnose();
               StringBuilder var10 = new StringBuilder();
               var10.append(var16);
               var10.append(" of ");
               var10.append(var2);
               var10.append(" attempts of calling a read TX failed:");
               String var11 = var10.toString();
               if (var4) {
                  System.err.println(var11);
                  var14.printStackTrace();
                  System.err.println(var9);
                  System.err.flush();
                  System.gc();
                  System.runFinalization();
                  this.cleanStaleReadTransactions();
               }

               TxCallback var17 = this.failedReadTxAttemptCallback;
               if (var17 != null) {
                  StringBuilder var12 = new StringBuilder();
                  var12.append(var11);
                  var12.append(" \n");
                  var12.append(var9);
                  var17.txFinished(null, new DbException(var12.toString(), var14));
               }

               try {
                  Thread.sleep(var6);
               } catch (InterruptedException var13) {
                  var13.printStackTrace();
                  throw var14;
               }

               var6 *= 2L;
            }
         }

         throw var8;
      }
   }

   public <R> R callInTx(Callable<R> var1) throws Exception {
      Transaction var2 = this.activeTx.get();
      if (var2 == null) {
         var2 = this.beginTx();
         this.activeTx.set(var2);

         try {
            var5 = var1.call();
            var2.commit();
         } finally {
            this.activeTx.remove();
            var2.close();
         }

         return (R)var5;
      } else if (!var2.isReadOnly()) {
         return (R)var1.call();
      } else {
         throw new IllegalStateException("Cannot start a transaction while a read only transaction is active");
      }
   }

   public <R> void callInTxAsync(Callable<R> var1, @Nullable TxCallback<R> var2) {
      this.threadPool.submit(new BoxStore$$ExternalSyntheticLambda1(this, var1, var2));
   }

   public <R> R callInTxNoException(Callable<R> var1) {
      try {
         return this.callInTx(var1);
      } catch (Exception var2) {
         throw new RuntimeException(var2);
      }
   }

   public int cleanStaleReadTransactions() {
      this.checkOpen();
      return nativeCleanStaleReadTransactions(this.handle);
   }

   @Override
   public void close() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: monitorenter
      // 02: aload 0
      // 03: getfield io/objectbox/BoxStore.closed Z
      // 06: istore 2
      // 07: aload 0
      // 08: getfield io/objectbox/BoxStore.closed Z
      // 0b: ifne 8f
      // 0e: aload 0
      // 0f: getfield io/objectbox/BoxStore.objectBrowserPort I
      // 12: istore 1
      // 13: iload 1
      // 14: ifeq 26
      // 17: aload 0
      // 18: invokevirtual io/objectbox/BoxStore.stopObjectBrowser ()Z
      // 1b: pop
      // 1c: goto 26
      // 1f: astore 5
      // 21: aload 5
      // 23: invokevirtual java/lang/Throwable.printStackTrace ()V
      // 26: aload 0
      // 27: bipush 1
      // 28: putfield io/objectbox/BoxStore.closed Z
      // 2b: aload 0
      // 2c: getfield io/objectbox/BoxStore.transactions Ljava/util/Set;
      // 2f: astore 5
      // 31: aload 5
      // 33: monitorenter
      // 34: new java/util/ArrayList
      // 37: astore 6
      // 39: aload 6
      // 3b: aload 0
      // 3c: getfield io/objectbox/BoxStore.transactions Ljava/util/Set;
      // 3f: invokespecial java/util/ArrayList.<init> (Ljava/util/Collection;)V
      // 42: aload 5
      // 44: monitorexit
      // 45: aload 6
      // 47: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 4c: astore 5
      // 4e: aload 5
      // 50: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 55: ifeq 68
      // 58: aload 5
      // 5a: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 5f: checkcast io/objectbox/Transaction
      // 62: invokevirtual io/objectbox/Transaction.close ()V
      // 65: goto 4e
      // 68: aload 0
      // 69: getfield io/objectbox/BoxStore.handle J
      // 6c: lstore 3
      // 6d: lload 3
      // 6e: lconst_0
      // 6f: lcmp
      // 70: ifeq 77
      // 73: lload 3
      // 74: invokestatic io/objectbox/BoxStore.nativeDelete (J)V
      // 77: aload 0
      // 78: getfield io/objectbox/BoxStore.threadPool Ljava/util/concurrent/ExecutorService;
      // 7b: invokeinterface java/util/concurrent/ExecutorService.shutdown ()V 1
      // 80: aload 0
      // 81: invokespecial io/objectbox/BoxStore.checkThreadTermination ()V
      // 84: goto 8f
      // 87: astore 6
      // 89: aload 5
      // 8b: monitorexit
      // 8c: aload 6
      // 8e: athrow
      // 8f: aload 0
      // 90: monitorexit
      // 91: iload 2
      // 92: ifne bc
      // 95: getstatic io/objectbox/BoxStore.openFiles Ljava/util/Set;
      // 98: astore 5
      // 9a: aload 5
      // 9c: monitorenter
      // 9d: aload 5
      // 9f: aload 0
      // a0: getfield io/objectbox/BoxStore.canonicalPath Ljava/lang/String;
      // a3: invokeinterface java/util/Set.remove (Ljava/lang/Object;)Z 2
      // a8: pop
      // a9: aload 5
      // ab: invokevirtual java/lang/Object.notifyAll ()V
      // ae: aload 5
      // b0: monitorexit
      // b1: goto bc
      // b4: astore 6
      // b6: aload 5
      // b8: monitorexit
      // b9: aload 6
      // bb: athrow
      // bc: return
      // bd: astore 5
      // bf: aload 0
      // c0: monitorexit
      // c1: aload 5
      // c3: athrow
   }

   public void closeThreadResources() {
      Iterator var1 = this.boxes.values().iterator();

      while (var1.hasNext()) {
         ((Box)var1.next()).closeThreadResources();
      }
   }

   public boolean deleteAllFiles() {
      if (this.closed) {
         return deleteAllFiles(this.directory);
      } else {
         throw new IllegalStateException("Store must be closed");
      }
   }

   public String diagnose() {
      this.checkOpen();
      return nativeDiagnose(this.handle);
   }

   @Override
   protected void finalize() throws Throwable {
      this.close();
      super.finalize();
   }

   public Collection<Class<?>> getAllEntityClasses() {
      return this.dbNameByClass.keySet();
   }

   int[] getAllEntityTypeIds() {
      return this.allEntityTypeIds;
   }

   String getDbName(Class<?> var1) {
      return this.dbNameByClass.get(var1);
   }

   Class<?> getEntityClassOrThrow(int var1) {
      Class var2 = this.classByEntityTypeId.get((long)var1);
      if (var2 != null) {
         return var2;
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("No entity registered for type ID ");
         var3.append(var1);
         throw new DbSchemaException(var3.toString());
      }
   }

   <T> EntityInfo<T> getEntityInfo(Class<T> var1) {
      return (EntityInfo<T>)this.propertiesByClass.get(var1);
   }

   Integer getEntityTypeId(Class<?> var1) {
      return this.entityTypeIdByClass.get(var1);
   }

   public int getEntityTypeIdOrThrow(Class<?> var1) {
      Integer var2 = this.entityTypeIdByClass.get(var1);
      if (var2 != null) {
         return var2;
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("No entity registered for ");
         var3.append(var1);
         throw new DbSchemaException(var3.toString());
      }
   }

   public long getNativeStore() {
      this.checkOpen();
      return this.handle;
   }

   public int getObjectBrowserPort() {
      return this.objectBrowserPort;
   }

   @Nullable
   public SyncClient getSyncClient() {
      return this.syncClient;
   }

   public TxCallback<?> internalFailedReadTxAttemptCallback() {
      return this.failedReadTxAttemptCallback;
   }

   long internalHandle() {
      return this.handle;
   }

   public int internalQueryAttempts() {
      return this.queryAttempts;
   }

   public Future<?> internalScheduleThread(Runnable var1) {
      return this.threadPool.submit(var1);
   }

   public ExecutorService internalThreadPool() {
      return this.threadPool;
   }

   public boolean isClosed() {
      return this.closed;
   }

   public boolean isDebugRelations() {
      return this.debugRelations;
   }

   public boolean isObjectBrowserRunning() {
      boolean var1;
      if (this.objectBrowserPort != 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isReadOnly() {
      this.checkOpen();
      return nativeIsReadOnly(this.handle);
   }

   native long nativePanicModeRemoveAllObjects(long var1, int var3);

   native long nativeSizeOnDisk(long var1);

   native long nativeValidate(long var1, long var3, boolean var5);

   long panicModeRemoveAllObjects(int var1) {
      this.checkOpen();
      return this.nativePanicModeRemoveAllObjects(this.handle, var1);
   }

   public void removeAllObjects() {
      this.checkOpen();
      nativeDropAllData(this.handle);
   }

   public void runInReadTx(Runnable var1) {
      if (this.activeTx.get() == null) {
         Transaction var2 = this.beginReadTx();
         this.activeTx.set(var2);

         try {
            var1.run();
         } finally {
            this.activeTx.remove();
            Iterator var3 = this.boxes.values().iterator();

            while (var3.hasNext()) {
               ((Box)var3.next()).readTxFinished(var2);
            }

            var2.close();
         }
      } else {
         var1.run();
      }
   }

   public void runInTx(Runnable var1) {
      Transaction var2 = this.activeTx.get();
      if (var2 == null) {
         var2 = this.beginTx();
         this.activeTx.set(var2);

         try {
            var1.run();
            var2.commit();
         } finally {
            this.activeTx.remove();
            var2.close();
         }
      } else {
         if (var2.isReadOnly()) {
            throw new IllegalStateException("Cannot start a transaction while a read only transaction is active");
         }

         var1.run();
      }
   }

   public void runInTxAsync(Runnable var1, @Nullable TxCallback<Void> var2) {
      this.threadPool.submit(new BoxStore$$ExternalSyntheticLambda0(this, var1, var2));
   }

   public void setDbExceptionListener(@Nullable DbExceptionListener var1) {
      this.checkOpen();
      nativeSetDbExceptionListener(this.handle, var1);
   }

   void setDebugFlags(int var1) {
      this.checkOpen();
      nativeSetDebugFlags(this.handle, var1);
   }

   void setSyncClient(@Nullable SyncClient var1) {
      this.syncClient = var1;
   }

   public long sizeOnDisk() {
      this.checkOpen();
      return this.nativeSizeOnDisk(this.handle);
   }

   @Nullable
   public String startObjectBrowser() {
      this.verifyObjectBrowserNotRunning();

      for (int var1 = 8090; var1 < 8100; var1++) {
         String var2;
         try {
            var2 = this.startObjectBrowser(var1);
         } catch (DbException var3) {
            if (var3.getMessage() != null && var3.getMessage().contains("port")) {
               continue;
            }

            throw var3;
         }

         if (var2 != null) {
            return var2;
         }
      }

      return null;
   }

   @Nullable
   public String startObjectBrowser(int var1) {
      this.verifyObjectBrowserNotRunning();
      this.checkOpen();
      String var2 = this.nativeStartObjectBrowser(this.handle, null, var1);
      if (var2 != null) {
         this.objectBrowserPort = var1;
      }

      return var2;
   }

   @Nullable
   public String startObjectBrowser(String var1) {
      this.verifyObjectBrowserNotRunning();
      this.checkOpen();

      int var2;
      try {
         URL var7 = new URL(var1);
         var2 = var7.getPort();
      } catch (MalformedURLException var5) {
         StringBuilder var3 = new StringBuilder();
         var3.append("Can not start Object Browser at ");
         var3.append(var1);
         throw new RuntimeException(var3.toString(), var5);
      }

      var1 = this.nativeStartObjectBrowser(this.handle, var1, 0);
      if (var1 != null) {
         this.objectBrowserPort = var2;
      }

      return var1;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean stopObjectBrowser() {
      boolean var1;
      synchronized (this) {
         if (this.objectBrowserPort == 0) {
            IllegalStateException var2 = new IllegalStateException("ObjectBrowser has not been started before");
            throw var2;
         }

         this.objectBrowserPort = 0;
         this.checkOpen();
         var1 = this.nativeStopObjectBrowser(this.handle);
      }

      // $VF: monitorexit
      return var1;
   }

   public SubscriptionBuilder<Class> subscribe() {
      this.checkOpen();
      return new SubscriptionBuilder<>(this.objectClassPublisher, null);
   }

   public <T> SubscriptionBuilder<Class<T>> subscribe(Class<T> var1) {
      this.checkOpen();
      return new SubscriptionBuilder<>(this.objectClassPublisher, var1);
   }

   void txCommitted(Transaction param1, @Nullable int[] param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield io/objectbox/BoxStore.txCommitCountLock Ljava/lang/Object;
      // 04: astore 4
      // 06: aload 4
      // 08: monitorenter
      // 09: aload 0
      // 0a: aload 0
      // 0b: getfield io/objectbox/BoxStore.commitCount I
      // 0e: bipush 1
      // 0f: iadd
      // 10: putfield io/objectbox/BoxStore.commitCount I
      // 13: aload 0
      // 14: getfield io/objectbox/BoxStore.debugTxWrite Z
      // 17: ifeq 62
      // 1a: getstatic java/lang/System.out Ljava/io/PrintStream;
      // 1d: astore 5
      // 1f: new java/lang/StringBuilder
      // 22: astore 6
      // 24: aload 6
      // 26: invokespecial java/lang/StringBuilder.<init> ()V
      // 29: aload 6
      // 2b: ldc_w "TX committed. New commit count: "
      // 2e: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 31: pop
      // 32: aload 6
      // 34: aload 0
      // 35: getfield io/objectbox/BoxStore.commitCount I
      // 38: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 3b: pop
      // 3c: aload 6
      // 3e: ldc_w ", entity types affected: "
      // 41: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 44: pop
      // 45: aload 2
      // 46: ifnull 4f
      // 49: aload 2
      // 4a: arraylength
      // 4b: istore 3
      // 4c: goto 51
      // 4f: bipush 0
      // 50: istore 3
      // 51: aload 6
      // 53: iload 3
      // 54: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 57: pop
      // 58: aload 5
      // 5a: aload 6
      // 5c: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 5f: invokevirtual java/io/PrintStream.println (Ljava/lang/String;)V
      // 62: aload 4
      // 64: monitorexit
      // 65: aload 0
      // 66: getfield io/objectbox/BoxStore.boxes Ljava/util/Map;
      // 69: invokeinterface java/util/Map.values ()Ljava/util/Collection; 1
      // 6e: invokeinterface java/util/Collection.iterator ()Ljava/util/Iterator; 1
      // 73: astore 4
      // 75: aload 4
      // 77: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 7c: ifeq 90
      // 7f: aload 4
      // 81: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 86: checkcast io/objectbox/Box
      // 89: aload 1
      // 8a: invokevirtual io/objectbox/Box.txCommitted (Lio/objectbox/Transaction;)V
      // 8d: goto 75
      // 90: aload 2
      // 91: ifnull 9c
      // 94: aload 0
      // 95: getfield io/objectbox/BoxStore.objectClassPublisher Lio/objectbox/ObjectClassPublisher;
      // 98: aload 2
      // 99: invokevirtual io/objectbox/ObjectClassPublisher.publish ([I)V
      // 9c: return
      // 9d: astore 1
      // 9e: aload 4
      // a0: monitorexit
      // a1: aload 1
      // a2: athrow
   }

   public void unregisterTransaction(Transaction param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield io/objectbox/BoxStore.transactions Ljava/util/Set;
      // 04: astore 2
      // 05: aload 2
      // 06: monitorenter
      // 07: aload 0
      // 08: getfield io/objectbox/BoxStore.transactions Ljava/util/Set;
      // 0b: aload 1
      // 0c: invokeinterface java/util/Set.remove (Ljava/lang/Object;)Z 2
      // 11: pop
      // 12: aload 2
      // 13: monitorexit
      // 14: return
      // 15: astore 1
      // 16: aload 2
      // 17: monitorexit
      // 18: aload 1
      // 19: athrow
   }

   public long validate(long var1, boolean var3) {
      if (var1 >= 0L) {
         this.checkOpen();
         return this.nativeValidate(this.handle, var1, var3);
      } else {
         throw new IllegalArgumentException("pageLimit must be zero or positive");
      }
   }
}
