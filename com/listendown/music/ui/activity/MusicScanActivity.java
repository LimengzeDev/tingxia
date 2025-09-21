package com.listendown.music.ui.activity

import android.os.Bundle
import android.os.Handler
import android.os.HandlerThread
import android.os.Looper
import android.os.Message
import android.os.Handler.Callback
import android.view.MenuItem
import android.view.View
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.widget.SwitchCompat
import com.airbnb.lottie.LottieAnimationView
import com.listendown.music.dialog.fileSelectDialog.FileSelectDialog
import com.listendown.music.ui.base.MusicBaseActivity
import com.nmmedit.protect.NativeUtil
import java.util.ArrayList

class MusicScanActivity : MusicBaseActivity {
   @JvmStatic
   public MusicScanActivity.Companion Companion = new MusicScanActivity.Companion(null);
   @JvmStatic
   private java.lang.String TAG = "ScanActivity";
   @JvmStatic
   private MusicScanActivity.UpDataListener sUpDataListener;
   @JvmStatic
   private ArrayList<java.lang.String> suffixList;

   private final var isStart: Boolean
   private final var linearInfo: LinearLayout?
   private final var lottie: LottieAnimationView?
   private final var mBackgroundRunnable: Runnable
   private final var mHandler: Handler?
   private final var myHandler: com.listendown.music.ui.activity.MusicScanActivity.MyHandler?
   private final var number: Int
   private final var switch1: SwitchCompat?
   private final var switch2: SwitchCompat?
   private final var thread: HandlerThread?
   private final val toSearch: ArrayList<String> = new ArrayList()
   private final var tvNumber: TextView?
   private final var tvScanInfo: TextView?
   private final var tvStartScan: TextView?
   private final var tvTitle1: TextView?

   @JvmStatic
   fun {
      NativeUtil.classes2Init0(797);
      var var0: ArrayList = new ArrayList();
      suffixList = var0;
      var0.add("mp3");
      var0.add("MP3");
      var0.add("WAV");
      var0.add("flac");
      var0.add("wav");
      var0.add("ogg");
      var0.add("ape");
   }


   private fun addToDb(path: String) {
   }

   private fun getDirAllFile() {
   }

   private fun getSdCardPath(): String? {
   }

   private fun getTextLeft(str: String, len: Int): String {
   }

   private fun initMyHandler() {
   }

   @JvmStatic
   fun `initMyHandler$lambda-1`(var0: MusicScanActivity, var1: Message): Boolean

   private fun initView() {
   }

   @JvmStatic
   fun `initView$lambda-3`(var0: MusicScanActivity, var1: View)

   @JvmStatic
   fun `initView$lambda-3$lambda-2`(var0: MusicScanActivity, var1: Int)

   @JvmStatic
   fun `initView$lambda-4`(var0: MusicScanActivity, var1: View)

   @JvmStatic
   fun `initView$lambda-5`(var0: MusicScanActivity, var1: View)

   private fun isHiddenDir(path: String): Boolean {
   }

   private fun isOk2(path: String): Boolean {
   }

   @JvmStatic
   fun `mBackgroundRunnable$lambda-11`(var0: MusicScanActivity)

   @JvmStatic
   fun `onBackPressed$lambda-0`(var0: MusicScanActivity, var1: Int)

   private fun scanFile() {
   }

   private fun scanFile2() {
   }

   @JvmStatic
   fun setUpDataListener(var0: MusicScanActivity.UpDataListener)

   private fun showFileSelectDialog() {
   }

   @JvmStatic
   fun `showFileSelectDialog$lambda-7`(var0: MusicScanActivity, var1: FileSelectDialog, var2: ArrayList)

   private fun startScanFile() {
   }

   public open fun onBackPressed() {
   }

   protected override fun onCreate(savedInstanceState: Bundle?) {
   }

   protected override fun onDestroy() {
   }

   public open fun onMenuItemClick(item: MenuItem?): Boolean {
   }

   companion object Companion private constructor() {
      private const val TAG: String
      private final var sUpDataListener: com.listendown.music.ui.activity.MusicScanActivity.UpDataListener?
      private final val suffixList: ArrayList<String>

      @JvmStatic
      fun {
         NativeUtil.classes2Init0(972);
      }


      public fun setUpDataListener(upDataListener: com.listendown.music.ui.activity.MusicScanActivity.UpDataListener) {
      }
   }

   private class MyHandler(callback: Callback?) : Handler(Looper.getMainLooper(), var1) {
      @JvmStatic
      public MusicScanActivity.MyHandler.Companion Companion = new MusicScanActivity.MyHandler.Companion(null);
      @JvmStatic
      public int SCAN_FINISH = 2;
      @JvmStatic
      public int SCAN_INFO = 0;
      @JvmStatic
      public int SCAN_NUMBER = 1;

      public final var callback: Callback?
         internal set

      @JvmStatic
      fun {
         NativeUtil.classes2Init0(989);
      }

      init {
         this.callback = var1;
      }

      public open fun handleMessage(msg: Message) {
      }

      public fun send(what: Int, obj: Any?) {
      }

      companion object Companion private constructor() {
         public const val SCAN_FINISH: Int
         public const val SCAN_INFO: Int
         public const val SCAN_NUMBER: Int

      }
   }

   interface UpDataListener {
      public abstract fun onUpData() {
      }
   }
}
