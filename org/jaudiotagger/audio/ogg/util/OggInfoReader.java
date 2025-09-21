package org.jaudiotagger.audio.ogg.util;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Arrays;
import java.util.logging.Logger;
import org.jaudiotagger.audio.exceptions.CannotReadException;
import org.jaudiotagger.audio.generic.GenericAudioHeader;
import org.jaudiotagger.logging.ErrorMessage;
import org.jaudiotagger.tag.id3.AbstractID3v2Tag;

public class OggInfoReader {
   public static Logger logger = Logger.getLogger("org.jaudiotagger.audio.ogg.atom");

   private int computeBitrate(int var1, long var2) {
      int var4 = var1;
      if (var1 == 0) {
         var4 = 1;
      }

      return (int)(var2 / 1000L * 8L / (long)var4);
   }

   public GenericAudioHeader read(RandomAccessFile var1) throws CannotReadException, IOException {
      long var7 = var1.getFilePointer();
      GenericAudioHeader var9 = new GenericAudioHeader();
      logger.fine("Started");
      byte[] var10 = new byte[OggPageHeader.CAPTURE_PATTERN.length];
      var1.read(var10);
      long var5 = var7;
      if (!Arrays.equals(var10, OggPageHeader.CAPTURE_PATTERN)) {
         var1.seek(0L);
         if (!AbstractID3v2Tag.isId3Tag(var1)) {
            throw new CannotReadException(ErrorMessage.OGG_HEADER_CANNOT_BE_FOUND.getMsg(new String(var10)));
         }

         var1.read(var10);
         var5 = var7;
         if (Arrays.equals(var10, OggPageHeader.CAPTURE_PATTERN)) {
            var5 = var1.getFilePointer();
         }
      }

      var1.seek(var5);
      var1.seek(var1.length() - 2L);

      double var2;
      while (true) {
         if (var1.getFilePointer() < 4L) {
            var2 = -1.0;
            break;
         }

         if (var1.read() == OggPageHeader.CAPTURE_PATTERN[3]) {
            var1.seek(var1.getFilePointer() - 4L);
            var10 = new byte[3];
            var1.readFully(var10);
            if (var10[0] == OggPageHeader.CAPTURE_PATTERN[0] && var10[1] == OggPageHeader.CAPTURE_PATTERN[1] && var10[2] == OggPageHeader.CAPTURE_PATTERN[2]) {
               var1.seek(var1.getFilePointer() - 3L);
               var5 = var1.getFilePointer();
               var1.seek(var1.getFilePointer() + 26L);
               byte var4 = var1.readByte();
               var1.seek(var5);
               var10 = new byte[(var4 & 255) + 27];
               var1.readFully(var10);
               OggPageHeader var14 = new OggPageHeader(var10);
               var1.seek(0L);
               var2 = var14.getAbsoluteGranulePosition();
               break;
            }
         }

         var1.seek(var1.getFilePointer() - 2L);
      }

      if (var2 == -1.0) {
         throw new CannotReadException(ErrorMessage.OGG_VORBIS_NO_SETUP_BLOCK.getMsg());
      } else {
         var10 = new byte[OggPageHeader.read(var1).getPageLength()];
         var1.read(var10);
         VorbisIdentificationHeader var16 = new VorbisIdentificationHeader(var10);
         var9.setPreciseLength((float)(var2 / (double)var16.getSamplingRate()));
         var9.setChannelNumber(var16.getChannelNumber());
         var9.setSamplingRate(var16.getSamplingRate());
         var9.setEncodingType(var16.getEncodingType());
         var9.setExtraEncodingInfos("");
         var9.setBitsPerSample(16);
         if (var16.getNominalBitrate() != 0 && var16.getMaxBitrate() == var16.getNominalBitrate() && var16.getMinBitrate() == var16.getNominalBitrate()) {
            var9.setBitrate(var16.getNominalBitrate() / 1000);
            var9.setVariableBitRate(false);
         } else if (var16.getNominalBitrate() != 0 && var16.getMaxBitrate() == 0 && var16.getMinBitrate() == 0) {
            var9.setBitrate(var16.getNominalBitrate() / 1000);
            var9.setVariableBitRate(true);
         } else {
            var9.setBitrate(this.computeBitrate(var9.getTrackLength(), var1.length()));
            var9.setVariableBitRate(true);
         }

         logger.fine("Finished");
         return var9;
      }
   }
}
