package org.jaudiotagger.audio.generic;

import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import org.jaudiotagger.logging.ErrorMessage;
import org.jaudiotagger.tag.FieldDataInvalidException;
import org.jaudiotagger.tag.FieldKey;
import org.jaudiotagger.tag.KeyNotFoundException;
import org.jaudiotagger.tag.TagField;
import org.jaudiotagger.tag.TagTextField;
import org.jaudiotagger.tag.images.Artwork;

public abstract class GenericTag extends AbstractTag {
   private static EnumSet<FieldKey> supportedKeys = EnumSet.of(
      FieldKey.ALBUM, FieldKey.ARTIST, FieldKey.TITLE, FieldKey.TRACK, FieldKey.GENRE, FieldKey.COMMENT, FieldKey.YEAR
   );

   @Override
   public TagField createField(FieldKey var1, String var2) throws KeyNotFoundException, FieldDataInvalidException {
      if (supportedKeys.contains(var1)) {
         return new GenericTag.GenericTagTextField(this, var1.name(), var2);
      } else {
         throw new UnsupportedOperationException(ErrorMessage.GENERIC_NOT_SUPPORTED.getMsg());
      }
   }

   @Override
   public TagField createField(Artwork var1) throws FieldDataInvalidException {
      throw new UnsupportedOperationException(ErrorMessage.GENERIC_NOT_SUPPORTED.getMsg());
   }

   @Override
   public void deleteField(FieldKey var1) throws KeyNotFoundException {
      if (supportedKeys.contains(var1)) {
         this.deleteField(var1.name());
      } else {
         throw new UnsupportedOperationException(ErrorMessage.GENERIC_NOT_SUPPORTED.getMsg());
      }
   }

   @Override
   public List<String> getAll(FieldKey var1) throws KeyNotFoundException {
      return super.getAll(var1.name());
   }

   @Override
   public List<Artwork> getArtworkList() {
      return Collections.emptyList();
   }

   @Override
   public List<TagField> getFields(FieldKey var1) throws KeyNotFoundException {
      List var2 = this.fields.get(var1.name());
      Object var3 = var2;
      if (var2 == null) {
         var3 = new ArrayList();
      }

      return (List<TagField>)var3;
   }

   @Override
   public String getFirst(FieldKey var1) throws KeyNotFoundException {
      return this.getValue(var1, 0);
   }

   @Override
   public TagField getFirstField(FieldKey var1) throws KeyNotFoundException {
      if (supportedKeys.contains(var1)) {
         return this.getFirstField(var1.name());
      } else {
         throw new UnsupportedOperationException(ErrorMessage.GENERIC_NOT_SUPPORTED.getMsg());
      }
   }

   @Override
   public String getValue(FieldKey var1, int var2) throws KeyNotFoundException {
      if (supportedKeys.contains(var1)) {
         return this.getItem(var1.name(), var2);
      } else {
         throw new UnsupportedOperationException(ErrorMessage.GENERIC_NOT_SUPPORTED.getMsg());
      }
   }

   @Override
   protected boolean isAllowedEncoding(String var1) {
      return true;
   }

   private class GenericTagTextField implements TagTextField {
      private String content;
      private final String id;
      final GenericTag this$0;

      public GenericTagTextField(GenericTag var1, String var2, String var3) {
         this.this$0 = var1;
         this.id = var2;
         this.content = var3;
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
      public byte[] getRawContent() {
         String var1 = this.content;
         byte[] var2;
         if (var1 == null) {
            var2 = new byte[0];
         } else {
            var2 = Utils.getDefaultBytes(var1, this.getEncoding());
         }

         return var2;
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
         return true;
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
}
