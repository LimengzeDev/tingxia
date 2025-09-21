package com.listendown.music.entity;

import com.nmmedit.protect.NativeUtil;
import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import io.objectbox.internal.CursorFactory;

public final class NetEaseUserSongListCursor extends Cursor<NetEaseUserSongList> {
   private static final NetEaseUserSongList_.NetEaseUserSongListIdGetter ID_GETTER = NetEaseUserSongList_.__ID_GETTER;
   private static final int __ID_coverUrl = NetEaseUserSongList_.coverUrl.id;
   private static final int __ID_info = NetEaseUserSongList_.info.id;
   private static final int __ID_songListId = NetEaseUserSongList_.songListId.id;
   private static final int __ID_time = NetEaseUserSongList_.time.id;
   private static final int __ID_title = NetEaseUserSongList_.title.id;
   private static final int __ID_url = NetEaseUserSongList_.url.id;

   static {
      NativeUtil.classes2Init0(444);
   }

   public NetEaseUserSongListCursor(Transaction var1, long var2, BoxStore var4) {
      super(var1, var2, NetEaseUserSongList_.__INSTANCE, var4);
   }

   public native long getId(NetEaseUserSongList var1);

   public native long put(NetEaseUserSongList var1);

   static final class Factory implements CursorFactory<NetEaseUserSongList> {
      static {
         NativeUtil.classes2Init0(5);
      }

      @Override
      public native Cursor<NetEaseUserSongList> createCursor(Transaction var1, long var2, BoxStore var4);
   }
}
