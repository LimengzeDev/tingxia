package com.listendown.music.ui.ai_music

import android.content.DialogInterface
import android.view.View
import com.chad.library.adapter.base.BaseQuickAdapter
import com.chad.library.adapter.base.viewholder.BaseViewHolder
import com.nmmedit.protect.NativeUtil

class MusicTaskCompletedAdapter : BaseQuickAdapter(2131558546, null, 2) {
   public final var currentPlayingIndex: Int = -1
      internal final set(value) {
      }


   @JvmStatic
   fun {
      NativeUtil.classes2Init0(394);
   }


   @JvmStatic
   fun `convert$lambda-4$lambda-0`(var0: MusicTaskCompletedAdapter, var1: MusicTaskCompletedModel, var2: View)

   @JvmStatic
   fun `convert$lambda-4$lambda-1`(var0: MusicTaskCompletedAdapter, var1: MusicTaskCompletedModel, var2: View)

   @JvmStatic
   fun `convert$lambda-4$lambda-3`(var0: MusicTaskCompletedAdapter, var1: MusicTaskCompletedModel, var2: Int, var3: View)

   @JvmStatic
   fun `convert$lambda-4$lambda-3$lambda-2`(var0: MusicTaskCompletedAdapter, var1: MusicTaskCompletedModel, var2: Int, var3: DialogInterface, var4: Int)

   private fun download(item: MusicTaskCompletedModel) {
   }

   protected open fun convert(holder: BaseViewHolder, item: MusicTaskCompletedModel) {
   }

   public fun updateCurrentPlayingIndex(index: Int) {
   }
}
