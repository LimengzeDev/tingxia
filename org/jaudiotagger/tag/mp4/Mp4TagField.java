package org.jaudiotagger.tag.mp4;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.logging.Logger;
import org.jaudiotagger.audio.generic.Utils;
import org.jaudiotagger.audio.mp4.atom.Mp4BoxHeader;
import org.jaudiotagger.tag.TagField;
import org.jaudiotagger.tag.mp4.field.Mp4FieldType;

public abstract class Mp4TagField implements TagField {
   public static Logger logger = Logger.getLogger("org.jaudiotagger.tag.mp4");
   protected String id;
   protected Mp4BoxHeader parentHeader;

   protected Mp4TagField(String var1) {
      this.id = var1;
   }

   protected Mp4TagField(String var1, ByteBuffer var2) throws UnsupportedEncodingException {
      this(var1);
      this.build(var2);
   }

   protected Mp4TagField(ByteBuffer var1) throws UnsupportedEncodingException {
      this.build(var1);
   }

   protected Mp4TagField(Mp4BoxHeader var1, ByteBuffer var2) throws UnsupportedEncodingException {
      this.parentHeader = var1;
      this.build(var2);
   }

   protected abstract void build(ByteBuffer var1) throws UnsupportedEncodingException;

   protected abstract byte[] getDataBytes() throws UnsupportedEncodingException;

   public abstract Mp4FieldType getFieldType();

   @Override
   public String getId() {
      return this.id;
   }

   protected byte[] getIdBytes() {
      return Utils.getDefaultBytes(this.getId(), "ISO-8859-1");
   }

   @Override
   public byte[] getRawContent() throws UnsupportedEncodingException {
      Logger var2 = logger;
      StringBuilder var1 = new StringBuilder();
      var1.append("Getting Raw data for:");
      var1.append(this.getId());
      var2.fine(var1.toString());

      try {
         byte[] var5 = this.getRawContentDataOnly();
         ByteArrayOutputStream var4 = new ByteArrayOutputStream();
         var4.write(Utils.getSizeBEInt32(var5.length + 8));
         var4.write(Utils.getDefaultBytes(this.getId(), "ISO-8859-1"));
         var4.write(var5);
         return var4.toByteArray();
      } catch (IOException var3) {
         throw new RuntimeException(var3);
      }
   }

   public byte[] getRawContentDataOnly() throws UnsupportedEncodingException {
      Logger var1 = logger;
      StringBuilder var2 = new StringBuilder();
      var2.append("Getting Raw data for:");
      var2.append(this.getId());
      var1.fine(var2.toString());

      try {
         ByteArrayOutputStream var5 = new ByteArrayOutputStream();
         byte[] var4 = this.getDataBytes();
         var5.write(Utils.getSizeBEInt32(var4.length + 16));
         var5.write(Utils.getDefaultBytes("data", "ISO-8859-1"));
         var5.write(new byte[]{0});
         var5.write(new byte[]{0, 0, (byte)this.getFieldType().getFileClassId()});
         var5.write(new byte[]{0, 0, 0, 0});
         var5.write(var4);
         return var5.toByteArray();
      } catch (IOException var3) {
         throw new RuntimeException(var3);
      }
   }

   @Override
   public void isBinary(boolean var1) {
   }

   @Override
   public boolean isCommon() {
      boolean var1;
      if (!this.id.equals(Mp4FieldKey.ARTIST.getFieldName())
         && !this.id.equals(Mp4FieldKey.ALBUM.getFieldName())
         && !this.id.equals(Mp4FieldKey.TITLE.getFieldName())
         && !this.id.equals(Mp4FieldKey.TRACK.getFieldName())
         && !this.id.equals(Mp4FieldKey.DAY.getFieldName())
         && !this.id.equals(Mp4FieldKey.COMMENT.getFieldName())
         && !this.id.equals(Mp4FieldKey.GENRE.getFieldName())) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }
}
