package com.listendown.music.app

import android.app.Activity
import android.app.Application
import android.content.Context
import com.danikula.videocache.HttpProxyCacheServer
import com.listendown.music.entity.CustomSongList
import com.listendown.music.entity.MusicCache
import com.listendown.music.entity.NetEaseUserSongList
import com.listendown.music.entity.SearchHistory
import com.listendown.music.entity.music.LikeMusic
import com.listendown.music.entity.music.LocalMusic
import com.listendown.music.entity.music.PlayHistoryMusic
import com.nmmedit.protect.NativeUtil
import io.objectbox.Box
import io.objectbox.BoxStore
import java.util.ArrayList

class App : Application {
   @JvmStatic
   public App.Companion Companion = new App.Companion(null);
   @JvmStatic
   private java.lang.String TAG = "App";
   @JvmStatic
   public App app;
   @JvmStatic
   public Context sContext;

   public final var activities: MutableList<Activity> = (new ArrayList()) as java.util.List
      internal set
   public final var activityCount: Int
      internal set
   private final var boxStore: BoxStore?
   public final var count: Int
      internal set
   private final var proxy: HttpProxyCacheServer?

   @JvmStatic
   fun {
      NativeUtil.classes2Init0(601);
   }


   @JvmStatic
   fun getApp(): App

   @JvmStatic
   fun getContext(): Context

   @JvmStatic
   fun getInstance(): App

   @JvmStatic
   fun getSContext(): Context

   @JvmStatic
   fun getTAG(): java.lang.String

   private fun initDataBase() {
   }

   private fun initDownloader() {
   }

   private fun initPrivateDir() {
   }

   private fun initUmeng() {
   }

   private fun install() {
   }

   private fun newProxy(): HttpProxyCacheServer {
   }

   private fun registerListener() {
   }

   @JvmStatic
   fun setApp(var0: App)

   @JvmStatic
   fun setSContext(var0: Context)

   public fun getCustomSongListBoxStore(): Box<CustomSongList>? {
   }

   public fun getLikeMusicBoxStore(): Box<LikeMusic>? {
   }

   public fun getLocalMusicBoxStore(): Box<LocalMusic>? {
   }

   public fun getMusicCacheBoxStore(): Box<MusicCache>? {
   }

   public fun getNetEaseUserSongListBoxStore(): Box<NetEaseUserSongList>? {
   }

   public fun getPlayHistoryMusicBoxStore(): Box<PlayHistoryMusic>? {
   }

   public fun getProxy(): HttpProxyCacheServer? {
   }

   public fun getSearchHistoryBoxStore(): Box<SearchHistory>? {
   }

   public open fun onCreate() {
   }

   companion object Companion private constructor() {
      public final val TAG: String
      public final lateinit var app: App
      public final lateinit var sContext: Context

      @JvmStatic
      fun {
         NativeUtil.classes2Init0(252);
      }


      public fun getContext(): Context {
      }

      public fun getInstance(): App {
      }
   }
}
