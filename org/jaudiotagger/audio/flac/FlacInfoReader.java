package org.jaudiotagger.audio.flac;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.logging.Logger;
import org.jaudiotagger.audio.exceptions.CannotReadException;
import org.jaudiotagger.audio.flac.metadatablock.BlockType;
import org.jaudiotagger.audio.flac.metadatablock.MetadataBlockDataStreamInfo;
import org.jaudiotagger.audio.flac.metadatablock.MetadataBlockHeader;

public class FlacInfoReader {
   private static final int KILOBYTES_TO_BYTES_MULTIPLIER = 1000;
   private static final int NO_OF_BITS_IN_BYTE = 8;
   public static Logger logger = Logger.getLogger("org.jaudiotagger.audio.flac");

   private int computeBitrate(float var1, long var2) {
      return (int)((float)(var2 / 1000L * 8L) / var1);
   }

   public int countMetaBlocks(File var1) throws CannotReadException, IOException {
      RandomAccessFile var7 = new RandomAccessFile(var1, "r");
      new FlacStreamReader(var7).findStream();
      boolean var3 = false;

      int var2;
      for (var2 = 0; !var3; var2++) {
         MetadataBlockHeader var5 = MetadataBlockHeader.readHeader(var7);
         Logger var4 = logger;
         StringBuilder var6 = new StringBuilder();
         var6.append("Found block:");
         var6.append(var5.getBlockType());
         var4.config(var6.toString());
         var7.seek(var7.getFilePointer() + (long)var5.getDataLength());
         var3 = var5.isLastBlock();
      }

      var7.close();
      return var2;
   }

   public FlacAudioHeader read(RandomAccessFile var1) throws CannotReadException, IOException {
      new FlacStreamReader(var1).findStream();
      MetadataBlockDataStreamInfo var3 = null;
      boolean var2 = false;

      while (!var2) {
         MetadataBlockHeader var4 = MetadataBlockHeader.readHeader(var1);
         if (var4.getBlockType() == BlockType.STREAMINFO) {
            var3 = new MetadataBlockDataStreamInfo(var4, var1);
            if (!var3.isValid()) {
               throw new CannotReadException("FLAC StreamInfo not valid");
            }
         } else {
            var1.seek(var1.getFilePointer() + (long)var4.getDataLength());
         }

         var2 = var4.isLastBlock();
      }

      if (var3 != null) {
         FlacAudioHeader var5 = new FlacAudioHeader();
         var5.setLength(var3.getSongLength());
         var5.setPreciseLength(var3.getPreciseLength());
         var5.setChannelNumber(var3.getChannelNumber());
         var5.setSamplingRate(var3.getSamplingRate());
         var5.setBitsPerSample(var3.getBitsPerSample());
         var5.setEncodingType(var3.getEncodingType());
         var5.setExtraEncodingInfos("");
         var5.setBitrate(this.computeBitrate(var3.getPreciseLength(), var1.length() - var1.getFilePointer()));
         var5.setLossless(true);
         var5.setMd5(var3.getMD5Signature());
         return var5;
      } else {
         throw new CannotReadException("Unable to find Flac StreamInfo");
      }
   }
}
