package com.tencent.bugly.proguard;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.os.Environment;
import android.text.TextUtils;
import android.util.Pair;
import com.tencent.bugly.BuglyStrategy;
import com.tencent.bugly.crashreport.common.info.PlugInBean;
import com.tencent.bugly.crashreport.common.strategy.StrategyBean;
import com.tencent.bugly.crashreport.crash.CrashDetailBean;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.regex.Pattern;

public final class as {
   public static int a;
   private static final Map<Integer, Pair<String, String>> h = new HashMap<Integer, Pair<String, String>>() {
      {
         this.put(Integer.valueOf(3), new Pair("203", "103"));
         this.put(Integer.valueOf(7), new Pair("208", "108"));
         this.put(Integer.valueOf(0), new Pair("200", "100"));
         this.put(Integer.valueOf(1), new Pair("201", "101"));
         this.put(Integer.valueOf(2), new Pair("202", "102"));
         this.put(Integer.valueOf(4), new Pair("204", "104"));
         this.put(Integer.valueOf(6), new Pair("206", "106"));
         this.put(Integer.valueOf(5), new Pair("207", "107"));
      }
   };
   private static final ArrayList<as.a> i = new ArrayList<as.a>() {
      {
         this.add(new as.b((byte)0));
         this.add(new as.c((byte)0));
         this.add(new as.d((byte)0));
         this.add(new as.e((byte)0));
         this.add(new as.h((byte)0));
         this.add(new as.i((byte)0));
         this.add(new as.f((byte)0));
         this.add(new as.g((byte)0));
      }
   };
   private static final Map<Integer, Integer> j = new HashMap<Integer, Integer>() {
      {
         Integer var2 = 3;
         Integer var1 = 4;
         this.put(var2, var1);
         Integer var3 = 7;
         this.put(var3, var3);
         Integer var4 = 2;
         var3 = 1;
         this.put(var4, var3);
         Integer var5 = 0;
         this.put(var5, var5);
         this.put(var3, var4);
         this.put(var1, var2);
         var1 = 5;
         this.put(var1, var1);
         var1 = 6;
         this.put(var1, var1);
      }
   };
   private static final Map<Integer, String> k = new HashMap<Integer, String>() {
      {
         this.put(Integer.valueOf(3), "BuglyAnrCrash");
         this.put(Integer.valueOf(0), "BuglyJavaCrash");
         this.put(Integer.valueOf(1), "BuglyNativeCrash");
      }
   };
   private static final Map<Integer, String> l = new HashMap<Integer, String>() {
      {
         this.put(Integer.valueOf(3), "BuglyAnrCrashReport");
         this.put(Integer.valueOf(0), "BuglyJavaCrashReport");
         this.put(Integer.valueOf(1), "BuglyNativeCrashReport");
      }
   };
   protected final Context b;
   protected final ai c;
   protected final w d;
   protected final ac e;
   protected aw f;
   protected BuglyStrategy.a g;

