package com.drake.net.utils

import android.content.Context
import android.net.ConnectivityManager
import android.net.Network
import android.os.Build.VERSION

public fun Context.isNetworking(): Boolean {
   var var4: Any = var0.getApplicationContext().getSystemService("connectivity");
   var var3: ConnectivityManager = var4 as ConnectivityManager;
   if (VERSION.SDK_INT >= 23) {
      var4 = var3.getActiveNetwork();
      if (var4 == null) {
         return false;
      }

      var4 = var3.getNetworkCapabilities((Network)var4);
      if (var4 == null) {
         return false;
      }

      if (var4.hasTransport(1) || var4.hasTransport(0) || var4.hasTransport(3)) {
         return true;
      }
   } else {
      var4 = var3.getActiveNetworkInfo();
      if (var4 != null && var4.isConnected()) {
         return true;
      }
   }

   return false;
}

