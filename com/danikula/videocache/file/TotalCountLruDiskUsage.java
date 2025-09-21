package com.danikula.videocache.file;

import java.io.File;

public class TotalCountLruDiskUsage extends LruDiskUsage {
   private final int maxCount;

   public TotalCountLruDiskUsage(int var1) {
      if (var1 > 0) {
         this.maxCount = var1;
      } else {
         throw new IllegalArgumentException("Max count must be positive number!");
      }
   }

   @Override
   protected boolean accept(File var1, long var2, int var4) {
      boolean var5;
      if (var4 <= this.maxCount) {
         var5 = true;
      } else {
         var5 = false;
      }

      return var5;
   }
}
