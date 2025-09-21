package com.listendown.music.utils;

import android.content.Context;
import com.listendown.music.entity.music.Music;
import com.nmmedit.protect.NativeUtil;
import java.util.List;

public class ShareUtil {
   static {
      NativeUtil.classes2Init0(934);
   }

   private static native void checkFileUriExposure();

   public static native void shareFile(String var0, Context var1);

   public static native void shareFiles(Context var0, List<String> var1);

   public static native void shareMsg(Context var0, String var1, String var2, String var3, String var4);

   public static native void shareMusic(Context var0, Music var1);

   public static native void shareMusics(Context var0, List<Music> var1);
}
