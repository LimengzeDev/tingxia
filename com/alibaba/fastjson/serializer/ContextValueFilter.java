package com.alibaba.fastjson.serializer;

public interface ContextValueFilter extends SerializeFilter {
   Object process(BeanContext var1, Object var2, String var3, Object var4);
}
