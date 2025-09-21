package com.danikula.videocache.file;

import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public abstract class LruDiskUsage implements DiskUsage {
   private static final Logger LOG = LoggerFactory.getLogger("LruDiskUsage");
   private final ExecutorService workerThread = Executors.newSingleThreadExecutor();

   private long countTotalSize(List<File> var1) {
      Iterator var4 = var1.iterator();
      long var2 = 0L;

      while (var4.hasNext()) {
         var2 += ((File)var4.next()).length();
      }

      return var2;
   }

   private void touchInBackground(File var1) throws IOException {
      Files.setLastModifiedNow(var1);
      this.trim(Files.getLruListFiles(var1.getParentFile()));
   }

   private void trim(List<File> var1) {
      long var3 = this.countTotalSize(var1);
      int var2 = var1.size();

      for (File var7 : var1) {
         if (!this.accept(var7, var3, var2)) {
            long var5 = var7.length();
            if (var7.delete()) {
               var2--;
               var3 -= var5;
               Logger var8 = LOG;
               StringBuilder var9 = new StringBuilder();
               var9.append("Cache file ");
               var9.append(var7);
               var9.append(" is deleted because it exceeds cache limit");
               var8.info(var9.toString());
            } else {
               Logger var12 = LOG;
               StringBuilder var11 = new StringBuilder();
               var11.append("Error deleting file ");
               var11.append(var7);
               var11.append(" for trimming cache");
               var12.error(var11.toString());
            }
         }
      }
   }

   protected abstract boolean accept(File var1, long var2, int var4);

   @Override
   public void touch(File var1) throws IOException {
      this.workerThread.submit(new LruDiskUsage.TouchCallable(this, var1));
   }

   private class TouchCallable implements Callable<Void> {
      private final File file;
      final LruDiskUsage this$0;

      public TouchCallable(LruDiskUsage var1, File var2) {
         this.this$0 = var1;
         this.file = var2;
      }

      public Void call() throws Exception {
         this.this$0.touchInBackground(this.file);
         return null;
      }
   }
}
