package com.google.android.exoplayer2;

import android.content.Context;
import android.os.PowerManager;
import android.os.PowerManager.WakeLock;
import com.google.android.exoplayer2.util.Log;

final class WakeLockManager {
   private static final String TAG = "WakeLockManager";
   private static final String WAKE_LOCK_TAG = "ExoPlayer:WakeLockManager";
   private boolean enabled;
   private final PowerManager powerManager;
   private boolean stayAwake;
   private WakeLock wakeLock;

   public WakeLockManager(Context var1) {
      this.powerManager = (PowerManager)var1.getApplicationContext().getSystemService("power");
   }

   private void updateWakeLock() {
      WakeLock var1 = this.wakeLock;
      if (var1 != null) {
         if (this.enabled && this.stayAwake) {
            var1.acquire();
         } else {
            var1.release();
         }
      }
   }

   public void setEnabled(boolean var1) {
      if (var1 && this.wakeLock == null) {
         PowerManager var2 = this.powerManager;
         if (var2 == null) {
            Log.w("WakeLockManager", "PowerManager is null, therefore not creating the WakeLock.");
            return;
         }

         WakeLock var3 = var2.newWakeLock(1, "ExoPlayer:WakeLockManager");
         this.wakeLock = var3;
         var3.setReferenceCounted(false);
      }

      this.enabled = var1;
      this.updateWakeLock();
   }

   public void setStayAwake(boolean var1) {
      this.stayAwake = var1;
      this.updateWakeLock();
   }
}
