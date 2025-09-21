package com.umeng.analytics.pro;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.commonsdk.debug.UMLog;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.statistics.common.HelperUtils;
import com.umeng.commonsdk.statistics.common.MLog;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class s {
   private static final String a = "fs_lc_tl_uapp";
   private static final String f = "-1";
   private static Context g;
   private final int b = 128;
   private final int c = 256;
   private final int d = 1024;
   private final int e = 10;
   private JSONObject h = null;

   private s() {
      try {
         this.b(g);
      } finally {
         return;
      }
   }

   public static s a(Context var0) {
      if (g == null && var0 != null) {
         g = var0.getApplicationContext();
      }

      return s.a.a;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private JSONObject a(Map<String, Object> var1) {
      JSONObject var9 = new JSONObject();

      try {
         var43 = var1.entrySet().iterator();
      } catch (Exception var42) {
         boolean var10001 = false;
         return var9;
      }

      while (true) {
         boolean var8;
         try {
            var8 = var43.hasNext();
         } catch (Exception var15) {
            boolean var64 = false;
            break;
         }

         if (!var8) {
            break;
         }

         Exception var10000;
         label323: {
            String var10;
            Entry var11;
            try {
               var11 = (Entry)var43.next();
               var10 = (String)var11.getKey();
            } catch (Exception var41) {
               var10000 = var41;
               boolean var65 = false;
               break label323;
            }

            if (var10 == null) {
               continue;
            }

            try {
               var10 = HelperUtils.subStr(var10, 128);
               var52 = var11.getValue();
            } catch (Exception var40) {
               var10000 = var40;
               boolean var66 = false;
               break label323;
            }

            if (var52 == null) {
               continue;
            }

            try {
               var8 = var52.getClass().isArray();
            } catch (Exception var39) {
               var10000 = var39;
               boolean var67 = false;
               break label323;
            }

            byte var5 = 0;
            byte var6 = 0;
            byte var7 = 0;
            byte var4 = 0;
            int var2 = 0;
            byte var3 = 0;
            label300:
            if (var8) {
               JSONArray var62;
               label325: {
                  try {
                     if (var52 instanceof int[]) {
                        var57 = (int[])var52;
                        var62 = new JSONArray();
                        break label325;
                     }
                  } catch (Exception var30) {
                     var10000 = var30;
                     boolean var68 = false;
                     break label300;
                  }

                  label326: {
                     try {
                        if (var52 instanceof double[]) {
                           var56 = (double[])var52;
                           var62 = new JSONArray();
                           break label326;
                        }
                     } catch (Exception var29) {
                        var10000 = var29;
                        boolean var69 = false;
                        break label300;
                     }

                     label327: {
                        try {
                           if (var52 instanceof long[]) {
                              var60 = (long[])var52;
                              var55 = new JSONArray();
                              break label327;
                           }
                        } catch (Exception var28) {
                           var10000 = var28;
                           boolean var70 = false;
                           break label300;
                        }

                        label328: {
                           try {
                              if (var52 instanceof float[]) {
                                 var59 = (float[])var52;
                                 var54 = new JSONArray();
                                 break label328;
                              }
                           } catch (Exception var27) {
                              var10000 = var27;
                              boolean var71 = false;
                              break label300;
                           }

                           try {
                              if (!(var52 instanceof short[])) {
                                 continue;
                              }

                              var12 = (short[])var52;
                              var53 = new JSONArray();
                           } catch (Exception var26) {
                              var10000 = var26;
                              boolean var72 = false;
                              break label300;
                           }

                           var2 = var4;

                           while (true) {
                              try {
                                 if (var2 >= var12.length) {
                                    break;
                                 }

                                 var53.put(var12[var2]);
                              } catch (Exception var25) {
                                 var10000 = var25;
                                 boolean var73 = false;
                                 break label300;
                              }

                              var2++;
                           }

                           try {
                              var9.put(var10, var53);
                              continue;
                           } catch (Exception var24) {
                              var10000 = var24;
                              boolean var74 = false;
                              break label300;
                           }
                        }

                        var2 = var7;

                        while (true) {
                           try {
                              if (var2 >= var59.length) {
                                 break;
                              }

                              var54.put((double)var59[var2]);
                           } catch (Exception var23) {
                              var10000 = var23;
                              boolean var75 = false;
                              break label300;
                           }

                           var2++;
                        }

                        try {
                           var9.put(var10, var54);
                           continue;
                        } catch (Exception var22) {
                           var10000 = var22;
                           boolean var76 = false;
                           break label300;
                        }
                     }

                     var2 = var6;

                     while (true) {
                        try {
                           if (var2 >= var60.length) {
                              break;
                           }

                           var55.put(var60[var2]);
                        } catch (Exception var21) {
                           var10000 = var21;
                           boolean var77 = false;
                           break label300;
                        }

                        var2++;
                     }

                     try {
                        var9.put(var10, var55);
                        continue;
                     } catch (Exception var20) {
                        var10000 = var20;
                        boolean var78 = false;
                        break label300;
                     }
                  }

                  var2 = var5;

                  while (true) {
                     try {
                        if (var2 >= var56.length) {
                           break;
                        }

                        var62.put(var56[var2]);
                     } catch (Exception var19) {
                        var10000 = var19;
                        boolean var79 = false;
                        break label300;
                     }

                     var2++;
                  }

                  try {
                     var9.put(var10, var62);
                     continue;
                  } catch (Exception var18) {
                     var10000 = var18;
                     boolean var80 = false;
                     break label300;
                  }
               }

               var2 = var3;

               while (true) {
                  try {
                     if (var2 >= var57.length) {
                        break;
                     }

                     var62.put(var57[var2]);
                  } catch (Exception var17) {
                     var10000 = var17;
                     boolean var81 = false;
                     break label300;
                  }

                  var2++;
               }

               try {
                  var9.put(var10, var62);
                  continue;
               } catch (Exception var16) {
                  var10000 = var16;
                  boolean var82 = false;
               }
            } else {
               label329: {
                  label330: {
                     JSONArray var13;
                     List var63;
                     try {
                        if (!(var52 instanceof List)) {
                           break label330;
                        }

                        var63 = (List)var52;
                        var13 = new JSONArray();
                     } catch (Exception var38) {
                        var10000 = var38;
                        boolean var83 = false;
                        break label329;
                     }

                     while (true) {
                        label290: {
                           try {
                              if (var2 >= var63.size()) {
                                 break;
                              }

                              Object var58 = var63.get(var2);
                              if (!(var58 instanceof String)
                                 && !(var58 instanceof Long)
                                 && !(var58 instanceof Integer)
                                 && !(var58 instanceof Float)
                                 && !(var58 instanceof Double)
                                 && !(var58 instanceof Short)) {
                                 break label290;
                              }
                           } catch (Exception var37) {
                              var10000 = var37;
                              boolean var84 = false;
                              break label329;
                           }

                           try {
                              var13.put(var63.get(var2));
                           } catch (Exception var36) {
                              var10000 = var36;
                              boolean var85 = false;
                              break label329;
                           }
                        }

                        var2++;
                     }

                     try {
                        if (var13.length() > 0) {
                           var9.put(var10, var13);
                        }
                        continue;
                     } catch (Exception var31) {
                        var10000 = var31;
                        boolean var86 = false;
                        break label329;
                     }
                  }

                  try {
                     if (var52 instanceof String) {
                        var9.put(var10, HelperUtils.subStr(var52.toString(), 256));
                        continue;
                     }
                  } catch (Exception var35) {
                     var10000 = var35;
                     boolean var87 = false;
                     break label329;
                  }

                  label333: {
                     try {
                        if (!(var52 instanceof Long)
                           && !(var52 instanceof Integer)
                           && !(var52 instanceof Float)
                           && !(var52 instanceof Double)
                           && !(var52 instanceof Short)) {
                           break label333;
                        }
                     } catch (Exception var34) {
                        var10000 = var34;
                        boolean var88 = false;
                        break label329;
                     }

                     try {
                        var9.put(var10, var52);
                        continue;
                     } catch (Exception var33) {
                        var10000 = var33;
                        boolean var89 = false;
                        break label329;
                     }
                  }

                  try {
                     MLog.e("The param has not support type. please check !");
                     continue;
                  } catch (Exception var32) {
                     var10000 = var32;
                     boolean var90 = false;
                  }
               }
            }
         }

         Exception var51 = var10000;

         try {
            MLog.e(var51);
         } catch (Exception var14) {
            boolean var91 = false;
            break;
         }
      }

      return var9;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private void a() {
      JSONObject var5;
      JSONObject var6;
      String[] var16;
      try {
         String var4 = UMEnvelopeBuild.imprintProperty(g, "track_list", "");
         if (TextUtils.isEmpty(var4)) {
            return;
         }

         var16 = var4.split("!");
         var5 = new JSONObject();
         var6 = this.h;
      } catch (Exception var13) {
         boolean var10001 = false;
         return;
      }

      byte var3 = 0;
      byte var2 = 0;
      if (var6 != null) {
         int var1 = 0;

         while (true) {
            try {
               if (var1 >= var16.length) {
                  break;
               }

               String var17 = HelperUtils.subStr(var16[var1], 128);
               if (this.h.has(var17)) {
                  var5.put(var17, this.h.get(var17));
               }
            } catch (Exception var12) {
               boolean var19 = false;
               return;
            }

            var1++;
         }
      }

      try {
         var6 = new JSONObject();
         this.h = var6;
      } catch (Exception var11) {
         boolean var20 = false;
         return;
      }

      int var14 = var3;

      label89: {
         label62: {
            try {
               if (var16.length >= 10) {
                  break label62;
               }
            } catch (Exception var10) {
               boolean var21 = false;
               return;
            }

            while (true) {
               try {
                  if (var14 >= var16.length) {
                     break label89;
                  }

                  this.a(var16[var14], var5);
               } catch (Exception var9) {
                  boolean var22 = false;
                  return;
               }

               var14++;
            }
         }

         for (int var15 = var2; var15 < 10; var15++) {
            try {
               this.a(var16[var15], var5);
            } catch (Exception var8) {
               boolean var23 = false;
               return;
            }
         }
      }

      try {
         this.c(g);
      } catch (Exception var7) {
         boolean var24 = false;
      }
   }

   private void a(String var1, JSONObject var2) throws JSONException {
      var1 = HelperUtils.subStr(var1, 128);
      if (var2.has(var1)) {
         this.a(var1, (Boolean)var2.get(var1));
      } else {
         this.a(var1, false);
      }
   }

   private void a(String var1, boolean var2) {
      try {
         if (!"$st_fl".equals(var1) && !"du".equals(var1) && !"id".equals(var1) && !"ts".equals(var1) && !this.h.has(var1)) {
            this.h.put(var1, var2);
         }
      } catch (Exception var3) {
      }
   }

   private boolean a(String var1) {
      label18:
      if (var1 != null) {
         int var2;
         try {
            var2 = var1.trim().getBytes().length;
         } catch (Exception var4) {
            break label18;
         }

         if (var2 > 0 && var2 <= 128) {
            return true;
         }
      }

      StringBuilder var3 = new StringBuilder();
      var3.append("key is ");
      var3.append(var1);
      var3.append(", please check key, illegal");
      MLog.e(var3.toString());
      return false;
   }

   private void b(Context var1) {
      try {
         String var2 = PreferenceWrapper.getDefault(var1).getString("fs_lc_tl_uapp", null);
         if (!TextUtils.isEmpty(var2)) {
            JSONObject var4 = new JSONObject(var2);
            this.h = var4;
         }

         this.a();
      } catch (Exception var3) {
      }
   }

   private boolean b(String var1) {
      if (var1 == null) {
         return true;
      } else {
         label16: {
            int var2;
            try {
               var2 = var1.trim().getBytes().length;
            } catch (Exception var4) {
               break label16;
            }

            if (var2 <= 256) {
               return true;
            }
         }

         StringBuilder var3 = new StringBuilder();
         var3.append("value is ");
         var3.append(var1);
         var3.append(", please check value, illegal");
         MLog.e(var3.toString());
         return false;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private boolean b(Map<String, Object> var1) {
      label83:
      if (var1 != null) {
         try {
            if (var1.isEmpty()) {
               break label83;
            }
         } catch (Exception var10) {
            boolean var10001 = false;
            return true;
         }

         try {
            var11 = var1.entrySet().iterator();
         } catch (Exception var9) {
            boolean var12 = false;
            return true;
         }

         while (true) {
            Entry var2;
            try {
               if (!var11.hasNext()) {
                  return true;
               }

               var2 = (Entry)var11.next();
               if (!this.a((String)var2.getKey())) {
                  UMLog.aq(j.h, 0, "\\|");
                  return false;
               }
            } catch (Exception var7) {
               boolean var13 = false;
               return true;
            }

            try {
               if (var2.getValue() == null) {
                  UMLog.aq(j.i, 0, "\\|");
                  return false;
               }
            } catch (Exception var6) {
               boolean var14 = false;
               return true;
            }

            try {
               if (!(var2.getValue() instanceof String)) {
                  continue;
               }

               if ("_$!link".equals(var2.getKey())) {
                  if (!this.c(var2.getValue().toString())) {
                     UMLog.aq("MobclickAgent.onDeepLinkReceived方法link参数长度超过限制。|参数link长度不能超过1024字符。", 0, "\\|");
                     return false;
                  }
                  continue;
               }
            } catch (Exception var5) {
               boolean var15 = false;
               return true;
            }

            try {
               if ("_$!url".equals(var2.getKey())) {
                  if (!this.c(var2.getValue().toString())) {
                     UMLog.aq("url参数长度超过限制。|参数url长度不能超过1024字符。", 0, "\\|");
                     return false;
                  }
                  continue;
               }
            } catch (Exception var8) {
               boolean var16 = false;
               return true;
            }

            try {
               if (!this.b(var2.getValue().toString())) {
                  UMLog.aq(j.j, 0, "\\|");
                  return false;
               }
            } catch (Exception var4) {
               boolean var17 = false;
               return true;
            }
         }
      }

      try {
         UMLog.aq(j.g, 0, "\\|");
         return false;
      } catch (Exception var3) {
         boolean var18 = false;
         return true;
      }
   }

   private void c(Context var1) {
      try {
         if (this.h != null) {
            PreferenceWrapper.getDefault(g).edit().putString("fs_lc_tl_uapp", this.h.toString()).commit();
         }
      } finally {
         return;
      }
   }

   private boolean c(String var1) {
      if (var1 == null) {
         return true;
      } else {
         int var2;
         try {
            var2 = var1.trim().getBytes().length;
         } catch (Exception var3) {
            return false;
         }

         return var2 <= 1024;
      }
   }

   public void a(String param1, String param2, long param3, int param5, String param6) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: aload 1
      // 002: invokespecial com/umeng/analytics/pro/s.a (Ljava/lang/String;)Z
      // 005: istore 9
      // 007: iload 9
      // 009: ifeq 17b
      // 00c: aload 0
      // 00d: aload 2
      // 00e: invokespecial com/umeng/analytics/pro/s.b (Ljava/lang/String;)Z
      // 011: ifne 017
      // 014: goto 17b
      // 017: getstatic com/umeng/analytics/pro/d.aG [Ljava/lang/String;
      // 01a: invokestatic java/util/Arrays.asList ([Ljava/lang/Object;)Ljava/util/List;
      // 01d: aload 1
      // 01e: invokeinterface java/util/List.contains (Ljava/lang/Object;)Z 2
      // 023: ifeq 054
      // 026: new java/lang/StringBuilder
      // 029: astore 2
      // 02a: aload 2
      // 02b: invokespecial java/lang/StringBuilder.<init> ()V
      // 02e: aload 2
      // 02f: ldc "key is "
      // 031: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 034: pop
      // 035: aload 2
      // 036: aload 1
      // 037: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 03a: pop
      // 03b: aload 2
      // 03c: ldc ", please check key, illegal"
      // 03e: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 041: pop
      // 042: aload 2
      // 043: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 046: invokestatic com/umeng/commonsdk/statistics/common/MLog.e (Ljava/lang/String;)V
      // 049: getstatic com/umeng/analytics/pro/j.m Ljava/lang/String;
      // 04c: bipush 0
      // 04d: ldc_w "\\|"
      // 050: invokestatic com/umeng/commonsdk/debug/UMLog.aq (Ljava/lang/String;ILjava/lang/String;)V
      // 053: return
      // 054: invokestatic java/lang/System.currentTimeMillis ()J
      // 057: lstore 7
      // 059: new org/json/JSONObject
      // 05c: astore 11
      // 05e: aload 11
      // 060: invokespecial org/json/JSONObject.<init> ()V
      // 063: aload 11
      // 065: ldc "id"
      // 067: aload 1
      // 068: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 06b: pop
      // 06c: aload 11
      // 06e: ldc "ts"
      // 070: lload 7
      // 072: invokevirtual org/json/JSONObject.put (Ljava/lang/String;J)Lorg/json/JSONObject;
      // 075: pop
      // 076: lload 3
      // 077: lconst_0
      // 078: lcmp
      // 079: ifle 085
      // 07c: aload 11
      // 07e: ldc "du"
      // 080: lload 3
      // 081: invokevirtual org/json/JSONObject.put (Ljava/lang/String;J)Lorg/json/JSONObject;
      // 084: pop
      // 085: aload 11
      // 087: ldc_w "__t"
      // 08a: sipush 2049
      // 08d: invokevirtual org/json/JSONObject.put (Ljava/lang/String;I)Lorg/json/JSONObject;
      // 090: pop
      // 091: aload 2
      // 092: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 095: ifne 0a0
      // 098: aload 11
      // 09a: aload 1
      // 09b: aload 2
      // 09c: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 09f: pop
      // 0a0: getstatic com/umeng/analytics/pro/s.g Landroid/content/Context;
      // 0a3: invokestatic com/umeng/commonsdk/utils/UMUtils.isMainProgress (Landroid/content/Context;)Z
      // 0a6: ifeq 0b9
      // 0a9: invokestatic com/umeng/analytics/pro/y.a ()Lcom/umeng/analytics/pro/y;
      // 0ac: getstatic com/umeng/analytics/pro/s.g Landroid/content/Context;
      // 0af: invokestatic com/umeng/commonsdk/service/UMGlobalContext.getAppContext (Landroid/content/Context;)Landroid/content/Context;
      // 0b2: invokevirtual com/umeng/analytics/pro/y.d (Landroid/content/Context;)Ljava/lang/String;
      // 0b5: astore 2
      // 0b6: goto 0c8
      // 0b9: invokestatic com/umeng/analytics/pro/y.a ()Lcom/umeng/analytics/pro/y;
      // 0bc: getstatic com/umeng/analytics/pro/s.g Landroid/content/Context;
      // 0bf: invokestatic com/umeng/commonsdk/service/UMGlobalContext.getAppContext (Landroid/content/Context;)Landroid/content/Context;
      // 0c2: lload 7
      // 0c4: invokevirtual com/umeng/analytics/pro/y.a (Landroid/content/Context;J)Ljava/lang/String;
      // 0c7: astore 2
      // 0c8: aload 2
      // 0c9: astore 10
      // 0cb: aload 2
      // 0cc: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 0cf: ifeq 0d6
      // 0d2: ldc "-1"
      // 0d4: astore 10
      // 0d6: aload 11
      // 0d8: ldc_w "__i"
      // 0db: aload 10
      // 0dd: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 0e0: pop
      // 0e1: aload 6
      // 0e3: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 0e6: istore 9
      // 0e8: iload 9
      // 0ea: ifne 108
      // 0ed: new org/json/JSONObject
      // 0f0: astore 2
      // 0f1: aload 2
      // 0f2: aload 6
      // 0f4: invokespecial org/json/JSONObject.<init> (Ljava/lang/String;)V
      // 0f7: aload 2
      // 0f8: invokevirtual org/json/JSONObject.length ()I
      // 0fb: ifle 108
      // 0fe: aload 11
      // 100: ldc_w "_$sp"
      // 103: aload 2
      // 104: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 107: pop
      // 108: aload 11
      // 10a: ldc_w "ds"
      // 10d: bipush 0
      // 10e: invokevirtual org/json/JSONObject.put (Ljava/lang/String;I)Lorg/json/JSONObject;
      // 111: pop
      // 112: aload 11
      // 114: ldc_w "pn"
      // 117: getstatic com/umeng/analytics/pro/s.g Landroid/content/Context;
      // 11a: invokestatic com/umeng/commonsdk/service/UMGlobalContext.getInstance (Landroid/content/Context;)Lcom/umeng/commonsdk/service/UMGlobalContext;
      // 11d: getstatic com/umeng/analytics/pro/s.g Landroid/content/Context;
      // 120: invokevirtual com/umeng/commonsdk/service/UMGlobalContext.getProcessName (Landroid/content/Context;)Ljava/lang/String;
      // 123: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 126: pop
      // 127: aload 0
      // 128: invokespecial com/umeng/analytics/pro/s.a ()V
      // 12b: aload 0
      // 12c: getfield com/umeng/analytics/pro/s.h Lorg/json/JSONObject;
      // 12f: astore 2
      // 130: aload 2
      // 131: ifnull 167
      // 134: aload 2
      // 135: aload 1
      // 136: invokevirtual org/json/JSONObject.has (Ljava/lang/String;)Z
      // 139: ifeq 167
      // 13c: aload 0
      // 13d: getfield com/umeng/analytics/pro/s.h Lorg/json/JSONObject;
      // 140: aload 1
      // 141: invokevirtual org/json/JSONObject.get (Ljava/lang/String;)Ljava/lang/Object;
      // 144: checkcast java/lang/Boolean
      // 147: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 14a: ifne 167
      // 14d: aload 11
      // 14f: ldc "$st_fl"
      // 151: bipush 1
      // 152: invokevirtual org/json/JSONObject.put (Ljava/lang/String;I)Lorg/json/JSONObject;
      // 155: pop
      // 156: aload 0
      // 157: getfield com/umeng/analytics/pro/s.h Lorg/json/JSONObject;
      // 15a: aload 1
      // 15b: bipush 1
      // 15c: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Z)Lorg/json/JSONObject;
      // 15f: pop
      // 160: aload 0
      // 161: getstatic com/umeng/analytics/pro/s.g Landroid/content/Context;
      // 164: invokespecial com/umeng/analytics/pro/s.c (Landroid/content/Context;)V
      // 167: getstatic com/umeng/analytics/pro/s.g Landroid/content/Context;
      // 16a: astore 1
      // 16b: aload 1
      // 16c: sipush 4097
      // 16f: aload 1
      // 170: invokestatic com/umeng/analytics/CoreProtocol.getInstance (Landroid/content/Context;)Lcom/umeng/analytics/CoreProtocol;
      // 173: aload 11
      // 175: invokestatic com/umeng/commonsdk/framework/UMWorkDispatch.sendEvent (Landroid/content/Context;ILcom/umeng/commonsdk/framework/UMLogDataProtocol;Ljava/lang/Object;)V
      // 178: goto 185
      // 17b: getstatic com/umeng/analytics/pro/j.l Ljava/lang/String;
      // 17e: bipush 0
      // 17f: ldc_w "\\|"
      // 182: invokestatic com/umeng/commonsdk/debug/UMLog.aq (Ljava/lang/String;ILjava/lang/String;)V
      // 185: return
      // 186: astore 1
      // 187: goto 185
      // 18a: astore 2
      // 18b: goto 108
   }

   public void a(String param1, Map<String, Object> param2, long param3, String param5, boolean param6) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: aload 1
      // 002: invokespecial com/umeng/analytics/pro/s.a (Ljava/lang/String;)Z
      // 005: istore 8
      // 007: iload 8
      // 009: ifne 017
      // 00c: getstatic com/umeng/analytics/pro/j.f Ljava/lang/String;
      // 00f: bipush 0
      // 010: ldc_w "\\|"
      // 013: invokestatic com/umeng/commonsdk/debug/UMLog.aq (Ljava/lang/String;ILjava/lang/String;)V
      // 016: return
      // 017: aload 0
      // 018: aload 2
      // 019: invokespecial com/umeng/analytics/pro/s.b (Ljava/util/Map;)Z
      // 01c: ifne 020
      // 01f: return
      // 020: aload 2
      // 021: invokeinterface java/util/Map.size ()I 1
      // 026: bipush 100
      // 028: if_icmple 056
      // 02b: new java/lang/StringBuilder
      // 02e: astore 1
      // 02f: aload 1
      // 030: invokespecial java/lang/StringBuilder.<init> ()V
      // 033: aload 1
      // 034: ldc_w "map size is "
      // 037: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 03a: pop
      // 03b: aload 1
      // 03c: aload 2
      // 03d: invokeinterface java/util/Map.size ()I 1
      // 042: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 045: pop
      // 046: aload 1
      // 047: ldc_w ", please check"
      // 04a: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 04d: pop
      // 04e: aload 1
      // 04f: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 052: invokestatic com/umeng/commonsdk/statistics/common/MLog.e (Ljava/lang/String;)V
      // 055: return
      // 056: getstatic com/umeng/analytics/pro/d.aG [Ljava/lang/String;
      // 059: invokestatic java/util/Arrays.asList ([Ljava/lang/Object;)Ljava/util/List;
      // 05c: aload 1
      // 05d: invokeinterface java/util/List.contains (Ljava/lang/Object;)Z 2
      // 062: ifeq 093
      // 065: new java/lang/StringBuilder
      // 068: astore 2
      // 069: aload 2
      // 06a: invokespecial java/lang/StringBuilder.<init> ()V
      // 06d: aload 2
      // 06e: ldc "key is "
      // 070: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 073: pop
      // 074: aload 2
      // 075: aload 1
      // 076: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 079: pop
      // 07a: aload 2
      // 07b: ldc ", please check key, illegal"
      // 07d: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 080: pop
      // 081: aload 2
      // 082: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 085: invokestatic com/umeng/commonsdk/statistics/common/MLog.e (Ljava/lang/String;)V
      // 088: getstatic com/umeng/analytics/pro/j.b Ljava/lang/String;
      // 08b: bipush 0
      // 08c: ldc_w "\\|"
      // 08f: invokestatic com/umeng/commonsdk/debug/UMLog.aq (Ljava/lang/String;ILjava/lang/String;)V
      // 092: return
      // 093: new org/json/JSONObject
      // 096: astore 10
      // 098: aload 10
      // 09a: invokespecial org/json/JSONObject.<init> ()V
      // 09d: aload 10
      // 09f: ldc "id"
      // 0a1: aload 1
      // 0a2: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 0a5: pop
      // 0a6: aload 10
      // 0a8: ldc "ts"
      // 0aa: invokestatic java/lang/System.currentTimeMillis ()J
      // 0ad: invokevirtual org/json/JSONObject.put (Ljava/lang/String;J)Lorg/json/JSONObject;
      // 0b0: pop
      // 0b1: lload 3
      // 0b2: lconst_0
      // 0b3: lcmp
      // 0b4: ifle 0c0
      // 0b7: aload 10
      // 0b9: ldc "du"
      // 0bb: lload 3
      // 0bc: invokevirtual org/json/JSONObject.put (Ljava/lang/String;J)Lorg/json/JSONObject;
      // 0bf: pop
      // 0c0: aload 10
      // 0c2: ldc_w "__t"
      // 0c5: sipush 2049
      // 0c8: invokevirtual org/json/JSONObject.put (Ljava/lang/String;I)Lorg/json/JSONObject;
      // 0cb: pop
      // 0cc: new java/lang/StringBuilder
      // 0cf: astore 9
      // 0d1: aload 9
      // 0d3: invokespecial java/lang/StringBuilder.<init> ()V
      // 0d6: aload 9
      // 0d8: ldc_w "befort ekv map, event is "
      // 0db: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0de: pop
      // 0df: aload 9
      // 0e1: aload 10
      // 0e3: invokevirtual org/json/JSONObject.toString ()Ljava/lang/String;
      // 0e6: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0e9: pop
      // 0ea: aload 9
      // 0ec: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 0ef: invokestatic com/umeng/commonsdk/statistics/common/ULog.i (Ljava/lang/String;)V
      // 0f2: aload 2
      // 0f3: invokeinterface java/util/Map.entrySet ()Ljava/util/Set; 1
      // 0f8: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 0fd: astore 2
      // 0fe: aload 2
      // 0ff: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 104: ifeq 3d7
      // 107: aload 2
      // 108: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 10d: checkcast java/util/Map$Entry
      // 110: astore 9
      // 112: getstatic com/umeng/analytics/pro/d.aG [Ljava/lang/String;
      // 115: invokestatic java/util/Arrays.asList ([Ljava/lang/Object;)Ljava/util/List;
      // 118: aload 9
      // 11a: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 11f: invokeinterface java/util/List.contains (Ljava/lang/Object;)Z 2
      // 124: ifne 3cc
      // 127: aload 9
      // 129: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
      // 12e: astore 11
      // 130: aload 11
      // 132: instanceof java/lang/String
      // 135: ifne 3b7
      // 138: aload 11
      // 13a: instanceof java/lang/Integer
      // 13d: ifne 3b7
      // 140: aload 11
      // 142: instanceof java/lang/Long
      // 145: ifne 3b7
      // 148: aload 11
      // 14a: instanceof java/lang/Short
      // 14d: ifne 3b7
      // 150: aload 11
      // 152: instanceof java/lang/Float
      // 155: ifne 3b7
      // 158: aload 11
      // 15a: instanceof java/lang/Double
      // 15d: ifeq 163
      // 160: goto 3b7
      // 163: aload 11
      // 165: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // 168: invokevirtual java/lang/Class.isArray ()Z
      // 16b: istore 8
      // 16d: iload 8
      // 16f: ifeq 3b0
      // 172: aload 11
      // 174: instanceof [I
      // 177: istore 8
      // 179: iload 8
      // 17b: ifeq 1cf
      // 17e: aload 11
      // 180: checkcast [I
      // 183: astore 12
      // 185: aload 12
      // 187: arraylength
      // 188: bipush 10
      // 18a: if_icmple 194
      // 18d: ldc_w "please check key or value, size overlength!"
      // 190: invokestatic com/umeng/commonsdk/statistics/common/MLog.e (Ljava/lang/String;)V
      // 193: return
      // 194: new org/json/JSONArray
      // 197: astore 11
      // 199: aload 11
      // 19b: invokespecial org/json/JSONArray.<init> ()V
      // 19e: bipush 0
      // 19f: istore 7
      // 1a1: iload 7
      // 1a3: aload 12
      // 1a5: arraylength
      // 1a6: if_icmpge 1ba
      // 1a9: aload 11
      // 1ab: aload 12
      // 1ad: iload 7
      // 1af: iaload
      // 1b0: invokevirtual org/json/JSONArray.put (I)Lorg/json/JSONArray;
      // 1b3: pop
      // 1b4: iinc 7 1
      // 1b7: goto 1a1
      // 1ba: aload 10
      // 1bc: aload 9
      // 1be: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 1c3: checkcast java/lang/String
      // 1c6: aload 11
      // 1c8: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 1cb: pop
      // 1cc: goto 0fe
      // 1cf: aload 11
      // 1d1: instanceof [D
      // 1d4: ifeq 228
      // 1d7: aload 11
      // 1d9: checkcast [D
      // 1dc: astore 12
      // 1de: aload 12
      // 1e0: arraylength
      // 1e1: bipush 10
      // 1e3: if_icmple 1ed
      // 1e6: ldc_w "please check key or value, size overlength!"
      // 1e9: invokestatic com/umeng/commonsdk/statistics/common/MLog.e (Ljava/lang/String;)V
      // 1ec: return
      // 1ed: new org/json/JSONArray
      // 1f0: astore 11
      // 1f2: aload 11
      // 1f4: invokespecial org/json/JSONArray.<init> ()V
      // 1f7: bipush 0
      // 1f8: istore 7
      // 1fa: iload 7
      // 1fc: aload 12
      // 1fe: arraylength
      // 1ff: if_icmpge 213
      // 202: aload 11
      // 204: aload 12
      // 206: iload 7
      // 208: daload
      // 209: invokevirtual org/json/JSONArray.put (D)Lorg/json/JSONArray;
      // 20c: pop
      // 20d: iinc 7 1
      // 210: goto 1fa
      // 213: aload 10
      // 215: aload 9
      // 217: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 21c: checkcast java/lang/String
      // 21f: aload 11
      // 221: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 224: pop
      // 225: goto 0fe
      // 228: aload 11
      // 22a: instanceof [J
      // 22d: ifeq 281
      // 230: aload 11
      // 232: checkcast [J
      // 235: astore 12
      // 237: aload 12
      // 239: arraylength
      // 23a: bipush 10
      // 23c: if_icmple 246
      // 23f: ldc_w "please check key or value, size overlength!"
      // 242: invokestatic com/umeng/commonsdk/statistics/common/MLog.e (Ljava/lang/String;)V
      // 245: return
      // 246: new org/json/JSONArray
      // 249: astore 11
      // 24b: aload 11
      // 24d: invokespecial org/json/JSONArray.<init> ()V
      // 250: bipush 0
      // 251: istore 7
      // 253: iload 7
      // 255: aload 12
      // 257: arraylength
      // 258: if_icmpge 26c
      // 25b: aload 11
      // 25d: aload 12
      // 25f: iload 7
      // 261: laload
      // 262: invokevirtual org/json/JSONArray.put (J)Lorg/json/JSONArray;
      // 265: pop
      // 266: iinc 7 1
      // 269: goto 253
      // 26c: aload 10
      // 26e: aload 9
      // 270: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 275: checkcast java/lang/String
      // 278: aload 11
      // 27a: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 27d: pop
      // 27e: goto 0fe
      // 281: aload 11
      // 283: instanceof [F
      // 286: ifeq 2db
      // 289: aload 11
      // 28b: checkcast [F
      // 28e: astore 12
      // 290: aload 12
      // 292: arraylength
      // 293: bipush 10
      // 295: if_icmple 29f
      // 298: ldc_w "please check key or value, size overlength!"
      // 29b: invokestatic com/umeng/commonsdk/statistics/common/MLog.e (Ljava/lang/String;)V
      // 29e: return
      // 29f: new org/json/JSONArray
      // 2a2: astore 11
      // 2a4: aload 11
      // 2a6: invokespecial org/json/JSONArray.<init> ()V
      // 2a9: bipush 0
      // 2aa: istore 7
      // 2ac: iload 7
      // 2ae: aload 12
      // 2b0: arraylength
      // 2b1: if_icmpge 2c6
      // 2b4: aload 11
      // 2b6: aload 12
      // 2b8: iload 7
      // 2ba: faload
      // 2bb: f2d
      // 2bc: invokevirtual org/json/JSONArray.put (D)Lorg/json/JSONArray;
      // 2bf: pop
      // 2c0: iinc 7 1
      // 2c3: goto 2ac
      // 2c6: aload 10
      // 2c8: aload 9
      // 2ca: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 2cf: checkcast java/lang/String
      // 2d2: aload 11
      // 2d4: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 2d7: pop
      // 2d8: goto 0fe
      // 2db: aload 11
      // 2dd: instanceof [S
      // 2e0: ifeq 334
      // 2e3: aload 11
      // 2e5: checkcast [S
      // 2e8: astore 11
      // 2ea: aload 11
      // 2ec: arraylength
      // 2ed: bipush 10
      // 2ef: if_icmple 2f9
      // 2f2: ldc_w "please check key or value, size overlength!"
      // 2f5: invokestatic com/umeng/commonsdk/statistics/common/MLog.e (Ljava/lang/String;)V
      // 2f8: return
      // 2f9: new org/json/JSONArray
      // 2fc: astore 12
      // 2fe: aload 12
      // 300: invokespecial org/json/JSONArray.<init> ()V
      // 303: bipush 0
      // 304: istore 7
      // 306: iload 7
      // 308: aload 11
      // 30a: arraylength
      // 30b: if_icmpge 31f
      // 30e: aload 12
      // 310: aload 11
      // 312: iload 7
      // 314: saload
      // 315: invokevirtual org/json/JSONArray.put (I)Lorg/json/JSONArray;
      // 318: pop
      // 319: iinc 7 1
      // 31c: goto 306
      // 31f: aload 10
      // 321: aload 9
      // 323: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 328: checkcast java/lang/String
      // 32b: aload 12
      // 32d: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 330: pop
      // 331: goto 0fe
      // 334: aload 11
      // 336: instanceof [Ljava/lang/String;
      // 339: ifeq 3a9
      // 33c: aload 11
      // 33e: checkcast [Ljava/lang/String;
      // 341: astore 12
      // 343: aload 12
      // 345: arraylength
      // 346: bipush 10
      // 348: if_icmple 352
      // 34b: ldc_w "please check key or value, size overlength!"
      // 34e: invokestatic com/umeng/commonsdk/statistics/common/MLog.e (Ljava/lang/String;)V
      // 351: return
      // 352: new org/json/JSONArray
      // 355: astore 11
      // 357: aload 11
      // 359: invokespecial org/json/JSONArray.<init> ()V
      // 35c: bipush 0
      // 35d: istore 7
      // 35f: iload 7
      // 361: aload 12
      // 363: arraylength
      // 364: if_icmpge 394
      // 367: aload 12
      // 369: iload 7
      // 36b: aaload
      // 36c: ifnonnull 376
      // 36f: ldc_w "please check array, null item!"
      // 372: invokestatic com/umeng/commonsdk/statistics/common/MLog.e (Ljava/lang/String;)V
      // 375: return
      // 376: aload 0
      // 377: aload 12
      // 379: iload 7
      // 37b: aaload
      // 37c: invokespecial com/umeng/analytics/pro/s.b (Ljava/lang/String;)Z
      // 37f: ifne 383
      // 382: return
      // 383: aload 11
      // 385: aload 12
      // 387: iload 7
      // 389: aaload
      // 38a: invokevirtual org/json/JSONArray.put (Ljava/lang/Object;)Lorg/json/JSONArray;
      // 38d: pop
      // 38e: iinc 7 1
      // 391: goto 35f
      // 394: aload 10
      // 396: aload 9
      // 398: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 39d: checkcast java/lang/String
      // 3a0: aload 11
      // 3a2: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 3a5: pop
      // 3a6: goto 0fe
      // 3a9: ldc_w "please check key or value, illegal type!"
      // 3ac: invokestatic com/umeng/commonsdk/statistics/common/MLog.e (Ljava/lang/String;)V
      // 3af: return
      // 3b0: ldc_w "please check key or value, illegal type!"
      // 3b3: invokestatic com/umeng/commonsdk/statistics/common/MLog.e (Ljava/lang/String;)V
      // 3b6: return
      // 3b7: aload 10
      // 3b9: aload 9
      // 3bb: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 3c0: checkcast java/lang/String
      // 3c3: aload 11
      // 3c5: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 3c8: pop
      // 3c9: goto 0fe
      // 3cc: getstatic com/umeng/analytics/pro/j.e Ljava/lang/String;
      // 3cf: bipush 0
      // 3d0: ldc_w "\\|"
      // 3d3: invokestatic com/umeng/commonsdk/debug/UMLog.aq (Ljava/lang/String;ILjava/lang/String;)V
      // 3d6: return
      // 3d7: getstatic com/umeng/analytics/pro/s.g Landroid/content/Context;
      // 3da: invokestatic com/umeng/commonsdk/utils/UMUtils.isMainProgress (Landroid/content/Context;)Z
      // 3dd: ifeq 3f0
      // 3e0: invokestatic com/umeng/analytics/pro/y.a ()Lcom/umeng/analytics/pro/y;
      // 3e3: getstatic com/umeng/analytics/pro/s.g Landroid/content/Context;
      // 3e6: invokestatic com/umeng/commonsdk/service/UMGlobalContext.getAppContext (Landroid/content/Context;)Landroid/content/Context;
      // 3e9: invokevirtual com/umeng/analytics/pro/y.d (Landroid/content/Context;)Ljava/lang/String;
      // 3ec: astore 2
      // 3ed: goto 404
      // 3f0: invokestatic com/umeng/analytics/pro/y.a ()Lcom/umeng/analytics/pro/y;
      // 3f3: getstatic com/umeng/analytics/pro/s.g Landroid/content/Context;
      // 3f6: invokestatic com/umeng/commonsdk/service/UMGlobalContext.getAppContext (Landroid/content/Context;)Landroid/content/Context;
      // 3f9: aload 10
      // 3fb: ldc "ts"
      // 3fd: invokevirtual org/json/JSONObject.getLong (Ljava/lang/String;)J
      // 400: invokevirtual com/umeng/analytics/pro/y.a (Landroid/content/Context;J)Ljava/lang/String;
      // 403: astore 2
      // 404: aload 2
      // 405: astore 9
      // 407: aload 2
      // 408: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 40b: ifeq 412
      // 40e: ldc "-1"
      // 410: astore 9
      // 412: aload 10
      // 414: ldc_w "__i"
      // 417: aload 9
      // 419: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 41c: pop
      // 41d: aload 5
      // 41f: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 422: istore 8
      // 424: iload 8
      // 426: ifne 444
      // 429: new org/json/JSONObject
      // 42c: astore 2
      // 42d: aload 2
      // 42e: aload 5
      // 430: invokespecial org/json/JSONObject.<init> (Ljava/lang/String;)V
      // 433: aload 2
      // 434: invokevirtual org/json/JSONObject.length ()I
      // 437: ifle 444
      // 43a: aload 10
      // 43c: ldc_w "_$sp"
      // 43f: aload 2
      // 440: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 443: pop
      // 444: aload 10
      // 446: ldc_w "ds"
      // 449: bipush 0
      // 44a: invokevirtual org/json/JSONObject.put (Ljava/lang/String;I)Lorg/json/JSONObject;
      // 44d: pop
      // 44e: aload 10
      // 450: ldc_w "pn"
      // 453: getstatic com/umeng/analytics/pro/s.g Landroid/content/Context;
      // 456: invokestatic com/umeng/commonsdk/service/UMGlobalContext.getInstance (Landroid/content/Context;)Lcom/umeng/commonsdk/service/UMGlobalContext;
      // 459: getstatic com/umeng/analytics/pro/s.g Landroid/content/Context;
      // 45c: invokevirtual com/umeng/commonsdk/service/UMGlobalContext.getProcessName (Landroid/content/Context;)Ljava/lang/String;
      // 45f: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 462: pop
      // 463: aload 0
      // 464: invokespecial com/umeng/analytics/pro/s.a ()V
      // 467: aload 0
      // 468: getfield com/umeng/analytics/pro/s.h Lorg/json/JSONObject;
      // 46b: astore 2
      // 46c: aload 2
      // 46d: ifnull 4a3
      // 470: aload 2
      // 471: aload 1
      // 472: invokevirtual org/json/JSONObject.has (Ljava/lang/String;)Z
      // 475: ifeq 4a3
      // 478: aload 0
      // 479: getfield com/umeng/analytics/pro/s.h Lorg/json/JSONObject;
      // 47c: aload 1
      // 47d: invokevirtual org/json/JSONObject.get (Ljava/lang/String;)Ljava/lang/Object;
      // 480: checkcast java/lang/Boolean
      // 483: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 486: ifne 4a3
      // 489: aload 10
      // 48b: ldc "$st_fl"
      // 48d: bipush 1
      // 48e: invokevirtual org/json/JSONObject.put (Ljava/lang/String;I)Lorg/json/JSONObject;
      // 491: pop
      // 492: aload 0
      // 493: getfield com/umeng/analytics/pro/s.h Lorg/json/JSONObject;
      // 496: aload 1
      // 497: bipush 1
      // 498: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Z)Lorg/json/JSONObject;
      // 49b: pop
      // 49c: aload 0
      // 49d: getstatic com/umeng/analytics/pro/s.g Landroid/content/Context;
      // 4a0: invokespecial com/umeng/analytics/pro/s.c (Landroid/content/Context;)V
      // 4a3: new java/lang/StringBuilder
      // 4a6: astore 1
      // 4a7: aload 1
      // 4a8: invokespecial java/lang/StringBuilder.<init> ()V
      // 4ab: aload 1
      // 4ac: ldc_w "----->>>>>ekv event json is "
      // 4af: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 4b2: pop
      // 4b3: aload 1
      // 4b4: aload 10
      // 4b6: invokevirtual org/json/JSONObject.toString ()Ljava/lang/String;
      // 4b9: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 4bc: pop
      // 4bd: aload 1
      // 4be: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 4c1: invokestatic com/umeng/commonsdk/statistics/common/ULog.i (Ljava/lang/String;)V
      // 4c4: iload 6
      // 4c6: ifne 4dd
      // 4c9: getstatic com/umeng/analytics/pro/s.g Landroid/content/Context;
      // 4cc: astore 1
      // 4cd: aload 1
      // 4ce: sipush 4097
      // 4d1: aload 1
      // 4d2: invokestatic com/umeng/analytics/CoreProtocol.getInstance (Landroid/content/Context;)Lcom/umeng/analytics/CoreProtocol;
      // 4d5: aload 10
      // 4d7: invokestatic com/umeng/commonsdk/framework/UMWorkDispatch.sendEvent (Landroid/content/Context;ILcom/umeng/commonsdk/framework/UMLogDataProtocol;Ljava/lang/Object;)V
      // 4da: goto 4ee
      // 4dd: getstatic com/umeng/analytics/pro/s.g Landroid/content/Context;
      // 4e0: astore 1
      // 4e1: aload 1
      // 4e2: sipush 4355
      // 4e5: aload 1
      // 4e6: invokestatic com/umeng/analytics/CoreProtocol.getInstance (Landroid/content/Context;)Lcom/umeng/analytics/CoreProtocol;
      // 4e9: aload 10
      // 4eb: invokestatic com/umeng/commonsdk/framework/UMWorkDispatch.sendEvent (Landroid/content/Context;ILcom/umeng/commonsdk/framework/UMLogDataProtocol;Ljava/lang/Object;)V
      // 4ee: return
      // 4ef: astore 1
      // 4f0: goto 4ee
      // 4f3: astore 2
      // 4f4: goto 444
   }

   public void a(String param1, Map<String, Object> param2, String param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: aload 1
      // 002: invokespecial com/umeng/analytics/pro/s.a (Ljava/lang/String;)Z
      // 005: ifne 009
      // 008: return
      // 009: new org/json/JSONObject
      // 00c: astore 6
      // 00e: aload 6
      // 010: invokespecial org/json/JSONObject.<init> ()V
      // 013: aload 6
      // 015: ldc "id"
      // 017: aload 1
      // 018: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 01b: pop
      // 01c: aload 6
      // 01e: ldc "ts"
      // 020: invokestatic java/lang/System.currentTimeMillis ()J
      // 023: invokevirtual org/json/JSONObject.put (Ljava/lang/String;J)Lorg/json/JSONObject;
      // 026: pop
      // 027: aload 6
      // 029: ldc "du"
      // 02b: bipush 0
      // 02c: invokevirtual org/json/JSONObject.put (Ljava/lang/String;I)Lorg/json/JSONObject;
      // 02f: pop
      // 030: aload 6
      // 032: ldc_w "__t"
      // 035: sipush 2050
      // 038: invokevirtual org/json/JSONObject.put (Ljava/lang/String;I)Lorg/json/JSONObject;
      // 03b: pop
      // 03c: new java/lang/StringBuilder
      // 03f: astore 1
      // 040: aload 1
      // 041: invokespecial java/lang/StringBuilder.<init> ()V
      // 044: aload 1
      // 045: ldc_w "befort gkv map, event is "
      // 048: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 04b: pop
      // 04c: aload 1
      // 04d: aload 6
      // 04f: invokevirtual org/json/JSONObject.toString ()Ljava/lang/String;
      // 052: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 055: pop
      // 056: aload 1
      // 057: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 05a: invokestatic com/umeng/commonsdk/statistics/common/ULog.i (Ljava/lang/String;)V
      // 05d: aload 2
      // 05e: invokeinterface java/util/Map.entrySet ()Ljava/util/Set; 1
      // 063: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 068: astore 1
      // 069: bipush 0
      // 06a: istore 4
      // 06c: iload 4
      // 06e: bipush 10
      // 070: if_icmpge 0f7
      // 073: aload 1
      // 074: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 079: ifeq 0f7
      // 07c: aload 1
      // 07d: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 082: checkcast java/util/Map$Entry
      // 085: astore 7
      // 087: ldc "$st_fl"
      // 089: aload 7
      // 08b: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 090: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 093: ifne 0f1
      // 096: ldc "du"
      // 098: aload 7
      // 09a: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 09f: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0a2: ifne 0f1
      // 0a5: ldc "id"
      // 0a7: aload 7
      // 0a9: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 0ae: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0b1: ifne 0f1
      // 0b4: ldc "ts"
      // 0b6: aload 7
      // 0b8: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 0bd: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0c0: ifne 0f1
      // 0c3: aload 7
      // 0c5: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
      // 0ca: astore 2
      // 0cb: aload 2
      // 0cc: instanceof java/lang/String
      // 0cf: ifne 0e0
      // 0d2: aload 2
      // 0d3: instanceof java/lang/Integer
      // 0d6: ifne 0e0
      // 0d9: aload 2
      // 0da: instanceof java/lang/Long
      // 0dd: ifeq 0f1
      // 0e0: aload 6
      // 0e2: aload 7
      // 0e4: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 0e9: checkcast java/lang/String
      // 0ec: aload 2
      // 0ed: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 0f0: pop
      // 0f1: iinc 4 1
      // 0f4: goto 06c
      // 0f7: invokestatic com/umeng/analytics/pro/y.a ()Lcom/umeng/analytics/pro/y;
      // 0fa: getstatic com/umeng/analytics/pro/s.g Landroid/content/Context;
      // 0fd: invokestatic com/umeng/commonsdk/service/UMGlobalContext.getAppContext (Landroid/content/Context;)Landroid/content/Context;
      // 100: invokevirtual com/umeng/analytics/pro/y.d (Landroid/content/Context;)Ljava/lang/String;
      // 103: astore 2
      // 104: aload 2
      // 105: astore 1
      // 106: aload 2
      // 107: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 10a: ifeq 110
      // 10d: ldc "-1"
      // 10f: astore 1
      // 110: aload 6
      // 112: ldc_w "__i"
      // 115: aload 1
      // 116: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 119: pop
      // 11a: aload 3
      // 11b: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 11e: istore 5
      // 120: iload 5
      // 122: ifne 13f
      // 125: new org/json/JSONObject
      // 128: astore 1
      // 129: aload 1
      // 12a: aload 3
      // 12b: invokespecial org/json/JSONObject.<init> (Ljava/lang/String;)V
      // 12e: aload 1
      // 12f: invokevirtual org/json/JSONObject.length ()I
      // 132: ifle 13f
      // 135: aload 6
      // 137: ldc_w "_$sp"
      // 13a: aload 1
      // 13b: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 13e: pop
      // 13f: aload 6
      // 141: ldc_w "ds"
      // 144: bipush 0
      // 145: invokevirtual org/json/JSONObject.put (Ljava/lang/String;I)Lorg/json/JSONObject;
      // 148: pop
      // 149: aload 6
      // 14b: ldc_w "pn"
      // 14e: getstatic com/umeng/analytics/pro/s.g Landroid/content/Context;
      // 151: invokestatic com/umeng/commonsdk/service/UMGlobalContext.getInstance (Landroid/content/Context;)Lcom/umeng/commonsdk/service/UMGlobalContext;
      // 154: getstatic com/umeng/analytics/pro/s.g Landroid/content/Context;
      // 157: invokevirtual com/umeng/commonsdk/service/UMGlobalContext.getProcessName (Landroid/content/Context;)Ljava/lang/String;
      // 15a: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 15d: pop
      // 15e: new java/lang/StringBuilder
      // 161: astore 1
      // 162: aload 1
      // 163: invokespecial java/lang/StringBuilder.<init> ()V
      // 166: aload 1
      // 167: ldc_w "----->>>>>gkv event json is "
      // 16a: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 16d: pop
      // 16e: aload 1
      // 16f: aload 6
      // 171: invokevirtual org/json/JSONObject.toString ()Ljava/lang/String;
      // 174: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 177: pop
      // 178: aload 1
      // 179: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 17c: invokestatic com/umeng/commonsdk/statistics/common/ULog.i (Ljava/lang/String;)V
      // 17f: getstatic com/umeng/analytics/pro/s.g Landroid/content/Context;
      // 182: astore 1
      // 183: aload 1
      // 184: sipush 4098
      // 187: aload 1
      // 188: invokestatic com/umeng/analytics/CoreProtocol.getInstance (Landroid/content/Context;)Lcom/umeng/analytics/CoreProtocol;
      // 18b: aload 6
      // 18d: invokestatic com/umeng/commonsdk/framework/UMWorkDispatch.sendEvent (Landroid/content/Context;ILcom/umeng/commonsdk/framework/UMLogDataProtocol;Ljava/lang/Object;)V
      // 190: return
      // 191: astore 1
      // 192: goto 190
      // 195: astore 1
      // 196: goto 13f
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public void a(List<String> var1) {
      label124:
      if (var1 != null) {
         try {
            if (var1.size() <= 0) {
               break label124;
            }
         } catch (Exception var17) {
            boolean var10001 = false;
            return;
         }

         JSONObject var4;
         try {
            this.a();
            var4 = this.h;
         } catch (Exception var14) {
            boolean var23 = false;
            return;
         }

         if (var4 == null) {
            int var3;
            try {
               var4 = new JSONObject();
               this.h = var4;
               var3 = var1.size();
            } catch (Exception var10) {
               boolean var28 = false;
               return;
            }

            for (int var18 = 0; var18 < var3; var18++) {
               try {
                  var4 = this.h;
               } catch (Exception var7) {
                  boolean var29 = false;
                  return;
               }

               if (var4 == null) {
                  try {
                     var4 = new JSONObject();
                     this.h = var4;
                  } catch (Exception var6) {
                     boolean var30 = false;
                     return;
                  }
               } else {
                  try {
                     if (var4.length() >= 5) {
                        break;
                     }
                  } catch (Exception var9) {
                     boolean var31 = false;
                     return;
                  }
               }

               try {
                  String var22 = (String)var1.get(var18);
                  if (!TextUtils.isEmpty(var22)) {
                     this.a(HelperUtils.subStr(var22, 128), false);
                  }
               } catch (Exception var8) {
                  boolean var32 = false;
                  return;
               }
            }

            try {
               this.c(g);
            } catch (Exception var5) {
               boolean var33 = false;
            }

            return;
         }

         try {
            if (var4.length() >= 5) {
               MLog.d("already setFistLaunchEvent, igone.");
               return;
            }
         } catch (Exception var16) {
            boolean var24 = false;
            return;
         }

         int var2 = 0;

         while (true) {
            try {
               if (var2 >= var1.size()) {
                  break;
               }

               if (this.h.length() >= 5) {
                  MLog.d(" add setFistLaunchEvent over.");
                  return;
               }
            } catch (Exception var15) {
               boolean var25 = false;
               return;
            }

            try {
               this.a(HelperUtils.subStr((String)var1.get(var2), 128), false);
            } catch (Exception var13) {
               boolean var26 = false;
               return;
            }

            var2++;
         }

         try {
            this.c(g);
         } catch (Exception var11) {
            boolean var27 = false;
         }

         return;
      }

      try {
         UMLog.aq(j.ak, 0, "\\|");
      } catch (Exception var12) {
         boolean var34 = false;
      }
   }

   private static class a {
      private static final s a = new s();
   }
}
