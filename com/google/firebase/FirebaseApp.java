package com.google.firebase;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import androidx.collection.ArrayMap;
import androidx.core.os.UserManagerCompat;
import com.google.android.gms.common.api.internal.BackgroundDetector;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Base64Utils;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.common.util.ProcessUtils;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentDiscovery;
import com.google.firebase.components.ComponentDiscoveryService;
import com.google.firebase.components.ComponentRuntime;
import com.google.firebase.components.Lazy;
import com.google.firebase.heartbeatinfo.DefaultHeartBeatController;
import com.google.firebase.inject.Provider;
import com.google.firebase.internal.DataCollectionConfigStorage;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

public class FirebaseApp {
   public static final String DEFAULT_APP_NAME = "[DEFAULT]";
   private static final String FIREBASE_ANDROID = "fire-android";
   private static final String FIREBASE_COMMON = "fire-core";
   static final Map<String, FirebaseApp> INSTANCES = new ArrayMap();
   private static final String KOTLIN = "kotlin";
   private static final Object LOCK = new Object();
   private static final String LOG_TAG = "FirebaseApp";
   private static final Executor UI_EXECUTOR = new FirebaseApp.UiExecutor();
   private final Context applicationContext;
   private final AtomicBoolean automaticResourceManagementEnabled = new AtomicBoolean(false);
   private final List<FirebaseApp.BackgroundStateChangeListener> backgroundStateChangeListeners;
   private final ComponentRuntime componentRuntime;
   private final Lazy<DataCollectionConfigStorage> dataCollectionConfigStorage;
   private final Provider<DefaultHeartBeatController> defaultHeartBeatController;
   private final AtomicBoolean deleted = new AtomicBoolean();
   private final List<FirebaseAppLifecycleListener> lifecycleListeners;
   private final String name;
   private final FirebaseOptions options;

   protected FirebaseApp(Context var1, String var2, FirebaseOptions var3) {
      this.backgroundStateChangeListeners = new CopyOnWriteArrayList<>();
      this.lifecycleListeners = new CopyOnWriteArrayList<>();
      this.applicationContext = Preconditions.checkNotNull(var1);
      this.name = Preconditions.checkNotEmpty(var2);
      this.options = Preconditions.checkNotNull(var3);
      List var4 = ComponentDiscovery.forContext(var1, ComponentDiscoveryService.class).discoverLazy();
      ComponentRuntime var5 = ComponentRuntime.builder(UI_EXECUTOR)
         .addLazyComponentRegistrars(var4)
         .addComponentRegistrar(new FirebaseCommonRegistrar())
         .addComponent(Component.of(var1, Context.class))
         .addComponent(Component.of(this, FirebaseApp.class))
         .addComponent(Component.of(var3, FirebaseOptions.class))
         .build();
      this.componentRuntime = var5;
      this.dataCollectionConfigStorage = new Lazy<>(new FirebaseApp$$ExternalSyntheticLambda1(this, var1));
      this.defaultHeartBeatController = var5.getProvider(DefaultHeartBeatController.class);
      this.addBackgroundStateChangeListener(new FirebaseApp$$ExternalSyntheticLambda0(this));
   }

   private void checkNotDeleted() {
      Preconditions.checkState(this.deleted.get() ^ true, "FirebaseApp was deleted");
   }

