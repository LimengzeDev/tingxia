package org.jaudiotagger.audio.mp4;

import java.io.IOException;
import java.io.RandomAccessFile;
import org.jaudiotagger.audio.exceptions.CannotReadException;
import org.jaudiotagger.audio.generic.AudioFileReader;
import org.jaudiotagger.audio.generic.GenericAudioHeader;
import org.jaudiotagger.tag.Tag;

public class Mp4FileReader extends AudioFileReader {
   private Mp4InfoReader ir = new Mp4InfoReader();
   private Mp4TagReader tr = new Mp4TagReader();

   @Override
   protected GenericAudioHeader getEncodingInfo(RandomAccessFile var1) throws CannotReadException, IOException {
      return this.ir.read(var1);
   }

   @Override
   protected Tag getTag(RandomAccessFile var1) throws CannotReadException, IOException {
      return this.tr.read(var1);
   }
}
