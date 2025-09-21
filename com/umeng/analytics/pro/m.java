package com.umeng.analytics.pro;

import android.app.Activity;
import android.app.Application;
import android.app.Application.ActivityLifecycleCallbacks;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.umeng.commonsdk.debug.UMRTLog;
import java.util.ArrayList;

public class m implements ActivityLifecycleCallbacks {
   private static m a = new m();
   private final int b = 3000;
   private boolean c = false;
   private boolean d = true;
   private Handler e = new Handler(Looper.getMainLooper());
   private ArrayList<n> f = new ArrayList<>();
   private m.a g = new m.a(this);

   private m() {
   }

   public static m a() {
      return a;
   }

   public static void a(Context var0) {
      if (var0 instanceof Application) {
         ((Application)var0).registerActivityLifecycleCallbacks(a);
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void a(n var1) {
      synchronized (this){} // $VF: monitorenter 
      if (var1 != null) {
         try {
            this.f.add(var1);
         } finally {
            // $VF: monitorexit
         }
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void b(n var1) {
      synchronized (this){} // $VF: monitorenter 
      if (var1 != null) {
         int var2 = 0;

         while (true) {
            boolean var4 = false /* VF: Semaphore variable */;

            try {
               var4 = true;
               if (var2 >= this.f.size()) {
                  var4 = false;
                  break;
               }

               if (this.f.get(var2) == var1) {
                  this.f.remove(var2);
                  var4 = false;
               } else {
                  var4 = false;
               }
            } finally {
               if (var4) {
                  // $VF: monitorexit
               }
            }

            var2++;
         }
      }

      // $VF: monitorexit
   }

   public void onActivityCreated(Activity var1, Bundle var2) {
   }

   public void onActivityDestroyed(Activity var1) {
   }

   public void onActivityPaused(Activity var1) {
      this.d = true;
      m.a var2 = this.g;
      if (var2 != null) {
         this.e.removeCallbacks(var2);
         this.e.postDelayed(this.g, 3000L);
      }
   }

   public void onActivityResumed(Activity var1) {
      this.d = false;
      this.c = true;
      m.a var2 = this.g;
      if (var2 != null) {
         this.e.removeCallbacks(var2);
      }
   }

   public void onActivitySaveInstanceState(Activity var1, Bundle var2) {
   }

   public void onActivityStarted(Activity var1) {
   }

   public void onActivityStopped(Activity var1) {
   }

   class a implements Runnable {
      final m a;

      a(m var1) {
         this.a = var1;
      }

      @Override
      public void run() {
         if (this.a.c && this.a.d) {
            m var2 = this.a;
            int var1 = 0;
            var2.c = false;
            UMRTLog.i("MobclickRT", "--->>> went background.");

            while (var1 < this.a.f.size()) {
               this.a.f.get(var1).n();
               var1++;
            }
         } else {
            UMRTLog.i("MobclickRT", "--->>> still foreground.");
         }
      }
   }
}
