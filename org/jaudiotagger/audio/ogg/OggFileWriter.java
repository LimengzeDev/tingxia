package org.jaudiotagger.audio.ogg;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.logging.Logger;
import org.jaudiotagger.audio.exceptions.CannotReadException;
import org.jaudiotagger.audio.exceptions.CannotWriteException;
import org.jaudiotagger.audio.generic.AudioFileWriter;
import org.jaudiotagger.tag.Tag;

public class OggFileWriter extends AudioFileWriter {
   public static Logger logger = Logger.getLogger("org.jaudiotagger.audio.ogg");
   private OggVorbisTagWriter vtw = new OggVorbisTagWriter();

   @Override
   protected void deleteTag(RandomAccessFile var1, RandomAccessFile var2) throws CannotReadException, CannotWriteException, IOException {
      this.vtw.delete(var1, var2);
   }

   @Override
   protected void writeTag(Tag var1, RandomAccessFile var2, RandomAccessFile var3) throws CannotReadException, CannotWriteException, IOException {
      this.vtw.write(var1, var2, var3);
   }
}
