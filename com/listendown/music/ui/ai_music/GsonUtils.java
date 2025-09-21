package com.listendown.music.ui.ai_music;

import com.google.gson.Gson;
import com.hjq.gson.factory.GsonFactory;
import com.nmmedit.protect.NativeUtil;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;

public class GsonUtils {
   private static Gson sGson = GsonFactory.getSingletonGson();

   static {
      NativeUtil.classes2Init0(525);
   }

   private GsonUtils() {
   }

   public static native String beanToString(Object var0);

   public static native <T> T stringToBean(String var0, Class<T> var1);

   public static native <T> HashSet<T> stringToHashSet(String var0, Class<T> var1);

   public static native <T> LinkedHashSet<T> stringToLinkedHashSet(String var0, Class<T> var1);

   public static native <T> ArrayList<T> stringToList(String var0, Class<T> var1);
}
