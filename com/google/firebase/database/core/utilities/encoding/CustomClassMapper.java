package com.google.firebase.database.core.utilities.encoding;

import android.util.Log;
import com.google.firebase.database.DatabaseException;
import com.google.firebase.database.Exclude;
import com.google.firebase.database.GenericTypeIndicator;
import com.google.firebase.database.IgnoreExtraProperties;
import com.google.firebase.database.PropertyName;
import com.google.firebase.database.ThrowOnExtraProperties;
import com.google.firebase.database.core.utilities.Utilities;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public class CustomClassMapper {
   private static final String LOG_TAG = "ClassMapper";
   private static final ConcurrentMap<Class<?>, CustomClassMapper.BeanMapper<?>> mappers = new ConcurrentHashMap<>();

   private static <T> T convertBean(Object var0, Class<T> var1) {
      CustomClassMapper.BeanMapper var2 = loadOrCreateBeanMapperForClass(var1);
      if (var0 instanceof Map) {
         return (T)var2.deserialize(expectMap(var0));
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("Can't convert object of type ");
         var3.append(var0.getClass().getName());
         var3.append(" to type ");
         var3.append(var1.getName());
         throw new DatabaseException(var3.toString());
      }
   }

   private static Boolean convertBoolean(Object var0) {
      if (var0 instanceof Boolean) {
         return (Boolean)var0;
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("Failed to convert value of type ");
         var1.append(var0.getClass().getName());
         var1.append(" to boolean");
         throw new DatabaseException(var1.toString());
      }
   }

   private static Double convertDouble(Object var0) {
      if (var0 instanceof Integer) {
         return ((Integer)var0).doubleValue();
      } else if (var0 instanceof Long) {
         Long var3 = (Long)var0;
         Double var2 = var3.doubleValue();
         if (var2.longValue() == var3) {
            return var2;
         } else {
            StringBuilder var4 = new StringBuilder();
            var4.append("Loss of precision while converting number to double: ");
            var4.append(var0);
            var4.append(". Did you mean to use a 64-bit long instead?");
            throw new DatabaseException(var4.toString());
         }
      } else if (var0 instanceof Double) {
         return (Double)var0;
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("Failed to convert a value of type ");
         var1.append(var0.getClass().getName());
         var1.append(" to double");
         throw new DatabaseException(var1.toString());
      }
   }

   private static Integer convertInteger(Object var0) {
      if (var0 instanceof Integer) {
         return (Integer)var0;
      } else if (!(var0 instanceof Long) && !(var0 instanceof Double)) {
         StringBuilder var3 = new StringBuilder();
         var3.append("Failed to convert a value of type ");
         var3.append(var0.getClass().getName());
         var3.append(" to int");
         throw new DatabaseException(var3.toString());
      } else {
         var0 = var0;
         double var1 = var0.doubleValue();
         if (var1 >= -2.1474836E9F && var1 <= 2.147483647E9) {
            return var0.intValue();
         } else {
            StringBuilder var5 = new StringBuilder();
            var5.append("Numeric value out of 32-bit integer range: ");
            var5.append(var1);
            var5.append(". Did you mean to use a long or double instead of an int?");
            throw new DatabaseException(var5.toString());
         }
      }
   }

   private static Long convertLong(Object var0) {
      if (var0 instanceof Integer) {
         return ((Integer)var0).longValue();
      } else if (var0 instanceof Long) {
         return (Long)var0;
      } else if (var0 instanceof Double) {
         var0 = var0;
         if (var0 >= -9.223372E18F && var0 <= 9.223372E18F) {
            return var0.longValue();
         } else {
            StringBuilder var3 = new StringBuilder();
            var3.append("Numeric value out of 64-bit long range: ");
            var3.append(var0);
            var3.append(". Did you mean to use a double instead of a long?");
            throw new DatabaseException(var3.toString());
         }
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("Failed to convert a value of type ");
         var1.append(var0.getClass().getName());
         var1.append(" to long");
         throw new DatabaseException(var1.toString());
      }
   }

   private static String convertString(Object var0) {
      if (var0 instanceof String) {
         return (String)var0;
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("Failed to convert value of type ");
         var1.append(var0.getClass().getName());
         var1.append(" to String");
         throw new DatabaseException(var1.toString());
      }
   }

   public static <T> T convertToCustomClass(Object var0, GenericTypeIndicator<T> var1) {
      Type var5 = var1.getClass().getGenericSuperclass();
      if (var5 instanceof ParameterizedType) {
         ParameterizedType var2 = (ParameterizedType)var5;
         if (var2.getRawType().equals(GenericTypeIndicator.class)) {
            return deserializeToType(var0, var2.getActualTypeArguments()[0]);
         } else {
            var0 = new StringBuilder();
            var0.append("Not a direct subclass of GenericTypeIndicator: ");
            var0.append(var5);
            throw new DatabaseException(var0.toString());
         }
      } else {
         var0 = new StringBuilder();
         var0.append("Not a direct subclass of GenericTypeIndicator: ");
         var0.append(var5);
         throw new DatabaseException(var0.toString());
      }
   }

   public static <T> T convertToCustomClass(Object var0, Class<T> var1) {
      return deserializeToClass(var0, var1);
   }

   public static Object convertToPlainJavaTypes(Object var0) {
      return serialize(var0);
   }

   public static Map<String, Object> convertToPlainJavaTypes(Map<String, Object> var0) {
      Object var1 = serialize(var0);
      Utilities.hardAssert(var1 instanceof Map);
      return (Map<String, Object>)var1;
   }

   private static <T> T deserializeToClass(Object var0, Class<T> var1) {
      if (var0 == null) {
         return null;
      } else if (var1.isPrimitive() || Number.class.isAssignableFrom(var1) || Boolean.class.isAssignableFrom(var1) || Character.class.isAssignableFrom(var1)) {
         return deserializeToPrimitive(var0, var1);
      } else if (String.class.isAssignableFrom(var1)) {
         return (T)convertString(var0);
      } else if (var1.isArray()) {
         throw new DatabaseException("Converting to Arrays is not supported, please use Listsinstead");
      } else if (var1.getTypeParameters().length > 0) {
         var0 = new StringBuilder();
         var0.append("Class ");
         var0.append(var1.getName());
         var0.append(" has generic type parameters, please use GenericTypeIndicator instead");
         throw new DatabaseException(var0.toString());
      } else if (var1.equals(Object.class)) {
         return (T)var0;
      } else {
         return var1.isEnum() ? deserializeToEnum(var0, var1) : convertBean(var0, var1);
      }
   }

   private static <T> T deserializeToEnum(Object var0, Class<T> var1) {
      if (var0 instanceof String) {
         var0 = var0;

         try {
            return Enum.valueOf(var1, var0);
         } catch (IllegalArgumentException var3) {
            StringBuilder var5 = new StringBuilder();
            var5.append("Could not find enum value of ");
            var5.append(var1.getName());
            var5.append(" for value \"");
            var5.append(var0);
            var5.append("\"");
            throw new DatabaseException(var5.toString());
         }
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("Expected a String while deserializing to enum ");
         var2.append(var1);
         var2.append(" but got a ");
         var2.append(var0.getClass());
         throw new DatabaseException(var2.toString());
      }
   }

   private static <T> T deserializeToParameterizedType(Object var0, ParameterizedType var1) {
      Class var4 = (Class)var1.getRawType();
      boolean var3 = List.class.isAssignableFrom(var4);
      int var2 = 0;
      if (var3) {
         Type var13 = var1.getActualTypeArguments()[0];
         if (!(var0 instanceof List)) {
            StringBuilder var14 = new StringBuilder();
            var14.append("Expected a List while deserializing, but got a ");
            var14.append(var0.getClass());
            throw new DatabaseException(var14.toString());
         } else {
            List var19 = var0;
            var0 = new ArrayList(var19.size());
            Iterator var20 = var19.iterator();

            while (var20.hasNext()) {
               var0.add(deserializeToType(var20.next(), var13));
            }

            return (T)var0;
         }
      } else if (Map.class.isAssignableFrom(var4)) {
         Type var16 = var1.getActualTypeArguments()[0];
         Type var12 = var1.getActualTypeArguments()[1];
         if (!var16.equals(String.class)) {
            StringBuilder var9 = new StringBuilder();
            var9.append("Only Maps with string keys are supported, but found Map with key type ");
            var9.append(var16);
            throw new DatabaseException(var9.toString());
         } else {
            Map var17 = expectMap(var0);
            HashMap var8 = new HashMap();

            for (Entry var21 : var17.entrySet()) {
               var8.put((String)var21.getKey(), deserializeToType(var21.getValue(), var12));
            }

            return (T)var8;
         }
      } else if (Collection.class.isAssignableFrom(var4)) {
         throw new DatabaseException("Collections are not supported, please use Lists instead");
      } else {
         Map var7 = expectMap(var0);
         CustomClassMapper.BeanMapper var15 = loadOrCreateBeanMapperForClass(var4);
         HashMap var6 = new HashMap();
         TypeVariable[] var5 = var15.clazz.getTypeParameters();
         Type[] var11 = var1.getActualTypeArguments();
         if (var11.length != var5.length) {
            throw new IllegalStateException("Mismatched lengths for type variables and actual types");
         } else {
            while (var2 < var5.length) {
               var6.put(var5[var2], var11[var2]);
               var2++;
            }

            return (T)var15.deserialize(var7, var6);
         }
      }
   }

   private static <T> T deserializeToPrimitive(Object var0, Class<T> var1) {
      if (Integer.class.isAssignableFrom(var1) || int.class.isAssignableFrom(var1)) {
         return (T)convertInteger(var0);
      } else if (Boolean.class.isAssignableFrom(var1) || boolean.class.isAssignableFrom(var1)) {
         return (T)convertBoolean(var0);
      } else if (Double.class.isAssignableFrom(var1) || double.class.isAssignableFrom(var1)) {
         return (T)convertDouble(var0);
      } else if (Long.class.isAssignableFrom(var1) || long.class.isAssignableFrom(var1)) {
         return (T)convertLong(var0);
      } else if (!Float.class.isAssignableFrom(var1) && !float.class.isAssignableFrom(var1)) {
         throw new DatabaseException(String.format("Deserializing values to %s is not supported", var1.getSimpleName()));
      } else {
         return (T)convertDouble(var0).floatValue();
      }
   }

   private static <T> T deserializeToType(Object var0, Type var1) {
      if (var0 == null) {
         return null;
      } else if (var1 instanceof ParameterizedType) {
         return deserializeToParameterizedType(var0, (ParameterizedType)var1);
      } else if (var1 instanceof Class) {
         return deserializeToClass(var0, (Class<T>)var1);
      } else {
         boolean var4 = var1 instanceof WildcardType;
         boolean var3 = true;
         boolean var2 = true;
         if (var4) {
            WildcardType var9 = (WildcardType)var1;
            if (var9.getLowerBounds().length <= 0) {
               Type[] var11 = var9.getUpperBounds();
               if (var11.length <= 0) {
                  var2 = false;
               }

               StringBuilder var10 = new StringBuilder();
               var10.append("Wildcard type ");
               var10.append(var1);
               var10.append(" is not upper bounded.");
               Utilities.hardAssert(var2, var10.toString());
               return deserializeToType(var0, var11[0]);
            } else {
               throw new DatabaseException("Generic lower-bounded wildcard types are not supported");
            }
         } else if (var1 instanceof TypeVariable) {
            Type[] var6 = ((TypeVariable)var1).getBounds();
            if (var6.length > 0) {
               var2 = var3;
            } else {
               var2 = false;
            }

            StringBuilder var5 = new StringBuilder();
            var5.append("Wildcard type ");
            var5.append(var1);
            var5.append(" is not upper bounded.");
            Utilities.hardAssert(var2, var5.toString());
            return deserializeToType(var0, var6[0]);
         } else if (var1 instanceof GenericArrayType) {
            throw new DatabaseException("Generic Arrays are not supported, please use Lists instead");
         } else {
            var0 = new StringBuilder();
            var0.append("Unknown type encountered: ");
            var0.append(var1);
            throw new IllegalStateException(var0.toString());
         }
      }
   }

   private static Map<String, Object> expectMap(Object var0) {
      if (var0 instanceof Map) {
         return (Map<String, Object>)var0;
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("Expected a Map while deserializing, but got a ");
         var1.append(var0.getClass());
         throw new DatabaseException(var1.toString());
      }
   }

   private static <T> CustomClassMapper.BeanMapper<T> loadOrCreateBeanMapperForClass(Class<T> var0) {
      ConcurrentMap var3 = mappers;
      CustomClassMapper.BeanMapper var2 = (CustomClassMapper.BeanMapper)var3.get(var0);
      CustomClassMapper.BeanMapper var1 = var2;
      if (var2 == null) {
         var1 = new CustomClassMapper.BeanMapper(var0);
         var3.put(var0, var1);
      }

      return var1;
   }

   private static <T> Object serialize(T var0) {
      if (var0 == null) {
         return null;
      } else if (var0 instanceof Number) {
         if (var0 instanceof Float || var0 instanceof Double) {
            var0 = (Number)var0;
            double var1 = var0.doubleValue();
            return var1 <= 9.223372E18F && var1 >= -9.223372E18F && Math.floor(var1) == var1 ? var0.longValue() : var1;
         } else if (!(var0 instanceof Long) && !(var0 instanceof Integer)) {
            throw new DatabaseException(
               String.format("Numbers of type %s are not supported, please use an int, long, float or double", var0.getClass().getSimpleName())
            );
         } else {
            return var0;
         }
      } else if (var0 instanceof String) {
         return var0;
      } else if (var0 instanceof Boolean) {
         return var0;
      } else if (var0 instanceof Character) {
         throw new DatabaseException("Characters are not supported, please use Strings");
      } else if (var0 instanceof Map) {
         HashMap var10 = new HashMap();

         for (Entry var5 : ((Map)var0).entrySet()) {
            var0 = var5.getKey();
            if (!(var0 instanceof String)) {
               throw new DatabaseException("Maps with non-string keys are not supported");
            }

            var10.put((String)var0, serialize(var5.getValue()));
         }

         return var10;
      } else if (!(var0 instanceof Collection)) {
         if (!var0.getClass().isArray()) {
            return var0 instanceof Enum
               ? ((Enum)var0).name()
               : ((CustomClassMapper.BeanMapper<List>)loadOrCreateBeanMapperForClass(var0.getClass())).serialize(var0);
         } else {
            throw new DatabaseException("Serializing Arrays is not supported, please use Lists instead");
         }
      } else if (!(var0 instanceof List)) {
         throw new DatabaseException("Serializing Collections is not supported, please use Lists instead");
      } else {
         List var3 = var0;
         var0 = new ArrayList(var3.size());
         Iterator var9 = var3.iterator();

         while (var9.hasNext()) {
            var0.add(serialize(var9.next()));
         }

         return var0;
      }
   }

   private static class BeanMapper<T> {
      private final Class<T> clazz;
      private final Constructor<T> constructor;
      private final Map<String, Field> fields;
      private final Map<String, Method> getters;
      private final Map<String, String> properties;
      private final Map<String, Method> setters;
      private final boolean throwOnUnknownProperties;
      private final boolean warnOnUnknownProperties;

      public BeanMapper(Class<T> var1) {
         this.clazz = var1;
         this.throwOnUnknownProperties = var1.isAnnotationPresent(ThrowOnExtraProperties.class);
         this.warnOnUnknownProperties = var1.isAnnotationPresent(IgnoreExtraProperties.class) ^ true;
         this.properties = new HashMap<>();
         this.setters = new HashMap<>();
         this.getters = new HashMap<>();
         this.fields = new HashMap<>();

         Constructor var4;
         try {
            var4 = var1.getDeclaredConstructor();
            var4.setAccessible(true);
         } catch (NoSuchMethodException var9) {
            var4 = null;
         }

         this.constructor = var4;

         for (Method var19 : var1.getMethods()) {
            if (shouldIncludeGetter(var19)) {
               String var5 = propertyName(var19);
               this.addProperty(var5);
               var19.setAccessible(true);
               if (this.getters.containsKey(var5)) {
                  StringBuilder var10 = new StringBuilder();
                  var10.append("Found conflicting getters for name: ");
                  var10.append(var19.getName());
                  throw new DatabaseException(var10.toString());
               }

               this.getters.put(var5, var19);
            }
         }

         for (Field var20 : var1.getFields()) {
            if (shouldIncludeField(var20)) {
               this.addProperty(propertyName(var20));
            }
         }

         Class var21 = var1;

         Class var26;
         do {
            for (Method var24 : var21.getDeclaredMethods()) {
               if (shouldIncludeSetter(var24)) {
                  String var8 = propertyName(var24);
                  String var27 = this.properties.get(var8.toLowerCase(Locale.US));
                  if (var27 != null) {
                     if (!var27.equals(var8)) {
                        StringBuilder var12 = new StringBuilder();
                        var12.append("Found setter with invalid case-sensitive name: ");
                        var12.append(var24.getName());
                        throw new DatabaseException(var12.toString());
                     }

                     Method var28 = this.setters.get(var8);
                     if (var28 == null) {
                        var24.setAccessible(true);
                        this.setters.put(var8, var24);
                     } else if (!isSetterOverride(var24, var28)) {
                        StringBuilder var11 = new StringBuilder();
                        var11.append("Found a conflicting setters with name: ");
                        var11.append(var24.getName());
                        var11.append(" (conflicts with ");
                        var11.append(var28.getName());
                        var11.append(" defined on ");
                        var11.append(var28.getDeclaringClass().getName());
                        var11.append(")");
                        throw new DatabaseException(var11.toString());
                     }
                  }
               }
            }

            for (Field var25 : var21.getDeclaredFields()) {
               String var30 = propertyName(var25);
               if (this.properties.containsKey(var30.toLowerCase(Locale.US)) && !this.fields.containsKey(var30)) {
                  var25.setAccessible(true);
                  this.fields.put(var30, var25);
               }
            }

            var26 = var21.getSuperclass();
            if (var26 == null) {
               break;
            }

            var21 = var26;
         } while (!var26.equals(Object.class));

         if (this.properties.isEmpty()) {
            StringBuilder var22 = new StringBuilder();
            var22.append("No properties to serialize found on class ");
            var22.append(var1.getName());
            throw new DatabaseException(var22.toString());
         }
      }

      private void addProperty(String var1) {
         String var2 = this.properties.put(var1.toLowerCase(Locale.US), var1);
         if (var2 != null && !var1.equals(var2)) {
            StringBuilder var3 = new StringBuilder();
            var3.append("Found two getters or fields with conflicting case sensitivity for property: ");
            var3.append(var1.toLowerCase(Locale.US));
            throw new DatabaseException(var3.toString());
         }
      }

      private static String annotatedName(AccessibleObject var0) {
         return var0.isAnnotationPresent(PropertyName.class) ? var0.getAnnotation(PropertyName.class).value() : null;
      }

      private static boolean isSetterOverride(Method var0, Method var1) {
         Utilities.hardAssert(var0.getDeclaringClass().isAssignableFrom(var1.getDeclaringClass()), "Expected override from a base class");
         Utilities.hardAssert(var0.getReturnType().equals(void.class), "Expected void return type");
         Utilities.hardAssert(var1.getReturnType().equals(void.class), "Expected void return type");
         Class[] var6 = var0.getParameterTypes();
         Class[] var5 = var1.getParameterTypes();
         int var2 = var6.length;
         boolean var4 = false;
         boolean var3;
         if (var2 == 1) {
            var3 = true;
         } else {
            var3 = false;
         }

         Utilities.hardAssert(var3, "Expected exactly one parameter");
         if (var5.length == 1) {
            var3 = true;
         } else {
            var3 = false;
         }

         Utilities.hardAssert(var3, "Expected exactly one parameter");
         var3 = var4;
         if (var0.getName().equals(var1.getName())) {
            var3 = var4;
            if (var6[0].equals(var5[0])) {
               var3 = true;
            }
         }

         return var3;
      }

      private static String propertyName(Field var0) {
         String var1 = annotatedName(var0);
         String var2;
         if (var1 != null) {
            var2 = var1;
         } else {
            var2 = var0.getName();
         }

         return var2;
      }

      private static String propertyName(Method var0) {
         String var1 = annotatedName(var0);
         String var2;
         if (var1 != null) {
            var2 = var1;
         } else {
            var2 = serializedName(var0.getName());
         }

         return var2;
      }

      private Type resolveType(Type var1, Map<TypeVariable<Class<T>>, Type> var2) {
         if (var1 instanceof TypeVariable) {
            Type var3 = (Type)var2.get(var1);
            if (var3 != null) {
               return var3;
            } else {
               StringBuilder var4 = new StringBuilder();
               var4.append("Could not resolve type ");
               var4.append(var1);
               throw new IllegalStateException(var4.toString());
            }
         } else {
            return var1;
         }
      }

      private static String serializedName(String var0) {
         byte var2 = 0;
         String var3 = null;

         for (int var1 = 0; var1 < 3; var1++) {
            String var4 = new String[]{"get", "set", "is"}[var1];
            if (var0.startsWith(var4)) {
               var3 = var4;
            }
         }

         if (var3 == null) {
            StringBuilder var7 = new StringBuilder();
            var7.append("Unknown Bean prefix for method: ");
            var7.append(var0);
            throw new IllegalArgumentException(var7.toString());
         } else {
            char[] var5 = var0.substring(var3.length()).toCharArray();

            for (int var6 = var2; var6 < var5.length && Character.isUpperCase(var5[var6]); var6++) {
               var5[var6] = Character.toLowerCase(var5[var6]);
            }

            return new String(var5);
         }
      }

      private static boolean shouldIncludeField(Field var0) {
         if (var0.getDeclaringClass().equals(Object.class)) {
            return false;
         } else if (!Modifier.isPublic(var0.getModifiers())) {
            return false;
         } else if (Modifier.isStatic(var0.getModifiers())) {
            return false;
         } else {
            return Modifier.isTransient(var0.getModifiers()) ? false : !var0.isAnnotationPresent(Exclude.class);
         }
      }

      private static boolean shouldIncludeGetter(Method var0) {
         if (!var0.getName().startsWith("get") && !var0.getName().startsWith("is")) {
            return false;
         } else if (var0.getDeclaringClass().equals(Object.class)) {
            return false;
         } else if (!Modifier.isPublic(var0.getModifiers())) {
            return false;
         } else if (Modifier.isStatic(var0.getModifiers())) {
            return false;
         } else if (var0.getReturnType().equals(void.class)) {
            return false;
         } else {
            return var0.getParameterTypes().length != 0 ? false : !var0.isAnnotationPresent(Exclude.class);
         }
      }

      private static boolean shouldIncludeSetter(Method var0) {
         if (!var0.getName().startsWith("set")) {
            return false;
         } else if (var0.getDeclaringClass().equals(Object.class)) {
            return false;
         } else if (Modifier.isStatic(var0.getModifiers())) {
            return false;
         } else if (!var0.getReturnType().equals(void.class)) {
            return false;
         } else {
            return var0.getParameterTypes().length != 1 ? false : !var0.isAnnotationPresent(Exclude.class);
         }
      }

      public T deserialize(Map<String, Object> var1) {
         return this.deserialize(var1, Collections.emptyMap());
      }

      public T deserialize(Map<String, Object> var1, Map<TypeVariable<Class<T>>, Type> var2) {
         Constructor var3 = this.constructor;
         if (var3 != null) {
            Object var4;
            try {
               var4 = var3.newInstance();
            } catch (InstantiationException var10) {
               throw new RuntimeException(var10);
            } catch (IllegalAccessException var11) {
               throw new RuntimeException(var11);
            } catch (InvocationTargetException var12) {
               throw new RuntimeException(var12);
            }

            for (Entry var14 : var1.entrySet()) {
               String var6 = (String)var14.getKey();
               if (this.setters.containsKey(var6)) {
                  Method var20 = this.setters.get(var6);
                  Type[] var23 = var20.getGenericParameterTypes();
                  if (var23.length != 1) {
                     throw new IllegalStateException("Setter does not have exactly one parameter");
                  }

                  Type var24 = this.resolveType(var23[0], var2);
                  Object var15 = CustomClassMapper.deserializeToType(var14.getValue(), var24);

                  try {
                     var20.invoke(var4, var15);
                  } catch (IllegalAccessException var8) {
                     throw new RuntimeException(var8);
                  } catch (InvocationTargetException var9) {
                     throw new RuntimeException(var9);
                  }
               } else if (this.fields.containsKey(var6)) {
                  Field var21 = this.fields.get(var6);
                  Type var25 = this.resolveType(var21.getGenericType(), var2);
                  Object var16 = CustomClassMapper.deserializeToType(var14.getValue(), var25);

                  try {
                     var21.set(var4, var16);
                  } catch (IllegalAccessException var7) {
                     throw new RuntimeException(var7);
                  }
               } else {
                  StringBuilder var17 = new StringBuilder();
                  var17.append("No setter/field for ");
                  var17.append(var6);
                  var17.append(" found on class ");
                  var17.append(this.clazz.getName());
                  String var22 = var17.toString();
                  String var18 = var22;
                  if (this.properties.containsKey(var6.toLowerCase(Locale.US))) {
                     StringBuilder var19 = new StringBuilder();
                     var19.append(var22);
                     var19.append(" (fields/setters are case sensitive!)");
                     var18 = var19.toString();
                  }

                  if (this.throwOnUnknownProperties) {
                     throw new DatabaseException(var18);
                  }

                  if (this.warnOnUnknownProperties) {
                     Log.w("ClassMapper", var18);
                  }
               }
            }

            return (T)var4;
         } else {
            StringBuilder var13 = new StringBuilder();
            var13.append("Class ");
            var13.append(this.clazz.getName());
            var13.append(" does not define a no-argument constructor. If you are using ProGuard, make sure these constructors are not stripped.");
            throw new DatabaseException(var13.toString());
         }
      }

      public Map<String, Object> serialize(T var1) {
         if (this.clazz.isAssignableFrom(var1.getClass())) {
            HashMap var5 = new HashMap();

            for (String var3 : this.properties.values()) {
               Object var11;
               if (this.getters.containsKey(var3)) {
                  var11 = this.getters.get(var3);

                  try {
                     var11 = (Method)var11.invoke(var1);
                  } catch (IllegalAccessException var7) {
                     throw new RuntimeException(var7);
                  } catch (InvocationTargetException var8) {
                     throw new RuntimeException(var8);
                  }
               } else {
                  Field var12 = this.fields.get(var3);
                  if (var12 == null) {
                     var1 = new StringBuilder();
                     var1.append("Bean property without field or getter:");
                     var1.append(var3);
                     throw new IllegalStateException(var1.toString());
                  }

                  try {
                     var11 = (Method)var12.get(var1);
                  } catch (IllegalAccessException var6) {
                     throw new RuntimeException(var6);
                  }
               }

               var5.put(var3, CustomClassMapper.serialize(var11));
            }

            return var5;
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("Can't serialize object of class ");
            var2.append(var1.getClass());
            var2.append(" with BeanMapper for class ");
            var2.append(this.clazz);
            throw new IllegalArgumentException(var2.toString());
         }
      }
   }
}
