package com.hjq.gson.factory.element;

import com.google.gson.FieldNamingStrategy;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.internal.$Gson$Types;
import com.google.gson.internal.Excluder;
import com.google.gson.reflect.TypeToken;
import com.hjq.gson.factory.constructor.MainConstructor;
import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ReflectiveTypeAdapterFactory implements TypeAdapterFactory {
   private final Excluder mExcluder;
   private final FieldNamingStrategy mFieldNamingPolicy;
   private final MainConstructor mMainConstructor;

   public ReflectiveTypeAdapterFactory(MainConstructor var1, FieldNamingStrategy var2, Excluder var3) {
      this.mMainConstructor = var1;
      this.mFieldNamingPolicy = var2;
      this.mExcluder = var3;
   }

   private boolean excludeField(Field var1, boolean var2) {
      return excludeField(var1, var2, this.mExcluder);
   }

   private static boolean excludeField(Field var0, boolean var1, Excluder var2) {
      if (!var2.excludeClass(var0.getType(), var1) && !var2.excludeField(var0, var1)) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private Map<String, ReflectiveFieldBound> getBoundFields(Gson var1, TypeToken<?> var2, Class<?> var3) {
      LinkedHashMap var15 = new LinkedHashMap();
      if (var3.isInterface()) {
         return var15;
      } else {
         for (Type var14 = var2.getType(); var3 != Object.class; var3 = var2.getRawType()) {
            for (Field var9 : var3.getDeclaredFields()) {
               boolean var7 = this.excludeField(var9, true);
               boolean var8 = this.excludeField(var9, false);
               if (var7 || var8) {
                  var9.setAccessible(true);
                  Type var17 = $Gson$Types.resolve(var2.getType(), var3, var9.getGenericType());
                  List var11 = this.getFieldNames(var9);
                  ReflectiveFieldBound var10 = null;
                  int var5 = 0;

                  while (var5 < var11.size()) {
                     String var12 = (String)var11.get(var5);
                     if (var5 != 0) {
                        var7 = false;
                     }

                     ReflectiveFieldBound var13 = var15.put(
                        var12, ReflectiveTypeUtils.createBoundField(var1, this.mMainConstructor, var9, var12, TypeToken.get(var17), var7, var8)
                     );
                     ReflectiveFieldBound var19 = var10;
                     if (var10 == null) {
                        var19 = var13;
                     }

                     var5++;
                     var10 = var19;
                  }

                  if (var10 != null) {
                     StringBuilder var18 = new StringBuilder();
                     var18.append(var14);
                     var18.append(" declares multiple JSON fields named ");
                     var18.append(var10.getFieldName());
                     throw new IllegalArgumentException(var18.toString());
                  }
               }
            }

            var2 = TypeToken.get($Gson$Types.resolve(var2.getType(), var3, var3.getGenericSuperclass()));
         }

         return var15;
      }
   }

   private List<String> getFieldNames(Field var1) {
      return ReflectiveTypeUtils.getFieldNames(this.mFieldNamingPolicy, var1);
   }

   @Override
   public <T> TypeAdapter<T> create(Gson var1, TypeToken<T> var2) {
      Class var3 = var2.getRawType();
      if (ReflectiveTypeUtils.containsClass(var3)) {
         return null;
      } else if (!(var2.getType() instanceof GenericArrayType) && (!(var2.getType() instanceof Class) || !((Class)var2.getType()).isArray())) {
         if (!Object.class.isAssignableFrom(var3)) {
            return null;
         } else if (Collection.class.isAssignableFrom(var3)) {
            return null;
         } else if (Map.class.isAssignableFrom(var3)) {
            return null;
         } else if (var3.getAnnotation(JsonAdapter.class) != null) {
            return null;
         } else if (Enum.class.isAssignableFrom(var3) && var3 != Enum.class) {
            return null;
         } else {
            ReflectiveTypeAdapter var4 = new ReflectiveTypeAdapter(this.mMainConstructor.get(var1, var2), this.getBoundFields(var1, var2, var3));
            var4.setReflectiveType(var2, null);
            return var4;
         }
      } else {
         return null;
      }
   }
}
