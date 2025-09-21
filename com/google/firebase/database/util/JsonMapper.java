package com.google.firebase.database.util;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONStringer;
import org.json.JSONTokener;

public class JsonMapper {
   public static Map<String, Object> parseJson(String var0) throws IOException {
      try {
         JSONObject var1 = new JSONObject(var0);
         return unwrapJsonObject(var1);
      } catch (JSONException var2) {
         throw new IOException(var2);
      }
   }

   public static Object parseJsonValue(String var0) throws IOException {
      try {
         JSONTokener var1 = new JSONTokener(var0);
         return unwrapJson(var1.nextValue());
      } catch (JSONException var2) {
         throw new IOException(var2);
      }
   }

   public static String serializeJson(Map<String, Object> var0) throws IOException {
      return serializeJsonValue(var0);
   }

   public static String serializeJsonValue(Object var0) throws IOException {
      if (var0 == null) {
         return "null";
      } else if (var0 instanceof String) {
         return JSONObject.quote(var0);
      } else if (var0 instanceof Number) {
         try {
            return JSONObject.numberToString((Number)var0);
         } catch (JSONException var2) {
            throw new IOException("Could not serialize number", var2);
         }
      } else if (var0 instanceof Boolean) {
         if ((Boolean)var0) {
            var0 = "true";
         } else {
            var0 = "false";
         }

         return var0;
      } else {
         try {
            JSONStringer var1 = new JSONStringer();
            serializeJsonValue(var0, var1);
            return var1.toString();
         } catch (JSONException var3) {
            throw new IOException("Failed to serialize JSON", var3);
         }
      }
   }

   private static void serializeJsonValue(Object var0, JSONStringer var1) throws IOException, JSONException {
      if (var0 instanceof Map) {
         var1.object();

         for (Entry var2 : ((Map)var0).entrySet()) {
            var1.key((String)var2.getKey());
            serializeJsonValue(var2.getValue(), var1);
         }

         var1.endObject();
      } else if (var0 instanceof Collection) {
         var0 = var0;
         var1.array();
         Iterator var5 = var0.iterator();

         while (var5.hasNext()) {
            serializeJsonValue(var5.next(), var1);
         }

         var1.endArray();
      } else {
         var1.value(var0);
      }
   }

   private static Object unwrapJson(Object var0) throws JSONException {
      if (var0 instanceof JSONObject) {
         return unwrapJsonObject((JSONObject)var0);
      } else if (var0 instanceof JSONArray) {
         return unwrapJsonArray((JSONArray)var0);
      } else {
         Object var1 = var0;
         if (var0.equals(JSONObject.NULL)) {
            var1 = null;
         }

         return var1;
      }
   }

   private static List<Object> unwrapJsonArray(JSONArray var0) throws JSONException {
      ArrayList var2 = new ArrayList(var0.length());

      for (int var1 = 0; var1 < var0.length(); var1++) {
         var2.add(unwrapJson(var0.get(var1)));
      }

      return var2;
   }

   private static Map<String, Object> unwrapJsonObject(JSONObject var0) throws JSONException {
      HashMap var2 = new HashMap(var0.length());
      Iterator var1 = var0.keys();

      while (var1.hasNext()) {
         String var3 = (String)var1.next();
         var2.put(var3, unwrapJson(var0.get(var3)));
      }

      return var2;
   }
}
