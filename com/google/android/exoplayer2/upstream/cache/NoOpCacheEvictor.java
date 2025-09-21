package com.google.android.exoplayer2.upstream.cache;

public final class NoOpCacheEvictor implements CacheEvictor {
   @Override
   public void onCacheInitialized() {
   }

   @Override
   public void onSpanAdded(Cache var1, CacheSpan var2) {
   }

   @Override
   public void onSpanRemoved(Cache var1, CacheSpan var2) {
   }

   @Override
   public void onSpanTouched(Cache var1, CacheSpan var2, CacheSpan var3) {
   }

   @Override
   public void onStartFile(Cache var1, String var2, long var3, long var5) {
   }

   @Override
   public boolean requiresCacheSpanTouches() {
      return false;
   }
}
