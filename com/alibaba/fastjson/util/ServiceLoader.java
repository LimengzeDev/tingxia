package com.alibaba.fastjson.util;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Set;

public class ServiceLoader {
   private static final String PREFIX = "META-INF/services/";
   private static final Set<String> loadedUrls = new HashSet<>();

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static <T> Set<T> load(Class<T> var0, ClassLoader var1) {
      if (var1 == null) {
         return Collections.emptySet();
      } else {
         HashSet var2 = new HashSet();
         String var3 = var0.getName();
         StringBuilder var22 = new StringBuilder();
         var22.append("META-INF/services/");
         var22.append(var3);
         var3 = var22.toString();
         HashSet var23 = new HashSet();

         label157: {
            Enumeration var5;
            try {
               var5 = var1.getResources(var3);
            } catch (Throwable var21) {
               boolean var10001 = false;
               break label157;
            }

            while (true) {
               Set var4;
               try {
                  if (!var5.hasMoreElements()) {
                     break;
                  }

                  var26 = (URL)var5.nextElement();
                  var4 = loadedUrls;
                  if (var4.contains(var26.toString())) {
                     continue;
                  }
               } catch (Throwable var20) {
                  boolean var28 = false;
                  break;
               }

               try {
                  load(var26, var23);
                  var4.add(var26.toString());
               } catch (Throwable var19) {
                  boolean var29 = false;
                  break;
               }
            }
         }

         for (String var27 : var23) {
            try {
               var2.add(var1.loadClass(var27).newInstance());
            } catch (Exception var18) {
            }
         }

         return var2;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void load(URL var0, Set<String> var1) throws IOException {
      String var3 = null;

      InputStream var4;
      try {
         var4 = var0.openStream();
      } finally {
         ;
      }

      BufferedReader var5;
      try {
         InputStreamReader var62 = new InputStreamReader(var4, "utf-8");
         var5 = new BufferedReader(var62);
      } finally {
         ;
      }

      Throwable var10000;
      while (true) {
         try {
            var3 = var5.readLine();
         } catch (Throwable var61) {
            var10000 = var61;
            boolean var10001 = false;
            break;
         }

         if (var3 == null) {
            IOUtils.close(var5);
            IOUtils.close(var4);
            return;
         }

         int var2;
         try {
            var2 = var3.indexOf(35);
         } catch (Throwable var60) {
            var10000 = var60;
            boolean var67 = false;
            break;
         }

         String var63 = var3;
         if (var2 >= 0) {
            try {
               var63 = var3.substring(0, var2);
            } catch (Throwable var59) {
               var10000 = var59;
               boolean var68 = false;
               break;
            }
         }

         try {
            var64 = var63.trim();
            if (var64.length() == 0) {
               continue;
            }
         } catch (Throwable var58) {
            var10000 = var58;
            boolean var69 = false;
            break;
         }

         try {
            var1.add(var64);
         } catch (Throwable var57) {
            var10000 = var57;
            boolean var70 = false;
            break;
         }
      }

      Throwable var65 = var10000;
      IOUtils.close(var5);
      IOUtils.close(var4);
      throw var65;
   }
}
