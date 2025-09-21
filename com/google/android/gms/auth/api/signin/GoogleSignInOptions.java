package com.google.android.gms.auth.api.signin;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.text.TextUtils;
import com.google.android.gms.auth.api.signin.internal.GoogleSignInOptionsExtensionParcelable;
import com.google.android.gms.auth.api.signin.internal.HashAccumulator;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class GoogleSignInOptions extends AbstractSafeParcelable implements Api.ApiOptions.Optional, ReflectedParcelable {
   public static final Creator<GoogleSignInOptions> CREATOR = new zae();
   public static final GoogleSignInOptions DEFAULT_GAMES_SIGN_IN;
   public static final GoogleSignInOptions DEFAULT_SIGN_IN;
   public static final Scope zaa = new Scope("profile");
   public static final Scope zab = new Scope("email");
   public static final Scope zac = new Scope("openid");
   public static final Scope zad;
   public static final Scope zae = new Scope("https://www.googleapis.com/auth/games");
   private static Comparator<Scope> zag = new zac();
   final int zaf;
   private final ArrayList<Scope> zah;
   private Account zai;
   private boolean zaj;
   private final boolean zak;
   private final boolean zal;
   private String zam;
   private String zan;
   private ArrayList<GoogleSignInOptionsExtensionParcelable> zao;
   private String zap;
   private Map<Integer, GoogleSignInOptionsExtensionParcelable> zaq;

   static {
      Scope var0 = new Scope("https://www.googleapis.com/auth/games_lite");
      zad = var0;
      GoogleSignInOptions.Builder var1 = new GoogleSignInOptions.Builder();
      var1.requestId();
      var1.requestProfile();
      DEFAULT_SIGN_IN = var1.build();
      var1 = new GoogleSignInOptions.Builder();
      var1.requestScopes(var0);
      DEFAULT_GAMES_SIGN_IN = var1.build();
   }

   GoogleSignInOptions(
      int var1,
      ArrayList<Scope> var2,
      Account var3,
      boolean var4,
      boolean var5,
      boolean var6,
      String var7,
      String var8,
      ArrayList<GoogleSignInOptionsExtensionParcelable> var9,
      String var10
   ) {
      this(var1, var2, var3, var4, var5, var6, var7, var8, zam(var9), var10);
   }

   private GoogleSignInOptions(
      int var1,
      ArrayList<Scope> var2,
      Account var3,
      boolean var4,
      boolean var5,
      boolean var6,
      String var7,
      String var8,
      Map<Integer, GoogleSignInOptionsExtensionParcelable> var9,
      String var10
   ) {
      this.zaf = var1;
      this.zah = var2;
      this.zai = var3;
      this.zaj = var4;
      this.zak = var5;
      this.zal = var6;
      this.zam = var7;
      this.zan = var8;
      this.zao = new ArrayList<>(var9.values());
      this.zaq = var9;
      this.zap = var10;
   }

   public static GoogleSignInOptions zab(String var0) throws JSONException {
      boolean var3 = TextUtils.isEmpty(var0);
      String var7 = null;
      if (var3) {
         return null;
      } else {
         JSONObject var8 = new JSONObject(var0);
         HashSet var6 = new HashSet();
         JSONArray var10 = var8.getJSONArray("scopes");
         int var2 = var10.length();

         for (int var1 = 0; var1 < var2; var1++) {
            var6.add(new Scope(var10.getString(var1)));
         }

         if (var8.has("accountName")) {
            var0 = var8.optString("accountName");
         } else {
            var0 = null;
         }

         Account var12;
         if (!TextUtils.isEmpty(var0)) {
            var12 = new Account(var0, "com.google");
         } else {
            var12 = null;
         }

         ArrayList var9 = new ArrayList(var6);
         boolean var4 = var8.getBoolean("idTokenRequested");
         var3 = var8.getBoolean("serverAuthRequested");
         boolean var5 = var8.getBoolean("forceCodeForRefreshToken");
         String var14;
         if (var8.has("serverClientId")) {
            var14 = var8.optString("serverClientId");
         } else {
            var14 = null;
         }

         if (var8.has("hostedDomain")) {
            var7 = var8.optString("hostedDomain");
         }

         return new GoogleSignInOptions(3, var9, var12, var4, var3, var5, var14, var7, new HashMap<>(), null);
      }
   }

   private static Map<Integer, GoogleSignInOptionsExtensionParcelable> zam(List<GoogleSignInOptionsExtensionParcelable> var0) {
      HashMap var1 = new HashMap();
      if (var0 == null) {
         return var1;
      } else {
         for (GoogleSignInOptionsExtensionParcelable var2 : var0) {
            var1.put(var2.getType(), var2);
         }

         return var1;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   @Override
   public boolean equals(Object var1) {
      if (var1 == null) {
         return false;
      } else {
         GoogleSignInOptions var3;
         try {
            var3 = (GoogleSignInOptions)var1;
            if (this.zao.size() > 0 || var3.zao.size() > 0) {
               return false;
            }
         } catch (ClassCastException var11) {
            boolean var10001 = false;
            return false;
         }

         try {
            if (this.zah.size() != var3.getScopes().size() || !this.zah.containsAll(var3.getScopes())) {
               return false;
            }
         } catch (ClassCastException var10) {
            boolean var13 = false;
            return false;
         }

         try {
            var1 = this.zai;
         } catch (ClassCastException var9) {
            boolean var14 = false;
            return false;
         }

         if (var1 == null) {
            try {
               if (var3.getAccount() != null) {
                  return false;
               }
            } catch (ClassCastException var8) {
               boolean var15 = false;
               return false;
            }
         } else {
            try {
               if (!var1.equals(var3.getAccount())) {
                  return false;
               }
            } catch (ClassCastException var7) {
               boolean var16 = false;
               return false;
            }
         }

         label77: {
            try {
               if (TextUtils.isEmpty(this.zam)) {
                  if (!TextUtils.isEmpty(var3.getServerClientId())) {
                     return false;
                  }
                  break label77;
               }
            } catch (ClassCastException var6) {
               boolean var17 = false;
               return false;
            }

            try {
               if (!this.zam.equals(var3.getServerClientId())) {
                  return false;
               }
            } catch (ClassCastException var5) {
               boolean var18 = false;
               return false;
            }
         }

         boolean var2;
         try {
            if (this.zal != var3.isForceCodeForRefreshToken() || this.zaj != var3.isIdTokenRequested() || this.zak != var3.isServerAuthCodeRequested()) {
               return false;
            }

            var2 = TextUtils.equals(this.zap, var3.getLogSessionId());
         } catch (ClassCastException var4) {
            boolean var19 = false;
            return false;
         }

         return var2;
      }
   }

   public Account getAccount() {
      return this.zai;
   }

   public ArrayList<GoogleSignInOptionsExtensionParcelable> getExtensions() {
      return this.zao;
   }

   public String getLogSessionId() {
      return this.zap;
   }

   public Scope[] getScopeArray() {
      ArrayList var1 = this.zah;
      return var1.toArray(new Scope[var1.size()]);
   }

   public ArrayList<Scope> getScopes() {
      return new ArrayList<>(this.zah);
   }

   public String getServerClientId() {
      return this.zam;
   }

   @Override
   public int hashCode() {
      ArrayList var3 = new ArrayList();
      ArrayList var4 = this.zah;
      int var2 = var4.size();

      for (int var1 = 0; var1 < var2; var1++) {
         var3.add(((Scope)var4.get(var1)).getScopeUri());
      }

      Collections.sort(var3);
      HashAccumulator var5 = new HashAccumulator();
      var5.addObject(var3);
      var5.addObject(this.zai);
      var5.addObject(this.zam);
      var5.zaa(this.zal);
      var5.zaa(this.zaj);
      var5.zaa(this.zak);
      var5.addObject(this.zap);
      return var5.hash();
   }

   public boolean isForceCodeForRefreshToken() {
      return this.zal;
   }

   public boolean isIdTokenRequested() {
      return this.zaj;
   }

   public boolean isServerAuthCodeRequested() {
      return this.zak;
   }

   public void writeToParcel(Parcel var1, int var2) {
      int var3 = SafeParcelWriter.beginObjectHeader(var1);
      SafeParcelWriter.writeInt(var1, 1, this.zaf);
      SafeParcelWriter.writeTypedList(var1, 2, this.getScopes(), false);
      SafeParcelWriter.writeParcelable(var1, 3, this.getAccount(), var2, false);
      SafeParcelWriter.writeBoolean(var1, 4, this.isIdTokenRequested());
      SafeParcelWriter.writeBoolean(var1, 5, this.isServerAuthCodeRequested());
      SafeParcelWriter.writeBoolean(var1, 6, this.isForceCodeForRefreshToken());
      SafeParcelWriter.writeString(var1, 7, this.getServerClientId(), false);
      SafeParcelWriter.writeString(var1, 8, this.zan, false);
      SafeParcelWriter.writeTypedList(var1, 9, this.getExtensions(), false);
      SafeParcelWriter.writeString(var1, 10, this.getLogSessionId(), false);
      SafeParcelWriter.finishObjectHeader(var1, var3);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public final String zaf() {
      JSONObject var1 = new JSONObject();

      JSONException var10000;
      label59: {
         Iterator var2;
         JSONArray var3;
         try {
            var3 = new JSONArray();
            Collections.sort(this.zah, zag);
            var2 = this.zah.iterator();
         } catch (JSONException var8) {
            var10000 = var8;
            boolean var10001 = false;
            break label59;
         }

         while (true) {
            try {
               if (var2.hasNext()) {
                  var3.put(((Scope)var2.next()).getScopeUri());
                  continue;
               }
            } catch (JSONException var9) {
               var10000 = var9;
               boolean var12 = false;
               break;
            }

            try {
               var1.put("scopes", var3);
               var11 = this.zai;
            } catch (JSONException var7) {
               var10000 = var7;
               boolean var13 = false;
               break;
            }

            if (var11 != null) {
               try {
                  var1.put("accountName", var11.name);
               } catch (JSONException var6) {
                  var10000 = var6;
                  boolean var14 = false;
                  break;
               }
            }

            try {
               var1.put("idTokenRequested", this.zaj);
               var1.put("forceCodeForRefreshToken", this.zal);
               var1.put("serverAuthRequested", this.zak);
               if (!TextUtils.isEmpty(this.zam)) {
                  var1.put("serverClientId", this.zam);
               }
            } catch (JSONException var5) {
               var10000 = var5;
               boolean var15 = false;
               break;
            }

            try {
               if (!TextUtils.isEmpty(this.zan)) {
                  var1.put("hostedDomain", this.zan);
               }

               return var1.toString();
            } catch (JSONException var4) {
               var10000 = var4;
               boolean var16 = false;
               break;
            }
         }
      }

      JSONException var10 = var10000;
      throw new RuntimeException(var10);
   }

   public static final class Builder {
      private Set<Scope> zaa = new HashSet<>();
      private boolean zab;
      private boolean zac;
      private boolean zad;
      private String zae;
      private Account zaf;
      private String zag;
      private Map<Integer, GoogleSignInOptionsExtensionParcelable> zah = new HashMap<>();
      private String zai;

      public Builder() {
      }

      public Builder(GoogleSignInOptions var1) {
         Preconditions.checkNotNull(var1);
         this.zaa = new HashSet<>(var1.zah);
         this.zab = var1.zak;
         this.zac = var1.zal;
         this.zad = var1.zaj;
         this.zae = var1.zam;
         this.zaf = var1.zai;
         this.zag = var1.zan;
         this.zah = GoogleSignInOptions.zam(var1.zao);
         this.zai = var1.zap;
      }

      private final String zaa(String var1) {
         Preconditions.checkNotEmpty(var1);
         String var4 = this.zae;
         boolean var3 = true;
         boolean var2 = var3;
         if (var4 != null) {
            if (var4.equals(var1)) {
               var2 = var3;
            } else {
               var2 = false;
            }
         }

         Preconditions.checkArgument(var2, "two different server client ids provided");
         return var1;
      }

      public GoogleSignInOptions.Builder addExtension(GoogleSignInOptionsExtension var1) {
         if (!this.zah.containsKey(var1.getExtensionType())) {
            List var2 = var1.getImpliedScopes();
            if (var2 != null) {
               this.zaa.addAll(var2);
            }

            this.zah.put(var1.getExtensionType(), new GoogleSignInOptionsExtensionParcelable(var1));
            return this;
         } else {
            throw new IllegalStateException("Only one extension per type may be added");
         }
      }

      public GoogleSignInOptions build() {
         if (this.zaa.contains(GoogleSignInOptions.zae) && this.zaa.contains(GoogleSignInOptions.zad)) {
            this.zaa.remove(GoogleSignInOptions.zad);
         }

         if (this.zad && (this.zaf == null || !this.zaa.isEmpty())) {
            this.requestId();
         }

         return new GoogleSignInOptions(3, new ArrayList<>(this.zaa), this.zaf, this.zad, this.zab, this.zac, this.zae, this.zag, this.zah, this.zai, null);
      }

      public GoogleSignInOptions.Builder requestEmail() {
         this.zaa.add(GoogleSignInOptions.zab);
         return this;
      }

      public GoogleSignInOptions.Builder requestId() {
         this.zaa.add(GoogleSignInOptions.zac);
         return this;
      }

      public GoogleSignInOptions.Builder requestIdToken(String var1) {
         this.zad = true;
         this.zaa(var1);
         this.zae = var1;
         return this;
      }

      public GoogleSignInOptions.Builder requestProfile() {
         this.zaa.add(GoogleSignInOptions.zaa);
         return this;
      }

      public GoogleSignInOptions.Builder requestScopes(Scope var1, Scope... var2) {
         this.zaa.add(var1);
         this.zaa.addAll(Arrays.asList(var2));
         return this;
      }

      public GoogleSignInOptions.Builder requestServerAuthCode(String var1) {
         this.requestServerAuthCode(var1, false);
         return this;
      }

      public GoogleSignInOptions.Builder requestServerAuthCode(String var1, boolean var2) {
         this.zab = true;
         this.zaa(var1);
         this.zae = var1;
         this.zac = var2;
         return this;
      }

      public GoogleSignInOptions.Builder setAccountName(String var1) {
         this.zaf = new Account(Preconditions.checkNotEmpty(var1), "com.google");
         return this;
      }

      public GoogleSignInOptions.Builder setHostedDomain(String var1) {
         this.zag = Preconditions.checkNotEmpty(var1);
         return this;
      }

      public GoogleSignInOptions.Builder setLogSessionId(String var1) {
         this.zai = var1;
         return this;
      }
   }
}
