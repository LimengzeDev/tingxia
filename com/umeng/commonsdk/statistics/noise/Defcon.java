package com.umeng.commonsdk.statistics.noise;

import android.content.Context;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.statistics.idtracking.ImprintHandler;
import com.umeng.commonsdk.statistics.internal.d;

public class Defcon implements d {
   private static final int LEVEL_0 = 0;
   private static final int LEVEL_1 = 1;
   private static final int LEVEL_2 = 2;
   private static final int LEVEL_3 = 3;
   private static final long MILLIS_24_HOURS = 86400000L;
   private static final long MILLIS_4_HOURS = 14400000L;
   private static final long MILLIS_8_HOURS = 28800000L;
   private static Defcon instanse;
   private int mLevel = 0;

   private Defcon() {
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static Defcon getService(Context var0) {
      Class<Defcon> var1 = Defcon.class;
      synchronized (var1){} // $VF: monitorenter 

      try {
         if (instanse == null) {
            Defcon var2 = new Defcon();
            instanse = var2;
            String var5 = UMEnvelopeBuild.imprintProperty(var0, "defcon", "0");
            instanse.setLevel(Integer.valueOf(var5));
         }

         var6 = instanse;
      } finally {
         // $VF: monitorexit
      }

      return var6;
   }

   public int getLevel() {
      return this.mLevel;
   }

   public long getReqInterval() {
      int var1 = this.mLevel;
      if (var1 != 1) {
         if (var1 != 2) {
            return var1 != 3 ? 0L : 86400000L;
         } else {
            return 28800000L;
         }
      } else {
         return 14400000L;
      }
   }

   public long getRetryInterval() {
      long var1;
      if (this.mLevel == 0) {
         var1 = 0L;
      } else {
         var1 = 300000L;
      }

      return var1;
   }

   public boolean isOpen() {
      boolean var1;
      if (this.mLevel != 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Override
   public void onImprintChanged(ImprintHandler.a var1) {
      this.setLevel(Integer.valueOf(var1.a("defcon", String.valueOf(0))));
   }

   public void setLevel(int var1) {
      if (var1 >= 0 && var1 <= 3) {
         this.mLevel = var1;
      }
   }
}
