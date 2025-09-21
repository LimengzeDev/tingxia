package org.jaudiotagger.tag.images;

import java.io.File;
import java.io.IOException;
import org.jaudiotagger.audio.flac.metadatablock.MetadataBlockDataPicture;

public interface Artwork {
   byte[] getBinaryData();

   String getDescription();

   int getHeight();

   Object getImage() throws IOException;

   String getImageUrl();

   String getMimeType();

   int getPictureType();

   int getWidth();

   boolean isLinked();

   void setBinaryData(byte[] var1);

   void setDescription(String var1);

   void setFromFile(File var1) throws IOException;

   void setFromMetadataBlockDataPicture(MetadataBlockDataPicture var1);

   void setHeight(int var1);

   boolean setImageFromData();

   void setImageUrl(String var1);

   void setLinked(boolean var1);

   void setMimeType(String var1);

   void setPictureType(int var1);

   void setWidth(int var1);
}
