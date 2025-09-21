package org.jaudiotagger.audio.aiff;

import org.jaudiotagger.audio.generic.GenericTag;
import org.jaudiotagger.audio.generic.Utils;
import org.jaudiotagger.tag.FieldDataInvalidException;
import org.jaudiotagger.tag.FieldKey;
import org.jaudiotagger.tag.KeyNotFoundException;
import org.jaudiotagger.tag.TagField;
import org.jaudiotagger.tag.TagTextField;

public class AiffTag extends GenericTag {
   @Override
   public TagField createCompilationField(boolean var1) throws KeyNotFoundException, FieldDataInvalidException {
      return this.createField(FieldKey.IS_COMPILATION, String.valueOf(var1));
   }

   public TagField createField(AiffTagFieldKey var1, String var2) throws KeyNotFoundException, FieldDataInvalidException {
      return new AiffTag.AiffTagTextField(this, var1.name(), var2);
   }

   public boolean hasField(AiffTagFieldKey var1) {
      return this.hasField(var1.name());
   }

   public void setField(AiffTagFieldKey var1, String var2) throws KeyNotFoundException, FieldDataInvalidException {
      this.setField(this.createField(var1, var2));
   }

   private class AiffTagTextField implements TagTextField {
      private String content;
      private final String id;
      final AiffTag this$0;

      public AiffTagTextField(AiffTag var1, String var2, String var3) {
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
