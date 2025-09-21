package com.google.android.gms.dynamite;

import android.content.Context;
import android.database.Cursor;
import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

public final class DynamiteModule {
   public static final DynamiteModule.VersionPolicy PREFER_HIGHEST_OR_LOCAL_VERSION = new zzi();
   public static final DynamiteModule.VersionPolicy PREFER_HIGHEST_OR_LOCAL_VERSION_NO_FORCE_STAGING = new zzj();
   public static final DynamiteModule.VersionPolicy PREFER_HIGHEST_OR_REMOTE_VERSION = new zzk();
   public static final DynamiteModule.VersionPolicy PREFER_LOCAL = new zzg();
   public static final DynamiteModule.VersionPolicy PREFER_REMOTE = new zzf();
   public static final DynamiteModule.VersionPolicy PREFER_REMOTE_VERSION_NO_FORCE_STAGING = new zzh();
   public static final DynamiteModule.VersionPolicy zza = new zzl();
   private static Boolean zzb;
   private static String zzc;
   private static boolean zzd;
   private static int zze;
   private static final ThreadLocal<zzn> zzf = new ThreadLocal<>();
   private static final ThreadLocal<Long> zzg = new zzd();
   private static final DynamiteModule.VersionPolicy.IVersions zzh = new zze();
   private static zzq zzj;
   private static zzr zzk;
   private final Context zzi;

   private DynamiteModule(Context var1) {
      Preconditions.checkNotNull(var1);
      this.zzi = var1;
   }

   public static int getLocalVersion(Context var0, String var1) {
      try {
         ClassLoader var10 = var0.getApplicationContext().getClassLoader();
         int var2 = String.valueOf(var1).length();
         StringBuilder var4 = new StringBuilder(var2 + 61);
         var4.append("com.google.android.gms.dynamite.descriptors.");
         var4.append(var1);
         var4.append(".");
         var4.append("ModuleDescriptor");
         Class var14 = var10.loadClass(var4.toString());
         Field var11 = var14.getDeclaredField("MODULE_ID");
         Field var15 = var14.getDeclaredField("MODULE_VERSION");
         if (!Objects.equal(var11.get(null), var1)) {
            String var16 = String.valueOf(var11.get(null));
            var2 = String.valueOf(var16).length();
            int var3 = String.valueOf(var1).length();
            StringBuilder var12 = new StringBuilder(var2 + 51 + var3);
            var12.append("Module descriptor id '");
            var12.append(var16);
            var12.append("' didn't match expected id '");
            var12.append(var1);
            var12.append("'");
            Log.e("DynamiteModule", var12.toString());
            return 0;
         }

         return var15.getInt(null);
      } catch (ClassNotFoundException var5) {
         StringBuilder var9 = new StringBuilder(String.valueOf(var1).length() + 45);
         var9.append("Local module descriptor class for ");
         var9.append(var1);
         var9.append(" not found.");
         Log.w("DynamiteModule", var9.toString());
      } catch (Exception var6) {
         String var7 = String.valueOf(var6.getMessage());
         String var8;
         if (var7.length() != 0) {
            var8 = "Failed to load module descriptor class: ".concat(var7);
         } else {
            var8 = new String("Failed to load module descriptor class: ");
         }

         Log.e("DynamiteModule", var8);
      }

      return 0;
   }

   public static int getRemoteVersion(Context var0, String var1) {
      return zza(var0, var1, false);
   }

