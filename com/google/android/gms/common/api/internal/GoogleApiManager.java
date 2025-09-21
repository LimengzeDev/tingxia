package com.google.android.gms.common.api.internal;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Handler.Callback;
import android.util.Log;
import androidx.collection.ArraySet;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.HasApiKey;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.GmsClientSupervisor;
import com.google.android.gms.common.internal.MethodInvocation;
import com.google.android.gms.common.internal.RootTelemetryConfigManager;
import com.google.android.gms.common.internal.RootTelemetryConfiguration;
import com.google.android.gms.common.internal.TelemetryData;
import com.google.android.gms.common.internal.TelemetryLogging;
import com.google.android.gms.common.internal.TelemetryLoggingClient;
import com.google.android.gms.common.util.DeviceProperties;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.checkerframework.checker.initialization.qual.NotOnlyInitialized;

public class GoogleApiManager implements Callback {
   public static final Status zaa = new Status(4, "Sign-out occurred while this API call was in progress.");
   private static final Status zab = new Status(4, "The user must be signed in to make this API call.");
   private static final Object zac = new Object();
   private static GoogleApiManager zad;
   private long zae = 5000L;
   private long zaf = 120000L;
   private long zag = 10000L;
   private boolean zah = false;
   private TelemetryData zai;
   private TelemetryLoggingClient zaj;
   private final Context zak;
   private final GoogleApiAvailability zal;
   private final com.google.android.gms.common.internal.zal zam;
   private final AtomicInteger zan = new AtomicInteger(1);
   private final AtomicInteger zao = new AtomicInteger(0);
   private final Map<ApiKey<?>, zabq<?>> zap = new ConcurrentHashMap<>(5, 0.75F, 1);
   private zaae zaq = null;
   private final Set<ApiKey<?>> zar = new ArraySet();
   private final Set<ApiKey<?>> zas = new ArraySet();
   @NotOnlyInitialized
   private final Handler zat;
   private volatile boolean zau = true;

