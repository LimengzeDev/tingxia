package com.google.android.gms.common.api;

import android.accounts.Account;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.collection.ArrayMap;
import androidx.fragment.app.FragmentActivity;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.internal.BaseImplementation;
import com.google.android.gms.common.api.internal.LifecycleActivity;
import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.common.api.internal.SignInConnectionListener;
import com.google.android.gms.common.api.internal.zada;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.signin.SignInOptions;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.TimeUnit;

@Deprecated
public abstract class GoogleApiClient {
   public static final String DEFAULT_ACCOUNT = "<<default account>>";
   public static final int SIGN_IN_MODE_OPTIONAL = 2;
   public static final int SIGN_IN_MODE_REQUIRED = 1;
   private static final Set<GoogleApiClient> zaa = Collections.newSetFromMap(new WeakHashMap<>());

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void dumpAll(String var0, FileDescriptor var1, PrintWriter var2, String[] var3) {
      Set var5 = zaa;
      synchronized (var5){} // $VF: monitorenter 

      Throwable var10000;
      label155: {
         Iterator var6;
         String var8;
         try {
            var8 = String.valueOf(var0).concat("  ");
            var6 = var5.iterator();
         } catch (Throwable var28) {
            var10000 = var28;
            boolean var10001 = false;
            break label155;
         }

         int var4 = 0;

         while (true) {
            try {
               if (!var6.hasNext()) {
                  break;
               }

               GoogleApiClient var7 = (GoogleApiClient)var6.next();
               var2.append(var0).append("GoogleApiClient#").println(var4);
               var7.dump(var8, var1, var2, var3);
            } catch (Throwable var27) {
               var10000 = var27;
               boolean var30 = false;
               break label155;
            }

            var4++;
         }

         label139:
         try {
            // $VF: monitorexit
            return;
         } catch (Throwable var26) {
            var10000 = var26;
            boolean var31 = false;
            break label139;
         }
      }

      while (true) {
         Throwable var29 = var10000;

         try {
            // $VF: monitorexit
            throw var29;
         } catch (Throwable var25) {
            var10000 = var25;
            boolean var32 = false;
            continue;
         }
      }
   }

   public static Set<GoogleApiClient> getAllClients() {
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
      // 0: getstatic com/google/android/gms/common/api/GoogleApiClient.zaa Ljava/util/Set;
      // 3: astore 1
      // 4: aload 1
      // 5: monitorenter
      // 6: aload 1
      // 7: monitorexit
      // 8: aload 1
      // 9: areturn
      // a: astore 0
      // b: aload 1
      // c: monitorexit
      // d: aload 0
      // e: athrow
   }

   public abstract ConnectionResult blockingConnect();

   public abstract ConnectionResult blockingConnect(long var1, TimeUnit var3);

   public abstract PendingResult<Status> clearDefaultAccountAndReconnect();

   public abstract void connect();

   public void connect(int var1) {
      throw new UnsupportedOperationException();
   }

   public abstract void disconnect();

   public abstract void dump(String var1, FileDescriptor var2, PrintWriter var3, String[] var4);

   public <A extends Api.AnyClient, R extends Result, T extends BaseImplementation.ApiMethodImpl<R, A>> T enqueue(T var1) {
      throw new UnsupportedOperationException();
   }

   public <A extends Api.AnyClient, T extends BaseImplementation.ApiMethodImpl<? extends Result, A>> T execute(T var1) {
      throw new UnsupportedOperationException();
   }

   public <C extends Api.Client> C getClient(Api.AnyClientKey<C> var1) {
      throw new UnsupportedOperationException();
   }

   public abstract ConnectionResult getConnectionResult(Api<?> var1);

   public Context getContext() {
      throw new UnsupportedOperationException();
   }

   public Looper getLooper() {
      throw new UnsupportedOperationException();
   }

   public boolean hasApi(Api<?> var1) {
      throw new UnsupportedOperationException();
   }

   public abstract boolean hasConnectedApi(Api<?> var1);

   public abstract boolean isConnected();

   public abstract boolean isConnecting();

   public abstract boolean isConnectionCallbacksRegistered(GoogleApiClient.ConnectionCallbacks var1);

   public abstract boolean isConnectionFailedListenerRegistered(GoogleApiClient.OnConnectionFailedListener var1);

   public boolean maybeSignIn(SignInConnectionListener var1) {
      throw new UnsupportedOperationException();
   }

   public void maybeSignOut() {
      throw new UnsupportedOperationException();
   }

