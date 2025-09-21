package com.umeng.umcrash;

import android.text.TextUtils;
import android.util.Log;
import com.uc.crashsdk.export.CustomLogInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public class UMCustomLogInfoBuilder {
   public static final String LINE_SEP = "\n";
   public static final String LOG_KEY_AC = "k_ac";
   public static final String LOG_KEY_CT = "k_ct";
   private static final String LOG_KEY_STACK_FUNC = "stackFunc";
   private static final String LOG_KEY_STACK_HASH = "stackHash";
   private static final String LOG_SECTION_SEP = "--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---";
   public static final String LOG_TYPE = "exception";
   private Map<String, String> kvInfoMap = new HashMap<>(20);
   private CustomLogInfo mCustomLogInfo;
   private List<String> sectionList = new ArrayList<>(5);
   private String stack;

   public UMCustomLogInfoBuilder(String var1) {
      this.mCustomLogInfo = new CustomLogInfo(new StringBuffer(), "exception");
      this.kvInfoMap.put("k_ct", "exception");
      this.kvInfoMap.put("k_ac", var1);
   }

   public UMCustomLogInfoBuilder addLogCat(boolean var1) {
      this.mCustomLogInfo.mAddLogcat = var1;
      return this;
   }

   public UMCustomLogInfoBuilder addSection(String var1) {
      this.sectionList.add(var1);
      return this;
   }

   public CustomLogInfo build() {
      StringBuffer var1 = new StringBuffer();

      for (Entry var3 : this.kvInfoMap.entrySet()) {
         var1.append((String)var3.getKey());
         var1.append(":");
         var1.append((String)var3.getValue());
         var1.append("\n");
      }

      if (!TextUtils.isEmpty(this.stack)) {
         var1.append(this.stack);
         var1.append("\n");
      }

      for (String var4 : this.sectionList) {
         var1.append("--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---");
         var1.append("\n");
         var1.append(var4);
         var1.append("\n");
      }

      this.mCustomLogInfo.mData = var1;
      return this.mCustomLogInfo;
   }

   public UMCustomLogInfoBuilder put(String var1, String var2) {
      if (!"k_ac".equals(var1) && !"k_ct".equals(var1)) {
         this.kvInfoMap.put(var1, var2);
         return this;
      } else {
         Log.w("crashsdk", "key can not be 'k_ac' and 'k_ct'");
         return this;
      }
   }

   public UMCustomLogInfoBuilder stack(String var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("Exception message:\nBack traces starts.\n");
      var2.append(var1);
      var2.append("Back traces ends.");
      this.stack = var2.toString();
      return this;
   }

   public UMCustomLogInfoBuilder stack(Throwable var1) {
      return this.stack(Log.getStackTraceString(var1));
   }

   public UMCustomLogInfoBuilder stackFunc(String var1) {
      this.kvInfoMap.put("stackFunc", var1);
      return this;
   }

   public UMCustomLogInfoBuilder stackHash(String var1) {
      this.kvInfoMap.put("stackHash", var1);
      return this;
   }

   public UMCustomLogInfoBuilder uploadNow(boolean var1) {
      this.mCustomLogInfo.mUploadNow = var1;
      return this;
   }
}
