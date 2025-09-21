package com.google.android.exoplayer2.offline;

import java.io.IOException;

public interface DownloadIndex {
   Download getDownload(String var1) throws IOException;

   DownloadCursor getDownloads(int... var1) throws IOException;
}
