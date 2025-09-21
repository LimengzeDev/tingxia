package org.jaudiotagger.tag.datatype;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.Objects;
import org.jaudiotagger.audio.generic.Utils;
import org.jaudiotagger.tag.InvalidDataTypeException;
import org.jaudiotagger.tag.id3.AbstractTagFrameBody;

public class Lyrics3Line extends AbstractDataType {
   private String lyric;
   private LinkedList<Lyrics3TimeStamp> timeStamp = new LinkedList<>();

   public Lyrics3Line(String var1, AbstractTagFrameBody var2) {
      super(var1, var2);
      this.lyric = "";
   }

   public Lyrics3Line(Lyrics3Line var1) {
      super(var1);
      this.lyric = "";
      this.lyric = var1.lyric;

      for (int var2 = 0; var2 < var1.timeStamp.size(); var2++) {
         Lyrics3TimeStamp var3 = new Lyrics3TimeStamp(var1.timeStamp.get(var2));
         this.timeStamp.add(var3);
      }
   }

   public void addLyric(String var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append(this.lyric);
      var2.append(var1);
      this.lyric = var2.toString();
   }

   public void addLyric(ID3v2LyricLine var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append(this.lyric);
      var2.append(var1.getText());
      this.lyric = var2.toString();
   }

   public void addTimeStamp(Lyrics3TimeStamp var1) {
      this.timeStamp.add(var1);
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = var1 instanceof Lyrics3Line;
      boolean var3 = false;
      if (!var2) {
         return false;
      } else {
         Lyrics3Line var4 = (Lyrics3Line)var1;
         if (!this.lyric.equals(var4.lyric)) {
            return false;
         } else {
            var2 = var3;
            if (this.timeStamp.equals(var4.timeStamp)) {
               var2 = var3;
               if (super.equals(var1)) {
                  var2 = true;
               }
            }

            return var2;
         }
      }
   }

   public String getLyric() {
      return this.lyric;
   }

   @Override
   public int getSize() {
      Iterator var2 = this.timeStamp.iterator();
      int var1 = 0;

      while (var2.hasNext()) {
         var1 += ((Lyrics3TimeStamp)var2.next()).getSize();
      }

      return var1 + this.lyric.length();
   }

   public Iterator<Lyrics3TimeStamp> getTimeStamp() {
      return this.timeStamp.iterator();
   }

   public boolean hasTimeStamp() {
      return this.timeStamp.isEmpty() ^ true;
   }

   @Override
   public void readByteArray(byte[] var1, int var2) throws InvalidDataTypeException {
      this.readString(var1.toString(), var2);
   }

   public void readString(String var1, int var2) {
      Objects.requireNonNull(var1, "Image is null");
      if (var2 >= 0 && var2 < var1.length()) {
         this.timeStamp = new LinkedList<>();

         for (int var3 = var1.indexOf("[", var2); var3 >= 0; var3 = var1.indexOf("[", var2)) {
            var2 = var1.indexOf("]", var3) + 1;
            Lyrics3TimeStamp var5 = new Lyrics3TimeStamp("Time Stamp");
            var5.readString(var1.substring(var3, var2));
            this.timeStamp.add(var5);
         }

         this.lyric = var1.substring(var2);
      } else {
         StringBuilder var4 = new StringBuilder();
         var4.append("Offset to line is out of bounds: offset = ");
         var4.append(var2);
         var4.append(", line.length()");
         var4.append(var1.length());
         throw new IndexOutOfBoundsException(var4.toString());
      }
   }

   public void setLyric(String var1) {
      this.lyric = var1;
   }

   public void setLyric(ID3v2LyricLine var1) {
      this.lyric = var1.getText();
   }

   public void setTimeStamp(Lyrics3TimeStamp var1) {
      this.timeStamp.clear();
      this.timeStamp.add(var1);
   }

   @Override
   public String toString() {
      Iterator var2 = this.timeStamp.iterator();
      String var1 = "";

      while (var2.hasNext()) {
         Object var4 = var2.next();
         StringBuilder var3 = new StringBuilder();
         var3.append(var1);
         var3.append(var4.toString());
         var1 = var3.toString();
      }

      StringBuilder var5 = new StringBuilder();
      var5.append("timeStamp = ");
      var5.append(var1);
      var5.append(", lyric = ");
      var5.append(this.lyric);
      var5.append("\n");
      return var5.toString();
   }

   @Override
   public byte[] writeByteArray() {
      return Utils.getDefaultBytes(this.writeString(), "ISO8859-1");
   }

   public String writeString() {
      Iterator var2 = this.timeStamp.iterator();
      String var1 = "";

      while (var2.hasNext()) {
         Lyrics3TimeStamp var3 = (Lyrics3TimeStamp)var2.next();
         StringBuilder var4 = new StringBuilder();
         var4.append(var1);
         var4.append(var3.writeString());
         var1 = var4.toString();
      }

      StringBuilder var5 = new StringBuilder();
      var5.append(var1);
      var5.append(this.lyric);
      return var5.toString();
   }
}
