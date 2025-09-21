package org.slf4j.impl;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.slf4j.ILoggerFactory;
import org.slf4j.Logger;

class AndroidLoggerFactory implements ILoggerFactory {
   static final String ANONYMOUS_TAG = "null";
   static final int TAG_MAX_LENGTH = 23;
   private final ConcurrentMap<String, Logger> loggerMap = new ConcurrentHashMap<>();

   private static String getSimpleName(String var0) {
      int var1 = var0.length();
      int var2 = var0.lastIndexOf(46);
      if (var2 != -1) {
         if (var1 - ++var2 <= 23) {
            return var0.substring(var2);
         }
      }

      StringBuilder var3 = new StringBuilder();
      var3.append('*');
      var3.append(var0.substring(var1 - 23 + 1));
      return var3.toString();
   }

   static String loggerNameToTag(String var0) {
      if (var0 == null) {
         return "null";
      } else {
         int var4 = var0.length();
         if (var4 <= 23) {
            return var0;
         } else {
            StringBuilder var5 = new StringBuilder(26);
            int var2 = 0;
            int var1 = 0;

            int var6;
            do {
               var6 = var0.indexOf(46, var2);
               if (var6 == -1) {
                  if (var1 != 0 && var1 + (var4 - var2) <= 23) {
                     var5.append(var0, var2, var4);
                     return var5.toString();
                  }

                  return getSimpleName(var0);
               }

               var5.append(var0.charAt(var2));
               if (var6 - var2 > 1) {
                  var5.append('*');
               }

               var5.append('.');
               var2 = var6 + 1;
               var6 = var5.length();
               var1 = var6;
            } while (var6 <= 23);

            return getSimpleName(var0);
         }
      }
   }

   @Override
   public Logger getLogger(String var1) {
      String var3 = loggerNameToTag(var1);
      Logger var2 = this.loggerMap.get(var3);
      Object var4 = var2;
      if (var2 == null) {
         var4 = new AndroidLoggerAdapter(var3);
         var2 = this.loggerMap.putIfAbsent(var3, (Logger)var4);
         if (var2 != null) {
            var4 = var2;
         }
      }

      return (Logger)var4;
   }
}
