package com.bumptech.glide;

import android.graphics.drawable.Drawable;
import android.widget.AbsListView;
import android.widget.AbsListView.OnScrollListener;
import com.bumptech.glide.request.Request;
import com.bumptech.glide.request.target.SizeReadyCallback;
import com.bumptech.glide.request.target.Target;
import com.bumptech.glide.request.transition.Transition;
import com.bumptech.glide.util.Util;
import java.util.List;
import java.util.Queue;

public class ListPreloader<T> implements OnScrollListener {
   private boolean isIncreasing;
   private int lastEnd;
   private int lastFirstVisible = -1;
   private int lastStart;
   private final int maxPreload;
   private final ListPreloader.PreloadSizeProvider<T> preloadDimensionProvider;
   private final ListPreloader.PreloadModelProvider<T> preloadModelProvider;
   private final ListPreloader.PreloadTargetQueue preloadTargetQueue;
   private final RequestManager requestManager;
   private int totalItemCount;

   public ListPreloader(RequestManager var1, ListPreloader.PreloadModelProvider<T> var2, ListPreloader.PreloadSizeProvider<T> var3, int var4) {
      this.isIncreasing = true;
      this.requestManager = var1;
      this.preloadModelProvider = var2;
      this.preloadDimensionProvider = var3;
      this.maxPreload = var4;
      this.preloadTargetQueue = new ListPreloader.PreloadTargetQueue(var4 + 1);
   }

   private void cancelAll() {
      for (int var1 = 0; var1 < this.preloadTargetQueue.queue.size(); var1++) {
         this.requestManager.clear(this.preloadTargetQueue.next(0, 0));
      }
   }

   private void preload(int var1, int var2) {
      int var3;
      int var4;
      if (var1 < var2) {
         var3 = Math.max(this.lastEnd, var1);
         var4 = var2;
      } else {
         var4 = Math.min(this.lastStart, var1);
         var3 = var2;
      }

      var4 = Math.min(this.totalItemCount, var4);
      var3 = Math.min(this.totalItemCount, Math.max(0, var3));
      if (var1 < var2) {
         for (int var5 = var3; var5 < var4; var5++) {
            this.preloadAdapterPosition(this.preloadModelProvider.getPreloadItems(var5), var5, true);
         }
      } else {
         for (int var6 = var4 - 1; var6 >= var3; var6--) {
            this.preloadAdapterPosition(this.preloadModelProvider.getPreloadItems(var6), var6, false);
         }
      }

      this.lastStart = var3;
      this.lastEnd = var4;
   }

   private void preload(int var1, boolean var2) {
      if (this.isIncreasing != var2) {
         this.isIncreasing = var2;
         this.cancelAll();
      }

      int var3;
      if (var2) {
         var3 = this.maxPreload;
      } else {
         var3 = -this.maxPreload;
      }

      this.preload(var1, var3 + var1);
   }

   private void preloadAdapterPosition(List<T> var1, int var2, boolean var3) {
      int var5 = var1.size();
      if (var3) {
         for (int var4 = 0; var4 < var5; var4++) {
            this.preloadItem((T)var1.get(var4), var2, var4);
         }
      } else {
         for (int var6 = var5 - 1; var6 >= 0; var6--) {
            this.preloadItem((T)var1.get(var6), var2, var6);
         }
      }
   }

   private void preloadItem(T var1, int var2, int var3) {
      if (var1 != null) {
         int[] var4 = this.preloadDimensionProvider.getPreloadSize((T)var1, var2, var3);
         if (var4 != null) {
            var1 = this.preloadModelProvider.getPreloadRequestBuilder((T)var1);
            if (var1 != null) {
               var1.into(this.preloadTargetQueue.next(var4[0], var4[1]));
            }
         }
      }
   }

   public void onScroll(AbsListView var1, int var2, int var3, int var4) {
      this.totalItemCount = var4;
      var4 = this.lastFirstVisible;
      if (var2 > var4) {
         this.preload(var3 + var2, true);
      } else if (var2 < var4) {
         this.preload(var2, false);
      }

      this.lastFirstVisible = var2;
   }

   public void onScrollStateChanged(AbsListView var1, int var2) {
   }

   public interface PreloadModelProvider<U> {
      List<U> getPreloadItems(int var1);

      RequestBuilder<?> getPreloadRequestBuilder(U var1);
   }

   public interface PreloadSizeProvider<T> {
      int[] getPreloadSize(T var1, int var2, int var3);
   }

   private static final class PreloadTarget implements Target<Object> {
      int photoHeight;
      int photoWidth;
      private Request request;

      PreloadTarget() {
      }

      @Override
      public Request getRequest() {
         return this.request;
      }

      @Override
      public void getSize(SizeReadyCallback var1) {
         var1.onSizeReady(this.photoWidth, this.photoHeight);
      }

      @Override
      public void onDestroy() {
      }

      @Override
      public void onLoadCleared(Drawable var1) {
      }

      @Override
      public void onLoadFailed(Drawable var1) {
      }

      @Override
      public void onLoadStarted(Drawable var1) {
      }

      @Override
      public void onResourceReady(Object var1, Transition<? super Object> var2) {
      }

      @Override
      public void onStart() {
      }

      @Override
      public void onStop() {
      }

      @Override
      public void removeCallback(SizeReadyCallback var1) {
      }

      @Override
      public void setRequest(Request var1) {
         this.request = var1;
      }
   }

   private static final class PreloadTargetQueue {
      final Queue<ListPreloader.PreloadTarget> queue;

      PreloadTargetQueue(int var1) {
         this.queue = Util.createQueue(var1);

         for (int var2 = 0; var2 < var1; var2++) {
            this.queue.offer(new ListPreloader.PreloadTarget());
         }
      }

      public ListPreloader.PreloadTarget next(int var1, int var2) {
         ListPreloader.PreloadTarget var3 = this.queue.poll();
         this.queue.offer(var3);
         var3.photoWidth = var1;
         var3.photoHeight = var2;
         return var3;
      }
   }
}
