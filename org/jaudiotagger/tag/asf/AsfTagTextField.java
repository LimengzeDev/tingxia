package org.jaudiotagger.tag.asf;

import org.jaudiotagger.audio.asf.data.AsfHeader;
import org.jaudiotagger.audio.asf.data.MetadataDescriptor;
import org.jaudiotagger.audio.asf.util.Utils;
import org.jaudiotagger.tag.TagTextField;

public class AsfTagTextField extends AsfTagField implements TagTextField {
   public AsfTagTextField(String var1, String var2) {
      super(var1);
      this.toWrap.setString(var2);
   }

   public AsfTagTextField(MetadataDescriptor var1) {
      super(var1);
      if (var1.getType() == 1) {
         throw new IllegalArgumentException("Cannot interpret binary as string.");
      }
   }

   public AsfTagTextField(AsfFieldKey var1, String var2) {
      super(var1);
      this.toWrap.setString(var2);
   }

   @Override
   public String getContent() {
      return this.getDescriptor().getString();
   }

   @Override
   public String getEncoding() {
      return AsfHeader.ASF_CHARSET.name();
   }

   @Override
   public boolean isEmpty() {
      return Utils.isBlank(this.getContent());
   }

   @Override
   public void setContent(String var1) {
      this.getDescriptor().setString(var1);
   }

   @Override
   public void setEncoding(String var1) {
      if (!AsfHeader.ASF_CHARSET.name().equals(var1)) {
         throw new IllegalArgumentException("Only UTF-16LE is possible with ASF.");
      }
   }
}
