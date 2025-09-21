package com.drake.net.interfaces

import com.drake.net.component.Progress

abstract class ProgressListener {
   public final var elapsedTime: Long
      internal set
   public final var interval: Long
      internal set
   public final var intervalByteCount: Long
      internal set

   open fun ProgressListener() {
      this(0L, 1, null);
   }

   open fun ProgressListener(var1: Long) {
      this.interval = var1;
   }

   public abstract fun onProgress(p: Progress) {
   }
}