   public static void clearInstancesForTest() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: getstatic com/google/firebase/FirebaseApp.LOCK Ljava/lang/Object;
      // 03: astore 1
      // 04: aload 1
      // 05: monitorenter
      // 06: getstatic com/google/firebase/FirebaseApp.INSTANCES Ljava/util/Map;
      // 09: invokeinterface java/util/Map.clear ()V 1
      // 0e: aload 1
      // 0f: monitorexit
      // 10: return
      // 11: astore 0
      // 12: aload 1
      // 13: monitorexit
      // 14: aload 0
      // 15: athrow
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static List<String> getAllAppNames() {
      ArrayList var1 = new ArrayList();
      Object var0 = LOCK;
      synchronized (var0){} // $VF: monitorenter 

      label159: {
         Throwable var10000;
         label154: {
            Iterator var2;
            try {
               var2 = INSTANCES.values().iterator();
            } catch (Throwable var21) {
               var10000 = var21;
               boolean var10001 = false;
               break label154;
            }

            while (true) {
               try {
                  if (var2.hasNext()) {
                     var1.add(((FirebaseApp)var2.next()).getName());
                     continue;
                  }
               } catch (Throwable var22) {
                  var10000 = var22;
                  boolean var24 = false;
                  break;
               }

               try {
                  // $VF: monitorexit
                  break label159;
               } catch (Throwable var20) {
                  var10000 = var20;
                  boolean var25 = false;
                  break;
               }
            }
         }

         while (true) {
            Throwable var23 = var10000;

            try {
               // $VF: monitorexit
               throw var23;
            } catch (Throwable var19) {
               var10000 = var19;
               boolean var26 = false;
               continue;
            }
         }
      }

      Collections.sort(var1);
      return var1;
   }

