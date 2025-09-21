package com.google.android.exoplayer2.source.rtsp;

import android.net.Uri;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.HashMap;

final class SessionDescription {
   public static final String ATTR_CONTROL = "control";
   public static final String ATTR_FMTP = "fmtp";
   public static final String ATTR_LENGTH = "length";
   public static final String ATTR_RANGE = "range";
   public static final String ATTR_RTPMAP = "rtpmap";
   public static final String ATTR_TOOL = "tool";
   public static final String ATTR_TYPE = "type";
   public static final String SUPPORTED_SDP_VERSION = "0";
   public final ImmutableMap<String, String> attributes;
   public final int bitrate;
   public final String connection;
   public final String emailAddress;
   public final String key;
   public final ImmutableList<MediaDescription> mediaDescriptionList;
   public final String origin;
   public final String phoneNumber;
   public final String sessionInfo;
   public final String sessionName;
   public final String timing;
   public final Uri uri;

   private SessionDescription(SessionDescription.Builder var1) {
      this.attributes = ImmutableMap.copyOf(var1.attributes);
      this.mediaDescriptionList = var1.mediaDescriptionListBuilder.build();
      this.sessionName = (String)Util.castNonNull(var1.sessionName);
      this.origin = (String)Util.castNonNull(var1.origin);
      this.timing = (String)Util.castNonNull(var1.timing);
      this.uri = var1.uri;
      this.connection = var1.connection;
      this.bitrate = var1.bitrate;
      this.key = var1.key;
      this.emailAddress = var1.emailAddress;
      this.phoneNumber = var1.phoneNumber;
      this.sessionInfo = var1.sessionInfo;
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         var1 = var1;
         if (this.bitrate != var1.bitrate
            || !this.attributes.equals(var1.attributes)
            || !this.mediaDescriptionList.equals(var1.mediaDescriptionList)
            || !this.origin.equals(var1.origin)
            || !this.sessionName.equals(var1.sessionName)
            || !this.timing.equals(var1.timing)
            || !Util.areEqual(this.sessionInfo, var1.sessionInfo)
            || !Util.areEqual(this.uri, var1.uri)
            || !Util.areEqual(this.emailAddress, var1.emailAddress)
            || !Util.areEqual(this.phoneNumber, var1.phoneNumber)
            || !Util.areEqual(this.connection, var1.connection)
            || !Util.areEqual(this.key, var1.key)) {
            var2 = false;
         }

         return var2;
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      int var12 = this.attributes.hashCode();
      int var11 = this.mediaDescriptionList.hashCode();
      int var9 = this.origin.hashCode();
      int var7 = this.sessionName.hashCode();
      int var8 = this.timing.hashCode();
      int var10 = this.bitrate;
      String var13 = this.sessionInfo;
      int var6 = 0;
      int var1;
      if (var13 == null) {
         var1 = 0;
      } else {
         var1 = var13.hashCode();
      }

      Uri var14 = this.uri;
      int var2;
      if (var14 == null) {
         var2 = 0;
      } else {
         var2 = var14.hashCode();
      }

      var13 = this.emailAddress;
      int var3;
      if (var13 == null) {
         var3 = 0;
      } else {
         var3 = var13.hashCode();
      }

      var13 = this.phoneNumber;
      int var4;
      if (var13 == null) {
         var4 = 0;
      } else {
         var4 = var13.hashCode();
      }

      var13 = this.connection;
      int var5;
      if (var13 == null) {
         var5 = 0;
      } else {
         var5 = var13.hashCode();
      }

      var13 = this.key;
      if (var13 != null) {
         var6 = var13.hashCode();
      }

      return (
               ((((((((((217 + var12) * 31 + var11) * 31 + var9) * 31 + var7) * 31 + var8) * 31 + var10) * 31 + var1) * 31 + var2) * 31 + var3) * 31 + var4)
                     * 31
                  + var5
            )
            * 31
         + var6;
   }

   public static final class Builder {
      private final HashMap<String, String> attributes = new HashMap<>();
      private int bitrate;
      private String connection;
      private String emailAddress;
      private String key;
      private final com.google.common.collect.ImmutableList.Builder<MediaDescription> mediaDescriptionListBuilder = new com.google.common.collect.ImmutableList.Builder();
      private String origin;
      private String phoneNumber;
      private String sessionInfo;
      private String sessionName;
      private String timing;
      private Uri uri;

      public Builder() {
         this.bitrate = -1;
      }

      public SessionDescription.Builder addAttribute(String var1, String var2) {
         this.attributes.put(var1, var2);
         return this;
      }

      public SessionDescription.Builder addMediaDescription(MediaDescription var1) {
         this.mediaDescriptionListBuilder.add(var1);
         return this;
      }

      public SessionDescription build() {
         if (this.sessionName != null && this.origin != null && this.timing != null) {
            return new SessionDescription(this);
         } else {
            throw new IllegalStateException("One of more mandatory SDP fields are not set.");
         }
      }

      public SessionDescription.Builder setBitrate(int var1) {
         this.bitrate = var1;
         return this;
      }

      public SessionDescription.Builder setConnection(String var1) {
         this.connection = var1;
         return this;
      }

      public SessionDescription.Builder setEmailAddress(String var1) {
         this.emailAddress = var1;
         return this;
      }

      public SessionDescription.Builder setKey(String var1) {
         this.key = var1;
         return this;
      }

      public SessionDescription.Builder setOrigin(String var1) {
         this.origin = var1;
         return this;
      }

      public SessionDescription.Builder setPhoneNumber(String var1) {
         this.phoneNumber = var1;
         return this;
      }

      public SessionDescription.Builder setSessionInfo(String var1) {
         this.sessionInfo = var1;
         return this;
      }

      public SessionDescription.Builder setSessionName(String var1) {
         this.sessionName = var1;
         return this;
      }

      public SessionDescription.Builder setTiming(String var1) {
         this.timing = var1;
         return this;
      }

      public SessionDescription.Builder setUri(Uri var1) {
         this.uri = var1;
         return this;
      }
   }
}
