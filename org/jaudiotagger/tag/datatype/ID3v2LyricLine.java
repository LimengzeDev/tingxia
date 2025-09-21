package org.jaudiotagger.tag.datatype;

import java.util.Objects;
import org.jaudiotagger.audio.generic.Utils;
import org.jaudiotagger.tag.InvalidDataTypeException;
import org.jaudiotagger.tag.id3.AbstractTagFrameBody;

public class ID3v2LyricLine extends AbstractDataType {
   String text = "";
   long timeStamp = 0L;

   public ID3v2LyricLine(String var1, AbstractTagFrameBody var2) {
      super(var1, var2);
   }

   public ID3v2LyricLine(ID3v2LyricLine var1) {
      super(var1);
      this.text = var1.text;
      this.timeStamp = var1.timeStamp;
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = var1 instanceof ID3v2LyricLine;
      boolean var3 = false;
      if (!var2) {
         return false;
      } else {
         ID3v2LyricLine var4 = (ID3v2LyricLine)var1;
         if (!this.text.equals(var4.text)) {
            return false;
         } else {
            var2 = var3;
            if (this.timeStamp == var4.timeStamp) {
               var2 = var3;
               if (super.equals(var1)) {
                  var2 = true;
               }
            }

            return var2;
         }
      }
   }

   @Override
   public int getSize() {
      return this.text.length() + 1 + 4;
   }

   public String getText() {
      return this.text;
   }

   public long getTimeStamp() {
      return this.timeStamp;
   }

   @Override
   public void readByteArray(byte[] var1, int var2) throws InvalidDataTypeException {
      Objects.requireNonNull(var1, "Byte array is null");
      if (var2 >= 0 && var2 < var1.length) {
         this.text = Utils.getString(var1, var2, var1.length - var2 - 4, "ISO-8859-1");
         this.timeStamp = 0L;

         for (int var6 = var1.length - 4; var6 < var1.length; var6++) {
            long var3 = this.timeStamp << 8;
            this.timeStamp = var3;
            this.timeStamp = var3 + (long)var1[var6];
         }
      } else {
         StringBuilder var5 = new StringBuilder();
         var5.append("Offset to byte array is out of bounds: offset = ");
         var5.append(var2);
         var5.append(", array.length = ");
         var5.append(var1.length);
         throw new IndexOutOfBoundsException(var5.toString());
      }
   }

   public void setText(String var1) {
      this.text = var1;
   }

   public void setTimeStamp(long var1) {
      this.timeStamp = var1;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(this.timeStamp);
      var1.append(" ");
      var1.append(this.text);
      return var1.toString();
   }

   @Override
   public byte[] writeByteArray() {
      byte[] var5 = new byte[this.getSize()];

      int var1;
      for (var1 = 0; var1 < this.text.length(); var1++) {
         var5[var1] = (byte)this.text.charAt(var1);
      }

      int var2 = var1 + 1;
      var5[var1] = 0;
      var1 = var2 + 1;
      long var3 = this.timeStamp;
      var5[var2] = (byte)((int)((-16777216L & var3) >> 24));
      var2 = var1 + 1;
      var5[var1] = (byte)((int)((16711680L & var3) >> 16));
      var5[var2] = (byte)((int)((65280L & var3) >> 8));
      var5[var2 + 1] = (byte)((int)(255L & var3));
      return var5;
   }
}
