package com.google.android.exoplayer2.util;

import java.io.IOException;

public interface SntpClient$InitializationCallback {
   void onInitializationFailed(IOException var1);

   void onInitialized();
}
