package org.jaudiotagger.tag.lyrics3;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.util.Iterator;
import org.jaudiotagger.tag.TagException;
import org.jaudiotagger.tag.TagNotFoundException;
import org.jaudiotagger.tag.id3.AbstractTag;
import org.jaudiotagger.tag.id3.ID3Tags;

public class Lyrics3v1 extends AbstractLyrics3 {
   private String lyric = "";

   public Lyrics3v1() {
   }

   public Lyrics3v1(ByteBuffer var1) throws TagNotFoundException, IOException {
      try {
         this.read(var1);
      } catch (TagException var2) {
         var2.printStackTrace();
      }
   }

   public Lyrics3v1(AbstractTag var1) {
      if (var1 != null) {
         if (var1 instanceof Lyrics3v1) {
            throw new UnsupportedOperationException("Copy Constructor not called. Please type cast the argument");
         }

         Lyrics3v2 var2;
         if (var1 instanceof Lyrics3v2) {
            var2 = (Lyrics3v2)var1;
         } else {
            var2 = new Lyrics3v2(var1);
         }

         this.lyric = ((FieldFrameBodyLYR)var2.getField("LYR").getBody()).getLyric();
      }
   }

   public Lyrics3v1(Lyrics3v1 var1) {
      super(var1);
      this.lyric = var1.lyric;
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = var1 instanceof Lyrics3v1;
      boolean var3 = false;
      if (!var2) {
         return false;
      } else {
         Lyrics3v1 var4 = (Lyrics3v1)var1;
         var2 = var3;
         if (this.lyric.equals(var4.lyric)) {
            var2 = var3;
            if (super.equals(var1)) {
               var2 = true;
            }
         }

         return var2;
      }
   }

   @Override
   public String getIdentifier() {
      return "Lyrics3v1.00";
   }

   public String getLyric() {
      return this.lyric;
   }

   @Override
   public int getSize() {
      return 11 + this.lyric.length() + 9;
   }

   @Override
   public boolean isSubsetOf(Object var1) {
      boolean var2;
      if (var1 instanceof Lyrics3v1 && ((Lyrics3v1)var1).lyric.contains(this.lyric)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   @Override
   public Iterator iterator() {
      throw new UnsupportedOperationException("Method iterator() not yet implemented.");
   }

   @Override
   public void read(ByteBuffer var1) throws TagException {
      byte[] var2 = new byte[5120];
      if (this.seek(var1)) {
         var1.get(var2);
         String var3 = new String(var2);
         this.lyric = var3.substring(0, var3.indexOf("LYRICSEND"));
      } else {
         throw new TagNotFoundException("ID3v1 tag not found");
      }
   }

   public boolean seek(RandomAccessFile var1) throws IOException {
      byte[] var5 = new byte[5120];
      var1.seek(var1.length() - 128L - 9L);
      var1.read(var5, 0, 9);
      long var3;
      if (new String(var5, 0, 9).equals("LYRICSEND")) {
         var3 = var1.getFilePointer();
      } else {
         var1.seek(var1.length() - 9L);
         var1.read(var5, 0, 9);
         if (!new String(var5, 0, 9).equals("LYRICSEND")) {
            return false;
         }

         var3 = var1.getFilePointer();
      }

      var3 -= 5120L;
      var1.seek(var3);
      var1.read(var5);
      int var2 = new String(var5).indexOf("LYRICSBEGIN");
      if (var2 == -1) {
         return false;
      } else {
         var1.seek(var3 + (long)var2 + 11L);
         return true;
      }
   }

   @Override
   public boolean seek(ByteBuffer var1) {
      return false;
   }

   public void setLyric(String var1) {
      this.lyric = ID3Tags.truncate(var1, 5100);
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(this.getIdentifier());
      var1.append(" ");
      var1.append(this.getSize());
      var1.append("\n");
      String var3 = var1.toString();
      StringBuilder var2 = new StringBuilder();
      var2.append(var3);
      var2.append(this.lyric);
      return var2.toString();
   }

   @Override
   public void write(RandomAccessFile var1) throws IOException {
      this.delete(var1);
      var1.seek(var1.length());
      byte[] var4 = new byte[this.lyric.length() + 11 + 9];

      for (int var2 = 0; var2 < 11; var2++) {
         var4[var2] = (byte)"LYRICSBEGIN".charAt(var2);
      }

      String var5 = ID3Tags.truncate(this.lyric, 5100);

      for (int var6 = 0; var6 < var5.length(); var6++) {
         var4[var6 + 11] = (byte)var5.charAt(var6);
      }

      int var3 = 11 + var5.length();

      for (int var7 = 0; var7 < 9; var7++) {
         var4[var7 + var3] = (byte)"LYRICSEND".charAt(var7);
      }

      var1.write(var4, 0, var3 + 9);
   }
}
