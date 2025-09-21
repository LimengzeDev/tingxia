package com.listendown.music.help

import android.app.Activity
import android.graphics.Bitmap
import android.widget.ImageView
import com.listendown.music.entity.music.Music
import com.nmmedit.protect.NativeUtil

object CoverLoadHelp private constructor() {
   @JvmStatic
   public CoverLoadHelp INSTANCE = new CoverLoadHelp();

   @JvmStatic
   fun {
      NativeUtil.classes2Init0(298);
   }


   @JvmStatic
   fun `loadBg$lambda-1`(var0: Music, var1: Activity, var2: Int, var3: ImageView)

   @JvmStatic
   fun `loadBg$lambda-1$lambda-0`(var0: Bitmap, var1: Activity, var2: ImageView)

   private fun outImageFile(data: ByteArray, music: Music) {
   }

   public fun loadBg(activity: Activity, imageView: ImageView, music: Music, radius: Int) {
   }
}
