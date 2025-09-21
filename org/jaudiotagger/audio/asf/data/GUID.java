package org.jaudiotagger.audio.asf.data;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;
import org.jaudiotagger.audio.asf.util.Utils;

public final class GUID {
   static final boolean $assertionsDisabled = false;
   public static final GUID GUID_AUDIOSTREAM;
   public static final GUID GUID_AUDIO_ERROR_CONCEALEMENT_ABSENT;
   public static final GUID GUID_AUDIO_ERROR_CONCEALEMENT_INTERLEAVED = new GUID(
      new int[]{64, 164, 241, 73, 206, 78, 208, 17, 163, 172, 0, 160, 201, 3, 72, 246}, "Interleaved audio error concealment."
   );
   public static final GUID GUID_CONTENTDESCRIPTION;
   public static final GUID GUID_CONTENT_BRANDING;
   public static final GUID GUID_CONTENT_ENCRYPTION;
   public static final GUID GUID_ENCODING;
   public static final GUID GUID_EXTENDED_CONTENT_DESCRIPTION;
   public static final GUID GUID_FILE;
   public static final GUID GUID_HEADER;
   public static final GUID GUID_HEADER_EXTENSION;
   public static final GUID GUID_LANGUAGE_LIST;
   public static final int GUID_LENGTH = 16;
   public static final GUID GUID_METADATA;
   public static final GUID GUID_METADATA_LIBRARY;
   private static final Pattern GUID_PATTERN = Pattern.compile("[a-f0-9]{8}\\-[a-f0-9]{4}\\-[a-f0-9]{4}\\-[a-f0-9]{4}\\-[a-f0-9]{12}", 2);
   public static final GUID GUID_STREAM;
   public static final GUID GUID_STREAM_BITRATE_PROPERTIES;
   private static final Map<GUID, GUID> GUID_TO_CONFIGURED;
   public static final GUID GUID_UNSPECIFIED;
   public static final GUID GUID_VIDEOSTREAM;
   public static final GUID[] KNOWN_GUIDS;
   public static final GUID SCRIPT_COMMAND_OBJECT;
   private String description = "";
   private int[] guidData = null;
   private int hash;

