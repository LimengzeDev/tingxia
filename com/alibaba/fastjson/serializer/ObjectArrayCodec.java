package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.JSONLexer;
import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;
import com.alibaba.fastjson.util.TypeUtils;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

public class ObjectArrayCodec implements ObjectSerializer, ObjectDeserializer {
   public static final ObjectArrayCodec instance = new ObjectArrayCodec();

   private <T> T toObjectArray(DefaultJSONParser var1, Class<?> var2, JSONArray var3) {
      if (var3 == null) {
         return null;
      } else {
         int var7 = var3.size();
         Object var12 = Array.newInstance(var2, var7);

         for (int var4 = 0; var4 < var7; var4++) {
            Object var11 = var3.get(var4);
            if (var11 == var3) {
               Array.set(var12, var4, var12);
            } else if (var2.isArray()) {
               Object var14;
               if (var2.isInstance(var11)) {
                  var14 = var11;
               } else {
                  var14 = this.toObjectArray(var1, var2, (JSONArray)var11);
               }

               Array.set(var12, var4, var14);
            } else {
               Object[] var13;
               label49: {
                  if (var11 instanceof JSONArray) {
                     JSONArray var9 = (JSONArray)var11;
                     int var8 = var9.size();
                     int var5 = 0;

                     boolean var6;
                     for (var6 = false; var5 < var8; var5++) {
                        if (var9.get(var5) == var3) {
                           var9.set(var4, var12);
                           var6 = true;
                        }
                     }

                     if (var6) {
                        var13 = var9.toArray();
                        break label49;
                     }
                  }

                  var13 = null;
               }

               Object var10 = var13;
               if (var13 == null) {
                  var10 = TypeUtils.cast(var11, var2, var1.getConfig());
               }

               Array.set(var12, var4, var10);
            }
         }

         var3.setRelatedArray(var12);
         var3.setComponentType(var2);
         return (T)var12;
      }
   }

   @Override
   public <T> T deserialze(DefaultJSONParser var1, Type var2, Object var3) {
      JSONLexer var7 = var1.lexer;
      int var4 = var7.token();
      Type var6 = null;
      Object var8 = null;
      if (var4 == 8) {
         var7.nextToken(16);
         return null;
      } else if (var4 != 4 && var4 != 26) {
         Object var16;
         if (var2 instanceof GenericArrayType) {
            Type var19 = ((GenericArrayType)var2).getGenericComponentType();
            if (var19 instanceof TypeVariable) {
               TypeVariable var9 = (TypeVariable)var19;
               var16 = var1.getContext().type;
               boolean var5 = var16 instanceof ParameterizedType;
               var4 = 0;
               if (var5) {
                  ParameterizedType var10 = (ParameterizedType)var16;
                  var16 = var10.getRawType();
                  if (var16 instanceof Class) {
                     TypeVariable[] var11 = ((Class)var16).getTypeParameters();
                     var16 = var8;

                     while (true) {
                        var6 = (Type)var16;
                        if (var4 >= var11.length) {
                           break;
                        }

                        if (var11[var4].getName().equals(var9.getName())) {
                           var16 = var10.getActualTypeArguments()[var4];
                        }

                        var4++;
                     }
                  }

                  if (var6 instanceof Class) {
                     var16 = (Class)var6;
                     var6 = var19;
                  } else {
                     var16 = Object.class;
                     var6 = var19;
                  }
               } else {
                  var16 = TypeUtils.getClass(var9.getBounds()[0]);
                  var6 = var19;
               }
            } else {
               var16 = TypeUtils.getClass(var19);
               var6 = var19;
            }
         } else {
            var6 = ((Class)var2).getComponentType();
            var16 = var6;
         }

         JSONArray var20 = new JSONArray();
         var1.parseArray(var6, var20, var3);
         return this.toObjectArray(var1, (Class<?>)var16, var20);
      } else {
         byte[] var12 = var7.bytesValue();
         var7.nextToken(16);
         return (T)(var12.length == 0 && var2 != byte[].class ? null : var12);
      }
   }

