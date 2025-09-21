package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import com.umeng.commonsdk.statistics.common.DataHelper;
import com.umeng.commonsdk.statistics.common.HelperUtils;
import com.umeng.commonsdk.statistics.common.ULog;
import com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback;
import com.umeng.commonsdk.statistics.internal.UMImprintPreProcessCallback;
import com.umeng.commonsdk.utils.FileLockCallback;
import com.umeng.commonsdk.utils.FileLockUtil;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import java.util.Map.Entry;

public class ImprintHandler implements FileLockCallback {
   private static final String a = "ImprintHandler";
   private static Object b = new Object();
   private static final String c = ".imprint";
   private static final byte[] d = "pbl0".getBytes();
   private static Map<String, ArrayList<UMImprintChangeCallback>> f = new HashMap<>();
   private static Object g = new Object();
   private static ImprintHandler j = null;
   private static Context k;
   private static FileLockUtil l;
   private static final int m = 0;
   private static final int n = 1;
   private static Map<String, UMImprintPreProcessCallback> o = new HashMap<>();
   private static Object p = new Object();
   private com.umeng.commonsdk.statistics.internal.d e;
   private ImprintHandler.a h = new ImprintHandler.a();
   private com.umeng.commonsdk.statistics.proto.d i = null;

   private ImprintHandler(Context var1) {
      k = var1.getApplicationContext();
   }

   private com.umeng.commonsdk.statistics.proto.d a(
      com.umeng.commonsdk.statistics.proto.d param1, com.umeng.commonsdk.statistics.proto.d param2, Map<String, String> param3
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 000: aload 2
      // 001: ifnonnull 006
      // 004: aload 1
      // 005: areturn
      // 006: aload 1
      // 007: invokevirtual com/umeng/commonsdk/statistics/proto/d.c ()Ljava/util/Map;
      // 00a: astore 8
      // 00c: aload 2
      // 00d: invokevirtual com/umeng/commonsdk/statistics/proto/d.c ()Ljava/util/Map;
      // 010: invokeinterface java/util/Map.entrySet ()Ljava/util/Set; 1
      // 015: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 01a: astore 7
      // 01c: aload 7
      // 01e: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 023: ifeq 1cd
      // 026: aload 7
      // 028: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 02d: checkcast java/util/Map$Entry
      // 030: astore 13
      // 032: aload 13
      // 034: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
      // 039: checkcast com/umeng/commonsdk/statistics/proto/e
      // 03c: invokevirtual com/umeng/commonsdk/statistics/proto/e.d ()Z
      // 03f: istore 6
      // 041: bipush 0
      // 042: istore 4
      // 044: bipush 0
      // 045: istore 5
      // 047: iload 6
      // 049: ifeq 14f
      // 04c: aload 13
      // 04e: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 053: checkcast java/lang/String
      // 056: astore 9
      // 058: aload 13
      // 05a: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
      // 05f: checkcast com/umeng/commonsdk/statistics/proto/e
      // 062: getfield com/umeng/commonsdk/statistics/proto/e.a Ljava/lang/String;
      // 065: astore 10
      // 067: getstatic com/umeng/commonsdk/statistics/idtracking/ImprintHandler.p Ljava/lang/Object;
      // 06a: astore 11
      // 06c: aload 11
      // 06e: monitorenter
      // 06f: iload 5
      // 071: istore 4
      // 073: aload 9
      // 075: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 078: ifne 0b9
      // 07b: iload 5
      // 07d: istore 4
      // 07f: getstatic com/umeng/commonsdk/statistics/idtracking/ImprintHandler.o Ljava/util/Map;
      // 082: aload 9
      // 084: invokeinterface java/util/Map.containsKey (Ljava/lang/Object;)Z 2
      // 089: ifeq 0b9
      // 08c: getstatic com/umeng/commonsdk/statistics/idtracking/ImprintHandler.o Ljava/util/Map;
      // 08f: aload 9
      // 091: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 096: checkcast com/umeng/commonsdk/statistics/internal/UMImprintPreProcessCallback
      // 099: astore 12
      // 09b: iload 5
      // 09d: istore 4
      // 09f: aload 12
      // 0a1: ifnull 0b9
      // 0a4: iload 5
      // 0a6: istore 4
      // 0a8: aload 12
      // 0aa: aload 9
      // 0ac: aload 10
      // 0ae: invokeinterface com/umeng/commonsdk/statistics/internal/UMImprintPreProcessCallback.onPreProcessImprintKey (Ljava/lang/String;Ljava/lang/String;)Z 3
      // 0b3: ifeq 0b9
      // 0b6: bipush 1
      // 0b7: istore 4
      // 0b9: aload 11
      // 0bb: monitorexit
      // 0bc: iload 4
      // 0be: ifne 11b
      // 0c1: aload 8
      // 0c3: aload 13
      // 0c5: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 0ca: aload 13
      // 0cc: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
      // 0d1: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 0d6: pop
      // 0d7: getstatic com/umeng/commonsdk/statistics/idtracking/ImprintHandler.g Ljava/lang/Object;
      // 0da: astore 11
      // 0dc: aload 11
      // 0de: monitorenter
      // 0df: aload 9
      // 0e1: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 0e4: ifne 10f
      // 0e7: getstatic com/umeng/commonsdk/statistics/idtracking/ImprintHandler.f Ljava/util/Map;
      // 0ea: aload 9
      // 0ec: invokeinterface java/util/Map.containsKey (Ljava/lang/Object;)Z 2
      // 0f1: ifeq 10f
      // 0f4: getstatic com/umeng/commonsdk/statistics/idtracking/ImprintHandler.f Ljava/util/Map;
      // 0f7: aload 9
      // 0f9: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 0fe: checkcast java/util/ArrayList
      // 101: ifnull 10f
      // 104: aload 3
      // 105: aload 9
      // 107: aload 10
      // 109: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 10e: pop
      // 10f: aload 11
      // 111: monitorexit
      // 112: goto 01c
      // 115: astore 1
      // 116: aload 11
      // 118: monitorexit
      // 119: aload 1
      // 11a: athrow
      // 11b: new java/lang/StringBuilder
      // 11e: dup
      // 11f: invokespecial java/lang/StringBuilder.<init> ()V
      // 122: astore 10
      // 124: aload 10
      // 126: ldc "--->>> merge: ["
      // 128: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 12b: pop
      // 12c: aload 10
      // 12e: aload 9
      // 130: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 133: pop
      // 134: aload 10
      // 136: ldc "] should be ignored."
      // 138: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 13b: pop
      // 13c: ldc "MobclickRT"
      // 13e: aload 10
      // 140: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 143: invokestatic com/umeng/commonsdk/debug/UMRTLog.i (Ljava/lang/String;Ljava/lang/String;)V
      // 146: goto 01c
      // 149: astore 1
      // 14a: aload 11
      // 14c: monitorexit
      // 14d: aload 1
      // 14e: athrow
      // 14f: aload 13
      // 151: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 156: checkcast java/lang/String
      // 159: astore 10
      // 15b: getstatic com/umeng/commonsdk/statistics/idtracking/ImprintHandler.g Ljava/lang/Object;
      // 15e: astore 9
      // 160: aload 9
      // 162: monitorenter
      // 163: aload 10
      // 165: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 168: ifne 1ae
      // 16b: getstatic com/umeng/commonsdk/statistics/idtracking/ImprintHandler.f Ljava/util/Map;
      // 16e: aload 10
      // 170: invokeinterface java/util/Map.containsKey (Ljava/lang/Object;)Z 2
      // 175: ifeq 1ae
      // 178: getstatic com/umeng/commonsdk/statistics/idtracking/ImprintHandler.f Ljava/util/Map;
      // 17b: aload 10
      // 17d: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 182: checkcast java/util/ArrayList
      // 185: astore 11
      // 187: aload 11
      // 189: ifnull 1ae
      // 18c: iload 4
      // 18e: aload 11
      // 190: invokevirtual java/util/ArrayList.size ()I
      // 193: if_icmpge 1ae
      // 196: aload 11
      // 198: iload 4
      // 19a: invokevirtual java/util/ArrayList.get (I)Ljava/lang/Object;
      // 19d: checkcast com/umeng/commonsdk/statistics/internal/UMImprintChangeCallback
      // 1a0: aload 10
      // 1a2: aconst_null
      // 1a3: invokeinterface com/umeng/commonsdk/statistics/internal/UMImprintChangeCallback.onImprintValueChanged (Ljava/lang/String;Ljava/lang/String;)V 3
      // 1a8: iinc 4 1
      // 1ab: goto 18c
      // 1ae: aload 9
      // 1b0: monitorexit
      // 1b1: aload 8
      // 1b3: aload 10
      // 1b5: invokeinterface java/util/Map.remove (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 1ba: pop
      // 1bb: aload 0
      // 1bc: getfield com/umeng/commonsdk/statistics/idtracking/ImprintHandler.h Lcom/umeng/commonsdk/statistics/idtracking/ImprintHandler$a;
      // 1bf: aload 10
      // 1c1: invokevirtual com/umeng/commonsdk/statistics/idtracking/ImprintHandler$a.a (Ljava/lang/String;)V
      // 1c4: goto 01c
      // 1c7: astore 1
      // 1c8: aload 9
      // 1ca: monitorexit
      // 1cb: aload 1
      // 1cc: athrow
      // 1cd: aload 1
      // 1ce: aload 2
      // 1cf: invokevirtual com/umeng/commonsdk/statistics/proto/d.f ()I
      // 1d2: invokevirtual com/umeng/commonsdk/statistics/proto/d.a (I)Lcom/umeng/commonsdk/statistics/proto/d;
      // 1d5: pop
      // 1d6: aload 1
      // 1d7: aload 0
      // 1d8: aload 1
      // 1d9: invokevirtual com/umeng/commonsdk/statistics/idtracking/ImprintHandler.a (Lcom/umeng/commonsdk/statistics/proto/d;)Ljava/lang/String;
      // 1dc: invokevirtual com/umeng/commonsdk/statistics/proto/d.a (Ljava/lang/String;)Lcom/umeng/commonsdk/statistics/proto/d;
      // 1df: pop
      // 1e0: aload 1
      // 1e1: areturn
   }

