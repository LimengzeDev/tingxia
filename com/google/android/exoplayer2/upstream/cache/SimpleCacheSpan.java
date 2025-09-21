package com.google.android.exoplayer2.upstream.cache;

import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.io.File;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

final class SimpleCacheSpan extends CacheSpan {
   private static final Pattern CACHE_FILE_PATTERN_V1 = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v1\\.exo$", 32);
   private static final Pattern CACHE_FILE_PATTERN_V2 = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v2\\.exo$", 32);
   private static final Pattern CACHE_FILE_PATTERN_V3 = Pattern.compile("^(\\d+)\\.(\\d+)\\.(\\d+)\\.v3\\.exo$", 32);
   static final String COMMON_SUFFIX = ".exo";
   private static final String SUFFIX = ".v3.exo";

   private SimpleCacheSpan(String var1, long var2, long var4, long var6, File var8) {
      super(var1, var2, var4, var6, var8);
   }

   public static SimpleCacheSpan createCacheEntry(File var0, long var1, long var3, CachedContentIndex var5) {
      String var8 = var0.getName();
      if (!var8.endsWith(".v3.exo")) {
         var0 = upgradeFile(var0, var5);
         if (var0 == null) {
            return null;
         }

         var8 = var0.getName();
      }

      Matcher var10 = CACHE_FILE_PATTERN_V3.matcher(var8);
      if (!var10.matches()) {
         return null;
      } else {
         String var9 = var5.getKeyForId(Integer.parseInt(Assertions.checkNotNull(var10.group(1))));
         if (var9 == null) {
            return null;
         } else {
            if (var1 == -1L) {
               var1 = var0.length();
            }

            if (var1 == 0L) {
               return null;
            } else {
               long var6 = Long.parseLong(Assertions.checkNotNull(var10.group(2)));
               if (var3 == -9223372036854775807L) {
                  var3 = Long.parseLong(Assertions.checkNotNull(var10.group(3)));
               }

               return new SimpleCacheSpan(var9, var6, var1, var3, var0);
            }
         }
      }
   }

   public static SimpleCacheSpan createCacheEntry(File var0, long var1, CachedContentIndex var3) {
      return createCacheEntry(var0, var1, -9223372036854775807L, var3);
   }

   public static SimpleCacheSpan createHole(String var0, long var1, long var3) {
      return new SimpleCacheSpan(var0, var1, var3, -9223372036854775807L, null);
   }

   public static SimpleCacheSpan createLookup(String var0, long var1) {
      return new SimpleCacheSpan(var0, var1, -1L, -9223372036854775807L, null);
   }

   public static File getCacheFile(File var0, int var1, long var2, long var4) {
      StringBuilder var6 = new StringBuilder(60);
      var6.append(var1);
      var6.append(".");
      var6.append(var2);
      var6.append(".");
      var6.append(var4);
      var6.append(".v3.exo");
      return new File(var0, var6.toString());
   }

   private static File upgradeFile(File var0, CachedContentIndex var1) {
      String var2 = var0.getName();
      Matcher var3 = CACHE_FILE_PATTERN_V2.matcher(var2);
      if (var3.matches()) {
         var2 = Util.unescapeFileName(Assertions.checkNotNull(var3.group(1)));
      } else {
         var3 = CACHE_FILE_PATTERN_V1.matcher(var2);
         if (var3.matches()) {
            var2 = Assertions.checkNotNull(var3.group(1));
         } else {
            var2 = null;
         }
      }

      if (var2 == null) {
         return null;
      } else {
         File var4 = getCacheFile(
            Assertions.checkStateNotNull(var0.getParentFile()),
            var1.assignIdForKey(var2),
            Long.parseLong(Assertions.checkNotNull(var3.group(2))),
            Long.parseLong(Assertions.checkNotNull(var3.group(3)))
         );
         return !var0.renameTo(var4) ? null : var4;
      }
   }

   public SimpleCacheSpan copyWithFileAndLastTouchTimestamp(File var1, long var2) {
      Assertions.checkState(this.isCached);
      return new SimpleCacheSpan(this.key, this.position, this.length, var2, var1);
   }
}