   private GoogleApiManager(Context var1, Looper var2, GoogleApiAvailability var3) {
      this.zak = var1;
      com.google.android.gms.internal.base.zaq var4 = new com.google.android.gms.internal.base.zaq(var2, this);
      this.zat = var4;
      this.zal = var3;
      this.zam = new com.google.android.gms.common.internal.zal(var3);
      if (DeviceProperties.isAuto(var1)) {
         this.zau = false;
      }

      var4.sendMessage(var4.obtainMessage(6));
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void reportSignOut() {
      Object var0 = zac;
      synchronized (var0){} // $VF: monitorenter 

      Throwable var10000;
      label128: {
         GoogleApiManager var1;
         try {
            var1 = zad;
         } catch (Throwable var21) {
            var10000 = var21;
            boolean var10001 = false;
            break label128;
         }

         if (var1 != null) {
            try {
               var1.zao.incrementAndGet();
               Handler var22 = var1.zat;
               var22.sendMessageAtFrontOfQueue(var22.obtainMessage(10));
            } catch (Throwable var20) {
               var10000 = var20;
               boolean var24 = false;
               break label128;
            }
         }

         label117:
         try {
            // $VF: monitorexit
            return;
         } catch (Throwable var19) {
            var10000 = var19;
            boolean var25 = false;
            break label117;
         }
      }

      while (true) {
         Throwable var23 = var10000;

         try {
            // $VF: monitorexit
            throw var23;
         } catch (Throwable var18) {
            var10000 = var18;
            boolean var26 = false;
            continue;
         }
      }
   }

   private static Status zaH(ApiKey<?> var0, ConnectionResult var1) {
      String var2 = var0.zab();
      String var4 = String.valueOf(var1);
      StringBuilder var3 = new StringBuilder(String.valueOf(var2).length() + 63 + String.valueOf(var4).length());
      var3.append("API: ");
      var3.append(var2);
      var3.append(" is not available on this device. Connection failed with: ");
      var3.append(var4);
      return new Status(var1, var3.toString());
   }

   private final zabq<?> zaI(GoogleApi<?> var1) {
      ApiKey var4 = var1.getApiKey();
      zabq var3 = this.zap.get(var4);
      zabq var2 = var3;
      if (var3 == null) {
         var2 = new zabq(this, var1);
         this.zap.put(var4, var2);
      }

      if (var2.zaz()) {
         this.zas.add(var4);
      }

      var2.zao();
      return var2;
   }

   private final TelemetryLoggingClient zaJ() {
      if (this.zaj == null) {
         this.zaj = TelemetryLogging.getClient(this.zak);
      }

      return this.zaj;
   }

   private final void zaK() {
      TelemetryData var1 = this.zai;
      if (var1 != null) {
         if (var1.zaa() > 0 || this.zaF()) {
            this.zaJ().log(var1);
         }

         this.zai = null;
      }
   }

   private final <T> void zaL(TaskCompletionSource<T> var1, int var2, GoogleApi var3) {
      if (var2 != 0) {
         zacd var6 = zacd.zaa(this, var2, var3.getApiKey());
         if (var6 != null) {
            Task var4 = var1.getTask();
            Handler var5 = this.zat;
            var5.getClass();
            var4.addOnCompleteListener(new zabk(var5), var6);
         }
      }
   }

   public static GoogleApiManager zal() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot read field "id" because the return value of "org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.getDirectNode(org.jetbrains.java.decompiler.modules.decompiler.stats.Statement)" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:179)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:112)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.getFinallyInformation(FinallyProcessor.java:136)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:85)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:178)
      //
      // Bytecode:
      // 00: getstatic com/google/android/gms/common/api/internal/GoogleApiManager.zac Ljava/lang/Object;
      // 03: astore 0
      // 04: aload 0
      // 05: monitorenter
      // 06: getstatic com/google/android/gms/common/api/internal/GoogleApiManager.zad Lcom/google/android/gms/common/api/internal/GoogleApiManager;
      // 09: ldc_w "Must guarantee manager is non-null before using getInstance"
      // 0c: invokestatic com/google/android/gms/common/internal/Preconditions.checkNotNull (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 0f: pop
      // 10: getstatic com/google/android/gms/common/api/internal/GoogleApiManager.zad Lcom/google/android/gms/common/api/internal/GoogleApiManager;
      // 13: astore 1
      // 14: aload 0
      // 15: monitorexit
      // 16: aload 1
      // 17: areturn
      // 18: astore 1
      // 19: aload 0
      // 1a: monitorexit
      // 1b: aload 1
      // 1c: athrow
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static GoogleApiManager zam(Context var0) {
      Object var1 = zac;
      synchronized (var1){} // $VF: monitorenter 

      Throwable var10000;
      label96: {
         try {
            if (zad == null) {
               Looper var2 = GmsClientSupervisor.getOrStartHandlerThread().getLooper();
               GoogleApiManager var3 = new GoogleApiManager(var0.getApplicationContext(), var2, GoogleApiAvailability.getInstance());
               zad = var3;
            }

            var16 = zad;
            // $VF: monitorexit
         } catch (Throwable var15) {
            var10000 = var15;
            boolean var10001 = false;
            break label96;
         }

         label93:
         try {
            return var16;
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var18 = false;
            break label93;
         }
      }

      while (true) {
         Throwable var17 = var10000;

         try {
            // $VF: monitorexit
            throw var17;
         } catch (Throwable var13) {
            var10000 = var13;
            boolean var19 = false;
            continue;
         }
      }
   }

   public final boolean handleMessage(Message var1) {
      int var2 = var1.what;
      long var3 = 300000L;
      ArrayList var6 = null;
      switch (var2) {
         case 1:
            if ((Boolean)var1.obj) {
               var3 = 10000L;
            }

            this.zag = var3;
            this.zat.removeMessages(12);

            for (ApiKey var22 : this.zap.keySet()) {
               Handler var36 = this.zat;
               var36.sendMessageDelayed(var36.obtainMessage(12, var22), this.zag);
            }
            break;
         case 2:
            zal var43 = (zal)var1.obj;

            for (ApiKey var40 : var43.zab()) {
               zabq var35 = this.zap.get(var40);
               if (var35 == null) {
                  var43.zac(var40, new ConnectionResult(13), null);
                  return true;
               }

               if (var35.zay()) {
                  var43.zac(var40, ConnectionResult.RESULT_SUCCESS, var35.zaf().getEndpointPackageName());
               } else {
                  ConnectionResult var21 = var35.zad();
                  if (var21 != null) {
                     var43.zac(var40, var21, null);
                  } else {
                     var35.zat(var43);
                     var35.zao();
                  }
               }
            }
            break;
         case 3:
            for (zabq var34 : this.zap.values()) {
               var34.zan();
               var34.zao();
            }
            break;
         case 4:
         case 8:
         case 13:
            zach var39 = (zach)var1.obj;
            zabq var33 = this.zap.get(var39.zac.getApiKey());
            zabq var19 = var33;
            if (var33 == null) {
               var19 = this.zaI(var39.zac);
            }

            if (var19.zaz() && this.zao.get() != var39.zab) {
               var39.zaa.zad(zaa);
               var19.zav();
            } else {
               var19.zap(var39.zaa);
            }
            break;
         case 5:
            var2 = var1.arg1;
            ConnectionResult var37 = (ConnectionResult)var1.obj;
            Iterator var8 = this.zap.values().iterator();

            do {
               var17 = var6;
               if (!var8.hasNext()) {
                  break;
               }

               var17 = (zabq)var8.next();
            } while (var17.zab() != var2);

            if (var17 != null) {
               if (var37.getErrorCode() == 13) {
                  String var31 = this.zal.getErrorString(var37.getErrorCode());
                  String var38 = var37.getErrorMessage();
                  StringBuilder var42 = new StringBuilder(String.valueOf(var31).length() + 69 + String.valueOf(var38).length());
                  var42.append("Error resolution was canceled by the user, original error message: ");
                  var42.append(var31);
                  var42.append(": ");
                  var42.append(var38);
                  zabq.zai(var17, new Status(17, var42.toString()));
               } else {
                  zabq.zai(var17, zaH(zabq.zag(var17), var37));
               }
            } else {
               StringBuilder var32 = new StringBuilder(76);
               var32.append("Could not find API instance ");
               var32.append(var2);
               var32.append(" while trying to fail enqueued calls.");
               Exception var18 = new Exception();
               Log.wtf("GoogleApiManager", var32.toString(), var18);
            }
            break;
         case 6:
            if (this.zak.getApplicationContext() instanceof Application) {
               BackgroundDetector.initialize((Application)this.zak.getApplicationContext());
               BackgroundDetector.getInstance().addListener(new zabl(this));
               if (!BackgroundDetector.getInstance().readCurrentStateIfPossible(true)) {
                  this.zag = 300000L;
               }
            }
            break;
         case 7:
            this.zaI((GoogleApi<?>)var1.obj);
            break;
         case 9:
            if (this.zap.containsKey(var1.obj)) {
               this.zap.get(var1.obj).zau();
            }
            break;
         case 10:
            for (ApiKey var29 : this.zas) {
               zabq var30 = this.zap.remove(var29);
               if (var30 != null) {
                  var30.zav();
               }
            }

            this.zas.clear();
            break;
         case 11:
            if (this.zap.containsKey(var1.obj)) {
               this.zap.get(var1.obj).zaw();
            }
            break;
         case 12:
            if (this.zap.containsKey(var1.obj)) {
               this.zap.get(var1.obj).zaA();
            }
            break;
         case 14:
            zaaf var15 = (zaaf)var1.obj;
            var6 = var15.zaa();
            if (!this.zap.containsKey(var6)) {
               var15.zab().setResult(false);
            } else {
               boolean var5 = zabq.zax(this.zap.get(var6), false);
               var15.zab().setResult(var5);
            }
            break;
         case 15:
            zabs var14 = (zabs)var1.obj;
            if (this.zap.containsKey(zabs.zab(var14))) {
               zabq.zal(this.zap.get(zabs.zab(var14)), var14);
            }
            break;
         case 16:
            zabs var13 = (zabs)var1.obj;
            if (this.zap.containsKey(zabs.zab(var13))) {
               zabq.zam(this.zap.get(zabs.zab(var13)), var13);
            }
            break;
         case 17:
            this.zaK();
            break;
         case 18:
            zace var11 = (zace)var1.obj;
            if (var11.zac == 0L) {
               TelemetryData var12 = new TelemetryData(var11.zab, Arrays.asList(var11.zaa));
               this.zaJ().log(var12);
            } else {
               TelemetryData var7 = this.zai;
               if (var7 != null) {
                  var6 = var7.zab();
                  if (var7.zaa() != var11.zab || var6 != null && var6.size() >= var11.zad) {
                     this.zat.removeMessages(17);
                     this.zaK();
                  } else {
                     this.zai.zac(var11.zaa);
                  }
               }

               if (this.zai == null) {
                  var6 = new ArrayList();
                  var6.add(var11.zaa);
                  this.zai = new TelemetryData(var11.zab, var6);
                  Handler var27 = this.zat;
                  var27.sendMessageDelayed(var27.obtainMessage(17), var11.zac);
               }
            }
            break;
         case 19:
            this.zah = false;
            break;
         default:
            var2 = var1.what;
            StringBuilder var10 = new StringBuilder(31);
            var10.append("Unknown message id: ");
            var10.append(var2);
            Log.w("GoogleApiManager", var10.toString());
            return false;
      }

      return true;
   }

   public final void zaA() {
      Handler var1 = this.zat;
      var1.sendMessage(var1.obtainMessage(3));
   }

   public final void zaB(GoogleApi<?> var1) {
      Handler var2 = this.zat;
      var2.sendMessage(var2.obtainMessage(7, var1));
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final void zaC(zaae var1) {
      Object var2 = zac;
      synchronized (var2){} // $VF: monitorenter 

      Throwable var10000;
      label96: {
         try {
            if (this.zaq != var1) {
               this.zaq = var1;
               this.zar.clear();
            }
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var10001 = false;
            break label96;
         }

         label93:
         try {
            this.zar.addAll(var1.zaa());
            // $VF: monitorexit
            return;
         } catch (Throwable var13) {
            var10000 = var13;
            boolean var16 = false;
            break label93;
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
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   final void zaD(zaae var1) {
      Object var2 = zac;
      synchronized (var2){} // $VF: monitorenter 

      Throwable var10000;
      label96: {
         try {
            if (this.zaq == var1) {
               this.zaq = null;
               this.zar.clear();
            }
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var10001 = false;
            break label96;
         }

         label93:
         try {
            // $VF: monitorexit
            return;
         } catch (Throwable var13) {
            var10000 = var13;
            boolean var16 = false;
            break label93;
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
   }

   final boolean zaF() {
      if (this.zah) {
         return false;
      } else {
         RootTelemetryConfiguration var2 = RootTelemetryConfigManager.getInstance().getConfig();
         if (var2 != null && !var2.getMethodInvocationTelemetryEnabled()) {
            return false;
         } else {
            int var1 = this.zam.zaa(this.zak, 203400000);
            return var1 == -1 || var1 == 0;
         }
      }
   }

   final boolean zaG(ConnectionResult var1, int var2) {
      return this.zal.zah(this.zak, var1, var2);
   }

   public final int zaa() {
      return this.zan.getAndIncrement();
   }

   final zabq zak(ApiKey<?> var1) {
      return this.zap.get(var1);
   }

   public final Task<Map<ApiKey<?>, String>> zao(Iterable<? extends HasApiKey<?>> var1) {
      zal var3 = new zal(var1);
      Handler var2 = this.zat;
      var2.sendMessage(var2.obtainMessage(2, var3));
      return var3.zaa();
   }

   public final Task<Boolean> zap(GoogleApi<?> var1) {
      zaaf var3 = new zaaf(var1.getApiKey());
      Handler var2 = this.zat;
      var2.sendMessage(var2.obtainMessage(14, var3));
      return var3.zab().getTask();
   }

   public final <O extends Api.ApiOptions> Task<Void> zaq(
      GoogleApi<O> var1, RegisterListenerMethod<Api.AnyClient, ?> var2, UnregisterListenerMethod<Api.AnyClient, ?> var3, Runnable var4
   ) {
      TaskCompletionSource var5 = new TaskCompletionSource();
      this.zaL(var5, var2.zaa(), var1);
      zaf var7 = new zaf(new zaci(var2, var3, var4), var5);
      Handler var6 = this.zat;
      var6.sendMessage(var6.obtainMessage(8, new zach(var7, this.zao.get(), var1)));
      return var5.getTask();
   }

   public final <O extends Api.ApiOptions> Task<Boolean> zar(GoogleApi<O> var1, ListenerHolder.ListenerKey var2, int var3) {
      TaskCompletionSource var4 = new TaskCompletionSource();
      this.zaL(var4, var3, var1);
      zah var6 = new zah(var2, var4);
      Handler var5 = this.zat;
      var5.sendMessage(var5.obtainMessage(13, new zach(var6, this.zao.get(), var1)));
      return var4.getTask();
   }

   public final <O extends Api.ApiOptions> void zaw(GoogleApi<O> var1, int var2, BaseImplementation.ApiMethodImpl<? extends Result, Api.AnyClient> var3) {
      zae var5 = new zae(var2, var3);
      Handler var4 = this.zat;
      var4.sendMessage(var4.obtainMessage(4, new zach(var5, this.zao.get(), var1)));
   }

   public final <O extends Api.ApiOptions, ResultT> void zax(
      GoogleApi<O> var1, int var2, TaskApiCall<Api.AnyClient, ResultT> var3, TaskCompletionSource<ResultT> var4, StatusExceptionMapper var5
   ) {
      this.zaL(var4, var3.zaa(), var1);
      zag var6 = new zag(var2, var3, var4, var5);
      Handler var7 = this.zat;
      var7.sendMessage(var7.obtainMessage(4, new zach(var6, this.zao.get(), var1)));
   }

   final void zay(MethodInvocation var1, int var2, long var3, int var5) {
      Handler var6 = this.zat;
      var6.sendMessage(var6.obtainMessage(18, new zace(var1, var2, var3, var5)));
   }

   public final void zaz(ConnectionResult var1, int var2) {
      if (!this.zaG(var1, var2)) {
         Handler var3 = this.zat;
         var3.sendMessage(var3.obtainMessage(5, var2, 0, var1));
      }
   }
}
