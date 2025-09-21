package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import java.io.IOException;
import java.io.InputStream;

public interface ParsingLoadable$Parser<T> {
   T parse(Uri var1, InputStream var2) throws IOException;
}
