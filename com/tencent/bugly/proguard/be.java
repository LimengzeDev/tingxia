package com.tencent.bugly.proguard;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.bugly.crashreport.crash.CrashDetailBean;
import com.tencent.bugly.crashreport.crash.jni.NativeExceptionHandler;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

public final class be {
   private static List<File> a = new ArrayList<>();

   public static CrashDetailBean a(Context param0, String param1, NativeExceptionHandler param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aconst_null
      // 001: astore 4
      // 003: aload 0
      // 004: ifnull 133
      // 007: aload 1
      // 008: ifnull 133
      // 00b: aload 2
      // 00c: ifnonnull 012
      // 00f: goto 133
      // 012: new java/io/File
      // 015: dup
      // 016: aload 1
      // 017: ldc "rqd_record.eup"
      // 019: invokespecial java/io/File.<init> (Ljava/lang/String;Ljava/lang/String;)V
      // 01c: astore 5
      // 01e: aload 5
      // 020: invokevirtual java/io/File.exists ()Z
      // 023: ifeq 131
      // 026: aload 5
      // 028: invokevirtual java/io/File.canRead ()Z
      // 02b: ifne 031
      // 02e: goto 131
      // 031: new java/io/BufferedInputStream
      // 034: astore 3
      // 035: new java/io/FileInputStream
      // 038: astore 1
      // 039: aload 1
      // 03a: aload 5
      // 03c: invokespecial java/io/FileInputStream.<init> (Ljava/io/File;)V
      // 03f: aload 3
      // 040: aload 1
      // 041: invokespecial java/io/BufferedInputStream.<init> (Ljava/io/InputStream;)V
      // 044: aload 3
      // 045: astore 1
      // 046: aload 3
      // 047: invokestatic com/tencent/bugly/proguard/be.a (Ljava/io/BufferedInputStream;)Ljava/lang/String;
      // 04a: astore 4
      // 04c: aload 4
      // 04e: ifnull 0d7
      // 051: aload 3
      // 052: astore 1
      // 053: aload 4
      // 055: ldc "NATIVE_RQD_REPORT"
      // 057: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 05a: ifne 060
      // 05d: goto 0d7
      // 060: aload 3
      // 061: astore 1
      // 062: new java/util/HashMap
      // 065: astore 6
      // 067: aload 3
      // 068: astore 1
      // 069: aload 6
      // 06b: invokespecial java/util/HashMap.<init> ()V
      // 06e: aconst_null
      // 06f: astore 4
      // 071: aload 3
      // 072: astore 1
      // 073: aload 3
      // 074: invokestatic com/tencent/bugly/proguard/be.a (Ljava/io/BufferedInputStream;)Ljava/lang/String;
      // 077: astore 5
      // 079: aload 5
      // 07b: ifnull 09b
      // 07e: aload 4
      // 080: ifnonnull 08a
      // 083: aload 5
      // 085: astore 4
      // 087: goto 071
      // 08a: aload 3
      // 08b: astore 1
      // 08c: aload 6
      // 08e: aload 4
      // 090: aload 5
      // 092: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 097: pop
      // 098: goto 06e
      // 09b: aload 4
      // 09d: ifnull 0bf
      // 0a0: aload 3
      // 0a1: astore 1
      // 0a2: ldc "record not pair! drop! %s"
      // 0a4: bipush 1
      // 0a5: anewarray 4
      // 0a8: dup
      // 0a9: bipush 0
      // 0aa: aload 4
      // 0ac: aastore
      // 0ad: invokestatic com/tencent/bugly/proguard/al.e (Ljava/lang/String;[Ljava/lang/Object;)Z
      // 0b0: pop
      // 0b1: aload 3
      // 0b2: invokevirtual java/io/BufferedInputStream.close ()V
      // 0b5: goto 0bd
      // 0b8: astore 0
      // 0b9: aload 0
      // 0ba: invokevirtual java/io/IOException.printStackTrace ()V
      // 0bd: aconst_null
      // 0be: areturn
      // 0bf: aload 3
      // 0c0: astore 1
      // 0c1: aload 0
      // 0c2: aload 6
      // 0c4: aload 2
      // 0c5: invokestatic com/tencent/bugly/proguard/be.a (Landroid/content/Context;Ljava/util/Map;Lcom/tencent/bugly/crashreport/crash/jni/NativeExceptionHandler;)Lcom/tencent/bugly/crashreport/crash/CrashDetailBean;
      // 0c8: astore 0
      // 0c9: aload 3
      // 0ca: invokevirtual java/io/BufferedInputStream.close ()V
      // 0cd: goto 0d5
      // 0d0: astore 1
      // 0d1: aload 1
      // 0d2: invokevirtual java/io/IOException.printStackTrace ()V
      // 0d5: aload 0
      // 0d6: areturn
      // 0d7: aload 3
      // 0d8: astore 1
      // 0d9: ldc "record read fail! %s"
      // 0db: bipush 1
      // 0dc: anewarray 4
      // 0df: dup
      // 0e0: bipush 0
      // 0e1: aload 4
      // 0e3: aastore
      // 0e4: invokestatic com/tencent/bugly/proguard/al.e (Ljava/lang/String;[Ljava/lang/Object;)Z
      // 0e7: pop
      // 0e8: aload 3
      // 0e9: invokevirtual java/io/BufferedInputStream.close ()V
      // 0ec: goto 0f4
      // 0ef: astore 0
      // 0f0: aload 0
      // 0f1: invokevirtual java/io/IOException.printStackTrace ()V
      // 0f4: aconst_null
      // 0f5: areturn
      // 0f6: astore 2
      // 0f7: aload 3
      // 0f8: astore 0
      // 0f9: goto 106
      // 0fc: astore 0
      // 0fd: aload 4
      // 0ff: astore 1
      // 100: goto 11f
      // 103: astore 2
      // 104: aconst_null
      // 105: astore 0
      // 106: aload 0
      // 107: astore 1
      // 108: aload 2
      // 109: invokevirtual java/io/IOException.printStackTrace ()V
      // 10c: aload 0
      // 10d: ifnull 11c
      // 110: aload 0
      // 111: invokevirtual java/io/BufferedInputStream.close ()V
      // 114: goto 11c
      // 117: astore 0
      // 118: aload 0
      // 119: invokevirtual java/io/IOException.printStackTrace ()V
      // 11c: aconst_null
      // 11d: areturn
      // 11e: astore 0
      // 11f: aload 1
      // 120: ifnull 12f
      // 123: aload 1
      // 124: invokevirtual java/io/BufferedInputStream.close ()V
      // 127: goto 12f
      // 12a: astore 1
      // 12b: aload 1
      // 12c: invokevirtual java/io/IOException.printStackTrace ()V
      // 12f: aload 0
      // 130: athrow
      // 131: aconst_null
      // 132: areturn
      // 133: ldc "get eup record file args error"
      // 135: bipush 0
      // 136: anewarray 4
      // 139: invokestatic com/tencent/bugly/proguard/al.e (Ljava/lang/String;[Ljava/lang/Object;)Z
      // 13c: pop
      // 13d: aconst_null
      // 13e: areturn
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static CrashDetailBean a(Context var0, Map<String, String> var1, NativeExceptionHandler var2) {
      boolean var3;
      label1681: {
         if (aa.a(var0) == null) {
            al.e("abnormal com info not created");
         } else {
            String var326 = (String)var1.get("intStateStr");
            if (var326 != null && var326.trim().length() > 0) {
               var3 = true;
               break label1681;
            }

            al.e("no intStateStr");
         }

         var3 = false;
      }

      if (!var3) {
         return null;
      } else {
         Map var17 = d((String)var1.get("intStateStr"));
         if (var17 == null) {
            al.e("parse intSateMap fail", var1.size());
            return null;
         } else {
            Throwable var10000;
            label1686: {
               String var16;
               try {
                  var17.get("sino");
                  var17.get("sud");
                  var16 = (String)var1.get("soVersion");
                  if (TextUtils.isEmpty(var16)) {
                     al.e("error format at version");
                     return null;
                  }
               } catch (Throwable var325) {
                  var10000 = var325;
                  boolean var10001 = false;
                  break label1686;
               }

               String var9;
               String var10;
               String var11;
               String var12;
               try {
                  var10 = a(var1, "codeMsg", "unknown");
                  var9 = a(var1, "signalName", "unknown");
                  var1.get("errnoMsg");
                  var11 = a(var1, "stack", "unknown");
                  var12 = (String)var1.get("jstack");
               } catch (Throwable var324) {
                  var10000 = var324;
                  boolean var348 = false;
                  break label1686;
               }

               String var327 = var11;
               if (var12 != null) {
                  try {
                     StringBuilder var328 = new StringBuilder();
                     var328.append(var11);
                     var328.append("java:\n");
                     var328.append(var12);
                     var327 = var328.toString();
                  } catch (Throwable var323) {
                     var10000 = var323;
                     boolean var349 = false;
                     break label1686;
                  }
               }

               try {
                  var333 = (Integer)var17.get("sico");
               } catch (Throwable var322) {
                  var10000 = var322;
                  boolean var350 = false;
                  break label1686;
               }

               label1654:
               if (var333 != null) {
                  try {
                     if (var333 <= 0) {
                        break label1654;
                     }

                     StringBuilder var334 = new StringBuilder();
                     var334.append(var9);
                     var334.append("(");
                     var334.append(var10);
                     var334.append(")");
                     var9 = var334.toString();
                  } catch (Throwable var321) {
                     var10000 = var321;
                     boolean var351 = false;
                     break label1686;
                  }

                  var10 = "KERNEL";
               }

               try {
                  var11 = (String)var1.get("nativeLog");
               } catch (Throwable var320) {
                  var10000 = var320;
                  boolean var352 = false;
                  break label1686;
               }

               label1642: {
                  if (var11 != null) {
                     try {
                        if (!var11.isEmpty()) {
                           var336 = ap.a(var11, "BuglyNativeLog.txt");
                           break label1642;
                        }
                     } catch (Throwable var319) {
                        var10000 = var319;
                        boolean var353 = false;
                        break label1686;
                     }
                  }

                  var336 = null;
               }

               String var13;
               Integer var14;
               try {
                  var13 = a(var1, "sendingProcess", "unknown");
                  var14 = (Integer)var17.get("spd");
               } catch (Throwable var318) {
                  var10000 = var318;
                  boolean var354 = false;
                  break label1686;
               }

               var12 = var13;
               if (var14 != null) {
                  try {
                     StringBuilder var338 = new StringBuilder();
                     var338.append(var13);
                     var338.append("(");
                     var338.append(var14);
                     var338.append(")");
                     var12 = var338.toString();
                  } catch (Throwable var317) {
                     var10000 = var317;
                     boolean var355 = false;
                     break label1686;
                  }
               }

               Integer var15;
               try {
                  var341 = a(var1, "threadName", "unknown");
                  var15 = (Integer)var17.get("et");
               } catch (Throwable var316) {
                  var10000 = var316;
                  boolean var356 = false;
                  break label1686;
               }

               var13 = var341;
               if (var15 != null) {
                  try {
                     StringBuilder var340 = new StringBuilder();
                     var340.append(var341);
                     var340.append("(");
                     var340.append(var15);
                     var340.append(")");
                     var13 = var340.toString();
                  } catch (Throwable var315) {
                     var10000 = var315;
                     boolean var357 = false;
                     break label1686;
                  }
               }

               Integer var18;
               try {
                  var344 = a(var1, "processName", "unknown");
                  var18 = (Integer)var17.get("ep");
               } catch (Throwable var314) {
                  var10000 = var314;
                  boolean var358 = false;
                  break label1686;
               }

               String var342 = var344;
               if (var18 != null) {
                  try {
                     StringBuilder var343 = new StringBuilder();
                     var343.append(var344);
                     var343.append("(");
                     var343.append(var18);
                     var343.append(")");
                     var342 = var343.toString();
                  } catch (Throwable var313) {
                     var10000 = var313;
                     boolean var359 = false;
                     break label1686;
                  }
               }

               try {
                  Map var345 = a(var1);
                  long var4 = (long)((Integer)var17.get("ets")).intValue();
                  long var6 = (long)((Integer)var17.get("etms")).intValue() / 1000L;
                  String var346 = a(var1, "errorAddr", "unknown");
                  String var329 = a(var327);
                  String var347 = (String)var1.get("sysLogPath");
                  String var19 = (String)var1.get("jniLogPath");
                  var332 = var2.packageCrashDatas(
                     var342,
                     var13,
                     var4 * 1000L + var6,
                     var9,
                     var346,
                     var329,
                     var10,
                     var12,
                     a(var1, "tombPath", "unknown"),
                     var347,
                     var19,
                     var16,
                     var336,
                     var345,
                     false,
                     false
                  );
               } catch (Throwable var312) {
                  var10000 = var312;
                  boolean var360 = false;
                  break label1686;
               }

               if (var332 != null) {
                  try {
                     var332.m = a(var1, "userId", var332.m);
                     al.c("[Native record info] userId: %s", var332.m);
                     var332.w = a(var1, "sysLog", var332.w);
                     var332.f = a(var1, "appVersion", var332.w);
                     al.c("[Native record info] appVersion: %s", var332.f);
                     var330 = (String)var1.get("isAppForeground");
                  } catch (Throwable var311) {
                     var10000 = var311;
                     boolean var361 = false;
                     break label1686;
                  }

                  boolean var8;
                  if (var330 != null) {
                     try {
                        al.c("[Native record info] isAppForeground: %s", var330);
                        var8 = var330.equalsIgnoreCase("true");
                     } catch (Throwable var310) {
                        var10000 = var310;
                        boolean var362 = false;
                        break label1686;
                     }
                  } else {
                     var8 = false;
                  }

                  try {
                     var332.R = var8;
                     var332.Q = b(var1);
                     var332.z = null;
                     var332.k = true;
                  } catch (Throwable var309) {
                     var10000 = var309;
                     boolean var363 = false;
                     break label1686;
                  }
               }

               return var332;
            }

            Throwable var331 = var10000;
            al.e("error format");
            var331.printStackTrace();
            return null;
         }
      }
   }

   private static <KeyT, ValueT> ValueT a(Map<KeyT, ValueT> var0, KeyT var1, ValueT var2) {
      try {
         var4 = var0.get(var1);
      } catch (Exception var3) {
         al.a(var3);
         return (ValueT)var2;
      }

      return (ValueT)(var4 != null ? var4 : var2);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static String a(BufferedInputStream var0) throws IOException {
      ByteArrayOutputStream var2;
      try {
         var2 = new ByteArrayOutputStream(1024);
      } finally {
         ;
      }

      ByteArrayOutputStream var3;
      label247: {
         Throwable var10000;
         while (true) {
            int var1;
            try {
               var1 = var0.read();
            } catch (Throwable var34) {
               var10000 = var34;
               boolean var10001 = false;
               break;
            }

            var3 = var2;
            if (var1 == -1) {
               break label247;
            }

            if (var1 == 0) {
               try {
                  var35 = new String(var2.toByteArray(), "UTf-8");
               } catch (Throwable var32) {
                  var10000 = var32;
                  boolean var39 = false;
                  break;
               }

               var2.close();
               return var35;
            } else {
               try {
                  var2.write(var1);
               } catch (Throwable var33) {
                  var10000 = var33;
                  boolean var40 = false;
                  break;
               }
            }
         }

         Throwable var36 = var10000;
         boolean var9 = false /* VF: Semaphore variable */;

         try {
            var9 = true;
            al.a(var36);
            var9 = false;
         } finally {
            if (var9) {
               if (var2 != null) {
                  var2.close();
               }
            }
         }

         if (var2 == null) {
            return null;
         }

         var3 = var2;
      }

      var3.close();
      return null;
   }

   protected static String a(String var0) {
      if (var0 == null) {
         return "";
      } else {
         String[] var4 = var0.split("\n");
         String var3 = var0;
         if (var4 != null) {
            if (var4.length == 0) {
               var3 = var0;
            } else {
               StringBuilder var5 = new StringBuilder();

               for (String var6 : var4) {
                  if (!var6.contains("java.lang.Thread.getStackTrace(")) {
                     var5.append(var6);
                     var5.append("\n");
                  }
               }

               var3 = var5.toString();
            }
         }

         return var3;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String a(String var0, int var1, String var2, boolean var3) {
      StringBuilder var5 = null;
      if (var0 != null && var1 > 0) {
         File var7 = new File(var0);
         if (var7.exists() && var7.canRead()) {
            al.a("Read system log from native record file(length: %s bytes): %s", var7.length(), var7.getAbsolutePath());
            a.add(var7);
            al.c("Add this record file to list for cleaning lastly.");
            if (var2 == null) {
               var0 = ap.a(new File(var0), var1, var3);
            } else {
               StringBuilder var6 = new StringBuilder();

               BufferedReader var4;
               try {
                  FileInputStream var8 = new FileInputStream(var7);
                  InputStreamReader var110 = new InputStreamReader(var8, "utf-8");
                  var4 = new BufferedReader(var110);
               } finally {
                  ;
               }

               label684: {
                  Exception var121;
                  label685: {
                     while (true) {
                        try {
                           var0 = var4.readLine();
                        } catch (Throwable var108) {
                           var121 = var108;
                           boolean var10001 = false;
                           break;
                        }

                        if (var0 != null) {
                           try {
                              var5 = new StringBuilder();
                              var5.append(var2);
                              var5.append("[ ]*:");
                              if (Pattern.compile(var5.toString()).matcher(var0).find()) {
                                 var6.append(var0);
                                 var6.append("\n");
                              }
                           } catch (Throwable var107) {
                              var121 = var107;
                              boolean var122 = false;
                              break;
                           }

                           if (var1 <= 0) {
                              continue;
                           }

                           try {
                              if (var6.length() <= var1) {
                                 continue;
                              }
                           } catch (Throwable var106) {
                              var121 = var106;
                              boolean var123 = false;
                              break;
                           }

                           if (!var3) {
                              try {
                                 var6.delete(0, var6.length() - var1);
                                 continue;
                              } catch (Throwable var102) {
                                 var121 = var102;
                                 boolean var127 = false;
                                 break;
                              }
                           }

                           try {
                              var6.delete(var1, var6.length());
                           } catch (Throwable var105) {
                              var121 = var105;
                              boolean var124 = false;
                              break;
                           }
                        }

                        try {
                           var2 = var6.toString();
                        } catch (Throwable var104) {
                           var121 = var104;
                           boolean var125 = false;
                           break;
                        }

                        var0 = var2;

                        try {
                           var4.close();
                           break label684;
                        } catch (Exception var103) {
                           var121 = var103;
                           boolean var126 = false;
                           break label685;
                        }
                     }

                     Throwable var112 = var121;
                     BufferedReader var114 = var4;
                     boolean var20 = false /* VF: Semaphore variable */;

                     try {
                        var20 = true;
                        al.a(var112);
                        StringBuilder var116 = new StringBuilder("\n[error:");
                        var116.append(var112.toString());
                        var116.append("]");
                        var6.append(var116.toString());
                        var117 = var6.toString();
                        var20 = false;
                     } finally {
                        if (var20) {
                           if (var4 != null) {
                              try {
                                 var114.close();
                              } catch (Exception var98) {
                                 al.a(var98);
                              }
                           }
                        }
                     }

                     if (var4 == null) {
                        return var117;
                     }

                     var0 = var117;

                     try {
                        var114.close();
                     } catch (Exception var101) {
                        var121 = var101;
                        boolean var128 = false;
                        break label685;
                     }

                     return var117;
                  }

                  Exception var115 = var121;
                  al.a(var115);
                  return var0;
               }

               var0 = var2;
            }

            return var0;
         }
      }

      return null;
   }

   public static String a(String var0, String var1) {
      if (var0 != null && var1 != null) {
         StringBuilder var2 = new StringBuilder();
         String var3 = b(var0, var1);
         if (var3 != null && !var3.isEmpty()) {
            var2.append("Register infos:\n");
            var2.append(var3);
         }

         var0 = c(var0, var1);
         if (var0 != null && !var0.isEmpty()) {
            if (var2.length() > 0) {
               var2.append("\n");
            }

            var2.append("System SO infos:\n");
            var2.append(var0);
         }

         return var2.toString();
      } else {
         return null;
      }
   }

   private static Map<String, String> a(Map<String, String> var0) {
      String var3 = (String)var0.get("key-value");
      if (var3 != null) {
         HashMap var5 = new HashMap();
         String[] var6 = var3.split("\n");
         int var2 = var6.length;

         for (int var1 = 0; var1 < var2; var1++) {
            String[] var4 = var6[var1].split("=");
            if (var4.length == 2) {
               var5.put(var4[0], var4[1]);
            }
         }

         return var5;
      } else {
         return null;
      }
   }

   public static void a(boolean var0, String var1) {
      if (var1 != null) {
         a.add(new File(var1, "rqd_record.eup"));
         a.add(new File(var1, "reg_record.txt"));
         a.add(new File(var1, "map_record.txt"));
         a.add(new File(var1, "backup_record.txt"));
         if (var0) {
            c(var1);
         }
      }

      List var3 = a;
      if (var3 != null && var3.size() > 0) {
         for (File var4 : a) {
            if (var4.exists() && var4.canWrite()) {
               var4.delete();
               al.c("Delete record file %s", var4.getAbsoluteFile());
            }
         }
      }
   }

   private static long b(Map<String, String> var0) {
      String var4 = (String)var0.get("launchTime");
      if (var4 != null) {
         al.c("[Native record info] launchTime: %s", var4);

         try {
            return Long.parseLong(var4);
         } catch (NumberFormatException var3) {
            if (!al.a(var3)) {
               var3.printStackTrace();
            }
         }
      }

      return -1L;
   }

   public static String b(String var0) {
      if (var0 == null) {
         return null;
      } else {
         File var1 = new File(var0, "backup_record.txt");
         return var1.exists() ? var1.getAbsolutePath() : null;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static String b(String var0, String var1) {
      BufferedReader var151 = ap.b(var0, "reg_record.txt");
      if (var151 == null) {
         return null;
      } else {
         label750: {
            Throwable var10000;
            label751: {
               StringBuilder var5;
               String var6;
               try {
                  var5 = new StringBuilder();
                  var6 = var151.readLine();
               } catch (Throwable var150) {
                  var10000 = var150;
                  boolean var10001 = false;
                  break label751;
               }

               if (var6 == null) {
                  break label750;
               }

               try {
                  if (!var6.startsWith(var1)) {
                     break label750;
                  }
               } catch (Throwable var149) {
                  var10000 = var149;
                  boolean var155 = false;
                  break label751;
               }

               byte var2 = 18;
               int var3 = 0;
               int var4 = 0;

               while (true) {
                  try {
                     var1 = var151.readLine();
                  } catch (Throwable var144) {
                     var10000 = var144;
                     boolean var156 = false;
                     break;
                  }

                  if (var1 == null) {
                     try {
                        var5.append("\n");
                        var1 = var5.toString();
                     } catch (Throwable var142) {
                        var10000 = var142;
                        boolean var162 = false;
                        break;
                     }

                     if (var151 != null) {
                        try {
                           var151.close();
                        } catch (Exception var139) {
                           al.a(var139);
                        }
                     }

                     return var1;
                  }

                  if (var3 % 4 == 0) {
                     if (var3 > 0) {
                        try {
                           var5.append("\n");
                        } catch (Throwable var143) {
                           var10000 = var143;
                           boolean var157 = false;
                           break;
                        }
                     }

                     try {
                        var5.append("  ");
                     } catch (Throwable var147) {
                        var10000 = var147;
                        boolean var158 = false;
                        break;
                     }
                  } else {
                     label728: {
                        try {
                           if (var1.length() <= 16) {
                              break label728;
                           }
                        } catch (Throwable var148) {
                           var10000 = var148;
                           boolean var159 = false;
                           break;
                        }

                        var2 = 28;
                     }

                     try {
                        var5.append("                ".substring(0, var2 - var4));
                     } catch (Throwable var146) {
                        var10000 = var146;
                        boolean var160 = false;
                        break;
                     }
                  }

                  try {
                     var4 = var1.length();
                     var5.append(var1);
                  } catch (Throwable var145) {
                     var10000 = var145;
                     boolean var161 = false;
                     break;
                  }

                  var3++;
               }
            }

            Throwable var153 = var10000;

            try {
               al.a(var153);
            } finally {
               if (var151 != null) {
                  try {
                     var151.close();
                  } catch (Exception var138) {
                     al.a(var138);
                  }
               }
            }

            return null;
         }

         if (var151 != null) {
            try {
               var151.close();
            } catch (Exception var140) {
               al.a(var140);
            }
         }

         return null;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static String c(String var0, String var1) {
      BufferedReader var68 = ap.b(var0, "map_record.txt");
      if (var68 == null) {
         return null;
      } else {
         label372: {
            Throwable var10000;
            label373: {
               StringBuilder var2;
               String var3;
               try {
                  var2 = new StringBuilder();
                  var3 = var68.readLine();
               } catch (Throwable var67) {
                  var10000 = var67;
                  boolean var10001 = false;
                  break label373;
               }

               if (var3 == null) {
                  break label372;
               }

               try {
                  if (!var3.startsWith(var1)) {
                     break label372;
                  }
               } catch (Throwable var65) {
                  var10000 = var65;
                  boolean var72 = false;
                  break label373;
               }

               while (true) {
                  try {
                     var1 = var68.readLine();
                  } catch (Throwable var64) {
                     var10000 = var64;
                     boolean var73 = false;
                     break;
                  }

                  if (var1 == null) {
                     try {
                        var1 = var2.toString();
                     } catch (Throwable var63) {
                        var10000 = var63;
                        boolean var75 = false;
                        break;
                     }

                     if (var68 != null) {
                        try {
                           var68.close();
                        } catch (Exception var60) {
                           al.a(var60);
                        }
                     }

                     return var1;
                  }

                  try {
                     var2.append("  ");
                     var2.append(var1);
                     var2.append("\n");
                  } catch (Throwable var66) {
                     var10000 = var66;
                     boolean var74 = false;
                     break;
                  }
               }
            }

            Throwable var70 = var10000;

            try {
               al.a(var70);
            } finally {
               if (var68 != null) {
                  try {
                     var68.close();
                  } catch (Exception var59) {
                     al.a(var59);
                  }
               }
            }

            return null;
         }

         if (var68 != null) {
            try {
               var68.close();
            } catch (Exception var61) {
               al.a(var61);
            }
         }

         return null;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void c(String var0) {
      if (var0 != null) {
         Throwable var10000;
         label170: {
            try {
               File var3 = new File(var0);
               if (!var3.canRead() || !var3.isDirectory()) {
                  return;
               }

               var16 = var3.listFiles();
            } catch (Throwable var15) {
               var10000 = var15;
               boolean var10001 = false;
               break label170;
            }

            if (var16 == null) {
               return;
            }

            int var2;
            try {
               var2 = var16.length;
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var19 = false;
               break label170;
            }

            int var1 = 0;

            while (true) {
               if (var1 >= var2) {
                  return;
               }

               File var18 = var16[var1];

               try {
                  if (var18.canRead() && var18.canWrite() && var18.length() == 0L) {
                     var18.delete();
                     al.c("Delete empty record file %s", var18.getAbsoluteFile());
                  }
               } catch (Throwable var13) {
                  var10000 = var13;
                  boolean var20 = false;
                  break;
               }

               var1++;
            }
         }

         Throwable var17 = var10000;
         al.a(var17);
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private static Map<String, Integer> d(String var0) {
      if (var0 == null) {
         return null;
      } else {
         Exception var10000;
         label48: {
            int var2;
            String[] var4;
            HashMap var7;
            try {
               var7 = new HashMap();
               var4 = var0.split(",");
               var2 = var4.length;
            } catch (Exception var10) {
               var10000 = var10;
               boolean var10001 = false;
               break label48;
            }

            int var1 = 0;

            while (true) {
               if (var1 >= var2) {
                  return var7;
               }

               String var6 = var4[var1];

               String[] var5;
               try {
                  var5 = var6.split(":");
                  if (var5.length != 2) {
                     al.e("error format at %s", var6);
                     return null;
                  }
               } catch (Exception var9) {
                  var10000 = var9;
                  boolean var12 = false;
                  break;
               }

               try {
                  int var3 = Integer.parseInt(var5[1]);
                  var7.put(var5[0], var3);
               } catch (Exception var8) {
                  var10000 = var8;
                  boolean var13 = false;
                  break;
               }

               var1++;
            }
         }

         Exception var11 = var10000;
         al.e("error format intStateStr %s", var0);
         var11.printStackTrace();
         return null;
      }
   }
}
