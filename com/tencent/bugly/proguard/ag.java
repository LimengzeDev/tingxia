package com.tencent.bugly.proguard;

import android.content.ContentValues;
import android.database.Cursor;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Pair;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

public final class ag {
   private final SimpleDateFormat a = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss:SSS", Locale.US);
   private final ad b = new ad();

   private ag() {
   }

   private static String a(String var0, Iterable<ag.b> var1) {
      Iterator var2 = var1.iterator();
      if (!var2.hasNext()) {
         return "";
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("'");
         var3.append(((ag.b)var2.next()).a);
         var3.append("'");

         while (var2.hasNext()) {
            var3.append(var0);
            var3.append("'");
            var3.append(((ag.b)var2.next()).a);
            var3.append("'");
         }

         return var3.toString();
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static List<ag.b> a() {
      Cursor var0 = w.a().a("t_sla", new String[]{"_id", "_tm", "_dt"}, null, "_tm", "30");
      if (var0 == null) {
         return null;
      } else if (var0.getCount() <= 0) {
         var0.close();
         return null;
      } else {
         ArrayList var1 = new ArrayList();

         while (true) {
            try {
               if (!var0.moveToNext()) {
                  break;
               }

               ag.b var9 = new ag.b();
               var9.a = var0.getString(var0.getColumnIndex("_id"));
               var9.b = var0.getLong(var0.getColumnIndex("_tm"));
               var9.c = var0.getString(var0.getColumnIndex("_dt"));
               al.c(var9.toString());
               var1.add(var9);
            } catch (Throwable var8) {
               Throwable var2 = var8;

               try {
                  al.b(var2);
                  break;
               } finally {
                  var0.close();
               }
            }
         }

         return var1;
      }
   }

   private ag.b b(ag.c var1) {
      if (var1 != null && !TextUtils.isEmpty(var1.b)) {
         aa var3 = aa.b();
         if (var3 == null) {
            al.d("sla convert failed because ComInfoManager is null");
            return null;
         } else {
            StringBuilder var4 = new StringBuilder("&app_version=");
            var4.append(var3.o);
            var4.append("&app_name=");
            var4.append(var3.q);
            var4.append("&app_bundle_id=");
            var4.append(var3.c);
            var4.append("&client_type=android&user_id=");
            var4.append(var3.f());
            var4.append("&sdk_version=");
            var4.append(var3.h);
            var4.append("&event_code=");
            var4.append(var1.b);
            var4.append("&event_result=");
            var4.append(var1.d);
            var4.append("&event_time=");
            var4.append(this.a.format(new Date(var1.c)));
            var4.append("&event_cost=");
            var4.append(var1.e);
            var4.append("&device_id=");
            var4.append(var3.g());
            var4.append("&debug=");
            var4.append(var3.D);
            var4.append("&param_0=");
            var4.append(var1.f);
            var4.append("&param_1=");
            var4.append(var1.a);
            var4.append("&param_2=");
            String var2;
            if (var3.M) {
               var2 = "rqd";
            } else {
               var2 = "ext";
            }

            var4.append(var2);
            var4.append("&param_4=");
            var4.append(var3.e());
            String var7 = var4.toString();
            var2 = var7;
            if (!TextUtils.isEmpty(var1.g)) {
               StringBuilder var6 = new StringBuilder();
               var6.append(var7);
               var6.append("&param_3=");
               var6.append(var1.g);
               var2 = var6.toString();
            }

            al.c(
               "sla convert eventId:%s eventType:%s, eventTime:%s success:%s cost:%s from:%s uploadMsg:",
               var1.a,
               var1.b,
               var1.c,
               var1.d,
               var1.e,
               var1.f,
               var1.g
            );
            StringBuilder var8 = new StringBuilder();
            var8.append(var1.a);
            var8.append("-");
            var8.append(var1.b);
            String var10 = var8.toString();
            ag.b var9 = new ag.b();
            var9.a = var10;
            var9.b = var1.c;
            var9.c = var2;
            return var9;
         }
      } else {
         al.d("sla convert event is null");
         return null;
      }
   }

   static void c(List<ag.b> var0) {
      if (var0 != null && !var0.isEmpty()) {
         al.c("sla batch report list size:%s", var0.size());
         List var1 = var0;
         if (var0.size() > 30) {
            var1 = var0.subList(0, 29);
         }

         ArrayList var3 = new ArrayList();
         Iterator var2 = var1.iterator();

         while (var2.hasNext()) {
            var3.add(((ag.b)var2.next()).c);
         }

         Pair var4 = ad.a(var3);
         al.c("sla batch report result, rspCode:%s rspMsg:%s", var4.first, var4.second);
         if ((Integer)var4.first == 200) {
            d(var1);
         }
      } else {
         al.c("sla batch report data is empty");
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void d(List<ag.b> var0) {
      if (var0 != null && !var0.isEmpty()) {
         al.c("sla batch delete list size:%s", var0.size());

         try {
            StringBuilder var1 = new StringBuilder("_id in (");
            var1.append(a(",", var0));
            var1.append(")");
            String var4 = var1.toString();
            al.c("sla batch delete where:%s", var4);
            w.a().a("t_sla", var4);
         } catch (Throwable var3) {
            al.b(var3);
            return;
         }
      } else {
         al.c("sla batch delete list is null");
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void e(List<ag.b> var0) {
      for (ag.b var1 : var0) {
         al.c("sla save id:%s time:%s msg:%s", var1.a, var1.b, var1.c);

         try {
            ContentValues var2 = new ContentValues();
            var2.put("_id", var1.a);
            var2.put("_tm", var1.b);
            var2.put("_dt", var1.c);
            w.a().a("t_sla", var2, null);
         } catch (Throwable var4) {
            al.b(var4);
            continue;
         }
      }
   }

   public final void a(ag.c var1) {
      if (TextUtils.isEmpty(var1.b)) {
         al.d("sla report event is null");
      } else {
         al.c("sla report single event");
         this.a(Collections.singletonList(var1));
      }
   }

   public final void a(List<ag.c> var1) {
      if (var1 != null && !var1.isEmpty()) {
         al.c("sla batch report event size:%s", var1.size());
         ArrayList var2 = new ArrayList();
         Iterator var4 = var1.iterator();

         while (var4.hasNext()) {
            ag.b var3 = this.b((ag.c)var4.next());
            if (var3 != null) {
               var2.add(var3);
            }
         }

         e(var2);
         this.b(var2);
      } else {
         al.d("sla batch report event is null");
      }
   }

   public final void b(List<ag.b> var1) {
      if (Looper.myLooper() == Looper.getMainLooper()) {
         ak.a().a(new Runnable(this, var1) {
            final List a;
            final ag b;

            {
               this.b = var1;
               this.a = var2;
            }

            @Override
            public final void run() {
               ag.c(this.a);
            }
         });
      } else {
         c(var1);
      }
   }

   public static final class a {
      private static final ag a = new ag((byte)0);
   }

   public static final class b {
      String a;
      public long b;
      public String c;

      @Override
      public final String toString() {
         StringBuilder var1 = new StringBuilder("SLAData{uuid='");
         var1.append(this.a);
         var1.append('\'');
         var1.append(", time=");
         var1.append(this.b);
         var1.append(", data='");
         var1.append(this.c);
         var1.append('\'');
         var1.append('}');
         return var1.toString();
      }
   }

   public static final class c {
      String a;
      String b;
      long c;
      boolean d;
      long e;
      String f;
      String g;

      public c() {
      }

      public c(String var1, String var2, long var3, boolean var5, long var6, String var8, String var9) {
         this.a = var1;
         this.b = var2;
         this.c = var3;
         this.d = var5;
         this.e = var6;
         this.f = var8;
         this.g = var9;
      }
   }
}
