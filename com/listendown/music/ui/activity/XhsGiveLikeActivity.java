package com.listendown.music.ui.activity

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.MenuItem
import android.view.View
import android.webkit.ConsoleMessage
import android.webkit.JavascriptInterface
import android.webkit.ValueCallback
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebChromeClient.FileChooserParams
import androidx.core.view.WindowInsetsCompat
import com.listendown.music.plus.databinding.ActivityXhsGiveLikeBinding
import com.listendown.music.ui.base.BaseActivity
import com.lxj.xpopup.core.BasePopupView
import com.nmmedit.protect.NativeUtil
import java.util.HashMap
import kotlin.jvm.functions.Function0

class XhsGiveLikeActivity : BaseActivity {
   @JvmStatic
   public XhsGiveLikeActivity.Companion Companion = new XhsGiveLikeActivity.Companion(null);
   @JvmStatic
   private Function0<Unit> sOnGiveLike = <unrepresentable>.INSTANCE;

   private final lateinit var binding: ActivityXhsGiveLikeBinding
   private final val loadedUrls: HashMap<String, Boolean> = new HashMap()
   private final val mWebChromeClient: WebChromeClient = (new WebChromeClient(this) {
      final XhsGiveLikeActivity this$0;

      static {
         NativeUtil.classes2Init0(400);
      }

      {
         this.this$0 = var1;
      }

      public native boolean onConsoleMessage(ConsoleMessage var1);

      public native void onProgressChanged(WebView var1, int var2);

      public native void onReceivedTitle(WebView var1, java.lang.String var2);

      public native boolean onShowFileChooser(WebView var1, ValueCallback<Uri[]> var2, FileChooserParams var3);
   }) as WebChromeClient
   private final lateinit var uploadMessage: ValueCallback<Uri>
   private final var uploadMessageAboveL: ValueCallback<Array<Uri>>?

   @JvmStatic
   fun {
      NativeUtil.classes2Init0(152);
   }


   private fun onActivityResultAboveL(requestCode: Int, resultCode: Int, intent: Intent?) {
   }

   @JvmStatic
   fun `onCreate$lambda-0`(var0: View, var1: WindowInsetsCompat): WindowInsetsCompat

   @JvmStatic
   fun `onCreate$lambda-1`(var0: XhsGiveLikeActivity, var1: View)

   @JvmStatic
   fun `onCreate$lambda-2`(var0: XhsGiveLikeActivity, var1: MenuItem): Boolean

   private fun openImageChooserActivity() {
   }

   @JvmStatic
   fun `openXhsApp$lambda-3`(var0: BasePopupView, var1: XhsGiveLikeActivity)

   private fun setupWebView() {
   }

   @JvmStatic
   fun start(var0: Context, var1: () -> Unit)

   @Deprecated(message = "Deprecated in Java")
   protected open fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
   }

   @Deprecated(message = "Deprecated in Java")
   public open fun onBackPressed() {
   }

   protected override fun onCreate(savedInstanceState: Bundle?) {
   }

   public open fun onMenuItemClick(item: MenuItem?): Boolean {
   }

   public fun openXhsApp(text: String) {
   }

   companion object Companion private constructor() {
      public final var sOnGiveLike: () -> Unit
         internal set

      @JvmStatic
      fun {
         NativeUtil.classes2Init0(74);
      }


      public fun start(context: Context, onGiveLike: () -> Unit) {
      }
   }

   inner class WebAppInterface internal constructor(mContext: Context) {
      XhsGiveLikeActivity this$0;

      private final var mContext: Context

      @JvmStatic
      fun {
         NativeUtil.classes2Init0(890);
      }

      init {
         this.this$0 = var1;
         this.mContext = var2;
      }

      @JavascriptInterface
      public fun openApp(text: String) {
      }

      @JavascriptInterface
      public fun showToast(toast: String?) {
      }

      @JavascriptInterface
      public fun success() {
      }
   }
}
