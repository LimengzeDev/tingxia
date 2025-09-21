package com.google.android.exoplayer2.metadata.emsg;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.Util;
import java.util.Arrays;

public final class EventMessage implements Metadata.Entry {
   public static final Creator<EventMessage> CREATOR = new Creator<EventMessage>() {
      public EventMessage createFromParcel(Parcel var1) {
         return new EventMessage(var1);
      }

      public EventMessage[] newArray(int var1) {
         return new EventMessage[var1];
      }
   };
   private static final Format ID3_FORMAT = new Format.Builder().setSampleMimeType("application/id3").build();
   public static final String ID3_SCHEME_ID_AOM = "https://aomedia.org/emsg/ID3";
   private static final String ID3_SCHEME_ID_APPLE = "https://developer.apple.com/streaming/emsg-id3";
   private static final Format SCTE35_FORMAT = new Format.Builder().setSampleMimeType("application/x-scte35").build();
   public static final String SCTE35_SCHEME_ID = "urn:scte:scte35:2014:bin";
   public final long durationMs;
   private int hashCode;
   public final long id;
   public final byte[] messageData;
   public final String schemeIdUri;
   public final String value;

   EventMessage(Parcel var1) {
      this.schemeIdUri = (String)Util.castNonNull(var1.readString());
      this.value = (String)Util.castNonNull(var1.readString());
      this.durationMs = var1.readLong();
      this.id = var1.readLong();
      this.messageData = (byte[])Util.castNonNull(var1.createByteArray());
   }

   public EventMessage(String var1, String var2, long var3, long var5, byte[] var7) {
      this.schemeIdUri = var1;
      this.value = var2;
      this.durationMs = var3;
      this.id = var5;
      this.messageData = var7;
   }

   public int describeContents() {
      return 0;
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         var1 = var1;
         if (this.durationMs != var1.durationMs
            || this.id != var1.id
            || !Util.areEqual(this.schemeIdUri, var1.schemeIdUri)
            || !Util.areEqual(this.value, var1.value)
            || !Arrays.equals(this.messageData, var1.messageData)) {
            var2 = false;
         }

         return var2;
      } else {
         return false;
      }
   }

   @Override
   public byte[] getWrappedMetadataBytes() {
      byte[] var1;
      if (this.getWrappedMetadataFormat() != null) {
         var1 = this.messageData;
      } else {
         var1 = null;
      }

      return var1;
   }

   @Override
   public Format getWrappedMetadataFormat() {
      String var3 = this.schemeIdUri;
      var3.hashCode();
      int var2 = var3.hashCode();
      byte var1 = -1;
      switch (var2) {
         case -1468477611:
            if (var3.equals("urn:scte:scte35:2014:bin")) {
               var1 = 0;
            }
            break;
         case -795945609:
            if (var3.equals("https://aomedia.org/emsg/ID3")) {
               var1 = 1;
            }
            break;
         case 1303648457:
            if (var3.equals("https://developer.apple.com/streaming/emsg-id3")) {
               var1 = 2;
            }
      }

      switch (var1) {
         case 0:
            return SCTE35_FORMAT;
         case 1:
         case 2:
            return ID3_FORMAT;
         default:
            return null;
      }
   }

   @Override
   public int hashCode() {
      if (this.hashCode == 0) {
         String var6 = this.schemeIdUri;
         int var2 = 0;
         int var1;
         if (var6 != null) {
            var1 = var6.hashCode();
         } else {
            var1 = 0;
         }

         var6 = this.value;
         if (var6 != null) {
            var2 = var6.hashCode();
         }

         long var4 = this.durationMs;
         int var3 = (int)(var4 ^ var4 >>> 32);
         var4 = this.id;
         this.hashCode = ((((527 + var1) * 31 + var2) * 31 + var3) * 31 + (int)(var4 ^ var4 >>> 32)) * 31 + Arrays.hashCode(this.messageData);
      }

      return this.hashCode;
   }

   @Override
   public String toString() {
      String var5 = this.schemeIdUri;
      long var3 = this.id;
      long var1 = this.durationMs;
      String var6 = this.value;
      StringBuilder var7 = new StringBuilder(String.valueOf(var5).length() + 79 + String.valueOf(var6).length());
      var7.append("EMSG: scheme=");
      var7.append(var5);
      var7.append(", id=");
      var7.append(var3);
      var7.append(", durationMs=");
      var7.append(var1);
      var7.append(", value=");
      var7.append(var6);
      return var7.toString();
   }

   public void writeToParcel(Parcel var1, int var2) {
      var1.writeString(this.schemeIdUri);
      var1.writeString(this.value);
      var1.writeLong(this.durationMs);
      var1.writeLong(this.id);
      var1.writeByteArray(this.messageData);
   }
}
