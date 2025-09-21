package org.jaudiotagger.audio.ogg.util;

import java.util.logging.Logger;
import org.jaudiotagger.audio.generic.Utils;

public class VorbisSetupHeader implements VorbisHeader {
   public static Logger logger = Logger.getLogger("org.jaudiotagger.audio.ogg.atom");
   private boolean isValid = false;

   public VorbisSetupHeader(byte[] var1) {
      this.decodeHeader(var1);
   }

   public void decodeHeader(byte[] var1) {
      byte var2 = var1[0];
      Logger var3 = logger;
      StringBuilder var4 = new StringBuilder();
      var4.append("packetType");
      var4.append((int)var2);
      var3.fine(var4.toString());
      String var5 = Utils.getString(var1, 1, 6, "ISO-8859-1");
      if (var2 == VorbisPacketType.SETUP_HEADER.getType() && var5.equals("vorbis")) {
         this.isValid = true;
      }
   }

   public boolean isValid() {
      return this.isValid;
   }
}
