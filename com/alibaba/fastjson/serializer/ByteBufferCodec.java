package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;
import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.Buffer;
import java.nio.ByteBuffer;

public class ByteBufferCodec implements ObjectSerializer, ObjectDeserializer {
   public static final ByteBufferCodec instance = new ByteBufferCodec();

   @Override
   public <T> T deserialze(DefaultJSONParser var1, Type var2, Object var3) {
      return (T)var1.parseObject(ByteBufferCodec.ByteBufferBean.class).byteBuffer();
   }

   @Override
   public int getFastMatchToken() {
      return 14;
   }

   @Override
   public void write(JSONSerializer var1, Object var2, Object var3, Type var4, int var5) throws IOException {
      var3 = (ByteBuffer)var2;
      var2 = var3.array();
      SerializeWriter var6 = var1.out;
      var6.write(123);
      var6.writeFieldName("array");
      var6.writeByteArray(var2);
      var6.writeFieldValue(',', "limit", var3.limit());
      var6.writeFieldValue(',', "position", var3.position());
      var6.write(125);
   }

   public static class ByteBufferBean {
      public byte[] array;
      public int limit;
      public int position;

      public ByteBuffer byteBuffer() {
         ByteBuffer var1 = ByteBuffer.wrap(this.array);
         ((Buffer)var1).limit(this.limit);
         ((Buffer)var1).position(this.position);
         return var1;
      }
   }
}
