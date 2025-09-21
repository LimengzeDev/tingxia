package com.listendown.music.ui.ai_music

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.listendown.music.plus.databinding.FragmentAiCreateMusicSquareBinding
import com.listendown.music.ui.base.BaseFragment
import com.nmmedit.protect.NativeUtil
import com.scwang.smart.refresh.layout.api.RefreshLayout
import kotlin.jvm.functions.Function0

class AiCreateMusicSquareFragment : BaseFragment {
   @JvmStatic
   public AiCreateMusicSquareFragment.Companion Companion = new AiCreateMusicSquareFragment.Companion(null);

   private final var _binding: FragmentAiCreateMusicSquareBinding?
   private final val adapter: com.listendown.music.ui.ai_music.AiCreateMusicSquareFragment.MusicTaskCompletedAdapter by LazyKt.lazy(
      (new Function0<AiCreateMusicSquareFragment.MusicTaskCompletedAdapter>(this) {
         final AiCreateMusicSquareFragment this$0;

         static {
            NativeUtil.classes2Init0(708);
         }

         {
            super(0);
            this.this$0 = var1;
         }

         public final native AiCreateMusicSquareFragment.MusicTaskCompletedAdapter invoke();
      }) as Function0
   )
      private final get() {
      }

   private final val binding: FragmentAiCreateMusicSquareBinding
      private final get() {
      }

   private final var lastPlayingIndex: Int = -1

   @JvmStatic
   fun {
      NativeUtil.classes2Init0(333);
   }


   private fun clickMusicData(op: String, taskId: String, finishBlock: () -> Unit) {
   }

   @JvmStatic
   fun `clickMusicData$lambda-3`(var0: Function0, var1: java.lang.String, var2: Int)

   private fun download(item: MusicSquareData) {
   }

   private fun getMusicData() {
   }

   @JvmStatic
   fun `getMusicData$lambda-2`(var0: AiCreateMusicSquareFragment, var1: java.lang.String, var2: Int)

   @JvmStatic
   fun `onCreateView$lambda-1$lambda-0`(var0: AiCreateMusicSquareFragment, var1: RefreshLayout)

   public fun geErrorView(error: String): View {
   }

   public fun getEmptyView(): View {
   }

   public fun getLoadingView(): View {
   }

   public override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
   }

   public open fun onDestroy() {
   }

   companion object Companion private constructor() {
      @JvmStatic
      fun {
         NativeUtil.classes2Init0(896);
      }


      public fun newInstance(): AiCreateMusicSquareFragment {
      }
   }

   inner class MusicTaskCompletedAdapter : BaseQuickAdapter(2131558545, null, 2) {
      AiCreateMusicSquareFragment this$0;

      public final var currentPlayingIndex: Int
         internal final set(value) {
         }


      @JvmStatic
      fun {
         NativeUtil.classes2Init0(849);
      }


      @JvmStatic
      fun `convert$lambda-4$lambda-1`(
         var0: AiCreateMusicSquareFragment, var1: MusicSquareData, var2: Int, var3: AiCreateMusicSquareFragment.MusicTaskCompletedAdapter, var4: View
      )

      @JvmStatic
      fun `convert$lambda-4$lambda-2`(
         var0: AiCreateMusicSquareFragment, var1: MusicSquareData, var2: AiCreateMusicSquareFragment.MusicTaskCompletedAdapter, var3: Int, var4: View
      )

      @JvmStatic
      fun `convert$lambda-4$lambda-3`(
         var0: AiCreateMusicSquareFragment, var1: MusicSquareData, var2: AiCreateMusicSquareFragment.MusicTaskCompletedAdapter, var3: Int, var4: View
      )

      protected open fun convert(holder: BaseViewHolder, item: MusicSquareData) {
      }

      public fun updateCurrentPlayingIndex(index: Int) {
      }
   }
}
