package com.hjq.gson.factory.data;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

public class DoubleTypeAdapter extends TypeAdapter<Double> {
   public Double read(JsonReader var1) throws IOException {
      JsonToken var3 = var1.peek();
      int var2 = <unrepresentable>.$SwitchMap$com$google$gson$stream$JsonToken[var3.ordinal()];
      if (var2 != 1) {
         if (var2 != 2) {
            if (var2 == 3) {
               var1.nextNull();
               return null;
            } else {
               var1.skipValue();
               StringBuilder var5 = new StringBuilder();
               var5.append("The current parser is of type Double, but the data is of type ");
               var5.append(var3);
               throw new IllegalArgumentException(var5.toString());
            }
         } else {
            String var4 = var1.nextString();
            return var4 != null && !"".equals(var4) ? Double.parseDouble(var4) : 0.0;
         }
      } else {
         return var1.nextDouble();
      }
   }

   public void write(JsonWriter var1, Double var2) throws IOException {
      var1.value(var2);
   }
}
