package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSONException;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;

public class EnumSerializer implements ObjectSerializer {
   public static final EnumSerializer instance = new EnumSerializer();
   private final Member member;

   public EnumSerializer() {
      this.member = null;
   }

   public EnumSerializer(Member var1) {
      this.member = var1;
   }

   @Override
   public void write(JSONSerializer var1, Object var2, Object var3, Type var4, int var5) throws IOException {
      var3 = this.member;
      if (var3 == null) {
         var1.out.writeEnum((Enum<?>)var2);
      } else {
         try {
            if (var3 instanceof Field) {
               var2 = ((Field)var3).get(var2);
            } else {
               var2 = ((Method)var3).invoke(var2);
            }
         } catch (Exception var6) {
            throw new JSONException("getEnumValue error", var6);
         }

         var1.write(var2);
      }
   }
}
