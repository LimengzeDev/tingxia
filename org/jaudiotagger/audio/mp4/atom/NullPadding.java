package org.jaudiotagger.audio.mp4.atom;

public class NullPadding extends Mp4BoxHeader {
   public NullPadding(long var1, long var3) {
      this.setFilePos(var1);
      this.length = (int)(var3 - var1);
   }
}
