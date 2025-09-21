package com.listendown.music.entity;

import com.nmmedit.protect.NativeUtil;
import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.internal.CursorFactory;
import io.objectbox.internal.IdGetter;

public final class CustomSongList_ implements EntityInfo<CustomSongList> {
   public static final Property<CustomSongList>[] __ALL_PROPERTIES;
   public static final CursorFactory<CustomSongList> __CURSOR_FACTORY = new CustomSongListCursor.Factory();
   public static final String __DB_NAME = "CustomSongList";
   public static final Class<CustomSongList> __ENTITY_CLASS = CustomSongList.class;
   public static final int __ENTITY_ID = 6;
   public static final String __ENTITY_NAME = "CustomSongList";
   static final CustomSongList_.CustomSongListIdGetter __ID_GETTER = new CustomSongList_.CustomSongListIdGetter();
   public static final Property<CustomSongList> __ID_PROPERTY;
   public static final CustomSongList_ __INSTANCE;
   public static final Property<CustomSongList> cover;
   public static final Property<CustomSongList> id;
   public static final Property<CustomSongList> jsonText;
   public static final Property<CustomSongList> time;
   public static final Property<CustomSongList> title;
   public static final Property<CustomSongList> url;

   static {
      NativeUtil.classes2Init0(194);
      CustomSongList_ var5 = new CustomSongList_();
      __INSTANCE = var5;
      Property var0 = new Property(var5, 0, 1, Long.class, "id", true, "id");
      id = var0;
      Property var4 = new Property(var5, 1, 2, String.class, "title");
      title = var4;
      Property var1 = new Property(var5, 2, 3, String.class, "cover");
      cover = var1;
      Property var3 = new Property(var5, 3, 4, String.class, "url");
      url = var3;
      Property var2 = new Property(var5, 4, 5, String.class, "jsonText");
      jsonText = var2;
      Property var6 = new Property(var5, 5, 6, long.class, "time");
      time = var6;
      __ALL_PROPERTIES = new Property[]{var0, var4, var1, var3, var2, var6};
      __ID_PROPERTY = var0;
   }

   @Override
   public native Property<CustomSongList>[] getAllProperties();

   @Override
   public native CursorFactory<CustomSongList> getCursorFactory();

   @Override
   public native String getDbName();

   @Override
   public native Class<CustomSongList> getEntityClass();

   @Override
   public native int getEntityId();

   @Override
   public native String getEntityName();

   @Override
   public native IdGetter<CustomSongList> getIdGetter();

   @Override
   public native Property<CustomSongList> getIdProperty();

   static final class CustomSongListIdGetter implements IdGetter<CustomSongList> {
      static {
         NativeUtil.classes2Init0(720);
      }

      public native long getId(CustomSongList var1);
   }
}
