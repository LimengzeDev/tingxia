package org.jaudiotagger.tag.id3.valuepair;

import java.util.HashMap;
import java.util.Map;

public class ImageFormats {
   public static final String MIME_TYPE_BMP = "image/bmp";
   public static final String MIME_TYPE_GIF = "image/gif";
   public static final String MIME_TYPE_JPEG = "image/jpeg";
   public static final String MIME_TYPE_JPG = "image/jpg";
   public static final String MIME_TYPE_PDF = "image/pdf";
   public static final String MIME_TYPE_PICT = "image/x-pict";
   public static final String MIME_TYPE_PNG = "image/png";
   public static final String MIME_TYPE_TIFF = "image/tiff";
   public static final String V22_BMP_FORMAT = "BMP";
   public static final String V22_GIF_FORMAT = "GIF";
   public static final String V22_JPG_FORMAT = "JPG";
   public static final String V22_PDF_FORMAT = "PDF";
   public static final String V22_PIC_FORMAT = "PIC";
   public static final String V22_PNG_FORMAT = "PNG";
   public static final String V22_TIF_FORMAT = "TIF";
   private static Map<String, String> imageFormatsToMimeType = new HashMap<>();
   private static Map<String, String> imageMimeTypeToFormat = new HashMap<>();

   static {
      imageFormatsToMimeType.put("JPG", "image/jpeg");
      imageFormatsToMimeType.put("PNG", "image/png");
      imageFormatsToMimeType.put("GIF", "image/gif");
      imageFormatsToMimeType.put("BMP", "image/bmp");
      imageFormatsToMimeType.put("TIF", "image/tiff");
      imageFormatsToMimeType.put("PDF", "image/pdf");
      imageFormatsToMimeType.put("PIC", "image/x-pict");

      for (String var0 : imageFormatsToMimeType.keySet()) {
         String var1 = imageFormatsToMimeType.get(var0);
         imageMimeTypeToFormat.put(var1, var0);
      }

      imageMimeTypeToFormat.put("image/jpg", "JPG");
   }

   public static boolean binaryDataIsBmpFormat(byte[] var0) {
      int var1 = var0.length;
      boolean var3 = false;
      if (var1 < 2) {
         return false;
      } else {
         boolean var2 = var3;
         if (66 == (var0[0] & 255)) {
            var2 = var3;
            if (77 == (var0[1] & 255)) {
               var2 = true;
            }
         }

         return var2;
      }
   }

   public static boolean binaryDataIsGifFormat(byte[] var0) {
      int var1 = var0.length;
      boolean var3 = false;
      if (var1 < 3) {
         return false;
      } else {
         boolean var2 = var3;
         if (71 == (var0[0] & 255)) {
            var2 = var3;
            if (73 == (var0[1] & 255)) {
               var2 = var3;
               if (70 == (var0[2] & 255)) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public static boolean binaryDataIsJpgFormat(byte[] var0) {
      int var1 = var0.length;
      boolean var3 = false;
      if (var1 < 4) {
         return false;
      } else {
         boolean var2 = var3;
         if (255 == (var0[0] & 255)) {
            var2 = var3;
            if (216 == (var0[1] & 255)) {
               var2 = var3;
               if (255 == (var0[2] & 255)) {
                  var2 = var3;
                  if (219 <= (var0[3] & 255)) {
                     var2 = true;
                  }
               }
            }
         }

         return var2;
      }
   }

   public static boolean binaryDataIsPdfFormat(byte[] var0) {
      int var1 = var0.length;
      boolean var3 = false;
      if (var1 < 4) {
         return false;
      } else {
         boolean var2 = var3;
         if (37 == (var0[0] & 255)) {
            var2 = var3;
            if (80 == (var0[1] & 255)) {
               var2 = var3;
               if (68 == (var0[2] & 255)) {
                  var2 = var3;
                  if (70 == (var0[3] & 255)) {
                     var2 = true;
                  }
               }
            }
         }

         return var2;
      }
   }

   public static boolean binaryDataIsPngFormat(byte[] var0) {
      int var1 = var0.length;
      boolean var3 = false;
      if (var1 < 4) {
         return false;
      } else {
         boolean var2 = var3;
         if (137 == (var0[0] & 255)) {
            var2 = var3;
            if (80 == (var0[1] & 255)) {
               var2 = var3;
               if (78 == (var0[2] & 255)) {
                  var2 = var3;
                  if (71 == (var0[3] & 255)) {
                     var2 = true;
                  }
               }
            }
         }

         return var2;
      }
   }

   public static boolean binaryDataIsTiffFormat(byte[] var0) {
      int var1 = var0.length;
      boolean var3 = false;
      if (var1 < 4) {
         return false;
      } else {
         if (73 != (var0[0] & 255) || 73 != (var0[1] & 255) || 42 != (var0[2] & 255) || (var0[3] & 255) != 0) {
            if (77 != (var0[0] & 255)) {
               return var3;
            }

            if (77 != (var0[1] & 255)) {
               return var3;
            }

            if ((var0[2] & 255) != 0) {
               return var3;
            }

            if (42 != (var0[3] & 255)) {
               return var3;
            }
         }

         return true;
      }
   }

   public static String getFormatForMimeType(String var0) {
      return imageMimeTypeToFormat.get(var0);
   }

   public static String getMimeTypeForBinarySignature(byte[] var0) {
      if (binaryDataIsPngFormat(var0)) {
         return "image/png";
      } else if (binaryDataIsJpgFormat(var0)) {
         return "image/jpeg";
      } else if (binaryDataIsGifFormat(var0)) {
         return "image/gif";
      } else if (binaryDataIsBmpFormat(var0)) {
         return "image/bmp";
      } else if (binaryDataIsPdfFormat(var0)) {
         return "image/pdf";
      } else {
         return binaryDataIsTiffFormat(var0) ? "image/tiff" : null;
      }
   }

   public static String getMimeTypeForFormat(String var0) {
      return imageFormatsToMimeType.get(var0);
   }

   public static boolean isPortableFormat(byte[] var0) {
      boolean var1;
      if (!binaryDataIsPngFormat(var0) && !binaryDataIsJpgFormat(var0) && !binaryDataIsGifFormat(var0)) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }
}
