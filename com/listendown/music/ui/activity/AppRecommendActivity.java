package com.listendown.music.ui.activity

import android.os.Bundle
import android.view.MenuItem
import android.view.View
import android.widget.Button
import android.widget.TextView
import com.listendown.music.ui.adapter.AppRecommendAdapter
import com.listendown.music.ui.base.MusicBaseActivity
import com.nmmedit.protect.NativeUtil
import de.hdodenhof.circleimageview.CircleImageView

class AppRecommendActivity : MusicBaseActivity {
   private final var adapter: AppRecommendAdapter?
   private final var btnDownload: TextView?
   private final lateinit var button: Button
   private final var circleImageView: CircleImageView?
   private final var tvAppInfo: TextView?
   private final var tvAppName: TextView?
   private final var tvInfo2: TextView?

   @JvmStatic
   fun {
      NativeUtil.classes2Init0(462);
   }


   private fun getAppInfo() {
   }

   @JvmStatic
   fun `getAppInfo$lambda-6`(var0: AppRecommendActivity, var1: java.lang.String, var2: Int)

   private fun initView() {
   }

   @JvmStatic
   fun `initView$lambda-1`(var0: AppRecommendActivity, var1: View)

   @JvmStatic
   fun `initView$lambda-2`(var0: AppRecommendActivity, var1: View)

   @JvmStatic
   fun `initView$lambda-3`(var0: AppRecommendActivity, var1: View)

   @JvmStatic
   fun `initView$lambda-4`(var0: AppRecommendActivity, var1: View)

   @JvmStatic
   fun `initView$lambda-5`(var0: AppRecommendActivity, var1: View)

   @JvmStatic
   fun `onCreate$lambda-0`(var0: AppRecommendActivity, var1: View)

   protected override fun onCreate(savedInstanceState: Bundle?) {
   }

   public open fun onMenuItemClick(item: MenuItem?): Boolean {
   }
}
