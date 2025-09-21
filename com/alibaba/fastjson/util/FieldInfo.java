package com.alibaba.fastjson.util;

import com.alibaba.fastjson.TypeReference;
import com.alibaba.fastjson.annotation.JSONField;
import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.Map;

public class FieldInfo implements Comparable<FieldInfo> {
   public final String[] alternateNames;
   public final Class<?> declaringClass;
   public final Field field;
   public final boolean fieldAccess;
   private final JSONField fieldAnnotation;
   public final Class<?> fieldClass;
   public final boolean fieldTransient;
   public final Type fieldType;
   public final String format;
   public final boolean getOnly;
   public final boolean isEnum;
   public final boolean jsonDirect;
   public final String label;
   public final Method method;
   private final JSONField methodAnnotation;
   public final String name;
   public final long nameHashCode;
   public final char[] name_chars;
   private int ordinal;
   public final int parserFeatures;
   public final int serialzeFeatures;
   public final boolean unwrapped;

   public FieldInfo(String var1, Class<?> var2, Class<?> var3, Type var4, Field var5, int var6, int var7, int var8) {
      this.ordinal = 0;
      int var9 = var6;
      if (var6 < 0) {
         var9 = 0;
      }

      this.name = var1;
      this.declaringClass = var2;
      this.fieldClass = var3;
      this.fieldType = var4;
      this.method = null;
      this.field = var5;
      this.ordinal = var9;
      this.serialzeFeatures = var7;
      this.parserFeatures = var8;
      this.isEnum = var3.isEnum();
      if (var5 != null) {
         var6 = var5.getModifiers();
         this.fieldAccess = true;
         this.fieldTransient = Modifier.isTransient(var6);
      } else {
         this.fieldTransient = false;
         this.fieldAccess = false;
      }

      this.name_chars = this.genFieldNameChars();
      if (var5 != null) {
         TypeUtils.setAccessible(var5);
      }

      this.label = "";
      JSONField var10;
      if (var5 == null) {
         var10 = null;
      } else {
         var10 = TypeUtils.getAnnotation(var5, JSONField.class);
      }

      this.fieldAnnotation = var10;
      this.methodAnnotation = null;
      this.getOnly = false;
      this.jsonDirect = false;
      this.unwrapped = false;
      this.format = null;
      this.alternateNames = new String[0];
      this.nameHashCode = this.nameHashCode64(var1, var10);
   }

   public FieldInfo(String var1, Method var2, Field var3, Class<?> var4, Type var5, int var6, int var7, int var8, JSONField var9, JSONField var10, String var11) {
      this(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, null);
   }

