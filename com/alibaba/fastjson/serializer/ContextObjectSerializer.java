package com.alibaba.fastjson.serializer;

import java.io.IOException;

public interface ContextObjectSerializer extends ObjectSerializer {
   void write(JSONSerializer var1, Object var2, BeanContext var3) throws IOException;
}
