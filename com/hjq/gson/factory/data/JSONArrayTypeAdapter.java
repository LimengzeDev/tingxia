package com.hjq.gson.factory.data;

import com.google.gson.JsonElement;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import org.json.JSONArray;
import org.json.JSONException;

public class JSONArrayTypeAdapter extends TypeAdapter<JSONArray> {
   private static final TypeAdapter<JsonElement> PROXY = TypeAdapters.JSON_ELEMENT;

   public JSONArray read(JsonReader var1) throws IOException {
      JsonElement var3 = PROXY.read(var1);
      if (var3.isJsonArray()) {
         try {
            return new JSONArray(var3.toString());
         } catch (JSONException var2) {
            var2.printStackTrace();
         }
      }

      return null;
   }

   public void write(JsonWriter var1, JSONArray var2) throws IOException {
      if (var2 == null) {
         var1.nullValue();
      } else {
         TypeAdapter var3 = PROXY;
         var3.write(var1, var3.fromJson(var2.toString()));
      }
   }
}
