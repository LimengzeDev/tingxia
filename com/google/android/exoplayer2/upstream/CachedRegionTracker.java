package com.google.android.exoplayer2.upstream;

import com.google.android.exoplayer2.extractor.ChunkIndex;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.google.android.exoplayer2.upstream.cache.CacheSpan;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import java.util.Arrays;
import java.util.TreeSet;

public final class CachedRegionTracker implements Cache.Listener {
   public static final int CACHED_TO_END = -2;
   public static final int NOT_CACHED = -1;
   private static final String TAG = "CachedRegionTracker";
   private final Cache cache;
   private final String cacheKey;
   private final ChunkIndex chunkIndex;
   private final CachedRegionTracker.Region lookupRegion;
   private final TreeSet<CachedRegionTracker.Region> regions;

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public CachedRegionTracker(Cache var1, String var2, ChunkIndex var3) {
      this.cache = var1;
      this.cacheKey = var2;
      this.chunkIndex = var3;
      this.regions = new TreeSet<>();
      this.lookupRegion = new CachedRegionTracker.Region(0L, 0L);
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label146: {
         try {
            var24 = var1.addListener(var2, this).descendingIterator();
         } catch (Throwable var22) {
            var10000 = var22;
            boolean var10001 = false;
            break label146;
         }

         while (true) {
            try {
               if (var24.hasNext()) {
                  this.mergeSpan((CacheSpan)var24.next());
                  continue;
               }
            } catch (Throwable var23) {
               var10000 = var23;
               boolean var26 = false;
               break;
            }

            try {
               // $VF: monitorexit
               return;
            } catch (Throwable var21) {
               var10000 = var21;
               boolean var27 = false;
               break;
            }
         }
      }

      while (true) {
         Throwable var25 = var10000;

         try {
            // $VF: monitorexit
            throw var25;
         } catch (Throwable var20) {
            var10000 = var20;
            boolean var28 = false;
            continue;
         }
      }
   }

   private void mergeSpan(CacheSpan var1) {
      CachedRegionTracker.Region var5 = new CachedRegionTracker.Region(var1.position, var1.position + var1.length);
      CachedRegionTracker.Region var7 = this.regions.floor(var5);
      CachedRegionTracker.Region var6 = this.regions.ceiling(var5);
      boolean var4 = this.regionsConnect(var7, var5);
      if (this.regionsConnect(var5, var6)) {
         if (var4) {
            var7.endOffset = var6.endOffset;
            var7.endOffsetIndex = var6.endOffsetIndex;
         } else {
            var5.endOffset = var6.endOffset;
            var5.endOffsetIndex = var6.endOffsetIndex;
            this.regions.add(var5);
         }

         this.regions.remove(var6);
      } else if (var4) {
         var7.endOffset = var5.endOffset;
         int var2 = var7.endOffsetIndex;

         while (var2 < this.chunkIndex.length - 1) {
            long[] var10 = this.chunkIndex.offsets;
            int var3 = var2 + 1;
            if (var10[var3] > var7.endOffset) {
               break;
            }

            var2 = var3;
         }

         var7.endOffsetIndex = var2;
      } else {
         int var9 = Arrays.binarySearch(this.chunkIndex.offsets, var5.endOffset);
         int var8 = var9;
         if (var9 < 0) {
            var8 = -var9 - 2;
         }

         var5.endOffsetIndex = var8;
         this.regions.add(var5);
      }
   }

