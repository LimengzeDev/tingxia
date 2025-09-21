package com.lxj.xpopup.util;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.PackageManager.NameNotFoundException;
import android.net.Uri;
import android.os.Bundle;
import android.os.Build.VERSION;
import android.provider.Settings;
import android.provider.Settings.System;
import android.util.Log;
import android.view.MotionEvent;
import androidx.core.content.ContextCompat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public final class XPermission {
   private static List<String> PERMISSIONS;
   private static XPermission sInstance;
   private static XPermission.SimpleCallback sSimpleCallback4DrawOverlays;
   private static XPermission.SimpleCallback sSimpleCallback4WriteSettings;
   private Context context;
   private XPermission.FullCallback mFullCallback;
   private XPermission.OnRationaleListener mOnRationaleListener;
   private Set<String> mPermissions;
   private List<String> mPermissionsDenied;
   private List<String> mPermissionsDeniedForever;
   private List<String> mPermissionsGranted;
   private List<String> mPermissionsRequest;
   private XPermission.SimpleCallback mSimpleCallback;
   private XPermission.ThemeCallback mThemeCallback;

   private XPermission(Context var1, String... var2) {
      sInstance = this;
      this.context = var1;
      this.prepare(var2);
   }

   public static XPermission create(Context var0, String... var1) {
      XPermission var2 = sInstance;
      if (var2 == null) {
         return new XPermission(var0, var1);
      } else {
         var2.context = var0;
         var2.prepare(var1);
         return sInstance;
      }
   }

   public static XPermission getInstance() {
      return sInstance;
   }

   private void getPermissionsStatus(Activity var1) {
      for (String var3 : this.mPermissionsRequest) {
         if (this.isGranted(var3)) {
            this.mPermissionsGranted.add(var3);
         } else {
            this.mPermissionsDenied.add(var3);
            if (!var1.shouldShowRequestPermissionRationale(var3)) {
               this.mPermissionsDeniedForever.add(var3);
            }
         }
      }
   }

   private boolean isGranted(String var1) {
      boolean var2;
      if (VERSION.SDK_INT >= 23 && ContextCompat.checkSelfPermission(this.context, var1) != 0) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   private boolean isIntentAvailable(Intent var1) {
      boolean var2;
      if (this.context.getPackageManager().queryIntentActivities(var1, 65536).size() > 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   private void onRequestPermissionsResult(Activity var1) {
      this.getPermissionsStatus(var1);
      this.requestCallback();
   }

   private void prepare(String... var1) {
      this.mPermissions = new LinkedHashSet<>();
      PERMISSIONS = this.getPermissions();
      if (var1 != null) {
         int var4 = var1.length;

         for (int var2 = 0; var2 < var4; var2++) {
            for (String var7 : PermissionConstants.getPermissions(var1[var2])) {
               if (PERMISSIONS.contains(var7)) {
                  this.mPermissions.add(var7);
               }
            }
         }
      }
   }

   private boolean rationale(Activity var1) {
      XPermission.OnRationaleListener var4 = this.mOnRationaleListener;
      boolean var2 = false;
      boolean var3 = false;
      if (var4 != null) {
         Iterator var5 = this.mPermissionsRequest.iterator();

         while (true) {
            var2 = var3;
            if (!var5.hasNext()) {
               break;
            }

            if (var1.shouldShowRequestPermissionRationale((String)var5.next())) {
               this.getPermissionsStatus(var1);
               this.mOnRationaleListener.rationale(new XPermission.OnRationaleListener.ShouldRequest(this) {
                  final XPermission this$0;

                  {
                     this.this$0 = var1;
                  }

                  @Override
                  public void again(boolean var1) {
                     if (var1) {
                        this.this$0.startPermissionActivity();
                     } else {
                        this.this$0.requestCallback();
                     }
                  }
               });
               var2 = true;
               break;
            }
         }

         this.mOnRationaleListener = null;
      }

      return var2;
   }

   private void requestCallback() {
      if (this.mSimpleCallback != null) {
         if (this.mPermissionsRequest.size() == 0 || this.mPermissions.size() == this.mPermissionsGranted.size()) {
            this.mSimpleCallback.onGranted();
         } else if (!this.mPermissionsDenied.isEmpty()) {
            this.mSimpleCallback.onDenied();
         }

         this.mSimpleCallback = null;
      }

      if (this.mFullCallback != null) {
         if (this.mPermissionsRequest.size() == 0 || this.mPermissions.size() == this.mPermissionsGranted.size()) {
            this.mFullCallback.onGranted(this.mPermissionsGranted);
         } else if (!this.mPermissionsDenied.isEmpty()) {
            this.mFullCallback.onDenied(this.mPermissionsDeniedForever, this.mPermissionsDenied);
         }

         this.mFullCallback = null;
      }

      this.mOnRationaleListener = null;
      this.mThemeCallback = null;
   }

   private void startOverlayPermissionActivity(Activity var1, int var2) {
      Intent var4 = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION");
      StringBuilder var3 = new StringBuilder();
      var3.append("package:");
      var3.append(this.context.getPackageName());
      var4.setData(Uri.parse(var3.toString()));
      if (!this.isIntentAvailable(var4)) {
         this.launchAppDetailsSettings();
      } else {
         var1.startActivityForResult(var4, var2);
      }
   }

   private void startPermissionActivity() {
      this.mPermissionsDenied = new ArrayList<>();
      this.mPermissionsDeniedForever = new ArrayList<>();
      XPermission.PermissionActivity.start(this.context, 1);
   }

   private void startWriteSettingsActivity(Activity var1, int var2) {
      Intent var4 = new Intent("android.settings.action.MANAGE_WRITE_SETTINGS");
      StringBuilder var3 = new StringBuilder();
      var3.append("package:");
      var3.append(this.context.getPackageName());
      var4.setData(Uri.parse(var3.toString()));
      if (!this.isIntentAvailable(var4)) {
         this.launchAppDetailsSettings();
      } else {
         var1.startActivityForResult(var4, var2);
      }
   }

   public XPermission callback(XPermission.FullCallback var1) {
      this.mFullCallback = var1;
      return this;
   }

   public XPermission callback(XPermission.SimpleCallback var1) {
      this.mSimpleCallback = var1;
      return this;
   }

   public List<String> getPermissions() {
      return this.getPermissions(this.context.getPackageName());
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public List<String> getPermissions(String var1) {
      PackageManager var2 = this.context.getPackageManager();

      NameNotFoundException var10000;
      label26: {
         try {
            var1 = var2.getPackageInfo(var1, 4096).requestedPermissions;
         } catch (NameNotFoundException var5) {
            var10000 = var5;
            boolean var10001 = false;
            break label26;
         }

         if (var1 == null) {
            try {
               return Collections.emptyList();
            } catch (NameNotFoundException var3) {
               var10000 = var3;
               boolean var8 = false;
            }
         } else {
            try {
               return Arrays.asList(var1);
            } catch (NameNotFoundException var4) {
               var10000 = var4;
               boolean var9 = false;
            }
         }
      }

      NameNotFoundException var7 = var10000;
      var7.printStackTrace();
      return Collections.emptyList();
   }

   public boolean isGranted(String... var1) {
      int var3 = var1.length;

      for (int var2 = 0; var2 < var3; var2++) {
         if (!this.isGranted(var1[var2])) {
            return false;
         }
      }

      return true;
   }

   public boolean isGrantedDrawOverlays() {
      return Settings.canDrawOverlays(this.context);
   }

   public boolean isGrantedWriteSettings() {
      return System.canWrite(this.context);
   }

   public void launchAppDetailsSettings() {
      Intent var1 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
      StringBuilder var2 = new StringBuilder();
      var2.append("package:");
      var2.append(this.context.getPackageName());
      var1.setData(Uri.parse(var2.toString()));
      if (this.isIntentAvailable(var1)) {
         this.context.startActivity(var1.addFlags(268435456));
      }
   }

   public XPermission rationale(XPermission.OnRationaleListener var1) {
      this.mOnRationaleListener = var1;
      return this;
   }

   public void releaseContext() {
      this.context = null;
   }

   public void request() {
      this.mPermissionsGranted = new ArrayList<>();
      this.mPermissionsRequest = new ArrayList<>();
      if (VERSION.SDK_INT < 23) {
         this.mPermissionsGranted.addAll(this.mPermissions);
         this.requestCallback();
      } else {
         for (String var2 : this.mPermissions) {
            if (this.isGranted(var2)) {
               this.mPermissionsGranted.add(var2);
            } else {
               this.mPermissionsRequest.add(var2);
            }
         }

         if (this.mPermissionsRequest.isEmpty()) {
            this.requestCallback();
         } else {
            this.startPermissionActivity();
         }
      }
   }

   public void requestDrawOverlays(XPermission.SimpleCallback var1) {
      if (this.isGrantedDrawOverlays()) {
         if (var1 != null) {
            var1.onGranted();
         }
      } else {
         sSimpleCallback4DrawOverlays = var1;
         XPermission.PermissionActivity.start(this.context, 3);
      }
   }

   public void requestWriteSettings(XPermission.SimpleCallback var1) {
      if (this.isGrantedWriteSettings()) {
         if (var1 != null) {
            var1.onGranted();
         }
      } else {
         sSimpleCallback4WriteSettings = var1;
         XPermission.PermissionActivity.start(this.context, 2);
      }
   }

   public interface FullCallback {
      void onDenied(List<String> var1, List<String> var2);

      void onGranted(List<String> var1);
   }

   public interface OnRationaleListener {
      void rationale(XPermission.OnRationaleListener.ShouldRequest var1);

      public interface ShouldRequest {
         void again(boolean var1);
      }
   }

   public static class PermissionActivity extends Activity {
      private static final String TYPE = "TYPE";
      public static final int TYPE_DRAW_OVERLAYS = 3;
      public static final int TYPE_RUNTIME = 1;
      public static final int TYPE_WRITE_SETTINGS = 2;

      public static void start(Context var0, int var1) {
         Intent var2 = new Intent(var0, XPermission.PermissionActivity.class);
         var2.addFlags(268435456);
         var2.putExtra("TYPE", var1);
         var0.startActivity(var2);
      }

      public boolean dispatchTouchEvent(MotionEvent var1) {
         this.finish();
         return true;
      }

      protected void onActivityResult(int var1, int var2, Intent var3) {
         if (var1 == 2) {
            if (XPermission.sSimpleCallback4WriteSettings == null) {
               return;
            }

            if (XPermission.sInstance.isGrantedWriteSettings()) {
               XPermission.sSimpleCallback4WriteSettings.onGranted();
            } else {
               XPermission.sSimpleCallback4WriteSettings.onDenied();
            }

            XPermission.sSimpleCallback4WriteSettings = null;
         } else if (var1 == 3) {
            if (XPermission.sSimpleCallback4DrawOverlays == null) {
               return;
            }

            if (XPermission.sInstance.isGrantedDrawOverlays()) {
               XPermission.sSimpleCallback4DrawOverlays.onGranted();
            } else {
               XPermission.sSimpleCallback4DrawOverlays.onDenied();
            }

            XPermission.sSimpleCallback4DrawOverlays = null;
         }

         this.finish();
      }

      protected void onCreate(Bundle var1) {
         this.getWindow().addFlags(262672);
         this.getWindow().getAttributes().alpha = 0.0F;
         int var2 = this.getIntent().getIntExtra("TYPE", 1);
         if (var2 == 1) {
            if (XPermission.sInstance == null) {
               super.onCreate(var1);
               Log.e("XPermission", "request permissions failed");
               this.finish();
               return;
            }

            if (XPermission.sInstance.mThemeCallback != null) {
               XPermission.sInstance.mThemeCallback.onActivityCreate(this);
            }

            super.onCreate(var1);
            if (XPermission.sInstance.rationale(this)) {
               this.finish();
               return;
            }

            if (XPermission.sInstance.mPermissionsRequest != null) {
               var2 = XPermission.sInstance.mPermissionsRequest.size();
               if (var2 <= 0) {
                  this.finish();
                  return;
               }

               this.requestPermissions(XPermission.sInstance.mPermissionsRequest.toArray(new String[var2]), 1);
            }
         } else if (var2 == 2) {
            super.onCreate(var1);
            XPermission.sInstance.startWriteSettingsActivity(this, 2);
         } else if (var2 == 3) {
            super.onCreate(var1);
            XPermission.sInstance.startOverlayPermissionActivity(this, 3);
         }
      }

      public void onRequestPermissionsResult(int var1, String[] var2, int[] var3) {
         XPermission.sInstance.onRequestPermissionsResult(this);
         this.finish();
      }
   }

   public interface SimpleCallback {
      void onDenied();

      void onGranted();
   }

   public interface ThemeCallback {
      void onActivityCreate(Activity var1);
   }
}
