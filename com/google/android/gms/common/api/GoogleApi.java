package com.google.android.gms.common.api;

import android.accounts.Account;
import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.internal.ApiExceptionMapper;
import com.google.android.gms.common.api.internal.ApiKey;
import com.google.android.gms.common.api.internal.BaseImplementation;
import com.google.android.gms.common.api.internal.GoogleApiManager;
import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.common.api.internal.ListenerHolders;
import com.google.android.gms.common.api.internal.NonGmsServiceBrokerClient;
import com.google.android.gms.common.api.internal.RegisterListenerMethod;
import com.google.android.gms.common.api.internal.RegistrationMethods;
import com.google.android.gms.common.api.internal.StatusExceptionMapper;
import com.google.android.gms.common.api.internal.TaskApiCall;
import com.google.android.gms.common.api.internal.UnregisterListenerMethod;
import com.google.android.gms.common.api.internal.zaae;
import com.google.android.gms.common.api.internal.zabq;
import com.google.android.gms.common.api.internal.zabv;
import com.google.android.gms.common.api.internal.zact;
import com.google.android.gms.common.internal.BaseGmsClient;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import java.util.Set;
import org.checkerframework.checker.initialization.qual.NotOnlyInitialized;

public abstract class GoogleApi<O extends Api.ApiOptions> implements HasApiKey<O> {
   protected final GoogleApiManager zaa;
   private final Context zab;
   private final String zac;
   private final Api<O> zad;
   private final O zae;
   private final ApiKey<O> zaf;
   private final Looper zag;
   private final int zah;
   @NotOnlyInitialized
   private final GoogleApiClient zai;
   private final StatusExceptionMapper zaj;

   public GoogleApi(Activity var1, Api<O> var2, O var3, GoogleApi.Settings var4) {
      this(var1, var1, var2, (O)var3, var4);
   }

   @Deprecated
   public GoogleApi(Activity var1, Api<O> var2, O var3, StatusExceptionMapper var4) {
      GoogleApi.Settings.Builder var5 = new GoogleApi.Settings.Builder();
      var5.setMapper(var4);
      var5.setLooper(var1.getMainLooper());
      this(var1, var2, (O)var3, var5.build());
   }