   private boolean regionsConnect(CachedRegionTracker.Region var1, CachedRegionTracker.Region var2) {
      boolean var3;
      if (var1 != null && var2 != null && var1.endOffset == var2.startOffset) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public int getRegionEndTimeMs(long var1) {
      synchronized (this){} // $VF: monitorenter 

      label179: {
         Throwable var10000;
         label183: {
            CachedRegionTracker.Region var7;
            try {
               this.lookupRegion.startOffset = var1;
               var7 = this.regions.floor(this.lookupRegion);
            } catch (Throwable var27) {
               var10000 = var27;
               boolean var10001 = false;
               break label183;
            }

            if (var7 == null) {
               break label179;
            }

            try {
               if (var1 > var7.endOffset || var7.endOffsetIndex == -1) {
                  break label179;
               }
            } catch (Throwable var26) {
               var10000 = var26;
               boolean var33 = false;
               break label183;
            }

            int var3;
            label165: {
               int var4;
               long var5;
               try {
                  var3 = var7.endOffsetIndex;
                  if (var3 != this.chunkIndex.length - 1) {
                     break label165;
                  }

                  var5 = var7.endOffset;
                  var1 = this.chunkIndex.offsets[var3];
                  var4 = this.chunkIndex.sizes[var3];
               } catch (Throwable var25) {
                  var10000 = var25;
                  boolean var34 = false;
                  break label183;
               }

               if (var5 == var1 + (long)var4) {
                  // $VF: monitorexit
                  return -2;
               }
            }

            try {
               var1 = this.chunkIndex.durationsUs[var3] * (var7.endOffset - this.chunkIndex.offsets[var3]) / (long)this.chunkIndex.sizes[var3];
               var1 = (this.chunkIndex.timesUs[var3] + var1) / 1000L;
            } catch (Throwable var24) {
               var10000 = var24;
               boolean var35 = false;
               break label183;
            }

            var3 = (int)var1;
            // $VF: monitorexit
            return var3;
         }

         Throwable var32 = var10000;
         // $VF: monitorexit
         throw var32;
      }

      // $VF: monitorexit
      return -1;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void onSpanAdded(Cache var1, CacheSpan var2) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.mergeSpan(var2);
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void onSpanRemoved(Cache var1, CacheSpan var2) {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label212: {
         try {
            var36 = new CachedRegionTracker.Region(var2.position, var2.position + var2.length);
            var38 = this.regions.floor(var36);
         } catch (Throwable var35) {
            var10000 = var35;
            boolean var10001 = false;
            break label212;
         }

         label209:
         if (var38 == null) {
            try {
               Log.e("CachedRegionTracker", "Removed a span we were not aware of");
            } catch (Throwable var31) {
               var10000 = var31;
               boolean var40 = false;
               break label209;
            }

            // $VF: monitorexit
            return;
         } else {
            label216: {
               label217: {
                  int var4;
                  CachedRegionTracker.Region var5;
                  try {
                     this.regions.remove(var38);
                     if (var38.startOffset >= var36.startOffset) {
                        break label217;
                     }

                     var5 = new CachedRegionTracker.Region(var38.startOffset, var36.startOffset);
                     var4 = Arrays.binarySearch(this.chunkIndex.offsets, var5.endOffset);
                  } catch (Throwable var34) {
                     var10000 = var34;
                     boolean var41 = false;
                     break label216;
                  }

                  int var3 = var4;
                  if (var4 < 0) {
                     var3 = -var4 - 2;
                  }

                  try {
                     var5.endOffsetIndex = var3;
                     this.regions.add(var5);
                  } catch (Throwable var33) {
                     var10000 = var33;
                     boolean var42 = false;
                     break label216;
                  }
               }

               try {
                  if (var38.endOffset > var36.endOffset) {
                     CachedRegionTracker.Region var39 = new CachedRegionTracker.Region(var36.endOffset + 1L, var38.endOffset);
                     var39.endOffsetIndex = var38.endOffsetIndex;
                     this.regions.add(var39);
                  }
               } catch (Throwable var32) {
                  var10000 = var32;
                  boolean var43 = false;
                  break label216;
               }

               // $VF: monitorexit
               return;
            }
         }
      }

      Throwable var37 = var10000;
      // $VF: monitorexit
      throw var37;
   }

   @Override
   public void onSpanTouched(Cache var1, CacheSpan var2, CacheSpan var3) {
   }

   public void release() {
      this.cache.removeListener(this.cacheKey, this);
   }

   private static class Region implements Comparable<CachedRegionTracker.Region> {
      public long endOffset;
      public int endOffsetIndex;
      public long startOffset;

      public Region(long var1, long var3) {
         this.startOffset = var1;
         this.endOffset = var3;
      }

      public int compareTo(CachedRegionTracker.Region var1) {
         return Util.compareLong(this.startOffset, var1.startOffset);
      }
   }
}