   private void a(File param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield com/umeng/commonsdk/statistics/idtracking/ImprintHandler.i Lcom/umeng/commonsdk/statistics/proto/d;
      // 04: ifnonnull 08
      // 07: return
      // 08: getstatic com/umeng/commonsdk/statistics/idtracking/ImprintHandler.b Ljava/lang/Object;
      // 0b: astore 2
      // 0c: aload 2
      // 0d: monitorenter
      // 0e: new com/umeng/analytics/pro/bc
      // 11: astore 3
      // 12: aload 3
      // 13: invokespecial com/umeng/analytics/pro/bc.<init> ()V
      // 16: aload 3
      // 17: aload 0
      // 18: getfield com/umeng/commonsdk/statistics/idtracking/ImprintHandler.i Lcom/umeng/commonsdk/statistics/proto/d;
      // 1b: invokevirtual com/umeng/analytics/pro/bc.a (Lcom/umeng/analytics/pro/at;)[B
      // 1e: astore 4
      // 20: new java/io/FileOutputStream
      // 23: astore 3
      // 24: aload 3
      // 25: aload 1
      // 26: invokespecial java/io/FileOutputStream.<init> (Ljava/io/File;)V
      // 29: aload 3
      // 2a: aload 4
      // 2c: invokevirtual java/io/FileOutputStream.write ([B)V
      // 2f: aload 3
      // 30: invokevirtual java/io/FileOutputStream.flush ()V
      // 33: aload 3
      // 34: invokestatic com/umeng/commonsdk/statistics/common/HelperUtils.safeClose (Ljava/io/OutputStream;)V
      // 37: aload 2
      // 38: monitorexit
      // 39: goto 4d
      // 3c: astore 1
      // 3d: aload 3
      // 3e: invokestatic com/umeng/commonsdk/statistics/common/HelperUtils.safeClose (Ljava/io/OutputStream;)V
      // 41: aload 1
      // 42: athrow
      // 43: astore 1
      // 44: aload 2
      // 45: monitorexit
      // 46: aload 1
      // 47: athrow
      // 48: astore 1
      // 49: aload 1
      // 4a: invokevirtual java/lang/Exception.printStackTrace ()V
      // 4d: return
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void a(String var0, UMImprintChangeCallback var1) {
      Object var6 = g;
      synchronized (var6){} // $VF: monitorenter 

      Throwable var173;
      label905: {
         label904: {
            label903: {
               label909: {
                  label910: {
                     boolean var5;
                     try {
                        var5 = f.containsKey(var0);
                     } catch (Throwable var162) {
                        var173 = var162;
                        boolean var10001 = false;
                        break label910;
                     }

                     int var3 = 0;
                     int var2 = 0;
                     label889:
                     if (var5) {
                        try {
                           var165 = f.get(var0);
                           var3 = var165.size();
                           StringBuilder var172 = new StringBuilder();
                           var172.append("--->>> addCallback: before add: callbacks size is: ");
                           var172.append(var3);
                           ULog.i(var172.toString());
                        } catch (Throwable var160) {
                           var173 = var160;
                           boolean var178 = false;
                           break label889;
                        }

                        while (true) {
                           if (var2 >= var3) {
                              try {
                                 var165.add(var1);
                                 StringBuilder var169 = new StringBuilder();
                                 var169.append("--->>> addCallback: after add: callbacks size is: ");
                                 var169.append(var165.size());
                                 ULog.i(var169.toString());
                                 break label909;
                              } catch (Throwable var158) {
                                 var173 = var158;
                                 boolean var181 = false;
                                 break;
                              }
                           }

                           try {
                              if (var1 == var165.get(var2)) {
                                 ULog.i("--->>> addCallback: callback has exist, just exit");
                                 break label904;
                              }
                           } catch (Throwable var163) {
                              var173 = var163;
                              boolean var179 = false;
                              break;
                           }

                           var2++;
                        }
                     } else {
                        label913: {
                           int var4;
                           ArrayList var7;
                           try {
                              var7 = new ArrayList();
                              var4 = var7.size();
                              StringBuilder var8 = new StringBuilder();
                              var8.append("--->>> addCallback: before add: callbacks size is: ");
                              var8.append(var4);
                              ULog.i(var8.toString());
                           } catch (Throwable var161) {
                              var173 = var161;
                              boolean var174 = false;
                              break label913;
                           }

                           var2 = var3;

                           while (true) {
                              if (var2 >= var4) {
                                 try {
                                    var7.add(var1);
                                    StringBuilder var168 = new StringBuilder();
                                    var168.append("--->>> addCallback: after add: callbacks size is: ");
                                    var168.append(var7.size());
                                    ULog.i(var168.toString());
                                    f.put(var0, var7);
                                    break label909;
                                 } catch (Throwable var159) {
                                    var173 = var159;
                                    boolean var177 = false;
                                    break;
                                 }
                              }

                              try {
                                 if (var1 == var7.get(var2)) {
                                    ULog.i("--->>> addCallback: callback has exist, just exit");
                                    break label903;
                                 }
                              } catch (Throwable var164) {
                                 var173 = var164;
                                 boolean var175 = false;
                                 break;
                              }

                              var2++;
                           }
                        }
                     }
                  }

                  Throwable var166 = var173;

                  try {
                     UMCrashManager.reportCrash(k, var166);
                  } catch (Throwable var157) {
                     var173 = var157;
                     boolean var182 = false;
                     break label905;
                  }
               }

               try {
                  // $VF: monitorexit
                  return;
               } catch (Throwable var156) {
                  var173 = var156;
                  boolean var183 = false;
                  break label905;
               }
            }

            try {
               // $VF: monitorexit
               return;
            } catch (Throwable var155) {
               var173 = var155;
               boolean var176 = false;
               break label905;
            }
         }

         label857:
         try {
            // $VF: monitorexit
            return;
         } catch (Throwable var154) {
            var173 = var154;
            boolean var180 = false;
            break label857;
         }
      }

      while (true) {
         Throwable var167 = var173;

         try {
            // $VF: monitorexit
            throw var167;
         } catch (Throwable var153) {
            var173 = var153;
            boolean var184 = false;
            continue;
         }
      }
   }

   private boolean a(String var1, String var2) {
      return var1 == null ? var2 == null : var1.equals(var2);
   }

   private static void b(String param0, UMImprintChangeCallback param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 004: ifne 107
      // 007: aload 1
      // 008: ifnonnull 00e
      // 00b: goto 107
      // 00e: getstatic com/umeng/commonsdk/statistics/idtracking/ImprintHandler.g Ljava/lang/Object;
      // 011: astore 4
      // 013: aload 4
      // 015: monitorenter
      // 016: getstatic com/umeng/commonsdk/statistics/idtracking/ImprintHandler.f Ljava/util/Map;
      // 019: aload 0
      // 01a: invokeinterface java/util/Map.containsKey (Ljava/lang/Object;)Z 2
      // 01f: ifeq 0fd
      // 022: getstatic com/umeng/commonsdk/statistics/idtracking/ImprintHandler.f Ljava/util/Map;
      // 025: aload 0
      // 026: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 02b: checkcast java/util/ArrayList
      // 02e: astore 5
      // 030: aload 1
      // 031: ifnull 0fd
      // 034: aload 5
      // 036: invokevirtual java/util/ArrayList.size ()I
      // 039: ifle 0fd
      // 03c: aload 5
      // 03e: invokevirtual java/util/ArrayList.size ()I
      // 041: istore 3
      // 042: new java/lang/StringBuilder
      // 045: astore 6
      // 047: aload 6
      // 049: invokespecial java/lang/StringBuilder.<init> ()V
      // 04c: aload 6
      // 04e: ldc_w "--->>> removeCallback: before remove: callbacks size is: "
      // 051: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 054: pop
      // 055: aload 6
      // 057: iload 3
      // 058: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 05b: pop
      // 05c: aload 6
      // 05e: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 061: invokestatic com/umeng/commonsdk/statistics/common/ULog.i (Ljava/lang/String;)V
      // 064: bipush 0
      // 065: istore 2
      // 066: iload 2
      // 067: iload 3
      // 068: if_icmpge 0a2
      // 06b: aload 1
      // 06c: aload 5
      // 06e: iload 2
      // 06f: invokevirtual java/util/ArrayList.get (I)Ljava/lang/Object;
      // 072: if_acmpne 09c
      // 075: new java/lang/StringBuilder
      // 078: astore 1
      // 079: aload 1
      // 07a: invokespecial java/lang/StringBuilder.<init> ()V
      // 07d: aload 1
      // 07e: ldc_w "--->>> removeCallback: remove index "
      // 081: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 084: pop
      // 085: aload 1
      // 086: iload 2
      // 087: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 08a: pop
      // 08b: aload 1
      // 08c: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 08f: invokestatic com/umeng/commonsdk/statistics/common/ULog.i (Ljava/lang/String;)V
      // 092: aload 5
      // 094: iload 2
      // 095: invokevirtual java/util/ArrayList.remove (I)Ljava/lang/Object;
      // 098: pop
      // 099: goto 0a2
      // 09c: iinc 2 1
      // 09f: goto 066
      // 0a2: new java/lang/StringBuilder
      // 0a5: astore 1
      // 0a6: aload 1
      // 0a7: invokespecial java/lang/StringBuilder.<init> ()V
      // 0aa: aload 1
      // 0ab: ldc_w "--->>> removeCallback: after remove: callbacks size is: "
      // 0ae: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0b1: pop
      // 0b2: aload 1
      // 0b3: aload 5
      // 0b5: invokevirtual java/util/ArrayList.size ()I
      // 0b8: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 0bb: pop
      // 0bc: aload 1
      // 0bd: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 0c0: invokestatic com/umeng/commonsdk/statistics/common/ULog.i (Ljava/lang/String;)V
      // 0c3: aload 5
      // 0c5: invokevirtual java/util/ArrayList.size ()I
      // 0c8: ifne 0fd
      // 0cb: new java/lang/StringBuilder
      // 0ce: astore 1
      // 0cf: aload 1
      // 0d0: invokespecial java/lang/StringBuilder.<init> ()V
      // 0d3: aload 1
      // 0d4: ldc_w "--->>> removeCallback: remove key from map: key = "
      // 0d7: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0da: pop
      // 0db: aload 1
      // 0dc: aload 0
      // 0dd: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0e0: pop
      // 0e1: aload 1
      // 0e2: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 0e5: invokestatic com/umeng/commonsdk/statistics/common/ULog.i (Ljava/lang/String;)V
      // 0e8: getstatic com/umeng/commonsdk/statistics/idtracking/ImprintHandler.f Ljava/util/Map;
      // 0eb: aload 0
      // 0ec: invokeinterface java/util/Map.remove (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 0f1: pop
      // 0f2: goto 0fd
      // 0f5: astore 0
      // 0f6: getstatic com/umeng/commonsdk/statistics/idtracking/ImprintHandler.k Landroid/content/Context;
      // 0f9: aload 0
      // 0fa: invokestatic com/umeng/commonsdk/internal/crash/UMCrashManager.reportCrash (Landroid/content/Context;Ljava/lang/Throwable;)V
      // 0fd: aload 4
      // 0ff: monitorexit
      // 100: return
      // 101: astore 0
      // 102: aload 4
      // 104: monitorexit
      // 105: aload 0
      // 106: athrow
      // 107: return
   }

   private boolean c(com.umeng.commonsdk.statistics.proto.d var1) {
      if (!var1.i().equals(this.a(var1))) {
         return false;
      } else {
         for (com.umeng.commonsdk.statistics.proto.e var4 : var1.c().values()) {
            byte[] var3 = DataHelper.reverseHexString(var4.h());
            byte[] var6 = this.a(var4);

            for (int var2 = 0; var2 < 4; var2++) {
               if (var3[var2] != var6[var2]) {
                  return false;
               }
            }
         }

         return true;
      }
   }

   private com.umeng.commonsdk.statistics.proto.d d(com.umeng.commonsdk.statistics.proto.d var1) {
      Map var2 = var1.c();
      if (var2.containsKey("umtt")) {
         var2.remove("umtt");
         this.h.a("umtt");
         var1.a(var1.f());
         var1.a(this.a(var1));
      }

      return var1;
   }

   private com.umeng.commonsdk.statistics.proto.d e(com.umeng.commonsdk.statistics.proto.d param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 000: aload 1
      // 001: invokevirtual com/umeng/commonsdk/statistics/proto/d.c ()Ljava/util/Map;
      // 004: astore 5
      // 006: new java/util/ArrayList
      // 009: dup
      // 00a: aload 5
      // 00c: invokeinterface java/util/Map.size ()I 1
      // 011: bipush 2
      // 012: idiv
      // 013: invokespecial java/util/ArrayList.<init> (I)V
      // 016: astore 8
      // 018: aload 5
      // 01a: invokeinterface java/util/Map.entrySet ()Ljava/util/Set; 1
      // 01f: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 024: astore 6
      // 026: aload 6
      // 028: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 02d: istore 4
      // 02f: bipush 0
      // 030: istore 3
      // 031: iload 4
      // 033: ifeq 13c
      // 036: aload 6
      // 038: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 03d: checkcast java/util/Map$Entry
      // 040: astore 9
      // 042: aload 9
      // 044: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
      // 049: checkcast com/umeng/commonsdk/statistics/proto/e
      // 04c: invokevirtual com/umeng/commonsdk/statistics/proto/e.d ()Z
      // 04f: ifne 064
      // 052: aload 8
      // 054: aload 9
      // 056: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 05b: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 060: pop
      // 061: goto 026
      // 064: aload 9
      // 066: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 06b: checkcast java/lang/String
      // 06e: astore 7
      // 070: aload 9
      // 072: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
      // 077: checkcast com/umeng/commonsdk/statistics/proto/e
      // 07a: getfield com/umeng/commonsdk/statistics/proto/e.a Ljava/lang/String;
      // 07d: astore 9
      // 07f: getstatic com/umeng/commonsdk/statistics/idtracking/ImprintHandler.p Ljava/lang/Object;
      // 082: astore 10
      // 084: aload 10
      // 086: monitorenter
      // 087: aload 7
      // 089: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 08c: ifne 0c3
      // 08f: getstatic com/umeng/commonsdk/statistics/idtracking/ImprintHandler.o Ljava/util/Map;
      // 092: aload 7
      // 094: invokeinterface java/util/Map.containsKey (Ljava/lang/Object;)Z 2
      // 099: ifeq 0c3
      // 09c: getstatic com/umeng/commonsdk/statistics/idtracking/ImprintHandler.o Ljava/util/Map;
      // 09f: aload 7
      // 0a1: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 0a6: checkcast com/umeng/commonsdk/statistics/internal/UMImprintPreProcessCallback
      // 0a9: astore 11
      // 0ab: aload 11
      // 0ad: ifnull 0c3
      // 0b0: aload 11
      // 0b2: aload 7
      // 0b4: aload 9
      // 0b6: invokeinterface com/umeng/commonsdk/statistics/internal/UMImprintPreProcessCallback.onPreProcessImprintKey (Ljava/lang/String;Ljava/lang/String;)Z 3
      // 0bb: ifeq 0c3
      // 0be: bipush 1
      // 0bf: istore 2
      // 0c0: goto 0c5
      // 0c3: bipush 0
      // 0c4: istore 2
      // 0c5: aload 10
      // 0c7: monitorexit
      // 0c8: iload 2
      // 0c9: ifeq 0d6
      // 0cc: aload 8
      // 0ce: aload 7
      // 0d0: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 0d5: pop
      // 0d6: getstatic com/umeng/commonsdk/statistics/idtracking/ImprintHandler.g Ljava/lang/Object;
      // 0d9: astore 10
      // 0db: aload 10
      // 0dd: monitorenter
      // 0de: aload 7
      // 0e0: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 0e3: ifne 12a
      // 0e6: getstatic com/umeng/commonsdk/statistics/idtracking/ImprintHandler.f Ljava/util/Map;
      // 0e9: aload 7
      // 0eb: invokeinterface java/util/Map.containsKey (Ljava/lang/Object;)Z 2
      // 0f0: ifeq 12a
      // 0f3: getstatic com/umeng/commonsdk/statistics/idtracking/ImprintHandler.f Ljava/util/Map;
      // 0f6: aload 7
      // 0f8: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 0fd: checkcast java/util/ArrayList
      // 100: astore 11
      // 102: aload 11
      // 104: ifnull 12a
      // 107: iload 3
      // 108: istore 2
      // 109: iload 2
      // 10a: aload 11
      // 10c: invokevirtual java/util/ArrayList.size ()I
      // 10f: if_icmpge 12a
      // 112: aload 11
      // 114: iload 2
      // 115: invokevirtual java/util/ArrayList.get (I)Ljava/lang/Object;
      // 118: checkcast com/umeng/commonsdk/statistics/internal/UMImprintChangeCallback
      // 11b: aload 7
      // 11d: aload 9
      // 11f: invokeinterface com/umeng/commonsdk/statistics/internal/UMImprintChangeCallback.onImprintValueChanged (Ljava/lang/String;Ljava/lang/String;)V 3
      // 124: iinc 2 1
      // 127: goto 109
      // 12a: aload 10
      // 12c: monitorexit
      // 12d: goto 026
      // 130: astore 1
      // 131: aload 10
      // 133: monitorexit
      // 134: aload 1
      // 135: athrow
      // 136: astore 1
      // 137: aload 10
      // 139: monitorexit
      // 13a: aload 1
      // 13b: athrow
      // 13c: aload 8
      // 13e: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 143: astore 7
      // 145: aload 7
      // 147: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 14c: ifeq 1c4
      // 14f: aload 7
      // 151: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 156: checkcast java/lang/String
      // 159: astore 9
      // 15b: getstatic com/umeng/commonsdk/statistics/idtracking/ImprintHandler.g Ljava/lang/Object;
      // 15e: astore 6
      // 160: aload 6
      // 162: monitorenter
      // 163: aload 9
      // 165: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 168: ifne 1ae
      // 16b: getstatic com/umeng/commonsdk/statistics/idtracking/ImprintHandler.f Ljava/util/Map;
      // 16e: aload 9
      // 170: invokeinterface java/util/Map.containsKey (Ljava/lang/Object;)Z 2
      // 175: ifeq 1ae
      // 178: getstatic com/umeng/commonsdk/statistics/idtracking/ImprintHandler.f Ljava/util/Map;
      // 17b: aload 9
      // 17d: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 182: checkcast java/util/ArrayList
      // 185: astore 8
      // 187: aload 8
      // 189: ifnull 1ae
      // 18c: bipush 0
      // 18d: istore 2
      // 18e: iload 2
      // 18f: aload 8
      // 191: invokevirtual java/util/ArrayList.size ()I
      // 194: if_icmpge 1ae
      // 197: aload 8
      // 199: iload 2
      // 19a: invokevirtual java/util/ArrayList.get (I)Ljava/lang/Object;
      // 19d: checkcast com/umeng/commonsdk/statistics/internal/UMImprintChangeCallback
      // 1a0: aload 9
      // 1a2: aconst_null
      // 1a3: invokeinterface com/umeng/commonsdk/statistics/internal/UMImprintChangeCallback.onImprintValueChanged (Ljava/lang/String;Ljava/lang/String;)V 3
      // 1a8: iinc 2 1
      // 1ab: goto 18e
      // 1ae: aload 6
      // 1b0: monitorexit
      // 1b1: aload 5
      // 1b3: aload 9
      // 1b5: invokeinterface java/util/Map.remove (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 1ba: pop
      // 1bb: goto 145
      // 1be: astore 1
      // 1bf: aload 6
      // 1c1: monitorexit
      // 1c2: aload 1
      // 1c3: athrow
      // 1c4: aload 1
      // 1c5: areturn
   }

   private void e() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: new java/io/File
      // 03: dup
      // 04: getstatic com/umeng/commonsdk/statistics/idtracking/ImprintHandler.k Landroid/content/Context;
      // 07: invokevirtual android/content/Context.getFilesDir ()Ljava/io/File;
      // 0a: ldc ".imprint"
      // 0c: invokespecial java/io/File.<init> (Ljava/io/File;Ljava/lang/String;)V
      // 0f: astore 1
      // 10: getstatic com/umeng/commonsdk/statistics/idtracking/ImprintHandler.b Ljava/lang/Object;
      // 13: astore 5
      // 15: aload 5
      // 17: monitorenter
      // 18: aload 1
      // 19: invokevirtual java/io/File.exists ()Z
      // 1c: ifne 23
      // 1f: aload 5
      // 21: monitorexit
      // 22: return
      // 23: aconst_null
      // 24: astore 4
      // 26: getstatic com/umeng/commonsdk/statistics/idtracking/ImprintHandler.k Landroid/content/Context;
      // 29: ldc ".imprint"
      // 2b: invokevirtual android/content/Context.openFileInput (Ljava/lang/String;)Ljava/io/FileInputStream;
      // 2e: astore 1
      // 2f: aload 1
      // 30: astore 2
      // 31: aload 1
      // 32: invokestatic com/umeng/commonsdk/statistics/common/HelperUtils.readStreamToByteArray (Ljava/io/InputStream;)[B
      // 35: astore 3
      // 36: aload 3
      // 37: astore 2
      // 38: aload 1
      // 39: invokestatic com/umeng/commonsdk/statistics/common/HelperUtils.safeClose (Ljava/io/InputStream;)V
      // 3c: goto 58
      // 3f: astore 3
      // 40: goto 4c
      // 43: astore 1
      // 44: aconst_null
      // 45: astore 2
      // 46: goto 98
      // 49: astore 3
      // 4a: aconst_null
      // 4b: astore 1
      // 4c: aload 1
      // 4d: astore 2
      // 4e: aload 3
      // 4f: invokevirtual java/lang/Exception.printStackTrace ()V
      // 52: aload 4
      // 54: astore 2
      // 55: goto 38
      // 58: aload 2
      // 59: ifnull 93
      // 5c: new com/umeng/commonsdk/statistics/proto/d
      // 5f: astore 3
      // 60: aload 3
      // 61: invokespecial com/umeng/commonsdk/statistics/proto/d.<init> ()V
      // 64: new com/umeng/analytics/pro/aw
      // 67: astore 1
      // 68: aload 1
      // 69: invokespecial com/umeng/analytics/pro/aw.<init> ()V
      // 6c: aload 1
      // 6d: aload 3
      // 6e: aload 2
      // 6f: invokevirtual com/umeng/analytics/pro/aw.a (Lcom/umeng/analytics/pro/at;[B)V
      // 72: aload 0
      // 73: aload 3
      // 74: putfield com/umeng/commonsdk/statistics/idtracking/ImprintHandler.i Lcom/umeng/commonsdk/statistics/proto/d;
      // 77: aload 0
      // 78: getfield com/umeng/commonsdk/statistics/idtracking/ImprintHandler.h Lcom/umeng/commonsdk/statistics/idtracking/ImprintHandler$a;
      // 7b: aload 3
      // 7c: invokevirtual com/umeng/commonsdk/statistics/idtracking/ImprintHandler$a.a (Lcom/umeng/commonsdk/statistics/proto/d;)V
      // 7f: aload 0
      // 80: aload 0
      // 81: aload 0
      // 82: getfield com/umeng/commonsdk/statistics/idtracking/ImprintHandler.i Lcom/umeng/commonsdk/statistics/proto/d;
      // 85: invokespecial com/umeng/commonsdk/statistics/idtracking/ImprintHandler.d (Lcom/umeng/commonsdk/statistics/proto/d;)Lcom/umeng/commonsdk/statistics/proto/d;
      // 88: putfield com/umeng/commonsdk/statistics/idtracking/ImprintHandler.i Lcom/umeng/commonsdk/statistics/proto/d;
      // 8b: goto 93
      // 8e: astore 1
      // 8f: aload 1
      // 90: invokevirtual java/lang/Exception.printStackTrace ()V
      // 93: aload 5
      // 95: monitorexit
      // 96: return
      // 97: astore 1
      // 98: aload 2
      // 99: invokestatic com/umeng/commonsdk/statistics/common/HelperUtils.safeClose (Ljava/io/InputStream;)V
      // 9c: aload 1
      // 9d: athrow
      // 9e: astore 1
      // 9f: aload 5
      // a1: monitorexit
      // a2: aload 1
      // a3: athrow
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static ImprintHandler getImprintService(Context var0) {
      Class<ImprintHandler> var1 = ImprintHandler.class;
      synchronized (var1){} // $VF: monitorenter 

      try {
         if (j == null) {
            ImprintHandler var2 = new ImprintHandler(var0);
            j = var2;
            FileLockUtil var5 = new FileLockUtil();
            l = var5;
            File var6 = new File(k.getFilesDir(), ".imprint");
            l.doFileOperateion(var6, j, 0);
         }

         var7 = j;
      } finally {
         // $VF: monitorexit
      }

      return var7;
   }

   public String a(com.umeng.commonsdk.statistics.proto.d var1) {
      StringBuilder var3 = new StringBuilder();

      for (Entry var4 : new TreeMap<>(var1.c()).entrySet()) {
         var3.append((String)var4.getKey());
         if (((com.umeng.commonsdk.statistics.proto.e)var4.getValue()).d()) {
            var3.append(((com.umeng.commonsdk.statistics.proto.e)var4.getValue()).b());
         }

         var3.append(((com.umeng.commonsdk.statistics.proto.e)var4.getValue()).e());
         var3.append(((com.umeng.commonsdk.statistics.proto.e)var4.getValue()).h());
      }

      var3.append(var1.b);
      return HelperUtils.MD5(var3.toString()).toLowerCase(Locale.US);
   }

   public void a(com.umeng.commonsdk.statistics.internal.d var1) {
      this.e = var1;
   }

   public void a(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 1
      // 01: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 04: ifne 89
      // 07: getstatic com/umeng/commonsdk/statistics/idtracking/ImprintHandler.p Ljava/lang/Object;
      // 0a: astore 2
      // 0b: aload 2
      // 0c: monitorenter
      // 0d: getstatic com/umeng/commonsdk/statistics/idtracking/ImprintHandler.o Ljava/util/Map;
      // 10: aload 1
      // 11: invokeinterface java/util/Map.containsKey (Ljava/lang/Object;)Z 2
      // 16: ifeq 4d
      // 19: new java/lang/StringBuilder
      // 1c: astore 3
      // 1d: aload 3
      // 1e: invokespecial java/lang/StringBuilder.<init> ()V
      // 21: aload 3
      // 22: ldc_w "--->>> unregistPreProcessCallback: unregist ["
      // 25: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 28: pop
      // 29: aload 3
      // 2a: aload 1
      // 2b: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 2e: pop
      // 2f: aload 3
      // 30: ldc_w "] success."
      // 33: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 36: pop
      // 37: ldc "MobclickRT"
      // 39: aload 3
      // 3a: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 3d: invokestatic com/umeng/commonsdk/debug/UMRTLog.i (Ljava/lang/String;Ljava/lang/String;)V
      // 40: getstatic com/umeng/commonsdk/statistics/idtracking/ImprintHandler.f Ljava/util/Map;
      // 43: aload 1
      // 44: invokeinterface java/util/Map.remove (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 49: pop
      // 4a: goto 7f
      // 4d: new java/lang/StringBuilder
      // 50: astore 3
      // 51: aload 3
      // 52: invokespecial java/lang/StringBuilder.<init> ()V
      // 55: aload 3
      // 56: ldc_w "--->>> unregistPreProcessCallback: can't find ["
      // 59: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 5c: pop
      // 5d: aload 3
      // 5e: aload 1
      // 5f: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 62: pop
      // 63: aload 3
      // 64: ldc_w "], pls regist first."
      // 67: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 6a: pop
      // 6b: ldc "MobclickRT"
      // 6d: aload 3
      // 6e: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 71: invokestatic com/umeng/commonsdk/debug/UMRTLog.i (Ljava/lang/String;Ljava/lang/String;)V
      // 74: goto 7f
      // 77: astore 1
      // 78: getstatic com/umeng/commonsdk/statistics/idtracking/ImprintHandler.k Landroid/content/Context;
      // 7b: aload 1
      // 7c: invokestatic com/umeng/commonsdk/internal/crash/UMCrashManager.reportCrash (Landroid/content/Context;Ljava/lang/Throwable;)V
      // 7f: aload 2
      // 80: monitorexit
      // 81: goto 89
      // 84: astore 1
      // 85: aload 2
      // 86: monitorexit
      // 87: aload 1
      // 88: athrow
      // 89: return
   }

   public byte[] a() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: monitorenter
      // 02: aload 0
      // 03: getfield com/umeng/commonsdk/statistics/idtracking/ImprintHandler.i Lcom/umeng/commonsdk/statistics/proto/d;
      // 06: astore 1
      // 07: aload 1
      // 08: ifnonnull 0f
      // 0b: aload 0
      // 0c: monitorexit
      // 0d: aconst_null
      // 0e: areturn
      // 0f: aload 1
      // 10: invokevirtual com/umeng/commonsdk/statistics/proto/d.b ()I
      // 13: ifgt 1a
      // 16: aload 0
      // 17: monitorexit
      // 18: aconst_null
      // 19: areturn
      // 1a: new com/umeng/analytics/pro/bc
      // 1d: astore 1
      // 1e: aload 1
      // 1f: invokespecial com/umeng/analytics/pro/bc.<init> ()V
      // 22: aload 1
      // 23: aload 0
      // 24: getfield com/umeng/commonsdk/statistics/idtracking/ImprintHandler.i Lcom/umeng/commonsdk/statistics/proto/d;
      // 27: invokevirtual com/umeng/analytics/pro/bc.a (Lcom/umeng/analytics/pro/at;)[B
      // 2a: astore 1
      // 2b: aload 0
      // 2c: monitorexit
      // 2d: aload 1
      // 2e: areturn
      // 2f: astore 1
      // 30: aload 0
      // 31: monitorexit
      // 32: aload 1
      // 33: athrow
      // 34: astore 1
      // 35: getstatic com/umeng/commonsdk/statistics/idtracking/ImprintHandler.k Landroid/content/Context;
      // 38: aload 1
      // 39: invokestatic com/umeng/commonsdk/internal/crash/UMCrashManager.reportCrash (Landroid/content/Context;Ljava/lang/Throwable;)V
      // 3c: aconst_null
      // 3d: areturn
   }

