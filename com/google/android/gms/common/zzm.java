package com.google.android.gms.common;

import android.content.Context;
import android.os.RemoteException;
import android.os.StrictMode;
import android.os.StrictMode.ThreadPolicy;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.zzae;
import com.google.android.gms.common.internal.zzaf;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.DynamiteModule;

final class zzm {
   static final zzk zza = new zze(zzi.zze("0\u0082\u0005È0\u0082\u0003° \u0003\u0002\u0001\u0002\u0002\u0014\u0010\u008ae\bsù/\u008eQí"));
   static final zzk zzb = new zzf(zzi.zze("0\u0082\u0006\u00040\u0082\u0003ì \u0003\u0002\u0001\u0002\u0002\u0014\u0003£²\u00ad×árÊkì"));
   static final zzk zzc = new zzg(zzi.zze("0\u0082\u0004C0\u0082\u0003+ \u0003\u0002\u0001\u0002\u0002\t\u0000Âà\u0087FdJ0\u008d0"));
   static final zzk zzd = new zzh(zzi.zze("0\u0082\u0004¨0\u0082\u0003\u0090 \u0003\u0002\u0001\u0002\u0002\t\u0000Õ\u0085¸l}ÓNõ0"));
   private static volatile zzaf zze;
   private static final Object zzf = new Object();
   private static Context zzg;

   static zzw zza(String var0, zzi var1, boolean var2, boolean var3) {
      ThreadPolicy var4 = StrictMode.allowThreadDiskReads();

      try {
         var7 = zzf(var0, var1, var2, var3);
      } finally {
         StrictMode.setThreadPolicy(var4);
      }

      return var7;
   }

