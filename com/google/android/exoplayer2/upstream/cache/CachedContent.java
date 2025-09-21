package com.google.android.exoplayer2.upstream.cache;

import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.TreeSet;

final class CachedContent {
   private static final String TAG = "CachedContent";
   private final TreeSet<SimpleCacheSpan> cachedSpans;
   public final int id;
   public final String key;
   private final ArrayList<CachedContent.Range> lockedRanges;
   private DefaultContentMetadata metadata;

   public CachedContent(int var1, String var2) {
      this(var1, var2, DefaultContentMetadata.EMPTY);
   }

   public CachedContent(int var1, String var2, DefaultContentMetadata var3) {
      this.id = var1;
      this.key = var2;
      this.metadata = var3;
      this.cachedSpans = new TreeSet<>();
      this.lockedRanges = new ArrayList<>();
   }

   public void addSpan(SimpleCacheSpan var1) {
      this.cachedSpans.add(var1);
   }

   public boolean applyMetadataMutations(ContentMetadataMutations var1) {
      DefaultContentMetadata var2 = this.metadata;
      DefaultContentMetadata var3 = var2.copyWithMutationsApplied(var1);
      this.metadata = var3;
      return var3.equals(var2) ^ true;
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         var1 = var1;
         if (this.id != var1.id || !this.key.equals(var1.key) || !this.cachedSpans.equals(var1.cachedSpans) || !this.metadata.equals(var1.metadata)) {
            var2 = false;
         }

         return var2;
      } else {
         return false;
      }
   }

   public long getCachedBytesLength(long var1, long var3) {
      boolean var12 = true;
      boolean var11;
      if (var1 >= 0L) {
         var11 = true;
      } else {
         var11 = false;
      }

      Assertions.checkArgument(var11);
      if (var3 >= 0L) {
         var11 = var12;
      } else {
         var11 = false;
      }

      Assertions.checkArgument(var11);
      SimpleCacheSpan var13 = this.getSpan(var1, var3);
      var11 = var13.isHoleSpan();
      long var9 = Long.MAX_VALUE;
      if (var11) {
         if (!var13.isOpenEnded()) {
            var9 = var13.length;
         }

         return -Math.min(var9, var3);
      } else {
         long var5 = var1 + var3;
         if (var5 >= 0L) {
            var9 = var5;
         }

         long var7 = var13.position + var13.length;
         var5 = var7;
         if (var7 < var9) {
            Iterator var18 = this.cachedSpans.tailSet(var13, false).iterator();

            do {
               var5 = var7;
               if (!var18.hasNext()) {
                  break;
               }

               SimpleCacheSpan var14 = (SimpleCacheSpan)var18.next();
               if (var14.position > var7) {
                  var5 = var7;
                  break;
               }

               var5 = Math.max(var7, var14.position + var14.length);
               var7 = var5;
            } while (var5 < var9);
         }

         return Math.min(var5 - var1, var3);
      }
   }

   public DefaultContentMetadata getMetadata() {
      return this.metadata;
   }

   public SimpleCacheSpan getSpan(long var1, long var3) {
      SimpleCacheSpan var7 = SimpleCacheSpan.createLookup(this.key, var1);
      SimpleCacheSpan var8 = this.cachedSpans.floor(var7);
      if (var8 != null && var8.position + var8.length > var1) {
         return var8;
      } else {
         var7 = this.cachedSpans.ceiling(var7);
         long var5 = var3;
         if (var7 != null) {
            var5 = var7.position - var1;
            if (var3 != -1L) {
               var5 = Math.min(var5, var3);
            }
         }

         return SimpleCacheSpan.createHole(this.key, var1, var5);
      }
   }

   public TreeSet<SimpleCacheSpan> getSpans() {
      return this.cachedSpans;
   }

   @Override
   public int hashCode() {
      return (this.id * 31 + this.key.hashCode()) * 31 + this.metadata.hashCode();
   }

   public boolean isEmpty() {
      return this.cachedSpans.isEmpty();
   }

   public boolean isFullyLocked(long var1, long var3) {
      for (int var5 = 0; var5 < this.lockedRanges.size(); var5++) {
         if (this.lockedRanges.get(var5).contains(var1, var3)) {
            return true;
         }
      }

      return false;
   }

   public boolean isFullyUnlocked() {
      return this.lockedRanges.isEmpty();
   }

   public boolean lockRange(long var1, long var3) {
      for (int var5 = 0; var5 < this.lockedRanges.size(); var5++) {
         if (this.lockedRanges.get(var5).intersects(var1, var3)) {
            return false;
         }
      }

      this.lockedRanges.add(new CachedContent.Range(var1, var3));
      return true;
   }

   public boolean removeSpan(CacheSpan var1) {
      if (this.cachedSpans.remove(var1)) {
         if (var1.file != null) {
            var1.file.delete();
         }

         return true;
      } else {
         return false;
      }
   }

   public SimpleCacheSpan setLastTouchTimestamp(SimpleCacheSpan var1, long var2, boolean var4) {
      Assertions.checkState(this.cachedSpans.remove(var1));
      File var8 = Assertions.checkNotNull(var1.file);
      File var7 = var8;
      if (var4) {
         var7 = Assertions.checkNotNull(var8.getParentFile());
         long var5 = var1.position;
         var7 = SimpleCacheSpan.getCacheFile(var7, this.id, var5, var2);
         if (!var8.renameTo(var7)) {
            String var9 = String.valueOf(var8);
            String var13 = String.valueOf(var7);
            StringBuilder var10 = new StringBuilder(String.valueOf(var9).length() + 21 + String.valueOf(var13).length());
            var10.append("Failed to rename ");
            var10.append(var9);
            var10.append(" to ");
            var10.append(var13);
            Log.w("CachedContent", var10.toString());
            var7 = var8;
         }
      }

      var1 = var1.copyWithFileAndLastTouchTimestamp(var7, var2);
      this.cachedSpans.add(var1);
      return var1;
   }

   public void unlockRange(long var1) {
      for (int var3 = 0; var3 < this.lockedRanges.size(); var3++) {
         if (this.lockedRanges.get(var3).position == var1) {
            this.lockedRanges.remove(var3);
            return;
         }
      }

      throw new IllegalStateException();
   }

   private static final class Range {
      public final long length;
      public final long position;

      public Range(long var1, long var3) {
         this.position = var1;
         this.length = var3;
      }

      public boolean contains(long var1, long var3) {
         long var9 = this.length;
         boolean var6 = true;
         boolean var5 = true;
         if (var9 == -1L) {
            if (var1 < this.position) {
               var5 = false;
            }

            return var5;
         } else if (var3 == -1L) {
            return false;
         } else {
            long var7 = this.position;
            if (var7 <= var1 && var1 + var3 <= var7 + var9) {
               var5 = var6;
            } else {
               var5 = false;
            }

            return var5;
         }
      }

      public boolean intersects(long var1, long var3) {
         long var5 = this.position;
         boolean var8 = false;
         boolean var7 = false;
         if (var5 <= var1) {
            var3 = this.length;
            if (var3 == -1L || var5 + var3 > var1) {
               var7 = true;
            }

            return var7;
         } else {
            return var3 != -1L && var1 + var3 <= var5 ? var8 : true;
         }
      }
   }
}
