package org.jaudiotagger.audio.asf.io;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.jaudiotagger.audio.asf.data.GUID;

public interface ChunkModifier {
   boolean isApplicable(GUID var1);

   ModificationResult modify(GUID var1, InputStream var2, OutputStream var3) throws IOException;
}
