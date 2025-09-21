package com.google.vr.dynamite.client;

import android.content.Context;
import android.os.IBinder;
import java.lang.reflect.InvocationTargetException;

final class e {
   private Context a;
   private ILoadedInstanceCreator b;
   private final g c;

   public e(g var1) {
      this.c = var1;
   }

   private static IBinder c(ClassLoader var0) {
      try {
         return (IBinder)var0.loadClass("com.google.vr.dynamite.LoadedInstanceCreator").getDeclaredConstructor().newInstance();
      } catch (NoSuchMethodException var1) {
         throw new IllegalStateException("No constructor for dynamic class ".concat("com.google.vr.dynamite.LoadedInstanceCreator"), var1);
      } catch (InvocationTargetException var2) {
         throw new IllegalStateException("Unable to invoke constructor of dynamic class ".concat("com.google.vr.dynamite.LoadedInstanceCreator"), var2);
      } catch (ClassNotFoundException var3) {
         throw new IllegalStateException("Unable to find dynamic class ".concat("com.google.vr.dynamite.LoadedInstanceCreator"), var3);
      } catch (InstantiationException var4) {
         throw new IllegalStateException("Unable to instantiate the remote class ".concat("com.google.vr.dynamite.LoadedInstanceCreator"), var4);
      } catch (IllegalAccessException var5) {
         throw new IllegalStateException("Unable to call the default constructor of ".concat("com.google.vr.dynamite.LoadedInstanceCreator"), var5);
      }
   }

   public final Context a(Context param1) throws d {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: monitorenter
      // 02: aload 0
      // 03: getfield com/google/vr/dynamite/client/e.a Landroid/content/Context;
      // 06: astore 2
      // 07: aload 2
      // 08: ifnonnull 29
      // 0b: aload 0
      // 0c: aload 1
      // 0d: aload 0
      // 0e: getfield com/google/vr/dynamite/client/e.c Lcom/google/vr/dynamite/client/g;
      // 11: invokevirtual com/google/vr/dynamite/client/g.a ()Ljava/lang/String;
      // 14: bipush 3
      // 15: invokevirtual android/content/Context.createPackageContext (Ljava/lang/String;I)Landroid/content/Context;
      // 18: putfield com/google/vr/dynamite/client/e.a Landroid/content/Context;
      // 1b: goto 29
      // 1e: astore 1
      // 1f: new com/google/vr/dynamite/client/d
      // 22: astore 1
      // 23: aload 1
      // 24: invokespecial com/google/vr/dynamite/client/d.<init> ()V
      // 27: aload 1
      // 28: athrow
      // 29: aload 0
      // 2a: getfield com/google/vr/dynamite/client/e.a Landroid/content/Context;
      // 2d: astore 1
      // 2e: aload 0
      // 2f: monitorexit
      // 30: aload 1
      // 31: areturn
      // 32: astore 1
      // 33: aload 0
      // 34: monitorexit
      // 35: aload 1
      // 36: athrow
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final ILoadedInstanceCreator b(Context var1) throws d {
      synchronized (this){} // $VF: monitorenter 

      label206: {
         Throwable var10000;
         label205: {
            label210: {
               IBinder var2;
               try {
                  if (this.b != null) {
                     break label210;
                  }

                  var2 = c(this.a(var1).getClassLoader());
               } catch (Throwable var31) {
                  var10000 = var31;
                  boolean var10001 = false;
                  break label205;
               }

               Object var33;
               if (var2 == null) {
                  var33 = null;
               } else {
                  label200: {
                     try {
                        var33 = var2.queryLocalInterface("com.google.vr.dynamite.client.ILoadedInstanceCreator");
                        if (var33 instanceof ILoadedInstanceCreator) {
                           var33 = (ILoadedInstanceCreator)var33;
                           break label200;
                        }
                     } catch (Throwable var32) {
                        var10000 = var32;
                        boolean var37 = false;
                        break label205;
                     }

                     try {
                        var33 = new a(var2);
                     } catch (Throwable var30) {
                        var10000 = var30;
                        boolean var38 = false;
                        break label205;
                     }
                  }
               }

               try {
                  this.b = (ILoadedInstanceCreator)var33;
               } catch (Throwable var29) {
                  var10000 = var29;
                  boolean var39 = false;
                  break label205;
               }
            }

            label185:
            try {
               var36 = this.b;
               break label206;
            } catch (Throwable var28) {
               var10000 = var28;
               boolean var40 = false;
               break label185;
            }
         }

         Throwable var35 = var10000;
         // $VF: monitorexit
         throw var35;
      }

      // $VF: monitorexit
      return var36;
   }
}
