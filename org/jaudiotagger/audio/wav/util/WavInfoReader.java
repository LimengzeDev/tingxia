package org.jaudiotagger.audio.wav.util;

import java.io.IOException;
import java.io.RandomAccessFile;
import org.jaudiotagger.audio.exceptions.CannotReadException;
import org.jaudiotagger.audio.generic.GenericAudioHeader;

public class WavInfoReader {
   public GenericAudioHeader read(RandomAccessFile var1) throws CannotReadException, IOException {
      GenericAudioHeader var2 = new GenericAudioHeader();
      if (var1.length() >= 12L) {
         byte[] var3 = new byte[12];
         var1.read(var3);
         if (new WavRIFFHeader(var3).isValid()) {
            var3 = new byte[34];
            var1.read(var3);
            WavFormatHeader var6 = new WavFormatHeader(var3);
            if (var6.isValid()) {
               var2.setPreciseLength(((float)var1.length() - 36.0F) / (float)var6.getBytesPerSecond());
               var2.setChannelNumber(var6.getChannelNumber());
               var2.setSamplingRate(var6.getSamplingRate());
               var2.setBitsPerSample(var6.getBitsPerSample());
               StringBuilder var4 = new StringBuilder();
               var4.append("WAV-RIFF ");
               var4.append(var6.getBitsPerSample());
               var4.append(" bits");
               var2.setEncodingType(var4.toString());
               var2.setExtraEncodingInfos("");
               var2.setBitrate(var6.getBytesPerSecond() * 8 / 1000);
               var2.setVariableBitRate(false);
               return var2;
            } else {
               throw new CannotReadException("Wav Format Header not valid");
            }
         } else {
            throw new CannotReadException("Wav RIFF Header not valid");
         }
      } else {
         throw new CannotReadException("This is not a WAV File (<12 bytes)");
      }
   }
}
