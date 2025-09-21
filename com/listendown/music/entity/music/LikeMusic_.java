package com.listendown.music.entity.music;

import com.nmmedit.protect.NativeUtil;
import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.internal.CursorFactory;
import io.objectbox.internal.IdGetter;

public final class LikeMusic_ implements EntityInfo<LikeMusic> {
   public static final Property<LikeMusic>[] __ALL_PROPERTIES;
   public static final CursorFactory<LikeMusic> __CURSOR_FACTORY = new LikeMusicCursor.Factory();
   public static final String __DB_NAME = "LikeMusic";
   public static final Class<LikeMusic> __ENTITY_CLASS = LikeMusic.class;
   public static final int __ENTITY_ID = 4;
   public static final String __ENTITY_NAME = "LikeMusic";
   static final LikeMusic_.LikeMusicIdGetter __ID_GETTER = new LikeMusic_.LikeMusicIdGetter();
   public static final Property<LikeMusic> __ID_PROPERTY;
   public static final LikeMusic_ __INSTANCE;
   public static final Property<LikeMusic> album;
   public static final Property<LikeMusic> albumId;
   public static final Property<LikeMusic> coverUrl;
   public static final Property<LikeMusic> coverUrl2;
   public static final Property<LikeMusic> duration;
   public static final Property<LikeMusic> id;
   public static final Property<LikeMusic> info;
   public static final Property<LikeMusic> lyricText;
   public static final Property<LikeMusic> lyricText2;
   public static final Property<LikeMusic> lyricUrl;
   public static final Property<LikeMusic> mvUrl;
   public static final Property<LikeMusic> path;
   public static final Property<LikeMusic> singer;
   public static final Property<LikeMusic> songName;
   public static final Property<LikeMusic> tag;
   public static final Property<LikeMusic> time;
   public static final Property<LikeMusic> type;
   public static final Property<LikeMusic> videoId;
   public static final Property<LikeMusic> year;

   static {
      NativeUtil.classes2Init0(68);
      LikeMusic_ var18 = new LikeMusic_();
      __INSTANCE = var18;
      Property var14 = new Property(var18, 0, 1, Long.class, "id", true, "id");
      id = var14;
      Property var11 = new Property(var18, 1, 2, String.class, "singer");
      singer = var11;
      Property var8 = new Property(var18, 2, 3, String.class, "songName");
      songName = var8;
      Property var4 = new Property(var18, 3, 4, String.class, "album");
      album = var4;
      Property var16 = new Property(var18, 4, 5, String.class, "coverUrl");
      coverUrl = var16;
      Property var1 = new Property(var18, 5, 6, String.class, "coverUrl2");
      coverUrl2 = var1;
      Property var0 = new Property(var18, 6, 7, String.class, "year");
      year = var0;
      Property var17 = new Property(var18, 7, 8, String.class, "mvUrl");
      mvUrl = var17;
      Property var6 = new Property(var18, 8, 9, String.class, "lyricUrl");
      lyricUrl = var6;
      Property var9 = new Property(var18, 9, 10, String.class, "lyricText");
      lyricText = var9;
      Property var2 = new Property(var18, 10, 11, String.class, "videoId");
      videoId = var2;
      Property var10 = new Property(var18, 11, 12, String.class, "lyricText2");
      lyricText2 = var10;
      Property var5 = new Property(var18, 12, 13, String.class, "info");
      info = var5;
      Property var7 = new Property(var18, 13, 14, int.class, "type");
      type = var7;
      Property var13 = new Property(var18, 14, 15, String.class, "path");
      path = var13;
      Property var15 = new Property(var18, 15, 16, String.class, "tag");
      tag = var15;
      Property var3 = new Property(var18, 16, 17, int.class, "duration");
      duration = var3;
      Property var12 = new Property(var18, 17, 18, int.class, "albumId");
      albumId = var12;
      Property var19 = new Property(var18, 18, 19, long.class, "time");
      time = var19;
      __ALL_PROPERTIES = new Property[]{
         var14, var11, var8, var4, var16, var1, var0, var17, var6, var9, var2, var10, var5, var7, var13, var15, var3, var12, var19
      };
      __ID_PROPERTY = var14;
   }

   @Override
   public native Property<LikeMusic>[] getAllProperties();

   @Override
   public native CursorFactory<LikeMusic> getCursorFactory();

   @Override
   public native String getDbName();

   @Override
   public native Class<LikeMusic> getEntityClass();

   @Override
   public native int getEntityId();

   @Override
   public native String getEntityName();

   @Override
   public native IdGetter<LikeMusic> getIdGetter();

   @Override
   public native Property<LikeMusic> getIdProperty();

   static final class LikeMusicIdGetter implements IdGetter<LikeMusic> {
      static {
         NativeUtil.classes2Init0(768);
      }

      public native long getId(LikeMusic var1);
   }
}
