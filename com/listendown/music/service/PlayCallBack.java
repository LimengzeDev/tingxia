package com.listendown.music.service

import android.graphics.Bitmap
import com.listendown.music.entity.music.Music

interface PlayCallBack {
   public abstract fun onContinue() {
   }

   public abstract fun onCurrentPosition(position: Int) {
   }

   public abstract fun onDuration(duration: Int?) {
   }

   public abstract fun onGetCoverFinish(bitmap: Bitmap) {
   }

   public abstract fun onIsLike(isLike: Boolean) {
   }

   public abstract fun onLyricFinish(lyric: String) {
   }

   public abstract fun onPause() {
   }

   public abstract fun onPlayState(state: Int) {
   }

   public abstract fun onStart(music: Music) {
   }

   public abstract fun onStop() {
   }

   public abstract fun onWaiting(music: Music) {
   }

   object PlaySateCode private constructor() {
      @JvmStatic
      public PlayCallBack.PlaySateCode INSTANCE = new PlayCallBack.PlaySateCode();

      public const val PLAY_STATE_BUFFER: Int = 5
      public const val PLAY_STATE_BUFFER_FINISH: Int = 6
      public const val PLAY_STATE_CONTINUE: Int = 2
      public const val PLAY_STATE_ERROR: Int = -1
      public const val PLAY_STATE_FINISH: Int = 4
      public const val PLAY_STATE_PAUSE: Int = 3
      public const val PLAY_STATE_START: Int = 1
      public const val PLAY_STATE_STOP: Int = 7
      public const val PLAY_STATE_WAIT: Int = 0

   }
}
