package com.xieqing.yfoo.advertising.theme;

import com.nmmedit.protect.NativeUtil;

public class Coder {
   static {
      NativeUtil.classes2Init0(691);
   }

   private static native void doDownLoadImage(String var0) throws Exception;

   private static native void doLaunchApp(String var0);

   public static native void doOpenBroswer(String var0);

   private static native void doSetClipBoard(String var0);

   private static native void doToast(String var0);

   private static native void parseCodeAndRun(String var0) throws Exception;

   public static native void pendCode(String var0);
}
