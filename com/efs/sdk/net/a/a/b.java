package com.efs.sdk.net.a.a;

import com.efs.sdk.base.core.util.Log;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.zip.GZIPInputStream;

public final class b {
   Map<String, Long> a = new HashMap<>();

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   static long a(f.a var0) {
      label33: {
         IOException var8;
         label32: {
            label37: {
               try {
                  var6 = var0.d();
               } catch (IOException var4) {
                  var8 = var4;
                  boolean var9 = false;
                  break label32;
               } catch (OutOfMemoryError var5) {
                  var10000 = var5;
                  boolean var10001 = false;
                  break label37;
               }

               if (var6 == null) {
                  return 0L;
               }

               try {
                  int var1 = var6.length;
                  return (long)var1;
               } catch (IOException var2) {
                  var8 = var2;
                  boolean var11 = false;
                  break label32;
               } catch (OutOfMemoryError var3) {
                  var10000 = var3;
                  boolean var10 = false;
               }
            }

            var7 = var10000;
            break label33;
         }

         var7 = var8;
      }

      var7.printStackTrace();
      return 0L;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private static ByteArrayOutputStream a(InputStream var0, com.efs.sdk.net.a.b var1, String var2) {
      ByteArrayOutputStream var4 = new ByteArrayOutputStream();
      byte[] var5 = new byte[1024];

      IOException var10000;
      label70:
      while (true) {
         int var3;
         try {
            var3 = var0.read(var5);
         } catch (IOException var14) {
            var10000 = var14;
            boolean var10001 = false;
            break;
         }

         if (var3 >= 0) {
            try {
               var4.write(var5, 0, var3);
            } catch (IOException var7) {
               var10000 = var7;
               boolean var23 = false;
               break;
            }
         } else {
            label63: {
               try {
                  var4.flush();
                  var0 = new ByteArrayInputStream(var4.toByteArray());
                  if ("gzip".equals(var2)) {
                     GZIPInputStream var19 = new GZIPInputStream(var0);
                     InputStreamReader var21 = new InputStreamReader(var19);
                     var16 = new BufferedReader(var21);
                     break label63;
                  }
               } catch (IOException var13) {
                  var10000 = var13;
                  boolean var24 = false;
                  break;
               }

               try {
                  InputStreamReader var18 = new InputStreamReader(var0);
                  var16 = new BufferedReader(var18);
               } catch (IOException var12) {
                  var10000 = var12;
                  boolean var25 = false;
                  break;
               }
            }

            StringBuilder var6;
            try {
               var6 = new StringBuilder();
            } catch (IOException var11) {
               var10000 = var11;
               boolean var26 = false;
               break;
            }

            while (true) {
               try {
                  var22 = var16.readLine();
               } catch (IOException var9) {
                  var10000 = var9;
                  boolean var27 = false;
                  break label70;
               }

               if (var22 == null) {
                  try {
                     var1.i = (long)var6.toString().getBytes().length;
                     return var4;
                  } catch (IOException var8) {
                     var10000 = var8;
                     boolean var29 = false;
                     break label70;
                  }
               }

               try {
                  StringBuilder var20 = new StringBuilder();
                  var20.append(var22);
                  var20.append('\n');
                  var6.append(var20.toString());
               } catch (IOException var10) {
                  var10000 = var10;
                  boolean var28 = false;
                  break label70;
               }
            }
         }
      }

      IOException var17 = var10000;
      Log.e("NetTrace-Interceptor", "parse and save body, e is ".concat(String.valueOf(var17)));
      return var4;
   }

   public static InputStream a(String var0, String var1, String var2, InputStream var3) {
      Log.i("NetTrace-Interceptor", "save interpret response stream");
      com.efs.sdk.net.a.b var6 = com.efs.sdk.net.a.a.a().a(var0);
      var6.h = var1;
      if (var1 != null) {
         boolean var4;
         if (!var1.contains("text") && !var1.contains("json")) {
            var4 = false;
         } else {
            var4 = true;
         }

         if (var4) {
            ByteArrayOutputStream var8 = a(var3, var6, var2);
            ByteArrayInputStream var7 = new ByteArrayInputStream(var8.toByteArray());

            try {
               var8.close();
            } catch (IOException var5) {
               Log.e("NetTrace-Interceptor", "save interpret response stream, e is ".concat(String.valueOf(var5)));
            }

            return var7;
         }
      }

      var6.i = 0L;
      return var3;
   }
}
