package com.hjq.gson.factory;

import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonToken;

public interface ParseExceptionCallback {
   void onParseListItemException(TypeToken<?> var1, String var2, JsonToken var3);

   void onParseMapItemException(TypeToken<?> var1, String var2, String var3, JsonToken var4);

   void onParseObjectException(TypeToken<?> var1, String var2, JsonToken var3);
}
