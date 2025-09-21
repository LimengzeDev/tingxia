package org.jaudiotagger.tag;

import java.util.Iterator;
import java.util.List;
import org.jaudiotagger.tag.images.Artwork;

public interface Tag {
   void addField(FieldKey var1, String var2) throws KeyNotFoundException, FieldDataInvalidException;

   void addField(TagField var1) throws FieldDataInvalidException;

   void addField(Artwork var1) throws FieldDataInvalidException;

   TagField createCompilationField(boolean var1) throws KeyNotFoundException, FieldDataInvalidException;

   TagField createField(FieldKey var1, String var2) throws KeyNotFoundException, FieldDataInvalidException;

   TagField createField(Artwork var1) throws FieldDataInvalidException;

   void deleteArtworkField() throws KeyNotFoundException;

   void deleteField(String var1) throws KeyNotFoundException;

   void deleteField(FieldKey var1) throws KeyNotFoundException;

   List<String> getAll(FieldKey var1) throws KeyNotFoundException;

   List<Artwork> getArtworkList();

   int getFieldCount();

   int getFieldCountIncludingSubValues();

   Iterator<TagField> getFields();

   List<TagField> getFields(String var1);

   List<TagField> getFields(FieldKey var1) throws KeyNotFoundException;

   String getFirst(String var1);

   String getFirst(FieldKey var1) throws KeyNotFoundException;

   Artwork getFirstArtwork();

   TagField getFirstField(String var1);

   TagField getFirstField(FieldKey var1);

   String getValue(FieldKey var1, int var2);

   boolean hasCommonFields();

   boolean hasField(String var1);

   boolean hasField(FieldKey var1);

   boolean isEmpty();

   boolean setEncoding(String var1) throws FieldDataInvalidException;

   void setField(FieldKey var1, String var2) throws KeyNotFoundException, FieldDataInvalidException;

   void setField(TagField var1) throws FieldDataInvalidException;

   void setField(Artwork var1) throws FieldDataInvalidException;

   @Override
   String toString();
}
