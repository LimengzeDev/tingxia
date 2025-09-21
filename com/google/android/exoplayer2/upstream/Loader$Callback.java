package com.google.android.exoplayer2.upstream;

import com.google.android.exoplayer2.upstream.Loader.LoadErrorAction;
import java.io.IOException;

public interface Loader$Callback<T extends Loader$Loadable> {
   void onLoadCanceled(T var1, long var2, long var4, boolean var6);

   void onLoadCompleted(T var1, long var2, long var4);

   LoadErrorAction onLoadError(T var1, long var2, long var4, IOException var6, int var7);
}
