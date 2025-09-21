package com.listendown.music.entity.music

import com.nmmedit.protect.NativeUtil
import org.json.JSONObject

open class Music {
   @JvmStatic
   public Music.Companion Companion = new Music.Companion(null);
   @JvmStatic
   private java.lang.String TAG = "Music";

   public final var album: String
      internal set
   public final var albumId: Int
      internal set
   public final var commentId: String
      internal set
   public final var coverUrl: String
      internal set
   public final var coverUrl2: String
      internal set
   public final var duration: Int
      internal set
   public final var id: Long? = 0L
      internal set
   public final var info: String?
      internal set
   public final var isUsable: Boolean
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
      NativeUtil.classes2Init0(87);
   }


   @JvmStatic
   fun jsonObjToMusic(var0: JSONObject): Music

   public fun toJson(): String {
   }

   public fun toJsonObj(): JSONObject {
   }

   companion object Companion private constructor() {
      private const val TAG: String

      @JvmStatic
      fun {
         NativeUtil.classes2Init0(749);
      }


      public fun jsonObjToMusic(jsonObject: JSONObject): Music {
      }
   }

   internal object MusicType private constructor() {
      @JvmStatic
      public Music.MusicType INSTANCE = new Music.MusicType();

      public const val AI_MUSIC: Int = 12
      public const val EASE: Int = 8
      public const val ER_MENG: Int = 6
      public const val KU_GOU: Int = 11
      public const val KU_WO: Int = 0
      public const val MAO_ER: Int = 7
      public const val MI_GU: Int = 4
      public const val NET_EASE: Int = 3
      public const val QING_MO: Int = 9
      public const val QQ_MUSIC: Int = 1
      public const val SD_CARD: Int = 10
      public const val WHITE_NOISE: Int = 2
      public const val unknown: Int = 5

   }
}
