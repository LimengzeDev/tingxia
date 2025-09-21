package com.listendown.music.ui.ai_music

import android.content.DialogInterface
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AlertDialog.Builder
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager
import androidx.fragment.app.FragmentPagerAdapter
import com.listendown.music.plus.databinding.FragmentAiCreateMusicHomeBinding
import com.nmmedit.protect.NativeUtil
import java.util.LinkedHashMap
import kotlin.jvm.functions.Function0

class AiCreateMusicHomeFragment : Fragment {
   private final val binding: FragmentAiCreateMusicHomeBinding by LazyKt.lazy((new Function0<FragmentAiCreateMusicHomeBinding>(this) {
      final AiCreateMusicHomeFragment this$0;

      static {
         NativeUtil.classes2Init0(823);
      }

      {
         super(0);
         this.this$0 = var1;
      }

      public final native FragmentAiCreateMusicHomeBinding invoke();
   }) as Function0)
      private final get() {
      }


   @JvmStatic
   fun {
      NativeUtil.classes2Init0(709);
   }


   private fun initViewPager() {
   }

   @JvmStatic
   fun `onViewCreated$lambda-0`(var0: AiCreateMusicHomeFragment)

   @JvmStatic
   fun `onViewCreated$lambda-1`(var0: AiCreateMusicHomeFragment, var1: View)

   @JvmStatic
   fun `onViewCreated$lambda-2`(var0: AiCreateMusicHomeFragment, var1: View)

   @JvmStatic
   fun `onViewCreated$lambda-4$lambda-3`(var0: FragmentAiCreateMusicHomeBinding, var1: AiCreateMusicHomeFragment, var2: View)

   private fun queryLastTask() {
   }

   @JvmStatic
   fun `queryLastTask$lambda-10$lambda-9$lambda-7`(var0: Builder, var1: MusicTaskRecordModel, var2: DialogInterface, var3: Int)

   @JvmStatic
   fun `queryLastTask$lambda-10$lambda-9$lambda-8`(var0: DialogInterface, var1: Int)

   public open fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
   }

   public open fun onHiddenChanged(hidden: Boolean) {
   }

   public open fun onViewCreated(view: View, savedInstanceState: Bundle?) {
   }

   inner class MyAdapter(fm: FragmentManager) : FragmentPagerAdapter(var2) {
      AiCreateMusicHomeFragment this$0;

      public final val fragmentCache: MutableMap<Int, Fragment>

      @JvmStatic
      fun {
         NativeUtil.classes2Init0(643);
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
