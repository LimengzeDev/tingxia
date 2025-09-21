package com.listendown.music.api

import android.os.Handler
import com.listendown.music.api.callback.KuWoSongListDataCallback
import com.listendown.music.api.callback.LyricCallback
import com.listendown.music.api.callback.MusicArrayListCallback
import com.listendown.music.api.callback.PlayUrlCallback
import com.listendown.music.api.callback.QQSongListDataCallback
import com.listendown.music.api.callback.QQSongListDetailsDataCallback
import com.listendown.music.entity.kuWoSongList.KuWoSongListItem
import com.listendown.music.entity.music.Music
import com.nmmedit.protect.NativeUtil
import java.util.ArrayList

object ApiManage private constructor() {
   @JvmStatic
   public ApiManage INSTANCE = new ApiManage();

   private const val TAG: String = "ApiManage"

   @JvmStatic
   fun {
      NativeUtil.classes2Init0(414);
   }


   private fun analysisKuWoHotSong(body: String?): List<Music> {
   }

   @JvmStatic
   fun `getKuWoHomeEveryday$lambda-0`(var0: MusicArrayListCallback, var1: java.lang.String, var2: Int)

   @JvmStatic
   fun `getKuWoLyric$lambda-4`(var0: LyricCallback, var1: java.lang.String, var2: Int)

   @JvmStatic
   fun `getMiGuLyric$lambda-2`(var0: LyricCallback, var1: java.lang.String, var2: Int)

   @JvmStatic
   fun `getMiGuPlayUrl$lambda-1`(var0: PlayUrlCallback, var1: java.lang.String, var2: Int)

   @JvmStatic
   fun `getNetEaseLyric$lambda-3`(var0: LyricCallback, var1: java.lang.String, var2: Int)

   @JvmStatic
   fun `getQQTopSongList$lambda-6`(var0: QQSongListDetailsDataCallback, var1: ArrayList, var2: java.lang.String, var3: Int)

   private fun kuWoHomeEverydayParse(body: String): ArrayList<Music> {
   }

   private fun kuWoHomeSongListParse(s: String): ArrayList<KuWoSongListItem> {
   }

   @JvmStatic
   fun `qqSearch$lambda-11`(var0: ArrayList, var1: MusicArrayListCallback, var2: java.lang.String, var3: Int)

   @JvmStatic
   fun `qqSearch2$lambda-10`(var0: java.lang.String, var1: java.lang.String, var2: ArrayList, var3: MusicArrayListCallback)

   @JvmStatic
   fun `qqSearch2$lambda-10$lambda-8`(var0: MusicArrayListCallback, var1: ArrayList)

   @JvmStatic
   fun `qqSearch2$lambda-10$lambda-9`(var0: MusicArrayListCallback, var1: ArrayList)

   private fun qqSearchPostData(keyword: String?, page: Int): String? {
   }

   @JvmStatic
   fun `searchEase$lambda-15`(var0: ArrayList, var1: MusicArrayListCallback, var2: java.lang.String, var3: Int)

   @JvmStatic
   fun `searchErMeng$lambda-13`(var0: ArrayList, var1: MusicArrayListCallback, var2: java.lang.String, var3: Int)

   @JvmStatic
   fun `searchMaoEr$lambda-14`(var0: ArrayList, var1: MusicArrayListCallback, var2: java.lang.String, var3: Int)

   @JvmStatic
   fun `searchMiGu$lambda-12`(var0: ArrayList, var1: MusicArrayListCallback, var2: java.lang.String, var3: Int)

   @JvmStatic
   fun `searchQingMo$lambda-19`(var0: Handler, var1: ArrayList, var2: MusicArrayListCallback, var3: java.lang.String, var4: Int)

   @JvmStatic
   fun `searchQingMo$lambda-19$lambda-16`(var0: MusicArrayListCallback, var1: ArrayList)

   @JvmStatic
   fun `searchQingMo$lambda-19$lambda-17`(var0: MusicArrayListCallback, var1: ArrayList)

   @JvmStatic
   fun `searchQingMo$lambda-19$lambda-18`(var0: MusicArrayListCallback, var1: ArrayList)

   public fun getKuWoDySongList(page: Int, callback: KuWoSongListDataCallback) {
   }

   public fun getKuWoHomeEveryday(musicArrayListCallback: MusicArrayListCallback) {
   }

