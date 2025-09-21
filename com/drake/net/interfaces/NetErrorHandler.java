package com.drake.net.interfaces

import android.view.View
import com.drake.net.Net
import com.drake.net.NetConfig
import com.drake.net.R
import com.drake.net.exception.ConvertException
import com.drake.net.exception.DownloadFileException
import com.drake.net.exception.HttpFailureException
import com.drake.net.exception.NetConnectException
import com.drake.net.exception.NetException
import com.drake.net.exception.NetSocketTimeoutException
import com.drake.net.exception.NoCacheException
import com.drake.net.exception.RequestParamsException
import com.drake.net.exception.ResponseException
import com.drake.net.exception.ServerResponseException
import com.drake.net.exception.URLParseException
import com.drake.net.utils.TipUtils
import java.net.UnknownHostException

interface NetErrorHandler {
   @JvmStatic
   NetErrorHandler.DEFAULT DEFAULT = NetErrorHandler.DEFAULT.$$INSTANCE;

   public open fun onError(e: Throwable) {
   }

   public open fun onStateError(e: Throwable, view: View) {
   }

   companion object DEFAULT private constructor() : NetErrorHandler {
      @JvmStatic
      NetErrorHandler.DEFAULT $$INSTANCE = new NetErrorHandler.DEFAULT();


      override fun onError(var1: java.lang.Throwable) {
         NetErrorHandler.DefaultImpls.onError(this, var1);
      }

      override fun onStateError(var1: java.lang.Throwable, var2: View) {
         NetErrorHandler.DefaultImpls.onStateError(this, var1, var2);
      }
   }

   // $VF: Class flags could not be determined
   internal class DefaultImpls {
      @JvmStatic
      fun onError(var0: NetErrorHandler, var1: java.lang.Throwable) {
         var var2: java.lang.String;
         if (var1 is UnknownHostException) {
            var2 = NetConfig.INSTANCE.getApp().getString(R.string.net_host_error);
         } else if (var1 is URLParseException) {
            var2 = NetConfig.INSTANCE.getApp().getString(R.string.net_url_error);
         } else if (var1 is NetConnectException) {
            var2 = NetConfig.INSTANCE.getApp().getString(R.string.net_connect_error);
         } else if (var1 is NetSocketTimeoutException) {
            var2 = NetConfig.INSTANCE.getApp().getString(R.string.net_connect_timeout_error, new Object[]{var1.getMessage()});
         } else if (var1 is DownloadFileException) {
            var2 = NetConfig.INSTANCE.getApp().getString(R.string.net_download_error);
         } else if (var1 is ConvertException) {
            var2 = NetConfig.INSTANCE.getApp().getString(R.string.net_parse_error);
         } else if (var1 is RequestParamsException) {
            var2 = NetConfig.INSTANCE.getApp().getString(R.string.net_request_error);
         } else if (var1 is ServerResponseException) {
            var2 = NetConfig.INSTANCE.getApp().getString(R.string.net_server_error);
         } else if (var1 is NullPointerException) {
            var2 = NetConfig.INSTANCE.getApp().getString(R.string.net_null_error);
         } else if (var1 is NoCacheException) {
            var2 = NetConfig.INSTANCE.getApp().getString(R.string.net_no_cache_error);
         } else if (var1 is ResponseException) {
            var2 = var1.getMessage();
         } else if (var1 is HttpFailureException) {
            var2 = NetConfig.INSTANCE.getApp().getString(R.string.request_failure);
         } else if (var1 is NetException) {
            var2 = NetConfig.INSTANCE.getApp().getString(R.string.net_error);
         } else {
            var2 = NetConfig.INSTANCE.getApp().getString(R.string.net_other_error);
         }

         Net.debug(var1);
         TipUtils.toast(var2);
      }

      @JvmStatic
      fun onStateError(var0: NetErrorHandler, var1: java.lang.Throwable, var2: View) {
         var var5: Boolean;
         if (var1 is ConvertException) {
            var5 = true;
         } else {
            var5 = var1 is RequestParamsException;
         }

         if (var5) {
            var5 = true;
         } else {
            var5 = var1 is ResponseException;
         }

         if (var5) {
            var5 = true;
         } else {
            var5 = var1 is NullPointerException;
         }

         if (var5) {
            var0.onError(var1);
         } else {
            Net.debug(var1);
         }
      }
   }
}
