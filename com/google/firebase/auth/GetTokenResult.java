package com.google.firebase.auth;

import java.util.Map;

public class GetTokenResult {
   private String zza;
   private Map<String, Object> zzb;

   public GetTokenResult(String var1, Map<String, Object> var2) {
      this.zza = var1;
      this.zzb = var2;
   }

   private final long zza(String var1) {
      Integer var2 = (Integer)this.zzb.get(var1);
      return var2 == null ? 0L : var2.longValue();
   }

   public long getAuthTimestamp() {
      return this.zza("auth_time");
   }

   public Map<String, Object> getClaims() {
      return this.zzb;
   }

   public long getExpirationTimestamp() {
      return this.zza("exp");
   }

   public long getIssuedAtTimestamp() {
      return this.zza("iat");
   }

   public String getSignInProvider() {
      Map var1 = (Map)this.zzb.get("firebase");
      return var1 != null ? (String)var1.get("sign_in_provider") : null;
   }

   public String getSignInSecondFactor() {
      Map var1 = (Map)this.zzb.get("firebase");
      return var1 != null ? (String)var1.get("sign_in_second_factor") : null;
   }

   public String getToken() {
      return this.zza;
   }
}
