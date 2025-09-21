package com.listendown.music.api.kuwo

import com.google.gson.JsonArray
import com.listendown.music.api.callback.PlayUrlCallback
import com.listendown.music.entity.music.Music
import com.nmmedit.protect.NativeUtil

object KuWoAPIKt private constructor() {
   @JvmStatic
   public KuWoAPIKt INSTANCE = new KuWoAPIKt();

   @JvmStatic
   fun {
      NativeUtil.classes2Init0(347);
   }


   public fun getKuWoPlayUrl(music: Music, callback: PlayUrlCallback) {
   }

   public fun getKuWoPlayUrl(music: Music, succeed: (String) -> Unit, fail: () -> Unit) {
   }

   public fun getMusicUrlHighSoundQuality(rid: String, succeed: (JsonArray) -> Unit, fail: () -> Unit, onPic: (String) -> Unit) {
   }
}
