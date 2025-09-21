package com.hjq.gson.factory.constructor;

import com.google.gson.JsonIOException;
import com.google.gson.internal.ObjectConstructor;

public final class ExceptionConstructor<T> implements ObjectConstructor<T> {
   private final String mExceptionMessage;

   public ExceptionConstructor(String var1) {
      this.mExceptionMessage = var1;
   }

   @Override
   public T construct() {
      throw new JsonIOException(this.mExceptionMessage);
   }
}
