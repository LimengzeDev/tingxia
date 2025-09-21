package com.google.android.exoplayer2.scheduler;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.PowerManager;
import android.os.Parcelable.Creator;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

public final class Requirements implements Parcelable {
   public static final Creator<Requirements> CREATOR = new Creator<Requirements>() {
      public Requirements createFromParcel(Parcel var1) {
         return new Requirements(var1.readInt());
      }

      public Requirements[] newArray(int var1) {
         return new Requirements[var1];
      }
   };
   public static final int DEVICE_CHARGING = 8;
   public static final int DEVICE_IDLE = 4;
   public static final int DEVICE_STORAGE_NOT_LOW = 16;
   public static final int NETWORK = 1;
   public static final int NETWORK_UNMETERED = 2;
   private final int requirements;

   public Requirements(int var1) {
      int var2 = var1;
      if ((var1 & 2) != 0) {
         var2 = var1 | 1;
      }

      this.requirements = var2;
   }

   private int getNotMetNetworkRequirements(Context var1) {
      if (!this.isNetworkRequired()) {
         return 0;
      } else {
         ConnectivityManager var2 = (ConnectivityManager)Assertions.checkNotNull(var1.getSystemService("connectivity"));
         NetworkInfo var3 = var2.getActiveNetworkInfo();
         if (var3 == null || !var3.isConnected() || !isInternetConnectivityValidated(var2)) {
            return this.requirements & 3;
         } else {
            return this.isUnmeteredNetworkRequired() && var2.isActiveNetworkMetered() ? 2 : 0;
         }
      }
   }

   private boolean isDeviceCharging(Context var1) {
      Intent var4 = var1.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
      boolean var3 = false;
      if (var4 == null) {
         return false;
      } else {
         int var2 = var4.getIntExtra("status", -1);
         if (var2 == 2 || var2 == 5) {
            var3 = true;
         }

         return var3;
      }
   }

   private boolean isDeviceIdle(Context var1) {
      PowerManager var4 = (PowerManager)Assertions.checkNotNull(var1.getSystemService("power"));
      int var2 = Util.SDK_INT;
      boolean var3 = true;
      if (var2 >= 23) {
         var3 = var4.isDeviceIdleMode();
      } else if (Util.SDK_INT >= 20 ? var4.isInteractive() : var4.isScreenOn()) {
         var3 = false;
      }

      return var3;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private static boolean isInternetConnectivityValidated(ConnectivityManager var0) {
      int var1 = Util.SDK_INT;
      boolean var2 = true;
      if (var1 < 24) {
         return true;
      } else {
         Network var4 = var0.getActiveNetwork();
         if (var4 == null) {
            return false;
         } else {
            try {
               var7 = var0.getNetworkCapabilities(var4);
            } catch (SecurityException var6) {
               boolean var10001 = false;
               return var2;
            }

            if (var7 != null) {
               boolean var3;
               try {
                  var3 = var7.hasCapability(16);
               } catch (SecurityException var5) {
                  boolean var8 = false;
                  return var2;
               }

               if (var3) {
                  return var2;
               }
            }

            return false;
         }
      }
   }

   private boolean isStorageNotLow(Context var1) {
      boolean var2;
      if (var1.registerReceiver(null, new IntentFilter("android.intent.action.DEVICE_STORAGE_LOW")) == null) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public boolean checkRequirements(Context var1) {
      boolean var2;
      if (this.getNotMetRequirements(var1) == 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public int describeContents() {
      return 0;
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         if (this.requirements != ((Requirements)var1).requirements) {
            var2 = false;
         }

         return var2;
      } else {
         return false;
      }
   }

   public Requirements filterRequirements(int var1) {
      int var2 = this.requirements;
      var1 &= var2;
      Requirements var3;
      if (var1 == var2) {
         var3 = this;
      } else {
         var3 = new Requirements(var1);
      }

      return var3;
   }

   public int getNotMetRequirements(Context var1) {
      int var2 = this.getNotMetNetworkRequirements(var1);
      int var3 = var2;
      if (this.isChargingRequired()) {
         var3 = var2;
         if (!this.isDeviceCharging(var1)) {
            var3 = var2 | 8;
         }
      }

      var2 = var3;
      if (this.isIdleRequired()) {
         var2 = var3;
         if (!this.isDeviceIdle(var1)) {
            var2 = var3 | 4;
         }
      }

      var3 = var2;
      if (this.isStorageNotLowRequired()) {
         var3 = var2;
         if (!this.isStorageNotLow(var1)) {
            var3 = var2 | 16;
         }
      }

      return var3;
   }

   public int getRequirements() {
      return this.requirements;
   }

   @Override
   public int hashCode() {
      return this.requirements;
   }

   public boolean isChargingRequired() {
      boolean var1;
      if ((this.requirements & 8) != 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isIdleRequired() {
      boolean var1;
      if ((this.requirements & 4) != 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isNetworkRequired() {
      int var1 = this.requirements;
      boolean var2 = true;
      if ((var1 & 1) == 0) {
         var2 = false;
      }

      return var2;
   }

   public boolean isStorageNotLowRequired() {
      boolean var1;
      if ((this.requirements & 16) != 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isUnmeteredNetworkRequired() {
      boolean var1;
      if ((this.requirements & 2) != 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public void writeToParcel(Parcel var1, int var2) {
      var1.writeInt(this.requirements);
   }

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
   public @interface RequirementFlags {
   }
}
