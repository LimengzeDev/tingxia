package com.hjq.gson.factory.element;

import com.google.gson.FieldNamingStrategy;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.hjq.gson.factory.constructor.MainConstructor;
import java.io.IOException;
import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.URI;
import java.net.URL;
import java.sql.Time;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Collections;
import java.util.Currency;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;

public class ReflectiveTypeUtils {
   private static final ArrayList<Class<?>> TYPE_TOKENS;

   static {
      ArrayList var0 = new ArrayList();
      TYPE_TOKENS = var0;
      var0.add(String.class);
      var0.add(Integer.class);
      var0.add(Boolean.class);
      var0.add(Byte.class);
      var0.add(Short.class);
      var0.add(Long.class);
      var0.add(Double.class);
      var0.add(Float.class);
      var0.add(Number.class);
      var0.add(AtomicInteger.class);
      var0.add(AtomicBoolean.class);
      var0.add(AtomicLong.class);
      var0.add(AtomicLongArray.class);
      var0.add(AtomicIntegerArray.class);
      var0.add(Character.class);
      var0.add(StringBuilder.class);
      var0.add(StringBuffer.class);
      var0.add(BigDecimal.class);
      var0.add(BigInteger.class);
      var0.add(URL.class);
      var0.add(URI.class);
      var0.add(UUID.class);
      var0.add(Currency.class);
      var0.add(Locale.class);
      var0.add(InetAddress.class);
      var0.add(BitSet.class);
      var0.add(Date.class);
      var0.add(GregorianCalendar.class);
      var0.add(Calendar.class);
      var0.add(Time.class);
      var0.add(java.sql.Date.class);
      var0.add(Timestamp.class);
      var0.add(Class.class);
   }

   public static boolean containsClass(Class<?> var0) {
      return TYPE_TOKENS.contains(var0);
   }

   public static ReflectiveFieldBound createBoundField(Gson var0, MainConstructor var1, Field var2, String var3, TypeToken<?> var4, boolean var5, boolean var6) {
      return new ReflectiveFieldBound(var3, var5, var6, var0, var1, var2, var4, var3) {
         final TypeAdapter<?> typeAdapter;
         final Field val$field;
         final String val$fieldName;
         final TypeToken val$fieldType;
         final Gson val$gson;
         final MainConstructor val$mainConstructor;

         {
            this.val$gson = var4;
            this.val$mainConstructor = var5;
            this.val$field = var6;
            this.val$fieldType = var7;
            this.val$fieldName = var8;
            this.typeAdapter = ReflectiveTypeUtils.getFieldAdapter(var4, var5, var6, var7, var8);
         }

         @Override
         public void read(JsonReader var1, Object var2) throws IOException, IllegalAccessException {
            Object var3 = this.typeAdapter.read(var1);
            if (var3 != null) {
               this.val$field.set(var2, var3);
            }
         }

         @Override
         public void write(JsonWriter var1, Object var2) throws IOException, IllegalAccessException {
            var2 = this.val$field.get(var2);
            ((TypeAdapterRuntimeTypeWrapper<Object>)(new TypeAdapterRuntimeTypeWrapper<>(this.val$gson, this.typeAdapter, this.val$fieldType.getType())))
               .write(var1, var2);
         }

         @Override
         public boolean writeField(Object var1) throws IOException, IllegalAccessException {
            boolean var3 = this.isSerialized();
            boolean var2 = false;
            if (!var3) {
               return false;
            } else {
               if (this.val$field.get(var1) != var1) {
                  var2 = true;
               }

               return var2;
            }
         }
      };
   }

   public static TypeAdapter<?> getFieldAdapter(Gson var0, MainConstructor var1, Field var2, TypeToken<?> var3, String var4) {
      JsonAdapter var5 = var2.getAnnotation(JsonAdapter.class);
      TypeAdapter var6;
      if (var5 != null) {
         var6 = getTypeAdapter(var1, var0, var3, var5);
      } else {
         var6 = null;
      }

      TypeAdapter var7 = var6;
      if (var6 == null) {
         var7 = var0.getAdapter(var3);
      }

      if (var7 instanceof CollectionTypeAdapter) {
         ((CollectionTypeAdapter)var7).setReflectiveType(TypeToken.get(var2.getDeclaringClass()), var4);
      }

      if (var7 instanceof ReflectiveTypeAdapter) {
         ((ReflectiveTypeAdapter)var7).setReflectiveType(TypeToken.get(var2.getDeclaringClass()), var4);
      }

      if (var7 instanceof MapTypeAdapter) {
         ((MapTypeAdapter)var7).setReflectiveType(TypeToken.get(var2.getDeclaringClass()), var4);
      }

      return var7;
   }

   public static List<String> getFieldNames(FieldNamingStrategy var0, Field var1) {
      SerializedName var2 = var1.getAnnotation(SerializedName.class);
      if (var2 == null) {
         return Collections.singletonList(var0.translateName(var1));
      } else {
         String var3 = var2.value();
         String[] var4 = var2.alternate();
         if (var4.length == 0) {
            return Collections.singletonList(var3);
         } else {
            ArrayList var5 = new ArrayList(var4.length + 1);
            var5.add(var3);
            Collections.addAll(var5, var4);
            return var5;
         }
      }
   }

   public static TypeAdapter<?> getTypeAdapter(MainConstructor var0, Gson var1, TypeToken<?> var2, JsonAdapter var3) {
      Class var6 = var3.value();
      TypeAdapter var4;
      if (TypeAdapter.class.isAssignableFrom(var6)) {
         var4 = var0.get(var1, TypeToken.get(var6)).construct();
      } else {
         if (!TypeAdapterFactory.class.isAssignableFrom(var6)) {
            throw new IllegalArgumentException("@JsonAdapter value must be TypeAdapter or TypeAdapterFactory reference.");
         }

         var4 = var0.get(var1, TypeToken.get(var6)).construct().create(var1, var2);
      }

      TypeAdapter var5 = var4;
      if (var4 != null) {
         var5 = var4.nullSafe();
      }

      return var5;
   }
}
