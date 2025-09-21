package com.google.android.exoplayer2.upstream;

import com.google.android.exoplayer2.ParserException;
import java.io.FileNotFoundException;
import java.io.IOException;

public class DefaultLoadErrorHandlingPolicy implements LoadErrorHandlingPolicy {
   private static final int DEFAULT_BEHAVIOR_MIN_LOADABLE_RETRY_COUNT = -1;
   public static final long DEFAULT_LOCATION_EXCLUSION_MS = 300000L;
   public static final int DEFAULT_MIN_LOADABLE_RETRY_COUNT = 3;
   public static final int DEFAULT_MIN_LOADABLE_RETRY_COUNT_PROGRESSIVE_LIVE = 6;
   @Deprecated
   public static final long DEFAULT_TRACK_BLACKLIST_MS = 60000L;
   public static final long DEFAULT_TRACK_EXCLUSION_MS = 60000L;
   private final int minimumLoadableRetryCount;

   public DefaultLoadErrorHandlingPolicy() {
      this(-1);
   }

   public DefaultLoadErrorHandlingPolicy(int var1) {
      this.minimumLoadableRetryCount = var1;
   }

   @Override
   public LoadErrorHandlingPolicy.FallbackSelection getFallbackSelectionFor(
      LoadErrorHandlingPolicy.FallbackOptions var1, LoadErrorHandlingPolicy.LoadErrorInfo var2
   ) {
      if (!this.isEligibleForFallback(var2.exception)) {
         return null;
      } else if (var1.isFallbackAvailable(1)) {
         return new LoadErrorHandlingPolicy.FallbackSelection(1, 300000L);
      } else {
         return var1.isFallbackAvailable(2) ? new LoadErrorHandlingPolicy.FallbackSelection(2, 60000L) : null;
      }
   }

   @Override
   public int getMinimumLoadableRetryCount(int var1) {
      int var2 = this.minimumLoadableRetryCount;
      if (var2 == -1) {
         byte var3;
         if (var1 == 7) {
            var3 = 6;
         } else {
            var3 = 3;
         }

         return var3;
      } else {
         return var2;
      }
   }

   @Override
   public long getRetryDelayMsFor(LoadErrorHandlingPolicy.LoadErrorInfo var1) {
      IOException var4 = var1.exception;
      long var2;
      if (!(var4 instanceof ParserException)
         && !(var4 instanceof FileNotFoundException)
         && !(var4 instanceof HttpDataSource.CleartextNotPermittedException)
         && !(var4 instanceof Loader.UnexpectedLoaderException)
         && !DataSourceException.isCausedByPositionOutOfRange(var4)) {
         var2 = (long)Math.min((var1.errorCount - 1) * 1000, 5000);
      } else {
         var2 = -9223372036854775807L;
      }

      return var2;
   }

   protected boolean isEligibleForFallback(IOException var1) {
      boolean var3 = var1 instanceof HttpDataSource.InvalidResponseCodeException;
      boolean var2 = false;
      if (!var3) {
         return false;
      } else {
         HttpDataSource.InvalidResponseCodeException var4 = (HttpDataSource.InvalidResponseCodeException)var1;
         if (var4.responseCode == 403
            || var4.responseCode == 404
            || var4.responseCode == 410
            || var4.responseCode == 416
            || var4.responseCode == 500
            || var4.responseCode == 503) {
            var2 = true;
         }

         return var2;
      }
   }
}
