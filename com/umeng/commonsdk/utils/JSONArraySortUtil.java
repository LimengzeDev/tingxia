package com.umeng.commonsdk.utils;

import java.util.Comparator;
import org.json.JSONException;
import org.json.JSONObject;

public class JSONArraySortUtil implements Comparator<JSONObject> {
   private String mCompareKey;

   public int compare(JSONObject var1, JSONObject var2) {
      long var3;
      long var5;
      try {
         var3 = var1.getLong(this.mCompareKey);
         var5 = var2.getLong(this.mCompareKey);
      } catch (JSONException var7) {
         var7.printStackTrace();
         return 0;
      }

      return (int)(var3 - var5);
   }

   public void setCompareKey(String var1) {
      this.mCompareKey = var1;
   }
}
