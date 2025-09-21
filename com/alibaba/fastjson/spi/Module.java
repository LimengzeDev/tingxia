package com.alibaba.fastjson.spi;

import com.alibaba.fastjson.parser.ParserConfig;
import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;
import com.alibaba.fastjson.serializer.ObjectSerializer;
import com.alibaba.fastjson.serializer.SerializeConfig;

public interface Module {
   ObjectDeserializer createDeserializer(ParserConfig var1, Class var2);

   ObjectSerializer createSerializer(SerializeConfig var1, Class var2);
}