   public byte[] a(com.umeng.commonsdk.statistics.proto.e var1) {
      ByteBuffer var3 = ByteBuffer.allocate(8);
      var3.order(null);
      var3.putLong(var1.e());
      byte[] var5 = var3.array();
      byte[] var4 = d;
      byte[] var6 = new byte[4];

      for (int var2 = 0; var2 < 4; var2++) {
         var6[var2] = (byte)(var5[var2] ^ var4[var2]);
      }

      return var6;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public com.umeng.commonsdk.statistics.proto.d b() {
      synchronized (this){} // $VF: monitorenter 

      com.umeng.commonsdk.statistics.proto.d var1;
      try {
         var1 = this.i;
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void b(com.umeng.commonsdk.statistics.proto.d var1) {
      if (var1 == null) {
         if (AnalyticsConstants.UM_DEBUG) {
            UMRTLog.d("MobclickRT", "Imprint is null");
         }
      } else if (!this.c(var1)) {
         if (AnalyticsConstants.UM_DEBUG) {
            UMRTLog.e("MobclickRT", "Imprint is not valid");
         }
      } else {
         boolean var3 = AnalyticsConstants.UM_DEBUG;
         HashMap var7 = new HashMap();
         synchronized (this){} // $VF: monitorenter 

         boolean var4;
         label1357: {
            Throwable var10000;
            label1358: {
               com.umeng.commonsdk.statistics.proto.d var5;
               com.umeng.commonsdk.statistics.proto.d var8;
               try {
                  var5 = this.i;
                  var8 = this.d(var1);
               } catch (Throwable var190) {
                  var10000 = var190;
                  boolean var10001 = false;
                  break label1358;
               }

               Object var6 = null;
               String var191;
               if (var5 == null) {
                  var191 = null;
               } else {
                  try {
                     var191 = var5.i();
                  } catch (Throwable var189) {
                     var10000 = var189;
                     boolean var206 = false;
                     break label1358;
                  }
               }

               if (var5 == null) {
                  try {
                     var5 = this.e(var8);
                  } catch (Throwable var188) {
                     var10000 = var188;
                     boolean var207 = false;
                     break label1358;
                  }
               } else {
                  try {
                     var5 = this.a(var5, var8, var7);
                  } catch (Throwable var187) {
                     var10000 = var187;
                     boolean var208 = false;
                     break label1358;
                  }
               }

               try {
                  this.i = var5;
               } catch (Throwable var186) {
                  var10000 = var186;
                  boolean var209 = false;
                  break label1358;
               }

               String var197;
               if (var5 == null) {
                  var197 = (String)var6;
               } else {
                  try {
                     var197 = var5.i();
                  } catch (Throwable var185) {
                     var10000 = var185;
                     boolean var210 = false;
                     break label1358;
                  }
               }

               label1329:
               try {
                  var4 = this.a(var191, var197);
                  // $VF: monitorexit
                  break label1357;
               } catch (Throwable var184) {
                  var10000 = var184;
                  boolean var211 = false;
                  break label1329;
               }
            }

            while (true) {
               Throwable var192 = var10000;

               try {
                  // $VF: monitorexit
                  throw var192;
               } catch (Throwable var179) {
                  var10000 = var179;
                  boolean var212 = false;
                  continue;
               }
            }
         }

         if (this.i != null) {
            var3 = AnalyticsConstants.UM_DEBUG;
            if (var4 ^ true) {
               this.h.a(this.i);
               com.umeng.commonsdk.statistics.internal.d var193 = this.e;
               if (var193 != null) {
                  var193.onImprintChanged(this.h);
               }
            }
         }

         if (var7.size() > 0) {
            Object var194 = g;
            synchronized (var194){} // $VF: monitorenter 

            Throwable var205;
            label1360: {
               Iterator var198;
               try {
                  var198 = var7.entrySet().iterator();
               } catch (Throwable var181) {
                  var205 = var181;
                  boolean var213 = false;
                  break label1360;
               }

               label1319:
               while (true) {
                  String var200;
                  ArrayList var204;
                  try {
                     while (true) {
                        if (!var198.hasNext()) {
                           break label1319;
                        }

                        Entry var201 = (Entry)var198.next();
                        var200 = (String)var201.getKey();
                        var202 = (String)var201.getValue();
                        if (!TextUtils.isEmpty(var200) && f.containsKey(var200)) {
                           StringBuilder var203 = new StringBuilder();
                           var203.append("--->>> target imprint key is: ");
                           var203.append(var200);
                           var203.append("; value is: ");
                           var203.append(var202);
                           ULog.i(var203.toString());
                           var204 = f.get(var200);
                           break;
                        }
                     }
                  } catch (Throwable var183) {
                     var205 = var183;
                     boolean var214 = false;
                     break label1360;
                  }

                  if (var204 != null) {
                     int var2 = 0;

                     while (true) {
                        try {
                           if (var2 >= var204.size()) {
                              break;
                           }

                           ((UMImprintChangeCallback)var204.get(var2)).onImprintValueChanged(var200, var202);
                        } catch (Throwable var182) {
                           var205 = var182;
                           boolean var215 = false;
                           break label1360;
                        }

                        var2++;
                     }
                  }
               }

               label1296:
               try {
                  // $VF: monitorexit
                  return;
               } catch (Throwable var180) {
                  var205 = var180;
                  boolean var216 = false;
                  break label1296;
               }
            }

            while (true) {
               Throwable var199 = var205;

               try {
                  // $VF: monitorexit
                  throw var199;
               } catch (Throwable var178) {
                  var205 = var178;
                  boolean var217 = false;
                  continue;
               }
            }
         }
      }
   }

   public ImprintHandler.a c() {
      return this.h;
   }

   public void d() {
      if (this.i != null) {
         if (l != null) {
            File var1 = new File(k.getFilesDir(), ".imprint");
            if (!var1.exists()) {
               try {
                  var1.createNewFile();
               } catch (IOException var4) {
                  try {
                     var1.createNewFile();
                  } catch (IOException var3) {
                     UMCrashManager.reportCrash(k, var3);
                  }
               }
            }

            l.doFileOperateion(var1, j, 1);
         }
      }
   }

   @Override
   public boolean onFileLock(File var1, int var2) {
      if (var2 == 0) {
         j.e();
      } else if (var2 == 1) {
         j.a(var1);
      }

      return true;
   }

   @Override
   public boolean onFileLock(String var1) {
      return false;
   }

   @Override
   public boolean onFileLock(String var1, Object var2) {
      return false;
   }

   public void registImprintCallback(String var1, UMImprintChangeCallback var2) {
      if (!TextUtils.isEmpty(var1) && var2 != null) {
         a(var1, var2);
      }
   }

   public void registPreProcessCallback(String param1, UMImprintPreProcessCallback param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 1
      // 01: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 04: ifne 8e
      // 07: aload 2
      // 08: ifnull 8e
      // 0b: getstatic com/umeng/commonsdk/statistics/idtracking/ImprintHandler.p Ljava/lang/Object;
      // 0e: astore 3
      // 0f: aload 3
      // 10: monitorenter
      // 11: getstatic com/umeng/commonsdk/statistics/idtracking/ImprintHandler.o Ljava/util/Map;
      // 14: aload 1
      // 15: invokeinterface java/util/Map.containsKey (Ljava/lang/Object;)Z 2
      // 1a: ifne 52
      // 1d: getstatic com/umeng/commonsdk/statistics/idtracking/ImprintHandler.o Ljava/util/Map;
      // 20: aload 1
      // 21: aload 2
      // 22: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 27: pop
      // 28: new java/lang/StringBuilder
      // 2b: astore 2
      // 2c: aload 2
      // 2d: invokespecial java/lang/StringBuilder.<init> ()V
      // 30: aload 2
      // 31: ldc_w "--->>> registPreProcessCallback: key : "
      // 34: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 37: pop
      // 38: aload 2
      // 39: aload 1
      // 3a: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 3d: pop
      // 3e: aload 2
      // 3f: ldc_w " regist success."
      // 42: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 45: pop
      // 46: ldc "MobclickRT"
      // 48: aload 2
      // 49: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 4c: invokestatic com/umeng/commonsdk/debug/UMRTLog.i (Ljava/lang/String;Ljava/lang/String;)V
      // 4f: goto 84
      // 52: new java/lang/StringBuilder
      // 55: astore 2
      // 56: aload 2
      // 57: invokespecial java/lang/StringBuilder.<init> ()V
      // 5a: aload 2
      // 5b: ldc_w "--->>> key : "
      // 5e: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 61: pop
      // 62: aload 2
      // 63: aload 1
      // 64: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 67: pop
      // 68: aload 2
      // 69: ldc_w " PreProcesser has registed!"
      // 6c: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 6f: pop
      // 70: ldc "MobclickRT"
      // 72: aload 2
      // 73: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 76: invokestatic com/umeng/commonsdk/debug/UMRTLog.i (Ljava/lang/String;Ljava/lang/String;)V
      // 79: goto 84
      // 7c: astore 1
      // 7d: getstatic com/umeng/commonsdk/statistics/idtracking/ImprintHandler.k Landroid/content/Context;
      // 80: aload 1
      // 81: invokestatic com/umeng/commonsdk/internal/crash/UMCrashManager.reportCrash (Landroid/content/Context;Ljava/lang/Throwable;)V
      // 84: aload 3
      // 85: monitorexit
      // 86: goto 8e
      // 89: astore 1
      // 8a: aload 3
      // 8b: monitorexit
      // 8c: aload 1
      // 8d: athrow
      // 8e: return
   }

   public void unregistImprintCallback(String var1, UMImprintChangeCallback var2) {
      if (!TextUtils.isEmpty(var1) && var2 != null) {
         b(var1, var2);
      }
   }

   public static class a {
      private Map<String, String> a = new HashMap<>();

      a() {
      }

      a(com.umeng.commonsdk.statistics.proto.d var1) {
         this.a(var1);
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      private void b(com.umeng.commonsdk.statistics.proto.d var1) {
         label222: {
            synchronized (this){} // $VF: monitorenter 
            label208:
            if (var1 != null) {
               try {
                  if (!var1.e()) {
                     break label208;
                  }
               } catch (Throwable var25) {
                  boolean var10001 = false;
                  break label222;
               }

               Map var2;
               try {
                  var2 = var1.c();
                  var26 = var2.keySet().iterator();
               } catch (Throwable var24) {
                  boolean var28 = false;
                  break label222;
               }

               while (true) {
                  String var3;
                  com.umeng.commonsdk.statistics.proto.e var4;
                  try {
                     while (true) {
                        if (!var26.hasNext()) {
                           break label222;
                        }

                        var3 = (String)var26.next();
                        if (!TextUtils.isEmpty(var3)) {
                           var4 = (com.umeng.commonsdk.statistics.proto.e)var2.get(var3);
                           break;
                        }
                     }
                  } catch (Throwable var23) {
                     boolean var29 = false;
                     break label222;
                  }

                  if (var4 != null) {
                     try {
                        String var27 = var4.b();
                        if (!TextUtils.isEmpty(var27)) {
                           this.a.put(var3, var27);
                           if (AnalyticsConstants.UM_DEBUG) {
                              StringBuilder var5 = new StringBuilder();
                              var5.append("imKey is ");
                              var5.append(var3);
                              var5.append(", imValue is ");
                              var5.append(var27);
                              Log.i("ImprintHandler", var5.toString());
                           }
                        }
                     } catch (Throwable var22) {
                        boolean var30 = false;
                        break label222;
                     }
                  }
               }
            }

            // $VF: monitorexit
            return;
         }

         // $VF: monitorexit
      }

      // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      public String a(String var1, String var2) {
         synchronized (this){} // $VF: monitorenter 
         boolean var5 = false /* VF: Semaphore variable */;

         label50: {
            boolean var3;
            try {
               var5 = true;
               if (TextUtils.isEmpty(var1)) {
                  var5 = false;
                  break label50;
               }

               if (this.a.size() <= 0) {
                  var5 = false;
                  break label50;
               }

               var1 = this.a.get(var1);
               var3 = TextUtils.isEmpty(var1);
               var5 = false;
            } finally {
               if (var5) {
                  // $VF: monitorexit
               }
            }

            if (!var3) {
               // $VF: monitorexit
               return var1;
            }

            // $VF: monitorexit
            return var2;
         }

         // $VF: monitorexit
         return var2;
      }

      public void a(com.umeng.commonsdk.statistics.proto.d var1) {
         if (var1 != null) {
            this.b(var1);
         }
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      public void a(String var1) {
         synchronized (this){} // $VF: monitorenter 

         label67: {
            Throwable var10000;
            label71: {
               Map var2;
               try {
                  var2 = this.a;
               } catch (Throwable var8) {
                  var10000 = var8;
                  boolean var10001 = false;
                  break label71;
               }

               if (var2 == null) {
                  break label67;
               }

               label62:
               try {
                  if (var2.size() > 0 && !TextUtils.isEmpty(var1) && this.a.containsKey(var1)) {
                     this.a.remove(var1);
                  }
                  break label67;
               } catch (Throwable var7) {
                  var10000 = var7;
                  boolean var10 = false;
                  break label62;
               }
            }

            Throwable var9 = var10000;
            // $VF: monitorexit
            throw var9;
         }

         // $VF: monitorexit
      }
   }
}
