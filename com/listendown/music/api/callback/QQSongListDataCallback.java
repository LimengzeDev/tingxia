package com.listendown.music.api.callback

import com.listendown.music.entity.QQSongListItem
import java.util.ArrayList

interface QQSongListDataCallback {
   public abstract fun onSongListItem(list: ArrayList<QQSongListItem>) {
   }
}
