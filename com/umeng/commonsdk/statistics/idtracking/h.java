package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import android.content.SharedPreferences;
import com.umeng.commonsdk.config.FieldManager;

public class h extends a {
   public static final String a = "umeng_sp_oaid";
   public static final String b = "key_umeng_sp_oaid";
   public static final String c = "key_umeng_sp_oaid_required_time";
   private static final String d = "oaid";
   private Context e;

   public h(Context var1) {
      super("oaid");
      this.e = var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public String f() {
      boolean var1 = FieldManager.allow("header_device_oaid");
      Object var3 = null;
      String var2 = (String)var3;
      if (var1) {
         label56: {
            SharedPreferences var4;
            try {
               var4 = this.e.getSharedPreferences("umeng_sp_oaid", 0);
            } catch (Throwable var10) {
               boolean var10001 = false;
               break label56;
            }

            if (var4 == null) {
               return (String)var3;
            }

            label48:
            try {
               var2 = var4.getString("key_umeng_sp_oaid", "");
               return var2;
            } catch (Throwable var9) {
               boolean var11 = false;
               break label48;
            }
         }

         var2 = (String)var3;
      }

      return var2;
   }
}
