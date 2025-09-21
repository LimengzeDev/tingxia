package com.alibaba.fastjson.parser;

@Deprecated
public class DefaultExtJSONParser extends DefaultJSONParser {
   public DefaultExtJSONParser(String var1) {
      this(var1, ParserConfig.getGlobalInstance());
   }

   public DefaultExtJSONParser(String var1, ParserConfig var2) {
      super(var1, var2);
   }

   public DefaultExtJSONParser(String var1, ParserConfig var2, int var3) {
      super(var1, var2, var3);
   }

   public DefaultExtJSONParser(char[] var1, int var2, ParserConfig var3, int var4) {
      super(var1, var2, var3, var4);
   }
}
