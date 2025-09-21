package org.jaudiotagger.tag.lyrics3;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.TagException;
import org.jaudiotagger.tag.TagOptionSingleton;
import org.jaudiotagger.tag.id3.AbstractID3v2Frame;
import org.jaudiotagger.tag.id3.AbstractTagFrame;
import org.jaudiotagger.tag.id3.framebody.AbstractFrameBodyTextInfo;
import org.jaudiotagger.tag.id3.framebody.FrameBodyCOMM;
import org.jaudiotagger.tag.id3.framebody.FrameBodySYLT;
import org.jaudiotagger.tag.id3.framebody.FrameBodyUSLT;

public class Lyrics3v2Field extends AbstractTagFrame {
   public Lyrics3v2Field() {
   }

   public Lyrics3v2Field(ByteBuffer var1) throws InvalidTagException {
      this.read(var1);
   }

   public Lyrics3v2Field(AbstractID3v2Frame var1) throws TagException {
      String var2 = var1.getIdentifier();
      if (var2.startsWith("USLT")) {
         this.frameBody = new FieldFrameBodyLYR("");
         ((FieldFrameBodyLYR)this.frameBody).addLyric((FrameBodyUSLT)var1.getBody());
      } else if (var2.startsWith("SYLT")) {
         this.frameBody = new FieldFrameBodyLYR("");
         ((FieldFrameBodyLYR)this.frameBody).addLyric((FrameBodySYLT)var1.getBody());
      } else if (var2.startsWith("COMM")) {
         this.frameBody = new FieldFrameBodyINF(((FrameBodyCOMM)var1.getBody()).getText());
      } else if (var2.equals("TCOM")) {
         AbstractFrameBodyTextInfo var3 = (AbstractFrameBodyTextInfo)var1.getBody();
         this.frameBody = new FieldFrameBodyAUT("");
         if (var3 != null && var3.getText().length() > 0) {
            this.frameBody = new FieldFrameBodyAUT(var3.getText());
         }
      } else if (var2.equals("TALB")) {
         AbstractFrameBodyTextInfo var4 = (AbstractFrameBodyTextInfo)var1.getBody();
         if (var4 != null && var4.getText().length() > 0) {
            this.frameBody = new FieldFrameBodyEAL(var4.getText());
         }
      } else if (var2.equals("TPE1")) {
         AbstractFrameBodyTextInfo var5 = (AbstractFrameBodyTextInfo)var1.getBody();
         if (var5 != null && var5.getText().length() > 0) {
            this.frameBody = new FieldFrameBodyEAR(var5.getText());
         }
      } else {
         if (!var2.equals("TIT2")) {
            throw new TagException("Cannot createField Lyrics3v2 field from given ID3v2 frame");
         }

         AbstractFrameBodyTextInfo var6 = (AbstractFrameBodyTextInfo)var1.getBody();
         if (var6 != null && var6.getText().length() > 0) {
            this.frameBody = new FieldFrameBodyETT(var6.getText());
         }
      }
   }

   public Lyrics3v2Field(AbstractLyrics3v2FieldFrameBody var1) {
      this.frameBody = var1;
   }

   public Lyrics3v2Field(Lyrics3v2Field var1) {
      super(var1);
   }

   private AbstractLyrics3v2FieldFrameBody readBody(String var1, ByteBuffer var2) throws InvalidTagException {
      Object var3;
      if (var1.equals("AUT")) {
         var3 = new FieldFrameBodyAUT(var2);
      } else if (var1.equals("EAL")) {
         var3 = new FieldFrameBodyEAL(var2);
      } else if (var1.equals("EAR")) {
         var3 = new FieldFrameBodyEAR(var2);
      } else if (var1.equals("ETT")) {
         var3 = new FieldFrameBodyETT(var2);
      } else if (var1.equals("IMG")) {
         var3 = new FieldFrameBodyIMG(var2);
      } else if (var1.equals("IND")) {
         var3 = new FieldFrameBodyIND(var2);
      } else if (var1.equals("INF")) {
         var3 = new FieldFrameBodyINF(var2);
      } else if (var1.equals("LYR")) {
         var3 = new FieldFrameBodyLYR(var2);
      } else {
         var3 = new FieldFrameBodyUnsupported(var2);
      }

      return (AbstractLyrics3v2FieldFrameBody)var3;
   }

   @Override
   public String getIdentifier() {
      return this.frameBody == null ? "" : this.frameBody.getIdentifier();
   }

   @Override
   public int getSize() {
      return this.frameBody.getSize() + 5 + this.getIdentifier().length();
   }

   @Override
   public void read(ByteBuffer var1) throws InvalidTagException {
      byte[] var2 = new byte[6];

      while (var1.get() == 0) {
      }

      ((Buffer)var1).position(var1.position() - 1);
      var1.get(var2, 0, 3);
      String var4 = new String(var2, 0, 3);
      if (Lyrics3v2Fields.isLyrics3v2FieldIdentifier(var4)) {
         this.frameBody = this.readBody(var4, var1);
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append(var4);
         var3.append(" is not a valid ID3v2.4 frame");
         throw new InvalidTagException(var3.toString());
      }
   }

   @Override
   public String toString() {
      return this.frameBody == null ? "" : this.frameBody.toString();
   }

   public void write(RandomAccessFile var1) throws IOException {
      if (this.frameBody.getSize() > 0 || TagOptionSingleton.getInstance().isLyrics3SaveEmptyField()) {
         byte[] var4 = new byte[3];
         String var3 = this.getIdentifier();

         for (int var2 = 0; var2 < var3.length(); var2++) {
            var4[var2] = (byte)var3.charAt(var2);
         }

         var1.write(var4, 0, var3.length());
      }
   }
}
