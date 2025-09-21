package com.listendown.music.api.callback

interface PlayUrlCallback {
   public abstract fun onFailure(e: Exception) {
   }

   public abstract fun onPlayUrl(url: String) {
   }
}
