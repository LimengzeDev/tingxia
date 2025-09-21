package com.umeng.commonsdk.internal.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.umeng.commonsdk.internal.crash.UMCrashManager;

public class b {
   private static final String a = "BatteryUtils";
   private static boolean b;
   private static Context c;
   private BroadcastReceiver d = new BroadcastReceiver(this) {
      final b a;

      {
         this.a = var1;
      }

      public void onReceive(Context param1, Intent param2) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         // java.lang.RuntimeException: parsing failure!
         //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
         //
         // Bytecode:
         // 000: aload 2
         // 001: invokevirtual android/content/Intent.getAction ()Ljava/lang/String;
         // 004: ldc "android.intent.action.BATTERY_CHANGED"
         // 006: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // 009: ifeq 103
         // 00c: new org/json/JSONObject
         // 00f: astore 7
         // 011: aload 7
         // 013: invokespecial org/json/JSONObject.<init> ()V
         // 016: aload 2
         // 017: ldc "level"
         // 019: bipush 0
         // 01a: invokevirtual android/content/Intent.getIntExtra (Ljava/lang/String;I)I
         // 01d: istore 3
         // 01e: aload 7
         // 020: ldc "le"
         // 022: iload 3
         // 023: invokevirtual org/json/JSONObject.put (Ljava/lang/String;I)Lorg/json/JSONObject;
         // 026: pop
         // 027: aload 2
         // 028: ldc "voltage"
         // 02a: bipush 0
         // 02b: invokevirtual android/content/Intent.getIntExtra (Ljava/lang/String;I)I
         // 02e: istore 3
         // 02f: aload 7
         // 031: ldc "vol"
         // 033: iload 3
         // 034: invokevirtual org/json/JSONObject.put (Ljava/lang/String;I)Lorg/json/JSONObject;
         // 037: pop
         // 038: aload 2
         // 039: ldc "temperature"
         // 03b: bipush 0
         // 03c: invokevirtual android/content/Intent.getIntExtra (Ljava/lang/String;I)I
         // 03f: istore 3
         // 040: aload 7
         // 042: ldc "temp"
         // 044: iload 3
         // 045: invokevirtual org/json/JSONObject.put (Ljava/lang/String;I)Lorg/json/JSONObject;
         // 048: pop
         // 049: aload 7
         // 04b: ldc "ts"
         // 04d: invokestatic java/lang/System.currentTimeMillis ()J
         // 050: invokevirtual org/json/JSONObject.put (Ljava/lang/String;J)Lorg/json/JSONObject;
         // 053: pop
         // 054: aload 2
         // 055: ldc "status"
         // 057: bipush 0
         // 058: invokevirtual android/content/Intent.getIntExtra (Ljava/lang/String;I)I
         // 05b: istore 6
         // 05d: bipush -1
         // 05e: istore 5
         // 060: bipush 2
         // 061: istore 4
         // 063: iload 5
         // 065: istore 3
         // 066: iload 6
         // 068: bipush 1
         // 069: if_icmpeq 090
         // 06c: iload 6
         // 06e: bipush 2
         // 06f: if_icmpeq 08e
         // 072: iload 6
         // 074: bipush 4
         // 075: if_icmpeq 089
         // 078: iload 6
         // 07a: bipush 5
         // 07b: if_icmpeq 084
         // 07e: iload 5
         // 080: istore 3
         // 081: goto 090
         // 084: bipush 2
         // 085: istore 3
         // 086: goto 090
         // 089: bipush 0
         // 08a: istore 3
         // 08b: goto 090
         // 08e: bipush 1
         // 08f: istore 3
         // 090: aload 7
         // 092: ldc "st"
         // 094: iload 3
         // 095: invokevirtual org/json/JSONObject.put (Ljava/lang/String;I)Lorg/json/JSONObject;
         // 098: pop
         // 099: aload 2
         // 09a: ldc "plugged"
         // 09c: bipush 0
         // 09d: invokevirtual android/content/Intent.getIntExtra (Ljava/lang/String;I)I
         // 0a0: istore 5
         // 0a2: iload 5
         // 0a4: bipush 1
         // 0a5: if_icmpeq 0b6
         // 0a8: iload 4
         // 0aa: istore 3
         // 0ab: iload 5
         // 0ad: bipush 2
         // 0ae: if_icmpeq 0b8
         // 0b1: bipush 0
         // 0b2: istore 3
         // 0b3: goto 0b8
         // 0b6: bipush 1
         // 0b7: istore 3
         // 0b8: aload 7
         // 0ba: ldc "ct"
         // 0bc: iload 3
         // 0bd: invokevirtual org/json/JSONObject.put (Ljava/lang/String;I)Lorg/json/JSONObject;
         // 0c0: pop
         // 0c1: aload 7
         // 0c3: ldc "ts"
         // 0c5: invokestatic java/lang/System.currentTimeMillis ()J
         // 0c8: invokevirtual org/json/JSONObject.put (Ljava/lang/String;J)Lorg/json/JSONObject;
         // 0cb: pop
         // 0cc: ldc "BatteryUtils"
         // 0ce: bipush 1
         // 0cf: anewarray 80
         // 0d2: dup
         // 0d3: bipush 0
         // 0d4: aload 7
         // 0d6: invokevirtual org/json/JSONObject.toString ()Ljava/lang/String;
         // 0d9: aastore
         // 0da: invokestatic com/umeng/commonsdk/statistics/common/ULog.i (Ljava/lang/String;[Ljava/lang/Object;)V
         // 0dd: aload 1
         // 0de: ldc 32771
         // 0e0: invokestatic com/umeng/commonsdk/internal/utils/b.d ()Landroid/content/Context;
         // 0e3: invokestatic com/umeng/commonsdk/internal/b.a (Landroid/content/Context;)Lcom/umeng/commonsdk/internal/b;
         // 0e6: invokevirtual com/umeng/commonsdk/internal/b.a ()Lcom/umeng/commonsdk/internal/c;
         // 0e9: aload 7
         // 0eb: invokevirtual org/json/JSONObject.toString ()Ljava/lang/String;
         // 0ee: invokestatic com/umeng/commonsdk/framework/UMWorkDispatch.sendEvent (Landroid/content/Context;ILcom/umeng/commonsdk/framework/UMLogDataProtocol;Ljava/lang/Object;)V
         // 0f1: aload 0
         // 0f2: getfield com/umeng/commonsdk/internal/utils/b$1.a Lcom/umeng/commonsdk/internal/utils/b;
         // 0f5: invokevirtual com/umeng/commonsdk/internal/utils/b.c ()V
         // 0f8: goto 103
         // 0fb: astore 1
         // 0fc: invokestatic com/umeng/commonsdk/internal/utils/b.d ()Landroid/content/Context;
         // 0ff: aload 1
         // 100: invokestatic com/umeng/commonsdk/internal/crash/UMCrashManager.reportCrash (Landroid/content/Context;Ljava/lang/Throwable;)V
         // 103: return
         // 104: astore 8
         // 106: goto 027
         // 109: astore 8
         // 10b: goto 038
         // 10e: astore 8
         // 110: goto 054
         // 113: astore 8
         // 115: goto 099
         // 118: astore 2
         // 119: goto 0cc
      }
   };

   private b() {
   }

   public static b a(Context var0) {
      if (c == null && var0 != null) {
         c = var0.getApplicationContext();
      }

      return b.a.a;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean a() {
      synchronized (this){} // $VF: monitorenter 

      boolean var1;
      try {
         var1 = b;
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void b() {
      synchronized (this){} // $VF: monitorenter 

      try {
         IntentFilter var8 = new IntentFilter();
         var8.addAction("android.intent.action.BATTERY_CHANGED");
         c.registerReceiver(this.d, var8);
         b = true;
      } catch (Throwable var7) {
         Throwable var1 = var7;

         try {
            UMCrashManager.reportCrash(c, var1);
            return;
         } finally {
            // $VF: monitorexit
         }
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void c() {
      synchronized (this){} // $VF: monitorenter 

      try {
         c.unregisterReceiver(this.d);
         b = false;
      } catch (Throwable var7) {
         Throwable var1 = var7;

         try {
            UMCrashManager.reportCrash(c, var1);
            return;
         } finally {
            // $VF: monitorexit
         }
      }
   }

   private static class a {
      private static final b a = new b();
   }
}
