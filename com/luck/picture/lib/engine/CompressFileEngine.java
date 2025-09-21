package com.luck.picture.lib.engine;

import android.content.Context;
import android.net.Uri;
import com.luck.picture.lib.interfaces.OnKeyValueResultCallbackListener;
import java.util.ArrayList;

public interface CompressFileEngine {
   void onStartCompress(Context var1, ArrayList<Uri> var2, OnKeyValueResultCallbackListener var3);
}