   public FieldInfo(
      String var1,
      Method var2,
      Field var3,
      Class<?> var4,
      Type var5,
      int var6,
      int var7,
      int var8,
      JSONField var9,
      JSONField var10,
      String var11,
      Map<TypeVariable, Type> var12
   ) {
      boolean var16 = false;
      this.ordinal = 0;
      String var17 = var1;
      if (var3 != null) {
         String var18 = var3.getName();
         var17 = var1;
         if (var18.equals(var1)) {
            var17 = var18;
         }
      }

      int var13 = var6;
      if (var6 < 0) {
         var13 = 0;
      }

      this.name = var17;
      this.method = var2;
      this.field = var3;
      this.ordinal = var13;
      this.serialzeFeatures = var7;
      this.parserFeatures = var8;
      this.fieldAnnotation = var9;
      this.methodAnnotation = var10;
      if (var3 != null) {
         var6 = var3.getModifiers();
         boolean var14;
         if ((var6 & 1) == 0 && var2 != null) {
            var14 = false;
         } else {
            var14 = true;
         }

         this.fieldAccess = var14;
         if (!Modifier.isTransient(var6) && !TypeUtils.isTransient(var2)) {
            var14 = false;
         } else {
            var14 = true;
         }

         this.fieldTransient = var14;
      } else {
         this.fieldAccess = false;
         this.fieldTransient = TypeUtils.isTransient(var2);
      }

      if (var11 != null && var11.length() > 0) {
         this.label = var11;
      } else {
         this.label = "";
      }

      var10 = this.getAnnotation();
      this.nameHashCode = this.nameHashCode64(var17, var10);
      Object var27 = null;
      var1 = null;
      boolean var15;
      if (var10 != null) {
         var27 = var10.format();
         if (var27.trim().length() != 0) {
            var1 = (String)var27;
         }

         var15 = var10.jsonDirect();
         this.unwrapped = var10.unwrapped();
         this.alternateNames = var10.alternateNames();
      } else {
         this.unwrapped = false;
         this.alternateNames = new String[0];
         var15 = false;
         var1 = (String)var27;
      }

      this.format = var1;
      this.name_chars = this.genFieldNameChars();
      if (var2 != null) {
         TypeUtils.setAccessible(var2);
      }

      if (var3 != null) {
         TypeUtils.setAccessible(var3);
      }

      Class var21;
      Object var25;
      boolean var32;
      if (var2 != null) {
         label126: {
            Class[] var20 = var2.getParameterTypes();
            if (var20.length == 1) {
               var21 = var20[0];
               var25 = var2.getGenericParameterTypes()[0];
            } else {
               if (var20.length != 2 || var20[0] != String.class || var20[1] != Object.class) {
                  var21 = var2.getReturnType();
                  var25 = var2.getGenericReturnType();
                  var32 = true;
                  break label126;
               }

               var21 = var20[0];
               var25 = var21;
            }

            var32 = false;
         }

         this.declaringClass = var2.getDeclaringClass();
      } else {
         var21 = var3.getType();
         Type var22 = var3.getGenericType();
         this.declaringClass = var3.getDeclaringClass();
         var32 = Modifier.isFinal(var3.getModifiers());
         var25 = var22;
      }

      this.getOnly = var32;
      var32 = var16;
      if (var15) {
         var32 = var16;
         if (var21 == String.class) {
            var32 = true;
         }
      }

      this.jsonDirect = var32;
      if (var4 != null && var21 == Object.class && var25 instanceof TypeVariable) {
         Type var23 = getInheritGenericType(var4, (Type)var5, (TypeVariable<?>)var25);
         if (var23 != null) {
            this.fieldClass = TypeUtils.getClass(var23);
            this.fieldType = var23;
            this.isEnum = var21.isEnum();
            return;
         }
      }

      Class var24 = var21;
      var27 = var25;
      if (!(var25 instanceof Class)) {
         if (var5 == null) {
            var5 = var4;
         }

         var27 = getFieldType(var4, (Type)var5, (Type)var25, var12);
         var24 = var21;
         if (var27 != var25) {
            if (var27 instanceof ParameterizedType) {
               var24 = TypeUtils.getClass((Type)var27);
            } else {
               var24 = var21;
               if (var27 instanceof Class) {
                  var24 = TypeUtils.getClass((Type)var27);
               }
            }
         }
      }

      this.fieldType = (Type)var27;
      this.fieldClass = var24;
      this.isEnum = var24.isEnum();
   }

   private static boolean getArgument(Type[] var0, Map<TypeVariable, Type> var1) {
      int var2 = 0;
      if (var1 != null && var1.size() != 0) {
         boolean var3 = false;

         while (var2 < var0.length) {
            boolean var4;
            label29: {
               Type var5 = var0[var2];
               if (var5 instanceof ParameterizedType) {
                  ParameterizedType var6 = (ParameterizedType)var5;
                  Type[] var7 = var6.getActualTypeArguments();
                  var4 = var3;
                  if (!getArgument(var7, var1)) {
                     break label29;
                  }

                  var0[var2] = TypeReference.intern(new ParameterizedTypeImpl(var7, var6.getOwnerType(), var6.getRawType()));
               } else {
                  var4 = var3;
                  if (!(var5 instanceof TypeVariable)) {
                     break label29;
                  }

                  var4 = var3;
                  if (!var1.containsKey(var5)) {
                     break label29;
                  }

                  var0[var2] = (Type)var1.get(var5);
               }

               var4 = true;
            }

            var2++;
            var3 = var4;
         }

         return var3;
      } else {
         return false;
      }
   }

   private static boolean getArgument(Type[] var0, TypeVariable[] var1, Type[] var2) {
      if (var2 != null && var1.length != 0) {
         int var3 = 0;
         boolean var6 = false;

         while (var3 < var0.length) {
            Type var7 = var0[var3];
            boolean var5;
            if (var7 instanceof ParameterizedType) {
               ParameterizedType var8 = (ParameterizedType)var7;
               Type[] var9 = var8.getActualTypeArguments();
               var5 = var6;
               if (getArgument(var9, var1, var2)) {
                  var0[var3] = TypeReference.intern(new ParameterizedTypeImpl(var9, var8.getOwnerType(), var8.getRawType()));
                  var5 = true;
               }
            } else {
               var5 = var6;
               if (var7 instanceof TypeVariable) {
                  int var4 = 0;

                  while (true) {
                     var5 = var6;
                     if (var4 >= var1.length) {
                        break;
                     }

                     if (var7.equals(var1[var4])) {
                        var0[var3] = var2[var4];
                        var6 = true;
                     }

                     var4++;
                  }
               }
            }

            var3++;
            var6 = var5;
         }

         return var6;
      } else {
         return false;
      }
   }

