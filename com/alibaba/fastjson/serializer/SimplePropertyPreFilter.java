package com.alibaba.fastjson.serializer;

import java.util.HashSet;
import java.util.Set;

public class SimplePropertyPreFilter implements PropertyPreFilter {
   private final Class<?> clazz;
   private final Set<String> excludes;
   private final Set<String> includes = new HashSet<>();
   private int maxLevel;

   public SimplePropertyPreFilter(Class<?> var1, String... var2) {
      this.excludes = new HashSet<>();
      int var3 = 0;
      this.maxLevel = 0;
      this.clazz = var1;

      for (int var4 = var2.length; var3 < var4; var3++) {
         String var5 = var2[var3];
         if (var5 != null) {
            this.includes.add(var5);
         }
      }
   }

   public SimplePropertyPreFilter(String... var1) {
      this(null, var1);
   }

   @Override
   public boolean apply(JSONSerializer var1, Object var2, String var3) {
      boolean var6 = true;
      if (var2 == null) {
         return true;
      } else {
         Class var7 = this.clazz;
         if (var7 != null && !var7.isInstance(var2)) {
            return true;
         } else if (this.excludes.contains(var3)) {
            return false;
         } else {
            if (this.maxLevel > 0) {
               SerialContext var8 = var1.context;

               for (int var4 = 0; var8 != null; var8 = var8.parent) {
                  if (++var4 > this.maxLevel) {
                     return false;
                  }
               }
            }

            boolean var5 = var6;
            if (this.includes.size() != 0) {
               if (this.includes.contains(var3)) {
                  var5 = var6;
               } else {
                  var5 = false;
               }
            }

            return var5;
         }
      }
   }

   public Class<?> getClazz() {
      return this.clazz;
   }

   public Set<String> getExcludes() {
      return this.excludes;
   }

   public Set<String> getIncludes() {
      return this.includes;
   }

   public int getMaxLevel() {
      return this.maxLevel;
   }

   public void setMaxLevel(int var1) {
      this.maxLevel = var1;
   }
}
