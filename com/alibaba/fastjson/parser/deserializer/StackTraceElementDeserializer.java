package com.alibaba.fastjson.parser.deserializer;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.fastjson.parser.JSONLexer;
import com.alibaba.fastjson.parser.JSONToken;
import java.lang.reflect.Type;

public class StackTraceElementDeserializer implements ObjectDeserializer {
   public static final StackTraceElementDeserializer instance = new StackTraceElementDeserializer();

   @Override
   public <T> T deserialze(DefaultJSONParser var1, Type var2, Object var3) {
      JSONLexer var10 = var1.lexer;
      if (var10.token() == 8) {
         var10.nextToken();
         return null;
      } else if (var10.token() != 12 && var10.token() != 16) {
         StringBuilder var13 = new StringBuilder();
         var13.append("syntax error: ");
         var13.append(JSONToken.name(var10.token()));
         throw new JSONException(var13.toString());
      } else {
         String var9 = null;
         String var8 = null;
         String var7 = var8;
         int var5 = 0;

         int var4;
         String var6;
         while (true) {
            String var14 = var10.scanSymbol(var1.getSymbolTable());
            if (var14 == null) {
               if (var10.token() == 13) {
                  var10.nextToken(16);
                  var15 = var9;
                  var3 = var8;
                  var6 = var7;
                  var4 = var5;
                  break;
               }

               if (var10.token() == 16 && var10.isEnabled(Feature.AllowArbitraryCommas)) {
                  continue;
               }
            }

            var10.nextTokenWithColon(4);
            if ("className".equals(var14)) {
               if (var10.token() == 8) {
                  var15 = null;
                  var3 = var8;
                  var6 = var7;
                  var4 = var5;
               } else {
                  if (var10.token() != 4) {
                     throw new JSONException("syntax error");
                  }

                  var15 = var10.stringVal();
                  var3 = var8;
                  var6 = var7;
                  var4 = var5;
               }
            } else if ("methodName".equals(var14)) {
               if (var10.token() == 8) {
                  var3 = null;
                  var15 = var9;
                  var6 = var7;
                  var4 = var5;
               } else {
                  if (var10.token() != 4) {
                     throw new JSONException("syntax error");
                  }

                  var3 = var10.stringVal();
                  var15 = var9;
                  var6 = var7;
                  var4 = var5;
               }
            } else if ("fileName".equals(var14)) {
               if (var10.token() == 8) {
                  var6 = null;
                  var15 = var9;
                  var3 = var8;
                  var4 = var5;
               } else {
                  if (var10.token() != 4) {
                     throw new JSONException("syntax error");
                  }

                  var6 = var10.stringVal();
                  var15 = var9;
                  var3 = var8;
                  var4 = var5;
               }
            } else if ("lineNumber".equals(var14)) {
               if (var10.token() == 8) {
                  var4 = 0;
                  var15 = var9;
                  var3 = var8;
                  var6 = var7;
               } else {
                  if (var10.token() != 2) {
                     throw new JSONException("syntax error");
                  }

                  var4 = var10.intValue();
                  var15 = var9;
                  var3 = var8;
                  var6 = var7;
               }
            } else if ("nativeMethod".equals(var14)) {
               if (var10.token() == 8) {
                  var10.nextToken(16);
                  var15 = var9;
                  var3 = var8;
                  var6 = var7;
                  var4 = var5;
               } else if (var10.token() == 6) {
                  var10.nextToken(16);
                  var15 = var9;
                  var3 = var8;
                  var6 = var7;
                  var4 = var5;
               } else {
                  if (var10.token() != 7) {
                     throw new JSONException("syntax error");
                  }

                  var10.nextToken(16);
                  var15 = var9;
                  var3 = var8;
                  var6 = var7;
                  var4 = var5;
               }
            } else if (var14 == JSON.DEFAULT_TYPE_KEY) {
               if (var10.token() == 4) {
                  String var16 = var10.stringVal();
                  if (!var16.equals("java.lang.StackTraceElement")) {
                     StringBuilder var11 = new StringBuilder();
                     var11.append("syntax error : ");
                     var11.append(var16);
                     throw new JSONException(var11.toString());
                  }

                  var15 = var9;
                  var3 = var8;
                  var6 = var7;
                  var4 = var5;
               } else {
                  if (var10.token() != 8) {
                     throw new JSONException("syntax error");
                  }

                  var15 = var9;
                  var3 = var8;
                  var6 = var7;
                  var4 = var5;
               }
            } else if ("moduleName".equals(var14)) {
               if (var10.token() == 8) {
                  var15 = var9;
                  var3 = var8;
                  var6 = var7;
                  var4 = var5;
               } else {
                  if (var10.token() != 4) {
                     throw new JSONException("syntax error");
                  }

                  var10.stringVal();
                  var15 = var9;
                  var3 = var8;
                  var6 = var7;
                  var4 = var5;
               }
            } else if ("moduleVersion".equals(var14)) {
               if (var10.token() == 8) {
                  var15 = var9;
                  var3 = var8;
                  var6 = var7;
                  var4 = var5;
               } else {
                  if (var10.token() != 4) {
                     throw new JSONException("syntax error");
                  }

                  var10.stringVal();
                  var15 = var9;
                  var3 = var8;
                  var6 = var7;
                  var4 = var5;
               }
            } else {
               if (!"classLoaderName".equals(var14)) {
                  StringBuilder var12 = new StringBuilder();
                  var12.append("syntax error : ");
                  var12.append(var14);
                  throw new JSONException(var12.toString());
               }

               if (var10.token() == 8) {
                  var15 = var9;
                  var3 = var8;
                  var6 = var7;
                  var4 = var5;
               } else {
                  if (var10.token() != 4) {
                     throw new JSONException("syntax error");
                  }

                  var10.stringVal();
                  var4 = var5;
                  var6 = var7;
                  var3 = var8;
                  var15 = var9;
               }
            }

            var9 = var15;
            var8 = var3;
            var7 = var6;
            var5 = var4;
            if (var10.token() == 13) {
               var10.nextToken(16);
               break;
            }
         }

         return (T)(new StackTraceElement(var15, var3, var6, var4));
      }
   }

   @Override
   public int getFastMatchToken() {
      return 12;
   }
}
