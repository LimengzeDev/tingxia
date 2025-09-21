package com.listendown.music.entity

import com.nmmedit.protect.NativeUtil

class NetEaseUserSongList {
   public final var coverUrl: String
      internal set
   public final var id: Long?
   public final var info: String
      internal set
   public final var songListId: String?
      internal set
   public final var time: Long
      internal set
   public final var title: String = ""
      internal set
   public final var url: String?
      internal set

   @JvmStatic
   fun {
      NativeUtil.classes2Init0(113);
   }

}