   public abstract void reconnect();

   public abstract void registerConnectionCallbacks(GoogleApiClient.ConnectionCallbacks var1);

   public abstract void registerConnectionFailedListener(GoogleApiClient.OnConnectionFailedListener var1);

   public <L> ListenerHolder<L> registerListener(L var1) {
      throw new UnsupportedOperationException();
   }

   public abstract void stopAutoManage(FragmentActivity var1);

   public abstract void unregisterConnectionCallbacks(GoogleApiClient.ConnectionCallbacks var1);

   public abstract void unregisterConnectionFailedListener(GoogleApiClient.OnConnectionFailedListener var1);

   public void zao(zada var1) {
      throw new UnsupportedOperationException();
   }

   public void zap(zada var1) {
      throw new UnsupportedOperationException();
   }

   @Deprecated
   public static final class Builder {
      private Account zaa;
      private final Set<Scope> zab = new HashSet<>();
      private final Set<Scope> zac = new HashSet<>();
      private int zad;
      private View zae;
      private String zaf;
      private String zag;
      private final Map<Api<?>, com.google.android.gms.common.internal.zab> zah = new ArrayMap();
      private final Context zai;
      private final Map<Api<?>, Api.ApiOptions> zaj = new ArrayMap();
      private LifecycleActivity zak;
      private int zal = -1;
      private GoogleApiClient.OnConnectionFailedListener zam;
      private Looper zan;
      private GoogleApiAvailability zao = GoogleApiAvailability.getInstance();
      private Api.AbstractClientBuilder<? extends com.google.android.gms.signin.zae, SignInOptions> zap = com.google.android.gms.signin.zad.zac;
      private final ArrayList<GoogleApiClient.ConnectionCallbacks> zaq = new ArrayList<>();
      private final ArrayList<GoogleApiClient.OnConnectionFailedListener> zar = new ArrayList<>();

      public Builder(Context var1) {
         this.zai = var1;
         this.zan = var1.getMainLooper();
         this.zaf = var1.getPackageName();
         this.zag = var1.getClass().getName();
      }

      public Builder(Context var1, GoogleApiClient.ConnectionCallbacks var2, GoogleApiClient.OnConnectionFailedListener var3) {
         this(var1);
         Preconditions.checkNotNull(var2, "Must provide a connected listener");
         this.zaq.add(var2);
         Preconditions.checkNotNull(var3, "Must provide a connection failed listener");
         this.zar.add(var3);
      }

      private final <O extends Api.ApiOptions> void zab(Api<O> var1, O var2, Scope... var3) {
         HashSet var6 = new HashSet<>(Preconditions.checkNotNull(var1.zac(), "Base client builder must not be null").getImpliedScopes(var2));
         int var5 = var3.length;

         for (int var4 = 0; var4 < var5; var4++) {
            var6.add(var3[var4]);
         }

         this.zah.put(var1, new com.google.android.gms.common.internal.zab(var6));
      }

      public GoogleApiClient.Builder addApi(Api<? extends Api.ApiOptions.NotRequiredOptions> var1) {
         Preconditions.checkNotNull(var1, "Api must not be null");
         this.zaj.put(var1, null);
         List var2 = Preconditions.checkNotNull(var1.zac(), "Base client builder must not be null").getImpliedScopes(null);
         this.zac.addAll(var2);
         this.zab.addAll(var2);
         return this;
      }

      public <O extends Api.ApiOptions.HasOptions> GoogleApiClient.Builder addApi(Api<O> var1, O var2) {
         Preconditions.checkNotNull(var1, "Api must not be null");
         Preconditions.checkNotNull(var2, "Null options are not permitted for this Api");
         this.zaj.put(var1, var2);
         List var3 = Preconditions.checkNotNull(var1.zac(), "Base client builder must not be null").getImpliedScopes(var2);
         this.zac.addAll(var3);
         this.zab.addAll(var3);
         return this;
      }

      public <O extends Api.ApiOptions.HasOptions> GoogleApiClient.Builder addApiIfAvailable(Api<O> var1, O var2, Scope... var3) {
         Preconditions.checkNotNull(var1, "Api must not be null");
         Preconditions.checkNotNull(var2, "Null options are not permitted for this Api");
         this.zaj.put(var1, var2);
         this.zab(var1, var2, var3);
         return this;
      }

