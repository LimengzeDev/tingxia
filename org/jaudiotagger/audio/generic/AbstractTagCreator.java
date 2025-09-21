package org.jaudiotagger.audio.generic;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import org.jaudiotagger.tag.Tag;

public abstract class AbstractTagCreator {
   public ByteBuffer convert(Tag var1) throws UnsupportedEncodingException {
      return this.convert(var1, 0);
   }

   public abstract ByteBuffer convert(Tag var1, int var2) throws UnsupportedEncodingException;
}
