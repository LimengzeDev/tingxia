package com.alibaba.fastjson.parser.deserializer;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.util.TypeUtils;
import java.lang.reflect.Array;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.List;
import java.util.Map;

public final class ResolveFieldDeserializer extends FieldDeserializer {
   private final Collection collection;
   private final int index;
   private final Object key;
   private final List list;
   private final Map map;
   private final DefaultJSONParser parser;

   public ResolveFieldDeserializer(DefaultJSONParser var1, List var2, int var3) {
      super(null, null);
      this.parser = var1;
      this.index = var3;
      this.list = var2;
      this.key = null;
      this.map = null;
      this.collection = null;
   }

   public ResolveFieldDeserializer(Collection var1) {
      super(null, null);
      this.parser = null;
      this.index = -1;
      this.list = null;
      this.key = null;
      this.map = null;
      this.collection = var1;
   }

   public ResolveFieldDeserializer(Map var1, Object var2) {
      super(null, null);
      this.parser = null;
      this.index = -1;
      this.list = null;
      this.key = var2;
      this.map = var1;
      this.collection = null;
   }

   @Override
   public void parseField(DefaultJSONParser var1, Object var2, Type var3, Map<String, Object> var4) {
   }

   @Override
   public void setValue(Object var1, Object var2) {
      var1 = this.map;
      if (var1 != null) {
         var1.put(this.key, var2);
      } else {
         var1 = this.collection;
         if (var1 != null) {
            var1.add(var2);
         } else {
            this.list.set(this.index, var2);
            List var7 = this.list;
            if (var7 instanceof JSONArray) {
               JSONArray var4 = (JSONArray)var7;
               Object var3 = var4.getRelatedArray();
               if (var3 != null && Array.getLength(var3) > this.index) {
                  var1 = var2;
                  if (var4.getComponentType() != null) {
                     var1 = TypeUtils.cast(var2, var4.getComponentType(), this.parser.getConfig());
                  }

                  Array.set(var3, this.index, var1);
               }
            }
         }
      }
   }
}
