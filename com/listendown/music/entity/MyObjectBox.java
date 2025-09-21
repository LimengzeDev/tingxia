package com.listendown.music.entity;

import com.nmmedit.protect.NativeUtil;
import io.objectbox.BoxStoreBuilder;
import io.objectbox.ModelBuilder;

public class MyObjectBox {
   static {
      NativeUtil.classes2Init0(528);
   }

   private static native void buildEntityCustomSongList(ModelBuilder var0);

   private static native void buildEntityLikeMusic(ModelBuilder var0);

   private static native void buildEntityLocalMusic(ModelBuilder var0);

   private static native void buildEntityMusicCache(ModelBuilder var0);

   private static native void buildEntityNetEaseUserSongList(ModelBuilder var0);

   private static native void buildEntityPlayHistoryMusic(ModelBuilder var0);

   private static native void buildEntitySearchHistory(ModelBuilder var0);

   public static native BoxStoreBuilder builder();

   private static native byte[] getModel();
}
