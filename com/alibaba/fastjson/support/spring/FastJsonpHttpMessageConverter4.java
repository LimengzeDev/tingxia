package com.alibaba.fastjson.support.spring;

import java.io.IOException;
import java.lang.reflect.Type;
import org.springframework.http.HttpInputMessage;
import org.springframework.http.HttpOutputMessage;
import org.springframework.http.MediaType;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.http.converter.HttpMessageNotWritableException;

@Deprecated
public class FastJsonpHttpMessageConverter4 extends FastJsonHttpMessageConverter {
   @Override
   public boolean canRead(Type var1, Class<?> var2, MediaType var3) {
      return super.canRead(var1, var2, var3);
   }

   @Override
   public boolean canWrite(Type var1, Class<?> var2, MediaType var3) {
      return super.canWrite(var1, var2, var3);
   }

   @Override
   public Object read(Type var1, Class<?> var2, HttpInputMessage var3) throws IOException, HttpMessageNotReadableException {
      return super.read(var1, var2, var3);
   }

   @Override
   protected Object readInternal(Class<?> var1, HttpInputMessage var2) throws IOException, HttpMessageNotReadableException {
      return super.readInternal(var1, var2);
   }

   @Override
   protected boolean supports(Class<?> var1) {
      return super.supports(var1);
   }

   @Override
   public void write(Object var1, Type var2, MediaType var3, HttpOutputMessage var4) throws IOException, HttpMessageNotWritableException {
      super.write(var1, var2, var3, var4);
   }

   @Override
   protected void writeInternal(Object var1, HttpOutputMessage var2) throws IOException, HttpMessageNotWritableException {
      super.writeInternal(var1, var2);
   }
}
