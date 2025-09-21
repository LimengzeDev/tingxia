package com.danikula.videocache.file;

import java.io.File;

public class TotalSizeLruDiskUsage extends LruDiskUsage {
   private final long maxSize;

   public TotalSizeLruDiskUsage(long var1) {
      if (var1 > 0L) {
         this.maxSize = var1;
      } else {
         throw new IllegalArgumentException("Max size must be positive number!");
      }
   }

   @Override
   protected boolean accept(File var1, long var2, int var4) {
      boolean var5;
      if (var2 <= this.maxSize) {
         var5 = true;
      } else {
         var5 = false;
      }

      return var5;
   }
}
