package org.jaudiotagger.tag.lyrics3;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.TagOptionSingleton;
import org.jaudiotagger.tag.datatype.ID3v2LyricLine;
import org.jaudiotagger.tag.datatype.Lyrics3Line;
import org.jaudiotagger.tag.datatype.Lyrics3TimeStamp;
import org.jaudiotagger.tag.id3.framebody.FrameBodySYLT;
import org.jaudiotagger.tag.id3.framebody.FrameBodyUSLT;

public class FieldFrameBodyLYR extends AbstractLyrics3v2FieldFrameBody {
   private ArrayList<Lyrics3Line> lines = new ArrayList<>();

   public FieldFrameBodyLYR() {
   }

   public FieldFrameBodyLYR(String var1) {
      this.readString(var1);
   }

   public FieldFrameBodyLYR(ByteBuffer var1) throws InvalidTagException {
      this.read(var1);
   }

   public FieldFrameBodyLYR(FrameBodySYLT var1) {
      this.addLyric(var1);
   }

   public FieldFrameBodyLYR(FrameBodyUSLT var1) {
      this.addLyric(var1);
   }

   public FieldFrameBodyLYR(FieldFrameBodyLYR var1) {
      super(var1);

      for (int var2 = 0; var2 < var1.lines.size(); var2++) {
         Lyrics3Line var3 = var1.lines.get(var2);
         this.lines.add(new Lyrics3Line(var3));
      }
   }

   private void readString(String var1) {
      int var2 = var1.indexOf(Lyrics3v2Fields.CRLF);
      this.lines = new ArrayList<>();

      int var3;
      for (var3 = 0; var2 >= 0; var2 = var1.indexOf(Lyrics3v2Fields.CRLF, var3)) {
         String var5 = var1.substring(var3, var2);
         Lyrics3Line var4 = new Lyrics3Line("Lyric Line", this);
         var4.setLyric(var5);
         this.lines.add(var4);
         var3 = Lyrics3v2Fields.CRLF.length() + var2;
      }

      if (var3 < var1.length()) {
         var1 = var1.substring(var3);
         Lyrics3Line var7 = new Lyrics3Line("Lyric Line", this);
         var7.setLyric(var1);
         this.lines.add(var7);
      }
   }

   private String writeString() {
      Iterator var2 = this.lines.iterator();
      String var1 = "";

      while (var2.hasNext()) {
         Lyrics3Line var4 = (Lyrics3Line)var2.next();
         StringBuilder var3 = new StringBuilder();
         var3.append(var1);
         var3.append(var4.writeString());
         var3.append(Lyrics3v2Fields.CRLF);
         var1 = var3.toString();
      }

      return var1;
   }

   public void addLyric(FrameBodySYLT var1) {
      Iterator var5 = var1.iterator();
      HashMap var2 = new HashMap();

      while (var5.hasNext()) {
         ID3v2LyricLine var4 = new ID3v2LyricLine((ID3v2LyricLine)var5.next());
         Lyrics3TimeStamp var3 = new Lyrics3TimeStamp("Time Stamp", this);
         var3.setTimeStamp(var4.getTimeStamp(), (byte)var1.getTimeStampFormat());
         if (var2.containsKey(var4.getText())) {
            ((Lyrics3Line)var2.get(var4.getText())).addTimeStamp(var3);
         } else {
            Lyrics3Line var6 = new Lyrics3Line("Lyric Line", this);
            var6.setLyric(var4);
            var6.setTimeStamp(var3);
            var2.put(var4.getText(), var6);
            this.lines.add(var6);
         }
      }
   }

   public void addLyric(FrameBodyUSLT var1) {
      Lyrics3Line var2 = new Lyrics3Line("Lyric Line", this);
      var2.setLyric(var1.getLyric());
      this.lines.add(var2);
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = var1 instanceof FieldFrameBodyLYR;
      boolean var3 = false;
      if (!var2) {
         return false;
      } else {
         FieldFrameBodyLYR var4 = (FieldFrameBodyLYR)var1;
         var2 = var3;
         if (this.lines.equals(var4.lines)) {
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
      return "LYR";
   }

   public String getLyric() {
      return this.writeString();
   }

   @Override
   public int getSize() {
      Iterator var2 = this.lines.iterator();
      int var1 = 0;

      while (var2.hasNext()) {
         var1 += ((Lyrics3Line)var2.next()).getSize() + 2;
      }

      return var1;
   }

   public boolean hasTimeStamp() {
      Iterator var2 = this.lines.iterator();
      boolean var1 = false;

      while (var2.hasNext()) {
         if (((Lyrics3Line)var2.next()).hasTimeStamp()) {
            var1 = true;
         }
      }

      return var1;
   }

   @Override
   public boolean isSubsetOf(Object var1) {
      if (!(var1 instanceof FieldFrameBodyLYR)) {
         return false;
      } else {
         ArrayList var2 = ((FieldFrameBodyLYR)var1).lines;
         Iterator var3 = this.lines.iterator();

         while (var3.hasNext()) {
            if (!var2.contains(var3.next())) {
               return false;
            }
         }

         return super.isSubsetOf(var1);
      }
   }

   @Override
   public Iterator<Lyrics3Line> iterator() {
      return this.lines.iterator();
   }

   @Override
   public void read(ByteBuffer var1) throws InvalidTagException {
      byte[] var3 = new byte[5];
      var1.get(var3, 0, 5);
      int var2 = Integer.parseInt(new String(var3, 0, 5));
      if (var2 == 0 && !TagOptionSingleton.getInstance().isLyrics3KeepEmptyFieldIfRead()) {
         throw new InvalidTagException("Lyircs3v2 Field has size of zero.");
      } else {
         var3 = new byte[var2];
         var1.get(var3);
         this.readString(new String(var3));
      }
   }

   public void setLyric(String var1) {
      this.readString(var1);
   }

   @Override
   protected void setupObjectList() {
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(this.getIdentifier());
      var1.append(" : ");
      String var5 = var1.toString();

      for (Object var4 : this.lines) {
         StringBuilder var3 = new StringBuilder();
         var3.append(var5);
         var3.append(var4.toString());
         var5 = var3.toString();
      }

      return var5;
   }

   @Override
   public void write(RandomAccessFile var1) throws IOException {
      byte[] var6 = new byte[5];
      int var4 = this.getSize();
      String var7 = Integer.toString(var4);
      byte var3 = 0;

      for (int var2 = 0; var2 < 5 - var7.length(); var2++) {
         var6[var2] = 48;
      }

      int var5 = var7.length();

      for (int var8 = 0; var8 < var7.length(); var8++) {
         var6[var8 + 5 - var5 + 0] = (byte)var7.charAt(var8);
      }

      var7.length();
      var1.write(var6, 0, 5);
      if (var4 > 0) {
         String var10 = this.writeString();
         byte[] var11 = new byte[var10.length()];

         for (int var9 = var3; var9 < var10.length(); var9++) {
            var11[var9] = (byte)var10.charAt(var9);
         }

         var1.write(var11);
      }
   }
}
