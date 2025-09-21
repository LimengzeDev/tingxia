package com.hjq.gson.factory.data;

import com.google.gson.JsonElement;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;

public class JSONObjectTypeAdapter extends TypeAdapter<JSONObject> {
   private static final TypeAdapter<JsonElement> PROXY = TypeAdapters.JSON_ELEMENT;

   public JSONObject read(JsonReader var1) throws IOException {
      JsonElement var3 = PROXY.read(var1);
      if (var3.isJsonObject()) {
         try {
            return new JSONObject(var3.toString());
         } catch (JSONException var2) {
            var2.printStackTrace();
         }
      }

      return null;
   }

   public void write(JsonWriter var1, JSONObject var2) throws IOException {
      if (var2 == null) {
         var1.nullValue();
      } else {
         TypeAdapter var3 = PROXY;
         var3.write(var1, var3.fromJson(var2.toString()));
      }
   }
}
