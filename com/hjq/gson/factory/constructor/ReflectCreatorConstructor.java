package com.hjq.gson.factory.constructor;

import com.google.gson.Gson;
import com.google.gson.internal.ObjectConstructor;
import com.google.gson.internal.reflect.ReflectionHelper;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

public final class ReflectCreatorConstructor<T> implements ObjectConstructor<T> {
   private final Constructor<? super T> mConstructor;
   private final ObjectConstructor<T> mKotlinDataClassDefaultValueConstructor;

   public ReflectCreatorConstructor(MainConstructor var1, Gson var2, Class<? super T> var3, Constructor<? super T> var4) {
      this.mConstructor = var4;
      this.mKotlinDataClassDefaultValueConstructor = new KotlinDataClassDefaultValueConstructor<>(var1, var2, var3);
   }

   @Override
   public T construct() {
      Object var1 = this.mKotlinDataClassDefaultValueConstructor.construct();
      if (var1 != null) {
         return (T)var1;
      } else {
         try {
            return (T)this.mConstructor.newInstance();
         } catch (InstantiationException var3) {
            StringBuilder var6 = new StringBuilder();
            var6.append("Failed to invoke constructor '");
            var6.append(ReflectionHelper.constructorToString(this.mConstructor));
            var6.append("' with no args");
            throw new RuntimeException(var6.toString(), var3);
         } catch (InvocationTargetException var4) {
            StringBuilder var2 = new StringBuilder();
            var2.append("Failed to invoke constructor '");
            var2.append(ReflectionHelper.constructorToString(this.mConstructor));
            var2.append("' with no args");
            throw new RuntimeException(var2.toString(), var4.getCause());
         } catch (IllegalAccessException var5) {
            throw ReflectionHelper.createExceptionForUnexpectedIllegalAccess(var5);
         }
      }
   }
}
