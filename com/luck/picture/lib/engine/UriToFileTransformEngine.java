package com.luck.picture.lib.engine;

import android.content.Context;
import com.luck.picture.lib.interfaces.OnKeyValueResultCallbackListener;

public interface UriToFileTransformEngine {
   void onUriToFileAsyncTransform(Context var1, String var2, String var3, OnKeyValueResultCallbackListener var4);
}
