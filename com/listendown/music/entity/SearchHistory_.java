package com.listendown.music.entity;

import com.nmmedit.protect.NativeUtil;
import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.internal.CursorFactory;
import io.objectbox.internal.IdGetter;

public final class SearchHistory_ implements EntityInfo<SearchHistory> {
   public static final Property<SearchHistory>[] __ALL_PROPERTIES;
   public static final CursorFactory<SearchHistory> __CURSOR_FACTORY = new SearchHistoryCursor.Factory();
   public static final String __DB_NAME = "SearchHistory";
   public static final Class<SearchHistory> __ENTITY_CLASS = SearchHistory.class;
   public static final int __ENTITY_ID = 8;
   public static final String __ENTITY_NAME = "SearchHistory";
   static final SearchHistory_.SearchHistoryIdGetter __ID_GETTER = new SearchHistory_.SearchHistoryIdGetter();
   public static final Property<SearchHistory> __ID_PROPERTY;
   public static final SearchHistory_ __INSTANCE;
   public static final Property<SearchHistory> id;
   public static final Property<SearchHistory> keyword;
   public static final Property<SearchHistory> time;

   static {
      NativeUtil.classes2Init0(897);
      SearchHistory_ var2 = new SearchHistory_();
      __INSTANCE = var2;
      Property var0 = new Property(var2, 0, 1, Long.class, "id", true, "id");
      id = var0;
      Property var1 = new Property(var2, 1, 2, String.class, "keyword");
      keyword = var1;
      Property var3 = new Property(var2, 2, 3, Long.class, "time");
      time = var3;
      __ALL_PROPERTIES = new Property[]{var0, var1, var3};
      __ID_PROPERTY = var0;
   }

   @Override
   public native Property<SearchHistory>[] getAllProperties();

   @Override
   public native CursorFactory<SearchHistory> getCursorFactory();

   @Override
   public native String getDbName();

   @Override
   public native Class<SearchHistory> getEntityClass();

   @Override
   public native int getEntityId();

   @Override
   public native String getEntityName();

   @Override
   public native IdGetter<SearchHistory> getIdGetter();

   @Override
   public native Property<SearchHistory> getIdProperty();

   static final class SearchHistoryIdGetter implements IdGetter<SearchHistory> {
      static {
         NativeUtil.classes2Init0(307);
      }

      public native long getId(SearchHistory var1);
   }
}
