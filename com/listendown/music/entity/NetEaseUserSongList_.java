package com.listendown.music.entity;

import com.nmmedit.protect.NativeUtil;
import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.internal.CursorFactory;
import io.objectbox.internal.IdGetter;

public final class NetEaseUserSongList_ implements EntityInfo<NetEaseUserSongList> {
   public static final Property<NetEaseUserSongList>[] __ALL_PROPERTIES;
   public static final CursorFactory<NetEaseUserSongList> __CURSOR_FACTORY = new NetEaseUserSongListCursor.Factory();
   public static final String __DB_NAME = "NetEaseUserSongList";
   public static final Class<NetEaseUserSongList> __ENTITY_CLASS = NetEaseUserSongList.class;
   public static final int __ENTITY_ID = 7;
   public static final String __ENTITY_NAME = "NetEaseUserSongList";
   static final NetEaseUserSongList_.NetEaseUserSongListIdGetter __ID_GETTER = new NetEaseUserSongList_.NetEaseUserSongListIdGetter();
   public static final Property<NetEaseUserSongList> __ID_PROPERTY;
   public static final NetEaseUserSongList_ __INSTANCE;
   public static final Property<NetEaseUserSongList> coverUrl;
   public static final Property<NetEaseUserSongList> id;
   public static final Property<NetEaseUserSongList> info;
   public static final Property<NetEaseUserSongList> songListId;
   public static final Property<NetEaseUserSongList> time;
   public static final Property<NetEaseUserSongList> title;
   public static final Property<NetEaseUserSongList> url;

   static {
      NativeUtil.classes2Init0(316);
      NetEaseUserSongList_ var6 = new NetEaseUserSongList_();
      __INSTANCE = var6;
      Property var2 = new Property(var6, 0, 1, Long.class, "id", true, "id");
      id = var2;
      Property var3 = new Property(var6, 1, 2, String.class, "title");
      title = var3;
      Property var4 = new Property(var6, 2, 3, String.class, "info");
      info = var4;
      Property var0 = new Property(var6, 3, 4, String.class, "coverUrl");
      coverUrl = var0;
      Property var5 = new Property(var6, 4, 5, String.class, "url");
      url = var5;
      Property var1 = new Property(var6, 5, 6, String.class, "songListId");
      songListId = var1;
      Property var7 = new Property(var6, 6, 7, long.class, "time");
      time = var7;
      __ALL_PROPERTIES = new Property[]{var2, var3, var4, var0, var5, var1, var7};
      __ID_PROPERTY = var2;
   }

   @Override
   public native Property<NetEaseUserSongList>[] getAllProperties();

   @Override
   public native CursorFactory<NetEaseUserSongList> getCursorFactory();

   @Override
   public native String getDbName();

   @Override
   public native Class<NetEaseUserSongList> getEntityClass();

   @Override
   public native int getEntityId();

   @Override
   public native String getEntityName();

   @Override
   public native IdGetter<NetEaseUserSongList> getIdGetter();

   @Override
   public native Property<NetEaseUserSongList> getIdProperty();

   static final class NetEaseUserSongListIdGetter implements IdGetter<NetEaseUserSongList> {
      static {
         NativeUtil.classes2Init0(979);
      }

      public native long getId(NetEaseUserSongList var1);
   }
}
