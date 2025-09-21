package org.jaudiotagger.tag.asf;

import org.jaudiotagger.audio.asf.data.MetadataDescriptor;
import org.jaudiotagger.tag.TagField;

public class AsfTagField implements TagField, Cloneable {
   static final boolean $assertionsDisabled = false;
   protected MetadataDescriptor toWrap;

   public AsfTagField(String var1) {
      this.toWrap = new MetadataDescriptor(AsfFieldKey.getAsfFieldKey(var1).getHighestContainer(), var1, 0);
   }

   public AsfTagField(MetadataDescriptor var1) {
      this.toWrap = var1.createCopy();
   }

   public AsfTagField(AsfFieldKey var1) {
      this.toWrap = new MetadataDescriptor(var1.getHighestContainer(), var1.getFieldName(), 0);
   }

   @Override
   public Object clone() throws CloneNotSupportedException {
      return super.clone();
   }

   @Override
   public void copyContent(TagField var1) {
      throw new UnsupportedOperationException("Not implemented yet.");
   }

   public MetadataDescriptor getDescriptor() {
      return this.toWrap;
   }

   @Override
   public String getId() {
      return this.toWrap.getName();
   }

   @Override
   public byte[] getRawContent() {
      return this.toWrap.getRawData();
   }

   @Override
   public void isBinary(boolean var1) {
      if (!var1 && this.isBinary()) {
         throw new UnsupportedOperationException("No conversion supported.");
      } else {
         MetadataDescriptor var2 = this.toWrap;
         var2.setBinaryValue(var2.getRawData());
      }
   }

   @Override
   public boolean isBinary() {
      int var1 = this.toWrap.getType();
      boolean var2 = true;
      if (var1 != 1) {
         var2 = false;
      }

      return var2;
   }

   @Override
   public boolean isCommon() {
      return AsfTag.COMMON_FIELDS.contains(AsfFieldKey.getAsfFieldKey(this.getId()));
   }

   @Override
   public boolean isEmpty() {
      return this.toWrap.isEmpty();
   }

   @Override
   public String toString() {
      return this.toWrap.getString();
   }
}
