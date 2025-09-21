package com.bumptech.glide.load.engine;

import androidx.core.util.Pools;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.executor.GlideExecutor;
import com.bumptech.glide.request.ResourceCallback;
import com.bumptech.glide.util.Executors;
import com.bumptech.glide.util.Preconditions;
import com.bumptech.glide.util.pool.FactoryPools;
import com.bumptech.glide.util.pool.StateVerifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

class EngineJob<R> implements DecodeJob.Callback<R>, FactoryPools.Poolable {
   private static final EngineJob.EngineResourceFactory DEFAULT_FACTORY = new EngineJob.EngineResourceFactory();
   private final GlideExecutor animationExecutor;
   final EngineJob.ResourceCallbacksAndExecutors cbs = new EngineJob.ResourceCallbacksAndExecutors();
   DataSource dataSource;
   private DecodeJob<R> decodeJob;
   private final GlideExecutor diskCacheExecutor;
   private final EngineJobListener engineJobListener;
   EngineResource<?> engineResource;
   private final EngineJob.EngineResourceFactory engineResourceFactory;
   GlideException exception;
   private boolean hasLoadFailed;
   private boolean hasResource;
   private boolean isCacheable;
   private volatile boolean isCancelled;
   private boolean isLoadedFromAlternateCacheKey;
   private Key key;
   private boolean onlyRetrieveFromCache;
   private final AtomicInteger pendingCallbacks;
   private final Pools.Pool<EngineJob<?>> pool;
   private Resource<?> resource;
   private final EngineResource.ResourceListener resourceListener;
   private final GlideExecutor sourceExecutor;
   private final GlideExecutor sourceUnlimitedExecutor;
   private final StateVerifier stateVerifier = StateVerifier.newInstance();
   private boolean useAnimationPool;
   private boolean useUnlimitedSourceGeneratorPool;

   EngineJob(
      GlideExecutor var1,
      GlideExecutor var2,
      GlideExecutor var3,
      GlideExecutor var4,
      EngineJobListener var5,
      EngineResource.ResourceListener var6,
      Pools.Pool<EngineJob<?>> var7
   ) {
      this(var1, var2, var3, var4, var5, var6, var7, DEFAULT_FACTORY);
   }

   EngineJob(
      GlideExecutor var1,
      GlideExecutor var2,
      GlideExecutor var3,
      GlideExecutor var4,
      EngineJobListener var5,
      EngineResource.ResourceListener var6,
      Pools.Pool<EngineJob<?>> var7,
      EngineJob.EngineResourceFactory var8
   ) {
      this.pendingCallbacks = new AtomicInteger();
      this.diskCacheExecutor = var1;
      this.sourceExecutor = var2;
      this.sourceUnlimitedExecutor = var3;
      this.animationExecutor = var4;
      this.engineJobListener = var5;
      this.resourceListener = var6;
      this.pool = var7;
      this.engineResourceFactory = var8;
   }

   private GlideExecutor getActiveSourceExecutor() {
      GlideExecutor var1;
      if (this.useUnlimitedSourceGeneratorPool) {
         var1 = this.sourceUnlimitedExecutor;
      } else if (this.useAnimationPool) {
         var1 = this.animationExecutor;
      } else {
         var1 = this.sourceExecutor;
      }

      return var1;
   }

