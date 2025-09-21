package com.listendown.music.api

import com.nmmedit.protect.NativeUtil
import java.io.IOException
import java.util.ArrayList

object MusicMvUtils private constructor() {
   @JvmStatic
   public MusicMvUtils INSTANCE = new MusicMvUtils();

   @JvmStatic
   fun {
      NativeUtil.classes2Init0(56);
   }


   private fun sortWith(list: ArrayList<String>): ArrayList<String> {
   }

   public fun getKuWoMv(id: String, callback: com.listendown.music.api.MusicMvUtils.Callback) {
   }

   public fun getNetEaseMv(id: String, callback: com.listendown.music.api.MusicMvUtils.Callback) {
   }

   public fun getQQMusicMv(id: String, callback: com.listendown.music.api.MusicMvUtils.Callback) {
   }

   interface Callback {
      public abstract fun onFailure(e: IOException) {
      }

      public abstract fun onResponse(url: String) {
      }
   }
}
