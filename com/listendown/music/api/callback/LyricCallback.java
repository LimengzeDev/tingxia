package com.listendown.music.api.callback

interface LyricCallback {
   public abstract fun onFailure(e: Exception) {
   }

   public abstract fun onLyric(lyricText: String) {
   }
}
