package com.umeng.analytics;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences.Editor;
import android.text.TextUtils;
import com.umeng.analytics.pro.d;
import com.umeng.analytics.pro.i;
import com.umeng.analytics.pro.j;
import com.umeng.analytics.pro.k;
import com.umeng.analytics.pro.l;
import com.umeng.analytics.pro.m;
import com.umeng.analytics.pro.n;
import com.umeng.analytics.pro.o;
import com.umeng.analytics.pro.p;
import com.umeng.analytics.pro.s;
import com.umeng.analytics.pro.t;
import com.umeng.analytics.pro.u;
import com.umeng.analytics.pro.v;
import com.umeng.analytics.pro.y;
import com.umeng.common.ISysListener;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.debug.UMLog;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.common.DataHelper;
import com.umeng.commonsdk.statistics.common.HelperUtils;
import com.umeng.commonsdk.statistics.common.MLog;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import com.umeng.commonsdk.utils.UMUtils;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import javax.microedition.khronos.opengles.GL10;
import org.json.JSONArray;
import org.json.JSONObject;

public class b implements n, t {
   private static final String A = "umsp_2";
   private static final String B = "umsp_3";
   private static final String C = "umsp_4";
   private static final String D = "umsp_5";
   private static Context a;
   private static final String h = "sp_uapp";
   private static final String i = "prepp_uapp";
   private static final int o = 128;
   private static final int p = 256;
   private static String q;
   private static String r;
   private static final String s = "ekv_bl";
   private static final String t = "ekv_bl_ver";
   private static final String v = "ekv_wl";
   private static final String w = "ekv_wl_ver";
   private static final String z = "umsp_1";
   private ISysListener b;
   private p c = new p();
   private v d = new v();
   private k e = new k();
   private u f = com.umeng.analytics.pro.u.a();
   private l g = null;
   private boolean j = false;
   private volatile JSONObject k = null;
   private volatile JSONObject l = null;
   private volatile JSONObject m = null;
   private boolean n = false;
   private com.umeng.analytics.filter.a u = null;
   private com.umeng.analytics.filter.b x = null;
   private m y = null;

   static {
      Context var0 = UMGlobalContext.getAppContext();
      if (var0 != null) {
         a = var0.getApplicationContext();
      }
   }

   private b() {
      this.c.a(this);
   }

