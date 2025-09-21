package com.listendown.music.service

import android.content.IntentFilter
import android.graphics.Bitmap
import android.os.Binder
import android.support.v4.media.session.MediaSessionCompat
import android.telephony.PhoneStateListener
import com.listendown.music.entity.music.Music
import com.listendown.music.service.notification.MediaSessionCallback
import com.listendown.music.service.notification.NotificationBroadcastReceiver
import com.listendown.music.service.notification.NotificationHelper
import com.nmmedit.protect.NativeUtil
import in.xiandan.countdowntimer.CountDownTimerSupport
import java.lang.ref.WeakReference
import java.util.ArrayList
import java.util.Timer
import java.util.TimerTask

class MusicBinder(mService: MusicService) : Binder {
   @JvmStatic
   public MusicBinder.Companion Companion = new MusicBinder.Companion(null);
   @JvmStatic
   public int PLAY_MODE_ORDER = 0;
   @JvmStatic
   public int PLAY_MODE_RANDOM = 1;
   @JvmStatic
   public int PLAY_MODE_SINGLE = 2;
   @JvmStatic
   private java.lang.String TAG = "MusicBinder";
   @Volatile
   @JvmStatic
   private MusicBinder mMusicBinder;

   public final var blurBitmap: Bitmap?
      internal set
   private final var callback: MediaSessionCallback?
   public final val callbacks: ArrayList<PlayCallBack>
   public final var coverBitmap: Bitmap?
      internal set
   public final var currentPlayIndex: Int
      internal set
   public final var currentPlayQueue: ArrayList<Music>
      internal set
   public final var engine: MusicPlayerEngine?
      internal set
   private final var intentFilter: IntentFilter
   private final var isHistory: Boolean
   private final var isLoadLyric: Boolean
   private final var isLoading: Boolean
   public final var mCurrentState: Int?
      internal set
   private final var mMusicServiceWeakReference: WeakReference<MusicService>?
   private final var mTimer: CountDownTimerSupport?
   public final var music: Music?
      internal set
   public final val notificationHelper: NotificationHelper
   private final var onCountDownTimerCallBack: com.listendown.music.service.MusicBinder.OnCountDownTimerCallBack?
   private final var playMainHandler: PlayMainHandler?
   public final var saveLastTimePlayQueue: ArrayList<Music>
      internal set
   private final var timeTask: com.listendown.music.service.MusicBinder.SeekTimeTask?
   private final var timer: Timer? = new Timer()

   @JvmStatic
   fun {
      NativeUtil.classes2Init0(1026);
   }

   init {
      this.callbacks = new ArrayList<>();
      var var2: ArrayList = new ArrayList();
      this.currentPlayQueue = var2;
      this.saveLastTimePlayQueue = var2;
      this.intentFilter = new IntentFilter();
      mMusicBinder = this;
      this.playMainHandler = new PlayMainHandler();
      var var3: WeakReference = new WeakReference<>(var1);
      this.mMusicServiceWeakReference = var3;
      var1 = var3.get() as MusicService;
      if (var1 != null) {
         this.initMusicPlayerEngine(var1);
      }

      this.notificationHelper = new NotificationHelper();
      this.callback = new MediaSessionCallback();
      if (this.mMusicServiceWeakReference != null) {
         var1 = this.mMusicServiceWeakReference.get();
         if (var1 != null) {
            var var7: MediaSessionCompat = var1.getMediaSession();
            if (var7 != null) {
               var7.setFlags(7);
            }
         }
      }

      if (this.mMusicServiceWeakReference != null) {
         var1 = this.mMusicServiceWeakReference.get();
         if (var1 != null) {
            var var10: MediaSessionCompat = var1.getMediaSession();
            if (var10 != null) {
               var10.setCallback(this.callback);
            }
         }
      }

      label39: {
         if (this.mMusicServiceWeakReference != null) {
            var1 = this.mMusicServiceWeakReference.get();
            if (var1 != null) {
               var13 = var1.getMediaSession();
               break label39;
            }
         }

         var13 = null;
      }

      if (var13 != null) {
         var13.setActive(true);
      }

      var var14: NotificationBroadcastReceiver = new NotificationBroadcastReceiver(this);
      var var16: IntentFilter = new IntentFilter();
      this.intentFilter = var16;
      var16.addAction("com.yfoo.newmusic.service.MusicNotification.pausePlay");
      this.intentFilter.addAction("com.yfoo.newmusic.service.MusicNotification.previous");
      this.intentFilter.addAction("com.yfoo.newmusic.service.MusicNotification.next");
      this.intentFilter.addAction("com.yfoo.newmusic.service.MusicNotification.like");
      this.intentFilter.addAction("com.yfoo.newmusic.service.MusicNotification.lyric");
      if (this.mMusicServiceWeakReference != null) {
         var var18: MusicService = this.mMusicServiceWeakReference.get();
         if (var18 != null) {
            var18.registerReceiver(var14, this.intentFilter);
         }
      }

      this.getHistoryPlayList();
      new Timer().schedule(new MusicBinder.SaveHistoryPlayListTimer(), 0L, 5000L);
      this.initEq();
   }

