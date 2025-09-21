package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;
import java.io.IOException;
import java.lang.ref.Reference;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.atomic.AtomicReference;

public class ReferenceCodec implements ObjectSerializer, ObjectDeserializer {
   public static final ReferenceCodec instance = new ReferenceCodec();

   @Override
   public <T> T deserialze(DefaultJSONParser var1, Type var2, Object var3) {
      ParameterizedType var5 = (ParameterizedType)var2;
      Object var4 = var1.parseObject(var5.getActualTypeArguments()[0]);
      var2 = var5.getRawType();
      if (var2 == AtomicReference.class) {
         return (T)(new AtomicReference<Object>(var4));
      } else if (var2 == WeakReference.class) {
         return (T)(new WeakReference<Object>(var4));
      } else if (var2 == SoftReference.class) {
         return (T)(new SoftReference<Object>(var4));
      } else {
         throw new UnsupportedOperationException(var2.toString());
      }
   }

   @Override
   public int getFastMatchToken() {
      return 12;
   }

   @Override
   public void write(JSONSerializer var1, Object var2, Object var3, Type var4, int var5) throws IOException {
      if (var2 instanceof AtomicReference) {
         var2 = ((AtomicReference)var2).get();
      } else {
         var2 = ((Reference)var2).get();
      }

      var1.write(var2);
   }
}
