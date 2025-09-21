package com.listendown.music.ui.ai_music

import android.content.Context
import android.content.DialogInterface
import android.os.Bundle
import android.view.MenuItem
import android.view.View
import androidx.appcompat.app.AlertDialog.Builder
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager
import androidx.fragment.app.FragmentPagerAdapter
import com.listendown.music.plus.databinding.ActivityAiCreateMusicBinding
import com.nmmedit.protect.NativeUtil
import java.util.LinkedHashMap
import kotlin.jvm.functions.Function0

class AiCreateMusicActivity : AiCreateMusicBaseActivity {
   @JvmStatic
   public AiCreateMusicActivity.Companion Companion = new AiCreateMusicActivity.Companion(null);

   private final val binding: ActivityAiCreateMusicBinding by LazyKt.lazy((new Function0<ActivityAiCreateMusicBinding>(this) {
      final AiCreateMusicActivity this$0;

      static {
         NativeUtil.classes2Init0(344);
      }

      {
         super(0);
         this.this$0 = var1;
      }

      public final native ActivityAiCreateMusicBinding invoke();
   }) as Function0)
      private final get() {
      }


   @JvmStatic
   fun {
      NativeUtil.classes2Init0(408);
   }


   private fun initViewPager() {
   }

   @JvmStatic
   fun `onCreate$lambda-0`(var0: AiCreateMusicActivity)

   @JvmStatic
   fun `onCreate$lambda-1`(var0: AiCreateMusicActivity, var1: View)

   @JvmStatic
   fun `onCreate$lambda-2`(var0: AiCreateMusicActivity, var1: View)

   @JvmStatic
   fun `onCreate$lambda-4$lambda-3`(var0: ActivityAiCreateMusicBinding, var1: AiCreateMusicActivity, var2: View)

   private fun queryLastTask() {
   }

   @JvmStatic
   fun `queryLastTask$lambda-10$lambda-9$lambda-7`(var0: Builder, var1: MusicTaskRecordModel, var2: DialogInterface, var3: Int)

   @JvmStatic
   fun `queryLastTask$lambda-10$lambda-9$lambda-8`(var0: DialogInterface, var1: Int)

   @JvmStatic
   fun start(var0: Context, var1: Int)

   protected override fun onCreate(savedInstanceState: Bundle?) {
   }

   public open fun onMenuItemClick(item: MenuItem?): Boolean {
   }

   companion object Companion private constructor() {
      @JvmStatic
      fun {
         NativeUtil.classes2Init0(499);
      }


      public fun start(context: Context, index: Int) {
      }
   }

   inner class MyAdapter(fm: FragmentManager) : FragmentPagerAdapter(var2) {
      AiCreateMusicActivity this$0;

      public final val fragmentCache: MutableMap<Int, Fragment>

      @JvmStatic
      fun {
         NativeUtil.classes2Init0(8);
      }

      init {
         this.this$0 = var1;
         this.fragmentCache = new LinkedHashMap<>();
      }

      private fun createFragment(index: Int): Fragment {
      }

      public open fun getCount(): Int {
      }

      public open fun getItem(position: Int): Fragment {
      }

      public open fun getPageTitle(position: Int): CharSequence? {
      }
   }
}