   private boolean isDone() {
      boolean var1;
      if (!this.hasLoadFailed && !this.hasResource && !this.isCancelled) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void release() {
      synchronized (this) {
         if (this.key == null) {
            IllegalArgumentException var1 = new IllegalArgumentException();
            throw var1;
         }

         this.cbs.clear();
         this.key = null;
         this.engineResource = null;
         this.resource = null;
         this.hasLoadFailed = false;
         this.isCancelled = false;
         this.hasResource = false;
         this.isLoadedFromAlternateCacheKey = false;
         this.decodeJob.release(false);
         this.decodeJob = null;
         this.exception = null;
         this.dataSource = null;
         this.pool.release(this);
      }

      // $VF: monitorexit
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   void addCallback(ResourceCallback var1, Executor var2) {
      synchronized (this){} // $VF: monitorenter 

      label195: {
         Throwable var10000;
         label194: {
            boolean var4;
            try {
               this.stateVerifier.throwIfRecycled();
               this.cbs.add(var1, var2);
               var4 = this.hasResource;
            } catch (Throwable var35) {
               var10000 = var35;
               boolean var10001 = false;
               break label194;
            }

            boolean var3 = true;
            if (var4) {
               label177:
               try {
                  this.incrementPendingCallbacks(1);
                  EngineJob.CallResourceReady var5 = new EngineJob.CallResourceReady(this, var1);
                  var2.execute(var5);
               } catch (Throwable var31) {
                  var10000 = var31;
                  boolean var38 = false;
                  break label177;
               }
            } else {
               label200: {
                  try {
                     if (this.hasLoadFailed) {
                        this.incrementPendingCallbacks(1);
                        EngineJob.CallLoadFailed var37 = new EngineJob.CallLoadFailed(this, var1);
                        var2.execute(var37);
                        break label195;
                     }
                  } catch (Throwable var34) {
                     var10000 = var34;
                     boolean var39 = false;
                     break label200;
                  }

                  label185: {
                     try {
                        if (!this.isCancelled) {
                           break label185;
                        }
                     } catch (Throwable var33) {
                        var10000 = var33;
                        boolean var40 = false;
                        break label200;
                     }

                     var3 = false;
                  }

                  label179:
                  try {
                     Preconditions.checkArgument(var3, "Cannot add callbacks to a cancelled EngineJob");
                  } catch (Throwable var32) {
                     var10000 = var32;
                     boolean var41 = false;
                     break label179;
                  }
               }
            }
            break label195;
         }

         Throwable var36 = var10000;
         // $VF: monitorexit
         throw var36;
      }

      // $VF: monitorexit
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   void callCallbackOnLoadFailed(ResourceCallback var1) {
      try {
         var1.onLoadFailed(this.exception);
      } catch (Throwable var3) {
         throw new CallbackException(var3);
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   void callCallbackOnResourceReady(ResourceCallback var1) {
      try {
         var1.onResourceReady(this.engineResource, this.dataSource, this.isLoadedFromAlternateCacheKey);
      } catch (Throwable var3) {
         throw new CallbackException(var3);
      }
   }

   void cancel() {
      if (!this.isDone()) {
         this.isCancelled = true;
         this.decodeJob.cancel();
         this.engineJobListener.onEngineJobCancelled(this, this.key);
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   void decrementPendingCallbacks() {
      synchronized (this){} // $VF: monitorenter 

      EngineResource var3;
      label219: {
         Throwable var10000;
         label220: {
            int var1;
            try {
               this.stateVerifier.throwIfRecycled();
               Preconditions.checkArgument(this.isDone(), "Not yet complete!");
               var1 = this.pendingCallbacks.decrementAndGet();
            } catch (Throwable var33) {
               var10000 = var33;
               boolean var10001 = false;
               break label220;
            }

            boolean var2;
            if (var1 >= 0) {
               var2 = true;
            } else {
               var2 = false;
            }

            try {
               Preconditions.checkArgument(var2, "Can't decrement below 0");
            } catch (Throwable var32) {
               var10000 = var32;
               boolean var35 = false;
               break label220;
            }

            if (var1 == 0) {
               try {
                  var3 = this.engineResource;
                  this.release();
               } catch (Throwable var31) {
                  var10000 = var31;
                  boolean var36 = false;
                  break label220;
               }
            } else {
               var3 = null;
            }

            label202:
            try {
               // $VF: monitorexit
               break label219;
            } catch (Throwable var30) {
               var10000 = var30;
               boolean var37 = false;
               break label202;
            }
         }

         while (true) {
            Throwable var34 = var10000;

            try {
               // $VF: monitorexit
               throw var34;
            } catch (Throwable var29) {
               var10000 = var29;
               boolean var38 = false;
               continue;
            }
         }
      }

      if (var3 != null) {
         var3.release();
      }
   }

   @Override
   public StateVerifier getVerifier() {
      return this.stateVerifier;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   void incrementPendingCallbacks(int var1) {
      synchronized (this){} // $VF: monitorenter 

      label62: {
         Throwable var10000;
         label66: {
            EngineResource var2;
            try {
               Preconditions.checkArgument(this.isDone(), "Not yet complete!");
               if (this.pendingCallbacks.getAndAdd(var1) != 0) {
                  break label62;
               }

               var2 = this.engineResource;
            } catch (Throwable var8) {
               var10000 = var8;
               boolean var10001 = false;
               break label66;
            }

            if (var2 == null) {
               break label62;
            }

            label57:
            try {
               var2.acquire();
               break label62;
            } catch (Throwable var7) {
               var10000 = var7;
               boolean var10 = false;
               break label57;
            }
         }

         Throwable var9 = var10000;
         // $VF: monitorexit
         throw var9;
      }

      // $VF: monitorexit
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   EngineJob<R> init(Key var1, boolean var2, boolean var3, boolean var4, boolean var5) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.key = var1;
         this.isCacheable = var2;
         this.useUnlimitedSourceGeneratorPool = var3;
         this.useAnimationPool = var4;
         this.onlyRetrieveFromCache = var5;
      } finally {
         // $VF: monitorexit
      }

      return this;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   boolean isCancelled() {
      synchronized (this){} // $VF: monitorenter 

      boolean var1;
      try {
         var1 = this.isCancelled;
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   void notifyCallbacksOfException() {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label272: {
         try {
            this.stateVerifier.throwIfRecycled();
            if (this.isCancelled) {
               this.release();
               // $VF: monitorexit
               return;
            }
         } catch (Throwable var31) {
            var10000 = var31;
            boolean var10001 = false;
            break label272;
         }

         Key var2;
         EngineJob.ResourceCallbacksAndExecutors var33;
         label266: {
            label265: {
               try {
                  if (!this.cbs.isEmpty()) {
                     if (this.hasLoadFailed) {
                        break label265;
                     }

                     this.hasLoadFailed = true;
                     var2 = this.key;
                     var33 = this.cbs.copy();
                     this.incrementPendingCallbacks(var33.size() + 1);
                     // $VF: monitorexit
                     break label266;
                  }
               } catch (Throwable var32) {
                  var10000 = var32;
                  boolean var38 = false;
                  break label272;
               }

               try {
                  IllegalStateException var1 = new IllegalStateException("Received an exception without any callbacks to notify");
                  throw var1;
               } catch (Throwable var30) {
                  var10000 = var30;
                  boolean var39 = false;
                  break label272;
               }
            }

            try {
               IllegalStateException var36 = new IllegalStateException("Already failed once");
               throw var36;
            } catch (Throwable var29) {
               var10000 = var29;
               boolean var40 = false;
               break label272;
            }
         }

         this.engineJobListener.onEngineJobComplete(this, var2, null);

         for (EngineJob.ResourceCallbackAndExecutor var37 : var33) {
            var37.executor.execute(new EngineJob.CallLoadFailed(this, var37.cb));
         }

         this.decrementPendingCallbacks();
         return;
      }

      while (true) {
         Throwable var35 = var10000;

         try {
            // $VF: monitorexit
            throw var35;
         } catch (Throwable var28) {
            var10000 = var28;
            boolean var41 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   void notifyCallbacksOfResult() {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label272: {
         try {
            this.stateVerifier.throwIfRecycled();
            if (this.isCancelled) {
               this.resource.recycle();
               this.release();
               // $VF: monitorexit
               return;
            }
         } catch (Throwable var32) {
            var10000 = var32;
            boolean var10001 = false;
            break label272;
         }

         Key var2;
         EngineResource var3;
         EngineJob.ResourceCallbacksAndExecutors var34;
         label266: {
            label265: {
               try {
                  if (!this.cbs.isEmpty()) {
                     if (this.hasResource) {
                        break label265;
                     }

                     this.engineResource = this.engineResourceFactory.build(this.resource, this.isCacheable, this.key, this.resourceListener);
                     this.hasResource = true;
                     var34 = this.cbs.copy();
                     this.incrementPendingCallbacks(var34.size() + 1);
                     var2 = this.key;
                     var3 = this.engineResource;
                     // $VF: monitorexit
                     break label266;
                  }
               } catch (Throwable var33) {
                  var10000 = var33;
                  boolean var39 = false;
                  break label272;
               }

               try {
                  IllegalStateException var1 = new IllegalStateException("Received a resource without any callbacks to notify");
                  throw var1;
               } catch (Throwable var31) {
                  var10000 = var31;
                  boolean var40 = false;
                  break label272;
               }
            }

            try {
               IllegalStateException var37 = new IllegalStateException("Already have resource");
               throw var37;
            } catch (Throwable var30) {
               var10000 = var30;
               boolean var41 = false;
               break label272;
            }
         }

         this.engineJobListener.onEngineJobComplete(this, var2, var3);

         for (EngineJob.ResourceCallbackAndExecutor var35 : var34) {
            var35.executor.execute(new EngineJob.CallResourceReady(this, var35.cb));
         }

         this.decrementPendingCallbacks();
         return;
      }

      while (true) {
         Throwable var36 = var10000;

         try {
            // $VF: monitorexit
            throw var36;
         } catch (Throwable var29) {
            var10000 = var29;
            boolean var42 = false;
            continue;
         }
      }
   }

   @Override
   public void onLoadFailed(GlideException param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: monitorenter
      // 02: aload 0
      // 03: aload 1
      // 04: putfield com/bumptech/glide/load/engine/EngineJob.exception Lcom/bumptech/glide/load/engine/GlideException;
      // 07: aload 0
      // 08: monitorexit
      // 09: aload 0
      // 0a: invokevirtual com/bumptech/glide/load/engine/EngineJob.notifyCallbacksOfException ()V
      // 0d: return
      // 0e: astore 1
      // 0f: aload 0
      // 10: monitorexit
      // 11: aload 1
      // 12: athrow
   }

   @Override
   public void onResourceReady(Resource<R> param1, DataSource param2, boolean param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: monitorenter
      // 02: aload 0
      // 03: aload 1
      // 04: putfield com/bumptech/glide/load/engine/EngineJob.resource Lcom/bumptech/glide/load/engine/Resource;
      // 07: aload 0
      // 08: aload 2
      // 09: putfield com/bumptech/glide/load/engine/EngineJob.dataSource Lcom/bumptech/glide/load/DataSource;
      // 0c: aload 0
      // 0d: iload 3
      // 0e: putfield com/bumptech/glide/load/engine/EngineJob.isLoadedFromAlternateCacheKey Z
      // 11: aload 0
      // 12: monitorexit
      // 13: aload 0
      // 14: invokevirtual com/bumptech/glide/load/engine/EngineJob.notifyCallbacksOfResult ()V
      // 17: return
      // 18: astore 1
      // 19: aload 0
      // 1a: monitorexit
      // 1b: aload 1
      // 1c: athrow
   }

   boolean onlyRetrieveFromCache() {
      return this.onlyRetrieveFromCache;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   void removeCallback(ResourceCallback var1) {
      synchronized (this){} // $VF: monitorenter 

      label96: {
         Throwable var10000;
         label100: {
            boolean var2;
            label94: {
               label93: {
                  try {
                     this.stateVerifier.throwIfRecycled();
                     this.cbs.remove(var1);
                     if (!this.cbs.isEmpty()) {
                        break label96;
                     }

                     this.cancel();
                     if (!this.hasResource && !this.hasLoadFailed) {
                        break label93;
                     }
                  } catch (Throwable var8) {
                     var10000 = var8;
                     boolean var10001 = false;
                     break label100;
                  }

                  var2 = true;
                  break label94;
               }

               var2 = false;
            }

            if (!var2) {
               break label96;
            }

            label82:
            try {
               if (this.pendingCallbacks.get() == 0) {
                  this.release();
               }
               break label96;
            } catch (Throwable var7) {
               var10000 = var7;
               boolean var10 = false;
               break label82;
            }
         }

         Throwable var9 = var10000;
         // $VF: monitorexit
         throw var9;
      }

      // $VF: monitorexit
   }

   @Override
   public void reschedule(DecodeJob<?> var1) {
      this.getActiveSourceExecutor().execute(var1);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void start(DecodeJob<R> var1) {
      synchronized (this){} // $VF: monitorenter 

      label96: {
         Throwable var10000;
         label100: {
            GlideExecutor var2;
            label93: {
               try {
                  this.decodeJob = var1;
                  if (var1.willDecodeFromCache()) {
                     var2 = this.diskCacheExecutor;
                     break label93;
                  }
               } catch (Throwable var14) {
                  var10000 = var14;
                  boolean var10001 = false;
                  break label100;
               }

               try {
                  var2 = this.getActiveSourceExecutor();
               } catch (Throwable var13) {
                  var10000 = var13;
                  boolean var16 = false;
                  break label100;
               }
            }

            label84:
            try {
               var2.execute(var1);
               break label96;
            } catch (Throwable var12) {
               var10000 = var12;
               boolean var17 = false;
               break label84;
            }
         }

         Throwable var15 = var10000;
         // $VF: monitorexit
         throw var15;
      }

      // $VF: monitorexit
   }

   private class CallLoadFailed implements Runnable {
      private final ResourceCallback cb;
      final EngineJob this$0;

      CallLoadFailed(EngineJob var1, ResourceCallback var2) {
         this.this$0 = var1;
         this.cb = var2;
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
         // 00: aload 0
         // 01: getfield com/bumptech/glide/load/engine/EngineJob$CallLoadFailed.cb Lcom/bumptech/glide/request/ResourceCallback;
         // 04: invokeinterface com/bumptech/glide/request/ResourceCallback.getLock ()Ljava/lang/Object; 1
         // 09: astore 1
         // 0a: aload 1
         // 0b: monitorenter
         // 0c: aload 0
         // 0d: getfield com/bumptech/glide/load/engine/EngineJob$CallLoadFailed.this$0 Lcom/bumptech/glide/load/engine/EngineJob;
         // 10: astore 2
         // 11: aload 2
         // 12: monitorenter
         // 13: aload 0
         // 14: getfield com/bumptech/glide/load/engine/EngineJob$CallLoadFailed.this$0 Lcom/bumptech/glide/load/engine/EngineJob;
         // 17: getfield com/bumptech/glide/load/engine/EngineJob.cbs Lcom/bumptech/glide/load/engine/EngineJob$ResourceCallbacksAndExecutors;
         // 1a: aload 0
         // 1b: getfield com/bumptech/glide/load/engine/EngineJob$CallLoadFailed.cb Lcom/bumptech/glide/request/ResourceCallback;
         // 1e: invokevirtual com/bumptech/glide/load/engine/EngineJob$ResourceCallbacksAndExecutors.contains (Lcom/bumptech/glide/request/ResourceCallback;)Z
         // 21: ifeq 2f
         // 24: aload 0
         // 25: getfield com/bumptech/glide/load/engine/EngineJob$CallLoadFailed.this$0 Lcom/bumptech/glide/load/engine/EngineJob;
         // 28: aload 0
         // 29: getfield com/bumptech/glide/load/engine/EngineJob$CallLoadFailed.cb Lcom/bumptech/glide/request/ResourceCallback;
         // 2c: invokevirtual com/bumptech/glide/load/engine/EngineJob.callCallbackOnLoadFailed (Lcom/bumptech/glide/request/ResourceCallback;)V
         // 2f: aload 0
         // 30: getfield com/bumptech/glide/load/engine/EngineJob$CallLoadFailed.this$0 Lcom/bumptech/glide/load/engine/EngineJob;
         // 33: invokevirtual com/bumptech/glide/load/engine/EngineJob.decrementPendingCallbacks ()V
         // 36: aload 2
         // 37: monitorexit
         // 38: aload 1
         // 39: monitorexit
         // 3a: return
         // 3b: astore 3
         // 3c: aload 2
         // 3d: monitorexit
         // 3e: aload 3
         // 3f: athrow
         // 40: astore 2
         // 41: aload 1
         // 42: monitorexit
         // 43: aload 2
         // 44: athrow
      }
   }

   private class CallResourceReady implements Runnable {
      private final ResourceCallback cb;
      final EngineJob this$0;

      CallResourceReady(EngineJob var1, ResourceCallback var2) {
         this.this$0 = var1;
         this.cb = var2;
      }

      @Override
      public void run() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/bumptech/glide/load/engine/EngineJob$CallResourceReady.cb Lcom/bumptech/glide/request/ResourceCallback;
         // 04: invokeinterface com/bumptech/glide/request/ResourceCallback.getLock ()Ljava/lang/Object; 1
         // 09: astore 1
         // 0a: aload 1
         // 0b: monitorenter
         // 0c: aload 0
         // 0d: getfield com/bumptech/glide/load/engine/EngineJob$CallResourceReady.this$0 Lcom/bumptech/glide/load/engine/EngineJob;
         // 10: astore 3
         // 11: aload 3
         // 12: monitorenter
         // 13: aload 0
         // 14: getfield com/bumptech/glide/load/engine/EngineJob$CallResourceReady.this$0 Lcom/bumptech/glide/load/engine/EngineJob;
         // 17: getfield com/bumptech/glide/load/engine/EngineJob.cbs Lcom/bumptech/glide/load/engine/EngineJob$ResourceCallbacksAndExecutors;
         // 1a: aload 0
         // 1b: getfield com/bumptech/glide/load/engine/EngineJob$CallResourceReady.cb Lcom/bumptech/glide/request/ResourceCallback;
         // 1e: invokevirtual com/bumptech/glide/load/engine/EngineJob$ResourceCallbacksAndExecutors.contains (Lcom/bumptech/glide/request/ResourceCallback;)Z
         // 21: ifeq 44
         // 24: aload 0
         // 25: getfield com/bumptech/glide/load/engine/EngineJob$CallResourceReady.this$0 Lcom/bumptech/glide/load/engine/EngineJob;
         // 28: getfield com/bumptech/glide/load/engine/EngineJob.engineResource Lcom/bumptech/glide/load/engine/EngineResource;
         // 2b: invokevirtual com/bumptech/glide/load/engine/EngineResource.acquire ()V
         // 2e: aload 0
         // 2f: getfield com/bumptech/glide/load/engine/EngineJob$CallResourceReady.this$0 Lcom/bumptech/glide/load/engine/EngineJob;
         // 32: aload 0
         // 33: getfield com/bumptech/glide/load/engine/EngineJob$CallResourceReady.cb Lcom/bumptech/glide/request/ResourceCallback;
         // 36: invokevirtual com/bumptech/glide/load/engine/EngineJob.callCallbackOnResourceReady (Lcom/bumptech/glide/request/ResourceCallback;)V
         // 39: aload 0
         // 3a: getfield com/bumptech/glide/load/engine/EngineJob$CallResourceReady.this$0 Lcom/bumptech/glide/load/engine/EngineJob;
         // 3d: aload 0
         // 3e: getfield com/bumptech/glide/load/engine/EngineJob$CallResourceReady.cb Lcom/bumptech/glide/request/ResourceCallback;
         // 41: invokevirtual com/bumptech/glide/load/engine/EngineJob.removeCallback (Lcom/bumptech/glide/request/ResourceCallback;)V
         // 44: aload 0
         // 45: getfield com/bumptech/glide/load/engine/EngineJob$CallResourceReady.this$0 Lcom/bumptech/glide/load/engine/EngineJob;
         // 48: invokevirtual com/bumptech/glide/load/engine/EngineJob.decrementPendingCallbacks ()V
         // 4b: aload 3
         // 4c: monitorexit
         // 4d: aload 1
         // 4e: monitorexit
         // 4f: return
         // 50: astore 2
         // 51: aload 3
         // 52: monitorexit
         // 53: aload 2
         // 54: athrow
         // 55: astore 2
         // 56: aload 1
         // 57: monitorexit
         // 58: aload 2
         // 59: athrow
      }
   }

   static class EngineResourceFactory {
      public <R> EngineResource<R> build(Resource<R> var1, boolean var2, Key var3, EngineResource.ResourceListener var4) {
         return new EngineResource<>(var1, var2, true, var3, var4);
      }
   }

   static final class ResourceCallbackAndExecutor {
      final ResourceCallback cb;
      final Executor executor;

      ResourceCallbackAndExecutor(ResourceCallback var1, Executor var2) {
         this.cb = var1;
         this.executor = var2;
      }

      @Override
      public boolean equals(Object var1) {
         if (var1 instanceof EngineJob.ResourceCallbackAndExecutor) {
            var1 = var1;
            return this.cb.equals(var1.cb);
         } else {
            return false;
         }
      }

      @Override
      public int hashCode() {
         return this.cb.hashCode();
      }
   }

   static final class ResourceCallbacksAndExecutors implements Iterable<EngineJob.ResourceCallbackAndExecutor> {
      private final List<EngineJob.ResourceCallbackAndExecutor> callbacksAndExecutors;

      ResourceCallbacksAndExecutors() {
         this(new ArrayList<>(2));
      }

      ResourceCallbacksAndExecutors(List<EngineJob.ResourceCallbackAndExecutor> var1) {
         this.callbacksAndExecutors = var1;
      }

      private static EngineJob.ResourceCallbackAndExecutor defaultCallbackAndExecutor(ResourceCallback var0) {
         return new EngineJob.ResourceCallbackAndExecutor(var0, Executors.directExecutor());
      }

      void add(ResourceCallback var1, Executor var2) {
         this.callbacksAndExecutors.add(new EngineJob.ResourceCallbackAndExecutor(var1, var2));
      }

      void clear() {
         this.callbacksAndExecutors.clear();
      }

      boolean contains(ResourceCallback var1) {
         return this.callbacksAndExecutors.contains(defaultCallbackAndExecutor(var1));
      }

      EngineJob.ResourceCallbacksAndExecutors copy() {
         return new EngineJob.ResourceCallbacksAndExecutors(new ArrayList<>(this.callbacksAndExecutors));
      }

      boolean isEmpty() {
         return this.callbacksAndExecutors.isEmpty();
      }

      @Override
      public Iterator<EngineJob.ResourceCallbackAndExecutor> iterator() {
         return this.callbacksAndExecutors.iterator();
      }

      void remove(ResourceCallback var1) {
         this.callbacksAndExecutors.remove(defaultCallbackAndExecutor(var1));
      }

      int size() {
         return this.callbacksAndExecutors.size();
      }
   }
}