   private fun getHistoryPlayList() {
   }

   @JvmStatic
   fun getInstance(): MusicBinder

   private fun initEq() {
   }

   private fun initMusicPlayerEngine(musicService: MusicService) {
   }

   private fun initTelephony() {
   }

   private fun kuWoLyric(music: Music) {
   }

   @JvmStatic
   fun `kuWoLyric$lambda-8`(var0: Music, var1: MusicBinder)

   private fun loadImage(music: Music) {
   }

   private fun loadLyricFile(music: Music) {
   }

   private fun lyricFileExist(music: Music): Boolean {
   }

   private fun outImageFile(data: ByteArray) {
   }

   private fun outLyricFile(lyricText: String, music: Music) {
   }

   private fun playKuGou(music: Music) {
   }

   private fun playKuWo(music: Music) {
   }

   private fun playMaoEr(music: Music) {
   }

   private fun playMiGu(music: Music) {
   }

   private fun playNetEase(music: Music) {
   }

   private fun playQQ(music: Music) {
   }

   @JvmStatic
   fun `playQQ$lambda-7`(var0: MusicBinder, var1: Music, var2: java.lang.String)

   private fun readImage(data: ByteArray) {
   }

   private fun saveHistoryPlayList() {
   }

   private fun startMusic2(music: Music) {
   }

   private fun stopTimer() {
   }

   public fun addCallback(callback: PlayCallBack) {
   }

   public fun addNextPlay(music: Music?) {
   }

   public fun addPlayList(playIndex: Int, music: Music?) {
   }

   public fun addPlayList(playIndex: Int, list: ArrayList<Music>) {
   }

   public fun addPlayList(playIndex: Int, data: MutableList<Music>) {
   }

   public fun initCountDownTimer(millisInFuture: Long, countDownInterval: Long) {
   }

   public fun like() {
   }

   public fun like(music: Music) {
   }

   public fun matchingCover(music: Music) {
   }

   public fun musicIsLike(music: Music): Boolean {
   }

   public fun next() {
   }

   public fun playOrPause() {
   }

   public fun prev() {
   }

   public fun removeCallback(callback: PlayCallBack) {
   }

   public fun setOnCountDownTimerCallBack(onCountDownTimerCallBack: com.listendown.music.service.MusicBinder.OnCountDownTimerCallBack?) {
   }

   public fun starTimer(delay: Int, period: Int) {
   }

   public fun startFloatLyric() {
   }

   public fun startMusic(music: Music) {
   }

   public fun stop() {
   }

   public fun stopCountDownTimer() {
   }

   companion object Companion private constructor() {
      public const val PLAY_MODE_ORDER: Int
      public const val PLAY_MODE_RANDOM: Int
      public const val PLAY_MODE_SINGLE: Int
      private const val TAG: String
      private final lateinit var mMusicBinder: MusicBinder

      @JvmStatic
      fun {
         NativeUtil.classes2Init0(666);
      }


      public fun getInstance(): MusicBinder {
      }
   }

   interface OnCountDownTimerCallBack {
      public abstract fun onFinish() {
      }

      public abstract fun onTick(millisUntilFinished: Long) {
      }

      public abstract fun onTotalMilliseconds(TotalMilliseconds: Long) {
      }
   }

   internal class SaveHistoryPlayListTimer : TimerTask {
      @JvmStatic
      fun {
         NativeUtil.classes2Init0(177);
      }


      public override fun run() {
      }
   }

   private class SeekTimeTask : TimerTask {
      @JvmStatic
      fun {
         NativeUtil.classes2Init0(907);
      }


      public override fun run() {
      }
   }

   private class ServicePhoneStateListener : PhoneStateListener {
      @JvmStatic
      fun {
         NativeUtil.classes2Init0(199);
      }


      public open fun onCallStateChanged(state: Int, incomingNumber: String) {
      }
   }
}
