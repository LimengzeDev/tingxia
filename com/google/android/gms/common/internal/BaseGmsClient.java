package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.api.Scope;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

public abstract class BaseGmsClient<T extends IInterface> {
   public static final int CONNECT_STATE_CONNECTED = 4;
   public static final int CONNECT_STATE_DISCONNECTED = 1;
   public static final int CONNECT_STATE_DISCONNECTING = 5;
   public static final String DEFAULT_ACCOUNT = "<<default account>>";
   public static final String[] GOOGLE_PLUS_REQUIRED_FEATURES = new String[]{"service_esmobile", "service_googleme"};
   public static final String KEY_PENDING_INTENT = "pendingIntent";
   private static final Feature[] zze = new Feature[0];
   private volatile String zzA;
   private ConnectionResult zzB;
   private boolean zzC;
   private volatile zzj zzD;
   zzu zza;
   final Handler zzb;
   protected BaseGmsClient.ConnectionProgressReportCallbacks zzc;
   protected AtomicInteger zzd;
   private int zzf;
   private long zzg;
   private long zzh;
   private int zzi;
   private long zzj;
   private volatile String zzk = null;
   private final Context zzl;
   private final Looper zzm;
   private final GmsClientSupervisor zzn;
   private final GoogleApiAvailabilityLight zzo;
   private final Object zzp = new Object();
   private final Object zzq = new Object();
   private IGmsServiceBroker zzr;
   private T zzs;
   private final ArrayList<zzc<?>> zzt = new ArrayList<>();
   private zze zzu;
   private int zzv = 1;
   private final BaseGmsClient.BaseConnectionCallbacks zzw;
   private final BaseGmsClient.BaseOnConnectionFailedListener zzx;
   private final int zzy;
   private final String zzz;

   protected BaseGmsClient(
      Context var1,
      Handler var2,
      GmsClientSupervisor var3,
      GoogleApiAvailabilityLight var4,
      int var5,
      BaseGmsClient.BaseConnectionCallbacks var6,
      BaseGmsClient.BaseOnConnectionFailedListener var7
   ) {
      this.zzB = null;
      this.zzC = false;
      this.zzD = null;
      this.zzd = new AtomicInteger(0);
      Preconditions.checkNotNull(var1, "Context must not be null");
      this.zzl = var1;
      Preconditions.checkNotNull(var2, "Handler must not be null");
      this.zzb = var2;
      this.zzm = var2.getLooper();
      Preconditions.checkNotNull(var3, "Supervisor must not be null");
      this.zzn = var3;
      Preconditions.checkNotNull(var4, "API availability must not be null");
      this.zzo = var4;
      this.zzy = var5;
      this.zzw = var6;
      this.zzx = var7;
      this.zzz = null;
   }

   protected BaseGmsClient(
      Context var1, Looper var2, int var3, BaseGmsClient.BaseConnectionCallbacks var4, BaseGmsClient.BaseOnConnectionFailedListener var5, String var6
   ) {
      GmsClientSupervisor var7 = GmsClientSupervisor.getInstance(var1);
      GoogleApiAvailabilityLight var8 = GoogleApiAvailabilityLight.getInstance();
      Preconditions.checkNotNull(var4);
      Preconditions.checkNotNull(var5);
      this(var1, var2, var7, var8, var3, var4, var5, var6);
   }

