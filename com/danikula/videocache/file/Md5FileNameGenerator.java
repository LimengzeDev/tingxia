package com.danikula.videocache.file;

import android.text.TextUtils;
import com.danikula.videocache.ProxyCacheUtils;

public class Md5FileNameGenerator implements FileNameGenerator {
   private static final int MAX_EXTENSION_LENGTH = 4;

   private String getExtension(String var1) {
      int var2 = var1.lastIndexOf(46);
      int var3 = var1.lastIndexOf(47);
      if (var2 != -1 && var2 > var3 && var2 + 2 + 4 > var1.length()) {
         var1 = var1.substring(var2 + 1, var1.length());
      } else {
         var1 = "";
      }

      return var1;
   }

   @Override
   public String generate(String var1) {
      String var2 = this.getExtension(var1);
      var1 = ProxyCacheUtils.computeMD5(var1);
      if (!TextUtils.isEmpty(var2)) {
         StringBuilder var3 = new StringBuilder();
         var3.append(var1);
         var3.append(".");
         var3.append(var2);
         var1 = var3.toString();
      }

      return var1;
   }
}
