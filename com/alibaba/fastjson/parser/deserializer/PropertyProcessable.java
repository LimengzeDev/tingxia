package com.alibaba.fastjson.parser.deserializer;

import java.lang.reflect.Type;

public interface PropertyProcessable extends ParseProcess {
   void apply(String var1, Object var2);

   Type getType(String var1);
}
