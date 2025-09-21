package com.google.firebase.internal;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.pm.PackageManager.NameNotFoundException;
import android.os.Build.VERSION;
import androidx.core.content.ContextCompat;
import com.google.firebase.DataCollectionDefaultChange;
import com.google.firebase.events.Event;
import com.google.firebase.events.Publisher;

public class DataCollectionConfigStorage {
   public static final String DATA_COLLECTION_DEFAULT_ENABLED = "firebase_data_collection_default_enabled";
   private static final String FIREBASE_APP_PREFS = "com.google.firebase.common.prefs:";
   private boolean dataCollectionDefaultEnabled;
   private final Context deviceProtectedContext;
   private final Publisher publisher;
   private final SharedPreferences sharedPreferences;

   public DataCollectionConfigStorage(Context var1, String var2, Publisher var3) {
      Context var4 = directBootSafe(var1);
      this.deviceProtectedContext = var4;
      StringBuilder var5 = new StringBuilder();
      var5.append("com.google.firebase.common.prefs:");
      var5.append(var2);
      this.sharedPreferences = var4.getSharedPreferences(var5.toString(), 0);
      this.publisher = var3;
      this.dataCollectionDefaultEnabled = this.readAutoDataCollectionEnabled();
   }

   private static Context directBootSafe(Context var0) {
      return VERSION.SDK_INT < 24 ? var0 : ContextCompat.createDeviceProtectedStorageContext(var0);
   }

   private boolean readAutoDataCollectionEnabled() {
      return this.sharedPreferences.contains("firebase_data_collection_default_enabled")
         ? this.sharedPreferences.getBoolean("firebase_data_collection_default_enabled", true)
         : this.readManifestDataCollectionEnabled();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private boolean readManifestDataCollectionEnabled() {
      PackageManager var2;
      try {
         var2 = this.deviceProtectedContext.getPackageManager();
      } catch (NameNotFoundException var5) {
         boolean var10001 = false;
         return true;
      }

      if (var2 != null) {
         try {
            var6 = var2.getApplicationInfo(this.deviceProtectedContext.getPackageName(), 128);
         } catch (NameNotFoundException var4) {
            boolean var7 = false;
            return true;
         }

         if (var6 != null) {
            try {
               if (var6.metaData != null && var6.metaData.containsKey("firebase_data_collection_default_enabled")) {
                  return var6.metaData.getBoolean("firebase_data_collection_default_enabled");
               }
            } catch (NameNotFoundException var3) {
               boolean var8 = false;
            }
         }
      }

      return true;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void updateDataCollectionDefaultEnabled(boolean var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         if (this.dataCollectionDefaultEnabled != var1) {
            this.dataCollectionDefaultEnabled = var1;
            Publisher var4 = this.publisher;
            DataCollectionDefaultChange var2 = new DataCollectionDefaultChange(var1);
            Event var3 = new Event<>(DataCollectionDefaultChange.class, var2);
            var4.publish(var3);
         }
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean isEnabled() {
      synchronized (this){} // $VF: monitorenter 

      boolean var1;
      try {
         var1 = this.dataCollectionDefaultEnabled;
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void setEnabled(Boolean var1) {
      label43: {
         synchronized (this){} // $VF: monitorenter 
         Throwable var10000;
         if (var1 == null) {
            label39:
            try {
               this.sharedPreferences.edit().remove("firebase_data_collection_default_enabled").apply();
               this.updateDataCollectionDefaultEnabled(this.readManifestDataCollectionEnabled());
               break label43;
            } catch (Throwable var7) {
               var10000 = var7;
               boolean var10001 = false;
               break label39;
            }
         } else {
            label41:
            try {
               boolean var2 = Boolean.TRUE.equals(var1);
               this.sharedPreferences.edit().putBoolean("firebase_data_collection_default_enabled", var2).apply();
               this.updateDataCollectionDefaultEnabled(var2);
               break label43;
            } catch (Throwable var8) {
               var10000 = var8;
               boolean var10 = false;
               break label41;
            }
         }

         Throwable var9 = var10000;
         // $VF: monitorexit
         throw var9;
      }

      // $VF: monitorexit
   }
}
