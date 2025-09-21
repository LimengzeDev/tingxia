package org.jaudiotagger.tag.mp4.field;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import org.jaudiotagger.audio.mp4.atom.Mp4BoxHeader;
import org.jaudiotagger.tag.TagField;
import org.jaudiotagger.tag.TagTextField;
import org.jaudiotagger.tag.mp4.Mp4TagField;
import org.jaudiotagger.tag.mp4.atom.Mp4DataBox;

public class Mp4TagTextField extends Mp4TagField implements TagTextField {
   protected String content;
   protected int dataSize;

   public Mp4TagTextField(String var1, String var2) {
      super(var1);
      this.content = var2;
   }

   public Mp4TagTextField(String var1, ByteBuffer var2) throws UnsupportedEncodingException {
      super(var1, var2);
   }

   @Override
   protected void build(ByteBuffer var1) throws UnsupportedEncodingException {
      Mp4BoxHeader var2 = new Mp4BoxHeader(var1);
      Mp4DataBox var3 = new Mp4DataBox(var2, var1);
      this.dataSize = var2.getDataLength();
      this.content = var3.getContent();
   }

   @Override
   public void copyContent(TagField var1) {
      if (var1 instanceof Mp4TagTextField) {
         this.content = ((Mp4TagTextField)var1).getContent();
      }
   }

   @Override
   public String getContent() {
      return this.content;
   }

   @Override
   protected byte[] getDataBytes() throws UnsupportedEncodingException {
      return this.content.getBytes(this.getEncoding());
   }

   @Override
   public String getEncoding() {
      return "UTF-8";
   }

   @Override
   public Mp4FieldType getFieldType() {
      return Mp4FieldType.TEXT;
   }

   @Override
   public boolean isBinary() {
      return false;
   }

   @Override
   public boolean isEmpty() {
      return this.content.trim().equals("");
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
      return this.content;
   }
}
