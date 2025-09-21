package com.listendown.music.entity;

import com.nmmedit.protect.NativeUtil;
import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import io.objectbox.internal.CursorFactory;

public final class CustomSongListCursor extends Cursor<CustomSongList> {
   private static final CustomSongList_.CustomSongListIdGetter ID_GETTER = CustomSongList_.__ID_GETTER;
   private static final int __ID_cover = CustomSongList_.cover.id;
   private static final int __ID_jsonText = CustomSongList_.jsonText.id;
   private static final int __ID_time = CustomSongList_.time.id;
   private static final int __ID_title = CustomSongList_.title.id;
   private static final int __ID_url = CustomSongList_.url.id;

   static {
      NativeUtil.classes2Init0(193);
   }

   public CustomSongListCursor(Transaction var1, long var2, BoxStore var4) {
      super(var1, var2, CustomSongList_.__INSTANCE, var4);
   }

   public native long getId(CustomSongList var1);

   public native long put(CustomSongList var1);

   static final class Factory implements CursorFactory<CustomSongList> {
      static {
         NativeUtil.classes2Init0(1028);
      }

      @Override
      public native Cursor<CustomSongList> createCursor(Transaction var1, long var2, BoxStore var4);
   }
}
