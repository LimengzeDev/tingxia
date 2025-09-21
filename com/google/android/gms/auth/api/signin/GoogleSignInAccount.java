package com.google.android.gms.auth.api.signin;

import android.accounts.Account;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.text.TextUtils;
import androidx.collection.ArraySet;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.DefaultClock;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class GoogleSignInAccount extends AbstractSafeParcelable implements ReflectedParcelable {
   public static final Creator<GoogleSignInAccount> CREATOR = new zab();
   public static Clock zaa = DefaultClock.getInstance();
   final int zab;
   List<Scope> zac;
   private String zad;
   private String zae;
   private String zaf;
   private String zag;
   private Uri zah;
   private String zai;
   private long zaj;
   private String zak;
   private String zal;
   private String zam;
   private Set<Scope> zan = new HashSet<>();

   GoogleSignInAccount(
      int var1,
      String var2,
      String var3,
      String var4,
      String var5,
      Uri var6,
      String var7,
      long var8,
      String var10,
      List<Scope> var11,
      String var12,
      String var13
   ) {
      this.zab = var1;
      this.zad = var2;
      this.zae = var3;
      this.zaf = var4;
      this.zag = var5;
      this.zah = var6;
      this.zai = var7;
      this.zaj = var8;
      this.zak = var10;
      this.zac = var11;
      this.zal = var12;
      this.zam = var13;
   }

   public static GoogleSignInAccount createDefault() {
      return zae(new Account("<<default account>>", "com.google"), new HashSet<>());
   }

   public static GoogleSignInAccount fromAccount(Account var0) {
      return zae(var0, new ArraySet());
   }

   public static GoogleSignInAccount zaa(
      String var0, String var1, String var2, String var3, String var4, String var5, Uri var6, Long var7, String var8, Set<Scope> var9
   ) {
      return new GoogleSignInAccount(
         3, var0, var1, var2, var3, var6, null, var7, Preconditions.checkNotEmpty(var8), new ArrayList<>(Preconditions.checkNotNull(var9)), var4, var5
      );
   }

   public static GoogleSignInAccount zab(String var0) throws JSONException {
      boolean var5 = TextUtils.isEmpty(var0);
      Object var11 = null;
      if (var5) {
         return null;
      } else {
         JSONObject var12 = new JSONObject(var0);
         var0 = var12.optString("photoUrl");
         Uri var16;
         if (!TextUtils.isEmpty(var0)) {
            var16 = Uri.parse(var0);
         } else {
            var16 = null;
         }

         long var3 = Long.parseLong(var12.getString("expirationTime"));
         HashSet var13 = new HashSet();
         JSONArray var6 = var12.getJSONArray("grantedScopes");
         int var2 = var6.length();

         for (int var1 = 0; var1 < var2; var1++) {
            var13.add(new Scope(var6.getString(var1)));
         }

         String var14 = var12.optString("id");
         String var18;
         if (var12.has("tokenId")) {
            var18 = var12.optString("tokenId");
         } else {
            var18 = null;
         }

         String var7;
         if (var12.has("email")) {
            var7 = var12.optString("email");
         } else {
            var7 = null;
         }

         String var8;
         if (var12.has("displayName")) {
            var8 = var12.optString("displayName");
         } else {
            var8 = null;
         }

         String var9;
         if (var12.has("givenName")) {
            var9 = var12.optString("givenName");
         } else {
            var9 = null;
         }

         String var10;
         if (var12.has("familyName")) {
            var10 = var12.optString("familyName");
         } else {
            var10 = null;
         }

         GoogleSignInAccount var19 = zaa(var14, var18, var7, var8, var9, var10, var16, var3, var12.getString("obfuscatedIdentifier"), var13);
         var0 = (String)var11;
         if (var12.has("serverAuthCode")) {
            var0 = var12.optString("serverAuthCode");
         }

         var19.zai = var0;
         return var19;
      }
   }

   private static GoogleSignInAccount zae(Account var0, Set<Scope> var1) {
      return zaa(null, null, var0.name, null, null, null, null, 0L, var0.name, var1);
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 == null) {
         return false;
      } else if (var1 == this) {
         return true;
      } else if (!(var1 instanceof GoogleSignInAccount)) {
         return false;
      } else {
         var1 = var1;
         return var1.zak.equals(this.zak) && var1.getRequestedScopes().equals(this.getRequestedScopes());
      }
   }

   public Account getAccount() {
      String var1 = this.zaf;
      return var1 == null ? null : new Account(var1, "com.google");
   }

   public String getDisplayName() {
      return this.zag;
   }

   public String getEmail() {
      return this.zaf;
   }

   public String getFamilyName() {
      return this.zam;
   }

   public String getGivenName() {
      return this.zal;
   }

   public Set<Scope> getGrantedScopes() {
      return new HashSet<>(this.zac);
   }

   public String getId() {
      return this.zad;
   }

   public String getIdToken() {
      return this.zae;
   }

   public Uri getPhotoUrl() {
      return this.zah;
   }

   public Set<Scope> getRequestedScopes() {
      HashSet var1 = new HashSet<>(this.zac);
      var1.addAll(this.zan);
      return var1;
   }

   public String getServerAuthCode() {
      return this.zai;
   }

   @Override
   public int hashCode() {
      return (this.zak.hashCode() + 527) * 31 + this.getRequestedScopes().hashCode();
   }

   public boolean isExpired() {
      return zaa.currentTimeMillis() / 1000L >= this.zaj - 300L;
   }

   public GoogleSignInAccount requestExtraScopes(Scope... var1) {
      if (var1 != null) {
         Collections.addAll(this.zan, var1);
      }

      return this;
   }

   public void writeToParcel(Parcel var1, int var2) {
      int var3 = SafeParcelWriter.beginObjectHeader(var1);
      SafeParcelWriter.writeInt(var1, 1, this.zab);
      SafeParcelWriter.writeString(var1, 2, this.getId(), false);
      SafeParcelWriter.writeString(var1, 3, this.getIdToken(), false);
      SafeParcelWriter.writeString(var1, 4, this.getEmail(), false);
      SafeParcelWriter.writeString(var1, 5, this.getDisplayName(), false);
      SafeParcelWriter.writeParcelable(var1, 6, this.getPhotoUrl(), var2, false);
      SafeParcelWriter.writeString(var1, 7, this.getServerAuthCode(), false);
      SafeParcelWriter.writeLong(var1, 8, this.zaj);
      SafeParcelWriter.writeString(var1, 9, this.zak, false);
      SafeParcelWriter.writeTypedList(var1, 10, this.zac, false);
      SafeParcelWriter.writeString(var1, 11, this.getGivenName(), false);
      SafeParcelWriter.writeString(var1, 12, this.getFamilyName(), false);
      SafeParcelWriter.finishObjectHeader(var1, var3);
   }

   public final String zac() {
      return this.zak;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public final String zad() {
      JSONObject var3 = new JSONObject();

      label117: {
         JSONException var10000;
         label121: {
            try {
               if (this.getId() != null) {
                  var3.put("id", this.getId());
               }
            } catch (JSONException var18) {
               var10000 = var18;
               boolean var10001 = false;
               break label121;
            }

            try {
               if (this.getIdToken() != null) {
                  var3.put("tokenId", this.getIdToken());
               }
            } catch (JSONException var17) {
               var10000 = var17;
               boolean var23 = false;
               break label121;
            }

            try {
               if (this.getEmail() != null) {
                  var3.put("email", this.getEmail());
               }
            } catch (JSONException var16) {
               var10000 = var16;
               boolean var24 = false;
               break label121;
            }

            try {
               if (this.getDisplayName() != null) {
                  var3.put("displayName", this.getDisplayName());
               }
            } catch (JSONException var15) {
               var10000 = var15;
               boolean var25 = false;
               break label121;
            }

            try {
               if (this.getGivenName() != null) {
                  var3.put("givenName", this.getGivenName());
               }
            } catch (JSONException var14) {
               var10000 = var14;
               boolean var26 = false;
               break label121;
            }

            try {
               if (this.getFamilyName() != null) {
                  var3.put("familyName", this.getFamilyName());
               }
            } catch (JSONException var13) {
               var10000 = var13;
               boolean var27 = false;
               break label121;
            }

            Uri var4;
            try {
               var4 = this.getPhotoUrl();
            } catch (JSONException var12) {
               var10000 = var12;
               boolean var28 = false;
               break label121;
            }

            if (var4 != null) {
               try {
                  var3.put("photoUrl", var4.toString());
               } catch (JSONException var11) {
                  var10000 = var11;
                  boolean var29 = false;
                  break label121;
               }
            }

            try {
               var20 = this.getServerAuthCode();
            } catch (JSONException var10) {
               var10000 = var10;
               boolean var30 = false;
               break label121;
            }

            if (var20 != null) {
               try {
                  var3.put("serverAuthCode", this.getServerAuthCode());
               } catch (JSONException var9) {
                  var10000 = var9;
                  boolean var31 = false;
                  break label121;
               }
            }

            int var2;
            Scope[] var22;
            try {
               var3.put("expirationTime", this.zaj);
               var3.put("obfuscatedIdentifier", this.zak);
               var21 = new JSONArray();
               List var5 = this.zac;
               var22 = var5.toArray(new Scope[var5.size()]);
               Arrays.sort(var22, com.google.android.gms.auth.api.signin.zaa.zaa);
               var2 = var22.length;
            } catch (JSONException var8) {
               var10000 = var8;
               boolean var32 = false;
               break label121;
            }

            for (int var1 = 0; var1 < var2; var1++) {
               try {
                  var21.put(var22[var1].getScopeUri());
               } catch (JSONException var7) {
                  var10000 = var7;
                  boolean var33 = false;
                  break label121;
               }
            }

            try {
               var3.put("grantedScopes", var21);
               break label117;
            } catch (JSONException var6) {
               var10000 = var6;
               boolean var34 = false;
            }
         }

         JSONException var19 = var10000;
         throw new RuntimeException(var19);
      }

      var3.remove("serverAuthCode");
      return var3.toString();
   }
}
