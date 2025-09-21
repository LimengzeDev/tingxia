package com.hjq.gson.factory.data;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

public class BooleanTypeAdapter extends TypeAdapter<Boolean> {
   public Boolean read(JsonReader var1) throws IOException {
      JsonToken var4 = var1.peek();
      int var2 = <unrepresentable>.$SwitchMap$com$google$gson$stream$JsonToken[var4.ordinal()];
      boolean var3 = true;
      if (var2 != 1) {
         if (var2 != 2) {
            if (var2 != 3) {
               if (var2 == 4) {
                  var1.nextNull();
                  return null;
               } else {
                  var1.skipValue();
                  StringBuilder var6 = new StringBuilder();
                  var6.append("The current parser is of type Boolean, but the data is of type ");
                  var6.append(var4);
                  throw new IllegalArgumentException(var6.toString());
               }
            } else {
               if (var1.nextInt() == 0) {
                  var3 = false;
               }

               return var3;
            }
         } else {
            String var5 = var1.nextString();
            if (String.valueOf(true).equalsIgnoreCase(var5)) {
               return true;
            } else if (String.valueOf(false).equalsIgnoreCase(var5)) {
               return false;
            } else {
               StringBuilder var7 = new StringBuilder();
               var7.append("Data parsing failed, unable to convert ");
               var7.append(var5);
               var7.append(" to boolean type");
               throw new IllegalArgumentException(var7.toString());
            }
         }
      } else {
         return var1.nextBoolean();
      }
   }

   public void write(JsonWriter var1, Boolean var2) throws IOException {
      var1.value(var2);
   }
}
