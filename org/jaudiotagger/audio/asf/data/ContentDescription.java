package org.jaudiotagger.audio.asf.data;

import java.io.IOException;
import java.io.OutputStream;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import org.jaudiotagger.audio.asf.util.Utils;

public final class ContentDescription extends MetadataContainer {
   public static final Set<String> ALLOWED = new HashSet<>(Arrays.asList("AUTHOR", "COPYRIGHT", "DESCRIPTION", "RATING", "TITLE"));
   public static final String KEY_AUTHOR = "AUTHOR";
   public static final String KEY_COPYRIGHT = "COPYRIGHT";
   public static final String KEY_DESCRIPTION = "DESCRIPTION";
   public static final String KEY_RATING = "RATING";
   public static final String KEY_TITLE = "TITLE";

   public ContentDescription() {
      this(0L, BigInteger.ZERO);
   }

   public ContentDescription(long var1, BigInteger var3) {
      super(ContainerType.CONTENT_DESCRIPTION, var1, var3);
   }

   public String getAuthor() {
      return this.getValueFor("AUTHOR");
   }

   public String getComment() {
      return this.getValueFor("DESCRIPTION");
   }

   public String getCopyRight() {
      return this.getValueFor("COPYRIGHT");
   }

   @Override
   public long getCurrentAsfChunkSize() {
      return (long)(this.getAuthor().length() * 2)
         + 44L
         + (long)(this.getComment().length() * 2)
         + (long)(this.getRating().length() * 2)
         + (long)(this.getTitle().length() * 2)
         + (long)(this.getCopyRight().length() * 2);
   }

   public String getRating() {
      return this.getValueFor("RATING");
   }

   public String getTitle() {
      return this.getValueFor("TITLE");
   }

   @Override
   public boolean isAddSupported(MetadataDescriptor var1) {
      boolean var2;
      if (ALLOWED.contains(var1.getName()) && super.isAddSupported(var1)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   @Override
   public String prettyPrint(String var1) {
      StringBuilder var2 = new StringBuilder(super.prettyPrint(var1));
      var2.append(var1);
      var2.append("  |->Title      : ");
      var2.append(this.getTitle());
      var2.append(Utils.LINE_SEPARATOR);
      var2.append(var1);
      var2.append("  |->Author     : ");
      var2.append(this.getAuthor());
      var2.append(Utils.LINE_SEPARATOR);
      var2.append(var1);
      var2.append("  |->Copyright  : ");
      var2.append(this.getCopyRight());
      var2.append(Utils.LINE_SEPARATOR);
      var2.append(var1);
      var2.append("  |->Description: ");
      var2.append(this.getComment());
      var2.append(Utils.LINE_SEPARATOR);
      var2.append(var1);
      var2.append("  |->Rating     :");
      var2.append(this.getRating());
      var2.append(Utils.LINE_SEPARATOR);
      return var2.toString();
   }

   public void setAuthor(String var1) throws IllegalArgumentException {
      this.setStringValue("AUTHOR", var1);
   }

   public void setComment(String var1) throws IllegalArgumentException {
      this.setStringValue("DESCRIPTION", var1);
   }

   public void setCopyright(String var1) throws IllegalArgumentException {
      this.setStringValue("COPYRIGHT", var1);
   }

   public void setRating(String var1) throws IllegalArgumentException {
      this.setStringValue("RATING", var1);
   }

   public void setTitle(String var1) throws IllegalArgumentException {
      this.setStringValue("TITLE", var1);
   }

   @Override
   public long writeInto(OutputStream var1) throws IOException {
      long var2 = this.getCurrentAsfChunkSize();
      var1.write(this.getGuid().getBytes());
      Utils.writeUINT64(this.getCurrentAsfChunkSize(), var1);
      Utils.writeUINT16(this.getTitle().length() * 2 + 2, var1);
      Utils.writeUINT16(this.getAuthor().length() * 2 + 2, var1);
      Utils.writeUINT16(this.getCopyRight().length() * 2 + 2, var1);
      Utils.writeUINT16(this.getComment().length() * 2 + 2, var1);
      Utils.writeUINT16(this.getRating().length() * 2 + 2, var1);
      var1.write(Utils.getBytes(this.getTitle(), AsfHeader.ASF_CHARSET));
      var1.write(AsfHeader.ZERO_TERM);
      var1.write(Utils.getBytes(this.getAuthor(), AsfHeader.ASF_CHARSET));
      var1.write(AsfHeader.ZERO_TERM);
      var1.write(Utils.getBytes(this.getCopyRight(), AsfHeader.ASF_CHARSET));
      var1.write(AsfHeader.ZERO_TERM);
      var1.write(Utils.getBytes(this.getComment(), AsfHeader.ASF_CHARSET));
      var1.write(AsfHeader.ZERO_TERM);
      var1.write(Utils.getBytes(this.getRating(), AsfHeader.ASF_CHARSET));
      var1.write(AsfHeader.ZERO_TERM);
      return var2;
   }
}
