package org.jaudiotagger.audio.asf.data;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import org.jaudiotagger.audio.asf.util.Utils;

public class StreamBitratePropertiesChunk extends Chunk {
   private final List<Long> bitRates = new ArrayList<>();
   private final List<Integer> streamNumbers = new ArrayList<>();

   public StreamBitratePropertiesChunk(BigInteger var1) {
      super(GUID.GUID_STREAM_BITRATE_PROPERTIES, var1);
   }

   public void addBitrateRecord(int var1, long var2) {
      this.streamNumbers.add(var1);
      this.bitRates.add(var2);
   }

   public long getAvgBitrate(int var1) {
      var1 = this.streamNumbers.indexOf(var1);
      long var2;
      if (var1 == -1) {
         var2 = -1L;
      } else {
         var2 = this.bitRates.get(var1);
      }

      return var2;
   }

   @Override
   public String prettyPrint(String var1) {
      StringBuilder var3 = new StringBuilder(super.prettyPrint(var1));

      for (int var2 = 0; var2 < this.bitRates.size(); var2++) {
         var3.append(var1);
         var3.append("  |-> Stream no. \"");
         var3.append(this.streamNumbers.get(var2));
         var3.append("\" has an average bitrate of \"");
         var3.append(this.bitRates.get(var2));
         var3.append('"');
         var3.append(Utils.LINE_SEPARATOR);
      }

      return var3.toString();
   }
}
