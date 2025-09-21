package com.listendown.music.service

import android.content.Intent
import android.os.Bundle
import android.os.IBinder
import android.os.PowerManager.WakeLock
import android.support.v4.media.MediaBrowserCompat.MediaItem
import android.support.v4.media.session.MediaSessionCompat
import androidx.media.MediaBrowserServiceCompat
import androidx.media.MediaBrowserServiceCompat.BrowserRoot
import androidx.media.MediaBrowserServiceCompat.Result
import com.nmmedit.protect.NativeUtil

open class MusicService : MediaBrowserServiceCompat {
   @JvmStatic
   public MusicService.Companion Companion = new MusicService.Companion(null);
   @JvmStatic
   private java.lang.String MY_EMPTY_MEDIA_ROOT_ID = "empty_root_id";
   @JvmStatic
   public MusicBinder musicBinder;
   @JvmStatic
   private MusicService musicService;

   private final val PERMISSION_REQUEST_CODE: Int = 1
   public final var mWakeLock: WakeLock?
      internal set
   public final var mediaSession: MediaSessionCompat?
      internal set

   @JvmStatic
   fun {
      NativeUtil.classes2Init0(293);
   }


   @JvmStatic
   fun getInstance(): MusicService

   private fun initConfig() {
   }

   private fun initTelephony() {
   }

   public open fun onBind(intent: Intent): IBinder {
   }

   public open fun onCreate() {
   }

   public open fun onGetRoot(clientPackageName: String, clientUid: Int, rootHints: Bundle?): BrowserRoot {
   }

   public open fun onLoadChildren(parentId: String, result: Result<MutableList<MediaItem>>) {
   }

   public fun setCpuLock() {
   }

   public fun setSteadyOnScreenLock() {
   }

   companion object Companion private constructor() {
      private const val MY_EMPTY_MEDIA_ROOT_ID: String
      public final lateinit var musicBinder: MusicBinder
         internal set
      private final lateinit var musicService: MusicService

      @JvmStatic
      fun {
         NativeUtil.classes2Init0(512);
      }


      public fun getInstance(): MusicService {
      }
   }
}
