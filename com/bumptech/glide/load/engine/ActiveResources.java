package com.bumptech.glide.load.engine;

import android.os.Process;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.util.Preconditions;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

final class ActiveResources {
   final Map<Key, ActiveResources.ResourceWeakReference> activeEngineResources = new HashMap<>();
   private volatile ActiveResources.DequeuedResourceCallback cb;
   private final boolean isActiveResourceRetentionAllowed;
   private volatile boolean isShutdown;
   private EngineResource.ResourceListener listener;
   private final Executor monitorClearedResourcesExecutor;
   private final ReferenceQueue<EngineResource<?>> resourceReferenceQueue = new ReferenceQueue<>();

   ActiveResources(boolean var1) {
      this(var1, Executors.newSingleThreadExecutor(new ThreadFactory() {
         @Override
         public Thread newThread(Runnable var1) {
            return new Thread(new Runnable(this, var1) {
               final <unrepresentable> this$1;
               final Runnable val$r;

               {
                  this.this$1 = var1;
                  this.val$r = var2;
               }

               @Override
               public void run() {
                  Process.setThreadPriority(10);
                  this.val$r.run();
               }
            }, "glide-active-resources");
         }
      }));
   }

   ActiveResources(boolean var1, Executor var2) {
      this.isActiveResourceRetentionAllowed = var1;
      this.monitorClearedResourcesExecutor = var2;
      var2.execute(new Runnable(this) {
         final ActiveResources this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void run() {
            this.this$0.cleanReferenceQueue();
         }
      });
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   void activate(Key var1, EngineResource<?> var2) {
      synchronized (this){} // $VF: monitorenter 

      label55: {
         Throwable var10000;
         label59: {
            try {
               ActiveResources.ResourceWeakReference var3 = new ActiveResources.ResourceWeakReference(
                  var1, var2, this.resourceReferenceQueue, this.isActiveResourceRetentionAllowed
               );
               var10 = this.activeEngineResources.put(var1, var3);
            } catch (Throwable var9) {
               var10000 = var9;
               boolean var10001 = false;
               break label59;
            }

            if (var10 == null) {
               break label55;
            }

            label50:
            try {
               var10.reset();
               break label55;
            } catch (Throwable var8) {
               var10000 = var8;
               boolean var12 = false;
               break label50;
            }
         }

         Throwable var11 = var10000;
         // $VF: monitorexit
         throw var11;
      }

      // $VF: monitorexit
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   void cleanReferenceQueue() {
      while (!this.isShutdown) {
         label28: {
            ActiveResources.DequeuedResourceCallback var1;
            try {
               this.cleanupActiveReference((ActiveResources.ResourceWeakReference)this.resourceReferenceQueue.remove());
               var1 = this.cb;
            } catch (InterruptedException var3) {
               boolean var10001 = false;
               break label28;
            }

            if (var1 == null) {
               continue;
            }

            try {
               var1.onResourceDequeued();
               continue;
            } catch (InterruptedException var2) {
               boolean var4 = false;
            }
         }

         Thread.currentThread().interrupt();
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   void cleanupActiveReference(ActiveResources.ResourceWeakReference var1) {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label212: {
         label214: {
            try {
               this.activeEngineResources.remove(var1.key);
               if (var1.isCacheable && var1.resource != null) {
                  break label214;
               }
            } catch (Throwable var32) {
               var10000 = var32;
               boolean var10001 = false;
               break label212;
            }

            try {
               // $VF: monitorexit
            } catch (Throwable var31) {
               var10000 = var31;
               boolean var34 = false;
               break label212;
            }

            try {
               return;
            } catch (Throwable var30) {
               var10000 = var30;
               boolean var35 = false;
               break label212;
            }
         }

         try {
            // $VF: monitorexit
         } catch (Throwable var29) {
            var10000 = var29;
            boolean var36 = false;
            break label212;
         }

         EngineResource var2 = new EngineResource<>(var1.resource, true, false, var1.key, this.listener);
         this.listener.onResourceReleased(var1.key, var2);
         return;
      }

      while (true) {
         Throwable var33 = var10000;

         try {
            // $VF: monitorexit
            throw var33;
         } catch (Throwable var28) {
            var10000 = var28;
            boolean var37 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   void deactivate(Key var1) {
      synchronized (this){} // $VF: monitorenter 

      label55: {
         Throwable var10000;
         label59: {
            try {
               var8 = this.activeEngineResources.remove(var1);
            } catch (Throwable var7) {
               var10000 = var7;
               boolean var10001 = false;
               break label59;
            }

            if (var8 == null) {
               break label55;
            }

            label50:
            try {
               var8.reset();
               break label55;
            } catch (Throwable var6) {
               var10000 = var6;
               boolean var10 = false;
               break label50;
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
   EngineResource<?> get(Key var1) {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label96: {
         ActiveResources.ResourceWeakReference var2;
         try {
            var2 = this.activeEngineResources.get(var1);
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var10001 = false;
            break label96;
         }

         if (var2 == null) {
            // $VF: monitorexit
            return null;
         }

         try {
            var15 = var2.get();
         } catch (Throwable var13) {
            var10000 = var13;
            boolean var17 = false;
            break label96;
         }

         if (var15 == null) {
            try {
               this.cleanupActiveReference(var2);
            } catch (Throwable var12) {
               var10000 = var12;
               boolean var18 = false;
               break label96;
            }
         }

         // $VF: monitorexit
         return var15;
      }

      Throwable var16 = var10000;
      // $VF: monitorexit
      throw var16;
   }

   void setDequeuedResourceCallback(ActiveResources.DequeuedResourceCallback var1) {
      this.cb = var1;
   }

   void setListener(EngineResource.ResourceListener param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 1
      // 01: monitorenter
      // 02: aload 0
      // 03: monitorenter
      // 04: aload 0
      // 05: aload 1
      // 06: putfield com/bumptech/glide/load/engine/ActiveResources.listener Lcom/bumptech/glide/load/engine/EngineResource$ResourceListener;
      // 09: aload 0
      // 0a: monitorexit
      // 0b: aload 1
      // 0c: monitorexit
      // 0d: return
      // 0e: astore 2
      // 0f: aload 0
      // 10: monitorexit
      // 11: aload 2
      // 12: athrow
      // 13: astore 2
      // 14: aload 1
      // 15: monitorexit
      // 16: aload 2
      // 17: athrow
   }

   void shutdown() {
      this.isShutdown = true;
      Executor var1 = this.monitorClearedResourcesExecutor;
      if (var1 instanceof ExecutorService) {
         com.bumptech.glide.util.Executors.shutdownAndAwaitTermination((ExecutorService)var1);
      }
   }

   interface DequeuedResourceCallback {
      void onResourceDequeued();
   }

   static final class ResourceWeakReference extends WeakReference<EngineResource<?>> {
      final boolean isCacheable;
      final Key key;
      Resource<?> resource;

      ResourceWeakReference(Key var1, EngineResource<?> var2, ReferenceQueue<? super EngineResource<?>> var3, boolean var4) {
         super(var2, var3);
         this.key = Preconditions.checkNotNull(var1);
         Resource var5;
         if (var2.isMemoryCacheable() && var4) {
            var5 = Preconditions.checkNotNull(var2.getResource());
         } else {
            var5 = null;
         }

         this.resource = var5;
         this.isCacheable = var2.isMemoryCacheable();
      }

      void reset() {
         this.resource = null;
         this.clear();
      }
   }
}
