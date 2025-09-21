package androidx.startup;

import android.content.Context;
import androidx.tracing.Trace;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class AppInitializer {
   private static final String SECTION_NAME = "Startup";
   private static volatile AppInitializer sInstance;
   private static final Object sLock = new Object();
   final Context mContext;
   final Set<Class<? extends Initializer<?>>> mDiscovered;
   final Map<Class<?>, Object> mInitialized;

   AppInitializer(Context var1) {
      this.mContext = var1.getApplicationContext();
      this.mDiscovered = new HashSet<>();
      this.mInitialized = new HashMap<>();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static AppInitializer getInstance(Context var0) {
      if (sInstance == null) {
         Object var1 = sLock;
         synchronized (var1){} // $VF: monitorenter 

         Throwable var10000;
         label108: {
            try {
               if (sInstance == null) {
                  AppInitializer var2 = new AppInitializer(var0);
                  sInstance = var2;
               }
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var10001 = false;
               break label108;
            }

            label105:
            try {
               // $VF: monitorexit
               return sInstance;
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var16 = false;
               break label105;
            }
         }

         while (true) {
            Throwable var15 = var10000;

            try {
               // $VF: monitorexit
               throw var15;
            } catch (Throwable var12) {
               var10000 = var12;
               boolean var17 = false;
               continue;
            }
         }
      } else {
         return sInstance;
      }
   }

   void discoverAndInitialize() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: ldc "Startup"
      // 02: invokestatic androidx/tracing/Trace.beginSection (Ljava/lang/String;)V
      // 05: new android/content/ComponentName
      // 08: astore 1
      // 09: aload 1
      // 0a: aload 0
      // 0b: getfield androidx/startup/AppInitializer.mContext Landroid/content/Context;
      // 0e: invokevirtual android/content/Context.getPackageName ()Ljava/lang/String;
      // 11: ldc androidx/startup/InitializationProvider
      // 13: invokevirtual java/lang/Class.getName ()Ljava/lang/String;
      // 16: invokespecial android/content/ComponentName.<init> (Ljava/lang/String;Ljava/lang/String;)V
      // 19: aload 0
      // 1a: getfield androidx/startup/AppInitializer.mContext Landroid/content/Context;
      // 1d: invokevirtual android/content/Context.getPackageManager ()Landroid/content/pm/PackageManager;
      // 20: aload 1
      // 21: sipush 128
      // 24: invokevirtual android/content/pm/PackageManager.getProviderInfo (Landroid/content/ComponentName;I)Landroid/content/pm/ProviderInfo;
      // 27: getfield android/content/pm/ProviderInfo.metaData Landroid/os/Bundle;
      // 2a: astore 1
      // 2b: aload 0
      // 2c: getfield androidx/startup/AppInitializer.mContext Landroid/content/Context;
      // 2f: getstatic androidx/startup/R$string.androidx_startup I
      // 32: invokevirtual android/content/Context.getString (I)Ljava/lang/String;
      // 35: astore 4
      // 37: aload 1
      // 38: ifnull 98
      // 3b: new java/util/HashSet
      // 3e: astore 3
      // 3f: aload 3
      // 40: invokespecial java/util/HashSet.<init> ()V
      // 43: aload 1
      // 44: invokevirtual android/os/Bundle.keySet ()Ljava/util/Set;
      // 47: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 4c: astore 2
      // 4d: aload 2
      // 4e: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 53: ifeq 98
      // 56: aload 2
      // 57: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 5c: checkcast java/lang/String
      // 5f: astore 5
      // 61: aload 4
      // 63: aload 1
      // 64: aload 5
      // 66: aconst_null
      // 67: invokevirtual android/os/Bundle.getString (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
      // 6a: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 6d: ifeq 4d
      // 70: aload 5
      // 72: invokestatic java/lang/Class.forName (Ljava/lang/String;)Ljava/lang/Class;
      // 75: astore 5
      // 77: ldc androidx/startup/Initializer
      // 79: aload 5
      // 7b: invokevirtual java/lang/Class.isAssignableFrom (Ljava/lang/Class;)Z
      // 7e: ifeq 4d
      // 81: aload 0
      // 82: getfield androidx/startup/AppInitializer.mDiscovered Ljava/util/Set;
      // 85: aload 5
      // 87: invokeinterface java/util/Set.add (Ljava/lang/Object;)Z 2
      // 8c: pop
      // 8d: aload 0
      // 8e: aload 5
      // 90: aload 3
      // 91: invokevirtual androidx/startup/AppInitializer.doInitialize (Ljava/lang/Class;Ljava/util/Set;)Ljava/lang/Object;
      // 94: pop
      // 95: goto 4d
      // 98: invokestatic androidx/tracing/Trace.endSection ()V
      // 9b: return
      // 9c: astore 1
      // 9d: goto b0
      // a0: astore 1
      // a1: goto a5
      // a4: astore 1
      // a5: new androidx/startup/StartupException
      // a8: astore 2
      // a9: aload 2
      // aa: aload 1
      // ab: invokespecial androidx/startup/StartupException.<init> (Ljava/lang/Throwable;)V
      // ae: aload 2
      // af: athrow
      // b0: invokestatic androidx/tracing/Trace.endSection ()V
      // b3: aload 1
      // b4: athrow
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   <T> T doInitialize(Class<? extends Initializer<?>> var1, Set<Class<?>> var2) {
      Object var5 = sLock;
      synchronized (var5){} // $VF: monitorenter 

      Throwable var10000;
      label957: {
         boolean var3;
         try {
            var3 = Trace.isEnabled();
         } catch (Throwable var163) {
            var10000 = var163;
            boolean var10001 = false;
            break label957;
         }

         label958: {
            if (var3) {
               try {
                  Trace.beginSection(var1.getSimpleName());
               } catch (Throwable var158) {
                  var10000 = var158;
                  boolean var175 = false;
                  break label958;
               }
            }

            label947: {
               label946: {
                  label945: {
                     label959: {
                        try {
                           if (var2.contains(var1)) {
                              break label945;
                           }

                           if (this.mInitialized.containsKey(var1)) {
                              break label959;
                           }

                           var2.add(var1);
                        } catch (Throwable var162) {
                           var10000 = var162;
                           boolean var176 = false;
                           break label958;
                        }

                        Initializer var4;
                        label934: {
                           Iterator var7;
                           try {
                              var4 = (Initializer)var1.getDeclaredConstructor().newInstance();
                              List var6 = var4.dependencies();
                              if (var6.isEmpty()) {
                                 break label934;
                              }

                              var7 = var6.iterator();
                           } catch (Throwable var161) {
                              var10000 = var161;
                              boolean var177 = false;
                              break label947;
                           }

                           while (true) {
                              try {
                                 if (!var7.hasNext()) {
                                    break;
                                 }

                                 Class var172 = (Class)var7.next();
                                 if (!this.mInitialized.containsKey(var172)) {
                                    this.doInitialize(var172, var2);
                                 }
                              } catch (Throwable var160) {
                                 var10000 = var160;
                                 boolean var178 = false;
                                 break label947;
                              }
                           }
                        }

                        try {
                           var171 = var4.create(this.mContext);
                           var2.remove(var1);
                           this.mInitialized.put(var1, var171);
                        } catch (Throwable var159) {
                           var10000 = var159;
                           boolean var179 = false;
                           break label947;
                        }

                        var165 = var171;
                        break label946;
                     }

                     try {
                        var165 = this.mInitialized.get(var1);
                        break label946;
                     } catch (Throwable var157) {
                        var10000 = var157;
                        boolean var181 = false;
                        break label958;
                     }
                  }

                  try {
                     String var168 = String.format("Cannot initialize %s. Cycle detected.", var1.getName());
                     IllegalStateException var170 = new IllegalStateException(var168);
                     throw var170;
                  } catch (Throwable var156) {
                     var10000 = var156;
                     boolean var183 = false;
                     break label958;
                  }
               }

               try {
                  Trace.endSection();
                  // $VF: monitorexit
                  return (T)var165;
               } catch (Throwable var155) {
                  var10000 = var155;
                  boolean var182 = false;
                  break label957;
               }
            }

            Throwable var169 = var10000;

            label905:
            try {
               StartupException var164 = new StartupException(var169);
               throw var164;
            } catch (Throwable var154) {
               var10000 = var154;
               boolean var180 = false;
               break label905;
            }
         }

         Throwable var166 = var10000;

         label902:
         try {
            Trace.endSection();
            throw var166;
         } catch (Throwable var153) {
            var10000 = var153;
            boolean var184 = false;
            break label902;
         }
      }

      while (true) {
         Throwable var167 = var10000;

         try {
            // $VF: monitorexit
            throw var167;
         } catch (Throwable var152) {
            var10000 = var152;
            boolean var185 = false;
            continue;
         }
      }
   }

   public <T> T initializeComponent(Class<? extends Initializer<T>> var1) {
      return this.doInitialize(var1, new HashSet<>());
   }

   public boolean isEagerlyInitialized(Class<? extends Initializer<?>> var1) {
      return this.mDiscovered.contains(var1);
   }
}