   public fun getKuWoHomeSongList(page: Int, callback: KuWoSongListDataCallback) {
   }

   public fun getKuWoHotSongList(page: Int, callback: KuWoSongListDataCallback) {
   }

   public fun getKuWoLyric(music: Music, callback: LyricCallback) {
   }

   public fun getKuWoPlayUrl(music: Music, callback: PlayUrlCallback) {
   }

   public fun getKuWoPlayUrl2(music: Music, callback: PlayUrlCallback) {
   }

   public fun getKuWoPlayUrl3(music: Music, callback: PlayUrlCallback) {
   }

   public fun getKuWoPlayUrl4(music: Music, callback: PlayUrlCallback) {
   }

   public fun getKuWoPlayUrl4(id: String, br: String, callback: PlayUrlCallback) {
   }

   public fun getKuWoPlayUrl5(music: Music, callback: PlayUrlCallback) {
   }

   public fun getKuWoSignerSongList(artistid: String, callback: MusicArrayListCallback) {
   }

   public fun getKuwoMusicSongList(id: String, callback: MusicArrayListCallback) {
   }

   public fun getKuwoTopMusicData(id: String, callback: MusicArrayListCallback) {
   }

   public fun getMaoErPlayUrl(music: Music, callback: PlayUrlCallback) {
   }

   public fun getMiGuLyric(music: Music, callback: LyricCallback) {
   }

   public fun getMiGuPlayUrl(music: Music, callback: PlayUrlCallback) {
   }

   public fun getNetEaseLyric(music: Music, callback: LyricCallback) {
   }

   public fun getNetEaseLyric2(music: Music, callback: LyricCallback) {
   }

   public fun getNetEasePlayUrl(music: Music, callback: PlayUrlCallback) {
   }

   public fun getNetEasePlayUrl(id: String, level: String, callback: PlayUrlCallback) {
   }

   public fun getNetEaseSongList(id: String, callback: MusicArrayListCallback) {
   }

   public fun getQQSongList(page: Int, callback: QQSongListDataCallback, sortId: Int) {
   }

   public fun getQQSongListDetail(id: String, callback: QQSongListDetailsDataCallback) {
   }

   public fun getQQTopSongList(id: String, callback: QQSongListDetailsDataCallback) {
   }

   public fun qqSearch(keyword: String, qqPage: Int, callback: MusicArrayListCallback) {
   }

   public fun qqSearch2(keyword: String, qqPage: Int, callback: MusicArrayListCallback) {
   }

   public fun searchEase(keyword: String, page: Int, callback: MusicArrayListCallback) {
   }

   public fun searchErMeng(keyword: String, page: Int, callback: MusicArrayListCallback) {
   }

   public fun searchKuWo(keyword: String, page: Int, callback: MusicArrayListCallback) {
   }

   public fun searchMaoEr(keyword: String, page: Int, callback: MusicArrayListCallback) {
   }

   public fun searchMiGu(keyword: String, page: Int, callback: MusicArrayListCallback) {
   }

   public fun searchNetEase(keyword: String, page: Int, callback: MusicArrayListCallback) {
   }

   public fun searchQingMo(keyword: String, page: Int, callback: MusicArrayListCallback) {
   }

   internal object KuWoType private constructor() {
      @JvmStatic
      public ApiManage.KuWoType INSTANCE = new ApiManage.KuWoType();

      public const val KuWo_SONG_LIST_NO_BREAK: Int = 3
      public const val KuWo_SONG_LIST_SINGER_SONG_LIST: Int = 0
      public const val KuWo_SONG_LIST_SONG_LIST: Int = 1
      public const val KuWo_SONG_LIST_TOP_LIST: Int = 2

   }

   internal object NetEaseType private constructor() {
      @JvmStatic
      public ApiManage.NetEaseType INSTANCE = new ApiManage.NetEaseType();

      public const val NetEase_SONG_LIST: Int = 1
      public const val NetEase_SONG_LIST_USER: Int = 0

   }

   internal object QQType private constructor() {
      @JvmStatic
      public ApiManage.QQType INSTANCE = new ApiManage.QQType();

      public const val QQ_SONG_LIST: Int = 2
      public const val QQ_SONG_LIST_IMPORT: Int = 0
      public const val QQ_SONG_LIST_TOP: Int = 1

   }
}
