package com.umeng.analytics.pro;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.SharedPreferences.Editor;
import android.text.TextUtils;
import com.umeng.analytics.AnalyticsConfig;
import com.umeng.analytics.CoreProtocol;
import com.umeng.analytics.process.UMProcessDBDatasSender;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import com.umeng.commonsdk.statistics.common.MLog;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import com.umeng.commonsdk.utils.UMUtils;
import java.lang.reflect.Method;
import org.json.JSONObject;

public class u implements y.a {
   public static final String a = "session_start_time";
   public static final String b = "session_end_time";
   public static final String c = "session_id";
   public static final String d = "pre_session_id";
   public static final String e = "a_start_time";
   public static final String f = "a_end_time";
   public static final String g = "fg_count";
   private static String h;
   private static Context i;
   private static boolean j;
   private static long k;
   private static boolean l;
   private static long m;

   private u() {
      y.a().a(this);
   }

   public static long a(Context var0) {
      long var1 = 0L;

      long var3;
      try {
         var3 = PreferenceWrapper.getDefault(var0).getLong("fg_count", 0L);
      } finally {
         return var1;
      }

      return var3;
   }

   public static u a() {
      return u.a.a;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private void a(Context var1, String var2, long var3, long var5, long var7) {
      if (TextUtils.isEmpty(h)) {
         h = y.a().a(i);
      }

      if (!TextUtils.isEmpty(var2) && !var2.equals(h)) {
         label67: {
            JSONObject var9;
            JSONObject var10;
            try {
               var9 = new JSONObject();
               var9.put("__f", var5);
               var9.put("__g", var7);
               var10 = com.umeng.analytics.b.a().b();
            } catch (Exception var16) {
               boolean var10001 = false;
               break label67;
            }

            if (var10 != null) {
               try {
                  if (var10.length() > 0) {
                     var9.put("__sp", var10);
                  }
               } catch (Exception var15) {
                  boolean var20 = false;
                  break label67;
               }
            }

            try {
               var10 = com.umeng.analytics.b.a().c();
            } catch (Exception var14) {
               boolean var21 = false;
               break label67;
            }

            if (var10 != null) {
               try {
                  if (var10.length() > 0) {
                     var9.put("__pp", var10);
                  }
               } catch (Exception var13) {
                  boolean var22 = false;
                  break label67;
               }
            }

            try {
               com.umeng.analytics.pro.i.a(var1).a(h, var9, i.a.d);
            } catch (Exception var12) {
               boolean var23 = false;
            }
         }

         try {
            JSONObject var18 = new JSONObject();
            var18.put("__e", var3);
            com.umeng.analytics.pro.i.a(var1).a(var2, var18, i.a.c);
            if (FieldManager.allow("header_foreground_count")) {
               m = var7;
               this.d(var1);
               var1 = i;
               UMWorkDispatch.sendEventEx(var1, 8213, CoreProtocol.getInstance(var1), null, 0L);
            }
         } catch (Exception var11) {
         }

         h = var2;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void a(String var1, long var2) {
      SharedPreferences var7 = PreferenceWrapper.getDefault(i);
      if (var7 != null) {
         long var5 = var7.getLong("session_end_time", 0L);

         double[] var8;
         try {
            var54 = new JSONObject();
            var54.put("__ii", var1);
            var54.put("__e", var2);
            var54.put("__f", var5);
            var8 = AnalyticsConfig.getLocation();
         } catch (Throwable var51) {
            boolean var10001 = false;
            return;
         }

         if (var8 != null) {
            try {
               JSONObject var9 = new JSONObject();
               var9.put("lat", var8[0]);
               var9.put("lng", var8[1]);
               var9.put("ts", System.currentTimeMillis());
               var54.put("__d", var9);
            } catch (Throwable var50) {
               boolean var59 = false;
               return;
            }
         }

         int var4;
         Method var58;
         try {
            Class var57 = Class.forName("android.net.TrafficStats");
            var55 = var57.getMethod("getUidRxBytes", int.class);
            var58 = var57.getMethod("getUidTxBytes", int.class);
            var4 = i.getApplicationInfo().uid;
         } catch (Throwable var49) {
            boolean var60 = false;
            return;
         }

         if (var4 != -1) {
            try {
               var2 = (Long)var55.invoke(null, var4);
               var5 = (Long)var58.invoke(null, var4);
            } catch (Throwable var48) {
               boolean var61 = false;
               return;
            }

            if (var2 > 0L && var5 > 0L) {
               try {
                  JSONObject var56 = new JSONObject();
                  var56.put("download_traffic", var2);
                  var56.put("upload_traffic", var5);
                  var54.put("__c", var56);
               } catch (Throwable var47) {
                  boolean var62 = false;
                  return;
               }
            }

            try {
               com.umeng.analytics.pro.i.a(i).a(var1, var54, i.a.e);
               v.a(i);
               com.umeng.analytics.pro.l.c(i);
            } catch (Throwable var46) {
               boolean var63 = false;
               return;
            }
         }
      }
   }

   public static void b(Context var0) {
      SharedPreferences var3 = PreferenceWrapper.getDefault(i);
      if (var3 != null) {
         long var1 = var3.getLong("fg_count", 0L);
         Editor var4 = var3.edit();
         if (var4 != null) {
            var4.putLong("fg_count", var1 + 1L);
            var4.commit();
         }
      }
   }

   private void d(Context var1) {
      try {
         Editor var4 = PreferenceWrapper.getDefault(var1).edit();
         var4.putLong("fg_count", 0L);
         var4.commit();
      } finally {
         return;
      }
   }

   private String e(Context var1) {
      if (i == null && var1 != null) {
         i = var1.getApplicationContext();
      }

      String var2 = y.a().d(i);

      try {
         this.f(var1);
         o.a(i).d(null);
      } finally {
         return var2;
      }

      return var2;
   }

   private void f(Context var1) {
      o.a(var1).b(var1);
      o.a(var1).d();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public String a(Context var1, long var2, boolean var4) {
      String var5 = y.a().b(var1);
      StringBuilder var6 = new StringBuilder();
      var6.append("--->>> onInstantSessionInternal: current session id = ");
      var6.append(var5);
      UMRTLog.i("MobclickRT", var6.toString());
      if (TextUtils.isEmpty(var5)) {
         return null;
      } else {
         JSONObject var7;
         try {
            var38 = new JSONObject();
            var38.put("__e", var2);
            var7 = com.umeng.analytics.b.a().b();
         } catch (Throwable var37) {
            boolean var10001 = false;
            return var5;
         }

         if (var7 != null) {
            try {
               if (var7.length() > 0) {
                  var38.put("__sp", var7);
               }
            } catch (Throwable var36) {
               boolean var40 = false;
               return var5;
            }
         }

         try {
            var7 = com.umeng.analytics.b.a().c();
         } catch (Throwable var35) {
            boolean var41 = false;
            return var5;
         }

         if (var7 != null) {
            try {
               if (var7.length() > 0) {
                  var38.put("__pp", var7);
               }
            } catch (Throwable var34) {
               boolean var42 = false;
               return var5;
            }
         }

         try {
            com.umeng.analytics.pro.i.a(var1).a(var5, var38, i.a.f);
            o.a(var1).a(var38, var4);
         } catch (Throwable var33) {
            boolean var43 = false;
            return var5;
         }

         return var5;
      }
   }

   public void a(Context var1, long var2) {
      SharedPreferences var4 = PreferenceWrapper.getDefault(i);
      if (var4 != null) {
         Editor var5 = var4.edit();
         if (var5 != null) {
            var5.putLong("session_start_time", var2);
            var5.commit();
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void a(Context var1, Object var2) {
      label995: {
         try {
            if (i != null) {
               break label995;
            }
         } catch (Throwable var167) {
            boolean var10001 = false;
            return;
         }

         if (var1 != null) {
            try {
               i = var1.getApplicationContext();
            } catch (Throwable var166) {
               boolean var176 = false;
               return;
            }
         }
      }

      long var5;
      SharedPreferences var9;
      try {
         var5 = (Long)var2;
         var9 = PreferenceWrapper.getDefault(i);
      } catch (Throwable var165) {
         boolean var177 = false;
         return;
      }

      if (var9 != null) {
         try {
            var2 = var9.edit();
         } catch (Throwable var164) {
            boolean var178 = false;
            return;
         }

         if (var2 != null) {
            boolean var4;
            String var7;
            String var8;
            try {
               var7 = var9.getString("versionname", "");
               var8 = UMUtils.getAppVersionName(i);
               var4 = TextUtils.isEmpty(var7);
            } catch (Throwable var163) {
               boolean var179 = false;
               return;
            }

            label1002: {
               if (var4) {
                  try {
                     var2.putInt("versioncode", Integer.parseInt(UMUtils.getAppVersionCode(var1)));
                     var2.putString("versionname", var8);
                     var2.commit();
                  } catch (Throwable var161) {
                     boolean var180 = false;
                     return;
                  }
               } else {
                  try {
                     if (!var7.equals(var8)) {
                        StringBuilder var10 = new StringBuilder();
                        var10.append("--->>> onStartSessionInternal: upgrade version: ");
                        var10.append(var7);
                        var10.append("-> ");
                        var10.append(var8);
                        UMRTLog.i("MobclickRT", var10.toString());
                        int var3 = var9.getInt("versioncode", 0);
                        String var175 = var9.getString("pre_date", "");
                        String var11 = var9.getString("pre_version", "");
                        String var174 = var9.getString("versionname", "");
                        var2.putInt("versioncode", Integer.parseInt(UMUtils.getAppVersionCode(var1)));
                        var2.putString("versionname", var8);
                        var2.putString("vers_date", var175);
                        var2.putString("vers_pre_version", var11);
                        var2.putString("cur_version", var174);
                        var2.putInt("vers_code", var3);
                        var2.putString("vers_name", var7);
                        var2.commit();
                        if (l) {
                           l = false;
                        }
                        break label1002;
                     }
                  } catch (Throwable var162) {
                     boolean var181 = false;
                     return;
                  }
               }

               label1003: {
                  try {
                     if (j) {
                        j = false;
                        if (l) {
                           l = false;
                        }
                        break label1003;
                     }
                  } catch (Throwable var160) {
                     boolean var182 = false;
                     return;
                  }

                  try {
                     h = var9.getString("session_id", null);
                     var2.putLong("a_start_time", var5);
                     var2.putLong("a_end_time", 0L);
                     var2.commit();
                     StringBuilder var171 = new StringBuilder();
                     var171.append("延续上一个会话: ");
                     var171.append(h);
                     MLog.d(var171.toString());
                     StringBuilder var172 = new StringBuilder();
                     var172.append("Extend current session: ");
                     var172.append(h);
                     UMRTLog.i("MobclickRT", var172.toString());
                     if (l) {
                        l = false;
                        if (FieldManager.allow("header_foreground_count")) {
                           Context var173 = i;
                           UMWorkDispatch.sendEventEx(var173, 8213, CoreProtocol.getInstance(var173), null, 0L);
                        }
                     }
                  } catch (Throwable var159) {
                     boolean var183 = false;
                     return;
                  }

                  try {
                     this.f(var1);
                     o.a(i).a(false);
                     return;
                  } catch (Throwable var158) {
                     boolean var184 = false;
                     return;
                  }
               }

               try {
                  h = this.e(var1);
                  StringBuilder var168 = new StringBuilder();
                  var168.append("创建新会话: ");
                  var168.append(h);
                  MLog.d(var168.toString());
                  StringBuilder var169 = new StringBuilder();
                  var169.append("mSessionChanged flag has been set, Start new session: ");
                  var169.append(h);
                  UMRTLog.i("MobclickRT", var169.toString());
                  return;
               } catch (Throwable var157) {
                  boolean var185 = false;
                  return;
               }
            }

            try {
               if (j) {
                  j = false;
                  this.b(i, var5, true);
                  this.b(i, var5);
               }
            } catch (Throwable var156) {
               boolean var186 = false;
               return;
            }
         }
      }
   }

   @Override
   public void a(String var1, long var2, long var4, long var6) {
      if (!TextUtils.isEmpty(var1)) {
         this.a(var1, var2);
      }
   }

   @Override
   public void a(String var1, String var2, long var3, long var5, long var7) {
      this.a(i, var2, var3, var5, var7);
      UMRTLog.i("MobclickRT", "saveSessionToDB: complete");
      if (AnalyticsConstants.SUB_PROCESS_EVENT) {
         Context var9 = i;
         UMWorkDispatch.sendEvent(var9, 36945, UMProcessDBDatasSender.getInstance(var9), System.currentTimeMillis());
      }
   }

   public String b() {
      return h;
   }

   public void b(Context var1, long var2) {
      if (PreferenceWrapper.getDefault(var1) != null) {
         try {
            o.a(i).c(null);
         } finally {
            return;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void b(Context var1, Object var2) {
      try {
         if (i == null) {
            i = UMGlobalContext.getAppContext(var1);
         }
      } catch (Throwable var95) {
         boolean var10001 = false;
         return;
      }

      long var3;
      if (var2 == null) {
         try {
            var3 = System.currentTimeMillis();
         } catch (Throwable var94) {
            boolean var103 = false;
            return;
         }
      } else {
         try {
            var3 = (Long)var2;
         } catch (Throwable var93) {
            boolean var104 = false;
            return;
         }
      }

      try {
         var2 = PreferenceWrapper.getDefault(i);
      } catch (Throwable var92) {
         boolean var105 = false;
         return;
      }

      if (var2 != null) {
         String var6;
         try {
            k = var2.getLong("a_end_time", 0L);
            StringBuilder var97 = new StringBuilder();
            var97.append("------>>> lastActivityEndTime: ");
            var97.append(k);
            UMRTLog.i("MobclickRT", var97.toString());
            var98 = var2.getString("versionname", "");
            var6 = UMUtils.getAppVersionName(i);
            var2 = var2.edit();
         } catch (Throwable var91) {
            boolean var106 = false;
            return;
         }

         if (var2 != null) {
            boolean var5;
            try {
               var5 = TextUtils.isEmpty(var98);
            } catch (Throwable var90) {
               boolean var107 = false;
               return;
            }

            if (!var5) {
               try {
                  if (!var98.equals(var6)) {
                     UMRTLog.i("MobclickRT", "--->>> requestNewInstantSessionIf: version upgrade");
                     var2.putLong("session_start_time", var3);
                     var2.commit();
                     o.a(i).a(null, true);
                     String var102 = y.a().c(i);
                     StringBuilder var99 = new StringBuilder();
                     var99.append("--->>> force generate new session: session id = ");
                     var99.append(var102);
                     UMRTLog.i("MobclickRT", var99.toString());
                     j = true;
                     this.a(i, var3, true);
                     return;
                  }
               } catch (Throwable var89) {
                  boolean var108 = false;
                  return;
               }
            }

            try {
               if (y.a().e(i)) {
                  UMRTLog.i("MobclickRT", "--->>> More then 30 sec from last session.");
                  j = true;
                  var2.putLong("session_start_time", var3);
                  var2.commit();
                  this.a(i, var3, false);
                  return;
               }
            } catch (Throwable var96) {
               boolean var109 = false;
               return;
            }

            try {
               UMRTLog.i("MobclickRT", "--->>> less then 30 sec from last session, do nothing.");
               j = false;
            } catch (Throwable var88) {
               boolean var110 = false;
               return;
            }
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean b(Context var1, long var2, boolean var4) {
      boolean var11 = false;
      boolean var10 = false;

      SharedPreferences var13;
      try {
         var13 = PreferenceWrapper.getDefault(var1);
      } catch (Throwable var1496) {
         boolean var10001 = false;
         return var11;
      }

      if (var13 == null) {
         return false;
      } else {
         String var12;
         try {
            var12 = y.a().a(i);
         } catch (Throwable var1495) {
            boolean var1506 = false;
            return var11;
         }

         if (var12 == null) {
            return false;
         } else {
            long var7;
            try {
               var7 = var13.getLong("a_start_time", 0L);
            } catch (Throwable var1494) {
               boolean var1507 = false;
               return var11;
            }

            long var5;
            try {
               var5 = var13.getLong("a_end_time", 0L);
            } catch (Throwable var1493) {
               boolean var1508 = false;
               return var11;
            }

            boolean var9 = var10;
            if (var7 > 0L) {
               var9 = var10;
               if (var5 == 0L) {
                  var11 = true;
                  var10 = true;
                  if (var4) {
                     try {
                        var5 = k;
                     } catch (Throwable var1492) {
                        boolean var1509 = false;
                        return var11;
                     }

                     if (var5 == 0L) {
                        try {
                           var1501 = new StringBuilder;
                        } catch (Throwable var1491) {
                           boolean var1510 = false;
                           return var11;
                        }

                        try {
                           var1501./* $VF: Unable to resugar constructor */<init>();
                        } catch (Throwable var1490) {
                           boolean var1511 = false;
                           return var11;
                        }

                        try {
                           var1501.append("------>>> lastActivityEndTime = 0, In-app upgrade, use currentTime: = ");
                        } catch (Throwable var1489) {
                           boolean var1512 = false;
                           return var11;
                        }

                        try {
                           var1501.append(var2);
                        } catch (Throwable var1488) {
                           boolean var1513 = false;
                           return var11;
                        }

                        try {
                           UMRTLog.i("MobclickRT", var1501.toString());
                        } catch (Throwable var1487) {
                           boolean var1514 = false;
                           return var11;
                        }

                        var5 = var2;
                     } else {
                        try {
                           var1502 = new StringBuilder;
                        } catch (Throwable var1486) {
                           boolean var1515 = false;
                           return var11;
                        }

                        try {
                           var1502./* $VF: Unable to resugar constructor */<init>();
                        } catch (Throwable var1485) {
                           boolean var1516 = false;
                           return var11;
                        }

                        try {
                           var1502.append("------>>> lastActivityEndTime != 0, app upgrade, use lastActivityEndTime: = ");
                        } catch (Throwable var1484) {
                           boolean var1517 = false;
                           return var11;
                        }

                        try {
                           var1502.append(k);
                        } catch (Throwable var1483) {
                           boolean var1518 = false;
                           return var11;
                        }

                        try {
                           UMRTLog.i("MobclickRT", var1502.toString());
                        } catch (Throwable var1482) {
                           boolean var1519 = false;
                           return var11;
                        }
                     }

                     try {
                        this.c(i, var5);
                     } catch (Throwable var1481) {
                        boolean var1520 = false;
                        return var11;
                     }
                  } else {
                     try {
                        this.c(i, var2);
                     } catch (Throwable var1480) {
                        boolean var1521 = false;
                        return var11;
                     }

                     var5 = var2;
                  }

                  try {
                     var1503 = new JSONObject;
                  } catch (Throwable var1479) {
                     boolean var1522 = false;
                     return var11;
                  }

                  try {
                     var1503./* $VF: Unable to resugar constructor */<init>();
                  } catch (Throwable var1478) {
                     boolean var1523 = false;
                     return var11;
                  }

                  if (var4) {
                     try {
                        var1503.put("__f", var5);
                     } catch (Throwable var1477) {
                        boolean var1524 = false;
                        return var11;
                     }
                  } else {
                     try {
                        var1503.put("__f", var2);
                     } catch (Throwable var1476) {
                        boolean var1525 = false;
                        return var11;
                     }
                  }

                  JSONObject var14;
                  try {
                     var14 = com.umeng.analytics.b.a().b();
                  } catch (Throwable var1475) {
                     boolean var1526 = false;
                     return var11;
                  }

                  label6593:
                  if (var14 != null) {
                     try {
                        if (var14.length() <= 0) {
                           break label6593;
                        }
                     } catch (Throwable var1474) {
                        boolean var1527 = false;
                        return var11;
                     }

                     try {
                        var1503.put("__sp", var14);
                     } catch (Throwable var1473) {
                        boolean var1528 = false;
                        return var11;
                     }
                  }

                  try {
                     var14 = com.umeng.analytics.b.a().c();
                  } catch (Throwable var1472) {
                     boolean var1529 = false;
                     return var11;
                  }

                  label6579:
                  if (var14 != null) {
                     try {
                        if (var14.length() <= 0) {
                           break label6579;
                        }
                     } catch (Throwable var1471) {
                        boolean var1530 = false;
                        return var11;
                     }

                     try {
                        var1503.put("__pp", var14);
                     } catch (Throwable var1470) {
                        boolean var1531 = false;
                        return var11;
                     }
                  }

                  try {
                     var4 = FieldManager.allow("header_foreground_count");
                  } catch (Throwable var1469) {
                     boolean var1532 = false;
                     return var11;
                  }

                  if (var4) {
                     try {
                        var1505 = new StringBuilder;
                     } catch (Throwable var1468) {
                        boolean var1533 = false;
                        return var11;
                     }

                     try {
                        var1505./* $VF: Unable to resugar constructor */<init>();
                     } catch (Throwable var1467) {
                        boolean var1534 = false;
                        return var11;
                     }

                     try {
                        var1505.append("--->>>*** foregroundCount = ");
                     } catch (Throwable var1466) {
                        boolean var1535 = false;
                        return var11;
                     }

                     try {
                        var1505.append(m);
                     } catch (Throwable var1465) {
                        boolean var1536 = false;
                        return var11;
                     }

                     try {
                        UMRTLog.e("MobclickRT", var1505.toString());
                     } catch (Throwable var1464) {
                        boolean var1537 = false;
                        return var11;
                     }

                     try {
                        var1503.put("__g", m);
                     } catch (Throwable var1463) {
                        boolean var1538 = false;
                        return var11;
                     }

                     try {
                        m = 0L;
                     } catch (Throwable var1462) {
                        boolean var1539 = false;
                        return var11;
                     }
                  } else {
                     try {
                        var1503.put("__g", 0L);
                     } catch (Throwable var1461) {
                        boolean var1540 = false;
                        return var11;
                     }
                  }

                  try {
                     com.umeng.analytics.pro.i.a(var1).a(var12, var1503, i.a.d);
                  } catch (Throwable var1460) {
                     boolean var1541 = false;
                     return var11;
                  }

                  try {
                     o.a(i).e();
                  } catch (Throwable var1459) {
                     boolean var1542 = false;
                     return var11;
                  }

                  var9 = var10;
               }
            }

            return var9;
         }
      }
   }

   public String c() {
      return this.c(i);
   }

   public String c(Context var1) {
      try {
         if (h == null) {
            return PreferenceWrapper.getDefault(var1).getString("session_id", null);
         }
      } finally {
         return h;
      }

      return h;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void c(Context var1, Object var2) {
      label181: {
         try {
            if (i != null) {
               break label181;
            }
         } catch (Throwable var34) {
            boolean var10001 = false;
            return;
         }

         if (var1 != null) {
            try {
               i = var1.getApplicationContext();
            } catch (Throwable var32) {
               boolean var38 = false;
               return;
            }
         }
      }

      long var3;
      try {
         var3 = (Long)var2;
         var35 = PreferenceWrapper.getDefault(var1);
      } catch (Throwable var31) {
         boolean var39 = false;
         return;
      }

      if (var35 != null) {
         try {
            if (var35.getLong("a_start_time", 0L) == 0L) {
               MLog.e("onPause called before onResume");
               return;
            }
         } catch (Throwable var33) {
            boolean var40 = false;
            return;
         }

         try {
            var2 = var35.edit();
            StringBuilder var36 = new StringBuilder();
            var36.append("--->>> onEndSessionInternal: write activity end time = ");
            var36.append(var3);
            UMRTLog.i("MobclickRT", var36.toString());
            var2.putLong("a_end_time", var3);
            var2.putLong("session_end_time", var3);
            var2.commit();
         } catch (Throwable var30) {
            boolean var41 = false;
            return;
         }
      }
   }

   private static class a {
      private static final u a = new u();
   }
}
