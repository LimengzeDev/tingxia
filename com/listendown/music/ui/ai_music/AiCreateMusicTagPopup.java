package com.listendown.music.ui.ai_music

import android.animation.ValueAnimator
import android.content.Context
import android.view.View
import com.google.android.material.chip.ChipGroup
import com.listendown.music.plus.databinding.PopupAiCreateMusicTagBinding
import com.lxj.xpopup.core.BottomPopupView
import com.nmmedit.protect.NativeUtil
import java.util.ArrayList
import java.util.HashMap
import java.util.LinkedHashMap
import kotlin.jvm.functions.Function1

class AiCreateMusicTagPopup(context: Context,
   selectList: MutableList<String>,
   onClickListener: (String, Boolean) -> Unit,
   onDismiss: (MutableList<String>) -> Unit
) : BottomPopupView(var1) {
   @JvmStatic
   public AiCreateMusicTagPopup.Companion Companion = new AiCreateMusicTagPopup.Companion(null);

   private final lateinit var binding: PopupAiCreateMusicTagBinding
   private final var curTabIndex: Int
   private final val mChildrenViews: HashMap<Int, View>
   public final val onClickListener: (String, Boolean) -> Unit
   public final val onDismiss: (MutableList<String>) -> Unit
   public final val selectList: MutableList<String>
   public final val selectedList: MutableList<String>

   @JvmStatic
   fun {
      NativeUtil.classes2Init0(619);
   }

   init {
      this.selectList = var2;
      this.onClickListener = var3;
      this.onDismiss = var4;
      this.selectedList = new ArrayList<>();
      this.mChildrenViews = new LinkedHashMap<>();
   }

   private fun initViewPager() {
   }

   private fun newFlowLayout(textList: MutableList<String>): ChipGroup {
   }

   private fun setObjectForPosition(view: View?, position: Int) {
   }

   private fun setTabsClick(listener: (Int) -> Unit) {
   }

   @JvmStatic
   fun `setTabsClick$lambda-5`(var0: Function1, var1: Int, var2: View)

   private fun setTabsIndex(index: Int) {
   }

   @JvmStatic
   fun `setTabsIndex$lambda-6`(var0: View, var1: ValueAnimator)

   protected override fun getImplLayoutId(): Int {
   }

   protected override fun onCreate() {
   }

   protected override fun onDismiss() {
   }

   companion object Companion private constructor() {
      @JvmStatic
      fun {
         NativeUtil.classes2Init0(520);
      }


      public fun show(context: Context, textList: MutableList<String>, onClickListener: (String, Boolean) -> Unit, onDismiss: (MutableList<String>) -> Unit) {
      }
   }
}
