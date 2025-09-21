package com.umeng.commonsdk;

import android.content.Context;
import android.content.SharedPreferences.Editor;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.utils.onMessageSendListener;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class UMConfigureImpl {
   private static String a;
   private static CopyOnWriteArrayList<onMessageSendListener> b = new CopyOnWriteArrayList<>();
   private static int c = 0;
   private static boolean d = false;
   private static final int e = 1000;
   private static ScheduledExecutorService f;
   private static Context g;
   private static int h = 0;
   private static Runnable i = new Runnable() {
      @Override
      public void run() {
         try {
            if (UMConfigureImpl.c == 0 || UMConfigureImpl.h >= 10) {
               if (!UMConfigureImpl.d) {
                  UMConfigureImpl.d = true;
                  UMConfigureImpl.b(UMConfigureImpl.g);
               }

               if (UMConfigureImpl.f != null) {
                  UMConfigureImpl.f.shutdown();
                  UMConfigureImpl.f = null;
               }
            }

            UMConfigureImpl.h++;
         } catch (Exception var2) {
         }
      }
   };

   private static void b(Context param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: ldc com/umeng/commonsdk/UMConfigureImpl
      // 02: astore 0
      // 03: aload 0
      // 04: monitorenter
      // 05: bipush 1
      // 06: invokestatic com/umeng/commonsdk/framework/UMEnvelopeBuild.setTransmissionSendFlag (Z)V
      // 09: getstatic com/umeng/commonsdk/UMConfigureImpl.b Ljava/util/concurrent/CopyOnWriteArrayList;
      // 0c: astore 1
      // 0d: aload 1
      // 0e: ifnull 3e
      // 11: aload 1
      // 12: invokevirtual java/util/concurrent/CopyOnWriteArrayList.size ()I
      // 15: ifle 3e
      // 18: getstatic com/umeng/commonsdk/UMConfigureImpl.b Ljava/util/concurrent/CopyOnWriteArrayList;
      // 1b: invokevirtual java/util/concurrent/CopyOnWriteArrayList.iterator ()Ljava/util/Iterator;
      // 1e: astore 1
      // 1f: aload 1
      // 20: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 25: ifeq 3e
      // 28: aload 1
      // 29: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 2e: checkcast com/umeng/commonsdk/utils/onMessageSendListener
      // 31: invokeinterface com/umeng/commonsdk/utils/onMessageSendListener.onMessageSend ()V 1
      // 36: goto 1f
      // 39: astore 1
      // 3a: aload 0
      // 3b: monitorexit
      // 3c: aload 1
      // 3d: athrow
      // 3e: aload 0
      // 3f: monitorexit
      // 40: return
      // 41: astore 1
      // 42: goto 3e
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void c(Context var0) {
      try {
         var7 = var0.getSharedPreferences(a, 0);
      } catch (Throwable var6) {
         boolean var10001 = false;
         return;
      }

      if (var7 != null && var7 != null) {
         try {
            Editor var8 = var7.edit();
            var8.putBoolean(a, true);
            var8.commit();
         } catch (Throwable var5) {
            boolean var9 = false;
            return;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static boolean d(Context var0) {
      boolean var2 = false;

      try {
         var9 = var0.getSharedPreferences(a, 0);
      } catch (Throwable var8) {
         boolean var10001 = false;
         return var2;
      }

      if (var9 == null) {
         return var2;
      } else if (var9 == null) {
         return var2;
      } else {
         try {
            return var9.getBoolean(a, false);
         } catch (Throwable var7) {
            boolean var10 = false;
            return var2;
         }
      }
   }

   public static void init(Context var0) {
      if (var0 != null) {
         g = var0;

         try {
            if (c >= 1) {
               if (!d(var0)) {
                  UMEnvelopeBuild.setTransmissionSendFlag(false);
                  c(var0);
                  if (f == null) {
                     ScheduledExecutorService var2 = Executors.newScheduledThreadPool(1);
                     f = var2;
                     var2.scheduleAtFixedRate(i, 0L, 100L, TimeUnit.MILLISECONDS);
                  }
               } else {
                  UMEnvelopeBuild.setTransmissionSendFlag(true);
               }
            } else {
               UMEnvelopeBuild.setTransmissionSendFlag(true);
            }
         } catch (Exception var1) {
         }
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void registerInterruptFlag() {
      Class<UMConfigureImpl> var0 = UMConfigureImpl.class;
      synchronized (var0){} // $VF: monitorenter 

      try {
         c++;
      } catch (Exception var4) {
      } finally {
         // $VF: monitorexit
      }
   }

   public static void registerMessageSendListener(onMessageSendListener param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: ldc com/umeng/commonsdk/UMConfigureImpl
      // 02: astore 1
      // 03: aload 1
      // 04: monitorenter
      // 05: getstatic com/umeng/commonsdk/UMConfigureImpl.b Ljava/util/concurrent/CopyOnWriteArrayList;
      // 08: astore 2
      // 09: aload 2
      // 0a: ifnull 13
      // 0d: aload 2
      // 0e: aload 0
      // 0f: invokevirtual java/util/concurrent/CopyOnWriteArrayList.add (Ljava/lang/Object;)Z
      // 12: pop
      // 13: invokestatic com/umeng/commonsdk/framework/UMEnvelopeBuild.getTransmissionSendFlag ()Z
      // 16: ifeq 4e
      // 19: getstatic com/umeng/commonsdk/UMConfigureImpl.b Ljava/util/concurrent/CopyOnWriteArrayList;
      // 1c: astore 0
      // 1d: aload 0
      // 1e: ifnull 4e
      // 21: aload 0
      // 22: invokevirtual java/util/concurrent/CopyOnWriteArrayList.size ()I
      // 25: ifle 4e
      // 28: getstatic com/umeng/commonsdk/UMConfigureImpl.b Ljava/util/concurrent/CopyOnWriteArrayList;
      // 2b: invokevirtual java/util/concurrent/CopyOnWriteArrayList.iterator ()Ljava/util/Iterator;
      // 2e: astore 0
      // 2f: aload 0
      // 30: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 35: ifeq 4e
      // 38: aload 0
      // 39: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 3e: checkcast com/umeng/commonsdk/utils/onMessageSendListener
      // 41: invokeinterface com/umeng/commonsdk/utils/onMessageSendListener.onMessageSend ()V 1
      // 46: goto 2f
      // 49: astore 0
      // 4a: aload 1
      // 4b: monitorexit
      // 4c: aload 0
      // 4d: athrow
      // 4e: aload 1
      // 4f: monitorexit
      // 50: return
      // 51: astore 0
      // 52: goto 4e
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void removeInterruptFlag() {
      Class<UMConfigureImpl> var0 = UMConfigureImpl.class;
      synchronized (var0){} // $VF: monitorenter 

      try {
         c--;
      } catch (Exception var4) {
      } finally {
         // $VF: monitorexit
      }
   }

   public static void removeMessageSendListener(onMessageSendListener param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: ldc com/umeng/commonsdk/UMConfigureImpl
      // 02: astore 1
      // 03: aload 1
      // 04: monitorenter
      // 05: getstatic com/umeng/commonsdk/UMConfigureImpl.b Ljava/util/concurrent/CopyOnWriteArrayList;
      // 08: astore 2
      // 09: aload 2
      // 0a: ifnull 1b
      // 0d: aload 2
      // 0e: aload 0
      // 0f: invokevirtual java/util/concurrent/CopyOnWriteArrayList.remove (Ljava/lang/Object;)Z
      // 12: pop
      // 13: goto 1b
      // 16: astore 0
      // 17: aload 1
      // 18: monitorexit
      // 19: aload 0
      // 1a: athrow
      // 1b: aload 1
      // 1c: monitorexit
      // 1d: return
      // 1e: astore 0
      // 1f: goto 1b
   }
}
