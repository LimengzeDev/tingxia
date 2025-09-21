package com.google.android.gms.common.api;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.DialogInterface.OnCancelListener;
import android.content.IntentSender.SendIntentException;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.internal.GoogleApiManager;
import com.google.android.gms.common.internal.Preconditions;

public class GoogleApiActivity extends Activity implements OnCancelListener {
   protected int zaa = 0;

   public static Intent zaa(Context var0, PendingIntent var1, int var2, boolean var3) {
      Intent var4 = new Intent(var0, GoogleApiActivity.class);
      var4.putExtra("pending_intent", var1);
      var4.putExtra("failing_client_id", var2);
      var4.putExtra("notify_manager", var3);
      return var4;
   }

   private final void zab() {
      Bundle var3 = this.getIntent().getExtras();
      if (var3 == null) {
         Log.e("GoogleApiActivity", "Activity started without extras");
         this.finish();
      } else {
         PendingIntent var2 = (PendingIntent)var3.get("pending_intent");
         Integer var4 = (Integer)var3.get("error_code");
         if (var2 == null && var4 == null) {
            Log.e("GoogleApiActivity", "Activity started without resolution");
            this.finish();
         } else if (var2 != null) {
            try {
               this.startIntentSenderForResult(var2.getIntentSender(), 1, null, 0, 0, 0);
               this.zaa = 1;
            } catch (ActivityNotFoundException var5) {
               if (var3.getBoolean("notify_manager", true)) {
                  GoogleApiManager.zam(this).zaz(new ConnectionResult(22, null), this.getIntent().getIntExtra("failing_client_id", -1));
               } else {
                  String var7 = var2.toString();
                  StringBuilder var9 = new StringBuilder(var7.length() + 36);
                  var9.append("Activity not found while launching ");
                  var9.append(var7);
                  var9.append(".");
                  String var10 = var9.toString();
                  String var8 = var10;
                  if (Build.FINGERPRINT.contains("generic")) {
                     var8 = var10.concat(
                        " This may occur when resolving Google Play services connection issues on emulators with Google APIs but not Google Play Store."
                     );
                  }

                  Log.e("GoogleApiActivity", var8, var5);
               }

               this.zaa = 1;
               this.finish();
            } catch (SendIntentException var6) {
               Log.e("GoogleApiActivity", "Failed to launch pendingIntent", var6);
               this.finish();
            }
         } else {
            int var1 = Preconditions.checkNotNull(var4);
            GoogleApiAvailability.getInstance().showErrorDialogFragment(this, var1, 2, this);
            this.zaa = 1;
         }
      }
   }

   protected final void onActivityResult(int var1, int var2, Intent var3) {
      super.onActivityResult(var1, var2, var3);
      if (var1 == 1) {
         boolean var4 = this.getIntent().getBooleanExtra("notify_manager", true);
         this.zaa = 0;
         this.setResult(var2, var3);
         if (var4) {
            GoogleApiManager var5 = GoogleApiManager.zam(this);
            if (var2 != -1) {
               if (var2 == 0) {
                  var5.zaz(new ConnectionResult(13, null), this.getIntent().getIntExtra("failing_client_id", -1));
               }
            } else {
               var5.zaA();
            }
         }
      } else if (var1 == 2) {
         this.zaa = 0;
         this.setResult(var2, var3);
      }

      this.finish();
   }

   public final void onCancel(DialogInterface var1) {
      this.zaa = 0;
      this.setResult(0);
      this.finish();
   }

   protected final void onCreate(Bundle var1) {
      super.onCreate(var1);
      if (var1 != null) {
         this.zaa = var1.getInt("resolution");
      }

      if (this.zaa != 1) {
         this.zab();
      }
   }

   protected final void onSaveInstanceState(Bundle var1) {
      var1.putInt("resolution", this.zaa);
      super.onSaveInstanceState(var1);
   }
}
