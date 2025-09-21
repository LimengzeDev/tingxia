package com.uc.crashsdk;

import android.os.Bundle;
import android.webkit.ValueCallback;
import com.uc.crashsdk.export.ICrashClient;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public final class d {
   private static ICrashClient a;
   private static int b;
   private static volatile List<ValueCallback<Bundle>> c;
   private static volatile List<ValueCallback<Bundle>> d;
   private static volatile List<ValueCallback<Bundle>> e;
   private static volatile List<ValueCallback<Bundle>> f;
   private static final Object g = new Object();

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static File a(File var0) {
      ICrashClient var1 = a;
      if (var1 != null) {
         try {
            return var1.onBeforeUploadLog(var0);
         } catch (Throwable var3) {
            com.uc.crashsdk.a.g.a(var3);
            return var0;
         }
      } else {
         return var0;
      }
   }

   public static String a(String var0, boolean var1) {
      ICrashClient var2 = a;
      return var2 != null ? var2.onGetCallbackInfo(var0, var1) : "";
   }

   public static void a(ICrashClient var0) {
      a = var0;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void a(String var0, int var1, int var2) {
      ICrashClient var3 = a;
      if (var3 != null) {
         var3.onAddCrashStats(var0, var1, var2);
      }

      if (f != null) {
         List var50 = f;
         synchronized (var50){} // $VF: monitorenter 

         Throwable var10000;
         label281: {
            Iterator var4;
            try {
               var4 = f.iterator();
            } catch (Throwable var46) {
               var10000 = var46;
               boolean var10001 = false;
               break label281;
            }

            while (true) {
               ValueCallback var5;
               try {
                  if (!var4.hasNext()) {
                     break;
                  }

                  var5 = (ValueCallback)var4.next();
               } catch (Throwable var48) {
                  var10000 = var48;
                  boolean var52 = false;
                  break label281;
               }

               try {
                  Bundle var6 = new Bundle();
                  var6.putString("processName", var0);
                  var6.putInt("key", var1);
                  var6.putInt("count", var2);
                  var5.onReceiveValue(var6);
               } catch (Throwable var47) {
                  Throwable var51 = var47;

                  try {
                     com.uc.crashsdk.a.g.a(var51);
                     continue;
                  } catch (Throwable var45) {
                     var10000 = var45;
                     boolean var53 = false;
                     break label281;
                  }
               }
            }

            label258:
            try {
               // $VF: monitorexit
               return;
            } catch (Throwable var44) {
               var10000 = var44;
               boolean var54 = false;
               break label258;
            }
         }

         while (true) {
            Throwable var49 = var10000;

            try {
               // $VF: monitorexit
               throw var49;
            } catch (Throwable var43) {
               var10000 = var43;
               boolean var55 = false;
               continue;
            }
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void a(String var0, String var1, String var2) {
      if (com.uc.crashsdk.a.g.a(var0)) {
         com.uc.crashsdk.a.a.a("crashsdk", "onLogGenerated file name is null!", null);
      } else {
         boolean var3;
         var3 = com.uc.crashsdk.e.h().equals(var1);
         label682:
         if (a != null) {
            File var4 = new File(var0);
            Throwable var10000;
            if (var3) {
               label677:
               try {
                  a.onLogGenerated(var4, var2);
                  break label682;
               } catch (Throwable var116) {
                  var10000 = var116;
                  boolean var10001 = false;
                  break label677;
               }
            } else {
               label679:
               try {
                  a.onClientProcessLogGenerated(var1, var4, var2);
                  break label682;
               } catch (Throwable var117) {
                  var10000 = var117;
                  boolean var124 = false;
                  break label679;
               }
            }

            Throwable var119 = var10000;
            com.uc.crashsdk.a.g.a(var119);
         }

         List var120 = c;
         if (!var3) {
            var120 = d;
         }

         if (var120 != null) {
            synchronized (var120){} // $VF: monitorenter 

            Throwable var122;
            label687: {
               Iterator var5;
               try {
                  var5 = var120.iterator();
               } catch (Throwable var111) {
                  var122 = var111;
                  boolean var125 = false;
                  break label687;
               }

               while (true) {
                  ValueCallback var6;
                  try {
                     if (!var5.hasNext()) {
                        break;
                     }

                     var6 = (ValueCallback)var5.next();
                  } catch (Throwable var115) {
                     var122 = var115;
                     boolean var126 = false;
                     break label687;
                  }

                  label689: {
                     Bundle var7;
                     try {
                        var7 = new Bundle();
                        var7.putString("filePathName", var0);
                     } catch (Throwable var114) {
                        var122 = var114;
                        boolean var127 = false;
                        break label689;
                     }

                     if (!var3) {
                        try {
                           var7.putString("processName", var1);
                        } catch (Throwable var113) {
                           var122 = var113;
                           boolean var128 = false;
                           break label689;
                        }
                     }

                     label653:
                     try {
                        var7.putString("logType", var2);
                        var6.onReceiveValue(var7);
                        continue;
                     } catch (Throwable var112) {
                        var122 = var112;
                        boolean var129 = false;
                        break label653;
                     }
                  }

                  Throwable var121 = var122;

                  try {
                     com.uc.crashsdk.a.g.a(var121);
                  } catch (Throwable var110) {
                     var122 = var110;
                     boolean var130 = false;
                     break label687;
                  }
               }

               label644:
               try {
                  // $VF: monitorexit
                  return;
               } catch (Throwable var109) {
                  var122 = var109;
                  boolean var131 = false;
                  break label644;
               }
            }

            while (true) {
               Throwable var118 = var122;

               try {
                  // $VF: monitorexit
                  throw var118;
               } catch (Throwable var108) {
                  var122 = var108;
                  boolean var132 = false;
                  continue;
               }
            }
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void a(boolean var0) {
      ICrashClient var1 = a;
      if (var1 != null) {
         label331:
         try {
            var1.onCrashRestarting(var0);
         } catch (Throwable var60) {
            com.uc.crashsdk.a.g.a(var60);
            break label331;
         }
      }

      if (e != null) {
         List var61 = e;
         synchronized (var61){} // $VF: monitorenter 

         Throwable var10000;
         label336: {
            Iterator var2;
            try {
               var2 = e.iterator();
            } catch (Throwable var57) {
               var10000 = var57;
               boolean var10001 = false;
               break label336;
            }

            while (true) {
               ValueCallback var4;
               try {
                  if (!var2.hasNext()) {
                     break;
                  }

                  var4 = (ValueCallback)var2.next();
               } catch (Throwable var59) {
                  var10000 = var59;
                  boolean var64 = false;
                  break label336;
               }

               try {
                  Bundle var63 = new Bundle();
                  var63.putBoolean("isJava", var0);
                  var4.onReceiveValue(var63);
               } catch (Throwable var58) {
                  Throwable var3 = var58;

                  try {
                     com.uc.crashsdk.a.g.a(var3);
                     continue;
                  } catch (Throwable var56) {
                     var10000 = var56;
                     boolean var65 = false;
                     break label336;
                  }
               }
            }

            label310:
            try {
               // $VF: monitorexit
               return;
            } catch (Throwable var55) {
               var10000 = var55;
               boolean var66 = false;
               break label310;
            }
         }

         while (true) {
            Throwable var62 = var10000;

            try {
               // $VF: monitorexit
               throw var62;
            } catch (Throwable var54) {
               var10000 = var54;
               boolean var67 = false;
               continue;
            }
         }
      }
   }

   public static boolean a(ValueCallback<Bundle> param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.util.collections.fixed.FastFixedSet.contains(Object)" because "predset" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.FastExtendedPostdominanceHelper.lambda$removeErroneousNodes$1(FastExtendedPostdominanceHelper.java:231)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.FastExtendedPostdominanceHelper.iterateReachability(FastExtendedPostdominanceHelper.java:373)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.FastExtendedPostdominanceHelper.removeErroneousNodes(FastExtendedPostdominanceHelper.java:207)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.FastExtendedPostdominanceHelper.getExtendedPostdominators(FastExtendedPostdominanceHelper.java:63)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.findGeneralStatement(DomHelper.java:516)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.processStatement(DomHelper.java:451)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.processStatement(DomHelper.java:358)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:208)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic com/uc/crashsdk/d.c Ljava/util/List;
      // 03: ifnonnull 28
      // 06: getstatic com/uc/crashsdk/d.g Ljava/lang/Object;
      // 09: astore 1
      // 0a: aload 1
      // 0b: monitorenter
      // 0c: getstatic com/uc/crashsdk/d.c Ljava/util/List;
      // 0f: ifnonnull 1e
      // 12: new java/util/ArrayList
      // 15: astore 2
      // 16: aload 2
      // 17: invokespecial java/util/ArrayList.<init> ()V
      // 1a: aload 2
      // 1b: putstatic com/uc/crashsdk/d.c Ljava/util/List;
      // 1e: aload 1
      // 1f: monitorexit
      // 20: goto 28
      // 23: astore 0
      // 24: aload 1
      // 25: monitorexit
      // 26: aload 0
      // 27: athrow
      // 28: getstatic com/uc/crashsdk/d.c Ljava/util/List;
      // 2b: astore 1
      // 2c: aload 1
      // 2d: monitorenter
      // 2e: getstatic com/uc/crashsdk/d.c Ljava/util/List;
      // 31: invokeinterface java/util/List.size ()I 1
      // 36: getstatic com/uc/crashsdk/d.b I
      // 39: if_icmplt 40
      // 3c: aload 1
      // 3d: monitorexit
      // 3e: bipush 0
      // 3f: ireturn
      // 40: getstatic com/uc/crashsdk/d.c Ljava/util/List;
      // 43: aload 0
      // 44: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 49: pop
      // 4a: aload 1
      // 4b: monitorexit
      // 4c: bipush 1
      // 4d: ireturn
      // 4e: astore 0
      // 4f: aload 1
      // 50: monitorexit
      // 51: aload 0
      // 52: athrow
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static boolean b(ValueCallback<Bundle> var0) {
      label310:
      if (d == null) {
         Object var1 = g;
         synchronized (var1){} // $VF: monitorenter 

         Throwable var10000;
         label319: {
            try {
               if (d == null) {
                  ArrayList var2 = new ArrayList();
                  d = var2;
               }
            } catch (Throwable var44) {
               var10000 = var44;
               boolean var10001 = false;
               break label319;
            }

            label316:
            try {
               // $VF: monitorexit
               break label310;
            } catch (Throwable var43) {
               var10000 = var43;
               boolean var49 = false;
               break label316;
            }
         }

         while (true) {
            Throwable var45 = var10000;

            try {
               // $VF: monitorexit
               throw var45;
            } catch (Throwable var39) {
               var10000 = var39;
               boolean var50 = false;
               continue;
            }
         }
      }

      List var47 = d;
      synchronized (var47){} // $VF: monitorenter 

      Throwable var48;
      label306: {
         try {
            if (d.size() >= b) {
               // $VF: monitorexit
               return false;
            }

            d.add(var0);
            // $VF: monitorexit
         } catch (Throwable var42) {
            var48 = var42;
            boolean var51 = false;
            break label306;
         }

         label299:
         try {
            return true;
         } catch (Throwable var41) {
            var48 = var41;
            boolean var52 = false;
            break label299;
         }
      }

      while (true) {
         Throwable var46 = var48;

         try {
            // $VF: monitorexit
            throw var46;
         } catch (Throwable var40) {
            var48 = var40;
            boolean var53 = false;
            continue;
         }
      }
   }

   public static boolean c(ValueCallback<Bundle> param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.util.collections.fixed.FastFixedSet.contains(Object)" because "predset" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.FastExtendedPostdominanceHelper.lambda$removeErroneousNodes$1(FastExtendedPostdominanceHelper.java:231)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.FastExtendedPostdominanceHelper.iterateReachability(FastExtendedPostdominanceHelper.java:373)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.FastExtendedPostdominanceHelper.removeErroneousNodes(FastExtendedPostdominanceHelper.java:207)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.FastExtendedPostdominanceHelper.getExtendedPostdominators(FastExtendedPostdominanceHelper.java:63)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.findGeneralStatement(DomHelper.java:516)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.processStatement(DomHelper.java:451)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.processStatement(DomHelper.java:358)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:208)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic com/uc/crashsdk/d.e Ljava/util/List;
      // 03: ifnonnull 28
      // 06: getstatic com/uc/crashsdk/d.g Ljava/lang/Object;
      // 09: astore 1
      // 0a: aload 1
      // 0b: monitorenter
      // 0c: getstatic com/uc/crashsdk/d.e Ljava/util/List;
      // 0f: ifnonnull 1e
      // 12: new java/util/ArrayList
      // 15: astore 2
      // 16: aload 2
      // 17: invokespecial java/util/ArrayList.<init> ()V
      // 1a: aload 2
      // 1b: putstatic com/uc/crashsdk/d.e Ljava/util/List;
      // 1e: aload 1
      // 1f: monitorexit
      // 20: goto 28
      // 23: astore 0
      // 24: aload 1
      // 25: monitorexit
      // 26: aload 0
      // 27: athrow
      // 28: getstatic com/uc/crashsdk/d.e Ljava/util/List;
      // 2b: astore 1
      // 2c: aload 1
      // 2d: monitorenter
      // 2e: getstatic com/uc/crashsdk/d.e Ljava/util/List;
      // 31: invokeinterface java/util/List.size ()I 1
      // 36: getstatic com/uc/crashsdk/d.b I
      // 39: if_icmplt 40
      // 3c: aload 1
      // 3d: monitorexit
      // 3e: bipush 0
      // 3f: ireturn
      // 40: getstatic com/uc/crashsdk/d.e Ljava/util/List;
      // 43: aload 0
      // 44: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 49: pop
      // 4a: aload 1
      // 4b: monitorexit
      // 4c: bipush 1
      // 4d: ireturn
      // 4e: astore 0
      // 4f: aload 1
      // 50: monitorexit
      // 51: aload 0
      // 52: athrow
   }

   public static boolean d(ValueCallback<Bundle> param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.util.collections.fixed.FastFixedSet.contains(Object)" because "predset" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.FastExtendedPostdominanceHelper.lambda$removeErroneousNodes$1(FastExtendedPostdominanceHelper.java:231)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.FastExtendedPostdominanceHelper.iterateReachability(FastExtendedPostdominanceHelper.java:373)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.FastExtendedPostdominanceHelper.removeErroneousNodes(FastExtendedPostdominanceHelper.java:207)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.FastExtendedPostdominanceHelper.getExtendedPostdominators(FastExtendedPostdominanceHelper.java:63)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.findGeneralStatement(DomHelper.java:516)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.processStatement(DomHelper.java:451)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.processStatement(DomHelper.java:358)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:208)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic com/uc/crashsdk/d.f Ljava/util/List;
      // 03: ifnonnull 28
      // 06: getstatic com/uc/crashsdk/d.g Ljava/lang/Object;
      // 09: astore 1
      // 0a: aload 1
      // 0b: monitorenter
      // 0c: getstatic com/uc/crashsdk/d.f Ljava/util/List;
      // 0f: ifnonnull 1e
      // 12: new java/util/ArrayList
      // 15: astore 2
      // 16: aload 2
      // 17: invokespecial java/util/ArrayList.<init> ()V
      // 1a: aload 2
      // 1b: putstatic com/uc/crashsdk/d.f Ljava/util/List;
      // 1e: aload 1
      // 1f: monitorexit
      // 20: goto 28
      // 23: astore 0
      // 24: aload 1
      // 25: monitorexit
      // 26: aload 0
      // 27: athrow
      // 28: getstatic com/uc/crashsdk/d.f Ljava/util/List;
      // 2b: astore 1
      // 2c: aload 1
      // 2d: monitorenter
      // 2e: getstatic com/uc/crashsdk/d.f Ljava/util/List;
      // 31: invokeinterface java/util/List.size ()I 1
      // 36: getstatic com/uc/crashsdk/d.b I
      // 39: if_icmplt 40
      // 3c: aload 1
      // 3d: monitorexit
      // 3e: bipush 0
      // 3f: ireturn
      // 40: getstatic com/uc/crashsdk/d.f Ljava/util/List;
      // 43: aload 0
      // 44: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 49: pop
      // 4a: aload 1
      // 4b: monitorexit
      // 4c: bipush 1
      // 4d: ireturn
      // 4e: astore 0
      // 4f: aload 1
      // 50: monitorexit
      // 51: aload 0
      // 52: athrow
   }
}