   public as(Context var1, ai var2, w var3, ac var4, BuglyStrategy.a var5) {
      a = 1004;
      this.b = var1;
      this.c = var2;
      this.d = var3;
      this.e = var4;
      this.g = var5;
      this.f = null;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static CrashDetailBean a(Cursor var0) {
      if (var0 == null) {
         return null;
      } else {
         Throwable var10000;
         label111: {
            byte[] var3;
            try {
               var3 = var0.getBlob(var0.getColumnIndex("_dt"));
            } catch (Throwable var15) {
               var10000 = var15;
               boolean var10001 = false;
               break label111;
            }

            if (var3 == null) {
               return null;
            }

            long var1;
            try {
               var1 = var0.getLong(var0.getColumnIndex("_id"));
               var16 = ap.a(var3, CrashDetailBean.CREATOR);
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var18 = false;
               break label111;
            }

            if (var16 != null) {
               try {
                  var16.a = var1;
               } catch (Throwable var13) {
                  var10000 = var13;
                  boolean var19 = false;
                  break label111;
               }
            }

            return var16;
         }

         Throwable var17 = var10000;
         if (!al.a(var17)) {
            var17.printStackTrace();
         }

         return null;
      }
   }

   private static CrashDetailBean a(List<ar> var0, CrashDetailBean var1) {
      if (var0.isEmpty()) {
         return var1;
      } else {
         CrashDetailBean var3 = null;
         ArrayList var4 = new ArrayList(10);

         for (ar var2 : var0) {
            if (var2.e) {
               var4.add(var2);
            }
         }

         CrashDetailBean var8 = var3;
         if (!var4.isEmpty()) {
            List var11 = c(var4);
            var8 = var3;
            if (var11 != null) {
               var8 = var3;
               if (!var11.isEmpty()) {
                  Collections.sort(var11);
                  var8 = (CrashDetailBean)var11.get(0);
                  a(var8, var11);
               }
            }
         }

         var3 = var8;
         if (var8 == null) {
            var1.j = true;
            var1.t = 0;
            var1.s = "";
            var3 = var1;
         }

         b(var3, var0);
         if (var3.r != var1.r) {
            String var9 = var3.s;
            StringBuilder var6 = new StringBuilder();
            var6.append(var1.r);
            if (!var9.contains(var6.toString())) {
               var3.t++;
               StringBuilder var7 = new StringBuilder();
               var7.append(var3.s);
               var7.append(var1.r);
               var7.append("\n");
               var3.s = var7.toString();
            }
         }

         return var3;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static bn a(String var0, Context var1, String var2) {
      if (var2 != null && var1 != null) {
         al.c("zip %s", var2);
         File var4 = new File(var2);
         File var67 = new File(var1.getCacheDir(), var0);
         if (!ap.a(var4, var67)) {
            al.d("zip fail!");
            return null;
         } else {
            ByteArrayOutputStream var68 = new ByteArrayOutputStream();

            try {
               var62 = new FileInputStream(var67);
            } finally {
               ;
            }

            label436: {
               Throwable var10000;
               label426: {
                  try {
                     var63 = new byte[4096];
                  } catch (Throwable var61) {
                     var10000 = var61;
                     boolean var10001 = false;
                     break label426;
                  }

                  while (true) {
                     int var3;
                     try {
                        var3 = var62.read(var63);
                     } catch (Throwable var59) {
                        var10000 = var59;
                        boolean var69 = false;
                        break;
                     }

                     if (var3 <= 0) {
                        try {
                           byte[] var65 = var68.toByteArray();
                           al.c("read bytes :%d", var65.length);
                           var66 = new bn((byte)2, var67.getName(), var65);
                           break label436;
                        } catch (Throwable var58) {
                           var10000 = var58;
                           boolean var71 = false;
                           break;
                        }
                     }

                     try {
                        var68.write(var63, 0, var3);
                        var68.flush();
                     } catch (Throwable var60) {
                        var10000 = var60;
                        boolean var70 = false;
                        break;
                     }
                  }
               }

               Throwable var64 = var10000;

               try {
                  if (!al.a(var64)) {
                     var64.printStackTrace();
                  }
               } finally {
                  if (var62 != null) {
                     try {
                        var62.close();
                     } catch (IOException var55) {
                        if (!al.a(var55)) {
                           var55.printStackTrace();
                        }
                     }
                  }

                  if (var67.exists()) {
                     al.c("del tmp");
                     var67.delete();
                  }
               }

               return null;
            }

            try {
               var62.close();
            } catch (IOException var57) {
               if (!al.a(var57)) {
                  var57.printStackTrace();
               }
            }

            if (var67.exists()) {
               al.c("del tmp");
               var67.delete();
            }

            return var66;
         }
      } else {
         al.d("rqdp{  createZipAttachment sourcePath == null || context == null ,pls check}");
         return null;
      }
   }

   private static bo a(Context var0, CrashDetailBean var1, aa var2) {
      ArrayList var10 = null;
      boolean var3 = false;
      if (var0 != null && var1 != null && var2 != null) {
         bo var11 = new bo();
         var11.a = e(var1);
         var11.b = var1.r;
         var11.c = var1.n;
         var11.d = var1.o;
         var11.e = var1.p;
         var11.g = var1.q;
         var11.h = var1.z;
         var11.i = var1.c;
         var11.j = null;
         var11.l = var1.m;
         var11.m = var1.e;
         var11.f = var1.B;
         var11.n = null;
         ArrayList var9 = var10;
         if (var1.h != null) {
            if (var1.h.isEmpty()) {
               var9 = var10;
            } else {
               var10 = new ArrayList(var1.h.size());
               Iterator var12 = var1.h.entrySet().iterator();

               while (true) {
                  var9 = var10;
                  if (!var12.hasNext()) {
                     break;
                  }

                  Entry var17 = (Entry)var12.next();
                  bl var13 = new bl();
                  var13.a = ((PlugInBean)var17.getValue()).a;
                  var13.c = ((PlugInBean)var17.getValue()).c;
                  var13.e = ((PlugInBean)var17.getValue()).b;
                  var10.add(var13);
               }
            }
         }

         var11.p = var9;
         al.c("libInfo %s", var11.o);
         var9 = new ArrayList(20);
         a(var9, var1);
         a(var9, var1.w);
         b(var9, var1.x);
         c(var9, var1.Z);
         a(var9, var1.aa, var0);
         a(var9, var1.y);
         a(var9, var1, var0);
         b(var9, var1, var0);
         a(var9, var2.L);
         b(var9, var1.Y);
         var11.q = var9;
         if (var1.j) {
            var11.k = var1.t;
         }

         var11.r = a(var1, var2);
         var11.s = new HashMap<>();
         if (var1.S != null && var1.S.size() > 0) {
            var11.s.putAll(var1.S);
            al.a("setted message size %d", var11.s.size());
         }

         Map var14 = var11.s;
         StringBuilder var19 = new StringBuilder("pss:");
         var19.append(var1.I);
         var19.append(" vss:");
         var19.append(var1.J);
         var19.append(" javaHeap:");
         var19.append(var1.K);
         al.c(var19.toString());
         StringBuilder var20 = new StringBuilder();
         var20.append(var1.I);
         var14.put("SDK_UPLOAD_U1", var20.toString());
         StringBuilder var21 = new StringBuilder();
         var21.append(var1.J);
         var14.put("SDK_UPLOAD_U2", var21.toString());
         StringBuilder var22 = new StringBuilder();
         var22.append(var1.K);
         var14.put("SDK_UPLOAD_U3", var22.toString());
         String var15 = var1.n;
         String var23 = var1.c;
         String var16 = var2.d();
         long var7 = (var1.r - var1.Q) / 1000L;
         boolean var6 = var1.k;
         boolean var4 = var1.R;
         boolean var5 = var1.j;
         if (var1.b == 1) {
            var3 = true;
         }

         al.c(
            "%s rid:%s sess:%s ls:%ds isR:%b isF:%b isM:%b isN:%b mc:%d ,%s ,isUp:%b ,vm:%d",
            var15,
            var23,
            var16,
            var7,
            var6,
            var4,
            var5,
            var3,
            var1.t,
            var1.s,
            var1.d,
            var11.r.size()
         );
         return var11;
      } else {
         al.d("enExp args == null");
         return null;
      }
   }

   private static bp a(Context var0, List<CrashDetailBean> var1, aa var2) {
      if (var0 != null && var1 != null && var1.size() != 0 && var2 != null) {
         bp var3 = new bp();
         var3.a = new ArrayList<>();

         for (CrashDetailBean var4 : var1) {
            var3.a.add(a(var0, var4, var2));
         }

         return var3;
      } else {
         al.d("enEXPPkg args == null!");
         return null;
      }
   }

   public static List<CrashDetailBean> a() {
      StrategyBean var4 = ac.a().c();
      if (var4 == null) {
         al.d("have not synced remote!");
         return null;
      } else if (!var4.f) {
         al.d("Crashreport remote closed, please check your APP ID correct and Version available, then uninstall and reinstall your app.");
         al.b("[init] WARNING! Crashreport closed by server, please check your APP ID correct and Version available, then uninstall and reinstall your app.");
         return null;
      } else {
         long var0 = System.currentTimeMillis();
         long var2 = ap.b();
         List var5 = b();
         al.c("Size of crash list loaded from DB: %s", var5.size());
         if (var5 != null && var5.size() > 0) {
            ArrayList var6 = new ArrayList();
            ArrayList var9 = new ArrayList();
            var6.addAll(a(var5));
            var5.removeAll(var6);
            Iterator var8 = var5.iterator();

            while (var8.hasNext()) {
               ar var7 = (ar)var8.next();
               if (var7.b < var2 - at.j) {
                  var9.add(var7);
                  var8.remove();
                  var6.add(var7);
               } else if (var7.d) {
                  if (var7.b >= var0 - 86400000L) {
                     var8.remove();
                  } else if (!var7.e) {
                     var8.remove();
                     var6.add(var7);
                  }
               } else if ((long)var7.f >= 3L && var7.b < var0 - 86400000L) {
                  var8.remove();
                  var6.add(var7);
               }
            }

            b(var9);
            if (var6.size() > 0) {
               d(var6);
            }

            ArrayList var10 = new ArrayList();
            List var12 = c(var5);
            if (var12 != null && var12.size() > 0) {
               String var13 = aa.b().o;
               Iterator var11 = var12.iterator();

               while (var11.hasNext()) {
                  CrashDetailBean var14 = (CrashDetailBean)var11.next();
                  if (!var13.equals(var14.f)) {
                     var11.remove();
                     var10.add(var14);
                  }
               }
            }

            if (var10.size() > 0) {
               e(var10);
            }

            return var12;
         } else {
            return null;
         }
      }
   }

   private static List<ar> a(List<ar> var0) {
      if (var0 != null && var0.size() != 0) {
         long var1 = System.currentTimeMillis();
         ArrayList var3 = new ArrayList();

         for (ar var4 : var0) {
            if (var4.d && var4.b <= var1 - 86400000L) {
               var3.add(var4);
            }
         }

         return var3;
      } else {
         return null;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private static Map<String, String> a(CrashDetailBean var0, aa var1) {
      HashMap var4 = new HashMap(30);

      Exception var10000;
      label57: {
         try {
            StringBuilder var5 = new StringBuilder();
            var5.append(var0.C);
            var4.put("A9", var5.toString());
            var5 = new StringBuilder();
            var5.append(var0.D);
            var4.put("A11", var5.toString());
            var5 = new StringBuilder();
            var5.append(var0.E);
            var4.put("A10", var5.toString());
            var5 = new StringBuilder();
            var5.append(var0.f);
            var4.put("A23", var5.toString());
            var5 = new StringBuilder();
            var1.getClass();
            var4.put("A7", var5.toString());
            var5 = new StringBuilder();
            var5.append(aa.n());
            var4.put("A6", var5.toString());
            var5 = new StringBuilder();
            var5.append(var1.m());
            var4.put("A5", var5.toString());
            var5 = new StringBuilder();
            var5.append(var1.g());
            var4.put("A22", var5.toString());
            var5 = new StringBuilder();
            var5.append(var0.G);
            var4.put("A2", var5.toString());
            var5 = new StringBuilder();
            var5.append(var0.F);
            var4.put("A1", var5.toString());
            var5 = new StringBuilder();
            var5.append(var1.k);
            var4.put("A24", var5.toString());
            var5 = new StringBuilder();
            var5.append(var0.H);
            var4.put("A17", var5.toString());
            var5 = new StringBuilder();
            var5.append(var1.g());
            var4.put("A25", var5.toString());
            var5 = new StringBuilder();
            var5.append(var1.q());
            var4.put("A15", var5.toString());
            var5 = new StringBuilder();
            var5.append(var1.r());
            var4.put("A13", var5.toString());
            var5 = new StringBuilder();
            var5.append(var0.A);
            var4.put("A34", var5.toString());
            if (var1.G != null) {
               var5 = new StringBuilder();
               var5.append(var1.G);
               var4.put("productIdentify", var5.toString());
            }
         } catch (Exception var10) {
            var10000 = var10;
            boolean var10001 = false;
            break label57;
         }

         int var2;
         try {
            StringBuilder var28 = new StringBuilder();
            var28.append(URLEncoder.encode(var0.L, "utf-8"));
            var4.put("A26", var28.toString());
            var2 = var0.b;
         } catch (Exception var9) {
            var10000 = var9;
            boolean var43 = false;
            break label57;
         }

         boolean var3 = true;
         if (var2 == 1) {
            try {
               StringBuilder var29 = new StringBuilder();
               var29.append(var0.O);
               var4.put("A27", var29.toString());
               var29 = new StringBuilder();
               var29.append(var0.N);
               var4.put("A28", var29.toString());
               var29 = new StringBuilder();
               var29.append(var0.k);
               var4.put("A29", var29.toString());
            } catch (Exception var8) {
               var10000 = var8;
               boolean var44 = false;
               break label57;
            }
         }

         StringBuilder var34;
         label39: {
            try {
               var34 = new StringBuilder();
               var34.append(var0.P);
               var4.put("A30", var34.toString());
               var34 = new StringBuilder();
               var34.append(var0.Q);
               var4.put("A18", var34.toString());
               var34 = new StringBuilder();
               if (!var0.R) {
                  break label39;
               }
            } catch (Exception var7) {
               var10000 = var7;
               boolean var45 = false;
               break label57;
            }

            var3 = false;
         }

         try {
            var34.append(var3);
            var4.put("A36", var34.toString());
            var34 = new StringBuilder();
            var34.append(var1.z);
            var4.put("F02", var34.toString());
            var34 = new StringBuilder();
            var34.append(var1.A);
            var4.put("F03", var34.toString());
            var34 = new StringBuilder();
            var34.append(var1.d());
            var4.put("F04", var34.toString());
            var34 = new StringBuilder();
            var34.append(var1.B);
            var4.put("F05", var34.toString());
            var34 = new StringBuilder();
            var34.append(var1.y);
            var4.put("F06", var34.toString());
            var34 = new StringBuilder();
            var34.append(var1.E);
            var4.put("F08", var34.toString());
            var34 = new StringBuilder();
            var34.append(var1.F);
            var4.put("F09", var34.toString());
            var34 = new StringBuilder();
            var34.append(var1.C);
            var4.put("F10", var34.toString());
            a(var4, var0);
            return var4;
         } catch (Exception var6) {
            var10000 = var6;
            boolean var46 = false;
         }
      }

      Exception var11 = var10000;
      var11.printStackTrace();
      al.a(var11);
      return var4;
   }

   private static void a(CrashDetailBean var0, List<CrashDetailBean> var1) {
      StringBuilder var5 = new StringBuilder(128);

      for (int var2 = 1; var2 < var1.size(); var2++) {
         CrashDetailBean var6 = (CrashDetailBean)var1.get(var2);
         if (var6.s != null) {
            String[] var9 = var6.s.split("\n");
            if (var9 != null) {
               for (String var7 : var9) {
                  if (!var0.s.contains(var7)) {
                     var0.t++;
                     var5.append(var7);
                     var5.append("\n");
                  }
               }
            }
         }
      }

      StringBuilder var8 = new StringBuilder();
      var8.append(var0.s);
      var8.append(var5.toString());
      var0.s = var8.toString();
   }

   private static void a(CrashDetailBean var0, Map<String, String> var1) {
      if (var1 != null && !var1.isEmpty()) {
         var0.S = new LinkedHashMap<>(var1.size());

         for (Entry var4 : var1.entrySet()) {
            if (!ap.b((String)var4.getKey())) {
               String var2 = (String)var4.getKey();
               String var5 = var2;
               if (var2.length() > 100) {
                  var5 = var2.substring(0, 100);
                  al.d("setted key length is over limit %d substring to %s", 100, var5);
               }

               if (!ap.b((String)var4.getValue()) && ((String)var4.getValue()).length() > 100000) {
                  var2 = ((String)var4.getValue()).substring(((String)var4.getValue()).length() - 100000);
                  al.d("setted %s value length is over limit %d substring", var5, 100000);
               } else {
                  var2 = (String)var4.getValue();
               }

               var0.S.put(var5, var2);
               al.a("add setted key %s value size:%d", var5, var2.length());
            }
         }
      } else {
         al.d("extra map is empty. CrashBean won't have userDatas.");
      }
   }

   public static void a(String var0, String var1, String var2, String var3, String var4, CrashDetailBean var5) {
      aa var6 = aa.b();
      if (var6 != null) {
         al.e("#++++++++++Record By Bugly++++++++++#");
         al.e("# You can use Bugly(http:\\\\bugly.qq.com) to get more Crash Detail!");
         al.e("# PKG NAME: %s", var6.c);
         al.e("# APP VER: %s", var6.o);
         al.e("# SDK VER: %s", var6.h);
         al.e("# LAUNCH TIME: %s", ap.a(new Date(aa.b().a)));
         al.e("# CRASH TYPE: %s", var0);
         al.e("# CRASH TIME: %s", var1);
         al.e("# CRASH PROCESS: %s", var2);
         al.e("# CRASH FOREGROUND: %s", var6.a());
         al.e("# CRASH THREAD: %s", var3);
         if (var5 != null) {
            al.e("# REPORT ID: %s", var5.c);
            var1 = var6.h();
            if (var6.r()) {
               var0 = "ROOTED";
            } else {
               var0 = "UNROOT";
            }

            al.e("# CRASH DEVICE: %s %s", var1, var0);
            al.e("# RUNTIME AVAIL RAM:%d ROM:%d SD:%d", var5.C, var5.D, var5.E);
            al.e("# RUNTIME TOTAL RAM:%d ROM:%d SD:%d", var5.F, var5.G, var5.H);
            if (!ap.b(var5.O)) {
               al.e("# EXCEPTION FIRED BY %s %s", var5.O, var5.N);
            } else if (var5.b == 3) {
               if (var5.T == null) {
                  var0 = "null";
               } else {
                  StringBuilder var9 = new StringBuilder();
                  var9.append(var5.T.get("BUGLY_CR_01"));
                  var0 = var9.toString();
               }

               al.e("# EXCEPTION ANR MESSAGE:\n %s", var0);
            }
         }

         if (!ap.b(var4)) {
            al.e("# CRASH STACK: ");
            al.e(var4);
         }

         al.e("#++++++++++++++++++++++++++++++++++++++++++#");
      }
   }

   private static void a(ArrayList<bn> var0, CrashDetailBean var1) {
      if (var1.j) {
         if (var1.s != null && var1.s.length() > 0) {
            try {
               bn var2 = new bn((byte)1, "alltimes.txt", var1.s.getBytes("utf-8"));
               var0.add(var2);
               return;
            } catch (Exception var3) {
               var3.printStackTrace();
               al.a(var3);
            }
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private static void a(ArrayList<bn> var0, CrashDetailBean var1, Context var2) {
      if (var1.b == 3) {
         al.c("crashBean.anrMessages:%s", var1.T);

         Exception var10000;
         label56: {
            label48: {
               try {
                  if (var1.T == null || !var1.T.containsKey("BUGLY_CR_01")) {
                     break label48;
                  }

                  if (!TextUtils.isEmpty(var1.T.get("BUGLY_CR_01"))) {
                     bn var3 = new bn((byte)1, "anrMessage.txt", var1.T.get("BUGLY_CR_01").getBytes("utf-8"));
                     var0.add(var3);
                     al.c("attach anr message");
                  }
               } catch (Exception var7) {
                  var10000 = var7;
                  boolean var10001 = false;
                  break label56;
               }

               try {
                  var1.T.remove("BUGLY_CR_01");
               } catch (Exception var6) {
                  var10000 = var6;
                  boolean var10 = false;
                  break label56;
               }
            }

            try {
               if (var1.v == null) {
                  return;
               }

               var9 = a("trace.zip", var2, var1.v);
            } catch (Exception var5) {
               var10000 = var5;
               boolean var11 = false;
               break label56;
            }

            if (var9 == null) {
               return;
            }

            try {
               al.c("attach traces");
               var0.add(var9);
               return;
            } catch (Exception var4) {
               var10000 = var4;
               boolean var12 = false;
            }
         }

         Exception var8 = var10000;
         var8.printStackTrace();
         al.a(var8);
      }
   }

   private static void a(ArrayList<bn> var0, String var1) {
      if (var1 != null) {
         try {
            bn var2 = new bn((byte)1, "log.txt", var1.getBytes("utf-8"));
            var0.add(var2);
            return;
         } catch (Exception var3) {
            var3.printStackTrace();
            al.a(var3);
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private static void a(ArrayList<bn> var0, String var1, Context var2) {
      if (var1 != null) {
         Exception var10000;
         label27: {
            try {
               var6 = a("backupRecord.zip", var2, var1);
            } catch (Exception var4) {
               var10000 = var4;
               boolean var10001 = false;
               break label27;
            }

            if (var6 != null) {
               try {
                  al.c("attach backup record");
                  var0.add(var6);
               } catch (Exception var3) {
                  var10000 = var3;
                  boolean var7 = false;
                  break label27;
               }
            }

            return;
         }

         Exception var5 = var10000;
         al.a(var5);
      }
   }

   private static void a(ArrayList<bn> var0, List<String> var1) {
      if (var1 != null && !var1.isEmpty()) {
         StringBuilder var2 = new StringBuilder();
         Iterator var4 = var1.iterator();

         while (var4.hasNext()) {
            var2.append((String)var4.next());
         }

         try {
            bn var5 = new bn((byte)1, "martianlog.txt", var2.toString().getBytes("utf-8"));
            var0.add(var5);
            al.c("attach pageTracingList");
            return;
         } catch (Exception var3) {
            var3.printStackTrace();
         }
      }
   }

   private static void a(ArrayList<bn> var0, byte[] var1) {
      if (var1 != null && var1.length > 0) {
         try {
            bn var2 = new bn((byte)2, "buglylog.zip", var1);
            al.c("attach user log");
            var0.add(var2);
            return;
         } catch (Exception var3) {
            al.a(var3);
         }
      }
   }

   private static void a(Map<String, String> var0, CrashDetailBean var1) {
      if (var1.U >= 0) {
         StringBuilder var2 = new StringBuilder();
         var2.append(var1.U);
         var0.put("C01", var2.toString());
      }

      if (var1.V >= 0) {
         StringBuilder var6 = new StringBuilder();
         var6.append(var1.V);
         var0.put("C02", var6.toString());
      }

      if (var1.W != null && var1.W.size() > 0) {
         for (Entry var7 : var1.W.entrySet()) {
            StringBuilder var3 = new StringBuilder("C03_");
            var3.append((String)var7.getKey());
            var0.put(var3.toString(), var7.getValue());
         }
      }

      if (var1.X != null && var1.X.size() > 0) {
         for (Entry var5 : var1.X.entrySet()) {
            StringBuilder var9 = new StringBuilder("C04_");
            var9.append((String)var5.getKey());
            var0.put(var9.toString(), var5.getValue());
         }
      }
   }

   public static void a(boolean var0, List<CrashDetailBean> var1) {
      if (var1 != null && var1.size() > 0) {
         al.c("up finish update state %b", var0);

         for (CrashDetailBean var3 : var1) {
            al.c("pre uid:%s uc:%d re:%b me:%b", var3.c, var3.l, var3.d, var3.j);
            var3.l++;
            var3.d = var0;
            al.c("set uid:%s uc:%d re:%b me:%b", var3.c, var3.l, var3.d, var3.j);
         }

         for (CrashDetailBean var5 : var1) {
            at.a().a(var5);
         }

         al.c("update state size %d", var1.size());
      }

      if (!var0) {
         al.b("[crash] upload fail.");
      }
   }

   private static boolean a(CrashDetailBean var0, List<ar> var1, List<ar> var2) {
      Iterator var5 = var1.iterator();
      boolean var3 = false;

      while (var5.hasNext()) {
         ar var4 = (ar)var5.next();
         if (var0.u.equals(var4.c)) {
            if (var4.e) {
               var3 = true;
            }

            var2.add(var4);
         }
      }

      return var3;
   }

   private static boolean a(String var0) {
      if (at.r != null && !at.r.isEmpty()) {
         try {
            al.c("Crash regular filter for crash stack is: %s", at.r);
            if (Pattern.compile(at.r).matcher(var0).find()) {
               al.d("This crash matches the regular filter string set. It will not be record and upload.");
               return true;
            }
         } catch (Exception var1) {
            al.a(var1);
            StringBuilder var2 = new StringBuilder("Failed to compile ");
            var2.append(at.r);
            al.d(var2.toString());
         }
      }

      return false;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static ar b(Cursor var0) {
      if (var0 == null) {
         return null;
      } else {
         Throwable var10000;
         label164: {
            int var1;
            ar var4;
            try {
               var4 = new ar();
               var4.a = var0.getLong(var0.getColumnIndex("_id"));
               var4.b = var0.getLong(var0.getColumnIndex("_tm"));
               var4.c = var0.getString(var0.getColumnIndex("_s1"));
               var1 = var0.getInt(var0.getColumnIndex("_up"));
            } catch (Throwable var24) {
               var10000 = var24;
               boolean var10001 = false;
               break label164;
            }

            boolean var3 = false;
            boolean var2;
            if (var1 == 1) {
               var2 = true;
            } else {
               var2 = false;
            }

            try {
               var4.d = var2;
            } catch (Throwable var23) {
               var10000 = var23;
               boolean var27 = false;
               break label164;
            }

            var2 = var3;

            label150: {
               try {
                  if (var0.getInt(var0.getColumnIndex("_me")) != 1) {
                     break label150;
                  }
               } catch (Throwable var22) {
                  var10000 = var22;
                  boolean var28 = false;
                  break label164;
               }

               var2 = true;
            }

            label145:
            try {
               var4.e = var2;
               var4.f = var0.getInt(var0.getColumnIndex("_uc"));
               return var4;
            } catch (Throwable var21) {
               var10000 = var21;
               boolean var29 = false;
               break label145;
            }
         }

         Throwable var25 = var10000;
         if (!al.a(var25)) {
            var25.printStackTrace();
         }

         return null;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static List<ar> b() {
      ArrayList var5 = new ArrayList();
      Cursor var2 = null;

      Throwable var167;
      label1089: {
         Cursor var4;
         try {
            var4 = w.a().a("t_cr", new String[]{"_id", "_tm", "_s1", "_up", "_me", "_uc"}, null);
         } finally {
            break label1089;
         }

         if (var4 == null) {
            if (var4 != null) {
               var4.close();
            }

            return null;
         }

         Throwable var10000;
         label1090: {
            int var0;
            try {
               var0 = var4.getCount();
            } catch (Throwable var162) {
               var10000 = var162;
               boolean var10001 = false;
               break label1090;
            }

            if (var0 <= 0) {
               if (var4 != null) {
                  var4.close();
               }

               return var5;
            }

            try {
               var3 = new StringBuilder();
               var3.append("_id in (");
            } catch (Throwable var161) {
               var10000 = var161;
               boolean var170 = false;
               break label1090;
            }

            var0 = 0;

            while (true) {
               boolean var1;
               try {
                  var1 = var4.moveToNext();
               } catch (Throwable var156) {
                  var10000 = var156;
                  boolean var171 = false;
                  break;
               }

               if (!var1) {
                  StringBuilder var165 = var3;

                  try {
                     if (var3.toString().contains(",")) {
                        var165 = new StringBuilder(var3.substring(0, var3.lastIndexOf(",")));
                     }
                  } catch (Throwable var155) {
                     var10000 = var155;
                     boolean var175 = false;
                     break;
                  }

                  try {
                     var165.append(")");
                     var166 = var165.toString();
                     var165.setLength(0);
                  } catch (Throwable var154) {
                     var10000 = var154;
                     boolean var176 = false;
                     break;
                  }

                  if (var0 > 0) {
                     try {
                        al.d("deleted %s illegal data %d", "t_cr", w.a().a("t_cr", var166));
                     } catch (Throwable var152) {
                        var10000 = var152;
                        boolean var177 = false;
                        break;
                     }
                  }

                  if (var4 != null) {
                     var4.close();
                  }

                  return var5;
               }

               try {
                  var164 = b(var4);
               } catch (Throwable var159) {
                  var10000 = var159;
                  boolean var172 = false;
                  break;
               }

               if (var164 != null) {
                  try {
                     var5.add(var164);
                  } catch (Throwable var158) {
                     var10000 = var158;
                     boolean var174 = false;
                     break;
                  }
               } else {
                  boolean var78 = false /* VF: Semaphore variable */;

                  try {
                     var78 = true;
                     var3.append(var4.getLong(var4.getColumnIndex("_id")));
                     var3.append(",");
                     var78 = false;
                  } finally {
                     if (var78) {
                        try {
                           al.d("unknown id!");
                           continue;
                        } catch (Throwable var157) {
                           var10000 = var157;
                           boolean var173 = false;
                           break;
                        }
                     }
                  }

                  var0++;
               }
            }
         }

         var167 = var10000;
         var2 = var4;
      }

      try {
         if (!al.a(var167)) {
            var167.printStackTrace();
         }
      } finally {
         if (var2 != null) {
            var2.close();
         }
      }

      return var5;
   }

   private static void b(CrashDetailBean var0, List<ar> var1) {
      StringBuilder var2 = new StringBuilder(64);

      for (ar var3 : var1) {
         if (!var3.e && !var3.d) {
            String var4 = var0.s;
            StringBuilder var6 = new StringBuilder();
            var6.append(var3.b);
            if (!var4.contains(var6.toString())) {
               var0.t++;
               var2.append(var3.b);
               var2.append("\n");
            }
         }
      }

      StringBuilder var7 = new StringBuilder();
      var7.append(var0.s);
      var7.append(var2.toString());
      var0.s = var7.toString();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private static void b(ArrayList<bn> var0, CrashDetailBean var1, Context var2) {
      if (var1.b == 1) {
         if (var1.v != null) {
            Exception var10000;
            label33: {
               try {
                  var6 = a("tomb.zip", var2, var1.v);
               } catch (Exception var4) {
                  var10000 = var4;
                  boolean var10001 = false;
                  break label33;
               }

               if (var6 != null) {
                  try {
                     al.c("attach tombs");
                     var0.add(var6);
                  } catch (Exception var3) {
                     var10000 = var3;
                     boolean var7 = false;
                     break label33;
                  }
               }

               return;
            }

            Exception var5 = var10000;
            al.a(var5);
         }
      }
   }

   private static void b(ArrayList<bn> var0, String var1) {
      if (var1 != null) {
         try {
            bn var2 = new bn((byte)1, "jniLog.txt", var1.getBytes("utf-8"));
            var0.add(var2);
            return;
         } catch (Exception var3) {
            var3.printStackTrace();
            al.a(var3);
         }
      }
   }

   private static void b(ArrayList<bn> var0, byte[] var1) {
      if (var1 != null && var1.length > 0) {
         try {
            bn var2 = new bn((byte)1, "userExtraByteData", var1);
            var0.add(var2);
            al.c("attach extraData");
            return;
         } catch (Exception var3) {
            al.a(var3);
         }
      }
   }

   private static void b(List<ar> var0) {
      List var1 = c(var0);
      if (var1 != null && !var1.isEmpty()) {
         ArrayList var4 = new ArrayList();

         for (CrashDetailBean var2 : var1) {
            String var5 = l.get(var2.b);
            if (!TextUtils.isEmpty(var5)) {
               al.c("find expired data,crashId:%s eventType:%s", var2.c, var5);
               var4.add(new ag.c(var2.c, var5, var2.r, false, 0L, "expired", null));
            }
         }

         ag.a.a().a(var4);
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private boolean b(CrashDetailBean var1, List<ar> var2, List<ar> var3) {
      int var5 = var1.b;
      boolean var4;
      if (var5 != 0 && var5 != 1) {
         var4 = false;
      } else {
         var4 = true;
      }

      boolean var15;
      if (var5 == 3) {
         var15 = true;
      } else {
         var15 = false;
      }

      boolean var6;
      if (!p.c) {
         if (!var15 && !var4) {
            var6 = true;
         } else {
            var6 = at.e;
         }
      } else {
         var6 = false;
      }

      if (!var6) {
         return false;
      } else {
         Exception var10000;
         label81: {
            ArrayList var7 = new ArrayList(10);
            if (!a(var1, var2, var7)) {
               try {
                  if (var7.size() < at.d) {
                     return false;
                  }
               } catch (Exception var11) {
                  var10000 = var11;
                  boolean var10001 = false;
                  break label81;
               }
            }

            try {
               al.a("same crash occur too much do merged!");
               var1 = a(var7, var1);
               var16 = var7.iterator();
            } catch (Exception var9) {
               var10000 = var9;
               boolean var17 = false;
               break label81;
            }

            while (true) {
               try {
                  if (!var16.hasNext()) {
                     break;
                  }

                  ar var14 = (ar)var16.next();
                  if (var14.a != var1.a) {
                     var3.add(var14);
                  }
               } catch (Exception var10) {
                  var10000 = var10;
                  boolean var18 = false;
                  break label81;
               }
            }

            try {
               this.b(var1);
               d(var3);
               al.b("[crash] save crash success. For this device crash many times, it will not upload crashes immediately");
               return true;
            } catch (Exception var8) {
               var10000 = var8;
               boolean var19 = false;
            }
         }

         Exception var13 = var10000;
         al.a(var13);
         al.d("Failed to merge crash.");
         return false;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static ContentValues c(CrashDetailBean var0) {
      if (var0 == null) {
         return null;
      } else {
         Throwable var10000;
         label185: {
            ContentValues var4;
            try {
               var4 = new ContentValues();
               if (var0.a > 0L) {
                  var4.put("_id", var0.a);
               }
            } catch (Throwable var24) {
               var10000 = var24;
               boolean var10001 = false;
               break label185;
            }

            boolean var3;
            try {
               var4.put("_tm", var0.r);
               var4.put("_s1", var0.u);
               var3 = var0.d;
            } catch (Throwable var23) {
               var10000 = var23;
               boolean var27 = false;
               break label185;
            }

            byte var2 = 1;
            byte var1;
            if (var3) {
               var1 = 1;
            } else {
               var1 = 0;
            }

            label173: {
               label172: {
                  try {
                     var4.put("_up", Integer.valueOf(var1));
                     if (var0.j) {
                        break label172;
                     }
                  } catch (Throwable var22) {
                     var10000 = var22;
                     boolean var28 = false;
                     break label185;
                  }

                  var1 = 0;
                  break label173;
               }

               var1 = var2;
            }

            label166:
            try {
               var4.put("_me", Integer.valueOf(var1));
               var4.put("_uc", var0.l);
               var4.put("_dt", ap.a(var0));
               return var4;
            } catch (Throwable var21) {
               var10000 = var21;
               boolean var29 = false;
               break label166;
            }
         }

         Throwable var25 = var10000;
         if (!al.a(var25)) {
            var25.printStackTrace();
         }

         return null;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static List<CrashDetailBean> c(List<ar> var0) {
      if (var0 != null && var0.size() != 0) {
         StringBuilder var2 = new StringBuilder();
         var2.append("_id in (");
         Iterator var116 = var0.iterator();

         while (var116.hasNext()) {
            var2.append(((ar)var116.next()).a);
            var2.append(",");
         }

         StringBuilder var117 = var2;
         if (var2.toString().contains(",")) {
            var117 = new StringBuilder(var2.substring(0, var2.lastIndexOf(",")));
         }

         var117.append(")");
         String var119 = var117.toString();
         var117.setLength(0);

         Cursor var3;
         try {
            var3 = w.a().a("t_cr", null, var119);
         } finally {
            ;
         }

         if (var3 == null) {
            if (var3 != null) {
               var3.close();
            }

            return null;
         } else {
            ArrayList var4;
            label845: {
               Throwable var10000;
               label846: {
                  try {
                     var4 = new ArrayList();
                     var117.append("_id in (");
                  } catch (Throwable var115) {
                     var10000 = var115;
                     boolean var10001 = false;
                     break label846;
                  }

                  int var1 = 0;

                  while (true) {
                     try {
                        if (!var3.moveToNext()) {
                           break;
                        }

                        var120 = a(var3);
                     } catch (Throwable var114) {
                        var10000 = var114;
                        boolean var125 = false;
                        break label846;
                     }

                     if (var120 != null) {
                        try {
                           var4.add(var120);
                        } catch (Throwable var112) {
                           var10000 = var112;
                           boolean var127 = false;
                           break label846;
                        }
                     } else {
                        boolean var65 = false /* VF: Semaphore variable */;

                        try {
                           var65 = true;
                           var117.append(var3.getLong(var3.getColumnIndex("_id")));
                           var117.append(",");
                           var65 = false;
                        } finally {
                           if (var65) {
                              try {
                                 al.d("unknown id!");
                                 continue;
                              } catch (Throwable var111) {
                                 var10000 = var111;
                                 boolean var126 = false;
                                 break label846;
                              }
                           }
                        }

                        var1++;
                     }
                  }

                  var2 = var117;

                  try {
                     if (var117.toString().contains(",")) {
                        var2 = new StringBuilder(var117.substring(0, var117.lastIndexOf(",")));
                     }
                  } catch (Throwable var110) {
                     var10000 = var110;
                     boolean var128 = false;
                     break label846;
                  }

                  try {
                     var2.append(")");
                     var118 = var2.toString();
                  } catch (Throwable var109) {
                     var10000 = var109;
                     boolean var129 = false;
                     break label846;
                  }

                  if (var1 <= 0) {
                     break label845;
                  }

                  label799:
                  try {
                     al.d("deleted %s illegal data %d", "t_cr", w.a().a("t_cr", var118));
                     break label845;
                  } catch (Throwable var108) {
                     var10000 = var108;
                     boolean var130 = false;
                     break label799;
                  }
               }

               Throwable var122 = var10000;

               try {
                  if (!al.a(var122)) {
                     var122.printStackTrace();
                  }
               } finally {
                  if (var3 != null) {
                     var3.close();
                  }
               }

               return null;
            }

            if (var3 != null) {
               var3.close();
            }

            return var4;
         }
      } else {
         return null;
      }
   }

   private static void c(ArrayList<bn> var0, String var1) {
      if (!ap.b(var1)) {
         try {
            bn var2 = new bn((byte)1, "crashInfos.txt", var1.getBytes("utf-8"));
            al.c("attach crash infos");
            var0.add(var2);
            return;
         } catch (Exception var3) {
            var3.printStackTrace();
            al.a(var3);
         }
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void d(List<ar> var0) {
      if (var0 != null && var0.size() != 0) {
         StringBuilder var1 = new StringBuilder();
         var1.append("_id in (");
         Iterator var4 = var0.iterator();

         while (var4.hasNext()) {
            var1.append(((ar)var4.next()).a);
            var1.append(",");
         }

         var1 = new StringBuilder(var1.substring(0, var1.lastIndexOf(",")));
         var1.append(")");
         String var5 = var1.toString();
         var1.setLength(0);

         label47:
         try {
            al.c("deleted %s data %d", "t_cr", w.a().a("t_cr", var5));
            return;
         } catch (Throwable var3) {
            if (!al.a(var3)) {
               var3.printStackTrace();
            }
            break label47;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private boolean d(CrashDetailBean var1) {
      Throwable var10000;
      label333: {
         String var71;
         try {
            al.c("save eup logs");
            aa var3 = aa.b();
            String var4 = var3.e();
            String var5 = var3.o;
            String var6 = var1.A;
            StringBuilder var2 = new StringBuilder("#--------\npackage:");
            var2.append(var4);
            var2.append("\nversion:");
            var2.append(var5);
            var2.append("\nsdk:");
            var2.append(var3.h);
            var2.append("\nprocess:");
            var2.append(var6);
            var2.append("\ndate:");
            Date var70 = new Date(var1.r);
            var2.append(ap.a(var70));
            var2.append("\ntype:");
            var2.append(var1.n);
            var2.append("\nmessage:");
            var2.append(var1.o);
            var2.append("\nstack:\n");
            var2.append(var1.q);
            var2.append("\neupID:");
            var2.append(var1.c);
            var2.append("\n");
            var71 = var2.toString();
         } catch (Throwable var62) {
            var10000 = var62;
            boolean var10001 = false;
            break label333;
         }

         String var63 = null;

         label334: {
            label335: {
               try {
                  if (at.m != null) {
                     break label335;
                  }
               } catch (Throwable var61) {
                  var10000 = var61;
                  boolean var72 = false;
                  break label333;
               }

               try {
                  if (Environment.getExternalStorageState().equals("mounted")) {
                     String var64 = Environment.getExternalStorageDirectory().getAbsolutePath();
                     StringBuilder var67 = new StringBuilder();
                     var67.append(var64);
                     var67.append("/Tencent/");
                     var67.append(this.b.getPackageName());
                     var63 = var67.toString();
                  }
                  break label334;
               } catch (Throwable var60) {
                  var10000 = var60;
                  boolean var73 = false;
                  break label333;
               }
            }

            File var68;
            try {
               var68 = new File(at.m);
            } catch (Throwable var58) {
               var10000 = var58;
               boolean var74 = false;
               break label333;
            }

            File var65 = var68;

            try {
               if (var68.isFile()) {
                  var65 = var68.getParentFile();
               }
            } catch (Throwable var59) {
               var10000 = var59;
               boolean var75 = false;
               break label333;
            }

            try {
               var63 = var65.getAbsolutePath();
            } catch (Throwable var57) {
               var10000 = var57;
               boolean var76 = false;
               break label333;
            }
         }

         label304:
         try {
            StringBuilder var69 = new StringBuilder();
            var69.append(var63);
            var69.append("/euplog.txt");
            am.a(var69.toString(), var71, at.n);
            return true;
         } catch (Throwable var56) {
            var10000 = var56;
            boolean var77 = false;
            break label304;
         }
      }

      Throwable var66 = var10000;
      al.d("rqdp{  save error} %s", var66.toString());
      if (!al.a(var66)) {
         var66.printStackTrace();
      }

      return false;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private static String e(CrashDetailBean var0) {
      Exception var10000;
      label38: {
         Pair var1;
         try {
            var1 = h.get(var0.b);
         } catch (Exception var4) {
            var10000 = var4;
            boolean var10001 = false;
            break label38;
         }

         if (var1 == null) {
            try {
               al.e("crash type error! %d", var0.b);
               return "";
            } catch (Exception var2) {
               var10000 = var2;
               boolean var9 = false;
            }
         } else {
            label39: {
               try {
                  if (var0.j) {
                     return (String)var1.first;
                  }
               } catch (Exception var5) {
                  var10000 = var5;
                  boolean var7 = false;
                  break label39;
               }

               try {
                  return (String)var1.second;
               } catch (Exception var3) {
                  var10000 = var3;
                  boolean var8 = false;
               }
            }
         }
      }

      Exception var6 = var10000;
      al.a(var6);
      return "";
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void e(List<CrashDetailBean> var0) {
      Throwable var10000;
      label280: {
         try {
            if (var0.size() == 0) {
               return;
            }
         } catch (Throwable var44) {
            var10000 = var44;
            boolean var10001 = false;
            break label280;
         }

         Iterator var1;
         StringBuilder var2;
         try {
            var2 = new StringBuilder();
            var1 = var0.iterator();
         } catch (Throwable var42) {
            var10000 = var42;
            boolean var49 = false;
            break label280;
         }

         while (true) {
            try {
               if (!var1.hasNext()) {
                  break;
               }

               CrashDetailBean var45 = (CrashDetailBean)var1.next();
               var2.append(" or _id = ");
               var2.append(var45.a);
            } catch (Throwable var43) {
               var10000 = var43;
               boolean var50 = false;
               break label280;
            }
         }

         try {
            var48 = var2.toString();
         } catch (Throwable var41) {
            var10000 = var41;
            boolean var51 = false;
            break label280;
         }

         String var46 = var48;

         try {
            if (var48.length() > 0) {
               var46 = var48.substring(4);
            }
         } catch (Throwable var40) {
            var10000 = var40;
            boolean var52 = false;
            break label280;
         }

         label254:
         try {
            var2.setLength(0);
            al.c("deleted %s data %d", "t_cr", w.a().a("t_cr", var46));
            return;
         } catch (Throwable var39) {
            var10000 = var39;
            boolean var53 = false;
            break label254;
         }
      }

      Throwable var47 = var10000;
      if (!al.a(var47)) {
         var47.printStackTrace();
      }
   }

   public final void a(CrashDetailBean var1) {
      int var2 = var1.b;
      if (var2 != 0) {
         if (var2 != 1) {
            if (var2 == 3 && !at.a().k()) {
               return;
            }
         } else if (!at.a().j()) {
            return;
         }
      } else if (!at.a().j()) {
         return;
      }

      if (this.f != null) {
         al.c("Calling 'onCrashHandleEnd' of RQD crash listener.");
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final void a(List<CrashDetailBean> var1, long var2, boolean var4, boolean var5, boolean var6) {
      if (!aa.a(this.b).f) {
         al.d("warn: not upload process");
      } else {
         ai var9 = this.c;
         if (var9 == null) {
            al.d("warn: upload manager is null");
         } else if (!var6 && !var9.b(at.a)) {
            al.d("warn: not crashHappen or not should upload");
         } else {
            StrategyBean var104 = this.e.c();
            if (!var104.f) {
               al.d("remote report is disable!");
               al.b("[crash] server closed bugly in this app. please check your appid if is correct, and re-install it");
            } else if (var1 != null && var1.size() != 0) {
               Throwable var10000;
               label511: {
                  String var10;
                  bp var11;
                  try {
                     var10 = var104.r;
                     var105 = StrategyBean.b;
                     var11 = a(this.b, var1, aa.b());
                  } catch (Throwable var102) {
                     var10000 = var102;
                     boolean var10001 = false;
                     break label511;
                  }

                  if (var11 == null) {
                     label487:
                     try {
                        al.d("create eupPkg fail!");
                        return;
                     } catch (Throwable var94) {
                        var10000 = var94;
                        boolean var108 = false;
                        break label487;
                     }
                  } else {
                     label507: {
                        try {
                           var106 = ae.a((m)var11);
                        } catch (Throwable var101) {
                           var10000 = var101;
                           boolean var109 = false;
                           break label507;
                        }

                        if (var106 == null) {
                           label489:
                           try {
                              al.d("send encode fail!");
                              return;
                           } catch (Throwable var95) {
                              var10000 = var95;
                              boolean var110 = false;
                              break label489;
                           }
                        } else {
                           label503: {
                              bq var12;
                              try {
                                 var12 = ae.a(this.b, 830, var106);
                              } catch (Throwable var100) {
                                 var10000 = var100;
                                 boolean var111 = false;
                                 break label503;
                              }

                              if (var12 == null) {
                                 label491:
                                 try {
                                    al.d("request package is null.");
                                    return;
                                 } catch (Throwable var96) {
                                    var10000 = var96;
                                    boolean var112 = false;
                                    break label491;
                                 }
                              } else {
                                 label499: {
                                    try {
                                       long var7 = System.currentTimeMillis();
                                       var107 = new ah(this, var7, var1, var4) {
                                          final long a;
                                          final List b;
                                          final boolean c;
                                          final as d;

                                          {
                                             this.d = var1;
                                             this.a = var2;
                                             this.b = var4;
                                             this.c = var5;
                                          }

                                          @Override
                                          public final void a(boolean var1, String var2) {
                                             long var5 = System.currentTimeMillis();
                                             long var3 = this.a;
                                             List var8 = this.b;
                                             String var7;
                                             if (this.c) {
                                                var7 = "realtime";
                                             } else {
                                                var7 = "cache";
                                             }

                                             as.a(var8, var1, var5 - var3, var7, var2);
                                             as.a(var1, this.b);
                                          }
                                       };
                                    } catch (Throwable var99) {
                                       var10000 = var99;
                                       boolean var113 = false;
                                       break label499;
                                    }

                                    if (var4) {
                                       label493:
                                       try {
                                          this.c.a(a, var12, var10, var105, var107, var2, var5);
                                          return;
                                       } catch (Throwable var97) {
                                          var10000 = var97;
                                          boolean var114 = false;
                                          break label493;
                                       }
                                    } else {
                                       label495:
                                       try {
                                          this.c.a(a, var12, var10, var105, var107, false);
                                          return;
                                       } catch (Throwable var98) {
                                          var10000 = var98;
                                          boolean var115 = false;
                                          break label495;
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }

               Throwable var103 = var10000;
               al.e("req cr error %s", var103.toString());
               if (!al.b(var103)) {
                  var103.printStackTrace();
               }
            } else {
               al.d("warn: crashList is null or crashList num is 0");
            }
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final boolean a(CrashDetailBean var1, boolean var2) {
      if (var1 == null) {
         al.d("CrashBean is null, won't handle.");
         return true;
      } else {
         this.b(var1);
         if (var2 && var1 != null && (this.g != null || this.f != null)) {
            label1696: {
               for (as.a var5 : i) {
                  boolean var3;
                  if (var5.a == var1.b) {
                     var3 = true;
                  } else {
                     var3 = false;
                  }

                  if (var3) {
                     var2 = var5.a();
                     break label1696;
                  }
               }

               var2 = false;
            }

            if (!var2) {
               al.c("Should not call back.");
            } else {
               label1687: {
                  Throwable var10000;
                  label1713: {
                     Map var193;
                     try {
                        var193 = j;
                        if (!var193.containsKey(var1.b)) {
                           StringBuilder var198 = new StringBuilder("Cannot get crash type for crashBean type:");
                           var198.append(var1.b);
                           al.d(var198.toString());
                           break label1687;
                        }
                     } catch (Throwable var189) {
                        var10000 = var189;
                        boolean var10001 = false;
                        break label1713;
                     }

                     int var191;
                     try {
                        var191 = (Integer)var193.get(var1.b);
                        var194 = this.f;
                     } catch (Throwable var188) {
                        var10000 = var188;
                        boolean var206 = false;
                        break label1713;
                     }

                     Object var202;
                     label1675: {
                        var202 = null;
                        if (var194 != null) {
                           String var6;
                           try {
                              al.c("Calling 'onCrashHandleStart' of RQD crash listener.");
                              al.c("Calling 'getCrashExtraMessage' of RQD crash listener.");
                              var6 = this.f.b();
                           } catch (Throwable var186) {
                              var10000 = var186;
                              boolean var207 = false;
                              break label1713;
                           }

                           if (var6 != null) {
                              try {
                                 var193 = new HashMap(1);
                                 var193.put("userData", var6);
                                 break label1675;
                              } catch (Throwable var185) {
                                 var10000 = var185;
                                 boolean var208 = false;
                                 break label1713;
                              }
                           }
                        } else {
                           try {
                              if (this.g != null) {
                                 al.c("Calling 'onCrashHandleStart' of Bugly crash listener.");
                                 var193 = this.g.onCrashHandleStart(var191, var1.n, var1.o, var1.q);
                                 break label1675;
                              }
                           } catch (Throwable var187) {
                              var10000 = var187;
                              boolean var209 = false;
                              break label1713;
                           }
                        }

                        var193 = null;
                     }

                     label1711: {
                        try {
                           a(var1, var193);
                           al.a("[crash callback] start user's callback:onCrashHandleStart2GetExtraDatas()");
                           if (this.f != null) {
                              al.c("Calling 'getCrashExtraData' of RQD crash listener.");
                              var196 = this.f.a();
                              break label1711;
                           }
                        } catch (Throwable var184) {
                           var10000 = var184;
                           boolean var210 = false;
                           break label1713;
                        }

                        var196 = (byte[])var202;

                        try {
                           if (this.g != null) {
                              al.c("Calling 'onCrashHandleStart2GetExtraDatas' of Bugly crash listener.");
                              var196 = this.g.onCrashHandleStart2GetExtraDatas(var191, var1.n, var1.o, var1.q);
                           }
                        } catch (Throwable var183) {
                           var10000 = var183;
                           boolean var211 = false;
                           break label1713;
                        }
                     }

                     if (var196 == null) {
                        try {
                           al.d("extra user byte is null. CrashBean won't have userExtraByteDatas.");
                        } catch (Throwable var181) {
                           var10000 = var181;
                           boolean var212 = false;
                           break label1713;
                        }
                     } else {
                        label1649: {
                           try {
                              if (var196.length <= 100000) {
                                 var1.Y = var196;
                                 break label1649;
                              }
                           } catch (Throwable var182) {
                              var10000 = var182;
                              boolean var213 = false;
                              break label1713;
                           }

                           try {
                              al.d("extra bytes size %d is over limit %d will drop over part", var196.length, 100000);
                              var1.Y = Arrays.copyOf(var196, 100000);
                           } catch (Throwable var180) {
                              var10000 = var180;
                              boolean var214 = false;
                              break label1713;
                           }
                        }

                        try {
                           al.a("add extra bytes %d ", var196.length);
                        } catch (Throwable var179) {
                           var10000 = var179;
                           boolean var215 = false;
                           break label1713;
                        }
                     }

                     label1637:
                     try {
                        if (this.f != null) {
                           al.c("Calling 'onCrashSaving' of RQD crash listener.");
                           if (!this.f.c()) {
                              al.d("Crash listener 'onCrashSaving' return 'false' thus will not handle this crash.");
                           }
                        }
                        break label1687;
                     } catch (Throwable var178) {
                        var10000 = var178;
                        boolean var216 = false;
                        break label1637;
                     }
                  }

                  Throwable var197 = var10000;
                  al.d("crash handle callback something wrong! %s", var197.getClass().getName());
                  if (!al.a(var197)) {
                     var197.printStackTrace();
                  }
               }
            }
         }

         if (!ab.r()) {
            var1.w = ap.a(at.f, at.k);
         }

         boolean var192;
         label1632: {
            String var199 = var1.q;
            if (at.q != null && !at.q.isEmpty()) {
               al.c("Crash filter for crash stack is: %s", at.q);
               if (var199.contains(at.q)) {
                  al.d("This crash contains the filter string set. It will not be record and upload.");
                  var192 = true;
                  break label1632;
               }
            }

            var192 = false;
         }

         if (var192) {
            return true;
         } else if (a(var1.q)) {
            return true;
         } else {
            if (var1.b != 2) {
               y var200 = new y();
               var200.b = 1;
               var200.c = var1.A;
               var200.d = var1.B;
               var200.e = var1.r;
               w.a().b(1);
               w.a().a(var200);
               al.b("[crash] a crash occur, handling...");
            } else {
               al.b("[crash] a caught exception occur, handling...");
            }

            List var203 = b();
            ArrayList var201 = new ArrayList(10);
            if (var203 != null && var203.size() > 0) {
               var201.addAll(a(var203));
               var203.removeAll(var201);
               if ((long)var203.size() > 20L) {
                  StringBuilder var205 = new StringBuilder();
                  var205.append("_id in (");
                  var205.append("SELECT _id FROM t_cr order by _id limit 5");
                  var205.append(")");
                  String var7 = var205.toString();
                  var205.setLength(0);

                  label1616:
                  try {
                     al.c("deleted first record %s data %d", "t_cr", w.a().a("t_cr", var7));
                  } catch (Throwable var177) {
                     if (!al.a(var177)) {
                        var177.printStackTrace();
                     }
                     break label1616;
                  }
               }

               if (this.b(var1, var203, var201)) {
                  return true;
               }
            }

            this.b(var1);
            String var204 = k.get(var1.b);
            if (!TextUtils.isEmpty(var204)) {
               ag.a.a().a(new ag.c(var1.c, var204, var1.r, true, 0L, "realtime", null));
            }

            d(var201);
            al.b("[crash] save crash success");
            return false;
         }
      }
   }

   public final void b(CrashDetailBean var1) {
      if (var1 != null) {
         ContentValues var4 = c(var1);
         if (var4 != null) {
            long var2 = w.a().a("t_cr", var4, null);
            if (var2 >= 0L) {
               al.c("insert %s success!", "t_cr");
               var1.a = var2;
            }
         }

         if (at.l) {
            this.d(var1);
         }
      }
   }

   public final void b(CrashDetailBean var1, boolean var2) {
      if (at.o) {
         al.a("try to upload right now");
         ArrayList var4 = new ArrayList();
         var4.add(var1);
         boolean var3;
         if (var1.b == 7) {
            var3 = true;
         } else {
            var3 = false;
         }

         this.a(var4, 3000L, var2, var3, var2);
      } else {
         al.a("do not upload spot crash right now, crash would be uploaded when app next start");
      }
   }

   abstract static class a {
      final int a;

      private a(int var1) {
         this.a = var1;
      }

      abstract boolean a();
   }

   static final class b extends as.a {
      private b() {
         super(3, (byte)0);
      }

      @Override
      final boolean a() {
         return at.a().k();
      }
   }

   static final class c extends as.a {
      private c() {
         super(7, (byte)0);
      }

      @Override
      final boolean a() {
         return true;
      }
   }

   static final class d extends as.a {
      private d() {
         super(2, (byte)0);
      }

      @Override
      final boolean a() {
         return true;
      }
   }

   static final class e extends as.a {
      private e() {
         super(0, (byte)0);
      }

      @Override
      final boolean a() {
         return at.a().j();
      }
   }

   static final class f extends as.a {
      private f() {
         super(5, (byte)0);
      }

      @Override
      final boolean a() {
         return (at.a().B & 2) > 0;
      }
   }

   static final class g extends as.a {
      private g() {
         super(6, (byte)0);
      }

      @Override
      final boolean a() {
         return (at.a().B & 1) > 0;
      }
   }

   static final class h extends as.a {
      private h() {
         super(1, (byte)0);
      }

      @Override
      final boolean a() {
         return at.a().j();
      }
   }

   static final class i extends as.a {
      private i() {
         super(4, (byte)0);
      }

      @Override
      final boolean a() {
         return (at.a().B & 4) > 0;
      }
   }
}
