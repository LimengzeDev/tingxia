package com.google.ar.core;

import android.app.Activity;
import android.content.Context;
import com.google.ar.core.exceptions.FatalException;
import com.google.ar.core.exceptions.UnavailableDeviceNotCompatibleException;
import com.google.ar.core.exceptions.UnavailableUserDeclinedInstallationException;

public class ArCoreApk {
   protected ArCoreApk() {
   }

   public static ArCoreApk getInstance() {
      return j.a();
   }

   public ArCoreApk.Availability checkAvailability(Context var1) {
      throw new UnsupportedOperationException("Stub");
   }

   public ArCoreApk.InstallStatus requestInstall(Activity var1, boolean var2) throws UnavailableDeviceNotCompatibleException, UnavailableUserDeclinedInstallationException {
      throw new UnsupportedOperationException("Stub");
   }

   public ArCoreApk.InstallStatus requestInstall(Activity var1, boolean var2, ArCoreApk.InstallBehavior var3, ArCoreApk.UserMessageType var4) throws UnavailableDeviceNotCompatibleException, UnavailableUserDeclinedInstallationException {
      throw new UnsupportedOperationException("Stub");
   }

   public static enum Availability {
      SUPPORTED_APK_TOO_OLD,
      SUPPORTED_INSTALLED,
      SUPPORTED_NOT_INSTALLED,
      UNKNOWN_CHECKING,
      UNKNOWN_ERROR,
      UNKNOWN_TIMED_OUT,
      UNSUPPORTED_DEVICE_NOT_CAPABLE;

      private static final ArCoreApk.Availability[] $VALUES = $values();
      final int nativeCode;

      private Availability(int var3) {
         this.nativeCode = var3;
      }

      static ArCoreApk.Availability forNumber(int var0) {
         for (ArCoreApk.Availability var4 : values()) {
            if (var4.nativeCode == var0) {
               return var4;
            }
         }

         StringBuilder var5 = new StringBuilder(59);
         var5.append("Unexpected value for native Availability, value=");
         var5.append(var0);
         throw new FatalException(var5.toString());
      }

      public boolean isSupported() {
         return false;
      }

      public boolean isTransient() {
         return false;
      }

      public boolean isUnknown() {
         return false;
      }

      public boolean isUnsupported() {
         return false;
      }
   }

   public static enum InstallBehavior {
      OPTIONAL(1),
      REQUIRED(0);

      private static final ArCoreApk.InstallBehavior[] $VALUES = $values();
      final int nativeCode;

      private InstallBehavior(int var3) {
         this.nativeCode = var3;
      }

      static ArCoreApk.InstallBehavior forNumber(int var0) {
         for (ArCoreApk.InstallBehavior var4 : values()) {
            if (var4.nativeCode == var0) {
               return var4;
            }
         }

         StringBuilder var5 = new StringBuilder(62);
         var5.append("Unexpected value for native InstallBehavior, value=");
         var5.append(var0);
         throw new FatalException(var5.toString());
      }
   }

   public static enum InstallStatus {
      INSTALLED(0),
      INSTALL_REQUESTED(1);

      private static final ArCoreApk.InstallStatus[] $VALUES = $values();
      final int nativeCode;

      private InstallStatus(int var3) {
         this.nativeCode = var3;
      }

      static ArCoreApk.InstallStatus forNumber(int var0) {
         for (ArCoreApk.InstallStatus var4 : values()) {
            if (var4.nativeCode == var0) {
               return var4;
            }
         }

         StringBuilder var5 = new StringBuilder(60);
         var5.append("Unexpected value for native InstallStatus, value=");
         var5.append(var0);
         throw new FatalException(var5.toString());
      }
   }

   public static enum UserMessageType {
      APPLICATION(0),
      FEATURE(1),
      USER_ALREADY_INFORMED(2);

      private static final ArCoreApk.UserMessageType[] $VALUES = $values();
      final int nativeCode;

      private UserMessageType(int var3) {
         this.nativeCode = var3;
      }

      static ArCoreApk.UserMessageType forNumber(int var0) {
         for (ArCoreApk.UserMessageType var4 : values()) {
            if (var4.nativeCode == var0) {
               return var4;
            }
         }

         StringBuilder var5 = new StringBuilder(62);
         var5.append("Unexpected value for native UserMessageType, value=");
         var5.append(var0);
         throw new FatalException(var5.toString());
      }
   }
}
