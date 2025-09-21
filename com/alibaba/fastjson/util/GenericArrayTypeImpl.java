package com.alibaba.fastjson.util;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;

public class GenericArrayTypeImpl implements GenericArrayType {
   static final boolean $assertionsDisabled = false;
   private final Type genericComponentType;

   public GenericArrayTypeImpl(Type var1) {
      this.genericComponentType = var1;
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 instanceof GenericArrayType) {
         var1 = var1;
         return this.genericComponentType.equals(var1.getGenericComponentType());
      } else {
         return false;
      }
   }

   @Override
   public Type getGenericComponentType() {
      return this.genericComponentType;
   }

   @Override
   public int hashCode() {
      return this.genericComponentType.hashCode();
   }

   @Override
   public String toString() {
      Type var1 = this.getGenericComponentType();
      StringBuilder var2 = new StringBuilder();
      if (var1 instanceof Class) {
         var2.append(((Class)var1).getName());
      } else {
         var2.append(var1.toString());
      }

      var2.append("[]");
      return var2.toString();
   }
}
