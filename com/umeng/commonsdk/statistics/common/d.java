package com.umeng.commonsdk.statistics.common;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.SharedPreferences.Editor;
import android.text.TextUtils;
import com.umeng.commonsdk.framework.UMFrUtils;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import java.io.File;
import java.io.FilenameFilter;
import java.util.Arrays;
import java.util.Locale;

public final class d {
   private static d a;
   private static Context b;
   private static String c;
   private static final String e = "mobclick_agent_user_";
   private static final String f = "mobclick_agent_header_";
   private static final String g = "mobclick_agent_cached_";
   private d.a d;

   public d(Context var1) {
      this.d = new d.a(var1);
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static d a(Context var0) {
      Class<d> var1 = d.class;
      synchronized (var1){} // $VF: monitorenter 

      try {
         b = var0.getApplicationContext();
         c = var0.getPackageName();
         if (a == null) {
            d var2 = new d(var0);
            a = var2;
         }

         var5 = a;
      } finally {
         // $VF: monitorexit
      }

      return var5;
   }

   private SharedPreferences f() {
      Context var1 = b;
      StringBuilder var2 = new StringBuilder();
      var2.append("mobclick_agent_user_");
      var2.append(c);
      return var1.getSharedPreferences(var2.toString(), 0);
   }

   public int a() {
      SharedPreferences var1 = PreferenceWrapper.getDefault(b);
      return var1 != null ? var1.getInt("vt", 0) : 0;
   }

   public void a(int var1) {
      SharedPreferences var2 = PreferenceWrapper.getDefault(b);
      if (var2 != null) {
         var2.edit().putInt("vt", var1).commit();
      }
   }

   public void a(String var1) {
      SharedPreferences var2 = PreferenceWrapper.getDefault(b);
      if (var2 != null) {
         var2.edit().putString("st", var1).commit();
      }
   }

   public void a(String var1, String var2) {
      if (!TextUtils.isEmpty(var1) && !TextUtils.isEmpty(var2)) {
         Editor var3 = this.f().edit();
         var3.putString("au_p", var1);
         var3.putString("au_u", var2);
         var3.commit();
      }
   }

   public String b() {
      SharedPreferences var1 = PreferenceWrapper.getDefault(b);
      return var1 != null ? var1.getString("st", null) : null;
   }

   public boolean c() {
      boolean var1;
      if (UMFrUtils.envelopeFileNumber(b) > 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public String[] d() {
      String var1;
      String var4;
      try {
         SharedPreferences var2 = this.f();
         var1 = var2.getString("au_p", null);
         var4 = var2.getString("au_u", null);
      } catch (Exception var3) {
         return null;
      }

      return var1 != null && var4 != null ? new String[]{var1, var4} : null;
   }

   public void e() {
      this.f().edit().remove("au_p").remove("au_u").commit();
   }

   public static class a {
      private final int a = 10;
      private File b;
      private FilenameFilter c = new FilenameFilter(this) {
         final d.a a;

         {
            this.a = var1;
         }

         @Override
         public boolean accept(File var1, String var2) {
            return var2.startsWith("um");
         }
      };

      public a(Context var1) {
         this(var1, ".um");
      }

      public a(Context var1, String var2) {
         File var3 = new File(var1.getFilesDir(), var2);
         this.b = var3;
         if (!var3.exists() || !this.b.isDirectory()) {
            this.b.mkdir();
         }
      }

      // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      public void a(d.b var1) {
         File[] var7 = this.b.listFiles(this.c);
         byte var3 = 0;
         if (var7 != null && var7.length >= 10) {
            Arrays.sort((Object[])var7);
            int var4 = var7.length;

            for (int var2 = 0; var2 < var4 - 10; var2++) {
               var7[var2].delete();
            }
         }

         if (var7 != null && var7.length > 0) {
            var1.a(this.b);
            int var12 = var7.length;

            for (int var11 = var3; var11 < var12; var11++) {
               boolean var9 = false /* VF: Semaphore variable */;

               File var6;
               label84: {
                  boolean var5;
                  try {
                     var9 = true;
                     var5 = var1.b(var7[var11]);
                     var9 = false;
                  } finally {
                     if (var9) {
                        var6 = var7[var11];
                        break label84;
                     }
                  }

                  if (!var5) {
                     continue;
                  }

                  var6 = var7[var11];
               }

               var6.delete();
            }

            var1.c(this.b);
         }
      }

      public void a(byte[] var1) {
         if (var1 != null && var1.length != 0) {
            String var2 = String.format(Locale.US, "um_cache_%d.env", System.currentTimeMillis());
            File var4 = new File(this.b, var2);

            try {
               HelperUtils.writeFile(var4, var1);
            } catch (Exception var3) {
            }
         }
      }

      public boolean a() {
         File[] var1 = this.b.listFiles();
         return var1 != null && var1.length > 0;
      }

      public void b() {
         File[] var3 = this.b.listFiles(this.c);
         if (var3 != null && var3.length > 0) {
            int var2 = var3.length;

            for (int var1 = 0; var1 < var2; var1++) {
               var3[var1].delete();
            }
         }
      }

      public int c() {
         File[] var1 = this.b.listFiles(this.c);
         return var1 != null && var1.length > 0 ? var1.length : 0;
      }
   }

   public interface b {
      void a(File var1);

      boolean b(File var1);

      void c(File var1);
   }
}
