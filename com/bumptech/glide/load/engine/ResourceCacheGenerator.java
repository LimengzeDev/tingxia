package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.load.model.ModelLoader;
import java.io.File;
import java.util.List;

class ResourceCacheGenerator implements DataFetcherGenerator, DataFetcher.DataCallback<Object> {
   private File cacheFile;
   private final DataFetcherGenerator.FetcherReadyCallback cb;
   private ResourceCacheKey currentKey;
   private final DecodeHelper<?> helper;
   private volatile ModelLoader.LoadData<?> loadData;
   private int modelLoaderIndex;
   private List<ModelLoader<File, ?>> modelLoaders;
   private int resourceClassIndex = -1;
   private int sourceIdIndex;
   private Key sourceKey;

   ResourceCacheGenerator(DecodeHelper<?> var1, DataFetcherGenerator.FetcherReadyCallback var2) {
      this.helper = var1;
      this.cb = var2;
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
      this.cb.onDataFetcherReady(this.sourceKey, var1, this.loadData.fetcher, DataSource.RESOURCE_DISK_CACHE, this.currentKey);
   }

   @Override
   public void onLoadFailed(Exception var1) {
      this.cb.onDataFetcherFailed(this.currentKey, var1, this.loadData.fetcher, DataSource.RESOURCE_DISK_CACHE);
   }

   @Override
   public boolean startNext() {
      List var5 = this.helper.getCacheKeys();
      boolean var3 = var5.isEmpty();
      boolean var2 = false;
      if (var3) {
         return false;
      } else {
         List var4 = this.helper.getRegisteredResourceClasses();
         if (var4.isEmpty()) {
            if (File.class.equals(this.helper.getTranscodeClass())) {
               return false;
            } else {
               StringBuilder var12 = new StringBuilder();
               var12.append("Failed to find any load path from ");
               var12.append(this.helper.getModelClass());
               var12.append(" to ");
               var12.append(this.helper.getTranscodeClass());
               throw new IllegalStateException(var12.toString());
            }
         } else {
            while (this.modelLoaders == null || !this.hasNextModelLoader()) {
               int var1 = this.resourceClassIndex + 1;
               this.resourceClassIndex = var1;
               if (var1 >= var4.size()) {
                  var1 = this.sourceIdIndex + 1;
                  this.sourceIdIndex = var1;
                  if (var1 >= var5.size()) {
                     return false;
                  }

                  this.resourceClassIndex = 0;
               }

               Key var6 = (Key)var5.get(this.sourceIdIndex);
               Class var7 = (Class)var4.get(this.resourceClassIndex);
               Transformation var8 = this.helper.getTransformation(var7);
               this.currentKey = new ResourceCacheKey(
                  this.helper.getArrayPool(),
                  var6,
                  this.helper.getSignature(),
                  this.helper.getWidth(),
                  this.helper.getHeight(),
                  var8,
                  var7,
                  this.helper.getOptions()
               );
               File var13 = this.helper.getDiskCache().get(this.currentKey);
               this.cacheFile = var13;
               if (var13 != null) {
                  this.sourceKey = var6;
                  this.modelLoaders = this.helper.getModelLoaders(var13);
                  this.modelLoaderIndex = 0;
               }
            }

            this.loadData = null;

            while (!var2 && this.hasNextModelLoader()) {
               var4 = this.modelLoaders;
               int var10 = this.modelLoaderIndex++;
               this.loadData = ((ModelLoader)var4.get(var10))
                  .buildLoadData(this.cacheFile, this.helper.getWidth(), this.helper.getHeight(), this.helper.getOptions());
               if (this.loadData != null && this.helper.hasLoadPath(this.loadData.fetcher.getDataClass())) {
                  this.loadData.fetcher.loadData(this.helper.getPriority(), this);
                  var2 = true;
               }
            }

            return var2;
         }
      }
   }
}
