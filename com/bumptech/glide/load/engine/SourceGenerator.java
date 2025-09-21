package com.bumptech.glide.load.engine;

import android.util.Log;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Encoder;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.load.model.ModelLoader;
import com.bumptech.glide.util.LogTime;
import java.util.Collections;
import java.util.List;

class SourceGenerator implements DataFetcherGenerator, DataFetcherGenerator.FetcherReadyCallback {
   private static final String TAG = "SourceGenerator";
   private final DataFetcherGenerator.FetcherReadyCallback cb;
   private Object dataToCache;
   private final DecodeHelper<?> helper;
   private volatile ModelLoader.LoadData<?> loadData;
   private int loadDataListIndex;
   private DataCacheKey originalKey;
   private DataCacheGenerator sourceCacheGenerator;

   SourceGenerator(DecodeHelper<?> var1, DataFetcherGenerator.FetcherReadyCallback var2) {
      this.helper = var1;
      this.cb = var2;
   }

   private void cacheData(Object var1) {
      long var2 = LogTime.getLogTime();

      try {
         Encoder var4 = this.helper.getSourceEncoder(var1);
         DataCacheWriter var6 = new DataCacheWriter<>(var4, var1, this.helper.getOptions());
         DataCacheKey var5 = new DataCacheKey(this.loadData.sourceKey, this.helper.getSignature());
         this.originalKey = var5;
         this.helper.getDiskCache().put(this.originalKey, var6);
         if (Log.isLoggable("SourceGenerator", 2)) {
            StringBuilder var9 = new StringBuilder();
            var9.append("Finished encoding source to cache, key: ");
            var9.append(this.originalKey);
            var9.append(", data: ");
            var9.append(var1);
            var9.append(", encoder: ");
            var9.append(var4);
            var9.append(", duration: ");
            var9.append(LogTime.getElapsedMillis(var2));
            Log.v("SourceGenerator", var9.toString());
         }
      } finally {
         this.loadData.fetcher.cleanup();
      }

      this.sourceCacheGenerator = new DataCacheGenerator(Collections.singletonList(this.loadData.sourceKey), this.helper, this);
   }

   private boolean hasNextModelLoader() {
      boolean var1;
      if (this.loadDataListIndex < this.helper.getLoadData().size()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private void startNextLoad(ModelLoader.LoadData<?> var1) {
      this.loadData.fetcher.loadData(this.helper.getPriority(), new DataFetcher.DataCallback<Object>(this, var1) {
         final SourceGenerator this$0;
         final ModelLoader.LoadData val$toStart;

         {
            this.this$0 = var1;
            this.val$toStart = var2;
         }

         @Override
         public void onDataReady(Object var1) {
            if (this.this$0.isCurrentRequest(this.val$toStart)) {
               this.this$0.onDataReadyInternal(this.val$toStart, var1);
            }
         }

         @Override
         public void onLoadFailed(Exception var1) {
            if (this.this$0.isCurrentRequest(this.val$toStart)) {
               this.this$0.onLoadFailedInternal(this.val$toStart, var1);
            }
         }
      });
   }

   @Override
   public void cancel() {
      ModelLoader.LoadData var1 = this.loadData;
      if (var1 != null) {
         var1.fetcher.cancel();
      }
   }

   boolean isCurrentRequest(ModelLoader.LoadData<?> var1) {
      ModelLoader.LoadData var3 = this.loadData;
      boolean var2;
      if (var3 != null && var3 == var1) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   @Override
   public void onDataFetcherFailed(Key var1, Exception var2, DataFetcher<?> var3, DataSource var4) {
      this.cb.onDataFetcherFailed(var1, var2, var3, this.loadData.fetcher.getDataSource());
   }

   @Override
   public void onDataFetcherReady(Key var1, Object var2, DataFetcher<?> var3, DataSource var4, Key var5) {
      this.cb.onDataFetcherReady(var1, var2, var3, this.loadData.fetcher.getDataSource(), var1);
   }

   void onDataReadyInternal(ModelLoader.LoadData<?> var1, Object var2) {
      DiskCacheStrategy var3 = this.helper.getDiskCacheStrategy();
      if (var2 != null && var3.isDataCacheable(var1.fetcher.getDataSource())) {
         this.dataToCache = var2;
         this.cb.reschedule();
      } else {
         this.cb.onDataFetcherReady(var1.sourceKey, var2, var1.fetcher, var1.fetcher.getDataSource(), this.originalKey);
      }
   }

   void onLoadFailedInternal(ModelLoader.LoadData<?> var1, Exception var2) {
      this.cb.onDataFetcherFailed(this.originalKey, var2, var1.fetcher, var1.fetcher.getDataSource());
   }

   @Override
   public void reschedule() {
      throw new UnsupportedOperationException();
   }

   @Override
   public boolean startNext() {
      List var3 = (List)this.dataToCache;
      if (var3 != null) {
         this.dataToCache = null;
         this.cacheData(var3);
      }

      var3 = this.sourceCacheGenerator;
      if (var3 != null && ((DataCacheGenerator)var3).startNext()) {
         return true;
      } else {
         this.sourceCacheGenerator = null;
         this.loadData = null;
         boolean var2 = false;

         while (!var2 && this.hasNextModelLoader()) {
            var3 = this.helper.getLoadData();
            int var1 = this.loadDataListIndex++;
            this.loadData = (ModelLoader.LoadData<?>)var3.get(var1);
            if (this.loadData != null
               && (
                  this.helper.getDiskCacheStrategy().isDataCacheable(this.loadData.fetcher.getDataSource())
                     || this.helper.hasLoadPath(this.loadData.fetcher.getDataClass())
               )) {
               this.startNextLoad(this.loadData);
               var2 = true;
            }
         }

         return var2;
      }
   }
}
