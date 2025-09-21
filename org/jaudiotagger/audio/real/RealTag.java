package org.jaudiotagger.audio.real;

import org.jaudiotagger.audio.generic.GenericTag;
import org.jaudiotagger.tag.FieldDataInvalidException;
import org.jaudiotagger.tag.FieldKey;
import org.jaudiotagger.tag.KeyNotFoundException;
import org.jaudiotagger.tag.TagField;

public class RealTag extends GenericTag {
   @Override
   public TagField createCompilationField(boolean var1) throws KeyNotFoundException, FieldDataInvalidException {
      return this.createField(FieldKey.IS_COMPILATION, String.valueOf(var1));
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("REAL ");
      var1.append(super.toString());
      return var1.toString();
   }
}
