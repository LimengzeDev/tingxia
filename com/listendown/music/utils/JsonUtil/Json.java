package com.listendown.music.utils.JsonUtil;

import com.nmmedit.protect.NativeUtil;
import org.json.JSONArray;
import org.json.JSONObject;

public class Json {
   static {
      NativeUtil.classes2Init0(723);
   }

   public static native void addArr(Object var0, String var1, Object var2);

   public static native void addArrInArr(Object var0, Object var1);

   public static native void addArrInMember(Object var0, Variant var1);

   public static native void addArrInObj(Object var0, Object var1);

   public static native void addMember(Object var0, String var1, Variant var2);

   public static native void addObj(Object var0, String var1, Object var2);

   public static native String exportJsonArray(Object var0);

   public static native String exportJsonObj(Object var0);

   public static native JSONArray getArray(JSONObject var0, String var1);

   public static native JSONArray getArrayInArray(JSONArray var0, int var1);

   public static native int getArrayLength(JSONArray var0);

   public static native JSONObject getArrayObj(JSONArray var0, int var1);

   public static native String getArrayString(JSONArray var0, int var1);

   public static native boolean getBoolean(JSONObject var0, String var1);

   public static native int getInt(JSONObject var0, String var1);

   public static native JSONObject getObj(JSONObject var0, String var1);

   public static native int getObjLength(JSONObject var0);

   public static native String getString(JSONObject var0, String var1);

   public static native Object newArr();

   public static native JSONObject newJSONObject(String var0);

   public static native Object newObj();

   public static native boolean objIsExist(JSONObject var0, String var1);
}
