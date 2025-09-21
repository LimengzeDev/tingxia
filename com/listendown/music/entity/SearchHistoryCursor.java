package com.listendown.music.entity;

import com.nmmedit.protect.NativeUtil;
import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import io.objectbox.internal.CursorFactory;

public final class SearchHistoryCursor extends Cursor<SearchHistory> {
   private static final SearchHistory_.SearchHistoryIdGetter ID_GETTER = SearchHistory_.__ID_GETTER;
   private static final int __ID_keyword = SearchHistory_.keyword.id;
   private static final int __ID_time = SearchHistory_.time.id;

   static {
      NativeUtil.classes2Init0(880);
   }

   public SearchHistoryCursor(Transaction var1, long var2, BoxStore var4) {
      super(var1, var2, SearchHistory_.__INSTANCE, var4);
   }

   public native long getId(SearchHistory var1);

   public native long put(SearchHistory var1);

   static final class Factory implements CursorFactory<SearchHistory> {
      static {
         NativeUtil.classes2Init0(523);
      }

      @Override
      public native Cursor<SearchHistory> createCursor(Transaction var1, long var2, BoxStore var4);
   }
}
