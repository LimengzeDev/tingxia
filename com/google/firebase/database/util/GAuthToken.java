package com.google.firebase.database.util;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class GAuthToken {
   private static final String AUTH_KEY = "auth";
   private static final String TOKEN_KEY = "token";
   private static final String TOKEN_PREFIX = "gauth|";
   private final Map<String, Object> auth;
   private final String token;

   public GAuthToken(String var1, Map<String, Object> var2) {
      this.token = var1;
      this.auth = var2;
   }

   public static GAuthToken tryParseFromString(String var0) {
      if (!var0.startsWith("gauth|")) {
         return null;
      } else {
         var0 = var0.substring(6);

         try {
            Map var3 = JsonMapper.parseJson(var0);
            return new GAuthToken((String)var3.get("token"), (Map<String, Object>)var3.get("auth"));
         } catch (IOException var1) {
            throw new RuntimeException("Failed to parse gauth token", var1);
         }
      }
   }

   public Map<String, Object> getAuth() {
      return this.auth;
   }

   public String getToken() {
      return this.token;
   }

   public String serializeToString() {
      HashMap var1 = new HashMap();
      var1.put("token", this.token);
      var1.put("auth", this.auth);

      try {
         String var2 = JsonMapper.serializeJson(var1);
         StringBuilder var4 = new StringBuilder();
         var4.append("gauth|");
         var4.append(var2);
         return var4.toString();
      } catch (IOException var3) {
         throw new RuntimeException("Failed to serialize gauth token", var3);
      }
   }
}
