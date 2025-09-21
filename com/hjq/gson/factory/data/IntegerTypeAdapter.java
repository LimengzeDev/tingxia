package com.hjq.gson.factory.data;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.math.BigDecimal;

public class IntegerTypeAdapter extends TypeAdapter<Integer> {
   public Integer read(JsonReader var1) throws IOException {
      JsonToken var3 = var1.peek();
      int var2 = <unrepresentable>.$SwitchMap$com$google$gson$stream$JsonToken[var3.ordinal()];
      if (var2 != 1) {
         if (var2 != 2) {
            if (var2 == 3) {
               var1.nextNull();
               return null;
            } else {
               var1.skipValue();
               StringBuilder var6 = new StringBuilder();
               var6.append("The current parser is of type Integer, but the data is of type ");
               var6.append(var3);
               throw new IllegalArgumentException(var6.toString());
            }
         } else {
            String var9 = var1.nextString();
            if (var9 != null && !"".equals(var9)) {
               try {
                  var2 = Integer.parseInt(var9);
               } catch (NumberFormatException var4) {
                  return (int)new BigDecimal(var9).floatValue();
               }

               return var2;
            } else {
               return 0;
            }
         }
      } else {
         try {
            var2 = var1.nextInt();
         } catch (NumberFormatException var5) {
            return (int)var1.nextDouble();
         }

         return var2;
      }
   }

   public void write(JsonWriter var1, Integer var2) throws IOException {
      var1.value(var2);
   }
}