      public <T extends Api.ApiOptions.NotRequiredOptions> GoogleApiClient.Builder addApiIfAvailable(
         Api<? extends Api.ApiOptions.NotRequiredOptions> var1, Scope... var2
      ) {
         Preconditions.checkNotNull(var1, "Api must not be null");
         this.zaj.put(var1, null);
         this.zab(var1, null, var2);
         return this;
      }

      public GoogleApiClient.Builder addConnectionCallbacks(GoogleApiClient.ConnectionCallbacks var1) {
         Preconditions.checkNotNull(var1, "Listener must not be null");
         this.zaq.add(var1);
         return this;
      }

      public GoogleApiClient.Builder addOnConnectionFailedListener(GoogleApiClient.OnConnectionFailedListener var1) {
         Preconditions.checkNotNull(var1, "Listener must not be null");
         this.zar.add(var1);
         return this;
      }

      public GoogleApiClient.Builder addScope(Scope var1) {
         Preconditions.checkNotNull(var1, "Scope must not be null");
         this.zab.add(var1);
         return this;
      }

      public GoogleApiClient build() {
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
         // 001: getfield com/google/android/gms/common/api/GoogleApiClient$Builder.zaj Ljava/util/Map;
         // 004: invokeinterface java/util/Map.isEmpty ()Z 1
         // 009: bipush 1
         // 00a: ixor
         // 00b: ldc "must call addApi() to add at least one API"
         // 00d: invokestatic com/google/android/gms/common/internal/Preconditions.checkArgument (ZLjava/lang/Object;)V
         // 010: aload 0
         // 011: invokevirtual com/google/android/gms/common/api/GoogleApiClient$Builder.zaa ()Lcom/google/android/gms/common/internal/ClientSettings;
         // 014: astore 9
         // 016: aload 9
         // 018: invokevirtual com/google/android/gms/common/internal/ClientSettings.zad ()Ljava/util/Map;
         // 01b: astore 10
         // 01d: new androidx/collection/ArrayMap
         // 020: dup
         // 021: invokespecial androidx/collection/ArrayMap.<init> ()V
         // 024: astore 8
         // 026: new androidx/collection/ArrayMap
         // 029: dup
         // 02a: invokespecial androidx/collection/ArrayMap.<init> ()V
         // 02d: astore 7
         // 02f: new java/util/ArrayList
         // 032: dup
         // 033: invokespecial java/util/ArrayList.<init> ()V
         // 036: astore 6
         // 038: aload 0
         // 039: getfield com/google/android/gms/common/api/GoogleApiClient$Builder.zaj Ljava/util/Map;
         // 03c: invokeinterface java/util/Map.keySet ()Ljava/util/Set; 1
         // 041: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
         // 046: astore 11
         // 048: aconst_null
         // 049: astore 4
         // 04b: bipush 0
         // 04c: istore 2
         // 04d: aload 11
         // 04f: invokeinterface java/util/Iterator.hasNext ()Z 1
         // 054: ifeq 15a
         // 057: aload 11
         // 059: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
         // 05e: checkcast com/google/android/gms/common/api/Api
         // 061: astore 5
         // 063: aload 0
         // 064: getfield com/google/android/gms/common/api/GoogleApiClient$Builder.zaj Ljava/util/Map;
         // 067: aload 5
         // 069: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
         // 06e: astore 13
         // 070: aload 10
         // 072: aload 5
         // 074: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
         // 079: ifnull 081
         // 07c: bipush 1
         // 07d: istore 3
         // 07e: goto 083
         // 081: bipush 0
         // 082: istore 3
         // 083: aload 8
         // 085: aload 5
         // 087: iload 3
         // 088: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
         // 08b: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
         // 090: pop
         // 091: new com/google/android/gms/common/api/internal/zat
         // 094: dup
         // 095: aload 5
         // 097: iload 3
         // 098: invokespecial com/google/android/gms/common/api/internal/zat.<init> (Lcom/google/android/gms/common/api/Api;Z)V
         // 09b: astore 14
         // 09d: aload 6
         // 09f: aload 14
         // 0a1: invokevirtual java/util/ArrayList.add (Ljava/lang/Object;)Z
         // 0a4: pop
         // 0a5: aload 5
         // 0a7: invokevirtual com/google/android/gms/common/api/Api.zaa ()Lcom/google/android/gms/common/api/Api$AbstractClientBuilder;
         // 0aa: invokestatic com/google/android/gms/common/internal/Preconditions.checkNotNull (Ljava/lang/Object;)Ljava/lang/Object;
         // 0ad: checkcast com/google/android/gms/common/api/Api$AbstractClientBuilder
         // 0b0: astore 12
         // 0b2: aload 12
         // 0b4: aload 0
         // 0b5: getfield com/google/android/gms/common/api/GoogleApiClient$Builder.zai Landroid/content/Context;
         // 0b8: aload 0
         // 0b9: getfield com/google/android/gms/common/api/GoogleApiClient$Builder.zan Landroid/os/Looper;
         // 0bc: aload 9
         // 0be: aload 13
         // 0c0: aload 14
         // 0c2: aload 14
         // 0c4: invokevirtual com/google/android/gms/common/api/Api$AbstractClientBuilder.buildClient (Landroid/content/Context;Landroid/os/Looper;Lcom/google/android/gms/common/internal/ClientSettings;Ljava/lang/Object;Lcom/google/android/gms/common/api/GoogleApiClient$ConnectionCallbacks;Lcom/google/android/gms/common/api/GoogleApiClient$OnConnectionFailedListener;)Lcom/google/android/gms/common/api/Api$Client;
         // 0c7: astore 14
         // 0c9: aload 7
         // 0cb: aload 5
         // 0cd: invokevirtual com/google/android/gms/common/api/Api.zab ()Lcom/google/android/gms/common/api/Api$AnyClientKey;
         // 0d0: aload 14
         // 0d2: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
         // 0d7: pop
         // 0d8: iload 2
         // 0d9: istore 1
         // 0da: aload 12
         // 0dc: invokevirtual com/google/android/gms/common/api/Api$BaseClientBuilder.getPriority ()I
         // 0df: bipush 1
         // 0e0: if_icmpne 0ef
         // 0e3: aload 13
         // 0e5: ifnull 0ed
         // 0e8: bipush 1
         // 0e9: istore 1
         // 0ea: goto 0ef
         // 0ed: bipush 0
         // 0ee: istore 1
         // 0ef: iload 1
         // 0f0: istore 2
         // 0f1: aload 14
         // 0f3: invokeinterface com/google/android/gms/common/api/Api$Client.providesSignIn ()Z 1
         // 0f8: ifeq 04d
         // 0fb: aload 4
         // 0fd: ifnonnull 109
         // 100: aload 5
         // 102: astore 4
         // 104: iload 1
         // 105: istore 2
         // 106: goto 04d
         // 109: aload 5
         // 10b: invokevirtual com/google/android/gms/common/api/Api.zad ()Ljava/lang/String;
         // 10e: astore 5
         // 110: aload 4
         // 112: invokevirtual com/google/android/gms/common/api/Api.zad ()Ljava/lang/String;
         // 115: astore 6
         // 117: new java/lang/StringBuilder
         // 11a: dup
         // 11b: aload 5
         // 11d: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
         // 120: invokevirtual java/lang/String.length ()I
         // 123: bipush 21
         // 125: iadd
         // 126: aload 6
         // 128: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
         // 12b: invokevirtual java/lang/String.length ()I
         // 12e: iadd
         // 12f: invokespecial java/lang/StringBuilder.<init> (I)V
         // 132: astore 4
         // 134: aload 4
         // 136: aload 5
         // 138: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // 13b: pop
         // 13c: aload 4
         // 13e: ldc_w " cannot be used with "
         // 141: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // 144: pop
         // 145: aload 4
         // 147: aload 6
         // 149: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // 14c: pop
         // 14d: new java/lang/IllegalStateException
         // 150: dup
         // 151: aload 4
         // 153: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // 156: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
         // 159: athrow
         // 15a: aload 4
         // 15c: ifnull 1e8
         // 15f: iload 2
         // 160: ifne 1a6
         // 163: aload 0
         // 164: getfield com/google/android/gms/common/api/GoogleApiClient$Builder.zaa Landroid/accounts/Account;
         // 167: ifnonnull 16f
         // 16a: bipush 1
         // 16b: istore 3
         // 16c: goto 171
         // 16f: bipush 0
         // 170: istore 3
         // 171: iload 3
         // 172: ldc_w "Must not set an account in GoogleApiClient.Builder when using %s. Set account in GoogleSignInOptions.Builder instead"
         // 175: bipush 1
         // 176: anewarray 4
         // 179: dup
         // 17a: bipush 0
         // 17b: aload 4
         // 17d: invokevirtual com/google/android/gms/common/api/Api.zad ()Ljava/lang/String;
         // 180: aastore
         // 181: invokestatic com/google/android/gms/common/internal/Preconditions.checkState (ZLjava/lang/String;[Ljava/lang/Object;)V
         // 184: aload 0
         // 185: getfield com/google/android/gms/common/api/GoogleApiClient$Builder.zab Ljava/util/Set;
         // 188: aload 0
         // 189: getfield com/google/android/gms/common/api/GoogleApiClient$Builder.zac Ljava/util/Set;
         // 18c: invokeinterface java/util/Set.equals (Ljava/lang/Object;)Z 2
         // 191: ldc_w "Must not set scopes in GoogleApiClient.Builder when using %s. Set account in GoogleSignInOptions.Builder instead."
         // 194: bipush 1
         // 195: anewarray 4
         // 198: dup
         // 199: bipush 0
         // 19a: aload 4
         // 19c: invokevirtual com/google/android/gms/common/api/Api.zad ()Ljava/lang/String;
         // 19f: aastore
         // 1a0: invokestatic com/google/android/gms/common/internal/Preconditions.checkState (ZLjava/lang/String;[Ljava/lang/Object;)V
         // 1a3: goto 1e8
         // 1a6: aload 4
         // 1a8: invokevirtual com/google/android/gms/common/api/Api.zad ()Ljava/lang/String;
         // 1ab: astore 4
         // 1ad: new java/lang/StringBuilder
         // 1b0: dup
         // 1b1: aload 4
         // 1b3: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
         // 1b6: invokevirtual java/lang/String.length ()I
         // 1b9: bipush 82
         // 1bb: iadd
         // 1bc: invokespecial java/lang/StringBuilder.<init> (I)V
         // 1bf: astore 5
         // 1c1: aload 5
         // 1c3: ldc_w "With using "
         // 1c6: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // 1c9: pop
         // 1ca: aload 5
         // 1cc: aload 4
         // 1ce: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // 1d1: pop
         // 1d2: aload 5
         // 1d4: ldc_w ", GamesOptions can only be specified within GoogleSignInOptions.Builder"
         // 1d7: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // 1da: pop
         // 1db: new java/lang/IllegalStateException
         // 1de: dup
         // 1df: aload 5
         // 1e1: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // 1e4: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
         // 1e7: athrow
         // 1e8: aload 7
         // 1ea: invokeinterface java/util/Map.values ()Ljava/util/Collection; 1
         // 1ef: bipush 1
         // 1f0: invokestatic com/google/android/gms/common/api/internal/zabe.zad (Ljava/lang/Iterable;Z)I
         // 1f3: istore 1
         // 1f4: new com/google/android/gms/common/api/internal/zabe
         // 1f7: dup
         // 1f8: aload 0
         // 1f9: getfield com/google/android/gms/common/api/GoogleApiClient$Builder.zai Landroid/content/Context;
         // 1fc: new java/util/concurrent/locks/ReentrantLock
         // 1ff: dup
         // 200: invokespecial java/util/concurrent/locks/ReentrantLock.<init> ()V
         // 203: aload 0
         // 204: getfield com/google/android/gms/common/api/GoogleApiClient$Builder.zan Landroid/os/Looper;
         // 207: aload 9
         // 209: aload 0
         // 20a: getfield com/google/android/gms/common/api/GoogleApiClient$Builder.zao Lcom/google/android/gms/common/GoogleApiAvailability;
         // 20d: aload 0
         // 20e: getfield com/google/android/gms/common/api/GoogleApiClient$Builder.zap Lcom/google/android/gms/common/api/Api$AbstractClientBuilder;
         // 211: aload 8
         // 213: aload 0
         // 214: getfield com/google/android/gms/common/api/GoogleApiClient$Builder.zaq Ljava/util/ArrayList;
         // 217: aload 0
         // 218: getfield com/google/android/gms/common/api/GoogleApiClient$Builder.zar Ljava/util/ArrayList;
         // 21b: aload 7
         // 21d: aload 0
         // 21e: getfield com/google/android/gms/common/api/GoogleApiClient$Builder.zal I
         // 221: iload 1
         // 222: aload 6
         // 224: invokespecial com/google/android/gms/common/api/internal/zabe.<init> (Landroid/content/Context;Ljava/util/concurrent/locks/Lock;Landroid/os/Looper;Lcom/google/android/gms/common/internal/ClientSettings;Lcom/google/android/gms/common/GoogleApiAvailability;Lcom/google/android/gms/common/api/Api$AbstractClientBuilder;Ljava/util/Map;Ljava/util/List;Ljava/util/List;Ljava/util/Map;IILjava/util/ArrayList;)V
         // 227: astore 5
         // 229: invokestatic com/google/android/gms/common/api/GoogleApiClient.zaq ()Ljava/util/Set;
         // 22c: astore 4
         // 22e: aload 4
         // 230: monitorenter
         // 231: invokestatic com/google/android/gms/common/api/GoogleApiClient.zaq ()Ljava/util/Set;
         // 234: aload 5
         // 236: invokeinterface java/util/Set.add (Ljava/lang/Object;)Z 2
         // 23b: pop
         // 23c: aload 4
         // 23e: monitorexit
         // 23f: aload 0
         // 240: getfield com/google/android/gms/common/api/GoogleApiClient$Builder.zal I
         // 243: iflt 25a
         // 246: aload 0
         // 247: getfield com/google/android/gms/common/api/GoogleApiClient$Builder.zak Lcom/google/android/gms/common/api/internal/LifecycleActivity;
         // 24a: invokestatic com/google/android/gms/common/api/internal/zak.zaa (Lcom/google/android/gms/common/api/internal/LifecycleActivity;)Lcom/google/android/gms/common/api/internal/zak;
         // 24d: aload 0
         // 24e: getfield com/google/android/gms/common/api/GoogleApiClient$Builder.zal I
         // 251: aload 5
         // 253: aload 0
         // 254: getfield com/google/android/gms/common/api/GoogleApiClient$Builder.zam Lcom/google/android/gms/common/api/GoogleApiClient$OnConnectionFailedListener;
         // 257: invokevirtual com/google/android/gms/common/api/internal/zak.zad (ILcom/google/android/gms/common/api/GoogleApiClient;Lcom/google/android/gms/common/api/GoogleApiClient$OnConnectionFailedListener;)V
         // 25a: aload 5
         // 25c: areturn
         // 25d: astore 5
         // 25f: aload 4
         // 261: monitorexit
         // 262: aload 5
         // 264: athrow
      }

