package androidx.legacy.content;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import android.os.PowerManager.WakeLock;
import android.util.Log;
import android.util.SparseArray;

@Deprecated
public abstract class WakefulBroadcastReceiver extends BroadcastReceiver {
   private static final String EXTRA_WAKE_LOCK_ID = "androidx.contentpager.content.wakelockid";
   private static int mNextId = 1;
   private static final SparseArray<WakeLock> sActiveWakeLocks = new SparseArray();

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static boolean completeWakefulIntent(Intent var0) {
      int var1 = var0.getIntExtra("androidx.contentpager.content.wakelockid", 0);
      if (var1 == 0) {
         return false;
      } else {
         SparseArray var23 = sActiveWakeLocks;
         synchronized (var23){} // $VF: monitorenter 

         Throwable var10000;
         label126: {
            WakeLock var2;
            try {
               var2 = (WakeLock)var23.get(var1);
            } catch (Throwable var22) {
               var10000 = var22;
               boolean var10001 = false;
               break label126;
            }

            if (var2 != null) {
               label120:
               try {
                  var2.release();
                  var23.remove(var1);
                  // $VF: monitorexit
                  return true;
               } catch (Throwable var20) {
                  var10000 = var20;
                  boolean var26 = false;
                  break label120;
               }
            } else {
               label122:
               try {
                  StringBuilder var25 = new StringBuilder();
                  var25.append("No active wake lock id #");
                  var25.append(var1);
                  Log.w("WakefulBroadcastReceiv.", var25.toString());
                  // $VF: monitorexit
                  return true;
               } catch (Throwable var21) {
                  var10000 = var21;
                  boolean var27 = false;
                  break label122;
               }
            }
         }

         while (true) {
            Throwable var24 = var10000;

            try {
               // $VF: monitorexit
               throw var24;
            } catch (Throwable var19) {
               var10000 = var19;
               boolean var28 = false;
               continue;
            }
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static ComponentName startWakefulService(Context var0, Intent var1) {
      SparseArray var4 = sActiveWakeLocks;
      synchronized (var4){} // $VF: monitorenter 

      Throwable var10000;
      label286: {
         int var2;
         try {
            var2 = mNextId;
         } catch (Throwable var61) {
            var10000 = var61;
            boolean var10001 = false;
            break label286;
         }

         int var3 = var2 + 1;

         try {
            mNextId = var3;
         } catch (Throwable var60) {
            var10000 = var60;
            boolean var66 = false;
            break label286;
         }

         if (var3 <= 0) {
            try {
               mNextId = 1;
            } catch (Throwable var59) {
               var10000 = var59;
               boolean var67 = false;
               break label286;
            }
         }

         try {
            var1.putExtra("androidx.contentpager.content.wakelockid", var2);
            var65 = var0.startService(var1);
         } catch (Throwable var58) {
            var10000 = var58;
            boolean var68 = false;
            break label286;
         }

         if (var65 == null) {
            label265:
            try {
               // $VF: monitorexit
               return null;
            } catch (Throwable var56) {
               var10000 = var56;
               boolean var69 = false;
               break label265;
            }
         } else {
            label267:
            try {
               PowerManager var5 = (PowerManager)var0.getSystemService("power");
               StringBuilder var63 = new StringBuilder();
               var63.append("androidx.core:wake:");
               var63.append(var65.flattenToShortString());
               WakeLock var64 = var5.newWakeLock(1, var63.toString());
               var64.setReferenceCounted(false);
               var64.acquire(60000L);
               var4.put(var2, var64);
               // $VF: monitorexit
               return var65;
            } catch (Throwable var57) {
               var10000 = var57;
               boolean var70 = false;
               break label267;
            }
         }
      }

      while (true) {
         Throwable var62 = var10000;

         try {
            // $VF: monitorexit
            throw var62;
         } catch (Throwable var55) {
            var10000 = var55;
            boolean var71 = false;
            continue;
         }
      }
   }
}
