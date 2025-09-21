package com.listendown.music.ui.ai_music;

import android.content.Context;
import com.nmmedit.protect.NativeUtil;

public class EventSubmitHelper {
   static {
      NativeUtil.classes2Init0(151);
   }

   public static native void submit(Context var0, String var1);

   public static native void submit(String var0);
}
