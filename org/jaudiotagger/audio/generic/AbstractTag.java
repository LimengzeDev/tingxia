package org.jaudiotagger.audio.generic;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import org.jaudiotagger.tag.FieldDataInvalidException;
import org.jaudiotagger.tag.FieldKey;
import org.jaudiotagger.tag.KeyNotFoundException;
import org.jaudiotagger.tag.Tag;
import org.jaudiotagger.tag.TagField;
import org.jaudiotagger.tag.TagTextField;
import org.jaudiotagger.tag.images.Artwork;

public abstract class AbstractTag implements Tag {
   protected int commonNumber = 0;
   protected Map<String, List<TagField>> fields = new LinkedHashMap<>();

   @Override
   public void addField(FieldKey var1, String var2) throws KeyNotFoundException, FieldDataInvalidException {
      this.addField(this.createField(var1, var2));
   }

   @Override
   public void addField(TagField var1) {
      if (var1 != null) {
         List var2 = this.fields.get(var1.getId());
         if (var2 == null) {
            ArrayList var3 = new ArrayList();
            var3.add(var1);
            this.fields.put(var1.getId(), var3);
            if (var1.isCommon()) {
               this.commonNumber++;
            }
         } else {
            var2.add(var1);
         }
      }
   }

   @Override
   public void addField(Artwork var1) throws FieldDataInvalidException {
      this.addField(this.createField(var1));
   }

   @Override
   public abstract TagField createField(FieldKey var1, String var2) throws KeyNotFoundException, FieldDataInvalidException;

   @Override
   public void deleteArtworkField() throws KeyNotFoundException {
      this.deleteField(FieldKey.COVER_ART);
   }

   @Override
   public void deleteField(String var1) {
      this.fields.remove(var1);
   }

   @Override
   public abstract void deleteField(FieldKey var1) throws KeyNotFoundException;

   public List<String> getAll(String var1) throws KeyNotFoundException {
      ArrayList var2 = new ArrayList();
      Iterator var3 = this.getFields(var1).iterator();

      while (var3.hasNext()) {
         var2.add(((TagField)var3.next()).toString());
      }

      return var2;
   }

   @Override
   public int getFieldCount() {
      Iterator var2 = this.getFields();
      int var1 = 0;

      while (var2.hasNext()) {
         var1++;
         var2.next();
      }

      return var1;
   }

   @Override
   public int getFieldCountIncludingSubValues() {
      return this.getFieldCount();
   }

   @Override
   public Iterator<TagField> getFields() {
      return new Iterator<TagField>(this, this.fields.entrySet().iterator()) {
         private Iterator<TagField> fieldsIt;
         final AbstractTag this$0;
         final Iterator val$it;

         {
            this.this$0 = var1;
            this.val$it = var2;
         }

         private void changeIt() {
            if (this.val$it.hasNext()) {
               this.fieldsIt = ((List)((Entry)this.val$it.next()).getValue()).iterator();
            }
         }

         @Override
         public boolean hasNext() {
            if (this.fieldsIt == null) {
               this.changeIt();
            }

            if (!this.val$it.hasNext()) {
               Iterator var2 = this.fieldsIt;
               if (var2 == null || !var2.hasNext()) {
                  return false;
               }
            }

            return true;
         }

         public TagField next() {
            if (!this.fieldsIt.hasNext()) {
               this.changeIt();
            }

            return this.fieldsIt.next();
         }

         @Override
         public void remove() {
            this.fieldsIt.remove();
         }
      };
   }

   @Override
   public List<TagField> getFields(String var1) {
      List var2 = this.fields.get(var1);
      Object var3 = var2;
      if (var2 == null) {
         var3 = new ArrayList();
      }

      return (List<TagField>)var3;
   }

   @Override
   public String getFirst(String var1) {
      List var2 = this.getFields(var1);
      if (var2.size() != 0) {
         var1 = ((TagField)var2.get(0)).toString();
      } else {
         var1 = "";
      }

      return var1;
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
      List var2 = this.getFields(var1);
      TagField var3;
      if (var2.size() != 0) {
         var3 = (TagField)var2.get(0);
      } else {
         var3 = null;
      }

      return var3;
   }

   @Override
   public abstract TagField getFirstField(FieldKey var1) throws KeyNotFoundException;

   public String getItem(String var1, int var2) {
      List var3 = this.getFields(var1);
      if (var3.size() > var2) {
         var1 = ((TagField)var3.get(var2)).toString();
      } else {
         var1 = "";
      }

      return var1;
   }

   @Override
   public boolean hasCommonFields() {
      boolean var1;
      if (this.commonNumber != 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Override
   public boolean hasField(String var1) {
      boolean var2;
      if (this.getFields(var1).size() != 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   @Override
   public boolean hasField(FieldKey var1) {
      return this.hasField(var1.name());
   }

   protected abstract boolean isAllowedEncoding(String var1);

   @Override
   public boolean isEmpty() {
      boolean var1;
      if (this.fields.size() == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Override
   public boolean setEncoding(String var1) {
      if (!this.isAllowedEncoding(var1)) {
         return false;
      } else {
         Iterator var3 = this.getFields();

         while (var3.hasNext()) {
            TagField var2 = (TagField)var3.next();
            if (var2 instanceof TagTextField) {
               ((TagTextField)var2).setEncoding(var1);
            }
         }

         return true;
      }
   }

   @Override
   public void setField(FieldKey var1, String var2) throws KeyNotFoundException, FieldDataInvalidException {
      this.setField(this.createField(var1, var2));
   }

   @Override
   public void setField(TagField var1) {
      if (var1 != null) {
         List var2 = this.fields.get(var1.getId());
         if (var2 != null) {
            var2.set(0, var1);
         } else {
            ArrayList var3 = new ArrayList();
            var3.add(var1);
            this.fields.put(var1.getId(), var3);
            if (var1.isCommon()) {
               this.commonNumber++;
            }
         }
      }
   }

   @Override
   public void setField(Artwork var1) throws FieldDataInvalidException {
      this.setField(this.createField(var1));
   }

   @Override
   public String toString() {
      StringBuffer var3 = new StringBuffer();
      var3.append("Tag content:\n");
      Iterator var1 = this.getFields();

      while (var1.hasNext()) {
         TagField var2 = (TagField)var1.next();
         var3.append("\t");
         var3.append(var2.getId());
         var3.append(":");
         var3.append(var2.toString());
         var3.append("\n");
      }

      return var3.toString().substring(0, var3.length() - 1);
   }
}
