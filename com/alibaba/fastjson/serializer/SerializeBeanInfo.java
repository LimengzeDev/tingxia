package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.annotation.JSONType;
import com.alibaba.fastjson.util.FieldInfo;

public class SerializeBeanInfo {
   protected final Class<?> beanType;
   protected int features;
   protected final FieldInfo[] fields;
   protected final JSONType jsonType;
   protected final FieldInfo[] sortedFields;
   protected final String typeKey;
   protected final String typeName;

   public SerializeBeanInfo(Class<?> var1, JSONType var2, String var3, String var4, int var5, FieldInfo[] var6, FieldInfo[] var7) {
      this.beanType = var1;
      this.jsonType = var2;
      this.typeName = var3;
      this.typeKey = var4;
      this.features = var5;
      this.fields = var6;
      this.sortedFields = var7;
   }
}
