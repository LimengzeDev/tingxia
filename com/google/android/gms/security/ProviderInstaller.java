package com.google.android.gms.security;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.google.android.gms.common.internal.Preconditions;
import java.lang.reflect.Method;

public class ProviderInstaller {
   public static final String PROVIDER_NAME = "GmsCore_OpenSSL";
   private static final GoogleApiAvailabilityLight zza = GoogleApiAvailabilityLight.getInstance();
   private static final Object zzb = new Object();
   private static Method zzc = null;
   private static Method zzd = null;

   public static void installIfNeeded(Context param0) throws GooglePlayServicesRepairableException, GooglePlayServicesNotAvailableException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: ldc "Context must not be null"
      // 003: invokestatic com/google/android/gms/common/internal/Preconditions.checkNotNull (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 006: pop
      // 007: getstatic com/google/android/gms/security/ProviderInstaller.zza Lcom/google/android/gms/common/GoogleApiAvailabilityLight;
      // 00a: aload 0
      // 00b: ldc 11925000
      // 00d: invokevirtual com/google/android/gms/common/GoogleApiAvailabilityLight.verifyGooglePlayServicesIsAvailable (Landroid/content/Context;I)V
      // 010: getstatic com/google/android/gms/security/ProviderInstaller.zzb Ljava/lang/Object;
      // 013: astore 6
      // 015: aload 6
      // 017: monitorenter
      // 018: invokestatic android/os/SystemClock.elapsedRealtime ()J
      // 01b: lstore 1
      // 01c: aload 0
      // 01d: getstatic com/google/android/gms/dynamite/DynamiteModule.PREFER_HIGHEST_OR_LOCAL_VERSION_NO_FORCE_STAGING Lcom/google/android/gms/dynamite/DynamiteModule$VersionPolicy;
      // 020: ldc "com.google.android.gms.providerinstaller.dynamite"
      // 022: invokestatic com/google/android/gms/dynamite/DynamiteModule.load (Landroid/content/Context;Lcom/google/android/gms/dynamite/DynamiteModule$VersionPolicy;Ljava/lang/String;)Lcom/google/android/gms/dynamite/DynamiteModule;
      // 025: invokevirtual com/google/android/gms/dynamite/DynamiteModule.getModuleContext ()Landroid/content/Context;
      // 028: astore 5
      // 02a: goto 063
      // 02d: astore 5
      // 02f: aload 5
      // 031: invokevirtual com/google/android/gms/dynamite/DynamiteModule$LoadingException.getMessage ()Ljava/lang/String;
      // 034: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 037: astore 5
      // 039: aload 5
      // 03b: invokevirtual java/lang/String.length ()I
      // 03e: ifeq 04d
      // 041: ldc "Failed to load providerinstaller module: "
      // 043: aload 5
      // 045: invokevirtual java/lang/String.concat (Ljava/lang/String;)Ljava/lang/String;
      // 048: astore 5
      // 04a: goto 058
      // 04d: new java/lang/String
      // 050: dup
      // 051: ldc "Failed to load providerinstaller module: "
      // 053: invokespecial java/lang/String.<init> (Ljava/lang/String;)V
      // 056: astore 5
      // 058: ldc "ProviderInstaller"
      // 05a: aload 5
      // 05c: invokestatic android/util/Log.w (Ljava/lang/String;Ljava/lang/String;)I
      // 05f: pop
      // 060: aconst_null
      // 061: astore 5
      // 063: aload 5
      // 065: ifnonnull 117
      // 068: invokestatic android/os/SystemClock.elapsedRealtime ()J
      // 06b: lstore 3
      // 06c: aload 0
      // 06d: invokestatic com/google/android/gms/common/GooglePlayServicesUtilLight.getRemoteContext (Landroid/content/Context;)Landroid/content/Context;
      // 070: astore 7
      // 072: aload 7
      // 074: ifnull 0f2
      // 077: getstatic com/google/android/gms/security/ProviderInstaller.zzd Ljava/lang/reflect/Method;
      // 07a: ifnonnull 09e
      // 07d: aload 7
      // 07f: ldc "com.google.android.gms.common.security.ProviderInstallerImpl"
      // 081: ldc "reportRequestStats"
      // 083: bipush 3
      // 084: anewarray 126
      // 087: dup
      // 088: bipush 0
      // 089: ldc android/content/Context
      // 08b: aastore
      // 08c: dup
      // 08d: bipush 1
      // 08e: getstatic java/lang/Long.TYPE Ljava/lang/Class;
      // 091: aastore
      // 092: dup
      // 093: bipush 2
      // 094: getstatic java/lang/Long.TYPE Ljava/lang/Class;
      // 097: aastore
      // 098: invokestatic com/google/android/gms/security/ProviderInstaller.zzb (Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;
      // 09b: putstatic com/google/android/gms/security/ProviderInstaller.zzd Ljava/lang/reflect/Method;
      // 09e: getstatic com/google/android/gms/security/ProviderInstaller.zzd Ljava/lang/reflect/Method;
      // 0a1: aconst_null
      // 0a2: bipush 3
      // 0a3: anewarray 4
      // 0a6: dup
      // 0a7: bipush 0
      // 0a8: aload 0
      // 0a9: aastore
      // 0aa: dup
      // 0ab: bipush 1
      // 0ac: lload 1
      // 0ad: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0b0: aastore
      // 0b1: dup
      // 0b2: bipush 2
      // 0b3: lload 3
      // 0b4: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0b7: aastore
      // 0b8: invokevirtual java/lang/reflect/Method.invoke (Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
      // 0bb: pop
      // 0bc: goto 0f2
      // 0bf: astore 5
      // 0c1: aload 5
      // 0c3: invokevirtual java/lang/Exception.getMessage ()Ljava/lang/String;
      // 0c6: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 0c9: astore 5
      // 0cb: aload 5
      // 0cd: invokevirtual java/lang/String.length ()I
      // 0d0: ifeq 0df
      // 0d3: ldc "Failed to report request stats: "
      // 0d5: aload 5
      // 0d7: invokevirtual java/lang/String.concat (Ljava/lang/String;)Ljava/lang/String;
      // 0da: astore 5
      // 0dc: goto 0ea
      // 0df: new java/lang/String
      // 0e2: dup
      // 0e3: ldc "Failed to report request stats: "
      // 0e5: invokespecial java/lang/String.<init> (Ljava/lang/String;)V
      // 0e8: astore 5
      // 0ea: ldc "ProviderInstaller"
      // 0ec: aload 5
      // 0ee: invokestatic android/util/Log.w (Ljava/lang/String;Ljava/lang/String;)I
      // 0f1: pop
      // 0f2: aload 7
      // 0f4: ifnull 103
      // 0f7: aload 7
      // 0f9: aload 0
      // 0fa: ldc "com.google.android.gms.common.security.ProviderInstallerImpl"
      // 0fc: invokestatic com/google/android/gms/security/ProviderInstaller.zzc (Landroid/content/Context;Landroid/content/Context;Ljava/lang/String;)V
      // 0ff: aload 6
      // 101: monitorexit
      // 102: return
      // 103: ldc "ProviderInstaller"
      // 105: ldc "Failed to get remote context"
      // 107: invokestatic android/util/Log.e (Ljava/lang/String;Ljava/lang/String;)I
      // 10a: pop
      // 10b: new com/google/android/gms/common/GooglePlayServicesNotAvailableException
      // 10e: astore 0
      // 10f: aload 0
      // 110: bipush 8
      // 112: invokespecial com/google/android/gms/common/GooglePlayServicesNotAvailableException.<init> (I)V
      // 115: aload 0
      // 116: athrow
      // 117: aload 5
      // 119: aload 0
      // 11a: ldc "com.google.android.gms.providerinstaller.ProviderInstallerImpl"
      // 11c: invokestatic com/google/android/gms/security/ProviderInstaller.zzc (Landroid/content/Context;Landroid/content/Context;Ljava/lang/String;)V
      // 11f: aload 6
      // 121: monitorexit
      // 122: return
      // 123: astore 0
      // 124: aload 6
      // 126: monitorexit
      // 127: aload 0
      // 128: athrow
   }

   public static void installIfNeededAsync(Context var0, ProviderInstaller.ProviderInstallListener var1) {
      Preconditions.checkNotNull(var0, "Context must not be null");
      Preconditions.checkNotNull(var1, "Listener must not be null");
      Preconditions.checkMainThread("Must be called on the UI thread");
      new zza(var0, var1).execute(new Void[0]);
   }

   private static Method zzb(Context var0, String var1, String var2, Class[] var3) throws ClassNotFoundException, NoSuchMethodException {
      return var0.getClassLoader().loadClass(var1).getMethod(var2, var3);
   }

   private static void zzc(Context var0, Context var1, String var2) throws GooglePlayServicesNotAvailableException {
      try {
         if (zzc == null) {
            zzc = zzb(var0, var2, "insertProvider", new Class[]{Context.class});
         }

         zzc.invoke(null, var0);
      } catch (Exception var3) {
         Throwable var4 = var3.getCause();
         if (Log.isLoggable("ProviderInstaller", 6)) {
            String var5;
            if (var4 == null) {
               var5 = var3.getMessage();
            } else {
               var5 = var4.getMessage();
            }

            String var6 = String.valueOf(var5);
            String var7;
            if (var6.length() != 0) {
               var7 = "Failed to install provider: ".concat(var6);
            } else {
               var7 = new String("Failed to install provider: ");
            }

            Log.e("ProviderInstaller", var7);
         }

         throw new GooglePlayServicesNotAvailableException(8);
      }
   }

   public interface ProviderInstallListener {
      void onProviderInstallFailed(int var1, Intent var2);

      void onProviderInstalled();
   }
}