      public GoogleApiClient.Builder enableAutoManage(FragmentActivity var1, int var2, GoogleApiClient.OnConnectionFailedListener var3) {
         LifecycleActivity var5 = new LifecycleActivity(var1);
         boolean var4;
         if (var2 >= 0) {
            var4 = true;
         } else {
            var4 = false;
         }

         Preconditions.checkArgument(var4, "clientId must be non-negative");
         this.zal = var2;
         this.zam = var3;
         this.zak = var5;
         return this;
      }

      public GoogleApiClient.Builder enableAutoManage(FragmentActivity var1, GoogleApiClient.OnConnectionFailedListener var2) {
         this.enableAutoManage(var1, 0, var2);
         return this;
      }

      public GoogleApiClient.Builder setAccountName(String var1) {
         Account var2;
         if (var1 == null) {
            var2 = null;
         } else {
            var2 = new Account(var1, "com.google");
         }

         this.zaa = var2;
         return this;
      }

      public GoogleApiClient.Builder setGravityForPopups(int var1) {
         this.zad = var1;
         return this;
      }

      public GoogleApiClient.Builder setHandler(Handler var1) {
         Preconditions.checkNotNull(var1, "Handler must not be null");
         this.zan = var1.getLooper();
         return this;
      }

      public GoogleApiClient.Builder setViewForPopups(View var1) {
         Preconditions.checkNotNull(var1, "View must not be null");
         this.zae = var1;
         return this;
      }

      public GoogleApiClient.Builder useDefaultAccount() {
         this.setAccountName("<<default account>>");
         return this;
      }

      public final ClientSettings zaa() {
         SignInOptions var1 = SignInOptions.zaa;
         if (this.zaj.containsKey(com.google.android.gms.signin.zad.zag)) {
            var1 = (SignInOptions)this.zaj.get(com.google.android.gms.signin.zad.zag);
         }

         return new ClientSettings(this.zaa, this.zab, this.zah, this.zad, this.zae, this.zaf, this.zag, var1, false);
      }
   }

   @Deprecated
   public interface ConnectionCallbacks extends com.google.android.gms.common.api.internal.ConnectionCallbacks {
      int CAUSE_NETWORK_LOST = 2;
      int CAUSE_SERVICE_DISCONNECTED = 1;
   }

   @Deprecated
   public interface OnConnectionFailedListener extends com.google.android.gms.common.api.internal.OnConnectionFailedListener {
   }
}
