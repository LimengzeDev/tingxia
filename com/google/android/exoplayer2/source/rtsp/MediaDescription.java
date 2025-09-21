package com.google.android.exoplayer2.source.rtsp;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableMap;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.HashMap;

final class MediaDescription {
   public static final String MEDIA_TYPE_AUDIO = "audio";
   public static final String MEDIA_TYPE_VIDEO = "video";
   public static final String RTP_AVP_PROFILE = "RTP/AVP";
   public final ImmutableMap<String, String> attributes;
   public final int bitrate;
   public final String connection;
   public final String key;
   public final String mediaTitle;
   public final String mediaType;
   public final int payloadType;
   public final int port;
   public final MediaDescription.RtpMapAttribute rtpMapAttribute;
   public final String transportProtocol;

   private MediaDescription(MediaDescription.Builder var1, ImmutableMap<String, String> var2, MediaDescription.RtpMapAttribute var3) {
      this.mediaType = var1.mediaType;
      this.port = var1.port;
      this.transportProtocol = var1.transportProtocol;
      this.payloadType = var1.payloadType;
      this.mediaTitle = var1.mediaTitle;
      this.connection = var1.connection;
      this.bitrate = var1.bitrate;
      this.key = var1.key;
      this.attributes = var2;
      this.rtpMapAttribute = var3;
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         var1 = var1;
         if (!this.mediaType.equals(var1.mediaType)
            || this.port != var1.port
            || !this.transportProtocol.equals(var1.transportProtocol)
            || this.payloadType != var1.payloadType
            || this.bitrate != var1.bitrate
            || !this.attributes.equals(var1.attributes)
            || !this.rtpMapAttribute.equals(var1.rtpMapAttribute)
            || !Util.areEqual(this.mediaTitle, var1.mediaTitle)
            || !Util.areEqual(this.connection, var1.connection)
            || !Util.areEqual(this.key, var1.key)) {
            var2 = false;
         }

         return var2;
      } else {
         return false;
      }
   }

   public ImmutableMap<String, String> getFmtpParametersAsMap() {
      String var4 = (String)this.attributes.get("fmtp");
      if (var4 == null) {
         return ImmutableMap.of();
      } else {
         String[] var5 = Util.splitAtFirst(var4, " ");
         boolean var3;
         if (var5.length == 2) {
            var3 = true;
         } else {
            var3 = false;
         }

         Assertions.checkArgument(var3, var4);
         var5 = var5[1].split(";\\s?", 0);
         com.google.common.collect.ImmutableMap.Builder var7 = new com.google.common.collect.ImmutableMap.Builder();
         int var2 = var5.length;

         for (int var1 = 0; var1 < var2; var1++) {
            String[] var6 = Util.splitAtFirst(var5[var1], "=");
            var7.put(var6[0], var6[1]);
         }

         return var7.buildOrThrow();
      }
   }

   @Override
   public int hashCode() {
      int var10 = this.mediaType.hashCode();
      int var6 = this.port;
      int var4 = this.transportProtocol.hashCode();
      int var8 = this.payloadType;
      int var9 = this.bitrate;
      int var5 = this.attributes.hashCode();
      int var7 = this.rtpMapAttribute.hashCode();
      String var11 = this.mediaTitle;
      int var3 = 0;
      int var1;
      if (var11 == null) {
         var1 = 0;
      } else {
         var1 = var11.hashCode();
      }

      var11 = this.connection;
      int var2;
      if (var11 == null) {
         var2 = 0;
      } else {
         var2 = var11.hashCode();
      }

      var11 = this.key;
      if (var11 != null) {
         var3 = var11.hashCode();
      }

      return (((((((((217 + var10) * 31 + var6) * 31 + var4) * 31 + var8) * 31 + var9) * 31 + var5) * 31 + var7) * 31 + var1) * 31 + var2) * 31 + var3;
   }

   public static final class Builder {
      private final HashMap<String, String> attributes;
      private int bitrate;
      private String connection;
      private String key;
      private String mediaTitle;
      private final String mediaType;
      private final int payloadType;
      private final int port;
      private final String transportProtocol;

      public Builder(String var1, int var2, String var3, int var4) {
         this.mediaType = var1;
         this.port = var2;
         this.transportProtocol = var3;
         this.payloadType = var4;
         this.attributes = new HashMap<>();
         this.bitrate = -1;
      }

      public MediaDescription.Builder addAttribute(String var1, String var2) {
         this.attributes.put(var1, var2);
         return this;
      }

      public MediaDescription build() {
         try {
            Assertions.checkState(this.attributes.containsKey("rtpmap"));
            MediaDescription.RtpMapAttribute var1 = MediaDescription.RtpMapAttribute.parse((String)Util.castNonNull(this.attributes.get("rtpmap")));
            return new MediaDescription(this, ImmutableMap.copyOf(this.attributes), var1);
         } catch (ParserException var2) {
            throw new IllegalStateException(var2);
         }
      }

      public MediaDescription.Builder setBitrate(int var1) {
         this.bitrate = var1;
         return this;
      }

      public MediaDescription.Builder setConnection(String var1) {
         this.connection = var1;
         return this;
      }

      public MediaDescription.Builder setKey(String var1) {
         this.key = var1;
         return this;
      }

      public MediaDescription.Builder setMediaTitle(String var1) {
         this.mediaTitle = var1;
         return this;
      }
   }

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   public @interface MediaType {
   }

   public static final class RtpMapAttribute {
      public final int clockRate;
      public final int encodingParameters;
      public final String mediaEncoding;
      public final int payloadType;

      private RtpMapAttribute(int var1, String var2, int var3, int var4) {
         this.payloadType = var1;
         this.mediaEncoding = var2;
         this.clockRate = var3;
         this.encodingParameters = var4;
      }

      public static MediaDescription.RtpMapAttribute parse(String var0) throws ParserException {
         String[] var5 = Util.splitAtFirst(var0, " ");
         boolean var4;
         if (var5.length == 2) {
            var4 = true;
         } else {
            var4 = false;
         }

         Assertions.checkArgument(var4);
         int var2 = RtspMessageUtil.parseInt(var5[0]);
         String[] var6 = Util.split(var5[1].trim(), "/");
         if (var6.length >= 2) {
            var4 = true;
         } else {
            var4 = false;
         }

         Assertions.checkArgument(var4);
         int var3 = RtspMessageUtil.parseInt(var6[1]);
         int var1 = -1;
         if (var6.length == 3) {
            var1 = RtspMessageUtil.parseInt(var6[2]);
         }

         return new MediaDescription.RtpMapAttribute(var2, var6[0], var3, var1);
      }

      @Override
      public boolean equals(Object var1) {
         boolean var2 = true;
         if (this == var1) {
            return true;
         } else if (var1 != null && this.getClass() == var1.getClass()) {
            var1 = var1;
            if (this.payloadType != var1.payloadType
               || !this.mediaEncoding.equals(var1.mediaEncoding)
               || this.clockRate != var1.clockRate
               || this.encodingParameters != var1.encodingParameters) {
               var2 = false;
            }

            return var2;
         } else {
            return false;
         }
      }

      @Override
      public int hashCode() {
         return (((217 + this.payloadType) * 31 + this.mediaEncoding.hashCode()) * 31 + this.clockRate) * 31 + this.encodingParameters;
      }
   }
}