   public static b a() {
      return b.a.a;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void a(Context var1, String var2, Map<String, Object> var3, long var4, boolean var6) {
      Throwable var10000;
      if (var1 == null) {
         label405:
         try {
            MLog.e("context is null in onEventNoCheck, please check!");
            return;
         } catch (Throwable var72) {
            var10000 = var72;
            boolean var89 = false;
            break label405;
         }
      } else {
         label445: {
            try {
               if (a == null) {
                  a = var1.getApplicationContext();
               }
            } catch (Throwable var77) {
               var10000 = var77;
               boolean var10001 = false;
               break label445;
            }

            label436: {
               try {
                  if (this.j && this.n) {
                     break label436;
                  }
               } catch (Throwable var79) {
                  var10000 = var79;
                  boolean var83 = false;
                  break label445;
               }

               try {
                  this.a(a);
               } catch (Throwable var76) {
                  var10000 = var76;
                  boolean var84 = false;
                  break label445;
               }
            }

            try {
               if (this.c(var2)) {
                  StringBuilder var81 = new StringBuilder();
                  var81.append("--->>> filter ekv [");
                  var81.append(var2);
                  var81.append("].");
                  UMRTLog.i("MobclickRT", var81.toString());
                  return;
               }
            } catch (Throwable var78) {
               var10000 = var78;
               boolean var85 = false;
               break label445;
            }

            String var80 = "";

            label417: {
               try {
                  if (this.k == null) {
                     JSONObject var7 = new JSONObject();
                     this.k = var7;
                     break label417;
                  }
               } catch (Throwable var75) {
                  var10000 = var75;
                  boolean var86 = false;
                  break label445;
               }

               try {
                  var80 = this.k.toString();
               } catch (Throwable var74) {
                  var10000 = var74;
                  boolean var87 = false;
                  break label445;
               }
            }

            label408:
            try {
               com.umeng.analytics.pro.s.a(a).a(var2, var3, var4, var80, var6);
               return;
            } catch (Throwable var73) {
               var10000 = var73;
               boolean var88 = false;
               break label408;
            }
         }
      }

      Throwable var82 = var10000;
      if (MLog.DEBUG) {
         MLog.e(var82);
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void a(String var1, Object var2) {
      try {
         if (this.k == null) {
            JSONObject var11 = new JSONObject();
            this.k = var11;
         }
      } catch (Throwable var823) {
         boolean var10001 = false;
         return;
      }

      boolean var10;
      try {
         var10 = var2.getClass().isArray();
      } catch (Throwable var822) {
         boolean var845 = false;
         return;
      }

      byte var6 = 0;
      byte var5 = 0;
      byte var8 = 0;
      byte var4 = 0;
      int var3 = 0;
      byte var9 = 0;
      byte var7 = 0;
      if (!var10) {
         JSONArray var844;
         label5579: {
            try {
               if (var2 instanceof List) {
                  var2 = (List)var2;
                  var844 = new JSONArray();
                  break label5579;
               }
            } catch (Throwable var821) {
               boolean var866 = false;
               return;
            }

            try {
               if (!(var2 instanceof String)
                  && !(var2 instanceof Long)
                  && !(var2 instanceof Integer)
                  && !(var2 instanceof Float)
                  && !(var2 instanceof Double)
                  && !(var2 instanceof Short)) {
                  return;
               }
            } catch (Throwable var820) {
               boolean var867 = false;
               return;
            }

            try {
               this.k.put(var1, var2);
               return;
            } catch (Throwable var819) {
               boolean var868 = false;
               return;
            }
         }

         var3 = var9;

         while (true) {
            label5539: {
               try {
                  if (var3 >= var2.size()) {
                     break;
                  }

                  Object var12 = var2.get(var3);
                  if (!(var12 instanceof String)
                     && !(var12 instanceof Long)
                     && !(var12 instanceof Integer)
                     && !(var12 instanceof Float)
                     && !(var12 instanceof Double)
                     && !(var12 instanceof Short)) {
                     break label5539;
                  }
               } catch (Throwable var818) {
                  boolean var869 = false;
                  return;
               }

               try {
                  var844.put(var2.get(var3));
               } catch (Throwable var817) {
                  boolean var870 = false;
                  return;
               }
            }

            var3++;
         }

         try {
            this.k.put(var1, var844);
         } catch (Throwable var816) {
            boolean var871 = false;
            return;
         }
      } else {
         String[] var843;
         label5581: {
            try {
               if (var2 instanceof String[]) {
                  var843 = (String[])var2;
                  if (var843.length <= 10) {
                     break label5581;
                  }

                  return;
               }
            } catch (Throwable var824) {
               boolean var846 = false;
               return;
            }

            label5583: {
               try {
                  if (var2 instanceof long[]) {
                     var2 = (long[])var2;
                     var842 = new JSONArray();
                     break label5583;
                  }
               } catch (Throwable var815) {
                  boolean var847 = false;
                  return;
               }

               label5584: {
                  try {
                     if (var2 instanceof int[]) {
                        var841 = (int[])var2;
                        var2 = new JSONArray();
                        break label5584;
                     }
                  } catch (Throwable var814) {
                     boolean var848 = false;
                     return;
                  }

                  label5585: {
                     try {
                        if (var2 instanceof float[]) {
                           var840 = (float[])var2;
                           var2 = new JSONArray();
                           break label5585;
                        }
                     } catch (Throwable var813) {
                        boolean var849 = false;
                        return;
                     }

                     label5586: {
                        try {
                           if (var2 instanceof double[]) {
                              var2 = (double[])var2;
                              var839 = new JSONArray();
                              break label5586;
                           }
                        } catch (Throwable var812) {
                           boolean var850 = false;
                           return;
                        }

                        try {
                           if (!(var2 instanceof short[])) {
                              return;
                           }

                           var838 = (short[])var2;
                           var2 = new JSONArray();
                        } catch (Throwable var810) {
                           boolean var851 = false;
                           return;
                        }

                        while (true) {
                           try {
                              if (var3 >= var838.length) {
                                 break;
                              }

                              var2.put(var838[var3]);
                           } catch (Throwable var811) {
                              boolean var852 = false;
                              return;
                           }

                           var3++;
                        }

                        try {
                           this.k.put(var1, var2);
                           return;
                        } catch (Throwable var809) {
                           boolean var853 = false;
                           return;
                        }
                     }

                     var3 = var4;

                     while (true) {
                        try {
                           if (var3 >= var2.length) {
                              break;
                           }

                           var839.put(var2[var3]);
                        } catch (Throwable var808) {
                           boolean var854 = false;
                           return;
                        }

                        var3++;
                     }

                     try {
                        this.k.put(var1, var839);
                        return;
                     } catch (Throwable var807) {
                        boolean var855 = false;
                        return;
                     }
                  }

                  var3 = var8;

                  while (true) {
                     try {
                        if (var3 >= var840.length) {
                           break;
                        }

                        var2.put((double)var840[var3]);
                     } catch (Throwable var806) {
                        boolean var856 = false;
                        return;
                     }

                     var3++;
                  }

                  try {
                     this.k.put(var1, var2);
                     return;
                  } catch (Throwable var805) {
                     boolean var857 = false;
                     return;
                  }
               }

               var3 = var5;

               while (true) {
                  try {
                     if (var3 >= var841.length) {
                        break;
                     }

                     var2.put(var841[var3]);
                  } catch (Throwable var804) {
                     boolean var858 = false;
                     return;
                  }

                  var3++;
               }

               try {
                  this.k.put(var1, var2);
                  return;
               } catch (Throwable var803) {
                  boolean var859 = false;
                  return;
               }
            }

            var3 = var6;

            while (true) {
               try {
                  if (var3 >= var2.length) {
                     break;
                  }

                  var842.put(var2[var3]);
               } catch (Throwable var802) {
                  boolean var860 = false;
                  return;
               }

               var3++;
            }

            try {
               this.k.put(var1, var842);
               return;
            } catch (Throwable var801) {
               boolean var861 = false;
               return;
            }
         }

         try {
            var2 = new JSONArray();
         } catch (Throwable var800) {
            boolean var862 = false;
            return;
         }

         var3 = var7;

         while (true) {
            try {
               if (var3 >= var843.length) {
                  break;
               }
            } catch (Throwable var799) {
               boolean var863 = false;
               return;
            }

            if (var843[var3] != null) {
               try {
                  if (!HelperUtils.checkStrLen(var843[var3], 256)) {
                     var2.put(var843[var3]);
                  }
               } catch (Throwable var798) {
                  boolean var864 = false;
                  return;
               }
            }

            var3++;
         }

         try {
            this.k.put(var1, var2);
         } catch (Throwable var797) {
            boolean var865 = false;
            return;
         }
      }
   }

   private boolean b(String param1, Object param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 1
      // 001: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 004: istore 4
      // 006: iload 4
      // 008: ifeq 032
      // 00b: new java/lang/StringBuilder
      // 00e: astore 2
      // 00f: aload 2
      // 010: invokespecial java/lang/StringBuilder.<init> ()V
      // 013: aload 2
      // 014: ldc_w "key is "
      // 017: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 01a: pop
      // 01b: aload 2
      // 01c: aload 1
      // 01d: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 020: pop
      // 021: aload 2
      // 022: ldc_w ", please check key, illegal"
      // 025: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 028: pop
      // 029: aload 2
      // 02a: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 02d: invokestatic com/umeng/commonsdk/statistics/common/MLog.e (Ljava/lang/String;)V
      // 030: bipush 0
      // 031: ireturn
      // 032: aload 1
      // 033: ldc_w "UTF-8"
      // 036: invokevirtual java/lang/String.getBytes (Ljava/lang/String;)[B
      // 039: arraylength
      // 03a: istore 3
      // 03b: goto 041
      // 03e: astore 1
      // 03f: bipush 0
      // 040: istore 3
      // 041: iload 3
      // 042: sipush 128
      // 045: if_icmple 06f
      // 048: new java/lang/StringBuilder
      // 04b: astore 1
      // 04c: aload 1
      // 04d: invokespecial java/lang/StringBuilder.<init> ()V
      // 050: aload 1
      // 051: ldc_w "key length is "
      // 054: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 057: pop
      // 058: aload 1
      // 059: iload 3
      // 05a: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 05d: pop
      // 05e: aload 1
      // 05f: ldc_w ", please check key, illegal"
      // 062: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 065: pop
      // 066: aload 1
      // 067: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 06a: invokestatic com/umeng/commonsdk/statistics/common/MLog.e (Ljava/lang/String;)V
      // 06d: bipush 0
      // 06e: ireturn
      // 06f: aload 2
      // 070: instanceof java/lang/String
      // 073: ifeq 0ba
      // 076: aload 2
      // 077: checkcast java/lang/String
      // 07a: ldc_w "UTF-8"
      // 07d: invokevirtual java/lang/String.getBytes (Ljava/lang/String;)[B
      // 080: arraylength
      // 081: sipush 256
      // 084: if_icmple 0b8
      // 087: new java/lang/StringBuilder
      // 08a: astore 1
      // 08b: aload 1
      // 08c: invokespecial java/lang/StringBuilder.<init> ()V
      // 08f: aload 1
      // 090: ldc_w "value length is "
      // 093: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 096: pop
      // 097: aload 1
      // 098: aload 2
      // 099: checkcast java/lang/String
      // 09c: ldc_w "UTF-8"
      // 09f: invokevirtual java/lang/String.getBytes (Ljava/lang/String;)[B
      // 0a2: arraylength
      // 0a3: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 0a6: pop
      // 0a7: aload 1
      // 0a8: ldc_w ", please check value, illegal"
      // 0ab: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0ae: pop
      // 0af: aload 1
      // 0b0: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 0b3: invokestatic com/umeng/commonsdk/statistics/common/MLog.e (Ljava/lang/String;)V
      // 0b6: bipush 0
      // 0b7: ireturn
      // 0b8: bipush 1
      // 0b9: ireturn
      // 0ba: aload 2
      // 0bb: instanceof java/lang/Integer
      // 0be: ifeq 0c3
      // 0c1: bipush 1
      // 0c2: ireturn
      // 0c3: aload 2
      // 0c4: instanceof java/lang/Long
      // 0c7: ifeq 0cc
      // 0ca: bipush 1
      // 0cb: ireturn
      // 0cc: aload 2
      // 0cd: instanceof java/lang/Double
      // 0d0: ifeq 0d5
      // 0d3: bipush 1
      // 0d4: ireturn
      // 0d5: aload 2
      // 0d6: instanceof java/lang/Float
      // 0d9: ifeq 0de
      // 0dc: bipush 1
      // 0dd: ireturn
      // 0de: new java/lang/StringBuilder
      // 0e1: astore 1
      // 0e2: aload 1
      // 0e3: invokespecial java/lang/StringBuilder.<init> ()V
      // 0e6: aload 1
      // 0e7: ldc_w "value is "
      // 0ea: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0ed: pop
      // 0ee: aload 1
      // 0ef: aload 2
      // 0f0: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 0f3: pop
      // 0f4: aload 1
      // 0f5: ldc_w ", please check value, type illegal"
      // 0f8: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0fb: pop
      // 0fc: aload 1
      // 0fd: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 100: invokestatic com/umeng/commonsdk/statistics/common/MLog.e (Ljava/lang/String;)V
      // 103: bipush 0
      // 104: ireturn
      // 105: astore 1
      // 106: goto 103
   }

   private boolean c(String var1) {
      if (this.u.enabled() && this.u.matchHit(var1)) {
         return true;
      } else if (this.x.enabled()) {
         if (this.x.matchHit(var1)) {
            StringBuilder var2 = new StringBuilder();
            var2.append("--->>> white list match! id = ");
            var2.append(var1);
            UMRTLog.i("MobclickRT", var2.toString());
            return false;
         } else {
            return true;
         }
      } else {
         return false;
      }
   }

   private void i(Context param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 1
      // 01: ifnonnull 0b
      // 04: ldc_w "unexpected null context in getNativeSuperProperties"
      // 07: invokestatic com/umeng/commonsdk/statistics/common/MLog.e (Ljava/lang/String;)V
      // 0a: return
      // 0b: getstatic com/umeng/analytics/b.a Landroid/content/Context;
      // 0e: ifnonnull 18
      // 11: aload 1
      // 12: invokevirtual android/content/Context.getApplicationContext ()Landroid/content/Context;
      // 15: putstatic com/umeng/analytics/b.a Landroid/content/Context;
      // 18: aload 1
      // 19: invokestatic com/umeng/commonsdk/statistics/internal/PreferenceWrapper.getDefault (Landroid/content/Context;)Landroid/content/SharedPreferences;
      // 1c: astore 1
      // 1d: aload 0
      // 1e: getfield com/umeng/analytics/b.k Lorg/json/JSONObject;
      // 21: ifnonnull 31
      // 24: new org/json/JSONObject
      // 27: astore 3
      // 28: aload 3
      // 29: invokespecial org/json/JSONObject.<init> ()V
      // 2c: aload 0
      // 2d: aload 3
      // 2e: putfield com/umeng/analytics/b.k Lorg/json/JSONObject;
      // 31: aload 0
      // 32: getfield com/umeng/analytics/b.l Lorg/json/JSONObject;
      // 35: ifnonnull 45
      // 38: new org/json/JSONObject
      // 3b: astore 3
      // 3c: aload 3
      // 3d: invokespecial org/json/JSONObject.<init> ()V
      // 40: aload 0
      // 41: aload 3
      // 42: putfield com/umeng/analytics/b.l Lorg/json/JSONObject;
      // 45: aload 1
      // 46: ldc "prepp_uapp"
      // 48: aconst_null
      // 49: invokeinterface android/content/SharedPreferences.getString (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; 3
      // 4e: astore 1
      // 4f: aload 1
      // 50: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 53: istore 2
      // 54: iload 2
      // 55: ifne 66
      // 58: new org/json/JSONObject
      // 5b: astore 3
      // 5c: aload 3
      // 5d: aload 1
      // 5e: invokespecial org/json/JSONObject.<init> (Ljava/lang/String;)V
      // 61: aload 0
      // 62: aload 3
      // 63: putfield com/umeng/analytics/b.m Lorg/json/JSONObject;
      // 66: aload 0
      // 67: getfield com/umeng/analytics/b.m Lorg/json/JSONObject;
      // 6a: ifnonnull 7a
      // 6d: new org/json/JSONObject
      // 70: astore 1
      // 71: aload 1
      // 72: invokespecial org/json/JSONObject.<init> ()V
      // 75: aload 0
      // 76: aload 1
      // 77: putfield com/umeng/analytics/b.m Lorg/json/JSONObject;
      // 7a: return
      // 7b: astore 1
      // 7c: goto 7a
      // 7f: astore 1
      // 80: goto 66
   }

   void a(double var1, double var3) {
      Context var5 = a;
      if (var5 != null) {
         if (!UMUtils.isMainProgress(var5)) {
            MLog.e("setLocation can not be called in child process");
         } else {
            if (AnalyticsConfig.a == null) {
               AnalyticsConfig.a = new double[2];
            }

            AnalyticsConfig.a[0] = var1;
            AnalyticsConfig.a[1] = var3;
         }
      }
   }

   void a(long var1) {
      Context var3 = a;
      if (var3 != null) {
         if (!UMUtils.isMainProgress(var3)) {
            MLog.e("setSessionContinueMillis can not be called in child process");
         } else {
            AnalyticsConfig.kContinueSessionMillis = var1;
            com.umeng.analytics.pro.y.a().a(AnalyticsConfig.kContinueSessionMillis);
         }
      }
   }

   public void a(Context param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 1
      // 01: ifnonnull 05
      // 04: return
      // 05: getstatic com/umeng/analytics/b.a Landroid/content/Context;
      // 08: ifnonnull 12
      // 0b: aload 1
      // 0c: invokevirtual android/content/Context.getApplicationContext ()Landroid/content/Context;
      // 0f: putstatic com/umeng/analytics/b.a Landroid/content/Context;
      // 12: aload 0
      // 13: getfield com/umeng/analytics/b.u Lcom/umeng/analytics/filter/a;
      // 16: ifnonnull 31
      // 19: new com/umeng/analytics/filter/a
      // 1c: astore 2
      // 1d: aload 2
      // 1e: ldc "ekv_bl"
      // 20: ldc "ekv_bl_ver"
      // 22: invokespecial com/umeng/analytics/filter/a.<init> (Ljava/lang/String;Ljava/lang/String;)V
      // 25: aload 0
      // 26: aload 2
      // 27: putfield com/umeng/analytics/b.u Lcom/umeng/analytics/filter/a;
      // 2a: aload 2
      // 2b: getstatic com/umeng/analytics/b.a Landroid/content/Context;
      // 2e: invokevirtual com/umeng/analytics/filter/a.register (Landroid/content/Context;)V
      // 31: aload 0
      // 32: getfield com/umeng/analytics/b.x Lcom/umeng/analytics/filter/b;
      // 35: ifnonnull 50
      // 38: new com/umeng/analytics/filter/b
      // 3b: astore 2
      // 3c: aload 2
      // 3d: ldc "ekv_wl"
      // 3f: ldc "ekv_wl_ver"
      // 41: invokespecial com/umeng/analytics/filter/b.<init> (Ljava/lang/String;Ljava/lang/String;)V
      // 44: aload 0
      // 45: aload 2
      // 46: putfield com/umeng/analytics/b.x Lcom/umeng/analytics/filter/b;
      // 49: aload 2
      // 4a: getstatic com/umeng/analytics/b.a Landroid/content/Context;
      // 4d: invokevirtual com/umeng/analytics/filter/b.register (Landroid/content/Context;)V
      // 50: getstatic com/umeng/analytics/b.a Landroid/content/Context;
      // 53: invokestatic com/umeng/commonsdk/utils/UMUtils.isMainProgress (Landroid/content/Context;)Z
      // 56: ifne 5a
      // 59: return
      // 5a: aload 0
      // 5b: getfield com/umeng/analytics/b.j Z
      // 5e: ifne 6d
      // 61: aload 0
      // 62: bipush 1
      // 63: putfield com/umeng/analytics/b.j Z
      // 66: aload 0
      // 67: getstatic com/umeng/analytics/b.a Landroid/content/Context;
      // 6a: invokespecial com/umeng/analytics/b.i (Landroid/content/Context;)V
      // 6d: getstatic android/os/Build$VERSION.SDK_INT I
      // 70: bipush 13
      // 72: if_icmple b1
      // 75: aload 0
      // 76: monitorenter
      // 77: aload 0
      // 78: getfield com/umeng/analytics/b.n Z
      // 7b: ifne a7
      // 7e: aload 1
      // 7f: invokestatic com/umeng/analytics/pro/l.a (Landroid/content/Context;)Lcom/umeng/analytics/pro/l;
      // 82: astore 2
      // 83: aload 0
      // 84: aload 2
      // 85: putfield com/umeng/analytics/b.g Lcom/umeng/analytics/pro/l;
      // 88: aload 2
      // 89: invokevirtual com/umeng/analytics/pro/l.a ()Z
      // 8c: ifeq 94
      // 8f: aload 0
      // 90: bipush 1
      // 91: putfield com/umeng/analytics/b.n Z
      // 94: aload 0
      // 95: invokestatic com/umeng/analytics/pro/m.a ()Lcom/umeng/analytics/pro/m;
      // 98: putfield com/umeng/analytics/b.y Lcom/umeng/analytics/pro/m;
      // 9b: aload 1
      // 9c: invokestatic com/umeng/analytics/pro/m.a (Landroid/content/Context;)V
      // 9f: aload 0
      // a0: getfield com/umeng/analytics/b.y Lcom/umeng/analytics/pro/m;
      // a3: aload 0
      // a4: invokevirtual com/umeng/analytics/pro/m.a (Lcom/umeng/analytics/pro/n;)V
      // a7: aload 0
      // a8: monitorexit
      // a9: goto b6
      // ac: astore 1
      // ad: aload 0
      // ae: monitorexit
      // af: aload 1
      // b0: athrow
      // b1: aload 0
      // b2: bipush 1
      // b3: putfield com/umeng/analytics/b.n Z
      // b6: invokestatic com/umeng/commonsdk/UMConfigure.isDebugLog ()Z
      // b9: ifeq c7
      // bc: ldc_w "统计SDK常见问题索引贴 详见链接 http://developer.umeng.com/docs/66650/cate/66650"
      // bf: bipush 3
      // c0: ldc ""
      // c2: aconst_null
      // c3: aconst_null
      // c4: invokestatic com/umeng/commonsdk/debug/UMLog.mutlInfo (Ljava/lang/String;ILjava/lang/String;[Ljava/lang/String;[Ljava/lang/String;)V
      // c7: getstatic com/umeng/analytics/b.a Landroid/content/Context;
      // ca: invokestatic com/umeng/analytics/CoreProtocol.getInstance (Landroid/content/Context;)Lcom/umeng/analytics/CoreProtocol;
      // cd: invokestatic com/umeng/commonsdk/framework/UMWorkDispatch.registerConnStateObserver (Lcom/umeng/commonsdk/framework/UMSenderStateNotify;)V
      // d0: return
      // d1: astore 1
      // d2: goto d0
      // d5: astore 1
      // d6: goto a7
   }

   public void a(Context var1, int var2) {
      if (var1 == null) {
         MLog.e("unexpected null context in setVerticalType");
      } else {
         if (a == null) {
            a = var1.getApplicationContext();
         }

         if (!UMUtils.isMainProgress(a)) {
            MLog.e("setVerticalType can not be called in child process");
         } else {
            if (!this.j || !this.n) {
               this.a(a);
            }

            AnalyticsConfig.a(a, var2);
         }
      }
   }

   void a(Context var1, MobclickAgent.EScenarioType var2) {
      if (var1 == null) {
         MLog.e("unexpected null context in setScenarioType");
      } else {
         if (a == null) {
            a = var1.getApplicationContext();
         }

         if (!UMUtils.isMainProgress(a)) {
            MLog.e("setScenarioType can not be called in child process");
         } else {
            if (var2 != null) {
               int var3 = var2.toValue();
               this.a(a, var3);
            }

            if (!this.j || !this.n) {
               this.a(a);
            }
         }
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   void a(Context var1, String var2) {
      if (var1 == null) {
         UMLog.aq(com.umeng.analytics.pro.j.w, 0, "\\|");
      } else {
         if (a == null) {
            a = var1.getApplicationContext();
         }

         if (!UMUtils.isMainProgress(a)) {
            MLog.e("reportError can not be called in child process");
         } else if (TextUtils.isEmpty(var2)) {
            if (UMConfigure.isDebugLog()) {
               UMLog.aq(com.umeng.analytics.pro.j.x, 0, "\\|");
            }
         } else {
            label64:
            try {
               if (!this.j || !this.n) {
                  this.a(a);
               }

               JSONObject var5 = new JSONObject();
               var5.put("ts", System.currentTimeMillis());
               var5.put("error_source", 2);
               var5.put("context", var2);
               var5.put("__ii", this.f.c());
               Context var6 = a;
               UMWorkDispatch.sendEvent(var6, 4106, CoreProtocol.getInstance(var6), var5);
            } catch (Throwable var4) {
               if (MLog.DEBUG) {
                  MLog.e(var4);
               }
               break label64;
            }
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void a(Context var1, String var2, Object var3) {
      label12737: {
         label12736: {
            label12735: {
               label12734: {
                  label12733: {
                     label12732: {
                        label12731: {
                           label12730: {
                              label12772: {
                                 synchronized (this){} // $VF: monitorenter 
                                 byte var9 = 0;
                                 byte var5 = 0;
                                 byte var6 = 0;
                                 byte var8 = 0;
                                 byte var7 = 0;
                                 int var4 = 0;
                                 label12727:
                                 if (var1 == null) {
                                    try {
                                       UMLog.aq(com.umeng.analytics.pro.j.af, 0, "\\|");
                                    } catch (Throwable var1774) {
                                       boolean var10001 = false;
                                       break label12727;
                                    }

                                    // $VF: monitorexit
                                    return;
                                 } else {
                                    label12739: {
                                       try {
                                          if (a == null) {
                                             a = var1.getApplicationContext();
                                          }
                                       } catch (Throwable var1815) {
                                          boolean var1844 = false;
                                          break label12739;
                                       }

                                       try {
                                          if (!UMUtils.isMainProgress(a)) {
                                             MLog.e("registerSuperProperty can not be called in child process");
                                             break label12737;
                                          }
                                       } catch (Throwable var1814) {
                                          boolean var1845 = false;
                                          break label12739;
                                       }

                                       label12719: {
                                          try {
                                             if (this.j && this.n) {
                                                break label12719;
                                             }
                                          } catch (Throwable var1813) {
                                             boolean var1846 = false;
                                             break label12739;
                                          }

                                          try {
                                             this.a(a);
                                          } catch (Throwable var1812) {
                                             boolean var1847 = false;
                                             break label12739;
                                          }
                                       }

                                       label12709: {
                                          try {
                                             if (TextUtils.isEmpty(var2)) {
                                                break label12709;
                                             }
                                          } catch (Throwable var1811) {
                                             boolean var1848 = false;
                                             break label12739;
                                          }

                                          if (var3 != null) {
                                             try {
                                                if (!var2.equals("umsp_1")
                                                   && !var2.equals("umsp_2")
                                                   && !var2.equals("umsp_3")
                                                   && !var2.equals("umsp_4")
                                                   && !var2.equals("umsp_5")) {
                                                   StringBuilder var1825 = new StringBuilder();
                                                   var1825.append("property name is ");
                                                   var1825.append(var2);
                                                   var1825.append(", please check key, must be correct!");
                                                   MLog.e(var1825.toString());
                                                   break label12736;
                                                }
                                             } catch (Throwable var1780) {
                                                boolean var1849 = false;
                                                break label12739;
                                             }

                                             try {
                                                if (var3 instanceof String && !HelperUtils.checkStrLen(var3.toString(), 256)) {
                                                   StringBuilder var1824 = new StringBuilder();
                                                   var1824.append("property value is ");
                                                   var1824.append(var3);
                                                   var1824.append(", please check value, lawless!");
                                                   MLog.e(var1824.toString());
                                                   break label12735;
                                                }
                                             } catch (Throwable var1810) {
                                                boolean var1850 = false;
                                                break label12739;
                                             }

                                             label12741: {
                                                try {
                                                   if (this.k == null) {
                                                      JSONObject var1816 = new JSONObject();
                                                      this.k = var1816;
                                                   }
                                                } catch (Throwable var1803) {
                                                   boolean var1851 = false;
                                                   break label12741;
                                                }

                                                label12742: {
                                                   label12743: {
                                                      try {
                                                         if (!var3.getClass().isArray()) {
                                                            break label12743;
                                                         }

                                                         if (var3 instanceof String[]) {
                                                            var1822 = (String[])var3;
                                                            if (var1822.length <= 10) {
                                                               break label12742;
                                                            }

                                                            StringBuilder var1831 = new StringBuilder();
                                                            var1831.append("please check value, size is ");
                                                            var1831.append(var1822.length);
                                                            var1831.append(", overstep 10!");
                                                            MLog.e(var1831.toString());
                                                            break label12734;
                                                         }
                                                      } catch (Throwable var1809) {
                                                         boolean var1852 = false;
                                                         break label12741;
                                                      }

                                                      label12745: {
                                                         try {
                                                            if (var3 instanceof long[]) {
                                                               var1821 = (long[])var3;
                                                               if (var1821.length <= 10) {
                                                                  break label12745;
                                                               }

                                                               StringBuilder var1830 = new StringBuilder();
                                                               var1830.append("please check value, size is ");
                                                               var1830.append(var1821.length);
                                                               var1830.append(", overstep 10!");
                                                               MLog.e(var1830.toString());
                                                               break label12733;
                                                            }
                                                         } catch (Throwable var1808) {
                                                            boolean var1853 = false;
                                                            break label12741;
                                                         }

                                                         label12747: {
                                                            try {
                                                               if (var3 instanceof int[]) {
                                                                  var1820 = (int[])var3;
                                                                  if (var1820.length <= 10) {
                                                                     break label12747;
                                                                  }

                                                                  StringBuilder var1829 = new StringBuilder();
                                                                  var1829.append("please check value, size is ");
                                                                  var1829.append(var1820.length);
                                                                  var1829.append(", overstep 10!");
                                                                  MLog.e(var1829.toString());
                                                                  break label12732;
                                                               }
                                                            } catch (Throwable var1807) {
                                                               boolean var1854 = false;
                                                               break label12741;
                                                            }

                                                            label12749: {
                                                               try {
                                                                  if (var3 instanceof float[]) {
                                                                     var1819 = (float[])var3;
                                                                     if (var1819.length <= 10) {
                                                                        break label12749;
                                                                     }

                                                                     StringBuilder var1828 = new StringBuilder();
                                                                     var1828.append("please check value, size is ");
                                                                     var1828.append(var1819.length);
                                                                     var1828.append(", overstep 10!");
                                                                     MLog.e(var1828.toString());
                                                                     break label12731;
                                                                  }
                                                               } catch (Throwable var1806) {
                                                                  boolean var1855 = false;
                                                                  break label12741;
                                                               }

                                                               label12751: {
                                                                  try {
                                                                     if (var3 instanceof double[]) {
                                                                        var1818 = (double[])var3;
                                                                        if (var1818.length <= 10) {
                                                                           break label12751;
                                                                        }

                                                                        StringBuilder var1827 = new StringBuilder();
                                                                        var1827.append("please check value, size is ");
                                                                        var1827.append(var1818.length);
                                                                        var1827.append(", overstep 10!");
                                                                        MLog.e(var1827.toString());
                                                                        break label12730;
                                                                     }
                                                                  } catch (Throwable var1805) {
                                                                     boolean var1856 = false;
                                                                     break label12741;
                                                                  }

                                                                  label12753: {
                                                                     try {
                                                                        if (!(var3 instanceof short[])) {
                                                                           break label12753;
                                                                        }

                                                                        var1817 = (short[])var3;
                                                                        if (var1817.length > 10) {
                                                                           StringBuilder var1826 = new StringBuilder();
                                                                           var1826.append("please check value, size is ");
                                                                           var1826.append(var1817.length);
                                                                           var1826.append(", overstep 10!");
                                                                           MLog.e(var1826.toString());
                                                                           break label12772;
                                                                        }
                                                                     } catch (Throwable var1804) {
                                                                        boolean var1857 = false;
                                                                        break label12741;
                                                                     }

                                                                     try {
                                                                        var3 = new JSONArray();
                                                                     } catch (Throwable var1800) {
                                                                        boolean var1858 = false;
                                                                        break label12741;
                                                                     }

                                                                     var4 = var7;

                                                                     while (true) {
                                                                        try {
                                                                           if (var4 >= var1817.length) {
                                                                              break;
                                                                           }

                                                                           var3.put(var1817[var4]);
                                                                        } catch (Throwable var1794) {
                                                                           boolean var1859 = false;
                                                                           break label12741;
                                                                        }

                                                                        var4++;
                                                                     }

                                                                     try {
                                                                        this.k.put(var2, var3);
                                                                        break label12741;
                                                                     } catch (Throwable var1793) {
                                                                        boolean var1860 = false;
                                                                        break label12741;
                                                                     }
                                                                  }

                                                                  try {
                                                                     MLog.e("please check value, illegal type!");
                                                                  } catch (Throwable var1776) {
                                                                     boolean var1861 = false;
                                                                     break label12741;
                                                                  }

                                                                  // $VF: monitorexit
                                                                  return;
                                                               }

                                                               try {
                                                                  var3 = new JSONArray();
                                                               } catch (Throwable var1799) {
                                                                  boolean var1862 = false;
                                                                  break label12741;
                                                               }

                                                               var4 = var8;

                                                               while (true) {
                                                                  try {
                                                                     if (var4 >= var1818.length) {
                                                                        break;
                                                                     }

                                                                     var3.put(var1818[var4]);
                                                                  } catch (Throwable var1786) {
                                                                     boolean var1863 = false;
                                                                     break label12741;
                                                                  }

                                                                  var4++;
                                                               }

                                                               try {
                                                                  this.k.put(var2, var3);
                                                                  break label12741;
                                                               } catch (Throwable var1781) {
                                                                  boolean var1864 = false;
                                                                  break label12741;
                                                               }
                                                            }

                                                            try {
                                                               var3 = new JSONArray();
                                                            } catch (Throwable var1792) {
                                                               boolean var1865 = false;
                                                               break label12741;
                                                            }

                                                            var4 = var6;

                                                            while (true) {
                                                               try {
                                                                  if (var4 >= var1819.length) {
                                                                     break;
                                                                  }

                                                                  var3.put((double)var1819[var4]);
                                                               } catch (Throwable var1791) {
                                                                  boolean var1866 = false;
                                                                  break label12741;
                                                               }

                                                               var4++;
                                                            }

                                                            try {
                                                               this.k.put(var2, var3);
                                                               break label12741;
                                                            } catch (Throwable var1790) {
                                                               boolean var1867 = false;
                                                               break label12741;
                                                            }
                                                         }

                                                         try {
                                                            var3 = new JSONArray();
                                                         } catch (Throwable var1787) {
                                                            boolean var1868 = false;
                                                            break label12741;
                                                         }

                                                         var4 = var5;

                                                         while (true) {
                                                            try {
                                                               if (var4 >= var1820.length) {
                                                                  break;
                                                               }

                                                               var3.put(var1820[var4]);
                                                            } catch (Throwable var1785) {
                                                               boolean var1869 = false;
                                                               break label12741;
                                                            }

                                                            var4++;
                                                         }

                                                         try {
                                                            this.k.put(var2, var3);
                                                            break label12741;
                                                         } catch (Throwable var1783) {
                                                            boolean var1870 = false;
                                                            break label12741;
                                                         }
                                                      }

                                                      try {
                                                         var3 = new JSONArray();
                                                      } catch (Throwable var1789) {
                                                         boolean var1871 = false;
                                                         break label12741;
                                                      }

                                                      var4 = var9;

                                                      while (true) {
                                                         try {
                                                            if (var4 >= var1821.length) {
                                                               break;
                                                            }

                                                            var3.put(var1821[var4]);
                                                         } catch (Throwable var1788) {
                                                            boolean var1872 = false;
                                                            break label12741;
                                                         }

                                                         var4++;
                                                      }

                                                      try {
                                                         this.k.put(var2, var3);
                                                         break label12741;
                                                      } catch (Throwable var1782) {
                                                         boolean var1873 = false;
                                                         break label12741;
                                                      }
                                                   }

                                                   label12759: {
                                                      try {
                                                         if (!(var3 instanceof String)
                                                            && !(var3 instanceof Long)
                                                            && !(var3 instanceof Integer)
                                                            && !(var3 instanceof Float)
                                                            && !(var3 instanceof Double)
                                                            && !(var3 instanceof Short)) {
                                                            break label12759;
                                                         }
                                                      } catch (Throwable var1802) {
                                                         boolean var1880 = false;
                                                         break label12741;
                                                      }

                                                      try {
                                                         this.k.put(var2, var3);
                                                         break label12741;
                                                      } catch (Throwable var1801) {
                                                         boolean var1881 = false;
                                                         break label12741;
                                                      }
                                                   }

                                                   try {
                                                      MLog.e("please check value, illegal type!");
                                                   } catch (Throwable var1777) {
                                                      boolean var1882 = false;
                                                      break label12741;
                                                   }

                                                   // $VF: monitorexit
                                                   return;
                                                }

                                                try {
                                                   var3 = new JSONArray();
                                                } catch (Throwable var1796) {
                                                   boolean var1874 = false;
                                                   break label12741;
                                                }

                                                while (true) {
                                                   try {
                                                      if (var4 >= var1822.length) {
                                                         break;
                                                      }
                                                   } catch (Throwable var1798) {
                                                      boolean var1875 = false;
                                                      break label12741;
                                                   }

                                                   label12582:
                                                   if (var1822[var4] != null) {
                                                      try {
                                                         if (!HelperUtils.checkStrLen(var1822[var4], 256)) {
                                                            break label12582;
                                                         }
                                                      } catch (Throwable var1797) {
                                                         boolean var1876 = false;
                                                         break label12741;
                                                      }

                                                      try {
                                                         var3.put(var1822[var4]);
                                                      } catch (Throwable var1795) {
                                                         boolean var1877 = false;
                                                         break label12741;
                                                      }

                                                      var4++;
                                                      continue;
                                                   }

                                                   try {
                                                      StringBuilder var1832 = new StringBuilder();
                                                      var1832.append("please check value, length is ");
                                                      var1832.append(var1822[var4].length());
                                                      var1832.append(", overlength 256!");
                                                      MLog.e(var1832.toString());
                                                   } catch (Throwable var1775) {
                                                      boolean var1878 = false;
                                                      break label12741;
                                                   }

                                                   // $VF: monitorexit
                                                   return;
                                                }

                                                label12516:
                                                try {
                                                   this.k.put(var2, var3);
                                                } catch (Throwable var1784) {
                                                   boolean var1879 = false;
                                                   break label12516;
                                                }
                                             }

                                             try {
                                                var1 = a;
                                                UMWorkDispatch.sendEvent(var1, 8195, CoreProtocol.getInstance(var1), this.k.toString());
                                                break label12739;
                                             } catch (Throwable var1779) {
                                                boolean var1883 = false;
                                                break label12739;
                                             }
                                          }
                                       }

                                       try {
                                          UMLog.aq(com.umeng.analytics.pro.j.ag, 0, "\\|");
                                       } catch (Throwable var1778) {
                                          boolean var1884 = false;
                                          break label12739;
                                       }

                                       // $VF: monitorexit
                                       return;
                                    }
                                 }

                                 // $VF: monitorexit
                                 return;
                              }

                              // $VF: monitorexit
                              return;
                           }

                           // $VF: monitorexit
                           return;
                        }

                        // $VF: monitorexit
                        return;
                     }

                     // $VF: monitorexit
                     return;
                  }

                  // $VF: monitorexit
                  return;
               }

               // $VF: monitorexit
               return;
            }

            // $VF: monitorexit
            return;
         }

         // $VF: monitorexit
         return;
      }

      // $VF: monitorexit
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void a(Context var1, String var2, String var3, long var4, int var6) {
      if (var1 != null) {
         Throwable var10000;
         label396: {
            try {
               if (a == null) {
                  a = var1.getApplicationContext();
               }
            } catch (Throwable var61) {
               var10000 = var61;
               boolean var10001 = false;
               break label396;
            }

            label387: {
               try {
                  if (this.j && this.n) {
                     break label387;
                  }
               } catch (Throwable var63) {
                  var10000 = var63;
                  boolean var67 = false;
                  break label396;
               }

               try {
                  this.a(a);
               } catch (Throwable var60) {
                  var10000 = var60;
                  boolean var68 = false;
                  break label396;
               }
            }

            try {
               if (this.c(var2)) {
                  StringBuilder var66 = new StringBuilder();
                  var66.append("--->>> filter ekv [");
                  var66.append(var2);
                  var66.append("].");
                  UMRTLog.i("MobclickRT", var66.toString());
                  return;
               }
            } catch (Throwable var62) {
               var10000 = var62;
               boolean var69 = false;
               break label396;
            }

            String var64 = "";

            label368: {
               try {
                  if (this.k == null) {
                     JSONObject var7 = new JSONObject();
                     this.k = var7;
                     break label368;
                  }
               } catch (Throwable var59) {
                  var10000 = var59;
                  boolean var70 = false;
                  break label396;
               }

               try {
                  var64 = this.k.toString();
               } catch (Throwable var58) {
                  var10000 = var58;
                  boolean var71 = false;
                  break label396;
               }
            }

            label359:
            try {
               com.umeng.analytics.pro.s.a(a).a(var2, var3, var4, var6, var64);
               return;
            } catch (Throwable var57) {
               var10000 = var57;
               boolean var72 = false;
               break label359;
            }
         }

         Throwable var65 = var10000;
         if (MLog.DEBUG) {
            MLog.e(var65);
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void a(Context var1, String var2, HashMap<String, Object> var3) {
      if (var1 != null) {
         Throwable var10000;
         label396: {
            try {
               if (a == null) {
                  a = var1.getApplicationContext();
               }
            } catch (Throwable var60) {
               var10000 = var60;
               boolean var10001 = false;
               break label396;
            }

            try {
               if (!UMUtils.isMainProgress(a)) {
                  MLog.e("onGKVEvent can not be called in child process");
                  return;
               }
            } catch (Throwable var59) {
               var10000 = var59;
               boolean var63 = false;
               break label396;
            }

            label383: {
               try {
                  if (this.j && this.n) {
                     break label383;
                  }
               } catch (Throwable var58) {
                  var10000 = var58;
                  boolean var64 = false;
                  break label396;
               }

               try {
                  this.a(a);
               } catch (Throwable var57) {
                  var10000 = var57;
                  boolean var65 = false;
                  break label396;
               }
            }

            String var61 = "";

            label371: {
               try {
                  if (this.k == null) {
                     JSONObject var4 = new JSONObject();
                     this.k = var4;
                     break label371;
                  }
               } catch (Throwable var56) {
                  var10000 = var56;
                  boolean var66 = false;
                  break label396;
               }

               try {
                  var61 = this.k.toString();
               } catch (Throwable var55) {
                  var10000 = var55;
                  boolean var67 = false;
                  break label396;
               }
            }

            label362:
            try {
               com.umeng.analytics.pro.s.a(a).a(var2, var3, var61);
               return;
            } catch (Throwable var54) {
               var10000 = var54;
               boolean var68 = false;
               break label362;
            }
         }

         Throwable var62 = var10000;
         if (MLog.DEBUG) {
            MLog.e(var62);
         }
      }
   }

   public void a(Context var1, String var2, Map<String, Object> var3) {
      this.a(var1, var2, var3, -1L, true);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   void a(Context var1, String var2, Map<String, Object> var3, long var4) {
      label266: {
         Throwable var10000;
         label268: {
            boolean var6;
            try {
               var6 = TextUtils.isEmpty(var2);
            } catch (Throwable var49) {
               var10000 = var49;
               boolean var10001 = false;
               break label268;
            }

            label263:
            if (!var6) {
               try {
                  if (Arrays.asList(com.umeng.analytics.pro.d.aF).contains(var2)) {
                     UMLog.aq(com.umeng.analytics.pro.j.b, 0, "\\|");
                     return;
                  }
               } catch (Throwable var48) {
                  var10000 = var48;
                  boolean var53 = false;
                  break label263;
               }

               try {
                  if (var3.isEmpty()) {
                     UMLog.aq(com.umeng.analytics.pro.j.d, 0, "\\|");
                     return;
                  }
               } catch (Throwable var50) {
                  var10000 = var50;
                  boolean var54 = false;
                  break label263;
               }

               Iterator var8;
               try {
                  var8 = var3.entrySet().iterator();
               } catch (Throwable var47) {
                  var10000 = var47;
                  boolean var55 = false;
                  break label263;
               }

               label249:
               try {
                  Entry var51;
                  do {
                     if (!var8.hasNext()) {
                        break label266;
                     }

                     var51 = (Entry)var8.next();
                  } while (!Arrays.asList(com.umeng.analytics.pro.d.aF).contains(var51.getKey()));

                  UMLog.aq(com.umeng.analytics.pro.j.e, 0, "\\|");
                  return;
               } catch (Throwable var46) {
                  var10000 = var46;
                  boolean var56 = false;
                  break label249;
               }
            } else {
               label243:
               try {
                  UMLog.aq(com.umeng.analytics.pro.j.c, 0, "\\|");
                  return;
               } catch (Throwable var45) {
                  var10000 = var45;
                  boolean var52 = false;
                  break label243;
               }
            }
         }

         Throwable var7 = var10000;
         if (MLog.DEBUG) {
            MLog.e(var7);
         }
      }

      this.a(var1, var2, var3, var4, false);
   }

   void a(Context var1, Throwable var2) {
      if (var1 != null && var2 != null) {
         if (a == null) {
            a = var1.getApplicationContext();
         }

         if (!UMUtils.isMainProgress(a)) {
            MLog.e("reportError can not be called in child process");
         } else {
            try {
               if (!this.j || !this.n) {
                  this.a(a);
               }

               this.a(a, DataHelper.convertExceptionToString(var2));
            } catch (Exception var3) {
               if (MLog.DEBUG) {
                  MLog.e(var3);
               }
            }
         }
      } else {
         UMLog.aq(com.umeng.analytics.pro.j.y, 0, "\\|");
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void a(Context var1, List<String> var2) {
      label306: {
         Throwable var10000;
         synchronized (this){} // $VF: monitorenter 
         label298:
         if (var1 == null) {
            try {
               UMLog.aq(com.umeng.analytics.pro.j.aj, 0, "\\|");
            } catch (Throwable var53) {
               var10000 = var53;
               boolean var10001 = false;
               break label298;
            }

            // $VF: monitorexit
            return;
         } else {
            label303: {
               try {
                  if (a == null) {
                     a = var1.getApplicationContext();
                  }
               } catch (Throwable var58) {
                  var10000 = var58;
                  boolean var60 = false;
                  break label303;
               }

               try {
                  if (!UMUtils.isMainProgress(a)) {
                     MLog.e("setFirstLaunchEvent can not be called in child process");
                     break label306;
                  }
               } catch (Throwable var56) {
                  var10000 = var56;
                  boolean var61 = false;
                  break label303;
               }

               label292: {
                  try {
                     if (this.j && this.n) {
                        break label292;
                     }
                  } catch (Throwable var57) {
                     var10000 = var57;
                     boolean var62 = false;
                     break label303;
                  }

                  try {
                     this.a(a);
                  } catch (Throwable var55) {
                     var10000 = var55;
                     boolean var63 = false;
                     break label303;
                  }
               }

               label283:
               try {
                  com.umeng.analytics.pro.s.a(a).a(var2);
                  return;
               } catch (Throwable var54) {
                  var10000 = var54;
                  boolean var64 = false;
                  break label283;
               }
            }
         }

         Throwable var59 = var10000;

         try {
            MLog.e(var59);
         } finally {
            // $VF: monitorexit
         }

         return;
      }

      // $VF: monitorexit
   }

   public void a(Context param1, JSONObject param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: monitorenter
      // 002: aload 1
      // 003: ifnonnull 013
      // 006: getstatic com/umeng/analytics/pro/j.al Ljava/lang/String;
      // 009: bipush 0
      // 00a: ldc_w "\\|"
      // 00d: invokestatic com/umeng/commonsdk/debug/UMLog.aq (Ljava/lang/String;ILjava/lang/String;)V
      // 010: aload 0
      // 011: monitorexit
      // 012: return
      // 013: getstatic com/umeng/analytics/b.a Landroid/content/Context;
      // 016: ifnonnull 020
      // 019: aload 1
      // 01a: invokevirtual android/content/Context.getApplicationContext ()Landroid/content/Context;
      // 01d: putstatic com/umeng/analytics/b.a Landroid/content/Context;
      // 020: getstatic com/umeng/analytics/b.a Landroid/content/Context;
      // 023: invokestatic com/umeng/commonsdk/utils/UMUtils.isMainProgress (Landroid/content/Context;)Z
      // 026: ifne 032
      // 029: ldc_w "registerPreProperties can not be called in child process"
      // 02c: invokestatic com/umeng/commonsdk/statistics/common/MLog.e (Ljava/lang/String;)V
      // 02f: aload 0
      // 030: monitorexit
      // 031: return
      // 032: aload 0
      // 033: getfield com/umeng/analytics/b.j Z
      // 036: ifeq 040
      // 039: aload 0
      // 03a: getfield com/umeng/analytics/b.n Z
      // 03d: ifne 047
      // 040: aload 0
      // 041: getstatic com/umeng/analytics/b.a Landroid/content/Context;
      // 044: invokevirtual com/umeng/analytics/b.a (Landroid/content/Context;)V
      // 047: aload 0
      // 048: getfield com/umeng/analytics/b.m Lorg/json/JSONObject;
      // 04b: ifnonnull 05b
      // 04e: new org/json/JSONObject
      // 051: astore 1
      // 052: aload 1
      // 053: invokespecial org/json/JSONObject.<init> ()V
      // 056: aload 0
      // 057: aload 1
      // 058: putfield com/umeng/analytics/b.m Lorg/json/JSONObject;
      // 05b: aload 2
      // 05c: ifnull 118
      // 05f: aload 2
      // 060: invokevirtual org/json/JSONObject.length ()I
      // 063: istore 3
      // 064: iload 3
      // 065: ifgt 06b
      // 068: goto 118
      // 06b: aconst_null
      // 06c: astore 1
      // 06d: new org/json/JSONObject
      // 070: astore 5
      // 072: aload 5
      // 074: aload 0
      // 075: getfield com/umeng/analytics/b.m Lorg/json/JSONObject;
      // 078: invokevirtual org/json/JSONObject.toString ()Ljava/lang/String;
      // 07b: invokespecial org/json/JSONObject.<init> (Ljava/lang/String;)V
      // 07e: aload 5
      // 080: astore 1
      // 081: goto 086
      // 084: astore 5
      // 086: aload 1
      // 087: astore 5
      // 089: aload 1
      // 08a: ifnonnull 097
      // 08d: new org/json/JSONObject
      // 090: astore 5
      // 092: aload 5
      // 094: invokespecial org/json/JSONObject.<init> ()V
      // 097: aload 2
      // 098: invokevirtual org/json/JSONObject.keys ()Ljava/util/Iterator;
      // 09b: astore 1
      // 09c: aload 1
      // 09d: ifnull 0ef
      // 0a0: aload 1
      // 0a1: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0a6: istore 4
      // 0a8: iload 4
      // 0aa: ifeq 0ef
      // 0ad: aload 1
      // 0ae: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0b3: invokevirtual java/lang/Object.toString ()Ljava/lang/String;
      // 0b6: astore 6
      // 0b8: aload 2
      // 0b9: aload 6
      // 0bb: invokevirtual org/json/JSONObject.get (Ljava/lang/String;)Ljava/lang/Object;
      // 0be: astore 7
      // 0c0: aload 0
      // 0c1: aload 6
      // 0c3: aload 7
      // 0c5: invokespecial com/umeng/analytics/b.b (Ljava/lang/String;Ljava/lang/Object;)Z
      // 0c8: istore 4
      // 0ca: iload 4
      // 0cc: ifne 0d2
      // 0cf: aload 0
      // 0d0: monitorexit
      // 0d1: return
      // 0d2: aload 5
      // 0d4: aload 6
      // 0d6: aload 7
      // 0d8: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 0db: pop
      // 0dc: aload 5
      // 0de: invokevirtual org/json/JSONObject.length ()I
      // 0e1: bipush 10
      // 0e3: if_icmple 0a0
      // 0e6: ldc_w "please check propertics, size overlength!"
      // 0e9: invokestatic com/umeng/commonsdk/statistics/common/MLog.e (Ljava/lang/String;)V
      // 0ec: aload 0
      // 0ed: monitorexit
      // 0ee: return
      // 0ef: aload 0
      // 0f0: aload 5
      // 0f2: putfield com/umeng/analytics/b.m Lorg/json/JSONObject;
      // 0f5: aload 0
      // 0f6: getfield com/umeng/analytics/b.m Lorg/json/JSONObject;
      // 0f9: invokevirtual org/json/JSONObject.length ()I
      // 0fc: ifle 115
      // 0ff: getstatic com/umeng/analytics/b.a Landroid/content/Context;
      // 102: astore 1
      // 103: aload 1
      // 104: sipush 8199
      // 107: aload 1
      // 108: invokestatic com/umeng/analytics/CoreProtocol.getInstance (Landroid/content/Context;)Lcom/umeng/analytics/CoreProtocol;
      // 10b: aload 0
      // 10c: getfield com/umeng/analytics/b.m Lorg/json/JSONObject;
      // 10f: invokevirtual org/json/JSONObject.toString ()Ljava/lang/String;
      // 112: invokestatic com/umeng/commonsdk/framework/UMWorkDispatch.sendEvent (Landroid/content/Context;ILcom/umeng/commonsdk/framework/UMLogDataProtocol;Ljava/lang/Object;)V
      // 115: aload 0
      // 116: monitorexit
      // 117: return
      // 118: getstatic com/umeng/analytics/pro/j.am Ljava/lang/String;
      // 11b: bipush 0
      // 11c: ldc_w "\\|"
      // 11f: invokestatic com/umeng/commonsdk/debug/UMLog.aq (Ljava/lang/String;ILjava/lang/String;)V
      // 122: aload 0
      // 123: monitorexit
      // 124: return
      // 125: astore 1
      // 126: aload 0
      // 127: monitorexit
      // 128: aload 1
      // 129: athrow
      // 12a: astore 6
      // 12c: goto 0a0
   }

   public void a(ISysListener var1) {
      if (!UMUtils.isMainProgress(a)) {
         MLog.e("setSysListener can not be called in child process");
      } else {
         this.b = var1;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void a(Object var1) {
      synchronized (this){} // $VF: monitorenter 

      label169: {
         label168: {
            Context var2;
            try {
               var2 = a;
            } catch (Throwable var22) {
               boolean var10001 = false;
               break label168;
            }

            if (var2 == null) {
               // $VF: monitorexit
               return;
            }

            try {
               if (!UMUtils.isMainProgress(var2)) {
                  MLog.e("registerSuperPropertyByCoreProtocol can not be called in child process");
                  break label169;
               }
            } catch (Throwable var21) {
               boolean var25 = false;
               break label168;
            }

            label150:
            if (var1 != null) {
               try {
                  var24 = (String)var1;
                  var1 = PreferenceWrapper.getDefault(a).edit();
               } catch (Throwable var20) {
                  boolean var26 = false;
                  break label150;
               }

               if (var1 != null) {
                  label152:
                  try {
                     if (!TextUtils.isEmpty(var24)) {
                        var1.putString("sp_uapp", this.k.toString()).commit();
                     }
                  } catch (Throwable var19) {
                     boolean var27 = false;
                     break label152;
                  }
               }
            }
         }

         // $VF: monitorexit
         return;
      }

      // $VF: monitorexit
   }

   void a(String var1) {
      if (!UMUtils.isMainProgress(a)) {
         MLog.e("onPageStart can not be called in child process");
      } else {
         try {
            if (UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION != MobclickAgent.PageMode.LEGACY_AUTO) {
               this.d.a(var1);
            }
         } finally {
            return;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   void a(String var1, String var2) {
      Throwable var10000;
      label102: {
         Context var5;
         try {
            var5 = a;
         } catch (Throwable var16) {
            var10000 = var16;
            boolean var10001 = false;
            break label102;
         }

         if (var5 == null) {
            return;
         }

         try {
            if (!UMUtils.isMainProgress(var5)) {
               MLog.e("onProfileSignIn can not be called in child process");
               return;
            }
         } catch (Throwable var17) {
            var10000 = var17;
            boolean var22 = false;
            break label102;
         }

         label89:
         try {
            long var3 = System.currentTimeMillis();
            JSONObject var21 = new JSONObject();
            var21.put("provider", var1);
            var21.put("uid", var2);
            var21.put("ts", var3);
            Context var19 = a;
            UMWorkDispatch.sendEvent(var19, 4101, CoreProtocol.getInstance(var19), var21);
            Context var20 = a;
            UMWorkDispatch.sendEvent(var20, 4356, CoreProtocol.getInstance(var20), var21);
            return;
         } catch (Throwable var15) {
            var10000 = var15;
            boolean var23 = false;
            break label89;
         }
      }

      Throwable var18 = var10000;
      if (MLog.DEBUG) {
         MLog.e(" Excepthon  in  onProfileSignIn", var18);
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   @Override
   public void a(Throwable var1) {
      Exception var10000;
      label122: {
         Context var2;
         try {
            var2 = a;
         } catch (Exception var15) {
            var10000 = var15;
            boolean var10001 = false;
            break label122;
         }

         if (var2 == null) {
            return;
         }

         try {
            if (!UMUtils.isMainProgress(var2)) {
               MLog.e("onAppCrash can not be called in child process");
               return;
            }
         } catch (Exception var14) {
            var10000 = var14;
            boolean var23 = false;
            break label122;
         }

         try {
            if (!AnalyticsConfig.enable) {
               return;
            }
         } catch (Exception var16) {
            var10000 = var16;
            boolean var24 = false;
            break label122;
         }

         try {
            var18 = this.d;
         } catch (Exception var13) {
            var10000 = var13;
            boolean var25 = false;
            break label122;
         }

         if (var18 != null) {
            try {
               var18.b();
            } catch (Exception var12) {
               var10000 = var12;
               boolean var26 = false;
               break label122;
            }
         }

         try {
            com.umeng.analytics.pro.l.a(a, "onAppCrash");
            var19 = this.e;
         } catch (Exception var11) {
            var10000 = var11;
            boolean var27 = false;
            break label122;
         }

         if (var19 != null) {
            try {
               var19.b();
            } catch (Exception var10) {
               var10000 = var10;
               boolean var28 = false;
               break label122;
            }
         }

         try {
            var20 = this.g;
         } catch (Exception var9) {
            var10000 = var9;
            boolean var29 = false;
            break label122;
         }

         if (var20 != null) {
            try {
               var20.c();
            } catch (Exception var8) {
               var10000 = var8;
               boolean var30 = false;
               break label122;
            }
         }

         try {
            var21 = this.f;
         } catch (Exception var7) {
            var10000 = var7;
            boolean var31 = false;
            break label122;
         }

         if (var21 != null) {
            try {
               var21.c(a, System.currentTimeMillis());
            } catch (Exception var6) {
               var10000 = var6;
               boolean var32 = false;
               break label122;
            }
         }

         if (var1 != null) {
            try {
               JSONObject var22 = new JSONObject();
               var22.put("ts", System.currentTimeMillis());
               var22.put("error_source", 1);
               var22.put("context", DataHelper.convertExceptionToString(var1));
               com.umeng.analytics.pro.i.a(a).a(this.f.c(), var22.toString(), 1);
            } catch (Exception var5) {
               var10000 = var5;
               boolean var33 = false;
               break label122;
            }
         }

         try {
            com.umeng.analytics.pro.o.a(a).d();
            com.umeng.analytics.pro.v.a(a);
            if (UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION == MobclickAgent.PageMode.AUTO) {
               com.umeng.analytics.pro.l.c(a);
            }
         } catch (Exception var4) {
            var10000 = var4;
            boolean var34 = false;
            break label122;
         }

         try {
            PreferenceWrapper.getDefault(a).edit().commit();
            return;
         } catch (Exception var3) {
            var10000 = var3;
            boolean var35 = false;
         }
      }

      Exception var17 = var10000;
      if (MLog.DEBUG) {
         MLog.e("Exception in onAppCrash", var17);
      }
   }

   void a(GL10 var1) {
      String[] var2 = UMUtils.getGPU(var1);
      if (var2.length == 2) {
         AnalyticsConfig.GPU_VENDER = var2[0];
         AnalyticsConfig.GPU_RENDERER = var2[1];
      }
   }

   void a(boolean var1) {
      Context var2 = a;
      if (var2 != null) {
         if (!UMUtils.isMainProgress(var2)) {
            MLog.e("setCatchUncaughtExceptions can not be called in child process");
         } else {
            if (!AnalyticsConfig.CHANGE_CATCH_EXCEPTION_NOTALLOW) {
               AnalyticsConfig.CATCH_EXCEPTION = var1;
            }
         }
      }
   }

   public JSONObject b() {
      return this.k;
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   void b(Context var1) {
      if (var1 == null) {
         MLog.e("unexpected null context in onResume");
      } else if (UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION != MobclickAgent.PageMode.AUTO) {
         if (a == null) {
            a = var1.getApplicationContext();
         }

         if (!UMUtils.isMainProgress(a)) {
            MLog.e("onResume can not be called in child process");
         } else {
            if (UMConfigure.isDebugLog() && !(var1 instanceof Activity)) {
               UMLog.aq(com.umeng.analytics.pro.j.o, 2, "\\|");
            }

            try {
               if (!this.j || !this.n) {
                  this.a(var1);
               }

               if (UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION != MobclickAgent.PageMode.LEGACY_MANUAL) {
                  this.e.a(var1.getClass().getName());
               }

               this.h();
               if (UMConfigure.isDebugLog() && var1 instanceof Activity) {
                  q = var1.getClass().getName();
               }
            } catch (Throwable var3) {
               MLog.e("Exception occurred in Mobclick.onResume(). ", var3);
               return;
            }
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void b(Context var1, String var2) {
      Throwable var10000;
      if (var1 == null) {
         label310:
         try {
            UMLog.aq("MobclickAgent.onDeepLinkReceived方法Context参数不能为null。|参数Context需要指定ApplicationContext值。", 0, "\\|");
            return;
         } catch (Throwable var52) {
            var10000 = var52;
            boolean var66 = false;
            break label310;
         }
      } else {
         label339: {
            try {
               if (a == null) {
                  a = var1.getApplicationContext();
               }
            } catch (Throwable var56) {
               var10000 = var56;
               boolean var10001 = false;
               break label339;
            }

            try {
               if (!UMUtils.isMainProgress(a)) {
                  MLog.e("onDeepLinkReceived can not be called in child process");
                  return;
               }
            } catch (Throwable var55) {
               var10000 = var55;
               boolean var61 = false;
               break label339;
            }

            label331: {
               try {
                  if (this.j && this.n) {
                     break label331;
                  }
               } catch (Throwable var58) {
                  var10000 = var58;
                  boolean var62 = false;
                  break label339;
               }

               try {
                  this.a(a);
               } catch (Throwable var54) {
                  var10000 = var54;
                  boolean var63 = false;
                  break label339;
               }
            }

            try {
               if (!TextUtils.isEmpty(var2)) {
                  HashMap var59 = new HashMap();
                  var59.put("_$!link", var2);
                  this.a(a, "_$!deep_link", var59, -1L, false);
                  return;
               }
            } catch (Throwable var57) {
               var10000 = var57;
               boolean var64 = false;
               break label339;
            }

            label313:
            try {
               UMLog.aq("MobclickAgent.onDeepLinkReceived方法link参数不能为null，也不能为空字符串。|参数link必须为非空字符串。", 0, "\\|");
               return;
            } catch (Throwable var53) {
               var10000 = var53;
               boolean var65 = false;
               break label313;
            }
         }
      }

      Throwable var60 = var10000;
      if (MLog.DEBUG) {
         MLog.e(var60);
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void b(Object var1) {
      synchronized (this){} // $VF: monitorenter 

      label312: {
         label310: {
            Context var2;
            try {
               var2 = a;
            } catch (Throwable var43) {
               boolean var10001 = false;
               break label310;
            }

            if (var2 == null) {
               // $VF: monitorexit
               return;
            }

            try {
               if (!UMUtils.isMainProgress(var2)) {
                  MLog.e("updateNativePrePropertiesByCoreProtocol can not be called in child process");
                  break label312;
               }
            } catch (Throwable var44) {
               boolean var47 = false;
               break label310;
            }

            try {
               var46 = PreferenceWrapper.getDefault(a).edit();
            } catch (Throwable var42) {
               boolean var48 = false;
               break label310;
            }

            label291:
            if (var1 != null) {
               try {
                  var1 = var1;
               } catch (Throwable var40) {
                  boolean var49 = false;
                  break label291;
               }

               if (var46 != null) {
                  label283:
                  try {
                     if (!TextUtils.isEmpty(var1)) {
                        var46.putString("prepp_uapp", var1).commit();
                     }
                  } catch (Throwable var39) {
                     boolean var50 = false;
                     break label283;
                  }
               }
            } else if (var46 != null) {
               label289:
               try {
                  var46.remove("prepp_uapp").commit();
               } catch (Throwable var41) {
                  boolean var51 = false;
                  break label289;
               }
            }
         }

         // $VF: monitorexit
         return;
      }

      // $VF: monitorexit
   }

   void b(String var1) {
      if (!UMUtils.isMainProgress(a)) {
         MLog.e("onPageEnd can not be called in child process");
      } else {
         try {
            if (UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION != MobclickAgent.PageMode.LEGACY_AUTO) {
               this.d.b(var1);
            }
         } finally {
            return;
         }
      }
   }

   public JSONObject c() {
      return this.m;
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   void c(Context var1) {
      if (var1 == null) {
         UMLog.aq(com.umeng.analytics.pro.j.p, 0, "\\|");
      } else if (UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION != MobclickAgent.PageMode.AUTO) {
         if (a == null) {
            a = var1.getApplicationContext();
         }

         if (!UMUtils.isMainProgress(a)) {
            MLog.e("onPause can not be called in child process");
         } else {
            if (UMConfigure.isDebugLog() && !(var1 instanceof Activity)) {
               UMLog.aq(com.umeng.analytics.pro.j.q, 2, "\\|");
            }

            label84:
            try {
               if (!this.j || !this.n) {
                  this.a(var1);
               }

               if (UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION != MobclickAgent.PageMode.LEGACY_MANUAL) {
                  this.e.b(var1.getClass().getName());
               }

               this.i();
            } catch (Throwable var4) {
               if (MLog.DEBUG) {
                  MLog.e("Exception occurred in Mobclick.onRause(). ", var4);
               }
               break label84;
            }

            if (UMConfigure.isDebugLog() && var1 instanceof Activity) {
               r = var1.getClass().getName();
            }
         }
      }
   }

   void c(Context var1, String var2) {
      if (var1 == null) {
         UMLog.aq("MobclickAgent.setSecret方法参数context不能为null|参数Context需要指定ApplicationContext值。", 0, "\\|");
      } else {
         if (a == null) {
            a = var1.getApplicationContext();
         }

         if (!UMUtils.isMainProgress(a)) {
            MLog.e("setSecret can not be called in child process");
         } else {
            if (!this.j || !this.n) {
               this.a(a);
            }

            AnalyticsConfig.a(a, var2);
         }
      }
   }

   public JSONObject d() {
      return this.l;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   void d(Context var1) {
      if (var1 != null) {
         try {
            if (a == null) {
               a = var1.getApplicationContext();
            }
         } catch (Throwable var183) {
            boolean var10001 = false;
            return;
         }

         try {
            if (!UMUtils.isMainProgress(a)) {
               MLog.e("onKillProcess can not be called in child process");
               return;
            }
         } catch (Throwable var184) {
            boolean var189 = false;
            return;
         }

         l var2;
         try {
            var2 = this.g;
         } catch (Throwable var182) {
            boolean var190 = false;
            return;
         }

         if (var2 != null) {
            try {
               var2.c();
            } catch (Throwable var181) {
               boolean var191 = false;
               return;
            }
         }

         try {
            com.umeng.analytics.pro.l.a(var1, "onKillProcess");
            var185 = this.e;
         } catch (Throwable var180) {
            boolean var192 = false;
            return;
         }

         if (var185 != null) {
            try {
               var185.b();
            } catch (Throwable var179) {
               boolean var193 = false;
               return;
            }
         }

         try {
            var186 = this.d;
         } catch (Throwable var178) {
            boolean var194 = false;
            return;
         }

         if (var186 != null) {
            try {
               var186.b();
            } catch (Throwable var177) {
               boolean var195 = false;
               return;
            }
         }

         try {
            var188 = a;
         } catch (Throwable var176) {
            boolean var196 = false;
            return;
         }

         if (var188 != null) {
            try {
               var187 = this.f;
            } catch (Throwable var175) {
               boolean var197 = false;
               return;
            }

            if (var187 != null) {
               try {
                  var187.c(var188, System.currentTimeMillis());
               } catch (Throwable var174) {
                  boolean var198 = false;
                  return;
               }
            }

            try {
               com.umeng.analytics.pro.o.a(a).d();
               com.umeng.analytics.pro.v.a(a);
               if (UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION == MobclickAgent.PageMode.AUTO) {
                  com.umeng.analytics.pro.l.c(a);
               }
            } catch (Throwable var173) {
               boolean var199 = false;
               return;
            }

            try {
               PreferenceWrapper.getDefault(a).edit().commit();
            } catch (Throwable var172) {
               boolean var200 = false;
               return;
            }
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void d(Context var1, String var2) {
      label685: {
         label684: {
            label691: {
               Throwable var10000;
               synchronized (this){} // $VF: monitorenter 
               label681:
               if (var1 == null) {
                  try {
                     UMLog.aq(com.umeng.analytics.pro.j.ah, 0, "\\|");
                  } catch (Throwable var104) {
                     var10000 = var104;
                     boolean var10001 = false;
                     break label681;
                  }

                  // $VF: monitorexit
                  return;
               } else {
                  label688: {
                     try {
                        if (a == null) {
                           a = var1.getApplicationContext();
                        }
                     } catch (Throwable var112) {
                        var10000 = var112;
                        boolean var116 = false;
                        break label688;
                     }

                     try {
                        if (!UMUtils.isMainProgress(a)) {
                           MLog.e("unregisterSuperProperty can not be called in child process");
                           break label685;
                        }
                     } catch (Throwable var111) {
                        var10000 = var111;
                        boolean var117 = false;
                        break label688;
                     }

                     label673: {
                        try {
                           if (this.j && this.n) {
                              break label673;
                           }
                        } catch (Throwable var110) {
                           var10000 = var110;
                           boolean var118 = false;
                           break label688;
                        }

                        try {
                           this.a(a);
                        } catch (Throwable var109) {
                           var10000 = var109;
                           boolean var119 = false;
                           break label688;
                        }
                     }

                     try {
                        if (TextUtils.isEmpty(var2)) {
                           UMLog.aq(com.umeng.analytics.pro.j.ag, 0, "\\|");
                           break label684;
                        }
                     } catch (Throwable var107) {
                        var10000 = var107;
                        boolean var120 = false;
                        break label688;
                     }

                     try {
                        if (!var2.equals("umsp_1") && !var2.equals("umsp_2") && !var2.equals("umsp_3") && !var2.equals("umsp_4") && !var2.equals("umsp_5")) {
                           MLog.e("please check key or value, must be correct!");
                           break label691;
                        }
                     } catch (Throwable var108) {
                        var10000 = var108;
                        boolean var121 = false;
                        break label688;
                     }

                     try {
                        if (this.k == null) {
                           JSONObject var113 = new JSONObject();
                           this.k = var113;
                        }
                     } catch (Throwable var106) {
                        var10000 = var106;
                        boolean var122 = false;
                        break label688;
                     }

                     label655:
                     try {
                        if (this.k.has(var2)) {
                           this.k.remove(var2);
                           var1 = a;
                           UMWorkDispatch.sendEvent(var1, 8197, CoreProtocol.getInstance(var1), var2);
                        }

                        return;
                     } catch (Throwable var105) {
                        var10000 = var105;
                        boolean var123 = false;
                        break label655;
                     }
                  }
               }

               Throwable var114 = var10000;

               try {
                  var114.printStackTrace();
               } finally {
                  // $VF: monitorexit
               }

               return;
            }

            // $VF: monitorexit
            return;
         }

         // $VF: monitorexit
         return;
      }

      // $VF: monitorexit
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public Object e(Context var1, String var2) {
      label414: {
         label413: {
            label412: {
               label417: {
                  synchronized (this){} // $VF: monitorenter 
                  label409:
                  if (var1 == null) {
                     try {
                        UMLog.aq(com.umeng.analytics.pro.j.ai, 0, "\\|");
                     } catch (Throwable var52) {
                        boolean var10001 = false;
                        break label409;
                     }

                     // $VF: monitorexit
                     return null;
                  } else {
                     label416: {
                        try {
                           if (a == null) {
                              a = var1.getApplicationContext();
                           }
                        } catch (Throwable var58) {
                           boolean var61 = false;
                           break label416;
                        }

                        try {
                           if (!UMUtils.isMainProgress(a)) {
                              MLog.e("getSuperProperty can not be called in child process");
                              break label414;
                           }
                        } catch (Throwable var57) {
                           boolean var62 = false;
                           break label416;
                        }

                        try {
                           if (TextUtils.isEmpty(var2)) {
                              UMLog.aq(com.umeng.analytics.pro.j.ag, 0, "\\|");
                              break label413;
                           }
                        } catch (Throwable var56) {
                           boolean var63 = false;
                           break label416;
                        }

                        try {
                           if (!var2.equals("umsp_1") && !var2.equals("umsp_2") && !var2.equals("umsp_3") && !var2.equals("umsp_4") && !var2.equals("umsp_5")) {
                              MLog.e("please check key or value, must be correct!");
                              break label412;
                           }
                        } catch (Throwable var54) {
                           boolean var64 = false;
                           break label416;
                        }

                        try {
                           if (this.k != null) {
                              if (this.k.has(var2)) {
                                 var60 = this.k.opt(var2);
                                 break label417;
                              }
                              break label416;
                           }
                        } catch (Throwable var55) {
                           boolean var65 = false;
                           break label416;
                        }

                        label391:
                        try {
                           JSONObject var59 = new JSONObject();
                           this.k = var59;
                        } catch (Throwable var53) {
                           boolean var66 = false;
                           break label391;
                        }
                     }
                  }

                  // $VF: monitorexit
                  return null;
               }

               // $VF: monitorexit
               return var60;
            }

            // $VF: monitorexit
            return null;
         }

         // $VF: monitorexit
         return null;
      }

      // $VF: monitorexit
      return null;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public String e(Context var1) {
      label203: {
         label206: {
            synchronized (this){} // $VF: monitorenter 
            label200:
            if (var1 == null) {
               try {
                  UMLog.aq(com.umeng.analytics.pro.j.ai, 0, "\\|");
               } catch (Throwable var27) {
                  boolean var10001 = false;
                  break label200;
               }

               // $VF: monitorexit
               return null;
            } else {
               label205: {
                  try {
                     if (a == null) {
                        a = var1.getApplicationContext();
                     }
                  } catch (Throwable var31) {
                     boolean var34 = false;
                     break label205;
                  }

                  try {
                     if (!UMUtils.isMainProgress(a)) {
                        MLog.e("getSuperProperties can not be called in child process");
                        break label203;
                     }
                  } catch (Throwable var29) {
                     boolean var35 = false;
                     break label205;
                  }

                  try {
                     if (this.k != null) {
                        var33 = this.k.toString();
                        break label206;
                     }
                  } catch (Throwable var30) {
                     boolean var36 = false;
                     break label205;
                  }

                  label188:
                  try {
                     JSONObject var32 = new JSONObject();
                     this.k = var32;
                  } catch (Throwable var28) {
                     boolean var37 = false;
                     break label188;
                  }
               }
            }

            // $VF: monitorexit
            return null;
         }

         // $VF: monitorexit
         return var33;
      }

      // $VF: monitorexit
      return null;
   }

   public void e() {
      this.l = null;
   }

   public String f() {
      if (!UMUtils.isMainProgress(a)) {
         MLog.e("getOnResumedActivityName can not be called in child process");
         return null;
      } else {
         return q;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void f(Context var1) {
      label274: {
         Throwable var10000;
         synchronized (this){} // $VF: monitorenter 
         label268:
         if (var1 == null) {
            try {
               UMLog.aq(com.umeng.analytics.pro.j.ah, 0, "\\|");
            } catch (Throwable var38) {
               var10000 = var38;
               boolean var51 = false;
               break label268;
            }

            // $VF: monitorexit
            return;
         } else {
            label273: {
               try {
                  if (a == null) {
                     a = var1.getApplicationContext();
                  }
               } catch (Throwable var42) {
                  var10000 = var42;
                  boolean var10001 = false;
                  break label273;
               }

               try {
                  if (!UMUtils.isMainProgress(a)) {
                     MLog.e("clearSuperProperties can not be called in child process");
                     break label274;
                  }
               } catch (Throwable var43) {
                  var10000 = var43;
                  boolean var47 = false;
                  break label273;
               }

               label256: {
                  try {
                     if (this.j && this.n) {
                        break label256;
                     }
                  } catch (Throwable var41) {
                     var10000 = var41;
                     boolean var48 = false;
                     break label273;
                  }

                  try {
                     this.a(a);
                  } catch (Throwable var40) {
                     var10000 = var40;
                     boolean var49 = false;
                     break label273;
                  }
               }

               try {
                  JSONObject var44 = new JSONObject();
                  this.k = var44;
                  var1 = a;
                  UMWorkDispatch.sendEvent(var1, 8196, CoreProtocol.getInstance(var1), null);
               } catch (Throwable var39) {
                  var10000 = var39;
                  boolean var50 = false;
                  break label273;
               }

               // $VF: monitorexit
               return;
            }
         }

         Throwable var46 = var10000;
         // $VF: monitorexit
         throw var46;
      }

      // $VF: monitorexit
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void f(Context var1, String var2) {
      label686: {
         Throwable var10000;
         synchronized (this){} // $VF: monitorenter 
         label679:
         if (var1 == null) {
            try {
               UMLog.aq(com.umeng.analytics.pro.j.an, 0, "\\|");
            } catch (Throwable var103) {
               var10000 = var103;
               boolean var124 = false;
               break label679;
            }

            // $VF: monitorexit
            return;
         } else {
            label685: {
               try {
                  if (a == null) {
                     a = var1.getApplicationContext();
                  }
               } catch (Throwable var111) {
                  var10000 = var111;
                  boolean var10001 = false;
                  break label685;
               }

               try {
                  if (!UMUtils.isMainProgress(a)) {
                     MLog.e("unregisterPreProperty can not be called in child process");
                     break label686;
                  }
               } catch (Throwable var112) {
                  var10000 = var112;
                  boolean var116 = false;
                  break label685;
               }

               label667: {
                  try {
                     if (this.j && this.n) {
                        break label667;
                     }
                  } catch (Throwable var110) {
                     var10000 = var110;
                     boolean var117 = false;
                     break label685;
                  }

                  try {
                     this.a(a);
                  } catch (Throwable var109) {
                     var10000 = var109;
                     boolean var118 = false;
                     break label685;
                  }
               }

               try {
                  if (this.m == null) {
                     JSONObject var113 = new JSONObject();
                     this.m = var113;
                  }
               } catch (Throwable var108) {
                  var10000 = var108;
                  boolean var119 = false;
                  break label685;
               }

               label684: {
                  if (var2 != null) {
                     try {
                        if (var2.length() > 0) {
                           break label684;
                        }
                     } catch (Throwable var107) {
                        var10000 = var107;
                        boolean var120 = false;
                        break label685;
                     }
                  }

                  try {
                     MLog.e("please check propertics, property is null!");
                  } catch (Throwable var106) {
                     var10000 = var106;
                     boolean var121 = false;
                     break label685;
                  }

                  // $VF: monitorexit
                  return;
               }

               label643: {
                  try {
                     if (this.m.has(var2)) {
                        this.m.remove(var2);
                        var1 = a;
                        UMWorkDispatch.sendEvent(var1, 8200, CoreProtocol.getInstance(var1), this.m.toString());
                        break label643;
                     }
                  } catch (Throwable var105) {
                     var10000 = var105;
                     boolean var122 = false;
                     break label685;
                  }

                  try {
                     if (UMConfigure.isDebugLog()) {
                        UMLog.aq(com.umeng.analytics.pro.j.ao, 0, "\\|");
                     }
                  } catch (Throwable var104) {
                     var10000 = var104;
                     boolean var123 = false;
                     break label685;
                  }
               }

               // $VF: monitorexit
               return;
            }
         }

         Throwable var115 = var10000;
         // $VF: monitorexit
         throw var115;
      }

      // $VF: monitorexit
   }

   public String g() {
      if (!UMUtils.isMainProgress(a)) {
         MLog.e("getOnPausedActivityName can not be called in child process");
         return null;
      } else {
         return r;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void g(Context var1) {
      label361: {
         Throwable var10000;
         synchronized (this){} // $VF: monitorenter 
         label355:
         if (var1 == null) {
            try {
               UMLog.aq(com.umeng.analytics.pro.j.ap, 0, "\\|");
            } catch (Throwable var51) {
               var10000 = var51;
               boolean var66 = false;
               break label355;
            }

            // $VF: monitorexit
            return;
         } else {
            label360: {
               try {
                  if (a == null) {
                     a = var1.getApplicationContext();
                  }
               } catch (Throwable var56) {
                  var10000 = var56;
                  boolean var10001 = false;
                  break label360;
               }

               try {
                  if (!UMUtils.isMainProgress(a)) {
                     MLog.e("clearPreProperties can not be called in child process");
                     break label361;
                  }
               } catch (Throwable var57) {
                  var10000 = var57;
                  boolean var61 = false;
                  break label360;
               }

               label343: {
                  try {
                     if (this.j && this.n) {
                        break label343;
                     }
                  } catch (Throwable var55) {
                     var10000 = var55;
                     boolean var62 = false;
                     break label360;
                  }

                  try {
                     this.a(a);
                  } catch (Throwable var54) {
                     var10000 = var54;
                     boolean var63 = false;
                     break label360;
                  }
               }

               try {
                  if (this.m.length() > 0) {
                     var1 = a;
                     UMWorkDispatch.sendEvent(var1, 8201, CoreProtocol.getInstance(var1), null);
                  }
               } catch (Throwable var53) {
                  var10000 = var53;
                  boolean var64 = false;
                  break label360;
               }

               try {
                  JSONObject var59 = new JSONObject();
                  this.m = var59;
               } catch (Throwable var52) {
                  var10000 = var52;
                  boolean var65 = false;
                  break label360;
               }

               // $VF: monitorexit
               return;
            }
         }

         Throwable var60 = var10000;
         // $VF: monitorexit
         throw var60;
      }

      // $VF: monitorexit
   }

   public JSONObject h(Context param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: monitorenter
      // 02: aload 1
      // 03: ifnonnull 14
      // 06: getstatic com/umeng/analytics/pro/j.aq Ljava/lang/String;
      // 09: bipush 0
      // 0a: ldc_w "\\|"
      // 0d: invokestatic com/umeng/commonsdk/debug/UMLog.aq (Ljava/lang/String;ILjava/lang/String;)V
      // 10: aload 0
      // 11: monitorexit
      // 12: aconst_null
      // 13: areturn
      // 14: getstatic com/umeng/analytics/b.a Landroid/content/Context;
      // 17: ifnonnull 21
      // 1a: aload 1
      // 1b: invokevirtual android/content/Context.getApplicationContext ()Landroid/content/Context;
      // 1e: putstatic com/umeng/analytics/b.a Landroid/content/Context;
      // 21: getstatic com/umeng/analytics/b.a Landroid/content/Context;
      // 24: invokestatic com/umeng/commonsdk/utils/UMUtils.isMainProgress (Landroid/content/Context;)Z
      // 27: ifne 34
      // 2a: ldc_w "getPreProperties can not be called in child process"
      // 2d: invokestatic com/umeng/commonsdk/statistics/common/MLog.e (Ljava/lang/String;)V
      // 30: aload 0
      // 31: monitorexit
      // 32: aconst_null
      // 33: areturn
      // 34: aload 0
      // 35: getfield com/umeng/analytics/b.j Z
      // 38: ifeq 42
      // 3b: aload 0
      // 3c: getfield com/umeng/analytics/b.n Z
      // 3f: ifne 49
      // 42: aload 0
      // 43: getstatic com/umeng/analytics/b.a Landroid/content/Context;
      // 46: invokevirtual com/umeng/analytics/b.a (Landroid/content/Context;)V
      // 49: aload 0
      // 4a: getfield com/umeng/analytics/b.m Lorg/json/JSONObject;
      // 4d: ifnonnull 5d
      // 50: new org/json/JSONObject
      // 53: astore 1
      // 54: aload 1
      // 55: invokespecial org/json/JSONObject.<init> ()V
      // 58: aload 0
      // 59: aload 1
      // 5a: putfield com/umeng/analytics/b.m Lorg/json/JSONObject;
      // 5d: new org/json/JSONObject
      // 60: astore 3
      // 61: aload 3
      // 62: invokespecial org/json/JSONObject.<init> ()V
      // 65: aload 0
      // 66: getfield com/umeng/analytics/b.m Lorg/json/JSONObject;
      // 69: invokevirtual org/json/JSONObject.length ()I
      // 6c: istore 2
      // 6d: aload 3
      // 6e: astore 1
      // 6f: iload 2
      // 70: ifle 82
      // 73: new org/json/JSONObject
      // 76: astore 1
      // 77: aload 1
      // 78: aload 0
      // 79: getfield com/umeng/analytics/b.m Lorg/json/JSONObject;
      // 7c: invokevirtual org/json/JSONObject.toString ()Ljava/lang/String;
      // 7f: invokespecial org/json/JSONObject.<init> (Ljava/lang/String;)V
      // 82: aload 0
      // 83: monitorexit
      // 84: aload 1
      // 85: areturn
      // 86: astore 1
      // 87: aload 0
      // 88: monitorexit
      // 89: aload 1
      // 8a: athrow
      // 8b: astore 1
      // 8c: aload 3
      // 8d: astore 1
      // 8e: goto 82
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void h() {
      Context var3;
      try {
         var3 = a;
      } catch (Throwable var32) {
         boolean var10001 = false;
         return;
      }

      if (var3 != null) {
         try {
            if (!UMUtils.isMainProgress(var3)) {
               MLog.e("onStartSessionInternal can not be called in child process");
               return;
            }
         } catch (Throwable var33) {
            boolean var37 = false;
            return;
         }

         try {
            long var1 = System.currentTimeMillis();
            var3 = a;
            UMWorkDispatch.sendEvent(var3, 4352, CoreProtocol.getInstance(var3), var1);
            var3 = a;
            UMWorkDispatch.sendEvent(var3, 4103, CoreProtocol.getInstance(var3), var1);
         } catch (Throwable var31) {
            boolean var38 = false;
            return;
         }
      }

      try {
         var36 = this.b;
      } catch (Throwable var30) {
         boolean var39 = false;
         return;
      }

      if (var36 != null) {
         try {
            var36.onAppResume();
         } catch (Throwable var29) {
            boolean var40 = false;
            return;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void i() {
      label110: {
         Context var1;
         try {
            var1 = a;
         } catch (Throwable var12) {
            boolean var10001 = false;
            break label110;
         }

         label94:
         if (var1 != null) {
            try {
               if (!UMUtils.isMainProgress(var1)) {
                  MLog.e("onEndSessionInternal can not be called in child process");
                  return;
               }
            } catch (Throwable var13) {
               boolean var19 = false;
               break label94;
            }

            label96:
            try {
               var1 = a;
               UMWorkDispatch.sendEvent(var1, 4104, CoreProtocol.getInstance(var1), System.currentTimeMillis());
               var1 = a;
               UMWorkDispatch.sendEvent(var1, 4100, CoreProtocol.getInstance(var1), null);
               var1 = a;
               UMWorkDispatch.sendEvent(var1, 4099, CoreProtocol.getInstance(var1), null);
               var1 = a;
               UMWorkDispatch.sendEvent(var1, 4105, CoreProtocol.getInstance(var1), null);
            } catch (Throwable var11) {
               boolean var20 = false;
               break label96;
            }
         }
      }

      ISysListener var18 = this.b;
      if (var18 != null) {
         var18.onAppPause();
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   void j() {
      Throwable var10000;
      label102: {
         Context var3;
         try {
            var3 = a;
         } catch (Throwable var15) {
            var10000 = var15;
            boolean var10001 = false;
            break label102;
         }

         if (var3 == null) {
            return;
         }

         try {
            if (!UMUtils.isMainProgress(var3)) {
               MLog.e("onProfileSignOff can not be called in child process");
               return;
            }
         } catch (Throwable var16) {
            var10000 = var16;
            boolean var20 = false;
            break label102;
         }

         label89:
         try {
            long var1 = System.currentTimeMillis();
            JSONObject var18 = new JSONObject();
            var18.put("ts", var1);
            Context var4 = a;
            UMWorkDispatch.sendEvent(var4, 4102, CoreProtocol.getInstance(var4), var18);
            var4 = a;
            UMWorkDispatch.sendEvent(var4, 4356, CoreProtocol.getInstance(var4), var18);
            return;
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var21 = false;
            break label89;
         }
      }

      Throwable var17 = var10000;
      if (MLog.DEBUG) {
         MLog.e(" Excepthon  in  onProfileSignOff", var17);
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void k() {
      synchronized (this){} // $VF: monitorenter 

      label163: {
         label162: {
            Context var1;
            try {
               var1 = a;
            } catch (Throwable var21) {
               boolean var10001 = false;
               break label162;
            }

            if (var1 == null) {
               // $VF: monitorexit
               return;
            }

            try {
               if (!UMUtils.isMainProgress(var1)) {
                  MLog.e("unregisterSuperPropertyByCoreProtocol can not be called in child process");
                  break label163;
               }
            } catch (Throwable var19) {
               boolean var24 = false;
               break label162;
            }

            try {
               if (this.k != null) {
                  Editor var23 = PreferenceWrapper.getDefault(a).edit();
                  var23.putString("sp_uapp", this.k.toString());
                  var23.commit();
                  break label162;
               }
            } catch (Throwable var20) {
               boolean var25 = false;
               break label162;
            }

            label144:
            try {
               JSONObject var22 = new JSONObject();
               this.k = var22;
            } catch (Throwable var18) {
               boolean var26 = false;
               break label144;
            }
         }

         // $VF: monitorexit
         return;
      }

      // $VF: monitorexit
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public JSONObject l() {
      synchronized (this){} // $VF: monitorenter 

      label167: {
         label166: {
            Context var1;
            try {
               var1 = a;
            } catch (Throwable var20) {
               boolean var10001 = false;
               break label166;
            }

            if (var1 == null) {
               // $VF: monitorexit
               return null;
            }

            try {
               if (!UMUtils.isMainProgress(var1)) {
                  MLog.e("getSuperPropertiesJSONObject can not be called in child process");
                  break label167;
               }
            } catch (Throwable var21) {
               boolean var24 = false;
               break label166;
            }

            label149:
            try {
               if (this.k == null) {
                  JSONObject var22 = new JSONObject();
                  this.k = var22;
               }
            } catch (Throwable var19) {
               boolean var25 = false;
               break label149;
            }
         }

         JSONObject var23;
         try {
            var23 = this.k;
         } finally {
            // $VF: monitorexit
         }

         return var23;
      }

      // $VF: monitorexit
      return null;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void m() {
      synchronized (this){} // $VF: monitorenter 

      label117: {
         label116: {
            Context var1;
            try {
               var1 = a;
            } catch (Throwable var12) {
               boolean var10001 = false;
               break label116;
            }

            label98:
            if (var1 != null) {
               try {
                  if (!UMUtils.isMainProgress(var1)) {
                     MLog.e("clearSuperPropertiesByCoreProtocol can not be called in child process");
                     break label117;
                  }
               } catch (Throwable var13) {
                  boolean var15 = false;
                  break label98;
               }

               label100:
               try {
                  Editor var14 = PreferenceWrapper.getDefault(a).edit();
                  var14.remove("sp_uapp");
                  var14.commit();
               } catch (Throwable var11) {
                  boolean var16 = false;
                  break label100;
               }
            }
         }

         // $VF: monitorexit
         return;
      }

      // $VF: monitorexit
   }

   @Override
   public void n() {
      UMRTLog.i("MobclickRT", "--->>> onIntoBackground triggered.");
      if (AnalyticsConfig.enable && FieldManager.b()) {
         if (FieldManager.allow("header_ekv_send_on_exit")) {
            if (!UMWorkDispatch.eventHasExist(8210)) {
               UMRTLog.i("MobclickRT", "--->>> 退出时发送策略 被触发！");
               Context var1 = a;
               UMWorkDispatch.sendEvent(var1, 8210, CoreProtocol.getInstance(var1), null);
            }
         } else {
            UMRTLog.i("MobclickRT", "--->>> 退出发送策略: 云控控制字关闭。功能不生效");
         }
      }
   }

   private static class a {
      private static final b a = new b();
   }
}
