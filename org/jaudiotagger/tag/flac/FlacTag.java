package org.jaudiotagger.tag.flac;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jaudiotagger.audio.flac.metadatablock.MetadataBlockDataPicture;
import org.jaudiotagger.audio.generic.Utils;
import org.jaudiotagger.logging.ErrorMessage;
import org.jaudiotagger.tag.FieldDataInvalidException;
import org.jaudiotagger.tag.FieldKey;
import org.jaudiotagger.tag.KeyNotFoundException;
import org.jaudiotagger.tag.Tag;
import org.jaudiotagger.tag.TagField;
import org.jaudiotagger.tag.images.Artwork;
import org.jaudiotagger.tag.images.ArtworkFactory;
import org.jaudiotagger.tag.reference.PictureTypes;
import org.jaudiotagger.tag.vorbiscomment.VorbisCommentFieldKey;
import org.jaudiotagger.tag.vorbiscomment.VorbisCommentTag;

public class FlacTag implements Tag {
   private List<MetadataBlockDataPicture> images;
   private VorbisCommentTag tag = null;

   public FlacTag() {
      this(VorbisCommentTag.createNewTag(), new ArrayList<>());
   }

   public FlacTag(VorbisCommentTag var1, List<MetadataBlockDataPicture> var2) {
      this.images = new ArrayList<>();
      this.tag = var1;
      this.images = var2;
   }

   public void addField(String var1, String var2) throws KeyNotFoundException, FieldDataInvalidException {
      this.addField(this.createField(var1, var2));
   }

   @Override
   public void addField(FieldKey var1, String var2) throws KeyNotFoundException, FieldDataInvalidException {
      this.addField(this.createField(var1, var2));
   }

   @Override
   public void addField(TagField var1) throws FieldDataInvalidException {
      if (var1 instanceof MetadataBlockDataPicture) {
         this.images.add((MetadataBlockDataPicture)var1);
      } else {
         this.tag.addField(var1);
      }
   }

   @Override
   public void addField(Artwork var1) throws FieldDataInvalidException {
      this.addField(this.createField(var1));
   }

   public TagField createArtworkField(byte[] var1, int var2, String var3, String var4, int var5, int var6, int var7, int var8) throws FieldDataInvalidException {
      if (var1 != null) {
         return new MetadataBlockDataPicture(var1, var2, var3, var4, var5, var6, var7, var8);
      } else {
         throw new FieldDataInvalidException("ImageData cannot be null");
      }
   }

   @Override
   public TagField createCompilationField(boolean var1) throws KeyNotFoundException, FieldDataInvalidException {
      return this.tag.createCompilationField(var1);
   }

   public TagField createField(String var1, String var2) {
      if (!var1.equals(VorbisCommentFieldKey.COVERART.getFieldName())) {
         return this.tag.createField(var1, var2);
      } else {
         throw new UnsupportedOperationException(ErrorMessage.ARTWORK_CANNOT_BE_CREATED_WITH_THIS_METHOD.getMsg());
      }
   }

   @Override
   public TagField createField(FieldKey var1, String var2) throws KeyNotFoundException, FieldDataInvalidException {
      if (!var1.equals(FieldKey.COVER_ART)) {
         return this.tag.createField(var1, var2);
      } else {
         throw new UnsupportedOperationException(ErrorMessage.ARTWORK_CANNOT_BE_CREATED_WITH_THIS_METHOD.getMsg());
      }
   }

   @Override
   public TagField createField(Artwork var1) throws FieldDataInvalidException {
      if (var1.isLinked()) {
         return new MetadataBlockDataPicture(Utils.getDefaultBytes(var1.getImageUrl(), "ISO-8859-1"), var1.getPictureType(), "-->", "", 0, 0, 0, 0);
      } else if (var1.setImageFromData()) {
         return new MetadataBlockDataPicture(
            var1.getBinaryData(), var1.getPictureType(), var1.getMimeType(), var1.getDescription(), var1.getWidth(), var1.getHeight(), 0, 0
         );
      } else {
         throw new FieldDataInvalidException("Unable to createField buffered image from the image");
      }
   }

   public TagField createField(VorbisCommentFieldKey var1, String var2) throws KeyNotFoundException, FieldDataInvalidException {
      if (!var1.equals(VorbisCommentFieldKey.COVERART)) {
         return this.tag.createField(var1, var2);
      } else {
         throw new UnsupportedOperationException(ErrorMessage.ARTWORK_CANNOT_BE_CREATED_WITH_THIS_METHOD.getMsg());
      }
   }

   public TagField createLinkedArtworkField(String var1) {
      return new MetadataBlockDataPicture(Utils.getDefaultBytes(var1, "ISO-8859-1"), PictureTypes.DEFAULT_ID, "-->", "", 0, 0, 0, 0);
   }

   @Override
   public void deleteArtworkField() throws KeyNotFoundException {
      this.deleteField(FieldKey.COVER_ART);
   }

   @Override
   public void deleteField(String var1) throws KeyNotFoundException {
      if (var1.equals(FieldKey.COVER_ART.name())) {
         this.images.clear();
      } else {
         this.tag.deleteField(var1);
      }
   }

   @Override
   public void deleteField(FieldKey var1) throws KeyNotFoundException {
      if (var1.equals(FieldKey.COVER_ART)) {
         this.images.clear();
      } else {
         this.tag.deleteField(var1);
      }
   }

