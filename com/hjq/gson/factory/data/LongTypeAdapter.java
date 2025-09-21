package com.hjq.gson.factory.data;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.math.BigDecimal;

public class LongTypeAdapter extends TypeAdapter<Long> {
   public Long read(JsonReader var1) throws IOException {
      JsonToken var5 = var1.peek();
      int var2 = <unrepresentable>.$SwitchMap$com$google$gson$stream$JsonToken[var5.ordinal()];
      if (var2 != 1) {
         if (var2 != 2) {
            if (var2 == 3) {
               var1.nextNull();
               return null;
            } else {
               var1.skipValue();
               StringBuilder var8 = new StringBuilder();
               var8.append("The current parser is of type Long, but the data is of type ");
               var8.append(var5);
               throw new IllegalArgumentException(var8.toString());
            }
         } else {
            String var10 = var1.nextString();
            if (var10 != null && !"".equals(var10)) {
               long var9;
               try {
                  var9 = Long.parseLong(var10);
               } catch (NumberFormatException var6) {
                  return new BigDecimal(var10).longValue();
               }

               return var9;
            } else {
               return 0L;
            }
         }
      } else {
         long var3;
         try {
            var3 = var1.nextLong();
         } catch (NumberFormatException var7) {
            return new BigDecimal(var1.nextString()).longValue();
         }

         return var3;
      }
   }

   public void write(JsonWriter var1, Long var2) throws IOException {
      var1.value(var2);
   }
}
