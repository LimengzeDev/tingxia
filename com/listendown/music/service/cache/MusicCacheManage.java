package com.listendown.music.service.cache

import com.nmmedit.protect.NativeUtil

object MusicCacheManage private constructor() {
   @JvmStatic
   public MusicCacheManage INSTANCE = new MusicCacheManage();

   private const val TAG: String = "MusicCacheManage"

   @JvmStatic
   fun {
      NativeUtil.classes2Init0(306);
   }


   private fun getUlrResponseCode(url: String, callback: UrlResponseCodeCallback) {
   }

   public fun addMusicCache(musicId: String, musicType: Int, musicUrl: String) {
   }

   public fun findMusicCache(musicId: String, type: Int): String {
   }

   public fun findMusicCache(musicId: String, type: Int, callback: MusicFindCacheCallback) {
   }
}
