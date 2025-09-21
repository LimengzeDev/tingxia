package com.listendown.music.entity.music;

import com.nmmedit.protect.NativeUtil;
import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import io.objectbox.internal.CursorFactory;

public final class LocalMusicCursor extends Cursor<LocalMusic> {
   private static final LocalMusic_.LocalMusicIdGetter ID_GETTER = LocalMusic_.__ID_GETTER;
   private static final int __ID_album = LocalMusic_.album.id;
   private static final int __ID_albumId = LocalMusic_.albumId.id;
   private static final int __ID_coverUrl = LocalMusic_.coverUrl.id;
   private static final int __ID_coverUrl2 = LocalMusic_.coverUrl2.id;
   private static final int __ID_duration = LocalMusic_.duration.id;
   private static final int __ID_info = LocalMusic_.info.id;
   private static final int __ID_lyricText = LocalMusic_.lyricText.id;
   private static final int __ID_lyricText2 = LocalMusic_.lyricText2.id;
   private static final int __ID_lyricUrl = LocalMusic_.lyricUrl.id;
   private static final int __ID_mvUrl = LocalMusic_.mvUrl.id;
   private static final int __ID_path = LocalMusic_.path.id;
   private static final int __ID_singer = LocalMusic_.singer.id;
   private static final int __ID_songName = LocalMusic_.songName.id;
   private static final int __ID_tag = LocalMusic_.tag.id;
   private static final int __ID_time = LocalMusic_.time.id;
   private static final int __ID_type = LocalMusic_.type.id;
   private static final int __ID_videoId = LocalMusic_.videoId.id;
   private static final int __ID_year = LocalMusic_.year.id;

   static {
      NativeUtil.classes2Init0(127);
   }

   public LocalMusicCursor(Transaction var1, long var2, BoxStore var4) {
      super(var1, var2, LocalMusic_.__INSTANCE, var4);
   }

   public native long getId(LocalMusic var1);

   public native long put(LocalMusic var1);

   static final class Factory implements CursorFactory<LocalMusic> {
      static {
         NativeUtil.classes2Init0(79);
      }

      @Override
      public native Cursor<LocalMusic> createCursor(Transaction var1, long var2, BoxStore var4);
   }
}
