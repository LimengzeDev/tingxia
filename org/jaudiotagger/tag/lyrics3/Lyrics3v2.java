package org.jaudiotagger.tag.lyrics3;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Iterator;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.TagException;
import org.jaudiotagger.tag.TagNotFoundException;
import org.jaudiotagger.tag.TagOptionSingleton;
import org.jaudiotagger.tag.id3.AbstractID3v2Frame;
import org.jaudiotagger.tag.id3.AbstractTag;
import org.jaudiotagger.tag.id3.ID3v1Tag;
import org.jaudiotagger.tag.id3.ID3v24Tag;

public class Lyrics3v2 extends AbstractLyrics3 {
   private HashMap<String, Lyrics3v2Field> fieldMap = new HashMap<>();

   public Lyrics3v2() {
   }

   public Lyrics3v2(ByteBuffer var1) throws TagNotFoundException, IOException {
      try {
         this.read(var1);
      } catch (TagException var2) {
         var2.printStackTrace();
      }
   }

   public Lyrics3v2(AbstractTag var1) {
      if (var1 != null) {
         if (var1 instanceof Lyrics3v2) {
            throw new UnsupportedOperationException("Copy Constructor not called. Please type cast the argument");
         }

         if (var1 instanceof Lyrics3v1) {
            Lyrics3v2Field var4 = new Lyrics3v2Field(new FieldFrameBodyLYR(((Lyrics3v1)var1).getLyric()));
            this.fieldMap.put(var4.getIdentifier(), var4);
         } else {
            Iterator var5 = new ID3v24Tag(var1).iterator();

            while (var5.hasNext()) {
               try {
                  Lyrics3v2Field var2 = new Lyrics3v2Field((AbstractID3v2Frame)var5.next());
                  this.fieldMap.put(var2.getIdentifier(), var2);
               } catch (TagException var3) {
               }
            }
         }
      }
   }

   public Lyrics3v2(Lyrics3v2 var1) {
      super(var1);

      for (String var4 : var1.fieldMap.keySet()) {
         Lyrics3v2Field var2 = new Lyrics3v2Field(var1.fieldMap.get(var4));
         this.fieldMap.put(var4, var2);
      }
   }

   private int seekSize(ByteBuffer var1) {
      return -1;
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = var1 instanceof Lyrics3v2;
      boolean var3 = false;
      if (!var2) {
         return false;
      } else {
         Lyrics3v2 var4 = (Lyrics3v2)var1;
         var2 = var3;
         if (this.fieldMap.equals(var4.fieldMap)) {
            var2 = var3;
            if (super.equals(var1)) {
               var2 = true;
            }
         }

         return var2;
      }
   }

   public Lyrics3v2Field getField(String var1) {
      return this.fieldMap.get(var1);
   }

   public int getFieldCount() {
      return this.fieldMap.size();
   }

   @Override
   public String getIdentifier() {
      return "Lyrics3v2.00";
   }

   @Override
   public int getSize() {
      Iterator var2 = this.fieldMap.values().iterator();
      int var1 = 0;

      while (var2.hasNext()) {
         var1 += ((Lyrics3v2Field)var2.next()).getSize();
      }

      return var1 + 11;
   }

   public boolean hasField(String var1) {
      return this.fieldMap.containsKey(var1);
   }

   @Override
   public Iterator<Lyrics3v2Field> iterator() {
      return this.fieldMap.values().iterator();
   }

   @Override
   public void read(ByteBuffer var1) throws TagException {
      if (!this.seek(var1)) {
         throw new TagNotFoundException("Lyrics3v2.00 Tag Not Found");
      } else {
         int var2 = this.seekSize(var1);
         this.seek(var1);
         var1.position();
         this.fieldMap = new HashMap<>();

         while (var1.position() < var2 - 11) {
            try {
               Lyrics3v2Field var3 = new Lyrics3v2Field(var1);
               this.setField(var3);
            } catch (InvalidTagException var4) {
            }
         }
      }
   }

   public void removeField(String var1) {
      this.fieldMap.remove(var1);
   }

   public boolean seek(RandomAccessFile var1) throws IOException {
      byte[] var4 = new byte[11];
      var1.seek(var1.length() - 128L - 9L);
      var1.read(var4, 0, 9);
      long var2;
      if (new String(var4, 0, 9).equals("LYRICS200")) {
         var2 = var1.getFilePointer();
      } else {
         var1.seek(var1.length() - 9L);
         var1.read(var4, 0, 9);
         if (!new String(var4, 0, 9).equals("LYRICS200")) {
            return false;
         }

         var2 = var1.getFilePointer();
      }

      var2 -= 15L;
      var1.seek(var2);
      var1.read(var4, 0, 6);
      var1.seek(var2 - (long)Integer.parseInt(new String(var4, 0, 6)));
      var1.read(var4, 0, 11);
      return new String(var4, 0, 11).equals("LYRICSBEGIN");
   }

   @Override
   public boolean seek(ByteBuffer var1) {
      return false;
   }

   public void setField(Lyrics3v2Field var1) {
      this.fieldMap.put(var1.getIdentifier(), var1);
   }

   @Override
   public String toString() {
      Iterator var2 = this.fieldMap.values().iterator();
      StringBuilder var1 = new StringBuilder();
      var1.append(this.getIdentifier());
      var1.append(" ");
      var1.append(this.getSize());
      var1.append("\n");
      String var5 = var1.toString();

      while (var2.hasNext()) {
         Lyrics3v2Field var4 = (Lyrics3v2Field)var2.next();
         StringBuilder var3 = new StringBuilder();
         var3.append(var5);
         var3.append(var4.toString());
         var3.append("\n");
         var5 = var3.toString();
      }

      return var5;
   }

   public void updateField(String var1) {
      if (var1.equals("IND")) {
         boolean var3 = this.fieldMap.containsKey("LYR");
         boolean var2 = false;
         if (var3) {
            var2 = ((FieldFrameBodyLYR)this.fieldMap.get("LYR").getBody()).hasTimeStamp();
         }

         this.setField(new Lyrics3v2Field(new FieldFrameBodyIND(var3, var2)));
      }
   }

   @Override
   public void write(RandomAccessFile var1) throws IOException {
      byte[] var9 = new byte[15];
      new ID3v1Tag();
      this.delete(var1);
      var1.seek(var1.length());
      long var4 = var1.getFilePointer();

      for (int var2 = 0; var2 < 11; var2++) {
         var9[var2] = (byte)"LYRICSBEGIN".charAt(var2);
      }

      var1.write(var9, 0, 11);
      this.updateField("IND");
      this.fieldMap.get("IND").write(var1);

      for (Lyrics3v2Field var11 : this.fieldMap.values()) {
         String var12 = var11.getIdentifier();
         boolean var8 = TagOptionSingleton.getInstance().getLyrics3SaveField(var12);
         if (!var12.equals("IND") && var8) {
            var11.write(var1);
         }
      }

      long var6 = var1.getFilePointer();
      this.getSize();
      String var17 = Long.toString(var6 - var4);

      for (int var13 = 0; var13 < 6 - var17.length(); var13++) {
         var9[var13] = 48;
      }

      int var3 = 6 - var17.length() + 0;

      for (int var14 = 0; var14 < var17.length(); var14++) {
         var9[var14 + var3] = (byte)var17.charAt(var14);
      }

      var3 += var17.length();

      for (int var15 = 0; var15 < 9; var15++) {
         var9[var15 + var3] = (byte)"LYRICS200".charAt(var15);
      }

      var1.write(var9, 0, var3 + 9);
   }
}
