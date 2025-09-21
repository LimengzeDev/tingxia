package org.jaudiotagger.tag.id3;

import java.io.UnsupportedEncodingException;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import org.jaudiotagger.tag.TagField;
import org.jaudiotagger.tag.TagTextField;
import org.jaudiotagger.tag.id3.valuepair.TextEncoding;

public class AggregatedFrame implements TagTextField {
   protected Set<AbstractID3v2Frame> frames = new LinkedHashSet<>();

   public void addFrame(AbstractID3v2Frame var1) {
      this.frames.add(var1);
   }

   @Override
   public void copyContent(TagField var1) {
   }

   @Override
   public String getContent() {
      StringBuilder var1 = new StringBuilder();
      Iterator var2 = this.frames.iterator();

      while (var2.hasNext()) {
         var1.append(((AbstractID3v2Frame)var2.next()).getContent());
      }

      return var1.toString();
   }

   @Override
   public String getEncoding() {
      return TextEncoding.getInstanceOf().getValueForId(this.frames.iterator().next().getBody().getTextEncoding());
   }

   public Set<AbstractID3v2Frame> getFrames() {
      return this.frames;
   }

   @Override
   public String getId() {
      StringBuilder var1 = new StringBuilder();
      Iterator var2 = this.frames.iterator();

      while (var2.hasNext()) {
         var1.append(((AbstractID3v2Frame)var2.next()).getId());
      }

      return var1.toString();
   }

   @Override
   public byte[] getRawContent() throws UnsupportedEncodingException {
      throw new UnsupportedEncodingException();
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
      return false;
   }

   @Override
   public void setContent(String var1) {
   }

   @Override
   public void setEncoding(String var1) {
   }
}