   public static List<FirebaseApp> getApps(Context param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: getstatic com/google/firebase/FirebaseApp.LOCK Ljava/lang/Object;
      // 03: astore 0
      // 04: aload 0
      // 05: monitorenter
      // 06: new java/util/ArrayList
      // 09: astore 1
      // 0a: aload 1
      // 0b: getstatic com/google/firebase/FirebaseApp.INSTANCES Ljava/util/Map;
      // 0e: invokeinterface java/util/Map.values ()Ljava/util/Collection; 1
      // 13: invokespecial java/util/ArrayList.<init> (Ljava/util/Collection;)V
      // 16: aload 0
      // 17: monitorexit
      // 18: aload 1
      // 19: areturn
      // 1a: astore 1
      // 1b: aload 0
      // 1c: monitorexit
      // 1d: aload 1
      // 1e: athrow
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static FirebaseApp getInstance() {
      Object var0 = LOCK;
      synchronized (var0){} // $VF: monitorenter 

      Throwable var10000;
      label115: {
         FirebaseApp var1;
         try {
            var1 = INSTANCES.get("[DEFAULT]");
         } catch (Throwable var22) {
            var10000 = var22;
            boolean var10001 = false;
            break label115;
         }

         if (var1 != null) {
            label109:
            try {
               // $VF: monitorexit
               return var1;
            } catch (Throwable var20) {
               var10000 = var20;
               boolean var25 = false;
               break label109;
            }
         } else {
            label111:
            try {
               StringBuilder var24 = new StringBuilder();
               var24.append("Default FirebaseApp is not initialized in this process ");
               var24.append(ProcessUtils.getMyProcessName());
               var24.append(". Make sure to call FirebaseApp.initializeApp(Context) first.");
               IllegalStateException var2 = new IllegalStateException(var24.toString());
               throw var2;
            } catch (Throwable var21) {
               var10000 = var21;
               boolean var26 = false;
               break label111;
            }
         }
      }

      while (true) {
         Throwable var23 = var10000;

         try {
            // $VF: monitorexit
            throw var23;
         } catch (Throwable var19) {
            var10000 = var19;
            boolean var27 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static FirebaseApp getInstance(String var0) {
      Object var2 = LOCK;
      synchronized (var2){} // $VF: monitorenter 

      Throwable var10000;
      label225: {
         FirebaseApp var1;
         try {
            var1 = INSTANCES.get(normalize(var0));
         } catch (Throwable var45) {
            var10000 = var45;
            boolean var10001 = false;
            break label225;
         }

         if (var1 != null) {
            label210:
            try {
               var1.defaultHeartBeatController.get().registerHeartBeat();
               // $VF: monitorexit
               return var1;
            } catch (Throwable var41) {
               var10000 = var41;
               boolean var51 = false;
               break label210;
            }
         } else {
            label221: {
               label220: {
                  label219: {
                     try {
                        var48 = getAllAppNames();
                        if (var48.isEmpty()) {
                           break label219;
                        }
                     } catch (Throwable var44) {
                        var10000 = var44;
                        boolean var52 = false;
                        break label221;
                     }

                     try {
                        StringBuilder var3 = new StringBuilder();
                        var3.append("Available app names: ");
                        var3.append(TextUtils.join(", ", var48));
                        var49 = var3.toString();
                        break label220;
                     } catch (Throwable var43) {
                        var10000 = var43;
                        boolean var53 = false;
                        break label221;
                     }
                  }

                  var49 = "";
               }

               label212:
               try {
                  String var50 = String.format("FirebaseApp with name %s doesn't exist. %s", var0, var49);
                  IllegalStateException var47 = new IllegalStateException(var50);
                  throw var47;
               } catch (Throwable var42) {
                  var10000 = var42;
                  boolean var54 = false;
                  break label212;
               }
            }
         }
      }

      while (true) {
         Throwable var46 = var10000;

         try {
            // $VF: monitorexit
            throw var46;
         } catch (Throwable var40) {
            var10000 = var40;
            boolean var55 = false;
            continue;
         }
      }
   }

   public static String getPersistenceKey(String var0, FirebaseOptions var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append(Base64Utils.encodeUrlSafeNoPadding(var0.getBytes(Charset.defaultCharset())));
      var2.append("+");
      var2.append(Base64Utils.encodeUrlSafeNoPadding(var1.getApplicationId().getBytes(Charset.defaultCharset())));
      return var2.toString();
   }

   private void initializeAllApis() {
      if (UserManagerCompat.isUserUnlocked(this.applicationContext) ^ true) {
         StringBuilder var1 = new StringBuilder();
         var1.append("Device in Direct Boot Mode: postponing initialization of Firebase APIs for app ");
         var1.append(this.getName());
         Log.i("FirebaseApp", var1.toString());
         FirebaseApp.UserUnlockReceiver.ensureReceiverRegistered(this.applicationContext);
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("Device unlocked: initializing all Firebase APIs for app ");
         var2.append(this.getName());
         Log.i("FirebaseApp", var2.toString());
         this.componentRuntime.initializeEagerComponents(this.isDefaultApp());
         this.defaultHeartBeatController.get().registerHeartBeat();
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static FirebaseApp initializeApp(Context var0) {
      Object var1 = LOCK;
      synchronized (var1){} // $VF: monitorenter 

      Throwable var10000;
      label186: {
         try {
            if (INSTANCES.containsKey("[DEFAULT]")) {
               FirebaseApp var35 = getInstance();
               // $VF: monitorexit
               return var35;
            }
         } catch (Throwable var32) {
            var10000 = var32;
            boolean var10001 = false;
            break label186;
         }

         FirebaseOptions var2;
         try {
            var2 = FirebaseOptions.fromResource(var0);
         } catch (Throwable var31) {
            var10000 = var31;
            boolean var36 = false;
            break label186;
         }

         if (var2 == null) {
            label170:
            try {
               Log.w(
                  "FirebaseApp",
                  "Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project."
               );
               // $VF: monitorexit
               return null;
            } catch (Throwable var29) {
               var10000 = var29;
               boolean var37 = false;
               break label170;
            }
         } else {
            label172:
            try {
               FirebaseApp var34 = initializeApp(var0, var2);
               // $VF: monitorexit
               return var34;
            } catch (Throwable var30) {
               var10000 = var30;
               boolean var38 = false;
               break label172;
            }
         }
      }

      while (true) {
         Throwable var33 = var10000;

         try {
            // $VF: monitorexit
            throw var33;
         } catch (Throwable var28) {
            var10000 = var28;
            boolean var39 = false;
            continue;
         }
      }
   }

   public static FirebaseApp initializeApp(Context var0, FirebaseOptions var1) {
      return initializeApp(var0, var1, "[DEFAULT]");
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static FirebaseApp initializeApp(Context var0, FirebaseOptions var1, String var2) {
      FirebaseApp.GlobalBackgroundStateListener.ensureBackgroundStateListenerRegistered(var0);
      var2 = normalize(var2);
      if (var0.getApplicationContext() != null) {
         var0 = var0.getApplicationContext();
      }

      Object var4 = LOCK;
      synchronized (var4){} // $VF: monitorenter 

      FirebaseApp var21;
      label123: {
         Throwable var10000;
         label116: {
            boolean var3;
            Map var5;
            label115: {
               label114: {
                  try {
                     var5 = INSTANCES;
                     if (!var5.containsKey(var2)) {
                        break label114;
                     }
                  } catch (Throwable var18) {
                     var10000 = var18;
                     boolean var10001 = false;
                     break label116;
                  }

                  var3 = false;
                  break label115;
               }

               var3 = true;
            }

            label108:
            try {
               StringBuilder var6 = new StringBuilder();
               var6.append("FirebaseApp name ");
               var6.append(var2);
               var6.append(" already exists!");
               Preconditions.checkState(var3, var6.toString());
               Preconditions.checkNotNull(var0, "Application context cannot be null.");
               var21 = new FirebaseApp(var0, var2, var1);
               var5.put(var2, var21);
               // $VF: monitorexit
               break label123;
            } catch (Throwable var17) {
               var10000 = var17;
               boolean var22 = false;
               break label108;
            }
         }

         while (true) {
            Throwable var19 = var10000;

            try {
               // $VF: monitorexit
               throw var19;
            } catch (Throwable var16) {
               var10000 = var16;
               boolean var23 = false;
               continue;
            }
         }
      }

      var21.initializeAllApis();
      return var21;
   }

   private static String normalize(String var0) {
      return var0.trim();
   }

   private void notifyBackgroundStateChangeListeners(boolean var1) {
      Log.d("FirebaseApp", "Notifying background state change listeners.");
      Iterator var2 = this.backgroundStateChangeListeners.iterator();

      while (var2.hasNext()) {
         ((FirebaseApp.BackgroundStateChangeListener)var2.next()).onBackgroundStateChanged(var1);
      }
   }

   private void notifyOnAppDeleted() {
      Iterator var1 = this.lifecycleListeners.iterator();

      while (var1.hasNext()) {
         ((FirebaseAppLifecycleListener)var1.next()).onDeleted(this.name, this.options);
      }
   }

   public void addBackgroundStateChangeListener(FirebaseApp.BackgroundStateChangeListener var1) {
      this.checkNotDeleted();
      if (this.automaticResourceManagementEnabled.get() && BackgroundDetector.getInstance().isInBackground()) {
         var1.onBackgroundStateChanged(true);
      }

      this.backgroundStateChangeListeners.add(var1);
   }

   public void addLifecycleEventListener(FirebaseAppLifecycleListener var1) {
      this.checkNotDeleted();
      Preconditions.checkNotNull(var1);
      this.lifecycleListeners.add(var1);
   }

   public void delete() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield com/google/firebase/FirebaseApp.deleted Ljava/util/concurrent/atomic/AtomicBoolean;
      // 04: bipush 0
      // 05: bipush 1
      // 06: invokevirtual java/util/concurrent/atomic/AtomicBoolean.compareAndSet (ZZ)Z
      // 09: ifne 0d
      // 0c: return
      // 0d: getstatic com/google/firebase/FirebaseApp.LOCK Ljava/lang/Object;
      // 10: astore 1
      // 11: aload 1
      // 12: monitorenter
      // 13: getstatic com/google/firebase/FirebaseApp.INSTANCES Ljava/util/Map;
      // 16: aload 0
      // 17: getfield com/google/firebase/FirebaseApp.name Ljava/lang/String;
      // 1a: invokeinterface java/util/Map.remove (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 1f: pop
      // 20: aload 1
      // 21: monitorexit
      // 22: aload 0
      // 23: invokespecial com/google/firebase/FirebaseApp.notifyOnAppDeleted ()V
      // 26: return
      // 27: astore 2
      // 28: aload 1
      // 29: monitorexit
      // 2a: aload 2
      // 2b: athrow
   }

   @Override
   public boolean equals(Object var1) {
      return !(var1 instanceof FirebaseApp) ? false : this.name.equals(((FirebaseApp)var1).getName());
   }

   public <T> T get(Class<T> var1) {
      this.checkNotDeleted();
      return (T)this.componentRuntime.get(var1);
   }

   public Context getApplicationContext() {
      this.checkNotDeleted();
      return this.applicationContext;
   }

   public String getName() {
      this.checkNotDeleted();
      return this.name;
   }

   public FirebaseOptions getOptions() {
      this.checkNotDeleted();
      return this.options;
   }

   public String getPersistenceKey() {
      StringBuilder var1 = new StringBuilder();
      var1.append(Base64Utils.encodeUrlSafeNoPadding(this.getName().getBytes(Charset.defaultCharset())));
      var1.append("+");
      var1.append(Base64Utils.encodeUrlSafeNoPadding(this.getOptions().getApplicationId().getBytes(Charset.defaultCharset())));
      return var1.toString();
   }

   @Override
   public int hashCode() {
      return this.name.hashCode();
   }

   void initializeAllComponents() {
      this.componentRuntime.initializeAllComponentsForTests();
   }

   public boolean isDataCollectionDefaultEnabled() {
      this.checkNotDeleted();
      return this.dataCollectionConfigStorage.get().isEnabled();
   }

   public boolean isDefaultApp() {
      return "[DEFAULT]".equals(this.getName());
   }

   public void removeBackgroundStateChangeListener(FirebaseApp.BackgroundStateChangeListener var1) {
      this.checkNotDeleted();
      this.backgroundStateChangeListeners.remove(var1);
   }

   public void removeLifecycleEventListener(FirebaseAppLifecycleListener var1) {
      this.checkNotDeleted();
      Preconditions.checkNotNull(var1);
      this.lifecycleListeners.remove(var1);
   }

   public void setAutomaticResourceManagementEnabled(boolean var1) {
      this.checkNotDeleted();
      if (this.automaticResourceManagementEnabled.compareAndSet(var1 ^ true, var1)) {
         boolean var2 = BackgroundDetector.getInstance().isInBackground();
         if (var1 && var2) {
            this.notifyBackgroundStateChangeListeners(true);
         } else if (!var1 && var2) {
            this.notifyBackgroundStateChangeListeners(false);
         }
      }
   }

   public void setDataCollectionDefaultEnabled(Boolean var1) {
      this.checkNotDeleted();
      this.dataCollectionConfigStorage.get().setEnabled(var1);
   }

   @Deprecated
   public void setDataCollectionDefaultEnabled(boolean var1) {
      this.setDataCollectionDefaultEnabled(Boolean.valueOf(var1));
   }

   @Override
   public String toString() {
      return Objects.toStringHelper(this).add("name", this.name).add("options", this.options).toString();
   }

   public interface BackgroundStateChangeListener {
      void onBackgroundStateChanged(boolean var1);
   }

   private static class GlobalBackgroundStateListener implements BackgroundDetector.BackgroundStateChangeListener {
      private static AtomicReference<FirebaseApp.GlobalBackgroundStateListener> INSTANCE = new AtomicReference<>();

      private static void ensureBackgroundStateListenerRegistered(Context var0) {
         if (PlatformVersion.isAtLeastIceCreamSandwich() && var0.getApplicationContext() instanceof Application) {
            Application var1 = (Application)var0.getApplicationContext();
            if (INSTANCE.get() == null) {
               FirebaseApp.GlobalBackgroundStateListener var2 = new FirebaseApp.GlobalBackgroundStateListener();
               if (INSTANCE.compareAndSet(null, var2)) {
                  BackgroundDetector.initialize(var1);
                  BackgroundDetector.getInstance().addListener(var2);
               }
            }
         }
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      public void onBackgroundStateChanged(boolean var1) {
         Object var2 = FirebaseApp.LOCK;
         synchronized (var2){} // $VF: monitorenter 

         Throwable var10000;
         label166: {
            Iterator var25;
            try {
               ArrayList var3 = new ArrayList<>(FirebaseApp.INSTANCES.values());
               var25 = var3.iterator();
            } catch (Throwable var23) {
               var10000 = var23;
               boolean var10001 = false;
               break label166;
            }

            while (true) {
               try {
                  while (var25.hasNext()) {
                     FirebaseApp var4 = (FirebaseApp)var25.next();
                     if (var4.automaticResourceManagementEnabled.get()) {
                        var4.notifyBackgroundStateChangeListeners(var1);
                     }
                  }
               } catch (Throwable var24) {
                  var10000 = var24;
                  boolean var27 = false;
                  break;
               }

               try {
                  // $VF: monitorexit
                  return;
               } catch (Throwable var22) {
                  var10000 = var22;
                  boolean var28 = false;
                  break;
               }
            }
         }

         while (true) {
            Throwable var26 = var10000;

            try {
               // $VF: monitorexit
               throw var26;
            } catch (Throwable var21) {
               var10000 = var21;
               boolean var29 = false;
               continue;
            }
         }
      }
   }

   private static class UiExecutor implements Executor {
      private static final Handler HANDLER = new Handler(Looper.getMainLooper());

      private UiExecutor() {
      }

      @Override
      public void execute(Runnable var1) {
         HANDLER.post(var1);
      }
   }

   private static class UserUnlockReceiver extends BroadcastReceiver {
      private static AtomicReference<FirebaseApp.UserUnlockReceiver> INSTANCE = new AtomicReference<>();
      private final Context applicationContext;

      public UserUnlockReceiver(Context var1) {
         this.applicationContext = var1;
      }

      private static void ensureReceiverRegistered(Context var0) {
         if (INSTANCE.get() == null) {
            FirebaseApp.UserUnlockReceiver var1 = new FirebaseApp.UserUnlockReceiver(var0);
            if (INSTANCE.compareAndSet(null, var1)) {
               var0.registerReceiver(var1, new IntentFilter("android.intent.action.USER_UNLOCKED"));
            }
         }
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      public void onReceive(Context var1, Intent var2) {
         Object var23 = FirebaseApp.LOCK;
         synchronized (var23){} // $VF: monitorenter 

         label159: {
            Throwable var10000;
            label154: {
               try {
                  var24 = FirebaseApp.INSTANCES.values().iterator();
               } catch (Throwable var21) {
                  var10000 = var21;
                  boolean var10001 = false;
                  break label154;
               }

               while (true) {
                  try {
                     if (var24.hasNext()) {
                        ((FirebaseApp)var24.next()).initializeAllApis();
                        continue;
                     }
                  } catch (Throwable var22) {
                     var10000 = var22;
                     boolean var26 = false;
                     break;
                  }

                  try {
                     // $VF: monitorexit
                     break label159;
                  } catch (Throwable var20) {
                     var10000 = var20;
                     boolean var27 = false;
                     break;
                  }
               }
            }

            while (true) {
               Throwable var25 = var10000;

               try {
                  // $VF: monitorexit
                  throw var25;
               } catch (Throwable var19) {
                  var10000 = var19;
                  boolean var28 = false;
                  continue;
               }
            }
         }

         this.unregister();
      }

      public void unregister() {
         this.applicationContext.unregisterReceiver(this);
      }
   }
}
