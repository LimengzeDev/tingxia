package com.luck.picture.lib.engine;

import android.content.Context;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.interfaces.OnCallbackListener;
import java.util.ArrayList;

@Deprecated
public interface CompressEngine {
   void onStartCompress(Context var1, ArrayList<LocalMedia> var2, OnCallbackListener<ArrayList<LocalMedia>> var3);
}