   public static DynamiteModule load(Context param0, DynamiteModule.VersionPolicy param1, String param2) throws DynamiteModule.LoadingException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: ldc com/google/android/gms/dynamite/DynamiteModule
      // 002: astore 10
      // 004: getstatic com/google/android/gms/dynamite/DynamiteModule.zzf Ljava/lang/ThreadLocal;
      // 007: astore 14
      // 009: aload 14
      // 00b: invokevirtual java/lang/ThreadLocal.get ()Ljava/lang/Object;
      // 00e: checkcast com/google/android/gms/dynamite/zzn
      // 011: astore 11
      // 013: new com/google/android/gms/dynamite/zzn
      // 016: dup
      // 017: aconst_null
      // 018: invokespecial com/google/android/gms/dynamite/zzn.<init> (Lcom/google/android/gms/dynamite/zzm;)V
      // 01b: astore 12
      // 01d: aload 14
      // 01f: aload 12
      // 021: invokevirtual java/lang/ThreadLocal.set (Ljava/lang/Object;)V
      // 024: getstatic com/google/android/gms/dynamite/DynamiteModule.zzg Ljava/lang/ThreadLocal;
      // 027: astore 15
      // 029: aload 15
      // 02b: invokevirtual java/lang/ThreadLocal.get ()Ljava/lang/Object;
      // 02e: checkcast java/lang/Long
      // 031: invokevirtual java/lang/Long.longValue ()J
      // 034: lstore 8
      // 036: aload 15
      // 038: invokestatic android/os/SystemClock.elapsedRealtime ()J
      // 03b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 03e: invokevirtual java/lang/ThreadLocal.set (Ljava/lang/Object;)V
      // 041: aload 1
      // 042: aload 0
      // 043: aload 2
      // 044: getstatic com/google/android/gms/dynamite/DynamiteModule.zzh Lcom/google/android/gms/dynamite/DynamiteModule$VersionPolicy$IVersions;
      // 047: invokeinterface com/google/android/gms/dynamite/DynamiteModule$VersionPolicy.selectModule (Landroid/content/Context;Ljava/lang/String;Lcom/google/android/gms/dynamite/DynamiteModule$VersionPolicy$IVersions;)Lcom/google/android/gms/dynamite/DynamiteModule$VersionPolicy$SelectionResult; 4
      // 04c: astore 13
      // 04e: aload 13
      // 050: getfield com/google/android/gms/dynamite/DynamiteModule$VersionPolicy$SelectionResult.localVersion I
      // 053: istore 6
      // 055: aload 13
      // 057: getfield com/google/android/gms/dynamite/DynamiteModule$VersionPolicy$SelectionResult.remoteVersion I
      // 05a: istore 3
      // 05b: aload 2
      // 05c: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 05f: invokevirtual java/lang/String.length ()I
      // 062: istore 4
      // 064: aload 2
      // 065: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 068: invokevirtual java/lang/String.length ()I
      // 06b: istore 5
      // 06d: new java/lang/StringBuilder
      // 070: astore 16
      // 072: aload 16
      // 074: iload 4
      // 076: bipush 68
      // 078: iadd
      // 079: iload 5
      // 07b: iadd
      // 07c: invokespecial java/lang/StringBuilder.<init> (I)V
      // 07f: aload 16
      // 081: ldc_w "Considering local module "
      // 084: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 087: pop
      // 088: aload 16
      // 08a: aload 2
      // 08b: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 08e: pop
      // 08f: aload 16
      // 091: ldc_w ":"
      // 094: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 097: pop
      // 098: aload 16
      // 09a: iload 6
      // 09c: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 09f: pop
      // 0a0: aload 16
      // 0a2: ldc_w " and remote module "
      // 0a5: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0a8: pop
      // 0a9: aload 16
      // 0ab: aload 2
      // 0ac: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0af: pop
      // 0b0: aload 16
      // 0b2: ldc_w ":"
      // 0b5: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0b8: pop
      // 0b9: aload 16
      // 0bb: iload 3
      // 0bc: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 0bf: pop
      // 0c0: ldc "DynamiteModule"
      // 0c2: aload 16
      // 0c4: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 0c7: invokestatic android/util/Log.i (Ljava/lang/String;Ljava/lang/String;)I
      // 0ca: pop
      // 0cb: aload 13
      // 0cd: getfield com/google/android/gms/dynamite/DynamiteModule$VersionPolicy$SelectionResult.selection I
      // 0d0: istore 4
      // 0d2: iload 4
      // 0d4: ifeq 4e7
      // 0d7: iload 4
      // 0d9: istore 3
      // 0da: iload 4
      // 0dc: bipush -1
      // 0dd: if_icmpne 0ea
      // 0e0: aload 13
      // 0e2: getfield com/google/android/gms/dynamite/DynamiteModule$VersionPolicy$SelectionResult.localVersion I
      // 0e5: ifeq 4e7
      // 0e8: bipush -1
      // 0e9: istore 3
      // 0ea: iload 3
      // 0eb: bipush 1
      // 0ec: if_icmpne 0f7
      // 0ef: aload 13
      // 0f1: getfield com/google/android/gms/dynamite/DynamiteModule$VersionPolicy$SelectionResult.remoteVersion I
      // 0f4: ifeq 4e7
      // 0f7: iload 3
      // 0f8: bipush -1
      // 0f9: if_icmpne 134
      // 0fc: aload 0
      // 0fd: aload 2
      // 0fe: invokestatic com/google/android/gms/dynamite/DynamiteModule.zzc (Landroid/content/Context;Ljava/lang/String;)Lcom/google/android/gms/dynamite/DynamiteModule;
      // 101: astore 0
      // 102: lload 8
      // 104: lconst_0
      // 105: lcmp
      // 106: ifne 111
      // 109: aload 15
      // 10b: invokevirtual java/lang/ThreadLocal.remove ()V
      // 10e: goto 11b
      // 111: aload 15
      // 113: lload 8
      // 115: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 118: invokevirtual java/lang/ThreadLocal.set (Ljava/lang/Object;)V
      // 11b: aload 12
      // 11d: getfield com/google/android/gms/dynamite/zzn.zza Landroid/database/Cursor;
      // 120: astore 1
      // 121: aload 1
      // 122: ifnull 12b
      // 125: aload 1
      // 126: invokeinterface android/database/Cursor.close ()V 1
      // 12b: aload 14
      // 12d: aload 11
      // 12f: invokevirtual java/lang/ThreadLocal.set (Ljava/lang/Object;)V
      // 132: aload 0
      // 133: areturn
      // 134: iload 3
      // 135: bipush 1
      // 136: if_icmpne 4c0
      // 139: aload 13
      // 13b: getfield com/google/android/gms/dynamite/DynamiteModule$VersionPolicy$SelectionResult.remoteVersion I
      // 13e: istore 3
      // 13f: aload 10
      // 141: monitorenter
      // 142: getstatic com/google/android/gms/dynamite/DynamiteModule.zzb Ljava/lang/Boolean;
      // 145: astore 16
      // 147: aload 10
      // 149: monitorexit
      // 14a: aload 16
      // 14c: ifnull 3ca
      // 14f: aload 16
      // 151: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 154: ifeq 292
      // 157: aload 2
      // 158: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 15b: invokevirtual java/lang/String.length ()I
      // 15e: istore 4
      // 160: new java/lang/StringBuilder
      // 163: astore 16
      // 165: aload 16
      // 167: iload 4
      // 169: bipush 51
      // 16b: iadd
      // 16c: invokespecial java/lang/StringBuilder.<init> (I)V
      // 16f: aload 16
      // 171: ldc_w "Selected remote version of "
      // 174: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 177: pop
      // 178: aload 16
      // 17a: aload 2
      // 17b: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 17e: pop
      // 17f: aload 16
      // 181: ldc_w ", version >= "
      // 184: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 187: pop
      // 188: aload 16
      // 18a: iload 3
      // 18b: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 18e: pop
      // 18f: ldc "DynamiteModule"
      // 191: aload 16
      // 193: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 196: invokestatic android/util/Log.i (Ljava/lang/String;Ljava/lang/String;)I
      // 199: pop
      // 19a: aload 10
      // 19c: monitorenter
      // 19d: getstatic com/google/android/gms/dynamite/DynamiteModule.zzk Lcom/google/android/gms/dynamite/zzr;
      // 1a0: astore 17
      // 1a2: aload 10
      // 1a4: monitorexit
      // 1a5: aload 17
      // 1a7: ifnull 279
      // 1aa: aload 14
      // 1ac: invokevirtual java/lang/ThreadLocal.get ()Ljava/lang/Object;
      // 1af: checkcast com/google/android/gms/dynamite/zzn
      // 1b2: astore 18
      // 1b4: aload 18
      // 1b6: ifnull 268
      // 1b9: aload 18
      // 1bb: getfield com/google/android/gms/dynamite/zzn.zza Landroid/database/Cursor;
      // 1be: ifnull 268
      // 1c1: aload 0
      // 1c2: invokevirtual android/content/Context.getApplicationContext ()Landroid/content/Context;
      // 1c5: astore 16
      // 1c7: aload 18
      // 1c9: getfield com/google/android/gms/dynamite/zzn.zza Landroid/database/Cursor;
      // 1cc: astore 18
      // 1ce: aconst_null
      // 1cf: invokestatic com/google/android/gms/dynamic/ObjectWrapper.wrap (Ljava/lang/Object;)Lcom/google/android/gms/dynamic/IObjectWrapper;
      // 1d2: pop
      // 1d3: aload 10
      // 1d5: monitorenter
      // 1d6: getstatic com/google/android/gms/dynamite/DynamiteModule.zze I
      // 1d9: bipush 2
      // 1da: if_icmplt 1e3
      // 1dd: bipush 1
      // 1de: istore 7
      // 1e0: goto 1e6
      // 1e3: bipush 0
      // 1e4: istore 7
      // 1e6: aload 10
      // 1e8: monitorexit
      // 1e9: iload 7
      // 1eb: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 1ee: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 1f1: ifeq 213
      // 1f4: ldc "DynamiteModule"
      // 1f6: ldc_w "Dynamite loader version >= 2, using loadModule2NoCrashUtils"
      // 1f9: invokestatic android/util/Log.v (Ljava/lang/String;Ljava/lang/String;)I
      // 1fc: pop
      // 1fd: aload 17
      // 1ff: aload 16
      // 201: invokestatic com/google/android/gms/dynamic/ObjectWrapper.wrap (Ljava/lang/Object;)Lcom/google/android/gms/dynamic/IObjectWrapper;
      // 204: aload 2
      // 205: iload 3
      // 206: aload 18
      // 208: invokestatic com/google/android/gms/dynamic/ObjectWrapper.wrap (Ljava/lang/Object;)Lcom/google/android/gms/dynamic/IObjectWrapper;
      // 20b: invokevirtual com/google/android/gms/dynamite/zzr.zzf (Lcom/google/android/gms/dynamic/IObjectWrapper;Ljava/lang/String;ILcom/google/android/gms/dynamic/IObjectWrapper;)Lcom/google/android/gms/dynamic/IObjectWrapper;
      // 20e: astore 10
      // 210: goto 22f
      // 213: ldc "DynamiteModule"
      // 215: ldc_w "Dynamite loader version < 2, falling back to loadModule2"
      // 218: invokestatic android/util/Log.w (Ljava/lang/String;Ljava/lang/String;)I
      // 21b: pop
      // 21c: aload 17
      // 21e: aload 16
      // 220: invokestatic com/google/android/gms/dynamic/ObjectWrapper.wrap (Ljava/lang/Object;)Lcom/google/android/gms/dynamic/IObjectWrapper;
      // 223: aload 2
      // 224: iload 3
      // 225: aload 18
      // 227: invokestatic com/google/android/gms/dynamic/ObjectWrapper.wrap (Ljava/lang/Object;)Lcom/google/android/gms/dynamic/IObjectWrapper;
      // 22a: invokevirtual com/google/android/gms/dynamite/zzr.zze (Lcom/google/android/gms/dynamic/IObjectWrapper;Ljava/lang/String;ILcom/google/android/gms/dynamic/IObjectWrapper;)Lcom/google/android/gms/dynamic/IObjectWrapper;
      // 22d: astore 10
      // 22f: aload 10
      // 231: invokestatic com/google/android/gms/dynamic/ObjectWrapper.unwrap (Lcom/google/android/gms/dynamic/IObjectWrapper;)Ljava/lang/Object;
      // 234: checkcast android/content/Context
      // 237: astore 10
      // 239: aload 10
      // 23b: ifnull 24f
      // 23e: new com/google/android/gms/dynamite/DynamiteModule
      // 241: dup
      // 242: aload 10
      // 244: invokespecial com/google/android/gms/dynamite/DynamiteModule.<init> (Landroid/content/Context;)V
      // 247: astore 10
      // 249: aload 10
      // 24b: astore 0
      // 24c: goto 376
      // 24f: new com/google/android/gms/dynamite/DynamiteModule$LoadingException
      // 252: astore 10
      // 254: aload 10
      // 256: ldc_w "Failed to get module context"
      // 259: aconst_null
      // 25a: invokespecial com/google/android/gms/dynamite/DynamiteModule$LoadingException.<init> (Ljava/lang/String;Lcom/google/android/gms/dynamite/zzp;)V
      // 25d: aload 10
      // 25f: athrow
      // 260: astore 14
      // 262: aload 10
      // 264: monitorexit
      // 265: aload 14
      // 267: athrow
      // 268: new com/google/android/gms/dynamite/DynamiteModule$LoadingException
      // 26b: astore 10
      // 26d: aload 10
      // 26f: ldc_w "No result cursor"
      // 272: aconst_null
      // 273: invokespecial com/google/android/gms/dynamite/DynamiteModule$LoadingException.<init> (Ljava/lang/String;Lcom/google/android/gms/dynamite/zzp;)V
      // 276: aload 10
      // 278: athrow
      // 279: new com/google/android/gms/dynamite/DynamiteModule$LoadingException
      // 27c: astore 10
      // 27e: aload 10
      // 280: ldc_w "DynamiteLoaderV2 was not cached."
      // 283: aconst_null
      // 284: invokespecial com/google/android/gms/dynamite/DynamiteModule$LoadingException.<init> (Ljava/lang/String;Lcom/google/android/gms/dynamite/zzp;)V
      // 287: aload 10
      // 289: athrow
      // 28a: astore 14
      // 28c: aload 10
      // 28e: monitorexit
      // 28f: aload 14
      // 291: athrow
      // 292: aload 2
      // 293: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 296: invokevirtual java/lang/String.length ()I
      // 299: istore 4
      // 29b: new java/lang/StringBuilder
      // 29e: astore 10
      // 2a0: aload 10
      // 2a2: iload 4
      // 2a4: bipush 51
      // 2a6: iadd
      // 2a7: invokespecial java/lang/StringBuilder.<init> (I)V
      // 2aa: aload 10
      // 2ac: ldc_w "Selected remote version of "
      // 2af: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 2b2: pop
      // 2b3: aload 10
      // 2b5: aload 2
      // 2b6: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 2b9: pop
      // 2ba: aload 10
      // 2bc: ldc_w ", version >= "
      // 2bf: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 2c2: pop
      // 2c3: aload 10
      // 2c5: iload 3
      // 2c6: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 2c9: pop
      // 2ca: ldc "DynamiteModule"
      // 2cc: aload 10
      // 2ce: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 2d1: invokestatic android/util/Log.i (Ljava/lang/String;Ljava/lang/String;)I
      // 2d4: pop
      // 2d5: aload 0
      // 2d6: invokestatic com/google/android/gms/dynamite/DynamiteModule.zzf (Landroid/content/Context;)Lcom/google/android/gms/dynamite/zzq;
      // 2d9: astore 16
      // 2db: aload 16
      // 2dd: ifnull 3b9
      // 2e0: aload 16
      // 2e2: invokevirtual com/google/android/gms/dynamite/zzq.zze ()I
      // 2e5: istore 4
      // 2e7: iload 4
      // 2e9: bipush 3
      // 2ea: if_icmplt 325
      // 2ed: aload 14
      // 2ef: invokevirtual java/lang/ThreadLocal.get ()Ljava/lang/Object;
      // 2f2: checkcast com/google/android/gms/dynamite/zzn
      // 2f5: astore 10
      // 2f7: aload 10
      // 2f9: ifnull 314
      // 2fc: aload 16
      // 2fe: aload 0
      // 2ff: invokestatic com/google/android/gms/dynamic/ObjectWrapper.wrap (Ljava/lang/Object;)Lcom/google/android/gms/dynamic/IObjectWrapper;
      // 302: aload 2
      // 303: iload 3
      // 304: aload 10
      // 306: getfield com/google/android/gms/dynamite/zzn.zza Landroid/database/Cursor;
      // 309: invokestatic com/google/android/gms/dynamic/ObjectWrapper.wrap (Ljava/lang/Object;)Lcom/google/android/gms/dynamic/IObjectWrapper;
      // 30c: invokevirtual com/google/android/gms/dynamite/zzq.zzi (Lcom/google/android/gms/dynamic/IObjectWrapper;Ljava/lang/String;ILcom/google/android/gms/dynamic/IObjectWrapper;)Lcom/google/android/gms/dynamic/IObjectWrapper;
      // 30f: astore 10
      // 311: goto 35a
      // 314: new com/google/android/gms/dynamite/DynamiteModule$LoadingException
      // 317: astore 10
      // 319: aload 10
      // 31b: ldc_w "No cached result cursor holder"
      // 31e: aconst_null
      // 31f: invokespecial com/google/android/gms/dynamite/DynamiteModule$LoadingException.<init> (Ljava/lang/String;Lcom/google/android/gms/dynamite/zzp;)V
      // 322: aload 10
      // 324: athrow
      // 325: iload 4
      // 327: bipush 2
      // 328: if_icmpne 344
      // 32b: ldc "DynamiteModule"
      // 32d: ldc_w "IDynamite loader version = 2"
      // 330: invokestatic android/util/Log.w (Ljava/lang/String;Ljava/lang/String;)I
      // 333: pop
      // 334: aload 16
      // 336: aload 0
      // 337: invokestatic com/google/android/gms/dynamic/ObjectWrapper.wrap (Ljava/lang/Object;)Lcom/google/android/gms/dynamic/IObjectWrapper;
      // 33a: aload 2
      // 33b: iload 3
      // 33c: invokevirtual com/google/android/gms/dynamite/zzq.zzj (Lcom/google/android/gms/dynamic/IObjectWrapper;Ljava/lang/String;I)Lcom/google/android/gms/dynamic/IObjectWrapper;
      // 33f: astore 10
      // 341: goto 35a
      // 344: ldc "DynamiteModule"
      // 346: ldc_w "Dynamite loader version < 2, falling back to createModuleContext"
      // 349: invokestatic android/util/Log.w (Ljava/lang/String;Ljava/lang/String;)I
      // 34c: pop
      // 34d: aload 16
      // 34f: aload 0
      // 350: invokestatic com/google/android/gms/dynamic/ObjectWrapper.wrap (Ljava/lang/Object;)Lcom/google/android/gms/dynamic/IObjectWrapper;
      // 353: aload 2
      // 354: iload 3
      // 355: invokevirtual com/google/android/gms/dynamite/zzq.zzh (Lcom/google/android/gms/dynamic/IObjectWrapper;Ljava/lang/String;I)Lcom/google/android/gms/dynamic/IObjectWrapper;
      // 358: astore 10
      // 35a: aload 10
      // 35c: invokestatic com/google/android/gms/dynamic/ObjectWrapper.unwrap (Lcom/google/android/gms/dynamic/IObjectWrapper;)Ljava/lang/Object;
      // 35f: ifnull 3a8
      // 362: new com/google/android/gms/dynamite/DynamiteModule
      // 365: dup
      // 366: aload 10
      // 368: invokestatic com/google/android/gms/dynamic/ObjectWrapper.unwrap (Lcom/google/android/gms/dynamic/IObjectWrapper;)Ljava/lang/Object;
      // 36b: checkcast android/content/Context
      // 36e: invokespecial com/google/android/gms/dynamite/DynamiteModule.<init> (Landroid/content/Context;)V
      // 371: astore 10
      // 373: aload 10
      // 375: astore 0
      // 376: lload 8
      // 378: lconst_0
      // 379: lcmp
      // 37a: ifne 385
      // 37d: aload 15
      // 37f: invokevirtual java/lang/ThreadLocal.remove ()V
      // 382: goto 38f
      // 385: aload 15
      // 387: lload 8
      // 389: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 38c: invokevirtual java/lang/ThreadLocal.set (Ljava/lang/Object;)V
      // 38f: aload 12
      // 391: getfield com/google/android/gms/dynamite/zzn.zza Landroid/database/Cursor;
      // 394: astore 1
      // 395: aload 1
      // 396: ifnull 39f
      // 399: aload 1
      // 39a: invokeinterface android/database/Cursor.close ()V 1
      // 39f: aload 14
      // 3a1: aload 11
      // 3a3: invokevirtual java/lang/ThreadLocal.set (Ljava/lang/Object;)V
      // 3a6: aload 0
      // 3a7: areturn
      // 3a8: new com/google/android/gms/dynamite/DynamiteModule$LoadingException
      // 3ab: astore 10
      // 3ad: aload 10
      // 3af: ldc_w "Failed to load remote module."
      // 3b2: aconst_null
      // 3b3: invokespecial com/google/android/gms/dynamite/DynamiteModule$LoadingException.<init> (Ljava/lang/String;Lcom/google/android/gms/dynamite/zzp;)V
      // 3b6: aload 10
      // 3b8: athrow
      // 3b9: new com/google/android/gms/dynamite/DynamiteModule$LoadingException
      // 3bc: astore 10
      // 3be: aload 10
      // 3c0: ldc_w "Failed to create IDynamiteLoader."
      // 3c3: aconst_null
      // 3c4: invokespecial com/google/android/gms/dynamite/DynamiteModule$LoadingException.<init> (Ljava/lang/String;Lcom/google/android/gms/dynamite/zzp;)V
      // 3c7: aload 10
      // 3c9: athrow
      // 3ca: new com/google/android/gms/dynamite/DynamiteModule$LoadingException
      // 3cd: astore 10
      // 3cf: aload 10
      // 3d1: ldc_w "Failed to determine which loading route to use."
      // 3d4: aconst_null
      // 3d5: invokespecial com/google/android/gms/dynamite/DynamiteModule$LoadingException.<init> (Ljava/lang/String;Lcom/google/android/gms/dynamite/zzp;)V
      // 3d8: aload 10
      // 3da: athrow
      // 3db: astore 14
      // 3dd: aload 10
      // 3df: monitorexit
      // 3e0: aload 14
      // 3e2: athrow
      // 3e3: astore 14
      // 3e5: aload 0
      // 3e6: aload 14
      // 3e8: invokestatic com/google/android/gms/common/util/CrashUtils.addDynamiteErrorToDropBox (Landroid/content/Context;Ljava/lang/Throwable;)Z
      // 3eb: pop
      // 3ec: new com/google/android/gms/dynamite/DynamiteModule$LoadingException
      // 3ef: astore 10
      // 3f1: aload 10
      // 3f3: ldc_w "Failed to load remote module."
      // 3f6: aload 14
      // 3f8: aconst_null
      // 3f9: invokespecial com/google/android/gms/dynamite/DynamiteModule$LoadingException.<init> (Ljava/lang/String;Ljava/lang/Throwable;Lcom/google/android/gms/dynamite/zzp;)V
      // 3fc: aload 10
      // 3fe: athrow
      // 3ff: astore 10
      // 401: aload 10
      // 403: athrow
      // 404: astore 14
      // 406: new com/google/android/gms/dynamite/DynamiteModule$LoadingException
      // 409: astore 10
      // 40b: aload 10
      // 40d: ldc_w "Failed to load remote module."
      // 410: aload 14
      // 412: aconst_null
      // 413: invokespecial com/google/android/gms/dynamite/DynamiteModule$LoadingException.<init> (Ljava/lang/String;Ljava/lang/Throwable;Lcom/google/android/gms/dynamite/zzp;)V
      // 416: aload 10
      // 418: athrow
      // 419: astore 14
      // 41b: aload 14
      // 41d: invokevirtual com/google/android/gms/dynamite/DynamiteModule$LoadingException.getMessage ()Ljava/lang/String;
      // 420: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 423: astore 10
      // 425: aload 10
      // 427: invokevirtual java/lang/String.length ()I
      // 42a: ifeq 43a
      // 42d: ldc_w "Failed to load remote module: "
      // 430: aload 10
      // 432: invokevirtual java/lang/String.concat (Ljava/lang/String;)Ljava/lang/String;
      // 435: astore 10
      // 437: goto 446
      // 43a: new java/lang/String
      // 43d: dup
      // 43e: ldc_w "Failed to load remote module: "
      // 441: invokespecial java/lang/String.<init> (Ljava/lang/String;)V
      // 444: astore 10
      // 446: ldc "DynamiteModule"
      // 448: aload 10
      // 44a: invokestatic android/util/Log.w (Ljava/lang/String;Ljava/lang/String;)I
      // 44d: pop
      // 44e: aload 13
      // 450: getfield com/google/android/gms/dynamite/DynamiteModule$VersionPolicy$SelectionResult.localVersion I
      // 453: istore 3
      // 454: iload 3
      // 455: ifeq 4b0
      // 458: new com/google/android/gms/dynamite/zzo
      // 45b: astore 10
      // 45d: aload 10
      // 45f: iload 3
      // 460: bipush 0
      // 461: invokespecial com/google/android/gms/dynamite/zzo.<init> (II)V
      // 464: aload 1
      // 465: aload 0
      // 466: aload 2
      // 467: aload 10
      // 469: invokeinterface com/google/android/gms/dynamite/DynamiteModule$VersionPolicy.selectModule (Landroid/content/Context;Ljava/lang/String;Lcom/google/android/gms/dynamite/DynamiteModule$VersionPolicy$IVersions;)Lcom/google/android/gms/dynamite/DynamiteModule$VersionPolicy$SelectionResult; 4
      // 46e: getfield com/google/android/gms/dynamite/DynamiteModule$VersionPolicy$SelectionResult.selection I
      // 471: bipush -1
      // 472: if_icmpne 4b0
      // 475: aload 0
      // 476: aload 2
      // 477: invokestatic com/google/android/gms/dynamite/DynamiteModule.zzc (Landroid/content/Context;Ljava/lang/String;)Lcom/google/android/gms/dynamite/DynamiteModule;
      // 47a: astore 0
      // 47b: lload 8
      // 47d: lconst_0
      // 47e: lcmp
      // 47f: ifne 48b
      // 482: getstatic com/google/android/gms/dynamite/DynamiteModule.zzg Ljava/lang/ThreadLocal;
      // 485: invokevirtual java/lang/ThreadLocal.remove ()V
      // 488: goto 496
      // 48b: getstatic com/google/android/gms/dynamite/DynamiteModule.zzg Ljava/lang/ThreadLocal;
      // 48e: lload 8
      // 490: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 493: invokevirtual java/lang/ThreadLocal.set (Ljava/lang/Object;)V
      // 496: aload 12
      // 498: getfield com/google/android/gms/dynamite/zzn.zza Landroid/database/Cursor;
      // 49b: astore 1
      // 49c: aload 1
      // 49d: ifnull 4a6
      // 4a0: aload 1
      // 4a1: invokeinterface android/database/Cursor.close ()V 1
      // 4a6: getstatic com/google/android/gms/dynamite/DynamiteModule.zzf Ljava/lang/ThreadLocal;
      // 4a9: aload 11
      // 4ab: invokevirtual java/lang/ThreadLocal.set (Ljava/lang/Object;)V
      // 4ae: aload 0
      // 4af: areturn
      // 4b0: new com/google/android/gms/dynamite/DynamiteModule$LoadingException
      // 4b3: astore 0
      // 4b4: aload 0
      // 4b5: ldc_w "Remote load failed. No local fallback found."
      // 4b8: aload 14
      // 4ba: aconst_null
      // 4bb: invokespecial com/google/android/gms/dynamite/DynamiteModule$LoadingException.<init> (Ljava/lang/String;Ljava/lang/Throwable;Lcom/google/android/gms/dynamite/zzp;)V
      // 4be: aload 0
      // 4bf: athrow
      // 4c0: new com/google/android/gms/dynamite/DynamiteModule$LoadingException
      // 4c3: astore 0
      // 4c4: new java/lang/StringBuilder
      // 4c7: astore 1
      // 4c8: aload 1
      // 4c9: bipush 47
      // 4cb: invokespecial java/lang/StringBuilder.<init> (I)V
      // 4ce: aload 1
      // 4cf: ldc_w "VersionPolicy returned invalid code:"
      // 4d2: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 4d5: pop
      // 4d6: aload 1
      // 4d7: iload 3
      // 4d8: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 4db: pop
      // 4dc: aload 0
      // 4dd: aload 1
      // 4de: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 4e1: aconst_null
      // 4e2: invokespecial com/google/android/gms/dynamite/DynamiteModule$LoadingException.<init> (Ljava/lang/String;Lcom/google/android/gms/dynamite/zzp;)V
      // 4e5: aload 0
      // 4e6: athrow
      // 4e7: new com/google/android/gms/dynamite/DynamiteModule$LoadingException
      // 4ea: astore 0
      // 4eb: aload 13
      // 4ed: getfield com/google/android/gms/dynamite/DynamiteModule$VersionPolicy$SelectionResult.localVersion I
      // 4f0: istore 4
      // 4f2: aload 13
      // 4f4: getfield com/google/android/gms/dynamite/DynamiteModule$VersionPolicy$SelectionResult.remoteVersion I
      // 4f7: istore 3
      // 4f8: aload 2
      // 4f9: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 4fc: invokevirtual java/lang/String.length ()I
      // 4ff: istore 5
      // 501: new java/lang/StringBuilder
      // 504: astore 1
      // 505: aload 1
      // 506: iload 5
      // 508: bipush 92
      // 50a: iadd
      // 50b: invokespecial java/lang/StringBuilder.<init> (I)V
      // 50e: aload 1
      // 50f: ldc_w "No acceptable module "
      // 512: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 515: pop
      // 516: aload 1
      // 517: aload 2
      // 518: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 51b: pop
      // 51c: aload 1
      // 51d: ldc_w " found. Local version is "
      // 520: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 523: pop
      // 524: aload 1
      // 525: iload 4
      // 527: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 52a: pop
      // 52b: aload 1
      // 52c: ldc_w " and remote version is "
      // 52f: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 532: pop
      // 533: aload 1
      // 534: iload 3
      // 535: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 538: pop
      // 539: aload 1
      // 53a: ldc "."
      // 53c: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 53f: pop
      // 540: aload 0
      // 541: aload 1
      // 542: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 545: aconst_null
      // 546: invokespecial com/google/android/gms/dynamite/DynamiteModule$LoadingException.<init> (Ljava/lang/String;Lcom/google/android/gms/dynamite/zzp;)V
      // 549: aload 0
      // 54a: athrow
      // 54b: astore 0
      // 54c: lload 8
      // 54e: lconst_0
      // 54f: lcmp
      // 550: ifne 55c
      // 553: getstatic com/google/android/gms/dynamite/DynamiteModule.zzg Ljava/lang/ThreadLocal;
      // 556: invokevirtual java/lang/ThreadLocal.remove ()V
      // 559: goto 567
      // 55c: getstatic com/google/android/gms/dynamite/DynamiteModule.zzg Ljava/lang/ThreadLocal;
      // 55f: lload 8
      // 561: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 564: invokevirtual java/lang/ThreadLocal.set (Ljava/lang/Object;)V
      // 567: aload 12
      // 569: getfield com/google/android/gms/dynamite/zzn.zza Landroid/database/Cursor;
      // 56c: astore 1
      // 56d: aload 1
      // 56e: ifnull 577
      // 571: aload 1
      // 572: invokeinterface android/database/Cursor.close ()V 1
      // 577: getstatic com/google/android/gms/dynamite/DynamiteModule.zzf Ljava/lang/ThreadLocal;
      // 57a: aload 11
      // 57c: invokevirtual java/lang/ThreadLocal.set (Ljava/lang/Object;)V
      // 57f: aload 0
      // 580: athrow
   }

   public static int zza(Context param0, String param1, boolean param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: ldc com/google/android/gms/dynamite/DynamiteModule
      // 002: astore 11
      // 004: aload 11
      // 006: monitorenter
      // 007: getstatic com/google/android/gms/dynamite/DynamiteModule.zzb Ljava/lang/Boolean;
      // 00a: astore 10
      // 00c: aconst_null
      // 00d: astore 8
      // 00f: aconst_null
      // 010: astore 9
      // 012: aconst_null
      // 013: astore 7
      // 015: aload 10
      // 017: astore 6
      // 019: aload 10
      // 01b: ifnonnull 188
      // 01e: aload 0
      // 01f: invokevirtual android/content/Context.getApplicationContext ()Landroid/content/Context;
      // 022: invokevirtual android/content/Context.getClassLoader ()Ljava/lang/ClassLoader;
      // 025: ldc com/google/android/gms/dynamite/DynamiteModule$DynamiteLoaderClassLoader
      // 027: invokevirtual java/lang/Class.getName ()Ljava/lang/String;
      // 02a: invokevirtual java/lang/ClassLoader.loadClass (Ljava/lang/String;)Ljava/lang/Class;
      // 02d: ldc_w "sClassLoader"
      // 030: invokevirtual java/lang/Class.getDeclaredField (Ljava/lang/String;)Ljava/lang/reflect/Field;
      // 033: astore 12
      // 035: aload 12
      // 037: invokevirtual java/lang/reflect/Field.getDeclaringClass ()Ljava/lang/Class;
      // 03a: astore 10
      // 03c: aload 10
      // 03e: monitorenter
      // 03f: aload 12
      // 041: aconst_null
      // 042: invokevirtual java/lang/reflect/Field.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 045: checkcast java/lang/ClassLoader
      // 048: astore 6
      // 04a: aload 6
      // 04c: ifnull 06c
      // 04f: aload 6
      // 051: invokestatic java/lang/ClassLoader.getSystemClassLoader ()Ljava/lang/ClassLoader;
      // 054: if_acmpne 05f
      // 057: getstatic java/lang/Boolean.FALSE Ljava/lang/Boolean;
      // 05a: astore 6
      // 05c: goto 12d
      // 05f: aload 6
      // 061: invokestatic com/google/android/gms/dynamite/DynamiteModule.zzd (Ljava/lang/ClassLoader;)V
      // 064: getstatic java/lang/Boolean.TRUE Ljava/lang/Boolean;
      // 067: astore 6
      // 069: goto 12d
      // 06c: getstatic com/google/android/gms/dynamite/DynamiteModule.zzd Z
      // 06f: ifne 11f
      // 072: getstatic java/lang/Boolean.TRUE Ljava/lang/Boolean;
      // 075: aconst_null
      // 076: invokevirtual java/lang/Boolean.equals (Ljava/lang/Object;)Z
      // 079: istore 5
      // 07b: iload 5
      // 07d: ifeq 083
      // 080: goto 11f
      // 083: aload 0
      // 084: aload 1
      // 085: iload 2
      // 086: invokestatic com/google/android/gms/dynamite/DynamiteModule.zzb (Landroid/content/Context;Ljava/lang/String;Z)I
      // 089: istore 3
      // 08a: getstatic com/google/android/gms/dynamite/DynamiteModule.zzc Ljava/lang/String;
      // 08d: astore 6
      // 08f: aload 6
      // 091: ifnull 104
      // 094: aload 6
      // 096: invokevirtual java/lang/String.isEmpty ()Z
      // 099: ifeq 09f
      // 09c: goto 104
      // 09f: invokestatic com/google/android/gms/dynamite/zzb.zza ()Ljava/lang/ClassLoader;
      // 0a2: astore 6
      // 0a4: aload 6
      // 0a6: ifnull 0ac
      // 0a9: goto 0e9
      // 0ac: getstatic android/os/Build$VERSION.SDK_INT I
      // 0af: bipush 29
      // 0b1: if_icmplt 0d0
      // 0b4: getstatic com/google/android/gms/dynamite/DynamiteModule.zzc Ljava/lang/String;
      // 0b7: astore 6
      // 0b9: aload 6
      // 0bb: invokestatic com/google/android/gms/common/internal/Preconditions.checkNotNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 0be: pop
      // 0bf: new dalvik/system/DelegateLastClassLoader
      // 0c2: dup
      // 0c3: aload 6
      // 0c5: invokestatic java/lang/ClassLoader.getSystemClassLoader ()Ljava/lang/ClassLoader;
      // 0c8: invokespecial dalvik/system/DelegateLastClassLoader.<init> (Ljava/lang/String;Ljava/lang/ClassLoader;)V
      // 0cb: astore 6
      // 0cd: goto 0e9
      // 0d0: getstatic com/google/android/gms/dynamite/DynamiteModule.zzc Ljava/lang/String;
      // 0d3: astore 6
      // 0d5: aload 6
      // 0d7: invokestatic com/google/android/gms/common/internal/Preconditions.checkNotNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 0da: pop
      // 0db: new com/google/android/gms/dynamite/zzc
      // 0de: dup
      // 0df: aload 6
      // 0e1: invokestatic java/lang/ClassLoader.getSystemClassLoader ()Ljava/lang/ClassLoader;
      // 0e4: invokespecial com/google/android/gms/dynamite/zzc.<init> (Ljava/lang/String;Ljava/lang/ClassLoader;)V
      // 0e7: astore 6
      // 0e9: aload 6
      // 0eb: invokestatic com/google/android/gms/dynamite/DynamiteModule.zzd (Ljava/lang/ClassLoader;)V
      // 0ee: aload 12
      // 0f0: aconst_null
      // 0f1: aload 6
      // 0f3: invokevirtual java/lang/reflect/Field.set (Ljava/lang/Object;Ljava/lang/Object;)V
      // 0f6: getstatic java/lang/Boolean.TRUE Ljava/lang/Boolean;
      // 0f9: putstatic com/google/android/gms/dynamite/DynamiteModule.zzb Ljava/lang/Boolean;
      // 0fc: aload 10
      // 0fe: monitorexit
      // 0ff: aload 11
      // 101: monitorexit
      // 102: iload 3
      // 103: ireturn
      // 104: aload 10
      // 106: monitorexit
      // 107: aload 11
      // 109: monitorexit
      // 10a: iload 3
      // 10b: ireturn
      // 10c: astore 6
      // 10e: aload 12
      // 110: aconst_null
      // 111: invokestatic java/lang/ClassLoader.getSystemClassLoader ()Ljava/lang/ClassLoader;
      // 114: invokevirtual java/lang/reflect/Field.set (Ljava/lang/Object;Ljava/lang/Object;)V
      // 117: getstatic java/lang/Boolean.FALSE Ljava/lang/Boolean;
      // 11a: astore 6
      // 11c: goto 12d
      // 11f: aload 12
      // 121: aconst_null
      // 122: invokestatic java/lang/ClassLoader.getSystemClassLoader ()Ljava/lang/ClassLoader;
      // 125: invokevirtual java/lang/reflect/Field.set (Ljava/lang/Object;Ljava/lang/Object;)V
      // 128: getstatic java/lang/Boolean.FALSE Ljava/lang/Boolean;
      // 12b: astore 6
      // 12d: aload 10
      // 12f: monitorexit
      // 130: goto 183
      // 133: astore 6
      // 135: aload 10
      // 137: monitorexit
      // 138: aload 6
      // 13a: athrow
      // 13b: astore 6
      // 13d: goto 147
      // 140: astore 6
      // 142: goto 147
      // 145: astore 6
      // 147: aload 6
      // 149: invokevirtual java/lang/Object.toString ()Ljava/lang/String;
      // 14c: astore 10
      // 14e: aload 10
      // 150: invokevirtual java/lang/String.length ()I
      // 153: istore 3
      // 154: new java/lang/StringBuilder
      // 157: astore 6
      // 159: aload 6
      // 15b: iload 3
      // 15c: bipush 30
      // 15e: iadd
      // 15f: invokespecial java/lang/StringBuilder.<init> (I)V
      // 162: aload 6
      // 164: ldc_w "Failed to load module via V2: "
      // 167: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 16a: pop
      // 16b: aload 6
      // 16d: aload 10
      // 16f: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 172: pop
      // 173: ldc "DynamiteModule"
      // 175: aload 6
      // 177: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 17a: invokestatic android/util/Log.w (Ljava/lang/String;Ljava/lang/String;)I
      // 17d: pop
      // 17e: getstatic java/lang/Boolean.FALSE Ljava/lang/Boolean;
      // 181: astore 6
      // 183: aload 6
      // 185: putstatic com/google/android/gms/dynamite/DynamiteModule.zzb Ljava/lang/Boolean;
      // 188: aload 11
      // 18a: monitorexit
      // 18b: aload 6
      // 18d: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 190: istore 5
      // 192: bipush 0
      // 193: istore 4
      // 195: iload 5
      // 197: ifeq 1d2
      // 19a: aload 0
      // 19b: aload 1
      // 19c: iload 2
      // 19d: invokestatic com/google/android/gms/dynamite/DynamiteModule.zzb (Landroid/content/Context;Ljava/lang/String;Z)I
      // 1a0: istore 3
      // 1a1: iload 3
      // 1a2: ireturn
      // 1a3: astore 1
      // 1a4: aload 1
      // 1a5: invokevirtual com/google/android/gms/dynamite/DynamiteModule$LoadingException.getMessage ()Ljava/lang/String;
      // 1a8: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 1ab: astore 1
      // 1ac: aload 1
      // 1ad: invokevirtual java/lang/String.length ()I
      // 1b0: ifeq 1be
      // 1b3: ldc_w "Failed to retrieve remote module version: "
      // 1b6: aload 1
      // 1b7: invokevirtual java/lang/String.concat (Ljava/lang/String;)Ljava/lang/String;
      // 1ba: astore 1
      // 1bb: goto 1c9
      // 1be: new java/lang/String
      // 1c1: dup
      // 1c2: ldc_w "Failed to retrieve remote module version: "
      // 1c5: invokespecial java/lang/String.<init> (Ljava/lang/String;)V
      // 1c8: astore 1
      // 1c9: ldc "DynamiteModule"
      // 1cb: aload 1
      // 1cc: invokestatic android/util/Log.w (Ljava/lang/String;Ljava/lang/String;)I
      // 1cf: pop
      // 1d0: bipush 0
      // 1d1: ireturn
      // 1d2: aload 0
      // 1d3: invokestatic com/google/android/gms/dynamite/DynamiteModule.zzf (Landroid/content/Context;)Lcom/google/android/gms/dynamite/zzq;
      // 1d6: astore 10
      // 1d8: aload 10
      // 1da: ifnonnull 1e3
      // 1dd: iload 4
      // 1df: istore 3
      // 1e0: goto 350
      // 1e3: aload 9
      // 1e5: astore 6
      // 1e7: aload 10
      // 1e9: invokevirtual com/google/android/gms/dynamite/zzq.zze ()I
      // 1ec: istore 3
      // 1ed: iload 3
      // 1ee: bipush 3
      // 1ef: if_icmplt 2aa
      // 1f2: aload 9
      // 1f4: astore 6
      // 1f6: getstatic com/google/android/gms/dynamite/DynamiteModule.zzf Ljava/lang/ThreadLocal;
      // 1f9: invokevirtual java/lang/ThreadLocal.get ()Ljava/lang/Object;
      // 1fc: checkcast com/google/android/gms/dynamite/zzn
      // 1ff: astore 11
      // 201: aload 11
      // 203: ifnull 226
      // 206: aload 9
      // 208: astore 6
      // 20a: aload 11
      // 20c: getfield com/google/android/gms/dynamite/zzn.zza Landroid/database/Cursor;
      // 20f: astore 11
      // 211: aload 11
      // 213: ifnull 226
      // 216: aload 9
      // 218: astore 6
      // 21a: aload 11
      // 21c: bipush 0
      // 21d: invokeinterface android/database/Cursor.getInt (I)I 2
      // 222: istore 3
      // 223: goto 350
      // 226: aload 9
      // 228: astore 6
      // 22a: aload 10
      // 22c: aload 0
      // 22d: invokestatic com/google/android/gms/dynamic/ObjectWrapper.wrap (Ljava/lang/Object;)Lcom/google/android/gms/dynamic/IObjectWrapper;
      // 230: aload 1
      // 231: iload 2
      // 232: getstatic com/google/android/gms/dynamite/DynamiteModule.zzg Ljava/lang/ThreadLocal;
      // 235: invokevirtual java/lang/ThreadLocal.get ()Ljava/lang/Object;
      // 238: checkcast java/lang/Long
      // 23b: invokevirtual java/lang/Long.longValue ()J
      // 23e: invokevirtual com/google/android/gms/dynamite/zzq.zzk (Lcom/google/android/gms/dynamic/IObjectWrapper;Ljava/lang/String;ZJ)Lcom/google/android/gms/dynamic/IObjectWrapper;
      // 241: invokestatic com/google/android/gms/dynamic/ObjectWrapper.unwrap (Lcom/google/android/gms/dynamic/IObjectWrapper;)Ljava/lang/Object;
      // 244: checkcast android/database/Cursor
      // 247: astore 1
      // 248: aload 1
      // 249: ifnull 280
      // 24c: aload 1
      // 24d: invokeinterface android/database/Cursor.moveToFirst ()Z 1
      // 252: ifne 258
      // 255: goto 280
      // 258: aload 1
      // 259: bipush 0
      // 25a: invokeinterface android/database/Cursor.getInt (I)I 2
      // 25f: istore 3
      // 260: iload 3
      // 261: ifle 273
      // 264: aload 1
      // 265: invokestatic com/google/android/gms/dynamite/DynamiteModule.zze (Landroid/database/Cursor;)Z
      // 268: istore 2
      // 269: iload 2
      // 26a: ifeq 273
      // 26d: aload 7
      // 26f: astore 1
      // 270: goto 273
      // 273: aload 1
      // 274: ifnull 27d
      // 277: aload 1
      // 278: invokeinterface android/database/Cursor.close ()V 1
      // 27d: goto 350
      // 280: ldc "DynamiteModule"
      // 282: ldc_w "Failed to retrieve remote module version."
      // 285: invokestatic android/util/Log.w (Ljava/lang/String;Ljava/lang/String;)I
      // 288: pop
      // 289: iload 4
      // 28b: istore 3
      // 28c: aload 1
      // 28d: ifnull 350
      // 290: aload 1
      // 291: invokeinterface android/database/Cursor.close ()V 1
      // 296: iload 4
      // 298: istore 3
      // 299: goto 350
      // 29c: astore 6
      // 29e: goto 357
      // 2a1: astore 6
      // 2a3: aload 6
      // 2a5: astore 7
      // 2a7: goto 2fe
      // 2aa: iload 3
      // 2ab: bipush 2
      // 2ac: if_icmpne 2cf
      // 2af: aload 9
      // 2b1: astore 6
      // 2b3: ldc "DynamiteModule"
      // 2b5: ldc_w "IDynamite loader version = 2, no high precision latency measurement."
      // 2b8: invokestatic android/util/Log.w (Ljava/lang/String;Ljava/lang/String;)I
      // 2bb: pop
      // 2bc: aload 9
      // 2be: astore 6
      // 2c0: aload 10
      // 2c2: aload 0
      // 2c3: invokestatic com/google/android/gms/dynamic/ObjectWrapper.wrap (Ljava/lang/Object;)Lcom/google/android/gms/dynamic/IObjectWrapper;
      // 2c6: aload 1
      // 2c7: iload 2
      // 2c8: invokevirtual com/google/android/gms/dynamite/zzq.zzg (Lcom/google/android/gms/dynamic/IObjectWrapper;Ljava/lang/String;Z)I
      // 2cb: istore 3
      // 2cc: goto 350
      // 2cf: aload 9
      // 2d1: astore 6
      // 2d3: ldc "DynamiteModule"
      // 2d5: ldc_w "IDynamite loader version < 2, falling back to getModuleVersion2"
      // 2d8: invokestatic android/util/Log.w (Ljava/lang/String;Ljava/lang/String;)I
      // 2db: pop
      // 2dc: aload 9
      // 2de: astore 6
      // 2e0: aload 10
      // 2e2: aload 0
      // 2e3: invokestatic com/google/android/gms/dynamic/ObjectWrapper.wrap (Ljava/lang/Object;)Lcom/google/android/gms/dynamic/IObjectWrapper;
      // 2e6: aload 1
      // 2e7: iload 2
      // 2e8: invokevirtual com/google/android/gms/dynamite/zzq.zzf (Lcom/google/android/gms/dynamic/IObjectWrapper;Ljava/lang/String;Z)I
      // 2eb: istore 3
      // 2ec: goto 350
      // 2ef: aload 6
      // 2f1: astore 1
      // 2f2: aload 7
      // 2f4: astore 6
      // 2f6: goto 357
      // 2f9: astore 7
      // 2fb: aload 8
      // 2fd: astore 1
      // 2fe: aload 1
      // 2ff: astore 6
      // 301: aload 7
      // 303: invokevirtual android/os/RemoteException.getMessage ()Ljava/lang/String;
      // 306: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 309: astore 7
      // 30b: aload 1
      // 30c: astore 6
      // 30e: aload 7
      // 310: invokevirtual java/lang/String.length ()I
      // 313: ifeq 326
      // 316: aload 1
      // 317: astore 6
      // 319: ldc_w "Failed to retrieve remote module version: "
      // 31c: aload 7
      // 31e: invokevirtual java/lang/String.concat (Ljava/lang/String;)Ljava/lang/String;
      // 321: astore 7
      // 323: goto 335
      // 326: aload 1
      // 327: astore 6
      // 329: new java/lang/String
      // 32c: dup
      // 32d: ldc_w "Failed to retrieve remote module version: "
      // 330: invokespecial java/lang/String.<init> (Ljava/lang/String;)V
      // 333: astore 7
      // 335: aload 1
      // 336: astore 6
      // 338: ldc "DynamiteModule"
      // 33a: aload 7
      // 33c: invokestatic android/util/Log.w (Ljava/lang/String;Ljava/lang/String;)I
      // 33f: pop
      // 340: iload 4
      // 342: istore 3
      // 343: aload 1
      // 344: ifnull 350
      // 347: aload 1
      // 348: invokeinterface android/database/Cursor.close ()V 1
      // 34d: iload 4
      // 34f: istore 3
      // 350: iload 3
      // 351: ireturn
      // 352: astore 7
      // 354: goto 2ef
      // 357: aload 1
      // 358: ifnull 361
      // 35b: aload 1
      // 35c: invokeinterface android/database/Cursor.close ()V 1
      // 361: aload 6
      // 363: athrow
      // 364: astore 1
      // 365: aload 11
      // 367: monitorexit
      // 368: aload 1
      // 369: athrow
      // 36a: astore 1
      // 36b: aload 0
      // 36c: aload 1
      // 36d: invokestatic com/google/android/gms/common/util/CrashUtils.addDynamiteErrorToDropBox (Landroid/content/Context;Ljava/lang/Throwable;)Z
      // 370: pop
      // 371: aload 1
      // 372: athrow
      // 373: astore 6
      // 375: goto 064
   }

   private static int zzb(Context param0, String param1, boolean param2) throws DynamiteModule.LoadingException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aconst_null
      // 001: astore 9
      // 003: getstatic com/google/android/gms/dynamite/DynamiteModule.zzg Ljava/lang/ThreadLocal;
      // 006: invokevirtual java/lang/ThreadLocal.get ()Ljava/lang/Object;
      // 009: checkcast java/lang/Long
      // 00c: invokevirtual java/lang/Long.longValue ()J
      // 00f: lstore 7
      // 011: aload 0
      // 012: invokevirtual android/content/Context.getContentResolver ()Landroid/content/ContentResolver;
      // 015: astore 10
      // 017: ldc_w "api_force_staging"
      // 01a: astore 0
      // 01b: bipush 1
      // 01c: istore 6
      // 01e: bipush 1
      // 01f: iload 2
      // 020: if_icmpeq 027
      // 023: ldc_w "api"
      // 026: astore 0
      // 027: new android/net/Uri$Builder
      // 02a: astore 11
      // 02c: aload 11
      // 02e: invokespecial android/net/Uri$Builder.<init> ()V
      // 031: aload 10
      // 033: aload 11
      // 035: ldc_w "content"
      // 038: invokevirtual android/net/Uri$Builder.scheme (Ljava/lang/String;)Landroid/net/Uri$Builder;
      // 03b: ldc_w "com.google.android.gms.chimera"
      // 03e: invokevirtual android/net/Uri$Builder.authority (Ljava/lang/String;)Landroid/net/Uri$Builder;
      // 041: aload 0
      // 042: invokevirtual android/net/Uri$Builder.path (Ljava/lang/String;)Landroid/net/Uri$Builder;
      // 045: aload 1
      // 046: invokevirtual android/net/Uri$Builder.appendPath (Ljava/lang/String;)Landroid/net/Uri$Builder;
      // 049: ldc_w "requestStartTime"
      // 04c: lload 7
      // 04e: invokestatic java/lang/String.valueOf (J)Ljava/lang/String;
      // 051: invokevirtual android/net/Uri$Builder.appendQueryParameter (Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;
      // 054: invokevirtual android/net/Uri$Builder.build ()Landroid/net/Uri;
      // 057: aconst_null
      // 058: aconst_null
      // 059: aconst_null
      // 05a: aconst_null
      // 05b: invokevirtual android/content/ContentResolver.query (Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;
      // 05e: astore 10
      // 060: aload 10
      // 062: ifnull 155
      // 065: aload 10
      // 067: astore 9
      // 069: aload 10
      // 06b: astore 0
      // 06c: aload 10
      // 06e: invokeinterface android/database/Cursor.moveToFirst ()Z 1
      // 073: ifeq 155
      // 076: bipush 0
      // 077: istore 5
      // 079: bipush 0
      // 07a: istore 2
      // 07b: aload 10
      // 07d: astore 9
      // 07f: aload 10
      // 081: astore 0
      // 082: aload 10
      // 084: bipush 0
      // 085: invokeinterface android/database/Cursor.getInt (I)I 2
      // 08a: istore 3
      // 08b: aload 10
      // 08d: astore 1
      // 08e: iload 3
      // 08f: ifle 120
      // 092: ldc com/google/android/gms/dynamite/DynamiteModule
      // 094: astore 1
      // 095: aload 10
      // 097: astore 9
      // 099: aload 10
      // 09b: astore 0
      // 09c: aload 1
      // 09d: monitorenter
      // 09e: aload 10
      // 0a0: bipush 2
      // 0a1: invokeinterface android/database/Cursor.getString (I)Ljava/lang/String; 2
      // 0a6: putstatic com/google/android/gms/dynamite/DynamiteModule.zzc Ljava/lang/String;
      // 0a9: aload 10
      // 0ab: ldc_w "loaderVersion"
      // 0ae: invokeinterface android/database/Cursor.getColumnIndex (Ljava/lang/String;)I 2
      // 0b3: istore 4
      // 0b5: iload 4
      // 0b7: iflt 0c6
      // 0ba: aload 10
      // 0bc: iload 4
      // 0be: invokeinterface android/database/Cursor.getInt (I)I 2
      // 0c3: putstatic com/google/android/gms/dynamite/DynamiteModule.zze I
      // 0c6: aload 10
      // 0c8: ldc_w "disableStandaloneDynamiteLoader"
      // 0cb: invokeinterface android/database/Cursor.getColumnIndex (Ljava/lang/String;)I 2
      // 0d0: istore 4
      // 0d2: iload 4
      // 0d4: iflt 0ef
      // 0d7: aload 10
      // 0d9: iload 4
      // 0db: invokeinterface android/database/Cursor.getInt (I)I 2
      // 0e0: ifeq 0e9
      // 0e3: iload 6
      // 0e5: istore 2
      // 0e6: goto 0eb
      // 0e9: bipush 0
      // 0ea: istore 2
      // 0eb: iload 2
      // 0ec: putstatic com/google/android/gms/dynamite/DynamiteModule.zzd Z
      // 0ef: aload 1
      // 0f0: monitorexit
      // 0f1: aload 10
      // 0f3: astore 9
      // 0f5: aload 10
      // 0f7: astore 0
      // 0f8: aload 10
      // 0fa: invokestatic com/google/android/gms/dynamite/DynamiteModule.zze (Landroid/database/Cursor;)Z
      // 0fd: istore 6
      // 0ff: aload 10
      // 101: astore 1
      // 102: iload 2
      // 103: istore 5
      // 105: iload 6
      // 107: ifeq 120
      // 10a: aconst_null
      // 10b: astore 1
      // 10c: iload 2
      // 10d: istore 5
      // 10f: goto 120
      // 112: astore 11
      // 114: aload 1
      // 115: monitorexit
      // 116: aload 10
      // 118: astore 9
      // 11a: aload 10
      // 11c: astore 0
      // 11d: aload 11
      // 11f: athrow
      // 120: iload 5
      // 122: ifne 131
      // 125: aload 1
      // 126: ifnull 12f
      // 129: aload 1
      // 12a: invokeinterface android/database/Cursor.close ()V 1
      // 12f: iload 3
      // 130: ireturn
      // 131: aload 1
      // 132: astore 9
      // 134: aload 1
      // 135: astore 0
      // 136: new com/google/android/gms/dynamite/DynamiteModule$LoadingException
      // 139: astore 10
      // 13b: aload 1
      // 13c: astore 9
      // 13e: aload 1
      // 13f: astore 0
      // 140: aload 10
      // 142: ldc_w "forcing fallback to container DynamiteLoader impl"
      // 145: aconst_null
      // 146: invokespecial com/google/android/gms/dynamite/DynamiteModule$LoadingException.<init> (Ljava/lang/String;Lcom/google/android/gms/dynamite/zzp;)V
      // 149: aload 1
      // 14a: astore 9
      // 14c: aload 1
      // 14d: astore 0
      // 14e: aload 10
      // 150: athrow
      // 151: astore 1
      // 152: goto 193
      // 155: aload 10
      // 157: astore 9
      // 159: aload 10
      // 15b: astore 0
      // 15c: ldc "DynamiteModule"
      // 15e: ldc_w "Failed to retrieve remote module version."
      // 161: invokestatic android/util/Log.w (Ljava/lang/String;Ljava/lang/String;)I
      // 164: pop
      // 165: aload 10
      // 167: astore 9
      // 169: aload 10
      // 16b: astore 0
      // 16c: new com/google/android/gms/dynamite/DynamiteModule$LoadingException
      // 16f: astore 1
      // 170: aload 10
      // 172: astore 9
      // 174: aload 10
      // 176: astore 0
      // 177: aload 1
      // 178: ldc_w "Failed to connect to dynamite module ContentResolver."
      // 17b: aconst_null
      // 17c: invokespecial com/google/android/gms/dynamite/DynamiteModule$LoadingException.<init> (Ljava/lang/String;Lcom/google/android/gms/dynamite/zzp;)V
      // 17f: aload 10
      // 181: astore 9
      // 183: aload 10
      // 185: astore 0
      // 186: aload 1
      // 187: athrow
      // 188: astore 1
      // 189: aload 9
      // 18b: astore 0
      // 18c: goto 1be
      // 18f: astore 1
      // 190: aconst_null
      // 191: astore 9
      // 193: aload 9
      // 195: astore 0
      // 196: aload 1
      // 197: instanceof com/google/android/gms/dynamite/DynamiteModule$LoadingException
      // 19a: ifeq 1a2
      // 19d: aload 9
      // 19f: astore 0
      // 1a0: aload 1
      // 1a1: athrow
      // 1a2: aload 9
      // 1a4: astore 0
      // 1a5: new com/google/android/gms/dynamite/DynamiteModule$LoadingException
      // 1a8: astore 10
      // 1aa: aload 9
      // 1ac: astore 0
      // 1ad: aload 10
      // 1af: ldc_w "V2 version check failed"
      // 1b2: aload 1
      // 1b3: aconst_null
      // 1b4: invokespecial com/google/android/gms/dynamite/DynamiteModule$LoadingException.<init> (Ljava/lang/String;Ljava/lang/Throwable;Lcom/google/android/gms/dynamite/zzp;)V
      // 1b7: aload 9
      // 1b9: astore 0
      // 1ba: aload 10
      // 1bc: athrow
      // 1bd: astore 1
      // 1be: aload 0
      // 1bf: ifnull 1c8
      // 1c2: aload 0
      // 1c3: invokeinterface android/database/Cursor.close ()V 1
      // 1c8: aload 1
      // 1c9: athrow
   }

   private static DynamiteModule zzc(Context var0, String var1) {
      var1 = String.valueOf(var1);
      if (var1.length() != 0) {
         var1 = "Selected local version of ".concat(var1);
      } else {
         var1 = new String("Selected local version of ");
      }

      Log.i("DynamiteModule", var1);
      return new DynamiteModule(var0.getApplicationContext());
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private static void zzd(ClassLoader var0) throws DynamiteModule.LoadingException {
      ClassNotFoundException var28;
      label98: {
         label99: {
            label100: {
               label101: {
                  label88: {
                     try {
                        var22 = (IBinder)var0.loadClass("com.google.android.gms.dynamiteloader.DynamiteLoaderV2").getConstructor().newInstance();
                     } catch (ClassNotFoundException var17) {
                        var28 = var17;
                        boolean var32 = false;
                        break label98;
                     } catch (IllegalAccessException var18) {
                        var27 = var18;
                        boolean var31 = false;
                        break label99;
                     } catch (InstantiationException var19) {
                        var26 = var19;
                        boolean var30 = false;
                        break label100;
                     } catch (InvocationTargetException var20) {
                        var25 = var20;
                        boolean var29 = false;
                        break label101;
                     } catch (NoSuchMethodException var21) {
                        var10000 = var21;
                        boolean var10001 = false;
                        break label88;
                     }

                     zzr var23;
                     if (var22 == null) {
                        var23 = null;
                     } else {
                        label75: {
                           try {
                              IInterface var1 = var22.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoaderV2");
                              if (var1 instanceof zzr) {
                                 var23 = (zzr)var1;
                                 break label75;
                              }
                           } catch (ClassNotFoundException var12) {
                              var28 = var12;
                              boolean var37 = false;
                              break label98;
                           } catch (IllegalAccessException var13) {
                              var27 = var13;
                              boolean var36 = false;
                              break label99;
                           } catch (InstantiationException var14) {
                              var26 = var14;
                              boolean var35 = false;
                              break label100;
                           } catch (InvocationTargetException var15) {
                              var25 = var15;
                              boolean var34 = false;
                              break label101;
                           } catch (NoSuchMethodException var16) {
                              var10000 = var16;
                              boolean var33 = false;
                              break label88;
                           }

                           try {
                              var23 = new zzr(var22);
                           } catch (ClassNotFoundException var7) {
                              var28 = var7;
                              boolean var42 = false;
                              break label98;
                           } catch (IllegalAccessException var8) {
                              var27 = var8;
                              boolean var41 = false;
                              break label99;
                           } catch (InstantiationException var9) {
                              var26 = var9;
                              boolean var40 = false;
                              break label100;
                           } catch (InvocationTargetException var10) {
                              var25 = var10;
                              boolean var39 = false;
                              break label101;
                           } catch (NoSuchMethodException var11) {
                              var10000 = var11;
                              boolean var38 = false;
                              break label88;
                           }
                        }
                     }

                     try {
                        zzk = var23;
                        return;
                     } catch (ClassNotFoundException var2) {
                        var28 = var2;
                        boolean var47 = false;
                        break label98;
                     } catch (IllegalAccessException var3) {
                        var27 = var3;
                        boolean var46 = false;
                        break label99;
                     } catch (InstantiationException var4) {
                        var26 = var4;
                        boolean var45 = false;
                        break label100;
                     } catch (InvocationTargetException var5) {
                        var25 = var5;
                        boolean var44 = false;
                        break label101;
                     } catch (NoSuchMethodException var6) {
                        var10000 = var6;
                        boolean var43 = false;
                     }
                  }

                  NoSuchMethodException var24 = var10000;
                  throw new DynamiteModule.LoadingException("Failed to instantiate dynamite loader", var24, null);
               }

               InvocationTargetException var48 = var25;
               throw new DynamiteModule.LoadingException("Failed to instantiate dynamite loader", var48, null);
            }

            InstantiationException var49 = var26;
            throw new DynamiteModule.LoadingException("Failed to instantiate dynamite loader", var49, null);
         }

         IllegalAccessException var50 = var27;
         throw new DynamiteModule.LoadingException("Failed to instantiate dynamite loader", var50, null);
      }

      ClassNotFoundException var51 = var28;
      throw new DynamiteModule.LoadingException("Failed to instantiate dynamite loader", var51, null);
   }

   private static boolean zze(Cursor var0) {
      zzn var1 = zzf.get();
      if (var1 != null && var1.zza == null) {
         var1.zza = var0;
         return true;
      } else {
         return false;
      }
   }

   private static zzq zzf(Context param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: ldc com/google/android/gms/dynamite/DynamiteModule
      // 02: astore 1
      // 03: aload 1
      // 04: monitorenter
      // 05: getstatic com/google/android/gms/dynamite/DynamiteModule.zzj Lcom/google/android/gms/dynamite/zzq;
      // 08: astore 2
      // 09: aload 2
      // 0a: ifnull 11
      // 0d: aload 1
      // 0e: monitorexit
      // 0f: aload 2
      // 10: areturn
      // 11: aload 0
      // 12: ldc_w "com.google.android.gms"
      // 15: bipush 3
      // 16: invokevirtual android/content/Context.createPackageContext (Ljava/lang/String;I)Landroid/content/Context;
      // 19: invokevirtual android/content/Context.getClassLoader ()Ljava/lang/ClassLoader;
      // 1c: ldc_w "com.google.android.gms.chimera.container.DynamiteLoaderImpl"
      // 1f: invokevirtual java/lang/ClassLoader.loadClass (Ljava/lang/String;)Ljava/lang/Class;
      // 22: invokevirtual java/lang/Class.newInstance ()Ljava/lang/Object;
      // 25: checkcast android/os/IBinder
      // 28: astore 0
      // 29: aload 0
      // 2a: ifnonnull 32
      // 2d: aconst_null
      // 2e: astore 0
      // 2f: goto 54
      // 32: aload 0
      // 33: ldc_w "com.google.android.gms.dynamite.IDynamiteLoader"
      // 36: invokeinterface android/os/IBinder.queryLocalInterface (Ljava/lang/String;)Landroid/os/IInterface; 2
      // 3b: astore 2
      // 3c: aload 2
      // 3d: instanceof com/google/android/gms/dynamite/zzq
      // 40: ifeq 4b
      // 43: aload 2
      // 44: checkcast com/google/android/gms/dynamite/zzq
      // 47: astore 0
      // 48: goto 54
      // 4b: new com/google/android/gms/dynamite/zzq
      // 4e: dup
      // 4f: aload 0
      // 50: invokespecial com/google/android/gms/dynamite/zzq.<init> (Landroid/os/IBinder;)V
      // 53: astore 0
      // 54: aload 0
      // 55: ifnull 8d
      // 58: aload 0
      // 59: putstatic com/google/android/gms/dynamite/DynamiteModule.zzj Lcom/google/android/gms/dynamite/zzq;
      // 5c: aload 1
      // 5d: monitorexit
      // 5e: aload 0
      // 5f: areturn
      // 60: astore 0
      // 61: aload 0
      // 62: invokevirtual java/lang/Exception.getMessage ()Ljava/lang/String;
      // 65: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 68: astore 0
      // 69: aload 0
      // 6a: invokevirtual java/lang/String.length ()I
      // 6d: ifeq 7b
      // 70: ldc_w "Failed to load IDynamiteLoader from GmsCore: "
      // 73: aload 0
      // 74: invokevirtual java/lang/String.concat (Ljava/lang/String;)Ljava/lang/String;
      // 77: astore 0
      // 78: goto 86
      // 7b: new java/lang/String
      // 7e: dup
      // 7f: ldc_w "Failed to load IDynamiteLoader from GmsCore: "
      // 82: invokespecial java/lang/String.<init> (Ljava/lang/String;)V
      // 85: astore 0
      // 86: ldc "DynamiteModule"
      // 88: aload 0
      // 89: invokestatic android/util/Log.e (Ljava/lang/String;Ljava/lang/String;)I
      // 8c: pop
      // 8d: aload 1
      // 8e: monitorexit
      // 8f: aconst_null
      // 90: areturn
      // 91: astore 0
      // 92: aload 1
      // 93: monitorexit
      // 94: aload 0
      // 95: athrow
   }

   public Context getModuleContext() {
      return this.zzi;
   }

   public IBinder instantiate(String var1) throws DynamiteModule.LoadingException {
      Object var2;
      try {
         return (IBinder)this.zzi.getClassLoader().loadClass(var1).newInstance();
      } catch (ClassNotFoundException var3) {
         var2 = var3;
      } catch (InstantiationException var4) {
         var2 = var4;
      } catch (IllegalAccessException var5) {
         var2 = var5;
      }

      var1 = String.valueOf(var1);
      if (var1.length() != 0) {
         var1 = "Failed to instantiate module class: ".concat(var1);
      } else {
         var1 = new String("Failed to instantiate module class: ");
      }

      throw new DynamiteModule.LoadingException(var1, (Throwable)var2, null);
   }

   public static class DynamiteLoaderClassLoader {
      public static ClassLoader sClassLoader;
   }

   public static class LoadingException extends Exception {
   }

   public interface VersionPolicy {
      DynamiteModule.VersionPolicy.SelectionResult selectModule(Context var1, String var2, DynamiteModule.VersionPolicy.IVersions var3) throws DynamiteModule.LoadingException;

      public interface IVersions {
         int zza(Context var1, String var2);

         int zzb(Context var1, String var2, boolean var3) throws DynamiteModule.LoadingException;
      }

      public static class SelectionResult {
         public int localVersion = 0;
         public int remoteVersion = 0;
         public int selection = 0;
      }
   }
}
