package com.umeng.commonsdk.internal.utils;

import android.os.Build.VERSION;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;

public class d {
   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public ArrayList a(d.a var1) {
      ArrayList var2 = new ArrayList();
      if (VERSION.SDK_INT > 28) {
         return var2;
      } else {
         try {
            var7 = Runtime.getRuntime().exec(var1.b);
         } catch (Exception var4) {
            return null;
         }

         new BufferedWriter(new OutputStreamWriter(var7.getOutputStream()));
         BufferedReader var8 = new BufferedReader(new InputStreamReader(var7.getInputStream()));

         while (true) {
            String var3;
            try {
               var3 = var8.readLine();
            } catch (Exception var6) {
               boolean var10001 = false;
               break;
            }

            if (var3 == null) {
               break;
            }

            try {
               var2.add(var3);
            } catch (Exception var5) {
               boolean var9 = false;
               break;
            }
         }

         return var2;
      }
   }

   public static enum a {
      a;

      private static final d.a[] c;
      String[] b;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         d.a var0 = new d.a(new String[]{"/system/xbin/which", "su"});
         a = var0;
         c = new d.a[]{var0};
      }

      private a(String[] var3) {
         this.b = var3;
      }
   }
}
