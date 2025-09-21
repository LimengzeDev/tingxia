package com.listendown.music.api

import android.content.Context
import android.webkit.WebView
import com.nmmedit.protect.NativeUtil
import okhttp3.OkHttpClient
import okhttp3.OkHttpClient.Builder

object Http302Utils private constructor() {
   @JvmStatic
   public Http302Utils INSTANCE = new Http302Utils();

   private final val client: OkHttpClient = new Builder().followRedirects(false).build()

   @JvmStatic
   fun {
      NativeUtil.classes2Init0(101);
   }


   private fun followRedirects(url: String, callback: (String?) -> Unit) {
   }

   private fun loadUrlWithRedirects(webView: WebView, url: String, callback: (String?) -> Unit) {
   }

   private fun setupWebView(webView: WebView) {
   }

   public fun executeRequest(context: Context, url: String, callback: (String?) -> Unit) {
   }

   public fun executeRequest(url: String, callback: (String?) -> Unit) {
   }

   public fun isUrlAccessible(urlString: String): Boolean {
   }
}
