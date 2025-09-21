package com.listendown.music.ui.adapter.playPageAdapter

import com.listendown.music.entity.music.Music
import com.nmmedit.protect.NativeUtil

object CoverLyricMate private constructor() {
   @JvmStatic
   public CoverLyricMate INSTANCE = new CoverLyricMate();

   private const val TAG: String = "CoverLyricMate"
   private final var isMatching: Boolean? = false

   @JvmStatic
   fun {
      NativeUtil.classes2Init0(155);
   }


   private fun decodeToString(str: String): String {
   }

   @JvmStatic
   public fun matchingCoverLyric(
      music: Music,
      onCoverMate: com.listendown.music.ui.adapter.playPageAdapter.CoverLyricMate.OnCoverMate,
      onLyricMate: com.listendown.music.ui.adapter.playPageAdapter.CoverLyricMate.OnLyricMate
   ) {
   }

   @JvmStatic
   fun `matchingCoverLyric$lambda-3`(var0: CoverLyricMate.OnCoverMate, var1: CoverLyricMate.OnLyricMate, var2: java.lang.String, var3: Int)

   @JvmStatic
   fun `matchingCoverLyric$lambda-3$lambda-2`(var0: java.lang.String, var1: CoverLyricMate.OnLyricMate)

   @JvmStatic
   fun `matchingCoverLyric$lambda-3$lambda-2$lambda-1`(var0: java.lang.String, var1: CoverLyricMate.OnLyricMate)

   private fun outCoverFile(music: Music) {
   }

   private fun outImageFile(data: ByteArray, music: Music) {
   }

   private fun outLyricFile(lyricText: String, music: Music) {
   }

   private fun unzip(bArr: ByteArray): ByteArray {
   }

   interface OnCoverMate {
      public abstract fun onFinish(isSuccess: Boolean, coverUrl: String) {
      }
   }

   interface OnLyricMate {
      public abstract fun onFinish(isSuccess: Boolean, lyricText: String) {
      }
   }
}
