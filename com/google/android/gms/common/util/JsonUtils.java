package com.google.android.gms.common.util;

import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class JsonUtils {
   private static final Pattern zza = Pattern.compile("\\\\.");
   private static final Pattern zzb = Pattern.compile("[\\\\\"/\b\f\n\r\t]");

   private JsonUtils() {
   }

   public static boolean areJsonValuesEquivalent(Object var0, Object var1) {
      if (var0 == null && var1 == null) {
         return true;
      } else if (var0 != null && var1 != null) {
         if (var0 instanceof JSONObject && var1 instanceof JSONObject) {
            var0 = var0;
            JSONObject var4 = (JSONObject)var1;
            if (var0.length() != var4.length()) {
               return false;
            } else {
               Iterator var5 = var0.keys();

               while (var5.hasNext()) {
                  var1 = (String)var5.next();
                  if (!var4.has(var1)) {
                     return false;
                  }

                  boolean var12;
                  try {
                     Preconditions.checkNotNull(var1);
                     var12 = areJsonValuesEquivalent(var0.get(var1), var4.get(var1));
                  } catch (JSONException var6) {
                     return false;
                  }

                  if (!var12) {
                     return false;
                  }
               }

               return true;
            }
         } else if (var0 instanceof JSONArray && var1 instanceof JSONArray) {
            JSONArray var8 = (JSONArray)var0;
            JSONArray var10 = (JSONArray)var1;
            if (var8.length() != var10.length()) {
               return false;
            } else {
               for (int var2 = 0; var2 < var8.length(); var2++) {
                  boolean var3;
                  try {
                     var3 = areJsonValuesEquivalent(var8.get(var2), var10.get(var2));
                  } catch (JSONException var7) {
                     return false;
                  }

                  if (!var3) {
                     return false;
                  }
               }

               return true;
            }
         } else {
            return var0.equals(var1);
         }
      } else {
         return false;
      }
   }

   public static String escapeString(String var0) {
      String var2 = var0;
      if (!TextUtils.isEmpty(var0)) {
         Matcher var4 = zzb.matcher(var0);
         StringBuffer var5 = null;

         while (var4.find()) {
            StringBuffer var3 = var5;
            if (var5 == null) {
               var3 = new StringBuffer();
            }

            char var1 = var4.group().charAt(0);
            if (var1 != '\f') {
               if (var1 != '\r') {
                  if (var1 != '"') {
                     if (var1 != '/') {
                        if (var1 != '\\') {
                           switch (var1) {
                              case '\b':
                                 var4.appendReplacement(var3, "\\\\b");
                                 var5 = var3;
                                 break;
                              case '\t':
                                 var4.appendReplacement(var3, "\\\\t");
                                 var5 = var3;
                                 break;
                              case '\n':
                                 var4.appendReplacement(var3, "\\\\n");
                                 var5 = var3;
                                 break;
                              default:
                                 var5 = var3;
                           }
                        } else {
                           var4.appendReplacement(var3, "\\\\\\\\");
                           var5 = var3;
                        }
                     } else {
                        var4.appendReplacement(var3, "\\\\/");
                        var5 = var3;
                     }
                  } else {
                     var4.appendReplacement(var3, "\\\\\\\"");
                     var5 = var3;
                  }
               } else {
                  var4.appendReplacement(var3, "\\\\r");
                  var5 = var3;
               }
            } else {
               var4.appendReplacement(var3, "\\\\f");
               var5 = var3;
            }
         }

         if (var5 == null) {
            return var0;
         }

         var4.appendTail(var5);
         var2 = var5.toString();
      }

      return var2;
   }

   public static String unescapeString(String var0) {
      String var2 = var0;
      if (!TextUtils.isEmpty(var0)) {
         String var3 = zzc.zza(var0);
         Matcher var4 = zza.matcher(var3);
         StringBuffer var6 = null;

         while (var4.find()) {
            StringBuffer var5 = var6;
            if (var6 == null) {
               var5 = new StringBuffer();
            }

            char var1 = var4.group().charAt(1);
            if (var1 != '"') {
               if (var1 != '/') {
                  if (var1 != '\\') {
                     if (var1 != 'b') {
                        if (var1 != 'f') {
                           if (var1 != 'n') {
                              if (var1 != 'r') {
                                 if (var1 != 't') {
                                    throw new IllegalStateException("Found an escaped character that should never be.");
                                 }

                                 var4.appendReplacement(var5, "\t");
                                 var6 = var5;
                              } else {
                                 var4.appendReplacement(var5, "\r");
                                 var6 = var5;
                              }
                           } else {
                              var4.appendReplacement(var5, "\n");
                              var6 = var5;
                           }
                        } else {
                           var4.appendReplacement(var5, "\f");
                           var6 = var5;
                        }
                     } else {
                        var4.appendReplacement(var5, "\b");
                        var6 = var5;
                     }
                  } else {
                     var4.appendReplacement(var5, "\\\\");
                     var6 = var5;
                  }
               } else {
                  var4.appendReplacement(var5, "/");
                  var6 = var5;
               }
            } else {
               var4.appendReplacement(var5, "\"");
               var6 = var5;
            }
         }

         if (var6 == null) {
            return var3;
         }

         var4.appendTail(var6);
         var2 = var6.toString();
      }

      return var2;
   }
}
