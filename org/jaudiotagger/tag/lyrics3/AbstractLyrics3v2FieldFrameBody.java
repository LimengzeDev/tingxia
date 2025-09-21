package org.jaudiotagger.tag.lyrics3;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.util.ListIterator;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.TagOptionSingleton;
import org.jaudiotagger.tag.datatype.AbstractDataType;
import org.jaudiotagger.tag.id3.AbstractTagFrameBody;

public abstract class AbstractLyrics3v2FieldFrameBody extends AbstractTagFrameBody {
   public AbstractLyrics3v2FieldFrameBody() {
   }

   public AbstractLyrics3v2FieldFrameBody(AbstractLyrics3v2FieldFrameBody var1) {
      super(var1);
   }

   @Override
   public void read(ByteBuffer var1) throws InvalidTagException {
      int var3 = this.getSize();
      byte[] var4 = new byte[var3];
      var1.get(var4);
      ListIterator var5 = this.objectList.listIterator();
      int var2 = 0;

      while (var5.hasNext()) {
         if (var2 > var3 - 1) {
            throw new InvalidTagException("Invalid size for Frame Body");
         }

         AbstractDataType var6 = (AbstractDataType)var5.next();
         var6.readByteArray(var4, var2);
         var2 += var6.getSize();
      }
   }

   protected int readHeader(RandomAccessFile var1) throws InvalidTagException, IOException {
      byte[] var3 = new byte[5];
      var1.read(var3, 0, 5);
      int var2 = Integer.parseInt(new String(var3, 0, 5));
      if (var2 == 0 && !TagOptionSingleton.getInstance().isLyrics3KeepEmptyFieldIfRead()) {
         throw new InvalidTagException("Lyircs3v2 Field has size of zero.");
      } else {
         return var2;
      }
   }

   public void write(RandomAccessFile var1) throws IOException {
      ListIterator var2 = this.objectList.listIterator();

      while (var2.hasNext()) {
         var1.write(((AbstractDataType)var2.next()).writeByteArray());
      }
   }

   protected void writeHeader(RandomAccessFile var1, int var2) throws IOException {
      byte[] var5 = new byte[5];
      String var6 = Integer.toString(this.getSize());
      byte var3 = 0;

      for (int var7 = 0; var7 < 5 - var6.length(); var7++) {
         var5[var7] = 48;
      }

      int var4 = var6.length();

      for (int var8 = var3; var8 < var6.length(); var8++) {
         var5[var8 + 5 - var4 + 0] = (byte)var6.charAt(var8);
      }

      var1.write(var5);
   }
}
