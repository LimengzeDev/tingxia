package com.alibaba.fastjson.support.hsf;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.JSONLexerBase;
import com.alibaba.fastjson.parser.ParseContext;
import com.alibaba.fastjson.parser.SymbolTable;
import com.alibaba.fastjson.util.TypeUtils;
import java.lang.reflect.Method;
import java.lang.reflect.Type;

public class HSFJSONUtils {
   static final char[] fieldName_argsObjs = "\"argsObjs\"".toCharArray();
   static final char[] fieldName_argsTypes = "\"argsTypes\"".toCharArray();
   static final char[] fieldName_type = "\"@type\":".toCharArray();
   static final SymbolTable typeSymbolTable = new SymbolTable(1024);

   public static Object[] parseInvocationArguments(String var0, MethodLocator var1) {
      DefaultJSONParser var9 = new DefaultJSONParser(var0);
      JSONLexerBase var10 = (JSONLexerBase)var9.getLexer();
      Object var6 = null;
      Object var7 = null;
      ParseContext var11 = var9.setContext(null, null);
      int var4 = var10.token();
      int var2 = 0;
      byte var3 = 0;
      Object[] var15;
      if (var4 == 12) {
         char[] var13 = fieldName_argsTypes;
         SymbolTable var12 = typeSymbolTable;
         String[] var8 = var10.scanFieldStringArray(var13, -1, var12);
         String[] var5 = var8;
         if (var8 == null) {
            var5 = var8;
            if (var10.matchStat == -2) {
               var5 = var8;
               if ("com.alibaba.fastjson.JSONObject".equals(var10.scanFieldString(fieldName_type))) {
                  var5 = var10.scanFieldStringArray(var13, -1, var12);
               }
            }
         }

         Method var23 = var1.findMethod(var5);
         if (var23 == null) {
            var10.close();
            JSONObject var14 = JSON.parseObject(var0);
            Method var17 = var1.findMethod(var14.getObject("argsTypes", String[].class));
            JSONArray var24 = var14.getJSONArray("argsObjs");
            if (var24 == null) {
               var15 = (Object[])var6;
            } else {
               var6 = var17.getGenericParameterTypes();
               Object[] var18 = new Object[((Object[])var6).length];
               var2 = var3;

               while (true) {
                  var15 = var18;
                  if (var2 >= ((Object[])var6).length) {
                     break;
                  }

                  var18[var2] = var24.getObject(var2, (Type)((Object[])var6)[var2]);
                  var2++;
               }
            }
         } else {
            Type[] var19 = var23.getGenericParameterTypes();
            var10.skipWhitespace();
            if (var10.getCurrent() == ',') {
               var10.next();
            }

            var15 = (Object[])var7;
            if (var10.matchField2(fieldName_argsObjs)) {
               var10.nextToken();
               ParseContext var25 = var9.setContext(var11, null, "argsObjs");
               var15 = var9.parseArray(var19);
               var25.object = var15;
               var9.accept(13);
               var9.handleResovleTask(null);
            }

            var9.close();
         }
      } else {
         var15 = (Object[])var6;
         if (var4 == 14) {
            String[] var16 = var10.scanFieldStringArray(null, -1, typeSymbolTable);
            var10.skipWhitespace();
            char var22 = var10.getCurrent();
            if (var22 == ']') {
               var7 = var1.findMethod(null).getGenericParameterTypes();

               for (var6 = new Object[var16.length]; var2 < var16.length; var2++) {
                  Type var26 = (Type)((Object[])var7)[var2];
                  String var20 = var16[var2];
                  if (var26 != String.class) {
                     ((Object[])var6)[var2] = TypeUtils.cast(var20, var26, var9.getConfig());
                  } else {
                     ((Object[])var6)[var2] = var20;
                  }
               }

               return (Object[])var6;
            }

            if (var22 == ',') {
               var10.next();
               var10.skipWhitespace();
            }

            var10.nextToken(14);
            var15 = var9.parseArray(var1.findMethod(var16).getGenericParameterTypes());
            var10.close();
         }
      }

      return var15;
   }
}
