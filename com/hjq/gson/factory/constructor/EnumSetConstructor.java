package com.hjq.gson.factory.constructor;

import com.google.gson.JsonIOException;
import com.google.gson.internal.ObjectConstructor;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.EnumSet;

public final class EnumSetConstructor<T> implements ObjectConstructor<T> {
   private final Type mType;

   public EnumSetConstructor(Type var1) {
      this.mType = var1;
   }

   @Override
   public T construct() {
      Type var1 = this.mType;
      if (var1 instanceof ParameterizedType) {
         var1 = ((ParameterizedType)var1).getActualTypeArguments()[0];
         if (var1 instanceof Class) {
            return (T)EnumSet.noneOf((Class)var1);
         } else {
            StringBuilder var4 = new StringBuilder();
            var4.append("Invalid EnumSet type: ");
            var4.append(this.mType);
            throw new JsonIOException(var4.toString());
         }
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("Invalid EnumSet type: ");
         var2.append(this.mType.toString());
         throw new JsonIOException(var2.toString());
      }
   }
}
