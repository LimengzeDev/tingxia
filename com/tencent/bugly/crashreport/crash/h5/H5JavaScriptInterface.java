package com.tencent.bugly.crashreport.crash.h5;

import android.webkit.JavascriptInterface;
import com.tencent.bugly.crashreport.CrashReport;
import com.tencent.bugly.crashreport.inner.InnerApi;
import com.tencent.bugly.proguard.al;
import com.tencent.bugly.proguard.ap;
import com.tencent.bugly.proguard.bb;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONObject;

public class H5JavaScriptInterface {
   private static HashSet<Integer> a = new HashSet<>();
   private String b = null;
   private Thread c = null;
   private String d = null;
   private Map<String, String> e = null;

   private H5JavaScriptInterface() {
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static bb a(String var0) {
      if (var0 != null && var0.length() > 0) {
         Throwable var10000;
         label1301: {
            JSONObject var2;
            try {
               var2 = new JSONObject(var0);
               var244 = new bb();
               var244.a = var2.getString("projectRoot");
               if (var244.a == null) {
                  return null;
               }
            } catch (Throwable var238) {
               var10000 = var238;
               boolean var10001 = false;
               break label1301;
            }

            try {
               var244.b = var2.getString("context");
               if (var244.b == null) {
                  return null;
               }
            } catch (Throwable var243) {
               var10000 = var243;
               boolean var258 = false;
               break label1301;
            }

            try {
               var244.c = var2.getString("url");
               if (var244.c == null) {
                  return null;
               }
            } catch (Throwable var237) {
               var10000 = var237;
               boolean var259 = false;
               break label1301;
            }

            try {
               var244.d = var2.getString("userAgent");
               if (var244.d == null) {
                  return null;
               }
            } catch (Throwable var242) {
               var10000 = var242;
               boolean var260 = false;
               break label1301;
            }

            try {
               var244.e = var2.getString("language");
               if (var244.e == null) {
                  return null;
               }
            } catch (Throwable var236) {
               var10000 = var236;
               boolean var261 = false;
               break label1301;
            }

            try {
               var244.f = var2.getString("name");
               if (var244.f == null || var244.f.equals("null")) {
                  return null;
               }
            } catch (Throwable var241) {
               var10000 = var241;
               boolean var262 = false;
               break label1301;
            }

            String var3;
            try {
               var3 = var2.getString("stacktrace");
            } catch (Throwable var235) {
               var10000 = var235;
               boolean var263 = false;
               break label1301;
            }

            if (var3 == null) {
               return null;
            }

            int var1;
            try {
               var1 = var3.indexOf("\n");
            } catch (Throwable var234) {
               var10000 = var234;
               boolean var264 = false;
               break label1301;
            }

            if (var1 < 0) {
               label1236:
               try {
                  al.d("H5 crash stack's format is wrong!");
                  return null;
               } catch (Throwable var230) {
                  var10000 = var230;
                  boolean var271 = false;
                  break label1236;
               }
            } else {
               label1304: {
                  try {
                     var244.h = var3.substring(var1 + 1);
                     var244.g = var3.substring(0, var1);
                     var1 = var244.g.indexOf(":");
                  } catch (Throwable var233) {
                     var10000 = var233;
                     boolean var265 = false;
                     break label1304;
                  }

                  if (var1 > 0) {
                     try {
                        var244.g = var244.g.substring(var1 + 1);
                     } catch (Throwable var232) {
                        var10000 = var232;
                        boolean var266 = false;
                        break label1304;
                     }
                  }

                  try {
                     var244.i = var2.getString("file");
                     if (var244.f == null) {
                        return null;
                     }
                  } catch (Throwable var240) {
                     var10000 = var240;
                     boolean var267 = false;
                     break label1304;
                  }

                  try {
                     var244.j = var2.getLong("lineNumber");
                     if (var244.j < 0L) {
                        return null;
                     }
                  } catch (Throwable var231) {
                     var10000 = var231;
                     boolean var268 = false;
                     break label1304;
                  }

                  try {
                     var244.k = var2.getLong("columnNumber");
                     if (var244.k < 0L) {
                        return null;
                     }
                  } catch (Throwable var239) {
                     var10000 = var239;
                     boolean var269 = false;
                     break label1304;
                  }

                  label1234:
                  try {
                     al.a("H5 crash information is following: ");
                     StringBuilder var247 = new StringBuilder("[projectRoot]: ");
                     var247.append(var244.a);
                     al.a(var247.toString());
                     StringBuilder var248 = new StringBuilder("[context]: ");
                     var248.append(var244.b);
                     al.a(var248.toString());
                     StringBuilder var249 = new StringBuilder("[url]: ");
                     var249.append(var244.c);
                     al.a(var249.toString());
                     StringBuilder var250 = new StringBuilder("[userAgent]: ");
                     var250.append(var244.d);
                     al.a(var250.toString());
                     StringBuilder var251 = new StringBuilder("[language]: ");
                     var251.append(var244.e);
                     al.a(var251.toString());
                     StringBuilder var252 = new StringBuilder("[name]: ");
                     var252.append(var244.f);
                     al.a(var252.toString());
                     StringBuilder var253 = new StringBuilder("[message]: ");
                     var253.append(var244.g);
                     al.a(var253.toString());
                     StringBuilder var254 = new StringBuilder("[stacktrace]: \n");
                     var254.append(var244.h);
                     al.a(var254.toString());
                     StringBuilder var255 = new StringBuilder("[file]: ");
                     var255.append(var244.i);
                     al.a(var255.toString());
                     StringBuilder var256 = new StringBuilder("[lineNumber]: ");
                     var256.append(var244.j);
                     al.a(var256.toString());
                     StringBuilder var257 = new StringBuilder("[columnNumber]: ");
                     var257.append(var244.k);
                     al.a(var257.toString());
                     return var244;
                  } catch (Throwable var229) {
                     var10000 = var229;
                     boolean var270 = false;
                     break label1234;
                  }
               }
            }
         }

         Throwable var245 = var10000;
         if (!al.a(var245)) {
            var245.printStackTrace();
         }
      }

      return null;
   }

   public static H5JavaScriptInterface getInstance(CrashReport.a var0) {
      String var2 = null;
      if (var0 != null && !a.contains(var0.hashCode())) {
         H5JavaScriptInterface var3 = new H5JavaScriptInterface();
         a.add(var0.hashCode());
         Thread var4 = Thread.currentThread();
         var3.c = var4;
         if (var4 != null) {
            StringBuilder var5 = new StringBuilder();
            var5.append("\n");

            for (int var1 = 2; var1 < var4.getStackTrace().length; var1++) {
               StackTraceElement var6 = var4.getStackTrace()[var1];
               if (!var6.toString().contains("crashreport")) {
                  var5.append(var6.toString());
                  var5.append("\n");
               }
            }

            var2 = var5.toString();
         }

         var3.d = var2;
         HashMap var8 = new HashMap();
         StringBuilder var7 = new StringBuilder();
         var7.append(var0.c());
         var8.put("[WebView] ContentDescription", var7.toString());
         var3.e = var8;
         return var3;
      } else {
         return null;
      }
   }

   @JavascriptInterface
   public void printLog(String var1) {
      al.d("Log from js: %s", var1);
   }

   @JavascriptInterface
   public void reportJSException(String var1) {
      if (var1 == null) {
         al.d("Payload from JS is null.");
      } else {
         String var2 = ap.c(var1.getBytes());
         String var3 = this.b;
         if (var3 != null && var3.equals(var2)) {
            al.d("Same payload from js. Please check whether you've injected bugly.js more than one times.");
         } else {
            this.b = var2;
            al.d("Handling JS exception ...");
            bb var5 = a(var1);
            if (var5 == null) {
               al.d("Failed to parse payload.");
            } else {
               LinkedHashMap var4 = new LinkedHashMap();
               LinkedHashMap var6 = new LinkedHashMap();
               if (var5.a != null) {
                  var6.put("[JS] projectRoot", var5.a);
               }

               if (var5.b != null) {
                  var6.put("[JS] context", var5.b);
               }

               if (var5.c != null) {
                  var6.put("[JS] url", var5.c);
               }

               if (var5.d != null) {
                  var6.put("[JS] userAgent", var5.d);
               }

               if (var5.i != null) {
                  var6.put("[JS] file", var5.i);
               }

               if (var5.j != 0L) {
                  var6.put("[JS] lineNumber", Long.toString(var5.j));
               }

               var4.putAll(var6);
               var4.putAll(this.e);
               var4.put("Java Stack", this.d);
               Thread var7 = this.c;
               if (var5 != null) {
                  InnerApi.postH5CrashAsync(var7, var5.f, var5.g, var5.h, var4);
               }
            }
         }
      }
   }
}
