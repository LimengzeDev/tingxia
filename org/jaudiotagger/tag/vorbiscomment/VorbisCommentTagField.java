package org.jaudiotagger.tag.vorbiscomment;

import java.io.UnsupportedEncodingException;
import org.jaudiotagger.audio.generic.Utils;
import org.jaudiotagger.tag.TagField;
import org.jaudiotagger.tag.TagTextField;

public class VorbisCommentTagField implements TagTextField {
   private static final String ERRONEOUS_ID = "ERRONEOUS";
   private boolean common;
   private String content;
   private String id;

   public VorbisCommentTagField(String var1, String var2) {
      this.id = var1.toUpperCase();
      this.content = var2;
      this.checkCommon();
   }

   public VorbisCommentTagField(byte[] var1) throws UnsupportedEncodingException {
      String var3 = new String(var1, "UTF-8");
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
      if (!this.id.equals(VorbisCommentFieldKey.TITLE.getFieldName())
         && !this.id.equals(VorbisCommentFieldKey.ALBUM.getFieldName())
         && !this.id.equals(VorbisCommentFieldKey.ARTIST.getFieldName())
         && !this.id.equals(VorbisCommentFieldKey.GENRE.getFieldName())
         && !this.id.equals(VorbisCommentFieldKey.TRACKNUMBER.getFieldName())
         && !this.id.equals(VorbisCommentFieldKey.DATE.getFieldName())
         && !this.id.equals(VorbisCommentFieldKey.DESCRIPTION.getFieldName())
         && !this.id.equals(VorbisCommentFieldKey.COMMENT.getFieldName())) {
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

   protected byte[] getBytes(String var1, String var2) throws UnsupportedEncodingException {
      return var1.getBytes(var2);
   }

   @Override
   public String getContent() {
      return this.content;
   }

   @Override
   public String getEncoding() {
      return "UTF-8";
   }

   @Override
   public String getId() {
      return this.id;
   }

   @Override
   public byte[] getRawContent() throws UnsupportedEncodingException {
      byte[] var7 = Utils.getDefaultBytes(this.id, "ISO-8859-1");
      byte[] var5 = this.getBytes(this.content, "UTF-8");
      byte[] var6 = new byte[var7.length + 4 + 1 + var5.length];
      int var4 = var7.length + 1 + var5.length;
      byte var2 = (byte)((0xFF000000 & var4) >> 24);
      byte var3 = (byte)((0xFF0000 & var4) >> 16);
      byte var1 = (byte)((0xFF00 & var4) >> 8);
      this.copy(new byte[]{(byte)(var4 & 0xFF), var1, var3, var2}, var6, 0);
      this.copy(var7, var6, 4);
      var4 = 4 + var7.length;
      var6[var4] = 61;
      this.copy(var5, var6, var4 + 1);
      return var6;
   }

   @Override
   public void isBinary(boolean var1) {
      if (var1) {
         throw new UnsupportedOperationException(
            "OggTagFields cannot be changed to binary.\nbinary data should be stored elsewhere according to Vorbis_I_spec."
         );
      }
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
      if (var1 == null || !var1.equalsIgnoreCase("UTF-8")) {
         throw new UnsupportedOperationException("The encoding of OggTagFields cannot be changed.(specified to be UTF-8)");
      }
   }

   @Override
   public String toString() {
      return this.getContent();
   }
}
