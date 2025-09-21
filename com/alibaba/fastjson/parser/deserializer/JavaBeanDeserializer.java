package com.alibaba.fastjson.parser.deserializer;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.JSONValidator;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.fastjson.annotation.JSONType;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.fastjson.parser.JSONLexer;
import com.alibaba.fastjson.parser.JSONLexerBase;
import com.alibaba.fastjson.parser.ParseContext;
import com.alibaba.fastjson.parser.ParserConfig;
import com.alibaba.fastjson.util.FieldInfo;
import com.alibaba.fastjson.util.JavaBeanInfo;
import com.alibaba.fastjson.util.TypeUtils;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public class JavaBeanDeserializer implements ObjectDeserializer {
   private final Map<String, FieldDeserializer> alterNameFieldDeserializers;
   private final ParserConfig.AutoTypeCheckHandler autoTypeCheckHandler;
   public final JavaBeanInfo beanInfo;
   protected final Class<?> clazz;
   private ConcurrentMap<String, Object> extraFieldDeserializers;
   private Map<String, FieldDeserializer> fieldDeserializerMap;
   private final FieldDeserializer[] fieldDeserializers;
   private transient long[] hashArray;
   private transient short[] hashArrayMapping;
   private transient long[] smartMatchHashArray;
   private transient short[] smartMatchHashArrayMapping;
   protected final FieldDeserializer[] sortedFieldDeserializers;

   public JavaBeanDeserializer(ParserConfig var1, JavaBeanInfo var2) {
      Object var9;
      ParserConfig.AutoTypeCheckHandler var17;
      label55: {
         super();
         this.clazz = var2.clazz;
         this.beanInfo = var2;
         JSONType var8 = var2.jsonType;
         var9 = null;
         if (var8 != null && var2.jsonType.autoTypeCheckHandler() != ParserConfig.AutoTypeCheckHandler.class) {
            try {
               var17 = var2.jsonType.autoTypeCheckHandler().newInstance();
               break label55;
            } catch (Exception var13) {
            }
         }

         var17 = null;
      }

      this.autoTypeCheckHandler = var17;
      this.sortedFieldDeserializers = new FieldDeserializer[var2.sortedFields.length];
      int var6 = var2.sortedFields.length;
      byte var5 = 0;
      int var3 = 0;

      for (var18 = var9; var3 < var6; var3++) {
         var9 = var2.sortedFields[var3];
         FieldDeserializer var10 = var1.createFieldDeserializer(var1, var2, var9);
         this.sortedFieldDeserializers[var3] = var10;
         if (var6 > 128) {
            if (this.fieldDeserializerMap == null) {
               this.fieldDeserializerMap = new HashMap<>();
            }

            this.fieldDeserializerMap.put(var9.name, var10);
         }

         String[] var11 = var9.alternateNames;
         int var7 = var11.length;
         int var4 = 0;

         while (var4 < var7) {
            String var12 = var11[var4];
            HashMap var20 = var18;
            if (var18 == null) {
               var20 = new HashMap();
            }

            var20.put(var12, var10);
            var4++;
            var18 = var20;
         }
      }

      this.alterNameFieldDeserializers = var18;
      this.fieldDeserializers = new FieldDeserializer[var2.fields.length];
      int var16 = var2.fields.length;

      for (int var15 = var5; var15 < var16; var15++) {
         FieldDeserializer var14 = this.getFieldDeserializer(var2.fields[var15].name);
         this.fieldDeserializers[var15] = var14;
      }
   }

   public JavaBeanDeserializer(ParserConfig var1, Class<?> var2) {
      this(var1, var2, var2);
   }

   public JavaBeanDeserializer(ParserConfig var1, Class<?> var2, Type var3) {
      this(var1, JavaBeanInfo.build(var2, var3, var1.propertyNamingStrategy, var1.fieldBased, var1.compatibleWithJavaBean, var1.isJacksonCompatible()));
   }

   private Object createFactoryInstance(ParserConfig var1, Object var2) throws IllegalArgumentException, IllegalAccessException, InvocationTargetException {
      return this.beanInfo.factoryMethod.invoke(null, var2);
   }

   protected static JavaBeanDeserializer getSeeAlso(ParserConfig var0, JavaBeanInfo var1, String var2) {
      if (var1.jsonType == null) {
         return null;
      } else {
         Class[] var7 = var1.jsonType.seeAlso();
         int var4 = var7.length;

         for (int var3 = 0; var3 < var4; var3++) {
            ObjectDeserializer var5 = var0.getDeserializer(var7[var3]);
            if (var5 instanceof JavaBeanDeserializer) {
               JavaBeanDeserializer var8 = (JavaBeanDeserializer)var5;
               JavaBeanInfo var6 = var8.beanInfo;
               if (var6.typeName.equals(var2)) {
                  return var8;
               }

               JavaBeanDeserializer var9 = getSeeAlso(var0, var6, var2);
               if (var9 != null) {
                  return var9;
               }
            }
         }

         return null;
      }
   }

   static boolean isSetFlag(int var0, int[] var1) {
      boolean var4 = false;
      if (var1 == null) {
         return false;
      } else {
         int var2 = var0 / 32;
         boolean var3 = var4;
         if (var2 < var1.length) {
            var3 = var4;
            if ((1 << var0 % 32 & var1[var2]) != 0) {
               var3 = true;
            }
         }

         return var3;
      }
   }

   protected static void parseArray(Collection var0, ObjectDeserializer var1, DefaultJSONParser var2, Type var3, Object var4) {
      var4 = (JSONLexerBase)var2.lexer;
      int var5 = var4.token();
      if (var5 == 8) {
         var4.nextToken(16);
         var4.token();
      } else {
         if (var5 != 14) {
            var2.throwException(var5);
         }

         if (var4.getCurrent() == '[') {
            var4.next();
            var4.setToken(14);
         } else {
            var4.nextToken(14);
         }

         if (var4.token() == 15) {
            var4.nextToken();
         } else {
            var5 = 0;

            while (true) {
               var0.add(var1.deserialze(var2, var3, var5));
               var5++;
               if (var4.token() != 16) {
                  var5 = var4.token();
                  if (var5 != 15) {
                     var2.throwException(var5);
                  }

                  if (var4.getCurrent() == ',') {
                     var4.next();
                     var4.setToken(16);
                  } else {
                     var4.nextToken(16);
                  }

                  return;
               }

               if (var4.getCurrent() == '[') {
                  var4.next();
                  var4.setToken(14);
               } else {
                  var4.nextToken(14);
               }
            }
         }
      }
   }

   protected void check(JSONLexer var1, int var2) {
      if (var1.token() != var2) {
         throw new JSONException("syntax error");
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public Object createInstance(DefaultJSONParser var1, Type var2) {
      boolean var5 = var2 instanceof Class;
      int var3 = 0;
      if (var5 && this.clazz.isInterface()) {
         Class var55 = (Class)var2;
         ClassLoader var51 = Thread.currentThread().getContextClassLoader();
         JSONObject var45 = new JSONObject();
         return Proxy.newProxyInstance(var51, new Class[]{var55}, var45);
      } else {
         Constructor var6 = this.beanInfo.defaultConstructor;
         Object var7 = null;
         if (var6 == null && this.beanInfo.factoryMethod == null) {
            return null;
         } else if (this.beanInfo.factoryMethod != null && this.beanInfo.defaultConstructorParameterSize > 0) {
            return null;
         } else {
            JSONException var56;
            label200: {
               label207: {
                  label198: {
                     Constructor var8;
                     label208: {
                        try {
                           var8 = this.beanInfo.defaultConstructor;
                           if (this.beanInfo.defaultConstructorParameterSize == 0) {
                              break label208;
                           }
                        } catch (JSONException var37) {
                           var56 = var37;
                           boolean var57 = false;
                           break label200;
                        } catch (Exception var38) {
                           var56 = var38;
                           boolean var10001 = false;
                           break label207;
                        }

                        ParseContext var10;
                        try {
                           var10 = var1.getContext();
                        } catch (JSONException var27) {
                           var56 = var27;
                           boolean var59 = false;
                           break label200;
                        } catch (Exception var28) {
                           var56 = var28;
                           boolean var58 = false;
                           break label207;
                        }

                        label219: {
                           label189:
                           if (var10 != null) {
                              String var9;
                              String var11;
                              try {
                                 if (var10.object == null) {
                                    break label189;
                                 }

                                 if (!(var2 instanceof Class)) {
                                    break label219;
                                 }

                                 String var46 = ((Class)var2).getName();
                                 var9 = var46.substring(0, var46.lastIndexOf(36));
                                 var47 = var10.object;
                                 var11 = var47.getClass().getName();
                              } catch (JSONException var35) {
                                 var56 = var35;
                                 boolean var61 = false;
                                 break label200;
                              } catch (Exception var36) {
                                 var56 = var36;
                                 boolean var60 = false;
                                 break label207;
                              }

                              var6 = (Constructor)var47;

                              label221: {
                                 try {
                                    if (var11.equals(var9)) {
                                       break label221;
                                    }

                                    var53 = var10.parent;
                                 } catch (JSONException var33) {
                                    var56 = var33;
                                    boolean var63 = false;
                                    break label200;
                                 } catch (Exception var34) {
                                    var56 = var34;
                                    boolean var62 = false;
                                    break label207;
                                 }

                                 label163:
                                 if (var53 != null) {
                                    try {
                                       if (var53.object == null
                                          || !"java.util.ArrayList".equals(var11)
                                             && !"java.util.List".equals(var11)
                                             && !"java.util.Collection".equals(var11)
                                             && !"java.util.Map".equals(var11)
                                             && !"java.util.HashMap".equals(var11)) {
                                          break label163;
                                       }
                                    } catch (JSONException var31) {
                                       var56 = var31;
                                       boolean var65 = false;
                                       break label200;
                                    } catch (Exception var32) {
                                       var56 = var32;
                                       boolean var64 = false;
                                       break label207;
                                    }

                                    var47 = var7;

                                    try {
                                       if (var53.object.getClass().getName().equals(var9)) {
                                          var47 = var53.object;
                                       }
                                    } catch (JSONException var25) {
                                       var56 = var25;
                                       boolean var67 = false;
                                       break label200;
                                    } catch (Exception var26) {
                                       var56 = var26;
                                       boolean var66 = false;
                                       break label207;
                                    }
                                 }

                                 var6 = (Constructor)var47;
                              }

                              label148:
                              if (var6 != null) {
                                 try {
                                    if (var6 instanceof Collection && ((Collection)var6).isEmpty()) {
                                       break label148;
                                    }
                                 } catch (JSONException var29) {
                                    var56 = var29;
                                    boolean var69 = false;
                                    break label200;
                                 } catch (Exception var30) {
                                    var56 = var30;
                                    boolean var68 = false;
                                    break label207;
                                 }

                                 try {
                                    var48 = var8.newInstance(var6);
                                    break label198;
                                 } catch (JSONException var19) {
                                    var56 = var19;
                                    boolean var71 = false;
                                    break label200;
                                 } catch (Exception var20) {
                                    var56 = var20;
                                    boolean var70 = false;
                                    break label207;
                                 }
                              }

                              try {
                                 JSONException var39 = new JSONException("can't create non-static inner class instance.");
                                 throw var39;
                              } catch (JSONException var13) {
                                 var56 = var13;
                                 boolean var73 = false;
                                 break label200;
                              } catch (Exception var14) {
                                 var56 = var14;
                                 boolean var72 = false;
                                 break label207;
                              }
                           }

                           try {
                              JSONException var41 = new JSONException("can't create non-static inner class instance.");
                              throw var41;
                           } catch (JSONException var17) {
                              var56 = var17;
                              boolean var77 = false;
                              break label200;
                           } catch (Exception var18) {
                              var56 = var18;
                              boolean var76 = false;
                              break label207;
                           }
                        }

                        try {
                           JSONException var40 = new JSONException("can't create non-static inner class instance.");
                           throw var40;
                        } catch (JSONException var15) {
                           var56 = var15;
                           boolean var75 = false;
                           break label200;
                        } catch (Exception var16) {
                           var56 = var16;
                           boolean var74 = false;
                           break label207;
                        }
                     }

                     if (var8 != null) {
                        try {
                           var48 = var8.newInstance();
                        } catch (JSONException var23) {
                           var56 = var23;
                           boolean var79 = false;
                           break label200;
                        } catch (Exception var24) {
                           var56 = var24;
                           boolean var78 = false;
                           break label207;
                        }
                     } else {
                        try {
                           var48 = this.beanInfo.factoryMethod.invoke(null);
                        } catch (JSONException var21) {
                           var56 = var21;
                           boolean var81 = false;
                           break label200;
                        } catch (Exception var22) {
                           var56 = var22;
                           boolean var80 = false;
                           break label207;
                        }
                     }
                  }

                  if (var1 != null && var1.lexer.isEnabled(Feature.InitStringFieldAsEmpty)) {
                     FieldInfo[] var54 = this.beanInfo.fields;

                     for (int var4 = var54.length; var3 < var4; var3++) {
                        FieldInfo var44 = var54[var3];
                        if (var44.fieldClass == String.class) {
                           try {
                              var44.set(var48, "");
                           } catch (Exception var12) {
                              StringBuilder var50 = new StringBuilder();
                              var50.append("create instance error, class ");
                              var50.append(this.clazz.getName());
                              throw new JSONException(var50.toString(), var12);
                           }
                        }
                     }
                  }

                  return var48;
               }

               Exception var49 = var56;
               StringBuilder var42 = new StringBuilder();
               var42.append("create instance error, class ");
               var42.append(this.clazz.getName());
               throw new JSONException(var42.toString(), var49);
            }

            JSONException var43 = var56;
            throw var43;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public Object createInstance(Map<String, Object> var1, ParserConfig var2) throws IllegalArgumentException, IllegalAccessException, InvocationTargetException {
      Constructor var11 = this.beanInfo.creatorConstructor;
      Object var15 = null;
      byte var9 = 0;
      if (var11 == null && this.beanInfo.factoryMethod == null) {
         var11 = (Constructor)this.createInstance(null, this.clazz);

         for (Entry var49 : var1.entrySet()) {
            String var29 = (String)var49.getKey();
            var15 = var49.getValue();
            FieldDeserializer var50 = this.smartMatch(var29);
            if (var50 != null) {
               FieldInfo var55 = var50.fieldInfo;
               Field var30 = var50.fieldInfo.field;
               Type var53 = var55.fieldType;
               Class var58 = var55.fieldClass;
               JSONField var56 = var55.getAnnotation();
               if (var55.declaringClass == null || var58.isInstance(var15) && (var56 == null || var56.deserializeUsing() == Void.class)) {
                  if (var30 != null && var55.method == null) {
                     Class var57 = var30.getType();
                     if (var57 == boolean.class) {
                        if (var15 == Boolean.FALSE) {
                           var30.setBoolean(var11, false);
                           continue;
                        }

                        if (var15 == Boolean.TRUE) {
                           var30.setBoolean(var11, true);
                           continue;
                        }
                     } else if (var57 == int.class) {
                        if (var15 instanceof Number) {
                           var30.setInt(var11, ((Number)var15).intValue());
                           continue;
                        }
                     } else if (var57 == long.class) {
                        if (var15 instanceof Number) {
                           var30.setLong(var11, ((Number)var15).longValue());
                           continue;
                        }
                     } else if (var57 == float.class) {
                        if (var15 instanceof Number) {
                           var30.setFloat(var11, ((Number)var15).floatValue());
                           continue;
                        }

                        if (var15 instanceof String) {
                           String var51 = (String)var15;
                           float var5;
                           if (var51.length() <= 10) {
                              var5 = TypeUtils.parseFloat(var51);
                           } else {
                              var5 = Float.parseFloat(var51);
                           }

                           var30.setFloat(var11, var5);
                           continue;
                        }
                     } else if (var57 == double.class) {
                        if (var15 instanceof Number) {
                           var30.setDouble(var11, ((Number)var15).doubleValue());
                           continue;
                        }

                        if (var15 instanceof String) {
                           String var52 = (String)var15;
                           double var3;
                           if (var52.length() <= 10) {
                              var3 = TypeUtils.parseDouble(var52);
                           } else {
                              var3 = Double.parseDouble(var52);
                           }

                           var30.setDouble(var11, var3);
                           continue;
                        }
                     } else if (var15 != null && var53 == var15.getClass()) {
                        var30.set(var11, var15);
                        continue;
                     }
                  }

                  String var32 = var55.format;
                  Object var33;
                  if (var32 != null && var53 == Date.class) {
                     var33 = TypeUtils.castToDate(var15, var32);
                  } else if (var32 != null && var53 instanceof Class && ((Class)var53).getName().equals("java.time.LocalDateTime")) {
                     var33 = Jdk8DateCodec.castToLocalDateTime(var15, var32);
                  } else if (var53 instanceof ParameterizedType) {
                     var33 = TypeUtils.cast(var15, (ParameterizedType)var53, var2);
                  } else {
                     var33 = TypeUtils.cast(var15, var53, var2);
                  }

                  var50.setValue(var11, var33);
               } else {
                  label196: {
                     if (var15 instanceof String) {
                        var31 = (String)var15;
                        if (JSONValidator.from(var31).validate()) {
                           break label196;
                        }
                     }

                     var31 = JSON.toJSONString(var15);
                  }

                  var50.parseField(new DefaultJSONParser(var31), var11, var53, null);
               }
            }
         }

         if (this.beanInfo.buildMethod != null) {
            try {
               return this.beanInfo.buildMethod.invoke(var11);
            } catch (Exception var19) {
               throw new JSONException("build object error", var19);
            }
         } else {
            return var11;
         }
      } else {
         FieldInfo[] var17 = this.beanInfo.fields;
         int var10 = var17.length;
         Object[] var16 = new Object[var10];
         HashMap var12 = null;
         int var6 = 0;

         while (var6 < var10) {
            FieldInfo var18 = var17[var6];
            var11 = (Constructor)var1.get(var18.name);
            HashMap var13 = var12;
            Object var14 = var11;
            if (var11 == null) {
               Class var45 = var18.fieldClass;
               if (var45 == int.class) {
                  var11 = 0;
               } else if (var45 == long.class) {
                  var11 = 0L;
               } else if (var45 == short.class) {
                  var11 = (short)0;
               } else if (var45 == byte.class) {
                  var11 = (byte)0;
               } else if (var45 == float.class) {
                  var11 = 0.0F;
               } else if (var45 == double.class) {
                  var11 = 0.0;
               } else if (var45 == char.class) {
                  var11 = '0';
               } else if (var45 == boolean.class) {
                  var11 = false;
               }

               var13 = var12;
               if (var12 == null) {
                  var13 = new HashMap();
               }

               var13.put(var18.name, var6);
               var14 = var11;
            }

            var16[var6] = var14;
            var6++;
            var12 = var13;
         }

         if (var12 != null) {
            for (Entry var41 : var1.entrySet()) {
               String var46 = (String)var41.getKey();
               var11 = (Constructor)var41.getValue();
               FieldDeserializer var47 = this.smartMatch(var46);
               if (var47 != null) {
                  Integer var48 = (Integer)var12.get(var47.fieldInfo.name);
                  if (var48 != null) {
                     var16[var48] = var11;
                  }
               }
            }
         }

         Object var27;
         if (this.beanInfo.creatorConstructor == null) {
            var27 = (StringBuilder)var15;
            if (this.beanInfo.factoryMethod != null) {
               try {
                  var27 = (StringBuilder)this.beanInfo.factoryMethod.invoke(null, var16);
               } catch (Exception var20) {
                  StringBuilder var36 = new StringBuilder();
                  var36.append("create factory method error, ");
                  var36.append(this.beanInfo.factoryMethod.toString());
                  throw new JSONException(var36.toString(), var20);
               }
            }
         } else {
            boolean var8;
            if (this.beanInfo.kotlin) {
               int var7 = 0;
               boolean var37 = false;

               while (true) {
                  var8 = var37;
                  if (var7 >= var10) {
                     break;
                  }

                  var27 = var16[var7];
                  if (var27 == null) {
                     var8 = var37;
                     if (this.beanInfo.fields != null) {
                        var8 = var37;
                        if (var7 < this.beanInfo.fields.length) {
                           var8 = var37;
                           if (this.beanInfo.fields[var7].fieldClass == String.class) {
                              var8 = true;
                           }
                        }
                     }
                  } else {
                     var8 = var37;
                     if (var27.getClass() != this.beanInfo.fields[var7].fieldClass) {
                        var16[var7] = TypeUtils.cast(var27, this.beanInfo.fields[var7].fieldClass, var2);
                        var8 = var37;
                     }
                  }

                  var7++;
                  var37 = var8;
               }
            } else {
               var8 = false;
            }

            if (var8 && this.beanInfo.kotlinDefaultConstructor != null) {
               Exception var10000;
               label272: {
                  try {
                     var27 = this.beanInfo.kotlinDefaultConstructor.newInstance();
                  } catch (Exception var23) {
                     var10000 = var23;
                     boolean var10001 = false;
                     break label272;
                  }

                  var6 = var9;

                  while (true) {
                     if (var6 >= var10) {
                        return var27;
                     }

                     Object var34 = var16[var6];
                     if (var34 != null) {
                        try {
                           if (this.beanInfo.fields != null && var6 < this.beanInfo.fields.length) {
                              this.beanInfo.fields[var6].set(var27, var34);
                           }
                        } catch (Exception var22) {
                           var10000 = var22;
                           boolean var59 = false;
                           break;
                        }
                     }

                     var6++;
                  }
               }

               var27 = var10000;
               StringBuilder var35 = new StringBuilder();
               var35.append("create instance error, ");
               var35.append(this.beanInfo.creatorConstructor.toGenericString());
               throw new JSONException(var35.toString(), (Throwable)var27);
            } else {
               try {
                  var27 = (StringBuilder)this.beanInfo.creatorConstructor.newInstance(var16);
               } catch (Exception var21) {
                  var27 = new StringBuilder();
                  var27.append("create instance error, ");
                  var27.append(this.beanInfo.creatorConstructor.toGenericString());
                  throw new JSONException(var27.toString(), var21);
               }
            }
         }

         return var27;
      }
   }

   @Override
   public <T> T deserialze(DefaultJSONParser var1, Type var2, Object var3) {
      return this.deserialze(var1, var2, var3, 0);
   }

   public <T> T deserialze(DefaultJSONParser var1, Type var2, Object var3, int var4) {
      return this.deserialze(var1, var2, var3, null, var4, null);
   }

   protected <T> T deserialze(DefaultJSONParser param1, Type param2, Object param3, Object param4, int param5, int[] param6) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 0000: aload 2
      // 0001: ldc_w com/alibaba/fastjson/JSON
      // 0004: if_acmpeq 140a
      // 0007: aload 2
      // 0008: ldc_w com/alibaba/fastjson/JSONObject
      // 000b: if_acmpne 0011
      // 000e: goto 140a
      // 0011: aload 1
      // 0012: getfield com/alibaba/fastjson/parser/DefaultJSONParser.lexer Lcom/alibaba/fastjson/parser/JSONLexer;
      // 0015: checkcast com/alibaba/fastjson/parser/JSONLexerBase
      // 0018: astore 33
      // 001a: aload 1
      // 001b: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.getConfig ()Lcom/alibaba/fastjson/parser/ParserConfig;
      // 001e: astore 34
      // 0020: aload 33
      // 0022: invokevirtual com/alibaba/fastjson/parser/JSONLexerBase.token ()I
      // 0025: istore 13
      // 0027: aconst_null
      // 0028: astore 22
      // 002a: aconst_null
      // 002b: astore 21
      // 002d: iload 13
      // 002f: bipush 8
      // 0031: if_icmpne 003d
      // 0034: aload 33
      // 0036: bipush 16
      // 0038: invokevirtual com/alibaba/fastjson/parser/JSONLexerBase.nextToken (I)V
      // 003b: aconst_null
      // 003c: areturn
      // 003d: aload 1
      // 003e: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.getContext ()Lcom/alibaba/fastjson/parser/ParseContext;
      // 0041: astore 23
      // 0043: aload 23
      // 0045: astore 20
      // 0047: aload 4
      // 0049: ifnull 005c
      // 004c: aload 23
      // 004e: astore 20
      // 0050: aload 23
      // 0052: ifnull 005c
      // 0055: aload 23
      // 0057: getfield com/alibaba/fastjson/parser/ParseContext.parent Lcom/alibaba/fastjson/parser/ParseContext;
      // 005a: astore 20
      // 005c: iload 13
      // 005e: bipush 13
      // 0060: if_icmpne 0093
      // 0063: aload 33
      // 0065: bipush 16
      // 0067: invokevirtual com/alibaba/fastjson/parser/JSONLexerBase.nextToken (I)V
      // 006a: aload 4
      // 006c: ifnonnull 0079
      // 006f: aload 0
      // 0070: aload 1
      // 0071: aload 2
      // 0072: invokevirtual com/alibaba/fastjson/parser/deserializer/JavaBeanDeserializer.createInstance (Lcom/alibaba/fastjson/parser/DefaultJSONParser;Ljava/lang/reflect/Type;)Ljava/lang/Object;
      // 0075: astore 2
      // 0076: goto 007c
      // 0079: aload 4
      // 007b: astore 2
      // 007c: aload 1
      // 007d: aload 20
      // 007f: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.setContext (Lcom/alibaba/fastjson/parser/ParseContext;)V
      // 0082: aload 2
      // 0083: areturn
      // 0084: astore 2
      // 0085: aload 4
      // 0087: astore 6
      // 0089: aload 21
      // 008b: astore 4
      // 008d: aload 20
      // 008f: astore 3
      // 0090: goto 13f7
      // 0093: iload 13
      // 0095: bipush 14
      // 0097: if_icmpne 00e5
      // 009a: getstatic com/alibaba/fastjson/parser/Feature.SupportArrayToBean Lcom/alibaba/fastjson/parser/Feature;
      // 009d: getfield com/alibaba/fastjson/parser/Feature.mask I
      // 00a0: istore 12
      // 00a2: aload 0
      // 00a3: getfield com/alibaba/fastjson/parser/deserializer/JavaBeanDeserializer.beanInfo Lcom/alibaba/fastjson/util/JavaBeanInfo;
      // 00a6: getfield com/alibaba/fastjson/util/JavaBeanInfo.parserFeatures I
      // 00a9: iload 12
      // 00ab: iand
      // 00ac: ifne 00cb
      // 00af: aload 33
      // 00b1: getstatic com/alibaba/fastjson/parser/Feature.SupportArrayToBean Lcom/alibaba/fastjson/parser/Feature;
      // 00b4: invokevirtual com/alibaba/fastjson/parser/JSONLexerBase.isEnabled (Lcom/alibaba/fastjson/parser/Feature;)Z
      // 00b7: ifne 00cb
      // 00ba: iload 5
      // 00bc: iload 12
      // 00be: iand
      // 00bf: ifeq 00c5
      // 00c2: goto 00cb
      // 00c5: bipush 0
      // 00c6: istore 12
      // 00c8: goto 00ce
      // 00cb: bipush 1
      // 00cc: istore 12
      // 00ce: iload 12
      // 00d0: ifeq 00e5
      // 00d3: aload 0
      // 00d4: aload 1
      // 00d5: aload 2
      // 00d6: aload 3
      // 00d7: aload 4
      // 00d9: invokevirtual com/alibaba/fastjson/parser/deserializer/JavaBeanDeserializer.deserialzeArrayMapping (Lcom/alibaba/fastjson/parser/DefaultJSONParser;Ljava/lang/reflect/Type;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 00dc: astore 2
      // 00dd: aload 1
      // 00de: aload 20
      // 00e0: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.setContext (Lcom/alibaba/fastjson/parser/ParseContext;)V
      // 00e3: aload 2
      // 00e4: areturn
      // 00e5: iload 13
      // 00e7: bipush 12
      // 00e9: if_icmpeq 028b
      // 00ec: iload 13
      // 00ee: bipush 16
      // 00f0: if_icmpeq 028b
      // 00f3: aload 33
      // 00f5: invokevirtual com/alibaba/fastjson/parser/JSONLexerBase.isBlankInput ()Z
      // 00f8: istore 17
      // 00fa: iload 17
      // 00fc: ifeq 0107
      // 00ff: aload 1
      // 0100: aload 20
      // 0102: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.setContext (Lcom/alibaba/fastjson/parser/ParseContext;)V
      // 0105: aconst_null
      // 0106: areturn
      // 0107: iload 13
      // 0109: bipush 4
      // 010a: if_icmpne 017b
      // 010d: aload 33
      // 010f: invokevirtual com/alibaba/fastjson/parser/JSONLexerBase.stringVal ()Ljava/lang/String;
      // 0112: astore 6
      // 0114: aload 6
      // 0116: invokevirtual java/lang/String.length ()I
      // 0119: ifne 0129
      // 011c: aload 33
      // 011e: invokevirtual com/alibaba/fastjson/parser/JSONLexerBase.nextToken ()V
      // 0121: aload 1
      // 0122: aload 20
      // 0124: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.setContext (Lcom/alibaba/fastjson/parser/ParseContext;)V
      // 0127: aconst_null
      // 0128: areturn
      // 0129: aload 0
      // 012a: getfield com/alibaba/fastjson/parser/deserializer/JavaBeanDeserializer.beanInfo Lcom/alibaba/fastjson/util/JavaBeanInfo;
      // 012d: getfield com/alibaba/fastjson/util/JavaBeanInfo.jsonType Lcom/alibaba/fastjson/annotation/JSONType;
      // 0130: ifnull 017b
      // 0133: aload 0
      // 0134: getfield com/alibaba/fastjson/parser/deserializer/JavaBeanDeserializer.beanInfo Lcom/alibaba/fastjson/util/JavaBeanInfo;
      // 0137: getfield com/alibaba/fastjson/util/JavaBeanInfo.jsonType Lcom/alibaba/fastjson/annotation/JSONType;
      // 013a: invokeinterface com/alibaba/fastjson/annotation/JSONType.seeAlso ()[Ljava/lang/Class; 1
      // 013f: astore 2
      // 0140: aload 2
      // 0141: arraylength
      // 0142: istore 12
      // 0144: bipush 0
      // 0145: istore 5
      // 0147: iload 5
      // 0149: iload 12
      // 014b: if_icmpge 017b
      // 014e: aload 2
      // 014f: iload 5
      // 0151: aaload
      // 0152: astore 22
      // 0154: ldc_w java/lang/Enum
      // 0157: aload 22
      // 0159: invokevirtual java/lang/Class.isAssignableFrom (Ljava/lang/Class;)Z
      // 015c: istore 17
      // 015e: iload 17
      // 0160: ifeq 0175
      // 0163: aload 22
      // 0165: aload 6
      // 0167: invokestatic java/lang/Enum.valueOf (Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;
      // 016a: astore 22
      // 016c: aload 1
      // 016d: aload 20
      // 016f: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.setContext (Lcom/alibaba/fastjson/parser/ParseContext;)V
      // 0172: aload 22
      // 0174: areturn
      // 0175: iinc 5 1
      // 0178: goto 0147
      // 017b: iload 13
      // 017d: bipush 14
      // 017f: if_icmpne 019f
      // 0182: aload 33
      // 0184: invokevirtual com/alibaba/fastjson/parser/JSONLexerBase.getCurrent ()C
      // 0187: bipush 93
      // 0189: if_icmpne 019f
      // 018c: aload 33
      // 018e: invokevirtual com/alibaba/fastjson/parser/JSONLexerBase.next ()C
      // 0191: pop
      // 0192: aload 33
      // 0194: invokevirtual com/alibaba/fastjson/parser/JSONLexerBase.nextToken ()V
      // 0197: aload 1
      // 0198: aload 20
      // 019a: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.setContext (Lcom/alibaba/fastjson/parser/ParseContext;)V
      // 019d: aconst_null
      // 019e: areturn
      // 019f: aload 0
      // 01a0: getfield com/alibaba/fastjson/parser/deserializer/JavaBeanDeserializer.beanInfo Lcom/alibaba/fastjson/util/JavaBeanInfo;
      // 01a3: getfield com/alibaba/fastjson/util/JavaBeanInfo.factoryMethod Ljava/lang/reflect/Method;
      // 01a6: ifnull 022c
      // 01a9: aload 0
      // 01aa: getfield com/alibaba/fastjson/parser/deserializer/JavaBeanDeserializer.beanInfo Lcom/alibaba/fastjson/util/JavaBeanInfo;
      // 01ad: getfield com/alibaba/fastjson/util/JavaBeanInfo.fields [Lcom/alibaba/fastjson/util/FieldInfo;
      // 01b0: arraylength
      // 01b1: istore 5
      // 01b3: iload 5
      // 01b5: bipush 1
      // 01b6: if_icmpne 022c
      // 01b9: aload 0
      // 01ba: getfield com/alibaba/fastjson/parser/deserializer/JavaBeanDeserializer.beanInfo Lcom/alibaba/fastjson/util/JavaBeanInfo;
      // 01bd: getfield com/alibaba/fastjson/util/JavaBeanInfo.fields [Lcom/alibaba/fastjson/util/FieldInfo;
      // 01c0: bipush 0
      // 01c1: aaload
      // 01c2: astore 2
      // 01c3: aload 2
      // 01c4: getfield com/alibaba/fastjson/util/FieldInfo.fieldClass Ljava/lang/Class;
      // 01c7: ldc java/lang/Integer
      // 01c9: if_acmpne 01f2
      // 01cc: iload 13
      // 01ce: bipush 2
      // 01cf: if_icmpne 022c
      // 01d2: aload 33
      // 01d4: invokevirtual com/alibaba/fastjson/parser/JSONLexerBase.intValue ()I
      // 01d7: istore 5
      // 01d9: aload 33
      // 01db: invokevirtual com/alibaba/fastjson/parser/JSONLexerBase.nextToken ()V
      // 01de: aload 0
      // 01df: aload 34
      // 01e1: iload 5
      // 01e3: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 01e6: invokespecial com/alibaba/fastjson/parser/deserializer/JavaBeanDeserializer.createFactoryInstance (Lcom/alibaba/fastjson/parser/ParserConfig;Ljava/lang/Object;)Ljava/lang/Object;
      // 01e9: astore 2
      // 01ea: aload 1
      // 01eb: aload 20
      // 01ed: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.setContext (Lcom/alibaba/fastjson/parser/ParseContext;)V
      // 01f0: aload 2
      // 01f1: areturn
      // 01f2: aload 2
      // 01f3: getfield com/alibaba/fastjson/util/FieldInfo.fieldClass Ljava/lang/Class;
      // 01f6: ldc java/lang/String
      // 01f8: if_acmpne 022c
      // 01fb: iload 13
      // 01fd: bipush 4
      // 01fe: if_icmpne 022c
      // 0201: aload 33
      // 0203: invokevirtual com/alibaba/fastjson/parser/JSONLexerBase.stringVal ()Ljava/lang/String;
      // 0206: astore 2
      // 0207: aload 33
      // 0209: invokevirtual com/alibaba/fastjson/parser/JSONLexerBase.nextToken ()V
      // 020c: aload 0
      // 020d: aload 34
      // 020f: aload 2
      // 0210: invokespecial com/alibaba/fastjson/parser/deserializer/JavaBeanDeserializer.createFactoryInstance (Lcom/alibaba/fastjson/parser/ParserConfig;Ljava/lang/Object;)Ljava/lang/Object;
      // 0213: astore 2
      // 0214: aload 1
      // 0215: aload 20
      // 0217: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.setContext (Lcom/alibaba/fastjson/parser/ParseContext;)V
      // 021a: aload 2
      // 021b: areturn
      // 021c: astore 3
      // 021d: new com/alibaba/fastjson/JSONException
      // 0220: astore 2
      // 0221: aload 2
      // 0222: aload 3
      // 0223: invokevirtual java/lang/Exception.getMessage ()Ljava/lang/String;
      // 0226: aload 3
      // 0227: invokespecial com/alibaba/fastjson/JSONException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 022a: aload 2
      // 022b: athrow
      // 022c: new java/lang/StringBuilder
      // 022f: astore 2
      // 0230: aload 2
      // 0231: invokespecial java/lang/StringBuilder.<init> ()V
      // 0234: aload 2
      // 0235: ldc_w "syntax error, expect {, actual "
      // 0238: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 023b: pop
      // 023c: aload 2
      // 023d: aload 33
      // 023f: invokevirtual com/alibaba/fastjson/parser/JSONLexerBase.tokenName ()Ljava/lang/String;
      // 0242: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0245: pop
      // 0246: aload 2
      // 0247: ldc_w ", pos "
      // 024a: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 024d: pop
      // 024e: aload 2
      // 024f: aload 33
      // 0251: invokevirtual com/alibaba/fastjson/parser/JSONLexerBase.pos ()I
      // 0254: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 0257: pop
      // 0258: aload 3
      // 0259: instanceof java/lang/String
      // 025c: ifeq 026d
      // 025f: aload 2
      // 0260: ldc_w ", fieldName "
      // 0263: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0266: pop
      // 0267: aload 2
      // 0268: aload 3
      // 0269: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 026c: pop
      // 026d: aload 2
      // 026e: ldc_w ", fastjson-version "
      // 0271: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0274: pop
      // 0275: aload 2
      // 0276: ldc_w "1.2.76"
      // 0279: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 027c: pop
      // 027d: new com/alibaba/fastjson/JSONException
      // 0280: astore 3
      // 0281: aload 3
      // 0282: aload 2
      // 0283: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 0286: invokespecial com/alibaba/fastjson/JSONException.<init> (Ljava/lang/String;)V
      // 0289: aload 3
      // 028a: athrow
      // 028b: aload 1
      // 028c: getfield com/alibaba/fastjson/parser/DefaultJSONParser.resolveStatus I
      // 028f: istore 12
      // 0291: iload 12
      // 0293: bipush 2
      // 0294: if_icmpne 029f
      // 0297: aload 1
      // 0298: bipush 0
      // 0299: putfield com/alibaba/fastjson/parser/DefaultJSONParser.resolveStatus I
      // 029c: goto 029f
      // 029f: aload 0
      // 02a0: getfield com/alibaba/fastjson/parser/deserializer/JavaBeanDeserializer.beanInfo Lcom/alibaba/fastjson/util/JavaBeanInfo;
      // 02a3: getfield com/alibaba/fastjson/util/JavaBeanInfo.typeKey Ljava/lang/String;
      // 02a6: astore 28
      // 02a8: aload 4
      // 02aa: astore 21
      // 02ac: aconst_null
      // 02ad: astore 23
      // 02af: aconst_null
      // 02b0: astore 22
      // 02b2: bipush 0
      // 02b3: istore 12
      // 02b5: bipush 0
      // 02b6: istore 15
      // 02b8: aload 20
      // 02ba: astore 4
      // 02bc: aload 23
      // 02be: astore 20
      // 02c0: aload 6
      // 02c2: astore 23
      // 02c4: aload 21
      // 02c6: astore 6
      // 02c8: aload 0
      // 02c9: getfield com/alibaba/fastjson/parser/deserializer/JavaBeanDeserializer.sortedFieldDeserializers [Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;
      // 02cc: astore 21
      // 02ce: aload 21
      // 02d0: arraylength
      // 02d1: istore 13
      // 02d3: iload 15
      // 02d5: iload 13
      // 02d7: if_icmpge 0340
      // 02da: iload 12
      // 02dc: bipush 16
      // 02de: if_icmpge 0340
      // 02e1: aload 21
      // 02e3: iload 15
      // 02e5: aaload
      // 02e6: astore 29
      // 02e8: aload 6
      // 02ea: astore 21
      // 02ec: aload 29
      // 02ee: getfield com/alibaba/fastjson/parser/deserializer/FieldDeserializer.fieldInfo Lcom/alibaba/fastjson/util/FieldInfo;
      // 02f1: astore 31
      // 02f3: aload 6
      // 02f5: astore 21
      // 02f7: aload 31
      // 02f9: getfield com/alibaba/fastjson/util/FieldInfo.fieldClass Ljava/lang/Class;
      // 02fc: astore 30
      // 02fe: aload 6
      // 0300: astore 21
      // 0302: aload 31
      // 0304: invokevirtual com/alibaba/fastjson/util/FieldInfo.getAnnotation ()Lcom/alibaba/fastjson/annotation/JSONField;
      // 0307: astore 25
      // 0309: aload 25
      // 030b: ifnull 032b
      // 030e: aload 6
      // 0310: astore 21
      // 0312: aload 29
      // 0314: instanceof com/alibaba/fastjson/parser/deserializer/DefaultFieldDeserializer
      // 0317: ifeq 032b
      // 031a: aload 6
      // 031c: astore 21
      // 031e: aload 29
      // 0320: checkcast com/alibaba/fastjson/parser/deserializer/DefaultFieldDeserializer
      // 0323: getfield com/alibaba/fastjson/parser/deserializer/DefaultFieldDeserializer.customDeserilizer Z
      // 0326: istore 17
      // 0328: goto 032e
      // 032b: bipush 0
      // 032c: istore 17
      // 032e: goto 034f
      // 0331: astore 2
      // 0332: aload 21
      // 0334: astore 6
      // 0336: aload 4
      // 0338: astore 3
      // 0339: aload 20
      // 033b: astore 4
      // 033d: goto 13f7
      // 0340: bipush 0
      // 0341: istore 17
      // 0343: aconst_null
      // 0344: astore 31
      // 0346: aconst_null
      // 0347: astore 30
      // 0349: aconst_null
      // 034a: astore 29
      // 034c: aconst_null
      // 034d: astore 25
      // 034f: aload 29
      // 0351: ifnull 06d5
      // 0354: aload 31
      // 0356: getfield com/alibaba/fastjson/util/FieldInfo.name_chars [C
      // 0359: astore 26
      // 035b: iload 17
      // 035d: ifeq 0378
      // 0360: aload 6
      // 0362: astore 21
      // 0364: aload 33
      // 0366: aload 26
      // 0368: invokevirtual com/alibaba/fastjson/parser/JSONLexerBase.matchField ([C)Z
      // 036b: istore 17
      // 036d: iload 17
      // 036f: ifeq 0378
      // 0372: bipush 1
      // 0373: istore 13
      // 0375: goto 06d8
      // 0378: getstatic java/lang/Integer.TYPE Ljava/lang/Class;
      // 037b: astore 21
      // 037d: aload 6
      // 037f: astore 24
      // 0381: aload 30
      // 0383: aload 21
      // 0385: if_acmpeq 0683
      // 0388: aload 30
      // 038a: ldc java/lang/Integer
      // 038c: if_acmpne 0392
      // 038f: goto 0683
      // 0392: aload 30
      // 0394: getstatic java/lang/Long.TYPE Ljava/lang/Class;
      // 0397: if_acmpeq 0645
      // 039a: aload 30
      // 039c: ldc_w java/lang/Long
      // 039f: if_acmpne 03a5
      // 03a2: goto 0645
      // 03a5: aload 30
      // 03a7: ldc java/lang/String
      // 03a9: if_acmpne 03dd
      // 03ac: aload 33
      // 03ae: aload 26
      // 03b0: invokevirtual com/alibaba/fastjson/parser/JSONLexerBase.scanFieldString ([C)Ljava/lang/String;
      // 03b3: astore 21
      // 03b5: aload 33
      // 03b7: getfield com/alibaba/fastjson/parser/JSONLexerBase.matchStat I
      // 03ba: ifle 03ca
      // 03bd: bipush 1
      // 03be: istore 13
      // 03c0: bipush 1
      // 03c1: istore 14
      // 03c3: aload 21
      // 03c5: astore 24
      // 03c7: goto 06e2
      // 03ca: aload 33
      // 03cc: getfield com/alibaba/fastjson/parser/JSONLexerBase.matchStat I
      // 03cf: bipush -2
      // 03d1: if_icmpne 03d7
      // 03d4: goto 06c0
      // 03d7: bipush 0
      // 03d8: istore 13
      // 03da: goto 06db
      // 03dd: aload 30
      // 03df: ldc_w java/util/Date
      // 03e2: if_acmpne 040e
      // 03e5: aload 31
      // 03e7: getfield com/alibaba/fastjson/util/FieldInfo.format Ljava/lang/String;
      // 03ea: ifnonnull 040e
      // 03ed: aload 33
      // 03ef: aload 26
      // 03f1: invokevirtual com/alibaba/fastjson/parser/JSONLexerBase.scanFieldDate ([C)Ljava/util/Date;
      // 03f4: astore 21
      // 03f6: aload 33
      // 03f8: getfield com/alibaba/fastjson/parser/JSONLexerBase.matchStat I
      // 03fb: ifle 0401
      // 03fe: goto 03bd
      // 0401: aload 33
      // 0403: getfield com/alibaba/fastjson/parser/JSONLexerBase.matchStat I
      // 0406: bipush -2
      // 0408: if_icmpne 03d7
      // 040b: goto 06c0
      // 040e: aload 30
      // 0410: ldc_w java/math/BigDecimal
      // 0413: if_acmpne 0437
      // 0416: aload 33
      // 0418: aload 26
      // 041a: invokevirtual com/alibaba/fastjson/parser/JSONLexerBase.scanFieldDecimal ([C)Ljava/math/BigDecimal;
      // 041d: astore 21
      // 041f: aload 33
      // 0421: getfield com/alibaba/fastjson/parser/JSONLexerBase.matchStat I
      // 0424: ifle 042a
      // 0427: goto 03bd
      // 042a: aload 33
      // 042c: getfield com/alibaba/fastjson/parser/JSONLexerBase.matchStat I
      // 042f: bipush -2
      // 0431: if_icmpne 03d7
      // 0434: goto 06c0
      // 0437: aload 30
      // 0439: ldc_w java/math/BigInteger
      // 043c: if_acmpne 0460
      // 043f: aload 33
      // 0441: aload 26
      // 0443: invokevirtual com/alibaba/fastjson/parser/JSONLexerBase.scanFieldBigInteger ([C)Ljava/math/BigInteger;
      // 0446: astore 21
      // 0448: aload 33
      // 044a: getfield com/alibaba/fastjson/parser/JSONLexerBase.matchStat I
      // 044d: ifle 0453
      // 0450: goto 03bd
      // 0453: aload 33
      // 0455: getfield com/alibaba/fastjson/parser/JSONLexerBase.matchStat I
      // 0458: bipush -2
      // 045a: if_icmpne 03d7
      // 045d: goto 06c0
      // 0460: aload 30
      // 0462: getstatic java/lang/Boolean.TYPE Ljava/lang/Class;
      // 0465: if_acmpeq 060e
      // 0468: aload 30
      // 046a: ldc_w java/lang/Boolean
      // 046d: if_acmpne 0473
      // 0470: goto 060e
      // 0473: aload 30
      // 0475: getstatic java/lang/Float.TYPE Ljava/lang/Class;
      // 0478: if_acmpeq 05d0
      // 047b: aload 30
      // 047d: ldc_w java/lang/Float
      // 0480: if_acmpne 0486
      // 0483: goto 05d0
      // 0486: aload 30
      // 0488: getstatic java/lang/Double.TYPE Ljava/lang/Class;
      // 048b: if_acmpeq 0592
      // 048e: aload 30
      // 0490: ldc_w java/lang/Double
      // 0493: if_acmpne 0499
      // 0496: goto 0592
      // 0499: aload 30
      // 049b: invokevirtual java/lang/Class.isEnum ()Z
      // 049e: ifeq 0507
      // 04a1: aload 1
      // 04a2: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.getConfig ()Lcom/alibaba/fastjson/parser/ParserConfig;
      // 04a5: aload 30
      // 04a7: invokevirtual com/alibaba/fastjson/parser/ParserConfig.getDeserializer (Ljava/lang/reflect/Type;)Lcom/alibaba/fastjson/parser/deserializer/ObjectDeserializer;
      // 04aa: instanceof com/alibaba/fastjson/parser/deserializer/EnumDeserializer
      // 04ad: ifeq 0507
      // 04b0: aload 25
      // 04b2: ifnull 04c2
      // 04b5: aload 25
      // 04b7: invokeinterface com/alibaba/fastjson/annotation/JSONField.deserializeUsing ()Ljava/lang/Class; 1
      // 04bc: ldc_w java/lang/Void
      // 04bf: if_acmpne 0507
      // 04c2: aload 29
      // 04c4: instanceof com/alibaba/fastjson/parser/deserializer/DefaultFieldDeserializer
      // 04c7: ifeq 06d5
      // 04ca: aload 0
      // 04cb: aload 33
      // 04cd: aload 26
      // 04cf: aload 29
      // 04d1: checkcast com/alibaba/fastjson/parser/deserializer/DefaultFieldDeserializer
      // 04d4: getfield com/alibaba/fastjson/parser/deserializer/DefaultFieldDeserializer.fieldValueDeserilizer Lcom/alibaba/fastjson/parser/deserializer/ObjectDeserializer;
      // 04d7: invokevirtual com/alibaba/fastjson/parser/deserializer/JavaBeanDeserializer.scanEnum (Lcom/alibaba/fastjson/parser/JSONLexerBase;[CLcom/alibaba/fastjson/parser/deserializer/ObjectDeserializer;)Ljava/lang/Enum;
      // 04da: astore 21
      // 04dc: aload 33
      // 04de: getfield com/alibaba/fastjson/parser/JSONLexerBase.matchStat I
      // 04e1: ifle 04ed
      // 04e4: bipush 1
      // 04e5: istore 13
      // 04e7: bipush 1
      // 04e8: istore 14
      // 04ea: goto 0500
      // 04ed: aload 33
      // 04ef: getfield com/alibaba/fastjson/parser/JSONLexerBase.matchStat I
      // 04f2: bipush -2
      // 04f4: if_icmpne 04fa
      // 04f7: goto 06c0
      // 04fa: bipush 0
      // 04fb: istore 13
      // 04fd: bipush 0
      // 04fe: istore 14
      // 0500: aload 21
      // 0502: astore 24
      // 0504: goto 06e2
      // 0507: aload 30
      // 0509: ldc_w [I
      // 050c: if_acmpne 0530
      // 050f: aload 33
      // 0511: aload 26
      // 0513: invokevirtual com/alibaba/fastjson/parser/JSONLexerBase.scanFieldIntArray ([C)[I
      // 0516: astore 21
      // 0518: aload 33
      // 051a: getfield com/alibaba/fastjson/parser/JSONLexerBase.matchStat I
      // 051d: ifle 0523
      // 0520: goto 03bd
      // 0523: aload 33
      // 0525: getfield com/alibaba/fastjson/parser/JSONLexerBase.matchStat I
      // 0528: bipush -2
      // 052a: if_icmpne 03d7
      // 052d: goto 06c0
      // 0530: aload 30
      // 0532: ldc_w [F
      // 0535: if_acmpne 0559
      // 0538: aload 33
      // 053a: aload 26
      // 053c: invokevirtual com/alibaba/fastjson/parser/JSONLexerBase.scanFieldFloatArray ([C)[F
      // 053f: astore 21
      // 0541: aload 33
      // 0543: getfield com/alibaba/fastjson/parser/JSONLexerBase.matchStat I
      // 0546: ifle 054c
      // 0549: goto 03bd
      // 054c: aload 33
      // 054e: getfield com/alibaba/fastjson/parser/JSONLexerBase.matchStat I
      // 0551: bipush -2
      // 0553: if_icmpne 03d7
      // 0556: goto 06c0
      // 0559: aload 30
      // 055b: ldc_w [[F
      // 055e: if_acmpne 0582
      // 0561: aload 33
      // 0563: aload 26
      // 0565: invokevirtual com/alibaba/fastjson/parser/JSONLexerBase.scanFieldFloatArray2 ([C)[[F
      // 0568: astore 21
      // 056a: aload 33
      // 056c: getfield com/alibaba/fastjson/parser/JSONLexerBase.matchStat I
      // 056f: ifle 0575
      // 0572: goto 03bd
      // 0575: aload 33
      // 0577: getfield com/alibaba/fastjson/parser/JSONLexerBase.matchStat I
      // 057a: bipush -2
      // 057c: if_icmpne 03d7
      // 057f: goto 06c0
      // 0582: aload 33
      // 0584: aload 26
      // 0586: invokevirtual com/alibaba/fastjson/parser/JSONLexerBase.matchField ([C)Z
      // 0589: ifeq 058f
      // 058c: goto 0372
      // 058f: goto 0725
      // 0592: aload 33
      // 0594: aload 26
      // 0596: invokevirtual com/alibaba/fastjson/parser/JSONLexerBase.scanFieldDouble ([C)D
      // 0599: dstore 9
      // 059b: dload 9
      // 059d: dconst_0
      // 059e: dcmpl
      // 059f: ifne 05b1
      // 05a2: aload 33
      // 05a4: getfield com/alibaba/fastjson/parser/JSONLexerBase.matchStat I
      // 05a7: bipush 5
      // 05a8: if_icmpne 05b1
      // 05ab: aconst_null
      // 05ac: astore 21
      // 05ae: goto 05b8
      // 05b1: dload 9
      // 05b3: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 05b6: astore 21
      // 05b8: aload 33
      // 05ba: getfield com/alibaba/fastjson/parser/JSONLexerBase.matchStat I
      // 05bd: ifle 05c3
      // 05c0: goto 03bd
      // 05c3: aload 33
      // 05c5: getfield com/alibaba/fastjson/parser/JSONLexerBase.matchStat I
      // 05c8: bipush -2
      // 05ca: if_icmpne 03d7
      // 05cd: goto 06c0
      // 05d0: aload 33
      // 05d2: aload 26
      // 05d4: invokevirtual com/alibaba/fastjson/parser/JSONLexerBase.scanFieldFloat ([C)F
      // 05d7: fstore 11
      // 05d9: fload 11
      // 05db: fconst_0
      // 05dc: fcmpl
      // 05dd: ifne 05ef
      // 05e0: aload 33
      // 05e2: getfield com/alibaba/fastjson/parser/JSONLexerBase.matchStat I
      // 05e5: bipush 5
      // 05e6: if_icmpne 05ef
      // 05e9: aconst_null
      // 05ea: astore 21
      // 05ec: goto 05f6
      // 05ef: fload 11
      // 05f1: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 05f4: astore 21
      // 05f6: aload 33
      // 05f8: getfield com/alibaba/fastjson/parser/JSONLexerBase.matchStat I
      // 05fb: ifle 0601
      // 05fe: goto 05c0
      // 0601: aload 33
      // 0603: getfield com/alibaba/fastjson/parser/JSONLexerBase.matchStat I
      // 0606: bipush -2
      // 0608: if_icmpne 03d7
      // 060b: goto 06c0
      // 060e: aload 33
      // 0610: aload 26
      // 0612: invokevirtual com/alibaba/fastjson/parser/JSONLexerBase.scanFieldBoolean ([C)Z
      // 0615: istore 17
      // 0617: aload 33
      // 0619: getfield com/alibaba/fastjson/parser/JSONLexerBase.matchStat I
      // 061c: bipush 5
      // 061d: if_icmpne 0626
      // 0620: aconst_null
      // 0621: astore 21
      // 0623: goto 062d
      // 0626: iload 17
      // 0628: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 062b: astore 21
      // 062d: aload 33
      // 062f: getfield com/alibaba/fastjson/parser/JSONLexerBase.matchStat I
      // 0632: ifle 0638
      // 0635: goto 05c0
      // 0638: aload 33
      // 063a: getfield com/alibaba/fastjson/parser/JSONLexerBase.matchStat I
      // 063d: bipush -2
      // 063f: if_icmpne 03d7
      // 0642: goto 06c0
      // 0645: aload 33
      // 0647: aload 26
      // 0649: invokevirtual com/alibaba/fastjson/parser/JSONLexerBase.scanFieldLong ([C)J
      // 064c: lstore 18
      // 064e: lload 18
      // 0650: lconst_0
      // 0651: lcmp
      // 0652: ifne 0664
      // 0655: aload 33
      // 0657: getfield com/alibaba/fastjson/parser/JSONLexerBase.matchStat I
      // 065a: bipush 5
      // 065b: if_icmpne 0664
      // 065e: aconst_null
      // 065f: astore 21
      // 0661: goto 066b
      // 0664: lload 18
      // 0666: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0669: astore 21
      // 066b: aload 33
      // 066d: getfield com/alibaba/fastjson/parser/JSONLexerBase.matchStat I
      // 0670: ifle 0676
      // 0673: goto 05c0
      // 0676: aload 33
      // 0678: getfield com/alibaba/fastjson/parser/JSONLexerBase.matchStat I
      // 067b: bipush -2
      // 067d: if_icmpne 03d7
      // 0680: goto 06c0
      // 0683: aload 33
      // 0685: aload 26
      // 0687: invokevirtual com/alibaba/fastjson/parser/JSONLexerBase.scanFieldInt ([C)I
      // 068a: istore 13
      // 068c: iload 13
      // 068e: ifne 06a0
      // 0691: aload 33
      // 0693: getfield com/alibaba/fastjson/parser/JSONLexerBase.matchStat I
      // 0696: bipush 5
      // 0697: if_icmpne 06a0
      // 069a: aconst_null
      // 069b: astore 21
      // 069d: goto 06a7
      // 06a0: iload 13
      // 06a2: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 06a5: astore 21
      // 06a7: aload 33
      // 06a9: getfield com/alibaba/fastjson/parser/JSONLexerBase.matchStat I
      // 06ac: ifle 06b2
      // 06af: goto 05c0
      // 06b2: aload 33
      // 06b4: getfield com/alibaba/fastjson/parser/JSONLexerBase.matchStat I
      // 06b7: istore 13
      // 06b9: iload 13
      // 06bb: bipush -2
      // 06bd: if_icmpne 03d7
      // 06c0: iinc 12 1
      // 06c3: aload 24
      // 06c5: astore 6
      // 06c7: goto 0a4a
      // 06ca: astore 2
      // 06cb: aload 4
      // 06cd: astore 3
      // 06ce: aload 20
      // 06d0: astore 4
      // 06d2: goto 13f7
      // 06d5: bipush 0
      // 06d6: istore 13
      // 06d8: aconst_null
      // 06d9: astore 21
      // 06db: bipush 0
      // 06dc: istore 14
      // 06de: aload 21
      // 06e0: astore 24
      // 06e2: iload 13
      // 06e4: ifne 0a96
      // 06e7: aload 33
      // 06e9: aload 1
      // 06ea: getfield com/alibaba/fastjson/parser/DefaultJSONParser.symbolTable Lcom/alibaba/fastjson/parser/SymbolTable;
      // 06ed: invokevirtual com/alibaba/fastjson/parser/JSONLexerBase.scanSymbol (Lcom/alibaba/fastjson/parser/SymbolTable;)Ljava/lang/String;
      // 06f0: astore 32
      // 06f2: aload 32
      // 06f4: ifnonnull 0730
      // 06f7: aload 33
      // 06f9: invokevirtual com/alibaba/fastjson/parser/JSONLexerBase.token ()I
      // 06fc: istore 16
      // 06fe: iload 16
      // 0700: bipush 13
      // 0702: if_icmpne 070f
      // 0705: aload 33
      // 0707: bipush 16
      // 0709: invokevirtual com/alibaba/fastjson/parser/JSONLexerBase.nextToken (I)V
      // 070c: goto 0a47
      // 070f: iload 16
      // 0711: bipush 16
      // 0713: if_icmpne 0730
      // 0716: aload 33
      // 0718: getstatic com/alibaba/fastjson/parser/Feature.AllowArbitraryCommas Lcom/alibaba/fastjson/parser/Feature;
      // 071b: invokevirtual com/alibaba/fastjson/parser/JSONLexerBase.isEnabled (Lcom/alibaba/fastjson/parser/Feature;)Z
      // 071e: istore 17
      // 0720: iload 17
      // 0722: ifeq 0730
      // 0725: aload 6
      // 0727: astore 21
      // 0729: goto 0a4a
      // 072c: astore 2
      // 072d: goto 06cb
      // 0730: ldc_w "$ref"
      // 0733: aload 32
      // 0735: if_acmpne 08f7
      // 0738: aload 4
      // 073a: ifnull 08f7
      // 073d: aload 33
      // 073f: bipush 4
      // 0740: invokevirtual com/alibaba/fastjson/parser/JSONLexerBase.nextTokenWithColon (I)V
      // 0743: aload 33
      // 0745: invokevirtual com/alibaba/fastjson/parser/JSONLexerBase.token ()I
      // 0748: istore 5
      // 074a: iload 5
      // 074c: bipush 4
      // 074d: if_icmpne 08cf
      // 0750: aload 33
      // 0752: invokevirtual com/alibaba/fastjson/parser/JSONLexerBase.stringVal ()Ljava/lang/String;
      // 0755: astore 21
      // 0757: ldc_w "@"
      // 075a: aload 21
      // 075c: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 075f: ifeq 076b
      // 0762: aload 4
      // 0764: getfield com/alibaba/fastjson/parser/ParseContext.object Ljava/lang/Object;
      // 0767: astore 2
      // 0768: goto 0879
      // 076b: ldc_w ".."
      // 076e: aload 21
      // 0770: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0773: ifeq 07a7
      // 0776: aload 4
      // 0778: getfield com/alibaba/fastjson/parser/ParseContext.parent Lcom/alibaba/fastjson/parser/ParseContext;
      // 077b: astore 22
      // 077d: aload 22
      // 077f: getfield com/alibaba/fastjson/parser/ParseContext.object Ljava/lang/Object;
      // 0782: ifnull 078e
      // 0785: aload 22
      // 0787: getfield com/alibaba/fastjson/parser/ParseContext.object Ljava/lang/Object;
      // 078a: astore 2
      // 078b: goto 0879
      // 078e: new com/alibaba/fastjson/parser/DefaultJSONParser$ResolveTask
      // 0791: astore 2
      // 0792: aload 2
      // 0793: aload 22
      // 0795: aload 21
      // 0797: invokespecial com/alibaba/fastjson/parser/DefaultJSONParser$ResolveTask.<init> (Lcom/alibaba/fastjson/parser/ParseContext;Ljava/lang/String;)V
      // 079a: aload 1
      // 079b: aload 2
      // 079c: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.addResolveTask (Lcom/alibaba/fastjson/parser/DefaultJSONParser$ResolveTask;)V
      // 079f: aload 1
      // 07a0: bipush 1
      // 07a1: putfield com/alibaba/fastjson/parser/DefaultJSONParser.resolveStatus I
      // 07a4: goto 0876
      // 07a7: ldc_w "$"
      // 07aa: aload 21
      // 07ac: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 07af: ifeq 07ee
      // 07b2: aload 4
      // 07b4: astore 2
      // 07b5: aload 2
      // 07b6: getfield com/alibaba/fastjson/parser/ParseContext.parent Lcom/alibaba/fastjson/parser/ParseContext;
      // 07b9: ifnull 07c4
      // 07bc: aload 2
      // 07bd: getfield com/alibaba/fastjson/parser/ParseContext.parent Lcom/alibaba/fastjson/parser/ParseContext;
      // 07c0: astore 2
      // 07c1: goto 07b5
      // 07c4: aload 2
      // 07c5: getfield com/alibaba/fastjson/parser/ParseContext.object Ljava/lang/Object;
      // 07c8: ifnull 07d3
      // 07cb: aload 2
      // 07cc: getfield com/alibaba/fastjson/parser/ParseContext.object Ljava/lang/Object;
      // 07cf: astore 2
      // 07d0: goto 0879
      // 07d3: new com/alibaba/fastjson/parser/DefaultJSONParser$ResolveTask
      // 07d6: astore 22
      // 07d8: aload 22
      // 07da: aload 2
      // 07db: aload 21
      // 07dd: invokespecial com/alibaba/fastjson/parser/DefaultJSONParser$ResolveTask.<init> (Lcom/alibaba/fastjson/parser/ParseContext;Ljava/lang/String;)V
      // 07e0: aload 1
      // 07e1: aload 22
      // 07e3: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.addResolveTask (Lcom/alibaba/fastjson/parser/DefaultJSONParser$ResolveTask;)V
      // 07e6: aload 1
      // 07e7: bipush 1
      // 07e8: putfield com/alibaba/fastjson/parser/DefaultJSONParser.resolveStatus I
      // 07eb: goto 0876
      // 07ee: aload 21
      // 07f0: astore 2
      // 07f1: aload 21
      // 07f3: bipush 92
      // 07f5: invokevirtual java/lang/String.indexOf (I)I
      // 07f8: ifle 084c
      // 07fb: new java/lang/StringBuilder
      // 07fe: astore 2
      // 07ff: aload 2
      // 0800: invokespecial java/lang/StringBuilder.<init> ()V
      // 0803: bipush 0
      // 0804: istore 5
      // 0806: iload 5
      // 0808: aload 21
      // 080a: invokevirtual java/lang/String.length ()I
      // 080d: if_icmpge 0847
      // 0810: aload 21
      // 0812: iload 5
      // 0814: invokevirtual java/lang/String.charAt (I)C
      // 0817: istore 8
      // 0819: iload 5
      // 081b: istore 12
      // 081d: iload 8
      // 081f: istore 7
      // 0821: iload 8
      // 0823: bipush 92
      // 0825: if_icmpne 0837
      // 0828: iload 5
      // 082a: bipush 1
      // 082b: iadd
      // 082c: istore 12
      // 082e: aload 21
      // 0830: iload 12
      // 0832: invokevirtual java/lang/String.charAt (I)C
      // 0835: istore 7
      // 0837: aload 2
      // 0838: iload 7
      // 083a: invokevirtual java/lang/StringBuilder.append (C)Ljava/lang/StringBuilder;
      // 083d: pop
      // 083e: iload 12
      // 0840: bipush 1
      // 0841: iadd
      // 0842: istore 5
      // 0844: goto 0806
      // 0847: aload 2
      // 0848: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 084b: astore 2
      // 084c: aload 1
      // 084d: aload 2
      // 084e: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.resolveReference (Ljava/lang/String;)Ljava/lang/Object;
      // 0851: astore 21
      // 0853: aload 21
      // 0855: ifnull 085e
      // 0858: aload 21
      // 085a: astore 2
      // 085b: goto 0879
      // 085e: new com/alibaba/fastjson/parser/DefaultJSONParser$ResolveTask
      // 0861: astore 21
      // 0863: aload 21
      // 0865: aload 4
      // 0867: aload 2
      // 0868: invokespecial com/alibaba/fastjson/parser/DefaultJSONParser$ResolveTask.<init> (Lcom/alibaba/fastjson/parser/ParseContext;Ljava/lang/String;)V
      // 086b: aload 1
      // 086c: aload 21
      // 086e: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.addResolveTask (Lcom/alibaba/fastjson/parser/DefaultJSONParser$ResolveTask;)V
      // 0871: aload 1
      // 0872: bipush 1
      // 0873: putfield com/alibaba/fastjson/parser/DefaultJSONParser.resolveStatus I
      // 0876: aload 6
      // 0878: astore 2
      // 0879: aload 2
      // 087a: astore 21
      // 087c: aload 33
      // 087e: bipush 13
      // 0880: invokevirtual com/alibaba/fastjson/parser/JSONLexerBase.nextToken (I)V
      // 0883: aload 2
      // 0884: astore 21
      // 0886: aload 33
      // 0888: invokevirtual com/alibaba/fastjson/parser/JSONLexerBase.token ()I
      // 088b: bipush 13
      // 088d: if_icmpne 08b9
      // 0890: aload 2
      // 0891: astore 21
      // 0893: aload 33
      // 0895: bipush 16
      // 0897: invokevirtual com/alibaba/fastjson/parser/JSONLexerBase.nextToken (I)V
      // 089a: aload 2
      // 089b: astore 21
      // 089d: aload 1
      // 089e: aload 4
      // 08a0: aload 2
      // 08a1: aload 3
      // 08a2: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.setContext (Lcom/alibaba/fastjson/parser/ParseContext;Ljava/lang/Object;Ljava/lang/Object;)Lcom/alibaba/fastjson/parser/ParseContext;
      // 08a5: pop
      // 08a6: aload 20
      // 08a8: ifnull 08b1
      // 08ab: aload 20
      // 08ad: aload 2
      // 08ae: putfield com/alibaba/fastjson/parser/ParseContext.object Ljava/lang/Object;
      // 08b1: aload 1
      // 08b2: aload 4
      // 08b4: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.setContext (Lcom/alibaba/fastjson/parser/ParseContext;)V
      // 08b7: aload 2
      // 08b8: areturn
      // 08b9: aload 2
      // 08ba: astore 21
      // 08bc: new com/alibaba/fastjson/JSONException
      // 08bf: astore 3
      // 08c0: aload 2
      // 08c1: astore 21
      // 08c3: aload 3
      // 08c4: ldc_w "illegal ref"
      // 08c7: invokespecial com/alibaba/fastjson/JSONException.<init> (Ljava/lang/String;)V
      // 08ca: aload 2
      // 08cb: astore 21
      // 08cd: aload 3
      // 08ce: athrow
      // 08cf: new com/alibaba/fastjson/JSONException
      // 08d2: astore 3
      // 08d3: new java/lang/StringBuilder
      // 08d6: astore 2
      // 08d7: aload 2
      // 08d8: invokespecial java/lang/StringBuilder.<init> ()V
      // 08db: aload 2
      // 08dc: ldc_w "illegal ref, "
      // 08df: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 08e2: pop
      // 08e3: aload 2
      // 08e4: iload 5
      // 08e6: invokestatic com/alibaba/fastjson/parser/JSONToken.name (I)Ljava/lang/String;
      // 08e9: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 08ec: pop
      // 08ed: aload 3
      // 08ee: aload 2
      // 08ef: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 08f2: invokespecial com/alibaba/fastjson/JSONException.<init> (Ljava/lang/String;)V
      // 08f5: aload 3
      // 08f6: athrow
      // 08f7: aload 28
      // 08f9: ifnull 090a
      // 08fc: aload 28
      // 08fe: aload 32
      // 0900: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0903: istore 17
      // 0905: iload 17
      // 0907: ifne 0912
      // 090a: getstatic com/alibaba/fastjson/JSON.DEFAULT_TYPE_KEY Ljava/lang/String;
      // 090d: aload 32
      // 090f: if_acmpne 0a7d
      // 0912: aload 33
      // 0914: bipush 4
      // 0915: invokevirtual com/alibaba/fastjson/parser/JSONLexerBase.nextTokenWithColon (I)V
      // 0918: aload 33
      // 091a: invokevirtual com/alibaba/fastjson/parser/JSONLexerBase.token ()I
      // 091d: bipush 4
      // 091e: if_icmpne 0a59
      // 0921: aload 33
      // 0923: invokevirtual com/alibaba/fastjson/parser/JSONLexerBase.stringVal ()Ljava/lang/String;
      // 0926: astore 24
      // 0928: aload 33
      // 092a: bipush 16
      // 092c: invokevirtual com/alibaba/fastjson/parser/JSONLexerBase.nextToken (I)V
      // 092f: aload 24
      // 0931: aload 0
      // 0932: getfield com/alibaba/fastjson/parser/deserializer/JavaBeanDeserializer.beanInfo Lcom/alibaba/fastjson/util/JavaBeanInfo;
      // 0935: getfield com/alibaba/fastjson/util/JavaBeanInfo.typeName Ljava/lang/String;
      // 0938: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 093b: ifne 0a24
      // 093e: aload 1
      // 093f: getstatic com/alibaba/fastjson/parser/Feature.IgnoreAutoType Lcom/alibaba/fastjson/parser/Feature;
      // 0942: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.isEnabled (Lcom/alibaba/fastjson/parser/Feature;)Z
      // 0945: ifeq 094b
      // 0948: goto 0a24
      // 094b: aload 34
      // 094d: aload 0
      // 094e: getfield com/alibaba/fastjson/parser/deserializer/JavaBeanDeserializer.beanInfo Lcom/alibaba/fastjson/util/JavaBeanInfo;
      // 0951: aload 24
      // 0953: invokestatic com/alibaba/fastjson/parser/deserializer/JavaBeanDeserializer.getSeeAlso (Lcom/alibaba/fastjson/parser/ParserConfig;Lcom/alibaba/fastjson/util/JavaBeanInfo;Ljava/lang/String;)Lcom/alibaba/fastjson/parser/deserializer/JavaBeanDeserializer;
      // 0956: astore 21
      // 0958: aload 21
      // 095a: ifnonnull 09da
      // 095d: aload 2
      // 095e: invokestatic com/alibaba/fastjson/util/TypeUtils.getClass (Ljava/lang/reflect/Type;)Ljava/lang/Class;
      // 0961: astore 25
      // 0963: aload 0
      // 0964: getfield com/alibaba/fastjson/parser/deserializer/JavaBeanDeserializer.autoTypeCheckHandler Lcom/alibaba/fastjson/parser/ParserConfig$AutoTypeCheckHandler;
      // 0967: astore 21
      // 0969: aload 21
      // 096b: ifnull 0983
      // 096e: aload 21
      // 0970: aload 24
      // 0972: aload 25
      // 0974: aload 33
      // 0976: invokevirtual com/alibaba/fastjson/parser/JSONLexerBase.getFeatures ()I
      // 0979: invokeinterface com/alibaba/fastjson/parser/ParserConfig$AutoTypeCheckHandler.handler (Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/Class; 4
      // 097e: astore 21
      // 0980: goto 0986
      // 0983: aconst_null
      // 0984: astore 21
      // 0986: aload 21
      // 0988: ifnonnull 09b3
      // 098b: aload 24
      // 098d: ldc_w "java.util.HashMap"
      // 0990: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0993: ifne 09a1
      // 0996: aload 24
      // 0998: ldc_w "java.util.LinkedHashMap"
      // 099b: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 099e: ifeq 09b3
      // 09a1: aload 33
      // 09a3: invokevirtual com/alibaba/fastjson/parser/JSONLexerBase.token ()I
      // 09a6: bipush 13
      // 09a8: if_icmpne 0725
      // 09ab: aload 33
      // 09ad: invokevirtual com/alibaba/fastjson/parser/JSONLexerBase.nextToken ()V
      // 09b0: goto 070c
      // 09b3: aload 21
      // 09b5: ifnonnull 09ca
      // 09b8: aload 34
      // 09ba: aload 24
      // 09bc: aload 25
      // 09be: aload 33
      // 09c0: invokevirtual com/alibaba/fastjson/parser/JSONLexerBase.getFeatures ()I
      // 09c3: invokevirtual com/alibaba/fastjson/parser/ParserConfig.checkAutoType (Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/Class;
      // 09c6: astore 2
      // 09c7: goto 09cd
      // 09ca: aload 21
      // 09cc: astore 2
      // 09cd: aload 1
      // 09ce: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.getConfig ()Lcom/alibaba/fastjson/parser/ParserConfig;
      // 09d1: aload 2
      // 09d2: invokevirtual com/alibaba/fastjson/parser/ParserConfig.getDeserializer (Ljava/lang/reflect/Type;)Lcom/alibaba/fastjson/parser/deserializer/ObjectDeserializer;
      // 09d5: astore 21
      // 09d7: goto 09dc
      // 09da: aconst_null
      // 09db: astore 2
      // 09dc: aload 21
      // 09de: aload 1
      // 09df: aload 2
      // 09e0: aload 3
      // 09e1: invokeinterface com/alibaba/fastjson/parser/deserializer/ObjectDeserializer.deserialze (Lcom/alibaba/fastjson/parser/DefaultJSONParser;Ljava/lang/reflect/Type;Ljava/lang/Object;)Ljava/lang/Object; 4
      // 09e6: astore 2
      // 09e7: aload 21
      // 09e9: instanceof com/alibaba/fastjson/parser/deserializer/JavaBeanDeserializer
      // 09ec: istore 17
      // 09ee: iload 17
      // 09f0: ifeq 0a10
      // 09f3: aload 21
      // 09f5: checkcast com/alibaba/fastjson/parser/deserializer/JavaBeanDeserializer
      // 09f8: astore 3
      // 09f9: aload 28
      // 09fb: ifnull 0a10
      // 09fe: aload 3
      // 09ff: aload 28
      // 0a01: invokevirtual com/alibaba/fastjson/parser/deserializer/JavaBeanDeserializer.getFieldDeserializer (Ljava/lang/String;)Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;
      // 0a04: astore 3
      // 0a05: aload 3
      // 0a06: ifnull 0a10
      // 0a09: aload 3
      // 0a0a: aload 2
      // 0a0b: aload 24
      // 0a0d: invokevirtual com/alibaba/fastjson/parser/deserializer/FieldDeserializer.setValue (Ljava/lang/Object;Ljava/lang/String;)V
      // 0a10: aload 20
      // 0a12: ifnull 0a1c
      // 0a15: aload 20
      // 0a17: aload 6
      // 0a19: putfield com/alibaba/fastjson/parser/ParseContext.object Ljava/lang/Object;
      // 0a1c: aload 1
      // 0a1d: aload 4
      // 0a1f: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.setContext (Lcom/alibaba/fastjson/parser/ParseContext;)V
      // 0a22: aload 2
      // 0a23: areturn
      // 0a24: aload 6
      // 0a26: astore 24
      // 0a28: aload 20
      // 0a2a: astore 26
      // 0a2c: aload 24
      // 0a2e: astore 21
      // 0a30: aload 33
      // 0a32: invokevirtual com/alibaba/fastjson/parser/JSONLexerBase.token ()I
      // 0a35: bipush 13
      // 0a37: if_icmpne 0a4a
      // 0a3a: aload 20
      // 0a3c: astore 26
      // 0a3e: aload 24
      // 0a40: astore 21
      // 0a42: aload 33
      // 0a44: invokevirtual com/alibaba/fastjson/parser/JSONLexerBase.nextToken ()V
      // 0a47: goto 0d4f
      // 0a4a: aload 4
      // 0a4c: astore 21
      // 0a4e: aload 20
      // 0a50: astore 21
      // 0a52: aload 22
      // 0a54: astore 20
      // 0a56: goto 1383
      // 0a59: aload 20
      // 0a5b: astore 26
      // 0a5d: aload 6
      // 0a5f: astore 21
      // 0a61: new com/alibaba/fastjson/JSONException
      // 0a64: astore 2
      // 0a65: aload 20
      // 0a67: astore 26
      // 0a69: aload 6
      // 0a6b: astore 21
      // 0a6d: aload 2
      // 0a6e: ldc "syntax error"
      // 0a70: invokespecial com/alibaba/fastjson/JSONException.<init> (Ljava/lang/String;)V
      // 0a73: aload 20
      // 0a75: astore 26
      // 0a77: aload 6
      // 0a79: astore 21
      // 0a7b: aload 2
      // 0a7c: athrow
      // 0a7d: goto 0a99
      // 0a80: astore 2
      // 0a81: aload 6
      // 0a83: astore 21
      // 0a85: aload 20
      // 0a87: astore 3
      // 0a88: aload 4
      // 0a8a: astore 20
      // 0a8c: aload 21
      // 0a8e: astore 6
      // 0a90: aload 3
      // 0a91: astore 4
      // 0a93: goto 008d
      // 0a96: aconst_null
      // 0a97: astore 32
      // 0a99: aload 20
      // 0a9b: astore 27
      // 0a9d: aload 6
      // 0a9f: astore 21
      // 0aa1: aload 22
      // 0aa3: astore 26
      // 0aa5: aload 6
      // 0aa7: ifnonnull 0b37
      // 0aaa: aload 20
      // 0aac: astore 27
      // 0aae: aload 6
      // 0ab0: astore 21
      // 0ab2: aload 22
      // 0ab4: astore 26
      // 0ab6: aload 22
      // 0ab8: ifnonnull 0b37
      // 0abb: aload 6
      // 0abd: astore 21
      // 0abf: aload 0
      // 0ac0: aload 1
      // 0ac1: aload 2
      // 0ac2: invokevirtual com/alibaba/fastjson/parser/deserializer/JavaBeanDeserializer.createInstance (Lcom/alibaba/fastjson/parser/DefaultJSONParser;Ljava/lang/reflect/Type;)Ljava/lang/Object;
      // 0ac5: astore 6
      // 0ac7: aload 6
      // 0ac9: ifnonnull 0aea
      // 0acc: aload 6
      // 0ace: astore 21
      // 0ad0: new java/util/HashMap
      // 0ad3: astore 25
      // 0ad5: aload 20
      // 0ad7: astore 22
      // 0ad9: aload 6
      // 0adb: astore 26
      // 0add: aload 25
      // 0adf: aload 0
      // 0ae0: getfield com/alibaba/fastjson/parser/deserializer/JavaBeanDeserializer.fieldDeserializers [Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;
      // 0ae3: arraylength
      // 0ae4: invokespecial java/util/HashMap.<init> (I)V
      // 0ae7: goto 0aee
      // 0aea: aload 22
      // 0aec: astore 25
      // 0aee: aload 6
      // 0af0: astore 26
      // 0af2: aload 20
      // 0af4: astore 22
      // 0af6: aload 1
      // 0af7: aload 4
      // 0af9: aload 6
      // 0afb: aload 3
      // 0afc: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.setContext (Lcom/alibaba/fastjson/parser/ParseContext;Ljava/lang/Object;Ljava/lang/Object;)Lcom/alibaba/fastjson/parser/ParseContext;
      // 0aff: astore 20
      // 0b01: aload 20
      // 0b03: astore 27
      // 0b05: aload 6
      // 0b07: astore 21
      // 0b09: aload 25
      // 0b0b: astore 26
      // 0b0d: aload 23
      // 0b0f: ifnonnull 0b37
      // 0b12: aload 20
      // 0b14: astore 26
      // 0b16: aload 6
      // 0b18: astore 21
      // 0b1a: aload 0
      // 0b1b: getfield com/alibaba/fastjson/parser/deserializer/JavaBeanDeserializer.fieldDeserializers [Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;
      // 0b1e: arraylength
      // 0b1f: bipush 32
      // 0b21: idiv
      // 0b22: bipush 1
      // 0b23: iadd
      // 0b24: newarray 10
      // 0b26: astore 23
      // 0b28: aload 25
      // 0b2a: astore 21
      // 0b2c: goto 0b59
      // 0b2f: astore 2
      // 0b30: aload 26
      // 0b32: astore 20
      // 0b34: goto 0a85
      // 0b37: aload 27
      // 0b39: astore 20
      // 0b3b: goto 0b51
      // 0b3e: astore 2
      // 0b3f: aload 20
      // 0b41: astore 22
      // 0b43: aload 21
      // 0b45: astore 6
      // 0b47: aload 4
      // 0b49: astore 3
      // 0b4a: aload 22
      // 0b4c: astore 20
      // 0b4e: goto 13e1
      // 0b51: aload 21
      // 0b53: astore 6
      // 0b55: aload 26
      // 0b57: astore 21
      // 0b59: iload 13
      // 0b5b: ifeq 0cb4
      // 0b5e: iload 14
      // 0b60: ifne 0b79
      // 0b63: aload 6
      // 0b65: astore 26
      // 0b67: aload 20
      // 0b69: astore 22
      // 0b6b: aload 29
      // 0b6d: aload 1
      // 0b6e: aload 6
      // 0b70: aload 2
      // 0b71: aload 21
      // 0b73: invokevirtual com/alibaba/fastjson/parser/deserializer/FieldDeserializer.parseField (Lcom/alibaba/fastjson/parser/DefaultJSONParser;Ljava/lang/Object;Ljava/lang/reflect/Type;Ljava/util/Map;)V
      // 0b76: goto 0d29
      // 0b79: aload 6
      // 0b7b: ifnonnull 0b98
      // 0b7e: aload 6
      // 0b80: astore 26
      // 0b82: aload 20
      // 0b84: astore 22
      // 0b86: aload 21
      // 0b88: aload 31
      // 0b8a: getfield com/alibaba/fastjson/util/FieldInfo.name Ljava/lang/String;
      // 0b8d: aload 24
      // 0b8f: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 0b94: pop
      // 0b95: goto 0c77
      // 0b98: aload 24
      // 0b9a: ifnonnull 0c01
      // 0b9d: aload 6
      // 0b9f: astore 26
      // 0ba1: aload 20
      // 0ba3: astore 22
      // 0ba5: aload 30
      // 0ba7: getstatic java/lang/Integer.TYPE Ljava/lang/Class;
      // 0baa: if_acmpeq 0c77
      // 0bad: aload 6
      // 0baf: astore 26
      // 0bb1: aload 20
      // 0bb3: astore 22
      // 0bb5: aload 30
      // 0bb7: getstatic java/lang/Long.TYPE Ljava/lang/Class;
      // 0bba: if_acmpeq 0c77
      // 0bbd: aload 6
      // 0bbf: astore 26
      // 0bc1: aload 20
      // 0bc3: astore 22
      // 0bc5: aload 30
      // 0bc7: getstatic java/lang/Float.TYPE Ljava/lang/Class;
      // 0bca: if_acmpeq 0c77
      // 0bcd: aload 6
      // 0bcf: astore 26
      // 0bd1: aload 20
      // 0bd3: astore 22
      // 0bd5: aload 30
      // 0bd7: getstatic java/lang/Double.TYPE Ljava/lang/Class;
      // 0bda: if_acmpeq 0c77
      // 0bdd: aload 6
      // 0bdf: astore 26
      // 0be1: aload 20
      // 0be3: astore 22
      // 0be5: aload 30
      // 0be7: getstatic java/lang/Boolean.TYPE Ljava/lang/Class;
      // 0bea: if_acmpeq 0c77
      // 0bed: aload 6
      // 0bef: astore 26
      // 0bf1: aload 20
      // 0bf3: astore 22
      // 0bf5: aload 29
      // 0bf7: aload 6
      // 0bf9: aload 24
      // 0bfb: invokevirtual com/alibaba/fastjson/parser/deserializer/FieldDeserializer.setValue (Ljava/lang/Object;Ljava/lang/Object;)V
      // 0bfe: goto 0c77
      // 0c01: aload 24
      // 0c03: astore 25
      // 0c05: aload 30
      // 0c07: ldc java/lang/String
      // 0c09: if_acmpne 0c66
      // 0c0c: aload 6
      // 0c0e: astore 26
      // 0c10: aload 20
      // 0c12: astore 22
      // 0c14: iload 5
      // 0c16: getstatic com/alibaba/fastjson/parser/Feature.TrimStringFieldValue Lcom/alibaba/fastjson/parser/Feature;
      // 0c19: getfield com/alibaba/fastjson/parser/Feature.mask I
      // 0c1c: iand
      // 0c1d: ifne 0c54
      // 0c20: aload 6
      // 0c22: astore 26
      // 0c24: aload 20
      // 0c26: astore 22
      // 0c28: aload 0
      // 0c29: getfield com/alibaba/fastjson/parser/deserializer/JavaBeanDeserializer.beanInfo Lcom/alibaba/fastjson/util/JavaBeanInfo;
      // 0c2c: getfield com/alibaba/fastjson/util/JavaBeanInfo.parserFeatures I
      // 0c2f: getstatic com/alibaba/fastjson/parser/Feature.TrimStringFieldValue Lcom/alibaba/fastjson/parser/Feature;
      // 0c32: getfield com/alibaba/fastjson/parser/Feature.mask I
      // 0c35: iand
      // 0c36: ifne 0c54
      // 0c39: aload 24
      // 0c3b: astore 25
      // 0c3d: aload 6
      // 0c3f: astore 26
      // 0c41: aload 20
      // 0c43: astore 22
      // 0c45: aload 31
      // 0c47: getfield com/alibaba/fastjson/util/FieldInfo.parserFeatures I
      // 0c4a: getstatic com/alibaba/fastjson/parser/Feature.TrimStringFieldValue Lcom/alibaba/fastjson/parser/Feature;
      // 0c4d: getfield com/alibaba/fastjson/parser/Feature.mask I
      // 0c50: iand
      // 0c51: ifeq 0c66
      // 0c54: aload 6
      // 0c56: astore 26
      // 0c58: aload 20
      // 0c5a: astore 22
      // 0c5c: aload 24
      // 0c5e: checkcast java/lang/String
      // 0c61: invokevirtual java/lang/String.trim ()Ljava/lang/String;
      // 0c64: astore 25
      // 0c66: aload 6
      // 0c68: astore 26
      // 0c6a: aload 20
      // 0c6c: astore 22
      // 0c6e: aload 29
      // 0c70: aload 6
      // 0c72: aload 25
      // 0c74: invokevirtual com/alibaba/fastjson/parser/deserializer/FieldDeserializer.setValue (Ljava/lang/Object;Ljava/lang/Object;)V
      // 0c77: aload 23
      // 0c79: ifnull 0ca0
      // 0c7c: aload 6
      // 0c7e: astore 26
      // 0c80: aload 20
      // 0c82: astore 22
      // 0c84: iload 15
      // 0c86: bipush 32
      // 0c88: idiv
      // 0c89: istore 13
      // 0c8b: aload 23
      // 0c8d: iload 13
      // 0c8f: bipush 1
      // 0c90: iload 15
      // 0c92: bipush 32
      // 0c94: irem
      // 0c95: ishl
      // 0c96: aload 23
      // 0c98: iload 13
      // 0c9a: iaload
      // 0c9b: ior
      // 0c9c: iastore
      // 0c9d: goto 0ca0
      // 0ca0: aload 6
      // 0ca2: astore 26
      // 0ca4: aload 20
      // 0ca6: astore 22
      // 0ca8: aload 33
      // 0caa: getfield com/alibaba/fastjson/parser/JSONLexerBase.matchStat I
      // 0cad: bipush 4
      // 0cae: if_icmpne 0b76
      // 0cb1: goto 0d4b
      // 0cb4: aload 21
      // 0cb6: ifnonnull 0cde
      // 0cb9: aload 6
      // 0cbb: astore 26
      // 0cbd: aload 20
      // 0cbf: astore 22
      // 0cc1: new java/util/HashMap
      // 0cc4: dup
      // 0cc5: aload 0
      // 0cc6: getfield com/alibaba/fastjson/parser/deserializer/JavaBeanDeserializer.fieldDeserializers [Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;
      // 0cc9: arraylength
      // 0cca: invokespecial java/util/HashMap.<init> (I)V
      // 0ccd: astore 24
      // 0ccf: aload 24
      // 0cd1: astore 22
      // 0cd3: goto 0ce2
      // 0cd6: astore 2
      // 0cd7: aload 26
      // 0cd9: astore 6
      // 0cdb: goto 0b47
      // 0cde: aload 21
      // 0ce0: astore 22
      // 0ce2: aload 0
      // 0ce3: aload 1
      // 0ce4: aload 32
      // 0ce6: aload 6
      // 0ce8: aload 2
      // 0ce9: aload 22
      // 0ceb: aload 23
      // 0ced: invokevirtual com/alibaba/fastjson/parser/deserializer/JavaBeanDeserializer.parseField (Lcom/alibaba/fastjson/parser/DefaultJSONParser;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/reflect/Type;Ljava/util/Map;[I)Z
      // 0cf0: istore 17
      // 0cf2: iload 17
      // 0cf4: ifne 0d1f
      // 0cf7: aload 33
      // 0cf9: invokevirtual com/alibaba/fastjson/parser/JSONLexerBase.token ()I
      // 0cfc: bipush 13
      // 0cfe: if_icmpne 0d09
      // 0d01: aload 33
      // 0d03: invokevirtual com/alibaba/fastjson/parser/JSONLexerBase.nextToken ()V
      // 0d06: goto 0d4b
      // 0d09: aload 4
      // 0d0b: astore 22
      // 0d0d: aload 4
      // 0d0f: astore 22
      // 0d11: goto 1373
      // 0d14: astore 2
      // 0d15: aload 4
      // 0d17: astore 3
      // 0d18: aload 20
      // 0d1a: astore 4
      // 0d1c: goto 13f7
      // 0d1f: aload 33
      // 0d21: invokevirtual com/alibaba/fastjson/parser/JSONLexerBase.token ()I
      // 0d24: bipush 17
      // 0d26: if_icmpeq 13bc
      // 0d29: aload 33
      // 0d2b: invokevirtual com/alibaba/fastjson/parser/JSONLexerBase.token ()I
      // 0d2e: bipush 16
      // 0d30: if_icmpne 0d3a
      // 0d33: aload 4
      // 0d35: astore 22
      // 0d37: goto 0d0d
      // 0d3a: aload 33
      // 0d3c: invokevirtual com/alibaba/fastjson/parser/JSONLexerBase.token ()I
      // 0d3f: bipush 13
      // 0d41: if_icmpne 135c
      // 0d44: aload 33
      // 0d46: bipush 16
      // 0d48: invokevirtual com/alibaba/fastjson/parser/JSONLexerBase.nextToken (I)V
      // 0d4b: aload 21
      // 0d4d: astore 22
      // 0d4f: aload 6
      // 0d51: ifnonnull 12ed
      // 0d54: aload 22
      // 0d56: ifnonnull 0da5
      // 0d59: aload 0
      // 0d5a: aload 1
      // 0d5b: aload 2
      // 0d5c: invokevirtual com/alibaba/fastjson/parser/deserializer/JavaBeanDeserializer.createInstance (Lcom/alibaba/fastjson/parser/DefaultJSONParser;Ljava/lang/reflect/Type;)Ljava/lang/Object;
      // 0d5f: astore 21
      // 0d61: aload 20
      // 0d63: ifnonnull 0d89
      // 0d66: aload 4
      // 0d68: astore 6
      // 0d6a: aload 1
      // 0d6b: aload 6
      // 0d6d: aload 21
      // 0d6f: aload 3
      // 0d70: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.setContext (Lcom/alibaba/fastjson/parser/ParseContext;Ljava/lang/Object;Ljava/lang/Object;)Lcom/alibaba/fastjson/parser/ParseContext;
      // 0d73: astore 2
      // 0d74: aload 2
      // 0d75: astore 20
      // 0d77: goto 0d89
      // 0d7a: astore 2
      // 0d7b: aload 20
      // 0d7d: astore 4
      // 0d7f: aload 6
      // 0d81: astore 3
      // 0d82: aload 21
      // 0d84: astore 6
      // 0d86: goto 13f7
      // 0d89: aload 20
      // 0d8b: ifnull 0d95
      // 0d8e: aload 20
      // 0d90: aload 21
      // 0d92: putfield com/alibaba/fastjson/parser/ParseContext.object Ljava/lang/Object;
      // 0d95: aload 1
      // 0d96: aload 4
      // 0d98: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.setContext (Lcom/alibaba/fastjson/parser/ParseContext;)V
      // 0d9b: aload 21
      // 0d9d: areturn
      // 0d9e: astore 2
      // 0d9f: aload 6
      // 0da1: astore 3
      // 0da2: goto 134f
      // 0da5: aload 6
      // 0da7: astore 3
      // 0da8: aload 0
      // 0da9: getfield com/alibaba/fastjson/parser/deserializer/JavaBeanDeserializer.beanInfo Lcom/alibaba/fastjson/util/JavaBeanInfo;
      // 0dac: getfield com/alibaba/fastjson/util/JavaBeanInfo.creatorConstructorParameters [Ljava/lang/String;
      // 0daf: astore 25
      // 0db1: ldc_w ""
      // 0db4: astore 21
      // 0db6: aload 25
      // 0db8: ifnull 0f7c
      // 0dbb: aload 6
      // 0dbd: astore 3
      // 0dbe: aload 25
      // 0dc0: arraylength
      // 0dc1: anewarray 4
      // 0dc4: astore 24
      // 0dc6: bipush 0
      // 0dc7: istore 5
      // 0dc9: aload 24
      // 0dcb: astore 23
      // 0dcd: aload 6
      // 0dcf: astore 3
      // 0dd0: iload 5
      // 0dd2: aload 25
      // 0dd4: arraylength
      // 0dd5: if_icmpge 1098
      // 0dd8: aload 6
      // 0dda: astore 3
      // 0ddb: aload 22
      // 0ddd: aload 25
      // 0ddf: iload 5
      // 0de1: aaload
      // 0de2: invokeinterface java/util/Map.remove (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 0de7: astore 21
      // 0de9: aload 21
      // 0deb: ifnonnull 0ecb
      // 0dee: aload 6
      // 0df0: astore 3
      // 0df1: aload 0
      // 0df2: getfield com/alibaba/fastjson/parser/deserializer/JavaBeanDeserializer.beanInfo Lcom/alibaba/fastjson/util/JavaBeanInfo;
      // 0df5: getfield com/alibaba/fastjson/util/JavaBeanInfo.creatorConstructorParameterTypes [Ljava/lang/reflect/Type;
      // 0df8: iload 5
      // 0dfa: aaload
      // 0dfb: astore 26
      // 0dfd: aload 6
      // 0dff: astore 3
      // 0e00: aload 0
      // 0e01: getfield com/alibaba/fastjson/parser/deserializer/JavaBeanDeserializer.beanInfo Lcom/alibaba/fastjson/util/JavaBeanInfo;
      // 0e04: getfield com/alibaba/fastjson/util/JavaBeanInfo.fields [Lcom/alibaba/fastjson/util/FieldInfo;
      // 0e07: iload 5
      // 0e09: aaload
      // 0e0a: astore 23
      // 0e0c: aload 6
      // 0e0e: astore 3
      // 0e0f: aload 26
      // 0e11: getstatic java/lang/Byte.TYPE Ljava/lang/Class;
      // 0e14: if_acmpne 0e22
      // 0e17: aload 6
      // 0e19: astore 3
      // 0e1a: bipush 0
      // 0e1b: invokestatic java/lang/Byte.valueOf (B)Ljava/lang/Byte;
      // 0e1e: astore 2
      // 0e1f: goto 0ec8
      // 0e22: aload 6
      // 0e24: astore 3
      // 0e25: aload 26
      // 0e27: getstatic java/lang/Short.TYPE Ljava/lang/Class;
      // 0e2a: if_acmpne 0e38
      // 0e2d: aload 6
      // 0e2f: astore 3
      // 0e30: bipush 0
      // 0e31: invokestatic java/lang/Short.valueOf (S)Ljava/lang/Short;
      // 0e34: astore 2
      // 0e35: goto 0ec8
      // 0e38: aload 6
      // 0e3a: astore 3
      // 0e3b: aload 26
      // 0e3d: getstatic java/lang/Integer.TYPE Ljava/lang/Class;
      // 0e40: if_acmpne 0e4e
      // 0e43: aload 6
      // 0e45: astore 3
      // 0e46: bipush 0
      // 0e47: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0e4a: astore 2
      // 0e4b: goto 0ec8
      // 0e4e: aload 6
      // 0e50: astore 3
      // 0e51: aload 26
      // 0e53: getstatic java/lang/Long.TYPE Ljava/lang/Class;
      // 0e56: if_acmpne 0e64
      // 0e59: aload 6
      // 0e5b: astore 3
      // 0e5c: lconst_0
      // 0e5d: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0e60: astore 2
      // 0e61: goto 0ec8
      // 0e64: aload 6
      // 0e66: astore 3
      // 0e67: aload 26
      // 0e69: getstatic java/lang/Float.TYPE Ljava/lang/Class;
      // 0e6c: if_acmpne 0e7a
      // 0e6f: aload 6
      // 0e71: astore 3
      // 0e72: fconst_0
      // 0e73: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0e76: astore 2
      // 0e77: goto 0ec8
      // 0e7a: aload 6
      // 0e7c: astore 3
      // 0e7d: aload 26
      // 0e7f: getstatic java/lang/Double.TYPE Ljava/lang/Class;
      // 0e82: if_acmpne 0e90
      // 0e85: aload 6
      // 0e87: astore 3
      // 0e88: dconst_0
      // 0e89: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0e8c: astore 2
      // 0e8d: goto 0ec8
      // 0e90: aload 6
      // 0e92: astore 3
      // 0e93: aload 26
      // 0e95: getstatic java/lang/Boolean.TYPE Ljava/lang/Class;
      // 0e98: if_acmpne 0ea5
      // 0e9b: aload 6
      // 0e9d: astore 3
      // 0e9e: getstatic java/lang/Boolean.FALSE Ljava/lang/Boolean;
      // 0ea1: astore 2
      // 0ea2: goto 0ec8
      // 0ea5: aload 21
      // 0ea7: astore 2
      // 0ea8: aload 26
      // 0eaa: ldc java/lang/String
      // 0eac: if_acmpne 0ec8
      // 0eaf: aload 21
      // 0eb1: astore 2
      // 0eb2: aload 6
      // 0eb4: astore 3
      // 0eb5: aload 23
      // 0eb7: getfield com/alibaba/fastjson/util/FieldInfo.parserFeatures I
      // 0eba: getstatic com/alibaba/fastjson/parser/Feature.InitStringFieldAsEmpty Lcom/alibaba/fastjson/parser/Feature;
      // 0ebd: getfield com/alibaba/fastjson/parser/Feature.mask I
      // 0ec0: iand
      // 0ec1: ifeq 0ec8
      // 0ec4: ldc_w ""
      // 0ec7: astore 2
      // 0ec8: goto 0f70
      // 0ecb: aload 21
      // 0ecd: astore 2
      // 0ece: aload 6
      // 0ed0: astore 3
      // 0ed1: aload 0
      // 0ed2: getfield com/alibaba/fastjson/parser/deserializer/JavaBeanDeserializer.beanInfo Lcom/alibaba/fastjson/util/JavaBeanInfo;
      // 0ed5: getfield com/alibaba/fastjson/util/JavaBeanInfo.creatorConstructorParameterTypes [Ljava/lang/reflect/Type;
      // 0ed8: ifnull 0ec8
      // 0edb: aload 21
      // 0edd: astore 2
      // 0ede: aload 6
      // 0ee0: astore 3
      // 0ee1: iload 5
      // 0ee3: aload 0
      // 0ee4: getfield com/alibaba/fastjson/parser/deserializer/JavaBeanDeserializer.beanInfo Lcom/alibaba/fastjson/util/JavaBeanInfo;
      // 0ee7: getfield com/alibaba/fastjson/util/JavaBeanInfo.creatorConstructorParameterTypes [Ljava/lang/reflect/Type;
      // 0eea: arraylength
      // 0eeb: if_icmpge 0ec8
      // 0eee: aload 6
      // 0ef0: astore 3
      // 0ef1: aload 0
      // 0ef2: getfield com/alibaba/fastjson/parser/deserializer/JavaBeanDeserializer.beanInfo Lcom/alibaba/fastjson/util/JavaBeanInfo;
      // 0ef5: getfield com/alibaba/fastjson/util/JavaBeanInfo.creatorConstructorParameterTypes [Ljava/lang/reflect/Type;
      // 0ef8: iload 5
      // 0efa: aaload
      // 0efb: astore 23
      // 0efd: aload 21
      // 0eff: astore 2
      // 0f00: aload 6
      // 0f02: astore 3
      // 0f03: aload 23
      // 0f05: instanceof java/lang/Class
      // 0f08: ifeq 0ec8
      // 0f0b: aload 6
      // 0f0d: astore 3
      // 0f0e: aload 23
      // 0f10: checkcast java/lang/Class
      // 0f13: astore 23
      // 0f15: aload 21
      // 0f17: astore 2
      // 0f18: aload 6
      // 0f1a: astore 3
      // 0f1b: aload 23
      // 0f1d: aload 21
      // 0f1f: invokevirtual java/lang/Class.isInstance (Ljava/lang/Object;)Z
      // 0f22: ifne 0ec8
      // 0f25: aload 21
      // 0f27: astore 2
      // 0f28: aload 6
      // 0f2a: astore 3
      // 0f2b: aload 21
      // 0f2d: instanceof java/util/List
      // 0f30: ifeq 0ec8
      // 0f33: aload 6
      // 0f35: astore 3
      // 0f36: aload 21
      // 0f38: checkcast java/util/List
      // 0f3b: astore 26
      // 0f3d: aload 21
      // 0f3f: astore 2
      // 0f40: aload 6
      // 0f42: astore 3
      // 0f43: aload 26
      // 0f45: invokeinterface java/util/List.size ()I 1
      // 0f4a: bipush 1
      // 0f4b: if_icmpne 0ec8
      // 0f4e: aload 21
      // 0f50: astore 2
      // 0f51: aload 6
      // 0f53: astore 3
      // 0f54: aload 23
      // 0f56: aload 26
      // 0f58: bipush 0
      // 0f59: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 0f5e: invokevirtual java/lang/Class.isInstance (Ljava/lang/Object;)Z
      // 0f61: ifeq 0f70
      // 0f64: aload 6
      // 0f66: astore 3
      // 0f67: aload 26
      // 0f69: bipush 0
      // 0f6a: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 0f6f: astore 2
      // 0f70: aload 24
      // 0f72: iload 5
      // 0f74: aload 2
      // 0f75: aastore
      // 0f76: iinc 5 1
      // 0f79: goto 0dc9
      // 0f7c: aload 6
      // 0f7e: astore 3
      // 0f7f: aload 0
      // 0f80: getfield com/alibaba/fastjson/parser/deserializer/JavaBeanDeserializer.beanInfo Lcom/alibaba/fastjson/util/JavaBeanInfo;
      // 0f83: getfield com/alibaba/fastjson/util/JavaBeanInfo.fields [Lcom/alibaba/fastjson/util/FieldInfo;
      // 0f86: astore 26
      // 0f88: aload 6
      // 0f8a: astore 3
      // 0f8b: aload 26
      // 0f8d: arraylength
      // 0f8e: istore 12
      // 0f90: aload 6
      // 0f92: astore 3
      // 0f93: iload 12
      // 0f95: anewarray 4
      // 0f98: astore 23
      // 0f9a: bipush 0
      // 0f9b: istore 5
      // 0f9d: iload 5
      // 0f9f: iload 12
      // 0fa1: if_icmpge 1098
      // 0fa4: aload 26
      // 0fa6: iload 5
      // 0fa8: aaload
      // 0fa9: astore 28
      // 0fab: aload 6
      // 0fad: astore 3
      // 0fae: aload 22
      // 0fb0: aload 28
      // 0fb2: getfield com/alibaba/fastjson/util/FieldInfo.name Ljava/lang/String;
      // 0fb5: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 0fba: astore 24
      // 0fbc: aload 24
      // 0fbe: ifnonnull 1089
      // 0fc1: aload 6
      // 0fc3: astore 3
      // 0fc4: aload 28
      // 0fc6: getfield com/alibaba/fastjson/util/FieldInfo.fieldType Ljava/lang/reflect/Type;
      // 0fc9: astore 27
      // 0fcb: aload 6
      // 0fcd: astore 3
      // 0fce: aload 27
      // 0fd0: getstatic java/lang/Byte.TYPE Ljava/lang/Class;
      // 0fd3: if_acmpne 0fe1
      // 0fd6: aload 6
      // 0fd8: astore 3
      // 0fd9: bipush 0
      // 0fda: invokestatic java/lang/Byte.valueOf (B)Ljava/lang/Byte;
      // 0fdd: astore 2
      // 0fde: goto 108c
      // 0fe1: aload 6
      // 0fe3: astore 3
      // 0fe4: aload 27
      // 0fe6: getstatic java/lang/Short.TYPE Ljava/lang/Class;
      // 0fe9: if_acmpne 0ff7
      // 0fec: aload 6
      // 0fee: astore 3
      // 0fef: bipush 0
      // 0ff0: invokestatic java/lang/Short.valueOf (S)Ljava/lang/Short;
      // 0ff3: astore 2
      // 0ff4: goto 108c
      // 0ff7: aload 6
      // 0ff9: astore 3
      // 0ffa: aload 27
      // 0ffc: getstatic java/lang/Integer.TYPE Ljava/lang/Class;
      // 0fff: if_acmpne 100d
      // 1002: aload 6
      // 1004: astore 3
      // 1005: bipush 0
      // 1006: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1009: astore 2
      // 100a: goto 108c
      // 100d: aload 6
      // 100f: astore 3
      // 1010: aload 27
      // 1012: getstatic java/lang/Long.TYPE Ljava/lang/Class;
      // 1015: if_acmpne 1023
      // 1018: aload 6
      // 101a: astore 3
      // 101b: lconst_0
      // 101c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 101f: astore 2
      // 1020: goto 108c
      // 1023: aload 6
      // 1025: astore 3
      // 1026: aload 27
      // 1028: getstatic java/lang/Float.TYPE Ljava/lang/Class;
      // 102b: if_acmpne 1039
      // 102e: aload 6
      // 1030: astore 3
      // 1031: fconst_0
      // 1032: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1035: astore 2
      // 1036: goto 108c
      // 1039: aload 6
      // 103b: astore 3
      // 103c: aload 27
      // 103e: getstatic java/lang/Double.TYPE Ljava/lang/Class;
      // 1041: if_acmpne 104f
      // 1044: aload 6
      // 1046: astore 3
      // 1047: dconst_0
      // 1048: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 104b: astore 2
      // 104c: goto 108c
      // 104f: aload 6
      // 1051: astore 3
      // 1052: aload 27
      // 1054: getstatic java/lang/Boolean.TYPE Ljava/lang/Class;
      // 1057: if_acmpne 1064
      // 105a: aload 6
      // 105c: astore 3
      // 105d: getstatic java/lang/Boolean.FALSE Ljava/lang/Boolean;
      // 1060: astore 2
      // 1061: goto 108c
      // 1064: aload 24
      // 1066: astore 2
      // 1067: aload 27
      // 1069: ldc java/lang/String
      // 106b: if_acmpne 108c
      // 106e: aload 24
      // 1070: astore 2
      // 1071: aload 6
      // 1073: astore 3
      // 1074: aload 28
      // 1076: getfield com/alibaba/fastjson/util/FieldInfo.parserFeatures I
      // 1079: getstatic com/alibaba/fastjson/parser/Feature.InitStringFieldAsEmpty Lcom/alibaba/fastjson/parser/Feature;
      // 107c: getfield com/alibaba/fastjson/parser/Feature.mask I
      // 107f: iand
      // 1080: ifeq 108c
      // 1083: aload 21
      // 1085: astore 2
      // 1086: goto 108c
      // 1089: aload 24
      // 108b: astore 2
      // 108c: aload 23
      // 108e: iload 5
      // 1090: aload 2
      // 1091: aastore
      // 1092: iinc 5 1
      // 1095: goto 0f9d
      // 1098: aload 6
      // 109a: astore 3
      // 109b: aload 0
      // 109c: getfield com/alibaba/fastjson/parser/deserializer/JavaBeanDeserializer.beanInfo Lcom/alibaba/fastjson/util/JavaBeanInfo;
      // 109f: getfield com/alibaba/fastjson/util/JavaBeanInfo.creatorConstructor Ljava/lang/reflect/Constructor;
      // 10a2: ifnull 1264
      // 10a5: aload 6
      // 10a7: astore 3
      // 10a8: aload 0
      // 10a9: getfield com/alibaba/fastjson/parser/deserializer/JavaBeanDeserializer.beanInfo Lcom/alibaba/fastjson/util/JavaBeanInfo;
      // 10ac: getfield com/alibaba/fastjson/util/JavaBeanInfo.kotlin Z
      // 10af: ifeq 1108
      // 10b2: bipush 0
      // 10b3: istore 5
      // 10b5: aload 6
      // 10b7: astore 3
      // 10b8: iload 5
      // 10ba: aload 23
      // 10bc: arraylength
      // 10bd: if_icmpge 1108
      // 10c0: aload 23
      // 10c2: iload 5
      // 10c4: aaload
      // 10c5: ifnonnull 1102
      // 10c8: aload 6
      // 10ca: astore 3
      // 10cb: aload 0
      // 10cc: getfield com/alibaba/fastjson/parser/deserializer/JavaBeanDeserializer.beanInfo Lcom/alibaba/fastjson/util/JavaBeanInfo;
      // 10cf: getfield com/alibaba/fastjson/util/JavaBeanInfo.fields [Lcom/alibaba/fastjson/util/FieldInfo;
      // 10d2: ifnull 1102
      // 10d5: aload 6
      // 10d7: astore 3
      // 10d8: iload 5
      // 10da: aload 0
      // 10db: getfield com/alibaba/fastjson/parser/deserializer/JavaBeanDeserializer.beanInfo Lcom/alibaba/fastjson/util/JavaBeanInfo;
      // 10de: getfield com/alibaba/fastjson/util/JavaBeanInfo.fields [Lcom/alibaba/fastjson/util/FieldInfo;
      // 10e1: arraylength
      // 10e2: if_icmpge 1102
      // 10e5: aload 6
      // 10e7: astore 3
      // 10e8: aload 0
      // 10e9: getfield com/alibaba/fastjson/parser/deserializer/JavaBeanDeserializer.beanInfo Lcom/alibaba/fastjson/util/JavaBeanInfo;
      // 10ec: getfield com/alibaba/fastjson/util/JavaBeanInfo.fields [Lcom/alibaba/fastjson/util/FieldInfo;
      // 10ef: iload 5
      // 10f1: aaload
      // 10f2: getfield com/alibaba/fastjson/util/FieldInfo.fieldClass Ljava/lang/Class;
      // 10f5: astore 2
      // 10f6: aload 2
      // 10f7: ldc java/lang/String
      // 10f9: if_acmpne 1108
      // 10fc: bipush 1
      // 10fd: istore 5
      // 10ff: goto 110b
      // 1102: iinc 5 1
      // 1105: goto 10b5
      // 1108: bipush 0
      // 1109: istore 5
      // 110b: iload 5
      // 110d: ifeq 1185
      // 1110: aload 6
      // 1112: astore 3
      // 1113: aload 0
      // 1114: getfield com/alibaba/fastjson/parser/deserializer/JavaBeanDeserializer.beanInfo Lcom/alibaba/fastjson/util/JavaBeanInfo;
      // 1117: getfield com/alibaba/fastjson/util/JavaBeanInfo.kotlinDefaultConstructor Ljava/lang/reflect/Constructor;
      // 111a: ifnull 1185
      // 111d: aload 6
      // 111f: astore 3
      // 1120: aload 0
      // 1121: getfield com/alibaba/fastjson/parser/deserializer/JavaBeanDeserializer.beanInfo Lcom/alibaba/fastjson/util/JavaBeanInfo;
      // 1124: getfield com/alibaba/fastjson/util/JavaBeanInfo.kotlinDefaultConstructor Ljava/lang/reflect/Constructor;
      // 1127: bipush 0
      // 1128: anewarray 4
      // 112b: invokevirtual java/lang/reflect/Constructor.newInstance ([Ljava/lang/Object;)Ljava/lang/Object;
      // 112e: astore 21
      // 1130: bipush 0
      // 1131: istore 5
      // 1133: aload 21
      // 1135: astore 3
      // 1136: aload 21
      // 1138: astore 2
      // 1139: iload 5
      // 113b: aload 23
      // 113d: arraylength
      // 113e: if_icmpge 1197
      // 1141: aload 23
      // 1143: iload 5
      // 1145: aaload
      // 1146: astore 3
      // 1147: aload 3
      // 1148: ifnull 117b
      // 114b: aload 21
      // 114d: astore 2
      // 114e: aload 0
      // 114f: getfield com/alibaba/fastjson/parser/deserializer/JavaBeanDeserializer.beanInfo Lcom/alibaba/fastjson/util/JavaBeanInfo;
      // 1152: getfield com/alibaba/fastjson/util/JavaBeanInfo.fields [Lcom/alibaba/fastjson/util/FieldInfo;
      // 1155: ifnull 117b
      // 1158: aload 21
      // 115a: astore 2
      // 115b: iload 5
      // 115d: aload 0
      // 115e: getfield com/alibaba/fastjson/parser/deserializer/JavaBeanDeserializer.beanInfo Lcom/alibaba/fastjson/util/JavaBeanInfo;
      // 1161: getfield com/alibaba/fastjson/util/JavaBeanInfo.fields [Lcom/alibaba/fastjson/util/FieldInfo;
      // 1164: arraylength
      // 1165: if_icmpge 117b
      // 1168: aload 21
      // 116a: astore 2
      // 116b: aload 0
      // 116c: getfield com/alibaba/fastjson/parser/deserializer/JavaBeanDeserializer.beanInfo Lcom/alibaba/fastjson/util/JavaBeanInfo;
      // 116f: getfield com/alibaba/fastjson/util/JavaBeanInfo.fields [Lcom/alibaba/fastjson/util/FieldInfo;
      // 1172: iload 5
      // 1174: aaload
      // 1175: aload 21
      // 1177: aload 3
      // 1178: invokevirtual com/alibaba/fastjson/util/FieldInfo.set (Ljava/lang/Object;Ljava/lang/Object;)V
      // 117b: iinc 5 1
      // 117e: goto 1133
      // 1181: astore 3
      // 1182: goto 11f9
      // 1185: aload 6
      // 1187: astore 3
      // 1188: aload 0
      // 1189: getfield com/alibaba/fastjson/parser/deserializer/JavaBeanDeserializer.beanInfo Lcom/alibaba/fastjson/util/JavaBeanInfo;
      // 118c: getfield com/alibaba/fastjson/util/JavaBeanInfo.creatorConstructor Ljava/lang/reflect/Constructor;
      // 118f: aload 23
      // 1191: invokevirtual java/lang/reflect/Constructor.newInstance ([Ljava/lang/Object;)Ljava/lang/Object;
      // 1194: astore 2
      // 1195: aload 2
      // 1196: astore 3
      // 1197: aload 25
      // 1199: ifnull 11ef
      // 119c: aload 3
      // 119d: astore 2
      // 119e: aload 22
      // 11a0: invokeinterface java/util/Map.entrySet ()Ljava/util/Set; 1
      // 11a5: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 11aa: astore 22
      // 11ac: aload 3
      // 11ad: astore 2
      // 11ae: aload 22
      // 11b0: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 11b5: ifeq 11ef
      // 11b8: aload 3
      // 11b9: astore 2
      // 11ba: aload 22
      // 11bc: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 11c1: checkcast java/util/Map$Entry
      // 11c4: astore 21
      // 11c6: aload 3
      // 11c7: astore 2
      // 11c8: aload 0
      // 11c9: aload 21
      // 11cb: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 11d0: checkcast java/lang/String
      // 11d3: invokevirtual com/alibaba/fastjson/parser/deserializer/JavaBeanDeserializer.getFieldDeserializer (Ljava/lang/String;)Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;
      // 11d6: astore 6
      // 11d8: aload 6
      // 11da: ifnull 11ac
      // 11dd: aload 3
      // 11de: astore 2
      // 11df: aload 6
      // 11e1: aload 3
      // 11e2: aload 21
      // 11e4: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
      // 11e9: invokevirtual com/alibaba/fastjson/parser/deserializer/FieldDeserializer.setValue (Ljava/lang/Object;Ljava/lang/Object;)V
      // 11ec: goto 11ac
      // 11ef: aload 3
      // 11f0: astore 2
      // 11f1: goto 12d7
      // 11f4: astore 3
      // 11f5: aload 6
      // 11f7: astore 21
      // 11f9: aload 21
      // 11fb: astore 2
      // 11fc: new com/alibaba/fastjson/JSONException
      // 11ff: astore 22
      // 1201: aload 21
      // 1203: astore 2
      // 1204: new java/lang/StringBuilder
      // 1207: astore 6
      // 1209: aload 21
      // 120b: astore 2
      // 120c: aload 6
      // 120e: invokespecial java/lang/StringBuilder.<init> ()V
      // 1211: aload 21
      // 1213: astore 2
      // 1214: aload 6
      // 1216: ldc_w "create instance error, "
      // 1219: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 121c: pop
      // 121d: aload 21
      // 121f: astore 2
      // 1220: aload 6
      // 1222: aload 25
      // 1224: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 1227: pop
      // 1228: aload 21
      // 122a: astore 2
      // 122b: aload 6
      // 122d: ldc_w ", "
      // 1230: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 1233: pop
      // 1234: aload 21
      // 1236: astore 2
      // 1237: aload 6
      // 1239: aload 0
      // 123a: getfield com/alibaba/fastjson/parser/deserializer/JavaBeanDeserializer.beanInfo Lcom/alibaba/fastjson/util/JavaBeanInfo;
      // 123d: getfield com/alibaba/fastjson/util/JavaBeanInfo.creatorConstructor Ljava/lang/reflect/Constructor;
      // 1240: invokevirtual java/lang/reflect/Constructor.toGenericString ()Ljava/lang/String;
      // 1243: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 1246: pop
      // 1247: aload 21
      // 1249: astore 2
      // 124a: aload 22
      // 124c: aload 6
      // 124e: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 1251: aload 3
      // 1252: invokespecial com/alibaba/fastjson/JSONException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 1255: aload 21
      // 1257: astore 2
      // 1258: aload 22
      // 125a: athrow
      // 125b: astore 3
      // 125c: aload 2
      // 125d: astore 6
      // 125f: aload 3
      // 1260: astore 2
      // 1261: goto 1352
      // 1264: aload 6
      // 1266: astore 3
      // 1267: aload 0
      // 1268: getfield com/alibaba/fastjson/parser/deserializer/JavaBeanDeserializer.beanInfo Lcom/alibaba/fastjson/util/JavaBeanInfo;
      // 126b: getfield com/alibaba/fastjson/util/JavaBeanInfo.factoryMethod Ljava/lang/reflect/Method;
      // 126e: astore 21
      // 1270: aload 6
      // 1272: astore 2
      // 1273: aload 21
      // 1275: ifnull 12d7
      // 1278: aload 6
      // 127a: astore 3
      // 127b: aload 0
      // 127c: getfield com/alibaba/fastjson/parser/deserializer/JavaBeanDeserializer.beanInfo Lcom/alibaba/fastjson/util/JavaBeanInfo;
      // 127f: getfield com/alibaba/fastjson/util/JavaBeanInfo.factoryMethod Ljava/lang/reflect/Method;
      // 1282: aconst_null
      // 1283: aload 23
      // 1285: invokevirtual java/lang/reflect/Method.invoke (Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
      // 1288: astore 2
      // 1289: goto 12d7
      // 128c: astore 21
      // 128e: aload 6
      // 1290: astore 3
      // 1291: new com/alibaba/fastjson/JSONException
      // 1294: astore 2
      // 1295: aload 6
      // 1297: astore 3
      // 1298: new java/lang/StringBuilder
      // 129b: astore 22
      // 129d: aload 6
      // 129f: astore 3
      // 12a0: aload 22
      // 12a2: invokespecial java/lang/StringBuilder.<init> ()V
      // 12a5: aload 6
      // 12a7: astore 3
      // 12a8: aload 22
      // 12aa: ldc_w "create factory method error, "
      // 12ad: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 12b0: pop
      // 12b1: aload 6
      // 12b3: astore 3
      // 12b4: aload 22
      // 12b6: aload 0
      // 12b7: getfield com/alibaba/fastjson/parser/deserializer/JavaBeanDeserializer.beanInfo Lcom/alibaba/fastjson/util/JavaBeanInfo;
      // 12ba: getfield com/alibaba/fastjson/util/JavaBeanInfo.factoryMethod Ljava/lang/reflect/Method;
      // 12bd: invokevirtual java/lang/reflect/Method.toString ()Ljava/lang/String;
      // 12c0: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 12c3: pop
      // 12c4: aload 6
      // 12c6: astore 3
      // 12c7: aload 2
      // 12c8: aload 22
      // 12ca: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 12cd: aload 21
      // 12cf: invokespecial com/alibaba/fastjson/JSONException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 12d2: aload 6
      // 12d4: astore 3
      // 12d5: aload 2
      // 12d6: athrow
      // 12d7: aload 2
      // 12d8: astore 6
      // 12da: aload 20
      // 12dc: ifnull 12ed
      // 12df: aload 2
      // 12e0: astore 3
      // 12e1: aload 20
      // 12e3: aload 2
      // 12e4: putfield com/alibaba/fastjson/parser/ParseContext.object Ljava/lang/Object;
      // 12e7: aload 2
      // 12e8: astore 6
      // 12ea: goto 12ed
      // 12ed: aload 6
      // 12ef: astore 3
      // 12f0: aload 0
      // 12f1: getfield com/alibaba/fastjson/parser/deserializer/JavaBeanDeserializer.beanInfo Lcom/alibaba/fastjson/util/JavaBeanInfo;
      // 12f4: getfield com/alibaba/fastjson/util/JavaBeanInfo.buildMethod Ljava/lang/reflect/Method;
      // 12f7: astore 2
      // 12f8: aload 2
      // 12f9: ifnonnull 1311
      // 12fc: aload 20
      // 12fe: ifnull 1308
      // 1301: aload 20
      // 1303: aload 6
      // 1305: putfield com/alibaba/fastjson/parser/ParseContext.object Ljava/lang/Object;
      // 1308: aload 1
      // 1309: aload 4
      // 130b: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.setContext (Lcom/alibaba/fastjson/parser/ParseContext;)V
      // 130e: aload 6
      // 1310: areturn
      // 1311: aload 6
      // 1313: astore 3
      // 1314: aload 2
      // 1315: aload 6
      // 1317: bipush 0
      // 1318: anewarray 4
      // 131b: invokevirtual java/lang/reflect/Method.invoke (Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
      // 131e: astore 2
      // 131f: aload 20
      // 1321: ifnull 132b
      // 1324: aload 20
      // 1326: aload 6
      // 1328: putfield com/alibaba/fastjson/parser/ParseContext.object Ljava/lang/Object;
      // 132b: aload 1
      // 132c: aload 4
      // 132e: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.setContext (Lcom/alibaba/fastjson/parser/ParseContext;)V
      // 1331: aload 2
      // 1332: areturn
      // 1333: astore 2
      // 1334: aload 6
      // 1336: astore 3
      // 1337: new com/alibaba/fastjson/JSONException
      // 133a: astore 21
      // 133c: aload 6
      // 133e: astore 3
      // 133f: aload 21
      // 1341: ldc_w "build object error"
      // 1344: aload 2
      // 1345: invokespecial com/alibaba/fastjson/JSONException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 1348: aload 6
      // 134a: astore 3
      // 134b: aload 21
      // 134d: athrow
      // 134e: astore 2
      // 134f: aload 3
      // 1350: astore 6
      // 1352: aload 4
      // 1354: astore 3
      // 1355: aload 20
      // 1357: astore 4
      // 1359: goto 13f7
      // 135c: aload 4
      // 135e: astore 22
      // 1360: aload 33
      // 1362: invokevirtual com/alibaba/fastjson/parser/JSONLexerBase.token ()I
      // 1365: bipush 18
      // 1367: if_icmpeq 1391
      // 136a: aload 33
      // 136c: invokevirtual com/alibaba/fastjson/parser/JSONLexerBase.token ()I
      // 136f: bipush 1
      // 1370: if_icmpeq 1391
      // 1373: aload 4
      // 1375: astore 22
      // 1377: aload 21
      // 1379: astore 22
      // 137b: aload 20
      // 137d: astore 21
      // 137f: aload 22
      // 1381: astore 20
      // 1383: iinc 15 1
      // 1386: aload 20
      // 1388: astore 22
      // 138a: aload 21
      // 138c: astore 20
      // 138e: goto 02c8
      // 1391: new com/alibaba/fastjson/JSONException
      // 1394: astore 3
      // 1395: new java/lang/StringBuilder
      // 1398: astore 2
      // 1399: aload 2
      // 139a: invokespecial java/lang/StringBuilder.<init> ()V
      // 139d: aload 2
      // 139e: ldc_w "syntax error, unexpect token "
      // 13a1: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 13a4: pop
      // 13a5: aload 2
      // 13a6: aload 33
      // 13a8: invokevirtual com/alibaba/fastjson/parser/JSONLexerBase.token ()I
      // 13ab: invokestatic com/alibaba/fastjson/parser/JSONToken.name (I)Ljava/lang/String;
      // 13ae: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 13b1: pop
      // 13b2: aload 3
      // 13b3: aload 2
      // 13b4: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 13b7: invokespecial com/alibaba/fastjson/JSONException.<init> (Ljava/lang/String;)V
      // 13ba: aload 3
      // 13bb: athrow
      // 13bc: aload 4
      // 13be: astore 2
      // 13bf: new com/alibaba/fastjson/JSONException
      // 13c2: astore 2
      // 13c3: aload 2
      // 13c4: ldc_w "syntax error, unexpect token ':'"
      // 13c7: invokespecial com/alibaba/fastjson/JSONException.<init> (Ljava/lang/String;)V
      // 13ca: aload 2
      // 13cb: athrow
      // 13cc: aload 4
      // 13ce: astore 2
      // 13cf: astore 2
      // 13d0: goto 13de
      // 13d3: astore 2
      // 13d4: aload 4
      // 13d6: astore 3
      // 13d7: goto 13de
      // 13da: astore 2
      // 13db: aload 4
      // 13dd: astore 3
      // 13de: aload 4
      // 13e0: astore 3
      // 13e1: aload 4
      // 13e3: astore 3
      // 13e4: aload 20
      // 13e6: astore 4
      // 13e8: goto 13f7
      // 13eb: astore 2
      // 13ec: aload 20
      // 13ee: astore 3
      // 13ef: aload 4
      // 13f1: astore 6
      // 13f3: aload 22
      // 13f5: astore 4
      // 13f7: aload 4
      // 13f9: ifnull 1403
      // 13fc: aload 4
      // 13fe: aload 6
      // 1400: putfield com/alibaba/fastjson/parser/ParseContext.object Ljava/lang/Object;
      // 1403: aload 1
      // 1404: aload 3
      // 1405: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.setContext (Lcom/alibaba/fastjson/parser/ParseContext;)V
      // 1408: aload 2
      // 1409: athrow
      // 140a: aload 1
      // 140b: invokevirtual com/alibaba/fastjson/parser/DefaultJSONParser.parse ()Ljava/lang/Object;
      // 140e: areturn
      // 140f: astore 22
      // 1411: goto 0175
   }

   public <T> T deserialzeArrayMapping(DefaultJSONParser var1, Type var2, Object var3, Object var4) {
      JSONLexer var11 = var1.lexer;
      if (var11.token() != 14) {
         throw new JSONException("error");
      } else {
         String var12 = var11.scanTypeName(var1.symbolTable);
         if (var12 != null) {
            JavaBeanDeserializer var10 = getSeeAlso(var1.getConfig(), this.beanInfo, var12);
            Object var9 = var10;
            if (var10 == null) {
               var9 = TypeUtils.getClass(var2);
               var9 = var1.getConfig().checkAutoType(var12, (Class<?>)var9, var11.getFeatures());
               var9 = var1.getConfig().getDeserializer((Type)var9);
            }

            if (var9 instanceof JavaBeanDeserializer) {
               return ((JavaBeanDeserializer)var9).deserialzeArrayMapping(var1, var2, var3, var4);
            }
         }

         var4 = this.createInstance(var1, var2);
         int var6 = 0;
         int var8 = this.sortedFieldDeserializers.length;

         while (true) {
            int var7 = 16;
            if (var6 >= var8) {
               break;
            }

            char var5;
            if (var6 == var8 - 1) {
               var5 = ']';
            } else {
               var5 = ',';
            }

            var3 = this.sortedFieldDeserializers[var6];
            Class var13 = var3.fieldInfo.fieldClass;
            if (var13 == int.class) {
               var3.setValue(var4, var11.scanInt(var5));
            } else if (var13 == String.class) {
               var3.setValue(var4, var11.scanString(var5));
            } else if (var13 == long.class) {
               var3.setValue(var4, var11.scanLong(var5));
            } else if (var13.isEnum()) {
               char var17 = var11.getCurrent();
               Enum var14;
               if (var17 == '"' || var17 == 'n') {
                  var14 = var11.scanEnum(var13, var1.getSymbolTable(), var5);
               } else if (var17 >= '0' && var17 <= '9') {
                  var7 = var11.scanInt(var5);
                  var14 = ((EnumDeserializer)((DefaultFieldDeserializer)var3).getFieldValueDeserilizer(var1.getConfig())).valueOf(var7);
               } else {
                  var14 = this.scanEnum(var11, var5);
               }

               var3.setValue(var4, var14);
            } else if (var13 == boolean.class) {
               var3.setValue(var4, var11.scanBoolean(var5));
            } else if (var13 == float.class) {
               var3.setValue(var4, var11.scanFloat(var5));
            } else if (var13 == double.class) {
               var3.setValue(var4, var11.scanDouble(var5));
            } else if (var13 == Date.class && var11.getCurrent() == '1') {
               var3.setValue(var4, new Date(var11.scanLong(var5)));
            } else if (var13 == BigDecimal.class) {
               var3.setValue(var4, var11.scanDecimal(var5));
            } else {
               var11.nextToken(14);
               var3.setValue(var4, var1.parseObject(var3.fieldInfo.fieldType, var3.fieldInfo.name));
               if (var11.token() == 15) {
                  break;
               }

               if (var5 == ']') {
                  var7 = 15;
               }

               this.check(var11, var7);
            }

            var6++;
         }

         var11.nextToken(16);
         return (T)var4;
      }
   }

   @Override
   public int getFastMatchToken() {
      return 12;
   }

   public FieldDeserializer getFieldDeserializer(long var1) {
      long[] var6 = this.hashArray;
      int var4 = 0;
      if (var6 == null) {
         var6 = new long[this.sortedFieldDeserializers.length];
         int var3 = 0;

         while (true) {
            FieldDeserializer[] var7 = this.sortedFieldDeserializers;
            if (var3 >= var7.length) {
               Arrays.sort(var6);
               this.hashArray = var6;
               break;
            }

            var6[var3] = TypeUtils.fnv1a_64(var7[var3].fieldInfo.name);
            var3++;
         }
      }

      int var5 = Arrays.binarySearch(this.hashArray, var1);
      if (var5 < 0) {
         return null;
      } else {
         if (this.hashArrayMapping == null) {
            short[] var12 = new short[this.hashArray.length];
            Arrays.fill(var12, (short)-1);
            int var8 = var4;

            while (true) {
               FieldDeserializer[] var13 = this.sortedFieldDeserializers;
               if (var8 >= var13.length) {
                  this.hashArrayMapping = var12;
                  break;
               }

               var4 = Arrays.binarySearch(this.hashArray, TypeUtils.fnv1a_64(var13[var8].fieldInfo.name));
               if (var4 >= 0) {
                  var12[var4] = (short)var8;
               }

               var8++;
            }
         }

         short var9 = this.hashArrayMapping[var5];
         return var9 != -1 ? this.sortedFieldDeserializers[var9] : null;
      }
   }

   public FieldDeserializer getFieldDeserializer(String var1) {
      return this.getFieldDeserializer(var1, null);
   }

   public FieldDeserializer getFieldDeserializer(String var1, int[] var2) {
      if (var1 == null) {
         return null;
      } else {
         Map var7 = this.fieldDeserializerMap;
         if (var7 != null) {
            FieldDeserializer var9 = (FieldDeserializer)var7.get(var1);
            if (var9 != null) {
               return var9;
            }
         }

         int var4 = 0;
         int var3 = this.sortedFieldDeserializers.length - 1;

         while (var4 <= var3) {
            int var5 = var4 + var3 >>> 1;
            int var6 = this.sortedFieldDeserializers[var5].fieldInfo.name.compareTo(var1);
            if (var6 < 0) {
               var4 = var5 + 1;
            } else {
               if (var6 <= 0) {
                  if (isSetFlag(var5, var2)) {
                     return null;
                  }

                  return this.sortedFieldDeserializers[var5];
               }

               var3 = var5 - 1;
            }
         }

         Map var8 = this.alterNameFieldDeserializers;
         return var8 != null ? (FieldDeserializer)var8.get(var1) : null;
      }
   }

   public Type getFieldType(int var1) {
      return this.sortedFieldDeserializers[var1].fieldInfo.fieldType;
   }

   public boolean parseField(DefaultJSONParser var1, String var2, Object var3, Type var4, Map<String, Object> var5) {
      return this.parseField(var1, var2, var3, var4, var5, null);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public boolean parseField(DefaultJSONParser var1, String var2, Object var3, Type var4, Map<String, Object> var5, int[] var6) {
      JSONLexer var15 = var1.lexer;
      int var7 = Feature.DisableFieldSmartMatch.mask;
      int var8 = Feature.InitStringFieldAsEmpty.mask;
      Object var10;
      if (var15.isEnabled(var7) || (var7 & this.beanInfo.parserFeatures) != 0) {
         var10 = this.getFieldDeserializer(var2);
      } else if (!var15.isEnabled(var8) && (this.beanInfo.parserFeatures & var8) == 0) {
         var10 = this.smartMatch(var2, var6);
      } else {
         var10 = this.smartMatch(var2);
      }

      var7 = Feature.SupportNonPublicField.mask;
      if (var10 == null && (var15.isEnabled(var7) || (var7 & this.beanInfo.parserFeatures) != 0)) {
         if (this.extraFieldDeserializers == null) {
            ConcurrentHashMap var16 = new ConcurrentHashMap(1, 0.75F, 1);

            for (Class var11 = this.clazz; var11 != null && var11 != Object.class; var11 = var11.getSuperclass()) {
               for (Field var17 : var11.getDeclaredFields()) {
                  String var13 = var17.getName();
                  if (this.getFieldDeserializer(var13) == null) {
                     int var9 = var17.getModifiers();
                     if ((var9 & 16) == 0 && (var9 & 8) == 0) {
                        JSONField var14 = TypeUtils.getAnnotation(var17, JSONField.class);
                        if (var14 != null) {
                           String var49 = var14.name();
                           if (!"".equals(var49)) {
                              var13 = var49;
                           }
                        }

                        var16.put(var13, var17);
                     }
                  }
               }
            }

            this.extraFieldDeserializers = var16;
         }

         Object var43 = this.extraFieldDeserializers.get(var2);
         if (var43 != null) {
            if (var43 instanceof FieldDeserializer) {
               var10 = (FieldDeserializer)var43;
            } else {
               Field var37 = (Field)var43;
               var37.setAccessible(true);
               FieldInfo var38 = new FieldInfo(var2, var37.getDeclaringClass(), var37.getType(), var37.getGenericType(), var37, 0, 0, 0);
               var10 = new DefaultFieldDeserializer(var1.getConfig(), this.clazz, var38);
               this.extraFieldDeserializers.put(var2, var10);
            }
         }
      }

      if (var10 == null) {
         if (!var15.isEnabled(Feature.IgnoreNotMatch)) {
            StringBuilder var27 = new StringBuilder();
            var27.append("setter not found, class ");
            var27.append(this.clazz.getName());
            var27.append(", property ");
            var27.append(var2);
            throw new JSONException(var27.toString());
         } else {
            var7 = 0;
            var8 = -1;

            while (true) {
               var10 = this.sortedFieldDeserializers;
               if (var7 >= var10.length) {
                  if (var8 != -1) {
                     if (var6 != null) {
                        var7 = var8 / 32;
                        var6[var7] |= 1 << var8 % 32;
                     }

                     return true;
                  }

                  var1.parseExtra(var3, var2);
                  return false;
               }

               FieldDeserializer var47 = var10[var7];
               FieldInfo var48 = var47.fieldInfo;
               int var36 = var8;
               if (var48.unwrapped) {
                  var36 = var8;
                  label133:
                  if (var47 instanceof DefaultFieldDeserializer) {
                     if (var48.field == null) {
                        var36 = var8;
                        if (var48.method.getParameterTypes().length != 2) {
                           break label133;
                        }

                        var15.nextTokenWithColon();
                        Object var42 = var1.parse(var2);

                        try {
                           var48.method.invoke(var3, var2, var42);
                        } catch (Exception var18) {
                           throw new JSONException("parse unwrapped field error.", var18);
                        }
                     } else {
                        DefaultFieldDeserializer var52 = (DefaultFieldDeserializer)var47;
                        ObjectDeserializer var53 = var52.getFieldValueDeserilizer(var1.getConfig());
                        label163:
                        if (var53 instanceof JavaBeanDeserializer) {
                           FieldDeserializer var51 = ((JavaBeanDeserializer)var53).getFieldDeserializer(var2);
                           var36 = var8;
                           if (var51 == null) {
                              break label133;
                           }

                           Exception var54;
                           label224: {
                              Object var46;
                              try {
                                 var46 = var48.field.get(var3);
                              } catch (Exception var21) {
                                 var54 = var21;
                                 boolean var57 = false;
                                 break label224;
                              }

                              Object var41 = var46;
                              if (var46 == null) {
                                 try {
                                    var41 = ((JavaBeanDeserializer)var53).createInstance(var1, var48.fieldType);
                                    var47.setValue(var3, var41);
                                 } catch (Exception var20) {
                                    var54 = var20;
                                    boolean var58 = false;
                                    break label224;
                                 }
                              }

                              try {
                                 var15.nextTokenWithColon(var52.getFastMatchToken());
                                 var51.parseField(var1, var41, var4, var5);
                                 break label163;
                              } catch (Exception var19) {
                                 var54 = var19;
                                 boolean var59 = false;
                              }
                           }

                           Exception var26 = var54;
                           throw new JSONException("parse unwrapped field error.", var26);
                        } else {
                           label230: {
                              var36 = var8;
                              if (!(var53 instanceof MapDeserializer)) {
                                 break label133;
                              }

                              MapDeserializer var50 = (MapDeserializer)var53;

                              Exception var10000;
                              label225: {
                                 Map var45;
                                 try {
                                    var45 = (Map)var48.field.get(var3);
                                 } catch (Exception var24) {
                                    var10000 = var24;
                                    boolean var10001 = false;
                                    break label225;
                                 }

                                 Map var40 = var45;
                                 if (var45 == null) {
                                    try {
                                       var40 = var50.createMap(var48.fieldType);
                                       var47.setValue(var3, var40);
                                    } catch (Exception var23) {
                                       var10000 = var23;
                                       boolean var55 = false;
                                       break label225;
                                    }
                                 }

                                 try {
                                    var15.nextTokenWithColon();
                                    var40.put(var2, var1.parse(var2));
                                    break label230;
                                 } catch (Exception var22) {
                                    var10000 = var22;
                                    boolean var56 = false;
                                 }
                              }

                              Exception var25 = var10000;
                              throw new JSONException("parse unwrapped field error.", var25);
                           }
                        }
                     }

                     var36 = var7;
                  }
               }

               var7++;
               var8 = var36;
            }
         }
      } else {
         var7 = 0;

         while (true) {
            FieldDeserializer[] var44 = this.sortedFieldDeserializers;
            if (var7 >= var44.length) {
               var7 = -1;
               break;
            }

            if (var44[var7] == var10) {
               break;
            }

            var7++;
         }

         if (var7 != -1 && var6 != null && var2.startsWith("_") && isSetFlag(var7, var6)) {
            var1.parseExtra(var3, var2);
            return false;
         } else {
            var15.nextTokenWithColon(var10.getFastMatchToken());
            var10.parseField(var1, var3, var4, var5);
            if (var6 != null) {
               var8 = var7 / 32;
               var6[var8] |= 1 << var7 % 32;
            }

            return true;
         }
      }
   }

   protected Object parseRest(DefaultJSONParser var1, Type var2, Object var3, Object var4, int var5) {
      return this.parseRest(var1, var2, var3, var4, var5, new int[0]);
   }

   protected Object parseRest(DefaultJSONParser var1, Type var2, Object var3, Object var4, int var5, int[] var6) {
      return this.deserialze(var1, var2, var3, var4, var5, var6);
   }

   protected Enum<?> scanEnum(JSONLexer var1, char var2) {
      StringBuilder var3 = new StringBuilder();
      var3.append("illegal enum. ");
      var3.append(var1.info());
      throw new JSONException(var3.toString());
   }

   protected Enum scanEnum(JSONLexerBase var1, char[] var2, ObjectDeserializer var3) {
      EnumDeserializer var8;
      if (var3 instanceof EnumDeserializer) {
         var8 = (EnumDeserializer)var3;
      } else {
         var8 = null;
      }

      if (var8 == null) {
         var1.matchStat = -1;
         return null;
      } else {
         long var4 = var1.scanEnumSymbol(var2);
         if (var1.matchStat > 0) {
            Enum var7 = var8.getEnumByHashCode(var4);
            if (var7 == null) {
               if (var4 == -3750763034362895579L) {
                  return null;
               }

               if (var1.isEnabled(Feature.ErrorOnEnumNotMatch)) {
                  StringBuilder var6 = new StringBuilder();
                  var6.append("not match enum value, ");
                  var6.append(var8.enumClass);
                  throw new JSONException(var6.toString());
               }
            }

            return var7;
         } else {
            return null;
         }
      }
   }

   public FieldDeserializer smartMatch(String var1) {
      return this.smartMatch(var1, null);
   }

   public FieldDeserializer smartMatch(String var1, int[] var2) {
      Object var12 = null;
      if (var1 == null) {
         return null;
      } else {
         FieldDeserializer var11 = this.getFieldDeserializer(var1, var2);
         FieldDeserializer var10 = var11;
         if (var11 == null) {
            long[] var24 = this.smartMatchHashArray;
            int var4 = 0;
            if (var24 == null) {
               long[] var25 = new long[this.sortedFieldDeserializers.length];
               int var3 = 0;

               while (true) {
                  FieldDeserializer[] var13 = this.sortedFieldDeserializers;
                  if (var3 >= var13.length) {
                     Arrays.sort(var25);
                     this.smartMatchHashArray = var25;
                     break;
                  }

                  var25[var3] = var13[var3].fieldInfo.nameHashCode;
                  var3++;
               }
            }

            long var6 = TypeUtils.fnv1a_64_lower(var1);
            int var5 = Arrays.binarySearch(this.smartMatchHashArray, var6);
            int var19 = var5;
            if (var5 < 0) {
               var6 = TypeUtils.fnv1a_64_extract(var1);
               var19 = Arrays.binarySearch(this.smartMatchHashArray, var6);
            }

            boolean var8;
            if (var19 < 0) {
               boolean var9 = var1.startsWith("is");
               var8 = var9;
               if (var9) {
                  var6 = TypeUtils.fnv1a_64_extract(var1.substring(2));
                  var19 = Arrays.binarySearch(this.smartMatchHashArray, var6);
                  var8 = var9;
               }
            } else {
               var8 = false;
            }

            FieldDeserializer var14 = var11;
            if (var19 >= 0) {
               if (this.smartMatchHashArrayMapping == null) {
                  short[] var15 = new short[this.smartMatchHashArray.length];
                  Arrays.fill(var15, (short)-1);

                  while (true) {
                     FieldDeserializer[] var26 = this.sortedFieldDeserializers;
                     if (var4 >= var26.length) {
                        this.smartMatchHashArrayMapping = var15;
                        break;
                     }

                     var5 = Arrays.binarySearch(this.smartMatchHashArray, var26[var4].fieldInfo.nameHashCode);
                     if (var5 >= 0) {
                        var15[var5] = (short)var4;
                     }

                     var4++;
                  }
               }

               short var20 = this.smartMatchHashArrayMapping[var19];
               var14 = var11;
               if (var20 != -1) {
                  var14 = var11;
                  if (!isSetFlag(var20, var2)) {
                     var14 = this.sortedFieldDeserializers[var20];
                  }
               }
            }

            var10 = var14;
            if (var14 != null) {
               FieldInfo var17 = var14.fieldInfo;
               if ((var17.parserFeatures & Feature.DisableFieldSmartMatch.mask) != 0) {
                  return null;
               }

               Class var18 = var17.fieldClass;
               var10 = var14;
               if (var8) {
                  var10 = var14;
                  if (var18 != boolean.class) {
                     var10 = var14;
                     if (var18 != Boolean.class) {
                        return (FieldDeserializer)var12;
                     }
                  }
               }
            }
         }

         return var10;
      }
   }
}
