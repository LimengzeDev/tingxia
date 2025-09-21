package org.jaudiotagger.tag.id3;

import java.io.UnsupportedEncodingException;
import org.jaudiotagger.audio.generic.Utils;
import org.jaudiotagger.tag.TagField;
import org.jaudiotagger.tag.TagTextField;

public class ID3v1TagField implements TagTextField {
   private boolean common;
   private String content;
   private String id;

   public ID3v1TagField(String var1, String var2) {
      this.id = var1.toUpperCase();
      this.content = var2;
      this.checkCommon();
   }

   public ID3v1TagField(byte[] var1) throws UnsupportedEncodingException {
      String var3 = new String(var1, "ISO-8859-1");
      int var2 = var3.indexOf("=");
      if (var2 == -1) {
         this.id = "ERRONEOUS";
         this.content = var3;
      } else {
         this.id = var3.substring(0, var2).toUpperCase();
         if (var3.length() > var2) {
            this.content = var3.substring(var2 + 1);
         } else {
            this.content = "";
         }
      }

      this.checkCommon();
   }

   private void checkCommon() {
      boolean var1;
      if (!this.id.equals(ID3v1FieldKey.TITLE.name())
         && !this.id.equals(ID3v1FieldKey.ALBUM.name())
         && !this.id.equals(ID3v1FieldKey.ARTIST.name())
         && !this.id.equals(ID3v1FieldKey.GENRE.name())
         && !this.id.equals(ID3v1FieldKey.YEAR.name())
         && !this.id.equals(ID3v1FieldKey.COMMENT.name())
         && !this.id.equals(ID3v1FieldKey.TRACK.name())) {
         var1 = false;
      } else {
         var1 = true;
      }

      this.common = var1;
   }

   protected void copy(byte[] var1, byte[] var2, int var3) {
      System.arraycopy(var1, 0, var2, var3, var1.length);
   }

   @Override
   public void copyContent(TagField var1) {
      if (var1 instanceof TagTextField) {
         this.content = ((TagTextField)var1).getContent();
      }
   }

   @Override
   public String getContent() {
      return this.content;
   }

   @Override
   public String getEncoding() {
      return "ISO-8859-1";
   }

   @Override
   public String getId() {
      return this.id;
   }

   @Override
   public byte[] getRawContent() throws UnsupportedEncodingException {
      byte[] var7 = this.id.getBytes("ISO-8859-1");
      byte[] var6 = Utils.getDefaultBytes(this.content, "ISO-8859-1");
      byte[] var5 = new byte[var7.length + 4 + 1 + var6.length];
      int var4 = var7.length + 1 + var6.length;
      byte var1 = (byte)((0xFF000000 & var4) >> 24);
      byte var3 = (byte)((0xFF0000 & var4) >> 16);
      byte var2 = (byte)((0xFF00 & var4) >> 8);
      this.copy(new byte[]{(byte)(var4 & 0xFF), var2, var3, var1}, var5, 0);
      this.copy(var7, var5, 4);
      var4 = 4 + var7.length;
      var5[var4] = 61;
      this.copy(var6, var5, var4 + 1);
      return var5;
   }

   @Override
   public void isBinary(boolean var1) {
   }

   @Override
   public boolean isBinary() {
      return false;
   }

   @Override
   public boolean isCommon() {
      return this.common;
   }

   @Override
   public boolean isEmpty() {
      return this.content.equals("");
   }

   @Override
   public void setContent(String var1) {
      this.content = var1;
   }

   @Override
   public void setEncoding(String var1) {
   }

   @Override
   public String toString() {
      return this.getContent();
   }
}
