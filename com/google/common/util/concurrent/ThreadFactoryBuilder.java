package com.google.common.util.concurrent;

import com.google.common.base.Preconditions;
import com.google.errorprone.annotations.CheckReturnValue;
import java.lang.Thread.UncaughtExceptionHandler;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public final class ThreadFactoryBuilder {
   @CheckForNull
   private ThreadFactory backingThreadFactory;
   @CheckForNull
   private Boolean daemon;
   @CheckForNull
   private String nameFormat = null;
   @CheckForNull
   private Integer priority;
   @CheckForNull
   private UncaughtExceptionHandler uncaughtExceptionHandler;

   public ThreadFactoryBuilder() {
      this.daemon = null;
      this.priority = null;
      this.uncaughtExceptionHandler = null;
      this.backingThreadFactory = null;
   }

   private static ThreadFactory doBuild(ThreadFactoryBuilder var0) {
      String var5 = var0.nameFormat;
      Boolean var3 = var0.daemon;
      Integer var2 = var0.priority;
      UncaughtExceptionHandler var4 = var0.uncaughtExceptionHandler;
      ThreadFactory var6 = var0.backingThreadFactory;
      if (var6 == null) {
         var6 = Executors.defaultThreadFactory();
      }

      AtomicLong var1;
      if (var5 != null) {
         var1 = new AtomicLong(0L);
      } else {
         var1 = null;
      }

      return new ThreadFactory(var6, var5, var1, var3, var2, var4) {
         final ThreadFactory val$backingThreadFactory;
         final AtomicLong val$count;
         final Boolean val$daemon;
         final String val$nameFormat;
         final Integer val$priority;
         final UncaughtExceptionHandler val$uncaughtExceptionHandler;

         {
            this.val$backingThreadFactory = var1;
            this.val$nameFormat = var2;
            this.val$count = var3;
            this.val$daemon = var4;
            this.val$priority = var5;
            this.val$uncaughtExceptionHandler = var6;
         }

         @Override
         public Thread newThread(Runnable var1) {
            Thread var4 = this.val$backingThreadFactory.newThread(var1);
            String var3 = this.val$nameFormat;
            if (var3 != null) {
               AtomicLong var2 = this.val$count;
               Objects.requireNonNull(var2);
               var4.setName(ThreadFactoryBuilder.format(var3, var2.getAndIncrement()));
            }

            Boolean var5 = this.val$daemon;
            if (var5 != null) {
               var4.setDaemon(var5);
            }

            Integer var6 = this.val$priority;
            if (var6 != null) {
               var4.setPriority(var6);
            }

            UncaughtExceptionHandler var7 = this.val$uncaughtExceptionHandler;
            if (var7 != null) {
               var4.setUncaughtExceptionHandler(var7);
            }

            return var4;
         }
      };
   }

   private static String format(String var0, Object... var1) {
      return String.format(Locale.ROOT, var0, var1);
   }

   @CheckReturnValue
   public ThreadFactory build() {
      return doBuild(this);
   }

   public ThreadFactoryBuilder setDaemon(boolean var1) {
      this.daemon = var1;
      return this;
   }

   public ThreadFactoryBuilder setNameFormat(String var1) {
      format(var1, 0);
      this.nameFormat = var1;
      return this;
   }

   public ThreadFactoryBuilder setPriority(int var1) {
      boolean var3 = false;
      boolean var2;
      if (var1 >= 1) {
         var2 = true;
      } else {
         var2 = false;
      }

      Preconditions.checkArgument(var2, "Thread priority (%s) must be >= %s", var1, 1);
      var2 = var3;
      if (var1 <= 10) {
         var2 = true;
      }

      Preconditions.checkArgument(var2, "Thread priority (%s) must be <= %s", var1, 10);
      this.priority = var1;
      return this;
   }

   public ThreadFactoryBuilder setThreadFactory(ThreadFactory var1) {
      this.backingThreadFactory = Preconditions.checkNotNull(var1);
      return this;
   }

   public ThreadFactoryBuilder setUncaughtExceptionHandler(UncaughtExceptionHandler var1) {
      this.uncaughtExceptionHandler = Preconditions.checkNotNull(var1);
      return this;
   }
}
