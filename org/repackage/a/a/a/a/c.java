package org.repackage.a.a.a.a;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.content.pm.PackageManager.NameNotFoundException;
import android.os.IBinder;
import android.os.Build.VERSION;
import android.text.TextUtils;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class c {
   public org.repackage.a.a.a.a a = null;
   public String b = null;
   public String c = null;
   public final Object d = new Object();
   public ServiceConnection e = new ServiceConnection(this) {
      public final c a;

      {
         this.a = var1;
      }

      public void onServiceConnected(ComponentName param1, IBinder param2) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield org/repackage/a/a/a/a/b.a Lorg/repackage/a/a/a/a/c;
         // 04: aload 2
         // 05: invokestatic org/repackage/a/a/a/a$a.a (Landroid/os/IBinder;)Lorg/repackage/a/a/a/a;
         // 08: putfield org/repackage/a/a/a/a/c.a Lorg/repackage/a/a/a/a;
         // 0b: aload 0
         // 0c: getfield org/repackage/a/a/a/a/b.a Lorg/repackage/a/a/a/a/c;
         // 0f: getfield org/repackage/a/a/a/a/c.d Ljava/lang/Object;
         // 12: astore 1
         // 13: aload 1
         // 14: monitorenter
         // 15: aload 0
         // 16: getfield org/repackage/a/a/a/a/b.a Lorg/repackage/a/a/a/a/c;
         // 19: getfield org/repackage/a/a/a/a/c.d Ljava/lang/Object;
         // 1c: invokevirtual java/lang/Object.notify ()V
         // 1f: aload 1
         // 20: monitorexit
         // 21: return
         // 22: astore 2
         // 23: aload 1
         // 24: monitorexit
         // 25: aload 2
         // 26: athrow
      }

      public void onServiceDisconnected(ComponentName var1) {
         this.a.a = null;
      }
   };

   public String a(Context param1, String param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: monitorenter
      // 02: invokestatic android/os/Looper.myLooper ()Landroid/os/Looper;
      // 05: invokestatic android/os/Looper.getMainLooper ()Landroid/os/Looper;
      // 08: if_acmpeq a3
      // 0b: aload 0
      // 0c: getfield org/repackage/a/a/a/a/c.a Lorg/repackage/a/a/a/a;
      // 0f: ifnonnull 8e
      // 12: new android/content/Intent
      // 15: astore 4
      // 17: aload 4
      // 19: invokespecial android/content/Intent.<init> ()V
      // 1c: new android/content/ComponentName
      // 1f: astore 3
      // 20: aload 3
      // 21: ldc "com.heytap.openid"
      // 23: ldc "com.heytap.openid.IdentifyService"
      // 25: invokespecial android/content/ComponentName.<init> (Ljava/lang/String;Ljava/lang/String;)V
      // 28: aload 4
      // 2a: aload 3
      // 2b: invokevirtual android/content/Intent.setComponent (Landroid/content/ComponentName;)Landroid/content/Intent;
      // 2e: pop
      // 2f: aload 4
      // 31: ldc "action.com.heytap.openid.OPEN_ID_SERVICE"
      // 33: invokevirtual android/content/Intent.setAction (Ljava/lang/String;)Landroid/content/Intent;
      // 36: pop
      // 37: aload 1
      // 38: aload 4
      // 3a: aload 0
      // 3b: getfield org/repackage/a/a/a/a/c.e Landroid/content/ServiceConnection;
      // 3e: bipush 1
      // 3f: invokevirtual android/content/Context.bindService (Landroid/content/Intent;Landroid/content/ServiceConnection;I)Z
      // 42: ifeq 6d
      // 45: aload 0
      // 46: getfield org/repackage/a/a/a/a/c.d Ljava/lang/Object;
      // 49: astore 3
      // 4a: aload 3
      // 4b: monitorenter
      // 4c: aload 0
      // 4d: getfield org/repackage/a/a/a/a/c.d Ljava/lang/Object;
      // 50: ldc2_w 3000
      // 53: invokevirtual java/lang/Object.wait (J)V
      // 56: goto 64
      // 59: astore 1
      // 5a: goto 69
      // 5d: astore 4
      // 5f: aload 4
      // 61: invokevirtual java/lang/InterruptedException.printStackTrace ()V
      // 64: aload 3
      // 65: monitorexit
      // 66: goto 6d
      // 69: aload 3
      // 6a: monitorexit
      // 6b: aload 1
      // 6c: athrow
      // 6d: aload 0
      // 6e: getfield org/repackage/a/a/a/a/c.a Lorg/repackage/a/a/a/a;
      // 71: ifnonnull 79
      // 74: aload 0
      // 75: monitorexit
      // 76: ldc ""
      // 78: areturn
      // 79: aload 0
      // 7a: aload 1
      // 7b: aload 2
      // 7c: invokevirtual org/repackage/a/a/a/a/c.b (Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;
      // 7f: astore 1
      // 80: aload 0
      // 81: monitorexit
      // 82: aload 1
      // 83: areturn
      // 84: astore 1
      // 85: aload 1
      // 86: invokevirtual android/os/RemoteException.printStackTrace ()V
      // 89: aload 0
      // 8a: monitorexit
      // 8b: ldc ""
      // 8d: areturn
      // 8e: aload 0
      // 8f: aload 1
      // 90: aload 2
      // 91: invokevirtual org/repackage/a/a/a/a/c.b (Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;
      // 94: astore 1
      // 95: aload 0
      // 96: monitorexit
      // 97: aload 1
      // 98: areturn
      // 99: astore 1
      // 9a: aload 1
      // 9b: invokevirtual android/os/RemoteException.printStackTrace ()V
      // 9e: aload 0
      // 9f: monitorexit
      // a0: ldc ""
      // a2: areturn
      // a3: new java/lang/IllegalStateException
      // a6: astore 1
      // a7: aload 1
      // a8: ldc "Cannot run on MainThread"
      // aa: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // ad: aload 1
      // ae: athrow
      // af: astore 1
      // b0: aload 0
      // b1: monitorexit
      // b2: aload 1
      // b3: athrow
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public boolean a(Context var1) {
      boolean var5 = false;
      boolean var4 = false;

      NameNotFoundException var10000;
      label54: {
         try {
            var10 = var1.getPackageManager();
         } catch (NameNotFoundException var9) {
            var10000 = var9;
            boolean var10001 = false;
            break label54;
         }

         label55: {
            try {
               var11 = var10.getPackageInfo("com.heytap.openid", 0);
               if (VERSION.SDK_INT >= 28) {
                  break label55;
               }
            } catch (NameNotFoundException var8) {
               var10000 = var8;
               boolean var14 = false;
               break label54;
            }

            boolean var3 = var5;
            if (var11 != null) {
               int var2;
               try {
                  var2 = var11.versionCode;
               } catch (NameNotFoundException var7) {
                  var10000 = var7;
                  boolean var15 = false;
                  break label54;
               }

               var3 = var5;
               if (var2 >= 1) {
                  var3 = true;
               }
            }

            return var3;
         }

         boolean var13 = var4;
         if (var11 != null) {
            var13 = var4;

            try {
               if (var11.getLongVersionCode() < 1L) {
                  return var13;
               }
            } catch (NameNotFoundException var6) {
               var10000 = var6;
               boolean var16 = false;
               break label54;
            }

            var13 = true;
         }

         return var13;
      }

      NameNotFoundException var12 = var10000;
      var12.printStackTrace();
      return false;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public final String b(Context var1, String var2) {
      if (TextUtils.isEmpty(this.b)) {
         this.b = var1.getPackageName();
      }

      if (TextUtils.isEmpty(this.c)) {
         String var5 = this.b;
         Object var6 = null;

         try {
            var19 = var1.getPackageManager().getPackageInfo(var5, 64).signatures;
         } catch (NameNotFoundException var8) {
            var8.printStackTrace();
            var19 = null;
         }

         String var13 = (String)var6;
         if (var19 != null) {
            var13 = (String)var6;
            label44:
            if (var19.length > 0) {
               int var3 = 0;
               byte[] var7 = var19[0].toByteArray();

               NoSuchAlgorithmException var10000;
               label75: {
                  try {
                     var20 = MessageDigest.getInstance("SHA1");
                  } catch (NoSuchAlgorithmException var12) {
                     var10000 = var12;
                     boolean var10001 = false;
                     break label75;
                  }

                  var13 = (String)var6;
                  if (var20 == null) {
                     break label44;
                  }

                  int var4;
                  try {
                     var21 = var20.digest(var7);
                     var14 = new StringBuilder();
                     var4 = var21.length;
                  } catch (NoSuchAlgorithmException var11) {
                     var10000 = var11;
                     boolean var24 = false;
                     break label75;
                  }

                  for (; var3 < var4; var3++) {
                     try {
                        var14.append(Integer.toHexString(var21[var3] & 255 | 256).substring(1, 3));
                     } catch (NoSuchAlgorithmException var10) {
                        var10000 = var10;
                        boolean var25 = false;
                        break label75;
                     }
                  }

                  try {
                     var13 = var14.toString();
                     break label44;
                  } catch (NoSuchAlgorithmException var9) {
                     var10000 = var9;
                     boolean var26 = false;
                  }
               }

               NoSuchAlgorithmException var15 = var10000;
               var15.printStackTrace();
               var13 = (String)var6;
            }
         }

         this.c = var13;
      }

      org.repackage.a.a.a.a var16 = this.a;
      String var22 = this.b;
      String var23 = this.c;
      var2 = ((org.repackage.a.a.a.a.a.a)var16).a(var22, var23, var2);
      String var17 = var2;
      if (TextUtils.isEmpty(var2)) {
         var17 = "";
      }

      return var17;
   }

   private static class a {
      public static final c a = new c();
   }
}
