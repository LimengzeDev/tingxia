package com.alibaba.fastjson;

import com.alibaba.fastjson.serializer.JSONSerializable;
import com.alibaba.fastjson.serializer.JSONSerializer;
import com.alibaba.fastjson.serializer.SerializerFeature;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class JSONPObject implements JSONSerializable {
   public static String SECURITY_PREFIX;
   private String function;
   private final List<Object> parameters = new ArrayList<>();

   public JSONPObject() {
   }

   public JSONPObject(String var1) {
      this.function = var1;
   }

   public void addParameter(Object var1) {
      this.parameters.add(var1);
   }

   public String getFunction() {
      return this.function;
   }

   public List<Object> getParameters() {
      return this.parameters;
   }

   public void setFunction(String var1) {
      this.function = var1;
   }

   public String toJSONString() {
      return this.toString();
   }

   @Override
   public String toString() {
      return JSON.toJSONString(this);
   }

   @Override
   public void write(JSONSerializer var1, Object var2, Type var3, int var4) throws IOException {
      var2 = var1.out;
      if ((SerializerFeature.BrowserSecure.mask & var4) != 0 || var2.isEnabled(SerializerFeature.BrowserSecure.mask)) {
         var2.write(SECURITY_PREFIX);
      }

      var2.write(this.function);
      var2.write(40);

      for (int var6 = 0; var6 < this.parameters.size(); var6++) {
         if (var6 != 0) {
            var2.write(44);
         }

         var1.write(this.parameters.get(var6));
      }

      var2.write(41);
   }
}
