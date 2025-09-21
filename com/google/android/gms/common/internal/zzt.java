package com.google.android.gms.common.internal;

import android.content.Intent;
import android.net.Uri;
import android.net.Uri.Builder;
import android.text.TextUtils;

public final class zzt {
   private static final Uri zza;
   private static final Uri zzb;

   static {
      Uri var0 = Uri.parse("https://plus.google.com/");
      zza = var0;
      zzb = var0.buildUpon().appendPath("circles").appendPath("find").build();
   }

   public static Intent zza() {
      Intent var0 = new Intent("com.google.android.clockwork.home.UPDATE_ANDROID_WEAR_ACTION");
      var0.setPackage("com.google.android.wearable.app");
      return var0;
   }

   public static Intent zzb(String var0, String var1) {
      Intent var3 = new Intent("android.intent.action.VIEW");
      Builder var2 = Uri.parse("market://details").buildUpon().appendQueryParameter("id", "com.google.android.gms");
      if (!TextUtils.isEmpty(var1)) {
         var2.appendQueryParameter("pcampaignid", var1);
      }

      var3.setData(var2.build());
      var3.setPackage("com.android.vending");
      var3.addFlags(524288);
      return var3;
   }

   public static Intent zzc(String var0) {
      Uri var2 = Uri.fromParts("package", "com.google.android.gms", null);
      Intent var1 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
      var1.setData(var2);
      return var1;
   }
}
