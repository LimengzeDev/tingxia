package com.listendown.music.entity.music;

import com.nmmedit.protect.NativeUtil;
import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import io.objectbox.internal.CursorFactory;

public final class LikeMusicCursor extends Cursor<LikeMusic> {
   private static final LikeMusic_.LikeMusicIdGetter ID_GETTER = LikeMusic_.__ID_GETTER;
   private static final int __ID_album = LikeMusic_.album.id;
   private static final int __ID_albumId = LikeMusic_.albumId.id;
   private static final int __ID_coverUrl = LikeMusic_.coverUrl.id;
   private static final int __ID_coverUrl2 = LikeMusic_.coverUrl2.id;
   private static final int __ID_duration = LikeMusic_.duration.id;
   private static final int __ID_info = LikeMusic_.info.id;
   private static final int __ID_lyricText = LikeMusic_.lyricText.id;
   private static final int __ID_lyricText2 = LikeMusic_.lyricText2.id;
   private static final int __ID_lyricUrl = LikeMusic_.lyricUrl.id;
   private static final int __ID_mvUrl = LikeMusic_.mvUrl.id;
   private static final int __ID_path = LikeMusic_.path.id;
   private static final int __ID_singer = LikeMusic_.singer.id;
   private static final int __ID_songName = LikeMusic_.songName.id;
   private static final int __ID_tag = LikeMusic_.tag.id;
   private static final int __ID_time = LikeMusic_.time.id;
   private static final int __ID_type = LikeMusic_.type.id;
   private static final int __ID_videoId = LikeMusic_.videoId.id;
   private static final int __ID_year = LikeMusic_.year.id;

   static {
      NativeUtil.classes2Init0(580);
   }

   public LikeMusicCursor(Transaction var1, long var2, BoxStore var4) {
      super(var1, var2, LikeMusic_.__INSTANCE, var4);
   }

   public native long getId(LikeMusic var1);

   public native long put(LikeMusic var1);

   static final class Factory implements CursorFactory<LikeMusic> {
      static {
         NativeUtil.classes2Init0(359);
      }

      @Override
      public native Cursor<LikeMusic> createCursor(Transaction var1, long var2, BoxStore var4);
   }
}
