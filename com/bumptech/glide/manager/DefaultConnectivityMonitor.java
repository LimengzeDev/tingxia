package com.bumptech.glide.manager;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.util.Log;
import com.bumptech.glide.util.Preconditions;

final class DefaultConnectivityMonitor implements ConnectivityMonitor {
   private static final String TAG = "ConnectivityMonitor";
   private final BroadcastReceiver connectivityReceiver = new BroadcastReceiver(this) {
      final DefaultConnectivityMonitor this$0;

      {
         this.this$0 = var1;
      }

      public void onReceive(Context var1, Intent var2) {
         boolean var3 = this.this$0.isConnected;
         DefaultConnectivityMonitor var5 = this.this$0;
         var5.isConnected = var5.isConnected(var1);
         if (var3 != this.this$0.isConnected) {
            if (Log.isLoggable("ConnectivityMonitor", 3)) {
               StringBuilder var4 = new StringBuilder();
               var4.append("connectivity changed, isConnected: ");
               var4.append(this.this$0.isConnected);
               Log.d("ConnectivityMonitor", var4.toString());
            }

            this.this$0.listener.onConnectivityChanged(this.this$0.isConnected);
         }
      }
   };
   private final Context context;
   boolean isConnected;
   private boolean isRegistered;
   final ConnectivityMonitor.ConnectivityListener listener;

   DefaultConnectivityMonitor(Context var1, ConnectivityMonitor.ConnectivityListener var2) {
      this.context = var1.getApplicationContext();
      this.listener = var2;
   }

   private void register() {
      if (!this.isRegistered) {
         this.isConnected = this.isConnected(this.context);

         try {
            Context var1 = this.context;
            BroadcastReceiver var3 = this.connectivityReceiver;
            IntentFilter var2 = new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
            var1.registerReceiver(var3, var2);
            this.isRegistered = true;
         } catch (SecurityException var4) {
            if (Log.isLoggable("ConnectivityMonitor", 5)) {
               Log.w("ConnectivityMonitor", "Failed to register", var4);
            }
         }
      }
   }

   private void unregister() {
      if (this.isRegistered) {
         this.context.unregisterReceiver(this.connectivityReceiver);
         this.isRegistered = false;
      }
   }

   boolean isConnected(Context var1) {
      ConnectivityManager var4 = Preconditions.checkNotNull((ConnectivityManager)var1.getSystemService("connectivity"));
      boolean var2 = true;

      try {
         var5 = var4.getActiveNetworkInfo();
      } catch (RuntimeException var3) {
         if (Log.isLoggable("ConnectivityMonitor", 5)) {
            Log.w("ConnectivityMonitor", "Failed to determine connectivity status when connectivity changed", var3);
         }

         return true;
      }

      if (var5 == null || !var5.isConnected()) {
         var2 = false;
      }

      return var2;
   }

   @Override
   public void onDestroy() {
   }

   @Override
   public void onStart() {
      this.register();
   }

   @Override
   public void onStop() {
      this.unregister();
   }
}
