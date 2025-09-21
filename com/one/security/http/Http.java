package com.one.security.http;

import android.os.Looper;
import android.text.TextUtils;
import com.one.security.Security;
import com.one.security.http.call.ResponseCall;
import com.one.security.http.entity.ResponseData;
import com.one.security.http.util.Utils;
import com.one.security.util.Logger;
import com.one.security.util.UiKit;
import com.xieqing.yfoo.nativesecurity.SecurityJNI;
import java.util.HashMap;

public class Http {
   private static boolean isInit;

   public static void init() {
      isInit = true;
   }

   public void get(String var1, ResponseCall var2) {
      this.get(var1, new HashMap<>(), false, false, var2);
   }

   public void get(String var1, HashMap<String, String> var2, boolean var3, boolean var4, ResponseCall var5) {
      this.get(var1, var2, true, var3, var4, var5);
   }

   public void get(String var1, HashMap<String, String> var2, boolean var3, boolean var4, boolean var5, ResponseCall var6) {
      if (isInit) {
         StringBuilder var7 = new StringBuilder();
         var7.append("get thread：");
         var7.append(Thread.currentThread().getName());
         Logger.d(var7.toString());
         if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            new Thread(new Http$$ExternalSyntheticLambda1(this, var1, var2, var3, var4, var5, var6)).start();
         } else {
            this.startGet(var1, var2, var3, var4, var5, var6);
         }
      } else {
         Logger.e("nativeInit not init");
      }
   }

   public void getAndDecrypt(String var1, ResponseCall var2) {
      this.get(var1, new HashMap<>(), true, false, var2);
   }

   public void getAndDecryptCallUi(String var1, ResponseCall var2) {
      this.get(var1, new HashMap<>(), true, true, var2);
   }

   public void getCallUi(String var1, ResponseCall var2) {
      this.get(var1, new HashMap<>(), false, true, var2);
   }

   public void post(String var1, String var2, ResponseCall var3) {
      this.post(var1, var2, new HashMap<>(), false, false, var3);
   }

   public void post(String var1, String var2, HashMap<String, String> var3, boolean var4, boolean var5, ResponseCall var6) {
      this.post(var1, var2, var3, true, var4, var5, var6);
   }

   public void post(String var1, String var2, HashMap<String, String> var3, boolean var4, boolean var5, boolean var6, ResponseCall var7) {
      if (isInit) {
         StringBuilder var8 = new StringBuilder();
         var8.append("post thread：");
         var8.append(Thread.currentThread().getName());
         Logger.d(var8.toString());
         if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            new Thread(new Http$$ExternalSyntheticLambda0(this, var1, var2, var3, var4, var5, var6, var7)).start();
         } else {
            this.startPost(var1, var2, var3, var4, var5, var6, var7);
         }
      } else {
         Logger.e("nativeInit not init");
      }
   }

   public void postAndDecrypt(String var1, String var2, ResponseCall var3) {
      this.post(var1, var2, new HashMap<>(), true, false, var3);
   }

   public void postAndDecryptCallUi(String var1, String var2, ResponseCall var3) {
      this.post(var1, var2, new HashMap<>(), true, true, var3);
   }

   public void postCallUi(String var1, String var2, ResponseCall var3) {
      this.post(var1, var2, new HashMap<>(), false, true, var3);
   }

   public void startGet(String var1, HashMap<String, String> var2, boolean var3, boolean var4, boolean var5, ResponseCall var6) {
      StringBuilder var7 = new StringBuilder();
      var7.append("startGet thread：");
      var7.append(Thread.currentThread().getName());
      Logger.d(var7.toString());
      ResponseData var8 = Utils.getResponseData(SecurityJNI.nativeGETWithHeader(var1, var2, var3));
      if (var4 && var8.getCode() == 200 && !TextUtils.isEmpty(var8.getSrc())) {
         var8.setSrc(Security.getInstance().getEncrypt().decrypt(var8.getSrc()));
      }

      if (var6 != null) {
         if (var5) {
            UiKit.post(new Http$$ExternalSyntheticLambda2(var6, var8));
         } else {
            var6.onResponse(Utils.isResponseSucceed(var8.getCode()), var8);
         }
      }
   }

   public void startPost(String var1, String var2, HashMap<String, String> var3, boolean var4, boolean var5, boolean var6, ResponseCall var7) {
      StringBuilder var8 = new StringBuilder();
      var8.append("startPost thread：");
      var8.append(Thread.currentThread().getName());
      Logger.d(var8.toString());
      ResponseData var9 = Utils.getResponseData(SecurityJNI.nativePOSTWithHeader(var1, var2, var3, var4));
      if (var5 && var9.getCode() == 200 && !TextUtils.isEmpty(var9.getSrc())) {
         var9.setSrc(Security.getInstance().getEncrypt().decrypt(var9.getSrc()));
      }

      if (var7 != null) {
         if (var6) {
            UiKit.post(new Http$$ExternalSyntheticLambda3(var7, var9));
         } else {
            var7.onResponse(Utils.isResponseSucceed(var9.getCode()), var9);
         }
      }
   }
}
