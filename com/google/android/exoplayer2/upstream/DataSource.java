package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import java.io.IOException;
import java.util.List;
import java.util.Map;

public interface DataSource extends DataReader {
   void addTransferListener(TransferListener var1);

   void close() throws IOException;

   Map<String, List<String>> getResponseHeaders();

   Uri getUri();

   long open(DataSpec var1) throws IOException;
}
