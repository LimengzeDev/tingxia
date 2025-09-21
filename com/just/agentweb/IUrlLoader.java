package com.just.agentweb;

import java.util.Map;

public interface IUrlLoader {
   HttpHeaders getHttpHeaders();

   void loadData(String var1, String var2, String var3);

   void loadDataWithBaseURL(String var1, String var2, String var3, String var4, String var5);

   void loadUrl(String var1);

   void loadUrl(String var1, Map<String, String> var2);

   void postUrl(String var1, byte[] var2);

   void reload();

   void stopLoading();
}
