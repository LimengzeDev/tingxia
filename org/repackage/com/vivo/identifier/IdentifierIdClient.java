package org.repackage.com.vivo.identifier;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;

public class IdentifierIdClient {
   private static String A;
   private static volatile IdentifierIdClient B;
   private static volatile DataBaseOperation C;
   private static final String a = "VMS_IDLG_SDK_Client";
   private static final String b = "content://com.vivo.vms.IdProvider/IdentifierId";
   private static final String c = "persist.sys.identifierid.supported";
   private static final String d = "appid";
   private static final String e = "type";
   private static final String f = "OAID";
   private static final String g = "VAID";
   private static final String h = "AAID";
   private static final int i = 0;
   private static final int j = 1;
   private static final int k = 2;
   private static final int l = 4;
   private static final int m = 11;
   private static final int n = 2000;
   private static Context o;
   private static boolean p;
   private static IdentifierIdObserver q;
   private static IdentifierIdObserver r;
   private static IdentifierIdObserver s;
   private static Object t = new Object();
   private static HandlerThread u;
   private static Handler v;
   private static String w;
   private static String x;
   private static String y;
   private static String z;

   private IdentifierIdClient() {
   }

   public static String a(String var0, String var1) {
      try {
         Class var2 = Class.forName("android.os.SystemProperties");
         return (String)var2.getMethod("get", String.class, String.class).invoke(var2, var0, "unknown");
      } catch (Exception var5) {
         var5.printStackTrace();
      } finally {
         return var1;
      }

      return var1;
   }

   public static IdentifierIdClient a(Context param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: ldc org/repackage/com/vivo/identifier/IdentifierIdClient
      // 02: astore 1
      // 03: getstatic org/repackage/com/vivo/identifier/IdentifierIdClient.B Lorg/repackage/com/vivo/identifier/IdentifierIdClient;
      // 06: ifnonnull 28
      // 09: aload 1
      // 0a: monitorenter
      // 0b: aload 0
      // 0c: invokevirtual android/content/Context.getApplicationContext ()Landroid/content/Context;
      // 0f: putstatic org/repackage/com/vivo/identifier/IdentifierIdClient.o Landroid/content/Context;
      // 12: new org/repackage/com/vivo/identifier/IdentifierIdClient
      // 15: astore 2
      // 16: aload 2
      // 17: invokespecial org/repackage/com/vivo/identifier/IdentifierIdClient.<init> ()V
      // 1a: aload 2
      // 1b: putstatic org/repackage/com/vivo/identifier/IdentifierIdClient.B Lorg/repackage/com/vivo/identifier/IdentifierIdClient;
      // 1e: aload 1
      // 1f: monitorexit
      // 20: goto 28
      // 23: astore 0
      // 24: aload 1
      // 25: monitorexit
      // 26: aload 0
      // 27: athrow
      // 28: getstatic org/repackage/com/vivo/identifier/IdentifierIdClient.C Lorg/repackage/com/vivo/identifier/DataBaseOperation;
      // 2b: ifnonnull 56
      // 2e: aload 1
      // 2f: monitorenter
      // 30: aload 0
      // 31: invokevirtual android/content/Context.getApplicationContext ()Landroid/content/Context;
      // 34: putstatic org/repackage/com/vivo/identifier/IdentifierIdClient.o Landroid/content/Context;
      // 37: invokestatic org/repackage/com/vivo/identifier/IdentifierIdClient.g ()V
      // 3a: new org/repackage/com/vivo/identifier/DataBaseOperation
      // 3d: astore 0
      // 3e: aload 0
      // 3f: getstatic org/repackage/com/vivo/identifier/IdentifierIdClient.o Landroid/content/Context;
      // 42: invokespecial org/repackage/com/vivo/identifier/DataBaseOperation.<init> (Landroid/content/Context;)V
      // 45: aload 0
      // 46: putstatic org/repackage/com/vivo/identifier/IdentifierIdClient.C Lorg/repackage/com/vivo/identifier/DataBaseOperation;
      // 49: invokestatic org/repackage/com/vivo/identifier/IdentifierIdClient.d ()V
      // 4c: aload 1
      // 4d: monitorexit
      // 4e: goto 56
      // 51: astore 0
      // 52: aload 1
      // 53: monitorexit
      // 54: aload 0
      // 55: athrow
      // 56: getstatic org/repackage/com/vivo/identifier/IdentifierIdClient.B Lorg/repackage/com/vivo/identifier/IdentifierIdClient;
      // 59: areturn
   }

