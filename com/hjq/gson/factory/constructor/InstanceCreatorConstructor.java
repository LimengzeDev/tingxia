package com.hjq.gson.factory.constructor;

import com.google.gson.InstanceCreator;
import com.google.gson.internal.ObjectConstructor;
import java.lang.reflect.Type;

public final class InstanceCreatorConstructor<T> implements ObjectConstructor<T> {
   private final InstanceCreator<T> mInstanceCreator;
   private final Type mType;

   public InstanceCreatorConstructor(InstanceCreator<T> var1, Type var2) {
      this.mInstanceCreator = var1;
      this.mType = var2;
   }

   @Override
   public T construct() {
      return this.mInstanceCreator.createInstance(this.mType);
   }
}
