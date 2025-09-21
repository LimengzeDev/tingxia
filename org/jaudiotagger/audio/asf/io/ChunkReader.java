package org.jaudiotagger.audio.asf.io;

import java.io.IOException;
import java.io.InputStream;
import org.jaudiotagger.audio.asf.data.Chunk;
import org.jaudiotagger.audio.asf.data.GUID;

public interface ChunkReader {
   boolean canFail();

   GUID[] getApplyingIds();

   Chunk read(GUID var1, InputStream var2, long var3) throws IOException;
}
