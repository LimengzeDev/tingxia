package org.jaudiotagger.audio.asf.data;

import java.math.BigInteger;

public final class MetadataContainerFactory {
   static final boolean $assertionsDisabled = false;
   private static final MetadataContainerFactory INSTANCE = new MetadataContainerFactory();

   private MetadataContainerFactory() {
   }

   public static MetadataContainerFactory getInstance() {
      return INSTANCE;
   }

   public MetadataContainer createContainer(ContainerType var1) {
      return this.createContainer(var1, 0L, BigInteger.ZERO);
   }

   public MetadataContainer createContainer(ContainerType var1, long var2, BigInteger var4) {
      Object var5;
      if (var1 == ContainerType.CONTENT_DESCRIPTION) {
         var5 = new ContentDescription(var2, var4);
      } else if (var1 == ContainerType.CONTENT_BRANDING) {
         var5 = new ContentBranding(var2, var4);
      } else {
         var5 = new MetadataContainer(var1, var2, var4);
      }

      return (MetadataContainer)var5;
   }

   public MetadataContainer[] createContainers(ContainerType[] var1) {
      int var3 = var1.length;
      MetadataContainer[] var4 = new MetadataContainer[var3];

      for (int var2 = 0; var2 < var3; var2++) {
         var4[var2] = this.createContainer(var1[var2]);
      }

      return var4;
   }
}
