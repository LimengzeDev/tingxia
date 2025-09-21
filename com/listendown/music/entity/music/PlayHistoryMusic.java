package com.listendown.music.entity.music

import com.nmmedit.protect.NativeUtil

class PlayHistoryMusic {
   @JvmStatic
   public PlayHistoryMusic.Companion Companion = new PlayHistoryMusic.Companion(null);

   public final var album: String
      internal set
   public final var albumId: Int
      internal set
   public final var coverUrl: String
      internal set
   public final var coverUrl2: String
      internal set
   public final var duration: Int
      internal set
   public final var id: Long?
   public final var info: String?
      internal set
   public final var lyricText: String
      internal set
   public final var lyricText2: String
      internal set
   public final var lyricUrl: String
      internal set
   public final var mvUrl: String
      internal set
   public final var path: String
      internal set
   public final var singer: String = ""
      internal set
   public final var songName: String = ""
      internal set
   public final var tag: String
      internal set
   public final var time: Long
      internal set
   public final var type: Int
      internal set
   public final var videoId: String
      internal set
   public final var year: String
      internal set

   @JvmStatic
   fun {
      NativeUtil.classes2Init0(377);
   }


   @JvmStatic
   fun addPlayHistory(var0: Music)

   @JvmStatic
   fun music2PlayHistoryMusic(var0: Music): PlayHistoryMusic

   public fun toMusic(): Music {
   }

   companion object Companion private constructor() {
      @JvmStatic
      fun {
         NativeUtil.classes2Init0(266);
      }


      public fun addPlayHistory(music: Music) {
      }

      public fun music2PlayHistoryMusic(music: Music): PlayHistoryMusic {
      }
   }
}
