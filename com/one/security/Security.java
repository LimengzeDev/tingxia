package com.one.security;

import android.content.Context;
import com.one.security.call.InitCall;
import com.one.security.encrypt.Encrypt;
import com.one.security.http.Http;
import com.one.security.util.Logger;
import com.xieqing.yfoo.nativesecurity.SecurityJNI;

public class Security {
   private static Security sSecurity = new Security();
   private Context mContext;
   private Encrypt mEncrypt;
   private Http mHttp;
   private boolean mIsInit;

   public static Security getInstance() {
      return sSecurity;
   }

   public Context getContext() {
      return this.mContext;
   }

   public Encrypt getEncrypt() {
      if (this.mEncrypt == null) {
         this.mEncrypt = new Encrypt();
      }

      return this.mEncrypt;
   }

   public Http getHttp() {
      if (this.mHttp == null) {
         this.mHttp = new Http();
      }

      return this.mHttp;
   }

   public void init(Context var1) {
      this.init(var1, null);
   }

   public void init(Context var1, InitCall var2) {
      this.mContext = var1;
      if (this.mIsInit) {
         if (var2 != null) {
            var2.finish();
         }
      } else {
         this.mIsInit = true;
         SecurityJNI.nativeInit(var1);
         Logger.d("init finish");
         Http.init();
         if (var2 != null) {
            var2.finish();
         }
      }
   }

   public boolean isInit() {
      return this.mIsInit;
   }

   public String nativeGET(String var1, boolean var2) {
      return SecurityJNI.nativeGET(var1, var2);
   }
}
