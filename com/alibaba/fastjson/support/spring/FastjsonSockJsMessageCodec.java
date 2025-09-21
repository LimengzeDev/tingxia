package com.alibaba.fastjson.support.spring;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.serializer.JSONSerializer;
import com.alibaba.fastjson.serializer.SerializeWriter;
import java.io.IOException;
import java.io.InputStream;
import org.springframework.web.socket.sockjs.frame.AbstractSockJsMessageCodec;

public class FastjsonSockJsMessageCodec extends AbstractSockJsMessageCodec {
   protected char[] applyJsonQuoting(String var1) {
      SerializeWriter var2 = new SerializeWriter();

      try {
         JSONSerializer var3 = new JSONSerializer(var2);
         var3.write(var1);
         var6 = var2.toCharArrayForSpringWebSocket();
      } finally {
         var2.close();
      }

      return var6;
   }

   public String[] decode(String var1) throws IOException {
      return JSON.parseObject(var1, String[].class);
   }

   public String[] decodeInputStream(InputStream var1) throws IOException {
      return JSON.parseObject(var1, String[].class);
   }
}
