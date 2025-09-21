package com.google.android.gms.common.internal;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.DialogInterface.OnClickListener;
import android.os.Build;
import android.util.Log;
import androidx.fragment.app.Fragment;
import com.google.android.gms.common.api.internal.LifecycleFragment;

public abstract class zag implements OnClickListener {
   public static zag zab(Activity var0, Intent var1, int var2) {
      return new zad(var1, var0, var2);
   }

   public static zag zac(Fragment var0, Intent var1, int var2) {
      return new zae(var1, var0, var2);
   }

   public static zag zad(LifecycleFragment var0, Intent var1, int var2) {
      return new zaf(var1, var0, 2);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final void onClick(DialogInterface var1, int var2) {
      label104: {
         Throwable var10000;
         label106: {
            ActivityNotFoundException var4;
            try {
               try {
                  this.zaa();
                  break label104;
               } catch (ActivityNotFoundException var19) {
                  var4 = var19;
               }
            } catch (Throwable var20) {
               var10000 = var20;
               boolean var10001 = false;
               break label106;
            }

            String var3 = "Failed to start resolution intent.";

            label96: {
               try {
                  if (!Build.FINGERPRINT.contains("generic")) {
                     break label96;
                  }
               } catch (Throwable var18) {
                  var10000 = var18;
                  boolean var22 = false;
                  break label106;
               }

               var3 = "Failed to start resolution intent. This may occur when resolving Google Play services connection issues on emulators with Google APIs but not Google Play Store.";
            }

            try {
               Log.e("DialogRedirect", var3, var4);
            } catch (Throwable var17) {
               var10000 = var17;
               boolean var23 = false;
               break label106;
            }

            var1.dismiss();
            return;
         }

         Throwable var21 = var10000;
         var1.dismiss();
         throw var21;
      }

      var1.dismiss();
   }

   protected abstract void zaa();
}
