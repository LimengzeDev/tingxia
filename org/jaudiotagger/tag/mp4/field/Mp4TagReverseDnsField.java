package org.jaudiotagger.tag.mp4.field;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.logging.Logger;
import org.jaudiotagger.audio.generic.Utils;
import org.jaudiotagger.audio.mp4.atom.Mp4BoxHeader;
import org.jaudiotagger.logging.ErrorMessage;
import org.jaudiotagger.tag.TagField;
import org.jaudiotagger.tag.TagTextField;
import org.jaudiotagger.tag.mp4.Mp4FieldKey;
import org.jaudiotagger.tag.mp4.Mp4TagField;
import org.jaudiotagger.tag.mp4.atom.Mp4DataBox;
import org.jaudiotagger.tag.mp4.atom.Mp4MeanBox;
import org.jaudiotagger.tag.mp4.atom.Mp4NameBox;

public class Mp4TagReverseDnsField extends Mp4TagField implements TagTextField {
   public static final String IDENTIFIER = "----";
   protected String content;
   protected int dataSize;
   private String descriptor;
   private String issuer;

   public Mp4TagReverseDnsField(String var1, String var2, String var3, String var4) {
      super(var1);
      this.issuer = var2;
      this.descriptor = var3;
      this.content = var4;
   }

   public Mp4TagReverseDnsField(Mp4BoxHeader var1, ByteBuffer var2) throws UnsupportedEncodingException {
      super(var1, var2);
   }

   public Mp4TagReverseDnsField(Mp4FieldKey var1, String var2) {
      super(var1.getFieldName());
      this.issuer = var1.getIssuer();
      this.descriptor = var1.getIdentifier();
      this.content = var2;
   }

   @Override
   protected void build(ByteBuffer var1) throws UnsupportedEncodingException {
      Mp4BoxHeader var3 = new Mp4BoxHeader(var1);
      this.setIssuer(new Mp4MeanBox(var3, var1).getIssuer());
      ((Buffer)var1).position(var1.position() + var3.getDataLength());
      Mp4BoxHeader var2 = new Mp4BoxHeader(var1);
      this.setDescriptor(new Mp4NameBox(var2, var1).getName());
      ((Buffer)var1).position(var1.position() + var2.getDataLength());
      if (this.parentHeader.getDataLength() == var3.getLength() + var2.getLength()) {
         StringBuilder var4 = new StringBuilder();
         var4.append("----:");
         var4.append(this.issuer);
         var4.append(":");
         var4.append(this.descriptor);
         this.id = var4.toString();
         this.setContent("");
         logger.warning(ErrorMessage.MP4_REVERSE_DNS_FIELD_HAS_NO_DATA.getMsg(this.id));
      } else {
         var2 = new Mp4BoxHeader(var1);
         this.setContent(new Mp4DataBox(var2, var1).getContent());
         ((Buffer)var1).position(var1.position() + var2.getDataLength());
         StringBuilder var5 = new StringBuilder();
         var5.append("----:");
         var5.append(this.issuer);
         var5.append(":");
         var5.append(this.descriptor);
         this.id = var5.toString();
      }
   }

   @Override
   public void copyContent(TagField var1) {
      if (var1 instanceof Mp4TagReverseDnsField) {
         Mp4TagReverseDnsField var2 = (Mp4TagReverseDnsField)var1;
         this.issuer = var2.getIssuer();
         this.descriptor = var2.getDescriptor();
         this.content = var2.getContent();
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

   public String getDescriptor() {
      return this.descriptor;
   }

   @Override
   public String getEncoding() {
      return "UTF-8";
   }

   @Override
   public Mp4FieldType getFieldType() {
      return Mp4FieldType.TEXT;
   }

   public String getIssuer() {
      return this.issuer;
   }

   @Override
   public byte[] getRawContent() throws UnsupportedEncodingException {
      try {
         ByteArrayOutputStream var1 = new ByteArrayOutputStream();
         byte[] var2 = this.issuer.getBytes(this.getEncoding());
         var1.write(Utils.getSizeBEInt32(var2.length + 12));
         var1.write(Utils.getDefaultBytes("mean", "ISO-8859-1"));
         var1.write(new byte[]{0, 0, 0, 0});
         var1.write(var2);
         var2 = this.descriptor.getBytes(this.getEncoding());
         var1.write(Utils.getSizeBEInt32(var2.length + 12));
         var1.write(Utils.getDefaultBytes("name", "ISO-8859-1"));
         var1.write(new byte[]{0, 0, 0, 0});
         var1.write(var2);
         if (this.content.length() > 0) {
            var1.write(this.getRawContentDataOnly());
         }

         ByteArrayOutputStream var5 = new ByteArrayOutputStream();
         var5.write(Utils.getSizeBEInt32(var1.size() + 8));
         var5.write(Utils.getDefaultBytes("----", "ISO-8859-1"));
         var5.write(var1.toByteArray());
         return var5.toByteArray();
      } catch (IOException var3) {
         throw new RuntimeException(var3);
      }
   }

   @Override
   public byte[] getRawContentDataOnly() throws UnsupportedEncodingException {
      Logger var2 = logger;
      StringBuilder var1 = new StringBuilder();
      var1.append("Getting Raw data for:");
      var1.append(this.getId());
      var2.fine(var1.toString());

      try {
         ByteArrayOutputStream var4 = new ByteArrayOutputStream();
         byte[] var5 = this.content.getBytes(this.getEncoding());
         var4.write(Utils.getSizeBEInt32(var5.length + 16));
         var4.write(Utils.getDefaultBytes("data", "ISO-8859-1"));
         var4.write(new byte[]{0});
         var4.write(new byte[]{0, 0, (byte)this.getFieldType().getFileClassId()});
         var4.write(new byte[]{0, 0, 0, 0});
         var4.write(var5);
         return var4.toByteArray();
      } catch (IOException var3) {
         throw new RuntimeException(var3);
      }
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

   public void setDescriptor(String var1) {
      this.descriptor = var1;
   }

   @Override
   public void setEncoding(String var1) {
   }

   public void setIssuer(String var1) {
      this.issuer = var1;
   }

   @Override
   public String toString() {
      return this.content;
   }
}
