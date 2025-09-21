package com.listendown.music.api.callback

import com.listendown.music.entity.music.Music
import java.util.ArrayList

interface QQSongListDetailsDataCallback {
   public abstract fun onLogoInfo(logo: String, dissname: String, desc: String) {
   }

   public abstract fun onSongListItem(list: ArrayList<Music>) {
   }
}
