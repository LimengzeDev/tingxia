package com.umeng.commonsdk.statistics.common;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.concurrent.LinkedBlockingQueue;

public class a {
   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static String a(Context var0) {
      try {
         var3 = c(var0);
      } catch (Exception var2) {
         boolean var10001 = false;
         return null;
      }

      if (var3 == null) {
         return null;
      } else {
         try {
            if (!var3.a()) {
               return var3.b();
            }
         } catch (Exception var1) {
            boolean var4 = false;
         }

         return null;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static String b(Context var0) {
      try {
         var3 = c(var0);
      } catch (Exception var2) {
         boolean var10001 = false;
         return null;
      }

      if (var3 == null) {
         return null;
      } else {
         try {
            return var3.b();
         } catch (Exception var1) {
            boolean var4 = false;
            return null;
         }
      }
   }

   private static com.umeng.commonsdk.statistics.common.a.a c(Context param0) throws Exception {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: invokestatic android/os/Looper.myLooper ()Landroid/os/Looper;
      // 03: invokestatic android/os/Looper.getMainLooper ()Landroid/os/Looper;
      // 06: if_acmpne 0b
      // 09: aconst_null
      // 0a: areturn
      // 0b: aload 0
      // 0c: invokevirtual android/content/Context.getPackageManager ()Landroid/content/pm/PackageManager;
      // 0f: ldc "com.android.vending"
      // 11: bipush 0
      // 12: invokevirtual android/content/pm/PackageManager.getPackageInfo (Ljava/lang/String;I)Landroid/content/pm/PackageInfo;
      // 15: pop
      // 16: new com/umeng/commonsdk/statistics/common/a$b
      // 19: dup
      // 1a: aconst_null
      // 1b: invokespecial com/umeng/commonsdk/statistics/common/a$b.<init> (Lcom/umeng/commonsdk/statistics/common/a$1;)V
      // 1e: astore 3
      // 1f: new android/content/Intent
      // 22: dup
      // 23: ldc "com.google.android.gms.ads.identifier.service.START"
      // 25: invokespecial android/content/Intent.<init> (Ljava/lang/String;)V
      // 28: astore 2
      // 29: aload 2
      // 2a: ldc "com.google.android.gms"
      // 2c: invokevirtual android/content/Intent.setPackage (Ljava/lang/String;)Landroid/content/Intent;
      // 2f: pop
      // 30: aload 0
      // 31: aload 2
      // 32: aload 3
      // 33: bipush 1
      // 34: invokevirtual android/content/Context.bindService (Landroid/content/Intent;Landroid/content/ServiceConnection;I)Z
      // 37: ifeq 7b
      // 3a: new com/umeng/commonsdk/statistics/common/a$c
      // 3d: astore 4
      // 3f: aload 4
      // 41: aload 3
      // 42: invokevirtual com/umeng/commonsdk/statistics/common/a$b.a ()Landroid/os/IBinder;
      // 45: invokespecial com/umeng/commonsdk/statistics/common/a$c.<init> (Landroid/os/IBinder;)V
      // 48: aload 4
      // 4a: bipush 1
      // 4b: invokevirtual com/umeng/commonsdk/statistics/common/a$c.a (Z)Z
      // 4e: istore 1
      // 4f: ldc ""
      // 51: astore 2
      // 52: iload 1
      // 53: ifne 5c
      // 56: aload 4
      // 58: invokevirtual com/umeng/commonsdk/statistics/common/a$c.a ()Ljava/lang/String;
      // 5b: astore 2
      // 5c: new com/umeng/commonsdk/statistics/common/a$a
      // 5f: dup
      // 60: aload 2
      // 61: iload 1
      // 62: invokespecial com/umeng/commonsdk/statistics/common/a$a.<init> (Ljava/lang/String;Z)V
      // 65: astore 2
      // 66: aload 0
      // 67: aload 3
      // 68: invokevirtual android/content/Context.unbindService (Landroid/content/ServiceConnection;)V
      // 6b: aload 2
      // 6c: areturn
      // 6d: astore 2
      // 6e: goto 74
      // 71: astore 2
      // 72: aload 2
      // 73: athrow
      // 74: aload 0
      // 75: aload 3
      // 76: invokevirtual android/content/Context.unbindService (Landroid/content/ServiceConnection;)V
      // 79: aload 2
      // 7a: athrow
      // 7b: new java/io/IOException
      // 7e: dup
      // 7f: ldc "Google Play connection failed"
      // 81: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 84: athrow
      // 85: astore 0
      // 86: aload 0
      // 87: athrow
   }

   private static final class a {
      private final String a;
      private final boolean b;

      a(String var1, boolean var2) {
         this.a = var1;
         this.b = var2;
      }

      private String b() {
         return this.a;
      }

      public boolean a() {
         return this.b;
      }
   }

   private static final class b implements ServiceConnection {
      boolean a = false;
      private final LinkedBlockingQueue<IBinder> b = new LinkedBlockingQueue<>(1);

      private b() {
      }

      public IBinder a() throws InterruptedException {
         if (!this.a) {
            this.a = true;
            return this.b.take();
         } else {
            throw new IllegalStateException();
         }
      }

      public void onServiceConnected(ComponentName var1, IBinder var2) {
         try {
            this.b.put(var2);
         } catch (InterruptedException var3) {
         }
      }

      public void onServiceDisconnected(ComponentName var1) {
      }
   }

   private static final class c implements IInterface {
      private IBinder a;

      public c(IBinder var1) {
         this.a = var1;
      }

      public String a() throws RemoteException {
         Parcel var1 = Parcel.obtain();
         Parcel var2 = Parcel.obtain();

         String var3;
         try {
            var1.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
            this.a.transact(1, var1, var2, 0);
            var2.readException();
            var3 = var2.readString();
         } finally {
            var2.recycle();
            var1.recycle();
         }

         return var3;
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      public boolean a(boolean var1) throws RemoteException {
         Parcel var5 = Parcel.obtain();
         Parcel var4 = Parcel.obtain();

         boolean var3;
         int var14;
         label66: {
            Throwable var10000;
            label70: {
               try {
                  var5.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
               } catch (Throwable var12) {
                  var10000 = var12;
                  boolean var10001 = false;
                  break label70;
               }

               var3 = true;
               byte var2;
               if (var1) {
                  var2 = 1;
               } else {
                  var2 = 0;
               }

               label61:
               try {
                  var5.writeInt(var2);
                  this.a.transact(2, var5, var4, 0);
                  var4.readException();
                  var14 = var4.readInt();
                  break label66;
               } catch (Throwable var11) {
                  var10000 = var11;
                  boolean var15 = false;
                  break label61;
               }
            }

            Throwable var6 = var10000;
            var4.recycle();
            var5.recycle();
            throw var6;
         }

         if (var14 != 0) {
            var1 = var3;
         } else {
            var1 = false;
         }

         var4.recycle();
         var5.recycle();
         return var1;
      }

      public IBinder asBinder() {
         return this.a;
      }
   }
}
