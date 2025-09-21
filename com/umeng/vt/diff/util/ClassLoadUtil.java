package com.umeng.vt.diff.util;

import android.text.TextUtils;

public class ClassLoadUtil {
   public static Class<?> findClass(String var0) {
      try {
         return TextUtils.isEmpty(var0) ? null : Class.forName(var0);
      } finally {
         ;
      }
   }
}
