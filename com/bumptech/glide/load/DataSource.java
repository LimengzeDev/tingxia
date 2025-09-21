package com.bumptech.glide.load;

public enum DataSource {
   DATA_DISK_CACHE,
   LOCAL,
   MEMORY_CACHE,
   REMOTE,
   RESOURCE_DISK_CACHE;
   private static final DataSource[] $VALUES;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      DataSource var4 = new DataSource();
      LOCAL = var4;
      DataSource var2 = new DataSource();
      REMOTE = var2;
      DataSource var0 = new DataSource();
      DATA_DISK_CACHE = var0;
      DataSource var3 = new DataSource();
      RESOURCE_DISK_CACHE = var3;
      DataSource var1 = new DataSource();
      MEMORY_CACHE = var1;
      $VALUES = new DataSource[]{var4, var2, var0, var3, var1};
   }
}
