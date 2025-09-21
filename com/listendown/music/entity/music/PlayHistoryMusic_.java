package com.listendown.music.entity.music;

import com.nmmedit.protect.NativeUtil;
import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.internal.CursorFactory;
import io.objectbox.internal.IdGetter;

public final class PlayHistoryMusic_ implements EntityInfo<PlayHistoryMusic> {
   public static final Property<PlayHistoryMusic>[] __ALL_PROPERTIES;
   public static final CursorFactory<PlayHistoryMusic> __CURSOR_FACTORY = new PlayHistoryMusicCursor.Factory();
   public static final String __DB_NAME = "PlayHistoryMusic";
   public static final Class<PlayHistoryMusic> __ENTITY_CLASS = PlayHistoryMusic.class;
   public static final int __ENTITY_ID = 5;
   public static final String __ENTITY_NAME = "PlayHistoryMusic";
   static final PlayHistoryMusic_.PlayHistoryMusicIdGetter __ID_GETTER = new PlayHistoryMusic_.PlayHistoryMusicIdGetter();
   public static final Property<PlayHistoryMusic> __ID_PROPERTY;
   public static final PlayHistoryMusic_ __INSTANCE;
   public static final Property<PlayHistoryMusic> album;
   public static final Property<PlayHistoryMusic> albumId;
   public static final Property<PlayHistoryMusic> coverUrl;
   public static final Property<PlayHistoryMusic> coverUrl2;
   public static final Property<PlayHistoryMusic> duration;
   public static final Property<PlayHistoryMusic> id;
   public static final Property<PlayHistoryMusic> info;
   public static final Property<PlayHistoryMusic> lyricText;
   public static final Property<PlayHistoryMusic> lyricText2;
   public static final Property<PlayHistoryMusic> lyricUrl;
   public static final Property<PlayHistoryMusic> mvUrl;
   public static final Property<PlayHistoryMusic> path;
   public static final Property<PlayHistoryMusic> singer;
   public static final Property<PlayHistoryMusic> songName;
   public static final Property<PlayHistoryMusic> tag;
   public static final Property<PlayHistoryMusic> time;
   public static final Property<PlayHistoryMusic> type;
   public static final Property<PlayHistoryMusic> videoId;
   public static final Property<PlayHistoryMusic> year;

   static {
      NativeUtil.classes2Init0(883);
      PlayHistoryMusic_ var18 = new PlayHistoryMusic_();
      __INSTANCE = var18;
      Property var0 = new Property(var18, 0, 1, Long.class, "id", true, "id");
      id = var0;
      Property var14 = new Property(var18, 1, 2, String.class, "singer");
      singer = var14;
      Property var4 = new Property(var18, 2, 3, String.class, "songName");
      songName = var4;
      Property var7 = new Property(var18, 3, 4, String.class, "album");
      album = var7;
      Property var9 = new Property(var18, 4, 5, String.class, "coverUrl");
      coverUrl = var9;
      Property var16 = new Property(var18, 5, 6, String.class, "coverUrl2");
      coverUrl2 = var16;
      Property var12 = new Property(var18, 6, 7, String.class, "year");
      year = var12;
      Property var5 = new Property(var18, 7, 8, String.class, "mvUrl");
      mvUrl = var5;
      Property var6 = new Property(var18, 8, 9, String.class, "lyricUrl");
      lyricUrl = var6;
      Property var1 = new Property(var18, 9, 10, String.class, "lyricText");
      lyricText = var1;
      Property var2 = new Property(var18, 10, 11, String.class, "videoId");
      videoId = var2;
      Property var8 = new Property(var18, 11, 12, String.class, "lyricText2");
      lyricText2 = var8;
      Property var10 = new Property(var18, 12, 13, String.class, "info");
      info = var10;
      Property var13 = new Property(var18, 13, 14, int.class, "type");
      type = var13;
      Property var11 = new Property(var18, 14, 15, String.class, "path");
      path = var11;
      Property var15 = new Property(var18, 15, 16, String.class, "tag");
      tag = var15;
      Property var17 = new Property(var18, 16, 17, int.class, "duration");
      duration = var17;
      Property var3 = new Property(var18, 17, 18, int.class, "albumId");
      albumId = var3;
      Property var19 = new Property(var18, 18, 19, long.class, "time");
      time = var19;
      __ALL_PROPERTIES = new Property[]{
         var0, var14, var4, var7, var9, var16, var12, var5, var6, var1, var2, var8, var10, var13, var11, var15, var17, var3, var19
      };
      __ID_PROPERTY = var0;
   }

   @Override
   public native Property<PlayHistoryMusic>[] getAllProperties();

   @Override
   public native CursorFactory<PlayHistoryMusic> getCursorFactory();

   @Override
   public native String getDbName();

   @Override
   public native Class<PlayHistoryMusic> getEntityClass();

   @Override
   public native int getEntityId();

   @Override
   public native String getEntityName();

   @Override
   public native IdGetter<PlayHistoryMusic> getIdGetter();

   @Override
   public native Property<PlayHistoryMusic> getIdProperty();

   static final class PlayHistoryMusicIdGetter implements IdGetter<PlayHistoryMusic> {
      static {
         NativeUtil.classes2Init0(763);
      }

      public native long getId(PlayHistoryMusic var1);
   }
}
