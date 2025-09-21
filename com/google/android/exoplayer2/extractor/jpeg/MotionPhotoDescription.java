package com.google.android.exoplayer2.extractor.jpeg;

import com.google.android.exoplayer2.metadata.mp4.MotionPhotoMetadata;
import java.util.List;

final class MotionPhotoDescription {
   public final List<MotionPhotoDescription.ContainerItem> items;
   public final long photoPresentationTimestampUs;

   public MotionPhotoDescription(long var1, List<MotionPhotoDescription.ContainerItem> var3) {
      this.photoPresentationTimestampUs = var1;
      this.items = var3;
   }

   public MotionPhotoMetadata getMotionPhotoMetadata(long var1) {
      if (this.items.size() < 2) {
         return null;
      } else {
         int var4 = this.items.size() - 1;
         long var9 = -1L;
         long var7 = -1L;
         long var13 = var7;
         boolean var3 = false;
         long var11 = var7;

         for (long var18 = var1; var4 >= 0; var4--) {
            MotionPhotoDescription.ContainerItem var17 = this.items.get(var4);
            var3 |= "video/mp4".equals(var17.mime);
            long var5;
            if (var4 == 0) {
               var5 = var18 - var17.padding;
               var18 = 0L;
            } else {
               long var15 = var18 - var17.length;
               var5 = var18;
               var18 = var15;
            }

            if (var3 && var18 != var5) {
               var13 = var5 - var18;
               var11 = var18;
               var3 = false;
            }

            if (var4 == 0) {
               var9 = var18;
               var7 = var5;
            }
         }

         return var11 != -1L && var13 != -1L && var9 != -1L && var7 != -1L
            ? new MotionPhotoMetadata(var9, var7, this.photoPresentationTimestampUs, var11, var13)
            : null;
      }
   }

   public static final class ContainerItem {
      public final long length;
      public final String mime;
      public final long padding;
      public final String semantic;

      public ContainerItem(String var1, String var2, long var3, long var5) {
         this.mime = var1;
         this.semantic = var2;
         this.length = var3;
         this.padding = var5;
      }
   }
}
