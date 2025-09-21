package com.listendown.music.ui.ai_music

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.chad.library.adapter.base.BaseQuickAdapter
import com.listendown.music.plus.databinding.FragmentAiCreateMusicHistoryBinding
import com.listendown.music.ui.base.BaseFragment
import com.nmmedit.protect.NativeUtil

class AiCreateMusicHistoryFragment : BaseFragment {
   @JvmStatic
   public AiCreateMusicHistoryFragment.Companion Companion = new AiCreateMusicHistoryFragment.Companion(null);

   private final var _binding: FragmentAiCreateMusicHistoryBinding?
   public final val adapter: MusicTaskCompletedAdapter by LazyKt.lazy(<unrepresentable>.INSTANCE)
      public final get() {
      }

   private final val binding: FragmentAiCreateMusicHistoryBinding
      private final get() {
      }


   @JvmStatic
   fun {
      NativeUtil.classes2Init0(66);
   }


   private fun getEmptyView(): View {
   }

   private fun initView() {
   }

   @JvmStatic
   fun `initView$lambda-2$lambda-1`(var0: AiCreateMusicHistoryFragment, var1: BaseQuickAdapter, var2: View, var3: Int)

   public fun loadData() {
   }

   public override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
   }

   public open fun onResume() {
   }

   companion object Companion private constructor() {
      @JvmStatic
      fun {
         NativeUtil.classes2Init0(943);
      }


      public fun newInstance(): AiCreateMusicHistoryFragment {
      }
   }
}
