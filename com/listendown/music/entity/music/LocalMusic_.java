package com.listendown.music.entity.music;

import com.nmmedit.protect.NativeUtil;
import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.internal.CursorFactory;
import io.objectbox.internal.IdGetter;

public final class LocalMusic_ implements EntityInfo<LocalMusic> {
   public static final Property<LocalMusic>[] __ALL_PROPERTIES;
   public static final CursorFactory<LocalMusic> __CURSOR_FACTORY = new LocalMusicCursor.Factory();
   public static final String __DB_NAME = "LocalMusic";
   public static final Class<LocalMusic> __ENTITY_CLASS = LocalMusic.class;
   public static final int __ENTITY_ID = 3;
   public static final String __ENTITY_NAME = "LocalMusic";
   static final LocalMusic_.LocalMusicIdGetter __ID_GETTER = new LocalMusic_.LocalMusicIdGetter();
   public static final Property<LocalMusic> __ID_PROPERTY;
   public static final LocalMusic_ __INSTANCE;
   public static final Property<LocalMusic> album;
   public static final Property<LocalMusic> albumId;
   public static final Property<LocalMusic> coverUrl;
   public static final Property<LocalMusic> coverUrl2;
   public static final Property<LocalMusic> duration;
   public static final Property<LocalMusic> id;
   public static final Property<LocalMusic> info;
   public static final Property<LocalMusic> lyricText;
   public static final Property<LocalMusic> lyricText2;
   public static final Property<LocalMusic> lyricUrl;
   public static final Property<LocalMusic> mvUrl;
   public static final Property<LocalMusic> path;
   public static final Property<LocalMusic> singer;
   public static final Property<LocalMusic> songName;
   public static final Property<LocalMusic> tag;
   public static final Property<LocalMusic> time;
   public static final Property<LocalMusic> type;
   public static final Property<LocalMusic> videoId;
   public static final Property<LocalMusic> year;

   static {
      NativeUtil.classes2Init0(441);
      LocalMusic_ var18 = new LocalMusic_();
      __INSTANCE = var18;
      Property var2 = new Property(var18, 0, 1, Long.class, "id", true, "id");
      id = var2;
      Property var4 = new Property(var18, 1, 2, String.class, "singer");
      singer = var4;
      Property var10 = new Property(var18, 2, 3, String.class, "songName");
      songName = var10;
      Property var11 = new Property(var18, 3, 4, String.class, "album");
      album = var11;
      Property var12 = new Property(var18, 4, 5, String.class, "coverUrl");
      coverUrl = var12;
      Property var9 = new Property(var18, 5, 6, String.class, "coverUrl2");
      coverUrl2 = var9;
      Property var8 = new Property(var18, 6, 7, String.class, "year");
      year = var8;
      Property var0 = new Property(var18, 7, 8, String.class, "mvUrl");
      mvUrl = var0;
      Property var15 = new Property(var18, 8, 9, String.class, "lyricUrl");
      lyricUrl = var15;
      Property var3 = new Property(var18, 9, 10, String.class, "lyricText");
      lyricText = var3;
      Property var17 = new Property(var18, 10, 11, String.class, "videoId");
      videoId = var17;
      Property var13 = new Property(var18, 11, 12, String.class, "lyricText2");
      lyricText2 = var13;
      Property var7 = new Property(var18, 12, 13, String.class, "info");
      info = var7;
      Property var16 = new Property(var18, 13, 14, int.class, "type");
      type = var16;
      Property var14 = new Property(var18, 14, 15, String.class, "path");
      path = var14;
      Property var5 = new Property(var18, 15, 16, String.class, "tag");
      tag = var5;
      Property var6 = new Property(var18, 16, 17, int.class, "duration");
      duration = var6;
      Property var1 = new Property(var18, 17, 18, int.class, "albumId");
      albumId = var1;
      Property var19 = new Property(var18, 18, 19, long.class, "time");
      time = var19;
      __ALL_PROPERTIES = new Property[]{
         var2, var4, var10, var11, var12, var9, var8, var0, var15, var3, var17, var13, var7, var16, var14, var5, var6, var1, var19
      };
      __ID_PROPERTY = var2;
   }

   @Override
   public native Property<LocalMusic>[] getAllProperties();

   @Override
   public native CursorFactory<LocalMusic> getCursorFactory();

   @Override
   public native String getDbName();

   @Override
   public native Class<LocalMusic> getEntityClass();

   @Override
   public native int getEntityId();

   @Override
   public native String getEntityName();

   @Override
   public native IdGetter<LocalMusic> getIdGetter();

   @Override
   public native Property<LocalMusic> getIdProperty();

   static final class LocalMusicIdGetter implements IdGetter<LocalMusic> {
      static {
         NativeUtil.classes2Init0(737);
      }

      public native long getId(LocalMusic var1);
   }
}
