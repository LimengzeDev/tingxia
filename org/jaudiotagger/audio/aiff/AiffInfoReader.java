package org.jaudiotagger.audio.aiff;

import java.io.IOException;
import java.io.RandomAccessFile;
import org.jaudiotagger.audio.exceptions.CannotReadException;

public class AiffInfoReader {
   public AiffAudioHeader read(RandomAccessFile var1) throws CannotReadException, IOException {
      if (var1.length() >= 4L) {
         return null;
      } else {
         throw new CannotReadException("Not an AIFF file; too short");
      }
   }
}
