package com.drake.net.utils

import java.security.cert.CertificateException
import java.security.cert.X509Certificate
import javax.net.ssl.HostnameVerifier
import javax.net.ssl.SSLSession
import javax.net.ssl.X509TrustManager

object Https private constructor() {
   @JvmStatic
   public Https INSTANCE = new Https();

   public final var UnSafeHostnameVerifier: HostnameVerifier = Https$$ExternalSyntheticLambda0.INSTANCE
      internal set
   public final var UnSafeTrustManager: X509TrustManager = (new X509TrustManager() {
      @Override
      public void checkClientTrusted(X509Certificate[] var1, java.lang.String var2) throws CertificateException {
      }

      @Override
      public void checkServerTrusted(X509Certificate[] var1, java.lang.String var2) throws CertificateException {
      }

      @Override
      public X509Certificate[] getAcceptedIssuers() {
         return new X509Certificate[0];
      }
   }) as X509TrustManager
      internal set


   @JvmStatic
   fun `UnSafeHostnameVerifier$lambda-0`(var0: java.lang.String, var1: SSLSession): Boolean {
      return true;
   }
}