   static {
      GUID var9 = new GUID(new int[]{64, 164, 241, 73, 206, 78, 208, 17, 163, 172, 0, 160, 201, 3, 72, 246}, "Audio error concealment absent.");
      GUID_AUDIO_ERROR_CONCEALEMENT_ABSENT = var9;
      GUID var8 = new GUID(new int[]{64, 158, 105, 248, 77, 91, 207, 17, 168, 253, 0, 128, 95, 92, 68, 43}, " Audio stream");
      GUID_AUDIOSTREAM = var8;
      GUID var3 = new GUID(new int[]{250, 179, 17, 34, 35, 189, 210, 17, 180, 183, 0, 160, 201, 85, 252, 110}, "Content Branding");
      GUID_CONTENT_BRANDING = var3;
      GUID var13 = new GUID(new int[]{251, 179, 17, 34, 35, 189, 210, 17, 180, 183, 0, 160, 201, 85, 252, 110}, "Content Encryption Object");
      GUID_CONTENT_ENCRYPTION = var13;
      GUID var17 = new GUID(new int[]{51, 38, 178, 117, 142, 102, 207, 17, 166, 217, 0, 170, 0, 98, 206, 108}, "Content Description");
      GUID_CONTENTDESCRIPTION = var17;
      GUID var16 = new GUID(new int[]{64, 82, 209, 134, 29, 49, 208, 17, 163, 164, 0, 160, 201, 3, 72, 246}, "Encoding description");
      GUID_ENCODING = var16;
      GUID var18 = new GUID(new int[]{64, 164, 208, 210, 7, 227, 210, 17, 151, 240, 0, 160, 201, 94, 168, 80}, "Extended Content Description");
      GUID_EXTENDED_CONTENT_DESCRIPTION = var18;
      GUID var19 = new GUID(new int[]{161, 220, 171, 140, 71, 169, 207, 17, 142, 228, 0, 192, 12, 32, 83, 101}, "File header");
      GUID_FILE = var19;
      GUID var15 = new GUID(new int[]{48, 38, 178, 117, 142, 102, 207, 17, 166, 217, 0, 170, 0, 98, 206, 108}, "Asf header");
      GUID_HEADER = var15;
      GUID var7 = new GUID(new int[]{181, 3, 191, 95, 46, 169, 207, 17, 142, 227, 0, 192, 12, 32, 83, 101}, "Header Extension");
      GUID_HEADER_EXTENSION = var7;
      GUID var4 = new GUID(new int[]{169, 70, 67, 124, 224, 239, 252, 75, 178, 41, 57, 62, 222, 65, 92, 133}, "Language List");
      GUID_LANGUAGE_LIST = var4;
      GUID var10 = new GUID(new int[]{234, 203, 248, 197, 175, 91, 119, 72, 132, 103, 170, 140, 68, 250, 76, 202}, "Metadata");
      GUID_METADATA = var10;
      GUID var12 = new GUID(new int[]{148, 28, 35, 68, 152, 148, 209, 73, 161, 65, 29, 19, 78, 69, 112, 84}, "Metadata Library");
      GUID_METADATA_LIBRARY = var12;
      GUID var11 = new GUID(new int[]{145, 7, 220, 183, 183, 169, 207, 17, 142, 230, 0, 192, 12, 32, 83, 101}, "Stream");
      GUID_STREAM = var11;
      GUID var5 = new GUID(new int[]{206, 117, 248, 123, 141, 70, 209, 17, 141, 130, 0, 96, 151, 201, 162, 178}, "Stream bitrate properties");
      GUID_STREAM_BITRATE_PROPERTIES = var5;
      GUID var20 = new GUID(new int[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, "Unspecified");
      GUID_UNSPECIFIED = var20;
      GUID var14 = new GUID(new int[]{192, 239, 25, 188, 77, 91, 207, 17, 168, 253, 0, 128, 95, 92, 68, 43}, "Video stream");
      GUID_VIDEOSTREAM = var14;
      GUID var6 = new GUID(new int[]{48, 26, 251, 30, 98, 11, 208, 17, 163, 155, 0, 160, 201, 3, 72, 246}, "Script Command Object");
      SCRIPT_COMMAND_OBJECT = var6;
      GUID[] var2 = new GUID[18];
      int var0 = 0;
      var2[0] = var9;
      var2[1] = var17;
      var2[2] = var8;
      var2[3] = var16;
      var2[4] = var19;
      var2[5] = var15;
      var2[6] = var11;
      var2[7] = var18;
      var2[8] = var14;
      var2[9] = var7;
      var2[10] = var5;
      var2[11] = var6;
      var2[12] = var13;
      var2[13] = var3;
      var2[14] = var20;
      var2[15] = var12;
      var2[16] = var10;
      var2[17] = var4;
      KNOWN_GUIDS = var2;
      GUID_TO_CONFIGURED = new HashMap<>(var2.length);

      for (int var1 = var2.length; var0 < var1; var0++) {
         var3 = var2[var0];
         GUID_TO_CONFIGURED.put(var3, var3);
      }
   }

   public GUID(String var1, String var2) {
      this(parseGUID(var1).getGUID());
      if (var2 != null) {
         this.description = var2;
      } else {
         throw new IllegalArgumentException("Argument must not be null.");
      }
   }

   public GUID(byte[] var1) {
      int[] var3 = new int[var1.length];

      for (int var2 = 0; var2 < var1.length; var2++) {
         var3[var2] = var1[var2] & 255;
      }

      this.setGUID(var3);
   }

   public GUID(int[] var1) {
      this.setGUID(var1);
   }

   public GUID(int[] var1, String var2) {
      this(var1);
      if (var2 != null) {
         this.description = var2;
      } else {
         throw new IllegalArgumentException("Argument must not be null.");
      }
   }

   public static boolean assertGUID(int[] var0) {
      boolean var1;
      if (var0 != null && var0.length == 16) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static GUID getConfigured(GUID var0) {
      return GUID_TO_CONFIGURED.get(var0);
   }

   public static String getGuidDescription(GUID var0) {
      if (var0 != null) {
         String var1;
         if (getConfigured(var0) != null) {
            var1 = getConfigured(var0).getDescription();
         } else {
            var1 = null;
         }

         return var1;
      } else {
         throw new IllegalArgumentException("Argument must not be null.");
      }
   }

   private String[] getHex(byte[] var1) {
      String[] var3 = new String[var1.length];
      StringBuilder var4 = new StringBuilder();

      for (int var2 = 0; var2 < var1.length; var2++) {
         var4.delete(0, var4.length());
         var4.append(Integer.toHexString(var1[var2] & 255));
         if (var4.length() == 1) {
            var4.insert(0, "0");
         }

         var3[var2] = var4.toString();
      }

      return var3;
   }

   public static GUID parseGUID(String var0) throws GUIDFormatException {
      if (var0 != null) {
         if (GUID_PATTERN.matcher(var0).matches()) {
            int[] var3 = new int[16];
            int var1 = 0;

            for (int var2 = 0; var1 < var0.length(); var1++) {
               if (var0.charAt(var1) != '-') {
                  var3[new int[]{3, 2, 1, 0, 5, 4, 7, 6, 8, 9, 10, 11, 12, 13, 14, 15}[var2]] = Integer.parseInt(var0.substring(var1, var1 + 2), 16);
                  var1++;
                  var2++;
               }
            }

            return new GUID(var3);
         } else {
            throw new GUIDFormatException("Invalid guidData format.");
         }
      } else {
         throw new GUIDFormatException("null");
      }
   }

   private void setGUID(int[] var1) {
      if (assertGUID(var1)) {
         int[] var2 = new int[16];
         this.guidData = var2;
         System.arraycopy(var1, 0, var2, 0, 16);
      } else {
         throw new IllegalArgumentException("The given guidData doesn't match the GUID specification.");
      }
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2;
      if (var1 instanceof GUID) {
         var1 = var1;
         var2 = Arrays.equals(this.getGUID(), var1.getGUID());
      } else {
         var2 = false;
      }

      return var2;
   }

   public byte[] getBytes() {
      int var2 = this.guidData.length;
      byte[] var3 = new byte[var2];

      for (int var1 = 0; var1 < var2; var1++) {
         var3[var1] = (byte)(this.guidData[var1] & 0xFF);
      }

      return var3;
   }

   public String getDescription() {
      return this.description;
   }

   public int[] getGUID() {
      int[] var1 = this.guidData;
      int[] var2 = new int[var1.length];
      System.arraycopy(var1, 0, var2, 0, var1.length);
      return var2;
   }

   @Override
   public int hashCode() {
      if (this.hash == -1) {
         int[] var4 = this.getGUID();
         int var3 = var4.length;
         int var1 = 0;

         int var2;
         for (var2 = 0; var1 < var3; var1++) {
            var2 = var2 * 31 + var4[var1];
         }

         this.hash = var2;
      }

      return this.hash;
   }

   public boolean isValid() {
      return assertGUID(this.getGUID());
   }

   public String prettyPrint() {
      StringBuilder var3 = new StringBuilder();
      String var2 = this.getDescription();
      String var1 = var2;
      if (Utils.isBlank(var2)) {
         var1 = getGuidDescription(this);
      }

      if (!Utils.isBlank(var1)) {
         var3.append("Description: ");
         var3.append(var1);
         var3.append(Utils.LINE_SEPARATOR);
         var3.append("   ");
      }

      var3.append(this.toString());
      return var3.toString();
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      String[] var2 = this.getHex(this.getBytes());
      var1.append(var2[3]);
      var1.append(var2[2]);
      var1.append(var2[1]);
      var1.append(var2[0]);
      var1.append('-');
      var1.append(var2[5]);
      var1.append(var2[4]);
      var1.append('-');
      var1.append(var2[7]);
      var1.append(var2[6]);
      var1.append('-');
      var1.append(var2[8]);
      var1.append(var2[9]);
      var1.append('-');
      var1.append(var2[10]);
      var1.append(var2[11]);
      var1.append(var2[12]);
      var1.append(var2[13]);
      var1.append(var2[14]);
      var1.append(var2[15]);
      return var1.toString();
   }
}
