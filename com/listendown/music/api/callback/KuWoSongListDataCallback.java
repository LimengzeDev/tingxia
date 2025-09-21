package com.listendown.music.api.callback

import com.listendown.music.entity.kuWoSongList.KuWoSongListItem
import java.util.ArrayList

interface KuWoSongListDataCallback {
   public abstract fun onSongListItem(list: ArrayList<KuWoSongListItem>) {
   }
}
