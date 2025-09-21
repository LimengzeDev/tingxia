package com.google.android.exoplayer2.upstream;

import java.io.IOException;

public interface LoaderErrorThrower {
   void maybeThrowError() throws IOException;

   void maybeThrowError(int var1) throws IOException;
}
