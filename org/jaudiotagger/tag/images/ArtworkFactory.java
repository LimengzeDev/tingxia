package org.jaudiotagger.tag.images;

import java.io.File;
import java.io.IOException;
import org.jaudiotagger.audio.flac.metadatablock.MetadataBlockDataPicture;
import org.jaudiotagger.tag.TagOptionSingleton;

public class ArtworkFactory {
   public static Artwork createArtworkFromFile(File var0) throws IOException {
      return (Artwork)(!TagOptionSingleton.getInstance().isAndroid() ? StandardArtwork.createArtworkFromFile(var0) : AndroidArtwork.createArtworkFromFile(var0));
   }

   public static Artwork createArtworkFromMetadataBlockDataPicture(MetadataBlockDataPicture var0) {
      return (Artwork)(!TagOptionSingleton.getInstance().isAndroid()
         ? StandardArtwork.createArtworkFromMetadataBlockDataPicture(var0)
         : AndroidArtwork.createArtworkFromMetadataBlockDataPicture(var0));
   }

   public static Artwork createLinkedArtworkFromURL(String var0) throws IOException {
      return (Artwork)(!TagOptionSingleton.getInstance().isAndroid()
         ? StandardArtwork.createLinkedArtworkFromURL(var0)
         : AndroidArtwork.createLinkedArtworkFromURL(var0));
   }

   public static Artwork getNew() {
      return (Artwork)(!TagOptionSingleton.getInstance().isAndroid() ? new StandardArtwork() : new AndroidArtwork());
   }
}