   @Override
   public List<String> getAll(FieldKey var1) throws KeyNotFoundException {
      if (var1 != FieldKey.COVER_ART) {
         return this.tag.getAll(var1);
      } else {
         throw new UnsupportedOperationException(ErrorMessage.ARTWORK_CANNOT_BE_CREATED_WITH_THIS_METHOD.getMsg());
      }
   }

   @Override
   public List<Artwork> getArtworkList() {
      ArrayList var2 = new ArrayList(this.images.size());
      Iterator var1 = this.images.iterator();

      while (var1.hasNext()) {
         var2.add(ArtworkFactory.createArtworkFromMetadataBlockDataPicture((MetadataBlockDataPicture)var1.next()));
      }

      return var2;
   }

   @Override
   public int getFieldCount() {
      return this.tag.getFieldCount() + this.images.size();
   }

   @Override
   public int getFieldCountIncludingSubValues() {
      return this.getFieldCount();
   }

   @Override
   public Iterator<TagField> getFields() {
      return this.tag.getFields();
   }

   @Override
   public List<TagField> getFields(String var1) {
      if (!var1.equals(FieldKey.COVER_ART.name())) {
         return this.tag.getFields(var1);
      } else {
         ArrayList var3 = new ArrayList();
         Iterator var2 = this.images.iterator();

         while (var2.hasNext()) {
            var3.add((MetadataBlockDataPicture)var2.next());
         }

         return var3;
      }
   }

   @Override
   public List<TagField> getFields(FieldKey var1) throws KeyNotFoundException {
      if (!var1.equals(FieldKey.COVER_ART)) {
         return this.tag.getFields(var1);
      } else {
         ArrayList var2 = new ArrayList();
         Iterator var3 = this.images.iterator();

         while (var3.hasNext()) {
            var2.add((MetadataBlockDataPicture)var3.next());
         }

         return var2;
      }
   }

   @Override
   public String getFirst(String var1) {
      if (!var1.equals(FieldKey.COVER_ART.name())) {
         return this.tag.getFirst(var1);
      } else {
         throw new UnsupportedOperationException(ErrorMessage.ARTWORK_CANNOT_BE_CREATED_WITH_THIS_METHOD.getMsg());
      }
   }

   @Override
   public String getFirst(FieldKey var1) throws KeyNotFoundException {
      return this.getValue(var1, 0);
   }

   @Override
   public Artwork getFirstArtwork() {
      List var1 = this.getArtworkList();
      return var1.size() > 0 ? (Artwork)var1.get(0) : null;
   }

   @Override
   public TagField getFirstField(String var1) {
      if (var1.equals(FieldKey.COVER_ART.name())) {
         return this.images.size() > 0 ? this.images.get(0) : null;
      } else {
         return this.tag.getFirstField(var1);
      }
   }

   @Override
   public TagField getFirstField(FieldKey var1) throws KeyNotFoundException {
      if (var1 != null) {
         return var1 == FieldKey.COVER_ART ? this.getFirstField(FieldKey.COVER_ART.name()) : this.tag.getFirstField(var1);
      } else {
         throw new KeyNotFoundException();
      }
   }

   public List<MetadataBlockDataPicture> getImages() {
      return this.images;
   }

   @Override
   public String getValue(FieldKey var1, int var2) throws KeyNotFoundException {
      if (!var1.equals(FieldKey.COVER_ART)) {
         return this.tag.getValue(var1, var2);
      } else {
         throw new UnsupportedOperationException(ErrorMessage.ARTWORK_CANNOT_BE_RETRIEVED_WITH_THIS_METHOD.getMsg());
      }
   }

   public VorbisCommentTag getVorbisCommentTag() {
      return this.tag;
   }

   @Override
   public boolean hasCommonFields() {
      return this.tag.hasCommonFields();
   }

   @Override
   public boolean hasField(String var1) {
      if (var1.equals(FieldKey.COVER_ART.name())) {
         boolean var2;
         if (this.images.size() > 0) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      } else {
         return this.tag.hasField(var1);
      }
   }

   @Override
   public boolean hasField(FieldKey var1) {
      if (var1 == FieldKey.COVER_ART) {
         boolean var2;
         if (this.images.size() > 0) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      } else {
         return this.tag.hasField(var1);
      }
   }

   public boolean hasField(VorbisCommentFieldKey var1) {
      return this.tag.hasField(var1);
   }

   @Override
   public boolean isEmpty() {
      VorbisCommentTag var2 = this.tag;
      boolean var1;
      if ((var2 == null || var2.isEmpty()) && this.images.size() == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Override
   public boolean setEncoding(String var1) throws FieldDataInvalidException {
      return this.tag.setEncoding(var1);
   }

   public void setField(String var1, String var2) throws KeyNotFoundException, FieldDataInvalidException {
      this.setField(this.createField(var1, var2));
   }

   @Override
   public void setField(FieldKey var1, String var2) throws KeyNotFoundException, FieldDataInvalidException {
      this.setField(this.createField(var1, var2));
   }

   @Override
   public void setField(TagField var1) throws FieldDataInvalidException {
      if (var1 instanceof MetadataBlockDataPicture) {
         if (this.images.size() == 0) {
            this.images.add(0, (MetadataBlockDataPicture)var1);
         } else {
            this.images.set(0, (MetadataBlockDataPicture)var1);
         }
      } else {
         this.tag.setField(var1);
      }
   }

   @Override
   public void setField(Artwork var1) throws FieldDataInvalidException {
      this.setField(this.createField(var1));
   }
}
