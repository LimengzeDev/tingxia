package org.jaudiotagger.audio.flac;

import java.io.IOException;
import java.io.RandomAccessFile;
import org.jaudiotagger.audio.exceptions.CannotWriteException;
import org.jaudiotagger.audio.generic.AudioFileWriter;
import org.jaudiotagger.tag.Tag;

public class FlacFileWriter extends AudioFileWriter {
   private FlacTagWriter tw = new FlacTagWriter();

   @Override
   protected void deleteTag(RandomAccessFile var1, RandomAccessFile var2) throws CannotWriteException, IOException {
      this.tw.delete(var1, var2);
   }

   @Override
   protected void writeTag(Tag var1, RandomAccessFile var2, RandomAccessFile var3) throws CannotWriteException, IOException {
      this.tw.write(var1, var2, var3);
   }
}
