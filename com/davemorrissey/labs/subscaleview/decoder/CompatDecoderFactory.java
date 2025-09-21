package com.davemorrissey.labs.subscaleview.decoder;

import android.graphics.Bitmap.Config;
import java.lang.reflect.InvocationTargetException;

public class CompatDecoderFactory<T> implements DecoderFactory<T> {
   private final Config bitmapConfig;
   private final Class<? extends T> clazz;

   public CompatDecoderFactory(Class<? extends T> var1) {
      this(var1, null);
   }

   public CompatDecoderFactory(Class<? extends T> var1, Config var2) {
      this.clazz = var1;
      this.bitmapConfig = var2;
   }

   @Override
   public T make() throws IllegalAccessException, InstantiationException, NoSuchMethodException, InvocationTargetException {
      return (T)(this.bitmapConfig == null ? this.clazz.newInstance() : this.clazz.getConstructor(Config.class).newInstance(this.bitmapConfig));
   }
}
