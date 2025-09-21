package com.alibaba.fastjson.parser.deserializer;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.fastjson.parser.JSONLexer;
import com.alibaba.fastjson.parser.ParserConfig;
import com.alibaba.fastjson.util.FieldInfo;
import com.alibaba.fastjson.util.TypeUtils;
import java.lang.reflect.Constructor;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Map.Entry;

public class ThrowableDeserializer extends JavaBeanDeserializer {
   public ThrowableDeserializer(ParserConfig var1, Class<?> var2) {
      super(var1, var2, var2);
   }

   private Throwable createException(String var1, Throwable var2, Class<?> var3) throws Exception {
      Constructor[] var12 = var3.getConstructors();
      int var5 = var12.length;
      Constructor var8 = null;
      Constructor var7 = null;
      Constructor var6 = var7;
      int var4 = 0;

      while (var4 < var5) {
         Constructor var14 = var12[var4];
         Class[] var13 = var14.getParameterTypes();
         Constructor var9;
         Constructor var10;
         Constructor var11;
         if (var13.length == 0) {
            var9 = var8;
            var10 = var7;
            var11 = var14;
         } else if (var13.length == 1 && var13[0] == String.class) {
            var9 = var8;
            var10 = var14;
            var11 = var6;
         } else {
            var9 = var8;
            var10 = var7;
            var11 = var6;
            if (var13.length == 2) {
               var9 = var8;
               var10 = var7;
               var11 = var6;
               if (var13[0] == String.class) {
                  var9 = var8;
                  var10 = var7;
                  var11 = var6;
                  if (var13[1] == Throwable.class) {
                     var11 = var6;
                     var10 = var7;
                     var9 = var14;
                  }
               }
            }
         }

         var4++;
         var8 = var9;
         var7 = var10;
         var6 = var11;
      }

      if (var8 != null) {
         return (Throwable)var8.newInstance(var1, var2);
      } else if (var7 != null) {
         return (Throwable)var7.newInstance(var1);
      } else {
         return var6 != null ? (Throwable)var6.newInstance() : null;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   @Override
   public <T> T deserialze(DefaultJSONParser var1, Type var2, Object var3) {
      JSONLexer var14 = var1.lexer;
      int var4 = var14.token();
      Object var13 = null;
      if (var4 == 8) {
         var14.nextToken();
         return null;
      } else {
         if (var1.getResolveStatus() == 2) {
            var1.setResolveStatus(0);
         } else if (var14.token() != 12) {
            throw new JSONException("syntax error");
         }

         label137: {
            if (var2 != null && var2 instanceof Class) {
               var3 = (Class)var2;
               if (Throwable.class.isAssignableFrom(var3)) {
                  break label137;
               }
            }

            var3 = null;
         }

         HashMap var19 = null;
         Throwable var7 = null;
         Entry var6 = var7;
         Object var5 = var7;

         HashMap var8;
         Class var12;
         while (true) {
            String var9 = var14.scanSymbol(var1.getSymbolTable());
            if (var9 == null) {
               if (var14.token() == 13) {
                  var14.nextToken(16);
                  var8 = var19;
                  var12 = var3;
                  break;
               }

               if (var14.token() == 16 && var14.isEnabled(Feature.AllowArbitraryCommas)) {
                  continue;
               }
            }

            var14.nextTokenWithColon(4);
            Object var10;
            Object var11;
            Throwable var32;
            if (JSON.DEFAULT_TYPE_KEY.equals(var9)) {
               if (var14.token() != 4) {
                  throw new JSONException("syntax error");
               }

               String var22 = var14.stringVal();
               var12 = var1.getConfig().checkAutoType(var22, Throwable.class, var14.getFeatures());
               var14.nextToken(16);
               var8 = var19;
               var32 = var7;
               var10 = var6;
               var11 = var5;
            } else if ("message".equals(var9)) {
               if (var14.token() == 8) {
                  var10 = null;
               } else {
                  if (var14.token() != 4) {
                     throw new JSONException("syntax error");
                  }

                  var10 = var14.stringVal();
               }

               var14.nextToken();
               var8 = var19;
               var32 = var7;
               var11 = var5;
               var12 = var3;
            } else if ("cause".equals(var9)) {
               var32 = this.deserialze(var1, null, "cause");
               var8 = var19;
               var10 = var6;
               var11 = var5;
               var12 = var3;
            } else if ("stackTrace".equals(var9)) {
               var11 = var1.parseObject(StackTraceElement[].class);
               var8 = var19;
               var32 = var7;
               var10 = var6;
               var12 = var3;
            } else {
               var8 = var19;
               if (var19 == null) {
                  var8 = new HashMap();
               }

               var8.put(var9, var1.parse());
               var12 = var3;
               var11 = var5;
               var10 = var6;
               var32 = var7;
            }

            var19 = var8;
            var7 = var32;
            var6 = (Entry)var10;
            var5 = var11;
            var3 = var12;
            if (var14.token() == 13) {
               var14.nextToken(16);
               var5 = var11;
               var6 = (Entry)var10;
               var7 = var32;
               break;
            }
         }

         Object var20;
         if (var12 == null) {
            var20 = new Exception(var6, var7);
         } else {
            label148: {
               if (!Throwable.class.isAssignableFrom(var12)) {
                  StringBuilder var18 = new StringBuilder();
                  var18.append("type not match, not Throwable. ");
                  var18.append(var12.getName());
                  throw new JSONException(var18.toString());
               }

               Exception var10000;
               label146: {
                  try {
                     var3 = this.createException(var6, var7, var12);
                  } catch (Exception var16) {
                     var10000 = var16;
                     boolean var10001 = false;
                     break label146;
                  }

                  var20 = var3;
                  if (var3 != null) {
                     break label148;
                  }

                  try {
                     var20 = new Exception(var6, var7);
                     break label148;
                  } catch (Exception var15) {
                     var10000 = var15;
                     boolean var34 = false;
                  }
               }

               Exception var17 = var10000;
               throw new JSONException("create instance error", var17);
            }
         }

         if (var5 != null) {
            var20.setStackTrace((StackTraceElement[])var5);
         }

         if (var8 != null) {
            var3 = (JavaBeanDeserializer)var13;
            if (var12 != null) {
               if (var12 == this.clazz) {
                  var3 = this;
               } else {
                  var5 = var1.getConfig().getDeserializer(var12);
                  var3 = (JavaBeanDeserializer)var13;
                  if (var5 instanceof JavaBeanDeserializer) {
                     var3 = (JavaBeanDeserializer)var5;
                  }
               }
            }

            if (var3 != null) {
               for (var6 : var8.entrySet()) {
                  var5 = (String)var6.getKey();
                  var6 = var6.getValue();
                  FieldDeserializer var31 = var3.getFieldDeserializer((String)var5);
                  if (var31 != null) {
                     FieldInfo var33 = var31.fieldInfo;
                     var5 = var6;
                     if (!var33.fieldClass.isInstance(var6)) {
                        var5 = TypeUtils.cast(var6, var33.fieldType, var1.getConfig());
                     }

                     var31.setValue(var20, var5);
                  }
               }
            }
         }

         return (T)var20;
      }
   }

   @Override
   public int getFastMatchToken() {
      return 12;
   }
}
