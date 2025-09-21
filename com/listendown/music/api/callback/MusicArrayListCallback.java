package com.listendown.music.api.callback

import com.listendown.music.entity.music.Music
import java.util.ArrayList

interface MusicArrayListCallback {
   public abstract fun onMusicList(list: ArrayList<Music>) {
   }
}