   private GoogleApi(Context var1, Activity var2, Api<O> var3, O var4, GoogleApi.Settings var5) {
      Preconditions.checkNotNull(var1, "Null context is not permitted.");
      Preconditions.checkNotNull(var3, "Api must not be null.");
      Preconditions.checkNotNull(var5, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
      this.zab = var1.getApplicationContext();
      boolean var6 = PlatformVersion.isAtLeastR();
      Object var8 = null;
      String var7 = (String)var8;
      if (var6) {
         try {
            var7 = (String)Context.class.getMethod("getAttributionTag").invoke(var1);
         } catch (IllegalAccessException | InvocationTargetException | NoSuchMethodException var9) {
            var7 = (String)var8;
         }
      }

      this.zac = var7;
      this.zad = var3;
      this.zae = (O)var4;
      this.zag = var5.zab;
      ApiKey var11 = ApiKey.zaa(var3, var4, var7);
      this.zaf = var11;
      this.zai = new zabv<>(this);
      GoogleApiManager var10 = GoogleApiManager.zam(this.zab);
      this.zaa = var10;
      this.zah = var10.zaa();
      this.zaj = var5.zaa;
      if (var2 != null && !(var2 instanceof GoogleApiActivity) && Looper.myLooper() == Looper.getMainLooper()) {
         zaae.zad(var2, var10, var11);
      }

      var10.zaB(this);
   }

   @Deprecated
   public GoogleApi(Context var1, Api<O> var2, O var3, Looper var4, StatusExceptionMapper var5) {
      GoogleApi.Settings.Builder var6 = new GoogleApi.Settings.Builder();
      var6.setLooper(var4);
      var6.setMapper(var5);
      this(var1, var2, (O)var3, var6.build());
   }

   public GoogleApi(Context var1, Api<O> var2, O var3, GoogleApi.Settings var4) {
      this(var1, null, var2, (O)var3, var4);
   }

   @Deprecated
   public GoogleApi(Context var1, Api<O> var2, O var3, StatusExceptionMapper var4) {
      GoogleApi.Settings.Builder var5 = new GoogleApi.Settings.Builder();
      var5.setMapper(var4);
      this(var1, var2, (O)var3, var5.build());
   }

   private final <A extends Api.AnyClient, T extends BaseImplementation.ApiMethodImpl<? extends Result, A>> T zad(int var1, T var2) {
      var2.zak();
      this.zaa.zaw(this, var1, var2);
      return (T)var2;
   }

   private final <TResult, A extends Api.AnyClient> Task<TResult> zae(int var1, TaskApiCall<A, TResult> var2) {
      TaskCompletionSource var3 = new TaskCompletionSource();
      this.zaa.zax(this, var1, var2, var3, this.zaj);
      return var3.getTask();
   }

   public GoogleApiClient asGoogleApiClient() {
      return this.zai;
   }

   protected ClientSettings.Builder createClientSettingsBuilder() {
      ClientSettings.Builder var2;
      Account var5;
      label23: {
         var2 = new ClientSettings.Builder();
         Api.ApiOptions var1 = this.zae;
         if (var1 instanceof Api.ApiOptions.HasGoogleSignInAccountOptions) {
            GoogleSignInAccount var3 = ((Api.ApiOptions.HasGoogleSignInAccountOptions)var1).getGoogleSignInAccount();
            if (var3 != null) {
               var5 = var3.getAccount();
               break label23;
            }
         }

         Api.ApiOptions var4 = this.zae;
         if (var4 instanceof Api.ApiOptions.HasAccountOptions) {
            var5 = ((Api.ApiOptions.HasAccountOptions)var4).getAccount();
         } else {
            var5 = null;
         }
      }

      var2.zab(var5);
      Api.ApiOptions var6 = this.zae;
      Set var8;
      if (var6 instanceof Api.ApiOptions.HasGoogleSignInAccountOptions) {
         GoogleSignInAccount var7 = ((Api.ApiOptions.HasGoogleSignInAccountOptions)var6).getGoogleSignInAccount();
         if (var7 == null) {
            var8 = Collections.emptySet();
         } else {
            var8 = var7.getRequestedScopes();
         }
      } else {
         var8 = Collections.emptySet();
      }

      var2.zaa(var8);
      var2.zac(this.zab.getClass().getName());
      var2.setRealClientPackageName(this.zab.getPackageName());
      return var2;
   }

   protected Task<Boolean> disconnectService() {
      return this.zaa.zap(this);
   }

   public <A extends Api.AnyClient, T extends BaseImplementation.ApiMethodImpl<? extends Result, A>> T doBestEffortWrite(T var1) {
      this.zad(2, (T)var1);
      return (T)var1;
   }

   public <TResult, A extends Api.AnyClient> Task<TResult> doBestEffortWrite(TaskApiCall<A, TResult> var1) {
      return this.zae(2, var1);
   }

   public <A extends Api.AnyClient, T extends BaseImplementation.ApiMethodImpl<? extends Result, A>> T doRead(T var1) {
      this.zad(0, (T)var1);
      return (T)var1;
   }

   public <TResult, A extends Api.AnyClient> Task<TResult> doRead(TaskApiCall<A, TResult> var1) {
      return this.zae(0, var1);
   }

   @Deprecated
   public <A extends Api.AnyClient, T extends RegisterListenerMethod<A, ?>, U extends UnregisterListenerMethod<A, ?>> Task<Void> doRegisterEventListener(
      T var1, U var2
   ) {
      Preconditions.checkNotNull(var1);
      Preconditions.checkNotNull(var2);
      Preconditions.checkNotNull(var1.getListenerKey(), "Listener has already been released.");
      Preconditions.checkNotNull(var2.getListenerKey(), "Listener has already been released.");
      Preconditions.checkArgument(
         Objects.equal(var1.getListenerKey(), var2.getListenerKey()),
         "Listener registration and unregistration methods must be constructed with the same ListenerHolder."
      );
      return this.zaa.zaq(this, var1, var2, com.google.android.gms.common.api.zad.zaa);
   }

   public <A extends Api.AnyClient> Task<Void> doRegisterEventListener(RegistrationMethods<A, ?> var1) {
      Preconditions.checkNotNull(var1);
      Preconditions.checkNotNull(var1.register.getListenerKey(), "Listener has already been released.");
      Preconditions.checkNotNull(var1.zaa.getListenerKey(), "Listener has already been released.");
      return this.zaa.zaq(this, var1.register, var1.zaa, var1.zab);
   }

   public Task<Boolean> doUnregisterEventListener(ListenerHolder.ListenerKey<?> var1) {
      return this.doUnregisterEventListener(var1, 0);
   }

   public Task<Boolean> doUnregisterEventListener(ListenerHolder.ListenerKey<?> var1, int var2) {
      Preconditions.checkNotNull(var1, "Listener key cannot be null.");
      return this.zaa.zar(this, var1, var2);
   }

   public <A extends Api.AnyClient, T extends BaseImplementation.ApiMethodImpl<? extends Result, A>> T doWrite(T var1) {
      this.zad(1, (T)var1);
      return (T)var1;
   }

   public <TResult, A extends Api.AnyClient> Task<TResult> doWrite(TaskApiCall<A, TResult> var1) {
      return this.zae(1, var1);
   }

   @Override
   public final ApiKey<O> getApiKey() {
      return this.zaf;
   }

   public O getApiOptions() {
      return this.zae;
   }

   public Context getApplicationContext() {
      return this.zab;
   }

   protected String getContextAttributionTag() {
      return this.zac;
   }

   @Deprecated
   protected String getContextFeatureId() {
      return this.zac;
   }

   public Looper getLooper() {
      return this.zag;
   }

   public <L> ListenerHolder<L> registerListener(L var1, String var2) {
      return ListenerHolders.createListenerHolder((L)var1, this.zag, var2);
   }

   public final int zaa() {
      return this.zah;
   }

   public final Api.Client zab(Looper var1, zabq<O> var2) {
      ClientSettings var3 = this.createClientSettingsBuilder().build();
      Api.Client var5 = Preconditions.checkNotNull(this.zad.zaa()).buildClient(this.zab, var1, var3, this.zae, var2, var2);
      String var4 = this.getContextAttributionTag();
      if (var4 != null && var5 instanceof BaseGmsClient) {
         ((BaseGmsClient)var5).setAttributionTag(var4);
      }

      if (var4 != null && var5 instanceof NonGmsServiceBrokerClient) {
         ((NonGmsServiceBrokerClient)var5).zac(var4);
      }

      return var5;
   }

   public final zact zac(Context var1, Handler var2) {
      return new zact(var1, var2, this.createClientSettingsBuilder().build());
   }

   public static class Settings {
      public static final GoogleApi.Settings DEFAULT_SETTINGS = new GoogleApi.Settings.Builder().build();
      public final StatusExceptionMapper zaa;
      public final Looper zab;

      private Settings(StatusExceptionMapper var1, Account var2, Looper var3) {
         this.zaa = var1;
         this.zab = var3;
      }

      public static class Builder {
         private StatusExceptionMapper zaa;
         private Looper zab;

         public GoogleApi.Settings build() {
            if (this.zaa == null) {
               this.zaa = new ApiExceptionMapper();
            }

            if (this.zab == null) {
               this.zab = Looper.getMainLooper();
            }

            return new GoogleApi.Settings(this.zaa, null, this.zab, null);
         }

         public GoogleApi.Settings.Builder setLooper(Looper var1) {
            Preconditions.checkNotNull(var1, "Looper must not be null.");
            this.zab = var1;
            return this;
         }

         public GoogleApi.Settings.Builder setMapper(StatusExceptionMapper var1) {
            Preconditions.checkNotNull(var1, "StatusExceptionMapper must not be null.");
            this.zaa = var1;
            return this;
         }
      }
   }
}
