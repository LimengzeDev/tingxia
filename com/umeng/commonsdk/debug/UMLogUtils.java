package com.umeng.commonsdk.debug;

public class UMLogUtils {
   public static String makeUrl(String var0) {
      StringBuilder var1 = new StringBuilder();
      var1.append("https://developer.umeng.com/docs/66632/detail/");
      var1.append(var0);
      var1.append("?um_channel=sdk");
      return var1.toString();
   }
}
