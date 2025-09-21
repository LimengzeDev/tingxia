package com.luck.picture.lib.interfaces;

import android.content.Context;
import com.luck.picture.lib.entity.LocalMedia;
import java.util.ArrayList;

public interface OnPreviewInterceptListener {
   void onPreview(Context var1, int var2, int var3, int var4, long var5, String var7, boolean var8, ArrayList<LocalMedia> var9, boolean var10);
}
