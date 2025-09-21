package com.google.android.exoplayer2.upstream.cache;

final class CacheFileMetadata {
   public final long lastTouchTimestamp;
   public final long length;

   public CacheFileMetadata(long var1, long var3) {
      this.length = var1;
      this.lastTouchTimestamp = var3;
   }
}
