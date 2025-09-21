package com.drake.net.component

import android.os.SystemClock
import android.text.format.DateUtils
import android.text.format.Formatter
import com.drake.net.NetConfig

class Progress {
   public final var currentByteCount: Long
      internal final set(<set-?>) {
         this.currentByteCount = var1;
      }

   public final var finish: Boolean
      internal final set(<set-?>) {
         this.finish = var1;
      }

   public final var intervalByteCount: Long
      internal final set(<set-?>) {
         this.intervalByteCount = var1;
      }

   public final var intervalTime: Long
      internal final set(<set-?>) {
         this.intervalTime = var1;
      }

   public final var speedBytes: Long
      public final get() {
         if (this.intervalTime > 0L && this.intervalByteCount > 0L) {
            var var5: Long = this.intervalByteCount * (long)1000 / this.intervalTime;
            this.speedBytes = this.intervalByteCount * (long)1000 / this.intervalTime;
            return var5;
         } else {
            return this.speedBytes;
         }
      }

      internal set
   public final val startElapsedRealtime: Long = SystemClock.elapsedRealtime()
   public final var totalByteCount: Long
      internal final set(<set-?>) {
         this.totalByteCount = var1;
      }



   public fun currentSize(): String {
      var var1: java.lang.String = Formatter.formatFileSize(NetConfig.INSTANCE.getApp(), this.currentByteCount);
      return var1;
   }

   public fun progress(): Int {
      var var1: Int = 100;
      if (!this.finish) {
         if (this.currentByteCount == this.totalByteCount) {
            var1 = 100;
         } else if (this.totalByteCount <= 0L) {
            var1 = 0;
         } else {
            var1 = (int)(this.currentByteCount * (long)100 / this.totalByteCount);
         }
      }

      return var1;
   }

   public fun remainSize(): String {
      var var1: Long = 0L;
      if (this.totalByteCount > 0L) {
         var1 = this.totalByteCount - this.currentByteCount;
      }

      var var5: java.lang.String = Formatter.formatFileSize(NetConfig.INSTANCE.getApp(), var1);
      return var5;
   }

   public fun remainTime(): String {
      var var7: Long = this.getSpeedBytes();
      var var1: Long = 0L;
      if (this.totalByteCount > 0L) {
         if (var7 <= 0L) {
            var1 = 0L;
         } else {
            var1 = (this.totalByteCount - this.currentByteCount) / var7;
         }
      }

      var var9: java.lang.String = DateUtils.formatElapsedTime(var1);
      return var9;
   }

   public fun remainTimeSeconds(): Long {
      var var7: Long = this.getSpeedBytes();
      var var1: Long = 0L;
      if (this.totalByteCount > 0L) {
         if (var7 <= 0L) {
            var1 = 0L;
         } else {
            var1 = (this.totalByteCount - this.currentByteCount) / var7;
         }
      }

      return var1;
   }

   public fun speedSize(): String {
      var var1: java.lang.String = Formatter.formatFileSize(NetConfig.INSTANCE.getApp(), this.getSpeedBytes());
      return var1;
   }

   public override fun toString(): String {
      var var1: StringBuilder = new StringBuilder();
      var1.append("Progress(currentByteCount=");
      var1.append(this.currentByteCount);
      var1.append(", totalByteCount=");
      var1.append(this.totalByteCount);
      var1.append(", finish=");
      var1.append(this.finish);
      var1.append(')');
      return var1.toString();
   }

   public fun totalSize(): String {
      var var1: Long = this.totalByteCount;
      if (this.totalByteCount <= 0L) {
         var1 = 0L;
      }

      var var5: java.lang.String = Formatter.formatFileSize(NetConfig.INSTANCE.getApp(), var1);
      return var5;
   }

   public fun useTime(): String {
      var var1: java.lang.String = DateUtils.formatElapsedTime((SystemClock.elapsedRealtime() - this.startElapsedRealtime) / (long)1000);
      return var1;
   }

   public fun useTimeSeconds(): Long {
      return (SystemClock.elapsedRealtime() - this.startElapsedRealtime) / (long)1000;
   }
}
