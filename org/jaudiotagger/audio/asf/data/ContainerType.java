package org.jaudiotagger.audio.asf.data;

import java.math.BigInteger;
import java.util.Arrays;
import java.util.List;
import org.jaudiotagger.audio.asf.util.Utils;
import org.jaudiotagger.logging.ErrorMessage;

public enum ContainerType {
   CONTENT_BRANDING,
   CONTENT_DESCRIPTION,
   EXTENDED_CONTENT,
   METADATA_LIBRARY_OBJECT,
   METADATA_OBJECT;

   private static final ContainerType[] $VALUES;
   private final GUID containerGUID;
   private final boolean guidEnabled;
   private final boolean languageEnabled;
   private final BigInteger maximumDataLength;
   private final boolean multiValued;
   private final long perfMaxDataLen;
   private final boolean streamEnabled;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      ContainerType var1 = new ContainerType(GUID.GUID_CONTENT_BRANDING, 32, false, false, false, false);
      CONTENT_BRANDING = var1;
      ContainerType var2 = new ContainerType(GUID.GUID_CONTENTDESCRIPTION, 16, false, false, false, false);
      CONTENT_DESCRIPTION = var2;
      ContainerType var0 = new ContainerType(GUID.GUID_EXTENDED_CONTENT_DESCRIPTION, 16, false, false, false, false);
      EXTENDED_CONTENT = var0;
      ContainerType var4 = new ContainerType(GUID.GUID_METADATA_LIBRARY, 32, true, true, true, true);
      METADATA_LIBRARY_OBJECT = var4;
      ContainerType var3 = new ContainerType(GUID.GUID_METADATA, 16, false, true, false, true);
      METADATA_OBJECT = var3;
      $VALUES = new ContainerType[]{var1, var2, var0, var4, var3};
   }

   private ContainerType(GUID var3, int var4, boolean var5, boolean var6, boolean var7, boolean var8) {
      this.containerGUID = var3;
      BigInteger var9 = BigInteger.valueOf(2L).pow(var4).subtract(BigInteger.ONE);
      this.maximumDataLength = var9;
      if (var9.compareTo(BigInteger.valueOf(Long.MAX_VALUE)) <= 0) {
         this.perfMaxDataLen = var9.longValue();
      } else {
         this.perfMaxDataLen = -1L;
      }

      this.guidEnabled = var5;
      this.streamEnabled = var6;
      this.languageEnabled = var7;
      this.multiValued = var8;
   }

   public static boolean areInCorrectOrder(ContainerType var0, ContainerType var1) {
      List var3 = Arrays.asList(getOrdered());
      boolean var2;
      if (var3.indexOf(var0) <= var3.indexOf(var1)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public static ContainerType[] getOrdered() {
      return new ContainerType[]{CONTENT_DESCRIPTION, CONTENT_BRANDING, EXTENDED_CONTENT, METADATA_OBJECT, METADATA_LIBRARY_OBJECT};
   }

   public void assertConstraints(String var1, byte[] var2, int var3, int var4, int var5) {
      RuntimeException var6 = this.checkConstraints(var1, var2, var3, var4, var5);
      if (var6 != null) {
         throw var6;
      }
   }

   public RuntimeException checkConstraints(String var1, byte[] var2, int var3, int var4, int var5) {
      IllegalArgumentException var8;
      if (var1 == null || var2 == null) {
         var8 = new IllegalArgumentException("Arguments must not be null.");
      } else if (!Utils.isStringLengthValidNullSafe(var1)) {
         var8 = new IllegalArgumentException(ErrorMessage.WMA_LENGTH_OF_STRING_IS_TOO_LARGE.getMsg(var1.length()));
      } else {
         var8 = null;
      }

      IllegalArgumentException var6 = var8;
      if (var8 == null) {
         var6 = var8;
         if (!this.isWithinValueRange((long)var2.length)) {
            var6 = new IllegalArgumentException(
               ErrorMessage.WMA_LENGTH_OF_DATA_IS_TOO_LARGE.getMsg(var2.length, this.getMaximumDataLength(), this.getContainerGUID().getDescription())
            );
         }
      }

      String var7;
      var7 = "0";
      var9 = var6;
      label72:
      if (var6 == null) {
         if (var4 >= 0 && var4 <= 127) {
            var9 = var6;
            if (this.isStreamNumberEnabled()) {
               break label72;
            }

            var9 = var6;
            if (var4 == 0) {
               break label72;
            }
         }

         if (this.isStreamNumberEnabled()) {
            var1 = "0 to 127";
         } else {
            var1 = "0";
         }

         var9 = new IllegalArgumentException(ErrorMessage.WMA_INVALID_STREAM_REFERNCE.getMsg(var4, var1, this.getContainerGUID().getDescription()));
      }

      IllegalArgumentException var13 = var9;
      if (var9 == null) {
         var13 = var9;
         if (var3 == 6) {
            var13 = var9;
            if (!this.isGuidEnabled()) {
               var13 = new IllegalArgumentException(ErrorMessage.WMA_INVALID_GUID_USE.getMsg(this.getContainerGUID().getDescription()));
            }
         }
      }

      var11 = var13;
      label62:
      if (var13 == null) {
         if ((var5 == 0 || this.isLanguageEnabled()) && var5 >= 0) {
            var11 = var13;
            if (var5 < 127) {
               break label62;
            }
         }

         var1 = var7;
         if (this.isStreamNumberEnabled()) {
            var1 = "0 to 126";
         }

         var11 = new IllegalArgumentException(ErrorMessage.WMA_INVALID_LANGUAGE_USE.getMsg(var5, this.getContainerGUID().getDescription(), var1));
      }

      IllegalArgumentException var14 = var11;
      if (var11 == null) {
         var14 = var11;
         if (this == CONTENT_DESCRIPTION) {
            var14 = var11;
            if (var3 != 0) {
               var14 = new IllegalArgumentException(ErrorMessage.WMA_ONLY_STRING_IN_CD.getMsg());
            }
         }
      }

      return var14;
   }

   public GUID getContainerGUID() {
      return this.containerGUID;
   }

   public BigInteger getMaximumDataLength() {
      return this.maximumDataLength;
   }

   public boolean isGuidEnabled() {
      return this.guidEnabled;
   }

   public boolean isLanguageEnabled() {
      return this.languageEnabled;
   }

   public boolean isMultiValued() {
      return this.multiValued;
   }

   public boolean isStreamNumberEnabled() {
      return this.streamEnabled;
   }

   public boolean isWithinValueRange(long var1) {
      long var4 = this.perfMaxDataLen;
      boolean var3;
      if ((var4 == -1L || var4 >= var1) && var1 >= 0L) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }
}
