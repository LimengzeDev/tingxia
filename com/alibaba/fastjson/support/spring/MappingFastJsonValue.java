package com.alibaba.fastjson.support.spring;

import com.alibaba.fastjson.serializer.JSONSerializable;
import com.alibaba.fastjson.serializer.JSONSerializer;
import com.alibaba.fastjson.serializer.SerializerFeature;
import java.io.IOException;
import java.lang.reflect.Type;

@Deprecated
public class MappingFastJsonValue implements JSONSerializable {
   private static final int BrowserSecureMask = SerializerFeature.BrowserSecure.mask;
   private static final String SECURITY_PREFIX = "/**/";
   private String jsonpFunction;
   private Object value;

   public MappingFastJsonValue(Object var1) {
      this.value = var1;
   }

   public String getJsonpFunction() {
      return this.jsonpFunction;
   }

   public Object getValue() {
      return this.value;
   }

   public void setJsonpFunction(String var1) {
      this.jsonpFunction = var1;
   }

   public void setValue(Object var1) {
      this.value = var1;
   }

   @Override
   public void write(JSONSerializer var1, Object var2, Type var3, int var4) throws IOException {
      var2 = var1.out;
      if (this.jsonpFunction == null) {
         var1.write(this.value);
      } else {
         int var5 = BrowserSecureMask;
         if ((var4 & var5) != 0 || var2.isEnabled(var5)) {
            var2.write("/**/");
         }

         var2.write(this.jsonpFunction);
         var2.write(40);
         var1.write(this.value);
         var2.write(41);
      }
   }
}
