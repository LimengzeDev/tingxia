package org.jaudiotagger.audio.mp3;

import java.io.IOException;
import java.io.RandomAccessFile;
import org.jaudiotagger.audio.AudioFile;
import org.jaudiotagger.audio.exceptions.CannotReadException;
import org.jaudiotagger.audio.exceptions.CannotWriteException;
import org.jaudiotagger.audio.generic.AudioFileWriter;
import org.jaudiotagger.tag.Tag;

public class MP3FileWriter extends AudioFileWriter {
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void delete(AudioFile var1) throws CannotReadException, CannotWriteException {
      synchronized (this){} // $VF: monitorenter 

      try {
         ((MP3File)var1).setID3v1Tag(null);
         ((MP3File)var1).setID3v2Tag(null);
         var1.commit();
      } finally {
         // $VF: monitorexit
      }
   }

   @Override
   protected void deleteTag(RandomAccessFile var1, RandomAccessFile var2) throws CannotWriteException, IOException {
      throw new RuntimeException("MP3FileReader.getEncodingInfo should be called");
   }

   public void deleteTag(AudioFile var1) throws CannotWriteException {
      var1.commit();
   }

   public void writeFile(AudioFile var1) throws CannotWriteException {
      var1.commit();
   }

   @Override
   protected void writeTag(Tag var1, RandomAccessFile var2, RandomAccessFile var3) throws CannotWriteException, IOException {
      throw new RuntimeException("MP3FileReaderwriteTag should not be called");
   }
}
