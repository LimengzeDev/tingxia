package com.listendown.music.entity;

import com.nmmedit.protect.NativeUtil;
import io.objectbox.EntityInfo;
import io.objectbox.Property;
import io.objectbox.internal.CursorFactory;
import io.objectbox.internal.IdGetter;

public final class MusicCache_ implements EntityInfo<MusicCache> {
   public static final Property<MusicCache>[] __ALL_PROPERTIES;
   public static final CursorFactory<MusicCache> __CURSOR_FACTORY = new MusicCacheCursor.Factory();
   public static final String __DB_NAME = "MusicCache";
   public static final Class<MusicCache> __ENTITY_CLASS = MusicCache.class;
   public static final int __ENTITY_ID = 2;
   public static final String __ENTITY_NAME = "MusicCache";
   static final MusicCache_.MusicCacheIdGetter __ID_GETTER = new MusicCache_.MusicCacheIdGetter();
   public static final Property<MusicCache> __ID_PROPERTY;
   public static final MusicCache_ __INSTANCE;
   public static final Property<MusicCache> id;
   public static final Property<MusicCache> musicId;
   public static final Property<MusicCache> musicType;
   public static final Property<MusicCache> musicUrl;
   public static final Property<MusicCache> time;

   static {
      NativeUtil.classes2Init0(634);
      MusicCache_ var4 = new MusicCache_();
      __INSTANCE = var4;
      Property var2 = new Property(var4, 0, 2, Long.class, "id", true, "id");
      id = var2;
      Property var1 = new Property(var4, 1, 3, long.class, "time");
      time = var1;
      Property var0 = new Property(var4, 2, 4, String.class, "musicId");
      musicId = var0;
      Property var3 = new Property(var4, 3, 5, String.class, "musicUrl");
      musicUrl = var3;
      Property var5 = new Property(var4, 4, 6, int.class, "musicType");
      musicType = var5;
      __ALL_PROPERTIES = new Property[]{var2, var1, var0, var3, var5};
      __ID_PROPERTY = var2;
   }

   @Override
   public native Property<MusicCache>[] getAllProperties();

   @Override
   public native CursorFactory<MusicCache> getCursorFactory();

   @Override
   public native String getDbName();

   @Override
   public native Class<MusicCache> getEntityClass();

   @Override
   public native int getEntityId();

   @Override
   public native String getEntityName();

   @Override
   public native IdGetter<MusicCache> getIdGetter();

   @Override
   public native Property<MusicCache> getIdProperty();

   static final class MusicCacheIdGetter implements IdGetter<MusicCache> {
      static {
         NativeUtil.classes2Init0(676);
      }

      public native long getId(MusicCache var1);
   }
}
