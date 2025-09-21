package com.umeng.commonsdk.statistics.internal;

import android.content.Context;
import android.content.SharedPreferences;
import com.umeng.commonsdk.statistics.common.MLog;

public class StatTracer implements b {
   private static final String KEY_CLIENT_REQUEST_FAILED = "failed_requests ";
   private static final String KEY_CLIENT_REQUEST_LATENCY = "last_request_spent_ms";
   private static final String KEY_CLIENT_REQUEST_SUCCESS = "successful_request";
   private static final String KEY_CLIENT_REQUEST_TIME = "last_request_time";
   private static final String KEY_FIRST_ACTIVATE_TIME = "first_activate_time";
   private static final String KEY_LAST_REQ = "last_req";
   private static Context mContext;
   private final int MAX_REQUEST_LIMIT = 3600000;
   private long firstActivateTime;
   private long lastRequestTime = 0L;
   public int mFailedRequest;
   private int mLastRequestLatency;
   public long mLastSuccessfulRequestTime;
   public int mSuccessfulRequest;

   private StatTracer() {
      this.firstActivateTime = 0L;
      this.init();
   }

   public static StatTracer getInstance(Context var0) {
      if (mContext == null) {
         if (var0 != null) {
            mContext = var0.getApplicationContext();
         } else {
            MLog.e("inside StatTracer. please check context. context must not be null!");
         }
      }

      return StatTracer.a.a;
   }

   private void init() {
      SharedPreferences var1 = PreferenceWrapper.getDefault(mContext);
      this.mSuccessfulRequest = var1.getInt("successful_request", 0);
      this.mFailedRequest = var1.getInt("failed_requests ", 0);
      this.mLastRequestLatency = var1.getInt("last_request_spent_ms", 0);
      this.mLastSuccessfulRequestTime = var1.getLong("last_request_time", 0L);
      this.lastRequestTime = var1.getLong("last_req", 0L);
   }

   public long getFirstActivateTime() {
      SharedPreferences var3 = PreferenceWrapper.getDefault(mContext);
      long var1 = PreferenceWrapper.getDefault(mContext).getLong("first_activate_time", 0L);
      this.firstActivateTime = var1;
      if (var1 == 0L) {
         this.firstActivateTime = System.currentTimeMillis();
         var3.edit().putLong("first_activate_time", this.firstActivateTime).commit();
      }

      return this.firstActivateTime;
   }

   public long getLastReqTime() {
      return this.lastRequestTime;
   }

   public int getLastRequestLatency() {
      int var2 = this.mLastRequestLatency;
      int var1 = var2;
      if (var2 > 3600000) {
         var1 = 3600000;
      }

      return var1;
   }

   public boolean isFirstRequest() {
      boolean var1;
      if (this.mLastSuccessfulRequestTime == 0L) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public void logFailedRequest() {
      this.mFailedRequest++;
   }

   public void logRequestEnd() {
      this.mLastRequestLatency = (int)(System.currentTimeMillis() - this.lastRequestTime);
   }

   public void logRequestStart() {
      this.lastRequestTime = System.currentTimeMillis();
   }

   public void logSuccessfulRequest(boolean var1) {
      this.mSuccessfulRequest++;
      if (var1) {
         this.mLastSuccessfulRequestTime = this.lastRequestTime;
      }
   }

   @Override
   public void onRequestEnd() {
      this.logRequestEnd();
   }

   @Override
   public void onRequestFailed() {
      this.logFailedRequest();
   }

   @Override
   public void onRequestStart() {
      this.logRequestStart();
   }

   @Override
   public void onRequestSucceed(boolean var1) {
      this.logSuccessfulRequest(var1);
   }

   public void saveSate() {
      PreferenceWrapper.getDefault(mContext)
         .edit()
         .putInt("successful_request", this.mSuccessfulRequest)
         .putInt("failed_requests ", this.mFailedRequest)
         .putInt("last_request_spent_ms", this.mLastRequestLatency)
         .putLong("last_req", this.lastRequestTime)
         .putLong("last_request_time", this.mLastSuccessfulRequestTime)
         .commit();
   }

   private static class a {
      public static final StatTracer a = new StatTracer();
   }
}
