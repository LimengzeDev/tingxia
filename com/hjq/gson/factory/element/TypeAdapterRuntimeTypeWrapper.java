package com.hjq.gson.factory.element;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.bind.SerializationDelegatingTypeAdapter;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

public class TypeAdapterRuntimeTypeWrapper<T> extends TypeAdapter<T> {
   private final TypeAdapter<T> mDelegate;
   private final Gson mGson;
   private final Type mType;

   public TypeAdapterRuntimeTypeWrapper(Gson var1, TypeAdapter<T> var2, Type var3) {
      this.mGson = var1;
      this.mDelegate = var2;
      this.mType = var3;
   }

   private static Type getRuntimeTypeIfMoreSpecific(Type var0, Object var1) {
      Object var2 = var0;
      if (var1 != null) {
         if (!(var0 instanceof Class) && !(var0 instanceof TypeVariable)) {
            return var0;
         }

         var2 = var1.getClass();
      }

      return (Type)var2;
   }

   private static boolean isReflective(TypeAdapter<?> var0) {
      while (var0 instanceof SerializationDelegatingTypeAdapter) {
         TypeAdapter var1 = ((SerializationDelegatingTypeAdapter)var0).getSerializationDelegate();
         if (var1 != var0) {
            var0 = var1;
            continue;
         }
         break;
      }

      return var0 instanceof com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter;
   }

   @Override
   public T read(JsonReader var1) throws IOException {
      return this.mDelegate.read(var1);
   }

   @Override
   public void write(JsonWriter var1, T var2) throws IOException {
      Type var3 = getRuntimeTypeIfMoreSpecific(this.mType, var2);
      TypeAdapter var4;
      if (var3 != this.mType) {
         var4 = this.mGson.getAdapter(TypeToken.get(var3));
         if (var4 instanceof com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter && !isReflective(this.mDelegate)) {
            var4 = this.mDelegate;
         }
      } else {
         var4 = this.mDelegate;
      }

      var4.write(var1, var2);
   }
}
