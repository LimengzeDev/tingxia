package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.content.Context;
import android.view.View;
import androidx.collection.ArraySet;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.signin.SignInOptions;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;

public final class ClientSettings {
   @Nullable
   private final Account zaa;
   private final Set<Scope> zab;
   private final Set<Scope> zac;
   private final Map<Api<?>, zab> zad;
   private final int zae;
   @Nullable
   private final View zaf;
   private final String zag;
   private final String zah;
   private final SignInOptions zai;
   private Integer zaj;

   public ClientSettings(
      Account var1, Set<Scope> var2, Map<Api<?>, zab> var3, int var4, @Nullable View var5, String var6, String var7, @Nullable SignInOptions var8
   ) {
      this(var1, var2, var3, var4, var5, var6, var7, var8, false);
   }

   public ClientSettings(
      @Nullable Account var1,
      Set<Scope> var2,
      Map<Api<?>, zab> var3,
      int var4,
      @Nullable View var5,
      String var6,
      String var7,
      @Nullable SignInOptions var8,
      boolean var9
   ) {
      this.zaa = var1;
      if (var2 == null) {
         var2 = Collections.emptySet();
      } else {
         var2 = Collections.unmodifiableSet(var2);
      }

      this.zab = var2;
      Map var10 = var3;
      if (var3 == null) {
         var10 = Collections.emptyMap();
      }

      this.zad = var10;
      this.zaf = var5;
      this.zae = var4;
      this.zag = var6;
      this.zah = var7;
      SignInOptions var14 = var8;
      if (var8 == null) {
         var14 = SignInOptions.zaa;
      }

      this.zai = var14;
      HashSet var13 = new HashSet(var2);
      Iterator var11 = var10.values().iterator();

      while (var11.hasNext()) {
         var13.addAll(((zab)var11.next()).zaa);
      }

      this.zac = Collections.unmodifiableSet(var13);
   }

   public static ClientSettings createDefault(Context var0) {
      return new GoogleApiClient.Builder(var0).zaa();
   }

   public Account getAccount() {
      return this.zaa;
   }

   @Deprecated
   public String getAccountName() {
      Account var1 = this.zaa;
      return var1 != null ? var1.name : null;
   }

   public Account getAccountOrDefault() {
      Account var1 = this.zaa;
      return var1 != null ? var1 : new Account("<<default account>>", "com.google");
   }

   public Set<Scope> getAllRequestedScopes() {
      return this.zac;
   }

   public Set<Scope> getApplicableScopes(Api<?> var1) {
      zab var2 = this.zad.get(var1);
      if (var2 != null && !var2.zaa.isEmpty()) {
         HashSet var3 = new HashSet<>(this.zab);
         var3.addAll(var2.zaa);
         return var3;
      } else {
         return this.zab;
      }
   }

   public int getGravityForPopups() {
      return this.zae;
   }

   public String getRealClientPackageName() {
      return this.zag;
   }

   public Set<Scope> getRequiredScopes() {
      return this.zab;
   }

   public View getViewForPopups() {
      return this.zaf;
   }

   public final SignInOptions zaa() {
      return this.zai;
   }

   public final Integer zab() {
      return this.zaj;
   }

   public final String zac() {
      return this.zah;
   }

   public final Map<Api<?>, zab> zad() {
      return this.zad;
   }

   public final void zae(Integer var1) {
      this.zaj = var1;
   }

   public static final class Builder {
      @Nullable
      private Account zaa;
      private ArraySet<Scope> zab;
      private String zac;
      private String zad;
      private SignInOptions zae = SignInOptions.zaa;

      public ClientSettings build() {
         return new ClientSettings(this.zaa, this.zab, null, 0, null, this.zac, this.zad, this.zae, false);
      }

      public ClientSettings.Builder setRealClientPackageName(String var1) {
         this.zac = var1;
         return this;
      }

      public final ClientSettings.Builder zaa(Collection<Scope> var1) {
         if (this.zab == null) {
            this.zab = new ArraySet();
         }

         this.zab.addAll(var1);
         return this;
      }

      public final ClientSettings.Builder zab(@Nullable Account var1) {
         this.zaa = var1;
         return this;
      }

      public final ClientSettings.Builder zac(String var1) {
         this.zad = var1;
         return this;
      }
   }
}