   public static Type getFieldType(Class<?> var0, Type var1, Type var2) {
      return getFieldType(var0, var1, var2, null);
   }

   public static Type getFieldType(Class<?> var0, Type var1, Type var2, Map<TypeVariable, Type> var3) {
      if (var0 != null && var1 != null) {
         boolean var5 = var2 instanceof GenericArrayType;
         int var4 = 0;
         if (var5) {
            Type var15 = ((GenericArrayType)var2).getGenericComponentType();
            Type var11 = getFieldType(var0, var1, var15, var3);
            if (var15 != var11) {
               return Array.newInstance(TypeUtils.getClass(var11), 0).getClass();
            }

            return var2;
         }

         if (!TypeUtils.isGenericParamType(var1)) {
            return var2;
         }

         if (var2 instanceof TypeVariable) {
            ParameterizedType var7 = (ParameterizedType)TypeUtils.getGenericParamType(var1);
            Class var9 = TypeUtils.getClass(var7);
            TypeVariable var8 = (TypeVariable)var2;

            for (TypeVariable[] var17 = var9.getTypeParameters(); var4 < var17.length; var4++) {
               if (var17[var4].getName().equals(var8.getName())) {
                  return var7.getActualTypeArguments()[var4];
               }
            }
         }

         if (var2 instanceof ParameterizedType) {
            ParameterizedType var14 = (ParameterizedType)var2;
            Type[] var16 = var14.getActualTypeArguments();
            boolean var6 = getArgument(var16, var3);
            var5 = var6;
            if (!var6) {
               TypeVariable[] var10;
               ParameterizedType var12;
               if (var1 instanceof ParameterizedType) {
                  var12 = (ParameterizedType)var1;
                  var10 = var0.getTypeParameters();
               } else if (var0.getGenericSuperclass() instanceof ParameterizedType) {
                  var12 = (ParameterizedType)var0.getGenericSuperclass();
                  var10 = var0.getSuperclass().getTypeParameters();
               } else {
                  var10 = var1.getClass().getTypeParameters();
                  var12 = var14;
               }

               var5 = getArgument(var16, var10, var12.getActualTypeArguments());
            }

            if (var5) {
               return TypeReference.intern(new ParameterizedTypeImpl(var16, var14.getOwnerType(), var14.getRawType()));
            }
         }
      }

      return var2;
   }

   private static Type getInheritGenericType(Class<?> var0, Type var1, TypeVariable<?> var2) {
      boolean var4 = var2.getGenericDeclaration() instanceof Class;
      Object var7 = null;
      Class var5;
      if (var4) {
         var5 = (Class)var2.getGenericDeclaration();
      } else {
         var5 = null;
      }

      Type[] var9;
      if (var5 == var0) {
         if (var1 instanceof ParameterizedType) {
            var9 = ((ParameterizedType)var1).getActualTypeArguments();
         } else {
            var9 = null;
         }
      } else {
         Type[] var10 = null;

         while (var0 != null && var0 != Object.class && var0 != var5) {
            Type var8 = var0.getGenericSuperclass();
            Type[] var6 = var10;
            if (var8 instanceof ParameterizedType) {
               var6 = ((ParameterizedType)var8).getActualTypeArguments();
               getArgument(var6, var0.getTypeParameters(), var10);
            }

            var0 = var0.getSuperclass();
            var10 = var6;
         }

         var9 = var10;
      }

      var1 = (Type)var7;
      if (var9 != null) {
         if (var5 == null) {
            var1 = (Type)var7;
         } else {
            TypeVariable[] var12 = var5.getTypeParameters();
            int var3 = 0;

            while (true) {
               var1 = (Type)var7;
               if (var3 >= var12.length) {
                  break;
               }

               if (var2.equals(var12[var3])) {
                  var1 = var9[var3];
                  break;
               }

               var3++;
            }
         }
      }

      return var1;
   }

   private long nameHashCode64(String var1, JSONField var2) {
      return var2 != null && var2.name().length() != 0 ? TypeUtils.fnv1a_64_lower(var1) : TypeUtils.fnv1a_64_extract(var1);
   }

