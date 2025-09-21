package com.listendown.music.api

import com.google.gson.JsonArray
import com.listendown.music.api.callback.PlayUrlCallback
import com.listendown.music.entity.music.Music
import com.nmmedit.protect.NativeUtil

object QQMusicApiV2 private constructor() {
   @JvmStatic
   public QQMusicApiV2 INSTANCE = new QQMusicApiV2();

   public final var HOST: String = "http://49.234.149.21:3300"
      internal set
   private const val TAG: String = "QQMusicApiV2"
   public const val TYPE_128: String = "128"
   public const val TYPE_320: String = "320"
   public const val TYPE_FLAC: String = "flac"

   @JvmStatic
   fun {
      NativeUtil.classes2Init0(468);
   }


   public fun getMusicUrl(music: Music, callback: PlayUrlCallback) {
   }

   public fun getMusicUrl2(mid: String, type: String, callback: PlayUrlCallback) {
   }

   public fun getMusicUrlHighSoundQuality(id: String, succeed: (JsonArray) -> Unit, fail: () -> Unit) {
   }
}
