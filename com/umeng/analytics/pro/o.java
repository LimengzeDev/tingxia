package com.umeng.analytics.pro;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.umeng.analytics.AnalyticsConfig;
import com.umeng.analytics.CoreProtocol;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.debug.UMLog;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.framework.UMLogDataProtocol;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.common.HelperUtils;
import com.umeng.commonsdk.statistics.common.MLog;
import com.umeng.commonsdk.statistics.common.ReportPolicy;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import com.umeng.commonsdk.statistics.internal.StatTracer;
import com.umeng.commonsdk.statistics.noise.ABTest;
import com.umeng.commonsdk.statistics.noise.Defcon;
import com.umeng.commonsdk.utils.UMUtils;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

public class o {
   private static Context a;
   private static final String l = "first_activate_time";
   private static final String m = "ana_is_f";
   private static final String n = "thtstart";
   private static final String o = "dstk_last_time";
   private static final String p = "dstk_cnt";
   private static final String q = "gkvc";
   private static final String r = "ekvc";
   private static final String t = "-1";
   private static final String x = "com.umeng.umcrash.UMCrashUtils";
   private static Class<?> y;
   private static Method z;
   private o.c b = null;
   private SharedPreferences c = null;
   private String d = null;
   private String e = null;
   private int f = 10;
   private JSONArray g = new JSONArray();
   private final int h = 5000;
   private int i = 0;
   private int j = 0;
   private long k = 0L;
   private final long s = 28800000L;
   private boolean u = false;
   private boolean v = false;
   private Object w = new Object();

   static {
      h();
   }

   private o() {
      try {
         SharedPreferences var1 = PreferenceWrapper.getDefault(a);
         this.k = var1.getLong("thtstart", 0L);
         this.i = var1.getInt("gkvc", 0);
         this.j = var1.getInt("ekvc", 0);
         o.c var4 = new o.c();
         this.b = var4;
      } finally {
         return;
      }
   }

   public static o a(Context var0) {
      if (a == null && var0 != null) {
         a = var0.getApplicationContext();
      }

      return o.b.a;
   }

