package org.jaudiotagger.tag.lyrics3;

import java.io.IOException;
import java.io.RandomAccessFile;
import org.jaudiotagger.tag.id3.AbstractTag;
import org.jaudiotagger.tag.id3.ID3v1Tag;

public abstract class AbstractLyrics3 extends AbstractTag {
   public AbstractLyrics3() {
   }

   public AbstractLyrics3(AbstractLyrics3 var1) {
      super(var1);
   }

   @Override
   public void delete(RandomAccessFile var1) throws IOException {
      new ID3v1Tag();
   }
}
