package com.luck.picture.lib.engine;

import android.content.Context;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.interfaces.OnCallbackIndexListener;

@Deprecated
public interface SandboxFileEngine {
   void onStartSandboxFileTransform(Context var1, boolean var2, int var3, LocalMedia var4, OnCallbackIndexListener<LocalMedia> var5);
}
