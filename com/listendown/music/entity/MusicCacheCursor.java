package com.listendown.music.entity;

import com.nmmedit.protect.NativeUtil;
import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import io.objectbox.internal.CursorFactory;

public final class MusicCacheCursor extends Cursor<MusicCache> {
   private static final MusicCache_.MusicCacheIdGetter ID_GETTER = MusicCache_.__ID_GETTER;
   private static final int __ID_musicId = MusicCache_.musicId.id;
   private static final int __ID_musicType = MusicCache_.musicType.id;
   private static final int __ID_musicUrl = MusicCache_.musicUrl.id;
   private static final int __ID_time = MusicCache_.time.id;

   static {
      NativeUtil.classes2Init0(53);
   }

   public MusicCacheCursor(Transaction var1, long var2, BoxStore var4) {
      super(var1, var2, MusicCache_.__INSTANCE, var4);
   }

   public native long getId(MusicCache var1);

   public native long put(MusicCache var1);

   static final class Factory implements CursorFactory<MusicCache> {
      static {
         NativeUtil.classes2Init0(102);
      }

      @Override
      public native Cursor<MusicCache> createCursor(Transaction var1, long var2, BoxStore var4);
   }
}
