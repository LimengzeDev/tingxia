package com.listendown.music.utils;

import com.nmmedit.protect.NativeUtil;
import java.util.List;

public class ListUtil {
   static {
      NativeUtil.classes2Init0(531);
   }

   public static native <T> List<T> castList(Object var0, Class<T> var1);

   public static native List<?> copyList(List<?> var0);

   public static native Object copyObj(Object var0);

   public static native <E> List<E> deepCopy(List<E> var0);
}
