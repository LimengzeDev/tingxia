package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.load.model.ModelLoader;
import java.io.File;
import java.util.List;

class DataCacheGenerator implements DataFetcherGenerator, DataFetcher.DataCallback<Object> {
   private File cacheFile;
   private final List<Key> cacheKeys;
   private final DataFetcherGenerator.FetcherReadyCallback cb;
   private final DecodeHelper<?> helper;
   private volatile ModelLoader.LoadData<?> loadData;
   private int modelLoaderIndex;
   private List<ModelLoader<File, ?>> modelLoaders;
   private int sourceIdIndex = -1;
   private Key sourceKey;

   DataCacheGenerator(DecodeHelper<?> var1, DataFetcherGenerator.FetcherReadyCallback var2) {
      this(var1.getCacheKeys(), var1, var2);
   }

   DataCacheGenerator(List<Key> var1, DecodeHelper<?> var2, DataFetcherGenerator.FetcherReadyCallback var3) {
      this.cacheKeys = var1;
      this.helper = var2;
      this.cb = var3;
   }

   private boolean hasNextModelLoader() {
      boolean var1;
      if (this.modelLoaderIndex < this.modelLoaders.size()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Override
   public void cancel() {
      ModelLoader.LoadData var1 = this.loadData;
      if (var1 != null) {
         var1.fetcher.cancel();
      }
   }

   @Override
   public void onDataReady(Object var1) {
      this.cb.onDataFetcherReady(this.sourceKey, var1, this.loadData.fetcher, DataSource.DATA_DISK_CACHE, this.sourceKey);
   }

   @Override
   public void onLoadFailed(Exception var1) {
      this.cb.onDataFetcherFailed(this.sourceKey, var1, this.loadData.fetcher, DataSource.DATA_DISK_CACHE);
   }

   @Override
   public boolean startNext() {
      while (true) {
         List var3 = this.modelLoaders;
         boolean var2 = false;
         if (var3 != null && this.hasNextModelLoader()) {
            this.loadData = null;

            while (!var2 && this.hasNextModelLoader()) {
               var3 = this.modelLoaders;
               int var5 = this.modelLoaderIndex++;
               this.loadData = ((ModelLoader)var3.get(var5))
                  .buildLoadData(this.cacheFile, this.helper.getWidth(), this.helper.getHeight(), this.helper.getOptions());
               if (this.loadData != null && this.helper.hasLoadPath(this.loadData.fetcher.getDataClass())) {
                  this.loadData.fetcher.loadData(this.helper.getPriority(), this);
                  var2 = true;
               }
            }

            return var2;
         }

         int var1 = this.sourceIdIndex + 1;
         this.sourceIdIndex = var1;
         if (var1 >= this.cacheKeys.size()) {
            return false;
         }

         Key var6 = this.cacheKeys.get(this.sourceIdIndex);
         DataCacheKey var4 = new DataCacheKey(var6, this.helper.getSignature());
         File var8 = this.helper.getDiskCache().get(var4);
         this.cacheFile = var8;
         if (var8 != null) {
            this.sourceKey = var6;
            this.modelLoaders = this.helper.getModelLoaders(var8);
            this.modelLoaderIndex = 0;
         }
      }
   }
}
