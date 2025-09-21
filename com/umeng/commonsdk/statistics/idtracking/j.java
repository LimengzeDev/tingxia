package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import com.umeng.commonsdk.config.FieldManager;

public class j extends a {
   private static final String a = "utdid";
   private Context b;

   public j(Context var1) {
      super("utdid");
      this.b = var1;
   }

   @Override
   public String f() {
      try {
         if (FieldManager.allow("header_tracking_utdid")) {
            return (String)Class.forName("com.ut.device.UTDevice").getMethod("getUtdid", Context.class).invoke(null, this.b);
         }
      } catch (Exception var2) {
      }

      return null;
   }
}
