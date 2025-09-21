package com.listendown.music.utils.okhttpUtils;

import com.nmmedit.protect.NativeUtil;

public class NetWorkProxyUtil {
   static {
      NativeUtil.classes2Init0(681);
   }

   private static native boolean Installed(String var0);

   public static native boolean isProxy();
}
