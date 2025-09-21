package com.listendown.music.entity

import com.nmmedit.protect.NativeUtil

class MusicCache {
   public final val CACHE_STALE_SEC: Long = 86400L
   public final var id: Long?
   public final var musicId: String = ""
      internal set
   public final var musicType: Int
      internal set
   public final var musicUrl: String = ""
      internal set
   public final var time: Long
      internal set

   @JvmStatic
   fun {
      NativeUtil.classes2Init0(510);
   }

}
