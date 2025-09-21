package com.google.android.exoplayer2.upstream;

import java.io.IOException;

public interface Loader$Loadable {
   void cancelLoad();

   void load() throws IOException;
}