   private static void a(Context var0, int var1, String var2) {
      if (var1 != 0) {
         if (var1 != 1) {
            if (var1 == 2) {
               s = new IdentifierIdObserver(B, 2, var2);
               ContentResolver var4 = var0.getContentResolver();
               StringBuilder var3 = new StringBuilder();
               var3.append("content://com.vivo.vms.IdProvider/IdentifierId/AAID_");
               var3.append(var2);
               var4.registerContentObserver(Uri.parse(var3.toString()), false, s);
            }
         } else {
            r = new IdentifierIdObserver(B, 1, var2);
            ContentResolver var5 = var0.getContentResolver();
            StringBuilder var6 = new StringBuilder();
            var6.append("content://com.vivo.vms.IdProvider/IdentifierId/VAID_");
            var6.append(var2);
            var5.registerContentObserver(Uri.parse(var6.toString()), false, r);
         }
      } else {
         q = new IdentifierIdObserver(B, 0, null);
         var0.getContentResolver().registerContentObserver(Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/OAID"), true, q);
      }
   }

   private void b(int var1, String var2) {
      Message var4 = v.obtainMessage();
      var4.what = 11;
      Bundle var3 = new Bundle();
      var3.putInt("type", var1);
      if (var1 == 1 || var1 == 2) {
         var3.putString("appid", var2);
      }

      var4.setData(var3);
      v.sendMessage(var4);
   }

   public static void d() {
      p = "1".equals(a("persist.sys.identifierid.supported", "0"));
   }

   private static void g() {
      HandlerThread var0 = new HandlerThread("SqlWorkThread");
      u = var0;
      var0.start();
      v = new Handler(u.getLooper()) {
         public void handleMessage(Message param1) {
            // $VF: Couldn't be decompiled
            // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
            //
            // Bytecode:
            // 00: aload 1
            // 01: getfield android/os/Message.what I
            // 04: bipush 11
            // 06: if_icmpne 3f
            // 09: aload 1
            // 0a: invokevirtual android/os/Message.getData ()Landroid/os/Bundle;
            // 0d: ldc "type"
            // 0f: invokevirtual android/os/Bundle.getInt (Ljava/lang/String;)I
            // 12: istore 2
            // 13: aload 1
            // 14: invokevirtual android/os/Message.getData ()Landroid/os/Bundle;
            // 17: ldc "appid"
            // 19: invokevirtual android/os/Bundle.getString (Ljava/lang/String;)Ljava/lang/String;
            // 1c: astore 1
            // 1d: invokestatic org/repackage/com/vivo/identifier/IdentifierIdClient.e ()Lorg/repackage/com/vivo/identifier/DataBaseOperation;
            // 20: iload 2
            // 21: aload 1
            // 22: invokevirtual org/repackage/com/vivo/identifier/DataBaseOperation.a (ILjava/lang/String;)Ljava/lang/String;
            // 25: invokestatic org/repackage/com/vivo/identifier/IdentifierIdClient.c (Ljava/lang/String;)Ljava/lang/String;
            // 28: pop
            // 29: invokestatic org/repackage/com/vivo/identifier/IdentifierIdClient.f ()Ljava/lang/Object;
            // 2c: astore 1
            // 2d: aload 1
            // 2e: monitorenter
            // 2f: invokestatic org/repackage/com/vivo/identifier/IdentifierIdClient.f ()Ljava/lang/Object;
            // 32: invokevirtual java/lang/Object.notify ()V
            // 35: aload 1
            // 36: monitorexit
            // 37: goto 47
            // 3a: astore 3
            // 3b: aload 1
            // 3c: monitorexit
            // 3d: aload 3
            // 3e: athrow
            // 3f: ldc "VMS_IDLG_SDK_Client"
            // 41: ldc "message type valid"
            // 43: invokestatic android/util/Log.e (Ljava/lang/String;Ljava/lang/String;)I
            // 46: pop
            // 47: return
         }
      };
   }

   public String a(String var1) {
      if (!this.a()) {
         return null;
      } else {
         String var2 = y;
         if (var2 != null) {
            return var2;
         } else {
            this.a(1, var1);
            if (r == null && y != null) {
               a(o, 1, var1);
            }

            return y;
         }
      }
   }

   public void a(int param1, String param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/repackage/com/vivo/identifier/IdentifierIdClient.t Ljava/lang/Object;
      // 03: astore 5
      // 05: aload 5
      // 07: monitorenter
      // 08: aload 0
      // 09: iload 1
      // 0a: aload 2
      // 0b: invokespecial org/repackage/com/vivo/identifier/IdentifierIdClient.b (ILjava/lang/String;)V
      // 0e: invokestatic android/os/SystemClock.uptimeMillis ()J
      // 11: lstore 3
      // 12: getstatic org/repackage/com/vivo/identifier/IdentifierIdClient.t Ljava/lang/Object;
      // 15: ldc2_w 2000
      // 18: invokevirtual java/lang/Object.wait (J)V
      // 1b: goto 23
      // 1e: astore 2
      // 1f: aload 2
      // 20: invokevirtual java/lang/InterruptedException.printStackTrace ()V
      // 23: invokestatic android/os/SystemClock.uptimeMillis ()J
      // 26: lload 3
      // 27: lsub
      // 28: ldc2_w 2000
      // 2b: lcmp
      // 2c: ifge 9a
      // 2f: iload 1
      // 30: ifeq 8d
      // 33: iload 1
      // 34: bipush 1
      // 35: if_icmpeq 6e
      // 38: iload 1
      // 39: bipush 2
      // 3a: if_icmpeq 45
      // 3d: iload 1
      // 3e: bipush 4
      // 3f: if_icmpeq 61
      // 42: goto a3
      // 45: getstatic org/repackage/com/vivo/identifier/IdentifierIdClient.w Ljava/lang/String;
      // 48: astore 2
      // 49: aload 2
      // 4a: ifnull 58
      // 4d: aload 2
      // 4e: putstatic org/repackage/com/vivo/identifier/IdentifierIdClient.z Ljava/lang/String;
      // 51: aconst_null
      // 52: putstatic org/repackage/com/vivo/identifier/IdentifierIdClient.w Ljava/lang/String;
      // 55: goto 61
      // 58: ldc "VMS_IDLG_SDK_Client"
      // 5a: ldc_w "get aaid failed"
      // 5d: invokestatic android/util/Log.e (Ljava/lang/String;Ljava/lang/String;)I
      // 60: pop
      // 61: getstatic org/repackage/com/vivo/identifier/IdentifierIdClient.w Ljava/lang/String;
      // 64: putstatic org/repackage/com/vivo/identifier/IdentifierIdClient.A Ljava/lang/String;
      // 67: aconst_null
      // 68: putstatic org/repackage/com/vivo/identifier/IdentifierIdClient.w Ljava/lang/String;
      // 6b: goto a3
      // 6e: getstatic org/repackage/com/vivo/identifier/IdentifierIdClient.w Ljava/lang/String;
      // 71: astore 2
      // 72: aload 2
      // 73: ifnull 81
      // 76: aload 2
      // 77: putstatic org/repackage/com/vivo/identifier/IdentifierIdClient.y Ljava/lang/String;
      // 7a: aconst_null
      // 7b: putstatic org/repackage/com/vivo/identifier/IdentifierIdClient.w Ljava/lang/String;
      // 7e: goto a3
      // 81: ldc "VMS_IDLG_SDK_Client"
      // 83: ldc_w "get vaid failed"
      // 86: invokestatic android/util/Log.e (Ljava/lang/String;Ljava/lang/String;)I
      // 89: pop
      // 8a: goto a3
      // 8d: getstatic org/repackage/com/vivo/identifier/IdentifierIdClient.w Ljava/lang/String;
      // 90: putstatic org/repackage/com/vivo/identifier/IdentifierIdClient.x Ljava/lang/String;
      // 93: aconst_null
      // 94: putstatic org/repackage/com/vivo/identifier/IdentifierIdClient.w Ljava/lang/String;
      // 97: goto a3
      // 9a: ldc "VMS_IDLG_SDK_Client"
      // 9c: ldc_w "query timeout"
      // 9f: invokestatic android/util/Log.d (Ljava/lang/String;Ljava/lang/String;)I
      // a2: pop
      // a3: aload 5
      // a5: monitorexit
      // a6: return
      // a7: astore 2
      // a8: aload 5
      // aa: monitorexit
      // ab: aload 2
      // ac: athrow
   }

   public boolean a() {
      return p;
   }

   public String b() {
      if (!this.a()) {
         return null;
      } else {
         String var1 = x;
         if (var1 != null) {
            return var1;
         } else {
            this.a(0, null);
            if (q == null) {
               a(o, 0, null);
            }

            return x;
         }
      }
   }

   public String b(String var1) {
      if (!this.a()) {
         return null;
      } else {
         String var2 = z;
         if (var2 != null) {
            return var2;
         } else {
            this.a(2, var1);
            if (s == null && z != null) {
               a(o, 2, var1);
            }

            return z;
         }
      }
   }

   public String c() {
      if (!this.a()) {
         return null;
      } else {
         this.a(4, null);
         return A;
      }
   }
}