   @Override
   public int getFastMatchToken() {
      return 14;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public final void write(JSONSerializer var1, Object var2, Object var3, Type var4, int var5) throws IOException {
      SerializeWriter var9 = var1.out;
      Object[] var10 = (Object[])var2;
      if (var2 == null) {
         var9.writeNull(SerializerFeature.WriteNullListAsEmpty);
      } else {
         int var7 = var10.length;
         int var6 = var7 - 1;
         if (var6 == -1) {
            var9.append("[]");
         } else {
            SerialContext var8 = var1.context;
            var5 = 0;
            var1.setContext(var8, var2, var3, 0);

            Throwable var10000;
            label1176: {
               label1185: {
                  try {
                     var9.append('[');
                     if (!var9.isEnabled(SerializerFeature.PrettyFormat)) {
                        break label1185;
                     }

                     var1.incrementIndent();
                     var1.println();
                  } catch (Throwable var221) {
                     var10000 = var221;
                     boolean var10001 = false;
                     break label1176;
                  }

                  for (; var5 < var7; var5++) {
                     if (var5 != 0) {
                        try {
                           var9.write(44);
                           var1.println();
                        } catch (Throwable var219) {
                           var10000 = var219;
                           boolean var229 = false;
                           break label1176;
                        }
                     }

                     try {
                        var1.writeWithFieldName(var10[var5], var5);
                     } catch (Throwable var220) {
                        var10000 = var220;
                        boolean var230 = false;
                        break label1176;
                     }
                  }

                  try {
                     var1.decrementIdent();
                     var1.println();
                     var9.write(93);
                  } catch (Throwable var208) {
                     var10000 = var208;
                     boolean var231 = false;
                     break label1176;
                  }

                  var1.context = var8;
                  return;
               }

               var3 = null;
               var2 = null;
               var5 = 0;

               while (true) {
                  if (var5 >= var6) {
                     var2 = var10[var6];
                     if (var2 == null) {
                        try {
                           var9.append("null]");
                        } catch (Throwable var211) {
                           var10000 = var211;
                           boolean var238 = false;
                           break;
                        }
                     } else {
                        label1124: {
                           try {
                              if (var1.containsReference(var2)) {
                                 var1.writeReference(var2);
                                 break label1124;
                              }
                           } catch (Throwable var212) {
                              var10000 = var212;
                              boolean var239 = false;
                              break;
                           }

                           try {
                              var1.writeWithFieldName(var2, var6);
                           } catch (Throwable var210) {
                              var10000 = var210;
                              boolean var240 = false;
                              break;
                           }
                        }

                        try {
                           var9.append(']');
                        } catch (Throwable var209) {
                           var10000 = var209;
                           boolean var241 = false;
                           break;
                        }
                     }

                     var1.context = var8;
                     return;
                  }

                  Object var11 = var10[var5];
                  if (var11 == null) {
                     try {
                        var9.append("null,");
                     } catch (Throwable var213) {
                        var10000 = var213;
                        boolean var232 = false;
                        break;
                     }
                  } else {
                     label1179: {
                        try {
                           if (var1.containsReference(var11)) {
                              var1.writeReference(var11);
                              break label1179;
                           }
                        } catch (Throwable var218) {
                           var10000 = var218;
                           boolean var233 = false;
                           break;
                        }

                        try {
                           var4 = var11.getClass();
                        } catch (Throwable var217) {
                           var10000 = var217;
                           boolean var234 = false;
                           break;
                        }

                        if (var4 == var3) {
                           try {
                              var2.write(var1, var11, var5, null, 0);
                           } catch (Throwable var216) {
                              var10000 = var216;
                              boolean var235 = false;
                              break;
                           }
                        } else {
                           try {
                              var2 = var1.getObjectWriter(var4);
                              var2.write(var1, var11, var5, null, 0);
                           } catch (Throwable var215) {
                              var10000 = var215;
                              boolean var236 = false;
                              break;
                           }

                           var3 = var4;
                        }
                     }

                     try {
                        var9.append(',');
                     } catch (Throwable var214) {
                        var10000 = var214;
                        boolean var237 = false;
                        break;
                     }
                  }

                  var5++;
               }
            }

            var2 = var10000;
            var1.context = var8;
            throw var2;
         }
      }
   }
}
