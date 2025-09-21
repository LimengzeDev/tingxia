package com.bumptech.glide.load.engine.cache;

import java.io.File;

public class DiskLruCacheFactory implements DiskCache.Factory {
   private final DiskLruCacheFactory.CacheDirectoryGetter cacheDirectoryGetter;
   private final long diskCacheSize;

   public DiskLruCacheFactory(DiskLruCacheFactory.CacheDirectoryGetter var1, long var2) {
      this.diskCacheSize = var2;
      this.cacheDirectoryGetter = var1;
   }

   public DiskLruCacheFactory(String var1, long var2) {
      this(new DiskLruCacheFactory.CacheDirectoryGetter(var1) {
         final String val$diskCacheFolder;

         {
            this.val$diskCacheFolder = var1;
         }

         @Override
         public File getCacheDirectory() {
            return new File(this.val$diskCacheFolder);
         }
      }, var2);
   }

   public DiskLruCacheFactory(String var1, String var2, long var3) {
      this(new DiskLruCacheFactory.CacheDirectoryGetter(var1, var2) {
         final String val$diskCacheFolder;
         final String val$diskCacheName;

         {
            this.val$diskCacheFolder = var1;
            this.val$diskCacheName = var2;
         }

         @Override
         public File getCacheDirectory() {
            return new File(this.val$diskCacheFolder, this.val$diskCacheName);
         }
      }, var3);
   }

   @Override
   public DiskCache build() {
      File var1 = this.cacheDirectoryGetter.getCacheDirectory();
      if (var1 == null) {
         return null;
      } else {
         return !var1.isDirectory() && !var1.mkdirs() ? null : DiskLruCacheWrapper.create(var1, this.diskCacheSize);
      }
   }

   public interface CacheDirectoryGetter {
      File getCacheDirectory();
   }
}
