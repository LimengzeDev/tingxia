package com.google.android.exoplayer2.upstream;

import com.google.android.exoplayer2.source.LoadEventInfo;
import com.google.android.exoplayer2.source.MediaLoadData;
import com.google.android.exoplayer2.util.Assertions;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

public interface LoadErrorHandlingPolicy {
   int FALLBACK_TYPE_LOCATION = 1;
   int FALLBACK_TYPE_TRACK = 2;

   LoadErrorHandlingPolicy.FallbackSelection getFallbackSelectionFor(LoadErrorHandlingPolicy.FallbackOptions var1, LoadErrorHandlingPolicy.LoadErrorInfo var2);

   int getMinimumLoadableRetryCount(int var1);

   long getRetryDelayMsFor(LoadErrorHandlingPolicy.LoadErrorInfo var1);

   void onLoadTaskConcluded(long var1);

   public static final class FallbackOptions {
      public final int numberOfExcludedLocations;
      public final int numberOfExcludedTracks;
      public final int numberOfLocations;
      public final int numberOfTracks;

      public FallbackOptions(int var1, int var2, int var3, int var4) {
         this.numberOfLocations = var1;
         this.numberOfExcludedLocations = var2;
         this.numberOfTracks = var3;
         this.numberOfExcludedTracks = var4;
      }

      public boolean isFallbackAvailable(int var1) {
         boolean var2 = false;
         if (var1 == 1 ? this.numberOfLocations - this.numberOfExcludedLocations > 1 : this.numberOfTracks - this.numberOfExcludedTracks > 1) {
            var2 = true;
         }

         return var2;
      }
   }

   public static final class FallbackSelection {
      public final long exclusionDurationMs;
      public final int type;

      public FallbackSelection(int var1, long var2) {
         boolean var4;
         if (var2 >= 0L) {
            var4 = true;
         } else {
            var4 = false;
         }

         Assertions.checkArgument(var4);
         this.type = var1;
         this.exclusionDurationMs = var2;
      }
   }

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.TYPE_USE})
   public @interface FallbackType {
   }

   public static final class LoadErrorInfo {
      public final int errorCount;
      public final IOException exception;
      public final LoadEventInfo loadEventInfo;
      public final MediaLoadData mediaLoadData;

      public LoadErrorInfo(LoadEventInfo var1, MediaLoadData var2, IOException var3, int var4) {
         this.loadEventInfo = var1;
         this.mediaLoadData = var2;
         this.exception = var3;
         this.errorCount = var4;
      }
   }
}
