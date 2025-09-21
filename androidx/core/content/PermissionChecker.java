package androidx.core.content;

import android.content.Context;
import android.os.Binder;
import android.os.Process;
import androidx.core.app.AppOpsManagerCompat;
import androidx.core.util.ObjectsCompat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

public final class PermissionChecker {
   public static final int PERMISSION_DENIED = -1;
   public static final int PERMISSION_DENIED_APP_OP = -2;
   public static final int PERMISSION_GRANTED = 0;

   private PermissionChecker() {
   }

   public static int checkCallingOrSelfPermission(Context var0, String var1) {
      String var2;
      if (Binder.getCallingPid() == Process.myPid()) {
         var2 = var0.getPackageName();
      } else {
         var2 = null;
      }

      return checkPermission(var0, var1, Binder.getCallingPid(), Binder.getCallingUid(), var2);
   }

   public static int checkCallingPermission(Context var0, String var1, String var2) {
      return Binder.getCallingPid() == Process.myPid() ? -1 : checkPermission(var0, var1, Binder.getCallingPid(), Binder.getCallingUid(), var2);
   }

   public static int checkPermission(Context var0, String var1, int var2, int var3, String var4) {
      if (var0.checkPermission(var1, var2, var3) == -1) {
         return -1;
      } else {
         String var6 = AppOpsManagerCompat.permissionToOp(var1);
         byte var5 = 0;
         if (var6 == null) {
            return 0;
         } else {
            var1 = var4;
            if (var4 == null) {
               String[] var8 = var0.getPackageManager().getPackagesForUid(var3);
               if (var8 == null || var8.length <= 0) {
                  return -1;
               }

               var1 = var8[0];
            }

            var2 = Process.myUid();
            var4 = var0.getPackageName();
            boolean var10;
            if (var2 == var3 && ObjectsCompat.equals(var4, var1)) {
               var10 = 1;
            } else {
               var10 = 0;
            }

            if (var10) {
               var10 = AppOpsManagerCompat.checkOrNoteProxyOp(var0, var3, var6, var1);
            } else {
               var10 = AppOpsManagerCompat.noteProxyOpNoThrow(var0, var6, var1);
            }

            byte var12;
            if (var10 == 0) {
               var12 = var5;
            } else {
               var12 = -2;
            }

            return var12;
         }
      }
   }

   public static int checkSelfPermission(Context var0, String var1) {
      return checkPermission(var0, var1, Process.myPid(), Process.myUid(), var0.getPackageName());
   }

   @Retention(RetentionPolicy.SOURCE)
   public @interface PermissionResult {
   }
}
