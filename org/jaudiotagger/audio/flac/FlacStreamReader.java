package org.jaudiotagger.audio.flac;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.logging.Logger;
import org.jaudiotagger.audio.exceptions.CannotReadException;
import org.jaudiotagger.logging.ErrorMessage;
import org.jaudiotagger.tag.id3.AbstractID3v2Tag;

public class FlacStreamReader {
   public static final String FLAC_STREAM_IDENTIFIER = "fLaC";
   public static final int FLAC_STREAM_IDENTIFIER_LENGTH = 4;
   public static Logger logger = Logger.getLogger("org.jaudiotagger.audio.flac");
   private RandomAccessFile raf;
   private int startOfFlacInFile;

   public FlacStreamReader(RandomAccessFile var1) {
      this.raf = var1;
   }

   private boolean isFlacHeader() throws IOException {
      byte[] var1 = new byte[4];
      this.raf.read(var1);
      return new String(var1).equals("fLaC");
   }

   private boolean isId3v2Tag() throws IOException {
      this.raf.seek(0L);
      if (AbstractID3v2Tag.isId3Tag(this.raf)) {
         logger.warning(ErrorMessage.FLAC_CONTAINS_ID3TAG.getMsg(this.raf.getFilePointer()));
         if (this.isFlacHeader()) {
            return true;
         }
      }

      return false;
   }

   public void findStream() throws IOException, CannotReadException {
      if (this.raf.length() != 0L) {
         this.raf.seek(0L);
         if (this.isFlacHeader()) {
            this.startOfFlacInFile = 0;
         } else if (this.isId3v2Tag()) {
            this.startOfFlacInFile = (int)(this.raf.getFilePointer() - 4L);
         } else {
            throw new CannotReadException(ErrorMessage.FLAC_NO_FLAC_HEADER_FOUND.getMsg());
         }
      } else {
         throw new CannotReadException("Error: File empty");
      }
   }

   public int getStartOfFlacInFile() {
      return this.startOfFlacInFile;
   }
}
