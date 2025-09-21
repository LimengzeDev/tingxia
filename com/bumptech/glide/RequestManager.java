package com.bumptech.glide;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.View;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.bumptech.glide.manager.ConnectivityMonitor;
import com.bumptech.glide.manager.ConnectivityMonitorFactory;
import com.bumptech.glide.manager.Lifecycle;
import com.bumptech.glide.manager.LifecycleListener;
import com.bumptech.glide.manager.RequestManagerTreeNode;
import com.bumptech.glide.manager.RequestTracker;
import com.bumptech.glide.manager.TargetTracker;
import com.bumptech.glide.request.Request;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.target.CustomViewTarget;
import com.bumptech.glide.request.target.Target;
import com.bumptech.glide.request.transition.Transition;
import com.bumptech.glide.util.Util;
import java.io.File;
import java.net.URL;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class RequestManager implements ComponentCallbacks2, LifecycleListener, ModelTypes<RequestBuilder<Drawable>> {
   private static final RequestOptions DECODE_TYPE_BITMAP = RequestOptions.decodeTypeOf(Bitmap.class).lock();
   private static final RequestOptions DECODE_TYPE_GIF = RequestOptions.decodeTypeOf(GifDrawable.class).lock();
   private static final RequestOptions DOWNLOAD_ONLY_OPTIONS = RequestOptions.diskCacheStrategyOf(DiskCacheStrategy.DATA)
      .priority(Priority.LOW)
      .skipMemoryCache(true);
   private final Runnable addSelfToLifecycle;
   private final ConnectivityMonitor connectivityMonitor;
   protected final Context context;
   private final CopyOnWriteArrayList<RequestListener<Object>> defaultRequestListeners;
   protected final Glide glide;
   final Lifecycle lifecycle;
   private boolean pauseAllRequestsOnTrimMemoryModerate;
   private RequestOptions requestOptions;
   private final RequestTracker requestTracker;
   private final TargetTracker targetTracker = new TargetTracker();
   private final RequestManagerTreeNode treeNode;

   public RequestManager(Glide var1, Lifecycle var2, RequestManagerTreeNode var3, Context var4) {
      this(var1, var2, var3, new RequestTracker(), var1.getConnectivityMonitorFactory(), var4);
   }

   RequestManager(Glide var1, Lifecycle var2, RequestManagerTreeNode var3, RequestTracker var4, ConnectivityMonitorFactory var5, Context var6) {
      Runnable var7 = new Runnable(this) {
         final RequestManager this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void run() {
            this.this$0.lifecycle.addListener(this.this$0);
         }
      };
      this.addSelfToLifecycle = var7;
      this.glide = var1;
      this.lifecycle = var2;
      this.treeNode = var3;
      this.requestTracker = var4;
      this.context = var6;
      ConnectivityMonitor var8 = var5.build(var6.getApplicationContext(), new RequestManager.RequestManagerConnectivityListener(this, var4));
      this.connectivityMonitor = var8;
      if (Util.isOnBackgroundThread()) {
         Util.postOnUiThread(var7);
      } else {
         var2.addListener(this);
      }

      var2.addListener(var8);
      this.defaultRequestListeners = new CopyOnWriteArrayList<>(var1.getGlideContext().getDefaultRequestListeners());
      this.setRequestOptions(var1.getGlideContext().getDefaultRequestOptions());
      var1.registerRequestManager(this);
   }

   private void untrackOrDelegate(Target<?> var1) {
      boolean var2 = this.untrack(var1);
      Request var3 = var1.getRequest();
      if (!var2 && !this.glide.removeFromManagers(var1) && var3 != null) {
         var1.setRequest(null);
         var3.clear();
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void updateRequestOptions(RequestOptions var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.requestOptions = this.requestOptions.apply(var1);
      } finally {
         // $VF: monitorexit
      }
   }

   public RequestManager addDefaultRequestListener(RequestListener<Object> var1) {
      this.defaultRequestListeners.add(var1);
      return this;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public RequestManager applyDefaultRequestOptions(RequestOptions var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.updateRequestOptions(var1);
      } finally {
         // $VF: monitorexit
      }

      return this;
   }

   public <ResourceType> RequestBuilder<ResourceType> as(Class<ResourceType> var1) {
      return new RequestBuilder<>(this.glide, this, var1, this.context);
   }

   public RequestBuilder<Bitmap> asBitmap() {
      return this.as(Bitmap.class).apply(DECODE_TYPE_BITMAP);
   }

   public RequestBuilder<Drawable> asDrawable() {
      return this.as(Drawable.class);
   }

   public RequestBuilder<File> asFile() {
      return this.as(File.class).apply(RequestOptions.skipMemoryCacheOf(true));
   }

   public RequestBuilder<GifDrawable> asGif() {
      return this.as(GifDrawable.class).apply(DECODE_TYPE_GIF);
   }

   public void clear(View var1) {
      this.clear(new RequestManager.ClearTarget(var1));
   }

   public void clear(Target<?> var1) {
      if (var1 != null) {
         this.untrackOrDelegate(var1);
      }
   }

   public RequestBuilder<File> download(Object var1) {
      return this.downloadOnly().load(var1);
   }

   public RequestBuilder<File> downloadOnly() {
      return this.as(File.class).apply(DOWNLOAD_ONLY_OPTIONS);
   }

   List<RequestListener<Object>> getDefaultRequestListeners() {
      return this.defaultRequestListeners;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   RequestOptions getDefaultRequestOptions() {
      synchronized (this){} // $VF: monitorenter 

      RequestOptions var1;
      try {
         var1 = this.requestOptions;
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   <T> TransitionOptions<?, T> getDefaultTransitionOptions(Class<T> var1) {
      return this.glide.getGlideContext().getDefaultTransitionOptions(var1);
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean isPaused() {
      synchronized (this){} // $VF: monitorenter 

      boolean var1;
      try {
         var1 = this.requestTracker.isPaused();
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   public RequestBuilder<Drawable> load(Bitmap var1) {
      return this.asDrawable().load(var1);
   }

   public RequestBuilder<Drawable> load(Drawable var1) {
      return this.asDrawable().load(var1);
   }

   public RequestBuilder<Drawable> load(Uri var1) {
      return this.asDrawable().load(var1);
   }

   public RequestBuilder<Drawable> load(File var1) {
      return this.asDrawable().load(var1);
   }

   public RequestBuilder<Drawable> load(Integer var1) {
      return this.asDrawable().load(var1);
   }

   public RequestBuilder<Drawable> load(Object var1) {
      return this.asDrawable().load(var1);
   }

   public RequestBuilder<Drawable> load(String var1) {
      return this.asDrawable().load(var1);
   }

   @Deprecated
   public RequestBuilder<Drawable> load(URL var1) {
      return this.asDrawable().load(var1);
   }

   public RequestBuilder<Drawable> load(byte[] var1) {
      return this.asDrawable().load(var1);
   }

   public void onConfigurationChanged(Configuration var1) {
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void onDestroy() {
      synchronized (this){} // $VF: monitorenter 

      label100: {
         Throwable var10000;
         label99: {
            Iterator var1;
            try {
               this.targetTracker.onDestroy();
               var1 = this.targetTracker.getAll().iterator();
            } catch (Throwable var12) {
               var10000 = var12;
               boolean var10001 = false;
               break label99;
            }

            while (true) {
               try {
                  if (var1.hasNext()) {
                     this.clear((Target<?>)var1.next());
                     continue;
                  }
               } catch (Throwable var13) {
                  var10000 = var13;
                  boolean var15 = false;
                  break;
               }

               try {
                  this.targetTracker.clear();
                  this.requestTracker.clearRequests();
                  this.lifecycle.removeListener(this);
                  this.lifecycle.removeListener(this.connectivityMonitor);
                  Util.removeCallbacksOnUiThread(this.addSelfToLifecycle);
                  this.glide.unregisterRequestManager(this);
                  break label100;
               } catch (Throwable var11) {
                  var10000 = var11;
                  boolean var16 = false;
                  break;
               }
            }
         }

         Throwable var14 = var10000;
         // $VF: monitorexit
         throw var14;
      }

      // $VF: monitorexit
   }

   public void onLowMemory() {
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void onStart() {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.resumeRequests();
         this.targetTracker.onStart();
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void onStop() {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.pauseRequests();
         this.targetTracker.onStop();
      } finally {
         // $VF: monitorexit
      }
   }

   public void onTrimMemory(int var1) {
      if (var1 == 60 && this.pauseAllRequestsOnTrimMemoryModerate) {
         this.pauseAllRequestsRecursive();
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void pauseAllRequests() {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.requestTracker.pauseAllRequests();
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void pauseAllRequestsRecursive() {
      synchronized (this){} // $VF: monitorenter 

      label60: {
         Throwable var10000;
         label59: {
            Iterator var1;
            try {
               this.pauseAllRequests();
               var1 = this.treeNode.getDescendants().iterator();
            } catch (Throwable var7) {
               var10000 = var7;
               boolean var10001 = false;
               break label59;
            }

            while (true) {
               try {
                  if (!var1.hasNext()) {
                     break label60;
                  }

                  ((RequestManager)var1.next()).pauseAllRequests();
               } catch (Throwable var6) {
                  var10000 = var6;
                  boolean var9 = false;
                  break;
               }
            }
         }

         Throwable var8 = var10000;
         // $VF: monitorexit
         throw var8;
      }

      // $VF: monitorexit
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void pauseRequests() {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.requestTracker.pauseRequests();
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void pauseRequestsRecursive() {
      synchronized (this){} // $VF: monitorenter 

      label60: {
         Throwable var10000;
         label59: {
            Iterator var1;
            try {
               this.pauseRequests();
               var1 = this.treeNode.getDescendants().iterator();
            } catch (Throwable var7) {
               var10000 = var7;
               boolean var10001 = false;
               break label59;
            }

            while (true) {
               try {
                  if (!var1.hasNext()) {
                     break label60;
                  }

                  ((RequestManager)var1.next()).pauseRequests();
               } catch (Throwable var6) {
                  var10000 = var6;
                  boolean var9 = false;
                  break;
               }
            }
         }

         Throwable var8 = var10000;
         // $VF: monitorexit
         throw var8;
      }

      // $VF: monitorexit
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void resumeRequests() {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.requestTracker.resumeRequests();
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void resumeRequestsRecursive() {
      synchronized (this){} // $VF: monitorenter 

      label60: {
         Throwable var10000;
         label59: {
            Iterator var1;
            try {
               Util.assertMainThread();
               this.resumeRequests();
               var1 = this.treeNode.getDescendants().iterator();
            } catch (Throwable var7) {
               var10000 = var7;
               boolean var10001 = false;
               break label59;
            }

            while (true) {
               try {
                  if (!var1.hasNext()) {
                     break label60;
                  }

                  ((RequestManager)var1.next()).resumeRequests();
               } catch (Throwable var6) {
                  var10000 = var6;
                  boolean var9 = false;
                  break;
               }
            }
         }

         Throwable var8 = var10000;
         // $VF: monitorexit
         throw var8;
      }

      // $VF: monitorexit
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public RequestManager setDefaultRequestOptions(RequestOptions var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.setRequestOptions(var1);
      } finally {
         // $VF: monitorexit
      }

      return this;
   }

   public void setPauseAllRequestsOnTrimMemoryModerate(boolean var1) {
      this.pauseAllRequestsOnTrimMemoryModerate = var1;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   protected void setRequestOptions(RequestOptions var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.requestOptions = var1.clone().autoClone();
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public String toString() {
      synchronized (this){} // $VF: monitorenter 

      String var4;
      try {
         StringBuilder var1 = new StringBuilder();
         var1.append(super.toString());
         var1.append("{tracker=");
         var1.append(this.requestTracker);
         var1.append(", treeNode=");
         var1.append(this.treeNode);
         var1.append("}");
         var4 = var1.toString();
      } finally {
         // $VF: monitorexit
      }

      return var4;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   void track(Target<?> var1, Request var2) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.targetTracker.track(var1);
         this.requestTracker.runRequest(var2);
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   boolean untrack(Target<?> var1) {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label77: {
         Request var2;
         try {
            var2 = var1.getRequest();
         } catch (Throwable var8) {
            var10000 = var8;
            boolean var10001 = false;
            break label77;
         }

         if (var2 == null) {
            // $VF: monitorexit
            return true;
         }

         label68: {
            try {
               if (this.requestTracker.clearAndRemove(var2)) {
                  this.targetTracker.untrack(var1);
                  var1.setRequest(null);
                  break label68;
               }
            } catch (Throwable var7) {
               var10000 = var7;
               boolean var10 = false;
               break label77;
            }

            // $VF: monitorexit
            return false;
         }

         // $VF: monitorexit
         return true;
      }

      Throwable var9 = var10000;
      // $VF: monitorexit
      throw var9;
   }

   private static class ClearTarget extends CustomViewTarget<View, Object> {
      ClearTarget(View var1) {
         super(var1);
      }

      @Override
      public void onLoadFailed(Drawable var1) {
      }

      @Override
      protected void onResourceCleared(Drawable var1) {
      }

      @Override
      public void onResourceReady(Object var1, Transition<? super Object> var2) {
      }
   }

   private class RequestManagerConnectivityListener implements ConnectivityMonitor.ConnectivityListener {
      private final RequestTracker requestTracker;
      final RequestManager this$0;

      RequestManagerConnectivityListener(RequestManager var1, RequestTracker var2) {
         this.this$0 = var1;
         this.requestTracker = var2;
      }

      @Override
      public void onConnectivityChanged(boolean param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: iload 1
         // 01: ifeq 1c
         // 04: aload 0
         // 05: getfield com/bumptech/glide/RequestManager$RequestManagerConnectivityListener.this$0 Lcom/bumptech/glide/RequestManager;
         // 08: astore 2
         // 09: aload 2
         // 0a: monitorenter
         // 0b: aload 0
         // 0c: getfield com/bumptech/glide/RequestManager$RequestManagerConnectivityListener.requestTracker Lcom/bumptech/glide/manager/RequestTracker;
         // 0f: invokevirtual com/bumptech/glide/manager/RequestTracker.restartRequests ()V
         // 12: aload 2
         // 13: monitorexit
         // 14: goto 1c
         // 17: astore 3
         // 18: aload 2
         // 19: monitorexit
         // 1a: aload 3
         // 1b: athrow
         // 1c: return
      }
   }
}
