package com.alibaba.fastjson.parser.deserializer;

import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.ParseContext;
import com.alibaba.fastjson.parser.ParserConfig;
import com.alibaba.fastjson.util.FieldInfo;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Map;
import java.util.zip.GZIPInputStream;

public class DefaultFieldDeserializer extends FieldDeserializer {
   protected boolean customDeserilizer;
   protected ObjectDeserializer fieldValueDeserilizer;

   public DefaultFieldDeserializer(ParserConfig var1, Class<?> var2, FieldInfo var3) {
      super(var2, var3);
      boolean var5 = false;
      this.customDeserilizer = false;
      JSONField var6 = var3.getAnnotation();
      if (var6 != null) {
         Class var7 = var6.deserializeUsing();
         boolean var4 = var5;
         if (var7 != null) {
            var4 = var5;
            if (var7 != Void.class) {
               var4 = true;
            }
         }

         this.customDeserilizer = var4;
      }
   }

   @Override
   public int getFastMatchToken() {
      ObjectDeserializer var1 = this.fieldValueDeserilizer;
      return var1 != null ? var1.getFastMatchToken() : 2;
   }

   public ObjectDeserializer getFieldValueDeserilizer(ParserConfig var1) {
      if (this.fieldValueDeserilizer == null) {
         JSONField var2 = this.fieldInfo.getAnnotation();
         if (var2 != null && var2.deserializeUsing() != Void.class) {
            Class var4 = var2.deserializeUsing();

            try {
               this.fieldValueDeserilizer = (ObjectDeserializer)var4.newInstance();
            } catch (Exception var3) {
               throw new JSONException("create deserializeUsing ObjectDeserializer error", var3);
            }
         } else {
            this.fieldValueDeserilizer = var1.getDeserializer(this.fieldInfo.fieldClass, this.fieldInfo.fieldType);
         }
      }

      return this.fieldValueDeserilizer;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   @Override
   public void parseField(DefaultJSONParser var1, Object var2, Type var3, Map<String, Object> var4) {
      if (this.fieldValueDeserilizer == null) {
         this.getFieldValueDeserilizer(var1.getConfig());
      }

      ObjectDeserializer var8 = this.fieldValueDeserilizer;
      Type var9 = this.fieldInfo.fieldType;
      ObjectDeserializer var7 = var8;
      Type var6 = var9;
      if (var3 instanceof ParameterizedType) {
         ParseContext var19 = var1.getContext();
         if (var19 != null) {
            var19.type = var3;
         }

         var7 = var8;
         var6 = var9;
         if (var9 != var3) {
            var3 = FieldInfo.getFieldType(this.clazz, var3, var9);
            var7 = var8;
            var6 = var3;
            if (var8 instanceof JavaObjectDeserializer) {
               var7 = var1.getConfig().getDeserializer(var3);
               var6 = var3;
            }
         }
      }

      Object var17;
      if (var7 instanceof JavaBeanDeserializer && this.fieldInfo.parserFeatures != 0) {
         var17 = ((JavaBeanDeserializer)var7).deserialze(var1, var6, this.fieldInfo.name, this.fieldInfo.parserFeatures);
      } else if ((this.fieldInfo.format != null || this.fieldInfo.parserFeatures != 0) && var7 instanceof ContextObjectDeserializer) {
         var17 = ((ContextObjectDeserializer)var7).deserialze(var1, var6, this.fieldInfo.name, this.fieldInfo.format, this.fieldInfo.parserFeatures);
      } else {
         var17 = var7.deserialze(var1, var6, this.fieldInfo.name);
      }

      var6 = var17;
      label58:
      if (var17 instanceof byte[]) {
         if (!"gzip".equals(this.fieldInfo.format)) {
            var6 = var17;
            if (!"gzip,base64".equals(this.fieldInfo.format)) {
               break label58;
            }
         }

         byte[] var21 = (byte[])var17;

         IOException var10000;
         label72: {
            try {
               ByteArrayInputStream var23 = new ByteArrayInputStream(var21);
               var17 = new GZIPInputStream(var23);
               var22 = new ByteArrayOutputStream();
            } catch (IOException var13) {
               var10000 = var13;
               boolean var10001 = false;
               break label72;
            }

            while (true) {
               int var5;
               try {
                  var24 = new byte[1024];
                  var5 = var17.read(var24);
               } catch (IOException var12) {
                  var10000 = var12;
                  boolean var25 = false;
                  break;
               }

               if (var5 == -1) {
                  try {
                     var6 = var22.toByteArray();
                     break label58;
                  } catch (IOException var10) {
                     var10000 = var10;
                     boolean var27 = false;
                     break;
                  }
               }

               if (var5 > 0) {
                  try {
                     var22.write(var24, 0, var5);
                  } catch (IOException var11) {
                     var10000 = var11;
                     boolean var26 = false;
                     break;
                  }
               }
            }
         }

         IOException var14 = var10000;
         throw new JSONException("unzip bytes error.", var14);
      }

      if (var1.getResolveStatus() == 1) {
         var2 = var1.getLastResolveTask();
         var2.fieldDeserializer = this;
         var2.ownerContext = var1.getContext();
         var1.setResolveStatus(0);
      } else if (var2 == null) {
         var4.put(this.fieldInfo.name, var6);
      } else {
         this.setValue(var2, var6);
      }
   }

   public void parseFieldUnwrapped(DefaultJSONParser var1, Object var2, Type var3, Map<String, Object> var4) {
      throw new JSONException("TODO");
   }
}
