package com.listendown.music.entity.music

import com.nmmedit.protect.NativeUtil

class LocalMusic : java.lang.Comparable<LocalMusic> {
   @JvmStatic
   public LocalMusic.Companion Companion = new LocalMusic.Companion(null);
   @JvmStatic
   private int compareToType = 1;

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
      NativeUtil.classes2Init0(678);
   }


   @JvmStatic
   fun music2LocalMusic(var0: Music): LocalMusic

   public open operator fun compareTo(other: LocalMusic): Int {
   }

   public fun toMusic(): Music {
   }

   companion object Companion private constructor() {
      public final var compareToType: Int

      @JvmStatic
      fun {
         NativeUtil.classes2Init0(360);
      }


      public fun music2LocalMusic(music: Music): LocalMusic {
      }
   }
}
