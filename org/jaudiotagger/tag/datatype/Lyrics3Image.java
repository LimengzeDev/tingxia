package org.jaudiotagger.tag.datatype;

import java.util.Objects;
import org.jaudiotagger.audio.generic.Utils;
import org.jaudiotagger.tag.InvalidDataTypeException;
import org.jaudiotagger.tag.id3.AbstractTagFrameBody;

public class Lyrics3Image extends AbstractDataType {
   private String description;
   private String filename;
   private Lyrics3TimeStamp time = null;

   public Lyrics3Image(String var1, AbstractTagFrameBody var2) {
      super(var1, var2);
      this.description = "";
      this.filename = "";
   }

   public Lyrics3Image(Lyrics3Image var1) {
      super(var1);
      this.description = "";
      this.filename = "";
      this.time = new Lyrics3TimeStamp(var1.time);
      this.description = var1.description;
      this.filename = var1.filename;
   }

   @Override
   public boolean equals(Object var1) {
      if (!(var1 instanceof Lyrics3Image)) {
         return false;
      } else {
         Lyrics3Image var2 = (Lyrics3Image)var1;
         if (!this.description.equals(var2.description)) {
            return false;
         } else if (!this.filename.equals(var2.filename)) {
            return false;
         } else {
            Lyrics3TimeStamp var3 = this.time;
            if (var3 == null) {
               if (var2.time != null) {
                  return false;
               }
            } else if (!var3.equals(var2.time)) {
               return false;
            }

            return super.equals(var1);
         }
      }
   }

   public String getDescription() {
      return this.description;
   }

   public String getFilename() {
      return this.filename;
   }

   @Override
   public int getSize() {
      int var2 = this.filename.length() + 2 + this.description.length() + 2;
      Lyrics3TimeStamp var3 = this.time;
      int var1 = var2;
      if (var3 != null) {
         var1 = var2 + var3.getSize();
      }

      return var1;
   }

   public Lyrics3TimeStamp getTimeStamp() {
      return this.time;
   }

   @Override
   public void readByteArray(byte[] var1, int var2) throws InvalidDataTypeException {
      this.readString(var1.toString(), var2);
   }

   public void readString(String var1, int var2) {
      Objects.requireNonNull(var1, "Image string is null");
      if (var2 >= 0 && var2 < var1.length()) {
         if (var1 != null) {
            int var3 = var1.indexOf("||", var2);
            this.filename = var1.substring(var2, var3);
            var3 += 2;
            var2 = var1.indexOf("||", var3);
            this.description = var1.substring(var3, var2);
            String var8 = var1.substring(var2 + 2);
            if (var8.length() == 7) {
               Lyrics3TimeStamp var5 = new Lyrics3TimeStamp("Time Stamp");
               this.time = var5;
               var5.readString(var8);
            }
         }
      } else {
         StringBuilder var4 = new StringBuilder();
         var4.append("Offset to image string is out of bounds: offset = ");
         var4.append(var2);
         var4.append(", string.length()");
         var4.append(var1.length());
         throw new IndexOutOfBoundsException(var4.toString());
      }
   }

   public void setDescription(String var1) {
      this.description = var1;
   }

   public void setFilename(String var1) {
      this.filename = var1;
   }

   public void setTimeStamp(Lyrics3TimeStamp var1) {
      this.time = var1;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("filename = ");
      var1.append(this.filename);
      var1.append(", description = ");
      var1.append(this.description);
      String var2 = var1.toString();
      String var3 = var2;
      if (this.time != null) {
         var1 = new StringBuilder();
         var1.append(var2);
         var1.append(", timestamp = ");
         var1.append(this.time.toString());
         var3 = var1.toString();
      }

      StringBuilder var5 = new StringBuilder();
      var5.append(var3);
      var5.append("\n");
      return var5.toString();
   }

   @Override
   public byte[] writeByteArray() {
      return Utils.getDefaultBytes(this.writeString(), "ISO-8859-1");
   }

   public String writeString() {
      String var1;
      if (this.filename == null) {
         var1 = "||";
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append(this.filename);
         var3.append("||");
         var1 = var3.toString();
      }

      if (this.description == null) {
         StringBuilder var2 = new StringBuilder();
         var2.append(var1);
         var2.append("||");
         var1 = var2.toString();
      } else {
         StringBuilder var5 = new StringBuilder();
         var5.append(var1);
         var5.append(this.description);
         var5.append("||");
         var1 = var5.toString();
      }

      String var6 = var1;
      if (this.time != null) {
         StringBuilder var7 = new StringBuilder();
         var7.append(var1);
         var7.append(this.time.writeString());
         var6 = var7.toString();
      }

      return var6;
   }
}
