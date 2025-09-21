package com.listendown.music.api;

import android.os.Handler;
import com.listendown.music.api.callback.MusicArrayListCallback;
import com.listendown.music.utils.okhttpUtils.OkHttpUtil;
import com.nmmedit.protect.NativeUtil;
import java.util.ArrayList;

// $VF: synthetic class
public final class ApiManage$$ExternalSyntheticLambda0 implements OkHttpUtil.CallBack {
   public final Handler f$0;
   public final ArrayList f$1;
   public final MusicArrayListCallback f$2;

   static {
      NativeUtil.classes2Init0(250);
   }

   @Override
   public final native void onCallBack(String var1, int var2);
}