   private JSONObject a(JSONObject var1, long var2) {
      JSONObject var4 = var1;

      try {
         if (com.umeng.analytics.pro.q.a(var1) > var2) {
            var4 = var1.getJSONObject("header");
            var4.put("eof", com.umeng.analytics.pro.q.a(var1));
            var1.put("header", var4);
            var4 = com.umeng.analytics.pro.q.a(a, var2, var1);
         }
      } finally {
         ;
      }

      return var4;
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void a(String var1, String var2) {
      Class var4 = y;
      if (var4 != null) {
         Method var3 = z;
         if (var3 != null) {
            boolean var6 = false /* VF: Semaphore variable */;

            try {
               var6 = true;
               var3.invoke(var4, var1, var2);
               var6 = false;
            } finally {
               if (var6) {
                  UMRTLog.e("MobclickRT", "--->>> reflect call setPuidAndProvider method of crash lib failed.");
                  return;
               }
            }
         }
      }
   }

   private boolean a(long var1, int var3) {
      if (var1 != 0L) {
         if (System.currentTimeMillis() - var1 > 28800000L) {
            this.o();
            return true;
         } else {
            return var3 < 5000;
         }
      } else {
         return true;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private boolean a(JSONArray var1) {
      int var5 = var1.length();
      List var7 = Arrays.asList("$$_onUMengEnterForeground", "$$_onUMengEnterBackground", "$$_onUMengEnterForegroundInitError");
      int var4 = 0;
      int var3 = 0;

      while (var4 < var5) {
         int var2;
         label90: {
            boolean var6;
            label89: {
               label98: {
                  JSONObject var8;
                  try {
                     var8 = var1.optJSONObject(var4);
                  } catch (Throwable var14) {
                     boolean var10001 = false;
                     break label98;
                  }

                  var2 = var3;
                  if (var8 == null) {
                     break label90;
                  }

                  label84:
                  try {
                     var6 = var7.contains(var8.optString("id"));
                     break label89;
                  } catch (Throwable var13) {
                     boolean var15 = false;
                     break label84;
                  }
               }

               var2 = var3;
               break label90;
            }

            var2 = var3;
            if (var6) {
               var2 = var3 + 1;
            }
         }

         var4++;
         var3 = var2;
      }

      return var3 >= var5;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private boolean a(JSONObject var1) {
      JSONArray var41 = var1.optJSONArray("ekv");
      int var6 = var41.length();
      if (var41 != null) {
         int var5 = 0;
         int var2 = 0;

         while (var5 < var6) {
            int var3 = var2;

            int var4;
            label279: {
               label289: {
                  JSONObject var9;
                  try {
                     var9 = var41.optJSONObject(var5);
                  } catch (Throwable var40) {
                     boolean var10001 = false;
                     break label289;
                  }

                  var3 = var2;

                  Iterator var10;
                  try {
                     var10 = var9.keys();
                  } catch (Throwable var39) {
                     boolean var42 = false;
                     break label289;
                  }

                  while (true) {
                     var4 = var2;
                     var3 = var2;

                     try {
                        if (!var10.hasNext()) {
                           break label279;
                        }
                     } catch (Throwable var38) {
                        boolean var43 = false;
                        break;
                     }

                     var3 = var2;

                     JSONArray var8;
                     try {
                        var8 = var9.optJSONArray((String)var10.next());
                     } catch (Throwable var37) {
                        boolean var44 = false;
                        break;
                     }

                     if (var8 != null) {
                        var3 = var2;

                        boolean var7;
                        try {
                           var7 = this.a(var8);
                        } catch (Throwable var36) {
                           boolean var45 = false;
                           break;
                        }

                        if (var7) {
                           var2++;
                        }
                     }
                  }
               }

               var4 = var3;
            }

            var5++;
            var2 = var4;
         }

         if (var2 >= var6) {
            return true;
         }
      }

      return false;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private JSONObject b(JSONObject var1, long var2) {
      JSONObject var5 = var1;

      try {
         if (com.umeng.analytics.pro.q.a(var1) <= var2) {
            return var5;
         }
      } catch (Throwable var25) {
         boolean var10001 = false;
         return var1;
      }

      var1 = null;
      var5 = null;

      try {
         com.umeng.analytics.pro.i.a(a).a(true, false);
      } catch (Throwable var24) {
         boolean var27 = false;
         return var1;
      }

      try {
         com.umeng.analytics.pro.i.a(a).b();
      } catch (Throwable var23) {
         boolean var28 = false;
         return var1;
      }

      try {
         UMRTLog.i("MobclickRT", "--->>> Instant session packet overload !!! ");
         return var5;
      } catch (Throwable var22) {
         boolean var29 = false;
         return var1;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void b(JSONObject var1) {
      if (!com.umeng.analytics.pro.i.a(UMGlobalContext.getAppContext(a)).c()) {
         JSONObject var4 = com.umeng.analytics.pro.i.a(UMGlobalContext.getAppContext(a)).f();
         if (var4 != null) {
            String var3 = var4.optString("__av");
            String var48 = var4.optString("__vc");

            boolean var2;
            try {
               var2 = TextUtils.isEmpty(var3);
            } catch (Throwable var46) {
               boolean var10001 = false;
               return;
            }

            if (var2) {
               try {
                  var1.put("app_version", UMUtils.getAppVersionName(a));
               } catch (Throwable var45) {
                  boolean var49 = false;
                  return;
               }
            } else {
               try {
                  var1.put("app_version", var3);
               } catch (Throwable var44) {
                  boolean var50 = false;
                  return;
               }
            }

            try {
               var2 = TextUtils.isEmpty(var48);
            } catch (Throwable var43) {
               boolean var51 = false;
               return;
            }

            if (var2) {
               try {
                  var1.put("version_code", UMUtils.getAppVersionCode(a));
               } catch (Throwable var41) {
                  boolean var52 = false;
                  return;
               }
            } else {
               try {
                  var1.put("version_code", var48);
               } catch (Throwable var42) {
                  boolean var53 = false;
                  return;
               }
            }
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void c(JSONObject var1) {
      if (!com.umeng.analytics.pro.i.a(a).e()) {
         JSONObject var3 = com.umeng.analytics.pro.i.a(a).g();
         if (var3 != null) {
            String var2 = var3.optString("__av");
            String var34 = var3.optString("__vc");

            label216: {
               try {
                  if (TextUtils.isEmpty(var2)) {
                     var1.put("app_version", UMUtils.getAppVersionName(a));
                     break label216;
                  }
               } catch (Throwable var33) {
                  boolean var35 = false;
                  return;
               }

               try {
                  var1.put("app_version", var2);
               } catch (Throwable var31) {
                  boolean var36 = false;
                  return;
               }
            }

            try {
               if (TextUtils.isEmpty(var34)) {
                  var1.put("version_code", UMUtils.getAppVersionCode(a));
                  return;
               }
            } catch (Throwable var32) {
               boolean var37 = false;
               return;
            }

            try {
               var1.put("version_code", var34);
            } catch (Throwable var29) {
               boolean var38 = false;
               return;
            }
         }
      } else {
         try {
            var1.put("app_version", UMUtils.getAppVersionName(a));
            var1.put("version_code", UMUtils.getAppVersionCode(a));
         } catch (Throwable var30) {
            boolean var10001 = false;
            return;
         }
      }
   }

   private boolean c(boolean var1) {
      if (this.s()) {
         return true;
      } else if (AnalyticsConfig.isRealTimeDebugMode()) {
         return true;
      } else {
         if (this.b == null) {
            this.b = new o.c();
         }

         this.b.a();
         ReportPolicy.ReportStrategy var3 = this.b.c();
         var1 = var3.shouldSendMessage(var1);
         if (var1) {
            if ((var3 instanceof ReportPolicy.ReportByInterval || var3 instanceof ReportPolicy.DebugPolicy || var3 instanceof ReportPolicy.ReportQuasiRealtime)
               && this.p()) {
               this.d();
            }

            if (var3 instanceof ReportPolicy.DefconPolicy && this.p()) {
               this.d();
            }

            if (UMConfigure.isDebugLog()) {
               StringBuilder var2 = new StringBuilder();
               var2.append("数据发送策略 : ");
               var2.append(var3.getClass().getSimpleName());
               MLog.d(var2.toString());
            }
         }

         return var1;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void d(JSONObject var1) {
      if (var1 != null) {
         Throwable var10000;
         label8671: {
            try {
               if (var1.length() <= 0) {
                  return;
               }
            } catch (Throwable var1413) {
               var10000 = var1413;
               boolean var10001 = false;
               break label8671;
            }

            JSONObject var1422;
            label8661: {
               JSONObject var4;
               label8687: {
                  JSONObject var5;
                  label8659: {
                     label8688: {
                        try {
                           var4 = new JSONObject();
                           if (!var1.has("analytics")) {
                              break label8687;
                           }

                           var5 = var1.getJSONObject("analytics");
                           if (!var5.has("ekv")) {
                              break label8688;
                           }

                           var4.put("ekv", var5.getJSONArray("ekv"));
                        } catch (Throwable var1412) {
                           var10000 = var1412;
                           boolean var1433 = false;
                           break label8671;
                        }

                        var1422 = var4;

                        label8646: {
                           try {
                              if (var4.length() <= 0) {
                                 break label8659;
                              }

                              if (AnalyticsConfig.isRealTimeDebugMode()) {
                                 StringBuilder var1418 = new StringBuilder();
                                 var1418.append("[埋点验证模式]事件:");
                                 var1418.append(var4.toString());
                                 MLog.d(var1418.toString());
                                 break label8646;
                              }
                           } catch (Throwable var1411) {
                              var10000 = var1411;
                              boolean var1434 = false;
                              break label8671;
                           }

                           try {
                              StringBuilder var1417 = new StringBuilder();
                              var1417.append("事件:");
                              var1417.append(var4.toString());
                              MLog.d(var1417.toString());
                           } catch (Throwable var1399) {
                              var10000 = var1399;
                              boolean var1435 = false;
                              break label8671;
                           }
                        }

                        try {
                           var1422 = new JSONObject();
                           break label8659;
                        } catch (Throwable var1398) {
                           var10000 = var1398;
                           boolean var1436 = false;
                           break label8671;
                        }
                     }

                     var1422 = var4;
                  }

                  var4 = var1422;

                  label8689: {
                     try {
                        if (!var5.has("gkv")) {
                           break label8689;
                        }

                        var1422.put("gkv", var5.getJSONArray("gkv"));
                     } catch (Throwable var1409) {
                        var10000 = var1409;
                        boolean var1437 = false;
                        break label8671;
                     }

                     var4 = var1422;

                     label8630: {
                        try {
                           if (var1422.length() <= 0) {
                              break label8689;
                           }

                           if (AnalyticsConfig.isRealTimeDebugMode()) {
                              StringBuilder var1427 = new StringBuilder();
                              var1427.append("[埋点验证模式]游戏事件:");
                              var1427.append(var1422.toString());
                              MLog.d(var1427.toString());
                              break label8630;
                           }
                        } catch (Throwable var1410) {
                           var10000 = var1410;
                           boolean var1438 = false;
                           break label8671;
                        }

                        try {
                           StringBuilder var1426 = new StringBuilder();
                           var1426.append("游戏事件:");
                           var1426.append(var1422.toString());
                           MLog.d(var1426.toString());
                        } catch (Throwable var1397) {
                           var10000 = var1397;
                           boolean var1439 = false;
                           break label8671;
                        }
                     }

                     try {
                        var4 = new JSONObject();
                     } catch (Throwable var1396) {
                        var10000 = var1396;
                        boolean var1440 = false;
                        break label8671;
                     }
                  }

                  var1422 = var4;

                  label8690: {
                     try {
                        if (!var5.has("error")) {
                           break label8690;
                        }

                        var4.put("error", var5.getJSONArray("error"));
                     } catch (Throwable var1407) {
                        var10000 = var1407;
                        boolean var1441 = false;
                        break label8671;
                     }

                     var1422 = var4;

                     label8611: {
                        try {
                           if (var4.length() <= 0) {
                              break label8690;
                           }

                           if (AnalyticsConfig.isRealTimeDebugMode()) {
                              StringBuilder var1421 = new StringBuilder();
                              var1421.append("[埋点验证模式]错误:");
                              var1421.append(var4.toString());
                              MLog.d(var1421.toString());
                              break label8611;
                           }
                        } catch (Throwable var1408) {
                           var10000 = var1408;
                           boolean var1442 = false;
                           break label8671;
                        }

                        try {
                           StringBuilder var1420 = new StringBuilder();
                           var1420.append("错误:");
                           var1420.append(var4.toString());
                           MLog.d(var1420.toString());
                        } catch (Throwable var1395) {
                           var10000 = var1395;
                           boolean var1443 = false;
                           break label8671;
                        }
                     }

                     try {
                        var1422 = new JSONObject();
                     } catch (Throwable var1394) {
                        var10000 = var1394;
                        boolean var1444 = false;
                        break label8671;
                     }
                  }

                  var4 = var1422;

                  label8691: {
                     JSONArray var7;
                     try {
                        if (!var5.has("sessions")) {
                           break label8691;
                        }

                        var1429 = var5.getJSONArray("sessions");
                        var7 = new JSONArray();
                     } catch (Throwable var1404) {
                        var10000 = var1404;
                        boolean var1445 = false;
                        break label8671;
                     }

                     int var2 = 0;

                     while (true) {
                        JSONObject var6;
                        try {
                           if (var2 >= var1429.length()) {
                              break;
                           }

                           var6 = var1429.getJSONObject(var2);
                        } catch (Throwable var1406) {
                           var10000 = var1406;
                           boolean var1446 = false;
                           break label8671;
                        }

                        label8569:
                        if (var6 != null) {
                           try {
                              if (var6.length() <= 0) {
                                 break label8569;
                              }

                              if (var6.has("autopages")) {
                                 var6.remove("autopages");
                              }
                           } catch (Throwable var1403) {
                              var10000 = var1403;
                              boolean var1447 = false;
                              break label8671;
                           }

                           try {
                              var7.put(var6);
                           } catch (Throwable var1393) {
                              var10000 = var1393;
                              boolean var1448 = false;
                              break label8671;
                           }
                        }

                        var2++;
                     }

                     try {
                        var1422.put("sessions", var7);
                     } catch (Throwable var1392) {
                        var10000 = var1392;
                        boolean var1449 = false;
                        break label8671;
                     }

                     var4 = var1422;

                     label8584: {
                        try {
                           if (var1422.length() <= 0) {
                              break label8691;
                           }

                           if (AnalyticsConfig.isRealTimeDebugMode()) {
                              StringBuilder var1431 = new StringBuilder();
                              var1431.append("[埋点验证模式]会话:");
                              var1431.append(var1422.toString());
                              MLog.d(var1431.toString());
                              break label8584;
                           }
                        } catch (Throwable var1405) {
                           var10000 = var1405;
                           boolean var1450 = false;
                           break label8671;
                        }

                        try {
                           StringBuilder var1430 = new StringBuilder();
                           var1430.append("会话:");
                           var1430.append(var1422.toString());
                           MLog.d(var1430.toString());
                        } catch (Throwable var1391) {
                           var10000 = var1391;
                           boolean var1451 = false;
                           break label8671;
                        }
                     }

                     try {
                        var4 = new JSONObject();
                     } catch (Throwable var1390) {
                        var10000 = var1390;
                        boolean var1452 = false;
                        break label8671;
                     }
                  }

                  try {
                     if (var5.has("activate_msg")) {
                        var4.put("activate_msg", var5.getJSONObject("activate_msg"));
                     }
                  } catch (Throwable var1402) {
                     var10000 = var1402;
                     boolean var1453 = false;
                     break label8671;
                  }

                  var1422 = var4;

                  try {
                     if (!var5.has("active_user")) {
                        break label8661;
                     }

                     var4.put("active_user", var5.getJSONObject("active_user"));
                  } catch (Throwable var1401) {
                     var10000 = var1401;
                     boolean var1454 = false;
                     break label8671;
                  }

                  var1422 = var4;

                  label8545: {
                     try {
                        if (var4.length() <= 0) {
                           break label8661;
                        }

                        if (AnalyticsConfig.isRealTimeDebugMode()) {
                           StringBuilder var1424 = new StringBuilder();
                           var1424.append("[埋点验证模式]账号:");
                           var1424.append(var4.toString());
                           MLog.d(var1424.toString());
                           break label8545;
                        }
                     } catch (Throwable var1400) {
                        var10000 = var1400;
                        boolean var1455 = false;
                        break label8671;
                     }

                     try {
                        StringBuilder var1423 = new StringBuilder();
                        var1423.append("账号:");
                        var1423.append(var4.toString());
                        MLog.d(var1423.toString());
                     } catch (Throwable var1389) {
                        var10000 = var1389;
                        boolean var1456 = false;
                        break label8671;
                     }
                  }

                  try {
                     var1422 = new JSONObject();
                     break label8661;
                  } catch (Throwable var1388) {
                     var10000 = var1388;
                     boolean var1457 = false;
                     break label8671;
                  }
               }

               var1422 = var4;
            }

            try {
               if (var1.has("dplus")) {
                  var1422.put("dplus", var1.getJSONObject("dplus"));
               }
            } catch (Throwable var1387) {
               var10000 = var1387;
               boolean var1458 = false;
               break label8671;
            }

            JSONObject var1432 = var1422;

            label8685: {
               try {
                  if (!var1.has("header")) {
                     break label8685;
                  }
               } catch (Throwable var1386) {
                  var10000 = var1386;
                  boolean var1459 = false;
                  break label8671;
               }

               var1432 = var1422;

               try {
                  if (!var1.has("header")) {
                     break label8685;
                  }

                  var1 = var1.getJSONObject("header");
               } catch (Throwable var1385) {
                  var10000 = var1385;
                  boolean var1460 = false;
                  break label8671;
               }

               var1432 = var1422;
               label8505:
               if (var1 != null) {
                  var1432 = var1422;

                  try {
                     if (var1.length() <= 0) {
                        break label8505;
                     }

                     if (var1.has("sdk_version")) {
                        var1422.put("sdk_version", var1.getString("sdk_version"));
                     }
                  } catch (Throwable var1384) {
                     var10000 = var1384;
                     boolean var1461 = false;
                     break label8671;
                  }

                  try {
                     if (var1.has("device_id")) {
                        var1422.put("device_id", var1.getString("device_id"));
                     }
                  } catch (Throwable var1383) {
                     var10000 = var1383;
                     boolean var1462 = false;
                     break label8671;
                  }

                  try {
                     if (var1.has("device_model")) {
                        var1422.put("device_model", var1.getString("device_model"));
                     }
                  } catch (Throwable var1380) {
                     var10000 = var1380;
                     boolean var1463 = false;
                     break label8671;
                  }

                  try {
                     if (var1.has("version_code")) {
                        var1422.put("version", var1.getInt("version_code"));
                     }
                  } catch (Throwable var1382) {
                     var10000 = var1382;
                     boolean var1464 = false;
                     break label8671;
                  }

                  try {
                     if (var1.has("appkey")) {
                        var1422.put("appkey", var1.getString("appkey"));
                     }
                  } catch (Throwable var1379) {
                     var10000 = var1379;
                     boolean var1465 = false;
                     break label8671;
                  }

                  try {
                     if (var1.has("channel")) {
                        var1422.put("channel", var1.getString("channel"));
                     }
                  } catch (Throwable var1381) {
                     var10000 = var1381;
                     boolean var1466 = false;
                     break label8671;
                  }

                  var1432 = var1422;

                  try {
                     if (var1422.length() > 0) {
                        StringBuilder var1415 = new StringBuilder();
                        var1415.append("基础信息:");
                        var1415.append(var1422.toString());
                        MLog.d(var1415.toString());
                        var1432 = new JSONObject();
                     }
                  } catch (Throwable var1378) {
                     var10000 = var1378;
                     boolean var1467 = false;
                     break label8671;
                  }
               }
            }

            label8476:
            try {
               var1432.length();
               return;
            } catch (Throwable var1377) {
               var10000 = var1377;
               boolean var1468 = false;
               break label8476;
            }
         }

         Throwable var1416 = var10000;
         MLog.e(var1416);
      }
   }

   private boolean d(boolean var1) {
      if (this.b == null) {
         this.b = new o.c();
      }

      ReportPolicy.ReportStrategy var2 = this.b.c();
      if (var2 instanceof ReportPolicy.DefconPolicy) {
         return var1 ? ((ReportPolicy.DefconPolicy)var2).shouldSendMessageByInstant() : var2.shouldSendMessage(false);
      } else {
         return true;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void e(Object var1) {
      Throwable var10000;
      label655: {
         label656: {
            label657: {
               try {
                  var1 = var1;
                  if (2050 == var1.getInt("__t")) {
                     if (this.a(this.k, this.i)) {
                        break label657;
                     }

                     return;
                  }
               } catch (Throwable var92) {
                  var10000 = var92;
                  boolean var10001 = false;
                  break label655;
               }

               try {
                  if (2049 != var1.getInt("__t")) {
                     break label656;
                  }

                  if (!this.a(this.k, this.j)) {
                     return;
                  }
               } catch (Throwable var91) {
                  var10000 = var91;
                  boolean var97 = false;
                  break label655;
               }

               try {
                  this.j++;
                  break label656;
               } catch (Throwable var89) {
                  var10000 = var89;
                  boolean var98 = false;
                  break label655;
               }
            }

            try {
               this.i++;
            } catch (Throwable var90) {
               var10000 = var90;
               boolean var99 = false;
               break label655;
            }
         }

         label660: {
            try {
               if (AnalyticsConfig.isRealTimeDebugMode()) {
                  if (this.g == null) {
                     JSONArray var96 = new JSONArray();
                     this.g = var96;
                  }
                  break label660;
               }
            } catch (Throwable var88) {
               var10000 = var88;
               boolean var100 = false;
               break label655;
            }

            try {
               if (this.g.length() >= this.f) {
                  UMRTLog.i("MobclickRT", "--->>>*** 超过10个事件，事件落库。");
                  com.umeng.analytics.pro.i.a(a).a(this.g);
                  JSONArray var2 = new JSONArray();
                  this.g = var2;
               }
            } catch (Throwable var87) {
               var10000 = var87;
               boolean var101 = false;
               break label655;
            }

            try {
               if (this.k == 0L) {
                  this.k = System.currentTimeMillis();
               }
            } catch (Throwable var86) {
               var10000 = var86;
               boolean var102 = false;
               break label655;
            }

            try {
               this.g.put(var1);
               return;
            } catch (Throwable var85) {
               var10000 = var85;
               boolean var103 = false;
               break label655;
            }
         }

         label612:
         try {
            this.g.put(var1);
            com.umeng.analytics.pro.i.a(a).a(this.g);
            JSONArray var95 = new JSONArray();
            this.g = var95;
            return;
         } catch (Throwable var84) {
            var10000 = var84;
            boolean var104 = false;
            break label612;
         }
      }

      Throwable var94 = var10000;
      MLog.e(var94);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void e(JSONObject var1) {
      if (var1 != null) {
         Throwable var10000;
         label2464: {
            try {
               if (var1.length() <= 0) {
                  return;
               }
            } catch (Throwable var427) {
               var10000 = var427;
               boolean var10001 = false;
               break label2464;
            }

            JSONObject var5;
            try {
               var5 = new JSONObject();
            } catch (Throwable var426) {
               var10000 = var426;
               boolean var436 = false;
               break label2464;
            }

            JSONObject var3 = var5;

            label2465: {
               JSONObject var6;
               try {
                  if (!var1.has("analytics")) {
                     break label2465;
                  }

                  var6 = var1.getJSONObject("analytics");
               } catch (Throwable var425) {
                  var10000 = var425;
                  boolean var437 = false;
                  break label2464;
               }

               JSONObject var4 = var5;

               label2466: {
                  JSONArray var7;
                  try {
                     if (!var6.has("sessions")) {
                        break label2466;
                     }

                     var434 = var6.getJSONArray("sessions");
                     var7 = new JSONArray();
                  } catch (Throwable var423) {
                     var10000 = var423;
                     boolean var438 = false;
                     break label2464;
                  }

                  int var2 = 0;

                  while (true) {
                     try {
                        if (var2 >= var434.length()) {
                           break;
                        }

                        var3 = var434.getJSONObject(var2);
                     } catch (Throwable var424) {
                        var10000 = var424;
                        boolean var439 = false;
                        break label2464;
                     }

                     if (var3 != null) {
                        try {
                           if (var3.length() > 0) {
                              var7.put(var3);
                           }
                        } catch (Throwable var421) {
                           var10000 = var421;
                           boolean var440 = false;
                           break label2464;
                        }
                     }

                     var2++;
                  }

                  try {
                     var5.put("sessions", var7);
                  } catch (Throwable var420) {
                     var10000 = var420;
                     boolean var441 = false;
                     break label2464;
                  }

                  var4 = var5;

                  try {
                     if (var5.length() > 0) {
                        StringBuilder var432 = new StringBuilder();
                        var432.append("本次启动会话:");
                        var432.append(var5.toString());
                        MLog.d(var432.toString());
                        var4 = new JSONObject();
                     }
                  } catch (Throwable var419) {
                     var10000 = var419;
                     boolean var442 = false;
                     break label2464;
                  }
               }

               var3 = var4;

               try {
                  if (!var6.has("active_user")) {
                     break label2465;
                  }

                  var4.put("active_user", var6.getJSONObject("active_user"));
               } catch (Throwable var422) {
                  var10000 = var422;
                  boolean var443 = false;
                  break label2464;
               }

               var3 = var4;

               try {
                  if (var4.length() > 0) {
                     StringBuilder var433 = new StringBuilder();
                     var433.append("本次启动账号:");
                     var433.append(var4.toString());
                     MLog.d(var433.toString());
                     var3 = new JSONObject();
                  }
               } catch (Throwable var418) {
                  var10000 = var418;
                  boolean var444 = false;
                  break label2464;
               }
            }

            JSONObject var435 = var3;

            label2468: {
               try {
                  if (!var1.has("header")) {
                     break label2468;
                  }
               } catch (Throwable var417) {
                  var10000 = var417;
                  boolean var445 = false;
                  break label2464;
               }

               var435 = var3;

               try {
                  if (!var1.has("header")) {
                     break label2468;
                  }

                  var1 = var1.getJSONObject("header");
               } catch (Throwable var416) {
                  var10000 = var416;
                  boolean var446 = false;
                  break label2464;
               }

               var435 = var3;
               label2403:
               if (var1 != null) {
                  var435 = var3;

                  try {
                     if (var1.length() <= 0) {
                        break label2403;
                     }

                     if (var1.has("sdk_version")) {
                        var3.put("sdk_version", var1.getString("sdk_version"));
                     }
                  } catch (Throwable var415) {
                     var10000 = var415;
                     boolean var447 = false;
                     break label2464;
                  }

                  try {
                     if (var1.has("device_id")) {
                        var3.put("device_id", var1.getString("device_id"));
                     }
                  } catch (Throwable var414) {
                     var10000 = var414;
                     boolean var448 = false;
                     break label2464;
                  }

                  try {
                     if (var1.has("device_model")) {
                        var3.put("device_model", var1.getString("device_model"));
                     }
                  } catch (Throwable var411) {
                     var10000 = var411;
                     boolean var449 = false;
                     break label2464;
                  }

                  try {
                     if (var1.has("version_code")) {
                        var3.put("version", var1.getInt("version_code"));
                     }
                  } catch (Throwable var413) {
                     var10000 = var413;
                     boolean var450 = false;
                     break label2464;
                  }

                  try {
                     if (var1.has("appkey")) {
                        var3.put("appkey", var1.getString("appkey"));
                     }
                  } catch (Throwable var410) {
                     var10000 = var410;
                     boolean var451 = false;
                     break label2464;
                  }

                  try {
                     if (var1.has("channel")) {
                        var3.put("channel", var1.getString("channel"));
                     }
                  } catch (Throwable var412) {
                     var10000 = var412;
                     boolean var452 = false;
                     break label2464;
                  }

                  var435 = var3;

                  try {
                     if (var3.length() > 0) {
                        StringBuilder var429 = new StringBuilder();
                        var429.append("本次启动基础信息:");
                        var429.append(var3.toString());
                        MLog.d(var429.toString());
                        var435 = new JSONObject();
                     }
                  } catch (Throwable var409) {
                     var10000 = var409;
                     boolean var453 = false;
                     break label2464;
                  }
               }
            }

            label2374:
            try {
               var435.length();
               return;
            } catch (Throwable var408) {
               var10000 = var408;
               boolean var454 = false;
               break label2374;
            }
         }

         Throwable var430 = var10000;
         MLog.e(var430);
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void f(Object var1) {
      Throwable var10000;
      label242: {
         try {
            var1 = (JSONObject)var1;
         } catch (Throwable var35) {
            var10000 = var35;
            boolean var10001 = false;
            break label242;
         }

         if (var1 == null) {
            return;
         }

         try {
            if (var1.length() <= 0) {
               return;
            }
         } catch (Throwable var34) {
            var10000 = var34;
            boolean var40 = false;
            break label242;
         }

         long var3;
         try {
            var3 = var1.getLong("ts");
            this.b(a);
            this.d();
            var1 = com.umeng.analytics.c.a(a);
         } catch (Throwable var33) {
            var10000 = var33;
            boolean var41 = false;
            break label242;
         }

         if (var1 == null) {
            return;
         }

         boolean var2;
         try {
            if (TextUtils.isEmpty(var1[0]) || TextUtils.isEmpty(var1[1])) {
               return;
            }

            com.umeng.analytics.pro.u.a().a(a, var3);
            String var5 = com.umeng.analytics.pro.y.a().c(a);
            StringBuilder var38 = new StringBuilder();
            var38.append("--->>> onProfileSignIn: force generate new session: session id = ");
            var38.append(var5);
            UMRTLog.i("MobclickRT", var38.toString());
            var2 = com.umeng.analytics.pro.u.a().b(a, var3, false);
            com.umeng.analytics.c.b(a);
            com.umeng.analytics.pro.u.a().a(a, var3, true);
         } catch (Throwable var32) {
            var10000 = var32;
            boolean var42 = false;
            break label242;
         }

         if (!var2) {
            return;
         }

         label223:
         try {
            com.umeng.analytics.pro.u.a().b(a, var3);
            return;
         } catch (Throwable var31) {
            var10000 = var31;
            boolean var43 = false;
            break label223;
         }
      }

      Throwable var39 = var10000;
      if (MLog.DEBUG) {
         MLog.e(" Excepthon  in  onProfileSignOff", var39);
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private void f(JSONObject var1) {
      boolean var2;
      try {
         var2 = var1.getJSONObject("header").has("eof");
      } catch (Exception var13) {
         boolean var10001 = false;
         return;
      }

      if (var2) {
         JSONObject var3 = var1;

         try {
            if (var1.has("content")) {
               var3 = var1.getJSONObject("content");
            }
         } catch (Exception var8) {
            boolean var21 = false;
            return;
         }

         try {
            var2 = var3.has("analytics");
         } catch (Exception var7) {
            boolean var22 = false;
            return;
         }

         label69:
         if (var2) {
            try {
               var1 = var3.getJSONObject("analytics");
               if (!var1.has("sessions")) {
                  break label69;
               }

               var1 = var1.getJSONArray("sessions").optJSONObject(0);
            } catch (Exception var6) {
               boolean var23 = false;
               return;
            }

            if (var1 != null) {
               try {
                  String var16 = var1.optString("id");
                  if (!TextUtils.isEmpty(var16)) {
                     UMRTLog.i("MobclickRT", "--->>> removeAllInstantData: really delete instant session data");
                     com.umeng.analytics.pro.i.a(a).b(var16);
                  }
               } catch (Exception var5) {
                  boolean var24 = false;
                  return;
               }
            }
         }

         try {
            com.umeng.analytics.pro.i.a(a).b();
            UMRTLog.i("MobclickRT", "--->>> removeAllInstantData: send INSTANT_SESSION_START_CONTINUE event because OVERSIZE.");
            Context var17 = a;
            UMWorkDispatch.sendEvent(var17, 4353, CoreProtocol.getInstance(var17), null);
         } catch (Exception var4) {
            boolean var25 = false;
         }
      } else {
         JSONObject var20 = var1;

         try {
            if (var1.has("content")) {
               var20 = var1.getJSONObject("content");
            }
         } catch (Exception var12) {
            boolean var26 = false;
            return;
         }

         label87: {
            try {
               if (!var20.has("analytics")) {
                  break label87;
               }

               var1 = var20.optJSONObject("analytics");
            } catch (Exception var11) {
               boolean var27 = false;
               return;
            }

            if (var1 != null) {
               try {
                  if (var1.length() > 0 && var1.has("sessions")) {
                     com.umeng.analytics.pro.i.a(a).a(true, false);
                  }
               } catch (Exception var10) {
                  boolean var28 = false;
                  return;
               }
            }
         }

         try {
            com.umeng.analytics.pro.i.a(a).b();
         } catch (Exception var9) {
            boolean var29 = false;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void g(Object var1) {
      JSONObject var6;
      try {
         this.b(a);
         this.d();
         var6 = (JSONObject)var1;
      } catch (Throwable var48) {
         boolean var10001 = false;
         return;
      }

      if (var6 != null) {
         try {
            if (var6.length() <= 0) {
               return;
            }
         } catch (Throwable var47) {
            boolean var53 = false;
            return;
         }

         long var2;
         String var5;
         try {
            var5 = var6.getString("provider");
            var1 = var6.getString("uid");
            var2 = var6.getLong("ts");
            var51 = com.umeng.analytics.c.a(a);
         } catch (Throwable var46) {
            boolean var54 = false;
            return;
         }

         if (var51 != null) {
            try {
               if (var5.equals(var51[0]) && var1.equals(var51[1])) {
                  return;
               }
            } catch (Throwable var45) {
               boolean var55 = false;
               return;
            }
         }

         boolean var4;
         try {
            com.umeng.analytics.pro.u.a().a(a, var2);
            String var52 = com.umeng.analytics.pro.y.a().c(a);
            var4 = com.umeng.analytics.pro.u.a().b(a, var2, false);
            com.umeng.analytics.c.a(a, var5, var1);
            StringBuilder var50 = new StringBuilder();
            var50.append("--->>> onProfileSignIn: force generate new session: session id = ");
            var50.append(var52);
            UMRTLog.i("MobclickRT", var50.toString());
            com.umeng.analytics.pro.u.a().a(a, var2, true);
         } catch (Throwable var44) {
            boolean var56 = false;
            return;
         }

         if (var4) {
            try {
               com.umeng.analytics.pro.u.a().b(a, var2);
            } catch (Throwable var43) {
               boolean var57 = false;
               return;
            }
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private void g(JSONObject var1) {
      boolean var2;
      try {
         var2 = var1.getJSONObject("header").has("eof");
      } catch (Exception var13) {
         boolean var10001 = false;
         return;
      }

      if (var2) {
         JSONObject var16 = var1;

         try {
            if (var1.has("content")) {
               var16 = var1.getJSONObject("content");
            }
         } catch (Exception var12) {
            boolean var24 = false;
            return;
         }

         try {
            if (!var16.has("analytics")) {
               return;
            }

            if (var16.getJSONObject("analytics").has("sessions")) {
               com.umeng.analytics.pro.i.a(a).i();
               com.umeng.analytics.pro.i.a(a).h();
               com.umeng.analytics.pro.i.a(a).b(true, false);
               com.umeng.analytics.pro.i.a(a).a();
               return;
            }
         } catch (Exception var14) {
            boolean var25 = false;
            return;
         }

         try {
            UMRTLog.i("MobclickRT", "--->>> Error, Should not go to this branch.");
         } catch (Exception var4) {
            boolean var26 = false;
         }
      } else {
         JSONObject var3 = var1;

         try {
            if (var1.has("content")) {
               var3 = var1.getJSONObject("content");
            }
         } catch (Exception var11) {
            boolean var17 = false;
            return;
         }

         label86: {
            try {
               if (!var3.has("analytics")) {
                  break label86;
               }

               var1 = var3.optJSONObject("analytics");
            } catch (Exception var10) {
               boolean var18 = false;
               return;
            }

            label81:
            if (var1 != null) {
               try {
                  if (var1.length() <= 0) {
                     break label81;
                  }

                  if (var1.has("sessions")) {
                     com.umeng.analytics.pro.i.a(a).b(true, false);
                  }
               } catch (Exception var9) {
                  boolean var19 = false;
                  return;
               }

               label74: {
                  try {
                     if (!var1.has("ekv") && !var1.has("gkv")) {
                        break label74;
                     }
                  } catch (Exception var8) {
                     boolean var20 = false;
                     return;
                  }

                  try {
                     com.umeng.analytics.pro.i.a(a).h();
                  } catch (Exception var7) {
                     boolean var21 = false;
                     return;
                  }
               }

               try {
                  if (var1.has("error")) {
                     com.umeng.analytics.pro.i.a(a).i();
                  }
               } catch (Exception var6) {
                  boolean var22 = false;
                  return;
               }
            }
         }

         try {
            com.umeng.analytics.pro.i.a(a).a();
         } catch (Exception var5) {
            boolean var23 = false;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void h() {
      Class var0;
      try {
         var0 = Class.forName("com.umeng.umcrash.UMCrashUtils");
      } catch (Throwable var12) {
         boolean var10001 = false;
         return;
      }

      if (var0 != null) {
         try {
            y = var0;
            var13 = var0.getDeclaredMethod("setPuidAndProvider", String.class, String.class);
         } catch (Throwable var11) {
            boolean var14 = false;
            return;
         }

         if (var13 != null) {
            try {
               z = var13;
            } catch (Throwable var10) {
               boolean var15 = false;
               return;
            }
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void h(Object var1) {
      JSONObject var2;
      try {
         var2 = (JSONObject)var1;
      } catch (Throwable var9) {
         boolean var10001 = false;
         return;
      }

      if (var2 != null) {
         try {
            if (var2.length() > 0 && var2.has("__ii")) {
               String var3 = var2.optString("__ii");
               var2.remove("__ii");
               if (!TextUtils.isEmpty(var3)) {
                  com.umeng.analytics.pro.i.a(a).a(var3, var1.toString(), 2);
               }
            }
         } catch (Throwable var8) {
            boolean var10 = false;
            return;
         }
      }
   }

   private void i() {
      JSONObject var2 = this.b(UMEnvelopeBuild.maxDataSpace(a));
      if (var2 != null && var2.length() >= 1) {
         JSONObject var1 = (JSONObject)var2.opt("header");
         var2 = (JSONObject)var2.opt("content");
         if (a != null && var1 != null && var2 != null) {
            UMRTLog.i("MobclickRT", "--->>> constructInstantMessage: request build envelope.");
            var1 = UMEnvelopeBuild.buildEnvelopeWithExtHeader(a, var1, var2);
            if (var1 != null) {
               label42:
               try {
                  if (var1.has("exception")) {
                     StringBuilder var7 = new StringBuilder();
                     var7.append("Build envelope error code: ");
                     var7.append(var1.getInt("exception"));
                     UMRTLog.i("MobclickRT", var7.toString());
                  }
               } finally {
                  break label42;
               }

               if (UMConfigure.isDebugLog()) {
                  this.e(var1);
               }

               this.b((Object)var1);
            }
         }
      }
   }

   private void j() {
      JSONObject var2 = this.a(UMEnvelopeBuild.maxDataSpace(a));
      if (var2 != null && var2.length() >= 1) {
         JSONObject var1 = (JSONObject)var2.opt("header");
         var2 = (JSONObject)var2.opt("content");
         Context var3 = a;
         if (var3 != null && var1 != null && var2 != null) {
            var1 = UMEnvelopeBuild.buildEnvelopeWithExtHeader(var3, var1, var2);
            if (var1 != null) {
               label42:
               try {
                  if (var1.has("exception")) {
                     StringBuilder var8 = new StringBuilder();
                     var8.append("Build envelope error code: ");
                     var8.append(var1.getInt("exception"));
                     UMRTLog.i("MobclickRT", var8.toString());
                  }
               } finally {
                  break label42;
               }

               if (UMConfigure.isDebugLog()) {
                  this.d(var1);
               }

               this.a((Object)var1);
            }
         }
      }
   }

   private JSONObject k() {
      JSONObject var2 = this.l();
      if (var2 != null) {
         try {
            var2.put("st", "1");
         } finally {
            return var2;
         }
      }

      return var2;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private JSONObject l() {
      JSONObject var5 = new JSONObject();

      Throwable var10000;
      label1672: {
         try {
            if (AnalyticsConfig.mWrapperType != null && AnalyticsConfig.mWrapperVersion != null) {
               var5.put("wrapper_version", AnalyticsConfig.mWrapperVersion);
               var5.put("wrapper_type", AnalyticsConfig.mWrapperType);
            }
         } catch (Throwable var350) {
            var10000 = var350;
            boolean var10001 = false;
            break label1672;
         }

         int var1;
         try {
            var1 = AnalyticsConfig.getVerticalType(a);
            var5.put("vertical_type", var1);
         } catch (Throwable var349) {
            var10000 = var349;
            boolean var361 = false;
            break label1672;
         }

         String var3 = "9.4.2";
         if (var1 == 1) {
            label1657: {
               String var4;
               try {
                  var4 = AnalyticsConfig.getGameSdkVersion(a);
                  if (TextUtils.isEmpty(var4)) {
                     break label1657;
                  }
               } catch (Throwable var348) {
                  var10000 = var348;
                  boolean var362 = false;
                  break label1672;
               }

               var3 = var4;
            }

            try {
               var5.put("sdk_version", var3);
            } catch (Throwable var347) {
               var10000 = var347;
               boolean var363 = false;
               break label1672;
            }
         } else {
            try {
               var5.put("sdk_version", "9.4.2");
            } catch (Throwable var346) {
               var10000 = var346;
               boolean var364 = false;
               break label1672;
            }
         }

         try {
            var3 = HelperUtils.MD5(AnalyticsConfig.getSecretKey(a));
            if (!TextUtils.isEmpty(var3)) {
               var5.put("secret", var3);
            }
         } catch (Throwable var345) {
            var10000 = var345;
            boolean var365 = false;
            break label1672;
         }

         String var356;
         label1644: {
            boolean var2;
            String var6;
            try {
               var356 = UMEnvelopeBuild.imprintProperty(a, "pr_ve", null);
               var354 = PreferenceWrapper.getDefault(a);
               var6 = UMEnvelopeBuild.imprintProperty(a, "ekv_bl_ver", "");
               if (TextUtils.isEmpty(var6)) {
                  break label1644;
               }

               var2 = AnalyticsConfig.CLEAR_EKV_BL;
            } catch (Throwable var344) {
               var10000 = var344;
               boolean var366 = false;
               break label1672;
            }

            if (var2) {
               try {
                  var5.put("$ekv_bl_ver", "");
               } catch (Throwable var343) {
                  var10000 = var343;
                  boolean var367 = false;
                  break label1672;
               }
            } else {
               try {
                  var5.put("$ekv_bl_ver", var6);
               } catch (Throwable var342) {
                  var10000 = var342;
                  boolean var368 = false;
                  break label1672;
               }
            }
         }

         label1633: {
            boolean var351;
            String var358;
            try {
               var358 = UMEnvelopeBuild.imprintProperty(a, "ekv_wl_ver", "");
               if (TextUtils.isEmpty(var358)) {
                  break label1633;
               }

               var351 = AnalyticsConfig.CLEAR_EKV_WL;
            } catch (Throwable var341) {
               var10000 = var341;
               boolean var369 = false;
               break label1672;
            }

            if (var351) {
               try {
                  var5.put("$ekv_wl_ver", "");
               } catch (Throwable var340) {
                  var10000 = var340;
                  boolean var370 = false;
                  break label1672;
               }
            } else {
               try {
                  var5.put("$ekv_wl_ver", var358);
               } catch (Throwable var339) {
                  var10000 = var339;
                  boolean var371 = false;
                  break label1672;
               }
            }
         }

         label1622: {
            try {
               var5.put("pro_ver", "1.0.0");
               if (!this.s()) {
                  break label1622;
               }

               var5.put("atm", "1");
            } catch (Throwable var338) {
               var10000 = var338;
               boolean var372 = false;
               break label1672;
            }

            if (var354 != null) {
               try {
                  var354.edit().putLong("ana_is_f", 0L).commit();
               } catch (Throwable var337) {
                  var10000 = var337;
                  boolean var373 = false;
                  break label1672;
               }
            }
         }

         try {
            var5.put("$pr_ve", this.m());
            var5.put("$ud_da", this.n());
         } catch (Throwable var336) {
            var10000 = var336;
            boolean var374 = false;
            break label1672;
         }

         if (var354 == null) {
            return var5;
         }

         boolean var352;
         String var359;
         String var360;
         try {
            var359 = var354.getString("vers_name", "");
            if (TextUtils.isEmpty(var359)) {
               return var5;
            }

            SimpleDateFormat var7 = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
            Date var8 = new Date(System.currentTimeMillis());
            var360 = var7.format(var8);
            var352 = TextUtils.isEmpty(var356);
         } catch (Throwable var335) {
            var10000 = var335;
            boolean var375 = false;
            break label1672;
         }

         if (var352) {
            try {
               var5.put("$pr_ve", var354.getString("vers_pre_version", "0"));
               var5.put("$ud_da", var354.getString("vers_date", var360));
            } catch (Throwable var334) {
               var10000 = var334;
               boolean var376 = false;
               break label1672;
            }
         }

         label1603:
         try {
            var356 = DeviceConfig.getAppVersionName(a);
            var354.edit()
               .putString("pre_version", var359)
               .putString("cur_version", var356)
               .putString("pre_date", var360)
               .remove("vers_name")
               .remove("vers_code")
               .remove("vers_date")
               .remove("vers_pre_version")
               .commit();
            return var5;
         } catch (Throwable var333) {
            var10000 = var333;
            boolean var377 = false;
            break label1603;
         }
      }

      Throwable var355 = var10000;
      var355.printStackTrace();
      return var5;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private String m() {
      String var2 = null;

      label1005: {
         String var5;
         label1013: {
            String var3;
            try {
               var3 = UMEnvelopeBuild.imprintProperty(a, "pr_ve", null);
            } catch (Throwable var186) {
               boolean var10001 = false;
               break label1005;
            }

            var2 = var3;

            boolean var1;
            try {
               var1 = TextUtils.isEmpty(var3);
            } catch (Throwable var185) {
               boolean var190 = false;
               break label1005;
            }

            var2 = var3;
            if (!var1) {
               break label1005;
            }

            var2 = var3;

            label1010: {
               try {
                  if (!TextUtils.isEmpty(this.d)) {
                     break label1010;
                  }
               } catch (Throwable var188) {
                  boolean var191 = false;
                  break label1005;
               }

               var2 = var3;

               label1011: {
                  try {
                     if (this.c != null) {
                        break label1011;
                     }
                  } catch (Throwable var187) {
                     boolean var192 = false;
                     break label1005;
                  }

                  var2 = var3;

                  try {
                     this.c = PreferenceWrapper.getDefault(a);
                  } catch (Throwable var184) {
                     boolean var193 = false;
                     break label1005;
                  }
               }

               var2 = var3;

               try {
                  var5 = this.c.getString("pre_version", "");
               } catch (Throwable var183) {
                  boolean var194 = false;
                  break label1005;
               }

               var2 = var3;

               String var6;
               try {
                  var6 = DeviceConfig.getAppVersionName(a);
               } catch (Throwable var182) {
                  boolean var195 = false;
                  break label1005;
               }

               var2 = var3;

               try {
                  var1 = TextUtils.isEmpty(var5);
               } catch (Throwable var181) {
                  boolean var196 = false;
                  break label1005;
               }

               if (var1) {
                  var2 = var3;

                  try {
                     this.c.edit().putString("pre_version", "0").putString("cur_version", var6).commit();
                  } catch (Throwable var177) {
                     boolean var200 = false;
                     break label1005;
                  }

                  var2 = "0";
                  break label1005;
               }

               var2 = var3;

               String var4;
               try {
                  var4 = this.c.getString("cur_version", "");
               } catch (Throwable var180) {
                  boolean var197 = false;
                  break label1005;
               }

               var2 = var3;

               try {
                  if (var6.equals(var4)) {
                     break label1013;
                  }
               } catch (Throwable var179) {
                  boolean var198 = false;
                  break label1005;
               }

               var2 = var3;

               try {
                  this.c.edit().putString("pre_version", var4).putString("cur_version", var6).commit();
               } catch (Throwable var178) {
                  boolean var199 = false;
                  break label1005;
               }

               var2 = var4;
               break label1005;
            }

            var2 = var3;

            try {
               return this.d;
            } catch (Throwable var176) {
               boolean var201 = false;
               break label1005;
            }
         }

         var2 = var5;
      }

      this.d = var2;
      return var2;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private String n() {
      String var3 = null;

      String var2;
      label2326: {
         label2330: {
            String var4;
            try {
               var4 = UMEnvelopeBuild.imprintProperty(a, "ud_da", null);
            } catch (Throwable var468) {
               boolean var10001 = false;
               break label2330;
            }

            var2 = var4;
            var3 = var4;

            try {
               if (!TextUtils.isEmpty(var4)) {
                  break label2326;
               }
            } catch (Throwable var467) {
               boolean var473 = false;
               break label2330;
            }

            var3 = var4;

            label2331: {
               try {
                  if (!TextUtils.isEmpty(this.e)) {
                     break label2331;
                  }
               } catch (Throwable var466) {
                  boolean var474 = false;
                  break label2330;
               }

               var3 = var4;

               label2332: {
                  try {
                     if (this.c != null) {
                        break label2332;
                     }
                  } catch (Throwable var465) {
                     boolean var475 = false;
                     break label2330;
                  }

                  var3 = var4;

                  try {
                     this.c = PreferenceWrapper.getDefault(a);
                  } catch (Throwable var464) {
                     boolean var476 = false;
                     break label2330;
                  }
               }

               var3 = var4;

               String var5;
               try {
                  var5 = this.c.getString("pre_date", "");
               } catch (Throwable var463) {
                  boolean var477 = false;
                  break label2330;
               }

               var3 = var4;

               boolean var1;
               try {
                  var1 = TextUtils.isEmpty(var5);
               } catch (Throwable var462) {
                  boolean var478 = false;
                  break label2330;
               }

               if (var1) {
                  var3 = var4;

                  try {
                     var469 = new SimpleDateFormat;
                  } catch (Throwable var454) {
                     boolean var479 = false;
                     break label2330;
                  }

                  var3 = var4;

                  try {
                     var469./* $VF: Unable to resugar constructor */<init>("yyyy-MM-dd", Locale.getDefault());
                  } catch (Throwable var453) {
                     boolean var480 = false;
                     break label2330;
                  }

                  var3 = var4;

                  try {
                     var471 = new Date;
                  } catch (Throwable var452) {
                     boolean var481 = false;
                     break label2330;
                  }

                  var3 = var4;

                  try {
                     var471./* $VF: Unable to resugar constructor */<init>(System.currentTimeMillis());
                  } catch (Throwable var451) {
                     boolean var482 = false;
                     break label2330;
                  }

                  var3 = var4;

                  try {
                     var2 = var469.format(var471);
                  } catch (Throwable var450) {
                     boolean var483 = false;
                     break label2330;
                  }

                  var3 = var4;

                  try {
                     this.c.edit().putString("pre_date", var2).commit();
                  } catch (Throwable var449) {
                     boolean var484 = false;
                     break label2330;
                  }
               } else {
                  var3 = var4;

                  SimpleDateFormat var6;
                  try {
                     var6 = new SimpleDateFormat;
                  } catch (Throwable var461) {
                     boolean var485 = false;
                     break label2330;
                  }

                  var3 = var4;

                  try {
                     var6./* $VF: Unable to resugar constructor */<init>("yyyy-MM-dd", Locale.getDefault());
                  } catch (Throwable var460) {
                     boolean var486 = false;
                     break label2330;
                  }

                  var3 = var4;

                  try {
                     var470 = new Date;
                  } catch (Throwable var459) {
                     boolean var487 = false;
                     break label2330;
                  }

                  var3 = var4;

                  try {
                     var470./* $VF: Unable to resugar constructor */<init>(System.currentTimeMillis());
                  } catch (Throwable var458) {
                     boolean var488 = false;
                     break label2330;
                  }

                  var3 = var4;

                  try {
                     var472 = var6.format(var470);
                  } catch (Throwable var457) {
                     boolean var489 = false;
                     break label2330;
                  }

                  var2 = var5;
                  var3 = var4;

                  try {
                     if (var5.equals(var472)) {
                        break label2326;
                     }
                  } catch (Throwable var456) {
                     boolean var490 = false;
                     break label2330;
                  }

                  var3 = var4;

                  try {
                     this.c.edit().putString("pre_date", var472).commit();
                  } catch (Throwable var455) {
                     boolean var491 = false;
                     break label2330;
                  }

                  var2 = var472;
               }
               break label2326;
            }

            var3 = var4;

            label2238:
            try {
               return this.e;
            } catch (Throwable var448) {
               boolean var492 = false;
               break label2238;
            }
         }

         var2 = var3;
      }

      this.e = var2;
      return var2;
   }

   private void o() {
      try {
         this.i = 0;
         this.j = 0;
         this.k = System.currentTimeMillis();
         PreferenceWrapper.getDefault(a).edit().putLong("dstk_last_time", System.currentTimeMillis()).putInt("dstk_cnt", 0).commit();
      } finally {
         return;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private boolean p() {
      try {
         if (!TextUtils.isEmpty(com.umeng.analytics.pro.u.a().b())) {
            this.b(a);
         }
      } catch (Throwable var22) {
         boolean var10001 = false;
         return true;
      }

      try {
         if (this.g.length() <= 0) {
            return false;
         }
      } catch (Throwable var23) {
         boolean var25 = false;
         return true;
      }

      int var1 = 0;

      while (true) {
         JSONObject var3;
         try {
            if (var1 >= this.g.length()) {
               break;
            }

            var3 = this.g.optJSONObject(var1);
         } catch (Throwable var20) {
            boolean var26 = false;
            break;
         }

         label196:
         if (var3 != null) {
            boolean var2;
            try {
               if (var3.length() <= 0) {
                  break label196;
               }

               String var24 = var3.optString("__i");
               if (TextUtils.isEmpty(var24)) {
                  return false;
               }

               var2 = "-1".equals(var24);
            } catch (Throwable var21) {
               boolean var27 = false;
               break;
            }

            if (var2) {
               return false;
            }
         }

         var1++;
      }

      return true;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void q() {
      if (this.g.length() > 0) {
         JSONArray var5 = new JSONArray();

         for (int var1 = 0; var1 < this.g.length(); var1++) {
            JSONObject var6;
            try {
               var6 = this.g.getJSONObject(var1);
            } catch (Throwable var62) {
               boolean var10001 = false;
               continue;
            }

            boolean var2;
            String var4;
            label403: {
               if (var6 != null) {
                  try {
                     if (var6.length() > 0) {
                        var4 = var6.optString("__i");
                        var2 = TextUtils.isEmpty(var4);
                        break label403;
                     }
                  } catch (Throwable var61) {
                     boolean var64 = false;
                     continue;
                  }
               }

               try {
                  var5.put(var6);
                  continue;
               } catch (Throwable var60) {
                  boolean var65 = false;
                  continue;
               }
            }

            label420: {
               String var3 = "-1";
               if (!var2) {
                  try {
                     if (!"-1".equals(var4)) {
                        break label420;
                     }
                  } catch (Throwable var59) {
                     boolean var66 = false;
                     continue;
                  }
               }

               label387: {
                  try {
                     var4 = com.umeng.analytics.pro.u.a().b();
                     if (TextUtils.isEmpty(var4)) {
                        break label387;
                     }
                  } catch (Throwable var58) {
                     boolean var67 = false;
                     continue;
                  }

                  var3 = var4;
               }

               try {
                  var6.put("__i", var3);
               } catch (Throwable var57) {
                  boolean var68 = false;
                  continue;
               }
            }

            try {
               var5.put(var6);
            } catch (Throwable var56) {
               boolean var69 = false;
               continue;
            }
         }

         this.g = var5;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void r() {
      Context var3;
      try {
         if (!this.s()) {
            return;
         }

         var3 = a;
      } catch (Throwable var15) {
         boolean var10001 = false;
         return;
      }

      if (var3 != null) {
         try {
            var16 = PreferenceWrapper.getDefault(var3);
         } catch (Throwable var14) {
            boolean var17 = false;
            return;
         }

         if (var16 != null) {
            try {
               if (var16.getLong("first_activate_time", 0L) == 0L) {
                  long var1 = System.currentTimeMillis();
                  var16.edit().putLong("first_activate_time", var1).commit();
               }
            } catch (Throwable var13) {
               boolean var18 = false;
               return;
            }
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private boolean s() {
      Context var3;
      try {
         var3 = a;
      } catch (Throwable var15) {
         boolean var10001 = false;
         return false;
      }

      if (var3 != null) {
         try {
            var16 = PreferenceWrapper.getDefault(var3);
         } catch (Throwable var14) {
            boolean var17 = false;
            return false;
         }

         if (var16 != null) {
            long var1;
            try {
               var1 = var16.getLong("ana_is_f", -1L);
            } catch (Throwable var13) {
               boolean var18 = false;
               return false;
            }

            if (var1 != 0L) {
               return true;
            }
         }
      }

      return false;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public JSONObject a(long var1) {
      if (TextUtils.isEmpty(com.umeng.analytics.pro.y.a().d(a))) {
         return null;
      } else {
         JSONObject var5 = this.b(false);
         int var3 = com.umeng.analytics.pro.r.a().a(a);
         if (var5.length() <= 0) {
            if (var3 != 3) {
               return null;
            }
         } else {
            if (var5.length() == 1) {
               if (var5.optJSONObject("active_user") != null && var3 != 3) {
                  return null;
               }

               if (!TextUtils.isEmpty(var5.optString("userlevel")) && var3 != 3) {
                  return null;
               }
            } else if (var5.length() == 2 && var5.optJSONObject("active_user") != null && !TextUtils.isEmpty(var5.optString("userlevel")) && var3 != 3) {
               return null;
            }

            String var6 = var5.optString("sessions");
            String var7 = var5.optString("gkv");
            String var4 = var5.optString("ekv");
            if (TextUtils.isEmpty(var6) && TextUtils.isEmpty(var7) && !TextUtils.isEmpty(var4) && this.a(var5)) {
               return null;
            }
         }

         JSONObject var54 = this.l();
         if (var54 != null) {
            this.c(var54);
         }

         JSONObject var50 = new JSONObject();

         JSONObject var53;
         try {
            var53 = new JSONObject();
         } catch (Throwable var49) {
            boolean var10001 = false;
            return var50;
         }

         if (var3 == 3) {
            try {
               var5 = new JSONObject();
               var53.put("analytics", var5);
            } catch (Throwable var48) {
               boolean var55 = false;
               return var50;
            }
         } else if (var5 != null) {
            try {
               if (var5.length() > 0) {
                  var53.put("analytics", var5);
               }
            } catch (Throwable var47) {
               boolean var56 = false;
               return var50;
            }
         }

         if (var54 != null) {
            try {
               if (var54.length() > 0) {
                  var50.put("header", var54);
               }
            } catch (Throwable var46) {
               boolean var57 = false;
               return var50;
            }
         }

         try {
            if (var53.length() > 0) {
               var50.put("content", var53);
            }
         } catch (Throwable var45) {
            boolean var58 = false;
            return var50;
         }

         try {
            var5 = this.a(var50, var1);
         } catch (Throwable var44) {
            boolean var59 = false;
            return var50;
         }

         return var5;
      }
   }

   public void a() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: getstatic com/umeng/analytics/pro/o.a Landroid/content/Context;
      // 03: ifnull 5b
      // 06: aload 0
      // 07: getfield com/umeng/analytics/pro/o.w Ljava/lang/Object;
      // 0a: astore 1
      // 0b: aload 1
      // 0c: monitorenter
      // 0d: aload 0
      // 0e: getfield com/umeng/analytics/pro/o.u Z
      // 11: ifeq 2c
      // 14: ldc "MobclickRT"
      // 16: ldc_w "--->>> network is now available, rebuild instant session data packet."
      // 19: invokestatic com/umeng/commonsdk/debug/UMRTLog.i (Ljava/lang/String;Ljava/lang/String;)V
      // 1c: getstatic com/umeng/analytics/pro/o.a Landroid/content/Context;
      // 1f: astore 2
      // 20: aload 2
      // 21: sipush 4353
      // 24: aload 2
      // 25: invokestatic com/umeng/analytics/CoreProtocol.getInstance (Landroid/content/Context;)Lcom/umeng/analytics/CoreProtocol;
      // 28: aconst_null
      // 29: invokestatic com/umeng/commonsdk/framework/UMWorkDispatch.sendEvent (Landroid/content/Context;ILcom/umeng/commonsdk/framework/UMLogDataProtocol;Ljava/lang/Object;)V
      // 2c: aload 1
      // 2d: monitorexit
      // 2e: aload 0
      // 2f: getfield com/umeng/analytics/pro/o.w Ljava/lang/Object;
      // 32: astore 1
      // 33: aload 1
      // 34: monitorenter
      // 35: aload 0
      // 36: getfield com/umeng/analytics/pro/o.v Z
      // 39: ifeq 4c
      // 3c: getstatic com/umeng/analytics/pro/o.a Landroid/content/Context;
      // 3f: astore 2
      // 40: aload 2
      // 41: sipush 4354
      // 44: aload 2
      // 45: invokestatic com/umeng/analytics/CoreProtocol.getInstance (Landroid/content/Context;)Lcom/umeng/analytics/CoreProtocol;
      // 48: aconst_null
      // 49: invokestatic com/umeng/commonsdk/framework/UMWorkDispatch.sendEvent (Landroid/content/Context;ILcom/umeng/commonsdk/framework/UMLogDataProtocol;Ljava/lang/Object;)V
      // 4c: aload 1
      // 4d: monitorexit
      // 4e: goto 5b
      // 51: astore 2
      // 52: aload 1
      // 53: monitorexit
      // 54: aload 2
      // 55: athrow
      // 56: astore 2
      // 57: aload 1
      // 58: monitorexit
      // 59: aload 2
      // 5a: athrow
      // 5b: return
   }

   public void a(Object var1) {
      if (var1 != null) {
         try {
            var1 = var1;
            if (var1.length() > 0) {
               if (var1.has("exception")) {
                  if (101 != var1.getInt("exception")) {
                     this.g(var1);
                  }
               } else {
                  this.g(var1);
               }
            }
         } finally {
            return;
         }
      }
   }

   public void a(Object param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 000: getstatic com/umeng/analytics/AnalyticsConfig.enable Z
      // 003: ifne 007
      // 006: return
      // 007: iload 2
      // 008: tableswitch 56 4097 4106 913 878 869 860 838 816 776 763 756 748
      // 040: iload 2
      // 041: tableswitch 35 4352 4356 651 642 635 571 458
      // 064: iload 2
      // 065: tableswitch 27 8195 8197 412 403 394
      // 080: iload 2
      // 081: tableswitch 27 8199 8201 356 356 346
      // 09c: iload 2
      // 09d: tableswitch 27 8208 8210 275 266 227
      // 0b8: iload 2
      // 0b9: tableswitch 27 8213 8215 153 42 30
      // 0d4: goto 3ea
      // 0d7: getstatic com/umeng/analytics/pro/o.a Landroid/content/Context;
      // 0da: ldc_w "um_rtd_conf"
      // 0dd: invokestatic com/umeng/common/b.a (Landroid/content/Context;Ljava/lang/String;)V
      // 0e0: goto 3ea
      // 0e3: aload 1
      // 0e4: ifnonnull 0e8
      // 0e7: return
      // 0e8: aload 1
      // 0e9: instanceof org/json/JSONObject
      // 0ec: ifeq 3ea
      // 0ef: aload 1
      // 0f0: checkcast org/json/JSONObject
      // 0f3: ldc_w "startTime"
      // 0f6: invokevirtual org/json/JSONObject.optString (Ljava/lang/String;)Ljava/lang/String;
      // 0f9: astore 4
      // 0fb: aload 1
      // 0fc: checkcast org/json/JSONObject
      // 0ff: ldc_w "period"
      // 102: invokevirtual org/json/JSONObject.optString (Ljava/lang/String;)Ljava/lang/String;
      // 105: astore 3
      // 106: aload 1
      // 107: checkcast org/json/JSONObject
      // 10a: ldc_w "debugkey"
      // 10d: invokevirtual org/json/JSONObject.optString (Ljava/lang/String;)Ljava/lang/String;
      // 110: astore 1
      // 111: aload 4
      // 113: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 116: ifne 3ea
      // 119: aload 3
      // 11a: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 11d: ifne 3ea
      // 120: aload 1
      // 121: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 124: ifne 3ea
      // 127: getstatic com/umeng/analytics/pro/o.a Landroid/content/Context;
      // 12a: ldc_w "um_rtd_conf"
      // 12d: ldc_w "startTime"
      // 130: aload 4
      // 132: invokestatic com/umeng/common/b.a (Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
      // 135: getstatic com/umeng/analytics/pro/o.a Landroid/content/Context;
      // 138: ldc_w "um_rtd_conf"
      // 13b: ldc_w "period"
      // 13e: aload 3
      // 13f: invokestatic com/umeng/common/b.a (Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
      // 142: getstatic com/umeng/analytics/pro/o.a Landroid/content/Context;
      // 145: ldc_w "um_rtd_conf"
      // 148: ldc_w "debugkey"
      // 14b: aload 1
      // 14c: invokestatic com/umeng/common/b.a (Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
      // 14f: goto 3ea
      // 152: ldc_w "header_foreground_count"
      // 155: invokestatic com/umeng/commonsdk/config/FieldManager.allow (Ljava/lang/String;)Z
      // 158: ifeq 3ea
      // 15b: getstatic com/umeng/analytics/pro/o.a Landroid/content/Context;
      // 15e: invokestatic com/umeng/commonsdk/statistics/common/DeviceConfig.getGlobleActivity (Landroid/content/Context;)Landroid/app/Activity;
      // 161: ifnull 16a
      // 164: getstatic com/umeng/analytics/pro/o.a Landroid/content/Context;
      // 167: invokestatic com/umeng/analytics/pro/u.b (Landroid/content/Context;)V
      // 16a: getstatic com/umeng/analytics/pro/o.a Landroid/content/Context;
      // 16d: astore 1
      // 16e: aload 1
      // 16f: sipush 8213
      // 172: aload 1
      // 173: invokestatic com/umeng/analytics/CoreProtocol.getInstance (Landroid/content/Context;)Lcom/umeng/analytics/CoreProtocol;
      // 176: aconst_null
      // 177: ldc2_w 5000
      // 17a: invokestatic com/umeng/commonsdk/framework/UMWorkDispatch.sendEventEx (Landroid/content/Context;ILcom/umeng/commonsdk/framework/UMLogDataProtocol;Ljava/lang/Object;J)V
      // 17d: goto 3ea
      // 180: ldc "MobclickRT"
      // 182: ldc_w "--->>> recv BUILD_ENVELOPE_IMMEDIATELY."
      // 185: invokestatic com/umeng/commonsdk/debug/UMRTLog.i (Ljava/lang/String;Ljava/lang/String;)V
      // 188: getstatic com/umeng/analytics/pro/o.a Landroid/content/Context;
      // 18b: invokestatic com/umeng/commonsdk/utils/UMUtils.isMainProgress (Landroid/content/Context;)Z
      // 18e: ifeq 3ea
      // 191: aload 0
      // 192: getfield com/umeng/analytics/pro/o.b Lcom/umeng/analytics/pro/o$c;
      // 195: invokevirtual com/umeng/analytics/pro/o$c.c ()Lcom/umeng/commonsdk/statistics/common/ReportPolicy$ReportStrategy;
      // 198: instanceof com/umeng/commonsdk/statistics/common/ReportPolicy$ReportQuasiRealtime
      // 19b: ifeq 19f
      // 19e: return
      // 19f: aload 0
      // 1a0: bipush 1
      // 1a1: invokevirtual com/umeng/analytics/pro/o.a (Z)V
      // 1a4: goto 3ea
      // 1a7: aload 0
      // 1a8: aload 1
      // 1a9: bipush 0
      // 1aa: invokevirtual com/umeng/analytics/pro/o.a (Ljava/lang/Object;Z)V
      // 1ad: goto 3ea
      // 1b0: ldc "MobclickRT"
      // 1b2: ldc_w "--->>> receive DELAY_BUILD_ENVELOPE event."
      // 1b5: invokestatic com/umeng/commonsdk/debug/UMRTLog.i (Ljava/lang/String;Ljava/lang/String;)V
      // 1b8: getstatic com/umeng/analytics/pro/o.a Landroid/content/Context;
      // 1bb: astore 1
      // 1bc: aload 1
      // 1bd: sipush 8209
      // 1c0: aload 1
      // 1c1: invokestatic com/umeng/analytics/CoreProtocol.getInstance (Landroid/content/Context;)Lcom/umeng/analytics/CoreProtocol;
      // 1c4: aconst_null
      // 1c5: invokestatic com/umeng/commonsdk/framework/UMWorkDispatch.sendEvent (Landroid/content/Context;ILcom/umeng/commonsdk/framework/UMLogDataProtocol;Ljava/lang/Object;)V
      // 1c8: getstatic com/umeng/analytics/pro/o.a Landroid/content/Context;
      // 1cb: astore 1
      // 1cc: aload 1
      // 1cd: sipush 4354
      // 1d0: aload 1
      // 1d1: invokestatic com/umeng/analytics/CoreProtocol.getInstance (Landroid/content/Context;)Lcom/umeng/analytics/CoreProtocol;
      // 1d4: aconst_null
      // 1d5: invokestatic com/umeng/commonsdk/framework/UMWorkDispatch.sendEvent (Landroid/content/Context;ILcom/umeng/commonsdk/framework/UMLogDataProtocol;Ljava/lang/Object;)V
      // 1d8: goto 3ea
      // 1db: invokestatic com/umeng/analytics/b.a ()Lcom/umeng/analytics/b;
      // 1de: aconst_null
      // 1df: invokevirtual com/umeng/analytics/b.b (Ljava/lang/Object;)V
      // 1e2: goto 3ea
      // 1e5: invokestatic com/umeng/analytics/b.a ()Lcom/umeng/analytics/b;
      // 1e8: aload 1
      // 1e9: invokevirtual com/umeng/analytics/b.b (Ljava/lang/Object;)V
      // 1ec: goto 3ea
      // 1ef: invokestatic com/umeng/analytics/b.a ()Lcom/umeng/analytics/b;
      // 1f2: invokevirtual com/umeng/analytics/b.k ()V
      // 1f5: goto 3ea
      // 1f8: invokestatic com/umeng/analytics/b.a ()Lcom/umeng/analytics/b;
      // 1fb: invokevirtual com/umeng/analytics/b.m ()V
      // 1fe: goto 3ea
      // 201: invokestatic com/umeng/analytics/b.a ()Lcom/umeng/analytics/b;
      // 204: aload 1
      // 205: invokevirtual com/umeng/analytics/b.a (Ljava/lang/Object;)V
      // 208: goto 3ea
      // 20b: aload 1
      // 20c: ifnonnull 210
      // 20f: return
      // 210: getstatic com/umeng/analytics/pro/o.y Ljava/lang/Class;
      // 213: ifnull 27b
      // 216: getstatic com/umeng/analytics/pro/o.z Ljava/lang/reflect/Method;
      // 219: ifnonnull 21f
      // 21c: goto 27b
      // 21f: ldc "MobclickRT"
      // 221: ldc_w "--->>> PROFILE_CHANGE_NOTIFY"
      // 224: invokestatic com/umeng/commonsdk/debug/UMRTLog.i (Ljava/lang/String;Ljava/lang/String;)V
      // 227: ldc_w ""
      // 22a: astore 5
      // 22c: ldc_w ""
      // 22f: astore 4
      // 231: aload 1
      // 232: instanceof org/json/JSONObject
      // 235: ifeq 3ea
      // 238: aload 1
      // 239: checkcast org/json/JSONObject
      // 23c: astore 6
      // 23e: aload 4
      // 240: astore 3
      // 241: aload 5
      // 243: astore 1
      // 244: aload 6
      // 246: ldc_w "uid"
      // 249: invokevirtual org/json/JSONObject.has (Ljava/lang/String;)Z
      // 24c: ifeq 272
      // 24f: aload 4
      // 251: astore 3
      // 252: aload 5
      // 254: astore 1
      // 255: aload 6
      // 257: ldc_w "provider"
      // 25a: invokevirtual org/json/JSONObject.has (Ljava/lang/String;)Z
      // 25d: ifeq 272
      // 260: aload 6
      // 262: ldc_w "provider"
      // 265: invokevirtual org/json/JSONObject.getString (Ljava/lang/String;)Ljava/lang/String;
      // 268: astore 1
      // 269: aload 6
      // 26b: ldc_w "uid"
      // 26e: invokevirtual org/json/JSONObject.getString (Ljava/lang/String;)Ljava/lang/String;
      // 271: astore 3
      // 272: aload 0
      // 273: aload 3
      // 274: aload 1
      // 275: invokespecial com/umeng/analytics/pro/o.a (Ljava/lang/String;Ljava/lang/String;)V
      // 278: goto 3ea
      // 27b: return
      // 27c: getstatic com/umeng/analytics/pro/o.a Landroid/content/Context;
      // 27f: invokestatic com/umeng/commonsdk/utils/UMUtils.isMainProgress (Landroid/content/Context;)Z
      // 282: ifeq 295
      // 285: aload 1
      // 286: ifnull 3ea
      // 289: aload 0
      // 28a: aload 1
      // 28b: invokespecial com/umeng/analytics/pro/o.e (Ljava/lang/Object;)V
      // 28e: aload 0
      // 28f: invokevirtual com/umeng/analytics/pro/o.d ()V
      // 292: goto 3ea
      // 295: getstatic com/umeng/analytics/pro/o.a Landroid/content/Context;
      // 298: invokestatic com/umeng/analytics/process/UMProcessDBHelper.getInstance (Landroid/content/Context;)Lcom/umeng/analytics/process/UMProcessDBHelper;
      // 29b: astore 4
      // 29d: getstatic com/umeng/analytics/pro/o.a Landroid/content/Context;
      // 2a0: invokestatic com/umeng/commonsdk/framework/UMFrUtils.getSubProcessName (Landroid/content/Context;)Ljava/lang/String;
      // 2a3: astore 5
      // 2a5: new org/json/JSONArray
      // 2a8: astore 3
      // 2a9: aload 3
      // 2aa: invokespecial org/json/JSONArray.<init> ()V
      // 2ad: aload 4
      // 2af: aload 5
      // 2b1: aload 3
      // 2b2: aload 1
      // 2b3: invokevirtual org/json/JSONArray.put (Ljava/lang/Object;)Lorg/json/JSONArray;
      // 2b6: invokevirtual com/umeng/analytics/process/UMProcessDBHelper.insertEventsInSubProcess (Ljava/lang/String;Lorg/json/JSONArray;)V
      // 2b9: goto 3ea
      // 2bc: aload 0
      // 2bd: invokevirtual com/umeng/analytics/pro/o.c ()V
      // 2c0: goto 3ea
      // 2c3: aload 0
      // 2c4: aload 1
      // 2c5: bipush 1
      // 2c6: invokevirtual com/umeng/analytics/pro/o.a (Ljava/lang/Object;Z)V
      // 2c9: goto 3ea
      // 2cc: ldc "MobclickRT"
      // 2ce: ldc_w "--->>> INSTANT_SESSION_START"
      // 2d1: invokestatic com/umeng/commonsdk/debug/UMRTLog.i (Ljava/lang/String;Ljava/lang/String;)V
      // 2d4: invokestatic com/umeng/analytics/pro/u.a ()Lcom/umeng/analytics/pro/u;
      // 2d7: getstatic com/umeng/analytics/pro/o.a Landroid/content/Context;
      // 2da: aload 1
      // 2db: invokevirtual com/umeng/analytics/pro/u.b (Landroid/content/Context;Ljava/lang/Object;)V
      // 2de: aload 0
      // 2df: getfield com/umeng/analytics/pro/o.w Ljava/lang/Object;
      // 2e2: astore 1
      // 2e3: aload 1
      // 2e4: monitorenter
      // 2e5: aload 0
      // 2e6: bipush 1
      // 2e7: putfield com/umeng/analytics/pro/o.u Z
      // 2ea: aload 1
      // 2eb: monitorexit
      // 2ec: goto 3ea
      // 2ef: astore 3
      // 2f0: aload 1
      // 2f1: monitorexit
      // 2f2: aload 3
      // 2f3: athrow
      // 2f4: aload 0
      // 2f5: aload 1
      // 2f6: invokespecial com/umeng/analytics/pro/o.h (Ljava/lang/Object;)V
      // 2f9: goto 3ea
      // 2fc: aload 0
      // 2fd: invokevirtual com/umeng/analytics/pro/o.d ()V
      // 300: goto 3ea
      // 303: invokestatic com/umeng/analytics/pro/u.a ()Lcom/umeng/analytics/pro/u;
      // 306: getstatic com/umeng/analytics/pro/o.a Landroid/content/Context;
      // 309: aload 1
      // 30a: invokevirtual com/umeng/analytics/pro/u.c (Landroid/content/Context;Ljava/lang/Object;)V
      // 30d: goto 3ea
      // 310: ldc "MobclickRT"
      // 312: ldc_w "--->>> START_SESSION"
      // 315: invokestatic com/umeng/commonsdk/debug/UMRTLog.i (Ljava/lang/String;Ljava/lang/String;)V
      // 318: invokestatic com/umeng/analytics/pro/u.a ()Lcom/umeng/analytics/pro/u;
      // 31b: getstatic com/umeng/analytics/pro/o.a Landroid/content/Context;
      // 31e: aload 1
      // 31f: invokevirtual com/umeng/analytics/pro/u.a (Landroid/content/Context;Ljava/lang/Object;)V
      // 322: aload 0
      // 323: getfield com/umeng/analytics/pro/o.w Ljava/lang/Object;
      // 326: astore 1
      // 327: aload 1
      // 328: monitorenter
      // 329: aload 0
      // 32a: bipush 1
      // 32b: putfield com/umeng/analytics/pro/o.v Z
      // 32e: aload 1
      // 32f: monitorexit
      // 330: goto 3ea
      // 333: astore 3
      // 334: aload 1
      // 335: monitorexit
      // 336: aload 3
      // 337: athrow
      // 338: ldc "MobclickRT"
      // 33a: ldc_w "--->>> PROFILE_SIGNOFF"
      // 33d: invokestatic com/umeng/commonsdk/debug/UMRTLog.i (Ljava/lang/String;Ljava/lang/String;)V
      // 340: aload 0
      // 341: aconst_null
      // 342: bipush 1
      // 343: invokevirtual com/umeng/analytics/pro/o.a (Ljava/lang/Object;Z)V
      // 346: aload 0
      // 347: aload 1
      // 348: invokespecial com/umeng/analytics/pro/o.f (Ljava/lang/Object;)V
      // 34b: goto 3ea
      // 34e: ldc "MobclickRT"
      // 350: ldc_w "--->>> PROFILE_SIGNIN"
      // 353: invokestatic com/umeng/commonsdk/debug/UMRTLog.i (Ljava/lang/String;Ljava/lang/String;)V
      // 356: aload 0
      // 357: aconst_null
      // 358: bipush 1
      // 359: invokevirtual com/umeng/analytics/pro/o.a (Ljava/lang/Object;Z)V
      // 35c: aload 0
      // 35d: aload 1
      // 35e: invokespecial com/umeng/analytics/pro/o.g (Ljava/lang/Object;)V
      // 361: goto 3ea
      // 364: getstatic com/umeng/analytics/pro/o.a Landroid/content/Context;
      // 367: invokestatic com/umeng/analytics/pro/l.c (Landroid/content/Context;)V
      // 36a: goto 3ea
      // 36d: getstatic com/umeng/analytics/pro/o.a Landroid/content/Context;
      // 370: invokestatic com/umeng/analytics/pro/v.a (Landroid/content/Context;)V
      // 373: goto 3ea
      // 376: aload 1
      // 377: ifnull 37f
      // 37a: aload 0
      // 37b: aload 1
      // 37c: invokespecial com/umeng/analytics/pro/o.e (Ljava/lang/Object;)V
      // 37f: ldc "-1"
      // 381: aload 1
      // 382: checkcast org/json/JSONObject
      // 385: ldc_w "__i"
      // 388: invokevirtual org/json/JSONObject.optString (Ljava/lang/String;)Ljava/lang/String;
      // 38b: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 38e: ifne 3ea
      // 391: aload 0
      // 392: bipush 0
      // 393: invokevirtual com/umeng/analytics/pro/o.a (Z)V
      // 396: goto 3ea
      // 399: getstatic com/umeng/analytics/pro/o.a Landroid/content/Context;
      // 39c: invokestatic com/umeng/commonsdk/utils/UMUtils.isMainProgress (Landroid/content/Context;)Z
      // 39f: ifeq 3c5
      // 3a2: aload 1
      // 3a3: ifnull 3ab
      // 3a6: aload 0
      // 3a7: aload 1
      // 3a8: invokespecial com/umeng/analytics/pro/o.e (Ljava/lang/Object;)V
      // 3ab: ldc "-1"
      // 3ad: aload 1
      // 3ae: checkcast org/json/JSONObject
      // 3b1: ldc_w "__i"
      // 3b4: invokevirtual org/json/JSONObject.optString (Ljava/lang/String;)Ljava/lang/String;
      // 3b7: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 3ba: ifne 3ea
      // 3bd: aload 0
      // 3be: bipush 0
      // 3bf: invokevirtual com/umeng/analytics/pro/o.a (Z)V
      // 3c2: goto 3ea
      // 3c5: getstatic com/umeng/analytics/pro/o.a Landroid/content/Context;
      // 3c8: invokestatic com/umeng/analytics/process/UMProcessDBHelper.getInstance (Landroid/content/Context;)Lcom/umeng/analytics/process/UMProcessDBHelper;
      // 3cb: astore 5
      // 3cd: getstatic com/umeng/analytics/pro/o.a Landroid/content/Context;
      // 3d0: invokestatic com/umeng/commonsdk/framework/UMFrUtils.getSubProcessName (Landroid/content/Context;)Ljava/lang/String;
      // 3d3: astore 3
      // 3d4: new org/json/JSONArray
      // 3d7: astore 4
      // 3d9: aload 4
      // 3db: invokespecial org/json/JSONArray.<init> ()V
      // 3de: aload 5
      // 3e0: aload 3
      // 3e1: aload 4
      // 3e3: aload 1
      // 3e4: invokevirtual org/json/JSONArray.put (Ljava/lang/Object;)Lorg/json/JSONArray;
      // 3e7: invokevirtual com/umeng/analytics/process/UMProcessDBHelper.insertEventsInSubProcess (Ljava/lang/String;Lorg/json/JSONArray;)V
      // 3ea: return
      // 3eb: astore 1
      // 3ec: goto 3ea
   }

   public void a(Object var1, boolean var2) {
      if (var2) {
         if (this.d(true)) {
            this.i();
         }
      } else if (UMEnvelopeBuild.isOnline(a) && this.d(true)) {
         this.i();
      }
   }

   public void a(boolean var1) {
      if (this.c(var1)) {
         if (this.b.c() instanceof ReportPolicy.ReportQuasiRealtime) {
            if (var1) {
               if (UMEnvelopeBuild.isOnline(a)) {
                  UMRTLog.i("MobclickRT", "--->>> send session start in policy ReportQuasiRealtime.");
                  this.j();
               }
            } else if (UMEnvelopeBuild.isReadyBuild(a, UMLogDataProtocol.UMBusinessType.U_APP)) {
               UMRTLog.i("MobclickRT", "--->>> send normal data in policy ReportQuasiRealtime.");
               this.j();
            }
         } else if (UMEnvelopeBuild.isReadyBuild(a, UMLogDataProtocol.UMBusinessType.U_APP)) {
            UMRTLog.i("MobclickRT", "--->>> constructMessage()");
            this.j();
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public JSONObject b(long var1) {
      if (TextUtils.isEmpty(com.umeng.analytics.pro.y.a().d(UMGlobalContext.getAppContext(a)))) {
         return null;
      } else {
         JSONObject var5 = com.umeng.analytics.pro.i.a(UMGlobalContext.getAppContext(a)).b(false);
         String[] var4 = com.umeng.analytics.c.a(a);
         if (var4 != null && !TextUtils.isEmpty(var4[0]) && !TextUtils.isEmpty(var4[1])) {
            JSONObject var6 = new JSONObject();

            label381:
            try {
               var6.put("provider", var4[0]);
               var6.put("puid", var4[1]);
               if (var6.length() > 0) {
                  var5.put("active_user", var6);
               }
            } finally {
               break label381;
            }
         }

         int var3 = com.umeng.analytics.pro.r.a().a(a);
         if (var5.length() == 1 && var5.optJSONObject("active_user") != null && var3 != 3) {
            return null;
         } else {
            com.umeng.analytics.pro.r.a().b(var5, a);
            if (var5.length() <= 0 && var3 != 3) {
               return null;
            } else {
               JSONObject var7 = this.k();
               if (var7 != null) {
                  this.b(var7);
               }

               JSONObject var50 = new JSONObject();
               JSONObject var53 = new JSONObject();
               if (var3 == 3) {
                  try {
                     var5 = new JSONObject();
                     var53.put("analytics", var5);
                  } catch (Throwable var48) {
                     boolean var10001 = false;
                     return var50;
                  }
               } else if (var5 != null) {
                  try {
                     if (var5.length() > 0) {
                        var53.put("analytics", var5);
                     }
                  } catch (Throwable var47) {
                     boolean var54 = false;
                     return var50;
                  }
               }

               if (var7 != null) {
                  try {
                     if (var7.length() > 0) {
                        var50.put("header", var7);
                     }
                  } catch (Throwable var46) {
                     boolean var55 = false;
                     return var50;
                  }
               }

               try {
                  if (var53.length() > 0) {
                     var50.put("content", var53);
                  }
               } catch (Throwable var45) {
                  boolean var56 = false;
                  return var50;
               }

               try {
                  var5 = this.b(var50, var1);
               } catch (Throwable var44) {
                  boolean var57 = false;
                  return var50;
               }

               return var5;
            }
         }
      }
   }

   public JSONObject b(boolean param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aconst_null
      // 001: astore 4
      // 003: getstatic com/umeng/analytics/pro/o.a Landroid/content/Context;
      // 006: invokestatic com/umeng/analytics/pro/i.a (Landroid/content/Context;)Lcom/umeng/analytics/pro/i;
      // 009: iload 1
      // 00a: invokevirtual com/umeng/analytics/pro/i.a (Z)Lorg/json/JSONObject;
      // 00d: astore 6
      // 00f: aload 6
      // 011: ifnonnull 029
      // 014: aload 6
      // 016: astore 4
      // 018: new org/json/JSONObject
      // 01b: astore 5
      // 01d: aload 6
      // 01f: astore 4
      // 021: aload 5
      // 023: invokespecial org/json/JSONObject.<init> ()V
      // 026: goto 29c
      // 029: aload 6
      // 02b: astore 5
      // 02d: aload 6
      // 02f: astore 4
      // 031: aload 6
      // 033: ldc_w "sessions"
      // 036: invokevirtual org/json/JSONObject.has (Ljava/lang/String;)Z
      // 039: ifeq 29c
      // 03c: aload 6
      // 03e: astore 4
      // 040: aload 6
      // 042: ldc_w "sessions"
      // 045: invokevirtual org/json/JSONObject.getJSONArray (Ljava/lang/String;)Lorg/json/JSONArray;
      // 048: astore 5
      // 04a: aload 6
      // 04c: astore 4
      // 04e: new org/json/JSONArray
      // 051: astore 7
      // 053: aload 6
      // 055: astore 4
      // 057: aload 7
      // 059: invokespecial org/json/JSONArray.<init> ()V
      // 05c: bipush 0
      // 05d: istore 2
      // 05e: aload 6
      // 060: astore 4
      // 062: iload 2
      // 063: aload 5
      // 065: invokevirtual org/json/JSONArray.length ()I
      // 068: if_icmpge 26d
      // 06b: aload 6
      // 06d: astore 4
      // 06f: aload 5
      // 071: iload 2
      // 072: invokevirtual org/json/JSONArray.get (I)Ljava/lang/Object;
      // 075: checkcast org/json/JSONObject
      // 078: astore 8
      // 07a: aload 6
      // 07c: astore 4
      // 07e: aload 8
      // 080: ldc_w "pages"
      // 083: invokevirtual org/json/JSONObject.optJSONArray (Ljava/lang/String;)Lorg/json/JSONArray;
      // 086: astore 11
      // 088: aload 6
      // 08a: astore 4
      // 08c: aload 8
      // 08e: ldc_w "autopages"
      // 091: invokevirtual org/json/JSONObject.optJSONArray (Ljava/lang/String;)Lorg/json/JSONArray;
      // 094: astore 10
      // 096: aload 11
      // 098: ifnonnull 0bc
      // 09b: aload 10
      // 09d: ifnull 0bc
      // 0a0: aload 6
      // 0a2: astore 4
      // 0a4: aload 8
      // 0a6: ldc_w "pages"
      // 0a9: aload 10
      // 0ab: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 0ae: pop
      // 0af: aload 6
      // 0b1: astore 4
      // 0b3: aload 8
      // 0b5: ldc_w "autopages"
      // 0b8: invokevirtual org/json/JSONObject.remove (Ljava/lang/String;)Ljava/lang/Object;
      // 0bb: pop
      // 0bc: aload 11
      // 0be: ifnull 1b5
      // 0c1: aload 10
      // 0c3: ifnull 1b5
      // 0c6: aload 6
      // 0c8: astore 4
      // 0ca: new java/util/ArrayList
      // 0cd: astore 9
      // 0cf: aload 6
      // 0d1: astore 4
      // 0d3: aload 9
      // 0d5: invokespecial java/util/ArrayList.<init> ()V
      // 0d8: bipush 0
      // 0d9: istore 3
      // 0da: aload 6
      // 0dc: astore 4
      // 0de: iload 3
      // 0df: aload 11
      // 0e1: invokevirtual org/json/JSONArray.length ()I
      // 0e4: if_icmpge 102
      // 0e7: aload 6
      // 0e9: astore 4
      // 0eb: aload 9
      // 0ed: aload 11
      // 0ef: iload 3
      // 0f0: invokevirtual org/json/JSONArray.get (I)Ljava/lang/Object;
      // 0f3: checkcast org/json/JSONObject
      // 0f6: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 0fb: pop
      // 0fc: iinc 3 1
      // 0ff: goto 0da
      // 102: bipush 0
      // 103: istore 3
      // 104: aload 6
      // 106: astore 4
      // 108: iload 3
      // 109: aload 10
      // 10b: invokevirtual org/json/JSONArray.length ()I
      // 10e: if_icmpge 12c
      // 111: aload 6
      // 113: astore 4
      // 115: aload 9
      // 117: aload 10
      // 119: iload 3
      // 11a: invokevirtual org/json/JSONArray.get (I)Ljava/lang/Object;
      // 11d: checkcast org/json/JSONObject
      // 120: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 125: pop
      // 126: iinc 3 1
      // 129: goto 104
      // 12c: aload 6
      // 12e: astore 4
      // 130: new com/umeng/commonsdk/utils/JSONArraySortUtil
      // 133: astore 10
      // 135: aload 6
      // 137: astore 4
      // 139: aload 10
      // 13b: invokespecial com/umeng/commonsdk/utils/JSONArraySortUtil.<init> ()V
      // 13e: aload 6
      // 140: astore 4
      // 142: aload 10
      // 144: ldc_w "page_start"
      // 147: invokevirtual com/umeng/commonsdk/utils/JSONArraySortUtil.setCompareKey (Ljava/lang/String;)V
      // 14a: aload 6
      // 14c: astore 4
      // 14e: aload 9
      // 150: aload 10
      // 152: invokestatic java/util/Collections.sort (Ljava/util/List;Ljava/util/Comparator;)V
      // 155: aload 6
      // 157: astore 4
      // 159: new org/json/JSONArray
      // 15c: astore 10
      // 15e: aload 6
      // 160: astore 4
      // 162: aload 10
      // 164: invokespecial org/json/JSONArray.<init> ()V
      // 167: aload 6
      // 169: astore 4
      // 16b: aload 9
      // 16d: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 172: astore 9
      // 174: aload 6
      // 176: astore 4
      // 178: aload 9
      // 17a: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 17f: ifeq 199
      // 182: aload 6
      // 184: astore 4
      // 186: aload 10
      // 188: aload 9
      // 18a: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 18f: checkcast org/json/JSONObject
      // 192: invokevirtual org/json/JSONArray.put (Ljava/lang/Object;)Lorg/json/JSONArray;
      // 195: pop
      // 196: goto 174
      // 199: aload 6
      // 19b: astore 4
      // 19d: aload 8
      // 19f: ldc_w "pages"
      // 1a2: aload 10
      // 1a4: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 1a7: pop
      // 1a8: aload 6
      // 1aa: astore 4
      // 1ac: aload 8
      // 1ae: ldc_w "autopages"
      // 1b1: invokevirtual org/json/JSONObject.remove (Ljava/lang/String;)Ljava/lang/Object;
      // 1b4: pop
      // 1b5: aload 6
      // 1b7: astore 4
      // 1b9: aload 8
      // 1bb: ldc_w "pages"
      // 1be: invokevirtual org/json/JSONObject.has (Ljava/lang/String;)Z
      // 1c1: istore 1
      // 1c2: iload 1
      // 1c3: ifeq 24d
      // 1c6: aload 6
      // 1c8: astore 4
      // 1ca: aload 8
      // 1cc: ldc_w "pages"
      // 1cf: invokevirtual org/json/JSONObject.optJSONArray (Ljava/lang/String;)Lorg/json/JSONArray;
      // 1d2: astore 9
      // 1d4: bipush 0
      // 1d5: istore 3
      // 1d6: aload 6
      // 1d8: astore 4
      // 1da: iload 3
      // 1db: aload 9
      // 1dd: invokevirtual org/json/JSONArray.length ()I
      // 1e0: if_icmpge 229
      // 1e3: aload 6
      // 1e5: astore 4
      // 1e7: aload 9
      // 1e9: iload 3
      // 1ea: invokevirtual org/json/JSONArray.getJSONObject (I)Lorg/json/JSONObject;
      // 1ed: astore 10
      // 1ef: aload 6
      // 1f1: astore 4
      // 1f3: aload 10
      // 1f5: ldc_w "page_start"
      // 1f8: invokevirtual org/json/JSONObject.has (Ljava/lang/String;)Z
      // 1fb: ifeq 223
      // 1fe: aload 6
      // 200: astore 4
      // 202: aload 10
      // 204: ldc_w "ts"
      // 207: aload 10
      // 209: ldc_w "page_start"
      // 20c: invokevirtual org/json/JSONObject.getLong (Ljava/lang/String;)J
      // 20f: invokevirtual org/json/JSONObject.put (Ljava/lang/String;J)Lorg/json/JSONObject;
      // 212: pop
      // 213: aload 6
      // 215: astore 4
      // 217: aload 10
      // 219: ldc_w "page_start"
      // 21c: invokevirtual org/json/JSONObject.remove (Ljava/lang/String;)Ljava/lang/Object;
      // 21f: pop
      // 220: goto 223
      // 223: iinc 3 1
      // 226: goto 1d6
      // 229: aload 6
      // 22b: astore 4
      // 22d: aload 8
      // 22f: ldc_w "pages"
      // 232: aload 9
      // 234: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 237: pop
      // 238: aload 6
      // 23a: astore 4
      // 23c: aload 8
      // 23e: ldc_w "$page_num"
      // 241: aload 9
      // 243: invokevirtual org/json/JSONArray.length ()I
      // 246: invokevirtual org/json/JSONObject.put (Ljava/lang/String;I)Lorg/json/JSONObject;
      // 249: pop
      // 24a: goto 25b
      // 24d: aload 6
      // 24f: astore 4
      // 251: aload 8
      // 253: ldc_w "$page_num"
      // 256: bipush 0
      // 257: invokevirtual org/json/JSONObject.put (Ljava/lang/String;I)Lorg/json/JSONObject;
      // 25a: pop
      // 25b: aload 6
      // 25d: astore 4
      // 25f: aload 7
      // 261: aload 8
      // 263: invokevirtual org/json/JSONArray.put (Ljava/lang/Object;)Lorg/json/JSONArray;
      // 266: pop
      // 267: iinc 2 1
      // 26a: goto 05e
      // 26d: aload 6
      // 26f: astore 4
      // 271: aload 6
      // 273: ldc_w "sessions"
      // 276: aload 7
      // 278: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 27b: pop
      // 27c: aload 6
      // 27e: astore 5
      // 280: goto 29c
      // 283: astore 5
      // 285: aload 6
      // 287: astore 4
      // 289: ldc_w "merge pages error"
      // 28c: invokestatic com/umeng/commonsdk/statistics/common/MLog.e (Ljava/lang/String;)V
      // 28f: aload 6
      // 291: astore 4
      // 293: aload 5
      // 295: invokevirtual java/lang/Exception.printStackTrace ()V
      // 298: aload 6
      // 29a: astore 5
      // 29c: aload 5
      // 29e: astore 4
      // 2a0: getstatic com/umeng/analytics/pro/o.a Landroid/content/Context;
      // 2a3: invokestatic com/umeng/commonsdk/statistics/internal/PreferenceWrapper.getDefault (Landroid/content/Context;)Landroid/content/SharedPreferences;
      // 2a6: astore 6
      // 2a8: aload 6
      // 2aa: ifnull 2db
      // 2ad: aload 5
      // 2af: astore 4
      // 2b1: aload 6
      // 2b3: ldc_w "userlevel"
      // 2b6: ldc_w ""
      // 2b9: invokeinterface android/content/SharedPreferences.getString (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; 3
      // 2be: astore 6
      // 2c0: aload 5
      // 2c2: astore 4
      // 2c4: aload 6
      // 2c6: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 2c9: ifne 2db
      // 2cc: aload 5
      // 2ce: astore 4
      // 2d0: aload 5
      // 2d2: ldc_w "userlevel"
      // 2d5: aload 6
      // 2d7: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 2da: pop
      // 2db: aload 5
      // 2dd: astore 4
      // 2df: getstatic com/umeng/analytics/pro/o.a Landroid/content/Context;
      // 2e2: invokestatic com/umeng/analytics/c.a (Landroid/content/Context;)[Ljava/lang/String;
      // 2e5: astore 7
      // 2e7: aload 7
      // 2e9: ifnull 357
      // 2ec: aload 5
      // 2ee: astore 4
      // 2f0: aload 7
      // 2f2: bipush 0
      // 2f3: aaload
      // 2f4: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 2f7: ifne 357
      // 2fa: aload 5
      // 2fc: astore 4
      // 2fe: aload 7
      // 300: bipush 1
      // 301: aaload
      // 302: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 305: ifne 357
      // 308: aload 5
      // 30a: astore 4
      // 30c: new org/json/JSONObject
      // 30f: astore 6
      // 311: aload 5
      // 313: astore 4
      // 315: aload 6
      // 317: invokespecial org/json/JSONObject.<init> ()V
      // 31a: aload 5
      // 31c: astore 4
      // 31e: aload 6
      // 320: ldc_w "provider"
      // 323: aload 7
      // 325: bipush 0
      // 326: aaload
      // 327: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 32a: pop
      // 32b: aload 5
      // 32d: astore 4
      // 32f: aload 6
      // 331: ldc_w "puid"
      // 334: aload 7
      // 336: bipush 1
      // 337: aaload
      // 338: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 33b: pop
      // 33c: aload 5
      // 33e: astore 4
      // 340: aload 6
      // 342: invokevirtual org/json/JSONObject.length ()I
      // 345: ifle 357
      // 348: aload 5
      // 34a: astore 4
      // 34c: aload 5
      // 34e: ldc_w "active_user"
      // 351: aload 6
      // 353: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 356: pop
      // 357: aload 5
      // 359: astore 4
      // 35b: getstatic com/umeng/analytics/pro/o.a Landroid/content/Context;
      // 35e: invokestatic com/umeng/commonsdk/statistics/noise/ABTest.getService (Landroid/content/Context;)Lcom/umeng/commonsdk/statistics/noise/ABTest;
      // 361: invokevirtual com/umeng/commonsdk/statistics/noise/ABTest.isInTest ()Z
      // 364: ifeq 3a4
      // 367: aload 5
      // 369: astore 4
      // 36b: new org/json/JSONObject
      // 36e: astore 6
      // 370: aload 5
      // 372: astore 4
      // 374: aload 6
      // 376: invokespecial org/json/JSONObject.<init> ()V
      // 379: aload 5
      // 37b: astore 4
      // 37d: aload 6
      // 37f: getstatic com/umeng/analytics/pro/o.a Landroid/content/Context;
      // 382: invokestatic com/umeng/commonsdk/statistics/noise/ABTest.getService (Landroid/content/Context;)Lcom/umeng/commonsdk/statistics/noise/ABTest;
      // 385: invokevirtual com/umeng/commonsdk/statistics/noise/ABTest.getTestName ()Ljava/lang/String;
      // 388: getstatic com/umeng/analytics/pro/o.a Landroid/content/Context;
      // 38b: invokestatic com/umeng/commonsdk/statistics/noise/ABTest.getService (Landroid/content/Context;)Lcom/umeng/commonsdk/statistics/noise/ABTest;
      // 38e: invokevirtual com/umeng/commonsdk/statistics/noise/ABTest.getGroupInfo ()Ljava/lang/String;
      // 391: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 394: pop
      // 395: aload 5
      // 397: astore 4
      // 399: aload 5
      // 39b: ldc_w "group_info"
      // 39e: aload 6
      // 3a0: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 3a3: pop
      // 3a4: aload 5
      // 3a6: astore 4
      // 3a8: invokestatic com/umeng/analytics/pro/r.a ()Lcom/umeng/analytics/pro/r;
      // 3ab: aload 5
      // 3ad: getstatic com/umeng/analytics/pro/o.a Landroid/content/Context;
      // 3b0: invokevirtual com/umeng/analytics/pro/r.a (Lorg/json/JSONObject;Landroid/content/Context;)V
      // 3b3: aload 5
      // 3b5: astore 4
      // 3b7: aload 4
      // 3b9: areturn
      // 3ba: astore 5
      // 3bc: goto 3b7
   }

   public void b() {
   }

   public void b(Context var1) {
      try {
         com.umeng.analytics.pro.i.a(var1).d();
         this.q();
      } finally {
         return;
      }
   }

   public void b(Object var1) {
      if (var1 != null) {
         try {
            var1 = var1;
            if (var1.length() > 0) {
               if (var1.has("exception")) {
                  if (101 != var1.getInt("exception")) {
                     this.f(var1);
                  }
               } else {
                  this.f(var1);
               }
            }
         } finally {
            return;
         }
      }
   }

   public void c() {
      this.b(a);
      this.d();
      this.a(true);
   }

   public void c(Object var1) {
      this.b(a);
      this.d();
      if (this.d(false)) {
         this.j();
      }
   }

   public void d() {
      try {
         if (this.g.length() > 0) {
            UMRTLog.i("MobclickRT", "--->>>*** flushMemoryData: 事件落库。");
            com.umeng.analytics.pro.i.a(a).a(this.g);
            JSONArray var1 = new JSONArray();
            this.g = var1;
         }

         PreferenceWrapper.getDefault(a).edit().putLong("thtstart", this.k).putInt("gkvc", this.i).putInt("ekvc", this.j).commit();
      } finally {
         return;
      }
   }

   public void d(Object var1) {
      this.r();
      this.m();
      this.n();
      this.a(true);
   }

   public void e() {
      if (this.d(false)) {
         this.j();
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public long f() {
      long var3 = 0L;

      Context var7;
      try {
         var7 = a;
      } catch (Throwable var37) {
         boolean var10001 = false;
         return var3;
      }

      long var1 = var3;
      if (var7 != null) {
         try {
            var39 = PreferenceWrapper.getDefault(var7);
         } catch (Throwable var36) {
            boolean var40 = false;
            return var3;
         }

         var1 = var3;
         if (var39 != null) {
            long var5;
            try {
               var5 = var39.getLong("first_activate_time", 0L);
            } catch (Throwable var35) {
               boolean var41 = false;
               return var3;
            }

            label203:
            if (var5 == 0L) {
               try {
                  var3 = System.currentTimeMillis();
               } finally {
                  break label203;
               }

               try {
                  var39.edit().putLong("first_activate_time", var3).commit();
               } catch (Throwable var33) {
                  boolean var42 = false;
                  return var3;
               }

               return var3;
            }

            var1 = var5;
         }
      }

      return var1;
   }

   public static class a {
      public static final int A = 8211;
      public static final int B = 8212;
      public static final int C = 8213;
      public static final int D = 8214;
      public static final int E = 8215;
      public static final int a = 4097;
      public static final int b = 4098;
      public static final int c = 4099;
      public static final int d = 4100;
      public static final int e = 4101;
      public static final int f = 4102;
      public static final int g = 4103;
      public static final int h = 4104;
      public static final int i = 4105;
      public static final int j = 4106;
      public static final int k = 4352;
      public static final int l = 4353;
      public static final int m = 4354;
      public static final int n = 4355;
      public static final int o = 4356;
      public static final int p = 8193;
      public static final int q = 8194;
      public static final int r = 8195;
      public static final int s = 8196;
      public static final int t = 8197;
      public static final int u = 8199;
      public static final int v = 8200;
      public static final int w = 8201;
      public static final int x = 8208;
      public static final int y = 8209;
      public static final int z = 8210;
   }

   private static class b {
      private static final o a = new o();
   }

   public static class c {
      private ReportPolicy.ReportStrategy a = null;
      private int b = -1;
      private int c = -1;
      private int d = -1;
      private int e = -1;
      private ABTest f = null;

      public c() {
         this.f = ABTest.getService(com.umeng.analytics.pro.o.a);
      }

      private ReportPolicy.ReportStrategy b(int var1, int var2) {
         Object var3;
         if (var1 != 0) {
            if (var1 != 1) {
               if (var1 != 4) {
                  if (var1 != 5) {
                     if (var1 != 6) {
                        if (var1 != 8) {
                           if (var1 != 11) {
                              var3 = this.a;
                              if (!(var3 instanceof ReportPolicy.ReportAtLaunch)) {
                                 var3 = new ReportPolicy.ReportAtLaunch();
                              }
                           } else {
                              var3 = this.a;
                              if (var3 instanceof ReportPolicy.ReportQuasiRealtime) {
                                 ((ReportPolicy.ReportQuasiRealtime)var3).setReportInterval((long)var2);
                              } else {
                                 var3 = new ReportPolicy.ReportQuasiRealtime();
                                 ((ReportPolicy.ReportQuasiRealtime)var3).setReportInterval((long)var2);
                              }
                           }
                        } else {
                           var3 = this.a;
                           if (!(var3 instanceof ReportPolicy.SmartPolicy)) {
                              var3 = new ReportPolicy.SmartPolicy(StatTracer.getInstance(com.umeng.analytics.pro.o.a));
                           }
                        }
                     } else {
                        var3 = this.a;
                        if (var3 instanceof ReportPolicy.ReportByInterval) {
                           ((ReportPolicy.ReportByInterval)var3).setReportInterval((long)var2);
                        } else {
                           var3 = new ReportPolicy.ReportByInterval(StatTracer.getInstance(com.umeng.analytics.pro.o.a), (long)var2);
                        }
                     }
                  } else {
                     var3 = this.a;
                     if (!(var3 instanceof ReportPolicy.ReportWifiOnly)) {
                        var3 = new ReportPolicy.ReportWifiOnly(com.umeng.analytics.pro.o.a);
                     }
                  }
               } else {
                  var3 = this.a;
                  if (!(var3 instanceof ReportPolicy.ReportDaily)) {
                     var3 = new ReportPolicy.ReportDaily(StatTracer.getInstance(com.umeng.analytics.pro.o.a));
                  }
               }
            } else {
               var3 = this.a;
               if (!(var3 instanceof ReportPolicy.ReportAtLaunch)) {
                  var3 = new ReportPolicy.ReportAtLaunch();
               }
            }
         } else {
            var3 = this.a;
            if (!(var3 instanceof ReportPolicy.ReportRealtime)) {
               var3 = new ReportPolicy.ReportRealtime();
            }
         }

         return (ReportPolicy.ReportStrategy)var3;
      }

      public int a(int var1) {
         int var2 = Integer.valueOf(UMEnvelopeBuild.imprintProperty(com.umeng.analytics.pro.o.a, "test_report_interval", "-1"));
         return var2 != -1 && var2 >= 90 && var2 <= 86400 ? var2 * 1000 : var1;
      }

      public void a() {
         try {
            int[] var1 = this.a(-1, -1);
            this.b = var1[0];
            this.c = var1[1];
         } finally {
            return;
         }
      }

      public int[] a(int var1, int var2) {
         int var4 = Integer.valueOf(UMEnvelopeBuild.imprintProperty(com.umeng.analytics.pro.o.a, "report_policy", "-1"));
         int var3 = Integer.valueOf(UMEnvelopeBuild.imprintProperty(com.umeng.analytics.pro.o.a, "report_interval", "-1"));
         if (var4 == -1 || !ReportPolicy.isValid(var4)) {
            return new int[]{var1, var2};
         } else if (6 == var4) {
            if (var3 != -1 && var3 >= 90 && var3 <= 86400) {
               return new int[]{var4, var3 * 1000};
            } else {
               byte var6 = 90;
               return new int[]{var4, var6 * 1000};
            }
         } else if (11 != var4) {
            return new int[]{var1, var2};
         } else if (var3 != -1 && var3 >= 15 && var3 <= 3600) {
            return new int[]{var4, var3 * 1000};
         } else {
            byte var5 = 15;
            return new int[]{var4, var5 * 1000};
         }
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      protected void b() {
         Defcon var7 = Defcon.getService(com.umeng.analytics.pro.o.a);
         if (var7.isOpen()) {
            ReportPolicy.ReportStrategy var8 = this.a;
            boolean var1;
            if (var8 instanceof ReportPolicy.DefconPolicy && var8.isValid()) {
               var1 = true;
            } else {
               var1 = false;
            }

            if (var1) {
               var7 = this.a;
            } else {
               var7 = new ReportPolicy.DefconPolicy(StatTracer.getInstance(com.umeng.analytics.pro.o.a), var7);
            }

            this.a = var7;
         } else {
            boolean var65;
            if (Integer.valueOf(UMEnvelopeBuild.imprintProperty(com.umeng.analytics.pro.o.a, "integrated_test", "-1")) == 1) {
               var65 = 1;
            } else {
               var65 = 0;
            }

            if (UMConfigure.isDebugLog() && var65 && !MLog.DEBUG) {
               UMLog.mutlInfo(com.umeng.analytics.pro.j.K, 3, "\\|", null, null);
            }

            if (MLog.DEBUG && var65) {
               this.a = new ReportPolicy.DebugPolicy(StatTracer.getInstance(com.umeng.analytics.pro.o.a));
            } else if (this.f.isInTest() && "RPT".equals(this.f.getTestName())) {
               if (this.f.getTestPolicy() == 6) {
                  boolean var67;
                  if (Integer.valueOf(UMEnvelopeBuild.imprintProperty(com.umeng.analytics.pro.o.a, "test_report_interval", "-1")) != -1) {
                     var67 = true;
                  } else {
                     var67 = false;
                  }

                  if (var67) {
                     var65 = this.a(90000);
                  } else {
                     var65 = this.c;
                     if (var65 <= 0) {
                        var65 = this.e;
                     }
                  }
               } else {
                  var65 = 0;
               }

               this.a = this.b(this.f.getTestPolicy(), var65);
            } else {
               var65 = this.d;
               int var2 = this.e;
               int var3 = this.b;
               if (var3 != -1) {
                  var2 = this.c;
                  var65 = var3;
               }

               this.a = this.b(var65, var2);
            }
         }

         if (UMConfigure.isDebugLog()) {
            boolean var6;
            try {
               var73 = this.a;
               var6 = var73 instanceof ReportPolicy.ReportAtLaunch;
            } catch (Throwable var63) {
               boolean var10001 = false;
               return;
            }

            if (var6) {
               try {
                  UMLog.mutlInfo(com.umeng.analytics.pro.j.I, 3, "", null, null);
               } catch (Throwable var58) {
                  boolean var80 = false;
                  return;
               }
            } else {
               try {
                  var6 = var73 instanceof ReportPolicy.ReportByInterval;
               } catch (Throwable var62) {
                  boolean var75 = false;
                  return;
               }

               if (var6) {
                  try {
                     long var69 = ((ReportPolicy.ReportByInterval)var73).getReportInterval() / 1000L;
                     UMLog.mutlInfo(com.umeng.analytics.pro.j.J, 3, "", new String[]{"@"}, new String[]{String.valueOf(var69)});
                  } catch (Throwable var59) {
                     boolean var79 = false;
                     return;
                  }
               } else {
                  try {
                     if (var73 instanceof ReportPolicy.DebugPolicy) {
                        UMLog.mutlInfo(com.umeng.analytics.pro.j.L, 3, "", null, null);
                        return;
                     }
                  } catch (Throwable var61) {
                     boolean var76 = false;
                     return;
                  }

                  try {
                     if (var73 instanceof ReportPolicy.ReportQuasiRealtime) {
                        long var4 = ((ReportPolicy.ReportQuasiRealtime)var73).getReportInterval() / 1000L;
                        UMLog var74 = UMConfigure.umDebugLog;
                        UMLog.mutlInfo(com.umeng.analytics.pro.j.M, 3, "", new String[]{"@"}, new String[]{String.valueOf(var4)});
                        return;
                     }
                  } catch (Throwable var64) {
                     boolean var77 = false;
                     return;
                  }

                  try {
                     var6 = var73 instanceof ReportPolicy.DefconPolicy;
                  } catch (Throwable var60) {
                     boolean var78 = false;
                     return;
                  }
               }
            }
         }
      }

      public ReportPolicy.ReportStrategy c() {
         this.b();
         return this.a;
      }
   }

   public static class d {
      private Map<String, Object> a = null;
      private String b = null;
      private String c = null;
      private long d = 0L;

      private d() {
      }

      public d(String var1, Map<String, Object> var2, String var3, long var4) {
         this.a = var2;
         this.b = var1;
         this.d = var4;
         this.c = var3;
      }

      public Map<String, Object> a() {
         return this.a;
      }

      public String b() {
         return this.c;
      }

      public String c() {
         return this.b;
      }

      public long d() {
         return this.d;
      }
   }
}
