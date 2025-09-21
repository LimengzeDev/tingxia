package org.jaudiotagger.audio.asf.io;

import java.io.IOException;
import java.io.OutputStream;
import org.jaudiotagger.audio.asf.data.GUID;

public interface WriteableChunk {
   long getCurrentAsfChunkSize();

   GUID getGuid();

   boolean isEmpty();

   long writeInto(OutputStream var1) throws IOException;
}
