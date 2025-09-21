package com.efs.sdk.base.http;

import com.efs.sdk.base.core.util.a.b;
import com.efs.sdk.base.core.util.b.a;
import java.util.ArrayList;
import java.util.List;

public class HttpEnv {
   private List<b<HttpResponse>> mHttpListenerList;
   private IHttpUtil mHttpUtil = a.a();

   private HttpEnv() {
      this.mHttpListenerList = new ArrayList<>(1);
   }

   public static HttpEnv getInstance() {
      return HttpEnv.SingletonHolder.INSTANCE;
   }

   public void addListener(AbsHttpListener var1) {
      this.mHttpListenerList.add(var1);
   }

   public List<b<HttpResponse>> getHttpListenerList() {
      return new ArrayList<>(this.mHttpListenerList);
   }

   public IHttpUtil getHttpUtil() {
      return this.mHttpUtil;
   }

   public void removeListener(AbsHttpListener var1) {
      this.mHttpListenerList.remove(var1);
   }

   public void setHttpUtil(IHttpUtil var1) {
      this.mHttpUtil = var1;
   }

   static class SingletonHolder {
      private static final HttpEnv INSTANCE = new HttpEnv();

      private SingletonHolder() {
      }
   }
}
