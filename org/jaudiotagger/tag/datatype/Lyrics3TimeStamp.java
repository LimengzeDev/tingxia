package org.jaudiotagger.tag.datatype;

import java.util.Objects;
import org.jaudiotagger.audio.generic.Utils;
import org.jaudiotagger.tag.InvalidDataTypeException;
import org.jaudiotagger.tag.id3.AbstractTagFrameBody;

public class Lyrics3TimeStamp extends AbstractDataType {
   private long minute = 0L;
   private long second = 0L;

   public Lyrics3TimeStamp(String var1) {
      super(var1, null);
   }

   public Lyrics3TimeStamp(String var1, AbstractTagFrameBody var2) {
      super(var1, var2);
   }

   public Lyrics3TimeStamp(Lyrics3TimeStamp var1) {
      super(var1);
      this.minute = var1.minute;
      this.second = var1.second;
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = var1 instanceof Lyrics3TimeStamp;
      boolean var3 = false;
      if (!var2) {
         return false;
      } else {
         Lyrics3TimeStamp var4 = (Lyrics3TimeStamp)var1;
         if (this.minute != var4.minute) {
            return false;
         } else {
            var2 = var3;
            if (this.second == var4.second) {
               var2 = var3;
               if (super.equals(var1)) {
                  var2 = true;
               }
            }

            return var2;
         }
      }
   }

   public long getMinute() {
      return this.minute;
   }

   public long getSecond() {
      return this.second;
   }

   @Override
   public int getSize() {
      return 7;
   }

   @Override
   public void readByteArray(byte[] var1, int var2) throws InvalidDataTypeException {
      this.readString(var1.toString(), var2);
   }

   public void readString(String var1) {
   }

   public void readString(String var1, int var2) {
      Objects.requireNonNull(var1, "Image is null");
      if (var2 >= 0 && var2 < var1.length()) {
         var1 = var1.substring(var2);
         if (var1.length() == 7) {
            this.minute = (long)Integer.parseInt(var1.substring(1, 3));
            this.second = (long)Integer.parseInt(var1.substring(4, 6));
         } else {
            this.minute = 0L;
            this.second = 0L;
         }
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("Offset to timeStamp is out of bounds: offset = ");
         var3.append(var2);
         var3.append(", timeStamp.length()");
         var3.append(var1.length());
         throw new IndexOutOfBoundsException(var3.toString());
      }
   }

   public void setMinute(long var1) {
      this.minute = var1;
   }

   public void setSecond(long var1) {
      this.second = var1;
   }

   public void setTimeStamp(long var1, byte var3) {
      var1 /= 1000L;
      this.minute = var1 / 60L;
      this.second = var1 % 60L;
   }

   @Override
   public String toString() {
      return this.writeString();
   }

   @Override
   public byte[] writeByteArray() {
      return Utils.getDefaultBytes(this.writeString(), "ISO8859-1");
   }

   public String writeString() {
      long var1 = this.minute;
      String var3;
      if (var1 < 0L) {
         var3 = "[00";
      } else {
         if (var1 < 10L) {
            var3 = "[0";
         } else {
            var3 = "[";
         }

         StringBuilder var4 = new StringBuilder();
         var4.append(var3);
         var4.append(Long.toString(this.minute));
         var3 = var4.toString();
      }

      StringBuilder var11 = new StringBuilder();
      var11.append(var3);
      var11.append(':');
      String var12 = var11.toString();
      var1 = this.second;
      if (var1 < 0L) {
         StringBuilder var7 = new StringBuilder();
         var7.append(var12);
         var7.append("00");
         var3 = var7.toString();
      } else {
         var3 = var12;
         if (var1 < 10L) {
            StringBuilder var10 = new StringBuilder();
            var10.append(var12);
            var10.append('0');
            var3 = var10.toString();
         }

         var11 = new StringBuilder();
         var11.append(var3);
         var11.append(Long.toString(this.second));
         var3 = var11.toString();
      }

      var11 = new StringBuilder();
      var11.append(var3);
      var11.append(']');
      return var11.toString();
   }
}
