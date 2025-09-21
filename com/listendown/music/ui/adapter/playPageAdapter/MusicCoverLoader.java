package com.listendown.music.ui.adapter.playPageAdapter

import android.content.Context
import android.widget.ImageView
import com.listendown.music.entity.music.Music
import com.nmmedit.protect.NativeUtil

object MusicCoverLoader private constructor() {
   @JvmStatic
   public MusicCoverLoader INSTANCE = new MusicCoverLoader();

   private const val TAG: String = "MusicCoverLoader"

   @JvmStatic
   fun {
      NativeUtil.classes2Init0(701);
   }


   @JvmStatic
   public fun loadCover(context: Context, imageView: ImageView, music: Music) {
   }

   @JvmStatic
   public fun loadCover2(context: Context, imageView: ImageView, singer: String, songName: String) {
   }
}
