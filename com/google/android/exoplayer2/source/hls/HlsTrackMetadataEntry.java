package com.google.android.exoplayer2.source.hls;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import android.text.TextUtils;
import com.google.android.exoplayer2.metadata.Metadata;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class HlsTrackMetadataEntry implements Metadata.Entry {
   public static final Creator<HlsTrackMetadataEntry> CREATOR = new Creator<HlsTrackMetadataEntry>() {
      public HlsTrackMetadataEntry createFromParcel(Parcel var1) {
         return new HlsTrackMetadataEntry(var1);
      }

      public HlsTrackMetadataEntry[] newArray(int var1) {
         return new HlsTrackMetadataEntry[var1];
      }
   };
   public final String groupId;
   public final String name;
   public final List<HlsTrackMetadataEntry.VariantInfo> variantInfos;

   HlsTrackMetadataEntry(Parcel var1) {
      this.groupId = var1.readString();
      this.name = var1.readString();
      int var3 = var1.readInt();
      ArrayList var4 = new ArrayList(var3);

      for (int var2 = 0; var2 < var3; var2++) {
         var4.add((HlsTrackMetadataEntry.VariantInfo)var1.readParcelable(HlsTrackMetadataEntry.VariantInfo.class.getClassLoader()));
      }

      this.variantInfos = Collections.unmodifiableList(var4);
   }

   public HlsTrackMetadataEntry(String var1, String var2, List<HlsTrackMetadataEntry.VariantInfo> var3) {
      this.groupId = var1;
      this.name = var2;
      this.variantInfos = Collections.unmodifiableList(new ArrayList<>(var3));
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
         if (!TextUtils.equals(this.groupId, var1.groupId) || !TextUtils.equals(this.name, var1.name) || !this.variantInfos.equals(var1.variantInfos)) {
            var2 = false;
         }

         return var2;
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      String var3 = this.groupId;
      int var2 = 0;
      int var1;
      if (var3 != null) {
         var1 = var3.hashCode();
      } else {
         var1 = 0;
      }

      var3 = this.name;
      if (var3 != null) {
         var2 = var3.hashCode();
      }

      return (var1 * 31 + var2) * 31 + this.variantInfos.hashCode();
   }

   @Override
   public String toString() {
      String var1 = this.groupId;
      if (var1 != null) {
         String var2 = this.name;
         StringBuilder var3 = new StringBuilder(String.valueOf(var1).length() + 5 + String.valueOf(var2).length());
         var3.append(" [");
         var3.append(var1);
         var3.append(", ");
         var3.append(var2);
         var3.append("]");
         var1 = var3.toString();
      } else {
         var1 = "";
      }

      var1 = String.valueOf(var1);
      if (var1.length() != 0) {
         var1 = "HlsTrackMetadataEntry".concat(var1);
      } else {
         var1 = new String("HlsTrackMetadataEntry");
      }

      return var1;
   }

   public void writeToParcel(Parcel var1, int var2) {
      var1.writeString(this.groupId);
      var1.writeString(this.name);
      int var3 = this.variantInfos.size();
      var1.writeInt(var3);

      for (int var4 = 0; var4 < var3; var4++) {
         var1.writeParcelable(this.variantInfos.get(var4), 0);
      }
   }

   public static final class VariantInfo implements Parcelable {
      public static final Creator<HlsTrackMetadataEntry.VariantInfo> CREATOR = new Creator<HlsTrackMetadataEntry.VariantInfo>() {
         public HlsTrackMetadataEntry.VariantInfo createFromParcel(Parcel var1) {
            return new HlsTrackMetadataEntry.VariantInfo(var1);
         }

         public HlsTrackMetadataEntry.VariantInfo[] newArray(int var1) {
            return new HlsTrackMetadataEntry.VariantInfo[var1];
         }
      };
      public final String audioGroupId;
      public final int averageBitrate;
      public final String captionGroupId;
      public final int peakBitrate;
      public final String subtitleGroupId;
      public final String videoGroupId;

      public VariantInfo(int var1, int var2, String var3, String var4, String var5, String var6) {
         this.averageBitrate = var1;
         this.peakBitrate = var2;
         this.videoGroupId = var3;
         this.audioGroupId = var4;
         this.subtitleGroupId = var5;
         this.captionGroupId = var6;
      }

      VariantInfo(Parcel var1) {
         this.averageBitrate = var1.readInt();
         this.peakBitrate = var1.readInt();
         this.videoGroupId = var1.readString();
         this.audioGroupId = var1.readString();
         this.subtitleGroupId = var1.readString();
         this.captionGroupId = var1.readString();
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
            if (this.averageBitrate != var1.averageBitrate
               || this.peakBitrate != var1.peakBitrate
               || !TextUtils.equals(this.videoGroupId, var1.videoGroupId)
               || !TextUtils.equals(this.audioGroupId, var1.audioGroupId)
               || !TextUtils.equals(this.subtitleGroupId, var1.subtitleGroupId)
               || !TextUtils.equals(this.captionGroupId, var1.captionGroupId)) {
               var2 = false;
            }

            return var2;
         } else {
            return false;
         }
      }

      @Override
      public int hashCode() {
         int var6 = this.averageBitrate;
         int var5 = this.peakBitrate;
         String var7 = this.videoGroupId;
         int var4 = 0;
         int var1;
         if (var7 != null) {
            var1 = var7.hashCode();
         } else {
            var1 = 0;
         }

         var7 = this.audioGroupId;
         int var2;
         if (var7 != null) {
            var2 = var7.hashCode();
         } else {
            var2 = 0;
         }

         var7 = this.subtitleGroupId;
         int var3;
         if (var7 != null) {
            var3 = var7.hashCode();
         } else {
            var3 = 0;
         }

         var7 = this.captionGroupId;
         if (var7 != null) {
            var4 = var7.hashCode();
         }

         return ((((var6 * 31 + var5) * 31 + var1) * 31 + var2) * 31 + var3) * 31 + var4;
      }

      public void writeToParcel(Parcel var1, int var2) {
         var1.writeInt(this.averageBitrate);
         var1.writeInt(this.peakBitrate);
         var1.writeString(this.videoGroupId);
         var1.writeString(this.audioGroupId);
         var1.writeString(this.subtitleGroupId);
         var1.writeString(this.captionGroupId);
      }
   }
}
