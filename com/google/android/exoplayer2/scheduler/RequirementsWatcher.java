package com.google.android.exoplayer2.scheduler;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Handler;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;

public final class RequirementsWatcher {
   private final Context context;
   private final Handler handler;
   private final RequirementsWatcher.Listener listener;
   private RequirementsWatcher.NetworkCallback networkCallback;
   private int notMetRequirements;
   private RequirementsWatcher.DeviceStatusChangeReceiver receiver;
   private final Requirements requirements;

   public RequirementsWatcher(Context var1, RequirementsWatcher.Listener var2, Requirements var3) {
      this.context = var1.getApplicationContext();
      this.listener = var2;
      this.requirements = var3;
      this.handler = Util.createHandlerForCurrentOrMainLooper();
   }

   private void checkRequirements() {
      int var1 = this.requirements.getNotMetRequirements(this.context);
      if (this.notMetRequirements != var1) {
         this.notMetRequirements = var1;
         this.listener.onRequirementsStateChanged(this, var1);
      }
   }

   private void recheckNotMetNetworkRequirements() {
      if ((this.notMetRequirements & 3) != 0) {
         this.checkRequirements();
      }
   }

   private void registerNetworkCallbackV24() {
      ConnectivityManager var2 = (ConnectivityManager)Assertions.checkNotNull((ConnectivityManager)this.context.getSystemService("connectivity"));
      RequirementsWatcher.NetworkCallback var1 = new RequirementsWatcher.NetworkCallback(this);
      this.networkCallback = var1;
      var2.registerDefaultNetworkCallback(var1);
   }

   private void unregisterNetworkCallbackV24() {
      ((ConnectivityManager)Assertions.checkNotNull((ConnectivityManager)this.context.getSystemService("connectivity")))
         .unregisterNetworkCallback((android.net.ConnectivityManager.NetworkCallback)Assertions.checkNotNull(this.networkCallback));
      this.networkCallback = null;
   }

   public Requirements getRequirements() {
      return this.requirements;
   }

   public int start() {
      this.notMetRequirements = this.requirements.getNotMetRequirements(this.context);
      IntentFilter var1 = new IntentFilter();
      if (this.requirements.isNetworkRequired()) {
         if (Util.SDK_INT >= 24) {
            this.registerNetworkCallbackV24();
         } else {
            var1.addAction("android.net.conn.CONNECTIVITY_CHANGE");
         }
      }

      if (this.requirements.isChargingRequired()) {
         var1.addAction("android.intent.action.ACTION_POWER_CONNECTED");
         var1.addAction("android.intent.action.ACTION_POWER_DISCONNECTED");
      }

      if (this.requirements.isIdleRequired()) {
         if (Util.SDK_INT >= 23) {
            var1.addAction("android.os.action.DEVICE_IDLE_MODE_CHANGED");
         } else {
            var1.addAction("android.intent.action.SCREEN_ON");
            var1.addAction("android.intent.action.SCREEN_OFF");
         }
      }

      if (this.requirements.isStorageNotLowRequired()) {
         var1.addAction("android.intent.action.DEVICE_STORAGE_LOW");
         var1.addAction("android.intent.action.DEVICE_STORAGE_OK");
      }

      RequirementsWatcher.DeviceStatusChangeReceiver var2 = new RequirementsWatcher.DeviceStatusChangeReceiver(this);
      this.receiver = var2;
      this.context.registerReceiver(var2, var1, null, this.handler);
      return this.notMetRequirements;
   }

   public void stop() {
      this.context.unregisterReceiver((BroadcastReceiver)Assertions.checkNotNull(this.receiver));
      this.receiver = null;
      if (Util.SDK_INT >= 24 && this.networkCallback != null) {
         this.unregisterNetworkCallbackV24();
      }
   }

   private class DeviceStatusChangeReceiver extends BroadcastReceiver {
      final RequirementsWatcher this$0;

      private DeviceStatusChangeReceiver(RequirementsWatcher var1) {
         this.this$0 = var1;
      }

      public void onReceive(Context var1, Intent var2) {
         if (!this.isInitialStickyBroadcast()) {
            this.this$0.checkRequirements();
         }
      }
   }

   public interface Listener {
      void onRequirementsStateChanged(RequirementsWatcher var1, int var2);
   }

   private final class NetworkCallback extends android.net.ConnectivityManager.NetworkCallback {
      private boolean networkValidated;
      private boolean receivedCapabilitiesChange;
      final RequirementsWatcher this$0;

      private NetworkCallback(RequirementsWatcher var1) {
         this.this$0 = var1;
      }

      private void postCheckRequirements() {
         this.this$0.handler.post(new RequirementsWatcher$NetworkCallback$$ExternalSyntheticLambda0(this));
      }

      private void postRecheckNotMetNetworkRequirements() {
         this.this$0.handler.post(new RequirementsWatcher$NetworkCallback$$ExternalSyntheticLambda1(this));
      }

      public void onAvailable(Network var1) {
         this.postCheckRequirements();
      }

      public void onBlockedStatusChanged(Network var1, boolean var2) {
         if (!var2) {
            this.postRecheckNotMetNetworkRequirements();
         }
      }

      public void onCapabilitiesChanged(Network var1, NetworkCapabilities var2) {
         boolean var3 = var2.hasCapability(16);
         if (!this.receivedCapabilitiesChange || this.networkValidated != var3) {
            this.receivedCapabilitiesChange = true;
            this.networkValidated = var3;
            this.postCheckRequirements();
         } else if (var3) {
            this.postRecheckNotMetNetworkRequirements();
         }
      }

      public void onLost(Network var1) {
         this.postCheckRequirements();
      }
   }
}
