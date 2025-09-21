package com.google.android.exoplayer2.offline;

import java.io.IOException;

public interface WritableDownloadIndex extends DownloadIndex {
   void putDownload(Download var1) throws IOException;

   void removeDownload(String var1) throws IOException;

   void setDownloadingStatesToQueued() throws IOException;

   void setStatesToRemoving() throws IOException;

   void setStopReason(int var1) throws IOException;

   void setStopReason(String var1, int var2) throws IOException;
}
