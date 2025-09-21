package org.jaudiotagger.audio.aiff;

import java.io.IOException;
import java.io.RandomAccessFile;

public class ChunkHeader {
   private String _chunkID;
   private long _size;

   public String getID() {
      return this._chunkID;
   }

   public long getSize() {
      return this._size;
   }

   public boolean readHeader(RandomAccessFile var1) throws IOException {
      StringBuffer var4 = new StringBuffer(4);

      for (int var2 = 0; var2 < 4; var2++) {
         int var3 = var1.read();
         if (var3 < 32) {
            Integer.toHexString(var3).length();
            return false;
         }

         var4.append((char)var3);
      }

      this._chunkID = var4.toString();
      this._size = AiffUtil.readUINT32(var1);
      return true;
   }

   public void setID(String var1) {
      this._chunkID = var1;
   }
}
