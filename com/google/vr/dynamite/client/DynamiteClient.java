package com.google.vr.dynamite.client;

import android.content.Context;
import android.util.ArrayMap;
import android.util.Log;

public final class DynamiteClient {
   private static final ArrayMap a = new ArrayMap();

   private DynamiteClient() {
   }

   public static int checkVersion(Context param0, String param1, String param2, String param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: ldc com/google/vr/dynamite/client/DynamiteClient
      // 02: astore 5
      // 04: aload 5
      // 06: monitorenter
      // 07: new com/google/vr/dynamite/client/g
      // 0a: astore 6
      // 0c: aload 6
      // 0e: aload 1
      // 0f: aload 2
      // 10: invokespecial com/google/vr/dynamite/client/g.<init> (Ljava/lang/String;Ljava/lang/String;)V
      // 13: aload 6
      // 15: invokestatic com/google/vr/dynamite/client/DynamiteClient.getRemoteLibraryLoaderFromInfo (Lcom/google/vr/dynamite/client/g;)Lcom/google/vr/dynamite/client/e;
      // 18: astore 1
      // 19: aload 1
      // 1a: aload 0
      // 1b: invokevirtual com/google/vr/dynamite/client/e.a (Landroid/content/Context;)Landroid/content/Context;
      // 1e: astore 2
      // 1f: aload 1
      // 20: aload 0
      // 21: invokevirtual com/google/vr/dynamite/client/e.b (Landroid/content/Context;)Lcom/google/vr/dynamite/client/ILoadedInstanceCreator;
      // 24: aload 2
      // 25: invokestatic com/google/vr/dynamite/client/ObjectWrapper.b (Ljava/lang/Object;)Lcom/google/vr/dynamite/client/IObjectWrapper;
      // 28: aload 0
      // 29: invokestatic com/google/vr/dynamite/client/ObjectWrapper.b (Ljava/lang/Object;)Lcom/google/vr/dynamite/client/IObjectWrapper;
      // 2c: invokeinterface com/google/vr/dynamite/client/ILoadedInstanceCreator.newNativeLibraryLoader (Lcom/google/vr/dynamite/client/IObjectWrapper;Lcom/google/vr/dynamite/client/IObjectWrapper;)Lcom/google/vr/dynamite/client/INativeLibraryLoader; 3
      // 31: astore 0
      // 32: aload 0
      // 33: ifnonnull 72
      // 36: aload 6
      // 38: invokevirtual java/lang/Object.toString ()Ljava/lang/String;
      // 3b: astore 1
      // 3c: aload 1
      // 3d: invokevirtual java/lang/String.length ()I
      // 40: istore 4
      // 42: new java/lang/StringBuilder
      // 45: astore 0
      // 46: aload 0
      // 47: iload 4
      // 49: bipush 72
      // 4b: iadd
      // 4c: invokespecial java/lang/StringBuilder.<init> (I)V
      // 4f: aload 0
      // 50: ldc "Failed to load native library "
      // 52: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 55: pop
      // 56: aload 0
      // 57: aload 1
      // 58: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 5b: pop
      // 5c: aload 0
      // 5d: ldc " from remote package: no loader available."
      // 5f: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 62: pop
      // 63: ldc "DynamiteClient"
      // 65: aload 0
      // 66: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 69: invokestatic android/util/Log.e (Ljava/lang/String;Ljava/lang/String;)I
      // 6c: pop
      // 6d: aload 5
      // 6f: monitorexit
      // 70: bipush -1
      // 71: ireturn
      // 72: aload 0
      // 73: aload 3
      // 74: invokeinterface com/google/vr/dynamite/client/INativeLibraryLoader.checkVersion (Ljava/lang/String;)I 2
      // 79: istore 4
      // 7b: aload 5
      // 7d: monitorexit
      // 7e: iload 4
      // 80: ireturn
      // 81: astore 0
      // 82: goto 96
      // 85: astore 0
      // 86: goto 96
      // 89: astore 0
      // 8a: goto 96
      // 8d: astore 0
      // 8e: goto 96
      // 91: astore 0
      // 92: goto 96
      // 95: astore 0
      // 96: aload 6
      // 98: invokevirtual java/lang/Object.toString ()Ljava/lang/String;
      // 9b: astore 1
      // 9c: new java/lang/StringBuilder
      // 9f: astore 2
      // a0: aload 2
      // a1: aload 1
      // a2: invokevirtual java/lang/String.length ()I
      // a5: bipush 54
      // a7: iadd
      // a8: invokespecial java/lang/StringBuilder.<init> (I)V
      // ab: aload 2
      // ac: ldc "Failed to load native library "
      // ae: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // b1: pop
      // b2: aload 2
      // b3: aload 1
      // b4: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // b7: pop
      // b8: aload 2
      // b9: ldc " from remote package:\n  "
      // bb: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // be: pop
      // bf: ldc "DynamiteClient"
      // c1: aload 2
      // c2: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // c5: aload 0
      // c6: invokestatic android/util/Log.e (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
      // c9: pop
      // ca: aload 5
      // cc: monitorexit
      // cd: bipush -1
      // ce: ireturn
      // cf: astore 0
      // d0: aload 5
      // d2: monitorexit
      // d3: aload 0
      // d4: athrow
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static ClassLoader getRemoteClassLoader(Context var0, String var1, String var2) {
      Class<DynamiteClient> var3 = DynamiteClient.class;
      synchronized (var3){} // $VF: monitorenter 

      Throwable var10000;
      label60: {
         try {
            var0 = getRemoteContext(var0, var1, var2);
         } catch (Throwable var9) {
            var10000 = var9;
            boolean var10001 = false;
            break label60;
         }

         if (var0 == null) {
            // $VF: monitorexit
            return null;
         }

         try {
            var12 = var0.getClassLoader();
         } catch (Throwable var8) {
            var10000 = var8;
            boolean var13 = false;
            break label60;
         }

         // $VF: monitorexit
         return var12;
      }

      Throwable var11 = var10000;
      // $VF: monitorexit
      throw var11;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static Context getRemoteContext(Context var0, String var1, String var2) {
      Class<DynamiteClient> var3 = DynamiteClient.class;
      synchronized (var3){} // $VF: monitorenter 

      try {
         g var4 = new g(var1, var2);
         e var10 = getRemoteLibraryLoaderFromInfo(var4);

         try {
            return var10.a(var0);
         } catch (d var7) {
            var2 = var4.toString();
            StringBuilder var11 = new StringBuilder(var2.length() + 52);
            var11.append("Failed to get remote Context");
            var11.append(var2);
            var11.append(" from remote package:\n  ");
            Log.e("DynamiteClient", var11.toString(), var7);
         }
      } finally {
         // $VF: monitorexit
      }

      return null;
   }

   public static ClassLoader getRemoteDexClassLoader(Context param0, String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: ldc com/google/vr/dynamite/client/DynamiteClient
      // 02: astore 2
      // 03: aload 2
      // 04: monitorenter
      // 05: aload 0
      // 06: aload 1
      // 07: aconst_null
      // 08: invokestatic com/google/vr/dynamite/client/DynamiteClient.getRemoteContext (Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Landroid/content/Context;
      // 0b: astore 3
      // 0c: aload 3
      // 0d: ifnonnull 14
      // 10: aload 2
      // 11: monitorexit
      // 12: aconst_null
      // 13: areturn
      // 14: aload 3
      // 15: invokevirtual android/content/Context.getPackageCodePath ()Ljava/lang/String;
      // 18: astore 1
      // 19: new dalvik/system/DexClassLoader
      // 1c: dup
      // 1d: aload 1
      // 1e: aload 0
      // 1f: invokevirtual android/content/Context.getCodeCacheDir ()Ljava/io/File;
      // 22: invokevirtual java/io/File.getAbsolutePath ()Ljava/lang/String;
      // 25: aload 3
      // 26: invokevirtual android/content/Context.getApplicationInfo ()Landroid/content/pm/ApplicationInfo;
      // 29: getfield android/content/pm/ApplicationInfo.nativeLibraryDir Ljava/lang/String;
      // 2c: aload 0
      // 2d: invokevirtual android/content/Context.getClassLoader ()Ljava/lang/ClassLoader;
      // 30: invokespecial dalvik/system/DexClassLoader.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/ClassLoader;)V
      // 33: astore 0
      // 34: aload 2
      // 35: monitorexit
      // 36: aload 0
      // 37: areturn
      // 38: astore 0
      // 39: ldc "DynamiteClient"
      // 3b: ldc "Failed to create class loader for remote package\n "
      // 3d: aload 0
      // 3e: invokestatic android/util/Log.e (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
      // 41: pop
      // 42: aload 2
      // 43: monitorexit
      // 44: aconst_null
      // 45: areturn
      // 46: astore 0
      // 47: aload 2
      // 48: monitorexit
      // 49: aload 0
      // 4a: athrow
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static e getRemoteLibraryLoaderFromInfo(g var0) {
      Class<DynamiteClient> var1 = DynamiteClient.class;
      synchronized (var1){} // $VF: monitorenter 

      Throwable var10000;
      label60: {
         ArrayMap var2;
         e var3;
         try {
            var2 = a;
            var3 = (e)var2.get(var0);
         } catch (Throwable var9) {
            var10000 = var9;
            boolean var10001 = false;
            break label60;
         }

         if (var3 != null) {
            // $VF: monitorexit
            return var3;
         }

         try {
            var3 = new e(var0);
            var2.put(var0, var3);
         } catch (Throwable var8) {
            var10000 = var8;
            boolean var12 = false;
            break label60;
         }

         // $VF: monitorexit
         return var3;
      }

      Throwable var10 = var10000;
      // $VF: monitorexit
      throw var10;
   }

   public static long loadNativeRemoteLibrary(Context param0, String param1, String param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: ldc com/google/vr/dynamite/client/DynamiteClient
      // 02: astore 6
      // 04: aload 6
      // 06: monitorenter
      // 07: new com/google/vr/dynamite/client/g
      // 0a: astore 7
      // 0c: aload 7
      // 0e: aload 1
      // 0f: aload 2
      // 10: invokespecial com/google/vr/dynamite/client/g.<init> (Ljava/lang/String;Ljava/lang/String;)V
      // 13: aload 7
      // 15: invokestatic com/google/vr/dynamite/client/DynamiteClient.getRemoteLibraryLoaderFromInfo (Lcom/google/vr/dynamite/client/g;)Lcom/google/vr/dynamite/client/e;
      // 18: astore 1
      // 19: aload 1
      // 1a: aload 0
      // 1b: invokevirtual com/google/vr/dynamite/client/e.a (Landroid/content/Context;)Landroid/content/Context;
      // 1e: astore 8
      // 20: aload 1
      // 21: aload 0
      // 22: invokevirtual com/google/vr/dynamite/client/e.b (Landroid/content/Context;)Lcom/google/vr/dynamite/client/ILoadedInstanceCreator;
      // 25: aload 8
      // 27: invokestatic com/google/vr/dynamite/client/ObjectWrapper.b (Ljava/lang/Object;)Lcom/google/vr/dynamite/client/IObjectWrapper;
      // 2a: aload 0
      // 2b: invokestatic com/google/vr/dynamite/client/ObjectWrapper.b (Ljava/lang/Object;)Lcom/google/vr/dynamite/client/IObjectWrapper;
      // 2e: invokeinterface com/google/vr/dynamite/client/ILoadedInstanceCreator.newNativeLibraryLoader (Lcom/google/vr/dynamite/client/IObjectWrapper;Lcom/google/vr/dynamite/client/IObjectWrapper;)Lcom/google/vr/dynamite/client/INativeLibraryLoader; 3
      // 33: astore 0
      // 34: aload 0
      // 35: ifnonnull 72
      // 38: aload 7
      // 3a: invokevirtual java/lang/Object.toString ()Ljava/lang/String;
      // 3d: astore 1
      // 3e: aload 1
      // 3f: invokevirtual java/lang/String.length ()I
      // 42: istore 3
      // 43: new java/lang/StringBuilder
      // 46: astore 0
      // 47: aload 0
      // 48: iload 3
      // 49: bipush 72
      // 4b: iadd
      // 4c: invokespecial java/lang/StringBuilder.<init> (I)V
      // 4f: aload 0
      // 50: ldc "Failed to load native library "
      // 52: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 55: pop
      // 56: aload 0
      // 57: aload 1
      // 58: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 5b: pop
      // 5c: aload 0
      // 5d: ldc " from remote package: no loader available."
      // 5f: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 62: pop
      // 63: ldc "DynamiteClient"
      // 65: aload 0
      // 66: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 69: invokestatic android/util/Log.e (Ljava/lang/String;Ljava/lang/String;)I
      // 6c: pop
      // 6d: aload 6
      // 6f: monitorexit
      // 70: lconst_0
      // 71: lreturn
      // 72: aload 0
      // 73: aload 2
      // 74: invokeinterface com/google/vr/dynamite/client/INativeLibraryLoader.initializeAndLoadNativeLibrary (Ljava/lang/String;)J 2
      // 79: lstore 4
      // 7b: aload 6
      // 7d: monitorexit
      // 7e: lload 4
      // 80: lreturn
      // 81: astore 0
      // 82: goto 96
      // 85: astore 0
      // 86: goto 96
      // 89: astore 0
      // 8a: goto 96
      // 8d: astore 0
      // 8e: goto 96
      // 91: astore 0
      // 92: goto 96
      // 95: astore 0
      // 96: aload 7
      // 98: invokevirtual java/lang/Object.toString ()Ljava/lang/String;
      // 9b: astore 1
      // 9c: new java/lang/StringBuilder
      // 9f: astore 2
      // a0: aload 2
      // a1: aload 1
      // a2: invokevirtual java/lang/String.length ()I
      // a5: bipush 54
      // a7: iadd
      // a8: invokespecial java/lang/StringBuilder.<init> (I)V
      // ab: aload 2
      // ac: ldc "Failed to load native library "
      // ae: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // b1: pop
      // b2: aload 2
      // b3: aload 1
      // b4: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // b7: pop
      // b8: aload 2
      // b9: ldc " from remote package:\n  "
      // bb: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // be: pop
      // bf: ldc "DynamiteClient"
      // c1: aload 2
      // c2: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // c5: aload 0
      // c6: invokestatic android/util/Log.e (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
      // c9: pop
      // ca: aload 6
      // cc: monitorexit
      // cd: lconst_0
      // ce: lreturn
      // cf: astore 0
      // d0: aload 6
      // d2: monitorexit
      // d3: aload 0
      // d4: athrow
   }
}
