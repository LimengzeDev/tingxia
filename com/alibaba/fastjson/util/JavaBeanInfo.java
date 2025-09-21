package com.alibaba.fastjson.util;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.PropertyNamingStrategy;
import com.alibaba.fastjson.annotation.JSONCreator;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.fastjson.annotation.JSONPOJOBuilder;
import com.alibaba.fastjson.annotation.JSONType;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.fastjson.serializer.SerializerFeature;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class JavaBeanInfo {
   public final Method buildMethod;
   public final Class<?> builderClass;
   public final Class<?> clazz;
   public final Constructor<?> creatorConstructor;
   public Type[] creatorConstructorParameterTypes;
   public String[] creatorConstructorParameters;
   public final Constructor<?> defaultConstructor;
   public final int defaultConstructorParameterSize;
   public final Method factoryMethod;
   public final FieldInfo[] fields;
   public final JSONType jsonType;
   public boolean kotlin;
   public Constructor<?> kotlinDefaultConstructor;
   public String[] orders;
   public final int parserFeatures;
   public final FieldInfo[] sortedFields;
   public final String typeKey;
   public final String typeName;

   public JavaBeanInfo(Class<?> var1, Class<?> var2, Constructor<?> var3, Constructor<?> var4, Method var5, Method var6, JSONType var7, List<FieldInfo> var8) {
      this.clazz = var1;
      this.builderClass = var2;
      this.defaultConstructor = var3;
      this.creatorConstructor = var4;
      this.factoryMethod = var5;
      this.parserFeatures = TypeUtils.getParserFeatures(var1);
      this.buildMethod = var6;
      this.jsonType = var7;
      if (var7 != null) {
         String var30 = var7.typeName();
         String var22 = var7.typeKey();
         if (var22.length() <= 0) {
            var22 = null;
         }

         this.typeKey = var22;
         if (var30.length() != 0) {
            this.typeName = var30;
         } else {
            this.typeName = var1.getName();
         }

         String[] var31 = var7.orders();
         String[] var23 = var31;
         if (var31.length == 0) {
            var23 = null;
         }

         this.orders = var23;
      } else {
         this.typeName = var1.getName();
         this.typeKey = null;
         this.orders = null;
      }

      FieldInfo[] var33 = new FieldInfo[var8.size()];
      this.fields = var33;
      var8.toArray(var33);
      FieldInfo[] var32 = new FieldInfo[var33.length];
      String[] var24 = this.orders;
      boolean var12 = false;
      if (var24 != null) {
         LinkedHashMap var25 = new LinkedHashMap(var8.size());

         for (FieldInfo var35 : var33) {
            var25.put(var35.name, var35);
         }

         String[] var36 = this.orders;
         int var13 = var36.length;
         int var11 = 0;
         int var37 = 0;

         while (var11 < var13) {
            String var15 = var36[var11];
            FieldInfo var34 = (FieldInfo)var25.get(var15);
            int var41 = var37;
            if (var34 != null) {
               var32[var37] = var34;
               var25.remove(var15);
               var41 = var37 + 1;
            }

            var11++;
            var37 = var41;
         }

         for (Iterator var26 = var25.values().iterator(); var26.hasNext(); var37++) {
            var32[var37] = (FieldInfo)var26.next();
         }
      } else {
         System.arraycopy(var33, 0, var32, 0, var33.length);
         Arrays.sort((Object[])var32);
      }

      FieldInfo[] var27 = var32;
      if (Arrays.equals((Object[])this.fields, (Object[])var32)) {
         var27 = this.fields;
      }

      this.sortedFields = var27;
      if (var3 != null) {
         this.defaultConstructorParameterSize = var3.getParameterTypes().length;
      } else if (var5 != null) {
         this.defaultConstructorParameterSize = var5.getParameterTypes().length;
      } else {
         this.defaultConstructorParameterSize = 0;
      }

      if (var4 != null) {
         this.creatorConstructorParameterTypes = var4.getParameterTypes();
         boolean var14 = TypeUtils.isKotlin(var1);
         this.kotlin = var14;
         if (var14) {
            this.creatorConstructorParameters = TypeUtils.getKoltinConstructorParameters(var1);

            label189:
            try {
               this.kotlinDefaultConstructor = var1.getConstructor();
            } finally {
               break label189;
            }

            Annotation[][] var28 = TypeUtils.getParameterAnnotations(var4);

            for (int var38 = 0; var38 < this.creatorConstructorParameters.length && var38 < var28.length; var38++) {
               Annotation[] var18 = var28[var38];
               int var43 = var18.length;
               int var42 = 0;

               while (true) {
                  if (var42 >= var43) {
                     var19 = null;
                     break;
                  }

                  Annotation var29 = var18[var42];
                  if (var29 instanceof JSONField) {
                     var19 = (JSONField)var29;
                     break;
                  }

                  var42++;
               }

               if (var19 != null) {
                  String var20 = var19.name();
                  if (var20.length() > 0) {
                     this.creatorConstructorParameters[var38] = var20;
                  }
               }
            }
         } else {
            boolean var40;
            if (this.creatorConstructorParameterTypes.length != this.fields.length) {
               var40 = var12;
            } else {
               var40 = 0;

               while (true) {
                  Type[] var21 = this.creatorConstructorParameterTypes;
                  if (var40 >= var21.length) {
                     var40 = 1;
                     break;
                  }

                  if (var21[var40] != this.fields[var40].fieldClass) {
                     var40 = var12;
                     break;
                  }

                  var40++;
               }
            }

            if (!var40) {
               this.creatorConstructorParameters = ASMUtils.lookupParameterNames(var4);
            }
         }
      }
   }

   static boolean add(List<FieldInfo> var0, FieldInfo var1) {
      for (int var2 = var0.size() - 1; var2 >= 0; var2--) {
         FieldInfo var3 = (FieldInfo)var0.get(var2);
         if (var3.name.equals(var1.name) && (!var3.getOnly || var1.getOnly)) {
            if (var3.fieldClass.isAssignableFrom(var1.fieldClass)) {
               var0.set(var2, var1);
               return true;
            } else if (var3.compareTo(var1) < 0) {
               var0.set(var2, var1);
               return true;
            } else {
               return false;
            }
         }
      }

      var0.add(var1);
      return true;
   }

   public static JavaBeanInfo build(Class<?> var0, Type var1, PropertyNamingStrategy var2) {
      return build(var0, var1, var2, false, TypeUtils.compatibleWithJavaBean, false);
   }

   public static JavaBeanInfo build(Class<?> var0, Type var1, PropertyNamingStrategy var2, boolean var3, boolean var4) {
      return build(var0, var1, var2, var3, var4, false);
   }

   public static JavaBeanInfo build(Class<?> var0, Type var1, PropertyNamingStrategy var2, boolean var3, boolean var4, boolean var5) {
      JSONType var21 = TypeUtils.getAnnotation(var0, JSONType.class);
      if (var21 != null) {
         PropertyNamingStrategy var13 = var21.naming();
         if (var13 != null && var13 != PropertyNamingStrategy.CamelCase) {
            var2 = var13;
         }
      }

      Class var22 = getBuilderClass(var0, var21);
      Field[] var23 = var0.getDeclaredFields();
      Method[] var85 = var0.getMethods();
      Map var30 = buildGenericInfo(var0);
      var4 = TypeUtils.isKotlin(var0);
      Constructor[] var31 = var0.getDeclaredConstructors();
      Constructor var27;
      if (var4 && var31.length != 1) {
         var27 = null;
      } else {
         Constructor var14;
         if (var22 == null) {
            var14 = getDefaultConstructor(var0, var31);
         } else {
            var14 = getDefaultConstructor(var22, var22.getDeclaredConstructors());
         }

         var27 = var14;
      }

      Method var28 = null;
      Object var29 = null;
      Object var16 = null;
      JSONField var26 = null;
      ArrayList var115 = new ArrayList();
      if (var3) {
         for (Class var114 = var0; var114 != null; var114 = var114.getSuperclass()) {
            computeFields(var0, var1, var2, var115, var114.getDeclaredFields());
         }

         if (var27 != null) {
            TypeUtils.setAccessible(var27);
         }

         return new JavaBeanInfo(var0, var22, var27, null, null, null, var21, var115);
      } else {
         boolean var7;
         if (!var0.isInterface() && !Modifier.isAbstract(var0.getModifiers())) {
            var7 = 0;
         } else {
            var7 = 1;
         }

         Constructor var17;
         Method[] var41;
         PropertyNamingStrategy var86;
         Method var131;
         if ((var27 != null || var22 != null) && !var7) {
            var41 = var85;
            var17 = null;
            var86 = var2;
            var131 = (Method)var16;
            var16 = var115;
         } else {
            label742: {
               Type var15 = JSON.getMixInAnnotations(var0);
               if (var15 instanceof Class) {
                  Constructor var129 = getCreatorConstructor(((Class)var15).getConstructors());
                  if (var129 != null) {
                     try {
                        var130 = var0.getConstructor(var129.getParameterTypes());
                        break label742;
                     } catch (NoSuchMethodException var37) {
                     }
                  }
               }

               var130 = null;
            }

            var17 = var130;
            if (var130 == null) {
               var17 = getCreatorConstructor(var31);
            }

            if (var17 != null && !var7) {
               TypeUtils.setAccessible(var17);
               Class[] var184 = var17.getParameterTypes();
               ArrayList var161 = var115;
               Method[] var145 = var85;
               PropertyNamingStrategy var152 = var2;
               if (var184.length > 0) {
                  Annotation[][] var176 = TypeUtils.getParameterAnnotations(var17);
                  var145 = null;
                  var7 = 0;
                  PropertyNamingStrategy var135 = var2;
                  var16 = var85;
                  String[] var50 = var145;

                  while (true) {
                     var161 = var115;
                     var145 = (Method[])var16;
                     var152 = var135;
                     if (var7 >= var184.length) {
                        break;
                     }

                     var161 = var115;
                     var145 = (Method[])var16;
                     var152 = var135;
                     if (var7 >= var176.length) {
                        break;
                     }

                     Annotation[] var93 = var176[var7];
                     int var76 = var93.length;
                     int var68 = 0;

                     while (true) {
                        if (var68 >= var76) {
                           var94 = null;
                           break;
                        }

                        Annotation var147 = var93[var68];
                        if (var147 instanceof JSONField) {
                           var94 = (JSONField)var147;
                           break;
                        }

                        var68++;
                     }

                     Class var202 = var184[var7];
                     Type var203 = var17.getGenericParameterTypes()[var7];
                     int var81;
                     Field var148;
                     String var153;
                     if (var94 != null) {
                        var148 = TypeUtils.getField(var0, var94.name(), var23);
                        var76 = var94.ordinal();
                        var81 = SerializerFeature.of(var94.serialzeFeatures());
                        var68 = Feature.of(var94.parseFeatures());
                        var153 = var94.name();
                     } else {
                        var148 = null;
                        var153 = null;
                        var76 = 0;
                        var81 = 0;
                        var68 = 0;
                     }

                     label773: {
                        if (var153 != null) {
                           var95 = var50;
                           var162 = var153;
                           if (var153.length() != 0) {
                              break label773;
                           }
                        }

                        var95 = var50;
                        if (var50 == null) {
                           var95 = ASMUtils.lookupParameterNames(var17);
                        }

                        var162 = var95[var7];
                     }

                     label674: {
                        if (var148 == null) {
                           var50 = var95;
                           if (var95 == null) {
                              if (var4) {
                                 var50 = TypeUtils.getKoltinConstructorParameters(var0);
                              } else {
                                 var50 = ASMUtils.lookupParameterNames(var17);
                              }
                           }

                           var95 = var50;
                           if (var50.length > var7) {
                              var96 = TypeUtils.getField(var0, var50[var7], var23);
                              break label674;
                           }
                        }

                        var50 = var95;
                        var96 = var148;
                     }

                     add(var115, new FieldInfo(var162, var0, var202, var203, var96, var76, var81, var68));
                     var7++;
                  }
               }

               var16 = var161;
               var86 = var152;
               var41 = var145;
               var131 = var26;
            } else {
               ArrayList var18 = var115;
               Method var24 = getFactoryMethod(var0, var85, var5);
               if (var24 != null) {
                  TypeUtils.setAccessible(var24);
                  Class[] var116 = var24.getParameterTypes();
                  var41 = var85;
                  var16 = var115;
                  var131 = var24;
                  var86 = var2;
                  if (var116.length > 0) {
                     var16 = TypeUtils.getParameterAnnotations(var24);
                     String[] var38 = null;
                     var7 = 0;

                     while (var7 < var116.length) {
                        Annotation[] var42 = (Annotation[])((Object[])var16)[var7];
                        int var9 = var42.length;
                        int var8 = 0;

                        while (true) {
                           if (var8 >= var9) {
                              var43 = null;
                              break;
                           }

                           Annotation var87 = var42[var8];
                           if (var87 instanceof JSONField) {
                              var43 = (JSONField)var87;
                              break;
                           }

                           var8++;
                        }

                        if (var43 == null && (!var5 || !TypeUtils.isJacksonCreator(var24))) {
                           throw new JSONException("illegal json creator");
                        }

                        int var10;
                        String var88;
                        if (var43 != null) {
                           var88 = var43.name();
                           var9 = var43.ordinal();
                           var10 = SerializerFeature.of(var43.serialzeFeatures());
                           var8 = Feature.of(var43.parseFeatures());
                        } else {
                           var88 = null;
                           var9 = 0;
                           var10 = 0;
                           var8 = 0;
                        }

                        label777: {
                           if (var88 != null) {
                              var44 = var38;
                              var132 = var88;
                              if (var88.length() != 0) {
                                 break label777;
                              }
                           }

                           var44 = var38;
                           if (var38 == null) {
                              var44 = ASMUtils.lookupParameterNames(var24);
                           }

                           var132 = var44[var7];
                        }

                        add(
                           var18,
                           new FieldInfo(
                              var132, var0, var116[var7], var24.getGenericParameterTypes()[var7], TypeUtils.getField(var0, var132, var23), var9, var10, var8
                           )
                        );
                        var7++;
                        var38 = var44;
                     }

                     return new JavaBeanInfo(var0, var22, null, null, var24, null, var21, var18);
                  }
               } else {
                  var41 = var85;
                  var16 = var115;
                  var131 = var24;
                  var86 = var2;
                  if (!var7) {
                     String var25 = var0.getName();
                     String[] var46;
                     Constructor var117;
                     if (var4 && var31.length > 0) {
                        var46 = TypeUtils.getKoltinConstructorParameters(var0);
                        var117 = TypeUtils.getKotlinConstructor(var31, var46);
                        TypeUtils.setAccessible(var117);
                     } else {
                        int var74 = var31.length;
                        String[] var89 = null;
                        var7 = 0;
                        var117 = var17;

                        while (true) {
                           if (var7 >= var74) {
                              var46 = var89;
                              break;
                           }

                           label720: {
                              label719: {
                                 var45 = var31[var7];
                                 Class[] var142 = var45.getParameterTypes();
                                 if (var25.equals("org.springframework.security.web.authentication.WebAuthenticationDetails")) {
                                    if (var142.length == 2 && var142[0] == String.class && var142[1] == String.class) {
                                       var45.setAccessible(true);
                                       var90 = ASMUtils.lookupParameterNames(var45);
                                       break label720;
                                    }
                                 } else {
                                    if (!var25.equals("org.springframework.security.web.authentication.preauth.PreAuthenticatedAuthenticationToken")) {
                                       if (var25.equals("org.springframework.security.core.authority.SimpleGrantedAuthority")) {
                                          var16 = var89;
                                          var133 = var117;
                                          if (var142.length == 1) {
                                             var16 = var89;
                                             var133 = var117;
                                             if (var142[0] == String.class) {
                                                String[] var91 = new String[]{"authority"};
                                                var117 = var45;
                                                var46 = var91;
                                                break;
                                             }
                                          }
                                       } else {
                                          boolean var65;
                                          if ((var45.getModifiers() & 1) != 0) {
                                             var65 = true;
                                          } else {
                                             var65 = false;
                                          }

                                          if (!var65) {
                                             var16 = var89;
                                             var133 = var117;
                                          } else {
                                             String[] var143 = ASMUtils.lookupParameterNames(var45);
                                             var16 = var89;
                                             var133 = var117;
                                             if (var143 != null) {
                                                if (var143.length == 0) {
                                                   var16 = var89;
                                                   var133 = var117;
                                                } else if (var117 != null && var89 != null && var143.length <= var89.length) {
                                                   var16 = var89;
                                                   var133 = var117;
                                                } else {
                                                   var16 = var143;
                                                   var133 = var45;
                                                }
                                             }
                                          }
                                       }
                                       break label719;
                                    }

                                    if (var142.length == 3 && var142[0] == Object.class && var142[1] == Object.class && var142[2] == Collection.class) {
                                       var45.setAccessible(true);
                                       var90 = new String[]{"principal", "credentials", "authorities"};
                                       break label720;
                                    }
                                 }

                                 var16 = var89;
                                 var133 = var117;
                              }

                              var7++;
                              var89 = (String[])var16;
                              var117 = var133;
                              continue;
                           }

                           var117 = var45;
                           var46 = var90;
                           break;
                        }
                     }

                     Class[] var92;
                     if (var46 != null) {
                        var92 = var117.getParameterTypes();
                     } else {
                        var92 = null;
                     }

                     if (var46 == null || var92.length != var46.length) {
                        StringBuilder var39 = new StringBuilder();
                        var39.append("default constructor not found. ");
                        var39.append(var0);
                        throw new JSONException(var39.toString());
                     }

                     Annotation[][] var201 = TypeUtils.getParameterAnnotations(var117);
                     int var80 = 0;
                     String var134 = var25;

                     for (String[] var140 = var46; var80 < var92.length; var80++) {
                        Annotation[] var182 = var201[var80];
                        String var144 = var140[var80];
                        int var66 = var182.length;
                        var7 = 0;

                        while (true) {
                           if (var7 >= var66) {
                              var48 = null;
                              break;
                           }

                           Annotation var47 = var182[var7];
                           if (var47 instanceof JSONField) {
                              var48 = (JSONField)var47;
                              break;
                           }

                           var7++;
                        }

                        Class var32 = var92[var80];
                        Type var33 = var117.getGenericParameterTypes()[var80];
                        Field var34 = TypeUtils.getField(var0, var144, var23);
                        JSONField var183 = var48;
                        if (var34 != null) {
                           var183 = var48;
                           if (var48 == null) {
                              var183 = TypeUtils.getAnnotation(var34, JSONField.class);
                           }
                        }

                        String var49;
                        int var75;
                        if (var183 == null) {
                           if ("org.springframework.security.core.userdetails.User".equals(var134) && "password".equals(var144)) {
                              var75 = Feature.InitStringFieldAsEmpty.mask;
                              var7 = 0;
                              var66 = 0;
                              var49 = var144;
                           } else {
                              var7 = 0;
                              var66 = 0;
                              var75 = 0;
                              var49 = var144;
                           }
                        } else {
                           var26 = var183.name();
                           var49 = var144;
                           if (var26.length() != 0) {
                              var49 = (String)var26;
                           }

                           var7 = var183.ordinal();
                           var66 = SerializerFeature.of(var183.serialzeFeatures());
                           var75 = Feature.of(var183.parseFeatures());
                        }

                        add(var18, new FieldInfo(var49, var0, var32, var33, var34, var7, var66, var75));
                     }

                     var41 = var85;
                     var16 = var18;
                     var131 = var24;
                     var17 = var117;
                     var86 = var2;
                     if (!var4) {
                        var41 = var85;
                        var16 = var18;
                        var131 = var24;
                        var17 = var117;
                        var86 = var2;
                        if (!var0.getName().equals("javax.servlet.http.Cookie")) {
                           return new JavaBeanInfo(var0, var22, null, var117, null, null, var21, var18);
                        }
                     }
                  }
               }
            }
         }

         if (var27 != null) {
            TypeUtils.setAccessible(var27);
         }

         Method[] var154;
         JSONType var163;
         label629: {
            String var185 = "set";
            Method[] var169;
            PropertyNamingStrategy var179;
            if (var22 != null) {
               JSONPOJOBuilder var118 = TypeUtils.getAnnotation(var22, JSONPOJOBuilder.class);
               String var119;
               if (var118 != null) {
                  var119 = var118.withPrefix();
               } else {
                  var119 = null;
               }

               String var149 = var119;
               if (var119 == null) {
                  var149 = "with";
               }

               var26 = var22.getMethods();
               var7 = ((Object[])var26).length;
               int var70 = 0;
               var120 = var86;
               var163 = var21;
               var154 = var41;
               Class var150 = var22;
               var164 = var23;
               var51 = var185;
               String var97 = var149;

               for (Method[] var174 = (Method[])var26; var70 < var7; var70++) {
                  Method var186 = var174[var70];
                  if (!Modifier.isStatic(var186.getModifiers()) && var186.getReturnType().equals(var150)) {
                     JSONField var166 = TypeUtils.getAnnotation(var186, JSONField.class);
                     JSONField var178 = var166;
                     if (var166 == null) {
                        var178 = TypeUtils.getSuperMethodAnnotation(var0, var186);
                     }

                     int var11;
                     int var78;
                     int var82;
                     if (var178 != null) {
                        if (!var178.deserialize()) {
                           continue;
                        }

                        var82 = var178.ordinal();
                        var11 = SerializerFeature.of(var178.serialzeFeatures());
                        var78 = Feature.of(var178.parseFeatures());
                        if (var178.name().length() != 0) {
                           add((List<FieldInfo>)var16, new FieldInfo(var178.name(), var186, null, var0, var1, var82, var11, var78, var178, null, null, var30));
                           continue;
                        }
                     } else {
                        var82 = 0;
                        var11 = 0;
                        var78 = 0;
                     }

                     String var167 = var186.getName();
                     StringBuilder var168;
                     if (var167.startsWith(var51) && var167.length() > 3) {
                        var168 = new StringBuilder(var167.substring(3));
                     } else if (var97.length() == 0) {
                        var168 = new StringBuilder(var167);
                     } else {
                        if (!var167.startsWith(var97) || var167.length() <= var97.length()) {
                           continue;
                        }

                        var168 = new StringBuilder(var167.substring(var97.length()));
                     }

                     char var6 = var168.charAt(0);
                     if (var97.length() == 0 || Character.isUpperCase(var6)) {
                        var168.setCharAt(0, Character.toLowerCase(var6));
                        var26 = var168.toString();
                        add((List<FieldInfo>)var16, new FieldInfo((String)var26, var186, null, var0, var1, var82, var11, var78, var178, null, null, var30));
                     }
                  }
               }

               var98 = var150;
               var169 = var41;
               var26 = var21;
               var23 = var23;
               var179 = var86;
               var185 = var51;
               if (var150 != null) {
                  JSONPOJOBuilder var99 = TypeUtils.getAnnotation(var150, JSONPOJOBuilder.class);
                  String var100;
                  if (var99 != null) {
                     var100 = var99.buildMethod();
                  } else {
                     var100 = null;
                  }

                  label586: {
                     if (var100 != null) {
                        var170 = var100;
                        if (var100.length() != 0) {
                           break label586;
                        }
                     }

                     var170 = "build";
                  }

                  try {
                     var85 = var150.getMethod(var170);
                  } catch (SecurityException | NoSuchMethodException var36) {
                     var85 = (Method[])var29;
                  }

                  Method var171 = var85;
                  if (var85 == null) {
                     try {
                        var171 = var150.getMethod("create");
                     } catch (SecurityException | NoSuchMethodException var35) {
                        var171 = var85;
                     }
                  }

                  if (var171 == null) {
                     throw new JSONException("buildMethod not found.");
                  }

                  TypeUtils.setAccessible(var171);
                  var98 = var150;
                  var175 = var171;
                  break label629;
               }
            } else {
               var185 = "set";
               var179 = var86;
               var26 = var21;
               var169 = var41;
               var98 = var22;
            }

            var51 = var185;
            var120 = var179;
            var164 = var23;
            var163 = (JSONType)var26;
            var175 = var28;
            var154 = var169;
         }

         int var83 = var154.length;
         int var84 = 0;
         String var172 = var51;
         PropertyNamingStrategy var151 = var120;
         Field[] var52 = var164;
         Method[] var180 = var154;
         Class var165 = var98;

         while (true) {
            String var102 = "get";
            if (var84 >= var83) {
               var4 = true;
               Field[] var127 = var0.getFields();
               Type var160 = var1;
               computeFields(var0, var1, var151, (List<FieldInfo>)var16, var127);
               Method[] var173 = var0.getMethods();
               var7 = var173.length;
               int var72 = 0;

               for (String var181 = var102; var72 < var7; var72++) {
                  var28 = var173[var72];
                  String var112 = var28.getName();
                  if (var112.length() >= 4
                     && !Modifier.isStatic(var28.getModifiers())
                     && var165 == null
                     && var112.startsWith(var181)
                     && Character.isUpperCase(var112.charAt(3))
                     && var28.getParameterTypes().length == 0
                     && (
                        Collection.class.isAssignableFrom(var28.getReturnType())
                           || Map.class.isAssignableFrom(var28.getReturnType())
                           || AtomicBoolean.class == var28.getReturnType()
                           || AtomicInteger.class == var28.getReturnType()
                           || AtomicLong.class == var28.getReturnType()
                     )) {
                     var26 = TypeUtils.getAnnotation(var28, JSONField.class);
                     if (var26 == null || !var26.deserialize()) {
                        Field var113;
                        String var128;
                        if (var26 != null && var26.name().length() > 0) {
                           var128 = var26.name();
                           var113 = null;
                        } else {
                           label819: {
                              var128 = TypeUtils.getPropertyNameByMethodName(var112);
                              var113 = TypeUtils.getField(var0, var128, var52);
                              if (var113 != null) {
                                 JSONField var189 = TypeUtils.getAnnotation(var113, JSONField.class);
                                 if (var189 != null && !var189.deserialize()) {
                                    continue;
                                 }

                                 if (Collection.class.isAssignableFrom(var28.getReturnType()) || Map.class.isAssignableFrom(var28.getReturnType())) {
                                    break label819;
                                 }
                              }

                              var113 = null;
                           }
                        }

                        String var190 = var128;
                        if (var151 != null) {
                           var190 = var151.translate(var128);
                        }

                        if (getField((List<FieldInfo>)var16, var190) == null) {
                           add((List<FieldInfo>)var16, new FieldInfo(var190, var28, var113, var0, var1, 0, 0, 0, var26, null, null, var30));
                        }
                     }
                  }
               }

               if (var16.size() == 0) {
                  if (TypeUtils.isXmlField(var0)) {
                     var3 = var4;
                  }

                  if (var3) {
                     for (Class var40 = var0; var40 != null; var40 = var40.getSuperclass()) {
                        computeFields(var0, var160, var151, (List<FieldInfo>)var16, var52);
                     }
                  }
               }

               return new JavaBeanInfo(var0, var165, var27, var17, var131, var175, var163, (List<FieldInfo>)var16);
            }

            var28 = var180[var84];
            var7 = 0;
            int var71 = 0;
            int var79 = 0;
            String var155 = var28.getName();
            if (!Modifier.isStatic(var28.getModifiers())) {
               Class var103 = var28.getReturnType();
               if ((var103.equals(void.class) || var103.equals(var28.getDeclaringClass())) && var28.getDeclaringClass() != Object.class) {
                  var29 = var28.getParameterTypes();
                  if (((Object[])var29).length != 0 && ((Object[])var29).length <= 2) {
                     JSONField var104 = TypeUtils.getAnnotation(var28, JSONField.class);
                     if (var104 != null && ((Object[])var29).length == 2 && ((Object[])var29)[0] == String.class && ((Object[])var29)[1] == Object.class) {
                        add((List<FieldInfo>)var16, new FieldInfo("", var28, null, var0, var1, 0, 0, 0, var104, null, null, var30));
                     } else if (((Object[])var29).length == 1) {
                        JSONField var188 = var104;
                        if (var104 == null) {
                           var188 = TypeUtils.getSuperMethodAnnotation(var0, var28);
                        }

                        label571:
                        if (var188 != null || var155.length() >= 4) {
                           if (var188 != null) {
                              if (!var188.deserialize()) {
                                 break label571;
                              }

                              var7 = var188.ordinal();
                              var71 = SerializerFeature.of(var188.serialzeFeatures());
                              var79 = Feature.of(var188.parseFeatures());
                              if (var188.name().length() != 0) {
                                 add(
                                    (List<FieldInfo>)var16,
                                    new FieldInfo(var188.name(), var28, null, var0, var1, var7, var71, var79, var188, null, null, var30)
                                 );
                                 break label571;
                              }
                           }

                           label568:
                           if ((var188 != null || var155.startsWith(var172)) && var165 == null) {
                              char var55 = var155.charAt(3);
                              ArrayList var105;
                              if (var4) {
                                 var115 = new ArrayList();
                                 int var12 = 0;

                                 while (true) {
                                    var105 = var115;
                                    if (var12 >= var180.length) {
                                       break;
                                    }

                                    if (var180[var12].getName().startsWith("get")) {
                                       var115.add(var180[var12].getName());
                                    }

                                    var12++;
                                 }
                              } else {
                                 var105 = null;
                              }

                              label826: {
                                 String var107;
                                 if (!Character.isUpperCase(var55) && var55 <= 512) {
                                    if (var55 == '_') {
                                       if (var4) {
                                          StringBuilder var124 = new StringBuilder();
                                          var124.append("g");
                                          var124.append(var155.substring(1));
                                          if (var105.contains(var124.toString())) {
                                             var123 = var155.substring(3);
                                          } else {
                                             StringBuilder var109 = new StringBuilder();
                                             var109.append("is");
                                             var109.append(var155.substring(3));
                                             var123 = var109.toString();
                                          }

                                          var108 = TypeUtils.getField(var0, var123, var52);
                                       } else {
                                          String var195 = var155.substring(4);
                                          Field var125 = TypeUtils.getField(var0, var195, var52);
                                          var108 = var125;
                                          if (var125 == null) {
                                             var123 = var155.substring(3);
                                             Field var158 = TypeUtils.getField(var0, var123, var52);
                                             var108 = var158;
                                             if (var158 != null) {
                                                break label826;
                                             }

                                             var108 = var158;
                                          }

                                          var123 = var195;
                                       }
                                       break label826;
                                    }

                                    if (var55 == 'f') {
                                       var107 = var155.substring(3);
                                    } else {
                                       if (var155.length() < 5 || !Character.isUpperCase(var155.charAt(4))) {
                                          var123 = var155.substring(3);
                                          Field var157 = TypeUtils.getField(var0, var123, var52);
                                          var108 = var157;
                                          if (var157 == null) {
                                             break label568;
                                          }
                                          break label826;
                                       }

                                       var107 = TypeUtils.decapitalize(var155.substring(3));
                                    }
                                 } else if (var4) {
                                    StringBuilder var106 = new StringBuilder();
                                    var106.append("g");
                                    var106.append(var155.substring(1));
                                    var107 = TypeUtils.getPropertyNameByMethodName(var106.toString());
                                 } else if (TypeUtils.compatibleWithJavaBean) {
                                    var107 = TypeUtils.decapitalize(var155.substring(3));
                                 } else {
                                    var107 = TypeUtils.getPropertyNameByMethodName(var155);
                                 }

                                 var154 = null;
                                 var123 = var107;
                                 var108 = var154;
                              }

                              Field var159 = var108;
                              if (var108 == null) {
                                 var159 = TypeUtils.getField(var0, var123, var52);
                              }

                              if (var159 == null && ((Object[])var29)[0] == boolean.class) {
                                 StringBuilder var110 = new StringBuilder();
                                 var110.append("is");
                                 var110.append(Character.toUpperCase(var123.charAt(0)));
                                 var110.append(var123.substring(1));
                                 var159 = TypeUtils.getField(var0, var110.toString(), var52);
                              }

                              JSONField var111;
                              if (var159 != null) {
                                 var111 = TypeUtils.getAnnotation(var159, JSONField.class);
                                 if (var111 != null) {
                                    if (!var111.deserialize()) {
                                       break label568;
                                    }

                                    var7 = var111.ordinal();
                                    var71 = SerializerFeature.of(var111.serialzeFeatures());
                                    var79 = Feature.of(var111.parseFeatures());
                                    if (var111.name().length() != 0) {
                                       String var126 = var111.name();
                                       add(
                                          (List<FieldInfo>)var16,
                                          new FieldInfo(var126, var28, var159, var0, var1, var7, var71, var79, var188, var111, null, var30)
                                       );
                                       break label568;
                                    }
                                 }
                              } else {
                                 var111 = null;
                              }

                              String var196 = var123;
                              if (var151 != null) {
                                 var196 = var151.translate(var123);
                              }

                              add((List<FieldInfo>)var16, new FieldInfo(var196, var28, var159, var0, var1, var7, var71, var79, var188, var111, null, var30));
                           }
                        }
                     }
                  }
               }
            }

            var84++;
         }
      }
   }

   private static Map<TypeVariable, Type> buildGenericInfo(Class<?> var0) {
      Class var4 = var0.getSuperclass();
      HashMap var2 = null;
      Class var3 = var4;
      if (var4 == null) {
         return null;
      } else {
         while (true) {
            Class var5 = var0;
            var0 = var3;
            if (var3 == null || var3 == Object.class) {
               return var2;
            }

            HashMap var9 = var2;
            if (var5.getGenericSuperclass() instanceof ParameterizedType) {
               Type[] var10 = ((ParameterizedType)var5.getGenericSuperclass()).getActualTypeArguments();
               TypeVariable[] var6 = var3.getTypeParameters();
               int var1 = 0;

               while (true) {
                  var9 = var2;
                  if (var1 >= var10.length) {
                     break;
                  }

                  HashMap var8 = var2;
                  if (var2 == null) {
                     var8 = new HashMap();
                  }

                  if (var8.containsKey(var10[var1])) {
                     Type var7 = (Type)var8.get(var10[var1]);
                     var8.put(var6[var1], var7);
                  } else {
                     var8.put(var6[var1], var10[var1]);
                  }

                  var1++;
                  var2 = var8;
               }
            }

            var3 = var3.getSuperclass();
            var2 = var9;
         }
      }
   }

   private static void computeFields(Class<?> var0, Type var1, PropertyNamingStrategy var2, List<FieldInfo> var3, Field[] var4) {
      Map var13 = buildGenericInfo(var0);

      for (Field var12 : var4) {
         int var7 = var12.getModifiers();
         if ((var7 & 8) == 0) {
            int var8 = 1;
            if ((var7 & 16) != 0) {
               Class var10 = var12.getType();
               boolean var15;
               if (!Map.class.isAssignableFrom(var10)
                  && !Collection.class.isAssignableFrom(var10)
                  && !AtomicLong.class.equals(var10)
                  && !AtomicInteger.class.equals(var10)
                  && !AtomicBoolean.class.equals(var10)) {
                  var15 = false;
               } else {
                  var15 = true;
               }

               if (!var15) {
                  continue;
               }
            }

            Iterator var19 = var3.iterator();

            while (true) {
               if (var19.hasNext()) {
                  if (!((FieldInfo)var19.next()).name.equals(var12.getName())) {
                     continue;
                  }

                  var16 = (boolean)var8;
                  break;
               }

               var16 = false;
               break;
            }

            if (!var16) {
               String var20 = var12.getName();
               JSONField var14 = TypeUtils.getAnnotation(var12, JSONField.class);
               int var9;
               if (var14 != null) {
                  if (!var14.deserialize()) {
                     continue;
                  }

                  var7 = var14.ordinal();
                  var8 = SerializerFeature.of(var14.serialzeFeatures());
                  var9 = Feature.of(var14.parseFeatures());
                  if (var14.name().length() != 0) {
                     var20 = var14.name();
                  }
               } else {
                  var7 = 0;
                  var8 = 0;
                  var9 = 0;
               }

               String var11 = var20;
               if (var2 != null) {
                  var11 = var2.translate(var20);
               }

               add(var3, new FieldInfo(var11, null, var12, var0, var1, var7, var8, var9, null, var14, null, var13));
            }
         }
      }
   }

   public static Class<?> getBuilderClass(JSONType var0) {
      return getBuilderClass(null, var0);
   }

   public static Class<?> getBuilderClass(Class<?> var0, JSONType var1) {
      if (var0 != null && var0.getName().equals("org.springframework.security.web.savedrequest.DefaultSavedRequest")) {
         return TypeUtils.loadClass("org.springframework.security.web.savedrequest.DefaultSavedRequest$Builder");
      } else if (var1 == null) {
         return null;
      } else {
         var0 = var1.builder();
         return var0 == Void.class ? null : var0;
      }
   }

   public static Constructor<?> getCreatorConstructor(Constructor[] var0) {
      int var2 = var0.length;
      Constructor var8 = null;
      int var1 = 0;

      while (var1 < var2) {
         Constructor var10 = var0[var1];
         Constructor var9 = var8;
         if (var10.getAnnotation(JSONCreator.class) != null) {
            if (var8 != null) {
               throw new JSONException("multi-JSONCreator");
            }

            var9 = var10;
         }

         var1++;
         var8 = var9;
      }

      if (var8 != null) {
         return var8;
      } else {
         int var5 = var0.length;
         var1 = 0;

         while (var1 < var5) {
            Constructor var18 = var0[var1];
            Annotation[][] var16 = TypeUtils.getParameterAnnotations(var18);
            Constructor var17;
            if (var16.length == 0) {
               var17 = var8;
            } else {
               int var6 = var16.length;
               var2 = 0;

               int var3;
               while (true) {
                  var3 = 1;
                  boolean var4 = true;
                  if (var2 >= var6) {
                     break;
                  }

                  Annotation[] var11 = var16[var2];
                  int var7 = var11.length;
                  var3 = 0;

                  while (true) {
                     if (var3 >= var7) {
                        var15 = false;
                        break;
                     }

                     if (var11[var3] instanceof JSONField) {
                        var15 = var4;
                        break;
                     }

                     var3++;
                  }

                  if (!var15) {
                     var3 = 0;
                     break;
                  }

                  var2++;
               }

               var17 = var8;
               if (var3) {
                  if (var8 != null) {
                     throw new JSONException("multi-JSONCreator");
                  }

                  var17 = var18;
               }
            }

            var1++;
            var8 = var17;
         }

         return var8;
      }
   }

   static Constructor<?> getDefaultConstructor(Class<?> var0, Constructor<?>[] var1) {
      boolean var4 = Modifier.isAbstract(var0.getModifiers());
      Constructor var6 = null;
      if (var4) {
         return null;
      } else {
         int var3 = var1.length;
         int var2 = 0;

         Constructor var5;
         while (true) {
            var5 = var6;
            if (var2 >= var3) {
               break;
            }

            var5 = var1[var2];
            if (var5.getParameterTypes().length == 0) {
               break;
            }

            var2++;
         }

         var6 = var5;
         if (var5 == null) {
            var6 = var5;
            if (var0.isMemberClass()) {
               var6 = var5;
               if (!Modifier.isStatic(var0.getModifiers())) {
                  var3 = var1.length;
                  var2 = 0;

                  while (true) {
                     var6 = var5;
                     if (var2 >= var3) {
                        break;
                     }

                     var6 = var1[var2];
                     Class[] var7 = var6.getParameterTypes();
                     if (var7.length == 1 && var7[0].equals(var0.getDeclaringClass())) {
                        break;
                     }

                     var2++;
                  }
               }
            }
         }

         return var6;
      }
   }

   private static Method getFactoryMethod(Class<?> var0, Method[] var1, boolean var2) {
      int var5 = var1.length;
      byte var4 = 0;
      Method var6 = null;
      int var3 = 0;

      while (var3 < var5) {
         Method var8 = var1[var3];
         Method var7;
         if (!Modifier.isStatic(var8.getModifiers())) {
            var7 = var6;
         } else if (!var0.isAssignableFrom(var8.getReturnType())) {
            var7 = var6;
         } else {
            var7 = var6;
            if (TypeUtils.getAnnotation(var8, JSONCreator.class) != null) {
               if (var6 != null) {
                  throw new JSONException("multi-JSONCreator");
               }

               var7 = var8;
            }
         }

         var3++;
         var6 = var7;
      }

      Method var9 = var6;
      if (var6 == null) {
         var9 = var6;
         if (var2) {
            var5 = var1.length;
            var3 = var4;

            while (true) {
               var9 = var6;
               if (var3 >= var5) {
                  break;
               }

               var9 = var1[var3];
               if (TypeUtils.isJacksonCreator(var9)) {
                  break;
               }

               var3++;
            }
         }
      }

      return var9;
   }

   private static FieldInfo getField(List<FieldInfo> var0, String var1) {
      for (FieldInfo var3 : var0) {
         if (var3.name.equals(var1)) {
            return var3;
         }

         Field var2 = var3.field;
         if (var2 != null && var3.getAnnotation() != null && var2.getName().equals(var1)) {
            return var3;
         }
      }

      return null;
   }
}
