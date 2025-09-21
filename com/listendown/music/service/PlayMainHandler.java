package com.listendown.music.service

import android.os.Handler
import android.os.Looper
import android.os.Message
import com.nmmedit.protect.NativeUtil

class PlayMainHandler : Handler(Looper.getMainLooper()) {
   @JvmStatic
   public PlayMainHandler.Companion Companion = new PlayMainHandler.Companion(null);
   @JvmStatic
   public int onContinue = 4;
   @JvmStatic
   public int onCurrentPosition = 8;
   @JvmStatic
   public int onDuration = 9;
   @JvmStatic
   public int onGetCoverFinish = 5;
   @JvmStatic
   public int onIsLike = 10;
   @JvmStatic
   public int onLyricFinish = 7;
   @JvmStatic
   public int onPause = 3;
   @JvmStatic
   public int onPlayState = 6;
   @JvmStatic
   public int onStart = 1;
   @JvmStatic
   public int onStop = 2;
   @JvmStatic
   public int onWait = 0;

   @JvmStatic
   fun {
      NativeUtil.classes2Init0(130);
   }


   public open fun handleMessage(msg: Message) {
   }

   public fun send(type: Int, obj: Any?) {
   }

   companion object Companion private constructor() {
      public const val onContinue: Int
      public const val onCurrentPosition: Int
      public const val onDuration: Int
      public const val onGetCoverFinish: Int
      public const val onIsLike: Int
      public const val onLyricFinish: Int
      public const val onPause: Int
      public const val onPlayState: Int
      public const val onStart: Int
      public const val onStop: Int
      public const val onWait: Int

   }
}
