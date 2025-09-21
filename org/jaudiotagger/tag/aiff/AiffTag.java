package org.jaudiotagger.tag.aiff;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jaudiotagger.tag.FieldDataInvalidException;
import org.jaudiotagger.tag.FieldKey;
import org.jaudiotagger.tag.KeyNotFoundException;
import org.jaudiotagger.tag.Tag;
import org.jaudiotagger.tag.TagField;
import org.jaudiotagger.tag.id3.AbstractID3v2Tag;
import org.jaudiotagger.tag.images.Artwork;

public class AiffTag implements Tag {
   private AbstractID3v2Tag id3Tag;

   public AiffTag() {
   }

   public AiffTag(AbstractID3v2Tag var1) {
      this.id3Tag = var1;
   }

   @Override
   public void addField(FieldKey var1, String var2) throws KeyNotFoundException, FieldDataInvalidException {
      this.addField(this.createField(var1, var2));
   }

   @Override
   public void addField(TagField var1) throws FieldDataInvalidException {
      this.id3Tag.addField(var1);
   }

   @Override
   public void addField(Artwork var1) throws FieldDataInvalidException {
      throw new FieldDataInvalidException("Not supported");
   }

   @Override
   public TagField createCompilationField(boolean var1) throws KeyNotFoundException, FieldDataInvalidException {
      return this.createField(FieldKey.IS_COMPILATION, String.valueOf(var1));
   }

   @Override
   public TagField createField(FieldKey var1, String var2) throws KeyNotFoundException, FieldDataInvalidException {
      return this.id3Tag.createField(var1, var2);
   }

   @Override
   public TagField createField(Artwork var1) throws FieldDataInvalidException {
      throw new FieldDataInvalidException("Not supported");
   }

   @Override
   public void deleteArtworkField() throws KeyNotFoundException {
   }

   @Override
   public void deleteField(String var1) throws KeyNotFoundException {
      this.id3Tag.deleteField(var1);
   }

   @Override
   public void deleteField(FieldKey var1) throws KeyNotFoundException {
      this.id3Tag.deleteField(var1);
   }

   @Override
   public List<String> getAll(FieldKey var1) throws KeyNotFoundException {
      return this.id3Tag.getAll(var1);
   }

   @Override
   public List<Artwork> getArtworkList() {
      return new ArrayList<>();
   }

   @Override
   public int getFieldCount() {
      return this.id3Tag.getFieldCount();
   }

   @Override
   public int getFieldCountIncludingSubValues() {
      return this.getFieldCount();
   }

   @Override
   public Iterator<TagField> getFields() {
      return this.id3Tag.getFields();
   }

   @Override
   public List<TagField> getFields(String var1) {
      return this.id3Tag.getFields(var1);
   }

   @Override
   public List<TagField> getFields(FieldKey var1) throws KeyNotFoundException {
      return this.id3Tag.getFields(var1);
   }

   @Override
   public String getFirst(String var1) {
      return this.id3Tag.getFirst(var1);
   }

   @Override
   public String getFirst(FieldKey var1) throws KeyNotFoundException {
      return this.getValue(var1, 0);
   }

   @Override
   public Artwork getFirstArtwork() {
      return null;
   }

   @Override
   public TagField getFirstField(String var1) {
      return this.id3Tag.getFirstField(var1);
   }

   @Override
   public TagField getFirstField(FieldKey var1) throws KeyNotFoundException {
      if (var1 != null) {
         return this.id3Tag.getFirstField(var1);
      } else {
         throw new KeyNotFoundException();
      }
   }

   public AbstractID3v2Tag getID3Tag() {
      return this.id3Tag;
   }

   @Override
   public String getValue(FieldKey var1, int var2) throws KeyNotFoundException {
      return this.id3Tag.getValue(var1, var2);
   }

   @Override
   public boolean hasCommonFields() {
      return this.id3Tag.hasCommonFields();
   }

   @Override
   public boolean hasField(String var1) {
      return this.id3Tag.hasField(var1);
   }

   @Override
   public boolean hasField(FieldKey var1) {
      return this.id3Tag.hasField(var1);
   }

   @Override
   public boolean isEmpty() {
      AbstractID3v2Tag var2 = this.id3Tag;
      boolean var1;
      if (var2 != null && !var2.isEmpty()) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   @Override
   public boolean setEncoding(String var1) throws FieldDataInvalidException {
      return this.id3Tag.setEncoding(var1);
   }

   @Override
   public void setField(FieldKey var1, String var2) throws KeyNotFoundException, FieldDataInvalidException {
      this.setField(this.createField(var1, var2));
   }

   @Override
   public void setField(TagField var1) throws FieldDataInvalidException {
      this.id3Tag.setField(var1);
   }

   @Override
   public void setField(Artwork var1) throws FieldDataInvalidException {
      throw new FieldDataInvalidException("Not supported");
   }

   public void setID3Tag(AbstractID3v2Tag var1) {
      this.id3Tag = var1;
   }
}
