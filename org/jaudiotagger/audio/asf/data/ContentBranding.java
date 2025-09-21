package org.jaudiotagger.audio.asf.data;

import java.io.IOException;
import java.io.OutputStream;
import java.math.BigInteger;
import java.util.HashSet;
import java.util.Set;
import org.jaudiotagger.audio.asf.util.Utils;

public final class ContentBranding extends MetadataContainer {
   static final boolean $assertionsDisabled = false;
   public static final Set<String> ALLOWED;
   public static final String KEY_BANNER_IMAGE = "BANNER_IMAGE";
   public static final String KEY_BANNER_TYPE = "BANNER_IMAGE_TYPE";
   public static final String KEY_BANNER_URL = "BANNER_IMAGE_URL";
   public static final String KEY_COPYRIGHT_URL = "COPYRIGHT_URL";

   static {
      HashSet var0 = new HashSet();
      ALLOWED = var0;
      var0.add("BANNER_IMAGE");
      var0.add("BANNER_IMAGE_TYPE");
      var0.add("BANNER_IMAGE_URL");
      var0.add("COPYRIGHT_URL");
   }

   public ContentBranding() {
      this(0L, BigInteger.ZERO);
   }

   public ContentBranding(long var1, BigInteger var3) {
      super(ContainerType.CONTENT_BRANDING, var1, var3);
   }

   public String getBannerImageURL() {
      return this.getValueFor("BANNER_IMAGE_URL");
   }

   public String getCopyRightURL() {
      return this.getValueFor("COPYRIGHT_URL");
   }

   @Override
   public long getCurrentAsfChunkSize() {
      return (long)this.assertDescriptor("BANNER_IMAGE", 1).getRawDataSize()
         + 40L
         + (long)this.getBannerImageURL().length()
         + (long)this.getCopyRightURL().length();
   }

   public byte[] getImageData() {
      return this.assertDescriptor("BANNER_IMAGE", 1).getRawData();
   }

   public long getImageType() {
      if (!this.hasDescriptor("BANNER_IMAGE_TYPE")) {
         MetadataDescriptor var1 = new MetadataDescriptor(ContainerType.CONTENT_BRANDING, "BANNER_IMAGE_TYPE", 3);
         var1.setDWordValue(0L);
         this.addDescriptor(var1);
      }

      return this.assertDescriptor("BANNER_IMAGE_TYPE").getNumber();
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

   public void setBannerImageURL(String var1) {
      if (Utils.isBlank(var1)) {
         this.removeDescriptorsByName("BANNER_IMAGE_URL");
      } else {
         this.assertDescriptor("BANNER_IMAGE_URL").setStringValue(var1);
      }
   }

   public void setCopyRightURL(String var1) {
      if (Utils.isBlank(var1)) {
         this.removeDescriptorsByName("COPYRIGHT_URL");
      } else {
         this.assertDescriptor("COPYRIGHT_URL").setStringValue(var1);
      }
   }

   public void setImage(long var1, byte[] var3) {
      this.assertDescriptor("BANNER_IMAGE_TYPE", 3).setDWordValue(var1);
      this.assertDescriptor("BANNER_IMAGE", 1).setBinaryValue(var3);
   }

   @Override
   public long writeInto(OutputStream var1) throws IOException {
      long var2 = this.getCurrentAsfChunkSize();
      var1.write(this.getGuid().getBytes());
      Utils.writeUINT64(var2, var1);
      Utils.writeUINT32(this.getImageType(), var1);
      byte[] var4 = this.getImageData();
      Utils.writeUINT32((long)var4.length, var1);
      var1.write(var4);
      Utils.writeUINT32((long)this.getBannerImageURL().length(), var1);
      var1.write(this.getBannerImageURL().getBytes("ASCII"));
      Utils.writeUINT32((long)this.getCopyRightURL().length(), var1);
      var1.write(this.getCopyRightURL().getBytes("ASCII"));
      return var2;
   }
}
