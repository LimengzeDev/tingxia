package com.google.android.exoplayer2;

import android.content.Context;
import android.net.wifi.WifiManager;
import android.net.wifi.WifiManager.WifiLock;
import com.google.android.exoplayer2.util.Log;

final class WifiLockManager {
   private static final String TAG = "WifiLockManager";
   private static final String WIFI_LOCK_TAG = "ExoPlayer:WifiLockManager";
   private boolean enabled;
   private boolean stayAwake;
   private WifiLock wifiLock;
   private final WifiManager wifiManager;

   public WifiLockManager(Context var1) {
      this.wifiManager = (WifiManager)var1.getApplicationContext().getSystemService("wifi");
   }

   private void updateWifiLock() {
      WifiLock var1 = this.wifiLock;
      if (var1 != null) {
         if (this.enabled && this.stayAwake) {
            var1.acquire();
         } else {
            var1.release();
         }
      }
   }

   public void setEnabled(boolean var1) {
      if (var1 && this.wifiLock == null) {
         WifiManager var2 = this.wifiManager;
         if (var2 == null) {
            Log.w("WifiLockManager", "WifiManager is null, therefore not creating the WifiLock.");
            return;
         }

         WifiLock var3 = var2.createWifiLock(3, "ExoPlayer:WifiLockManager");
         this.wifiLock = var3;
         var3.setReferenceCounted(false);
      }

      this.enabled = var1;
      this.updateWifiLock();
   }

   public void setStayAwake(boolean var1) {
      this.stayAwake = var1;
      this.updateWifiLock();
   }
}
