package com.bumptech.glide.load.data;

import android.content.res.AssetManager;
import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import java.io.IOException;

public abstract class AssetPathFetcher<T> implements DataFetcher<T> {
   private static final String TAG = "AssetPathFetcher";
   private final AssetManager assetManager;
   private final String assetPath;
   private T data;

   public AssetPathFetcher(AssetManager var1, String var2) {
      this.assetManager = var1;
      this.assetPath = var2;
   }

   @Override
   public void cancel() {
   }

   @Override
   public void cleanup() {
      Object var1 = this.data;
      if (var1 != null) {
         try {
            this.close((T)var1);
         } catch (IOException var2) {
         }
      }
   }

   protected abstract void close(T var1) throws IOException;

   @Override
   public DataSource getDataSource() {
      return DataSource.LOCAL;
   }

   @Override
   public void loadData(Priority var1, DataFetcher.DataCallback<? super T> var2) {
      try {
         Object var4 = this.loadResource(this.assetManager, this.assetPath);
         this.data = (T)var4;
         var2.onDataReady(var4);
      } catch (IOException var3) {
         if (Log.isLoggable("AssetPathFetcher", 3)) {
            Log.d("AssetPathFetcher", "Failed to load data from asset manager", var3);
         }

         var2.onLoadFailed(var3);
      }
   }

   protected abstract T loadResource(AssetManager var1, String var2) throws IOException;
}
