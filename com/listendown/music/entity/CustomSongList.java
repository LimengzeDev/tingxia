package com.listendown.music.entity

import com.listendown.music.entity.music.Music
import com.nmmedit.protect.NativeUtil
import java.util.ArrayList

class CustomSongList {
   @JvmStatic
   public CustomSongList.Companion Companion = new CustomSongList.Companion(null);

   public final var cover: String
      internal set
   public final var id: Long?
   public final var jsonText: String
      internal set
   public final var time: Long
      internal set
   public final var title: String = ""
      internal set
   public final var url: String
      internal set

   @JvmStatic
   fun {
      NativeUtil.classes2Init0(887);
   }


   @JvmStatic
   fun musicList2JsonText(var0: ArrayList<Music>): java.lang.String

   public fun addMusic(music: Music) {
   }

   public override fun toString(): String {
   }

   companion object Companion private constructor() {
      @JvmStatic
      fun {
         NativeUtil.classes2Init0(965);
      }


      public fun musicList2JsonText(arrayList: ArrayList<Music>): String {
      }
   }
}
