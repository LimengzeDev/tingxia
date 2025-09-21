package org.jaudiotagger.audio.wav;

import java.io.IOException;
import java.io.RandomAccessFile;
import org.jaudiotagger.audio.exceptions.CannotWriteException;
import org.jaudiotagger.audio.generic.AudioFileWriter;
import org.jaudiotagger.tag.Tag;

public class WavFileWriter extends AudioFileWriter {
   @Override
   protected void deleteTag(RandomAccessFile var1, RandomAccessFile var2) throws CannotWriteException, IOException {
   }

   @Override
   protected void writeTag(Tag var1, RandomAccessFile var2, RandomAccessFile var3) throws CannotWriteException, IOException {
   }
}
