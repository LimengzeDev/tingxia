package org.jaudiotagger.audio.wav.util;

public class WavRIFFHeader {
   private boolean isValid = false;

   public WavRIFFHeader(byte[] var1) {
      String var2 = new String(var1, 0, 4);
      String var3 = new String(var1, 8, 4);
      if (var2.equals("RIFF") && var3.equals("WAVE")) {
         this.isValid = true;
      }
   }

   public boolean isValid() {
      return this.isValid;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("RIFF-WAVE Header:\n");
      var1.append("Is valid?: ");
      var1.append(this.isValid);
      return var1.toString();
   }
}
