package com.listendown.music.ui.activity

import android.content.Context
import android.os.Bundle
import android.view.MenuItem
import android.webkit.JavascriptInterface
import com.listendown.music.ui.base.MusicBaseActivity
import com.nmmedit.protect.NativeUtil
import kotlin.jvm.functions.Function0

class VideoPlayerActivity : MusicBaseActivity {
   @JvmStatic
   public VideoPlayerActivity.Companion Companion = new VideoPlayerActivity.Companion(null);
   @JvmStatic
   private Function0<Unit> onDownload = <unrepresentable>.INSTANCE;

   @JvmStatic
   fun {
      NativeUtil.classes2Init0(429);
   }


   @JvmStatic
   fun playVideo(var0: Context, var1: java.lang.String, var2: java.lang.String, var3: () -> Unit)

   protected override fun onCreate(savedInstanceState: Bundle?) {
   }

   public open fun onMenuItemClick(item: MenuItem?): Boolean {
   }

   companion object Companion private constructor() {
      private final var onDownload: () -> Unit

      @JvmStatic
      fun {
         NativeUtil.classes2Init0(139);
      }


      public fun playVideo(context: Context, title: String, url: String, onDownload: () -> Unit) {
      }
   }

   inner class WebAppInterface {
      VideoPlayerActivity this$0;

      @JvmStatic
      fun {
         NativeUtil.classes2Init0(431);
      }


      @JvmStatic
      fun `downloadVideo$lambda-0`(var0: VideoPlayerActivity)

      @JavascriptInterface
      public fun downloadVideo(videoUrl: String) {
      }
   }
}
