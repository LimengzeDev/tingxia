package androidx.media;

import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager.NameNotFoundException;
import android.provider.Settings.Secure;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.util.ObjectsCompat;

class MediaSessionManagerImplBase implements MediaSessionManager.MediaSessionManagerImpl {
   private static final boolean DEBUG = MediaSessionManager.DEBUG;
   private static final String ENABLED_NOTIFICATION_LISTENERS = "enabled_notification_listeners";
   private static final String PERMISSION_MEDIA_CONTENT_CONTROL = "android.permission.MEDIA_CONTENT_CONTROL";
   private static final String PERMISSION_STATUS_BAR_SERVICE = "android.permission.STATUS_BAR_SERVICE";
   private static final String TAG = "MediaSessionManager";
   ContentResolver mContentResolver;
   Context mContext;

   MediaSessionManagerImplBase(Context var1) {
      this.mContext = var1;
      this.mContentResolver = var1.getContentResolver();
   }

   private boolean isPermissionGranted(MediaSessionManager.RemoteUserInfoImpl var1, String var2) {
      int var3 = var1.getPid();
      boolean var4 = true;
      boolean var5 = true;
      if (var3 < 0) {
         if (this.mContext.getPackageManager().checkPermission(var2, var1.getPackageName()) == 0) {
            var4 = var5;
         } else {
            var4 = false;
         }

         return var4;
      } else {
         if (this.mContext.checkPermission(var2, var1.getPid(), var1.getUid()) != 0) {
            var4 = false;
         }

         return var4;
      }
   }

   @Override
   public Context getContext() {
      return this.mContext;
   }

   boolean isEnabledNotificationListener(MediaSessionManager.RemoteUserInfoImpl var1) {
      String var3 = Secure.getString(this.mContentResolver, "enabled_notification_listeners");
      if (var3 != null) {
         String[] var5 = var3.split(":");

         for (int var2 = 0; var2 < var5.length; var2++) {
            ComponentName var4 = ComponentName.unflattenFromString(var5[var2]);
            if (var4 != null && var4.getPackageName().equals(var1.getPackageName())) {
               return true;
            }
         }
      }

      return false;
   }

   @Override
   public boolean isTrustedForMediaControl(MediaSessionManager.RemoteUserInfoImpl var1) {
      boolean var2 = false;

      ApplicationInfo var5;
      try {
         var5 = this.mContext.getPackageManager().getApplicationInfo(var1.getPackageName(), 0);
      } catch (NameNotFoundException var4) {
         if (DEBUG) {
            StringBuilder var3 = new StringBuilder();
            var3.append("Package ");
            var3.append(var1.getPackageName());
            var3.append(" doesn't exist");
            Log.d("MediaSessionManager", var3.toString());
         }

         return false;
      }

      if (var5 == null) {
         return false;
      } else {
         if (this.isPermissionGranted(var1, "android.permission.STATUS_BAR_SERVICE")
            || this.isPermissionGranted(var1, "android.permission.MEDIA_CONTENT_CONTROL")
            || var1.getUid() == 1000
            || this.isEnabledNotificationListener(var1)) {
            var2 = true;
         }

         return var2;
      }
   }

   static class RemoteUserInfoImplBase implements MediaSessionManager.RemoteUserInfoImpl {
      private String mPackageName;
      private int mPid;
      private int mUid;

      RemoteUserInfoImplBase(String var1, int var2, int var3) {
         this.mPackageName = var1;
         this.mPid = var2;
         this.mUid = var3;
      }

      @Override
      public boolean equals(Object var1) {
         boolean var2 = true;
         boolean var3 = true;
         if (this == var1) {
            return true;
         } else if (!(var1 instanceof MediaSessionManagerImplBase.RemoteUserInfoImplBase)) {
            return false;
         } else {
            var1 = var1;
            if (this.mPid >= 0 && var1.mPid >= 0) {
               if (TextUtils.equals(this.mPackageName, var1.mPackageName) && this.mPid == var1.mPid && this.mUid == var1.mUid) {
                  var2 = var3;
               } else {
                  var2 = false;
               }

               return var2;
            } else {
               if (!TextUtils.equals(this.mPackageName, var1.mPackageName) || this.mUid != var1.mUid) {
                  var2 = false;
               }

               return var2;
            }
         }
      }

      @Override
      public String getPackageName() {
         return this.mPackageName;
      }

      @Override
      public int getPid() {
         return this.mPid;
      }

      @Override
      public int getUid() {
         return this.mUid;
      }

      @Override
      public int hashCode() {
         return ObjectsCompat.hash(this.mPackageName, this.mUid);
      }
   }
}
