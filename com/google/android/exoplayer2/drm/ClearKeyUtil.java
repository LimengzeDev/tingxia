package com.google.android.exoplayer2.drm;

import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

final class ClearKeyUtil {
   private static final String TAG = "ClearKeyUtil";

   private ClearKeyUtil() {
   }

   public static byte[] adjustRequestData(byte[] var0) {
      return Util.SDK_INT >= 27 ? var0 : Util.getUtf8Bytes(base64ToBase64Url(Util.fromUtf8Bytes(var0)));
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static byte[] adjustResponseData(byte[] var0) {
      if (Util.SDK_INT >= 27) {
         return var0;
      } else {
         JSONException var10000;
         label55: {
            StringBuilder var2;
            JSONArray var12;
            try {
               JSONObject var3 = new JSONObject(Util.fromUtf8Bytes(var0));
               var2 = new StringBuilder("{\"keys\":[");
               var12 = var3.getJSONArray("keys");
            } catch (JSONException var9) {
               var10000 = var9;
               boolean var10001 = false;
               break label55;
            }

            int var1 = 0;

            while (true) {
               try {
                  if (var1 >= var12.length()) {
                     break;
                  }
               } catch (JSONException var8) {
                  var10000 = var8;
                  boolean var14 = false;
                  break label55;
               }

               if (var1 != 0) {
                  try {
                     var2.append(",");
                  } catch (JSONException var7) {
                     var10000 = var7;
                     boolean var15 = false;
                     break label55;
                  }
               }

               try {
                  JSONObject var4 = var12.getJSONObject(var1);
                  var2.append("{\"k\":\"");
                  var2.append(base64UrlToBase64(var4.getString("k")));
                  var2.append("\",\"kid\":\"");
                  var2.append(base64UrlToBase64(var4.getString("kid")));
                  var2.append("\",\"kty\":\"");
                  var2.append(var4.getString("kty"));
                  var2.append("\"}");
               } catch (JSONException var6) {
                  var10000 = var6;
                  boolean var16 = false;
                  break label55;
               }

               var1++;
            }

            try {
               var2.append("]}");
               return Util.getUtf8Bytes(var2.toString());
            } catch (JSONException var5) {
               var10000 = var5;
               boolean var17 = false;
            }
         }

         JSONException var13 = var10000;
         String var10 = String.valueOf(Util.fromUtf8Bytes(var0));
         if (var10.length() != 0) {
            var10 = "Failed to adjust response data: ".concat(var10);
         } else {
            var10 = new String("Failed to adjust response data: ");
         }

         Log.e("ClearKeyUtil", var10, var13);
         return var0;
      }
   }

   private static String base64ToBase64Url(String var0) {
      return var0.replace('+', '-').replace('/', '_');
   }

   private static String base64UrlToBase64(String var0) {
      return var0.replace('-', '+').replace('_', '/');
   }
}
