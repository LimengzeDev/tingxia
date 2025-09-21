package com.alibaba.fastjson.asm;

import com.alibaba.fastjson.annotation.JSONType;
import com.alibaba.fastjson.util.ASMUtils;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.Map;

public class TypeCollector {
   private static String JSONType = ASMUtils.desc(JSONType.class);
   private static final Map<String, String> primitives = new HashMap<String, String>() {
      {
         this.put("int", "I");
         this.put("boolean", "Z");
         this.put("byte", "B");
         this.put("char", "C");
         this.put("short", "S");
         this.put("float", "F");
         this.put("long", "J");
         this.put("double", "D");
      }
   };
   protected MethodCollector collector;
   protected boolean jsonType;
   private final String methodName;
   private final Class<?>[] parameterTypes;

   public TypeCollector(String var1, Class<?>[] var2) {
      this.methodName = var1;
      this.parameterTypes = var2;
      this.collector = null;
   }

   private boolean correctTypeName(Type var1, String var2) {
      String var5 = var1.getClassName();

      StringBuilder var4;
      for (var4 = new StringBuilder(); var5.endsWith("[]"); var5 = var5.substring(0, var5.length() - 2)) {
         var4.append('[');
      }

      String var3 = var5;
      if (var4.length() != 0) {
         Map var6 = primitives;
         if (var6.containsKey(var5)) {
            var4.append((String)var6.get(var5));
            var3 = var4.toString();
         } else {
            var4.append('L');
            var4.append(var5);
            var4.append(';');
            var3 = var4.toString();
         }
      }

      return var3.equals(var2);
   }

   public String[] getParameterNamesForMethod() {
      MethodCollector var1 = this.collector;
      return var1 != null && var1.debugInfoPresent ? this.collector.getResult().split(",") : new String[0];
   }

   public boolean hasJsonType() {
      return this.jsonType;
   }

   public boolean matched() {
      boolean var1;
      if (this.collector != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public void visitAnnotation(String var1) {
      if (JSONType.equals(var1)) {
         this.jsonType = true;
      }
   }

   protected MethodCollector visitMethod(int var1, String var2, String var3) {
      if (this.collector != null) {
         return null;
      } else if (!var2.equals(this.methodName)) {
         return null;
      } else {
         Type[] var11 = Type.getArgumentTypes(var3);
         int var8 = var11.length;
         byte var7 = 0;
         int var6 = 0;
         int var4 = 0;

         while (var6 < var8) {
            int var5;
            label37: {
               var2 = var11[var6].getClassName();
               if (!var2.equals("long")) {
                  var5 = var4;
                  if (!var2.equals("double")) {
                     break label37;
                  }
               }

               var5 = var4 + 1;
            }

            var6++;
            var4 = var5;
         }

         int var12 = var7;
         if (var11.length != this.parameterTypes.length) {
            return null;
         } else {
            while (var12 < var11.length) {
               if (!this.correctTypeName(var11[var12], this.parameterTypes[var12].getName())) {
                  return null;
               }

               var12++;
            }

            MethodCollector var10 = new MethodCollector(Modifier.isStatic(var1) ^ 1, var11.length + var4);
            this.collector = var10;
            return var10;
         }
      }
   }
}
