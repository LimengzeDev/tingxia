package com.google.firebase.database.connection.util;

import com.google.firebase.database.logging.LogWrapper;
import com.google.firebase.database.logging.Logger;
import java.util.Random;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public class RetryHelper {
   private long currentRetryDelay;
   private final ScheduledExecutorService executorService;
   private final double jitterFactor;
   private boolean lastWasSuccess;
   private final LogWrapper logger;
   private final long maxRetryDelay;
   private final long minRetryDelayAfterFailure;
   private final Random random = new Random();
   private final double retryExponent;
   private ScheduledFuture<?> scheduledRetry;

   private RetryHelper(ScheduledExecutorService var1, LogWrapper var2, long var3, long var5, double var7, double var9) {
      this.lastWasSuccess = true;
      this.executorService = var1;
      this.logger = var2;
      this.minRetryDelayAfterFailure = var3;
      this.maxRetryDelay = var5;
      this.retryExponent = var7;
      this.jitterFactor = var9;
   }

   public void cancel() {
      if (this.scheduledRetry != null) {
         this.logger.debug("Cancelling existing retry attempt");
         this.scheduledRetry.cancel(false);
         this.scheduledRetry = null;
      } else {
         this.logger.debug("No existing retry attempt to cancel");
      }

      this.currentRetryDelay = 0L;
   }

   public void retry(Runnable var1) {
      var1 = new Runnable(this, var1) {
         final RetryHelper this$0;
         final Runnable val$runnable;

         {
            this.this$0 = var1;
            this.val$runnable = var2;
         }

         @Override
         public void run() {
            this.this$0.scheduledRetry = null;
            this.val$runnable.run();
         }
      };
      if (this.scheduledRetry != null) {
         this.logger.debug("Cancelling previous scheduled retry");
         this.scheduledRetry.cancel(false);
         this.scheduledRetry = null;
      }

      boolean var6 = this.lastWasSuccess;
      long var4 = 0L;
      if (!var6) {
         var4 = this.currentRetryDelay;
         if (var4 == 0L) {
            this.currentRetryDelay = this.minRetryDelayAfterFailure;
         } else {
            this.currentRetryDelay = Math.min((long)((double)var4 * this.retryExponent), this.maxRetryDelay);
         }

         double var2 = this.jitterFactor;
         var4 = this.currentRetryDelay;
         var4 = (long)((1.0 - var2) * (double)var4 + var2 * (double)var4 * this.random.nextDouble());
      }

      this.lastWasSuccess = false;
      this.logger.debug("Scheduling retry in %dms", var4);
      this.scheduledRetry = this.executorService.schedule(var1, var4, TimeUnit.MILLISECONDS);
   }

   public void setMaxDelay() {
      this.currentRetryDelay = this.maxRetryDelay;
   }

   public void signalSuccess() {
      this.lastWasSuccess = true;
      this.currentRetryDelay = 0L;
   }

   public static class Builder {
      private double jitterFactor;
      private final LogWrapper logger;
      private long minRetryDelayAfterFailure = 1000L;
      private double retryExponent;
      private long retryMaxDelay;
      private final ScheduledExecutorService service;

      public Builder(ScheduledExecutorService var1, Logger var2, String var3) {
         this.jitterFactor = 0.5;
         this.retryMaxDelay = 30000L;
         this.retryExponent = 1.3;
         this.service = var1;
         this.logger = new LogWrapper(var2, var3);
      }

      public RetryHelper build() {
         return new RetryHelper(this.service, this.logger, this.minRetryDelayAfterFailure, this.retryMaxDelay, this.retryExponent, this.jitterFactor);
      }

      public RetryHelper.Builder withJitterFactor(double var1) {
         if (!(var1 < 0.0) && !(var1 > 1.0)) {
            this.jitterFactor = var1;
            return this;
         } else {
            StringBuilder var3 = new StringBuilder();
            var3.append("Argument out of range: ");
            var3.append(var1);
            throw new IllegalArgumentException(var3.toString());
         }
      }

      public RetryHelper.Builder withMaxDelay(long var1) {
         this.retryMaxDelay = var1;
         return this;
      }

      public RetryHelper.Builder withMinDelayAfterFailure(long var1) {
         this.minRetryDelayAfterFailure = var1;
         return this;
      }

      public RetryHelper.Builder withRetryExponent(double var1) {
         this.retryExponent = var1;
         return this;
      }
   }
}
