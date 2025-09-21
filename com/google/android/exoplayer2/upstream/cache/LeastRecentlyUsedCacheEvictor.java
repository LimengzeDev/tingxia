package com.google.android.exoplayer2.upstream.cache;

import java.util.TreeSet;

public final class LeastRecentlyUsedCacheEvictor implements CacheEvictor {
   private long currentSize;
   private final TreeSet<CacheSpan> leastRecentlyUsed;
   private final long maxBytes;

   public LeastRecentlyUsedCacheEvictor(long var1) {
      this.maxBytes = var1;
      this.leastRecentlyUsed = new TreeSet<>(LeastRecentlyUsedCacheEvictor$$ExternalSyntheticLambda0.INSTANCE);
   }

   private static int compare(CacheSpan var0, CacheSpan var1) {
      if (var0.lastTouchTimestamp - var1.lastTouchTimestamp == 0L) {
         return var0.compareTo(var1);
      } else {
         byte var2;
         if (var0.lastTouchTimestamp < var1.lastTouchTimestamp) {
            var2 = -1;
         } else {
            var2 = 1;
         }

         return var2;
      }
   }

   private void evictCache(Cache var1, long var2) {
      while (this.currentSize + var2 > this.maxBytes && !this.leastRecentlyUsed.isEmpty()) {
         var1.removeSpan(this.leastRecentlyUsed.first());
      }
   }

   @Override
   public void onCacheInitialized() {
   }

   @Override
   public void onSpanAdded(Cache var1, CacheSpan var2) {
      this.leastRecentlyUsed.add(var2);
      this.currentSize = this.currentSize + var2.length;
      this.evictCache(var1, 0L);
   }

   @Override
   public void onSpanRemoved(Cache var1, CacheSpan var2) {
      this.leastRecentlyUsed.remove(var2);
      this.currentSize = this.currentSize - var2.length;
   }

   @Override
   public void onSpanTouched(Cache var1, CacheSpan var2, CacheSpan var3) {
      this.onSpanRemoved(var1, var2);
      this.onSpanAdded(var1, var3);
   }

   @Override
   public void onStartFile(Cache var1, String var2, long var3, long var5) {
      if (var5 != -1L) {
         this.evictCache(var1, var5);
      }
   }

   @Override
   public boolean requiresCacheSpanTouches() {
      return true;
   }
}
