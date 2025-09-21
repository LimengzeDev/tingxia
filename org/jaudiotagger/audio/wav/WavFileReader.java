package org.jaudiotagger.audio.wav;

import java.io.IOException;
import java.io.RandomAccessFile;
import org.jaudiotagger.audio.exceptions.CannotReadException;
import org.jaudiotagger.audio.generic.AudioFileReader;
import org.jaudiotagger.audio.generic.GenericAudioHeader;
import org.jaudiotagger.audio.wav.util.WavInfoReader;
import org.jaudiotagger.tag.Tag;

public class WavFileReader extends AudioFileReader {
   private WavInfoReader ir = new WavInfoReader();

   @Override
   protected GenericAudioHeader getEncodingInfo(RandomAccessFile var1) throws CannotReadException, IOException {
      return this.ir.read(var1);
   }

   @Override
   protected Tag getTag(RandomAccessFile var1) throws CannotReadException {
      return new WavTag();
   }
}
