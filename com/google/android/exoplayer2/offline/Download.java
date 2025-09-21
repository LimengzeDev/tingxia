package com.google.android.exoplayer2.offline;

import com.google.android.exoplayer2.util.Assertions;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

public final class Download {
   public static final int FAILURE_REASON_NONE = 0;
   public static final int FAILURE_REASON_UNKNOWN = 1;
   public static final int STATE_COMPLETED = 3;
   public static final int STATE_DOWNLOADING = 2;
   public static final int STATE_FAILED = 4;
   public static final int STATE_QUEUED = 0;
   public static final int STATE_REMOVING = 5;
   public static final int STATE_RESTARTING = 7;
   public static final int STATE_STOPPED = 1;
   public static final int STOP_REASON_NONE = 0;
   public final long contentLength;
   public final int failureReason;
   final DownloadProgress progress;
   public final DownloadRequest request;
   public final long startTimeMs;
   public final int state;
   public final int stopReason;
   public final long updateTimeMs;

   public Download(DownloadRequest var1, int var2, long var3, long var5, long var7, int var9, int var10) {
      this(var1, var2, var3, var5, var7, var9, var10, new DownloadProgress());
   }

   public Download(DownloadRequest var1, int var2, long var3, long var5, long var7, int var9, int var10, DownloadProgress var11) {
      Assertions.checkNotNull(var11);
      boolean var15 = true;
      boolean var12;
      if (var10 == 0) {
         var12 = true;
      } else {
         var12 = false;
      }

      boolean var13;
      if (var2 != 4) {
         var13 = true;
      } else {
         var13 = false;
      }

      boolean var14;
      if (var12 == var13) {
         var14 = true;
      } else {
         var14 = false;
      }

      Assertions.checkArgument(var14);
      if (var9 != 0) {
         if (var2 != 2 && var2 != 0) {
            var14 = var15;
         } else {
            var14 = false;
         }

         Assertions.checkArgument(var14);
      }

      this.request = var1;
      this.state = var2;
      this.startTimeMs = var3;
      this.updateTimeMs = var5;
      this.contentLength = var7;
      this.stopReason = var9;
      this.failureReason = var10;
      this.progress = var11;
   }

   public long getBytesDownloaded() {
      return this.progress.bytesDownloaded;
   }

   public float getPercentDownloaded() {
      return this.progress.percentDownloaded;
   }

   public boolean isTerminalState() {
      int var1 = this.state;
      boolean var2;
      if (var1 != 3 && var1 != 4) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
   public @interface FailureReason {
   }

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
   public @interface State {
   }
}
