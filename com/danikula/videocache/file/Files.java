package com.danikula.videocache.file;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

class Files {
   private static final Logger LOG = LoggerFactory.getLogger("Files");

   static List<File> getLruListFiles(File var0) {
      LinkedList var1 = new LinkedList();
      File[] var2 = var0.listFiles();
      Object var3 = var1;
      if (var2 != null) {
         var3 = Arrays.asList(var2);
         Collections.sort((List<File>)var3, new Files.LastModifiedComparator());
      }

      return (List<File>)var3;
   }

   static void makeDir(File var0) throws IOException {
      if (var0.exists()) {
         if (!var0.isDirectory()) {
            StringBuilder var1 = new StringBuilder();
            var1.append("File ");
            var1.append(var0);
            var1.append(" is not directory!");
            throw new IOException(var1.toString());
         }
      } else if (!var0.mkdirs()) {
         throw new IOException(String.format("Directory %s can't be created", var0.getAbsolutePath()));
      }
   }

   static void modify(File var0) throws IOException {
      long var2 = var0.length();
      if (var2 == 0L) {
         recreateZeroSizeFile(var0);
      } else {
         RandomAccessFile var4 = new RandomAccessFile(var0, "rwd");
         var4.seek(--var2);
         byte var1 = var4.readByte();
         var4.seek(var2);
         var4.write(var1);
         var4.close();
      }
   }

   private static void recreateZeroSizeFile(File var0) throws IOException {
      if (!var0.delete() || !var0.createNewFile()) {
         StringBuilder var1 = new StringBuilder();
         var1.append("Error recreate zero-size file ");
         var1.append(var0);
         throw new IOException(var1.toString());
      }
   }

   static void setLastModifiedNow(File var0) throws IOException {
      if (var0.exists()) {
         long var1 = System.currentTimeMillis();
         if (!var0.setLastModified(var1)) {
            modify(var0);
            if (var0.lastModified() < var1) {
               LOG.warn("Last modified date {} is not set for file {}", new Date(var0.lastModified()), var0.getAbsolutePath());
            }
         }
      }
   }

   private static final class LastModifiedComparator implements Comparator<File> {
      private LastModifiedComparator() {
      }

      private int compareLong(long var1, long var3) {
         long var7;
         int var5 = (var7 = var1 - var3) == 0L ? 0 : (var7 < 0L ? -1 : 1);
         byte var6;
         if (var5 < 0) {
            var6 = -1;
         } else if (var5 == 0) {
            var6 = 0;
         } else {
            var6 = 1;
         }

         return var6;
      }

      public int compare(File var1, File var2) {
         return this.compareLong(var1.lastModified(), var2.lastModified());
      }
   }
}
