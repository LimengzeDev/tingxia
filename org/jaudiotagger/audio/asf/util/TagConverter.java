package org.jaudiotagger.audio.asf.util;

import java.util.Iterator;
import org.jaudiotagger.audio.asf.data.AsfHeader;
import org.jaudiotagger.audio.asf.data.ContainerType;
import org.jaudiotagger.audio.asf.data.MetadataContainer;
import org.jaudiotagger.audio.asf.data.MetadataContainerFactory;
import org.jaudiotagger.audio.asf.data.MetadataDescriptor;
import org.jaudiotagger.tag.FieldKey;
import org.jaudiotagger.tag.Tag;
import org.jaudiotagger.tag.asf.AsfFieldKey;
import org.jaudiotagger.tag.asf.AsfTag;
import org.jaudiotagger.tag.asf.AsfTagBannerField;
import org.jaudiotagger.tag.asf.AsfTagCoverField;
import org.jaudiotagger.tag.asf.AsfTagField;
import org.jaudiotagger.tag.asf.AsfTagTextField;
import org.jaudiotagger.tag.reference.GenreTypes;

public final class TagConverter {
   static final boolean $assertionsDisabled = false;

   private TagConverter() {
   }

   public static void assignCommonTagValues(Tag var0, MetadataContainer var1) {
      if (!Utils.isBlank(var0.getFirst(FieldKey.ALBUM))) {
         MetadataDescriptor var2 = new MetadataDescriptor(var1.getContainerType(), AsfFieldKey.ALBUM.getFieldName(), 0);
         var2.setStringValue(var0.getFirst(FieldKey.ALBUM));
         var1.removeDescriptorsByName(var2.getName());
         var1.addDescriptor(var2);
      } else {
         var1.removeDescriptorsByName(AsfFieldKey.ALBUM.getFieldName());
      }

      if (!Utils.isBlank(var0.getFirst(FieldKey.TRACK))) {
         MetadataDescriptor var5 = new MetadataDescriptor(var1.getContainerType(), AsfFieldKey.TRACK.getFieldName(), 0);
         var5.setStringValue(var0.getFirst(FieldKey.TRACK));
         var1.removeDescriptorsByName(var5.getName());
         var1.addDescriptor(var5);
      } else {
         var1.removeDescriptorsByName(AsfFieldKey.TRACK.getFieldName());
      }

      if (!Utils.isBlank(var0.getFirst(FieldKey.YEAR))) {
         MetadataDescriptor var6 = new MetadataDescriptor(var1.getContainerType(), AsfFieldKey.YEAR.getFieldName(), 0);
         var6.setStringValue(var0.getFirst(FieldKey.YEAR));
         var1.removeDescriptorsByName(var6.getName());
         var1.addDescriptor(var6);
      } else {
         var1.removeDescriptorsByName(AsfFieldKey.YEAR.getFieldName());
      }

      if (!Utils.isBlank(var0.getFirst(FieldKey.GENRE))) {
         MetadataDescriptor var7 = new MetadataDescriptor(var1.getContainerType(), AsfFieldKey.GENRE.getFieldName(), 0);
         var7.setStringValue(var0.getFirst(FieldKey.GENRE));
         var1.removeDescriptorsByName(var7.getName());
         var1.addDescriptor(var7);
         Integer var8 = GenreTypes.getInstanceOf().getIdForName(var0.getFirst(FieldKey.GENRE));
         if (var8 != null) {
            MetadataDescriptor var3 = new MetadataDescriptor(var1.getContainerType(), AsfFieldKey.GENRE_ID.getFieldName(), 0);
            StringBuilder var4 = new StringBuilder();
            var4.append("(");
            var4.append(var8);
            var4.append(")");
            var3.setStringValue(var4.toString());
            var1.removeDescriptorsByName(var3.getName());
            var1.addDescriptor(var3);
         } else {
            var1.removeDescriptorsByName(AsfFieldKey.GENRE_ID.getFieldName());
         }
      } else {
         var1.removeDescriptorsByName(AsfFieldKey.GENRE.getFieldName());
         var1.removeDescriptorsByName(AsfFieldKey.GENRE_ID.getFieldName());
      }
   }

   public static AsfTag createTagOf(AsfHeader var0) {
      AsfTag var3 = new AsfTag(true);

      for (int var1 = 0; var1 < ContainerType.values().length; var1++) {
         MetadataContainer var2 = var0.findMetadataContainer(ContainerType.values()[var1]);
         if (var2 != null) {
            for (MetadataDescriptor var5 : var2.getDescriptors()) {
               if (var5.getType() == 1) {
                  if (var5.getName().equals(AsfFieldKey.COVER_ART.getFieldName())) {
                     var2 = new AsfTagCoverField(var5);
                  } else if (var5.getName().equals(AsfFieldKey.BANNER_IMAGE.getFieldName())) {
                     var2 = new AsfTagBannerField(var5);
                  } else {
                     var2 = new AsfTagField(var5);
                  }
               } else {
                  var2 = new AsfTagTextField(var5);
               }

               var3.addField(var2);
            }
         }
      }

      return var3;
   }

   public static MetadataContainer[] distributeMetadata(AsfTag var0) {
      Iterator var6 = var0.getAsfFields();
      MetadataContainer[] var4 = MetadataContainerFactory.getInstance().createContainers(ContainerType.getOrdered());

      while (var6.hasNext()) {
         AsfTagField var5 = (AsfTagField)var6.next();
         boolean var2 = false;
         int var1 = 0;

         while (!var2 && var1 < var4.length) {
            boolean var3 = var2;
            if (ContainerType.areInCorrectOrder(var4[var1].getContainerType(), AsfFieldKey.getAsfFieldKey(var5.getId()).getHighestContainer())) {
               var3 = var2;
               if (var4[var1].isAddSupported(var5.getDescriptor())) {
                  var4[var1].addDescriptor(var5.getDescriptor());
                  var3 = true;
               }
            }

            var1++;
            var2 = var3;
         }
      }

      return var4;
   }
}
