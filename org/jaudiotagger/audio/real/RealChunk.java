package org.jaudiotagger.audio.real;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import org.jaudiotagger.audio.exceptions.CannotReadException;
import org.jaudiotagger.audio.generic.Utils;

public class RealChunk {
   protected static final String CONT = "CONT";
   protected static final String DATA = "DATA";
   protected static final String INDX = "INDX";
   protected static final String MDPR = "MDPR";
   protected static final String PROP = "PROP";
   protected static final String RMF = ".RMF";
   private final byte[] bytes;
   private final String id;
   private final int size;

   public RealChunk(String var1, int var2, byte[] var3) {
      this.id = var1;
      this.size = var2;
      this.bytes = var3;
   }

   public static RealChunk readChunk(RandomAccessFile var0) throws CannotReadException, IOException {
      String var2 = Utils.readString(var0, 4);
      int var1 = Utils.readUint32AsInt(var0);
      if (var1 >= 8) {
         if ((long)var1 <= var0.length() - var0.getFilePointer() + 8L) {
            byte[] var3 = new byte[var1 - 8];
            var0.readFully(var3);
            return new RealChunk(var2, var1, var3);
         } else {
            StringBuilder var5 = new StringBuilder();
            var5.append("Corrupt file: RealAudio chunk length of ");
            var5.append(var1);
            var5.append(" at position ");
            var5.append(var0.getFilePointer() - 4L);
            var5.append(" extends beyond the end of the file");
            throw new CannotReadException(var5.toString());
         }
      } else {
         StringBuilder var4 = new StringBuilder();
         var4.append("Corrupt file: RealAudio chunk length at position ");
         var4.append(var0.getFilePointer() - 4L);
         var4.append(" cannot be less than 8");
         throw new CannotReadException(var4.toString());
      }
   }

   public byte[] getBytes() {
      return this.bytes;
   }

   public DataInputStream getDataInputStream() {
      return new DataInputStream(new ByteArrayInputStream(this.getBytes()));
   }

   public String getId() {
      return this.id;
   }

   public int getSize() {
      return this.size;
   }

   public boolean isCONT() {
      return "CONT".equals(this.id);
   }

   public boolean isPROP() {
      return "PROP".equals(this.id);
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(this.id);
      var1.append("\t");
      var1.append(this.size);
      return var1.toString();
   }
}
