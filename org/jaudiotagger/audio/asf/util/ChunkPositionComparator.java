package org.jaudiotagger.audio.asf.util;

import java.io.Serializable;
import java.util.Comparator;
import org.jaudiotagger.audio.asf.data.Chunk;

public final class ChunkPositionComparator implements Comparator<Chunk>, Serializable {
   private static final long serialVersionUID = -6337108235272376289L;

   public int compare(Chunk var1, Chunk var2) {
      return Long.valueOf(var1.getPosition()).compareTo(var2.getPosition());
   }
}