   public int compareTo(FieldInfo var1) {
      Method var5 = var1.method;
      if (var5 != null && this.method != null && var5.isBridge() && !this.method.isBridge() && var1.method.getName().equals(this.method.getName())) {
         return 1;
      } else {
         int var3 = this.ordinal;
         int var2 = var1.ordinal;
         if (var3 < var2) {
            return -1;
         } else if (var3 > var2) {
            return 1;
         } else {
            var2 = this.name.compareTo(var1.name);
            if (var2 != 0) {
               return var2;
            } else {
               Class var10 = this.getDeclaredClass();
               Class var6 = var1.getDeclaredClass();
               if (var10 != null && var6 != null && var10 != var6) {
                  if (var10.isAssignableFrom(var6)) {
                     return -1;
                  }

                  if (var6.isAssignableFrom(var10)) {
                     return 1;
                  }
               }

               Field var11 = this.field;
               boolean var4 = false;
               boolean var8;
               if (var11 != null && var11.getType() == this.fieldClass) {
                  var8 = true;
               } else {
                  var8 = false;
               }

               Field var12 = var1.field;
               boolean var9 = var4;
               if (var12 != null) {
                  var9 = var4;
                  if (var12.getType() == var1.fieldClass) {
                     var9 = true;
                  }
               }

               if (var8 && !var9) {
                  return 1;
               } else if (var9 && !var8) {
                  return -1;
               } else if (var1.fieldClass.isPrimitive() && !this.fieldClass.isPrimitive()) {
                  return 1;
               } else if (this.fieldClass.isPrimitive() && !var1.fieldClass.isPrimitive()) {
                  return -1;
               } else if (var1.fieldClass.getName().startsWith("java.") && !this.fieldClass.getName().startsWith("java.")) {
                  return 1;
               } else {
                  return this.fieldClass.getName().startsWith("java.") && !var1.fieldClass.getName().startsWith("java.")
                     ? -1
                     : this.fieldClass.getName().compareTo(var1.fieldClass.getName());
               }
            }
         }
      }
   }

   protected char[] genFieldNameChars() {
      int var1 = this.name.length();
      char[] var2 = new char[var1 + 3];
      String var3 = this.name;
      var3.getChars(0, var3.length(), var2, 1);
      var2[0] = '"';
      var2[var1 + 1] = '"';
      var2[var1 + 2] = ':';
      return var2;
   }

   public Object get(Object var1) throws IllegalAccessException, InvocationTargetException {
      Method var2 = this.method;
      if (var2 != null) {
         var1 = var2.invoke(var1);
      } else {
         var1 = this.field.get(var1);
      }

      return var1;
   }

   public <T extends Annotation> T getAnnation(Class<T> var1) {
      if (var1 == JSONField.class) {
         return (T)this.getAnnotation();
      } else {
         Annotation var2 = null;
         Method var3 = this.method;
         if (var3 != null) {
            var2 = TypeUtils.getAnnotation(var3, var1);
         }

         Annotation var5 = var2;
         if (var2 == null) {
            Field var4 = this.field;
            var5 = var2;
            if (var4 != null) {
               var5 = TypeUtils.getAnnotation(var4, var1);
            }
         }

         return (T)var5;
      }
   }

   public JSONField getAnnotation() {
      JSONField var1 = this.fieldAnnotation;
      return var1 != null ? var1 : this.methodAnnotation;
   }

   protected Class<?> getDeclaredClass() {
      Method var1 = this.method;
      if (var1 != null) {
         return var1.getDeclaringClass();
      } else {
         Field var2 = this.field;
         return var2 != null ? var2.getDeclaringClass() : null;
      }
   }

   public String getFormat() {
      return this.format;
   }

   public Member getMember() {
      Method var1 = this.method;
      return (Member)(var1 != null ? var1 : this.field);
   }

   public void set(Object var1, Object var2) throws IllegalAccessException, InvocationTargetException {
      Method var3 = this.method;
      if (var3 != null) {
         var3.invoke(var1, var2);
      } else {
         this.field.set(var1, var2);
      }
   }

   public void setAccessible() throws SecurityException {
      Method var1 = this.method;
      if (var1 != null) {
         TypeUtils.setAccessible(var1);
      } else {
         TypeUtils.setAccessible(this.field);
      }
   }

   @Override
   public String toString() {
      return this.name;
   }
}
