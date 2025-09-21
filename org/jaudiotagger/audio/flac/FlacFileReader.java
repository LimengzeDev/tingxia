package org.jaudiotagger.audio.flac;

import java.io.IOException;
import java.io.RandomAccessFile;
import org.jaudiotagger.audio.exceptions.CannotReadException;
import org.jaudiotagger.audio.generic.AudioFileReader;
import org.jaudiotagger.audio.generic.GenericAudioHeader;
import org.jaudiotagger.tag.Tag;

public class FlacFileReader extends AudioFileReader {
   private FlacInfoReader ir = new FlacInfoReader();
   private FlacTagReader tr = new FlacTagReader();

   @Override
   protected GenericAudioHeader getEncodingInfo(RandomAccessFile var1) throws CannotReadException, IOException {
      return this.ir.read(var1);
   }

   @Override
   protected Tag getTag(RandomAccessFile var1) throws CannotReadException, IOException {
      return this.tr.read(var1);
   }
}
