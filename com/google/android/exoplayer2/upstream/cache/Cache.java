package com.google.android.exoplayer2.upstream.cache;

import java.io.File;
import java.io.IOException;
import java.util.NavigableSet;
import java.util.Set;

public interface Cache {
   long UID_UNSET = -1L;

   NavigableSet<CacheSpan> addListener(String var1, Cache.Listener var2);

   void applyContentMetadataMutations(String var1, ContentMetadataMutations var2) throws Cache.CacheException;

   void commitFile(File var1, long var2) throws Cache.CacheException;

   long getCacheSpace();

   long getCachedBytes(String var1, long var2, long var4);

   long getCachedLength(String var1, long var2, long var4);

   NavigableSet<CacheSpan> getCachedSpans(String var1);

   ContentMetadata getContentMetadata(String var1);

   Set<String> getKeys();

   long getUid();

   boolean isCached(String var1, long var2, long var4);

   void release();

   void releaseHoleSpan(CacheSpan var1);

   void removeListener(String var1, Cache.Listener var2);

   void removeResource(String var1);

   void removeSpan(CacheSpan var1);

   File startFile(String var1, long var2, long var4) throws Cache.CacheException;

   CacheSpan startReadWrite(String var1, long var2, long var4) throws InterruptedException, Cache.CacheException;

   CacheSpan startReadWriteNonBlocking(String var1, long var2, long var4) throws Cache.CacheException;

   public static class CacheException extends IOException {
      public CacheException(String var1) {
         super(var1);
      }

      public CacheException(String var1, Throwable var2) {
         super(var1, var2);
      }

      public CacheException(Throwable var1) {
         super(var1);
      }
   }

   public interface Listener {
      void onSpanAdded(Cache var1, CacheSpan var2);

      void onSpanRemoved(Cache var1, CacheSpan var2);

      void onSpanTouched(Cache var1, CacheSpan var2, CacheSpan var3);
   }
}
