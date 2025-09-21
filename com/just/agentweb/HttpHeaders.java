package com.just.agentweb;

import android.net.Uri;
import android.text.TextUtils;
import androidx.collection.ArrayMap;
import java.util.Map;

public class HttpHeaders {
   private final Map<String, Map<String, String>> mHeaders = new ArrayMap();

   HttpHeaders() {
   }

   public static HttpHeaders create() {
      return new HttpHeaders();
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private String subBaseUrl(String var1) {
      if (TextUtils.isEmpty(var1)) {
         return var1;
      } else {
         try {
            var5 = Uri.parse(var1);
         } catch (Throwable var4) {
            var4.printStackTrace();
            return "";
         }

         if (!TextUtils.isEmpty(var5.getScheme()) && !TextUtils.isEmpty(var5.getAuthority())) {
            StringBuilder var2 = new StringBuilder();
            var2.append(var5.getScheme());
            var2.append("://");
            var2.append(var5.getAuthority());
            return var2.toString();
         } else {
            return "";
         }
      }
   }

   public void additionalHttpHeader(String var1, String var2, String var3) {
      if (var1 != null) {
         String var5 = this.subBaseUrl(var1);
         Map var6 = this.getHeaders();
         Map var4 = (Map)var6.get(this.subBaseUrl(var5));
         Object var7 = var4;
         if (var4 == null) {
            var7 = new ArrayMap();
         }

         var7.put(var2, var3);
         var6.put(var5, var7);
      }
   }

   public void additionalHttpHeaders(String var1, Map<String, String> var2) {
      if (var1 != null) {
         String var3 = this.subBaseUrl(var1);
         Map var4 = this.getHeaders();
         Object var5 = var2;
         if (var2 == null) {
            var5 = new ArrayMap();
         }

         var4.put(var3, var5);
      }
   }

   public Map<String, Map<String, String>> getHeaders() {
      return this.mHeaders;
   }

   public Map<String, String> getHeaders(String var1) {
      String var2 = this.subBaseUrl(var1);
      if (this.mHeaders.get(var2) == null) {
         ArrayMap var3 = new ArrayMap();
         this.mHeaders.put(var2, var3);
         return var3;
      } else {
         return this.mHeaders.get(var2);
      }
   }

   public boolean isEmptyHeaders(String var1) {
      Map var3 = this.getHeaders(this.subBaseUrl(var1));
      boolean var2;
      if (var3 != null && !var3.isEmpty()) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   public void removeHttpHeader(String var1, String var2) {
      if (var1 != null) {
         var1 = this.subBaseUrl(var1);
         Map var4 = this.getHeaders().get(var1);
         if (var4 != null) {
            var4.remove(var2);
         }
      }
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("HttpHeaders{mHeaders=");
      var1.append(this.mHeaders);
      var1.append('}');
      return var1.toString();
   }
}