   protected BaseGmsClient(
      Context var1,
      Looper var2,
      GmsClientSupervisor var3,
      GoogleApiAvailabilityLight var4,
      int var5,
      BaseGmsClient.BaseConnectionCallbacks var6,
      BaseGmsClient.BaseOnConnectionFailedListener var7,
      String var8
   ) {
      this.zzB = null;
      this.zzC = false;
      this.zzD = null;
      this.zzd = new AtomicInteger(0);
      Preconditions.checkNotNull(var1, "Context must not be null");
      this.zzl = var1;
      Preconditions.checkNotNull(var2, "Looper must not be null");
      this.zzm = var2;
      Preconditions.checkNotNull(var3, "Supervisor must not be null");
      this.zzn = var3;
      Preconditions.checkNotNull(var4, "API availability must not be null");
      this.zzo = var4;
      this.zzb = new zzb(this, var2);
      this.zzy = var5;
      this.zzw = var6;
      this.zzx = var7;
      this.zzz = var8;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private final void zzp(int var1, T var2) {
      boolean var5 = false;
      boolean var3;
      if (var1 != 4) {
         var3 = 0;
      } else {
         var3 = 1;
      }

      boolean var4;
      if (var2 == null) {
         var4 = false;
      } else {
         var4 = true;
      }

      if (var3 == var4) {
         var5 = true;
      }

      Preconditions.checkArgument(var5);
      Object var6 = this.zzp;
      synchronized (var6){} // $VF: monitorenter 

      Throwable var10000;
      label1418: {
         try {
            this.zzv = var1;
            this.zzs = (T)var2;
         } catch (Throwable var252) {
            var10000 = var252;
            boolean var10001 = false;
            break label1418;
         }

         IllegalStateException var270;
         label1423: {
            if (var1 == 1) {
               try {
                  var262 = this.zzu;
               } catch (Throwable var243) {
                  var10000 = var243;
                  boolean var288 = false;
                  break label1418;
               }

               if (var262 != null) {
                  try {
                     GmsClientSupervisor var276 = this.zzn;
                     String var271 = this.zza.zzc();
                     Preconditions.checkNotNull(var271);
                     var276.zzb(var271, this.zza.zzb(), this.zza.zza(), var262, this.zze(), this.zza.zzd());
                     this.zzu = null;
                  } catch (Throwable var242) {
                     var10000 = var242;
                     boolean var289 = false;
                     break label1418;
                  }
               }
            } else if (var1 != 2 && var1 != 3) {
               if (var1 == 4) {
                  try {
                     Preconditions.checkNotNull(var2);
                     this.onConnectedLocked((T)var2);
                  } catch (Throwable var248) {
                     var10000 = var248;
                     boolean var287 = false;
                     break label1418;
                  }
               }
            } else {
               label1424: {
                  try {
                     var256 = this.zzu;
                  } catch (Throwable var247) {
                     var10000 = var247;
                     boolean var278 = false;
                     break label1418;
                  }

                  if (var256 != null) {
                     zzu var8;
                     try {
                        var8 = this.zza;
                     } catch (Throwable var246) {
                        var10000 = var246;
                        boolean var279 = false;
                        break label1418;
                     }

                     if (var8 != null) {
                        try {
                           String var7 = var8.zzc();
                           String var9 = var8.zzb();
                           var1 = String.valueOf(var7).length();
                           var3 = String.valueOf(var9).length();
                           StringBuilder var272 = new StringBuilder(var1 + 70 + var3);
                           var272.append("Calling connect() while still connected, missing disconnect() for ");
                           var272.append(var7);
                           var272.append(" on ");
                           var272.append(var9);
                           Log.e("GmsClient", var272.toString());
                           GmsClientSupervisor var273 = this.zzn;
                           String var267 = this.zza.zzc();
                           Preconditions.checkNotNull(var267);
                           var273.zzb(var267, this.zza.zzb(), this.zza.zza(), var256, this.zze(), this.zza.zzd());
                           this.zzd.incrementAndGet();
                        } catch (Throwable var245) {
                           var10000 = var245;
                           boolean var280 = false;
                           break label1418;
                        }
                     }
                  }

                  label1400: {
                     try {
                        var268 = new zze(this, this.zzd.get());
                        this.zzu = var268;
                        if (this.zzv == 3 && this.getLocalStartServiceAction() != null) {
                           var257 = new zzu(
                              this.getContext().getPackageName(), this.getLocalStartServiceAction(), true, GmsClientSupervisor.getDefaultBindFlags(), false
                           );
                           break label1400;
                        }
                     } catch (Throwable var251) {
                        var10000 = var251;
                        boolean var281 = false;
                        break label1418;
                     }

                     try {
                        var257 = new zzu(
                           this.getStartServicePackage(),
                           this.getStartServiceAction(),
                           false,
                           GmsClientSupervisor.getDefaultBindFlags(),
                           this.getUseDynamicLookup()
                        );
                     } catch (Throwable var244) {
                        var10000 = var244;
                        boolean var282 = false;
                        break label1418;
                     }
                  }

                  label1420: {
                     try {
                        this.zza = var257;
                        if (var257.zzd() && this.getMinApkVersion() < 17895000) {
                           var270 = new IllegalStateException;
                           String var260 = String.valueOf(this.zza.zzc());
                           if (var260.length() != 0) {
                              var261 = "Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: "
                                 .concat(var260);
                              break label1423;
                           }
                           break label1420;
                        }
                     } catch (Throwable var250) {
                        var10000 = var250;
                        boolean var283 = false;
                        break label1418;
                     }

                     try {
                        GmsClientSupervisor var10 = this.zzn;
                        String var274 = this.zza.zzc();
                        Preconditions.checkNotNull(var274);
                        String var11 = this.zza.zzb();
                        var1 = this.zza.zza();
                        String var12 = this.zze();
                        var5 = this.zza.zzd();
                        Executor var258 = this.getBindServiceExecutor();
                        zzn var277 = new zzn(var274, var11, var1, var5);
                        if (!var10.zzc(var277, var268, var12, var258)) {
                           var274 = this.zza.zzc();
                           String var259 = this.zza.zzb();
                           var3 = String.valueOf(var274).length();
                           var1 = String.valueOf(var259).length();
                           StringBuilder var269 = new StringBuilder(var3 + 34 + var1);
                           var269.append("unable to connect to service: ");
                           var269.append(var274);
                           var269.append(" on ");
                           var269.append(var259);
                           Log.w("GmsClient", var269.toString());
                           this.zzl(16, null, this.zzd.get());
                        }
                        break label1424;
                     } catch (Throwable var249) {
                        var10000 = var249;
                        boolean var284 = false;
                        break label1418;
                     }
                  }

                  try {
                     var261 = new String(
                        "Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: "
                     );
                     break label1423;
                  } catch (Throwable var241) {
                     var10000 = var241;
                     boolean var285 = false;
                     break label1418;
                  }
               }
            }

            try {
               // $VF: monitorexit
               return;
            } catch (Throwable var240) {
               var10000 = var240;
               boolean var290 = false;
               break label1418;
            }
         }

         label1350:
         try {
            var270./* $VF: Unable to resugar constructor */<init>(var261);
            throw var270;
         } catch (Throwable var239) {
            var10000 = var239;
            boolean var286 = false;
            break label1350;
         }
      }

      while (true) {
         Throwable var263 = var10000;

         try {
            // $VF: monitorexit
            throw var263;
         } catch (Throwable var238) {
            var10000 = var238;
            boolean var291 = false;
            continue;
         }
      }
   }

   public void checkAvailabilityAndConnect() {
      int var1 = this.zzo.isGooglePlayServicesAvailable(this.zzl, this.getMinApkVersion());
      if (var1 != 0) {
         this.zzp(1, null);
         this.triggerNotAvailable(new BaseGmsClient.LegacyClientCallbackAdapter(this), var1, null);
      } else {
         this.connect(new BaseGmsClient.LegacyClientCallbackAdapter(this));
      }
   }

   protected final void checkConnected() {
      if (!this.isConnected()) {
         throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
      }
   }

   public void connect(BaseGmsClient.ConnectionProgressReportCallbacks var1) {
      Preconditions.checkNotNull(var1, "Connection progress callbacks cannot be null.");
      this.zzc = var1;
      this.zzp(2, null);
   }

   protected abstract T createServiceInterface(IBinder var1);

   public void disconnect() {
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
      // 00: aload 0
      // 01: getfield com/google/android/gms/common/internal/BaseGmsClient.zzd Ljava/util/concurrent/atomic/AtomicInteger;
      // 04: invokevirtual java/util/concurrent/atomic/AtomicInteger.incrementAndGet ()I
      // 07: pop
      // 08: aload 0
      // 09: getfield com/google/android/gms/common/internal/BaseGmsClient.zzt Ljava/util/ArrayList;
      // 0c: astore 4
      // 0e: aload 4
      // 10: monitorenter
      // 11: aload 0
      // 12: getfield com/google/android/gms/common/internal/BaseGmsClient.zzt Ljava/util/ArrayList;
      // 15: invokevirtual java/util/ArrayList.size ()I
      // 18: istore 2
      // 19: bipush 0
      // 1a: istore 1
      // 1b: iload 1
      // 1c: iload 2
      // 1d: if_icmpge 34
      // 20: aload 0
      // 21: getfield com/google/android/gms/common/internal/BaseGmsClient.zzt Ljava/util/ArrayList;
      // 24: iload 1
      // 25: invokevirtual java/util/ArrayList.get (I)Ljava/lang/Object;
      // 28: checkcast com/google/android/gms/common/internal/zzc
      // 2b: invokevirtual com/google/android/gms/common/internal/zzc.zzf ()V
      // 2e: iinc 1 1
      // 31: goto 1b
      // 34: aload 0
      // 35: getfield com/google/android/gms/common/internal/BaseGmsClient.zzt Ljava/util/ArrayList;
      // 38: invokevirtual java/util/ArrayList.clear ()V
      // 3b: aload 4
      // 3d: monitorexit
      // 3e: aload 0
      // 3f: getfield com/google/android/gms/common/internal/BaseGmsClient.zzq Ljava/lang/Object;
      // 42: astore 4
      // 44: aload 4
      // 46: monitorenter
      // 47: aload 0
      // 48: aconst_null
      // 49: putfield com/google/android/gms/common/internal/BaseGmsClient.zzr Lcom/google/android/gms/common/internal/IGmsServiceBroker;
      // 4c: aload 4
      // 4e: monitorexit
      // 4f: aload 0
      // 50: bipush 1
      // 51: aconst_null
      // 52: invokespecial com/google/android/gms/common/internal/BaseGmsClient.zzp (ILandroid/os/IInterface;)V
      // 55: return
      // 56: astore 3
      // 57: aload 4
      // 59: monitorexit
      // 5a: aload 3
      // 5b: athrow
      // 5c: astore 3
      // 5d: aload 4
      // 5f: monitorexit
      // 60: aload 3
      // 61: athrow
   }

   public void disconnect(String var1) {
      this.zzk = var1;
      this.disconnect();
   }

   public void dump(String param1, FileDescriptor param2, PrintWriter param3, String[] param4) {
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
      // 000: aload 0
      // 001: getfield com/google/android/gms/common/internal/BaseGmsClient.zzp Ljava/lang/Object;
      // 004: astore 4
      // 006: aload 4
      // 008: monitorenter
      // 009: aload 0
      // 00a: getfield com/google/android/gms/common/internal/BaseGmsClient.zzv I
      // 00d: istore 5
      // 00f: aload 0
      // 010: getfield com/google/android/gms/common/internal/BaseGmsClient.zzs Landroid/os/IInterface;
      // 013: astore 2
      // 014: aload 4
      // 016: monitorexit
      // 017: aload 0
      // 018: getfield com/google/android/gms/common/internal/BaseGmsClient.zzq Ljava/lang/Object;
      // 01b: astore 4
      // 01d: aload 4
      // 01f: monitorenter
      // 020: aload 0
      // 021: getfield com/google/android/gms/common/internal/BaseGmsClient.zzr Lcom/google/android/gms/common/internal/IGmsServiceBroker;
      // 024: astore 8
      // 026: aload 4
      // 028: monitorexit
      // 029: aload 3
      // 02a: aload 1
      // 02b: invokevirtual java/io/PrintWriter.append (Ljava/lang/CharSequence;)Ljava/io/PrintWriter;
      // 02e: ldc_w "mConnectState="
      // 031: invokevirtual java/io/PrintWriter.append (Ljava/lang/CharSequence;)Ljava/io/PrintWriter;
      // 034: pop
      // 035: iload 5
      // 037: bipush 1
      // 038: if_icmpeq 085
      // 03b: iload 5
      // 03d: bipush 2
      // 03e: if_icmpeq 07b
      // 041: iload 5
      // 043: bipush 3
      // 044: if_icmpeq 071
      // 047: iload 5
      // 049: bipush 4
      // 04a: if_icmpeq 067
      // 04d: iload 5
      // 04f: bipush 5
      // 050: if_icmpeq 05d
      // 053: aload 3
      // 054: ldc_w "UNKNOWN"
      // 057: invokevirtual java/io/PrintWriter.print (Ljava/lang/String;)V
      // 05a: goto 08c
      // 05d: aload 3
      // 05e: ldc_w "DISCONNECTING"
      // 061: invokevirtual java/io/PrintWriter.print (Ljava/lang/String;)V
      // 064: goto 08c
      // 067: aload 3
      // 068: ldc_w "CONNECTED"
      // 06b: invokevirtual java/io/PrintWriter.print (Ljava/lang/String;)V
      // 06e: goto 08c
      // 071: aload 3
      // 072: ldc_w "LOCAL_CONNECTING"
      // 075: invokevirtual java/io/PrintWriter.print (Ljava/lang/String;)V
      // 078: goto 08c
      // 07b: aload 3
      // 07c: ldc_w "REMOTE_CONNECTING"
      // 07f: invokevirtual java/io/PrintWriter.print (Ljava/lang/String;)V
      // 082: goto 08c
      // 085: aload 3
      // 086: ldc_w "DISCONNECTED"
      // 089: invokevirtual java/io/PrintWriter.print (Ljava/lang/String;)V
      // 08c: aload 3
      // 08d: ldc_w " mService="
      // 090: invokevirtual java/io/PrintWriter.append (Ljava/lang/CharSequence;)Ljava/io/PrintWriter;
      // 093: pop
      // 094: aload 2
      // 095: ifnonnull 0a3
      // 098: aload 3
      // 099: ldc_w "null"
      // 09c: invokevirtual java/io/PrintWriter.append (Ljava/lang/CharSequence;)Ljava/io/PrintWriter;
      // 09f: pop
      // 0a0: goto 0c1
      // 0a3: aload 3
      // 0a4: aload 0
      // 0a5: invokevirtual com/google/android/gms/common/internal/BaseGmsClient.getServiceDescriptor ()Ljava/lang/String;
      // 0a8: invokevirtual java/io/PrintWriter.append (Ljava/lang/CharSequence;)Ljava/io/PrintWriter;
      // 0ab: ldc_w "@"
      // 0ae: invokevirtual java/io/PrintWriter.append (Ljava/lang/CharSequence;)Ljava/io/PrintWriter;
      // 0b1: aload 2
      // 0b2: invokeinterface android/os/IInterface.asBinder ()Landroid/os/IBinder; 1
      // 0b7: invokestatic java/lang/System.identityHashCode (Ljava/lang/Object;)I
      // 0ba: invokestatic java/lang/Integer.toHexString (I)Ljava/lang/String;
      // 0bd: invokevirtual java/io/PrintWriter.append (Ljava/lang/CharSequence;)Ljava/io/PrintWriter;
      // 0c0: pop
      // 0c1: aload 3
      // 0c2: ldc_w " mServiceBroker="
      // 0c5: invokevirtual java/io/PrintWriter.append (Ljava/lang/CharSequence;)Ljava/io/PrintWriter;
      // 0c8: pop
      // 0c9: aload 8
      // 0cb: ifnonnull 0d8
      // 0ce: aload 3
      // 0cf: ldc_w "null"
      // 0d2: invokevirtual java/io/PrintWriter.println (Ljava/lang/String;)V
      // 0d5: goto 0ef
      // 0d8: aload 3
      // 0d9: ldc_w "IGmsServiceBroker@"
      // 0dc: invokevirtual java/io/PrintWriter.append (Ljava/lang/CharSequence;)Ljava/io/PrintWriter;
      // 0df: aload 8
      // 0e1: invokeinterface com/google/android/gms/common/internal/IGmsServiceBroker.asBinder ()Landroid/os/IBinder; 1
      // 0e6: invokestatic java/lang/System.identityHashCode (Ljava/lang/Object;)I
      // 0e9: invokestatic java/lang/Integer.toHexString (I)Ljava/lang/String;
      // 0ec: invokevirtual java/io/PrintWriter.println (Ljava/lang/String;)V
      // 0ef: new java/text/SimpleDateFormat
      // 0f2: dup
      // 0f3: ldc_w "yyyy-MM-dd HH:mm:ss.SSS"
      // 0f6: getstatic java/util/Locale.US Ljava/util/Locale;
      // 0f9: invokespecial java/text/SimpleDateFormat.<init> (Ljava/lang/String;Ljava/util/Locale;)V
      // 0fc: astore 2
      // 0fd: aload 0
      // 0fe: getfield com/google/android/gms/common/internal/BaseGmsClient.zzh J
      // 101: lconst_0
      // 102: lcmp
      // 103: ifle 15f
      // 106: aload 3
      // 107: aload 1
      // 108: invokevirtual java/io/PrintWriter.append (Ljava/lang/CharSequence;)Ljava/io/PrintWriter;
      // 10b: ldc_w "lastConnectedTime="
      // 10e: invokevirtual java/io/PrintWriter.append (Ljava/lang/CharSequence;)Ljava/io/PrintWriter;
      // 111: astore 4
      // 113: aload 0
      // 114: getfield com/google/android/gms/common/internal/BaseGmsClient.zzh J
      // 117: lstore 6
      // 119: aload 2
      // 11a: new java/util/Date
      // 11d: dup
      // 11e: lload 6
      // 120: invokespecial java/util/Date.<init> (J)V
      // 123: invokevirtual java/text/SimpleDateFormat.format (Ljava/util/Date;)Ljava/lang/String;
      // 126: astore 8
      // 128: new java/lang/StringBuilder
      // 12b: dup
      // 12c: aload 8
      // 12e: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 131: invokevirtual java/lang/String.length ()I
      // 134: bipush 21
      // 136: iadd
      // 137: invokespecial java/lang/StringBuilder.<init> (I)V
      // 13a: astore 9
      // 13c: aload 9
      // 13e: lload 6
      // 140: invokevirtual java/lang/StringBuilder.append (J)Ljava/lang/StringBuilder;
      // 143: pop
      // 144: aload 9
      // 146: ldc_w " "
      // 149: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 14c: pop
      // 14d: aload 9
      // 14f: aload 8
      // 151: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 154: pop
      // 155: aload 4
      // 157: aload 9
      // 159: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 15c: invokevirtual java/io/PrintWriter.println (Ljava/lang/String;)V
      // 15f: aload 0
      // 160: getfield com/google/android/gms/common/internal/BaseGmsClient.zzg J
      // 163: lconst_0
      // 164: lcmp
      // 165: ifle 20c
      // 168: aload 3
      // 169: aload 1
      // 16a: invokevirtual java/io/PrintWriter.append (Ljava/lang/CharSequence;)Ljava/io/PrintWriter;
      // 16d: ldc_w "lastSuspendedCause="
      // 170: invokevirtual java/io/PrintWriter.append (Ljava/lang/CharSequence;)Ljava/io/PrintWriter;
      // 173: pop
      // 174: aload 0
      // 175: getfield com/google/android/gms/common/internal/BaseGmsClient.zzf I
      // 178: istore 5
      // 17a: iload 5
      // 17c: bipush 1
      // 17d: if_icmpeq 1af
      // 180: iload 5
      // 182: bipush 2
      // 183: if_icmpeq 1a4
      // 186: iload 5
      // 188: bipush 3
      // 189: if_icmpeq 199
      // 18c: aload 3
      // 18d: iload 5
      // 18f: invokestatic java/lang/String.valueOf (I)Ljava/lang/String;
      // 192: invokevirtual java/io/PrintWriter.append (Ljava/lang/CharSequence;)Ljava/io/PrintWriter;
      // 195: pop
      // 196: goto 1b7
      // 199: aload 3
      // 19a: ldc_w "CAUSE_DEAD_OBJECT_EXCEPTION"
      // 19d: invokevirtual java/io/PrintWriter.append (Ljava/lang/CharSequence;)Ljava/io/PrintWriter;
      // 1a0: pop
      // 1a1: goto 1b7
      // 1a4: aload 3
      // 1a5: ldc_w "CAUSE_NETWORK_LOST"
      // 1a8: invokevirtual java/io/PrintWriter.append (Ljava/lang/CharSequence;)Ljava/io/PrintWriter;
      // 1ab: pop
      // 1ac: goto 1b7
      // 1af: aload 3
      // 1b0: ldc_w "CAUSE_SERVICE_DISCONNECTED"
      // 1b3: invokevirtual java/io/PrintWriter.append (Ljava/lang/CharSequence;)Ljava/io/PrintWriter;
      // 1b6: pop
      // 1b7: aload 3
      // 1b8: ldc_w " lastSuspendedTime="
      // 1bb: invokevirtual java/io/PrintWriter.append (Ljava/lang/CharSequence;)Ljava/io/PrintWriter;
      // 1be: astore 9
      // 1c0: aload 0
      // 1c1: getfield com/google/android/gms/common/internal/BaseGmsClient.zzg J
      // 1c4: lstore 6
      // 1c6: aload 2
      // 1c7: new java/util/Date
      // 1ca: dup
      // 1cb: lload 6
      // 1cd: invokespecial java/util/Date.<init> (J)V
      // 1d0: invokevirtual java/text/SimpleDateFormat.format (Ljava/util/Date;)Ljava/lang/String;
      // 1d3: astore 8
      // 1d5: new java/lang/StringBuilder
      // 1d8: dup
      // 1d9: aload 8
      // 1db: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 1de: invokevirtual java/lang/String.length ()I
      // 1e1: bipush 21
      // 1e3: iadd
      // 1e4: invokespecial java/lang/StringBuilder.<init> (I)V
      // 1e7: astore 4
      // 1e9: aload 4
      // 1eb: lload 6
      // 1ed: invokevirtual java/lang/StringBuilder.append (J)Ljava/lang/StringBuilder;
      // 1f0: pop
      // 1f1: aload 4
      // 1f3: ldc_w " "
      // 1f6: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 1f9: pop
      // 1fa: aload 4
      // 1fc: aload 8
      // 1fe: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 201: pop
      // 202: aload 9
      // 204: aload 4
      // 206: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 209: invokevirtual java/io/PrintWriter.println (Ljava/lang/String;)V
      // 20c: aload 0
      // 20d: getfield com/google/android/gms/common/internal/BaseGmsClient.zzj J
      // 210: lconst_0
      // 211: lcmp
      // 212: ifle 276
      // 215: aload 3
      // 216: aload 1
      // 217: invokevirtual java/io/PrintWriter.append (Ljava/lang/CharSequence;)Ljava/io/PrintWriter;
      // 21a: ldc_w "lastFailedStatus="
      // 21d: invokevirtual java/io/PrintWriter.append (Ljava/lang/CharSequence;)Ljava/io/PrintWriter;
      // 220: aload 0
      // 221: getfield com/google/android/gms/common/internal/BaseGmsClient.zzi I
      // 224: invokestatic com/google/android/gms/common/api/CommonStatusCodes.getStatusCodeString (I)Ljava/lang/String;
      // 227: invokevirtual java/io/PrintWriter.append (Ljava/lang/CharSequence;)Ljava/io/PrintWriter;
      // 22a: pop
      // 22b: aload 3
      // 22c: ldc_w " lastFailedTime="
      // 22f: invokevirtual java/io/PrintWriter.append (Ljava/lang/CharSequence;)Ljava/io/PrintWriter;
      // 232: astore 1
      // 233: aload 0
      // 234: getfield com/google/android/gms/common/internal/BaseGmsClient.zzj J
      // 237: lstore 6
      // 239: aload 2
      // 23a: new java/util/Date
      // 23d: dup
      // 23e: lload 6
      // 240: invokespecial java/util/Date.<init> (J)V
      // 243: invokevirtual java/text/SimpleDateFormat.format (Ljava/util/Date;)Ljava/lang/String;
      // 246: astore 3
      // 247: new java/lang/StringBuilder
      // 24a: dup
      // 24b: aload 3
      // 24c: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 24f: invokevirtual java/lang/String.length ()I
      // 252: bipush 21
      // 254: iadd
      // 255: invokespecial java/lang/StringBuilder.<init> (I)V
      // 258: astore 2
      // 259: aload 2
      // 25a: lload 6
      // 25c: invokevirtual java/lang/StringBuilder.append (J)Ljava/lang/StringBuilder;
      // 25f: pop
      // 260: aload 2
      // 261: ldc_w " "
      // 264: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 267: pop
      // 268: aload 2
      // 269: aload 3
      // 26a: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 26d: pop
      // 26e: aload 1
      // 26f: aload 2
      // 270: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 273: invokevirtual java/io/PrintWriter.println (Ljava/lang/String;)V
      // 276: return
      // 277: astore 1
      // 278: aload 4
      // 27a: monitorexit
      // 27b: aload 1
      // 27c: athrow
      // 27d: astore 1
      // 27e: aload 4
      // 280: monitorexit
      // 281: aload 1
      // 282: athrow
   }

   protected boolean enableLocalFallback() {
      return false;
   }

   public Account getAccount() {
      return null;
   }

   public Feature[] getApiFeatures() {
      return zze;
   }

   public final Feature[] getAvailableFeatures() {
      zzj var1 = this.zzD;
      return var1 == null ? null : var1.zzb;
   }

   protected Executor getBindServiceExecutor() {
      return null;
   }

   public Bundle getConnectionHint() {
      return null;
   }

   public final Context getContext() {
      return this.zzl;
   }

   public String getEndpointPackageName() {
      if (this.isConnected()) {
         zzu var1 = this.zza;
         if (var1 != null) {
            return var1.zzb();
         }
      }

      throw new RuntimeException("Failed to connect when checking package");
   }

   public int getGCoreServiceId() {
      return this.zzy;
   }

   protected Bundle getGetServiceRequestExtraArgs() {
      return new Bundle();
   }

   public String getLastDisconnectMessage() {
      return this.zzk;
   }

   protected String getLocalStartServiceAction() {
      return null;
   }

   public final Looper getLooper() {
      return this.zzm;
   }

   public int getMinApkVersion() {
      return GoogleApiAvailabilityLight.GOOGLE_PLAY_SERVICES_VERSION_CODE;
   }

   public void getRemoteService(IAccountAccessor param1, Set<Scope> param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: invokevirtual com/google/android/gms/common/internal/BaseGmsClient.getGetServiceRequestExtraArgs ()Landroid/os/Bundle;
      // 004: astore 3
      // 005: new com/google/android/gms/common/internal/GetServiceRequest
      // 008: dup
      // 009: aload 0
      // 00a: getfield com/google/android/gms/common/internal/BaseGmsClient.zzy I
      // 00d: aload 0
      // 00e: getfield com/google/android/gms/common/internal/BaseGmsClient.zzA Ljava/lang/String;
      // 011: invokespecial com/google/android/gms/common/internal/GetServiceRequest.<init> (ILjava/lang/String;)V
      // 014: astore 4
      // 016: aload 4
      // 018: aload 0
      // 019: getfield com/google/android/gms/common/internal/BaseGmsClient.zzl Landroid/content/Context;
      // 01c: invokevirtual android/content/Context.getPackageName ()Ljava/lang/String;
      // 01f: putfield com/google/android/gms/common/internal/GetServiceRequest.zzd Ljava/lang/String;
      // 022: aload 4
      // 024: aload 3
      // 025: putfield com/google/android/gms/common/internal/GetServiceRequest.zzg Landroid/os/Bundle;
      // 028: aload 2
      // 029: ifnull 043
      // 02c: aload 4
      // 02e: aload 2
      // 02f: aload 2
      // 030: invokeinterface java/util/Collection.size ()I 1
      // 035: anewarray 611
      // 038: invokeinterface java/util/Collection.toArray ([Ljava/lang/Object;)[Ljava/lang/Object; 2
      // 03d: checkcast [Lcom/google/android/gms/common/api/Scope;
      // 040: putfield com/google/android/gms/common/internal/GetServiceRequest.zzf [Lcom/google/android/gms/common/api/Scope;
      // 043: aload 0
      // 044: invokevirtual com/google/android/gms/common/internal/BaseGmsClient.requiresSignIn ()Z
      // 047: ifeq 07a
      // 04a: aload 0
      // 04b: invokevirtual com/google/android/gms/common/internal/BaseGmsClient.getAccount ()Landroid/accounts/Account;
      // 04e: astore 3
      // 04f: aload 3
      // 050: astore 2
      // 051: aload 3
      // 052: ifnonnull 062
      // 055: new android/accounts/Account
      // 058: dup
      // 059: ldc "<<default account>>"
      // 05b: ldc_w "com.google"
      // 05e: invokespecial android/accounts/Account.<init> (Ljava/lang/String;Ljava/lang/String;)V
      // 061: astore 2
      // 062: aload 4
      // 064: aload 2
      // 065: putfield com/google/android/gms/common/internal/GetServiceRequest.zzh Landroid/accounts/Account;
      // 068: aload 1
      // 069: ifnull 08a
      // 06c: aload 4
      // 06e: aload 1
      // 06f: invokeinterface com/google/android/gms/common/internal/IAccountAccessor.asBinder ()Landroid/os/IBinder; 1
      // 074: putfield com/google/android/gms/common/internal/GetServiceRequest.zze Landroid/os/IBinder;
      // 077: goto 08a
      // 07a: aload 0
      // 07b: invokevirtual com/google/android/gms/common/internal/BaseGmsClient.requiresAccount ()Z
      // 07e: ifeq 08a
      // 081: aload 4
      // 083: aload 0
      // 084: invokevirtual com/google/android/gms/common/internal/BaseGmsClient.getAccount ()Landroid/accounts/Account;
      // 087: putfield com/google/android/gms/common/internal/GetServiceRequest.zzh Landroid/accounts/Account;
      // 08a: aload 4
      // 08c: getstatic com/google/android/gms/common/internal/BaseGmsClient.zze [Lcom/google/android/gms/common/Feature;
      // 08f: putfield com/google/android/gms/common/internal/GetServiceRequest.zzi [Lcom/google/android/gms/common/Feature;
      // 092: aload 4
      // 094: aload 0
      // 095: invokevirtual com/google/android/gms/common/internal/BaseGmsClient.getApiFeatures ()[Lcom/google/android/gms/common/Feature;
      // 098: putfield com/google/android/gms/common/internal/GetServiceRequest.zzj [Lcom/google/android/gms/common/Feature;
      // 09b: aload 0
      // 09c: invokevirtual com/google/android/gms/common/internal/BaseGmsClient.usesClientTelemetry ()Z
      // 09f: ifeq 0a8
      // 0a2: aload 4
      // 0a4: bipush 1
      // 0a5: putfield com/google/android/gms/common/internal/GetServiceRequest.zzm Z
      // 0a8: aload 0
      // 0a9: getfield com/google/android/gms/common/internal/BaseGmsClient.zzq Ljava/lang/Object;
      // 0ac: astore 1
      // 0ad: aload 1
      // 0ae: monitorenter
      // 0af: aload 0
      // 0b0: getfield com/google/android/gms/common/internal/BaseGmsClient.zzr Lcom/google/android/gms/common/internal/IGmsServiceBroker;
      // 0b3: astore 3
      // 0b4: aload 3
      // 0b5: ifnull 0d4
      // 0b8: new com/google/android/gms/common/internal/zzd
      // 0bb: astore 2
      // 0bc: aload 2
      // 0bd: aload 0
      // 0be: aload 0
      // 0bf: getfield com/google/android/gms/common/internal/BaseGmsClient.zzd Ljava/util/concurrent/atomic/AtomicInteger;
      // 0c2: invokevirtual java/util/concurrent/atomic/AtomicInteger.get ()I
      // 0c5: invokespecial com/google/android/gms/common/internal/zzd.<init> (Lcom/google/android/gms/common/internal/BaseGmsClient;I)V
      // 0c8: aload 3
      // 0c9: aload 2
      // 0ca: aload 4
      // 0cc: invokeinterface com/google/android/gms/common/internal/IGmsServiceBroker.getService (Lcom/google/android/gms/common/internal/IGmsCallbacks;Lcom/google/android/gms/common/internal/GetServiceRequest;)V 3
      // 0d1: goto 0de
      // 0d4: ldc_w "GmsClient"
      // 0d7: ldc_w "mServiceBroker is null, client disconnected"
      // 0da: invokestatic android/util/Log.w (Ljava/lang/String;Ljava/lang/String;)I
      // 0dd: pop
      // 0de: aload 1
      // 0df: monitorexit
      // 0e0: return
      // 0e1: astore 2
      // 0e2: aload 1
      // 0e3: monitorexit
      // 0e4: aload 2
      // 0e5: athrow
      // 0e6: astore 1
      // 0e7: goto 0eb
      // 0ea: astore 1
      // 0eb: ldc_w "GmsClient"
      // 0ee: ldc_w "IGmsServiceBroker.getService failed"
      // 0f1: aload 1
      // 0f2: invokestatic android/util/Log.w (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
      // 0f5: pop
      // 0f6: aload 0
      // 0f7: bipush 8
      // 0f9: aconst_null
      // 0fa: aconst_null
      // 0fb: aload 0
      // 0fc: getfield com/google/android/gms/common/internal/BaseGmsClient.zzd Ljava/util/concurrent/atomic/AtomicInteger;
      // 0ff: invokevirtual java/util/concurrent/atomic/AtomicInteger.get ()I
      // 102: invokevirtual com/google/android/gms/common/internal/BaseGmsClient.onPostInitHandler (ILandroid/os/IBinder;Landroid/os/Bundle;I)V
      // 105: return
      // 106: astore 1
      // 107: aload 1
      // 108: athrow
      // 109: astore 1
      // 10a: ldc_w "GmsClient"
      // 10d: ldc_w "IGmsServiceBroker.getService failed"
      // 110: aload 1
      // 111: invokestatic android/util/Log.w (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
      // 114: pop
      // 115: aload 0
      // 116: bipush 3
      // 117: invokevirtual com/google/android/gms/common/internal/BaseGmsClient.triggerConnectionSuspended (I)V
      // 11a: return
   }

   protected Set<Scope> getScopes() {
      return Collections.emptySet();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final T getService() throws DeadObjectException {
      Object var1 = this.zzp;
      synchronized (var1){} // $VF: monitorenter 

      Throwable var10000;
      label92: {
         try {
            if (this.zzv != 5) {
               this.checkConnected();
               IInterface var16 = this.zzs;
               Preconditions.checkNotNull(var16, "Client is connected but service is null");
               // $VF: monitorexit
               return (T)var16;
            }
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var10001 = false;
            break label92;
         }

         label86:
         try {
            DeadObjectException var15 = new DeadObjectException();
            throw var15;
         } catch (Throwable var13) {
            var10000 = var13;
            boolean var17 = false;
            break label86;
         }
      }

      while (true) {
         Throwable var2 = var10000;

         try {
            // $VF: monitorexit
            throw var2;
         } catch (Throwable var12) {
            var10000 = var12;
            boolean var18 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public IBinder getServiceBrokerBinder() {
      Object var1 = this.zzq;
      synchronized (var1){} // $VF: monitorenter 

      Throwable var10000;
      label116: {
         IGmsServiceBroker var2;
         try {
            var2 = this.zzr;
         } catch (Throwable var22) {
            var10000 = var22;
            boolean var10001 = false;
            break label116;
         }

         if (var2 == null) {
            label110:
            try {
               // $VF: monitorexit
               return null;
            } catch (Throwable var20) {
               var10000 = var20;
               boolean var25 = false;
               break label110;
            }
         } else {
            label112:
            try {
               IBinder var24 = var2.asBinder();
               // $VF: monitorexit
               return var24;
            } catch (Throwable var21) {
               var10000 = var21;
               boolean var26 = false;
               break label112;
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

   protected abstract String getServiceDescriptor();

   public Intent getSignInIntent() {
      throw new UnsupportedOperationException("Not a sign in API");
   }

   protected abstract String getStartServiceAction();

   protected String getStartServicePackage() {
      return "com.google.android.gms";
   }

   public ConnectionTelemetryConfiguration getTelemetryConfiguration() {
      zzj var1 = this.zzD;
      return var1 == null ? null : var1.zzd;
   }

   protected boolean getUseDynamicLookup() {
      return this.getMinApkVersion() >= 211700000;
   }

   public boolean hasConnectionInfo() {
      return this.zzD != null;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean isConnected() {
      Object var2 = this.zzp;
      synchronized (var2){} // $VF: monitorenter 

      Throwable var10000;
      label101: {
         boolean var1;
         label100: {
            label99: {
               try {
                  if (this.zzv == 4) {
                     break label99;
                  }
               } catch (Throwable var15) {
                  var10000 = var15;
                  boolean var10001 = false;
                  break label101;
               }

               var1 = false;
               break label100;
            }

            var1 = true;
         }

         label93:
         try {
            // $VF: monitorexit
            return var1;
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var16 = false;
            break label93;
         }
      }

      while (true) {
         Throwable var3 = var10000;

         try {
            // $VF: monitorexit
            throw var3;
         } catch (Throwable var13) {
            var10000 = var13;
            boolean var17 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean isConnecting() {
      Object var4 = this.zzp;
      synchronized (var4){} // $VF: monitorenter 

      Throwable var10000;
      label111: {
         int var1;
         try {
            var1 = this.zzv;
         } catch (Throwable var17) {
            var10000 = var17;
            boolean var10001 = false;
            break label111;
         }

         boolean var3 = true;
         boolean var2 = var3;
         if (var1 != 2) {
            if (var1 == 3) {
               var2 = var3;
            } else {
               var2 = false;
            }
         }

         label102:
         try {
            // $VF: monitorexit
            return var2;
         } catch (Throwable var16) {
            var10000 = var16;
            boolean var18 = false;
            break label102;
         }
      }

      while (true) {
         Throwable var5 = var10000;

         try {
            // $VF: monitorexit
            throw var5;
         } catch (Throwable var15) {
            var10000 = var15;
            boolean var19 = false;
            continue;
         }
      }
   }

   protected void onConnectedLocked(T var1) {
      this.zzh = System.currentTimeMillis();
   }

   protected void onConnectionFailed(ConnectionResult var1) {
      this.zzi = var1.getErrorCode();
      this.zzj = System.currentTimeMillis();
   }

   protected void onConnectionSuspended(int var1) {
      this.zzf = var1;
      this.zzg = System.currentTimeMillis();
   }

   protected void onPostInitHandler(int var1, IBinder var2, Bundle var3, int var4) {
      Handler var5 = this.zzb;
      var5.sendMessage(var5.obtainMessage(1, var4, -1, new zzf(this, var1, var2, var3)));
   }

   public void onUserSignOut(BaseGmsClient.SignOutCallbacks var1) {
      var1.onSignOutComplete();
   }

   public boolean providesSignIn() {
      return false;
   }

   public boolean requiresAccount() {
      return false;
   }

   public boolean requiresGooglePlayServices() {
      return true;
   }

   public boolean requiresSignIn() {
      return false;
   }

   public void setAttributionTag(String var1) {
      this.zzA = var1;
   }

   public void triggerConnectionSuspended(int var1) {
      Handler var2 = this.zzb;
      var2.sendMessage(var2.obtainMessage(6, this.zzd.get(), var1));
   }

   protected void triggerNotAvailable(BaseGmsClient.ConnectionProgressReportCallbacks var1, int var2, PendingIntent var3) {
      Preconditions.checkNotNull(var1, "Connection progress callbacks cannot be null.");
      this.zzc = var1;
      Handler var4 = this.zzb;
      var4.sendMessage(var4.obtainMessage(3, this.zzd.get(), var2, var3));
   }

   public boolean usesClientTelemetry() {
      return false;
   }

   protected final String zze() {
      String var2 = this.zzz;
      String var1 = var2;
      if (var2 == null) {
         var1 = this.zzl.getClass().getName();
      }

      return var1;
   }

   protected final void zzl(int var1, Bundle var2, int var3) {
      Handler var4 = this.zzb;
      var4.sendMessage(var4.obtainMessage(7, var3, -1, new zzg(this, var1, null)));
   }

   public interface BaseConnectionCallbacks {
      int CAUSE_DEAD_OBJECT_EXCEPTION = 3;
      int CAUSE_SERVICE_DISCONNECTED = 1;

      void onConnected(Bundle var1);

      void onConnectionSuspended(int var1);
   }

   public interface BaseOnConnectionFailedListener {
      void onConnectionFailed(ConnectionResult var1);
   }

   public interface ConnectionProgressReportCallbacks {
      void onReportServiceBinding(ConnectionResult var1);
   }

   protected class LegacyClientCallbackAdapter implements BaseGmsClient.ConnectionProgressReportCallbacks {
      final BaseGmsClient zza;

      public LegacyClientCallbackAdapter(BaseGmsClient var1) {
         this.zza = var1;
      }

      @Override
      public final void onReportServiceBinding(ConnectionResult var1) {
         if (var1.isSuccess()) {
            BaseGmsClient var2 = this.zza;
            var2.getRemoteService(null, var2.getScopes());
         } else {
            if (this.zza.zzx != null) {
               this.zza.zzx.onConnectionFailed(var1);
            }
         }
      }
   }

   public interface SignOutCallbacks {
      void onSignOutComplete();
   }
}
