package com.google.android.exoplayer2.offline;

import java.io.IOException;

public interface Downloader {
   void cancel();

   void download(Downloader.ProgressListener var1) throws IOException, InterruptedException;

   void remove();

   public interface ProgressListener {
      void onProgress(long var1, long var3, float var5);
   }
}
