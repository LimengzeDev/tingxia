package com.google.android.exoplayer2.upstream.cache;

import java.io.File;

public class CacheSpan implements Comparable<CacheSpan> {
   public final File file;
   public final boolean isCached;
   public final String key;
   public final long lastTouchTimestamp;
   public final long length;
   public final long position;

   public CacheSpan(String var1, long var2, long var4) {
      this(var1, var2, var4, -9223372036854775807L, null);
   }

   public CacheSpan(String var1, long var2, long var4, long var6, File var8) {
      this.key = var1;
      this.position = var2;
      this.length = var4;
      boolean var9;
      if (var8 != null) {
         var9 = true;
      } else {
         var9 = false;
      }

      this.isCached = var9;
      this.file = var8;
      this.lastTouchTimestamp = var6;
   }

   public int compareTo(CacheSpan var1) {
      if (!this.key.equals(var1.key)) {
         return this.key.compareTo(var1.key);
      } else {
         long var4;
         int var2 = (var4 = this.position - var1.position - 0L) == 0L ? 0 : (var4 < 0L ? -1 : 1);
         byte var3;
         if (var2 == 0) {
            var3 = 0;
         } else if (var2 < 0) {
            var3 = -1;
         } else {
            var3 = 1;
         }

         return var3;
      }
   }

   public boolean isHoleSpan() {
      return this.isCached ^ true;
   }

   public boolean isOpenEnded() {
      boolean var1;
      if (this.length == -1L) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Override
   public String toString() {
      long var1 = this.position;
      long var3 = this.length;
      StringBuilder var5 = new StringBuilder(44);
      var5.append("[");
      var5.append(var1);
      var5.append(", ");
      var5.append(var3);
      var5.append("]");
      return var5.toString();
   }
}
