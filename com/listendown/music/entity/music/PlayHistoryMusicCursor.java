package com.listendown.music.entity.music;

import com.nmmedit.protect.NativeUtil;
import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import io.objectbox.internal.CursorFactory;

public final class PlayHistoryMusicCursor extends Cursor<PlayHistoryMusic> {
   private static final PlayHistoryMusic_.PlayHistoryMusicIdGetter ID_GETTER = PlayHistoryMusic_.__ID_GETTER;
   private static final int __ID_album = PlayHistoryMusic_.album.id;
   private static final int __ID_albumId = PlayHistoryMusic_.albumId.id;
   private static final int __ID_coverUrl = PlayHistoryMusic_.coverUrl.id;
   private static final int __ID_coverUrl2 = PlayHistoryMusic_.coverUrl2.id;
   private static final int __ID_duration = PlayHistoryMusic_.duration.id;
   private static final int __ID_info = PlayHistoryMusic_.info.id;
   private static final int __ID_lyricText = PlayHistoryMusic_.lyricText.id;
   private static final int __ID_lyricText2 = PlayHistoryMusic_.lyricText2.id;
   private static final int __ID_lyricUrl = PlayHistoryMusic_.lyricUrl.id;
   private static final int __ID_mvUrl = PlayHistoryMusic_.mvUrl.id;
   private static final int __ID_path = PlayHistoryMusic_.path.id;
   private static final int __ID_singer = PlayHistoryMusic_.singer.id;
   private static final int __ID_songName = PlayHistoryMusic_.songName.id;
   private static final int __ID_tag = PlayHistoryMusic_.tag.id;
   private static final int __ID_time = PlayHistoryMusic_.time.id;
   private static final int __ID_type = PlayHistoryMusic_.type.id;
   private static final int __ID_videoId = PlayHistoryMusic_.videoId.id;
   private static final int __ID_year = PlayHistoryMusic_.year.id;

   static {
      NativeUtil.classes2Init0(572);
   }

   public PlayHistoryMusicCursor(Transaction var1, long var2, BoxStore var4) {
      super(var1, var2, PlayHistoryMusic_.__INSTANCE, var4);
   }

   public native long getId(PlayHistoryMusic var1);

   public native long put(PlayHistoryMusic var1);

   static final class Factory implements CursorFactory<PlayHistoryMusic> {
      static {
         NativeUtil.classes2Init0(407);
      }

      @Override
      public native Cursor<PlayHistoryMusic> createCursor(Transaction var1, long var2, BoxStore var4);
   }
}
