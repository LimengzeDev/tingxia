package org.jaudiotagger.audio.mp3;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import org.jaudiotagger.audio.AudioFile;
import org.jaudiotagger.audio.exceptions.CannotReadException;
import org.jaudiotagger.audio.exceptions.InvalidAudioFrameException;
import org.jaudiotagger.audio.exceptions.ReadOnlyFileException;
import org.jaudiotagger.audio.generic.AudioFileReader;
import org.jaudiotagger.audio.generic.GenericAudioHeader;
import org.jaudiotagger.tag.Tag;
import org.jaudiotagger.tag.TagException;

public class MP3FileReader extends AudioFileReader {
   @Override
   protected GenericAudioHeader getEncodingInfo(RandomAccessFile var1) throws CannotReadException, IOException {
      throw new RuntimeException("MP3FileReader.getEncodingInfo should be called");
   }

   @Override
   protected Tag getTag(RandomAccessFile var1) throws CannotReadException, IOException {
      throw new RuntimeException("MP3FileReader.getEncodingInfo should be called");
   }

   @Override
   public AudioFile read(File var1) throws IOException, TagException, ReadOnlyFileException, InvalidAudioFrameException {
      return new MP3File(var1, 6, true);
   }

   public AudioFile readMustBeWritable(File var1) throws IOException, TagException, ReadOnlyFileException, InvalidAudioFrameException {
      return new MP3File(var1, 6, false);
   }
}