   static zzw zzb(String param0, boolean param1, boolean param2, boolean param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: invokestatic android/os/StrictMode.allowThreadDiskReads ()Landroid/os/StrictMode$ThreadPolicy;
      // 03: astore 5
      // 05: getstatic com/google/android/gms/common/zzm.zzg Landroid/content/Context;
      // 08: invokestatic com/google/android/gms/common/internal/Preconditions.checkNotNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 0b: pop
      // 0c: invokestatic com/google/android/gms/common/zzm.zzg ()V
      // 0f: new com/google/android/gms/common/zzn
      // 12: astore 4
      // 14: aload 4
      // 16: aload 0
      // 17: iload 1
      // 18: bipush 0
      // 19: getstatic com/google/android/gms/common/zzm.zzg Landroid/content/Context;
      // 1c: invokestatic com/google/android/gms/dynamic/ObjectWrapper.wrap (Ljava/lang/Object;)Lcom/google/android/gms/dynamic/IObjectWrapper;
      // 1f: bipush 0
      // 20: invokespecial com/google/android/gms/common/zzn.<init> (Ljava/lang/String;ZZLandroid/os/IBinder;Z)V
      // 23: getstatic com/google/android/gms/common/zzm.zze Lcom/google/android/gms/common/internal/zzaf;
      // 26: aload 4
      // 28: invokeinterface com/google/android/gms/common/internal/zzaf.zze (Lcom/google/android/gms/common/zzn;)Lcom/google/android/gms/common/zzq; 2
      // 2d: astore 6
      // 2f: aload 6
      // 31: invokevirtual com/google/android/gms/common/zzq.zzb ()Z
      // 34: ifeq 3e
      // 37: invokestatic com/google/android/gms/common/zzw.zzb ()Lcom/google/android/gms/common/zzw;
      // 3a: astore 0
      // 3b: goto c0
      // 3e: aload 6
      // 40: invokevirtual com/google/android/gms/common/zzq.zza ()Ljava/lang/String;
      // 43: astore 4
      // 45: aload 4
      // 47: astore 0
      // 48: aload 4
      // 4a: ifnonnull 50
      // 4d: ldc "error checking package certificate"
      // 4f: astore 0
      // 50: aload 6
      // 52: invokevirtual com/google/android/gms/common/zzq.zzc ()I
      // 55: bipush 4
      // 56: if_icmpne 6d
      // 59: new android/content/pm/PackageManager$NameNotFoundException
      // 5c: astore 4
      // 5e: aload 4
      // 60: invokespecial android/content/pm/PackageManager$NameNotFoundException.<init> ()V
      // 63: aload 0
      // 64: aload 4
      // 66: invokestatic com/google/android/gms/common/zzw.zzd (Ljava/lang/String;Ljava/lang/Throwable;)Lcom/google/android/gms/common/zzw;
      // 69: astore 0
      // 6a: goto c0
      // 6d: aload 0
      // 6e: invokestatic com/google/android/gms/common/zzw.zzc (Ljava/lang/String;)Lcom/google/android/gms/common/zzw;
      // 71: astore 0
      // 72: goto c0
      // 75: astore 0
      // 76: ldc "GoogleCertificates"
      // 78: ldc "Failed to get Google certificates from remote"
      // 7a: aload 0
      // 7b: invokestatic android/util/Log.e (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
      // 7e: pop
      // 7f: ldc "module call"
      // 81: aload 0
      // 82: invokestatic com/google/android/gms/common/zzw.zzd (Ljava/lang/String;Ljava/lang/Throwable;)Lcom/google/android/gms/common/zzw;
      // 85: astore 0
      // 86: goto c0
      // 89: astore 4
      // 8b: ldc "GoogleCertificates"
      // 8d: ldc "Failed to get Google certificates from remote"
      // 8f: aload 4
      // 91: invokestatic android/util/Log.e (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
      // 94: pop
      // 95: aload 4
      // 97: invokevirtual com/google/android/gms/dynamite/DynamiteModule$LoadingException.getMessage ()Ljava/lang/String;
      // 9a: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 9d: astore 0
      // 9e: aload 0
      // 9f: invokevirtual java/lang/String.length ()I
      // a2: ifeq af
      // a5: ldc "module init: "
      // a7: aload 0
      // a8: invokevirtual java/lang/String.concat (Ljava/lang/String;)Ljava/lang/String;
      // ab: astore 0
      // ac: goto b9
      // af: new java/lang/String
      // b2: dup
      // b3: ldc "module init: "
      // b5: invokespecial java/lang/String.<init> (Ljava/lang/String;)V
      // b8: astore 0
      // b9: aload 0
      // ba: aload 4
      // bc: invokestatic com/google/android/gms/common/zzw.zzd (Ljava/lang/String;Ljava/lang/Throwable;)Lcom/google/android/gms/common/zzw;
      // bf: astore 0
      // c0: aload 5
      // c2: invokestatic android/os/StrictMode.setThreadPolicy (Landroid/os/StrictMode$ThreadPolicy;)V
      // c5: aload 0
      // c6: areturn
      // c7: astore 0
      // c8: aload 5
      // ca: invokestatic android/os/StrictMode.setThreadPolicy (Landroid/os/StrictMode$ThreadPolicy;)V
      // cd: aload 0
      // ce: athrow
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static void zzd(Context var0) {
      Class<zzm> var1 = zzm.class;
      synchronized (var1){} // $VF: monitorenter 

      Throwable var10000;
      label107: {
         label108: {
            try {
               if (zzg == null) {
                  break label108;
               }
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var10001 = false;
               break label107;
            }

            try {
               Log.w("GoogleCertificates", "GoogleCertificates has been initialized already");
            } catch (Throwable var12) {
               var10000 = var12;
               boolean var15 = false;
               break label107;
            }

            // $VF: monitorexit
            return;
         }

         if (var0 == null) {
            // $VF: monitorexit
            return;
         }

         try {
            zzg = var0.getApplicationContext();
         } catch (Throwable var11) {
            var10000 = var11;
            boolean var16 = false;
            break label107;
         }

         // $VF: monitorexit
         return;
      }

      Throwable var14 = var10000;
      // $VF: monitorexit
      throw var14;
   }

   static boolean zze() {
      ThreadPolicy var2 = StrictMode.allowThreadDiskReads();

      try {
         Object var1;
         try {
            zzg();
            return zze.zzg();
         } catch (DynamiteModule.LoadingException var6) {
            var1 = var6;
         } catch (RemoteException var7) {
            var1 = var7;
         }

         Log.e("GoogleCertificates", "Failed to get Google certificates from remote", (Throwable)var1);
      } finally {
         StrictMode.setThreadPolicy(var2);
      }

      return false;
   }

   private static zzw zzf(String var0, zzi var1, boolean var2, boolean var3) {
      try {
         zzg();
      } catch (DynamiteModule.LoadingException var6) {
         Log.e("GoogleCertificates", "Failed to get Google certificates from remote", var6);
         var0 = String.valueOf(var6.getMessage());
         if (var0.length() != 0) {
            var0 = "module init: ".concat(var0);
         } else {
            var0 = new String("module init: ");
         }

         return zzw.zzd(var0, var6);
      }

      Preconditions.checkNotNull(zzg);
      zzs var4 = new zzs(var0, var1, var2, var3);

      try {
         var3 = zze.zzf(var4, ObjectWrapper.wrap(zzg.getPackageManager()));
      } catch (RemoteException var5) {
         Log.e("GoogleCertificates", "Failed to get Google certificates from remote", var5);
         return zzw.zzd("module call", var5);
      }

      return (zzw)(var3 ? zzw.zzb() : new zzv(new zzd(var2, var0, var1), null));
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void zzg() throws DynamiteModule.LoadingException {
      if (zze == null) {
         Preconditions.checkNotNull(zzg);
         Object var1 = zzf;
         synchronized (var1){} // $VF: monitorenter 

         Throwable var10000;
         label104: {
            try {
               if (zze == null) {
                  zze = zzae.zzb(
                     DynamiteModule.load(zzg, DynamiteModule.PREFER_HIGHEST_OR_LOCAL_VERSION_NO_FORCE_STAGING, "com.google.android.gms.googlecertificates")
                        .instantiate("com.google.android.gms.common.GoogleCertificatesImpl")
                  );
               }
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var10001 = false;
               break label104;
            }

            label101:
            try {
               // $VF: monitorexit
               return;
            } catch (Throwable var12) {
               var10000 = var12;
               boolean var14 = false;
               break label101;
            }
         }

         while (true) {
            Throwable var0 = var10000;

            try {
               // $VF: monitorexit
               throw var0;
            } catch (Throwable var11) {
               var10000 = var11;
               boolean var15 = false;
               continue;
            }
         }
      }
   }
}
