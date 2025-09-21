package com.listendown.music.ui.ai_music

import android.content.Context
import android.content.DialogInterface
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CompoundButton
import com.hjq.shape.view.ShapeTextView
import com.listendown.music.plus.databinding.FragmentAiCreateMusicBinding
import com.listendown.music.ui.base.BaseFragment
import com.nmmedit.protect.NativeUtil
import kotlin.jvm.functions.Function2

class AiCreateMusicFragment : BaseFragment {
   @JvmStatic
   public AiCreateMusicFragment.Companion Companion = new AiCreateMusicFragment.Companion(null);
   private java.lang.String[] lyrics;

   private final var _binding: FragmentAiCreateMusicBinding?
   private final var advancedModel: Boolean
   private final val binding: FragmentAiCreateMusicBinding
      private final get() {
      }

   private final val lyrics: Array<String>
   private final var paramModel: String = ""

   @JvmStatic
   fun {
      NativeUtil.classes2Init0(471);
   }


   private fun augmentCount() {
   }

   private fun create() {
   }

   private fun createCustomMusicTask(
      title: String,
      makeInstrumental: Boolean,
      tags: List<String>,
      prompt: String,
      mv: String,
      succeedBlock: (Boolean, String, List<String>) -> Unit,
      failedBlock: (Throwable) -> Unit
   ) {
   }

   private fun createDescriptionMusicTask(
      descriptionPrompt: String,
      makeInstrumental: Boolean,
      mv: String,
      succeedBlock: (Boolean, String, List<String>) -> Unit,
      failedBlock: (Throwable) -> Unit
   ) {
   }

   private fun deductCount(context: Context) {
   }

   private fun getTagList(): MutableList<String> {
   }

   private fun initView() {
   }

   @JvmStatic
   fun `initView$lambda-0`(var0: AiCreateMusicFragment, var1: View)

   @JvmStatic
   fun `initView$lambda-1`(var0: AiCreateMusicFragment, var1: View): Boolean

   @JvmStatic
   fun `initView$lambda-6$flowLayout`(var0: AiCreateMusicFragment, var1: FragmentAiCreateMusicBinding)

   @JvmStatic
   fun `initView$lambda-6$flowLayout$findView`(var0: FragmentAiCreateMusicBinding, var1: java.lang.String): ShapeTextView

   @JvmStatic
   fun `initView$lambda-6$flowLayout$lambda-5`(
      var0: FragmentAiCreateMusicBinding, var1: AiCreateMusicFragment, var2: java.util.List, var3: Function2, var4: View
   )

   @JvmStatic
   fun `initView$lambda-6$lambda-2`(var0: FragmentAiCreateMusicBinding, var1: CompoundButton, var2: Boolean)

   @JvmStatic
   fun `initView$lambda-6$lambda-2$advancedModel`(var0: FragmentAiCreateMusicBinding, var1: Boolean)

   @JvmStatic
   fun `initView$lambda-6$lambda-3`(var0: CompoundButton, var1: Boolean)

   @JvmStatic
   fun `initView$lambda-6$lambda-4`(var0: AiCreateMusicFragment, var1: View)

   private fun isCanAiCreateMusic(context: Context): Boolean {
   }

   @JvmStatic
   fun `isCanAiCreateMusic$lambda-8`(var0: AiCreateMusicFragment, var1: DialogInterface, var2: Int)

   private fun isCanAiCreateMusicV2(context: Context): Boolean {
   }

   @JvmStatic
   fun `isCanAiCreateMusicV2$lambda-9`(var0: AiCreateMusicFragment, var1: DialogInterface, var2: Int)

   private fun resetCount() {
   }

   public fun initData() {
   }

   public override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
   }

   companion object Companion private constructor() {
      @JvmStatic
      fun {
         NativeUtil.classes2Init0(447);
      }


      public fun newInstance(advancedModel: Boolean): AiCreateMusicFragment {
      }
   }
}
