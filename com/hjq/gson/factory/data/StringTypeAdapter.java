package com.hjq.gson.factory.data;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

public class StringTypeAdapter extends TypeAdapter<String> {
   public String read(JsonReader var1) throws IOException {
      JsonToken var3 = var1.peek();
      int var2 = <unrepresentable>.$SwitchMap$com$google$gson$stream$JsonToken[var3.ordinal()];
      if (var2 == 1 || var2 == 2) {
         return var1.nextString();
      } else if (var2 == 3) {
         return Boolean.toString(var1.nextBoolean());
      } else if (var2 == 4) {
         var1.nextNull();
         return null;
      } else {
         var1.skipValue();
         StringBuilder var4 = new StringBuilder();
         var4.append("The current parser is of type String, but the data is of type ");
         var4.append(var3);
         throw new IllegalArgumentException(var4.toString());
      }
   }

   public void write(JsonWriter var1, String var2) throws IOException {
      var1.value(var2);
   }
}
