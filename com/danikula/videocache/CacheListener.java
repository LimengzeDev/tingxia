package com.danikula.videocache;

import java.io.File;

public interface CacheListener {
   void onCacheAvailable(File var1, String var2, int var3);
}
