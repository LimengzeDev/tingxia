package com.efs.sdk.launch;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.efs.sdk.base.EfsReporter;
import com.efs.sdk.base.integrationtesting.IntegrationTestingUtil;
import com.efs.sdk.base.protocol.record.EfsJSONLog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class b {
   private static long a;
   private static long b;
   private static long c;
   private static long d;
   private static long e;
   private static boolean f;
   private static boolean g;
   private static boolean h;
   private static long i;
   private static long j;
   private static int k;
   private static List<EfsJSONLog> l = new ArrayList<>();
   private static Map<String, Long[]> m = new HashMap<>();

   public static void a(Activity var0, String var1, boolean var2) {
      if (TextUtils.equals(var1, "page_onCreate")) {
         if (var2) {
            if (LaunchManager.isDebug) {
               Log.i("LaunchTrace", "onCreate");
            }

            d = System.currentTimeMillis();
            return;
         }
      } else if (TextUtils.equals(var1, "page_onReStart")) {
         if (var2 && k == 0) {
            if (LaunchManager.isDebug) {
               Log.i("LaunchTrace", "onRestart");
            }

            e = System.currentTimeMillis();
            g = true;
            return;
         }
      } else if (TextUtils.equals(var1, "page_onStart")) {
         if (var2) {
            if (LaunchManager.isDebug) {
               Log.i("LaunchTrace", "onStart");
            }

            k++;
            h = true;
            return;
         }
      } else if (TextUtils.equals(var1, "page_onResume")) {
         if (!var2) {
            if (LaunchManager.isDebug) {
               Log.i("LaunchTrace", "onResume");
            }

            if (f) {
               f = false;
               long var6 = System.currentTimeMillis();
               long var4 = var6 - c;
               if (LaunchManager.isDebug) {
                  Log.i("LaunchTrace", "loadTime is ".concat(String.valueOf(var4)));
               }

               long var8 = var6 - a;
               if (LaunchManager.isDebug) {
                  Log.i("LaunchTrace", "======>>>>>> coldTime is ".concat(String.valueOf(var8)));
               }

               int var3 = com.efs.sdk.launch.c.d(var0.getApplicationContext()) ^ 1;
               if (LaunchManager.isDebug) {
                  Log.i("LaunchTrace", "type is ".concat(String.valueOf(var3)));
               }

               a(var0.getApplicationContext(), var3, var0.getClass().getName(), var8, a, b, i, c, j, var6, var4, 0L, 0L, m);
            } else {
               label79:
               if (k == 1) {
                  String var10;
                  Context var11;
                  byte var12;
                  long var13;
                  long var14;
                  if (g) {
                     g = false;
                     var13 = System.currentTimeMillis() - e;
                     if (LaunchManager.isDebug) {
                        Log.i("LaunchTrace", "======>>>>>> hotTime is ".concat(String.valueOf(var13)));
                     }

                     var11 = var0.getApplicationContext();
                     var10 = var0.getClass().getName();
                     var12 = 2;
                     var14 = 0L;
                  } else {
                     if (!h) {
                        break label79;
                     }

                     var14 = System.currentTimeMillis() - d;
                     if (LaunchManager.isDebug) {
                        Log.i("LaunchTrace", "======>>>>>> warmTime is ".concat(String.valueOf(var14)));
                     }

                     var11 = var0.getApplicationContext();
                     var10 = var0.getClass().getName();
                     var12 = 3;
                     var13 = 0L;
                  }

                  a(var11, var12, var10, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, var13, var14, m);
               }
            }

            h = false;
            return;
         }
      } else if (TextUtils.equals(var1, "page_onStop") && var2) {
         if (LaunchManager.isDebug) {
            Log.i("LaunchTrace", "onStop");
         }

         k--;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void a(
      Context var0,
      int var1,
      String var2,
      long var3,
      long var5,
      long var7,
      long var9,
      long var11,
      long var13,
      long var15,
      long var17,
      long var19,
      long var21,
      Map<String, Long[]> var23
   ) {
      label1593:
      if (LaunchManager.isInit()) {
         LaunchConfigManager var156 = LaunchManager.getLaunchConfigManager();
         if ((var156 == null || !var156.enableTracer()) && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
            if (LaunchManager.isDebug) {
               Log.i("LaunchTrace", "launch --->>> config no init or enable is false");
            }

            return;
         }

         var157 = new EfsJSONLog("startperf");
         var157.put("w_type", Integer.valueOf(var1));
         var157.put("w_url", var2);
         var157.put("l_version", "0.0.3.umeng");
         label1585:
         if (var1 != 0 && var1 != 1) {
            Long var151;
            if (var1 == 2) {
               var151 = var19;
            } else {
               if (var1 != 3) {
                  break label1585;
               }

               var151 = var21;
            }

            var157.put("wl_avgv", var151);
         } else {
            var157.put("wl_avgv", Long.valueOf(var3));
            var157.put("wd_init", Long.valueOf(var5));
            var157.put("wd_inittm", Long.valueOf(var7));
            var157.put("wl_init", Long.valueOf(var9));
            var157.put("wd_build", Long.valueOf(var7));
            var157.put("wd_buildtm", Long.valueOf(var11));
            var157.put("wl_build", Long.valueOf(var13));
            var157.put("wd_page", Long.valueOf(var11));
            var157.put("wd_pagetm", Long.valueOf(var15));
            var157.put("wl_page", Long.valueOf(var17));
            if (var23 != null && !var23.isEmpty()) {
               JSONObject var150 = new JSONObject();

               for (Entry var163 : var23.entrySet()) {
                  String var160 = (String)var163.getKey();
                  Long[] var164 = (Long[])var163.getValue();
                  if (var160 != null && var164 != null) {
                     try {
                        JSONArray var165 = new JSONArray();
                        var165.put(var164[0]);
                        var165.put(var164[1]);
                        var150.put(var160, var165);
                     } finally {
                        continue;
                     }
                  }
               }

               var157.put("userExtra", var150);
            }
         }

         String var143 = com.efs.sdk.launch.c.a(var0);
         if (LaunchManager.isDebug) {
            Log.i("LaunchTrace", "umid is ".concat(String.valueOf(var143)));
         }

         if (var143 != null && !TextUtils.isEmpty(var143)) {
            if (LaunchManager.isDebug) {
               StringBuilder var145 = new StringBuilder("send current launch report --->>> ");
               var145.append(var157.generateString());
               Log.i("LaunchTrace", var145.toString());
            }

            EfsReporter var146 = LaunchManager.getReporter();
            if (var146 != null) {
               var146.send(var157);
            }

            return;
         }

         List var144 = l;
         if (var144 != null && var144.size() < 3) {
            l.add(var157);
            if (LaunchManager.isDebug) {
               var140 = new StringBuilder("cache launch report --->>> ");
               var2 = var157.generateString();
               break label1593;
            }
         } else if (LaunchManager.isDebug) {
            Log.i("LaunchTrace", "cache launch size over!");
         }

         return;
      } else {
         label1643: {
            if (var1 == 0) {
               if (LaunchManager.isDebug) {
                  Log.i("LaunchTrace", "no init, local cache cold launch, type is 0 !");
               }

               JSONObject var155 = new JSONObject();

               Throwable var10000;
               label1633: {
                  try {
                     var155.put("w_type", var1);
                     var155.put("w_url", var2);
                     var155.put("l_version", "0.0.3.umeng");
                     var155.put("wl_avgv", var3);
                     var155.put("wd_init", var5);
                     var155.put("wd_inittm", var7);
                     var155.put("wl_init", var9);
                     var155.put("wd_build", var7);
                     var155.put("wd_buildtm", var11);
                     var155.put("wl_build", var13);
                     var155.put("wd_page", var11);
                     var155.put("wd_pagetm", var15);
                     var155.put("wl_page", var17);
                  } catch (Throwable var133) {
                     var10000 = var133;
                     boolean var10001 = false;
                     break label1633;
                  }

                  label1540:
                  if (var23 != null) {
                     try {
                        if (var23.isEmpty()) {
                           break label1540;
                        }

                        var149 = new JSONObject();
                        var153 = var23.entrySet().iterator();
                     } catch (Throwable var130) {
                        var10000 = var130;
                        boolean var166 = false;
                        break label1633;
                     }

                     while (true) {
                        String var159;
                        Long[] var162;
                        try {
                           if (!var153.hasNext()) {
                              break;
                           }

                           Entry var161 = (Entry)var153.next();
                           var159 = (String)var161.getKey();
                           var162 = (Long[])var161.getValue();
                        } catch (Throwable var132) {
                           var10000 = var132;
                           boolean var167 = false;
                           break label1633;
                        }

                        if (var159 != null && var162 != null) {
                           try {
                              JSONArray var27 = new JSONArray();
                              var27.put(var162[0]);
                              var27.put(var162[1]);
                              var149.put(var159, var27);
                           } finally {
                              continue;
                           }
                        }
                     }

                     try {
                        var155.put("userExtra", var149);
                     } catch (Throwable var129) {
                        var10000 = var129;
                        boolean var168 = false;
                        break label1633;
                     }
                  }

                  label1520:
                  try {
                     com.efs.sdk.launch.c.a(var0, var155.toString());
                     if (LaunchManager.isDebug) {
                        StringBuilder var142 = new StringBuilder("no init, cache first launch, content is ");
                        var142.append(var155.toString());
                        Log.i("LaunchTrace", var142.toString());
                     }

                     return;
                  } catch (Throwable var128) {
                     var10000 = var128;
                     boolean var169 = false;
                     break label1520;
                  }
               }

               Throwable var141 = var10000;
               var141.printStackTrace();
               return;
            }

            if (LaunchManager.isDebug) {
               Log.i("LaunchTrace", "no init, cache launch, type is ".concat(String.valueOf(var1)));
            }

            EfsJSONLog var24 = new EfsJSONLog("startperf");
            var24.put("w_type", Integer.valueOf(var1));
            var24.put("w_url", var2);
            var24.put("l_version", "0.0.3.umeng");
            if (var1 == 1) {
               var24.put("wl_avgv", Long.valueOf(var3));
               var24.put("wd_init", Long.valueOf(var5));
               var24.put("wd_inittm", Long.valueOf(var7));
               var24.put("wl_init", Long.valueOf(var9));
               var24.put("wd_build", Long.valueOf(var7));
               var24.put("wd_buildtm", Long.valueOf(var11));
               var24.put("wl_build", Long.valueOf(var13));
               var24.put("wd_page", Long.valueOf(var11));
               var24.put("wd_pagetm", Long.valueOf(var15));
               var24.put("wl_page", Long.valueOf(var17));
               if (var23 != null && !var23.isEmpty()) {
                  JSONObject var138 = new JSONObject();

                  for (Entry var25 : var23.entrySet()) {
                     String var152 = (String)var25.getKey();
                     Long[] var26 = (Long[])var25.getValue();
                     if (var152 != null && var26 != null) {
                        try {
                           var158 = new JSONArray();
                        } finally {
                           continue;
                        }

                        try {
                           var158.put(var26[0]);
                        } finally {
                           continue;
                        }

                        try {
                           var158.put(var26[1]);
                           var138.put(var152, var158);
                        } finally {
                           continue;
                        }
                     }
                  }

                  var24.put("userExtra", var138);
               }
            } else if (var1 == 2) {
               var24.put("wl_avgv", Long.valueOf(var19));
            } else if (var1 == 3) {
               var24.put("wl_avgv", Long.valueOf(var21));
            }

            List var139 = l;
            if (var139 != null && var139.size() < 3) {
               l.add(var24);
               if (LaunchManager.isDebug) {
                  var140 = new StringBuilder("cache launch report --->>> ");
                  var2 = var24.generateString();
                  break label1643;
               }
            } else if (LaunchManager.isDebug) {
               Log.i("LaunchTrace", "cache launch size over!");
            }

            return;
         }
      }

      var140.append(var2);
      Log.i("LaunchTrace", var140.toString());
   }

   public static void a(Context var0, String var1) {
      if (LaunchManager.isDebug) {
         Log.i("LaunchTrace", "begin sendLaunchCache");
      }

      String var2;
      label58: {
         if (var1 != null) {
            var2 = var1;
            if (!TextUtils.isEmpty(var1)) {
               break label58;
            }
         }

         var2 = com.efs.sdk.launch.c.a(var0);
      }

      if (var2 != null && !TextUtils.isEmpty(var2)) {
         HashMap var7 = new HashMap(1);
         var7.put("um_umid_header", var2);
         if (LaunchManager.getReporter() != null) {
            LaunchManager.getReporter().addPublicParams(var7);
         }

         var1 = com.efs.sdk.launch.c.b(var0);
         if (var1 != null && !TextUtils.isEmpty(var1)) {
            try {
               JSONObject var3 = new JSONObject(var1);
               var3.put("um_umid_header", var2);
               if (a(var3)) {
                  com.efs.sdk.launch.c.c(var0);
               }
            } catch (JSONException var4) {
               var4.printStackTrace();
            }
         }

         List var5 = l;
         if (var5 != null && var5.size() > 0) {
            for (EfsJSONLog var9 : l) {
               if (var9 != null) {
                  if (LaunchManager.isDebug) {
                     StringBuilder var10 = new StringBuilder("send cache launch report --->>> ");
                     var10.append(var9.generateString());
                     Log.i("LaunchTrace", var10.toString());
                  }

                  EfsReporter var11 = LaunchManager.getReporter();
                  if (var11 != null) {
                     var11.send(var9);
                  }
               }
            }

            l.clear();
            l = null;
         }
      }
   }

   public static void a(String var0, long var1) {
      Map var3 = m;
      if (var3 != null && !var3.containsKey(var0) && m.size() < 10) {
         Long[] var4 = new Long[]{var1, null};
         m.put(var0, var4);
      } else {
         if (LaunchManager.isDebug) {
            Log.e("LaunchTrace", "--->>> method name already exists or over quantity !");
         }
      }
   }

   public static void a(String var0, boolean var1) {
      if (!TextUtils.equals(var0, "app_<init>")) {
         if (TextUtils.equals(var0, "app_attachBaseContext")) {
            if (var1) {
               a = System.currentTimeMillis();
               f = true;
               return;
            }

            long var2 = System.currentTimeMillis();
            b = var2;
            i = var2 - a;
            if (LaunchManager.isDebug) {
               StringBuilder var4 = new StringBuilder("initTime is ");
               var4.append(i);
               Log.i("LaunchTrace", var4.toString());
               return;
            }
         } else if (TextUtils.equals(var0, "app_onCreate") && !var1) {
            long var6 = System.currentTimeMillis();
            c = var6;
            j = var6 - b;
            if (LaunchManager.isDebug) {
               StringBuilder var5 = new StringBuilder("buildTime is ");
               var5.append(j);
               Log.i("LaunchTrace", var5.toString());
            }
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static boolean a(JSONObject var0) {
      Throwable var10000;
      label95: {
         EfsJSONLog var1;
         try {
            var1 = new EfsJSONLog("startperf");
            var1.put("w_type", var0.opt("w_type"));
            var1.put("w_url", var0.opt("w_url"));
            var1.put("l_version", var0.opt("l_version"));
            var1.put("wl_avgv", var0.opt("wl_avgv"));
            var1.put("wd_init", var0.opt("wd_init"));
            var1.put("wd_inittm", var0.opt("wd_inittm"));
            var1.put("wl_init", var0.opt("wl_init"));
            var1.put("wd_build", var0.opt("wd_build"));
            var1.put("wd_buildtm", var0.opt("wd_buildtm"));
            var1.put("wl_build", var0.opt("wl_build"));
            var1.put("wd_page", var0.opt("wd_page"));
            var1.put("wd_pagetm", var0.opt("wd_pagetm"));
            var1.put("wl_page", var0.opt("wl_page"));
            var1.put("userExtra", var0.opt("userExtra"));
            if (LaunchManager.isDebug) {
               StringBuilder var14 = new StringBuilder("send cache cold launch report --->>> ");
               var14.append(var1.generateString());
               Log.i("LaunchTrace", var14.toString());
            }
         } catch (Throwable var13) {
            var10000 = var13;
            boolean var10001 = false;
            break label95;
         }

         try {
            var15 = LaunchManager.getReporter();
         } catch (Throwable var12) {
            var10000 = var12;
            boolean var17 = false;
            break label95;
         }

         if (var15 == null) {
            return false;
         }

         label83:
         try {
            var15.send(var1);
            return true;
         } catch (Throwable var11) {
            var10000 = var11;
            boolean var18 = false;
            break label83;
         }
      }

      Throwable var16 = var10000;
      var16.printStackTrace();
      return false;
   }

   public static void b(String var0, long var1) {
      Map var3 = m;
      if (var3 != null && var3.containsKey(var0)) {
         Long[] var4 = m.get(var0);
         var4[1] = var1;
         m.put(var0, var4);
      } else {
         if (LaunchManager.isDebug) {
            Log.e("LaunchTrace", "--->>> method name non-existent or over quantity !");
         }
      }
   }
}
