package com.google.android.exoplayer2.upstream;

import java.io.IOException;

public interface DataReader {
   int read(byte[] var1, int var2, int var3) throws IOException;
}
